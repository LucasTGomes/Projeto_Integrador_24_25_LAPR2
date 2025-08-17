package pt.ipp.isep.dei.Sprint3.ui.console.exceptions;

public class CancelSelectedException extends RuntimeException {
    public CancelSelectedException() {
        super();
    }

    public CancelSelectedException(String message) {
        super(message);
    }
}
