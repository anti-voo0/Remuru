package com.google.zxing.oned;

import java.util.Collection;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: OneDimensionalCodeWriter.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class s implements com.google.zxing.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f90991a = Pattern.compile("[0-9]+");

    protected static int c(boolean[] zArr, int i10, int[] iArr, boolean z10) {
        int i11 = 0;
        for (int i12 : iArr) {
            int i13 = 0;
            while (i13 < i12) {
                zArr[i10] = z10;
                i13++;
                i10++;
            }
            i11 += i12;
            z10 = !z10;
        }
        return i11;
    }

    protected static void d(String str) {
        if (!f90991a.matcher(str).matches()) {
            throw new IllegalArgumentException("Input should only contain digits 0-9");
        }
    }

    private static com.google.zxing.common.b h(boolean[] zArr, int i10, int i11, int i12) {
        int length = zArr.length;
        int i13 = i12 + length;
        int iMax = Math.max(i10, i13);
        int iMax2 = Math.max(1, i11);
        int i14 = iMax / i13;
        int i15 = (iMax - (length * i14)) / 2;
        com.google.zxing.common.b bVar = new com.google.zxing.common.b(iMax, iMax2);
        int i16 = 0;
        while (i16 < length) {
            if (zArr[i16]) {
                bVar.q(i15, 0, i14, iMax2);
            }
            i16++;
            i15 += i14;
        }
        return bVar;
    }

    @Override // com.google.zxing.r
    public com.google.zxing.common.b a(String str, com.google.zxing.a aVar, int i10, int i11, Map<com.google.zxing.f, ?> map) {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (i10 < 0 || i11 < 0) {
            throw new IllegalArgumentException("Negative size is not allowed. Input: " + i10 + 'x' + i11);
        }
        Collection<com.google.zxing.a> collectionG = g();
        if (collectionG != null && !collectionG.contains(aVar)) {
            throw new IllegalArgumentException("Can only encode " + collectionG + ", but got " + aVar);
        }
        int iF = f();
        if (map != null) {
            com.google.zxing.f fVar = com.google.zxing.f.MARGIN;
            if (map.containsKey(fVar)) {
                iF = Integer.parseInt(map.get(fVar).toString());
            }
        }
        return h(e(str), i10, i11, iF);
    }

    @Override // com.google.zxing.r
    public final com.google.zxing.common.b b(String str, com.google.zxing.a aVar, int i10, int i11) {
        return a(str, aVar, i10, i11, null);
    }

    public abstract boolean[] e(String str);

    public int f() {
        return 10;
    }

    protected Collection<com.google.zxing.a> g() {
        return null;
    }
}