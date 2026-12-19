package nativeevents;

import org.graalvm.nativeimage.c.struct.RawField;
import org.graalvm.nativeimage.c.struct.RawStructure;

@RawStructure
public interface WriteArrayReferenceStruct extends GCEventStruct {
    @RawField
    int getArrayId();

    @RawField
    int getArrayIndex();

    @RawField
    int getTargetId();

    @RawField
    void setArrayId(int arrayId);

    @RawField
    void setArrayIndex(int arrayIndex);

    @RawField
    void setTargetId(int targetId);
}
