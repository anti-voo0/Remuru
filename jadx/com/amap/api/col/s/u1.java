package com.amap.api.col.s;

import com.amap.api.col.s.b2;
import java.util.Map;

/* JADX INFO: compiled from: ADIURequest.java */
/* JADX INFO: loaded from: classes3.dex */
public final class u1 extends b2 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private byte[] f71476m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Map<String, String> f71477n;

    public u1(byte[] bArr, Map<String, String> map) {
        this.f71476m = bArr;
        this.f71477n = map;
        e(b2.a.SINGLE);
        g(b2.c.HTTPS);
    }

    @Override // com.amap.api.col.s.b2
    public final Map<String, String> n() {
        return this.f71477n;
    }

    @Override // com.amap.api.col.s.b2
    public final Map<String, String> o() {
        return null;
    }

    @Override // com.amap.api.col.s.b2
    public final byte[] p() {
        return this.f71476m;
    }

    @Override // com.amap.api.col.s.b2
    public final String q() {
        return "https://adiu.amap.com/ws/device/adius";
    }
}