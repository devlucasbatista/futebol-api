package lcs.dev.futebol_api.match.mapper;

import lcs.dev.futebol_api.match.dto.MatchDTO;
import lcs.dev.futebol_api.match.model.MatchModel;
import lcs.dev.futebol_api.team.model.TeamModel;
import org.springframework.stereotype.Component;

// Mapper: converts between MatchModel (database entity) and MatchDTO (API data transfer)
@Component
public class MatchMapper {

    public MatchDTO toDTO(MatchModel model) {
        return new MatchDTO(
                model.getId(),
                model.getHomeTeam().getId(),
                model.getAwayTeam().getId(),
                model.getMatchDate(),
                model.getHomeScore(),
                model.getAwayScore()
        );
    }

    public MatchModel toModel(MatchDTO dto, TeamModel homeTeam, TeamModel awayTeam) {
        return new MatchModel(
                dto.getId(),
                homeTeam,
                awayTeam,
                dto.getMatchDate(),
                dto.getHomeScore(),
                dto.getAwayScore()
        );
    }
}
