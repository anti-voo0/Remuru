package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.a;
import androidx.datastore.preferences.protobuf.i1;
import androidx.datastore.preferences.protobuf.p1;
import androidx.datastore.preferences.protobuf.s4;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: ListValue.java */
/* JADX INFO: loaded from: classes2.dex */
public final class x1 extends i1<x1, b> implements y1 {
    private static final x1 DEFAULT_INSTANCE;
    private static volatile d3<x1> PARSER = null;
    public static final int VALUES_FIELD_NUMBER = 1;
    private p1.k<s4> values_ = h3.e();

    /* JADX INFO: compiled from: ListValue.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f45230a;

        static {
            int[] iArr = new int[i1.i.values().length];
            f45230a = iArr;
            try {
                iArr[i1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f45230a[i1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f45230a[i1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f45230a[i1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f45230a[i1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f45230a[i1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f45230a[i1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: ListValue.java */
    public static final class b extends i1.b<x1, b> implements y1 {
        /* synthetic */ b(a aVar) {
            this();
        }

        public b E1(int i10) {
            S0();
            ((x1) this.f44872b).k3(i10);
            return this;
        }

        public b H1(int i10, s4.b bVar) {
            S0();
            ((x1) this.f44872b).l3(i10, bVar);
            return this;
        }

        public b L1(int i10, s4 s4Var) {
            S0();
            ((x1) this.f44872b).m3(i10, s4Var);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.y1
        public int R0() {
            return ((x1) this.f44872b).R0();
        }

        @Override // androidx.datastore.preferences.protobuf.y1
        public List<s4> g2() {
            return Collections.unmodifiableList(((x1) this.f44872b).g2());
        }

        public b l1(Iterable<? extends s4> iterable) {
            S0();
            ((x1) this.f44872b).L2(iterable);
            return this;
        }

        public b m1(int i10, s4.b bVar) {
            S0();
            ((x1) this.f44872b).M2(i10, bVar);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.y1
        public s4 n2(int i10) {
            return ((x1) this.f44872b).n2(i10);
        }

        public b o1(int i10, s4 s4Var) {
            S0();
            ((x1) this.f44872b).N2(i10, s4Var);
            return this;
        }

        public b s1(s4.b bVar) {
            S0();
            ((x1) this.f44872b).O2(bVar);
            return this;
        }

        public b v1(s4 s4Var) {
            S0();
            ((x1) this.f44872b).P2(s4Var);
            return this;
        }

        public b x1() {
            S0();
            ((x1) this.f44872b).Q2();
            return this;
        }

        private b() {
            super(x1.DEFAULT_INSTANCE);
        }
    }

    static {
        x1 x1Var = new x1();
        DEFAULT_INSTANCE = x1Var;
        i1.z2(x1.class, x1Var);
    }

    private x1() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L2(Iterable<? extends s4> iterable) {
        R2();
        a.AbstractC0392a.Y(iterable, this.values_);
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
    public void M2(int i10, s4.b bVar) {
        R2();
        this.values_.add(i10, bVar.build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N2(int i10, s4 s4Var) {
        s4Var.getClass();
        R2();
        this.values_.add(i10, s4Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O2(s4.b bVar) {
        R2();
        this.values_.add((s4) bVar.build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P2(s4 s4Var) {
        s4Var.getClass();
        R2();
        this.values_.add(s4Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q2() {
        this.values_ = h3.e();
    }

    private void R2() {
        if (this.values_.b0()) {
            return;
        }
        this.values_ = i1.v1(this.values_);
    }

    public static x1 S2() {
        return DEFAULT_INSTANCE;
    }

    public static b V2() {
        return (b) DEFAULT_INSTANCE.j0();
    }

    public static b W2(x1 x1Var) {
        return (b) DEFAULT_INSTANCE.l0(x1Var);
    }

    public static x1 X2(InputStream inputStream) throws IOException {
        return (x1) i1.L1(DEFAULT_INSTANCE, inputStream);
    }

    public static x1 Y2(InputStream inputStream, s0 s0Var) throws IOException {
        return (x1) i1.O1(DEFAULT_INSTANCE, inputStream, s0Var);
    }

    public static x1 Z2(w wVar) throws InvalidProtocolBufferException {
        return (x1) i1.T1(DEFAULT_INSTANCE, wVar);
    }

    public static x1 a3(w wVar, s0 s0Var) throws InvalidProtocolBufferException {
        return (x1) i1.U1(DEFAULT_INSTANCE, wVar, s0Var);
    }

    public static x1 b3(z zVar) throws IOException {
        return (x1) i1.V1(DEFAULT_INSTANCE, zVar);
    }

    public static x1 c3(z zVar, s0 s0Var) throws IOException {
        return (x1) i1.a2(DEFAULT_INSTANCE, zVar, s0Var);
    }

    public static x1 d3(InputStream inputStream) throws IOException {
        return (x1) i1.d2(DEFAULT_INSTANCE, inputStream);
    }

    public static x1 e3(InputStream inputStream, s0 s0Var) throws IOException {
        return (x1) i1.e2(DEFAULT_INSTANCE, inputStream, s0Var);
    }

    public static x1 f3(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (x1) i1.f2(DEFAULT_INSTANCE, byteBuffer);
    }

    public static x1 g3(ByteBuffer byteBuffer, s0 s0Var) throws InvalidProtocolBufferException {
        return (x1) i1.h2(DEFAULT_INSTANCE, byteBuffer, s0Var);
    }

    public static x1 h3(byte[] bArr) throws InvalidProtocolBufferException {
        return (x1) i1.l2(DEFAULT_INSTANCE, bArr);
    }

    public static x1 i3(byte[] bArr, s0 s0Var) throws InvalidProtocolBufferException {
        return (x1) i1.m2(DEFAULT_INSTANCE, bArr, s0Var);
    }

    public static d3<x1> j3() {
        return DEFAULT_INSTANCE.p2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k3(int i10) {
        R2();
        this.values_.remove(i10);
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
    public void l3(int i10, s4.b bVar) {
        R2();
        this.values_.set(i10, bVar.build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m3(int i10, s4 s4Var) {
        s4Var.getClass();
        R2();
        this.values_.set(i10, s4Var);
    }

    @Override // androidx.datastore.preferences.protobuf.y1
    public int R0() {
        return this.values_.size();
    }

    public t4 T2(int i10) {
        return this.values_.get(i10);
    }

    public List<? extends t4> U2() {
        return this.values_;
    }

    @Override // androidx.datastore.preferences.protobuf.y1
    public List<s4> g2() {
        return this.values_;
    }

    @Override // androidx.datastore.preferences.protobuf.y1
    public s4 n2(int i10) {
        return this.values_.get(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.i1
    protected final Object q0(i1.i iVar, Object obj, Object obj2) {
        d3 cVar;
        a aVar = null;
        switch (a.f45230a[iVar.ordinal()]) {
            case 1:
                return new x1();
            case 2:
                return new b(aVar);
            case 3:
                return new k3(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"values_", s4.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                d3<x1> d3Var = PARSER;
                if (d3Var != null) {
                    return d3Var;
                }
                synchronized (x1.class) {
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