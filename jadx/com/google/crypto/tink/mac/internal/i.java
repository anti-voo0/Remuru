package com.google.crypto.tink.mac.internal;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: ChunkedAesCmacVerification.java */
/* JADX INFO: loaded from: classes5.dex */
final class i implements com.google.crypto.tink.mac.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x5.a f86419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f86420b;

    i(com.google.crypto.tink.mac.a key, byte[] tag) throws GeneralSecurityException {
        this.f86420b = new g(key);
        this.f86419a = x5.a.a(tag);
    }

    @Override // com.google.crypto.tink.mac.k
    public void a() throws GeneralSecurityException {
        if (!this.f86419a.equals(x5.a.a(this.f86420b.a()))) {
            throw new GeneralSecurityException("invalid MAC");
        }
    }

    @Override // com.google.crypto.tink.mac.k
    public void update(ByteBuffer data) throws GeneralSecurityException {
        this.f86420b.update(data);
    }
}