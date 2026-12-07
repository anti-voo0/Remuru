package com.google.zxing.aztec.encoder;

import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: compiled from: State.java */
/* JADX INFO: loaded from: classes5.dex */
final class f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final f f90486e = new f(g.f90491b, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f90487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f90488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f90489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f90490d;

    private f(g gVar, int i10, int i11, int i12) {
        this.f90488b = gVar;
        this.f90487a = i10;
        this.f90489c = i11;
        this.f90490d = i12;
    }

    private static int b(f fVar) {
        int i10 = fVar.f90489c;
        if (i10 > 62) {
            return 21;
        }
        if (i10 > 31) {
            return 20;
        }
        return i10 > 0 ? 10 : 0;
    }

    f a(int i10) {
        g gVar = this.f90488b;
        int i11 = this.f90487a;
        int i12 = this.f90490d;
        if (i11 == 4 || i11 == 2) {
            int i13 = d.f90479h[i11][0];
            int i14 = 65535 & i13;
            int i15 = i13 >> 16;
            gVar.getClass();
            e eVar = new e(gVar, i14, i15);
            i12 += i15;
            i11 = 0;
            gVar = eVar;
        }
        int i16 = this.f90489c;
        int i17 = (i16 == 0 || i16 == 31) ? 18 : i16 == 62 ? 9 : 8;
        int i18 = i16 + 1;
        f fVar = new f(gVar, i11, i18, i12 + i17);
        return i18 == 2078 ? fVar.c(i10 + 1) : fVar;
    }

    f c(int i10) {
        int i11 = this.f90489c;
        if (i11 == 0) {
            return this;
        }
        g gVar = this.f90488b;
        gVar.getClass();
        return new f(new b(gVar, i10 - i11, i11), this.f90487a, 0, this.f90490d);
    }

    int d() {
        return this.f90489c;
    }

    int e() {
        return this.f90490d;
    }

    int f() {
        return this.f90487a;
    }

    g g() {
        return this.f90488b;
    }

    boolean h(f fVar) {
        int iB = this.f90490d + (d.f90479h[this.f90487a][fVar.f90487a] >> 16);
        int i10 = this.f90489c;
        int i11 = fVar.f90489c;
        if (i10 < i11) {
            iB += b(fVar) - b(this);
        } else if (i10 > i11 && i11 > 0) {
            iB += 10;
        }
        return iB <= fVar.f90490d;
    }

    f i(int i10, int i11) {
        int i12 = this.f90490d;
        g eVar = this.f90488b;
        int i13 = this.f90487a;
        if (i10 != i13) {
            int i14 = d.f90479h[i13][i10];
            int i15 = 65535 & i14;
            int i16 = i14 >> 16;
            eVar.getClass();
            i12 += i16;
            eVar = new e(eVar, i15, i16);
        }
        int i17 = i10 == 2 ? 4 : 5;
        eVar.getClass();
        return new f(new e(eVar, i11, i17), i10, 0, i12 + i17);
    }

    f j(int i10, int i11) {
        g gVar = this.f90488b;
        int i12 = this.f90487a;
        int i13 = i12 == 2 ? 4 : 5;
        int i14 = d.f90481j[i12][i10];
        gVar.getClass();
        return new f(new e(new e(gVar, i14, i13), i11, 5), this.f90487a, 0, this.f90490d + i13 + 5);
    }

    com.google.zxing.common.a k(byte[] bArr) {
        LinkedList linkedList = new LinkedList();
        for (g gVarD = c(bArr.length).f90488b; gVarD != null; gVarD = gVarD.d()) {
            linkedList.addFirst(gVarD);
        }
        com.google.zxing.common.a aVar = new com.google.zxing.common.a();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            ((g) it.next()).c(aVar, bArr);
        }
        return aVar;
    }

    public String toString() {
        return String.format("%s bits=%d bytes=%d", d.f90473b[this.f90487a], Integer.valueOf(this.f90490d), Integer.valueOf(this.f90489c));
    }
}