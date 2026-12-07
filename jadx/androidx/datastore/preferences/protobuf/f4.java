package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.a;
import androidx.datastore.preferences.protobuf.b3;
import androidx.datastore.preferences.protobuf.i1;
import androidx.datastore.preferences.protobuf.p1;
import androidx.datastore.preferences.protobuf.r3;
import androidx.datastore.preferences.protobuf.w0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Type.java */
/* JADX INFO: loaded from: classes2.dex */
public final class f4 extends i1<f4, b> implements g4 {
    private static final f4 DEFAULT_INSTANCE;
    public static final int FIELDS_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int ONEOFS_FIELD_NUMBER = 3;
    public static final int OPTIONS_FIELD_NUMBER = 4;
    private static volatile d3<f4> PARSER = null;
    public static final int SOURCE_CONTEXT_FIELD_NUMBER = 5;
    public static final int SYNTAX_FIELD_NUMBER = 6;
    private r3 sourceContext_;
    private int syntax_;
    private String name_ = "";
    private p1.k<w0> fields_ = h3.e();
    private p1.k<String> oneofs_ = h3.e();
    private p1.k<b3> options_ = h3.e();

    /* JADX INFO: compiled from: Type.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f44860a;

        static {
            int[] iArr = new int[i1.i.values().length];
            f44860a = iArr;
            try {
                iArr[i1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f44860a[i1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f44860a[i1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f44860a[i1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f44860a[i1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f44860a[i1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f44860a[i1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: Type.java */
    public static final class b extends i1.b<f4, b> implements g4 {
        /* synthetic */ b(a aVar) {
            this();
        }

        @Override // androidx.datastore.preferences.protobuf.g4
        public r3 A() {
            return ((f4) this.f44872b).A();
        }

        public b A2(int i10, b3 b3Var) {
            S0();
            ((f4) this.f44872b).j4(i10, b3Var);
            return this;
        }

