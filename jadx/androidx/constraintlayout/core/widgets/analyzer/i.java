package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.analyzer.b;
import androidx.constraintlayout.core.widgets.d;
import androidx.constraintlayout.core.widgets.e;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: Grouping.java */
/* JADX INFO: loaded from: classes2.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f39888a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final boolean f39889b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f39890c = true;

    public static o a(androidx.constraintlayout.core.widgets.e eVar, int i10, ArrayList<o> arrayList, o oVar) {
        int iM2;
        int i11 = i10 == 0 ? eVar.S0 : eVar.T0;
        if (i11 != -1 && (oVar == null || i11 != oVar.f())) {
            int i12 = 0;
            while (true) {
                if (i12 >= arrayList.size()) {
                    break;
                }
                o oVar2 = arrayList.get(i12);
                if (oVar2.f() == i11) {
                    if (oVar != null) {
                        oVar.m(i10, oVar2);
                        arrayList.remove(oVar);
                    }
                    oVar = oVar2;
                } else {
                    i12++;
                }
            }
        } else if (i11 != -1) {
            return oVar;
        }
        if (oVar == null) {
            if ((eVar instanceof androidx.constraintlayout.core.widgets.j) && (iM2 = ((androidx.constraintlayout.core.widgets.j) eVar).m2(i10)) != -1) {
                int i13 = 0;
                while (true) {
                    if (i13 >= arrayList.size()) {
                        break;
                    }
                    o oVar3 = arrayList.get(i13);
                    if (oVar3.f() == iM2) {
                        oVar = oVar3;
                        break;
                    }
                    i13++;
                }
            }
            if (oVar == null) {
                oVar = new o(i10);
            }
            arrayList.add(oVar);
        }
        if (oVar.a(eVar)) {
            if (eVar instanceof androidx.constraintlayout.core.widgets.h) {
                androidx.constraintlayout.core.widgets.h hVar = (androidx.constraintlayout.core.widgets.h) eVar;
                hVar.m2().d(hVar.o2() == 0 ? 1 : 0, arrayList, oVar);
            }
            if (i10 == 0) {
                eVar.S0 = oVar.f();
                eVar.Q.d(i10, arrayList, oVar);
                eVar.S.d(i10, arrayList, oVar);
            } else {
                eVar.T0 = oVar.f();
                eVar.R.d(i10, arrayList, oVar);
                eVar.U.d(i10, arrayList, oVar);
                eVar.T.d(i10, arrayList, oVar);
            }
            eVar.X.d(i10, arrayList, oVar);
        }
        return oVar;
    }

    private static o b(ArrayList<o> arrayList, int i10) {
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            o oVar = arrayList.get(i11);
            if (i10 == oVar.f()) {
                return oVar;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:167:0x0350  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean c(androidx.constraintlayout.core.widgets.f fVar, b.InterfaceC0316b interfaceC0316b) {
        boolean z10;
        o oVar;
        ArrayList<androidx.constraintlayout.core.widgets.e> arrayListM2 = fVar.m2();
        int size = arrayListM2.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            androidx.constraintlayout.core.widgets.e eVar = arrayListM2.get(i11);
            if (!d(fVar.H(), fVar.j0(), eVar.H(), eVar.j0()) || (eVar instanceof androidx.constraintlayout.core.widgets.g)) {
                return false;
            }
        }
        androidx.constraintlayout.core.f fVar2 = fVar.H1;
        if (fVar2 != null) {
            fVar2.L++;
        }
        int i12 = 0;
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        ArrayList arrayList3 = null;
        ArrayList arrayList4 = null;
        ArrayList arrayList5 = null;
        ArrayList arrayList6 = null;
        while (i12 < size) {
            androidx.constraintlayout.core.widgets.e eVar2 = arrayListM2.get(i12);
            if (!d(fVar.H(), fVar.j0(), eVar2.H(), eVar2.j0())) {
                androidx.constraintlayout.core.widgets.f.S2(i10, eVar2, interfaceC0316b, fVar.f40059g2, b.a.f39843k);
            }
            boolean z11 = eVar2 instanceof androidx.constraintlayout.core.widgets.h;
            if (z11) {
                androidx.constraintlayout.core.widgets.h hVar = (androidx.constraintlayout.core.widgets.h) eVar2;
                if (hVar.o2() == 0) {
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                    }
                    arrayList3.add(hVar);
                }
                if (hVar.o2() == 1) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(hVar);
                }
            }
            if (eVar2 instanceof androidx.constraintlayout.core.widgets.j) {
                if (eVar2 instanceof androidx.constraintlayout.core.widgets.a) {
                    androidx.constraintlayout.core.widgets.a aVar = (androidx.constraintlayout.core.widgets.a) eVar2;
                    if (aVar.s2() == 0) {
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        arrayList2.add(aVar);
                    }
                    if (aVar.s2() == 1) {
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                        }
                        arrayList4.add(aVar);
                    }
                } else {
                    androidx.constraintlayout.core.widgets.j jVar = (androidx.constraintlayout.core.widgets.j) eVar2;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(jVar);
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList();
                    }
                    arrayList4.add(jVar);
                }
            }
            if (eVar2.Q.f39965f == null && eVar2.S.f39965f == null && !z11 && !(eVar2 instanceof androidx.constraintlayout.core.widgets.a)) {
                if (arrayList5 == null) {
                    arrayList5 = new ArrayList();
                }
                arrayList5.add(eVar2);
            }
            if (eVar2.R.f39965f == null && eVar2.T.f39965f == null && eVar2.U.f39965f == null && !z11 && !(eVar2 instanceof androidx.constraintlayout.core.widgets.a)) {
                if (arrayList6 == null) {
                    arrayList6 = new ArrayList();
                }
                arrayList6.add(eVar2);
            }
            i12++;
            i10 = 0;
        }
        ArrayList<o> arrayList7 = new ArrayList<>();
        if (arrayList != null) {
            int size2 = arrayList.size();
            int i13 = 0;
            while (i13 < size2) {
                Object obj = arrayList.get(i13);
                i13++;
                a((androidx.constraintlayout.core.widgets.h) obj, 0, arrayList7, null);
            }
        }
        if (arrayList2 != null) {
            int size3 = arrayList2.size();
            int i14 = 0;
            while (i14 < size3) {
                Object obj2 = arrayList2.get(i14);
                i14++;
                androidx.constraintlayout.core.widgets.j jVar2 = (androidx.constraintlayout.core.widgets.j) obj2;
                o oVarA = a(jVar2, 0, arrayList7, null);
                jVar2.l2(arrayList7, 0, oVarA);
                oVarA.c(arrayList7);
            }
        }
        androidx.constraintlayout.core.widgets.d dVarR = fVar.r(d.a.LEFT);
        if (dVarR.e() != null) {
            Iterator<androidx.constraintlayout.core.widgets.d> it = dVarR.e().iterator();
            while (it.hasNext()) {
                a(it.next().f39963d, 0, arrayList7, null);
            }
        }
        androidx.constraintlayout.core.widgets.d dVarR2 = fVar.r(d.a.RIGHT);
        if (dVarR2.e() != null) {
            Iterator<androidx.constraintlayout.core.widgets.d> it2 = dVarR2.e().iterator();
            while (it2.hasNext()) {
                a(it2.next().f39963d, 0, arrayList7, null);
            }
        }
        androidx.constraintlayout.core.widgets.d dVarR3 = fVar.r(d.a.CENTER);
        if (dVarR3.e() != null) {
            Iterator<androidx.constraintlayout.core.widgets.d> it3 = dVarR3.e().iterator();
            while (it3.hasNext()) {
                a(it3.next().f39963d, 0, arrayList7, null);
            }
        }
        if (arrayList5 != null) {
            int size4 = arrayList5.size();
            int i15 = 0;
            while (i15 < size4) {
                Object obj3 = arrayList5.get(i15);
                i15++;
                a((androidx.constraintlayout.core.widgets.e) obj3, 0, arrayList7, null);
            }
        }
        if (arrayList3 != null) {
            int size5 = arrayList3.size();
            int i16 = 0;
            while (i16 < size5) {
                Object obj4 = arrayList3.get(i16);
                i16++;
                a((androidx.constraintlayout.core.widgets.h) obj4, 1, arrayList7, null);
            }
        }
        if (arrayList4 != null) {
            int size6 = arrayList4.size();
            int i17 = 0;
            while (i17 < size6) {
                Object obj5 = arrayList4.get(i17);
                i17++;
                androidx.constraintlayout.core.widgets.j jVar3 = (androidx.constraintlayout.core.widgets.j) obj5;
                o oVarA2 = a(jVar3, 1, arrayList7, null);
                jVar3.l2(arrayList7, 1, oVarA2);
                oVarA2.c(arrayList7);
            }
        }
        androidx.constraintlayout.core.widgets.d dVarR4 = fVar.r(d.a.TOP);
        if (dVarR4.e() != null) {
            Iterator<androidx.constraintlayout.core.widgets.d> it4 = dVarR4.e().iterator();
            while (it4.hasNext()) {
                a(it4.next().f39963d, 1, arrayList7, null);
            }
        }
        androidx.constraintlayout.core.widgets.d dVarR5 = fVar.r(d.a.BASELINE);
        if (dVarR5.e() != null) {
            Iterator<androidx.constraintlayout.core.widgets.d> it5 = dVarR5.e().iterator();
            while (it5.hasNext()) {
                a(it5.next().f39963d, 1, arrayList7, null);
            }
        }
        androidx.constraintlayout.core.widgets.d dVarR6 = fVar.r(d.a.BOTTOM);
        if (dVarR6.e() != null) {
            Iterator<androidx.constraintlayout.core.widgets.d> it6 = dVarR6.e().iterator();
            while (it6.hasNext()) {
                a(it6.next().f39963d, 1, arrayList7, null);
            }
        }
        androidx.constraintlayout.core.widgets.d dVarR7 = fVar.r(d.a.CENTER);
        if (dVarR7.e() != null) {
            Iterator<androidx.constraintlayout.core.widgets.d> it7 = dVarR7.e().iterator();
            while (it7.hasNext()) {
                a(it7.next().f39963d, 1, arrayList7, null);
            }
        }
        if (arrayList6 != null) {
            int size7 = arrayList6.size();
            int i18 = 0;
            while (i18 < size7) {
                Object obj6 = arrayList6.get(i18);
                i18++;
                a((androidx.constraintlayout.core.widgets.e) obj6, 1, arrayList7, null);
            }
        }
        for (int i19 = 0; i19 < size; i19++) {
            androidx.constraintlayout.core.widgets.e eVar3 = arrayListM2.get(i19);
            if (eVar3.Q0()) {
                o oVarB = b(arrayList7, eVar3.S0);
                o oVarB2 = b(arrayList7, eVar3.T0);
                if (oVarB != null && oVarB2 != null) {
                    oVarB.m(0, oVarB2);
                    oVarB2.o(2);
                    arrayList7.remove(oVarB);
                }
            }
        }
        if (arrayList7.size() > 1) {
            if (fVar.H() == e.b.WRAP_CONTENT) {
                int size8 = arrayList7.size();
                o oVar2 = null;
                int i20 = 0;
                int i21 = 0;
                while (i21 < size8) {
                    o oVar3 = arrayList7.get(i21);
                    i21++;
                    o oVar4 = oVar3;
                    if (oVar4.g() != 1) {
                        oVar4.n(false);
                        int iL = oVar4.l(fVar.J2(), 0);
                        if (iL > i20) {
                            oVar2 = oVar4;
                            i20 = iL;
                        }
                    }
                }
                if (oVar2 != null) {
                    fVar.E1(e.b.FIXED);
                    fVar.d2(i20);
                    oVar2.n(true);
                } else {
                    oVar2 = null;
                }
                if (fVar.j0() == e.b.WRAP_CONTENT) {
                    int size9 = arrayList7.size();
                    oVar = null;
                    int i22 = 0;
                    int i23 = 0;
                    while (i22 < size9) {
                        o oVar5 = arrayList7.get(i22);
                        i22++;
                        o oVar6 = oVar5;
                        if (oVar6.g() != 0) {
                            oVar6.n(false);
                            int iL2 = oVar6.l(fVar.J2(), 1);
                            if (iL2 > i23) {
                                oVar = oVar6;
                                i23 = iL2;
                            }
                        }
                    }
                    z10 = true;
                    if (oVar != null) {
                        fVar.Z1(e.b.FIXED);
                        fVar.z1(i23);
                        oVar.n(true);
                    }
                    if (oVar2 == null || oVar != null) {
                        return z10;
                    }
                } else {
                    z10 = true;
                }
                oVar = null;
                if (oVar2 == null) {
                }
                return z10;
            }
        }
        return false;
    }

    public static boolean d(e.b bVar, e.b bVar2, e.b bVar3, e.b bVar4) {
        e.b bVar5;
        e.b bVar6;
        e.b bVar7 = e.b.FIXED;
        return (bVar3 == bVar7 || bVar3 == (bVar6 = e.b.WRAP_CONTENT) || (bVar3 == e.b.MATCH_PARENT && bVar != bVar6)) || (bVar4 == bVar7 || bVar4 == (bVar5 = e.b.WRAP_CONTENT) || (bVar4 == e.b.MATCH_PARENT && bVar2 != bVar5));
    }
}