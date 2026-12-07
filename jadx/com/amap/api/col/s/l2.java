package com.amap.api.col.s;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: ByteJoinDataStrategy.java */
/* JADX INFO: loaded from: classes3.dex */
public final class l2 extends r2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ByteArrayOutputStream f71266c;

    public l2() {
        this.f71266c = new ByteArrayOutputStream();
    }

    @Override // com.amap.api.col.s.r2
    protected final byte[] b(byte[] bArr) {
        byte[] byteArray = this.f71266c.toByteArray();
        try {
            this.f71266c.close();
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        this.f71266c = new ByteArrayOutputStream();
        return byteArray;
    }

    @Override // com.amap.api.col.s.r2
    public final void c(byte[] bArr) {
        try {
            this.f71266c.write(bArr);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public l2(r2 r2Var) {
        super(r2Var);
        this.f71266c = new ByteArrayOutputStream();
    }
}