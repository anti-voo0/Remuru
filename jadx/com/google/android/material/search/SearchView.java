package com.google.android.material.search;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.c1;
import androidx.annotation.g1;
import androidx.annotation.h1;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.u0;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.d1;
import androidx.core.view.o3;
import androidx.core.view.y1;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.TouchObserverFrameLayout;
import com.google.android.material.internal.g0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public class SearchView extends FrameLayout implements CoordinatorLayout.b, com.google.android.material.motion.b {
    private static final long I = 100;
    private static final int L = a.n.Ph;

    @androidx.annotation.l
    private final int A;
    private boolean B;
    private boolean C;
    private final boolean D;
    private final boolean E;

    @o0
    private d F;
    private Map<View, Integer> G;
    private final ViewTreeObserver.OnTouchModeChangeListener H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final View f80302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ClippableRoundedCornerLayout f80303b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final View f80304c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final View f80305d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final FrameLayout f80306e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final FrameLayout f80307f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final MaterialToolbar f80308g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Toolbar f80309h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final TextView f80310i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final TextView f80311j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final LinearLayout f80312k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final EditText f80313l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final ImageButton f80314m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final View f80315n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final TouchObserverFrameLayout f80316o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f80317p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final f0 f80318q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @o0
    private final com.google.android.material.motion.c f80319r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f80320s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final n5.a f80321t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Set<c> f80322u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @q0
    private SearchBar f80323v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f80324w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f80325x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f80326y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f80327z;

    public static class Behavior extends CoordinatorLayout.Behavior<SearchView> {
        public Behavior() {
        }

        public boolean N(@o0 CoordinatorLayout coordinatorLayout, @o0 SearchView searchView, @o0 View view) {
            if (searchView.U() || !(view instanceof SearchBar)) {
                return false;
            }
            searchView.K0((SearchBar) view);
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public /* bridge */ /* synthetic */ boolean p(@o0 CoordinatorLayout coordinatorLayout, @o0 View view, @o0 View view2) {
            N(coordinatorLayout, (SearchView) view, view2);
            return false;
        }

        public Behavior(@o0 Context context, @q0 AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f80328c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f80329d;

        class a implements Parcelable.ClassLoaderCreator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        public SavedState(Parcel parcel) {
            this(parcel, null);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.f80328c);
            parcel.writeInt(this.f80329d);
        }

        public SavedState(Parcel parcel, @q0 ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f80328c = parcel.readString();
            this.f80329d = parcel.readInt();
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    class a implements ViewTreeObserver.OnTouchModeChangeListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
        public void onTouchModeChanged(boolean z10) {
            EditText editText;
            if (z10 || !SearchView.this.hasWindowFocus() || !SearchView.this.V() || (editText = SearchView.this.f80313l) == null || editText.isFocused()) {
                return;
            }
            final EditText editText2 = SearchView.this.f80313l;
            Objects.requireNonNull(editText2);
            editText2.post(new Runnable() { // from class: com.google.android.material.search.y
                @Override // java.lang.Runnable
                public final void run() {
                    editText2.requestFocus();
                }
            });
        }
    }

    class b implements TextWatcher {
        b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            SearchView.this.f80314m.setVisibility(charSequence.length() > 0 ? 0 : 8);
        }
    }

    public interface c {
        void a(@o0 SearchView searchView, @o0 d dVar, @o0 d dVar2);
    }

    public enum d {
        HIDING,
        HIDDEN,
        SHOWING,
        SHOWN
    }

    public SearchView(@o0 Context context) {
        this(context, null);
    }

    private void A0() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f80309h.getLayoutParams();
        layoutParams.gravity = 8388611;
        this.f80309h.setLayoutParams(layoutParams);
        this.f80309h.setVisibility(4);
    }

    private void B0(@h1 int i10, String str, String str2) {
        if (i10 != -1) {
            this.f80313l.setTextAppearance(i10);
        }
        this.f80313l.setText(str);
        this.f80313l.setHint(str2);
        this.f80313l.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.google.android.material.search.q
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                SearchView.n(this.f80433a, view, z10);
            }
        });
    }

    private void C0(int i10) {
        if (i10 != -1) {
            u(LayoutInflater.from(getContext()).inflate(i10, (ViewGroup) this.f80306e, false));
        }
    }

    private void D0() {
        H0();
        y0();
        G0();
    }

    private float E() {
        SearchBar searchBar = this.f80323v;
        return searchBar != null ? searchBar.D1() : getResources().getDimension(a.f.f105497ub);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void E0() {
        this.f80303b.setOnTouchListener(new x());
    }

    private void F0(@u0 int i10) {
        if (this.f80305d.getLayoutParams().height != i10) {
            this.f80305d.getLayoutParams().height = i10;
            this.f80305d.requestLayout();
        }
    }

    private void G0() {
        F0(J());
        y1.l2(this.f80305d, new d1() { // from class: com.google.android.material.search.u
            @Override // androidx.core.view.d1
            public final o3 onApplyWindowInsets(View view, o3 o3Var) {
                SearchView.k(this.f80439a, view, o3Var);
                return o3Var;
            }
        });
    }

    private void H0() {
        com.google.android.material.internal.g0.h(this.f80308g, new g0.e() { // from class: com.google.android.material.search.t
            @Override // com.google.android.material.internal.g0.e
            public final o3 a(View view, o3 o3Var, g0.f fVar) {
                SearchView.j(this.f80438a, view, o3Var, fVar);
                return o3Var;
            }
        });
    }

    @u0
    private int J() {
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    @SuppressLint({"InlinedApi"})
    private void M0(ViewGroup viewGroup, boolean z10) {
        for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if (childAt != this) {
                if (childAt.findViewById(this.f80303b.getId()) != null) {
                    M0((ViewGroup) childAt, z10);
                } else if (z10) {
                    this.G.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                    childAt.setImportantForAccessibility(4);
                } else {
                    Map<View, Integer> map = this.G;
                    if (map != null && map.containsKey(childAt)) {
                        childAt.setImportantForAccessibility(this.G.get(childAt).intValue());
                    }
                }
            }
        }
    }

    private void N0(@o0 d dVar) {
        if (this.f80323v == null || !this.f80320s) {
            return;
        }
        if (dVar.equals(d.SHOWN)) {
            this.f80319r.c();
        } else if (dVar.equals(d.HIDDEN)) {
            this.f80319r.f();
        }
    }

    private void O0(@o0 d dVar) {
        if (dVar == d.SHOWN) {
            i0(true);
        } else if (dVar == d.HIDDEN) {
            i0(false);
        }
    }

    private void P0() {
        MaterialToolbar materialToolbar = this.f80308g;
        if (materialToolbar == null || (androidx.core.graphics.drawable.c.q(materialToolbar.N()) instanceof androidx.appcompat.graphics.drawable.e)) {
            return;
        }
        int iB = B();
        if (this.f80323v == null) {
            this.f80308g.K0(iB);
            return;
        }
        Drawable drawableMutate = e.a.b(getContext(), iB).mutate();
        if (this.f80308g.m1() != null) {
            drawableMutate.setTint(this.f80308g.m1().intValue());
        }
        drawableMutate.setLayoutDirection(getLayoutDirection());
        this.f80308g.L0(new com.google.android.material.internal.i(this.f80323v.N(), drawableMutate));
        Q0();
    }

    private void Q0() {
        ImageButton imageButtonE = com.google.android.material.internal.d0.e(this.f80308g);
        if (imageButtonE == null) {
            return;
        }
        int i10 = this.f80303b.getVisibility() == 0 ? 1 : 0;
        Drawable drawableQ = androidx.core.graphics.drawable.c.q(imageButtonE.getDrawable());
        if (drawableQ instanceof androidx.appcompat.graphics.drawable.e) {
            ((androidx.appcompat.graphics.drawable.e) drawableQ).s(i10);
        }
        if (drawableQ instanceof com.google.android.material.internal.i) {
            ((com.google.android.material.internal.i) drawableQ).a(i10);
        }
    }

    private boolean R() {
        return this.F.equals(d.HIDDEN) || this.F.equals(d.HIDING);
    }

    private boolean T(@o0 Toolbar toolbar) {
        return androidx.core.graphics.drawable.c.q(toolbar.N()) instanceof androidx.appcompat.graphics.drawable.e;
    }

    private static /* synthetic */ boolean X(View view, MotionEvent motionEvent) {
        return true;
    }

    public static /* synthetic */ void i(SearchView searchView, View view) {
        searchView.x();
        searchView.c0();
    }

    public static /* synthetic */ o3 j(SearchView searchView, View view, o3 o3Var, g0.f fVar) {
        boolean zS = com.google.android.material.internal.g0.s(searchView.f80308g);
        int i10 = zS ? fVar.f79630c : fVar.f79628a;
        int i11 = zS ? fVar.f79628a : fVar.f79630c;
        androidx.core.graphics.m mVarF = o3Var.f(647);
        searchView.f80308g.setPadding(i10 + mVarF.f43020a, fVar.f79629b, i11 + mVarF.f43022c, fVar.f79631d);
        return o3Var;
    }

    public static /* synthetic */ o3 k(SearchView searchView, View view, o3 o3Var) {
        searchView.getClass();
        int i10 = o3Var.f(647).f43021b;
        searchView.F0(i10);
        if (!searchView.C) {
            searchView.m0(i10 > 0);
        }
        return o3Var;
    }

    private void m0(boolean z10) {
        this.f80305d.setVisibility(z10 ? 0 : 8);
    }

    public static /* synthetic */ void n(SearchView searchView, View view, boolean z10) {
        if (z10) {
            searchView.getClass();
        } else {
            com.google.android.material.internal.g0.r(view, searchView.B);
        }
    }

    public static /* synthetic */ void o(SearchView searchView) {
        searchView.f80313l.clearFocus();
        com.google.android.material.internal.g0.r(searchView.f80313l, searchView.B);
    }

    public static /* synthetic */ void p(SearchView searchView) {
        if (searchView.f80313l.requestFocus()) {
            searchView.f80313l.sendAccessibilityEvent(8);
        }
    }

    public static /* synthetic */ boolean q(SearchView searchView, View view, MotionEvent motionEvent) {
        if (!searchView.O()) {
            return false;
        }
        searchView.f80313l.clearFocus();
        return false;
    }

    public static /* synthetic */ boolean r(View view, MotionEvent motionEvent) {
        return true;
    }

    private void r0(@o0 d dVar, boolean z10) {
        if (this.F.equals(dVar)) {
            return;
        }
        if (z10) {
            O0(dVar);
        }
        d dVar2 = this.F;
        this.F = dVar;
        Iterator it = new LinkedHashSet(this.f80322u).iterator();
        while (it.hasNext()) {
            ((c) it.next()).a(this, dVar2, dVar);
        }
        N0(dVar);
        SearchBar searchBar = this.f80323v;
        if (searchBar == null || dVar != d.HIDDEN) {
            return;
        }
        searchBar.sendAccessibilityEvent(8);
    }

    public static /* synthetic */ void s(SearchView searchView) {
        if (searchView.f80313l.requestFocus()) {
            searchView.f80313l.sendAccessibilityEvent(8);
        }
        com.google.android.material.internal.g0.B(searchView.f80313l, searchView.B);
    }

    private void s0(boolean z10, boolean z11) {
        if (z11) {
            this.f80308g.L0(null);
            return;
        }
        this.f80308g.M0(new View.OnClickListener() { // from class: com.google.android.material.search.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f80427a.M();
            }
        });
        if (z10) {
            androidx.appcompat.graphics.drawable.e eVar = new androidx.appcompat.graphics.drawable.e(getContext());
            eVar.p(com.google.android.material.color.u.d(this, a.c.Y1));
            this.f80308g.L0(eVar);
        }
    }

    public static /* synthetic */ o3 t(ViewGroup.MarginLayoutParams marginLayoutParams, int i10, int i11, View view, o3 o3Var) {
        androidx.core.graphics.m mVarF = o3Var.f(647);
        marginLayoutParams.leftMargin = i10 + mVarF.f43020a;
        marginLayoutParams.rightMargin = i11 + mVarF.f43022c;
        return o3Var;
    }

    private void t0() {
        u0(E());
    }

    private void u0(float f10) {
        n5.a aVar = this.f80321t;
        if (aVar == null || this.f80304c == null) {
            return;
        }
        this.f80304c.setBackgroundColor(aVar.e(this.A, f10));
    }

    private void v0() {
        this.f80314m.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.search.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchView.i(this.f80432a, view);
            }
        });
        this.f80313l.addTextChangedListener(new b());
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void w0() {
        this.f80316o.setOnTouchListener(new View.OnTouchListener() { // from class: com.google.android.material.search.k
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                SearchView.q(this.f80420a, view, motionEvent);
                return false;
            }
        });
    }

    private void x0() {
        this.f80315n.setVisibility(this.D ? 0 : 8);
    }

    @q0
    private Window y() {
        Activity activityA = com.google.android.material.internal.c.a(getContext());
        if (activityA == null) {
            return null;
        }
        return activityA.getWindow();
    }

    private void y0() {
        final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f80315n.getLayoutParams();
        final int i10 = marginLayoutParams.leftMargin;
        final int i11 = marginLayoutParams.rightMargin;
        y1.l2(this.f80315n, new d1() { // from class: com.google.android.material.search.r
            @Override // androidx.core.view.d1
            public final o3 onApplyWindowInsets(View view, o3 o3Var) {
                SearchView.t(marginLayoutParams, i10, i11, view, o3Var);
                return o3Var;
            }
        });
    }

    private void z0(@h1 int i10, String str, String str2) {
        if (i10 != -1) {
            this.f80311j.setTextAppearance(i10);
        }
        this.f80311j.setText(str);
        this.f80311j.setHint(str2);
    }

    @o0
    public d A() {
        return this.F;
    }

    @c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.v
    protected int B() {
        return a.g.f105593h;
    }

    @o0
    public EditText C() {
        return this.f80313l;
    }

    @q0
    public CharSequence D() {
        return this.f80313l.getHint();
    }

    @o0
    public View F() {
        return this.f80303b;
    }

    @o0
    public TextView G() {
        return this.f80310i;
    }

    @q0
    public CharSequence H() {
        return this.f80310i.getText();
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public int I() {
        return this.f80324w;
    }

    @c1({c1.a.LIBRARY_GROUP})
    public void I0(boolean z10) {
        this.B = z10;
    }

    public void J0(boolean z10) {
        boolean z11 = this.f80303b.getVisibility() == 0;
        this.f80303b.setVisibility(z10 ? 0 : 8);
        Q0();
        r0(z10 ? d.SHOWN : d.HIDDEN, z11 != z10);
    }

    @o0
    @SuppressLint({"KotlinPropertyAccess"})
    public Editable K() {
        return this.f80313l.getText();
    }

    public void K0(@q0 SearchBar searchBar) {
        this.f80323v = searchBar;
        this.f80318q.g0(searchBar);
        if (searchBar != null) {
            searchBar.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.search.v
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f80440a.L0();
                }
            });
            if (Build.VERSION.SDK_INT >= 34) {
                try {
                    searchBar.setHandwritingDelegatorCallback(new Runnable() { // from class: com.google.android.material.search.w
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f80441a.L0();
                        }
                    });
                    this.f80313l.setIsHandwritingDelegate(true);
                } catch (LinkageError unused) {
                }
            }
        }
        P0();
        t0();
        N0(A());
    }

    @o0
    public Toolbar L() {
        return this.f80308g;
    }

    public void L0() {
        if (this.F.equals(d.SHOWN) || this.F.equals(d.SHOWING)) {
            return;
        }
        this.f80318q.i0();
    }

    public void M() {
        if (this.F.equals(d.HIDDEN) || this.F.equals(d.HIDING)) {
            return;
        }
        SearchBar searchBar = this.f80323v;
        if (searchBar == null || !searchBar.isAttachedToWindow()) {
            this.f80318q.Z();
            return;
        }
        if (!this.E) {
            this.f80323v.v2(this.f80313l.getText().toString());
        }
        SearchBar searchBar2 = this.f80323v;
        final f0 f0Var = this.f80318q;
        Objects.requireNonNull(f0Var);
        searchBar2.post(new Runnable() { // from class: com.google.android.material.search.o
            @Override // java.lang.Runnable
            public final void run() {
                f0Var.Z();
            }
        });
    }

    public void N(@androidx.annotation.m0 int i10) {
        this.f80308g.f0(i10);
    }

    boolean O() {
        return this.f80324w == 48;
    }

    public boolean P() {
        return this.f80325x;
    }

    public boolean Q() {
        return this.f80327z;
    }

    public void R0() {
        Window windowY = y();
        if (windowY != null) {
            this.f80324w = windowY.getAttributes().softInputMode;
        }
    }

    public boolean S() {
        return this.f80326y;
    }

    public boolean U() {
        return this.f80323v != null;
    }

    public boolean V() {
        return this.F.equals(d.SHOWN) || this.F.equals(d.SHOWING);
    }

    @c1({c1.a.LIBRARY_GROUP})
    public boolean W() {
        return this.B;
    }

    public void Y() {
        this.f80306e.removeAllViews();
        this.f80306e.setVisibility(8);
    }

    public void Z(@o0 View view) {
        this.f80306e.removeView(view);
        if (this.f80306e.getChildCount() == 0) {
            this.f80306e.setVisibility(8);
        }
    }

    public void a0(@o0 c cVar) {
        this.f80322u.remove(cVar);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (this.f80317p) {
            this.f80316o.addView(view, i10, layoutParams);
        } else {
            super.addView(view, i10, layoutParams);
        }
    }

    @Override // com.google.android.material.motion.b
    public void b(@o0 androidx.activity.m mVar) {
        SearchBar searchBar;
        if (R() || (searchBar = this.f80323v) == null) {
            return;
        }
        if (!this.E) {
            searchBar.v2(this.f80313l.getText().toString());
        }
        this.f80318q.j0(mVar);
    }

    public void b0() {
        this.f80313l.postDelayed(new Runnable() { // from class: com.google.android.material.search.s
            @Override // java.lang.Runnable
            public final void run() {
                SearchView.s(this.f80437a);
            }
        }, I);
    }

    @Override // com.google.android.material.motion.b
    public void c(@o0 androidx.activity.m mVar) {
        if (R() || this.f80323v == null || Build.VERSION.SDK_INT < 34) {
            return;
        }
        this.f80318q.o0(mVar);
    }

    void c0() {
        if (this.f80327z) {
            b0();
        } else {
            if (isInTouchMode()) {
                return;
            }
            this.f80313l.postDelayed(new Runnable() { // from class: com.google.android.material.search.l
                @Override // java.lang.Runnable
                public final void run() {
                    SearchView.p(this.f80422a);
                }
            }, I);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    @o0
    public CoordinatorLayout.Behavior<SearchView> d() {
        return new Behavior();
    }

    public void d0(boolean z10) {
        this.f80325x = z10;
    }

    @Override // com.google.android.material.motion.b
    public void e() {
        if (R()) {
            return;
        }
        androidx.activity.m mVarA0 = this.f80318q.a0();
        if (Build.VERSION.SDK_INT < 34 || this.f80323v == null || mVarA0 == null) {
            M();
        } else {
            this.f80318q.N();
        }
    }

    public void e0(boolean z10) {
        this.f80327z = z10;
    }

    public void f0(@g1 int i10) {
        this.f80313l.setHint(i10);
        this.f80311j.setHint(i10);
    }

    @Override // com.google.android.material.motion.b
    public void g() {
        if (R() || this.f80323v == null || Build.VERSION.SDK_INT < 34) {
            return;
        }
        this.f80318q.L();
    }

    public void g0(@q0 CharSequence charSequence) {
        this.f80313l.setHint(charSequence);
        this.f80311j.setHint(charSequence);
    }

    public void h0(boolean z10) {
        this.f80326y = z10;
    }

    public void i0(boolean z10) {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        if (z10) {
            this.G = new HashMap(viewGroup.getChildCount());
        }
        M0(viewGroup, z10);
        if (z10) {
            return;
        }
        this.G = null;
    }

    public void j0(@q0 Toolbar.g gVar) {
        this.f80308g.N0(gVar);
    }

    public void k0(@q0 CharSequence charSequence) {
        this.f80310i.setText(charSequence);
        this.f80310i.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    @c1({c1.a.LIBRARY_GROUP})
    public void l0(boolean z10) {
        this.C = true;
        m0(z10);
    }

    public void n0(@g1 int i10) {
        this.f80313l.setText(i10);
        this.f80311j.setText(i10);
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public void o0(@q0 CharSequence charSequence) {
        this.f80313l.setText(charSequence);
        this.f80311j.setText(charSequence);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.google.android.material.shape.l.e(this);
        d dVarA = A();
        O0(dVarA);
        N0(dVarA);
        getViewTreeObserver().addOnTouchModeChangeListener(this.H);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        i0(false);
        this.f80319r.f();
        getViewTreeObserver().removeOnTouchModeChangeListener(this.H);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        R0();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.a());
        o0(savedState.f80328c);
        J0(savedState.f80329d == 0);
    }

    @Override // android.view.View
    @o0
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        Editable editableK = K();
        savedState.f80328c = editableK == null ? null : editableK.toString();
        savedState.f80329d = this.f80303b.getVisibility();
        return savedState;
    }

    public void p0(boolean z10) {
        this.f80308g.setTouchscreenBlocksFocus(z10);
    }

    void q0(@o0 d dVar) {
        r0(dVar, true);
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        u0(f10);
    }

    public void u(@o0 View view) {
        this.f80306e.addView(view);
        this.f80306e.setVisibility(0);
    }

    public void v(@o0 c cVar) {
        this.f80322u.add(cVar);
    }

    public void w() {
        this.f80313l.post(new Runnable() { // from class: com.google.android.material.search.n
            @Override // java.lang.Runnable
            public final void run() {
                SearchView.o(this.f80430a);
            }
        });
    }

    public void x() {
        this.f80313l.setText("");
        this.f80311j.setText("");
    }

    @m1
    com.google.android.material.motion.i z() {
        return this.f80318q.O();
    }

    public SearchView(@o0 Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.c.f104430b9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SearchView(@o0 Context context, @q0 AttributeSet attributeSet, int i10) {
        int i11 = L;
        super(q5.a.d(context, attributeSet, i10, i11), attributeSet, i10);
        this.f80319r = new com.google.android.material.motion.c(this, this);
        this.f80322u = new LinkedHashSet();
        this.f80324w = 16;
        this.F = d.HIDDEN;
        this.H = new a();
        Context context2 = getContext();
        TypedArray typedArrayK = com.google.android.material.internal.c0.k(context2, attributeSet, a.o.f106343ab, i10, i11, new int[0]);
        this.A = typedArrayK.getColor(a.o.f106524mb, 0);
        int resourceId = typedArrayK.getResourceId(a.o.f106629tb, -1);
        int resourceId2 = typedArrayK.getResourceId(a.o.f106358bb, -1);
        String string = typedArrayK.getString(a.o.f106404eb);
        String string2 = typedArrayK.getString(a.o.f106419fb);
        String string3 = typedArrayK.getString(a.o.Bb);
        boolean z10 = typedArrayK.getBoolean(a.o.Eb, false);
        this.f80325x = typedArrayK.getBoolean(a.o.f106479jb, true);
        this.f80326y = typedArrayK.getBoolean(a.o.f106464ib, true);
        boolean z11 = typedArrayK.getBoolean(a.o.f106644ub, false);
        this.f80327z = typedArrayK.getBoolean(a.o.f106494kb, true);
        this.f80320s = typedArrayK.getBoolean(a.o.f106509lb, true);
        this.D = typedArrayK.getBoolean(a.o.f106599rb, true);
        boolean z12 = typedArrayK.getBoolean(a.o.f106569pb, false);
        this.E = z12;
        typedArrayK.recycle();
        LayoutInflater.from(context2).inflate(a.k.f105857t0, this);
        this.f80317p = true;
        this.f80302a = findViewById(a.h.f105653a2);
        this.f80303b = (ClippableRoundedCornerLayout) findViewById(a.h.Z1);
        this.f80304c = findViewById(a.h.R1);
        this.f80305d = findViewById(a.h.f105663c2);
        this.f80306e = (FrameLayout) findViewById(a.h.Y1);
        this.f80307f = (FrameLayout) findViewById(a.h.f105678f2);
        this.f80308g = (MaterialToolbar) findViewById(a.h.f105673e2);
        this.f80309h = (Toolbar) findViewById(a.h.W1);
        this.f80311j = (TextView) findViewById(a.h.V1);
        this.f80310i = (TextView) findViewById(a.h.f105658b2);
        this.f80312k = (LinearLayout) findViewById(a.h.f105668d2);
        this.f80313l = (EditText) findViewById(a.h.X1);
        this.f80314m = (ImageButton) findViewById(a.h.S1);
        this.f80315n = findViewById(a.h.U1);
        this.f80316o = (TouchObserverFrameLayout) findViewById(a.h.T1);
        this.f80318q = new f0(context2, this, z12);
        this.f80321t = new n5.a(context2);
        E0();
        t0();
        C0(resourceId);
        k0(string3);
        B0(resourceId2, string, string2);
        s0(z10, z11);
        v0();
        x0();
        w0();
        D0();
        p0(false);
        if (z12) {
            A0();
            z0(resourceId2, string, string2);
        }
    }
}