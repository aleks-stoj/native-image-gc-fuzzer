package nativeevents;

import org.graalvm.nativeimage.c.struct.RawField;
import org.graalvm.nativeimage.c.struct.RawStructure;
import org.graalvm.word.PointerBase;

@RawStructure
public interface CollectStruct extends PointerBase {
    @RawField
    int getEventId();

    @RawField
    void setEventId(int eventId);
}
