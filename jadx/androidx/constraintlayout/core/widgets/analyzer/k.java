package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.analyzer.f;
import java.util.Iterator;

/* JADX INFO: compiled from: HelperReferences.java */
/* JADX INFO: loaded from: classes2.dex */
class k extends p {
    k(androidx.constraintlayout.core.widgets.e eVar) {
        super(eVar);
    }

    private void u(f fVar) {
        this.f39930h.f39879k.add(fVar);
        fVar.f39880l.add(this.f39930h);
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.p, androidx.constraintlayout.core.widgets.analyzer.d
    public void a(d dVar) {
        androidx.constraintlayout.core.widgets.a aVar = (androidx.constraintlayout.core.widgets.a) this.f39924b;
        int iQ2 = aVar.q2();
        Iterator<f> it = this.f39930h.f39880l.iterator();
        int i10 = 0;
        int i11 = -1;
        while (it.hasNext()) {
            int i12 = it.next().f39875g;
            if (i11 == -1 || i12 < i11) {
                i11 = i12;
            }
            if (i10 < i12) {
                i10 = i12;
            }
        }
        if (iQ2 == 0 || iQ2 == 2) {
            this.f39930h.e(aVar.r2() + i11);
        } else {
            this.f39930h.e(aVar.r2() + i10);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.p
    void d() {
        androidx.constraintlayout.core.widgets.e eVar = this.f39924b;
        if (eVar instanceof androidx.constraintlayout.core.widgets.a) {
            this.f39930h.f39870b = true;
            androidx.constraintlayout.core.widgets.a aVar = (androidx.constraintlayout.core.widgets.a) eVar;
            int iQ2 = aVar.q2();
            boolean zP2 = aVar.p2();
            int i10 = 0;
            if (iQ2 == 0) {
                this.f39930h.f39873e = f.a.LEFT;
                while (i10 < aVar.C1) {
                    androidx.constraintlayout.core.widgets.e eVar2 = aVar.B1[i10];
                    if (zP2 || eVar2.l0() != 8) {
                        f fVar = eVar2.f40003e.f39930h;
                        fVar.f39879k.add(this.f39930h);
                        this.f39930h.f39880l.add(fVar);
                    }
                    i10++;
                }
                u(this.f39924b.f40003e.f39930h);
                u(this.f39924b.f40003e.f39931i);
                return;
            }
            if (iQ2 == 1) {
                this.f39930h.f39873e = f.a.RIGHT;
                while (i10 < aVar.C1) {
                    androidx.constraintlayout.core.widgets.e eVar3 = aVar.B1[i10];
                    if (zP2 || eVar3.l0() != 8) {
                        f fVar2 = eVar3.f40003e.f39931i;
                        fVar2.f39879k.add(this.f39930h);
                        this.f39930h.f39880l.add(fVar2);
                    }
                    i10++;
                }
                u(this.f39924b.f40003e.f39930h);
                u(this.f39924b.f40003e.f39931i);
                return;
            }
            if (iQ2 == 2) {
                this.f39930h.f39873e = f.a.TOP;
                while (i10 < aVar.C1) {
                    androidx.constraintlayout.core.widgets.e eVar4 = aVar.B1[i10];
                    if (zP2 || eVar4.l0() != 8) {
                        f fVar3 = eVar4.f40005f.f39930h;
                        fVar3.f39879k.add(this.f39930h);
                        this.f39930h.f39880l.add(fVar3);
                    }
                    i10++;
                }
                u(this.f39924b.f40005f.f39930h);
                u(this.f39924b.f40005f.f39931i);
                return;
            }
            if (iQ2 != 3) {
                return;
            }
            this.f39930h.f39873e = f.a.BOTTOM;
            while (i10 < aVar.C1) {
                androidx.constraintlayout.core.widgets.e eVar5 = aVar.B1[i10];
                if (zP2 || eVar5.l0() != 8) {
                    f fVar4 = eVar5.f40005f.f39931i;
                    fVar4.f39879k.add(this.f39930h);
                    this.f39930h.f39880l.add(fVar4);
                }
                i10++;
            }
            u(this.f39924b.f40005f.f39930h);
            u(this.f39924b.f40005f.f39931i);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.p
    public void e() {
        androidx.constraintlayout.core.widgets.e eVar = this.f39924b;
        if (eVar instanceof androidx.constraintlayout.core.widgets.a) {
            int iQ2 = ((androidx.constraintlayout.core.widgets.a) eVar).q2();
            if (iQ2 == 0 || iQ2 == 1) {
                this.f39924b.g2(this.f39930h.f39875g);
            } else {
                this.f39924b.h2(this.f39930h.f39875g);
            }
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.p
    void f() {
        this.f39925c = null;
        this.f39930h.c();
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.p
    void n() {
        this.f39930h.f39878j = false;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.p
    boolean p() {
        return false;
    }
}