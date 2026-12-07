package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.k1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Mixin.java */
/* JADX INFO: loaded from: classes5.dex */
public final class v2 extends k1<v2, b> implements w2 {
    private static final v2 DEFAULT_INSTANCE;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile f3<v2> PARSER = null;
    public static final int ROOT_FIELD_NUMBER = 2;
    private String name_ = "";
    private String root_ = "";

    /* JADX INFO: compiled from: Mixin.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f87164a;

        static {
            int[] iArr = new int[k1.i.values().length];
            f87164a = iArr;
            try {
                iArr[k1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f87164a[k1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f87164a[k1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f87164a[k1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f87164a[k1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f87164a[k1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f87164a[k1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: Mixin.java */
    public static final class b extends k1.b<v2, b> implements w2 {
        /* synthetic */ b(a aVar) {
            this();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.w2
        public u b() {
            return ((v2) this.f86865b).b();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.w2
        public String getName() {
            return ((v2) this.f86865b).getName();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.w2
        public String getRoot() {
            return ((v2) this.f86865b).getRoot();
        }

        public b q9() {
            g9();
            ((v2) this.f86865b).W9();
            return this;
        }

        public b r9() {
            g9();
            ((v2) this.f86865b).X9();
            return this;
        }

        public b s9(String value) {
            g9();
            ((v2) this.f86865b).oa(value);
            return this;
        }

        public b t9(u value) {
            g9();
            ((v2) this.f86865b).pa(value);
            return this;
        }

        public b u9(String value) {
            g9();
            ((v2) this.f86865b).qa(value);
            return this;
        }

        public b v9(u value) {
            g9();
            ((v2) this.f86865b).ra(value);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.w2
        public u w0() {
            return ((v2) this.f86865b).w0();
        }

        private b() {
            super(v2.DEFAULT_INSTANCE);
        }
    }

    static {
        v2 v2Var = new v2();
        DEFAULT_INSTANCE = v2Var;
        k1.M9(v2.class, v2Var);
    }

    private v2() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W9() {
        this.name_ = DEFAULT_INSTANCE.name_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X9() {
        this.root_ = DEFAULT_INSTANCE.root_;
    }

    public static v2 Y9() {
        return DEFAULT_INSTANCE;
    }

    public static b Z9() {
        return DEFAULT_INSTANCE.K8();
    }

    public static b aa(v2 prototype) {
        return DEFAULT_INSTANCE.L8(prototype);
    }

    public static v2 ba(InputStream input) throws IOException {
        return (v2) k1.u9(DEFAULT_INSTANCE, input);
    }

    public static v2 ca(InputStream input, u0 extensionRegistry) throws IOException {
        return (v2) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static v2 da(u data) throws InvalidProtocolBufferException {
        return (v2) k1.w9(DEFAULT_INSTANCE, data);
    }

    public static v2 ea(u data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (v2) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static v2 fa(z input) throws IOException {
        return (v2) k1.y9(DEFAULT_INSTANCE, input);
    }

    public static v2 ga(z input, u0 extensionRegistry) throws IOException {
        return (v2) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static v2 ha(InputStream input) throws IOException {
        return (v2) k1.A9(DEFAULT_INSTANCE, input);
    }

    public static v2 ia(InputStream input, u0 extensionRegistry) throws IOException {
        return (v2) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static v2 ja(ByteBuffer data) throws InvalidProtocolBufferException {
        return (v2) k1.C9(DEFAULT_INSTANCE, data);
    }

    public static v2 ka(ByteBuffer data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (v2) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static v2 la(byte[] data) throws InvalidProtocolBufferException {
        return (v2) k1.E9(DEFAULT_INSTANCE, data);
    }

    public static v2 ma(byte[] data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (v2) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static f3<v2> na() {
        return DEFAULT_INSTANCE.p2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oa(String value) {
        value.getClass();
        this.name_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pa(u value) {
        com.google.crypto.tink.shaded.protobuf.a.F(value);
        this.name_ = value.z0(r1.f86999b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qa(String value) {
        value.getClass();
        this.root_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ra(u value) {
        com.google.crypto.tink.shaded.protobuf.a.F(value);
        this.root_ = value.z0(r1.f86999b);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k1
    protected final Object O8(k1.i method, Object arg0, Object arg1) {
        f3 cVar;
        a aVar = null;
        switch (a.f87164a[method.ordinal()]) {
            case 1:
                return new v2();
            case 2:
                return new b(aVar);
            case 3:
                return new l3(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"name_", "root_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                f3<v2> f3Var = PARSER;
                if (f3Var != null) {
                    return f3Var;
                }
                synchronized (v2.class) {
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

    @Override // com.google.crypto.tink.shaded.protobuf.w2
    public u b() {
        return u.z(this.name_);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.w2
    public String getName() {
        return this.name_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.w2
    public String getRoot() {
        return this.root_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.w2
    public u w0() {
        return u.z(this.root_);
    }
}