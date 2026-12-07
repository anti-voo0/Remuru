package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;
import androidx.datastore.preferences.protobuf.b2;
import androidx.datastore.preferences.protobuf.u4;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: CodedInputStreamReader.java */
/* JADX INFO: loaded from: classes2.dex */
final class a0 implements l3 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f44791g = 3;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f44792h = 7;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f44793i = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final z f44794c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f44795d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f44796e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f44797f = 0;

    /* JADX INFO: compiled from: CodedInputStreamReader.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f44798a;

        static {
            int[] iArr = new int[u4.b.values().length];
            f44798a = iArr;
            try {
                iArr[u4.b.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f44798a[u4.b.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f44798a[u4.b.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f44798a[u4.b.ENUM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f44798a[u4.b.FIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f44798a[u4.b.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f44798a[u4.b.FLOAT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f44798a[u4.b.INT32.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f44798a[u4.b.INT64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f44798a[u4.b.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f44798a[u4.b.SFIXED32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f44798a[u4.b.SFIXED64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f44798a[u4.b.SINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f44798a[u4.b.SINT64.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f44798a[u4.b.STRING.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f44798a[u4.b.UINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f44798a[u4.b.UINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private a0(z zVar) {
        p1.e(zVar, "input");
        this.f44794c = zVar;
        zVar.f45243d = this;
    }

    public static a0 S(z zVar) {
        a0 a0Var = zVar.f45243d;
        return a0Var != null ? a0Var : new a0(zVar);
    }

    private Object T(u4.b bVar, Class<?> cls, s0 s0Var) throws IOException {
        switch (a.f44798a[bVar.ordinal()]) {
            case 1:
                return Boolean.valueOf(w());
            case 2:
                return g();
            case 3:
                return Double.valueOf(readDouble());
            case 4:
                return Integer.valueOf(d());
            case 5:
                return Integer.valueOf(E());
            case 6:
                return Long.valueOf(u());
            case 7:
                return Float.valueOf(readFloat());
            case 8:
                return Integer.valueOf(B());
            case 9:
                return Long.valueOf(t());
            case 10:
                return K(cls, s0Var);
            case 11:
                return Integer.valueOf(H());
            case 12:
                return Long.valueOf(b());
            case 13:
                return Integer.valueOf(e());
            case 14:
                return Long.valueOf(F());
            case 15:
                return I();
            case 16:
                return Integer.valueOf(c());
            case 17:
                return Long.valueOf(i());
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    private <T> T U(n3<T> n3Var, s0 s0Var) throws IOException {
        int i10 = this.f44796e;
        this.f44796e = ((this.f44795d >>> 3) << 3) | 4;
        try {
            T tE = n3Var.e();
            n3Var.g(tE, this, s0Var);
            n3Var.c(tE);
            if (this.f44795d == this.f44796e) {
                return tE;
            }
            throw InvalidProtocolBufferException.h();
        } finally {
            this.f44796e = i10;
        }
    }

    private <T> T V(n3<T> n3Var, s0 s0Var) throws IOException {
        int iZ = this.f44794c.Z();
        z zVar = this.f44794c;
        if (zVar.f45240a >= zVar.f45241b) {
            throw InvalidProtocolBufferException.i();
        }
        int iT = zVar.t(iZ);
        T tE = n3Var.e();
        this.f44794c.f45240a++;
        n3Var.g(tE, this, s0Var);
        n3Var.c(tE);
        this.f44794c.a(0);
        r5.f45240a--;
        this.f44794c.s(iT);
        return tE;
    }

    private void X(int i10) throws IOException {
        if (this.f44794c.h() != i10) {
            throw InvalidProtocolBufferException.l();
        }
    }

    private void Y(int i10) throws IOException {
        if ((this.f44795d & 7) != i10) {
            throw InvalidProtocolBufferException.e();
        }
    }

    private void Z(int i10) throws IOException {
        if ((i10 & 3) != 0) {
            throw InvalidProtocolBufferException.h();
        }
    }

    private void a0(int i10) throws IOException {
        if ((i10 & 7) != 0) {
            throw InvalidProtocolBufferException.h();
        }
    }

    @Override // androidx.datastore.preferences.protobuf.l3
    public void A(List<String> list) throws IOException {
        W(list, true);
    }

    @Override // androidx.datastore.preferences.protobuf.l3
    public int B() throws IOException {
        Y(0);
        return this.f44794c.F();
    }

    @Override // androidx.datastore.preferences.protobuf.l3
    public void C(List<Long> list) throws IOException {
        int iY;
        int iY2;
        if (!(list instanceof z1)) {
            int i10 = this.f44795d & 7;
            if (i10 == 1) {
                do {
                    list.add(Long.valueOf(this.f44794c.B()));
                    if (this.f44794c.i()) {
                        return;
                    } else {
                        iY = this.f44794c.Y();
                    }
                } while (iY == this.f44795d);
                this.f44797f = iY;
                return;
            }
            if (i10 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iZ = this.f44794c.Z();
            a0(iZ);
            int iH = this.f44794c.h() + iZ;
            do {
                list.add(Long.valueOf(this.f44794c.B()));
            } while (this.f44794c.h() < iH);
            return;
        }
        z1 z1Var = (z1) list;
        int i11 = this.f44795d & 7;
        if (i11 == 1) {
            do {
                z1Var.H(this.f44794c.B());
                if (this.f44794c.i()) {
                    return;
                } else {
                    iY2 = this.f44794c.Y();
                }
            } while (iY2 == this.f44795d);
            this.f44797f = iY2;
            return;
        }
        if (i11 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iZ2 = this.f44794c.Z();
        a0(iZ2);
        int iH2 = this.f44794c.h() + iZ2;
        do {
            z1Var.H(this.f44794c.B());
        } while (this.f44794c.h() < iH2);
    }

    @Override // androidx.datastore.preferences.protobuf.l3
    public void D(List<Integer> list) throws IOException {
        int iY;
        int iY2;
        if (!(list instanceof n1)) {
            int i10 = this.f44795d & 7;
            if (i10 == 0) {
                do {
                    list.add(Integer.valueOf(this.f44794c.Z()));
                    if (this.f44794c.i()) {
                        return;
                    } else {
                        iY = this.f44794c.Y();
                    }
                } while (iY == this.f44795d);
                this.f44797f = iY;
                return;
            }
            if (i10 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iH = this.f44794c.h() + this.f44794c.Z();
            do {
                list.add(Integer.valueOf(this.f44794c.Z()));
            } while (this.f44794c.h() < iH);
            X(iH);
            return;
        }
        n1 n1Var = (n1) list;
        int i11 = this.f44795d & 7;
        if (i11 == 0) {
            do {
                n1Var.d0(this.f44794c.Z());
                if (this.f44794c.i()) {
                    return;
                } else {
                    iY2 = this.f44794c.Y();
                }
            } while (iY2 == this.f44795d);
            this.f44797f = iY2;
            return;
        }
        if (i11 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iH2 = this.f44794c.h() + this.f44794c.Z();
        do {
            n1Var.d0(this.f44794c.Z());
        } while (this.f44794c.h() < iH2);
        X(iH2);
    }

    @Override // androidx.datastore.preferences.protobuf.l3
    public int E() throws IOException {
        Y(5);
        return this.f44794c.A();
    }

    @Override // androidx.datastore.preferences.protobuf.l3
    public long F() throws IOException {
        Y(0);
        return this.f44794c.V();
    }

    @Override // androidx.datastore.preferences.protobuf.l3
    public String G() throws IOException {
        Y(2);
        return this.f44794c.W();
    }

    @Override // androidx.datastore.preferences.protobuf.l3
    public int H() throws IOException {
        Y(5);
        return this.f44794c.S();
    }

    @Override // androidx.datastore.preferences.protobuf.l3
    public String I() throws IOException {
        Y(2);
        return this.f44794c.X();
    }

    @Override // androidx.datastore.preferences.protobuf.l3
    public <T> T J(n3<T> n3Var, s0 s0Var) throws IOException {
        Y(3);
        return (T) U(n3Var, s0Var);
    }

    @Override // androidx.datastore.preferences.protobuf.l3
    public <T> T K(Class<T> cls, s0 s0Var) throws IOException {
        Y(2);
        return (T) V(g3.a().i(cls), s0Var);
    }

    @Override // androidx.datastore.preferences.protobuf.l3
    public <T> void L(List<T> list, Class<T> cls, s0 s0Var) throws IOException {
        R(list, g3.a().i(cls), s0Var);
    }

    @Override // androidx.datastore.preferences.protobuf.l3
    public <T> T M(n3<T> n3Var, s0 s0Var) throws IOException {
        Y(2);
        return (T) V(n3Var, s0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.datastore.preferences.protobuf.l3
    public <T> void N(List<T> list, n3<T> n3Var, s0 s0Var) throws IOException {
        int iY;
        int i10 = this.f44795d;
        if ((i10 & 7) != 2) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            list.add(V(n3Var, s0Var));
            if (this.f44794c.i() || this.f44797f != 0) {
                return;
            } else {
                iY = this.f44794c.Y();
            }
        } while (iY == i10);
        this.f44797f = iY;
    }

    @Override // androidx.datastore.preferences.protobuf.l3
    public <T> T O(Class<T> cls, s0 s0Var) throws IOException {
        Y(3);
        return (T) U(g3.a().i(cls), s0Var);
    }

    @Override // androidx.datastore.preferences.protobuf.l3
    public <T> void P(List<T> list, Class<T> cls, s0 s0Var) throws IOException {
        N(list, g3.a().i(cls), s0Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x005e, code lost:
    
        r8.put(r2, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0061, code lost:
    
        r7.f44794c.s(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0066, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.datastore.preferences.protobuf.l3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <K, V> void Q(Map<K, V> map, b2.b<K, V> bVar, s0 s0Var) throws IOException {
        Y(2);
        int iT = this.f44794c.t(this.f44794c.Z());
        Object objT = bVar.f44816b;
        Object objT2 = bVar.f44818d;
        while (true) {
            try {
                int iM = m();
                if (iM == Integer.MAX_VALUE || this.f44794c.i()) {
                    break;
                }
                if (iM == 1) {
                    objT = T(bVar.f44815a, null, null);
                } else if (iM != 2) {
                    try {
                        if (!q()) {
                            throw new InvalidProtocolBufferException("Unable to parse map entry.");
                        }
                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                        if (!q()) {
                            throw new InvalidProtocolBufferException("Unable to parse map entry.");
                        }
                    }
                } else {
                    objT2 = T(bVar.f44817c, bVar.f44818d.getClass(), s0Var);
                }
            } catch (Throwable th) {
                this.f44794c.s(iT);
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.datastore.preferences.protobuf.l3
    public <T> void R(List<T> list, n3<T> n3Var, s0 s0Var) throws IOException {
        int iY;
        int i10 = this.f44795d;
        if ((i10 & 7) != 3) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            list.add(U(n3Var, s0Var));
            if (this.f44794c.i() || this.f44797f != 0) {
                return;
            } else {
                iY = this.f44794c.Y();
            }
        } while (iY == i10);
        this.f44797f = iY;
    }

    public void W(List<String> list, boolean z10) throws IOException {
        int iY;
        int iY2;
        if ((this.f44795d & 7) != 2) {
            throw InvalidProtocolBufferException.e();
        }
        if (!(list instanceof v1) || z10) {
            do {
                list.add(z10 ? I() : G());
                if (this.f44794c.i()) {
                    return;
                } else {
                    iY = this.f44794c.Y();
                }
            } while (iY == this.f44795d);
            this.f44797f = iY;
            return;
        }
        v1 v1Var = (v1) list;
        do {
            v1Var.T1(g());
            if (this.f44794c.i()) {
                return;
            } else {
                iY2 = this.f44794c.Y();
            }
        } while (iY2 == this.f44795d);
        this.f44797f = iY2;
    }

    @Override // androidx.datastore.preferences.protobuf.l3
    public void a(List<Long> list) throws IOException {
        int iY;
        int iY2;
        if (!(list instanceof z1)) {
            int i10 = this.f44795d & 7;
            if (i10 == 0) {
                do {
                    list.add(Long.valueOf(this.f44794c.V()));
                    if (this.f44794c.i()) {
                        return;
                    } else {
                        iY = this.f44794c.Y();
                    }
                } while (iY == this.f44795d);
                this.f44797f = iY;
                return;
            }
            if (i10 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iH = this.f44794c.h() + this.f44794c.Z();
            do {
                list.add(Long.valueOf(this.f44794c.V()));
            } while (this.f44794c.h() < iH);
            X(iH);
            return;
        }
        z1 z1Var = (z1) list;
        int i11 = this.f44795d & 7;
        if (i11 == 0) {
            do {
                z1Var.H(this.f44794c.V());
                if (this.f44794c.i()) {
                    return;
                } else {
                    iY2 = this.f44794c.Y();
                }
            } while (iY2 == this.f44795d);
            this.f44797f = iY2;
            return;
        }
        if (i11 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iH2 = this.f44794c.h() + this.f44794c.Z();
        do {
            z1Var.H(this.f44794c.V());
        } while (this.f44794c.h() < iH2);
        X(iH2);
    }

    @Override // androidx.datastore.preferences.protobuf.l3
    public long b() throws IOException {
        Y(1);
        return this.f44794c.T();
    }

    @Override // androidx.datastore.preferences.protobuf.l3
    public int c() throws IOException {
        Y(0);
        return this.f44794c.Z();
    }

    @Override // androidx.datastore.preferences.protobuf.l3
    public int d() throws IOException {
        Y(0);
        return this.f44794c.z();
    }

    @Override // androidx.datastore.preferences.protobuf.l3
    public int e() throws IOException {
        Y(0);
        return this.f44794c.U();
    }

    @Override // androidx.datastore.preferences.protobuf.l3
    public void f(List<Boolean> list) throws IOException {
        int iY;
        int iY2;
        if (!(list instanceof s)) {
            int i10 = this.f44795d & 7;
            if (i10 == 0) {
                do {
                    list.add(Boolean.valueOf(this.f44794c.u()));
                    if (this.f44794c.i()) {
                        return;
                    } else {
                        iY = this.f44794c.Y();
                    }
                } while (iY == this.f44795d);
                this.f44797f = iY;
                return;
            }
            if (i10 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iH = this.f44794c.h() + this.f44794c.Z();
            do {
                list.add(Boolean.valueOf(this.f44794c.u()));
            } while (this.f44794c.h() < iH);
            X(iH);
            return;
        }
        s sVar = (s) list;
        int i11 = this.f44795d & 7;
        if (i11 == 0) {
            do {
                sVar.C(this.f44794c.u());
                if (this.f44794c.i()) {
                    return;
                } else {
                    iY2 = this.f44794c.Y();
                }
            } while (iY2 == this.f44795d);
            this.f44797f = iY2;
            return;
        }
        if (i11 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iH2 = this.f44794c.h() + this.f44794c.Z();
        do {
            sVar.C(this.f44794c.u());
        } while (this.f44794c.h() < iH2);
        X(iH2);
    }

    @Override // androidx.datastore.preferences.protobuf.l3
    public w g() throws IOException {
        Y(2);
        return this.f44794c.x();
    }

    @Override // androidx.datastore.preferences.protobuf.l3
    public int getTag() {
        return this.f44795d;
    }

    @Override // androidx.datastore.preferences.protobuf.l3
    public void h(List<Integer> list) throws IOException {
        int iY;
        int iY2;
        if (!(list instanceof n1)) {
            int i10 = this.f44795d & 7;
            if (i10 == 0) {
                do {
                    list.add(Integer.valueOf(this.f44794c.U()));
                    if (this.f44794c.i()) {
                        return;
                    } else {
                        iY = this.f44794c.Y();
                    }
                } while (iY == this.f44795d);
                this.f44797f = iY;
                return;
            }
            if (i10 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iH = this.f44794c.h() + this.f44794c.Z();
            do {
                list.add(Integer.valueOf(this.f44794c.U()));
            } while (this.f44794c.h() < iH);
            X(iH);
            return;
        }
        n1 n1Var = (n1) list;
        int i11 = this.f44795d & 7;
        if (i11 == 0) {
            do {
                n1Var.d0(this.f44794c.U());
                if (this.f44794c.i()) {
                    return;
                } else {
                    iY2 = this.f44794c.Y();
                }
            } while (iY2 == this.f44795d);
            this.f44797f = iY2;
            return;
        }
        if (i11 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iH2 = this.f44794c.h() + this.f44794c.Z();
        do {
            n1Var.d0(this.f44794c.U());
        } while (this.f44794c.h() < iH2);
        X(iH2);
    }

    @Override // androidx.datastore.preferences.protobuf.l3
    public long i() throws IOException {
        Y(0);
        return this.f44794c.a0();
    }

    @Override // androidx.datastore.preferences.protobuf.l3
    public void j(List<Long> list) throws IOException {
        int iY;
        int iY2;
        if (!(list instanceof z1)) {
            int i10 = this.f44795d & 7;
            if (i10 == 1) {
                do {
                    list.add(Long.valueOf(this.f44794c.T()));
                    if (this.f44794c.i()) {
                        return;
                    } else {
                        iY = this.f44794c.Y();
                    }
                } while (iY == this.f44795d);
                this.f44797f = iY;
                return;
            }
            if (i10 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iZ = this.f44794c.Z();
            a0(iZ);
            int iH = this.f44794c.h() + iZ;
            do {
                list.add(Long.valueOf(this.f44794c.T()));
            } while (this.f44794c.h() < iH);
            return;
        }
        z1 z1Var = (z1) list;
        int i11 = this.f44795d & 7;
        if (i11 == 1) {
            do {
                z1Var.H(this.f44794c.T());
                if (this.f44794c.i()) {
                    return;
                } else {
                    iY2 = this.f44794c.Y();
                }
            } while (iY2 == this.f44795d);
            this.f44797f = iY2;
            return;
        }
        if (i11 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iZ2 = this.f44794c.Z();
        a0(iZ2);
        int iH2 = this.f44794c.h() + iZ2;
        do {
            z1Var.H(this.f44794c.T());
        } while (this.f44794c.h() < iH2);
    }

    @Override // androidx.datastore.preferences.protobuf.l3
    public void k(List<Integer> list) throws IOException {
        int iY;
        int iY2;
        if (!(list instanceof n1)) {
            int i10 = this.f44795d & 7;
            if (i10 == 0) {
                do {
                    list.add(Integer.valueOf(this.f44794c.F()));
                    if (this.f44794c.i()) {
                        return;
                    } else {
                        iY = this.f44794c.Y();
                    }
                } while (iY == this.f44795d);
                this.f44797f = iY;
                return;
            }
            if (i10 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iH = this.f44794c.h() + this.f44794c.Z();
            do {
                list.add(Integer.valueOf(this.f44794c.F()));
            } while (this.f44794c.h() < iH);
            X(iH);
            return;
        }
        n1 n1Var = (n1) list;
        int i11 = this.f44795d & 7;
        if (i11 == 0) {
            do {
                n1Var.d0(this.f44794c.F());
                if (this.f44794c.i()) {
                    return;
                } else {
                    iY2 = this.f44794c.Y();
                }
            } while (iY2 == this.f44795d);
            this.f44797f = iY2;
            return;
        }
        if (i11 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iH2 = this.f44794c.h() + this.f44794c.Z();
        do {
            n1Var.d0(this.f44794c.F());
        } while (this.f44794c.h() < iH2);
        X(iH2);
    }

    @Override // androidx.datastore.preferences.protobuf.l3
    public void l(List<Integer> list) throws IOException {
        int iY;
        int iY2;
        if (!(list instanceof n1)) {
            int i10 = this.f44795d & 7;
            if (i10 == 2) {
                int iZ = this.f44794c.Z();
                Z(iZ);
                int iH = this.f44794c.h() + iZ;
                do {
                    list.add(Integer.valueOf(this.f44794c.A()));
                } while (this.f44794c.h() < iH);
                return;
            }
            if (i10 != 5) {
                throw InvalidProtocolBufferException.e();
            }
            do {
                list.add(Integer.valueOf(this.f44794c.A()));
                if (this.f44794c.i()) {
                    return;
                } else {
                    iY = this.f44794c.Y();
                }
            } while (iY == this.f44795d);
            this.f44797f = iY;
            return;
        }
        n1 n1Var = (n1) list;
        int i11 = this.f44795d & 7;
        if (i11 == 2) {
            int iZ2 = this.f44794c.Z();
            Z(iZ2);
            int iH2 = this.f44794c.h() + iZ2;
            do {
                n1Var.d0(this.f44794c.A());
            } while (this.f44794c.h() < iH2);
            return;
        }
        if (i11 != 5) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            n1Var.d0(this.f44794c.A());
            if (this.f44794c.i()) {
                return;
            } else {
                iY2 = this.f44794c.Y();
            }
        } while (iY2 == this.f44795d);
        this.f44797f = iY2;
    }

    @Override // androidx.datastore.preferences.protobuf.l3
    public int m() throws IOException {
        int i10 = this.f44797f;
        if (i10 != 0) {
            this.f44795d = i10;
            this.f44797f = 0;
        } else {
            this.f44795d = this.f44794c.Y();
        }
        int i11 = this.f44795d;
        if (i11 == 0 || i11 == this.f44796e) {
            return Integer.MAX_VALUE;
        }
        return i11 >>> 3;
    }

    @Override // androidx.datastore.preferences.protobuf.l3
    public void n(List<String> list) throws IOException {
        W(list, false);
    }

    @Override // androidx.datastore.preferences.protobuf.l3
    public void o(List<Float> list) throws IOException {
        int iY;
        int iY2;
        if (!(list instanceof e1)) {
            int i10 = this.f44795d & 7;
            if (i10 == 2) {
                int iZ = this.f44794c.Z();
                Z(iZ);
                int iH = this.f44794c.h() + iZ;
                do {
                    list.add(Float.valueOf(this.f44794c.C()));
                } while (this.f44794c.h() < iH);
                return;
            }
            if (i10 != 5) {
                throw InvalidProtocolBufferException.e();
            }
            do {
                list.add(Float.valueOf(this.f44794c.C()));
                if (this.f44794c.i()) {
                    return;
                } else {
                    iY = this.f44794c.Y();
                }
            } while (iY == this.f44795d);
            this.f44797f = iY;
            return;
        }
        e1 e1Var = (e1) list;
        int i11 = this.f44795d & 7;
        if (i11 == 2) {
            int iZ2 = this.f44794c.Z();
            Z(iZ2);
            int iH2 = this.f44794c.h() + iZ2;
            do {
                e1Var.P(this.f44794c.C());
            } while (this.f44794c.h() < iH2);
            return;
        }
        if (i11 != 5) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            e1Var.P(this.f44794c.C());
            if (this.f44794c.i()) {
                return;
            } else {
                iY2 = this.f44794c.Y();
            }
        } while (iY2 == this.f44795d);
        this.f44797f = iY2;
    }

    @Override // androidx.datastore.preferences.protobuf.l3
    public boolean p() {
        return this.f44794c.f0();
    }

    @Override // androidx.datastore.preferences.protobuf.l3
    public boolean q() throws IOException {
        int i10;
        if (this.f44794c.i() || (i10 = this.f44795d) == this.f44796e) {
            return false;
        }
        return this.f44794c.g0(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.l3
    public void r(List<w> list) throws IOException {
        int iY;
        if ((this.f44795d & 7) != 2) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            list.add(g());
            if (this.f44794c.i()) {
                return;
            } else {
                iY = this.f44794c.Y();
            }
        } while (iY == this.f44795d);
        this.f44797f = iY;
    }

    @Override // androidx.datastore.preferences.protobuf.l3
    public double readDouble() throws IOException {
        Y(1);
        return this.f44794c.y();
    }

    @Override // androidx.datastore.preferences.protobuf.l3
    public float readFloat() throws IOException {
        Y(5);
        return this.f44794c.C();
    }

    @Override // androidx.datastore.preferences.protobuf.l3
    public void s(List<Double> list) throws IOException {
        int iY;
        int iY2;
        if (!(list instanceof c0)) {
            int i10 = this.f44795d & 7;
            if (i10 == 1) {
                do {
                    list.add(Double.valueOf(this.f44794c.y()));
                    if (this.f44794c.i()) {
                        return;
                    } else {
                        iY = this.f44794c.Y();
                    }
                } while (iY == this.f44795d);
                this.f44797f = iY;
                return;
            }
            if (i10 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iZ = this.f44794c.Z();
            a0(iZ);
            int iH = this.f44794c.h() + iZ;
            do {
                list.add(Double.valueOf(this.f44794c.y()));
            } while (this.f44794c.h() < iH);
            return;
        }
        c0 c0Var = (c0) list;
        int i11 = this.f44795d & 7;
        if (i11 == 1) {
            do {
                c0Var.L(this.f44794c.y());
                if (this.f44794c.i()) {
                    return;
                } else {
                    iY2 = this.f44794c.Y();
                }
            } while (iY2 == this.f44795d);
            this.f44797f = iY2;
            return;
        }
        if (i11 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iZ2 = this.f44794c.Z();
        a0(iZ2);
        int iH2 = this.f44794c.h() + iZ2;
        do {
            c0Var.L(this.f44794c.y());
        } while (this.f44794c.h() < iH2);
    }

    @Override // androidx.datastore.preferences.protobuf.l3
    public long t() throws IOException {
        Y(0);
        return this.f44794c.G();
    }

    @Override // androidx.datastore.preferences.protobuf.l3
    public long u() throws IOException {
        Y(1);
        return this.f44794c.B();
    }

    @Override // androidx.datastore.preferences.protobuf.l3
    public void v(List<Integer> list) throws IOException {
        int iY;
        int iY2;
        if (!(list instanceof n1)) {
            int i10 = this.f44795d & 7;
            if (i10 == 2) {
                int iZ = this.f44794c.Z();
                Z(iZ);
                int iH = this.f44794c.h() + iZ;
                do {
                    list.add(Integer.valueOf(this.f44794c.S()));
                } while (this.f44794c.h() < iH);
                return;
            }
            if (i10 != 5) {
                throw InvalidProtocolBufferException.e();
            }
            do {
                list.add(Integer.valueOf(this.f44794c.S()));
                if (this.f44794c.i()) {
                    return;
                } else {
                    iY = this.f44794c.Y();
                }
            } while (iY == this.f44795d);
            this.f44797f = iY;
            return;
        }
        n1 n1Var = (n1) list;
        int i11 = this.f44795d & 7;
        if (i11 == 2) {
            int iZ2 = this.f44794c.Z();
            Z(iZ2);
            int iH2 = this.f44794c.h() + iZ2;
            do {
                n1Var.d0(this.f44794c.S());
            } while (this.f44794c.h() < iH2);
            return;
        }
        if (i11 != 5) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            n1Var.d0(this.f44794c.S());
            if (this.f44794c.i()) {
                return;
            } else {
                iY2 = this.f44794c.Y();
            }
        } while (iY2 == this.f44795d);
        this.f44797f = iY2;
    }

    @Override // androidx.datastore.preferences.protobuf.l3
    public boolean w() throws IOException {
        Y(0);
        return this.f44794c.u();
    }

    @Override // androidx.datastore.preferences.protobuf.l3
    public void x(List<Long> list) throws IOException {
        int iY;
        int iY2;
        if (!(list instanceof z1)) {
            int i10 = this.f44795d & 7;
            if (i10 == 0) {
                do {
                    list.add(Long.valueOf(this.f44794c.a0()));
                    if (this.f44794c.i()) {
                        return;
                    } else {
                        iY = this.f44794c.Y();
                    }
                } while (iY == this.f44795d);
                this.f44797f = iY;
                return;
            }
            if (i10 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iH = this.f44794c.h() + this.f44794c.Z();
            do {
                list.add(Long.valueOf(this.f44794c.a0()));
            } while (this.f44794c.h() < iH);
            X(iH);
            return;
        }
        z1 z1Var = (z1) list;
        int i11 = this.f44795d & 7;
        if (i11 == 0) {
            do {
                z1Var.H(this.f44794c.a0());
                if (this.f44794c.i()) {
                    return;
                } else {
                    iY2 = this.f44794c.Y();
                }
            } while (iY2 == this.f44795d);
            this.f44797f = iY2;
            return;
        }
        if (i11 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iH2 = this.f44794c.h() + this.f44794c.Z();
        do {
            z1Var.H(this.f44794c.a0());
        } while (this.f44794c.h() < iH2);
        X(iH2);
    }

    @Override // androidx.datastore.preferences.protobuf.l3
    public void y(List<Long> list) throws IOException {
        int iY;
        int iY2;
        if (!(list instanceof z1)) {
            int i10 = this.f44795d & 7;
            if (i10 == 0) {
                do {
                    list.add(Long.valueOf(this.f44794c.G()));
                    if (this.f44794c.i()) {
                        return;
                    } else {
                        iY = this.f44794c.Y();
                    }
                } while (iY == this.f44795d);
                this.f44797f = iY;
                return;
            }
            if (i10 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iH = this.f44794c.h() + this.f44794c.Z();
            do {
                list.add(Long.valueOf(this.f44794c.G()));
            } while (this.f44794c.h() < iH);
            X(iH);
            return;
        }
        z1 z1Var = (z1) list;
        int i11 = this.f44795d & 7;
        if (i11 == 0) {
            do {
                z1Var.H(this.f44794c.G());
                if (this.f44794c.i()) {
                    return;
                } else {
                    iY2 = this.f44794c.Y();
                }
            } while (iY2 == this.f44795d);
            this.f44797f = iY2;
            return;
        }
        if (i11 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iH2 = this.f44794c.h() + this.f44794c.Z();
        do {
            z1Var.H(this.f44794c.G());
        } while (this.f44794c.h() < iH2);
        X(iH2);
    }

    @Override // androidx.datastore.preferences.protobuf.l3
    public void z(List<Integer> list) throws IOException {
        int iY;
        int iY2;
        if (!(list instanceof n1)) {
            int i10 = this.f44795d & 7;
            if (i10 == 0) {
                do {
                    list.add(Integer.valueOf(this.f44794c.z()));
                    if (this.f44794c.i()) {
                        return;
                    } else {
                        iY = this.f44794c.Y();
                    }
                } while (iY == this.f44795d);
                this.f44797f = iY;
                return;
            }
            if (i10 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iH = this.f44794c.h() + this.f44794c.Z();
            do {
                list.add(Integer.valueOf(this.f44794c.z()));
            } while (this.f44794c.h() < iH);
            X(iH);
            return;
        }
        n1 n1Var = (n1) list;
        int i11 = this.f44795d & 7;
        if (i11 == 0) {
            do {
                n1Var.d0(this.f44794c.z());
                if (this.f44794c.i()) {
                    return;
                } else {
                    iY2 = this.f44794c.Y();
                }
            } while (iY2 == this.f44795d);
            this.f44797f = iY2;
            return;
        }
        if (i11 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iH2 = this.f44794c.h() + this.f44794c.Z();
        do {
            n1Var.d0(this.f44794c.z());
        } while (this.f44794c.h() < iH2);
        X(iH2);
    }
}