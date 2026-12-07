package com.amap.api.col.s;

import com.amap.api.col.s.b2;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: LogUpdateRequest.java */
/* JADX INFO: loaded from: classes3.dex */
public final class h1 extends r0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private byte[] f71117m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f71118n;

    public h1(byte[] bArr, String str) {
        this.f71118n = "1";
        this.f71117m = (byte[]) bArr.clone();
        this.f71118n = str;
        e(b2.a.SINGLE);
        g(b2.c.HTTP);
    }

    @Override // com.amap.api.col.s.b2
    public final boolean j() {
        return false;
    }

    @Override // com.amap.api.col.s.b2
    public final Map<String, String> n() {
        return null;
    }

    @Override // com.amap.api.col.s.b2
    public final Map<String, String> o() {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/zip");
        map.put("Content-Length", String.valueOf(this.f71117m.length));
        return map;
    }

    @Override // com.amap.api.col.s.b2
    public final byte[] p() {
        return this.f71117m;
    }

    @Override // com.amap.api.col.s.b2
    public final String q() {
        String strU = u0.u(e1.f71009b);
        String str = this.f71118n;
        byte[] bArrP = u0.p(e1.f71008a);
        byte[] bArr = new byte[bArrP.length + 50];
        System.arraycopy(this.f71117m, 0, bArr, 0, 50);
        System.arraycopy(bArrP, 0, bArr, 50, bArrP.length);
        return String.format(strU, "1", str, "1", "open", s0.b(bArr));
    }
}