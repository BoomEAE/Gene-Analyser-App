/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.geneanalyzer;

/**
 * Analyze, and get the results
 * @author Cynthia
 */
public class AnalysisResult {   
    /** Identifier for the analyzed sequence */
    private String sequenceId;
    /** Nucleotide counts and percentages for the sequence */
    private NucleotideComposition nucleotideComposition;
    /** GC content percentage of the sequence */
    private double gcContent;
    
    /**
     * Constructor for AnalysisResults
     * @param sequenceId The specified identifier given to the sequence
     * @param nucleotideComposition The nucleotide composition of the sequence
     * @param gcContent The sequence's gc content
     */
    public AnalysisResult(String sequenceId, NucleotideComposition nucleotideComposition, double gcContent) {
        this.sequenceId = sequenceId;
        this.nucleotideComposition = nucleotideComposition;
        this.gcContent = gcContent;
    }
    
    /**
     * Getter to get the sequence's id
     * @return The sequence's id
     */
    public String getSequenceId() {
        return sequenceId;
    }

    /**
     * Getter to get the NucleotideComposition of the sequence
     * @return The sequence's nucleotide composition
     */
    public NucleotideComposition getNucleotideComposition() {
        return nucleotideComposition;
    }

    /**
     * Getter to get the sequence's GC content
     * @return The sequence's GC content
     */
    public double getGcContent() {
        return gcContent;
    }
}