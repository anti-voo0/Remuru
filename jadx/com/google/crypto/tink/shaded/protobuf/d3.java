package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.f;
import com.google.crypto.tink.shaded.protobuf.k1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Option.java */
/* JADX INFO: loaded from: classes5.dex */
public final class d3 extends k1<d3, b> implements e3 {
    private static final d3 DEFAULT_INSTANCE;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile f3<d3> PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 2;
    private int bitField0_;
    private String name_ = "";
    private f value_;

    /* JADX INFO: compiled from: Option.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86804a;

        static {
            int[] iArr = new int[k1.i.values().length];
            f86804a = iArr;
            try {
                iArr[k1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86804a[k1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86804a[k1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f86804a[k1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f86804a[k1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f86804a[k1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f86804a[k1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: Option.java */
    public static final class b extends k1.b<d3, b> implements e3 {
        /* synthetic */ b(a aVar) {
            this();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.e3
        public u b() {
            return ((d3) this.f86865b).b();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.e3
        public String getName() {
            return ((d3) this.f86865b).getName();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.e3
        public f getValue() {
            return ((d3) this.f86865b).getValue();
        }

        public b q9() {
            g9();
            ((d3) this.f86865b).W9();
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.e3
        public boolean r0() {
            return ((d3) this.f86865b).r0();
        }

        public b r9() {
            g9();
            ((d3) this.f86865b).X9();
            return this;
        }

        public b s9(f value) {
            g9();
            ((d3) this.f86865b).Z9(value);
            return this;
        }

        public b t9(String value) {
            g9();
            ((d3) this.f86865b).pa(value);
            return this;
        }

        public b u9(u value) {
            g9();
            ((d3) this.f86865b).qa(value);
            return this;
        }

        public b v9(f.b builderForValue) {
            g9();
            ((d3) this.f86865b).ra(builderForValue.build());
            return this;
        }

        public b w9(f value) {
            g9();
            ((d3) this.f86865b).ra(value);
            return this;
        }

        private b() {
            super(d3.DEFAULT_INSTANCE);
        }
    }

    static {
        d3 d3Var = new d3();
        DEFAULT_INSTANCE = d3Var;
        k1.M9(d3.class, d3Var);
    }

    private d3() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W9() {
        this.name_ = DEFAULT_INSTANCE.name_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X9() {
        this.value_ = null;
        this.bitField0_ &= -2;
    }

    public static d3 Y9() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z9(f value) {
        value.getClass();
        f fVar = this.value_;
        if (fVar == null || fVar == f.X9()) {
            this.value_ = value;
        } else {
            f.b bVarZ9 = f.Z9(this.value_);
            bVarZ9.l9(value);
            this.value_ = bVarZ9.J1();
        }
        this.bitField0_ |= 1;
    }

    public static b aa() {
        return DEFAULT_INSTANCE.K8();
    }

    public static b ba(d3 prototype) {
        return DEFAULT_INSTANCE.L8(prototype);
    }

    public static d3 ca(InputStream input) throws IOException {
        return (d3) k1.u9(DEFAULT_INSTANCE, input);
    }

    public static d3 da(InputStream input, u0 extensionRegistry) throws IOException {
        return (d3) k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static d3 ea(u data) throws InvalidProtocolBufferException {
        return (d3) k1.w9(DEFAULT_INSTANCE, data);
    }

    public static d3 fa(u data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (d3) k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static d3 ga(z input) throws IOException {
        return (d3) k1.y9(DEFAULT_INSTANCE, input);
    }

    public static d3 ha(z input, u0 extensionRegistry) throws IOException {
        return (d3) k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static d3 ia(InputStream input) throws IOException {
        return (d3) k1.A9(DEFAULT_INSTANCE, input);
    }

    public static d3 ja(InputStream input, u0 extensionRegistry) throws IOException {
        return (d3) k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static d3 ka(ByteBuffer data) throws InvalidProtocolBufferException {
        return (d3) k1.C9(DEFAULT_INSTANCE, data);
    }

    public static d3 la(ByteBuffer data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (d3) k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static d3 ma(byte[] data) throws InvalidProtocolBufferException {
        return (d3) k1.E9(DEFAULT_INSTANCE, data);
    }

    public static d3 na(byte[] data, u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (d3) k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static f3<d3> oa() {
        return DEFAULT_INSTANCE.p2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pa(String value) {
        value.getClass();
        this.name_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qa(u value) {
        com.google.crypto.tink.shaded.protobuf.a.F(value);
        this.name_ = value.z0(r1.f86999b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ra(f value) {
        value.getClass();
        this.value_ = value;
        this.bitField0_ |= 1;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k1
    protected final Object O8(k1.i method, Object arg0, Object arg1) {
        f3 cVar;
        a aVar = null;
        switch (a.f86804a[method.ordinal()]) {
            case 1:
                return new d3();
            case 2:
                return new b(aVar);
            case 3:
                return new l3(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000", new Object[]{"bitField0_", "name_", "value_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                f3<d3> f3Var = PARSER;
                if (f3Var != null) {
                    return f3Var;
                }
                synchronized (d3.class) {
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

    @Override // com.google.crypto.tink.shaded.protobuf.e3
    public u b() {
        return u.z(this.name_);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e3
    public String getName() {
        return this.name_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e3
    public f getValue() {
        f fVar = this.value_;
        return fVar == null ? f.X9() : fVar;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e3
    public boolean r0() {
        return (this.bitField0_ & 1) != 0;
    }
}