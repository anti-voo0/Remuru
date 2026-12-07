package com.google.crypto.tink.hybrid.internal;

import com.google.crypto.tink.subtle.s;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;

/* JADX INFO: compiled from: NistCurvesHpkeKem.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
final class b0 implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s.b f85705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f85706b;

    /* JADX INFO: compiled from: NistCurvesHpkeKem.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f85707a;

        static {
            int[] iArr = new int[s.b.values().length];
            f85707a = iArr;
            try {
                iArr[s.b.NIST_P256.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f85707a[s.b.NIST_P384.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f85707a[s.b.NIST_P521.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private b0(k hkdf, s.b curve) {
        this.f85706b = hkdf;
        this.f85705a = curve;
    }

    private byte[] g(byte[] dhSharedSecret, byte[] senderEphemeralPublicKey, byte[] recipientPublicKey) throws GeneralSecurityException {
        return j(dhSharedSecret, com.google.crypto.tink.subtle.h.d(senderEphemeralPublicKey, recipientPublicKey));
    }

    private byte[] h(byte[] dhSharedSecret, byte[] senderEphemeralPublicKey, byte[] recipientPublicKey, byte[] senderPublicKey) throws GeneralSecurityException {
        return j(dhSharedSecret, com.google.crypto.tink.subtle.h.d(senderEphemeralPublicKey, recipientPublicKey, senderPublicKey));
    }

    private byte[] j(byte[] dhSharedSecret, byte[] kemContext) throws GeneralSecurityException {
        byte[] bArrF = y.f(e());
        k kVar = this.f85706b;
        return kVar.c(null, dhSharedSecret, "eae_prk", kemContext, "shared_secret", bArrF, kVar.g());
    }

    static b0 k(s.b curve) throws GeneralSecurityException {
        int i10 = a.f85707a[curve.ordinal()];
        if (i10 == 1) {
            return new b0(new k("HmacSha256"), s.b.NIST_P256);
        }
        if (i10 == 2) {
            return new b0(new k("HmacSha384"), s.b.NIST_P384);
        }
        if (i10 == 3) {
            return new b0(new k("HmacSha512"), s.b.NIST_P521);
        }
        throw new GeneralSecurityException("invalid curve type: " + curve);
    }

    @Override // com.google.crypto.tink.hybrid.internal.q
    public r a(byte[] recipientPublicKey, t senderPrivateKey) throws GeneralSecurityException {
        return f(recipientPublicKey, com.google.crypto.tink.subtle.s.k(this.f85705a), senderPrivateKey);
    }

    @Override // com.google.crypto.tink.hybrid.internal.q
    public byte[] b(byte[] encapsulatedKey, t recipientPrivateKey, byte[] senderPublicKey) throws GeneralSecurityException {
        ECPrivateKey eCPrivateKeyN = com.google.crypto.tink.subtle.s.n(this.f85705a, recipientPrivateKey.a().d());
        s.b bVar = this.f85705a;
        s.d dVar = s.d.UNCOMPRESSED;
        return h(com.google.crypto.tink.subtle.h.d(com.google.crypto.tink.subtle.s.b(eCPrivateKeyN, com.google.crypto.tink.subtle.s.p(bVar, dVar, encapsulatedKey)), com.google.crypto.tink.subtle.s.b(eCPrivateKeyN, com.google.crypto.tink.subtle.s.p(this.f85705a, dVar, senderPublicKey))), encapsulatedKey, recipientPrivateKey.b().d(), senderPublicKey);
    }

    @Override // com.google.crypto.tink.hybrid.internal.q
    public r c(byte[] recipientPublicKey) throws GeneralSecurityException {
        return i(recipientPublicKey, com.google.crypto.tink.subtle.s.k(this.f85705a));
    }

    @Override // com.google.crypto.tink.hybrid.internal.q
    public byte[] d(byte[] encapsulatedKey, t recipientPrivateKey) throws GeneralSecurityException {
        return g(com.google.crypto.tink.subtle.s.b(com.google.crypto.tink.subtle.s.n(this.f85705a, recipientPrivateKey.a().d()), com.google.crypto.tink.subtle.s.p(this.f85705a, s.d.UNCOMPRESSED, encapsulatedKey)), encapsulatedKey, recipientPrivateKey.b().d());
    }

    @Override // com.google.crypto.tink.hybrid.internal.q
    public byte[] e() throws GeneralSecurityException {
        int i10 = a.f85707a[this.f85705a.ordinal()];
        if (i10 == 1) {
            return y.f85772d;
        }
        if (i10 == 2) {
            return y.f85773e;
        }
        if (i10 == 3) {
            return y.f85774f;
        }
        throw new GeneralSecurityException("Could not determine HPKE KEM ID");
    }

    r f(byte[] recipientPublicKey, KeyPair senderEphemeralKeyPair, t senderPrivateKey) throws GeneralSecurityException {
        s.b bVar = this.f85705a;
        s.d dVar = s.d.UNCOMPRESSED;
        ECPublicKey eCPublicKeyP = com.google.crypto.tink.subtle.s.p(bVar, dVar, recipientPublicKey);
        byte[] bArrD = com.google.crypto.tink.subtle.h.d(com.google.crypto.tink.subtle.s.b((ECPrivateKey) senderEphemeralKeyPair.getPrivate(), eCPublicKeyP), com.google.crypto.tink.subtle.s.b(com.google.crypto.tink.subtle.s.n(this.f85705a, senderPrivateKey.a().d()), eCPublicKeyP));
        byte[] bArrE = com.google.crypto.tink.subtle.s.E(this.f85705a, dVar, ((ECPublicKey) senderEphemeralKeyPair.getPublic()).getW());
        return new r(h(bArrD, bArrE, recipientPublicKey, senderPrivateKey.b().d()), bArrE);
    }

    r i(byte[] recipientPublicKey, KeyPair senderEphemeralKeyPair) throws GeneralSecurityException {
        s.b bVar = this.f85705a;
        s.d dVar = s.d.UNCOMPRESSED;
        byte[] bArrB = com.google.crypto.tink.subtle.s.b((ECPrivateKey) senderEphemeralKeyPair.getPrivate(), com.google.crypto.tink.subtle.s.p(bVar, dVar, recipientPublicKey));
        byte[] bArrE = com.google.crypto.tink.subtle.s.E(this.f85705a, dVar, ((ECPublicKey) senderEphemeralKeyPair.getPublic()).getW());
        return new r(g(bArrB, bArrE, recipientPublicKey), bArrE);
    }
}