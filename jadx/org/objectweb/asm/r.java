package org.objectweb.asm;

/* JADX INFO: compiled from: Label.java */
/* JADX INFO: loaded from: classes7.dex */
public class r {
    static final int A = 268435455;
    static final r B = new r();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final int f117547o = 1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final int f117548p = 2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final int f117549q = 4;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static final int f117550r = 8;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static final int f117551s = 16;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final int f117552t = 32;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static final int f117553u = 64;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final int f117554v = 4;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final int f117555w = 6;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static final int f117556x = -268435456;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final int f117557y = 268435456;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    static final int f117558z = 536870912;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f117559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    short f117560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private short f117561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int[] f117562d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f117563e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int[] f117564f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    short f117565g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    short f117566h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    short f117567i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    short f117568j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    o f117569k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    r f117570l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    l f117571m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    r f117572n;

    private void b(int i10, int i11, int i12) {
        if (this.f117564f == null) {
            this.f117564f = new int[6];
        }
        int[] iArr = this.f117564f;
        int i13 = iArr[0];
        if (i13 + 2 >= iArr.length) {
            int[] iArr2 = new int[iArr.length + 6];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            this.f117564f = iArr2;
        }
        int[] iArr3 = this.f117564f;
        iArr3[i13 + 1] = i10;
        int i14 = i13 + 2;
        iArr3[i14] = i11 | i12;
        iArr3[0] = i14;
    }

    private r h(r rVar) {
        for (l lVar = this.f117571m; lVar != null; lVar = lVar.f117489c) {
            if ((this.f117560b & 16) == 0 || lVar != this.f117571m.f117489c) {
                r rVar2 = lVar.f117488b;
                if (rVar2.f117572n == null) {
                    rVar2.f117572n = rVar;
                    rVar = rVar2;
                }
            }
        }
        return rVar;
    }

    final void a(s sVar, boolean z10) {
        short s10;
        sVar.o(this);
        if (!z10 || (s10 = this.f117561c) == 0) {
            return;
        }
        sVar.q(s10 & 65535, this);
        if (this.f117562d == null) {
            return;
        }
        int i10 = 1;
        while (true) {
            int[] iArr = this.f117562d;
            if (i10 > iArr[0]) {
                return;
            }
            sVar.q(iArr[i10], this);
            i10++;
        }
    }

    final void c(int i10) {
        if (this.f117561c == 0) {
            this.f117561c = (short) i10;
            return;
        }
        if (this.f117562d == null) {
            this.f117562d = new int[4];
        }
        int[] iArr = this.f117562d;
        int i11 = iArr[0] + 1;
        iArr[0] = i11;
        if (i11 >= iArr.length) {
            int[] iArr2 = new int[iArr.length + 4];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            this.f117562d = iArr2;
        }
        this.f117562d[i11] = i10;
    }

    final void d(r rVar) {
        r rVar2 = B;
        this.f117572n = rVar2;
        r rVar3 = rVar2;
        r rVarH = this;
        while (rVarH != B) {
            r rVar4 = rVarH.f117572n;
            rVarH.f117572n = rVar3;
            if ((rVarH.f117560b & 64) != 0 && rVarH.f117568j != rVar.f117568j) {
                rVarH.f117571m = new l(rVarH.f117566h, rVar.f117571m.f117488b, rVarH.f117571m);
            }
            rVar3 = rVarH;
            rVarH = rVarH.h(rVar4);
        }
        while (rVar3 != B) {
            r rVar5 = rVar3.f117572n;
            rVar3.f117572n = null;
            rVar3 = rVar5;
        }
    }

    final r e() {
        o oVar = this.f117569k;
        return oVar == null ? this : oVar.f117527a;
    }

    public int f() {
        if ((this.f117560b & 4) != 0) {
            return this.f117563e;
        }
        throw new IllegalStateException("Label offset position has not been resolved yet");
    }

    final void g(short s10) {
        this.f117572n = B;
        r rVarH = this;
        while (rVarH != B) {
            r rVar = rVarH.f117572n;
            rVarH.f117572n = null;
            if (rVarH.f117568j == 0) {
                rVarH.f117568j = s10;
                rVarH = rVarH.h(rVar);
            } else {
                rVarH = rVar;
            }
        }
    }

    final void i(d dVar, int i10, boolean z10) {
        if ((this.f117560b & 4) != 0) {
            if (z10) {
                dVar.i(this.f117563e - i10);
                return;
            } else {
                dVar.k(this.f117563e - i10);
                return;
            }
        }
        if (z10) {
            b(i10, 536870912, dVar.f117345b);
            dVar.i(-1);
        } else {
            b(i10, 268435456, dVar.f117345b);
            dVar.k(-1);
        }
    }

    final boolean j(byte[] bArr, int i10) {
        this.f117560b = (short) (this.f117560b | 4);
        this.f117563e = i10;
        int[] iArr = this.f117564f;
        boolean z10 = false;
        if (iArr == null) {
            return false;
        }
        for (int i11 = iArr[0]; i11 > 0; i11 -= 2) {
            int[] iArr2 = this.f117564f;
            int i12 = iArr2[i11 - 1];
            int i13 = iArr2[i11];
            int i14 = i10 - i12;
            int i15 = A & i13;
            if ((i13 & f117556x) == 268435456) {
                if (i14 < -32768 || i14 > 32767) {
                    int i16 = bArr[i12] & 255;
                    if (i16 < 198) {
                        bArr[i12] = (byte) (i16 + 49);
                    } else {
                        bArr[i12] = (byte) (i16 + 20);
                    }
                    z10 = true;
                }
                bArr[i15] = (byte) (i14 >>> 8);
                bArr[i15 + 1] = (byte) i14;
            } else {
                bArr[i15] = (byte) (i14 >>> 24);
                bArr[i15 + 1] = (byte) (i14 >>> 16);
                bArr[i15 + 2] = (byte) (i14 >>> 8);
                bArr[i15 + 3] = (byte) i14;
            }
        }
        return z10;
    }

    public String toString() {
        return "L" + System.identityHashCode(this);
    }
}