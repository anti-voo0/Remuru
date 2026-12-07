package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TypeConverter;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.y1;
import androidx.transition.p;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes3.dex */
public class ChangeTransform extends Transition {
    boolean F2;
    private boolean G2;
    private Matrix H2;
    private static final String N2 = "android:changeTransform:intermediateMatrix";
    private static final String M2 = "android:changeTransform:intermediateParentMatrix";
    private static final String L2 = "android:changeTransform:parentMatrix";
    private static final String K2 = "android:changeTransform:parent";
    private static final String J2 = "android:changeTransform:transforms";
    private static final String I2 = "android:changeTransform:matrix";
    private static final String[] O2 = {"android:changeTransform:matrix", "android:changeTransform:transforms", "android:changeTransform:parentMatrix"};
    private static final Property<e, float[]> P2 = new a(float[].class, "nonTranslations");
    private static final Property<e, PointF> Q2 = new b(PointF.class, "translations");
    private static final boolean R2 = true;

    class a extends Property<e, float[]> {
        a(Class cls, String str) {
            super(cls, str);
        }

        public float[] a(e eVar) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(e eVar, float[] fArr) {
            eVar.d(fArr);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ float[] get(e eVar) {
            return null;
        }
    }

    class b extends Property<e, PointF> {
        b(Class cls, String str) {
            super(cls, str);
        }

        public PointF a(e eVar) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(e eVar, PointF pointF) {
            eVar.c(pointF);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ PointF get(e eVar) {
            return null;
        }
    }

    private static class c extends b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private View f63440a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private androidx.transition.f f63441b;

        c(View view, androidx.transition.f fVar) {
            this.f63440a = view;
            this.f63441b = fVar;
        }

        @Override // androidx.transition.b0, androidx.transition.Transition.j
        public void b(Transition transition) {
            this.f63441b.setVisibility(0);
        }

        @Override // androidx.transition.b0, androidx.transition.Transition.j
        public void l(Transition transition) {
            this.f63441b.setVisibility(4);
        }

        @Override // androidx.transition.b0, androidx.transition.Transition.j
        public void p(Transition transition) {
            transition.u0(this);
            j.b(this.f63440a);
            this.f63440a.setTag(p.a.f63667m, null);
            this.f63440a.setTag(p.a.f63657c, null);
        }
    }

    private static class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f63442a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Matrix f63443b = new Matrix();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f63444c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f63445d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final View f63446e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final f f63447f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final e f63448g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final Matrix f63449h;

        d(View view, f fVar, e eVar, Matrix matrix, boolean z10, boolean z11) {
            this.f63444c = z10;
            this.f63445d = z11;
            this.f63446e = view;
            this.f63447f = fVar;
            this.f63448g = eVar;
            this.f63449h = matrix;
        }

