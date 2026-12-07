package androidx.dynamicanimation.animation;

import android.annotation.SuppressLint;
import android.util.AndroidRuntimeException;
import android.view.View;
import androidx.annotation.c1;
import androidx.annotation.l0;
import androidx.annotation.m1;
import androidx.annotation.x;
import androidx.core.view.y1;
import androidx.dynamicanimation.animation.c;
import androidx.dynamicanimation.animation.h;
import java.util.ArrayList;

/* JADX INFO: compiled from: DynamicAnimation.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h<T extends h<T>> implements c.InterfaceC0395c {

    @SuppressLint({"MinMaxConstant"})
    public static final float B = 1.0f;

    @SuppressLint({"MinMaxConstant"})
    public static final float C = 0.1f;

    @SuppressLint({"MinMaxConstant"})
    public static final float D = 0.00390625f;

    @SuppressLint({"MinMaxConstant"})
    public static final float E = 0.002f;
    private static final float F = Float.MAX_VALUE;
    private static final float G = 0.75f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    float f45400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    float f45401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f45402c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Object f45403d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final androidx.dynamicanimation.animation.j f45404e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f45405f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float f45406g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f45407h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f45408i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f45409j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final ArrayList<q> f45410k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final ArrayList<r> f45411l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private androidx.dynamicanimation.animation.c f45412m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final s f45387n = new g("translationX");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final s f45388o = new C0396h("translationY");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final s f45389p = new i("translationZ");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final s f45390q = new j("scaleX");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final s f45391r = new k("scaleY");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final s f45392s = new l("rotation");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final s f45393t = new m("rotationX");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final s f45394u = new n("rotationY");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final s f45395v = new o("x");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final s f45396w = new a("y");

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final s f45397x = new b("z");

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final s f45398y = new c("alpha");

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final s f45399z = new d("scrollX");
    public static final s A = new e("scrollY");

    /* JADX INFO: compiled from: DynamicAnimation.java */
    class a extends s {
        a(String str) {
            super(str);
        }

        @Override // androidx.dynamicanimation.animation.j
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public float b(View view) {
            return view.getY();
        }

        @Override // androidx.dynamicanimation.animation.j
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void c(View view, float f10) {
            view.setY(f10);
        }
    }

    /* JADX INFO: compiled from: DynamicAnimation.java */
    class b extends s {
        b(String str) {
            super(str);
        }

        @Override // androidx.dynamicanimation.animation.j
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public float b(View view) {
            return y1.K0(view);
        }

        @Override // androidx.dynamicanimation.animation.j
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void c(View view, float f10) {
            y1.L2(view, f10);
        }
    }

    /* JADX INFO: compiled from: DynamicAnimation.java */
    class c extends s {
        c(String str) {
            super(str);
        }

        @Override // androidx.dynamicanimation.animation.j
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public float b(View view) {
            return view.getAlpha();
        }

        @Override // androidx.dynamicanimation.animation.j
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void c(View view, float f10) {
            view.setAlpha(f10);
        }
    }

    /* JADX INFO: compiled from: DynamicAnimation.java */
    class d extends s {
        d(String str) {
            super(str);
        }

        @Override // androidx.dynamicanimation.animation.j
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public float b(View view) {
            return view.getScrollX();
        }

        @Override // androidx.dynamicanimation.animation.j
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void c(View view, float f10) {
            view.setScrollX((int) f10);
        }
    }

    /* JADX INFO: compiled from: DynamicAnimation.java */
    class e extends s {
        e(String str) {
            super(str);
        }

        @Override // androidx.dynamicanimation.animation.j
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public float b(View view) {
            return view.getScrollY();
        }

        @Override // androidx.dynamicanimation.animation.j
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void c(View view, float f10) {
            view.setScrollY((int) f10);
        }
    }

    /* JADX INFO: compiled from: DynamicAnimation.java */
    class f extends androidx.dynamicanimation.animation.j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.dynamicanimation.animation.k f45413b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(String str, androidx.dynamicanimation.animation.k kVar) {
            super(str);
            this.f45413b = kVar;
        }

        @Override // androidx.dynamicanimation.animation.j
        public float b(Object obj) {
            return this.f45413b.a();
        }

        @Override // androidx.dynamicanimation.animation.j
        public void c(Object obj, float f10) {
            this.f45413b.b(f10);
        }
    }

    /* JADX INFO: compiled from: DynamicAnimation.java */
    class g extends s {
        g(String str) {
            super(str);
        }

        @Override // androidx.dynamicanimation.animation.j
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public float b(View view) {
            return view.getTranslationX();
        }

        @Override // androidx.dynamicanimation.animation.j
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void c(View view, float f10) {
            view.setTranslationX(f10);
        }
    }

    /* JADX INFO: renamed from: androidx.dynamicanimation.animation.h$h, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DynamicAnimation.java */
    class C0396h extends s {
        C0396h(String str) {
            super(str);
        }

        @Override // androidx.dynamicanimation.animation.j
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public float b(View view) {
            return view.getTranslationY();
        }

        @Override // androidx.dynamicanimation.animation.j
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void c(View view, float f10) {
            view.setTranslationY(f10);
        }
    }

    /* JADX INFO: compiled from: DynamicAnimation.java */
    class i extends s {
        i(String str) {
            super(str);
        }

        @Override // androidx.dynamicanimation.animation.j
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public float b(View view) {
            return y1.F0(view);
        }

        @Override // androidx.dynamicanimation.animation.j
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void c(View view, float f10) {
            y1.H2(view, f10);
        }
    }

    /* JADX INFO: compiled from: DynamicAnimation.java */
    class j extends s {
        j(String str) {
            super(str);
        }

        @Override // androidx.dynamicanimation.animation.j
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public float b(View view) {
            return view.getScaleX();
        }

        @Override // androidx.dynamicanimation.animation.j
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void c(View view, float f10) {
            view.setScaleX(f10);
        }
    }

    /* JADX INFO: compiled from: DynamicAnimation.java */
    class k extends s {
        k(String str) {
            super(str);
        }

        @Override // androidx.dynamicanimation.animation.j
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public float b(View view) {
            return view.getScaleY();
        }

        @Override // androidx.dynamicanimation.animation.j
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void c(View view, float f10) {
            view.setScaleY(f10);
        }
    }

    /* JADX INFO: compiled from: DynamicAnimation.java */
    class l extends s {
        l(String str) {
            super(str);
        }

        @Override // androidx.dynamicanimation.animation.j
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public float b(View view) {
            return view.getRotation();
        }

        @Override // androidx.dynamicanimation.animation.j
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void c(View view, float f10) {
            view.setRotation(f10);
        }
    }

    /* JADX INFO: compiled from: DynamicAnimation.java */
    class m extends s {
        m(String str) {
            super(str);
        }

        @Override // androidx.dynamicanimation.animation.j
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public float b(View view) {
            return view.getRotationX();
        }

        @Override // androidx.dynamicanimation.animation.j
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void c(View view, float f10) {
            view.setRotationX(f10);
        }
    }

    /* JADX INFO: compiled from: DynamicAnimation.java */
    class n extends s {
        n(String str) {
            super(str);
        }

        @Override // androidx.dynamicanimation.animation.j
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public float b(View view) {
            return view.getRotationY();
        }

        @Override // androidx.dynamicanimation.animation.j
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void c(View view, float f10) {
            view.setRotationY(f10);
        }
    }

    /* JADX INFO: compiled from: DynamicAnimation.java */
    class o extends s {
        o(String str) {
            super(str);
        }

        @Override // androidx.dynamicanimation.animation.j
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public float b(View view) {
            return view.getX();
        }

        @Override // androidx.dynamicanimation.animation.j
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void c(View view, float f10) {
            view.setX(f10);
        }
    }

    /* JADX INFO: compiled from: DynamicAnimation.java */
    static class p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f45415a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f45416b;

        p() {
        }
    }

    /* JADX INFO: compiled from: DynamicAnimation.java */
    public interface q {
        void a(h hVar, boolean z10, float f10, float f11);
    }

    /* JADX INFO: compiled from: DynamicAnimation.java */
    public interface r {
        void h(h hVar, float f10, float f11);
    }

    /* JADX INFO: compiled from: DynamicAnimation.java */
    public static abstract class s extends androidx.dynamicanimation.animation.j<View> {
        private s(String str) {
            super(str);
        }

        s(String str, g gVar) {
            super(str);
        }
    }

    h(androidx.dynamicanimation.animation.k kVar) {
        this.f45400a = 0.0f;
        this.f45401b = Float.MAX_VALUE;
        this.f45402c = false;
        this.f45405f = false;
        this.f45406g = Float.MAX_VALUE;
        this.f45407h = -Float.MAX_VALUE;
        this.f45408i = 0L;
        this.f45410k = new ArrayList<>();
        this.f45411l = new ArrayList<>();
        this.f45403d = null;
        this.f45404e = new f("FloatValueHolder", kVar);
        this.f45409j = 1.0f;
    }

    private void A() {
        if (this.f45405f) {
            return;
        }
        this.f45405f = true;
        if (!this.f45402c) {
            this.f45401b = i();
        }
        float f10 = this.f45401b;
        if (f10 > this.f45406g || f10 < this.f45407h) {
            throw new IllegalArgumentException("Starting value need to be in between min value and max value");
        }
        g().d(this, 0L);
    }

    private void e(boolean z10) {
        this.f45405f = false;
        g().l(this);
        this.f45408i = 0L;
        this.f45402c = false;
        for (int i10 = 0; i10 < this.f45410k.size(); i10++) {
            if (this.f45410k.get(i10) != null) {
                this.f45410k.get(i10).a(this, z10, this.f45401b, this.f45400a);
            }
        }
        p(this.f45410k);
    }

    private float i() {
        return this.f45404e.b(this.f45403d);
    }

    private static <T> void o(ArrayList<T> arrayList, T t10) {
        int iIndexOf = arrayList.indexOf(t10);
        if (iIndexOf >= 0) {
            arrayList.set(iIndexOf, null);
        }
    }

    private static <T> void p(ArrayList<T> arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    abstract boolean B(long j10);

    @Override // androidx.dynamicanimation.animation.c.InterfaceC0395c
    @c1({c1.a.LIBRARY})
    public boolean a(long j10) {
        long j11 = this.f45408i;
        if (j11 == 0) {
            this.f45408i = j10;
            u(this.f45401b);
            return false;
        }
        long j12 = j10 - j11;
        this.f45408i = j10;
        float fG = g().g();
        boolean zB = B(fG == 0.0f ? 2147483647L : (long) (j12 / fG));
        float fMin = Math.min(this.f45401b, this.f45406g);
        this.f45401b = fMin;
        float fMax = Math.max(fMin, this.f45407h);
        this.f45401b = fMax;
        u(fMax);
        if (zB) {
            e(false);
        }
        return zB;
    }

    public T b(q qVar) {
        if (!this.f45410k.contains(qVar)) {
            this.f45410k.add(qVar);
        }
        return this;
    }

    public T c(r rVar) {
        if (m()) {
            throw new UnsupportedOperationException("Error: Update listeners must be added beforethe animation.");
        }
        if (!this.f45411l.contains(rVar)) {
            this.f45411l.add(rVar);
        }
        return this;
    }

    @l0
    public void d() {
        if (!g().k()) {
            throw new AndroidRuntimeException("Animations may only be canceled from the same thread as the animation handler");
        }
        if (this.f45405f) {
            e(true);
        }
    }

    abstract float f(float f10, float f11);

    @m1
    public androidx.dynamicanimation.animation.c g() {
        androidx.dynamicanimation.animation.c cVar = this.f45412m;
        return cVar != null ? cVar : androidx.dynamicanimation.animation.c.h();
    }

    public float h() {
        return this.f45409j;
    }

    public androidx.dynamicanimation.animation.m j() {
        androidx.dynamicanimation.animation.c cVar = this.f45412m;
        return cVar != null ? cVar.i() : androidx.dynamicanimation.animation.c.h().i();
    }

    float k() {
        return this.f45409j * 0.75f;
    }

    abstract boolean l(float f10, float f11);

    public boolean m() {
        return this.f45405f;
    }

    public void n(q qVar) {
        o(this.f45410k, qVar);
    }

    public void q(r rVar) {
        o(this.f45411l, rVar);
    }

    public T r(float f10) {
        this.f45406g = f10;
        return this;
    }

    public T s(float f10) {
        this.f45407h = f10;
        return this;
    }

    public T t(@x(from = 0.0d, fromInclusive = false) float f10) {
        if (f10 <= 0.0f) {
            throw new IllegalArgumentException("Minimum visible change must be positive.");
        }
        this.f45409j = f10;
        y(f10 * 0.75f);
        return this;
    }

    void u(float f10) {
        this.f45404e.c(this.f45403d, f10);
        for (int i10 = 0; i10 < this.f45411l.size(); i10++) {
            if (this.f45411l.get(i10) != null) {
                this.f45411l.get(i10).h(this, this.f45401b, this.f45400a);
            }
        }
        p(this.f45411l);
    }

    public void v(androidx.dynamicanimation.animation.m mVar) {
        androidx.dynamicanimation.animation.c cVar = this.f45412m;
        if (cVar == null || cVar.i() != mVar) {
            if (this.f45405f) {
                throw new AndroidRuntimeException("Animations are still running and the animationhandler should not be set at this timming");
            }
            this.f45412m = new androidx.dynamicanimation.animation.c(mVar);
        }
    }

    public T w(float f10) {
        this.f45401b = f10;
        this.f45402c = true;
        return this;
    }

    public T x(float f10) {
        this.f45400a = f10;
        return this;
    }

    abstract void y(float f10);

    @l0
    public void z() {
        if (!g().k()) {
            throw new AndroidRuntimeException("Animations may only be started on the same thread as the animation handler");
        }
        if (this.f45405f) {
            return;
        }
        A();
    }

    <K> h(K k10, androidx.dynamicanimation.animation.j<K> jVar) {
        this.f45400a = 0.0f;
        this.f45401b = Float.MAX_VALUE;
        this.f45402c = false;
        this.f45405f = false;
        this.f45406g = Float.MAX_VALUE;
        this.f45407h = -Float.MAX_VALUE;
        this.f45408i = 0L;
        this.f45410k = new ArrayList<>();
        this.f45411l = new ArrayList<>();
        this.f45403d = k10;
        this.f45404e = jVar;
        if (jVar != f45392s && jVar != f45393t && jVar != f45394u) {
            if (jVar == f45398y) {
                this.f45409j = 0.00390625f;
                return;
            } else if (jVar != f45390q && jVar != f45391r) {
                this.f45409j = 1.0f;
                return;
            } else {
                this.f45409j = 0.002f;
                return;
            }
        }
        this.f45409j = 0.1f;
    }
}