package com.google.android.material.shape;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import androidx.annotation.c1;
import androidx.annotation.h1;
import androidx.annotation.o0;
import k5.a;

/* JADX INFO: compiled from: ShapeAppearanceModel.java */
/* JADX INFO: loaded from: classes4.dex */
public class r implements q {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f80608m = 4;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f80609n = 1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f80610o = 2;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f80611p = 4;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f80612q = 8;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final e f80613r = new o(0.5f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    f f80614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    f f80615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    f f80616c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    f f80617d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    e f80618e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    e f80619f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    e f80620g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    e f80621h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    h f80622i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    h f80623j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    h f80624k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    h f80625l;

    /* JADX INFO: compiled from: ShapeAppearanceModel.java */
    @c1({c1.a.LIBRARY_GROUP})
    public interface c {
        @o0
        e a(@o0 e eVar);
    }

    @o0
    public static b g() {
        return new b();
    }

    @o0
    public static b h(Context context, @h1 int i10, @h1 int i11) {
        return i(context, i10, i11, 0);
    }

    @o0
    private static b i(Context context, @h1 int i10, @h1 int i11, int i12) {
        return j(context, i10, i11, new com.google.android.material.shape.a(i12));
    }

    @o0
    private static b j(Context context, @h1 int i10, @h1 int i11, @o0 e eVar) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i10);
        if (i11 != 0) {
            contextThemeWrapper.getTheme().applyStyle(i11, true);
        }
        return o(contextThemeWrapper.obtainStyledAttributes(a.o.Gb), eVar);
    }

    @o0
    public static b k(@o0 Context context, AttributeSet attributeSet, @androidx.annotation.f int i10, @h1 int i11) {
        return l(context, attributeSet, i10, i11, 0);
    }

    @o0
    public static b l(@o0 Context context, AttributeSet attributeSet, @androidx.annotation.f int i10, @h1 int i11, int i12) {
        return m(context, attributeSet, i10, i11, new com.google.android.material.shape.a(i12));
    }

    @o0
    public static b m(@o0 Context context, AttributeSet attributeSet, @androidx.annotation.f int i10, @h1 int i11, @o0 e eVar) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.o.P7, i10, i11);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(a.o.Q7, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(a.o.R7, 0);
        typedArrayObtainStyledAttributes.recycle();
        return j(context, resourceId, resourceId2, eVar);
    }

    @o0
    public static b n(@o0 Resources.Theme theme, @h1 int i10) {
        return o(theme.obtainStyledAttributes(i10, a.o.Gb), new com.google.android.material.shape.a(0.0f));
    }

    @o0
    private static b o(TypedArray typedArray, @o0 e eVar) {
        try {
            int i10 = typedArray.getInt(a.o.Hb, 0);
            int i11 = typedArray.getInt(a.o.Kb, i10);
            int i12 = typedArray.getInt(a.o.Lb, i10);
            int i13 = typedArray.getInt(a.o.Jb, i10);
            int i14 = typedArray.getInt(a.o.Ib, i10);
            e eVarV = v(typedArray, a.o.Mb, eVar);
            e eVarV2 = v(typedArray, a.o.Pb, eVarV);
            e eVarV3 = v(typedArray, a.o.Qb, eVarV);
            e eVarV4 = v(typedArray, a.o.Ob, eVarV);
            e eVarV5 = v(typedArray, a.o.Nb, eVarV);
            b bVar = new b();
            bVar.J(i11, eVarV2);
            bVar.O(i12, eVarV3);
            bVar.A(i13, eVarV4);
            bVar.v(i14, eVarV5);
            return bVar;
        } finally {
            typedArray.recycle();
        }
    }

    static boolean p(int i10, int i11) {
        return (i11 | i10) == i10;
    }

    @c1({c1.a.LIBRARY_GROUP})
    @o0
    public static e v(@o0 TypedArray typedArray, int i10, @o0 e eVar) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i10);
        if (typedValuePeekValue != null) {
            int i11 = typedValuePeekValue.type;
            if (i11 == 5) {
                return new com.google.android.material.shape.a(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i11 == 6) {
                return new o(typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return eVar;
    }

    @o0
    public e A() {
        return this.f80618e;
    }

    @o0
    public f B() {
        return this.f80615b;
    }

    @o0
    public e C() {
        return this.f80619f;
    }

    @c1({c1.a.LIBRARY_GROUP})
    public boolean D() {
        return (this.f80615b instanceof p) && (this.f80614a instanceof p) && (this.f80616c instanceof p) && (this.f80617d instanceof p);
    }

    @c1({c1.a.LIBRARY_GROUP})
    public boolean E(@o0 RectF rectF) {
        boolean z10 = this.f80625l.getClass().equals(h.class) && this.f80623j.getClass().equals(h.class) && this.f80622i.getClass().equals(h.class) && this.f80624k.getClass().equals(h.class);
        float fA = this.f80618e.a(rectF);
        return z10 && ((this.f80619f.a(rectF) > fA ? 1 : (this.f80619f.a(rectF) == fA ? 0 : -1)) == 0 && (this.f80621h.a(rectF) > fA ? 1 : (this.f80621h.a(rectF) == fA ? 0 : -1)) == 0 && (this.f80620g.a(rectF) > fA ? 1 : (this.f80620g.a(rectF) == fA ? 0 : -1)) == 0) && D();
    }

    @o0
    public b F() {
        return new b(this);
    }

    @c1({c1.a.LIBRARY_GROUP})
    @o0
    public r G(@o0 c cVar) {
        b bVarF = F();
        bVarF.M(cVar.a(A()));
        bVarF.R(cVar.a(C()));
        bVarF.y(cVar.a(s()));
        bVarF.D(cVar.a(u()));
        return bVarF.m();
    }

    @Override // com.google.android.material.shape.q
    @o0
    public r a(float f10) {
        b bVarF = F();
        bVarF.o(f10);
        return bVarF.m();
    }

    @Override // com.google.android.material.shape.q
    @o0
    public r b(@o0 int[] iArr) {
        return this;
    }

    @Override // com.google.android.material.shape.q
    @o0
    public r c(@o0 e eVar) {
        b bVarF = F();
        bVarF.p(eVar);
        return bVarF.m();
    }

    @Override // com.google.android.material.shape.q
    @o0
    public r d() {
        return this;
    }

    @Override // com.google.android.material.shape.q
    @o0
    public r[] e() {
        return new r[]{this};
    }

    @Override // com.google.android.material.shape.q
    public boolean f() {
        return false;
    }

    @o0
    public h q() {
        return this.f80624k;
    }

    @o0
    public f r() {
        return this.f80617d;
    }

    @o0
    public e s() {
        return this.f80621h;
    }

    @o0
    public f t() {
        return this.f80616c;
    }

    @o0
    public String toString() {
        return "[" + A() + ", " + C() + ", " + u() + ", " + s() + "]";
    }

    @o0
    public e u() {
        return this.f80620g;
    }

    @o0
    public h w() {
        return this.f80625l;
    }

    @o0
    public h x() {
        return this.f80623j;
    }

    @o0
    public h y() {
        return this.f80622i;
    }

    @o0
    public f z() {
        return this.f80614a;
    }

    private r(@o0 b bVar) {
        this.f80614a = bVar.f80626a;
        this.f80615b = bVar.f80627b;
        this.f80616c = bVar.f80628c;
        this.f80617d = bVar.f80629d;
        this.f80618e = bVar.f80630e;
        this.f80619f = bVar.f80631f;
        this.f80620g = bVar.f80632g;
        this.f80621h = bVar.f80633h;
        this.f80622i = bVar.f80634i;
        this.f80623j = bVar.f80635j;
        this.f80624k = bVar.f80636k;
        this.f80625l = bVar.f80637l;
    }

    public r() {
        this.f80614a = new p();
        this.f80615b = new p();
        this.f80616c = new p();
        this.f80617d = new p();
        this.f80618e = new com.google.android.material.shape.a(0.0f);
        this.f80619f = new com.google.android.material.shape.a(0.0f);
        this.f80620g = new com.google.android.material.shape.a(0.0f);
        this.f80621h = new com.google.android.material.shape.a(0.0f);
        this.f80622i = new h();
        this.f80623j = new h();
        this.f80624k = new h();
        this.f80625l = new h();
    }

    /* JADX INFO: compiled from: ShapeAppearanceModel.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @o0
        private f f80626a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @o0
        private f f80627b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @o0
        private f f80628c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @o0
        private f f80629d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @o0
        private e f80630e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @o0
        private e f80631f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @o0
        private e f80632g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @o0
        private e f80633h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @o0
        private h f80634i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @o0
        private h f80635j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @o0
        private h f80636k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @o0
        private h f80637l;

        public b() {
            this.f80626a = new p();
            this.f80627b = new p();
            this.f80628c = new p();
            this.f80629d = new p();
            this.f80630e = new com.google.android.material.shape.a(0.0f);
            this.f80631f = new com.google.android.material.shape.a(0.0f);
            this.f80632g = new com.google.android.material.shape.a(0.0f);
            this.f80633h = new com.google.android.material.shape.a(0.0f);
            this.f80634i = new h();
            this.f80635j = new h();
            this.f80636k = new h();
            this.f80637l = new h();
        }

        private static float n(f fVar) {
            if (fVar instanceof p) {
                return ((p) fVar).f80607a;
            }
            if (fVar instanceof g) {
                return ((g) fVar).f80516a;
            }
            return -1.0f;
        }

        @o0
        @y5.a
        public b A(int i10, @o0 e eVar) {
            B(l.a(i10));
            this.f80632g = eVar;
            return this;
        }

        @o0
        @y5.a
        public b B(@o0 f fVar) {
            this.f80628c = fVar;
            float fN = n(fVar);
            if (fN != -1.0f) {
                C(fN);
            }
            return this;
        }

        @o0
        @y5.a
        public b C(@androidx.annotation.r float f10) {
            this.f80632g = new com.google.android.material.shape.a(f10);
            return this;
        }

        @o0
        @y5.a
        public b D(@o0 e eVar) {
            this.f80632g = eVar;
            return this;
        }

        @o0
        @y5.a
        public b E(int i10, @o0 e eVar) {
            if (r.p(i10, 1)) {
                this.f80630e = eVar;
            }
            if (r.p(i10, 2)) {
                this.f80631f = eVar;
            }
            if (r.p(i10, 4)) {
                this.f80633h = eVar;
            }
            if (r.p(i10, 8)) {
                this.f80632g = eVar;
            }
            return this;
        }

        @o0
        @y5.a
        public b F(@o0 h hVar) {
            this.f80637l = hVar;
            return this;
        }

        @o0
        @y5.a
        public b G(@o0 h hVar) {
            this.f80635j = hVar;
            return this;
        }

        @o0
        @y5.a
        public b H(@o0 h hVar) {
            this.f80634i = hVar;
            return this;
        }

        @o0
        @y5.a
        public b I(int i10, @androidx.annotation.r float f10) {
            K(l.a(i10));
            L(f10);
            return this;
        }

        @o0
        @y5.a
        public b J(int i10, @o0 e eVar) {
            K(l.a(i10));
            this.f80630e = eVar;
            return this;
        }

        @o0
        @y5.a
        public b K(@o0 f fVar) {
            this.f80626a = fVar;
            float fN = n(fVar);
            if (fN != -1.0f) {
                L(fN);
            }
            return this;
        }

        @o0
        @y5.a
        public b L(@androidx.annotation.r float f10) {
            this.f80630e = new com.google.android.material.shape.a(f10);
            return this;
        }

        @o0
        @y5.a
        public b M(@o0 e eVar) {
            this.f80630e = eVar;
            return this;
        }

        @o0
        @y5.a
        public b N(int i10, @androidx.annotation.r float f10) {
            P(l.a(i10));
            Q(f10);
            return this;
        }

        @o0
        @y5.a
        public b O(int i10, @o0 e eVar) {
            P(l.a(i10));
            this.f80631f = eVar;
            return this;
        }

        @o0
        @y5.a
        public b P(@o0 f fVar) {
            this.f80627b = fVar;
            float fN = n(fVar);
            if (fN != -1.0f) {
                Q(fN);
            }
            return this;
        }

        @o0
        @y5.a
        public b Q(@androidx.annotation.r float f10) {
            this.f80631f = new com.google.android.material.shape.a(f10);
            return this;
        }

        @o0
        @y5.a
        public b R(@o0 e eVar) {
            this.f80631f = eVar;
            return this;
        }

        @o0
        public r m() {
            return new r(this);
        }

        @o0
        @y5.a
        public b o(@androidx.annotation.r float f10) {
            L(f10);
            Q(f10);
            C(f10);
            x(f10);
            return this;
        }

        @o0
        @y5.a
        public b p(@o0 e eVar) {
            this.f80630e = eVar;
            this.f80631f = eVar;
            this.f80632g = eVar;
            this.f80633h = eVar;
            return this;
        }

        @o0
        @y5.a
        public b q(int i10, @androidx.annotation.r float f10) {
            r(l.a(i10));
            o(f10);
            return this;
        }

        @o0
        @y5.a
        public b r(@o0 f fVar) {
            K(fVar);
            P(fVar);
            B(fVar);
            w(fVar);
            return this;
        }

        @o0
        @y5.a
        public b s(@o0 h hVar) {
            this.f80637l = hVar;
            this.f80634i = hVar;
            this.f80635j = hVar;
            this.f80636k = hVar;
            return this;
        }

        @o0
        @y5.a
        public b t(@o0 h hVar) {
            this.f80636k = hVar;
            return this;
        }

        @o0
        @y5.a
        public b u(int i10, @androidx.annotation.r float f10) {
            w(l.a(i10));
            x(f10);
            return this;
        }

        @o0
        @y5.a
        public b v(int i10, @o0 e eVar) {
            w(l.a(i10));
            this.f80633h = eVar;
            return this;
        }

        @o0
        @y5.a
        public b w(@o0 f fVar) {
            this.f80629d = fVar;
            float fN = n(fVar);
            if (fN != -1.0f) {
                x(fN);
            }
            return this;
        }

        @o0
        @y5.a
        public b x(@androidx.annotation.r float f10) {
            this.f80633h = new com.google.android.material.shape.a(f10);
            return this;
        }

        @o0
        @y5.a
        public b y(@o0 e eVar) {
            this.f80633h = eVar;
            return this;
        }

        @o0
        @y5.a
        public b z(int i10, @androidx.annotation.r float f10) {
            B(l.a(i10));
            C(f10);
            return this;
        }

        public b(@o0 r rVar) {
            this.f80626a = new p();
            this.f80627b = new p();
            this.f80628c = new p();
            this.f80629d = new p();
            this.f80630e = new com.google.android.material.shape.a(0.0f);
            this.f80631f = new com.google.android.material.shape.a(0.0f);
            this.f80632g = new com.google.android.material.shape.a(0.0f);
            this.f80633h = new com.google.android.material.shape.a(0.0f);
            this.f80634i = new h();
            this.f80635j = new h();
            this.f80636k = new h();
            this.f80637l = new h();
            this.f80626a = rVar.f80614a;
            this.f80627b = rVar.f80615b;
            this.f80628c = rVar.f80616c;
            this.f80629d = rVar.f80617d;
            this.f80630e = rVar.f80618e;
            this.f80631f = rVar.f80619f;
            this.f80632g = rVar.f80620g;
            this.f80633h = rVar.f80621h;
            this.f80634i = rVar.f80622i;
            this.f80635j = rVar.f80623j;
            this.f80636k = rVar.f80624k;
            this.f80637l = rVar.f80625l;
        }
    }
}