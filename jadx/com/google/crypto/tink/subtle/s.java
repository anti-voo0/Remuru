package com.google.crypto.tink.subtle;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPrivateKeySpec;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.EllipticCurve;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import javax.crypto.KeyAgreement;

/* JADX INFO: compiled from: EllipticCurves.java */
/* JADX INFO: loaded from: classes5.dex */
public final class s {

    /* JADX INFO: compiled from: EllipticCurves.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f87994a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f87995b;

        static {
            int[] iArr = new int[b.values().length];
            f87995b = iArr;
            try {
                iArr[b.NIST_P256.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f87995b[b.NIST_P384.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f87995b[b.NIST_P521.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[d.values().length];
            f87994a = iArr2;
            try {
                iArr2[d.UNCOMPRESSED.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f87994a[d.DO_NOT_USE_CRUNCHY_UNCOMPRESSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f87994a[d.COMPRESSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: compiled from: EllipticCurves.java */
    public enum b {
        NIST_P256,
        NIST_P384,
        NIST_P521
    }

    /* JADX INFO: compiled from: EllipticCurves.java */
    public enum c {
        IEEE_P1363,
        DER
    }

    /* JADX INFO: compiled from: EllipticCurves.java */
    public enum d {
        UNCOMPRESSED,
        COMPRESSED,
        DO_NOT_USE_CRUNCHY_UNCOMPRESSED
    }

    private s() {
    }

    public static boolean A(final byte[] sig) {
        int i10;
        int i11;
        int i12;
        int i13;
        if (sig.length < 8 || sig[0] != 48) {
            return false;
        }
        int i14 = sig[1] & 255;
        if (i14 == 129) {
            i14 = sig[2] & 255;
            if (i14 < 128) {
                return false;
            }
            i10 = 2;
        } else {
            if (i14 == 128 || i14 > 129) {
                return false;
            }
            i10 = 1;
        }
        if (i14 != (sig.length - 1) - i10 || sig[i10 + 1] != 2 || (i13 = (i12 = i10 + 3 + (i11 = sig[i10 + 2] & 255)) + 1) >= sig.length || i11 == 0) {
            return false;
        }
        int i15 = i10 + 3;
        byte b10 = sig[i15];
        if ((b10 & 255) >= 128) {
            return false;
        }
        if ((i11 > 1 && b10 == 0 && (sig[i10 + 4] & 255) < 128) || sig[i15 + i11] != 2) {
            return false;
        }
        int i16 = sig[i13] & 255;
        if (i12 + 2 + i16 != sig.length || i16 == 0) {
            return false;
        }
        byte b11 = sig[i10 + 5 + i11];
        if ((b11 & 255) >= 128) {
            return false;
        }
        return i16 <= 1 || b11 != 0 || (sig[(i10 + 6) + i11] & 255) >= 128;
    }

