package com.amap.api.col.s;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.route.DistanceResult;
import com.amap.api.services.route.DistanceSearch;

/* JADX INFO: compiled from: DistanceSearchCore.java */
/* JADX INFO: loaded from: classes3.dex */
public class y implements t4.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f71558d = "y";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f71559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Handler f71560b = n3.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DistanceSearch.a f71561c;

    /* JADX INFO: compiled from: DistanceSearchCore.java */
    final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DistanceSearch.DistanceQuery f71562a;

        a(DistanceSearch.DistanceQuery distanceQuery) {
            this.f71562a = distanceQuery;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Message messageObtainMessage = n3.a().obtainMessage();
            messageObtainMessage.what = 400;
            messageObtainMessage.arg1 = 16;
            Bundle bundle = new Bundle();
            DistanceResult distanceResultB = null;
            try {
                try {
                    distanceResultB = y.this.b(this.f71562a);
                    bundle.putInt("errorCode", 1000);
                } catch (AMapException e10) {
                    bundle.putInt("errorCode", e10.b());
                }
            } finally {
                messageObtainMessage.obj = y.this.f71561c;
                bundle.putParcelable("result", distanceResultB);
                messageObtainMessage.setData(bundle);
                y.this.f71560b.sendMessage(messageObtainMessage);
            }
        }
    }

    public y(Context context) {
        this.f71559a = context.getApplicationContext();
    }

    @Override // t4.d
    public void a(DistanceSearch.DistanceQuery distanceQuery) {
        o.a().b(new a(distanceQuery));
    }

    @Override // t4.d
    public DistanceResult b(DistanceSearch.DistanceQuery distanceQuery) throws AMapException {
        try {
            l3.d(this.f71559a);
            if (distanceQuery == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if (distanceQuery.c() == null || distanceQuery.f() == null || distanceQuery.f().size() <= 0) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            DistanceSearch.DistanceQuery distanceQueryClone = distanceQuery.clone();
            DistanceResult distanceResult = (DistanceResult) new e3(this.f71559a, distanceQueryClone).H();
            if (distanceResult == null) {
                return distanceResult;
            }
            distanceResult.c(distanceQueryClone);
            return distanceResult;
        } catch (AMapException e10) {
            d3.h(e10, f71558d, "calculateWalkRoute");
            throw e10;
        }
    }

    @Override // t4.d
    public void c(DistanceSearch.a aVar) {
        this.f71561c = aVar;
    }
}