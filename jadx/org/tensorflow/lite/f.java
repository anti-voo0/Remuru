package org.tensorflow.lite;

import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: InterpreterApi.java */
/* JADX INFO: loaded from: classes7.dex */
public interface f extends AutoCloseable {
    static f O(ByteBuffer byteBuffer, a options) {
        return TensorFlowLite.b(options == null ? null : options.g()).O(byteBuffer, options);
    }

    static f Y(File modelFile, a options) {
        return TensorFlowLite.b(options == null ? null : options.g()).Y(modelFile, options);
    }

    int C0(String opName);

    String[] D1();

    l G4(String outputName, String signatureKey);

    l L4(int outputIndex);

    void X3(Map<String, Object> inputs, Map<String, Object> outputs, String signatureKey);

    int a4(String opName);

    int b2();

    @Override // java.lang.AutoCloseable
    void close();

    void d4(int idx, int[] dims, boolean strict);

    l e2(String inputName, String signatureKey);

    void e3(Object input, Object output);

    void f1(Object[] inputs, Map<Integer, Object> outputs);

    void h2();

    String[] i4(String signatureKey);

    int k4();

    String[] q2(String signatureKey);

    void t3(Map<String, Object> inputs, Map<String, Object> outputs);

    Long u3();

    void v4(int idx, int[] dims);

    l x1(int inputIndex);

    /* JADX INFO: compiled from: InterpreterApi.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        EnumC1293a f117987a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f117988b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Boolean f117989c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Boolean f117990d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Boolean f117991e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        sd.a f117992f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final List<c> f117993g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final List<d> f117994h;

        /* JADX INFO: renamed from: org.tensorflow.lite.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: InterpreterApi.java */
        public enum EnumC1293a {
            FROM_APPLICATION_ONLY,
            FROM_SYSTEM_ONLY,
            PREFER_SYSTEM_OVER_APPLICATION
        }

        public a() {
            this.f117987a = EnumC1293a.FROM_APPLICATION_ONLY;
            this.f117988b = -1;
            this.f117993g = new ArrayList();
            this.f117994h = new ArrayList();
        }

        public a a(c delegate) {
            this.f117993g.add(delegate);
            return this;
        }

        public a b(d delegateFactory) {
            this.f117994h.add(delegateFactory);
            return this;
        }

        public sd.a c() {
            return this.f117992f;
        }

        public List<d> d() {
            return Collections.unmodifiableList(this.f117994h);
        }

        public List<c> e() {
            return Collections.unmodifiableList(this.f117993g);
        }

        public int f() {
            return this.f117988b;
        }

        public EnumC1293a g() {
            return this.f117987a;
        }

        public boolean h() {
            Boolean bool = this.f117989c;
            return bool != null && bool.booleanValue();
        }

        public boolean i() {
            Boolean bool = this.f117990d;
            return bool == null || bool.booleanValue();
        }

        public boolean j() {
            Boolean bool = this.f117991e;
            return bool != null && bool.booleanValue();
        }

        public a k(sd.a config) {
            this.f117992f = config;
            return this;
        }

        public a l(boolean allow) {
            this.f117991e = Boolean.valueOf(allow);
            return this;
        }

        public a m(int numThreads) {
            this.f117988b = numThreads;
            return this;
        }

        public a n(EnumC1293a runtime) {
            this.f117987a = runtime;
            return this;
        }

        public a o(boolean useNNAPI) {
            this.f117989c = Boolean.valueOf(useNNAPI);
            return this;
        }

        public a p(boolean useXNNPACK) {
            this.f117990d = Boolean.valueOf(useXNNPACK);
            return this;
        }

        public a(a other) {
            this.f117987a = EnumC1293a.FROM_APPLICATION_ONLY;
            this.f117988b = -1;
            this.f117988b = other.f117988b;
            this.f117989c = other.f117989c;
            this.f117991e = other.f117991e;
            this.f117993g = new ArrayList(other.f117993g);
            this.f117994h = new ArrayList(other.f117994h);
            this.f117987a = other.f117987a;
            this.f117992f = other.f117992f;
            this.f117990d = other.f117990d;
        }
    }
}