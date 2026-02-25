package diya.panierclient.DAO;

import diya.panierclient.Config.FactoryJPA;
import diya.panierclient.Models.Panier;
import diya.panierclient.Models.Produit;
import jakarta.persistence.EntityManager;
import org.hibernate.mapping.List;

public class ProduitDAO {
    public void ajoutProduit(Produit pr){
        EntityManager em = FactoryJPA.getManager();
        em.getTransaction().begin();

        //on va ajouter la persistence ; on demarre la transaction parce le JPA se base sur la gestion des transaction pour assurer la ocherence
        em.persist(pr); // la categorie sera persisté dans la base de donnée

        em.getTransaction().commit(); //autorise a manager d'effectuer le persist ave commit
    }

    public List<Produit> getProduit(){
        EntityManager em = FactoryJPA.getManager();
        try {
            return em.createQuery("from Produit", Produit.class).getResultList();
        } finally {
            em.close();
        }
    }

    public void modifierProduit(Produit pr){
        EntityManager em = FactoryJPA.getManager();
        em.getTransaction().begin();

        //on va ajouter la persistence ; on demarre la transaction parce le JPA se base sur la gestion des transaction pour assurer la ocherence
        em.persist(pr); // la categorie sera persisté dans la base de donnée

        em.getTransaction().commit(); //autorise a manager d'effectuer le persist ave commit
    }

    public void supprimerProduit(Produit pr){
        EntityManager em = FactoryJPA.getManager();
        em.getTransaction().begin();

        //on va ajouter la persistence ; on demarre la transaction parce le JPA se base sur la gestion des transaction pour assurer la ocherence
        em.persist(pr); // la categorie sera persisté dans la base de donnée

        em.getTransaction().commit(); //autorise a manager d'effectuer le persist ave commit
    }


}
