package com.google.android.material.color;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.app.UiModeManager;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import androidx.annotation.h1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.android.material.color.p;
import com.google.android.material.color.utilities.e6;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import k5.a;

/* JADX INFO: compiled from: DynamicColors.java */
/* JADX INFO: loaded from: classes4.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f78736a = {a.c.T3};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c f78737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SuppressLint({"PrivateApi"})
    private static final c f78738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map<String, c> f78739d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map<String, c> f78740e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f78741f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f78742g;

    /* JADX INFO: compiled from: DynamicColors.java */
    class a implements c {
        a() {
        }

        @Override // com.google.android.material.color.o.c
        public boolean isSupported() {
            return true;
        }
    }

    /* JADX INFO: compiled from: DynamicColors.java */
    class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f78743a;

        b() {
        }

        @Override // com.google.android.material.color.o.c
        public boolean isSupported() {
            if (this.f78743a == null) {
                try {
                    Method declaredMethod = Build.class.getDeclaredMethod("getLong", String.class);
                    declaredMethod.setAccessible(true);
                    Long l10 = (Long) declaredMethod.invoke(null, "ro.build.version.oneui");
                    l10.longValue();
                    this.f78743a = l10;
                } catch (Exception unused) {
                    this.f78743a = -1L;
                }
            }
            return this.f78743a.longValue() >= 40100;
        }
    }

    /* JADX INFO: compiled from: DynamicColors.java */
    private interface c {
        boolean isSupported();
    }

    /* JADX INFO: compiled from: DynamicColors.java */
    private static class d implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p f78744a;

        d(@o0 p pVar) {
            this.f78744a = pVar;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(@o0 Activity activity, @q0 Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(@o0 Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(@o0 Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreCreated(@o0 Activity activity, @q0 Bundle bundle) {
            o.j(activity, this.f78744a);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(@o0 Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(@o0 Activity activity, @o0 Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(@o0 Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(@o0 Activity activity) {
        }
    }

    /* JADX INFO: compiled from: DynamicColors.java */
    public interface e {
        void a(@o0 Activity activity);
    }

    /* JADX INFO: compiled from: DynamicColors.java */
    public interface f {
        boolean a(@o0 Activity activity, @h1 int i10);
    }

    static {
        a aVar = new a();
        f78737b = aVar;
        b bVar = new b();
        f78738c = bVar;
        HashMap map = new HashMap();
        map.put("fcnt", aVar);
        map.put("google", aVar);
        map.put("hmd global", aVar);
        map.put("infinix", aVar);
        map.put("infinix mobility limited", aVar);
        map.put("itel", aVar);
        map.put("kyocera", aVar);
        map.put("lenovo", aVar);
        map.put("lge", aVar);
        map.put("meizu", aVar);
        map.put("motorola", aVar);
        map.put("nothing", aVar);
        map.put("oneplus", aVar);
        map.put("oppo", aVar);
        map.put("realme", aVar);
        map.put("robolectric", aVar);
        map.put("samsung", bVar);
        map.put("sharp", aVar);
        map.put("shift", aVar);
        map.put("sony", aVar);
        map.put("tcl", aVar);
        map.put("tecno", aVar);
        map.put("tecno mobile limited", aVar);
        map.put("vivo", aVar);
        map.put("wingtech", aVar);
        map.put("xiaomi", aVar);
        f78739d = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put("asus", aVar);
        map2.put("jio", aVar);
        f78740e = Collections.unmodifiableMap(map2);
        f78742g = o.class.getSimpleName();
    }

    private o() {
    }

    @Deprecated
    public static void a(@o0 Activity activity) {
        i(activity);
    }

    @Deprecated
    public static void b(@o0 Activity activity, @h1 int i10) {
        p.c cVar = new p.c();
        cVar.k(i10);
        j(activity, cVar.f());
    }

    @Deprecated
    public static void c(@o0 Activity activity, @o0 f fVar) {
        p.c cVar = new p.c();
        cVar.j(fVar);
        j(activity, cVar.f());
    }

    public static void d(@o0 Application application) {
        h(application, new p.c().f());
    }

    @Deprecated
    public static void e(@o0 Application application, @h1 int i10) {
        p.c cVar = new p.c();
        cVar.k(i10);
        h(application, cVar.f());
    }

    @Deprecated
    public static void f(@o0 Application application, @h1 int i10, @o0 f fVar) {
        p.c cVar = new p.c();
        cVar.k(i10);
        cVar.j(fVar);
        h(application, cVar.f());
    }

    @Deprecated
    public static void g(@o0 Application application, @o0 f fVar) {
        p.c cVar = new p.c();
        cVar.j(fVar);
        h(application, cVar.f());
    }

    public static void h(@o0 Application application, @o0 p pVar) {
        application.registerActivityLifecycleCallbacks(new d(pVar));
    }

    public static void i(@o0 Activity activity) {
        j(activity, new p.c().f());
    }

    public static void j(@o0 Activity activity, @o0 p pVar) {
        if (m()) {
            int iK = pVar.d() == null ? pVar.g() == 0 ? k(activity, f78736a) : pVar.g() : 0;
            pVar.f().getClass();
            if (pVar.d() != null) {
                e6 e6Var = new e6(com.google.android.material.color.utilities.l.b(pVar.d().intValue()), !u.r(activity), l(activity));
                l lVarC = l.c();
                if (lVarC == null || !lVarC.b(activity, t.a(e6Var))) {
                    return;
                }
            } else {
                y.a(activity, iK);
            }
            pVar.e().getClass();
        }
    }

    private static int k(@o0 Context context, int[] iArr) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    private static float l(Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getSystemService("uimode");
        if (uiModeManager == null || Build.VERSION.SDK_INT < 34) {
            return 0.0f;
        }
        return com.google.android.material.color.a.a(uiModeManager);
    }

    @SuppressLint({"DefaultLocale"})
    @androidx.annotation.k(api = 31)
    public static boolean m() {
        if (Build.VERSION.SDK_INT < 31) {
            return false;
        }
        if (androidx.core.os.b.m()) {
            return true;
        }
        Map<String, c> map = f78739d;
        String str = Build.MANUFACTURER;
        Locale locale = Locale.ROOT;
        c cVar = map.get(str.toLowerCase(locale));
        if (cVar == null) {
            cVar = f78740e.get(Build.BRAND.toLowerCase(locale));
        }
        return cVar != null && cVar.isSupported();
    }

    @o0
    public static Context n(@o0 Context context) {
        return o(context, 0);
    }

    @o0
    public static Context o(@o0 Context context, @h1 int i10) {
        p.c cVar = new p.c();
        cVar.k(i10);
        return p(context, cVar.f());
    }

    @o0
    public static Context p(@o0 Context context, @o0 p pVar) {
        if (m()) {
            int iG = pVar.g();
            if (iG == 0) {
                iG = k(context, f78736a);
            }
            if (iG != 0) {
                if (pVar.d() != null) {
                    e6 e6Var = new e6(com.google.android.material.color.utilities.l.b(pVar.d().intValue()), !u.r(context), l(context));
                    l lVarC = l.c();
                    if (lVarC != null) {
                        return lVarC.a(context, t.a(e6Var));
                    }
                }
                return new ContextThemeWrapper(context, iG);
            }
        }
        return context;
    }
}