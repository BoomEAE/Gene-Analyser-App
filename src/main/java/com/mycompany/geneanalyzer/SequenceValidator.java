/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.geneanalyzer;

/**
 *The sequence validator
 * @author Cynthia Zhang
 */
public class SequenceValidator {
    
    /**
     * Checks if the DNA sequence is valid
     * @param sequence Takes in the sequence as a String
     * @return true if it is valid, or false otherwise
     */
    public boolean isValidSequence(String sequence) {
        if (sequence == null || sequence.length() == 0) {
            return false;
        }

        String dna = sequence.toUpperCase();

        for (int i = 0; i < dna.length(); i++) {
            char nucleotide = dna.charAt(i);

            if (nucleotide != 'A' && nucleotide != 'T' && nucleotide != 'C' && nucleotide != 'G') {
                return false;
            }
        }

        return true;
    }  
}
