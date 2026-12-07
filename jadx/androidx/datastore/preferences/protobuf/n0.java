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

/* JADX INFO: compiled from: EnumValue.java */
/* JADX INFO: loaded from: classes2.dex */
public final class n0 extends i1<n0, b> implements o0 {
    private static final n0 DEFAULT_INSTANCE;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int NUMBER_FIELD_NUMBER = 2;
    public static final int OPTIONS_FIELD_NUMBER = 3;
    private static volatile d3<n0> PARSER;
    private int number_;
    private String name_ = "";
    private p1.k<b3> options_ = h3.e();

    /* JADX INFO: compiled from: EnumValue.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f44942a;

        static {
            int[] iArr = new int[i1.i.values().length];
            f44942a = iArr;
            try {
                iArr[i1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f44942a[i1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f44942a[i1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f44942a[i1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f44942a[i1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f44942a[i1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f44942a[i1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: EnumValue.java */
    public static final class b extends i1.b<n0, b> implements o0 {
        /* synthetic */ b(a aVar) {
            this();
        }

        public b E1() {
            S0();
            n0.L2((n0) this.f44872b);
            return this;
        }

        public b H1() {
            S0();
            ((n0) this.f44872b).X2();
            return this;
        }

        public b L1(int i10) {
            S0();
            ((n0) this.f44872b).r3(i10);
            return this;
        }

        public b O1(String str) {
            S0();
            ((n0) this.f44872b).s3(str);
            return this;
        }

        public b T1(w wVar) {
            S0();
            ((n0) this.f44872b).t3(wVar);
            return this;
        }

        public b U1(int i10) {
            S0();
            n0.K2((n0) this.f44872b, i10);
            return this;
        }

        public b V1(int i10, b3.b bVar) {
            S0();
            ((n0) this.f44872b).v3(i10, bVar);
            return this;
        }

        public b a2(int i10, b3 b3Var) {
            S0();
            ((n0) this.f44872b).w3(i10, b3Var);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.o0
        public w b() {
            return ((n0) this.f44872b).b();
        }

        @Override // androidx.datastore.preferences.protobuf.o0
        public List<b3> e() {
            return Collections.unmodifiableList(((n0) this.f44872b).e());
        }

        @Override // androidx.datastore.preferences.protobuf.o0
        public b3 f(int i10) {
            return ((n0) this.f44872b).f(i10);
        }

        @Override // androidx.datastore.preferences.protobuf.o0
        public int g() {
            return ((n0) this.f44872b).g();
        }

        @Override // androidx.datastore.preferences.protobuf.o0
        public String getName() {
            return ((n0) this.f44872b).getName();
        }

        @Override // androidx.datastore.preferences.protobuf.o0
        public int getNumber() {
            return ((n0) this.f44872b).getNumber();
        }

        public b l1(Iterable<? extends b3> iterable) {
            S0();
            ((n0) this.f44872b).Q2(iterable);
            return this;
        }

        public b m1(int i10, b3.b bVar) {
            S0();
            ((n0) this.f44872b).R2(i10, bVar);
            return this;
        }

        public b o1(int i10, b3 b3Var) {
            S0();
            ((n0) this.f44872b).S2(i10, b3Var);
            return this;
        }

        public b s1(b3.b bVar) {
            S0();
            ((n0) this.f44872b).T2(bVar);
            return this;
        }

        public b v1(b3 b3Var) {
            S0();
            ((n0) this.f44872b).U2(b3Var);
            return this;
        }

        public b x1() {
            S0();
            ((n0) this.f44872b).V2();
            return this;
        }

        private b() {
            super(n0.DEFAULT_INSTANCE);
        }
    }

    static {
        n0 n0Var = new n0();
        DEFAULT_INSTANCE = n0Var;
        i1.z2(n0.class, n0Var);
    }

    private n0() {
    }

    static void K2(n0 n0Var, int i10) {
        n0Var.number_ = i10;
    }

