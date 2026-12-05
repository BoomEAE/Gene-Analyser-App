package com.mycompany.geneanalyzer;

import java.util.Collection;
import java.util.stream.Collectors;

public interface SequenceWriter {
    /** writes the sequence in the defined format
     * @param seq the given sequence
     * @return  the sequence in the given format
     */
    String write(DNASequence seq);

    /**
     * the defined format
     * @return a string specifying the format
     */
    String extension();

    /**
     * writes all sequences in the defined format
     * @param seqs the given sequences
     * @return the given sequences in the defined format
     */
    default String writeAll(Collection<DNASequence> seqs) {
        return seqs.stream().map(this::write).collect(Collectors.joining());
    }
}
