package nativeevents;

import org.graalvm.nativeimage.c.CContext;
import org.graalvm.nativeimage.c.struct.CField;
import org.graalvm.nativeimage.c.struct.CStruct;

@CContext(EventHeader.class)
@CStruct("allocate_object_event")
public interface AllocateObjectStruct extends GCEventStruct {
    @CField("object_id")
    int getObjectId();
}