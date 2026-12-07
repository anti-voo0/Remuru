package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.i1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Empty.java */
/* JADX INFO: loaded from: classes2.dex */
public final class i0 extends i1<i0, b> implements j0 {
    private static final i0 DEFAULT_INSTANCE;
    private static volatile d3<i0> PARSER;

    /* JADX INFO: compiled from: Empty.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f44869a;

        static {
            int[] iArr = new int[i1.i.values().length];
            f44869a = iArr;
            try {
                iArr[i1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f44869a[i1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f44869a[i1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f44869a[i1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f44869a[i1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f44869a[i1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f44869a[i1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: Empty.java */
    public static final class b extends i1.b<i0, b> implements j0 {
        /* synthetic */ b(a aVar) {
            this();
        }

        private b() {
            super(i0.DEFAULT_INSTANCE);
        }
    }

    static {
        i0 i0Var = new i0();
        DEFAULT_INSTANCE = i0Var;
        i1.z2(i0.class, i0Var);
    }

    private i0() {
    }

    public static i0 C2() {
        return DEFAULT_INSTANCE;
    }

    public static b D2() {
        return DEFAULT_INSTANCE.j0();
    }

    public static b E2(i0 i0Var) {
        return DEFAULT_INSTANCE.l0(i0Var);
    }

    public static i0 F2(InputStream inputStream) throws IOException {
        return (i0) i1.L1(DEFAULT_INSTANCE, inputStream);
    }

    public static i0 G2(InputStream inputStream, s0 s0Var) throws IOException {
        return (i0) i1.O1(DEFAULT_INSTANCE, inputStream, s0Var);
    }

    public static i0 H2(w wVar) throws InvalidProtocolBufferException {
        return (i0) i1.T1(DEFAULT_INSTANCE, wVar);
    }

    public static i0 I2(w wVar, s0 s0Var) throws InvalidProtocolBufferException {
        return (i0) i1.U1(DEFAULT_INSTANCE, wVar, s0Var);
    }

    public static i0 J2(z zVar) throws IOException {
        return (i0) i1.V1(DEFAULT_INSTANCE, zVar);
    }

    public static i0 K2(z zVar, s0 s0Var) throws IOException {
        return (i0) i1.a2(DEFAULT_INSTANCE, zVar, s0Var);
    }

    public static i0 L2(InputStream inputStream) throws IOException {
        return (i0) i1.d2(DEFAULT_INSTANCE, inputStream);
    }

    public static i0 M2(InputStream inputStream, s0 s0Var) throws IOException {
        return (i0) i1.e2(DEFAULT_INSTANCE, inputStream, s0Var);
    }

    public static i0 N2(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (i0) i1.f2(DEFAULT_INSTANCE, byteBuffer);
    }

    public static i0 O2(ByteBuffer byteBuffer, s0 s0Var) throws InvalidProtocolBufferException {
        return (i0) i1.h2(DEFAULT_INSTANCE, byteBuffer, s0Var);
    }

    public static i0 P2(byte[] bArr) throws InvalidProtocolBufferException {
        return (i0) i1.l2(DEFAULT_INSTANCE, bArr);
    }

    public static i0 Q2(byte[] bArr, s0 s0Var) throws InvalidProtocolBufferException {
        return (i0) i1.m2(DEFAULT_INSTANCE, bArr, s0Var);
    }

    public static d3<i0> R2() {
        return DEFAULT_INSTANCE.p2();
    }

    @Override // androidx.datastore.preferences.protobuf.i1
    protected final Object q0(i1.i iVar, Object obj, Object obj2) {
        d3 cVar;
        a aVar = null;
        switch (a.f44869a[iVar.ordinal()]) {
            case 1:
                return new i0();
            case 2:
                return new b(aVar);
            case 3:
                return new k3(DEFAULT_INSTANCE, "\u0000\u0000", null);
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                d3<i0> d3Var = PARSER;
                if (d3Var != null) {
                    return d3Var;
                }
                synchronized (i0.class) {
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