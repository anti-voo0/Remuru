package com.google.crypto.tink.proto;

import com.google.crypto.tink.proto.a2;
import com.google.crypto.tink.proto.l2;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.shaded.protobuf.a;
import com.google.crypto.tink.shaded.protobuf.k1;
import com.google.crypto.tink.shaded.protobuf.o2;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: EciesAeadHkdfParams.java */
/* JADX INFO: loaded from: classes5.dex */
public final class f2 extends com.google.crypto.tink.shaded.protobuf.k1<f2, b> implements g2 {
    private static final f2 DEFAULT_INSTANCE;
    public static final int DEM_PARAMS_FIELD_NUMBER = 2;
    public static final int EC_POINT_FORMAT_FIELD_NUMBER = 3;
    public static final int KEM_PARAMS_FIELD_NUMBER = 1;
    private static volatile com.google.crypto.tink.shaded.protobuf.f3<f2> PARSER;
    private int bitField0_;
    private a2 demParams_;
    private int ecPointFormat_;
    private l2 kemParams_;

    /* JADX INFO: compiled from: EciesAeadHkdfParams.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86604a;

        static {
            int[] iArr = new int[k1.i.values().length];
            f86604a = iArr;
            try {
                iArr[k1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86604a[k1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86604a[k1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f86604a[k1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f86604a[k1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f86604a[k1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f86604a[k1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: EciesAeadHkdfParams.java */
    public static final class b extends k1.b<f2, b> implements g2 {
        /* synthetic */ b(a aVar) {
            this();
        }

        public b A9(l2 value) {
            g9();
            ((f2) this.f86865b).xa(value);
            return this;
        }

        @Override // com.google.crypto.tink.proto.g2
        public a2 C4() {
            return ((f2) this.f86865b).C4();
        }

