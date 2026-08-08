package lcs.dev.futebol_api.player.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor // generates constructor with all fields (used by the mapper)
@NoArgsConstructor // generates empty constructor (required for JSON deserialization)
@Data // generates getters, setters, equals, hashCode and toString
public class PlayerDTO {

    private Long id;

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Position is required")
    private String position;

    @NotNull(message = "Jersey number is required")
    @Positive(message = "Jersey number must be positive")
    private Integer jerseyNumber;

    private Long teamId;
}

