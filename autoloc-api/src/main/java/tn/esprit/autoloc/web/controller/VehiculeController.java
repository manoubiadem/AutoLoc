
package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.IVehiculeService;
import tn.esprit.autoloc.web.dto.VehiculeRequest;

import java.util.List;



@Tag(name = "Vehicules", description = "Gestion des véhicules")
@RestController
@RequestMapping("/vehicules")
@RequiredArgsConstructor
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    @Operation(summary = "Lister les véhicules")
    @GetMapping
    public List<Vehicule> findAll() {



        return vehiculeService.findAll();
    }

    @Operation(summary = "Consulter un véhicule")
    @GetMapping("/{id}")
    public Vehicule findById(@PathVariable Long id) {
        return vehiculeService.findById(id);
    }

    @Operation(summary = "Ajouter un véhicule")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Vehicule create(@jakarta.validation.Valid @RequestBody VehiculeRequest request) {
        return vehiculeService.create(request.toEntity());
    }

    @Operation(summary = "Modifier un véhicule")
    @PutMapping("/{id}")
    public Vehicule update(
            @PathVariable Long id,
            @jakarta.validation.Valid @RequestBody VehiculeRequest request) {

        return vehiculeService.update(id, request.toEntity());
    }

    @Operation(summary = "Supprimer un véhicule")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        vehiculeService.deleteById(id);
    }

    @Operation(summary = "Désaffecter une agence d'un véhicule")
    @PutMapping("/{id}/desaffecter-agence")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void desaffecterAgence(@PathVariable Long id) {
        vehiculeService.desaffecterAgence(id);
    }

    @Operation(summary = "Affecter une agence à un véhicule")
    @PutMapping("/{idVehicule}/affecter-agence/{idAgence}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void affecterAgence(
            @PathVariable Long idVehicule,
            @PathVariable Long idAgence) {

        vehiculeService.affecterAgence(idVehicule, idAgence);
    }

    @PutMapping("/{idVehicule}/affecter-equipement/{idEquipement}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void affecterEquipement(
            @PathVariable Long idVehicule,
            @PathVariable Long idEquipement) {

        vehiculeService.affecterEquipement(
                idVehicule,
                idEquipement
        );
    }
@GetMapping("/par-tarif") public java.util.List<Vehicule> rechercherTarif(@org.springframework.web.bind.annotation.RequestParam java.math.BigDecimal tarif) { return vehiculeService.rechercherTarif(tarif); }
@GetMapping("/par-immatriculation") public Vehicule rechercherImmatriculation(@org.springframework.web.bind.annotation.RequestParam String immatriculation) { return vehiculeService.rechercherImmatriculation(immatriculation); }
@GetMapping("/par-effectif") public java.util.List<Vehicule> rechercherEffectif(@org.springframework.web.bind.annotation.RequestParam int effectif) { return vehiculeService.rechercherEffectif(effectif); }
@GetMapping("/marques") public java.util.List<String> listerMarques() { return vehiculeService.listerMarques(); }
@GetMapping("/au-dessus-moyenne") public java.util.List<Vehicule> auDessusMoyenne() { return vehiculeService.auDessusMoyenne(); }
@PostMapping("/par-defaut") public Vehicule ajouterParDefaut() { return vehiculeService.ajouterParDefaut(); }

    @PostMapping("/getByTarifJournalier")
    public List<Vehicule> getByTarifJournalier(
            @org.springframework.web.bind.annotation.RequestParam("tarifJournalier") java.math.BigDecimal tarifJournalier) {
        return rechercherTarif(tarifJournalier);
    }

    @PostMapping("/getByImmatriculation")
    public Vehicule getByImmatriculation(
            @org.springframework.web.bind.annotation.RequestParam("immatriculation") String immatriculation) {
        return rechercherImmatriculation(immatriculation);
    }
}
