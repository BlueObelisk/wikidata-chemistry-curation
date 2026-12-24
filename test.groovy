// GPL v3

// run the build scripts on small inputs and check what they write

import java.nio.file.Files

repo = new File(".").canonicalFile

// runs a command in the given folder, returning the exit value and standard output
def run(File dir, List<String> command) {
  def process = new ProcessBuilder(command).directory(dir).redirectError(ProcessBuilder.Redirect.INHERIT).start()
  def output = process.inputStream.text
  return [process.waitFor(), output]
}

def workspace(Map<String,String> files) {
  def dir = Files.createTempDirectory("curation").toFile()
  addShutdownHook { dir.deleteDir() }
  files.each { name, content ->
    def file = new File(dir, name)
    file.parentFile.mkdirs()
    file.text = content
  }
  return dir
}

def table(int records) {
  return "<table>\n  <tr>\n    <td><b>item</b></td>\n  </tr>\n" +
    (1..records).collect { "  <tr>\n    <td>record${it}</td>\n  </tr>\n" }.join("") + "</table>\n"
}

def testOutLimit() {
  [2: false, 3: false, 4: true].each { records, truncated ->
    def dir = workspace([
      "references.dat": "", "sections.txt": "", "order.txt": "page\n",
      "page.i.md": "<out limit=\"3\">query</out>\n", "sparql/query.out": table(records)
    ])
    def (status, output) = run(dir, ["groovy", "${repo}/createMarkdown.groovy".toString(), "page.i.md"])
    assert status == 0
    assert output.count("<td>record") == Math.min(records, 3)
    assert output.contains("sparql/query.code.html") == truncated
    assert output.count("</table>") == 1
  }
}

def testToCAnchors() {
  def dir = workspace([
    "order.txt": "page\n",
    "page.i.md": "# Page\n\n## Unique Ingredient Identifier (UNII)\n\n### Version 1.0, RDKit-based\n"
  ])
  def (status, output) = run(dir, ["groovy", "${repo}/makeToC.groovy".toString()])
  assert status == 0
  assert output.contains("(page.i.md#unique-ingredient-identifier-unii)")
  assert output.contains("(page.i.md#version-10-rdkit-based)")
}

def testQueryTable() {
  // stand-ins for the Bacting managers, so that no query is sent
  def dir = workspace([
    "query.rq": "",
    "net/bioclipse/managers/BioclipseManager.groovy": """package net.bioclipse.managers
      class BioclipseManager {
        BioclipseManager(String workspace) {}
        boolean isOnline() { true }
        def sparqlRemote(String endpoint, String query) { null }
      }""",
    "net/bioclipse/managers/RDFManager.groovy": """package net.bioclipse.managers
      class Results {
        def columnNames = ["fooLabel", "item", "itemLabel"]
        def rows = [
          [fooLabel: "lone label", item: "http://www.wikidata.org/entity/Q2270", itemLabel: "benzene"],
          [fooLabel: "x", item: "http://example.org/1", itemLabel: "elsewhere"],
          [fooLabel: "y"]
        ]
        int rowCount = 3
        def get(int row, String column) { rows[row - 1][column] }
      }
      class RDFManager {
        RDFManager(String workspace) {}
        def processSPARQLXML(data, String query) { new Results() }
      }"""
  ])
  def (status, output) = run(dir, [
    "groovy", "-Dgroovy.grape.enable=false", "-cp", ".", "${repo}/sparql/preprocess".toString(), "query.rq"
  ])
  assert status == 0
  def cells = output.findAll(/<td>.*<\/td>/)
  assert cells == [
    "<td><b>fooLabel</b></td>", "<td><b>item</b></td>",
    "<td>lone label</td>",
    "<td><a href=\"https://scholia.toolforge.org/Q2270\">benzene</a> (<a href=\"http://www.wikidata.org/entity/Q2270\">edit</a>)</td>",
    "<td>x</td>", "<td>elsewhere</td>",
    "<td>y</td>", "<td></td>"
  ]
}

def testFailedQueryLeavesNoTable() {
  def fakeGroovy = "#!/bin/sh\ncase \"\$1\" in *findScripts.groovy) echo query.out;; *) echo '<table>'; exit 1;; esac\n"
  def dir = workspace([
    "Makefile": new File(repo, "sparql/Makefile").text, "query.rq": "", "preprocess": "", "postprocess": "",
    "md.code.template": "", "groovy": fakeGroovy, "groovy4": fakeGroovy
  ])
  ["groovy", "groovy4"].each { new File(dir, it).setExecutable(true) }
  def (status, output) = run(dir, ["env", "PATH=${dir}:${System.getenv('PATH')}".toString(), "make"])
  assert status != 0
  assert !new File(dir, "query.out").exists()
}

def testNewCitationIsLookedUp() {
  def dir = workspace([
    "Makefile": new File(repo, "Makefile").text,
    "findCitations.groovy": "", "references.qids": "", "page.i.md": "<cite>Q1</cite>\n"
  ])
  new File(dir, "findCitations.groovy").lastModified = 1000
  new File(dir, "references.qids").lastModified = 2000
  def (status, output) = run(dir, ["make", "-q", "references.qids"])
  assert status == 1
}

testOutLimit()
testToCAnchors()
testQueryTable()
testFailedQueryLeavesNoTable()
testNewCitationIsLookedUp()
println "All tests passed"
