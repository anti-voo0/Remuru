package fb;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes7.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f96736a = "00000000-0000-0000-0000-000000000000";

    private e() {
    }

    public static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return !"00000000-0000-0000-0000-000000000000".equalsIgnoreCase(str);
    }
}