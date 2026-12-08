/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package dataClasses;

import java.util.List;

/**
 * General sequence converter
 * @author Derick
 */
public interface SequenceConverter {
    
    /**
     * Determine whether this converter supports the given input format or content
     * @param input
     * @return {@code true} if this converter can handle the input, {@code false} otherwise
     */
    boolean canHandle(String input);
    
    /**
     * Parse the given sequence input into one or more {@link DNASequence} objects
     * @param input
     * @return List of parsed DNA sequences
     */
    List<DNASequence> parse(String input);
}
