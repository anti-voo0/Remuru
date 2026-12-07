package com.google.android.material.transition.platform;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.transition.PathMotion;
import android.transition.PatternPathMotion;
import android.transition.Transition;
import android.transition.TransitionSet;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.d0;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;
import com.google.android.material.shape.r;
import l5.a;

/* JADX INFO: compiled from: TransitionUtils.java */
/* JADX INFO: loaded from: classes4.dex */
@x0(21)
class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f81752a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.f
    static final int f81753b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f81754c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f81755d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final RectF f81756e = new RectF();

    /* JADX INFO: compiled from: TransitionUtils.java */
    class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RectF f81757a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RectF f81758b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f81759c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f81760d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ float f81761e;

        a(RectF rectF, RectF rectF2, float f10, float f11, float f12) {
            this.f81757a = rectF;
            this.f81758b = rectF2;
            this.f81759c = f10;
            this.f81760d = f11;
            this.f81761e = f12;
        }

        @Override // com.google.android.material.transition.platform.w.b
        @o0
        public com.google.android.material.shape.e a(@o0 com.google.android.material.shape.e eVar, @o0 com.google.android.material.shape.e eVar2) {
            return new com.google.android.material.shape.a(w.m(eVar.a(this.f81757a), eVar2.a(this.f81758b), this.f81759c, this.f81760d, this.f81761e));
        }
    }

    /* JADX INFO: compiled from: TransitionUtils.java */
    interface b {
        @o0
        com.google.android.material.shape.e a(@o0 com.google.android.material.shape.e eVar, @o0 com.google.android.material.shape.e eVar2);
    }

    private w() {
    }

    static float b(@o0 RectF rectF) {
        return rectF.height() * rectF.width();
    }

    static com.google.android.material.shape.r c(com.google.android.material.shape.r rVar, final RectF rectF) {
        return rVar.G(new r.c() { // from class: com.google.android.material.transition.platform.v
            @Override // com.google.android.material.shape.r.c
            public final com.google.android.material.shape.e a(com.google.android.material.shape.e eVar) {
                return com.google.android.material.shape.o.b(rectF, eVar);
            }
        });
    }

    static Shader d(@androidx.annotation.l int i10) {
        return new LinearGradient(0.0f, 0.0f, 0.0f, 0.0f, i10, i10, Shader.TileMode.CLAMP);
    }

    @o0
    static <T> T e(@q0 T t10, @o0 T t11) {
        return t10 != null ? t10 : t11;
    }

    static View f(View view, @d0 int i10) {
        String resourceName = view.getResources().getResourceName(i10);
        while (view != null) {
            if (view.getId() != i10) {
                Object parent = view.getParent();
                if (!(parent instanceof View)) {
                    break;
                }
                view = (View) parent;
            } else {
                return view;
            }
        }
        throw new IllegalArgumentException(androidx.camera.core.k.a(resourceName, " is not a valid ancestor"));
    }

    static View g(View view, @d0 int i10) {
        View viewFindViewById = view.findViewById(i10);
        return viewFindViewById != null ? viewFindViewById : f(view, i10);
    }

    static RectF h(View view) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        return new RectF(iArr[0], iArr[1], view.getWidth() + r1, view.getHeight() + r0);
    }

    static RectF i(View view) {
        return new RectF(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
    }

    static Rect j(View view) {
        return new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
    }

    private static boolean k(com.google.android.material.shape.r rVar, RectF rectF) {
        return (rVar.A().a(rectF) == 0.0f && rVar.C().a(rectF) == 0.0f && rVar.u().a(rectF) == 0.0f && rVar.s().a(rectF) == 0.0f) ? false : true;
    }

    static float l(float f10, float f11, float f12) {
        return androidx.appcompat.graphics.drawable.d.a(f11, f10, f12, f10);
    }

    static float m(float f10, float f11, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f12, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f13, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f14) {
        return n(f10, f11, f12, f13, f14, false);
    }

    static float n(float f10, float f11, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f12, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f13, @androidx.annotation.x(from = 0.0d) float f14, boolean z10) {
        return (!z10 || (f14 >= 0.0f && f14 <= 1.0f)) ? f14 < f12 ? f10 : f14 > f13 ? f11 : l(f10, f11, (f14 - f12) / (f13 - f12)) : l(f10, f11, f14);
    }

    static int o(int i10, int i11, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f11, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f12) {
        return f12 < f10 ? i10 : f12 > f11 ? i11 : (int) l(i10, i11, (f12 - f10) / (f11 - f10));
    }

    static com.google.android.material.shape.r p(com.google.android.material.shape.r rVar, com.google.android.material.shape.r rVar2, RectF rectF, RectF rectF2, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f11, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f12) {
        return f12 < f10 ? rVar : f12 > f11 ? rVar2 : y(rVar, rVar2, rectF, new a(rectF, rectF2, f10, f11, f12));
    }

    static void q(TransitionSet transitionSet, @q0 Transition transition) {
        if (transition != null) {
            transitionSet.addTransition(transition);
        }
    }

    static boolean r(Transition transition, Context context, @androidx.annotation.f int i10) {
        int iH;
        if (i10 == 0 || transition.getDuration() != -1 || (iH = com.google.android.material.resources.b.h(context, i10, -1)) == -1) {
            return false;
        }
        transition.setDuration(iH);
        return true;
    }

    static boolean s(Transition transition, Context context, @androidx.annotation.f int i10, TimeInterpolator timeInterpolator) {
        if (i10 == 0 || transition.getInterpolator() != null) {
            return false;
        }
        transition.setInterpolator(com.google.android.material.motion.k.g(context, i10, timeInterpolator));
        return true;
    }

    static boolean t(Transition transition, Context context, @androidx.annotation.f int i10) {
        PathMotion pathMotionV;
        if (i10 == 0 || (pathMotionV = v(context, i10)) == null) {
            return false;
        }
        transition.setPathMotion(pathMotionV);
        return true;
    }

    static void u(TransitionSet transitionSet, @q0 Transition transition) {
        if (transition != null) {
            transitionSet.removeTransition(transition);
        }
    }

    @q0
    static PathMotion v(Context context, @androidx.annotation.f int i10) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i10, typedValue, true)) {
            return null;
        }
        int i11 = typedValue.type;
        if (i11 != 16) {
            if (i11 == 3) {
                return new PatternPathMotion(androidx.core.graphics.r.e(String.valueOf(typedValue.string)));
            }
            throw new IllegalArgumentException("Motion path theme attribute must either be an enum value or path data string");
        }
        int i12 = typedValue.data;
        if (i12 == 0) {
            return null;
        }
        if (i12 == 1) {
            return new k();
        }
        throw new IllegalArgumentException(android.support.v4.media.a.a("Invalid motion path type: ", i12));
    }

    private static int w(Canvas canvas, Rect rect, int i10) {
        RectF rectF = f81756e;
        rectF.set(rect);
        return canvas.saveLayerAlpha(rectF, i10);
    }

    static void x(Canvas canvas, Rect rect, float f10, float f11, float f12, int i10, a.InterfaceC1207a interfaceC1207a) {
        if (i10 <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(f10, f11);
        canvas.scale(f12, f12);
        if (i10 < 255) {
            w(canvas, rect, i10);
        }
        interfaceC1207a.a(canvas);
        canvas.restoreToCount(iSave);
    }

    static com.google.android.material.shape.r y(com.google.android.material.shape.r rVar, com.google.android.material.shape.r rVar2, RectF rectF, b bVar) {
        r.b bVarF = (k(rVar, rectF) ? rVar : rVar2).F();
        bVarF.M(bVar.a(rVar.A(), rVar2.A()));
        bVarF.R(bVar.a(rVar.C(), rVar2.C()));
        bVarF.y(bVar.a(rVar.s(), rVar2.s()));
        bVarF.D(bVar.a(rVar.u(), rVar2.u()));
        return bVarF.m();
    }
}