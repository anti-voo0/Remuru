package dagger.android.support;

import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.m;
import dagger.internal.s;

/* JADX INFO: compiled from: AndroidSupportInjection.java */
/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f96463a = "dagger.android.support";

    private a() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static m a(Fragment fragment) {
        Fragment parentFragment = fragment;
        do {
            parentFragment = parentFragment.getParentFragment();
            if (parentFragment == 0) {
                FragmentActivity activity = fragment.getActivity();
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

    public static void b(Fragment fragment) {
        s.c(fragment, "fragment");
        m mVarA = a(fragment);
        if (Log.isLoggable("dagger.android.support", 3)) {
            String.format("An injector for %s was found in %s", fragment.getClass().getCanonicalName(), mVarA.getClass().getCanonicalName());
        }
        c(fragment, mVarA);
    }

    private static void c(Object target, m hasAndroidInjector) {
        dagger.android.d dVarA = hasAndroidInjector.a();
        s.d(dVarA, "%s.androidInjector() returned null", hasAndroidInjector.getClass());
        ((DispatchingAndroidInjector) dVarA).k(target);
    }
}