    private static BigInteger B(BigInteger x10, BigInteger p10) throws GeneralSecurityException {
        BigInteger bigIntegerModPow;
        if (p10.signum() != 1) {
            throw new InvalidAlgorithmParameterException("p must be positive");
        }
        BigInteger bigIntegerMod = x10.mod(p10);
        BigInteger bigInteger = BigInteger.ZERO;
        if (bigIntegerMod.equals(bigInteger)) {
            return bigInteger;
        }
        int i10 = 0;
        if (p10.testBit(0) && p10.testBit(1)) {
            bigIntegerModPow = bigIntegerMod.modPow(p10.add(BigInteger.ONE).shiftRight(2), p10);
        } else if (!p10.testBit(0) || p10.testBit(1)) {
            bigIntegerModPow = null;
        } else {
            BigInteger bigIntegerAdd = BigInteger.ONE;
            BigInteger bigIntegerShiftRight = p10.subtract(bigIntegerAdd).shiftRight(1);
            while (true) {
                BigInteger bigIntegerMod2 = bigIntegerAdd.multiply(bigIntegerAdd).subtract(bigIntegerMod).mod(p10);
                if (bigIntegerMod2.equals(BigInteger.ZERO)) {
                    return bigIntegerAdd;
                }
                BigInteger bigIntegerModPow2 = bigIntegerMod2.modPow(bigIntegerShiftRight, p10);
                BigInteger bigIntegerMod3 = BigInteger.ONE;
                if (bigIntegerModPow2.add(bigIntegerMod3).equals(p10)) {
                    BigInteger bigIntegerShiftRight2 = p10.add(bigIntegerMod3).shiftRight(1);
                    BigInteger bigIntegerMod4 = bigIntegerAdd;
                    for (int iBitLength = bigIntegerShiftRight2.bitLength() - 2; iBitLength >= 0; iBitLength--) {
                        BigInteger bigIntegerMultiply = bigIntegerMod4.multiply(bigIntegerMod3);
                        bigIntegerMod4 = bigIntegerMod4.multiply(bigIntegerMod4).add(bigIntegerMod3.multiply(bigIntegerMod3).mod(p10).multiply(bigIntegerMod2)).mod(p10);
                        BigInteger bigIntegerMod5 = bigIntegerMultiply.add(bigIntegerMultiply).mod(p10);
                        if (bigIntegerShiftRight2.testBit(iBitLength)) {
                            BigInteger bigIntegerMod6 = bigIntegerMod4.multiply(bigIntegerAdd).add(bigIntegerMod5.multiply(bigIntegerMod2)).mod(p10);
                            bigIntegerMod3 = bigIntegerAdd.multiply(bigIntegerMod5).add(bigIntegerMod4).mod(p10);
                            bigIntegerMod4 = bigIntegerMod6;
                        } else {
                            bigIntegerMod3 = bigIntegerMod5;
                        }
                    }
                    bigIntegerModPow = bigIntegerMod4;
                } else {
                    if (!bigIntegerModPow2.equals(bigIntegerMod3)) {
                        throw new InvalidAlgorithmParameterException("p is not prime");
                    }
                    bigIntegerAdd = bigIntegerAdd.add(bigIntegerMod3);
                    i10++;
                    if (i10 == 128 && !p10.isProbablePrime(80)) {
                        throw new InvalidAlgorithmParameterException("p is not prime");
                    }
                }
            }
        }
        if (bigIntegerModPow == null || bigIntegerModPow.multiply(bigIntegerModPow).mod(p10).compareTo(bigIntegerMod) == 0) {
            return bigIntegerModPow;
        }
        throw new GeneralSecurityException("Could not find a modular square root");
    }

    public static ECPoint C(b curveType, d format, byte[] encoded) throws GeneralSecurityException {
        return D(m(curveType).getCurve(), format, encoded);
    }

    public static ECPoint D(EllipticCurve curve, d format, byte[] encoded) throws GeneralSecurityException {
        int iJ = j(curve);
        int i10 = a.f87994a[format.ordinal()];
        boolean z10 = false;
        if (i10 == 1) {
            if (encoded.length != (iJ * 2) + 1) {
                throw new GeneralSecurityException("invalid point size");
            }
            if (encoded[0] != 4) {
                throw new GeneralSecurityException("invalid point format");
            }
            int i11 = iJ + 1;
            ECPoint eCPoint = new ECPoint(new BigInteger(1, Arrays.copyOfRange(encoded, 1, i11)), new BigInteger(1, Arrays.copyOfRange(encoded, i11, encoded.length)));
            com.google.crypto.tink.internal.g.b(eCPoint, curve);
            return eCPoint;
        }
        if (i10 == 2) {
            if (encoded.length != iJ * 2) {
                throw new GeneralSecurityException("invalid point size");
            }
            ECPoint eCPoint2 = new ECPoint(new BigInteger(1, Arrays.copyOf(encoded, iJ)), new BigInteger(1, Arrays.copyOfRange(encoded, iJ, encoded.length)));
            com.google.crypto.tink.internal.g.b(eCPoint2, curve);
            return eCPoint2;
        }
        if (i10 != 3) {
            throw new GeneralSecurityException("invalid format:" + format);
        }
        BigInteger bigIntegerD = com.google.crypto.tink.internal.g.d(curve);
        if (encoded.length != iJ + 1) {
            throw new GeneralSecurityException("compressed point has wrong length");
        }
        byte b10 = encoded[0];
        if (b10 != 2) {
            if (b10 != 3) {
                throw new GeneralSecurityException("invalid format");
            }
            z10 = true;
        }
        BigInteger bigInteger = new BigInteger(1, Arrays.copyOfRange(encoded, 1, encoded.length));
        if (bigInteger.signum() == -1 || bigInteger.compareTo(bigIntegerD) >= 0) {
            throw new GeneralSecurityException("x is out of range");
        }
        return new ECPoint(bigInteger, d(bigInteger, z10, curve));
    }

