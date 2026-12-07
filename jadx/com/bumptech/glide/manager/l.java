package com.bumptech.glide.manager;

import android.R;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.app.FragmentManager;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.View;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w0;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: RequestManagerRetriever.java */
/* JADX INFO: loaded from: classes3.dex */
public class l implements Handler.Callback {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f75905k = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f75906l = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile com.bumptech.glide.k f75909a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Handler f75912d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b f75913e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @m1
    static final String f75903i = "com.bumptech.glide.manager";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f75904j = "RMRetriever";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f75907m = "key";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final b f75908n = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @m1
    final Map<FragmentManager, k> f75910b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @m1
    final Map<androidx.fragment.app.FragmentManager, o> f75911c = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final androidx.collection.a<View, Fragment> f75914f = new androidx.collection.a<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final androidx.collection.a<View, android.app.Fragment> f75915g = new androidx.collection.a<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Bundle f75916h = new Bundle();

    /* JADX INFO: compiled from: RequestManagerRetriever.java */
    class a implements b {
        a() {
        }

        @Override // com.bumptech.glide.manager.l.b
        @o0
        public com.bumptech.glide.k a(@o0 com.bumptech.glide.b bVar, @o0 h hVar, @o0 m mVar, @o0 Context context) {
            return new com.bumptech.glide.k(bVar, hVar, mVar, context);
        }
    }

    /* JADX INFO: compiled from: RequestManagerRetriever.java */
    public interface b {
        @o0
        com.bumptech.glide.k a(@o0 com.bumptech.glide.b bVar, @o0 h hVar, @o0 m mVar, @o0 Context context);
    }

    public l(@q0 b bVar) {
        this.f75913e = bVar == null ? f75908n : bVar;
        this.f75912d = new Handler(Looper.getMainLooper(), this);
    }

