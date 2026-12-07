package com.loc;

/* JADX INFO: compiled from: LogJsonDataStrategy.java */
/* JADX INFO: loaded from: classes5.dex */
public final class ch extends ck {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private StringBuilder f91867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f91868b;

    public ch() {
        this.f91867a = new StringBuilder();
        this.f91868b = true;
    }

    @Override // com.loc.ck
    protected final byte[] a(byte[] bArr) {
        byte[] bArrA = y.a(this.f91867a.toString());
        this.f91873d = bArrA;
        this.f91868b = true;
        StringBuilder sb2 = this.f91867a;
        sb2.delete(0, sb2.length());
        return bArrA;
    }

    @Override // com.loc.ck
    public final void b(byte[] bArr) {
        String strA = y.a(bArr);
        if (this.f91868b) {
            this.f91868b = false;
        } else {
            this.f91867a.append(",");
        }
        androidx.concurrent.futures.a.a(this.f91867a, "{\"log\":\"", strA, "\"}");
    }

    public ch(ck ckVar) {
        super(ckVar);
        this.f91867a = new StringBuilder();
        this.f91868b = true;
    }
}