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
///
/// String: Java `String`
public enum ArrayType {
    OBJECT(0),
    INT(1),
    LONG(2),
    FLOAT(3),
    DOUBLE(4),
    STRING(5);

    private final int id;

    private ArrayType(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }
}
