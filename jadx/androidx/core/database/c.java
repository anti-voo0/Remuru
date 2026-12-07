package androidx.core.database;

import android.text.TextUtils;
import androidx.camera.camera2.internal.compat.f0;

/* JADX INFO: compiled from: DatabaseUtilsCompat.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class c {
    private c() {
    }

    @Deprecated
    public static String[] a(String[] strArr, String[] strArr2) {
        if (strArr == null || strArr.length == 0) {
            return strArr2;
        }
        String[] strArr3 = new String[strArr.length + strArr2.length];
        System.arraycopy(strArr, 0, strArr3, 0, strArr.length);
        System.arraycopy(strArr2, 0, strArr3, strArr.length, strArr2.length);
        return strArr3;
    }

    @Deprecated
    public static String b(String str, String str2) {
        return TextUtils.isEmpty(str) ? str2 : TextUtils.isEmpty(str2) ? str : f0.a("(", str, ") AND (", str2, ")");
    }
}