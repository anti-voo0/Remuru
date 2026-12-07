package com.loc;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: ByteJoinDataStrategy.java */
/* JADX INFO: loaded from: classes5.dex */
public final class ce extends ck {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ByteArrayOutputStream f91861a;

    public ce() {
        this.f91861a = new ByteArrayOutputStream();
    }

    @Override // com.loc.ck
    protected final byte[] a(byte[] bArr) {
        byte[] byteArray = this.f91861a.toByteArray();
        try {
            this.f91861a.close();
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        this.f91861a = new ByteArrayOutputStream();
        return byteArray;
    }

    @Override // com.loc.ck
    public final void b(byte[] bArr) {
        try {
            this.f91861a.write(bArr);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public ce(ck ckVar) {
        super(ckVar);
        this.f91861a = new ByteArrayOutputStream();
    }
}