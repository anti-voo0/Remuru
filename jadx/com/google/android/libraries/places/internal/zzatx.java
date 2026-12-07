package com.google.android.libraries.places.internal;

import okio.h1;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzatx {
    public static boolean zza(int i10) {
        return i10 <= 126 ? i10 >= 32 || i10 == 10 || i10 == 13 || i10 == 9 || i10 == 12 : i10 < 55296 ? i10 >= 160 : i10 < 64976 ? i10 > 57343 : i10 > 65007 && (i10 & 65534) != 65534 && i10 <= 1114111;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String zzb(String str, int i10) {
        int length;
        int length2 = str.length();
        int iCharCount = 0;
        int i11 = 0;
        while (i11 != length2) {
            int i12 = i11 + 1;
            char cCharAt = str.charAt(i11);
            if (cCharAt <= '~') {
                if (cCharAt < ' ') {
                    if (cCharAt >= 55296) {
                        if (cCharAt <= 57343) {
                            int iCodePointAt = Character.codePointAt(str, i11);
                            if (iCodePointAt >= 65536 && (iCodePointAt & 65534) != 65534) {
                                i11 += 2;
                            }
                        } else if (cCharAt >= 64976 && (cCharAt <= 65007 || cCharAt >= 65534)) {
                        }
                        length = str.length();
                        StringBuilder sb2 = new StringBuilder(length);
                        while (iCharCount < length) {
                        }
                        return sb2.toString();
                    }
                    if (cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t' && cCharAt != '\f') {
                        length = str.length();
                        StringBuilder sb22 = new StringBuilder(length);
                        while (iCharCount < length) {
                            char cCharAt2 = str.charAt(iCharCount);
                            if (zza(cCharAt2)) {
                                sb22.append(cCharAt2);
                                iCharCount++;
                            } else {
                                int iCodePointAt2 = Character.codePointAt(str, iCharCount);
                                sb22.appendCodePoint(true != zza(iCodePointAt2) ? h1.f115766c : iCodePointAt2);
                                iCharCount += Character.charCount(iCodePointAt2);
                            }
                        }
                        return sb22.toString();
                    }
                }
                i11 = i12;
            } else {
                if (cCharAt >= 55296 || cCharAt < 160) {
                }
                i11 = i12;
            }
        }
        return str;
    }
}