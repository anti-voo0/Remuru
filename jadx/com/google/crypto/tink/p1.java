package com.google.crypto.tink;

import com.google.crypto.tink.subtle.w;
import java.io.BufferedReader;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.ECKey;
import java.security.interfaces.RSAKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'RSA_PSS_2048_SHA256' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: PemKeyType.java */
/* JADX INFO: loaded from: classes5.dex */
public final class p1 {
    private static final /* synthetic */ p1[] $VALUES;
    public static final p1 ECDSA_P256_SHA256;
    public static final p1 ECDSA_P384_SHA384;
    public static final p1 ECDSA_P521_SHA512;
    public static final p1 RSA_PSS_2048_SHA256;
    public static final p1 RSA_PSS_3072_SHA256;
    public static final p1 RSA_PSS_4096_SHA256;
    public static final p1 RSA_PSS_4096_SHA512;
    public static final p1 RSA_SIGN_PKCS1_2048_SHA256;
    public static final p1 RSA_SIGN_PKCS1_3072_SHA256;
    public static final p1 RSA_SIGN_PKCS1_4096_SHA256;
    public static final p1 RSA_SIGN_PKCS1_4096_SHA512;
    public final String algorithm;
    public final w.a hash;
    public final int keySizeInBits;
    public final String keyType;
    private static final String MARKER = "-----";
    private static final String PRIVATE_KEY = "PRIVATE KEY";
    private static final String PUBLIC_KEY = "PUBLIC KEY";
    private static final String END = "-----END ";
    private static final String BEGIN = "-----BEGIN ";

    static {
        w.a aVar = w.a.SHA256;
        p1 p1Var = new p1("RSA_PSS_2048_SHA256", 0, "RSA", "RSASSA-PSS", 2048, aVar);
        RSA_PSS_2048_SHA256 = p1Var;
        p1 p1Var2 = new p1("RSA_PSS_3072_SHA256", 1, "RSA", "RSASSA-PSS", 3072, aVar);
        RSA_PSS_3072_SHA256 = p1Var2;
        p1 p1Var3 = new p1("RSA_PSS_4096_SHA256", 2, "RSA", "RSASSA-PSS", 4096, aVar);
        RSA_PSS_4096_SHA256 = p1Var3;
        w.a aVar2 = w.a.SHA512;
        p1 p1Var4 = new p1("RSA_PSS_4096_SHA512", 3, "RSA", "RSASSA-PSS", 4096, aVar2);
        RSA_PSS_4096_SHA512 = p1Var4;
        p1 p1Var5 = new p1("RSA_SIGN_PKCS1_2048_SHA256", 4, "RSA", "RSASSA-PKCS1-v1_5", 2048, aVar);
        RSA_SIGN_PKCS1_2048_SHA256 = p1Var5;
        p1 p1Var6 = new p1("RSA_SIGN_PKCS1_3072_SHA256", 5, "RSA", "RSASSA-PKCS1-v1_5", 3072, aVar);
        RSA_SIGN_PKCS1_3072_SHA256 = p1Var6;
        p1 p1Var7 = new p1("RSA_SIGN_PKCS1_4096_SHA256", 6, "RSA", "RSASSA-PKCS1-v1_5", 4096, aVar);
        RSA_SIGN_PKCS1_4096_SHA256 = p1Var7;
        p1 p1Var8 = new p1("RSA_SIGN_PKCS1_4096_SHA512", 7, "RSA", "RSASSA-PKCS1-v1_5", 4096, aVar2);
        RSA_SIGN_PKCS1_4096_SHA512 = p1Var8;
        p1 p1Var9 = new p1("ECDSA_P256_SHA256", 8, "EC", "ECDSA", 256, aVar);
        ECDSA_P256_SHA256 = p1Var9;
        p1 p1Var10 = new p1("ECDSA_P384_SHA384", 9, "EC", "ECDSA", 384, w.a.SHA384);
        ECDSA_P384_SHA384 = p1Var10;
        p1 p1Var11 = new p1("ECDSA_P521_SHA512", 10, "EC", "ECDSA", 521, aVar2);
        ECDSA_P521_SHA512 = p1Var11;
        $VALUES = new p1[]{p1Var, p1Var2, p1Var3, p1Var4, p1Var5, p1Var6, p1Var7, p1Var8, p1Var9, p1Var10, p1Var11};
    }

    private p1(String $enum$name, int $enum$ordinal, String keyType, String algorithm, int keySizeInBits, w.a hash) {
        this.keyType = keyType;
        this.algorithm = algorithm;
        this.keySizeInBits = keySizeInBits;
        this.hash = hash;
    }

    private Key a(final byte[] key) throws GeneralSecurityException {
        PrivateKey privateKeyGeneratePrivate = com.google.crypto.tink.subtle.u.f88031h.a(this.keyType).generatePrivate(new PKCS8EncodedKeySpec(key));
        d(privateKeyGeneratePrivate);
        return privateKeyGeneratePrivate;
    }

    private Key b(final byte[] key) throws GeneralSecurityException {
        PublicKey publicKeyGeneratePublic = com.google.crypto.tink.subtle.u.f88031h.a(this.keyType).generatePublic(new X509EncodedKeySpec(key));
        d(publicKeyGeneratePublic);
        return publicKeyGeneratePublic;
    }

    @y5.a
    private Key d(Key key) throws GeneralSecurityException {
        if (this.keyType.equals("RSA")) {
            int iBitLength = ((RSAKey) key).getModulus().bitLength();
            if (iBitLength != this.keySizeInBits) {
                throw new GeneralSecurityException(String.format("invalid RSA key size, want %d got %d", Integer.valueOf(this.keySizeInBits), Integer.valueOf(iBitLength)));
            }
        } else {
            ECParameterSpec params = ((ECKey) key).getParams();
            if (!com.google.crypto.tink.internal.g.i(params)) {
                throw new GeneralSecurityException("unsupport EC spec: " + params.toString());
            }
            int i10 = com.google.crypto.tink.subtle.s.i(params.getCurve());
            if (i10 != this.keySizeInBits) {
                throw new GeneralSecurityException(String.format("invalid EC key size, want %d got %d", Integer.valueOf(this.keySizeInBits), Integer.valueOf(i10)));
            }
        }
        return key;
    }

    public static p1 valueOf(String name) {
        return (p1) Enum.valueOf(p1.class, name);
    }

    public static p1[] values() {
        return (p1[]) $VALUES.clone();
    }

    @tb.h
    public Key c(BufferedReader reader) throws IOException {
        String strSubstring;
        int iIndexOf;
        byte[] bArrB;
        String line = reader.readLine();
        while (line != null && !line.startsWith("-----BEGIN ")) {
            line = reader.readLine();
        }
        if (line == null || (iIndexOf = (strSubstring = line.trim().substring(11)).indexOf("-----")) < 0) {
            return null;
        }
        String strSubstring2 = strSubstring.substring(0, iIndexOf);
        String strA = android.support.v4.media.d.a("-----END ", strSubstring2, "-----");
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            String line2 = reader.readLine();
            if (line2 != null) {
                if (line2.indexOf(":") <= 0) {
                    if (!line2.contains(strA)) {
                        sb2.append(line2);
                    }
                }
            }
            try {
                bArrB = com.google.crypto.tink.subtle.g.b(sb2.toString(), 0);
            } catch (IllegalArgumentException | GeneralSecurityException unused) {
            }
            if (strSubstring2.contains("PUBLIC KEY")) {
                return b(bArrB);
            }
            if (strSubstring2.contains("PRIVATE KEY")) {
                return a(bArrB);
            }
            return null;
        }
    }
}