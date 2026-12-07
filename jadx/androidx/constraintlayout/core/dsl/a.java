package androidx.constraintlayout.core.dsl;

import androidx.constraintlayout.core.dsl.c;
import androidx.constraintlayout.core.dsl.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Barrier.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends h {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private c.f f38601g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f38602h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ArrayList<t> f38603i;

    public a(String str) {
        super(str, new h.a(h.f38657f.get(h.b.BARRIER)));
        this.f38601g = null;
        this.f38602h = Integer.MIN_VALUE;
        this.f38603i = new ArrayList<>();
    }

    public a g(t tVar) {
        this.f38603i.add(tVar);
        this.f38661d.put("contains", k());
        return this;
    }

    public a h(String str) {
        return g(t.g(str));
    }

    public c.f i() {
        return this.f38601g;
    }

    public int j() {
        return this.f38602h;
    }

    public String k() {
        if (this.f38603i.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder("[");
        ArrayList<t> arrayList = this.f38603i;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            t tVar = arrayList.get(i10);
            i10++;
            sb2.append(tVar.toString());
        }
        sb2.append("]");
        return sb2.toString();
    }

    public void l(c.f fVar) {
        this.f38601g = fVar;
        this.f38661d.put("direction", h.f38656e.get(fVar));
    }

    public void m(int i10) {
        this.f38602h = i10;
        this.f38661d.put("margin", String.valueOf(i10));
    }

    public a(String str, String str2) {
        super(str, new h.a(h.f38657f.get(h.b.BARRIER)), str2);
        this.f38601g = null;
        this.f38602h = Integer.MIN_VALUE;
        this.f38603i = new ArrayList<>();
        Map<String, String> mapB = b();
        this.f38661d = mapB;
        if (((HashMap) mapB).containsKey("contains")) {
            t.a(this.f38661d.get("contains"), this.f38603i);
        }
    }
}