package org.objectweb.asm;

/* JADX INFO: compiled from: SymbolTable.java */
/* JADX INFO: loaded from: classes7.dex */
final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final g f117287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f117288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f117289c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f117290d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f117291e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a[] f117292f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f117293g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private d f117294h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f117295i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private d f117296j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f117297k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private a[] f117298l;

    a0(g gVar) {
        this.f117287a = gVar;
        this.f117288b = null;
        this.f117292f = new a[256];
        this.f117293g = 1;
        this.f117294h = new d();
    }

    private void A(int i10, String str, String str2) {
        a(new a(i10, 12, str, str2, Y(12, str, str2)));
    }

    private void E(int i10, String str) {
        a(new a(i10, 1, str, W(1, str)));
    }

    private z F(int i10, String str) {
        int iW = W(i10, str);
        for (a aVarN = N(iW); aVarN != null; aVarN = aVarN.D) {
            if (aVarN.f117798b == i10 && aVarN.C == iW && aVarN.f117801e.equals(str)) {
                return aVarN;
            }
        }
        this.f117294h.e(i10, D(str));
        int i11 = this.f117293g;
        this.f117293g = i11 + 1;
        a aVar = new a(i11, i10, str, iW);
        c0(aVar);
        return aVar;
    }

    private void G(int i10, int i11, String str) {
        a(new a(i10, i11, str, W(i11, str)));
    }

    private int J(a aVar) {
        if (this.f117298l == null) {
            this.f117298l = new a[16];
        }
        int i10 = this.f117297k;
        a[] aVarArr = this.f117298l;
        if (i10 == aVarArr.length) {
            a[] aVarArr2 = new a[aVarArr.length * 2];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, aVarArr.length);
            this.f117298l = aVarArr2;
        }
        a[] aVarArr3 = this.f117298l;
        int i11 = this.f117297k;
        this.f117297k = i11 + 1;
        aVarArr3[i11] = aVar;
        c0(aVar);
        return aVar.f117797a;
    }

    private void M(e eVar, char[] cArr) {
        byte[] bArr = eVar.f117378c;
        int i10 = eVar.i();
        int iP = eVar.P(i10 - 2);
        while (true) {
            if (iP <= 0) {
                break;
            }
            if ("BootstrapMethods".equals(eVar.O(i10, cArr))) {
                this.f117295i = eVar.P(i10 + 6);
                break;
            } else {
                i10 += eVar.z(i10 + 2) + 6;
                iP--;
            }
        }
        if (this.f117295i > 0) {
            int i11 = i10 + 8;
            int iZ = eVar.z(i10 + 2) - 2;
            d dVar = new d(iZ);
            this.f117296j = dVar;
            dVar.h(bArr, i11, iZ);
            int i12 = i11;
            for (int i13 = 0; i13 < this.f117295i; i13++) {
                int i14 = i12 - i11;
                int iP2 = eVar.P(i12);
                int iP3 = eVar.P(i12 + 2);
                i12 += 4;
                int iHashCode = eVar.u(iP2, cArr).hashCode();
                while (true) {
                    int i15 = iP3 - 1;
                    if (iP3 > 0) {
                        int iP4 = eVar.P(i12);
                        i12 += 2;
                        iHashCode ^= eVar.u(iP4, cArr).hashCode();
                        iP3 = i15;
                    }
                }
                a(new a(i13, 64, i14, iHashCode & Integer.MAX_VALUE));
            }
        }
    }

    private a N(int i10) {
        a[] aVarArr = this.f117292f;
        return aVarArr[i10 % aVarArr.length];
    }

    private static int U(int i10, int i11) {
        return (i10 + i11) & Integer.MAX_VALUE;
    }

    private static int V(int i10, long j10) {
        return (i10 + ((int) j10) + ((int) (j10 >>> 32))) & Integer.MAX_VALUE;
    }

    private static int W(int i10, String str) {
        return Integer.MAX_VALUE & (str.hashCode() + i10);
    }

    private static int X(int i10, String str, int i11) {
        return Integer.MAX_VALUE & (str.hashCode() + i10 + i11);
    }

    private static int Y(int i10, String str, String str2) {
        return Integer.MAX_VALUE & ((str2.hashCode() * str.hashCode()) + i10);
    }

    private static int Z(int i10, String str, String str2, int i11) {
        return Integer.MAX_VALUE & (((i11 + 1) * str2.hashCode() * str.hashCode()) + i10);
    }

    private void a(a aVar) {
        this.f117291e++;
        int i10 = aVar.C;
        a[] aVarArr = this.f117292f;
        int length = i10 % aVarArr.length;
        aVar.D = aVarArr[length];
        aVarArr[length] = aVar;
    }

    private static int a0(int i10, String str, String str2, String str3) {
        return Integer.MAX_VALUE & ((str3.hashCode() * str2.hashCode() * str.hashCode()) + i10);
    }

    private z b(int i10, int i11, int i12) {
        byte[] bArr = this.f117296j.f117344a;
        for (a aVarN = N(i12); aVarN != null; aVarN = aVarN.D) {
            if (aVarN.f117798b == 64 && aVarN.C == i12) {
                int i13 = (int) aVarN.f117802f;
                for (int i14 = 0; i14 < i11; i14++) {
                    if (bArr[i10 + i14] != bArr[i13 + i14]) {
                        break;
                    }
                }
                this.f117296j.f117345b = i10;
                return aVarN;
            }
        }
        int i15 = this.f117295i;
        this.f117295i = i15 + 1;
        a aVar = new a(i15, 64, i10, i12);
        c0(aVar);
        return aVar;
    }

    private static int b0(int i10, String str, String str2, String str3, int i11) {
        return Integer.MAX_VALUE & ((str3.hashCode() * str2.hashCode() * str.hashCode() * i11) + i10);
    }

    private a c0(a aVar) {
        int i10 = this.f117291e;
        a[] aVarArr = this.f117292f;
        if (i10 > (aVarArr.length * 3) / 4) {
            int length = aVarArr.length;
            int i11 = (length * 2) + 1;
            a[] aVarArr2 = new a[i11];
            for (int i12 = length - 1; i12 >= 0; i12--) {
                a aVar2 = this.f117292f[i12];
                while (aVar2 != null) {
                    int i13 = aVar2.C % i11;
                    a aVar3 = aVar2.D;
                    aVar2.D = aVarArr2[i13];
                    aVarArr2[i13] = aVar2;
                    aVar2 = aVar3;
                }
            }
            this.f117292f = aVarArr2;
        }
        this.f117291e++;
        int i14 = aVar.C;
        a[] aVarArr3 = this.f117292f;
        int length2 = i14 % aVarArr3.length;
        aVar.D = aVarArr3[length2];
        aVarArr3[length2] = aVar;
        return aVar;
    }

    private z h(int i10, String str, String str2, int i11) {
        int iZ = Z(i10, str, str2, i11);
        for (a aVarN = N(iZ); aVarN != null; aVarN = aVarN.D) {
            if (aVarN.f117798b == i10 && aVarN.C == iZ && aVarN.f117802f == i11 && aVarN.f117800d.equals(str) && aVarN.f117801e.equals(str2)) {
                return aVarN;
            }
        }
        this.f117294h.f(i10, i11, z(str, str2));
        int i12 = this.f117293g;
        this.f117293g = i12 + 1;
        a aVar = new a(i12, i10, null, str, str2, i11, iZ);
        c0(aVar);
        return aVar;
    }

    private void i(int i10, int i11, String str, String str2, int i12) {
        a(new a(i11, i10, null, str, str2, i12, Z(i10, str, str2, i12)));
    }

    private z m(int i10, int i11) {
        int iU = U(i10, i11);
        for (a aVarN = N(iU); aVarN != null; aVarN = aVarN.D) {
            if (aVarN.f117798b == i10 && aVarN.C == iU && aVarN.f117802f == i11) {
                return aVarN;
            }
        }
        this.f117294h.g(i10).i(i11);
        int i12 = this.f117293g;
        this.f117293g = i12 + 1;
        a aVar = new a(i12, i10, i11, iU);
        c0(aVar);
        return aVar;
    }

    private void n(int i10, int i11, int i12) {
        a(new a(i10, i11, i12, U(i11, i12)));
    }

    private z q(int i10, long j10) {
        int iV = V(i10, j10);
        for (a aVarN = N(iV); aVarN != null; aVarN = aVarN.D) {
            if (aVarN.f117798b == i10 && aVarN.C == iV && aVarN.f117802f == j10) {
                return aVarN;
            }
        }
        int i11 = this.f117293g;
        this.f117294h.g(i10).j(j10);
        this.f117293g += 2;
        a aVar = new a(i11, i10, j10, iV);
        c0(aVar);
        return aVar;
    }

    private void r(int i10, int i11, long j10) {
        a(new a(i10, i11, j10, V(i11, j10)));
    }

    private a s(int i10, String str, String str2, String str3) {
        int iA0 = a0(i10, str, str2, str3);
        for (a aVarN = N(iA0); aVarN != null; aVarN = aVarN.D) {
            if (aVarN.f117798b == i10 && aVarN.C == iA0 && aVarN.f117799c.equals(str) && aVarN.f117800d.equals(str2) && aVarN.f117801e.equals(str3)) {
                return aVarN;
            }
        }
        this.f117294h.f(i10, F(7, str).f117797a, z(str2, str3));
        int i11 = this.f117293g;
        this.f117293g = i11 + 1;
        a aVar = new a(i11, i10, str, str2, str3, 0L, iA0);
        c0(aVar);
        return aVar;
    }

    private void t(int i10, int i11, String str, String str2, String str3) {
        a(new a(i10, i11, str, str2, str3, 0L, a0(i11, str, str2, str3)));
    }

    private void v(int i10, int i11, String str, String str2, String str3) {
        a(new a(i10, 15, str, str2, str3, i11, b0(15, str, str2, str3, i11)));
    }

    z B(String str) {
        return F(20, str);
    }

    z C(String str) {
        return F(8, str);
    }

    int D(String str) {
        int iW = W(1, str);
        for (a aVarN = N(iW); aVarN != null; aVarN = aVarN.D) {
            if (aVarN.f117798b == 1 && aVarN.C == iW && aVarN.f117801e.equals(str)) {
                return aVarN.f117797a;
            }
        }
        this.f117294h.g(1).l(str);
        int i10 = this.f117293g;
        this.f117293g = i10 + 1;
        c0(new a(i10, 1, str, iW));
        return i10;
    }

    int H(int i10, int i11) {
        long j10;
        long j11;
        if (i10 < i11) {
            j10 = i10;
            j11 = i11;
        } else {
            j10 = i11;
            j11 = i10;
        }
        long j12 = j10 | (j11 << 32);
        int iU = U(130, i10 + i11);
        for (a aVarN = N(iU); aVarN != null; aVarN = aVarN.D) {
            if (aVarN.f117798b == 130 && aVarN.C == iU && aVarN.f117802f == j12) {
                return aVarN.f117803g;
            }
        }
        a[] aVarArr = this.f117298l;
        int I = I(this.f117287a.r(aVarArr[i10].f117801e, aVarArr[i11].f117801e));
        a aVar = new a(this.f117297k, 130, j12, iU);
        c0(aVar);
        aVar.f117803g = I;
        return I;
    }

    int I(String str) {
        int iW = W(128, str);
        for (a aVarN = N(iW); aVarN != null; aVarN = aVarN.D) {
            if (aVarN.f117798b == 128 && aVarN.C == iW && aVarN.f117801e.equals(str)) {
                return aVarN.f117797a;
            }
        }
        return J(new a(this.f117297k, 128, str, iW));
    }

    int K(String str, int i10) {
        int iX = X(129, str, i10);
        for (a aVarN = N(iX); aVarN != null; aVarN = aVarN.D) {
            if (aVarN.f117798b == 129 && aVarN.C == iX && aVarN.f117802f == i10 && aVarN.f117801e.equals(str)) {
                return aVarN.f117797a;
            }
        }
        return J(new a(this.f117297k, 129, str, i10, iX));
    }

    int L() {
        if (this.f117296j == null) {
            return 0;
        }
        D("BootstrapMethods");
        return this.f117296j.f117345b + 8;
    }

    String O() {
        return this.f117290d;
    }

    int P() {
        return this.f117293g;
    }

    int Q() {
        return this.f117294h.f117345b;
    }

    int R() {
        return this.f117289c;
    }

    e S() {
        return this.f117288b;
    }

    z T(int i10) {
        return this.f117298l[i10];
    }

    z c(p pVar, Object... objArr) {
        d dVar = this.f117296j;
        if (dVar == null) {
            dVar = new d();
            this.f117296j = dVar;
        }
        int length = objArr.length;
        int[] iArr = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            iArr[i10] = d(objArr[i10]).f117797a;
        }
        int i11 = dVar.f117345b;
        dVar.k(u(pVar.d(), pVar.c(), pVar.b(), pVar.a(), pVar.e()).f117797a);
        dVar.k(length);
        for (int i12 = 0; i12 < length; i12++) {
            dVar.k(iArr[i12]);
        }
        int i13 = dVar.f117345b - i11;
        int iHashCode = pVar.hashCode();
        for (Object obj : objArr) {
            iHashCode ^= obj.hashCode();
        }
        return b(i11, i13, iHashCode & Integer.MAX_VALUE);
    }

    z d(Object obj) {
        if (obj instanceof Integer) {
            return m(3, ((Integer) obj).intValue());
        }
        if (obj instanceof Byte) {
            return m(3, ((Byte) obj).intValue());
        }
        if (obj instanceof Character) {
            return m(3, ((Character) obj).charValue());
        }
        if (obj instanceof Short) {
            return m(3, ((Short) obj).intValue());
        }
        if (obj instanceof Boolean) {
            return m(3, ((Boolean) obj).booleanValue() ? 1 : 0);
        }
        if (obj instanceof Float) {
            return k(((Float) obj).floatValue());
        }
        if (obj instanceof Long) {
            return q(5, ((Long) obj).longValue());
        }
        if (obj instanceof Double) {
            return f(((Double) obj).doubleValue());
        }
        if (obj instanceof String) {
            return F(8, (String) obj);
        }
        if (obj instanceof b0) {
            b0 b0Var = (b0) obj;
            int iA = b0Var.A();
            return iA == 10 ? F(7, b0Var.n()) : iA == 11 ? F(16, b0Var.j()) : F(7, b0Var.j());
        }
        if (obj instanceof p) {
            p pVar = (p) obj;
            return u(pVar.d(), pVar.c(), pVar.b(), pVar.a(), pVar.e());
        }
        if (!(obj instanceof h)) {
            throw new IllegalArgumentException(androidx.compose.runtime.d0.a("value ", obj));
        }
        h hVar = (h) obj;
        return g(hVar.f(), hVar.e(), hVar.a(), hVar.d());
    }

    void d0(d dVar) {
        if (this.f117296j != null) {
            d dVarK = dVar.k(D("BootstrapMethods")).i(this.f117296j.f117345b + 2).k(this.f117295i);
            d dVar2 = this.f117296j;
            dVarK.h(dVar2.f117344a, 0, dVar2.f117345b);
        }
    }

    z e(String str) {
        return F(7, str);
    }

    void e0(d dVar) {
        d dVarK = dVar.k(this.f117293g);
        d dVar2 = this.f117294h;
        dVarK.h(dVar2.f117344a, 0, dVar2.f117345b);
    }

    z f(double d10) {
        return q(6, Double.doubleToRawLongBits(d10));
    }

    int f0(int i10, String str) {
        this.f117289c = i10;
        this.f117290d = str;
        return F(7, str).f117797a;
    }

    z g(String str, String str2, p pVar, Object... objArr) {
        return h(17, str, str2, c(pVar, objArr).f117797a);
    }

    z j(String str, String str2, String str3) {
        return s(9, str, str2, str3);
    }

    z k(float f10) {
        return m(4, Float.floatToRawIntBits(f10));
    }

    z l(int i10) {
        return m(3, i10);
    }

    z o(String str, String str2, p pVar, Object... objArr) {
        return h(18, str, str2, c(pVar, objArr).f117797a);
    }

    z p(long j10) {
        return q(5, j10);
    }

    z u(int i10, String str, String str2, String str3, boolean z10) {
        int iB0 = b0(15, str, str2, str3, i10);
        for (a aVarN = N(iB0); aVarN != null; aVarN = aVarN.D) {
            if (aVarN.f117798b == 15 && aVarN.C == iB0 && aVarN.f117802f == i10 && aVarN.f117799c.equals(str) && aVarN.f117800d.equals(str2) && aVarN.f117801e.equals(str3)) {
                return aVarN;
            }
        }
        if (i10 <= 4) {
            this.f117294h.d(15, i10, s(9, str, str2, str3).f117797a);
        } else {
            this.f117294h.d(15, i10, x(str, str2, str3, z10).f117797a);
        }
        int i11 = this.f117293g;
        this.f117293g = i11 + 1;
        a aVar = new a(i11, 15, str, str2, str3, i10, iB0);
        c0(aVar);
        return aVar;
    }

    z w(String str) {
        return F(16, str);
    }

    z x(String str, String str2, String str3, boolean z10) {
        return s(z10 ? 11 : 10, str, str2, str3);
    }

    z y(String str) {
        return F(19, str);
    }

    int z(String str, String str2) {
        int iY = Y(12, str, str2);
        for (a aVarN = N(iY); aVarN != null; aVarN = aVarN.D) {
            if (aVarN.f117798b == 12 && aVarN.C == iY && aVarN.f117800d.equals(str) && aVarN.f117801e.equals(str2)) {
                return aVarN.f117797a;
            }
        }
        this.f117294h.f(12, D(str), D(str2));
        int i10 = this.f117293g;
        this.f117293g = i10 + 1;
        c0(new a(i10, 12, str, str2, iY));
        return i10;
    }

    /* JADX INFO: compiled from: SymbolTable.java */
    private static class a extends z {
        final int C;
        a D;

        a(int i10, int i11, String str, String str2, String str3, long j10, int i12) {
            super(i10, i11, str, str2, str3, j10);
            this.C = i12;
        }

        a(int i10, int i11, String str, int i12) {
            super(i10, i11, null, null, str, 0L);
            this.C = i12;
        }

        a(int i10, int i11, String str, long j10, int i12) {
            super(i10, i11, null, null, str, j10);
            this.C = i12;
        }

        a(int i10, int i11, String str, String str2, int i12) {
            super(i10, i11, null, str, str2, 0L);
            this.C = i12;
        }

        a(int i10, int i11, long j10, int i12) {
            super(i10, i11, null, null, null, j10);
            this.C = i12;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0103  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    a0(g gVar, e eVar) {
        byte b10;
        int i10;
        a0 a0Var;
        this.f117287a = gVar;
        this.f117288b = eVar;
        byte[] bArr = eVar.f117378c;
        int iK = eVar.k(1) - 1;
        int i11 = eVar.f117377b - iK;
        this.f117293g = eVar.l();
        d dVar = new d(i11);
        this.f117294h = dVar;
        dVar.h(bArr, iK, i11);
        this.f117292f = new a[this.f117293g * 2];
        char[] cArr = new char[eVar.m()];
        boolean z10 = false;
        int i12 = 1;
        while (i12 < this.f117293g) {
            int iK2 = eVar.k(i12);
            byte b11 = bArr[iK2 - 1];
            switch (b11) {
                case 1:
                    b10 = b11;
                    i10 = i12;
                    E(i10, eVar.R(i10, cArr));
                    i12 = ((b10 != 5 || b10 == 6) ? 2 : 1) + i10;
                    break;
                case 2:
                case 13:
                case 14:
                default:
                    throw new IllegalArgumentException();
                case 3:
                case 4:
                    b10 = b11;
                    i10 = i12;
                    n(i10, b10, eVar.z(iK2));
                    i12 = ((b10 != 5 || b10 == 6) ? 2 : 1) + i10;
                    break;
                case 5:
                case 6:
                    b10 = b11;
                    i10 = i12;
                    r(i10, b10, eVar.B(iK2));
                    i12 = ((b10 != 5 || b10 == 6) ? 2 : 1) + i10;
                    break;
                case 7:
                case 8:
                case 16:
                case 19:
                case 20:
                    b10 = b11;
                    i10 = i12;
                    G(i10, b10, eVar.O(iK2, cArr));
                    i12 = ((b10 != 5 || b10 == 6) ? 2 : 1) + i10;
                    break;
                case 9:
                case 10:
                case 11:
                    b10 = b11;
                    int iK3 = eVar.k(eVar.P(iK2 + 2));
                    a0Var = this;
                    i12 = i12;
                    a0Var.t(i12, b10, eVar.s(iK2, cArr), eVar.O(iK3, cArr), eVar.O(iK3 + 2, cArr));
                    i10 = i12;
                    i12 = ((b10 != 5 || b10 == 6) ? 2 : 1) + i10;
                    break;
                case 12:
                    b10 = b11;
                    i10 = i12;
                    A(i10, eVar.O(iK2, cArr), eVar.O(iK2 + 2, cArr));
                    i12 = ((b10 != 5 || b10 == 6) ? 2 : 1) + i10;
                    break;
                case 15:
                    b10 = b11;
                    int iK4 = eVar.k(eVar.P(iK2 + 1));
                    int iK5 = eVar.k(eVar.P(iK4 + 2));
                    a0Var = this;
                    a0Var.v(i12, eVar.r(iK2), eVar.s(iK4, cArr), eVar.O(iK5, cArr), eVar.O(iK5 + 2, cArr));
                    i10 = i12;
                    i12 = ((b10 != 5 || b10 == 6) ? 2 : 1) + i10;
                    break;
                case 17:
                case 18:
                    int iK6 = eVar.k(eVar.P(iK2 + 2));
                    i10 = i12;
                    i(b11, i10, eVar.O(iK6, cArr), eVar.O(iK6 + 2, cArr), eVar.P(iK2));
                    z10 = true;
                    b10 = b11;
                    i12 = ((b10 != 5 || b10 == 6) ? 2 : 1) + i10;
                    break;
            }
        }
        if (z10) {
            M(eVar, cArr);
        }
    }
}