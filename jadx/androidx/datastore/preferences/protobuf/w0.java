package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.a;
import androidx.datastore.preferences.protobuf.b3;
import androidx.datastore.preferences.protobuf.i1;
import androidx.datastore.preferences.protobuf.p1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Field.java */
/* JADX INFO: loaded from: classes2.dex */
public final class w0 extends i1<w0, b> implements b1 {
    public static final int CARDINALITY_FIELD_NUMBER = 2;
    private static final w0 DEFAULT_INSTANCE;
    public static final int DEFAULT_VALUE_FIELD_NUMBER = 11;
    public static final int JSON_NAME_FIELD_NUMBER = 10;
    public static final int KIND_FIELD_NUMBER = 1;
    public static final int NAME_FIELD_NUMBER = 4;
    public static final int NUMBER_FIELD_NUMBER = 3;
    public static final int ONEOF_INDEX_FIELD_NUMBER = 7;
    public static final int OPTIONS_FIELD_NUMBER = 9;
    public static final int PACKED_FIELD_NUMBER = 8;
    private static volatile d3<w0> PARSER = null;
    public static final int TYPE_URL_FIELD_NUMBER = 6;
    private int cardinality_;
    private int kind_;
    private int number_;
    private int oneofIndex_;
    private boolean packed_;
    private String name_ = "";
    private String typeUrl_ = "";
    private p1.k<b3> options_ = h3.e();
    private String jsonName_ = "";
    private String defaultValue_ = "";

    /* JADX INFO: compiled from: Field.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f45195a;

        static {
            int[] iArr = new int[i1.i.values().length];
            f45195a = iArr;
            try {
                iArr[i1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f45195a[i1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f45195a[i1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f45195a[i1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f45195a[i1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f45195a[i1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f45195a[i1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: Field.java */
    public static final class b extends i1.b<w0, b> implements b1 {
        /* synthetic */ b(a aVar) {
            this();
        }

        public b A2(int i10, b3.b bVar) {
            S0();
            ((w0) this.f44872b).f4(i10, bVar);
            return this;
        }

        public b B2(int i10, b3 b3Var) {
            S0();
            ((w0) this.f44872b).g4(i10, b3Var);
            return this;
        }

        public b C2(boolean z10) {
            S0();
            w0.K2((w0) this.f44872b, z10);
            return this;
        }

        public b D2(String str) {
            S0();
            ((w0) this.f44872b).i4(str);
            return this;
        }

        public b E1() {
            S0();
            ((w0) this.f44872b).p3();
            return this;
        }

        public b E2(w wVar) {
            S0();
            ((w0) this.f44872b).j4(wVar);
            return this;
        }

