package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.i1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: SourceContext.java */
/* JADX INFO: loaded from: classes2.dex */
public final class r3 extends i1<r3, b> implements s3 {
    private static final r3 DEFAULT_INSTANCE;
    public static final int FILE_NAME_FIELD_NUMBER = 1;
    private static volatile d3<r3> PARSER;
    private String fileName_ = "";

    /* JADX INFO: compiled from: SourceContext.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f45104a;

        static {
            int[] iArr = new int[i1.i.values().length];
            f45104a = iArr;
            try {
                iArr[i1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f45104a[i1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f45104a[i1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f45104a[i1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f45104a[i1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f45104a[i1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f45104a[i1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: SourceContext.java */
    public static final class b extends i1.b<r3, b> implements s3 {
        /* synthetic */ b(a aVar) {
            this();
        }

        @Override // androidx.datastore.preferences.protobuf.s3
        public w h1() {
            return ((r3) this.f44872b).h1();
        }

        public b l1() {
            S0();
            ((r3) this.f44872b).F2();
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.s3
        public String m0() {
            return ((r3) this.f44872b).m0();
        }

        public b m1(String str) {
            S0();
            ((r3) this.f44872b).W2(str);
            return this;
        }

        public b o1(w wVar) {
            S0();
            ((r3) this.f44872b).X2(wVar);
            return this;
        }

        private b() {
            super(r3.DEFAULT_INSTANCE);
        }
    }

    static {
        r3 r3Var = new r3();
        DEFAULT_INSTANCE = r3Var;
        i1.z2(r3.class, r3Var);
    }

    private r3() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F2() {
        this.fileName_ = DEFAULT_INSTANCE.fileName_;
    }

    public static r3 G2() {
        return DEFAULT_INSTANCE;
    }

    public static b H2() {
        return DEFAULT_INSTANCE.j0();
    }

    public static b I2(r3 r3Var) {
        return DEFAULT_INSTANCE.l0(r3Var);
    }

    public static r3 J2(InputStream inputStream) throws IOException {
        return (r3) i1.L1(DEFAULT_INSTANCE, inputStream);
    }

    public static r3 K2(InputStream inputStream, s0 s0Var) throws IOException {
        return (r3) i1.O1(DEFAULT_INSTANCE, inputStream, s0Var);
    }

    public static r3 L2(w wVar) throws InvalidProtocolBufferException {
        return (r3) i1.T1(DEFAULT_INSTANCE, wVar);
    }

    public static r3 M2(w wVar, s0 s0Var) throws InvalidProtocolBufferException {
        return (r3) i1.U1(DEFAULT_INSTANCE, wVar, s0Var);
    }

    public static r3 N2(z zVar) throws IOException {
        return (r3) i1.V1(DEFAULT_INSTANCE, zVar);
    }

    public static r3 O2(z zVar, s0 s0Var) throws IOException {
        return (r3) i1.a2(DEFAULT_INSTANCE, zVar, s0Var);
    }

    public static r3 P2(InputStream inputStream) throws IOException {
        return (r3) i1.d2(DEFAULT_INSTANCE, inputStream);
    }

    public static r3 Q2(InputStream inputStream, s0 s0Var) throws IOException {
        return (r3) i1.e2(DEFAULT_INSTANCE, inputStream, s0Var);
    }

    public static r3 R2(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (r3) i1.f2(DEFAULT_INSTANCE, byteBuffer);
    }

    public static r3 S2(ByteBuffer byteBuffer, s0 s0Var) throws InvalidProtocolBufferException {
        return (r3) i1.h2(DEFAULT_INSTANCE, byteBuffer, s0Var);
    }

    public static r3 T2(byte[] bArr) throws InvalidProtocolBufferException {
        return (r3) i1.l2(DEFAULT_INSTANCE, bArr);
    }

    public static r3 U2(byte[] bArr, s0 s0Var) throws InvalidProtocolBufferException {
        return (r3) i1.m2(DEFAULT_INSTANCE, bArr, s0Var);
    }

    public static d3<r3> V2() {
        return DEFAULT_INSTANCE.p2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W2(String str) {
        str.getClass();
        this.fileName_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X2(w wVar) {
        wVar.getClass();
        androidx.datastore.preferences.protobuf.a.I(wVar);
        this.fileName_ = wVar.s0(p1.f45010a);
    }

    @Override // androidx.datastore.preferences.protobuf.s3
    public w h1() {
        return w.z(this.fileName_);
    }

    @Override // androidx.datastore.preferences.protobuf.s3
    public String m0() {
        return this.fileName_;
    }

    @Override // androidx.datastore.preferences.protobuf.i1
    protected final Object q0(i1.i iVar, Object obj, Object obj2) {
        d3 cVar;
        a aVar = null;
        switch (a.f45104a[iVar.ordinal()]) {
            case 1:
                return new r3();
            case 2:
                return new b(aVar);
            case 3:
                return new k3(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"fileName_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                d3<r3> d3Var = PARSER;
                if (d3Var != null) {
                    return d3Var;
                }
                synchronized (r3.class) {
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