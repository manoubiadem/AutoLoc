package tn.esprit.autoloc.web.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import tn.esprit.autoloc.domain.Agence;

import java.util.List;

/** Cet endpoint ajoute uniquement de nouveaux employes a l'agence designee par l'URL. */
@JsonIgnoreProperties(ignoreUnknown = true)
public record AgenceAvecEmployesRequest(
        @jakarta.validation.constraints.NotBlank(message = "nom obligatoire") @jakarta.validation.constraints.Size(max = 255, message = "nom : 255 caracteres maximum") String nom, @jakarta.validation.constraints.NotBlank(message = "ville obligatoire") @jakarta.validation.constraints.Size(max = 255, message = "ville : 255 caracteres maximum") String ville, @jakarta.validation.constraints.NotBlank(message = "adresse obligatoire") @jakarta.validation.constraints.Size(max = 255, message = "adresse : 255 caracteres maximum") String adresse, @jakarta.validation.constraints.NotBlank(message = "telephone obligatoire") @jakarta.validation.constraints.Size(max = 255, message = "telephone : 255 caracteres maximum") String telephone,
        List<@jakarta.validation.Valid EmployeRequest> employes) {

    public Agence toEntity() {
        Agence agence = new AgenceRequest(nom, ville, adresse, telephone).toEntity();
        if (employes != null) {
            agence.setEmployes(employes.stream().map(EmployeRequest::toEntity).toList());
        }
        return agence;
    }
}
