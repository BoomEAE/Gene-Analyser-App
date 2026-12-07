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
     * @param seq
     * @return  */
    String write(DNASequence seq);

    String extension();

    default String writeAll(Collection<DNASequence> seqs) {
        return seqs.stream().map(this::write).collect(Collectors.joining());
    }
}
