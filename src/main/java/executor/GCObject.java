package executor;

/// Simulates a regular object with fields
public class GCObject {
    /* TODO: Do not hardcode field count. Instead do one of the following
    *   (a) read from generator (MAX_FIELD_COUNT)
    *   (b) propagate from generator to here
    *   (c) Put all constants in some util class
    */
    Object[] fields = new Object[3];
}
