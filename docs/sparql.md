# Wikidata-based curation approaches

## Wikidata items without SMILES

Wikipedia has a separate chemistry community, and while some Wikidata chemistry content is visible on
<a name="tp1">Wikipedia</a>, it also happens regularly that Wikipedia has a <a name="tp2">SMILES</a> for a chemical compound, where Wikidata
does not. DBpedia helps here [<a href="#citeref1">1</a>].

The following SPARQL query finds the Wikipedia pages with a `ChemBox` and checks for those if Wikidata has a SMILES.
Because <a name="tp3">DBpedia</a> returns at most ten thousand results, the pages are requested in two parts:

**SPARQL** [sparql/missingSMILES.rq](sparql/missingSMILES.code.html) ([run](https://query.wikidata.org/embed.html#PREFIX%20dbpedia2%3A%20%3Chttp%3A%2F%2Fdbpedia.org%2Fproperty%2F%3E%0A%0ASELECT%20%3Fs%20%3Farticle%20%3Fitem%20%3FitemLabel%20WITH%20%7B%0A%20%20SELECT%20DISTINCT%20%3Fs%20%3Farticle%20WHERE%20%7B%0A%20%20%20%20%23%20DBpedia%20returns%20at%20most%2010000%20results%2C%20so%20ask%20for%20the%20pages%20before%20and%20from%20the%20letter%20M%20separately%0A%20%20%20%20%7B%0A%20%20%20%20%20%20SERVICE%20%3Chttps%3A%2F%2Fdbpedia.org%2Fsparql%3E%20%7B%0A%20%20%20%20%20%20%20%20%3Fs%20dbpedia2%3AwikiPageUsesTemplate%20%3Chttp%3A%2F%2Fdbpedia.org%2Fresource%2FTemplate%3AChembox%3E.%0A%20%20%20%20%20%20%20%20%3Farticle_db%20foaf%3AprimaryTopic%20%3Fs.%0A%20%20%20%20%20%20%20%20FILTER%20%28STR%28%3Farticle_db%29%20%3C%20%22http%3A%2F%2Fen.wikipedia.org%2Fwiki%2FM%22%29%0A%20%20%20%20%20%20%7D%0A%20%20%20%20%7D%20UNION%20%7B%0A%20%20%20%20%20%20SERVICE%20%3Chttps%3A%2F%2Fdbpedia.org%2Fsparql%3E%20%7B%0A%20%20%20%20%20%20%20%20%3Fs%20dbpedia2%3AwikiPageUsesTemplate%20%3Chttp%3A%2F%2Fdbpedia.org%2Fresource%2FTemplate%3AChembox%3E.%0A%20%20%20%20%20%20%20%20%3Farticle_db%20foaf%3AprimaryTopic%20%3Fs.%0A%20%20%20%20%20%20%20%20FILTER%20%28STR%28%3Farticle_db%29%20%3E%3D%20%22http%3A%2F%2Fen.wikipedia.org%2Fwiki%2FM%22%29%0A%20%20%20%20%20%20%7D%0A%20%20%20%20%7D%0A%20%20%20%20BIND%20%28IRI%28REPLACE%28STR%28%3Farticle_db%29%2C%20%22http%3A%2F%2F%22%2C%20%22https%3A%2F%2F%22%2C%20%22i%22%29%29%20AS%20%3Farticle%29%0A%20%20%7D%0A%7D%20AS%20%25DBPEDIA%20WITH%20%7B%0A%20%20SELECT%20DISTINCT%20%3Fs%20%3Farticle%20%3Fitem%20WHERE%20%7B%0A%20%20%20%20INCLUDE%20%25DBPEDIA%0A%20%20%20%20%3Farticle%20schema%3Aabout%20%3Fitem%20.%0A%20%20%7D%0A%7D%20AS%20%25ITEMS%20WHERE%20%7B%0A%20%20INCLUDE%20%25ITEMS%0A%20%20FILTER%20EXISTS%20%7B%0A%20%20%20%20VALUES%20%3Fchemicals%20%7B%20wd%3AQ113145171%20wd%3AQ59199015%20%7D%0A%20%20%20%20%3Fitem%20wdt%3AP31%20%3Fchemicals.%0A%20%20%7D%0A%20%20FILTER%20NOT%20EXISTS%20%7B%20%3Fitem%20wdt%3AP233%7Cwdt%3AP2017%7Cwdt%3AP10718%20%5B%5D%20%7D%0A%20%20SERVICE%20wikibase%3Alabel%20%7B%20bd%3AserviceParam%20wikibase%3Alanguage%20%22%5BAUTO_LANGUAGE%5D%2Cen%22.%20%7D%0A%7D%0AORDER%20BY%20ASC%28%3Fitem%29%0A), [edit](https://query.wikidata.org/#PREFIX%20dbpedia2%3A%20%3Chttp%3A%2F%2Fdbpedia.org%2Fproperty%2F%3E%0A%0ASELECT%20%3Fs%20%3Farticle%20%3Fitem%20%3FitemLabel%20WITH%20%7B%0A%20%20SELECT%20DISTINCT%20%3Fs%20%3Farticle%20WHERE%20%7B%0A%20%20%20%20%23%20DBpedia%20returns%20at%20most%2010000%20results%2C%20so%20ask%20for%20the%20pages%20before%20and%20from%20the%20letter%20M%20separately%0A%20%20%20%20%7B%0A%20%20%20%20%20%20SERVICE%20%3Chttps%3A%2F%2Fdbpedia.org%2Fsparql%3E%20%7B%0A%20%20%20%20%20%20%20%20%3Fs%20dbpedia2%3AwikiPageUsesTemplate%20%3Chttp%3A%2F%2Fdbpedia.org%2Fresource%2FTemplate%3AChembox%3E.%0A%20%20%20%20%20%20%20%20%3Farticle_db%20foaf%3AprimaryTopic%20%3Fs.%0A%20%20%20%20%20%20%20%20FILTER%20%28STR%28%3Farticle_db%29%20%3C%20%22http%3A%2F%2Fen.wikipedia.org%2Fwiki%2FM%22%29%0A%20%20%20%20%20%20%7D%0A%20%20%20%20%7D%20UNION%20%7B%0A%20%20%20%20%20%20SERVICE%20%3Chttps%3A%2F%2Fdbpedia.org%2Fsparql%3E%20%7B%0A%20%20%20%20%20%20%20%20%3Fs%20dbpedia2%3AwikiPageUsesTemplate%20%3Chttp%3A%2F%2Fdbpedia.org%2Fresource%2FTemplate%3AChembox%3E.%0A%20%20%20%20%20%20%20%20%3Farticle_db%20foaf%3AprimaryTopic%20%3Fs.%0A%20%20%20%20%20%20%20%20FILTER%20%28STR%28%3Farticle_db%29%20%3E%3D%20%22http%3A%2F%2Fen.wikipedia.org%2Fwiki%2FM%22%29%0A%20%20%20%20%20%20%7D%0A%20%20%20%20%7D%0A%20%20%20%20BIND%20%28IRI%28REPLACE%28STR%28%3Farticle_db%29%2C%20%22http%3A%2F%2F%22%2C%20%22https%3A%2F%2F%22%2C%20%22i%22%29%29%20AS%20%3Farticle%29%0A%20%20%7D%0A%7D%20AS%20%25DBPEDIA%20WITH%20%7B%0A%20%20SELECT%20DISTINCT%20%3Fs%20%3Farticle%20%3Fitem%20WHERE%20%7B%0A%20%20%20%20INCLUDE%20%25DBPEDIA%0A%20%20%20%20%3Farticle%20schema%3Aabout%20%3Fitem%20.%0A%20%20%7D%0A%7D%20AS%20%25ITEMS%20WHERE%20%7B%0A%20%20INCLUDE%20%25ITEMS%0A%20%20FILTER%20EXISTS%20%7B%0A%20%20%20%20VALUES%20%3Fchemicals%20%7B%20wd%3AQ113145171%20wd%3AQ59199015%20%7D%0A%20%20%20%20%3Fitem%20wdt%3AP31%20%3Fchemicals.%0A%20%20%7D%0A%20%20FILTER%20NOT%20EXISTS%20%7B%20%3Fitem%20wdt%3AP233%7Cwdt%3AP2017%7Cwdt%3AP10718%20%5B%5D%20%7D%0A%20%20SERVICE%20wikibase%3Alabel%20%7B%20bd%3AserviceParam%20wikibase%3Alanguage%20%22%5BAUTO_LANGUAGE%5D%2Cen%22.%20%7D%0A%7D%0AORDER%20BY%20ASC%28%3Fitem%29%0A))

```sparql
PREFIX dbpedia2: <http://dbpedia.org/property/>
SELECT ?s ?article ?item ?itemLabel WITH {
  SELECT DISTINCT ?s ?article WHERE {
    # DBpedia returns at most 10000 results, so ask for the pages before and from the letter M separately
    {
      SERVICE <https://dbpedia.org/sparql> {
        ?s dbpedia2:wikiPageUsesTemplate <http://dbpedia.org/resource/Template:Chembox>.
        ?article_db foaf:primaryTopic ?s.
        FILTER (STR(?article_db) < "http://en.wikipedia.org/wiki/M")
      }
    } UNION {
      SERVICE <https://dbpedia.org/sparql> {
        ?s dbpedia2:wikiPageUsesTemplate <http://dbpedia.org/resource/Template:Chembox>.
        ?article_db foaf:primaryTopic ?s.
        FILTER (STR(?article_db) >= "http://en.wikipedia.org/wiki/M")
      }
    }
    BIND (IRI(REPLACE(STR(?article_db), "http://", "https://", "i")) AS ?article)
  }
} AS %DBPEDIA WITH {
  SELECT DISTINCT ?s ?article ?item WHERE {
    INCLUDE %DBPEDIA
    ?article schema:about ?item .
  }
} AS %ITEMS WHERE {
  INCLUDE %ITEMS
  FILTER EXISTS {
    VALUES ?chemicals { wd:Q113145171 wd:Q59199015 }
    ?item wdt:P31 ?chemicals.
  }
  FILTER NOT EXISTS { ?item wdt:P233|wdt:P2017|wdt:P10718 [] }
  SERVICE wikibase:label { bd:serviceParam wikibase:language "[AUTO_LANGUAGE],en". }
}
ORDER BY ASC(?item)
```

The results look like this:

<table>
  <tr>
    <td><b>s</b></td>
    <td><b>article</b></td>
    <td><b>item</b></td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Vanadium(V)_chloride_chlorimide</td>
    <td>https://en.wikipedia.org/wiki/Vanadium(V)_chloride_chlorimide</td>
    <td><a href="https://scholia.toolforge.org/Q100341984">vanadium(V) chloride chlorimide</a> (<a href="http://www.wikidata.org/entity/Q100341984">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Potassium_tetracarbonyliron_hydride</td>
    <td>https://en.wikipedia.org/wiki/Potassium_tetracarbonyliron_hydride</td>
    <td><a href="https://scholia.toolforge.org/Q100552750">potassium tetracarbonyliron hydride</a> (<a href="http://www.wikidata.org/entity/Q100552750">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/(Triphenylphosphine)iron_tetracarbonyl</td>
    <td>https://en.wikipedia.org/wiki/(Triphenylphosphine)iron_tetracarbonyl</td>
    <td><a href="https://scholia.toolforge.org/Q100693702">(triphenylphosphine)iron tetracarbonyl</a> (<a href="http://www.wikidata.org/entity/Q100693702">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Bis(triphenylphosphine)iron_tricarbonyl</td>
    <td>https://en.wikipedia.org/wiki/Bis(triphenylphosphine)iron_tricarbonyl</td>
    <td><a href="https://scholia.toolforge.org/Q100693878">bis(triphenylphosphine)iron tricarbonyl</a> (<a href="http://www.wikidata.org/entity/Q100693878">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Zinc_diphosphide</td>
    <td>https://en.wikipedia.org/wiki/Zinc_diphosphide</td>
    <td><a href="https://scholia.toolforge.org/Q100775201">zinc diphosphide</a> (<a href="http://www.wikidata.org/entity/Q100775201">edit</a>)</td>
  </tr>
  <tr><td colspan="2"><a href="sparql/missingSMILES.code.html">sparql/missingSMILES.rq</a></td></tr>
</table>

## Polymers without CXSMILES

Many <a name="tp4">polymers</a> can have a <a name="tp5">CXSMILES</a> property and the following query lists those that do not
have this property:

**SPARQL** [sparql/polymersWithoutCXSMILES.rq](sparql/polymersWithoutCXSMILES.code.html) ([run](https://query.wikidata.org/embed.html#SELECT%20%3Fcmp%20%3FcmpLabel%20WHERE%20%7B%0A%20%20%3Fcmp%20wdt%3AP31%20wd%3AQ81163%20.%0A%20%20MINUS%20%7B%20%3Fcmp%20wdt%3AP10718%20%5B%5D%20%7D%0A%20%20SERVICE%20wikibase%3Alabel%20%7B%20bd%3AserviceParam%20wikibase%3Alanguage%20%22%5BAUTO_LANGUAGE%5D%2Cen%22.%20%7D%0A%7D%0A), [edit](https://query.wikidata.org/#SELECT%20%3Fcmp%20%3FcmpLabel%20WHERE%20%7B%0A%20%20%3Fcmp%20wdt%3AP31%20wd%3AQ81163%20.%0A%20%20MINUS%20%7B%20%3Fcmp%20wdt%3AP10718%20%5B%5D%20%7D%0A%20%20SERVICE%20wikibase%3Alabel%20%7B%20bd%3AserviceParam%20wikibase%3Alanguage%20%22%5BAUTO_LANGUAGE%5D%2Cen%22.%20%7D%0A%7D%0A))

```sparql
SELECT ?cmp ?cmpLabel WHERE {
  ?cmp wdt:P31 wd:Q81163 .
  MINUS { ?cmp wdt:P10718 [] }
  SERVICE wikibase:label { bd:serviceParam wikibase:language "[AUTO_LANGUAGE],en". }
}
```

This returns values like this:

<table>
  <tr>
    <td><b>cmp</b></td>
  </tr>
  <tr>
    <td><a href="https://scholia.toolforge.org/Q146415">Styrene-acrylonitrile resin</a> (<a href="http://www.wikidata.org/entity/Q146415">edit</a>)</td>
  </tr>
  <tr>
    <td><a href="https://scholia.toolforge.org/Q408014">chondroitin sulfate</a> (<a href="http://www.wikidata.org/entity/Q408014">edit</a>)</td>
  </tr>
  <tr>
    <td><a href="https://scholia.toolforge.org/Q410200">ficoll</a> (<a href="http://www.wikidata.org/entity/Q410200">edit</a>)</td>
  </tr>
  <tr>
    <td><a href="https://scholia.toolforge.org/Q411341">diethylaminoethyl cellulose</a> (<a href="http://www.wikidata.org/entity/Q411341">edit</a>)</td>
  </tr>
  <tr>
    <td><a href="https://scholia.toolforge.org/Q420113">ethyl cellulose</a> (<a href="http://www.wikidata.org/entity/Q420113">edit</a>)</td>
  </tr>
  <tr><td colspan="2"><a href="sparql/polymersWithoutCXSMILES.code.html">sparql/polymersWithoutCXSMILES.rq</a></td></tr>
</table>

## Functional groups without CXSMILES

We can do the same thing for <a name="tp6">functional groups</a>. Wikidata models groups with a defined structure as
*type of chemical group* (Q141501897). This includes alkyl and other substituent groups. The query leaves out
residues, protein modifications, and glycosyl groups, which are building blocks of biopolymers:

**SPARQL** [sparql/functionalGroupsWithoutCXSMILES.rq](sparql/functionalGroupsWithoutCXSMILES.code.html) ([run](https://query.wikidata.org/embed.html#SELECT%20DISTINCT%20%3Ffg%20%3FfgLabel%20WHERE%20%7B%0A%20%20%3Ffg%20wdt%3AP31%20wd%3AQ141501897%20.%0A%20%20MINUS%20%7B%20%3Ffg%20wdt%3AP10718%20%5B%5D%20%7D%0A%20%20%23%20skip%20the%20building%20blocks%20of%20biopolymers%3A%20residues%2C%20modified%20residues%2C%20and%20glycosyl%20groups%0A%20%20MINUS%20%7B%0A%20%20%20%20VALUES%20%3FbuildingBlock%20%7B%20wd%3AQ96631662%20wd%3AQ66735349%20wd%3AQ2855177%20%7D%0A%20%20%20%20%3Ffg%20wdt%3AP279*%20%3FbuildingBlock%20.%0A%20%20%7D%0A%20%20SERVICE%20wikibase%3Alabel%20%7B%20bd%3AserviceParam%20wikibase%3Alanguage%20%22%5BAUTO_LANGUAGE%5D%2Cmul%2Cen%22.%20%7D%0A%7D%0A), [edit](https://query.wikidata.org/#SELECT%20DISTINCT%20%3Ffg%20%3FfgLabel%20WHERE%20%7B%0A%20%20%3Ffg%20wdt%3AP31%20wd%3AQ141501897%20.%0A%20%20MINUS%20%7B%20%3Ffg%20wdt%3AP10718%20%5B%5D%20%7D%0A%20%20%23%20skip%20the%20building%20blocks%20of%20biopolymers%3A%20residues%2C%20modified%20residues%2C%20and%20glycosyl%20groups%0A%20%20MINUS%20%7B%0A%20%20%20%20VALUES%20%3FbuildingBlock%20%7B%20wd%3AQ96631662%20wd%3AQ66735349%20wd%3AQ2855177%20%7D%0A%20%20%20%20%3Ffg%20wdt%3AP279*%20%3FbuildingBlock%20.%0A%20%20%7D%0A%20%20SERVICE%20wikibase%3Alabel%20%7B%20bd%3AserviceParam%20wikibase%3Alanguage%20%22%5BAUTO_LANGUAGE%5D%2Cmul%2Cen%22.%20%7D%0A%7D%0A))

```sparql
SELECT DISTINCT ?fg ?fgLabel WHERE {
  ?fg wdt:P31 wd:Q141501897 .
  MINUS { ?fg wdt:P10718 [] }
  # skip the building blocks of biopolymers: residues, modified residues, and glycosyl groups
  MINUS {
    VALUES ?buildingBlock { wd:Q96631662 wd:Q66735349 wd:Q2855177 }
    ?fg wdt:P279* ?buildingBlock .
  }
  SERVICE wikibase:label { bd:serviceParam wikibase:language "[AUTO_LANGUAGE],mul,en". }
}
```

Here too, the list provides a list of curation opportunities:

<table>
  <tr>
    <td><b>fg</b></td>
  </tr>
  <tr>
    <td><a href="https://scholia.toolforge.org/Q123226598">perchloryl group</a> (<a href="http://www.wikidata.org/entity/Q123226598">edit</a>)</td>
  </tr>
  <tr>
    <td><a href="https://scholia.toolforge.org/Q86214874">methylidene group</a> (<a href="http://www.wikidata.org/entity/Q86214874">edit</a>)</td>
  </tr>
  <tr>
    <td><a href="https://scholia.toolforge.org/Q125823083">ketene group</a> (<a href="http://www.wikidata.org/entity/Q125823083">edit</a>)</td>
  </tr>
  <tr>
    <td><a href="https://scholia.toolforge.org/Q127256072">hydroperoxyl group</a> (<a href="http://www.wikidata.org/entity/Q127256072">edit</a>)</td>
  </tr>
  <tr>
    <td><a href="https://scholia.toolforge.org/Q91783710">phenoxy group</a> (<a href="http://www.wikidata.org/entity/Q91783710">edit</a>)</td>
  </tr>
  <tr><td colspan="2"><a href="sparql/functionalGroupsWithoutCXSMILES.code.html">sparql/functionalGroupsWithoutCXSMILES.rq</a></td></tr>
</table>

## References

1. <a name="citeref1"></a> Auer S, Bizer C, Kobilarov G, Lehmann J, Cyganiak R, Ives Z. DBpedia: A Nucleus for a Web of Open Data. In: The Semantic Web. 2007. p. 722–35.  doi:[10.1007/978-3-540-76298-0_52](https://doi.org/10.1007/978-3-540-76298-0_52) ([Scholia](https://scholia.toolforge.org/doi/10.1007/978-3-540-76298-0_52))

