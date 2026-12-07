package com.google.crypto.tink.signature.internal;

import com.google.crypto.tink.config.internal.c;
import com.google.crypto.tink.internal.w0;
import com.google.crypto.tink.signature.i;
import com.google.crypto.tink.t1;
import java.security.GeneralSecurityException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;

/* JADX INFO: compiled from: Ed25519VerifyJce.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class r implements t1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f87485e = 32;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f87486f = 64;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PublicKey f87489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f87490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f87491c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f87487g = "Ed25519";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c.b f87484d = c.b.ALGORITHM_NOT_FIPS;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final byte[] f87488h = {48, 42, 48, 5, 6, 3, 43, 101, 112, 3, 33, 0};

    r(final byte[] publicKey) throws GeneralSecurityException {
        this(publicKey, new byte[0], new byte[0]);
    }

    @com.google.crypto.tink.a
    public static t1 b(com.google.crypto.tink.signature.p key) throws GeneralSecurityException {
        if (f87484d.a()) {
            return new r(key.k().d(), key.d().d(), key.j().d().equals(i.a.f87360d) ? new byte[]{0} : new byte[0]);
        }
        throw new GeneralSecurityException("Can not use Ed25519 in FIPS-mode.");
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

    static byte[] d(byte[] publicKey) throws GeneralSecurityException {
        if (publicKey.length == 32) {
            return com.google.crypto.tink.subtle.h.d(f87488h, publicKey);
        }
        throw new IllegalArgumentException(String.format("Given public key's length is not %s.", 32));
    }

    @Override // com.google.crypto.tink.t1
    public void a(final byte[] signature, final byte[] data) throws GeneralSecurityException {
        boolean zVerify;
        int length = signature.length;
        byte[] bArr = this.f87490b;
        if (length != bArr.length + 64) {
            throw new GeneralSecurityException(String.format("Invalid signature length: %s", 64));
        }
        if (!w0.e(bArr, signature)) {
            throw new GeneralSecurityException("Invalid signature (output prefix mismatch)");
        }
        Signature signatureA = com.google.crypto.tink.subtle.u.f88027d.a("Ed25519");
        signatureA.initVerify(this.f87489a);
        signatureA.update(data);
        signatureA.update(this.f87491c);
        try {
            zVerify = signatureA.verify(signature, this.f87490b.length, 64);
        } catch (RuntimeException unused) {
            zVerify = false;
        }
        if (!zVerify) {
            throw new GeneralSecurityException("Signature check failed.");
        }
    }

    private r(final byte[] publicKey, final byte[] outputPrefix, final byte[] messageSuffix) throws GeneralSecurityException {
        if (!f87484d.a()) {
            throw new GeneralSecurityException("Can not use Ed25519 in FIPS-mode.");
        }
        this.f87489a = com.google.crypto.tink.subtle.u.f88031h.a("Ed25519").generatePublic(new X509EncodedKeySpec(d(publicKey)));
        this.f87490b = outputPrefix;
        this.f87491c = messageSuffix;
    }
}