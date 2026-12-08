/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dataClasses;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

/**
 * The collection of all sequences
 * @author Derick
 */
public class SequenceCollection implements Iterable<DNASequence> {
    
    /** Ordered map storing sequences keyed by their unique ID */
    private final Map<String, DNASequence> sequences = new LinkedHashMap<>();
    
    /** Reader used to parse raw or file sequence input into DNASequence objects */
    private final SequenceReader reader = new SequenceReader();

    public void add(DNASequence seq) {
        if (sequences.containsKey(seq.getId()))
            throw new IllegalArgumentException("Duplicate sequence id: " + seq.getId());
        sequences.put(seq.getId(), seq);
    }

    public void addAll(Collection<DNASequence> seqs) {
        seqs.forEach(this::add);
    }

    /** Parse any supported input (plain, FASTA, FASTQ, GenBank, RNA) and store the results.
     * @param input Raw sequence text to parse
     * @return List of parsed sequences that were added
     */
    public List<DNASequence> load(String input) {
        List<DNASequence> parsed = reader.read(input);
        addAll(parsed);
        return parsed;
    }

    public List<DNASequence> loadFile(Path path) throws IOException {
        return load(Files.readString(path));
    }

    public Optional<DNASequence> get(String id) {
        return Optional.ofNullable(sequences.get(id));
    }

    public boolean remove(String id) {
        return sequences.remove(id) != null;
    }

    public int size() {
        return sequences.size();
    }

    public List<DNASequence> all() {
        return List.copyOf(sequences.values());
    }

    @Override
    public Iterator<DNASequence> iterator() {
        return all().iterator();
    }

    /**
     * Supported output formats for writing sequences
     */
    public enum Format {
        PLAIN(new PlainWriter()),
        RNA(new RnaWriter()),
        FASTA(new FastaWriter()),
        FASTQ(new FastqWriter()),
        GENBANK(new GenBankWriter());

        /**
         * Writer implementation associated with this format
         */
        private final SequenceWriter writer;
       
        Format(SequenceWriter writer) { this.writer = writer; }
        
        /**
         * Get the {@link SequenceWriter} for this format
         * @return The sequence writer instance
         */
        public SequenceWriter writer() { return writer; }
    }

    /** Write every stored sequence in the given format.
     * @param format Target output format
     * @return Formatted string containing all stored sequences
     */
    public String write(Format format) {
        return format.writer().writeAll(all());
    }

    /** Write a single stored sequence in the given format.
     * @param id Id of the sequence to write
     * @param format Target output format
     * @return Formatted string for the matching sequence
     */
    public String write(String id, Format format) {
        DNASequence seq = sequences.get(id);
        if (seq == null) throw new NoSuchElementException("No sequence with id " + id);
        return format.writer().write(seq);
    }

    public void writeTo(Format format, Path path) throws IOException {
        Files.writeString(path, write(format));
    }
}
