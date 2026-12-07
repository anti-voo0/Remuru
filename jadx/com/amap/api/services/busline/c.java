package com.amap.api.services.busline;

import android.content.Context;
import com.amap.api.col.s.v;
import com.amap.api.services.core.AMapException;

/* JADX INFO: compiled from: BusLineSearch.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f71807b = "all";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f71808c = "base";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private t4.a f71809a;

    /* JADX INFO: compiled from: BusLineSearch.java */
    public interface a {
        void a(b bVar, int i10);
    }

    public c(Context context, com.amap.api.services.busline.a aVar) {
        this.f71809a = null;
        try {
            this.f71809a = new v(context, aVar);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public com.amap.api.services.busline.a a() {
        t4.a aVar = this.f71809a;
        if (aVar != null) {
            return aVar.a();
        }
        return null;
    }

    public b b() throws AMapException {
        t4.a aVar = this.f71809a;
        if (aVar != null) {
            return aVar.d();
        }
        return null;
    }

    public void c() {
        t4.a aVar = this.f71809a;
        if (aVar != null) {
            aVar.e();
        }
    }

    public void d(a aVar) {
        t4.a aVar2 = this.f71809a;
        if (aVar2 != null) {
            aVar2.b(aVar);
        }
    }

    public void e(com.amap.api.services.busline.a aVar) {
        t4.a aVar2 = this.f71809a;
        if (aVar2 != null) {
            aVar2.c(aVar);
        }
    }
}