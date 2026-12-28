package nativeevents;

import org.graalvm.nativeimage.c.struct.RawField;
import org.graalvm.nativeimage.c.struct.RawStructure;

@RawStructure
public interface AllocateArrayStruct extends GCEventStruct {
    @RawField
    int getObjectId();

    @RawField
    int getElementType();

    @RawField
    int getArrayLength();

    @RawField
    void setObjectId(int objectId);

    @RawField
    void setElementType(int elementTypeId);

    @RawField
    void setArrayLength(int arrayLength);
}
