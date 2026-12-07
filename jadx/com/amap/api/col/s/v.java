package com.amap.api.col.s;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import com.amap.api.col.s.n3;
import com.amap.api.services.busline.c;
import com.amap.api.services.core.AMapException;
import java.util.ArrayList;

/* JADX INFO: compiled from: BusLineSearchCore.java */
/* JADX INFO: loaded from: classes3.dex */
public final class v implements t4.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f71487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c.a f71488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.amap.api.services.busline.a f71489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.amap.api.services.busline.a f71490d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f71491e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList<com.amap.api.services.busline.b> f71492f = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Handler f71493g;

    /* JADX INFO: compiled from: BusLineSearchCore.java */
    final class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Message messageObtainMessage = n3.a().obtainMessage();
            try {
                try {
                    messageObtainMessage.arg1 = 3;
                    messageObtainMessage.what = 1000;
                    n3.a aVar = new n3.a();
                    messageObtainMessage.obj = aVar;
                    aVar.f71315b = v.this.f71488b;
                    aVar.f71314a = v.this.d();
                } catch (AMapException e10) {
                    messageObtainMessage.what = e10.b();
                }
            } finally {
                v.this.f71493g.sendMessage(messageObtainMessage);
            }
        }
    }

    public v(Context context, com.amap.api.services.busline.a aVar) {
        this.f71493g = null;
        this.f71487a = context.getApplicationContext();
        this.f71489c = aVar;
        if (aVar != null) {
            this.f71490d = aVar.clone();
        }
        this.f71493g = n3.a();
    }

    private boolean g(int i10) {
        return i10 < this.f71491e && i10 >= 0;
    }

    @Override // t4.a
    public final com.amap.api.services.busline.a a() {
        return this.f71489c;
    }

    @Override // t4.a
    public final void b(c.a aVar) {
        this.f71488b = aVar;
    }

    @Override // t4.a
    public final void c(com.amap.api.services.busline.a aVar) {
        if (this.f71489c.n(aVar)) {
            return;
        }
        this.f71489c = aVar;
        this.f71490d = aVar.clone();
    }

    @Override // t4.a
    public final com.amap.api.services.busline.b d() throws AMapException {
        com.amap.api.services.busline.a aVar;
        int i10;
        try {
            l3.d(this.f71487a);
            if (this.f71490d == null || (aVar = this.f71489c) == null || d3.i(aVar.g())) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            int i11 = 0;
            if (!this.f71489c.n(this.f71490d)) {
                this.f71490d = this.f71489c.clone();
                this.f71491e = 0;
                ArrayList<com.amap.api.services.busline.b> arrayList = this.f71492f;
                if (arrayList != null) {
                    arrayList.clear();
                }
            }
            if (this.f71491e != 0) {
                int iE = this.f71489c.e();
                if (!g(iE)) {
                    throw new IllegalArgumentException("page out of range");
                }
                com.amap.api.services.busline.b bVar = this.f71492f.get(iE);
                if (bVar != null) {
                    return bVar;
                }
                com.amap.api.services.busline.b bVar2 = (com.amap.api.services.busline.b) new d2(this.f71487a, this.f71489c).H();
                this.f71492f.set(this.f71489c.e(), bVar2);
                return bVar2;
            }
            com.amap.api.services.busline.b bVar3 = (com.amap.api.services.busline.b) new d2(this.f71487a, this.f71489c.clone()).H();
            this.f71492f = new ArrayList<>();
            while (true) {
                i10 = this.f71491e;
                if (i11 >= i10) {
                    break;
                }
                this.f71492f.add(null);
                i11++;
            }
            if (i10 >= 0 && g(this.f71489c.e())) {
                this.f71492f.set(this.f71489c.e(), bVar3);
            }
            return bVar3;
        } catch (AMapException e10) {
            d3.h(e10, "BusLineSearch", "searchBusLine");
            throw new AMapException(e10.d());
        }
    }

    @Override // t4.a
    public final void e() {
        try {
            o.a().b(new a());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}