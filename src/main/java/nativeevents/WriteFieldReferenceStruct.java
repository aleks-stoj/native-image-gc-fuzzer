package nativeevents;

import org.graalvm.nativeimage.c.struct.RawField;
import org.graalvm.nativeimage.c.struct.RawStructure;
import org.graalvm.word.PointerBase;

@RawStructure
public interface WriteFieldReferenceStruct extends PointerBase {
    @RawField
    int getEventId();

    @RawField
    int getSourceId();

    @RawField
    int getFieldIndex();

    @RawField
    int getTargetId();

    @RawField
    void setEventId(int eventId);

    @RawField
    void setSourceId(int sourceId);

    @RawField
    void setFieldIndex(int fieldIndex);

    @RawField
    void setTargetId(int targetId);
}
