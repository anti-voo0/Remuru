package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.lifecycle.d0;
import androidx.lifecycle.k2;
import androidx.lifecycle.n2;
import androidx.lifecycle.o2;
import androidx.lifecycle.p1;
import androidx.lifecycle.u1;

/* JADX INFO: compiled from: FragmentViewLifecycleOwner.java */
/* JADX INFO: loaded from: classes2.dex */
class b1 implements androidx.lifecycle.a0, androidx.savedstate.m, o2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Fragment f46164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n2 f46165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runnable f46166c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private k2.c f46167d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private androidx.lifecycle.q0 f46168e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private androidx.savedstate.l f46169f = null;

    b1(@androidx.annotation.o0 Fragment fragment, @androidx.annotation.o0 n2 n2Var, @androidx.annotation.o0 Runnable runnable) {
        this.f46164a = fragment;
        this.f46165b = n2Var;
        this.f46166c = runnable;
    }

    void a(@androidx.annotation.o0 d0.a aVar) {
        this.f46168e.o(aVar);
    }

    void b() {
        if (this.f46168e == null) {
            this.f46168e = new androidx.lifecycle.q0(this);
            androidx.savedstate.l lVarB = androidx.savedstate.l.f63059c.b(this);
            this.f46169f = lVarB;
            lVarB.c();
            this.f46166c.run();
        }
    }

    boolean c() {
        return this.f46168e != null;
    }

    void d(@androidx.annotation.q0 Bundle bundle) {
        this.f46169f.d(bundle);
    }

    void e(@androidx.annotation.o0 Bundle bundle) {
        this.f46169f.e(bundle);
    }

    void f(@androidx.annotation.o0 d0.b bVar) {
        this.f46168e.v(bVar);
    }

    @Override // androidx.lifecycle.a0
    @androidx.annotation.i
    @androidx.annotation.o0
    public x2.a getDefaultViewModelCreationExtras() {
        Application application;
        Context applicationContext = this.f46164a.requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        x2.f fVar = new x2.f();
        if (application != null) {
            fVar.c(k2.a.f46854h, application);
        }
        fVar.c(p1.f46894c, this.f46164a);
        fVar.c(p1.f46895d, this);
        if (this.f46164a.getArguments() != null) {
            fVar.c(p1.f46896e, this.f46164a.getArguments());
        }
        return fVar;
    }

    @Override // androidx.lifecycle.a0
    @androidx.annotation.o0
    public k2.c getDefaultViewModelProviderFactory() {
        Application application;
        k2.c defaultViewModelProviderFactory = this.f46164a.getDefaultViewModelProviderFactory();
        if (!defaultViewModelProviderFactory.equals(this.f46164a.mDefaultFactory)) {
            this.f46167d = defaultViewModelProviderFactory;
            return defaultViewModelProviderFactory;
        }
        if (this.f46167d == null) {
            Context applicationContext = this.f46164a.requireContext().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            Fragment fragment = this.f46164a;
            this.f46167d = new u1(application, fragment, fragment.getArguments());
        }
        return this.f46167d;
    }

    @Override // androidx.lifecycle.o0
    @androidx.annotation.o0
    public androidx.lifecycle.d0 getLifecycle() {
        b();
        return this.f46168e;
    }

    @Override // androidx.savedstate.m
    @androidx.annotation.o0
    public androidx.savedstate.j getSavedStateRegistry() {
        b();
        return this.f46169f.b();
    }

    @Override // androidx.lifecycle.o2
    @androidx.annotation.o0
    public n2 getViewModelStore() {
        b();
        return this.f46165b;
    }
}