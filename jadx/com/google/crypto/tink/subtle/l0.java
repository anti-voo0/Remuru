package com.google.crypto.tink.subtle;

import com.google.crypto.tink.config.internal.c;
import com.google.crypto.tink.internal.h;
import com.google.crypto.tink.signature.a1;
import com.google.crypto.tink.signature.y0;
import com.google.crypto.tink.subtle.w;
import com.google.crypto.tink.t1;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchProviderException;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPublicKeySpec;
import java.util.Arrays;

/* JADX INFO: compiled from: RsaSsaPssVerifyJce.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class l0 implements t1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c.b f87903b = c.b.ALGORITHM_REQUIRES_BORINGCRYPTO;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final com.google.crypto.tink.internal.h<w.a, y0.c> f87904c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final byte[] f87905d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final byte[] f87906e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t1 f87907a;

    /* JADX INFO: compiled from: RsaSsaPssVerifyJce.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f87908a;

        static {
            int[] iArr = new int[w.a.values().length];
            f87908a = iArr;
            try {
                iArr[w.a.SHA256.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f87908a[w.a.SHA384.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f87908a[w.a.SHA512.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: RsaSsaPssVerifyJce.java */
    private static final class b implements t1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final RSAPublicKey f87909a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final w.a f87910b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final w.a f87911c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f87912d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final byte[] f87913e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final byte[] f87914f;

        /* synthetic */ b(RSAPublicKey rSAPublicKey, w.a aVar, w.a aVar2, int i10, byte[] bArr, byte[] bArr2, a aVar3) throws GeneralSecurityException {
            this(rSAPublicKey, aVar, aVar2, i10, bArr, bArr2);
        }

        private void b(byte[] message, byte[] em, int emBits) throws GeneralSecurityException {
            v0.h(this.f87910b);
            MessageDigest messageDigestA = u.f88028e.a(u0.g(this.f87910b));
            messageDigestA.update(message);
            byte[] bArr = this.f87914f;
            if (bArr.length != 0) {
                messageDigestA.update(bArr);
            }
            byte[] bArrDigest = messageDigestA.digest();
            int digestLength = messageDigestA.getDigestLength();
            int length = em.length;
            if (length < this.f87912d + digestLength + 2) {
                throw new GeneralSecurityException("inconsistent");
            }
            byte b10 = 1;
            if (em[em.length - 1] != -68) {
                throw new GeneralSecurityException("inconsistent");
            }
            int i10 = (length - digestLength) - 1;
            byte[] bArrCopyOf = Arrays.copyOf(em, i10);
            byte[] bArrCopyOfRange = Arrays.copyOfRange(em, bArrCopyOf.length, bArrCopyOf.length + digestLength);
            int i11 = 0;
            while (true) {
                int i12 = i11;
                byte b11 = b10;
                int i13 = i10;
                long j10 = (((long) length) * 8) - ((long) emBits);
                if (i11 < j10) {
                    if (((bArrCopyOf[i12 / 8] >> (7 - (i12 % 8))) & 1) != 0) {
                        throw new GeneralSecurityException("inconsistent");
                    }
                    i11 = i12 + 1;
                    b10 = b11;
                    i10 = i13;
                } else {
                    byte[] bArrE = u0.e(bArrCopyOfRange, i13, this.f87911c);
                    int length2 = bArrE.length;
                    byte[] bArr2 = new byte[length2];
                    for (int i14 = 0; i14 < length2; i14++) {
                        bArr2[i14] = (byte) (bArrE[i14] ^ bArrCopyOf[i14]);
                    }
                    for (int i15 = 0; i15 <= j10; i15++) {
                        int i16 = i15 / 8;
                        bArr2[i16] = (byte) ((~(b11 << (7 - (i15 % 8)))) & bArr2[i16]);
                    }
                    int i17 = 0;
                    while (true) {
                        int i18 = this.f87912d;
                        if (i17 >= (r6 - i18) - 2) {
                            if (bArr2[(r6 - i18) - 2] != b11) {
                                throw new GeneralSecurityException("inconsistent");
                            }
                            byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr2, length2 - i18, length2);
                            int i19 = digestLength + 8;
                            byte[] bArr3 = new byte[this.f87912d + i19];
                            System.arraycopy(bArrDigest, 0, bArr3, 8, bArrDigest.length);
                            System.arraycopy(bArrCopyOfRange2, 0, bArr3, i19, bArrCopyOfRange2.length);
                            if (!MessageDigest.isEqual(messageDigestA.digest(bArr3), bArrCopyOfRange)) {
                                throw new GeneralSecurityException("inconsistent");
                            }
                            return;
                        }
                        if (bArr2[i17] != 0) {
                            throw new GeneralSecurityException("inconsistent");
                        }
                        i17++;
                    }
                }
            }
        }

        private void c(final byte[] signature, final byte[] data) throws GeneralSecurityException {
            BigInteger publicExponent = this.f87909a.getPublicExponent();
            BigInteger modulus = this.f87909a.getModulus();
            int iBitLength = (modulus.bitLength() + 7) / 8;
            int iBitLength2 = (modulus.bitLength() + 6) / 8;
            if (iBitLength != signature.length) {
                throw new GeneralSecurityException("invalid signature's length");
            }
            BigInteger bigIntegerA = com.google.crypto.tink.internal.a.a(signature);
            if (bigIntegerA.compareTo(modulus) >= 0) {
                throw new GeneralSecurityException("signature out of range");
            }
            b(data, com.google.crypto.tink.internal.a.c(bigIntegerA.modPow(publicExponent, modulus), iBitLength2), modulus.bitLength() - 1);
        }

        @Override // com.google.crypto.tink.t1
        public void a(final byte[] signature, final byte[] data) throws GeneralSecurityException {
            byte[] bArr = this.f87913e;
            if (bArr.length == 0) {
                c(signature, data);
            } else {
                if (!com.google.crypto.tink.internal.w0.e(bArr, signature)) {
                    throw new GeneralSecurityException("Invalid signature (output prefix mismatch)");
                }
                c(Arrays.copyOfRange(signature, this.f87913e.length, signature.length), data);
            }
        }

        private b(final RSAPublicKey pubKey, w.a sigHash, w.a mgf1Hash, int saltLength, byte[] outputPrefix, byte[] messageSuffix) throws GeneralSecurityException {
            if (com.google.crypto.tink.config.internal.c.e()) {
                throw new GeneralSecurityException("Can not use RSA PSS in FIPS-mode, as BoringCrypto module is not available.");
            }
            v0.h(sigHash);
            if (!sigHash.equals(mgf1Hash)) {
                throw new GeneralSecurityException("sigHash and mgf1Hash must be the same");
            }
            v0.f(pubKey.getModulus().bitLength());
            v0.g(pubKey.getPublicExponent());
            this.f87909a = pubKey;
            this.f87910b = sigHash;
            this.f87911c = mgf1Hash;
            this.f87912d = saltLength;
            this.f87913e = outputPrefix;
            this.f87914f = messageSuffix;
        }
    }

    static {
        h.b bVarA = com.google.crypto.tink.internal.h.a();
        bVarA.a(w.a.SHA256, y0.c.f87607b);
        bVarA.a(w.a.SHA384, y0.c.f87608c);
        bVarA.a(w.a.SHA512, y0.c.f87609d);
        f87904c = bVarA.b();
        f87905d = new byte[0];
        f87906e = new byte[]{0};
    }

    public l0(final RSAPublicKey pubKey, w.a sigHash, w.a mgf1Hash, int saltLength) throws GeneralSecurityException {
        this.f87907a = c(b(pubKey, sigHash, mgf1Hash, saltLength));
    }

    @com.google.crypto.tink.a
    private a1 b(final RSAPublicKey pubKey, w.a sigHash, w.a mgf1Hash, int saltLength) throws GeneralSecurityException {
        y0.b bVarB = com.google.crypto.tink.signature.y0.b();
        bVarB.c(pubKey.getModulus().bitLength());
        bVarB.d(pubKey.getPublicExponent());
        bVarB.f(d(sigHash));
        bVarB.b(d(mgf1Hash));
        bVarB.e(saltLength);
        bVarB.g(y0.d.f87614e);
        com.google.crypto.tink.signature.y0 y0VarA = bVarB.a();
        a1.b bVarF = a1.f();
        bVarF.e(y0VarA);
        bVarF.d(pubKey.getModulus());
        return bVarF.a();
    }

    @com.google.crypto.tink.a
    public static t1 c(a1 key) throws GeneralSecurityException {
        try {
            return com.google.crypto.tink.signature.internal.k0.c(key);
        } catch (NoSuchProviderException unused) {
            RSAPublicKey rSAPublicKey = (RSAPublicKey) u.f88031h.a("RSA").generatePublic(new RSAPublicKeySpec(key.g(), key.i().e()));
            com.google.crypto.tink.signature.y0 y0VarI = key.i();
            return new b(rSAPublicKey, (w.a) f87904c.c(y0VarI.g()), (w.a) f87904c.c(y0VarI.c()), y0VarI.f(), key.d().d(), key.i().h().equals(y0.d.f87613d) ? f87906e : f87905d, null);
        }
    }

    private static y0.c d(w.a hash) throws GeneralSecurityException {
        int i10 = a.f87908a[hash.ordinal()];
        if (i10 == 1) {
            return y0.c.f87607b;
        }
        if (i10 == 2) {
            return y0.c.f87608c;
        }
        if (i10 == 3) {
            return y0.c.f87609d;
        }
        throw new GeneralSecurityException("Unsupported hash: " + hash);
    }

    @Override // com.google.crypto.tink.t1
    public void a(final byte[] signature, final byte[] data) throws GeneralSecurityException {
        this.f87907a.a(signature, data);
    }
}