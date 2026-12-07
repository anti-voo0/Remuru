package org.tensorflow.lite;

import java.nio.ByteBuffer;
import org.tensorflow.lite.i;

/* JADX INFO: loaded from: classes7.dex */
final class NativeInterpreterWrapperExperimental extends NativeInterpreterWrapper {
    NativeInterpreterWrapperExperimental(String modelPath, i.a options) {
        super(modelPath, options);
    }

    private static native void resetVariableTensors(long interpreterHandle, long errorHandle);

    void u() {
        resetVariableTensors(this.f117954b, this.f117953a);
    }

    NativeInterpreterWrapperExperimental(ByteBuffer buffer, i.a options) {
        super(buffer, options);
    }
}