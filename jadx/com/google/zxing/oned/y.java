package com.google.zxing.oned;

import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: UPCEANReader.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class y extends r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f91002d = 0.48f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f91003e = 0.7f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final int[] f91004f = {1, 1, 1};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final int[] f91005g = {1, 1, 1, 1, 1};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final int[] f91006h = {1, 1, 1, 1, 1, 1};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final int[][] f91007i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final int[][] f91008j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final StringBuilder f91009a = new StringBuilder(20);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x f91010b = new x();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m f91011c = new m();

    static {
        int[][] iArr = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};
        f91007i = iArr;
        int[][] iArr2 = new int[20][];
        f91008j = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, 10);
        for (int i10 = 10; i10 < 20; i10++) {
            int[] iArr3 = f91007i[i10 - 10];
            int[] iArr4 = new int[iArr3.length];
            for (int i11 = 0; i11 < iArr3.length; i11++) {
                iArr4[i11] = iArr3[(iArr3.length - i11) - 1];
            }
            f91008j[i10] = iArr4;
        }
    }

    protected y() {
    }

    static boolean i(CharSequence charSequence) throws FormatException {
        int length = charSequence.length();
        if (length == 0) {
            return false;
        }
        int i10 = length - 1;
        return r(charSequence.subSequence(0, i10)) == Character.digit(charSequence.charAt(i10), 10);
    }

    static int j(com.google.zxing.common.a aVar, int[] iArr, int i10, int[][] iArr2) throws NotFoundException {
        r.f(aVar, i10, iArr);
        int length = iArr2.length;
        float f10 = f91002d;
        int i11 = -1;
        for (int i12 = 0; i12 < length; i12++) {
            float fE = r.e(iArr, iArr2[i12], 0.7f);
            if (fE < f10) {
                i11 = i12;
                f10 = fE;
            }
        }
        if (i11 >= 0) {
            return i11;
        }
        throw NotFoundException.a();
    }

    static int[] n(com.google.zxing.common.a aVar, int i10, boolean z10, int[] iArr) throws NotFoundException {
        return o(aVar, i10, z10, iArr, new int[iArr.length]);
    }

    private static int[] o(com.google.zxing.common.a aVar, int i10, boolean z10, int[] iArr, int[] iArr2) throws NotFoundException {
        int iL = aVar.l();
        int iK = z10 ? aVar.k(i10) : aVar.j(i10);
        int length = iArr.length;
        boolean z11 = z10;
        int i11 = 0;
        int i12 = iK;
        while (iK < iL) {
            if (aVar.h(iK) != z11) {
                iArr2[i11] = iArr2[i11] + 1;
            } else {
                if (i11 != length - 1) {
                    i11++;
                } else {
                    if (r.e(iArr2, iArr, 0.7f) < f91002d) {
                        return new int[]{i12, iK};
                    }
                    i12 += iArr2[0] + iArr2[1];
                    int i13 = i11 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i13);
                    iArr2[i13] = 0;
                    iArr2[i11] = 0;
                    i11--;
                }
                iArr2[i11] = 1;
                z11 = !z11;
            }
            iK++;
        }
        throw NotFoundException.a();
    }

    static int[] p(com.google.zxing.common.a aVar) throws NotFoundException {
        int[] iArr = new int[f91004f.length];
        int[] iArrO = null;
        boolean zN = false;
        int i10 = 0;
        while (!zN) {
            int[] iArr2 = f91004f;
            Arrays.fill(iArr, 0, iArr2.length, 0);
            iArrO = o(aVar, i10, false, iArr2, iArr);
            int i11 = iArrO[0];
            int i12 = iArrO[1];
            int i13 = i11 - (i12 - i11);
            if (i13 >= 0) {
                zN = aVar.n(i13, i11, false);
            }
            i10 = i12;
        }
        return iArrO;
    }

    static int r(CharSequence charSequence) throws FormatException {
        int length = charSequence.length();
        int i10 = 0;
        for (int i11 = length - 1; i11 >= 0; i11 -= 2) {
            int iCharAt = charSequence.charAt(i11) - '0';
            if (iCharAt < 0 || iCharAt > 9) {
                throw FormatException.a();
            }
            i10 += iCharAt;
        }
        int i12 = i10 * 3;
        for (int i13 = length - 2; i13 >= 0; i13 -= 2) {
            int iCharAt2 = charSequence.charAt(i13) - '0';
            if (iCharAt2 < 0 || iCharAt2 > 9) {
                throw FormatException.a();
            }
            i12 += iCharAt2;
        }
        return (1000 - i12) % 10;
    }

    @Override // com.google.zxing.oned.r
    public com.google.zxing.n b(int i10, com.google.zxing.common.a aVar, Map<com.google.zxing.d, ?> map) throws NotFoundException, ChecksumException, FormatException {
        return m(i10, aVar, p(aVar), map);
    }

    boolean h(String str) throws FormatException {
        return i(str);
    }

    int[] k(com.google.zxing.common.a aVar, int i10) throws NotFoundException {
        return n(aVar, i10, false, f91004f);
    }

    protected abstract int l(com.google.zxing.common.a aVar, int[] iArr, StringBuilder sb2) throws NotFoundException;

    public com.google.zxing.n m(int i10, com.google.zxing.common.a aVar, int[] iArr, Map<com.google.zxing.d, ?> map) throws NotFoundException, ChecksumException, FormatException {
        int length;
        String strC;
        com.google.zxing.q qVar = map == null ? null : (com.google.zxing.q) map.get(com.google.zxing.d.NEED_RESULT_POINT_CALLBACK);
        if (qVar != null) {
            qVar.a(new com.google.zxing.p((iArr[0] + iArr[1]) / 2.0f, i10));
        }
        StringBuilder sb2 = this.f91009a;
        sb2.setLength(0);
        int iL = l(aVar, iArr, sb2);
        if (qVar != null) {
            qVar.a(new com.google.zxing.p(iL, i10));
        }
        int[] iArrK = k(aVar, iL);
        if (qVar != null) {
            qVar.a(new com.google.zxing.p((iArrK[0] + iArrK[1]) / 2.0f, i10));
        }
        int i11 = iArrK[1];
        int i12 = (i11 - iArrK[0]) + i11;
        if (i12 >= aVar.l() || !aVar.n(i11, i12, false)) {
            throw NotFoundException.a();
        }
        String string = sb2.toString();
        if (string.length() < 8) {
            throw FormatException.a();
        }
        if (!h(string)) {
            throw ChecksumException.a();
        }
        com.google.zxing.a aVarQ = q();
        float f10 = i10;
        com.google.zxing.n nVar = new com.google.zxing.n(string, null, new com.google.zxing.p[]{new com.google.zxing.p((iArr[1] + iArr[0]) / 2.0f, f10), new com.google.zxing.p((iArrK[1] + iArrK[0]) / 2.0f, f10)}, aVarQ);
        try {
            com.google.zxing.n nVarA = this.f91010b.a(i10, aVar, iArrK[1]);
            nVar.j(com.google.zxing.o.UPC_EAN_EXTENSION, nVarA.g());
            nVar.i(nVarA.e());
            nVar.a(nVarA.f());
            length = nVarA.g().length();
        } catch (ReaderException unused) {
            length = 0;
        }
        int[] iArr2 = map != null ? (int[]) map.get(com.google.zxing.d.ALLOWED_EAN_EXTENSIONS) : null;
        if (iArr2 != null) {
            for (int i13 : iArr2) {
                if (length != i13) {
                }
            }
            throw NotFoundException.a();
        }
        if ((aVarQ == com.google.zxing.a.EAN_13 || aVarQ == com.google.zxing.a.UPC_A) && (strC = this.f91011c.c(string)) != null) {
            nVar.j(com.google.zxing.o.POSSIBLE_COUNTRY, strC);
        }
        return nVar;
    }

    abstract com.google.zxing.a q();
}