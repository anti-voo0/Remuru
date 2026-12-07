package androidx.constraintlayout.core.widgets.analyzer;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: DependencyNode.java */
/* JADX INFO: loaded from: classes2.dex */
public class f implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    p f39872d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f39874f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f39875g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f39869a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f39870b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f39871c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    a f39873e = a.UNKNOWN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f39876h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    g f39877i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f39878j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    List<d> f39879k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    List<f> f39880l = new ArrayList();

    /* JADX INFO: compiled from: DependencyNode.java */
    enum a {
        UNKNOWN,
        HORIZONTAL_DIMENSION,
        VERTICAL_DIMENSION,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        BASELINE
    }

    public f(p pVar) {
        this.f39872d = pVar;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.d
    public void a(d dVar) {
        Iterator<f> it = this.f39880l.iterator();
        while (it.hasNext()) {
            if (!it.next().f39878j) {
                return;
            }
        }
        this.f39871c = true;
        d dVar2 = this.f39869a;
        if (dVar2 != null) {
            dVar2.a(this);
        }
        if (this.f39870b) {
            this.f39872d.a(this);
            return;
        }
        f fVar = null;
        int i10 = 0;
        for (f fVar2 : this.f39880l) {
            if (!(fVar2 instanceof g)) {
                i10++;
                fVar = fVar2;
            }
        }
        if (fVar != null && i10 == 1 && fVar.f39878j) {
            g gVar = this.f39877i;
            if (gVar != null) {
                if (!gVar.f39878j) {
                    return;
                } else {
                    this.f39874f = this.f39876h * gVar.f39875g;
                }
            }
            e(fVar.f39875g + this.f39874f);
        }
        d dVar3 = this.f39869a;
        if (dVar3 != null) {
            dVar3.a(this);
        }
    }

    public void b(d dVar) {
        this.f39879k.add(dVar);
        if (this.f39878j) {
            dVar.a(dVar);
        }
    }

    public void c() {
        this.f39880l.clear();
        this.f39879k.clear();
        this.f39878j = false;
        this.f39875g = 0;
        this.f39871c = false;
        this.f39870b = false;
    }

    public String d() {
        String strY = this.f39872d.f39924b.y();
        a aVar = this.f39873e;
        StringBuilder sbA = androidx.camera.core.processing.util.e.a((aVar == a.LEFT || aVar == a.RIGHT) ? androidx.camera.core.k.a(strY, "_HORIZONTAL") : androidx.camera.core.k.a(strY, "_VERTICAL"), ":");
        sbA.append(this.f39873e.name());
        return sbA.toString();
    }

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

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f39872d.f39924b.y());
        sb2.append(":");
        sb2.append(this.f39873e);
        sb2.append("(");
        sb2.append(this.f39878j ? Integer.valueOf(this.f39875g) : "unresolved");
        sb2.append(") <t=");
        sb2.append(this.f39880l.size());
        sb2.append(":d=");
        sb2.append(this.f39879k.size());
        sb2.append(">");
        return sb2.toString();
    }
}