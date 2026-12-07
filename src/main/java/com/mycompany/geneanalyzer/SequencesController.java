/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.geneanalyzer;

import dataClasses.DNASequence;
import dataClasses.SequenceCollection;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.scene.control.Alert;
import javafx.stage.FileChooser;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.input.MouseEvent;

/**
 * FXML Controller class
 *
 * @author Eric
 */
public class SequencesController implements Initializable {

    @FXML
    private TextArea textArea;
    @FXML
    private ListView<DNASequence> listView;
    @FXML
    private Button loadBtn;
    @FXML
    private Button removeBtn;
    
    private final SequenceCollection sequenceCollection = App.getGlobalSequenceCollection();
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        updateListView();
        listView.getSelectionModel().selectedItemProperty().addListener((ov, oldValue, newValue) -> {
            if(newValue != null){
                textArea.setText(newValue.getRawSequence());
            }else{
                textArea.clear();
            }
        });
    }

    @FXML
    /**
     * Switch to the home scene
     */
    private void switchToHome(ActionEvent event) throws IOException{
        App.setRoot("home");
    }
    
    @FXML
    /**
     * Switch to the home scene
     */
    private void switchToAnalyze(ActionEvent event) throws IOException{
        App.setRoot("analyze");
    }
    
    @FXML
    /**
     * Switch to the home scene
     */
    private void switchToResults(ActionEvent event) throws IOException{
        App.setRoot("results");
    }

    @FXML
    /**
     * Change the load button's style
     */
    private void changeLoadBtnColor(MouseEvent event) {
        loadBtn.setStyle("-fx-background-color: #002aff");
    }

    @FXML
    /**
     * Change back the load button's style
     */
    private void changeLoadBtnColorBack(MouseEvent event) {
        loadBtn.setStyle("-fx-background-color: #002070");
    }
    

    @FXML
    /**
     * Change the remove button's style
     */
    private void changeRemoveBtnColor(MouseEvent event) {
        removeBtn.setStyle("-fx-background-color: #002aff");
    }

    @FXML
    /**
     * Change back the remove button's style
     */
    private void changeRemoveBtnColorBack(MouseEvent event) {
        removeBtn.setStyle("-fx-background-color: #002070");
    }

    @FXML
    /**
     * Load the sequence from a selected file on the computer
     */
    private void loadSequenceFromFile(ActionEvent event) {
        
        //FileChooser setup so that the user can select a file containing a DNA sequence
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Load DNA File");
        
        //All the accepted DNA sequence file formats
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Every supported formats", "*.txt", "*.rna", "*.fasta", "*.fastq", "*.gb"),
                new FileChooser.ExtensionFilter("File(*.txt)", "*.txt"),
                new FileChooser.ExtensionFilter("File(*.rna)", "*.rna"),
                new FileChooser.ExtensionFilter("File(*.fasta)", "*.fasta"),
                new FileChooser.ExtensionFilter("File(*.fastq)", "*.fastq"),
                new FileChooser.ExtensionFilter("File(*.gb)", "*.gb")
        );
        
        //Get valid file location and then load the file into the listview
        try{
            File selectedFile = fileChooser.showOpenDialog(loadBtn.getScene().getWindow());
            if(selectedFile != null){
                sequenceCollection.loadFile(selectedFile.toPath());
                updateListView();
            }
        }catch(Exception e){
            
            //If the player loads a file with an id that's the same as another file's id, then an alert shows
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("ERROR !");
            alert.setHeaderText(null);
            alert.setContentText("You cannot choose a file with an id that's the same as a already loaded file with that same id. " + 
                                    "The program couldn't load this file."); 
            alert.showAndWait();
        }
    }

    @FXML
    /**
     * Remove the selected sequence from the listview
     */
    private void removeSequence(ActionEvent event) {
        DNASequence selectedSequence = listView.getSelectionModel().getSelectedItem();
        if(selectedSequence != null){
            sequenceCollection.remove(selectedSequence.getId());
            updateListView();
        }
    }

    /**
     * Update the internal sequence collection
     */
    private void updateListView(){
        listView.getItems().setAll(sequenceCollection.all());
    }

}
