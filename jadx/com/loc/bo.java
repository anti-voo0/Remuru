package com.loc;

import com.loc.bu;
import java.util.Map;

/* JADX INFO: compiled from: ADIURequest.java */
/* JADX INFO: loaded from: classes5.dex */
public final class bo extends bu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f91690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, String> f91691b;

    public bo(byte[] bArr, Map<String, String> map) {
        this.f91690a = bArr;
        this.f91691b = map;
        a(bu.a.SINGLE);
        a(bu.c.HTTPS);
    }

    @Override // com.loc.bu
    public final Map<String, String> a() {
        return null;
    }

    @Override // com.loc.bu
    public final String b() {
        return "https://adiu.amap.com/ws/device/adius";
    }

    @Override // com.loc.bu
    public final byte[] d() {
        return this.f91690a;
    }

    @Override // com.loc.bu
    public final Map<String, String> e() {
        return this.f91691b;
    }
}