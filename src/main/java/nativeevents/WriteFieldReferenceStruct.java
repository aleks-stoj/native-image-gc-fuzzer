package nativeevents;

import org.graalvm.nativeimage.c.struct.RawField;
import org.graalvm.nativeimage.c.struct.RawStructure;

@RawStructure
public interface WriteFieldReferenceStruct extends GCEventStruct {
    @RawField
    int getSourceId();

    @RawField
    int getFieldIndex();

    @RawField
    int getTargetId();

    @RawField
    void setSourceId(int sourceId);

    @RawField
    void setFieldIndex(int fieldIndex);

    @RawField
    void setTargetId(int targetId);
}
