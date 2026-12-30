package generator;

import events.util.ElementType;
import events.util.ObjectType;

/// A model representation of an object on the heap
/// @param objectType Describes if this is a plain object or an array
/// @param elementType Describes what kind of element type the array has. Plain objects have null.
/// @param references References to other object or arrays
public record ModelHeapObject(ObjectType objectType, ElementType elementType, Integer[] references) {}