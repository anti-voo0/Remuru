package com.loc;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import okio.h1;

/* JADX INFO: compiled from: Encrypt.java */
/* JADX INFO: loaded from: classes5.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f92768a = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f92769b = new byte[128];

    static {
        int i10 = 48;
        for (int i11 = 0; i11 < 128; i11++) {
            f92769b[i11] = -1;
        }
        for (int i12 = 65; i12 <= 90; i12++) {
            f92769b[i12] = (byte) (i12 - 65);
        }
        for (int i13 = 97; i13 <= 122; i13++) {
            f92769b[i13] = (byte) (i13 - 71);
        }
        while (true) {
            byte[] bArr = f92769b;
            if (i10 > 57) {
                bArr[43] = 62;
                bArr[47] = h1.f115764a;
                return;
            } else {
                bArr[i10] = (byte) (i10 + 4);
                i10++;
            }
        }
    }

    public static String a(String str) {
        return y.a(b(str));
    }

    public static String b(byte[] bArr) {
        try {
            return d(bArr);
        } catch (Throwable th) {
            at.a(th, "er", "e64");
            return null;
        }
    }

    public static String c(byte[] bArr) {
        try {
            return d(bArr);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    private static String d(byte[] bArr) {
        String str;
        StringBuffer stringBuffer = new StringBuffer();
        int length = bArr.length;
        int i10 = 0;
        while (i10 < length) {
            int i11 = i10 + 1;
            byte b10 = bArr[i10];
            int i12 = b10 & 255;
            if (i11 == length) {
                char[] cArr = f92768a;
                stringBuffer.append(cArr[i12 >>> 2]);
                stringBuffer.append(cArr[(b10 & 3) << 4]);
                str = "==";
            } else {
                int i13 = i10 + 2;
                byte b11 = bArr[i11];
                if (i13 == length) {
                    char[] cArr2 = f92768a;
                    stringBuffer.append(cArr2[i12 >>> 2]);
                    stringBuffer.append(cArr2[((b10 & 3) << 4) | ((b11 & 240) >>> 4)]);
                    stringBuffer.append(cArr2[(b11 & com.google.common.base.c.f81826q) << 2]);
                    str = "=";
                } else {
                    i10 += 3;
                    byte b12 = bArr[i13];
                    char[] cArr3 = f92768a;
                    stringBuffer.append(cArr3[i12 >>> 2]);
                    stringBuffer.append(cArr3[((b10 & 3) << 4) | ((b11 & 240) >>> 4)]);
                    stringBuffer.append(cArr3[((b11 & com.google.common.base.c.f81826q) << 2) | ((b12 & 192) >>> 6)]);
                    stringBuffer.append(cArr3[b12 & h1.f115764a]);
                }
            }
            stringBuffer.append(str);
            break;
        }
        return stringBuffer.toString();
    }

    public static byte[] a(byte[] bArr) throws BadPaddingException, InvalidKeySpecException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException, CertificateException, NullPointerException {
        KeyGenerator keyGenerator = KeyGenerator.getInstance(y.c("EQUVT"));
        if (keyGenerator == null) {
            return null;
        }
        keyGenerator.init(256);
        byte[] encoded = keyGenerator.generateKey().getEncoded();
        PublicKey publicKeyD = y.d();
        if (publicKeyD == null) {
            return null;
        }
        byte[] bArrA = a(encoded, publicKeyD);
        byte[] bArrA2 = a(encoded, bArr);
        byte[] bArr2 = new byte[bArrA.length + bArrA2.length];
        System.arraycopy(bArrA, 0, bArr2, 0, bArrA.length);
        System.arraycopy(bArrA2, 0, bArr2, bArrA.length, bArrA2.length);
        return bArr2;
    }

    public static byte[] b(String str) {
        int i10;
        byte b10;
        int i11;
        byte b11;
        int i12 = 0;
        if (str == null) {
            return new byte[0];
        }
        byte[] bArrA = y.a(str);
        int length = bArrA.length;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        while (i12 < length) {
            while (true) {
                i10 = i12 + 1;
                b10 = f92769b[bArrA[i12]];
                if (i10 >= length || b10 != -1) {
                    break;
                }
                i12 = i10;
            }
            if (b10 == -1) {
                break;
            }
            while (true) {
                i11 = i10 + 1;
                b11 = f92769b[bArrA[i10]];
                if (i11 >= length || b11 != -1) {
                    break;
                }
                i10 = i11;
            }
            if (b11 == -1) {
                break;
            }
            byteArrayOutputStream.write((b10 << 2) | ((b11 & 48) >>> 4));
            while (i11 != length) {
                int i13 = i11 + 1;
                byte b12 = bArrA[i11];
                if (b12 == 61) {
                    return byteArrayOutputStream.toByteArray();
                }
                byte b13 = f92769b[b12];
                if (i13 >= length || b13 != -1) {
                    if (b13 == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(((b11 & com.google.common.base.c.f81826q) << 4) | ((b13 & 60) >>> 2));
                    while (i13 != length) {
                        int i14 = i13 + 1;
                        byte b14 = bArrA[i13];
                        if (b14 == 61) {
                            return byteArrayOutputStream.toByteArray();
                        }
                        byte b15 = f92769b[b14];
                        if (i14 < length && b15 == -1) {
                            i13 = i14;
                        } else {
                            if (b15 == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(b15 | ((b13 & 3) << 6));
                            i12 = i14;
                        }
                    }
                    return byteArrayOutputStream.toByteArray();
                }
                i11 = i13;
            }
            return byteArrayOutputStream.toByteArray();
        }
        return byteArrayOutputStream.toByteArray();
    }

    private static byte[] c(byte[] bArr, byte[] bArr2, byte[] bArr3) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr3);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, y.c("EQUVT"));
        Cipher cipher = Cipher.getInstance(y.c("CQUVTL0NCQy9QS0NTNVBhZGRpbmc"));
        try {
            cipher.init(1, secretKeySpec, ivParameterSpec);
        } catch (InvalidAlgorithmParameterException e10) {
            e10.printStackTrace();
        }
        return cipher.doFinal(bArr2);
    }

    static byte[] a(byte[] bArr, Key key) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        Cipher cipher = Cipher.getInstance(y.c("CUlNBL0VDQi9QS0NTMVBhZGRpbmc"));
        cipher.init(1, key);
        return cipher.doFinal(bArr);
    }

    public static byte[] b(byte[] bArr, byte[] bArr2, byte[] bArr3) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        return c(bArr, bArr2, bArr3);
    }

    private static byte[] a(byte[] bArr, byte[] bArr2) {
        try {
            return c(bArr, bArr2, y.c());
        } catch (Throwable th) {
            at.a(th, "er", "asEn");
            return null;
        }
    }

    public static byte[] a(byte[] bArr, byte[] bArr2, byte[] bArr3) throws Exception {
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr3);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, y.c("EQUVT"));
        Cipher cipher = Cipher.getInstance(y.c("CQUVTL0NCQy9QS0NTNVBhZGRpbmc"));
        cipher.init(2, secretKeySpec, ivParameterSpec);
        return cipher.doFinal(bArr2);
    }
}