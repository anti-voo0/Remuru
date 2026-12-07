package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.k1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Any.java */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends k1<f, b> implements g {
    private static final f DEFAULT_INSTANCE;
    private static volatile f3<f> PARSER = null;
    public static final int TYPE_URL_FIELD_NUMBER = 1;
    public static final int VALUE_FIELD_NUMBER = 2;
    private String typeUrl_ = "";
    private u value_ = u.f87125f;

    /* JADX INFO: compiled from: Any.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86822a;

        static {
            int[] iArr = new int[k1.i.values().length];
            f86822a = iArr;
            try {
                iArr[k1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86822a[k1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86822a[k1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f86822a[k1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f86822a[k1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f86822a[k1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f86822a[k1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: Any.java */
    public static final class b extends k1.b<f, b> implements g {
        /* synthetic */ b(a aVar) {
            this();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.g
        public u getValue() {
            return ((f) this.f86865b).getValue();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.g
        public u q() {
            return ((f) this.f86865b).q();
        }

        public b q9() {
            g9();
            ((f) this.f86865b).V9();
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.g
        public String r() {
            return ((f) this.f86865b).r();
        }

        public b r9() {
            g9();
            ((f) this.f86865b).W9();
            return this;
        }

        public b s9(String value) {
            g9();
            ((f) this.f86865b).na(value);
            return this;
        }

        public b t9(u value) {
            g9();
            ((f) this.f86865b).oa(value);
            return this;
        }

        public b u9(u value) {
            g9();
            ((f) this.f86865b).pa(value);
            return this;
        }

        private b() {
            super(f.DEFAULT_INSTANCE);
        }
    }

    static {
        f fVar = new f();
        DEFAULT_INSTANCE = fVar;
        k1.M9(f.class, fVar);
    }

    private f() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V9() {
        this.typeUrl_ = DEFAULT_INSTANCE.typeUrl_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W9() {
        this.value_ = DEFAULT_INSTANCE.value_;
    }

    public static f X9() {
        return DEFAULT_INSTANCE;
    }

    public static b Y9() {
        return DEFAULT_INSTANCE.K8();
    }

    public static b Z9(f prototype) {
        return DEFAULT_INSTANCE.L8(prototype);
    }

    public static f aa(InputStream input) throws IOException {
        return (f) k1.u9(DEFAULT_INSTANCE, input);
    }

    public static f ba(InputStream input, u0 extensionRegistry) throws IOException {
        return (f) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static f ca(u data) throws InvalidProtocolBufferException {
        return (f) k1.w9(DEFAULT_INSTANCE, data);
    }

    public static f da(u data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (f) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static f ea(z input) throws IOException {
        return (f) k1.y9(DEFAULT_INSTANCE, input);
    }

    public static f fa(z input, u0 extensionRegistry) throws IOException {
        return (f) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static f ga(InputStream input) throws IOException {
        return (f) k1.A9(DEFAULT_INSTANCE, input);
    }

    public static f ha(InputStream input, u0 extensionRegistry) throws IOException {
        return (f) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static f ia(ByteBuffer data) throws InvalidProtocolBufferException {
        return (f) k1.C9(DEFAULT_INSTANCE, data);
    }

    public static f ja(ByteBuffer data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (f) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static f ka(byte[] data) throws InvalidProtocolBufferException {
        return (f) k1.E9(DEFAULT_INSTANCE, data);
    }

    public static f la(byte[] data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (f) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static f3<f> ma() {
        return DEFAULT_INSTANCE.p2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void na(String value) {
        value.getClass();
        this.typeUrl_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oa(u value) {
        com.google.crypto.tink.shaded.protobuf.a.F(value);
        this.typeUrl_ = value.z0(r1.f86999b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pa(u value) {
        value.getClass();
        this.value_ = value;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k1
    protected final Object O8(k1.i method, Object arg0, Object arg1) {
        f3 cVar;
        a aVar = null;
        switch (a.f86822a[method.ordinal()]) {
            case 1:
                return new f();
            case 2:
                return new b(aVar);
            case 3:
                return new l3(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\n", new Object[]{"typeUrl_", "value_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                f3<f> f3Var = PARSER;
                if (f3Var != null) {
                    return f3Var;
                }
                synchronized (f.class) {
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

    @Override // com.google.crypto.tink.shaded.protobuf.g
    public u getValue() {
        return this.value_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.g
    public u q() {
        return u.z(this.typeUrl_);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.g
    public String r() {
        return this.typeUrl_;
    }
}