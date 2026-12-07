package com.hivemq.client.internal.util;

import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class Utf8Util {
    private static final long INVALID_CODE_POINTS = -1152921504606846976L;
    private static final long NON_SHORTEST_FORM = Long.MIN_VALUE;
    private static final long NO_FOLLOWING_BYTE = -4611686018427387904L;
    private static final long UTF_16_SURROGATES = -2305843009213693952L;

    private Utf8Util() {
    }

    public static int encodedLength(@NotNull String str) {
        int length = str.length();
        int i10 = 0;
        int i11 = length;
        while (i10 < length) {
            char cCharAt = str.charAt(i10);
            if (cCharAt > 127) {
                int i12 = i11 + 1;
                if (cCharAt > 2047) {
                    i11 += 2;
                    if (Character.isHighSurrogate(cCharAt)) {
                        i10++;
                    }
                } else {
                    i11 = i12;
                }
            }
            i10++;
        }
        return i11;
    }

    public static long isWellFormed(byte[] bArr) {
        int length = bArr.length;
        int i10 = 0;
        while (i10 < length) {
            int i11 = i10 + 1;
            byte b10 = bArr[i10];
            if (b10 >= 0) {
                i10 = i11;
            } else if (b10 < -32) {
                if (i11 == length) {
                    return ((long) i11) - 4611686018427387904L;
                }
                if (b10 < -62) {
                    return ((long) i11) - Long.MIN_VALUE;
                }
                i10 += 2;
                if (bArr[i11] > -65) {
                    return ((long) i10) - 4611686018427387904L;
                }
            } else if (b10 < -16) {
                int i12 = i10 + 2;
                if (i12 >= length) {
                    return ((long) i11) - 4611686018427387904L;
                }
                byte b11 = bArr[i11];
                if (b11 > -65) {
                    return ((long) i12) - 4611686018427387904L;
                }
                if (b10 == -32 && b11 < -96) {
                    return ((long) i12) - Long.MIN_VALUE;
                }
                if (b10 == -19 && b11 >= -96) {
                    return ((long) i12) + UTF_16_SURROGATES;
                }
                i10 += 3;
                if (bArr[i12] > -65) {
                    return ((long) i10) - 4611686018427387904L;
                }
            } else {
                if (i10 + 3 >= length) {
                    return ((long) i11) - 4611686018427387904L;
                }
                int i13 = i10 + 2;
                byte b12 = bArr[i11];
                if (b12 > -65) {
                    return ((long) i13) - 4611686018427387904L;
                }
                if (b10 == -16 && b12 < -112) {
                    return ((long) i13) - Long.MIN_VALUE;
                }
                if ((b10 == -12 && b12 > -113) || b10 > -12) {
                    return ((long) i13) + INVALID_CODE_POINTS;
                }
                int i14 = i10 + 3;
                if (bArr[i13] > -65) {
                    return ((long) i14) - 4611686018427387904L;
                }
                i10 += 4;
                if (bArr[i14] > -65) {
                    return ((long) i10) - 4611686018427387904L;
                }
            }
        }
        return 0L;
    }
}