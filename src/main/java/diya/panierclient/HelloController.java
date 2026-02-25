package diya.panierclient;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;

public class HelloController {
    @FXML
    private Label welcomeText;

    @FXML
    private StackPane stackPane;

    @FXML
    protected void onHelloButtonClick()
    {
        welcomeText.setText("Welcome to JavaFX Application!");
    }

    @FXML
    protected void afficheAjoutPanier(){
        Navigation.loadView("ajoutPanier.fxml", stackPane);
    }

    @FXML
    protected void afficherAjoutProduit(){
        Navigation.loadView("ajoutProd.fxml", stackPane);
    }

    @FXML
    protected void afficherListeProduit(){
        Navigation.loadView("listProd.fxml",stackPane);
    }

    @FXML
    protected void afficherAjoutLignePanier(){
        Navigation.loadView("listProd.fxml",stackPane);
    }

    @FXML
    protected void afficherListeLignePanier(){
        Navigation.loadView("listProd.fxml",stackPane);
    }


}