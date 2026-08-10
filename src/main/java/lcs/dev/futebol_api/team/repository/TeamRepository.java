package lcs.dev.futebol_api.team.repository;

import lcs.dev.futebol_api.team.dto.TeamSummary;
import lcs.dev.futebol_api.team.model.TeamModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

// Repository: provides basic CRUD operations for TeamModel (via Spring Data JPA)
public interface TeamRepository extends JpaRepository<TeamModel, Long> {

    // Query Method: finds all teams located in a given city
    List<TeamModel> findByCityIgnoreCase(String city);

    // Projection: returns only id and nameTeam for all teams (lightweight, e.g. for dropdowns)
    List<TeamSummary> findAllProjectedBy();
}
