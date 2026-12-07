package com.amap.api.services.district;

import android.content.Context;
import com.amap.api.col.s.z;
import com.amap.api.services.core.AMapException;
import t4.e;

/* JADX INFO: compiled from: DistrictSearch.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f71990a;

    /* JADX INFO: renamed from: com.amap.api.services.district.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DistrictSearch.java */
    public interface InterfaceC0716a {
        void a(DistrictResult districtResult);
    }

    public a(Context context) {
        if (this.f71990a == null) {
            try {
                this.f71990a = new z(context);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    public DistrictSearchQuery a() {
        e eVar = this.f71990a;
        if (eVar != null) {
            return eVar.a();
        }
        return null;
    }

    public DistrictResult b() throws AMapException {
        e eVar = this.f71990a;
        if (eVar != null) {
            return eVar.d();
        }
        return null;
    }

    public void c() {
        e eVar = this.f71990a;
        if (eVar != null) {
            eVar.e();
        }
    }

    public void d() {
        e eVar = this.f71990a;
        if (eVar != null) {
            eVar.f();
        }
    }

    public void e(InterfaceC0716a interfaceC0716a) {
        e eVar = this.f71990a;
        if (eVar != null) {
            eVar.b(interfaceC0716a);
        }
    }

    public void f(DistrictSearchQuery districtSearchQuery) {
        e eVar = this.f71990a;
        if (eVar != null) {
            eVar.c(districtSearchQuery);
        }
    }
}