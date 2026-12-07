package com.google.zxing.oned;

import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: Code128Reader.java */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int[][] f90834a = {new int[]{2, 1, 2, 2, 2, 2}, new int[]{2, 2, 2, 1, 2, 2}, new int[]{2, 2, 2, 2, 2, 1}, new int[]{1, 2, 1, 2, 2, 3}, new int[]{1, 2, 1, 3, 2, 2}, new int[]{1, 3, 1, 2, 2, 2}, new int[]{1, 2, 2, 2, 1, 3}, new int[]{1, 2, 2, 3, 1, 2}, new int[]{1, 3, 2, 2, 1, 2}, new int[]{2, 2, 1, 2, 1, 3}, new int[]{2, 2, 1, 3, 1, 2}, new int[]{2, 3, 1, 2, 1, 2}, new int[]{1, 1, 2, 2, 3, 2}, new int[]{1, 2, 2, 1, 3, 2}, new int[]{1, 2, 2, 2, 3, 1}, new int[]{1, 1, 3, 2, 2, 2}, new int[]{1, 2, 3, 1, 2, 2}, new int[]{1, 2, 3, 2, 2, 1}, new int[]{2, 2, 3, 2, 1, 1}, new int[]{2, 2, 1, 1, 3, 2}, new int[]{2, 2, 1, 2, 3, 1}, new int[]{2, 1, 3, 2, 1, 2}, new int[]{2, 2, 3, 1, 1, 2}, new int[]{3, 1, 2, 1, 3, 1}, new int[]{3, 1, 1, 2, 2, 2}, new int[]{3, 2, 1, 1, 2, 2}, new int[]{3, 2, 1, 2, 2, 1}, new int[]{3, 1, 2, 2, 1, 2}, new int[]{3, 2, 2, 1, 1, 2}, new int[]{3, 2, 2, 2, 1, 1}, new int[]{2, 1, 2, 1, 2, 3}, new int[]{2, 1, 2, 3, 2, 1}, new int[]{2, 3, 2, 1, 2, 1}, new int[]{1, 1, 1, 3, 2, 3}, new int[]{1, 3, 1, 1, 2, 3}, new int[]{1, 3, 1, 3, 2, 1}, new int[]{1, 1, 2, 3, 1, 3}, new int[]{1, 3, 2, 1, 1, 3}, new int[]{1, 3, 2, 3, 1, 1}, new int[]{2, 1, 1, 3, 1, 3}, new int[]{2, 3, 1, 1, 1, 3}, new int[]{2, 3, 1, 3, 1, 1}, new int[]{1, 1, 2, 1, 3, 3}, new int[]{1, 1, 2, 3, 3, 1}, new int[]{1, 3, 2, 1, 3, 1}, new int[]{1, 1, 3, 1, 2, 3}, new int[]{1, 1, 3, 3, 2, 1}, new int[]{1, 3, 3, 1, 2, 1}, new int[]{3, 1, 3, 1, 2, 1}, new int[]{2, 1, 1, 3, 3, 1}, new int[]{2, 3, 1, 1, 3, 1}, new int[]{2, 1, 3, 1, 1, 3}, new int[]{2, 1, 3, 3, 1, 1}, new int[]{2, 1, 3, 1, 3, 1}, new int[]{3, 1, 1, 1, 2, 3}, new int[]{3, 1, 1, 3, 2, 1}, new int[]{3, 3, 1, 1, 2, 1}, new int[]{3, 1, 2, 1, 1, 3}, new int[]{3, 1, 2, 3, 1, 1}, new int[]{3, 3, 2, 1, 1, 1}, new int[]{3, 1, 4, 1, 1, 1}, new int[]{2, 2, 1, 4, 1, 1}, new int[]{4, 3, 1, 1, 1, 1}, new int[]{1, 1, 1, 2, 2, 4}, new int[]{1, 1, 1, 4, 2, 2}, new int[]{1, 2, 1, 1, 2, 4}, new int[]{1, 2, 1, 4, 2, 1}, new int[]{1, 4, 1, 1, 2, 2}, new int[]{1, 4, 1, 2, 2, 1}, new int[]{1, 1, 2, 2, 1, 4}, new int[]{1, 1, 2, 4, 1, 2}, new int[]{1, 2, 2, 1, 1, 4}, new int[]{1, 2, 2, 4, 1, 1}, new int[]{1, 4, 2, 1, 1, 2}, new int[]{1, 4, 2, 2, 1, 1}, new int[]{2, 4, 1, 2, 1, 1}, new int[]{2, 2, 1, 1, 1, 4}, new int[]{4, 1, 3, 1, 1, 1}, new int[]{2, 4, 1, 1, 1, 2}, new int[]{1, 3, 4, 1, 1, 1}, new int[]{1, 1, 1, 2, 4, 2}, new int[]{1, 2, 1, 1, 4, 2}, new int[]{1, 2, 1, 2, 4, 1}, new int[]{1, 1, 4, 2, 1, 2}, new int[]{1, 2, 4, 1, 1, 2}, new int[]{1, 2, 4, 2, 1, 1}, new int[]{4, 1, 1, 2, 1, 2}, new int[]{4, 2, 1, 1, 1, 2}, new int[]{4, 2, 1, 2, 1, 1}, new int[]{2, 1, 2, 1, 4, 1}, new int[]{2, 1, 4, 1, 2, 1}, new int[]{4, 1, 2, 1, 2, 1}, new int[]{1, 1, 1, 1, 4, 3}, new int[]{1, 1, 1, 3, 4, 1}, new int[]{1, 3, 1, 1, 4, 1}, new int[]{1, 1, 4, 1, 1, 3}, new int[]{1, 1, 4, 3, 1, 1}, new int[]{4, 1, 1, 1, 1, 3}, new int[]{4, 1, 1, 3, 1, 1}, new int[]{1, 1, 3, 1, 4, 1}, new int[]{1, 1, 4, 1, 3, 1}, new int[]{3, 1, 1, 1, 4, 1}, new int[]{4, 1, 1, 1, 3, 1}, new int[]{2, 1, 1, 4, 1, 2}, new int[]{2, 1, 1, 2, 1, 4}, new int[]{2, 1, 1, 2, 3, 2}, new int[]{2, 3, 3, 1, 1, 1, 2}};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f90835b = 0.25f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f90836c = 0.7f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f90837d = 98;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f90838e = 99;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f90839f = 100;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f90840g = 101;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f90841h = 102;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f90842i = 97;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f90843j = 96;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f90844k = 101;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f90845l = 100;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f90846m = 103;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f90847n = 104;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f90848o = 105;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f90849p = 106;

    private static int h(com.google.zxing.common.a aVar, int[] iArr, int i10) throws NotFoundException {
        r.f(aVar, i10, iArr);
        float f10 = f90835b;
        int i11 = -1;
        int i12 = 0;
        while (true) {
            int[][] iArr2 = f90834a;
            if (i12 >= iArr2.length) {
                break;
            }
            float fE = r.e(iArr, iArr2[i12], 0.7f);
            if (fE < f10) {
                i11 = i12;
                f10 = fE;
            }
            i12++;
        }
        if (i11 >= 0) {
            return i11;
        }
        throw NotFoundException.a();
    }

    private static int[] i(com.google.zxing.common.a aVar) throws NotFoundException {
        int iL = aVar.l();
        int iJ = aVar.j(0);
        int[] iArr = new int[6];
        boolean z10 = false;
        int i10 = 0;
        int i11 = iJ;
        while (iJ < iL) {
            if (aVar.h(iJ) != z10) {
                iArr[i10] = iArr[i10] + 1;
            } else {
                if (i10 == 5) {
                    int i12 = -1;
                    float f10 = f90835b;
                    for (int i13 = 103; i13 <= 105; i13++) {
                        float fE = r.e(iArr, f90834a[i13], 0.7f);
                        if (fE < f10) {
                            i12 = i13;
                            f10 = fE;
                        }
                    }
                    if (i12 >= 0 && aVar.n(Math.max(0, i11 - ((iJ - i11) / 2)), i11, false)) {
                        return new int[]{i11, iJ, i12};
                    }
                    i11 += iArr[0] + iArr[1];
                    int i14 = i10 - 1;
                    System.arraycopy(iArr, 2, iArr, 0, i14);
                    iArr[i14] = 0;
                    iArr[i10] = 0;
                    i10--;
                } else {
                    i10++;
                }
                iArr[i10] = 1;
                z10 = !z10;
            }
            iJ++;
        }
        throw NotFoundException.a();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00e1, code lost:
    
        if (r9 != false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00e3, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x013b, code lost:
    
        if (r9 != false) goto L56;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ef A[PHI: r21
      0x00ef: PHI (r21v12 boolean) = (r21v9 boolean), (r21v18 boolean) binds: [B:70:0x0116, B:44:0x00c2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00fb A[PHI: r21
      0x00fb: PHI (r21v11 boolean) = (r21v9 boolean), (r21v18 boolean) binds: [B:69:0x0114, B:43:0x00c0] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.zxing.oned.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public com.google.zxing.n b(int i10, com.google.zxing.common.a aVar, Map<com.google.zxing.d, ?> map) throws NotFoundException, ChecksumException, FormatException {
        char c10;
        char c11;
        boolean z10;
        boolean z11 = false;
        boolean z12 = map != null && map.containsKey(com.google.zxing.d.ASSUME_GS1);
        int[] iArrI = i(aVar);
        int i11 = iArrI[2];
        ArrayList arrayList = new ArrayList(20);
        arrayList.add(Byte.valueOf((byte) i11));
        switch (i11) {
            case 103:
                c10 = 'e';
                break;
            case 104:
                c10 = 'd';
                break;
            case 105:
                c10 = 'c';
                break;
            default:
                throw FormatException.a();
        }
        StringBuilder sb2 = new StringBuilder(20);
        int i12 = 6;
        int[] iArr = new int[6];
        char c12 = c10;
        int i13 = iArrI[0];
        int i14 = iArrI[1];
        char c13 = c12;
        boolean z13 = false;
        boolean z14 = false;
        boolean z15 = false;
        int i15 = 0;
        int i16 = 0;
        boolean z16 = true;
        int i17 = 0;
        while (!z14) {
            int iH = h(aVar, iArr, i14);
            arrayList.add(Byte.valueOf((byte) iH));
            if (iH != 106) {
                z16 = true;
            }
            if (iH != 106) {
                i16++;
                i11 = (i16 * iH) + i11;
            }
            int i18 = i14;
            for (int i19 = 0; i19 < i12; i19++) {
                i18 += iArr[i19];
            }
            switch (iH) {
                case 103:
                case 104:
                case 105:
                    throw FormatException.a();
                default:
                    switch (c13) {
                        case 'c':
                            c11 = 'd';
                            if (iH < 100) {
                                if (iH < 10) {
                                    sb2.append('0');
                                }
                                sb2.append(iH);
                            } else {
                                if (iH != 106) {
                                    z16 = false;
                                }
                                if (iH != 106) {
                                    switch (iH) {
                                        case 100:
                                            c13 = 'd';
                                            break;
                                        case 101:
                                            z10 = false;
                                            c13 = 'e';
                                            break;
                                        case 102:
                                            if (z12) {
                                                if (sb2.length() == 0) {
                                                    sb2.append("]C1");
                                                } else {
                                                    sb2.append((char) 29);
                                                }
                                            }
                                            break;
                                    }
                                } else {
                                    z14 = true;
                                }
                            }
                            z10 = false;
                            break;
                        case 'd':
                            if (iH < 96) {
                                if (z13 == z11) {
                                    sb2.append((char) (iH + 32));
                                } else {
                                    sb2.append((char) (iH + 160));
                                }
                                z13 = false;
                                c11 = 'd';
                                z10 = false;
                            } else {
                                if (iH != 106) {
                                    z16 = false;
                                }
                                if (iH != 106) {
                                    switch (iH) {
                                        case 98:
                                            z10 = true;
                                            c11 = 'd';
                                            c13 = 'e';
                                            break;
                                        case 99:
                                            c11 = 'd';
                                            z10 = false;
                                            c13 = 'c';
                                            break;
                                        case 100:
                                            if (z11 || !z13) {
                                                if (z11) {
                                                }
                                                z13 = true;
                                            }
                                            z11 = true;
                                            z13 = false;
                                            break;
                                        case 101:
                                            c11 = 'd';
                                            z10 = false;
                                            c13 = 'e';
                                            break;
                                        case 102:
                                            if (z12) {
                                                if (sb2.length() == 0) {
                                                    sb2.append("]C1");
                                                } else {
                                                    sb2.append((char) 29);
                                                }
                                            }
                                            break;
                                    }
                                } else {
                                    z14 = true;
                                }
                                c11 = 'd';
                                z10 = false;
                            }
                            break;
                        case 'e':
                            if (iH >= 64) {
                                if (iH >= 96) {
                                    if (iH != 106) {
                                        z16 = false;
                                    }
                                    if (iH != 106) {
                                        switch (iH) {
                                            case 98:
                                                z10 = true;
                                                c11 = 'd';
                                                c13 = 'd';
                                                break;
                                            case 100:
                                                c11 = 'd';
                                                z10 = false;
                                                c13 = 'd';
                                                break;
                                            case 101:
                                                if (z11 || !z13) {
                                                    if (z11) {
                                                    }
                                                    z13 = true;
                                                }
                                                z11 = true;
                                                break;
                                            case 102:
                                                if (z12) {
                                                    if (sb2.length() == 0) {
                                                        sb2.append("]C1");
                                                    } else {
                                                        sb2.append((char) 29);
                                                    }
                                                }
                                                break;
                                        }
                                    }
                                    c11 = 'd';
                                    z10 = false;
                                    break;
                                } else if (z13 == z11) {
                                    sb2.append((char) (iH - 64));
                                } else {
                                    sb2.append((char) (iH + 64));
                                }
                            } else if (z13 == z11) {
                                sb2.append((char) (iH + 32));
                            } else {
                                sb2.append((char) (iH + 160));
                            }
                            z13 = false;
                            c11 = 'd';
                            z10 = false;
                            break;
                        default:
                            c11 = 'd';
                            z10 = false;
                            break;
                    }
                    if (z15) {
                        c13 = c13 == 'e' ? c11 : 'e';
                    }
                    int i20 = i15;
                    i15 = iH;
                    i17 = i20;
                    i13 = i14;
                    z15 = z10;
                    i14 = i18;
                    i12 = 6;
                    break;
            }
            while (!z14) {
            }
        }
        int i21 = i14 - i13;
        int iK = aVar.k(i14);
        if (!aVar.n(iK, Math.min(aVar.l(), ((iK - i13) / 2) + iK), false)) {
            throw NotFoundException.a();
        }
        if ((i11 - (i16 * i17)) % 103 != i17) {
            throw ChecksumException.a();
        }
        int length = sb2.length();
        if (length == 0) {
            throw NotFoundException.a();
        }
        if (length > 0 && z16) {
            if (c13 == 'c') {
                sb2.delete(length - 2, length);
            } else {
                sb2.delete(length - 1, length);
            }
        }
        float f10 = (iArrI[1] + iArrI[0]) / 2.0f;
        float f11 = (i21 / 2.0f) + i13;
        int size = arrayList.size();
        byte[] bArr = new byte[size];
        for (int i22 = 0; i22 < size; i22++) {
            bArr[i22] = ((Byte) arrayList.get(i22)).byteValue();
        }
        float f12 = i10;
        return new com.google.zxing.n(sb2.toString(), bArr, new com.google.zxing.p[]{new com.google.zxing.p(f10, f12), new com.google.zxing.p(f11, f12)}, com.google.zxing.a.CODE_128);
    }
}