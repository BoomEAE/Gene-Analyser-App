/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.geneanalyzer;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.chart.XYChart;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.PieChart;
import javafx.scene.control.ListView;
import javafx.scene.control.SelectionMode;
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
    
    private final SequenceCollection sequenceCollection = App.getGlobalSequenceCollection();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        //Add the items to the combobox
        updateListView();
        
        listView.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        
        //We update the displays when the user selects something else from the combobox
        listView.getSelectionModel().selectedItemProperty().addListener((ov, oldSequence, newSequence) -> {
            updateDataDisplays(newSequence);
        });
        
    }    

    @FXML
    private void switchToHome(ActionEvent event) throws IOException{
        App.setRoot("home");
    }

    @FXML
    private void switchToAnalyze(ActionEvent event) throws IOException{
        App.setRoot("analyze");
    }

    @FXML
    private void switchToSequences(ActionEvent event) throws IOException{
        App.setRoot("sequences");
    }

    @FXML
    private void switchToSettings(ActionEvent event) throws IOException{
        App.setRoot("settings");
    }    
    
    private void updateListView(){
        //Go through the whole list, and add every single individual sequences to the combobox
        for(DNASequence sequence : sequenceCollection.all()){
            listView.getItems().add(sequence);
        }
    }
    
    private void updateDataDisplays(DNASequence rawSequence){
        SequenceValidator sequenceValidator = new SequenceValidator();
        boolean isSequenceValid = false;
        
        //Check if the sequence is indeed valid
        if(rawSequence != null){
            isSequenceValid = sequenceValidator.isValidSequence(rawSequence.getRawSequence());
        }
        
        //Set data if the sequence is a valid DNA sequence
        if(isSequenceValid){
            SequenceAnalyzer sequenceAnalyzer = new SequenceAnalyzer();
            AnalysisResult analysisResult = sequenceAnalyzer.analyze(rawSequence);
            XYChart.Series<String, Number> proteinSeries = new XYChart.Series<>();
            
            if (rawSequence.getId() == null) {
                proteinSeries.setName("No id sequence");
            } else {
                proteinSeries.setName(rawSequence.getId());
            }
            
            proteinSeries.getData().add(new XYChart.Data<>("A Count",
                    analysisResult.getNucleotideComposition().getACount()));
            
            proteinSeries.getData().add(new XYChart.Data<>("T Count",
                    analysisResult.getNucleotideComposition().getTCount()));
            
            proteinSeries.getData().add(new XYChart.Data<>("C Count",
                    analysisResult.getNucleotideComposition().getCCount()));
            
            proteinSeries.getData().add(new XYChart.Data<>("G Count",
                    analysisResult.getNucleotideComposition().getCCount()));
            
            ObservableList<PieChart.Data> pieChartData = FXCollections.observableArrayList(
                    new PieChart.Data("A", analysisResult.getNucleotideComposition().getAPercentage()),
                    new PieChart.Data("T", analysisResult.getNucleotideComposition().getTPercentage()),
                    new PieChart.Data("C", analysisResult.getNucleotideComposition().getCPercentage()),
                    new PieChart.Data("G", analysisResult.getNucleotideComposition().getGPercentage())
            );
//            gcContentLbl.setText("" + analysisResult.getGcContent());
        }else{

        }
    }

}
