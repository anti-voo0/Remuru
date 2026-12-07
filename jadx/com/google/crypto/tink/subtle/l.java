package com.google.crypto.tink.subtle;

import com.google.crypto.tink.config.internal.c;
import com.google.crypto.tink.subtle.s;
import com.google.crypto.tink.subtle.w;
import com.google.crypto.tink.t1;
import java.security.GeneralSecurityException;
import java.security.interfaces.ECPublicKey;

/* JADX INFO: compiled from: EcdsaVerifyJce.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class l implements t1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c.b f87901b = c.b.ALGORITHM_REQUIRES_BORINGCRYPTO;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t1 f87902a;

    public l(final ECPublicKey publicKey, w.a hash, s.c encoding) throws GeneralSecurityException {
        this.f87902a = new com.google.crypto.tink.signature.internal.i(publicKey, hash, encoding);
    }

    public static t1 b(com.google.crypto.tink.signature.c key) throws GeneralSecurityException {
        return com.google.crypto.tink.signature.internal.i.b(key);
    }

    @Override // com.google.crypto.tink.t1
    public void a(final byte[] signature, final byte[] data) throws GeneralSecurityException {
        this.f87902a.a(signature, data);
    }
}