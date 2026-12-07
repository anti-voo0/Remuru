package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.k1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: BytesValue.java */
/* JADX INFO: loaded from: classes5.dex */
public final class v extends k1<v, b> implements w {
    private static final v DEFAULT_INSTANCE;
    private static volatile f3<v> PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 1;
    private u value_ = u.f87125f;

    /* JADX INFO: compiled from: BytesValue.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f87163a;

        static {
            int[] iArr = new int[k1.i.values().length];
            f87163a = iArr;
            try {
                iArr[k1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f87163a[k1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f87163a[k1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f87163a[k1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f87163a[k1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f87163a[k1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f87163a[k1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: BytesValue.java */
    public static final class b extends k1.b<v, b> implements w {
        /* synthetic */ b(a aVar) {
            this();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.w
        public u getValue() {
            return ((v) this.f86865b).getValue();
        }

        public b q9() {
            g9();
            ((v) this.f86865b).S9();
            return this;
        }

        public b r9(u value) {
            g9();
            ((v) this.f86865b).ka(value);
            return this;
        }

        private b() {
            super(v.DEFAULT_INSTANCE);
        }
    }

    static {
        v vVar = new v();
        DEFAULT_INSTANCE = vVar;
        k1.M9(v.class, vVar);
    }

    private v() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S9() {
        this.value_ = DEFAULT_INSTANCE.value_;
    }

    public static v T9() {
        return DEFAULT_INSTANCE;
    }

    public static b U9() {
        return (b) DEFAULT_INSTANCE.K8();
    }

    public static b V9(v prototype) {
        return (b) DEFAULT_INSTANCE.L8(prototype);
    }

    public static v W9(u value) {
        b bVarU9 = U9();
        bVarU9.r9(value);
        return (v) bVarU9.build();
    }

    public static v X9(InputStream input) throws IOException {
        return (v) k1.u9(DEFAULT_INSTANCE, input);
    }

    public static v Y9(InputStream input, u0 extensionRegistry) throws IOException {
        return (v) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static v Z9(u data) throws InvalidProtocolBufferException {
        return (v) k1.w9(DEFAULT_INSTANCE, data);
    }

    public static v aa(u data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (v) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static v ba(z input) throws IOException {
        return (v) k1.y9(DEFAULT_INSTANCE, input);
    }

    public static v ca(z input, u0 extensionRegistry) throws IOException {
        return (v) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static v da(InputStream input) throws IOException {
        return (v) k1.A9(DEFAULT_INSTANCE, input);
    }

    public static v ea(InputStream input, u0 extensionRegistry) throws IOException {
        return (v) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static v fa(ByteBuffer data) throws InvalidProtocolBufferException {
        return (v) k1.C9(DEFAULT_INSTANCE, data);
    }

    public static v ga(ByteBuffer data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (v) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static v ha(byte[] data) throws InvalidProtocolBufferException {
        return (v) k1.E9(DEFAULT_INSTANCE, data);
    }

    public static v ia(byte[] data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (v) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static f3<v> ja() {
        return DEFAULT_INSTANCE.p2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ka(u value) {
        value.getClass();
        this.value_ = value;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k1
    protected final Object O8(k1.i method, Object arg0, Object arg1) {
        f3 cVar;
        a aVar = null;
        switch (a.f87163a[method.ordinal()]) {
            case 1:
                return new v();
            case 2:
                return new b(aVar);
            case 3:
                return new l3(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\n", new Object[]{"value_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                f3<v> f3Var = PARSER;
                if (f3Var != null) {
                    return f3Var;
                }
                synchronized (v.class) {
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

    @Override // com.google.crypto.tink.shaded.protobuf.w
    public u getValue() {
        return this.value_;
    }
}