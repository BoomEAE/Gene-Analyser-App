package com.mycompany.geneanalyzer;

public class PlainWriter implements SequenceWriter {

    @Override
    public String write(DNASequence seq) { return seq.getRawSequence() + "\n"; }

    @Override
    public String extension() {
        return "txt";
    }
}
