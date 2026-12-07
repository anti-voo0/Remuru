package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.a;
import androidx.datastore.preferences.protobuf.b3;
import androidx.datastore.preferences.protobuf.i1;
import androidx.datastore.preferences.protobuf.p1;
import androidx.datastore.preferences.protobuf.q2;
import androidx.datastore.preferences.protobuf.r3;
import androidx.datastore.preferences.protobuf.s2;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Api.java */
/* JADX INFO: loaded from: classes2.dex */
public final class i extends i1<i, b> implements j {
    private static final i DEFAULT_INSTANCE;
    public static final int METHODS_FIELD_NUMBER = 2;
    public static final int MIXINS_FIELD_NUMBER = 6;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int OPTIONS_FIELD_NUMBER = 3;
    private static volatile d3<i> PARSER = null;
    public static final int SOURCE_CONTEXT_FIELD_NUMBER = 5;
    public static final int SYNTAX_FIELD_NUMBER = 7;
    public static final int VERSION_FIELD_NUMBER = 4;
    private r3 sourceContext_;
    private int syntax_;
    private String name_ = "";
    private p1.k<q2> methods_ = h3.e();
    private p1.k<b3> options_ = h3.e();
    private String version_ = "";
    private p1.k<s2> mixins_ = h3.e();

    /* JADX INFO: compiled from: Api.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f44868a;

        static {
            int[] iArr = new int[i1.i.values().length];
            f44868a = iArr;
            try {
                iArr[i1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f44868a[i1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f44868a[i1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f44868a[i1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f44868a[i1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f44868a[i1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f44868a[i1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: Api.java */
    public static final class b extends i1.b<i, b> implements j {
        /* synthetic */ b(a aVar) {
            this();
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public r3 A() {
            return ((i) this.f44872b).A();
        }

        public b A2(int i10, s2.b bVar) {
            S0();
            ((i) this.f44872b).s4(i10, bVar);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public List<s2> B1() {
            return Collections.unmodifiableList(((i) this.f44872b).B1());
        }

        public b B2(int i10, s2 s2Var) {
            S0();
            ((i) this.f44872b).t4(i10, s2Var);
            return this;
        }

        public b C2(String str) {
            S0();
            ((i) this.f44872b).u4(str);
            return this;
        }

        public b D2(w wVar) {
            S0();
            ((i) this.f44872b).v4(wVar);
            return this;
        }

        public b E1(q2 q2Var) {
            S0();
            ((i) this.f44872b).w3(q2Var);
            return this;
        }

        public b E2(int i10, b3.b bVar) {
            S0();
            ((i) this.f44872b).w4(i10, bVar);
            return this;
        }

        public b F2(int i10, b3 b3Var) {
            S0();
            ((i) this.f44872b).x4(i10, b3Var);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public q2 G0(int i10) {
            return ((i) this.f44872b).G0(i10);
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public List<q2> G1() {
            return Collections.unmodifiableList(((i) this.f44872b).G1());
        }

        public b G2(r3.b bVar) {
            S0();
            ((i) this.f44872b).y4(bVar);
            return this;
        }

        public b H1(int i10, s2.b bVar) {
            S0();
            ((i) this.f44872b).x3(i10, bVar);
            return this;
        }

        public b H2(r3 r3Var) {
            S0();
            ((i) this.f44872b).z4(r3Var);
            return this;
        }

        public b I2(a4 a4Var) {
            S0();
            ((i) this.f44872b).A4(a4Var);
            return this;
        }

        public b J2(int i10) {
            S0();
            i.h3((i) this.f44872b, i10);
            return this;
        }

        public b K2(String str) {
            S0();
            ((i) this.f44872b).C4(str);
            return this;
        }

        public b L1(int i10, s2 s2Var) {
            S0();
            ((i) this.f44872b).y3(i10, s2Var);
            return this;
        }

        public b L2(w wVar) {
            S0();
            ((i) this.f44872b).D4(wVar);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public int M0() {
            return ((i) this.f44872b).M0();
        }

        public b O1(s2.b bVar) {
            S0();
            ((i) this.f44872b).z3(bVar);
            return this;
        }

        public b T1(s2 s2Var) {
            S0();
            ((i) this.f44872b).A3(s2Var);
            return this;
        }

        public b U1(int i10, b3.b bVar) {
            S0();
            ((i) this.f44872b).B3(i10, bVar);
            return this;
        }

        public b V1(int i10, b3 b3Var) {
            S0();
            ((i) this.f44872b).C3(i10, b3Var);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public w a1() {
            return ((i) this.f44872b).a1();
        }

        public b a2(b3.b bVar) {
            S0();
            ((i) this.f44872b).D3(bVar);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public w b() {
            return ((i) this.f44872b).b();
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public int c1() {
            return ((i) this.f44872b).c1();
        }

        public b d2(b3 b3Var) {
            S0();
            ((i) this.f44872b).E3(b3Var);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public List<b3> e() {
            return Collections.unmodifiableList(((i) this.f44872b).e());
        }

        public b e2() {
            S0();
            ((i) this.f44872b).F3();
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public b3 f(int i10) {
            return ((i) this.f44872b).f(i10);
        }

        public b f2() {
            S0();
            ((i) this.f44872b).G3();
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public int g() {
            return ((i) this.f44872b).g();
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public String getName() {
            return ((i) this.f44872b).getName();
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public String getVersion() {
            return ((i) this.f44872b).getVersion();
        }

        public b h2() {
            S0();
            ((i) this.f44872b).H3();
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public a4 i() {
            return ((i) this.f44872b).i();
        }

        public b l1(Iterable<? extends q2> iterable) {
            S0();
            ((i) this.f44872b).q3(iterable);
            return this;
        }

        public b l2() {
            S0();
            ((i) this.f44872b).I3();
            return this;
        }

        public b m1(Iterable<? extends s2> iterable) {
            S0();
            ((i) this.f44872b).r3(iterable);
            return this;
        }

        public b m2() {
            S0();
            i.W2((i) this.f44872b);
            return this;
        }

        public b o1(Iterable<? extends b3> iterable) {
            S0();
            ((i) this.f44872b).s3(iterable);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public s2 o2(int i10) {
            return ((i) this.f44872b).o2(i10);
        }

        public b r2() {
            S0();
            i.k3((i) this.f44872b);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public int s() {
            return ((i) this.f44872b).s();
        }

        public b s1(int i10, q2.b bVar) {
            S0();
            ((i) this.f44872b).t3(i10, bVar);
            return this;
        }

        public b s2() {
            S0();
            ((i) this.f44872b).M3();
            return this;
        }

        public b t2(r3 r3Var) {
            S0();
            ((i) this.f44872b).X3(r3Var);
            return this;
        }

        public b v1(int i10, q2 q2Var) {
            S0();
            ((i) this.f44872b).u3(i10, q2Var);
            return this;
        }

        public b v2(int i10) {
            S0();
            ((i) this.f44872b).n4(i10);
            return this;
        }

        public b w2(int i10) {
            S0();
            ((i) this.f44872b).o4(i10);
            return this;
        }

        public b x1(q2.b bVar) {
            S0();
            ((i) this.f44872b).v3(bVar);
            return this;
        }

        public b x2(int i10) {
            S0();
            ((i) this.f44872b).p4(i10);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.j
        public boolean y() {
            return ((i) this.f44872b).y();
        }

        public b y2(int i10, q2.b bVar) {
            S0();
            ((i) this.f44872b).q4(i10, bVar);
            return this;
        }

        public b z2(int i10, q2 q2Var) {
            S0();
            ((i) this.f44872b).r4(i10, q2Var);
            return this;
        }

        private b() {
            super(i.DEFAULT_INSTANCE);
        }
    }

    static {
        i iVar = new i();
        DEFAULT_INSTANCE = iVar;
        i1.z2(i.class, iVar);
    }

    private i() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A3(s2 s2Var) {
        s2Var.getClass();
        O3();
        this.mixins_.add(s2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A4(a4 a4Var) {
        a4Var.getClass();
        this.syntax_ = a4Var.getNumber();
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
    public void B3(int i10, b3.b bVar) {
        P3();
        this.options_.add(i10, bVar.build());
    }

    private void B4(int i10) {
        this.syntax_ = i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C3(int i10, b3 b3Var) {
        b3Var.getClass();
        P3();
        this.options_.add(i10, b3Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C4(String str) {
        str.getClass();
        this.version_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D3(b3.b bVar) {
        P3();
        this.options_.add((b3) bVar.build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D4(w wVar) {
        wVar.getClass();
        androidx.datastore.preferences.protobuf.a.I(wVar);
        this.version_ = wVar.s0(p1.f45010a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E3(b3 b3Var) {
        b3Var.getClass();
        P3();
        this.options_.add(b3Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F3() {
        this.methods_ = h3.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G3() {
        this.mixins_ = h3.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H3() {
        this.name_ = DEFAULT_INSTANCE.name_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I3() {
        this.options_ = h3.e();
    }

    private void J3() {
        this.sourceContext_ = null;
    }

    private void K3() {
        this.syntax_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M3() {
        this.version_ = DEFAULT_INSTANCE.version_;
    }

    private void N3() {
        if (this.methods_.b0()) {
            return;
        }
        this.methods_ = i1.v1(this.methods_);
    }

    private void O3() {
        if (this.mixins_.b0()) {
            return;
        }
        this.mixins_ = i1.v1(this.mixins_);
    }

    private void P3() {
        if (this.options_.b0()) {
            return;
        }
        this.options_ = i1.v1(this.options_);
    }

    public static i Q3() {
        return DEFAULT_INSTANCE;
    }

    static void W2(i iVar) {
        iVar.sourceContext_ = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X3(r3 r3Var) {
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

    public static b Y3() {
        return DEFAULT_INSTANCE.j0();
    }

    public static b Z3(i iVar) {
        return DEFAULT_INSTANCE.l0(iVar);
    }

    public static i a4(InputStream inputStream) throws IOException {
        return (i) i1.L1(DEFAULT_INSTANCE, inputStream);
    }

    public static i b4(InputStream inputStream, s0 s0Var) throws IOException {
        return (i) i1.O1(DEFAULT_INSTANCE, inputStream, s0Var);
    }

    public static i c4(w wVar) throws InvalidProtocolBufferException {
        return (i) i1.T1(DEFAULT_INSTANCE, wVar);
    }

    public static i d4(w wVar, s0 s0Var) throws InvalidProtocolBufferException {
        return (i) i1.U1(DEFAULT_INSTANCE, wVar, s0Var);
    }

    public static i e4(z zVar) throws IOException {
        return (i) i1.V1(DEFAULT_INSTANCE, zVar);
    }

    public static i f4(z zVar, s0 s0Var) throws IOException {
        return (i) i1.a2(DEFAULT_INSTANCE, zVar, s0Var);
    }

    public static i g4(InputStream inputStream) throws IOException {
        return (i) i1.d2(DEFAULT_INSTANCE, inputStream);
    }

    static void h3(i iVar, int i10) {
        iVar.syntax_ = i10;
    }

    public static i h4(InputStream inputStream, s0 s0Var) throws IOException {
        return (i) i1.e2(DEFAULT_INSTANCE, inputStream, s0Var);
    }

    public static i i4(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (i) i1.f2(DEFAULT_INSTANCE, byteBuffer);
    }

    public static i j4(ByteBuffer byteBuffer, s0 s0Var) throws InvalidProtocolBufferException {
        return (i) i1.h2(DEFAULT_INSTANCE, byteBuffer, s0Var);
    }

    static void k3(i iVar) {
        iVar.syntax_ = 0;
    }

    public static i k4(byte[] bArr) throws InvalidProtocolBufferException {
        return (i) i1.l2(DEFAULT_INSTANCE, bArr);
    }

    public static i l4(byte[] bArr, s0 s0Var) throws InvalidProtocolBufferException {
        return (i) i1.m2(DEFAULT_INSTANCE, bArr, s0Var);
    }

    public static d3<i> m4() {
        return DEFAULT_INSTANCE.p2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n4(int i10) {
        N3();
        this.methods_.remove(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o4(int i10) {
        O3();
        this.mixins_.remove(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p4(int i10) {
        P3();
        this.options_.remove(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q3(Iterable<? extends q2> iterable) {
        N3();
        a.AbstractC0392a.Y(iterable, this.methods_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q4(int i10, q2.b bVar) {
        N3();
        this.methods_.set(i10, bVar.build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r3(Iterable<? extends s2> iterable) {
        O3();
        a.AbstractC0392a.Y(iterable, this.mixins_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r4(int i10, q2 q2Var) {
        q2Var.getClass();
        N3();
        this.methods_.set(i10, q2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s3(Iterable<? extends b3> iterable) {
        P3();
        a.AbstractC0392a.Y(iterable, this.options_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s4(int i10, s2.b bVar) {
        O3();
        this.mixins_.set(i10, bVar.build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t3(int i10, q2.b bVar) {
        N3();
        this.methods_.add(i10, bVar.build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t4(int i10, s2 s2Var) {
        s2Var.getClass();
        O3();
        this.mixins_.set(i10, s2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u3(int i10, q2 q2Var) {
        q2Var.getClass();
        N3();
        this.methods_.add(i10, q2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u4(String str) {
        str.getClass();
        this.name_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v3(q2.b bVar) {
        N3();
        this.methods_.add(bVar.build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v4(w wVar) {
        wVar.getClass();
        androidx.datastore.preferences.protobuf.a.I(wVar);
        this.name_ = wVar.s0(p1.f45010a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w3(q2 q2Var) {
        q2Var.getClass();
        N3();
        this.methods_.add(q2Var);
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
    public void w4(int i10, b3.b bVar) {
        P3();
        this.options_.set(i10, bVar.build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x3(int i10, s2.b bVar) {
        O3();
        this.mixins_.add(i10, bVar.build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x4(int i10, b3 b3Var) {
        b3Var.getClass();
        P3();
        this.options_.set(i10, b3Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y3(int i10, s2 s2Var) {
        s2Var.getClass();
        O3();
        this.mixins_.add(i10, s2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y4(r3.b bVar) {
        this.sourceContext_ = bVar.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z3(s2.b bVar) {
        O3();
        this.mixins_.add(bVar.build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z4(r3 r3Var) {
        r3Var.getClass();
        this.sourceContext_ = r3Var;
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public r3 A() {
        r3 r3Var = this.sourceContext_;
        return r3Var == null ? r3.G2() : r3Var;
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public List<s2> B1() {
        return this.mixins_;
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public q2 G0(int i10) {
        return this.methods_.get(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public List<q2> G1() {
        return this.methods_;
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public int M0() {
        return this.mixins_.size();
    }

    public r2 R3(int i10) {
        return this.methods_.get(i10);
    }

    public List<? extends r2> S3() {
        return this.methods_;
    }

    public t2 T3(int i10) {
        return this.mixins_.get(i10);
    }

    public List<? extends t2> U3() {
        return this.mixins_;
    }

    public c3 V3(int i10) {
        return this.options_.get(i10);
    }

    public List<? extends c3> W3() {
        return this.options_;
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public w a1() {
        return w.z(this.version_);
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public w b() {
        return w.z(this.name_);
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public int c1() {
        return this.methods_.size();
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public List<b3> e() {
        return this.options_;
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public b3 f(int i10) {
        return this.options_.get(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public int g() {
        return this.options_.size();
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public String getName() {
        return this.name_;
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public String getVersion() {
        return this.version_;
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public a4 i() {
        a4 a4VarA = a4.a(this.syntax_);
        return a4VarA == null ? a4.UNRECOGNIZED : a4VarA;
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public s2 o2(int i10) {
        return this.mixins_.get(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.i1
    protected final Object q0(i1.i iVar, Object obj, Object obj2) {
        d3 cVar;
        a aVar = null;
        switch (a.f44868a[iVar.ordinal()]) {
            case 1:
                return new i();
            case 2:
                return new b(aVar);
            case 3:
                return new k3(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0003\u0000\u0001Ȉ\u0002\u001b\u0003\u001b\u0004Ȉ\u0005\t\u0006\u001b\u0007\f", new Object[]{"name_", "methods_", q2.class, "options_", b3.class, "version_", "sourceContext_", "mixins_", s2.class, "syntax_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                d3<i> d3Var = PARSER;
                if (d3Var != null) {
                    return d3Var;
                }
                synchronized (i.class) {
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

    @Override // androidx.datastore.preferences.protobuf.j
    public int s() {
        return this.syntax_;
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public boolean y() {
        return this.sourceContext_ != null;
    }
}