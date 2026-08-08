package lcs.dev.futebol_api.exceptions;

// Thrown when a team is not found by the given id
public class TeamNotFoundException extends RuntimeException {
    public TeamNotFoundException(Long id) {
        super("Team not found with id: " + id);
    }
}
