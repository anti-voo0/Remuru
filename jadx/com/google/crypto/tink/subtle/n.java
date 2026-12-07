package com.google.crypto.tink.subtle;

import com.google.crypto.tink.hybrid.i;
import com.google.crypto.tink.hybrid.internal.c;
import com.google.crypto.tink.internal.h;
import com.google.crypto.tink.subtle.p;
import com.google.crypto.tink.subtle.s;
import java.security.GeneralSecurityException;
import java.security.interfaces.ECPublicKey;

/* JADX INFO: compiled from: EciesAeadHkdfHybridEncrypt.java */
/* JADX INFO: loaded from: classes5.dex */
public final class n implements com.google.crypto.tink.t0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final com.google.crypto.tink.internal.h<s.b, i.c> f87923g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final com.google.crypto.tink.internal.h<s.d, i.e> f87924h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f87925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f87926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f87927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s.d f87928d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c.d f87929e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte[] f87930f;

    static {
        h.b bVarA = com.google.crypto.tink.internal.h.a();
        bVarA.a(s.b.NIST_P256, i.c.f85682b);
        bVarA.a(s.b.NIST_P384, i.c.f85683c);
        bVarA.a(s.b.NIST_P521, i.c.f85684d);
        f87923g = bVarA.b();
        h.b bVarA2 = com.google.crypto.tink.internal.h.a();
        bVarA2.a(s.d.UNCOMPRESSED, i.e.f85694c);
        bVarA2.a(s.d.COMPRESSED, i.e.f85693b);
        bVarA2.a(s.d.DO_NOT_USE_CRUNCHY_UNCOMPRESSED, i.e.f85695d);
        f87924h = bVarA2.b();
    }

    private n(final ECPublicKey recipientPublicKey, final byte[] hkdfSalt, String hkdfHmacAlgo, s.d ecPointFormat, c.d dem, byte[] outputPrefix) throws GeneralSecurityException {
        s.a(recipientPublicKey);
        this.f87925a = new p(recipientPublicKey);
        this.f87927c = hkdfSalt;
        this.f87926b = hkdfHmacAlgo;
        this.f87928d = ecPointFormat;
        this.f87929e = dem;
        this.f87930f = outputPrefix;
    }

    @com.google.crypto.tink.a
    public static com.google.crypto.tink.t0 b(com.google.crypto.tink.hybrid.k key) throws GeneralSecurityException {
        ECPublicKey eCPublicKeyQ = s.q((s.b) f87923g.c(key.l().e()), key.j().getAffineX().toByteArray(), key.j().getAffineY().toByteArray());
        byte[] bArrD = new byte[0];
        if (key.l().i() != null) {
            bArrD = key.l().i().d();
        }
        return new n(eCPublicKeyQ, bArrD, c(key.l().g()), (s.d) f87924h.c(key.l().h()), com.google.crypto.tink.hybrid.internal.c.b(key.l()), key.d().d());
    }

    static final String c(i.d hash) throws GeneralSecurityException {
        if (hash.equals(i.d.f85687b)) {
            return "HmacSha1";
        }
        if (hash.equals(i.d.f85688c)) {
            return "HmacSha224";
        }
        if (hash.equals(i.d.f85689d)) {
            return "HmacSha256";
        }
        if (hash.equals(i.d.f85690e)) {
            return "HmacSha384";
        }
        if (hash.equals(i.d.f85691f)) {
            return "HmacSha512";
        }
        throw new GeneralSecurityException("hash unsupported for EciesAeadHkdf: " + hash);
    }

    @Override // com.google.crypto.tink.t0
    public byte[] a(final byte[] plaintext, final byte[] contextInfo) throws GeneralSecurityException {
        p.a aVarA = this.f87925a.a(this.f87926b, this.f87927c, contextInfo, this.f87929e.c(), this.f87928d);
        return this.f87929e.a(aVarA.b(), this.f87930f, aVarA.a(), plaintext);
    }
}