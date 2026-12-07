package com.google.crypto.tink.internal;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.spec.ECField;
import java.security.spec.ECFieldFp;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;

/* JADX INFO: compiled from: EllipticCurvesUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ECParameterSpec f85930a = f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ECParameterSpec f85931b = g();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ECParameterSpec f85932c = h();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final BigInteger f85933d = BigInteger.valueOf(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final BigInteger f85934e = BigInteger.valueOf(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final BigInteger f85935f = BigInteger.valueOf(4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final BigInteger f85936g = BigInteger.valueOf(8);

    /* JADX INFO: compiled from: EllipticCurvesUtil.java */
    static class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final a f85937d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        BigInteger f85938a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        BigInteger f85939b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        BigInteger f85940c;

        static {
            BigInteger bigInteger = BigInteger.ONE;
            f85937d = new a(bigInteger, bigInteger, BigInteger.ZERO);
        }

        a(BigInteger x10, BigInteger y10, BigInteger z10) {
            this.f85938a = x10;
            this.f85939b = y10;
            this.f85940c = z10;
        }

        boolean a() {
            return this.f85940c.equals(BigInteger.ZERO);
        }

        ECPoint b(BigInteger modulus) {
            if (a()) {
                return ECPoint.POINT_INFINITY;
            }
            BigInteger bigIntegerModInverse = this.f85940c.modInverse(modulus);
            BigInteger bigIntegerMod = bigIntegerModInverse.multiply(bigIntegerModInverse).mod(modulus);
            return new ECPoint(this.f85938a.multiply(bigIntegerMod).mod(modulus), this.f85939b.multiply(bigIntegerMod).mod(modulus).multiply(bigIntegerModInverse).mod(modulus));
        }
    }

    private g() {
    }

    static a a(a p12, a p22, BigInteger a10, BigInteger modulus) {
        if (p12.a()) {
            return p22;
        }
        if (p22.a()) {
            return p12;
        }
        BigInteger bigInteger = p12.f85940c;
        BigInteger bigIntegerMod = bigInteger.multiply(bigInteger).mod(modulus);
        BigInteger bigInteger2 = p22.f85940c;
        BigInteger bigIntegerMod2 = bigInteger2.multiply(bigInteger2).mod(modulus);
        BigInteger bigIntegerMod3 = p12.f85938a.multiply(bigIntegerMod2).mod(modulus);
        BigInteger bigIntegerMod4 = p22.f85938a.multiply(bigIntegerMod).mod(modulus);
        BigInteger bigIntegerMod5 = p12.f85939b.multiply(p22.f85940c).mod(modulus).multiply(bigIntegerMod2).mod(modulus);
        BigInteger bigIntegerMod6 = p22.f85939b.multiply(p12.f85940c).mod(modulus).multiply(bigIntegerMod).mod(modulus);
        if (bigIntegerMod3.equals(bigIntegerMod4)) {
            return !bigIntegerMod5.equals(bigIntegerMod6) ? a.f85937d : c(p12, a10, modulus);
        }
        BigInteger bigIntegerMod7 = bigIntegerMod4.subtract(bigIntegerMod3).mod(modulus);
        BigInteger bigIntegerMod8 = bigIntegerMod7.multiply(f85935f).multiply(bigIntegerMod7).mod(modulus);
        BigInteger bigIntegerMod9 = bigIntegerMod7.multiply(bigIntegerMod8).mod(modulus);
        BigInteger bigIntegerSubtract = bigIntegerMod6.subtract(bigIntegerMod5);
        BigInteger bigInteger3 = f85933d;
        BigInteger bigIntegerMod10 = bigIntegerSubtract.multiply(bigInteger3).mod(modulus);
        BigInteger bigIntegerMod11 = bigIntegerMod3.multiply(bigIntegerMod8).mod(modulus);
        BigInteger bigIntegerMod12 = bigIntegerMod10.multiply(bigIntegerMod10).mod(modulus).subtract(bigIntegerMod9).subtract(bigIntegerMod11.multiply(bigInteger3)).mod(modulus);
        BigInteger bigIntegerMod13 = bigIntegerMod10.multiply(bigIntegerMod11.subtract(bigIntegerMod12)).subtract(bigIntegerMod5.multiply(bigInteger3).multiply(bigIntegerMod9)).mod(modulus);
        BigInteger bigIntegerAdd = p12.f85940c.add(p22.f85940c);
        return new a(bigIntegerMod12, bigIntegerMod13, bigIntegerAdd.multiply(bigIntegerAdd).mod(modulus).subtract(bigIntegerMod).subtract(bigIntegerMod2).multiply(bigIntegerMod7).mod(modulus));
    }

    public static void b(ECPoint point, EllipticCurve ec2) throws GeneralSecurityException {
        BigInteger bigIntegerD = d(ec2);
        BigInteger affineX = point.getAffineX();
        BigInteger affineY = point.getAffineY();
        if (affineX == null || affineY == null) {
            throw new GeneralSecurityException("point is at infinity");
        }
        if (affineX.signum() == -1 || affineX.compareTo(bigIntegerD) >= 0) {
            throw new GeneralSecurityException("x is out of range");
        }
        if (affineY.signum() == -1 || affineY.compareTo(bigIntegerD) >= 0) {
            throw new GeneralSecurityException("y is out of range");
        }
        if (!affineY.multiply(affineY).mod(bigIntegerD).equals(affineX.multiply(affineX).add(ec2.getA()).multiply(affineX).add(ec2.getB()).mod(bigIntegerD))) {
            throw new GeneralSecurityException("Point is not on curve");
        }
    }

    static a c(a p10, BigInteger a10, BigInteger modulus) {
        if (p10.f85939b.equals(BigInteger.ZERO)) {
            return a.f85937d;
        }
        BigInteger bigInteger = p10.f85938a;
        BigInteger bigIntegerMod = bigInteger.multiply(bigInteger).mod(modulus);
        BigInteger bigInteger2 = p10.f85939b;
        BigInteger bigIntegerMod2 = bigInteger2.multiply(bigInteger2).mod(modulus);
        BigInteger bigIntegerMod3 = bigIntegerMod2.multiply(bigIntegerMod2).mod(modulus);
        BigInteger bigInteger3 = p10.f85940c;
        BigInteger bigIntegerMod4 = bigInteger3.multiply(bigInteger3).mod(modulus);
        BigInteger bigIntegerAdd = p10.f85938a.add(bigIntegerMod2);
        BigInteger bigIntegerSubtract = bigIntegerAdd.multiply(bigIntegerAdd).mod(modulus).subtract(bigIntegerMod).subtract(bigIntegerMod3);
        BigInteger bigInteger4 = f85933d;
        BigInteger bigIntegerMultiply = bigIntegerSubtract.multiply(bigInteger4);
        BigInteger bigIntegerAdd2 = bigIntegerMod.multiply(f85934e).add(a10.multiply(bigIntegerMod4).multiply(bigIntegerMod4).mod(modulus));
        BigInteger bigIntegerMod5 = bigIntegerAdd2.multiply(bigIntegerAdd2).mod(modulus).subtract(bigIntegerMultiply.multiply(bigInteger4)).mod(modulus);
        BigInteger bigIntegerMod6 = bigIntegerAdd2.multiply(bigIntegerMultiply.subtract(bigIntegerMod5)).mod(modulus).subtract(bigIntegerMod3.multiply(f85936g)).mod(modulus);
        BigInteger bigIntegerAdd3 = p10.f85939b.add(p10.f85940c);
        return new a(bigIntegerMod5, bigIntegerMod6, bigIntegerAdd3.multiply(bigIntegerAdd3).mod(modulus).subtract(bigIntegerMod2).subtract(bigIntegerMod4).mod(modulus));
    }

    public static BigInteger d(EllipticCurve curve) throws GeneralSecurityException {
        ECField field = curve.getField();
        if (field instanceof ECFieldFp) {
            return ((ECFieldFp) field).getP();
        }
        throw new GeneralSecurityException("Only curves over prime order fields are supported");
    }

    private static ECParameterSpec e(String decimalP, String decimalN, String hexB, String hexGX, String hexGY) {
        BigInteger bigInteger = new BigInteger(decimalP);
        return new ECParameterSpec(new EllipticCurve(new ECFieldFp(bigInteger), bigInteger.subtract(new BigInteger("3")), new BigInteger(hexB, 16)), new ECPoint(new BigInteger(hexGX, 16), new BigInteger(hexGY, 16)), new BigInteger(decimalN), 1);
    }

    private static ECParameterSpec f() {
        return e("115792089210356248762697446949407573530086143415290314195533631308867097853951", "115792089210356248762697446949407573529996955224135760342422259061068512044369", "5ac635d8aa3a93e7b3ebbd55769886bc651d06b0cc53b0f63bce3c3e27d2604b", "6b17d1f2e12c4247f8bce6e563a440f277037d812deb33a0f4a13945d898c296", "4fe342e2fe1a7f9b8ee7eb4a7c0f9e162bce33576b315ececbb6406837bf51f5");
    }

    private static ECParameterSpec g() {
        return e("39402006196394479212279040100143613805079739270465446667948293404245721771496870329047266088258938001861606973112319", "39402006196394479212279040100143613805079739270465446667946905279627659399113263569398956308152294913554433653942643", "b3312fa7e23ee7e4988e056be3f82d19181d9c6efe8141120314088f5013875ac656398d8a2ed19d2a85c8edd3ec2aef", "aa87ca22be8b05378eb1c71ef320ad746e1d3b628ba79b9859f741e082542a385502f25dbf55296c3a545e3872760ab7", "3617de4a96262c6f5d9e98bf9292dc29f8f41dbd289a147ce9da3113b5f0b8c00a60b1ce1d7e819d7a431d7c90ea0e5f");
    }

    private static ECParameterSpec h() {
        return e("6864797660130609714981900799081393217269435300143305409394463459185543183397656052122559640661454554977296311391480858037121987999716643812574028291115057151", "6864797660130609714981900799081393217269435300143305409394463459185543183397655394245057746333217197532963996371363321113864768612440380340372808892707005449", "051953eb9618e1c9a1f929a21a0b68540eea2da725b99b315f3b8b489918ef109e156193951ec7e937b1652c0bd3bb1bf073573df883d2c34f1ef451fd46b503f00", "c6858e06b70404e9cd9e3ecb662395b4429c648139053fb521f828af606b4d3dbaa14b5e77efe75928fe1dc127a2ffa8de3348b3c1856a429bf97e7e31c2e5bd66", "11839296a789a3bc0045c8a5fb42c7d1bd998f54449579b446817afbd17273e662c97ee72995ef42640c550b9013fad0761353c7086a272c24088be94769fd16650");
    }

    public static boolean i(ECParameterSpec spec) {
        return j(spec, f85930a) || j(spec, f85931b) || j(spec, f85932c);
    }

    public static boolean j(ECParameterSpec one, ECParameterSpec two) {
        return one.getCurve().equals(two.getCurve()) && one.getGenerator().equals(two.getGenerator()) && one.getOrder().equals(two.getOrder()) && one.getCofactor() == two.getCofactor();
    }

    public static ECPoint k(BigInteger x10, ECParameterSpec spec) throws GeneralSecurityException {
        if (!i(spec)) {
            throw new GeneralSecurityException("spec must be NIST P256, P384 or P521");
        }
        if (x10.signum() != 1) {
            throw new GeneralSecurityException("k must be positive");
        }
        if (x10.compareTo(spec.getOrder()) >= 0) {
            throw new GeneralSecurityException("k must be smaller than the order of the generator");
        }
        EllipticCurve curve = spec.getCurve();
        ECPoint generator = spec.getGenerator();
        b(generator, curve);
        BigInteger a10 = spec.getCurve().getA();
        BigInteger bigIntegerD = d(curve);
        a aVarL = l(ECPoint.POINT_INFINITY, bigIntegerD);
        a aVarL2 = l(generator, bigIntegerD);
        for (int iBitLength = x10.bitLength(); iBitLength >= 0; iBitLength--) {
            if (x10.testBit(iBitLength)) {
                aVarL = a(aVarL, aVarL2, a10, bigIntegerD);
                aVarL2 = c(aVarL2, a10, bigIntegerD);
            } else {
                aVarL2 = a(aVarL, aVarL2, a10, bigIntegerD);
                aVarL = c(aVarL, a10, bigIntegerD);
            }
        }
        ECPoint eCPointB = aVarL.b(bigIntegerD);
        b(eCPointB, curve);
        return eCPointB;
    }

    static a l(ECPoint p10, BigInteger modulus) {
        if (p10.equals(ECPoint.POINT_INFINITY)) {
            return a.f85937d;
        }
        BigInteger bigIntegerMod = new BigInteger(1, s0.d((modulus.bitLength() + 8) / 8)).mod(modulus);
        BigInteger bigIntegerMod2 = bigIntegerMod.multiply(bigIntegerMod).mod(modulus);
        return new a(p10.getAffineX().multiply(bigIntegerMod2).mod(modulus), p10.getAffineY().multiply(bigIntegerMod2.multiply(bigIntegerMod).mod(modulus)).mod(modulus), bigIntegerMod);
    }
}