package lcs.dev.futebol_api.team.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lcs.dev.futebol_api.team.dto.TeamDTO;
import lcs.dev.futebol_api.team.dto.TeamSummary;
import lcs.dev.futebol_api.team.service.TeamService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Teams", description = "Endpoints for managing teams")
@RestController
@RequestMapping("/teams")
public class TeamController {

    // Dependecy Injection
    private final TeamService teamService;

    public TeamController(TeamService teamService) {
        this.teamService = teamService;
    }

    // Create team
    @Operation(summary = "Create a new team", description = "Route to insert a team into the database")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Team created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid team data")
    })
    @PostMapping("/save")
    public ResponseEntity<TeamDTO> createTeam(@Valid @RequestBody TeamDTO teamDTO) {
        TeamDTO create = teamService.createTeam(teamDTO);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(create);
    }

    // List team
    @Operation(summary = "List all teams", description = "Route to list all teams")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Team list retrieved successfully")
    })
    @GetMapping("/list")
    public ResponseEntity<List<TeamDTO>> listTeams() {
        List<TeamDTO> list = teamService.listTeams();
        return ResponseEntity.ok(list);
    }

    // List teams paginated
    @Operation(summary = "List teams paginated", description = "Route to list teams with pagination support")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Paginated team list retrieved successfully")
    })
    @GetMapping("/paginated")
    public ResponseEntity<Page<TeamDTO>> listTeamsPaginated(Pageable pageable) {
        Page<TeamDTO> page = teamService.listTeamsPaginated(pageable);
        return ResponseEntity.ok(page);
    }

    // List teams summary (lightweight projection)
    @Operation(summary = "List teams summary", description = "Route to list all teams with only id and name (lightweight version, e.g. for dropdowns)")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Team summary list retrieved successfully")
    })
    @GetMapping("/summary")
    public ResponseEntity<List<TeamSummary>> listTeamsSummary() {
        List<TeamSummary> summary = teamService.listTeamsSummary();
        return ResponseEntity.ok(summary);
    }

    // List team by city
    @Operation(summary = "List teams by city", description = "Route to list all teams located in a given city")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Team list retrieved successfully")
    })
    @GetMapping("/city/{city}")
    public ResponseEntity<List<TeamDTO>> listTeamsByCity(@PathVariable String city) {
        List<TeamDTO> teamCity = teamService.listTeamsByCity(city);
        return ResponseEntity.ok(teamCity);
    }

    // List team by Id
    @Operation(summary = "Get team by id", description = "Route to find a team by their id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Team found successfully"),
            @ApiResponse(responseCode = "404", description = "Team not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<TeamDTO> teamById(@PathVariable Long id) {
        TeamDTO teamDTO = teamService.teamById(id);
        return ResponseEntity.ok(teamDTO);
    }

    // Update team by Id
    @Operation(summary = "Update team by id", description = "Route to update a team's data by their id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Team updated successfully"),
            @ApiResponse(responseCode = "404", description = "Team not found, unable to update")
    })
    @PutMapping("/{id}")
    public ResponseEntity<TeamDTO> updateTeam(@PathVariable Long id, @Valid @RequestBody TeamDTO teamDTO) {
        TeamDTO updateTeam = teamService.updateTeamById(id, teamDTO);
        return ResponseEntity.ok(updateTeam);
    }

    // Delete team by Id
    @Operation(summary = "Delete team by id", description = "Route to delete a team by their id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Team deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Team not found, unable to delete")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTeam(@PathVariable Long id) {
        teamService.deleteTeamById(id);
        return ResponseEntity.ok("Team successfully deleted.");
    }
}