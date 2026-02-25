package diya.panierclient.DAO;

import diya.panierclient.Config.FactoryJPA;
import diya.panierclient.Models.Panier;
import jakarta.persistence.EntityManager;
import org.hibernate.mapping.List;

public class PanierDAO {
    public void ajoutPanier(Panier p){
        EntityManager em = FactoryJPA.getManager();
        em.getTransaction().begin();

        //on va ajouter la persistence ; on demarre la transaction parce le JPA se base sur la gestion des transaction pour assurer la ocherence
        em.persist(p); // la categorie sera persisté dans la base de donnée

        em.getTransaction().commit(); //autorise a manager d'effectuer le persist ave commit
    }

}
