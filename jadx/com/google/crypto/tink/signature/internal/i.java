package com.google.crypto.tink.signature.internal;

import com.google.crypto.tink.config.internal.c;
import com.google.crypto.tink.internal.h;
import com.google.crypto.tink.internal.w0;
import com.google.crypto.tink.signature.a;
import com.google.crypto.tink.subtle.s;
import com.google.crypto.tink.subtle.u0;
import com.google.crypto.tink.subtle.w;
import com.google.crypto.tink.t1;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.Provider;
import java.security.Signature;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECPublicKeySpec;
import java.util.Arrays;

/* JADX INFO: compiled from: EcdsaVerifyJce.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class i implements t1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c.b f87417g = c.b.ALGORITHM_REQUIRES_BORINGCRYPTO;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final byte[] f87418h = new byte[0];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final byte[] f87419i = {0};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final com.google.crypto.tink.internal.h<w.a, a.d> f87420j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final com.google.crypto.tink.internal.h<s.c, a.e> f87421k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final com.google.crypto.tink.internal.h<s.b, a.c> f87422l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ECPublicKey f87423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f87424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s.c f87425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f87426d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f87427e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Provider f87428f;

    static {
        h.b bVarA = com.google.crypto.tink.internal.h.a();
        bVarA.a(w.a.SHA256, a.d.f87301b);
        bVarA.a(w.a.SHA384, a.d.f87302c);
        bVarA.a(w.a.SHA512, a.d.f87303d);
        f87420j = bVarA.b();
        h.b bVarA2 = com.google.crypto.tink.internal.h.a();
        bVarA2.a(s.c.IEEE_P1363, a.e.f87305b);
        bVarA2.a(s.c.DER, a.e.f87306c);
        f87421k = bVarA2.b();
        h.b bVarA3 = com.google.crypto.tink.internal.h.a();
        bVarA3.a(s.b.NIST_P256, a.c.f87296c);
        bVarA3.a(s.b.NIST_P384, a.c.f87297d);
        bVarA3.a(s.b.NIST_P521, a.c.f87298e);
        f87422l = bVarA3.b();
    }

    private i(final ECPublicKey publicKey, w.a hash, s.c encoding, byte[] outputPrefix, byte[] messageSuffix, Provider provider) throws GeneralSecurityException {
        if (!f87417g.a()) {
            throw new GeneralSecurityException("Can not use ECDSA in FIPS-mode, as BoringCrypto is not available.");
        }
        this.f87424b = u0.h(hash);
        this.f87423a = publicKey;
        this.f87425c = encoding;
        this.f87426d = outputPrefix;
        this.f87427e = messageSuffix;
        this.f87428f = provider;
    }

    @com.google.crypto.tink.a
    public static t1 b(com.google.crypto.tink.signature.c key) throws GeneralSecurityException {
        Provider providerB = com.google.crypto.tink.internal.c.b();
        return new i((ECPublicKey) (providerB != null ? KeyFactory.getInstance("EC", providerB) : com.google.crypto.tink.subtle.u.f88031h.a("EC")).generatePublic(new ECPublicKeySpec(key.i(), com.google.crypto.tink.subtle.s.m((s.b) f87422l.c(key.g().c())))), (w.a) f87420j.c(key.g().d()), (s.c) f87421k.c(key.g().e()), key.d().d(), key.g().f().equals(a.f.f87310d) ? f87419i : f87418h, providerB);
    }

    private Signature c(String signatureAlgorithm) throws GeneralSecurityException {
        Provider provider = this.f87428f;
        return provider != null ? Signature.getInstance(signatureAlgorithm, provider) : com.google.crypto.tink.subtle.u.f88027d.a(signatureAlgorithm);
    }

    private void d(final byte[] signature, final byte[] data) throws GeneralSecurityException {
        boolean zVerify;
        if (this.f87425c == s.c.IEEE_P1363) {
            if (signature.length != com.google.crypto.tink.subtle.s.j(this.f87423a.getParams().getCurve()) * 2) {
                throw new GeneralSecurityException("Invalid signature");
            }
            signature = com.google.crypto.tink.subtle.s.g(signature);
        }
        if (!com.google.crypto.tink.subtle.s.A(signature)) {
            throw new GeneralSecurityException("Invalid signature");
        }
        Signature signatureC = c(this.f87424b);
        signatureC.initVerify(this.f87423a);
        signatureC.update(data);
        byte[] bArr = this.f87427e;
        if (bArr.length > 0) {
            signatureC.update(bArr);
        }
        try {
            zVerify = signatureC.verify(signature);
        } catch (RuntimeException unused) {
            zVerify = false;
        }
        if (!zVerify) {
            throw new GeneralSecurityException("Invalid signature");
        }
    }

    @Override // com.google.crypto.tink.t1
    public void a(final byte[] signature, final byte[] data) throws GeneralSecurityException {
        byte[] bArr = this.f87426d;
        if (bArr.length == 0) {
            d(signature, data);
        } else {
            if (!w0.e(bArr, signature)) {
                throw new GeneralSecurityException("Invalid signature (output prefix mismatch)");
            }
            d(Arrays.copyOfRange(signature, this.f87426d.length, signature.length), data);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public i(final ECPublicKey publicKey, w.a hash, s.c encoding) throws GeneralSecurityException {
        byte[] bArr = f87418h;
        this(publicKey, hash, encoding, bArr, bArr, com.google.crypto.tink.internal.c.b());
        com.google.crypto.tink.internal.g.b(publicKey.getW(), publicKey.getParams().getCurve());
    }
}