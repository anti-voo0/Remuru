package com.google.crypto.tink.mac.internal;

import com.google.crypto.tink.config.internal.c;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: ChunkedHmacImpl.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class k implements com.google.crypto.tink.mac.i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c.b f86425b = c.b.ALGORITHM_REQUIRES_BORINGCRYPTO;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.crypto.tink.mac.m f86426a;

    public k(com.google.crypto.tink.mac.m key) throws GeneralSecurityException {
        if (!f86425b.a()) {
            throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
        this.f86426a = key;
    }

    @Override // com.google.crypto.tink.mac.i
    public com.google.crypto.tink.mac.k a(final byte[] tag) throws GeneralSecurityException {
        if (tag.length < this.f86426a.d().c()) {
            throw new GeneralSecurityException("Tag too short");
        }
        if (this.f86426a.d().equals(x5.a.b(tag, 0, this.f86426a.d().c()))) {
            return new l(this.f86426a, tag);
        }
        throw new GeneralSecurityException("Wrong tag prefix");
    }

    @Override // com.google.crypto.tink.mac.i
    public com.google.crypto.tink.mac.j b() throws GeneralSecurityException {
        return new j(this.f86426a);
    }
}