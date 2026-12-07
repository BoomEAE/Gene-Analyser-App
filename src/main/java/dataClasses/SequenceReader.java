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
    private final List<SequenceConverter> converters = List.of(
            new FastaConverter(),
            new FastqConverter(),
            new GenBankConverter(),
            new RnaConverter(),
            new PlainConverter()
    );

    /**
     * Read the file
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
     * Read the file
     * @param path Takes in the file path
     * @return The Lust of DNA sequence
     * @throws IOException 
     */
    public List<DNASequence> readFile(Path path) throws IOException {
        return read(Files.readString(path));
    }
}
