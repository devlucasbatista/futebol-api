package lcs.dev.futebol_api.player.model;

import jakarta.persistence.*;
import lcs.dev.futebol_api.team.model.TeamModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor // generates constructor with all fields (used by the mapper)
@NoArgsConstructor // generates empty constructor (required for JSON deserialization)
@Data // generates getters, setters, equals, hashCode and toString
@Entity // marks this class as a JPA entity (maps to a database table)
@Table(name = "tb_player") // defines the table name in the database
public class PlayerModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String position;

    private Integer jerseyNumber;

    @ManyToOne
    @JoinColumn(name = "teamId")
    private TeamModel team;
}
