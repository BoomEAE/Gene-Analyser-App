/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.geneanalyzer;

import dataClasses.DNASequence;
import dataClasses.SequenceCollection;
import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.scene.chart.XYChart;
import javafx.scene.control.SelectionMode;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
/**
 * FXML Controller class
 *
 * @author Eric
 */
public class ResultsController implements Initializable {


    @FXML
    private ListView<DNASequence> listView;
    @FXML
    private BarChart<String, Number> barChart;
    @FXML
    private PieChart pieChart;
    @FXML
    private Label lbl;
    
    private final SequenceCollection sequenceCollection = App.getGlobalSequenceCollection();
    
    /**
     * Initializes the controller class.
     */
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        //Default lbl state
        lbl.setText("Most similar sequences: N/A");
        
        //Add the items to the combobox
        updateListView();
        
        listView.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        
        //We update the displays when the user selects something else from the combobox
        listView.getSelectionModel().getSelectedItems().addListener(
        (ListChangeListener<DNASequence>) change -> updateDataDisplays(listView.getSelectionModel().getSelectedItems())
        );
        
    }    

    @FXML
    /**
     * Switch to the results scene
     */
    private void switchToHome(ActionEvent event) throws IOException{
        App.setRoot("home");
    }

    @FXML
    /**
     * Switch to the analyze scene
     */
    private void switchToAnalyze(ActionEvent event) throws IOException{
        App.setRoot("analyze");
    }

    @FXML
    /**
     * Switch to the sequences scene
     */
    private void switchToSequences(ActionEvent event) throws IOException{
        App.setRoot("sequences");
    } 
    
    /**
     * Go through the whole list of sequences, and add every single one of 'hem to the combobox
     */
    private void updateListView(){
        for(DNASequence sequence : sequenceCollection.all()){
            listView.getItems().add(sequence);
        }
    }
    
    /**
     * Update the bar chart and the pie chart
     * @param selected The selected DNA sequence/s that the user wishes to see the results of 
     */
    private void updateDataDisplays(List<DNASequence> selected){
        SequenceValidator sequenceValidator = new SequenceValidator();
        SequenceAnalyzer sequenceAnalyzer = new SequenceAnalyzer();
        
        barChart.getData().clear();
        pieChart.getData().clear();
        
        NucleotideComposition lastComp = null;
        String lastId = null;
        
        //Display sequences in the bar chart and pie chart
        for (DNASequence sequence : selected) {
            if (sequence == null || !sequenceValidator.isValidSequence(sequence.getRawSequence())) {
                continue;
            }
            
            AnalysisResult result = sequenceAnalyzer.analyze(sequence);
            NucleotideComposition comp = result.getNucleotideComposition();
            String id = sequence.getId() == null ? "No id sequence" : sequence.getId();
            
            XYChart.Series<String, Number> series = new XYChart.Series<>();
            series.setName(id);
            
            series.getData().add(new XYChart.Data<>("A Count", comp.getACount()));
            series.getData().add(new XYChart.Data<>("T Count", comp.getTCount()));
            series.getData().add(new XYChart.Data<>("C Count", comp.getCCount()));
            series.getData().add(new XYChart.Data<>("G Count", comp.getGCount()));
            
            barChart.getData().add(series);
            
            lastComp = comp;
            lastId = id;
        }
        
        if (lastComp != null) {
            pieChart.setData(FXCollections.observableArrayList(
                    new PieChart.Data("A", lastComp.getAPercentage()),
                    new PieChart.Data("T", lastComp.getTPercentage()),
                    new PieChart.Data("C", lastComp.getCPercentage()),
                    new PieChart.Data("G", lastComp.getGPercentage())
            ));
            pieChart.setTitle(lastId);
        }
        
        //Find the two similar sequences
        DNASequence[] mostSimilar = (new SequenceComparator()).findMostSimilarSequences(selected);
        if(mostSimilar == null || mostSimilar.length < 2){
            lbl.setText("Most similar sequences: N/A");
        }else{
            lbl.setText("Most similar sequences: " + mostSimilar[0].getId() + " & " + mostSimilar[1].getId());
        }
    }
    
    
}
