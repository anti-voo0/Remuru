package com.google.crypto.tink.subtle;

import com.google.crypto.tink.hybrid.internal.c;
import com.google.crypto.tink.subtle.s;
import java.security.GeneralSecurityException;
import java.security.interfaces.ECPrivateKey;
import java.util.Arrays;

/* JADX INFO: compiled from: EciesAeadHkdfHybridDecrypt.java */
/* JADX INFO: loaded from: classes5.dex */
public final class m implements com.google.crypto.tink.s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ECPrivateKey f87915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f87916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f87917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f87918d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final s.d f87919e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c.d f87920f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final byte[] f87921g;

    private m(final ECPrivateKey recipientPrivateKey, final byte[] hkdfSalt, String hkdfHmacAlgo, s.d ecPointFormat, c.d dem, byte[] outputPrefix) {
        this.f87915a = recipientPrivateKey;
        this.f87916b = new o(recipientPrivateKey);
        this.f87918d = hkdfSalt;
        this.f87917c = hkdfHmacAlgo;
        this.f87919e = ecPointFormat;
        this.f87920f = dem;
        this.f87921g = outputPrefix;
    }

    @com.google.crypto.tink.a
    public static com.google.crypto.tink.s0 a(com.google.crypto.tink.hybrid.j key) throws GeneralSecurityException {
        ECPrivateKey eCPrivateKeyN = s.n((s.b) n.f87923g.c(key.k().e()), com.google.crypto.tink.internal.a.b(key.j().c(com.google.crypto.tink.u0.a())));
        byte[] bArrD = new byte[0];
        if (key.k().i() != null) {
            bArrD = key.k().i().d();
        }
        return new m(eCPrivateKeyN, bArrD, n.c(key.k().g()), (s.d) n.f87924h.c(key.k().h()), com.google.crypto.tink.hybrid.internal.c.b(key.k()), key.d().d());
    }

    @Override // com.google.crypto.tink.s0
    public byte[] b(final byte[] ciphertext, final byte[] contextInfo) throws GeneralSecurityException {
        if (!com.google.crypto.tink.internal.w0.e(this.f87921g, ciphertext)) {
            throw new GeneralSecurityException("Invalid ciphertext (output prefix mismatch)");
        }
        int length = this.f87921g.length;
        int iH = s.h(this.f87915a.getParams().getCurve(), this.f87919e) + length;
        if (ciphertext.length < iH) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        return this.f87920f.b(this.f87916b.a(Arrays.copyOfRange(ciphertext, length, iH), this.f87917c, this.f87918d, contextInfo, this.f87920f.c(), this.f87919e), ciphertext, iH);
    }
}