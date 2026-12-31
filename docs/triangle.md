# Structural Issues

Wikidata suffers from a number of structural issues.
For example, there can be generalization loops in the Wikidata ontology.
As generalization is strict in Wikidata, all these loops indicate some sort of error.

Fortunaely, most of these structural issues do not appear much in the chemistry domain.

## Triangle Items

One structural problem what does show up in the chemistry domain is items
that are both an instance of and a subclass of the same class.  An item is
a subclass of a class if there is a chain of <cite>P279</cite> links from
the item to the class.  An item is an instance of another if there is a
<cite>P31</cite> link followed by a chain of <cite>P279</cite> from the item
to the other.  This is called a triangle because the <cite>P31</cite> link
and the two <cite>P279</cite> chains can be thought of as the three sides of
a triangle.  Both <cite>P279</cite> chains can be empty, resulting in degenerate triangles.

Triangle items are a problem because most classes in the chemistry domain are subclasses of <cite>Q223557</cite>.  So their instances are physical objects.  But a triangle item can't be a physical object because it has a <cite>P279</cite> link from it, making it a class.

As of the end of 2026 most triangle items (over one million) in the chemistry domain are in  the [Molecular Biology](https://www.wikidata.org/wiki/Wikidata:WikiProject_Molecular_biology) area, namely proteins and genes.  To keep the output manageable here, these triangle items are excluded here.  They are being addressed separately.

If there is a triangle item for a class then there is a triangle for all superclasses of the class.  So it is useful to only show minimal triangles, where the two <cite>P279</cite> chains do not have a shared tail.

Fixing a triangle generally involves determining which link in the triangle to remove, breaking the triangle.  If the link is neither of the two directly connected to the item then removing it may break many triangles.

The following SPARQL query finds all triangles for subclasses of <cite>Q43460564</cite>, excluding <cite>Q8054</cite> and <cite>Q7187</cite> and their subclasses.  It is an expensive query that needs a newer version of QLever than is used by the QLever-based Wikidata Query Service (WDQS) as of the end of 2026, and might even be too expensive for the WDQS even when the service is updated.  As of the end of 2026 it returns 5,682 results.


```sparql
PREFIX wdt: <http://www.wikidata.org/prop/direct/>
PREFIX wd: <http://www.wikidata.org/entity/>
PREFIX rdfs: <http://www.w3.org/2000/01/rdf-schema#>
WITH %triangle AS { 
  ?d wdt:P279* wd:Q43460564 . # chemical entity 
  ?c wdt:P279+ ?d .
  { SELECT DISTINCT ?c ?e WHERE {
    ?c wdt:P31 ?e .
    MINUS { { SELECT DISTINCT ?c WHERE { ?c wdt:P31?/wdt:P279* wd:Q8054 . } } }
    MINUS { { SELECT DISTINCT ?c WHERE { ?c wdt:P31?/wdt:P279* wd:Q7187 . } } }
  } }
  ?e wdt:P279* ?d .
}
SELECT DISTINCT ?d ?c ?dLabel ?cLabel WHERE {
    { SELECT DISTINCT ?c ?d WHERE { INCLUDE %triangle } }
    MINUS { 
      { SELECT DISTINCT ?c ?d WHERE { INCLUDE %triangle } }
      { SELECT DISTINCT ?c (?d AS ?f) WHERE { INCLUDE %triangle } }
      ?f wdt:P279+ ?d .
    }
  OPTIONAL { ?d rdfs:label ?dLabel . FILTER (LANG(?dLabel) = 'en' ) }
  OPTIONAL { ?c rdfs:label ?cLabel . FILTER (LANG(?cLabel) = 'en' ) }
} ORDER BY ?dLabel
```

The following query gives a count of the triangles by class and a sample item for each class.
It is also expensive.  The results of this query as of the end of 2026 are given in ....

# Structural Issues

Wikidata suffers from a number of structural issues.
For example, there can be generalization loops in the Wikidata ontology.
As generalization is strict in Wikidata, all these loops indicate some sort of error.

Fortunaely, most of these structural issues do not appear much in the chemistry domain.

## Triangle Items

One structural problem what does show up in the chemistry domain is items
that are both an instance of and a subclass of the same class.  An item is
a subclass of a class if there is a chain of <cite>P279</cite> links from
the item to the class.  An item is an instance of another if there is a
<cite>P31</cite> link followed by a chain of <cite>P279</cite> from the item
to the other.  This is called a triangle because the <cite>P31</cite> link
and the two <cite>P279</cite> chains can be thought of as the three sides of
a triangle.  Both <cite>P279</cite> chains can be empty, resulting in degenerate triangles.

Triangle items are a problem because most classes in the chemistry domain are subclasses of <cite>Q223557</cite>.  So their instances are physical objects.  But a triangle item can't be a physical object because it has a <cite>P279</cite> link from it, making it a class.

As of the end of 2026 most triangle items (over one million) in the chemistry domain are in  the [Molecular Biology](https://www.wikidata.org/wiki/Wikidata:WikiProject_Molecular_biology) area, namely proteins and genes.  To keep the output manageable here, these triangle items are excluded here.  They are being addressed separately.

If there is a triangle item for a class then there is a triangle for all superclasses of the class.  So it is useful to only show minimal triangles, where the two <cite>P279</cite> chains do not have a shared tail.

Fixing a triangle generally involves determining which link in the triangle to remove, breaking the triangle.  If the link is neither of the two directly connected to the item then removing it may break many triangles.

The following SPARQL query finds all triangles for subclasses of <cite>Q43460564</cite>, excluding <cite>Q8054</cite> and <cite>Q7187</cite> and their subclasses.  It is an expensive query that needs a newer version of QLever than is used by the QLever-based Wikidata Query Service (WDQS) as of the end of 2026, and might even be too expensive for the WDQS even when the service is updated.  As of the end of 2026 it returns 5,682 results.
The results as of the end of 2026 are given in [triangles](triangles.md).

```sparql
PREFIX wdt: <http://www.wikidata.org/prop/direct/>
PREFIX wd: <http://www.wikidata.org/entity/>
PREFIX rdfs: <http://www.w3.org/2000/01/rdf-schema#>
WITH %triangle AS { 
  ?d wdt:P279* wd:Q43460564 . # chemical entity 
  ?c wdt:P279+ ?d .
  { SELECT DISTINCT ?c ?e WHERE {
    ?c wdt:P31 ?e .
    MINUS { { SELECT DISTINCT ?c WHERE { ?c wdt:P31?/wdt:P279* wd:Q8054 . } } }
    MINUS { { SELECT DISTINCT ?c WHERE { ?c wdt:P31?/wdt:P279* wd:Q7187 . } } }
  } }
  ?e wdt:P279* ?d .
}
SELECT DISTINCT ?d ?c ?dLabel ?cLabel WHERE {
    { SELECT DISTINCT ?c ?d WHERE { INCLUDE %triangle } }
    MINUS { 
      { SELECT DISTINCT ?c ?d WHERE { INCLUDE %triangle } }
      { SELECT DISTINCT ?c (?d AS ?f) WHERE { INCLUDE %triangle } }
      ?f wdt:P279+ ?d .
    }
  OPTIONAL { ?d rdfs:label ?dLabel . FILTER (LANG(?dLabel) = 'en' ) }
  OPTIONAL { ?c rdfs:label ?cLabel . FILTER (LANG(?cLabel) = 'en' ) }
} ORDER BY ?dLabel
```

The following query gives a count of the triangles by class and a sample item for each class.
It is also expensive to evaluate.  The results of this query as of the end of 2026 are given in [triangle-summary](triangle-summary.md).

```sparql
PREFIX wdt: <http://www.wikidata.org/prop/direct/>
PREFIX wd: <http://www.wikidata.org/entity/>
PREFIX rdfs: <http://www.w3.org/2000/01/rdf-schema#>
WITH %triangle AS { 
  ?d wdt:P279* wd:Q43460564 . # chemical entity 
  ?c wdt:P279+ ?d .
  { SELECT DISTINCT ?c ?e WHERE {
    ?c wdt:P31 ?e .
    MINUS { { SELECT DISTINCT ?c WHERE { ?c wdt:P31?/wdt:P279* wd:Q8054 . } } }
    MINUS { { SELECT DISTINCT ?c WHERE { ?c wdt:P31?/wdt:P279* wd:Q7187 . } } }
  } }
  ?e wdt:P279* ?d .
}
SELECT DISTINCT ?cc ?d ?cs ?dLabel ?csLabel WHERE {
  { SELECT DISTINCT  (COUNT(DISTINCT ?c) AS ?cc) (SAMPLE(?c) AS ?cs) ?d WHERE {
    { SELECT DISTINCT ?c ?d WHERE { INCLUDE %triangle } }
    MINUS { 
      { SELECT DISTINCT ?c ?d WHERE { INCLUDE %triangle } }
      { SELECT DISTINCT ?c (?d AS ?f) WHERE { INCLUDE %triangle } }
      ?f wdt:P279+ ?d .
    }
  } GROUP BY ?d }
  OPTIONAL { ?d rdfs:label ?dLabel . FILTER (LANG(?dLabel) = 'en' ) }
  OPTIONAL { ?cs rdfs:label ?csLabel . FILTER (LANG(?csLabel) = 'en' ) }
} ORDER BY DESC(?cc)
```
