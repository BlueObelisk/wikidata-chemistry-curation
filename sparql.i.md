# Wikidata-based curation approaches

## Wikidata items without SMILES

Wikipedia has a separate chemistry community, and while some Wikidata chemistry content is visible on
<topic>Wikipedia</topic>, it also happens regularly that Wikipedia has a <topic>SMILES</topic> for a chemical compound, where Wikidata
does not. DBpedia helps here [<cite>Q27910422</cite>].

The following SPARQL query finds the Wikipedia pages with a `ChemBox` and checks for those if Wikidata has a SMILES.
Because <topic>DBpedia</topic> returns at most ten thousand results, the pages are requested in two parts:

<sparql>missingSMILES</sparql>

The results look like this:

<out limit="5">missingSMILES</out>

## Polymers without CXSMILES

Many <topic>polymers</topic> can have a <topic>CXSMILES</topic> property and the following query lists those that do not
have this property:

<sparql>polymersWithoutCXSMILES</sparql>

This returns values like this:

<out limit="5">polymersWithoutCXSMILES</out>

## Functional groups without CXSMILES

We can do the same thing for <topic>functional groups</topic>. Wikidata models groups with a defined structure as
*type of chemical group* (Q141501897). This includes alkyl and other substituent groups. The query leaves out
residues, protein modifications, and glycosyl groups, which are building blocks of biopolymers:

<sparql>functionalGroupsWithoutCXSMILES</sparql>

Here too, the list provides a list of curation opportunities:

<out limit="5">functionalGroupsWithoutCXSMILES</out>

## References

<references/>
