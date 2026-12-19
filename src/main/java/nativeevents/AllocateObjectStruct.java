package nativeevents;

import org.graalvm.nativeimage.c.struct.RawField;
import org.graalvm.nativeimage.c.struct.RawStructure;

@RawStructure
public interface AllocateObjectStruct extends GCEventStruct {
    @RawField
    int getObjectId();

    @RawField
    void setObjectId(int objectId);
}
