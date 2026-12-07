package org.tensorflow.lite;

import java.io.File;
import java.nio.ByteBuffer;
import org.tensorflow.lite.f;

/* JADX INFO: compiled from: InterpreterFactory.java */
/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public class g {
    public f a(File modelFile, f.a options) {
        return f.Y(modelFile, options);
    }

    public f b(ByteBuffer byteBuffer, f.a options) {
        return f.O(byteBuffer, options);
    }
}