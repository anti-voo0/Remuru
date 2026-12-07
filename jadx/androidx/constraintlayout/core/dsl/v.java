package androidx.constraintlayout.core.dsl;

import androidx.constraintlayout.core.dsl.b;
import androidx.constraintlayout.core.dsl.c;
import androidx.constraintlayout.core.dsl.h;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: VChain.java */
/* JADX INFO: loaded from: classes2.dex */
public class v extends b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a f38762j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private a f38763k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private a f38764l;

    /* JADX INFO: compiled from: VChain.java */
    public class a extends b.a {
        a(c.h hVar) {
            super(c.f.valueOf(hVar.name()));
        }
    }

    public v(String str) {
        super(str);
        this.f38762j = new a(c.h.TOP);
        this.f38763k = new a(c.h.BOTTOM);
        this.f38764l = new a(c.h.BASELINE);
        this.f38659b = new h.a((String) h.f38657f.get(h.b.VERTICAL_CHAIN));
    }

    public a l() {
        return this.f38764l;
    }

    public a m() {
        return this.f38763k;
    }

    public a n() {
        return this.f38762j;
    }

    public void o(c.g gVar) {
        p(gVar, 0);
    }

    public void p(c.g gVar, int i10) {
        q(gVar, i10, Integer.MIN_VALUE);
    }

    public void q(c.g gVar, int i10, int i11) {
        a aVar = this.f38764l;
        aVar.f38608b = gVar;
        aVar.f38609c = i10;
        aVar.f38610d = i11;
        this.f38661d.put("baseline", aVar.toString());
    }

    public void r(c.g gVar) {
        s(gVar, 0);
    }

    public void s(c.g gVar, int i10) {
        t(gVar, i10, Integer.MIN_VALUE);
    }

    public void t(c.g gVar, int i10, int i11) {
        a aVar = this.f38763k;
        aVar.f38608b = gVar;
        aVar.f38609c = i10;
        aVar.f38610d = i11;
        this.f38661d.put("bottom", aVar.toString());
    }

    public void u(c.g gVar) {
        v(gVar, 0);
    }

    public void v(c.g gVar, int i10) {
        w(gVar, i10, Integer.MIN_VALUE);
    }

    public void w(c.g gVar, int i10, int i11) {
        a aVar = this.f38762j;
        aVar.f38608b = gVar;
        aVar.f38609c = i10;
        aVar.f38610d = i11;
        this.f38661d.put("top", aVar.toString());
    }

    public v(String str, String str2) {
        super(str);
        this.f38762j = new a(c.h.TOP);
        this.f38763k = new a(c.h.BOTTOM);
        this.f38764l = new a(c.h.BASELINE);
        this.f38660c = str2;
        this.f38659b = new h.a((String) h.f38657f.get(h.b.VERTICAL_CHAIN));
        Map mapB = b();
        this.f38661d = mapB;
        if (((HashMap) mapB).containsKey("contains")) {
            t.a((String) this.f38661d.get("contains"), this.f38606h);
        }
    }
}