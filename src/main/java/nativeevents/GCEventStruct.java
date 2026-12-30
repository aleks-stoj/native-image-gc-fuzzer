package nativeevents;

import org.graalvm.nativeimage.c.CContext;
import org.graalvm.nativeimage.c.struct.CField;
import org.graalvm.nativeimage.c.struct.CStruct;
import org.graalvm.word.PointerBase;

@CContext(EventHeader.class)
@CStruct("gc_native_event")
public interface GCEventStruct extends PointerBase {
    @CField("event_id")
    int getEventId();
}