package lcs.dev.futebol_api.team.mapper;

import lcs.dev.futebol_api.team.dto.TeamDTO;
import lcs.dev.futebol_api.team.model.TeamModel;
import org.springframework.stereotype.Component;


// Mapper: converts between TeamModel (database entity) and TeamDTO (API data transfer)
@Component
public class TeamMapper {

    public TeamDTO toDTO(TeamModel model) {

        return new TeamDTO(
                model.getId(),
                model.getNameTeam(),
                model.getCity(),
                model.getFoundationYear(),
                model.getStadium(),
                model.getMatchesPlayed()
        );
    }

    public TeamModel toModel(TeamDTO dto) {
        return new TeamModel(
                dto.getId(),
                dto.getNameTeam(),
                dto.getCity(),
                dto.getFoundationYear(),
                dto.getStadium(),
                dto.getMatchesPlayed()
        );
    }
}
