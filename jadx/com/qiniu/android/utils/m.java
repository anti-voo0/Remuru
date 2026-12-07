package com.qiniu.android.utils;

/* JADX INFO: compiled from: IPAddressUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f94422a = 4;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f94423b = 16;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f94424c = 2;

    private m() {
    }

    public static byte[] a(byte[] bArr) {
        if (!c(bArr)) {
            return null;
        }
        byte[] bArr2 = new byte[4];
        System.arraycopy(bArr, 12, bArr2, 0, 4);
        return bArr2;
    }

    public static boolean b(String str) {
        return e(str) != null;
    }

    private static boolean c(byte[] bArr) {
        return bArr.length >= 16 && bArr[0] == 0 && bArr[1] == 0 && bArr[2] == 0 && bArr[3] == 0 && bArr[4] == 0 && bArr[5] == 0 && bArr[6] == 0 && bArr[7] == 0 && bArr[8] == 0 && bArr[9] == 0 && bArr[10] == -1 && bArr[11] == -1;
    }

    public static boolean d(String str) {
        return f(str) != null;
    }

    public static byte[] e(String str) {
        byte[] bArr = new byte[4];
        int length = str.length();
        if (length != 0 && length <= 15) {
            long j10 = 0;
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                char cCharAt = str.charAt(i11);
                if (cCharAt != '.') {
                    int iDigit = Character.digit(cCharAt, 10);
                    if (iDigit < 0) {
                        return null;
                    }
                    j10 = (j10 * 10) + ((long) iDigit);
                } else {
                    if (j10 < 0 || j10 > 255 || i10 == 3) {
                        return null;
                    }
                    bArr[i10] = (byte) (j10 & 255);
                    j10 = 0;
                    i10++;
                }
            }
            if (j10 >= 0 && j10 < (1 << ((4 - i10) * 8))) {
                if (i10 != 0) {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            if (i10 != 3) {
                                return bArr;
                            }
                        }
                        bArr[3] = (byte) (j10 & 255);
                        return bArr;
                    }
                    bArr[2] = (byte) ((j10 >> 8) & 255);
                    bArr[3] = (byte) (j10 & 255);
                    return bArr;
                }
                bArr[0] = (byte) ((j10 >> 24) & 255);
                bArr[1] = (byte) ((j10 >> 16) & 255);
                bArr[2] = (byte) ((j10 >> 8) & 255);
                bArr[3] = (byte) (j10 & 255);
                return bArr;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x00c1, code lost:
    
        if (r13 == 0) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00c5, code lost:
    
        if ((r14 + 2) <= 16) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00c7, code lost:
    
        return r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00c8, code lost:
    
        r0 = r14 + 1;
        r4[r14] = (byte) ((r12 >> 8) & 255);
        r14 = r14 + 2;
        r4[r0] = (byte) (r12 & 255);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00d8, code lost:
    
        if (r15 == (-1)) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00da, code lost:
    
        r0 = r14 - r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00dc, code lost:
    
        if (r14 != 16) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00de, code lost:
    
        return r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00df, code lost:
    
        if (r10 > r0) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00e1, code lost:
    
        r3 = (r15 + r0) - r10;
        r4[16 - r10] = r4[r3];
        r4[r3] = r17;
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00ef, code lost:
    
        r14 = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00f0, code lost:
    
        if (r14 == 16) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00f2, code lost:
    
        return r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00f3, code lost:
    
        r0 = a(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00f7, code lost:
    
        if (r0 == null) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00f9, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00fa, code lost:
    
        return r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] f(String str) {
        int i10;
        byte[] bArr;
        byte b10;
        byte[] bArrE;
        byte[] bArr2 = null;
        if (str.length() >= 2) {
            char[] charArray = str.toCharArray();
            byte[] bArr3 = new byte[16];
            int length = charArray.length;
            int iIndexOf = str.indexOf("%");
            if (iIndexOf != length - 1) {
                if (iIndexOf != -1) {
                    length = iIndexOf;
                }
                byte b11 = 0;
                int i11 = 1;
                if (charArray[0] != ':') {
                    i10 = 0;
                } else {
                    if (charArray[1] != ':') {
                        return null;
                    }
                    i10 = 1;
                }
                int i12 = 0;
                int i13 = 0;
                int i14 = 0;
                int i15 = -1;
                int i16 = i10;
                while (true) {
                    if (i10 >= length) {
                        bArr = bArr2;
                        b10 = b11;
                        break;
                    }
                    bArr = bArr2;
                    int i17 = i10 + 1;
                    char c10 = charArray[i10];
                    b10 = b11;
                    int iDigit = Character.digit(c10, 16);
                    if (iDigit != -1) {
                        i12 = (i12 << 4) | iDigit;
                        if (i12 > 65535) {
                            return bArr;
                        }
                        i10 = i17;
                        i13 = 1;
                    } else if (c10 == ':') {
                        if (i13 == 0) {
                            if (i15 != -1) {
                                return bArr;
                            }
                            i10 = i17;
                            i16 = i10;
                            i15 = i14;
                        } else {
                            if (i17 == length) {
                                return bArr;
                            }
                            if (i14 + 2 > 16) {
                                return bArr;
                            }
                            int i18 = i14 + 1;
                            bArr3[i14] = (byte) ((i12 >> 8) & 255);
                            i14 += 2;
                            bArr3[i18] = (byte) (i12 & 255);
                            i10 = i17;
                            i16 = i10;
                            bArr2 = bArr;
                            b11 = b10;
                            i12 = b11;
                            i13 = i12;
                        }
                    } else {
                        if (c10 != '.' || i14 + 4 > 16) {
                            return bArr;
                        }
                        String strSubstring = str.substring(i16, length);
                        int i19 = b10;
                        int i20 = i19;
                        while (true) {
                            int iIndexOf2 = strSubstring.indexOf(46, i19);
                            if (iIndexOf2 == -1) {
                                break;
                            }
                            i20++;
                            i19 = iIndexOf2 + 1;
                        }
                        if (i20 != 3 || (bArrE = e(strSubstring)) == null) {
                            return bArr;
                        }
                        int i21 = b10;
                        while (i21 < 4) {
                            bArr3[i14] = bArrE[i21];
                            i21++;
                            i14++;
                        }
                        i13 = b10;
                    }
                    bArr2 = bArr;
                    b11 = b10;
                }
            } else {
                return null;
            }
        } else {
            return null;
        }
    }
}