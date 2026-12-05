package com.mycompany.geneanalyzer;

import java.util.List;

public class RnaConverter implements SequenceConverter {

    @Override
    public boolean canHandle(String in) {
        String s = in.strip().toUpperCase();
        return s.contains("U") && s.matches("[ACGUN\\s]+");
    }
    @Override
    public List<DNASequence> parse(String in) {
        return List.of(new DNASequence("rna", in.toUpperCase().replace('U', 'T')));
    }
}
