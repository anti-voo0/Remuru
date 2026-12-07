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

/* JADX INFO: compiled from: Method.java */
/* JADX INFO: loaded from: classes2.dex */
public final class q2 extends i1<q2, b> implements r2 {
    private static final q2 DEFAULT_INSTANCE;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int OPTIONS_FIELD_NUMBER = 6;
    private static volatile d3<q2> PARSER = null;
    public static final int REQUEST_STREAMING_FIELD_NUMBER = 3;
    public static final int REQUEST_TYPE_URL_FIELD_NUMBER = 2;
    public static final int RESPONSE_STREAMING_FIELD_NUMBER = 5;
    public static final int RESPONSE_TYPE_URL_FIELD_NUMBER = 4;
    public static final int SYNTAX_FIELD_NUMBER = 7;
    private boolean requestStreaming_;
    private boolean responseStreaming_;
    private int syntax_;
    private String name_ = "";
    private String requestTypeUrl_ = "";
    private String responseTypeUrl_ = "";
    private p1.k<b3> options_ = h3.e();

    /* JADX INFO: compiled from: Method.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f45052a;

        static {
            int[] iArr = new int[i1.i.values().length];
            f45052a = iArr;
            try {
                iArr[i1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f45052a[i1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f45052a[i1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f45052a[i1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f45052a[i1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f45052a[i1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f45052a[i1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: Method.java */
    public static final class b extends i1.b<q2, b> implements r2 {
        /* synthetic */ b(a aVar) {
            this();
        }

