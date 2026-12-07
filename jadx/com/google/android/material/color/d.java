package com.google.android.material.color;

import android.app.Activity;
import android.app.Application;
import android.app.UiModeManager;
import android.app.UiModeManager$ContrastChangeListener;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: ColorContrast.java */
/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f78648a = 0.33333334f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f78649b = 0.6666667f;

    /* JADX INFO: compiled from: ColorContrast.java */
    @x0(34)
    private static class a implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set<Activity> f78650a = new LinkedHashSet();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final e f78651b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @q0
        private UiModeManager$ContrastChangeListener f78652c;

        /* JADX INFO: renamed from: com.google.android.material.color.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ColorContrast.java */
        class C0834a implements UiModeManager$ContrastChangeListener {
            C0834a() {
            }

            public void onContrastChanged(float f10) {
                Iterator it = a.this.f78650a.iterator();
                while (it.hasNext()) {
                    ((Activity) it.next()).recreate();
                }
            }
        }

        a(e eVar) {
            this.f78651b = eVar;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(@o0 Activity activity, @q0 Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(@o0 Activity activity) {
            this.f78650a.remove(activity);
            UiModeManager uiModeManager = (UiModeManager) activity.getSystemService("uimode");
            if (uiModeManager == null || this.f78652c == null || !this.f78650a.isEmpty()) {
                return;
            }
            b.a(uiModeManager, this.f78652c);
            this.f78652c = null;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(@o0 Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreCreated(@o0 Activity activity, @q0 Bundle bundle) {
            UiModeManager uiModeManager = (UiModeManager) activity.getSystemService("uimode");
            if (uiModeManager != null && this.f78650a.isEmpty() && this.f78652c == null) {
                this.f78652c = new C0834a();
                c.a(uiModeManager, androidx.core.content.e.getMainExecutor(activity.getApplicationContext()), this.f78652c);
            }
            this.f78650a.add(activity);
            if (uiModeManager != null) {
                d.b(activity, this.f78651b);
            }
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

    private d() {
    }

    public static void a(@o0 Application application, @o0 e eVar) {
        if (d()) {
            application.registerActivityLifecycleCallbacks(new a(eVar));
        }
    }

    public static void b(@o0 Activity activity, @o0 e eVar) {
        int iC;
        if (d() && (iC = c(activity, eVar)) != 0) {
            y.a(activity, iC);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0030 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0031 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int c(Context context, e eVar) {
        UiModeManager uiModeManager = (UiModeManager) context.getSystemService("uimode");
        if (!d() || uiModeManager == null) {
            return 0;
        }
        float fA = com.google.android.material.color.a.a(uiModeManager);
        int iB = eVar.b();
        int iA = eVar.a();
        if (fA >= f78649b) {
            return iA == 0 ? iB : iA;
        }
        if (fA < f78648a) {
            return 0;
        }
        if (iB == 0) {
        }
    }

    @androidx.annotation.k(api = 34)
    public static boolean d() {
        return Build.VERSION.SDK_INT >= 34;
    }

    @o0
    public static Context e(@o0 Context context, @o0 e eVar) {
        int iC;
        return (d() && (iC = c(context, eVar)) != 0) ? new ContextThemeWrapper(context, iC) : context;
    }
}