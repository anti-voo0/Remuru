package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.a;
import androidx.datastore.preferences.protobuf.b3;
import androidx.datastore.preferences.protobuf.i1;
import androidx.datastore.preferences.protobuf.n0;
import androidx.datastore.preferences.protobuf.p1;
import androidx.datastore.preferences.protobuf.r3;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Enum.java */
/* JADX INFO: loaded from: classes2.dex */
public final class l0 extends i1<l0, b> implements m0 {
    private static final l0 DEFAULT_INSTANCE;
    public static final int ENUMVALUE_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int OPTIONS_FIELD_NUMBER = 3;
    private static volatile d3<l0> PARSER = null;
    public static final int SOURCE_CONTEXT_FIELD_NUMBER = 4;
    public static final int SYNTAX_FIELD_NUMBER = 5;
    private r3 sourceContext_;
    private int syntax_;
    private String name_ = "";
    private p1.k<n0> enumvalue_ = h3.e();
    private p1.k<b3> options_ = h3.e();

    /* JADX INFO: compiled from: Enum.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f44908a;

        static {
            int[] iArr = new int[i1.i.values().length];
            f44908a = iArr;
            try {
                iArr[i1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f44908a[i1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f44908a[i1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f44908a[i1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f44908a[i1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f44908a[i1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f44908a[i1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: Enum.java */
    public static final class b extends i1.b<l0, b> implements m0 {
        /* synthetic */ b(a aVar) {
            this();
        }

        @Override // androidx.datastore.preferences.protobuf.m0
        public r3 A() {
            return ((l0) this.f44872b).A();
        }

        @Override // androidx.datastore.preferences.protobuf.m0
        public n0 C1(int i10) {
            return ((l0) this.f44872b).C1(i10);
        }

