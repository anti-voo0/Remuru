package com.google.crypto.tink.subtle;

import com.google.crypto.tink.config.internal.c;
import com.google.crypto.tink.s1;
import com.google.crypto.tink.signature.a1;
import com.google.crypto.tink.signature.y0;
import com.google.crypto.tink.signature.z0;
import com.google.crypto.tink.subtle.v;
import com.google.crypto.tink.subtle.w;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchProviderException;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPrivateCrtKeySpec;
import java.security.spec.RSAPublicKeySpec;
import javax.crypto.Cipher;

/* JADX INFO: compiled from: RsaSsaPssSignJce.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class k0 implements s1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c.b f87888b = c.b.ALGORITHM_REQUIRES_BORINGCRYPTO;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte[] f87889c = new byte[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final byte[] f87890d = {0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s1 f87891a;

    /* JADX INFO: compiled from: RsaSsaPssSignJce.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f87892a;

        static {
            int[] iArr = new int[w.a.values().length];
            f87892a = iArr;
            try {
                iArr[w.a.SHA256.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f87892a[w.a.SHA384.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f87892a[w.a.SHA512.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: RsaSsaPssSignJce.java */
    private static final class b implements s1 {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final String f87893h = "RSA/ECB/NOPADDING";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final RSAPrivateCrtKey f87894a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final RSAPublicKey f87895b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final w.a f87896c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final w.a f87897d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f87898e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final byte[] f87899f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final byte[] f87900g;

        /* synthetic */ b(RSAPrivateCrtKey rSAPrivateCrtKey, w.a aVar, w.a aVar2, int i10, byte[] bArr, byte[] bArr2, a aVar3) throws GeneralSecurityException {
            this(rSAPrivateCrtKey, aVar, aVar2, i10, bArr, bArr2);
        }

        private byte[] b(byte[] message, int emBits) throws GeneralSecurityException {
            v0.h(this.f87896c);
            MessageDigest messageDigestA = u.f88028e.a(u0.g(this.f87896c));
            messageDigestA.update(message);
            byte[] bArr = this.f87900g;
            if (bArr.length != 0) {
                messageDigestA.update(bArr);
            }
            byte[] bArrDigest = messageDigestA.digest();
            int digestLength = messageDigestA.getDigestLength();
            int i10 = 1;
            int iA = androidx.appcompat.widget.a.a(emBits, 1, 8, 1);
            int i11 = this.f87898e;
            if (iA < digestLength + i11 + 2) {
                throw new GeneralSecurityException("encoding error");
            }
            byte[] bArrD = com.google.crypto.tink.internal.s0.d(i11);
            int i12 = digestLength + 8;
            byte[] bArr2 = new byte[this.f87898e + i12];
            System.arraycopy(bArrDigest, 0, bArr2, 8, digestLength);
            System.arraycopy(bArrD, 0, bArr2, i12, bArrD.length);
            byte[] bArrDigest2 = messageDigestA.digest(bArr2);
            int i13 = (iA - digestLength) - 1;
            byte[] bArr3 = new byte[i13];
            int i14 = this.f87898e;
            bArr3[((iA - i14) - digestLength) - 2] = 1;
            System.arraycopy(bArrD, 0, bArr3, ((iA - i14) - digestLength) - 1, bArrD.length);
            byte[] bArrE = u0.e(bArrDigest2, i13, this.f87897d);
            byte[] bArr4 = new byte[i13];
            for (int i15 = 0; i15 < i13; i15++) {
                bArr4[i15] = (byte) (bArr3[i15] ^ bArrE[i15]);
            }
            int i16 = 0;
            while (true) {
                int i17 = i10;
                if (i16 >= (((long) iA) * 8) - ((long) emBits)) {
                    int i18 = digestLength + i13;
                    byte[] bArr5 = new byte[i18 + 1];
                    System.arraycopy(bArr4, 0, bArr5, 0, i13);
                    System.arraycopy(bArrDigest2, 0, bArr5, i13, bArrDigest2.length);
                    bArr5[i18] = -68;
                    return bArr5;
                }
                int i19 = i16 / 8;
                bArr4[i19] = (byte) ((~(i17 << (7 - (i16 % 8)))) & bArr4[i19]);
                i16++;
                i10 = i17;
            }
        }

        private byte[] c(final byte[] data) throws GeneralSecurityException {
            return d(b(data, this.f87895b.getModulus().bitLength() - 1));
        }

        private byte[] d(byte[] m10) throws GeneralSecurityException {
            u<v.a, Cipher> uVar = u.f88025b;
            Cipher cipherA = uVar.a("RSA/ECB/NOPADDING");
            cipherA.init(2, this.f87894a);
            byte[] bArrDoFinal = cipherA.doFinal(m10);
            Cipher cipherA2 = uVar.a("RSA/ECB/NOPADDING");
            cipherA2.init(1, this.f87895b);
            if (new BigInteger(1, m10).equals(new BigInteger(1, cipherA2.doFinal(bArrDoFinal)))) {
                return bArrDoFinal;
            }
            throw new IllegalStateException("Security bug: RSA signature computation error");
        }

        @Override // com.google.crypto.tink.s1
        public byte[] a(final byte[] data) throws GeneralSecurityException {
            byte[] bArrC = c(data);
            byte[] bArr = this.f87899f;
            return bArr.length == 0 ? bArrC : h.d(bArr, bArrC);
        }

        private b(final RSAPrivateCrtKey priv, w.a sigHash, w.a mgf1Hash, int saltLength, byte[] outputPrefix, byte[] messageSuffix) throws GeneralSecurityException {
            if (com.google.crypto.tink.config.internal.c.e()) {
                throw new GeneralSecurityException("Can not use RSA PSS in FIPS-mode, as BoringCrypto module is not available.");
            }
            v0.h(sigHash);
            if (!sigHash.equals(mgf1Hash)) {
                throw new GeneralSecurityException("sigHash and mgf1Hash must be the same");
            }
            v0.f(priv.getModulus().bitLength());
            v0.g(priv.getPublicExponent());
            this.f87894a = priv;
            this.f87895b = (RSAPublicKey) u.f88031h.a("RSA").generatePublic(new RSAPublicKeySpec(priv.getModulus(), priv.getPublicExponent()));
            this.f87896c = sigHash;
            this.f87897d = mgf1Hash;
            this.f87898e = saltLength;
            this.f87899f = outputPrefix;
            this.f87900g = messageSuffix;
        }
    }

    public k0(final RSAPrivateCrtKey priv, w.a sigHash, w.a mgf1Hash, int saltLength) throws GeneralSecurityException {
        this.f87891a = c(b(priv, sigHash, mgf1Hash, saltLength));
    }

    @com.google.crypto.tink.a
    private z0 b(final RSAPrivateCrtKey key, w.a sigHash, w.a mgf1Hash, int saltLength) throws GeneralSecurityException {
        y0.b bVarB = com.google.crypto.tink.signature.y0.b();
        bVarB.c(key.getModulus().bitLength());
        bVarB.d(key.getPublicExponent());
        bVarB.f(d(sigHash));
        bVarB.b(d(mgf1Hash));
        bVarB.e(saltLength);
        bVarB.g(y0.d.f87614e);
        com.google.crypto.tink.signature.y0 y0VarA = bVarB.a();
        z0.b bVarG = z0.g();
        a1.b bVarF = a1.f();
        bVarF.e(y0VarA);
        bVarF.d(key.getModulus());
        bVarG.f(bVarF.a());
        bVarG.d(x5.b.b(key.getPrimeP(), com.google.crypto.tink.u0.a()), x5.b.b(key.getPrimeQ(), com.google.crypto.tink.u0.a()));
        bVarG.e(x5.b.b(key.getPrivateExponent(), com.google.crypto.tink.u0.a()));
        bVarG.c(x5.b.b(key.getPrimeExponentP(), com.google.crypto.tink.u0.a()), x5.b.b(key.getPrimeExponentQ(), com.google.crypto.tink.u0.a()));
        bVarG.b(x5.b.b(key.getCrtCoefficient(), com.google.crypto.tink.u0.a()));
        return bVarG.a();
    }

    @com.google.crypto.tink.a
    public static s1 c(z0 key) throws GeneralSecurityException {
        try {
            return com.google.crypto.tink.signature.internal.j0.b(key);
        } catch (NoSuchProviderException unused) {
            RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) u.f88031h.a("RSA").generatePrivate(new RSAPrivateCrtKeySpec(key.p().g(), key.j().e(), key.o().c(com.google.crypto.tink.u0.a()), key.m().c(com.google.crypto.tink.u0.a()), key.n().c(com.google.crypto.tink.u0.a()), key.k().c(com.google.crypto.tink.u0.a()), key.l().c(com.google.crypto.tink.u0.a()), key.i().c(com.google.crypto.tink.u0.a())));
            com.google.crypto.tink.signature.y0 y0VarJ = key.j();
            return new b(rSAPrivateCrtKey, (w.a) l0.f87904c.c(y0VarJ.g()), (w.a) l0.f87904c.c(y0VarJ.c()), y0VarJ.f(), key.d().d(), key.j().h().equals(y0.d.f87613d) ? f87890d : f87889c, null);
        }
    }

    private static y0.c d(w.a hash) throws GeneralSecurityException {
        int i10 = a.f87892a[hash.ordinal()];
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

    @Override // com.google.crypto.tink.s1
    public byte[] a(final byte[] data) throws GeneralSecurityException {
        return this.f87891a.a(data);
    }
}