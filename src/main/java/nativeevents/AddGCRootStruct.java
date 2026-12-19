package nativeevents;

import org.graalvm.nativeimage.c.struct.RawField;
import org.graalvm.nativeimage.c.struct.RawStructure;

@RawStructure
public interface AddGCRootStruct extends GCEventStruct {
    @RawField
    int getObjectId();

    @RawField
    void setObjectId(int objectId);
}
