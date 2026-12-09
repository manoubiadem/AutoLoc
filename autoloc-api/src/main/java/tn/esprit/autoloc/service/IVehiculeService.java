
package tn.esprit.autoloc.service;

import tn.esprit.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.domain.Vehicule;

public interface IVehiculeService
        extends IGenericService<Vehicule, Long> {

    double calculTarif(
            Vehicule vehicule,
            int nbJours,
            VehiculeOffre offre
    );

    void desaffecterAgence(Long idVehicule);

    void affecterAgence(Long idVehicule, Long idAgence);
    void affecterEquipement(Long idVehicule, Long idEquipement);
java.util.List<Vehicule> rechercherTarif(java.math.BigDecimal tarif);
Vehicule rechercherImmatriculation(String immatriculation);
java.util.List<Vehicule> rechercherEffectif(int effectif);
java.util.List<String> listerMarques();
java.util.List<Vehicule> auDessusMoyenne();
Vehicule ajouterParDefaut();
}
