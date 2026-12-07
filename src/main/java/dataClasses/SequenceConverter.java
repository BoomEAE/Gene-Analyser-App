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
    boolean canHandle(String input);
    List<DNASequence> parse(String input);
}
