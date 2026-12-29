package nativeevents;

import org.graalvm.nativeimage.c.CContext;
import org.graalvm.nativeimage.c.struct.CField;
import org.graalvm.nativeimage.c.struct.CStruct;

@CContext(EventHeader.class)
@CStruct("remove_gc_root_event")
public interface RemoveGCRootStruct extends GCEventStruct {
    @CField("object_id")
    int getObjectId();
}