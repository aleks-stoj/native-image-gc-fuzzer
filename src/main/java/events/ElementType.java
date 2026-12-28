package events;

/// Describes the type of an array
///
/// OBJECT: Any non-primitive, non-String object
///
/// INT: Primitive `int`
///
/// LONG: Primitive `long`
///
/// FLOAT: Primitive `float`
///
/// DOUBLE: Primitive `double`
public enum ElementType {
    OBJECT(0),
    INT(1),
    LONG(2),
    FLOAT(3),
    DOUBLE(4),
    CHAR(5),
    BOOLEAN(6),
    BYTE(7),
    SHORT(8);

    private final int id;

    private ElementType(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }
}
