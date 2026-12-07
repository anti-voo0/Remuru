package com.amap.api.col.s;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.amap.api.col.s.n3;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.routepoisearch.a;

/* JADX INFO: compiled from: RoutePOISearchCore.java */
/* JADX INFO: loaded from: classes3.dex */
public final class g0 implements t4.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.amap.api.services.routepoisearch.b f71060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f71061b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a.InterfaceC0720a f71062c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Handler f71063d;

    /* JADX INFO: compiled from: RoutePOISearchCore.java */
    final class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            n3.j jVar;
            Message messageObtainMessage = g0.this.f71063d.obtainMessage();
            messageObtainMessage.arg1 = 14;
            Bundle bundle = new Bundle();
            com.amap.api.services.routepoisearch.c cVarC = null;
            try {
                try {
                    cVarC = g0.this.c();
                    bundle.putInt("errorCode", 1000);
                    jVar = new n3.j();
                } catch (AMapException e10) {
                    bundle.putInt("errorCode", e10.b());
                    jVar = new n3.j();
                }
                jVar.f71333b = g0.this.f71062c;
                jVar.f71332a = cVarC;
                messageObtainMessage.obj = jVar;
                messageObtainMessage.setData(bundle);
                g0.this.f71063d.sendMessage(messageObtainMessage);
            } catch (Throwable th) {
                n3.j jVar2 = new n3.j();
                jVar2.f71333b = g0.this.f71062c;
                jVar2.f71332a = cVarC;
                messageObtainMessage.obj = jVar2;
                messageObtainMessage.setData(bundle);
                g0.this.f71063d.sendMessage(messageObtainMessage);
                throw th;
            }
        }
    }

    public g0(Context context, com.amap.api.services.routepoisearch.b bVar) {
        this.f71063d = null;
        this.f71061b = context;
        this.f71060a = bVar;
        this.f71063d = n3.a();
    }

    @Override // t4.j
    public final com.amap.api.services.routepoisearch.b a() {
        return this.f71060a;
    }

    @Override // t4.j
    public final void b(com.amap.api.services.routepoisearch.b bVar) {
        this.f71060a = bVar;
    }

    @Override // t4.j
    public final com.amap.api.services.routepoisearch.c c() throws AMapException {
        try {
            l3.d(this.f71061b);
            com.amap.api.services.routepoisearch.b bVar = this.f71060a;
            if (bVar == null || bVar.f() == null || (this.f71060a.b() == null && this.f71060a.g() == null && this.f71060a.d() == null)) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            return (com.amap.api.services.routepoisearch.c) new k(this.f71061b, (Object) this.f71060a.clone()).H();
        } catch (AMapException e10) {
            d3.h(e10, "RoutePOISearchCore", "searchRoutePOI");
            throw e10;
        }
    }

    @Override // t4.j
    public final void d() {
        o.a().b(new a());
    }

    @Override // t4.j
    public final void e(a.InterfaceC0720a interfaceC0720a) {
        this.f71062c = interfaceC0720a;
    }
}