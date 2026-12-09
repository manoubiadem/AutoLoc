package tn.esprit.autoloc.web.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import tn.esprit.autoloc.domain.Equipement;

@JsonIgnoreProperties(ignoreUnknown = true)
public record EquipementRequest(@jakarta.validation.constraints.Size(max = 255, message = "libelle : 255 caracteres maximum") String libelle) {

    public Equipement toEntity() {
        Equipement equipement = new Equipement();
        equipement.setLibelle(libelle);
        return equipement;
    }
}
