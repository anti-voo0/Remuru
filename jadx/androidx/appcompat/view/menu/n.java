package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.annotation.c1;
import androidx.annotation.h1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.appcompat.view.menu.o;
import androidx.core.view.f0;
import d.a;

/* JADX INFO: compiled from: MenuPopupHelper.java */
/* JADX INFO: loaded from: classes.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
public class n implements j {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f2161m = 48;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f2162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f2163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f2164c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f2165d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f2166e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f2167f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f2168g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f2169h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private o.a f2170i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private m f2171j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private PopupWindow.OnDismissListener f2172k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final PopupWindow.OnDismissListener f2173l;

    /* JADX INFO: compiled from: MenuPopupHelper.java */
    class a implements PopupWindow.OnDismissListener {
        a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            n.this.g();
        }
    }

    public n(@o0 Context context, @o0 h hVar) {
        this(context, hVar, null, false, a.b.f95646z2, 0);
    }

    @o0
    private m b() {
        Display defaultDisplay = ((WindowManager) this.f2162a.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        m eVar = Math.min(point.x, point.y) >= this.f2162a.getResources().getDimensionPixelSize(a.e.f95746w) ? new e(this.f2162a, this.f2167f, this.f2165d, this.f2166e, this.f2164c) : new s(this.f2162a, this.f2163b, this.f2167f, this.f2165d, this.f2166e, this.f2164c);
        eVar.o(this.f2163b);
        eVar.x(this.f2173l);
        eVar.s(this.f2167f);
        eVar.j(this.f2170i);
        eVar.u(this.f2169h);
        eVar.v(this.f2168g);
        return eVar;
    }

    private void n(int i10, int i11, boolean z10, boolean z11) {
        m mVarE = e();
        mVarE.y(z11);
        if (z10) {
            if ((Gravity.getAbsoluteGravity(this.f2168g, this.f2167f.getLayoutDirection()) & 7) == 5) {
                i10 -= this.f2167f.getWidth();
            }
            mVarE.w(i10);
            mVarE.z(i11);
            int i12 = (int) ((this.f2162a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            mVarE.t(new Rect(i10 - i12, i11 - i12, i10 + i12, i11 + i12));
        }
        mVarE.a();
    }

    @Override // androidx.appcompat.view.menu.j
    public void a(@q0 o.a aVar) {
        this.f2170i = aVar;
        m mVar = this.f2171j;
        if (mVar != null) {
            mVar.j(aVar);
        }
    }

    public int c() {
        return this.f2168g;
    }

    public ListView d() {
        return e().k();
    }

    @Override // androidx.appcompat.view.menu.j
    public void dismiss() {
        if (f()) {
            this.f2171j.dismiss();
        }
    }

    @c1({c1.a.LIBRARY})
    @o0
    public m e() {
        if (this.f2171j == null) {
            this.f2171j = b();
        }
        return this.f2171j;
    }

    public boolean f() {
        m mVar = this.f2171j;
        return mVar != null && mVar.c();
    }

    protected void g() {
        this.f2171j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f2172k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public void h(@o0 View view) {
        this.f2167f = view;
    }

    public void i(boolean z10) {
        this.f2169h = z10;
        m mVar = this.f2171j;
        if (mVar != null) {
            mVar.u(z10);
        }
    }

    public void j(int i10) {
        this.f2168g = i10;
    }

    public void k(@q0 PopupWindow.OnDismissListener onDismissListener) {
        this.f2172k = onDismissListener;
    }

    public void l() {
        if (!o()) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
    }

    public void m(int i10, int i11) {
        if (!p(i10, i11)) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
    }

    public boolean o() {
        if (f()) {
            return true;
        }
        if (this.f2167f == null) {
            return false;
        }
        n(0, 0, false, false);
        return true;
    }

    public boolean p(int i10, int i11) {
        if (f()) {
            return true;
        }
        if (this.f2167f == null) {
            return false;
        }
        n(i10, i11, true, true);
        return true;
    }

    public n(@o0 Context context, @o0 h hVar, @o0 View view) {
        this(context, hVar, view, false, a.b.f95646z2, 0);
    }

    public n(@o0 Context context, @o0 h hVar, @o0 View view, boolean z10, @androidx.annotation.f int i10) {
        this(context, hVar, view, z10, i10, 0);
    }

    public n(@o0 Context context, @o0 h hVar, @o0 View view, boolean z10, @androidx.annotation.f int i10, @h1 int i11) {
        this.f2168g = f0.f43904b;
        this.f2173l = new a();
        this.f2162a = context;
        this.f2163b = hVar;
        this.f2167f = view;
        this.f2164c = z10;
        this.f2165d = i10;
        this.f2166e = i11;
    }
}