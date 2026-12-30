package nativeevents;

import org.graalvm.nativeimage.c.CContext;
import org.graalvm.nativeimage.c.struct.CField;
import org.graalvm.nativeimage.c.struct.CStruct;

@CContext(EventHeader.class)
@CStruct("collect_event")
public interface CollectStruct extends GCEventStruct {
    @CField("generation")
    int getGenerationId();
}