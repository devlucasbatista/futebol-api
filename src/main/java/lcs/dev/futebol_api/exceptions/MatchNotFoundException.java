package lcs.dev.futebol_api.exceptions;

// Thrown when a match is not found by the given id
public class MatchNotFoundException extends RuntimeException {
    public MatchNotFoundException(Long id) {
        super("Match not found with id: " + id);
    }
}
