package com.lzf.easyfloat.utils;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.IBinder;
import android.view.View;
import android.view.Window;
import com.lzf.easyfloat.data.FloatConfig;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: LifecycleUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ%\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u0015R\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001e\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/lzf/easyfloat/utils/g;", "", "<init>", "()V", "Landroid/app/Activity;", "activity", "", "h", "(Landroid/app/Activity;)V", "g", "", "isShow", "", "tag", "n", "(ZLjava/lang/String;)Lkotlin/Unit;", "j", "()Landroid/app/Activity;", "Landroid/app/Application;", "application", "m", "(Landroid/app/Application;)V", "k", "()Z", "b", "Landroid/app/Application;", "i", "()Landroid/app/Application;", "l", "", "c", "I", "activityCount", "Ljava/lang/ref/WeakReference;", "d", "Ljava/lang/ref/WeakReference;", "mTopActivity", "easyfloat_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final g f92975a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Application f92976b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f92977c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @m
    private static WeakReference<Activity> f92978d;

    /* JADX INFO: compiled from: LifecycleUtils.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0019\u0010\f\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\f\u0010\nJ\u0019\u0010\r\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\r\u0010\nJ\u0019\u0010\u000e\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\nJ#\u0010\u0010\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\b¨\u0006\u0011"}, d2 = {"com/lzf/easyfloat/utils/g$a", "Landroid/app/Application$ActivityLifecycleCallbacks;", "Landroid/app/Activity;", "activity", "Landroid/os/Bundle;", "savedInstanceState", "", "onActivityCreated", "(Landroid/app/Activity;Landroid/os/Bundle;)V", "onActivityStarted", "(Landroid/app/Activity;)V", "onActivityResumed", "onActivityPaused", "onActivityStopped", "onActivityDestroyed", "outState", "onActivitySaveInstanceState", "easyfloat_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class a implements Application.ActivityLifecycleCallbacks {
        a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(@m Activity activity, @m Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(@m Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(@m Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(@m Activity activity) {
            if (activity == null) {
                return;
            }
            WeakReference weakReference = g.f92978d;
            if (weakReference != null) {
                weakReference.clear();
            }
            g.f92978d = new WeakReference(activity);
            g.f92975a.h(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(@m Activity activity, @m Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(@m Activity activity) {
            if (activity == null) {
                return;
            }
            g.f92977c++;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(@m Activity activity) {
            if (activity == null) {
                return;
            }
            g.f92977c--;
            g.f92975a.g(activity);
        }
    }

    private g() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g(Activity activity) {
        IBinder iBinder;
        View decorView;
        if (activity.isFinishing() || !k()) {
            for (Map.Entry<String, com.lzf.easyfloat.core.d> entry : com.lzf.easyfloat.core.e.f92913a.g().entrySet()) {
                String key = entry.getKey();
                com.lzf.easyfloat.core.d value = entry.getValue();
                if (activity.isFinishing() && (iBinder = value.u().token) != null) {
                    Window window = activity.getWindow();
                    IBinder windowToken = null;
                    if (window != null && (decorView = window.getDecorView()) != null) {
                        windowToken = decorView.getWindowToken();
                    }
                    if (iBinder.equals(windowToken)) {
                        com.lzf.easyfloat.core.e.f92913a.c(key, true);
                    }
                }
                FloatConfig floatConfigR = value.r();
                g gVar = f92975a;
                if (!gVar.k() && value.r().getShowPattern() != y7.a.CURRENT_ACTIVITY) {
                    gVar.n(floatConfigR.getShowPattern() != y7.a.FOREGROUND && floatConfigR.getNeedShow$easyfloat_release(), key);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h(Activity activity) {
        for (Map.Entry<String, com.lzf.easyfloat.core.d> entry : com.lzf.easyfloat.core.e.f92913a.g().entrySet()) {
            String key = entry.getKey();
            FloatConfig floatConfigR = entry.getValue().r();
            if (floatConfigR.getShowPattern() != y7.a.CURRENT_ACTIVITY) {
                if (floatConfigR.getShowPattern() == y7.a.BACKGROUND) {
                    f92975a.n(false, key);
                } else if (floatConfigR.getNeedShow$easyfloat_release()) {
                    f92975a.n(!floatConfigR.getFilterSet().contains(activity.getComponentName().getClassName()), key);
                }
            }
        }
    }

    private final Unit n(boolean z10, String str) {
        return com.lzf.easyfloat.core.e.j(com.lzf.easyfloat.core.e.f92913a, z10, str, false, 4, null);
    }

    static /* synthetic */ Unit o(g gVar, boolean z10, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = gVar.k();
        }
        return gVar.n(z10, str);
    }

    @l
    public final Application i() {
        Application application = f92976b;
        if (application != null) {
            return application;
        }
        Intrinsics.S("application");
        throw null;
    }

    @m
    public final Activity j() {
        WeakReference<Activity> weakReference = f92978d;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public final boolean k() {
        return f92977c > 0;
    }

    public final void l(@l Application application) {
        Intrinsics.p(application, "<set-?>");
        f92976b = application;
    }

    public final void m(@l Application application) {
        Intrinsics.p(application, "application");
        f92976b = application;
        application.registerActivityLifecycleCallbacks(new a());
    }
}