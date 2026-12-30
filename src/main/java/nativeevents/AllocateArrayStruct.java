package nativeevents;

import org.graalvm.nativeimage.c.CContext;
import org.graalvm.nativeimage.c.struct.CField;
import org.graalvm.nativeimage.c.struct.CStruct;

@CContext(EventHeader.class)
@CStruct("allocate_array_event")
public interface AllocateArrayStruct extends GCEventStruct {
    @CField("object_id")
    int getObjectId();

    @CField("element_type")
    int getElementType();

    @CField("array_length")
    int getArrayLength();
}