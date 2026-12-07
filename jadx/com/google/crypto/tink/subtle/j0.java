package com.google.crypto.tink.subtle;

import com.google.crypto.tink.config.internal.c;
import com.google.crypto.tink.internal.h;
import com.google.crypto.tink.signature.o0;
import com.google.crypto.tink.signature.q0;
import com.google.crypto.tink.subtle.w;
import com.google.crypto.tink.t1;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchProviderException;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPublicKeySpec;
import java.util.Arrays;

/* JADX INFO: compiled from: RsaSsaPkcs1VerifyJce.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class j0 implements t1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c.b f87874b = c.b.ALGORITHM_REQUIRES_BORINGCRYPTO;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte[] f87875c = new byte[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final byte[] f87876d = {0};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final com.google.crypto.tink.internal.h<w.a, o0.c> f87877e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t1 f87878a;

    /* JADX INFO: compiled from: RsaSsaPkcs1VerifyJce.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f87879a;

        static {
            int[] iArr = new int[w.a.values().length];
            f87879a = iArr;
            try {
                iArr[w.a.SHA256.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f87879a[w.a.SHA384.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f87879a[w.a.SHA512.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: RsaSsaPkcs1VerifyJce.java */
    private static final class b implements t1 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final String f87880e = "3031300d060960864801650304020105000420";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final String f87881f = "3041300d060960864801650304020205000430";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final String f87882g = "3051300d060960864801650304020305000440";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final RSAPublicKey f87883a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final w.a f87884b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final byte[] f87885c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final byte[] f87886d;

        /* synthetic */ b(RSAPublicKey rSAPublicKey, w.a aVar, byte[] bArr, byte[] bArr2, a aVar2) throws GeneralSecurityException {
            this(rSAPublicKey, aVar, bArr, bArr2);
        }

        private byte[] b(byte[] m10, int emLen, w.a hash) throws GeneralSecurityException {
            v0.h(hash);
            MessageDigest messageDigestA = u.f88028e.a(u0.g(this.f87884b));
            messageDigestA.update(m10);
            byte[] bArr = this.f87886d;
            if (bArr.length != 0) {
                messageDigestA.update(bArr);
            }
            byte[] bArrDigest = messageDigestA.digest();
            byte[] bArrD = d(hash);
            if (emLen < bArrD.length + bArrDigest.length + 11) {
                throw new GeneralSecurityException("intended encoded message length too short");
            }
            byte[] bArr2 = new byte[emLen];
            bArr2[0] = 0;
            bArr2[1] = 1;
            int i10 = 2;
            int i11 = 0;
            while (i11 < (emLen - r0) - 3) {
                bArr2[i10] = -1;
                i11++;
                i10++;
            }
            int i12 = i10 + 1;
            bArr2[i10] = 0;
            System.arraycopy(bArrD, 0, bArr2, i12, bArrD.length);
            System.arraycopy(bArrDigest, 0, bArr2, i12 + bArrD.length, bArrDigest.length);
            return bArr2;
        }

        private void c(final byte[] signature, final byte[] data) throws GeneralSecurityException {
            BigInteger publicExponent = this.f87883a.getPublicExponent();
            BigInteger modulus = this.f87883a.getModulus();
            int iBitLength = (modulus.bitLength() + 7) / 8;
            if (iBitLength != signature.length) {
                throw new GeneralSecurityException("invalid signature's length");
            }
            BigInteger bigIntegerA = com.google.crypto.tink.internal.a.a(signature);
            if (bigIntegerA.compareTo(modulus) >= 0) {
                throw new GeneralSecurityException("signature out of range");
            }
            if (!MessageDigest.isEqual(com.google.crypto.tink.internal.a.c(bigIntegerA.modPow(publicExponent, modulus), iBitLength), b(data, iBitLength, this.f87884b))) {
                throw new GeneralSecurityException("invalid signature");
            }
        }

        private byte[] d(w.a hash) throws GeneralSecurityException {
            int i10 = a.f87879a[hash.ordinal()];
            if (i10 == 1) {
                return x.a("3031300d060960864801650304020105000420");
            }
            if (i10 == 2) {
                return x.a("3041300d060960864801650304020205000430");
            }
            if (i10 == 3) {
                return x.a("3051300d060960864801650304020305000440");
            }
            throw new GeneralSecurityException("Unsupported hash " + hash);
        }

        @Override // com.google.crypto.tink.t1
        public void a(final byte[] signature, final byte[] data) throws GeneralSecurityException {
            byte[] bArr = this.f87885c;
            if (bArr.length == 0) {
                c(signature, data);
            } else {
                if (!com.google.crypto.tink.internal.w0.e(bArr, signature)) {
                    throw new GeneralSecurityException("Invalid signature (output prefix mismatch)");
                }
                c(Arrays.copyOfRange(signature, this.f87885c.length, signature.length), data);
            }
        }

        private b(final RSAPublicKey pubKey, w.a hash, byte[] outputPrefix, byte[] messageSuffix) throws GeneralSecurityException {
            if (com.google.crypto.tink.config.internal.c.e()) {
                throw new GeneralSecurityException("Conscrypt is not available, and we cannot use Java Implementation of RSA-PKCS1.5 in FIPS-mode.");
            }
            v0.h(hash);
            v0.f(pubKey.getModulus().bitLength());
            v0.g(pubKey.getPublicExponent());
            this.f87883a = pubKey;
            this.f87884b = hash;
            this.f87885c = outputPrefix;
            this.f87886d = messageSuffix;
        }
    }

    static {
        h.b bVarA = com.google.crypto.tink.internal.h.a();
        bVarA.a(w.a.SHA256, o0.c.f87550b);
        bVarA.a(w.a.SHA384, o0.c.f87551c);
        bVarA.a(w.a.SHA512, o0.c.f87552d);
        f87877e = bVarA.b();
    }

    public j0(final RSAPublicKey pubKey, w.a hash) throws GeneralSecurityException {
        this.f87878a = c(b(pubKey, hash));
    }

    @com.google.crypto.tink.a
    private com.google.crypto.tink.signature.q0 b(final RSAPublicKey pubKey, w.a hash) throws GeneralSecurityException {
        o0.b bVarB = com.google.crypto.tink.signature.o0.b();
        bVarB.c(pubKey.getModulus().bitLength());
        bVarB.d(pubKey.getPublicExponent());
        bVarB.b(d(hash));
        bVarB.e(o0.d.f87557e);
        com.google.crypto.tink.signature.o0 o0VarA = bVarB.a();
        q0.b bVarF = com.google.crypto.tink.signature.q0.f();
        bVarF.e(o0VarA);
        bVarF.d(pubKey.getModulus());
        return bVarF.a();
    }

    @com.google.crypto.tink.a
    public static t1 c(com.google.crypto.tink.signature.q0 key) throws GeneralSecurityException {
        try {
            return com.google.crypto.tink.signature.internal.b0.c(key);
        } catch (NoSuchProviderException unused) {
            return new b((RSAPublicKey) u.f88031h.a("RSA").generatePublic(new RSAPublicKeySpec(key.g(), key.i().e())), (w.a) f87877e.c(key.i().c()), key.d().d(), key.i().f().equals(o0.d.f87556d) ? f87876d : f87875c, null);
        }
    }

    private static o0.c d(w.a hash) throws GeneralSecurityException {
        int i10 = a.f87879a[hash.ordinal()];
        if (i10 == 1) {
            return o0.c.f87550b;
        }
        if (i10 == 2) {
            return o0.c.f87551c;
        }
        if (i10 == 3) {
            return o0.c.f87552d;
        }
        throw new GeneralSecurityException("Unsupported hash: " + hash);
    }

    @Override // com.google.crypto.tink.t1
    public void a(final byte[] signature, final byte[] data) throws GeneralSecurityException {
        this.f87878a.a(signature, data);
    }
}