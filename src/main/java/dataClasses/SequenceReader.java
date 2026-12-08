/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dataClasses;

/**
 * The file sequence reader
 * @author Derick
 */
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class SequenceReader {
    
    /** Registered sequence converters checked in order to parse input formats */
    private final List<SequenceConverter> converters = List.of(
            new FastaConverter(),
            new FastqConverter(),
            new GenBankConverter(),
            new RnaConverter(),
            new PlainConverter()
    );

    /**
     * Read the sequence input string using the first matching converter
     * @param input Get the String input
     * @return Parsed input
     */
    public List<DNASequence> read(String input) {

        for (SequenceConverter c : converters) {
            if (c.canHandle(input)) return c.parse(input);
        }

        throw new IllegalArgumentException("Unrecognized sequence format");
    }

    /**
     * Read the file and parse its contents into DNA sequences
     * @param path Takes in the file path
     * @return The list of DNA sequence
     * @throws IOException if an I/O error occurs while reading the file
     */
    public List<DNASequence> readFile(Path path) throws IOException {
        return read(Files.readString(path));
    }
}
