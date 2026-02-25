package diya.panierclient.Controller;

import diya.panierclient.DAO.LignePanierDAO;
import diya.panierclient.DAO.PanierDAO;
import diya.panierclient.Models.Panier;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class LignePanierController {


    @FXML
    private TextField NomComp;


    private final LignePanierDAO dao = new LignePanierDAO();

    @FXML
    protected void ajoutLignePanier() {
        Panier p = new Panier();
        p.setNomComplet(NomComp.getText());
        dao.ajoutPanier(p);


    }
}
