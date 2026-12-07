package com.google.zxing.oned;

import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: compiled from: OneDReader.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class r implements com.google.zxing.m {
    private com.google.zxing.n d(com.google.zxing.c cVar, Map<com.google.zxing.d, ?> map) throws NotFoundException {
        Map<com.google.zxing.d, ?> map2;
        int i10;
        int i11;
        Map<com.google.zxing.d, ?> map3 = map;
        int iE = cVar.e();
        int iD = cVar.d();
        com.google.zxing.common.a aVar = new com.google.zxing.common.a(iE);
        int i12 = 1;
        boolean z10 = map3 != null && map3.containsKey(com.google.zxing.d.TRY_HARDER);
        int iMax = Math.max(1, iD >> (z10 ? 8 : 5));
        int i13 = z10 ? iD : 15;
        int i14 = iD / 2;
        int i15 = 0;
        while (i15 < i13) {
            int i16 = i15 + 1;
            int i17 = i16 / 2;
            if ((i15 & 1) != 0) {
                i17 = -i17;
            }
            int i18 = (i17 * iMax) + i14;
            if (i18 < 0 || i18 >= iD) {
                break;
            }
            try {
                aVar = cVar.c(i18, aVar);
                int i19 = 0;
                while (i19 < 2) {
                    if (i19 == i12) {
                        aVar.p();
                        if (map3 != null) {
                            com.google.zxing.d dVar = com.google.zxing.d.NEED_RESULT_POINT_CALLBACK;
                            if (map3.containsKey(dVar)) {
                                EnumMap enumMap = new EnumMap(com.google.zxing.d.class);
                                enumMap.putAll(map3);
                                enumMap.remove(dVar);
                                map3 = enumMap;
                            }
                        }
                    }
                    try {
                        com.google.zxing.n nVarB = b(i18, aVar, map3);
                        if (i19 == i12) {
                            try {
                                nVarB.j(com.google.zxing.o.ORIENTATION, Integer.valueOf(org.objectweb.asm.w.f117711o3));
                                com.google.zxing.p[] pVarArrF = nVarB.f();
                                if (pVarArrF != null) {
                                    i11 = i12;
                                    float f10 = iE;
                                    try {
                                        map2 = map3;
                                    } catch (ReaderException unused) {
                                        map2 = map3;
                                    }
                                    try {
                                        i10 = iE;
                                        try {
                                            pVarArrF[0] = new com.google.zxing.p((f10 - pVarArrF[0].c()) - 1.0f, pVarArrF[0].d());
                                            pVarArrF[i11] = new com.google.zxing.p((f10 - pVarArrF[i11].c()) - 1.0f, pVarArrF[i11].d());
                                        } catch (ReaderException unused2) {
                                            continue;
                                            i19++;
                                            map3 = map2;
                                            i12 = i11;
                                            iE = i10;
                                        }
                                    } catch (ReaderException unused3) {
                                        i10 = iE;
                                        i19++;
                                        map3 = map2;
                                        i12 = i11;
                                        iE = i10;
                                    }
                                }
                            } catch (ReaderException unused4) {
                                map2 = map3;
                                i10 = iE;
                                i11 = i12;
                            }
                        }
                        return nVarB;
                    } catch (ReaderException unused5) {
                        map2 = map3;
                        i10 = iE;
                        i11 = i12;
                    }
                }
            } catch (NotFoundException unused6) {
            }
            i15 = i16;
            i12 = i12;
            iE = iE;
        }
        throw NotFoundException.a();
    }

    protected static float e(int[] iArr, int[] iArr2, float f10) {
        int length = iArr.length;
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            i10 += iArr[i12];
            i11 += iArr2[i12];
        }
        if (i10 < i11) {
            return Float.POSITIVE_INFINITY;
        }
        float f11 = i10;
        float f12 = f11 / i11;
        float f13 = f10 * f12;
        float f14 = 0.0f;
        for (int i13 = 0; i13 < length; i13++) {
            float f15 = iArr2[i13] * f12;
            float f16 = iArr[i13];
            float f17 = f16 > f15 ? f16 - f15 : f15 - f16;
            if (f17 > f13) {
                return Float.POSITIVE_INFINITY;
            }
            f14 += f17;
        }
        return f14 / f11;
    }

    protected static void f(com.google.zxing.common.a aVar, int i10, int[] iArr) throws NotFoundException {
        int length = iArr.length;
        int i11 = 0;
        Arrays.fill(iArr, 0, length, 0);
        int iL = aVar.l();
        if (i10 >= iL) {
            throw NotFoundException.a();
        }
        boolean z10 = !aVar.h(i10);
        while (i10 < iL) {
            if (aVar.h(i10) == z10) {
                i11++;
                if (i11 == length) {
                    break;
                }
                iArr[i11] = 1;
                z10 = !z10;
            } else {
                iArr[i11] = iArr[i11] + 1;
            }
            i10++;
        }
        if (i11 != length) {
            if (i11 != length - 1 || i10 != iL) {
                throw NotFoundException.a();
            }
        }
    }

    protected static void g(com.google.zxing.common.a aVar, int i10, int[] iArr) throws NotFoundException {
        int length = iArr.length;
        boolean zH = aVar.h(i10);
        while (i10 > 0 && length >= 0) {
            i10--;
            if (aVar.h(i10) != zH) {
                length--;
                zH = !zH;
            }
        }
        if (length >= 0) {
            throw NotFoundException.a();
        }
        f(aVar, i10 + 1, iArr);
    }

    @Override // com.google.zxing.m
    public com.google.zxing.n a(com.google.zxing.c cVar, Map<com.google.zxing.d, ?> map) throws NotFoundException, FormatException {
        try {
            return d(cVar, map);
        } catch (NotFoundException e10) {
            if (map == null || !map.containsKey(com.google.zxing.d.TRY_HARDER) || !cVar.g()) {
                throw e10;
            }
            com.google.zxing.c cVarH = cVar.h();
            com.google.zxing.n nVarD = d(cVarH, map);
            Map mapE = nVarD.e();
            int iIntValue = 270;
            if (mapE != null) {
                com.google.zxing.o oVar = com.google.zxing.o.ORIENTATION;
                if (mapE.containsKey(oVar)) {
                    iIntValue = (((Integer) mapE.get(oVar)).intValue() + 270) % 360;
                }
            }
            nVarD.j(com.google.zxing.o.ORIENTATION, Integer.valueOf(iIntValue));
            com.google.zxing.p[] pVarArrF = nVarD.f();
            if (pVarArrF != null) {
                int iD = cVarH.d();
                for (int i10 = 0; i10 < pVarArrF.length; i10++) {
                    pVarArrF[i10] = new com.google.zxing.p((iD - pVarArrF[i10].d()) - 1.0f, pVarArrF[i10].c());
                }
            }
            return nVarD;
        }
    }

    public abstract com.google.zxing.n b(int i10, com.google.zxing.common.a aVar, Map<com.google.zxing.d, ?> map) throws NotFoundException, ChecksumException, FormatException;

    @Override // com.google.zxing.m
    public com.google.zxing.n c(com.google.zxing.c cVar) throws NotFoundException, FormatException {
        return a(cVar, null);
    }

    @Override // com.google.zxing.m
    public void reset() {
    }
}