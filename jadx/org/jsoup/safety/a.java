package org.jsoup.safety;

import org.jsoup.helper.k;
import org.jsoup.nodes.b0;
import org.jsoup.nodes.e;
import org.jsoup.nodes.f;
import org.jsoup.nodes.v;
import org.jsoup.parser.p;
import org.jsoup.parser.r;
import org.jsoup.select.n;
import org.jsoup.select.o;

/* JADX INFO: compiled from: Cleaner.java */
/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final org.jsoup.safety.b f117175a;

    /* JADX INFO: compiled from: Cleaner.java */
    private final class b implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f117176a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final org.jsoup.nodes.o f117177b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private org.jsoup.nodes.o f117178c;

        @Override // org.jsoup.select.o
        public void a(v vVar, int i10) {
            if ((vVar instanceof org.jsoup.nodes.o) && a.this.f117175a.i(vVar.w0())) {
                this.f117178c = this.f117178c.h3();
            }
        }

        @Override // org.jsoup.select.o
        public void c(v vVar, int i10) {
            if (!(vVar instanceof org.jsoup.nodes.o)) {
                if (vVar instanceof b0) {
                    this.f117178c.o1(new b0(((b0) vVar).n1()));
                    return;
                } else if (!(vVar instanceof e) || !a.this.f117175a.i(vVar.D0().w0())) {
                    this.f117176a++;
                    return;
                } else {
                    this.f117178c.o1(new e(((e) vVar).m1()));
                    return;
                }
            }
            org.jsoup.nodes.o oVar = (org.jsoup.nodes.o) vVar;
            if (!a.this.f117175a.i(oVar.w0())) {
                if (vVar != this.f117177b) {
                    this.f117176a++;
                }
            } else {
                c cVarE = a.this.e(oVar);
                org.jsoup.nodes.o oVar2 = cVarE.f117180a;
                this.f117178c.o1(oVar2);
                this.f117176a += cVarE.f117181b;
                this.f117178c = oVar2;
            }
        }

        private b(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
            this.f117176a = 0;
            this.f117177b = oVar;
            this.f117178c = oVar2;
        }
    }

    /* JADX INFO: compiled from: Cleaner.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        org.jsoup.nodes.o f117180a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f117181b;

        c(org.jsoup.nodes.o oVar, int i10) {
            this.f117180a = oVar;
            this.f117181b = i10;
        }
    }

    public a(org.jsoup.safety.b bVar) {
        k.q(bVar);
        this.f117175a = bVar;
    }

    private int d(org.jsoup.nodes.o oVar, org.jsoup.nodes.o oVar2) {
        b bVar = new b(oVar, oVar2);
        n.c(bVar, oVar);
        return bVar.f117176a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public c e(org.jsoup.nodes.o oVar) {
        org.jsoup.nodes.o oVarX0 = oVar.X0();
        String strX3 = oVar.X3();
        org.jsoup.nodes.b bVarN = oVarX0.n();
        oVarX0.J();
        int i10 = 0;
        for (org.jsoup.nodes.a aVar : oVar.n()) {
            if (this.f117175a.h(strX3, oVar, aVar)) {
                bVarN.f0(aVar);
            } else {
                i10++;
            }
        }
        org.jsoup.nodes.b bVarG = this.f117175a.g(strX3);
        if (oVar.o0("a") && bVarG.x("rel").equals("nofollow")) {
            String strB = oVar.b("href");
            String strQ = oVar.q();
            if (!strB.isEmpty() && !strQ.isEmpty() && strB.startsWith(strQ)) {
                bVarG.j0("rel");
            }
        }
        bVarN.i(bVarG);
        oVarX0.n().i(bVarN);
        return new c(oVarX0, i10);
    }

    public f c(f fVar) {
        k.q(fVar);
        f fVarV4 = f.v4(fVar.q());
        d(fVar.m4(), fVarV4.m4());
        fVarV4.G4(fVar.E4().clone());
        return fVarV4;
    }

    public boolean f(f fVar) {
        k.q(fVar);
        return d(fVar.m4(), f.v4(fVar.q()).m4()) == 0 && fVar.B4().B().isEmpty();
    }

    public boolean g(String str) {
        String str2 = this.f117175a.m() ? "https://dummy.example/" : "";
        f fVarV4 = f.v4(str2);
        f fVarV42 = f.v4(str2);
        p pVarF = p.f(1);
        fVarV42.m4().T2(0, r.l(str, fVarV42.m4(), str2, pVarF));
        return d(fVarV42.m4(), fVarV4.m4()) == 0 && pVarF.isEmpty();
    }
}