        public b B2(r3.b bVar) {
            S0();
            ((f4) this.f44872b).k4(bVar);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.g4
        public List<w0> C0() {
            return Collections.unmodifiableList(((f4) this.f44872b).C0());
        }

        public b C2(r3 r3Var) {
            S0();
            ((f4) this.f44872b).l4(r3Var);
            return this;
        }

        public b D2(a4 a4Var) {
            S0();
            ((f4) this.f44872b).m4(a4Var);
            return this;
        }

        public b E1(w0 w0Var) {
            S0();
            ((f4) this.f44872b).p3(w0Var);
            return this;
        }

        public b E2(int i10) {
            S0();
            f4.a3((f4) this.f44872b, i10);
            return this;
        }

        public b H1(String str) {
            S0();
            ((f4) this.f44872b).q3(str);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.g4
        public int J() {
            return ((f4) this.f44872b).J();
        }

        @Override // androidx.datastore.preferences.protobuf.g4
        public w K1(int i10) {
            return ((f4) this.f44872b).K1(i10);
        }

        @Override // androidx.datastore.preferences.protobuf.g4
        public int L0() {
            return ((f4) this.f44872b).L0();
        }

        public b L1(w wVar) {
            S0();
            ((f4) this.f44872b).r3(wVar);
            return this;
        }

        public b O1(int i10, b3.b bVar) {
            S0();
            ((f4) this.f44872b).s3(i10, bVar);
            return this;
        }

        public b T1(int i10, b3 b3Var) {
            S0();
            ((f4) this.f44872b).t3(i10, b3Var);
            return this;
        }

        public b U1(b3.b bVar) {
            S0();
            ((f4) this.f44872b).u3(bVar);
            return this;
        }

        public b V1(b3 b3Var) {
            S0();
            ((f4) this.f44872b).v3(b3Var);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.g4
        public w0 W1(int i10) {
            return ((f4) this.f44872b).W1(i10);
        }

        public b a2() {
            S0();
            ((f4) this.f44872b).w3();
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.g4
        public w b() {
            return ((f4) this.f44872b).b();
        }

        @Override // androidx.datastore.preferences.protobuf.g4
        public String b2(int i10) {
            return ((f4) this.f44872b).b2(i10);
        }

        public b d2() {
            S0();
            ((f4) this.f44872b).x3();
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.g4
        public List<b3> e() {
            return Collections.unmodifiableList(((f4) this.f44872b).e());
        }

        public b e2() {
            S0();
            ((f4) this.f44872b).y3();
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.g4
        public b3 f(int i10) {
            return ((f4) this.f44872b).f(i10);
        }

        public b f2() {
            S0();
            ((f4) this.f44872b).z3();
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.g4
        public int g() {
            return ((f4) this.f44872b).g();
        }

        @Override // androidx.datastore.preferences.protobuf.g4
        public String getName() {
            return ((f4) this.f44872b).getName();
        }

        public b h2() {
            S0();
            f4.Z2((f4) this.f44872b);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.g4
        public a4 i() {
            return ((f4) this.f44872b).i();
        }

        public b l1(Iterable<? extends w0> iterable) {
            S0();
            ((f4) this.f44872b).j3(iterable);
            return this;
        }

        public b l2() {
            S0();
            f4.c3((f4) this.f44872b);
            return this;
        }

        public b m1(Iterable<String> iterable) {
            S0();
            ((f4) this.f44872b).k3(iterable);
            return this;
        }

        public b m2(r3 r3Var) {
            S0();
            ((f4) this.f44872b).K3(r3Var);
            return this;
        }

        public b o1(Iterable<? extends b3> iterable) {
            S0();
            ((f4) this.f44872b).l3(iterable);
            return this;
        }

        public b r2(int i10) {
            S0();
            ((f4) this.f44872b).b4(i10);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.g4
        public int s() {
            return ((f4) this.f44872b).s();
        }

        public b s1(int i10, w0.b bVar) {
            S0();
            ((f4) this.f44872b).m3(i10, bVar);
            return this;
        }

        public b s2(int i10) {
            S0();
            ((f4) this.f44872b).c4(i10);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.g4
        public List<String> t1() {
            return Collections.unmodifiableList(((f4) this.f44872b).t1());
        }

        public b t2(int i10, w0.b bVar) {
            S0();
            ((f4) this.f44872b).d4(i10, bVar);
            return this;
        }

        public b v1(int i10, w0 w0Var) {
            S0();
            ((f4) this.f44872b).n3(i10, w0Var);
            return this;
        }

        public b v2(int i10, w0 w0Var) {
            S0();
            ((f4) this.f44872b).e4(i10, w0Var);
            return this;
        }

        public b w2(String str) {
            S0();
            ((f4) this.f44872b).f4(str);
            return this;
        }

        public b x1(w0.b bVar) {
            S0();
            ((f4) this.f44872b).o3(bVar);
            return this;
        }

        public b x2(w wVar) {
            S0();
            ((f4) this.f44872b).g4(wVar);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.g4
        public boolean y() {
            return ((f4) this.f44872b).y();
        }

        public b y2(int i10, String str) {
            S0();
            ((f4) this.f44872b).h4(i10, str);
            return this;
        }

        public b z2(int i10, b3.b bVar) {
            S0();
            ((f4) this.f44872b).i4(i10, bVar);
            return this;
        }

        private b() {
            super(f4.DEFAULT_INSTANCE);
        }
    }

    static {
        f4 f4Var = new f4();
        DEFAULT_INSTANCE = f4Var;
        i1.z2(f4.class, f4Var);
    }

    private f4() {
    }

    private void A3() {
        this.sourceContext_ = null;
    }

    private void B3() {
        this.syntax_ = 0;
    }

    private void C3() {
        if (this.fields_.b0()) {
            return;
        }
        this.fields_ = i1.v1(this.fields_);
    }

    private void D3() {
        if (this.oneofs_.b0()) {
            return;
        }
        this.oneofs_ = i1.v1(this.oneofs_);
    }

    private void E3() {
        if (this.options_.b0()) {
            return;
        }
        this.options_ = i1.v1(this.options_);
    }

    public static f4 F3() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K3(r3 r3Var) {
        r3Var.getClass();
        r3 r3Var2 = this.sourceContext_;
        if (r3Var2 == null || r3Var2 == r3.G2()) {
            this.sourceContext_ = r3Var;
            return;
        }
        r3.b bVarI2 = r3.I2(this.sourceContext_);
        bVarI2.Y0(r3Var);
        this.sourceContext_ = bVarI2.J1();
    }

    public static b M3() {
        return DEFAULT_INSTANCE.j0();
    }

    public static b N3(f4 f4Var) {
        return DEFAULT_INSTANCE.l0(f4Var);
    }

    public static f4 O3(InputStream inputStream) throws IOException {
        return (f4) i1.L1(DEFAULT_INSTANCE, inputStream);
    }

    public static f4 P3(InputStream inputStream, s0 s0Var) throws IOException {
        return (f4) i1.O1(DEFAULT_INSTANCE, inputStream, s0Var);
    }

    public static f4 Q3(w wVar) throws InvalidProtocolBufferException {
        return (f4) i1.T1(DEFAULT_INSTANCE, wVar);
    }

    public static f4 R3(w wVar, s0 s0Var) throws InvalidProtocolBufferException {
        return (f4) i1.U1(DEFAULT_INSTANCE, wVar, s0Var);
    }

    public static f4 S3(z zVar) throws IOException {
        return (f4) i1.V1(DEFAULT_INSTANCE, zVar);
    }

    public static f4 T3(z zVar, s0 s0Var) throws IOException {
        return (f4) i1.a2(DEFAULT_INSTANCE, zVar, s0Var);
    }

    public static f4 U3(InputStream inputStream) throws IOException {
        return (f4) i1.d2(DEFAULT_INSTANCE, inputStream);
    }

    public static f4 V3(InputStream inputStream, s0 s0Var) throws IOException {
        return (f4) i1.e2(DEFAULT_INSTANCE, inputStream, s0Var);
    }

    public static f4 W3(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (f4) i1.f2(DEFAULT_INSTANCE, byteBuffer);
    }

    public static f4 X3(ByteBuffer byteBuffer, s0 s0Var) throws InvalidProtocolBufferException {
        return (f4) i1.h2(DEFAULT_INSTANCE, byteBuffer, s0Var);
    }

    public static f4 Y3(byte[] bArr) throws InvalidProtocolBufferException {
        return (f4) i1.l2(DEFAULT_INSTANCE, bArr);
    }

    static void Z2(f4 f4Var) {
        f4Var.sourceContext_ = null;
    }

    public static f4 Z3(byte[] bArr, s0 s0Var) throws InvalidProtocolBufferException {
        return (f4) i1.m2(DEFAULT_INSTANCE, bArr, s0Var);
    }

    static void a3(f4 f4Var, int i10) {
        f4Var.syntax_ = i10;
    }

    public static d3<f4> a4() {
        return DEFAULT_INSTANCE.p2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b4(int i10) {
        C3();
        this.fields_.remove(i10);
    }

    static void c3(f4 f4Var) {
        f4Var.syntax_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c4(int i10) {
        E3();
        this.options_.remove(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d4(int i10, w0.b bVar) {
        C3();
        this.fields_.set(i10, bVar.build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e4(int i10, w0 w0Var) {
        w0Var.getClass();
        C3();
        this.fields_.set(i10, w0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f4(String str) {
        str.getClass();
        this.name_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g4(w wVar) {
        wVar.getClass();
        androidx.datastore.preferences.protobuf.a.I(wVar);
        this.name_ = wVar.s0(p1.f45010a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h4(int i10, String str) {
        str.getClass();
        D3();
        this.oneofs_.set(i10, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void i4(int i10, b3.b bVar) {
        E3();
        this.options_.set(i10, bVar.build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j3(Iterable<? extends w0> iterable) {
        C3();
        a.AbstractC0392a.Y(iterable, this.fields_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j4(int i10, b3 b3Var) {
        b3Var.getClass();
        E3();
        this.options_.set(i10, b3Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k3(Iterable<String> iterable) {
        D3();
        a.AbstractC0392a.Y(iterable, this.oneofs_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k4(r3.b bVar) {
        this.sourceContext_ = bVar.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l3(Iterable<? extends b3> iterable) {
        E3();
        a.AbstractC0392a.Y(iterable, this.options_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l4(r3 r3Var) {
        r3Var.getClass();
        this.sourceContext_ = r3Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m3(int i10, w0.b bVar) {
        C3();
        this.fields_.add(i10, bVar.build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m4(a4 a4Var) {
        a4Var.getClass();
        this.syntax_ = a4Var.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n3(int i10, w0 w0Var) {
        w0Var.getClass();
        C3();
        this.fields_.add(i10, w0Var);
    }

    private void n4(int i10) {
        this.syntax_ = i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o3(w0.b bVar) {
        C3();
        this.fields_.add(bVar.build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p3(w0 w0Var) {
        w0Var.getClass();
        C3();
        this.fields_.add(w0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q3(String str) {
        str.getClass();
        D3();
        this.oneofs_.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r3(w wVar) {
        wVar.getClass();
        androidx.datastore.preferences.protobuf.a.I(wVar);
        D3();
        this.oneofs_.add(wVar.s0(p1.f45010a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void s3(int i10, b3.b bVar) {
        E3();
        this.options_.add(i10, bVar.build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t3(int i10, b3 b3Var) {
        b3Var.getClass();
        E3();
        this.options_.add(i10, b3Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u3(b3.b bVar) {
        E3();
        this.options_.add((b3) bVar.build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v3(b3 b3Var) {
        b3Var.getClass();
        E3();
        this.options_.add(b3Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w3() {
        this.fields_ = h3.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x3() {
        this.name_ = DEFAULT_INSTANCE.name_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y3() {
        this.oneofs_ = h3.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z3() {
        this.options_ = h3.e();
    }

    @Override // androidx.datastore.preferences.protobuf.g4
    public r3 A() {
        r3 r3Var = this.sourceContext_;
        return r3Var == null ? r3.G2() : r3Var;
    }

    @Override // androidx.datastore.preferences.protobuf.g4
    public List<w0> C0() {
        return this.fields_;
    }

    public b1 G3(int i10) {
        return this.fields_.get(i10);
    }

    public List<? extends b1> H3() {
        return this.fields_;
    }

    public c3 I3(int i10) {
        return this.options_.get(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.g4
    public int J() {
        return this.fields_.size();
    }

    public List<? extends c3> J3() {
        return this.options_;
    }

    @Override // androidx.datastore.preferences.protobuf.g4
    public w K1(int i10) {
        return w.z(this.oneofs_.get(i10));
    }

    @Override // androidx.datastore.preferences.protobuf.g4
    public int L0() {
        return this.oneofs_.size();
    }

    @Override // androidx.datastore.preferences.protobuf.g4
    public w0 W1(int i10) {
        return this.fields_.get(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.g4
    public w b() {
        return w.z(this.name_);
    }

    @Override // androidx.datastore.preferences.protobuf.g4
    public String b2(int i10) {
        return this.oneofs_.get(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.g4
    public List<b3> e() {
        return this.options_;
    }

    @Override // androidx.datastore.preferences.protobuf.g4
    public b3 f(int i10) {
        return this.options_.get(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.g4
    public int g() {
        return this.options_.size();
    }

    @Override // androidx.datastore.preferences.protobuf.g4
    public String getName() {
        return this.name_;
    }

    @Override // androidx.datastore.preferences.protobuf.g4
    public a4 i() {
        a4 a4VarA = a4.a(this.syntax_);
        return a4VarA == null ? a4.UNRECOGNIZED : a4VarA;
    }

    @Override // androidx.datastore.preferences.protobuf.i1
    protected final Object q0(i1.i iVar, Object obj, Object obj2) {
        d3 cVar;
        a aVar = null;
        switch (a.f44860a[iVar.ordinal()]) {
            case 1:
                return new f4();
            case 2:
                return new b(aVar);
            case 3:
                return new k3(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0003\u0000\u0001Ȉ\u0002\u001b\u0003Ț\u0004\u001b\u0005\t\u0006\f", new Object[]{"name_", "fields_", w0.class, "oneofs_", "options_", b3.class, "sourceContext_", "syntax_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                d3<f4> d3Var = PARSER;
                if (d3Var != null) {
                    return d3Var;
                }
                synchronized (f4.class) {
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

    @Override // androidx.datastore.preferences.protobuf.g4
    public int s() {
        return this.syntax_;
    }

    @Override // androidx.datastore.preferences.protobuf.g4
    public List<String> t1() {
        return this.oneofs_;
    }

    @Override // androidx.datastore.preferences.protobuf.g4
    public boolean y() {
        return this.sourceContext_ != null;
    }
}