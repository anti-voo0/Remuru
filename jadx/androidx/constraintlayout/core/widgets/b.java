package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.widgets.e;
import java.util.ArrayList;

/* JADX INFO: compiled from: Chain.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f39934a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f39935b = false;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0033 A[PHI: r15 r16
      0x0033: PHI (r15v28 boolean) = (r15v1 boolean), (r15v30 boolean) binds: [B:26:0x0047, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]
      0x0033: PHI (r16v5 boolean) = (r16v1 boolean), (r16v7 boolean) binds: [B:26:0x0047, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0035 A[PHI: r15 r16
      0x0035: PHI (r15v3 boolean) = (r15v1 boolean), (r15v30 boolean) binds: [B:26:0x0047, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]
      0x0035: PHI (r16v3 boolean) = (r16v1 boolean), (r16v7 boolean) binds: [B:26:0x0047, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:219:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x048f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:287:0x04ab  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x04bb  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x04c1  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x038b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x016a  */
    /* JADX WARN: Type inference failed for: r0v27, types: [androidx.constraintlayout.core.e] */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v44 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [androidx.constraintlayout.core.e] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [androidx.constraintlayout.core.widgets.e] */
    /* JADX WARN: Type inference failed for: r14v24 */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r5v17, types: [androidx.constraintlayout.core.i] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static void a(f fVar, androidx.constraintlayout.core.e eVar, int i10, int i11, c cVar) {
        boolean z10;
        boolean z11;
        boolean z12;
        float f10;
        ?? r02;
        d dVar;
        androidx.constraintlayout.core.i iVar;
        androidx.constraintlayout.core.i iVar2;
        e eVar2;
        int i12;
        d dVar2;
        androidx.constraintlayout.core.i iVar3;
        e eVar3;
        int i13;
        androidx.constraintlayout.core.i iVar4;
        int size;
        float f11;
        ArrayList<e> arrayList;
        boolean z13;
        boolean z14;
        int i14;
        int i15 = i10;
        e eVar4 = cVar.f39936a;
        e eVar5 = cVar.f39938c;
        e eVar6 = cVar.f39937b;
        e eVar7 = cVar.f39939d;
        e eVar8 = cVar.f39940e;
        float f12 = cVar.f39946k;
        boolean z15 = fVar.f39998b0[i15] == e.b.WRAP_CONTENT;
        if (i15 == 0) {
            int i16 = eVar8.J0;
            z10 = i16 == 0;
            z11 = i16 == 1;
            z12 = i16 == 2;
        } else {
            int i17 = eVar8.K0;
            z10 = i17 == 0;
            z11 = i17 == 1;
            if (i17 == 2) {
            }
        }
        ?? r14 = eVar4;
        boolean z16 = false;
        while (true) {
            f10 = f12;
            if (z16) {
                break;
            }
            d dVar3 = r14.Y[i11];
            int i18 = z12 ? 1 : 4;
            int iG = dVar3.g();
            e.b bVar = r14.f39998b0[i15];
            boolean z17 = z15;
            e.b bVar2 = e.b.MATCH_CONSTRAINT;
            boolean z18 = bVar == bVar2 && r14.f40043y[i15] == 0;
            boolean z19 = z12;
            d dVar4 = dVar3.f39965f;
            if (dVar4 != null && r14 != eVar4) {
                iG = dVar4.g() + iG;
            }
            int i19 = iG;
            if (z19 && r14 != eVar4 && r14 != eVar6) {
                i18 = 8;
            }
            boolean z20 = z18;
            d dVar5 = dVar3.f39965f;
            if (dVar5 != null) {
                if (r14 == eVar6) {
                    z13 = z16;
                    z14 = z10;
                    eVar.h(dVar3.f39968i, dVar5.f39968i, i19, 6);
                } else {
                    z13 = z16;
                    z14 = z10;
                    eVar.h(dVar3.f39968i, dVar5.f39968i, i19, 8);
                }
                if (z20 && !z19) {
                    i18 = 5;
                }
                eVar.e(dVar3.f39968i, dVar3.f39965f.f39968i, i19, (r14 == eVar6 && z19 && r14.A0(i15)) ? 5 : i18);
            } else {
                z13 = z16;
                z14 = z10;
            }
            if (z17) {
                if (r14.l0() == 8 || r14.f39998b0[i15] != bVar2) {
                    i14 = 0;
                } else {
                    d[] dVarArr = r14.Y;
                    i14 = 0;
                    eVar.h(dVarArr[i11 + 1].f39968i, dVarArr[i11].f39968i, 0, 5);
                }
                eVar.h(r14.Y[i11].f39968i, fVar.Y[i11].f39968i, i14, 8);
            }
            d dVar6 = r14.Y[i11 + 1].f39965f;
            if (dVar6 != null) {
                e eVar9 = dVar6.f39963d;
                d dVar7 = eVar9.Y[i11].f39965f;
                if (dVar7 != null && dVar7.f39963d == r14) {
                    obj = eVar9;
                }
            }
            if (obj != null) {
                r14 = obj;
                z16 = z13;
            } else {
                z16 = true;
            }
            f12 = f10;
            z15 = z17;
            z12 = z19;
            z10 = z14;
            r14 = r14;
        }
        boolean z21 = z15;
        boolean z22 = z12;
        boolean z23 = z10;
        if (eVar7 != null) {
            int i20 = i11 + 1;
            if (eVar5.Y[i20].f39965f != null) {
                d dVar8 = eVar7.Y[i20];
                if (eVar7.f39998b0[i15] == e.b.MATCH_CONSTRAINT && eVar7.f40043y[i15] == 0 && !z22) {
                    d dVar9 = dVar8.f39965f;
                    if (dVar9.f39963d == fVar) {
                        eVar.e(dVar8.f39968i, dVar9.f39968i, -dVar8.g(), 5);
                    }
                    eVar.j(dVar8.f39968i, eVar5.Y[i20].f39965f.f39968i, -dVar8.g(), 6);
                } else {
                    if (z22) {
                        d dVar10 = dVar8.f39965f;
                        if (dVar10.f39963d == fVar) {
                            eVar.e(dVar8.f39968i, dVar10.f39968i, -dVar8.g(), 4);
                        }
                    }
                    eVar.j(dVar8.f39968i, eVar5.Y[i20].f39965f.f39968i, -dVar8.g(), 6);
                }
            }
        }
        if (z21) {
            int i21 = i11 + 1;
            androidx.constraintlayout.core.i iVar5 = fVar.Y[i21].f39968i;
            d dVar11 = eVar5.Y[i21];
            eVar.h(iVar5, dVar11.f39968i, dVar11.g(), 8);
        }
        ArrayList<e> arrayList2 = cVar.f39943h;
        if (arrayList2 != null && (size = arrayList2.size()) > 1) {
            float f13 = (!cVar.f39953r || cVar.f39955t) ? f10 : cVar.f39945j;
            float f14 = 0.0f;
            float f15 = 0.0f;
            e eVar10 = null;
            int i22 = 0;
            while (i22 < size) {
                e eVar11 = arrayList2.get(i22);
                float f16 = eVar11.N0[i15];
                if (f16 >= f14) {
                    f11 = f14;
                } else if (cVar.f39955t) {
                    d[] dVarArr2 = eVar11.Y;
                    f11 = f14;
                    eVar.e(dVarArr2[i11 + 1].f39968i, dVarArr2[i11].f39968i, 0, 4);
                    arrayList = arrayList2;
                    i22++;
                    f14 = f11;
                    arrayList2 = arrayList;
                } else {
                    f11 = f14;
                    f16 = 1.0f;
                }
                float f17 = f16;
                if (f17 == f11) {
                    d[] dVarArr3 = eVar11.Y;
                    eVar.e(dVarArr3[i11 + 1].f39968i, dVarArr3[i11].f39968i, 0, 8);
                    arrayList = arrayList2;
                    i22++;
                    f14 = f11;
                    arrayList2 = arrayList;
                } else {
                    if (eVar10 != null) {
                        d[] dVarArr4 = eVar10.Y;
                        androidx.constraintlayout.core.i iVar6 = dVarArr4[i11].f39968i;
                        int i23 = i11 + 1;
                        androidx.constraintlayout.core.i iVar7 = dVarArr4[i23].f39968i;
                        d[] dVarArr5 = eVar11.Y;
                        arrayList = arrayList2;
                        androidx.constraintlayout.core.i iVar8 = dVarArr5[i11].f39968i;
                        androidx.constraintlayout.core.i iVar9 = dVarArr5[i23].f39968i;
                        androidx.constraintlayout.core.b bVarT = eVar.t();
                        bVarT.p(f15, f13, f17, iVar6, iVar7, iVar8, iVar9);
                        eVar.d(bVarT);
                    } else {
                        arrayList = arrayList2;
                    }
                    eVar10 = eVar11;
                    f15 = f17;
                    i22++;
                    f14 = f11;
                    arrayList2 = arrayList;
                }
            }
        }
        if (eVar6 != null && (eVar6 == eVar7 || z22)) {
            d dVar12 = eVar4.Y[i11];
            int i24 = i11 + 1;
            d dVar13 = eVar5.Y[i24];
            d dVar14 = dVar12.f39965f;
            androidx.constraintlayout.core.i iVar10 = dVar14 != null ? dVar14.f39968i : null;
            d dVar15 = dVar13.f39965f;
            androidx.constraintlayout.core.i iVar11 = dVar15 != null ? dVar15.f39968i : null;
            d dVar16 = eVar6.Y[i11];
            if (eVar7 != null) {
                dVar13 = eVar7.Y[i24];
            }
            if (iVar10 != null && iVar11 != null) {
                eVar.c(dVar16.f39968i, iVar10, dVar16.g(), i15 == 0 ? eVar8.f40028q0 : eVar8.f40030r0, iVar11, dVar13.f39968i, dVar13.g(), 7);
            }
        } else {
            if (!z23 || eVar6 == null) {
                if (z11 && eVar6 != null) {
                    int i25 = cVar.f39945j;
                    boolean z24 = i25 > 0 && cVar.f39944i == i25;
                    e eVar12 = eVar6;
                    e eVar13 = eVar12;
                    while (eVar12 != null) {
                        e eVar14 = eVar12.P0[i10];
                        while (eVar14 != null && eVar14.l0() == 8) {
                            eVar14 = eVar14.P0[i10];
                        }
                        if (eVar12 != eVar6 && eVar12 != eVar7 && eVar14 != null) {
                            if (eVar14 == eVar7) {
                                eVar14 = null;
                            }
                            d dVar17 = eVar12.Y[i11];
                            androidx.constraintlayout.core.i iVar12 = dVar17.f39968i;
                            int i26 = i11 + 1;
                            androidx.constraintlayout.core.i iVar13 = eVar13.Y[i26].f39968i;
                            int iG2 = dVar17.g();
                            int iG3 = eVar12.Y[i26].g();
                            if (eVar14 != null) {
                                dVar = eVar14.Y[i11];
                                iVar = dVar.f39968i;
                                d dVar18 = dVar.f39965f;
                                iVar2 = dVar18 != null ? dVar18.f39968i : null;
                            } else {
                                dVar = eVar7.Y[i11];
                                iVar = dVar != null ? dVar.f39968i : null;
                                iVar2 = eVar12.Y[i26].f39968i;
                            }
                            if (dVar != null) {
                                iG3 += dVar.g();
                            }
                            int iG4 = eVar13.Y[i26].g() + iG2;
                            androidx.constraintlayout.core.i iVar14 = iVar2;
                            int i27 = z24 ? 8 : 4;
                            if (iVar12 == null || iVar13 == null || iVar == null || iVar14 == null) {
                                eVar2 = eVar14;
                            } else {
                                eVar2 = eVar14;
                                eVar.c(iVar12, iVar13, iG4, 0.5f, iVar, iVar14, iG3, i27);
                            }
                            eVar14 = eVar2;
                        }
                        if (eVar12.l0() != 8) {
                            eVar13 = eVar12;
                        }
                        eVar12 = eVar14;
                    }
                    d dVar19 = eVar6.Y[i11];
                    d dVar20 = eVar4.Y[i11].f39965f;
                    int i28 = i11 + 1;
                    d dVar21 = eVar7.Y[i28];
                    d dVar22 = eVar5.Y[i28].f39965f;
                    if (dVar20 == null) {
                        r02 = eVar;
                        if (dVar22 != null && eVar6 != eVar7) {
                            r02.e(dVar21.f39968i, dVar22.f39968i, -dVar21.g(), 5);
                        }
                    } else {
                        if (eVar6 != eVar7) {
                            eVar.e(dVar19.f39968i, dVar20.f39968i, dVar19.g(), 5);
                        } else {
                            if (dVar22 != null) {
                                androidx.constraintlayout.core.e eVar15 = eVar;
                                eVar15.c(dVar19.f39968i, dVar20.f39968i, dVar19.g(), 0.5f, dVar21.f39968i, dVar22.f39968i, dVar21.g(), 5);
                                r02 = eVar15;
                            }
                            if (dVar22 != null) {
                                r02.e(dVar21.f39968i, dVar22.f39968i, -dVar21.g(), 5);
                            }
                        }
                        r02 = eVar;
                        if (dVar22 != null) {
                        }
                    }
                }
                if ((z23 && !z11) || eVar6 == null || eVar6 == eVar7) {
                    return;
                }
                d[] dVarArr6 = eVar6.Y;
                d dVar23 = dVarArr6[i11];
                if (eVar7 == null) {
                    eVar7 = eVar6;
                }
                int i29 = i11 + 1;
                d dVar24 = eVar7.Y[i29];
                d dVar25 = dVar23.f39965f;
                iVar4 = dVar25 == null ? dVar25.f39968i : null;
                d dVar26 = dVar24.f39965f;
                Object obj = dVar26 == null ? dVar26.f39968i : null;
                if (eVar5 != eVar7) {
                    d dVar27 = eVar5.Y[i29].f39965f;
                    obj = dVar27 != null ? dVar27.f39968i : null;
                }
                if (eVar6 == eVar7) {
                    dVar24 = dVarArr6[i29];
                }
                if (iVar4 != null || obj == null) {
                }
                r02.c(dVar23.f39968i, iVar4, dVar23.g(), 0.5f, obj, dVar24.f39968i, eVar7.Y[i29].g(), 5);
                return;
            }
            int i30 = cVar.f39945j;
            boolean z25 = i30 > 0 && cVar.f39944i == i30;
            e eVar16 = eVar6;
            e eVar17 = eVar16;
            while (eVar16 != null) {
                e eVar18 = eVar16.P0[i15];
                while (true) {
                    if (eVar18 == null) {
                        i12 = 8;
                        break;
                    }
                    i12 = 8;
                    if (eVar18.l0() != 8) {
                        break;
                    } else {
                        eVar18 = eVar18.P0[i15];
                    }
                }
                if (eVar18 != null || eVar16 == eVar7) {
                    d dVar28 = eVar16.Y[i11];
                    androidx.constraintlayout.core.i iVar15 = dVar28.f39968i;
                    d dVar29 = dVar28.f39965f;
                    androidx.constraintlayout.core.i iVar16 = dVar29 != null ? dVar29.f39968i : null;
                    if (eVar17 != eVar16) {
                        iVar16 = eVar17.Y[i11 + 1].f39968i;
                    } else if (eVar16 == eVar6) {
                        d dVar30 = eVar4.Y[i11].f39965f;
                        iVar16 = dVar30 != null ? dVar30.f39968i : null;
                    }
                    int iG5 = dVar28.g();
                    int i31 = i11 + 1;
                    int iG6 = eVar16.Y[i31].g();
                    if (eVar18 != null) {
                        dVar2 = eVar18.Y[i11];
                        iVar3 = dVar2.f39968i;
                    } else {
                        dVar2 = eVar5.Y[i31].f39965f;
                        iVar3 = dVar2 != null ? dVar2.f39968i : null;
                    }
                    androidx.constraintlayout.core.i iVar17 = eVar16.Y[i31].f39968i;
                    if (dVar2 != null) {
                        iG6 += dVar2.g();
                    }
                    int iG7 = eVar17.Y[i31].g() + iG5;
                    if (iVar15 == null || iVar16 == null || iVar3 == null || iVar17 == null) {
                        eVar3 = eVar18;
                        i13 = 8;
                    } else {
                        if (eVar16 == eVar6) {
                            iG7 = eVar6.Y[i11].g();
                        }
                        if (eVar16 == eVar7) {
                            iG6 = eVar7.Y[i31].g();
                        }
                        eVar3 = eVar18;
                        i13 = 8;
                        eVar.c(iVar15, iVar16, iG7, 0.5f, iVar3, iVar17, iG6, z25 ? 8 : 5);
                        if (eVar16.l0() == i13) {
                            eVar17 = eVar16;
                        }
                        i15 = i10;
                        eVar16 = eVar3;
                    }
                } else {
                    eVar3 = eVar18;
                    i13 = i12;
                }
                if (eVar16.l0() == i13) {
                }
                i15 = i10;
                eVar16 = eVar3;
            }
        }
        r02 = eVar;
        if (z23) {
        }
        d[] dVarArr62 = eVar6.Y;
        d dVar232 = dVarArr62[i11];
        if (eVar7 == null) {
        }
        int i292 = i11 + 1;
        d dVar242 = eVar7.Y[i292];
        d dVar252 = dVar232.f39965f;
        if (dVar252 == null) {
        }
        d dVar262 = dVar242.f39965f;
        if (dVar262 == null) {
        }
        if (eVar5 != eVar7) {
        }
        if (eVar6 == eVar7) {
        }
        if (iVar4 != null) {
        }
    }

    public static void b(f fVar, androidx.constraintlayout.core.e eVar, ArrayList<e> arrayList, int i10) {
        int i11;
        c[] cVarArr;
        int i12;
        if (i10 == 0) {
            i11 = fVar.N1;
            cVarArr = fVar.Q1;
            i12 = 0;
        } else {
            i11 = fVar.O1;
            cVarArr = fVar.P1;
            i12 = 2;
        }
        for (int i13 = 0; i13 < i11; i13++) {
            c cVar = cVarArr[i13];
            cVar.a();
            if (arrayList == null || arrayList.contains(cVar.f39936a)) {
                a(fVar, eVar, i10, i12, cVar);
            }
        }
    }
}