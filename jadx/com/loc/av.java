package com.loc;

import com.loc.bu;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: LogUpdateRequest.java */
/* JADX INFO: loaded from: classes5.dex */
public final class av extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f91605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f91606b;

    public av(byte[] bArr, String str) {
        this.f91606b = "1";
        this.f91605a = (byte[]) bArr.clone();
        this.f91606b = str;
        a(bu.a.SINGLE);
        a(bu.c.HTTP);
    }

    @Override // com.loc.bu
    public final Map<String, String> a() {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/zip");
        map.put("Content-Length", String.valueOf(this.f91605a.length));
        return map;
    }

    @Override // com.loc.bu
    public final String b() {
        String strC = y.c(ah.f91519b);
        String str = this.f91606b;
        byte[] bArrA = y.a(ah.f91518a);
        byte[] bArr = new byte[bArrA.length + 50];
        System.arraycopy(this.f91605a, 0, bArr, 0, 50);
        System.arraycopy(bArrA, 0, bArr, 50, bArrA.length);
        return String.format(strC, "1", str, "1", "open", t.a(bArr));
    }

    @Override // com.loc.bu
    public final byte[] d() {
        return this.f91605a;
    }

    @Override // com.loc.bu
    public final Map<String, String> e() {
        return null;
    }

    @Override // com.loc.bu
    public final boolean h() {
        return false;
    }
}