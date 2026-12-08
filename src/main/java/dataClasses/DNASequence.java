/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dataClasses;

/**
 * The DNA sequence
 * @author Derick
 */
public class DNASequence {
    
    /** Unique identifier for the DNA sequence */
    private String id;
    
    /** Cleaned DNA nucleotide sequence containing only valid characters */
    private final String rawSequence;

    /**
     * Constructor for DNASequence
     * @param id The sequences unique identifier
     * @param rawSequence The raw sequence that the user inputs
     */
    public DNASequence(String id, String rawSequence) {
        String cleaned = rawSequence.replaceAll("\\s+", "");

        if (!cleaned.matches("[ACGTN]*")) {
            throw new IllegalArgumentException("Invalid DNA characters");
        }

        this.id = id;
        this.rawSequence = cleaned;
    }

    /**
     * Getter to get the sequence's id
     * @return Get the id
     */
    public String getId() {
        return id;
    }
    
    /**
     * Setter to set the sequence's id
     * @param id Set the id
     */
    public void setId(String id){
        this.id = id;
    }

    /**
     * Getter to get the raw sequence
     * @return The raw sequence
     */
    public String getRawSequence() {
        return rawSequence;
    }

    /**
     * Get the sequence's length
     * @return Get the length of the raw sequence
     */
    public int length() {
        return rawSequence.length();
    }
    
    @Override
    /**
     * Get the id + the sequence size as a string
     */
    public String toString(){
        return id + "( sequence size: " + length() + ")";
    }
}
