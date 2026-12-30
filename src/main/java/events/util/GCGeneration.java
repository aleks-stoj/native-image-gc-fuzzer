package events.util;

public enum GCGeneration {
    YOUNG_GEN(0),
    OLD_GEN(1);

    private final int id;

    GCGeneration(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }
}
