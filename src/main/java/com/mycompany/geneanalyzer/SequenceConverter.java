package com.mycompany.geneanalyzer;

import java.util.List;

public interface SequenceConverter {
    /**
     * Verifies if the file sequence is in given format
     * @param input sequence file
     * @return if file is in given format
     */
    boolean canHandle(String input);
    
    /**
     * transforms sequences into plain readable sequences to be used
     * @param input the file of sequences
     * @return list of all sequences found in file
     */
    List<DNASequence> parse(String input);
}
