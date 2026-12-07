package org.tensorflow.lite;

import java.io.File;
import java.nio.ByteBuffer;
import org.tensorflow.lite.f;
import org.tensorflow.lite.nnapi.a;

/* JADX INFO: compiled from: InterpreterFactoryApi.java */
/* JADX INFO: loaded from: classes7.dex */
public interface h {
    f O(ByteBuffer byteBuffer, f.a options);

    f Y(File modelFile, f.a options);

    String a();

    String b();

    a.b c(a.C1294a options);
}