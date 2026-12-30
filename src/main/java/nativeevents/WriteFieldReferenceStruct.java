package nativeevents;

import org.graalvm.nativeimage.c.CContext;
import org.graalvm.nativeimage.c.struct.CField;
import org.graalvm.nativeimage.c.struct.CStruct;

@CContext(EventHeader.class)
@CStruct("write_field_reference")
public interface WriteFieldReferenceStruct extends GCEventStruct {
    @CField("source_id")
    int getSourceId();

    @CField("field_index")
    int getFieldIndex();

    @CField("target_id")
    int getTargetId();
}