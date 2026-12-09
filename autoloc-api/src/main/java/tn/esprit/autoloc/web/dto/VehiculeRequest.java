package tn.esprit.autoloc.web.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;

/** Associations are managed through the dedicated vehicle assignment endpoints. */
@JsonIgnoreProperties(ignoreUnknown = true)
public record VehiculeRequest(@jakarta.validation.constraints.NotBlank(message = "immatriculation obligatoire") @jakarta.validation.constraints.Size(max = 20, message = "immatriculation trop long") String immatriculation, @jakarta.validation.constraints.NotBlank(message = "marque obligatoire") @jakarta.validation.constraints.Size(max = 50, message = "marque trop long") String marque, @jakarta.validation.constraints.NotBlank(message = "modele obligatoire") @jakarta.validation.constraints.Size(max = 50, message = "modele trop long") String modele,
                              @jakarta.validation.constraints.NotNull(message = "categorie obligatoire") CategorieVehicule categorie, @jakarta.validation.constraints.NotNull(message = "tarifJournalier obligatoire") @jakarta.validation.constraints.Digits(integer = 8, fraction = 2, message = "Tarif : 8 chiffres entiers et 2 decimales maximum") BigDecimal tarifJournalier,
                              @jakarta.validation.constraints.NotNull(message = "statut obligatoire") StatutVehicule statut) {

    public Vehicule toEntity() {
        Vehicule vehicule = new Vehicule();
        vehicule.setImmatriculation(immatriculation);
        vehicule.setMarque(marque);
        vehicule.setModele(modele);
        vehicule.setCategorie(categorie);
        vehicule.setTarifJournalier(tarifJournalier);
        vehicule.setStatut(statut);
        return vehicule;
    }
}
