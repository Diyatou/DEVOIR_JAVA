package diya.panierclient.Config;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class FactoryJPA {
        private static EntityManagerFactory emf;
        private FactoryJPA(){}
        public static EntityManagerFactory getEmf(){
            if(emf==null) emf = Persistence.createEntityManagerFactory("PanierClient");
            return emf;

        }
        public static EntityManager getManager(){
            return getEmf().createEntityManager();
        }
}

