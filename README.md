# Gene Analyzer 🧬

	GeneAnalyzer is a desktop application built with Java 17+ and JavaFX designed to help users analyze, visualize, and compare DNA sequences in a simple, intuitive interface.

	```bash
	Domain: Biological Data Analysis & Visualization
	```

-----------

## How to Run the Program

	In order to run the program, you first need to get the source files directly from the GitHub repo, preferably from the main branch (to get the latest updated version of the full build), and download a zip of it. 	Then you simply need an ide that supports java 17+, and run the App class. We haven't made a executable file for the program, sorry for the inconvenience.

-----------

## Features

	Sequence Analysis: Calculates sequence length, nucleotide counts (A, T, C, G), base percentages, and overall GC content.

	Visualizations: Generates dynamic charts (bar charts, pie charts) and sequence representations for intuitive data analysis.

	Sequence Comparison: Compares multiple DNA sequences side-by-side to highlight differences and similarities using charts and a label.

	Data Import/Export: Exports formatted analysis results directly into a chosen file format (.txt, .fasta, .fastq, .rna, or .gb), and can import those type of files containing a sequence.

----------

## Interface Preview

	<img width="538" height="651" alt="スクリーンショット 2026-09-17 221509" src="https://github.com/user-attachments/assets/982e5e94-fa50-4252-952e-1086cb3bdf88" />

----------

## Architecture & Pipeline

	The application operates as a linear processing pipeline:  
	import -> analyze -> compare -> export

----------

## Core Classes

	Data Containers:
  		DNASequence: Holds raw sequence strings and handles input validation.
  		NucleotideComposition: Stores counts and percentages for A, T, C, and G.
  		AnalysisResult: Bundles sequence metadata, composition, and GC content.
      
  	Analysis & Comparison:
  		SequenceAnalyzer: Core engine that calculates composition and GC content.
  		SequenceComparator: Aggregates multiple sequences for comparison
      
  	I/O:
   		SequenceImporter: Reads sequence data from files into objects.
  	 	CSVResultExporter: Writes compiled analysis results into CSV format.

-----------

## Contributions

	Derick Burjack Cardoso’ s Individual Contribution:
		- Converter
		- Writer 
		- Sequence Collector
		- Chart Management
		- DNASequence

	Éric André Evsei’s Individual Contribution:
		- UI/GUI (fxml files)
		- CSS styling
		- The controllers
		- Linking up the model classes with the usable nodes within the program

	Cynthia’s Individual Contribution:
		- NucleotideComposition: count the four DNA bases, and calculate their percentages.
		- AnalysisResult: store the results of a sequence's analysis.
		- SequenceAnalyzer: calculate nucleotide composition and GC content, then return an AnalysisResult.
		- SequenceComparator: compare GC content, and identify the pair with the closest GC percentages.
		- SequenceValidator: check for any empty sequences and invalid nucleotide characters.
		
