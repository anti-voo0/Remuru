package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.a;
import androidx.datastore.preferences.protobuf.i1;
import androidx.datastore.preferences.protobuf.p1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: FieldMask.java */
/* JADX INFO: loaded from: classes2.dex */
public final class y0 extends i1<y0, b> implements z0 {
    private static final y0 DEFAULT_INSTANCE;
    private static volatile d3<y0> PARSER = null;
    public static final int PATHS_FIELD_NUMBER = 1;
    private p1.k<String> paths_ = h3.e();

    /* JADX INFO: compiled from: FieldMask.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f45233a;

        static {
            int[] iArr = new int[i1.i.values().length];
            f45233a = iArr;
            try {
                iArr[i1.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f45233a[i1.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f45233a[i1.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f45233a[i1.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f45233a[i1.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f45233a[i1.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f45233a[i1.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: FieldMask.java */
    public static final class b extends i1.b<y0, b> implements z0 {
        /* synthetic */ b(a aVar) {
            this();
        }

        @Override // androidx.datastore.preferences.protobuf.z0
        public List<String> A1() {
            return Collections.unmodifiableList(((y0) this.f44872b).A1());
        }

        @Override // androidx.datastore.preferences.protobuf.z0
        public int D1() {
            return ((y0) this.f44872b).D1();
        }

        @Override // androidx.datastore.preferences.protobuf.z0
        public w I0(int i10) {
            return ((y0) this.f44872b).I0(i10);
        }

        public b l1(Iterable<String> iterable) {
            S0();
            ((y0) this.f44872b).H2(iterable);
            return this;
        }

        public b m1(String str) {
            S0();
            ((y0) this.f44872b).I2(str);
            return this;
        }

        public b o1(w wVar) {
            S0();
            ((y0) this.f44872b).J2(wVar);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.z0
        public String p1(int i10) {
            return ((y0) this.f44872b).p1(i10);
        }

        public b s1() {
            S0();
            ((y0) this.f44872b).K2();
            return this;
        }

        public b v1(int i10, String str) {
            S0();
            ((y0) this.f44872b).c3(i10, str);
            return this;
        }

        private b() {
            super(y0.DEFAULT_INSTANCE);
        }
    }

    static {
        y0 y0Var = new y0();
        DEFAULT_INSTANCE = y0Var;
        i1.z2(y0.class, y0Var);
    }

    private y0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H2(Iterable<String> iterable) {
        L2();
        a.AbstractC0392a.Y(iterable, this.paths_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I2(String str) {
        str.getClass();
        L2();
        this.paths_.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J2(w wVar) {
        wVar.getClass();
        androidx.datastore.preferences.protobuf.a.I(wVar);
        L2();
        this.paths_.add(wVar.s0(p1.f45010a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K2() {
        this.paths_ = h3.e();
    }

    private void L2() {
        if (this.paths_.b0()) {
            return;
        }
        this.paths_ = i1.v1(this.paths_);
    }

    public static y0 M2() {
        return DEFAULT_INSTANCE;
    }

    public static b N2() {
        return (b) DEFAULT_INSTANCE.j0();
    }

    public static b O2(y0 y0Var) {
        return (b) DEFAULT_INSTANCE.l0(y0Var);
    }

    public static y0 P2(InputStream inputStream) throws IOException {
        return (y0) i1.L1(DEFAULT_INSTANCE, inputStream);
    }

    public static y0 Q2(InputStream inputStream, s0 s0Var) throws IOException {
        return (y0) i1.O1(DEFAULT_INSTANCE, inputStream, s0Var);
    }

    public static y0 R2(w wVar) throws InvalidProtocolBufferException {
        return (y0) i1.T1(DEFAULT_INSTANCE, wVar);
    }

    public static y0 S2(w wVar, s0 s0Var) throws InvalidProtocolBufferException {
        return (y0) i1.U1(DEFAULT_INSTANCE, wVar, s0Var);
    }

    public static y0 T2(z zVar) throws IOException {
        return (y0) i1.V1(DEFAULT_INSTANCE, zVar);
    }

    public static y0 U2(z zVar, s0 s0Var) throws IOException {
        return (y0) i1.a2(DEFAULT_INSTANCE, zVar, s0Var);
    }

    public static y0 V2(InputStream inputStream) throws IOException {
        return (y0) i1.d2(DEFAULT_INSTANCE, inputStream);
    }

    public static y0 W2(InputStream inputStream, s0 s0Var) throws IOException {
        return (y0) i1.e2(DEFAULT_INSTANCE, inputStream, s0Var);
    }

    public static y0 X2(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (y0) i1.f2(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0 Y2(ByteBuffer byteBuffer, s0 s0Var) throws InvalidProtocolBufferException {
        return (y0) i1.h2(DEFAULT_INSTANCE, byteBuffer, s0Var);
    }

    public static y0 Z2(byte[] bArr) throws InvalidProtocolBufferException {
        return (y0) i1.l2(DEFAULT_INSTANCE, bArr);
    }

    public static y0 a3(byte[] bArr, s0 s0Var) throws InvalidProtocolBufferException {
        return (y0) i1.m2(DEFAULT_INSTANCE, bArr, s0Var);
    }

    public static d3<y0> b3() {
        return DEFAULT_INSTANCE.p2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c3(int i10, String str) {
        str.getClass();
        L2();
        this.paths_.set(i10, str);
    }

    @Override // androidx.datastore.preferences.protobuf.z0
    public List<String> A1() {
        return this.paths_;
    }

    @Override // androidx.datastore.preferences.protobuf.z0
    public int D1() {
        return this.paths_.size();
    }

    @Override // androidx.datastore.preferences.protobuf.z0
    public w I0(int i10) {
        return w.z(this.paths_.get(i10));
    }

    @Override // androidx.datastore.preferences.protobuf.z0
    public String p1(int i10) {
        return this.paths_.get(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.i1
    protected final Object q0(i1.i iVar, Object obj, Object obj2) {
        d3 cVar;
        a aVar = null;
        switch (a.f45233a[iVar.ordinal()]) {
            case 1:
                return new y0();
            case 2:
                return new b(aVar);
            case 3:
                return new k3(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001Ț", new Object[]{"paths_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                d3<y0> d3Var = PARSER;
                if (d3Var != null) {
                    return d3Var;
                }
                synchronized (y0.class) {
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