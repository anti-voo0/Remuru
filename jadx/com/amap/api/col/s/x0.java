package com.amap.api.col.s;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import kotlin.io.encoding.Base64;

/* JADX INFO: compiled from: Base64Util.java */
/* JADX INFO: loaded from: classes3.dex */
public class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f71537a = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f71538b = {-9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, -9, okio.h1.f115764a, 52, 53, 54, 55, 56, 57, 58, 59, 60, Base64.f108130k, -9, -9, -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, com.google.common.base.c.f81822m, com.google.common.base.c.f81823n, 13, com.google.common.base.c.f81825p, com.google.common.base.c.f81826q, com.google.common.base.c.f81827r, 17, com.google.common.base.c.f81830u, 19, com.google.common.base.c.f81833x, com.google.common.base.c.f81834y, com.google.common.base.c.f81835z, com.google.common.base.c.A, com.google.common.base.c.B, com.google.common.base.c.C, -9, -9, -9, -9, -9, -9, 26, 27, com.google.common.base.c.F, com.google.common.base.c.G, com.google.common.base.c.H, com.google.common.base.c.I, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte[] f71539c = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final byte[] f71540d = {-9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, 52, 53, 54, 55, 56, 57, 58, 59, 60, Base64.f108130k, -9, -9, -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, com.google.common.base.c.f81822m, com.google.common.base.c.f81823n, 13, com.google.common.base.c.f81825p, com.google.common.base.c.f81826q, com.google.common.base.c.f81827r, 17, com.google.common.base.c.f81830u, 19, com.google.common.base.c.f81833x, com.google.common.base.c.f81834y, com.google.common.base.c.f81835z, com.google.common.base.c.A, com.google.common.base.c.B, com.google.common.base.c.C, -9, -9, -9, -9, okio.h1.f115764a, -9, 26, 27, com.google.common.base.c.F, com.google.common.base.c.G, com.google.common.base.c.H, com.google.common.base.c.I, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final byte[] f71541e = {45, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 95, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final byte[] f71542f = {-9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 0, -9, -9, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, -9, -9, -9, -1, -9, -9, -9, com.google.common.base.c.f81822m, com.google.common.base.c.f81823n, 13, com.google.common.base.c.f81825p, com.google.common.base.c.f81826q, com.google.common.base.c.f81827r, 17, com.google.common.base.c.f81830u, 19, com.google.common.base.c.f81833x, com.google.common.base.c.f81834y, com.google.common.base.c.f81835z, com.google.common.base.c.A, com.google.common.base.c.B, com.google.common.base.c.C, 26, 27, com.google.common.base.c.F, com.google.common.base.c.G, com.google.common.base.c.H, com.google.common.base.c.I, 32, 33, 34, 35, 36, -9, -9, -9, -9, 37, -9, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, Base64.f108130k, 62, okio.h1.f115764a, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final /* synthetic */ boolean f71543g = true;

    private x0() {
    }

    public static String a(byte[] bArr) {
        String strB;
        try {
            strB = b(bArr, bArr.length);
        } catch (IOException e10) {
            if (!f71543g) {
                throw new AssertionError(e10.getMessage());
            }
            strB = null;
        }
        if (f71543g || strB != null) {
            return strB;
        }
        throw new AssertionError();
    }

    private static String b(byte[] bArr, int i10) throws IOException {
        if (bArr == null) {
            throw new NullPointerException("Cannot serialize a null array.");
        }
        if (i10 < 0) {
            throw new IllegalArgumentException("Cannot have length offset: ".concat(String.valueOf(i10)));
        }
        if (i10 > bArr.length) {
            throw new IllegalArgumentException(String.format("Cannot have offset of %d and length of %d with array of length %d", 0, Integer.valueOf(i10), Integer.valueOf(bArr.length)));
        }
        int i11 = ((i10 / 3) * 4) + (i10 % 3 <= 0 ? 0 : 4);
        byte[] bArr2 = new byte[i11];
        int i12 = i10 - 2;
        int i13 = 0;
        int i14 = 0;
        while (i13 < i12) {
            d(bArr, i13, 3, bArr2, i14);
            i13 += 3;
            i14 += 4;
        }
        if (i13 < i10) {
            d(bArr, i13, i10 - i13, bArr2, i14);
            i14 += 4;
        }
        if (i14 <= i11 - 1) {
            byte[] bArr3 = new byte[i14];
            System.arraycopy(bArr2, 0, bArr3, 0, i14);
            bArr2 = bArr3;
        }
        try {
            return new String(bArr2, "US-ASCII");
        } catch (UnsupportedEncodingException unused) {
            return new String(bArr2);
        }
    }

