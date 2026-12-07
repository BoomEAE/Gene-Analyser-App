/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dataClasses;

import java.util.List;

/**
 * The .txt converter
 * @author Derick
 */
public class PlainConverter implements SequenceConverter {

    @Override
    public boolean canHandle(String input) {
        return input.strip().matches("[ACGTNacgtn\\\\s]+");
    }

    @Override
    public List<DNASequence> parse(String input) {
        return List.of(new DNASequence("unnamed", input));
    }
}
