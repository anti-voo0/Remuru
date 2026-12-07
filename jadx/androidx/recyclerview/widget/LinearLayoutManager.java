package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.camera.core.impl.r3;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.o;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class LinearLayoutManager extends RecyclerView.LayoutManager implements o.j, RecyclerView.z.b {
    private static final String I = "LinearLayoutManager";
    static final boolean J = false;
    public static final int K = 0;
    public static final int L = 1;
    public static final int M = Integer.MIN_VALUE;
    private static final float N = 0.33333334f;
    int A;
    int B;
    private boolean C;
    SavedState D;
    final a E;
    private final b F;
    private int G;
    private int[] H;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    int f61267s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private c f61268t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    z f61269u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f61270v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f61271w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    boolean f61272x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f61273y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f61274z;

    @c1({c1.a.LIBRARY})
    @SuppressLint({"BanParcelableUsage"})
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f61275a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f61276b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f61277c;

        class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        public SavedState() {
        }

        boolean a() {
            return this.f61275a >= 0;
        }

        void b() {
            this.f61275a = -1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f61275a);
            parcel.writeInt(this.f61276b);
            parcel.writeInt(this.f61277c ? 1 : 0);
        }

        SavedState(Parcel parcel) {
            this.f61275a = parcel.readInt();
            this.f61276b = parcel.readInt();
            this.f61277c = parcel.readInt() == 1;
        }

        @SuppressLint({"UnknownNullness"})
        public SavedState(SavedState savedState) {
            this.f61275a = savedState.f61275a;
            this.f61276b = savedState.f61276b;
            this.f61277c = savedState.f61277c;
        }
    }

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        z f61278a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f61279b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f61280c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f61281d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f61282e;

        a() {
            e();
        }

        void a() {
            this.f61280c = this.f61281d ? this.f61278a.i() : this.f61278a.n();
        }

        public void b(View view, int i10) {
            if (this.f61281d) {
                this.f61280c = this.f61278a.p() + this.f61278a.d(view);
            } else {
                this.f61280c = this.f61278a.g(view);
            }
            this.f61279b = i10;
        }

        public void c(View view, int i10) {
            int iP = this.f61278a.p();
            if (iP >= 0) {
                b(view, i10);
                return;
            }
            this.f61279b = i10;
            if (!this.f61281d) {
                int iG = this.f61278a.g(view);
                int iN = iG - this.f61278a.n();
                this.f61280c = iG;
                if (iN > 0) {
                    int i11 = (this.f61278a.i() - Math.min(0, (this.f61278a.i() - iP) - this.f61278a.d(view))) - (this.f61278a.e(view) + iG);
                    if (i11 < 0) {
                        this.f61280c -= Math.min(iN, -i11);
                        return;
                    }
                    return;
                }
                return;
            }
            int i12 = (this.f61278a.i() - iP) - this.f61278a.d(view);
            this.f61280c = this.f61278a.i() - i12;
            if (i12 > 0) {
                int iE = this.f61280c - this.f61278a.e(view);
                int iN2 = this.f61278a.n();
                int iMin = iE - (Math.min(this.f61278a.g(view) - iN2, 0) + iN2);
                if (iMin < 0) {
                    this.f61280c = Math.min(i12, -iMin) + this.f61280c;
                }
            }
        }

        boolean d(View view, RecyclerView.a0 a0Var) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            return !layoutParams.g() && layoutParams.d() >= 0 && layoutParams.d() < a0Var.d();
        }

        void e() {
            this.f61279b = -1;
            this.f61280c = Integer.MIN_VALUE;
            this.f61281d = false;
            this.f61282e = false;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("AnchorInfo{mPosition=");
            sb2.append(this.f61279b);
            sb2.append(", mCoordinate=");
            sb2.append(this.f61280c);
            sb2.append(", mLayoutFromEnd=");
            sb2.append(this.f61281d);
            sb2.append(", mValid=");
            return r3.a(sb2, this.f61282e, '}');
        }
    }

    protected static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f61283a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f61284b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f61285c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f61286d;

        protected b() {
        }

        void a() {
            this.f61283a = 0;
            this.f61284b = false;
            this.f61285c = false;
            this.f61286d = false;
        }
    }

    static class c {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        static final String f61287n = "LLM#LayoutState";

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        static final int f61288o = -1;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        static final int f61289p = 1;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        static final int f61290q = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        static final int f61291r = -1;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        static final int f61292s = 1;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        static final int f61293t = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f61295b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f61296c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f61297d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f61298e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f61299f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f61300g;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f61304k;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f61306m;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f61294a = true;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f61301h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f61302i = 0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f61303j = false;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        List<RecyclerView.e0> f61305l = null;

        c() {
        }

        private View f() {
            int size = this.f61305l.size();
            for (int i10 = 0; i10 < size; i10++) {
                View view = this.f61305l.get(i10).itemView;
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                if (!layoutParams.g() && this.f61297d == layoutParams.d()) {
                    b(view);
                    return view;
                }
            }
            return null;
        }

        public void a() {
            b(null);
        }

        public void b(View view) {
            View viewG = g(view);
            if (viewG == null) {
                this.f61297d = -1;
            } else {
                this.f61297d = ((RecyclerView.LayoutParams) viewG.getLayoutParams()).d();
            }
        }

        boolean c(RecyclerView.a0 a0Var) {
            int i10 = this.f61297d;
            return i10 >= 0 && i10 < a0Var.d();
        }

        void d() {
        }

        View e(RecyclerView.v vVar) {
            if (this.f61305l != null) {
                return f();
            }
            View viewQ = vVar.q(this.f61297d, false);
            this.f61297d += this.f61298e;
            return viewQ;
        }

        public View g(View view) {
            int iD;
            int size = this.f61305l.size();
            View view2 = null;
            int i10 = Integer.MAX_VALUE;
            for (int i11 = 0; i11 < size; i11++) {
                View view3 = this.f61305l.get(i11).itemView;
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view3.getLayoutParams();
                if (view3 != view && !layoutParams.g() && (iD = (layoutParams.d() - this.f61297d) * this.f61298e) >= 0 && iD < i10) {
                    if (iD == 0) {
                        return view3;
                    }
                    view2 = view3;
                    i10 = iD;
                }
            }
            return view2;
        }
    }

    public LinearLayoutManager(@SuppressLint({"UnknownNullness"}) Context context) {
        this(context, 1, false);
    }

    private View D2() {
        return F2(V() - 1, -1);
    }

    private View H2() {
        return this.f61272x ? y2() : D2();
    }

    private View I2() {
        return this.f61272x ? D2() : y2();
    }

    private int K2(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z10) {
        int i11;
        int i12 = this.f61269u.i() - i10;
        if (i12 <= 0) {
            return 0;
        }
        int i13 = -g3(-i12, vVar, a0Var);
        int i14 = i10 + i13;
        if (!z10 || (i11 = this.f61269u.i() - i14) <= 0) {
            return i13;
        }
        this.f61269u.t(i11);
        return i11 + i13;
    }

    private int L2(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z10) {
        int iN;
        int iN2 = i10 - this.f61269u.n();
        if (iN2 <= 0) {
            return 0;
        }
        int i11 = -g3(iN2, vVar, a0Var);
        int i12 = i10 + i11;
        if (!z10 || (iN = i12 - this.f61269u.n()) <= 0) {
            return i11;
        }
        this.f61269u.t(-iN);
        return i11 - iN;
    }

    private View M2() {
        return U(this.f61272x ? 0 : V() - 1);
    }

    private View N2() {
        return U(this.f61272x ? V() - 1 : 0);
    }

    private void X2(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i10, int i11) {
        if (!a0Var.n() || V() == 0 || a0Var.j() || !n2()) {
            return;
        }
        List<RecyclerView.e0> listL = vVar.l();
        int size = listL.size();
        int iW0 = w0(U(0));
        int iE = 0;
        int iE2 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            RecyclerView.e0 e0Var = listL.get(i12);
            if (!e0Var.isRemoved()) {
                if ((e0Var.getLayoutPosition() < iW0) != this.f61272x) {
                    iE += this.f61269u.e(e0Var.itemView);
                } else {
                    iE2 += this.f61269u.e(e0Var.itemView);
                }
            }
        }
        this.f61268t.f61305l = listL;
        if (iE > 0) {
            u3(w0(N2()), i10);
            c cVar = this.f61268t;
            cVar.f61301h = iE;
            cVar.f61296c = 0;
            cVar.a();
            w2(vVar, this.f61268t, a0Var, false);
        }
        if (iE2 > 0) {
            s3(w0(M2()), i11);
            c cVar2 = this.f61268t;
            cVar2.f61301h = iE2;
            cVar2.f61296c = 0;
            cVar2.a();
            w2(vVar, this.f61268t, a0Var, false);
        }
        this.f61268t.f61305l = null;
    }

    private void Y2() {
        for (int i10 = 0; i10 < V(); i10++) {
            View viewU = U(i10);
            w0(viewU);
            this.f61269u.g(viewU);
        }
    }

    private void a3(RecyclerView.v vVar, c cVar) {
        if (!cVar.f61294a || cVar.f61306m) {
            return;
        }
        int i10 = cVar.f61300g;
        int i11 = cVar.f61302i;
        if (cVar.f61299f == -1) {
            c3(vVar, i10, i11);
        } else {
            d3(vVar, i10, i11);
        }
    }

    private void b3(RecyclerView.v vVar, int i10, int i11) {
        if (i10 == i11) {
            return;
        }
        if (i11 <= i10) {
            while (i10 > i11) {
                K1(i10, vVar);
                i10--;
            }
        } else {
            for (int i12 = i11 - 1; i12 >= i10; i12--) {
                K1(i12, vVar);
            }
        }
    }

    private void c3(RecyclerView.v vVar, int i10, int i11) {
        int iV = V();
        if (i10 < 0) {
            return;
        }
        int iH = (this.f61269u.h() - i10) + i11;
        if (this.f61272x) {
            for (int i12 = 0; i12 < iV; i12++) {
                View viewU = U(i12);
                if (this.f61269u.g(viewU) < iH || this.f61269u.r(viewU) < iH) {
                    b3(vVar, 0, i12);
                    return;
                }
            }
            return;
        }
        int i13 = iV - 1;
        for (int i14 = i13; i14 >= 0; i14--) {
            View viewU2 = U(i14);
            if (this.f61269u.g(viewU2) < iH || this.f61269u.r(viewU2) < iH) {
                b3(vVar, i13, i14);
                return;
            }
        }
    }

    private void d3(RecyclerView.v vVar, int i10, int i11) {
        if (i10 < 0) {
            return;
        }
        int i12 = i10 - i11;
        int iV = V();
        if (!this.f61272x) {
            for (int i13 = 0; i13 < iV; i13++) {
                View viewU = U(i13);
                if (this.f61269u.d(viewU) > i12 || this.f61269u.q(viewU) > i12) {
                    b3(vVar, 0, i13);
                    return;
                }
            }
            return;
        }
        int i14 = iV - 1;
        for (int i15 = i14; i15 >= 0; i15--) {
            View viewU2 = U(i15);
            if (this.f61269u.d(viewU2) > i12 || this.f61269u.q(viewU2) > i12) {
                b3(vVar, i14, i15);
                return;
            }
        }
    }

    private void f3() {
        if (this.f61267s == 1 || !U2()) {
            this.f61272x = this.f61271w;
        } else {
            this.f61272x = !this.f61271w;
        }
    }

    private boolean o3(RecyclerView.v vVar, RecyclerView.a0 a0Var, a aVar) {
        View viewJ2;
        boolean z10 = false;
        if (V() != 0) {
            View viewI0 = i0();
            if (viewI0 != null && aVar.d(viewI0, a0Var)) {
                aVar.c(viewI0, w0(viewI0));
                return true;
            }
            boolean z11 = this.f61270v;
            boolean z12 = this.f61273y;
            if (z11 == z12 && (viewJ2 = J2(vVar, a0Var, aVar.f61281d, z12)) != null) {
                aVar.b(viewJ2, w0(viewJ2));
                if (!a0Var.j() && n2()) {
                    int iG = this.f61269u.g(viewJ2);
                    int iD = this.f61269u.d(viewJ2);
                    int iN = this.f61269u.n();
                    int i10 = this.f61269u.i();
                    boolean z13 = iD <= iN && iG < iN;
                    if (iG >= i10 && iD > i10) {
                        z10 = true;
                    }
                    if (z13 || z10) {
                        if (aVar.f61281d) {
                            iN = i10;
                        }
                        aVar.f61280c = iN;
                    }
                }
                return true;
            }
        }
        return false;
    }

    private boolean p3(RecyclerView.a0 a0Var, a aVar) {
        int i10;
        if (!a0Var.j() && (i10 = this.A) != -1) {
            if (i10 >= 0 && i10 < a0Var.d()) {
                aVar.f61279b = this.A;
                SavedState savedState = this.D;
                if (savedState != null && savedState.a()) {
                    boolean z10 = this.D.f61277c;
                    aVar.f61281d = z10;
                    if (z10) {
                        aVar.f61280c = this.f61269u.i() - this.D.f61276b;
                        return true;
                    }
                    aVar.f61280c = this.f61269u.n() + this.D.f61276b;
                    return true;
                }
                if (this.B != Integer.MIN_VALUE) {
                    boolean z11 = this.f61272x;
                    aVar.f61281d = z11;
                    if (z11) {
                        aVar.f61280c = this.f61269u.i() - this.B;
                        return true;
                    }
                    aVar.f61280c = this.f61269u.n() + this.B;
                    return true;
                }
                View viewO = O(this.A);
                if (viewO == null) {
                    if (V() > 0) {
                        aVar.f61281d = (this.A < w0(U(0))) == this.f61272x;
                    }
                    aVar.a();
                    return true;
                }
                if (this.f61269u.e(viewO) > this.f61269u.o()) {
                    aVar.a();
                    return true;
                }
                if (this.f61269u.g(viewO) - this.f61269u.n() < 0) {
                    aVar.f61280c = this.f61269u.n();
                    aVar.f61281d = false;
                    return true;
                }
                if (this.f61269u.i() - this.f61269u.d(viewO) >= 0) {
                    aVar.f61280c = aVar.f61281d ? this.f61269u.p() + this.f61269u.d(viewO) : this.f61269u.g(viewO);
                    return true;
                }
                aVar.f61280c = this.f61269u.i();
                aVar.f61281d = true;
                return true;
            }
            this.A = -1;
            this.B = Integer.MIN_VALUE;
        }
        return false;
    }

    private int q2(RecyclerView.a0 a0Var) {
        if (V() == 0) {
            return 0;
        }
        v2();
        return c0.a(a0Var, this.f61269u, A2(!this.f61274z, true), z2(!this.f61274z, true), this, this.f61274z);
    }

    private void q3(RecyclerView.v vVar, RecyclerView.a0 a0Var, a aVar) {
        if (p3(a0Var, aVar) || o3(vVar, a0Var, aVar)) {
            return;
        }
        aVar.a();
        aVar.f61279b = this.f61273y ? a0Var.d() - 1 : 0;
    }

    private int r2(RecyclerView.a0 a0Var) {
        if (V() == 0) {
            return 0;
        }
        v2();
        return c0.b(a0Var, this.f61269u, A2(!this.f61274z, true), z2(!this.f61274z, true), this, this.f61274z, this.f61272x);
    }

    private void r3(int i10, int i11, boolean z10, RecyclerView.a0 a0Var) {
        int iN;
        this.f61268t.f61306m = e3();
        this.f61268t.f61299f = i10;
        int[] iArr = this.H;
        iArr[0] = 0;
        iArr[1] = 0;
        o2(a0Var, iArr);
        int iMax = Math.max(0, this.H[0]);
        int iMax2 = Math.max(0, this.H[1]);
        boolean z11 = i10 == 1;
        c cVar = this.f61268t;
        int i12 = z11 ? iMax2 : iMax;
        cVar.f61301h = i12;
        if (!z11) {
            iMax = iMax2;
        }
        cVar.f61302i = iMax;
        if (z11) {
            cVar.f61301h = this.f61269u.j() + i12;
            View viewM2 = M2();
            c cVar2 = this.f61268t;
            cVar2.f61298e = this.f61272x ? -1 : 1;
            int iW0 = w0(viewM2);
            c cVar3 = this.f61268t;
            cVar2.f61297d = iW0 + cVar3.f61298e;
            cVar3.f61295b = this.f61269u.d(viewM2);
            iN = this.f61269u.d(viewM2) - this.f61269u.i();
        } else {
            View viewN2 = N2();
            c cVar4 = this.f61268t;
            cVar4.f61301h = this.f61269u.n() + cVar4.f61301h;
            c cVar5 = this.f61268t;
            cVar5.f61298e = this.f61272x ? 1 : -1;
            int iW02 = w0(viewN2);
            c cVar6 = this.f61268t;
            cVar5.f61297d = iW02 + cVar6.f61298e;
            cVar6.f61295b = this.f61269u.g(viewN2);
            iN = (-this.f61269u.g(viewN2)) + this.f61269u.n();
        }
        c cVar7 = this.f61268t;
        cVar7.f61296c = i11;
        if (z10) {
            cVar7.f61296c = i11 - iN;
        }
        cVar7.f61300g = iN;
    }

    private int s2(RecyclerView.a0 a0Var) {
        if (V() == 0) {
            return 0;
        }
        v2();
        return c0.c(a0Var, this.f61269u, A2(!this.f61274z, true), z2(!this.f61274z, true), this, this.f61274z);
    }

    private void s3(int i10, int i11) {
        this.f61268t.f61296c = this.f61269u.i() - i11;
        c cVar = this.f61268t;
        cVar.f61298e = this.f61272x ? -1 : 1;
        cVar.f61297d = i10;
        cVar.f61299f = 1;
        cVar.f61295b = i11;
        cVar.f61300g = Integer.MIN_VALUE;
    }

    private void t3(a aVar) {
        s3(aVar.f61279b, aVar.f61280c);
    }

    private void u3(int i10, int i11) {
        this.f61268t.f61296c = i11 - this.f61269u.n();
        c cVar = this.f61268t;
        cVar.f61297d = i10;
        cVar.f61298e = this.f61272x ? 1 : -1;
        cVar.f61299f = -1;
        cVar.f61295b = i11;
        cVar.f61300g = Integer.MIN_VALUE;
    }

    private void v3(a aVar) {
        u3(aVar.f61279b, aVar.f61280c);
    }

    private View y2() {
        return F2(0, V());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @SuppressLint({"UnknownNullness"})
    public int A(RecyclerView.a0 a0Var) {
        return s2(a0Var);
    }

    View A2(boolean z10, boolean z11) {
        return this.f61272x ? G2(V() - 1, -1, z10, z11) : G2(0, V(), z10, z11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @SuppressLint({"UnknownNullness"})
    public int B(RecyclerView.a0 a0Var) {
        return q2(a0Var);
    }

    public int B2() {
        View viewG2 = G2(0, V(), false, true);
        if (viewG2 == null) {
            return -1;
        }
        return w0(viewG2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @SuppressLint({"UnknownNullness"})
    public int C(RecyclerView.a0 a0Var) {
        return r2(a0Var);
    }

    public int C2() {
        View viewG2 = G2(V() - 1, -1, true, false);
        if (viewG2 == null) {
            return -1;
        }
        return w0(viewG2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @SuppressLint({"UnknownNullness"})
    public int D(RecyclerView.a0 a0Var) {
        return s2(a0Var);
    }

    public int E2() {
        View viewG2 = G2(V() - 1, -1, false, true);
        if (viewG2 == null) {
            return -1;
        }
        return w0(viewG2);
    }

    View F2(int i10, int i11) {
        int i12;
        int i13;
        v2();
        if (i11 <= i10 && i11 >= i10) {
            return U(i10);
        }
        if (this.f61269u.g(U(i10)) < this.f61269u.n()) {
            i12 = 16644;
            i13 = 16388;
        } else {
            i12 = 4161;
            i13 = 4097;
        }
        return this.f61267s == 0 ? this.f61370e.a(i10, i11, i12, i13) : this.f61371f.a(i10, i11, i12, i13);
    }

    View G2(int i10, int i11, boolean z10, boolean z11) {
        v2();
        int i12 = z10 ? 24579 : 320;
        int i13 = z11 ? 320 : 0;
        return this.f61267s == 0 ? this.f61370e.a(i10, i11, i12, i13) : this.f61371f.a(i10, i11, i12, i13);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean J0() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    View J2(RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z10, boolean z11) {
        int i10;
        int iV;
        int i11;
        v2();
        int iV2 = V();
        if (z11) {
            iV = V() - 1;
            i10 = -1;
            i11 = -1;
        } else {
            i10 = iV2;
            iV = 0;
            i11 = 1;
        }
        int iD = a0Var.d();
        int iN = this.f61269u.n();
        int i12 = this.f61269u.i();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (iV != i10) {
            View viewU = U(iV);
            int iW0 = w0(viewU);
            int iG = this.f61269u.g(viewU);
            int iD2 = this.f61269u.d(viewU);
            if (iW0 >= 0 && iW0 < iD) {
                if (!((RecyclerView.LayoutParams) viewU.getLayoutParams()).g()) {
                    boolean z12 = iD2 <= iN && iG < iN;
                    boolean z13 = iG >= i12 && iD2 > i12;
                    if (!z12 && !z13) {
                        return viewU;
                    }
                    if (z10) {
                        if (z13) {
                            view2 = viewU;
                        } else if (view == null) {
                            view = viewU;
                        }
                    } else if (!z12) {
                        if (view == null) {
                        }
                    }
                } else if (view3 == null) {
                    view3 = viewU;
                }
            }
            iV += i11;
        }
        return view != null ? view : view2 != null ? view2 : view3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @SuppressLint({"UnknownNullness"})
    public View O(int i10) {
        int iV = V();
        if (iV == 0) {
            return null;
        }
        int iW0 = i10 - w0(U(0));
        if (iW0 >= 0 && iW0 < iV) {
            View viewU = U(iW0);
            if (w0(viewU) == i10) {
                return viewU;
            }
        }
        return super.O(i10);
    }

    @Deprecated
    protected int O2(RecyclerView.a0 a0Var) {
        if (a0Var.h()) {
            return this.f61269u.o();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @SuppressLint({"UnknownNullness"})
    public RecyclerView.LayoutParams P() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    public int P2() {
        return this.G;
    }

    public int Q2() {
        return this.f61267s;
    }

    public boolean R2() {
        return this.C;
    }

    public boolean S2() {
        return this.f61271w;
    }

    public boolean T2() {
        return this.f61273y;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @SuppressLint({"UnknownNullness"})
    public int U1(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (this.f61267s == 1) {
            return 0;
        }
        return g3(i10, vVar, a0Var);
    }

    protected boolean U2() {
        return m0() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void V1(int i10) {
        this.A = i10;
        this.B = Integer.MIN_VALUE;
        SavedState savedState = this.D;
        if (savedState != null) {
            savedState.b();
        }
        R1();
    }

    public boolean V2() {
        return this.f61274z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @SuppressLint({"UnknownNullness"})
    public int W1(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (this.f61267s == 0) {
            return 0;
        }
        return g3(i10, vVar, a0Var);
    }

    void W2(RecyclerView.v vVar, RecyclerView.a0 a0Var, c cVar, b bVar) {
        int i10;
        int i11;
        int i12;
        int i13;
        int iS0;
        int iF;
        int i14;
        int i15;
        View viewE = cVar.e(vVar);
        if (viewE == null) {
            bVar.f61284b = true;
            return;
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) viewE.getLayoutParams();
        if (cVar.f61305l == null) {
            if (this.f61272x == (cVar.f61299f == -1)) {
                j(viewE);
            } else {
                k(viewE, 0);
            }
        } else {
            if (this.f61272x == (cVar.f61299f == -1)) {
                g(viewE);
            } else {
                h(viewE, 0);
            }
        }
        V0(viewE, 0, 0);
        bVar.f61283a = this.f61269u.e(viewE);
        if (this.f61267s == 1) {
            if (U2()) {
                iF = D0() - t0();
                iS0 = iF - this.f61269u.f(viewE);
            } else {
                iS0 = s0();
                iF = this.f61269u.f(viewE) + iS0;
            }
            if (cVar.f61299f == -1) {
                i15 = cVar.f61295b;
                i14 = i15 - bVar.f61283a;
            } else {
                i14 = cVar.f61295b;
                i15 = bVar.f61283a + i14;
            }
            int i16 = iS0;
            i13 = i14;
            i12 = i16;
            i11 = i15;
            i10 = iF;
        } else {
            int iV0 = v0();
            int iF2 = this.f61269u.f(viewE) + iV0;
            if (cVar.f61299f == -1) {
                int i17 = cVar.f61295b;
                i12 = i17 - bVar.f61283a;
                i10 = i17;
                i11 = iF2;
            } else {
                int i18 = cVar.f61295b;
                i10 = bVar.f61283a + i18;
                i11 = iF2;
                i12 = i18;
            }
            i13 = iV0;
        }
        T0(viewE, i12, i13, i10, i11);
        if (layoutParams.g() || layoutParams.f()) {
            bVar.f61285c = true;
        }
        bVar.f61286d = viewE.hasFocusable();
    }

    void Z2(RecyclerView.v vVar, RecyclerView.a0 a0Var, a aVar, int i10) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.z.b
    @SuppressLint({"UnknownNullness"})
    public PointF c(int i10) {
        if (V() == 0) {
            return null;
        }
        int i11 = (i10 < w0(U(0))) != this.f61272x ? -1 : 1;
        return this.f61267s == 0 ? new PointF(i11, 0.0f) : new PointF(0.0f, i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @SuppressLint({"UnknownNullness"})
    public void d1(RecyclerView recyclerView, RecyclerView.v vVar) {
        if (this.C) {
            H1(vVar);
            vVar.d();
        }
    }

    @Override // androidx.recyclerview.widget.o.j
    public void e(@o0 View view, @o0 View view2, int i10, int i11) {
        n("Cannot drop a view during a scroll or layout calculation");
        v2();
        f3();
        int iW0 = w0(view);
        int iW02 = w0(view2);
        byte b10 = iW0 < iW02 ? (byte) 1 : (byte) -1;
        if (this.f61272x) {
            if (b10 == 1) {
                h3(iW02, this.f61269u.i() - (this.f61269u.e(view) + this.f61269u.g(view2)));
                return;
            } else {
                h3(iW02, this.f61269u.i() - this.f61269u.d(view2));
                return;
            }
        }
        if (b10 == -1) {
            h3(iW02, this.f61269u.g(view2));
        } else {
            h3(iW02, this.f61269u.d(view2) - this.f61269u.e(view));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @SuppressLint({"UnknownNullness"})
    public View e1(View view, int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        int iT2;
        f3();
        if (V() != 0 && (iT2 = t2(i10)) != Integer.MIN_VALUE) {
            v2();
            r3(iT2, (int) (this.f61269u.o() * N), false, a0Var);
            c cVar = this.f61268t;
            cVar.f61300g = Integer.MIN_VALUE;
            cVar.f61294a = false;
            w2(vVar, cVar, a0Var, true);
            View viewI2 = iT2 == -1 ? I2() : H2();
            View viewN2 = iT2 == -1 ? N2() : M2();
            if (!viewN2.hasFocusable()) {
                return viewI2;
            }
            if (viewI2 != null) {
                return viewN2;
            }
        }
        return null;
    }

    boolean e3() {
        return this.f61269u.l() == 0 && this.f61269u.h() == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @SuppressLint({"UnknownNullness"})
    public void f1(AccessibilityEvent accessibilityEvent) {
        super.f1(accessibilityEvent);
        if (V() > 0) {
            accessibilityEvent.setFromIndex(B2());
            accessibilityEvent.setToIndex(E2());
        }
    }

    int g3(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (V() != 0 && i10 != 0) {
            v2();
            this.f61268t.f61294a = true;
            int i11 = i10 > 0 ? 1 : -1;
            int iAbs = Math.abs(i10);
            r3(i11, iAbs, true, a0Var);
            c cVar = this.f61268t;
            int iW2 = cVar.f61300g + w2(vVar, cVar, a0Var, false);
            if (iW2 >= 0) {
                if (iAbs > iW2) {
                    i10 = i11 * iW2;
                }
                this.f61269u.t(-i10);
                this.f61268t.f61304k = i10;
                return i10;
            }
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    boolean h2() {
        return (k0() == 1073741824 || E0() == 1073741824 || !F0()) ? false : true;
    }

    public void h3(int i10, int i11) {
        this.A = i10;
        this.B = i11;
        SavedState savedState = this.D;
        if (savedState != null) {
            savedState.b();
        }
        R1();
    }

    public void i3(int i10) {
        this.G = i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @SuppressLint({"UnknownNullness"})
    public void j2(RecyclerView recyclerView, RecyclerView.a0 a0Var, int i10) {
        s sVar = new s(recyclerView.getContext());
        sVar.q(i10);
        k2(sVar);
    }

    public void j3(int i10) {
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("invalid orientation:", i10));
        }
        n(null);
        if (i10 != this.f61267s || this.f61269u == null) {
            z zVarB = z.b(this, i10);
            this.f61269u = zVarB;
            this.E.f61278a = zVarB;
            this.f61267s = i10;
            R1();
        }
    }

    public void k3(boolean z10) {
        this.C = z10;
    }

    public void l3(boolean z10) {
        n(null);
        if (z10 == this.f61271w) {
            return;
        }
        this.f61271w = z10;
        R1();
    }

    public void m3(boolean z10) {
        this.f61274z = z10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @SuppressLint({"UnknownNullness"})
    public void n(String str) {
        if (this.D == null) {
            super.n(str);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean n2() {
        return this.D == null && this.f61270v == this.f61273y;
    }

    public void n3(boolean z10) {
        n(null);
        if (this.f61273y == z10) {
            return;
        }
        this.f61273y = z10;
        R1();
    }

    protected void o2(@o0 RecyclerView.a0 a0Var, @o0 int[] iArr) {
        int i10;
        int iO2 = O2(a0Var);
        if (this.f61268t.f61299f == -1) {
            i10 = 0;
        } else {
            i10 = iO2;
            iO2 = 0;
        }
        iArr[0] = iO2;
        iArr[1] = i10;
    }

    void p2(RecyclerView.a0 a0Var, c cVar, RecyclerView.LayoutManager.c cVar2) {
        int i10 = cVar.f61297d;
        if (i10 < 0 || i10 >= a0Var.d()) {
            return;
        }
        cVar2.a(i10, Math.max(0, cVar.f61300g));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean s() {
        return this.f61267s == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @SuppressLint({"UnknownNullness"})
    public void s1(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        int i10;
        int i11;
        int i12;
        int i13;
        int iK2;
        int i14;
        View viewO;
        int iG;
        int i15;
        int i16 = -1;
        if (!(this.D == null && this.A == -1) && a0Var.d() == 0) {
            H1(vVar);
            return;
        }
        SavedState savedState = this.D;
        if (savedState != null && savedState.a()) {
            this.A = this.D.f61275a;
        }
        v2();
        this.f61268t.f61294a = false;
        f3();
        View viewI0 = i0();
        a aVar = this.E;
        if (!aVar.f61282e || this.A != -1 || this.D != null) {
            aVar.e();
            a aVar2 = this.E;
            aVar2.f61281d = this.f61272x ^ this.f61273y;
            q3(vVar, a0Var, aVar2);
            this.E.f61282e = true;
        } else if (viewI0 != null && (this.f61269u.g(viewI0) >= this.f61269u.i() || this.f61269u.d(viewI0) <= this.f61269u.n())) {
            this.E.c(viewI0, w0(viewI0));
        }
        c cVar = this.f61268t;
        cVar.f61299f = cVar.f61304k >= 0 ? 1 : -1;
        int[] iArr = this.H;
        iArr[0] = 0;
        iArr[1] = 0;
        o2(a0Var, iArr);
        int iN = this.f61269u.n() + Math.max(0, this.H[0]);
        int iJ = this.f61269u.j() + Math.max(0, this.H[1]);
        if (a0Var.j() && (i14 = this.A) != -1 && this.B != Integer.MIN_VALUE && (viewO = O(i14)) != null) {
            if (this.f61272x) {
                i15 = this.f61269u.i() - this.f61269u.d(viewO);
                iG = this.B;
            } else {
                iG = this.f61269u.g(viewO) - this.f61269u.n();
                i15 = this.B;
            }
            int i17 = i15 - iG;
            if (i17 > 0) {
                iN += i17;
            } else {
                iJ -= i17;
            }
        }
        a aVar3 = this.E;
        if (!aVar3.f61281d ? !this.f61272x : this.f61272x) {
            i16 = 1;
        }
        Z2(vVar, a0Var, aVar3, i16);
        E(vVar);
        this.f61268t.f61306m = e3();
        this.f61268t.f61303j = a0Var.j();
        this.f61268t.f61302i = 0;
        a aVar4 = this.E;
        if (aVar4.f61281d) {
            u3(aVar4.f61279b, aVar4.f61280c);
            c cVar2 = this.f61268t;
            cVar2.f61301h = iN;
            w2(vVar, cVar2, a0Var, false);
            c cVar3 = this.f61268t;
            i11 = cVar3.f61295b;
            int i18 = cVar3.f61297d;
            int i19 = cVar3.f61296c;
            if (i19 > 0) {
                iJ += i19;
            }
            t3(this.E);
            c cVar4 = this.f61268t;
            cVar4.f61301h = iJ;
            cVar4.f61297d += cVar4.f61298e;
            w2(vVar, cVar4, a0Var, false);
            c cVar5 = this.f61268t;
            i10 = cVar5.f61295b;
            int i20 = cVar5.f61296c;
            if (i20 > 0) {
                u3(i18, i11);
                c cVar6 = this.f61268t;
                cVar6.f61301h = i20;
                w2(vVar, cVar6, a0Var, false);
                i11 = this.f61268t.f61295b;
            }
        } else {
            s3(aVar4.f61279b, aVar4.f61280c);
            c cVar7 = this.f61268t;
            cVar7.f61301h = iJ;
            w2(vVar, cVar7, a0Var, false);
            c cVar8 = this.f61268t;
            i10 = cVar8.f61295b;
            int i21 = cVar8.f61297d;
            int i22 = cVar8.f61296c;
            if (i22 > 0) {
                iN += i22;
            }
            v3(this.E);
            c cVar9 = this.f61268t;
            cVar9.f61301h = iN;
            cVar9.f61297d += cVar9.f61298e;
            w2(vVar, cVar9, a0Var, false);
            c cVar10 = this.f61268t;
            int i23 = cVar10.f61295b;
            int i24 = cVar10.f61296c;
            if (i24 > 0) {
                s3(i21, i10);
                c cVar11 = this.f61268t;
                cVar11.f61301h = i24;
                w2(vVar, cVar11, a0Var, false);
                i10 = this.f61268t.f61295b;
            }
            i11 = i23;
        }
        if (V() > 0) {
            if (this.f61272x ^ this.f61273y) {
                int iK22 = K2(i10, vVar, a0Var, true);
                i12 = i11 + iK22;
                i13 = i10 + iK22;
                iK2 = L2(i12, vVar, a0Var, false);
            } else {
                int iL2 = L2(i11, vVar, a0Var, true);
                i12 = i11 + iL2;
                i13 = i10 + iL2;
                iK2 = K2(i13, vVar, a0Var, false);
            }
            i11 = i12 + iK2;
            i10 = i13 + iK2;
        }
        X2(vVar, a0Var, i11, i10);
        if (a0Var.j()) {
            this.E.e();
        } else {
            this.f61269u.u();
        }
        this.f61270v = this.f61273y;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean t() {
        return this.f61267s == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @SuppressLint({"UnknownNullness"})
    public void t1(RecyclerView.a0 a0Var) {
        this.D = null;
        this.A = -1;
        this.B = Integer.MIN_VALUE;
        this.E.e();
    }

    int t2(int i10) {
        return i10 != 1 ? i10 != 2 ? i10 != 17 ? i10 != 33 ? i10 != 66 ? (i10 == 130 && this.f61267s == 1) ? 1 : Integer.MIN_VALUE : this.f61267s == 0 ? 1 : Integer.MIN_VALUE : this.f61267s == 1 ? -1 : Integer.MIN_VALUE : this.f61267s == 0 ? -1 : Integer.MIN_VALUE : (this.f61267s != 1 && U2()) ? -1 : 1 : (this.f61267s != 1 && U2()) ? 1 : -1;
    }

    c u2() {
        return new c();
    }

    void v2() {
        if (this.f61268t == null) {
            this.f61268t = u2();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @SuppressLint({"UnknownNullness"})
    public void w(int i10, int i11, RecyclerView.a0 a0Var, RecyclerView.LayoutManager.c cVar) {
        if (this.f61267s != 0) {
            i10 = i11;
        }
        if (V() == 0 || i10 == 0) {
            return;
        }
        v2();
        r3(i10 > 0 ? 1 : -1, Math.abs(i10), true, a0Var);
        p2(a0Var, this.f61268t, cVar);
    }

    int w2(RecyclerView.v vVar, c cVar, RecyclerView.a0 a0Var, boolean z10) {
        int i10 = cVar.f61296c;
        int i11 = cVar.f61300g;
        if (i11 != Integer.MIN_VALUE) {
            if (i10 < 0) {
                cVar.f61300g = i11 + i10;
            }
            a3(vVar, cVar);
        }
        int i12 = cVar.f61296c + cVar.f61301h;
        b bVar = this.F;
        while (true) {
            if ((!cVar.f61306m && i12 <= 0) || !cVar.c(a0Var)) {
                break;
            }
            bVar.a();
            W2(vVar, a0Var, cVar, bVar);
            if (!bVar.f61284b) {
                cVar.f61295b = (bVar.f61283a * cVar.f61299f) + cVar.f61295b;
                if (!bVar.f61285c || cVar.f61305l != null || !a0Var.j()) {
                    int i13 = cVar.f61296c;
                    int i14 = bVar.f61283a;
                    cVar.f61296c = i13 - i14;
                    i12 -= i14;
                }
                int i15 = cVar.f61300g;
                if (i15 != Integer.MIN_VALUE) {
                    int i16 = i15 + bVar.f61283a;
                    cVar.f61300g = i16;
                    int i17 = cVar.f61296c;
                    if (i17 < 0) {
                        cVar.f61300g = i16 + i17;
                    }
                    a3(vVar, cVar);
                }
                if (z10 && bVar.f61286d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i10 - cVar.f61296c;
    }

    void w3() {
        V();
        if (V() < 1) {
            return;
        }
        int iW0 = w0(U(0));
        int iG = this.f61269u.g(U(0));
        if (this.f61272x) {
            for (int i10 = 1; i10 < V(); i10++) {
                View viewU = U(i10);
                int iW02 = w0(viewU);
                int iG2 = this.f61269u.g(viewU);
                if (iW02 < iW0) {
                    Y2();
                    StringBuilder sb2 = new StringBuilder("detected invalid position. loc invalid? ");
                    sb2.append(iG2 < iG);
                    throw new RuntimeException(sb2.toString());
                }
                if (iG2 > iG) {
                    Y2();
                    throw new RuntimeException("detected invalid location");
                }
            }
            return;
        }
        for (int i11 = 1; i11 < V(); i11++) {
            View viewU2 = U(i11);
            int iW03 = w0(viewU2);
            int iG3 = this.f61269u.g(viewU2);
            if (iW03 < iW0) {
                Y2();
                StringBuilder sb3 = new StringBuilder("detected invalid position. loc invalid? ");
                sb3.append(iG3 < iG);
                throw new RuntimeException(sb3.toString());
            }
            if (iG3 < iG) {
                Y2();
                throw new RuntimeException("detected invalid location");
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @SuppressLint({"UnknownNullness"})
    public void x(int i10, RecyclerView.LayoutManager.c cVar) {
        boolean z10;
        int i11;
        SavedState savedState = this.D;
        if (savedState == null || !savedState.a()) {
            f3();
            z10 = this.f61272x;
            i11 = this.A;
            if (i11 == -1) {
                i11 = z10 ? i10 - 1 : 0;
            }
        } else {
            SavedState savedState2 = this.D;
            z10 = savedState2.f61277c;
            i11 = savedState2.f61275a;
        }
        int i12 = z10 ? -1 : 1;
        for (int i13 = 0; i13 < this.G && i11 >= 0 && i11 < i10; i13++) {
            cVar.a(i11, 0);
            i11 += i12;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @SuppressLint({"UnknownNullness"})
    public void x1(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.D = savedState;
            if (this.A != -1) {
                savedState.b();
            }
            R1();
        }
    }

    public int x2() {
        View viewG2 = G2(0, V(), true, false);
        if (viewG2 == null) {
            return -1;
        }
        return w0(viewG2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @SuppressLint({"UnknownNullness"})
    public int y(RecyclerView.a0 a0Var) {
        return q2(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @SuppressLint({"UnknownNullness"})
    public Parcelable y1() {
        SavedState savedState = this.D;
        if (savedState != null) {
            return new SavedState(savedState);
        }
        SavedState savedState2 = new SavedState();
        if (V() <= 0) {
            savedState2.f61275a = -1;
            return savedState2;
        }
        v2();
        boolean z10 = this.f61270v ^ this.f61272x;
        savedState2.f61277c = z10;
        if (z10) {
            View viewM2 = M2();
            savedState2.f61276b = this.f61269u.i() - this.f61269u.d(viewM2);
            savedState2.f61275a = w0(viewM2);
            return savedState2;
        }
        View viewN2 = N2();
        savedState2.f61275a = w0(viewN2);
        savedState2.f61276b = this.f61269u.g(viewN2) - this.f61269u.n();
        return savedState2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @SuppressLint({"UnknownNullness"})
    public int z(RecyclerView.a0 a0Var) {
        return r2(a0Var);
    }

    View z2(boolean z10, boolean z11) {
        return this.f61272x ? G2(0, V(), z10, z11) : G2(V() - 1, -1, z10, z11);
    }

    public LinearLayoutManager(@SuppressLint({"UnknownNullness"}) Context context, int i10, boolean z10) {
        this.f61267s = 1;
        this.f61271w = false;
        this.f61272x = false;
        this.f61273y = false;
        this.f61274z = true;
        this.A = -1;
        this.B = Integer.MIN_VALUE;
        this.D = null;
        this.E = new a();
        this.F = new b();
        this.G = 2;
        this.H = new int[2];
        j3(i10);
        l3(z10);
    }

    @SuppressLint({"UnknownNullness"})
    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f61267s = 1;
        this.f61271w = false;
        this.f61272x = false;
        this.f61273y = false;
        this.f61274z = true;
        this.A = -1;
        this.B = Integer.MIN_VALUE;
        this.D = null;
        this.E = new a();
        this.F = new b();
        this.G = 2;
        this.H = new int[2];
        RecyclerView.LayoutManager.Properties propertiesX0 = RecyclerView.LayoutManager.x0(context, attributeSet, i10, i11);
        j3(propertiesX0.f61384a);
        l3(propertiesX0.f61386c);
        n3(propertiesX0.f61387d);
    }
}