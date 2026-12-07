package org.jsoup.parser;

import java.util.ArrayList;
import java.util.Iterator;
import org.jsoup.nodes.a0;
import org.jsoup.nodes.f;
import org.jsoup.parser.j0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: HtmlTreeBuilderState.java */
/* JADX INFO: loaded from: classes7.dex */
abstract class n {
    public static final n Initial = new k("Initial", 0);
    public static final n BeforeHtml = new n("BeforeHtml", 1) { // from class: org.jsoup.parser.n.r
        private boolean j(j0 j0Var, org.jsoup.parser.m mVar) {
            mVar.v("html");
            mVar.k1(n.BeforeHead);
            return mVar.t(j0Var);
        }

        @Override // org.jsoup.parser.n
        boolean i(j0 j0Var, org.jsoup.parser.m mVar) {
            if (j0Var.l()) {
                mVar.P(this);
                return false;
            }
            if (j0Var.k()) {
                mVar.o0((j0.d) j0Var);
                return true;
            }
            if (n.g(j0Var)) {
                mVar.m0((j0.c) j0Var);
                return true;
            }
            if (j0Var.o()) {
                j0.h hVar = (j0.h) j0Var;
                if (hVar.J().equals("html")) {
                    mVar.p0(hVar);
                    mVar.k1(n.BeforeHead);
                    return true;
                }
            }
            if (j0Var.n() && org.jsoup.internal.w.g(((j0.g) j0Var).J(), z.f117066e)) {
                return j(j0Var, mVar);
            }
            if (!j0Var.n()) {
                return j(j0Var, mVar);
            }
            mVar.P(this);
            return false;
        }
    };
    public static final n BeforeHead = new n("BeforeHead", 2) { // from class: org.jsoup.parser.n.s
        @Override // org.jsoup.parser.n
        boolean i(j0 j0Var, org.jsoup.parser.m mVar) {
            if (n.g(j0Var)) {
                mVar.m0((j0.c) j0Var);
                return true;
            }
            if (j0Var.k()) {
                mVar.o0((j0.d) j0Var);
                return true;
            }
            if (j0Var.l()) {
                mVar.P(this);
                return false;
            }
            if (j0Var.o() && ((j0.h) j0Var).J().equals("html")) {
                return n.InBody.i(j0Var, mVar);
            }
            if (j0Var.o()) {
                j0.h hVar = (j0.h) j0Var;
                if (hVar.J().equals("head")) {
                    mVar.h1(mVar.p0(hVar));
                    mVar.k1(n.InHead);
                    return true;
                }
            }
            if (j0Var.n() && org.jsoup.internal.w.g(((j0.g) j0Var).J(), z.f117066e)) {
                mVar.v("head");
                return mVar.t(j0Var);
            }
            if (j0Var.n()) {
                mVar.P(this);
                return false;
            }
            mVar.v("head");
            return mVar.t(j0Var);
        }
    };
    public static final n InHead = new n("InHead", 3) { // from class: org.jsoup.parser.n.t
        private boolean j(j0 j0Var, p0 p0Var) {
            p0Var.u("head");
            return p0Var.t(j0Var);
        }

        @Override // org.jsoup.parser.n
        boolean i(j0 j0Var, org.jsoup.parser.m mVar) {
            if (n.g(j0Var)) {
                mVar.m0((j0.c) j0Var);
                return true;
            }
            int i10 = q.f117061a[j0Var.f116991a.ordinal()];
            if (i10 == 1) {
                mVar.o0((j0.d) j0Var);
                return true;
            }
            if (i10 == 2) {
                mVar.P(this);
                return false;
            }
            if (i10 != 3) {
                if (i10 != 4) {
                    return j(j0Var, mVar);
                }
                String strJ = ((j0.g) j0Var).J();
                if (strJ.equals("head")) {
                    mVar.s();
                    mVar.k1(n.AfterHead);
                    return true;
                }
                if (org.jsoup.internal.w.g(strJ, z.f117064c)) {
                    return j(j0Var, mVar);
                }
                if (!strJ.equals("template")) {
                    mVar.P(this);
                    return false;
                }
                if (!mVar.H0(strJ)) {
                    mVar.P(this);
                    return true;
                }
                mVar.U(true);
                if (!mVar.d(strJ)) {
                    mVar.P(this);
                }
                mVar.M0(strJ);
                mVar.G();
                mVar.P0();
                mVar.d1();
                return true;
            }
            j0.h hVar = (j0.h) j0Var;
            String strJ2 = hVar.J();
            if (strJ2.equals("html")) {
                return n.InBody.i(j0Var, mVar);
            }
            if (org.jsoup.internal.w.g(strJ2, z.f117062a)) {
                org.jsoup.nodes.o oVarQ0 = mVar.q0(hVar);
                if (strJ2.equals("base") && oVarQ0.e0("href")) {
                    mVar.F0(oVarQ0);
                }
                return true;
            }
            if (strJ2.equals("meta")) {
                mVar.q0(hVar);
                return true;
            }
            if (strJ2.equals("title")) {
                n.b(hVar, mVar, mVar.B(hVar).w());
                return true;
            }
            if (org.jsoup.internal.w.g(strJ2, z.f117063b)) {
                n.b(hVar, mVar, mVar.B(hVar).w());
                return true;
            }
            if (strJ2.equals("noscript")) {
                mVar.p0(hVar);
                mVar.k1(n.InHeadNoscript);
                return true;
            }
            if (strJ2.equals("script")) {
                mVar.f117121c.y(o0.ScriptData);
                mVar.E0();
                mVar.k1(n.Text);
                mVar.p0(hVar);
                return true;
            }
            if (strJ2.equals("head")) {
                mVar.P(this);
                return false;
            }
            if (!strJ2.equals("template")) {
                return j(j0Var, mVar);
            }
            mVar.p0(hVar);
            mVar.u0();
            mVar.Q(false);
            n nVar = n.InTemplate;
            mVar.k1(nVar);
            mVar.T0(nVar);
            return true;
        }
    };
    public static final n InHeadNoscript = new n("InHeadNoscript", 4) { // from class: org.jsoup.parser.n.u
        private boolean j(j0 j0Var, org.jsoup.parser.m mVar) {
            mVar.P(this);
            j0.c cVar = new j0.c();
            cVar.f116994e.g(j0Var.toString());
            mVar.m0(cVar);
            return true;
        }

        @Override // org.jsoup.parser.n
        boolean i(j0 j0Var, org.jsoup.parser.m mVar) {
            if (j0Var.l()) {
                mVar.P(this);
                return true;
            }
            if (j0Var.o() && ((j0.h) j0Var).J().equals("html")) {
                return mVar.R0(j0Var, n.InBody);
            }
            if (j0Var.n() && ((j0.g) j0Var).J().equals("noscript")) {
                mVar.s();
                mVar.k1(n.InHead);
                return true;
            }
            if (n.g(j0Var) || j0Var.k() || (j0Var.o() && org.jsoup.internal.w.g(((j0.h) j0Var).J(), z.f117067f))) {
                return mVar.R0(j0Var, n.InHead);
            }
            if (j0Var.n() && ((j0.g) j0Var).J().equals("br")) {
                j(j0Var, mVar);
                return true;
            }
            if ((j0Var.o() && org.jsoup.internal.w.g(((j0.h) j0Var).J(), z.I)) || j0Var.n()) {
                mVar.P(this);
                return false;
            }
            j(j0Var, mVar);
            return true;
        }
    };
    public static final n AfterHead = new n("AfterHead", 5) { // from class: org.jsoup.parser.n.v
        private boolean j(j0 j0Var, org.jsoup.parser.m mVar) {
            mVar.v("body");
            mVar.Q(true);
            return mVar.t(j0Var);
        }

        @Override // org.jsoup.parser.n
        boolean i(j0 j0Var, org.jsoup.parser.m mVar) {
            if (n.g(j0Var)) {
                mVar.m0((j0.c) j0Var);
                return true;
            }
            if (j0Var.k()) {
                mVar.o0((j0.d) j0Var);
                return true;
            }
            if (j0Var.l()) {
                mVar.P(this);
                return true;
            }
            if (!j0Var.o()) {
                if (!j0Var.n()) {
                    j(j0Var, mVar);
                    return true;
                }
                String strJ = ((j0.g) j0Var).J();
                if (org.jsoup.internal.w.g(strJ, z.f117065d)) {
                    j(j0Var, mVar);
                    return true;
                }
                if (strJ.equals("template")) {
                    mVar.R0(j0Var, n.InHead);
                    return true;
                }
                mVar.P(this);
                return false;
            }
            j0.h hVar = (j0.h) j0Var;
            String strJ2 = hVar.J();
            if (strJ2.equals("html")) {
                return mVar.R0(j0Var, n.InBody);
            }
            if (strJ2.equals("body")) {
                mVar.p0(hVar);
                mVar.Q(false);
                mVar.k1(n.InBody);
                return true;
            }
            if (strJ2.equals("frameset")) {
                mVar.p0(hVar);
                mVar.k1(n.InFrameset);
                return true;
            }
            if (!org.jsoup.internal.w.g(strJ2, z.f117068g)) {
                if (strJ2.equals("head")) {
                    mVar.P(this);
                    return false;
                }
                j(j0Var, mVar);
                return true;
            }
            mVar.P(this);
            org.jsoup.nodes.o oVarA0 = mVar.a0();
            mVar.x(oVarA0);
            mVar.R0(j0Var, n.InHead);
            mVar.X0(oVarA0);
            return true;
        }
    };
    public static final n InBody = new n("InBody", 6) { // from class: org.jsoup.parser.n.w
        private static final int MaxStackScan = 24;

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        private boolean k(j0 j0Var, org.jsoup.parser.m mVar) {
            j0Var.getClass();
            j0.g gVar = (j0.g) j0Var;
            String strJ = gVar.J();
            strJ.getClass();
            byte b10 = -1;
            switch (strJ.hashCode()) {
                case -1321546630:
                    if (strJ.equals("template")) {
                        b10 = 0;
                    }
                    break;
                case org.objectweb.asm.w.Y1 /* 112 */:
                    if (strJ.equals("p")) {
                        b10 = 1;
                    }
                    break;
                case 3152:
                    if (strJ.equals("br")) {
                        b10 = 2;
                    }
                    break;
                case 3200:
                    if (strJ.equals("dd")) {
                        b10 = 3;
                    }
                    break;
                case 3216:
                    if (strJ.equals("dt")) {
                        b10 = 4;
                    }
                    break;
                case 3273:
                    if (strJ.equals("h1")) {
                        b10 = 5;
                    }
                    break;
                case 3274:
                    if (strJ.equals("h2")) {
                        b10 = 6;
                    }
                    break;
                case 3275:
                    if (strJ.equals("h3")) {
                        b10 = 7;
                    }
                    break;
                case 3276:
                    if (strJ.equals("h4")) {
                        b10 = 8;
                    }
                    break;
                case 3277:
                    if (strJ.equals("h5")) {
                        b10 = 9;
                    }
                    break;
                case 3278:
                    if (strJ.equals("h6")) {
                        b10 = 10;
                    }
                    break;
                case 3453:
                    if (strJ.equals("li")) {
                        b10 = com.google.common.base.c.f81822m;
                    }
                    break;
                case 3029410:
                    if (strJ.equals("body")) {
                        b10 = com.google.common.base.c.f81823n;
                    }
                    break;
                case 3148996:
                    if (strJ.equals("form")) {
                        b10 = 13;
                    }
                    break;
                case 3213227:
                    if (strJ.equals("html")) {
                        b10 = com.google.common.base.c.f81825p;
                    }
                    break;
                case 3536714:
                    if (strJ.equals("span")) {
                        b10 = com.google.common.base.c.f81826q;
                    }
                    break;
                case 1869063452:
                    if (strJ.equals("sarcasm")) {
                        b10 = com.google.common.base.c.f81827r;
                    }
                    break;
            }
            switch (b10) {
                case 0:
                    mVar.R0(j0Var, n.InHead);
                    return true;
                case 1:
                    if (!mVar.d0(strJ)) {
                        mVar.P(this);
                        mVar.v(strJ);
                        return mVar.t(gVar);
                    }
                    mVar.T(strJ);
                    if (!mVar.d(strJ)) {
                        mVar.P(this);
                    }
                    mVar.M0(strJ);
                    return true;
                case 2:
                    mVar.P(this);
                    mVar.v("br");
                    return false;
                case 3:
                case 4:
                    if (!mVar.f0(strJ)) {
                        mVar.P(this);
                        return false;
                    }
                    mVar.T(strJ);
                    if (!mVar.d(strJ)) {
                        mVar.P(this);
                    }
                    mVar.M0(strJ);
                    return true;
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                    String[] strArr = z.f117070i;
                    if (!mVar.h0(strArr)) {
                        mVar.P(this);
                        return false;
                    }
                    mVar.T(strJ);
                    if (!mVar.d(strJ)) {
                        mVar.P(this);
                    }
                    mVar.N0(strArr);
                    return true;
                case 11:
                    if (!mVar.e0(strJ)) {
                        mVar.P(this);
                        return false;
                    }
                    mVar.T(strJ);
                    if (!mVar.d(strJ)) {
                        mVar.P(this);
                    }
                    mVar.M0(strJ);
                    return true;
                case 12:
                    if (!mVar.f0("body")) {
                        mVar.P(this);
                        return false;
                    }
                    if (mVar.K0(z.f117078q)) {
                        mVar.P(this);
                    }
                    mVar.C(mVar.Z("body"), false);
                    mVar.k1(n.AfterBody);
                    return true;
                case 13:
                    if (!mVar.H0("template")) {
                        org.jsoup.nodes.t tVarY = mVar.Y();
                        mVar.f1(null);
                        if (tVarY == null || !mVar.f0(strJ)) {
                            mVar.P(this);
                            return false;
                        }
                        mVar.S();
                        if (!mVar.d(strJ)) {
                            mVar.P(this);
                        }
                        mVar.X0(tVarY);
                    } else {
                        if (!mVar.f0(strJ)) {
                            mVar.P(this);
                            return false;
                        }
                        mVar.S();
                        if (!mVar.d(strJ)) {
                            mVar.P(this);
                        }
                        mVar.M0(strJ);
                    }
                    return true;
                case 14:
                    if (!mVar.H0("body")) {
                        mVar.P(this);
                        return false;
                    }
                    if (mVar.K0(z.f117078q)) {
                        mVar.P(this);
                    }
                    mVar.k1(n.AfterBody);
                    return mVar.t(j0Var);
                case 15:
                case 16:
                    return j(j0Var, mVar);
                default:
                    if (org.jsoup.internal.w.g(strJ, z.f117079r)) {
                        return l(j0Var, mVar);
                    }
                    if (org.jsoup.internal.w.g(strJ, z.f117077p)) {
                        if (!mVar.f0(strJ)) {
                            mVar.P(this);
                            return false;
                        }
                        mVar.S();
                        if (!mVar.d(strJ)) {
                            mVar.P(this);
                        }
                        mVar.M0(strJ);
                    } else {
                        if (!org.jsoup.internal.w.g(strJ, z.f117073l)) {
                            return j(j0Var, mVar);
                        }
                        if (!mVar.f0("name")) {
                            if (!mVar.f0(strJ)) {
                                mVar.P(this);
                                return false;
                            }
                            mVar.S();
                            if (!mVar.d(strJ)) {
                                mVar.P(this);
                            }
                            mVar.M0(strJ);
                            mVar.G();
                        }
                    }
                    return true;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v0 */
        /* JADX WARN: Type inference failed for: r11v1, types: [int] */
        /* JADX WARN: Type inference failed for: r11v2, types: [int] */
        /* JADX WARN: Type inference failed for: r19v0, types: [org.jsoup.parser.m, org.jsoup.parser.p0] */
        /* JADX WARN: Type inference failed for: r4v0 */
        /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r4v2 */
        /* JADX WARN: Type inference failed for: r4v3 */
        /* JADX WARN: Type inference failed for: r4v6 */
        /* JADX WARN: Type inference failed for: r4v9 */
        private boolean l(j0 j0Var, org.jsoup.parser.m mVar) {
            org.jsoup.nodes.b bVar;
            org.jsoup.nodes.o oVar;
            org.jsoup.nodes.o oVar2;
            j0Var.getClass();
            String str = ((j0.g) j0Var).f117005f;
            ?? r42 = 1;
            if (mVar.c().w0().equals(str) && !mVar.z0(mVar.c())) {
                mVar.s();
                return true;
            }
            boolean z10 = false;
            int i10 = 0;
            while (i10 < 8) {
                i10++;
                int size = mVar.f117047t.size() - r42;
                while (true) {
                    bVar = null;
                    if (size < 0 || (oVar = mVar.f117047t.get(size)) == null) {
                        break;
                    }
                    if (oVar.w0().equals(str)) {
                        break;
                    }
                    size--;
                }
                oVar = null;
                if (oVar == null) {
                    return j(j0Var, mVar);
                }
                if (!mVar.J0(oVar)) {
                    mVar.P(this);
                    mVar.W0(oVar);
                    return r42;
                }
                if (!mVar.f0(oVar.w0())) {
                    mVar.P(this);
                    return z10;
                }
                if (mVar.c() != oVar) {
                    mVar.P(this);
                }
                ArrayList<org.jsoup.nodes.o> arrayListC0 = mVar.c0();
                int iLastIndexOf = arrayListC0.lastIndexOf(oVar);
                if (iLastIndexOf == -1) {
                    oVar2 = null;
                    break;
                }
                do {
                    iLastIndexOf++;
                    if (iLastIndexOf >= arrayListC0.size()) {
                        oVar2 = null;
                        break;
                    }
                    oVar2 = arrayListC0.get(iLastIndexOf);
                } while (!org.jsoup.parser.m.C0(oVar2));
                if (oVar2 == null) {
                    while (mVar.c() != oVar) {
                        mVar.s();
                    }
                    mVar.s();
                    mVar.W0(oVar);
                    return r42;
                }
                org.jsoup.nodes.o oVarD = mVar.D(oVar);
                if (oVarD == null) {
                    mVar.P(this);
                    return r42;
                }
                int iQ0 = mVar.Q0(oVar);
                ?? r11 = z10;
                org.jsoup.nodes.o oVarH3 = oVar2;
                org.jsoup.nodes.o oVar3 = oVarH3;
                while (true) {
                    r11 += r42 == true ? 1 : 0;
                    oVarH3 = !mVar.J0(oVarH3) ? oVarH3.h3() : mVar.D(oVarH3);
                    if (oVarH3 != null) {
                        if (oVarH3 == oVar) {
                            break;
                        }
                        if (r11 > 3 && mVar.z0(oVarH3)) {
                            mVar.W0(oVarH3);
                            break;
                        }
                        if (mVar.z0(oVarH3)) {
                            String strR0 = oVarH3.r0();
                            String strW0 = oVarH3.w0();
                            boolean z11 = r42 == true ? 1 : 0;
                            bVar = null;
                            org.jsoup.nodes.o oVar4 = new org.jsoup.nodes.o(mVar.A(strR0, strW0, mVar.f(), org.jsoup.parser.q.f117133d), mVar.W(), null);
                            mVar.Z0(oVarH3, oVar4);
                            mVar.b1(oVarH3, oVar4);
                            if (oVar3 == oVar2) {
                                iQ0 = mVar.Q0(oVar4) + 1;
                            }
                            oVar4.o1(oVar3);
                            oVarH3 = oVar4;
                            oVar3 = oVarH3;
                            r42 = z11 ? 1 : 0;
                            z10 = false;
                        } else {
                            mVar.X0(oVarH3);
                        }
                    } else {
                        mVar.P(this);
                        break;
                    }
                }
                oVarD.o1(oVar3);
                org.jsoup.nodes.o oVar5 = new org.jsoup.nodes.o(oVar.W3(), mVar.W(), bVar);
                oVar5.n().i(oVar.n());
                Iterator it = oVar2.B().iterator();
                while (it.hasNext()) {
                    oVar5.o1((org.jsoup.nodes.v) it.next());
                }
                oVar2.o1(oVar5);
                mVar.W0(oVar);
                mVar.U0(oVar5, iQ0);
                mVar.X0(oVar);
                mVar.v0(oVar2, oVar5);
                r42 = r42;
            }
            return r42;
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Removed duplicated region for block: B:5:0x003c A[PHI: r20
          0x003c: PHI (r20v57 java.lang.String) = 
          (r20v1 java.lang.String)
          (r20v2 java.lang.String)
          (r20v3 java.lang.String)
          (r20v4 java.lang.String)
          (r20v5 java.lang.String)
          (r20v6 java.lang.String)
          (r20v7 java.lang.String)
          (r20v8 java.lang.String)
          (r20v9 java.lang.String)
          (r20v10 java.lang.String)
          (r20v11 java.lang.String)
          (r20v12 java.lang.String)
          (r20v13 java.lang.String)
          (r20v14 java.lang.String)
          (r20v15 java.lang.String)
          (r20v16 java.lang.String)
          (r20v17 java.lang.String)
          (r20v18 java.lang.String)
          (r20v19 java.lang.String)
          (r20v20 java.lang.String)
          (r20v21 java.lang.String)
          (r20v22 java.lang.String)
          (r20v23 java.lang.String)
          (r20v24 java.lang.String)
          (r20v25 java.lang.String)
          (r20v26 java.lang.String)
          (r20v27 java.lang.String)
          (r20v28 java.lang.String)
          (r20v29 java.lang.String)
          (r20v30 java.lang.String)
          (r20v31 java.lang.String)
          (r20v32 java.lang.String)
          (r20v33 java.lang.String)
          (r20v34 java.lang.String)
          (r20v35 java.lang.String)
          (r20v36 java.lang.String)
          (r20v37 java.lang.String)
          (r20v38 java.lang.String)
          (r20v39 java.lang.String)
          (r20v40 java.lang.String)
          (r20v41 java.lang.String)
          (r20v42 java.lang.String)
          (r20v43 java.lang.String)
          (r20v44 java.lang.String)
          (r20v45 java.lang.String)
          (r20v46 java.lang.String)
          (r20v47 java.lang.String)
          (r20v48 java.lang.String)
          (r20v49 java.lang.String)
          (r20v50 java.lang.String)
          (r20v51 java.lang.String)
          (r20v52 java.lang.String)
          (r20v53 java.lang.String)
          (r20v54 java.lang.String)
          (r20v55 java.lang.String)
          (r20v58 java.lang.String)
         binds: [B:223:0x0384, B:219:0x0376, B:215:0x036b, B:211:0x035e, B:207:0x0351, B:203:0x0346, B:199:0x0339, B:195:0x032a, B:191:0x031a, B:187:0x030a, B:183:0x02fa, B:179:0x02ec, B:175:0x02dc, B:171:0x02cc, B:167:0x02bc, B:163:0x02ac, B:159:0x029c, B:155:0x028c, B:151:0x027c, B:147:0x026c, B:143:0x025c, B:139:0x024c, B:135:0x023c, B:131:0x022c, B:127:0x021c, B:123:0x020c, B:119:0x01fc, B:115:0x01ee, B:111:0x01de, B:107:0x01ce, B:103:0x01be, B:99:0x01ae, B:95:0x019e, B:91:0x0190, B:87:0x0180, B:83:0x0172, B:79:0x0164, B:75:0x0154, B:71:0x0144, B:67:0x0134, B:63:0x0126, B:59:0x0116, B:55:0x0106, B:51:0x00f6, B:47:0x00e6, B:43:0x00d6, B:39:0x00c8, B:35:0x00b8, B:31:0x00a8, B:27:0x0098, B:23:0x0088, B:19:0x0078, B:15:0x0068, B:11:0x0058, B:7:0x0048, B:4:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private boolean m(j0 j0Var, org.jsoup.parser.m mVar) {
            String str;
            byte b10;
            j0Var.getClass();
            j0.h hVar = (j0.h) j0Var;
            String strJ = hVar.J();
            strJ.getClass();
            switch (strJ.hashCode()) {
                case -1644953643:
                    str = "template";
                    b10 = !strJ.equals("frameset") ? (byte) -1 : (byte) 0;
                    break;
                case -1377687758:
                    str = "template";
                    if (strJ.equals("button")) {
                        b10 = 1;
                        break;
                    }
                    break;
                case -1191214428:
                    str = "template";
                    if (strJ.equals("iframe")) {
                        b10 = 2;
                        break;
                    }
                    break;
                case -1134665583:
                    str = "template";
                    if (strJ.equals("keygen")) {
                        b10 = 3;
                        break;
                    }
                    break;
                case -1010136971:
                    str = "template";
                    if (strJ.equals("option")) {
                        b10 = 4;
                        break;
                    }
                    break;
                case -1003243718:
                    str = "template";
                    if (strJ.equals("textarea")) {
                        b10 = 5;
                        break;
                    }
                    break;
                case -906021636:
                    str = "template";
                    if (strJ.equals("select")) {
                        b10 = 6;
                        break;
                    }
                    break;
                case -891985998:
                    str = "template";
                    if (strJ.equals("strike")) {
                        b10 = 7;
                        break;
                    }
                    break;
                case -891980137:
                    str = "template";
                    if (strJ.equals("strong")) {
                        b10 = 8;
                        break;
                    }
                    break;
                case -80773204:
                    str = "template";
                    if (strJ.equals("optgroup")) {
                        b10 = 9;
                        break;
                    }
                    break;
                case org.objectweb.asm.w.J1 /* 97 */:
                    str = "template";
                    if (strJ.equals("a")) {
                        b10 = 10;
                        break;
                    }
                    break;
                case org.objectweb.asm.w.K1 /* 98 */:
                    str = "template";
                    if (strJ.equals("b")) {
                        b10 = com.google.common.base.c.f81822m;
                        break;
                    }
                    break;
                case 105:
                    str = "template";
                    if (strJ.equals("i")) {
                        b10 = com.google.common.base.c.f81823n;
                        break;
                    }
                    break;
                case org.objectweb.asm.w.f117645b2 /* 115 */:
                    str = "template";
                    if (strJ.equals("s")) {
                        b10 = 13;
                        break;
                    }
                    break;
                case org.objectweb.asm.w.f117655d2 /* 117 */:
                    str = "template";
                    if (strJ.equals("u")) {
                        b10 = com.google.common.base.c.f81825p;
                        break;
                    }
                    break;
                case 3152:
                    str = "template";
                    if (strJ.equals("br")) {
                        b10 = com.google.common.base.c.f81826q;
                        break;
                    }
                    break;
                case 3200:
                    str = "template";
                    if (strJ.equals("dd")) {
                        b10 = com.google.common.base.c.f81827r;
                        break;
                    }
                    break;
                case 3216:
                    str = "template";
                    if (strJ.equals("dt")) {
                        b10 = 17;
                        break;
                    }
                    break;
                case 3240:
                    str = "template";
                    if (strJ.equals("em")) {
                        b10 = com.google.common.base.c.f81830u;
                        break;
                    }
                    break;
                case 3273:
                    str = "template";
                    if (strJ.equals("h1")) {
                        b10 = 19;
                        break;
                    }
                    break;
                case 3274:
                    str = "template";
                    if (strJ.equals("h2")) {
                        b10 = com.google.common.base.c.f81833x;
                        break;
                    }
                    break;
                case 3275:
                    str = "template";
                    if (strJ.equals("h3")) {
                        b10 = com.google.common.base.c.f81834y;
                        break;
                    }
                    break;
                case 3276:
                    str = "template";
                    if (strJ.equals("h4")) {
                        b10 = com.google.common.base.c.f81835z;
                        break;
                    }
                    break;
                case 3277:
                    str = "template";
                    if (strJ.equals("h5")) {
                        b10 = com.google.common.base.c.A;
                        break;
                    }
                    break;
                case 3278:
                    str = "template";
                    if (strJ.equals("h6")) {
                        b10 = com.google.common.base.c.B;
                        break;
                    }
                    break;
                case 3338:
                    str = "template";
                    if (strJ.equals("hr")) {
                        b10 = 25;
                        break;
                    }
                    break;
                case 3453:
                    str = "template";
                    if (strJ.equals("li")) {
                        b10 = 26;
                        break;
                    }
                    break;
                case 3632:
                    str = "template";
                    if (strJ.equals("rb")) {
                        b10 = 27;
                        break;
                    }
                    break;
                case 3646:
                    str = "template";
                    if (strJ.equals("rp")) {
                        b10 = com.google.common.base.c.F;
                        break;
                    }
                    break;
                case 3650:
                    str = "template";
                    if (strJ.equals("rt")) {
                        b10 = com.google.common.base.c.G;
                        break;
                    }
                    break;
                case 3712:
                    str = "template";
                    if (strJ.equals("tt")) {
                        b10 = com.google.common.base.c.H;
                        break;
                    }
                    break;
                case 97536:
                    str = "template";
                    if (strJ.equals("big")) {
                        b10 = com.google.common.base.c.I;
                        break;
                    }
                    break;
                case 104387:
                    str = "template";
                    if (strJ.equals("img")) {
                        b10 = 32;
                        break;
                    }
                    break;
                case 111267:
                    str = "template";
                    if (strJ.equals("pre")) {
                        b10 = 33;
                        break;
                    }
                    break;
                case 113249:
                    str = "template";
                    if (strJ.equals("rtc")) {
                        b10 = 34;
                        break;
                    }
                    break;
                case 114276:
                    str = "template";
                    if (strJ.equals("svg")) {
                        b10 = 35;
                        break;
                    }
                    break;
                case 117511:
                    str = "template";
                    if (strJ.equals("wbr")) {
                        b10 = 36;
                        break;
                    }
                    break;
                case 118811:
                    str = "template";
                    if (strJ.equals("xmp")) {
                        b10 = 37;
                        break;
                    }
                    break;
                case 3002509:
                    str = "template";
                    if (strJ.equals("area")) {
                        b10 = 38;
                        break;
                    }
                    break;
                case 3029410:
                    str = "template";
                    if (strJ.equals("body")) {
                        b10 = 39;
                        break;
                    }
                    break;
                case 3059181:
                    str = "template";
                    if (strJ.equals("code")) {
                        b10 = 40;
                        break;
                    }
                    break;
                case 3148879:
                    str = "template";
                    if (strJ.equals("font")) {
                        b10 = 41;
                        break;
                    }
                    break;
                case 3148996:
                    str = "template";
                    if (strJ.equals("form")) {
                        b10 = 42;
                        break;
                    }
                    break;
                case 3213227:
                    str = "template";
                    if (strJ.equals("html")) {
                        b10 = 43;
                        break;
                    }
                    break;
                case 3344136:
                    str = "template";
                    if (strJ.equals("math")) {
                        b10 = 44;
                        break;
                    }
                    break;
                case 3386833:
                    str = "template";
                    if (strJ.equals("nobr")) {
                        b10 = 45;
                        break;
                    }
                    break;
                case 3536714:
                    str = "template";
                    if (strJ.equals("span")) {
                        b10 = 46;
                        break;
                    }
                    break;
                case 96620249:
                    str = "template";
                    if (strJ.equals("embed")) {
                        b10 = 47;
                        break;
                    }
                    break;
                case 100313435:
                    str = "template";
                    if (strJ.equals("image")) {
                        b10 = 48;
                        break;
                    }
                    break;
                case 100358090:
                    str = "template";
                    if (strJ.equals("input")) {
                        b10 = 49;
                        break;
                    }
                    break;
                case 109548807:
                    str = "template";
                    if (strJ.equals("small")) {
                        b10 = 50;
                        break;
                    }
                    break;
                case 110115790:
                    str = "template";
                    if (strJ.equals("table")) {
                        b10 = 51;
                        break;
                    }
                    break;
                case 181975684:
                    str = "template";
                    if (strJ.equals("listing")) {
                        b10 = 52;
                        break;
                    }
                    break;
                case 1973234167:
                    str = "template";
                    if (strJ.equals("plaintext")) {
                        b10 = 53;
                        break;
                    }
                    break;
                case 2115613112:
                    str = "template";
                    if (strJ.equals("noembed")) {
                        b10 = 54;
                        break;
                    }
                    break;
                default:
                    str = "template";
                    break;
            }
            switch (b10) {
                case 0:
                    mVar.P(this);
                    ArrayList<org.jsoup.nodes.o> arrayListC0 = mVar.c0();
                    if (arrayListC0.size() != 1) {
                        if ((arrayListC0.size() <= 2 || arrayListC0.get(1).o0("body")) && mVar.R()) {
                            org.jsoup.nodes.o oVar = arrayListC0.get(1);
                            if (oVar.h3() != null) {
                                oVar.M0();
                            }
                            while (arrayListC0.size() > 1) {
                                arrayListC0.remove(arrayListC0.size() - 1);
                            }
                            mVar.p0(hVar);
                            mVar.k1(n.InFrameset);
                        }
                    }
                    break;
                case 1:
                    if (!mVar.d0("button")) {
                        mVar.V0();
                        mVar.p0(hVar);
                        mVar.Q(false);
                    } else {
                        mVar.P(this);
                        mVar.u("button");
                        mVar.t(hVar);
                    }
                    break;
                case 2:
                    mVar.Q(false);
                    n.b(hVar, mVar, mVar.B(hVar).w());
                    break;
                case 3:
                case 15:
                case 32:
                case 36:
                case 38:
                case 47:
                    mVar.V0();
                    mVar.q0(hVar);
                    mVar.Q(false);
                    break;
                case 4:
                case 9:
                    if (mVar.d("option")) {
                        mVar.u("option");
                    }
                    mVar.V0();
                    mVar.p0(hVar);
                    break;
                case 5:
                    mVar.Q(false);
                    n.b(hVar, mVar, mVar.B(hVar).w());
                    break;
                case 6:
                    mVar.V0();
                    mVar.p0(hVar);
                    mVar.Q(false);
                    if (!hVar.f117006g) {
                        n nVarI1 = mVar.i1();
                        if (nVarI1.equals(n.InTable) || nVarI1.equals(n.InCaption) || nVarI1.equals(n.InTableBody) || nVarI1.equals(n.InRow) || nVarI1.equals(n.InCell)) {
                            mVar.k1(n.InSelectInTable);
                        } else {
                            mVar.k1(n.InSelect);
                        }
                        break;
                    }
                    break;
                case 7:
                case 8:
                case 11:
                case 12:
                case 13:
                case 14:
                case 18:
                case 30:
                case 31:
                case 40:
                case 41:
                case 50:
                    mVar.V0();
                    mVar.S0(mVar.p0(hVar));
                    break;
                case 10:
                    if (mVar.V("a") != null) {
                        mVar.P(this);
                        mVar.u("a");
                        org.jsoup.nodes.o oVarZ = mVar.Z("a");
                        if (oVarZ != null) {
                            mVar.W0(oVarZ);
                            mVar.X0(oVarZ);
                        }
                    }
                    mVar.V0();
                    mVar.S0(mVar.p0(hVar));
                    break;
                case 16:
                case 17:
                    mVar.Q(false);
                    ArrayList<org.jsoup.nodes.o> arrayListC02 = mVar.c0();
                    int size = arrayListC02.size();
                    int i10 = size - 1;
                    int i11 = i10 >= 24 ? size - 25 : 0;
                    while (true) {
                        if (i10 >= i11) {
                            org.jsoup.nodes.o oVar2 = arrayListC02.get(i10);
                            if (org.jsoup.internal.w.g(oVar2.w0(), z.f117072k)) {
                                mVar.u(oVar2.w0());
                            } else if (!org.jsoup.parser.m.C0(oVar2) || org.jsoup.internal.w.g(oVar2.w0(), z.f117071j)) {
                                i10--;
                            }
                        }
                    }
                    if (mVar.d0("p")) {
                        mVar.u("p");
                    }
                    mVar.p0(hVar);
                    break;
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                    if (mVar.d0("p")) {
                        mVar.u("p");
                    }
                    if (org.jsoup.internal.w.g(mVar.c().w0(), z.f117070i)) {
                        mVar.P(this);
                        mVar.s();
                    }
                    mVar.p0(hVar);
                    break;
                case 25:
                    if (mVar.d0("p")) {
                        mVar.u("p");
                    }
                    mVar.q0(hVar);
                    mVar.Q(false);
                    break;
                case 26:
                    mVar.Q(false);
                    ArrayList<org.jsoup.nodes.o> arrayListC03 = mVar.c0();
                    int size2 = arrayListC03.size() - 1;
                    while (true) {
                        if (size2 > 0) {
                            org.jsoup.nodes.o oVar3 = arrayListC03.get(size2);
                            if (oVar3.o0("li")) {
                                mVar.u("li");
                            } else if (!org.jsoup.parser.m.C0(oVar3) || org.jsoup.internal.w.g(oVar3.w0(), z.f117071j)) {
                                size2--;
                            }
                        }
                    }
                    if (mVar.d0("p")) {
                        mVar.u("p");
                    }
                    mVar.p0(hVar);
                    break;
                case 27:
                case 34:
                    if (mVar.f0("ruby")) {
                        mVar.S();
                        if (!mVar.d("ruby")) {
                            mVar.P(this);
                        }
                    }
                    mVar.p0(hVar);
                    break;
                case 28:
                case 29:
                    if (mVar.f0("ruby")) {
                        mVar.T("rtc");
                        if (!mVar.d("rtc") && !mVar.d("ruby")) {
                            mVar.P(this);
                        }
                    }
                    mVar.p0(hVar);
                    break;
                case 33:
                case 52:
                    if (mVar.d0("p")) {
                        mVar.u("p");
                    }
                    mVar.p0(hVar);
                    mVar.f117120b.k0("\n");
                    mVar.Q(false);
                    break;
                case 35:
                    mVar.V0();
                    mVar.r0(hVar, "http://www.w3.org/2000/svg");
                    break;
                case 37:
                    if (mVar.d0("p")) {
                        mVar.u("p");
                    }
                    mVar.V0();
                    mVar.Q(false);
                    n.b(hVar, mVar, mVar.B(hVar).w());
                    break;
                case 39:
                    String str2 = str;
                    mVar.P(this);
                    ArrayList<org.jsoup.nodes.o> arrayListC04 = mVar.c0();
                    if (arrayListC04.size() != 1) {
                        if ((arrayListC04.size() <= 2 || arrayListC04.get(1).o0("body")) && !mVar.H0(str2)) {
                            mVar.Q(false);
                            org.jsoup.nodes.o oVarZ2 = mVar.Z("body");
                            if (oVarZ2 != null) {
                                n.h(hVar, oVarZ2);
                            }
                        }
                    }
                    break;
                case 42:
                    String str3 = str;
                    if (mVar.Y() == null || mVar.H0(str3)) {
                        if (mVar.d0("p")) {
                            mVar.L("p");
                        }
                        mVar.s0(hVar, true, true);
                    } else {
                        mVar.P(this);
                    }
                    break;
                case 43:
                    mVar.P(this);
                    if (!mVar.H0(str)) {
                        if (mVar.c0().size() > 0) {
                            n.h(hVar, mVar.c0().get(0));
                        }
                        break;
                    }
                    break;
                case 44:
                    mVar.V0();
                    mVar.r0(hVar, "http://www.w3.org/1998/Math/MathML");
                    break;
                case 45:
                    mVar.V0();
                    if (mVar.f0("nobr")) {
                        mVar.P(this);
                        mVar.u("nobr");
                        mVar.V0();
                    }
                    mVar.S0(mVar.p0(hVar));
                    break;
                case 46:
                    mVar.V0();
                    mVar.p0(hVar);
                    break;
                case 48:
                    if (mVar.Z("svg") != null) {
                        mVar.p0(hVar);
                    } else {
                        hVar.H("img");
                    }
                    break;
                case 49:
                    mVar.V0();
                    if (!mVar.q0(hVar).l("type").equalsIgnoreCase("hidden")) {
                        mVar.Q(false);
                    }
                    break;
                case 51:
                    if (mVar.X().K4() != f.b.quirks && mVar.d0("p")) {
                        mVar.u("p");
                    }
                    mVar.p0(hVar);
                    mVar.Q(false);
                    mVar.k1(n.InTable);
                    break;
                case 53:
                    if (mVar.d0("p")) {
                        mVar.u("p");
                    }
                    mVar.p0(hVar);
                    mVar.f117121c.y(o0.PLAINTEXT);
                    break;
                case 54:
                    n.b(hVar, mVar, mVar.B(hVar).w());
                    break;
                default:
                    org.jsoup.parser.t tVarB = mVar.B(hVar);
                    o0 o0VarW = tVarB.w();
                    if (o0VarW != null) {
                        n.b(hVar, mVar, o0VarW);
                    } else if (!tVarB.j()) {
                        mVar.p0(hVar);
                    } else if (org.jsoup.internal.w.g(strJ, z.f117069h)) {
                        if (mVar.d0("p")) {
                            mVar.u("p");
                        }
                        mVar.p0(hVar);
                    } else if (!org.jsoup.internal.w.g(strJ, z.f117068g)) {
                        if (org.jsoup.internal.w.g(strJ, z.f117073l)) {
                            mVar.V0();
                            mVar.p0(hVar);
                            mVar.u0();
                            mVar.Q(false);
                        } else if (org.jsoup.internal.w.g(strJ, z.f117074m)) {
                            mVar.q0(hVar);
                        } else if (!org.jsoup.internal.w.g(strJ, z.f117076o)) {
                            mVar.V0();
                            mVar.p0(hVar);
                        } else {
                            mVar.P(this);
                        }
                    }
                    break;
            }
            return true;
        }

        @Override // org.jsoup.parser.n
        boolean i(j0 j0Var, org.jsoup.parser.m mVar) {
            switch (q.f117061a[j0Var.f116991a.ordinal()]) {
                case 1:
                    mVar.o0((j0.d) j0Var);
                    return true;
                case 2:
                    mVar.P(this);
                    return false;
                case 3:
                    return m(j0Var, mVar);
                case 4:
                    return k(j0Var, mVar);
                case 5:
                    j0.c cVar = (j0.c) j0Var;
                    if (cVar.v().equals(n.nullString)) {
                        mVar.P(this);
                        return false;
                    }
                    if (mVar.R() && n.g(cVar)) {
                        mVar.V0();
                        mVar.m0(cVar);
                        return true;
                    }
                    mVar.V0();
                    mVar.m0(cVar);
                    mVar.Q(false);
                    return true;
                case 6:
                    if (mVar.j1() > 0) {
                        return mVar.R0(j0Var, n.InTemplate);
                    }
                    if (!mVar.K0(z.f117078q)) {
                        return true;
                    }
                    mVar.P(this);
                    return true;
                default:
                    org.jsoup.helper.k.t("Unexpected state: " + j0Var.f116991a);
                    throw null;
            }
        }

        boolean j(j0 j0Var, org.jsoup.parser.m mVar) {
            j0Var.getClass();
            String str = ((j0.g) j0Var).f117005f;
            ArrayList<org.jsoup.nodes.o> arrayListC0 = mVar.c0();
            if (mVar.Z(str) == null) {
                mVar.P(this);
                return false;
            }
            for (int size = arrayListC0.size() - 1; size >= 0; size--) {
                org.jsoup.nodes.o oVar = arrayListC0.get(size);
                if (oVar.o0(str)) {
                    mVar.T(str);
                    if (!mVar.d(str)) {
                        mVar.P(this);
                    }
                    mVar.M0(str);
                    return true;
                }
                if (org.jsoup.parser.m.C0(oVar)) {
                    mVar.P(this);
                    return false;
                }
            }
            return true;
        }
    };
    public static final n Text = new n("Text", 7) { // from class: org.jsoup.parser.n.x
        @Override // org.jsoup.parser.n
        boolean i(j0 j0Var, org.jsoup.parser.m mVar) {
            if (j0Var.j()) {
                mVar.m0((j0.c) j0Var);
                return true;
            }
            if (!j0Var.m()) {
                if (!j0Var.n()) {
                    return true;
                }
                mVar.s();
                mVar.k1(mVar.L0());
                return true;
            }
            mVar.P(this);
            mVar.s();
            mVar.k1(mVar.L0());
            if (mVar.i1() == n.Text) {
                mVar.k1(n.InBody);
            }
            return mVar.t(j0Var);
        }
    };
    public static final n InTable = new n("InTable", 8) { // from class: org.jsoup.parser.n.y
        @Override // org.jsoup.parser.n
        boolean i(j0 j0Var, org.jsoup.parser.m mVar) {
            if (j0Var.j() && org.jsoup.internal.w.g(mVar.c().w0(), z.A)) {
                mVar.e1();
                mVar.E0();
                mVar.k1(n.InTableText);
                return mVar.t(j0Var);
            }
            if (j0Var.k()) {
                mVar.o0((j0.d) j0Var);
                return true;
            }
            if (j0Var.l()) {
                mVar.P(this);
                return false;
            }
            if (!j0Var.o()) {
                if (!j0Var.n()) {
                    if (!j0Var.m()) {
                        j(j0Var, mVar);
                        return true;
                    }
                    if (mVar.d("html")) {
                        mVar.P(this);
                    }
                    return true;
                }
                String strJ = ((j0.g) j0Var).J();
                if (strJ.equals("table")) {
                    if (!mVar.l0(strJ)) {
                        mVar.P(this);
                        return false;
                    }
                    mVar.M0("table");
                    mVar.d1();
                    return true;
                }
                if (org.jsoup.internal.w.g(strJ, z.f117087z)) {
                    mVar.P(this);
                    return false;
                }
                if (strJ.equals("template")) {
                    mVar.R0(j0Var, n.InHead);
                    return true;
                }
                j(j0Var, mVar);
                return true;
            }
            j0.h hVar = (j0.h) j0Var;
            String strJ2 = hVar.J();
            if (strJ2.equals("caption")) {
                mVar.J();
                mVar.u0();
                mVar.p0(hVar);
                mVar.k1(n.InCaption);
                return true;
            }
            if (strJ2.equals("colgroup")) {
                mVar.J();
                mVar.p0(hVar);
                mVar.k1(n.InColumnGroup);
                return true;
            }
            if (strJ2.equals("col")) {
                mVar.J();
                mVar.v("colgroup");
                return mVar.t(j0Var);
            }
            if (org.jsoup.internal.w.g(strJ2, z.f117080s)) {
                mVar.J();
                mVar.p0(hVar);
                mVar.k1(n.InTableBody);
                return true;
            }
            if (org.jsoup.internal.w.g(strJ2, z.f117081t)) {
                mVar.J();
                mVar.v("tbody");
                return mVar.t(j0Var);
            }
            if (strJ2.equals("table")) {
                mVar.P(this);
                if (mVar.l0(strJ2)) {
                    mVar.M0(strJ2);
                    if (mVar.d1()) {
                        return mVar.t(j0Var);
                    }
                    mVar.p0(hVar);
                    return true;
                }
            } else {
                if (org.jsoup.internal.w.g(strJ2, z.f117082u)) {
                    return mVar.R0(j0Var, n.InHead);
                }
                if (strJ2.equals("input")) {
                    if (hVar.E() && hVar.f117007h.x("type").equalsIgnoreCase("hidden")) {
                        mVar.q0(hVar);
                        return true;
                    }
                    j(j0Var, mVar);
                    return true;
                }
                if (!strJ2.equals("form")) {
                    j(j0Var, mVar);
                    return true;
                }
                mVar.P(this);
                if (mVar.Y() == null && !mVar.H0("template")) {
                    mVar.s0(hVar, false, false);
                    return true;
                }
            }
            return false;
        }

        boolean j(j0 j0Var, org.jsoup.parser.m mVar) {
            mVar.P(this);
            mVar.g1(true);
            mVar.R0(j0Var, n.InBody);
            mVar.g1(false);
            return true;
        }
    };
    public static final n InTableText = new n("InTableText", 9) { // from class: org.jsoup.parser.n.a
        @Override // org.jsoup.parser.n
        boolean i(j0 j0Var, org.jsoup.parser.m mVar) {
            if (j0Var.f116991a == j0.j.Character) {
                j0.c cVar = (j0.c) j0Var;
                if (cVar.v().equals(n.nullString)) {
                    mVar.P(this);
                    return false;
                }
                mVar.E(cVar);
                return true;
            }
            if (mVar.b0().size() > 0) {
                j0 j0Var2 = mVar.f117125g;
                for (j0.c cVar2 : mVar.b0()) {
                    mVar.f117125g = cVar2;
                    if (n.g(cVar2)) {
                        mVar.m0(cVar2);
                    } else {
                        mVar.P(this);
                        if (org.jsoup.internal.w.g(mVar.c().w0(), z.A)) {
                            mVar.g1(true);
                            mVar.R0(cVar2, n.InBody);
                            mVar.g1(false);
                        } else {
                            mVar.R0(cVar2, n.InBody);
                        }
                    }
                }
                mVar.f117125g = j0Var2;
                mVar.e1();
            }
            mVar.k1(mVar.L0());
            return mVar.t(j0Var);
        }
    };
    public static final n InCaption = new n("InCaption", 10) { // from class: org.jsoup.parser.n.b
        @Override // org.jsoup.parser.n
        boolean i(j0 j0Var, org.jsoup.parser.m mVar) {
            if (j0Var.n() && ((j0.g) j0Var).J().equals("caption")) {
                if (!mVar.l0("caption")) {
                    mVar.P(this);
                    return false;
                }
                mVar.S();
                if (!mVar.d("caption")) {
                    mVar.P(this);
                }
                mVar.M0("caption");
                mVar.G();
                mVar.k1(n.InTable);
                return true;
            }
            if ((!j0Var.o() || !org.jsoup.internal.w.g(((j0.h) j0Var).J(), z.f117086y)) && (!j0Var.n() || !((j0.g) j0Var).J().equals("table"))) {
                if (!j0Var.n() || !org.jsoup.internal.w.g(((j0.g) j0Var).J(), z.J)) {
                    return mVar.R0(j0Var, n.InBody);
                }
                mVar.P(this);
                return false;
            }
            if (!mVar.l0("caption")) {
                mVar.P(this);
                return false;
            }
            mVar.U(false);
            if (!mVar.d("caption")) {
                mVar.P(this);
            }
            mVar.M0("caption");
            mVar.G();
            n nVar = n.InTable;
            mVar.k1(nVar);
            nVar.i(j0Var, mVar);
            return true;
        }
    };
    public static final n InColumnGroup = new n("InColumnGroup", 11) { // from class: org.jsoup.parser.n.c
        private boolean j(j0 j0Var, org.jsoup.parser.m mVar) {
            if (!mVar.d("colgroup")) {
                mVar.P(this);
                return false;
            }
            mVar.s();
            mVar.k1(n.InTable);
            mVar.t(j0Var);
            return true;
        }

        @Override // org.jsoup.parser.n
        boolean i(j0 j0Var, org.jsoup.parser.m mVar) {
            j0.h hVar;
            if (n.g(j0Var)) {
                mVar.m0((j0.c) j0Var);
                return true;
            }
            int i10 = q.f117061a[j0Var.f116991a.ordinal()];
            if (i10 == 1) {
                mVar.o0((j0.d) j0Var);
                return true;
            }
            if (i10 == 2) {
                mVar.P(this);
                return true;
            }
            if (i10 != 3) {
                if (i10 != 4) {
                    if (i10 != 6) {
                        return j(j0Var, mVar);
                    }
                    if (mVar.d("html")) {
                        return true;
                    }
                    return j(j0Var, mVar);
                }
                String strJ = ((j0.g) j0Var).J();
                strJ.getClass();
                if (strJ.equals("template")) {
                    mVar.R0(j0Var, n.InHead);
                    return true;
                }
                if (!strJ.equals("colgroup")) {
                    return j(j0Var, mVar);
                }
                if (!mVar.d(strJ)) {
                    mVar.P(this);
                    return false;
                }
                mVar.s();
                mVar.k1(n.InTable);
                return true;
            }
            hVar = (j0.h) j0Var;
            String strJ2 = hVar.J();
            strJ2.getClass();
            switch (strJ2) {
                case "template":
                    mVar.R0(j0Var, n.InHead);
                    return true;
                case "col":
                    mVar.q0(hVar);
                    return true;
                case "html":
                    return mVar.R0(j0Var, n.InBody);
                default:
                    return j(j0Var, mVar);
            }
        }
    };
    public static final n InTableBody = new n("InTableBody", 12) { // from class: org.jsoup.parser.n.d
        private boolean j(j0 j0Var, org.jsoup.parser.m mVar) {
            return mVar.R0(j0Var, n.InTable);
        }

        private boolean k(j0 j0Var, org.jsoup.parser.m mVar) {
            if (!mVar.l0("tbody") && !mVar.l0("thead") && !mVar.f0("tfoot")) {
                mVar.P(this);
                return false;
            }
            mVar.I();
            mVar.u(mVar.c().w0());
            return mVar.t(j0Var);
        }

        @Override // org.jsoup.parser.n
        boolean i(j0 j0Var, org.jsoup.parser.m mVar) {
            int i10 = q.f117061a[j0Var.f116991a.ordinal()];
            if (i10 == 3) {
                j0.h hVar = (j0.h) j0Var;
                String strJ = hVar.J();
                if (strJ.equals("tr")) {
                    mVar.I();
                    mVar.p0(hVar);
                    mVar.k1(n.InRow);
                    return true;
                }
                if (!org.jsoup.internal.w.g(strJ, z.f117083v)) {
                    return org.jsoup.internal.w.g(strJ, z.B) ? k(j0Var, mVar) : mVar.R0(j0Var, n.InTable);
                }
                mVar.P(this);
                mVar.v("tr");
                return mVar.t(hVar);
            }
            if (i10 != 4) {
                return mVar.R0(j0Var, n.InTable);
            }
            String strJ2 = ((j0.g) j0Var).J();
            if (!org.jsoup.internal.w.g(strJ2, z.H)) {
                if (strJ2.equals("table")) {
                    return k(j0Var, mVar);
                }
                if (!org.jsoup.internal.w.g(strJ2, z.C)) {
                    return mVar.R0(j0Var, n.InTable);
                }
                mVar.P(this);
                return false;
            }
            if (!mVar.l0(strJ2)) {
                mVar.P(this);
                return false;
            }
            mVar.I();
            mVar.s();
            mVar.k1(n.InTable);
            return true;
        }
    };
    public static final n InRow = new n("InRow", 13) { // from class: org.jsoup.parser.n.e
        private boolean j(j0 j0Var, org.jsoup.parser.m mVar) {
            return mVar.R0(j0Var, n.InTable);
        }

        @Override // org.jsoup.parser.n
        boolean i(j0 j0Var, org.jsoup.parser.m mVar) {
            if (j0Var.o()) {
                j0.h hVar = (j0.h) j0Var;
                String strJ = hVar.J();
                if (org.jsoup.internal.w.g(strJ, z.f117083v)) {
                    mVar.K();
                    mVar.p0(hVar);
                    mVar.k1(n.InCell);
                    mVar.u0();
                    return true;
                }
                if (!org.jsoup.internal.w.g(strJ, z.D)) {
                    return mVar.R0(j0Var, n.InTable);
                }
                if (!mVar.l0("tr")) {
                    mVar.P(this);
                    return false;
                }
                mVar.K();
                mVar.s();
                mVar.k1(n.InTableBody);
                return mVar.t(j0Var);
            }
            if (!j0Var.n()) {
                return mVar.R0(j0Var, n.InTable);
            }
            String strJ2 = ((j0.g) j0Var).J();
            if (strJ2.equals("tr")) {
                if (!mVar.l0(strJ2)) {
                    mVar.P(this);
                    return false;
                }
                mVar.K();
                mVar.s();
                mVar.k1(n.InTableBody);
                return true;
            }
            if (strJ2.equals("table")) {
                if (!mVar.l0("tr")) {
                    mVar.P(this);
                    return false;
                }
                mVar.K();
                mVar.s();
                mVar.k1(n.InTableBody);
                return mVar.t(j0Var);
            }
            if (!org.jsoup.internal.w.g(strJ2, z.f117080s)) {
                if (!org.jsoup.internal.w.g(strJ2, z.E)) {
                    return mVar.R0(j0Var, n.InTable);
                }
                mVar.P(this);
                return false;
            }
            if (!mVar.l0(strJ2)) {
                mVar.P(this);
                return false;
            }
            if (!mVar.l0("tr")) {
                return false;
            }
            mVar.K();
            mVar.s();
            mVar.k1(n.InTableBody);
            return mVar.t(j0Var);
        }
    };
    public static final n InCell = new n("InCell", 14) { // from class: org.jsoup.parser.n.f
        private boolean j(j0 j0Var, org.jsoup.parser.m mVar) {
            return mVar.R0(j0Var, n.InBody);
        }

        private void k(org.jsoup.parser.m mVar) {
            if (mVar.l0("td")) {
                mVar.u("td");
            } else {
                mVar.u("th");
            }
        }

        @Override // org.jsoup.parser.n
        boolean i(j0 j0Var, org.jsoup.parser.m mVar) {
            if (!j0Var.n()) {
                if (!j0Var.o() || !org.jsoup.internal.w.g(((j0.h) j0Var).J(), z.f117086y)) {
                    return mVar.R0(j0Var, n.InBody);
                }
                if (mVar.l0("td") || mVar.l0("th")) {
                    k(mVar);
                    return mVar.t(j0Var);
                }
                mVar.P(this);
                return false;
            }
            String strJ = ((j0.g) j0Var).J();
            if (!org.jsoup.internal.w.g(strJ, z.f117083v)) {
                if (org.jsoup.internal.w.g(strJ, z.f117084w)) {
                    mVar.P(this);
                    return false;
                }
                if (!org.jsoup.internal.w.g(strJ, z.f117085x)) {
                    return mVar.R0(j0Var, n.InBody);
                }
                if (mVar.l0(strJ)) {
                    k(mVar);
                    return mVar.t(j0Var);
                }
                mVar.P(this);
                return false;
            }
            if (!mVar.l0(strJ)) {
                mVar.P(this);
                mVar.k1(n.InRow);
                return false;
            }
            mVar.S();
            if (!mVar.d(strJ)) {
                mVar.P(this);
            }
            mVar.M0(strJ);
            mVar.G();
            mVar.k1(n.InRow);
            return true;
        }
    };
    public static final n InSelect = new n("InSelect", 15) { // from class: org.jsoup.parser.n.g
        private boolean j(j0 j0Var, org.jsoup.parser.m mVar) {
            mVar.P(this);
            return false;
        }

        @Override // org.jsoup.parser.n
        boolean i(j0 j0Var, org.jsoup.parser.m mVar) {
            String strJ;
            switch (q.f117061a[j0Var.f116991a.ordinal()]) {
                case 1:
                    mVar.o0((j0.d) j0Var);
                    return true;
                case 2:
                    mVar.P(this);
                    return false;
                case 3:
                    j0.h hVar = (j0.h) j0Var;
                    String strJ2 = hVar.J();
                    if (strJ2.equals("html")) {
                        return mVar.R0(hVar, n.InBody);
                    }
                    if (strJ2.equals("option")) {
                        if (mVar.d("option")) {
                            mVar.u("option");
                        }
                        mVar.p0(hVar);
                    } else {
                        if (!strJ2.equals("optgroup")) {
                            if (strJ2.equals("select")) {
                                mVar.P(this);
                                return mVar.u("select");
                            }
                            if (org.jsoup.internal.w.g(strJ2, z.F)) {
                                mVar.P(this);
                                if (!mVar.i0("select")) {
                                    return false;
                                }
                                mVar.u("select");
                                return mVar.t(hVar);
                            }
                            if (strJ2.equals("script") || strJ2.equals("template")) {
                                return mVar.R0(j0Var, n.InHead);
                            }
                            mVar.P(this);
                            return false;
                        }
                        if (mVar.d("option")) {
                            mVar.u("option");
                        }
                        if (mVar.d("optgroup")) {
                            mVar.u("optgroup");
                        }
                        mVar.p0(hVar);
                    }
                    return true;
                case 4:
                    strJ = ((j0.g) j0Var).J();
                    strJ.getClass();
                    switch (strJ) {
                        case "template":
                            return mVar.R0(j0Var, n.InHead);
                        case "option":
                            if (mVar.d("option")) {
                                mVar.s();
                            } else {
                                mVar.P(this);
                            }
                            return true;
                        case "select":
                            if (!mVar.i0(strJ)) {
                                mVar.P(this);
                                return false;
                            }
                            mVar.M0(strJ);
                            mVar.d1();
                            return true;
                        case "optgroup":
                            if (mVar.d("option") && mVar.D(mVar.c()) != null && mVar.D(mVar.c()).o0("optgroup")) {
                                mVar.u("option");
                            }
                            if (mVar.d("optgroup")) {
                                mVar.s();
                            } else {
                                mVar.P(this);
                            }
                            return true;
                        default:
                            mVar.P(this);
                            return false;
                    }
                case 5:
                    j0.c cVar = (j0.c) j0Var;
                    if (cVar.v().equals(n.nullString)) {
                        mVar.P(this);
                        return false;
                    }
                    mVar.m0(cVar);
                    return true;
                case 6:
                    if (!mVar.d("html")) {
                        mVar.P(this);
                    }
                    return true;
                default:
                    mVar.P(this);
                    return false;
            }
        }
    };
    public static final n InSelectInTable = new n("InSelectInTable", 16) { // from class: org.jsoup.parser.n.h
        @Override // org.jsoup.parser.n
        boolean i(j0 j0Var, org.jsoup.parser.m mVar) {
            if (j0Var.o() && org.jsoup.internal.w.g(((j0.h) j0Var).J(), z.G)) {
                mVar.P(this);
                mVar.M0("select");
                mVar.d1();
                return mVar.t(j0Var);
            }
            if (j0Var.n()) {
                j0.g gVar = (j0.g) j0Var;
                if (org.jsoup.internal.w.g(gVar.J(), z.G)) {
                    mVar.P(this);
                    if (!mVar.l0(gVar.J())) {
                        return false;
                    }
                    mVar.M0("select");
                    mVar.d1();
                    return mVar.t(j0Var);
                }
            }
            return mVar.R0(j0Var, n.InSelect);
        }
    };
    public static final n InTemplate = new n("InTemplate", 17) { // from class: org.jsoup.parser.n.i
        @Override // org.jsoup.parser.n
        boolean i(j0 j0Var, org.jsoup.parser.m mVar) {
            switch (q.f117061a[j0Var.f116991a.ordinal()]) {
                case 1:
                case 2:
                case 5:
                    mVar.R0(j0Var, n.InBody);
                    return true;
                case 3:
                    String strJ = ((j0.h) j0Var).J();
                    if (org.jsoup.internal.w.g(strJ, z.K)) {
                        mVar.R0(j0Var, n.InHead);
                        return true;
                    }
                    if (org.jsoup.internal.w.g(strJ, z.L)) {
                        mVar.P0();
                        n nVar = n.InTable;
                        mVar.T0(nVar);
                        mVar.k1(nVar);
                        return mVar.t(j0Var);
                    }
                    if (strJ.equals("col")) {
                        mVar.P0();
                        n nVar2 = n.InColumnGroup;
                        mVar.T0(nVar2);
                        mVar.k1(nVar2);
                        return mVar.t(j0Var);
                    }
                    if (strJ.equals("tr")) {
                        mVar.P0();
                        n nVar3 = n.InTableBody;
                        mVar.T0(nVar3);
                        mVar.k1(nVar3);
                        return mVar.t(j0Var);
                    }
                    if (strJ.equals("td") || strJ.equals("th")) {
                        mVar.P0();
                        n nVar4 = n.InRow;
                        mVar.T0(nVar4);
                        mVar.k1(nVar4);
                        return mVar.t(j0Var);
                    }
                    mVar.P0();
                    n nVar5 = n.InBody;
                    mVar.T0(nVar5);
                    mVar.k1(nVar5);
                    return mVar.t(j0Var);
                case 4:
                    if (((j0.g) j0Var).J().equals("template")) {
                        mVar.R0(j0Var, n.InHead);
                        return true;
                    }
                    mVar.P(this);
                    return false;
                case 6:
                    if (mVar.H0("template")) {
                        mVar.P(this);
                        mVar.M0("template");
                        mVar.G();
                        mVar.P0();
                        mVar.d1();
                        if (mVar.i1() != n.InTemplate && mVar.j1() < 12) {
                            return mVar.t(j0Var);
                        }
                    }
                    return true;
                default:
                    org.jsoup.helper.k.t("Unexpected state: " + j0Var.f116991a);
                    throw null;
            }
        }
    };
    public static final n AfterBody = new n("AfterBody", 18) { // from class: org.jsoup.parser.n.j
        @Override // org.jsoup.parser.n
        boolean i(j0 j0Var, org.jsoup.parser.m mVar) {
            org.jsoup.nodes.o oVarZ = mVar.Z("html");
            if (n.g(j0Var)) {
                if (oVarZ != null) {
                    mVar.n0((j0.c) j0Var, oVarZ);
                    return true;
                }
                mVar.R0(j0Var, n.InBody);
                return true;
            }
            if (j0Var.k()) {
                mVar.o0((j0.d) j0Var);
                return true;
            }
            if (j0Var.l()) {
                mVar.P(this);
                return false;
            }
            if (j0Var.o() && ((j0.h) j0Var).J().equals("html")) {
                return mVar.R0(j0Var, n.InBody);
            }
            if (!j0Var.n() || !((j0.g) j0Var).J().equals("html")) {
                if (j0Var.m()) {
                    return true;
                }
                mVar.P(this);
                mVar.c1();
                return mVar.t(j0Var);
            }
            if (mVar.x0()) {
                mVar.P(this);
                return false;
            }
            if (oVarZ != null) {
                mVar.C(oVarZ, false);
            }
            mVar.k1(n.AfterAfterBody);
            return true;
        }
    };
    public static final n InFrameset = new n("InFrameset", 19) { // from class: org.jsoup.parser.n.l
        @Override // org.jsoup.parser.n
        boolean i(j0 j0Var, org.jsoup.parser.m mVar) {
            j0.h hVar;
            if (n.g(j0Var)) {
                mVar.m0((j0.c) j0Var);
                return true;
            }
            if (j0Var.k()) {
                mVar.o0((j0.d) j0Var);
                return true;
            }
            if (j0Var.l()) {
                mVar.P(this);
                return false;
            }
            if (!j0Var.o()) {
                if (j0Var.n() && ((j0.g) j0Var).J().equals("frameset")) {
                    if (mVar.d("html")) {
                        mVar.P(this);
                        return false;
                    }
                    mVar.s();
                    if (!mVar.x0() && !mVar.d("frameset")) {
                        mVar.k1(n.AfterFrameset);
                        return true;
                    }
                } else {
                    if (!j0Var.m()) {
                        mVar.P(this);
                        return false;
                    }
                    if (!mVar.d("html")) {
                        mVar.P(this);
                    }
                }
                return true;
            }
            hVar = (j0.h) j0Var;
            String strJ = hVar.J();
            strJ.getClass();
            switch (strJ) {
                case "frameset":
                    mVar.p0(hVar);
                    break;
                case "html":
                    break;
                case "frame":
                    mVar.q0(hVar);
                    break;
                case "noframes":
                    break;
                default:
                    mVar.P(this);
                    break;
            }
            return true;
        }
    };
    public static final n AfterFrameset = new n("AfterFrameset", 20) { // from class: org.jsoup.parser.n.m
        @Override // org.jsoup.parser.n
        boolean i(j0 j0Var, org.jsoup.parser.m mVar) {
            if (n.g(j0Var)) {
                mVar.m0((j0.c) j0Var);
                return true;
            }
            if (j0Var.k()) {
                mVar.o0((j0.d) j0Var);
                return true;
            }
            if (j0Var.l()) {
                mVar.P(this);
                return false;
            }
            if (j0Var.o() && ((j0.h) j0Var).J().equals("html")) {
                return mVar.R0(j0Var, n.InBody);
            }
            if (j0Var.n() && ((j0.g) j0Var).J().equals("html")) {
                mVar.k1(n.AfterAfterFrameset);
                return true;
            }
            if (j0Var.o() && ((j0.h) j0Var).J().equals("noframes")) {
                return mVar.R0(j0Var, n.InHead);
            }
            if (j0Var.m()) {
                return true;
            }
            mVar.P(this);
            return false;
        }
    };
    public static final n AfterAfterBody = new n("AfterAfterBody", 21) { // from class: org.jsoup.parser.n.n
        @Override // org.jsoup.parser.n
        boolean i(j0 j0Var, org.jsoup.parser.m mVar) {
            if (j0Var.k()) {
                mVar.o0((j0.d) j0Var);
                return true;
            }
            if (j0Var.l() || (j0Var.o() && ((j0.h) j0Var).J().equals("html"))) {
                return mVar.R0(j0Var, n.InBody);
            }
            if (n.g(j0Var)) {
                mVar.n0((j0.c) j0Var, mVar.X());
                return true;
            }
            if (j0Var.m()) {
                return true;
            }
            mVar.P(this);
            mVar.c1();
            return mVar.t(j0Var);
        }
    };
    public static final n AfterAfterFrameset = new n("AfterAfterFrameset", 22) { // from class: org.jsoup.parser.n.o
        @Override // org.jsoup.parser.n
        boolean i(j0 j0Var, org.jsoup.parser.m mVar) {
            if (j0Var.k()) {
                mVar.o0((j0.d) j0Var);
                return true;
            }
            if (j0Var.l() || n.g(j0Var) || (j0Var.o() && ((j0.h) j0Var).J().equals("html"))) {
                return mVar.R0(j0Var, n.InBody);
            }
            if (j0Var.m()) {
                return true;
            }
            if (j0Var.o() && ((j0.h) j0Var).J().equals("noframes")) {
                return mVar.R0(j0Var, n.InHead);
            }
            mVar.P(this);
            return false;
        }
    };
    public static final n ForeignContent = new n("ForeignContent", 23) { // from class: org.jsoup.parser.n.p
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // org.jsoup.parser.n
        boolean i(j0 j0Var, org.jsoup.parser.m mVar) {
            switch (q.f117061a[j0Var.f116991a.ordinal()]) {
                case 1:
                    mVar.o0((j0.d) j0Var);
                    return true;
                case 2:
                    mVar.P(this);
                    return true;
                case 3:
                    j0.h hVar = (j0.h) j0Var;
                    if (org.jsoup.internal.w.f(hVar.f117005f, z.M)) {
                        return j(j0Var, mVar);
                    }
                    if (hVar.f117005f.equals("font") && (hVar.D("color") || hVar.D("face") || hVar.D("size"))) {
                        return j(j0Var, mVar);
                    }
                    String strP = mVar.c().W3().p();
                    mVar.r0(hVar, strP);
                    o0 o0VarW = mVar.A(hVar.f117004e.h(), hVar.f117005f, strP, mVar.f117126h).w();
                    if (o0VarW != null) {
                        if (hVar.f117005f.equals("script")) {
                            mVar.f117121c.y(o0.ScriptData);
                        } else {
                            mVar.f117121c.y(o0VarW);
                        }
                        mVar.E0();
                        mVar.k1(n.Text);
                    }
                    return true;
                case 4:
                    j0.g gVar = (j0.g) j0Var;
                    if (gVar.f117005f.equals("br") || gVar.f117005f.equals("p")) {
                        return j(j0Var, mVar);
                    }
                    if (gVar.f117005f.equals("script") && mVar.e("script", "http://www.w3.org/2000/svg")) {
                        mVar.s();
                        return true;
                    }
                    ArrayList<org.jsoup.nodes.o> arrayListC0 = mVar.c0();
                    if (arrayListC0.isEmpty()) {
                        org.jsoup.helper.k.t("Stack unexpectedly empty");
                        throw null;
                    }
                    int size = arrayListC0.size() - 1;
                    org.jsoup.nodes.o oVar = arrayListC0.get(size);
                    if (!oVar.o0(gVar.f117005f)) {
                        mVar.P(this);
                    }
                    while (size != 0) {
                        if (oVar.o0(gVar.f117005f)) {
                            mVar.O0(oVar.w0());
                            return true;
                        }
                        size--;
                        oVar = arrayListC0.get(size);
                        if (oVar.W3().p().equals("http://www.w3.org/1999/xhtml")) {
                            return mVar.i1().i(j0Var, mVar);
                        }
                    }
                    return true;
                case 5:
                    j0.c cVar = (j0.c) j0Var;
                    if (cVar.v().equals(n.nullString)) {
                        mVar.P(this);
                        return true;
                    }
                    if (n.g(cVar)) {
                        mVar.m0(cVar);
                        return true;
                    }
                    mVar.m0(cVar);
                    mVar.Q(false);
                    return true;
                case 6:
                    return true;
                default:
                    org.jsoup.helper.k.t("Unexpected state: " + j0Var.f116991a);
                    throw null;
            }
        }

        boolean j(j0 j0Var, org.jsoup.parser.m mVar) {
            return mVar.i1().i(j0Var, mVar);
        }
    };
    private static final /* synthetic */ n[] $VALUES = a();
    private static final String nullString = String.valueOf((char) 0);

    /* JADX INFO: compiled from: HtmlTreeBuilderState.java */
    enum k extends n {
        k(String str, int i10) {
            super(str, i10);
        }

        @Override // org.jsoup.parser.n
        boolean i(j0 j0Var, org.jsoup.parser.m mVar) {
            if (n.g(j0Var)) {
                return true;
            }
            if (j0Var.k()) {
                mVar.o0((j0.d) j0Var);
                return true;
            }
            if (!j0Var.l()) {
                mVar.X().L4(f.b.quirks);
                mVar.k1(n.BeforeHtml);
                return mVar.t(j0Var);
            }
            j0.e eVar = (j0.e) j0Var;
            org.jsoup.nodes.g gVar = new org.jsoup.nodes.g(mVar.f117126h.d(eVar.f116997e.h()), eVar.f116999g.h(), eVar.f117000h.h());
            gVar.o1(eVar.f116998f);
            mVar.X().o1(gVar);
            mVar.p(gVar);
            if (eVar.f117001i || !gVar.l("name").equals("html") || gVar.l("publicId").equalsIgnoreCase("HTML")) {
                mVar.X().L4(f.b.quirks);
            }
            mVar.k1(n.BeforeHtml);
            return true;
        }
    }

    /* JADX INFO: compiled from: HtmlTreeBuilderState.java */
    static /* synthetic */ class q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f117061a;

        static {
            int[] iArr = new int[j0.j.values().length];
            f117061a = iArr;
            try {
                iArr[j0.j.Comment.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f117061a[j0.j.Doctype.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f117061a[j0.j.StartTag.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f117061a[j0.j.EndTag.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f117061a[j0.j.Character.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f117061a[j0.j.EOF.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: compiled from: HtmlTreeBuilderState.java */
    static final class z {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final String[] f117062a = {"base", "basefont", "bgsound", "command", "link"};

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final String[] f117063b = {"noframes", "style"};

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final String[] f117064c = {"body", "br", "html"};

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final String[] f117065d = {"body", "br", "html"};

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final String[] f117066e = {"body", "br", "head", "html"};

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final String[] f117067f = {"basefont", "bgsound", "link", "meta", "noframes", "style"};

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        static final String[] f117068g = {"base", "basefont", "bgsound", "command", "link", "meta", "noframes", "script", "style", "template", "title"};

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        static final String[] f117069h = {"address", "article", "aside", "blockquote", "center", "details", "dir", "div", "dl", "fieldset", "figcaption", "figure", "footer", "header", "hgroup", "menu", "nav", "ol", "p", "section", "summary", "ul"};

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        static final String[] f117070i = {"h1", "h2", "h3", "h4", "h5", "h6"};

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        static final String[] f117071j = {"address", "div", "p"};

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        static final String[] f117072k = {"dd", "dt"};

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        static final String[] f117073l = {"applet", "marquee", "object"};

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        static final String[] f117074m = {"param", "source", "track"};

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        static final String[] f117075n = {"action", "name", "prompt"};

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        static final String[] f117076o = {"caption", "col", "colgroup", "frame", "head", "tbody", "td", "tfoot", "th", "thead", "tr"};

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        static final String[] f117077p = {"address", "article", "aside", "blockquote", "button", "center", "details", "dir", "div", "dl", "fieldset", "figcaption", "figure", "footer", "header", "hgroup", "listing", "menu", "nav", "ol", "pre", "section", "summary", "ul"};

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        static final String[] f117078q = {"body", "dd", "dt", "html", "li", "optgroup", "option", "p", "rb", "rp", "rt", "rtc", "tbody", "td", "tfoot", "th", "thead", "tr"};

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        static final String[] f117079r = {"a", "b", "big", "code", "em", "font", "i", "nobr", "s", "small", "strike", "strong", "tt", "u"};

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        static final String[] f117080s = {"tbody", "tfoot", "thead"};

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        static final String[] f117081t = {"td", "th", "tr"};

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        static final String[] f117082u = {"script", "style", "template"};

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        static final String[] f117083v = {"td", "th"};

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        static final String[] f117084w = {"body", "caption", "col", "colgroup", "html"};

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        static final String[] f117085x = {"table", "tbody", "tfoot", "thead", "tr"};

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        static final String[] f117086y = {"caption", "col", "colgroup", "tbody", "td", "tfoot", "th", "thead", "tr"};

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        static final String[] f117087z = {"body", "caption", "col", "colgroup", "html", "tbody", "td", "tfoot", "th", "thead", "tr"};
        static final String[] A = {"table", "tbody", "tfoot", "thead", "tr"};
        static final String[] B = {"caption", "col", "colgroup", "tbody", "tfoot", "thead"};
        static final String[] C = {"body", "caption", "col", "colgroup", "html", "td", "th", "tr"};
        static final String[] D = {"caption", "col", "colgroup", "tbody", "tfoot", "thead", "tr"};
        static final String[] E = {"body", "caption", "col", "colgroup", "html", "td", "th"};
        static final String[] F = {"input", "keygen", "textarea"};
        static final String[] G = {"caption", "table", "tbody", "td", "tfoot", "th", "thead", "tr"};
        static final String[] H = {"tbody", "tfoot", "thead"};
        static final String[] I = {"head", "noscript"};
        static final String[] J = {"body", "col", "colgroup", "html", "tbody", "td", "tfoot", "th", "thead", "tr"};
        static final String[] K = {"base", "basefont", "bgsound", "link", "meta", "noframes", "script", "style", "template", "title"};
        static final String[] L = {"caption", "colgroup", "tbody", "tfoot", "thead"};
        static final String[] M = {"b", "big", "blockquote", "body", "br", "center", "code", "dd", "div", "dl", "dt", "em", "embed", "h1", "h2", "h3", "h4", "h5", "h6", "head", "hr", "i", "img", "li", "listing", "menu", "meta", "nobr", "ol", "p", "pre", "ruby", "s", "small", "span", "strike", "strong", "sub", "sup", "table", "tt", "u", "ul", "var"};

        z() {
        }
    }

    private n(String str, int i10) {
    }

    private static /* synthetic */ n[] a() {
        return new n[]{Initial, BeforeHtml, BeforeHead, InHead, InHeadNoscript, AfterHead, InBody, Text, InTable, InTableText, InCaption, InColumnGroup, InTableBody, InRow, InCell, InSelect, InSelectInTable, InTemplate, AfterBody, InFrameset, AfterFrameset, AfterAfterBody, AfterAfterFrameset, ForeignContent};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(j0.h hVar, org.jsoup.parser.m mVar, o0 o0Var) {
        if (o0Var != null) {
            mVar.f117121c.y(o0Var);
        }
        mVar.E0();
        mVar.k1(Text);
        mVar.p0(hVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean g(j0 j0Var) {
        if (j0Var.j()) {
            return org.jsoup.internal.w.k(((j0.c) j0Var).v());
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void h(j0.h hVar, org.jsoup.nodes.o oVar) {
        if (hVar.E()) {
            for (org.jsoup.nodes.a aVar : hVar.f117007h) {
                org.jsoup.nodes.b bVarN = oVar.n();
                if (!bVarN.M(aVar.getKey())) {
                    a0.a aVarY = aVar.y();
                    bVarN.f0(aVar);
                    if (hVar.f117012m) {
                        bVarN.m0(aVar.getKey(), aVarY);
                    }
                }
            }
        }
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) $VALUES.clone();
    }

    abstract boolean i(j0 j0Var, org.jsoup.parser.m mVar);

    n(String str, int i10, k kVar) {
    }
}