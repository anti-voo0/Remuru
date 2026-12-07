package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SpinnerAdapter;
import androidx.annotation.c1;
import androidx.annotation.g1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.appcompat.view.b;
import androidx.fragment.app.w0;
import com.google.android.material.navigation.NavigationBarView;
import d.a;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public abstract class ActionBar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    public static final int f1534a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public static final int f1535b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public static final int f1536c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f1537d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f1538e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f1539f = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f1540g = 8;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f1541h = 16;

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    public interface c {
        void a(boolean z10);
    }

    @Deprecated
    public interface d {
        boolean a(int i10, long j10);
    }

    @Deprecated
    public static abstract class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final int f1543a = -1;

        public abstract CharSequence a();

        public abstract View b();

        public abstract Drawable c();

        public abstract int d();

        public abstract Object e();

        public abstract CharSequence f();

        public abstract void g();

        public abstract e h(@g1 int i10);

        public abstract e i(CharSequence charSequence);

        public abstract e j(int i10);

        public abstract e k(View view);

        public abstract e l(@androidx.annotation.v int i10);

        public abstract e m(Drawable drawable);

        public abstract e n(f fVar);

        public abstract e o(Object obj);

        public abstract e p(int i10);

        public abstract e q(CharSequence charSequence);
    }

    @Deprecated
    public interface f {
        void a(e eVar, w0 w0Var);

        void b(e eVar, w0 w0Var);

        void c(e eVar, w0 w0Var);
    }

    public Context A() {
        return null;
    }

    public abstract void A0(CharSequence charSequence);

    @q0
    public abstract CharSequence B();

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void B0(CharSequence charSequence) {
    }

    public abstract void C();

    public abstract void C0();

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public boolean D() {
        return false;
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public androidx.appcompat.view.b D0(b.a aVar) {
        return null;
    }

    public boolean E() {
        return false;
    }

    public abstract boolean F();

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public boolean G() {
        return false;
    }

    @Deprecated
    public abstract e H();

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void I(Configuration configuration) {
    }

    void J() {
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public boolean K(int i10, KeyEvent keyEvent) {
        return false;
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public boolean L(KeyEvent keyEvent) {
        return false;
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public boolean M() {
        return false;
    }

    @Deprecated
    public abstract void N();

    public abstract void O(c cVar);

    @Deprecated
    public abstract void P(e eVar);

    @Deprecated
    public abstract void Q(int i10);

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    boolean R() {
        return false;
    }

    @Deprecated
    public abstract void S(e eVar);

    public abstract void T(@q0 Drawable drawable);

    public abstract void U(int i10);

    public abstract void V(View view);

    public abstract void W(View view, LayoutParams layoutParams);

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void X(boolean z10) {
    }

    public abstract void Y(boolean z10);

    public abstract void Z(int i10);

    public abstract void a0(int i10, int i11);

    public abstract void b0(boolean z10);

    public abstract void c0(boolean z10);

    public abstract void d0(boolean z10);

    public abstract void e0(boolean z10);

    public void f0(float f10) {
        if (f10 != 0.0f) {
            throw new UnsupportedOperationException("Setting a non-zero elevation is not supported in this action bar configuration.");
        }
    }

    public abstract void g(c cVar);

    public void g0(int i10) {
        if (i10 != 0) {
            throw new UnsupportedOperationException("Setting an explicit action bar hide offset is not supported in this action bar configuration.");
        }
    }

    @Deprecated
    public abstract void h(e eVar);

    public void h0(boolean z10) {
        if (z10) {
            throw new UnsupportedOperationException("Hide on content scroll is not supported in this action bar configuration.");
        }
    }

    @Deprecated
    public abstract void i(e eVar, int i10);

    public void i0(@g1 int i10) {
    }

    @Deprecated
    public abstract void j(e eVar, int i10, boolean z10);

    public void j0(@q0 CharSequence charSequence) {
    }

    @Deprecated
    public abstract void k(e eVar, boolean z10);

    public void k0(@androidx.annotation.v int i10) {
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public boolean l() {
        return false;
    }

    public void l0(@q0 Drawable drawable) {
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public boolean m() {
        return false;
    }

    public void m0(boolean z10) {
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void n(boolean z10) {
    }

    public abstract void n0(@androidx.annotation.v int i10);

    public abstract View o();

    public abstract void o0(Drawable drawable);

    public abstract int p();

    @Deprecated
    public abstract void p0(SpinnerAdapter spinnerAdapter, d dVar);

    public float q() {
        return 0.0f;
    }

    public abstract void q0(@androidx.annotation.v int i10);

    public abstract int r();

    public abstract void r0(Drawable drawable);

    public int s() {
        return 0;
    }

    @Deprecated
    public abstract void s0(int i10);

    @Deprecated
    public abstract int t();

    @Deprecated
    public abstract void t0(int i10);

    @Deprecated
    public abstract int u();

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void u0(boolean z10) {
    }

    @Deprecated
    public abstract int v();

    public void v0(Drawable drawable) {
    }

    @q0
    @Deprecated
    public abstract e w();

    public void w0(Drawable drawable) {
    }

    @q0
    public abstract CharSequence x();

    public abstract void x0(int i10);

    @Deprecated
    public abstract e y(int i10);

    public abstract void y0(CharSequence charSequence);

    @Deprecated
    public abstract int z();

    public abstract void z0(@g1 int i10);

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1542a;

        public LayoutParams(@o0 Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1542a = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.m.E);
            this.f1542a = typedArrayObtainStyledAttributes.getInt(a.m.F, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public LayoutParams(int i10, int i11) {
            super(i10, i11);
            this.f1542a = NavigationBarView.f79952q;
        }

        public LayoutParams(int i10, int i11, int i12) {
            super(i10, i11);
            this.f1542a = i12;
        }

        public LayoutParams(int i10) {
            this(-2, -1, i10);
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.f1542a = 0;
            this.f1542a = layoutParams.f1542a;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1542a = 0;
        }
    }
}