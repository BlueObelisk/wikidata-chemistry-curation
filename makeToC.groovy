// Copyright (c) 2019  Egon Willighagen <egon.willighagen@gmail.com>
//
// GPL v3

// find all topics and makes a data file to be converted into an Index
//
// it takes one optional argument, which is appended to the output

import groovy.xml.XmlSlurper

// the identifier that GitHub Pages gives to a header
def anchor(String title) {
  return title.toLowerCase().replaceAll("[^\\w\\- ]", "").replaceAll(" ", "-")
}

def chapterCounter = 0

chapters = "order.txt"
new File(chapters).eachLine { chapter ->
  if (chapter.startsWith("app")) return;
  chapterCounter++
  file = "${chapter}.i.md"
  sectionCounter = 0
  subsectionCounter = 0
  new File(file).eachLine { line ->
    if (line.startsWith("# ")) {
      chapterTitle = line.substring(2).trim()
      println "${chapterCounter}. [${chapterTitle}](${chapter}.i.md) <br />"
    } else if (line.startsWith("## ") && !line.contains("References")) {
      subsectionCounter = 0
      sectionTitle = line.substring(3).trim()
      sectionCounter++
      sectionHref = anchor(sectionTitle)
      println "${chapterCounter}.${sectionCounter}. [${sectionTitle}](${chapter}.i.md#${sectionHref}) <br />"
    } else if (line.startsWith("### ")) {
      subsectionCounter++
      sectionTitle = line.substring(4).trim()
      sectionHref = anchor(sectionTitle)
      println "${chapterCounter}.${sectionCounter}.${subsectionCounter}. [${sectionTitle}](${chapter}.i.md#${sectionHref}) <br />"
    } else if (line.startsWith("<section")) {
      def instruction = new XmlSlurper().parseText(line)
      if (instruction.@level == "##") {
        subsectionCounter = 0
        sectionTitle = instruction.text()
        sectionCounter++
        sectionHref = anchor(sectionTitle)
        println "${chapterCounter}.${sectionCounter}. [${sectionTitle}](${chapter}.i.md#${sectionHref}) <br />"
      } else if (instruction.@level == "###") {
        subsectionCounter++
        sectionTitle = instruction.text()
        sectionHref = anchor(sectionTitle)
        println "${chapterCounter}.${sectionCounter}.${subsectionCounter}. [${sectionTitle}](${chapter}.i.md#${sectionHref}) <br />"
      } else if (instruction.@level == "#") {
        sectionTitle = instruction.text()
        println "${chapterCounter}. [${sectionTitle}](${chapter}.i.md) <br />"
      }
    }
  }  
}

