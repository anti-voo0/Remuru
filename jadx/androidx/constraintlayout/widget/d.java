package androidx.constraintlayout.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: ConstraintProperties.java */
/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f41080c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f41081d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f41082e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f41083f = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f41084g = 5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f41085h = 6;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f41086i = 7;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f41087j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f41088k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f41089l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f41090m = -2;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f41091n = 1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f41092o = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ConstraintLayout.LayoutParams f41093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    View f41094b;

    public d(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ConstraintLayout.LayoutParams)) {
            throw new RuntimeException("Only children of ConstraintLayout.LayoutParams supported");
        }
        this.f41093a = (ConstraintLayout.LayoutParams) layoutParams;
        this.f41094b = view;
    }

    private String K(int i10) {
        switch (i10) {
            case 1:
                return "left";
            case 2:
                return "right";
            case 3:
                return "top";
            case 4:
                return "bottom";
            case 5:
                return "baseline";
            case 6:
                return "start";
            case 7:
                return "end";
            default:
                return "undefined";
        }
    }

    public d A(float f10) {
        this.f41093a.L = f10;
        return this;
    }

    public d B(int i10, int i11) {
        switch (i10) {
            case 1:
                ((ViewGroup.MarginLayoutParams) this.f41093a).leftMargin = i11;
                return this;
            case 2:
                ((ViewGroup.MarginLayoutParams) this.f41093a).rightMargin = i11;
                return this;
            case 3:
                ((ViewGroup.MarginLayoutParams) this.f41093a).topMargin = i11;
                return this;
            case 4:
                ((ViewGroup.MarginLayoutParams) this.f41093a).bottomMargin = i11;
                return this;
            case 5:
                throw new IllegalArgumentException("baseline does not support margins");
            case 6:
                this.f41093a.setMarginStart(i11);
                return this;
            case 7:
                this.f41093a.setMarginEnd(i11);
                return this;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    public d C(int i10) {
        switch (i10) {
            case 1:
                ConstraintLayout.LayoutParams layoutParams = this.f41093a;
                layoutParams.f40933f = -1;
                layoutParams.f40931e = -1;
                ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = -1;
                layoutParams.f40967w = Integer.MIN_VALUE;
                return this;
            case 2:
                ConstraintLayout.LayoutParams layoutParams2 = this.f41093a;
                layoutParams2.f40937h = -1;
                layoutParams2.f40935g = -1;
                ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = -1;
                layoutParams2.f40970y = Integer.MIN_VALUE;
                return this;
            case 3:
                ConstraintLayout.LayoutParams layoutParams3 = this.f41093a;
                layoutParams3.f40941j = -1;
                layoutParams3.f40939i = -1;
                ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = -1;
                layoutParams3.f40969x = Integer.MIN_VALUE;
                return this;
            case 4:
                ConstraintLayout.LayoutParams layoutParams4 = this.f41093a;
                layoutParams4.f40943k = -1;
                layoutParams4.f40945l = -1;
                ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin = -1;
                layoutParams4.f40971z = Integer.MIN_VALUE;
                return this;
            case 5:
                this.f41093a.f40947m = -1;
                return this;
            case 6:
                ConstraintLayout.LayoutParams layoutParams5 = this.f41093a;
                layoutParams5.f40959s = -1;
                layoutParams5.f40961t = -1;
                layoutParams5.setMarginStart(-1);
                this.f41093a.A = Integer.MIN_VALUE;
                return this;
            case 7:
                ConstraintLayout.LayoutParams layoutParams6 = this.f41093a;
                layoutParams6.f40963u = -1;
                layoutParams6.f40965v = -1;
                layoutParams6.setMarginEnd(-1);
                this.f41093a.B = Integer.MIN_VALUE;
                return this;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    public d D() {
        ConstraintLayout.LayoutParams layoutParams = this.f41093a;
        int i10 = layoutParams.f40933f;
        int i11 = layoutParams.f40935g;
        if (i10 != -1 || i11 != -1) {
            d dVar = new d(((ViewGroup) this.f41094b.getParent()).findViewById(i10));
            d dVar2 = new d(((ViewGroup) this.f41094b.getParent()).findViewById(i11));
            ConstraintLayout.LayoutParams layoutParams2 = this.f41093a;
            if (i10 != -1 && i11 != -1) {
                dVar.m(2, i11, 1, 0);
                dVar2.m(1, i10, 2, 0);
            } else if (i10 != -1 || i11 != -1) {
                int i12 = layoutParams2.f40937h;
                if (i12 != -1) {
                    dVar.m(2, i12, 2, 0);
                } else {
                    int i13 = layoutParams2.f40931e;
                    if (i13 != -1) {
                        dVar2.m(1, i13, 1, 0);
                    }
                }
            }
            C(1);
            C(2);
            return this;
        }
        int i14 = layoutParams.f40959s;
        int i15 = layoutParams.f40963u;
        if (i14 != -1 || i15 != -1) {
            d dVar3 = new d(((ViewGroup) this.f41094b.getParent()).findViewById(i14));
            d dVar4 = new d(((ViewGroup) this.f41094b.getParent()).findViewById(i15));
            ConstraintLayout.LayoutParams layoutParams3 = this.f41093a;
            if (i14 != -1 && i15 != -1) {
                dVar3.m(7, i15, 6, 0);
                dVar4.m(6, i10, 7, 0);
            } else if (i10 != -1 || i15 != -1) {
                int i16 = layoutParams3.f40937h;
                if (i16 != -1) {
                    dVar3.m(7, i16, 7, 0);
                } else {
                    int i17 = layoutParams3.f40931e;
                    if (i17 != -1) {
                        dVar4.m(6, i17, 6, 0);
                    }
                }
            }
        }
        C(6);
        C(7);
        return this;
    }

    public d E() {
        ConstraintLayout.LayoutParams layoutParams = this.f41093a;
        int i10 = layoutParams.f40941j;
        int i11 = layoutParams.f40943k;
        if (i10 != -1 || i11 != -1) {
            d dVar = new d(((ViewGroup) this.f41094b.getParent()).findViewById(i10));
            d dVar2 = new d(((ViewGroup) this.f41094b.getParent()).findViewById(i11));
            ConstraintLayout.LayoutParams layoutParams2 = this.f41093a;
            if (i10 != -1 && i11 != -1) {
                dVar.m(4, i11, 3, 0);
                dVar2.m(3, i10, 4, 0);
            } else if (i10 != -1 || i11 != -1) {
                int i12 = layoutParams2.f40945l;
                if (i12 != -1) {
                    dVar.m(4, i12, 4, 0);
                } else {
                    int i13 = layoutParams2.f40939i;
                    if (i13 != -1) {
                        dVar2.m(3, i13, 3, 0);
                    }
                }
            }
        }
        C(3);
        C(4);
        return this;
    }

    public d F(float f10) {
        this.f41094b.setRotation(f10);
        return this;
    }

    public d G(float f10) {
        this.f41094b.setRotationX(f10);
        return this;
    }

    public d H(float f10) {
        this.f41094b.setRotationY(f10);
        return this;
    }

    public d I(float f10) {
        this.f41094b.setScaleY(f10);
        return this;
    }

    public d J(float f10) {
        return this;
    }

    public d L(float f10, float f11) {
        this.f41094b.setPivotX(f10);
        this.f41094b.setPivotY(f11);
        return this;
    }

    public d M(float f10) {
        this.f41094b.setPivotX(f10);
        return this;
    }

    public d N(float f10) {
        this.f41094b.setPivotY(f10);
        return this;
    }

    public d O(float f10, float f11) {
        this.f41094b.setTranslationX(f10);
        this.f41094b.setTranslationY(f11);
        return this;
    }

    public d P(float f10) {
        this.f41094b.setTranslationX(f10);
        return this;
    }

    public d Q(float f10) {
        this.f41094b.setTranslationY(f10);
        return this;
    }

    public d R(float f10) {
        this.f41094b.setTranslationZ(f10);
        return this;
    }

    public d S(float f10) {
        this.f41093a.H = f10;
        return this;
    }

    public d T(int i10) {
        this.f41093a.O = i10;
        return this;
    }

    public d U(float f10) {
        this.f41093a.M = f10;
        return this;
    }

    public d V(int i10) {
        this.f41094b.setVisibility(i10);
        return this;
    }

    public d a(int i10, int i11) {
        m(1, i10, i10 == 0 ? 1 : 2, 0);
        m(2, i11, i11 == 0 ? 2 : 1, 0);
        if (i10 != 0) {
            new d(((ViewGroup) this.f41094b.getParent()).findViewById(i10)).m(2, this.f41094b.getId(), 1, 0);
        }
        if (i11 != 0) {
            new d(((ViewGroup) this.f41094b.getParent()).findViewById(i11)).m(1, this.f41094b.getId(), 2, 0);
        }
        return this;
    }

    public d b(int i10, int i11) {
        m(6, i10, i10 == 0 ? 6 : 7, 0);
        m(7, i11, i11 == 0 ? 7 : 6, 0);
        if (i10 != 0) {
            new d(((ViewGroup) this.f41094b.getParent()).findViewById(i10)).m(7, this.f41094b.getId(), 6, 0);
        }
        if (i11 != 0) {
            new d(((ViewGroup) this.f41094b.getParent()).findViewById(i11)).m(6, this.f41094b.getId(), 7, 0);
        }
        return this;
    }

    public d c(int i10, int i11) {
        m(3, i10, i10 == 0 ? 3 : 4, 0);
        m(4, i11, i11 == 0 ? 4 : 3, 0);
        if (i10 != 0) {
            new d(((ViewGroup) this.f41094b.getParent()).findViewById(i10)).m(4, this.f41094b.getId(), 3, 0);
        }
        if (i11 != 0) {
            new d(((ViewGroup) this.f41094b.getParent()).findViewById(i11)).m(3, this.f41094b.getId(), 4, 0);
        }
        return this;
    }

    public d d(float f10) {
        this.f41094b.setAlpha(f10);
        return this;
    }

    public void e() {
    }

    public d f(int i10, int i11, int i12, int i13, int i14, int i15, float f10) {
        if (i12 < 0) {
            throw new IllegalArgumentException("margin must be > 0");
        }
        if (i15 < 0) {
            throw new IllegalArgumentException("margin must be > 0");
        }
        if (f10 <= 0.0f || f10 > 1.0f) {
            throw new IllegalArgumentException("bias must be between 0 and 1 inclusive");
        }
        if (i11 == 1 || i11 == 2) {
            m(1, i10, i11, i12);
            m(2, i13, i14, i15);
            this.f41093a.G = f10;
            return this;
        }
        if (i11 == 6 || i11 == 7) {
            m(6, i10, i11, i12);
            m(7, i13, i14, i15);
            this.f41093a.G = f10;
            return this;
        }
        m(3, i10, i11, i12);
        m(4, i13, i14, i15);
        this.f41093a.H = f10;
        return this;
    }

    public d g(int i10) {
        if (i10 == 0) {
            f(0, 1, 0, 0, 2, 0, 0.5f);
            return this;
        }
        f(i10, 2, 0, i10, 1, 0, 0.5f);
        return this;
    }

    public d h(int i10, int i11, int i12, int i13, int i14, int i15, float f10) {
        m(1, i10, i11, i12);
        m(2, i13, i14, i15);
        this.f41093a.G = f10;
        return this;
    }

    public d i(int i10) {
        if (i10 == 0) {
            f(0, 6, 0, 0, 7, 0, 0.5f);
            return this;
        }
        f(i10, 7, 0, i10, 6, 0, 0.5f);
        return this;
    }

    public d j(int i10, int i11, int i12, int i13, int i14, int i15, float f10) {
        m(6, i10, i11, i12);
        m(7, i13, i14, i15);
        this.f41093a.G = f10;
        return this;
    }

    public d k(int i10) {
        if (i10 == 0) {
            f(0, 3, 0, 0, 4, 0, 0.5f);
            return this;
        }
        f(i10, 4, 0, i10, 3, 0, 0.5f);
        return this;
    }

    public d l(int i10, int i11, int i12, int i13, int i14, int i15, float f10) {
        m(3, i10, i11, i12);
        m(4, i13, i14, i15);
        this.f41093a.H = f10;
        return this;
    }

    public d m(int i10, int i11, int i12, int i13) {
        switch (i10) {
            case 1:
                if (i12 == 1) {
                    ConstraintLayout.LayoutParams layoutParams = this.f41093a;
                    layoutParams.f40931e = i11;
                    layoutParams.f40933f = -1;
                } else {
                    if (i12 != 2) {
                        throw new IllegalArgumentException(android.support.v4.media.c.a(new StringBuilder("Left to "), K(i12), " undefined"));
                    }
                    ConstraintLayout.LayoutParams layoutParams2 = this.f41093a;
                    layoutParams2.f40933f = i11;
                    layoutParams2.f40931e = -1;
                }
                ((ViewGroup.MarginLayoutParams) this.f41093a).leftMargin = i13;
                return this;
            case 2:
                if (i12 == 1) {
                    ConstraintLayout.LayoutParams layoutParams3 = this.f41093a;
                    layoutParams3.f40935g = i11;
                    layoutParams3.f40937h = -1;
                } else {
                    if (i12 != 2) {
                        throw new IllegalArgumentException(android.support.v4.media.c.a(new StringBuilder("right to "), K(i12), " undefined"));
                    }
                    ConstraintLayout.LayoutParams layoutParams4 = this.f41093a;
                    layoutParams4.f40937h = i11;
                    layoutParams4.f40935g = -1;
                }
                ((ViewGroup.MarginLayoutParams) this.f41093a).rightMargin = i13;
                return this;
            case 3:
                if (i12 == 3) {
                    ConstraintLayout.LayoutParams layoutParams5 = this.f41093a;
                    layoutParams5.f40939i = i11;
                    layoutParams5.f40941j = -1;
                    layoutParams5.f40947m = -1;
                    layoutParams5.f40949n = -1;
                    layoutParams5.f40951o = -1;
                } else {
                    if (i12 != 4) {
                        throw new IllegalArgumentException(android.support.v4.media.c.a(new StringBuilder("right to "), K(i12), " undefined"));
                    }
                    ConstraintLayout.LayoutParams layoutParams6 = this.f41093a;
                    layoutParams6.f40941j = i11;
                    layoutParams6.f40939i = -1;
                    layoutParams6.f40947m = -1;
                    layoutParams6.f40949n = -1;
                    layoutParams6.f40951o = -1;
                }
                ((ViewGroup.MarginLayoutParams) this.f41093a).topMargin = i13;
                return this;
            case 4:
                if (i12 == 4) {
                    ConstraintLayout.LayoutParams layoutParams7 = this.f41093a;
                    layoutParams7.f40945l = i11;
                    layoutParams7.f40943k = -1;
                    layoutParams7.f40947m = -1;
                    layoutParams7.f40949n = -1;
                    layoutParams7.f40951o = -1;
                } else {
                    if (i12 != 3) {
                        throw new IllegalArgumentException(android.support.v4.media.c.a(new StringBuilder("right to "), K(i12), " undefined"));
                    }
                    ConstraintLayout.LayoutParams layoutParams8 = this.f41093a;
                    layoutParams8.f40943k = i11;
                    layoutParams8.f40945l = -1;
                    layoutParams8.f40947m = -1;
                    layoutParams8.f40949n = -1;
                    layoutParams8.f40951o = -1;
                }
                ((ViewGroup.MarginLayoutParams) this.f41093a).bottomMargin = i13;
                return this;
            case 5:
                if (i12 == 5) {
                    ConstraintLayout.LayoutParams layoutParams9 = this.f41093a;
                    layoutParams9.f40947m = i11;
                    layoutParams9.f40945l = -1;
                    layoutParams9.f40943k = -1;
                    layoutParams9.f40939i = -1;
                    layoutParams9.f40941j = -1;
                } else if (i12 == 3) {
                    ConstraintLayout.LayoutParams layoutParams10 = this.f41093a;
                    layoutParams10.f40949n = i11;
                    layoutParams10.f40945l = -1;
                    layoutParams10.f40943k = -1;
                    layoutParams10.f40939i = -1;
                    layoutParams10.f40941j = -1;
                } else {
                    if (i12 != 4) {
                        throw new IllegalArgumentException(android.support.v4.media.c.a(new StringBuilder("right to "), K(i12), " undefined"));
                    }
                    ConstraintLayout.LayoutParams layoutParams11 = this.f41093a;
                    layoutParams11.f40951o = i11;
                    layoutParams11.f40945l = -1;
                    layoutParams11.f40943k = -1;
                    layoutParams11.f40939i = -1;
                    layoutParams11.f40941j = -1;
                }
                this.f41093a.D = i13;
                return this;
            case 6:
                if (i12 == 6) {
                    ConstraintLayout.LayoutParams layoutParams12 = this.f41093a;
                    layoutParams12.f40961t = i11;
                    layoutParams12.f40959s = -1;
                } else {
                    if (i12 != 7) {
                        throw new IllegalArgumentException(android.support.v4.media.c.a(new StringBuilder("right to "), K(i12), " undefined"));
                    }
                    ConstraintLayout.LayoutParams layoutParams13 = this.f41093a;
                    layoutParams13.f40959s = i11;
                    layoutParams13.f40961t = -1;
                }
                this.f41093a.setMarginStart(i13);
                return this;
            case 7:
                if (i12 == 7) {
                    ConstraintLayout.LayoutParams layoutParams14 = this.f41093a;
                    layoutParams14.f40965v = i11;
                    layoutParams14.f40963u = -1;
                } else {
                    if (i12 != 6) {
                        throw new IllegalArgumentException(android.support.v4.media.c.a(new StringBuilder("right to "), K(i12), " undefined"));
                    }
                    ConstraintLayout.LayoutParams layoutParams15 = this.f41093a;
                    layoutParams15.f40963u = i11;
                    layoutParams15.f40965v = -1;
                }
                this.f41093a.setMarginEnd(i13);
                return this;
            default:
                StringBuilder sb2 = new StringBuilder();
                sb2.append(K(i10));
                sb2.append(" to ");
                throw new IllegalArgumentException(android.support.v4.media.c.a(sb2, K(i12), " unknown"));
        }
    }

    public d n(int i10) {
        this.f41093a.Q = i10;
        return this;
    }

    public d o(int i10) {
        this.f41093a.P = i10;
        return this;
    }

    public d p(int i10) {
        ((ViewGroup.MarginLayoutParams) this.f41093a).height = i10;
        return this;
    }

    public d q(int i10) {
        this.f41093a.U = i10;
        return this;
    }

    public d r(int i10) {
        this.f41093a.T = i10;
        return this;
    }

    public d s(int i10) {
        this.f41093a.S = i10;
        return this;
    }

    public d t(int i10) {
        this.f41093a.R = i10;
        return this;
    }

    public d u(int i10) {
        ((ViewGroup.MarginLayoutParams) this.f41093a).width = i10;
        return this;
    }

    public d v(String str) {
        this.f41093a.I = str;
        return this;
    }

    public d w(float f10) {
        this.f41094b.setElevation(f10);
        return this;
    }

    public d x(int i10, int i11) {
        switch (i10) {
            case 1:
                this.f41093a.f40967w = i11;
                return this;
            case 2:
                this.f41093a.f40970y = i11;
                return this;
            case 3:
                this.f41093a.f40969x = i11;
                return this;
            case 4:
                this.f41093a.f40971z = i11;
                return this;
            case 5:
                throw new IllegalArgumentException("baseline does not support margins");
            case 6:
                this.f41093a.A = i11;
                return this;
            case 7:
                this.f41093a.B = i11;
                return this;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    public d y(float f10) {
        this.f41093a.G = f10;
        return this;
    }

    public d z(int i10) {
        this.f41093a.N = i10;
        return this;
    }
}