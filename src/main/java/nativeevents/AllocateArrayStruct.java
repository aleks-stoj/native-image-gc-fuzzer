package nativeevents;

import org.graalvm.nativeimage.c.struct.RawField;
import org.graalvm.nativeimage.c.struct.RawStructure;
import org.graalvm.word.PointerBase;

@RawStructure
public interface AllocateArrayStruct extends PointerBase {
    @RawField
    int getEventId();

    @RawField
    int getObjectId();

    @RawField
    int getArrayLength();

    @RawField
    void setEventId(int eventId);

    @RawField
    void setObjectId(int objectId);

    @RawField
    void setArrayLength(int arrayLength);
}
