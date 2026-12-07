package androidx.core.view;

import android.R;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import androidx.compose.foundation.layout.bb;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: SoftwareKeyboardControllerCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public final class m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f44118a;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SoftwareKeyboardControllerCompat.java */
    @androidx.annotation.x0(20)
    static class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f44119a;

        a(View view) {
            this.f44119a = view;
        }

        @Override // androidx.core.view.m1.c
        void a() {
            View view = this.f44119a;
            if (view != null) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.f44119a.getWindowToken(), 0);
            }
        }

        @Override // androidx.core.view.m1.c
        void b() {
            final View viewFindViewById = this.f44119a;
            if (viewFindViewById == null) {
                return;
            }
            if (viewFindViewById.isInEditMode() || viewFindViewById.onCheckIsTextEditor()) {
                viewFindViewById.requestFocus();
            } else {
                viewFindViewById = viewFindViewById.getRootView().findFocus();
            }
            if (viewFindViewById == null) {
                viewFindViewById = this.f44119a.getRootView().findViewById(R.id.content);
            }
            if (viewFindViewById == null || !viewFindViewById.hasWindowFocus()) {
                return;
            }
            viewFindViewById.post(new Runnable() { // from class: androidx.core.view.l1
                @Override // java.lang.Runnable
                public final void run() {
                    View view = viewFindViewById;
                    ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                }
            });
        }
    }

    /* JADX INFO: compiled from: SoftwareKeyboardControllerCompat.java */
    private static class c {
        c() {
        }

        void a() {
        }

        void b() {
        }
    }

    public m1(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f44118a = new b(view);
        } else {
            this.f44118a = new a(view);
        }
    }

    public void a() {
        this.f44118a.a();
    }

    public void b() {
        this.f44118a.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SoftwareKeyboardControllerCompat.java */
    @androidx.annotation.x0(30)
    static class b extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private View f44120b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private WindowInsetsController f44121c;

        b(View view) {
            super(view);
            this.f44120b = view;
        }

        @Override // androidx.core.view.m1.a, androidx.core.view.m1.c
        void a() {
            View view;
            WindowInsetsController windowInsetsControllerA = this.f44121c;
            if (windowInsetsControllerA == null) {
                View view2 = this.f44120b;
                windowInsetsControllerA = view2 != null ? bb.a(view2) : null;
            }
            if (windowInsetsControllerA == null) {
                super.a();
                return;
            }
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            WindowInsetsController.OnControllableInsetsChangedListener onControllableInsetsChangedListener = new WindowInsetsController.OnControllableInsetsChangedListener() { // from class: androidx.core.view.s1
                @Override // android.view.WindowInsetsController.OnControllableInsetsChangedListener
                public final void onControllableInsetsChanged(WindowInsetsController windowInsetsController, int i10) {
                    atomicBoolean.set((i10 & 8) != 0);
                }
            };
            windowInsetsControllerA.addOnControllableInsetsChangedListener(onControllableInsetsChangedListener);
            if (!atomicBoolean.get() && (view = this.f44120b) != null) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.f44120b.getWindowToken(), 0);
            }
            windowInsetsControllerA.removeOnControllableInsetsChangedListener(onControllableInsetsChangedListener);
            windowInsetsControllerA.hide(WindowInsets.Type.ime());
        }

        @Override // androidx.core.view.m1.a, androidx.core.view.m1.c
        void b() {
            View view = this.f44120b;
            if (view != null && Build.VERSION.SDK_INT < 33) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).isActive();
            }
            WindowInsetsController windowInsetsControllerA = this.f44121c;
            if (windowInsetsControllerA == null) {
                View view2 = this.f44120b;
                windowInsetsControllerA = view2 != null ? bb.a(view2) : null;
            }
            if (windowInsetsControllerA != null) {
                windowInsetsControllerA.show(WindowInsets.Type.ime());
            }
            super.b();
        }

        b(WindowInsetsController windowInsetsController) {
            super(null);
            this.f44121c = windowInsetsController;
        }
    }

    @androidx.annotation.x0(30)
    @Deprecated
    m1(WindowInsetsController windowInsetsController) {
        this.f44118a = new b(windowInsetsController);
    }
}