package lcs.dev.futebol_api.team.dto;


import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor // generates constructor with all fields (used by the mapper)
@NoArgsConstructor // generates empty constructor (required for JSON deserialization)
@Data // generates getters, setters, equals, hashCode and toString
public class TeamDTO {

    private Long id;

    @NotBlank(message = "Team name is required")
    private String nameTeam;

    @NotBlank(message = "team's city is required")
    private String city;

    @NotNull(message = "Foundation year is required")
    @Max(value = 2026, message = "Foundation year cannot be in the future")
    private Integer foundationYear;

    private String stadium;

    private Integer matchesPlayed;
}
