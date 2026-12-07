package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeConverter;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.Transition;
import androidx.transition.p;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class ChangeBounds extends Transition {
    private boolean F2;
    private static final String K2 = "android:changeBounds:windowY";
    private static final String J2 = "android:changeBounds:windowX";
    private static final String I2 = "android:changeBounds:parent";
    private static final String H2 = "android:changeBounds:clip";
    private static final String G2 = "android:changeBounds:bounds";
    private static final String[] L2 = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};
    private static final Property<i, PointF> M2 = new a(PointF.class, "topLeft");
    private static final Property<i, PointF> N2 = new b(PointF.class, "bottomRight");
    private static final Property<View, PointF> O2 = new c(PointF.class, "bottomRight");
    private static final Property<View, PointF> P2 = new d(PointF.class, "topLeft");
    private static final Property<View, PointF> Q2 = new e(PointF.class, "position");
    private static final q R2 = new q();

    class a extends Property<i, PointF> {
        a(Class cls, String str) {
            super(cls, str);
        }

        public PointF a(i iVar) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(i iVar, PointF pointF) {
            iVar.c(pointF);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ PointF get(i iVar) {
            return null;
        }
    }

    class b extends Property<i, PointF> {
        b(Class cls, String str) {
            super(cls, str);
        }

        public PointF a(i iVar) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(i iVar, PointF pointF) {
            iVar.a(pointF);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ PointF get(i iVar) {
            return null;
        }
    }

    class c extends Property<View, PointF> {
        c(Class cls, String str) {
            super(cls, str);
        }

        public PointF a(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            l0.e(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ PointF get(View view) {
            return null;
        }
    }

    class d extends Property<View, PointF> {
        d(Class cls, String str) {
            super(cls, str);
        }

        public PointF a(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            l0.e(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ PointF get(View view) {
            return null;
        }
    }

    class e extends Property<View, PointF> {
        e(Class cls, String str) {
            super(cls, str);
        }

        public PointF a(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            int iRound = Math.round(pointF.x);
            int iRound2 = Math.round(pointF.y);
            l0.e(view, iRound, iRound2, view.getWidth() + iRound, view.getHeight() + iRound2);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ PointF get(View view) {
            return null;
        }
    }

    class f extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f63407a;
        private final i mViewBounds;

        f(i iVar) {
            this.f63407a = iVar;
            this.mViewBounds = iVar;
        }
    }

    private static class g extends AnimatorListenerAdapter implements Transition.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f63409a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Rect f63410b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f63411c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Rect f63412d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f63413e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f63414f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f63415g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final int f63416h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final int f63417i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final int f63418j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final int f63419k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final int f63420l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final int f63421m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f63422n;

        g(View view, Rect rect, boolean z10, Rect rect2, boolean z11, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            this.f63409a = view;
            this.f63410b = rect;
            this.f63411c = z10;
            this.f63412d = rect2;
            this.f63413e = z11;
            this.f63414f = i10;
            this.f63415g = i11;
            this.f63416h = i12;
            this.f63417i = i13;
            this.f63418j = i14;
            this.f63419k = i15;
            this.f63420l = i16;
            this.f63421m = i17;
        }

        @Override // androidx.transition.Transition.j
        public void b(Transition transition) {
            Rect rect = (Rect) this.f63409a.getTag(p.a.f63660f);
            this.f63409a.setTag(p.a.f63660f, null);
            this.f63409a.setClipBounds(rect);
        }

        @Override // androidx.transition.Transition.j
        public void k(Transition transition) {
        }

        @Override // androidx.transition.Transition.j
        public void l(Transition transition) {
            this.f63409a.setTag(p.a.f63660f, this.f63409a.getClipBounds());
            this.f63409a.setClipBounds(this.f63413e ? null : this.f63412d);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            onAnimationEnd(animator, false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            onAnimationStart(animator, false);
        }

        @Override // androidx.transition.Transition.j
        public void p(Transition transition) {
        }

        @Override // androidx.transition.Transition.j
        public void r(Transition transition) {
            this.f63422n = true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z10) {
            if (this.f63422n) {
                return;
            }
            Rect rect = null;
            if (z10) {
                if (!this.f63411c) {
                    rect = this.f63410b;
                }
            } else if (!this.f63413e) {
                rect = this.f63412d;
            }
            this.f63409a.setClipBounds(rect);
            if (z10) {
                l0.e(this.f63409a, this.f63414f, this.f63415g, this.f63416h, this.f63417i);
            } else {
                l0.e(this.f63409a, this.f63418j, this.f63419k, this.f63420l, this.f63421m);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z10) {
            int iMax = Math.max(this.f63416h - this.f63414f, this.f63420l - this.f63418j);
            int iMax2 = Math.max(this.f63417i - this.f63415g, this.f63421m - this.f63419k);
            int i10 = z10 ? this.f63418j : this.f63414f;
            int i11 = z10 ? this.f63419k : this.f63415g;
            l0.e(this.f63409a, i10, i11, iMax + i10, iMax2 + i11);
            this.f63409a.setClipBounds(z10 ? this.f63412d : this.f63410b);
        }
    }

    private static class h extends b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f63423a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final ViewGroup f63424b;

        h(ViewGroup viewGroup) {
            this.f63424b = viewGroup;
        }

        @Override // androidx.transition.b0, androidx.transition.Transition.j
        public void b(Transition transition) {
            k0.c(this.f63424b, true);
        }

        @Override // androidx.transition.b0, androidx.transition.Transition.j
        public void l(Transition transition) {
            k0.c(this.f63424b, false);
        }

        @Override // androidx.transition.b0, androidx.transition.Transition.j
        public void p(Transition transition) {
            if (!this.f63423a) {
                k0.c(this.f63424b, false);
            }
            transition.u0(this);
        }

        @Override // androidx.transition.b0, androidx.transition.Transition.j
        public void r(Transition transition) {
            k0.c(this.f63424b, false);
            this.f63423a = true;
        }
    }

    private static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f63425a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f63426b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f63427c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f63428d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final View f63429e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f63430f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f63431g;

        i(View view) {
            this.f63429e = view;
        }

        private void b() {
            l0.e(this.f63429e, this.f63425a, this.f63426b, this.f63427c, this.f63428d);
            this.f63430f = 0;
            this.f63431g = 0;
        }

        void a(PointF pointF) {
            this.f63427c = Math.round(pointF.x);
            this.f63428d = Math.round(pointF.y);
            int i10 = this.f63431g + 1;
            this.f63431g = i10;
            if (this.f63430f == i10) {
                b();
            }
        }

        void c(PointF pointF) {
            this.f63425a = Math.round(pointF.x);
            this.f63426b = Math.round(pointF.y);
            int i10 = this.f63430f + 1;
            this.f63430f = i10;
            if (i10 == this.f63431g) {
                b();
            }
        }
    }

    public ChangeBounds() {
        this.F2 = false;
    }

    private void O0(g0 g0Var) {
        View view = g0Var.f63595b;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        g0Var.f63594a.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        g0Var.f63594a.put("android:changeBounds:parent", g0Var.f63595b.getParent());
        if (this.F2) {
            g0Var.f63594a.put("android:changeBounds:clip", view.getClipBounds());
        }
    }

    public boolean P0() {
        return this.F2;
    }

    public void Q0(boolean z10) {
        this.F2 = z10;
    }

    @Override // androidx.transition.Transition
    public String[] b0() {
        return L2;
    }

    @Override // androidx.transition.Transition
    public void l(g0 g0Var) {
        O0(g0Var);
    }

    @Override // androidx.transition.Transition
    public void o(g0 g0Var) {
        Rect rect;
        O0(g0Var);
        if (!this.F2 || (rect = (Rect) g0Var.f63595b.getTag(p.a.f63660f)) == null) {
            return;
        }
        g0Var.f63594a.put("android:changeBounds:clip", rect);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.transition.Transition
    public Animator s(ViewGroup viewGroup, g0 g0Var, g0 g0Var2) {
        int i10;
        int i11;
        int i12;
        int i13;
        ObjectAnimator objectAnimatorOfObject;
        int i14;
        Rect rect;
        ObjectAnimator objectAnimatorOfObject2;
        Animator animatorC;
        if (g0Var == null || g0Var2 == null) {
            return null;
        }
        Map<String, Object> map = g0Var.f63594a;
        Map<String, Object> map2 = g0Var2.f63594a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view = g0Var2.f63595b;
        Rect rect2 = (Rect) g0Var.f63594a.get("android:changeBounds:bounds");
        Rect rect3 = (Rect) g0Var2.f63594a.get("android:changeBounds:bounds");
        int i15 = rect2.left;
        int i16 = rect3.left;
        int i17 = rect2.top;
        int i18 = rect3.top;
        int i19 = rect2.right;
        int i20 = rect3.right;
        int i21 = rect2.bottom;
        int i22 = rect3.bottom;
        int i23 = i19 - i15;
        int i24 = i21 - i17;
        int i25 = i20 - i16;
        int i26 = i22 - i18;
        Rect rect4 = (Rect) g0Var.f63594a.get("android:changeBounds:clip");
        Rect rect5 = (Rect) g0Var2.f63594a.get("android:changeBounds:clip");
        if ((i23 == 0 || i24 == 0) && (i25 == 0 || i26 == 0)) {
            i10 = 0;
        } else {
            i10 = (i15 == i16 && i17 == i18) ? 0 : 1;
            if (i19 != i20 || i21 != i22) {
                i10++;
            }
        }
        if ((rect4 != null && !rect4.equals(rect5)) || (rect4 == null && rect5 != null)) {
            i10++;
        }
        if (i10 <= 0) {
            return null;
        }
        if (this.F2) {
            l0.e(view, i15, i17, Math.max(i23, i25) + i15, i17 + Math.max(i24, i26));
            if (i15 == i16 && i17 == i18) {
                i11 = i21;
                i12 = i22;
                i13 = i16;
                objectAnimatorOfObject = null;
            } else {
                i11 = i21;
                i12 = i22;
                i13 = i16;
                objectAnimatorOfObject = ObjectAnimator.ofObject(view, (Property<View, V>) Q2, (TypeConverter) null, R().a(i15, i17, i16, i18));
            }
            boolean z10 = rect4 == null;
            if (z10) {
                i14 = 0;
                rect = new Rect(0, 0, i23, i24);
            } else {
                i14 = 0;
                rect = rect4;
            }
            boolean z11 = rect5 == null ? 1 : i14;
            Rect rect6 = z11 != 0 ? new Rect(i14, i14, i25, i26) : rect5;
            if (rect.equals(rect6)) {
                objectAnimatorOfObject2 = null;
            } else {
                view.setClipBounds(rect);
                objectAnimatorOfObject2 = ObjectAnimator.ofObject(view, "clipBounds", R2, rect, rect6);
                g gVar = new g(view, rect, z10, rect6, z11, i15, i17, i19, i11, i13, i18, i20, i12);
                objectAnimatorOfObject2.addListener(gVar);
                c(gVar);
            }
            animatorC = f0.c(objectAnimatorOfObject, objectAnimatorOfObject2);
        } else {
            l0.e(view, i15, i17, i19, i21);
            if (i10 != 2) {
                animatorC = (i15 == i16 && i17 == i18) ? ObjectAnimator.ofObject(view, (Property<View, V>) O2, (TypeConverter) null, R().a(i19, i21, i20, i22)) : ObjectAnimator.ofObject(view, (Property<View, V>) P2, (TypeConverter) null, R().a(i15, i17, i16, i18));
            } else if (i23 == i25 && i24 == i26) {
                animatorC = ObjectAnimator.ofObject(view, (Property<View, V>) Q2, (TypeConverter) null, R().a(i15, i17, i16, i18));
            } else {
                i iVar = new i(view);
                ObjectAnimator objectAnimatorOfObject3 = ObjectAnimator.ofObject(iVar, (Property<i, V>) M2, (TypeConverter) null, R().a(i15, i17, i16, i18));
                ObjectAnimator objectAnimatorOfObject4 = ObjectAnimator.ofObject(iVar, (Property<i, V>) N2, (TypeConverter) null, R().a(i19, i21, i20, i22));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorOfObject3, objectAnimatorOfObject4);
                animatorSet.addListener(new f(iVar));
                animatorC = animatorSet;
            }
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            k0.c(viewGroup4, true);
            T().c(new h(viewGroup4));
        }
        return animatorC;
    }

    public ChangeBounds(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.F2 = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t.f63683d);
        boolean zE = androidx.core.content.res.n.e(typedArrayObtainStyledAttributes, (XmlResourceParser) attributeSet, "resizeClip", 0, false);
        typedArrayObtainStyledAttributes.recycle();
        Q0(zE);
    }
}