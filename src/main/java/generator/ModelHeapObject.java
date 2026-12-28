package generator;

import events.ObjectType;

public record ModelHeapObject(ObjectType type, Integer[] references) {}