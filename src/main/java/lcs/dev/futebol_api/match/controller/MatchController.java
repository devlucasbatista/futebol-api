package lcs.dev.futebol_api.match.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lcs.dev.futebol_api.match.dto.MatchDTO;
import lcs.dev.futebol_api.match.service.MatchService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Matches", description = "Endpoints for managing matches")
@RestController
@RequestMapping("/matches")
public class MatchController {

    // Dependency injection
    private final MatchService matchService;

    public MatchController(MatchService matchService) {
        this.matchService = matchService;
    }

    // Create match
    @Operation(summary = "Create a new match", description = "Route to insert a match into the database")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Match created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid match data")
    })
    @PostMapping("/save")
    public ResponseEntity<MatchDTO> createMatch(@Valid @RequestBody MatchDTO matchDTO) {
        MatchDTO create = matchService.createMatch(matchDTO);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(create);
    }

    // List matches
    @Operation(summary = "List all matches", description = "Route to list all matches")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Match list retrieved successfully")
    })
    @GetMapping("/list")
    public ResponseEntity<List<MatchDTO>> listMatches() {
        List<MatchDTO> list = matchService.listMatches();
        return ResponseEntity.ok(list);
    }

    // List matches by team
    @Operation(summary = "List matches by team", description = "Route to list all matches (home or away) for a given team")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Match list retrieved successfully")
    })
    @GetMapping("/team/{teamId}")
    public ResponseEntity<List<MatchDTO>> listMatchesByTeam(@PathVariable Long teamId) {
        List<MatchDTO> matches = matchService.listMatchesByTeam(teamId);
        return ResponseEntity.ok(matches);
    }

    // List match by id
    @Operation(summary = "Get match by id", description = "Route to find a match by their id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Match found successfully"),
            @ApiResponse(responseCode = "404", description = "Match not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<MatchDTO> matchById(@PathVariable Long id) {
        MatchDTO matchDTO = matchService.matchById(id);
        return ResponseEntity.ok(matchDTO);
    }

    // Update match by id
    @Operation(summary = "Update match by id", description = "Route to update a match's data by their id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Match updated successfully"),
            @ApiResponse(responseCode = "404", description = "Match not found, unable to update")
    })
    @PutMapping("/{id}")
    public ResponseEntity<MatchDTO> updateMatch(@PathVariable Long id, @Valid @RequestBody MatchDTO matchDTO) {
        MatchDTO updateMatch = matchService.updateMatchById(id, matchDTO);
        return ResponseEntity.ok(updateMatch);
    }

    // Delete match by id
    @Operation(summary = "Delete match by id", description = "Route to delete a match by their id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Match deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Match not found, unable to delete")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteMatch(@PathVariable Long id) {
        matchService.deleteMatchById(id);
        return ResponseEntity.ok("Match successfully deleted.");
    }

    // Register match result (updates score and increments matchesPlayed for both teams)
    @Operation(summary = "Register match result", description = "Route to register the final score of a match and update both teams' matches played counter")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Match result registered successfully"),
            @ApiResponse(responseCode = "404", description = "Match not found")
    })
    @PutMapping("/{id}/result")
    public ResponseEntity<MatchDTO> registerMatchResult(
            @PathVariable Long id,
            @RequestParam Integer homeScore,
            @RequestParam Integer awayScore) {
        MatchDTO result = matchService.registerMatchResult(id, homeScore, awayScore);
        return ResponseEntity.ok(result);
    }
}