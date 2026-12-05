package com.mycompany.geneanalyzer;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class SequenceCollection implements Iterable<DNASequence> {
    private final Map<String, DNASequence> sequences = new LinkedHashMap<>();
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
     * @param input the file loaded
     * @return  the sequences found in the file
     */
    public List<DNASequence> load(String input) {
        List<DNASequence> parsed = reader.read(input);
        addAll(parsed);
        return parsed;
    }
    
    /**
     * Method to read file
     * @param path file path
     * @return the list of sequences found if the file can be loaded
     * @throws IOException 
     */
    public List<DNASequence> loadFile(Path path) throws IOException {
        return load(Files.readString(path));
    }

    /**
     * gets sequence from given id
     * @param id sequence id
     * @return null if sequence cant be found or the sequence with the given id
     */
    public Optional<DNASequence> get(String id) {
        return Optional.ofNullable(sequences.get(id));
    }

    /**
     * removes string with given id
     * @param id sequence id
     * @return true if sequence exists and is removed or false if sequence does not exist
     */
    public boolean remove(String id) {
        return sequences.remove(id) != null;
    }

    /**
     * number of sequences that exist
     * @return number of sequences that exist
     */
    public int size() {
        return sequences.size();
    }

    /**
     * gives the sequences stored in the collection map
     * @return a list of all the sequences
     */
    public List<DNASequence> all() {
        return List.copyOf(sequences.values());
    }

    /**
     * iterator for sequences 
     * @return sequence iterator
     */
    @Override
    public Iterator<DNASequence> iterator() {
        return all().iterator();
    }

    public enum Format {
        PLAIN(new PlainWriter()),
        RNA(new RnaWriter()),
        FASTA(new FastaWriter()),
        FASTQ(new FastqWriter()),
        GENBANK(new GenBankWriter());

        private final SequenceWriter writer;
        Format(SequenceWriter writer) { this.writer = writer; }
        public SequenceWriter writer() { return writer; }
    }
    
    /**
     * Writes every stored sequence in the given format.
     * @param format the given format
     * @return the sequences in the given format
     */
    public String write(Format format) {
        return format.writer().writeAll(all());
    }
    
    /**
     * Write a single stored sequence in the given format.
     * @param id the sequence id
     * @param format the given format
     * @return the sequence in the given format
     */
    public String write(String id, Format format) {
        DNASequence seq = sequences.get(id);
        if (seq == null) throw new NoSuchElementException("No sequence with id " + id);
        return format.writer().write(seq);
    }

    /**
     * writes sequence into external file in a given path and format
     * @param format the given format
     * @param path the given path
     * @throws IOException 
     */
    public void writeTo(Format format, Path path) throws IOException {
        Files.writeString(path, write(format));
    }
}
