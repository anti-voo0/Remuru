package com.google.crypto.tink.hybrid.internal;

import com.google.crypto.tink.hybrid.internal.c0;
import com.google.crypto.tink.subtle.w0;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: compiled from: X25519HpkeKem.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
final class e0 implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f85723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c0 f85724b;

    /* JADX INFO: compiled from: X25519HpkeKem.java */
    @y5.j
    private static final class b implements c0 {
        private b() {
        }

        @Override // com.google.crypto.tink.hybrid.internal.c0
        public c0.a a() throws GeneralSecurityException {
            byte[] bArrB = w0.b();
            return new c0.a(bArrB, w0.c(bArrB));
        }

        @Override // com.google.crypto.tink.hybrid.internal.c0
        public byte[] b(byte[] privateKey, byte[] publicKey) throws GeneralSecurityException {
            return w0.a(privateKey, publicKey);
        }

        b(a aVar) {
        }
    }

    e0(k hkdf) {
        c0 bVar;
        this.f85723a = hkdf;
        try {
            bVar = d0.c();
        } catch (GeneralSecurityException unused) {
            bVar = new b();
        }
        this.f85724b = bVar;
    }

    private byte[] g(byte[] dhSharedSecret, byte[] senderEphemeralPublicKey, byte[] recipientPublicKey) throws GeneralSecurityException {
        return j(dhSharedSecret, com.google.crypto.tink.subtle.h.d(senderEphemeralPublicKey, recipientPublicKey));
    }

    private byte[] h(byte[] dhSharedSecret, byte[] senderEphemeralPublicKey, byte[] recipientPublicKey, byte[] senderPublicKey) throws GeneralSecurityException {
        return j(dhSharedSecret, com.google.crypto.tink.subtle.h.d(senderEphemeralPublicKey, recipientPublicKey, senderPublicKey));
    }

    private byte[] j(byte[] dhSharedSecret, byte[] kemContext) throws GeneralSecurityException {
        byte[] bArrF = y.f(y.f85771c);
        k kVar = this.f85723a;
        return kVar.c(null, dhSharedSecret, "eae_prk", kemContext, "shared_secret", bArrF, kVar.g());
    }

    @Override // com.google.crypto.tink.hybrid.internal.q
    public r a(byte[] recipientPublicKey, t senderPrivateKey) throws GeneralSecurityException {
        c0.a aVarA = this.f85724b.a();
        return f(recipientPublicKey, aVarA.f85716a, aVarA.f85717b, senderPrivateKey);
    }

    @Override // com.google.crypto.tink.hybrid.internal.q
    public byte[] b(byte[] encapsulatedKey, t recipientPrivateKey, byte[] senderPublicKey) throws GeneralSecurityException {
        byte[] bArrD = recipientPrivateKey.a().d();
        return h(com.google.crypto.tink.subtle.h.d(this.f85724b.b(bArrD, encapsulatedKey), this.f85724b.b(bArrD, senderPublicKey)), encapsulatedKey, recipientPrivateKey.b().d(), senderPublicKey);
    }

    @Override // com.google.crypto.tink.hybrid.internal.q
    public r c(byte[] recipientPublicKey) throws GeneralSecurityException {
        c0.a aVarA = this.f85724b.a();
        return i(recipientPublicKey, aVarA.f85716a, aVarA.f85717b);
    }

    @Override // com.google.crypto.tink.hybrid.internal.q
    public byte[] d(byte[] encapsulatedKey, t recipientPrivateKey) throws GeneralSecurityException {
        return g(this.f85724b.b(recipientPrivateKey.a().d(), encapsulatedKey), encapsulatedKey, recipientPrivateKey.b().d());
    }

    @Override // com.google.crypto.tink.hybrid.internal.q
    public byte[] e() throws GeneralSecurityException {
        if (Arrays.equals(this.f85723a.b(), y.f85775g)) {
            return y.f85771c;
        }
        throw new GeneralSecurityException("Could not determine HPKE KEM ID");
    }

    r f(byte[] recipientPublicKey, byte[] ephemeralPrivateKey, byte[] ephemeralPublicKey, t senderPrivateKey) throws GeneralSecurityException {
        return new r(h(com.google.crypto.tink.subtle.h.d(this.f85724b.b(ephemeralPrivateKey, recipientPublicKey), this.f85724b.b(senderPrivateKey.a().d(), recipientPublicKey)), ephemeralPublicKey, recipientPublicKey, senderPrivateKey.b().d()), ephemeralPublicKey);
    }

    r i(byte[] recipientPublicKey, byte[] ephemeralPrivateKey, byte[] ephemeralPublicKey) throws GeneralSecurityException {
        return new r(g(this.f85724b.b(ephemeralPrivateKey, recipientPublicKey), ephemeralPublicKey, recipientPublicKey), ephemeralPublicKey);
    }
}