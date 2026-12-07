package com.google.crypto.tink.mac.internal;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: ChunkedHmacVerification.java */
/* JADX INFO: loaded from: classes5.dex */
final class l implements com.google.crypto.tink.mac.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x5.a f86427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j f86428b;

    l(com.google.crypto.tink.mac.m key, byte[] tag) throws GeneralSecurityException {
        this.f86428b = new j(key);
        this.f86427a = x5.a.a(tag);
    }

    @Override // com.google.crypto.tink.mac.k
    public void a() throws GeneralSecurityException {
        if (!this.f86427a.equals(x5.a.a(this.f86428b.a()))) {
            throw new GeneralSecurityException("invalid MAC");
        }
    }

    @Override // com.google.crypto.tink.mac.k
    public void update(ByteBuffer data) {
        this.f86428b.update(data);
    }
}