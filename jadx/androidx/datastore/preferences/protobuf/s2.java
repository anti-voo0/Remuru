package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.i1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Mixin.java */
/* JADX INFO: loaded from: classes2.dex */
public final class s2 extends i1<s2, b> implements t2 {
    private static final s2 DEFAULT_INSTANCE;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile d3<s2> PARSER = null;
    public static final int ROOT_FIELD_NUMBER = 2;
    private String name_ = "";
    private String root_ = "";

    /* JADX INFO: compiled from: Mixin.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f45126a;

        static {
            int[] iArr = new int[i1.i.values().length];
            f45126a = iArr;
            try {
                iArr[i1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f45126a[i1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f45126a[i1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f45126a[i1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f45126a[i1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f45126a[i1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f45126a[i1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: Mixin.java */
    public static final class b extends i1.b<s2, b> implements t2 {
        /* synthetic */ b(a aVar) {
            this();
        }

        @Override // androidx.datastore.preferences.protobuf.t2
        public w b() {
            return ((s2) this.f44872b).b();
        }

        @Override // androidx.datastore.preferences.protobuf.t2
        public String getName() {
            return ((s2) this.f44872b).getName();
        }

        @Override // androidx.datastore.preferences.protobuf.t2
        public String getRoot() {
            return ((s2) this.f44872b).getRoot();
        }

        public b l1() {
            S0();
            ((s2) this.f44872b).I2();
            return this;
        }

        public b m1() {
            S0();
            ((s2) this.f44872b).J2();
            return this;
        }

        public b o1(String str) {
            S0();
            ((s2) this.f44872b).a3(str);
            return this;
        }

        public b s1(w wVar) {
            S0();
            ((s2) this.f44872b).b3(wVar);
            return this;
        }

        public b v1(String str) {
            S0();
            ((s2) this.f44872b).c3(str);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.t2
        public w w0() {
            return ((s2) this.f44872b).w0();
        }

        public b x1(w wVar) {
            S0();
            ((s2) this.f44872b).d3(wVar);
            return this;
        }

        private b() {
            super(s2.DEFAULT_INSTANCE);
        }
    }

    static {
        s2 s2Var = new s2();
        DEFAULT_INSTANCE = s2Var;
        i1.z2(s2.class, s2Var);
    }

    private s2() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I2() {
        this.name_ = DEFAULT_INSTANCE.name_;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J2() {
        this.root_ = DEFAULT_INSTANCE.root_;
    }

    public static s2 K2() {
        return DEFAULT_INSTANCE;
    }

    public static b L2() {
        return DEFAULT_INSTANCE.j0();
    }

    public static b M2(s2 s2Var) {
        return DEFAULT_INSTANCE.l0(s2Var);
    }

    public static s2 N2(InputStream inputStream) throws IOException {
        return (s2) i1.L1(DEFAULT_INSTANCE, inputStream);
    }

    public static s2 O2(InputStream inputStream, s0 s0Var) throws IOException {
        return (s2) i1.O1(DEFAULT_INSTANCE, inputStream, s0Var);
    }

    public static s2 P2(w wVar) throws InvalidProtocolBufferException {
        return (s2) i1.T1(DEFAULT_INSTANCE, wVar);
    }

    public static s2 Q2(w wVar, s0 s0Var) throws InvalidProtocolBufferException {
        return (s2) i1.U1(DEFAULT_INSTANCE, wVar, s0Var);
    }

    public static s2 R2(z zVar) throws IOException {
        return (s2) i1.V1(DEFAULT_INSTANCE, zVar);
    }

    public static s2 S2(z zVar, s0 s0Var) throws IOException {
        return (s2) i1.a2(DEFAULT_INSTANCE, zVar, s0Var);
    }

    public static s2 T2(InputStream inputStream) throws IOException {
        return (s2) i1.d2(DEFAULT_INSTANCE, inputStream);
    }

    public static s2 U2(InputStream inputStream, s0 s0Var) throws IOException {
        return (s2) i1.e2(DEFAULT_INSTANCE, inputStream, s0Var);
    }

    public static s2 V2(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (s2) i1.f2(DEFAULT_INSTANCE, byteBuffer);
    }

    public static s2 W2(ByteBuffer byteBuffer, s0 s0Var) throws InvalidProtocolBufferException {
        return (s2) i1.h2(DEFAULT_INSTANCE, byteBuffer, s0Var);
    }

    public static s2 X2(byte[] bArr) throws InvalidProtocolBufferException {
        return (s2) i1.l2(DEFAULT_INSTANCE, bArr);
    }

    public static s2 Y2(byte[] bArr, s0 s0Var) throws InvalidProtocolBufferException {
        return (s2) i1.m2(DEFAULT_INSTANCE, bArr, s0Var);
    }

    public static d3<s2> Z2() {
        return DEFAULT_INSTANCE.p2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a3(String str) {
        str.getClass();
        this.name_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b3(w wVar) {
        wVar.getClass();
        androidx.datastore.preferences.protobuf.a.I(wVar);
        this.name_ = wVar.s0(p1.f45010a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c3(String str) {
        str.getClass();
        this.root_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d3(w wVar) {
        wVar.getClass();
        androidx.datastore.preferences.protobuf.a.I(wVar);
        this.root_ = wVar.s0(p1.f45010a);
    }

    @Override // androidx.datastore.preferences.protobuf.t2
    public w b() {
        return w.z(this.name_);
    }

    @Override // androidx.datastore.preferences.protobuf.t2
    public String getName() {
        return this.name_;
    }

    @Override // androidx.datastore.preferences.protobuf.t2
    public String getRoot() {
        return this.root_;
    }

    @Override // androidx.datastore.preferences.protobuf.i1
    protected final Object q0(i1.i iVar, Object obj, Object obj2) {
        d3 cVar;
        a aVar = null;
        switch (a.f45126a[iVar.ordinal()]) {
            case 1:
                return new s2();
            case 2:
                return new b(aVar);
            case 3:
                return new k3(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"name_", "root_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                d3<s2> d3Var = PARSER;
                if (d3Var != null) {
                    return d3Var;
                }
                synchronized (s2.class) {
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

    @Override // androidx.datastore.preferences.protobuf.t2
    public w w0() {
        return w.z(this.root_);
    }
}