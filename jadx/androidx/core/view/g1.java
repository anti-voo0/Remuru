package androidx.core.view;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: OneShotPreDrawListener.java */
/* JADX INFO: loaded from: classes2.dex */
public final class g1 implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f43935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ViewTreeObserver f43936b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runnable f43937c;

    private g1(View view, Runnable runnable) {
        this.f43935a = view;
        this.f43936b = view.getViewTreeObserver();
        this.f43937c = runnable;
    }

    public static g1 a(View view, Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        }
        if (runnable == null) {
            throw new NullPointerException("runnable == null");
        }
        g1 g1Var = new g1(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(g1Var);
        view.addOnAttachStateChangeListener(g1Var);
        return g1Var;
    }

    public void b() {
        if (this.f43936b.isAlive()) {
            this.f43936b.removeOnPreDrawListener(this);
        } else {
            this.f43935a.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.f43935a.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        b();
        this.f43937c.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f43936b = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        b();
    }
}