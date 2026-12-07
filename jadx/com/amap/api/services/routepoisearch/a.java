package com.amap.api.services.routepoisearch;

import android.content.Context;
import com.amap.api.col.s.g0;
import com.amap.api.services.core.AMapException;
import t4.j;

/* JADX INFO: compiled from: RoutePOISearch.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f72432b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f72433c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f72434d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f72435e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f72436f = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f72437g = 6;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f72438h = 7;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f72439i = 8;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f72440j = 9;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private j f72441a;

    /* JADX INFO: renamed from: com.amap.api.services.routepoisearch.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RoutePOISearch.java */
    public interface InterfaceC0720a {
        void a(c cVar, int i10);
    }

    /* JADX INFO: compiled from: RoutePOISearch.java */
    public enum b {
        TypeGasStation,
        TypeMaintenanceStation,
        TypeATM,
        TypeToilet,
        TypeFillingStation,
        TypeServiceArea
    }

    public a(Context context, com.amap.api.services.routepoisearch.b bVar) {
        if (this.f72441a == null) {
            try {
                this.f72441a = new g0(context, bVar);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    public c a() throws AMapException {
        j jVar = this.f72441a;
        if (jVar != null) {
            return jVar.c();
        }
        return null;
    }

    public void b() {
        j jVar = this.f72441a;
        if (jVar != null) {
            jVar.d();
        }
    }

    public void c(InterfaceC0720a interfaceC0720a) {
        j jVar = this.f72441a;
        if (jVar != null) {
            jVar.e(interfaceC0720a);
        }
    }

    public void d(com.amap.api.services.routepoisearch.b bVar) {
        j jVar = this.f72441a;
        if (jVar != null) {
            jVar.b(bVar);
        }
    }
}