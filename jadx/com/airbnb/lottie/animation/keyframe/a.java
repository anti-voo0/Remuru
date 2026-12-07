package com.airbnb.lottie.animation.keyframe;

import android.view.animation.Interpolator;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: BaseKeyframeAnimation.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a<K, A> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d<K> f69903c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @q0
    protected com.airbnb.lottie.value.j<A> f69905e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List<b> f69901a = new ArrayList(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f69902b = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected float f69904d = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @q0
    private A f69906f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f69907g = -1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f69908h = -1.0f;

    /* JADX INFO: compiled from: BaseKeyframeAnimation.java */
    public interface b {
        void d();
    }

    /* JADX INFO: compiled from: BaseKeyframeAnimation.java */
    private static final class c<T> implements d<T> {
        private c() {
        }

        @Override // com.airbnb.lottie.animation.keyframe.a.d
        public com.airbnb.lottie.value.a<T> a() {
            throw new IllegalStateException("not implemented");
        }

        @Override // com.airbnb.lottie.animation.keyframe.a.d
        public float b() {
            return 0.0f;
        }

        @Override // com.airbnb.lottie.animation.keyframe.a.d
        public boolean c(float f10) {
            throw new IllegalStateException("not implemented");
        }

        @Override // com.airbnb.lottie.animation.keyframe.a.d
        public boolean d(float f10) {
            return false;
        }

        @Override // com.airbnb.lottie.animation.keyframe.a.d
        public float e() {
            return 1.0f;
        }

        @Override // com.airbnb.lottie.animation.keyframe.a.d
        public boolean isEmpty() {
            return true;
        }

        c(C0705a c0705a) {
        }
    }

    /* JADX INFO: compiled from: BaseKeyframeAnimation.java */
    private interface d<T> {
        com.airbnb.lottie.value.a<T> a();

        @x(from = 0.0d, to = 1.0d)
        float b();

        boolean c(float f10);

        boolean d(float f10);

        @x(from = 0.0d, to = 1.0d)
        float e();

        boolean isEmpty();
    }

    /* JADX INFO: compiled from: BaseKeyframeAnimation.java */
    private static final class e<T> implements d<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<? extends com.airbnb.lottie.value.a<T>> f69909a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private com.airbnb.lottie.value.a<T> f69911c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f69912d = -1.0f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @o0
        private com.airbnb.lottie.value.a<T> f69910b = f(0.0f);

        e(List<? extends com.airbnb.lottie.value.a<T>> list) {
            this.f69909a = list;
        }

        private com.airbnb.lottie.value.a<T> f(float f10) {
            com.airbnb.lottie.value.a<T> aVar = (com.airbnb.lottie.value.a) androidx.appcompat.view.menu.d.a(this.f69909a, 1);
            if (f10 >= aVar.f()) {
                return aVar;
            }
            for (int size = this.f69909a.size() - 2; size >= 1; size--) {
                com.airbnb.lottie.value.a<T> aVar2 = this.f69909a.get(size);
                if (this.f69910b != aVar2 && aVar2.a(f10)) {
                    return aVar2;
                }
            }
            return this.f69909a.get(0);
        }

        @Override // com.airbnb.lottie.animation.keyframe.a.d
        @o0
        public com.airbnb.lottie.value.a<T> a() {
            return this.f69910b;
        }

        @Override // com.airbnb.lottie.animation.keyframe.a.d
        public float b() {
            return this.f69909a.get(0).f();
        }

        @Override // com.airbnb.lottie.animation.keyframe.a.d
        public boolean c(float f10) {
            com.airbnb.lottie.value.a<T> aVar = this.f69911c;
            com.airbnb.lottie.value.a<T> aVar2 = this.f69910b;
            if (aVar == aVar2 && this.f69912d == f10) {
                return true;
            }
            this.f69911c = aVar2;
            this.f69912d = f10;
            return false;
        }

        @Override // com.airbnb.lottie.animation.keyframe.a.d
        public boolean d(float f10) {
            if (this.f69910b.a(f10)) {
                return !this.f69910b.i();
            }
            this.f69910b = f(f10);
            return true;
        }

        @Override // com.airbnb.lottie.animation.keyframe.a.d
        public float e() {
            return ((com.airbnb.lottie.value.a) androidx.appcompat.view.menu.d.a(this.f69909a, 1)).c();
        }

        @Override // com.airbnb.lottie.animation.keyframe.a.d
        public boolean isEmpty() {
            return false;
        }
    }

    /* JADX INFO: compiled from: BaseKeyframeAnimation.java */
    private static final class f<T> implements d<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @o0
        private final com.airbnb.lottie.value.a<T> f69913a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f69914b = -1.0f;

        f(List<? extends com.airbnb.lottie.value.a<T>> list) {
            this.f69913a = list.get(0);
        }

        @Override // com.airbnb.lottie.animation.keyframe.a.d
        public com.airbnb.lottie.value.a<T> a() {
            return this.f69913a;
        }

        @Override // com.airbnb.lottie.animation.keyframe.a.d
        public float b() {
            return this.f69913a.f();
        }

        @Override // com.airbnb.lottie.animation.keyframe.a.d
        public boolean c(float f10) {
            if (this.f69914b == f10) {
                return true;
            }
            this.f69914b = f10;
            return false;
        }

        @Override // com.airbnb.lottie.animation.keyframe.a.d
        public boolean d(float f10) {
            return !this.f69913a.i();
        }

        @Override // com.airbnb.lottie.animation.keyframe.a.d
        public float e() {
            return this.f69913a.c();
        }

        @Override // com.airbnb.lottie.animation.keyframe.a.d
        public boolean isEmpty() {
            return false;
        }
    }

    a(List<? extends com.airbnb.lottie.value.a<K>> list) {
        this.f69903c = o(list);
    }

    @x(from = 0.0d, to = 1.0d)
    private float g() {
        if (this.f69907g == -1.0f) {
            this.f69907g = this.f69903c.b();
        }
        return this.f69907g;
    }

    private static <T> d<T> o(List<? extends com.airbnb.lottie.value.a<T>> list) {
        return list.isEmpty() ? new c() : list.size() == 1 ? new f(list) : new e(list);
    }

    public void a(b bVar) {
        this.f69901a.add(bVar);
    }

    protected com.airbnb.lottie.value.a<K> b() {
        com.airbnb.lottie.f.b("BaseKeyframeAnimation#getCurrentKeyframe");
        com.airbnb.lottie.value.a<K> aVarA = this.f69903c.a();
        com.airbnb.lottie.f.c("BaseKeyframeAnimation#getCurrentKeyframe");
        return aVarA;
    }

    @x(from = 0.0d, to = 1.0d)
    float c() {
        if (this.f69908h == -1.0f) {
            this.f69908h = this.f69903c.e();
        }
        return this.f69908h;
    }

    protected float d() {
        com.airbnb.lottie.value.a<K> aVarB = b();
        if (aVarB == null || aVarB.i()) {
            return 0.0f;
        }
        return aVarB.f70818d.getInterpolation(e());
    }

    float e() {
        if (this.f69902b) {
            return 0.0f;
        }
        com.airbnb.lottie.value.a<K> aVarB = b();
        if (aVarB.i()) {
            return 0.0f;
        }
        return (this.f69904d - aVarB.f()) / (aVarB.c() - aVarB.f());
    }

    public float f() {
        return this.f69904d;
    }

    public A h() {
        float fE = e();
        if (this.f69905e == null && this.f69903c.c(fE)) {
            return this.f69906f;
        }
        com.airbnb.lottie.value.a<K> aVarB = b();
        Interpolator interpolator = aVarB.f70819e;
        A aI = (interpolator == null || aVarB.f70820f == null) ? i(aVarB, d()) : j(aVarB, fE, interpolator.getInterpolation(fE), aVarB.f70820f.getInterpolation(fE));
        this.f69906f = aI;
        return aI;
    }

    abstract A i(com.airbnb.lottie.value.a<K> aVar, float f10);

    protected A j(com.airbnb.lottie.value.a<K> aVar, float f10, float f11, float f12) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    public void k() {
        com.airbnb.lottie.f.b("BaseKeyframeAnimation#notifyListeners");
        for (int i10 = 0; i10 < this.f69901a.size(); i10++) {
            this.f69901a.get(i10).d();
        }
        com.airbnb.lottie.f.c("BaseKeyframeAnimation#notifyListeners");
    }

    public void l() {
        this.f69902b = true;
    }

    public void m(@x(from = 0.0d, to = 1.0d) float f10) {
        com.airbnb.lottie.f.b("BaseKeyframeAnimation#setProgress");
        if (this.f69903c.isEmpty()) {
            com.airbnb.lottie.f.c("BaseKeyframeAnimation#setProgress");
            return;
        }
        if (f10 < g()) {
            f10 = g();
        } else if (f10 > c()) {
            f10 = c();
        }
        if (f10 == this.f69904d) {
            com.airbnb.lottie.f.c("BaseKeyframeAnimation#setProgress");
            return;
        }
        this.f69904d = f10;
        if (this.f69903c.d(f10)) {
            k();
        }
        com.airbnb.lottie.f.c("BaseKeyframeAnimation#setProgress");
    }

    public void n(@q0 com.airbnb.lottie.value.j<A> jVar) {
        com.airbnb.lottie.value.j<A> jVar2 = this.f69905e;
        if (jVar2 != null) {
            jVar2.c(null);
        }
        this.f69905e = jVar;
        if (jVar != null) {
            jVar.c(this);
        }
    }
}