package nativeevents;

import org.graalvm.nativeimage.c.CContext;
import org.graalvm.nativeimage.c.struct.CField;
import org.graalvm.nativeimage.c.struct.CStruct;

@CContext(EventHeader.class)
@CStruct("write_array_reference")
public interface WriteArrayReferenceStruct extends GCEventStruct {
    @CField("array_id")
    int getArrayId();

    @CField("array_index")
    int getArrayIndex();

    @CField("target_id")
    int getTargetId();
}