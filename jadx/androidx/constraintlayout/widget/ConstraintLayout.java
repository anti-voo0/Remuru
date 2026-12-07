package androidx.constraintlayout.widget;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.constraintlayout.core.widgets.analyzer.b;
import androidx.constraintlayout.core.widgets.d;
import androidx.constraintlayout.core.widgets.e;
import androidx.constraintlayout.core.widgets.k;
import androidx.constraintlayout.core.widgets.n;
import androidx.constraintlayout.widget.h;
import androidx.core.view.y1;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class ConstraintLayout extends ViewGroup {
    private static final boolean B = true;
    private static final boolean C = false;
    private static final boolean D = false;
    private static final boolean E = false;
    public static final int F = 0;
    private static i G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    SparseArray<View> f40895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<ConstraintHelper> f40896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected androidx.constraintlayout.core.widgets.f f40897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f40898d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f40899e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f40900f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f40901g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected boolean f40902h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f40903i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private e f40904j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected androidx.constraintlayout.widget.b f40905k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f40906l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private HashMap<String, Integer> f40907m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f40908n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f40909o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    int f40910p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int f40911q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    int f40912r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    int f40913s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private SparseArray<androidx.constraintlayout.core.widgets.e> f40914t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private androidx.constraintlayout.core.f f40915u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    b f40916v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f40917w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f40918x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ArrayList<c> f40919y;
    private static final String A = "ConstraintLayout";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final String f40894z = "ConstraintLayout-2.2.0-alpha04";

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f41007a;

        static {
            int[] iArr = new int[e.b.values().length];
            f41007a = iArr;
            try {
                iArr[e.b.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f41007a[e.b.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f41007a[e.b.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f41007a[e.b.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    class b implements b.InterfaceC0316b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ConstraintLayout f41008a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f41009b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f41010c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f41011d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f41012e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f41013f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f41014g;

        b(ConstraintLayout constraintLayout) {
            this.f41008a = constraintLayout;
        }

        private boolean d(int i10, int i11, int i12) {
            if (i10 == i11) {
                return true;
            }
            int mode = View.MeasureSpec.getMode(i10);
            int mode2 = View.MeasureSpec.getMode(i11);
            int size = View.MeasureSpec.getSize(i11);
            if (mode2 == 1073741824) {
                return (mode == Integer.MIN_VALUE || mode == 0) && i12 == size;
            }
            return false;
        }

        public void a(int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f41009b = i12;
            this.f41010c = i13;
            this.f41011d = i14;
            this.f41012e = i15;
            this.f41013f = i10;
            this.f41014g = i11;
        }

        @Override // androidx.constraintlayout.core.widgets.analyzer.b.InterfaceC0316b
        public final void b() {
            int childCount = this.f41008a.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = this.f41008a.getChildAt(i10);
                if (childAt instanceof Placeholder) {
                    ((Placeholder) childAt).f(this.f41008a);
                }
            }
            int size = this.f41008a.f40896b.size();
            if (size > 0) {
                for (int i11 = 0; i11 < size; i11++) {
                    ((ConstraintHelper) this.f41008a.f40896b.get(i11)).getClass();
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:111:0x01cf  */
        /* JADX WARN: Removed duplicated region for block: B:112:0x01d1  */
        /* JADX WARN: Removed duplicated region for block: B:114:0x01d4  */
        /* JADX WARN: Removed duplicated region for block: B:115:0x01d6  */
        /* JADX WARN: Removed duplicated region for block: B:122:0x01e2  */
        /* JADX WARN: Removed duplicated region for block: B:128:0x01ec  */
        /* JADX WARN: Removed duplicated region for block: B:134:0x01f8  */
        /* JADX WARN: Removed duplicated region for block: B:139:0x0203  */
        /* JADX WARN: Removed duplicated region for block: B:142:0x0208  */
        /* JADX WARN: Removed duplicated region for block: B:223:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:55:0x00de  */
        /* JADX WARN: Removed duplicated region for block: B:86:0x0148  */
        @Override // androidx.constraintlayout.core.widgets.analyzer.b.InterfaceC0316b
        @SuppressLint({"WrongCall"})
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void c(androidx.constraintlayout.core.widgets.e eVar, b.a aVar) {
            long jNanoTime;
            int iMakeMeasureSpec;
            int childMeasureSpec;
            int i10;
            int iMakeMeasureSpec2;
            androidx.constraintlayout.core.widgets.f fVar;
            int baseline;
            int iMax;
            int iMax2;
            long j10;
            int i11;
            if (eVar == null) {
                return;
            }
            if (eVar.l0() == 8 && !eVar.C0()) {
                aVar.f39850e = 0;
                aVar.f39851f = 0;
                aVar.f39852g = 0;
                return;
            }
            if (eVar.U() == null) {
                return;
            }
            if (ConstraintLayout.this.f40915u != null) {
                ConstraintLayout.this.f40915u.N++;
                jNanoTime = System.nanoTime();
            } else {
                jNanoTime = 0;
            }
            e.b bVar = aVar.f39846a;
            e.b bVar2 = aVar.f39847b;
            int i12 = aVar.f39848c;
            int i13 = aVar.f39849d;
            int i14 = this.f41009b + this.f41010c;
            int i15 = this.f41011d;
            View view = (View) eVar.w();
            int[] iArr = a.f41007a;
            int i16 = iArr[bVar.ordinal()];
            if (i16 == 1) {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i12, 1073741824);
            } else if (i16 == 2) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f41013f, i15, -2);
            } else {
                if (i16 != 3) {
                    if (i16 != 4) {
                        childMeasureSpec = 0;
                    } else {
                        childMeasureSpec = ViewGroup.getChildMeasureSpec(this.f41013f, i15, -2);
                        boolean z10 = eVar.f40039w == 1;
                        int i17 = aVar.f39855j;
                        if (i17 == b.a.f39844l || i17 == b.a.f39845m) {
                            boolean z11 = view.getMeasuredHeight() == eVar.D();
                            if (aVar.f39855j == b.a.f39845m || !z10 || ((z10 && z11) || (view instanceof Placeholder) || eVar.G0())) {
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(eVar.m0(), 1073741824);
                            }
                        }
                    }
                    i10 = iArr[bVar2.ordinal()];
                    if (i10 != 1) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i13, 1073741824);
                    } else if (i10 == 2) {
                        iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f41014g, i14, -2);
                    } else if (i10 == 3) {
                        iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f41014g, eVar.k0() + i14, -1);
                    } else if (i10 != 4) {
                        iMakeMeasureSpec2 = 0;
                    } else {
                        iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f41014g, i14, -2);
                        boolean z12 = eVar.f40041x == 1;
                        int i18 = aVar.f39855j;
                        if (i18 == b.a.f39844l || i18 == b.a.f39845m) {
                            boolean z13 = view.getMeasuredWidth() == eVar.m0();
                            if (aVar.f39855j == b.a.f39845m || !z12 || ((z12 && z13) || (view instanceof Placeholder) || eVar.H0())) {
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(eVar.D(), 1073741824);
                            }
                        }
                    }
                    fVar = (androidx.constraintlayout.core.widgets.f) eVar.U();
                    if (fVar == null && k.b(ConstraintLayout.this.f40903i, 256) && view.getMeasuredWidth() == eVar.m0() && view.getMeasuredWidth() < fVar.m0() && view.getMeasuredHeight() == eVar.D() && view.getMeasuredHeight() < fVar.D() && view.getBaseline() == eVar.t() && !eVar.F0() && d(eVar.J(), childMeasureSpec, eVar.m0()) && d(eVar.K(), iMakeMeasureSpec2, eVar.D())) {
                        aVar.f39850e = eVar.m0();
                        aVar.f39851f = eVar.D();
                        aVar.f39852g = eVar.t();
                        return;
                    }
                    e.b bVar3 = e.b.MATCH_CONSTRAINT;
                    boolean z14 = bVar != bVar3;
                    boolean z15 = bVar2 != bVar3;
                    e.b bVar4 = e.b.MATCH_PARENT;
                    boolean z16 = bVar2 != bVar4 || bVar2 == e.b.FIXED;
                    boolean z17 = bVar != bVar4 || bVar == e.b.FIXED;
                    boolean z18 = !z14 && eVar.f40006f0 > 0.0f;
                    boolean z19 = !z15 && eVar.f40006f0 > 0.0f;
                    if (view != null) {
                        return;
                    }
                    LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
                    int i19 = aVar.f39855j;
                    boolean z20 = z17;
                    if (i19 != b.a.f39844l && i19 != b.a.f39845m && z14 && eVar.f40039w == 0 && z15 && eVar.f40041x == 0) {
                        j10 = jNanoTime;
                        iMax2 = 0;
                        baseline = 0;
                        i11 = -1;
                        iMax = 0;
                    } else {
                        if ((view instanceof VirtualLayout) && (eVar instanceof n)) {
                            ((VirtualLayout) view).R((n) eVar, childMeasureSpec, iMakeMeasureSpec2);
                        } else {
                            view.measure(childMeasureSpec, iMakeMeasureSpec2);
                        }
                        eVar.K1(childMeasureSpec, iMakeMeasureSpec2);
                        int measuredWidth = view.getMeasuredWidth();
                        int measuredHeight = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                        int i20 = eVar.f40045z;
                        iMax = i20 > 0 ? Math.max(i20, measuredWidth) : measuredWidth;
                        int i21 = iMakeMeasureSpec2;
                        int i22 = eVar.A;
                        if (i22 > 0) {
                            iMax = Math.min(i22, iMax);
                        }
                        int i23 = eVar.C;
                        iMax2 = i23 > 0 ? Math.max(i23, measuredHeight) : measuredHeight;
                        int i24 = childMeasureSpec;
                        int i25 = eVar.D;
                        if (i25 > 0) {
                            iMax2 = Math.min(i25, iMax2);
                        }
                        j10 = jNanoTime;
                        if (!k.b(ConstraintLayout.this.f40903i, 1)) {
                            if (z18 && z16) {
                                iMax = (int) ((iMax2 * eVar.f40006f0) + 0.5f);
                            } else if (z19 && z20) {
                                iMax2 = (int) ((iMax / eVar.f40006f0) + 0.5f);
                            }
                        }
                        if (measuredWidth != iMax || measuredHeight != iMax2) {
                            int iMakeMeasureSpec3 = measuredWidth != iMax ? View.MeasureSpec.makeMeasureSpec(iMax, 1073741824) : i24;
                            int iMakeMeasureSpec4 = measuredHeight != iMax2 ? View.MeasureSpec.makeMeasureSpec(iMax2, 1073741824) : i21;
                            view.measure(iMakeMeasureSpec3, iMakeMeasureSpec4);
                            eVar.K1(iMakeMeasureSpec3, iMakeMeasureSpec4);
                            iMax = view.getMeasuredWidth();
                            iMax2 = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                        }
                        i11 = -1;
                    }
                    boolean z21 = baseline != i11;
                    aVar.f39854i = (iMax == aVar.f39848c && iMax2 == aVar.f39849d) ? false : true;
                    if (layoutParams.f40936g0) {
                        z21 = true;
                    }
                    if (z21 && baseline != -1 && eVar.t() != baseline) {
                        aVar.f39854i = true;
                    }
                    aVar.f39850e = iMax;
                    aVar.f39851f = iMax2;
                    aVar.f39853h = z21;
                    aVar.f39852g = baseline;
                    if (ConstraintLayout.this.f40915u != null) {
                        long jNanoTime2 = System.nanoTime();
                        androidx.constraintlayout.core.f fVar2 = ConstraintLayout.this.f40915u;
                        fVar2.f38792a = (jNanoTime2 - j10) + fVar2.f38792a;
                        return;
                    }
                    return;
                }
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f41013f, eVar.I() + i15, -1);
            }
            childMeasureSpec = iMakeMeasureSpec;
            i10 = iArr[bVar2.ordinal()];
            if (i10 != 1) {
            }
            fVar = (androidx.constraintlayout.core.widgets.f) eVar.U();
            if (fVar == null) {
            }
            e.b bVar32 = e.b.MATCH_CONSTRAINT;
            if (bVar != bVar32) {
            }
            if (bVar2 != bVar32) {
            }
            e.b bVar42 = e.b.MATCH_PARENT;
            if (bVar2 != bVar42) {
            }
            if (bVar != bVar42) {
            }
            if (z14) {
            }
            if (z15) {
            }
            if (view != null) {
            }
        }
    }

    public interface c {
        boolean a(int i10, int i11, int i12, View view, LayoutParams layoutParams);
    }

    public ConstraintLayout(@o0 Context context) {
        super(context);
        this.f40895a = new SparseArray<>();
        this.f40896b = new ArrayList<>(4);
        this.f40897c = new androidx.constraintlayout.core.widgets.f();
        this.f40898d = 0;
        this.f40899e = 0;
        this.f40900f = Integer.MAX_VALUE;
        this.f40901g = Integer.MAX_VALUE;
        this.f40902h = true;
        this.f40903i = 257;
        this.f40904j = null;
        this.f40905k = null;
        this.f40906l = -1;
        this.f40907m = new HashMap<>();
        this.f40908n = -1;
        this.f40909o = -1;
        this.f40910p = -1;
        this.f40911q = -1;
        this.f40912r = 0;
        this.f40913s = 0;
        this.f40914t = new SparseArray<>();
        this.f40916v = new b(this);
        this.f40917w = 0;
        this.f40918x = 0;
        G(null, 0, 0);
    }

    private int A() {
        int iMax = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        int iMax2 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    public static i C() {
        if (G == null) {
            G = new i();
        }
        return G;
    }

    private androidx.constraintlayout.core.widgets.e D(int i10) {
        if (i10 == 0) {
            return this.f40897c;
        }
        View viewFindViewById = this.f40895a.get(i10);
        if (viewFindViewById == null && (viewFindViewById = findViewById(i10)) != null && viewFindViewById != this && viewFindViewById.getParent() == this) {
            onViewAdded(viewFindViewById);
        }
        if (viewFindViewById == this) {
            return this.f40897c;
        }
        if (viewFindViewById == null) {
            return null;
        }
        return ((LayoutParams) viewFindViewById.getLayoutParams()).f40966v0;
    }

    private void G(AttributeSet attributeSet, int i10, int i11) {
        this.f40897c.i1(this);
        this.f40897c.V2(this.f40916v);
        this.f40895a.put(getId(), this);
        this.f40904j = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h.c.H1, i10, i11);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i12 = 0; i12 < indexCount; i12++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i12);
                if (index == h.c.Y1) {
                    this.f40898d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f40898d);
                } else if (index == h.c.Z1) {
                    this.f40899e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f40899e);
                } else if (index == h.c.W1) {
                    this.f40900f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f40900f);
                } else if (index == h.c.X1) {
                    this.f40901g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f40901g);
                } else if (index == h.c.R3) {
                    this.f40903i = typedArrayObtainStyledAttributes.getInt(index, this.f40903i);
                } else if (index == h.c.M2) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            K(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.f40905k = null;
                        }
                    }
                } else if (index == h.c.f41829q2) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        e eVar = new e();
                        this.f40904j = eVar;
                        eVar.y0(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.f40904j = null;
                    }
                    this.f40906l = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f40897c.W2(this.f40903i);
    }

    private void J() {
        this.f40902h = true;
        this.f40908n = -1;
        this.f40909o = -1;
        this.f40910p = -1;
        this.f40911q = -1;
        this.f40912r = 0;
        this.f40913s = 0;
    }

    private void O() {
        boolean zIsInEditMode = isInEditMode();
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            androidx.constraintlayout.core.widgets.e eVarF = F(getChildAt(i10));
            if (eVarF != null) {
                eVarF.R0();
            }
        }
        if (zIsInEditMode) {
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                try {
                    String resourceName = getResources().getResourceName(childAt.getId());
                    Q(0, resourceName, Integer.valueOf(childAt.getId()));
                    int iIndexOf = resourceName.indexOf(47);
                    if (iIndexOf != -1) {
                        resourceName = resourceName.substring(iIndexOf + 1);
                    }
                    D(childAt.getId()).k1(resourceName);
                } catch (Resources.NotFoundException unused) {
                }
            }
        }
        if (this.f40906l != -1) {
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt2 = getChildAt(i12);
                if (childAt2.getId() == this.f40906l && (childAt2 instanceof Constraints)) {
                    this.f40904j = ((Constraints) childAt2).c();
                }
            }
        }
        e eVar = this.f40904j;
        if (eVar != null) {
            eVar.t(this, true);
        }
        this.f40897c.q2();
        int size = this.f40896b.size();
        if (size > 0) {
            for (int i13 = 0; i13 < size; i13++) {
                this.f40896b.get(i13).P(this);
            }
        }
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt3 = getChildAt(i14);
            if (childAt3 instanceof Placeholder) {
                ((Placeholder) childAt3).g(this);
            }
        }
        this.f40914t.clear();
        this.f40914t.put(0, this.f40897c);
        this.f40914t.put(getId(), this.f40897c);
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt4 = getChildAt(i15);
            this.f40914t.put(childAt4.getId(), F(childAt4));
        }
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt5 = getChildAt(i16);
            androidx.constraintlayout.core.widgets.e eVarF2 = F(childAt5);
            if (eVarF2 != null) {
                LayoutParams layoutParams = (LayoutParams) childAt5.getLayoutParams();
                this.f40897c.a(eVarF2);
                j(zIsInEditMode, childAt5, eVarF2, layoutParams, this.f40914t);
            }
        }
    }

    private void Z(androidx.constraintlayout.core.widgets.e eVar, LayoutParams layoutParams, SparseArray<androidx.constraintlayout.core.widgets.e> sparseArray, int i10, d.a aVar) {
        View view = this.f40895a.get(i10);
        androidx.constraintlayout.core.widgets.e eVar2 = sparseArray.get(i10);
        if (eVar2 == null || view == null || !(view.getLayoutParams() instanceof LayoutParams)) {
            return;
        }
        layoutParams.f40936g0 = true;
        d.a aVar2 = d.a.BASELINE;
        if (aVar == aVar2) {
            LayoutParams layoutParams2 = (LayoutParams) view.getLayoutParams();
            layoutParams2.f40936g0 = true;
            layoutParams2.f40966v0.y1(true);
        }
        eVar.r(aVar2).b(eVar2.r(aVar), layoutParams.D, layoutParams.C, true);
        eVar.y1(true);
        eVar.r(d.a.TOP).x();
        eVar.r(d.a.BOTTOM).x();
    }

    private boolean a0() {
        int childCount = getChildCount();
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            if (i10 >= childCount) {
                break;
            }
            if (getChildAt(i10).isLayoutRequested()) {
                z10 = true;
                break;
            }
            i10++;
        }
        if (z10) {
            O();
        }
        return z10;
    }

    public String B() {
        int id2;
        StringBuilder sb2 = new StringBuilder();
        if (this.f40897c.f40023o == null) {
            int id3 = getId();
            if (id3 != -1) {
                this.f40897c.f40023o = getContext().getResources().getResourceEntryName(id3);
            } else {
                this.f40897c.f40023o = "parent";
            }
        }
        if (this.f40897c.y() == null) {
            androidx.constraintlayout.core.widgets.f fVar = this.f40897c;
            fVar.k1(fVar.f40023o);
            this.f40897c.getClass();
        }
        ArrayList arrayListM2 = this.f40897c.m2();
        int size = arrayListM2.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayListM2.get(i10);
            i10++;
            androidx.constraintlayout.core.widgets.e eVar = (androidx.constraintlayout.core.widgets.e) obj;
            View view = (View) eVar.w();
            if (view != null) {
                if (eVar.f40023o == null && (id2 = view.getId()) != -1) {
                    eVar.f40023o = getContext().getResources().getResourceEntryName(id2);
                }
                if (eVar.y() == null) {
                    eVar.k1(eVar.f40023o);
                }
            }
        }
        this.f40897c.b0(sb2);
        return sb2.toString();
    }

    public View E(int i10) {
        return this.f40895a.get(i10);
    }

    public final androidx.constraintlayout.core.widgets.e F(View view) {
        if (view == this) {
            return this.f40897c;
        }
        if (view == null) {
            return null;
        }
        if (view.getLayoutParams() instanceof LayoutParams) {
            return ((LayoutParams) view.getLayoutParams()).f40966v0;
        }
        view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof LayoutParams) {
            return ((LayoutParams) view.getLayoutParams()).f40966v0;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean H() {
        return (getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection();
    }

    public void I(int i10) {
        if (i10 == 0) {
            this.f40905k = null;
            return;
        }
        try {
            this.f40905k = new androidx.constraintlayout.widget.b(getContext(), this, i10);
        } catch (Resources.NotFoundException unused) {
            this.f40905k = null;
        }
    }

    protected void K(int i10) {
        this.f40905k = new androidx.constraintlayout.widget.b(getContext(), this, i10);
    }

    void L(c cVar) {
        if (cVar == null) {
            return;
        }
        this.f40919y.remove(cVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void M(int i10, int i11, int i12, int i13, boolean z10, boolean z11) {
        b bVar = this.f40916v;
        int i14 = bVar.f41012e;
        int iResolveSizeAndState = View.resolveSizeAndState(i12 + bVar.f41011d, i10, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(i13 + i14, i11, 0);
        int i15 = iResolveSizeAndState & y1.f44346x;
        int i16 = iResolveSizeAndState2 & y1.f44346x;
        int iMin = Math.min(this.f40900f, i15);
        int iMin2 = Math.min(this.f40901g, i16);
        if (z10) {
            iMin |= 16777216;
        }
        if (z11) {
            iMin2 |= 16777216;
        }
        setMeasuredDimension(iMin, iMin2);
        this.f40908n = iMin;
        this.f40909o = iMin2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void N(androidx.constraintlayout.core.widgets.f fVar, int i10, int i11, int i12) {
        int i13;
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size2 = View.MeasureSpec.getSize(i12);
        int iMax = Math.max(0, getPaddingTop());
        int iMax2 = Math.max(0, getPaddingBottom());
        int i14 = iMax + iMax2;
        int iA = A();
        this.f40916v.a(i11, i12, iMax, iMax2, iA, i14);
        int iMax3 = Math.max(0, getPaddingStart());
        int iMax4 = Math.max(0, getPaddingEnd());
        if (iMax3 > 0 || iMax4 > 0) {
            if (H()) {
                i13 = iMax4;
            }
            int i15 = size - iA;
            int i16 = size2 - i14;
            X(fVar, mode, i15, mode2, i16);
            fVar.R2(i10, mode, i15, mode2, i16, this.f40908n, this.f40909o, i13, iMax);
        }
        iMax3 = Math.max(0, getPaddingLeft());
        i13 = iMax3;
        int i152 = size - iA;
        int i162 = size2 - i14;
        X(fVar, mode, i152, mode2, i162);
        fVar.R2(i10, mode, i152, mode2, i162, this.f40908n, this.f40909o, i13, iMax);
    }

    public void P(e eVar) {
        this.f40904j = eVar;
    }

    public void Q(int i10, Object obj, Object obj2) {
        if (i10 == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.f40907m == null) {
                this.f40907m = new HashMap<>();
            }
            String strSubstring = (String) obj;
            int iIndexOf = strSubstring.indexOf("/");
            if (iIndexOf != -1) {
                strSubstring = strSubstring.substring(iIndexOf + 1);
            }
            Integer num = (Integer) obj2;
            num.intValue();
            this.f40907m.put(strSubstring, num);
        }
    }

    public void R(int i10) {
        if (i10 == this.f40901g) {
            return;
        }
        this.f40901g = i10;
        requestLayout();
    }

    public void S(int i10) {
        if (i10 == this.f40900f) {
            return;
        }
        this.f40900f = i10;
        requestLayout();
    }

    public void T(int i10) {
        if (i10 == this.f40899e) {
            return;
        }
        this.f40899e = i10;
        requestLayout();
    }

    public void U(int i10) {
        if (i10 == this.f40898d) {
            return;
        }
        this.f40898d = i10;
        requestLayout();
    }

    public void V(g gVar) {
        androidx.constraintlayout.widget.b bVar = this.f40905k;
        if (bVar != null) {
            bVar.d(gVar);
        }
    }

    public void W(int i10) {
        this.f40903i = i10;
        this.f40897c.W2(i10);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003e A[PHI: r2
      0x003e: PHI (r2v4 androidx.constraintlayout.core.widgets.e$b) = (r2v3 androidx.constraintlayout.core.widgets.e$b), (r2v0 androidx.constraintlayout.core.widgets.e$b) binds: [B:21:0x004a, B:17:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void X(androidx.constraintlayout.core.widgets.f fVar, int i10, int i11, int i12, int i13) {
        e.b bVar;
        b bVar2 = this.f40916v;
        int i14 = bVar2.f41012e;
        int i15 = bVar2.f41011d;
        e.b bVar3 = e.b.FIXED;
        int childCount = getChildCount();
        if (i10 == Integer.MIN_VALUE) {
            bVar = e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i11 = Math.max(0, this.f40898d);
            }
        } else if (i10 == 0) {
            bVar = e.b.WRAP_CONTENT;
            i11 = childCount == 0 ? Math.max(0, this.f40898d) : 0;
        } else if (i10 != 1073741824) {
            bVar = bVar3;
        } else {
            i11 = Math.min(this.f40900f - i15, i11);
            bVar = bVar3;
        }
        if (i12 == Integer.MIN_VALUE) {
            bVar3 = e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i13 = Math.max(0, this.f40899e);
            }
        } else if (i12 != 0) {
            i13 = i12 != 1073741824 ? 0 : Math.min(this.f40901g - i14, i13);
        } else {
            bVar3 = e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i13 = Math.max(0, this.f40899e);
            }
        }
        if (i11 != fVar.m0() || i13 != fVar.D()) {
            fVar.N2();
        }
        fVar.g2(0);
        fVar.h2(0);
        fVar.N1(this.f40900f - i15);
        fVar.M1(this.f40901g - i14);
        fVar.Q1(0);
        fVar.P1(0);
        fVar.E1(bVar);
        fVar.d2(i11);
        fVar.Z1(bVar3);
        fVar.z1(i13);
        fVar.Q1(this.f40898d - i15);
        fVar.P1(this.f40899e - i14);
    }

    public void Y(int i10, int i11, int i12) {
        androidx.constraintlayout.widget.b bVar = this.f40905k;
        if (bVar != null) {
            bVar.e(i10, i11, i12);
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<ConstraintHelper> arrayList = this.f40896b;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i10 = 0; i10 < size; i10++) {
                this.f40896b.get(i10).N(this);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i12 = Integer.parseInt(strArrSplit[0]);
                        int i13 = Integer.parseInt(strArrSplit[1]);
                        int i14 = Integer.parseInt(strArrSplit[2]);
                        int i15 = (int) ((i12 / 1080.0f) * width);
                        int i16 = (int) ((i13 / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f10 = i15;
                        float f11 = i16;
                        float f12 = i15 + ((int) ((i14 / 1080.0f) * width));
                        canvas.drawLine(f10, f11, f12, f11, paint);
                        float f13 = i16 + ((int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height));
                        canvas.drawLine(f12, f11, f12, f13, paint);
                        canvas.drawLine(f12, f13, f10, f13, paint);
                        canvas.drawLine(f10, f13, f10, f11, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f10, f11, f12, f13, paint);
                        canvas.drawLine(f10, f13, f12, f11, paint);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public void forceLayout() {
        J();
        super.forceLayout();
    }

    public void i(c cVar) {
        if (this.f40919y == null) {
            this.f40919y = new ArrayList<>();
        }
        this.f40919y.add(cVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void j(boolean z10, View view, androidx.constraintlayout.core.widgets.e eVar, LayoutParams layoutParams, SparseArray<androidx.constraintlayout.core.widgets.e> sparseArray) {
        androidx.constraintlayout.core.widgets.e eVar2;
        androidx.constraintlayout.core.widgets.e eVar3;
        androidx.constraintlayout.core.widgets.e eVar4;
        androidx.constraintlayout.core.widgets.e eVar5;
        LayoutParams layoutParams2;
        androidx.constraintlayout.core.widgets.e eVar6;
        float f10;
        int i10;
        layoutParams.e();
        layoutParams.f40968w0 = false;
        eVar.c2(view.getVisibility());
        if (layoutParams.f40942j0) {
            eVar.I1(true);
            eVar.c2(8);
        }
        eVar.i1(view);
        if (view instanceof ConstraintHelper) {
            ((ConstraintHelper) view).G(eVar, this.f40897c.P2());
        }
        if (layoutParams.f40938h0) {
            androidx.constraintlayout.core.widgets.h hVar = (androidx.constraintlayout.core.widgets.h) eVar;
            int i11 = layoutParams.f40960s0;
            int i12 = layoutParams.f40962t0;
            float f11 = layoutParams.f40964u0;
            if (f11 != -1.0f) {
                hVar.A2(f11);
                return;
            } else if (i11 != -1) {
                hVar.y2(i11);
                return;
            } else {
                if (i12 != -1) {
                    hVar.z2(i12);
                    return;
                }
                return;
            }
        }
        int i13 = layoutParams.f40946l0;
        int i14 = layoutParams.f40948m0;
        int i15 = layoutParams.f40950n0;
        int i16 = layoutParams.f40952o0;
        int i17 = layoutParams.f40954p0;
        int i18 = layoutParams.f40956q0;
        float f12 = layoutParams.f40958r0;
        int i19 = layoutParams.f40953p;
        if (i19 != -1) {
            androidx.constraintlayout.core.widgets.e eVar7 = sparseArray.get(i19);
            if (eVar7 != null) {
                eVar.m(eVar7, layoutParams.f40957r, layoutParams.f40955q);
            }
            eVar6 = eVar;
            layoutParams2 = layoutParams;
        } else {
            if (i13 != -1) {
                androidx.constraintlayout.core.widgets.e eVar8 = sparseArray.get(i13);
                if (eVar8 != null) {
                    d.a aVar = d.a.LEFT;
                    eVar.v0(aVar, eVar8, aVar, ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, i17);
                }
            } else if (i14 != -1 && (eVar2 = sparseArray.get(i14)) != null) {
                eVar.v0(d.a.LEFT, eVar2, d.a.RIGHT, ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, i17);
            }
            if (i15 != -1) {
                androidx.constraintlayout.core.widgets.e eVar9 = sparseArray.get(i15);
                if (eVar9 != null) {
                    eVar.v0(d.a.RIGHT, eVar9, d.a.LEFT, ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, i18);
                }
            } else if (i16 != -1 && (eVar3 = sparseArray.get(i16)) != null) {
                d.a aVar2 = d.a.RIGHT;
                eVar.v0(aVar2, eVar3, aVar2, ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, i18);
            }
            int i20 = layoutParams.f40939i;
            if (i20 != -1) {
                androidx.constraintlayout.core.widgets.e eVar10 = sparseArray.get(i20);
                if (eVar10 != null) {
                    d.a aVar3 = d.a.TOP;
                    eVar.v0(aVar3, eVar10, aVar3, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, layoutParams.f40969x);
                }
            } else {
                int i21 = layoutParams.f40941j;
                if (i21 != -1 && (eVar4 = sparseArray.get(i21)) != null) {
                    eVar.v0(d.a.TOP, eVar4, d.a.BOTTOM, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, layoutParams.f40969x);
                }
            }
            int i22 = layoutParams.f40943k;
            if (i22 != -1) {
                androidx.constraintlayout.core.widgets.e eVar11 = sparseArray.get(i22);
                if (eVar11 != null) {
                    eVar.v0(d.a.BOTTOM, eVar11, d.a.TOP, ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, layoutParams.f40971z);
                }
            } else {
                int i23 = layoutParams.f40945l;
                if (i23 != -1 && (eVar5 = sparseArray.get(i23)) != null) {
                    d.a aVar4 = d.a.BOTTOM;
                    eVar.v0(aVar4, eVar5, aVar4, ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, layoutParams.f40971z);
                }
            }
            int i24 = layoutParams.f40947m;
            if (i24 != -1) {
                layoutParams2 = layoutParams;
                Z(eVar, layoutParams2, sparseArray, i24, d.a.BASELINE);
            } else {
                layoutParams2 = layoutParams;
                int i25 = layoutParams2.f40949n;
                if (i25 != -1) {
                    Z(eVar, layoutParams2, sparseArray, i25, d.a.TOP);
                } else {
                    int i26 = layoutParams2.f40951o;
                    if (i26 != -1) {
                        Z(eVar, layoutParams2, sparseArray, i26, d.a.BOTTOM);
                        eVar6 = eVar;
                    }
                    if (f12 >= 0.0f) {
                        eVar6.B1(f12);
                    }
                    f10 = layoutParams2.H;
                    if (f10 >= 0.0f) {
                        eVar6.W1(f10);
                    }
                }
            }
            eVar6 = eVar;
            if (f12 >= 0.0f) {
            }
            f10 = layoutParams2.H;
            if (f10 >= 0.0f) {
            }
        }
        if (z10 && ((i10 = layoutParams2.X) != -1 || layoutParams2.Y != -1)) {
            eVar6.S1(i10, layoutParams2.Y);
        }
        if (layoutParams2.f40932e0) {
            eVar6.E1(e.b.FIXED);
            eVar6.d2(((ViewGroup.MarginLayoutParams) layoutParams2).width);
            if (((ViewGroup.MarginLayoutParams) layoutParams2).width == -2) {
                eVar6.E1(e.b.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) layoutParams2).width == -1) {
            if (layoutParams2.f40924a0) {
                eVar6.E1(e.b.MATCH_CONSTRAINT);
            } else {
                eVar6.E1(e.b.MATCH_PARENT);
            }
            eVar6.r(d.a.LEFT).f39966g = ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin;
            eVar6.r(d.a.RIGHT).f39966g = ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
        } else {
            eVar6.E1(e.b.MATCH_CONSTRAINT);
            eVar6.d2(0);
        }
        if (layoutParams2.f40934f0) {
            eVar6.Z1(e.b.FIXED);
            eVar6.z1(((ViewGroup.MarginLayoutParams) layoutParams2).height);
            if (((ViewGroup.MarginLayoutParams) layoutParams2).height == -2) {
                eVar6.Z1(e.b.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) layoutParams2).height == -1) {
            if (layoutParams2.f40926b0) {
                eVar6.Z1(e.b.MATCH_CONSTRAINT);
            } else {
                eVar6.Z1(e.b.MATCH_PARENT);
            }
            eVar6.r(d.a.TOP).f39966g = ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
            eVar6.r(d.a.BOTTOM).f39966g = ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
        } else {
            eVar6.Z1(e.b.MATCH_CONSTRAINT);
            eVar6.z1(0);
        }
        eVar6.o1(layoutParams2.I);
        eVar6.G1(layoutParams2.L);
        eVar6.b2(layoutParams2.M);
        eVar6.C1(layoutParams2.N);
        eVar6.X1(layoutParams2.O);
        eVar6.f2(layoutParams2.f40930d0);
        eVar6.F1(layoutParams2.P, layoutParams2.R, layoutParams2.T, layoutParams2.V);
        eVar6.a2(layoutParams2.Q, layoutParams2.S, layoutParams2.U, layoutParams2.W);
    }

    protected boolean k(int i10, int i11) {
        if (this.f40919y == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        ArrayList<c> arrayList = this.f40919y;
        int size3 = arrayList.size();
        boolean zA = false;
        int i12 = 0;
        while (i12 < size3) {
            int i13 = i12 + 1;
            c cVar = arrayList.get(i12);
            ArrayList arrayListM2 = this.f40897c.m2();
            int size4 = arrayListM2.size();
            for (int i14 = 0; i14 < size4; i14++) {
                View view = (View) ((androidx.constraintlayout.core.widgets.e) arrayListM2.get(i14)).w();
                zA |= cVar.a(size, size2, view.getId(), view, (LayoutParams) view.getLayoutParams());
            }
            i12 = i13;
        }
        return zA;
    }

    public void l(androidx.constraintlayout.core.f fVar) {
        this.f40915u = fVar;
        this.f40897c.F2(fVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        View viewA;
        androidx.constraintlayout.core.f fVar = this.f40915u;
        if (fVar != null) {
            fVar.M++;
        }
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            androidx.constraintlayout.core.widgets.e eVar = layoutParams.f40966v0;
            if ((childAt.getVisibility() != 8 || layoutParams.f40938h0 || layoutParams.f40940i0 || layoutParams.f40944k0 || zIsInEditMode) && !layoutParams.f40942j0) {
                int iO0 = eVar.o0();
                int iP0 = eVar.p0();
                int iM0 = eVar.m0() + iO0;
                int iD = eVar.D() + iP0;
                childAt.layout(iO0, iP0, iM0, iD);
                if ((childAt instanceof Placeholder) && (viewA = ((Placeholder) childAt).a()) != null) {
                    viewA.setVisibility(0);
                    viewA.layout(iO0, iP0, iM0, iD);
                }
            }
        }
        int size = this.f40896b.size();
        if (size > 0) {
            for (int i15 = 0; i15 < size; i15++) {
                this.f40896b.get(i15).L(this);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        long jNanoTime;
        if (this.f40915u != null) {
            jNanoTime = System.nanoTime();
            this.f40915u.P = getChildCount();
            this.f40915u.Q++;
        } else {
            jNanoTime = 0;
        }
        boolean zK = this.f40902h | k(i10, i11);
        this.f40902h = zK;
        if (!zK) {
            int childCount = getChildCount();
            int i12 = 0;
            while (true) {
                if (i12 >= childCount) {
                    break;
                }
                if (getChildAt(i12).isLayoutRequested()) {
                    this.f40902h = true;
                    break;
                }
                i12++;
            }
        }
        this.f40917w = i10;
        this.f40918x = i11;
        this.f40897c.Z2(H());
        if (this.f40902h) {
            this.f40902h = false;
            if (a0()) {
                this.f40897c.b3();
            }
        }
        this.f40897c.F2(this.f40915u);
        N(this.f40897c, this.f40903i, i10, i11);
        M(i10, i11, this.f40897c.m0(), this.f40897c.D(), this.f40897c.Q2(), this.f40897c.O2());
        androidx.constraintlayout.core.f fVar = this.f40915u;
        if (fVar != null) {
            fVar.O = (System.nanoTime() - jNanoTime) + fVar.O;
        }
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        androidx.constraintlayout.core.widgets.e eVarF = F(view);
        if ((view instanceof Guideline) && !(eVarF instanceof androidx.constraintlayout.core.widgets.h)) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            androidx.constraintlayout.core.widgets.h hVar = new androidx.constraintlayout.core.widgets.h();
            layoutParams.f40966v0 = hVar;
            layoutParams.f40938h0 = true;
            hVar.D2(layoutParams.Z);
        }
        if (view instanceof ConstraintHelper) {
            ConstraintHelper constraintHelper = (ConstraintHelper) view;
            constraintHelper.Q();
            ((LayoutParams) view.getLayoutParams()).f40940i0 = true;
            if (!this.f40896b.contains(constraintHelper)) {
                this.f40896b.add(constraintHelper);
            }
        }
        this.f40895a.put(view.getId(), view);
        this.f40902h = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f40895a.remove(view.getId());
        this.f40897c.p2(F(view));
        this.f40896b.remove(view);
        this.f40902h = true;
    }

    public Object q(int i10, Object obj) {
        if (i10 != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap<String, Integer> map = this.f40907m;
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return this.f40907m.get(str);
    }

    public int r() {
        return this.f40901g;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        J();
        super.requestLayout();
    }

    @Override // android.view.View
    public void setId(int i10) {
        this.f40895a.remove(getId());
        super.setId(i10);
        this.f40895a.put(getId(), this);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public int t() {
        return this.f40900f;
    }

    public int v() {
        return this.f40899e;
    }

    public int y() {
        return this.f40898d;
    }

    public int z() {
        return this.f40897c.I2();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    public ConstraintLayout(@o0 Context context, @q0 AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f40895a = new SparseArray<>();
        this.f40896b = new ArrayList<>(4);
        this.f40897c = new androidx.constraintlayout.core.widgets.f();
        this.f40898d = 0;
        this.f40899e = 0;
        this.f40900f = Integer.MAX_VALUE;
        this.f40901g = Integer.MAX_VALUE;
        this.f40902h = true;
        this.f40903i = 257;
        this.f40904j = null;
        this.f40905k = null;
        this.f40906l = -1;
        this.f40907m = new HashMap<>();
        this.f40908n = -1;
        this.f40909o = -1;
        this.f40910p = -1;
        this.f40911q = -1;
        this.f40912r = 0;
        this.f40913s = 0;
        this.f40914t = new SparseArray<>();
        this.f40916v = new b(this);
        this.f40917w = 0;
        this.f40918x = 0;
        G(attributeSet, 0, 0);
    }

    public ConstraintLayout(@o0 Context context, @q0 AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f40895a = new SparseArray<>();
        this.f40896b = new ArrayList<>(4);
        this.f40897c = new androidx.constraintlayout.core.widgets.f();
        this.f40898d = 0;
        this.f40899e = 0;
        this.f40900f = Integer.MAX_VALUE;
        this.f40901g = Integer.MAX_VALUE;
        this.f40902h = true;
        this.f40903i = 257;
        this.f40904j = null;
        this.f40905k = null;
        this.f40906l = -1;
        this.f40907m = new HashMap<>();
        this.f40908n = -1;
        this.f40909o = -1;
        this.f40910p = -1;
        this.f40911q = -1;
        this.f40912r = 0;
        this.f40913s = 0;
        this.f40914t = new SparseArray<>();
        this.f40916v = new b(this);
        this.f40917w = 0;
        this.f40918x = 0;
        G(attributeSet, i10, 0);
    }

    @TargetApi(21)
    public ConstraintLayout(@o0 Context context, @q0 AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f40895a = new SparseArray<>();
        this.f40896b = new ArrayList<>(4);
        this.f40897c = new androidx.constraintlayout.core.widgets.f();
        this.f40898d = 0;
        this.f40899e = 0;
        this.f40900f = Integer.MAX_VALUE;
        this.f40901g = Integer.MAX_VALUE;
        this.f40902h = true;
        this.f40903i = 257;
        this.f40904j = null;
        this.f40905k = null;
        this.f40906l = -1;
        this.f40907m = new HashMap<>();
        this.f40908n = -1;
        this.f40909o = -1;
        this.f40910p = -1;
        this.f40911q = -1;
        this.f40912r = 0;
        this.f40913s = 0;
        this.f40914t = new SparseArray<>();
        this.f40916v = new b(this);
        this.f40917w = 0;
        this.f40918x = 0;
        G(attributeSet, i10, i11);
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public static final int A0 = Integer.MIN_VALUE;
        public static final int B0 = 0;
        public static final int C0 = 1;
        public static final int D0 = 1;
        public static final int E0 = 2;
        public static final int F0 = 3;
        public static final int G0 = 4;
        public static final int H0 = 5;
        public static final int I0 = 6;
        public static final int J0 = 7;
        public static final int K0 = 8;
        public static final int L0 = 1;
        public static final int M0 = 0;
        public static final int N0 = 2;
        public static final int O0 = 0;
        public static final int P0 = 1;
        public static final int Q0 = 2;
        public static final int R0 = 0;
        public static final int S0 = 1;
        public static final int T0 = 2;
        public static final int U0 = 3;

        /* JADX INFO: renamed from: x0, reason: collision with root package name */
        public static final int f40920x0 = 0;

        /* JADX INFO: renamed from: y0, reason: collision with root package name */
        public static final int f40921y0 = 0;

        /* JADX INFO: renamed from: z0, reason: collision with root package name */
        public static final int f40922z0 = -1;
        public int A;
        public int B;
        public int C;
        public int D;
        boolean E;
        boolean F;
        public float G;
        public float H;
        public String I;
        float J;
        int K;
        public float L;
        public float M;
        public int N;
        public int O;
        public int P;
        public int Q;
        public int R;
        public int S;
        public int T;
        public int U;
        public float V;
        public float W;
        public int X;
        public int Y;
        public int Z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40923a;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public boolean f40924a0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f40925b;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public boolean f40926b0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f40927c;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public String f40928c0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f40929d;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        public int f40930d0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f40931e;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        boolean f40932e0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f40933f;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        boolean f40934f0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f40935g;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        boolean f40936g0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f40937h;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        boolean f40938h0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f40939i;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        boolean f40940i0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f40941j;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        boolean f40942j0;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f40943k;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        boolean f40944k0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f40945l;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        int f40946l0;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f40947m;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        int f40948m0;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f40949n;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        int f40950n0;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f40951o;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        int f40952o0;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f40953p;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        int f40954p0;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f40955q;

        /* JADX INFO: renamed from: q0, reason: collision with root package name */
        int f40956q0;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public float f40957r;

        /* JADX INFO: renamed from: r0, reason: collision with root package name */
        float f40958r0;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f40959s;

        /* JADX INFO: renamed from: s0, reason: collision with root package name */
        int f40960s0;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f40961t;

        /* JADX INFO: renamed from: t0, reason: collision with root package name */
        int f40962t0;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f40963u;

        /* JADX INFO: renamed from: u0, reason: collision with root package name */
        float f40964u0;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f40965v;

        /* JADX INFO: renamed from: v0, reason: collision with root package name */
        androidx.constraintlayout.core.widgets.e f40966v0;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f40967w;

        /* JADX INFO: renamed from: w0, reason: collision with root package name */
        public boolean f40968w0;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f40969x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f40970y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public int f40971z;

        private static class a {
            public static final int A = 26;
            public static final int B = 27;
            public static final int C = 28;
            public static final int D = 29;
            public static final int E = 30;
            public static final int F = 31;
            public static final int G = 32;
            public static final int H = 33;
            public static final int I = 34;
            public static final int J = 35;
            public static final int K = 36;
            public static final int L = 37;
            public static final int M = 38;
            public static final int N = 39;
            public static final int O = 40;
            public static final int P = 41;
            public static final int Q = 42;
            public static final int R = 43;
            public static final int S = 44;
            public static final int T = 45;
            public static final int U = 46;
            public static final int V = 47;
            public static final int W = 48;
            public static final int X = 49;
            public static final int Y = 50;
            public static final int Z = 51;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final int f40972a = 0;

            /* JADX INFO: renamed from: a0, reason: collision with root package name */
            public static final int f40973a0 = 52;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final int f40974b = 1;

            /* JADX INFO: renamed from: b0, reason: collision with root package name */
            public static final int f40975b0 = 53;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public static final int f40976c = 2;

            /* JADX INFO: renamed from: c0, reason: collision with root package name */
            public static final int f40977c0 = 54;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public static final int f40978d = 3;

            /* JADX INFO: renamed from: d0, reason: collision with root package name */
            public static final int f40979d0 = 55;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public static final int f40980e = 4;

            /* JADX INFO: renamed from: e0, reason: collision with root package name */
            public static final int f40981e0 = 64;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public static final int f40982f = 5;

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            public static final int f40983f0 = 65;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public static final int f40984g = 6;

            /* JADX INFO: renamed from: g0, reason: collision with root package name */
            public static final int f40985g0 = 66;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public static final int f40986h = 7;

            /* JADX INFO: renamed from: h0, reason: collision with root package name */
            public static final int f40987h0 = 67;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public static final int f40988i = 8;

            /* JADX INFO: renamed from: i0, reason: collision with root package name */
            public static final SparseIntArray f40989i0;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public static final int f40990j = 9;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public static final int f40991k = 10;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public static final int f40992l = 11;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            public static final int f40993m = 12;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            public static final int f40994n = 13;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            public static final int f40995o = 14;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            public static final int f40996p = 15;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            public static final int f40997q = 16;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            public static final int f40998r = 17;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            public static final int f40999s = 18;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            public static final int f41000t = 19;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            public static final int f41001u = 20;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            public static final int f41002v = 21;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            public static final int f41003w = 22;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            public static final int f41004x = 23;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            public static final int f41005y = 24;

            /* JADX INFO: renamed from: z, reason: collision with root package name */
            public static final int f41006z = 25;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                f40989i0 = sparseIntArray;
                sparseIntArray.append(h.c.C3, 64);
                sparseIntArray.append(h.c.f41665f3, 65);
                sparseIntArray.append(h.c.f41800o3, 8);
                sparseIntArray.append(h.c.f41815p3, 9);
                sparseIntArray.append(h.c.f41845r3, 10);
                sparseIntArray.append(h.c.f41860s3, 11);
                sparseIntArray.append(h.c.f41949y3, 12);
                sparseIntArray.append(h.c.f41935x3, 13);
                sparseIntArray.append(h.c.V2, 14);
                sparseIntArray.append(h.c.U2, 15);
                sparseIntArray.append(h.c.Q2, 16);
                sparseIntArray.append(h.c.S2, 52);
                sparseIntArray.append(h.c.R2, 53);
                sparseIntArray.append(h.c.W2, 2);
                sparseIntArray.append(h.c.Y2, 3);
                sparseIntArray.append(h.c.X2, 4);
                sparseIntArray.append(h.c.H3, 49);
                sparseIntArray.append(h.c.I3, 50);
                sparseIntArray.append(h.c.f41619c3, 5);
                sparseIntArray.append(h.c.f41634d3, 6);
                sparseIntArray.append(h.c.f41650e3, 7);
                sparseIntArray.append(h.c.L2, 67);
                sparseIntArray.append(h.c.I1, 1);
                sparseIntArray.append(h.c.f41875t3, 17);
                sparseIntArray.append(h.c.f41890u3, 18);
                sparseIntArray.append(h.c.f41604b3, 19);
                sparseIntArray.append(h.c.f41589a3, 20);
                sparseIntArray.append(h.c.M3, 21);
                sparseIntArray.append(h.c.P3, 22);
                sparseIntArray.append(h.c.N3, 23);
                sparseIntArray.append(h.c.K3, 24);
                sparseIntArray.append(h.c.O3, 25);
                sparseIntArray.append(h.c.L3, 26);
                sparseIntArray.append(h.c.J3, 55);
                sparseIntArray.append(h.c.Q3, 54);
                sparseIntArray.append(h.c.f41740k3, 29);
                sparseIntArray.append(h.c.f41963z3, 30);
                sparseIntArray.append(h.c.Z2, 44);
                sparseIntArray.append(h.c.f41770m3, 45);
                sparseIntArray.append(h.c.B3, 46);
                sparseIntArray.append(h.c.f41755l3, 47);
                sparseIntArray.append(h.c.A3, 48);
                sparseIntArray.append(h.c.O2, 27);
                sparseIntArray.append(h.c.N2, 28);
                sparseIntArray.append(h.c.D3, 31);
                sparseIntArray.append(h.c.f41680g3, 32);
                sparseIntArray.append(h.c.F3, 33);
                sparseIntArray.append(h.c.E3, 34);
                sparseIntArray.append(h.c.G3, 35);
                sparseIntArray.append(h.c.f41710i3, 36);
                sparseIntArray.append(h.c.f41695h3, 37);
                sparseIntArray.append(h.c.f41725j3, 38);
                sparseIntArray.append(h.c.f41785n3, 39);
                sparseIntArray.append(h.c.f41920w3, 40);
                sparseIntArray.append(h.c.f41830q3, 41);
                sparseIntArray.append(h.c.T2, 42);
                sparseIntArray.append(h.c.P2, 43);
                sparseIntArray.append(h.c.f41905v3, 51);
                sparseIntArray.append(h.c.S3, 66);
            }

            private a() {
            }
        }

        @SuppressLint({"ClassVerificationFailure"})
        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f40923a = -1;
            this.f40925b = -1;
            this.f40927c = -1.0f;
            this.f40929d = true;
            this.f40931e = -1;
            this.f40933f = -1;
            this.f40935g = -1;
            this.f40937h = -1;
            this.f40939i = -1;
            this.f40941j = -1;
            this.f40943k = -1;
            this.f40945l = -1;
            this.f40947m = -1;
            this.f40949n = -1;
            this.f40951o = -1;
            this.f40953p = -1;
            this.f40955q = 0;
            this.f40957r = 0.0f;
            this.f40959s = -1;
            this.f40961t = -1;
            this.f40963u = -1;
            this.f40965v = -1;
            this.f40967w = Integer.MIN_VALUE;
            this.f40969x = Integer.MIN_VALUE;
            this.f40970y = Integer.MIN_VALUE;
            this.f40971z = Integer.MIN_VALUE;
            this.A = Integer.MIN_VALUE;
            this.B = Integer.MIN_VALUE;
            this.C = Integer.MIN_VALUE;
            this.D = 0;
            this.E = true;
            this.F = true;
            this.G = 0.5f;
            this.H = 0.5f;
            this.I = null;
            this.J = 0.0f;
            this.K = 1;
            this.L = -1.0f;
            this.M = -1.0f;
            this.N = 0;
            this.O = 0;
            this.P = 0;
            this.Q = 0;
            this.R = 0;
            this.S = 0;
            this.T = 0;
            this.U = 0;
            this.V = 1.0f;
            this.W = 1.0f;
            this.X = -1;
            this.Y = -1;
            this.Z = -1;
            this.f40924a0 = false;
            this.f40926b0 = false;
            this.f40928c0 = null;
            this.f40930d0 = 0;
            this.f40932e0 = true;
            this.f40934f0 = true;
            this.f40936g0 = false;
            this.f40938h0 = false;
            this.f40940i0 = false;
            this.f40942j0 = false;
            this.f40944k0 = false;
            this.f40946l0 = -1;
            this.f40948m0 = -1;
            this.f40950n0 = -1;
            this.f40952o0 = -1;
            this.f40954p0 = Integer.MIN_VALUE;
            this.f40956q0 = Integer.MIN_VALUE;
            this.f40958r0 = 0.5f;
            this.f40966v0 = new androidx.constraintlayout.core.widgets.e();
            this.f40968w0 = false;
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
                ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
                ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
                ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
                setMarginStart(marginLayoutParams.getMarginStart());
                setMarginEnd(marginLayoutParams.getMarginEnd());
            }
            if (layoutParams instanceof LayoutParams) {
                LayoutParams layoutParams2 = (LayoutParams) layoutParams;
                this.f40923a = layoutParams2.f40923a;
                this.f40925b = layoutParams2.f40925b;
                this.f40927c = layoutParams2.f40927c;
                this.f40929d = layoutParams2.f40929d;
                this.f40931e = layoutParams2.f40931e;
                this.f40933f = layoutParams2.f40933f;
                this.f40935g = layoutParams2.f40935g;
                this.f40937h = layoutParams2.f40937h;
                this.f40939i = layoutParams2.f40939i;
                this.f40941j = layoutParams2.f40941j;
                this.f40943k = layoutParams2.f40943k;
                this.f40945l = layoutParams2.f40945l;
                this.f40947m = layoutParams2.f40947m;
                this.f40949n = layoutParams2.f40949n;
                this.f40951o = layoutParams2.f40951o;
                this.f40953p = layoutParams2.f40953p;
                this.f40955q = layoutParams2.f40955q;
                this.f40957r = layoutParams2.f40957r;
                this.f40959s = layoutParams2.f40959s;
                this.f40961t = layoutParams2.f40961t;
                this.f40963u = layoutParams2.f40963u;
                this.f40965v = layoutParams2.f40965v;
                this.f40967w = layoutParams2.f40967w;
                this.f40969x = layoutParams2.f40969x;
                this.f40970y = layoutParams2.f40970y;
                this.f40971z = layoutParams2.f40971z;
                this.A = layoutParams2.A;
                this.B = layoutParams2.B;
                this.C = layoutParams2.C;
                this.D = layoutParams2.D;
                this.G = layoutParams2.G;
                this.H = layoutParams2.H;
                this.I = layoutParams2.I;
                this.J = layoutParams2.J;
                this.K = layoutParams2.K;
                this.L = layoutParams2.L;
                this.M = layoutParams2.M;
                this.N = layoutParams2.N;
                this.O = layoutParams2.O;
                this.f40924a0 = layoutParams2.f40924a0;
                this.f40926b0 = layoutParams2.f40926b0;
                this.P = layoutParams2.P;
                this.Q = layoutParams2.Q;
                this.R = layoutParams2.R;
                this.T = layoutParams2.T;
                this.S = layoutParams2.S;
                this.U = layoutParams2.U;
                this.V = layoutParams2.V;
                this.W = layoutParams2.W;
                this.X = layoutParams2.X;
                this.Y = layoutParams2.Y;
                this.Z = layoutParams2.Z;
                this.f40932e0 = layoutParams2.f40932e0;
                this.f40934f0 = layoutParams2.f40934f0;
                this.f40936g0 = layoutParams2.f40936g0;
                this.f40938h0 = layoutParams2.f40938h0;
                this.f40946l0 = layoutParams2.f40946l0;
                this.f40948m0 = layoutParams2.f40948m0;
                this.f40950n0 = layoutParams2.f40950n0;
                this.f40952o0 = layoutParams2.f40952o0;
                this.f40954p0 = layoutParams2.f40954p0;
                this.f40956q0 = layoutParams2.f40956q0;
                this.f40958r0 = layoutParams2.f40958r0;
                this.f40928c0 = layoutParams2.f40928c0;
                this.f40930d0 = layoutParams2.f40930d0;
                this.f40966v0 = layoutParams2.f40966v0;
                this.E = layoutParams2.E;
                this.F = layoutParams2.F;
            }
        }

        public String a() {
            return this.f40928c0;
        }

        public androidx.constraintlayout.core.widgets.e b() {
            return this.f40966v0;
        }

        public void c() {
            androidx.constraintlayout.core.widgets.e eVar = this.f40966v0;
            if (eVar != null) {
                eVar.R0();
            }
        }

        public void d(String str) {
            this.f40966v0.k1(str);
        }

        public void e() {
            this.f40938h0 = false;
            this.f40932e0 = true;
            this.f40934f0 = true;
            int i10 = ((ViewGroup.MarginLayoutParams) this).width;
            if (i10 == -2 && this.f40924a0) {
                this.f40932e0 = false;
                if (this.P == 0) {
                    this.P = 1;
                }
            }
            int i11 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i11 == -2 && this.f40926b0) {
                this.f40934f0 = false;
                if (this.Q == 0) {
                    this.Q = 1;
                }
            }
            if (i10 == 0 || i10 == -1) {
                this.f40932e0 = false;
                if (i10 == 0 && this.P == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.f40924a0 = true;
                }
            }
            if (i11 == 0 || i11 == -1) {
                this.f40934f0 = false;
                if (i11 == 0 && this.Q == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.f40926b0 = true;
                }
            }
            if (this.f40927c == -1.0f && this.f40923a == -1 && this.f40925b == -1) {
                return;
            }
            this.f40938h0 = true;
            this.f40932e0 = true;
            this.f40934f0 = true;
            if (!(this.f40966v0 instanceof androidx.constraintlayout.core.widgets.h)) {
                this.f40966v0 = new androidx.constraintlayout.core.widgets.h();
            }
            ((androidx.constraintlayout.core.widgets.h) this.f40966v0).D2(this.Z);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x004a  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0051  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0058  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x005e  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0064  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x007a  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0082  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void resolveLayoutDirection(int i10) {
            int i11;
            int i12;
            int i13;
            int i14;
            int i15 = ((ViewGroup.MarginLayoutParams) this).leftMargin;
            int i16 = ((ViewGroup.MarginLayoutParams) this).rightMargin;
            super.resolveLayoutDirection(i10);
            boolean z10 = false;
            boolean z11 = 1 == getLayoutDirection();
            this.f40950n0 = -1;
            this.f40952o0 = -1;
            this.f40946l0 = -1;
            this.f40948m0 = -1;
            this.f40954p0 = this.f40967w;
            this.f40956q0 = this.f40970y;
            float f10 = this.G;
            this.f40958r0 = f10;
            int i17 = this.f40923a;
            this.f40960s0 = i17;
            int i18 = this.f40925b;
            this.f40962t0 = i18;
            float f11 = this.f40927c;
            this.f40964u0 = f11;
            if (z11) {
                int i19 = this.f40959s;
                if (i19 != -1) {
                    this.f40950n0 = i19;
                } else {
                    int i20 = this.f40961t;
                    if (i20 != -1) {
                        this.f40952o0 = i20;
                    }
                    i11 = this.f40963u;
                    if (i11 != -1) {
                        this.f40948m0 = i11;
                        z10 = true;
                    }
                    i12 = this.f40965v;
                    if (i12 != -1) {
                        this.f40946l0 = i12;
                        z10 = true;
                    }
                    i13 = this.A;
                    if (i13 != Integer.MIN_VALUE) {
                        this.f40956q0 = i13;
                    }
                    i14 = this.B;
                    if (i14 != Integer.MIN_VALUE) {
                        this.f40954p0 = i14;
                    }
                    if (z10) {
                        this.f40958r0 = 1.0f - f10;
                    }
                    if (this.f40938h0 && this.Z == 1 && this.f40929d) {
                        if (f11 == -1.0f) {
                            this.f40964u0 = 1.0f - f11;
                            this.f40960s0 = -1;
                            this.f40962t0 = -1;
                        } else if (i17 != -1) {
                            this.f40962t0 = i17;
                            this.f40960s0 = -1;
                            this.f40964u0 = -1.0f;
                        } else if (i18 != -1) {
                            this.f40960s0 = i18;
                            this.f40962t0 = -1;
                            this.f40964u0 = -1.0f;
                        }
                    }
                }
                z10 = true;
                i11 = this.f40963u;
                if (i11 != -1) {
                }
                i12 = this.f40965v;
                if (i12 != -1) {
                }
                i13 = this.A;
                if (i13 != Integer.MIN_VALUE) {
                }
                i14 = this.B;
                if (i14 != Integer.MIN_VALUE) {
                }
                if (z10) {
                }
                if (this.f40938h0) {
                    if (f11 == -1.0f) {
                    }
                }
            } else {
                int i21 = this.f40959s;
                if (i21 != -1) {
                    this.f40948m0 = i21;
                }
                int i22 = this.f40961t;
                if (i22 != -1) {
                    this.f40946l0 = i22;
                }
                int i23 = this.f40963u;
                if (i23 != -1) {
                    this.f40950n0 = i23;
                }
                int i24 = this.f40965v;
                if (i24 != -1) {
                    this.f40952o0 = i24;
                }
                int i25 = this.A;
                if (i25 != Integer.MIN_VALUE) {
                    this.f40954p0 = i25;
                }
                int i26 = this.B;
                if (i26 != Integer.MIN_VALUE) {
                    this.f40956q0 = i26;
                }
            }
            if (this.f40963u == -1 && this.f40965v == -1 && this.f40961t == -1 && this.f40959s == -1) {
                int i27 = this.f40935g;
                if (i27 != -1) {
                    this.f40950n0 = i27;
                    if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i16 > 0) {
                        ((ViewGroup.MarginLayoutParams) this).rightMargin = i16;
                    }
                } else {
                    int i28 = this.f40937h;
                    if (i28 != -1) {
                        this.f40952o0 = i28;
                        if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i16 > 0) {
                            ((ViewGroup.MarginLayoutParams) this).rightMargin = i16;
                        }
                    }
                }
                int i29 = this.f40931e;
                if (i29 != -1) {
                    this.f40946l0 = i29;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i15 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i15;
                    return;
                }
                int i30 = this.f40933f;
                if (i30 != -1) {
                    this.f40948m0 = i30;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i15 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i15;
                }
            }
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f40923a = -1;
            this.f40925b = -1;
            this.f40927c = -1.0f;
            this.f40929d = true;
            this.f40931e = -1;
            this.f40933f = -1;
            this.f40935g = -1;
            this.f40937h = -1;
            this.f40939i = -1;
            this.f40941j = -1;
            this.f40943k = -1;
            this.f40945l = -1;
            this.f40947m = -1;
            this.f40949n = -1;
            this.f40951o = -1;
            this.f40953p = -1;
            this.f40955q = 0;
            this.f40957r = 0.0f;
            this.f40959s = -1;
            this.f40961t = -1;
            this.f40963u = -1;
            this.f40965v = -1;
            this.f40967w = Integer.MIN_VALUE;
            this.f40969x = Integer.MIN_VALUE;
            this.f40970y = Integer.MIN_VALUE;
            this.f40971z = Integer.MIN_VALUE;
            this.A = Integer.MIN_VALUE;
            this.B = Integer.MIN_VALUE;
            this.C = Integer.MIN_VALUE;
            this.D = 0;
            this.E = true;
            this.F = true;
            this.G = 0.5f;
            this.H = 0.5f;
            this.I = null;
            this.J = 0.0f;
            this.K = 1;
            this.L = -1.0f;
            this.M = -1.0f;
            this.N = 0;
            this.O = 0;
            this.P = 0;
            this.Q = 0;
            this.R = 0;
            this.S = 0;
            this.T = 0;
            this.U = 0;
            this.V = 1.0f;
            this.W = 1.0f;
            this.X = -1;
            this.Y = -1;
            this.Z = -1;
            this.f40924a0 = false;
            this.f40926b0 = false;
            this.f40928c0 = null;
            this.f40930d0 = 0;
            this.f40932e0 = true;
            this.f40934f0 = true;
            this.f40936g0 = false;
            this.f40938h0 = false;
            this.f40940i0 = false;
            this.f40942j0 = false;
            this.f40944k0 = false;
            this.f40946l0 = -1;
            this.f40948m0 = -1;
            this.f40950n0 = -1;
            this.f40952o0 = -1;
            this.f40954p0 = Integer.MIN_VALUE;
            this.f40956q0 = Integer.MIN_VALUE;
            this.f40958r0 = 0.5f;
            this.f40966v0 = new androidx.constraintlayout.core.widgets.e();
            this.f40968w0 = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.c.H1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                int i11 = a.f40989i0.get(index);
                switch (i11) {
                    case 1:
                        this.Z = typedArrayObtainStyledAttributes.getInt(index, this.Z);
                        break;
                    case 2:
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f40953p);
                        this.f40953p = resourceId;
                        if (resourceId == -1) {
                            this.f40953p = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 3:
                        this.f40955q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f40955q);
                        break;
                    case 4:
                        float f10 = typedArrayObtainStyledAttributes.getFloat(index, this.f40957r) % 360.0f;
                        this.f40957r = f10;
                        if (f10 < 0.0f) {
                            this.f40957r = (360.0f - f10) % 360.0f;
                        }
                        break;
                    case 5:
                        this.f40923a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f40923a);
                        break;
                    case 6:
                        this.f40925b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f40925b);
                        break;
                    case 7:
                        this.f40927c = typedArrayObtainStyledAttributes.getFloat(index, this.f40927c);
                        break;
                    case 8:
                        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, this.f40931e);
                        this.f40931e = resourceId2;
                        if (resourceId2 == -1) {
                            this.f40931e = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 9:
                        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, this.f40933f);
                        this.f40933f = resourceId3;
                        if (resourceId3 == -1) {
                            this.f40933f = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 10:
                        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, this.f40935g);
                        this.f40935g = resourceId4;
                        if (resourceId4 == -1) {
                            this.f40935g = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 11:
                        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, this.f40937h);
                        this.f40937h = resourceId5;
                        if (resourceId5 == -1) {
                            this.f40937h = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 12:
                        int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, this.f40939i);
                        this.f40939i = resourceId6;
                        if (resourceId6 == -1) {
                            this.f40939i = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 13:
                        int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, this.f40941j);
                        this.f40941j = resourceId7;
                        if (resourceId7 == -1) {
                            this.f40941j = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 14:
                        int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, this.f40943k);
                        this.f40943k = resourceId8;
                        if (resourceId8 == -1) {
                            this.f40943k = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 15:
                        int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, this.f40945l);
                        this.f40945l = resourceId9;
                        if (resourceId9 == -1) {
                            this.f40945l = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 16:
                        int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, this.f40947m);
                        this.f40947m = resourceId10;
                        if (resourceId10 == -1) {
                            this.f40947m = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 17:
                        int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, this.f40959s);
                        this.f40959s = resourceId11;
                        if (resourceId11 == -1) {
                            this.f40959s = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 18:
                        int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, this.f40961t);
                        this.f40961t = resourceId12;
                        if (resourceId12 == -1) {
                            this.f40961t = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 19:
                        int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, this.f40963u);
                        this.f40963u = resourceId13;
                        if (resourceId13 == -1) {
                            this.f40963u = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 20:
                        int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, this.f40965v);
                        this.f40965v = resourceId14;
                        if (resourceId14 == -1) {
                            this.f40965v = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 21:
                        this.f40967w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f40967w);
                        break;
                    case 22:
                        this.f40969x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f40969x);
                        break;
                    case 23:
                        this.f40970y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f40970y);
                        break;
                    case 24:
                        this.f40971z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f40971z);
                        break;
                    case 25:
                        this.A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.A);
                        break;
                    case 26:
                        this.B = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.B);
                        break;
                    case 27:
                        this.f40924a0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f40924a0);
                        break;
                    case 28:
                        this.f40926b0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f40926b0);
                        break;
                    case 29:
                        this.G = typedArrayObtainStyledAttributes.getFloat(index, this.G);
                        break;
                    case 30:
                        this.H = typedArrayObtainStyledAttributes.getFloat(index, this.H);
                        break;
                    case 31:
                        this.P = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 32:
                        this.Q = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 33:
                        try {
                            this.R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.R);
                        } catch (Exception unused) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.R) == -2) {
                                this.R = -2;
                            }
                        }
                        break;
                    case 34:
                        try {
                            this.T = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.T);
                        } catch (Exception unused2) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.T) == -2) {
                                this.T = -2;
                            }
                        }
                        break;
                    case 35:
                        this.V = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.V));
                        this.P = 2;
                        break;
                    case 36:
                        try {
                            this.S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.S);
                        } catch (Exception unused3) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.S) == -2) {
                                this.S = -2;
                            }
                        }
                        break;
                    case 37:
                        try {
                            this.U = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.U);
                        } catch (Exception unused4) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.U) == -2) {
                                this.U = -2;
                            }
                        }
                        break;
                    case 38:
                        this.W = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.W));
                        this.Q = 2;
                        break;
                    default:
                        switch (i11) {
                            case 44:
                                e.F0(this, typedArrayObtainStyledAttributes.getString(index));
                                break;
                            case 45:
                                this.L = typedArrayObtainStyledAttributes.getFloat(index, this.L);
                                break;
                            case 46:
                                this.M = typedArrayObtainStyledAttributes.getFloat(index, this.M);
                                break;
                            case 47:
                                this.N = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 48:
                                this.O = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 49:
                                this.X = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.X);
                                break;
                            case 50:
                                this.Y = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.Y);
                                break;
                            case 51:
                                this.f40928c0 = typedArrayObtainStyledAttributes.getString(index);
                                break;
                            case 52:
                                int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(index, this.f40949n);
                                this.f40949n = resourceId15;
                                if (resourceId15 == -1) {
                                    this.f40949n = typedArrayObtainStyledAttributes.getInt(index, -1);
                                }
                                break;
                            case 53:
                                int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(index, this.f40951o);
                                this.f40951o = resourceId16;
                                if (resourceId16 == -1) {
                                    this.f40951o = typedArrayObtainStyledAttributes.getInt(index, -1);
                                }
                                break;
                            case 54:
                                this.D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.D);
                                break;
                            case 55:
                                this.C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.C);
                                break;
                            default:
                                switch (i11) {
                                    case 64:
                                        e.D0(this, typedArrayObtainStyledAttributes, index, 0);
                                        this.E = true;
                                        break;
                                    case 65:
                                        e.D0(this, typedArrayObtainStyledAttributes, index, 1);
                                        this.F = true;
                                        break;
                                    case 66:
                                        this.f40930d0 = typedArrayObtainStyledAttributes.getInt(index, this.f40930d0);
                                        break;
                                    case 67:
                                        this.f40929d = typedArrayObtainStyledAttributes.getBoolean(index, this.f40929d);
                                        break;
                                }
                                break;
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            e();
        }

        public LayoutParams(int i10, int i11) {
            super(i10, i11);
            this.f40923a = -1;
            this.f40925b = -1;
            this.f40927c = -1.0f;
            this.f40929d = true;
            this.f40931e = -1;
            this.f40933f = -1;
            this.f40935g = -1;
            this.f40937h = -1;
            this.f40939i = -1;
            this.f40941j = -1;
            this.f40943k = -1;
            this.f40945l = -1;
            this.f40947m = -1;
            this.f40949n = -1;
            this.f40951o = -1;
            this.f40953p = -1;
            this.f40955q = 0;
            this.f40957r = 0.0f;
            this.f40959s = -1;
            this.f40961t = -1;
            this.f40963u = -1;
            this.f40965v = -1;
            this.f40967w = Integer.MIN_VALUE;
            this.f40969x = Integer.MIN_VALUE;
            this.f40970y = Integer.MIN_VALUE;
            this.f40971z = Integer.MIN_VALUE;
            this.A = Integer.MIN_VALUE;
            this.B = Integer.MIN_VALUE;
            this.C = Integer.MIN_VALUE;
            this.D = 0;
            this.E = true;
            this.F = true;
            this.G = 0.5f;
            this.H = 0.5f;
            this.I = null;
            this.J = 0.0f;
            this.K = 1;
            this.L = -1.0f;
            this.M = -1.0f;
            this.N = 0;
            this.O = 0;
            this.P = 0;
            this.Q = 0;
            this.R = 0;
            this.S = 0;
            this.T = 0;
            this.U = 0;
            this.V = 1.0f;
            this.W = 1.0f;
            this.X = -1;
            this.Y = -1;
            this.Z = -1;
            this.f40924a0 = false;
            this.f40926b0 = false;
            this.f40928c0 = null;
            this.f40930d0 = 0;
            this.f40932e0 = true;
            this.f40934f0 = true;
            this.f40936g0 = false;
            this.f40938h0 = false;
            this.f40940i0 = false;
            this.f40942j0 = false;
            this.f40944k0 = false;
            this.f40946l0 = -1;
            this.f40948m0 = -1;
            this.f40950n0 = -1;
            this.f40952o0 = -1;
            this.f40954p0 = Integer.MIN_VALUE;
            this.f40956q0 = Integer.MIN_VALUE;
            this.f40958r0 = 0.5f;
            this.f40966v0 = new androidx.constraintlayout.core.widgets.e();
            this.f40968w0 = false;
        }
    }
}