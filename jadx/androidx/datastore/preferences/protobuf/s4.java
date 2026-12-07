package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.i1;
import androidx.datastore.preferences.protobuf.w3;
import androidx.datastore.preferences.protobuf.x1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Value.java */
/* JADX INFO: loaded from: classes2.dex */
public final class s4 extends i1<s4, b> implements t4 {
    public static final int BOOL_VALUE_FIELD_NUMBER = 4;
    private static final s4 DEFAULT_INSTANCE;
    public static final int LIST_VALUE_FIELD_NUMBER = 6;
    public static final int NULL_VALUE_FIELD_NUMBER = 1;
    public static final int NUMBER_VALUE_FIELD_NUMBER = 2;
    private static volatile d3<s4> PARSER = null;
    public static final int STRING_VALUE_FIELD_NUMBER = 3;
    public static final int STRUCT_VALUE_FIELD_NUMBER = 5;
    private int kindCase_ = 0;
    private Object kind_;

    /* JADX INFO: compiled from: Value.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f45127a;

        static {
            int[] iArr = new int[i1.i.values().length];
            f45127a = iArr;
            try {
                iArr[i1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f45127a[i1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f45127a[i1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f45127a[i1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f45127a[i1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f45127a[i1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f45127a[i1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: Value.java */
    public static final class b extends i1.b<s4, b> implements t4 {
        /* synthetic */ b(a aVar) {
            this();
        }

        public b E1() {
            S0();
            ((s4) this.f44872b).b3();
            return this;
        }

        public b H1(x1 x1Var) {
            S0();
            ((s4) this.f44872b).d3(x1Var);
            return this;
        }

