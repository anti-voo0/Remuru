package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.analyzer.f;

/* JADX INFO: compiled from: DimensionDependency.java */
/* JADX INFO: loaded from: classes2.dex */
class g extends f {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f39881m;

    g(p pVar) {
        super(pVar);
        if (pVar instanceof l) {
            this.f39873e = f.a.HORIZONTAL_DIMENSION;
        } else {
            this.f39873e = f.a.VERTICAL_DIMENSION;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.f
    public void e(int i10) {
        if (this.f39878j) {
            return;
        }
        this.f39878j = true;
        this.f39875g = i10;
        for (d dVar : this.f39879k) {
            dVar.a(dVar);
        }
    }
}