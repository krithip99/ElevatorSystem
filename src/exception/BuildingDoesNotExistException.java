package exception;

public class BuildingDoesNotExistException extends RuntimeException {
    public BuildingDoesNotExistException(String s) {
        super(s);
    }
}
