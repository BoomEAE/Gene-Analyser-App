/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dataClasses;

import java.util.List;

/**
 * The .rna converter
 * @author Derick
 */
public class RnaConverter implements SequenceConverter {

    @Override
    public boolean canHandle(String in) {
        String s = in.strip().toUpperCase();
        return s.contains("U") && s.matches("[ACGUN\\s]+");
    }
    
    @Override
    public List<DNASequence> parse(String in) {
        return List.of(new DNASequence("rna", in.toUpperCase().replace('U', 'T')));
    }
}
