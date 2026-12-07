package com.amap.api.col.s;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import com.amap.api.col.s.n3;
import com.amap.api.services.busline.f;
import com.amap.api.services.core.AMapException;
import java.util.ArrayList;

/* JADX INFO: compiled from: BusStationSearchCore.java */
/* JADX INFO: loaded from: classes3.dex */
public final class w implements t4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f71502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f.a f71503b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.amap.api.services.busline.d f71504c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.amap.api.services.busline.d f71505d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f71507f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList<com.amap.api.services.busline.e> f71506e = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Handler f71508g = n3.a();

    /* JADX INFO: compiled from: BusStationSearchCore.java */
    final class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Message messageObtainMessage = n3.a().obtainMessage();
            try {
                try {
                    messageObtainMessage.arg1 = 7;
                    n3.b bVar = new n3.b();
                    bVar.f71317b = w.this.f71503b;
                    messageObtainMessage.obj = bVar;
                    com.amap.api.services.busline.e eVarB = w.this.b();
                    messageObtainMessage.what = 1000;
                    bVar.f71316a = eVarB;
                } catch (AMapException e10) {
                    messageObtainMessage.what = e10.b();
                }
            } finally {
                w.this.f71508g.sendMessage(messageObtainMessage);
            }
        }
    }

    public w(Context context, com.amap.api.services.busline.d dVar) {
        this.f71502a = context.getApplicationContext();
        this.f71504c = dVar;
    }

    @Override // t4.b
    public final com.amap.api.services.busline.d a() {
        return this.f71504c;
    }

    @Override // t4.b
    public final com.amap.api.services.busline.e b() throws AMapException {
        int i10;
        try {
            l3.d(this.f71502a);
            com.amap.api.services.busline.d dVar = this.f71504c;
            if (dVar == null || d3.i(dVar.e())) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            int i11 = 0;
            if (!this.f71504c.j(this.f71505d)) {
                this.f71505d = this.f71504c.clone();
                this.f71507f = 0;
                ArrayList<com.amap.api.services.busline.e> arrayList = this.f71506e;
                if (arrayList != null) {
                    arrayList.clear();
                }
            }
            if (this.f71507f != 0) {
                int iC = this.f71504c.c();
                if (iC > this.f71507f || iC < 0) {
                    throw new IllegalArgumentException("page out of range");
                }
                com.amap.api.services.busline.e eVar = this.f71506e.get(iC);
                if (eVar != null) {
                    return eVar;
                }
                com.amap.api.services.busline.e eVar2 = (com.amap.api.services.busline.e) new d2(this.f71502a, this.f71504c).H();
                this.f71506e.set(this.f71504c.c(), eVar2);
                return eVar2;
            }
            com.amap.api.services.busline.e eVar3 = (com.amap.api.services.busline.e) new d2(this.f71502a, this.f71504c).H();
            this.f71507f = eVar3.c();
            this.f71506e = new ArrayList<>();
            while (true) {
                i10 = this.f71507f;
                if (i11 > i10) {
                    break;
                }
                this.f71506e.add(null);
                i11++;
            }
            if (i10 > 0) {
                this.f71506e.set(this.f71504c.c(), eVar3);
            }
            return eVar3;
        } catch (AMapException e10) {
            d3.h(e10, "BusStationSearch", "searchBusStation");
            throw new AMapException(e10.d());
        } catch (Throwable th) {
            d3.h(th, "BusStationSearch", "searchBusStation");
            return null;
        }
    }

    @Override // t4.b
    public final void c(f.a aVar) {
        this.f71503b = aVar;
    }

    @Override // t4.b
    public final void d(com.amap.api.services.busline.d dVar) {
        if (dVar.j(this.f71504c)) {
            return;
        }
        this.f71504c = dVar;
    }

    @Override // t4.b
    public final void e() {
        try {
            o.a().b(new a());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}