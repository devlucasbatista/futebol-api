package lcs.dev.futebol_api.player.repository;


import lcs.dev.futebol_api.player.model.PlayerModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

// Repository: provides basic CRUD operations for PlayerModel (via Spring Data JPA)
public interface PlayerRepository extends JpaRepository<PlayerModel, Long> {

    @Query("""
        SELECT p
        FROM PlayerModel p
        WHERE UPPER(p.position) = UPPER(:position)
""")
    List<PlayerModel> findByPosition(@Param("position") String position);


    @Query("""
        SELECT p
        FROM PlayerModel p
        JOIN FETCH p.team
""")
    List<PlayerModel> findAllWithTeam();

}