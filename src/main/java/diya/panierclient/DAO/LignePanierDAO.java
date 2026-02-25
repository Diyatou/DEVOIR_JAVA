package diya.panierclient.DAO;


import diya.panierclient.Config.FactoryJPA;
import diya.panierclient.Models.Panier;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityManager;
import lombok.Data;

public class LignePanierDAO {
    public void ajoutLignePanier(Panier p){
        EntityManager em = FactoryJPA.getManager();
        em.getTransaction().begin();

        //on va ajouter la persistence ; on demarre la transaction parce le JPA se base sur la gestion des transaction pour assurer la ocherence
        em.persist(p); //  persisté dans la base de donnée

        em.getTransaction().commit(); //autorise a manager d'effectuer le persist ave commit
    }
}
