package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.k1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: StringValue.java */
/* JADX INFO: loaded from: classes5.dex */
public final class v3 extends k1<v3, b> implements w3 {
    private static final v3 DEFAULT_INSTANCE;
    private static volatile f3<v3> PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 1;
    private String value_ = "";

    /* JADX INFO: compiled from: StringValue.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f87165a;

        static {
            int[] iArr = new int[k1.i.values().length];
            f87165a = iArr;
            try {
                iArr[k1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f87165a[k1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f87165a[k1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f87165a[k1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f87165a[k1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f87165a[k1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f87165a[k1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: StringValue.java */
    public static final class b extends k1.b<v3, b> implements w3 {
        /* synthetic */ b(a aVar) {
            this();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.w3
        public String getValue() {
            return ((v3) this.f86865b).getValue();
        }

        public b q9() {
            g9();
            ((v3) this.f86865b).T9();
            return this;
        }

        public b r9(String value) {
            g9();
            ((v3) this.f86865b).la(value);
            return this;
        }

        public b s9(u value) {
            g9();
            ((v3) this.f86865b).ma(value);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.w3
        public u x() {
            return ((v3) this.f86865b).x();
        }

        private b() {
            super(v3.DEFAULT_INSTANCE);
        }
    }

    static {
        v3 v3Var = new v3();
        DEFAULT_INSTANCE = v3Var;
        k1.M9(v3.class, v3Var);
    }

    private v3() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T9() {
        this.value_ = DEFAULT_INSTANCE.value_;
    }

    public static v3 U9() {
        return DEFAULT_INSTANCE;
    }

    public static b V9() {
        return (b) DEFAULT_INSTANCE.K8();
    }

    public static b W9(v3 prototype) {
        return (b) DEFAULT_INSTANCE.L8(prototype);
    }

    public static v3 X9(String value) {
        b bVarV9 = V9();
        bVarV9.r9(value);
        return (v3) bVarV9.build();
    }

    public static v3 Y9(InputStream input) throws IOException {
        return (v3) k1.u9(DEFAULT_INSTANCE, input);
    }

    public static v3 Z9(InputStream input, u0 extensionRegistry) throws IOException {
        return (v3) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static v3 aa(u data) throws InvalidProtocolBufferException {
        return (v3) k1.w9(DEFAULT_INSTANCE, data);
    }

    public static v3 ba(u data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (v3) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static v3 ca(z input) throws IOException {
        return (v3) k1.y9(DEFAULT_INSTANCE, input);
    }

    public static v3 da(z input, u0 extensionRegistry) throws IOException {
        return (v3) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static v3 ea(InputStream input) throws IOException {
        return (v3) k1.A9(DEFAULT_INSTANCE, input);
    }

    public static v3 fa(InputStream input, u0 extensionRegistry) throws IOException {
        return (v3) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static v3 ga(ByteBuffer data) throws InvalidProtocolBufferException {
        return (v3) k1.C9(DEFAULT_INSTANCE, data);
    }

    public static v3 ha(ByteBuffer data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (v3) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static v3 ia(byte[] data) throws InvalidProtocolBufferException {
        return (v3) k1.E9(DEFAULT_INSTANCE, data);
    }

    public static v3 ja(byte[] data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (v3) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static f3<v3> ka() {
        return DEFAULT_INSTANCE.p2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void la(String value) {
        value.getClass();
        this.value_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ma(u value) {
        com.google.crypto.tink.shaded.protobuf.a.F(value);
        this.value_ = value.z0(r1.f86999b);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k1
    protected final Object O8(k1.i method, Object arg0, Object arg1) {
        f3 cVar;
        a aVar = null;
        switch (a.f87165a[method.ordinal()]) {
            case 1:
                return new v3();
            case 2:
                return new b(aVar);
            case 3:
                return new l3(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"value_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                f3<v3> f3Var = PARSER;
                if (f3Var != null) {
                    return f3Var;
                }
                synchronized (v3.class) {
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

    @Override // com.google.crypto.tink.shaded.protobuf.w3
    public String getValue() {
        return this.value_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.w3
    public u x() {
        return u.z(this.value_);
    }
}