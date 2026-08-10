package lcs.dev.futebol_api.match.service;

import lcs.dev.futebol_api.exceptions.MatchNotFoundException;
import lcs.dev.futebol_api.exceptions.TeamNotFoundException;
import lcs.dev.futebol_api.match.dto.MatchDTO;
import lcs.dev.futebol_api.match.mapper.MatchMapper;
import lcs.dev.futebol_api.match.model.MatchModel;
import lcs.dev.futebol_api.match.repository.MatchRepository;
import lcs.dev.futebol_api.team.model.TeamModel;
import lcs.dev.futebol_api.team.repository.TeamRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MatchService {

    // Dependency injection
    private final MatchRepository matchRepository;
    private final MatchMapper matchMapper;
    private final TeamRepository teamRepository;

    public MatchService(MatchRepository matchRepository, MatchMapper matchMapper, TeamRepository teamRepository) {
        this.matchRepository = matchRepository;
        this.matchMapper = matchMapper;
        this.teamRepository = teamRepository;
    }

    // Create match
    public MatchDTO createMatch(MatchDTO matchDTO) {
        TeamModel homeTeam = teamRepository.findById(matchDTO.getHomeTeamId())
                .orElseThrow(() -> new TeamNotFoundException(matchDTO.getHomeTeamId()));
        TeamModel awayTeam = teamRepository.findById(matchDTO.getAwayTeamId())
                .orElseThrow(() -> new TeamNotFoundException(matchDTO.getAwayTeamId()));

        MatchModel matchModel = matchMapper.toModel(matchDTO, homeTeam, awayTeam);
        MatchModel savedMatch = matchRepository.save(matchModel);
        return matchMapper.toDTO(savedMatch);
    }

    // List matches
    public List<MatchDTO> listMatches() {
        List<MatchModel> matches = matchRepository.findAllWithTeams();
        return matches.stream()
                .map(matchMapper::toDTO)
                .toList();
    }

    // List matches by team (home or away)
    public List<MatchDTO> listMatchesByTeam(Long teamId) {
        List<MatchModel> matches = matchRepository.findByTeamId(teamId);
        return matches.stream()
                .map(matchMapper::toDTO)
                .toList();
    }

    // List match by ID
    public MatchDTO matchById(Long id) {
        MatchModel match = matchRepository.findById(id)
                .orElseThrow(() -> new MatchNotFoundException(id));
        return matchMapper.toDTO(match);
    }

    // Update match by ID
    public MatchDTO updateMatchById(Long id, MatchDTO matchDTO) {
        MatchModel updateMatch = matchRepository.findById(id)
                .orElseThrow(() -> new MatchNotFoundException(id));

        TeamModel homeTeam = teamRepository.findById(matchDTO.getHomeTeamId())
                .orElseThrow(() -> new TeamNotFoundException(matchDTO.getHomeTeamId()));
        TeamModel awayTeam = teamRepository.findById(matchDTO.getAwayTeamId())
                .orElseThrow(() -> new TeamNotFoundException(matchDTO.getAwayTeamId()));

        updateMatch.setHomeTeam(homeTeam);
        updateMatch.setAwayTeam(awayTeam);
        updateMatch.setMatchDate(matchDTO.getMatchDate());
        updateMatch.setHomeScore(matchDTO.getHomeScore());
        updateMatch.setAwayScore(matchDTO.getAwayScore());

        return matchMapper.toDTO(matchRepository.save(updateMatch));
    }

    // Delete match by ID
    public void deleteMatchById(Long id) {
        if (!matchRepository.existsById(id)) {
            throw new MatchNotFoundException(id);
        }
        matchRepository.deleteById(id);
    }

    // Register match result and update both teams' matchesPlayed counter
    @Transactional
    public MatchDTO registerMatchResult(Long matchId, Integer homeScore, Integer awayScore) {
        MatchModel match = matchRepository.findById(matchId)
                .orElseThrow(() -> new MatchNotFoundException(matchId));

        match.setHomeScore(homeScore);
        match.setAwayScore(awayScore);
        matchRepository.save(match);

        TeamModel homeTeam = match.getHomeTeam();
        homeTeam.setMatchesPlayed(
                homeTeam.getMatchesPlayed() != null ? homeTeam.getMatchesPlayed() + 1 : 1
        );
        teamRepository.save(homeTeam);

        TeamModel awayTeam = match.getAwayTeam();
        awayTeam.setMatchesPlayed(
                awayTeam.getMatchesPlayed() != null ? awayTeam.getMatchesPlayed() + 1 : 1
        );
        teamRepository.save(awayTeam);

        return matchMapper.toDTO(match);
    }
}