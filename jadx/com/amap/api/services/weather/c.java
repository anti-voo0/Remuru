package com.amap.api.services.weather;

import android.content.Context;
import com.amap.api.col.s.j0;
import t4.m;

/* JADX INFO: compiled from: WeatherSearch.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private m f72479a;

    /* JADX INFO: compiled from: WeatherSearch.java */
    public interface a {
        void a(b bVar, int i10);

        void b(com.amap.api.services.weather.a aVar, int i10);
    }

    public c(Context context) {
        this.f72479a = null;
        try {
            this.f72479a = new j0(context);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public d a() {
        m mVar = this.f72479a;
        if (mVar != null) {
            return mVar.a();
        }
        return null;
    }

    public void b() {
        m mVar = this.f72479a;
        if (mVar != null) {
            mVar.d();
        }
    }

    public void c(a aVar) {
        m mVar = this.f72479a;
        if (mVar != null) {
            mVar.b(aVar);
        }
    }

    public void d(d dVar) {
        m mVar = this.f72479a;
        if (mVar != null) {
            mVar.c(dVar);
        }
    }
}