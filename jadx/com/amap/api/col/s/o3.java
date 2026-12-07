package com.amap.api.col.s;

import android.content.Context;
import com.amap.api.services.core.AMapException;

/* JADX INFO: compiled from: NearbyDeleteHandler.java */
/* JADX INFO: loaded from: classes3.dex */
public final class o3 extends c0<String, Integer> {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Context f71374t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private String f71375u;

    public o3(Context context, String str) {
        super(context, str);
        this.f71374t = context;
        this.f71375u = str;
    }

    @Override // com.amap.api.col.s.c0, com.amap.api.col.s.a
    protected final /* synthetic */ Object E(String str) throws AMapException {
        return 0;
    }

    @Override // com.amap.api.col.s.c0, com.amap.api.col.s.a
    protected final String G() {
        StringBuffer stringBuffer = new StringBuffer("key=");
        stringBuffer.append(k0.i(this.f71374t));
        stringBuffer.append("&userid=");
        stringBuffer.append(this.f71375u);
        return stringBuffer.toString();
    }

    @Override // com.amap.api.col.s.b2
    public final String q() {
        return c3.d().concat("/nearby/data/delete");
    }
}