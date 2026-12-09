package tn.esprit.autoloc.web.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import tn.esprit.autoloc.domain.Agence;

/** Informations modifiables ; identifiant, effectif et associations restent au serveur. */
@JsonIgnoreProperties(ignoreUnknown = true)
public record AgenceRequest(@jakarta.validation.constraints.NotBlank(message = "nom obligatoire") @jakarta.validation.constraints.Size(max = 255, message = "nom : 255 caracteres maximum") String nom, @jakarta.validation.constraints.NotBlank(message = "ville obligatoire") @jakarta.validation.constraints.Size(max = 255, message = "ville : 255 caracteres maximum") String ville, @jakarta.validation.constraints.NotBlank(message = "adresse obligatoire") @jakarta.validation.constraints.Size(max = 255, message = "adresse : 255 caracteres maximum") String adresse, @jakarta.validation.constraints.NotBlank(message = "telephone obligatoire") @jakarta.validation.constraints.Size(max = 255, message = "telephone : 255 caracteres maximum") String telephone) {

    public Agence toEntity() {
        Agence agence = new Agence();
        agence.setNom(nom);
        agence.setVille(ville);
        agence.setAdresse(adresse);
        agence.setTelephone(telephone);
        return agence;
    }
}
