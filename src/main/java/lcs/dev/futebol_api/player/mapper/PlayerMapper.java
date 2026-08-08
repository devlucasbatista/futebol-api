package lcs.dev.futebol_api.player.mapper;

import lcs.dev.futebol_api.player.dto.PlayerDTO;
import lcs.dev.futebol_api.player.model.PlayerModel;
import lcs.dev.futebol_api.team.model.TeamModel;
import org.springframework.stereotype.Component;

// Mapper: converts between PlayerModel (database entity) and PlayerDTO (API data transfer)
@Component
public class PlayerMapper {

    public PlayerDTO toDTO(PlayerModel model) {
        Long teamId = model.getTeam() != null ? model.getTeam().getId() : null;
        return new PlayerDTO(
                model.getId(),
                model.getName(),
                model.getPosition(),
                model.getJerseyNumber(),
                teamId
        );
    }
    public PlayerModel toModel(PlayerDTO dto, TeamModel team) {
        return new PlayerModel(
                dto.getId(),
                dto.getName(),
                dto.getPosition(),
                dto.getJerseyNumber(),
                team
        );
    }
}
