package com.amap.api.col.s;

import com.amap.api.col.s.e;
import com.amap.api.services.core.LatLonPoint;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: RequestCacheWorkerCheckDistance.java */
/* JADX INFO: loaded from: classes3.dex */
final class g extends f {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private double f71057j;

    /* JADX INFO: compiled from: RequestCacheWorkerCheckDistance.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        LatLonPoint f71058a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        double f71059b;

        public a(double d10, double d11, double d12) {
            this.f71058a = new LatLonPoint(d10, d11);
            this.f71059b = d12;
        }

        public final boolean a(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                LatLonPoint latLonPoint = this.f71058a;
                a aVar = (a) obj;
                if (latLonPoint == aVar.f71058a) {
                    return true;
                }
                if (latLonPoint != null && d3.b(latLonPoint, r3) <= aVar.f71059b) {
                    return true;
                }
            }
            return false;
        }
    }

    public g(String... strArr) {
        super(strArr);
        this.f71057j = 0.0d;
    }

    @Override // com.amap.api.col.s.f
    public final void c(e.a aVar) {
        super.c(aVar);
        if (aVar != null) {
            this.f71057j = aVar.h();
        }
    }

    @Override // com.amap.api.col.s.f
    protected final boolean f(LinkedHashMap<e.b, Object> linkedHashMap, e.b bVar) {
        String str;
        if (linkedHashMap != null && bVar != null) {
            if (bVar.f70987b == null) {
                return linkedHashMap.containsKey(bVar);
            }
            for (e.b bVar2 : linkedHashMap.keySet()) {
                if (bVar2 != null && (str = bVar2.f70986a) != null && str.equals(bVar.f70986a)) {
                    Object obj = bVar2.f70987b;
                    if ((obj instanceof a) && ((a) obj).a(bVar.f70987b)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.amap.api.col.s.f
    protected final Object g(LinkedHashMap<e.b, Object> linkedHashMap, e.b bVar) {
        String str;
        if (linkedHashMap != null && bVar != null) {
            if (bVar.f70987b == null) {
                return linkedHashMap.get(bVar);
            }
            for (e.b bVar2 : linkedHashMap.keySet()) {
                if (bVar2 != null && (str = bVar2.f70986a) != null && str.equals(bVar.f70986a)) {
                    Object obj = bVar2.f70987b;
                    if ((obj instanceof a) && ((a) obj).a(bVar.f70987b)) {
                        return linkedHashMap.get(bVar2);
                    }
                }
            }
        }
        return null;
    }

    @Override // com.amap.api.col.s.f
    protected final Object i(LinkedHashMap<e.b, Object> linkedHashMap, e.b bVar) {
        e.b next;
        String str;
        if (linkedHashMap != null && bVar != null) {
            if (bVar.f70987b == null) {
                return linkedHashMap.remove(bVar);
            }
            Iterator<e.b> it = linkedHashMap.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (next != null && (str = next.f70986a) != null && str.equals(bVar.f70986a)) {
                    Object obj = next.f70987b;
                    if ((obj instanceof a) && ((a) obj).a(bVar.f70987b)) {
                        break;
                    }
                }
            }
            if (next != null) {
                return linkedHashMap.remove(next);
            }
        }
        return null;
    }

    public final double j() {
        return this.f71057j;
    }
}