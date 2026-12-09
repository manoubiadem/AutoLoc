package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.domain.Contrat;

public interface IContratRepository extends JpaRepository<Contrat, Long> {

 @org.springframework.data.jpa.repository.Query("SELECT c FROM Contrat c WHERE EXTRACT(YEAR FROM c.dateSignature) = EXTRACT(YEAR FROM CURRENT_DATE)")
 java.util.List<Contrat> anneeEnCours();

}