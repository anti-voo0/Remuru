package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.k1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: DoubleValue.java */
/* JADX INFO: loaded from: classes5.dex */
public final class f0 extends k1<f0, b> implements g0 {
    private static final f0 DEFAULT_INSTANCE;
    private static volatile f3<f0> PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 1;
    private double value_;

    /* JADX INFO: compiled from: DoubleValue.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86823a;

        static {
            int[] iArr = new int[k1.i.values().length];
            f86823a = iArr;
            try {
                iArr[k1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86823a[k1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86823a[k1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f86823a[k1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f86823a[k1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f86823a[k1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f86823a[k1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: DoubleValue.java */
    public static final class b extends k1.b<f0, b> implements g0 {
        /* synthetic */ b(a aVar) {
            this();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.g0
        public double getValue() {
            return ((f0) this.f86865b).getValue();
        }

        public b q9() {
            g9();
            f0.R9((f0) this.f86865b);
            return this;
        }

        public b r9(double value) {
            g9();
            f0.Q9((f0) this.f86865b, value);
            return this;
        }

        private b() {
            super(f0.DEFAULT_INSTANCE);
        }
    }

    static {
        f0 f0Var = new f0();
        DEFAULT_INSTANCE = f0Var;
        k1.M9(f0.class, f0Var);
    }

    private f0() {
    }

    static void Q9(f0 f0Var, double d10) {
        f0Var.value_ = d10;
    }

    static void R9(f0 f0Var) {
        f0Var.value_ = 0.0d;
    }

    private void S9() {
        this.value_ = 0.0d;
    }

    public static f0 T9() {
        return DEFAULT_INSTANCE;
    }

    public static b U9() {
        return DEFAULT_INSTANCE.K8();
    }

    public static b V9(f0 prototype) {
        return DEFAULT_INSTANCE.L8(prototype);
    }

    public static f0 W9(double value) {
        b bVarU9 = U9();
        bVarU9.r9(value);
        return bVarU9.build();
    }

    public static f0 X9(InputStream input) throws IOException {
        return (f0) k1.u9(DEFAULT_INSTANCE, input);
    }

    public static f0 Y9(InputStream input, u0 extensionRegistry) throws IOException {
        return (f0) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static f0 Z9(u data) throws InvalidProtocolBufferException {
        return (f0) k1.w9(DEFAULT_INSTANCE, data);
    }

    public static f0 aa(u data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (f0) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static f0 ba(z input) throws IOException {
        return (f0) k1.y9(DEFAULT_INSTANCE, input);
    }

    public static f0 ca(z input, u0 extensionRegistry) throws IOException {
        return (f0) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static f0 da(InputStream input) throws IOException {
        return (f0) k1.A9(DEFAULT_INSTANCE, input);
    }

    public static f0 ea(InputStream input, u0 extensionRegistry) throws IOException {
        return (f0) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static f0 fa(ByteBuffer data) throws InvalidProtocolBufferException {
        return (f0) k1.C9(DEFAULT_INSTANCE, data);
    }

    public static f0 ga(ByteBuffer data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (f0) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static f0 ha(byte[] data) throws InvalidProtocolBufferException {
        return (f0) k1.E9(DEFAULT_INSTANCE, data);
    }

    public static f0 ia(byte[] data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (f0) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static f3<f0> ja() {
        return DEFAULT_INSTANCE.p2();
    }

    private void ka(double value) {
        this.value_ = value;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k1
    protected final Object O8(k1.i method, Object arg0, Object arg1) {
        f3 cVar;
        a aVar = null;
        switch (a.f86823a[method.ordinal()]) {
            case 1:
                return new f0();
            case 2:
                return new b(aVar);
            case 3:
                return new l3(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0000", new Object[]{"value_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                f3<f0> f3Var = PARSER;
                if (f3Var != null) {
                    return f3Var;
                }
                synchronized (f0.class) {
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

    @Override // com.google.crypto.tink.shaded.protobuf.g0
    public double getValue() {
        return this.value_;
    }
}