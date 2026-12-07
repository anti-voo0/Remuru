package com.qiniu.android.utils;

import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: compiled from: Etag.java */
/* JADX INFO: loaded from: classes5.dex */
public final class i {
    private i() {
    }

    public static String a(byte[] bArr) {
        return b(bArr, 0, bArr.length);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x002d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String b(byte[] bArr, int i10, int i11) throws Throwable {
        ByteArrayInputStream byteArrayInputStream;
        ByteArrayInputStream byteArrayInputStream2 = null;
        try {
            byteArrayInputStream = new ByteArrayInputStream(bArr, i10, i11);
            try {
                try {
                    String strG = g(byteArrayInputStream, i11);
                    try {
                        byteArrayInputStream.close();
                        return strG;
                    } catch (Exception e10) {
                        e10.printStackTrace();
                        return strG;
                    }
                } catch (IOException e11) {
                    e = e11;
                    e.printStackTrace();
                    if (byteArrayInputStream != null) {
                        try {
                            byteArrayInputStream.close();
                        } catch (Exception e12) {
                            e12.printStackTrace();
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                byteArrayInputStream2 = byteArrayInputStream;
                if (byteArrayInputStream2 != null) {
                    try {
                        byteArrayInputStream2.close();
                    } catch (Exception e13) {
                        e13.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (IOException e14) {
            e = e14;
            byteArrayInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            if (byteArrayInputStream2 != null) {
            }
            throw th;
        }
    }

    public static String c(File file) throws Throwable {
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                String strG = g(fileInputStream2, file.length());
                try {
                    fileInputStream2.close();
                    return strG;
                } catch (Exception e10) {
                    e10.printStackTrace();
                    return strG;
                }
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStream2;
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static String d(String str) throws IOException {
        return c(new File(str));
    }

    private static byte[] e(byte[] bArr, InputStream inputStream, int i10) throws IOException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("sha-1");
            int length = bArr.length;
            while (i10 != 0) {
                int i11 = length > i10 ? i10 : length;
                inputStream.read(bArr, 0, i11);
                messageDigest.update(bArr, 0, i11);
                i10 -= i11;
            }
            return messageDigest.digest();
        } catch (NoSuchAlgorithmException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    private static String f(byte[][] bArr) {
        byte b10;
        byte[] bArrDigest = bArr[0];
        int length = bArrDigest.length;
        byte[] bArr2 = new byte[length + 1];
        if (bArr.length != 1) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("sha-1");
                for (byte[] bArr3 : bArr) {
                    messageDigest.update(bArr3);
                }
                bArrDigest = messageDigest.digest();
                b10 = -106;
            } catch (NoSuchAlgorithmException e10) {
                e10.printStackTrace();
                return null;
            }
        } else {
            b10 = com.google.common.base.c.f81835z;
        }
        bArr2[0] = b10;
        System.arraycopy(bArrDigest, 0, bArr2, 1, length);
        return Base64.encodeToString(bArr2, 10);
    }

    public static String g(InputStream inputStream, long j10) throws IOException {
        if (j10 == 0) {
            return "Fto5o-5ea0sNMlW_75VgGJCv2AcJ";
        }
        byte[] bArr = new byte[65536];
        int i10 = (int) ((4194303 + j10) / 4194304);
        byte[][] bArr2 = new byte[i10][];
        for (int i11 = 0; i11 < i10; i11++) {
            long j11 = j10 - (((long) i11) * 4194304);
            if (j11 > 4194304) {
                j11 = 4194304;
            }
            bArr2[i11] = e(bArr, inputStream, (int) j11);
        }
        return f(bArr2);
    }
}