package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.core.view.y1;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import m3.a;

/* JADX INFO: compiled from: ItemTouchHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public class o extends RecyclerView.o implements RecyclerView.p {
    public static final int E = 1;
    public static final int F = 2;
    public static final int G = 4;
    public static final int H = 8;
    public static final int I = 16;
    public static final int J = 32;
    public static final int K = 0;
    public static final int L = 1;
    public static final int M = 2;
    public static final int N = 2;
    public static final int O = 4;
    public static final int P = 8;
    private static final String Q = "ItemTouchHelper";
    private static final boolean R = false;
    private static final int S = -1;
    static final int T = 8;
    private static final int U = 255;
    static final int V = 65280;
    static final int W = 16711680;
    private static final int X = 1000;
    private g A;
    private Rect C;
    private long D;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    float f61860d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    float f61861e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f61862f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f61863g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f61864h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float f61865i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f61866j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f61867k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @o0
    f f61869m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f61871o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f61873q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    RecyclerView f61874r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    VelocityTracker f61876t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private List<RecyclerView.e0> f61877u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private List<Integer> f61878v;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    androidx.core.view.e0 f61882z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List<View> f61857a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float[] f61858b = new float[2];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    RecyclerView.e0 f61859c = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f61868l = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f61870n = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @m1
    List<h> f61872p = new ArrayList();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final Runnable f61875s = new a();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private RecyclerView.k f61879w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    View f61880x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    int f61881y = -1;
    private final RecyclerView.r B = new b();

    /* JADX INFO: compiled from: ItemTouchHelper.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            o oVar = o.this;
            if (oVar.f61859c == null || !oVar.y()) {
                return;
            }
            o oVar2 = o.this;
            RecyclerView.e0 e0Var = oVar2.f61859c;
            if (e0Var != null) {
                oVar2.t(e0Var);
            }
            o oVar3 = o.this;
            oVar3.f61874r.removeCallbacks(oVar3.f61875s);
            y1.w1(o.this.f61874r, this);
        }
    }

    /* JADX INFO: compiled from: ItemTouchHelper.java */
    class b implements RecyclerView.r {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.r
        public void a(@o0 RecyclerView recyclerView, @o0 MotionEvent motionEvent) {
            o.this.f61882z.b(motionEvent);
            VelocityTracker velocityTracker = o.this.f61876t;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            if (o.this.f61868l == -1) {
                return;
            }
            int actionMasked = motionEvent.getActionMasked();
            int iFindPointerIndex = motionEvent.findPointerIndex(o.this.f61868l);
            if (iFindPointerIndex >= 0) {
                o.this.i(actionMasked, motionEvent, iFindPointerIndex);
            }
            o oVar = o.this;
            RecyclerView.e0 e0Var = oVar.f61859c;
            if (e0Var == null) {
                return;
            }
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (iFindPointerIndex >= 0) {
                        oVar.G(motionEvent, oVar.f61871o, iFindPointerIndex);
                        o.this.t(e0Var);
                        o oVar2 = o.this;
                        oVar2.f61874r.removeCallbacks(oVar2.f61875s);
                        o.this.f61875s.run();
                        o.this.f61874r.invalidate();
                        return;
                    }
                    return;
                }
                if (actionMasked != 3) {
                    if (actionMasked != 6) {
                        return;
                    }
                    int actionIndex = motionEvent.getActionIndex();
                    int pointerId = motionEvent.getPointerId(actionIndex);
                    o oVar3 = o.this;
                    if (pointerId == oVar3.f61868l) {
                        oVar3.f61868l = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                        o oVar4 = o.this;
                        oVar4.G(motionEvent, oVar4.f61871o, actionIndex);
                        return;
                    }
                    return;
                }
                VelocityTracker velocityTracker2 = oVar.f61876t;
                if (velocityTracker2 != null) {
                    velocityTracker2.clear();
                }
            }
            o.this.z(null, 0);
            o.this.f61868l = -1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.r
        public boolean c(@o0 RecyclerView recyclerView, @o0 MotionEvent motionEvent) {
            int iFindPointerIndex;
            h hVarM;
            o.this.f61882z.b(motionEvent);
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                o.this.f61868l = motionEvent.getPointerId(0);
                o.this.f61860d = motionEvent.getX();
                o.this.f61861e = motionEvent.getY();
                o.this.u();
                o oVar = o.this;
                if (oVar.f61859c == null && (hVarM = oVar.m(motionEvent)) != null) {
                    o oVar2 = o.this;
                    oVar2.f61860d -= hVarM.f61911j;
                    oVar2.f61861e -= hVarM.f61912k;
                    oVar2.l(hVarM.f61906e, true);
                    if (o.this.f61857a.remove(hVarM.f61906e.itemView)) {
                        o oVar3 = o.this;
                        oVar3.f61869m.c(oVar3.f61874r, hVarM.f61906e);
                    }
                    o.this.z(hVarM.f61906e, hVarM.f61907f);
                    o oVar4 = o.this;
                    oVar4.G(motionEvent, oVar4.f61871o, 0);
                }
            } else if (actionMasked == 3 || actionMasked == 1) {
                o oVar5 = o.this;
                oVar5.f61868l = -1;
                oVar5.z(null, 0);
            } else {
                int i10 = o.this.f61868l;
                if (i10 != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i10)) >= 0) {
                    o.this.i(actionMasked, motionEvent, iFindPointerIndex);
                }
            }
            VelocityTracker velocityTracker = o.this.f61876t;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            return o.this.f61859c != null;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.r
        public void e(boolean z10) {
            if (z10) {
                o.this.z(null, 0);
            }
        }
    }

    /* JADX INFO: compiled from: ItemTouchHelper.java */
    class c extends h {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ int f61885o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ RecyclerView.e0 f61886p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(RecyclerView.e0 e0Var, int i10, int i11, float f10, float f11, float f12, float f13, int i12, RecyclerView.e0 e0Var2) {
            super(e0Var, i10, i11, f10, f11, f12, f13);
            this.f61885o = i12;
            this.f61886p = e0Var2;
        }

        @Override // androidx.recyclerview.widget.o.h, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            if (this.f61913l) {
                return;
            }
            if (this.f61885o <= 0) {
                o oVar = o.this;
                oVar.f61869m.c(oVar.f61874r, this.f61886p);
            } else {
                o.this.f61857a.add(this.f61886p.itemView);
                this.f61910i = true;
                int i10 = this.f61885o;
                if (i10 > 0) {
                    o.this.v(this, i10);
                }
            }
            o oVar2 = o.this;
            View view = oVar2.f61880x;
            View view2 = this.f61886p.itemView;
            if (view == view2) {
                oVar2.x(view2);
            }
        }
    }

    /* JADX INFO: compiled from: ItemTouchHelper.java */
    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h f61888a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f61889b;

        d(h hVar, int i10) {
            this.f61888a = hVar;
            this.f61889b = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = o.this.f61874r;
            if (recyclerView == null || !recyclerView.isAttachedToWindow()) {
                return;
            }
            h hVar = this.f61888a;
            if (hVar.f61913l || hVar.f61906e.getAbsoluteAdapterPosition() == -1) {
                return;
            }
            RecyclerView.m mVarI0 = o.this.f61874r.I0();
            if ((mVarI0 == null || !mVarI0.isRunning(null)) && !o.this.r()) {
                o.this.f61869m.D(this.f61888a.f61906e, this.f61889b);
            } else {
                o.this.f61874r.post(this);
            }
        }
    }

    /* JADX INFO: compiled from: ItemTouchHelper.java */
    class e implements RecyclerView.k {
        e() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.k
        public int a(int i10, int i11) {
            o oVar = o.this;
            View view = oVar.f61880x;
            if (view != null) {
                int iIndexOfChild = oVar.f61881y;
                if (iIndexOfChild == -1) {
                    iIndexOfChild = oVar.f61874r.indexOfChild(view);
                    o.this.f61881y = iIndexOfChild;
                }
                if (i11 == i10 - 1) {
                    return iIndexOfChild;
                }
                if (i11 >= iIndexOfChild) {
                    return i11 + 1;
                }
            }
            return i11;
        }
    }

    /* JADX INFO: compiled from: ItemTouchHelper.java */
    public static abstract class f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f61892b = 200;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f61893c = 250;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final int f61894d = 3158064;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final int f61895e = 789516;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final Interpolator f61896f = new a();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final Interpolator f61897g = new b();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final long f61898h = 2000;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f61899a = -1;

        /* JADX INFO: compiled from: ItemTouchHelper.java */
        class a implements Interpolator {
            a() {
            }

            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f10) {
                return f10 * f10 * f10 * f10 * f10;
            }
        }

        /* JADX INFO: compiled from: ItemTouchHelper.java */
        class b implements Interpolator {
            b() {
            }

            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f10) {
                float f11 = f10 - 1.0f;
                return (f11 * f11 * f11 * f11 * f11) + 1.0f;
            }
        }

        public static int e(int i10, int i11) {
            int i12;
            int i13 = i10 & f61895e;
            if (i13 == 0) {
                return i10;
            }
            int i14 = i10 & (~i13);
            if (i11 == 0) {
                i12 = i13 << 2;
            } else {
                int i15 = i13 << 1;
                i14 |= (-789517) & i15;
                i12 = (i15 & f61895e) << 2;
            }
            return i14 | i12;
        }

        @o0
        public static p i() {
            return q.f61919a;
        }

        private int j(RecyclerView recyclerView) {
            if (this.f61899a == -1) {
                this.f61899a = recyclerView.getResources().getDimensionPixelSize(a.b.f111250d);
            }
            return this.f61899a;
        }

        public static int u(int i10, int i11) {
            return i11 << (i10 * 8);
        }

        public static int v(int i10, int i11) {
            return u(2, i10) | u(1, i11) | u(0, i11 | i10);
        }

        public abstract boolean A(@o0 RecyclerView recyclerView, @o0 RecyclerView.e0 e0Var, @o0 RecyclerView.e0 e0Var2);

        /* JADX WARN: Multi-variable type inference failed */
        public void B(@o0 RecyclerView recyclerView, @o0 RecyclerView.e0 e0Var, int i10, @o0 RecyclerView.e0 e0Var2, int i11, int i12, int i13) {
            RecyclerView.LayoutManager layoutManagerM0 = recyclerView.M0();
            if (layoutManagerM0 instanceof j) {
                ((j) layoutManagerM0).e(e0Var.itemView, e0Var2.itemView, i12, i13);
                return;
            }
            if (layoutManagerM0.s()) {
                if (layoutManagerM0.d0(e0Var2.itemView) <= recyclerView.getPaddingLeft()) {
                    recyclerView.d2(i11);
                }
                if (layoutManagerM0.g0(e0Var2.itemView) >= recyclerView.getWidth() - recyclerView.getPaddingRight()) {
                    recyclerView.d2(i11);
                }
            }
            if (layoutManagerM0.t()) {
                if (layoutManagerM0.h0(e0Var2.itemView) <= recyclerView.getPaddingTop()) {
                    recyclerView.d2(i11);
                }
                if (layoutManagerM0.b0(e0Var2.itemView) >= recyclerView.getHeight() - recyclerView.getPaddingBottom()) {
                    recyclerView.d2(i11);
                }
            }
        }

        public void C(@q0 RecyclerView.e0 e0Var, int i10) {
            if (e0Var != null) {
                q.f61919a.getClass();
            }
        }

        public abstract void D(@o0 RecyclerView.e0 e0Var, int i10);

        public boolean a(@o0 RecyclerView recyclerView, @o0 RecyclerView.e0 e0Var, @o0 RecyclerView.e0 e0Var2) {
            return true;
        }

        @SuppressLint({"UnknownNullness"})
        public RecyclerView.e0 b(@o0 RecyclerView.e0 e0Var, @o0 List<RecyclerView.e0> list, int i10, int i11) {
            int bottom;
            int iAbs;
            int top;
            int iAbs2;
            int left;
            int iAbs3;
            int right;
            int iAbs4;
            int width = e0Var.itemView.getWidth() + i10;
            int height = e0Var.itemView.getHeight() + i11;
            int left2 = i10 - e0Var.itemView.getLeft();
            int top2 = i11 - e0Var.itemView.getTop();
            int size = list.size();
            RecyclerView.e0 e0Var2 = null;
            int i12 = -1;
            for (int i13 = 0; i13 < size; i13++) {
                RecyclerView.e0 e0Var3 = list.get(i13);
                if (left2 > 0 && (right = e0Var3.itemView.getRight() - width) < 0 && e0Var3.itemView.getRight() > e0Var.itemView.getRight() && (iAbs4 = Math.abs(right)) > i12) {
                    e0Var2 = e0Var3;
                    i12 = iAbs4;
                }
                if (left2 < 0 && (left = e0Var3.itemView.getLeft() - i10) > 0 && e0Var3.itemView.getLeft() < e0Var.itemView.getLeft() && (iAbs3 = Math.abs(left)) > i12) {
                    e0Var2 = e0Var3;
                    i12 = iAbs3;
                }
                if (top2 < 0 && (top = e0Var3.itemView.getTop() - i11) > 0 && e0Var3.itemView.getTop() < e0Var.itemView.getTop() && (iAbs2 = Math.abs(top)) > i12) {
                    e0Var2 = e0Var3;
                    i12 = iAbs2;
                }
                if (top2 > 0 && (bottom = e0Var3.itemView.getBottom() - height) < 0 && e0Var3.itemView.getBottom() > e0Var.itemView.getBottom() && (iAbs = Math.abs(bottom)) > i12) {
                    e0Var2 = e0Var3;
                    i12 = iAbs;
                }
            }
            return e0Var2;
        }

        public void c(@o0 RecyclerView recyclerView, @o0 RecyclerView.e0 e0Var) {
            q.f61919a.c(e0Var.itemView);
        }

        public int d(int i10, int i11) {
            int i12;
            int i13 = i10 & f61894d;
            if (i13 == 0) {
                return i10;
            }
            int i14 = i10 & (~i13);
            if (i11 == 0) {
                i12 = i13 >> 2;
            } else {
                int i15 = i13 >> 1;
                i14 |= (-3158065) & i15;
                i12 = (i15 & f61894d) >> 2;
            }
            return i14 | i12;
        }

        final int f(RecyclerView recyclerView, RecyclerView.e0 e0Var) {
            return d(l(recyclerView, e0Var), y1.e0(recyclerView));
        }

        public long g(@o0 RecyclerView recyclerView, int i10, float f10, float f11) {
            RecyclerView.m mVarI0 = recyclerView.I0();
            return mVarI0 == null ? i10 == 8 ? 200L : 250L : i10 == 8 ? mVarI0.getMoveDuration() : mVarI0.getRemoveDuration();
        }

        public int h() {
            return 0;
        }

        public float k(@o0 RecyclerView.e0 e0Var) {
            return 0.5f;
        }

        public abstract int l(@o0 RecyclerView recyclerView, @o0 RecyclerView.e0 e0Var);

        public float m(float f10) {
            return f10;
        }

        public float n(@o0 RecyclerView.e0 e0Var) {
            return 0.5f;
        }

        public float o(float f10) {
            return f10;
        }

        boolean p(RecyclerView recyclerView, RecyclerView.e0 e0Var) {
            return (f(recyclerView, e0Var) & o.W) != 0;
        }

        boolean q(RecyclerView recyclerView, RecyclerView.e0 e0Var) {
            return (f(recyclerView, e0Var) & o.V) != 0;
        }

        public int r(@o0 RecyclerView recyclerView, int i10, int i11, int i12, long j10) {
            int interpolation = (int) (f61896f.getInterpolation(j10 <= 2000 ? j10 / 2000.0f : 1.0f) * ((int) (f61897g.getInterpolation(Math.min(1.0f, (Math.abs(i11) * 1.0f) / i10)) * ((int) Math.signum(i11)) * j(recyclerView))));
            return interpolation == 0 ? i11 > 0 ? 1 : -1 : interpolation;
        }

        public boolean s() {
            return true;
        }

        public boolean t() {
            return true;
        }

        public void w(@o0 Canvas canvas, @o0 RecyclerView recyclerView, @o0 RecyclerView.e0 e0Var, float f10, float f11, int i10, boolean z10) {
            q.f61919a.b(canvas, recyclerView, e0Var.itemView, f10, f11, i10, z10);
        }

        public void x(@o0 Canvas canvas, @o0 RecyclerView recyclerView, @SuppressLint({"UnknownNullness"}) RecyclerView.e0 e0Var, float f10, float f11, int i10, boolean z10) {
            p pVar = q.f61919a;
            View view = e0Var.itemView;
            pVar.getClass();
        }

        void y(Canvas canvas, RecyclerView recyclerView, RecyclerView.e0 e0Var, List<h> list, int i10, float f10, float f11) {
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                h hVar = list.get(i11);
                hVar.e();
                int iSave = canvas.save();
                w(canvas, recyclerView, hVar.f61906e, hVar.f61911j, hVar.f61912k, hVar.f61907f, false);
                canvas.restoreToCount(iSave);
            }
            if (e0Var != null) {
                int iSave2 = canvas.save();
                w(canvas, recyclerView, e0Var, f10, f11, i10, true);
                canvas.restoreToCount(iSave2);
            }
        }

        void z(Canvas canvas, RecyclerView recyclerView, RecyclerView.e0 e0Var, List<h> list, int i10, float f10, float f11) {
            int size = list.size();
            boolean z10 = false;
            for (int i11 = 0; i11 < size; i11++) {
                h hVar = list.get(i11);
                int iSave = canvas.save();
                x(canvas, recyclerView, hVar.f61906e, hVar.f61911j, hVar.f61912k, hVar.f61907f, false);
                canvas.restoreToCount(iSave);
            }
            if (e0Var != null) {
                int iSave2 = canvas.save();
                x(canvas, recyclerView, e0Var, f10, f11, i10, true);
                canvas.restoreToCount(iSave2);
            }
            for (int i12 = size - 1; i12 >= 0; i12--) {
                h hVar2 = list.get(i12);
                boolean z11 = hVar2.f61914m;
                if (z11 && !hVar2.f61910i) {
                    list.remove(i12);
                } else if (!z11) {
                    z10 = true;
                }
            }
            if (z10) {
                recyclerView.invalidate();
            }
        }
    }

    /* JADX INFO: compiled from: ItemTouchHelper.java */
    private class g extends GestureDetector.SimpleOnGestureListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f61900a = true;

        g() {
        }

        void a() {
            this.f61900a = false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            View viewN;
            RecyclerView.e0 e0VarA0;
            if (!this.f61900a || (viewN = o.this.n(motionEvent)) == null || (e0VarA0 = o.this.f61874r.A0(viewN)) == null) {
                return;
            }
            o oVar = o.this;
            if (oVar.f61869m.p(oVar.f61874r, e0VarA0)) {
                int pointerId = motionEvent.getPointerId(0);
                int i10 = o.this.f61868l;
                if (pointerId == i10) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(i10);
                    float x10 = motionEvent.getX(iFindPointerIndex);
                    float y10 = motionEvent.getY(iFindPointerIndex);
                    o oVar2 = o.this;
                    oVar2.f61860d = x10;
                    oVar2.f61861e = y10;
                    oVar2.f61865i = 0.0f;
                    oVar2.f61864h = 0.0f;
                    oVar2.f61869m.getClass();
                    o.this.z(e0VarA0, 2);
                }
            }
        }
    }

    /* JADX INFO: compiled from: ItemTouchHelper.java */
    @m1
    static class h implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final float f61902a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final float f61903b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final float f61904c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final float f61905d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final RecyclerView.e0 f61906e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final int f61907f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @m1
        final ValueAnimator f61908g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final int f61909h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        boolean f61910i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        float f61911j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float f61912k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        boolean f61913l = false;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f61914m = false;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private float f61915n;

        /* JADX INFO: compiled from: ItemTouchHelper.java */
        class a implements ValueAnimator.AnimatorUpdateListener {
            a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                h.this.c(valueAnimator.getAnimatedFraction());
            }
        }

        h(RecyclerView.e0 e0Var, int i10, int i11, float f10, float f11, float f12, float f13) {
            this.f61907f = i11;
            this.f61909h = i10;
            this.f61906e = e0Var;
            this.f61902a = f10;
            this.f61903b = f11;
            this.f61904c = f12;
            this.f61905d = f13;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.f61908g = valueAnimatorOfFloat;
            valueAnimatorOfFloat.addUpdateListener(new a());
            valueAnimatorOfFloat.setTarget(e0Var.itemView);
            valueAnimatorOfFloat.addListener(this);
            c(0.0f);
        }

        public void a() {
            this.f61908g.cancel();
        }

        public void b(long j10) {
            this.f61908g.setDuration(j10);
        }

        public void c(float f10) {
            this.f61915n = f10;
        }

        public void d() {
            this.f61906e.setIsRecyclable(false);
            this.f61908g.start();
        }

        public void e() {
            float f10 = this.f61902a;
            float f11 = this.f61904c;
            if (f10 == f11) {
                this.f61911j = this.f61906e.itemView.getTranslationX();
            } else {
                this.f61911j = androidx.appcompat.graphics.drawable.d.a(f11, f10, this.f61915n, f10);
            }
            float f12 = this.f61903b;
            float f13 = this.f61905d;
            if (f12 == f13) {
                this.f61912k = this.f61906e.itemView.getTranslationY();
            } else {
                this.f61912k = androidx.appcompat.graphics.drawable.d.a(f13, f12, this.f61915n, f12);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            c(1.0f);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f61914m) {
                this.f61906e.setIsRecyclable(true);
            }
            this.f61914m = true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: compiled from: ItemTouchHelper.java */
    public static abstract class i extends f {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f61917i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f61918j;

        public i(int i10, int i11) {
            this.f61917i = i11;
            this.f61918j = i10;
        }

        public int E(@o0 RecyclerView recyclerView, @o0 RecyclerView.e0 e0Var) {
            return this.f61918j;
        }

        public int F(@o0 RecyclerView recyclerView, @o0 RecyclerView.e0 e0Var) {
            return this.f61917i;
        }

        public void G(int i10) {
            this.f61918j = i10;
        }

        public void H(int i10) {
            this.f61917i = i10;
        }

        @Override // androidx.recyclerview.widget.o.f
        public int l(@o0 RecyclerView recyclerView, @o0 RecyclerView.e0 e0Var) {
            return f.v(E(recyclerView, e0Var), F(recyclerView, e0Var));
        }
    }

    /* JADX INFO: compiled from: ItemTouchHelper.java */
    public interface j {
        void e(@o0 View view, @o0 View view2, int i10, int i11);
    }

    public o(@o0 f fVar) {
        this.f61869m = fVar;
    }

    private void A() {
        this.f61873q = ViewConfiguration.get(this.f61874r.getContext()).getScaledTouchSlop();
        this.f61874r.q(this);
        this.f61874r.t(this.B);
        this.f61874r.s(this);
        C();
    }

    private void C() {
        this.A = new g();
        this.f61882z = new androidx.core.view.e0(this.f61874r.getContext(), this.A, null);
    }

    private void E() {
        g gVar = this.A;
        if (gVar != null) {
            gVar.a();
            this.A = null;
        }
        if (this.f61882z != null) {
            this.f61882z = null;
        }
    }

    private int F(RecyclerView.e0 e0Var) {
        if (this.f61870n == 2) {
            return 0;
        }
        int iL = this.f61869m.l(this.f61874r, e0Var);
        int iD = (this.f61869m.d(iL, y1.e0(this.f61874r)) & V) >> 8;
        if (iD == 0) {
            return 0;
        }
        int i10 = (iL & V) >> 8;
        if (Math.abs(this.f61864h) > Math.abs(this.f61865i)) {
            int iH = h(e0Var, iD);
            if (iH > 0) {
                return (i10 & iH) == 0 ? f.e(iH, this.f61874r.getLayoutDirection()) : iH;
            }
            int iJ = j(e0Var, iD);
            if (iJ > 0) {
                return iJ;
            }
            return 0;
        }
        int iJ2 = j(e0Var, iD);
        if (iJ2 > 0) {
            return iJ2;
        }
        int iH2 = h(e0Var, iD);
        if (iH2 > 0) {
            return (i10 & iH2) == 0 ? f.e(iH2, this.f61874r.getLayoutDirection()) : iH2;
        }
        return 0;
    }

    private void f() {
    }

    private int h(RecyclerView.e0 e0Var, int i10) {
        if ((i10 & 12) == 0) {
            return 0;
        }
        int i11 = this.f61864h > 0.0f ? 8 : 4;
        VelocityTracker velocityTracker = this.f61876t;
        if (velocityTracker != null && this.f61868l > -1) {
            velocityTracker.computeCurrentVelocity(1000, this.f61869m.o(this.f61863g));
            float xVelocity = this.f61876t.getXVelocity(this.f61868l);
            float yVelocity = this.f61876t.getYVelocity(this.f61868l);
            int i12 = xVelocity > 0.0f ? 8 : 4;
            float fAbs = Math.abs(xVelocity);
            if ((i12 & i10) != 0 && i11 == i12 && fAbs >= this.f61869m.m(this.f61862f) && fAbs > Math.abs(yVelocity)) {
                return i12;
            }
        }
        float width = this.f61874r.getWidth();
        this.f61869m.getClass();
        float f10 = 0.5f * width;
        if ((i10 & i11) == 0 || Math.abs(this.f61864h) <= f10) {
            return 0;
        }
        return i11;
    }

    private int j(RecyclerView.e0 e0Var, int i10) {
        if ((i10 & 3) == 0) {
            return 0;
        }
        int i11 = this.f61865i > 0.0f ? 2 : 1;
        VelocityTracker velocityTracker = this.f61876t;
        if (velocityTracker != null && this.f61868l > -1) {
            velocityTracker.computeCurrentVelocity(1000, this.f61869m.o(this.f61863g));
            float xVelocity = this.f61876t.getXVelocity(this.f61868l);
            float yVelocity = this.f61876t.getYVelocity(this.f61868l);
            int i12 = yVelocity > 0.0f ? 2 : 1;
            float fAbs = Math.abs(yVelocity);
            if ((i12 & i10) != 0 && i12 == i11 && fAbs >= this.f61869m.m(this.f61862f) && fAbs > Math.abs(xVelocity)) {
                return i12;
            }
        }
        float height = this.f61874r.getHeight();
        this.f61869m.getClass();
        float f10 = 0.5f * height;
        if ((i10 & i11) == 0 || Math.abs(this.f61865i) <= f10) {
            return 0;
        }
        return i11;
    }

    private void k() {
        this.f61874r.P1(this);
        this.f61874r.S1(this.B);
        this.f61874r.R1(this);
        for (int size = this.f61872p.size() - 1; size >= 0; size--) {
            h hVar = this.f61872p.get(0);
            hVar.a();
            this.f61869m.c(this.f61874r, hVar.f61906e);
        }
        this.f61872p.clear();
        this.f61880x = null;
        this.f61881y = -1;
        w();
        E();
    }

    private List<RecyclerView.e0> o(RecyclerView.e0 e0Var) {
        RecyclerView.e0 e0Var2 = e0Var;
        List<RecyclerView.e0> list = this.f61877u;
        if (list == null) {
            this.f61877u = new ArrayList();
            this.f61878v = new ArrayList();
        } else {
            list.clear();
            this.f61878v.clear();
        }
        this.f61869m.getClass();
        int iRound = Math.round(this.f61866j + this.f61864h);
        int iRound2 = Math.round(this.f61867k + this.f61865i);
        int width = e0Var2.itemView.getWidth() + iRound;
        int height = e0Var2.itemView.getHeight() + iRound2;
        int i10 = (iRound + width) / 2;
        int i11 = (iRound2 + height) / 2;
        RecyclerView.LayoutManager layoutManagerM0 = this.f61874r.M0();
        int iV = layoutManagerM0.V();
        int i12 = 0;
        while (i12 < iV) {
            View viewU = layoutManagerM0.U(i12);
            if (viewU != e0Var2.itemView && viewU.getBottom() >= iRound2 && viewU.getTop() <= height && viewU.getRight() >= iRound && viewU.getLeft() <= width) {
                RecyclerView.e0 e0VarA0 = this.f61874r.A0(viewU);
                this.f61869m.getClass();
                int iAbs = Math.abs(i10 - ((viewU.getRight() + viewU.getLeft()) / 2));
                int iAbs2 = Math.abs(i11 - ((viewU.getBottom() + viewU.getTop()) / 2));
                int i13 = (iAbs2 * iAbs2) + (iAbs * iAbs);
                int size = this.f61877u.size();
                int i14 = 0;
                for (int i15 = 0; i15 < size && i13 > this.f61878v.get(i15).intValue(); i15++) {
                    i14++;
                }
                this.f61877u.add(i14, e0VarA0);
                this.f61878v.add(i14, Integer.valueOf(i13));
            }
            i12++;
            e0Var2 = e0Var;
        }
        return this.f61877u;
    }

    private RecyclerView.e0 p(MotionEvent motionEvent) {
        View viewN;
        RecyclerView.LayoutManager layoutManagerM0 = this.f61874r.M0();
        int i10 = this.f61868l;
        if (i10 == -1) {
            return null;
        }
        int iFindPointerIndex = motionEvent.findPointerIndex(i10);
        float x10 = motionEvent.getX(iFindPointerIndex) - this.f61860d;
        float y10 = motionEvent.getY(iFindPointerIndex) - this.f61861e;
        float fAbs = Math.abs(x10);
        float fAbs2 = Math.abs(y10);
        float f10 = this.f61873q;
        if (fAbs < f10 && fAbs2 < f10) {
            return null;
        }
        if (fAbs > fAbs2 && layoutManagerM0.s()) {
            return null;
        }
        if ((fAbs2 <= fAbs || !layoutManagerM0.t()) && (viewN = n(motionEvent)) != null) {
            return this.f61874r.A0(viewN);
        }
        return null;
    }

    private void q(float[] fArr) {
        if ((this.f61871o & 12) != 0) {
            fArr[0] = (this.f61866j + this.f61864h) - this.f61859c.itemView.getLeft();
        } else {
            fArr[0] = this.f61859c.itemView.getTranslationX();
        }
        if ((this.f61871o & 3) != 0) {
            fArr[1] = (this.f61867k + this.f61865i) - this.f61859c.itemView.getTop();
        } else {
            fArr[1] = this.f61859c.itemView.getTranslationY();
        }
    }

    private static boolean s(View view, float f10, float f11, float f12, float f13) {
        return f10 >= f12 && f10 <= f12 + ((float) view.getWidth()) && f11 >= f13 && f11 <= f13 + ((float) view.getHeight());
    }

    private void w() {
        VelocityTracker velocityTracker = this.f61876t;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f61876t = null;
        }
    }

    public void B(@o0 RecyclerView.e0 e0Var) {
        if (this.f61869m.p(this.f61874r, e0Var) && e0Var.itemView.getParent() == this.f61874r) {
            u();
            this.f61865i = 0.0f;
            this.f61864h = 0.0f;
            z(e0Var, 2);
        }
    }

    public void D(@o0 RecyclerView.e0 e0Var) {
        if (this.f61869m.q(this.f61874r, e0Var) && e0Var.itemView.getParent() == this.f61874r) {
            u();
            this.f61865i = 0.0f;
            this.f61864h = 0.0f;
            z(e0Var, 1);
        }
    }

    void G(MotionEvent motionEvent, int i10, int i11) {
        float x10 = motionEvent.getX(i11);
        float y10 = motionEvent.getY(i11);
        float f10 = x10 - this.f61860d;
        this.f61864h = f10;
        this.f61865i = y10 - this.f61861e;
        if ((i10 & 4) == 0) {
            this.f61864h = Math.max(0.0f, f10);
        }
        if ((i10 & 8) == 0) {
            this.f61864h = Math.min(0.0f, this.f61864h);
        }
        if ((i10 & 1) == 0) {
            this.f61865i = Math.max(0.0f, this.f61865i);
        }
        if ((i10 & 2) == 0) {
            this.f61865i = Math.min(0.0f, this.f61865i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void b(@o0 View view) {
        x(view);
        RecyclerView.e0 e0VarA0 = this.f61874r.A0(view);
        if (e0VarA0 == null) {
            return;
        }
        RecyclerView.e0 e0Var = this.f61859c;
        if (e0Var != null && e0VarA0 == e0Var) {
            z(null, 0);
            return;
        }
        l(e0VarA0, false);
        if (this.f61857a.remove(e0VarA0.itemView)) {
            this.f61869m.c(this.f61874r, e0VarA0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void d(@o0 View view) {
    }

    public void g(@q0 RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f61874r;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            k();
        }
        this.f61874r = recyclerView;
        if (recyclerView != null) {
            Resources resources = recyclerView.getResources();
            this.f61862f = resources.getDimension(a.b.f111252f);
            this.f61863g = resources.getDimension(a.b.f111251e);
            A();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    @SuppressLint({"UnknownNullness"})
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
        rect.setEmpty();
    }

    void i(int i10, MotionEvent motionEvent, int i11) {
        RecyclerView.e0 e0VarP;
        int iF;
        if (this.f61859c == null && i10 == 2 && this.f61870n != 2) {
            this.f61869m.getClass();
            if (this.f61874r.T0() == 1 || (e0VarP = p(motionEvent)) == null || (iF = (this.f61869m.f(this.f61874r, e0VarP) & V) >> 8) == 0) {
                return;
            }
            float x10 = motionEvent.getX(i11);
            float y10 = motionEvent.getY(i11);
            float f10 = x10 - this.f61860d;
            float f11 = y10 - this.f61861e;
            float fAbs = Math.abs(f10);
            float fAbs2 = Math.abs(f11);
            float f12 = this.f61873q;
            if (fAbs >= f12 || fAbs2 >= f12) {
                if (fAbs > fAbs2) {
                    if (f10 < 0.0f && (iF & 4) == 0) {
                        return;
                    }
                    if (f10 > 0.0f && (iF & 8) == 0) {
                        return;
                    }
                } else {
                    if (f11 < 0.0f && (iF & 1) == 0) {
                        return;
                    }
                    if (f11 > 0.0f && (iF & 2) == 0) {
                        return;
                    }
                }
                this.f61865i = 0.0f;
                this.f61864h = 0.0f;
                this.f61868l = motionEvent.getPointerId(0);
                z(e0VarP, 1);
            }
        }
    }

    void l(RecyclerView.e0 e0Var, boolean z10) {
        for (int size = this.f61872p.size() - 1; size >= 0; size--) {
            h hVar = this.f61872p.get(size);
            if (hVar.f61906e == e0Var) {
                hVar.f61913l |= z10;
                if (!hVar.f61914m) {
                    hVar.a();
                }
                this.f61872p.remove(size);
                return;
            }
        }
    }

    h m(MotionEvent motionEvent) {
        if (this.f61872p.isEmpty()) {
            return null;
        }
        View viewN = n(motionEvent);
        for (int size = this.f61872p.size() - 1; size >= 0; size--) {
            h hVar = this.f61872p.get(size);
            if (hVar.f61906e.itemView == viewN) {
                return hVar;
            }
        }
        return null;
    }

    View n(MotionEvent motionEvent) {
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        RecyclerView.e0 e0Var = this.f61859c;
        if (e0Var != null) {
            View view = e0Var.itemView;
            if (s(view, x10, y10, this.f61866j + this.f61864h, this.f61867k + this.f61865i)) {
                return view;
            }
        }
        for (int size = this.f61872p.size() - 1; size >= 0; size--) {
            h hVar = this.f61872p.get(size);
            View view2 = hVar.f61906e.itemView;
            if (s(view2, x10, y10, hVar.f61911j, hVar.f61912k)) {
                return view2;
            }
        }
        return this.f61874r.g0(x10, y10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    @SuppressLint({"UnknownNullness"})
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
        float f10;
        float f11;
        this.f61881y = -1;
        if (this.f61859c != null) {
            q(this.f61858b);
            float[] fArr = this.f61858b;
            float f12 = fArr[0];
            f11 = fArr[1];
            f10 = f12;
        } else {
            f10 = 0.0f;
            f11 = 0.0f;
        }
        this.f61869m.y(canvas, recyclerView, this.f61859c, this.f61872p, this.f61870n, f10, f11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onDrawOver(@o0 Canvas canvas, @o0 RecyclerView recyclerView, @o0 RecyclerView.a0 a0Var) {
        float f10;
        float f11;
        if (this.f61859c != null) {
            q(this.f61858b);
            float[] fArr = this.f61858b;
            float f12 = fArr[0];
            f11 = fArr[1];
            f10 = f12;
        } else {
            f10 = 0.0f;
            f11 = 0.0f;
        }
        this.f61869m.z(canvas, recyclerView, this.f61859c, this.f61872p, this.f61870n, f10, f11);
    }

    boolean r() {
        int size = this.f61872p.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!this.f61872p.get(i10).f61914m) {
                return true;
            }
        }
        return false;
    }

    void t(RecyclerView.e0 e0Var) {
        if (!this.f61874r.isLayoutRequested() && this.f61870n == 2) {
            this.f61869m.getClass();
            int i10 = (int) (this.f61866j + this.f61864h);
            int i11 = (int) (this.f61867k + this.f61865i);
            if (Math.abs(i11 - e0Var.itemView.getTop()) >= e0Var.itemView.getHeight() * 0.5f || Math.abs(i10 - e0Var.itemView.getLeft()) >= e0Var.itemView.getWidth() * 0.5f) {
                List<RecyclerView.e0> listO = o(e0Var);
                if (listO.size() == 0) {
                    return;
                }
                RecyclerView.e0 e0VarB = this.f61869m.b(e0Var, listO, i10, i11);
                if (e0VarB == null) {
                    this.f61877u.clear();
                    this.f61878v.clear();
                    return;
                }
                int absoluteAdapterPosition = e0VarB.getAbsoluteAdapterPosition();
                int absoluteAdapterPosition2 = e0Var.getAbsoluteAdapterPosition();
                if (this.f61869m.A(this.f61874r, e0Var, e0VarB)) {
                    this.f61869m.B(this.f61874r, e0Var, absoluteAdapterPosition2, e0VarB, absoluteAdapterPosition, i10, i11);
                }
            }
        }
    }

    void u() {
        VelocityTracker velocityTracker = this.f61876t;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.f61876t = VelocityTracker.obtain();
    }

    void v(h hVar, int i10) {
        this.f61874r.post(new d(hVar, i10));
    }

    void x(View view) {
        if (view == this.f61880x) {
            this.f61880x = null;
            if (this.f61879w != null) {
                this.f61874r.h2(null);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    boolean y() {
        int iR;
        int iR2;
        if (this.f61859c == null) {
            this.D = Long.MIN_VALUE;
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j10 = this.D;
        long j11 = j10 == Long.MIN_VALUE ? 0L : jCurrentTimeMillis - j10;
        RecyclerView.LayoutManager layoutManagerM0 = this.f61874r.M0();
        if (this.C == null) {
            this.C = new Rect();
        }
        layoutManagerM0.r(this.f61859c.itemView, this.C);
        if (layoutManagerM0.s()) {
            int i10 = (int) (this.f61866j + this.f61864h);
            int paddingLeft = (i10 - this.C.left) - this.f61874r.getPaddingLeft();
            float f10 = this.f61864h;
            iR = ((f10 >= 0.0f || paddingLeft >= 0) && (f10 <= 0.0f || (paddingLeft = ((this.f61859c.itemView.getWidth() + i10) + this.C.right) - (this.f61874r.getWidth() - this.f61874r.getPaddingRight())) <= 0)) ? 0 : paddingLeft;
        }
        if (layoutManagerM0.t()) {
            int i11 = (int) (this.f61867k + this.f61865i);
            iR2 = (i11 - this.C.top) - this.f61874r.getPaddingTop();
            float f11 = this.f61865i;
            if ((f11 >= 0.0f || iR2 >= 0) && (f11 <= 0.0f || (iR2 = ((this.f61859c.itemView.getHeight() + i11) + this.C.bottom) - (this.f61874r.getHeight() - this.f61874r.getPaddingBottom())) <= 0)) {
                iR2 = 0;
            }
        }
        if (iR != 0) {
            iR = this.f61869m.r(this.f61874r, this.f61859c.itemView.getWidth(), iR, this.f61874r.getWidth(), j11);
        }
        int i12 = iR;
        if (iR2 != 0) {
            iR2 = this.f61869m.r(this.f61874r, this.f61859c.itemView.getHeight(), iR2, this.f61874r.getHeight(), j11);
        }
        if (i12 == 0 && iR2 == 0) {
            this.D = Long.MIN_VALUE;
            return false;
        }
        if (this.D == Long.MIN_VALUE) {
            this.D = jCurrentTimeMillis;
        }
        this.f61874r.scrollBy(i12, iR2);
        return true;
    }

    void z(@q0 RecyclerView.e0 e0Var, int i10) {
        boolean z10;
        float fSignum;
        float fSignum2;
        if (e0Var == this.f61859c && i10 == this.f61870n) {
            return;
        }
        this.D = Long.MIN_VALUE;
        int i11 = this.f61870n;
        l(e0Var, true);
        this.f61870n = i10;
        if (i10 == 2) {
            if (e0Var == null) {
                throw new IllegalArgumentException("Must pass a ViewHolder when dragging");
            }
            this.f61880x = e0Var.itemView;
        }
        int i12 = (1 << ((i10 * 8) + 8)) - 1;
        RecyclerView.e0 e0Var2 = this.f61859c;
        boolean z11 = false;
        if (e0Var2 != null) {
            if (e0Var2.itemView.getParent() != null) {
                int iF = i11 == 2 ? 0 : F(e0Var2);
                w();
                int i13 = 4;
                if (iF == 1 || iF == 2) {
                    fSignum = 0.0f;
                    fSignum2 = Math.signum(this.f61865i) * this.f61874r.getHeight();
                } else if (iF == 4 || iF == 8 || iF == 16 || iF == 32) {
                    fSignum2 = 0.0f;
                    fSignum = Math.signum(this.f61864h) * this.f61874r.getWidth();
                } else {
                    fSignum = 0.0f;
                    fSignum2 = 0.0f;
                }
                if (i11 == 2) {
                    i13 = 8;
                } else if (iF > 0) {
                    i13 = 2;
                }
                q(this.f61858b);
                float[] fArr = this.f61858b;
                float f10 = fArr[0];
                float f11 = fArr[1];
                z10 = false;
                c cVar = new c(e0Var2, i13, i11, f10, f11, fSignum, fSignum2, iF, e0Var2);
                cVar.b(this.f61869m.g(this.f61874r, i13, fSignum - f10, fSignum2 - f11));
                this.f61872p.add(cVar);
                cVar.d();
                z11 = true;
            } else {
                z10 = false;
                x(e0Var2.itemView);
                this.f61869m.c(this.f61874r, e0Var2);
                z11 = false;
            }
            this.f61859c = null;
        } else {
            z10 = false;
        }
        if (e0Var != null) {
            this.f61871o = (this.f61869m.f(this.f61874r, e0Var) & i12) >> (this.f61870n * 8);
            this.f61866j = e0Var.itemView.getLeft();
            this.f61867k = e0Var.itemView.getTop();
            this.f61859c = e0Var;
            if (i10 == 2) {
                e0Var.itemView.performHapticFeedback(z10 ? 1 : 0);
            }
        }
        ViewParent parent = this.f61874r.getParent();
        if (parent != null) {
            if (this.f61859c != null) {
                z10 = true;
            }
            parent.requestDisallowInterceptTouchEvent(z10);
        }
        if (!z11) {
            this.f61874r.M0().S1();
        }
        this.f61869m.C(this.f61859c, this.f61870n);
        this.f61874r.invalidate();
    }
}