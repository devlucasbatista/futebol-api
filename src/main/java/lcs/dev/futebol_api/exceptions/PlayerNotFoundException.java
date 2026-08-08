package lcs.dev.futebol_api.exceptions;

// Thrown when a player is not found by the given id
public class PlayerNotFoundException extends RuntimeException {
    public PlayerNotFoundException(Long id) {
        super("Player not found with id: " + id);
    }
}
