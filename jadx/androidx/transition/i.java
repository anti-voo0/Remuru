package androidx.transition;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.transition.p;

/* JADX INFO: compiled from: GhostViewPort.java */
/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"ViewConstructor"})
class i extends ViewGroup implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ViewGroup f63609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    View f63610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final View f63611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f63612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Matrix f63613e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ViewTreeObserver.OnPreDrawListener f63614f;

    /* JADX INFO: compiled from: GhostViewPort.java */
    class a implements ViewTreeObserver.OnPreDrawListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            View view;
            i.this.postInvalidateOnAnimation();
            i iVar = i.this;
            ViewGroup viewGroup = iVar.f63609a;
            if (viewGroup == null || (view = iVar.f63610b) == null) {
                return true;
            }
            viewGroup.endViewTransition(view);
            i.this.f63609a.postInvalidateOnAnimation();
            i iVar2 = i.this;
            iVar2.f63609a = null;
            iVar2.f63610b = null;
            return true;
        }
    }

    i(View view) {
        super(view.getContext());
        this.f63614f = new a();
        this.f63611c = view;
        setWillNotDraw(false);
        setClipChildren(false);
        setLayerType(2, null);
    }

    static i b(View view, ViewGroup viewGroup, Matrix matrix) {
        int i10;
        g gVar;
        if (!(view.getParent() instanceof ViewGroup)) {
            throw new IllegalArgumentException("Ghosted views must be parented by a ViewGroup");
        }
        g gVarB = g.b(viewGroup);
        i iVar = (i) view.getTag(p.a.f63655a);
        if (iVar == null || (gVar = (g) iVar.getParent()) == gVarB) {
            i10 = 0;
        } else {
            i10 = iVar.f63612d;
            gVar.removeView(iVar);
            iVar = null;
        }
        if (iVar == null) {
            if (matrix == null) {
                matrix = new Matrix();
                c(view, viewGroup, matrix);
            }
            iVar = new i(view);
            iVar.f63613e = matrix;
            if (gVarB == null) {
                gVarB = new g(viewGroup);
            } else {
                gVarB.g();
            }
            d(viewGroup, gVarB);
            d(viewGroup, iVar);
            gVarB.a(iVar);
            iVar.f63612d = i10;
        } else if (matrix != null) {
            iVar.h(matrix);
        }
        iVar.f63612d++;
        return iVar;
    }

    static void c(View view, ViewGroup viewGroup, Matrix matrix) {
        ViewGroup viewGroup2 = (ViewGroup) view.getParent();
        matrix.reset();
        l0.h(viewGroup2, matrix);
        matrix.preTranslate(-viewGroup2.getScrollX(), -viewGroup2.getScrollY());
        l0.i(viewGroup, matrix);
    }

    static void d(View view, View view2) {
        l0.e(view2, view2.getLeft(), view2.getTop(), view.getWidth() + view2.getLeft(), view.getHeight() + view2.getTop());
    }

    static i e(View view) {
        return (i) view.getTag(p.a.f63655a);
    }

    static void f(View view) {
        i iVarE = e(view);
        if (iVarE != null) {
            int i10 = iVarE.f63612d - 1;
            iVarE.f63612d = i10;
            if (i10 <= 0) {
                ((g) iVarE.getParent()).removeView(iVarE);
            }
        }
    }

    static void g(View view, i iVar) {
        view.setTag(p.a.f63655a, iVar);
    }

    @Override // androidx.transition.f
    public void a(ViewGroup viewGroup, View view) {
        this.f63609a = viewGroup;
        this.f63610b = view;
    }

    void h(Matrix matrix) {
        this.f63613e = matrix;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        g(this.f63611c, this);
        this.f63611c.getViewTreeObserver().addOnPreDrawListener(this.f63614f);
        l0.g(this.f63611c, 4);
        if (this.f63611c.getParent() != null) {
            ((View) this.f63611c.getParent()).invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.f63611c.getViewTreeObserver().removeOnPreDrawListener(this.f63614f);
        l0.g(this.f63611c, 0);
        g(this.f63611c, null);
        if (this.f63611c.getParent() != null) {
            ((View) this.f63611c.getParent()).invalidate();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        androidx.transition.a.a(canvas, true);
        canvas.setMatrix(this.f63613e);
        l0.g(this.f63611c, 0);
        this.f63611c.invalidate();
        l0.g(this.f63611c, 4);
        drawChild(canvas, this.f63611c, getDrawingTime());
        androidx.transition.a.a(canvas, false);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
    }

    @Override // android.view.View, androidx.transition.f
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        if (e(this.f63611c) == this) {
            l0.g(this.f63611c, i10 == 0 ? 4 : 0);
        }
    }
}