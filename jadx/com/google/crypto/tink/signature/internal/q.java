package com.google.crypto.tink.signature.internal;

import com.google.crypto.tink.config.internal.c;
import com.google.crypto.tink.s1;
import com.google.crypto.tink.signature.i;
import com.google.crypto.tink.u0;
import java.security.GeneralSecurityException;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.spec.PKCS8EncodedKeySpec;

/* JADX INFO: compiled from: Ed25519SignJce.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class q implements s1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f87477e = 32;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f87478f = 64;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f87481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f87482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PrivateKey f87483c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f87479g = "Ed25519";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c.b f87476d = c.b.ALGORITHM_NOT_FIPS;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final byte[] f87480h = {48, 46, 2, 1, 0, 48, 5, 6, 3, 43, 101, 112, 4, 34, 4, 32};

    private q(final byte[] privateKey, final byte[] outputPrefix, final byte[] messageSuffix) throws GeneralSecurityException {
        if (!f87476d.a()) {
            throw new GeneralSecurityException("Can not use Ed25519 in FIPS-mode.");
        }
        this.f87481a = outputPrefix;
        this.f87482b = messageSuffix;
        this.f87483c = com.google.crypto.tink.subtle.u.f88031h.a("Ed25519").generatePrivate(new PKCS8EncodedKeySpec(d(privateKey)));
    }

    @com.google.crypto.tink.a
    public static s1 b(com.google.crypto.tink.signature.j key) throws GeneralSecurityException {
        return new q(key.j().e(u0.a()), key.d().d(), key.i().d().equals(i.a.f87360d) ? new byte[]{0} : new byte[0]);
    }

    public static boolean c() {
        try {
            com.google.crypto.tink.subtle.u.f88031h.a("Ed25519");
            com.google.crypto.tink.subtle.u.f88027d.a("Ed25519");
            return true;
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }

    static byte[] d(byte[] privateKey) throws GeneralSecurityException {
        if (privateKey.length == 32) {
            return com.google.crypto.tink.subtle.h.d(f87480h, privateKey);
        }
        throw new IllegalArgumentException(String.format("Given private key's length is not %s", 32));
    }

    @Override // com.google.crypto.tink.s1
    public byte[] a(final byte[] data) throws GeneralSecurityException {
        Signature signatureA = com.google.crypto.tink.subtle.u.f88027d.a("Ed25519");
        signatureA.initSign(this.f87483c);
        signatureA.update(data);
        signatureA.update(this.f87482b);
        byte[] bArrSign = signatureA.sign();
        byte[] bArr = this.f87481a;
        return bArr.length == 0 ? bArrSign : com.google.crypto.tink.subtle.h.d(bArr, bArrSign);
    }

    public q(final byte[] privateKey) throws GeneralSecurityException {
        this(privateKey, new byte[0], new byte[0]);
    }
}