    @TargetApi(17)
    private static void a(@o0 Activity activity) {
        if (activity.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
    }

    @q0
    private static Activity b(@o0 Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return b(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    @TargetApi(26)
    @Deprecated
    private void c(@o0 FragmentManager fragmentManager, @o0 androidx.collection.a<View, android.app.Fragment> aVar) {
        for (android.app.Fragment fragment : fragmentManager.getFragments()) {
            if (fragment.getView() != null) {
                aVar.put(fragment.getView(), fragment);
                c(fragment.getChildFragmentManager(), aVar);
            }
        }
    }

    @Deprecated
    private void d(@o0 FragmentManager fragmentManager, @o0 androidx.collection.a<View, android.app.Fragment> aVar) {
        android.app.Fragment fragment;
        int i10 = 0;
        while (true) {
            int i11 = i10 + 1;
            this.f75916h.putInt("key", i10);
            try {
                fragment = fragmentManager.getFragment(this.f75916h, "key");
            } catch (Exception unused) {
                fragment = null;
            }
            if (fragment == null) {
                return;
            }
            if (fragment.getView() != null) {
                aVar.put(fragment.getView(), fragment);
                c(fragment.getChildFragmentManager(), aVar);
            }
            i10 = i11;
        }
    }

    private static void e(@q0 Collection<Fragment> collection, @o0 Map<View, Fragment> map) {
        if (collection == null) {
            return;
        }
        for (Fragment fragment : collection) {
            if (fragment != null && fragment.getView() != null) {
                map.put(fragment.getView(), fragment);
                e(fragment.getChildFragmentManager().N0(), map);
            }
        }
    }

    @q0
    @Deprecated
    private android.app.Fragment f(@o0 View view, @o0 Activity activity) {
        this.f75915g.clear();
        c(activity.getFragmentManager(), this.f75915g);
        View viewFindViewById = activity.findViewById(R.id.content);
        android.app.Fragment fragment = null;
        while (!view.equals(viewFindViewById) && (fragment = (android.app.Fragment) this.f75915g.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.f75915g.clear();
        return fragment;
    }

    @q0
    private Fragment g(@o0 View view, @o0 FragmentActivity fragmentActivity) {
        this.f75914f.clear();
        e(fragmentActivity.getSupportFragmentManager().N0(), this.f75914f);
        View viewFindViewById = fragmentActivity.findViewById(R.id.content);
        Fragment fragment = null;
        while (!view.equals(viewFindViewById) && (fragment = (Fragment) this.f75914f.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.f75914f.clear();
        return fragment;
    }

    @o0
    @Deprecated
    private com.bumptech.glide.k h(@o0 Context context, @o0 FragmentManager fragmentManager, @q0 android.app.Fragment fragment, boolean z10) {
        k kVarQ = q(fragmentManager, fragment, z10);
        com.bumptech.glide.k kVarE = kVarQ.e();
        if (kVarE != null) {
            return kVarE;
        }
        com.bumptech.glide.k kVarA = this.f75913e.a(com.bumptech.glide.b.d(context), kVarQ.c(), kVarQ.f(), context);
        kVarQ.k(kVarA);
        return kVarA;
    }

    @o0
    private com.bumptech.glide.k o(@o0 Context context) {
        if (this.f75909a == null) {
            synchronized (this) {
                try {
                    if (this.f75909a == null) {
                        this.f75909a = this.f75913e.a(com.bumptech.glide.b.d(context.getApplicationContext()), new com.bumptech.glide.manager.b(), new g(), context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return this.f75909a;
    }

    @o0
    private k q(@o0 FragmentManager fragmentManager, @q0 android.app.Fragment fragment, boolean z10) {
        k kVar = (k) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
        if (kVar == null && (kVar = this.f75910b.get(fragmentManager)) == null) {
            kVar = new k();
            kVar.j(fragment);
            if (z10) {
                kVar.c().d();
            }
            this.f75910b.put(fragmentManager, kVar);
            fragmentManager.beginTransaction().add(kVar, "com.bumptech.glide.manager").commitAllowingStateLoss();
            this.f75912d.obtainMessage(1, fragmentManager).sendToTarget();
        }
        return kVar;
    }

    @o0
    private o s(@o0 androidx.fragment.app.FragmentManager fragmentManager, @q0 Fragment fragment, boolean z10) {
        o oVar = (o) fragmentManager.w0("com.bumptech.glide.manager");
        if (oVar == null && (oVar = this.f75911c.get(fragmentManager)) == null) {
            oVar = new o();
            oVar.o(fragment);
            if (z10) {
                oVar.g().d();
            }
            this.f75911c.put(fragmentManager, oVar);
            w0 w0VarW = fragmentManager.w();
            w0VarW.k(oVar, "com.bumptech.glide.manager");
            w0VarW.r();
            this.f75912d.obtainMessage(2, fragmentManager).sendToTarget();
        }
        return oVar;
    }

    private static boolean t(Context context) {
        Activity activityB = b(context);
        return activityB == null || !activityB.isFinishing();
    }

    @o0
    private com.bumptech.glide.k u(@o0 Context context, @o0 androidx.fragment.app.FragmentManager fragmentManager, @q0 Fragment fragment, boolean z10) {
        o oVarS = s(fragmentManager, fragment, z10);
        com.bumptech.glide.k kVarI = oVarS.i();
        if (kVarI != null) {
            return kVarI;
        }
        com.bumptech.glide.k kVarA = this.f75913e.a(com.bumptech.glide.b.d(context), oVarS.g(), oVarS.j(), context);
        oVarS.p(kVarA);
        return kVarA;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        Object obj;
        ComponentCallbacks componentCallbacksRemove;
        Object obj2;
        ComponentCallbacks componentCallbacks;
        int i10 = message.what;
        boolean z10 = true;
        if (i10 == 1) {
            obj = (FragmentManager) message.obj;
            componentCallbacksRemove = this.f75910b.remove(obj);
        } else {
            if (i10 != 2) {
                componentCallbacks = null;
                z10 = false;
                obj2 = null;
                if (z10 && componentCallbacks == null && Log.isLoggable("RMRetriever", 5)) {
                    Objects.toString(obj2);
                }
                return z10;
            }
            obj = (androidx.fragment.app.FragmentManager) message.obj;
            componentCallbacksRemove = this.f75911c.remove(obj);
        }
        ComponentCallbacks componentCallbacks2 = componentCallbacksRemove;
        obj2 = obj;
        componentCallbacks = componentCallbacks2;
        if (z10) {
            Objects.toString(obj2);
        }
        return z10;
    }

    @o0
    public com.bumptech.glide.k i(@o0 Activity activity) {
        if (com.bumptech.glide.util.m.s()) {
            return k(activity.getApplicationContext());
        }
        a(activity);
        return h(activity, activity.getFragmentManager(), null, t(activity));
    }

    @o0
    @TargetApi(17)
    @Deprecated
    public com.bumptech.glide.k j(@o0 android.app.Fragment fragment) {
        if (fragment.getActivity() == null) {
            throw new IllegalArgumentException("You cannot start a load on a fragment before it is attached");
        }
        if (com.bumptech.glide.util.m.s()) {
            return k(fragment.getActivity().getApplicationContext());
        }
        return h(fragment.getActivity(), fragment.getChildFragmentManager(), fragment, fragment.isVisible());
    }

    @o0
    public com.bumptech.glide.k k(@o0 Context context) {
        if (context == null) {
            throw new IllegalArgumentException("You cannot start a load on a null Context");
        }
        if (com.bumptech.glide.util.m.t() && !(context instanceof Application)) {
            if (context instanceof FragmentActivity) {
                return n((FragmentActivity) context);
            }
            if (context instanceof Activity) {
                return i((Activity) context);
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return k(contextWrapper.getBaseContext());
                }
            }
        }
        return o(context);
    }

    @o0
    public com.bumptech.glide.k l(@o0 View view) {
        if (com.bumptech.glide.util.m.s()) {
            return k(view.getContext().getApplicationContext());
        }
        com.bumptech.glide.util.k.d(view);
        com.bumptech.glide.util.k.e(view.getContext(), "Unable to obtain a request manager for a view without a Context");
        Activity activityB = b(view.getContext());
        if (activityB == null) {
            return k(view.getContext().getApplicationContext());
        }
        if (!(activityB instanceof FragmentActivity)) {
            android.app.Fragment fragmentF = f(view, activityB);
            return fragmentF == null ? i(activityB) : j(fragmentF);
        }
        FragmentActivity fragmentActivity = (FragmentActivity) activityB;
        Fragment fragmentG = g(view, fragmentActivity);
        return fragmentG != null ? m(fragmentG) : n(fragmentActivity);
    }

    @o0
    public com.bumptech.glide.k m(@o0 Fragment fragment) {
        com.bumptech.glide.util.k.e(fragment.getContext(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
        if (com.bumptech.glide.util.m.s()) {
            return k(fragment.getContext().getApplicationContext());
        }
        return u(fragment.getContext(), fragment.getChildFragmentManager(), fragment, fragment.isVisible());
    }

    @o0
    public com.bumptech.glide.k n(@o0 FragmentActivity fragmentActivity) {
        if (com.bumptech.glide.util.m.s()) {
            return k(fragmentActivity.getApplicationContext());
        }
        a(fragmentActivity);
        return u(fragmentActivity, fragmentActivity.getSupportFragmentManager(), null, t(fragmentActivity));
    }

    @o0
    @Deprecated
    k p(Activity activity) {
        return q(activity.getFragmentManager(), null, t(activity));
    }

    @o0
    o r(Context context, androidx.fragment.app.FragmentManager fragmentManager) {
        return s(fragmentManager, null, t(context));
    }
}