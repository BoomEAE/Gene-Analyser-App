/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.geneanalyzer;

import dataClasses.DNASequence;

/**
 * The sequence analyzer
 * @author Cynthia Zhang
 */
public class SequenceAnalyzer {
    
    /**
     * Analyzes the DNA sequence's results
     * @param sequence Takes the DNA sequence
     * @return The analysis results of the DNA sequence
     */
    public AnalysisResult analyze(DNASequence sequence) {

        NucleotideComposition composition = new NucleotideComposition(sequence);
        int total = sequence.length();
        double gcContent = 0;

        if (total > 0) {
            gcContent = (double) (composition.getGCount()+ composition.getCCount()) / total * 100;
        }

        return new AnalysisResult(sequence.getId(), composition, gcContent);
    }
}
