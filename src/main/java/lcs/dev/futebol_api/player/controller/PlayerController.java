package lcs.dev.futebol_api.player.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lcs.dev.futebol_api.player.dto.PlayerDTO;
import lcs.dev.futebol_api.player.service.PlayerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Players", description = "Endpoints for managing players")
@RestController
@RequestMapping("/players")
public class PlayerController {

    // Dependecy Injection
    private final PlayerService playerService;

    public PlayerController(PlayerService playerService) {
        this.playerService = playerService;
    }

    // Create player
    @Operation(summary = "Create a new player", description = "Route to insert a player into the database")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Player created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid player data")
    })
    @PostMapping("/save")
    public ResponseEntity<PlayerDTO> createPlayer(@Valid @RequestBody PlayerDTO playerDTO) {
        PlayerDTO create = playerService.createPlayer(playerDTO);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(create);
    }

    // List player
    @Operation(summary = "List all players", description = "Route to list all players")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Players list retrieved successfully")
    })
    @GetMapping("/list")
    public ResponseEntity<List<PlayerDTO>> listAllPlayers() {
        List<PlayerDTO> list = playerService.listPlayers();
        return ResponseEntity.ok(list);
    }

    // List player by position
    @Operation(summary = "List player by position", description = "Route to list all player by position")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Team player retrieved successfully")
    })
    @GetMapping("/position/{position}")
    public ResponseEntity<List<PlayerDTO>> listPlayerByPosition(@PathVariable String position) {
        List<PlayerDTO> playerByPosition = playerService.listPlayersByPosition(position);
        return ResponseEntity.ok(playerByPosition);
    }

    // List player by id
    @Operation(summary = "Get player by id", description = "Route to find a player by their id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Player found successfully"),
            @ApiResponse(responseCode = "404", description = "Player not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<PlayerDTO> playerById(@PathVariable Long id) {
        PlayerDTO playerDTO = playerService.playerById(id);
        return ResponseEntity.ok(playerDTO);
    }

    // Update player by id
    @Operation(summary = "Update player by id", description = "Route to update a players data by their id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Player updated successfully"),
            @ApiResponse(responseCode = "404", description = "Player not found, unable to update")
    })
    @PutMapping("/{id}")
    public ResponseEntity<PlayerDTO> updatePlayer(@PathVariable Long id, @Valid @RequestBody PlayerDTO playerDTO) {
        PlayerDTO updatePlayer = playerService.updatePlayerById(id, playerDTO);
        return ResponseEntity.ok(updatePlayer);
    }

    // Delete player by id
    @Operation(summary = "Delete player by id", description = "Route to delete a player by their id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Player deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Player not found, unable to delete")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletePlayer(@PathVariable Long id) {
        playerService.deletePlayerById(id);
        return ResponseEntity.ok("Player successfully deleted.");
    }
}

