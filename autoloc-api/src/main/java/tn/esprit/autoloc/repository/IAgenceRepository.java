package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.domain.Agence;

public interface IAgenceRepository extends JpaRepository<Agence, Long> {

 java.util.List<Agence> findByNom(String nom);
 java.util.List<Agence> findByAdresseContaining(String adresse);
 @org.springframework.data.jpa.repository.Query("SELECT NEW tn.esprit.autoloc.repository.dto.AgenceVehiculesDto(a.idAgence, a.nom, COUNT(v)) FROM Agence a LEFT JOIN a.vehicules v GROUP BY a.idAgence, a.nom")
 java.util.List<tn.esprit.autoloc.repository.dto.AgenceVehiculesDto> compterVehicules();

}