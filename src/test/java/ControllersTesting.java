/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import com.mycompany.geneanalyzer.AnalyzeController;
import com.mycompany.geneanalyzer.ResultsController;
import com.mycompany.geneanalyzer.SequencesController;
import dataClasses.DNASequence;
import dataClasses.SequenceCollection;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import javafx.application.Platform;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.PieChart;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Junit with 4 test cases to verify behaviors in the controllers
 * @author Eric
 */
public class ControllersTesting {
    
    /**
     * Initializes the JavaFX runtime toolkit once before running controller UI tests
     */
    @BeforeAll
    static void initJavaFx() {
        
        // Start the JavaFX toolkit so UI controls can be instantiated in tests
        try {
            Platform.startup(() -> {});
        } catch (IllegalStateException e) {
            // Ignore if another test or runner already initialized JavaFX
        }
    }

    @Test
    public void testAnalyzeControllerClearField() throws Exception {
        
        //Controller and javafx nodes setup
        AnalyzeController analyzeController = new AnalyzeController();
        TextField seqField = new TextField("ATGCGT");
        TextField idField = new TextField("seq1");
        ComboBox<SequenceCollection.Format> formatComboBox = new ComboBox<>();
        
        //Test with the fasta format
        formatComboBox.setValue(SequenceCollection.Format.FASTA);

        //Set the fields to the controller
        setField(analyzeController, "sequenceField", seqField);
        setField(analyzeController, "idField", idField);
        setField(analyzeController, "fileFormatSlector", formatComboBox);

        //Clear the fields for the test
        analyzeController.clearField(null);

        //Assumptions to test
        assertEquals("", seqField.getText());
        assertEquals("", idField.getText());
        assertNull(formatComboBox.getValue());
    }
    
    @Test
    public void testSequencesControllerRemoveSequence() throws Exception {
        
        //Add sequences to a collection of sequence
        SequenceCollection sequenceCollection = new SequenceCollection();
        DNASequence sequence1 = new DNASequence("s1", "ACGTACGT");
        DNASequence sequence2 = new DNASequence("s2", "TTTTAAAA");
        sequenceCollection.addAll(List.of(sequence1, sequence2));

        //Get an instance of SequencesController
        SequencesController sequencesController = new SequencesController();
        
        //Setup listview
        ListView<DNASequence> listView = new ListView<>();
        listView.getItems().addAll(sequenceCollection.all());
        
        //Default selected sequence for the test
        listView.getSelectionModel().select(sequence1);

        //Set the fields to the controller
        setField(sequencesController, "sequenceCollection", sequenceCollection);
        setField(sequencesController, "listView", listView);
        setField(sequencesController, "textArea", new TextArea());

        //Remove the selected sequence
        sequencesController.removeSequence(null);

        //Assumptions to test
        assertEquals(1, sequenceCollection.size());
        assertTrue(sequenceCollection.get("s1").isEmpty());
        assertEquals(1, listView.getItems().size());
    }
    
    @Test
    public void testResultsControllerUpdateDataDisplaysWithSelection() throws Exception {
        
        //Controller and javafx nodes setup
        ResultsController resultsController = new ResultsController();
        BarChart<String, Number> barChart = new BarChart<>(new CategoryAxis(), new NumberAxis());
        PieChart pieChart = new PieChart();
        Label lbl = new Label();

        //Set the fields to the controller
        setField(resultsController, "barChart", barChart);
        setField(resultsController, "pieChart", pieChart);
        setField(resultsController, "lbl", lbl);

        //Instanciate 2 different DNA sequences
        DNASequence sequence1 = new DNASequence("geneA", "ATGCATGC");
        DNASequence sequence2 = new DNASequence("geneB", "ATGCATGA");

        //Add both sequences to the displays
        resultsController.updateDataDisplays(List.of(sequence1, sequence2));
        
        //Assumptions to test
        assertEquals(2, barChart.getData().size());
        assertEquals(4, pieChart.getData().size());
        assertEquals("geneB", pieChart.getTitle());
        assertEquals("Most similar sequences: geneA & geneB", lbl.getText());
    }

    @Test
    public void testResultsControllerUpdateDataDisplaysEmpty() throws Exception {
        ResultsController resultsController = new ResultsController();
        BarChart<String, Number> barChart = new BarChart<>(new CategoryAxis(), new NumberAxis());
        PieChart pieChart = new PieChart();
        Label lbl = new Label();

        //Set the fields to the controller
        setField(resultsController, "barChart", barChart);
        setField(resultsController, "pieChart", pieChart);
        setField(resultsController, "lbl", lbl);

        //Make the displays empty
        resultsController.updateDataDisplays(List.of());

        //Assumptions to test
        assertEquals(0, barChart.getData().size());
        assertEquals("Most similar sequences: N/A", lbl.getText());
    }
    
    private void setField(Object controller, String fieldName, Object value) throws Exception {
        Field field = controller.getClass().getDeclaredField(fieldName);
        field.setAccessible(true);
        field.set(controller, value);
    }
}
