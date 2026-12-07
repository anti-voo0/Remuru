package com.google.android.material.badge;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import androidx.annotation.c1;
import androidx.annotation.f;
import androidx.annotation.g1;
import androidx.annotation.h1;
import androidx.annotation.i1;
import androidx.annotation.l;
import androidx.annotation.o0;
import androidx.annotation.o1;
import androidx.annotation.q0;
import androidx.annotation.r;
import androidx.annotation.t0;
import androidx.annotation.u0;
import com.google.android.material.internal.c0;
import java.util.Locale;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public final class BadgeState {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f77954m = "badge";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final State f77955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final State f77956b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final float f77957c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final float f77958d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final float f77959e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final float f77960f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final float f77961g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final float f77962h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final int f77963i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final int f77964j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f77965k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f77966l;

    BadgeState(Context context, @o1 int i10, @f int i11, @h1 int i12, @q0 State state) {
        State state2 = new State();
        this.f77956b = state2;
        state = state == null ? new State() : state;
        if (i10 != 0) {
            state.f77967a = i10;
        }
        TypedArray typedArrayC = c(context, state.f77967a, i11, i12);
        Resources resources = context.getResources();
        this.f77957c = typedArrayC.getDimensionPixelSize(a.o.f106705z, -1);
        this.f77963i = context.getResources().getDimensionPixelSize(a.f.te);
        this.f77964j = context.getResources().getDimensionPixelSize(a.f.we);
        this.f77958d = typedArrayC.getDimensionPixelSize(a.o.J, -1);
        this.f77959e = typedArrayC.getDimension(a.o.H, resources.getDimension(a.f.A0));
        this.f77961g = typedArrayC.getDimension(a.o.M, resources.getDimension(a.f.E0));
        this.f77960f = typedArrayC.getDimension(a.o.f106691y, resources.getDimension(a.f.A0));
        this.f77962h = typedArrayC.getDimension(a.o.I, resources.getDimension(a.f.E0));
        boolean z10 = true;
        this.f77965k = typedArrayC.getInt(a.o.T, 1);
        this.f77966l = typedArrayC.getInt(a.o.f106662w, 0);
        state2.f77975i = state.f77975i == -2 ? 255 : state.f77975i;
        if (state.f77977k != -2) {
            state2.f77977k = state.f77977k;
        } else if (typedArrayC.hasValue(a.o.S)) {
            state2.f77977k = typedArrayC.getInt(a.o.S, 0);
        } else {
            state2.f77977k = -1;
        }
        if (state.f77976j != null) {
            state2.f77976j = state.f77976j;
        } else if (typedArrayC.hasValue(a.o.C)) {
            state2.f77976j = typedArrayC.getString(a.o.C);
        }
        state2.f77981o = state.f77981o;
        state2.f77982p = state.f77982p == null ? context.getString(a.m.f105920s0) : state.f77982p;
        state2.f77983q = state.f77983q == 0 ? a.l.f105864a : state.f77983q;
        state2.f77984r = state.f77984r == 0 ? a.m.J0 : state.f77984r;
        if (state.f77986t != null && !state.f77986t.booleanValue()) {
            z10 = false;
        }
        state2.f77986t = Boolean.valueOf(z10);
        state2.f77978l = state.f77978l == -2 ? typedArrayC.getInt(a.o.Q, -2) : state.f77978l;
        state2.f77979m = state.f77979m == -2 ? typedArrayC.getInt(a.o.R, -2) : state.f77979m;
        state2.f77971e = Integer.valueOf(state.f77971e == null ? typedArrayC.getResourceId(a.o.A, a.n.J3) : state.f77971e.intValue());
        state2.f77972f = Integer.valueOf(state.f77972f == null ? typedArrayC.getResourceId(a.o.B, 0) : state.f77972f.intValue());
        state2.f77973g = Integer.valueOf(state.f77973g == null ? typedArrayC.getResourceId(a.o.K, a.n.J3) : state.f77973g.intValue());
        state2.f77974h = Integer.valueOf(state.f77974h == null ? typedArrayC.getResourceId(a.o.L, 0) : state.f77974h.intValue());
        state2.f77968b = Integer.valueOf(state.f77968b == null ? com.google.android.material.resources.c.a(context, typedArrayC, a.o.f106647v).getDefaultColor() : state.f77968b.intValue());
        state2.f77970d = Integer.valueOf(state.f77970d == null ? typedArrayC.getResourceId(a.o.D, a.n.C6) : state.f77970d.intValue());
        if (state.f77969c != null) {
            state2.f77969c = state.f77969c;
        } else if (typedArrayC.hasValue(a.o.E)) {
            state2.f77969c = Integer.valueOf(com.google.android.material.resources.c.a(context, typedArrayC, a.o.E).getDefaultColor());
        } else {
            state2.f77969c = Integer.valueOf(new com.google.android.material.resources.d(context, state2.f77970d.intValue()).k().getDefaultColor());
        }
        state2.f77985s = Integer.valueOf(state.f77985s == null ? typedArrayC.getInt(a.o.f106677x, 8388661) : state.f77985s.intValue());
        state2.f77987u = Integer.valueOf(state.f77987u == null ? typedArrayC.getDimensionPixelSize(a.o.G, resources.getDimensionPixelSize(a.f.ue)) : state.f77987u.intValue());
        state2.f77988v = Integer.valueOf(state.f77988v == null ? typedArrayC.getDimensionPixelSize(a.o.F, resources.getDimensionPixelSize(a.f.G0)) : state.f77988v.intValue());
        state2.f77989w = Integer.valueOf(state.f77989w == null ? typedArrayC.getDimensionPixelOffset(a.o.N, 0) : state.f77989w.intValue());
        state2.f77990x = Integer.valueOf(state.f77990x == null ? typedArrayC.getDimensionPixelOffset(a.o.U, 0) : state.f77990x.intValue());
        state2.f77991y = Integer.valueOf(state.f77991y == null ? typedArrayC.getDimensionPixelOffset(a.o.O, state2.f77989w.intValue()) : state.f77991y.intValue());
        state2.f77992z = Integer.valueOf(state.f77992z == null ? typedArrayC.getDimensionPixelOffset(a.o.V, state2.f77990x.intValue()) : state.f77992z.intValue());
        state2.C = Integer.valueOf(state.C == null ? typedArrayC.getDimensionPixelOffset(a.o.P, 0) : state.C.intValue());
        state2.A = Integer.valueOf(state.A == null ? 0 : state.A.intValue());
        state2.B = Integer.valueOf(state.B == null ? 0 : state.B.intValue());
        state2.D = Boolean.valueOf(state.D == null ? typedArrayC.getBoolean(a.o.f106632u, false) : state.D.booleanValue());
        typedArrayC.recycle();
        if (state.f77980n == null) {
            state2.f77980n = Locale.getDefault(Locale.Category.FORMAT);
        } else {
            state2.f77980n = state.f77980n;
        }
        this.f77955a = state;
    }

    private static int J(Context context, @o0 TypedArray typedArray, @i1 int i10) {
        return com.google.android.material.resources.c.a(context, typedArray, i10).getDefaultColor();
    }

    private TypedArray c(Context context, @o1 int i10, @f int i11, @h1 int i12) {
        AttributeSet attributeSetK;
        int styleAttribute;
        if (i10 != 0) {
            attributeSetK = com.google.android.material.drawable.d.k(context, i10, "badge");
            styleAttribute = attributeSetK.getStyleAttribute();
        } else {
            attributeSetK = null;
            styleAttribute = 0;
        }
        return c0.k(context, attributeSetK, a.o.f106617t, i11, styleAttribute == 0 ? i12 : styleAttribute, new int[0]);
    }

    State A() {
        return this.f77955a;
    }

    String B() {
        return this.f77956b.f77976j;
    }

    @h1
    int C() {
        return this.f77956b.f77970d.intValue();
    }

    @r(unit = 1)
    int D() {
        return this.f77956b.f77992z.intValue();
    }

    @r(unit = 1)
    int E() {
        return this.f77956b.f77990x.intValue();
    }

    boolean F() {
        return this.f77956b.f77977k != -1;
    }

    boolean G() {
        return this.f77956b.f77976j != null;
    }

    @Deprecated
    boolean H() {
        return this.f77956b.D.booleanValue();
    }

    boolean I() {
        return this.f77956b.f77986t.booleanValue();
    }

    void K(@r(unit = 1) int i10) {
        this.f77955a.A = Integer.valueOf(i10);
        this.f77956b.A = Integer.valueOf(i10);
    }

    void L(@r(unit = 1) int i10) {
        this.f77955a.B = Integer.valueOf(i10);
        this.f77956b.B = Integer.valueOf(i10);
    }

    void M(int i10) {
        this.f77955a.f77975i = i10;
        this.f77956b.f77975i = i10;
    }

    @Deprecated
    void N(boolean z10) {
        this.f77955a.D = Boolean.valueOf(z10);
        this.f77956b.D = Boolean.valueOf(z10);
    }

    void O(@l int i10) {
        this.f77955a.f77968b = Integer.valueOf(i10);
        this.f77956b.f77968b = Integer.valueOf(i10);
    }

    void P(int i10) {
        this.f77955a.f77985s = Integer.valueOf(i10);
        this.f77956b.f77985s = Integer.valueOf(i10);
    }

    void Q(@u0 int i10) {
        this.f77955a.f77987u = Integer.valueOf(i10);
        this.f77956b.f77987u = Integer.valueOf(i10);
    }

    void R(int i10) {
        this.f77955a.f77972f = Integer.valueOf(i10);
        this.f77956b.f77972f = Integer.valueOf(i10);
    }

    void S(int i10) {
        this.f77955a.f77971e = Integer.valueOf(i10);
        this.f77956b.f77971e = Integer.valueOf(i10);
    }

    void T(@l int i10) {
        this.f77955a.f77969c = Integer.valueOf(i10);
        this.f77956b.f77969c = Integer.valueOf(i10);
    }

    void U(@u0 int i10) {
        this.f77955a.f77988v = Integer.valueOf(i10);
        this.f77956b.f77988v = Integer.valueOf(i10);
    }

    void V(int i10) {
        this.f77955a.f77974h = Integer.valueOf(i10);
        this.f77956b.f77974h = Integer.valueOf(i10);
    }

    void W(int i10) {
        this.f77955a.f77973g = Integer.valueOf(i10);
        this.f77956b.f77973g = Integer.valueOf(i10);
    }

    void X(@g1 int i10) {
        this.f77955a.f77984r = i10;
        this.f77956b.f77984r = i10;
    }

    void Y(CharSequence charSequence) {
        this.f77955a.f77981o = charSequence;
        this.f77956b.f77981o = charSequence;
    }

    void Z(CharSequence charSequence) {
        this.f77955a.f77982p = charSequence;
        this.f77956b.f77982p = charSequence;
    }

    void a() {
        g0(-1);
    }

    void a0(@t0 int i10) {
        this.f77955a.f77983q = i10;
        this.f77956b.f77983q = i10;
    }

    void b() {
        i0(null);
    }

    void b0(@r(unit = 1) int i10) {
        this.f77955a.f77991y = Integer.valueOf(i10);
        this.f77956b.f77991y = Integer.valueOf(i10);
    }

    void c0(@r(unit = 1) int i10) {
        this.f77955a.f77989w = Integer.valueOf(i10);
        this.f77956b.f77989w = Integer.valueOf(i10);
    }

    @r(unit = 1)
    int d() {
        return this.f77956b.A.intValue();
    }

    void d0(@r(unit = 1) int i10) {
        this.f77955a.C = Integer.valueOf(i10);
        this.f77956b.C = Integer.valueOf(i10);
    }

    @r(unit = 1)
    int e() {
        return this.f77956b.B.intValue();
    }

    void e0(int i10) {
        this.f77955a.f77978l = i10;
        this.f77956b.f77978l = i10;
    }

    int f() {
        return this.f77956b.f77975i;
    }

    void f0(int i10) {
        this.f77955a.f77979m = i10;
        this.f77956b.f77979m = i10;
    }

    @l
    int g() {
        return this.f77956b.f77968b.intValue();
    }

    void g0(int i10) {
        this.f77955a.f77977k = i10;
        this.f77956b.f77977k = i10;
    }

    int h() {
        return this.f77956b.f77985s.intValue();
    }

    void h0(Locale locale) {
        this.f77955a.f77980n = locale;
        this.f77956b.f77980n = locale;
    }

    @u0
    int i() {
        return this.f77956b.f77987u.intValue();
    }

    void i0(String str) {
        this.f77955a.f77976j = str;
        this.f77956b.f77976j = str;
    }

    int j() {
        return this.f77956b.f77972f.intValue();
    }

    void j0(@h1 int i10) {
        this.f77955a.f77970d = Integer.valueOf(i10);
        this.f77956b.f77970d = Integer.valueOf(i10);
    }

    int k() {
        return this.f77956b.f77971e.intValue();
    }

    void k0(@r(unit = 1) int i10) {
        this.f77955a.f77992z = Integer.valueOf(i10);
        this.f77956b.f77992z = Integer.valueOf(i10);
    }

    @l
    int l() {
        return this.f77956b.f77969c.intValue();
    }

    void l0(@r(unit = 1) int i10) {
        this.f77955a.f77990x = Integer.valueOf(i10);
        this.f77956b.f77990x = Integer.valueOf(i10);
    }

    @u0
    int m() {
        return this.f77956b.f77988v.intValue();
    }

    void m0(boolean z10) {
        this.f77955a.f77986t = Boolean.valueOf(z10);
        this.f77956b.f77986t = Boolean.valueOf(z10);
    }

    int n() {
        return this.f77956b.f77974h.intValue();
    }

    int o() {
        return this.f77956b.f77973g.intValue();
    }

    @g1
    int p() {
        return this.f77956b.f77984r;
    }

    CharSequence q() {
        return this.f77956b.f77981o;
    }

    CharSequence r() {
        return this.f77956b.f77982p;
    }

    @t0
    int s() {
        return this.f77956b.f77983q;
    }

    @r(unit = 1)
    int t() {
        return this.f77956b.f77991y.intValue();
    }

    @r(unit = 1)
    int u() {
        return this.f77956b.f77989w.intValue();
    }

    @r(unit = 1)
    int v() {
        return this.f77956b.C.intValue();
    }

    int w() {
        return this.f77956b.f77978l;
    }

    int x() {
        return this.f77956b.f77979m;
    }

    int y() {
        return this.f77956b.f77977k;
    }

    Locale z() {
        return this.f77956b.f77980n;
    }

    public static final class State implements Parcelable {
        public static final Parcelable.Creator<State> CREATOR = new a();
        private static final int F = -1;
        private static final int G = -2;

        @r(unit = 1)
        private Integer A;

        @r(unit = 1)
        private Integer B;

        @r(unit = 1)
        private Integer C;
        private Boolean D;
        private Integer E;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @o1
        private int f77967a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @l
        private Integer f77968b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @l
        private Integer f77969c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @h1
        private Integer f77970d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @h1
        private Integer f77971e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @h1
        private Integer f77972f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @h1
        private Integer f77973g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @h1
        private Integer f77974h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f77975i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @q0
        private String f77976j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f77977k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f77978l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f77979m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private Locale f77980n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        @q0
        private CharSequence f77981o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        @q0
        private CharSequence f77982p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        @t0
        private int f77983q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        @g1
        private int f77984r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private Integer f77985s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private Boolean f77986t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        @u0
        private Integer f77987u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        @u0
        private Integer f77988v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        @r(unit = 1)
        private Integer f77989w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        @r(unit = 1)
        private Integer f77990x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        @r(unit = 1)
        private Integer f77991y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        @r(unit = 1)
        private Integer f77992z;

        class a implements Parcelable.Creator<State> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            @o0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public State createFromParcel(@o0 Parcel parcel) {
                return new State(parcel);
            }

            @Override // android.os.Parcelable.Creator
            @o0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public State[] newArray(int i10) {
                return new State[i10];
            }
        }

        public State() {
            this.f77975i = 255;
            this.f77977k = -2;
            this.f77978l = -2;
            this.f77979m = -2;
            this.f77986t = Boolean.TRUE;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@o0 Parcel parcel, int i10) {
            parcel.writeInt(this.f77967a);
            parcel.writeSerializable(this.f77968b);
            parcel.writeSerializable(this.f77969c);
            parcel.writeSerializable(this.f77970d);
            parcel.writeSerializable(this.f77971e);
            parcel.writeSerializable(this.f77972f);
            parcel.writeSerializable(this.f77973g);
            parcel.writeSerializable(this.f77974h);
            parcel.writeInt(this.f77975i);
            parcel.writeString(this.f77976j);
            parcel.writeInt(this.f77977k);
            parcel.writeInt(this.f77978l);
            parcel.writeInt(this.f77979m);
            CharSequence charSequence = this.f77981o;
            parcel.writeString(charSequence != null ? charSequence.toString() : null);
            CharSequence charSequence2 = this.f77982p;
            parcel.writeString(charSequence2 != null ? charSequence2.toString() : null);
            parcel.writeInt(this.f77983q);
            parcel.writeSerializable(this.f77985s);
            parcel.writeSerializable(this.f77987u);
            parcel.writeSerializable(this.f77988v);
            parcel.writeSerializable(this.f77989w);
            parcel.writeSerializable(this.f77990x);
            parcel.writeSerializable(this.f77991y);
            parcel.writeSerializable(this.f77992z);
            parcel.writeSerializable(this.C);
            parcel.writeSerializable(this.A);
            parcel.writeSerializable(this.B);
            parcel.writeSerializable(this.f77986t);
            parcel.writeSerializable(this.f77980n);
            parcel.writeSerializable(this.D);
            parcel.writeSerializable(this.E);
        }

        State(@o0 Parcel parcel) {
            this.f77975i = 255;
            this.f77977k = -2;
            this.f77978l = -2;
            this.f77979m = -2;
            this.f77986t = Boolean.TRUE;
            this.f77967a = parcel.readInt();
            this.f77968b = (Integer) parcel.readSerializable();
            this.f77969c = (Integer) parcel.readSerializable();
            this.f77970d = (Integer) parcel.readSerializable();
            this.f77971e = (Integer) parcel.readSerializable();
            this.f77972f = (Integer) parcel.readSerializable();
            this.f77973g = (Integer) parcel.readSerializable();
            this.f77974h = (Integer) parcel.readSerializable();
            this.f77975i = parcel.readInt();
            this.f77976j = parcel.readString();
            this.f77977k = parcel.readInt();
            this.f77978l = parcel.readInt();
            this.f77979m = parcel.readInt();
            this.f77981o = parcel.readString();
            this.f77982p = parcel.readString();
            this.f77983q = parcel.readInt();
            this.f77985s = (Integer) parcel.readSerializable();
            this.f77987u = (Integer) parcel.readSerializable();
            this.f77988v = (Integer) parcel.readSerializable();
            this.f77989w = (Integer) parcel.readSerializable();
            this.f77990x = (Integer) parcel.readSerializable();
            this.f77991y = (Integer) parcel.readSerializable();
            this.f77992z = (Integer) parcel.readSerializable();
            this.C = (Integer) parcel.readSerializable();
            this.A = (Integer) parcel.readSerializable();
            this.B = (Integer) parcel.readSerializable();
            this.f77986t = (Boolean) parcel.readSerializable();
            this.f77980n = (Locale) parcel.readSerializable();
            this.D = (Boolean) parcel.readSerializable();
            this.E = (Integer) parcel.readSerializable();
        }
    }
}