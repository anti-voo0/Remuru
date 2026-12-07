package com.amap.api.services.busline;

import android.content.Context;
import com.amap.api.col.s.w;
import com.amap.api.services.core.AMapException;

/* JADX INFO: compiled from: BusStationSearch.java */
/* JADX INFO: loaded from: classes3.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private t4.b f71819a;

    /* JADX INFO: compiled from: BusStationSearch.java */
    public interface a {
        void a(e eVar, int i10);
    }

    public f(Context context, d dVar) {
        if (this.f71819a == null) {
            try {
                this.f71819a = new w(context, dVar);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    public d a() {
        t4.b bVar = this.f71819a;
        if (bVar != null) {
            return bVar.a();
        }
        return null;
    }

    public e b() throws AMapException {
        t4.b bVar = this.f71819a;
        if (bVar != null) {
            return bVar.b();
        }
        return null;
    }

    public void c() {
        t4.b bVar = this.f71819a;
        if (bVar != null) {
            bVar.e();
        }
    }

    public void d(a aVar) {
        t4.b bVar = this.f71819a;
        if (bVar != null) {
            bVar.c(aVar);
        }
    }

    public void e(d dVar) {
        t4.b bVar = this.f71819a;
        if (bVar != null) {
            bVar.d(dVar);
        }
    }
}