package com.google.crypto.tink.proto;

import com.google.crypto.tink.proto.z4;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.shaded.protobuf.a;
import com.google.crypto.tink.shaded.protobuf.k1;
import com.google.crypto.tink.shaded.protobuf.o2;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: JwtRsaSsaPkcs1PrivateKey.java */
/* JADX INFO: loaded from: classes5.dex */
public final class x4 extends com.google.crypto.tink.shaded.protobuf.k1<x4, b> implements y4 {
    public static final int CRT_FIELD_NUMBER = 8;
    private static final x4 DEFAULT_INSTANCE;
    public static final int DP_FIELD_NUMBER = 6;
    public static final int DQ_FIELD_NUMBER = 7;
    public static final int D_FIELD_NUMBER = 3;
    private static volatile com.google.crypto.tink.shaded.protobuf.f3<x4> PARSER = null;
    public static final int PUBLIC_KEY_FIELD_NUMBER = 2;
    public static final int P_FIELD_NUMBER = 4;
    public static final int Q_FIELD_NUMBER = 5;
    public static final int VERSION_FIELD_NUMBER = 1;
    private int bitField0_;
    private com.google.crypto.tink.shaded.protobuf.u crt_;
    private com.google.crypto.tink.shaded.protobuf.u d_;
    private com.google.crypto.tink.shaded.protobuf.u dp_;
    private com.google.crypto.tink.shaded.protobuf.u dq_;
    private com.google.crypto.tink.shaded.protobuf.u p_;
    private z4 publicKey_;
    private com.google.crypto.tink.shaded.protobuf.u q_;
    private int version_;

    /* JADX INFO: compiled from: JwtRsaSsaPkcs1PrivateKey.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86679a;

        static {
            int[] iArr = new int[k1.i.values().length];
            f86679a = iArr;
            try {
                iArr[k1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86679a[k1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86679a[k1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f86679a[k1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f86679a[k1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f86679a[k1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f86679a[k1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: JwtRsaSsaPkcs1PrivateKey.java */
    public static final class b extends k1.b<x4, b> implements y4 {
        /* synthetic */ b(a aVar) {
            this();
        }

        public b A9(com.google.crypto.tink.shaded.protobuf.u value) {
            g9();
            ((x4) this.f86865b).Ha(value);
            return this;
        }

        public b B9(com.google.crypto.tink.shaded.protobuf.u value) {
            g9();
            ((x4) this.f86865b).Ia(value);
            return this;
        }

        public b C9(com.google.crypto.tink.shaded.protobuf.u value) {
            g9();
            ((x4) this.f86865b).Ja(value);
            return this;
        }

