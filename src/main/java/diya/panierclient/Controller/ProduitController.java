package diya.panierclient.Controller;

import diya.panierclient.DAO.PanierDAO;
import diya.panierclient.DAO.ProduitDAO;
import diya.panierclient.Models.Panier;
import diya.panierclient.Models.Produit;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class ProduitController {

        @FXML
        private TextField Lib ,DatePr, Qte, PrU;

        private final ProduitDAO dao = new ProduitDAO();

        @FXML
        protected void ajoutProduit(){
            Produit pr = new Produit();
            pr.setLibelle(Lib.getText());
            pr.setQuantite(Qte.getText());
            pr.setPrixUnit(PrU.getText());
            pr.setDatePeremption(DatePr.getText());
            dao.ajoutProduit(pr);


        }


        @FXML
        protected void modifierProduit(){
            Produit pr = new Produit();
            pr.setLibelle(Lib.getText());
            pr.setQuantite(Qte.getText());
            pr.setPrixUnit(PrU.getText());
            pr.setDatePeremption(DatePr.getText());
            dao.modifierProduit(pr);
        }


@FXML
    protected void supprimerProduit(){
    Produit pr = new Produit();
    pr.setLibelle(Lib.getText());
    pr.setQuantite(Qte.getText());
    pr.setPrixUnit(PrU.getText());
    pr.setDatePeremption(DatePr.getText());
    dao.supprimerProduit(pr);
}
}
