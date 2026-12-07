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
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.bumptech.glide.i;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ViewTarget.java */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public abstract class r<T extends View, Z> extends com.bumptech.glide.request.target.b<Z> {
    private static boolean isTagUsedAtLeastOnce;

    @q0
    private View.OnAttachStateChangeListener attachStateListener;
    private boolean isAttachStateListenerAdded;
    private boolean isClearedByUs;
    private final b sizeDeterminer;
    protected final T view;
    private static final String TAG = "ViewTarget";
    private static int tagId = i.e.f74930l;

    /* JADX INFO: compiled from: ViewTarget.java */
    class a implements View.OnAttachStateChangeListener {
        a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            r.this.resumeMyRequest();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            r.this.pauseMyRequest();
        }
    }

    /* JADX INFO: compiled from: ViewTarget.java */
    @m1
    static final class b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final int f76078e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @q0
        @m1
        static Integer f76079f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f76080a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<o> f76081b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f76082c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @q0
        private a f76083d;

        /* JADX INFO: compiled from: ViewTarget.java */
        private static final class a implements ViewTreeObserver.OnPreDrawListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final WeakReference<b> f76084a;

            a(@o0 b bVar) {
                this.f76084a = new WeakReference<>(bVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                Log.isLoggable("ViewTarget", 2);
                b bVar = this.f76084a.get();
                if (bVar == null) {
                    return true;
                }
                bVar.a();
                return true;
            }
        }

        b(@o0 View view) {
            this.f76080a = view;
        }

        private static int c(@o0 Context context) {
            if (f76079f == null) {
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                com.bumptech.glide.util.k.e(windowManager, "Argument must not be null");
                Display defaultDisplay = windowManager.getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f76079f = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f76079f.intValue();
        }

        private int e(int i10, int i11, int i12) {
            int i13 = i11 - i12;
            if (i13 > 0) {
                return i13;
            }
            if (this.f76082c && this.f76080a.isLayoutRequested()) {
                return 0;
            }
            int i14 = i10 - i12;
            if (i14 > 0) {
                return i14;
            }
            if (this.f76080a.isLayoutRequested() || i11 != -2) {
                return 0;
            }
            Log.isLoggable("ViewTarget", 4);
            return c(this.f76080a.getContext());
        }

        private int f() {
            int paddingBottom = this.f76080a.getPaddingBottom() + this.f76080a.getPaddingTop();
            ViewGroup.LayoutParams layoutParams = this.f76080a.getLayoutParams();
            return e(this.f76080a.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingBottom);
        }

        private int g() {
            int paddingRight = this.f76080a.getPaddingRight() + this.f76080a.getPaddingLeft();
            ViewGroup.LayoutParams layoutParams = this.f76080a.getLayoutParams();
            return e(this.f76080a.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
        }

        private boolean h(int i10) {
            return i10 > 0 || i10 == Integer.MIN_VALUE;
        }

        private boolean i(int i10, int i11) {
            return h(i10) && h(i11);
        }

        private void j(int i10, int i11) {
            ArrayList arrayList = new ArrayList(this.f76081b);
            int size = arrayList.size();
            int i12 = 0;
            while (i12 < size) {
                Object obj = arrayList.get(i12);
                i12++;
                ((o) obj).e(i10, i11);
            }
        }

        void a() {
            if (this.f76081b.isEmpty()) {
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
            ViewTreeObserver viewTreeObserver = this.f76080a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f76083d);
            }
            this.f76083d = null;
            this.f76081b.clear();
        }

        void d(@o0 o oVar) {
            int iG = g();
            int iF = f();
            if (i(iG, iF)) {
                oVar.e(iG, iF);
                return;
            }
            if (!this.f76081b.contains(oVar)) {
                this.f76081b.add(oVar);
            }
            if (this.f76083d == null) {
                ViewTreeObserver viewTreeObserver = this.f76080a.getViewTreeObserver();
                a aVar = new a(this);
                this.f76083d = aVar;
                viewTreeObserver.addOnPreDrawListener(aVar);
            }
        }

        void k(@o0 o oVar) {
            this.f76081b.remove(oVar);
        }
    }

    public r(@o0 T t10) {
        com.bumptech.glide.util.k.e(t10, "Argument must not be null");
        this.view = t10;
        this.sizeDeterminer = new b(t10);
    }

    @q0
    private Object getTag() {
        return this.view.getTag(tagId);
    }

    private void maybeAddAttachStateListener() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.attachStateListener;
        if (onAttachStateChangeListener == null || this.isAttachStateListenerAdded) {
            return;
        }
        this.view.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.isAttachStateListenerAdded = true;
    }

    private void maybeRemoveAttachStateListener() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.attachStateListener;
        if (onAttachStateChangeListener == null || !this.isAttachStateListenerAdded) {
            return;
        }
        this.view.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        this.isAttachStateListenerAdded = false;
    }

    private void setTag(@q0 Object obj) {
        isTagUsedAtLeastOnce = true;
        this.view.setTag(tagId, obj);
    }

    @Deprecated
    public static void setTagId(int i10) {
        if (isTagUsedAtLeastOnce) {
            throw new IllegalArgumentException("You cannot set the tag id more than once or change the tag id after the first request has been made");
        }
        tagId = i10;
    }

    @o0
    public final r<T, Z> clearOnDetach() {
        if (this.attachStateListener != null) {
            return this;
        }
        this.attachStateListener = new a();
        maybeAddAttachStateListener();
        return this;
    }

    @Override // com.bumptech.glide.request.target.b, com.bumptech.glide.request.target.p
    @q0
    public com.bumptech.glide.request.d getRequest() {
        Object tag = getTag();
        if (tag == null) {
            return null;
        }
        if (tag instanceof com.bumptech.glide.request.d) {
            return (com.bumptech.glide.request.d) tag;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    @Override // com.bumptech.glide.request.target.p
    @androidx.annotation.i
    public void getSize(@o0 o oVar) {
        this.sizeDeterminer.d(oVar);
    }

    @o0
    public T getView() {
        return this.view;
    }

    @Override // com.bumptech.glide.request.target.b, com.bumptech.glide.request.target.p
    @androidx.annotation.i
    public void onLoadCleared(@q0 Drawable drawable) {
        super.onLoadCleared(drawable);
        this.sizeDeterminer.b();
        if (this.isClearedByUs) {
            return;
        }
        maybeRemoveAttachStateListener();
    }

    @Override // com.bumptech.glide.request.target.b, com.bumptech.glide.request.target.p
    @androidx.annotation.i
    public void onLoadStarted(@q0 Drawable drawable) {
        super.onLoadStarted(drawable);
        maybeAddAttachStateListener();
    }

    void pauseMyRequest() {
        com.bumptech.glide.request.d request = getRequest();
        if (request != null) {
            this.isClearedByUs = true;
            request.clear();
            this.isClearedByUs = false;
        }
    }

    @Override // com.bumptech.glide.request.target.p
    @androidx.annotation.i
    public void removeCallback(@o0 o oVar) {
        this.sizeDeterminer.k(oVar);
    }

    void resumeMyRequest() {
        com.bumptech.glide.request.d request = getRequest();
        if (request == null || !request.f()) {
            return;
        }
        request.i();
    }

    @Override // com.bumptech.glide.request.target.b, com.bumptech.glide.request.target.p
    public void setRequest(@q0 com.bumptech.glide.request.d dVar) {
        setTag(dVar);
    }

    public String toString() {
        return "Target for: " + this.view;
    }

    @o0
    public final r<T, Z> waitForLayout() {
        this.sizeDeterminer.f76082c = true;
        return this;
    }

    @Deprecated
    public r(@o0 T t10, boolean z10) {
        this(t10);
        if (z10) {
            waitForLayout();
        }
    }
}