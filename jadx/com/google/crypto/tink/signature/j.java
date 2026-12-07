package com.google.crypto.tink.signature;

import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: compiled from: Ed25519PrivateKey.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class j extends n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f87499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x5.c f87500b;

    private j(p publicKey, x5.c privateKeyBytes) {
        this.f87499a = publicKey;
        this.f87500b = privateKeyBytes;
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    @com.google.crypto.tink.a
    public static j g(p publicKey, x5.c privateKeyBytes) throws GeneralSecurityException {
        if (publicKey == null) {
            throw new GeneralSecurityException("Ed25519 key cannot be constructed without an Ed25519 public key");
        }
        if (privateKeyBytes.d() == 32) {
            if (Arrays.equals(publicKey.k().d(), com.google.crypto.tink.internal.e.v(com.google.crypto.tink.internal.e.j(privateKeyBytes.e(com.google.crypto.tink.u0.a()))))) {
                return new j(publicKey, privateKeyBytes);
            }
            throw new GeneralSecurityException("Ed25519 keys mismatch");
        }
        throw new GeneralSecurityException("Ed25519 key must be constructed with key of length 32 bytes, not " + privateKeyBytes.d());
    }

    @Override // com.google.crypto.tink.x0
    public boolean a(com.google.crypto.tink.x0 o10) {
        if (!(o10 instanceof j)) {
            return false;
        }
        j jVar = (j) o10;
        return jVar.f87499a.a(this.f87499a) && this.f87500b.b(jVar.f87500b);
    }

    @Override // com.google.crypto.tink.signature.n1, com.google.crypto.tink.x0
    /* JADX INFO: renamed from: c */
    public com.google.crypto.tink.o1 e() {
        return this.f87499a.j();
    }

    @Override // com.google.crypto.tink.signature.n1
    public l1 e() {
        return this.f87499a.j();
    }

    @Override // com.google.crypto.tink.signature.n1
    /* JADX INFO: renamed from: f */
    public o1 h() {
        return this.f87499a;
    }

    @Override // com.google.crypto.tink.signature.n1, com.google.crypto.tink.q1
    public com.google.crypto.tink.x0 h() {
        return this.f87499a;
    }

    public i i() {
        return this.f87499a.j();
    }

    @y5.t(allowedOnPath = ".*Test\\.java", allowlistAnnotations = {com.google.crypto.tink.a.class}, explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey", link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys")
    public x5.c j() {
        return this.f87500b;
    }

    public p k() {
        return this.f87499a;
    }
}