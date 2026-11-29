package nativeevents;

import org.graalvm.nativeimage.c.struct.RawField;
import org.graalvm.nativeimage.c.struct.RawStructure;
import org.graalvm.word.PointerBase;

@RawStructure
public interface WriteArrayReferenceStruct extends PointerBase {
    @RawField
    int getEventId();

    @RawField
    int getArrayId();

    @RawField
    int getArrayIndex();

    @RawField
    int getTargetId();

    @RawField
    void setEventId(int eventId);

    @RawField
    void setArrayId(int arrayId);

    @RawField
    void setArrayIndex(int arrayIndex);

    @RawField
    void setTargetId(int targetId);
}