        public b L1(w3 w3Var) {
            S0();
            ((s4) this.f44872b).e3(w3Var);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.t4
        public boolean O0() {
            return ((s4) this.f44872b).O0();
        }

        public b O1(boolean z10) {
            S0();
            ((s4) this.f44872b).u3(z10);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.t4
        public w P1() {
            return ((s4) this.f44872b).P1();
        }

        @Override // androidx.datastore.preferences.protobuf.t4
        public x1 Q0() {
            return ((s4) this.f44872b).Q0();
        }

        @Override // androidx.datastore.preferences.protobuf.t4
        public w3 Q1() {
            return ((s4) this.f44872b).Q1();
        }

        @Override // androidx.datastore.preferences.protobuf.t4
        public c R1() {
            return ((s4) this.f44872b).R1();
        }

        public b T1(x1.b bVar) {
            S0();
            ((s4) this.f44872b).v3(bVar);
            return this;
        }

        public b U1(x1 x1Var) {
            S0();
            ((s4) this.f44872b).w3(x1Var);
            return this;
        }

        public b V1(z2 z2Var) {
            S0();
            ((s4) this.f44872b).x3(z2Var);
            return this;
        }

        public b a2(int i10) {
            S0();
            ((s4) this.f44872b).y3(i10);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.t4
        public double c2() {
            return ((s4) this.f44872b).c2();
        }

        public b d2(double d10) {
            S0();
            ((s4) this.f44872b).z3(d10);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.t4
        public boolean e1() {
            return ((s4) this.f44872b).e1();
        }

        public b e2(String str) {
            S0();
            ((s4) this.f44872b).A3(str);
            return this;
        }

        public b f2(w wVar) {
            S0();
            ((s4) this.f44872b).B3(wVar);
            return this;
        }

        public b h2(w3.b bVar) {
            S0();
            ((s4) this.f44872b).C3(bVar);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.t4
        public int i1() {
            return ((s4) this.f44872b).i1();
        }

        @Override // androidx.datastore.preferences.protobuf.t4
        public z2 j1() {
            return ((s4) this.f44872b).j1();
        }

        @Override // androidx.datastore.preferences.protobuf.t4
        public boolean j2() {
            return ((s4) this.f44872b).j2();
        }

        public b l1() {
            S0();
            ((s4) this.f44872b).V2();
            return this;
        }

        public b l2(w3 w3Var) {
            S0();
            ((s4) this.f44872b).D3(w3Var);
            return this;
        }

        public b m1() {
            S0();
            ((s4) this.f44872b).W2();
            return this;
        }

        public b o1() {
            S0();
            ((s4) this.f44872b).X2();
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.t4
        public String s0() {
            return ((s4) this.f44872b).s0();
        }

        public b s1() {
            S0();
            ((s4) this.f44872b).Y2();
            return this;
        }

        public b v1() {
            S0();
            ((s4) this.f44872b).Z2();
            return this;
        }

        public b x1() {
            S0();
            ((s4) this.f44872b).a3();
            return this;
        }

        private b() {
            super(s4.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Value.java */
    public enum c {
        NULL_VALUE(1),
        NUMBER_VALUE(2),
        STRING_VALUE(3),
        BOOL_VALUE(4),
        STRUCT_VALUE(5),
        LIST_VALUE(6),
        KIND_NOT_SET(0);

        private final int value;

        c(int i10) {
            this.value = i10;
        }

        public static c a(int i10) {
            switch (i10) {
                case 0:
                    return KIND_NOT_SET;
                case 1:
                    return NULL_VALUE;
                case 2:
                    return NUMBER_VALUE;
                case 3:
                    return STRING_VALUE;
                case 4:
                    return BOOL_VALUE;
                case 5:
                    return STRUCT_VALUE;
                case 6:
                    return LIST_VALUE;
                default:
                    return null;
            }
        }

        @Deprecated
        public static c b(int i10) {
            return a(i10);
        }

        public int getNumber() {
            return this.value;
        }
    }

    static {
        s4 s4Var = new s4();
        DEFAULT_INSTANCE = s4Var;
        i1.z2(s4.class, s4Var);
    }

    private s4() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A3(String str) {
        str.getClass();
        this.kindCase_ = 3;
        this.kind_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B3(w wVar) {
        wVar.getClass();
        androidx.datastore.preferences.protobuf.a.I(wVar);
        this.kindCase_ = 3;
        this.kind_ = wVar.s0(p1.f45010a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C3(w3.b bVar) {
        this.kind_ = bVar.build();
        this.kindCase_ = 5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D3(w3 w3Var) {
        w3Var.getClass();
        this.kind_ = w3Var;
        this.kindCase_ = 5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V2() {
        if (this.kindCase_ == 4) {
            this.kindCase_ = 0;
            this.kind_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W2() {
        this.kindCase_ = 0;
        this.kind_ = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X2() {
        if (this.kindCase_ == 6) {
            this.kindCase_ = 0;
            this.kind_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y2() {
        if (this.kindCase_ == 1) {
            this.kindCase_ = 0;
            this.kind_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z2() {
        if (this.kindCase_ == 2) {
            this.kindCase_ = 0;
            this.kind_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a3() {
        if (this.kindCase_ == 3) {
            this.kindCase_ = 0;
            this.kind_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b3() {
        if (this.kindCase_ == 5) {
            this.kindCase_ = 0;
            this.kind_ = null;
        }
    }

    public static s4 c3() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d3(x1 x1Var) {
        x1Var.getClass();
        if (this.kindCase_ != 6 || this.kind_ == x1.S2()) {
            this.kind_ = x1Var;
        } else {
            x1.b bVarW2 = x1.W2((x1) this.kind_);
            bVarW2.Y0(x1Var);
            this.kind_ = bVarW2.J1();
        }
        this.kindCase_ = 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e3(w3 w3Var) {
        w3Var.getClass();
        if (this.kindCase_ != 5 || this.kind_ == w3.D2()) {
            this.kind_ = w3Var;
        } else {
            w3.b bVarI2 = w3.I2((w3) this.kind_);
            bVarI2.Y0(w3Var);
            this.kind_ = bVarI2.J1();
        }
        this.kindCase_ = 5;
    }

    public static b f3() {
        return (b) DEFAULT_INSTANCE.j0();
    }

    public static b g3(s4 s4Var) {
        return (b) DEFAULT_INSTANCE.l0(s4Var);
    }

    public static s4 h3(InputStream inputStream) throws IOException {
        return (s4) i1.L1(DEFAULT_INSTANCE, inputStream);
    }

    public static s4 i3(InputStream inputStream, s0 s0Var) throws IOException {
        return (s4) i1.O1(DEFAULT_INSTANCE, inputStream, s0Var);
    }

    public static s4 j3(w wVar) throws InvalidProtocolBufferException {
        return (s4) i1.T1(DEFAULT_INSTANCE, wVar);
    }

    public static s4 k3(w wVar, s0 s0Var) throws InvalidProtocolBufferException {
        return (s4) i1.U1(DEFAULT_INSTANCE, wVar, s0Var);
    }

    public static s4 l3(z zVar) throws IOException {
        return (s4) i1.V1(DEFAULT_INSTANCE, zVar);
    }

    public static s4 m3(z zVar, s0 s0Var) throws IOException {
        return (s4) i1.a2(DEFAULT_INSTANCE, zVar, s0Var);
    }

    public static s4 n3(InputStream inputStream) throws IOException {
        return (s4) i1.d2(DEFAULT_INSTANCE, inputStream);
    }

    public static s4 o3(InputStream inputStream, s0 s0Var) throws IOException {
        return (s4) i1.e2(DEFAULT_INSTANCE, inputStream, s0Var);
    }

    public static s4 p3(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (s4) i1.f2(DEFAULT_INSTANCE, byteBuffer);
    }

    public static s4 q3(ByteBuffer byteBuffer, s0 s0Var) throws InvalidProtocolBufferException {
        return (s4) i1.h2(DEFAULT_INSTANCE, byteBuffer, s0Var);
    }

    public static s4 r3(byte[] bArr) throws InvalidProtocolBufferException {
        return (s4) i1.l2(DEFAULT_INSTANCE, bArr);
    }

    public static s4 s3(byte[] bArr, s0 s0Var) throws InvalidProtocolBufferException {
        return (s4) i1.m2(DEFAULT_INSTANCE, bArr, s0Var);
    }

    public static d3<s4> t3() {
        return DEFAULT_INSTANCE.p2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u3(boolean z10) {
        this.kindCase_ = 4;
        this.kind_ = Boolean.valueOf(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v3(x1.b bVar) {
        this.kind_ = bVar.build();
        this.kindCase_ = 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w3(x1 x1Var) {
        x1Var.getClass();
        this.kind_ = x1Var;
        this.kindCase_ = 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x3(z2 z2Var) {
        z2Var.getClass();
        this.kindCase_ = 1;
        this.kind_ = Integer.valueOf(z2Var.getNumber());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y3(int i10) {
        this.kindCase_ = 1;
        this.kind_ = Integer.valueOf(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z3(double d10) {
        this.kindCase_ = 2;
        this.kind_ = Double.valueOf(d10);
    }

    @Override // androidx.datastore.preferences.protobuf.t4
    public boolean O0() {
        return this.kindCase_ == 5;
    }

    @Override // androidx.datastore.preferences.protobuf.t4
    public w P1() {
        return w.z(this.kindCase_ == 3 ? (String) this.kind_ : "");
    }

    @Override // androidx.datastore.preferences.protobuf.t4
    public x1 Q0() {
        return this.kindCase_ == 6 ? (x1) this.kind_ : x1.S2();
    }

    @Override // androidx.datastore.preferences.protobuf.t4
    public w3 Q1() {
        return this.kindCase_ == 5 ? (w3) this.kind_ : w3.D2();
    }

    @Override // androidx.datastore.preferences.protobuf.t4
    public c R1() {
        return c.a(this.kindCase_);
    }

    @Override // androidx.datastore.preferences.protobuf.t4
    public double c2() {
        if (this.kindCase_ == 2) {
            return ((Double) this.kind_).doubleValue();
        }
        return 0.0d;
    }

    @Override // androidx.datastore.preferences.protobuf.t4
    public boolean e1() {
        return this.kindCase_ == 6;
    }

    @Override // androidx.datastore.preferences.protobuf.t4
    public int i1() {
        if (this.kindCase_ == 1) {
            return ((Integer) this.kind_).intValue();
        }
        return 0;
    }

    @Override // androidx.datastore.preferences.protobuf.t4
    public z2 j1() {
        if (this.kindCase_ != 1) {
            return z2.NULL_VALUE;
        }
        z2 z2VarA = z2.a(((Integer) this.kind_).intValue());
        return z2VarA == null ? z2.UNRECOGNIZED : z2VarA;
    }

    @Override // androidx.datastore.preferences.protobuf.t4
    public boolean j2() {
        if (this.kindCase_ == 4) {
            return ((Boolean) this.kind_).booleanValue();
        }
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.i1
    protected final Object q0(i1.i iVar, Object obj, Object obj2) {
        d3 cVar;
        a aVar = null;
        switch (a.f45127a[iVar.ordinal()]) {
            case 1:
                return new s4();
            case 2:
                return new b(aVar);
            case 3:
                return new k3(DEFAULT_INSTANCE, "\u0000\u0006\u0001\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001?\u0000\u00023\u0000\u0003Ȼ\u0000\u0004:\u0000\u0005<\u0000\u0006<\u0000", new Object[]{"kind_", "kindCase_", w3.class, x1.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                d3<s4> d3Var = PARSER;
                if (d3Var != null) {
                    return d3Var;
                }
                synchronized (s4.class) {
                    try {
                        cVar = PARSER;
                        if (cVar == null) {
                            cVar = new i1.c(DEFAULT_INSTANCE);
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

    @Override // androidx.datastore.preferences.protobuf.t4
    public String s0() {
        return this.kindCase_ == 3 ? (String) this.kind_ : "";
    }
}