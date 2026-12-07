package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.compose.runtime.l2;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class StaggeredGridLayoutManager extends RecyclerView.LayoutManager implements RecyclerView.z.b {
    private static final String Q = "StaggeredGridLManager";
    static final boolean R = false;
    public static final int S = 0;
    public static final int T = 1;
    public static final int U = 0;

    @Deprecated
    public static final int V = 1;
    public static final int W = 2;
    static final int X = Integer.MIN_VALUE;
    private static final float Y = 0.33333334f;
    private BitSet B;
    private boolean G;
    private boolean H;
    private SavedState I;
    private int J;
    private int[] O;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    c[] f61474t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @o0
    z f61475u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @o0
    z f61476v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f61477w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f61478x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @o0
    private final r f61479y;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f61473s = -1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    boolean f61480z = false;
    boolean A = false;
    int C = -1;
    int D = Integer.MIN_VALUE;
    LazySpanLookup E = new LazySpanLookup();
    private int F = 2;
    private final Rect K = new Rect();
    private final b L = new b();
    private boolean M = false;
    private boolean N = true;
    private final Runnable P = new a();

    public static class LayoutParams extends RecyclerView.LayoutParams {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final int f61481g = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        c f61482e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f61483f;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public final int j() {
            c cVar = this.f61482e;
            if (cVar == null) {
                return -1;
            }
            return cVar.f61514e;
        }

        public boolean k() {
            return this.f61483f;
        }

        public void l(boolean z10) {
            this.f61483f = z10;
        }

        public LayoutParams(int i10, int i11) {
            super(i10, i11);
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public LayoutParams(RecyclerView.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    @c1({c1.a.LIBRARY})
    @SuppressLint({"BanParcelableUsage"})
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f61491a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f61492b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f61493c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int[] f61494d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f61495e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int[] f61496f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        List<LazySpanLookup.FullSpanItem> f61497g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f61498h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        boolean f61499i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f61500j;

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

        void a() {
            this.f61494d = null;
            this.f61493c = 0;
            this.f61491a = -1;
            this.f61492b = -1;
        }

        void b() {
            this.f61494d = null;
            this.f61493c = 0;
            this.f61495e = 0;
            this.f61496f = null;
            this.f61497g = null;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f61491a);
            parcel.writeInt(this.f61492b);
            parcel.writeInt(this.f61493c);
            if (this.f61493c > 0) {
                parcel.writeIntArray(this.f61494d);
            }
            parcel.writeInt(this.f61495e);
            if (this.f61495e > 0) {
                parcel.writeIntArray(this.f61496f);
            }
            parcel.writeInt(this.f61498h ? 1 : 0);
            parcel.writeInt(this.f61499i ? 1 : 0);
            parcel.writeInt(this.f61500j ? 1 : 0);
            parcel.writeList(this.f61497g);
        }

        SavedState(Parcel parcel) {
            this.f61491a = parcel.readInt();
            this.f61492b = parcel.readInt();
            int i10 = parcel.readInt();
            this.f61493c = i10;
            if (i10 > 0) {
                int[] iArr = new int[i10];
                this.f61494d = iArr;
                parcel.readIntArray(iArr);
            }
            int i11 = parcel.readInt();
            this.f61495e = i11;
            if (i11 > 0) {
                int[] iArr2 = new int[i11];
                this.f61496f = iArr2;
                parcel.readIntArray(iArr2);
            }
            this.f61498h = parcel.readInt() == 1;
            this.f61499i = parcel.readInt() == 1;
            this.f61500j = parcel.readInt() == 1;
            this.f61497g = parcel.readArrayList(LazySpanLookup.FullSpanItem.class.getClassLoader());
        }

        public SavedState(SavedState savedState) {
            this.f61493c = savedState.f61493c;
            this.f61491a = savedState.f61491a;
            this.f61492b = savedState.f61492b;
            this.f61494d = savedState.f61494d;
            this.f61495e = savedState.f61495e;
            this.f61496f = savedState.f61496f;
            this.f61498h = savedState.f61498h;
            this.f61499i = savedState.f61499i;
            this.f61500j = savedState.f61500j;
            this.f61497g = savedState.f61497g;
        }
    }

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.u2();
        }
    }

    class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f61502a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f61503b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f61504c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f61505d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f61506e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int[] f61507f;

        b() {
            c();
        }

        void a() {
            this.f61503b = this.f61504c ? StaggeredGridLayoutManager.this.f61475u.i() : StaggeredGridLayoutManager.this.f61475u.n();
        }

        void b(int i10) {
            if (this.f61504c) {
                this.f61503b = StaggeredGridLayoutManager.this.f61475u.i() - i10;
            } else {
                this.f61503b = StaggeredGridLayoutManager.this.f61475u.n() + i10;
            }
        }

        void c() {
            this.f61502a = -1;
            this.f61503b = Integer.MIN_VALUE;
            this.f61504c = false;
            this.f61505d = false;
            this.f61506e = false;
            int[] iArr = this.f61507f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }

        void d(c[] cVarArr) {
            int length = cVarArr.length;
            int[] iArr = this.f61507f;
            if (iArr == null || iArr.length < length) {
                this.f61507f = new int[StaggeredGridLayoutManager.this.f61474t.length];
            }
            for (int i10 = 0; i10 < length; i10++) {
                this.f61507f[i10] = cVarArr[i10].u(Integer.MIN_VALUE);
            }
        }
    }

    class c {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        static final int f61509g = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ArrayList<View> f61510a = new ArrayList<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f61511b = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f61512c = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f61513d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final int f61514e;

        c(int i10) {
            this.f61514e = i10;
        }

        void A(int i10) {
            this.f61511b = i10;
            this.f61512c = i10;
        }

        void a(View view) {
            LayoutParams layoutParamsS = s(view);
            layoutParamsS.f61482e = this;
            this.f61510a.add(view);
            this.f61512c = Integer.MIN_VALUE;
            if (this.f61510a.size() == 1) {
                this.f61511b = Integer.MIN_VALUE;
            }
            if (layoutParamsS.g() || layoutParamsS.f()) {
                this.f61513d = StaggeredGridLayoutManager.this.f61475u.e(view) + this.f61513d;
            }
        }

        void b(boolean z10, int i10) {
            int iQ = z10 ? q(Integer.MIN_VALUE) : u(Integer.MIN_VALUE);
            e();
            if (iQ == Integer.MIN_VALUE) {
                return;
            }
            if (!z10 || iQ >= StaggeredGridLayoutManager.this.f61475u.i()) {
                if (z10 || iQ <= StaggeredGridLayoutManager.this.f61475u.n()) {
                    if (i10 != Integer.MIN_VALUE) {
                        iQ += i10;
                    }
                    this.f61512c = iQ;
                    this.f61511b = iQ;
                }
            }
        }

        void c() {
            LazySpanLookup.FullSpanItem fullSpanItemF;
            View view = (View) l2.a(this.f61510a, 1);
            LayoutParams layoutParamsS = s(view);
            this.f61512c = StaggeredGridLayoutManager.this.f61475u.d(view);
            if (layoutParamsS.f61483f && (fullSpanItemF = StaggeredGridLayoutManager.this.E.f(layoutParamsS.d())) != null && fullSpanItemF.f61488b == 1) {
                this.f61512c += fullSpanItemF.a(this.f61514e);
            }
        }

        void d() {
            LazySpanLookup.FullSpanItem fullSpanItemF;
            View view = this.f61510a.get(0);
            LayoutParams layoutParamsS = s(view);
            this.f61511b = StaggeredGridLayoutManager.this.f61475u.g(view);
            if (layoutParamsS.f61483f && (fullSpanItemF = StaggeredGridLayoutManager.this.E.f(layoutParamsS.d())) != null && fullSpanItemF.f61488b == -1) {
                this.f61511b -= fullSpanItemF.a(this.f61514e);
            }
        }

        void e() {
            this.f61510a.clear();
            v();
            this.f61513d = 0;
        }

        public int f() {
            return StaggeredGridLayoutManager.this.f61480z ? n(this.f61510a.size() - 1, -1, true) : n(0, this.f61510a.size(), true);
        }

        public int g() {
            return StaggeredGridLayoutManager.this.f61480z ? m(this.f61510a.size() - 1, -1, true) : m(0, this.f61510a.size(), true);
        }

        public int h() {
            return StaggeredGridLayoutManager.this.f61480z ? n(this.f61510a.size() - 1, -1, false) : n(0, this.f61510a.size(), false);
        }

        public int i() {
            return StaggeredGridLayoutManager.this.f61480z ? n(0, this.f61510a.size(), true) : n(this.f61510a.size() - 1, -1, true);
        }

        public int j() {
            return StaggeredGridLayoutManager.this.f61480z ? m(0, this.f61510a.size(), true) : m(this.f61510a.size() - 1, -1, true);
        }

        public int k() {
            return StaggeredGridLayoutManager.this.f61480z ? n(0, this.f61510a.size(), false) : n(this.f61510a.size() - 1, -1, false);
        }

        int l(int i10, int i11, boolean z10, boolean z11, boolean z12) {
            int iN = StaggeredGridLayoutManager.this.f61475u.n();
            int i12 = StaggeredGridLayoutManager.this.f61475u.i();
            int i13 = i11 > i10 ? 1 : -1;
            while (i10 != i11) {
                View view = this.f61510a.get(i10);
                int iG = StaggeredGridLayoutManager.this.f61475u.g(view);
                int iD = StaggeredGridLayoutManager.this.f61475u.d(view);
                boolean z13 = false;
                boolean z14 = !z12 ? iG >= i12 : iG > i12;
                if (!z12 ? iD > iN : iD >= iN) {
                    z13 = true;
                }
                if (z14 && z13) {
                    if (z10 && z11) {
                        if (iG >= iN && iD <= i12) {
                            return StaggeredGridLayoutManager.this.w0(view);
                        }
                    } else {
                        if (z11) {
                            return StaggeredGridLayoutManager.this.w0(view);
                        }
                        if (iG < iN || iD > i12) {
                            return StaggeredGridLayoutManager.this.w0(view);
                        }
                    }
                }
                i10 += i13;
            }
            return -1;
        }

        int m(int i10, int i11, boolean z10) {
            return l(i10, i11, false, false, z10);
        }

        int n(int i10, int i11, boolean z10) {
            return l(i10, i11, z10, true, false);
        }

        public int o() {
            return this.f61513d;
        }

        int p() {
            int i10 = this.f61512c;
            if (i10 != Integer.MIN_VALUE) {
                return i10;
            }
            c();
            return this.f61512c;
        }

        int q(int i10) {
            int i11 = this.f61512c;
            if (i11 != Integer.MIN_VALUE) {
                return i11;
            }
            if (this.f61510a.size() == 0) {
                return i10;
            }
            c();
            return this.f61512c;
        }

        public View r(int i10, int i11) {
            View view = null;
            if (i11 != -1) {
                int size = this.f61510a.size() - 1;
                while (size >= 0) {
                    View view2 = this.f61510a.get(size);
                    StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager.f61480z && staggeredGridLayoutManager.w0(view2) >= i10) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager2.f61480z && staggeredGridLayoutManager2.w0(view2) <= i10) || !view2.hasFocusable()) {
                        break;
                    }
                    size--;
                    view = view2;
                }
                return view;
            }
            int size2 = this.f61510a.size();
            int i12 = 0;
            while (i12 < size2) {
                View view3 = this.f61510a.get(i12);
                StaggeredGridLayoutManager staggeredGridLayoutManager3 = StaggeredGridLayoutManager.this;
                if (staggeredGridLayoutManager3.f61480z && staggeredGridLayoutManager3.w0(view3) <= i10) {
                    break;
                }
                StaggeredGridLayoutManager staggeredGridLayoutManager4 = StaggeredGridLayoutManager.this;
                if ((!staggeredGridLayoutManager4.f61480z && staggeredGridLayoutManager4.w0(view3) >= i10) || !view3.hasFocusable()) {
                    break;
                }
                i12++;
                view = view3;
            }
            return view;
        }

        LayoutParams s(View view) {
            return (LayoutParams) view.getLayoutParams();
        }

        int t() {
            int i10 = this.f61511b;
            if (i10 != Integer.MIN_VALUE) {
                return i10;
            }
            d();
            return this.f61511b;
        }

        int u(int i10) {
            int i11 = this.f61511b;
            if (i11 != Integer.MIN_VALUE) {
                return i11;
            }
            if (this.f61510a.size() == 0) {
                return i10;
            }
            d();
            return this.f61511b;
        }

        void v() {
            this.f61511b = Integer.MIN_VALUE;
            this.f61512c = Integer.MIN_VALUE;
        }

        void w(int i10) {
            int i11 = this.f61511b;
            if (i11 != Integer.MIN_VALUE) {
                this.f61511b = i11 + i10;
            }
            int i12 = this.f61512c;
            if (i12 != Integer.MIN_VALUE) {
                this.f61512c = i12 + i10;
            }
        }

        void x() {
            int size = this.f61510a.size();
            View viewRemove = this.f61510a.remove(size - 1);
            LayoutParams layoutParamsS = s(viewRemove);
            layoutParamsS.f61482e = null;
            if (layoutParamsS.g() || layoutParamsS.f()) {
                this.f61513d -= StaggeredGridLayoutManager.this.f61475u.e(viewRemove);
            }
            if (size == 1) {
                this.f61511b = Integer.MIN_VALUE;
            }
            this.f61512c = Integer.MIN_VALUE;
        }

        void y() {
            View viewRemove = this.f61510a.remove(0);
            LayoutParams layoutParamsS = s(viewRemove);
            layoutParamsS.f61482e = null;
            if (this.f61510a.size() == 0) {
                this.f61512c = Integer.MIN_VALUE;
            }
            if (layoutParamsS.g() || layoutParamsS.f()) {
                this.f61513d -= StaggeredGridLayoutManager.this.f61475u.e(viewRemove);
            }
            this.f61511b = Integer.MIN_VALUE;
        }

        void z(View view) {
            LayoutParams layoutParamsS = s(view);
            layoutParamsS.f61482e = this;
            this.f61510a.add(0, view);
            this.f61511b = Integer.MIN_VALUE;
            if (this.f61510a.size() == 1) {
                this.f61512c = Integer.MIN_VALUE;
            }
            if (layoutParamsS.g() || layoutParamsS.f()) {
                this.f61513d = StaggeredGridLayoutManager.this.f61475u.e(view) + this.f61513d;
            }
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        RecyclerView.LayoutManager.Properties propertiesX0 = RecyclerView.LayoutManager.x0(context, attributeSet, i10, i11);
        t3(propertiesX0.f61384a);
        v3(propertiesX0.f61385b);
        u3(propertiesX0.f61386c);
        this.f61479y = new r();
        C2();
    }

    private LazySpanLookup.FullSpanItem A2(int i10) {
        LazySpanLookup.FullSpanItem fullSpanItem = new LazySpanLookup.FullSpanItem();
        fullSpanItem.f61489c = new int[this.f61473s];
        for (int i11 = 0; i11 < this.f61473s; i11++) {
            fullSpanItem.f61489c[i11] = i10 - this.f61474t[i11].q(i10);
        }
        return fullSpanItem;
    }

    private void A3(int i10, RecyclerView.a0 a0Var) {
        int iO;
        int iO2;
        int iG;
        r rVar = this.f61479y;
        boolean z10 = false;
        rVar.f61926b = 0;
        rVar.f61927c = i10;
        if (!Q0() || (iG = a0Var.g()) == -1) {
            iO = 0;
            iO2 = 0;
        } else {
            if (this.A == (iG < i10)) {
                iO = this.f61475u.o();
                iO2 = 0;
            } else {
                iO2 = this.f61475u.o();
                iO = 0;
            }
        }
        if (Z()) {
            this.f61479y.f61930f = this.f61475u.n() - iO2;
            this.f61479y.f61931g = this.f61475u.i() + iO;
        } else {
            this.f61479y.f61931g = this.f61475u.h() + iO;
            this.f61479y.f61930f = -iO2;
        }
        r rVar2 = this.f61479y;
        rVar2.f61932h = false;
        rVar2.f61925a = true;
        if (this.f61475u.l() == 0 && this.f61475u.h() == 0) {
            z10 = true;
        }
        rVar2.f61933i = z10;
    }

    private LazySpanLookup.FullSpanItem B2(int i10) {
        LazySpanLookup.FullSpanItem fullSpanItem = new LazySpanLookup.FullSpanItem();
        fullSpanItem.f61489c = new int[this.f61473s];
        for (int i11 = 0; i11 < this.f61473s; i11++) {
            fullSpanItem.f61489c[i11] = this.f61474t[i11].u(i10) - i10;
        }
        return fullSpanItem;
    }

    private void C2() {
        this.f61475u = z.b(this, this.f61477w);
        this.f61476v = z.b(this, 1 - this.f61477w);
    }

    private void C3(c cVar, int i10, int i11) {
        int iO = cVar.o();
        if (i10 == -1) {
            if (cVar.t() + iO <= i11) {
                this.B.set(cVar.f61514e, false);
            }
        } else if (cVar.p() - iO >= i11) {
            this.B.set(cVar.f61514e, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.recyclerview.widget.RecyclerView$LayoutManager, androidx.recyclerview.widget.StaggeredGridLayoutManager] */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.recyclerview.widget.StaggeredGridLayoutManager] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v5 */
    private int D2(RecyclerView.v vVar, r rVar, RecyclerView.a0 a0Var) {
        c cVarW2;
        int iV2;
        int iE;
        int iN;
        int iE2;
        ?? r02;
        StaggeredGridLayoutManager staggeredGridLayoutManager = this;
        ?? r82 = 0;
        staggeredGridLayoutManager.B.set(0, staggeredGridLayoutManager.f61473s, true);
        int i10 = staggeredGridLayoutManager.f61479y.f61933i ? rVar.f61929e == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE : rVar.f61929e == 1 ? rVar.f61931g + rVar.f61926b : rVar.f61930f - rVar.f61926b;
        staggeredGridLayoutManager.w3(rVar.f61929e, i10);
        int i11 = staggeredGridLayoutManager.A ? staggeredGridLayoutManager.f61475u.i() : staggeredGridLayoutManager.f61475u.n();
        boolean z10 = false;
        ?? r03 = staggeredGridLayoutManager;
        while (rVar.a(a0Var) && (r03.f61479y.f61933i || !r03.B.isEmpty())) {
            View viewB = rVar.b(vVar);
            LayoutParams layoutParams = (LayoutParams) viewB.getLayoutParams();
            int iD = layoutParams.d();
            int iG = r03.E.g(iD);
            ?? r52 = iG == -1 ? 1 : r82;
            if (r52 != 0) {
                cVarW2 = layoutParams.f61483f ? r03.f61474t[r82] : r03.W2(rVar);
                r03.E.n(iD, cVarW2);
            } else {
                cVarW2 = r03.f61474t[iG];
            }
            c cVar = cVarW2;
            layoutParams.f61482e = cVar;
            if (rVar.f61929e == 1) {
                r03.j(viewB);
            } else {
                r03.k(viewB, r82);
            }
            r03.f3(viewB, layoutParams, r82);
            if (rVar.f61929e == 1) {
                iE = layoutParams.f61483f ? r03.S2(i11) : cVar.q(i11);
                iV2 = r03.f61475u.e(viewB) + iE;
                if (r52 != 0 && layoutParams.f61483f) {
                    LazySpanLookup.FullSpanItem fullSpanItemA2 = r03.A2(iE);
                    fullSpanItemA2.f61488b = -1;
                    fullSpanItemA2.f61487a = iD;
                    r03.E.a(fullSpanItemA2);
                }
            } else {
                iV2 = layoutParams.f61483f ? r03.V2(i11) : cVar.u(i11);
                iE = iV2 - r03.f61475u.e(viewB);
                if (r52 != 0 && layoutParams.f61483f) {
                    LazySpanLookup.FullSpanItem fullSpanItemB2 = r03.B2(iV2);
                    fullSpanItemB2.f61488b = 1;
                    fullSpanItemB2.f61487a = iD;
                    r03.E.a(fullSpanItemB2);
                }
            }
            if (layoutParams.f61483f && rVar.f61928d == -1) {
                if (r52 != 0) {
                    r03.M = true;
                } else {
                    if (!(rVar.f61929e == 1 ? r03.q2() : r03.r2())) {
                        LazySpanLookup.FullSpanItem fullSpanItemF = r03.E.f(iD);
                        if (fullSpanItemF != null) {
                            fullSpanItemF.f61490d = true;
                        }
                        r03.M = true;
                    }
                }
            }
            r03.s2(viewB, layoutParams, rVar);
            if (r03.d3() && r03.f61477w == 1) {
                iE2 = layoutParams.f61483f ? r03.f61476v.i() : r03.f61476v.i() - (((r03.f61473s - 1) - cVar.f61514e) * r03.f61478x);
                iN = iE2 - r03.f61476v.e(viewB);
            } else {
                iN = layoutParams.f61483f ? r03.f61476v.n() : r03.f61476v.n() + (cVar.f61514e * r03.f61478x);
                iE2 = r03.f61476v.e(viewB) + iN;
            }
            int i12 = iE2;
            int i13 = iN;
            if (r03.f61477w == 1) {
                r03.T0(viewB, i13, iE, i12, iV2);
                r02 = this;
            } else {
                r03.T0(viewB, iE, i13, iV2, i12);
                r02 = r03;
            }
            if (layoutParams.f61483f) {
                r02.w3(r02.f61479y.f61929e, i10);
            } else {
                r02.C3(cVar, r02.f61479y.f61929e, i10);
            }
            r02.k3(vVar, r02.f61479y);
            if (r02.f61479y.f61932h && viewB.hasFocusable()) {
                if (layoutParams.f61483f) {
                    r02.B.clear();
                } else {
                    r02.B.set(cVar.f61514e, false);
                }
            }
            z10 = true;
            r82 = 0;
            r03 = r02;
        }
        if (!z10) {
            r03.k3(vVar, r03.f61479y);
        }
        int iN2 = r03.f61479y.f61929e == -1 ? r03.f61475u.n() - r03.V2(r03.f61475u.n()) : r03.S2(r03.f61475u.i()) - r03.f61475u.i();
        if (iN2 > 0) {
            return Math.min(rVar.f61926b, iN2);
        }
        return 0;
    }

    private int D3(int i10, int i11, int i12) {
        int mode;
        return (!(i11 == 0 && i12 == 0) && ((mode = View.MeasureSpec.getMode(i10)) == Integer.MIN_VALUE || mode == 1073741824)) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i10) - i11) - i12), mode) : i10;
    }

    private int F2(int i10) {
        int iV = V();
        for (int i11 = 0; i11 < iV; i11++) {
            int iW0 = w0(U(i11));
            if (iW0 >= 0 && iW0 < i10) {
                return iW0;
            }
        }
        return 0;
    }

    private int L2(int i10) {
        for (int iV = V() - 1; iV >= 0; iV--) {
            int iW0 = w0(U(iV));
            if (iW0 >= 0 && iW0 < i10) {
                return iW0;
            }
        }
        return 0;
    }

    private void N2(RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z10) {
        int i10;
        int iS2 = S2(Integer.MIN_VALUE);
        if (iS2 != Integer.MIN_VALUE && (i10 = this.f61475u.i() - iS2) > 0) {
            int i11 = i10 - (-p3(-i10, vVar, a0Var));
            if (!z10 || i11 <= 0) {
                return;
            }
            this.f61475u.t(i11);
        }
    }

    private void O2(RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z10) {
        int iN;
        int iV2 = V2(Integer.MAX_VALUE);
        if (iV2 != Integer.MAX_VALUE && (iN = iV2 - this.f61475u.n()) > 0) {
            int iP3 = iN - p3(iN, vVar, a0Var);
            if (!z10 || iP3 <= 0) {
                return;
            }
            this.f61475u.t(-iP3);
        }
    }

    private int S2(int i10) {
        int iQ = this.f61474t[0].q(i10);
        for (int i11 = 1; i11 < this.f61473s; i11++) {
            int iQ2 = this.f61474t[i11].q(i10);
            if (iQ2 > iQ) {
                iQ = iQ2;
            }
        }
        return iQ;
    }

    private int T2(int i10) {
        int iU = this.f61474t[0].u(i10);
        for (int i11 = 1; i11 < this.f61473s; i11++) {
            int iU2 = this.f61474t[i11].u(i10);
            if (iU2 > iU) {
                iU = iU2;
            }
        }
        return iU;
    }

    private int U2(int i10) {
        int iQ = this.f61474t[0].q(i10);
        for (int i11 = 1; i11 < this.f61473s; i11++) {
            int iQ2 = this.f61474t[i11].q(i10);
            if (iQ2 < iQ) {
                iQ = iQ2;
            }
        }
        return iQ;
    }

    private int V2(int i10) {
        int iU = this.f61474t[0].u(i10);
        for (int i11 = 1; i11 < this.f61473s; i11++) {
            int iU2 = this.f61474t[i11].u(i10);
            if (iU2 < iU) {
                iU = iU2;
            }
        }
        return iU;
    }

    private c W2(r rVar) {
        int i10;
        int i11;
        int i12;
        if (h3(rVar.f61929e)) {
            i11 = this.f61473s - 1;
            i10 = -1;
            i12 = -1;
        } else {
            i10 = this.f61473s;
            i11 = 0;
            i12 = 1;
        }
        c cVar = null;
        if (rVar.f61929e == 1) {
            int iN = this.f61475u.n();
            int i13 = Integer.MAX_VALUE;
            while (i11 != i10) {
                c cVar2 = this.f61474t[i11];
                int iQ = cVar2.q(iN);
                if (iQ < i13) {
                    cVar = cVar2;
                    i13 = iQ;
                }
                i11 += i12;
            }
            return cVar;
        }
        int i14 = this.f61475u.i();
        int i15 = Integer.MIN_VALUE;
        while (i11 != i10) {
            c cVar3 = this.f61474t[i11];
            int iU = cVar3.u(i14);
            if (iU > i15) {
                cVar = cVar3;
                i15 = iU;
            }
            i11 += i12;
        }
        return cVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void a3(int i10, int i11, int i12) {
        int i13;
        int i14;
        int iR2 = this.A ? R2() : P2();
        if (i12 != 8) {
            i13 = i10 + i11;
        } else {
            if (i10 >= i11) {
                i13 = i10 + 1;
                i14 = i11;
                this.E.h(i14);
                if (i12 != 1) {
                    this.E.j(i10, i11);
                } else if (i12 == 2) {
                    this.E.k(i10, i11);
                } else if (i12 == 8) {
                    this.E.k(i10, 1);
                    this.E.j(i11, 1);
                }
                if (i13 > iR2) {
                    return;
                }
                if (i14 <= (this.A ? P2() : R2())) {
                    R1();
                    return;
                }
                return;
            }
            i13 = i11 + 1;
        }
        i14 = i10;
        this.E.h(i14);
        if (i12 != 1) {
        }
        if (i13 > iR2) {
        }
    }

    private void e3(View view, int i10, int i11, boolean z10) {
        r(view, this.K);
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
        Rect rect = this.K;
        int iD3 = D3(i10, i12 + rect.left, ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + rect.right);
        int i13 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
        Rect rect2 = this.K;
        int iD32 = D3(i11, i13 + rect2.top, ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + rect2.bottom);
        if (z10 ? i2(view, iD3, iD32, layoutParams) : g2(view, iD3, iD32, layoutParams)) {
            view.measure(iD3, iD32);
        }
    }

    private void f3(View view, LayoutParams layoutParams, boolean z10) {
        if (layoutParams.f61483f) {
            if (this.f61477w != 1) {
                e3(view, RecyclerView.LayoutManager.W(D0(), E0(), t0() + s0(), ((ViewGroup.MarginLayoutParams) layoutParams).width, true), this.J, z10);
                return;
            }
            e3(view, this.J, RecyclerView.LayoutManager.W(j0(), k0(), q0() + v0(), ((ViewGroup.MarginLayoutParams) layoutParams).height, true), z10);
            return;
        }
        if (this.f61477w != 1) {
            e3(view, RecyclerView.LayoutManager.W(D0(), E0(), t0() + s0(), ((ViewGroup.MarginLayoutParams) layoutParams).width, true), RecyclerView.LayoutManager.W(this.f61478x, k0(), 0, ((ViewGroup.MarginLayoutParams) layoutParams).height, false), z10);
            return;
        }
        e3(view, RecyclerView.LayoutManager.W(this.f61478x, E0(), 0, ((ViewGroup.MarginLayoutParams) layoutParams).width, false), RecyclerView.LayoutManager.W(j0(), k0(), q0() + v0(), ((ViewGroup.MarginLayoutParams) layoutParams).height, true), z10);
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x0155  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void g3(RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z10) {
        SavedState savedState;
        b bVar = this.L;
        if (!(this.I == null && this.C == -1) && a0Var.d() == 0) {
            H1(vVar);
            bVar.c();
            return;
        }
        boolean z11 = true;
        boolean z12 = (bVar.f61506e && this.C == -1 && this.I == null) ? false : true;
        if (z12) {
            bVar.c();
            if (this.I != null) {
                p2(bVar);
            } else {
                o3();
                bVar.f61504c = this.A;
            }
            z3(a0Var, bVar);
            bVar.f61506e = true;
        }
        if (this.I == null && this.C == -1 && (bVar.f61504c != this.G || d3() != this.H)) {
            this.E.b();
            bVar.f61505d = true;
        }
        if (V() > 0 && ((savedState = this.I) == null || savedState.f61493c < 1)) {
            if (bVar.f61505d) {
                for (int i10 = 0; i10 < this.f61473s; i10++) {
                    this.f61474t[i10].e();
                    int i11 = bVar.f61503b;
                    if (i11 != Integer.MIN_VALUE) {
                        this.f61474t[i10].A(i11);
                    }
                }
            } else if (z12 || this.L.f61507f == null) {
                for (int i12 = 0; i12 < this.f61473s; i12++) {
                    this.f61474t[i12].b(this.A, bVar.f61503b);
                }
                this.L.d(this.f61474t);
            } else {
                for (int i13 = 0; i13 < this.f61473s; i13++) {
                    c cVar = this.f61474t[i13];
                    cVar.e();
                    cVar.A(this.L.f61507f[i13]);
                }
            }
        }
        E(vVar);
        this.f61479y.f61925a = false;
        this.M = false;
        B3(this.f61476v.o());
        A3(bVar.f61502a, a0Var);
        if (bVar.f61504c) {
            s3(-1);
            D2(vVar, this.f61479y, a0Var);
            s3(1);
            r rVar = this.f61479y;
            rVar.f61927c = bVar.f61502a + rVar.f61928d;
            D2(vVar, rVar, a0Var);
        } else {
            s3(1);
            D2(vVar, this.f61479y, a0Var);
            s3(-1);
            r rVar2 = this.f61479y;
            rVar2.f61927c = bVar.f61502a + rVar2.f61928d;
            D2(vVar, rVar2, a0Var);
        }
        n3();
        if (V() > 0) {
            if (this.A) {
                N2(vVar, a0Var, true);
                O2(vVar, a0Var, false);
            } else {
                O2(vVar, a0Var, true);
                N2(vVar, a0Var, false);
            }
        }
        if (!z10 || a0Var.j() || this.F == 0 || V() <= 0 || (!this.M && b3() == null)) {
            z11 = false;
        } else {
            L1(this.P);
            if (!u2()) {
            }
        }
        if (a0Var.j()) {
            this.L.c();
        }
        this.G = bVar.f61504c;
        this.H = d3();
        if (z11) {
            this.L.c();
            g3(vVar, a0Var, false);
        }
    }

    private boolean h3(int i10) {
        if (this.f61477w == 0) {
            return (i10 == -1) != this.A;
        }
        return ((i10 == -1) == this.A) == d3();
    }

    private void j3(View view) {
        for (int i10 = this.f61473s - 1; i10 >= 0; i10--) {
            this.f61474t[i10].z(view);
        }
    }

    private void k3(RecyclerView.v vVar, r rVar) {
        if (!rVar.f61925a || rVar.f61933i) {
            return;
        }
        if (rVar.f61926b == 0) {
            if (rVar.f61929e == -1) {
                l3(vVar, rVar.f61931g);
                return;
            } else {
                m3(vVar, rVar.f61930f);
                return;
            }
        }
        if (rVar.f61929e != -1) {
            int iU2 = U2(rVar.f61931g) - rVar.f61931g;
            m3(vVar, iU2 < 0 ? rVar.f61930f : Math.min(iU2, rVar.f61926b) + rVar.f61930f);
        } else {
            int i10 = rVar.f61930f;
            int iT2 = i10 - T2(i10);
            l3(vVar, iT2 < 0 ? rVar.f61931g : rVar.f61931g - Math.min(iT2, rVar.f61926b));
        }
    }

    private void l3(RecyclerView.v vVar, int i10) {
        for (int iV = V() - 1; iV >= 0; iV--) {
            View viewU = U(iV);
            if (this.f61475u.g(viewU) < i10 || this.f61475u.r(viewU) < i10) {
                return;
            }
            LayoutParams layoutParams = (LayoutParams) viewU.getLayoutParams();
            if (layoutParams.f61483f) {
                for (int i11 = 0; i11 < this.f61473s; i11++) {
                    if (this.f61474t[i11].f61510a.size() == 1) {
                        return;
                    }
                }
                for (int i12 = 0; i12 < this.f61473s; i12++) {
                    this.f61474t[i12].x();
                }
            } else if (layoutParams.f61482e.f61510a.size() == 1) {
                return;
            } else {
                layoutParams.f61482e.x();
            }
            J1(viewU, vVar);
        }
    }

    private void m3(RecyclerView.v vVar, int i10) {
        while (V() > 0) {
            View viewU = U(0);
            if (this.f61475u.d(viewU) > i10 || this.f61475u.q(viewU) > i10) {
                return;
            }
            LayoutParams layoutParams = (LayoutParams) viewU.getLayoutParams();
            if (layoutParams.f61483f) {
                for (int i11 = 0; i11 < this.f61473s; i11++) {
                    if (this.f61474t[i11].f61510a.size() == 1) {
                        return;
                    }
                }
                for (int i12 = 0; i12 < this.f61473s; i12++) {
                    this.f61474t[i12].y();
                }
            } else if (layoutParams.f61482e.f61510a.size() == 1) {
                return;
            } else {
                layoutParams.f61482e.y();
            }
            J1(viewU, vVar);
        }
    }

    private void n3() {
        if (this.f61476v.l() == 1073741824) {
            return;
        }
        int iV = V();
        float fMax = 0.0f;
        for (int i10 = 0; i10 < iV; i10++) {
            View viewU = U(i10);
            float fE = this.f61476v.e(viewU);
            if (fE >= fMax) {
                if (((LayoutParams) viewU.getLayoutParams()).k()) {
                    fE = (fE * 1.0f) / this.f61473s;
                }
                fMax = Math.max(fMax, fE);
            }
        }
        int i11 = this.f61478x;
        int iRound = Math.round(fMax * this.f61473s);
        if (this.f61476v.l() == Integer.MIN_VALUE) {
            iRound = Math.min(iRound, this.f61476v.o());
        }
        B3(iRound);
        if (this.f61478x == i11) {
            return;
        }
        for (int i12 = 0; i12 < iV; i12++) {
            View viewU2 = U(i12);
            LayoutParams layoutParams = (LayoutParams) viewU2.getLayoutParams();
            if (!layoutParams.f61483f) {
                if (d3() && this.f61477w == 1) {
                    int i13 = -((this.f61473s - 1) - layoutParams.f61482e.f61514e);
                    viewU2.offsetLeftAndRight((this.f61478x * i13) - (i13 * i11));
                } else {
                    int i14 = layoutParams.f61482e.f61514e;
                    int i15 = this.f61478x * i14;
                    int i16 = i14 * i11;
                    if (this.f61477w == 1) {
                        viewU2.offsetLeftAndRight(i15 - i16);
                    } else {
                        viewU2.offsetTopAndBottom(i15 - i16);
                    }
                }
            }
        }
    }

    private void o2(View view) {
        for (int i10 = this.f61473s - 1; i10 >= 0; i10--) {
            this.f61474t[i10].a(view);
        }
    }

    private void o3() {
        if (this.f61477w == 1 || !d3()) {
            this.A = this.f61480z;
        } else {
            this.A = !this.f61480z;
        }
    }

    private void p2(b bVar) {
        SavedState savedState = this.I;
        int i10 = savedState.f61493c;
        if (i10 > 0) {
            if (i10 == this.f61473s) {
                for (int i11 = 0; i11 < this.f61473s; i11++) {
                    this.f61474t[i11].e();
                    SavedState savedState2 = this.I;
                    int i12 = savedState2.f61494d[i11];
                    if (i12 != Integer.MIN_VALUE) {
                        i12 += savedState2.f61499i ? this.f61475u.i() : this.f61475u.n();
                    }
                    this.f61474t[i11].A(i12);
                }
            } else {
                savedState.b();
                SavedState savedState3 = this.I;
                savedState3.f61491a = savedState3.f61492b;
            }
        }
        SavedState savedState4 = this.I;
        this.H = savedState4.f61500j;
        u3(savedState4.f61498h);
        o3();
        SavedState savedState5 = this.I;
        int i13 = savedState5.f61491a;
        if (i13 != -1) {
            this.C = i13;
            bVar.f61504c = savedState5.f61499i;
        } else {
            bVar.f61504c = this.A;
        }
        if (savedState5.f61495e > 1) {
            LazySpanLookup lazySpanLookup = this.E;
            lazySpanLookup.f61485a = savedState5.f61496f;
            lazySpanLookup.f61486b = savedState5.f61497g;
        }
    }

    private void s2(View view, LayoutParams layoutParams, r rVar) {
        if (rVar.f61929e == 1) {
            if (layoutParams.f61483f) {
                o2(view);
                return;
            } else {
                layoutParams.f61482e.a(view);
                return;
            }
        }
        if (layoutParams.f61483f) {
            j3(view);
        } else {
            layoutParams.f61482e.z(view);
        }
    }

    private void s3(int i10) {
        r rVar = this.f61479y;
        rVar.f61929e = i10;
        rVar.f61928d = this.A != (i10 == -1) ? -1 : 1;
    }

    private int t2(int i10) {
        if (V() == 0) {
            return this.A ? 1 : -1;
        }
        return (i10 < P2()) != this.A ? -1 : 1;
    }

    private boolean v2(c cVar) {
        if (this.A) {
            if (cVar.p() < this.f61475u.i()) {
                return !cVar.s((View) l2.a(cVar.f61510a, 1)).f61483f;
            }
        } else if (cVar.t() > this.f61475u.n()) {
            return !cVar.s(cVar.f61510a.get(0)).f61483f;
        }
        return false;
    }

    private int w2(RecyclerView.a0 a0Var) {
        if (V() == 0) {
            return 0;
        }
        return c0.a(a0Var, this.f61475u, H2(!this.N), G2(!this.N), this, this.N);
    }

    private void w3(int i10, int i11) {
        for (int i12 = 0; i12 < this.f61473s; i12++) {
            if (!this.f61474t[i12].f61510a.isEmpty()) {
                C3(this.f61474t[i12], i10, i11);
            }
        }
    }

    private int x2(RecyclerView.a0 a0Var) {
        if (V() == 0) {
            return 0;
        }
        return c0.b(a0Var, this.f61475u, H2(!this.N), G2(!this.N), this, this.N, this.A);
    }

    private boolean x3(RecyclerView.a0 a0Var, b bVar) {
        bVar.f61502a = this.G ? L2(a0Var.d()) : F2(a0Var.d());
        bVar.f61503b = Integer.MIN_VALUE;
        return true;
    }

    private int y2(RecyclerView.a0 a0Var) {
        if (V() == 0) {
            return 0;
        }
        return c0.c(a0Var, this.f61475u, H2(!this.N), G2(!this.N), this, this.N);
    }

    private int z2(int i10) {
        return i10 != 1 ? i10 != 2 ? i10 != 17 ? i10 != 33 ? i10 != 66 ? (i10 == 130 && this.f61477w == 1) ? 1 : Integer.MIN_VALUE : this.f61477w == 0 ? 1 : Integer.MIN_VALUE : this.f61477w == 1 ? -1 : Integer.MIN_VALUE : this.f61477w == 0 ? -1 : Integer.MIN_VALUE : (this.f61477w != 1 && d3()) ? -1 : 1 : (this.f61477w != 1 && d3()) ? 1 : -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int A(RecyclerView.a0 a0Var) {
        return y2(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int B(RecyclerView.a0 a0Var) {
        return w2(a0Var);
    }

    void B3(int i10) {
        this.f61478x = i10 / this.f61473s;
        this.J = View.MeasureSpec.makeMeasureSpec(i10, this.f61476v.l());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int C(RecyclerView.a0 a0Var) {
        return x2(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int D(RecyclerView.a0 a0Var) {
        return y2(a0Var);
    }

    public int[] E2(int[] iArr) {
        if (iArr == null) {
            iArr = new int[this.f61473s];
        } else if (iArr.length < this.f61473s) {
            throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.f61473s + ", array size:" + iArr.length);
        }
        for (int i10 = 0; i10 < this.f61473s; i10++) {
            iArr[i10] = this.f61474t[i10].f();
        }
        return iArr;
    }

    View G2(boolean z10) {
        int iN = this.f61475u.n();
        int i10 = this.f61475u.i();
        View view = null;
        for (int iV = V() - 1; iV >= 0; iV--) {
            View viewU = U(iV);
            int iG = this.f61475u.g(viewU);
            int iD = this.f61475u.d(viewU);
            if (iD > iN && iG < i10) {
                if (iD <= i10 || !z10) {
                    return viewU;
                }
                if (view == null) {
                    view = viewU;
                }
            }
        }
        return view;
    }

    View H2(boolean z10) {
        int iN = this.f61475u.n();
        int i10 = this.f61475u.i();
        int iV = V();
        View view = null;
        for (int i11 = 0; i11 < iV; i11++) {
            View viewU = U(i11);
            int iG = this.f61475u.g(viewU);
            if (this.f61475u.d(viewU) > iN && iG < i10) {
                if (iG >= iN || !z10) {
                    return viewU;
                }
                if (view == null) {
                    view = viewU;
                }
            }
        }
        return view;
    }

    int I2() {
        View viewG2 = this.A ? G2(true) : H2(true);
        if (viewG2 == null) {
            return -1;
        }
        return w0(viewG2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean J0() {
        return this.F != 0;
    }

    public int[] J2(int[] iArr) {
        if (iArr == null) {
            iArr = new int[this.f61473s];
        } else if (iArr.length < this.f61473s) {
            throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.f61473s + ", array size:" + iArr.length);
        }
        for (int i10 = 0; i10 < this.f61473s; i10++) {
            iArr[i10] = this.f61474t[i10].h();
        }
        return iArr;
    }

    public int[] K2(int[] iArr) {
        if (iArr == null) {
            iArr = new int[this.f61473s];
        } else if (iArr.length < this.f61473s) {
            throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.f61473s + ", array size:" + iArr.length);
        }
        for (int i10 = 0; i10 < this.f61473s; i10++) {
            iArr[i10] = this.f61474t[i10].i();
        }
        return iArr;
    }

    public int[] M2(int[] iArr) {
        if (iArr == null) {
            iArr = new int[this.f61473s];
        } else if (iArr.length < this.f61473s) {
            throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.f61473s + ", array size:" + iArr.length);
        }
        for (int i10 = 0; i10 < this.f61473s; i10++) {
            iArr[i10] = this.f61474t[i10].k();
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams P() {
        return this.f61477w == 0 ? new LayoutParams(-2, -1) : new LayoutParams(-1, -2);
    }

    int P2() {
        if (V() == 0) {
            return 0;
        }
        return w0(U(0));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams Q(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    public int Q2() {
        return this.F;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams R(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    int R2() {
        int iV = V();
        if (iV == 0) {
            return 0;
        }
        return w0(U(iV - 1));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int U1(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        return p3(i10, vVar, a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void V1(int i10) {
        SavedState savedState = this.I;
        if (savedState != null && savedState.f61491a != i10) {
            savedState.a();
        }
        this.C = i10;
        this.D = Integer.MIN_VALUE;
        R1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int W1(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        return p3(i10, vVar, a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void X0(int i10) {
        super.X0(i10);
        for (int i11 = 0; i11 < this.f61473s; i11++) {
            this.f61474t[i11].w(i10);
        }
    }

    public int X2() {
        return this.f61477w;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void Y0(int i10) {
        super.Y0(i10);
        for (int i11 = 0; i11 < this.f61473s; i11++) {
            this.f61474t[i11].w(i10);
        }
    }

    public boolean Y2() {
        return this.f61480z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void Z0(@q0 RecyclerView.h hVar, @q0 RecyclerView.h hVar2) {
        this.E.b();
        for (int i10 = 0; i10 < this.f61473s; i10++) {
            this.f61474t[i10].e();
        }
    }

    public int Z2() {
        return this.f61473s;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    View b3() {
        int i10;
        int iV = V();
        int i11 = iV - 1;
        BitSet bitSet = new BitSet(this.f61473s);
        bitSet.set(0, this.f61473s, true);
        byte b10 = (this.f61477w == 1 && d3()) ? (byte) 1 : (byte) -1;
        if (this.A) {
            iV = -1;
        } else {
            i11 = 0;
        }
        int i12 = i11 < iV ? 1 : -1;
        while (i11 != iV) {
            View viewU = U(i11);
            LayoutParams layoutParams = (LayoutParams) viewU.getLayoutParams();
            if (!bitSet.get(layoutParams.f61482e.f61514e)) {
                if (!layoutParams.f61483f && (i10 = i11 + i12) != iV) {
                    View viewU2 = U(i10);
                    if (this.A) {
                        int iG = this.f61475u.g(viewU);
                        int iG2 = this.f61475u.g(viewU2);
                        if (iG <= iG2) {
                            if (iG != iG2) {
                                continue;
                            }
                        }
                    } else {
                        int iD = this.f61475u.d(viewU);
                        int iD2 = this.f61475u.d(viewU2);
                        if (iD >= iD2) {
                            if (iD == iD2) {
                                if ((layoutParams.f61482e.f61514e - ((LayoutParams) viewU2.getLayoutParams()).f61482e.f61514e < 0) != (b10 < 0)) {
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                i11 += i12;
            } else if (!v2(layoutParams.f61482e)) {
                bitSet.clear(layoutParams.f61482e.f61514e);
                if (!layoutParams.f61483f) {
                    View viewU22 = U(i10);
                    if (this.A) {
                    }
                }
                i11 += i12;
            }
            return viewU;
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.z.b
    public PointF c(int i10) {
        int iT2 = t2(i10);
        PointF pointF = new PointF();
        if (iT2 == 0) {
            return null;
        }
        if (this.f61477w == 0) {
            pointF.x = iT2;
            pointF.y = 0.0f;
            return pointF;
        }
        pointF.x = 0.0f;
        pointF.y = iT2;
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void c2(Rect rect, int i10, int i11) {
        int iV;
        int iV2;
        int iT0 = t0() + s0();
        int iQ0 = q0() + v0();
        if (this.f61477w == 1) {
            iV2 = RecyclerView.LayoutManager.v(i11, rect.height() + iQ0, o0());
            iV = RecyclerView.LayoutManager.v(i10, (this.f61478x * this.f61473s) + iT0, p0());
        } else {
            iV = RecyclerView.LayoutManager.v(i10, rect.width() + iT0, p0());
            iV2 = RecyclerView.LayoutManager.v(i11, (this.f61478x * this.f61473s) + iQ0, o0());
        }
        b2(iV, iV2);
    }

    public void c3() {
        this.E.b();
        R1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void d1(RecyclerView recyclerView, RecyclerView.v vVar) {
        L1(this.P);
        for (int i10 = 0; i10 < this.f61473s; i10++) {
            this.f61474t[i10].e();
        }
        recyclerView.requestLayout();
    }

    boolean d3() {
        return m0() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @q0
    public View e1(View view, int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        View viewN;
        View viewR;
        if (V() == 0 || (viewN = N(view)) == null) {
            return null;
        }
        o3();
        int iZ2 = z2(i10);
        if (iZ2 == Integer.MIN_VALUE) {
            return null;
        }
        LayoutParams layoutParams = (LayoutParams) viewN.getLayoutParams();
        boolean z10 = layoutParams.f61483f;
        c cVar = layoutParams.f61482e;
        int iR2 = iZ2 == 1 ? R2() : P2();
        A3(iR2, a0Var);
        s3(iZ2);
        r rVar = this.f61479y;
        rVar.f61927c = rVar.f61928d + iR2;
        rVar.f61926b = (int) (this.f61475u.o() * Y);
        r rVar2 = this.f61479y;
        rVar2.f61932h = true;
        rVar2.f61925a = false;
        D2(vVar, rVar2, a0Var);
        this.G = this.A;
        if (!z10 && (viewR = cVar.r(iR2, iZ2)) != null && viewR != viewN) {
            return viewR;
        }
        if (h3(iZ2)) {
            for (int i11 = this.f61473s - 1; i11 >= 0; i11--) {
                View viewR2 = this.f61474t[i11].r(iR2, iZ2);
                if (viewR2 != null && viewR2 != viewN) {
                    return viewR2;
                }
            }
        } else {
            for (int i12 = 0; i12 < this.f61473s; i12++) {
                View viewR3 = this.f61474t[i12].r(iR2, iZ2);
                if (viewR3 != null && viewR3 != viewN) {
                    return viewR3;
                }
            }
        }
        boolean z11 = (this.f61480z ^ true) == (iZ2 == -1);
        if (!z10) {
            View viewO = O(z11 ? cVar.g() : cVar.j());
            if (viewO != null && viewO != viewN) {
                return viewO;
            }
        }
        if (h3(iZ2)) {
            for (int i13 = this.f61473s - 1; i13 >= 0; i13--) {
                if (i13 != cVar.f61514e) {
                    View viewO2 = O(z11 ? this.f61474t[i13].g() : this.f61474t[i13].j());
                    if (viewO2 != null && viewO2 != viewN) {
                        return viewO2;
                    }
                }
            }
        } else {
            for (int i14 = 0; i14 < this.f61473s; i14++) {
                View viewO3 = O(z11 ? this.f61474t[i14].g() : this.f61474t[i14].j());
                if (viewO3 != null && viewO3 != viewN) {
                    return viewO3;
                }
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void f1(AccessibilityEvent accessibilityEvent) {
        super.f1(accessibilityEvent);
        if (V() > 0) {
            View viewH2 = H2(false);
            View viewG2 = G2(false);
            if (viewH2 == null || viewG2 == null) {
                return;
            }
            int iW0 = w0(viewH2);
            int iW02 = w0(viewG2);
            if (iW0 < iW02) {
                accessibilityEvent.setFromIndex(iW0);
                accessibilityEvent.setToIndex(iW02);
            } else {
                accessibilityEvent.setFromIndex(iW02);
                accessibilityEvent.setToIndex(iW0);
            }
        }
    }

    void i3(int i10, RecyclerView.a0 a0Var) {
        int iP2;
        int i11;
        if (i10 > 0) {
            iP2 = R2();
            i11 = 1;
        } else {
            iP2 = P2();
            i11 = -1;
        }
        this.f61479y.f61925a = true;
        A3(iP2, a0Var);
        s3(i11);
        r rVar = this.f61479y;
        rVar.f61927c = iP2 + rVar.f61928d;
        rVar.f61926b = Math.abs(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void j2(RecyclerView recyclerView, RecyclerView.a0 a0Var, int i10) {
        s sVar = new s(recyclerView.getContext());
        sVar.q(i10);
        k2(sVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void m1(RecyclerView recyclerView, int i10, int i11) {
        a3(i10, i11, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void n(String str) {
        if (this.I == null) {
            super.n(str);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void n1(RecyclerView recyclerView) {
        this.E.b();
        R1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean n2() {
        return this.I == null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void o1(RecyclerView recyclerView, int i10, int i11, int i12) {
        a3(i10, i11, 8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void p1(RecyclerView recyclerView, int i10, int i11) {
        a3(i10, i11, 2);
    }

    int p3(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (V() == 0 || i10 == 0) {
            return 0;
        }
        i3(i10, a0Var);
        int iD2 = D2(vVar, this.f61479y, a0Var);
        if (this.f61479y.f61926b >= iD2) {
            i10 = i10 < 0 ? -iD2 : iD2;
        }
        this.f61475u.t(-i10);
        this.G = this.A;
        r rVar = this.f61479y;
        rVar.f61926b = 0;
        k3(vVar, rVar);
        return i10;
    }

    boolean q2() {
        int iQ = this.f61474t[0].q(Integer.MIN_VALUE);
        for (int i10 = 1; i10 < this.f61473s; i10++) {
            if (this.f61474t[i10].q(Integer.MIN_VALUE) != iQ) {
                return false;
            }
        }
        return true;
    }

    public void q3(int i10, int i11) {
        SavedState savedState = this.I;
        if (savedState != null) {
            savedState.a();
        }
        this.C = i10;
        this.D = i11;
        R1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void r1(RecyclerView recyclerView, int i10, int i11, Object obj) {
        a3(i10, i11, 4);
    }

    boolean r2() {
        int iU = this.f61474t[0].u(Integer.MIN_VALUE);
        for (int i10 = 1; i10 < this.f61473s; i10++) {
            if (this.f61474t[i10].u(Integer.MIN_VALUE) != iU) {
                return false;
            }
        }
        return true;
    }

    public void r3(int i10) {
        n(null);
        if (i10 == this.F) {
            return;
        }
        if (i10 != 0 && i10 != 2) {
            throw new IllegalArgumentException("invalid gap strategy. Must be GAP_HANDLING_NONE or GAP_HANDLING_MOVE_ITEMS_BETWEEN_SPANS");
        }
        this.F = i10;
        R1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean s() {
        return this.f61477w == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void s1(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        g3(vVar, a0Var, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean t() {
        return this.f61477w == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void t1(RecyclerView.a0 a0Var) {
        this.C = -1;
        this.D = Integer.MIN_VALUE;
        this.I = null;
        this.L.c();
    }

    public void t3(int i10) {
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        n(null);
        if (i10 == this.f61477w) {
            return;
        }
        this.f61477w = i10;
        z zVar = this.f61475u;
        this.f61475u = this.f61476v;
        this.f61476v = zVar;
        R1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean u(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    boolean u2() {
        int iP2;
        int iR2;
        if (V() != 0 && this.F != 0 && I0()) {
            if (this.A) {
                iP2 = R2();
                iR2 = P2();
            } else {
                iP2 = P2();
                iR2 = R2();
            }
            if (iP2 == 0 && b3() != null) {
                this.E.b();
                S1();
                R1();
                return true;
            }
            if (this.M) {
                int i10 = this.A ? -1 : 1;
                int i11 = iR2 + 1;
                LazySpanLookup.FullSpanItem fullSpanItemE = this.E.e(iP2, i11, i10, true);
                if (fullSpanItemE == null) {
                    this.M = false;
                    this.E.d(i11);
                    return false;
                }
                LazySpanLookup.FullSpanItem fullSpanItemE2 = this.E.e(iP2, fullSpanItemE.f61487a, i10 * (-1), true);
                if (fullSpanItemE2 == null) {
                    this.E.d(fullSpanItemE.f61487a);
                } else {
                    this.E.d(fullSpanItemE2.f61487a + 1);
                }
                S1();
                R1();
                return true;
            }
        }
        return false;
    }

    public void u3(boolean z10) {
        n(null);
        SavedState savedState = this.I;
        if (savedState != null && savedState.f61498h != z10) {
            savedState.f61498h = z10;
        }
        this.f61480z = z10;
        R1();
    }

    public void v3(int i10) {
        n(null);
        if (i10 != this.f61473s) {
            c3();
            this.f61473s = i10;
            this.B = new BitSet(this.f61473s);
            this.f61474t = new c[this.f61473s];
            for (int i11 = 0; i11 < this.f61473s; i11++) {
                this.f61474t[i11] = new c(i11);
            }
            R1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @c1({c1.a.LIBRARY})
    public void w(int i10, int i11, RecyclerView.a0 a0Var, RecyclerView.LayoutManager.c cVar) {
        int iQ;
        int iU;
        if (this.f61477w != 0) {
            i10 = i11;
        }
        if (V() == 0 || i10 == 0) {
            return;
        }
        i3(i10, a0Var);
        int[] iArr = this.O;
        if (iArr == null || iArr.length < this.f61473s) {
            this.O = new int[this.f61473s];
        }
        int i12 = 0;
        for (int i13 = 0; i13 < this.f61473s; i13++) {
            r rVar = this.f61479y;
            if (rVar.f61928d == -1) {
                iQ = rVar.f61930f;
                iU = this.f61474t[i13].u(iQ);
            } else {
                iQ = this.f61474t[i13].q(rVar.f61931g);
                iU = this.f61479y.f61931g;
            }
            int i14 = iQ - iU;
            if (i14 >= 0) {
                this.O[i12] = i14;
                i12++;
            }
        }
        Arrays.sort(this.O, 0, i12);
        for (int i15 = 0; i15 < i12 && this.f61479y.a(a0Var); i15++) {
            cVar.a(this.f61479y.f61927c, this.O[i15]);
            r rVar2 = this.f61479y;
            rVar2.f61927c += rVar2.f61928d;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void x1(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.I = savedState;
            if (this.C != -1) {
                savedState.a();
                this.I.b();
            }
            R1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int y(RecyclerView.a0 a0Var) {
        return w2(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public Parcelable y1() {
        int iU;
        int iN;
        int[] iArr;
        SavedState savedState = this.I;
        if (savedState != null) {
            return new SavedState(savedState);
        }
        SavedState savedState2 = new SavedState();
        savedState2.f61498h = this.f61480z;
        savedState2.f61499i = this.G;
        savedState2.f61500j = this.H;
        LazySpanLookup lazySpanLookup = this.E;
        if (lazySpanLookup == null || (iArr = lazySpanLookup.f61485a) == null) {
            savedState2.f61495e = 0;
        } else {
            savedState2.f61496f = iArr;
            savedState2.f61495e = iArr.length;
            savedState2.f61497g = lazySpanLookup.f61486b;
        }
        if (V() <= 0) {
            savedState2.f61491a = -1;
            savedState2.f61492b = -1;
            savedState2.f61493c = 0;
            return savedState2;
        }
        savedState2.f61491a = this.G ? R2() : P2();
        savedState2.f61492b = I2();
        int i10 = this.f61473s;
        savedState2.f61493c = i10;
        savedState2.f61494d = new int[i10];
        for (int i11 = 0; i11 < this.f61473s; i11++) {
            if (this.G) {
                iU = this.f61474t[i11].q(Integer.MIN_VALUE);
                if (iU != Integer.MIN_VALUE) {
                    iN = this.f61475u.i();
                    iU -= iN;
                }
            } else {
                iU = this.f61474t[i11].u(Integer.MIN_VALUE);
                if (iU != Integer.MIN_VALUE) {
                    iN = this.f61475u.n();
                    iU -= iN;
                }
            }
            savedState2.f61494d[i11] = iU;
        }
        return savedState2;
    }

    boolean y3(RecyclerView.a0 a0Var, b bVar) {
        int i10;
        if (!a0Var.j() && (i10 = this.C) != -1) {
            if (i10 >= 0 && i10 < a0Var.d()) {
                SavedState savedState = this.I;
                if (savedState != null && savedState.f61491a != -1 && savedState.f61493c >= 1) {
                    bVar.f61503b = Integer.MIN_VALUE;
                    bVar.f61502a = this.C;
                    return true;
                }
                View viewO = O(this.C);
                if (viewO == null) {
                    int i11 = this.C;
                    bVar.f61502a = i11;
                    int i12 = this.D;
                    if (i12 == Integer.MIN_VALUE) {
                        bVar.f61504c = t2(i11) == 1;
                        bVar.a();
                    } else {
                        bVar.b(i12);
                    }
                    bVar.f61505d = true;
                    return true;
                }
                bVar.f61502a = this.A ? R2() : P2();
                if (this.D != Integer.MIN_VALUE) {
                    if (bVar.f61504c) {
                        bVar.f61503b = (this.f61475u.i() - this.D) - this.f61475u.d(viewO);
                        return true;
                    }
                    bVar.f61503b = (this.f61475u.n() + this.D) - this.f61475u.g(viewO);
                    return true;
                }
                if (this.f61475u.e(viewO) > this.f61475u.o()) {
                    bVar.f61503b = bVar.f61504c ? this.f61475u.i() : this.f61475u.n();
                    return true;
                }
                int iG = this.f61475u.g(viewO) - this.f61475u.n();
                if (iG < 0) {
                    bVar.f61503b = -iG;
                    return true;
                }
                int i13 = this.f61475u.i() - this.f61475u.d(viewO);
                if (i13 < 0) {
                    bVar.f61503b = i13;
                    return true;
                }
                bVar.f61503b = Integer.MIN_VALUE;
                return true;
            }
            this.C = -1;
            this.D = Integer.MIN_VALUE;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int z(RecyclerView.a0 a0Var) {
        return x2(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void z1(int i10) {
        if (i10 == 0) {
            u2();
        }
    }

    void z3(RecyclerView.a0 a0Var, b bVar) {
        if (y3(a0Var, bVar)) {
            return;
        }
        x3(a0Var, bVar);
    }

    static class LazySpanLookup {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int f61484c = 10;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int[] f61485a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        List<FullSpanItem> f61486b;

        LazySpanLookup() {
        }

        private int i(int i10) {
            if (this.f61486b == null) {
                return -1;
            }
            FullSpanItem fullSpanItemF = f(i10);
            if (fullSpanItemF != null) {
                this.f61486b.remove(fullSpanItemF);
            }
            int size = this.f61486b.size();
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    i11 = -1;
                    break;
                }
                if (this.f61486b.get(i11).f61487a >= i10) {
                    break;
                }
                i11++;
            }
            if (i11 == -1) {
                return -1;
            }
            FullSpanItem fullSpanItem = this.f61486b.get(i11);
            this.f61486b.remove(i11);
            return fullSpanItem.f61487a;
        }

        private void l(int i10, int i11) {
            List<FullSpanItem> list = this.f61486b;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = this.f61486b.get(size);
                int i12 = fullSpanItem.f61487a;
                if (i12 >= i10) {
                    fullSpanItem.f61487a = i12 + i11;
                }
            }
        }

        private void m(int i10, int i11) {
            List<FullSpanItem> list = this.f61486b;
            if (list == null) {
                return;
            }
            int i12 = i10 + i11;
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = this.f61486b.get(size);
                int i13 = fullSpanItem.f61487a;
                if (i13 >= i10) {
                    if (i13 < i12) {
                        this.f61486b.remove(size);
                    } else {
                        fullSpanItem.f61487a = i13 - i11;
                    }
                }
            }
        }

        public void a(FullSpanItem fullSpanItem) {
            if (this.f61486b == null) {
                this.f61486b = new ArrayList();
            }
            int size = this.f61486b.size();
            for (int i10 = 0; i10 < size; i10++) {
                FullSpanItem fullSpanItem2 = this.f61486b.get(i10);
                if (fullSpanItem2.f61487a == fullSpanItem.f61487a) {
                    this.f61486b.remove(i10);
                }
                if (fullSpanItem2.f61487a >= fullSpanItem.f61487a) {
                    this.f61486b.add(i10, fullSpanItem);
                    return;
                }
            }
            this.f61486b.add(fullSpanItem);
        }

        void b() {
            int[] iArr = this.f61485a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f61486b = null;
        }

        void c(int i10) {
            int[] iArr = this.f61485a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i10, 10) + 1];
                this.f61485a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i10 >= iArr.length) {
                int[] iArr3 = new int[o(i10)];
                this.f61485a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.f61485a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        int d(int i10) {
            List<FullSpanItem> list = this.f61486b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (this.f61486b.get(size).f61487a >= i10) {
                        this.f61486b.remove(size);
                    }
                }
            }
            return h(i10);
        }

        public FullSpanItem e(int i10, int i11, int i12, boolean z10) {
            List<FullSpanItem> list = this.f61486b;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i13 = 0; i13 < size; i13++) {
                FullSpanItem fullSpanItem = this.f61486b.get(i13);
                int i14 = fullSpanItem.f61487a;
                if (i14 >= i11) {
                    return null;
                }
                if (i14 >= i10 && (i12 == 0 || fullSpanItem.f61488b == i12 || (z10 && fullSpanItem.f61490d))) {
                    return fullSpanItem;
                }
            }
            return null;
        }

        public FullSpanItem f(int i10) {
            List<FullSpanItem> list = this.f61486b;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = this.f61486b.get(size);
                if (fullSpanItem.f61487a == i10) {
                    return fullSpanItem;
                }
            }
            return null;
        }

        int g(int i10) {
            int[] iArr = this.f61485a;
            if (iArr == null || i10 >= iArr.length) {
                return -1;
            }
            return iArr[i10];
        }

        int h(int i10) {
            int[] iArr = this.f61485a;
            if (iArr == null || i10 >= iArr.length) {
                return -1;
            }
            int i11 = i(i10);
            if (i11 == -1) {
                int[] iArr2 = this.f61485a;
                Arrays.fill(iArr2, i10, iArr2.length, -1);
                return this.f61485a.length;
            }
            int iMin = Math.min(i11 + 1, this.f61485a.length);
            Arrays.fill(this.f61485a, i10, iMin, -1);
            return iMin;
        }

        void j(int i10, int i11) {
            int[] iArr = this.f61485a;
            if (iArr == null || i10 >= iArr.length) {
                return;
            }
            int i12 = i10 + i11;
            c(i12);
            int[] iArr2 = this.f61485a;
            System.arraycopy(iArr2, i10, iArr2, i12, (iArr2.length - i10) - i11);
            Arrays.fill(this.f61485a, i10, i12, -1);
            l(i10, i11);
        }

        void k(int i10, int i11) {
            int[] iArr = this.f61485a;
            if (iArr == null || i10 >= iArr.length) {
                return;
            }
            int i12 = i10 + i11;
            c(i12);
            int[] iArr2 = this.f61485a;
            System.arraycopy(iArr2, i12, iArr2, i10, (iArr2.length - i10) - i11);
            int[] iArr3 = this.f61485a;
            Arrays.fill(iArr3, iArr3.length - i11, iArr3.length, -1);
            m(i10, i11);
        }

        void n(int i10, c cVar) {
            c(i10);
            this.f61485a[i10] = cVar.f61514e;
        }

        int o(int i10) {
            int length = this.f61485a.length;
            while (length <= i10) {
                length *= 2;
            }
            return length;
        }

        @SuppressLint({"BanParcelableUsage"})
        static class FullSpanItem implements Parcelable {
            public static final Parcelable.Creator<FullSpanItem> CREATOR = new a();

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f61487a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f61488b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int[] f61489c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            boolean f61490d;

            class a implements Parcelable.Creator<FullSpanItem> {
                a() {
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public FullSpanItem createFromParcel(Parcel parcel) {
                    return new FullSpanItem(parcel);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public FullSpanItem[] newArray(int i10) {
                    return new FullSpanItem[i10];
                }
            }

            FullSpanItem(Parcel parcel) {
                this.f61487a = parcel.readInt();
                this.f61488b = parcel.readInt();
                this.f61490d = parcel.readInt() == 1;
                int i10 = parcel.readInt();
                if (i10 > 0) {
                    int[] iArr = new int[i10];
                    this.f61489c = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            int a(int i10) {
                int[] iArr = this.f61489c;
                if (iArr == null) {
                    return 0;
                }
                return iArr[i10];
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public String toString() {
                return "FullSpanItem{mPosition=" + this.f61487a + ", mGapDir=" + this.f61488b + ", mHasUnwantedGapAfter=" + this.f61490d + ", mGapPerSpan=" + Arrays.toString(this.f61489c) + '}';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i10) {
                parcel.writeInt(this.f61487a);
                parcel.writeInt(this.f61488b);
                parcel.writeInt(this.f61490d ? 1 : 0);
                int[] iArr = this.f61489c;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.f61489c);
                }
            }

            FullSpanItem() {
            }
        }
    }

    public StaggeredGridLayoutManager(int i10, int i11) {
        this.f61477w = i11;
        v3(i10);
        this.f61479y = new r();
        C2();
    }
}