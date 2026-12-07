package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.w4;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: UnknownFieldSetLite.java */
/* JADX INFO: loaded from: classes2.dex */
public final class n4 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f44946f = 8;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final n4 f44947g = new n4(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f44948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f44949b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f44950c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f44951d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f44952e;

    private n4() {
        this(0, new int[8], new Object[8], true);
    }

    private void b() {
        int i10 = this.f44948a;
        int[] iArr = this.f44949b;
        if (i10 == iArr.length) {
            int i11 = i10 + (i10 < 4 ? 8 : i10 >> 1);
            this.f44949b = Arrays.copyOf(iArr, i11);
            this.f44950c = Arrays.copyOf(this.f44950c, i11);
        }
    }

    private static boolean c(int[] iArr, int[] iArr2, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (iArr[i11] != iArr2[i11]) {
                return false;
            }
        }
        return true;
    }

    private static boolean d(Object[] objArr, Object[] objArr2, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (!objArr[i11].equals(objArr2[i11])) {
                return false;
            }
        }
        return true;
    }

    public static n4 e() {
        return f44947g;
    }

    private static int h(int[] iArr, int i10) {
        int i11 = 17;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 = (i11 * 31) + iArr[i12];
        }
        return i11;
    }

    private static int i(Object[] objArr, int i10) {
        int iHashCode = 17;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode = (iHashCode * 31) + objArr[i11].hashCode();
        }
        return iHashCode;
    }

    private n4 l(z zVar) throws IOException {
        int iY;
        do {
            iY = zVar.Y();
            if (iY == 0) {
                break;
            }
        } while (k(iY, zVar));
        return this;
    }

    static n4 o(n4 n4Var, n4 n4Var2) {
        int i10 = n4Var.f44948a + n4Var2.f44948a;
        int[] iArrCopyOf = Arrays.copyOf(n4Var.f44949b, i10);
        System.arraycopy(n4Var2.f44949b, 0, iArrCopyOf, n4Var.f44948a, n4Var2.f44948a);
        Object[] objArrCopyOf = Arrays.copyOf(n4Var.f44950c, i10);
        System.arraycopy(n4Var2.f44950c, 0, objArrCopyOf, n4Var.f44948a, n4Var2.f44948a);
        return new n4(i10, iArrCopyOf, objArrCopyOf, true);
    }

    static n4 p() {
        return new n4();
    }

    private static void u(int i10, Object obj, w4 w4Var) throws IOException {
        int i11 = i10 >>> 3;
        int i12 = i10 & 7;
        if (i12 == 0) {
            w4Var.F(i11, ((Long) obj).longValue());
            return;
        }
        if (i12 == 1) {
            w4Var.n(i11, ((Long) obj).longValue());
            return;
        }
        if (i12 == 2) {
            w4Var.N(i11, (w) obj);
            return;
        }
        if (i12 != 3) {
            if (i12 != 5) {
                throw new RuntimeException(InvalidProtocolBufferException.e());
            }
            w4Var.c(i11, ((Integer) obj).intValue());
        } else if (w4Var.D() == w4.a.ASCENDING) {
            w4Var.r(i11);
            ((n4) obj).w(w4Var);
            w4Var.t(i11);
        } else {
            w4Var.t(i11);
            ((n4) obj).w(w4Var);
            w4Var.r(i11);
        }
    }

    void a() {
        if (!this.f44952e) {
            throw new UnsupportedOperationException();
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof n4)) {
            return false;
        }
        n4 n4Var = (n4) obj;
        int i10 = this.f44948a;
        return i10 == n4Var.f44948a && c(this.f44949b, n4Var.f44949b, i10) && d(this.f44950c, n4Var.f44950c, this.f44948a);
    }

    public int f() {
        int iA1;
        int i10 = this.f44951d;
        if (i10 != -1) {
            return i10;
        }
        int iF = 0;
        for (int i11 = 0; i11 < this.f44948a; i11++) {
            int i12 = this.f44949b[i11];
            int i13 = i12 >>> 3;
            int i14 = i12 & 7;
            if (i14 == 0) {
                iA1 = CodedOutputStream.a1(i13, ((Long) this.f44950c[i11]).longValue());
            } else if (i14 == 1) {
                iA1 = CodedOutputStream.o0(i13, ((Long) this.f44950c[i11]).longValue());
            } else if (i14 == 2) {
                iA1 = CodedOutputStream.g0(i13, (w) this.f44950c[i11]);
            } else if (i14 == 3) {
                iF = ((n4) this.f44950c[i11]).f() + (CodedOutputStream.X0(i13) * 2) + iF;
            } else {
                if (i14 != 5) {
                    throw new IllegalStateException(InvalidProtocolBufferException.e());
                }
                iA1 = CodedOutputStream.m0(i13, ((Integer) this.f44950c[i11]).intValue());
            }
            iF = iA1 + iF;
        }
        this.f44951d = iF;
        return iF;
    }

    public int g() {
        int i10 = this.f44951d;
        if (i10 != -1) {
            return i10;
        }
        int iK0 = 0;
        for (int i11 = 0; i11 < this.f44948a; i11++) {
            iK0 += CodedOutputStream.K0(this.f44949b[i11] >>> 3, (w) this.f44950c[i11]);
        }
        this.f44951d = iK0;
        return iK0;
    }

    public int hashCode() {
        int i10 = this.f44948a;
        return ((((527 + i10) * 31) + h(this.f44949b, i10)) * 31) + i(this.f44950c, this.f44948a);
    }

    public void j() {
        this.f44952e = false;
    }

    boolean k(int i10, z zVar) throws IOException {
        a();
        int i11 = i10 >>> 3;
        int i12 = i10 & 7;
        if (i12 == 0) {
            r(i10, Long.valueOf(zVar.G()));
            return true;
        }
        if (i12 == 1) {
            r(i10, Long.valueOf(zVar.B()));
            return true;
        }
        if (i12 == 2) {
            r(i10, zVar.x());
            return true;
        }
        if (i12 == 3) {
            n4 n4Var = new n4();
            n4Var.l(zVar);
            zVar.a((i11 << 3) | 4);
            r(i10, n4Var);
            return true;
        }
        if (i12 == 4) {
            return false;
        }
        if (i12 != 5) {
            throw InvalidProtocolBufferException.e();
        }
        r(i10, Integer.valueOf(zVar.A()));
        return true;
    }

    n4 m(int i10, w wVar) {
        a();
        if (i10 == 0) {
            throw new IllegalArgumentException("Zero is not a valid field number.");
        }
        r((i10 << 3) | 2, wVar);
        return this;
    }

    n4 n(int i10, int i11) {
        a();
        if (i10 == 0) {
            throw new IllegalArgumentException("Zero is not a valid field number.");
        }
        r(i10 << 3, Long.valueOf(i11));
        return this;
    }

    final void q(StringBuilder sb2, int i10) {
        for (int i11 = 0; i11 < this.f44948a; i11++) {
            k2.c(sb2, i10, String.valueOf(this.f44949b[i11] >>> 3), this.f44950c[i11]);
        }
    }

    void r(int i10, Object obj) {
        a();
        b();
        int[] iArr = this.f44949b;
        int i11 = this.f44948a;
        iArr[i11] = i10;
        this.f44950c[i11] = obj;
        this.f44948a = i11 + 1;
    }

    public void s(CodedOutputStream codedOutputStream) throws IOException {
        for (int i10 = 0; i10 < this.f44948a; i10++) {
            codedOutputStream.Y1(this.f44949b[i10] >>> 3, (w) this.f44950c[i10]);
        }
    }

    void t(w4 w4Var) throws IOException {
        if (w4Var.D() == w4.a.DESCENDING) {
            for (int i10 = this.f44948a - 1; i10 >= 0; i10--) {
                w4Var.b(this.f44949b[i10] >>> 3, this.f44950c[i10]);
            }
            return;
        }
        for (int i11 = 0; i11 < this.f44948a; i11++) {
            w4Var.b(this.f44949b[i11] >>> 3, this.f44950c[i11]);
        }
    }

    public void v(CodedOutputStream codedOutputStream) throws IOException {
        for (int i10 = 0; i10 < this.f44948a; i10++) {
            int i11 = this.f44949b[i10];
            int i12 = i11 >>> 3;
            int i13 = i11 & 7;
            if (i13 == 0) {
                codedOutputStream.f(i12, ((Long) this.f44950c[i10]).longValue());
            } else if (i13 == 1) {
                codedOutputStream.n(i12, ((Long) this.f44950c[i10]).longValue());
            } else if (i13 == 2) {
                codedOutputStream.N(i12, (w) this.f44950c[i10]);
            } else if (i13 == 3) {
                codedOutputStream.g2(i12, 3);
                ((n4) this.f44950c[i10]).v(codedOutputStream);
                codedOutputStream.g2(i12, 4);
            } else {
                if (i13 != 5) {
                    throw InvalidProtocolBufferException.e();
                }
                codedOutputStream.c(i12, ((Integer) this.f44950c[i10]).intValue());
            }
        }
    }

    public void w(w4 w4Var) throws IOException {
        if (this.f44948a == 0) {
            return;
        }
        if (w4Var.D() == w4.a.ASCENDING) {
            for (int i10 = 0; i10 < this.f44948a; i10++) {
                u(this.f44949b[i10], this.f44950c[i10], w4Var);
            }
            return;
        }
        for (int i11 = this.f44948a - 1; i11 >= 0; i11--) {
            u(this.f44949b[i11], this.f44950c[i11], w4Var);
        }
    }

    private n4(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.f44951d = -1;
        this.f44948a = i10;
        this.f44949b = iArr;
        this.f44950c = objArr;
        this.f44952e = z10;
    }
}