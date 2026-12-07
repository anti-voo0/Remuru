package org.tensorflow.lite;

import java.io.File;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.tensorflow.lite.f;

/* JADX INFO: compiled from: InterpreterImpl.java */
/* JADX INFO: loaded from: classes7.dex */
class i implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    NativeInterpreterWrapper f117995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String[] f117996b = D1();

    /* JADX INFO: compiled from: InterpreterImpl.java */
    static class a extends f.a {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Boolean f117997i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Boolean f117998j;

        public a() {
        }

        public a(f.a options) {
            super(options);
        }

        public a(a other) {
            super(other);
            this.f117997i = other.f117997i;
            this.f117998j = other.f117998j;
        }
    }

    i(File modelFile, a options) {
        this.f117995a = new NativeInterpreterWrapper(modelFile.getAbsolutePath(), options);
    }

    @Override // org.tensorflow.lite.f
    public int C0(String opName) {
        a();
        return this.f117995a.C0(opName);
    }

    @Override // org.tensorflow.lite.f
    public String[] D1() {
        a();
        return this.f117995a.D1();
    }

    @Override // org.tensorflow.lite.f
    public l G4(String outputName, String signatureKey) {
        a();
        if (signatureKey == null) {
            String[] strArr = this.f117996b;
            if (strArr.length == 1) {
                signatureKey = strArr[0];
            }
        }
        if (signatureKey != null) {
            return this.f117995a.h(outputName, signatureKey);
        }
        throw new IllegalArgumentException("Input error: SignatureDef signatureKey should not be null. null is only allowed if the model has a single Signature. Available Signatures: " + Arrays.toString(this.f117996b));
    }

    @Override // org.tensorflow.lite.f
    public l L4(int outputIndex) {
        a();
        return this.f117995a.g(outputIndex);
    }

    @Override // org.tensorflow.lite.f
    public void X3(Map<String, Object> inputs, Map<String, Object> outputs, String signatureKey) {
        a();
        if (signatureKey == null) {
            String[] strArr = this.f117996b;
            if (strArr.length == 1) {
                signatureKey = strArr[0];
            }
        }
        if (signatureKey != null) {
            this.f117995a.X3(inputs, outputs, signatureKey);
        } else {
            throw new IllegalArgumentException("Input error: SignatureDef signatureKey should not be null. null is only allowed if the model has a single Signature. Available Signatures: " + Arrays.toString(this.f117996b));
        }
    }

    void a() {
        if (this.f117995a == null) {
            throw new IllegalStateException("Internal error: The Interpreter has already been closed.");
        }
    }

    @Override // org.tensorflow.lite.f
    public int a4(String opName) {
        a();
        return this.f117995a.a4(opName);
    }

    int b() {
        a();
        return this.f117995a.d();
    }

    @Override // org.tensorflow.lite.f
    public int b2() {
        a();
        return this.f117995a.b2();
    }

    @Override // org.tensorflow.lite.f, java.lang.AutoCloseable
    public void close() {
        NativeInterpreterWrapper nativeInterpreterWrapper = this.f117995a;
        if (nativeInterpreterWrapper != null) {
            nativeInterpreterWrapper.close();
            this.f117995a = null;
        }
    }

    @Override // org.tensorflow.lite.f
    public void d4(int idx, int[] dims, boolean strict) {
        a();
        this.f117995a.d4(idx, dims, strict);
    }

    @Override // org.tensorflow.lite.f
    public l e2(String inputName, String signatureKey) {
        a();
        if (signatureKey == null) {
            String[] strArr = this.f117996b;
            if (strArr.length == 1) {
                signatureKey = strArr[0];
            }
        }
        if (signatureKey != null) {
            return this.f117995a.f(inputName, signatureKey);
        }
        throw new IllegalArgumentException("Input error: SignatureDef signatureKey should not be null. null is only allowed if the model has a single Signature. Available Signatures: " + Arrays.toString(this.f117996b));
    }

    @Override // org.tensorflow.lite.f
    public void e3(Object input, Object output) {
        HashMap map = new HashMap();
        map.put(0, output);
        f1(new Object[]{input}, map);
    }

    @Override // org.tensorflow.lite.f
    public void f1(Object[] inputs, Map<Integer, Object> outputs) {
        a();
        this.f117995a.r(inputs, outputs);
    }

    protected void finalize() throws Throwable {
        try {
            close();
        } finally {
            super.finalize();
        }
    }

    @Override // org.tensorflow.lite.f
    public void h2() {
        a();
        this.f117995a.h2();
    }

    @Override // org.tensorflow.lite.f
    public String[] i4(String signatureKey) {
        a();
        return this.f117995a.i4(signatureKey);
    }

    @Override // org.tensorflow.lite.f
    public int k4() {
        a();
        return this.f117995a.k4();
    }

    @Override // org.tensorflow.lite.f
    public String[] q2(String signatureKey) {
        a();
        return this.f117995a.q2(signatureKey);
    }

    @Override // org.tensorflow.lite.f
    public void t3(Map<String, Object> inputs, Map<String, Object> outputs) {
        a();
        X3(inputs, outputs, null);
    }

    @Override // org.tensorflow.lite.f
    public Long u3() {
        a();
        return this.f117995a.u3();
    }

    @Override // org.tensorflow.lite.f
    public void v4(int idx, int[] dims) {
        a();
        this.f117995a.d4(idx, dims, false);
    }

    @Override // org.tensorflow.lite.f
    public l x1(int inputIndex) {
        a();
        return this.f117995a.e(inputIndex);
    }

    i(ByteBuffer byteBuffer, a options) {
        this.f117995a = new NativeInterpreterWrapper(byteBuffer, options);
    }

    i(NativeInterpreterWrapper wrapper) {
        this.f117995a = wrapper;
    }
}