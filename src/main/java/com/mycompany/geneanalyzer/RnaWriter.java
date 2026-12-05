package com.mycompany.geneanalyzer;

public class RnaWriter implements SequenceWriter {

    @Override
    public String write(DNASequence seq) {
        return seq.getRawSequence().replace('T', 'U') + "\n";
    }

    @Override
    public String extension() {
        return "rna";
    }
}
