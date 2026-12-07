package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.k1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Int64Value.java */
/* JADX INFO: loaded from: classes5.dex */
public final class o1 extends k1<o1, b> implements p1 {
    private static final o1 DEFAULT_INSTANCE;
    private static volatile f3<o1> PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 1;
    private long value_;

    /* JADX INFO: compiled from: Int64Value.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86967a;

        static {
            int[] iArr = new int[k1.i.values().length];
            f86967a = iArr;
            try {
                iArr[k1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86967a[k1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86967a[k1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f86967a[k1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f86967a[k1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f86967a[k1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f86967a[k1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: Int64Value.java */
    public static final class b extends k1.b<o1, b> implements p1 {
        /* synthetic */ b(a aVar) {
            this();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p1
        public long getValue() {
            return ((o1) this.f86865b).getValue();
        }

        public b q9() {
            g9();
            o1.R9((o1) this.f86865b);
            return this;
        }

        public b r9(long value) {
            g9();
            o1.Q9((o1) this.f86865b, value);
            return this;
        }

        private b() {
            super(o1.DEFAULT_INSTANCE);
        }
    }

    static {
        o1 o1Var = new o1();
        DEFAULT_INSTANCE = o1Var;
        k1.M9(o1.class, o1Var);
    }

    private o1() {
    }

    static void Q9(o1 o1Var, long j10) {
        o1Var.value_ = j10;
    }

    static void R9(o1 o1Var) {
        o1Var.value_ = 0L;
    }

    private void S9() {
        this.value_ = 0L;
    }

    public static o1 T9() {
        return DEFAULT_INSTANCE;
    }

    public static b U9() {
        return (b) DEFAULT_INSTANCE.K8();
    }

    public static b V9(o1 prototype) {
        return (b) DEFAULT_INSTANCE.L8(prototype);
    }

    public static o1 W9(long value) {
        b bVarU9 = U9();
        bVarU9.r9(value);
        return (o1) bVarU9.build();
    }

    public static o1 X9(InputStream input) throws IOException {
        return (o1) k1.u9(DEFAULT_INSTANCE, input);
    }

    public static o1 Y9(InputStream input, u0 extensionRegistry) throws IOException {
        return (o1) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static o1 Z9(u data) throws InvalidProtocolBufferException {
        return (o1) k1.w9(DEFAULT_INSTANCE, data);
    }

    public static o1 aa(u data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (o1) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static o1 ba(z input) throws IOException {
        return (o1) k1.y9(DEFAULT_INSTANCE, input);
    }

    public static o1 ca(z input, u0 extensionRegistry) throws IOException {
        return (o1) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static o1 da(InputStream input) throws IOException {
        return (o1) k1.A9(DEFAULT_INSTANCE, input);
    }

    public static o1 ea(InputStream input, u0 extensionRegistry) throws IOException {
        return (o1) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static o1 fa(ByteBuffer data) throws InvalidProtocolBufferException {
        return (o1) k1.C9(DEFAULT_INSTANCE, data);
    }

    public static o1 ga(ByteBuffer data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (o1) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static o1 ha(byte[] data) throws InvalidProtocolBufferException {
        return (o1) k1.E9(DEFAULT_INSTANCE, data);
    }

    public static o1 ia(byte[] data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (o1) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static f3<o1> ja() {
        return DEFAULT_INSTANCE.p2();
    }

    private void ka(long value) {
        this.value_ = value;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k1
    protected final Object O8(k1.i method, Object arg0, Object arg1) {
        f3 cVar;
        a aVar = null;
        switch (a.f86967a[method.ordinal()]) {
            case 1:
                return new o1();
            case 2:
                return new b(aVar);
            case 3:
                return new l3(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0002", new Object[]{"value_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                f3<o1> f3Var = PARSER;
                if (f3Var != null) {
                    return f3Var;
                }
                synchronized (o1.class) {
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

    @Override // com.google.crypto.tink.shaded.protobuf.p1
    public long getValue() {
        return this.value_;
    }
}