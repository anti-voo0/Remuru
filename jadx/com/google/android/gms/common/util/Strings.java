package com.google.android.gms.common.util;

import android.text.TextUtils;
import androidx.annotation.q0;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.regex.Pattern;
import xc.e;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes4.dex */
@KeepForSdk
public class Strings {
    private static final Pattern zza = Pattern.compile("\\$\\{(.*?)\\}");

    private Strings() {
    }

    @q0
    @KeepForSdk
    public static String emptyToNull(@q0 String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str;
    }

    @KeepForSdk
    @e(expression = {"#1"}, result = false)
    public static boolean isEmptyOrWhitespace(@q0 String str) {
        return str == null || str.trim().isEmpty();
    }
}