        public b E1() {
            S0();
            ((q2) this.f44872b).h3();
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.r2
        public boolean H0() {
            return ((q2) this.f44872b).H0();
        }

        public b H1() {
            S0();
            q2.Z2((q2) this.f44872b);
            return this;
        }

        public b L1() {
            S0();
            ((q2) this.f44872b).j3();
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.r2
        public String M1() {
            return ((q2) this.f44872b).M1();
        }

        public b O1() {
            S0();
            q2.G2((q2) this.f44872b);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.r2
        public String S1() {
            return ((q2) this.f44872b).S1();
        }

        public b T1() {
            S0();
            ((q2) this.f44872b).l3();
            return this;
        }

        public b U1() {
            S0();
            q2.T2((q2) this.f44872b);
            return this;
        }

        public b V1(int i10) {
            S0();
            ((q2) this.f44872b).G3(i10);
            return this;
        }

        public b a2(String str) {
            S0();
            ((q2) this.f44872b).H3(str);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.r2
        public w b() {
            return ((q2) this.f44872b).b();
        }

        public b d2(w wVar) {
            S0();
            ((q2) this.f44872b).I3(wVar);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.r2
        public List<b3> e() {
            return Collections.unmodifiableList(((q2) this.f44872b).e());
        }

        public b e2(int i10, b3.b bVar) {
            S0();
            ((q2) this.f44872b).J3(i10, bVar);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.r2
        public b3 f(int i10) {
            return ((q2) this.f44872b).f(i10);
        }

        public b f2(int i10, b3 b3Var) {
            S0();
            ((q2) this.f44872b).K3(i10, b3Var);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.r2
        public int g() {
            return ((q2) this.f44872b).g();
        }

        @Override // androidx.datastore.preferences.protobuf.r2
        public String getName() {
            return ((q2) this.f44872b).getName();
        }

        public b h2(boolean z10) {
            S0();
            q2.Y2((q2) this.f44872b, z10);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.r2
        public a4 i() {
            return ((q2) this.f44872b).i();
        }

        public b l1(Iterable<? extends b3> iterable) {
            S0();
            ((q2) this.f44872b).b3(iterable);
            return this;
        }

        public b l2(String str) {
            S0();
            ((q2) this.f44872b).N3(str);
            return this;
        }

        public b m1(int i10, b3.b bVar) {
            S0();
            ((q2) this.f44872b).c3(i10, bVar);
            return this;
        }

        public b m2(w wVar) {
            S0();
            ((q2) this.f44872b).O3(wVar);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.r2
        public boolean n1() {
            return ((q2) this.f44872b).n1();
        }

        public b o1(int i10, b3 b3Var) {
            S0();
            ((q2) this.f44872b).d3(i10, b3Var);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.r2
        public w q1() {
            return ((q2) this.f44872b).q1();
        }

        public b r2(boolean z10) {
            S0();
            q2.F2((q2) this.f44872b, z10);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.r2
        public int s() {
            return ((q2) this.f44872b).s();
        }

        public b s1(b3.b bVar) {
            S0();
            ((q2) this.f44872b).e3(bVar);
            return this;
        }

        public b s2(String str) {
            S0();
            ((q2) this.f44872b).Q3(str);
            return this;
        }

        public b t2(w wVar) {
            S0();
            ((q2) this.f44872b).R3(wVar);
            return this;
        }

        public b v1(b3 b3Var) {
            S0();
            ((q2) this.f44872b).f3(b3Var);
            return this;
        }

        public b v2(a4 a4Var) {
            S0();
            ((q2) this.f44872b).S3(a4Var);
            return this;
        }

        public b w2(int i10) {
            S0();
            q2.R2((q2) this.f44872b, i10);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.r2
        public w x0() {
            return ((q2) this.f44872b).x0();
        }

        public b x1() {
            S0();
            ((q2) this.f44872b).g3();
            return this;
        }

        private b() {
            super(q2.DEFAULT_INSTANCE);
        }
    }

    static {
        q2 q2Var = new q2();
        DEFAULT_INSTANCE = q2Var;
        i1.z2(q2.class, q2Var);
    }

    private q2() {
    }

    public static q2 A3(InputStream inputStream, s0 s0Var) throws IOException {
        return (q2) i1.e2(DEFAULT_INSTANCE, inputStream, s0Var);
    }

    public static q2 B3(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (q2) i1.f2(DEFAULT_INSTANCE, byteBuffer);
    }

    public static q2 C3(ByteBuffer byteBuffer, s0 s0Var) throws InvalidProtocolBufferException {
        return (q2) i1.h2(DEFAULT_INSTANCE, byteBuffer, s0Var);
    }

    public static q2 D3(byte[] bArr) throws InvalidProtocolBufferException {
        return (q2) i1.l2(DEFAULT_INSTANCE, bArr);
    }

    public static q2 E3(byte[] bArr, s0 s0Var) throws InvalidProtocolBufferException {
        return (q2) i1.m2(DEFAULT_INSTANCE, bArr, s0Var);
    }

    static void F2(q2 q2Var, boolean z10) {
        q2Var.responseStreaming_ = z10;
    }

    public static d3<q2> F3() {
        return DEFAULT_INSTANCE.p2();
    }

    static void G2(q2 q2Var) {
        q2Var.responseStreaming_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G3(int i10) {
        n3();
        this.options_.remove(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H3(String str) {
        str.getClass();
        this.name_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I3(w wVar) {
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
    public void J3(int i10, b3.b bVar) {
        n3();
        this.options_.set(i10, bVar.build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K3(int i10, b3 b3Var) {
        b3Var.getClass();
        n3();
        this.options_.set(i10, b3Var);
    }

    private void M3(boolean z10) {
        this.requestStreaming_ = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N3(String str) {
        str.getClass();
        this.requestTypeUrl_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O3(w wVar) {
        wVar.getClass();
        androidx.datastore.preferences.protobuf.a.I(wVar);
        this.requestTypeUrl_ = wVar.s0(p1.f45010a);
    }

    private void P3(boolean z10) {
        this.responseStreaming_ = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q3(String str) {
        str.getClass();
        this.responseTypeUrl_ = str;
    }

    static void R2(q2 q2Var, int i10) {
        q2Var.syntax_ = i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R3(w wVar) {
        wVar.getClass();
        androidx.datastore.preferences.protobuf.a.I(wVar);
        this.responseTypeUrl_ = wVar.s0(p1.f45010a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S3(a4 a4Var) {
        a4Var.getClass();
        this.syntax_ = a4Var.getNumber();
    }

    static void T2(q2 q2Var) {
        q2Var.syntax_ = 0;
    }

    private void T3(int i10) {
        this.syntax_ = i10;
    }

    static void Y2(q2 q2Var, boolean z10) {
        q2Var.requestStreaming_ = z10;
    }

    static void Z2(q2 q2Var) {
        q2Var.requestStreaming_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b3(Iterable<? extends b3> iterable) {
        n3();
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
    public void c3(int i10, b3.b bVar) {
        n3();
        this.options_.add(i10, bVar.build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d3(int i10, b3 b3Var) {
        b3Var.getClass();
        n3();
        this.options_.add(i10, b3Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e3(b3.b bVar) {
        n3();
        this.options_.add((b3) bVar.build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f3(b3 b3Var) {
        b3Var.getClass();
        n3();
        this.options_.add(b3Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g3() {
        this.name_ = DEFAULT_INSTANCE.name_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h3() {
        this.options_ = h3.e();
    }

    private void i3() {
        this.requestStreaming_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j3() {
        this.requestTypeUrl_ = DEFAULT_INSTANCE.requestTypeUrl_;
    }

    private void k3() {
        this.responseStreaming_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l3() {
        this.responseTypeUrl_ = DEFAULT_INSTANCE.responseTypeUrl_;
    }

    private void m3() {
        this.syntax_ = 0;
    }

    private void n3() {
        if (this.options_.b0()) {
            return;
        }
        this.options_ = i1.v1(this.options_);
    }

    public static q2 o3() {
        return DEFAULT_INSTANCE;
    }

    public static b r3() {
        return DEFAULT_INSTANCE.j0();
    }

    public static b s3(q2 q2Var) {
        return DEFAULT_INSTANCE.l0(q2Var);
    }

    public static q2 t3(InputStream inputStream) throws IOException {
        return (q2) i1.L1(DEFAULT_INSTANCE, inputStream);
    }

    public static q2 u3(InputStream inputStream, s0 s0Var) throws IOException {
        return (q2) i1.O1(DEFAULT_INSTANCE, inputStream, s0Var);
    }

    public static q2 v3(w wVar) throws InvalidProtocolBufferException {
        return (q2) i1.T1(DEFAULT_INSTANCE, wVar);
    }

    public static q2 w3(w wVar, s0 s0Var) throws InvalidProtocolBufferException {
        return (q2) i1.U1(DEFAULT_INSTANCE, wVar, s0Var);
    }

    public static q2 x3(z zVar) throws IOException {
        return (q2) i1.V1(DEFAULT_INSTANCE, zVar);
    }

    public static q2 y3(z zVar, s0 s0Var) throws IOException {
        return (q2) i1.a2(DEFAULT_INSTANCE, zVar, s0Var);
    }

    public static q2 z3(InputStream inputStream) throws IOException {
        return (q2) i1.d2(DEFAULT_INSTANCE, inputStream);
    }

    @Override // androidx.datastore.preferences.protobuf.r2
    public boolean H0() {
        return this.requestStreaming_;
    }

    @Override // androidx.datastore.preferences.protobuf.r2
    public String M1() {
        return this.requestTypeUrl_;
    }

    @Override // androidx.datastore.preferences.protobuf.r2
    public String S1() {
        return this.responseTypeUrl_;
    }

    @Override // androidx.datastore.preferences.protobuf.r2
    public w b() {
        return w.z(this.name_);
    }

    @Override // androidx.datastore.preferences.protobuf.r2
    public List<b3> e() {
        return this.options_;
    }

    @Override // androidx.datastore.preferences.protobuf.r2
    public b3 f(int i10) {
        return this.options_.get(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.r2
    public int g() {
        return this.options_.size();
    }

    @Override // androidx.datastore.preferences.protobuf.r2
    public String getName() {
        return this.name_;
    }

    @Override // androidx.datastore.preferences.protobuf.r2
    public a4 i() {
        a4 a4VarA = a4.a(this.syntax_);
        return a4VarA == null ? a4.UNRECOGNIZED : a4VarA;
    }

    @Override // androidx.datastore.preferences.protobuf.r2
    public boolean n1() {
        return this.responseStreaming_;
    }

    public c3 p3(int i10) {
        return this.options_.get(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.i1
    protected final Object q0(i1.i iVar, Object obj, Object obj2) {
        d3 cVar;
        a aVar = null;
        switch (a.f45052a[iVar.ordinal()]) {
            case 1:
                return new q2();
            case 2:
                return new b(aVar);
            case 3:
                return new k3(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003\u0007\u0004Ȉ\u0005\u0007\u0006\u001b\u0007\f", new Object[]{"name_", "requestTypeUrl_", "requestStreaming_", "responseTypeUrl_", "responseStreaming_", "options_", b3.class, "syntax_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                d3<q2> d3Var = PARSER;
                if (d3Var != null) {
                    return d3Var;
                }
                synchronized (q2.class) {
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

    @Override // androidx.datastore.preferences.protobuf.r2
    public w q1() {
        return w.z(this.responseTypeUrl_);
    }

    public List<? extends c3> q3() {
        return this.options_;
    }

    @Override // androidx.datastore.preferences.protobuf.r2
    public int s() {
        return this.syntax_;
    }

    @Override // androidx.datastore.preferences.protobuf.r2
    public w x0() {
        return w.z(this.requestTypeUrl_);
    }
}