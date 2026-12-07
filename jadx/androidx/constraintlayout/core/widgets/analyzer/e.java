package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.analyzer.b;
import androidx.constraintlayout.core.widgets.e;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: DependencyGraph.java */
/* JADX INFO: loaded from: classes2.dex */
public class e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final boolean f39858j = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final boolean f39859k = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private androidx.constraintlayout.core.widgets.f f39860a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private androidx.constraintlayout.core.widgets.f f39863d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f39861b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f39862c = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList<p> f39864e = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList<m> f39865f = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b.InterfaceC0316b f39866g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b.a f39867h = new b.a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    ArrayList<m> f39868i = new ArrayList<>();

    public e(androidx.constraintlayout.core.widgets.f fVar) {
        this.f39860a = fVar;
        this.f39863d = fVar;
    }

    private void a(f fVar, int i10, int i11, f fVar2, ArrayList<m> arrayList, m mVar) {
        int i12;
        f fVar3;
        ArrayList<m> arrayList2;
        p pVar = fVar.f39872d;
        if (pVar.f39925c == null) {
            androidx.constraintlayout.core.widgets.f fVar4 = this.f39860a;
            if (pVar == fVar4.f40003e || pVar == fVar4.f40005f) {
                return;
            }
            if (mVar == null) {
                mVar = new m(pVar, i11);
                arrayList.add(mVar);
            }
            m mVar2 = mVar;
            pVar.f39925c = mVar2;
            mVar2.a(pVar);
            for (d dVar : pVar.f39930h.f39879k) {
                if (dVar instanceof f) {
                    i12 = i10;
                    fVar3 = fVar2;
                    arrayList2 = arrayList;
                    a((f) dVar, i12, 0, fVar3, arrayList2, mVar2);
                } else {
                    i12 = i10;
                    fVar3 = fVar2;
                    arrayList2 = arrayList;
                }
                i10 = i12;
                fVar2 = fVar3;
                arrayList = arrayList2;
            }
            int i13 = i10;
            f fVar5 = fVar2;
            ArrayList<m> arrayList3 = arrayList;
            for (d dVar2 : pVar.f39931i.f39879k) {
                if (dVar2 instanceof f) {
                    a((f) dVar2, i13, 1, fVar5, arrayList3, mVar2);
                }
            }
            if (i13 == 1 && (pVar instanceof n)) {
                for (d dVar3 : ((n) pVar).f39905k.f39879k) {
                    if (dVar3 instanceof f) {
                        a((f) dVar3, i13, 2, fVar5, arrayList3, mVar2);
                    }
                }
            }
            for (f fVar6 : pVar.f39930h.f39880l) {
                if (fVar6 == fVar5) {
                    mVar2.f39898b = true;
                }
                a(fVar6, i13, 0, fVar5, arrayList3, mVar2);
            }
            for (f fVar7 : pVar.f39931i.f39880l) {
                if (fVar7 == fVar5) {
                    mVar2.f39898b = true;
                }
                a(fVar7, i13, 1, fVar5, arrayList3, mVar2);
            }
            if (i13 == 1 && (pVar instanceof n)) {
                Iterator<f> it = ((n) pVar).f39905k.f39880l.iterator();
                while (it.hasNext()) {
                    a(it.next(), i13, 2, fVar5, arrayList3, mVar2);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean b(androidx.constraintlayout.core.widgets.f fVar) {
        e.b bVar;
        int i10;
        e.b bVar2;
        float f10;
        float f11;
        e.b bVar3;
        e.b bVar4;
        e.b bVar5;
        ArrayList<androidx.constraintlayout.core.widgets.e> arrayList = fVar.B1;
        int size = arrayList.size();
        char c10 = 0;
        int i11 = 0;
        while (i11 < size) {
            androidx.constraintlayout.core.widgets.e eVar = arrayList.get(i11);
            i11++;
            androidx.constraintlayout.core.widgets.e eVar2 = eVar;
            e.b[] bVarArr = eVar2.f39998b0;
            e.b bVar6 = bVarArr[c10];
            e.b bVar7 = bVarArr[1];
            if (eVar2.l0() == 8) {
                eVar2.f39995a = true;
            } else {
                if (eVar2.B < 1.0f && bVar6 == e.b.MATCH_CONSTRAINT) {
                    eVar2.f40039w = 2;
                }
                if (eVar2.E < 1.0f && bVar7 == e.b.MATCH_CONSTRAINT) {
                    eVar2.f40041x = 2;
                }
                if (eVar2.A() > 0.0f) {
                    e.b bVar8 = e.b.MATCH_CONSTRAINT;
                    if (bVar6 == bVar8 && (bVar7 == e.b.WRAP_CONTENT || bVar7 == e.b.FIXED)) {
                        eVar2.f40039w = 3;
                    } else if (bVar7 == bVar8 && (bVar6 == e.b.WRAP_CONTENT || bVar6 == e.b.FIXED)) {
                        eVar2.f40041x = 3;
                    } else if (bVar6 == bVar8 && bVar7 == bVar8) {
                        if (eVar2.f40039w == 0) {
                            eVar2.f40039w = 3;
                        }
                        if (eVar2.f40041x == 0) {
                            eVar2.f40041x = 3;
                        }
                    }
                }
                e.b bVar9 = e.b.MATCH_CONSTRAINT;
                if (bVar6 == bVar9 && eVar2.f40039w == 1 && (eVar2.Q.f39965f == null || eVar2.S.f39965f == null)) {
                    bVar6 = e.b.WRAP_CONTENT;
                }
                if (bVar7 == bVar9 && eVar2.f40041x == 1 && (eVar2.R.f39965f == null || eVar2.T.f39965f == null)) {
                    bVar7 = e.b.WRAP_CONTENT;
                }
                l lVar = eVar2.f40003e;
                lVar.f39926d = bVar6;
                int i12 = eVar2.f40039w;
                lVar.f39923a = i12;
                n nVar = eVar2.f40005f;
                nVar.f39926d = bVar7;
                int i13 = eVar2.f40041x;
                nVar.f39923a = i13;
                e.b bVar10 = e.b.MATCH_PARENT;
                char c11 = c10;
                if ((bVar6 == bVar10 || bVar6 == e.b.FIXED || bVar6 == e.b.WRAP_CONTENT) && (bVar7 == bVar10 || bVar7 == e.b.FIXED || bVar7 == e.b.WRAP_CONTENT)) {
                    e.b bVar11 = bVar7;
                    e.b bVar12 = bVar6;
                    int iM0 = eVar2.m0();
                    if (bVar12 == bVar10) {
                        iM0 = (fVar.m0() - eVar2.Q.f39966g) - eVar2.S.f39966g;
                        bVar12 = e.b.FIXED;
                    }
                    int i14 = iM0;
                    int iD = eVar2.D();
                    if (bVar11 == bVar10) {
                        iD = (fVar.D() - eVar2.R.f39966g) - eVar2.T.f39966g;
                        bVar11 = e.b.FIXED;
                    }
                    r(eVar2, bVar12, i14, bVar11, iD);
                    eVar2.f40003e.f39927e.e(eVar2.m0());
                    eVar2.f40005f.f39927e.e(eVar2.D());
                    eVar2.f39995a = true;
                } else {
                    if (bVar6 == bVar9) {
                        bVar2 = bVar9;
                        f11 = 0.5f;
                        e.b bVar13 = e.b.WRAP_CONTENT;
                        f10 = 1.0f;
                        if (bVar7 != bVar13 && bVar7 != e.b.FIXED) {
                            bVar = bVar7;
                            i10 = 3;
                        } else if (i12 == 3) {
                            if (bVar7 == bVar13) {
                                r(eVar2, bVar13, 0, bVar13, 0);
                            }
                            int iD2 = eVar2.D();
                            int i15 = (int) ((iD2 * eVar2.f40006f0) + 0.5f);
                            e.b bVar14 = e.b.FIXED;
                            r(eVar2, bVar14, i15, bVar14, iD2);
                            eVar2.f40003e.f39927e.e(eVar2.m0());
                            eVar2.f40005f.f39927e.e(eVar2.D());
                            eVar2.f39995a = true;
                        } else if (i12 == 1) {
                            r(eVar2, bVar13, 0, bVar7, 0);
                            eVar2.f40003e.f39927e.f39881m = eVar2.m0();
                        } else {
                            bVar = bVar7;
                            i10 = 3;
                            if (i12 == 2) {
                                e.b bVar15 = fVar.f39998b0[c11];
                                e.b bVar16 = e.b.FIXED;
                                if (bVar15 == bVar16 || bVar15 == bVar10) {
                                    r(eVar2, bVar16, (int) ((eVar2.B * fVar.m0()) + 0.5f), bVar, eVar2.D());
                                    eVar2.f40003e.f39927e.e(eVar2.m0());
                                    eVar2.f40005f.f39927e.e(eVar2.D());
                                    eVar2.f39995a = true;
                                }
                            } else {
                                androidx.constraintlayout.core.widgets.d[] dVarArr = eVar2.Y;
                                if (dVarArr[c11].f39965f == null || dVarArr[1].f39965f == null) {
                                    r(eVar2, bVar13, 0, bVar, 0);
                                    eVar2.f40003e.f39927e.e(eVar2.m0());
                                    eVar2.f40005f.f39927e.e(eVar2.D());
                                    eVar2.f39995a = true;
                                }
                            }
                        }
                    } else {
                        bVar = bVar7;
                        i10 = 3;
                        bVar2 = bVar9;
                        f10 = 1.0f;
                        f11 = 0.5f;
                    }
                    if (bVar != bVar2 || (bVar6 != (bVar4 = e.b.WRAP_CONTENT) && bVar6 != e.b.FIXED)) {
                        bVar3 = bVar6;
                    } else if (i13 == i10) {
                        if (bVar6 == bVar4) {
                            r(eVar2, bVar4, 0, bVar4, 0);
                        }
                        int iM02 = eVar2.m0();
                        float f12 = eVar2.f40006f0;
                        if (eVar2.B() == -1) {
                            f12 = f10 / f12;
                        }
                        e.b bVar17 = e.b.FIXED;
                        r(eVar2, bVar17, iM02, bVar17, (int) ((iM02 * f12) + f11));
                        eVar2.f40003e.f39927e.e(eVar2.m0());
                        eVar2.f40005f.f39927e.e(eVar2.D());
                        eVar2.f39995a = true;
                    } else if (i13 == 1) {
                        r(eVar2, bVar6, 0, bVar4, 0);
                        eVar2.f40005f.f39927e.f39881m = eVar2.D();
                    } else {
                        bVar3 = bVar6;
                        if (i13 == 2) {
                            e.b bVar18 = fVar.f39998b0[1];
                            bVar5 = bVar;
                            e.b bVar19 = e.b.FIXED;
                            if (bVar18 == bVar19 || bVar18 == bVar10) {
                                r(eVar2, bVar3, eVar2.m0(), bVar19, (int) ((eVar2.E * fVar.D()) + f11));
                                eVar2.f40003e.f39927e.e(eVar2.m0());
                                eVar2.f40005f.f39927e.e(eVar2.D());
                                eVar2.f39995a = true;
                            }
                            bVar = bVar5;
                        } else {
                            bVar5 = bVar;
                            androidx.constraintlayout.core.widgets.d[] dVarArr2 = eVar2.Y;
                            if (dVarArr2[2].f39965f == null || dVarArr2[i10].f39965f == null) {
                                r(eVar2, bVar4, 0, bVar5, 0);
                                eVar2.f40003e.f39927e.e(eVar2.m0());
                                eVar2.f40005f.f39927e.e(eVar2.D());
                                eVar2.f39995a = true;
                            }
                            bVar = bVar5;
                        }
                    }
                    if (bVar3 == bVar2 && bVar == bVar2) {
                        if (i12 == 1 || i13 == 1) {
                            e.b bVar20 = e.b.WRAP_CONTENT;
                            r(eVar2, bVar20, 0, bVar20, 0);
                            eVar2.f40003e.f39927e.f39881m = eVar2.m0();
                            eVar2.f40005f.f39927e.f39881m = eVar2.D();
                        } else if (i13 == 2 && i12 == 2) {
                            e.b[] bVarArr2 = fVar.f39998b0;
                            e.b bVar21 = bVarArr2[c11];
                            e.b bVar22 = e.b.FIXED;
                            if (bVar21 == bVar22 && bVarArr2[1] == bVar22) {
                                r(eVar2, bVar22, (int) ((eVar2.B * fVar.m0()) + f11), bVar22, (int) ((eVar2.E * fVar.D()) + f11));
                                eVar2.f40003e.f39927e.e(eVar2.m0());
                                eVar2.f40005f.f39927e.e(eVar2.D());
                                eVar2.f39995a = true;
                            }
                        }
                    }
                }
                c10 = c11;
            }
        }
        return c10;
    }

    private int e(androidx.constraintlayout.core.widgets.f fVar, int i10) {
        int size = this.f39868i.size();
        long jMax = 0;
        for (int i11 = 0; i11 < size; i11++) {
            jMax = Math.max(jMax, this.f39868i.get(i11).b(fVar, i10));
        }
        return (int) jMax;
    }

    private void j() {
        ArrayList<p> arrayList = this.f39864e;
        int size = arrayList.size();
        String strM = "digraph {\n";
        int i10 = 0;
        while (i10 < size) {
            p pVar = arrayList.get(i10);
            i10++;
            strM = m(pVar, strM);
        }
        String strA = androidx.camera.core.k.a(strM, "\n}\n");
        System.out.println("content:<<\n" + strA + "\n>>");
    }

    private void k(p pVar, int i10, ArrayList<m> arrayList) {
        for (d dVar : pVar.f39930h.f39879k) {
            if (dVar instanceof f) {
                a((f) dVar, i10, 0, pVar.f39931i, arrayList, null);
            } else if (dVar instanceof p) {
                a(((p) dVar).f39930h, i10, 0, pVar.f39931i, arrayList, null);
            }
        }
        for (d dVar2 : pVar.f39931i.f39879k) {
            if (dVar2 instanceof f) {
                a((f) dVar2, i10, 1, pVar.f39930h, arrayList, null);
            } else if (dVar2 instanceof p) {
                a(((p) dVar2).f39931i, i10, 1, pVar.f39930h, arrayList, null);
            }
        }
        int i11 = i10;
        if (i11 == 1) {
            for (d dVar3 : ((n) pVar).f39905k.f39879k) {
                if (dVar3 instanceof f) {
                    a((f) dVar3, i11, 2, null, arrayList, null);
                }
                i11 = i10;
            }
        }
    }

    private String l(c cVar, String str) {
        int i10 = cVar.f39928f;
        StringBuilder sb2 = new StringBuilder("subgraph cluster_");
        sb2.append(cVar.f39924b.y());
        if (i10 == 0) {
            sb2.append("_h");
        } else {
            sb2.append("_v");
        }
        sb2.append(" {\n");
        ArrayList arrayList = cVar.f39856k;
        int size = arrayList.size();
        String strM = "";
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            p pVar = (p) obj;
            sb2.append(pVar.f39924b.y());
            if (i10 == 0) {
                sb2.append("_HORIZONTAL");
            } else {
                sb2.append("_VERTICAL");
            }
            sb2.append(";\n");
            strM = m(pVar, strM);
        }
        sb2.append("}\n");
        return str + strM + ((Object) sb2);
    }

    private String m(p pVar, String str) {
        boolean z10;
        f fVar = pVar.f39930h;
        f fVar2 = pVar.f39931i;
        StringBuilder sb2 = new StringBuilder(str);
        if (!(pVar instanceof k) && fVar.f39879k.isEmpty() && fVar2.f39879k.isEmpty() && fVar.f39880l.isEmpty() && fVar2.f39880l.isEmpty()) {
            return str;
        }
        sb2.append(t(pVar));
        boolean zQ = q(fVar, fVar2);
        String strN = n(fVar2, zQ, n(fVar, zQ, str));
        boolean z11 = pVar instanceof n;
        if (z11) {
            strN = n(((n) pVar).f39905k, zQ, strN);
        }
        if ((pVar instanceof l) || (((z10 = pVar instanceof c)) && ((c) pVar).f39928f == 0)) {
            e.b bVarH = pVar.f39924b.H();
            if (bVarH == e.b.FIXED || bVarH == e.b.WRAP_CONTENT) {
                if (!fVar.f39880l.isEmpty() && fVar2.f39880l.isEmpty()) {
                    sb2.append("\n");
                    sb2.append(fVar2.d());
                    sb2.append(" -> ");
                    sb2.append(fVar.d());
                    sb2.append("\n");
                } else if (fVar.f39880l.isEmpty() && !fVar2.f39880l.isEmpty()) {
                    sb2.append("\n");
                    sb2.append(fVar.d());
                    sb2.append(" -> ");
                    sb2.append(fVar2.d());
                    sb2.append("\n");
                }
            } else if (bVarH == e.b.MATCH_CONSTRAINT && pVar.f39924b.A() > 0.0f) {
                sb2.append("\n");
                sb2.append(pVar.f39924b.y());
                sb2.append("_HORIZONTAL -> ");
                sb2.append(pVar.f39924b.y());
                sb2.append("_VERTICAL;\n");
            }
        } else if (z11 || (z10 && ((c) pVar).f39928f == 1)) {
            e.b bVarJ0 = pVar.f39924b.j0();
            if (bVarJ0 == e.b.FIXED || bVarJ0 == e.b.WRAP_CONTENT) {
                if (!fVar.f39880l.isEmpty() && fVar2.f39880l.isEmpty()) {
                    sb2.append("\n");
                    sb2.append(fVar2.d());
                    sb2.append(" -> ");
                    sb2.append(fVar.d());
                    sb2.append("\n");
                } else if (fVar.f39880l.isEmpty() && !fVar2.f39880l.isEmpty()) {
                    sb2.append("\n");
                    sb2.append(fVar.d());
                    sb2.append(" -> ");
                    sb2.append(fVar2.d());
                    sb2.append("\n");
                }
            } else if (bVarJ0 == e.b.MATCH_CONSTRAINT && pVar.f39924b.A() > 0.0f) {
                sb2.append("\n");
                sb2.append(pVar.f39924b.y());
                sb2.append("_VERTICAL -> ");
                sb2.append(pVar.f39924b.y());
                sb2.append("_HORIZONTAL;\n");
            }
        }
        return pVar instanceof c ? l((c) pVar, strN) : sb2.toString();
    }

    private String n(f fVar, boolean z10, String str) {
        StringBuilder sb2 = new StringBuilder(str);
        for (f fVar2 : fVar.f39880l) {
            StringBuilder sbA = androidx.camera.core.processing.util.e.a("\n" + fVar.d(), " -> ");
            sbA.append(fVar2.d());
            String string = sbA.toString();
            if (fVar.f39874f > 0 || z10 || (fVar.f39872d instanceof k)) {
                String strA = androidx.camera.core.k.a(string, "[");
                if (fVar.f39874f > 0) {
                    strA = android.support.v4.media.b.a(androidx.camera.core.processing.util.e.a(strA, "label=\""), fVar.f39874f, "\"");
                    if (z10) {
                        strA = androidx.camera.core.k.a(strA, ",");
                    }
                }
                if (z10) {
                    strA = androidx.camera.core.k.a(strA, " style=dashed ");
                }
                if (fVar.f39872d instanceof k) {
                    strA = androidx.camera.core.k.a(strA, " style=bold,color=gray ");
                }
                string = androidx.camera.core.k.a(strA, "]");
            }
            sb2.append(string + "\n");
        }
        return sb2.toString();
    }

    private boolean q(f fVar, f fVar2) {
        Iterator<f> it = fVar.f39880l.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            if (it.next() != fVar2) {
                i10++;
            }
        }
        Iterator<f> it2 = fVar2.f39880l.iterator();
        int i11 = 0;
        while (it2.hasNext()) {
            if (it2.next() != fVar) {
                i11++;
            }
        }
        return i10 > 0 && i11 > 0;
    }

    private void r(androidx.constraintlayout.core.widgets.e eVar, e.b bVar, int i10, e.b bVar2, int i11) {
        b.a aVar = this.f39867h;
        aVar.f39846a = bVar;
        aVar.f39847b = bVar2;
        aVar.f39848c = i10;
        aVar.f39849d = i11;
        this.f39866g.c(eVar, aVar);
        eVar.d2(this.f39867h.f39850e);
        eVar.z1(this.f39867h.f39851f);
        eVar.y1(this.f39867h.f39853h);
        eVar.h1(this.f39867h.f39852g);
    }

    private String t(p pVar) {
        boolean z10 = pVar instanceof n;
        String strY = pVar.f39924b.y();
        StringBuilder sb2 = new StringBuilder(strY);
        e.b bVarH = !z10 ? pVar.f39924b.H() : pVar.f39924b.j0();
        m mVar = pVar.f39925c;
        if (z10) {
            sb2.append("_VERTICAL");
        } else {
            sb2.append("_HORIZONTAL");
        }
        sb2.append(" [shape=none, label=<<TABLE BORDER=\"0\" CELLSPACING=\"0\" CELLPADDING=\"2\">  <TR>");
        if (z10) {
            sb2.append("    <TD ");
            if (pVar.f39930h.f39878j) {
                sb2.append(" BGCOLOR=\"green\"");
            }
            sb2.append(" PORT=\"TOP\" BORDER=\"1\">T</TD>");
        } else {
            sb2.append("    <TD ");
            if (pVar.f39930h.f39878j) {
                sb2.append(" BGCOLOR=\"green\"");
            }
            sb2.append(" PORT=\"LEFT\" BORDER=\"1\">L</TD>");
        }
        sb2.append("    <TD BORDER=\"1\" ");
        boolean z11 = pVar.f39927e.f39878j;
        if (z11 && !pVar.f39924b.f39995a) {
            sb2.append(" BGCOLOR=\"green\" ");
        } else if (z11) {
            sb2.append(" BGCOLOR=\"lightgray\" ");
        } else if (pVar.f39924b.f39995a) {
            sb2.append(" BGCOLOR=\"yellow\" ");
        }
        if (bVarH == e.b.MATCH_CONSTRAINT) {
            sb2.append("style=\"dashed\"");
        }
        sb2.append(">");
        sb2.append(strY);
        if (mVar != null) {
            sb2.append(" [");
            sb2.append(mVar.f39902f + 1);
            sb2.append("/");
            sb2.append(m.f39896k);
            sb2.append("]");
        }
        sb2.append(" </TD>");
        if (z10) {
            sb2.append("    <TD ");
            if (((n) pVar).f39905k.f39878j) {
                sb2.append(" BGCOLOR=\"green\"");
            }
            sb2.append(" PORT=\"BASELINE\" BORDER=\"1\">b</TD>    <TD ");
            if (pVar.f39931i.f39878j) {
                sb2.append(" BGCOLOR=\"green\"");
            }
            sb2.append(" PORT=\"BOTTOM\" BORDER=\"1\">B</TD>");
        } else {
            sb2.append("    <TD ");
            if (pVar.f39931i.f39878j) {
                sb2.append(" BGCOLOR=\"green\"");
            }
            sb2.append(" PORT=\"RIGHT\" BORDER=\"1\">R</TD>");
        }
        sb2.append("  </TR></TABLE>>];\n");
        return sb2.toString();
    }

    public void c() {
        d(this.f39864e);
        this.f39868i.clear();
        m.f39896k = 0;
        k(this.f39860a.f40003e, 0, this.f39868i);
        k(this.f39860a.f40005f, 1, this.f39868i);
        this.f39861b = false;
    }

    public void d(ArrayList<p> arrayList) {
        arrayList.clear();
        this.f39863d.f40003e.f();
        this.f39863d.f40005f.f();
        arrayList.add(this.f39863d.f40003e);
        arrayList.add(this.f39863d.f40005f);
        ArrayList<androidx.constraintlayout.core.widgets.e> arrayList2 = this.f39863d.B1;
        int size = arrayList2.size();
        HashSet hashSet = null;
        int i10 = 0;
        int i11 = 0;
        while (i11 < size) {
            androidx.constraintlayout.core.widgets.e eVar = arrayList2.get(i11);
            i11++;
            androidx.constraintlayout.core.widgets.e eVar2 = eVar;
            if (eVar2 instanceof androidx.constraintlayout.core.widgets.h) {
                arrayList.add(new j(eVar2));
            } else {
                if (eVar2.B0()) {
                    if (eVar2.f39999c == null) {
                        eVar2.f39999c = new c(eVar2, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(eVar2.f39999c);
                } else {
                    arrayList.add(eVar2.f40003e);
                }
                if (eVar2.D0()) {
                    if (eVar2.f40001d == null) {
                        eVar2.f40001d = new c(eVar2, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(eVar2.f40001d);
                } else {
                    arrayList.add(eVar2.f40005f);
                }
                if (eVar2 instanceof androidx.constraintlayout.core.widgets.j) {
                    arrayList.add(new k(eVar2));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        int size2 = arrayList.size();
        int i12 = 0;
        while (i12 < size2) {
            p pVar = arrayList.get(i12);
            i12++;
            pVar.f();
        }
        int size3 = arrayList.size();
        while (i10 < size3) {
            p pVar2 = arrayList.get(i10);
            i10++;
            p pVar3 = pVar2;
            if (pVar3.f39924b != this.f39863d) {
                pVar3.d();
            }
        }
    }

    public void f(e.b bVar, e.b bVar2) {
        if (this.f39861b) {
            c();
            ArrayList<androidx.constraintlayout.core.widgets.e> arrayList = this.f39860a.B1;
            int size = arrayList.size();
            boolean z10 = false;
            int i10 = 0;
            while (i10 < size) {
                androidx.constraintlayout.core.widgets.e eVar = arrayList.get(i10);
                i10++;
                androidx.constraintlayout.core.widgets.e eVar2 = eVar;
                boolean[] zArr = eVar2.f40007g;
                zArr[0] = true;
                zArr[1] = true;
                if (eVar2 instanceof androidx.constraintlayout.core.widgets.a) {
                    z10 = true;
                }
            }
            if (z10) {
                return;
            }
            ArrayList<m> arrayList2 = this.f39868i;
            int size2 = arrayList2.size();
            int i11 = 0;
            while (i11 < size2) {
                m mVar = arrayList2.get(i11);
                i11++;
                m mVar2 = mVar;
                e.b bVar3 = e.b.WRAP_CONTENT;
                mVar2.d(bVar == bVar3, bVar2 == bVar3);
            }
        }
    }

    public boolean g(boolean z10) {
        boolean z11;
        boolean z12 = false;
        if (this.f39861b || this.f39862c) {
            ArrayList<androidx.constraintlayout.core.widgets.e> arrayList = this.f39860a.B1;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                androidx.constraintlayout.core.widgets.e eVar = arrayList.get(i10);
                i10++;
                androidx.constraintlayout.core.widgets.e eVar2 = eVar;
                eVar2.q();
                eVar2.f39995a = false;
                eVar2.f40003e.n();
                eVar2.f40005f.n();
            }
            this.f39860a.q();
            androidx.constraintlayout.core.widgets.f fVar = this.f39860a;
            fVar.f39995a = false;
            fVar.f40003e.n();
            this.f39860a.f40005f.n();
            this.f39862c = false;
        }
        b(this.f39863d);
        this.f39860a.g2(0);
        this.f39860a.h2(0);
        e.b bVarZ = this.f39860a.z(0);
        e.b bVarZ2 = this.f39860a.z(1);
        if (this.f39861b) {
            c();
        }
        int iO0 = this.f39860a.o0();
        int iP0 = this.f39860a.p0();
        this.f39860a.f40003e.f39930h.e(iO0);
        this.f39860a.f40005f.f39930h.e(iP0);
        s();
        e.b bVar = e.b.WRAP_CONTENT;
        if (bVarZ == bVar || bVarZ2 == bVar) {
            if (z10) {
                ArrayList<p> arrayList2 = this.f39864e;
                int size2 = arrayList2.size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size2) {
                        break;
                    }
                    p pVar = arrayList2.get(i11);
                    i11++;
                    if (!pVar.p()) {
                        z10 = false;
                        break;
                    }
                }
            }
            if (z10 && bVarZ == e.b.WRAP_CONTENT) {
                this.f39860a.E1(e.b.FIXED);
                androidx.constraintlayout.core.widgets.f fVar2 = this.f39860a;
                fVar2.d2(e(fVar2, 0));
                androidx.constraintlayout.core.widgets.f fVar3 = this.f39860a;
                fVar3.f40003e.f39927e.e(fVar3.m0());
            }
            if (z10 && bVarZ2 == e.b.WRAP_CONTENT) {
                this.f39860a.Z1(e.b.FIXED);
                androidx.constraintlayout.core.widgets.f fVar4 = this.f39860a;
                fVar4.z1(e(fVar4, 1));
                androidx.constraintlayout.core.widgets.f fVar5 = this.f39860a;
                fVar5.f40005f.f39927e.e(fVar5.D());
            }
        }
        androidx.constraintlayout.core.widgets.f fVar6 = this.f39860a;
        e.b bVar2 = fVar6.f39998b0[0];
        e.b bVar3 = e.b.FIXED;
        if (bVar2 == bVar3 || bVar2 == e.b.MATCH_PARENT) {
            int iM0 = fVar6.m0() + iO0;
            this.f39860a.f40003e.f39931i.e(iM0);
            this.f39860a.f40003e.f39927e.e(iM0 - iO0);
            s();
            androidx.constraintlayout.core.widgets.f fVar7 = this.f39860a;
            e.b bVar4 = fVar7.f39998b0[1];
            if (bVar4 == bVar3 || bVar4 == e.b.MATCH_PARENT) {
                int iD = fVar7.D() + iP0;
                this.f39860a.f40005f.f39931i.e(iD);
                this.f39860a.f40005f.f39927e.e(iD - iP0);
            }
            s();
            z11 = true;
        } else {
            z11 = false;
        }
        ArrayList<p> arrayList3 = this.f39864e;
        int size3 = arrayList3.size();
        int i12 = 0;
        while (i12 < size3) {
            p pVar2 = arrayList3.get(i12);
            i12++;
            p pVar3 = pVar2;
            if (pVar3.f39924b != this.f39860a || pVar3.f39929g) {
                pVar3.e();
            }
        }
        ArrayList<p> arrayList4 = this.f39864e;
        int size4 = arrayList4.size();
        int i13 = 0;
        while (true) {
            if (i13 >= size4) {
                z12 = true;
                break;
            }
            p pVar4 = arrayList4.get(i13);
            i13++;
            p pVar5 = pVar4;
            if (z11 || pVar5.f39924b != this.f39860a) {
                if (!pVar5.f39930h.f39878j || ((!pVar5.f39931i.f39878j && !(pVar5 instanceof j)) || (!pVar5.f39927e.f39878j && !(pVar5 instanceof c) && !(pVar5 instanceof j)))) {
                    break;
                }
            }
        }
        this.f39860a.E1(bVarZ);
        this.f39860a.Z1(bVarZ2);
        return z12;
    }

    public boolean h(boolean z10) {
        if (this.f39861b) {
            ArrayList<androidx.constraintlayout.core.widgets.e> arrayList = this.f39860a.B1;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                androidx.constraintlayout.core.widgets.e eVar = arrayList.get(i10);
                i10++;
                androidx.constraintlayout.core.widgets.e eVar2 = eVar;
                eVar2.q();
                eVar2.f39995a = false;
                l lVar = eVar2.f40003e;
                lVar.f39927e.f39878j = false;
                lVar.f39929g = false;
                lVar.n();
                n nVar = eVar2.f40005f;
                nVar.f39927e.f39878j = false;
                nVar.f39929g = false;
                nVar.n();
            }
            this.f39860a.q();
            androidx.constraintlayout.core.widgets.f fVar = this.f39860a;
            fVar.f39995a = false;
            l lVar2 = fVar.f40003e;
            lVar2.f39927e.f39878j = false;
            lVar2.f39929g = false;
            lVar2.n();
            n nVar2 = this.f39860a.f40005f;
            nVar2.f39927e.f39878j = false;
            nVar2.f39929g = false;
            nVar2.n();
            c();
        }
        b(this.f39863d);
        this.f39860a.g2(0);
        this.f39860a.h2(0);
        this.f39860a.f40003e.f39930h.e(0);
        this.f39860a.f40005f.f39930h.e(0);
        return true;
    }

    public boolean i(boolean z10, int i10) {
        boolean z11;
        e.b bVar;
        boolean z12 = false;
        e.b bVarZ = this.f39860a.z(0);
        e.b bVarZ2 = this.f39860a.z(1);
        int iO0 = this.f39860a.o0();
        int iP0 = this.f39860a.p0();
        if (z10 && (bVarZ == (bVar = e.b.WRAP_CONTENT) || bVarZ2 == bVar)) {
            ArrayList<p> arrayList = this.f39864e;
            int size = arrayList.size();
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    break;
                }
                p pVar = arrayList.get(i11);
                i11++;
                p pVar2 = pVar;
                if (pVar2.f39928f == i10 && !pVar2.p()) {
                    z10 = false;
                    break;
                }
            }
            if (i10 == 0) {
                if (z10 && bVarZ == e.b.WRAP_CONTENT) {
                    this.f39860a.E1(e.b.FIXED);
                    androidx.constraintlayout.core.widgets.f fVar = this.f39860a;
                    fVar.d2(e(fVar, 0));
                    androidx.constraintlayout.core.widgets.f fVar2 = this.f39860a;
                    fVar2.f40003e.f39927e.e(fVar2.m0());
                }
            } else if (z10 && bVarZ2 == e.b.WRAP_CONTENT) {
                this.f39860a.Z1(e.b.FIXED);
                androidx.constraintlayout.core.widgets.f fVar3 = this.f39860a;
                fVar3.z1(e(fVar3, 1));
                androidx.constraintlayout.core.widgets.f fVar4 = this.f39860a;
                fVar4.f40005f.f39927e.e(fVar4.D());
            }
        }
        if (i10 == 0) {
            androidx.constraintlayout.core.widgets.f fVar5 = this.f39860a;
            e.b bVar2 = fVar5.f39998b0[0];
            if (bVar2 == e.b.FIXED || bVar2 == e.b.MATCH_PARENT) {
                int iM0 = fVar5.m0() + iO0;
                this.f39860a.f40003e.f39931i.e(iM0);
                this.f39860a.f40003e.f39927e.e(iM0 - iO0);
                z11 = true;
            }
            z11 = false;
        } else {
            androidx.constraintlayout.core.widgets.f fVar6 = this.f39860a;
            e.b bVar3 = fVar6.f39998b0[1];
            if (bVar3 == e.b.FIXED || bVar3 == e.b.MATCH_PARENT) {
                int iD = fVar6.D() + iP0;
                this.f39860a.f40005f.f39931i.e(iD);
                this.f39860a.f40005f.f39927e.e(iD - iP0);
                z11 = true;
            }
            z11 = false;
        }
        s();
        ArrayList<p> arrayList2 = this.f39864e;
        int size2 = arrayList2.size();
        int i12 = 0;
        while (i12 < size2) {
            p pVar3 = arrayList2.get(i12);
            i12++;
            p pVar4 = pVar3;
            if (pVar4.f39928f == i10 && (pVar4.f39924b != this.f39860a || pVar4.f39929g)) {
                pVar4.e();
            }
        }
        ArrayList<p> arrayList3 = this.f39864e;
        int size3 = arrayList3.size();
        int i13 = 0;
        while (true) {
            if (i13 >= size3) {
                z12 = true;
                break;
            }
            p pVar5 = arrayList3.get(i13);
            i13++;
            p pVar6 = pVar5;
            if (pVar6.f39928f == i10 && (z11 || pVar6.f39924b != this.f39860a)) {
                if (!pVar6.f39930h.f39878j || !pVar6.f39931i.f39878j || (!(pVar6 instanceof c) && !pVar6.f39927e.f39878j)) {
                    break;
                }
            }
        }
        this.f39860a.E1(bVarZ);
        this.f39860a.Z1(bVarZ2);
        return z12;
    }

    public void o() {
        this.f39861b = true;
    }

    public void p() {
        this.f39862c = true;
    }

    public void s() {
        g gVar;
        ArrayList<androidx.constraintlayout.core.widgets.e> arrayList = this.f39860a.B1;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            androidx.constraintlayout.core.widgets.e eVar = arrayList.get(i10);
            i10++;
            androidx.constraintlayout.core.widgets.e eVar2 = eVar;
            if (!eVar2.f39995a) {
                e.b[] bVarArr = eVar2.f39998b0;
                e.b bVar = bVarArr[0];
                e.b bVar2 = bVarArr[1];
                int i11 = eVar2.f40039w;
                int i12 = eVar2.f40041x;
                e.b bVar3 = e.b.WRAP_CONTENT;
                boolean z10 = bVar == bVar3 || (bVar == e.b.MATCH_CONSTRAINT && i11 == 1);
                boolean z11 = bVar2 == bVar3 || (bVar2 == e.b.MATCH_CONSTRAINT && i12 == 1);
                g gVar2 = eVar2.f40003e.f39927e;
                boolean z12 = gVar2.f39878j;
                g gVar3 = eVar2.f40005f.f39927e;
                boolean z13 = gVar3.f39878j;
                if (z12 && z13) {
                    e.b bVar4 = e.b.FIXED;
                    r(eVar2, bVar4, gVar2.f39875g, bVar4, gVar3.f39875g);
                    eVar2.f39995a = true;
                } else if (z12 && z11) {
                    r(eVar2, e.b.FIXED, gVar2.f39875g, bVar3, gVar3.f39875g);
                    if (bVar2 == e.b.MATCH_CONSTRAINT) {
                        eVar2.f40005f.f39927e.f39881m = eVar2.D();
                    } else {
                        eVar2.f40005f.f39927e.e(eVar2.D());
                        eVar2.f39995a = true;
                    }
                } else if (z13 && z10) {
                    r(eVar2, bVar3, gVar2.f39875g, e.b.FIXED, gVar3.f39875g);
                    if (bVar == e.b.MATCH_CONSTRAINT) {
                        eVar2.f40003e.f39927e.f39881m = eVar2.m0();
                    } else {
                        eVar2.f40003e.f39927e.e(eVar2.m0());
                        eVar2.f39995a = true;
                    }
                }
                if (eVar2.f39995a && (gVar = eVar2.f40005f.f39906l) != null) {
                    gVar.e(eVar2.t());
                }
            }
        }
    }

    public void u(b.InterfaceC0316b interfaceC0316b) {
        this.f39866g = interfaceC0316b;
    }
}