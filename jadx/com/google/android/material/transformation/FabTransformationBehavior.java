package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.i;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.animation.f;
import com.google.android.material.animation.g;
import com.google.android.material.animation.j;
import com.google.android.material.animation.k;
import com.google.android.material.animation.l;
import com.google.android.material.circularreveal.c;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;
import k5.a;
import org.objectweb.asm.w;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Rect f81466f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final RectF f81467g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final RectF f81468h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int[] f81469i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f81470j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f81471k;

    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f81472a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f81473b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f81474c;

        a(boolean z10, View view, View view2) {
            this.f81472a = z10;
            this.f81473b = view;
            this.f81474c = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f81472a) {
                return;
            }
            this.f81473b.setVisibility(4);
            this.f81474c.setAlpha(1.0f);
            this.f81474c.setVisibility(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f81472a) {
                this.f81473b.setVisibility(0);
                this.f81474c.setAlpha(0.0f);
                this.f81474c.setVisibility(4);
            }
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f81476a;

        b(View view) {
            this.f81476a = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f81476a.invalidate();
        }
    }

    class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.android.material.circularreveal.c f81478a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Drawable f81479b;

        c(com.google.android.material.circularreveal.c cVar, Drawable drawable) {
            this.f81478a = cVar;
            this.f81479b = drawable;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f81478a.b(null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f81478a.b(this.f81479b);
        }
    }

    class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.android.material.circularreveal.c f81481a;

        d(com.google.android.material.circularreveal.c cVar) {
            this.f81481a = cVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            c.e eVarI = this.f81481a.i();
            eVarI.f78646c = Float.MAX_VALUE;
            this.f81481a.t(eVarI);
        }
    }

    protected static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @q0
        public j f81483a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public l f81484b;

        protected e() {
        }
    }

    public FabTransformationBehavior() {
        this.f81466f = new Rect();
        this.f81467g = new RectF();
        this.f81468h = new RectF();
        this.f81469i = new int[2];
    }

    @q0
    private ViewGroup U(@o0 View view) {
        View viewFindViewById = view.findViewById(a.h.f105702k1);
        return viewFindViewById != null ? p0(viewFindViewById) : ((view instanceof TransformationChildLayout) || (view instanceof TransformationChildCard)) ? p0(((ViewGroup) view).getChildAt(0)) : p0(view);
    }

    private void V(@o0 View view, @o0 e eVar, @o0 k kVar, @o0 k kVar2, float f10, float f11, float f12, float f13, @o0 RectF rectF) {
        float fC0 = c0(eVar, kVar, f10, f12);
        float fC02 = c0(eVar, kVar2, f11, f13);
        Rect rect = this.f81466f;
        view.getWindowVisibleDisplayFrame(rect);
        RectF rectF2 = this.f81467g;
        rectF2.set(rect);
        RectF rectF3 = this.f81468h;
        d0(view, rectF3);
        rectF3.offset(fC0, fC02);
        rectF3.intersect(rectF2);
        rectF.set(rectF3);
    }

    private void W(@o0 View view, @o0 RectF rectF) {
        d0(view, rectF);
        rectF.offset(this.f81470j, this.f81471k);
    }

    @o0
    private Pair<k, k> X(float f10, float f11, boolean z10, @o0 e eVar) {
        k kVarH;
        k kVarH2;
        if (f10 == 0.0f || f11 == 0.0f) {
            kVarH = eVar.f81483a.h("translationXLinear");
            kVarH2 = eVar.f81483a.h("translationYLinear");
        } else if ((!z10 || f11 >= 0.0f) && (z10 || f11 <= 0.0f)) {
            kVarH = eVar.f81483a.h("translationXCurveDownwards");
            kVarH2 = eVar.f81483a.h("translationYCurveDownwards");
        } else {
            kVarH = eVar.f81483a.h("translationXCurveUpwards");
            kVarH2 = eVar.f81483a.h("translationYCurveUpwards");
        }
        return new Pair<>(kVarH, kVarH2);
    }

    private float Y(@o0 View view, @o0 View view2, @o0 l lVar) {
        RectF rectF = this.f81467g;
        RectF rectF2 = this.f81468h;
        W(view, rectF);
        d0(view2, rectF2);
        rectF2.offset(-a0(view, view2, lVar), 0.0f);
        return rectF.centerX() - rectF2.left;
    }

    private float Z(@o0 View view, @o0 View view2, @o0 l lVar) {
        RectF rectF = this.f81467g;
        RectF rectF2 = this.f81468h;
        W(view, rectF);
        d0(view2, rectF2);
        rectF2.offset(0.0f, -b0(view, view2, lVar));
        return rectF.centerY() - rectF2.top;
    }

    private float a0(@o0 View view, @o0 View view2, @o0 l lVar) {
        float fCenterX;
        float fCenterX2;
        float f10;
        RectF rectF = this.f81467g;
        RectF rectF2 = this.f81468h;
        W(view, rectF);
        d0(view2, rectF2);
        int i10 = lVar.f77817a & 7;
        if (i10 == 1) {
            fCenterX = rectF2.centerX();
            fCenterX2 = rectF.centerX();
        } else if (i10 == 3) {
            fCenterX = rectF2.left;
            fCenterX2 = rectF.left;
        } else {
            if (i10 != 5) {
                f10 = 0.0f;
                return f10 + lVar.f77818b;
            }
            fCenterX = rectF2.right;
            fCenterX2 = rectF.right;
        }
        f10 = fCenterX - fCenterX2;
        return f10 + lVar.f77818b;
    }

    private float b0(@o0 View view, @o0 View view2, @o0 l lVar) {
        float fCenterY;
        float fCenterY2;
        float f10;
        RectF rectF = this.f81467g;
        RectF rectF2 = this.f81468h;
        W(view, rectF);
        d0(view2, rectF2);
        int i10 = lVar.f77817a & w.Y1;
        if (i10 == 16) {
            fCenterY = rectF2.centerY();
            fCenterY2 = rectF.centerY();
        } else if (i10 == 48) {
            fCenterY = rectF2.top;
            fCenterY2 = rectF.top;
        } else {
            if (i10 != 80) {
                f10 = 0.0f;
                return f10 + lVar.f77819c;
            }
            fCenterY = rectF2.bottom;
            fCenterY2 = rectF.bottom;
        }
        f10 = fCenterY - fCenterY2;
        return f10 + lVar.f77819c;
    }

    private float c0(@o0 e eVar, @o0 k kVar, float f10, float f11) {
        long jC = kVar.c();
        long jD = kVar.d();
        k kVarH = eVar.f81483a.h("expansion");
        return com.google.android.material.animation.c.a(f10, f11, kVar.e().getInterpolation((((kVarH.d() + kVarH.c()) + 17) - jC) / jD));
    }

    private void d0(@o0 View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        view.getLocationInWindow(this.f81469i);
        rectF.offsetTo(r0[0], r0[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    private void e0(View view, View view2, boolean z10, boolean z11, @o0 e eVar, @o0 List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimatorOfFloat;
        if (view2 instanceof ViewGroup) {
            boolean z12 = view2 instanceof com.google.android.material.circularreveal.c;
            ViewGroup viewGroupU = U(view2);
            if (viewGroupU == null) {
                return;
            }
            if (z10) {
                if (!z11) {
                    f.f77803a.set(viewGroupU, Float.valueOf(0.0f));
                }
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroupU, (Property<ViewGroup, Float>) f.f77803a, 1.0f);
            } else {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroupU, (Property<ViewGroup, Float>) f.f77803a, 0.0f);
            }
            eVar.f81483a.h("contentFade").a(objectAnimatorOfFloat);
            list.add(objectAnimatorOfFloat);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void f0(@o0 View view, View view2, boolean z10, boolean z11, @o0 e eVar, @o0 List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimatorOfInt;
        if (view2 instanceof com.google.android.material.circularreveal.c) {
            com.google.android.material.circularreveal.c cVar = (com.google.android.material.circularreveal.c) view2;
            int iN0 = n0(view);
            int i10 = 16777215 & iN0;
            if (z10) {
                if (!z11) {
                    cVar.q(iN0);
                }
                objectAnimatorOfInt = ObjectAnimator.ofInt(cVar, (Property<com.google.android.material.circularreveal.c, Integer>) c.d.f78642a, i10);
            } else {
                objectAnimatorOfInt = ObjectAnimator.ofInt(cVar, (Property<com.google.android.material.circularreveal.c, Integer>) c.d.f78642a, iN0);
            }
            objectAnimatorOfInt.setEvaluator(com.google.android.material.animation.e.b());
            eVar.f81483a.h("color").a(objectAnimatorOfInt);
            list.add(objectAnimatorOfInt);
        }
    }

    private void g0(@o0 View view, @o0 View view2, boolean z10, @o0 e eVar, @o0 List<Animator> list) {
        float fA0 = a0(view, view2, eVar.f81484b);
        float fB0 = b0(view, view2, eVar.f81484b);
        Pair<k, k> pairX = X(fA0, fB0, z10, eVar);
        k kVar = (k) pairX.first;
        k kVar2 = (k) pairX.second;
        Property property = View.TRANSLATION_X;
        if (!z10) {
            fA0 = this.f81470j;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fA0);
        Property property2 = View.TRANSLATION_Y;
        if (!z10) {
            fB0 = this.f81471k;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, fB0);
        kVar.a(objectAnimatorOfFloat);
        kVar2.a(objectAnimatorOfFloat2);
        list.add(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat2);
    }

    private void h0(View view, @o0 View view2, boolean z10, boolean z11, @o0 e eVar, @o0 List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimatorOfFloat;
        float elevation = view2.getElevation() - view.getElevation();
        if (z10) {
            if (!z11) {
                view2.setTranslationZ(-elevation);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, 0.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, -elevation);
        }
        eVar.f81483a.h("elevation").a(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void i0(@o0 View view, View view2, boolean z10, boolean z11, @o0 e eVar, float f10, float f11, @o0 List<Animator> list, @o0 List<Animator.AnimatorListener> list2) {
        Animator animatorA;
        if (view2 instanceof com.google.android.material.circularreveal.c) {
            com.google.android.material.circularreveal.c cVar = (com.google.android.material.circularreveal.c) view2;
            float fY = Y(view, view2, eVar.f81484b);
            float fZ = Z(view, view2, eVar.f81484b);
            ((FloatingActionButton) view).F(this.f81466f);
            float fWidth = this.f81466f.width() / 2.0f;
            k kVarH = eVar.f81483a.h("expansion");
            if (z10) {
                if (!z11) {
                    cVar.t(new c.e(fY, fZ, fWidth));
                }
                if (z11) {
                    fWidth = cVar.i().f78646c;
                }
                animatorA = com.google.android.material.circularreveal.a.a(cVar, fY, fZ, p5.a.c(fY, fZ, 0.0f, 0.0f, f10, f11));
                animatorA.addListener(new d(cVar));
                l0(view2, kVarH.c(), (int) fY, (int) fZ, fWidth, list);
            } else {
                float f12 = cVar.i().f78646c;
                Animator animatorA2 = com.google.android.material.circularreveal.a.a(cVar, fY, fZ, fWidth);
                int i10 = (int) fY;
                int i11 = (int) fZ;
                l0(view2, kVarH.c(), i10, i11, f12, list);
                k0(view2, kVarH.c(), kVarH.d(), eVar.f81483a.i(), i10, i11, fWidth, list);
                animatorA = animatorA2;
            }
            kVarH.a(animatorA);
            list.add(animatorA);
            list2.add(com.google.android.material.circularreveal.a.c(cVar));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void j0(View view, View view2, boolean z10, boolean z11, @o0 e eVar, @o0 List<Animator> list, @o0 List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimatorOfInt;
        if ((view2 instanceof com.google.android.material.circularreveal.c) && (view instanceof ImageView)) {
            com.google.android.material.circularreveal.c cVar = (com.google.android.material.circularreveal.c) view2;
            Drawable drawable = ((ImageView) view).getDrawable();
            if (drawable == null) {
                return;
            }
            drawable.mutate();
            if (z10) {
                if (!z11) {
                    drawable.setAlpha(255);
                }
                objectAnimatorOfInt = ObjectAnimator.ofInt(drawable, (Property<Drawable, Integer>) g.f77804a, 0);
            } else {
                objectAnimatorOfInt = ObjectAnimator.ofInt(drawable, (Property<Drawable, Integer>) g.f77804a, 255);
            }
            objectAnimatorOfInt.addUpdateListener(new b(view2));
            eVar.f81483a.h("iconFade").a(objectAnimatorOfInt);
            list.add(objectAnimatorOfInt);
            list2.add(new c(cVar, drawable));
        }
    }

    private void k0(View view, long j10, long j11, long j12, int i10, int i11, float f10, @o0 List<Animator> list) {
        long j13 = j10 + j11;
        if (j13 < j12) {
            Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view, i10, i11, f10, f10);
            animatorCreateCircularReveal.setStartDelay(j13);
            animatorCreateCircularReveal.setDuration(j12 - j13);
            list.add(animatorCreateCircularReveal);
        }
    }

    private void l0(View view, long j10, int i10, int i11, float f10, @o0 List<Animator> list) {
        if (j10 > 0) {
            Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view, i10, i11, f10, f10);
            animatorCreateCircularReveal.setStartDelay(0L);
            animatorCreateCircularReveal.setDuration(j10);
            list.add(animatorCreateCircularReveal);
        }
    }

    private void m0(@o0 View view, @o0 View view2, boolean z10, boolean z11, @o0 e eVar, @o0 List<Animator> list, List<Animator.AnimatorListener> list2, @o0 RectF rectF) {
        k kVar;
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        float fA0 = a0(view, view2, eVar.f81484b);
        float fB0 = b0(view, view2, eVar.f81484b);
        Pair<k, k> pairX = X(fA0, fB0, z10, eVar);
        k kVar2 = (k) pairX.first;
        k kVar3 = (k) pairX.second;
        if (z10) {
            if (!z11) {
                view2.setTranslationX(-fA0);
                view2.setTranslationY(-fB0);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, 0.0f);
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, 0.0f);
            V(view2, eVar, kVar2, kVar3, -fA0, -fB0, 0.0f, 0.0f, rectF);
            kVar2 = kVar2;
            kVar = kVar3;
        } else {
            kVar = kVar3;
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, -fA0);
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, -fB0);
        }
        kVar2.a(objectAnimatorOfFloat);
        kVar.a(objectAnimatorOfFloat2);
        list.add(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat2);
    }

    private int n0(@o0 View view) {
        ColorStateList backgroundTintList = view.getBackgroundTintList();
        if (backgroundTintList != null) {
            return backgroundTintList.getColorForState(view.getDrawableState(), backgroundTintList.getDefaultColor());
        }
        return 0;
    }

    @q0
    private ViewGroup p0(View view) {
        if (view instanceof ViewGroup) {
            return (ViewGroup) view;
        }
        return null;
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    @o0
    protected AnimatorSet T(@o0 View view, @o0 View view2, boolean z10, boolean z11) {
        e eVarO0 = o0(view2.getContext(), z10);
        if (z10) {
            this.f81470j = view.getTranslationX();
            this.f81471k = view.getTranslationY();
        }
        List<Animator> arrayList = new ArrayList<>();
        ArrayList arrayList2 = new ArrayList();
        h0(view, view2, z10, z11, eVarO0, arrayList, arrayList2);
        RectF rectF = this.f81467g;
        m0(view, view2, z10, z11, eVarO0, arrayList, arrayList2, rectF);
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        g0(view, view2, z10, eVarO0, arrayList);
        j0(view, view2, z10, z11, eVarO0, arrayList, arrayList2);
        i0(view, view2, z10, z11, eVarO0, fWidth, fHeight, arrayList, arrayList2);
        f0(view, view2, z10, z11, eVarO0, arrayList, arrayList2);
        e0(view, view2, z10, z11, eVarO0, arrayList, arrayList2);
        AnimatorSet animatorSet = new AnimatorSet();
        com.google.android.material.animation.d.a(animatorSet, arrayList);
        animatorSet.addListener(new a(z10, view2, view));
        int size = arrayList2.size();
        for (int i10 = 0; i10 < size; i10++) {
            animatorSet.addListener((Animator.AnimatorListener) arrayList2.get(i10));
        }
        return animatorSet;
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    @i
    public boolean m(@o0 CoordinatorLayout coordinatorLayout, @o0 View view, @o0 View view2) {
        if (view.getVisibility() == 8) {
            throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
        }
        if (!(view2 instanceof FloatingActionButton)) {
            return false;
        }
        int i10 = ((FloatingActionButton) view2).i();
        return i10 == 0 || i10 == view.getId();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    @i
    public void o(@o0 CoordinatorLayout.f fVar) {
        if (fVar.f42030h == 0) {
            fVar.f42030h = 80;
        }
    }

    protected abstract e o0(Context context, boolean z10);

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f81466f = new Rect();
        this.f81467g = new RectF();
        this.f81468h = new RectF();
        this.f81469i = new int[2];
    }
}