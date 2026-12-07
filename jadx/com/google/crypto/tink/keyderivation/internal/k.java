package com.google.crypto.tink.keyderivation.internal;

import com.google.crypto.tink.internal.c0;
import com.google.crypto.tink.internal.z;
import com.google.crypto.tink.u0;
import com.google.crypto.tink.x0;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: PrfBasedKeyDeriver.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class k implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final com.google.crypto.tink.subtle.prf.c f86361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final com.google.crypto.tink.keyderivation.f f86362b;

    private k(com.google.crypto.tink.subtle.prf.c prf, com.google.crypto.tink.keyderivation.f key) {
        this.f86361a = prf;
        this.f86362b = key;
    }

    @com.google.crypto.tink.a
    public static a b(com.google.crypto.tink.keyderivation.f key) throws GeneralSecurityException {
        k kVar = new k((com.google.crypto.tink.subtle.prf.c) c0.c().b(key.g(), com.google.crypto.tink.subtle.prf.c.class), key);
        kVar.a(new byte[]{1});
        return kVar;
    }

    @Override // com.google.crypto.tink.keyderivation.internal.a
    @com.google.crypto.tink.a
    public x0 a(byte[] salt) throws GeneralSecurityException {
        return z.d().b(this.f86362b.f().b(), this.f86361a.a(salt), this.f86362b.b(), u0.a());
    }
}