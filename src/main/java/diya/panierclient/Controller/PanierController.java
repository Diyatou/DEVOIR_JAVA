package diya.panierclient.Controller;

import diya.panierclient.DAO.PanierDAO;
import diya.panierclient.Models.Panier;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class PanierController {

        @FXML
        private TextField NomComp;


        private final PanierDAO dao = new PanierDAO();

        @FXML
        protected void ajoutPanier() {
            Panier p = new Panier();
            p.setNomComplet(NomComp.getText());
            dao.ajoutPanier(p);


        }

}
