package com.google.zxing;

import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: compiled from: Result.java */
/* JADX INFO: loaded from: classes5.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f90809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f90810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f90811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private p[] f90812d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f90813e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map<o, Object> f90814f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f90815g;

    public n(String str, byte[] bArr, p[] pVarArr, a aVar) {
        this(str, bArr, pVarArr, aVar, System.currentTimeMillis());
    }

    public void a(p[] pVarArr) {
        p[] pVarArr2 = this.f90812d;
        if (pVarArr2 == null) {
            this.f90812d = pVarArr;
            return;
        }
        if (pVarArr == null || pVarArr.length <= 0) {
            return;
        }
        p[] pVarArr3 = new p[pVarArr2.length + pVarArr.length];
        System.arraycopy(pVarArr2, 0, pVarArr3, 0, pVarArr2.length);
        System.arraycopy(pVarArr, 0, pVarArr3, pVarArr2.length, pVarArr.length);
        this.f90812d = pVarArr3;
    }

    public a b() {
        return this.f90813e;
    }

    public int c() {
        return this.f90811c;
    }

    public byte[] d() {
        return this.f90810b;
    }

    public Map<o, Object> e() {
        return this.f90814f;
    }

    public p[] f() {
        return this.f90812d;
    }

    public String g() {
        return this.f90809a;
    }

    public long h() {
        return this.f90815g;
    }

    public void i(Map<o, Object> map) {
        if (map != null) {
            Map<o, Object> map2 = this.f90814f;
            if (map2 == null) {
                this.f90814f = map;
            } else {
                map2.putAll(map);
            }
        }
    }

    public void j(o oVar, Object obj) {
        if (this.f90814f == null) {
            this.f90814f = new EnumMap(o.class);
        }
        this.f90814f.put(oVar, obj);
    }

    public String toString() {
        return this.f90809a;
    }

    public n(String str, byte[] bArr, p[] pVarArr, a aVar, long j10) {
        this(str, bArr, bArr == null ? 0 : bArr.length * 8, pVarArr, aVar, j10);
    }

    public n(String str, byte[] bArr, int i10, p[] pVarArr, a aVar, long j10) {
        this.f90809a = str;
        this.f90810b = bArr;
        this.f90811c = i10;
        this.f90812d = pVarArr;
        this.f90813e = aVar;
        this.f90814f = null;
        this.f90815g = j10;
    }
}