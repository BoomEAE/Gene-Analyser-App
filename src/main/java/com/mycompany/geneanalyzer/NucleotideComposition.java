/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.geneanalyzer;

import dataClasses.DNASequence;

/**
 * The nucleotide composition
 * @author Cynthia Zhang
 */
public class NucleotideComposition {
    
    /** Count of adenine nucleotides in the sequence. */
    private int aCount;
    
    /** Count of thymine nucleotides in the sequence. */
    private int tCount;
    
    /** Count of cytosine nucleotides in the sequence. */
    private int cCount;
    
    /** Count of guanine nucleotides in the sequence. */
    private int gCount;
    
    /** Percentage of adenine in the sequence. */
    private double aPercentage;
    
    /** Percentage of thymine in the sequence. */
    private double tPercentage;
    
    /** Percentage of cytosine in the sequence. */
    private double cPercentage;
    
    /** Percentage of guanine in the sequence. */
    private double gPercentage;
    
    /**
     * Constructor that calculates the nucleotide composition of a sequence
     * @param sequence Takes the parsed DNA sequence
     */
    public NucleotideComposition(DNASequence sequence) {
        String dna = sequence.getRawSequence().toUpperCase();

        aCount = 0;
        tCount = 0;
        cCount = 0;
        gCount = 0;

        for (int i = 0; i < dna.length(); i++) {
            char nucleotide = dna.charAt(i);

            if (nucleotide == 'A') {
                aCount++;
            } else if (nucleotide == 'T') {
                tCount++;
            } else if (nucleotide == 'C') {
                cCount++;
            } else if (nucleotide == 'G') {
                gCount++;
            }
        }

        int total = aCount + tCount + cCount + gCount;

        if (total > 0) {
            aPercentage = (double) aCount / total * 100;
            tPercentage = (double) tCount / total * 100;
            cPercentage = (double) cCount / total * 100;
            gPercentage = (double) gCount / total * 100;
        }
    }
    
    /**
     * Getter to get the adenine count
     * @return The amount of adenine in the DNA sequence
     */
    public int getACount() {
        return aCount;
    }

    /**
     * Getter to get the thymine count
     * @return The amount of thymine in the DNA sequence
     */
    public int getTCount() {
        return tCount;
    }

    /**
     * Getter to get the cytosine count
     * @return The amount of cytosine in the DNA sequence
     */
    public int getCCount() {
        return cCount;
    }

    /**
     * Getter to get the guanine count
     * @return The amount of guanine in the DNA sequence
     */
    public int getGCount() {
        return gCount;
    }

    /**
     * Getter to get the adenine percentage
     * @return The percentage of adenine that's contained in the DNA sequence
     */
    public double getAPercentage() {
        return aPercentage;
    }

    /**
     * Getter to get the thymine percentage
     * @return The percentage of thymine that's contained in the DNA sequence
     */
    public double getTPercentage() {
        return tPercentage;
    }

    /**
     * Getter to get the cytosine percentage
     * @return The percentage of cytosine that's contained in the DNA sequence
     */
    public double getCPercentage() {
        return cPercentage;
    }

    /**
     * Getter to get the guanine percentage
     * @return The percentage of guanine that's contained in the DNA sequence
     */
    public double getGPercentage() {
        return gPercentage;
    }
    
}
