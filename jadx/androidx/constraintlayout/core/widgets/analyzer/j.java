package androidx.constraintlayout.core.widgets.analyzer;

/* JADX INFO: compiled from: GuidelineReference.java */
/* JADX INFO: loaded from: classes2.dex */
class j extends p {
    j(androidx.constraintlayout.core.widgets.e eVar) {
        super(eVar);
        eVar.f40003e.f();
        eVar.f40005f.f();
        this.f39928f = ((androidx.constraintlayout.core.widgets.h) eVar).o2();
    }

    private void u(f fVar) {
        this.f39930h.f39879k.add(fVar);
        fVar.f39880l.add(this.f39930h);
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.p, androidx.constraintlayout.core.widgets.analyzer.d
    public void a(d dVar) {
        f fVar = this.f39930h;
        if (fVar.f39871c && !fVar.f39878j) {
            f fVar2 = fVar.f39880l.get(0);
            this.f39930h.e((int) ((((androidx.constraintlayout.core.widgets.h) this.f39924b).s2() * fVar2.f39875g) + 0.5f));
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.p
    void d() {
        androidx.constraintlayout.core.widgets.h hVar = (androidx.constraintlayout.core.widgets.h) this.f39924b;
        int iP2 = hVar.p2();
        int iR2 = hVar.r2();
        if (hVar.o2() == 1) {
            if (iP2 != -1) {
                this.f39930h.f39880l.add(this.f39924b.f40000c0.f40003e.f39930h);
                this.f39924b.f40000c0.f40003e.f39930h.f39879k.add(this.f39930h);
                this.f39930h.f39874f = iP2;
            } else if (iR2 != -1) {
                this.f39930h.f39880l.add(this.f39924b.f40000c0.f40003e.f39931i);
                this.f39924b.f40000c0.f40003e.f39931i.f39879k.add(this.f39930h);
                this.f39930h.f39874f = -iR2;
            } else {
                f fVar = this.f39930h;
                fVar.f39870b = true;
                fVar.f39880l.add(this.f39924b.f40000c0.f40003e.f39931i);
                this.f39924b.f40000c0.f40003e.f39931i.f39879k.add(this.f39930h);
            }
            u(this.f39924b.f40003e.f39930h);
            u(this.f39924b.f40003e.f39931i);
            return;
        }
        if (iP2 != -1) {
            this.f39930h.f39880l.add(this.f39924b.f40000c0.f40005f.f39930h);
            this.f39924b.f40000c0.f40005f.f39930h.f39879k.add(this.f39930h);
            this.f39930h.f39874f = iP2;
        } else if (iR2 != -1) {
            this.f39930h.f39880l.add(this.f39924b.f40000c0.f40005f.f39931i);
            this.f39924b.f40000c0.f40005f.f39931i.f39879k.add(this.f39930h);
            this.f39930h.f39874f = -iR2;
        } else {
            f fVar2 = this.f39930h;
            fVar2.f39870b = true;
            fVar2.f39880l.add(this.f39924b.f40000c0.f40005f.f39931i);
            this.f39924b.f40000c0.f40005f.f39931i.f39879k.add(this.f39930h);
        }
        u(this.f39924b.f40005f.f39930h);
        u(this.f39924b.f40005f.f39931i);
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.p
    public void e() {
        if (((androidx.constraintlayout.core.widgets.h) this.f39924b).o2() == 1) {
            this.f39924b.g2(this.f39930h.f39875g);
        } else {
            this.f39924b.h2(this.f39930h.f39875g);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.p
    void f() {
        this.f39930h.c();
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.p
    void n() {
        this.f39930h.f39878j = false;
        this.f39931i.f39878j = false;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.p
    boolean p() {
        return false;
    }
}