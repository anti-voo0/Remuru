package androidx.constraintlayout.core.dsl;

import androidx.constraintlayout.core.dsl.b;
import androidx.constraintlayout.core.dsl.c;
import androidx.constraintlayout.core.dsl.h;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: HChain.java */
/* JADX INFO: loaded from: classes2.dex */
public class f extends b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a f38651j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private a f38652k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private a f38653l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private a f38654m;

    /* JADX INFO: compiled from: HChain.java */
    public class a extends b.a {
        a(c.e eVar) {
            super(c.f.valueOf(eVar.name()));
        }
    }

    public f(String str) {
        super(str);
        this.f38651j = new a(c.e.LEFT);
        this.f38652k = new a(c.e.RIGHT);
        this.f38653l = new a(c.e.START);
        this.f38654m = new a(c.e.END);
        this.f38659b = new h.a(h.f38657f.get(h.b.HORIZONTAL_CHAIN));
    }

    public void A(c.d dVar, int i10, int i11) {
        a aVar = this.f38653l;
        aVar.f38608b = dVar;
        aVar.f38609c = i10;
        aVar.f38610d = i11;
        this.f38661d.put("start", aVar.toString());
    }

    public a l() {
        return this.f38654m;
    }

    public a m() {
        return this.f38651j;
    }

    public a n() {
        return this.f38652k;
    }

    public a o() {
        return this.f38653l;
    }

    public void p(c.d dVar) {
        q(dVar, 0);
    }

    public void q(c.d dVar, int i10) {
        r(dVar, i10, Integer.MIN_VALUE);
    }

    public void r(c.d dVar, int i10, int i11) {
        a aVar = this.f38654m;
        aVar.f38608b = dVar;
        aVar.f38609c = i10;
        aVar.f38610d = i11;
        this.f38661d.put("end", aVar.toString());
    }

    public void s(c.d dVar) {
        t(dVar, 0);
    }

    public void t(c.d dVar, int i10) {
        u(dVar, i10, Integer.MIN_VALUE);
    }

    public void u(c.d dVar, int i10, int i11) {
        a aVar = this.f38651j;
        aVar.f38608b = dVar;
        aVar.f38609c = i10;
        aVar.f38610d = i11;
        this.f38661d.put("left", aVar.toString());
    }

    public void v(c.d dVar) {
        w(dVar, 0);
    }

    public void w(c.d dVar, int i10) {
        x(dVar, i10, Integer.MIN_VALUE);
    }

    public void x(c.d dVar, int i10, int i11) {
        a aVar = this.f38652k;
        aVar.f38608b = dVar;
        aVar.f38609c = i10;
        aVar.f38610d = i11;
        this.f38661d.put("right", aVar.toString());
    }

    public void y(c.d dVar) {
        z(dVar, 0);
    }

    public void z(c.d dVar, int i10) {
        A(dVar, i10, Integer.MIN_VALUE);
    }

    public f(String str, String str2) {
        super(str);
        this.f38651j = new a(c.e.LEFT);
        this.f38652k = new a(c.e.RIGHT);
        this.f38653l = new a(c.e.START);
        this.f38654m = new a(c.e.END);
        this.f38660c = str2;
        this.f38659b = new h.a(h.f38657f.get(h.b.HORIZONTAL_CHAIN));
        Map<String, String> mapB = b();
        this.f38661d = mapB;
        if (((HashMap) mapB).containsKey("contains")) {
            t.a(this.f38661d.get("contains"), this.f38606h);
        }
    }
}