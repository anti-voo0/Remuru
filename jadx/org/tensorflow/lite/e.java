package org.tensorflow.lite;

import java.io.File;
import java.nio.ByteBuffer;
import java.util.Map;
import org.tensorflow.lite.f;
import org.tensorflow.lite.i;

/* JADX INFO: compiled from: Interpreter.java */
/* JADX INFO: loaded from: classes7.dex */
public final class e extends i implements f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final NativeInterpreterWrapperExperimental f117986c;

    /* JADX INFO: compiled from: Interpreter.java */
    public static class a extends i.a {
        public a() {
        }

        @Override // org.tensorflow.lite.f.a
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public a a(c delegate) {
            super.a(delegate);
            return this;
        }

        @Override // org.tensorflow.lite.f.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public a b(d delegateFactory) {
            super.b(delegateFactory);
            return this;
        }

        public a s(boolean allow) {
            this.f117998j = Boolean.valueOf(allow);
            return this;
        }

        @Deprecated
        public a t(boolean allow) {
            this.f117997i = Boolean.valueOf(allow);
            return this;
        }

        @Override // org.tensorflow.lite.f.a
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public a l(boolean allow) {
            super.l(allow);
            return this;
        }

        @Override // org.tensorflow.lite.f.a
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public a m(int numThreads) {
            this.f117988b = numThreads;
            return this;
        }

        @Override // org.tensorflow.lite.f.a
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public a n(f.a.EnumC1293a runtime) {
            this.f117987a = runtime;
            return this;
        }

        @Override // org.tensorflow.lite.f.a
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public a o(boolean useNNAPI) {
            super.o(useNNAPI);
            return this;
        }

        @Override // org.tensorflow.lite.f.a
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public a p(boolean useXNNPACK) {
            super.p(useXNNPACK);
            return this;
        }

        public a(f.a options) {
            super(options);
        }

        a(i.a options) {
            super(options);
        }
    }

    public e(File modelFile) {
        this(modelFile, (a) null);
    }

    @Override // org.tensorflow.lite.i, org.tensorflow.lite.f
    public /* bridge */ /* synthetic */ int C0(String opName) {
        return super.C0(opName);
    }

    @Override // org.tensorflow.lite.i, org.tensorflow.lite.f
    public /* bridge */ /* synthetic */ String[] D1() {
        return super.D1();
    }

    @Override // org.tensorflow.lite.i, org.tensorflow.lite.f
    public /* bridge */ /* synthetic */ l G4(String outputName, String signatureKey) {
        return super.G4(outputName, signatureKey);
    }

    @Override // org.tensorflow.lite.i, org.tensorflow.lite.f
    public /* bridge */ /* synthetic */ l L4(int outputIndex) {
        return super.L4(outputIndex);
    }

    @Override // org.tensorflow.lite.i, org.tensorflow.lite.f
    public /* bridge */ /* synthetic */ void X3(Map inputs, Map outputs, String signatureKey) {
        super.X3(inputs, outputs, signatureKey);
    }

    @Override // org.tensorflow.lite.i, org.tensorflow.lite.f
    public /* bridge */ /* synthetic */ int a4(String opName) {
        return super.a4(opName);
    }

    @Override // org.tensorflow.lite.i, org.tensorflow.lite.f
    public /* bridge */ /* synthetic */ int b2() {
        return super.b2();
    }

    public void c() {
        a();
        this.f117986c.u();
    }

    @Override // org.tensorflow.lite.i, org.tensorflow.lite.f, java.lang.AutoCloseable
    public /* bridge */ /* synthetic */ void close() {
        super.close();
    }

    public void d(boolean cancelled) {
        this.f117995a.t(cancelled);
    }

    @Override // org.tensorflow.lite.i, org.tensorflow.lite.f
    public /* bridge */ /* synthetic */ void d4(int idx, int[] dims, boolean strict) {
        super.d4(idx, dims, strict);
    }

    @Override // org.tensorflow.lite.i, org.tensorflow.lite.f
    public /* bridge */ /* synthetic */ l e2(String inputName, String signatureKey) {
        return super.e2(inputName, signatureKey);
    }

    @Override // org.tensorflow.lite.i, org.tensorflow.lite.f
    public /* bridge */ /* synthetic */ void e3(Object input, Object output) {
        super.e3(input, output);
    }

    @Override // org.tensorflow.lite.i, org.tensorflow.lite.f
    public /* bridge */ /* synthetic */ void f1(Object[] inputs, Map outputs) {
        super.f1(inputs, outputs);
    }

    @Override // org.tensorflow.lite.i, org.tensorflow.lite.f
    public /* bridge */ /* synthetic */ void h2() {
        super.h2();
    }

    @Override // org.tensorflow.lite.i, org.tensorflow.lite.f
    public /* bridge */ /* synthetic */ String[] i4(String signatureKey) {
        return super.i4(signatureKey);
    }

    @Override // org.tensorflow.lite.i, org.tensorflow.lite.f
    public /* bridge */ /* synthetic */ int k4() {
        return super.k4();
    }

    @Override // org.tensorflow.lite.i, org.tensorflow.lite.f
    public /* bridge */ /* synthetic */ String[] q2(String signatureKey) {
        return super.q2(signatureKey);
    }

    @Override // org.tensorflow.lite.i, org.tensorflow.lite.f
    public /* bridge */ /* synthetic */ void t3(Map inputs, Map outputs) {
        super.t3(inputs, outputs);
    }

    @Override // org.tensorflow.lite.i, org.tensorflow.lite.f
    public /* bridge */ /* synthetic */ Long u3() {
        return super.u3();
    }

    @Override // org.tensorflow.lite.i, org.tensorflow.lite.f
    public /* bridge */ /* synthetic */ void v4(int idx, int[] dims) {
        super.v4(idx, dims);
    }

    @Override // org.tensorflow.lite.i, org.tensorflow.lite.f
    public /* bridge */ /* synthetic */ l x1(int inputIndex) {
        return super.x1(inputIndex);
    }

    public e(File modelFile, a options) {
        this(new NativeInterpreterWrapperExperimental(modelFile.getAbsolutePath(), options));
    }

    public e(ByteBuffer byteBuffer) {
        this(byteBuffer, (a) null);
    }

    public e(ByteBuffer byteBuffer, a options) {
        this(new NativeInterpreterWrapperExperimental(byteBuffer, options));
    }

    private e(NativeInterpreterWrapperExperimental wrapper) {
        super(wrapper);
        this.f117986c = wrapper;
    }
}