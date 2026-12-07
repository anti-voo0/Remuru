package com.amap.api.col.s;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.routepoisearch.RoutePOIItem;
import com.amap.api.services.routepoisearch.a;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: RoutePOISearchHandler.java */
/* JADX INFO: loaded from: classes3.dex */
public final class k extends c0<com.amap.api.services.routepoisearch.b, com.amap.api.services.routepoisearch.c> {

    /* JADX INFO: compiled from: RoutePOISearchHandler.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f71193a;

        static {
            int[] iArr = new int[a.b.values().length];
            f71193a = iArr;
            try {
                iArr[a.b.TypeGasStation.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f71193a[a.b.TypeMaintenanceStation.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f71193a[a.b.TypeATM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f71193a[a.b.TypeToilet.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f71193a[a.b.TypeFillingStation.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f71193a[a.b.TypeServiceArea.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public k(Context context, com.amap.api.services.routepoisearch.b bVar) {
        super(context, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.amap.api.col.s.c0, com.amap.api.col.s.a
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public com.amap.api.services.routepoisearch.c E(String str) throws AMapException {
        ArrayList<RoutePOIItem> arrayList = new ArrayList<>();
        try {
            arrayList = k3.J(new JSONObject(str));
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        return new com.amap.api.services.routepoisearch.c(arrayList, (com.amap.api.services.routepoisearch.b) this.f70897n);
    }

    @Override // com.amap.api.col.s.c0, com.amap.api.col.s.a
    protected final String G() {
        StringBuffer stringBuffer = new StringBuffer("key=");
        stringBuffer.append(k0.i(this.f70900q));
        stringBuffer.append("&range=");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(((com.amap.api.services.routepoisearch.b) this.f70897n).e());
        stringBuffer.append(sb2.toString());
        String str = "";
        try {
            switch (a.f71193a[((com.amap.api.services.routepoisearch.b) this.f70897n).f().ordinal()]) {
                case 1:
                    str = "010100";
                    break;
                case 2:
                    str = "030000";
                    break;
                case 3:
                    str = "160300";
                    break;
                case 4:
                    str = "200300";
                    break;
                case 5:
                    str = "010300";
                    break;
                case 6:
                    str = "180300";
                    break;
            }
        } catch (Exception unused) {
        }
        if (((com.amap.api.services.routepoisearch.b) this.f70897n).d() == null || ((com.amap.api.services.routepoisearch.b) this.f70897n).d().size() <= 0) {
            stringBuffer.append("&origin=");
            stringBuffer.append(d3.c(((com.amap.api.services.routepoisearch.b) this.f70897n).b()));
            stringBuffer.append("&destination=");
            stringBuffer.append(d3.c(((com.amap.api.services.routepoisearch.b) this.f70897n).g()));
            stringBuffer.append("&strategy=");
            StringBuilder sb3 = new StringBuilder();
            sb3.append(((com.amap.api.services.routepoisearch.b) this.f70897n).c());
            stringBuffer.append(sb3.toString());
        } else {
            stringBuffer.append("&polyline=");
            stringBuffer.append(d3.f(((com.amap.api.services.routepoisearch.b) this.f70897n).d(), ";"));
        }
        stringBuffer.append("&types=");
        stringBuffer.append(str);
        return stringBuffer.toString();
    }

    @Override // com.amap.api.col.s.b2
    public final String q() {
        return c3.b().concat("/place/route?");
    }
}