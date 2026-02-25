package diya.panierclient.Models;

import eu.hansolo.toolbox.time.DateTimes;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Produit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idPro;
    private String Libelle ;
    private String Quantite ;
    private int PrixUnit ;
    private DateTimes DatePeremption;
}
