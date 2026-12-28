package events;

/// Describes if an item is a plain object or an array
public enum ObjectType {
    OBJECT(0),
    ARRAY(1);

    private final int id;

    private ObjectType(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }
}
