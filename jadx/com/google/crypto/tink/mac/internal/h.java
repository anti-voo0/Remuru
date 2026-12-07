package com.google.crypto.tink.mac.internal;

import com.google.crypto.tink.config.internal.c;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: ChunkedAesCmacImpl.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class h implements com.google.crypto.tink.mac.i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c.b f86417b = c.b.ALGORITHM_NOT_FIPS;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.crypto.tink.mac.a f86418a;

    public h(com.google.crypto.tink.mac.a key) throws GeneralSecurityException {
        if (!f86417b.a()) {
            throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
        }
        this.f86418a = key;
    }

    @Override // com.google.crypto.tink.mac.i
    public com.google.crypto.tink.mac.k a(final byte[] tag) throws GeneralSecurityException {
        if (tag.length < this.f86418a.d().c()) {
            throw new GeneralSecurityException("Tag too short");
        }
        if (this.f86418a.d().equals(x5.a.b(tag, 0, this.f86418a.d().c()))) {
            return new i(this.f86418a, tag);
        }
        throw new GeneralSecurityException("Wrong tag prefix");
    }

    @Override // com.google.crypto.tink.mac.i
    public com.google.crypto.tink.mac.j b() throws GeneralSecurityException {
        return new g(this.f86418a);
    }
}