package com.google.android.libraries.places.internal;

import android.text.TextUtils;
import androidx.annotation.q0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzlq {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int zza(@q0 String str) {
        byte b10;
        if (str == null) {
            return 13;
        }
        switch (str.hashCode()) {
            case -1698126997:
                b10 = !str.equals("REQUEST_DENIED") ? (byte) -1 : (byte) 3;
                break;
            case -1125000185:
                if (str.equals("INVALID_REQUEST")) {
                    b10 = 4;
                    break;
                }
                break;
            case -813482689:
                if (str.equals("ZERO_RESULTS")) {
                    b10 = 1;
                    break;
                }
                break;
            case 2524:
                if (str.equals("OK")) {
                    b10 = 0;
                    break;
                }
                break;
            case 1023286998:
                if (str.equals("NOT_FOUND")) {
                    b10 = 5;
                    break;
                }
                break;
            case 1831775833:
                if (str.equals("OVER_QUERY_LIMIT")) {
                    b10 = 2;
                    break;
                }
                break;
        }
        if (b10 == 0 || b10 == 1) {
            return 0;
        }
        if (b10 == 2) {
            return 9010;
        }
        if (b10 == 3) {
            return 9011;
        }
        if (b10 != 4) {
            return b10 != 5 ? 13 : 9013;
        }
        return 9012;
    }

    @q0
    public static String zzb(@q0 String str, @q0 String str2) {
        return TextUtils.isEmpty(str2) ? str : str2;
    }
}