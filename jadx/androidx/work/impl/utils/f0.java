package androidx.work.impl.utils;

import android.content.ComponentName;
import android.content.Context;

/* JADX INFO: compiled from: PackageManagerHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f65738a = androidx.work.d0.i("PackageManagerHelper");

    private f0() {
    }

    private static int a(@androidx.annotation.o0 Context context, @androidx.annotation.o0 String className) {
        return context.getPackageManager().getComponentEnabledSetting(new ComponentName(context, className));
    }

    private static boolean b(int setting, boolean defaults) {
        return setting == 0 ? defaults : setting == 1;
    }

    public static boolean c(@androidx.annotation.o0 Context context, @androidx.annotation.o0 Class<?> klazz) {
        return b(a(context, klazz.getName()), false);
    }

    public static boolean d(@androidx.annotation.o0 Context context, @androidx.annotation.o0 String className) {
        return a(context, className) == 1;
    }

    public static void e(@androidx.annotation.o0 Context context, @androidx.annotation.o0 Class<?> klazz, boolean enabled) {
        try {
            if (enabled != b(a(context, klazz.getName()), false)) {
                context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, klazz.getName()), enabled ? 1 : 2, 1);
                androidx.work.d0.e().getClass();
            } else {
                androidx.work.d0 d0VarE = androidx.work.d0.e();
                "Skipping component enablement for ".concat(klazz.getName());
                d0VarE.getClass();
            }
        } catch (Exception unused) {
            androidx.work.d0 d0VarE2 = androidx.work.d0.e();
            klazz.getName();
            d0VarE2.getClass();
        }
    }
}