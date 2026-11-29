package nativeevents;

import org.graalvm.nativeimage.c.struct.RawField;
import org.graalvm.nativeimage.c.struct.RawStructure;
import org.graalvm.word.PointerBase;

@RawStructure
public interface AllocateObjectStruct extends PointerBase {
    @RawField
    int getEventId();

    @RawField
    int getObjectId();

    @RawField
    void setEventId(int eventId);

    @RawField
    void setObjectId(int objectId);
}
