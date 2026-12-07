package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.o;
import androidx.appcompat.view.menu.p;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.e2;
import androidx.core.view.b;
import d.a;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class ActionMenuPresenter extends androidx.appcompat.view.menu.b implements b.a {
    private static final String E = "ActionMenuPresenter";
    c A;
    private b B;
    final f C;
    int D;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    d f2253k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Drawable f2254l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f2255m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f2256n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f2257o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f2258p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f2259q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f2260r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f2261s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f2262t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f2263u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f2264v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f2265w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final SparseBooleanArray f2266x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    e f2267y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    a f2268z;

    @SuppressLint({"BanParcelableUsage"})
    private static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2269a;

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

        SavedState() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f2269a);
        }

        SavedState(Parcel parcel) {
            this.f2269a = parcel.readInt();
        }
    }

    private class a extends androidx.appcompat.view.menu.n {
        public a(Context context, androidx.appcompat.view.menu.t tVar, View view) {
            super(context, tVar, view, false, a.b.G, 0);
            if (!((androidx.appcompat.view.menu.k) tVar.getItem()).o()) {
                View view2 = ActionMenuPresenter.this.f2253k;
                h(view2 == null ? (View) ((androidx.appcompat.view.menu.b) ActionMenuPresenter.this).f2054i : view2);
            }
            a(ActionMenuPresenter.this.C);
        }

        @Override // androidx.appcompat.view.menu.n
        protected void g() {
            ActionMenuPresenter actionMenuPresenter = ActionMenuPresenter.this;
            actionMenuPresenter.f2268z = null;
            actionMenuPresenter.D = 0;
            super.g();
        }
    }

    private class b extends ActionMenuItemView.b {
        b() {
        }

        @Override // androidx.appcompat.view.menu.ActionMenuItemView.b
        public androidx.appcompat.view.menu.r a() {
            a aVar = ActionMenuPresenter.this.f2268z;
            if (aVar != null) {
                return aVar.e();
            }
            return null;
        }
    }

    private class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private e f2272a;

        public c(e eVar) {
            this.f2272a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((androidx.appcompat.view.menu.b) ActionMenuPresenter.this).f2048c != null) {
                ((androidx.appcompat.view.menu.b) ActionMenuPresenter.this).f2048c.d();
            }
            View view = (View) ((androidx.appcompat.view.menu.b) ActionMenuPresenter.this).f2054i;
            if (view != null && view.getWindowToken() != null && this.f2272a.o()) {
                ActionMenuPresenter.this.f2267y = this.f2272a;
            }
            ActionMenuPresenter.this.A = null;
        }
    }

    private class d extends AppCompatImageView implements ActionMenuView.a {

        class a extends x0 {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            final /* synthetic */ ActionMenuPresenter f2275j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(View view, ActionMenuPresenter actionMenuPresenter) {
                super(view);
                this.f2275j = actionMenuPresenter;
            }

            @Override // androidx.appcompat.widget.x0
            public androidx.appcompat.view.menu.r b() {
                e eVar = ActionMenuPresenter.this.f2267y;
                if (eVar == null) {
                    return null;
                }
                return eVar.e();
            }

            @Override // androidx.appcompat.widget.x0
            public boolean c() {
                ActionMenuPresenter.this.Q();
                return true;
            }

            @Override // androidx.appcompat.widget.x0
            public boolean d() {
                ActionMenuPresenter actionMenuPresenter = ActionMenuPresenter.this;
                if (actionMenuPresenter.A != null) {
                    return false;
                }
                actionMenuPresenter.E();
                return true;
            }
        }

        public d(Context context) {
            super(context, null, a.b.F);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            e2.a.a(this, getContentDescription());
            setOnTouchListener(new a(this, ActionMenuPresenter.this));
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean d() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean e() {
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            ActionMenuPresenter.this.Q();
            return true;
        }

        @Override // android.widget.ImageView
        protected boolean setFrame(int i10, int i11, int i12, int i13) {
            boolean frame = super.setFrame(i10, i11, i12, i13);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (drawable != null && background != null) {
                int width = getWidth();
                int height = getHeight();
                int iMax = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                background.setHotspotBounds(paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
            }
            return frame;
        }
    }

    private class e extends androidx.appcompat.view.menu.n {
        public e(Context context, androidx.appcompat.view.menu.h hVar, View view, boolean z10) {
            super(context, hVar, view, z10, a.b.G, 0);
            j(androidx.core.view.f0.f43905c);
            a(ActionMenuPresenter.this.C);
        }

        @Override // androidx.appcompat.view.menu.n
        protected void g() {
            if (((androidx.appcompat.view.menu.b) ActionMenuPresenter.this).f2048c != null) {
                ((androidx.appcompat.view.menu.b) ActionMenuPresenter.this).f2048c.close();
            }
            ActionMenuPresenter.this.f2267y = null;
            super.g();
        }
    }

    private class f implements o.a {
        f() {
        }

        @Override // androidx.appcompat.view.menu.o.a
        public void b(@androidx.annotation.o0 androidx.appcompat.view.menu.h hVar, boolean z10) {
            if (hVar instanceof androidx.appcompat.view.menu.t) {
                hVar.G().f(false);
            }
            o.a aVarQ = ActionMenuPresenter.this.q();
            if (aVarQ != null) {
                aVarQ.b(hVar, z10);
            }
        }

        @Override // androidx.appcompat.view.menu.o.a
        public boolean c(@androidx.annotation.o0 androidx.appcompat.view.menu.h hVar) {
            if (hVar == ((androidx.appcompat.view.menu.b) ActionMenuPresenter.this).f2048c) {
                return false;
            }
            ActionMenuPresenter.this.D = ((androidx.appcompat.view.menu.k) ((androidx.appcompat.view.menu.t) hVar).getItem()).getItemId();
            o.a aVarQ = ActionMenuPresenter.this.q();
            if (aVarQ != null) {
                return aVarQ.c(hVar);
            }
            return false;
        }
    }

    public ActionMenuPresenter(Context context) {
        super(context, a.j.f95872d, a.j.f95871c);
        this.f2266x = new SparseBooleanArray();
        this.C = new f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private View C(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.f2054i;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if ((childAt instanceof p.a) && ((p.a) childAt).r() == menuItem) {
                return childAt;
            }
        }
        return null;
    }

    public boolean B() {
        return E() | F();
    }

    public Drawable D() {
        d dVar = this.f2253k;
        if (dVar != null) {
            return dVar.getDrawable();
        }
        if (this.f2255m) {
            return this.f2254l;
        }
        return null;
    }

    public boolean E() {
        Object obj;
        c cVar = this.A;
        if (cVar != null && (obj = this.f2054i) != null) {
            ((View) obj).removeCallbacks(cVar);
            this.A = null;
            return true;
        }
        e eVar = this.f2267y;
        if (eVar == null) {
            return false;
        }
        eVar.dismiss();
        return true;
    }

    public boolean F() {
        a aVar = this.f2268z;
        if (aVar == null) {
            return false;
        }
        aVar.dismiss();
        return true;
    }

    public boolean G() {
        return this.A != null || H();
    }

    public boolean H() {
        e eVar = this.f2267y;
        return eVar != null && eVar.f();
    }

    public boolean I() {
        return this.f2256n;
    }

    public void J(Configuration configuration) {
        if (!this.f2261s) {
            this.f2260r = androidx.appcompat.view.a.b(this.f2047b).d();
        }
        androidx.appcompat.view.menu.h hVar = this.f2048c;
        if (hVar != null) {
            hVar.O(true);
        }
    }

    public void K(boolean z10) {
        this.f2264v = z10;
    }

    public void L(int i10) {
        this.f2260r = i10;
        this.f2261s = true;
    }

    public void M(ActionMenuView actionMenuView) {
        this.f2054i = actionMenuView;
        actionMenuView.c(this.f2048c);
    }

    public void N(Drawable drawable) {
        d dVar = this.f2253k;
        if (dVar != null) {
            dVar.setImageDrawable(drawable);
        } else {
            this.f2255m = true;
            this.f2254l = drawable;
        }
    }

    public void O(boolean z10) {
        this.f2256n = z10;
        this.f2257o = true;
    }

    public void P(int i10, boolean z10) {
        this.f2258p = i10;
        this.f2262t = z10;
        this.f2263u = true;
    }

    public boolean Q() {
        androidx.appcompat.view.menu.h hVar;
        if (!this.f2256n || H() || (hVar = this.f2048c) == null || this.f2054i == null || this.A != null || hVar.C().isEmpty()) {
            return false;
        }
        c cVar = new c(new e(this.f2047b, this.f2048c, this.f2253k, true));
        this.A = cVar;
        ((View) this.f2054i).post(cVar);
        return true;
    }

    @Override // androidx.core.view.b.a
    public void a(boolean z10) {
        if (z10) {
            super.m(null);
            return;
        }
        androidx.appcompat.view.menu.h hVar = this.f2048c;
        if (hVar != null) {
            hVar.f(false);
        }
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.o
    public void b(androidx.appcompat.view.menu.h hVar, boolean z10) {
        B();
        super.b(hVar, z10);
    }

    @Override // androidx.appcompat.view.menu.o
    public Parcelable e() {
        SavedState savedState = new SavedState();
        savedState.f2269a = this.D;
        return savedState;
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.o
    public void f(boolean z10) {
        super.f(z10);
        ((View) this.f2054i).requestLayout();
        androidx.appcompat.view.menu.h hVar = this.f2048c;
        boolean z11 = false;
        if (hVar != null) {
            ArrayList arrayListV = hVar.v();
            int size = arrayListV.size();
            for (int i10 = 0; i10 < size; i10++) {
                androidx.core.view.b bVarA = ((androidx.appcompat.view.menu.k) arrayListV.get(i10)).a();
                if (bVarA != null) {
                    bVarA.k(this);
                }
            }
        }
        androidx.appcompat.view.menu.h hVar2 = this.f2048c;
        ArrayList arrayListC = hVar2 != null ? hVar2.C() : null;
        if (this.f2256n && arrayListC != null) {
            int size2 = arrayListC.size();
            if (size2 == 1) {
                z11 = !((androidx.appcompat.view.menu.k) arrayListC.get(0)).isActionViewExpanded();
            } else if (size2 > 0) {
                z11 = true;
            }
        }
        if (z11) {
            if (this.f2253k == null) {
                this.f2253k = new d(this.f2046a);
            }
            ViewGroup viewGroup = (ViewGroup) this.f2253k.getParent();
            if (viewGroup != this.f2054i) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.f2253k);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f2054i;
                actionMenuView.addView(this.f2253k, actionMenuView.j0());
            }
        } else {
            d dVar = this.f2253k;
            if (dVar != null) {
                Object parent = dVar.getParent();
                Object obj = this.f2054i;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.f2253k);
                }
            }
        }
        ((ActionMenuView) this.f2054i).z0(this.f2256n);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.appcompat.widget.ActionMenuPresenter] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r15v1, types: [androidx.appcompat.view.menu.k] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v12 */
    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.o
    public boolean g() {
        ArrayList arrayListH;
        int size;
        int iS0;
        int i10;
        ?? r02;
        int i11;
        ActionMenuPresenter actionMenuPresenter = this;
        androidx.appcompat.view.menu.h hVar = actionMenuPresenter.f2048c;
        View view = null;
        ?? r32 = 0;
        if (hVar != null) {
            arrayListH = hVar.H();
            size = arrayListH.size();
        } else {
            arrayListH = null;
            size = 0;
        }
        int i12 = actionMenuPresenter.f2260r;
        int i13 = actionMenuPresenter.f2259q;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) actionMenuPresenter.f2054i;
        boolean z10 = false;
        int i14 = 0;
        int i15 = 0;
        for (int i16 = 0; i16 < size; i16++) {
            androidx.appcompat.view.menu.k kVar = (androidx.appcompat.view.menu.k) arrayListH.get(i16);
            if (kVar.b()) {
                i14++;
            } else if (kVar.q()) {
                i15++;
            } else {
                z10 = true;
            }
            if (actionMenuPresenter.f2264v && kVar.isActionViewExpanded()) {
                i12 = 0;
            }
        }
        if (actionMenuPresenter.f2256n && (z10 || i15 + i14 > i12)) {
            i12--;
        }
        int i17 = i12 - i14;
        SparseBooleanArray sparseBooleanArray = actionMenuPresenter.f2266x;
        sparseBooleanArray.clear();
        if (actionMenuPresenter.f2262t) {
            int i18 = actionMenuPresenter.f2265w;
            iS0 = i13 / i18;
            i10 = ((i13 % i18) / iS0) + i18;
        } else {
            iS0 = 0;
            i10 = 0;
        }
        int i19 = 0;
        int i20 = 0;
        ?? r03 = actionMenuPresenter;
        while (i19 < size) {
            ?? r15 = (androidx.appcompat.view.menu.k) arrayListH.get(i19);
            if (r15.b()) {
                View viewR = r03.r(r15, view, viewGroup);
                if (r03.f2262t) {
                    iS0 -= ActionMenuView.s0(viewR, i10, iS0, iMakeMeasureSpec, r32);
                } else {
                    viewR.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                }
                int measuredWidth = viewR.getMeasuredWidth();
                i13 -= measuredWidth;
                if (i20 == 0) {
                    i20 = measuredWidth;
                }
                int groupId = r15.getGroupId();
                if (groupId != 0) {
                    sparseBooleanArray.put(groupId, true);
                }
                r15.x(true);
                r02 = r32;
                i11 = size;
            } else if (r15.q()) {
                int groupId2 = r15.getGroupId();
                boolean z11 = sparseBooleanArray.get(groupId2);
                boolean z12 = (i17 > 0 || z11) && i13 > 0 && (!r03.f2262t || iS0 > 0);
                boolean z13 = z12;
                i11 = size;
                if (z12) {
                    View viewR2 = r03.r(r15, null, viewGroup);
                    if (r03.f2262t) {
                        int iS02 = ActionMenuView.s0(viewR2, i10, iS0, iMakeMeasureSpec, 0);
                        iS0 -= iS02;
                        if (iS02 == 0) {
                            z13 = false;
                        }
                    } else {
                        viewR2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    }
                    boolean z14 = z13;
                    int measuredWidth2 = viewR2.getMeasuredWidth();
                    i13 -= measuredWidth2;
                    if (i20 == 0) {
                        i20 = measuredWidth2;
                    }
                    z12 = z14 & (!r03.f2262t ? i13 + i20 <= 0 : i13 < 0);
                }
                if (z12 && groupId2 != 0) {
                    sparseBooleanArray.put(groupId2, true);
                } else if (z11) {
                    sparseBooleanArray.put(groupId2, false);
                    for (int i21 = 0; i21 < i19; i21++) {
                        androidx.appcompat.view.menu.k kVar2 = (androidx.appcompat.view.menu.k) arrayListH.get(i21);
                        if (kVar2.getGroupId() == groupId2) {
                            if (kVar2.o()) {
                                i17++;
                            }
                            kVar2.x(false);
                        }
                    }
                }
                if (z12) {
                    i17--;
                }
                r15.x(z12);
                r02 = 0;
            } else {
                r02 = r32;
                i11 = size;
                r15.x(r02);
            }
            i19++;
            r32 = r02;
            size = i11;
            view = null;
            r03 = this;
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.o
    public void i(@androidx.annotation.o0 Context context, @androidx.annotation.q0 androidx.appcompat.view.menu.h hVar) {
        super.i(context, hVar);
        Resources resources = context.getResources();
        androidx.appcompat.view.a aVarB = androidx.appcompat.view.a.b(context);
        if (!this.f2257o) {
            this.f2256n = true;
        }
        if (!this.f2263u) {
            this.f2258p = aVarB.c();
        }
        if (!this.f2261s) {
            this.f2260r = aVarB.d();
        }
        int measuredWidth = this.f2258p;
        if (this.f2256n) {
            if (this.f2253k == null) {
                d dVar = new d(this.f2046a);
                this.f2253k = dVar;
                if (this.f2255m) {
                    dVar.setImageDrawable(this.f2254l);
                    this.f2254l = null;
                    this.f2255m = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f2253k.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.f2253k.getMeasuredWidth();
        } else {
            this.f2253k = null;
        }
        this.f2259q = measuredWidth;
        this.f2265w = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    @Override // androidx.appcompat.view.menu.b
    public void k(androidx.appcompat.view.menu.k kVar, p.a aVar) {
        aVar.n(kVar, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) aVar;
        actionMenuItemView.R((ActionMenuView) this.f2054i);
        if (this.B == null) {
            this.B = new b();
        }
        actionMenuItemView.S(this.B);
    }

    @Override // androidx.appcompat.view.menu.o
    public void l(Parcelable parcelable) {
        int i10;
        MenuItem menuItemFindItem;
        if ((parcelable instanceof SavedState) && (i10 = ((SavedState) parcelable).f2269a) > 0 && (menuItemFindItem = this.f2048c.findItem(i10)) != null) {
            m((androidx.appcompat.view.menu.t) menuItemFindItem.getSubMenu());
        }
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.o
    public boolean m(androidx.appcompat.view.menu.t tVar) {
        boolean z10 = false;
        if (tVar.hasVisibleItems()) {
            androidx.appcompat.view.menu.t tVar2 = tVar;
            while (tVar2.o0() != this.f2048c) {
                tVar2 = (androidx.appcompat.view.menu.t) tVar2.o0();
            }
            View viewC = C(tVar2.getItem());
            if (viewC != null) {
                this.D = ((androidx.appcompat.view.menu.k) tVar.getItem()).getItemId();
                int size = tVar.size();
                int i10 = 0;
                while (true) {
                    if (i10 >= size) {
                        break;
                    }
                    MenuItem item = tVar.getItem(i10);
                    if (item.isVisible() && item.getIcon() != null) {
                        z10 = true;
                        break;
                    }
                    i10++;
                }
                a aVar = new a(this.f2047b, tVar, viewC);
                this.f2268z = aVar;
                aVar.i(z10);
                this.f2268z.l();
                super.m(tVar);
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.o
    public androidx.appcompat.view.menu.p n(ViewGroup viewGroup) {
        androidx.appcompat.view.menu.p pVar = this.f2054i;
        androidx.appcompat.view.menu.p pVarN = super.n(viewGroup);
        if (pVar != pVarN) {
            ((ActionMenuView) pVarN).B0(this);
        }
        return pVarN;
    }

    @Override // androidx.appcompat.view.menu.b
    public boolean p(ViewGroup viewGroup, int i10) {
        if (viewGroup.getChildAt(i10) == this.f2253k) {
            return false;
        }
        viewGroup.removeViewAt(i10);
        return true;
    }

    @Override // androidx.appcompat.view.menu.b
    public View r(androidx.appcompat.view.menu.k kVar, View view, ViewGroup viewGroup) {
        View actionView = kVar.getActionView();
        if (actionView == null || kVar.m()) {
            actionView = super.r(kVar, view, viewGroup);
        }
        actionView.setVisibility(kVar.isActionViewExpanded() ? 8 : 0);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.generateLayoutParams(layoutParams));
        }
        return actionView;
    }

    @Override // androidx.appcompat.view.menu.b
    public boolean t(int i10, androidx.appcompat.view.menu.k kVar) {
        return kVar.o();
    }
}