    static void L2(n0 n0Var) {
        n0Var.number_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q2(Iterable<? extends b3> iterable) {
        Y2();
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
    public void R2(int i10, b3.b bVar) {
        Y2();
        this.options_.add(i10, bVar.build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S2(int i10, b3 b3Var) {
        b3Var.getClass();
        Y2();
        this.options_.add(i10, b3Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T2(b3.b bVar) {
        Y2();
        this.options_.add((b3) bVar.build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U2(b3 b3Var) {
        b3Var.getClass();
        Y2();
        this.options_.add(b3Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V2() {
        this.name_ = DEFAULT_INSTANCE.name_;
    }

    private void W2() {
        this.number_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X2() {
        this.options_ = h3.e();
    }

    private void Y2() {
        if (this.options_.b0()) {
            return;
        }
        this.options_ = i1.v1(this.options_);
    }

    public static n0 Z2() {
        return DEFAULT_INSTANCE;
    }

    public static b c3() {
        return (b) DEFAULT_INSTANCE.j0();
    }

    public static b d3(n0 n0Var) {
        return (b) DEFAULT_INSTANCE.l0(n0Var);
    }

    public static n0 e3(InputStream inputStream) throws IOException {
        return (n0) i1.L1(DEFAULT_INSTANCE, inputStream);
    }

    public static n0 f3(InputStream inputStream, s0 s0Var) throws IOException {
        return (n0) i1.O1(DEFAULT_INSTANCE, inputStream, s0Var);
    }

    public static n0 g3(w wVar) throws InvalidProtocolBufferException {
        return (n0) i1.T1(DEFAULT_INSTANCE, wVar);
    }

    public static n0 h3(w wVar, s0 s0Var) throws InvalidProtocolBufferException {
        return (n0) i1.U1(DEFAULT_INSTANCE, wVar, s0Var);
    }

    public static n0 i3(z zVar) throws IOException {
        return (n0) i1.V1(DEFAULT_INSTANCE, zVar);
    }

    public static n0 j3(z zVar, s0 s0Var) throws IOException {
        return (n0) i1.a2(DEFAULT_INSTANCE, zVar, s0Var);
    }

    public static n0 k3(InputStream inputStream) throws IOException {
        return (n0) i1.d2(DEFAULT_INSTANCE, inputStream);
    }

    public static n0 l3(InputStream inputStream, s0 s0Var) throws IOException {
        return (n0) i1.e2(DEFAULT_INSTANCE, inputStream, s0Var);
    }

    public static n0 m3(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (n0) i1.f2(DEFAULT_INSTANCE, byteBuffer);
    }

    public static n0 n3(ByteBuffer byteBuffer, s0 s0Var) throws InvalidProtocolBufferException {
        return (n0) i1.h2(DEFAULT_INSTANCE, byteBuffer, s0Var);
    }

    public static n0 o3(byte[] bArr) throws InvalidProtocolBufferException {
        return (n0) i1.l2(DEFAULT_INSTANCE, bArr);
    }

    public static n0 p3(byte[] bArr, s0 s0Var) throws InvalidProtocolBufferException {
        return (n0) i1.m2(DEFAULT_INSTANCE, bArr, s0Var);
    }

    public static d3<n0> q3() {
        return DEFAULT_INSTANCE.p2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r3(int i10) {
        Y2();
        this.options_.remove(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s3(String str) {
        str.getClass();
        this.name_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t3(w wVar) {
        wVar.getClass();
        androidx.datastore.preferences.protobuf.a.I(wVar);
        this.name_ = wVar.s0(p1.f45010a);
    }

    private void u3(int i10) {
        this.number_ = i10;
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
    public void v3(int i10, b3.b bVar) {
        Y2();
        this.options_.set(i10, bVar.build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w3(int i10, b3 b3Var) {
        b3Var.getClass();
        Y2();
        this.options_.set(i10, b3Var);
    }

    public c3 a3(int i10) {
        return this.options_.get(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public w b() {
        return w.z(this.name_);
    }

    public List<? extends c3> b3() {
        return this.options_;
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public List<b3> e() {
        return this.options_;
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public b3 f(int i10) {
        return this.options_.get(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public int g() {
        return this.options_.size();
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public String getName() {
        return this.name_;
    }

    @Override // androidx.datastore.preferences.protobuf.o0
    public int getNumber() {
        return this.number_;
    }

    @Override // androidx.datastore.preferences.protobuf.i1
    protected final Object q0(i1.i iVar, Object obj, Object obj2) {
        d3 cVar;
        a aVar = null;
        switch (a.f44942a[iVar.ordinal()]) {
            case 1:
                return new n0();
            case 2:
                return new b(aVar);
            case 3:
                return new k3(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001Ȉ\u0002\u0004\u0003\u001b", new Object[]{"name_", "number_", "options_", b3.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                d3<n0> d3Var = PARSER;
                if (d3Var != null) {
                    return d3Var;
                }
                synchronized (n0.class) {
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
}