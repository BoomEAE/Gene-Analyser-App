module com.mycompany.geneanalyzer {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;

   // opens com.mycompany.geneanalyzer to javafx.fxml;
    opens com.mycompany.geneanalyzer;
    opens dataClasses;
    
    exports com.mycompany.geneanalyzer;
    exports dataClasses;
}