    public static byte[] E(b curveType, d format, ECPoint point) throws GeneralSecurityException {
        return F(m(curveType).getCurve(), format, point);
    }

    public static byte[] F(EllipticCurve curve, d format, ECPoint point) throws GeneralSecurityException {
        com.google.crypto.tink.internal.g.b(point, curve);
        int iJ = j(curve);
        int i10 = a.f87994a[format.ordinal()];
        if (i10 == 1) {
            int i11 = (iJ * 2) + 1;
            byte[] bArr = new byte[i11];
            byte[] bArrB = com.google.crypto.tink.internal.a.b(point.getAffineX());
            byte[] bArrB2 = com.google.crypto.tink.internal.a.b(point.getAffineY());
            System.arraycopy(bArrB2, 0, bArr, i11 - bArrB2.length, bArrB2.length);
            System.arraycopy(bArrB, 0, bArr, (iJ + 1) - bArrB.length, bArrB.length);
            bArr[0] = 4;
            return bArr;
        }
        if (i10 != 2) {
            if (i10 != 3) {
                throw new GeneralSecurityException("invalid format:" + format);
            }
            int i12 = iJ + 1;
            byte[] bArr2 = new byte[i12];
            byte[] bArrB3 = com.google.crypto.tink.internal.a.b(point.getAffineX());
            System.arraycopy(bArrB3, 0, bArr2, i12 - bArrB3.length, bArrB3.length);
            bArr2[0] = (byte) (point.getAffineY().testBit(0) ? 3 : 2);
            return bArr2;
        }
        int i13 = iJ * 2;
        byte[] bArr3 = new byte[i13];
        byte[] bArrB4 = com.google.crypto.tink.internal.a.b(point.getAffineX());
        if (bArrB4.length > iJ) {
            bArrB4 = Arrays.copyOfRange(bArrB4, bArrB4.length - iJ, bArrB4.length);
        }
        byte[] bArrB5 = com.google.crypto.tink.internal.a.b(point.getAffineY());
        if (bArrB5.length > iJ) {
            bArrB5 = Arrays.copyOfRange(bArrB5, bArrB5.length - iJ, bArrB5.length);
        }
        System.arraycopy(bArrB5, 0, bArr3, i13 - bArrB5.length, bArrB5.length);
        System.arraycopy(bArrB4, 0, bArr3, iJ - bArrB4.length, bArrB4.length);
        return bArr3;
    }

    private static byte[] G(byte[] bs) {
        int length = 0;
        while (length < bs.length && bs[length] == 0) {
            length++;
        }
        if (length == bs.length) {
            length = bs.length - 1;
        }
        int i10 = (bs[length] & 128) == 128 ? 1 : 0;
        byte[] bArr = new byte[(bs.length - length) + i10];
        System.arraycopy(bs, length, bArr, i10, bs.length - length);
        return bArr;
    }

    public static void H(ECPublicKey publicKey, ECPrivateKey privateKey) throws GeneralSecurityException {
        I(publicKey, privateKey);
        com.google.crypto.tink.internal.g.b(publicKey.getW(), privateKey.getParams().getCurve());
    }

    static void I(ECPublicKey publicKey, ECPrivateKey privateKey) throws GeneralSecurityException {
        try {
            try {
                if (com.google.crypto.tink.internal.g.j(publicKey.getParams(), privateKey.getParams())) {
                    return;
                } else {
                    throw new GeneralSecurityException("invalid public key spec");
                }
            } catch (NullPointerException e10) {
                e = e10;
            }
        } catch (IllegalArgumentException | NullPointerException e11) {
            e = e11;
        }
        throw new GeneralSecurityException(e);
    }

    static void J(byte[] secret, ECPrivateKey privateKey) throws GeneralSecurityException {
        EllipticCurve curve = privateKey.getParams().getCurve();
        BigInteger bigInteger = new BigInteger(1, secret);
        if (bigInteger.signum() == -1 || bigInteger.compareTo(com.google.crypto.tink.internal.g.d(curve)) >= 0) {
            throw new GeneralSecurityException("shared secret is out of range");
        }
        d(bigInteger, true, curve);
    }

