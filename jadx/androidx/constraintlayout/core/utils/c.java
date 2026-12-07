package androidx.constraintlayout.core.utils;

import androidx.compose.foundation.layout.o9;
import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: compiled from: GridEngine.java */
/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f39815l = 1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f39816m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f39817n = 50;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f39818o = 50;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f39819p = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f39820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f39821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f39822c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f39823d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f39824e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f39825f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f39826g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f39827h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f39828i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean[][] f39829j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int[][] f39830k;

    public c() {
    }

    private void a() {
        for (int i10 = 0; i10 < this.f39822c; i10++) {
            if (m(i10) == -1) {
                int iF = f();
                int iG = g(iF);
                int iE = e(iF);
                if (iF == -1) {
                    return;
                } else {
                    b(i10, iG, iE, 1, 1);
                }
            }
        }
    }

    private void b(int i10, int i11, int i12, int i13, int i14) {
        int[] iArr = this.f39830k[i10];
        iArr[0] = i12;
        iArr[1] = i11;
        iArr[2] = (i12 + i14) - 1;
        iArr[3] = (i11 + i13) - 1;
    }

    private void d(boolean z10) {
        int[][] iArrN;
        int[][] iArrN2;
        if (z10) {
            for (int i10 = 0; i10 < this.f39829j.length; i10++) {
                int i11 = 0;
                while (true) {
                    boolean[][] zArr = this.f39829j;
                    if (i11 < zArr[0].length) {
                        zArr[i10][i11] = true;
                        i11++;
                    }
                }
            }
            for (int i12 = 0; i12 < this.f39830k.length; i12++) {
                int i13 = 0;
                while (true) {
                    int[][] iArr = this.f39830k;
                    if (i13 < iArr[0].length) {
                        iArr[i12][i13] = -1;
                        i13++;
                    }
                }
            }
        }
        this.f39828i = 0;
        String str = this.f39826g;
        if (str != null && !str.trim().isEmpty() && (iArrN2 = n(this.f39826g)) != null) {
            h(iArrN2);
        }
        String str2 = this.f39825f;
        if (str2 != null && !str2.trim().isEmpty() && (iArrN = n(this.f39825f)) != null) {
            i(iArrN);
        }
        a();
    }

    private int e(int i10) {
        return this.f39827h == 1 ? i10 / this.f39820a : i10 % this.f39823d;
    }

    private int f() {
        boolean z10 = false;
        int i10 = 0;
        while (!z10) {
            i10 = this.f39828i;
            if (i10 >= this.f39820a * this.f39823d) {
                return -1;
            }
            int iG = g(i10);
            int iE = e(this.f39828i);
            boolean[] zArr = this.f39829j[iG];
            if (zArr[iE]) {
                zArr[iE] = false;
                z10 = true;
            }
            this.f39828i++;
        }
        return i10;
    }

    private int g(int i10) {
        return this.f39827h == 1 ? i10 % this.f39820a : i10 / this.f39823d;
    }

    private void h(int[][] iArr) {
        for (int i10 = 0; i10 < iArr.length; i10++) {
            int iG = g(iArr[i10][0]);
            int iE = e(iArr[i10][0]);
            int[] iArr2 = iArr[i10];
            if (!k(iG, iE, iArr2[1], iArr2[2])) {
                return;
            }
        }
    }

    private void i(int[][] iArr) {
        for (int i10 = 0; i10 < iArr.length; i10++) {
            int iG = g(iArr[i10][0]);
            int iE = e(iArr[i10][0]);
            int[] iArr2 = iArr[i10];
            if (!k(iG, iE, iArr2[1], iArr2[2])) {
                return;
            }
            int[] iArr3 = iArr[i10];
            b(i10, iG, iE, iArr3[1], iArr3[2]);
        }
    }

    private void j() {
        boolean[][] zArr = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, this.f39820a, this.f39823d);
        this.f39829j = zArr;
        for (boolean[] zArr2 : zArr) {
            Arrays.fill(zArr2, true);
        }
        int i10 = this.f39822c;
        if (i10 > 0) {
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i10, 4);
            this.f39830k = iArr;
            for (int[] iArr2 : iArr) {
                Arrays.fill(iArr2, -1);
            }
        }
    }

    private boolean k(int i10, int i11, int i12, int i13) {
        for (int i14 = i10; i14 < i10 + i12; i14++) {
            for (int i15 = i11; i15 < i11 + i13; i15++) {
                boolean[][] zArr = this.f39829j;
                if (i14 < zArr.length && i15 < zArr[0].length) {
                    boolean[] zArr2 = zArr[i14];
                    if (zArr2[i15]) {
                        zArr2[i15] = false;
                    }
                }
                return false;
            }
        }
        return true;
    }

    private boolean l(CharSequence charSequence) {
        return charSequence != null;
    }

    private int[][] n(String str) {
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split(",");
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, strArrSplit.length, 3);
        for (int i10 = 0; i10 < strArrSplit.length; i10++) {
            String[] strArrSplit2 = strArrSplit[i10].trim().split(":");
            String[] strArrSplit3 = strArrSplit2[1].split("x");
            iArr[i10][0] = Integer.parseInt(strArrSplit2[0]);
            iArr[i10][1] = Integer.parseInt(strArrSplit3[0]);
            iArr[i10][2] = Integer.parseInt(strArrSplit3[1]);
        }
        return iArr;
    }

    private void x() {
        int i10;
        int i11 = this.f39821b;
        if (i11 != 0 && (i10 = this.f39824e) != 0) {
            this.f39820a = i11;
            this.f39823d = i10;
            return;
        }
        int i12 = this.f39824e;
        if (i12 > 0) {
            this.f39823d = i12;
            this.f39820a = o9.a(this.f39822c, i12, 1, i12);
        } else if (i11 > 0) {
            this.f39820a = i11;
            this.f39823d = o9.a(this.f39822c, i11, 1, i11);
        } else {
            int iSqrt = (int) (Math.sqrt(this.f39822c) + 1.5d);
            this.f39820a = iSqrt;
            this.f39823d = o9.a(this.f39822c, iSqrt, 1, iSqrt);
        }
    }

    public int c(int i10) {
        int[][] iArr = this.f39830k;
        if (iArr == null || i10 >= iArr.length) {
            return 0;
        }
        return iArr[i10][3];
    }

    public int m(int i10) {
        int[][] iArr = this.f39830k;
        if (iArr == null || i10 >= iArr.length) {
            return 0;
        }
        return iArr[i10][0];
    }

    public int o(int i10) {
        int[][] iArr = this.f39830k;
        if (iArr == null || i10 >= iArr.length) {
            return 0;
        }
        return iArr[i10][2];
    }

    public void p(int i10) {
        if (i10 <= 50 && this.f39824e != i10) {
            this.f39824e = i10;
            x();
        }
    }

    public void q(int i10) {
        if (i10 > this.f39820a * this.f39823d) {
            return;
        }
        this.f39822c = i10;
    }

    public void r(int i10) {
        if ((i10 == 0 || i10 == 1) && this.f39827h != i10) {
            this.f39827h = i10;
        }
    }

    public void s(int i10) {
        if (i10 <= 50 && this.f39821b != i10) {
            this.f39821b = i10;
            x();
        }
    }

    public void t(String str) {
        String str2 = this.f39826g;
        if (str2 == null || !str2.equals(str)) {
            this.f39826g = str;
        }
    }

    public void u(CharSequence charSequence) {
        String str = this.f39825f;
        if (str == null || !str.equals(charSequence.toString())) {
            this.f39825f = charSequence.toString();
        }
    }

    public void v() {
        boolean[][] zArr;
        int[][] iArr = this.f39830k;
        boolean z10 = false;
        if (iArr != null && iArr.length == this.f39822c && (zArr = this.f39829j) != null && zArr.length == this.f39820a && zArr[0].length == this.f39823d) {
            z10 = true;
        }
        if (!z10) {
            j();
        }
        d(z10);
    }

    public int w(int i10) {
        int[][] iArr = this.f39830k;
        if (iArr == null || i10 >= iArr.length) {
            return 0;
        }
        return iArr[i10][1];
    }

    public c(int i10, int i11) {
        this.f39821b = i10;
        this.f39824e = i11;
        if (i10 > 50) {
            this.f39821b = 3;
        }
        if (i11 > 50) {
            this.f39824e = 3;
        }
        x();
        j();
    }

    public c(int i10, int i11, int i12) {
        this.f39821b = i10;
        this.f39824e = i11;
        this.f39822c = i12;
        if (i10 > 50) {
            this.f39821b = 3;
        }
        if (i11 > 50) {
            this.f39824e = 3;
        }
        x();
        int i13 = this.f39820a;
        int i14 = this.f39823d;
        if (i12 > i13 * i14 || i12 < 1) {
            this.f39822c = i13 * i14;
        }
        j();
        d(false);
    }
}