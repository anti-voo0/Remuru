package com.google.crypto.tink.subtle;

import com.google.crypto.tink.config.internal.c;
import com.google.crypto.tink.signature.i;
import com.google.crypto.tink.t1;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: compiled from: Ed25519Verify.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class r implements t1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c.b f87982d = c.b.ALGORITHM_NOT_FIPS;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f87983e = 32;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f87984f = 64;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x5.a f87985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f87986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f87987c;

    public r(final byte[] publicKey) {
        this(publicKey, new byte[0], new byte[0]);
    }

    @com.google.crypto.tink.a
    public static t1 b(com.google.crypto.tink.signature.p key) throws GeneralSecurityException {
        if (f87982d.a()) {
            return new r(key.k().d(), key.d().d(), key.j().d().equals(i.a.f87360d) ? new byte[]{0} : new byte[0]);
        }
        throw new GeneralSecurityException("Can not use Ed25519 in FIPS-mode.");
    }

    private void c(byte[] signature, byte[] data) throws GeneralSecurityException {
        if (signature.length != 64) {
            throw new GeneralSecurityException(String.format("The length of the signature is not %s.", 64));
        }
        if (!com.google.crypto.tink.internal.e.A(data, signature, this.f87985a.d())) {
            throw new GeneralSecurityException("Signature check failed.");
        }
    }

    @Override // com.google.crypto.tink.t1
    public void a(final byte[] signature, final byte[] data) throws GeneralSecurityException {
        byte[] bArr = this.f87986b;
        if (bArr.length == 0 && this.f87987c.length == 0) {
            c(signature, data);
        } else {
            if (!com.google.crypto.tink.internal.w0.e(bArr, signature)) {
                throw new GeneralSecurityException("Invalid signature (output prefix mismatch)");
            }
            byte[] bArr2 = this.f87987c;
            if (bArr2.length != 0) {
                data = h.d(data, bArr2);
            }
            c(Arrays.copyOfRange(signature, this.f87986b.length, signature.length), data);
        }
    }

    private r(final byte[] publicKey, final byte[] outputPrefix, final byte[] messageSuffix) {
        if (!f87982d.a()) {
            throw new IllegalStateException(new GeneralSecurityException("Can not use Ed25519 in FIPS-mode."));
        }
        if (publicKey.length != 32) {
            throw new IllegalArgumentException(String.format("Given public key's length is not %s.", 32));
        }
        this.f87985a = x5.a.a(publicKey);
        this.f87986b = outputPrefix;
        this.f87987c = messageSuffix;
        com.google.crypto.tink.internal.e.l();
    }
}