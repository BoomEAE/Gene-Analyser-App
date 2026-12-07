/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dataClasses;

/**
 * The .rna writer
 * @author Derick
 */
public class RnaWriter implements SequenceWriter {

    @Override
    public String write(DNASequence seq) {
        return seq.getRawSequence().replace('T', 'U') + "\n";
    }

    @Override
    public String extension() {
        return "rna";
    }
}
