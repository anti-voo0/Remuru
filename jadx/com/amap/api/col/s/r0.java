package com.amap.api.col.s;

import android.net.Uri;
import android.text.TextUtils;

/* JADX INFO: compiled from: IPV6Request.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class r0 extends b2 {
    @Override // com.amap.api.col.s.b2
    public String a() {
        if (TextUtils.isEmpty(q())) {
            return q();
        }
        String strQ = q();
        Uri uri = Uri.parse(strQ);
        if (uri.getAuthority().startsWith("dualstack-")) {
            return strQ;
        }
        if (uri.getAuthority().startsWith("restsdk.amap.com")) {
            return uri.buildUpon().authority("dualstack-arestapi.amap.com").build().toString();
        }
        return uri.buildUpon().authority("dualstack-" + uri.getAuthority()).build().toString();
    }
}