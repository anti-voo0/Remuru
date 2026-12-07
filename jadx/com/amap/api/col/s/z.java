package com.amap.api.col.s;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.district.DistrictResult;
import com.amap.api.services.district.DistrictSearchQuery;
import com.amap.api.services.district.a;
import java.util.HashMap;

/* JADX INFO: compiled from: DistrictSearchCore.java */
/* JADX INFO: loaded from: classes3.dex */
public final class z implements t4.e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static HashMap<Integer, DistrictResult> f71628g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f71629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DistrictSearchQuery f71630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a.InterfaceC0716a f71631c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DistrictSearchQuery f71632d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f71633e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Handler f71634f = n3.a();

    /* JADX INFO: compiled from: DistrictSearchCore.java */
    final class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Message messageObtainMessage = n3.a().obtainMessage();
            DistrictResult districtResult = new DistrictResult();
            districtResult.h(z.this.f71630b);
            try {
                try {
                    try {
                        districtResult = z.this.d();
                        if (districtResult != null) {
                            districtResult.e(new AMapException());
                        }
                        messageObtainMessage.arg1 = 4;
                        messageObtainMessage.obj = z.this.f71631c;
                        Bundle bundle = new Bundle();
                        bundle.putParcelable("result", districtResult);
                        messageObtainMessage.setData(bundle);
                        if (z.this.f71634f != null) {
                            z.this.f71634f.sendMessage(messageObtainMessage);
                        }
                    } catch (AMapException e10) {
                        districtResult.e(e10);
                        messageObtainMessage.arg1 = 4;
                        messageObtainMessage.obj = z.this.f71631c;
                        Bundle bundle2 = new Bundle();
                        bundle2.putParcelable("result", districtResult);
                        messageObtainMessage.setData(bundle2);
                        if (z.this.f71634f == null) {
                            return;
                        }
                        z.this.f71634f.sendMessage(messageObtainMessage);
                    }
                } catch (Throwable th) {
                    d3.h(th, "DistrictSearch", "searchDistrictAnsyThrowable");
                    messageObtainMessage.arg1 = 4;
                    messageObtainMessage.obj = z.this.f71631c;
                    Bundle bundle3 = new Bundle();
                    bundle3.putParcelable("result", districtResult);
                    messageObtainMessage.setData(bundle3);
                    if (z.this.f71634f == null) {
                        return;
                    }
                    z.this.f71634f.sendMessage(messageObtainMessage);
                }
            } catch (Throwable th2) {
                messageObtainMessage.arg1 = 4;
                messageObtainMessage.obj = z.this.f71631c;
                Bundle bundle4 = new Bundle();
                bundle4.putParcelable("result", districtResult);
                messageObtainMessage.setData(bundle4);
                if (z.this.f71634f != null) {
                    z.this.f71634f.sendMessage(messageObtainMessage);
                }
                throw th2;
            }
        }
    }

    public z(Context context) {
        this.f71629a = context.getApplicationContext();
    }

    @Override // t4.e
    public final DistrictSearchQuery a() {
        return this.f71630b;
    }

    @Override // t4.e
    public final void b(a.InterfaceC0716a interfaceC0716a) {
        this.f71631c = interfaceC0716a;
    }

    @Override // t4.e
    public final void c(DistrictSearchQuery districtSearchQuery) {
        this.f71630b = districtSearchQuery;
    }

    @Override // t4.e
    public final DistrictResult d() throws AMapException {
        int i10;
        int i11;
        try {
            DistrictResult districtResult = new DistrictResult();
            l3.d(this.f71629a);
            if (this.f71630b == null) {
                this.f71630b = new DistrictSearchQuery();
            }
            districtResult.h(this.f71630b.clone());
            if (!this.f71630b.t(this.f71632d)) {
                this.f71633e = 0;
                this.f71632d = this.f71630b.clone();
                HashMap<Integer, DistrictResult> map = f71628g;
                if (map != null) {
                    map.clear();
                }
            }
            if (this.f71633e == 0) {
                DistrictResult districtResult2 = (DistrictResult) new f3(this.f71629a, (Object) this.f71630b.clone()).H();
                if (districtResult2 == null) {
                    return districtResult2;
                }
                this.f71633e = districtResult2.c();
                f71628g = new HashMap<>();
                DistrictSearchQuery districtSearchQuery = this.f71630b;
                if (districtSearchQuery != null && (i11 = this.f71633e) > 0 && i11 > districtSearchQuery.f()) {
                    f71628g.put(Integer.valueOf(this.f71630b.f()), districtResult2);
                }
                return districtResult2;
            }
            int iF = this.f71630b.f();
            if (iF >= this.f71633e || iF < 0) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            DistrictResult districtResult3 = f71628g.get(Integer.valueOf(iF));
            if (districtResult3 == null) {
                districtResult3 = (DistrictResult) new f3(this.f71629a, (Object) this.f71630b.clone()).H();
                DistrictSearchQuery districtSearchQuery2 = this.f71630b;
                if (districtSearchQuery2 != null && districtResult3 != null && (i10 = this.f71633e) > 0 && i10 > districtSearchQuery2.f()) {
                    f71628g.put(Integer.valueOf(this.f71630b.f()), districtResult3);
                }
            }
            return districtResult3;
        } catch (AMapException e10) {
            d3.h(e10, "DistrictSearch", "searchDistrict");
            throw e10;
        }
    }

    @Override // t4.e
    public final void e() {
        f();
    }

    @Override // t4.e
    public final void f() {
        try {
            o.a().b(new a());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}