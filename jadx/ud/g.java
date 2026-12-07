package ud;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import androidx.collection.o3;
import androidx.fragment.app.Fragment;

/* JADX INFO: compiled from: PermissionUtils.java */
/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final o3<String, Integer> f119038a;

    static {
        o3<String, Integer> o3Var = new o3<>(13);
        f119038a = o3Var;
        o3Var.put("com.android.voicemail.permission.ADD_VOICEMAIL", 14);
        o3Var.put("android.permission.READ_CALL_LOG", 16);
        o3Var.put("android.permission.READ_EXTERNAL_STORAGE", 16);
        o3Var.put("android.permission.WRITE_CALL_LOG", 16);
        o3Var.put("android.permission.BODY_SENSORS", 20);
        o3Var.put("android.permission.SYSTEM_ALERT_WINDOW", 23);
        o3Var.put("android.permission.WRITE_SETTINGS", 23);
        o3Var.put("android.permission.READ_PHONE_NUMBERS", 26);
        o3Var.put("android.permission.ANSWER_PHONE_CALLS", 26);
        o3Var.put("android.permission.ACCEPT_HANDOVER", 28);
        o3Var.put("android.permission.ACTIVITY_RECOGNITION", 29);
        o3Var.put("android.permission.ACCESS_MEDIA_LOCATION", 29);
        o3Var.put("android.permission.ACCESS_BACKGROUND_LOCATION", 29);
    }

    private g() {
    }

    private static boolean a(Context context, String str) {
        return androidx.core.content.e.checkSelfPermission(context, str) == 0;
    }

    public static boolean b(Context context, String... strArr) {
        for (String str : strArr) {
            if (c(str) && !a(context, str)) {
                return false;
            }
        }
        return true;
    }

    private static boolean c(String str) {
        Integer num = f119038a.get(str);
        return num == null || Build.VERSION.SDK_INT >= num.intValue();
    }

    public static boolean d(Activity activity, String... strArr) {
        for (String str : strArr) {
            if (androidx.core.app.b.q(activity, str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean e(Fragment fragment, String... strArr) {
        for (String str : strArr) {
            if (fragment.shouldShowRequestPermissionRationale(str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean f(int... iArr) {
        if (iArr.length == 0) {
            return false;
        }
        for (int i10 : iArr) {
            if (i10 != 0) {
                return false;
            }
        }
        return true;
    }
}