        public b H1() {
            S0();
            ((w0) this.f44872b).q3();
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.b1
        public int J0() {
            return ((w0) this.f44872b).J0();
        }

        public b L1() {
            S0();
            w0.Y2((w0) this.f44872b);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.b1
        public String O() {
            return ((w0) this.f44872b).O();
        }

        public b O1() {
            S0();
            ((w0) this.f44872b).s3();
            return this;
        }

        public b T1() {
            S0();
            w0.h3((w0) this.f44872b);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.b1
        public d U() {
            return ((w0) this.f44872b).U();
        }

        public b U1() {
            S0();
            w0.J2((w0) this.f44872b);
            return this;
        }

        public b V1() {
            S0();
            ((w0) this.f44872b).v3();
            return this;
        }

        public b a2() {
            S0();
            w0.L2((w0) this.f44872b);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.b1
        public w b() {
            return ((w0) this.f44872b).b();
        }

        @Override // androidx.datastore.preferences.protobuf.b1
        public w c0() {
            return ((w0) this.f44872b).c0();
        }

        @Override // androidx.datastore.preferences.protobuf.b1
        public int d0() {
            return ((w0) this.f44872b).d0();
        }

        public b d2() {
            S0();
            ((w0) this.f44872b).x3();
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.b1
        public List<b3> e() {
            return Collections.unmodifiableList(((w0) this.f44872b).e());
        }

        public b e2(int i10) {
            S0();
            ((w0) this.f44872b).S3(i10);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.b1
        public b3 f(int i10) {
            return ((w0) this.f44872b).f(i10);
        }

        public b f2(c cVar) {
            S0();
            ((w0) this.f44872b).T3(cVar);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.b1
        public int g() {
            return ((w0) this.f44872b).g();
        }

        @Override // androidx.datastore.preferences.protobuf.b1
        public String getName() {
            return ((w0) this.f44872b).getName();
        }

        @Override // androidx.datastore.preferences.protobuf.b1
        public int getNumber() {
            return ((w0) this.f44872b).getNumber();
        }

        public b h2(int i10) {
            S0();
            w0.d3((w0) this.f44872b, i10);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.b1
        public int i2() {
            return ((w0) this.f44872b).i2();
        }

        @Override // androidx.datastore.preferences.protobuf.b1
        public boolean k0() {
            return ((w0) this.f44872b).k0();
        }

        public b l1(Iterable<? extends b3> iterable) {
            S0();
            ((w0) this.f44872b).j3(iterable);
            return this;
        }

        public b l2(String str) {
            S0();
            ((w0) this.f44872b).V3(str);
            return this;
        }

        public b m1(int i10, b3.b bVar) {
            S0();
            ((w0) this.f44872b).k3(i10, bVar);
            return this;
        }

        public b m2(w wVar) {
            S0();
            ((w0) this.f44872b).W3(wVar);
            return this;
        }

        public b o1(int i10, b3 b3Var) {
            S0();
            ((w0) this.f44872b).l3(i10, b3Var);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.b1
        public w q() {
            return ((w0) this.f44872b).q();
        }

        @Override // androidx.datastore.preferences.protobuf.b1
        public String r() {
            return ((w0) this.f44872b).r();
        }

        public b r2(String str) {
            S0();
            ((w0) this.f44872b).X3(str);
            return this;
        }

        public b s1(b3.b bVar) {
            S0();
            ((w0) this.f44872b).m3(bVar);
            return this;
        }

        public b s2(w wVar) {
            S0();
            ((w0) this.f44872b).Y3(wVar);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.b1
        public String t0() {
            return ((w0) this.f44872b).t0();
        }

        public b t2(d dVar) {
            S0();
            ((w0) this.f44872b).Z3(dVar);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.b1
        public w v0() {
            return ((w0) this.f44872b).v0();
        }

        public b v1(b3 b3Var) {
            S0();
            ((w0) this.f44872b).n3(b3Var);
            return this;
        }

        public b v2(int i10) {
            S0();
            w0.C2((w0) this.f44872b, i10);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.b1
        public c w1() {
            return ((w0) this.f44872b).w1();
        }

        public b w2(String str) {
            S0();
            ((w0) this.f44872b).b4(str);
            return this;
        }

        public b x1() {
            S0();
            w0.f3((w0) this.f44872b);
            return this;
        }

        public b x2(w wVar) {
            S0();
            ((w0) this.f44872b).c4(wVar);
            return this;
        }

        public b y2(int i10) {
            S0();
            w0.g3((w0) this.f44872b, i10);
            return this;
        }

        public b z2(int i10) {
            S0();
            w0.I2((w0) this.f44872b, i10);
            return this;
        }

        private b() {
            super(w0.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Field.java */
    public enum c implements p1.c {
        CARDINALITY_UNKNOWN(0),
        CARDINALITY_OPTIONAL(1),
        CARDINALITY_REQUIRED(2),
        CARDINALITY_REPEATED(3),
        UNRECOGNIZED(-1);

        public static final int CARDINALITY_OPTIONAL_VALUE = 1;
        public static final int CARDINALITY_REPEATED_VALUE = 3;
        public static final int CARDINALITY_REQUIRED_VALUE = 2;
        public static final int CARDINALITY_UNKNOWN_VALUE = 0;
        private static final p1.d<c> internalValueMap = new a();
        private final int value;

        /* JADX INFO: compiled from: Field.java */
        static class a implements p1.d<c> {
            a() {
            }

            @Override // androidx.datastore.preferences.protobuf.p1.d
            public p1.c a(int i10) {
                return c.a(i10);
            }

            public c b(int i10) {
                return c.a(i10);
            }
        }

        /* JADX INFO: compiled from: Field.java */
        private static final class b implements p1.e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final p1.e f45196a = new b();

            private b() {
            }

            @Override // androidx.datastore.preferences.protobuf.p1.e
            public boolean a(int i10) {
                return c.a(i10) != null;
            }
        }

        c(int i10) {
            this.value = i10;
        }

        public static c a(int i10) {
            if (i10 == 0) {
                return CARDINALITY_UNKNOWN;
            }
            if (i10 == 1) {
                return CARDINALITY_OPTIONAL;
            }
            if (i10 == 2) {
                return CARDINALITY_REQUIRED;
            }
            if (i10 != 3) {
                return null;
            }
            return CARDINALITY_REPEATED;
        }

        public static p1.d<c> b() {
            return internalValueMap;
        }

        public static p1.e c() {
            return b.f45196a;
        }

        @Deprecated
        public static c d(int i10) {
            return a(i10);
        }

        @Override // androidx.datastore.preferences.protobuf.p1.c
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
    }

    /* JADX INFO: compiled from: Field.java */
    public enum d implements p1.c {
        TYPE_UNKNOWN(0),
        TYPE_DOUBLE(1),
        TYPE_FLOAT(2),
        TYPE_INT64(3),
        TYPE_UINT64(4),
        TYPE_INT32(5),
        TYPE_FIXED64(6),
        TYPE_FIXED32(7),
        TYPE_BOOL(8),
        TYPE_STRING(9),
        TYPE_GROUP(10),
        TYPE_MESSAGE(11),
        TYPE_BYTES(12),
        TYPE_UINT32(13),
        TYPE_ENUM(14),
        TYPE_SFIXED32(15),
        TYPE_SFIXED64(16),
        TYPE_SINT32(17),
        TYPE_SINT64(18),
        UNRECOGNIZED(-1);

        public static final int TYPE_BOOL_VALUE = 8;
        public static final int TYPE_BYTES_VALUE = 12;
        public static final int TYPE_DOUBLE_VALUE = 1;
        public static final int TYPE_ENUM_VALUE = 14;
        public static final int TYPE_FIXED32_VALUE = 7;
        public static final int TYPE_FIXED64_VALUE = 6;
        public static final int TYPE_FLOAT_VALUE = 2;
        public static final int TYPE_GROUP_VALUE = 10;
        public static final int TYPE_INT32_VALUE = 5;
        public static final int TYPE_INT64_VALUE = 3;
        public static final int TYPE_MESSAGE_VALUE = 11;
        public static final int TYPE_SFIXED32_VALUE = 15;
        public static final int TYPE_SFIXED64_VALUE = 16;
        public static final int TYPE_SINT32_VALUE = 17;
        public static final int TYPE_SINT64_VALUE = 18;
        public static final int TYPE_STRING_VALUE = 9;
        public static final int TYPE_UINT32_VALUE = 13;
        public static final int TYPE_UINT64_VALUE = 4;
        public static final int TYPE_UNKNOWN_VALUE = 0;
        private static final p1.d<d> internalValueMap = new a();
        private final int value;

        /* JADX INFO: compiled from: Field.java */
        static class a implements p1.d<d> {
            a() {
            }

            @Override // androidx.datastore.preferences.protobuf.p1.d
            public p1.c a(int i10) {
                return d.a(i10);
            }

            public d b(int i10) {
                return d.a(i10);
            }
        }

        /* JADX INFO: compiled from: Field.java */
        private static final class b implements p1.e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final p1.e f45197a = new b();

            private b() {
            }

            @Override // androidx.datastore.preferences.protobuf.p1.e
            public boolean a(int i10) {
                return d.a(i10) != null;
            }
        }

        d(int i10) {
            this.value = i10;
        }

        public static d a(int i10) {
            switch (i10) {
                case 0:
                    return TYPE_UNKNOWN;
                case 1:
                    return TYPE_DOUBLE;
                case 2:
                    return TYPE_FLOAT;
                case 3:
                    return TYPE_INT64;
                case 4:
                    return TYPE_UINT64;
                case 5:
                    return TYPE_INT32;
                case 6:
                    return TYPE_FIXED64;
                case 7:
                    return TYPE_FIXED32;
                case 8:
                    return TYPE_BOOL;
                case 9:
                    return TYPE_STRING;
                case 10:
                    return TYPE_GROUP;
                case 11:
                    return TYPE_MESSAGE;
                case 12:
                    return TYPE_BYTES;
                case 13:
                    return TYPE_UINT32;
                case 14:
                    return TYPE_ENUM;
                case 15:
                    return TYPE_SFIXED32;
                case 16:
                    return TYPE_SFIXED64;
                case 17:
                    return TYPE_SINT32;
                case 18:
                    return TYPE_SINT64;
                default:
                    return null;
            }
        }

        public static p1.d<d> b() {
            return internalValueMap;
        }

        public static p1.e c() {
            return b.f45197a;
        }

        @Deprecated
        public static d d(int i10) {
            return a(i10);
        }

        @Override // androidx.datastore.preferences.protobuf.p1.c
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
    }

    static {
        w0 w0Var = new w0();
        DEFAULT_INSTANCE = w0Var;
        i1.z2(w0.class, w0Var);
    }

    private w0() {
    }

    static void C2(w0 w0Var, int i10) {
        w0Var.kind_ = i10;
    }

    public static b C3() {
        return DEFAULT_INSTANCE.j0();
    }

    public static b D3(w0 w0Var) {
        return DEFAULT_INSTANCE.l0(w0Var);
    }

    public static w0 E3(InputStream inputStream) throws IOException {
        return (w0) i1.L1(DEFAULT_INSTANCE, inputStream);
    }

    public static w0 F3(InputStream inputStream, s0 s0Var) throws IOException {
        return (w0) i1.O1(DEFAULT_INSTANCE, inputStream, s0Var);
    }

    public static w0 G3(w wVar) throws InvalidProtocolBufferException {
        return (w0) i1.T1(DEFAULT_INSTANCE, wVar);
    }

    public static w0 H3(w wVar, s0 s0Var) throws InvalidProtocolBufferException {
        return (w0) i1.U1(DEFAULT_INSTANCE, wVar, s0Var);
    }

    static void I2(w0 w0Var, int i10) {
        w0Var.oneofIndex_ = i10;
    }

    public static w0 I3(z zVar) throws IOException {
        return (w0) i1.V1(DEFAULT_INSTANCE, zVar);
    }

    static void J2(w0 w0Var) {
        w0Var.oneofIndex_ = 0;
    }

    public static w0 J3(z zVar, s0 s0Var) throws IOException {
        return (w0) i1.a2(DEFAULT_INSTANCE, zVar, s0Var);
    }

    static void K2(w0 w0Var, boolean z10) {
        w0Var.packed_ = z10;
    }

    public static w0 K3(InputStream inputStream) throws IOException {
        return (w0) i1.d2(DEFAULT_INSTANCE, inputStream);
    }

    static void L2(w0 w0Var) {
        w0Var.packed_ = false;
    }

    public static w0 M3(InputStream inputStream, s0 s0Var) throws IOException {
        return (w0) i1.e2(DEFAULT_INSTANCE, inputStream, s0Var);
    }

    public static w0 N3(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (w0) i1.f2(DEFAULT_INSTANCE, byteBuffer);
    }

    public static w0 O3(ByteBuffer byteBuffer, s0 s0Var) throws InvalidProtocolBufferException {
        return (w0) i1.h2(DEFAULT_INSTANCE, byteBuffer, s0Var);
    }

    public static w0 P3(byte[] bArr) throws InvalidProtocolBufferException {
        return (w0) i1.l2(DEFAULT_INSTANCE, bArr);
    }

    public static w0 Q3(byte[] bArr, s0 s0Var) throws InvalidProtocolBufferException {
        return (w0) i1.m2(DEFAULT_INSTANCE, bArr, s0Var);
    }

    public static d3<w0> R3() {
        return DEFAULT_INSTANCE.p2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S3(int i10) {
        y3();
        this.options_.remove(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T3(c cVar) {
        cVar.getClass();
        this.cardinality_ = cVar.getNumber();
    }

    private void U3(int i10) {
        this.cardinality_ = i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V3(String str) {
        str.getClass();
        this.defaultValue_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W3(w wVar) {
        wVar.getClass();
        androidx.datastore.preferences.protobuf.a.I(wVar);
        this.defaultValue_ = wVar.s0(p1.f45010a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X3(String str) {
        str.getClass();
        this.jsonName_ = str;
    }

    static void Y2(w0 w0Var) {
        w0Var.kind_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y3(w wVar) {
        wVar.getClass();
        androidx.datastore.preferences.protobuf.a.I(wVar);
        this.jsonName_ = wVar.s0(p1.f45010a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z3(d dVar) {
        dVar.getClass();
        this.kind_ = dVar.getNumber();
    }

    private void a4(int i10) {
        this.kind_ = i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b4(String str) {
        str.getClass();
        this.name_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c4(w wVar) {
        wVar.getClass();
        androidx.datastore.preferences.protobuf.a.I(wVar);
        this.name_ = wVar.s0(p1.f45010a);
    }

    static void d3(w0 w0Var, int i10) {
        w0Var.cardinality_ = i10;
    }

    private void d4(int i10) {
        this.number_ = i10;
    }

    private void e4(int i10) {
        this.oneofIndex_ = i10;
    }

    static void f3(w0 w0Var) {
        w0Var.cardinality_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f4(int i10, b3.b bVar) {
        y3();
        this.options_.set(i10, bVar.build());
    }

    static void g3(w0 w0Var, int i10) {
        w0Var.number_ = i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g4(int i10, b3 b3Var) {
        b3Var.getClass();
        y3();
        this.options_.set(i10, b3Var);
    }

    static void h3(w0 w0Var) {
        w0Var.number_ = 0;
    }

    private void h4(boolean z10) {
        this.packed_ = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i4(String str) {
        str.getClass();
        this.typeUrl_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j3(Iterable<? extends b3> iterable) {
        y3();
        a.AbstractC0392a.Y(iterable, this.options_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j4(w wVar) {
        wVar.getClass();
        androidx.datastore.preferences.protobuf.a.I(wVar);
        this.typeUrl_ = wVar.s0(p1.f45010a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k3(int i10, b3.b bVar) {
        y3();
        this.options_.add(i10, bVar.build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l3(int i10, b3 b3Var) {
        b3Var.getClass();
        y3();
        this.options_.add(i10, b3Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m3(b3.b bVar) {
        y3();
        this.options_.add(bVar.build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n3(b3 b3Var) {
        b3Var.getClass();
        y3();
        this.options_.add(b3Var);
    }

    private void o3() {
        this.cardinality_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p3() {
        this.defaultValue_ = DEFAULT_INSTANCE.defaultValue_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q3() {
        this.jsonName_ = DEFAULT_INSTANCE.jsonName_;
    }

    private void r3() {
        this.kind_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s3() {
        this.name_ = DEFAULT_INSTANCE.name_;
    }

    private void t3() {
        this.number_ = 0;
    }

    private void u3() {
        this.oneofIndex_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v3() {
        this.options_ = h3.e();
    }

    private void w3() {
        this.packed_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x3() {
        this.typeUrl_ = DEFAULT_INSTANCE.typeUrl_;
    }

    private void y3() {
        if (this.options_.b0()) {
            return;
        }
        this.options_ = i1.v1(this.options_);
    }

    public static w0 z3() {
        return DEFAULT_INSTANCE;
    }

    public c3 A3(int i10) {
        return this.options_.get(i10);
    }

    public List<? extends c3> B3() {
        return this.options_;
    }

    @Override // androidx.datastore.preferences.protobuf.b1
    public int J0() {
        return this.cardinality_;
    }

    @Override // androidx.datastore.preferences.protobuf.b1
    public String O() {
        return this.defaultValue_;
    }

    @Override // androidx.datastore.preferences.protobuf.b1
    public d U() {
        d dVarA = d.a(this.kind_);
        return dVarA == null ? d.UNRECOGNIZED : dVarA;
    }

    @Override // androidx.datastore.preferences.protobuf.b1
    public w b() {
        return w.z(this.name_);
    }

    @Override // androidx.datastore.preferences.protobuf.b1
    public w c0() {
        return w.z(this.defaultValue_);
    }

    @Override // androidx.datastore.preferences.protobuf.b1
    public int d0() {
        return this.oneofIndex_;
    }

    @Override // androidx.datastore.preferences.protobuf.b1
    public List<b3> e() {
        return this.options_;
    }

    @Override // androidx.datastore.preferences.protobuf.b1
    public b3 f(int i10) {
        return this.options_.get(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.b1
    public int g() {
        return this.options_.size();
    }

    @Override // androidx.datastore.preferences.protobuf.b1
    public String getName() {
        return this.name_;
    }

    @Override // androidx.datastore.preferences.protobuf.b1
    public int getNumber() {
        return this.number_;
    }

    @Override // androidx.datastore.preferences.protobuf.b1
    public int i2() {
        return this.kind_;
    }

    @Override // androidx.datastore.preferences.protobuf.b1
    public boolean k0() {
        return this.packed_;
    }

    @Override // androidx.datastore.preferences.protobuf.b1
    public w q() {
        return w.z(this.typeUrl_);
    }

    @Override // androidx.datastore.preferences.protobuf.i1
    protected final Object q0(i1.i iVar, Object obj, Object obj2) {
        d3 cVar;
        a aVar = null;
        switch (a.f45195a[iVar.ordinal()]) {
            case 1:
                return new w0();
            case 2:
                return new b(aVar);
            case 3:
                return new k3(DEFAULT_INSTANCE, "\u0000\n\u0000\u0000\u0001\u000b\n\u0000\u0001\u0000\u0001\f\u0002\f\u0003\u0004\u0004Ȉ\u0006Ȉ\u0007\u0004\b\u0007\t\u001b\nȈ\u000bȈ", new Object[]{"kind_", "cardinality_", "number_", "name_", "typeUrl_", "oneofIndex_", "packed_", "options_", b3.class, "jsonName_", "defaultValue_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                d3<w0> d3Var = PARSER;
                if (d3Var != null) {
                    return d3Var;
                }
                synchronized (w0.class) {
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

    @Override // androidx.datastore.preferences.protobuf.b1
    public String r() {
        return this.typeUrl_;
    }

    @Override // androidx.datastore.preferences.protobuf.b1
    public String t0() {
        return this.jsonName_;
    }

    @Override // androidx.datastore.preferences.protobuf.b1
    public w v0() {
        return w.z(this.jsonName_);
    }

    @Override // androidx.datastore.preferences.protobuf.b1
    public c w1() {
        c cVarA = c.a(this.cardinality_);
        return cVarA == null ? c.UNRECOGNIZED : cVarA;
    }
}