    static void a(ECPublicKey key) throws GeneralSecurityException {
        com.google.crypto.tink.internal.g.b(key.getW(), key.getParams().getCurve());
    }

    public static byte[] b(ECPrivateKey myPrivateKey, ECPublicKey peerPublicKey) throws GeneralSecurityException {
        I(peerPublicKey, myPrivateKey);
        return c(myPrivateKey, peerPublicKey.getW());
    }

    public static byte[] c(ECPrivateKey myPrivateKey, ECPoint publicPoint) throws GeneralSecurityException {
        com.google.crypto.tink.internal.g.b(publicPoint, myPrivateKey.getParams().getCurve());
        PublicKey publicKeyGeneratePublic = u.f88031h.a("EC").generatePublic(new ECPublicKeySpec(publicPoint, myPrivateKey.getParams()));
        KeyAgreement keyAgreementA = u.f88029f.a("ECDH");
        keyAgreementA.init(myPrivateKey);
        try {
            keyAgreementA.doPhase(publicKeyGeneratePublic, true);
            byte[] bArrGenerateSecret = keyAgreementA.generateSecret();
            J(bArrGenerateSecret, myPrivateKey);
            return bArrGenerateSecret;
        } catch (IllegalStateException e10) {
            throw new GeneralSecurityException(e10);
        }
    }

    private static BigInteger d(BigInteger x10, boolean lsb, EllipticCurve curve) throws GeneralSecurityException {
        BigInteger bigIntegerD = com.google.crypto.tink.internal.g.d(curve);
        BigInteger bigIntegerB = B(x10.multiply(x10).add(curve.getA()).multiply(x10).add(curve.getB()).mod(bigIntegerD), bigIntegerD);
        return lsb != bigIntegerB.testBit(0) ? bigIntegerD.subtract(bigIntegerB).mod(bigIntegerD) : bigIntegerB;
    }

    public static ECPoint e(EllipticCurve curve, d format, byte[] encoded) throws GeneralSecurityException {
        return D(curve, format, encoded);
    }

    public static byte[] f(byte[] der, int ieeeLength) throws GeneralSecurityException {
        if (!A(der)) {
            throw new GeneralSecurityException("Invalid DER encoding");
        }
        byte[] bArr = new byte[ieeeLength];
        int i10 = (der[1] & 255) >= 128 ? 3 : 2;
        int i11 = i10 + 1;
        int i12 = i10 + 2;
        int i13 = der[i11];
        int i14 = der[i12] == 0 ? 1 : 0;
        System.arraycopy(der, i12 + i14, bArr, ((ieeeLength / 2) - i13) + i14, i13 - i14);
        int i15 = i13 + 1 + i12;
        int i16 = i15 + 1;
        int i17 = der[i15];
        int i18 = der[i16] != 0 ? 0 : 1;
        System.arraycopy(der, i16 + i18, bArr, (ieeeLength - i17) + i18, i17 - i18);
        return bArr;
    }

    public static byte[] g(byte[] ieee) throws GeneralSecurityException {
        byte[] bArr;
        int i10;
        if (ieee.length % 2 != 0 || ieee.length == 0 || ieee.length > 132) {
            throw new GeneralSecurityException("Invalid IEEE_P1363 encoding");
        }
        byte[] bArrG = G(Arrays.copyOf(ieee, ieee.length / 2));
        byte[] bArrG2 = G(Arrays.copyOfRange(ieee, ieee.length / 2, ieee.length));
        int length = bArrG.length + 4 + bArrG2.length;
        if (length >= 128) {
            bArr = new byte[length + 3];
            bArr[0] = 48;
            bArr[1] = -127;
            bArr[2] = (byte) length;
            i10 = 3;
        } else {
            bArr = new byte[length + 2];
            bArr[0] = 48;
            bArr[1] = (byte) length;
            i10 = 2;
        }
        int i11 = i10 + 1;
        bArr[i10] = 2;
        int i12 = i10 + 2;
        bArr[i11] = (byte) bArrG.length;
        System.arraycopy(bArrG, 0, bArr, i12, bArrG.length);
        int length2 = i12 + bArrG.length;
        bArr[length2] = 2;
        bArr[length2 + 1] = (byte) bArrG2.length;
        System.arraycopy(bArrG2, 0, bArr, length2 + 2, bArrG2.length);
        return bArr;
    }

