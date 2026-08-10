package lcs.dev.futebol_api.match.repository;

import lcs.dev.futebol_api.match.model.MatchModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;


// Repository: provides basic CRUD operations for MatchModel (via Spring Data JPA)
public interface MatchRepository extends JpaRepository<MatchModel, Long> {


    // Query Method: finds all matches (home or away) for a given team
    @Query("""
        SELECT m
        FROM MatchModel m
        WHERE m.homeTeam.id = :teamId OR m.awayTeam.id = :teamId
""")
    List<MatchModel> findByTeamId(@Param("teamId") Long teamId);

    @Query("""
        SELECT m
        FROM MatchModel m
        JOIN FETCH m.homeTeam
        JOIN FETCH m.awayTeam
""")
    List<MatchModel> findAllWithTeams();
}
