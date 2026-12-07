package com.amap.api.services.geocoder;

import android.content.Context;
import com.amap.api.col.s.a0;
import com.amap.api.services.core.AMapException;
import java.util.List;
import t4.f;

/* JADX INFO: compiled from: GeocodeSearch.java */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f72043b = "gps";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f72044c = "autonavi";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f72045d = "all";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f72046e = "base";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f f72047a;

    /* JADX INFO: compiled from: GeocodeSearch.java */
    public interface a {
        void a(e eVar, int i10);

        void b(b bVar, int i10);
    }

    public c(Context context) {
        if (this.f72047a == null) {
            try {
                this.f72047a = new a0(context);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    public final RegeocodeAddress a(d dVar) throws AMapException {
        f fVar = this.f72047a;
        if (fVar != null) {
            return fVar.a(dVar);
        }
        return null;
    }

    public final void b(d dVar) {
        f fVar = this.f72047a;
        if (fVar != null) {
            fVar.d(dVar);
        }
    }

    public final List<GeocodeAddress> c(com.amap.api.services.geocoder.a aVar) throws AMapException {
        f fVar = this.f72047a;
        if (fVar != null) {
            return fVar.b(aVar);
        }
        return null;
    }

    public final void d(com.amap.api.services.geocoder.a aVar) {
        f fVar = this.f72047a;
        if (fVar != null) {
            fVar.c(aVar);
        }
    }

    public final void e(a aVar) {
        f fVar = this.f72047a;
        if (fVar != null) {
            fVar.e(aVar);
        }
    }
}