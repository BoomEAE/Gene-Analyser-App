package com.mycompany.geneanalyzer;

import dataClasses.SequenceCollection;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;


//Github repo link: https://github.com/BoomEAE/Gene-Analyser-App.git

/**
 * JavaFX App
 * @author GeneAnalyzer
 */
public class App extends Application {

    private static Scene scene;
    private static final SequenceCollection globalSequenceCollection = new SequenceCollection();

    @Override
    public void start(Stage stage) throws IOException {
        scene = new Scene(loadFXML("home"), 640, 480);
        stage.setScene(scene);
        stage.setTitle("GeneAnalyze");
        stage.show();
    }

    /**
     * Set the scene's root
     * @param fxml The fxml file name without the .fxml at the end (the targeted file)
     * @throws IOException 
     */
    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    /**
     * Load the targeted FXML file
     * @param fxml The fxml file name without the .fxml at the end (the targeted file)
     * @return The loaded file itself
     * @throws IOException 
     */
    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }
    
    /**
     * Get the sequence collection that is used throughout the instance's duration
     * @return The sequence collection used in every scene, in the same instance of the program (global)
     */
    public static SequenceCollection getGlobalSequenceCollection(){
        return globalSequenceCollection;
    }

}