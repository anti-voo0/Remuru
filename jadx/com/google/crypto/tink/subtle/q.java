package com.google.crypto.tink.subtle;

import com.google.crypto.tink.config.internal.c;
import com.google.crypto.tink.s1;
import com.google.crypto.tink.signature.i;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: compiled from: Ed25519Sign.java */
/* JADX INFO: loaded from: classes5.dex */
public final class q implements s1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c.b f87961e = c.b.ALGORITHM_NOT_FIPS;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f87962f = 32;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f87963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f87964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f87965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f87966d;

    /* JADX INFO: compiled from: Ed25519Sign.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f87967a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f87968b;

        private a(final byte[] publicKey, final byte[] privateKey) {
            this.f87967a = publicKey;
            this.f87968b = privateKey;
        }

        public static a c() throws GeneralSecurityException {
            return d(com.google.crypto.tink.internal.s0.d(32));
        }

        public static a d(byte[] secretSeed) throws GeneralSecurityException {
            if (secretSeed.length == 32) {
                return new a(com.google.crypto.tink.internal.e.v(com.google.crypto.tink.internal.e.j(secretSeed)), secretSeed);
            }
            throw new IllegalArgumentException(String.format("Given secret seed length is not %s", 32));
        }

        public byte[] a() {
            byte[] bArr = this.f87968b;
            return Arrays.copyOf(bArr, bArr.length);
        }

        public byte[] b() {
            byte[] bArr = this.f87967a;
            return Arrays.copyOf(bArr, bArr.length);
        }
    }

    private q(final byte[] privateKey, final byte[] outputPrefix, final byte[] messageSuffix) throws GeneralSecurityException {
        if (!f87961e.a()) {
            throw new GeneralSecurityException("Can not use Ed25519 in FIPS-mode.");
        }
        if (privateKey.length != 32) {
            throw new IllegalArgumentException(String.format("Given private key's length is not %s", 32));
        }
        byte[] bArrJ = com.google.crypto.tink.internal.e.j(privateKey);
        this.f87963a = bArrJ;
        this.f87964b = com.google.crypto.tink.internal.e.v(bArrJ);
        this.f87965c = outputPrefix;
        this.f87966d = messageSuffix;
    }

    @com.google.crypto.tink.a
    public static s1 b(com.google.crypto.tink.signature.j key) throws GeneralSecurityException {
        return new q(key.j().e(com.google.crypto.tink.u0.a()), key.d().d(), key.i().d().equals(i.a.f87360d) ? new byte[]{0} : new byte[0]);
    }

    private byte[] c(final byte[] data) throws GeneralSecurityException {
        return com.google.crypto.tink.internal.e.x(data, this.f87964b, this.f87963a);
    }

    @Override // com.google.crypto.tink.s1
    public byte[] a(final byte[] data) throws GeneralSecurityException {
        byte[] bArr = this.f87966d;
        byte[] bArrC = bArr.length == 0 ? c(data) : com.google.crypto.tink.internal.e.x(h.d(data, bArr), this.f87964b, this.f87963a);
        byte[] bArr2 = this.f87965c;
        return bArr2.length == 0 ? bArrC : h.d(bArr2, bArrC);
    }

    public q(final byte[] privateKey) throws GeneralSecurityException {
        this(privateKey, new byte[0], new byte[0]);
    }
}