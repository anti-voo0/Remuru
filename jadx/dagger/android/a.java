package dagger.android;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ComponentCallbacks2;
import android.content.ContentProvider;
import android.content.Context;
import android.util.Log;
import dagger.internal.s;

/* JADX INFO: compiled from: AndroidInjection.java */
/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f96453a = "dagger.android";

    private a() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static m a(Fragment fragment) {
        Fragment parentFragment = fragment;
        do {
            parentFragment = parentFragment.getParentFragment();
            if (parentFragment == 0) {
                Activity activity = fragment.getActivity();
                if (activity instanceof m) {
                    return (m) activity;
                }
                if (activity.getApplication() instanceof m) {
                    return (m) activity.getApplication();
                }
                throw new IllegalArgumentException(String.format("No injector was found for %s", fragment.getClass().getCanonicalName()));
            }
        } while (!(parentFragment instanceof m));
        return (m) parentFragment;
    }

    public static void b(Activity activity) {
        s.c(activity, "activity");
        ComponentCallbacks2 application = activity.getApplication();
        if (!(application instanceof m)) {
            throw new RuntimeException(String.format("%s does not implement %s", application.getClass().getCanonicalName(), m.class.getCanonicalName()));
        }
        g(activity, (m) application);
    }

    public static void c(Fragment fragment) {
        s.c(fragment, "fragment");
        m mVarA = a(fragment);
        if (Log.isLoggable("dagger.android", 3)) {
            String.format("An injector for %s was found in %s", fragment.getClass().getCanonicalName(), mVarA.getClass().getCanonicalName());
        }
        g(fragment, mVarA);
    }

    public static void d(Service service) {
        s.c(service, "service");
        ComponentCallbacks2 application = service.getApplication();
        if (!(application instanceof m)) {
            throw new RuntimeException(String.format("%s does not implement %s", application.getClass().getCanonicalName(), m.class.getCanonicalName()));
        }
        g(service, (m) application);
    }

    public static void e(BroadcastReceiver broadcastReceiver, Context context) {
        s.c(broadcastReceiver, "broadcastReceiver");
        s.c(context, "context");
        ComponentCallbacks2 componentCallbacks2 = (Application) context.getApplicationContext();
        if (!(componentCallbacks2 instanceof m)) {
            throw new RuntimeException(String.format("%s does not implement %s", componentCallbacks2.getClass().getCanonicalName(), m.class.getCanonicalName()));
        }
        g(broadcastReceiver, (m) componentCallbacks2);
    }

    public static void f(ContentProvider contentProvider) {
        s.c(contentProvider, "contentProvider");
        ComponentCallbacks2 componentCallbacks2 = (Application) contentProvider.getContext().getApplicationContext();
        if (!(componentCallbacks2 instanceof m)) {
            throw new RuntimeException(String.format("%s does not implement %s", componentCallbacks2.getClass().getCanonicalName(), m.class.getCanonicalName()));
        }
        g(contentProvider, (m) componentCallbacks2);
    }

    private static void g(Object target, m hasAndroidInjector) {
        d<Object> dVarA = hasAndroidInjector.a();
        s.d(dVarA, "%s.androidInjector() returned null", hasAndroidInjector.getClass());
        ((DispatchingAndroidInjector) dVarA).k(target);
    }
}