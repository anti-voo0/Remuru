package androidx.core.app;

import android.app.Activity;
import android.app.Application;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import androidx.annotation.c1;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: compiled from: ActivityRecreator.java */
/* JADX INFO: loaded from: classes2.dex */
@c1({c1.a.LIBRARY})
final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final Class<?> f42207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected static final Field f42208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected static final Field f42209d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected static final Method f42210e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected static final Method f42211f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected static final Method f42212g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f42206a = "ActivityRecreator";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Handler f42213h = new Handler(Looper.getMainLooper());

    /* JADX INFO: compiled from: ActivityRecreator.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f42214a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f42215b;

        a(d dVar, Object obj) {
            this.f42214a = dVar;
            this.f42215b = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f42214a.f42220a = this.f42215b;
        }
    }

    /* JADX INFO: compiled from: ActivityRecreator.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Application f42216a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f42217b;

        b(Application application, d dVar) {
            this.f42216a = application;
            this.f42217b = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f42216a.unregisterActivityLifecycleCallbacks(this.f42217b);
        }
    }

    /* JADX INFO: compiled from: ActivityRecreator.java */
    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f42218a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f42219b;

        c(Object obj, Object obj2) {
            this.f42218a = obj;
            this.f42219b = obj2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Method method = h.f42210e;
                if (method != null) {
                    method.invoke(this.f42218a, this.f42219b, Boolean.FALSE, "AppCompat recreation");
                } else {
                    h.f42211f.invoke(this.f42218a, this.f42219b, Boolean.FALSE);
                }
            } catch (RuntimeException e10) {
                if (e10.getClass() == RuntimeException.class && e10.getMessage() != null && e10.getMessage().startsWith("Unable to stop")) {
                    throw e10;
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: compiled from: ActivityRecreator.java */
    private static final class d implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f42220a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Activity f42221b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f42222c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f42223d = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f42224e = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f42225f = false;

        d(Activity activity) {
            this.f42221b = activity;
            this.f42222c = activity.hashCode();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (this.f42221b == activity) {
                this.f42221b = null;
                this.f42224e = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (!this.f42224e || this.f42225f || this.f42223d || !h.h(this.f42220a, this.f42222c, activity)) {
                return;
            }
            this.f42225f = true;
            this.f42220a = null;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (this.f42221b == activity) {
                this.f42223d = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }

    static {
        Class<?> clsA = a();
        f42207b = clsA;
        f42208c = b();
        f42209d = f();
        f42210e = d(clsA);
        f42211f = c(clsA);
        f42212g = e(clsA);
    }

    private h() {
    }

    private static Class<?> a() {
        try {
            return Class.forName("android.app.ActivityThread");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Field b() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mMainThread");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method c(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method d(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE, String.class);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method e(Class<?> cls) {
        if (g() && cls != null) {
            try {
                Class cls2 = Integer.TYPE;
                Class cls3 = Boolean.TYPE;
                Method declaredMethod = cls.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, cls2, cls3, Configuration.class, Configuration.class, cls3, cls3);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    private static Field f() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mToken");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static boolean g() {
        int i10 = Build.VERSION.SDK_INT;
        return i10 == 26 || i10 == 27;
    }

    protected static boolean h(Object obj, int i10, Activity activity) {
        try {
            Object obj2 = f42209d.get(activity);
            if (obj2 == obj && activity.hashCode() == i10) {
                f42213h.postAtFrontOfQueue(new c(f42208c.get(activity), obj2));
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    static boolean i(Activity activity) {
        Object obj;
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
            return true;
        }
        if (g() && f42212g == null) {
            return false;
        }
        if (f42211f == null && f42210e == null) {
            return false;
        }
        try {
            Object obj2 = f42209d.get(activity);
            if (obj2 == null || (obj = f42208c.get(activity)) == null) {
                return false;
            }
            Application application = activity.getApplication();
            d dVar = new d(activity);
            application.registerActivityLifecycleCallbacks(dVar);
            Handler handler = f42213h;
            handler.post(new a(dVar, obj2));
            try {
                if (g()) {
                    Method method = f42212g;
                    Boolean bool = Boolean.FALSE;
                    method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                } else {
                    activity.recreate();
                }
                handler.post(new b(application, dVar));
                return true;
            } catch (Throwable th) {
                f42213h.post(new b(application, dVar));
                throw th;
            }
        } catch (Throwable unused) {
            return false;
        }
    }
}