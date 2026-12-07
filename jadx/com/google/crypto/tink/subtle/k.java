package com.google.crypto.tink.subtle;

import com.google.crypto.tink.s1;
import com.google.crypto.tink.subtle.s;
import com.google.crypto.tink.subtle.w;
import java.security.GeneralSecurityException;
import java.security.interfaces.ECPrivateKey;

/* JADX INFO: compiled from: EcdsaSignJce.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class k implements s1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s1 f87887a;

    public k(final ECPrivateKey privateKey, w.a hash, s.c encoding) throws GeneralSecurityException {
        this.f87887a = new com.google.crypto.tink.signature.internal.h(privateKey, hash, encoding);
    }

    public static s1 b(com.google.crypto.tink.signature.b key) throws GeneralSecurityException {
        return com.google.crypto.tink.signature.internal.h.b(key);
    }

    @Override // com.google.crypto.tink.s1
    public byte[] a(final byte[] data) throws GeneralSecurityException {
        return this.f87887a.a(data);
    }
}