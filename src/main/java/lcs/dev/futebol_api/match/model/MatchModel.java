package lcs.dev.futebol_api.match.model;

import jakarta.persistence.*;
import lcs.dev.futebol_api.team.model.TeamModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@AllArgsConstructor // generates constructor with all fields (used by the mapper)
@NoArgsConstructor // generates empty constructor (required for JSON deserialization)
@Data // generates getters, setters, equals, hashCode and toString
@Entity // marks this class as a JPA entity (maps to a database table)
@Table(name = "tb_match") // defines the table name in the database
public class MatchModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "homeTeamId")
    private TeamModel homeTeam;

    @ManyToOne
    @JoinColumn(name = "awayTeamId")
    private TeamModel awayTeam;

    private LocalDateTime matchDate;

    private Integer homeScore;

    private Integer awayScore;
}