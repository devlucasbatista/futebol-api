package lcs.dev.futebol_api.team.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor // generates constructor with all fields (used by the mapper)
@NoArgsConstructor // generates empty constructor (required for JSON deserialization)
@Data // generates getters, setters, equals, hashCode and toString
@Entity // marks this class as a JPA entity (maps to a database table)
@Table(name = "tb_team") // defines the table name in the database
public class TeamModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nameTeam;

    private String city;

    private Integer foundationYear;

    private String stadium;

    private Integer matchesPlayed;
}
