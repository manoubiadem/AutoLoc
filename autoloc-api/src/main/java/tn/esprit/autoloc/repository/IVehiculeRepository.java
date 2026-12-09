package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.domain.Vehicule;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {

 java.util.List<Vehicule> findByTarifJournalierGreaterThanEqualOrderByTarifJournalierDesc(java.math.BigDecimal tarif);
 @org.springframework.data.jpa.repository.Query("SELECT v FROM Vehicule v WHERE v.immatriculation = :immatriculation")
 java.util.Optional<Vehicule> rechercherImmatriculation(@org.springframework.data.repository.query.Param("immatriculation") String immatriculation);
 @org.springframework.data.jpa.repository.Query("SELECT v FROM Vehicule v WHERE v.agence.effectif >= :effectif")
 java.util.List<Vehicule> rechercherEffectif(@org.springframework.data.repository.query.Param("effectif") int effectif);
 @org.springframework.data.jpa.repository.Query("SELECT DISTINCT v.marque FROM Vehicule v")
 java.util.List<String> listerMarques();
 @org.springframework.data.jpa.repository.Query("SELECT v FROM Vehicule v WHERE v.tarifJournalier > (SELECT AVG(v2.tarifJournalier) FROM Vehicule v2) ORDER BY v.tarifJournalier DESC")
 java.util.List<Vehicule> auDessusMoyenne();

}