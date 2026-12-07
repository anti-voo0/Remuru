package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.c1;
import androidx.core.view.y1;
import androidx.transition.Transition;
import androidx.transition.p;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Visibility extends Transition {
    public static final int J2 = 1;
    public static final int K2 = 2;
    private int F2;
    private static final String I2 = "android:visibility:screenLocation";
    private static final String H2 = "android:visibility:parent";
    static final String G2 = "android:visibility:visibility";
    private static final String[] L2 = {"android:visibility:visibility", "android:visibility:parent"};

    private static class a extends AnimatorListenerAdapter implements Transition.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f63533a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f63534b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ViewGroup f63535c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f63536d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f63537e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f63538f = false;

        a(View view, int i10, boolean z10) {
            this.f63533a = view;
            this.f63534b = i10;
            this.f63535c = (ViewGroup) view.getParent();
            this.f63536d = z10;
            c(true);
        }

        private void a() {
            if (!this.f63538f) {
                l0.g(this.f63533a, this.f63534b);
                ViewGroup viewGroup = this.f63535c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            c(false);
        }

        private void c(boolean z10) {
            ViewGroup viewGroup;
            if (!this.f63536d || this.f63537e == z10 || (viewGroup = this.f63535c) == null) {
                return;
            }
            this.f63537e = z10;
            k0.c(viewGroup, z10);
        }

        @Override // androidx.transition.Transition.j
        public void b(Transition transition) {
            c(true);
            if (this.f63538f) {
                return;
            }
            l0.g(this.f63533a, 0);
        }

        @Override // androidx.transition.Transition.j
        public void k(Transition transition) {
        }

        @Override // androidx.transition.Transition.j
        public void l(Transition transition) {
            c(false);
            if (this.f63538f) {
                return;
            }
            l0.g(this.f63533a, this.f63534b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f63538f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        @Override // androidx.transition.Transition.j
        public void p(Transition transition) {
            transition.u0(this);
        }

        @Override // androidx.transition.Transition.j
        public void r(Transition transition) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z10) {
            if (z10) {
                return;
            }
            a();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z10) {
            if (z10) {
                l0.g(this.f63533a, 0);
                ViewGroup viewGroup = this.f63535c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        }
    }

    @SuppressLint({"UniqueConstants"})
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    private class c extends AnimatorListenerAdapter implements Transition.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ViewGroup f63539a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final View f63540b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final View f63541c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f63542d = true;

        c(ViewGroup viewGroup, View view, View view2) {
            this.f63539a = viewGroup;
            this.f63540b = view;
            this.f63541c = view2;
        }

        private void a() {
            this.f63541c.setTag(p.a.f63659e, null);
            this.f63539a.getOverlay().remove(this.f63540b);
            this.f63542d = false;
        }

        @Override // androidx.transition.Transition.j
        public void b(Transition transition) {
        }

        @Override // androidx.transition.Transition.j
        public void k(Transition transition) {
        }

        @Override // androidx.transition.Transition.j
        public void l(Transition transition) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            this.f63539a.getOverlay().remove(this.f63540b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            if (this.f63540b.getParent() == null) {
                y1.g(this.f63539a, this.f63540b);
            } else {
                Visibility.this.cancel();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z10) {
            if (z10) {
                this.f63541c.setTag(p.a.f63659e, this.f63540b);
                y1.g(this.f63539a, this.f63540b);
                this.f63542d = true;
            }
        }

        @Override // androidx.transition.Transition.j
        public void p(Transition transition) {
            transition.u0(this);
        }

        @Override // androidx.transition.Transition.j
        public void r(Transition transition) {
            if (this.f63542d) {
                a();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z10) {
            if (z10) {
                return;
            }
            a();
        }
    }

    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f63544a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f63545b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f63546c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f63547d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        ViewGroup f63548e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        ViewGroup f63549f;

        d() {
        }
    }

    public Visibility() {
        this.F2 = 3;
    }

    private void O0(g0 g0Var) {
        g0Var.f63594a.put("android:visibility:visibility", Integer.valueOf(g0Var.f63595b.getVisibility()));
        g0Var.f63594a.put("android:visibility:parent", g0Var.f63595b.getParent());
        int[] iArr = new int[2];
        g0Var.f63595b.getLocationOnScreen(iArr);
        g0Var.f63594a.put("android:visibility:screenLocation", iArr);
    }

    private d Q0(g0 g0Var, g0 g0Var2) {
        d dVar = new d();
        dVar.f63544a = false;
        dVar.f63545b = false;
        if (g0Var == null || !g0Var.f63594a.containsKey("android:visibility:visibility")) {
            dVar.f63546c = -1;
            dVar.f63548e = null;
        } else {
            dVar.f63546c = ((Integer) g0Var.f63594a.get("android:visibility:visibility")).intValue();
            dVar.f63548e = (ViewGroup) g0Var.f63594a.get("android:visibility:parent");
        }
        if (g0Var2 == null || !g0Var2.f63594a.containsKey("android:visibility:visibility")) {
            dVar.f63547d = -1;
            dVar.f63549f = null;
        } else {
            dVar.f63547d = ((Integer) g0Var2.f63594a.get("android:visibility:visibility")).intValue();
            dVar.f63549f = (ViewGroup) g0Var2.f63594a.get("android:visibility:parent");
        }
        if (g0Var != null && g0Var2 != null) {
            int i10 = dVar.f63546c;
            int i11 = dVar.f63547d;
            if (i10 != i11 || dVar.f63548e != dVar.f63549f) {
                if (i10 != i11) {
                    if (i10 == 0) {
                        dVar.f63545b = false;
                        dVar.f63544a = true;
                        return dVar;
                    }
                    if (i11 == 0) {
                        dVar.f63545b = true;
                        dVar.f63544a = true;
                        return dVar;
                    }
                } else {
                    if (dVar.f63549f == null) {
                        dVar.f63545b = false;
                        dVar.f63544a = true;
                        return dVar;
                    }
                    if (dVar.f63548e == null) {
                        dVar.f63545b = true;
                        dVar.f63544a = true;
                        return dVar;
                    }
                }
            }
        } else {
            if (g0Var == null && dVar.f63547d == 0) {
                dVar.f63545b = true;
                dVar.f63544a = true;
                return dVar;
            }
            if (g0Var2 == null && dVar.f63546c == 0) {
                dVar.f63545b = false;
                dVar.f63544a = true;
            }
        }
        return dVar;
    }

    public int P0() {
        return this.F2;
    }

    public boolean R0(g0 g0Var) {
        if (g0Var == null) {
            return false;
        }
        return ((Integer) g0Var.f63594a.get("android:visibility:visibility")).intValue() == 0 && ((View) g0Var.f63594a.get("android:visibility:parent")) != null;
    }

    public Animator S0(ViewGroup viewGroup, View view, g0 g0Var, g0 g0Var2) {
        return null;
    }

    public Animator T0(ViewGroup viewGroup, g0 g0Var, int i10, g0 g0Var2, int i11) {
        if ((this.F2 & 1) != 1 || g0Var2 == null) {
            return null;
        }
        if (g0Var == null) {
            View view = (View) g0Var2.f63595b.getParent();
            if (Q0(P(view, false), c0(view, false)).f63544a) {
                return null;
            }
        }
        return S0(viewGroup, g0Var2.f63595b, g0Var, g0Var2);
    }

    public Animator U0(ViewGroup viewGroup, View view, g0 g0Var, g0 g0Var2) {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006b A[PHI: r2
      0x006b: PHI (r2v3 android.view.View) = 
      (r2v2 android.view.View)
      (r2v2 android.view.View)
      (r2v2 android.view.View)
      (r2v2 android.view.View)
      (r2v2 android.view.View)
      (r2v2 android.view.View)
      (r2v6 android.view.View)
     binds: [B:26:0x0040, B:31:0x004f, B:37:0x0078, B:39:0x007b, B:41:0x0081, B:43:0x0085, B:34:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Animator V0(ViewGroup viewGroup, g0 g0Var, int i10, g0 g0Var2, int i11) {
        View view;
        boolean z10;
        View view2;
        boolean z11;
        if ((this.F2 & 2) == 2 && g0Var != null) {
            View view3 = g0Var.f63595b;
            View viewA = g0Var2 != null ? g0Var2.f63595b : null;
            View view4 = (View) view3.getTag(p.a.f63659e);
            if (view4 != null) {
                view2 = null;
                z11 = true;
            } else if (viewA == null || viewA.getParent() == null) {
                if (viewA != null) {
                    view = null;
                    z10 = false;
                } else {
                    viewA = null;
                    view = null;
                    z10 = true;
                }
                if (z10) {
                    if (view3.getParent() != null) {
                        if (view3.getParent() instanceof View) {
                            View view5 = (View) view3.getParent();
                            if (Q0(c0(view5, true), P(view5, true)).f63544a) {
                                int id2 = view5.getId();
                                if (view5.getParent() != null || id2 == -1 || viewGroup.findViewById(id2) == null || !this.f63497w) {
                                }
                            } else {
                                viewA = f0.a(viewGroup, view3, view5);
                            }
                        }
                        View view6 = view;
                        view4 = viewA;
                        view2 = view6;
                        z11 = false;
                    }
                    view2 = view;
                    z11 = false;
                    view4 = view3;
                } else {
                    View view62 = view;
                    view4 = viewA;
                    view2 = view62;
                    z11 = false;
                }
            } else {
                if (i11 == 4 || view3 == viewA) {
                    view = viewA;
                    z10 = false;
                    viewA = null;
                }
                if (z10) {
                }
            }
            if (view4 != null) {
                if (!z11) {
                    int[] iArr = (int[]) g0Var.f63594a.get("android:visibility:screenLocation");
                    int i12 = iArr[0];
                    int i13 = iArr[1];
                    int[] iArr2 = new int[2];
                    viewGroup.getLocationOnScreen(iArr2);
                    view4.offsetLeftAndRight((i12 - iArr2[0]) - view4.getLeft());
                    view4.offsetTopAndBottom((i13 - iArr2[1]) - view4.getTop());
                    y1.g(viewGroup, view4);
                }
                Animator animatorU0 = U0(viewGroup, view4, g0Var, g0Var2);
                if (!z11) {
                    if (animatorU0 == null) {
                        viewGroup.getOverlay().remove(view4);
                        return animatorU0;
                    }
                    view3.setTag(p.a.f63659e, view4);
                    c cVar = new c(viewGroup, view4, view3);
                    animatorU0.addListener(cVar);
                    animatorU0.addPauseListener(cVar);
                    T().c(cVar);
                }
                return animatorU0;
            }
            if (view2 != null) {
                int visibility = view2.getVisibility();
                l0.g(view2, 0);
                Animator animatorU02 = U0(viewGroup, view2, g0Var, g0Var2);
                if (animatorU02 == null) {
                    l0.g(view2, visibility);
                    return animatorU02;
                }
                a aVar = new a(view2, i11, true);
                animatorU02.addListener(aVar);
                T().c(aVar);
                return animatorU02;
            }
        }
        return null;
    }

    public void X0(int i10) {
        if ((i10 & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.F2 = i10;
    }

    @Override // androidx.transition.Transition
    public String[] b0() {
        return L2;
    }

    @Override // androidx.transition.Transition
    public boolean f0(g0 g0Var, g0 g0Var2) {
        if (g0Var == null && g0Var2 == null) {
            return false;
        }
        if (g0Var != null && g0Var2 != null && g0Var2.f63594a.containsKey("android:visibility:visibility") != g0Var.f63594a.containsKey("android:visibility:visibility")) {
            return false;
        }
        d dVarQ0 = Q0(g0Var, g0Var2);
        return dVarQ0.f63544a && (dVarQ0.f63546c == 0 || dVarQ0.f63547d == 0);
    }

    @Override // androidx.transition.Transition
    public void l(g0 g0Var) {
        O0(g0Var);
    }

    @Override // androidx.transition.Transition
    public void o(g0 g0Var) {
        O0(g0Var);
    }

    @Override // androidx.transition.Transition
    public Animator s(ViewGroup viewGroup, g0 g0Var, g0 g0Var2) {
        d dVarQ0 = Q0(g0Var, g0Var2);
        if (!dVarQ0.f63544a) {
            return null;
        }
        if (dVarQ0.f63548e == null && dVarQ0.f63549f == null) {
            return null;
        }
        return dVarQ0.f63545b ? T0(viewGroup, g0Var, dVarQ0.f63546c, g0Var2, dVarQ0.f63547d) : V0(viewGroup, g0Var, dVarQ0.f63546c, g0Var2, dVarQ0.f63547d);
    }

    public Visibility(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.F2 = 3;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t.f63684e);
        int iK = androidx.core.content.res.n.k(typedArrayObtainStyledAttributes, (XmlResourceParser) attributeSet, "transitionVisibilityMode", 0, 0);
        typedArrayObtainStyledAttributes.recycle();
        if (iK != 0) {
            X0(iK);
        }
    }
}