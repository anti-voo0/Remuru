package com.google.android.material.transition.platform;

import android.app.Activity;
import android.app.SharedElementCallback;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.transition.Transition;
import android.view.View;
import android.view.Window;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import k5.a;

/* JADX INFO: compiled from: MaterialContainerTransformSharedElementCallback.java */
/* JADX INFO: loaded from: classes4.dex */
@x0(21)
public class m extends SharedElementCallback {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @q0
    private static WeakReference<View> f81702f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @q0
    private Rect f81706d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f81703a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f81704b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f81705c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @q0
    private d f81707e = new e();

    /* JADX INFO: compiled from: MaterialContainerTransformSharedElementCallback.java */
    class a extends u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Window f81708a;

        a(Window window) {
            this.f81708a = window;
        }

        @Override // com.google.android.material.transition.platform.u, android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            m.j(this.f81708a);
        }

        @Override // com.google.android.material.transition.platform.u, android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
            m.i(this.f81708a);
        }
    }

    /* JADX INFO: compiled from: MaterialContainerTransformSharedElementCallback.java */
    class b extends u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f81710a;

        b(Activity activity) {
            this.f81710a = activity;
        }

        @Override // com.google.android.material.transition.platform.u, android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            View view;
            if (m.f81702f != null && (view = (View) m.f81702f.get()) != null) {
                view.setAlpha(1.0f);
                WeakReference unused = m.f81702f = null;
            }
            this.f81710a.finish();
            this.f81710a.overridePendingTransition(0, 0);
        }
    }

    /* JADX INFO: compiled from: MaterialContainerTransformSharedElementCallback.java */
    class c extends u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Window f81712a;

        c(Window window) {
            this.f81712a = window;
        }

        @Override // com.google.android.material.transition.platform.u, android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
            m.i(this.f81712a);
        }
    }

    /* JADX INFO: compiled from: MaterialContainerTransformSharedElementCallback.java */
    public interface d {
        @q0
        com.google.android.material.shape.r a(@o0 View view);
    }

    /* JADX INFO: compiled from: MaterialContainerTransformSharedElementCallback.java */
    public static class e implements d {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.material.transition.platform.m.d
        @q0
        public com.google.android.material.shape.r a(@o0 View view) {
            if (view instanceof com.google.android.material.shape.v) {
                return ((com.google.android.material.shape.v) view).f();
            }
            return null;
        }
    }

    @q0
    private static Drawable f(Window window) {
        return window.getDecorView().getBackground();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void i(Window window) {
        Drawable drawableF = f(window);
        if (drawableF == null) {
            return;
        }
        drawableF.mutate().setColorFilter(androidx.core.graphics.c.a(0, androidx.core.graphics.d.CLEAR));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void j(Window window) {
        Drawable drawableF = f(window);
        if (drawableF == null) {
            return;
        }
        drawableF.mutate().clearColorFilter();
    }

    private void n(Window window) {
        Transition sharedElementEnterTransition = window.getSharedElementEnterTransition();
        if (sharedElementEnterTransition instanceof l) {
            l lVar = (l) sharedElementEnterTransition;
            if (!this.f81705c) {
                window.setSharedElementReenterTransition(null);
            }
            if (this.f81704b) {
                p(window, lVar);
                lVar.addListener(new a(window));
            }
        }
    }

    private void o(Activity activity, Window window) {
        Transition sharedElementReturnTransition = window.getSharedElementReturnTransition();
        if (sharedElementReturnTransition instanceof l) {
            l lVar = (l) sharedElementReturnTransition;
            lVar.Y(true);
            lVar.addListener(new b(activity));
            if (this.f81704b) {
                p(window, lVar);
                lVar.addListener(new c(window));
            }
        }
    }

    private static void p(Window window, l lVar) {
        if (lVar.getDuration() >= 0) {
            window.setTransitionBackgroundFadeDuration(lVar.getDuration());
        }
    }

    @q0
    public d e() {
        return this.f81707e;
    }

    public boolean g() {
        return this.f81705c;
    }

    public boolean h() {
        return this.f81704b;
    }

    public void k(@q0 d dVar) {
        this.f81707e = dVar;
    }

    public void l(boolean z10) {
        this.f81705c = z10;
    }

    public void m(boolean z10) {
        this.f81704b = z10;
    }

    @Override // android.app.SharedElementCallback
    @q0
    public Parcelable onCaptureSharedElementSnapshot(@o0 View view, @o0 Matrix matrix, @o0 RectF rectF) {
        f81702f = new WeakReference<>(view);
        return super.onCaptureSharedElementSnapshot(view, matrix, rectF);
    }

    @Override // android.app.SharedElementCallback
    @q0
    public View onCreateSnapshotView(@o0 Context context, @q0 Parcelable parcelable) {
        WeakReference<View> weakReference;
        View view;
        com.google.android.material.shape.r rVarA;
        View viewOnCreateSnapshotView = super.onCreateSnapshotView(context, parcelable);
        if (viewOnCreateSnapshotView != null && (weakReference = f81702f) != null && this.f81707e != null && (view = weakReference.get()) != null && (rVarA = this.f81707e.a(view)) != null) {
            viewOnCreateSnapshotView.setTag(a.h.f105711m1, rVarA);
        }
        return viewOnCreateSnapshotView;
    }

    @Override // android.app.SharedElementCallback
    public void onMapSharedElements(@o0 List<String> list, @o0 Map<String, View> map) {
        View view;
        Activity activityA;
        if (list.isEmpty() || map.isEmpty() || (view = map.get(list.get(0))) == null || (activityA = com.google.android.material.internal.c.a(view.getContext())) == null) {
            return;
        }
        Window window = activityA.getWindow();
        if (this.f81703a) {
            n(window);
        } else {
            o(activityA, window);
        }
    }

    @Override // android.app.SharedElementCallback
    public void onSharedElementEnd(@o0 List<String> list, @o0 List<View> list2, @o0 List<View> list3) {
        if (!list2.isEmpty() && (list2.get(0).getTag(a.h.f105711m1) instanceof View)) {
            list2.get(0).setTag(a.h.f105711m1, null);
        }
        if (!this.f81703a && !list2.isEmpty()) {
            this.f81706d = w.j(list2.get(0));
        }
        this.f81703a = false;
    }

    @Override // android.app.SharedElementCallback
    public void onSharedElementStart(@o0 List<String> list, @o0 List<View> list2, @o0 List<View> list3) {
        if (!list2.isEmpty() && !list3.isEmpty()) {
            list2.get(0).setTag(a.h.f105711m1, list3.get(0));
        }
        if (this.f81703a || list2.isEmpty() || this.f81706d == null) {
            return;
        }
        View view = list2.get(0);
        view.measure(View.MeasureSpec.makeMeasureSpec(this.f81706d.width(), 1073741824), View.MeasureSpec.makeMeasureSpec(this.f81706d.height(), 1073741824));
        Rect rect = this.f81706d;
        view.layout(rect.left, rect.top, rect.right, rect.bottom);
    }
}