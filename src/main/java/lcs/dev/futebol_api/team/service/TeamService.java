package lcs.dev.futebol_api.team.service;

import lcs.dev.futebol_api.exceptions.TeamNotFoundException;
import lcs.dev.futebol_api.team.dto.TeamDTO;
import lcs.dev.futebol_api.team.dto.TeamSummary;
import lcs.dev.futebol_api.team.mapper.TeamMapper;
import lcs.dev.futebol_api.team.model.TeamModel;
import lcs.dev.futebol_api.team.repository.TeamRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeamService {


    // Dependency injection
    private final TeamRepository teamRepository;
    private final TeamMapper teamMapper;

    public TeamService(TeamRepository teamRepository, TeamMapper teamMapper) {
        this.teamRepository = teamRepository;
        this.teamMapper = teamMapper;
    }

    // Create team
    public TeamDTO createTeam(TeamDTO teamDTO) {
        TeamModel toCreate = teamMapper.toModel(teamDTO);
        TeamModel create = teamRepository.save(toCreate);
        return teamMapper.toDTO(create);
    }

    // List team
    public List<TeamDTO> listTeams() {
        List<TeamModel> teamsList = teamRepository.findAll();
        return teamsList.stream()
                .map(teamMapper::toDTO)
                .toList();
    }

    // List teams summary (projection with only id and nameTeam)
    public List<TeamSummary> listTeamsSummary() {
        return teamRepository.findAllProjectedBy();
    }

    // List team by City
    public List<TeamDTO> listTeamsByCity(String city) {
        List<TeamModel> teamsByCity = teamRepository.findByCityIgnoreCase(city);
        return teamsByCity.stream()
                .map(teamMapper::toDTO)
                .toList();
    }

    // List teams paginated
    public Page<TeamDTO> listTeamsPaginated(Pageable pageable) {
        Page<TeamModel> page = teamRepository.findAll(pageable);
        return page.map(teamMapper::toDTO);
    }

    // List team by ID
    public TeamDTO teamById(Long id) {
        TeamModel teamById = teamRepository.findById(id)
                .orElseThrow(() -> new TeamNotFoundException(id));
        return teamMapper.toDTO(teamById);
    }
    // Update team by ID
    public TeamDTO updateTeamById(Long id, TeamDTO teamDTO) {
        TeamModel updatedTeam = teamRepository.findById(id)
                .orElseThrow(() -> new TeamNotFoundException(id));
        updatedTeam.setNameTeam(teamDTO.getNameTeam());
        updatedTeam.setCity(teamDTO.getCity());
        updatedTeam.setFoundationYear(teamDTO.getFoundationYear());
        updatedTeam.setStadium(teamDTO.getStadium());
        return teamMapper.toDTO(teamRepository.save(updatedTeam));
    }
    // Delete team by ID
    public void deleteTeamById(Long id) {
        if(!teamRepository.existsById(id)) {
            throw new TeamNotFoundException(id);
        }
        teamRepository.deleteById(id);
    }
}
