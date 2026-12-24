CODEFILES: \
 $(shell groovy ../findScripts.groovy .. .out)

.PRECIOUS: %.java %.groovy

.DELETE_ON_ERROR:

all: allScriptsCompiled

distclean: clean
	@rm -f *.md *.out

clean:
	@rm -f *~ allScriptsCompiled

allScriptsCompiled: ${CODEFILES}
	@touch allScriptsCompiled

%.out: %.rq md.*.template preprocess postprocess
	@echo "doing $@ ..."
	@groovy4 preprocess $< > $@
	@groovy4 postprocess $<
