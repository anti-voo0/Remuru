package com.google.android.material.circularreveal;

import android.animation.TypeEvaluator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.Property;
import androidx.annotation.l;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.android.material.circularreveal.b;

/* JADX INFO: compiled from: CircularRevealWidget.java */
/* JADX INFO: loaded from: classes4.dex */
public interface c extends b.a {

    /* JADX INFO: compiled from: CircularRevealWidget.java */
    public static class b implements TypeEvaluator<e> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final TypeEvaluator<e> f78639b = new b();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e f78640a = new e();

        @Override // android.animation.TypeEvaluator
        @o0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e evaluate(float f10, @o0 e eVar, @o0 e eVar2) {
            this.f78640a.b(p5.a.g(eVar.f78644a, eVar2.f78644a, f10), p5.a.g(eVar.f78645b, eVar2.f78645b, f10), p5.a.g(eVar.f78646c, eVar2.f78646c, f10));
            return this.f78640a;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.circularreveal.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CircularRevealWidget.java */
    public static class C0833c extends Property<c, e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Property<c, e> f78641a = new C0833c("circularReveal");

        private C0833c(String str) {
            super(e.class, str);
        }

        @Override // android.util.Property
        @q0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e get(@o0 c cVar) {
            return cVar.i();
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(@o0 c cVar, @q0 e eVar) {
            cVar.t(eVar);
        }
    }

    /* JADX INFO: compiled from: CircularRevealWidget.java */
    public static class d extends Property<c, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Property<c, Integer> f78642a = new d("circularRevealScrimColor");

        private d(String str) {
            super(Integer.class, str);
        }

        @Override // android.util.Property
        @o0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer get(@o0 c cVar) {
            return Integer.valueOf(cVar.k());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(@o0 c cVar, @o0 Integer num) {
            cVar.q(num.intValue());
        }
    }

    /* JADX INFO: compiled from: CircularRevealWidget.java */
    public static class e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final float f78643d = Float.MAX_VALUE;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f78644a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f78645b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f78646c;

        public boolean a() {
            return this.f78646c == Float.MAX_VALUE;
        }

        public void b(float f10, float f11, float f12) {
            this.f78644a = f10;
            this.f78645b = f11;
            this.f78646c = f12;
        }

        public void c(@o0 e eVar) {
            b(eVar.f78644a, eVar.f78645b, eVar.f78646c);
        }

        private e() {
        }

        public e(float f10, float f11, float f12) {
            this.f78644a = f10;
            this.f78645b = f11;
            this.f78646c = f12;
        }

        public e(@o0 e eVar) {
            this(eVar.f78644a, eVar.f78645b, eVar.f78646c);
        }
    }

    void b(@q0 Drawable drawable);

    void c();

    void draw(Canvas canvas);

    @q0
    e i();

    boolean isOpaque();

    void j();

    @l
    int k();

    void q(@l int i10);

    @q0
    Drawable r();

    void t(@q0 e eVar);
}