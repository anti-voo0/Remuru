package androidx.core.content;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import androidx.annotation.c1;
import androidx.annotation.x0;
import androidx.core.os.t0;
import com.google.common.util.concurrent.t1;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: PackageManagerCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @c1({c1.a.LIBRARY})
    public static final String f42688a = "PackageManagerCompat";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SuppressLint({"ActionValue"})
    public static final String f42689b = "android.intent.action.AUTO_REVOKE_PERMISSIONS";

    /* JADX INFO: compiled from: PackageManagerCompat.java */
    @x0(30)
    private static class a {
        private a() {
        }

        static boolean a(Context context) {
            return !context.getPackageManager().isAutoRevokeWhitelisted();
        }
    }

    /* JADX INFO: compiled from: PackageManagerCompat.java */
    @c1({c1.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    private g0() {
    }

    @c1({c1.a.LIBRARY})
    public static boolean a(PackageManager packageManager) {
        int i10 = Build.VERSION.SDK_INT;
        return (i10 >= 30) || ((i10 < 30) && (b(packageManager) != null));
    }

    @c1({c1.a.LIBRARY})
    public static String b(PackageManager packageManager) {
        String str = null;
        Iterator<ResolveInfo> it = packageManager.queryIntentActivities(new Intent("android.intent.action.AUTO_REVOKE_PERMISSIONS").setData(Uri.fromParts("package", "com.example", null)), 0).iterator();
        while (it.hasNext()) {
            String str2 = it.next().activityInfo.packageName;
            if (packageManager.checkPermission("android.permission.PACKAGE_VERIFICATION_AGENT", str2) == 0) {
                if (str != null) {
                    return str;
                }
                str = str2;
            }
        }
        return str;
    }

    public static t1<Integer> c(Context context) {
        androidx.concurrent.futures.g<Integer> gVarU = androidx.concurrent.futures.g.u();
        if (!t0.a(context)) {
            gVarU.p(0);
            return gVarU;
        }
        if (!a(context.getPackageManager())) {
            gVarU.p(1);
            return gVarU;
        }
        int i10 = context.getApplicationInfo().targetSdkVersion;
        if (i10 < 30) {
            gVarU.p(0);
            return gVarU;
        }
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 31) {
            if (a.a(context)) {
                gVarU.p(Integer.valueOf(i10 >= 31 ? 5 : 4));
                return gVarU;
            }
            gVarU.p(2);
            return gVarU;
        }
        if (i11 == 30) {
            gVarU.p(Integer.valueOf(a.a(context) ? 4 : 2));
            return gVarU;
        }
        final l0 l0Var = new l0(context);
        gVarU.addListener(new Runnable() { // from class: androidx.core.content.f0
            @Override // java.lang.Runnable
            public final void run() {
                l0Var.b();
            }
        }, Executors.newSingleThreadExecutor());
        l0Var.a(gVarU);
        return gVarU;
    }
}