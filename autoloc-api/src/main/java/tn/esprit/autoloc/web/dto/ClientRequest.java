package tn.esprit.autoloc.web.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import tn.esprit.autoloc.domain.Client;

/** Writable client details; registration date and reservations remain server-owned. */
@JsonIgnoreProperties(ignoreUnknown = true)
public record ClientRequest(@jakarta.validation.constraints.Size(max = 255, message = "nom : 255 caracteres maximum") String nom, @jakarta.validation.constraints.Size(max = 255, message = "prenom : 255 caracteres maximum") String prenom, @jakarta.validation.constraints.Size(max = 255, message = "email : 255 caracteres maximum") String email,
                            @jakarta.validation.constraints.Size(max = 255, message = "telephone : 255 caracteres maximum") String telephone, @jakarta.validation.constraints.Size(max = 255, message = "numPermis : 255 caracteres maximum") String numPermis) {

    public Client toEntity() {
        Client client = new Client();
        client.setNom(nom);
        client.setPrenom(prenom);
        client.setEmail(email);
        client.setTelephone(telephone);
        client.setNumPermis(numPermis);
        return client;
    }
}
