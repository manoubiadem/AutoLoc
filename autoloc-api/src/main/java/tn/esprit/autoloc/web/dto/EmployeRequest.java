package tn.esprit.autoloc.web.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import tn.esprit.autoloc.domain.Employe;

/** The role is a business job description, not an authentication authority. */
@JsonIgnoreProperties(ignoreUnknown = true)
public record EmployeRequest(@jakarta.validation.constraints.Size(max = 255, message = "nom : 255 caracteres maximum") String nom, @jakarta.validation.constraints.Size(max = 255, message = "prenom : 255 caracteres maximum") String prenom, @jakarta.validation.constraints.Size(max = 255, message = "role : 255 caracteres maximum") String role) {

    public Employe toEntity() {
        Employe employe = new Employe();
        employe.setNom(nom);
        employe.setPrenom(prenom);
        employe.setRole(role);
        return employe;
    }
}
