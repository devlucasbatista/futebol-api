package lcs.dev.futebol_api.player.service;

import lcs.dev.futebol_api.exceptions.PlayerNotFoundException;
import lcs.dev.futebol_api.exceptions.TeamNotFoundException;
import lcs.dev.futebol_api.player.dto.PlayerDTO;
import lcs.dev.futebol_api.player.mapper.PlayerMapper;
import lcs.dev.futebol_api.player.model.PlayerModel;
import lcs.dev.futebol_api.player.repository.PlayerRepository;
import lcs.dev.futebol_api.team.model.TeamModel;
import lcs.dev.futebol_api.team.repository.TeamRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlayerService {

    // Dependcy Injection
    private final PlayerRepository playerRepository;
    private final PlayerMapper playerMapper;
    private final TeamRepository teamRepository;

    public PlayerService(PlayerRepository playerRepository, PlayerMapper playerMapper, TeamRepository teamRepository) {
        this.playerRepository = playerRepository;
        this.playerMapper = playerMapper;
        this.teamRepository = teamRepository;
    }
    // Create player
    public PlayerDTO createPlayer(PlayerDTO playerDTO) {
        TeamModel team = null;
        if (playerDTO.getTeamId() != null) {
            team = teamRepository.findById(playerDTO.getTeamId())
                    .orElseThrow(() -> new TeamNotFoundException(playerDTO.getTeamId()));
        }
        PlayerModel create = playerMapper.toModel(playerDTO, team);
        PlayerModel player = playerRepository.save(create);
        return playerMapper.toDTO(player);
    }
    // List player
    public List<PlayerDTO> listPlayers() {
        List<PlayerModel> players = playerRepository.findAllWithTeam();
        return players.stream()
                .map(playerMapper::toDTO)
                .toList();
    }

    // List player by position
    public List<PlayerDTO> listPlayersByPosition(String position) {
        List<PlayerModel> playerByPosition = playerRepository.findByPosition(position);
        return playerByPosition.stream()
                .map(playerMapper::toDTO)
                .toList();
    }

    // List player by ID
    public PlayerDTO playerById(Long id) {
        PlayerModel playerById = playerRepository.findById(id)
                .orElseThrow(() -> new PlayerNotFoundException(id));
        return  playerMapper.toDTO(playerById);
    }

    // Update player by ID
    public PlayerDTO updatePlayerById(Long id, PlayerDTO playerDTO) {
        PlayerModel updatePlayer = playerRepository.findById(id)
                .orElseThrow(() -> new PlayerNotFoundException(id));

        TeamModel team = null;
        if (playerDTO.getTeamId() != null) {
            team = teamRepository.findById(playerDTO.getTeamId())
                    .orElseThrow(() -> new TeamNotFoundException(playerDTO.getTeamId()));
        }
        updatePlayer.setName(playerDTO.getName());
        updatePlayer.setPosition(playerDTO.getPosition());
        updatePlayer.setJerseyNumber(playerDTO.getJerseyNumber());
        updatePlayer.setTeam(team);

        return playerMapper.toDTO(playerRepository.save(updatePlayer));
    }

    // Delete player by ID
    public void deletePlayerById(Long id) {
        if (!playerRepository.existsById(id)) {
            throw new PlayerNotFoundException(id);
        }
        playerRepository.deleteById(id);
    }

}
