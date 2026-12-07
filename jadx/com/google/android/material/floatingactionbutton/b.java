package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.Property;
import android.view.View;
import androidx.annotation.i;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.core.graphics.h;
import com.google.android.material.animation.j;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: BaseMotionStrategy.java */
/* JADX INFO: loaded from: classes4.dex */
abstract class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f79333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    private final ExtendedFloatingActionButton f79334b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayList<Animator.AnimatorListener> f79335c = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.material.floatingactionbutton.a f79336d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @q0
    private j f79337e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @q0
    private j f79338f;

    /* JADX INFO: compiled from: BaseMotionStrategy.java */
    class a extends Property<ExtendedFloatingActionButton, Float> {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(ExtendedFloatingActionButton extendedFloatingActionButton) {
            int iAlpha = Color.alpha(extendedFloatingActionButton.T1());
            return Float.valueOf(iAlpha != 0 ? Color.alpha(extendedFloatingActionButton.getCurrentTextColor()) / iAlpha : 0.0f);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(ExtendedFloatingActionButton extendedFloatingActionButton, Float f10) {
            if (f10.floatValue() == 1.0f) {
                extendedFloatingActionButton.D2(extendedFloatingActionButton.W1());
            } else {
                extendedFloatingActionButton.D2(ColorStateList.valueOf(h.D(extendedFloatingActionButton.T1(), Math.round(com.google.android.material.animation.c.a(0.0f, Color.alpha(r0), f10.floatValue())))));
            }
        }
    }

    b(@o0 ExtendedFloatingActionButton extendedFloatingActionButton, com.google.android.material.floatingactionbutton.a aVar) {
        this.f79334b = extendedFloatingActionButton;
        this.f79333a = extendedFloatingActionButton.getContext();
        this.f79336d = aVar;
    }

    @Override // com.google.android.material.floatingactionbutton.f
    @i
    public void a() {
        this.f79336d.b();
    }

    @Override // com.google.android.material.floatingactionbutton.f
    public final j b() {
        j jVar = this.f79338f;
        if (jVar != null) {
            return jVar;
        }
        if (this.f79337e == null) {
            this.f79337e = j.d(this.f79333a, f());
        }
        j jVar2 = this.f79337e;
        jVar2.getClass();
        return jVar2;
    }

    @Override // com.google.android.material.floatingactionbutton.f
    @q0
    public j c() {
        return this.f79338f;
    }

    @Override // com.google.android.material.floatingactionbutton.f
    public final void e(@o0 Animator.AnimatorListener animatorListener) {
        this.f79335c.remove(animatorListener);
    }

    @Override // com.google.android.material.floatingactionbutton.f
    public AnimatorSet g() {
        return n(b());
    }

    @Override // com.google.android.material.floatingactionbutton.f
    @o0
    public final List<Animator.AnimatorListener> i() {
        return this.f79335c;
    }

    @Override // com.google.android.material.floatingactionbutton.f
    @i
    public void k() {
        this.f79336d.b();
    }

    @Override // com.google.android.material.floatingactionbutton.f
    public final void l(@o0 Animator.AnimatorListener animatorListener) {
        this.f79335c.add(animatorListener);
    }

    @Override // com.google.android.material.floatingactionbutton.f
    public final void m(@q0 j jVar) {
        this.f79338f = jVar;
    }

    @o0
    AnimatorSet n(@o0 j jVar) {
        ArrayList arrayList = new ArrayList();
        if (jVar.j("opacity")) {
            arrayList.add(jVar.f("opacity", this.f79334b, View.ALPHA));
        }
        if (jVar.j("scale")) {
            arrayList.add(jVar.f("scale", this.f79334b, View.SCALE_Y));
            arrayList.add(jVar.f("scale", this.f79334b, View.SCALE_X));
        }
        if (jVar.j("width")) {
            arrayList.add(jVar.f("width", this.f79334b, ExtendedFloatingActionButton.f79270k3));
        }
        if (jVar.j("height")) {
            arrayList.add(jVar.f("height", this.f79334b, ExtendedFloatingActionButton.f79271l3));
        }
        if (jVar.j("paddingStart")) {
            arrayList.add(jVar.f("paddingStart", this.f79334b, ExtendedFloatingActionButton.f79272m3));
        }
        if (jVar.j("paddingEnd")) {
            arrayList.add(jVar.f("paddingEnd", this.f79334b, ExtendedFloatingActionButton.f79273n3));
        }
        if (jVar.j("labelOpacity")) {
            arrayList.add(jVar.f("labelOpacity", this.f79334b, new a(Float.class, "LABEL_OPACITY_PROPERTY")));
        }
        AnimatorSet animatorSet = new AnimatorSet();
        com.google.android.material.animation.d.a(animatorSet, arrayList);
        return animatorSet;
    }

    @Override // com.google.android.material.floatingactionbutton.f
    @i
    public void onAnimationStart(Animator animator) {
        this.f79336d.c(animator);
    }
}