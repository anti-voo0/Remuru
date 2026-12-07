package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.k1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Duration.java */
/* JADX INFO: loaded from: classes5.dex */
public final class h0 extends k1<h0, b> implements i0 {
    private static final h0 DEFAULT_INSTANCE;
    public static final int NANOS_FIELD_NUMBER = 2;
    private static volatile f3<h0> PARSER = null;
    public static final int SECONDS_FIELD_NUMBER = 1;
    private int nanos_;
    private long seconds_;

    /* JADX INFO: compiled from: Duration.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86838a;

        static {
            int[] iArr = new int[k1.i.values().length];
            f86838a = iArr;
            try {
                iArr[k1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86838a[k1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86838a[k1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f86838a[k1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f86838a[k1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f86838a[k1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f86838a[k1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: Duration.java */
    public static final class b extends k1.b<h0, b> implements i0 {
        /* synthetic */ b(a aVar) {
            this();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i0
        public int D() {
            return ((h0) this.f86865b).D();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.i0
        public long M() {
            return ((h0) this.f86865b).M();
        }

        public b q9() {
            g9();
            h0.T9((h0) this.f86865b);
            return this;
        }

        public b r9() {
            g9();
            h0.R9((h0) this.f86865b);
            return this;
        }

        public b s9(int value) {
            g9();
            h0.S9((h0) this.f86865b, value);
            return this;
        }

        public b t9(long value) {
            g9();
            h0.Q9((h0) this.f86865b, value);
            return this;
        }

        private b() {
            super(h0.DEFAULT_INSTANCE);
        }
    }

    static {
        h0 h0Var = new h0();
        DEFAULT_INSTANCE = h0Var;
        k1.M9(h0.class, h0Var);
    }

    private h0() {
    }

    static void Q9(h0 h0Var, long j10) {
        h0Var.seconds_ = j10;
    }

    static void R9(h0 h0Var) {
        h0Var.seconds_ = 0L;
    }

    static void S9(h0 h0Var, int i10) {
        h0Var.nanos_ = i10;
    }

    static void T9(h0 h0Var) {
        h0Var.nanos_ = 0;
    }

    private void U9() {
        this.nanos_ = 0;
    }

    private void V9() {
        this.seconds_ = 0L;
    }

    public static h0 W9() {
        return DEFAULT_INSTANCE;
    }

    public static b X9() {
        return DEFAULT_INSTANCE.K8();
    }

    public static b Y9(h0 prototype) {
        return DEFAULT_INSTANCE.L8(prototype);
    }

    public static h0 Z9(InputStream input) throws IOException {
        return (h0) k1.u9(DEFAULT_INSTANCE, input);
    }

    public static h0 aa(InputStream input, u0 extensionRegistry) throws IOException {
        return (h0) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static h0 ba(u data) throws InvalidProtocolBufferException {
        return (h0) k1.w9(DEFAULT_INSTANCE, data);
    }

    public static h0 ca(u data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (h0) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static h0 da(z input) throws IOException {
        return (h0) k1.y9(DEFAULT_INSTANCE, input);
    }

    public static h0 ea(z input, u0 extensionRegistry) throws IOException {
        return (h0) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static h0 fa(InputStream input) throws IOException {
        return (h0) k1.A9(DEFAULT_INSTANCE, input);
    }

    public static h0 ga(InputStream input, u0 extensionRegistry) throws IOException {
        return (h0) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static h0 ha(ByteBuffer data) throws InvalidProtocolBufferException {
        return (h0) k1.C9(DEFAULT_INSTANCE, data);
    }

    public static h0 ia(ByteBuffer data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (h0) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static h0 ja(byte[] data) throws InvalidProtocolBufferException {
        return (h0) k1.E9(DEFAULT_INSTANCE, data);
    }

    public static h0 ka(byte[] data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (h0) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static f3<h0> la() {
        return DEFAULT_INSTANCE.p2();
    }

    private void ma(int value) {
        this.nanos_ = value;
    }

    private void na(long value) {
        this.seconds_ = value;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.i0
    public int D() {
        return this.nanos_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.i0
    public long M() {
        return this.seconds_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k1
    protected final Object O8(k1.i method, Object arg0, Object arg1) {
        f3 cVar;
        a aVar = null;
        switch (a.f86838a[method.ordinal()]) {
            case 1:
                return new h0();
            case 2:
                return new b(aVar);
            case 3:
                return new l3(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0004", new Object[]{"seconds_", "nanos_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                f3<h0> f3Var = PARSER;
                if (f3Var != null) {
                    return f3Var;
                }
                synchronized (h0.class) {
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
}