        public b D9(com.google.crypto.tink.shaded.protobuf.u value) {
            g9();
            ((x4) this.f86865b).Ka(value);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ o2.a E0(InputStream input) throws IOException {
            E0(input);
            return this;
        }

        public b E9(z4.b builderForValue) {
            g9();
            ((x4) this.f86865b).La(builderForValue.build());
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        public o2.a F4(byte[] data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            I4(data, 0, data.length, extensionRegistry);
            return this;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [com.google.crypto.tink.shaded.protobuf.a$a, com.google.crypto.tink.shaded.protobuf.o2$a] */
        @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ o2.a F5(com.google.crypto.tink.shaded.protobuf.z input) throws IOException {
            return F5(input);
        }

        public b F9(z4 value) {
            g9();
            ((x4) this.f86865b).La(value);
            return this;
        }

        public b G9(com.google.crypto.tink.shaded.protobuf.u value) {
            g9();
            ((x4) this.f86865b).Ma(value);
            return this;
        }

        public b H9(int value) {
            g9();
            x4.Q9((x4) this.f86865b, value);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ o2.a I4(byte[] input, int offset, int length, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            I4(input, offset, length, extensionRegistry);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ com.google.crypto.tink.shaded.protobuf.o2 J1() {
            return J1();
        }

        @Override // com.google.crypto.tink.proto.y4
        public com.google.crypto.tink.shaded.protobuf.u L() {
            return ((x4) this.f86865b).L();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a
        /* JADX INFO: renamed from: N8 */
        public /* bridge */ /* synthetic */ a.AbstractC0915a mo4clone() {
            return clone();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a
        protected a.AbstractC0915a P8(com.google.crypto.tink.shaded.protobuf.a message) {
            l9((com.google.crypto.tink.shaded.protobuf.k1) message);
            return this;
        }

        @Override // com.google.crypto.tink.proto.y4
        public com.google.crypto.tink.shaded.protobuf.u S() {
            return ((x4) this.f86865b).S();
        }

        @Override // com.google.crypto.tink.proto.y4
        public com.google.crypto.tink.shaded.protobuf.u T() {
            return ((x4) this.f86865b).T();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a
        /* JADX INFO: renamed from: T8 */
        public /* bridge */ /* synthetic */ a.AbstractC0915a r7(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            r7(input, extensionRegistry);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.p2
        public /* bridge */ /* synthetic */ com.google.crypto.tink.shaded.protobuf.o2 U0() {
            return U0();
        }

        @Override // com.google.crypto.tink.proto.y4
        public com.google.crypto.tink.shaded.protobuf.u V() {
            return ((x4) this.f86865b).V();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        public o2.a W0(byte[] data) throws InvalidProtocolBufferException {
            return k2(data, 0, data.length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a
        /* JADX INFO: renamed from: Y8 */
        public /* bridge */ /* synthetic */ a.AbstractC0915a k2(byte[] input, int offset, int length) throws InvalidProtocolBufferException {
            return k2(input, offset, length);
        }

        @Override // com.google.crypto.tink.proto.y4
        public com.google.crypto.tink.shaded.protobuf.u Z() {
            return ((x4) this.f86865b).Z();
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [com.google.crypto.tink.shaded.protobuf.a$a, com.google.crypto.tink.shaded.protobuf.o2$a] */
        @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ o2.a Z7(com.google.crypto.tink.shaded.protobuf.o2 other) {
            return Z7(other);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a
        /* JADX INFO: renamed from: Z8 */
        public /* bridge */ /* synthetic */ a.AbstractC0915a I4(byte[] input, int offset, int length, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            I4(input, offset, length, extensionRegistry);
            return this;
        }

        @Override // com.google.crypto.tink.proto.y4
        public com.google.crypto.tink.shaded.protobuf.u a0() {
            return ((x4) this.f86865b).a0();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ com.google.crypto.tink.shaded.protobuf.o2 build() {
            return build();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ o2.a clear() {
            e9();
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ o2.a mo4clone() {
            return clone();
        }

        @Override // com.google.crypto.tink.proto.y4
        public int getVersion() {
            return ((x4) this.f86865b).getVersion();
        }

        @Override // com.google.crypto.tink.proto.y4
        public z4 h() {
            return ((x4) this.f86865b).h();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ o2.a k2(byte[] input, int offset, int length) throws InvalidProtocolBufferException {
            return k2(input, offset, length);
        }

        @Override // com.google.crypto.tink.proto.y4
        public boolean m() {
            return ((x4) this.f86865b).m();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ o2.a q3(com.google.crypto.tink.shaded.protobuf.u data) throws InvalidProtocolBufferException {
            q3(data);
            return this;
        }

        public b q9() {
            g9();
            ((x4) this.f86865b).ha();
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ o2.a r7(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            r7(input, extensionRegistry);
            return this;
        }

        public b r9() {
            g9();
            ((x4) this.f86865b).ia();
            return this;
        }

        public b s9() {
            g9();
            ((x4) this.f86865b).ja();
            return this;
        }

        public b t9() {
            g9();
            ((x4) this.f86865b).ka();
            return this;
        }

        public b u9() {
            g9();
            ((x4) this.f86865b).la();
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ o2.a v5(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            v5(data, extensionRegistry);
            return this;
        }

        public b v9() {
            g9();
            ((x4) this.f86865b).ma();
            return this;
        }

        public b w9() {
            g9();
            ((x4) this.f86865b).na();
            return this;
        }

        public b x9() {
            g9();
            x4.Z9((x4) this.f86865b);
            return this;
        }

        public b y9(z4 value) {
            g9();
            ((x4) this.f86865b).qa(value);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ o2.a z8(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            z8(input, extensionRegistry);
            return this;
        }

        public b z9(com.google.crypto.tink.shaded.protobuf.u value) {
            g9();
            ((x4) this.f86865b).Ga(value);
            return this;
        }

        private b() {
            super(x4.DEFAULT_INSTANCE);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ Object mo4clone() throws CloneNotSupportedException {
            return clone();
        }
    }

    static {
        x4 x4Var = new x4();
        DEFAULT_INSTANCE = x4Var;
        com.google.crypto.tink.shaded.protobuf.k1.M9(x4.class, x4Var);
    }

    private x4() {
        com.google.crypto.tink.shaded.protobuf.u uVar = com.google.crypto.tink.shaded.protobuf.u.f87125f;
        this.d_ = uVar;
        this.p_ = uVar;
        this.q_ = uVar;
        this.dp_ = uVar;
        this.dq_ = uVar;
        this.crt_ = uVar;
    }

    public static x4 Aa(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
        return (x4) com.google.crypto.tink.shaded.protobuf.k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static x4 Ba(ByteBuffer data) throws InvalidProtocolBufferException {
        return (x4) com.google.crypto.tink.shaded.protobuf.k1.C9(DEFAULT_INSTANCE, data);
    }

    public static x4 Ca(ByteBuffer data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (x4) com.google.crypto.tink.shaded.protobuf.k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static x4 Da(byte[] data) throws InvalidProtocolBufferException {
        return (x4) com.google.crypto.tink.shaded.protobuf.k1.E9(DEFAULT_INSTANCE, data);
    }

    public static x4 Ea(byte[] data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (x4) com.google.crypto.tink.shaded.protobuf.k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.crypto.tink.shaded.protobuf.f3<x4> Fa() {
        return DEFAULT_INSTANCE.p2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ga(com.google.crypto.tink.shaded.protobuf.u value) {
        value.getClass();
        this.crt_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ha(com.google.crypto.tink.shaded.protobuf.u value) {
        value.getClass();
        this.d_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ia(com.google.crypto.tink.shaded.protobuf.u value) {
        value.getClass();
        this.dp_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ja(com.google.crypto.tink.shaded.protobuf.u value) {
        value.getClass();
        this.dq_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ka(com.google.crypto.tink.shaded.protobuf.u value) {
        value.getClass();
        this.p_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void La(z4 value) {
        value.getClass();
        this.publicKey_ = value;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ma(com.google.crypto.tink.shaded.protobuf.u value) {
        value.getClass();
        this.q_ = value;
    }

    private void Na(int value) {
        this.version_ = value;
    }

    static void Q9(x4 x4Var, int i10) {
        x4Var.version_ = i10;
    }

    static void Z9(x4 x4Var) {
        x4Var.version_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ha() {
        this.crt_ = DEFAULT_INSTANCE.crt_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ia() {
        this.d_ = DEFAULT_INSTANCE.d_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ja() {
        this.dp_ = DEFAULT_INSTANCE.dp_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ka() {
        this.dq_ = DEFAULT_INSTANCE.dq_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void la() {
        this.p_ = DEFAULT_INSTANCE.p_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ma() {
        this.publicKey_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void na() {
        this.q_ = DEFAULT_INSTANCE.q_;
    }

    private void oa() {
        this.version_ = 0;
    }

    public static x4 pa() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qa(z4 value) {
        value.getClass();
        z4 z4Var = this.publicKey_;
        if (z4Var == null || z4Var == z4.ha()) {
            this.publicKey_ = value;
        } else {
            z4.b bVarKa = z4.ka(this.publicKey_);
            bVarKa.l9(value);
            this.publicKey_ = bVarKa.J1();
        }
        this.bitField0_ |= 1;
    }

    public static b ra() {
        return DEFAULT_INSTANCE.K8();
    }

    public static b sa(x4 prototype) {
        return DEFAULT_INSTANCE.L8(prototype);
    }

    public static x4 ta(InputStream input) throws IOException {
        return (x4) com.google.crypto.tink.shaded.protobuf.k1.u9(DEFAULT_INSTANCE, input);
    }

    public static x4 ua(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
        return (x4) com.google.crypto.tink.shaded.protobuf.k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static x4 va(com.google.crypto.tink.shaded.protobuf.u data) throws InvalidProtocolBufferException {
        return (x4) com.google.crypto.tink.shaded.protobuf.k1.w9(DEFAULT_INSTANCE, data);
    }

    public static x4 wa(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (x4) com.google.crypto.tink.shaded.protobuf.k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static x4 xa(com.google.crypto.tink.shaded.protobuf.z input) throws IOException {
        return (x4) com.google.crypto.tink.shaded.protobuf.k1.y9(DEFAULT_INSTANCE, input);
    }

    public static x4 ya(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
        return (x4) com.google.crypto.tink.shaded.protobuf.k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static x4 za(InputStream input) throws IOException {
        return (x4) com.google.crypto.tink.shaded.protobuf.k1.A9(DEFAULT_INSTANCE, input);
    }

    @Override // com.google.crypto.tink.proto.y4
    public com.google.crypto.tink.shaded.protobuf.u L() {
        return this.d_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k1, com.google.crypto.tink.shaded.protobuf.o2
    public /* bridge */ /* synthetic */ o2.a N1() {
        return N1();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k1
    protected final Object O8(k1.i method, Object arg0, Object arg1) {
        com.google.crypto.tink.shaded.protobuf.f3 cVar;
        a aVar = null;
        switch (a.f86679a[method.ordinal()]) {
            case 1:
                return new x4();
            case 2:
                return new b(aVar);
            case 3:
                return com.google.crypto.tink.shaded.protobuf.k1.q9(DEFAULT_INSTANCE, "\u0000\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n\u0004\n\u0005\n\u0006\n\u0007\n\b\n", new Object[]{"bitField0_", "version_", "publicKey_", "d_", "p_", "q_", "dp_", "dq_", "crt_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.f3<x4> f3Var = PARSER;
                if (f3Var != null) {
                    return f3Var;
                }
                synchronized (x4.class) {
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

    @Override // com.google.crypto.tink.proto.y4
    public com.google.crypto.tink.shaded.protobuf.u S() {
        return this.crt_;
    }

    @Override // com.google.crypto.tink.proto.y4
    public com.google.crypto.tink.shaded.protobuf.u T() {
        return this.dp_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k1, com.google.crypto.tink.shaded.protobuf.p2
    public /* bridge */ /* synthetic */ com.google.crypto.tink.shaded.protobuf.o2 U0() {
        return U0();
    }

    @Override // com.google.crypto.tink.proto.y4
    public com.google.crypto.tink.shaded.protobuf.u V() {
        return this.dq_;
    }

    @Override // com.google.crypto.tink.proto.y4
    public com.google.crypto.tink.shaded.protobuf.u Z() {
        return this.p_;
    }

    @Override // com.google.crypto.tink.proto.y4
    public com.google.crypto.tink.shaded.protobuf.u a0() {
        return this.q_;
    }

    @Override // com.google.crypto.tink.proto.y4
    public int getVersion() {
        return this.version_;
    }

    @Override // com.google.crypto.tink.proto.y4
    public z4 h() {
        z4 z4Var = this.publicKey_;
        return z4Var == null ? z4.ha() : z4Var;
    }

    @Override // com.google.crypto.tink.proto.y4
    public boolean m() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k1, com.google.crypto.tink.shaded.protobuf.o2
    public /* bridge */ /* synthetic */ o2.a u1() {
        return u1();
    }
}