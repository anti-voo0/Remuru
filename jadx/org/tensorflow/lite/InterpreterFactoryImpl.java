package org.tensorflow.lite;

import java.io.File;
import java.nio.ByteBuffer;
import org.tensorflow.lite.annotations.UsedByReflection;
import org.tensorflow.lite.f;
import org.tensorflow.lite.i;
import org.tensorflow.lite.nnapi.NnApiDelegateImpl;
import org.tensorflow.lite.nnapi.a;

/* JADX INFO: loaded from: classes7.dex */
@UsedByReflection("InterpreterFactory.java")
class InterpreterFactoryImpl implements h {
    private static native String nativeRuntimeVersion();

    private static native String nativeSchemaVersion();

    @Override // org.tensorflow.lite.h
    public f O(ByteBuffer byteBuffer, f.a options) {
        return new i(byteBuffer, options == null ? null : new i.a(options));
    }

    @Override // org.tensorflow.lite.h
    public f Y(File modelFile, f.a options) {
        return new i(modelFile, options == null ? null : new i.a(options));
    }

    @Override // org.tensorflow.lite.h
    public String a() {
        TensorFlowLite.d();
        return nativeSchemaVersion();
    }

    @Override // org.tensorflow.lite.h
    public String b() {
        TensorFlowLite.d();
        return nativeRuntimeVersion();
    }

    @Override // org.tensorflow.lite.h
    public a.b c(a.C1294a options) {
        return new NnApiDelegateImpl(options);
    }
}