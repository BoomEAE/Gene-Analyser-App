/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package dataClasses;

import java.util.Collection;
import java.util.stream.Collectors;

/**
 * General sequence writer
 * @author Derick
 */
public interface SequenceWriter {
    
    /** Text for one record, always ending in a newline.
     * @param seq The DNA sequence to format
     * @return Formatted sequence string ending with a newline
     */
    String write(DNASequence seq);

    /**
     * Get the file extension associated with this writer's format
     * @return File extension without a leading dot
     */
    String extension();

    /**
     * Format and concatenate multiple DNA sequences into a single string
     * @param seqs Collection of DNA sequences to write
     * @return Combined formatted output for all sequences
     */
    default String writeAll(Collection<DNASequence> seqs) {
        return seqs.stream().map(this::write).collect(Collectors.joining());
    }
}
