package com.mycompany.geneanalyzer;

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
     * verifies if the given string of sequences can be parsed
     * @param input
     * @return 
     */
    public List<DNASequence> read(String input) {

        for (SequenceConverter c : converters) {
            if (c.canHandle(input)) return c.parse(input);
        }

        throw new IllegalArgumentException("Unrecognized sequence format");
    }

    /**
     * tries to read file
     * @param path file path
     * @return string found in file
     * @throws IOException 
     */
    public List<DNASequence> readFile(Path path) throws IOException {
        return read(Files.readString(path));
    }
}
