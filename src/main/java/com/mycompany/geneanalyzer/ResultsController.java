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
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;

import javafx.scene.chart.BarChart;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.ComboBox;
/**
 * FXML Controller class
 *
 * @author deric
 */
public class ResultsController implements Initializable {


    @FXML
    private ComboBox<DNASequence> comboBox;
    @FXML
    private BarChart<String, Number> barChart;
    @FXML
    private PieChart pieChart;
    
    private final SequenceCollection sequenceCollection = App.getGlobalSequenceCollection();
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
                //Add the items to the combobox
        updateComboBox();
        
        //We update the displays when the user selects something else from the combobox
        comboBox.getSelectionModel().selectedItemProperty().addListener((ov, oldSequence, newSequence) -> {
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
    private void switchToCompare(ActionEvent event) throws IOException{
        App.setRoot("compare");
    }

    @FXML
    private void switchToSettings(ActionEvent event) throws IOException{
        App.setRoot("settings");
    }
    
    private void updateComboBox(){
        //Go through the whole list, and add every single individual sequences to the combobox
        for(DNASequence sequence : sequenceCollection.all()){
            comboBox.getItems().add(sequence);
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
            
            XYChart.Series<String, Number> series = new XYChart.Series<>();
            series.getData().add(new XYChart.Data<>("A", analysisResult.getNucleotideComposition().getACount()));
            series.getData().add(new XYChart.Data<>("T", analysisResult.getNucleotideComposition().getTCount()));
            series.getData().add(new XYChart.Data<>("C", analysisResult.getNucleotideComposition().getCCount()));
            series.getData().add(new XYChart.Data<>("G", analysisResult.getNucleotideComposition().getGCount()));
            
            barChart.getData().clear();
            barChart.getData().add(series);
            
            ObservableList<PieChart.Data> pieChartData = FXCollections.observableArrayList(
                    new PieChart.Data("A", analysisResult.getNucleotideComposition().getAPercentage()),
                    new PieChart.Data("T", analysisResult.getNucleotideComposition().getTPercentage()),
                    new PieChart.Data("C", analysisResult.getNucleotideComposition().getCPercentage()),
                    new PieChart.Data("G", analysisResult.getNucleotideComposition().getGPercentage())
            );
            pieChart.getData().clear();
            pieChart.setData(pieChartData);
//            gcContentLbl.setText("" + analysisResult.getGcContent());
//            percentageALbl.setText(analysisResult.getNucleotideComposition().getAPercentage()+"%");
//            percentageTLbl.setText(analysisResult.getNucleotideComposition().getTPercentage()+"%");
//            percentageCLbl.setText(analysisResult.getNucleotideComposition().getCPercentage()+"%");
//            percentageGLbl.setText(analysisResult.getNucleotideComposition().getGPercentage()+"%");
        }else{
//            amountALbl.setText("N/A");
//            amountTLbl.setText("N/A");
//            amountCLbl.setText("N/A");
//            amountGLbl.setText("N/A");
//            gcContentLbl.setText("N/A");
//            percentageALbl.setText("N/A");
//            percentageTLbl.setText("N/A");
//            percentageCLbl.setText("N/A");
//            percentageGLbl.setText("N/A");
        }
    }

}
