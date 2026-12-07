package org.objectweb.asm;

/* JADX INFO: compiled from: Attribute.java */
/* JADX INFO: loaded from: classes7.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f117332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f117333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    c f117334c;

    /* JADX INFO: compiled from: Attribute.java */
    static final class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int f117335c = 6;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f117336a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private c[] f117337b = new c[6];

        a() {
        }

        private void a(c cVar) {
            int i10 = this.f117336a;
            c[] cVarArr = this.f117337b;
            if (i10 >= cVarArr.length) {
                c[] cVarArr2 = new c[cVarArr.length + 6];
                System.arraycopy(cVarArr, 0, cVarArr2, 0, i10);
                this.f117337b = cVarArr2;
            }
            c[] cVarArr3 = this.f117337b;
            int i11 = this.f117336a;
            this.f117336a = i11 + 1;
            cVarArr3[i11] = cVar;
        }

        private boolean c(c cVar) {
            for (int i10 = 0; i10 < this.f117336a; i10++) {
                if (this.f117337b[i10].f117332a.equals(cVar.f117332a)) {
                    return true;
                }
            }
            return false;
        }

        void b(c cVar) {
            while (cVar != null) {
                if (!c(cVar)) {
                    a(cVar);
                }
                cVar = cVar.f117334c;
            }
        }

        c[] d() {
            int i10 = this.f117336a;
            c[] cVarArr = new c[i10];
            System.arraycopy(this.f117337b, 0, cVarArr, 0, i10);
            return cVarArr;
        }
    }

    protected c(String str) {
        this.f117332a = str;
    }

    static int b(a0 a0Var, int i10, int i11) {
        int i12;
        if ((i10 & 4096) == 0 || a0Var.R() >= 49) {
            i12 = 0;
        } else {
            a0Var.D("Synthetic");
            i12 = 6;
        }
        if (i11 != 0) {
            a0Var.D("Signature");
            i12 += 8;
        }
        if ((i10 & 131072) == 0) {
            return i12;
        }
        a0Var.D("Deprecated");
        return i12 + 6;
    }

    static void h(a0 a0Var, int i10, int i11, d dVar) {
        if ((i10 & 4096) != 0 && a0Var.R() < 49) {
            dVar.k(a0Var.D("Synthetic")).i(0);
        }
        if (i11 != 0) {
            dVar.k(a0Var.D("Signature")).i(2).k(i11);
        }
        if ((i10 & 131072) != 0) {
            dVar.k(a0Var.D("Deprecated")).i(0);
        }
    }

    final int a(a0 a0Var) {
        return c(a0Var, null, 0, -1, -1);
    }

    final int c(a0 a0Var, byte[] bArr, int i10, int i11, int i12) {
        g gVar = a0Var.f117287a;
        int i13 = 0;
        c cVar = this;
        while (cVar != null) {
            a0Var.D(cVar.f117332a);
            byte[] bArr2 = bArr;
            i13 += cVar.l(gVar, bArr2, i10, i11, i12).f117345b + 6;
            cVar = cVar.f117334c;
            bArr = bArr2;
        }
        return i13;
    }

    final int d() {
        int i10 = 0;
        for (c cVar = this; cVar != null; cVar = cVar.f117334c) {
            i10++;
        }
        return i10;
    }

    protected r[] e() {
        return new r[0];
    }

    public boolean f() {
        return false;
    }

    public boolean g() {
        return true;
    }

    final void i(a0 a0Var, d dVar) {
        j(a0Var, null, 0, -1, -1, dVar);
    }

    final void j(a0 a0Var, byte[] bArr, int i10, int i11, int i12, d dVar) {
        g gVar = a0Var.f117287a;
        c cVar = this;
        while (cVar != null) {
            byte[] bArr2 = bArr;
            int i13 = i10;
            int i14 = i11;
            d dVarL = cVar.l(gVar, bArr2, i13, i14, i12);
            dVar.k(a0Var.D(cVar.f117332a)).i(dVarL.f117345b);
            dVar.h(dVarL.f117344a, 0, dVarL.f117345b);
            cVar = cVar.f117334c;
            bArr = bArr2;
            i10 = i13;
            i11 = i14;
        }
    }

    protected c k(e eVar, int i10, int i11, char[] cArr, int i12, r[] rVarArr) {
        c cVar = new c(this.f117332a);
        byte[] bArr = new byte[i11];
        cVar.f117333b = bArr;
        System.arraycopy(eVar.f117378c, i10, bArr, 0, i11);
        return cVar;
    }

    protected d l(g gVar, byte[] bArr, int i10, int i11, int i12) {
        return new d(this.f117333b);
    }
}