        @Override // com.google.crypto.tink.proto.g2
        public boolean D4() {
            return ((f2) this.f86865b).D4();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ o2.a E0(InputStream input) throws IOException {
            E0(input);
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

        @Override // com.google.crypto.tink.proto.g2
        public boolean F6() {
            return ((f2) this.f86865b).F6();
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

        @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        public o2.a W0(byte[] data) throws InvalidProtocolBufferException {
            return k2(data, 0, data.length);
        }

        @Override // com.google.crypto.tink.proto.g2
        public p1 X6() {
            return ((f2) this.f86865b).X6();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a
        /* JADX INFO: renamed from: Y8 */
        public /* bridge */ /* synthetic */ a.AbstractC0915a k2(byte[] input, int offset, int length) throws InvalidProtocolBufferException {
            return k2(input, offset, length);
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

        @Override // com.google.crypto.tink.proto.g2
        public l2 j6() {
            return ((f2) this.f86865b).j6();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ o2.a k2(byte[] input, int offset, int length) throws InvalidProtocolBufferException {
            return k2(input, offset, length);
        }

        @Override // com.google.crypto.tink.proto.g2
        public int m7() {
            return ((f2) this.f86865b).m7();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ o2.a q3(com.google.crypto.tink.shaded.protobuf.u data) throws InvalidProtocolBufferException {
            q3(data);
            return this;
        }

        public b q9() {
            g9();
            ((f2) this.f86865b).Z9();
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ o2.a r7(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            r7(input, extensionRegistry);
            return this;
        }

        public b r9() {
            g9();
            f2.Y9((f2) this.f86865b);
            return this;
        }

        public b s9() {
            g9();
            ((f2) this.f86865b).ba();
            return this;
        }

        public b t9(a2 value) {
            g9();
            ((f2) this.f86865b).da(value);
            return this;
        }

        public b u9(l2 value) {
            g9();
            ((f2) this.f86865b).ea(value);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ o2.a v5(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
            v5(data, extensionRegistry);
            return this;
        }

        public b v9(a2.b builderForValue) {
            g9();
            ((f2) this.f86865b).ua(builderForValue.build());
            return this;
        }

        public b w9(a2 value) {
            g9();
            ((f2) this.f86865b).ua(value);
            return this;
        }

        public b x9(p1 value) {
            g9();
            ((f2) this.f86865b).va(value);
            return this;
        }

        public b y9(int value) {
            g9();
            f2.W9((f2) this.f86865b, value);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a, com.google.crypto.tink.shaded.protobuf.o2.a
        public /* bridge */ /* synthetic */ o2.a z8(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
            z8(input, extensionRegistry);
            return this;
        }

        public b z9(l2.b builderForValue) {
            g9();
            ((f2) this.f86865b).xa(builderForValue.build());
            return this;
        }

        private b() {
            super(f2.DEFAULT_INSTANCE);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.k1.b, com.google.crypto.tink.shaded.protobuf.a.AbstractC0915a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ Object mo4clone() throws CloneNotSupportedException {
            return clone();
        }
    }

    static {
        f2 f2Var = new f2();
        DEFAULT_INSTANCE = f2Var;
        com.google.crypto.tink.shaded.protobuf.k1.M9(f2.class, f2Var);
    }

    private f2() {
    }

    static void W9(f2 f2Var, int i10) {
        f2Var.ecPointFormat_ = i10;
    }

    static void Y9(f2 f2Var) {
        f2Var.ecPointFormat_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z9() {
        this.demParams_ = null;
        this.bitField0_ &= -3;
    }

    private void aa() {
        this.ecPointFormat_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ba() {
        this.kemParams_ = null;
        this.bitField0_ &= -2;
    }

    public static f2 ca() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void da(a2 value) {
        value.getClass();
        a2 a2Var = this.demParams_;
        if (a2Var == null || a2Var == a2.U9()) {
            this.demParams_ = value;
        } else {
            a2.b bVarX9 = a2.X9(this.demParams_);
            bVarX9.l9(value);
            this.demParams_ = bVarX9.J1();
        }
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ea(l2 value) {
        value.getClass();
        l2 l2Var = this.kemParams_;
        if (l2Var == null || l2Var == l2.ba()) {
            this.kemParams_ = value;
        } else {
            l2.b bVarDa = l2.da(this.kemParams_);
            bVarDa.l9(value);
            this.kemParams_ = bVarDa.J1();
        }
        this.bitField0_ |= 1;
    }

    public static b fa() {
        return DEFAULT_INSTANCE.K8();
    }

    public static b ga(f2 prototype) {
        return DEFAULT_INSTANCE.L8(prototype);
    }

    public static f2 ha(InputStream input) throws IOException {
        return (f2) com.google.crypto.tink.shaded.protobuf.k1.u9(DEFAULT_INSTANCE, input);
    }

    public static f2 ia(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
        return (f2) com.google.crypto.tink.shaded.protobuf.k1.v9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static f2 ja(com.google.crypto.tink.shaded.protobuf.u data) throws InvalidProtocolBufferException {
        return (f2) com.google.crypto.tink.shaded.protobuf.k1.w9(DEFAULT_INSTANCE, data);
    }

    public static f2 ka(com.google.crypto.tink.shaded.protobuf.u data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (f2) com.google.crypto.tink.shaded.protobuf.k1.x9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static f2 la(com.google.crypto.tink.shaded.protobuf.z input) throws IOException {
        return (f2) com.google.crypto.tink.shaded.protobuf.k1.y9(DEFAULT_INSTANCE, input);
    }

    public static f2 ma(com.google.crypto.tink.shaded.protobuf.z input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
        return (f2) com.google.crypto.tink.shaded.protobuf.k1.z9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static f2 na(InputStream input) throws IOException {
        return (f2) com.google.crypto.tink.shaded.protobuf.k1.A9(DEFAULT_INSTANCE, input);
    }

    public static f2 oa(InputStream input, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws IOException {
        return (f2) com.google.crypto.tink.shaded.protobuf.k1.B9(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static f2 pa(ByteBuffer data) throws InvalidProtocolBufferException {
        return (f2) com.google.crypto.tink.shaded.protobuf.k1.C9(DEFAULT_INSTANCE, data);
    }

    public static f2 qa(ByteBuffer data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (f2) com.google.crypto.tink.shaded.protobuf.k1.D9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static f2 ra(byte[] data) throws InvalidProtocolBufferException {
        return (f2) com.google.crypto.tink.shaded.protobuf.k1.E9(DEFAULT_INSTANCE, data);
    }

    public static f2 sa(byte[] data, com.google.crypto.tink.shaded.protobuf.u0 extensionRegistry) throws InvalidProtocolBufferException {
        return (f2) com.google.crypto.tink.shaded.protobuf.k1.F9(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static com.google.crypto.tink.shaded.protobuf.f3<f2> ta() {
        return DEFAULT_INSTANCE.p2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ua(a2 value) {
        value.getClass();
        this.demParams_ = value;
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void va(p1 value) {
        this.ecPointFormat_ = value.getNumber();
    }

    private void wa(int value) {
        this.ecPointFormat_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xa(l2 value) {
        value.getClass();
        this.kemParams_ = value;
        this.bitField0_ |= 1;
    }

    @Override // com.google.crypto.tink.proto.g2
    public a2 C4() {
        a2 a2Var = this.demParams_;
        return a2Var == null ? a2.U9() : a2Var;
    }

    @Override // com.google.crypto.tink.proto.g2
    public boolean D4() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.crypto.tink.proto.g2
    public boolean F6() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k1, com.google.crypto.tink.shaded.protobuf.o2
    public /* bridge */ /* synthetic */ o2.a N1() {
        return N1();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k1
    protected final Object O8(k1.i method, Object arg0, Object arg1) {
        com.google.crypto.tink.shaded.protobuf.f3 cVar;
        a aVar = null;
        switch (a.f86604a[method.ordinal()]) {
            case 1:
                return new f2();
            case 2:
                return new b(aVar);
            case 3:
                return com.google.crypto.tink.shaded.protobuf.k1.q9(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\f", new Object[]{"bitField0_", "kemParams_", "demParams_", "ecPointFormat_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.crypto.tink.shaded.protobuf.f3<f2> f3Var = PARSER;
                if (f3Var != null) {
                    return f3Var;
                }
                synchronized (f2.class) {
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

    @Override // com.google.crypto.tink.shaded.protobuf.k1, com.google.crypto.tink.shaded.protobuf.p2
    public /* bridge */ /* synthetic */ com.google.crypto.tink.shaded.protobuf.o2 U0() {
        return U0();
    }

    @Override // com.google.crypto.tink.proto.g2
    public p1 X6() {
        p1 p1VarA = p1.a(this.ecPointFormat_);
        return p1VarA == null ? p1.UNRECOGNIZED : p1VarA;
    }

    @Override // com.google.crypto.tink.proto.g2
    public l2 j6() {
        l2 l2Var = this.kemParams_;
        return l2Var == null ? l2.ba() : l2Var;
    }

    @Override // com.google.crypto.tink.proto.g2
    public int m7() {
        return this.ecPointFormat_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k1, com.google.crypto.tink.shaded.protobuf.o2
    public /* bridge */ /* synthetic */ o2.a u1() {
        return u1();
    }
}