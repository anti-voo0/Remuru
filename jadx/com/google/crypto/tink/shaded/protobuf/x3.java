package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.k1;
import com.google.crypto.tink.shaded.protobuf.w4;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: Struct.java */
/* JADX INFO: loaded from: classes5.dex */
public final class x3 extends k1<x3, b> implements y3 {
    private static final x3 DEFAULT_INSTANCE;
    public static final int FIELDS_FIELD_NUMBER = 1;
    private static volatile f3<x3> PARSER;
    private i2<String, u4> fields_ = i2.g();

    /* JADX INFO: compiled from: Struct.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f87198a;

        static {
            int[] iArr = new int[k1.i.values().length];
            f87198a = iArr;
            try {
                iArr[k1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f87198a[k1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f87198a[k1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f87198a[k1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f87198a[k1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f87198a[k1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f87198a[k1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: Struct.java */
    public static final class b extends k1.b<x3, b> implements y3 {
        /* synthetic */ b(a aVar) {
            this();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y3
        @Deprecated
        public Map<String, u4> I1() {
            return d1();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y3
        public int J() {
            return ((x3) this.f86865b).d1().size();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y3
        public boolean Y1(String key) {
            key.getClass();
            return ((x3) this.f86865b).d1().containsKey(key);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y3
        public Map<String, u4> d1() {
            return Collections.unmodifiableMap(((x3) this.f86865b).d1());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y3
        public u4 k7(String key, u4 defaultValue) {
            key.getClass();
            Map<String, u4> mapD1 = ((x3) this.f86865b).d1();
            return mapD1.containsKey(key) ? mapD1.get(key) : defaultValue;
        }

        public b q9() {
            g9();
            ((i2) x3.Q9((x3) this.f86865b)).clear();
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y3
        public u4 r1(String key) {
            key.getClass();
            Map<String, u4> mapD1 = ((x3) this.f86865b).d1();
            if (mapD1.containsKey(key)) {
                return mapD1.get(key);
            }
            throw new IllegalArgumentException();
        }

        public b r9(Map<String, u4> values) {
            g9();
            ((i2) x3.Q9((x3) this.f86865b)).putAll(values);
            return this;
        }

        public b s9(String key, u4 value) {
            key.getClass();
            value.getClass();
            g9();
            ((i2) x3.Q9((x3) this.f86865b)).put(key, value);
            return this;
        }

        public b t9(String key) {
            key.getClass();
            g9();
            ((i2) x3.Q9((x3) this.f86865b)).remove(key);
            return this;
        }

        private b() {
            super(x3.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Struct.java */
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final h2<String, u4> f87199a = h2.f(w4.b.STRING, "", w4.b.MESSAGE, u4.oa());

        private c() {
        }
    }

    static {
        x3 x3Var = new x3();
        DEFAULT_INSTANCE = x3Var;
        k1.M9(x3.class, x3Var);
    }

    private x3() {
    }

    static Map Q9(x3 x3Var) {
        return x3Var.U9();
    }

    public static x3 R9() {
        return DEFAULT_INSTANCE;
    }

    private Map<String, u4> S9() {
        return U9();
    }

    private i2<String, u4> T9() {
        return this.fields_;
    }

    private i2<String, u4> U9() {
        if (!this.fields_.k()) {
            this.fields_ = this.fields_.n();
        }
        return this.fields_;
    }

    public static b V9() {
        return (b) DEFAULT_INSTANCE.K8();
    }

    public static b W9(x3 prototype) {
        return (b) DEFAULT_INSTANCE.L8(prototype);
    }

    public static x3 X9(InputStream input) throws IOException {
        return (x3) k1.u9(DEFAULT_INSTANCE, input);
    }

    public static x3 Y9(InputStream input, u0 extensionRegistry) throws IOException {
        return (x3) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static x3 Z9(u data) throws InvalidProtocolBufferException {
        return (x3) k1.w9(DEFAULT_INSTANCE, data);
    }

    public static x3 aa(u data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (x3) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static x3 ba(z input) throws IOException {
        return (x3) k1.y9(DEFAULT_INSTANCE, input);
    }

    public static x3 ca(z input, u0 extensionRegistry) throws IOException {
        return (x3) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static x3 da(InputStream input) throws IOException {
        return (x3) k1.A9(DEFAULT_INSTANCE, input);
    }

    public static x3 ea(InputStream input, u0 extensionRegistry) throws IOException {
        return (x3) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static x3 fa(ByteBuffer data) throws InvalidProtocolBufferException {
        return (x3) k1.C9(DEFAULT_INSTANCE, data);
    }

    public static x3 ga(ByteBuffer data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (x3) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static x3 ha(byte[] data) throws InvalidProtocolBufferException {
        return (x3) k1.E9(DEFAULT_INSTANCE, data);
    }

    public static x3 ia(byte[] data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (x3) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static f3<x3> ja() {
        return DEFAULT_INSTANCE.p2();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y3
    @Deprecated
    public Map<String, u4> I1() {
        return Collections.unmodifiableMap(this.fields_);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y3
    public int J() {
        return this.fields_.size();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k1
    protected final Object O8(k1.i method, Object arg0, Object arg1) {
        f3 cVar;
        a aVar = null;
        switch (a.f87198a[method.ordinal()]) {
            case 1:
                return new x3();
            case 2:
                return new b(aVar);
            case 3:
                return new l3(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"fields_", c.f87199a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                f3<x3> f3Var = PARSER;
                if (f3Var != null) {
                    return f3Var;
                }
                synchronized (x3.class) {
                    try {
                        cVar = PARSER;
                        if (cVar == null) {
                            cVar = new k1.c(DEFAULT_INSTANCE);
                            PARSER = cVar;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return cVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y3
    public boolean Y1(String key) {
        key.getClass();
        return this.fields_.containsKey(key);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y3
    public Map<String, u4> d1() {
        return Collections.unmodifiableMap(this.fields_);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y3
    public u4 k7(String key, u4 defaultValue) {
        key.getClass();
        i2<String, u4> i2Var = this.fields_;
        return i2Var.containsKey(key) ? i2Var.get(key) : defaultValue;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y3
    public u4 r1(String key) {
        key.getClass();
        i2<String, u4> i2Var = this.fields_;
        if (i2Var.containsKey(key)) {
            return i2Var.get(key);
        }
        throw new IllegalArgumentException();
    }
}