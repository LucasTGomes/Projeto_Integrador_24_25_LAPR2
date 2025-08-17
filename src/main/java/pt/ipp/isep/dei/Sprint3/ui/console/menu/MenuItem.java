package pt.ipp.isep.dei.Sprint3.ui.console.menu;

public class MenuItem implements Runnable {
    private final String description;
    private final Runnable ui;

    public MenuItem(String description, Runnable ui) {
        if(description == null || description.isBlank()) {
            throw new IllegalArgumentException("MenuItem description cannot be null or empty.");
        }
        if(ui == null) {
            throw new IllegalArgumentException("MenuItem does not support a null UI.");
        }

        this.description = description;
        this.ui = ui;
    }

    public void run() {
        this.ui.run();
    }

    public boolean hasDescription(String description) {
        return this.description.equals(description);
    }

    @Override
    public String toString() {
        return this.description;
    }
}