    public static byte[] c(String str) throws IOException {
        return e(str);
    }

    private static byte[] d(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        byte[] bArr3 = f71537a;
        int i13 = (i11 > 0 ? (bArr[i10] << com.google.common.base.c.B) >>> 8 : 0) | (i11 > 1 ? (bArr[i10 + 1] << com.google.common.base.c.B) >>> 16 : 0) | (i11 > 2 ? (bArr[i10 + 2] << com.google.common.base.c.B) >>> 24 : 0);
        if (i11 == 1) {
            bArr2[i12] = bArr3[i13 >>> 18];
            bArr2[i12 + 1] = bArr3[(i13 >>> 12) & 63];
            bArr2[i12 + 2] = Base64.f108130k;
            bArr2[i12 + 3] = Base64.f108130k;
            return bArr2;
        }
        if (i11 == 2) {
            bArr2[i12] = bArr3[i13 >>> 18];
            bArr2[i12 + 1] = bArr3[(i13 >>> 12) & 63];
            bArr2[i12 + 2] = bArr3[(i13 >>> 6) & 63];
            bArr2[i12 + 3] = Base64.f108130k;
            return bArr2;
        }
        if (i11 != 3) {
            return bArr2;
        }
        bArr2[i12] = bArr3[i13 >>> 18];
        bArr2[i12 + 1] = bArr3[(i13 >>> 12) & 63];
        bArr2[i12 + 2] = bArr3[(i13 >>> 6) & 63];
        bArr2[i12 + 3] = bArr3[i13 & 63];
        return bArr2;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:49:0x0055
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1182)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    private static byte[] e(java.lang.String r6) throws java.io.IOException {
        /*
            if (r6 == 0) goto L84
            java.lang.String r0 = "US-ASCII"
            byte[] r6 = r6.getBytes(r0)     // Catch: java.io.UnsupportedEncodingException -> L9
            goto Ld
        L9:
            byte[] r6 = r6.getBytes()
        Ld:
            int r0 = r6.length
            byte[] r6 = f(r6, r0)
            int r0 = r6.length
            r1 = 4
            if (r0 < r1) goto L83
            r0 = 0
            r1 = r6[r0]
            r1 = r1 & 255(0xff, float:3.57E-43)
            r2 = 1
            r2 = r6[r2]
            int r2 = r2 << 8
            r3 = 65280(0xff00, float:9.1477E-41)
            r2 = r2 & r3
            r1 = r1 | r2
            r2 = 35615(0x8b1f, float:4.9907E-41)
            if (r2 != r1) goto L83
            r1 = 2048(0x800, float:2.87E-42)
            byte[] r1 = new byte[r1]
            r2 = 0
            java.io.ByteArrayOutputStream r3 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6e
            r3.<init>()     // Catch: java.lang.Throwable -> L6a java.io.IOException -> L6e
            java.io.ByteArrayInputStream r4 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L66
            r4.<init>(r6)     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L66
            java.util.zip.GZIPInputStream r5 = new java.util.zip.GZIPInputStream     // Catch: java.lang.Throwable -> L5c java.io.IOException -> L5f
            r5.<init>(r4)     // Catch: java.lang.Throwable -> L5c java.io.IOException -> L5f
        L3e:
            int r2 = r5.read(r1)     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4b
            if (r2 < 0) goto L4e
            r3.write(r1, r0, r2)     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4b
            goto L3e
        L48:
            r6 = move-exception
        L49:
            r2 = r3
            goto L79
        L4b:
            r0 = move-exception
        L4c:
            r2 = r3
            goto L71
        L4e:
            byte[] r6 = r3.toByteArray()     // Catch: java.lang.Throwable -> L48 java.io.IOException -> L4b
            r3.close()     // Catch: java.lang.Exception -> L55
        L55:
            r5.close()     // Catch: java.lang.Exception -> L58
        L58:
            r4.close()     // Catch: java.lang.Exception -> L83
            goto L83
        L5c:
            r6 = move-exception
            r5 = r2
            goto L49
        L5f:
            r0 = move-exception
            r5 = r2
            goto L4c
        L62:
            r6 = move-exception
            r4 = r2
            r5 = r4
            goto L49
        L66:
            r0 = move-exception
            r4 = r2
            r5 = r4
            goto L4c
        L6a:
            r6 = move-exception
            r4 = r2
            r5 = r4
            goto L79
        L6e:
            r0 = move-exception
            r4 = r2
            r5 = r4
        L71:
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L78
            r2.close()     // Catch: java.lang.Exception -> L55
            goto L55
        L78:
            r6 = move-exception
        L79:
            r2.close()     // Catch: java.lang.Exception -> L7c
        L7c:
            r5.close()     // Catch: java.lang.Exception -> L7f
        L7f:
            r4.close()     // Catch: java.lang.Exception -> L82
        L82:
            throw r6
        L83:
            return r6
        L84:
            java.lang.NullPointerException r6 = new java.lang.NullPointerException
            java.lang.String r0 = "Input string was null."
            r6.<init>(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.s.x0.e(java.lang.String):byte[]");
    }

    private static byte[] f(byte[] bArr, int i10) throws IOException {
        int i11;
        int i12;
        if (bArr == null) {
            throw new NullPointerException("Cannot decode null source array.");
        }
        if (i10 > bArr.length) {
            throw new IllegalArgumentException(String.format("Source array with length %d cannot have offset of %d and process %d bytes.", Integer.valueOf(bArr.length), 0, Integer.valueOf(i10)));
        }
        if (i10 == 0) {
            return new byte[0];
        }
        if (i10 < 4) {
            throw new IllegalArgumentException("Base64Util-encoded string must have at least four characters, but length specified was ".concat(String.valueOf(i10)));
        }
        byte[] bArr2 = f71538b;
        int i13 = (i10 * 3) / 4;
        byte[] bArr3 = new byte[i13];
        byte[] bArr4 = new byte[4];
        int i14 = 0;
        int i15 = 0;
        for (int i16 = 0; i16 < i10; i16++) {
            byte b10 = bArr[i16];
            byte b11 = bArr2[b10 & 255];
            if (b11 < -5) {
                throw new IOException(String.format("Bad Base64Util input character decimal %d in array position %d", Integer.valueOf(bArr[i16] & 255), Integer.valueOf(i16)));
            }
            if (b11 >= -1) {
                int i17 = i14 + 1;
                bArr4[i14] = b10;
                if (i17 <= 3) {
                    i14 = i17;
                } else {
                    if (i15 < 0 || (i11 = i15 + 2) >= i13) {
                        throw new IllegalArgumentException(String.format("Destination array with length %d cannot have offset of %d and still store three bytes.", Integer.valueOf(i13), Integer.valueOf(i15)));
                    }
                    byte[] bArr5 = f71538b;
                    byte b12 = bArr4[2];
                    if (b12 == 61) {
                        bArr3[i15] = (byte) ((((bArr5[bArr4[0]] & 255) << 18) | ((bArr5[bArr4[1]] & 255) << 12)) >>> 16);
                        i12 = 1;
                    } else {
                        byte b13 = bArr4[3];
                        if (b13 == 61) {
                            int i18 = ((bArr5[bArr4[0]] & 255) << 18) | ((bArr5[bArr4[1]] & 255) << 12) | ((bArr5[b12] & 255) << 6);
                            bArr3[i15] = (byte) (i18 >>> 16);
                            bArr3[i15 + 1] = (byte) (i18 >>> 8);
                            i12 = 2;
                        } else {
                            int i19 = (bArr5[b13] & 255) | ((bArr5[bArr4[0]] & 255) << 18) | ((bArr5[bArr4[1]] & 255) << 12) | ((bArr5[b12] & 255) << 6);
                            bArr3[i15] = (byte) (i19 >> 16);
                            bArr3[i15 + 1] = (byte) (i19 >> 8);
                            bArr3[i11] = (byte) i19;
                            i12 = 3;
                        }
                    }
                    i15 += i12;
                    if (bArr[i16] == 61) {
                        break;
                    }
                    i14 = 0;
                }
            }
        }
        byte[] bArr6 = new byte[i15];
        System.arraycopy(bArr3, 0, bArr6, 0, i15);
        return bArr6;
    }
}