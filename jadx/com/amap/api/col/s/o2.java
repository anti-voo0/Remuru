package com.amap.api.col.s;

/* JADX INFO: compiled from: LogJsonDataStrategy.java */
/* JADX INFO: loaded from: classes3.dex */
public final class o2 extends r2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private StringBuilder f71372c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f71373d;

    public o2() {
        this.f71372c = new StringBuilder();
        this.f71373d = true;
    }

    @Override // com.amap.api.col.s.r2
    protected final byte[] b(byte[] bArr) {
        byte[] bArrP = u0.p(this.f71372c.toString());
        this.f71398b = bArrP;
        this.f71373d = true;
        StringBuilder sb2 = this.f71372c;
        sb2.delete(0, sb2.length());
        return bArrP;
    }

    @Override // com.amap.api.col.s.r2
    public final void c(byte[] bArr) {
        String strG = u0.g(bArr);
        if (this.f71373d) {
            this.f71373d = false;
        } else {
            this.f71372c.append(",");
        }
        androidx.concurrent.futures.a.a(this.f71372c, "{\"log\":\"", strG, "\"}");
    }

    public o2(r2 r2Var) {
        super(r2Var);
        this.f71372c = new StringBuilder();
        this.f71373d = true;
    }
}