        public b E1(int i10, b3.b bVar) {
            S0();
            ((l0) this.f44872b).k3(i10, bVar);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.m0
        public List<n0> F0() {
            return Collections.unmodifiableList(((l0) this.f44872b).F0());
        }

        public b H1(int i10, b3 b3Var) {
            S0();
            ((l0) this.f44872b).l3(i10, b3Var);
            return this;
        }

        public b L1(b3.b bVar) {
            S0();
            ((l0) this.f44872b).m3(bVar);
            return this;
        }

        public b O1(b3 b3Var) {
            S0();
            ((l0) this.f44872b).n3(b3Var);
            return this;
        }

        public b T1() {
            S0();
            ((l0) this.f44872b).o3();
            return this;
        }

        public b U1() {
            S0();
            ((l0) this.f44872b).p3();
            return this;
        }

        public b V1() {
            S0();
            ((l0) this.f44872b).q3();
            return this;
        }

        public b a2() {
            S0();
            l0.T2((l0) this.f44872b);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.m0
        public w b() {
            return ((l0) this.f44872b).b();
        }

        public b d2() {
            S0();
            l0.W2((l0) this.f44872b);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.m0
        public List<b3> e() {
            return Collections.unmodifiableList(((l0) this.f44872b).e());
        }

        public b e2(r3 r3Var) {
            S0();
            ((l0) this.f44872b).A3(r3Var);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.m0
        public b3 f(int i10) {
            return ((l0) this.f44872b).f(i10);
        }

        public b f2(int i10) {
            S0();
            ((l0) this.f44872b).R3(i10);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.m0
        public int g() {
            return ((l0) this.f44872b).g();
        }

        @Override // androidx.datastore.preferences.protobuf.m0
        public String getName() {
            return ((l0) this.f44872b).getName();
        }

        public b h2(int i10) {
            S0();
            ((l0) this.f44872b).S3(i10);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.m0
        public a4 i() {
            return ((l0) this.f44872b).i();
        }

        @Override // androidx.datastore.preferences.protobuf.m0
        public int k1() {
            return ((l0) this.f44872b).k1();
        }

        public b l1(Iterable<? extends n0> iterable) {
            S0();
            ((l0) this.f44872b).e3(iterable);
            return this;
        }

        public b l2(int i10, n0.b bVar) {
            S0();
            ((l0) this.f44872b).T3(i10, bVar);
            return this;
        }

        public b m1(Iterable<? extends b3> iterable) {
            S0();
            ((l0) this.f44872b).f3(iterable);
            return this;
        }

        public b m2(int i10, n0 n0Var) {
            S0();
            ((l0) this.f44872b).U3(i10, n0Var);
            return this;
        }

        public b o1(int i10, n0.b bVar) {
            S0();
            ((l0) this.f44872b).g3(i10, bVar);
            return this;
        }

        public b r2(String str) {
            S0();
            ((l0) this.f44872b).V3(str);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.m0
        public int s() {
            return ((l0) this.f44872b).s();
        }

        public b s1(int i10, n0 n0Var) {
            S0();
            ((l0) this.f44872b).h3(i10, n0Var);
            return this;
        }

        public b s2(w wVar) {
            S0();
            ((l0) this.f44872b).W3(wVar);
            return this;
        }

        public b t2(int i10, b3.b bVar) {
            S0();
            ((l0) this.f44872b).X3(i10, bVar);
            return this;
        }

        public b v1(n0.b bVar) {
            S0();
            ((l0) this.f44872b).i3(bVar);
            return this;
        }

        public b v2(int i10, b3 b3Var) {
            S0();
            ((l0) this.f44872b).Y3(i10, b3Var);
            return this;
        }

        public b w2(r3.b bVar) {
            S0();
            ((l0) this.f44872b).Z3(bVar);
            return this;
        }

        public b x1(n0 n0Var) {
            S0();
            ((l0) this.f44872b).j3(n0Var);
            return this;
        }

        public b x2(r3 r3Var) {
            S0();
            ((l0) this.f44872b).a4(r3Var);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.m0
        public boolean y() {
            return ((l0) this.f44872b).y();
        }

        public b y2(a4 a4Var) {
            S0();
            ((l0) this.f44872b).b4(a4Var);
            return this;
        }

        public b z2(int i10) {
            S0();
            l0.U2((l0) this.f44872b, i10);
            return this;
        }

        private b() {
            super(l0.DEFAULT_INSTANCE);
        }
    }

    static {
        l0 l0Var = new l0();
        DEFAULT_INSTANCE = l0Var;
        i1.z2(l0.class, l0Var);
    }

    private l0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A3(r3 r3Var) {
        r3Var.getClass();
        r3 r3Var2 = this.sourceContext_;
        if (r3Var2 == null || r3Var2 == r3.G2()) {
            this.sourceContext_ = r3Var;
            return;
        }
        r3.b bVarI2 = r3.I2(this.sourceContext_);
        bVarI2.Y0(r3Var);
        this.sourceContext_ = (r3) bVarI2.J1();
    }

    public static b B3() {
        return (b) DEFAULT_INSTANCE.j0();
    }

    public static b C3(l0 l0Var) {
        return (b) DEFAULT_INSTANCE.l0(l0Var);
    }

    public static l0 D3(InputStream inputStream) throws IOException {
        return (l0) i1.L1(DEFAULT_INSTANCE, inputStream);
    }

    public static l0 E3(InputStream inputStream, s0 s0Var) throws IOException {
        return (l0) i1.O1(DEFAULT_INSTANCE, inputStream, s0Var);
    }

    public static l0 F3(w wVar) throws InvalidProtocolBufferException {
        return (l0) i1.T1(DEFAULT_INSTANCE, wVar);
    }

    public static l0 G3(w wVar, s0 s0Var) throws InvalidProtocolBufferException {
        return (l0) i1.U1(DEFAULT_INSTANCE, wVar, s0Var);
    }

    public static l0 H3(z zVar) throws IOException {
        return (l0) i1.V1(DEFAULT_INSTANCE, zVar);
    }

    public static l0 I3(z zVar, s0 s0Var) throws IOException {
        return (l0) i1.a2(DEFAULT_INSTANCE, zVar, s0Var);
    }

    public static l0 J3(InputStream inputStream) throws IOException {
        return (l0) i1.d2(DEFAULT_INSTANCE, inputStream);
    }

    public static l0 K3(InputStream inputStream, s0 s0Var) throws IOException {
        return (l0) i1.e2(DEFAULT_INSTANCE, inputStream, s0Var);
    }

    public static l0 M3(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (l0) i1.f2(DEFAULT_INSTANCE, byteBuffer);
    }

    public static l0 N3(ByteBuffer byteBuffer, s0 s0Var) throws InvalidProtocolBufferException {
        return (l0) i1.h2(DEFAULT_INSTANCE, byteBuffer, s0Var);
    }

    public static l0 O3(byte[] bArr) throws InvalidProtocolBufferException {
        return (l0) i1.l2(DEFAULT_INSTANCE, bArr);
    }

    public static l0 P3(byte[] bArr, s0 s0Var) throws InvalidProtocolBufferException {
        return (l0) i1.m2(DEFAULT_INSTANCE, bArr, s0Var);
    }

    public static d3<l0> Q3() {
        return DEFAULT_INSTANCE.p2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R3(int i10) {
        t3();
        this.enumvalue_.remove(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S3(int i10) {
        u3();
        this.options_.remove(i10);
    }

    static void T2(l0 l0Var) {
        l0Var.sourceContext_ = null;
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
    public void T3(int i10, n0.b bVar) {
        t3();
        this.enumvalue_.set(i10, bVar.build());
    }

    static void U2(l0 l0Var, int i10) {
        l0Var.syntax_ = i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U3(int i10, n0 n0Var) {
        n0Var.getClass();
        t3();
        this.enumvalue_.set(i10, n0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V3(String str) {
        str.getClass();
        this.name_ = str;
    }

    static void W2(l0 l0Var) {
        l0Var.syntax_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W3(w wVar) {
        wVar.getClass();
        androidx.datastore.preferences.protobuf.a.I(wVar);
        this.name_ = wVar.s0(p1.f45010a);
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
    public void X3(int i10, b3.b bVar) {
        u3();
        this.options_.set(i10, bVar.build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y3(int i10, b3 b3Var) {
        b3Var.getClass();
        u3();
        this.options_.set(i10, b3Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z3(r3.b bVar) {
        this.sourceContext_ = (r3) bVar.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a4(r3 r3Var) {
        r3Var.getClass();
        this.sourceContext_ = r3Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b4(a4 a4Var) {
        a4Var.getClass();
        this.syntax_ = a4Var.getNumber();
    }

    private void c4(int i10) {
        this.syntax_ = i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e3(Iterable<? extends n0> iterable) {
        t3();
        a.AbstractC0392a.Y(iterable, this.enumvalue_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f3(Iterable<? extends b3> iterable) {
        u3();
        a.AbstractC0392a.Y(iterable, this.options_);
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
    public void g3(int i10, n0.b bVar) {
        t3();
        this.enumvalue_.add(i10, bVar.build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h3(int i10, n0 n0Var) {
        n0Var.getClass();
        t3();
        this.enumvalue_.add(i10, n0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i3(n0.b bVar) {
        t3();
        this.enumvalue_.add((n0) bVar.build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j3(n0 n0Var) {
        n0Var.getClass();
        t3();
        this.enumvalue_.add(n0Var);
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
    public void k3(int i10, b3.b bVar) {
        u3();
        this.options_.add(i10, bVar.build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l3(int i10, b3 b3Var) {
        b3Var.getClass();
        u3();
        this.options_.add(i10, b3Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m3(b3.b bVar) {
        u3();
        this.options_.add((b3) bVar.build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n3(b3 b3Var) {
        b3Var.getClass();
        u3();
        this.options_.add(b3Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o3() {
        this.enumvalue_ = h3.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p3() {
        this.name_ = DEFAULT_INSTANCE.name_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q3() {
        this.options_ = h3.e();
    }

    private void r3() {
        this.sourceContext_ = null;
    }

    private void s3() {
        this.syntax_ = 0;
    }

    private void t3() {
        if (this.enumvalue_.b0()) {
            return;
        }
        this.enumvalue_ = i1.v1(this.enumvalue_);
    }

    private void u3() {
        if (this.options_.b0()) {
            return;
        }
        this.options_ = i1.v1(this.options_);
    }

    public static l0 v3() {
        return DEFAULT_INSTANCE;
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public r3 A() {
        r3 r3Var = this.sourceContext_;
        return r3Var == null ? r3.G2() : r3Var;
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public n0 C1(int i10) {
        return this.enumvalue_.get(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public List<n0> F0() {
        return this.enumvalue_;
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public w b() {
        return w.z(this.name_);
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public List<b3> e() {
        return this.options_;
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public b3 f(int i10) {
        return this.options_.get(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public int g() {
        return this.options_.size();
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public String getName() {
        return this.name_;
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public a4 i() {
        a4 a4VarA = a4.a(this.syntax_);
        return a4VarA == null ? a4.UNRECOGNIZED : a4VarA;
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public int k1() {
        return this.enumvalue_.size();
    }

    @Override // androidx.datastore.preferences.protobuf.i1
    protected final Object q0(i1.i iVar, Object obj, Object obj2) {
        d3 cVar;
        a aVar = null;
        switch (a.f44908a[iVar.ordinal()]) {
            case 1:
                return new l0();
            case 2:
                return new b(aVar);
            case 3:
                return new k3(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0002\u0000\u0001Ȉ\u0002\u001b\u0003\u001b\u0004\t\u0005\f", new Object[]{"name_", "enumvalue_", n0.class, "options_", b3.class, "sourceContext_", "syntax_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                d3<l0> d3Var = PARSER;
                if (d3Var != null) {
                    return d3Var;
                }
                synchronized (l0.class) {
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

    @Override // androidx.datastore.preferences.protobuf.m0
    public int s() {
        return this.syntax_;
    }

    public o0 w3(int i10) {
        return this.enumvalue_.get(i10);
    }

    public List<? extends o0> x3() {
        return this.enumvalue_;
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public boolean y() {
        return this.sourceContext_ != null;
    }

    public c3 y3(int i10) {
        return this.options_.get(i10);
    }

    public List<? extends c3> z3() {
        return this.options_;
    }
}