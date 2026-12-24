# missingSMILES.rq
**Code examples:** [curl](#curl)
### SPARQL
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
[Execute](https://query.wikidata.org/embed.html#PREFIX%20dbpedia2%3A%20%3Chttp%3A%2F%2Fdbpedia.org%2Fproperty%2F%3E%0A%0ASELECT%20%3Fs%20%3Farticle%20%3Fitem%20%3FitemLabel%20WITH%20%7B%0A%20%20SELECT%20DISTINCT%20%3Fs%20%3Farticle%20WHERE%20%7B%0A%20%20%20%20%23%20DBpedia%20returns%20at%20most%2010000%20results%2C%20so%20ask%20for%20the%20pages%20before%20and%20from%20the%20letter%20M%20separately%0A%20%20%20%20%7B%0A%20%20%20%20%20%20SERVICE%20%3Chttps%3A%2F%2Fdbpedia.org%2Fsparql%3E%20%7B%0A%20%20%20%20%20%20%20%20%3Fs%20dbpedia2%3AwikiPageUsesTemplate%20%3Chttp%3A%2F%2Fdbpedia.org%2Fresource%2FTemplate%3AChembox%3E.%0A%20%20%20%20%20%20%20%20%3Farticle_db%20foaf%3AprimaryTopic%20%3Fs.%0A%20%20%20%20%20%20%20%20FILTER%20%28STR%28%3Farticle_db%29%20%3C%20%22http%3A%2F%2Fen.wikipedia.org%2Fwiki%2FM%22%29%0A%20%20%20%20%20%20%7D%0A%20%20%20%20%7D%20UNION%20%7B%0A%20%20%20%20%20%20SERVICE%20%3Chttps%3A%2F%2Fdbpedia.org%2Fsparql%3E%20%7B%0A%20%20%20%20%20%20%20%20%3Fs%20dbpedia2%3AwikiPageUsesTemplate%20%3Chttp%3A%2F%2Fdbpedia.org%2Fresource%2FTemplate%3AChembox%3E.%0A%20%20%20%20%20%20%20%20%3Farticle_db%20foaf%3AprimaryTopic%20%3Fs.%0A%20%20%20%20%20%20%20%20FILTER%20%28STR%28%3Farticle_db%29%20%3E%3D%20%22http%3A%2F%2Fen.wikipedia.org%2Fwiki%2FM%22%29%0A%20%20%20%20%20%20%7D%0A%20%20%20%20%7D%0A%20%20%20%20BIND%20%28IRI%28REPLACE%28STR%28%3Farticle_db%29%2C%20%22http%3A%2F%2F%22%2C%20%22https%3A%2F%2F%22%2C%20%22i%22%29%29%20AS%20%3Farticle%29%0A%20%20%7D%0A%7D%20AS%20%25DBPEDIA%20WITH%20%7B%0A%20%20SELECT%20DISTINCT%20%3Fs%20%3Farticle%20%3Fitem%20WHERE%20%7B%0A%20%20%20%20INCLUDE%20%25DBPEDIA%0A%20%20%20%20%3Farticle%20schema%3Aabout%20%3Fitem%20.%0A%20%20%7D%0A%7D%20AS%20%25ITEMS%20WHERE%20%7B%0A%20%20INCLUDE%20%25ITEMS%0A%20%20FILTER%20EXISTS%20%7B%0A%20%20%20%20VALUES%20%3Fchemicals%20%7B%20wd%3AQ113145171%20wd%3AQ59199015%20%7D%0A%20%20%20%20%3Fitem%20wdt%3AP31%20%3Fchemicals.%0A%20%20%7D%0A%20%20FILTER%20NOT%20EXISTS%20%7B%20%3Fitem%20wdt%3AP233%7Cwdt%3AP2017%7Cwdt%3AP10718%20%5B%5D%20%7D%0A%20%20SERVICE%20wikibase%3Alabel%20%7B%20bd%3AserviceParam%20wikibase%3Alanguage%20%22%5BAUTO_LANGUAGE%5D%2Cen%22.%20%7D%0A%7D%0AORDER%20BY%20ASC%28%3Fitem%29%0A) or [Edit](https://query.wikidata.org/#PREFIX%20dbpedia2%3A%20%3Chttp%3A%2F%2Fdbpedia.org%2Fproperty%2F%3E%0A%0ASELECT%20%3Fs%20%3Farticle%20%3Fitem%20%3FitemLabel%20WITH%20%7B%0A%20%20SELECT%20DISTINCT%20%3Fs%20%3Farticle%20WHERE%20%7B%0A%20%20%20%20%23%20DBpedia%20returns%20at%20most%2010000%20results%2C%20so%20ask%20for%20the%20pages%20before%20and%20from%20the%20letter%20M%20separately%0A%20%20%20%20%7B%0A%20%20%20%20%20%20SERVICE%20%3Chttps%3A%2F%2Fdbpedia.org%2Fsparql%3E%20%7B%0A%20%20%20%20%20%20%20%20%3Fs%20dbpedia2%3AwikiPageUsesTemplate%20%3Chttp%3A%2F%2Fdbpedia.org%2Fresource%2FTemplate%3AChembox%3E.%0A%20%20%20%20%20%20%20%20%3Farticle_db%20foaf%3AprimaryTopic%20%3Fs.%0A%20%20%20%20%20%20%20%20FILTER%20%28STR%28%3Farticle_db%29%20%3C%20%22http%3A%2F%2Fen.wikipedia.org%2Fwiki%2FM%22%29%0A%20%20%20%20%20%20%7D%0A%20%20%20%20%7D%20UNION%20%7B%0A%20%20%20%20%20%20SERVICE%20%3Chttps%3A%2F%2Fdbpedia.org%2Fsparql%3E%20%7B%0A%20%20%20%20%20%20%20%20%3Fs%20dbpedia2%3AwikiPageUsesTemplate%20%3Chttp%3A%2F%2Fdbpedia.org%2Fresource%2FTemplate%3AChembox%3E.%0A%20%20%20%20%20%20%20%20%3Farticle_db%20foaf%3AprimaryTopic%20%3Fs.%0A%20%20%20%20%20%20%20%20FILTER%20%28STR%28%3Farticle_db%29%20%3E%3D%20%22http%3A%2F%2Fen.wikipedia.org%2Fwiki%2FM%22%29%0A%20%20%20%20%20%20%7D%0A%20%20%20%20%7D%0A%20%20%20%20BIND%20%28IRI%28REPLACE%28STR%28%3Farticle_db%29%2C%20%22http%3A%2F%2F%22%2C%20%22https%3A%2F%2F%22%2C%20%22i%22%29%29%20AS%20%3Farticle%29%0A%20%20%7D%0A%7D%20AS%20%25DBPEDIA%20WITH%20%7B%0A%20%20SELECT%20DISTINCT%20%3Fs%20%3Farticle%20%3Fitem%20WHERE%20%7B%0A%20%20%20%20INCLUDE%20%25DBPEDIA%0A%20%20%20%20%3Farticle%20schema%3Aabout%20%3Fitem%20.%0A%20%20%7D%0A%7D%20AS%20%25ITEMS%20WHERE%20%7B%0A%20%20INCLUDE%20%25ITEMS%0A%20%20FILTER%20EXISTS%20%7B%0A%20%20%20%20VALUES%20%3Fchemicals%20%7B%20wd%3AQ113145171%20wd%3AQ59199015%20%7D%0A%20%20%20%20%3Fitem%20wdt%3AP31%20%3Fchemicals.%0A%20%20%7D%0A%20%20FILTER%20NOT%20EXISTS%20%7B%20%3Fitem%20wdt%3AP233%7Cwdt%3AP2017%7Cwdt%3AP10718%20%5B%5D%20%7D%0A%20%20SERVICE%20wikibase%3Alabel%20%7B%20bd%3AserviceParam%20wikibase%3Alanguage%20%22%5BAUTO_LANGUAGE%5D%2Cen%22.%20%7D%0A%7D%0AORDER%20BY%20ASC%28%3Fitem%29%0A)


### Output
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
  <tr>
    <td>http://dbpedia.org/resource/Caesium_superoxide</td>
    <td>https://en.wikipedia.org/wiki/Caesium_superoxide</td>
    <td><a href="https://scholia.toolforge.org/Q1025477">caesium superoxide</a> (<a href="http://www.wikidata.org/entity/Q1025477">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Caesium_ozonide</td>
    <td>https://en.wikipedia.org/wiki/Caesium_ozonide</td>
    <td><a href="https://scholia.toolforge.org/Q1025482">cesium ozonide</a> (<a href="http://www.wikidata.org/entity/Q1025482">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Californium(II)_iodide</td>
    <td>https://en.wikipedia.org/wiki/Californium(II)_iodide</td>
    <td><a href="https://scholia.toolforge.org/Q1026963">californium(II) iodide</a> (<a href="http://www.wikidata.org/entity/Q1026963">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Californium(III)_chloride</td>
    <td>https://en.wikipedia.org/wiki/Californium(III)_chloride</td>
    <td><a href="https://scholia.toolforge.org/Q1026968">californium(III) chloride</a> (<a href="http://www.wikidata.org/entity/Q1026968">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Californium(III)_fluoride</td>
    <td>https://en.wikipedia.org/wiki/Californium(III)_fluoride</td>
    <td><a href="https://scholia.toolforge.org/Q1026969">californium(III) fluoride</a> (<a href="http://www.wikidata.org/entity/Q1026969">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Californium(III)_iodide</td>
    <td>https://en.wikipedia.org/wiki/Californium(III)_iodide</td>
    <td><a href="https://scholia.toolforge.org/Q1026970">californium(III) iodide</a> (<a href="http://www.wikidata.org/entity/Q1026970">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Californium(III)_oxide</td>
    <td>https://en.wikipedia.org/wiki/Californium(III)_oxide</td>
    <td><a href="https://scholia.toolforge.org/Q1026974">californium(III) oxide</a> (<a href="http://www.wikidata.org/entity/Q1026974">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Californium_tetrafluoride</td>
    <td>https://en.wikipedia.org/wiki/Californium_tetrafluoride</td>
    <td><a href="https://scholia.toolforge.org/Q1026975">californium(IV) fluoride</a> (<a href="http://www.wikidata.org/entity/Q1026975">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Californium(III)_oxyfluoride</td>
    <td>https://en.wikipedia.org/wiki/Californium(III)_oxyfluoride</td>
    <td><a href="https://scholia.toolforge.org/Q1026977">californium(III) oxyfluoride</a> (<a href="http://www.wikidata.org/entity/Q1026977">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Californium(IV)_oxide</td>
    <td>https://en.wikipedia.org/wiki/Californium(IV)_oxide</td>
    <td><a href="https://scholia.toolforge.org/Q1026979">californium(IV) oxide</a> (<a href="http://www.wikidata.org/entity/Q1026979">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Lutetium_phthalocyanine</td>
    <td>https://en.wikipedia.org/wiki/Lutetium_phthalocyanine</td>
    <td><a href="https://scholia.toolforge.org/Q104153541">lutetium phthalocyanine</a> (<a href="http://www.wikidata.org/entity/Q104153541">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Methylbismuth_dichloride</td>
    <td>https://en.wikipedia.org/wiki/Methylbismuth_dichloride</td>
    <td><a href="https://scholia.toolforge.org/Q104185017">methylbismuth dichloride</a> (<a href="http://www.wikidata.org/entity/Q104185017">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Arsenic_monophosphide</td>
    <td>https://en.wikipedia.org/wiki/Arsenic_monophosphide</td>
    <td><a href="https://scholia.toolforge.org/Q104437803">arsenic monophosphide</a> (<a href="http://www.wikidata.org/entity/Q104437803">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Cobalt_tris(diethyldithiocarbamate)</td>
    <td>https://en.wikipedia.org/wiki/Cobalt_tris(diethyldithiocarbamate)</td>
    <td><a href="https://scholia.toolforge.org/Q104714337">cobalt tris(diethyldithiocarbamate)</a> (<a href="http://www.wikidata.org/entity/Q104714337">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Iron(III)_selenite</td>
    <td>https://en.wikipedia.org/wiki/Iron(III)_selenite</td>
    <td><a href="https://scholia.toolforge.org/Q104817355">iron(III) selenite</a> (<a href="http://www.wikidata.org/entity/Q104817355">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Silicon_carbonate</td>
    <td>https://en.wikipedia.org/wiki/Silicon_carbonate</td>
    <td><a href="https://scholia.toolforge.org/Q104841913">silicon carbonate</a> (<a href="http://www.wikidata.org/entity/Q104841913">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Gallium_monoiodide</td>
    <td>https://en.wikipedia.org/wiki/Gallium_monoiodide</td>
    <td><a href="https://scholia.toolforge.org/Q104858782">gallium monoiodide</a> (<a href="http://www.wikidata.org/entity/Q104858782">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Globo_H</td>
    <td>https://en.wikipedia.org/wiki/Globo_H</td>
    <td><a href="https://scholia.toolforge.org/Q105973358">Globo H</a> (<a href="http://www.wikidata.org/entity/Q105973358">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Dysprosium_stannate</td>
    <td>https://en.wikipedia.org/wiki/Dysprosium_stannate</td>
    <td><a href="https://scholia.toolforge.org/Q106196296">dysprosium stannate</a> (<a href="http://www.wikidata.org/entity/Q106196296">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Copper_oxide_selenite</td>
    <td>https://en.wikipedia.org/wiki/Copper_oxide_selenite</td>
    <td><a href="https://scholia.toolforge.org/Q106435354">copper oxide selenite</a> (<a href="http://www.wikidata.org/entity/Q106435354">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Technetium(III)_iodide</td>
    <td>https://en.wikipedia.org/wiki/Technetium(III)_iodide</td>
    <td><a href="https://scholia.toolforge.org/Q106513655">technetium(III) iodide</a> (<a href="http://www.wikidata.org/entity/Q106513655">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Trichromium_silicide</td>
    <td>https://en.wikipedia.org/wiki/Trichromium_silicide</td>
    <td><a href="https://scholia.toolforge.org/Q106616219">Trichromium silicide</a> (<a href="http://www.wikidata.org/entity/Q106616219">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Chromium(IV)_silicide</td>
    <td>https://en.wikipedia.org/wiki/Chromium(IV)_silicide</td>
    <td><a href="https://scholia.toolforge.org/Q106616247">Chromium(IV) silicide</a> (<a href="http://www.wikidata.org/entity/Q106616247">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/SYBR_Gold</td>
    <td>https://en.wikipedia.org/wiki/SYBR_Gold</td>
    <td><a href="https://scholia.toolforge.org/Q106651227">SYBR Gold</a> (<a href="http://www.wikidata.org/entity/Q106651227">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Octahydrotriborate</td>
    <td>https://en.wikipedia.org/wiki/Octahydrotriborate</td>
    <td><a href="https://scholia.toolforge.org/Q107129052">octahydrotriborate</a> (<a href="http://www.wikidata.org/entity/Q107129052">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/FR901483</td>
    <td>https://en.wikipedia.org/wiki/FR901483</td>
    <td><a href="https://scholia.toolforge.org/Q107304717">FR901483</a> (<a href="http://www.wikidata.org/entity/Q107304717">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Lanthanum_hafnate</td>
    <td>https://en.wikipedia.org/wiki/Lanthanum_hafnate</td>
    <td><a href="https://scholia.toolforge.org/Q107531206">lanthanum hafnate</a> (<a href="http://www.wikidata.org/entity/Q107531206">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Uranium_ditelluride</td>
    <td>https://en.wikipedia.org/wiki/Uranium_ditelluride</td>
    <td><a href="https://scholia.toolforge.org/Q107722583">Uranium ditelluride</a> (<a href="http://www.wikidata.org/entity/Q107722583">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Rubidium_sesquioxide</td>
    <td>https://en.wikipedia.org/wiki/Rubidium_sesquioxide</td>
    <td><a href="https://scholia.toolforge.org/Q108101923">Rubidium sesquioxide</a> (<a href="http://www.wikidata.org/entity/Q108101923">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Europium(III)_chromate</td>
    <td>https://en.wikipedia.org/wiki/Europium(III)_chromate</td>
    <td><a href="https://scholia.toolforge.org/Q108486519">Europium chromate</a> (<a href="http://www.wikidata.org/entity/Q108486519">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Yttrium(II)_oxide</td>
    <td>https://en.wikipedia.org/wiki/Yttrium(II)_oxide</td>
    <td><a href="https://scholia.toolforge.org/Q108503358">yttrium(II) oxide</a> (<a href="http://www.wikidata.org/entity/Q108503358">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Erbium_acetylacetonate</td>
    <td>https://en.wikipedia.org/wiki/Erbium_acetylacetonate</td>
    <td><a href="https://scholia.toolforge.org/Q108563139">erbium acetylacetonate</a> (<a href="http://www.wikidata.org/entity/Q108563139">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Terbium_acetylacetonate</td>
    <td>https://en.wikipedia.org/wiki/Terbium_acetylacetonate</td>
    <td><a href="https://scholia.toolforge.org/Q108564774">terbium acetylacetonate</a> (<a href="http://www.wikidata.org/entity/Q108564774">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Protactinium_monoxide</td>
    <td>https://en.wikipedia.org/wiki/Protactinium_monoxide</td>
    <td><a href="https://scholia.toolforge.org/Q10863992">protactinium(II) oxide</a> (<a href="http://www.wikidata.org/entity/Q10863992">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Neptunium(VII)_oxide-hydroxide</td>
    <td>https://en.wikipedia.org/wiki/Neptunium(VII)_oxide-hydroxide</td>
    <td><a href="https://scholia.toolforge.org/Q108670885">neptunium(VII) oxide-hydroxide</a> (<a href="http://www.wikidata.org/entity/Q108670885">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Potassium_hypochromate</td>
    <td>https://en.wikipedia.org/wiki/Potassium_hypochromate</td>
    <td><a href="https://scholia.toolforge.org/Q108910775">potassium hypochromate</a> (<a href="http://www.wikidata.org/entity/Q108910775">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Potassium_nonahydridorhenate</td>
    <td>https://en.wikipedia.org/wiki/Potassium_nonahydridorhenate</td>
    <td><a href="https://scholia.toolforge.org/Q1089194">potassium nonahydridorhenate</a> (<a href="http://www.wikidata.org/entity/Q1089194">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Einsteinium(III)_bromide</td>
    <td>https://en.wikipedia.org/wiki/Einsteinium(III)_bromide</td>
    <td><a href="https://scholia.toolforge.org/Q108919658">Einsteinium(III) bromide</a> (<a href="http://www.wikidata.org/entity/Q108919658">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Potassium_octachlorodirhenate</td>
    <td>https://en.wikipedia.org/wiki/Potassium_octachlorodirhenate</td>
    <td><a href="https://scholia.toolforge.org/Q10892265">potassium octachlorodirhenate</a> (<a href="http://www.wikidata.org/entity/Q10892265">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Xenon_dioxide</td>
    <td>https://en.wikipedia.org/wiki/Xenon_dioxide</td>
    <td><a href="https://scholia.toolforge.org/Q1089242">xenon dioxide</a> (<a href="http://www.wikidata.org/entity/Q1089242">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Carbon_hexoxide</td>
    <td>https://en.wikipedia.org/wiki/Carbon_hexoxide</td>
    <td><a href="https://scholia.toolforge.org/Q10893339">carbon hexoxide</a> (<a href="http://www.wikidata.org/entity/Q10893339">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Lithium_imide</td>
    <td>https://en.wikipedia.org/wiki/Lithium_imide</td>
    <td><a href="https://scholia.toolforge.org/Q1090011">lithium imide</a> (<a href="http://www.wikidata.org/entity/Q1090011">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Strontium_nitride</td>
    <td>https://en.wikipedia.org/wiki/Strontium_nitride</td>
    <td><a href="https://scholia.toolforge.org/Q1091256">strontium nitride</a> (<a href="http://www.wikidata.org/entity/Q1091256">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Protactinium(IV)_bromide</td>
    <td>https://en.wikipedia.org/wiki/Protactinium(IV)_bromide</td>
    <td><a href="https://scholia.toolforge.org/Q10925175">protactinium(IV) bromide</a> (<a href="http://www.wikidata.org/entity/Q10925175">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Gadolinium_perrhenate</td>
    <td>https://en.wikipedia.org/wiki/Gadolinium_perrhenate</td>
    <td><a href="https://scholia.toolforge.org/Q109343064">Gadolinium perrhenate</a> (<a href="http://www.wikidata.org/entity/Q109343064">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Neodymium_perrhenate</td>
    <td>https://en.wikipedia.org/wiki/Neodymium_perrhenate</td>
    <td><a href="https://scholia.toolforge.org/Q109343065">neodymium perrhenate</a> (<a href="http://www.wikidata.org/entity/Q109343065">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Yttrocene</td>
    <td>https://en.wikipedia.org/wiki/Yttrocene</td>
    <td><a href="https://scholia.toolforge.org/Q109345373">Yttrocene</a> (<a href="http://www.wikidata.org/entity/Q109345373">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Tetramethylammonium_ozonide</td>
    <td>https://en.wikipedia.org/wiki/Tetramethylammonium_ozonide</td>
    <td><a href="https://scholia.toolforge.org/Q109592289">Tetramethylammonium ozonide</a> (<a href="http://www.wikidata.org/entity/Q109592289">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Antimony(III)_oxide_hydroxide_nitrate</td>
    <td>https://en.wikipedia.org/wiki/Antimony(III)_oxide_hydroxide_nitrate</td>
    <td><a href="https://scholia.toolforge.org/Q109609524">Antimony(III) oxide hydroxide nitrate</a> (<a href="http://www.wikidata.org/entity/Q109609524">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Nickel_niobate</td>
    <td>https://en.wikipedia.org/wiki/Nickel_niobate</td>
    <td><a href="https://scholia.toolforge.org/Q109655072">nickel niobate</a> (<a href="http://www.wikidata.org/entity/Q109655072">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Calcium(I)_chloride</td>
    <td>https://en.wikipedia.org/wiki/Calcium(I)_chloride</td>
    <td><a href="https://scholia.toolforge.org/Q1096750">calcium(I) chloride</a> (<a href="http://www.wikidata.org/entity/Q1096750">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Calcium_arsenide</td>
    <td>https://en.wikipedia.org/wiki/Calcium_arsenide</td>
    <td><a href="https://scholia.toolforge.org/Q110016491">calcium monoarsenide</a> (<a href="http://www.wikidata.org/entity/Q110016491">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Scandium_phosphide</td>
    <td>https://en.wikipedia.org/wiki/Scandium_phosphide</td>
    <td><a href="https://scholia.toolforge.org/Q110050616">scandium phosphide</a> (<a href="http://www.wikidata.org/entity/Q110050616">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Ytterbium(III)_phosphide</td>
    <td>https://en.wikipedia.org/wiki/Ytterbium(III)_phosphide</td>
    <td><a href="https://scholia.toolforge.org/Q110124725">ytterbium phosphide</a> (<a href="http://www.wikidata.org/entity/Q110124725">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Terbium_phosphide</td>
    <td>https://en.wikipedia.org/wiki/Terbium_phosphide</td>
    <td><a href="https://scholia.toolforge.org/Q110248455">terbium phosphide</a> (<a href="http://www.wikidata.org/entity/Q110248455">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Cerium_phosphide</td>
    <td>https://en.wikipedia.org/wiki/Cerium_phosphide</td>
    <td><a href="https://scholia.toolforge.org/Q110248513">Cerium phosphide</a> (<a href="http://www.wikidata.org/entity/Q110248513">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Gadolinium_phosphide</td>
    <td>https://en.wikipedia.org/wiki/Gadolinium_phosphide</td>
    <td><a href="https://scholia.toolforge.org/Q110248530">gadolinium phosphide</a> (<a href="http://www.wikidata.org/entity/Q110248530">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Holmium_phosphide</td>
    <td>https://en.wikipedia.org/wiki/Holmium_phosphide</td>
    <td><a href="https://scholia.toolforge.org/Q110253864">holmium phosphide</a> (<a href="http://www.wikidata.org/entity/Q110253864">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Lanthanum_cuprate</td>
    <td>https://en.wikipedia.org/wiki/Lanthanum_cuprate</td>
    <td><a href="https://scholia.toolforge.org/Q111012543">lanthanum cuprate</a> (<a href="http://www.wikidata.org/entity/Q111012543">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Hopeanol</td>
    <td>https://en.wikipedia.org/wiki/Hopeanol</td>
    <td><a href="https://scholia.toolforge.org/Q111165883">Hopeanol</a> (<a href="http://www.wikidata.org/entity/Q111165883">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Neodymium_nickelate</td>
    <td>https://en.wikipedia.org/wiki/Neodymium_nickelate</td>
    <td><a href="https://scholia.toolforge.org/Q111281884">Neodymium nickelate</a> (<a href="http://www.wikidata.org/entity/Q111281884">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Copper_naproxen</td>
    <td>https://en.wikipedia.org/wiki/Copper_naproxen</td>
    <td><a href="https://scholia.toolforge.org/Q111661599">copper naproxen</a> (<a href="http://www.wikidata.org/entity/Q111661599">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Blastmycin</td>
    <td>https://en.wikipedia.org/wiki/Blastmycin</td>
    <td><a href="https://scholia.toolforge.org/Q112425399">blastmycin</a> (<a href="http://www.wikidata.org/entity/Q112425399">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Capomycin</td>
    <td>https://en.wikipedia.org/wiki/Capomycin</td>
    <td><a href="https://scholia.toolforge.org/Q112672126">Capomycin</a> (<a href="http://www.wikidata.org/entity/Q112672126">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Pertechnetyl_fluoride</td>
    <td>https://en.wikipedia.org/wiki/Pertechnetyl_fluoride</td>
    <td><a href="https://scholia.toolforge.org/Q112742427">pertechnetyl fluoride</a> (<a href="http://www.wikidata.org/entity/Q112742427">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Caesium_enneabromodibismuthate</td>
    <td>https://en.wikipedia.org/wiki/Caesium_enneabromodibismuthate</td>
    <td><a href="https://scholia.toolforge.org/Q112743479">tricesium nonabromodibismuthate</a> (<a href="http://www.wikidata.org/entity/Q112743479">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Disodium_enneaborate</td>
    <td>https://en.wikipedia.org/wiki/Disodium_enneaborate</td>
    <td><a href="https://scholia.toolforge.org/Q113039153">Disodium enneaborate</a> (<a href="http://www.wikidata.org/entity/Q113039153">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Lithium_tritelluride</td>
    <td>https://en.wikipedia.org/wiki/Lithium_tritelluride</td>
    <td><a href="https://scholia.toolforge.org/Q113130309">lithium tritelluride</a> (<a href="http://www.wikidata.org/entity/Q113130309">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Holmium_acetylacetonate</td>
    <td>https://en.wikipedia.org/wiki/Holmium_acetylacetonate</td>
    <td><a href="https://scholia.toolforge.org/Q113137820">Holmium acetylacetonate</a> (<a href="http://www.wikidata.org/entity/Q113137820">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Praseodymium(V)_oxide_nitride</td>
    <td>https://en.wikipedia.org/wiki/Praseodymium(V)_oxide_nitride</td>
    <td><a href="https://scholia.toolforge.org/Q113142445">Praseodymium(V) oxide nitride</a> (<a href="http://www.wikidata.org/entity/Q113142445">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Praseodymium_orthoscandate</td>
    <td>https://en.wikipedia.org/wiki/Praseodymium_orthoscandate</td>
    <td><a href="https://scholia.toolforge.org/Q113157151">Praseodymium orthoscandate</a> (<a href="http://www.wikidata.org/entity/Q113157151">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Trisodium_pentaborate</td>
    <td>https://en.wikipedia.org/wiki/Trisodium_pentaborate</td>
    <td><a href="https://scholia.toolforge.org/Q113371966">Trisodium pentaborate</a> (<a href="http://www.wikidata.org/entity/Q113371966">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Hafnium_carbonitride</td>
    <td>https://en.wikipedia.org/wiki/Hafnium_carbonitride</td>
    <td><a href="https://scholia.toolforge.org/Q113514900">hafnium carbonitride</a> (<a href="http://www.wikidata.org/entity/Q113514900">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/ISAM-140</td>
    <td>https://en.wikipedia.org/wiki/ISAM-140</td>
    <td><a href="https://scholia.toolforge.org/Q113540683">ISAM-140</a> (<a href="http://www.wikidata.org/entity/Q113540683">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Monostrontium_ruthenate</td>
    <td>https://en.wikipedia.org/wiki/Monostrontium_ruthenate</td>
    <td><a href="https://scholia.toolforge.org/Q113662980">Monostrontium ruthenate</a> (<a href="http://www.wikidata.org/entity/Q113662980">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Caesium_tribromide</td>
    <td>https://en.wikipedia.org/wiki/Caesium_tribromide</td>
    <td><a href="https://scholia.toolforge.org/Q113826923">Caesium tribromide</a> (<a href="http://www.wikidata.org/entity/Q113826923">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Curium(III)_fluoride</td>
    <td>https://en.wikipedia.org/wiki/Curium(III)_fluoride</td>
    <td><a href="https://scholia.toolforge.org/Q1144604">curium(III) fluoride</a> (<a href="http://www.wikidata.org/entity/Q1144604">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Curium(III)_chloride</td>
    <td>https://en.wikipedia.org/wiki/Curium(III)_chloride</td>
    <td><a href="https://scholia.toolforge.org/Q1144605">curium(III) chloride</a> (<a href="http://www.wikidata.org/entity/Q1144605">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Curium(III)_iodide</td>
    <td>https://en.wikipedia.org/wiki/Curium(III)_iodide</td>
    <td><a href="https://scholia.toolforge.org/Q1144608">curium(III) iodide</a> (<a href="http://www.wikidata.org/entity/Q1144608">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Curium(IV)_fluoride</td>
    <td>https://en.wikipedia.org/wiki/Curium(IV)_fluoride</td>
    <td><a href="https://scholia.toolforge.org/Q1144613">curium(IV) fluoride</a> (<a href="http://www.wikidata.org/entity/Q1144613">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Curium(IV)_oxide</td>
    <td>https://en.wikipedia.org/wiki/Curium(IV)_oxide</td>
    <td><a href="https://scholia.toolforge.org/Q1144615">curium(IV) oxide</a> (<a href="http://www.wikidata.org/entity/Q1144615">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Cobalt(II)_azide</td>
    <td>https://en.wikipedia.org/wiki/Cobalt(II)_azide</td>
    <td><a href="https://scholia.toolforge.org/Q114836185">Cobalt(II) azide</a> (<a href="http://www.wikidata.org/entity/Q114836185">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Nickel_azide</td>
    <td>https://en.wikipedia.org/wiki/Nickel_azide</td>
    <td><a href="https://scholia.toolforge.org/Q114836251">Nickel azide</a> (<a href="http://www.wikidata.org/entity/Q114836251">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Dicaesium_silver_hexabromobismuthate</td>
    <td>https://en.wikipedia.org/wiki/Dicaesium_silver_hexabromobismuthate</td>
    <td><a href="https://scholia.toolforge.org/Q115604750">dicaesium silver hexabromobismuthate</a> (<a href="http://www.wikidata.org/entity/Q115604750">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Chloromethyl_methyl_sulfide</td>
    <td>https://en.wikipedia.org/wiki/Chloromethyl_methyl_sulfide</td>
    <td><a href="https://scholia.toolforge.org/Q115641905">Chloromethyl methyl sulfide</a> (<a href="http://www.wikidata.org/entity/Q115641905">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Bis(triphenylphosphineoxide)_manganese(III)_chloride</td>
    <td>https://en.wikipedia.org/wiki/Bis(triphenylphosphineoxide)_manganese(III)_chloride</td>
    <td><a href="https://scholia.toolforge.org/Q115791849">bis(triphenylphosphineoxide) manganese(III) chloride</a> (<a href="http://www.wikidata.org/entity/Q115791849">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Triptonide</td>
    <td>https://en.wikipedia.org/wiki/Triptonide</td>
    <td><a href="https://scholia.toolforge.org/Q115803279">Triptonide</a> (<a href="http://www.wikidata.org/entity/Q115803279">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Colanic_acid</td>
    <td>https://en.wikipedia.org/wiki/Colanic_acid</td>
    <td><a href="https://scholia.toolforge.org/Q115939884">Colanic acid</a> (<a href="http://www.wikidata.org/entity/Q115939884">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Diethyl_dixanthogen_disulfide</td>
    <td>https://en.wikipedia.org/wiki/Diethyl_dixanthogen_disulfide</td>
    <td><a href="https://scholia.toolforge.org/Q115945765">Diethyl dixanthogen disulfide</a> (<a href="http://www.wikidata.org/entity/Q115945765">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Bis(2-chloroethyl)sulfide</td>
    <td>https://en.wikipedia.org/wiki/Bis(2-chloroethyl)sulfide</td>
    <td><a href="https://scholia.toolforge.org/Q116169914">Bis(2-chloroethyl)sulfide</a> (<a href="http://www.wikidata.org/entity/Q116169914">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Copper_ditelluride</td>
    <td>https://en.wikipedia.org/wiki/Copper_ditelluride</td>
    <td><a href="https://scholia.toolforge.org/Q116762240">copper ditelluride</a> (<a href="http://www.wikidata.org/entity/Q116762240">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Iron_bis(diethyldithiocarbamate)</td>
    <td>https://en.wikipedia.org/wiki/Iron_bis(diethyldithiocarbamate)</td>
    <td><a href="https://scholia.toolforge.org/Q117090114">iron bis(diethyldithiocarbamate)</a> (<a href="http://www.wikidata.org/entity/Q117090114">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/6-Aminoquinolyl-N-hydroxysuccinimidyl_carbamate</td>
    <td>https://en.wikipedia.org/wiki/6-Aminoquinolyl-N-hydroxysuccinimidyl_carbamate</td>
    <td><a href="https://scholia.toolforge.org/Q117305465">6-Aminoquinolyl-N-hydroxysuccinimidyl carbamate</a> (<a href="http://www.wikidata.org/entity/Q117305465">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Gold(III)_phosphate</td>
    <td>https://en.wikipedia.org/wiki/Gold(III)_phosphate</td>
    <td><a href="https://scholia.toolforge.org/Q117354168">gold(III) phosphate</a> (<a href="http://www.wikidata.org/entity/Q117354168">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Tribromine_octoxide</td>
    <td>https://en.wikipedia.org/wiki/Tribromine_octoxide</td>
    <td><a href="https://scholia.toolforge.org/Q118501988">tribromine octoxide</a> (<a href="http://www.wikidata.org/entity/Q118501988">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Terbium(III)_perchlorate</td>
    <td>https://en.wikipedia.org/wiki/Terbium(III)_perchlorate</td>
    <td><a href="https://scholia.toolforge.org/Q118915987">terbium(III) perchlorate</a> (<a href="http://www.wikidata.org/entity/Q118915987">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Silylgermane</td>
    <td>https://en.wikipedia.org/wiki/Silylgermane</td>
    <td><a href="https://scholia.toolforge.org/Q119149766">Silylgermane</a> (<a href="http://www.wikidata.org/entity/Q119149766">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Samarium(III)_oxyiodide</td>
    <td>https://en.wikipedia.org/wiki/Samarium(III)_oxyiodide</td>
    <td><a href="https://scholia.toolforge.org/Q119806610">Samarium oxyiodide</a> (<a href="http://www.wikidata.org/entity/Q119806610">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Holmium(III)_selenide</td>
    <td>https://en.wikipedia.org/wiki/Holmium(III)_selenide</td>
    <td><a href="https://scholia.toolforge.org/Q119844063">holmium(III) selenide</a> (<a href="http://www.wikidata.org/entity/Q119844063">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Europium(III)_telluride</td>
    <td>https://en.wikipedia.org/wiki/Europium(III)_telluride</td>
    <td><a href="https://scholia.toolforge.org/Q119982954">europium(III) telluride</a> (<a href="http://www.wikidata.org/entity/Q119982954">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Sodium_astatide</td>
    <td>https://en.wikipedia.org/wiki/Sodium_astatide</td>
    <td><a href="https://scholia.toolforge.org/Q119991664">sodium astatide</a> (<a href="http://www.wikidata.org/entity/Q119991664">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Molybdenum_oxytetrafluoride</td>
    <td>https://en.wikipedia.org/wiki/Molybdenum_oxytetrafluoride</td>
    <td><a href="https://scholia.toolforge.org/Q120023228">Molybdenum oxytetrafluoride</a> (<a href="http://www.wikidata.org/entity/Q120023228">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Molybdenum_difluoride_dioxide</td>
    <td>https://en.wikipedia.org/wiki/Molybdenum_difluoride_dioxide</td>
    <td><a href="https://scholia.toolforge.org/Q120069011">Molybdenum difluoride dioxide</a> (<a href="http://www.wikidata.org/entity/Q120069011">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Rhenium_dioxide_trifluoride</td>
    <td>https://en.wikipedia.org/wiki/Rhenium_dioxide_trifluoride</td>
    <td><a href="https://scholia.toolforge.org/Q120176317">Rhenium dioxide trifluoride</a> (<a href="http://www.wikidata.org/entity/Q120176317">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Vanadium_dioxide_fluoride</td>
    <td>https://en.wikipedia.org/wiki/Vanadium_dioxide_fluoride</td>
    <td><a href="https://scholia.toolforge.org/Q120208234">vanadium dioxide fluoride</a> (<a href="http://www.wikidata.org/entity/Q120208234">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Hassium_tetroxide</td>
    <td>https://en.wikipedia.org/wiki/Hassium_tetroxide</td>
    <td><a href="https://scholia.toolforge.org/Q12043380">hassium oxide</a> (<a href="http://www.wikidata.org/entity/Q12043380">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Lutetium_acetylacetonate</td>
    <td>https://en.wikipedia.org/wiki/Lutetium_acetylacetonate</td>
    <td><a href="https://scholia.toolforge.org/Q120436633">lutetium acetylacetonate</a> (<a href="http://www.wikidata.org/entity/Q120436633">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Einsteinium_hexafluoride</td>
    <td>https://en.wikipedia.org/wiki/Einsteinium_hexafluoride</td>
    <td><a href="https://scholia.toolforge.org/Q120491871">einsteinium hexafluoride</a> (<a href="http://www.wikidata.org/entity/Q120491871">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Einsteinium_tetrafluoride</td>
    <td>https://en.wikipedia.org/wiki/Einsteinium_tetrafluoride</td>
    <td><a href="https://scholia.toolforge.org/Q120491882">einsteinium tetrafluoride</a> (<a href="http://www.wikidata.org/entity/Q120491882">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Einsteinium_trifluoride</td>
    <td>https://en.wikipedia.org/wiki/Einsteinium_trifluoride</td>
    <td><a href="https://scholia.toolforge.org/Q120491892">einsteinium fluoride</a> (<a href="http://www.wikidata.org/entity/Q120491892">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Berkelium(III)_oxybromide</td>
    <td>https://en.wikipedia.org/wiki/Berkelium(III)_oxybromide</td>
    <td><a href="https://scholia.toolforge.org/Q120736133">berkelium(III) oxybromide</a> (<a href="http://www.wikidata.org/entity/Q120736133">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Californium(III)_oxyiodide</td>
    <td>https://en.wikipedia.org/wiki/Californium(III)_oxyiodide</td>
    <td><a href="https://scholia.toolforge.org/Q120736136">californium(III) oxyiodide</a> (<a href="http://www.wikidata.org/entity/Q120736136">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Californium(III)_oxybromide</td>
    <td>https://en.wikipedia.org/wiki/Californium(III)_oxybromide</td>
    <td><a href="https://scholia.toolforge.org/Q120736138">californium(III) oxybromide</a> (<a href="http://www.wikidata.org/entity/Q120736138">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Berkelium(III)_oxychloride</td>
    <td>https://en.wikipedia.org/wiki/Berkelium(III)_oxychloride</td>
    <td><a href="https://scholia.toolforge.org/Q120736140">berkelium(III) oxychloride</a> (<a href="http://www.wikidata.org/entity/Q120736140">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Einsteinium_oxychloride</td>
    <td>https://en.wikipedia.org/wiki/Einsteinium_oxychloride</td>
    <td><a href="https://scholia.toolforge.org/Q120736143">einsteinium oxychloride</a> (<a href="http://www.wikidata.org/entity/Q120736143">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Seaborgium_hexacarbonyl</td>
    <td>https://en.wikipedia.org/wiki/Seaborgium_hexacarbonyl</td>
    <td><a href="https://scholia.toolforge.org/Q120736146">seaborgium hexacarbonyl</a> (<a href="http://www.wikidata.org/entity/Q120736146">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Triiron_ditin_intermetallic</td>
    <td>https://en.wikipedia.org/wiki/Triiron_ditin_intermetallic</td>
    <td><a href="https://scholia.toolforge.org/Q122973528">Triiron ditin intermetallic</a> (<a href="http://www.wikidata.org/entity/Q122973528">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Tris(bipyridine)iron(II)_chloride</td>
    <td>https://en.wikipedia.org/wiki/Tris(bipyridine)iron(II)_chloride</td>
    <td><a href="https://scholia.toolforge.org/Q123114540">Tris(bipyridine)iron(II) chloride</a> (<a href="http://www.wikidata.org/entity/Q123114540">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Dithionitronium_hexafluoroarsenate</td>
    <td>https://en.wikipedia.org/wiki/Dithionitronium_hexafluoroarsenate</td>
    <td><a href="https://scholia.toolforge.org/Q123114860">Dithionitronium hexafluoroarsenate</a> (<a href="http://www.wikidata.org/entity/Q123114860">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/ZGN-1061</td>
    <td>https://en.wikipedia.org/wiki/ZGN-1061</td>
    <td><a href="https://scholia.toolforge.org/Q123220843">ZGN-1061</a> (<a href="http://www.wikidata.org/entity/Q123220843">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Selenium_tetraazide</td>
    <td>https://en.wikipedia.org/wiki/Selenium_tetraazide</td>
    <td><a href="https://scholia.toolforge.org/Q123330359">selenium tetraazide</a> (<a href="http://www.wikidata.org/entity/Q123330359">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Tellurium_tetraazide</td>
    <td>https://en.wikipedia.org/wiki/Tellurium_tetraazide</td>
    <td><a href="https://scholia.toolforge.org/Q123330670">tellurium tetraazide</a> (<a href="http://www.wikidata.org/entity/Q123330670">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Chloryl_tetraperchloratoaurate</td>
    <td>https://en.wikipedia.org/wiki/Chloryl_tetraperchloratoaurate</td>
    <td><a href="https://scholia.toolforge.org/Q123367213">Chloryl tetraperchloratoaurate</a> (<a href="http://www.wikidata.org/entity/Q123367213">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Neodymium(II)_fluoride</td>
    <td>https://en.wikipedia.org/wiki/Neodymium(II)_fluoride</td>
    <td><a href="https://scholia.toolforge.org/Q123982358">neodymium difluoride</a> (<a href="http://www.wikidata.org/entity/Q123982358">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Minzasolmin</td>
    <td>https://en.wikipedia.org/wiki/Minzasolmin</td>
    <td><a href="https://scholia.toolforge.org/Q123982718">Minzasolmin</a> (<a href="http://www.wikidata.org/entity/Q123982718">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Rubidium_germanium_iodide</td>
    <td>https://en.wikipedia.org/wiki/Rubidium_germanium_iodide</td>
    <td><a href="https://scholia.toolforge.org/Q124217015">Rubidium germanium iodide</a> (<a href="http://www.wikidata.org/entity/Q124217015">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Cobalt(II)_cyanate</td>
    <td>https://en.wikipedia.org/wiki/Cobalt(II)_cyanate</td>
    <td><a href="https://scholia.toolforge.org/Q124338835">Cobalt(II) cyanate</a> (<a href="http://www.wikidata.org/entity/Q124338835">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Potassium_ferrooxalate</td>
    <td>https://en.wikipedia.org/wiki/Potassium_ferrooxalate</td>
    <td><a href="https://scholia.toolforge.org/Q12438852">potassium ferrooxalate</a> (<a href="http://www.wikidata.org/entity/Q12438852">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Erbium(III)_telluride</td>
    <td>https://en.wikipedia.org/wiki/Erbium(III)_telluride</td>
    <td><a href="https://scholia.toolforge.org/Q124395417">Erbium(III) telluride</a> (<a href="http://www.wikidata.org/entity/Q124395417">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Einsteinium(II)_bromide</td>
    <td>https://en.wikipedia.org/wiki/Einsteinium(II)_bromide</td>
    <td><a href="https://scholia.toolforge.org/Q124397524">einsteinium(II) bromide</a> (<a href="http://www.wikidata.org/entity/Q124397524">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Salsolinol</td>
    <td>https://en.wikipedia.org/wiki/Salsolinol</td>
    <td><a href="https://scholia.toolforge.org/Q124399707">Salsolinol</a> (<a href="http://www.wikidata.org/entity/Q124399707">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Einsteinium(II)_iodide</td>
    <td>https://en.wikipedia.org/wiki/Einsteinium(II)_iodide</td>
    <td><a href="https://scholia.toolforge.org/Q124465844">Einsteinium(II) iodide</a> (<a href="http://www.wikidata.org/entity/Q124465844">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Chromium(IV)_bromide</td>
    <td>https://en.wikipedia.org/wiki/Chromium(IV)_bromide</td>
    <td><a href="https://scholia.toolforge.org/Q124625864">chromium(IV) bromide</a> (<a href="http://www.wikidata.org/entity/Q124625864">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Americium_trihydride</td>
    <td>https://en.wikipedia.org/wiki/Americium_trihydride</td>
    <td><a href="https://scholia.toolforge.org/Q124668065">Americium trihydride</a> (<a href="http://www.wikidata.org/entity/Q124668065">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Lithium_hexafluorozirconate</td>
    <td>https://en.wikipedia.org/wiki/Lithium_hexafluorozirconate</td>
    <td><a href="https://scholia.toolforge.org/Q124669432">Lithium hexafluorozirconate</a> (<a href="http://www.wikidata.org/entity/Q124669432">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Sodium_hexafluorotitanate</td>
    <td>https://en.wikipedia.org/wiki/Sodium_hexafluorotitanate</td>
    <td><a href="https://scholia.toolforge.org/Q124683391">Sodium hexafluorotitanate</a> (<a href="http://www.wikidata.org/entity/Q124683391">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Lithium_hexafluorotitanate</td>
    <td>https://en.wikipedia.org/wiki/Lithium_hexafluorotitanate</td>
    <td><a href="https://scholia.toolforge.org/Q124692807">Lithium hexafluorotitanate</a> (<a href="http://www.wikidata.org/entity/Q124692807">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/5,7-Dihydroxy-6-methoxy-2-(4-phenoxyphenyl)chromen-4-one</td>
    <td>https://en.wikipedia.org/wiki/5,7-Dihydroxy-6-methoxy-2-(4-phenoxyphenyl)chromen-4-one</td>
    <td><a href="https://scholia.toolforge.org/Q124727354">5,7-dihydroxy-6-methoxy-2-(4-phenoxyphenyl)chromen-4-one</a> (<a href="http://www.wikidata.org/entity/Q124727354">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Hexakis(trimethylphosphine)tungsten</td>
    <td>https://en.wikipedia.org/wiki/Hexakis(trimethylphosphine)tungsten</td>
    <td><a href="https://scholia.toolforge.org/Q124741741">Hexakis(trimethylphosphine)tungsten</a> (<a href="http://www.wikidata.org/entity/Q124741741">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Tin_mesoporphyrin</td>
    <td>https://en.wikipedia.org/wiki/Tin_mesoporphyrin</td>
    <td><a href="https://scholia.toolforge.org/Q124758880">Tin mesoporphyrin</a> (<a href="http://www.wikidata.org/entity/Q124758880">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Caesium_zirconate</td>
    <td>https://en.wikipedia.org/wiki/Caesium_zirconate</td>
    <td><a href="https://scholia.toolforge.org/Q124804452">Caesium zirconate</a> (<a href="http://www.wikidata.org/entity/Q124804452">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Trimesityliridium</td>
    <td>https://en.wikipedia.org/wiki/Trimesityliridium</td>
    <td><a href="https://scholia.toolforge.org/Q124879955">Trimesityliridium</a> (<a href="http://www.wikidata.org/entity/Q124879955">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Dichlorotrimethyltantalum</td>
    <td>https://en.wikipedia.org/wiki/Dichlorotrimethyltantalum</td>
    <td><a href="https://scholia.toolforge.org/Q124966373">Dichlorotrimethyltantalum</a> (<a href="http://www.wikidata.org/entity/Q124966373">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Praseodymium(III)_iodate</td>
    <td>https://en.wikipedia.org/wiki/Praseodymium(III)_iodate</td>
    <td><a href="https://scholia.toolforge.org/Q124978530">Praseodymium(III) iodate</a> (<a href="http://www.wikidata.org/entity/Q124978530">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Promethium_iodate</td>
    <td>https://en.wikipedia.org/wiki/Promethium_iodate</td>
    <td><a href="https://scholia.toolforge.org/Q124983944">promethium iodate</a> (<a href="http://www.wikidata.org/entity/Q124983944">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Zirconium_monophosphide</td>
    <td>https://en.wikipedia.org/wiki/Zirconium_monophosphide</td>
    <td><a href="https://scholia.toolforge.org/Q125019468">Zirconium monophosphide</a> (<a href="http://www.wikidata.org/entity/Q125019468">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Tin(IV)_iodate</td>
    <td>https://en.wikipedia.org/wiki/Tin(IV)_iodate</td>
    <td><a href="https://scholia.toolforge.org/Q125022653">Tin(IV) iodate</a> (<a href="http://www.wikidata.org/entity/Q125022653">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Macrophage-activating_lipopeptide_2</td>
    <td>https://en.wikipedia.org/wiki/Macrophage-activating_lipopeptide_2</td>
    <td><a href="https://scholia.toolforge.org/Q125029743">Macrophage-activating lipopeptide 2</a> (<a href="http://www.wikidata.org/entity/Q125029743">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Zirconium_diphosphide</td>
    <td>https://en.wikipedia.org/wiki/Zirconium_diphosphide</td>
    <td><a href="https://scholia.toolforge.org/Q125101695">Zirconium diphosphide</a> (<a href="http://www.wikidata.org/entity/Q125101695">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Tris(silox)tantalum</td>
    <td>https://en.wikipedia.org/wiki/Tris(silox)tantalum</td>
    <td><a href="https://scholia.toolforge.org/Q125121325">Tris(silox)tantalum</a> (<a href="http://www.wikidata.org/entity/Q125121325">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Thorium_heptaphosphide</td>
    <td>https://en.wikipedia.org/wiki/Thorium_heptaphosphide</td>
    <td><a href="https://scholia.toolforge.org/Q125243673">Thorium heptaphosphide</a> (<a href="http://www.wikidata.org/entity/Q125243673">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Thorium_triiodide</td>
    <td>https://en.wikipedia.org/wiki/Thorium_triiodide</td>
    <td><a href="https://scholia.toolforge.org/Q125312061">Thorium triiodide</a> (<a href="http://www.wikidata.org/entity/Q125312061">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Palladium(II)_perchlorate</td>
    <td>https://en.wikipedia.org/wiki/Palladium(II)_perchlorate</td>
    <td><a href="https://scholia.toolforge.org/Q125935714">Palladium(II) perchlorate</a> (<a href="http://www.wikidata.org/entity/Q125935714">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/QL_sulfide</td>
    <td>https://en.wikipedia.org/wiki/QL_sulfide</td>
    <td><a href="https://scholia.toolforge.org/Q125946407">QL sulfide</a> (<a href="http://www.wikidata.org/entity/Q125946407">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Holmium_bismuthide</td>
    <td>https://en.wikipedia.org/wiki/Holmium_bismuthide</td>
    <td><a href="https://scholia.toolforge.org/Q126489170">Holmium bismuthide</a> (<a href="http://www.wikidata.org/entity/Q126489170">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Barium_hexafluorogermanate</td>
    <td>https://en.wikipedia.org/wiki/Barium_hexafluorogermanate</td>
    <td><a href="https://scholia.toolforge.org/Q126719726">Barium hexafluorogermanate</a> (<a href="http://www.wikidata.org/entity/Q126719726">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Lithium_hexafluorostannate</td>
    <td>https://en.wikipedia.org/wiki/Lithium_hexafluorostannate</td>
    <td><a href="https://scholia.toolforge.org/Q126895431">Lithium hexafluorostannate</a> (<a href="http://www.wikidata.org/entity/Q126895431">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Dimethylaziridine_carboxylic_acid</td>
    <td>https://en.wikipedia.org/wiki/Dimethylaziridine_carboxylic_acid</td>
    <td><a href="https://scholia.toolforge.org/Q127684925">Dimethyl aziridine carboxylic acid</a> (<a href="http://www.wikidata.org/entity/Q127684925">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Technetium(IV)_sulfide</td>
    <td>https://en.wikipedia.org/wiki/Technetium(IV)_sulfide</td>
    <td><a href="https://scholia.toolforge.org/Q127697781">Technetium(IV) sulfide</a> (<a href="http://www.wikidata.org/entity/Q127697781">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/1,2,3,4-Butanetetracarboxylic_acid</td>
    <td>https://en.wikipedia.org/wiki/1,2,3,4-Butanetetracarboxylic_acid</td>
    <td><a href="https://scholia.toolforge.org/Q128080814">1,2,3,4-Butanetetracarboxylic acid</a> (<a href="http://www.wikidata.org/entity/Q128080814">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Caesium_fluoroaluminate</td>
    <td>https://en.wikipedia.org/wiki/Caesium_fluoroaluminate</td>
    <td><a href="https://scholia.toolforge.org/Q128217596">Caesium fluoroaluminate</a> (<a href="http://www.wikidata.org/entity/Q128217596">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Promethium_monosulfide</td>
    <td>https://en.wikipedia.org/wiki/Promethium_monosulfide</td>
    <td><a href="https://scholia.toolforge.org/Q128288990">Promethium monosulfide</a> (<a href="http://www.wikidata.org/entity/Q128288990">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Terbium_monosulfide</td>
    <td>https://en.wikipedia.org/wiki/Terbium_monosulfide</td>
    <td><a href="https://scholia.toolforge.org/Q128302029">Terbium monosulfide</a> (<a href="http://www.wikidata.org/entity/Q128302029">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Zirconium(II)_iodide</td>
    <td>https://en.wikipedia.org/wiki/Zirconium(II)_iodide</td>
    <td><a href="https://scholia.toolforge.org/Q128304532">Zirconium(II) iodide</a> (<a href="http://www.wikidata.org/entity/Q128304532">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Calcium(I)_fluoride</td>
    <td>https://en.wikipedia.org/wiki/Calcium(I)_fluoride</td>
    <td><a href="https://scholia.toolforge.org/Q128693368">calcium(I) fluoride</a> (<a href="http://www.wikidata.org/entity/Q128693368">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Lithium_hexafluoroaluminate</td>
    <td>https://en.wikipedia.org/wiki/Lithium_hexafluoroaluminate</td>
    <td><a href="https://scholia.toolforge.org/Q129501559">Lithium hexafluoroaluminate</a> (<a href="http://www.wikidata.org/entity/Q129501559">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Ammonium_hexafluoroferrate</td>
    <td>https://en.wikipedia.org/wiki/Ammonium_hexafluoroferrate</td>
    <td><a href="https://scholia.toolforge.org/Q129677013">Ammonium hexafluoroferrate</a> (<a href="http://www.wikidata.org/entity/Q129677013">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Sorbitan_monopalmitate</td>
    <td>https://en.wikipedia.org/wiki/Sorbitan_monopalmitate</td>
    <td><a href="https://scholia.toolforge.org/Q1300070">sorbitan monopalmitate</a> (<a href="http://www.wikidata.org/entity/Q1300070">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/CGP-39551</td>
    <td>https://en.wikipedia.org/wiki/CGP-39551</td>
    <td><a href="https://scholia.toolforge.org/Q130213829">CGP-39551</a> (<a href="http://www.wikidata.org/entity/Q130213829">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Ammonium_hexafluorostannate</td>
    <td>https://en.wikipedia.org/wiki/Ammonium_hexafluorostannate</td>
    <td><a href="https://scholia.toolforge.org/Q130240120">Ammonium hexafluorostannate</a> (<a href="http://www.wikidata.org/entity/Q130240120">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Ammonium_hexafluorochromate</td>
    <td>https://en.wikipedia.org/wiki/Ammonium_hexafluorochromate</td>
    <td><a href="https://scholia.toolforge.org/Q130244313">Ammonium hexafluorochromate</a> (<a href="http://www.wikidata.org/entity/Q130244313">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Ammonium_hexafluorogermanate</td>
    <td>https://en.wikipedia.org/wiki/Ammonium_hexafluorogermanate</td>
    <td><a href="https://scholia.toolforge.org/Q130283854">Ammonium hexafluorogermanate</a> (<a href="http://www.wikidata.org/entity/Q130283854">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Ammonium_hexafluoroniobate</td>
    <td>https://en.wikipedia.org/wiki/Ammonium_hexafluoroniobate</td>
    <td><a href="https://scholia.toolforge.org/Q130302284">Ammonium hexafluoroniobate</a> (<a href="http://www.wikidata.org/entity/Q130302284">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Ammonium_hexafluorouranate</td>
    <td>https://en.wikipedia.org/wiki/Ammonium_hexafluorouranate</td>
    <td><a href="https://scholia.toolforge.org/Q130377200">Ammonium hexafluorouranate</a> (<a href="http://www.wikidata.org/entity/Q130377200">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Ammonium_hexafluororhenate</td>
    <td>https://en.wikipedia.org/wiki/Ammonium_hexafluororhenate</td>
    <td><a href="https://scholia.toolforge.org/Q130386378">Ammonium hexafluororhenate</a> (<a href="http://www.wikidata.org/entity/Q130386378">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Ammonium_hexachlororhenate</td>
    <td>https://en.wikipedia.org/wiki/Ammonium_hexachlororhenate</td>
    <td><a href="https://scholia.toolforge.org/Q130390579">Ammonium hexachlororhenate</a> (<a href="http://www.wikidata.org/entity/Q130390579">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Potassium_tetraiodoplatinate</td>
    <td>https://en.wikipedia.org/wiki/Potassium_tetraiodoplatinate</td>
    <td><a href="https://scholia.toolforge.org/Q130425991">Potassium tetraiodoplatinate</a> (<a href="http://www.wikidata.org/entity/Q130425991">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Ammonium_hexafluorotantalate</td>
    <td>https://en.wikipedia.org/wiki/Ammonium_hexafluorotantalate</td>
    <td><a href="https://scholia.toolforge.org/Q130541442">Ammonium hexafluorotantalate</a> (<a href="http://www.wikidata.org/entity/Q130541442">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/TH-030418</td>
    <td>https://en.wikipedia.org/wiki/TH-030418</td>
    <td><a href="https://scholia.toolforge.org/Q130902295">TH-030418</a> (<a href="http://www.wikidata.org/entity/Q130902295">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/ImKTX58</td>
    <td>https://en.wikipedia.org/wiki/ImKTX58</td>
    <td><a href="https://scholia.toolforge.org/Q130974597">ImKTX58</a> (<a href="http://www.wikidata.org/entity/Q130974597">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Hg1_(toxin)</td>
    <td>https://en.wikipedia.org/wiki/Hg1_(toxin)</td>
    <td><a href="https://scholia.toolforge.org/Q130974637">Hg1</a> (<a href="http://www.wikidata.org/entity/Q130974637">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Alternan</td>
    <td>https://en.wikipedia.org/wiki/Alternan</td>
    <td><a href="https://scholia.toolforge.org/Q131007833">Alternan</a> (<a href="http://www.wikidata.org/entity/Q131007833">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/4-Trifluoromethylbenzaldehyde</td>
    <td>https://en.wikipedia.org/wiki/4-Trifluoromethylbenzaldehyde</td>
    <td><a href="https://scholia.toolforge.org/Q131100988">4-Trifluoromethylbenzaldehyde</a> (<a href="http://www.wikidata.org/entity/Q131100988">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Gallium_monofluoride</td>
    <td>https://en.wikipedia.org/wiki/Gallium_monofluoride</td>
    <td><a href="https://scholia.toolforge.org/Q131238369">Gallium monofluoride</a> (<a href="http://www.wikidata.org/entity/Q131238369">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/MC-2973</td>
    <td>https://en.wikipedia.org/wiki/MC-2973</td>
    <td><a href="https://scholia.toolforge.org/Q131286322">MC-2973</a> (<a href="http://www.wikidata.org/entity/Q131286322">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Allothreonine</td>
    <td>https://en.wikipedia.org/wiki/Allothreonine</td>
    <td><a href="https://scholia.toolforge.org/Q131314266">Allothreonine</a> (<a href="http://www.wikidata.org/entity/Q131314266">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Dibromo_neopentyl_glycol_diglycidyl_ether</td>
    <td>https://en.wikipedia.org/wiki/Dibromo_neopentyl_glycol_diglycidyl_ether</td>
    <td><a href="https://scholia.toolforge.org/Q131353973">Dibromo neopentyl glycol diglycidyl ether</a> (<a href="http://www.wikidata.org/entity/Q131353973">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Zirconium_silicon_sulfide</td>
    <td>https://en.wikipedia.org/wiki/Zirconium_silicon_sulfide</td>
    <td><a href="https://scholia.toolforge.org/Q131438721">zirconium silicon sulfide</a> (<a href="http://www.wikidata.org/entity/Q131438721">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Silver_hypobromite</td>
    <td>https://en.wikipedia.org/wiki/Silver_hypobromite</td>
    <td><a href="https://scholia.toolforge.org/Q131459729">Silver hypobromite</a> (<a href="http://www.wikidata.org/entity/Q131459729">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Silver_hypoiodite</td>
    <td>https://en.wikipedia.org/wiki/Silver_hypoiodite</td>
    <td><a href="https://scholia.toolforge.org/Q131465604">Silver hypoiodite</a> (<a href="http://www.wikidata.org/entity/Q131465604">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Dicalcium_ruthenate</td>
    <td>https://en.wikipedia.org/wiki/Dicalcium_ruthenate</td>
    <td><a href="https://scholia.toolforge.org/Q131470856">Dicalcium ruthenate</a> (<a href="http://www.wikidata.org/entity/Q131470856">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Europium_barium_titanate</td>
    <td>https://en.wikipedia.org/wiki/Europium_barium_titanate</td>
    <td><a href="https://scholia.toolforge.org/Q131540324">barium europium(II) dititanium(IV) oxide</a> (<a href="http://www.wikidata.org/entity/Q131540324">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Ammonium_pentaborate</td>
    <td>https://en.wikipedia.org/wiki/Ammonium_pentaborate</td>
    <td><a href="https://scholia.toolforge.org/Q132830097">Ammonium pentaborate</a> (<a href="http://www.wikidata.org/entity/Q132830097">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Cyclopentadienyliron_dicarbonyl_methyl</td>
    <td>https://en.wikipedia.org/wiki/Cyclopentadienyliron_dicarbonyl_methyl</td>
    <td><a href="https://scholia.toolforge.org/Q133828004">Cyclopentadienyliron dicarbonyl methyl</a> (<a href="http://www.wikidata.org/entity/Q133828004">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Osmium_oxydiammine_dihydroxide</td>
    <td>https://en.wikipedia.org/wiki/Osmium_oxydiammine_dihydroxide</td>
    <td><a href="https://scholia.toolforge.org/Q135185253">Osmium diammine hydroxide</a> (<a href="http://www.wikidata.org/entity/Q135185253">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Potassium_polonide</td>
    <td>https://en.wikipedia.org/wiki/Potassium_polonide</td>
    <td><a href="https://scholia.toolforge.org/Q13518697">potassium polonide</a> (<a href="http://www.wikidata.org/entity/Q13518697">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Thorium_monosilicide</td>
    <td>https://en.wikipedia.org/wiki/Thorium_monosilicide</td>
    <td><a href="https://scholia.toolforge.org/Q135206133">Thorium monosilicide</a> (<a href="http://www.wikidata.org/entity/Q135206133">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Erbium_disilicide</td>
    <td>https://en.wikipedia.org/wiki/Erbium_disilicide</td>
    <td><a href="https://scholia.toolforge.org/Q135397525">Erbium disilicide</a> (<a href="http://www.wikidata.org/entity/Q135397525">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Praseodymium_oxyiodide</td>
    <td>https://en.wikipedia.org/wiki/Praseodymium_oxyiodide</td>
    <td><a href="https://scholia.toolforge.org/Q135412401">Praseodymium oxyiodide</a> (<a href="http://www.wikidata.org/entity/Q135412401">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Praseodymium_oxychloride</td>
    <td>https://en.wikipedia.org/wiki/Praseodymium_oxychloride</td>
    <td><a href="https://scholia.toolforge.org/Q135412439">Praseodymium oxychloride</a> (<a href="http://www.wikidata.org/entity/Q135412439">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Achilleol_A</td>
    <td>https://en.wikipedia.org/wiki/Achilleol_A</td>
    <td><a href="https://scholia.toolforge.org/Q135442119">Achilleol A</a> (<a href="http://www.wikidata.org/entity/Q135442119">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Plutonium_oxychloride</td>
    <td>https://en.wikipedia.org/wiki/Plutonium_oxychloride</td>
    <td><a href="https://scholia.toolforge.org/Q135466947">Plutonium oxychloride</a> (<a href="http://www.wikidata.org/entity/Q135466947">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Gadolinium_oxychloride</td>
    <td>https://en.wikipedia.org/wiki/Gadolinium_oxychloride</td>
    <td><a href="https://scholia.toolforge.org/Q135483727">Gadolinium oxychloride</a> (<a href="http://www.wikidata.org/entity/Q135483727">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Actinium_oxychloride</td>
    <td>https://en.wikipedia.org/wiki/Actinium_oxychloride</td>
    <td><a href="https://scholia.toolforge.org/Q135489879">Actinium oxychloride</a> (<a href="http://www.wikidata.org/entity/Q135489879">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Praseodymium_oxybromide</td>
    <td>https://en.wikipedia.org/wiki/Praseodymium_oxybromide</td>
    <td><a href="https://scholia.toolforge.org/Q135489887">Praseodymium oxybromide</a> (<a href="http://www.wikidata.org/entity/Q135489887">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Erbium_oxychloride</td>
    <td>https://en.wikipedia.org/wiki/Erbium_oxychloride</td>
    <td><a href="https://scholia.toolforge.org/Q135517199">Erbium oxychloride</a> (<a href="http://www.wikidata.org/entity/Q135517199">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Erbium_oxybromide</td>
    <td>https://en.wikipedia.org/wiki/Erbium_oxybromide</td>
    <td><a href="https://scholia.toolforge.org/Q135517209">Erbium oxybromide</a> (<a href="http://www.wikidata.org/entity/Q135517209">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Strontium_fluorochloride</td>
    <td>https://en.wikipedia.org/wiki/Strontium_fluorochloride</td>
    <td><a href="https://scholia.toolforge.org/Q135517236">Strontium fluorochloride</a> (<a href="http://www.wikidata.org/entity/Q135517236">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Lead_fluorobromide</td>
    <td>https://en.wikipedia.org/wiki/Lead_fluorobromide</td>
    <td><a href="https://scholia.toolforge.org/Q135532576">Lead fluorobromide</a> (<a href="http://www.wikidata.org/entity/Q135532576">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Carbonylchlorohydrotris(triphenylphosphine)osmium</td>
    <td>https://en.wikipedia.org/wiki/Carbonylchlorohydrotris(triphenylphosphine)osmium</td>
    <td><a href="https://scholia.toolforge.org/Q135556891">Carbonylchlorohydrotris(triphenylphosphine)osmium</a> (<a href="http://www.wikidata.org/entity/Q135556891">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Americium(III)_phosphate</td>
    <td>https://en.wikipedia.org/wiki/Americium(III)_phosphate</td>
    <td><a href="https://scholia.toolforge.org/Q135762019">Americium(III) phosphate</a> (<a href="http://www.wikidata.org/entity/Q135762019">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/CTAP_(peptide)</td>
    <td>https://en.wikipedia.org/wiki/CTAP_(peptide)</td>
    <td><a href="https://scholia.toolforge.org/Q135798130">CTAP</a> (<a href="http://www.wikidata.org/entity/Q135798130">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Potassium_chlorochromate</td>
    <td>https://en.wikipedia.org/wiki/Potassium_chlorochromate</td>
    <td><a href="https://scholia.toolforge.org/Q13582207">potassium chlorochromate</a> (<a href="http://www.wikidata.org/entity/Q13582207">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Beryllium_cyanide</td>
    <td>https://en.wikipedia.org/wiki/Beryllium_cyanide</td>
    <td><a href="https://scholia.toolforge.org/Q135915622">Beryllium cyanide</a> (<a href="http://www.wikidata.org/entity/Q135915622">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/1-Isocyano-5-aminonaphthalene</td>
    <td>https://en.wikipedia.org/wiki/1-Isocyano-5-aminonaphthalene</td>
    <td><a href="https://scholia.toolforge.org/Q136048173">1-Isocyano-5-aminonaphthalene</a> (<a href="http://www.wikidata.org/entity/Q136048173">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/1,5-Diisocyanonaphthalene</td>
    <td>https://en.wikipedia.org/wiki/1,5-Diisocyanonaphthalene</td>
    <td><a href="https://scholia.toolforge.org/Q136085424">1,5-Diisocyanonaphthalene</a> (<a href="http://www.wikidata.org/entity/Q136085424">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/ACEA-1328</td>
    <td>https://en.wikipedia.org/wiki/ACEA-1328</td>
    <td><a href="https://scholia.toolforge.org/Q136160197">ACEA-1328</a> (<a href="http://www.wikidata.org/entity/Q136160197">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/VR-56_(nerve_agent)</td>
    <td>https://en.wikipedia.org/wiki/VR-56_(nerve_agent)</td>
    <td><a href="https://scholia.toolforge.org/Q136412452">VR-56</a> (<a href="http://www.wikidata.org/entity/Q136412452">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Lariocidin</td>
    <td>https://en.wikipedia.org/wiki/Lariocidin</td>
    <td><a href="https://scholia.toolforge.org/Q136744771">lariocidin</a> (<a href="http://www.wikidata.org/entity/Q136744771">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Imidazopyridazine</td>
    <td>https://en.wikipedia.org/wiki/Imidazopyridazine</td>
    <td><a href="https://scholia.toolforge.org/Q137612119">Imidazopyridazine</a> (<a href="http://www.wikidata.org/entity/Q137612119">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Velnacrine</td>
    <td>https://en.wikipedia.org/wiki/Velnacrine</td>
    <td><a href="https://scholia.toolforge.org/Q137731493">Velnacrine</a> (<a href="http://www.wikidata.org/entity/Q137731493">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Diamphotoxin</td>
    <td>https://en.wikipedia.org/wiki/Diamphotoxin</td>
    <td><a href="https://scholia.toolforge.org/Q14305118">diamphotoxin</a> (<a href="http://www.wikidata.org/entity/Q14305118">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Promethium(III)_iodide</td>
    <td>https://en.wikipedia.org/wiki/Promethium(III)_iodide</td>
    <td><a href="https://scholia.toolforge.org/Q1473876">promethium(III) iodide</a> (<a href="http://www.wikidata.org/entity/Q1473876">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Copper_indium_gallium_selenide</td>
    <td>https://en.wikipedia.org/wiki/Copper_indium_gallium_selenide</td>
    <td><a href="https://scholia.toolforge.org/Q15023366">copper indium gallium selenide</a> (<a href="http://www.wikidata.org/entity/Q15023366">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Bromine(I)_fluorosulfonate</td>
    <td>https://en.wikipedia.org/wiki/Bromine(I)_fluorosulfonate</td>
    <td><a href="https://scholia.toolforge.org/Q15141591">bromine(I) fluorosulfate</a> (<a href="http://www.wikidata.org/entity/Q15141591">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Dibromine_monoxide</td>
    <td>https://en.wikipedia.org/wiki/Dibromine_monoxide</td>
    <td><a href="https://scholia.toolforge.org/Q15142952">dibromine monoxide</a> (<a href="http://www.wikidata.org/entity/Q15142952">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Iron_tetraboride</td>
    <td>https://en.wikipedia.org/wiki/Iron_tetraboride</td>
    <td><a href="https://scholia.toolforge.org/Q15229397">iron tetraboride</a> (<a href="http://www.wikidata.org/entity/Q15229397">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Cornusiin_E</td>
    <td>https://en.wikipedia.org/wiki/Cornusiin_E</td>
    <td><a href="https://scholia.toolforge.org/Q15410921">Cornusiin E</a> (<a href="http://www.wikidata.org/entity/Q15410921">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Epimerox</td>
    <td>https://en.wikipedia.org/wiki/Epimerox</td>
    <td><a href="https://scholia.toolforge.org/Q15410944">Epimerox</a> (<a href="http://www.wikidata.org/entity/Q15410944">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Gadolinium_acetylacetonate</td>
    <td>https://en.wikipedia.org/wiki/Gadolinium_acetylacetonate</td>
    <td><a href="https://scholia.toolforge.org/Q15410965">gadolinium acetylacetonate</a> (<a href="http://www.wikidata.org/entity/Q15410965">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Triphosphorus_pentanitride</td>
    <td>https://en.wikipedia.org/wiki/Triphosphorus_pentanitride</td>
    <td><a href="https://scholia.toolforge.org/Q15427074">triphosphorus pentanitride</a> (<a href="http://www.wikidata.org/entity/Q15427074">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Promethium(III)_bromide</td>
    <td>https://en.wikipedia.org/wiki/Promethium(III)_bromide</td>
    <td><a href="https://scholia.toolforge.org/Q1547180">promethium(III) bromide</a> (<a href="http://www.wikidata.org/entity/Q1547180">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Manganese(II)_perchlorate</td>
    <td>https://en.wikipedia.org/wiki/Manganese(II)_perchlorate</td>
    <td><a href="https://scholia.toolforge.org/Q15627466">manganese(II) perchlorate</a> (<a href="http://www.wikidata.org/entity/Q15627466">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Ytterbium(II)_hydride</td>
    <td>https://en.wikipedia.org/wiki/Ytterbium(II)_hydride</td>
    <td><a href="https://scholia.toolforge.org/Q15628015">ytterbium(II) hydride</a> (<a href="http://www.wikidata.org/entity/Q15628015">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Ytterbium(II)_fluoride</td>
    <td>https://en.wikipedia.org/wiki/Ytterbium(II)_fluoride</td>
    <td><a href="https://scholia.toolforge.org/Q15628023">ytterbium(II) fluoride</a> (<a href="http://www.wikidata.org/entity/Q15628023">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Iridium_trifluoride</td>
    <td>https://en.wikipedia.org/wiki/Iridium_trifluoride</td>
    <td><a href="https://scholia.toolforge.org/Q15628046">iridium trifluoride</a> (<a href="http://www.wikidata.org/entity/Q15628046">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Periodyl_fluoride</td>
    <td>https://en.wikipedia.org/wiki/Periodyl_fluoride</td>
    <td><a href="https://scholia.toolforge.org/Q15628057">periodyl fluoride</a> (<a href="http://www.wikidata.org/entity/Q15628057">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Iodosyl_trifluoride</td>
    <td>https://en.wikipedia.org/wiki/Iodosyl_trifluoride</td>
    <td><a href="https://scholia.toolforge.org/Q15628060">iodine trifluoride oxide</a> (<a href="http://www.wikidata.org/entity/Q15628060">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Diiodosyl_sulfate</td>
    <td>https://en.wikipedia.org/wiki/Diiodosyl_sulfate</td>
    <td><a href="https://scholia.toolforge.org/Q15628063">iodosyl sulfate</a> (<a href="http://www.wikidata.org/entity/Q15628063">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Ammonium_hexafluoroindate</td>
    <td>https://en.wikipedia.org/wiki/Ammonium_hexafluoroindate</td>
    <td><a href="https://scholia.toolforge.org/Q15628084">Ammonium hexafluoroindate</a> (<a href="http://www.wikidata.org/entity/Q15628084">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Diiron_silicide</td>
    <td>https://en.wikipedia.org/wiki/Diiron_silicide</td>
    <td><a href="https://scholia.toolforge.org/Q15628164">Diiron silicide</a> (<a href="http://www.wikidata.org/entity/Q15628164">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Potassium_dithioferrate</td>
    <td>https://en.wikipedia.org/wiki/Potassium_dithioferrate</td>
    <td><a href="https://scholia.toolforge.org/Q15628174">potassium dithioferrate</a> (<a href="http://www.wikidata.org/entity/Q15628174">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Holmium_oxychloride</td>
    <td>https://en.wikipedia.org/wiki/Holmium_oxychloride</td>
    <td><a href="https://scholia.toolforge.org/Q15628257">Holmium oxychloride</a> (<a href="http://www.wikidata.org/entity/Q15628257">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Holmium_nitride</td>
    <td>https://en.wikipedia.org/wiki/Holmium_nitride</td>
    <td><a href="https://scholia.toolforge.org/Q15628259">holmium nitride</a> (<a href="http://www.wikidata.org/entity/Q15628259">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Hafnium(III)_iodide</td>
    <td>https://en.wikipedia.org/wiki/Hafnium(III)_iodide</td>
    <td><a href="https://scholia.toolforge.org/Q15628318">hafnium(III) iodide</a> (<a href="http://www.wikidata.org/entity/Q15628318">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Bromine(III)_fluorosulfonate</td>
    <td>https://en.wikipedia.org/wiki/Bromine(III)_fluorosulfonate</td>
    <td><a href="https://scholia.toolforge.org/Q15628392">Bromine(III) fluorosulfate</a> (<a href="http://www.wikidata.org/entity/Q15628392">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Bromosyl_trifluoride</td>
    <td>https://en.wikipedia.org/wiki/Bromosyl_trifluoride</td>
    <td><a href="https://scholia.toolforge.org/Q15628395">Bromosyl trifluoride</a> (<a href="http://www.wikidata.org/entity/Q15628395">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Hexaborane(12)</td>
    <td>https://en.wikipedia.org/wiki/Hexaborane(12)</td>
    <td><a href="https://scholia.toolforge.org/Q15628412">hexaborane(12)</a> (<a href="http://www.wikidata.org/entity/Q15628412">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Actinium_oxyfluoride</td>
    <td>https://en.wikipedia.org/wiki/Actinium_oxyfluoride</td>
    <td><a href="https://scholia.toolforge.org/Q15628467">actinium oxyfluoride</a> (<a href="http://www.wikidata.org/entity/Q15628467">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Chlorine_fluorosulfate</td>
    <td>https://en.wikipedia.org/wiki/Chlorine_fluorosulfate</td>
    <td><a href="https://scholia.toolforge.org/Q15632730">chlorine fluorosulfate</a> (<a href="http://www.wikidata.org/entity/Q15632730">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Osmium_pentafluoride</td>
    <td>https://en.wikipedia.org/wiki/Osmium_pentafluoride</td>
    <td><a href="https://scholia.toolforge.org/Q15632747">osmium(V) fluoride</a> (<a href="http://www.wikidata.org/entity/Q15632747">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Samarium(II)_fluoride</td>
    <td>https://en.wikipedia.org/wiki/Samarium(II)_fluoride</td>
    <td><a href="https://scholia.toolforge.org/Q15632780">samarium(II) fluoride</a> (<a href="http://www.wikidata.org/entity/Q15632780">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Tantalum(IV)_iodide</td>
    <td>https://en.wikipedia.org/wiki/Tantalum(IV)_iodide</td>
    <td><a href="https://scholia.toolforge.org/Q15632854">tantalum iodide</a> (<a href="http://www.wikidata.org/entity/Q15632854">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Curium_oxalate</td>
    <td>https://en.wikipedia.org/wiki/Curium_oxalate</td>
    <td><a href="https://scholia.toolforge.org/Q15632865">curium(III) oxalate</a> (<a href="http://www.wikidata.org/entity/Q15632865">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Agatolimod</td>
    <td>https://en.wikipedia.org/wiki/Agatolimod</td>
    <td><a href="https://scholia.toolforge.org/Q15633941">agatolimod</a> (<a href="http://www.wikidata.org/entity/Q15633941">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Aganirsen</td>
    <td>https://en.wikipedia.org/wiki/Aganirsen</td>
    <td><a href="https://scholia.toolforge.org/Q15633943">aganirsen</a> (<a href="http://www.wikidata.org/entity/Q15633943">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Diiron_propanedithiolate_hexacarbonyl</td>
    <td>https://en.wikipedia.org/wiki/Diiron_propanedithiolate_hexacarbonyl</td>
    <td><a href="https://scholia.toolforge.org/Q15634097">Diiron propanedithiolate hexacarbonyl</a> (<a href="http://www.wikidata.org/entity/Q15634097">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Dichlorobis(triphenylphosphine)nickel(II)</td>
    <td>https://en.wikipedia.org/wiki/Dichlorobis(triphenylphosphine)nickel(II)</td>
    <td><a href="https://scholia.toolforge.org/Q15634098">bis(triphenylphosphine)nickel chloride</a> (<a href="http://www.wikidata.org/entity/Q15634098">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Chlorobis(dppe)iron_hydride</td>
    <td>https://en.wikipedia.org/wiki/Chlorobis(dppe)iron_hydride</td>
    <td><a href="https://scholia.toolforge.org/Q15634153">Chlorohydridobis(bis-1,2-(diphenylphosphino)ethane)iron(II)</a> (<a href="http://www.wikidata.org/entity/Q15634153">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Trimethylsilyl_cyclopentadiene</td>
    <td>https://en.wikipedia.org/wiki/Trimethylsilyl_cyclopentadiene</td>
    <td><a href="https://scholia.toolforge.org/Q15634158">Trimethylsilyl cyclopentadiene</a> (<a href="http://www.wikidata.org/entity/Q15634158">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Bis(dinitrogen)bis(1,2-bis(diphenylphosphino)ethane)molybdenum(0)</td>
    <td>https://en.wikipedia.org/wiki/Bis(dinitrogen)bis(1,2-bis(diphenylphosphino)ethane)molybdenum(0)</td>
    <td><a href="https://scholia.toolforge.org/Q15634210">Bis(dinitrogen)bis(1,2-bis(diphenylphosphino)ethane)molybdenum(0)</a> (<a href="http://www.wikidata.org/entity/Q15634210">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/3,5-Dimethylpiperidine</td>
    <td>https://en.wikipedia.org/wiki/3,5-Dimethylpiperidine</td>
    <td><a href="https://scholia.toolforge.org/Q15634223">3,5-dimethylpiperidine</a> (<a href="http://www.wikidata.org/entity/Q15634223">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Scholarine</td>
    <td>https://en.wikipedia.org/wiki/N-Formylscholarine</td>
    <td><a href="https://scholia.toolforge.org/Q15634232">N-Formylscholarine</a> (<a href="http://www.wikidata.org/entity/Q15634232">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Mannopeptimycin_glycopeptide</td>
    <td>https://en.wikipedia.org/wiki/Mannopeptimycin_glycopeptide</td>
    <td><a href="https://scholia.toolforge.org/Q15634237">Mannopeptimycin glycopeptide</a> (<a href="http://www.wikidata.org/entity/Q15634237">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Magnesium_iron_hexahydride</td>
    <td>https://en.wikipedia.org/wiki/Magnesium_iron_hexahydride</td>
    <td><a href="https://scholia.toolforge.org/Q15634287">magnesium iron hexahydride</a> (<a href="http://www.wikidata.org/entity/Q15634287">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Prodelphinidin_C2</td>
    <td>https://en.wikipedia.org/wiki/Prodelphinidin_C2</td>
    <td><a href="https://scholia.toolforge.org/Q15634380">Prodelphinidin C2</a> (<a href="http://www.wikidata.org/entity/Q15634380">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Prodelphinidin_B9</td>
    <td>https://en.wikipedia.org/wiki/Prodelphinidin_B9</td>
    <td><a href="https://scholia.toolforge.org/Q15634381">Prodelphinidin B9</a> (<a href="http://www.wikidata.org/entity/Q15634381">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Polonium_tetranitrate</td>
    <td>https://en.wikipedia.org/wiki/Polonium_tetranitrate</td>
    <td><a href="https://scholia.toolforge.org/Q15730274">polonium nitrate</a> (<a href="http://www.wikidata.org/entity/Q15730274">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Polonium_sulfide</td>
    <td>https://en.wikipedia.org/wiki/Polonium_sulfide</td>
    <td><a href="https://scholia.toolforge.org/Q15730319">polonium sulfide</a> (<a href="http://www.wikidata.org/entity/Q15730319">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Rubidium_oxalate</td>
    <td>https://en.wikipedia.org/wiki/Rubidium_oxalate</td>
    <td><a href="https://scholia.toolforge.org/Q1616359">rubidium oxalate</a> (<a href="http://www.wikidata.org/entity/Q1616359">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Rubidium_triiodide</td>
    <td>https://en.wikipedia.org/wiki/Rubidium_triiodide</td>
    <td><a href="https://scholia.toolforge.org/Q1651653">rubidium triiodide</a> (<a href="http://www.wikidata.org/entity/Q1651653">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Calcium_plumbate</td>
    <td>https://en.wikipedia.org/wiki/Calcium_plumbate</td>
    <td><a href="https://scholia.toolforge.org/Q16686574">calcium orthoplumbate(IV)</a> (<a href="http://www.wikidata.org/entity/Q16686574">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Ammonium_calcium_phosphate</td>
    <td>https://en.wikipedia.org/wiki/Ammonium_calcium_phosphate</td>
    <td><a href="https://scholia.toolforge.org/Q16712469">ammonium calcium phosphate</a> (<a href="http://www.wikidata.org/entity/Q16712469">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Tetraperchloratoaluminate</td>
    <td>https://en.wikipedia.org/wiki/Tetraperchloratoaluminate</td>
    <td><a href="https://scholia.toolforge.org/Q16726082">tetraperchloratoaluminate</a> (<a href="http://www.wikidata.org/entity/Q16726082">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Cerium_diiodide</td>
    <td>https://en.wikipedia.org/wiki/Cerium_diiodide</td>
    <td><a href="https://scholia.toolforge.org/Q16830827">cerium diiodide</a> (<a href="http://www.wikidata.org/entity/Q16830827">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Gadolinium_diiodide</td>
    <td>https://en.wikipedia.org/wiki/Gadolinium_diiodide</td>
    <td><a href="https://scholia.toolforge.org/Q16831506">gadolinium diiodide</a> (<a href="http://www.wikidata.org/entity/Q16831506">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Lanthanum_diiodide</td>
    <td>https://en.wikipedia.org/wiki/Lanthanum_diiodide</td>
    <td><a href="https://scholia.toolforge.org/Q16832784">lanthanum diiodide</a> (<a href="http://www.wikidata.org/entity/Q16832784">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Neodymium(II)_bromide</td>
    <td>https://en.wikipedia.org/wiki/Neodymium(II)_bromide</td>
    <td><a href="https://scholia.toolforge.org/Q16854882">neodymium(II) bromide</a> (<a href="http://www.wikidata.org/entity/Q16854882">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Praseodymium_diiodide</td>
    <td>https://en.wikipedia.org/wiki/Praseodymium_diiodide</td>
    <td><a href="https://scholia.toolforge.org/Q16855776">praseodymium diiodide</a> (<a href="http://www.wikidata.org/entity/Q16855776">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Thulium_dibromide</td>
    <td>https://en.wikipedia.org/wiki/Thulium_dibromide</td>
    <td><a href="https://scholia.toolforge.org/Q16857499">thulium(II) bromide</a> (<a href="http://www.wikidata.org/entity/Q16857499">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Neopluramycin</td>
    <td>https://en.wikipedia.org/wiki/Neopluramycin</td>
    <td><a href="https://scholia.toolforge.org/Q16889234">neopluramycin</a> (<a href="http://www.wikidata.org/entity/Q16889234">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/JV-1-36</td>
    <td>https://en.wikipedia.org/wiki/JV-1-36</td>
    <td><a href="https://scholia.toolforge.org/Q16920100">JV-1-36</a> (<a href="http://www.wikidata.org/entity/Q16920100">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/N-terminal_telopeptide</td>
    <td>https://en.wikipedia.org/wiki/N-terminal_telopeptide</td>
    <td><a href="https://scholia.toolforge.org/Q16959485">N-terminal telopeptide</a> (<a href="http://www.wikidata.org/entity/Q16959485">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Bis(triphenylphosphine)platinum_chloride</td>
    <td>https://en.wikipedia.org/wiki/Bis(triphenylphosphine)platinum_chloride</td>
    <td><a href="https://scholia.toolforge.org/Q17005128">bis(triphenylphosphine)platinum chloride</a> (<a href="http://www.wikidata.org/entity/Q17005128">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Lutetium_phosphide</td>
    <td>https://en.wikipedia.org/wiki/Lutetium_phosphide</td>
    <td><a href="https://scholia.toolforge.org/Q17057347">lutetium phosphide</a> (<a href="http://www.wikidata.org/entity/Q17057347">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Tetramesityldiiron</td>
    <td>https://en.wikipedia.org/wiki/Tetramesityldiiron</td>
    <td><a href="https://scholia.toolforge.org/Q17121628">Tetramesityldiiron</a> (<a href="http://www.wikidata.org/entity/Q17121628">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Thorium(IV)_selenate</td>
    <td>https://en.wikipedia.org/wiki/Thorium(IV)_selenate</td>
    <td><a href="https://scholia.toolforge.org/Q17134201">thorium selenate</a> (<a href="http://www.wikidata.org/entity/Q17134201">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Cerium(III)_selenate</td>
    <td>https://en.wikipedia.org/wiki/Cerium(III)_selenate</td>
    <td><a href="https://scholia.toolforge.org/Q17134234">cerium(III) selenate</a> (<a href="http://www.wikidata.org/entity/Q17134234">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Thorium_diiodide</td>
    <td>https://en.wikipedia.org/wiki/Thorium_diiodide</td>
    <td><a href="https://scholia.toolforge.org/Q17265575">thorium diiodide</a> (<a href="http://www.wikidata.org/entity/Q17265575">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Protactinium(V)_bromide</td>
    <td>https://en.wikipedia.org/wiki/Protactinium(V)_bromide</td>
    <td><a href="https://scholia.toolforge.org/Q17325761">protactinium(V) bromide</a> (<a href="http://www.wikidata.org/entity/Q17325761">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Protactinium(V)_iodide</td>
    <td>https://en.wikipedia.org/wiki/Protactinium(V)_iodide</td>
    <td><a href="https://scholia.toolforge.org/Q17325762">protactinium(V) iodide</a> (<a href="http://www.wikidata.org/entity/Q17325762">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Lithium_tetrahydridogallate</td>
    <td>https://en.wikipedia.org/wiki/Lithium_tetrahydridogallate</td>
    <td><a href="https://scholia.toolforge.org/Q17361161">lithium tetrahydridogallate</a> (<a href="http://www.wikidata.org/entity/Q17361161">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Neodymium(III)_hydroxide</td>
    <td>https://en.wikipedia.org/wiki/Neodymium(III)_hydroxide</td>
    <td><a href="https://scholia.toolforge.org/Q17488178">neodymium(III) hydroxide</a> (<a href="http://www.wikidata.org/entity/Q17488178">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Neodymium(II)_hydride</td>
    <td>https://en.wikipedia.org/wiki/Neodymium(II)_hydride</td>
    <td><a href="https://scholia.toolforge.org/Q17562760">neodymium dihydride</a> (<a href="http://www.wikidata.org/entity/Q17562760">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Neptunium_diarsenide</td>
    <td>https://en.wikipedia.org/wiki/Neptunium_diarsenide</td>
    <td><a href="https://scholia.toolforge.org/Q17749250">neptunium diarsenide</a> (<a href="http://www.wikidata.org/entity/Q17749250">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Copper(II)_acetylacetonate</td>
    <td>https://en.wikipedia.org/wiki/Copper(II)_acetylacetonate</td>
    <td><a href="https://scholia.toolforge.org/Q1792796">copper(II) acetylacetonate</a> (<a href="http://www.wikidata.org/entity/Q1792796">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Promethium(III)_fluoride</td>
    <td>https://en.wikipedia.org/wiki/Promethium(III)_fluoride</td>
    <td><a href="https://scholia.toolforge.org/Q1796798">promethium(III) fluoride</a> (<a href="http://www.wikidata.org/entity/Q1796798">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Metatartaric_acid</td>
    <td>https://en.wikipedia.org/wiki/Metatartaric_acid</td>
    <td><a href="https://scholia.toolforge.org/Q17997708">metatartaric acid</a> (<a href="http://www.wikidata.org/entity/Q17997708">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Cerium(III)_methanesulfonate</td>
    <td>https://en.wikipedia.org/wiki/Cerium(III)_methanesulfonate</td>
    <td><a href="https://scholia.toolforge.org/Q18205916">cerium(III) methanesulfonate</a> (<a href="http://www.wikidata.org/entity/Q18205916">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Molybdenum_diarsenide</td>
    <td>https://en.wikipedia.org/wiki/Molybdenum_diarsenide</td>
    <td><a href="https://scholia.toolforge.org/Q18211828">molybdenum arsenide</a> (<a href="http://www.wikidata.org/entity/Q18211828">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Sodium_ozonide</td>
    <td>https://en.wikipedia.org/wiki/Sodium_ozonide</td>
    <td><a href="https://scholia.toolforge.org/Q18211873">sodium ozonide</a> (<a href="http://www.wikidata.org/entity/Q18211873">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Neodymium(III)_vanadate</td>
    <td>https://en.wikipedia.org/wiki/Neodymium(III)_vanadate</td>
    <td><a href="https://scholia.toolforge.org/Q18211891">neodymium(III) vanadate</a> (<a href="http://www.wikidata.org/entity/Q18211891">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Neodymium_molybdate</td>
    <td>https://en.wikipedia.org/wiki/Neodymium_molybdate</td>
    <td><a href="https://scholia.toolforge.org/Q18211904">Neodymium molybdate</a> (<a href="http://www.wikidata.org/entity/Q18211904">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Neptunium_arsenide</td>
    <td>https://en.wikipedia.org/wiki/Neptunium_arsenide</td>
    <td><a href="https://scholia.toolforge.org/Q18211943">neptunium arsenide</a> (<a href="http://www.wikidata.org/entity/Q18211943">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Neptunium_monocarbide</td>
    <td>https://en.wikipedia.org/wiki/Neptunium_monocarbide</td>
    <td><a href="https://scholia.toolforge.org/Q18211952">Neptunium monocarbide</a> (<a href="http://www.wikidata.org/entity/Q18211952">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Neptunium_nitride</td>
    <td>https://en.wikipedia.org/wiki/Neptunium_nitride</td>
    <td><a href="https://scholia.toolforge.org/Q18211953">Neptunium nitride</a> (<a href="http://www.wikidata.org/entity/Q18211953">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Neptunium_silicide</td>
    <td>https://en.wikipedia.org/wiki/Neptunium_silicide</td>
    <td><a href="https://scholia.toolforge.org/Q18211962">neptunium silicide</a> (<a href="http://www.wikidata.org/entity/Q18211962">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Niobium(IV)_iodide</td>
    <td>https://en.wikipedia.org/wiki/Niobium(IV)_iodide</td>
    <td><a href="https://scholia.toolforge.org/Q18212034">niobium(IV) iodide</a> (<a href="http://www.wikidata.org/entity/Q18212034">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Neodymium_monosulfide</td>
    <td>https://en.wikipedia.org/wiki/Neodymium_monosulfide</td>
    <td><a href="https://scholia.toolforge.org/Q18212128">Neodymium monosulfide</a> (<a href="http://www.wikidata.org/entity/Q18212128">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Neodymium(III)_sulfide</td>
    <td>https://en.wikipedia.org/wiki/Neodymium(III)_sulfide</td>
    <td><a href="https://scholia.toolforge.org/Q18212129">neodymium sulfide</a> (<a href="http://www.wikidata.org/entity/Q18212129">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Neodymium_tantalate</td>
    <td>https://en.wikipedia.org/wiki/Neodymium_tantalate</td>
    <td><a href="https://scholia.toolforge.org/Q18212136">neodymium tantalate</a> (<a href="http://www.wikidata.org/entity/Q18212136">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Ammonium_tetrathioarsenate</td>
    <td>https://en.wikipedia.org/wiki/Ammonium_tetrathioarsenate</td>
    <td><a href="https://scholia.toolforge.org/Q18212161">Ammonium tetrathioarsenate</a> (<a href="http://www.wikidata.org/entity/Q18212161">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Tin_triphosphide</td>
    <td>https://en.wikipedia.org/wiki/Tin_triphosphide</td>
    <td><a href="https://scholia.toolforge.org/Q18212196">Tin triphosphide</a> (<a href="http://www.wikidata.org/entity/Q18212196">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Neptunium(III)_phosphide</td>
    <td>https://en.wikipedia.org/wiki/Neptunium(III)_phosphide</td>
    <td><a href="https://scholia.toolforge.org/Q18212216">Neptunium phosphide</a> (<a href="http://www.wikidata.org/entity/Q18212216">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Neptunium(IV)_phosphide</td>
    <td>https://en.wikipedia.org/wiki/Neptunium(IV)_phosphide</td>
    <td><a href="https://scholia.toolforge.org/Q18212217">Neptunium(IV) phosphide</a> (<a href="http://www.wikidata.org/entity/Q18212217">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Scandium_perrhenate</td>
    <td>https://en.wikipedia.org/wiki/Scandium_perrhenate</td>
    <td><a href="https://scholia.toolforge.org/Q18212417">Scandium perrhenate</a> (<a href="http://www.wikidata.org/entity/Q18212417">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Gallium_perrhenate</td>
    <td>https://en.wikipedia.org/wiki/Gallium_perrhenate</td>
    <td><a href="https://scholia.toolforge.org/Q18212429">Gallium perrhenate</a> (<a href="http://www.wikidata.org/entity/Q18212429">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Potassium_pertechnetate</td>
    <td>https://en.wikipedia.org/wiki/Potassium_pertechnetate</td>
    <td><a href="https://scholia.toolforge.org/Q18212441">Potassium pertechnetate</a> (<a href="http://www.wikidata.org/entity/Q18212441">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Californium(III)_nitrate</td>
    <td>https://en.wikipedia.org/wiki/Californium(III)_nitrate</td>
    <td><a href="https://scholia.toolforge.org/Q18213093">californium(III) nitrate</a> (<a href="http://www.wikidata.org/entity/Q18213093">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Lanthanum_manganite</td>
    <td>https://en.wikipedia.org/wiki/Lanthanum_manganite</td>
    <td><a href="https://scholia.toolforge.org/Q18345146">lanthanum manganite</a> (<a href="http://www.wikidata.org/entity/Q18345146">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Cyphostemmin_B</td>
    <td>https://en.wikipedia.org/wiki/Cyphostemmin_B</td>
    <td><a href="https://scholia.toolforge.org/Q18349723">cyphostemmin B</a> (<a href="http://www.wikidata.org/entity/Q18349723">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Bis(cyclooctatetraene)iron</td>
    <td>https://en.wikipedia.org/wiki/Bis(cyclooctatetraene)iron</td>
    <td><a href="https://scholia.toolforge.org/Q18378643">bis(cyclooctatetraene)iron</a> (<a href="http://www.wikidata.org/entity/Q18378643">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/K-Ras(G12C)_inhibitor_6</td>
    <td>https://en.wikipedia.org/wiki/K-Ras(G12C)_inhibitor_6</td>
    <td><a href="https://scholia.toolforge.org/Q18386375">K-Ras(G12C) inhibitor 6</a> (<a href="http://www.wikidata.org/entity/Q18386375">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Cobalt_boride</td>
    <td>https://en.wikipedia.org/wiki/Cobalt_boride</td>
    <td><a href="https://scholia.toolforge.org/Q18391581">cobalt boride</a> (<a href="http://www.wikidata.org/entity/Q18391581">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Xenon_nitrate</td>
    <td>https://en.wikipedia.org/wiki/Xenon_nitrate</td>
    <td><a href="https://scholia.toolforge.org/Q18395689">xenon nitrate</a> (<a href="http://www.wikidata.org/entity/Q18395689">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Palladium_diarsenide</td>
    <td>https://en.wikipedia.org/wiki/Palladium_diarsenide</td>
    <td><a href="https://scholia.toolforge.org/Q18590316">Palladium diarsenide</a> (<a href="http://www.wikidata.org/entity/Q18590316">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Lithium_ozonide</td>
    <td>https://en.wikipedia.org/wiki/Lithium_ozonide</td>
    <td><a href="https://scholia.toolforge.org/Q18658188">Lithium ozonide</a> (<a href="http://www.wikidata.org/entity/Q18658188">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Plutonium(IV)_sulfate</td>
    <td>https://en.wikipedia.org/wiki/Plutonium(IV)_sulfate</td>
    <td><a href="https://scholia.toolforge.org/Q19365941">plutonium(IV) sulfate</a> (<a href="http://www.wikidata.org/entity/Q19365941">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Plutonium_oxyfluoride</td>
    <td>https://en.wikipedia.org/wiki/Plutonium_oxyfluoride</td>
    <td><a href="https://scholia.toolforge.org/Q19365965">Plutonium oxyfluoride</a> (<a href="http://www.wikidata.org/entity/Q19365965">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Plutonium_oxyiodide</td>
    <td>https://en.wikipedia.org/wiki/Plutonium_oxyiodide</td>
    <td><a href="https://scholia.toolforge.org/Q19366031">Plutonium oxyiodide</a> (<a href="http://www.wikidata.org/entity/Q19366031">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Plutonium_oxybromide</td>
    <td>https://en.wikipedia.org/wiki/Plutonium_oxybromide</td>
    <td><a href="https://scholia.toolforge.org/Q19366040">Plutonium oxybromide</a> (<a href="http://www.wikidata.org/entity/Q19366040">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Americium(II)_bromide</td>
    <td>https://en.wikipedia.org/wiki/Americium(II)_bromide</td>
    <td><a href="https://scholia.toolforge.org/Q19595872">americium(II) bromide</a> (<a href="http://www.wikidata.org/entity/Q19595872">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Americium(II)_chloride</td>
    <td>https://en.wikipedia.org/wiki/Americium(II)_chloride</td>
    <td><a href="https://scholia.toolforge.org/Q19595873">americium(II) chloride</a> (<a href="http://www.wikidata.org/entity/Q19595873">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Americium(II)_iodide</td>
    <td>https://en.wikipedia.org/wiki/Americium(II)_iodide</td>
    <td><a href="https://scholia.toolforge.org/Q19595874">americium(II) iodide</a> (<a href="http://www.wikidata.org/entity/Q19595874">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Lactocillin</td>
    <td>https://en.wikipedia.org/wiki/Lactocillin</td>
    <td><a href="https://scholia.toolforge.org/Q19597650">lactocillin</a> (<a href="http://www.wikidata.org/entity/Q19597650">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Ammonium_hexabromostannate(IV)</td>
    <td>https://en.wikipedia.org/wiki/Ammonium_hexabromostannate(IV)</td>
    <td><a href="https://scholia.toolforge.org/Q19614431">Ammonium hexabromostannate(IV)</a> (<a href="http://www.wikidata.org/entity/Q19614431">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Ammonium_hexaiodoplatinate(IV)</td>
    <td>https://en.wikipedia.org/wiki/Ammonium_hexaiodoplatinate(IV)</td>
    <td><a href="https://scholia.toolforge.org/Q19614433">Ammonium hexaiodoplatinate(IV)</a> (<a href="http://www.wikidata.org/entity/Q19614433">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Osmium_diphosphide</td>
    <td>https://en.wikipedia.org/wiki/Osmium_diphosphide</td>
    <td><a href="https://scholia.toolforge.org/Q19615011">osmium phosphide</a> (<a href="http://www.wikidata.org/entity/Q19615011">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Platinum_diphosphide</td>
    <td>https://en.wikipedia.org/wiki/Platinum_diphosphide</td>
    <td><a href="https://scholia.toolforge.org/Q19615019">Platinum diphosphide</a> (<a href="http://www.wikidata.org/entity/Q19615019">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Plutonium(IV)_iodate</td>
    <td>https://en.wikipedia.org/wiki/Plutonium(IV)_iodate</td>
    <td><a href="https://scholia.toolforge.org/Q19616215">Plutonium(IV) iodate</a> (<a href="http://www.wikidata.org/entity/Q19616215">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Hafnocene_dichloride</td>
    <td>https://en.wikipedia.org/wiki/Hafnocene_dichloride</td>
    <td><a href="https://scholia.toolforge.org/Q19681528">hafnocene dichloride</a> (<a href="http://www.wikidata.org/entity/Q19681528">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Neptunium(III)_bromide</td>
    <td>https://en.wikipedia.org/wiki/Neptunium(III)_bromide</td>
    <td><a href="https://scholia.toolforge.org/Q1977868">neptunium(III) bromide</a> (<a href="http://www.wikidata.org/entity/Q1977868">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Neptunium(III)_chloride</td>
    <td>https://en.wikipedia.org/wiki/Neptunium(III)_chloride</td>
    <td><a href="https://scholia.toolforge.org/Q1977871">neptunium(III) chloride</a> (<a href="http://www.wikidata.org/entity/Q1977871">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Neptunium(III)_fluoride</td>
    <td>https://en.wikipedia.org/wiki/Neptunium(III)_fluoride</td>
    <td><a href="https://scholia.toolforge.org/Q1977872">neptunium(III) fluoride</a> (<a href="http://www.wikidata.org/entity/Q1977872">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Neptunium(III)_iodide</td>
    <td>https://en.wikipedia.org/wiki/Neptunium(III)_iodide</td>
    <td><a href="https://scholia.toolforge.org/Q1977874">neptunium(III) iodide</a> (<a href="http://www.wikidata.org/entity/Q1977874">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Neptunium_tetrabromide</td>
    <td>https://en.wikipedia.org/wiki/Neptunium_tetrabromide</td>
    <td><a href="https://scholia.toolforge.org/Q1977879">neptunium(IV) bromide</a> (<a href="http://www.wikidata.org/entity/Q1977879">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Neptunium_tetrachloride</td>
    <td>https://en.wikipedia.org/wiki/Neptunium_tetrachloride</td>
    <td><a href="https://scholia.toolforge.org/Q1977880">neptunium(IV) chloride</a> (<a href="http://www.wikidata.org/entity/Q1977880">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Neptunium(IV)_fluoride</td>
    <td>https://en.wikipedia.org/wiki/Neptunium(IV)_fluoride</td>
    <td><a href="https://scholia.toolforge.org/Q1977882">neptunium(IV) fluoride</a> (<a href="http://www.wikidata.org/entity/Q1977882">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Praseodymium(III)_molybdate</td>
    <td>https://en.wikipedia.org/wiki/Praseodymium(III)_molybdate</td>
    <td><a href="https://scholia.toolforge.org/Q19819590">Praseodymium(III) molybdate</a> (<a href="http://www.wikidata.org/entity/Q19819590">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Praseodymium_tetraboride</td>
    <td>https://en.wikipedia.org/wiki/Praseodymium_tetraboride</td>
    <td><a href="https://scholia.toolforge.org/Q19844025">Praseodymium tetraboride</a> (<a href="http://www.wikidata.org/entity/Q19844025">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Nickel_hydrazine_nitrate</td>
    <td>https://en.wikipedia.org/wiki/Nickel_hydrazine_nitrate</td>
    <td><a href="https://scholia.toolforge.org/Q1985626">nickel hydrazine nitrate</a> (<a href="http://www.wikidata.org/entity/Q1985626">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Dodecaborate</td>
    <td>https://en.wikipedia.org/wiki/Dodecaborate</td>
    <td><a href="https://scholia.toolforge.org/Q19903976">dodecaborate</a> (<a href="http://www.wikidata.org/entity/Q19903976">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Protactinium_trihydride</td>
    <td>https://en.wikipedia.org/wiki/Protactinium_trihydride</td>
    <td><a href="https://scholia.toolforge.org/Q20165305">protactinium trihydride</a> (<a href="http://www.wikidata.org/entity/Q20165305">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Protactinium_nitride</td>
    <td>https://en.wikipedia.org/wiki/Protactinium_nitride</td>
    <td><a href="https://scholia.toolforge.org/Q20165307">Protactinium nitride</a> (<a href="http://www.wikidata.org/entity/Q20165307">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Tin(IV)_fluoride</td>
    <td>https://en.wikipedia.org/wiki/Tin(IV)_fluoride</td>
    <td><a href="https://scholia.toolforge.org/Q204994">tin(IV) fluoride</a> (<a href="http://www.wikidata.org/entity/Q204994">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Zirconium(III)_iodide</td>
    <td>https://en.wikipedia.org/wiki/Zirconium(III)_iodide</td>
    <td><a href="https://scholia.toolforge.org/Q205624">zirconium(III) iodide</a> (<a href="http://www.wikidata.org/entity/Q205624">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Zirconium_tungstate</td>
    <td>https://en.wikipedia.org/wiki/Zirconium_tungstate</td>
    <td><a href="https://scholia.toolforge.org/Q205661">zirconium tungstate</a> (<a href="http://www.wikidata.org/entity/Q205661">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Thallium_triiodide</td>
    <td>https://en.wikipedia.org/wiki/Thallium_triiodide</td>
    <td><a href="https://scholia.toolforge.org/Q2059737">thallium triiodide</a> (<a href="http://www.wikidata.org/entity/Q2059737">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Ammonium_dimolybdate</td>
    <td>https://en.wikipedia.org/wiki/Ammonium_dimolybdate</td>
    <td><a href="https://scholia.toolforge.org/Q20658352">Ammonium dimolybdate</a> (<a href="http://www.wikidata.org/entity/Q20658352">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Rhodium_carbonyl_chloride</td>
    <td>https://en.wikipedia.org/wiki/Rhodium_carbonyl_chloride</td>
    <td><a href="https://scholia.toolforge.org/Q20671903">rhodium carbonyl chloride</a> (<a href="http://www.wikidata.org/entity/Q20671903">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Pectic_acid</td>
    <td>https://en.wikipedia.org/wiki/Pectic_acid</td>
    <td><a href="https://scholia.toolforge.org/Q2069698">pectic acid</a> (<a href="http://www.wikidata.org/entity/Q2069698">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Ammonium_hexabromomercurate(II)</td>
    <td>https://en.wikipedia.org/wiki/Ammonium_hexabromomercurate(II)</td>
    <td><a href="https://scholia.toolforge.org/Q20979773">Ammonium hexabromomercurate(II)</a> (<a href="http://www.wikidata.org/entity/Q20979773">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Plutonium(IV)_nitrate</td>
    <td>https://en.wikipedia.org/wiki/Plutonium(IV)_nitrate</td>
    <td><a href="https://scholia.toolforge.org/Q20979784">plutonium(IV) nitrate</a> (<a href="http://www.wikidata.org/entity/Q20979784">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Protactinium_tetraiodide</td>
    <td>https://en.wikipedia.org/wiki/Protactinium_tetraiodide</td>
    <td><a href="https://scholia.toolforge.org/Q20982327">Protactinium tetraiodide</a> (<a href="http://www.wikidata.org/entity/Q20982327">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Calcium_polonide</td>
    <td>https://en.wikipedia.org/wiki/Calcium_polonide</td>
    <td><a href="https://scholia.toolforge.org/Q20984966">calcium polonide</a> (<a href="http://www.wikidata.org/entity/Q20984966">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Plutonium(III)_phosphate</td>
    <td>https://en.wikipedia.org/wiki/Plutonium(III)_phosphate</td>
    <td><a href="https://scholia.toolforge.org/Q20986145">plutonium(III) phosphate</a> (<a href="http://www.wikidata.org/entity/Q20986145">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Plutonium(III)_bromide</td>
    <td>https://en.wikipedia.org/wiki/Plutonium(III)_bromide</td>
    <td><a href="https://scholia.toolforge.org/Q2099796">plutonium(III) bromide</a> (<a href="http://www.wikidata.org/entity/Q2099796">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Plutonium(III)_iodide</td>
    <td>https://en.wikipedia.org/wiki/Plutonium(III)_iodide</td>
    <td><a href="https://scholia.toolforge.org/Q2099802">plutonium(III) iodide</a> (<a href="http://www.wikidata.org/entity/Q2099802">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Osmium_heptafluoride</td>
    <td>https://en.wikipedia.org/wiki/Osmium_heptafluoride</td>
    <td><a href="https://scholia.toolforge.org/Q21007351">osmium heptafluoride</a> (<a href="http://www.wikidata.org/entity/Q21007351">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Praseodymium_pentaphosphide</td>
    <td>https://en.wikipedia.org/wiki/Praseodymium_pentaphosphide</td>
    <td><a href="https://scholia.toolforge.org/Q21009952">Praseodymium pentaphosphide</a> (<a href="http://www.wikidata.org/entity/Q21009952">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Praseodymium(III)_selenate</td>
    <td>https://en.wikipedia.org/wiki/Praseodymium(III)_selenate</td>
    <td><a href="https://scholia.toolforge.org/Q21009968">Praseodymium(III) selenate</a> (<a href="http://www.wikidata.org/entity/Q21009968">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Praseodymium_monosulfide</td>
    <td>https://en.wikipedia.org/wiki/Praseodymium_monosulfide</td>
    <td><a href="https://scholia.toolforge.org/Q21009970">Praseodymium monosulfide</a> (<a href="http://www.wikidata.org/entity/Q21009970">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Tantalum(V)_iodide</td>
    <td>https://en.wikipedia.org/wiki/Tantalum(V)_iodide</td>
    <td><a href="https://scholia.toolforge.org/Q21079499">tantalum pentaiodide dimer</a> (<a href="http://www.wikidata.org/entity/Q21079499">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Nepetalactol</td>
    <td>https://en.wikipedia.org/wiki/Nepetalactol</td>
    <td><a href="https://scholia.toolforge.org/Q21099583">nepetalactol</a> (<a href="http://www.wikidata.org/entity/Q21099583">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Tetramethyl_acetyloctahydronaphthalenes</td>
    <td>https://en.wikipedia.org/wiki/Tetramethyl_acetyloctahydronaphthalenes</td>
    <td><a href="https://scholia.toolforge.org/Q21099589">tetramethyl acetyloctahydronaphthalenes</a> (<a href="http://www.wikidata.org/entity/Q21099589">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Atrop-abyssomicin_C</td>
    <td>https://en.wikipedia.org/wiki/Atrop-abyssomicin_C</td>
    <td><a href="https://scholia.toolforge.org/Q21099609">Atrop-abyssomicin C</a> (<a href="http://www.wikidata.org/entity/Q21099609">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Sodium_triethylborohydride</td>
    <td>https://en.wikipedia.org/wiki/Sodium_triethylborohydride</td>
    <td><a href="https://scholia.toolforge.org/Q21099658">sodium triethylborohydride</a> (<a href="http://www.wikidata.org/entity/Q21099658">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Diborane(2)</td>
    <td>https://en.wikipedia.org/wiki/Diborane(2)</td>
    <td><a href="https://scholia.toolforge.org/Q21178092">diborane(2)</a> (<a href="http://www.wikidata.org/entity/Q21178092">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Diruthenium_phosphide</td>
    <td>https://en.wikipedia.org/wiki/Diruthenium_phosphide</td>
    <td><a href="https://scholia.toolforge.org/Q21843277">Diruthenium phosphide</a> (<a href="http://www.wikidata.org/entity/Q21843277">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Palladium_on_carbon</td>
    <td>https://en.wikipedia.org/wiki/Palladium_on_carbon</td>
    <td><a href="https://scholia.toolforge.org/Q2185009">palladium on carbon</a> (<a href="http://www.wikidata.org/entity/Q2185009">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Samarium(III)_molybdate</td>
    <td>https://en.wikipedia.org/wiki/Samarium(III)_molybdate</td>
    <td><a href="https://scholia.toolforge.org/Q21973823">samarium molybdate</a> (<a href="http://www.wikidata.org/entity/Q21973823">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/PEDOT-TMA</td>
    <td>https://en.wikipedia.org/wiki/PEDOT-TMA</td>
    <td><a href="https://scholia.toolforge.org/Q2219589">PEDOT-TMA</a> (<a href="http://www.wikidata.org/entity/Q2219589">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Uroerythrin</td>
    <td>https://en.wikipedia.org/wiki/Uroerythrin</td>
    <td><a href="https://scholia.toolforge.org/Q22255716">Uroerythrin</a> (<a href="http://www.wikidata.org/entity/Q22255716">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Iron(III)_acetate</td>
    <td>https://en.wikipedia.org/wiki/Iron(III)_acetate</td>
    <td><a href="https://scholia.toolforge.org/Q2230936">basic iron(III) acetate</a> (<a href="http://www.wikidata.org/entity/Q2230936">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Carboxyhemoglobin</td>
    <td>https://en.wikipedia.org/wiki/Carboxyhemoglobin</td>
    <td><a href="https://scholia.toolforge.org/Q2259181">carboxyhemoglobin</a> (<a href="http://www.wikidata.org/entity/Q2259181">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Platinum_fulminate</td>
    <td>https://en.wikipedia.org/wiki/Platinum_fulminate</td>
    <td><a href="https://scholia.toolforge.org/Q22907796">Platinum fulminate</a> (<a href="http://www.wikidata.org/entity/Q22907796">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Rhodium-platinum_oxide</td>
    <td>https://en.wikipedia.org/wiki/Rhodium-platinum_oxide</td>
    <td><a href="https://scholia.toolforge.org/Q22908317">Rhodium-platinum oxide</a> (<a href="http://www.wikidata.org/entity/Q22908317">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Ytterbium_dirhodium_disilicide</td>
    <td>https://en.wikipedia.org/wiki/Ytterbium_dirhodium_disilicide</td>
    <td><a href="https://scholia.toolforge.org/Q22909879">ytterbium dirhodium disilicide</a> (<a href="http://www.wikidata.org/entity/Q22909879">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Lithium_superoxide</td>
    <td>https://en.wikipedia.org/wiki/Lithium_superoxide</td>
    <td><a href="https://scholia.toolforge.org/Q2293867">lithium superoxide</a> (<a href="http://www.wikidata.org/entity/Q2293867">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Niobium_carbide</td>
    <td>https://en.wikipedia.org/wiki/Niobium_carbide</td>
    <td><a href="https://scholia.toolforge.org/Q2348776">niobium carbide</a> (<a href="http://www.wikidata.org/entity/Q2348776">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Phosphatidylserine</td>
    <td>https://en.wikipedia.org/wiki/Phosphatidylserine</td>
    <td><a href="https://scholia.toolforge.org/Q2354337">phosphatidyl serine</a> (<a href="http://www.wikidata.org/entity/Q2354337">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Iridium_tetrafluoride</td>
    <td>https://en.wikipedia.org/wiki/Iridium_tetrafluoride</td>
    <td><a href="https://scholia.toolforge.org/Q2356808">iridium tetrafluoride</a> (<a href="http://www.wikidata.org/entity/Q2356808">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Tetrakis(1-norbornyl)cobalt(IV)</td>
    <td>https://en.wikipedia.org/wiki/Tetrakis(1-norbornyl)cobalt(IV)</td>
    <td><a href="https://scholia.toolforge.org/Q2406745">tetrakis(1-norbornyl)cobalt(IV)</a> (<a href="http://www.wikidata.org/entity/Q2406745">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Singlet_oxygen</td>
    <td>https://en.wikipedia.org/wiki/Singlet_oxygen</td>
    <td><a href="https://scholia.toolforge.org/Q2413613">singlet oxygen</a> (<a href="http://www.wikidata.org/entity/Q2413613">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Positronium_hydride</td>
    <td>https://en.wikipedia.org/wiki/Positronium_hydride</td>
    <td><a href="https://scholia.toolforge.org/Q2419386">positronium hydride</a> (<a href="http://www.wikidata.org/entity/Q2419386">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Calcium_monophosphide</td>
    <td>https://en.wikipedia.org/wiki/Calcium_monophosphide</td>
    <td><a href="https://scholia.toolforge.org/Q2452235">calcium monophosphide</a> (<a href="http://www.wikidata.org/entity/Q2452235">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Hexol</td>
    <td>https://en.wikipedia.org/wiki/Hexol</td>
    <td><a href="https://scholia.toolforge.org/Q2462786">hexol</a> (<a href="http://www.wikidata.org/entity/Q2462786">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Holmium_monosulfide</td>
    <td>https://en.wikipedia.org/wiki/Holmium_monosulfide</td>
    <td><a href="https://scholia.toolforge.org/Q24629066">holmium sulfide</a> (<a href="http://www.wikidata.org/entity/Q24629066">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Samarium_monosulfide</td>
    <td>https://en.wikipedia.org/wiki/Samarium_monosulfide</td>
    <td><a href="https://scholia.toolforge.org/Q24629125">Samarium monosulfide</a> (<a href="http://www.wikidata.org/entity/Q24629125">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Zirconium_dichloride</td>
    <td>https://en.wikipedia.org/wiki/Zirconium_dichloride</td>
    <td><a href="https://scholia.toolforge.org/Q24629321">zirconium dichloride</a> (<a href="http://www.wikidata.org/entity/Q24629321">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Ammonium_hexabromoselenate(IV)</td>
    <td>https://en.wikipedia.org/wiki/Ammonium_hexabromoselenate(IV)</td>
    <td><a href="https://scholia.toolforge.org/Q24629360">Ammonium hexabromoselenate(IV)</a> (<a href="http://www.wikidata.org/entity/Q24629360">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Ammonium_hexachloroselenate(IV)</td>
    <td>https://en.wikipedia.org/wiki/Ammonium_hexachloroselenate(IV)</td>
    <td><a href="https://scholia.toolforge.org/Q24629363">Ammonium hexachloroselenate</a> (<a href="http://www.wikidata.org/entity/Q24629363">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Chromium(III)_selenide</td>
    <td>https://en.wikipedia.org/wiki/Chromium(III)_selenide</td>
    <td><a href="https://scholia.toolforge.org/Q24629453">Chromium(III) selenide</a> (<a href="http://www.wikidata.org/entity/Q24629453">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Erbium(III)_selenide</td>
    <td>https://en.wikipedia.org/wiki/Erbium(III)_selenide</td>
    <td><a href="https://scholia.toolforge.org/Q24629475">Erbium selenide</a> (<a href="http://www.wikidata.org/entity/Q24629475">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Thorium_diselenide</td>
    <td>https://en.wikipedia.org/wiki/Thorium_diselenide</td>
    <td><a href="https://scholia.toolforge.org/Q24629617">Thorium diselenide</a> (<a href="http://www.wikidata.org/entity/Q24629617">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Thulium(III)_selenide</td>
    <td>https://en.wikipedia.org/wiki/Thulium(III)_selenide</td>
    <td><a href="https://scholia.toolforge.org/Q24629645">Thulium selenide</a> (<a href="http://www.wikidata.org/entity/Q24629645">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Disulfuryl_chloride_fluoride</td>
    <td>https://en.wikipedia.org/wiki/Disulfuryl_chloride_fluoride</td>
    <td><a href="https://scholia.toolforge.org/Q24629695">Disulfuryl chloride fluoride</a> (<a href="http://www.wikidata.org/entity/Q24629695">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Dysprosium_monosulfide</td>
    <td>https://en.wikipedia.org/wiki/Dysprosium_monosulfide</td>
    <td><a href="https://scholia.toolforge.org/Q24629840">Dysprosium monosulfide</a> (<a href="http://www.wikidata.org/entity/Q24629840">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Gadolinium_monosulfide</td>
    <td>https://en.wikipedia.org/wiki/Gadolinium_monosulfide</td>
    <td><a href="https://scholia.toolforge.org/Q24629869">Gadolinium monosulfide</a> (<a href="http://www.wikidata.org/entity/Q24629869">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Propylene_glycol_alginate</td>
    <td>https://en.wikipedia.org/wiki/Propylene_glycol_alginate</td>
    <td><a href="https://scholia.toolforge.org/Q2474785">propylene glycol alginate</a> (<a href="http://www.wikidata.org/entity/Q2474785">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Rhenium_trioxynitrate</td>
    <td>https://en.wikipedia.org/wiki/Rhenium_trioxynitrate</td>
    <td><a href="https://scholia.toolforge.org/Q24833964">rhenium trioxide nitrate</a> (<a href="http://www.wikidata.org/entity/Q24833964">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Titanium_perchlorate</td>
    <td>https://en.wikipedia.org/wiki/Titanium_perchlorate</td>
    <td><a href="https://scholia.toolforge.org/Q24836734">titanium perchlorate</a> (<a href="http://www.wikidata.org/entity/Q24836734">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Tetramethylammonium_auride</td>
    <td>https://en.wikipedia.org/wiki/Tetramethylammonium_auride</td>
    <td><a href="https://scholia.toolforge.org/Q24836885">tetramethylammonium auride</a> (<a href="http://www.wikidata.org/entity/Q24836885">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Aurosilane</td>
    <td>https://en.wikipedia.org/wiki/Aurosilane</td>
    <td><a href="https://scholia.toolforge.org/Q24836893">Silicon tetraauride</a> (<a href="http://www.wikidata.org/entity/Q24836893">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Nickel_succinate</td>
    <td>https://en.wikipedia.org/wiki/Nickel_succinate</td>
    <td><a href="https://scholia.toolforge.org/Q24883812">nickel succinate</a> (<a href="http://www.wikidata.org/entity/Q24883812">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Lasinavir</td>
    <td>https://en.wikipedia.org/wiki/Lasinavir</td>
    <td><a href="https://scholia.toolforge.org/Q24975733">Lasinavir</a> (<a href="http://www.wikidata.org/entity/Q24975733">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Bismuth_titanate</td>
    <td>https://en.wikipedia.org/wiki/Bismuth_titanate</td>
    <td><a href="https://scholia.toolforge.org/Q25055622">bismuth titanate</a> (<a href="http://www.wikidata.org/entity/Q25055622">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Lanthanum_ytterbium_oxide</td>
    <td>https://en.wikipedia.org/wiki/Lanthanum_ytterbium_oxide</td>
    <td><a href="https://scholia.toolforge.org/Q25056625">Lanthanum ytterbium oxide</a> (<a href="http://www.wikidata.org/entity/Q25056625">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Dimethylthiocarbamoyl_chloride</td>
    <td>https://en.wikipedia.org/wiki/Dimethylthiocarbamoyl_chloride</td>
    <td><a href="https://scholia.toolforge.org/Q25099439">Dimethylthiocarbamoyl chloride</a> (<a href="http://www.wikidata.org/entity/Q25099439">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/14-Methoxydihydromorphinone</td>
    <td>https://en.wikipedia.org/wiki/14-Methoxydihydromorphinone</td>
    <td><a href="https://scholia.toolforge.org/Q25099572">14-methoxydihydromorphinone</a> (<a href="http://www.wikidata.org/entity/Q25099572">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Dihydrokainic_acid</td>
    <td>https://en.wikipedia.org/wiki/Dihydrokainic_acid</td>
    <td><a href="https://scholia.toolforge.org/Q25104667">Dihydrokainic acid</a> (<a href="http://www.wikidata.org/entity/Q25104667">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Uranium_ruthenium_silicide</td>
    <td>https://en.wikipedia.org/wiki/Uranium_ruthenium_silicide</td>
    <td><a href="https://scholia.toolforge.org/Q25105181">uranium ruthenium silicide</a> (<a href="http://www.wikidata.org/entity/Q25105181">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Bismuth_antimonide</td>
    <td>https://en.wikipedia.org/wiki/Bismuth_antimonide</td>
    <td><a href="https://scholia.toolforge.org/Q25304545">bismuth antimonide</a> (<a href="http://www.wikidata.org/entity/Q25304545">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Borane_tert-butylamine</td>
    <td>https://en.wikipedia.org/wiki/Borane_tert-butylamine</td>
    <td><a href="https://scholia.toolforge.org/Q25323688">borane tert-butylamine complex</a> (<a href="http://www.wikidata.org/entity/Q25323688">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Ruthenium_pentacarbonyl</td>
    <td>https://en.wikipedia.org/wiki/Ruthenium_pentacarbonyl</td>
    <td><a href="https://scholia.toolforge.org/Q25323976">ruthenium pentacarbonyl</a> (<a href="http://www.wikidata.org/entity/Q25323976">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Gephyronic_acid</td>
    <td>https://en.wikipedia.org/wiki/Gephyronic_acid</td>
    <td><a href="https://scholia.toolforge.org/Q25323989">Gephyronic acid</a> (<a href="http://www.wikidata.org/entity/Q25323989">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Oligopeptide_P11-4</td>
    <td>https://en.wikipedia.org/wiki/Oligopeptide_P11-4</td>
    <td><a href="https://scholia.toolforge.org/Q25339437">Oligopeptide P11-4</a> (<a href="http://www.wikidata.org/entity/Q25339437">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Tetrakis(cyclopentadienyl)uranium(IV)</td>
    <td>https://en.wikipedia.org/wiki/Tetrakis(cyclopentadienyl)uranium(IV)</td>
    <td><a href="https://scholia.toolforge.org/Q25351930">Tetrakis(cyclopentadienyl)uranium(IV)</a> (<a href="http://www.wikidata.org/entity/Q25351930">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Samarium_disilicide</td>
    <td>https://en.wikipedia.org/wiki/Samarium_disilicide</td>
    <td><a href="https://scholia.toolforge.org/Q25381016">Samarium disilicide</a> (<a href="http://www.wikidata.org/entity/Q25381016">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Samarium(III)_arsenide</td>
    <td>https://en.wikipedia.org/wiki/Samarium(III)_arsenide</td>
    <td><a href="https://scholia.toolforge.org/Q25381352">samarium arsenide</a> (<a href="http://www.wikidata.org/entity/Q25381352">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Samarium_tetraboride</td>
    <td>https://en.wikipedia.org/wiki/Samarium_tetraboride</td>
    <td><a href="https://scholia.toolforge.org/Q25381451">Samarium tetraboride</a> (<a href="http://www.wikidata.org/entity/Q25381451">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Samarium_pentaphosphide</td>
    <td>https://en.wikipedia.org/wiki/Samarium_pentaphosphide</td>
    <td><a href="https://scholia.toolforge.org/Q25382726">Samarium pentaphosphide</a> (<a href="http://www.wikidata.org/entity/Q25382726">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Dirubidium</td>
    <td>https://en.wikipedia.org/wiki/Dirubidium</td>
    <td><a href="https://scholia.toolforge.org/Q25387541">dirubidium</a> (<a href="http://www.wikidata.org/entity/Q25387541">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Diammonium_malonate</td>
    <td>https://en.wikipedia.org/wiki/Diammonium_malonate</td>
    <td><a href="https://scholia.toolforge.org/Q25473541">Diammonium malonate</a> (<a href="http://www.wikidata.org/entity/Q25473541">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Ammonium_hexafluoroantimonate</td>
    <td>https://en.wikipedia.org/wiki/Ammonium_hexafluoroantimonate</td>
    <td><a href="https://scholia.toolforge.org/Q25474161">ammonium hexafluoroantimonate</a> (<a href="http://www.wikidata.org/entity/Q25474161">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Ammonium_hexafluoroarsenate</td>
    <td>https://en.wikipedia.org/wiki/Ammonium_hexafluoroarsenate</td>
    <td><a href="https://scholia.toolforge.org/Q25474163">ammonium hexafluoroarsenate</a> (<a href="http://www.wikidata.org/entity/Q25474163">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/(Benzylideneacetone)iron_tricarbonyl</td>
    <td>https://en.wikipedia.org/wiki/(Benzylideneacetone)iron_tricarbonyl</td>
    <td><a href="https://scholia.toolforge.org/Q2613093">(benzylideneacetone)iron tricarbonyl</a> (<a href="http://www.wikidata.org/entity/Q2613093">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Lead(IV)_sulfide</td>
    <td>https://en.wikipedia.org/wiki/Lead(IV)_sulfide</td>
    <td><a href="https://scholia.toolforge.org/Q2613693">lead(IV) sulfide</a> (<a href="http://www.wikidata.org/entity/Q2613693">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Chlorophyll_c</td>
    <td>https://en.wikipedia.org/wiki/Chlorophyll_c1</td>
    <td><a href="https://scholia.toolforge.org/Q2620265">chlorophyll c1</a> (<a href="http://www.wikidata.org/entity/Q2620265">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Graphane</td>
    <td>https://en.wikipedia.org/wiki/Graphane</td>
    <td><a href="https://scholia.toolforge.org/Q2660535">graphane</a> (<a href="http://www.wikidata.org/entity/Q2660535">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Zinc_acetylacetonate</td>
    <td>https://en.wikipedia.org/wiki/Zinc_acetylacetonate</td>
    <td><a href="https://scholia.toolforge.org/Q27270278">zinc acetylacetonate</a> (<a href="http://www.wikidata.org/entity/Q27270278">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Cobalt(II)_phosphide</td>
    <td>https://en.wikipedia.org/wiki/Cobalt(II)_phosphide</td>
    <td><a href="https://scholia.toolforge.org/Q27695609">Cobalt(II) phosphide</a> (<a href="http://www.wikidata.org/entity/Q27695609">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Lithium_hexafluorosilicate</td>
    <td>https://en.wikipedia.org/wiki/Lithium_hexafluorosilicate</td>
    <td><a href="https://scholia.toolforge.org/Q27921277">lithium hexafluorosilicate</a> (<a href="http://www.wikidata.org/entity/Q27921277">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Cycloheptatrienemolybdenum_tricarbonyl</td>
    <td>https://en.wikipedia.org/wiki/Cycloheptatrienemolybdenum_tricarbonyl</td>
    <td><a href="https://scholia.toolforge.org/Q27983661">cycloheptatrienemolybdenum tricarbonyl</a> (<a href="http://www.wikidata.org/entity/Q27983661">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Dianethole</td>
    <td>https://en.wikipedia.org/wiki/Dianethole</td>
    <td><a href="https://scholia.toolforge.org/Q28209194">dianethole</a> (<a href="http://www.wikidata.org/entity/Q28209194">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Dinosterane</td>
    <td>https://en.wikipedia.org/wiki/Dinosterane</td>
    <td><a href="https://scholia.toolforge.org/Q28209533">dinosterane</a> (<a href="http://www.wikidata.org/entity/Q28209533">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Photoanethole</td>
    <td>https://en.wikipedia.org/wiki/Photoanethole</td>
    <td><a href="https://scholia.toolforge.org/Q28209770">photoanethole</a> (<a href="http://www.wikidata.org/entity/Q28209770">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Acetylated_distarch_adipate</td>
    <td>https://en.wikipedia.org/wiki/Acetylated_distarch_adipate</td>
    <td><a href="https://scholia.toolforge.org/Q2824457">acetylated distarch adipate</a> (<a href="http://www.wikidata.org/entity/Q2824457">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Lead_heptaphosphide</td>
    <td>https://en.wikipedia.org/wiki/Lead_heptaphosphide</td>
    <td><a href="https://scholia.toolforge.org/Q28415280">Lead heptaphosphide</a> (<a href="http://www.wikidata.org/entity/Q28415280">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Sodium_tetracarbonylcobaltate</td>
    <td>https://en.wikipedia.org/wiki/Sodium_tetracarbonylcobaltate</td>
    <td><a href="https://scholia.toolforge.org/Q28417196">Sodium tetracarbonylcobaltate</a> (<a href="http://www.wikidata.org/entity/Q28417196">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Lanthanum_cobaltite</td>
    <td>https://en.wikipedia.org/wiki/Lanthanum_cobaltite</td>
    <td><a href="https://scholia.toolforge.org/Q28455222">lanthanum cobaltite</a> (<a href="http://www.wikidata.org/entity/Q28455222">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Octatetraene</td>
    <td>https://en.wikipedia.org/wiki/Octatetraene</td>
    <td><a href="https://scholia.toolforge.org/Q28455529">octatetraene</a> (<a href="http://www.wikidata.org/entity/Q28455529">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Difluorodisulfanedifluoride</td>
    <td>https://en.wikipedia.org/wiki/Difluorodisulfanedifluoride</td>
    <td><a href="https://scholia.toolforge.org/Q28456177">Difluorodisulfanedifluoride</a> (<a href="http://www.wikidata.org/entity/Q28456177">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/YbBiPt</td>
    <td>https://en.wikipedia.org/wiki/YbBiPt</td>
    <td><a href="https://scholia.toolforge.org/Q28456568">YbBiPt</a> (<a href="http://www.wikidata.org/entity/Q28456568">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Tris(4-bromophenyl)ammoniumyl_hexachloroantimonate</td>
    <td>https://en.wikipedia.org/wiki/Tris(4-bromophenyl)ammoniumyl_hexachloroantimonate</td>
    <td><a href="https://scholia.toolforge.org/Q28457710">tris(4-bromophenyl)ammoniumyl hexachloroantimonate</a> (<a href="http://www.wikidata.org/entity/Q28457710">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Iridium_tetroxide</td>
    <td>https://en.wikipedia.org/wiki/Iridium_tetroxide</td>
    <td><a href="https://scholia.toolforge.org/Q2858011">iridium tetroxide</a> (<a href="http://www.wikidata.org/entity/Q2858011">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Radium_carbonate</td>
    <td>https://en.wikipedia.org/wiki/Radium_carbonate</td>
    <td><a href="https://scholia.toolforge.org/Q28771566">radium carbonate</a> (<a href="http://www.wikidata.org/entity/Q28771566">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Radium_oxide</td>
    <td>https://en.wikipedia.org/wiki/Radium_oxide</td>
    <td><a href="https://scholia.toolforge.org/Q28771573">radium oxide</a> (<a href="http://www.wikidata.org/entity/Q28771573">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Bismuth_phosphide</td>
    <td>https://en.wikipedia.org/wiki/Bismuth_phosphide</td>
    <td><a href="https://scholia.toolforge.org/Q28790590">bismuth phosphide</a> (<a href="http://www.wikidata.org/entity/Q28790590">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Dimanganese_decacarbonyl</td>
    <td>https://en.wikipedia.org/wiki/Dimanganese_decacarbonyl</td>
    <td><a href="https://scholia.toolforge.org/Q2984452">dimanganese decacarbonyl</a> (<a href="http://www.wikidata.org/entity/Q2984452">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Dicarbonyltris(triphenylphosphine)ruthenium(0)</td>
    <td>https://en.wikipedia.org/wiki/Dicarbonyltris(triphenylphosphine)ruthenium(0)</td>
    <td><a href="https://scholia.toolforge.org/Q2990492">dicarbonyltris(triphenylphosphine)ruthenium(0)</a> (<a href="http://www.wikidata.org/entity/Q2990492">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Iron(II)_selenate</td>
    <td>https://en.wikipedia.org/wiki/Iron(II)_selenate</td>
    <td><a href="https://scholia.toolforge.org/Q30020425">Iron(II) selenate</a> (<a href="http://www.wikidata.org/entity/Q30020425">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Protonated_hydrogen_cyanide</td>
    <td>https://en.wikipedia.org/wiki/Protonated_hydrogen_cyanide</td>
    <td><a href="https://scholia.toolforge.org/Q3008064">protonated hydrogen cyanide</a> (<a href="http://www.wikidata.org/entity/Q3008064">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Cellulose_diacetate</td>
    <td>https://en.wikipedia.org/wiki/Cellulose_diacetate</td>
    <td><a href="https://scholia.toolforge.org/Q3025842">cellulose diacetate</a> (<a href="http://www.wikidata.org/entity/Q3025842">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Gallocatechol</td>
    <td>https://en.wikipedia.org/wiki/Gallocatechol</td>
    <td><a href="https://scholia.toolforge.org/Q3044728">gallocatechol</a> (<a href="http://www.wikidata.org/entity/Q3044728">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Lithium_ruthenate</td>
    <td>https://en.wikipedia.org/wiki/Lithium_ruthenate</td>
    <td><a href="https://scholia.toolforge.org/Q30577742">Lithium ruthenate</a> (<a href="http://www.wikidata.org/entity/Q30577742">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Zirconium_perchlorate</td>
    <td>https://en.wikipedia.org/wiki/Zirconium_perchlorate</td>
    <td><a href="https://scholia.toolforge.org/Q30588324">zirconium perchlorate</a> (<a href="http://www.wikidata.org/entity/Q30588324">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Lithium_iridate</td>
    <td>https://en.wikipedia.org/wiki/Lithium_iridate</td>
    <td><a href="https://scholia.toolforge.org/Q30595424">lithium iridate</a> (<a href="http://www.wikidata.org/entity/Q30595424">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Lithium_platinate</td>
    <td>https://en.wikipedia.org/wiki/Lithium_platinate</td>
    <td><a href="https://scholia.toolforge.org/Q30595428">lithium platinate</a> (<a href="http://www.wikidata.org/entity/Q30595428">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Bis(cyclopentadienyl)titanium(III)_chloride</td>
    <td>https://en.wikipedia.org/wiki/Bis(cyclopentadienyl)titanium(III)_chloride</td>
    <td><a href="https://scholia.toolforge.org/Q30605305">Bis(cyclopentadienyl)titanium(III) chloride</a> (<a href="http://www.wikidata.org/entity/Q30605305">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Pentakis(dimethylamido)tantalum</td>
    <td>https://en.wikipedia.org/wiki/Pentakis(dimethylamido)tantalum</td>
    <td><a href="https://scholia.toolforge.org/Q30607953">Pentakis(dimethylamino)tantalum(V)</a> (<a href="http://www.wikidata.org/entity/Q30607953">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Pentamethylcyclopentadienyl_rhodium_dichloride_dimer</td>
    <td>https://en.wikipedia.org/wiki/Pentamethylcyclopentadienyl_rhodium_dichloride_dimer</td>
    <td><a href="https://scholia.toolforge.org/Q30682572">pentamethylcyclopentadienyl rhodium dichloride dimer</a> (<a href="http://www.wikidata.org/entity/Q30682572">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Methyl_perchlorate</td>
    <td>https://en.wikipedia.org/wiki/Methyl_perchlorate</td>
    <td><a href="https://scholia.toolforge.org/Q30688674">methyl perchlorate</a> (<a href="http://www.wikidata.org/entity/Q30688674">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Monosodium_xenate</td>
    <td>https://en.wikipedia.org/wiki/Monosodium_xenate</td>
    <td><a href="https://scholia.toolforge.org/Q30688950">monosodium xenate</a> (<a href="http://www.wikidata.org/entity/Q30688950">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Pentamethylbismuth</td>
    <td>https://en.wikipedia.org/wiki/Pentamethylbismuth</td>
    <td><a href="https://scholia.toolforge.org/Q30694207">Pentamethylbismuth</a> (<a href="http://www.wikidata.org/entity/Q30694207">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Bismuth_ferrite</td>
    <td>https://en.wikipedia.org/wiki/Bismuth_ferrite</td>
    <td><a href="https://scholia.toolforge.org/Q3069714">bismuth ferrite</a> (<a href="http://www.wikidata.org/entity/Q3069714">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Dipotassium_cyclooctatetraenide</td>
    <td>https://en.wikipedia.org/wiki/Dipotassium_cyclooctatetraenide</td>
    <td><a href="https://scholia.toolforge.org/Q30715262">dipotassium cyclooctatetraenide</a> (<a href="http://www.wikidata.org/entity/Q30715262">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Diphenylphosphine_oxide</td>
    <td>https://en.wikipedia.org/wiki/Diphenylphosphine_oxide</td>
    <td><a href="https://scholia.toolforge.org/Q30715316">Diphenylphosphine oxide</a> (<a href="http://www.wikidata.org/entity/Q30715316">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Octaethylporphyrin</td>
    <td>https://en.wikipedia.org/wiki/Octaethylporphyrin</td>
    <td><a href="https://scholia.toolforge.org/Q30715523">Octaethylporphyrin</a> (<a href="http://www.wikidata.org/entity/Q30715523">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Dimethylphosphine_oxide</td>
    <td>https://en.wikipedia.org/wiki/Dimethylphosphine_oxide</td>
    <td><a href="https://scholia.toolforge.org/Q30715687">Dimethylphosphine oxide</a> (<a href="http://www.wikidata.org/entity/Q30715687">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Potassium_tetrachloridocuprate(II)</td>
    <td>https://en.wikipedia.org/wiki/Potassium_tetrachloridocuprate(II)</td>
    <td><a href="https://scholia.toolforge.org/Q30716910">potassium tetrachloridocuprate(II)</a> (<a href="http://www.wikidata.org/entity/Q30716910">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Dicarbonyl(acetylacetonato)rhodium(I)</td>
    <td>https://en.wikipedia.org/wiki/Dicarbonyl(acetylacetonato)rhodium(I)</td>
    <td><a href="https://scholia.toolforge.org/Q30717050">Dicarbonyl(acetylacetonato)rhodium(I)</a> (<a href="http://www.wikidata.org/entity/Q30717050">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Fluorographene</td>
    <td>https://en.wikipedia.org/wiki/Fluorographene</td>
    <td><a href="https://scholia.toolforge.org/Q3074505">Fluorographene</a> (<a href="http://www.wikidata.org/entity/Q3074505">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Actinium(III)_fluoride</td>
    <td>https://en.wikipedia.org/wiki/Actinium(III)_fluoride</td>
    <td><a href="https://scholia.toolforge.org/Q3074510">actinium fluoride</a> (<a href="http://www.wikidata.org/entity/Q3074510">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Phosphatidylinositol_(3,4,5)-trisphosphate</td>
    <td>https://en.wikipedia.org/wiki/Phosphatidylinositol_(3,4,5)-trisphosphate</td>
    <td><a href="https://scholia.toolforge.org/Q3078767">Phosphatidylinositol (3,4,5)-trisphosphate</a> (<a href="http://www.wikidata.org/entity/Q3078767">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Ammonium_tetrathiovanadate</td>
    <td>https://en.wikipedia.org/wiki/Ammonium_tetrathiovanadate</td>
    <td><a href="https://scholia.toolforge.org/Q30947886">ammonium tetrathiovanadate</a> (<a href="http://www.wikidata.org/entity/Q30947886">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Hypothiocyanite</td>
    <td>https://en.wikipedia.org/wiki/Hypothiocyanite</td>
    <td><a href="https://scholia.toolforge.org/Q3144320">Hypothiocyanite</a> (<a href="http://www.wikidata.org/entity/Q3144320">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Actinium(III)_iodide</td>
    <td>https://en.wikipedia.org/wiki/Actinium(III)_iodide</td>
    <td><a href="https://scholia.toolforge.org/Q3154067">actinium triiodide</a> (<a href="http://www.wikidata.org/entity/Q3154067">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Uranium_nitrides</td>
    <td>https://en.wikipedia.org/wiki/Uranium_nitrides</td>
    <td><a href="https://scholia.toolforge.org/Q3181207">diuranium trinitride</a> (<a href="http://www.wikidata.org/entity/Q3181207">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Disodium_tetracarbonylferrate</td>
    <td>https://en.wikipedia.org/wiki/Disodium_tetracarbonylferrate</td>
    <td><a href="https://scholia.toolforge.org/Q3271014">disodium tetracarbonylferrate</a> (<a href="http://www.wikidata.org/entity/Q3271014">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Plutonium_nitride</td>
    <td>https://en.wikipedia.org/wiki/Plutonium_nitride</td>
    <td><a href="https://scholia.toolforge.org/Q3342228">plutonium nitride</a> (<a href="http://www.wikidata.org/entity/Q3342228">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Chlorinated_polyvinyl_chloride</td>
    <td>https://en.wikipedia.org/wiki/Chlorinated_polyvinyl_chloride</td>
    <td><a href="https://scholia.toolforge.org/Q3395510">chlorinated polyvinyl chloride</a> (<a href="http://www.wikidata.org/entity/Q3395510">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Cadmium_hydride</td>
    <td>https://en.wikipedia.org/wiki/Cadmium_hydride</td>
    <td><a href="https://scholia.toolforge.org/Q3462573">cadmium hydride</a> (<a href="http://www.wikidata.org/entity/Q3462573">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Triplet_oxygen</td>
    <td>https://en.wikipedia.org/wiki/Triplet_oxygen</td>
    <td><a href="https://scholia.toolforge.org/Q3497595">triplet oxygen</a> (<a href="http://www.wikidata.org/entity/Q3497595">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Actinium(III)_sulfide</td>
    <td>https://en.wikipedia.org/wiki/Actinium(III)_sulfide</td>
    <td><a href="https://scholia.toolforge.org/Q3539686">actinium(III) sulfide</a> (<a href="http://www.wikidata.org/entity/Q3539686">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Silicotungstic_acid</td>
    <td>https://en.wikipedia.org/wiki/Silicotungstic_acid</td>
    <td><a href="https://scholia.toolforge.org/Q3604564">Silicotungstic acid</a> (<a href="http://www.wikidata.org/entity/Q3604564">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Chlorotoxin</td>
    <td>https://en.wikipedia.org/wiki/Chlorotoxin</td>
    <td><a href="https://scholia.toolforge.org/Q3680957">chlorotoxin</a> (<a href="http://www.wikidata.org/entity/Q3680957">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Dimethyldioctadecylammonium_bromide</td>
    <td>https://en.wikipedia.org/wiki/Dimethyldioctadecylammonium_bromide</td>
    <td><a href="https://scholia.toolforge.org/Q3700517">DODAB</a> (<a href="http://www.wikidata.org/entity/Q3700517">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Nitrogen_pentahydride</td>
    <td>https://en.wikipedia.org/wiki/Nitrogen_pentahydride</td>
    <td><a href="https://scholia.toolforge.org/Q37497367">nitrogen pentahydride</a> (<a href="http://www.wikidata.org/entity/Q37497367">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Tungsten(III)_oxide</td>
    <td>https://en.wikipedia.org/wiki/Tungsten(III)_oxide</td>
    <td><a href="https://scholia.toolforge.org/Q379014">tungsten(III) oxide</a> (<a href="http://www.wikidata.org/entity/Q379014">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Triiron_dodecacarbonyl</td>
    <td>https://en.wikipedia.org/wiki/Triiron_dodecacarbonyl</td>
    <td><a href="https://scholia.toolforge.org/Q382703">triiron dodecacarbonyl</a> (<a href="http://www.wikidata.org/entity/Q382703">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Terbium_silicide</td>
    <td>https://en.wikipedia.org/wiki/Terbium_silicide</td>
    <td><a href="https://scholia.toolforge.org/Q3867223">terbium silicide</a> (<a href="http://www.wikidata.org/entity/Q3867223">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Peroxomonosulfate</td>
    <td>https://en.wikipedia.org/wiki/Peroxomonosulfate</td>
    <td><a href="https://scholia.toolforge.org/Q3900055">peroxomonosulfate</a> (<a href="http://www.wikidata.org/entity/Q3900055">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Dibudinic_acid</td>
    <td>https://en.wikipedia.org/wiki/Dibudinic_acid</td>
    <td><a href="https://scholia.toolforge.org/Q39048804">dibudinic acid</a> (<a href="http://www.wikidata.org/entity/Q39048804">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Yoda1</td>
    <td>https://en.wikipedia.org/wiki/Yoda1</td>
    <td><a href="https://scholia.toolforge.org/Q39049686">Yoda1</a> (<a href="http://www.wikidata.org/entity/Q39049686">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Tungsten_diarsenide</td>
    <td>https://en.wikipedia.org/wiki/Tungsten_diarsenide</td>
    <td><a href="https://scholia.toolforge.org/Q4069954">tungsten(VI) arsenide</a> (<a href="http://www.wikidata.org/entity/Q4069954">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Yttrium_acetylacetonate</td>
    <td>https://en.wikipedia.org/wiki/Yttrium_acetylacetonate</td>
    <td><a href="https://scholia.toolforge.org/Q4073298">yttrium acetylacetonate</a> (<a href="http://www.wikidata.org/entity/Q4073298">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Scandium_acetylacetonate</td>
    <td>https://en.wikipedia.org/wiki/Scandium_acetylacetonate</td>
    <td><a href="https://scholia.toolforge.org/Q4073301">scandium acetylacetonate</a> (<a href="http://www.wikidata.org/entity/Q4073301">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Methylaluminoxane</td>
    <td>https://en.wikipedia.org/wiki/Methylaluminoxane</td>
    <td><a href="https://scholia.toolforge.org/Q408080">methylaluminoxane</a> (<a href="http://www.wikidata.org/entity/Q408080">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Titanium_aluminide</td>
    <td>https://en.wikipedia.org/wiki/Titanium_aluminide</td>
    <td><a href="https://scholia.toolforge.org/Q408746">titanium aluminide</a> (<a href="http://www.wikidata.org/entity/Q408746">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Acid_Red_13</td>
    <td>https://en.wikipedia.org/wiki/Acid_red_13</td>
    <td><a href="https://scholia.toolforge.org/Q40888254">Acid Red 13</a> (<a href="http://www.wikidata.org/entity/Q40888254">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Lithium_hexafluorogermanate</td>
    <td>https://en.wikipedia.org/wiki/Lithium_hexafluorogermanate</td>
    <td><a href="https://scholia.toolforge.org/Q40889202">Lithium hexafluorogermanate</a> (<a href="http://www.wikidata.org/entity/Q40889202">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Indium(I)_bromide</td>
    <td>https://en.wikipedia.org/wiki/Indium(I)_bromide</td>
    <td><a href="https://scholia.toolforge.org/Q4096880">indium(I) bromide</a> (<a href="http://www.wikidata.org/entity/Q4096880">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Boron_suboxide</td>
    <td>https://en.wikipedia.org/wiki/Boron_suboxide</td>
    <td><a href="https://scholia.toolforge.org/Q4120057">Boron suboxide</a> (<a href="http://www.wikidata.org/entity/Q4120057">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Polylactic_acid</td>
    <td>https://en.wikipedia.org/wiki/Polylactic_acid</td>
    <td><a href="https://scholia.toolforge.org/Q413769">polylactic acid</a> (<a href="http://www.wikidata.org/entity/Q413769">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Strontium_hydride</td>
    <td>https://en.wikipedia.org/wiki/Strontium_hydride</td>
    <td><a href="https://scholia.toolforge.org/Q4138050">strontium hydride</a> (<a href="http://www.wikidata.org/entity/Q4138050">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Actinium(III)_hydroxide</td>
    <td>https://en.wikipedia.org/wiki/Actinium(III)_hydroxide</td>
    <td><a href="https://scholia.toolforge.org/Q4138095">actinium hydroxide</a> (<a href="http://www.wikidata.org/entity/Q4138095">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Radium_hydroxide</td>
    <td>https://en.wikipedia.org/wiki/Radium_hydroxide</td>
    <td><a href="https://scholia.toolforge.org/Q4138111">radium hydroxide</a> (<a href="http://www.wikidata.org/entity/Q4138111">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Nisin</td>
    <td>https://en.wikipedia.org/wiki/Nisin</td>
    <td><a href="https://scholia.toolforge.org/Q415798">nisin</a> (<a href="http://www.wikidata.org/entity/Q415798">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Cobalt(II)_hydride</td>
    <td>https://en.wikipedia.org/wiki/Cobalt(II)_hydride</td>
    <td><a href="https://scholia.toolforge.org/Q4161299">cobalt(II) hydride</a> (<a href="http://www.wikidata.org/entity/Q4161299">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Molybdenum_dichloride_dioxide</td>
    <td>https://en.wikipedia.org/wiki/Molybdenum_dichloride_dioxide</td>
    <td><a href="https://scholia.toolforge.org/Q4161974">molybdenum dichloride dioxide</a> (<a href="http://www.wikidata.org/entity/Q4161974">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Collins_reagent</td>
    <td>https://en.wikipedia.org/wiki/Collins_reagent</td>
    <td><a href="https://scholia.toolforge.org/Q416217">Collins reagent</a> (<a href="http://www.wikidata.org/entity/Q416217">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Molybdenum_diphosphide</td>
    <td>https://en.wikipedia.org/wiki/Molybdenum_diphosphide</td>
    <td><a href="https://scholia.toolforge.org/Q4162492">Molybdenum diphosphide</a> (<a href="http://www.wikidata.org/entity/Q4162492">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Cobalt_green</td>
    <td>https://en.wikipedia.org/wiki/Cobalt_green</td>
    <td><a href="https://scholia.toolforge.org/Q416459">cobalt green</a> (<a href="http://www.wikidata.org/entity/Q416459">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Silver_subfluoride</td>
    <td>https://en.wikipedia.org/wiki/Silver_subfluoride</td>
    <td><a href="https://scholia.toolforge.org/Q417478">silver subfluoride</a> (<a href="http://www.wikidata.org/entity/Q417478">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Radium_iodate</td>
    <td>https://en.wikipedia.org/wiki/Radium_iodate</td>
    <td><a href="https://scholia.toolforge.org/Q4202638">cesium arsenate</a> (<a href="http://www.wikidata.org/entity/Q4202638">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Radium_iodide</td>
    <td>https://en.wikipedia.org/wiki/Radium_iodide</td>
    <td><a href="https://scholia.toolforge.org/Q4202665">radium(II) iodide</a> (<a href="http://www.wikidata.org/entity/Q4202665">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Xenon_hexafluoroplatinate</td>
    <td>https://en.wikipedia.org/wiki/Xenon_hexafluoroplatinate</td>
    <td><a href="https://scholia.toolforge.org/Q420831">xenon hexafluoroplatinate</a> (<a href="http://www.wikidata.org/entity/Q420831">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Ruthenium_red</td>
    <td>https://en.wikipedia.org/wiki/Ruthenium_red</td>
    <td><a href="https://scholia.toolforge.org/Q424006">ruthenium red</a> (<a href="http://www.wikidata.org/entity/Q424006">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Tantalum_hafnium_carbide</td>
    <td>https://en.wikipedia.org/wiki/Tantalum_hafnium_carbide</td>
    <td><a href="https://scholia.toolforge.org/Q424268">tantalum hafnium carbide</a> (<a href="http://www.wikidata.org/entity/Q424268">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Polyvinyl_butyral</td>
    <td>https://en.wikipedia.org/wiki/Polyvinyl_butyral</td>
    <td><a href="https://scholia.toolforge.org/Q424631">polyvinyl butyral</a> (<a href="http://www.wikidata.org/entity/Q424631">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Maitotoxin</td>
    <td>https://en.wikipedia.org/wiki/Maitotoxin</td>
    <td><a href="https://scholia.toolforge.org/Q425072">maitotoxin</a> (<a href="http://www.wikidata.org/entity/Q425072">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Rhenium_diboride</td>
    <td>https://en.wikipedia.org/wiki/Rhenium_diboride</td>
    <td><a href="https://scholia.toolforge.org/Q425164">rhenium diboride</a> (<a href="http://www.wikidata.org/entity/Q425164">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Brown_FK</td>
    <td>https://en.wikipedia.org/wiki/Brown_FK</td>
    <td><a href="https://scholia.toolforge.org/Q425437">brown FK</a> (<a href="http://www.wikidata.org/entity/Q425437">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Tantalum_carbide</td>
    <td>https://en.wikipedia.org/wiki/Tantalum_carbide</td>
    <td><a href="https://scholia.toolforge.org/Q426498">tantalum carbide</a> (<a href="http://www.wikidata.org/entity/Q426498">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Actinium(III)_nitrate</td>
    <td>https://en.wikipedia.org/wiki/Actinium(III)_nitrate</td>
    <td><a href="https://scholia.toolforge.org/Q4321577">actinium(III) nitrate</a> (<a href="http://www.wikidata.org/entity/Q4321577">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Cadmium_nitride</td>
    <td>https://en.wikipedia.org/wiki/Cadmium_nitride</td>
    <td><a href="https://scholia.toolforge.org/Q4321616">cadmium nitride</a> (<a href="http://www.wikidata.org/entity/Q4321616">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Rubidium_ozonide</td>
    <td>https://en.wikipedia.org/wiki/Rubidium_ozonide</td>
    <td><a href="https://scholia.toolforge.org/Q4332243">rubidium ozonide</a> (<a href="http://www.wikidata.org/entity/Q4332243">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Actinium(III)_oxybromide</td>
    <td>https://en.wikipedia.org/wiki/Actinium(III)_oxybromide</td>
    <td><a href="https://scholia.toolforge.org/Q4332790">Actinium(III) oxybromide</a> (<a href="http://www.wikidata.org/entity/Q4332790">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Yttrium_oxyfluoride</td>
    <td>https://en.wikipedia.org/wiki/Yttrium_oxyfluoride</td>
    <td><a href="https://scholia.toolforge.org/Q4332915">yttrium oxyfluoride</a> (<a href="http://www.wikidata.org/entity/Q4332915">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Lanthanum_oxyfluoride</td>
    <td>https://en.wikipedia.org/wiki/Lanthanum_oxyfluoride</td>
    <td><a href="https://scholia.toolforge.org/Q4332916">Lanthanum oxyfluoride</a> (<a href="http://www.wikidata.org/entity/Q4332916">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Actinium(III)_phosphate</td>
    <td>https://en.wikipedia.org/wiki/Actinium(III)_phosphate</td>
    <td><a href="https://scholia.toolforge.org/Q4337162">actinium(III) orthophosphate</a> (<a href="http://www.wikidata.org/entity/Q4337162">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Rubidium_peroxide</td>
    <td>https://en.wikipedia.org/wiki/Rubidium_peroxide</td>
    <td><a href="https://scholia.toolforge.org/Q4351683">rubidium peroxide</a> (<a href="http://www.wikidata.org/entity/Q4351683">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Caesium_peroxide</td>
    <td>https://en.wikipedia.org/wiki/Caesium_peroxide</td>
    <td><a href="https://scholia.toolforge.org/Q4351685">cesium peroxide</a> (<a href="http://www.wikidata.org/entity/Q4351685">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Dicobalt_silicide</td>
    <td>https://en.wikipedia.org/wiki/Dicobalt_silicide</td>
    <td><a href="https://scholia.toolforge.org/Q4419230">Dicobalt silicide</a> (<a href="http://www.wikidata.org/entity/Q4419230">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Cobalt_monosilicide</td>
    <td>https://en.wikipedia.org/wiki/Cobalt_monosilicide</td>
    <td><a href="https://scholia.toolforge.org/Q4419233">cobalt monosilicide</a> (<a href="http://www.wikidata.org/entity/Q4419233">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Manganese_monosilicide</td>
    <td>https://en.wikipedia.org/wiki/Manganese_monosilicide</td>
    <td><a href="https://scholia.toolforge.org/Q4419236">manganese monosilicide</a> (<a href="http://www.wikidata.org/entity/Q4419236">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Polonium(IV)_sulfate</td>
    <td>https://en.wikipedia.org/wiki/Polonium(IV)_sulfate</td>
    <td><a href="https://scholia.toolforge.org/Q4445813">polonium(IV) sulfate</a> (<a href="http://www.wikidata.org/entity/Q4445813">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Radium_sulfate</td>
    <td>https://en.wikipedia.org/wiki/Radium_sulfate</td>
    <td><a href="https://scholia.toolforge.org/Q4445816">radium sulfate</a> (<a href="http://www.wikidata.org/entity/Q4445816">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Osmium_tetrasulfide</td>
    <td>https://en.wikipedia.org/wiki/Osmium_tetrasulfide</td>
    <td><a href="https://scholia.toolforge.org/Q4445863">osmium(VIII) sulfide</a> (<a href="http://www.wikidata.org/entity/Q4445863">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Technetium(VII)_sulfide</td>
    <td>https://en.wikipedia.org/wiki/Technetium(VII)_sulfide</td>
    <td><a href="https://scholia.toolforge.org/Q4445881">technetium(VII) sulfide</a> (<a href="http://www.wikidata.org/entity/Q4445881">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Titanium(III)_sulfide</td>
    <td>https://en.wikipedia.org/wiki/Titanium(III)_sulfide</td>
    <td><a href="https://scholia.toolforge.org/Q4445883">titanium sulfide</a> (<a href="http://www.wikidata.org/entity/Q4445883">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Nitratoauric_acid</td>
    <td>https://en.wikipedia.org/wiki/Nitratoauric_acid</td>
    <td><a href="https://scholia.toolforge.org/Q4456639">gold(III) hydrogen nitrate</a> (<a href="http://www.wikidata.org/entity/Q4456639">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Trimolybdenum_phosphide</td>
    <td>https://en.wikipedia.org/wiki/Trimolybdenum_phosphide</td>
    <td><a href="https://scholia.toolforge.org/Q4492133">Trimolybdenum phosphide</a> (<a href="http://www.wikidata.org/entity/Q4492133">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Caesium_phosphide</td>
    <td>https://en.wikipedia.org/wiki/Caesium_phosphide</td>
    <td><a href="https://scholia.toolforge.org/Q4492135">Caesium phosphide</a> (<a href="http://www.wikidata.org/entity/Q4492135">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Osmium(IV)_fluoride</td>
    <td>https://en.wikipedia.org/wiki/Osmium(IV)_fluoride</td>
    <td><a href="https://scholia.toolforge.org/Q4493218">osmium(IV) fluoride</a> (<a href="http://www.wikidata.org/entity/Q4493218">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Osmium_octafluoride</td>
    <td>https://en.wikipedia.org/wiki/Osmium_octafluoride</td>
    <td><a href="https://scholia.toolforge.org/Q4493219">osmium(VIII) fluoride</a> (<a href="http://www.wikidata.org/entity/Q4493219">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Protactinium(V)_fluoride</td>
    <td>https://en.wikipedia.org/wiki/Protactinium(V)_fluoride</td>
    <td><a href="https://scholia.toolforge.org/Q4493226">protactinium(V) fluoride</a> (<a href="http://www.wikidata.org/entity/Q4493226">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Tungsten(II)_chloride</td>
    <td>https://en.wikipedia.org/wiki/Tungsten(II)_chloride</td>
    <td><a href="https://scholia.toolforge.org/Q4498197">tungsten(II) chloride</a> (<a href="http://www.wikidata.org/entity/Q4498197">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Iridium(II)_chloride</td>
    <td>https://en.wikipedia.org/wiki/Iridium(II)_chloride</td>
    <td><a href="https://scholia.toolforge.org/Q4498213">iridium(II) chloride</a> (<a href="http://www.wikidata.org/entity/Q4498213">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Acetylferrocene</td>
    <td>https://en.wikipedia.org/wiki/Acetylferrocene</td>
    <td><a href="https://scholia.toolforge.org/Q4673312">acetylferrocene</a> (<a href="http://www.wikidata.org/entity/Q4673312">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Americium(III)_bromide</td>
    <td>https://en.wikipedia.org/wiki/Americium(III)_bromide</td>
    <td><a href="https://scholia.toolforge.org/Q467634">americium(III) bromide</a> (<a href="http://www.wikidata.org/entity/Q467634">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Americium(III)_iodide</td>
    <td>https://en.wikipedia.org/wiki/Americium(III)_iodide</td>
    <td><a href="https://scholia.toolforge.org/Q467656">americium(III) iodide</a> (<a href="http://www.wikidata.org/entity/Q467656">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Adenosine_thiamine_diphosphate</td>
    <td>https://en.wikipedia.org/wiki/Adenosine_thiamine_diphosphate</td>
    <td><a href="https://scholia.toolforge.org/Q4682284">Adenosine thiamine diphosphate</a> (<a href="http://www.wikidata.org/entity/Q4682284">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Aluminium_gallium_indium_phosphide</td>
    <td>https://en.wikipedia.org/wiki/Aluminium_gallium_indium_phosphide</td>
    <td><a href="https://scholia.toolforge.org/Q4737385">Aluminium gallium indium phosphide</a> (<a href="http://www.wikidata.org/entity/Q4737385">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Amavadin</td>
    <td>https://en.wikipedia.org/wiki/Amavadin</td>
    <td><a href="https://scholia.toolforge.org/Q4740693">amavadin</a> (<a href="http://www.wikidata.org/entity/Q4740693">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Shvo_catalyst</td>
    <td>https://en.wikipedia.org/wiki/Shvo_catalyst</td>
    <td><a href="https://scholia.toolforge.org/Q4788036">Shvo catalyst</a> (<a href="http://www.wikidata.org/entity/Q4788036">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Nickel_bis(dimethyldithiocarbamate)</td>
    <td>https://en.wikipedia.org/wiki/Nickel_bis(dimethyldithiocarbamate)</td>
    <td><a href="https://scholia.toolforge.org/Q48791498">Nickel bis(dimethyldithiocarbamate)</a> (<a href="http://www.wikidata.org/entity/Q48791498">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Iridium(III)_sulfide</td>
    <td>https://en.wikipedia.org/wiki/Iridium(III)_sulfide</td>
    <td><a href="https://scholia.toolforge.org/Q48796552">iridium(III) sulfide</a> (<a href="http://www.wikidata.org/entity/Q48796552">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Phenyl(trichloromethyl)mercury</td>
    <td>https://en.wikipedia.org/wiki/Phenyl(trichloromethyl)mercury</td>
    <td><a href="https://scholia.toolforge.org/Q48850886">Phenyl(trichloromethyl)mercury</a> (<a href="http://www.wikidata.org/entity/Q48850886">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Beryllium_chromate</td>
    <td>https://en.wikipedia.org/wiki/Beryllium_chromate</td>
    <td><a href="https://scholia.toolforge.org/Q48937530">Beryllium chromate</a> (<a href="http://www.wikidata.org/entity/Q48937530">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Cerium(IV)_selenate</td>
    <td>https://en.wikipedia.org/wiki/Cerium(IV)_selenate</td>
    <td><a href="https://scholia.toolforge.org/Q48937739">cerium(IV) selenate</a> (<a href="http://www.wikidata.org/entity/Q48937739">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Promethium(III)_nitrate</td>
    <td>https://en.wikipedia.org/wiki/Promethium(III)_nitrate</td>
    <td><a href="https://scholia.toolforge.org/Q48937859">promethium(III) nitrate</a> (<a href="http://www.wikidata.org/entity/Q48937859">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Promethium(III)_hydroxide</td>
    <td>https://en.wikipedia.org/wiki/Promethium(III)_hydroxide</td>
    <td><a href="https://scholia.toolforge.org/Q48937875">Promethium hydroxide</a> (<a href="http://www.wikidata.org/entity/Q48937875">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Europium_hydride</td>
    <td>https://en.wikipedia.org/wiki/Europium_hydride</td>
    <td><a href="https://scholia.toolforge.org/Q48937885">europium(II) hydride</a> (<a href="http://www.wikidata.org/entity/Q48937885">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Cerium_monoselenide</td>
    <td>https://en.wikipedia.org/wiki/Cerium_monoselenide</td>
    <td><a href="https://scholia.toolforge.org/Q48937888">cerium monoselenide</a> (<a href="http://www.wikidata.org/entity/Q48937888">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Sodium_hydroselenide</td>
    <td>https://en.wikipedia.org/wiki/Sodium_hydroselenide</td>
    <td><a href="https://scholia.toolforge.org/Q48938043">sodium hydroselenide</a> (<a href="http://www.wikidata.org/entity/Q48938043">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Beryllium_azide</td>
    <td>https://en.wikipedia.org/wiki/Beryllium_azide</td>
    <td><a href="https://scholia.toolforge.org/Q4896099">beryllium azide</a> (<a href="http://www.wikidata.org/entity/Q4896099">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Methylpropyltryptamine</td>
    <td>https://en.wikipedia.org/wiki/Methylpropyltryptamine</td>
    <td><a href="https://scholia.toolforge.org/Q48968297">methylpropyltryptamine</a> (<a href="http://www.wikidata.org/entity/Q48968297">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Telluropyrylium</td>
    <td>https://en.wikipedia.org/wiki/Telluropyrylium</td>
    <td><a href="https://scholia.toolforge.org/Q48996169">telluropyrylium</a> (<a href="http://www.wikidata.org/entity/Q48996169">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Bismuth_silicon_oxide</td>
    <td>https://en.wikipedia.org/wiki/Bismuth_silicon_oxide</td>
    <td><a href="https://scholia.toolforge.org/Q4918352">bismuth silicon oxide</a> (<a href="http://www.wikidata.org/entity/Q4918352">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Lutetium_vanadate</td>
    <td>https://en.wikipedia.org/wiki/Lutetium_vanadate</td>
    <td><a href="https://scholia.toolforge.org/Q49748121">lutetium vanadate</a> (<a href="http://www.wikidata.org/entity/Q49748121">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Cadmium(I)_tetrachloroaluminate</td>
    <td>https://en.wikipedia.org/wiki/Cadmium(I)_tetrachloroaluminate</td>
    <td><a href="https://scholia.toolforge.org/Q5016546">cadmium(I) tetrachloroaluminate</a> (<a href="http://www.wikidata.org/entity/Q5016546">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Caesium_cadmium_bromide</td>
    <td>https://en.wikipedia.org/wiki/Caesium_cadmium_bromide</td>
    <td><a href="https://scholia.toolforge.org/Q5017045">caesium cadmium bromide</a> (<a href="http://www.wikidata.org/entity/Q5017045">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Caesium_cadmium_chloride</td>
    <td>https://en.wikipedia.org/wiki/Caesium_cadmium_chloride</td>
    <td><a href="https://scholia.toolforge.org/Q5017047">caesium cadmium chloride</a> (<a href="http://www.wikidata.org/entity/Q5017047">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Caesium_dodecaborate</td>
    <td>https://en.wikipedia.org/wiki/Caesium_dodecaborate</td>
    <td><a href="https://scholia.toolforge.org/Q5017048">caesium dodecaborate</a> (<a href="http://www.wikidata.org/entity/Q5017048">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Caesium_hexafluorocobaltate(IV)</td>
    <td>https://en.wikipedia.org/wiki/Caesium_hexafluorocobaltate(IV)</td>
    <td><a href="https://scholia.toolforge.org/Q5017049">caesium hexafluorocobaltate(IV)</a> (<a href="http://www.wikidata.org/entity/Q5017049">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Caesium_lithium_borate</td>
    <td>https://en.wikipedia.org/wiki/Caesium_lithium_borate</td>
    <td><a href="https://scholia.toolforge.org/Q5017050">caesium lithium borate</a> (<a href="http://www.wikidata.org/entity/Q5017050">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Caesium_hexafluorocuprate(IV)</td>
    <td>https://en.wikipedia.org/wiki/Caesium_hexafluorocuprate(IV)</td>
    <td><a href="https://scholia.toolforge.org/Q5017051">caesium hexafluorocuprate(IV)</a> (<a href="http://www.wikidata.org/entity/Q5017051">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Calcium_copper_titanate</td>
    <td>https://en.wikipedia.org/wiki/Calcium_copper_titanate</td>
    <td><a href="https://scholia.toolforge.org/Q5018824">Calcium copper titanate</a> (<a href="http://www.wikidata.org/entity/Q5018824">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Chlorine_tetroxide</td>
    <td>https://en.wikipedia.org/wiki/Chlorine_tetroxide</td>
    <td><a href="https://scholia.toolforge.org/Q5102956">chlorine tetroxide</a> (<a href="http://www.wikidata.org/entity/Q5102956">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Chloro(cyclopentadienyl)bis(triphenylphosphine)ruthenium</td>
    <td>https://en.wikipedia.org/wiki/Chloro(cyclopentadienyl)bis(triphenylphosphine)ruthenium</td>
    <td><a href="https://scholia.toolforge.org/Q5102986">chloro(cyclopentadienyl)bis(triphenylphosphine)ruthenium</a> (<a href="http://www.wikidata.org/entity/Q5102986">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Chloro(tetrahydrothiophene)gold(I)</td>
    <td>https://en.wikipedia.org/wiki/Chloro(tetrahydrothiophene)gold(I)</td>
    <td><a href="https://scholia.toolforge.org/Q5102989">chloro(tetrahydrothiophene)gold(I)</a> (<a href="http://www.wikidata.org/entity/Q5102989">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Chromium(I)_hydride</td>
    <td>https://en.wikipedia.org/wiki/Chromium(I)_hydride</td>
    <td><a href="https://scholia.toolforge.org/Q5113812">Chromium(I) hydride</a> (<a href="http://www.wikidata.org/entity/Q5113812">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Chromium(II)_hydride</td>
    <td>https://en.wikipedia.org/wiki/Chromium(II)_hydride</td>
    <td><a href="https://scholia.toolforge.org/Q5113814">chromium(II) hydride</a> (<a href="http://www.wikidata.org/entity/Q5113814">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Chromium_acetate_hydroxide</td>
    <td>https://en.wikipedia.org/wiki/Chromium_acetate_hydroxide</td>
    <td><a href="https://scholia.toolforge.org/Q5113827">chromium acetate hydroxide</a> (<a href="http://www.wikidata.org/entity/Q5113827">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Tetramethylammonium_pentafluoroxenate</td>
    <td>https://en.wikipedia.org/wiki/Tetramethylammonium_pentafluoroxenate</td>
    <td><a href="https://scholia.toolforge.org/Q511638">tetramethylammonium pentafluoroxenate</a> (<a href="http://www.wikidata.org/entity/Q511638">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Cinchotannic_acid</td>
    <td>https://en.wikipedia.org/wiki/Cinchotannic_acid</td>
    <td><a href="https://scholia.toolforge.org/Q5120194">Cinchotannic acid</a> (<a href="http://www.wikidata.org/entity/Q5120194">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Cobatoxin</td>
    <td>https://en.wikipedia.org/wiki/Cobatoxin</td>
    <td><a href="https://scholia.toolforge.org/Q5138732">Cobatoxin</a> (<a href="http://www.wikidata.org/entity/Q5138732">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Convallarin</td>
    <td>https://en.wikipedia.org/wiki/Convallarin</td>
    <td><a href="https://scholia.toolforge.org/Q5166116">convallarin</a> (<a href="http://www.wikidata.org/entity/Q5166116">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Digallane</td>
    <td>https://en.wikipedia.org/wiki/Digallane</td>
    <td><a href="https://scholia.toolforge.org/Q516785">digallane</a> (<a href="http://www.wikidata.org/entity/Q516785">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Copper_ibuprofenate</td>
    <td>https://en.wikipedia.org/wiki/Copper_ibuprofenate</td>
    <td><a href="https://scholia.toolforge.org/Q5168779">Copper ibuprofenate</a> (<a href="http://www.wikidata.org/entity/Q5168779">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Cyclobutadieneiron_tricarbonyl</td>
    <td>https://en.wikipedia.org/wiki/Cyclobutadieneiron_tricarbonyl</td>
    <td><a href="https://scholia.toolforge.org/Q5198676">Cyclobutadieneiron tricarbonyl</a> (<a href="http://www.wikidata.org/entity/Q5198676">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Cyclooctatetraenide_anion</td>
    <td>https://en.wikipedia.org/wiki/Cyclooctatetraenide_anion</td>
    <td><a href="https://scholia.toolforge.org/Q5198907">cyclooctatetraenide anion</a> (<a href="http://www.wikidata.org/entity/Q5198907">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Cyclopentadienylcobalt_dicarbonyl</td>
    <td>https://en.wikipedia.org/wiki/Cyclopentadienylcobalt_dicarbonyl</td>
    <td><a href="https://scholia.toolforge.org/Q5198926">cyclopentadienylcobalt dicarbonyl</a> (<a href="http://www.wikidata.org/entity/Q5198926">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Cyclopentadienyl_allyl_palladium</td>
    <td>https://en.wikipedia.org/wiki/Cyclopentadienyl_allyl_palladium</td>
    <td><a href="https://scholia.toolforge.org/Q5198927">cyclopentadienyl allyl palladium</a> (<a href="http://www.wikidata.org/entity/Q5198927">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Cyclopentadienyliron_dicarbonyl_iodide</td>
    <td>https://en.wikipedia.org/wiki/Cyclopentadienyliron_dicarbonyl_iodide</td>
    <td><a href="https://scholia.toolforge.org/Q5198928">Cyclopentadienyliron dicarbonyl iodide</a> (<a href="http://www.wikidata.org/entity/Q5198928">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/DEAE-Sepharose</td>
    <td>https://en.wikipedia.org/wiki/DEAE-Sepharose</td>
    <td><a href="https://scholia.toolforge.org/Q5204759">DEAE-Sepharose</a> (<a href="http://www.wikidata.org/entity/Q5204759">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Decamethyldizincocene</td>
    <td>https://en.wikipedia.org/wiki/Decamethyldizincocene</td>
    <td><a href="https://scholia.toolforge.org/Q5248734">Decamethyldizincocene</a> (<a href="http://www.wikidata.org/entity/Q5248734">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Dichlorobis(ethylenediamine)nickel(II)</td>
    <td>https://en.wikipedia.org/wiki/Dichlorobis(ethylenediamine)nickel(II)</td>
    <td><a href="https://scholia.toolforge.org/Q5272477">Dichlorobis(ethylenediamine)nickel(II)</a> (<a href="http://www.wikidata.org/entity/Q5272477">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Ditungsten_tetra(hpp)</td>
    <td>https://en.wikipedia.org/wiki/Ditungsten_tetra(hpp)</td>
    <td><a href="https://scholia.toolforge.org/Q5283737">Ditungsten tetra(hpp)</a> (<a href="http://www.wikidata.org/entity/Q5283737">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Dodecacalcium_hepta-aluminate</td>
    <td>https://en.wikipedia.org/wiki/Dodecacalcium_hepta-aluminate</td>
    <td><a href="https://scholia.toolforge.org/Q5287801">Dodecacalcium hepta-aluminate</a> (<a href="http://www.wikidata.org/entity/Q5287801">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Epicutissimin_A</td>
    <td>https://en.wikipedia.org/wiki/Epicutissimin_A</td>
    <td><a href="https://scholia.toolforge.org/Q5382668">Epicutissimin A</a> (<a href="http://www.wikidata.org/entity/Q5382668">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Deoxyadenosyl_radical</td>
    <td>https://en.wikipedia.org/wiki/Deoxyadenosyl_radical</td>
    <td><a href="https://scholia.toolforge.org/Q55080209">Deoxyadenosyl radical</a> (<a href="http://www.wikidata.org/entity/Q55080209">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/(Butadiene)iron_tricarbonyl</td>
    <td>https://en.wikipedia.org/wiki/(Butadiene)iron_tricarbonyl</td>
    <td><a href="https://scholia.toolforge.org/Q55086423">(butadiene)iron tricarbonyl</a> (<a href="http://www.wikidata.org/entity/Q55086423">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Gallium_maltolate</td>
    <td>https://en.wikipedia.org/wiki/Gallium_maltolate</td>
    <td><a href="https://scholia.toolforge.org/Q5519111">Gallium maltolate</a> (<a href="http://www.wikidata.org/entity/Q5519111">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Ferrichrome_A</td>
    <td>https://en.wikipedia.org/wiki/Ferrichrome_A</td>
    <td><a href="https://scholia.toolforge.org/Q55286742">Ferrichrome A</a> (<a href="http://www.wikidata.org/entity/Q55286742">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Praseodymium_arsenate</td>
    <td>https://en.wikipedia.org/wiki/Praseodymium_arsenate</td>
    <td><a href="https://scholia.toolforge.org/Q55581001">praseodymium(III) arsonate</a> (<a href="http://www.wikidata.org/entity/Q55581001">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Neodymium_arsenate</td>
    <td>https://en.wikipedia.org/wiki/Neodymium_arsenate</td>
    <td><a href="https://scholia.toolforge.org/Q55581017">neodymium(III) arsenate</a> (<a href="http://www.wikidata.org/entity/Q55581017">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Samarium(III)_arsenate</td>
    <td>https://en.wikipedia.org/wiki/Samarium(III)_arsenate</td>
    <td><a href="https://scholia.toolforge.org/Q55581070">samarium(III) arsonate</a> (<a href="http://www.wikidata.org/entity/Q55581070">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Europium(III)_arsenate</td>
    <td>https://en.wikipedia.org/wiki/Europium(III)_arsenate</td>
    <td><a href="https://scholia.toolforge.org/Q55581092">europium(III) arsenate</a> (<a href="http://www.wikidata.org/entity/Q55581092">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Carbomethoxymethylenetriphenylphosphorane</td>
    <td>https://en.wikipedia.org/wiki/Carbomethoxymethylenetriphenylphosphorane</td>
    <td><a href="https://scholia.toolforge.org/Q55606637">carbomethoxymethylenetriphenylphosphorane</a> (<a href="http://www.wikidata.org/entity/Q55606637">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Cembratrienol</td>
    <td>https://en.wikipedia.org/wiki/Cembratrienol</td>
    <td><a href="https://scholia.toolforge.org/Q55606816">cembratrienol</a> (<a href="http://www.wikidata.org/entity/Q55606816">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Dihydropicrotoxinin</td>
    <td>https://en.wikipedia.org/wiki/Dihydropicrotoxinin</td>
    <td><a href="https://scholia.toolforge.org/Q55609587">dihydropicrotoxinin</a> (<a href="http://www.wikidata.org/entity/Q55609587">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Lead_magnesium_niobate</td>
    <td>https://en.wikipedia.org/wiki/Lead_magnesium_niobate</td>
    <td><a href="https://scholia.toolforge.org/Q55616680">Lead magnesium niobate</a> (<a href="http://www.wikidata.org/entity/Q55616680">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Pentamethylmolybdenum</td>
    <td>https://en.wikipedia.org/wiki/Pentamethylmolybdenum</td>
    <td><a href="https://scholia.toolforge.org/Q55629455">Pentamethylmolybdenum</a> (<a href="http://www.wikidata.org/entity/Q55629455">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/TDBzcholine</td>
    <td>https://en.wikipedia.org/wiki/TDBzcholine</td>
    <td><a href="https://scholia.toolforge.org/Q55634546">TDBzcholine</a> (<a href="http://www.wikidata.org/entity/Q55634546">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Titanium_silicon_carbide</td>
    <td>https://en.wikipedia.org/wiki/Titanium_silicon_carbide</td>
    <td><a href="https://scholia.toolforge.org/Q55635941">Titanium silicon carbide</a> (<a href="http://www.wikidata.org/entity/Q55635941">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Niobium_diboride</td>
    <td>https://en.wikipedia.org/wiki/Niobium_diboride</td>
    <td><a href="https://scholia.toolforge.org/Q55641268">Niobium diboride</a> (<a href="http://www.wikidata.org/entity/Q55641268">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Nickel_bis(dimethylglyoximate)</td>
    <td>https://en.wikipedia.org/wiki/Nickel_bis(dimethylglyoximate)</td>
    <td><a href="https://scholia.toolforge.org/Q55648446">Nickel bis(dimethylglyoximate)</a> (<a href="http://www.wikidata.org/entity/Q55648446">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Caesium_heptafluoroxenate</td>
    <td>https://en.wikipedia.org/wiki/Caesium_heptafluoroxenate</td>
    <td><a href="https://scholia.toolforge.org/Q55663154">Caesium heptafluoroxenate</a> (<a href="http://www.wikidata.org/entity/Q55663154">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Glyceryl_hydroxystearate</td>
    <td>https://en.wikipedia.org/wiki/Glyceryl_hydroxystearate</td>
    <td><a href="https://scholia.toolforge.org/Q5572569">glyceryl hydroxystearate</a> (<a href="http://www.wikidata.org/entity/Q5572569">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Glycine_propionyl-L-carnitine</td>
    <td>https://en.wikipedia.org/wiki/Glycine_propionyl-L-carnitine</td>
    <td><a href="https://scholia.toolforge.org/Q5572581">Glycine propionyl-l-carnitine</a> (<a href="http://www.wikidata.org/entity/Q5572581">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Gold_heptafluoride</td>
    <td>https://en.wikipedia.org/wiki/Gold_heptafluoride</td>
    <td><a href="https://scholia.toolforge.org/Q5578934">gold heptafluoride</a> (<a href="http://www.wikidata.org/entity/Q5578934">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Granatin_A</td>
    <td>https://en.wikipedia.org/wiki/Granatin_A</td>
    <td><a href="https://scholia.toolforge.org/Q5594157">Granatin A</a> (<a href="http://www.wikidata.org/entity/Q5594157">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Granatin_B</td>
    <td>https://en.wikipedia.org/wiki/Granatin_B</td>
    <td><a href="https://scholia.toolforge.org/Q5594160">Granatin B</a> (<a href="http://www.wikidata.org/entity/Q5594160">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Octamethylene-bis(5-dimethylcarbamoxyisoquinolinium_bromide)</td>
    <td>https://en.wikipedia.org/wiki/Octamethylene-bis(5-dimethylcarbamoxyisoquinolinium_bromide)</td>
    <td><a href="https://scholia.toolforge.org/Q56033692">octamethylene-bis(5-dimethylcarbamoxyisoquinolinium bromide)</a> (<a href="http://www.wikidata.org/entity/Q56033692">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Fosetyl-Al</td>
    <td>https://en.wikipedia.org/wiki/Fosetyl-Al</td>
    <td><a href="https://scholia.toolforge.org/Q56063007">Fosetyl-Al</a> (<a href="http://www.wikidata.org/entity/Q56063007">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Cycloheptyne</td>
    <td>https://en.wikipedia.org/wiki/Cycloheptyne</td>
    <td><a href="https://scholia.toolforge.org/Q56103329">cycloheptyne</a> (<a href="http://www.wikidata.org/entity/Q56103329">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Thorium_monoxide</td>
    <td>https://en.wikipedia.org/wiki/Thorium_monoxide</td>
    <td><a href="https://scholia.toolforge.org/Q56119851">thorium monoxide</a> (<a href="http://www.wikidata.org/entity/Q56119851">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Methylenebis(dibutyldithiocarbamate)</td>
    <td>https://en.wikipedia.org/wiki/Methylenebis(dibutyldithiocarbamate)</td>
    <td><a href="https://scholia.toolforge.org/Q56251884">Methylenebis(dibutyldithiocarbamate)</a> (<a href="http://www.wikidata.org/entity/Q56251884">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Sodium_pyrosilicate</td>
    <td>https://en.wikipedia.org/wiki/Sodium_pyrosilicate</td>
    <td><a href="https://scholia.toolforge.org/Q56274124">Sodium pyrosilicate</a> (<a href="http://www.wikidata.org/entity/Q56274124">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Dicarbollide</td>
    <td>https://en.wikipedia.org/wiki/Dicarbollide</td>
    <td><a href="https://scholia.toolforge.org/Q56291462">Dicarbollide</a> (<a href="http://www.wikidata.org/entity/Q56291462">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Basic_lead_phosphite</td>
    <td>https://en.wikipedia.org/wiki/Basic_lead_phosphite</td>
    <td><a href="https://scholia.toolforge.org/Q56291559">basic lead phosphite</a> (<a href="http://www.wikidata.org/entity/Q56291559">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Phosphinane</td>
    <td>https://en.wikipedia.org/wiki/Phosphinane</td>
    <td><a href="https://scholia.toolforge.org/Q56291598">Phosphinane</a> (<a href="http://www.wikidata.org/entity/Q56291598">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Vinylferrocene</td>
    <td>https://en.wikipedia.org/wiki/Vinylferrocene</td>
    <td><a href="https://scholia.toolforge.org/Q56291686">Vinylferrocene</a> (<a href="http://www.wikidata.org/entity/Q56291686">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Sodium_cobalt_oxide</td>
    <td>https://en.wikipedia.org/wiki/Sodium_cobalt_oxide</td>
    <td><a href="https://scholia.toolforge.org/Q56291776">Sodium cobalt oxide</a> (<a href="http://www.wikidata.org/entity/Q56291776">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Bis(triphenylphosphine)rhodium_carbonyl_chloride</td>
    <td>https://en.wikipedia.org/wiki/Bis(triphenylphosphine)rhodium_carbonyl_chloride</td>
    <td><a href="https://scholia.toolforge.org/Q56291871">Bis(triphenylphosphine)rhodium carbonyl chloride</a> (<a href="http://www.wikidata.org/entity/Q56291871">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Hexaphenylcarbodiphosphorane</td>
    <td>https://en.wikipedia.org/wiki/Hexaphenylcarbodiphosphorane</td>
    <td><a href="https://scholia.toolforge.org/Q56291924">Hexaphenylcarbodiphosphorane</a> (<a href="http://www.wikidata.org/entity/Q56291924">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Technetium(III)_chloride</td>
    <td>https://en.wikipedia.org/wiki/Technetium(III)_chloride</td>
    <td><a href="https://scholia.toolforge.org/Q56319205">technetium(III) chloride</a> (<a href="http://www.wikidata.org/entity/Q56319205">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Vanadium(III)_acetylacetonate</td>
    <td>https://en.wikipedia.org/wiki/Vanadium(III)_acetylacetonate</td>
    <td><a href="https://scholia.toolforge.org/Q56605537">vanadium(III) acetylacetonate</a> (<a href="http://www.wikidata.org/entity/Q56605537">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Silicalite</td>
    <td>https://en.wikipedia.org/wiki/Silicalite</td>
    <td><a href="https://scholia.toolforge.org/Q56811200">silicalite</a> (<a href="http://www.wikidata.org/entity/Q56811200">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Dysprosium_titanate</td>
    <td>https://en.wikipedia.org/wiki/Dysprosium_titanate</td>
    <td><a href="https://scholia.toolforge.org/Q577230">dysprosium(III) titanate</a> (<a href="http://www.wikidata.org/entity/Q577230">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Ribulose</td>
    <td>https://en.wikipedia.org/wiki/Ribulose</td>
    <td><a href="https://scholia.toolforge.org/Q57830363">ribulose</a> (<a href="http://www.wikidata.org/entity/Q57830363">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Ruthenium(III)_acetate</td>
    <td>https://en.wikipedia.org/wiki/Ruthenium(III)_acetate</td>
    <td><a href="https://scholia.toolforge.org/Q59197074">ruthenium(III) acetate</a> (<a href="http://www.wikidata.org/entity/Q59197074">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/(Pentamethylcyclopentadienyl)aluminium(I)</td>
    <td>https://en.wikipedia.org/wiki/(Pentamethylcyclopentadienyl)aluminium(I)</td>
    <td><a href="https://scholia.toolforge.org/Q59284842">(pentamethylcyclopentadienyl)aluminium(I)</a> (<a href="http://www.wikidata.org/entity/Q59284842">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Hydroxyethyl_methyl_cellulose</td>
    <td>https://en.wikipedia.org/wiki/Hydroxyethyl_methyl_cellulose</td>
    <td><a href="https://scholia.toolforge.org/Q5955578">Hydroxyethyl methyl cellulose</a> (<a href="http://www.wikidata.org/entity/Q5955578">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Ruthenium(IV)_fluoride</td>
    <td>https://en.wikipedia.org/wiki/Ruthenium(IV)_fluoride</td>
    <td><a href="https://scholia.toolforge.org/Q59917602">ruthenium tetrafluoride</a> (<a href="http://www.wikidata.org/entity/Q59917602">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Lanthanum_decahydride</td>
    <td>https://en.wikipedia.org/wiki/Lanthanum_decahydride</td>
    <td><a href="https://scholia.toolforge.org/Q60429389">lanthanum decahydride</a> (<a href="http://www.wikidata.org/entity/Q60429389">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Choline_m-bromophenyl_ether</td>
    <td>https://en.wikipedia.org/wiki/Choline_m-bromophenyl_ether</td>
    <td><a href="https://scholia.toolforge.org/Q60483228">choline m-bromophenyl ether</a> (<a href="http://www.wikidata.org/entity/Q60483228">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Iridium_disulfide</td>
    <td>https://en.wikipedia.org/wiki/Iridium_disulfide</td>
    <td><a href="https://scholia.toolforge.org/Q60723865">iridium disulfide</a> (<a href="http://www.wikidata.org/entity/Q60723865">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Heterometallic_copper-aluminum_superatom</td>
    <td>https://en.wikipedia.org/wiki/Heterometallic_copper-aluminum_superatom</td>
    <td><a href="https://scholia.toolforge.org/Q60760813">Heterometallic copper-aluminum superatom</a> (<a href="http://www.wikidata.org/entity/Q60760813">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Scandium_dodecaboride</td>
    <td>https://en.wikipedia.org/wiki/Scandium_dodecaboride</td>
    <td><a href="https://scholia.toolforge.org/Q6129106">scandium dodecaboride</a> (<a href="http://www.wikidata.org/entity/Q6129106">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Curdlan</td>
    <td>https://en.wikipedia.org/wiki/Curdlan</td>
    <td><a href="https://scholia.toolforge.org/Q616242">curdlan</a> (<a href="http://www.wikidata.org/entity/Q616242">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Sodium_technetate(V)</td>
    <td>https://en.wikipedia.org/wiki/Sodium_technetate(V)</td>
    <td><a href="https://scholia.toolforge.org/Q61750770">Sodium technetate(V)</a> (<a href="http://www.wikidata.org/entity/Q61750770">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/(Cyclopentadienyl)zirconium_trichloride</td>
    <td>https://en.wikipedia.org/wiki/(Cyclopentadienyl)zirconium_trichloride</td>
    <td><a href="https://scholia.toolforge.org/Q61818999">(cyclopentadienyl)zirconium trichloride</a> (<a href="http://www.wikidata.org/entity/Q61818999">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Ferrioxalate</td>
    <td>https://en.wikipedia.org/wiki/Ferrioxalate</td>
    <td><a href="https://scholia.toolforge.org/Q62578925">ferrioxalate</a> (<a href="http://www.wikidata.org/entity/Q62578925">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Fluorine_fluorosulfate</td>
    <td>https://en.wikipedia.org/wiki/Fluorine_fluorosulfate</td>
    <td><a href="https://scholia.toolforge.org/Q63256468">Fluorine fluorosulfate</a> (<a href="http://www.wikidata.org/entity/Q63256468">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Caesium_pertechnetate</td>
    <td>https://en.wikipedia.org/wiki/Caesium_pertechnetate</td>
    <td><a href="https://scholia.toolforge.org/Q63441384">Caesium pertechnetate</a> (<a href="http://www.wikidata.org/entity/Q63441384">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Rubidium_pertechnetate</td>
    <td>https://en.wikipedia.org/wiki/Rubidium_pertechnetate</td>
    <td><a href="https://scholia.toolforge.org/Q63441389">rubidium pertechnetate</a> (<a href="http://www.wikidata.org/entity/Q63441389">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Iodine(I)_fluorosulfonate</td>
    <td>https://en.wikipedia.org/wiki/Iodine(I)_fluorosulfonate</td>
    <td><a href="https://scholia.toolforge.org/Q63447213">Iodine fluorosulfate</a> (<a href="http://www.wikidata.org/entity/Q63447213">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Triiodine_fluorosulfate</td>
    <td>https://en.wikipedia.org/wiki/Triiodine_fluorosulfate</td>
    <td><a href="https://scholia.toolforge.org/Q63447498">Triiodine fluorosulfate</a> (<a href="http://www.wikidata.org/entity/Q63447498">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Kinotannic_acid</td>
    <td>https://en.wikipedia.org/wiki/Kinotannic_acid</td>
    <td><a href="https://scholia.toolforge.org/Q6414206">Kinotannic acid</a> (<a href="http://www.wikidata.org/entity/Q6414206">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Chlorobactane</td>
    <td>https://en.wikipedia.org/wiki/Chlorobactane</td>
    <td><a href="https://scholia.toolforge.org/Q64245461">chlorobactane</a> (<a href="http://www.wikidata.org/entity/Q64245461">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Lithium_hexafluorotungstate</td>
    <td>https://en.wikipedia.org/wiki/Lithium_hexafluorotungstate</td>
    <td><a href="https://scholia.toolforge.org/Q64767426">lithium hexafluorotungstate(V)</a> (<a href="http://www.wikidata.org/entity/Q64767426">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Lanthanum_gallium_silicate</td>
    <td>https://en.wikipedia.org/wiki/Lanthanum_gallium_silicate</td>
    <td><a href="https://scholia.toolforge.org/Q6487605">Lanthanum gallium silicate</a> (<a href="http://www.wikidata.org/entity/Q6487605">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Lauryl_methyl_gluceth-10_hydroxypropyl_dimonium_chloride</td>
    <td>https://en.wikipedia.org/wiki/Lauryl_methyl_gluceth-10_hydroxypropyl_dimonium_chloride</td>
    <td><a href="https://scholia.toolforge.org/Q6501950">Lauryl methyl gluceth-10 hydroxypropyl dimonium chloride</a> (<a href="http://www.wikidata.org/entity/Q6501950">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Thulium(II)_fluoride</td>
    <td>https://en.wikipedia.org/wiki/Thulium(II)_fluoride</td>
    <td><a href="https://scholia.toolforge.org/Q65051115">thulium difluoride</a> (<a href="http://www.wikidata.org/entity/Q65051115">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Bilirubin_glucuronide</td>
    <td>https://en.wikipedia.org/wiki/Bilirubin_glucuronide</td>
    <td><a href="https://scholia.toolforge.org/Q65067489">Bilirubin glucuronide</a> (<a href="http://www.wikidata.org/entity/Q65067489">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Hexaammineplatinum(IV)_chloride</td>
    <td>https://en.wikipedia.org/wiki/Hexaammineplatinum(IV)_chloride</td>
    <td><a href="https://scholia.toolforge.org/Q65071755">Hexaammineplatinum(IV) chloride</a> (<a href="http://www.wikidata.org/entity/Q65071755">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Leumorphin</td>
    <td>https://en.wikipedia.org/wiki/Leumorphin</td>
    <td><a href="https://scholia.toolforge.org/Q6534550">Leumorphin</a> (<a href="http://www.wikidata.org/entity/Q6534550">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Boron_monohydride</td>
    <td>https://en.wikipedia.org/wiki/Boron_monohydride</td>
    <td><a href="https://scholia.toolforge.org/Q66087945">boron monohydride</a> (<a href="http://www.wikidata.org/entity/Q66087945">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Cobratoxin</td>
    <td>https://en.wikipedia.org/wiki/Cobratoxin</td>
    <td><a href="https://scholia.toolforge.org/Q661977">cobratoxin</a> (<a href="http://www.wikidata.org/entity/Q661977">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Diiodine_tetroxide</td>
    <td>https://en.wikipedia.org/wiki/Diiodine_tetroxide</td>
    <td><a href="https://scholia.toolforge.org/Q66711943">Diiodine tetraoxide</a> (<a href="http://www.wikidata.org/entity/Q66711943">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Diiodine_hexaoxide</td>
    <td>https://en.wikipedia.org/wiki/Diiodine_hexaoxide</td>
    <td><a href="https://scholia.toolforge.org/Q66725210">diiodine hexaoxide</a> (<a href="http://www.wikidata.org/entity/Q66725210">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Magnesium_aluminide</td>
    <td>https://en.wikipedia.org/wiki/Magnesium_aluminide</td>
    <td><a href="https://scholia.toolforge.org/Q6731377">Magnesium aluminide</a> (<a href="http://www.wikidata.org/entity/Q6731377">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Magnesium_nickel_hydride</td>
    <td>https://en.wikipedia.org/wiki/Magnesium_nickel_hydride</td>
    <td><a href="https://scholia.toolforge.org/Q6731397">Magnesium nickel hydride</a> (<a href="http://www.wikidata.org/entity/Q6731397">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Magnesium_polonide</td>
    <td>https://en.wikipedia.org/wiki/Magnesium_polonide</td>
    <td><a href="https://scholia.toolforge.org/Q6731402">magnesium polonide</a> (<a href="http://www.wikidata.org/entity/Q6731402">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Maresin</td>
    <td>https://en.wikipedia.org/wiki/Maresin</td>
    <td><a href="https://scholia.toolforge.org/Q6758994">maresin</a> (<a href="http://www.wikidata.org/entity/Q6758994">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Mercury(IV)_fluoride</td>
    <td>https://en.wikipedia.org/wiki/Mercury(IV)_fluoride</td>
    <td><a href="https://scholia.toolforge.org/Q6818562">mercury(IV) fluoride</a> (<a href="http://www.wikidata.org/entity/Q6818562">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Merrilactone_A</td>
    <td>https://en.wikipedia.org/wiki/Merrilactone_A</td>
    <td><a href="https://scholia.toolforge.org/Q6820147">Merrilactone A</a> (<a href="http://www.wikidata.org/entity/Q6820147">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Methanetetracarboxylate</td>
    <td>https://en.wikipedia.org/wiki/Methanetetracarboxylate</td>
    <td><a href="https://scholia.toolforge.org/Q6823572">methanetetracarboxylate</a> (<a href="http://www.wikidata.org/entity/Q6823572">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Methylvanillylecgonine</td>
    <td>https://en.wikipedia.org/wiki/Methylvanillylecgonine</td>
    <td><a href="https://scholia.toolforge.org/Q6824067">Methylvanillylecgonine</a> (<a href="http://www.wikidata.org/entity/Q6824067">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Sodium_metatungstate</td>
    <td>https://en.wikipedia.org/wiki/Sodium_metatungstate</td>
    <td><a href="https://scholia.toolforge.org/Q68828721">sodium metatungstate</a> (<a href="http://www.wikidata.org/entity/Q68828721">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Mutacin_1140</td>
    <td>https://en.wikipedia.org/wiki/Mutacin_1140</td>
    <td><a href="https://scholia.toolforge.org/Q6943638">mutacin 1140</a> (<a href="http://www.wikidata.org/entity/Q6943638">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/NBD-TMA</td>
    <td>https://en.wikipedia.org/wiki/NBD-TMA</td>
    <td><a href="https://scholia.toolforge.org/Q6952803">NBD-TMA</a> (<a href="http://www.wikidata.org/entity/Q6952803">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/NR58-3.14.3</td>
    <td>https://en.wikipedia.org/wiki/NR58-3.14.3</td>
    <td><a href="https://scholia.toolforge.org/Q6955100">NR58-3.14.3</a> (<a href="http://www.wikidata.org/entity/Q6955100">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Urodilatin</td>
    <td>https://en.wikipedia.org/wiki/Urodilatin</td>
    <td><a href="https://scholia.toolforge.org/Q6961789">Ularitide</a> (<a href="http://www.wikidata.org/entity/Q6961789">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Nd:YAB</td>
    <td>https://en.wikipedia.org/wiki/Nd:YAB</td>
    <td><a href="https://scholia.toolforge.org/Q6983654">Nd:YAB</a> (<a href="http://www.wikidata.org/entity/Q6983654">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Nitrogen_pentafluoride</td>
    <td>https://en.wikipedia.org/wiki/Nitrogen_pentafluoride</td>
    <td><a href="https://scholia.toolforge.org/Q7041476">nitrogen pentafluoride</a> (<a href="http://www.wikidata.org/entity/Q7041476">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Pentaamminenitritocobalt(III)_chloride</td>
    <td>https://en.wikipedia.org/wiki/Pentaamminenitritocobalt(III)_chloride</td>
    <td><a href="https://scholia.toolforge.org/Q7041490">nitropentaamminecobalt(III) chloride</a> (<a href="http://www.wikidata.org/entity/Q7041490">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Nitronium_perchlorate</td>
    <td>https://en.wikipedia.org/wiki/Nitronium_perchlorate</td>
    <td><a href="https://scholia.toolforge.org/Q7041493">nitronium perchlorate</a> (<a href="http://www.wikidata.org/entity/Q7041493">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/OUP-16</td>
    <td>https://en.wikipedia.org/wiki/OUP-16</td>
    <td><a href="https://scholia.toolforge.org/Q7073136">OUP-16</a> (<a href="http://www.wikidata.org/entity/Q7073136">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Octadecaborane</td>
    <td>https://en.wikipedia.org/wiki/Octadecaborane</td>
    <td><a href="https://scholia.toolforge.org/Q7076687">Octadecaborane</a> (<a href="http://www.wikidata.org/entity/Q7076687">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Prymnesin-B1</td>
    <td>https://en.wikipedia.org/wiki/Prymnesin-B1</td>
    <td><a href="https://scholia.toolforge.org/Q70881796">prymnesin-B1</a> (<a href="http://www.wikidata.org/entity/Q70881796">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Palladium_tetrafluoride</td>
    <td>https://en.wikipedia.org/wiki/Palladium_tetrafluoride</td>
    <td><a href="https://scholia.toolforge.org/Q7127719">palladium tetrafluoride</a> (<a href="http://www.wikidata.org/entity/Q7127719">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Pentaamine(dinitrogen)ruthenium(II)_chloride</td>
    <td>https://en.wikipedia.org/wiki/Pentaamine(dinitrogen)ruthenium(II)_chloride</td>
    <td><a href="https://scholia.toolforge.org/Q7164918">pentaamine(dinitrogen)ruthenium(II) chloride</a> (<a href="http://www.wikidata.org/entity/Q7164918">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Phosphatrioxa-adamantane</td>
    <td>https://en.wikipedia.org/wiki/Phosphatrioxa-adamantane</td>
    <td><a href="https://scholia.toolforge.org/Q7187470">Phosphatrioxa-adamantane</a> (<a href="http://www.wikidata.org/entity/Q7187470">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Pinotin_A</td>
    <td>https://en.wikipedia.org/wiki/Pinotin_A</td>
    <td><a href="https://scholia.toolforge.org/Q7196417">pinotin A</a> (<a href="http://www.wikidata.org/entity/Q7196417">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Platinum(II)_acetate</td>
    <td>https://en.wikipedia.org/wiki/Platinum(II)_acetate</td>
    <td><a href="https://scholia.toolforge.org/Q7202319">platinum(II) acetate</a> (<a href="http://www.wikidata.org/entity/Q7202319">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Pleuran</td>
    <td>https://en.wikipedia.org/wiki/Pleuran</td>
    <td><a href="https://scholia.toolforge.org/Q7204737">pleuran</a> (<a href="http://www.wikidata.org/entity/Q7204737">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Polonium_monoxide</td>
    <td>https://en.wikipedia.org/wiki/Polonium_monoxide</td>
    <td><a href="https://scholia.toolforge.org/Q7225950">polonium monoxide</a> (<a href="http://www.wikidata.org/entity/Q7225950">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Polonium_trioxide</td>
    <td>https://en.wikipedia.org/wiki/Polonium_trioxide</td>
    <td><a href="https://scholia.toolforge.org/Q7225951">polonium trioxide</a> (<a href="http://www.wikidata.org/entity/Q7225951">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Poloxamer_407</td>
    <td>https://en.wikipedia.org/wiki/Poloxamer_407</td>
    <td><a href="https://scholia.toolforge.org/Q7225971">Poloxamer 407</a> (<a href="http://www.wikidata.org/entity/Q7225971">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Polyaminopropyl_biguanide</td>
    <td>https://en.wikipedia.org/wiki/Polyaminopropyl_biguanide</td>
    <td><a href="https://scholia.toolforge.org/Q7226132">polyaminopropyl biguanide</a> (<a href="http://www.wikidata.org/entity/Q7226132">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Polybutylene_adipate_terephthalate</td>
    <td>https://en.wikipedia.org/wiki/Polybutylene_adipate_terephthalate</td>
    <td><a href="https://scholia.toolforge.org/Q7226178">Polybutyrate</a> (<a href="http://www.wikidata.org/entity/Q7226178">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Polydioctylfluorene</td>
    <td>https://en.wikipedia.org/wiki/Polydioctylfluorene</td>
    <td><a href="https://scholia.toolforge.org/Q7226282">Polydioctylfluorene</a> (<a href="http://www.wikidata.org/entity/Q7226282">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Polyhydroxyethylmethacrylate</td>
    <td>https://en.wikipedia.org/wiki/Polyhydroxyethylmethacrylate</td>
    <td><a href="https://scholia.toolforge.org/Q7226502">polyhydroxyethylmethacrylate</a> (<a href="http://www.wikidata.org/entity/Q7226502">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Polysilicone-15</td>
    <td>https://en.wikipedia.org/wiki/Polysilicone-15</td>
    <td><a href="https://scholia.toolforge.org/Q7226938">Polysilicone-15</a> (<a href="http://www.wikidata.org/entity/Q7226938">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Potassium_dideuterium_phosphate</td>
    <td>https://en.wikipedia.org/wiki/Potassium_dideuterium_phosphate</td>
    <td><a href="https://scholia.toolforge.org/Q7234693">potassium dideuterium phosphate</a> (<a href="http://www.wikidata.org/entity/Q7234693">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Potassium_erythorbate</td>
    <td>https://en.wikipedia.org/wiki/Potassium_erythorbate</td>
    <td><a href="https://scholia.toolforge.org/Q7234694">potassium erythorbate</a> (<a href="http://www.wikidata.org/entity/Q7234694">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Potassium_dimanganate(III)</td>
    <td>https://en.wikipedia.org/wiki/Potassium_dimanganate(III)</td>
    <td><a href="https://scholia.toolforge.org/Q7234696">potassium dimanganate(III)</a> (<a href="http://www.wikidata.org/entity/Q7234696">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Cyclooctadiene_iridium_methoxide_dimer</td>
    <td>https://en.wikipedia.org/wiki/Cyclooctadiene_iridium_methoxide_dimer</td>
    <td><a href="https://scholia.toolforge.org/Q72444802">bis(1,5-cyclooctadiene)dimethoxydiiridium</a> (<a href="http://www.wikidata.org/entity/Q72444802">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Bismuth(III)_acetate</td>
    <td>https://en.wikipedia.org/wiki/Bismuth(III)_acetate</td>
    <td><a href="https://scholia.toolforge.org/Q72446531">Bismuth acetate</a> (<a href="http://www.wikidata.org/entity/Q72446531">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Decamethylzirconocene_dichloride</td>
    <td>https://en.wikipedia.org/wiki/Decamethylzirconocene_dichloride</td>
    <td><a href="https://scholia.toolforge.org/Q72446706">bis(pentamethylcyclopentadienyl)zirconium dichloride</a> (<a href="http://www.wikidata.org/entity/Q72446706">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/(Cyclooctatetraene)iron_tricarbonyl</td>
    <td>https://en.wikipedia.org/wiki/(Cyclooctatetraene)iron_tricarbonyl</td>
    <td><a href="https://scholia.toolforge.org/Q72460225">(Cyclooctatetraene)iron tricarbonyl</a> (<a href="http://www.wikidata.org/entity/Q72460225">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Dextran_sulphate_sodium</td>
    <td>https://en.wikipedia.org/wiki/Dextran_sulphate_sodium</td>
    <td><a href="https://scholia.toolforge.org/Q72462441">dextran sulfate sodium</a> (<a href="http://www.wikidata.org/entity/Q72462441">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Lead(II)_phthalocyanine</td>
    <td>https://en.wikipedia.org/wiki/Lead(II)_phthalocyanine</td>
    <td><a href="https://scholia.toolforge.org/Q72487285">Lead(II) phthalocyanine</a> (<a href="http://www.wikidata.org/entity/Q72487285">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/(Pentamethylcyclopentadienyl)titanium_trichloride</td>
    <td>https://en.wikipedia.org/wiki/(Pentamethylcyclopentadienyl)titanium_trichloride</td>
    <td><a href="https://scholia.toolforge.org/Q72499920">pentamethylcyclopentadienyltitanium trichloride</a> (<a href="http://www.wikidata.org/entity/Q72499920">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Poly(propylene_glycol)_diglycidyl_ether</td>
    <td>https://en.wikipedia.org/wiki/Poly(propylene_glycol)_diglycidyl_ether</td>
    <td><a href="https://scholia.toolforge.org/Q72501598">polypropylenglycol diglycidyl ether</a> (<a href="http://www.wikidata.org/entity/Q72501598">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Rhodium(II)_trifluoroacetate</td>
    <td>https://en.wikipedia.org/wiki/Rhodium(II)_trifluoroacetate</td>
    <td><a href="https://scholia.toolforge.org/Q72506661">Rhodium(II) trifluoroacetate dimer</a> (<a href="http://www.wikidata.org/entity/Q72506661">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Tricarbonylchloroglycinatoruthenium(II)</td>
    <td>https://en.wikipedia.org/wiki/Tricarbonylchloroglycinatoruthenium(II)</td>
    <td><a href="https://scholia.toolforge.org/Q72510167">(OC-6-44)-Tricarbonylchloro(glycinato)ruthenium</a> (<a href="http://www.wikidata.org/entity/Q72510167">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Samarium(III)_acetylacetonate</td>
    <td>https://en.wikipedia.org/wiki/Samarium(III)_acetylacetonate</td>
    <td><a href="https://scholia.toolforge.org/Q72514926">tris(acetylacetonato)samarium</a> (<a href="http://www.wikidata.org/entity/Q72514926">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Psymberin</td>
    <td>https://en.wikipedia.org/wiki/Psymberin</td>
    <td><a href="https://scholia.toolforge.org/Q7256580">psymberin</a> (<a href="http://www.wikidata.org/entity/Q7256580">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Punicacortein_D</td>
    <td>https://en.wikipedia.org/wiki/Punicacortein_D</td>
    <td><a href="https://scholia.toolforge.org/Q7260200">punicacortein D</a> (<a href="http://www.wikidata.org/entity/Q7260200">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Quercitannic_acid</td>
    <td>https://en.wikipedia.org/wiki/Quercitannic_acid</td>
    <td><a href="https://scholia.toolforge.org/Q7271322">quercitannic acid</a> (<a href="http://www.wikidata.org/entity/Q7271322">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Raspberry_ellagitannin</td>
    <td>https://en.wikipedia.org/wiki/Raspberry_ellagitannin</td>
    <td><a href="https://scholia.toolforge.org/Q7295197">Raspberry ellagitannin</a> (<a href="http://www.wikidata.org/entity/Q7295197">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Octasulfur_monoxide</td>
    <td>https://en.wikipedia.org/wiki/Octasulfur_monoxide</td>
    <td><a href="https://scholia.toolforge.org/Q73246974">octasulfur monoxide</a> (<a href="http://www.wikidata.org/entity/Q73246974">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Rubidium_silver_iodide</td>
    <td>https://en.wikipedia.org/wiki/Rubidium_silver_iodide</td>
    <td><a href="https://scholia.toolforge.org/Q7376098">rubidium silver iodide</a> (<a href="http://www.wikidata.org/entity/Q7376098">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Scandium_monosulfide</td>
    <td>https://en.wikipedia.org/wiki/Scandium_monosulfide</td>
    <td><a href="https://scholia.toolforge.org/Q7429991">scandium monosulfide</a> (<a href="http://www.wikidata.org/entity/Q7429991">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Sodium_coceth_sulfate</td>
    <td>https://en.wikipedia.org/wiki/Sodium_coceth_sulfate</td>
    <td><a href="https://scholia.toolforge.org/Q7553308">sodium coceth sulfate</a> (<a href="http://www.wikidata.org/entity/Q7553308">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Sodium_decavanadate</td>
    <td>https://en.wikipedia.org/wiki/Sodium_decavanadate</td>
    <td><a href="https://scholia.toolforge.org/Q7553312">sodium decavanadate</a> (<a href="http://www.wikidata.org/entity/Q7553312">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Sodium_ferrioxalate</td>
    <td>https://en.wikipedia.org/wiki/Sodium_ferrioxalate</td>
    <td><a href="https://scholia.toolforge.org/Q7553321">Sodium trioxalatoferrate(III)</a> (<a href="http://www.wikidata.org/entity/Q7553321">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Sodium_metatungstate</td>
    <td>https://en.wikipedia.org/wiki/Sodium_polytungstate</td>
    <td><a href="https://scholia.toolforge.org/Q7553361">Sodium polytungstate</a> (<a href="http://www.wikidata.org/entity/Q7553361">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Solasonine</td>
    <td>https://en.wikipedia.org/wiki/Solasodamine</td>
    <td><a href="https://scholia.toolforge.org/Q7557103">Solasodamine</a> (<a href="http://www.wikidata.org/entity/Q7557103">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Stenophyllanin_A</td>
    <td>https://en.wikipedia.org/wiki/Stenophyllanin_A</td>
    <td><a href="https://scholia.toolforge.org/Q7607715">Stenophyllanin A</a> (<a href="http://www.wikidata.org/entity/Q7607715">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Distrontium_ruthenate</td>
    <td>https://en.wikipedia.org/wiki/Distrontium_ruthenate</td>
    <td><a href="https://scholia.toolforge.org/Q7624778">strontium ruthenate</a> (<a href="http://www.wikidata.org/entity/Q7624778">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Tellurium_monoiodide</td>
    <td>https://en.wikipedia.org/wiki/Tellurium_monoiodide</td>
    <td><a href="https://scholia.toolforge.org/Q7697690">tellurium(I) iodide</a> (<a href="http://www.wikidata.org/entity/Q7697690">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Nitrostarch</td>
    <td>https://en.wikipedia.org/wiki/Nitrostarch</td>
    <td><a href="https://scholia.toolforge.org/Q774946">nitrostarch</a> (<a href="http://www.wikidata.org/entity/Q774946">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Sodium_polonide</td>
    <td>https://en.wikipedia.org/wiki/Sodium_polonide</td>
    <td><a href="https://scholia.toolforge.org/Q7788974">sodium polonide</a> (<a href="http://www.wikidata.org/entity/Q7788974">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Lithium_polonide</td>
    <td>https://en.wikipedia.org/wiki/Lithium_polonide</td>
    <td><a href="https://scholia.toolforge.org/Q7789180">lithium polonide</a> (<a href="http://www.wikidata.org/entity/Q7789180">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Trimethylenemethane</td>
    <td>https://en.wikipedia.org/wiki/Trimethylenemethane</td>
    <td><a href="https://scholia.toolforge.org/Q7842213">trimethylenemethane</a> (<a href="http://www.wikidata.org/entity/Q7842213">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Uranium(IV)_hydride</td>
    <td>https://en.wikipedia.org/wiki/Uranium(IV)_hydride</td>
    <td><a href="https://scholia.toolforge.org/Q7899659">uranium(IV) hydride</a> (<a href="http://www.wikidata.org/entity/Q7899659">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Uranium_hexachloride</td>
    <td>https://en.wikipedia.org/wiki/Uranium_hexachloride</td>
    <td><a href="https://scholia.toolforge.org/Q7899678">uranium hexachloride</a> (<a href="http://www.wikidata.org/entity/Q7899678">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Uranium_monosulfide</td>
    <td>https://en.wikipedia.org/wiki/Uranium_monosulfide</td>
    <td><a href="https://scholia.toolforge.org/Q7899700">uranium monosulfide</a> (<a href="http://www.wikidata.org/entity/Q7899700">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Uranium_monophosphide</td>
    <td>https://en.wikipedia.org/wiki/Uranium_monophosphide</td>
    <td><a href="https://scholia.toolforge.org/Q7899701">uranium monophosphide</a> (<a href="http://www.wikidata.org/entity/Q7899701">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Uranium_pentachloride</td>
    <td>https://en.wikipedia.org/wiki/Uranium_pentachloride</td>
    <td><a href="https://scholia.toolforge.org/Q7899704">uranium pentachloride</a> (<a href="http://www.wikidata.org/entity/Q7899704">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Vanillotoxin</td>
    <td>https://en.wikipedia.org/wiki/Vanillotoxin</td>
    <td><a href="https://scholia.toolforge.org/Q7914938">Vanillotoxin</a> (<a href="http://www.wikidata.org/entity/Q7914938">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Welan_gum</td>
    <td>https://en.wikipedia.org/wiki/Welan_gum</td>
    <td><a href="https://scholia.toolforge.org/Q7980494">welan gum</a> (<a href="http://www.wikidata.org/entity/Q7980494">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Xenon_dichloride</td>
    <td>https://en.wikipedia.org/wiki/Xenon_dichloride</td>
    <td><a href="https://scholia.toolforge.org/Q8043632">xenon dichloride</a> (<a href="http://www.wikidata.org/entity/Q8043632">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Xenon_hexafluororhodate</td>
    <td>https://en.wikipedia.org/wiki/Xenon_hexafluororhodate</td>
    <td><a href="https://scholia.toolforge.org/Q8043633">xenon hexafluororhodate</a> (<a href="http://www.wikidata.org/entity/Q8043633">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Xenonium</td>
    <td>https://en.wikipedia.org/wiki/Xenonium</td>
    <td><a href="https://scholia.toolforge.org/Q8043637">xenonium ion</a> (<a href="http://www.wikidata.org/entity/Q8043637">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Xylitol_pentanitrate</td>
    <td>https://en.wikipedia.org/wiki/Xylitol_pentanitrate</td>
    <td><a href="https://scholia.toolforge.org/Q8045413">Xylitol pentanitrate</a> (<a href="http://www.wikidata.org/entity/Q8045413">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Zinc_L-aspartate</td>
    <td>https://en.wikipedia.org/wiki/Zinc_L-aspartate</td>
    <td><a href="https://scholia.toolforge.org/Q8072280">zinc L-aspartate</a> (<a href="http://www.wikidata.org/entity/Q8072280">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Zinc_borate</td>
    <td>https://en.wikipedia.org/wiki/Zinc_borate</td>
    <td><a href="https://scholia.toolforge.org/Q8072284">zinc borate</a> (<a href="http://www.wikidata.org/entity/Q8072284">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Zinc_chloride_hydroxide_monohydrate</td>
    <td>https://en.wikipedia.org/wiki/Zinc_chloride_hydroxide_monohydrate</td>
    <td><a href="https://scholia.toolforge.org/Q8072293">zinc chloride hydroxide monohydrate</a> (<a href="http://www.wikidata.org/entity/Q8072293">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Zirconium_propionate</td>
    <td>https://en.wikipedia.org/wiki/Zirconium_propionate</td>
    <td><a href="https://scholia.toolforge.org/Q8072754">Zirconium propanoate</a> (<a href="http://www.wikidata.org/entity/Q8072754">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Berkelium(III)_bromide</td>
    <td>https://en.wikipedia.org/wiki/Berkelium(III)_bromide</td>
    <td><a href="https://scholia.toolforge.org/Q820864">berkelium(III) bromide</a> (<a href="http://www.wikidata.org/entity/Q820864">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Berkelium(III)_chloride</td>
    <td>https://en.wikipedia.org/wiki/Berkelium(III)_chloride</td>
    <td><a href="https://scholia.toolforge.org/Q820865">berkelium(III) chloride</a> (<a href="http://www.wikidata.org/entity/Q820865">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Berkelium(III)_fluoride</td>
    <td>https://en.wikipedia.org/wiki/Berkelium(III)_fluoride</td>
    <td><a href="https://scholia.toolforge.org/Q820870">berkelium(III) fluoride</a> (<a href="http://www.wikidata.org/entity/Q820870">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Berkelium(III)_iodide</td>
    <td>https://en.wikipedia.org/wiki/Berkelium(III)_iodide</td>
    <td><a href="https://scholia.toolforge.org/Q820871">berkelium(III) iodide</a> (<a href="http://www.wikidata.org/entity/Q820871">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Berkelium(IV)_oxide</td>
    <td>https://en.wikipedia.org/wiki/Berkelium(IV)_oxide</td>
    <td><a href="https://scholia.toolforge.org/Q820876">berkelium(IV) oxide</a> (<a href="http://www.wikidata.org/entity/Q820876">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Berkelium(III)_oxide</td>
    <td>https://en.wikipedia.org/wiki/Berkelium(III)_oxide</td>
    <td><a href="https://scholia.toolforge.org/Q820878">berkelium(III) oxide</a> (<a href="http://www.wikidata.org/entity/Q820878">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Dibromodiethyl_sulfoxide</td>
    <td>https://en.wikipedia.org/wiki/Dibromodiethyl_sulfoxide</td>
    <td><a href="https://scholia.toolforge.org/Q82722915">Dibromodiethyl sulfoxide</a> (<a href="http://www.wikidata.org/entity/Q82722915">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Ammonium_hexachlorotellurate</td>
    <td>https://en.wikipedia.org/wiki/Ammonium_hexachlorotellurate</td>
    <td><a href="https://scholia.toolforge.org/Q82913785">Ammonium hexachlorotellurate(IV)</a> (<a href="http://www.wikidata.org/entity/Q82913785">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Radium_tungstate</td>
    <td>https://en.wikipedia.org/wiki/Radium_tungstate</td>
    <td><a href="https://scholia.toolforge.org/Q85024138">radium tungstate</a> (<a href="http://www.wikidata.org/entity/Q85024138">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Copper(II)_cyanurate</td>
    <td>https://en.wikipedia.org/wiki/Copper(II)_cyanurate</td>
    <td><a href="https://scholia.toolforge.org/Q85754040">Copper(II) cyanurate</a> (<a href="http://www.wikidata.org/entity/Q85754040">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Dibenzylaniline</td>
    <td>https://en.wikipedia.org/wiki/Dibenzylaniline</td>
    <td><a href="https://scholia.toolforge.org/Q85756789">Dibenzylaniline</a> (<a href="http://www.wikidata.org/entity/Q85756789">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Dibromodiethyl_sulfide</td>
    <td>https://en.wikipedia.org/wiki/Dibromodiethyl_sulfide</td>
    <td><a href="https://scholia.toolforge.org/Q85756798">Dibromodiethyl sulfide</a> (<a href="http://www.wikidata.org/entity/Q85756798">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Boron_arsenide</td>
    <td>https://en.wikipedia.org/wiki/Boron_arsenide</td>
    <td><a href="https://scholia.toolforge.org/Q866825">boron arsenide</a> (<a href="http://www.wikidata.org/entity/Q866825">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/N,N-Dimethylaminomethylferrocene</td>
    <td>https://en.wikipedia.org/wiki/N,N-Dimethylaminomethylferrocene</td>
    <td><a href="https://scholia.toolforge.org/Q89986085">N,N-Dimethylaminomethylferrocene</a> (<a href="http://www.wikidata.org/entity/Q89986085">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Californium(III)_oxychloride</td>
    <td>https://en.wikipedia.org/wiki/Californium(III)_oxychloride</td>
    <td><a href="https://scholia.toolforge.org/Q904529">californium oxychloride</a> (<a href="http://www.wikidata.org/entity/Q904529">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Chrysolaminarin</td>
    <td>https://en.wikipedia.org/wiki/Chrysolaminarin</td>
    <td><a href="https://scholia.toolforge.org/Q906080">chrysolaminarin</a> (<a href="http://www.wikidata.org/entity/Q906080">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Gallium_phosphate</td>
    <td>https://en.wikipedia.org/wiki/Gallium_phosphate</td>
    <td><a href="https://scholia.toolforge.org/Q906969">gallium phosphate</a> (<a href="http://www.wikidata.org/entity/Q906969">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Methyltriphenylphosphonium_bromide</td>
    <td>https://en.wikipedia.org/wiki/Methyltriphenylphosphonium_bromide</td>
    <td><a href="https://scholia.toolforge.org/Q91106182">Methyltriphenylphosphonium bromide</a> (<a href="http://www.wikidata.org/entity/Q91106182">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/ADDA_(amino_acid)</td>
    <td>https://en.wikipedia.org/wiki/ADDA_(amino_acid)</td>
    <td><a href="https://scholia.toolforge.org/Q9137074">ADDA</a> (<a href="http://www.wikidata.org/entity/Q9137074">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Ammonium_alginate</td>
    <td>https://en.wikipedia.org/wiki/Ammonium_alginate</td>
    <td><a href="https://scholia.toolforge.org/Q9147958">ammonium alginate</a> (<a href="http://www.wikidata.org/entity/Q9147958">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Vanadium_ditelluride</td>
    <td>https://en.wikipedia.org/wiki/Vanadium_ditelluride</td>
    <td><a href="https://scholia.toolforge.org/Q92285137">vanadium ditelluride</a> (<a href="http://www.wikidata.org/entity/Q92285137">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Carbon_monofluoride</td>
    <td>https://en.wikipedia.org/wiki/Carbon_monofluoride</td>
    <td><a href="https://scholia.toolforge.org/Q947047">carbon monofluoride</a> (<a href="http://www.wikidata.org/entity/Q947047">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Dichlorotetrakis(pyridine)iron(II)</td>
    <td>https://en.wikipedia.org/wiki/Dichlorotetrakis(pyridine)iron(II)</td>
    <td><a href="https://scholia.toolforge.org/Q94994366">dichlorotetrakis(pyridine)iron(II)</a> (<a href="http://www.wikidata.org/entity/Q94994366">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Dichlorotetrakis(pyridine)rhodium(III)_chloride</td>
    <td>https://en.wikipedia.org/wiki/Dichlorotetrakis(pyridine)rhodium(III)_chloride</td>
    <td><a href="https://scholia.toolforge.org/Q95213268">dichlorotetrakis(pyridine)rhodium(III) chloride</a> (<a href="http://www.wikidata.org/entity/Q95213268">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/C12-15_pareth-12</td>
    <td>https://en.wikipedia.org/wiki/C12-15_pareth-12</td>
    <td><a href="https://scholia.toolforge.org/Q96374179">C12-15 pareth-12</a> (<a href="http://www.wikidata.org/entity/Q96374179">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Isolichenan</td>
    <td>https://en.wikipedia.org/wiki/Isolichenan</td>
    <td><a href="https://scholia.toolforge.org/Q96383064">Isolichenan</a> (<a href="http://www.wikidata.org/entity/Q96383064">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Lithium_disilicate</td>
    <td>https://en.wikipedia.org/wiki/Lithium_disilicate</td>
    <td><a href="https://scholia.toolforge.org/Q96390498">Lithium disilicate</a> (<a href="http://www.wikidata.org/entity/Q96390498">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Aluminium_monohydroxide</td>
    <td>https://en.wikipedia.org/wiki/Aluminium_monohydroxide</td>
    <td><a href="https://scholia.toolforge.org/Q97163408">hydroxyaluminium(I)</a> (<a href="http://www.wikidata.org/entity/Q97163408">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Indium(II)_selenide</td>
    <td>https://en.wikipedia.org/wiki/Indium(II)_selenide</td>
    <td><a href="https://scholia.toolforge.org/Q971847">indium(II) selenide</a> (<a href="http://www.wikidata.org/entity/Q971847">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Lutetium_iodate</td>
    <td>https://en.wikipedia.org/wiki/Lutetium_iodate</td>
    <td><a href="https://scholia.toolforge.org/Q97186612">Lutetium iodate</a> (<a href="http://www.wikidata.org/entity/Q97186612">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Holmium(III)_selenate</td>
    <td>https://en.wikipedia.org/wiki/Holmium(III)_selenate</td>
    <td><a href="https://scholia.toolforge.org/Q97300500">holmium(III) selenate</a> (<a href="http://www.wikidata.org/entity/Q97300500">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Das_cubane</td>
    <td>https://en.wikipedia.org/wiki/Das_cubane</td>
    <td><a href="https://scholia.toolforge.org/Q97357582">Das cubane</a> (<a href="http://www.wikidata.org/entity/Q97357582">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Sulfate_chloride</td>
    <td>https://en.wikipedia.org/wiki/Sulfate_chloride</td>
    <td><a href="https://scholia.toolforge.org/Q97358629">Sulfate chloride</a> (<a href="http://www.wikidata.org/entity/Q97358629">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Iron(tetraphenylporphyrinato)_chloride</td>
    <td>https://en.wikipedia.org/wiki/Iron(tetraphenylporphyrinato)_chloride</td>
    <td><a href="https://scholia.toolforge.org/Q97358990">Iron(tetraphenylporphyrinato) chloride</a> (<a href="http://www.wikidata.org/entity/Q97358990">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Americium(III)_hydroxide</td>
    <td>https://en.wikipedia.org/wiki/Americium(III)_hydroxide</td>
    <td><a href="https://scholia.toolforge.org/Q97359030">Americium(III) hydroxide</a> (<a href="http://www.wikidata.org/entity/Q97359030">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Cis-Dichlorobis(bipyridine)ruthenium(II)</td>
    <td>https://en.wikipedia.org/wiki/Cis-Dichlorobis(bipyridine)ruthenium(II)</td>
    <td><a href="https://scholia.toolforge.org/Q97359792">cis-dichlorobis(bipyridine)ruthenium(II)</a> (<a href="http://www.wikidata.org/entity/Q97359792">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Dibromine_pentoxide</td>
    <td>https://en.wikipedia.org/wiki/Dibromine_pentoxide</td>
    <td><a href="https://scholia.toolforge.org/Q977125">dibromine pentoxide</a> (<a href="http://www.wikidata.org/entity/Q977125">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Iron_germanide</td>
    <td>https://en.wikipedia.org/wiki/Iron_germanide</td>
    <td><a href="https://scholia.toolforge.org/Q97933197">Iron germanide</a> (<a href="http://www.wikidata.org/entity/Q97933197">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Manganese_germanide</td>
    <td>https://en.wikipedia.org/wiki/Manganese_germanide</td>
    <td><a href="https://scholia.toolforge.org/Q97933222">Manganese germanide</a> (<a href="http://www.wikidata.org/entity/Q97933222">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Potassium_octacyanomolybdate(IV)</td>
    <td>https://en.wikipedia.org/wiki/Potassium_octacyanomolybdate(IV)</td>
    <td><a href="https://scholia.toolforge.org/Q98078085">Potassium octacyanomolybdate(IV)</a> (<a href="http://www.wikidata.org/entity/Q98078085">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Amorphous_uranium(VI)_oxide</td>
    <td>https://en.wikipedia.org/wiki/Amorphous_uranyl_peroxide</td>
    <td><a href="https://scholia.toolforge.org/Q98114138">amorphous uranium(VI) oxide</a> (<a href="http://www.wikidata.org/entity/Q98114138">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Cobalt_metagermanate</td>
    <td>https://en.wikipedia.org/wiki/Cobalt_metagermanate</td>
    <td><a href="https://scholia.toolforge.org/Q98924114">cobalt metagermanate</a> (<a href="http://www.wikidata.org/entity/Q98924114">edit</a>)</td>
  </tr>
  <tr>
    <td>http://dbpedia.org/resource/Dimethyl(trifluoromethylthio)arsine</td>
    <td>https://en.wikipedia.org/wiki/Dimethyl(trifluoromethylthio)arsine</td>
    <td><a href="https://scholia.toolforge.org/Q99244422">dimethyl(trifluoromethylthio)arsine</a> (<a href="http://www.wikidata.org/entity/Q99244422">edit</a>)</td>
  </tr>
</table>
## Code examples
### curl
```shell
curl -o missingSMILES.rq https://raw.githubusercontent.com/BlueObelisk/wikidata-chemistry-curation/main/sparql/missingSMILES.rq
curl -H "Accept: text/tab-separated-values" -G https://query.wikidata.org/bigdata/namespace/wdq/sparql --data-urlencode query@missingSMILES.rq
```
This SPARQL query is available under CCZero.
