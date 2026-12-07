package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.k1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: SourceContext.java */
/* JADX INFO: loaded from: classes5.dex */
public final class s3 extends k1<s3, b> implements t3 {
    private static final s3 DEFAULT_INSTANCE;
    public static final int FILE_NAME_FIELD_NUMBER = 1;
    private static volatile f3<s3> PARSER;
    private String fileName_ = "";

    /* JADX INFO: compiled from: SourceContext.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f87084a;

        static {
            int[] iArr = new int[k1.i.values().length];
            f87084a = iArr;
            try {
                iArr[k1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f87084a[k1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f87084a[k1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f87084a[k1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f87084a[k1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f87084a[k1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f87084a[k1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: SourceContext.java */
    public static final class b extends k1.b<s3, b> implements t3 {
        /* synthetic */ b(a aVar) {
            this();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.t3
        public u h1() {
            return ((s3) this.f86865b).h1();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.t3
        public String m0() {
            return ((s3) this.f86865b).m0();
        }

        public b q9() {
            g9();
            ((s3) this.f86865b).T9();
            return this;
        }

        public b r9(String value) {
            g9();
            ((s3) this.f86865b).ka(value);
            return this;
        }

        public b s9(u value) {
            g9();
            ((s3) this.f86865b).la(value);
            return this;
        }

        private b() {
            super(s3.DEFAULT_INSTANCE);
        }
    }

    static {
        s3 s3Var = new s3();
        DEFAULT_INSTANCE = s3Var;
        k1.M9(s3.class, s3Var);
    }

    private s3() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T9() {
        this.fileName_ = DEFAULT_INSTANCE.fileName_;
    }

    public static s3 U9() {
        return DEFAULT_INSTANCE;
    }

    public static b V9() {
        return DEFAULT_INSTANCE.K8();
    }

    public static b W9(s3 prototype) {
        return DEFAULT_INSTANCE.L8(prototype);
    }

    public static s3 X9(InputStream input) throws IOException {
        return (s3) k1.u9(DEFAULT_INSTANCE, input);
    }

    public static s3 Y9(InputStream input, u0 extensionRegistry) throws IOException {
        return (s3) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static s3 Z9(u data) throws InvalidProtocolBufferException {
        return (s3) k1.w9(DEFAULT_INSTANCE, data);
    }

    public static s3 aa(u data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (s3) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static s3 ba(z input) throws IOException {
        return (s3) k1.y9(DEFAULT_INSTANCE, input);
    }

    public static s3 ca(z input, u0 extensionRegistry) throws IOException {
        return (s3) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static s3 da(InputStream input) throws IOException {
        return (s3) k1.A9(DEFAULT_INSTANCE, input);
    }

    public static s3 ea(InputStream input, u0 extensionRegistry) throws IOException {
        return (s3) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static s3 fa(ByteBuffer data) throws InvalidProtocolBufferException {
        return (s3) k1.C9(DEFAULT_INSTANCE, data);
    }

    public static s3 ga(ByteBuffer data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (s3) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static s3 ha(byte[] data) throws InvalidProtocolBufferException {
        return (s3) k1.E9(DEFAULT_INSTANCE, data);
    }

    public static s3 ia(byte[] data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (s3) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static f3<s3> ja() {
        return DEFAULT_INSTANCE.p2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ka(String value) {
        value.getClass();
        this.fileName_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void la(u value) {
        com.google.crypto.tink.shaded.protobuf.a.F(value);
        this.fileName_ = value.z0(r1.f86999b);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k1
    protected final Object O8(k1.i method, Object arg0, Object arg1) {
        f3 cVar;
        a aVar = null;
        switch (a.f87084a[method.ordinal()]) {
            case 1:
                return new s3();
            case 2:
                return new b(aVar);
            case 3:
                return new l3(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"fileName_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                f3<s3> f3Var = PARSER;
                if (f3Var != null) {
                    return f3Var;
                }
                synchronized (s3.class) {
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

    @Override // com.google.crypto.tink.shaded.protobuf.t3
    public u h1() {
        return u.z(this.fileName_);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t3
    public String m0() {
        return this.fileName_;
    }
}