        private void a(Matrix matrix) {
            this.f63443b.set(matrix);
            this.f63446e.setTag(p.a.f63667m, this.f63443b);
            this.f63447f.a(this.f63446e);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f63442a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f63442a) {
                if (this.f63444c && this.f63445d) {
                    a(this.f63449h);
                } else {
                    this.f63446e.setTag(p.a.f63667m, null);
                    this.f63446e.setTag(p.a.f63657c, null);
                }
            }
            l0.d(this.f63446e, null);
            this.f63447f.a(this.f63446e);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            a(this.f63448g.a());
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            ChangeTransform.U0(this.f63446e);
        }
    }

    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Matrix f63450a = new Matrix();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final View f63451b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float[] f63452c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f63453d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f63454e;

        e(View view, float[] fArr) {
            this.f63451b = view;
            float[] fArr2 = (float[]) fArr.clone();
            this.f63452c = fArr2;
            this.f63453d = fArr2[2];
            this.f63454e = fArr2[5];
            b();
        }

        private void b() {
            float[] fArr = this.f63452c;
            fArr[2] = this.f63453d;
            fArr[5] = this.f63454e;
            this.f63450a.setValues(fArr);
            l0.d(this.f63451b, this.f63450a);
        }

        Matrix a() {
            return this.f63450a;
        }

        void c(PointF pointF) {
            this.f63453d = pointF.x;
            this.f63454e = pointF.y;
            b();
        }

        void d(float[] fArr) {
            System.arraycopy(fArr, 0, this.f63452c, 0, fArr.length);
            b();
        }
    }

    private static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final float f63455a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final float f63456b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final float f63457c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final float f63458d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final float f63459e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final float f63460f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final float f63461g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final float f63462h;

        f(View view) {
            this.f63455a = view.getTranslationX();
            this.f63456b = view.getTranslationY();
            this.f63457c = y1.F0(view);
            this.f63458d = view.getScaleX();
            this.f63459e = view.getScaleY();
            this.f63460f = view.getRotationX();
            this.f63461g = view.getRotationY();
            this.f63462h = view.getRotation();
        }

        public void a(View view) {
            ChangeTransform.Z0(view, this.f63455a, this.f63456b, this.f63457c, this.f63458d, this.f63459e, this.f63460f, this.f63461g, this.f63462h);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return fVar.f63455a == this.f63455a && fVar.f63456b == this.f63456b && fVar.f63457c == this.f63457c && fVar.f63458d == this.f63458d && fVar.f63459e == this.f63459e && fVar.f63460f == this.f63460f && fVar.f63461g == this.f63461g && fVar.f63462h == this.f63462h;
        }

        public int hashCode() {
            float f10 = this.f63455a;
            int iFloatToIntBits = (f10 != 0.0f ? Float.floatToIntBits(f10) : 0) * 31;
            float f11 = this.f63456b;
            int iFloatToIntBits2 = (iFloatToIntBits + (f11 != 0.0f ? Float.floatToIntBits(f11) : 0)) * 31;
            float f12 = this.f63457c;
            int iFloatToIntBits3 = (iFloatToIntBits2 + (f12 != 0.0f ? Float.floatToIntBits(f12) : 0)) * 31;
            float f13 = this.f63458d;
            int iFloatToIntBits4 = (iFloatToIntBits3 + (f13 != 0.0f ? Float.floatToIntBits(f13) : 0)) * 31;
            float f14 = this.f63459e;
            int iFloatToIntBits5 = (iFloatToIntBits4 + (f14 != 0.0f ? Float.floatToIntBits(f14) : 0)) * 31;
            float f15 = this.f63460f;
            int iFloatToIntBits6 = (iFloatToIntBits5 + (f15 != 0.0f ? Float.floatToIntBits(f15) : 0)) * 31;
            float f16 = this.f63461g;
            int iFloatToIntBits7 = (iFloatToIntBits6 + (f16 != 0.0f ? Float.floatToIntBits(f16) : 0)) * 31;
            float f17 = this.f63462h;
            return iFloatToIntBits7 + (f17 != 0.0f ? Float.floatToIntBits(f17) : 0);
        }
    }

    public ChangeTransform() {
        this.F2 = true;
        this.G2 = true;
        this.H2 = new Matrix();
    }

    private void O0(g0 g0Var) {
        View view = g0Var.f63595b;
        if (view.getVisibility() == 8) {
            return;
        }
        g0Var.f63594a.put("android:changeTransform:parent", view.getParent());
        g0Var.f63594a.put("android:changeTransform:transforms", new f(view));
        Matrix matrix = view.getMatrix();
        g0Var.f63594a.put("android:changeTransform:matrix", (matrix == null || matrix.isIdentity()) ? null : new Matrix(matrix));
        if (this.G2) {
            Matrix matrix2 = new Matrix();
            l0.h((ViewGroup) view.getParent(), matrix2);
            matrix2.preTranslate(-r2.getScrollX(), -r2.getScrollY());
            g0Var.f63594a.put("android:changeTransform:parentMatrix", matrix2);
            g0Var.f63594a.put("android:changeTransform:intermediateMatrix", view.getTag(p.a.f63667m));
            g0Var.f63594a.put("android:changeTransform:intermediateParentMatrix", view.getTag(p.a.f63657c));
        }
    }

    private void P0(ViewGroup viewGroup, g0 g0Var, g0 g0Var2) {
        View view = g0Var2.f63595b;
        Matrix matrix = new Matrix((Matrix) g0Var2.f63594a.get("android:changeTransform:parentMatrix"));
        l0.i(viewGroup, matrix);
        androidx.transition.f fVarA = j.a(view, viewGroup, matrix);
        if (fVarA == null) {
            return;
        }
        fVarA.a((ViewGroup) g0Var.f63594a.get("android:changeTransform:parent"), g0Var.f63595b);
        Transition transition = this;
        while (true) {
            TransitionSet transitionSet = transition.f63492r;
            if (transitionSet == null) {
                break;
            } else {
                transition = transitionSet;
            }
        }
        transition.c(new c(view, fVarA));
        if (R2) {
            View view2 = g0Var.f63595b;
            if (view2 != g0Var2.f63595b) {
                l0.f(view2, 0.0f);
            }
            l0.f(view, 1.0f);
        }
    }

    private ObjectAnimator Q0(g0 g0Var, g0 g0Var2, boolean z10) {
        Matrix matrix = (Matrix) g0Var.f63594a.get("android:changeTransform:matrix");
        Matrix matrix2 = (Matrix) g0Var2.f63594a.get("android:changeTransform:matrix");
        if (matrix == null) {
            matrix = l.f63636a;
        }
        if (matrix2 == null) {
            matrix2 = l.f63636a;
        }
        Matrix matrix3 = matrix2;
        if (matrix.equals(matrix3)) {
            return null;
        }
        f fVar = (f) g0Var2.f63594a.get("android:changeTransform:transforms");
        View view = g0Var2.f63595b;
        U0(view);
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        float[] fArr2 = new float[9];
        matrix3.getValues(fArr2);
        e eVar = new e(view, fArr);
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(eVar, PropertyValuesHolder.ofObject(P2, new androidx.transition.c(new float[9]), fArr, fArr2), PropertyValuesHolder.ofObject(Q2, (TypeConverter) null, R().a(fArr[2], fArr[5], fArr2[2], fArr2[5])));
        d dVar = new d(view, fVar, eVar, matrix3, z10, this.F2);
        objectAnimatorOfPropertyValuesHolder.addListener(dVar);
        objectAnimatorOfPropertyValuesHolder.addPauseListener(dVar);
        return objectAnimatorOfPropertyValuesHolder;
    }

    private boolean T0(ViewGroup viewGroup, ViewGroup viewGroup2) {
        if (h0(viewGroup) && h0(viewGroup2)) {
            g0 g0VarP = P(viewGroup, true);
            if (g0VarP == null || viewGroup2 != g0VarP.f63595b) {
                return false;
            }
        } else if (viewGroup != viewGroup2) {
            return false;
        }
        return true;
    }

    static void U0(View view) {
        Z0(view, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f);
    }

    private void V0(g0 g0Var, g0 g0Var2) {
        Matrix matrix = (Matrix) g0Var2.f63594a.get("android:changeTransform:parentMatrix");
        g0Var2.f63595b.setTag(p.a.f63657c, matrix);
        Matrix matrix2 = this.H2;
        matrix2.reset();
        matrix.invert(matrix2);
        Matrix matrix3 = (Matrix) g0Var.f63594a.get("android:changeTransform:matrix");
        if (matrix3 == null) {
            matrix3 = new Matrix();
            g0Var.f63594a.put("android:changeTransform:matrix", matrix3);
        }
        matrix3.postConcat((Matrix) g0Var.f63594a.get("android:changeTransform:parentMatrix"));
        matrix3.postConcat(matrix2);
    }

    static void Z0(View view, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        view.setTranslationX(f10);
        view.setTranslationY(f11);
        y1.H2(view, f12);
        view.setScaleX(f13);
        view.setScaleY(f14);
        view.setRotationX(f15);
        view.setRotationY(f16);
        view.setRotation(f17);
    }

    public boolean R0() {
        return this.G2;
    }

    public boolean S0() {
        return this.F2;
    }

    public void X0(boolean z10) {
        this.G2 = z10;
    }

    public void Y0(boolean z10) {
        this.F2 = z10;
    }

    @Override // androidx.transition.Transition
    public String[] b0() {
        return O2;
    }

    @Override // androidx.transition.Transition
    public void l(g0 g0Var) {
        O0(g0Var);
    }

    @Override // androidx.transition.Transition
    public void o(g0 g0Var) {
        O0(g0Var);
        if (R2) {
            return;
        }
        ((ViewGroup) g0Var.f63595b.getParent()).startViewTransition(g0Var.f63595b);
    }

    @Override // androidx.transition.Transition
    public Animator s(ViewGroup viewGroup, g0 g0Var, g0 g0Var2) {
        if (g0Var == null || g0Var2 == null || !g0Var.f63594a.containsKey("android:changeTransform:parent") || !g0Var2.f63594a.containsKey("android:changeTransform:parent")) {
            return null;
        }
        ViewGroup viewGroup2 = (ViewGroup) g0Var.f63594a.get("android:changeTransform:parent");
        boolean z10 = this.G2 && !T0(viewGroup2, (ViewGroup) g0Var2.f63594a.get("android:changeTransform:parent"));
        Matrix matrix = (Matrix) g0Var.f63594a.get("android:changeTransform:intermediateMatrix");
        if (matrix != null) {
            g0Var.f63594a.put("android:changeTransform:matrix", matrix);
        }
        Matrix matrix2 = (Matrix) g0Var.f63594a.get("android:changeTransform:intermediateParentMatrix");
        if (matrix2 != null) {
            g0Var.f63594a.put("android:changeTransform:parentMatrix", matrix2);
        }
        if (z10) {
            V0(g0Var, g0Var2);
        }
        ObjectAnimator objectAnimatorQ0 = Q0(g0Var, g0Var2, z10);
        if (z10 && objectAnimatorQ0 != null && this.F2) {
            P0(viewGroup, g0Var, g0Var2);
            return objectAnimatorQ0;
        }
        if (!R2) {
            viewGroup2.endViewTransition(g0Var.f63595b);
        }
        return objectAnimatorQ0;
    }

    public ChangeTransform(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.F2 = true;
        this.G2 = true;
        this.H2 = new Matrix();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t.f63686g);
        XmlPullParser xmlPullParser = (XmlPullParser) attributeSet;
        this.F2 = androidx.core.content.res.n.e(typedArrayObtainStyledAttributes, xmlPullParser, "reparentWithOverlay", 1, true);
        this.G2 = androidx.core.content.res.n.e(typedArrayObtainStyledAttributes, xmlPullParser, "reparent", 0, true);
        typedArrayObtainStyledAttributes.recycle();
    }
}