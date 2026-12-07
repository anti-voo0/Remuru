package com.bumptech.glide.request.target;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import androidx.annotation.d0;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.bumptech.glide.i;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: CustomViewTarget.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class f<T extends View, Z> implements p<Z> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f76041f = "CustomViewTarget";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @d0
    private static final int f76042g = i.e.f74930l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f76043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final T f76044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    private View.OnAttachStateChangeListener f76045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f76046d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f76047e;

    /* JADX INFO: compiled from: CustomViewTarget.java */
    class a implements View.OnAttachStateChangeListener {
        a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            f.this.i();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            f.this.h();
        }
    }

    /* JADX INFO: compiled from: CustomViewTarget.java */
    @m1
    static final class b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final int f76049e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @q0
        @m1
        static Integer f76050f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f76051a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<o> f76052b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f76053c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @q0
        private a f76054d;

        /* JADX INFO: compiled from: CustomViewTarget.java */
        private static final class a implements ViewTreeObserver.OnPreDrawListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final WeakReference<b> f76055a;

            a(@o0 b bVar) {
                this.f76055a = new WeakReference<>(bVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                Log.isLoggable("CustomViewTarget", 2);
                b bVar = this.f76055a.get();
                if (bVar == null) {
                    return true;
                }
                bVar.a();
                return true;
            }
        }

        b(@o0 View view) {
            this.f76051a = view;
        }

        private static int c(@o0 Context context) {
            if (f76050f == null) {
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                com.bumptech.glide.util.k.e(windowManager, "Argument must not be null");
                Display defaultDisplay = windowManager.getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f76050f = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f76050f.intValue();
        }

        private int e(int i10, int i11, int i12) {
            int i13 = i11 - i12;
            if (i13 > 0) {
                return i13;
            }
            if (this.f76053c && this.f76051a.isLayoutRequested()) {
                return 0;
            }
            int i14 = i10 - i12;
            if (i14 > 0) {
                return i14;
            }
            if (this.f76051a.isLayoutRequested() || i11 != -2) {
                return 0;
            }
            Log.isLoggable("CustomViewTarget", 4);
            return c(this.f76051a.getContext());
        }

        private int f() {
            int paddingBottom = this.f76051a.getPaddingBottom() + this.f76051a.getPaddingTop();
            ViewGroup.LayoutParams layoutParams = this.f76051a.getLayoutParams();
            return e(this.f76051a.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingBottom);
        }

        private int g() {
            int paddingRight = this.f76051a.getPaddingRight() + this.f76051a.getPaddingLeft();
            ViewGroup.LayoutParams layoutParams = this.f76051a.getLayoutParams();
            return e(this.f76051a.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
        }

        private boolean h(int i10) {
            return i10 > 0 || i10 == Integer.MIN_VALUE;
        }

        private boolean i(int i10, int i11) {
            return h(i10) && h(i11);
        }

        private void j(int i10, int i11) {
            ArrayList arrayList = new ArrayList(this.f76052b);
            int size = arrayList.size();
            int i12 = 0;
            while (i12 < size) {
                Object obj = arrayList.get(i12);
                i12++;
                ((o) obj).e(i10, i11);
            }
        }

        void a() {
            if (this.f76052b.isEmpty()) {
                return;
            }
            int iG = g();
            int iF = f();
            if (i(iG, iF)) {
                j(iG, iF);
                b();
            }
        }

        void b() {
            ViewTreeObserver viewTreeObserver = this.f76051a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f76054d);
            }
            this.f76054d = null;
            this.f76052b.clear();
        }

        void d(@o0 o oVar) {
            int iG = g();
            int iF = f();
            if (i(iG, iF)) {
                oVar.e(iG, iF);
                return;
            }
            if (!this.f76052b.contains(oVar)) {
                this.f76052b.add(oVar);
            }
            if (this.f76054d == null) {
                ViewTreeObserver viewTreeObserver = this.f76051a.getViewTreeObserver();
                a aVar = new a(this);
                this.f76054d = aVar;
                viewTreeObserver.addOnPreDrawListener(aVar);
            }
        }

        void k(@o0 o oVar) {
            this.f76052b.remove(oVar);
        }
    }

    public f(@o0 T t10) {
        com.bumptech.glide.util.k.e(t10, "Argument must not be null");
        this.f76044b = t10;
        this.f76043a = new b(t10);
    }

    @q0
    private Object b() {
        return this.f76044b.getTag(f76042g);
    }

    private void d() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f76045c;
        if (onAttachStateChangeListener == null || this.f76047e) {
            return;
        }
        this.f76044b.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f76047e = true;
    }

    private void e() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f76045c;
        if (onAttachStateChangeListener == null || !this.f76047e) {
            return;
        }
        this.f76044b.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f76047e = false;
    }

    private void j(@q0 Object obj) {
        this.f76044b.setTag(f76042g, obj);
    }

    @o0
    public final f<T, Z> a() {
        if (this.f76045c != null) {
            return this;
        }
        this.f76045c = new a();
        d();
        return this;
    }

    @o0
    public final T c() {
        return this.f76044b;
    }

    protected abstract void f(@q0 Drawable drawable);

    protected void g(@q0 Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.target.p
    @q0
    public final com.bumptech.glide.request.d getRequest() {
        Object objB = b();
        if (objB == null) {
            return null;
        }
        if (objB instanceof com.bumptech.glide.request.d) {
            return (com.bumptech.glide.request.d) objB;
        }
        throw new IllegalArgumentException("You must not pass non-R.id ids to setTag(id)");
    }

    @Override // com.bumptech.glide.request.target.p
    public final void getSize(@o0 o oVar) {
        this.f76043a.d(oVar);
    }

    final void h() {
        com.bumptech.glide.request.d request = getRequest();
        if (request != null) {
            this.f76046d = true;
            request.clear();
            this.f76046d = false;
        }
    }

    final void i() {
        com.bumptech.glide.request.d request = getRequest();
        if (request == null || !request.f()) {
            return;
        }
        request.i();
    }

    @Deprecated
    public final f<T, Z> k(@d0 int i10) {
        return this;
    }

    @o0
    public final f<T, Z> l() {
        this.f76043a.f76053c = true;
        return this;
    }

    @Override // com.bumptech.glide.manager.i
    public void onDestroy() {
    }

    @Override // com.bumptech.glide.request.target.p
    public final void onLoadCleared(@q0 Drawable drawable) {
        this.f76043a.b();
        if (this.f76046d) {
            return;
        }
        e();
    }

    @Override // com.bumptech.glide.request.target.p
    public final void onLoadStarted(@q0 Drawable drawable) {
        d();
    }

    @Override // com.bumptech.glide.manager.i
    public void onStart() {
    }

    @Override // com.bumptech.glide.manager.i
    public void onStop() {
    }

    @Override // com.bumptech.glide.request.target.p
    public final void removeCallback(@o0 o oVar) {
        this.f76043a.k(oVar);
    }

    @Override // com.bumptech.glide.request.target.p
    public final void setRequest(@q0 com.bumptech.glide.request.d dVar) {
        j(dVar);
    }

    public String toString() {
        return "Target for: " + this.f76044b;
    }
}