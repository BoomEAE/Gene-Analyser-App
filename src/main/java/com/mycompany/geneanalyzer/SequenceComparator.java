/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.geneanalyzer;
import dataClasses.DNASequence;
import java.util.Comparator;
import java.util.List;

/**
 * The sequence comparator
 * @author Cynthia Zhang
 */
public class SequenceComparator implements Comparator <DNASequence> {
    
    @Override
    public int compare(DNASequence sequence1, DNASequence sequence2) {
        double gcContent1 = calculateGCContent(sequence1);
        double gcContent2 = calculateGCContent(sequence2);

        return Math.abs(Double.compare(gcContent1, gcContent2));
    }
    
    /**
     * 
     * @param sequences Takes in a list of sequences to compare
     * @return A list of length 2 of the most similar sequences within the list
     */
    public DNASequence[] findMostSimilarSequences(List<DNASequence> sequences) { 
        if (sequences == null || sequences.size() < 2) {
            return null;
        }
 
        DNASequence[] result = new DNASequence[2];
        double smallestDifference = Double.MAX_VALUE;

        for (int i = 0; i < sequences.size(); i++) {
            DNASequence sequence1 = sequences.get(i);

            for (int j = i + 1; j < sequences.size(); j++) {

                DNASequence sequence2 = sequences.get(j);
                double gcContent1 = calculateGCContent(sequence1);
                double gcContent2 = calculateGCContent(sequence2);
                double difference = Math.abs(gcContent1 - gcContent2);

                if (difference < smallestDifference) {
                    smallestDifference = difference;
                    result[0] = sequence1;
                    result[1] = sequence2;
                }
            }
        }

        return result;
    }
    
    /**
     * Calculates the GC content of the DNA sequence
     * @param sequence Takes in the DNA sequence
     * @return The percentage of GC content contained
     */
    private double calculateGCContent(DNASequence sequence) {
        String dna = sequence.getRawSequence().toUpperCase();
        int gcCount = 0;

        for (int i = 0; i < dna.length(); i++) {
            char nucleotide = dna.charAt(i);

            if (nucleotide == 'G' || nucleotide == 'C') {
                gcCount++;
            }
        }

        if (dna.length() == 0) {
            return 0;
        }

        return (double) gcCount / dna.length() * 100;
    }
}
