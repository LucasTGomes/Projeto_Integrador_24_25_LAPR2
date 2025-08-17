package pt.ipp.isep.dei.Sprint3.ui.gui.menu;

public class ListItem<T> {
    private String text;
    private T object;

    public ListItem(String text, T object) {
        this.text = text;
        this.object = object;
    }

    public T getObject() {
        return this.object;
    }

    @Override
    public String toString() {
        return this.text;
    }
}