    public static int h(EllipticCurve curve, d format) throws GeneralSecurityException {
        int iJ = j(curve);
        int i10 = a.f87994a[format.ordinal()];
        if (i10 == 1) {
            return (iJ * 2) + 1;
        }
        if (i10 == 2) {
            return iJ * 2;
        }
        if (i10 == 3) {
            return iJ + 1;
        }
        throw new GeneralSecurityException("unknown EC point format");
    }

    public static int i(EllipticCurve curve) throws GeneralSecurityException {
        return com.google.crypto.tink.internal.g.d(curve).subtract(BigInteger.ONE).bitLength();
    }

    public static int j(EllipticCurve curve) throws GeneralSecurityException {
        return (i(curve) + 7) / 8;
    }

    public static KeyPair k(b curve) throws GeneralSecurityException {
        return l(m(curve));
    }

    public static KeyPair l(ECParameterSpec spec) throws GeneralSecurityException {
        KeyPairGenerator keyPairGeneratorA = u.f88030g.a("EC");
        keyPairGeneratorA.initialize(spec);
        return keyPairGeneratorA.generateKeyPair();
    }

    public static ECParameterSpec m(b curve) throws NoSuchAlgorithmException {
        int i10 = a.f87995b[curve.ordinal()];
        if (i10 == 1) {
            return com.google.crypto.tink.internal.g.f85930a;
        }
        if (i10 == 2) {
            return com.google.crypto.tink.internal.g.f85931b;
        }
        if (i10 == 3) {
            return com.google.crypto.tink.internal.g.f85932c;
        }
        throw new NoSuchAlgorithmException("curve not implemented:" + curve);
    }

    public static ECPrivateKey n(b curve, final byte[] keyValue) throws GeneralSecurityException {
        return (ECPrivateKey) u.f88031h.a("EC").generatePrivate(new ECPrivateKeySpec(com.google.crypto.tink.internal.a.a(keyValue), m(curve)));
    }

    public static ECPrivateKey o(final byte[] pkcs8PrivateKey) throws GeneralSecurityException {
        return (ECPrivateKey) u.f88031h.a("EC").generatePrivate(new PKCS8EncodedKeySpec(pkcs8PrivateKey));
    }

    public static ECPublicKey p(b curve, d pointFormat, final byte[] publicKey) throws GeneralSecurityException {
        return r(m(curve), pointFormat, publicKey);
    }

    public static ECPublicKey q(b curve, final byte[] x10, final byte[] y10) throws GeneralSecurityException {
        ECParameterSpec eCParameterSpecM = m(curve);
        ECPoint eCPoint = new ECPoint(new BigInteger(1, x10), new BigInteger(1, y10));
        com.google.crypto.tink.internal.g.b(eCPoint, eCParameterSpecM.getCurve());
        return (ECPublicKey) u.f88031h.a("EC").generatePublic(new ECPublicKeySpec(eCPoint, eCParameterSpecM));
    }

    public static ECPublicKey r(ECParameterSpec spec, d pointFormat, final byte[] publicKey) throws GeneralSecurityException {
        return (ECPublicKey) u.f88031h.a("EC").generatePublic(new ECPublicKeySpec(D(spec.getCurve(), pointFormat, publicKey), spec));
    }

    public static ECPublicKey s(final byte[] x509PublicKey) throws GeneralSecurityException {
        return (ECPublicKey) u.f88031h.a("EC").generatePublic(new X509EncodedKeySpec(x509PublicKey));
    }

    public static BigInteger t(EllipticCurve curve) throws GeneralSecurityException {
        return com.google.crypto.tink.internal.g.d(curve);
    }

    public static ECParameterSpec u() {
        return com.google.crypto.tink.internal.g.f85930a;
    }

    public static ECParameterSpec v() {
        return com.google.crypto.tink.internal.g.f85931b;
    }

    public static ECParameterSpec w() {
        return com.google.crypto.tink.internal.g.f85932c;
    }

    @Deprecated
    public static BigInteger x(BigInteger x10, boolean lsb, EllipticCurve curve) throws GeneralSecurityException {
        return d(x10, lsb, curve);
    }

    public static boolean y(ECParameterSpec spec) {
        return com.google.crypto.tink.internal.g.i(spec);
    }

    public static boolean z(ECParameterSpec one, ECParameterSpec two) {
        return com.google.crypto.tink.internal.g.j(one, two);
    }
}