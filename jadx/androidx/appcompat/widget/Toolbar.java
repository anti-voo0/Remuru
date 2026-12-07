package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.c1;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.view.menu.h;
import androidx.appcompat.view.menu.o;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.e2;
import androidx.customview.view.AbsSavedState;
import androidx.lifecycle.d0;
import com.google.android.material.navigation.NavigationBarView;
import d.a;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class Toolbar extends ViewGroup implements androidx.core.view.n0 {
    private static final String A2 = "Toolbar";
    private ColorStateList A;
    private boolean B;
    private boolean C;
    private final ArrayList<View> D;
    private final ArrayList<View> E;
    private final int[] F;
    final androidx.core.view.q0 G;
    private ArrayList<MenuItem> H;
    g I;
    private final ActionMenuView.d L;
    private d2 M;
    private ActionMenuPresenter Q;
    h.a Q1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ActionMenuView f2598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f2599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f2600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageButton f2601d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ImageView f2602e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Drawable f2603f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CharSequence f2604g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    ImageButton f2605h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    View f2606i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Context f2607j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f2608k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f2609l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f2610m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f2611n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f2612o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f2613p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private f f2614p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private o.a f2615p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private boolean f2616p2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f2617q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f2618r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f2619s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private l1 f2620t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f2621u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f2622v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f2623w;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    private OnBackInvokedCallback f2624w2;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private CharSequence f2625x;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private OnBackInvokedDispatcher f2626x2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private CharSequence f2627y;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private boolean f2628y2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ColorStateList f2629z;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    private final Runnable f2630z2;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f2635c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f2636d;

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
            parcel.writeInt(this.f2635c);
            parcel.writeInt(this.f2636d ? 1 : 0);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f2635c = parcel.readInt();
            this.f2636d = parcel.readInt() != 0;
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    class a implements ActionMenuView.d {
        a() {
        }

        @Override // androidx.appcompat.widget.ActionMenuView.d
        public boolean onMenuItemClick(MenuItem menuItem) {
            if (Toolbar.this.G.h(menuItem)) {
                return true;
            }
            g gVar = Toolbar.this.I;
            if (gVar != null) {
                return gVar.onMenuItemClick(menuItem);
            }
            return false;
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toolbar.this.h1();
        }
    }

    class c implements h.a {
        c() {
        }

        @Override // androidx.appcompat.view.menu.h.a
        public boolean a(@androidx.annotation.o0 androidx.appcompat.view.menu.h hVar, @androidx.annotation.o0 MenuItem menuItem) {
            h.a aVar = Toolbar.this.Q1;
            return aVar != null && aVar.a(hVar, menuItem);
        }

        @Override // androidx.appcompat.view.menu.h.a
        public void b(@androidx.annotation.o0 androidx.appcompat.view.menu.h hVar) {
            if (!Toolbar.this.f2598a.q0()) {
                Toolbar.this.G.i(hVar);
            }
            h.a aVar = Toolbar.this.Q1;
            if (aVar != null) {
                aVar.b(hVar);
            }
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Toolbar.this.f();
        }
    }

    @androidx.annotation.x0(33)
    static class e {
        private e() {
        }

        @androidx.annotation.q0
        @androidx.annotation.u
        static OnBackInvokedDispatcher a(@androidx.annotation.o0 View view) {
            return view.findOnBackInvokedDispatcher();
        }

        @androidx.annotation.u
        @androidx.annotation.o0
        static OnBackInvokedCallback b(@androidx.annotation.o0 final Runnable runnable) {
            Objects.requireNonNull(runnable);
            return new OnBackInvokedCallback() { // from class: androidx.appcompat.widget.z1
                public final void onBackInvoked() {
                    runnable.run();
                }
            };
        }

        @androidx.annotation.u
        static void c(@androidx.annotation.o0 Object obj, @androidx.annotation.o0 Object obj2) {
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(1000000, (OnBackInvokedCallback) obj2);
        }

        @androidx.annotation.u
        static void d(@androidx.annotation.o0 Object obj, @androidx.annotation.o0 Object obj2) {
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    private class f implements androidx.appcompat.view.menu.o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        androidx.appcompat.view.menu.h f2641a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        androidx.appcompat.view.menu.k f2642b;

        f() {
        }

        @Override // androidx.appcompat.view.menu.o
        public void b(androidx.appcompat.view.menu.h hVar, boolean z10) {
        }

        @Override // androidx.appcompat.view.menu.o
        public boolean d(androidx.appcompat.view.menu.h hVar, androidx.appcompat.view.menu.k kVar) {
            Toolbar.this.h();
            ViewParent parent = Toolbar.this.f2605h.getParent();
            Toolbar toolbar = Toolbar.this;
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.f2605h);
                }
                Toolbar toolbar2 = Toolbar.this;
                toolbar2.addView(toolbar2.f2605h);
            }
            Toolbar.this.f2606i = kVar.getActionView();
            this.f2642b = kVar;
            ViewParent parent2 = Toolbar.this.f2606i.getParent();
            Toolbar toolbar3 = Toolbar.this;
            if (parent2 != toolbar3) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar3.f2606i);
                }
                LayoutParams layoutParamsGenerateDefaultLayoutParams = Toolbar.this.generateDefaultLayoutParams();
                Toolbar toolbar4 = Toolbar.this;
                layoutParamsGenerateDefaultLayoutParams.f1542a = (toolbar4.f2611n & org.objectweb.asm.w.Y1) | androidx.core.view.f0.f43904b;
                layoutParamsGenerateDefaultLayoutParams.f2634b = 2;
                toolbar4.f2606i.setLayoutParams(layoutParamsGenerateDefaultLayoutParams);
                Toolbar toolbar5 = Toolbar.this;
                toolbar5.addView(toolbar5.f2606i);
            }
            Toolbar.this.r0();
            Toolbar.this.requestLayout();
            kVar.t(true);
            KeyEvent.Callback callback = Toolbar.this.f2606i;
            if (callback instanceof androidx.appcompat.view.c) {
                ((androidx.appcompat.view.c) callback).g();
            }
            Toolbar.this.i1();
            return true;
        }

        @Override // androidx.appcompat.view.menu.o
        public Parcelable e() {
            return null;
        }

        @Override // androidx.appcompat.view.menu.o
        public void f(boolean z10) {
            if (this.f2642b != null) {
                androidx.appcompat.view.menu.h hVar = this.f2641a;
                if (hVar != null) {
                    int size = hVar.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        if (this.f2641a.getItem(i10) == this.f2642b) {
                            return;
                        }
                    }
                }
                h(this.f2641a, this.f2642b);
            }
        }

        @Override // androidx.appcompat.view.menu.o
        public boolean g() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.o
        public int getId() {
            return 0;
        }

        @Override // androidx.appcompat.view.menu.o
        public boolean h(androidx.appcompat.view.menu.h hVar, androidx.appcompat.view.menu.k kVar) {
            KeyEvent.Callback callback = Toolbar.this.f2606i;
            if (callback instanceof androidx.appcompat.view.c) {
                ((androidx.appcompat.view.c) callback).e();
            }
            Toolbar toolbar = Toolbar.this;
            toolbar.removeView(toolbar.f2606i);
            Toolbar toolbar2 = Toolbar.this;
            toolbar2.removeView(toolbar2.f2605h);
            Toolbar toolbar3 = Toolbar.this;
            toolbar3.f2606i = null;
            toolbar3.a();
            this.f2642b = null;
            Toolbar.this.requestLayout();
            kVar.t(false);
            Toolbar.this.i1();
            return true;
        }

        @Override // androidx.appcompat.view.menu.o
        public void i(Context context, androidx.appcompat.view.menu.h hVar) {
            androidx.appcompat.view.menu.k kVar;
            androidx.appcompat.view.menu.h hVar2 = this.f2641a;
            if (hVar2 != null && (kVar = this.f2642b) != null) {
                hVar2.g(kVar);
            }
            this.f2641a = hVar;
        }

        @Override // androidx.appcompat.view.menu.o
        public void j(o.a aVar) {
        }

        @Override // androidx.appcompat.view.menu.o
        public void l(Parcelable parcelable) {
        }

        @Override // androidx.appcompat.view.menu.o
        public boolean m(androidx.appcompat.view.menu.t tVar) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.o
        public androidx.appcompat.view.menu.p n(ViewGroup viewGroup) {
            return null;
        }
    }

    public interface g {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public Toolbar(@androidx.annotation.o0 Context context) {
        this(context, null);
    }

    private ArrayList<MenuItem> F() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menuJ = J();
        for (int i10 = 0; i10 < menuJ.size(); i10++) {
            arrayList.add(menuJ.getItem(i10));
        }
        return arrayList;
    }

    private int G(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    private MenuInflater K() {
        return new androidx.appcompat.view.h(getContext());
    }

    private int a0(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    private void b(List<View> list, int i10) {
        boolean z10 = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i10, getLayoutDirection());
        list.clear();
        if (!z10) {
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.f2634b == 0 && g1(childAt) && q(layoutParams.f1542a) == absoluteGravity) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i12 = childCount - 1; i12 >= 0; i12--) {
            View childAt2 = getChildAt(i12);
            LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
            if (layoutParams2.f2634b == 0 && g1(childAt2) && q(layoutParams2.f1542a) == absoluteGravity) {
                list.add(childAt2);
            }
        }
    }

    private int b0(List<View> list, int[] iArr) {
        int i10 = iArr[0];
        int i11 = iArr[1];
        int size = list.size();
        int i12 = 0;
        int measuredWidth = 0;
        while (i12 < size) {
            View view = list.get(i12);
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            int i13 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin - i10;
            int i14 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin - i11;
            int iMax = Math.max(0, i13);
            int iMax2 = Math.max(0, i14);
            int iMax3 = Math.max(0, -i13);
            int iMax4 = Math.max(0, -i14);
            measuredWidth += view.getMeasuredWidth() + iMax + iMax2;
            i12++;
            i11 = iMax4;
            i10 = iMax3;
        }
        return measuredWidth;
    }

    private void c(View view, boolean z10) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        LayoutParams layoutParamsGenerateDefaultLayoutParams = layoutParams == null ? generateDefaultLayoutParams() : !checkLayoutParams(layoutParams) ? generateLayoutParams(layoutParams) : (LayoutParams) layoutParams;
        layoutParamsGenerateDefaultLayoutParams.f2634b = 1;
        if (!z10 || this.f2606i == null) {
            addView(view, layoutParamsGenerateDefaultLayoutParams);
        } else {
            view.setLayoutParams(layoutParamsGenerateDefaultLayoutParams);
            this.E.add(view);
        }
    }

    private boolean f1() {
        if (!this.f2616p2) {
            return false;
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (g1(childAt) && childAt.getMeasuredWidth() > 0 && childAt.getMeasuredHeight() > 0) {
                return false;
            }
        }
        return true;
    }

    private boolean g1(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    private boolean h0(View view) {
        return view.getParent() == this || this.E.contains(view);
    }

    private void i() {
        if (this.f2620t == null) {
            this.f2620t = new l1();
        }
    }

    private void j() {
        if (this.f2602e == null) {
            this.f2602e = new AppCompatImageView(getContext(), null);
        }
    }

    private void k() {
        l();
        if (this.f2598a.u0() == null) {
            androidx.appcompat.view.menu.h hVar = (androidx.appcompat.view.menu.h) this.f2598a.k0();
            if (this.f2614p0 == null) {
                this.f2614p0 = new f();
            }
            this.f2598a.v0(true);
            hVar.c(this.f2614p0, this.f2607j);
            i1();
        }
    }

    private void l() {
        if (this.f2598a == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext(), null);
            this.f2598a = actionMenuView;
            actionMenuView.A0(this.f2608k);
            this.f2598a.x0(this.L);
            this.f2598a.w0(this.f2615p1, new c());
            LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            layoutParamsGenerateDefaultLayoutParams.f1542a = (this.f2611n & org.objectweb.asm.w.Y1) | androidx.core.view.f0.f43905c;
            this.f2598a.setLayoutParams(layoutParamsGenerateDefaultLayoutParams);
            c(this.f2598a, false);
        }
    }

    private int l0(View view, int i10, int[] iArr, int i11) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin - iArr[0];
        int iMax = Math.max(0, i12) + i10;
        iArr[0] = Math.max(0, -i12);
        int iR = r(view, i11);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iR, iMax + measuredWidth, view.getMeasuredHeight() + iR);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + iMax;
    }

    private void m() {
        if (this.f2601d == null) {
            this.f2601d = new AppCompatImageButton(getContext(), null, a.b.T3);
            LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            layoutParamsGenerateDefaultLayoutParams.f1542a = (this.f2611n & org.objectweb.asm.w.Y1) | androidx.core.view.f0.f43904b;
            this.f2601d.setLayoutParams(layoutParamsGenerateDefaultLayoutParams);
        }
    }

    private int m0(View view, int i10, int[] iArr, int i11) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin - iArr[1];
        int iMax = i10 - Math.max(0, i12);
        iArr[1] = Math.max(0, -i12);
        int iR = r(view, i11);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iR, iMax, view.getMeasuredHeight() + iR);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin);
    }

    private int n0(View view, int i10, int i11, int i12, int i13, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i14 = marginLayoutParams.leftMargin - iArr[0];
        int i15 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i15) + Math.max(0, i14);
        iArr[0] = Math.max(0, -i14);
        iArr[1] = Math.max(0, -i15);
        view.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingRight() + getPaddingLeft() + iMax + i11, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i12, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    private void o0(View view, int i10, int i11, int i12, int i13, int i14) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i12, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i14 >= 0) {
            if (mode != 0) {
                i14 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i14);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i14, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    private void p0() {
        Menu menuJ = J();
        ArrayList<MenuItem> arrayListF = F();
        this.G.f(menuJ, K());
        ArrayList<MenuItem> arrayListF2 = F();
        arrayListF2.removeAll(arrayListF);
        this.H = arrayListF2;
    }

    private int q(int i10) {
        int layoutDirection = getLayoutDirection();
        int absoluteGravity = Gravity.getAbsoluteGravity(i10, layoutDirection) & 7;
        return (absoluteGravity == 1 || absoluteGravity == 3 || absoluteGravity == 5) ? absoluteGravity : layoutDirection == 1 ? 5 : 3;
    }

    private void q0() {
        removeCallbacks(this.f2630z2);
        post(this.f2630z2);
    }

    private int r(View view, int i10) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i11 = i10 > 0 ? (measuredHeight - i10) / 2 : 0;
        int iS = s(layoutParams.f1542a);
        if (iS == 48) {
            return getPaddingTop() - i11;
        }
        if (iS == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) - i11;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i12 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
        if (iMax < i12) {
            iMax = i12;
        } else {
            int i13 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i14 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            if (i13 < i14) {
                iMax = Math.max(0, iMax - (i14 - i13));
            }
        }
        return paddingTop + iMax;
    }

    private int s(int i10) {
        int i11 = i10 & org.objectweb.asm.w.Y1;
        return (i11 == 16 || i11 == 48 || i11 == 80) ? i11 : this.f2623w & org.objectweb.asm.w.Y1;
    }

    public int A() {
        int i10 = this.f2621u;
        return i10 != Integer.MIN_VALUE ? i10 : z();
    }

    public void A0(int i10, int i11) {
        i();
        this.f2620t.e(i10, i11);
    }

    public int B() {
        androidx.appcompat.view.menu.h hVarU0;
        ActionMenuView actionMenuView = this.f2598a;
        return (actionMenuView == null || (hVarU0 = actionMenuView.u0()) == null || !hVarU0.hasVisibleItems()) ? v() : Math.max(v(), Math.max(this.f2622v, 0));
    }

    public void B0(int i10, int i11) {
        i();
        this.f2620t.g(i10, i11);
    }

    public int C() {
        return getLayoutDirection() == 1 ? B() : E();
    }

    public void C0(@androidx.annotation.v int i10) {
        D0(e.a.b(getContext(), i10));
    }

    public int D() {
        return getLayoutDirection() == 1 ? E() : B();
    }

    public void D0(Drawable drawable) {
        if (drawable != null) {
            j();
            if (!h0(this.f2602e)) {
                c(this.f2602e, true);
            }
        } else {
            ImageView imageView = this.f2602e;
            if (imageView != null && h0(imageView)) {
                removeView(this.f2602e);
                this.E.remove(this.f2602e);
            }
        }
        ImageView imageView2 = this.f2602e;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public int E() {
        return N() != null ? Math.max(z(), Math.max(this.f2621u, 0)) : z();
    }

    public void E0(@androidx.annotation.g1 int i10) {
        F0(getContext().getText(i10));
    }

    public void F0(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            j();
        }
        ImageView imageView = this.f2602e;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    @androidx.annotation.c1({c1.a.LIBRARY})
    public void G0(androidx.appcompat.view.menu.h hVar, ActionMenuPresenter actionMenuPresenter) {
        if (hVar == null && this.f2598a == null) {
            return;
        }
        l();
        androidx.appcompat.view.menu.h hVarU0 = this.f2598a.u0();
        if (hVarU0 == hVar) {
            return;
        }
        if (hVarU0 != null) {
            hVarU0.T(this.Q);
            hVarU0.T(this.f2614p0);
        }
        if (this.f2614p0 == null) {
            this.f2614p0 = new f();
        }
        actionMenuPresenter.K(true);
        if (hVar != null) {
            hVar.c(actionMenuPresenter, this.f2607j);
            hVar.c(this.f2614p0, this.f2607j);
        } else {
            actionMenuPresenter.i(this.f2607j, null);
            this.f2614p0.i(this.f2607j, null);
            actionMenuPresenter.f(true);
            this.f2614p0.f(true);
        }
        this.f2598a.A0(this.f2608k);
        this.f2598a.B0(actionMenuPresenter);
        this.Q = actionMenuPresenter;
        i1();
    }

    public Drawable H() {
        ImageView imageView = this.f2602e;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void H0(o.a aVar, h.a aVar2) {
        this.f2615p1 = aVar;
        this.Q1 = aVar2;
        ActionMenuView actionMenuView = this.f2598a;
        if (actionMenuView != null) {
            actionMenuView.w0(aVar, aVar2);
        }
    }

    public CharSequence I() {
        ImageView imageView = this.f2602e;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    public void I0(@androidx.annotation.g1 int i10) {
        J0(i10 != 0 ? getContext().getText(i10) : null);
    }

    public Menu J() {
        k();
        return this.f2598a.k0();
    }

    public void J0(@androidx.annotation.q0 CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m();
        }
        ImageButton imageButton = this.f2601d;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
            e2.a.a(this.f2601d, charSequence);
        }
    }

    public void K0(@androidx.annotation.v int i10) {
        L0(e.a.b(getContext(), i10));
    }

    @androidx.annotation.q0
    @androidx.annotation.m1
    View L() {
        return this.f2601d;
    }

    public void L0(@androidx.annotation.q0 Drawable drawable) {
        if (drawable != null) {
            m();
            if (!h0(this.f2601d)) {
                c(this.f2601d, true);
            }
        } else {
            ImageButton imageButton = this.f2601d;
            if (imageButton != null && h0(imageButton)) {
                removeView(this.f2601d);
                this.E.remove(this.f2601d);
            }
        }
        ImageButton imageButton2 = this.f2601d;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    @androidx.annotation.q0
    public CharSequence M() {
        ImageButton imageButton = this.f2601d;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public void M0(View.OnClickListener onClickListener) {
        m();
        this.f2601d.setOnClickListener(onClickListener);
    }

    @androidx.annotation.q0
    public Drawable N() {
        ImageButton imageButton = this.f2601d;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public void N0(g gVar) {
        this.I = gVar;
    }

    ActionMenuPresenter O() {
        return this.Q;
    }

    public void O0(@androidx.annotation.q0 Drawable drawable) {
        k();
        this.f2598a.y0(drawable);
    }

    @androidx.annotation.q0
    public Drawable P() {
        k();
        return this.f2598a.l0();
    }

    public void P0(@androidx.annotation.h1 int i10) {
        if (this.f2608k != i10) {
            this.f2608k = i10;
            if (i10 == 0) {
                this.f2607j = getContext();
            } else {
                this.f2607j = new ContextThemeWrapper(getContext(), i10);
            }
        }
    }

    Context Q() {
        return this.f2607j;
    }

    public void Q0(@androidx.annotation.g1 int i10) {
        R0(getContext().getText(i10));
    }

    @androidx.annotation.h1
    public int R() {
        return this.f2608k;
    }

    public void R0(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f2600c;
            if (textView != null && h0(textView)) {
                removeView(this.f2600c);
                this.E.remove(this.f2600c);
            }
        } else {
            if (this.f2600c == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView = new AppCompatTextView(context, null);
                this.f2600c = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.f2600c.setEllipsize(TextUtils.TruncateAt.END);
                int i10 = this.f2610m;
                if (i10 != 0) {
                    this.f2600c.setTextAppearance(context, i10);
                }
                ColorStateList colorStateList = this.A;
                if (colorStateList != null) {
                    this.f2600c.setTextColor(colorStateList);
                }
            }
            if (!h0(this.f2600c)) {
                c(this.f2600c, true);
            }
        }
        TextView textView2 = this.f2600c;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f2627y = charSequence;
    }

    public CharSequence S() {
        return this.f2627y;
    }

    public void S0(Context context, @androidx.annotation.h1 int i10) {
        this.f2610m = i10;
        TextView textView = this.f2600c;
        if (textView != null) {
            textView.setTextAppearance(context, i10);
        }
    }

    @androidx.annotation.q0
    @androidx.annotation.m1
    final TextView T() {
        return this.f2600c;
    }

    public void T0(@androidx.annotation.l int i10) {
        U0(ColorStateList.valueOf(i10));
    }

    public CharSequence U() {
        return this.f2625x;
    }

    public void U0(@androidx.annotation.o0 ColorStateList colorStateList) {
        this.A = colorStateList;
        TextView textView = this.f2600c;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public int V() {
        return this.f2619s;
    }

    public void V0(@androidx.annotation.g1 int i10) {
        W0(getContext().getText(i10));
    }

    public int W() {
        return this.f2617q;
    }

    public void W0(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f2599b;
            if (textView != null && h0(textView)) {
                removeView(this.f2599b);
                this.E.remove(this.f2599b);
            }
        } else {
            if (this.f2599b == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView = new AppCompatTextView(context, null);
                this.f2599b = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.f2599b.setEllipsize(TextUtils.TruncateAt.END);
                int i10 = this.f2609l;
                if (i10 != 0) {
                    this.f2599b.setTextAppearance(context, i10);
                }
                ColorStateList colorStateList = this.f2629z;
                if (colorStateList != null) {
                    this.f2599b.setTextColor(colorStateList);
                }
            }
            if (!h0(this.f2599b)) {
                c(this.f2599b, true);
            }
        }
        TextView textView2 = this.f2599b;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f2625x = charSequence;
    }

    public int X() {
        return this.f2613p;
    }

    public void X0(int i10, int i11, int i12, int i13) {
        this.f2613p = i10;
        this.f2618r = i11;
        this.f2617q = i12;
        this.f2619s = i13;
        requestLayout();
    }

    public int Y() {
        return this.f2618r;
    }

    public void Y0(int i10) {
        this.f2619s = i10;
        requestLayout();
    }

    @androidx.annotation.q0
    @androidx.annotation.m1
    final TextView Z() {
        return this.f2599b;
    }

    public void Z0(int i10) {
        this.f2617q = i10;
        requestLayout();
    }

    void a() {
        for (int size = this.E.size() - 1; size >= 0; size--) {
            addView(this.E.get(size));
        }
        this.E.clear();
    }

    public void a1(int i10) {
        this.f2613p = i10;
        requestLayout();
    }

    @Override // androidx.core.view.n0
    @androidx.annotation.l0
    public void addMenuProvider(@androidx.annotation.o0 androidx.core.view.t0 t0Var) {
        this.G.c(t0Var);
    }

    public void b1(int i10) {
        this.f2618r = i10;
        requestLayout();
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public o0 c0() {
        if (this.M == null) {
            this.M = new d2(this, true);
        }
        return this.M;
    }

    public void c1(Context context, @androidx.annotation.h1 int i10) {
        this.f2609l = i10;
        TextView textView = this.f2599b;
        if (textView != null) {
            textView.setTextAppearance(context, i10);
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof LayoutParams);
    }

    public boolean d0() {
        f fVar = this.f2614p0;
        return (fVar == null || fVar.f2642b == null) ? false : true;
    }

    public void d1(@androidx.annotation.l int i10) {
        e1(ColorStateList.valueOf(i10));
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public boolean e() {
        ActionMenuView actionMenuView;
        return getVisibility() == 0 && (actionMenuView = this.f2598a) != null && actionMenuView.r0();
    }

    public boolean e0() {
        ActionMenuView actionMenuView = this.f2598a;
        return actionMenuView != null && actionMenuView.o0();
    }

    public void e1(@androidx.annotation.o0 ColorStateList colorStateList) {
        this.f2629z = colorStateList;
        TextView textView = this.f2599b;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void f() {
        f fVar = this.f2614p0;
        androidx.appcompat.view.menu.k kVar = fVar == null ? null : fVar.f2642b;
        if (kVar != null) {
            kVar.collapseActionView();
        }
    }

    public void f0(@androidx.annotation.m0 int i10) {
        K().inflate(i10, J());
    }

    public void g() {
        ActionMenuView actionMenuView = this.f2598a;
        if (actionMenuView != null) {
            actionMenuView.f0();
        }
    }

    public boolean g0() {
        return this.f2628y2;
    }

    void h() {
        if (this.f2605h == null) {
            AppCompatImageButton appCompatImageButton = new AppCompatImageButton(getContext(), null, a.b.T3);
            this.f2605h = appCompatImageButton;
            appCompatImageButton.setImageDrawable(this.f2603f);
            this.f2605h.setContentDescription(this.f2604g);
            LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            layoutParamsGenerateDefaultLayoutParams.f1542a = (this.f2611n & org.objectweb.asm.w.Y1) | androidx.core.view.f0.f43904b;
            layoutParamsGenerateDefaultLayoutParams.f2634b = 2;
            this.f2605h.setLayoutParams(layoutParamsGenerateDefaultLayoutParams);
            this.f2605h.setOnClickListener(new d());
        }
    }

    public boolean h1() {
        ActionMenuView actionMenuView = this.f2598a;
        return actionMenuView != null && actionMenuView.C0();
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public boolean i0() {
        ActionMenuView actionMenuView = this.f2598a;
        return actionMenuView != null && actionMenuView.p0();
    }

    void i1() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherA = e.a(this);
            boolean z10 = d0() && onBackInvokedDispatcherA != null && isAttachedToWindow() && this.f2628y2;
            if (z10 && this.f2626x2 == null) {
                if (this.f2624w2 == null) {
                    this.f2624w2 = e.b(new Runnable() { // from class: androidx.appcompat.widget.x1
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f3095a.f();
                        }
                    });
                }
                e.c(onBackInvokedDispatcherA, this.f2624w2);
                this.f2626x2 = onBackInvokedDispatcherA;
                return;
            }
            if (z10 || (onBackInvokedDispatcher = this.f2626x2) == null) {
                return;
            }
            e.d(onBackInvokedDispatcher, this.f2624w2);
            this.f2626x2 = null;
        }
    }

    @Override // androidx.core.view.n0
    @androidx.annotation.l0
    public void invalidateMenu() {
        ArrayList<MenuItem> arrayList = this.H;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            MenuItem menuItem = arrayList.get(i10);
            i10++;
            J().removeItem(menuItem.getItemId());
        }
        p0();
    }

    public boolean j0() {
        ActionMenuView actionMenuView = this.f2598a;
        return actionMenuView != null && actionMenuView.q0();
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public boolean k0() {
        Layout layout;
        TextView textView = this.f2599b;
        if (textView == null || (layout = textView.getLayout()) == null) {
            return false;
        }
        int lineCount = layout.getLineCount();
        for (int i10 = 0; i10 < lineCount; i10++) {
            if (layout.getEllipsisCount(i10) > 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        i1();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f2630z2);
        i1();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.C = false;
        }
        if (!this.C) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.C = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.C = false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0298 A[LOOP:0: B:104:0x0296->B:105:0x0298, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02b6 A[LOOP:1: B:107:0x02b4->B:108:0x02b6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02ed A[LOOP:2: B:116:0x02eb->B:117:0x02ed, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x021e  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int iL0;
        int iM0;
        int iMax;
        boolean zG1;
        boolean zG12;
        boolean z11;
        int measuredHeight;
        int i14;
        int paddingTop;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int size;
        int iL02;
        int i20;
        int size2;
        int i21;
        int i22;
        int size3;
        boolean z12 = getLayoutDirection() == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i23 = width - paddingRight;
        int[] iArr = this.F;
        iArr[1] = 0;
        iArr[0] = 0;
        int iJ0 = androidx.core.view.y1.j0(this);
        int iMin = iJ0 >= 0 ? Math.min(iJ0, i13 - i11) : 0;
        if (!g1(this.f2601d)) {
            iL0 = paddingLeft;
        } else {
            if (z12) {
                iM0 = m0(this.f2601d, i23, iArr, iMin);
                iL0 = paddingLeft;
                if (g1(this.f2605h)) {
                    if (z12) {
                        iM0 = m0(this.f2605h, iM0, iArr, iMin);
                    } else {
                        iL0 = l0(this.f2605h, iL0, iArr, iMin);
                    }
                }
                if (g1(this.f2598a)) {
                    if (z12) {
                        iL0 = l0(this.f2598a, iL0, iArr, iMin);
                    } else {
                        iM0 = m0(this.f2598a, iM0, iArr, iMin);
                    }
                }
                int iC = C();
                int iD = D();
                iArr[0] = Math.max(0, iC - iL0);
                iArr[1] = Math.max(0, iD - (i23 - iM0));
                iMax = Math.max(iL0, iC);
                int iMin2 = Math.min(iM0, i23 - iD);
                if (g1(this.f2606i)) {
                    if (z12) {
                        iMin2 = m0(this.f2606i, iMin2, iArr, iMin);
                    } else {
                        iMax = l0(this.f2606i, iMax, iArr, iMin);
                    }
                }
                if (g1(this.f2602e)) {
                    if (z12) {
                        iMin2 = m0(this.f2602e, iMin2, iArr, iMin);
                    } else {
                        iMax = l0(this.f2602e, iMax, iArr, iMin);
                    }
                }
                zG1 = g1(this.f2599b);
                zG12 = g1(this.f2600c);
                if (zG1) {
                    z11 = z12;
                    measuredHeight = 0;
                } else {
                    LayoutParams layoutParams = (LayoutParams) this.f2599b.getLayoutParams();
                    z11 = z12;
                    measuredHeight = this.f2599b.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                }
                if (!zG12) {
                    LayoutParams layoutParams2 = (LayoutParams) this.f2600c.getLayoutParams();
                    measuredHeight = this.f2600c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin + measuredHeight;
                }
                if (!zG1 || zG12) {
                    TextView textView = !zG1 ? this.f2599b : this.f2600c;
                    TextView textView2 = !zG12 ? this.f2600c : this.f2599b;
                    LayoutParams layoutParams3 = (LayoutParams) textView.getLayoutParams();
                    LayoutParams layoutParams4 = (LayoutParams) textView2.getLayoutParams();
                    int i24 = measuredHeight;
                    boolean z13 = (zG1 && this.f2599b.getMeasuredWidth() > 0) || (zG12 && this.f2600c.getMeasuredWidth() > 0);
                    i14 = this.f2623w & org.objectweb.asm.w.Y1;
                    int i25 = iMax;
                    if (i14 == 48) {
                        paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin + this.f2618r;
                    } else if (i14 != 80) {
                        int iMax2 = (((height - paddingTop2) - paddingBottom) - i24) / 2;
                        int i26 = ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin;
                        int i27 = this.f2618r;
                        if (iMax2 < i26 + i27) {
                            iMax2 = i26 + i27;
                        } else {
                            int i28 = (((height - paddingBottom) - i24) - iMax2) - paddingTop2;
                            int i29 = ((ViewGroup.MarginLayoutParams) layoutParams3).bottomMargin;
                            int i30 = this.f2619s;
                            if (i28 < i29 + i30) {
                                iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin + i30) - i28));
                            }
                        }
                        paddingTop = paddingTop2 + iMax2;
                    } else {
                        paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin) - this.f2619s) - i24;
                    }
                    if (z11) {
                        int i31 = (z13 ? this.f2613p : 0) - iArr[1];
                        iMin2 -= Math.max(0, i31);
                        iArr[1] = Math.max(0, -i31);
                        if (zG1) {
                            LayoutParams layoutParams5 = (LayoutParams) this.f2599b.getLayoutParams();
                            int measuredWidth = iMin2 - this.f2599b.getMeasuredWidth();
                            int measuredHeight2 = this.f2599b.getMeasuredHeight() + paddingTop;
                            this.f2599b.layout(measuredWidth, paddingTop, iMin2, measuredHeight2);
                            i18 = measuredWidth - this.f2617q;
                            paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) layoutParams5).bottomMargin;
                        } else {
                            i18 = iMin2;
                        }
                        if (zG12) {
                            int i32 = paddingTop + ((ViewGroup.MarginLayoutParams) ((LayoutParams) this.f2600c.getLayoutParams())).topMargin;
                            this.f2600c.layout(iMin2 - this.f2600c.getMeasuredWidth(), i32, iMin2, this.f2600c.getMeasuredHeight() + i32);
                            i19 = iMin2 - this.f2617q;
                        } else {
                            i19 = iMin2;
                        }
                        if (z13) {
                            iMin2 = Math.min(i18, i19);
                        }
                        iMax = i25;
                        i15 = 0;
                    } else {
                        i15 = 0;
                        int i33 = (z13 ? this.f2613p : 0) - iArr[0];
                        iMax = Math.max(0, i33) + i25;
                        iArr[0] = Math.max(0, -i33);
                        if (zG1) {
                            LayoutParams layoutParams6 = (LayoutParams) this.f2599b.getLayoutParams();
                            int measuredWidth2 = this.f2599b.getMeasuredWidth() + iMax;
                            int measuredHeight3 = this.f2599b.getMeasuredHeight() + paddingTop;
                            this.f2599b.layout(iMax, paddingTop, measuredWidth2, measuredHeight3);
                            i16 = measuredWidth2 + this.f2617q;
                            paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) layoutParams6).bottomMargin;
                        } else {
                            i16 = iMax;
                        }
                        if (zG12) {
                            int i34 = paddingTop + ((ViewGroup.MarginLayoutParams) ((LayoutParams) this.f2600c.getLayoutParams())).topMargin;
                            int measuredWidth3 = this.f2600c.getMeasuredWidth() + iMax;
                            this.f2600c.layout(iMax, i34, measuredWidth3, this.f2600c.getMeasuredHeight() + i34);
                            i17 = measuredWidth3 + this.f2617q;
                        } else {
                            i17 = iMax;
                        }
                        if (z13) {
                            iMax = Math.max(i16, i17);
                        }
                    }
                } else {
                    i15 = 0;
                }
                b(this.D, 3);
                size = this.D.size();
                iL02 = iMax;
                for (i20 = i15; i20 < size; i20++) {
                    iL02 = l0(this.D.get(i20), iL02, iArr, iMin);
                }
                b(this.D, 5);
                size2 = this.D.size();
                for (i21 = i15; i21 < size2; i21++) {
                    iMin2 = m0(this.D.get(i21), iMin2, iArr, iMin);
                }
                b(this.D, 1);
                int iB0 = b0(this.D, iArr);
                i22 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (iB0 / 2);
                int i35 = iB0 + i22;
                if (i22 >= iL02) {
                    iL02 = i35 > iMin2 ? i22 - (i35 - iMin2) : i22;
                }
                size3 = this.D.size();
                while (i15 < size3) {
                    iL02 = l0(this.D.get(i15), iL02, iArr, iMin);
                    i15++;
                }
                this.D.clear();
            }
            iL0 = l0(this.f2601d, paddingLeft, iArr, iMin);
        }
        iM0 = i23;
        if (g1(this.f2605h)) {
        }
        if (g1(this.f2598a)) {
        }
        int iC2 = C();
        int iD2 = D();
        iArr[0] = Math.max(0, iC2 - iL0);
        iArr[1] = Math.max(0, iD2 - (i23 - iM0));
        iMax = Math.max(iL0, iC2);
        int iMin22 = Math.min(iM0, i23 - iD2);
        if (g1(this.f2606i)) {
        }
        if (g1(this.f2602e)) {
        }
        zG1 = g1(this.f2599b);
        zG12 = g1(this.f2600c);
        if (zG1) {
        }
        if (!zG12) {
        }
        if (zG1) {
            if (!zG1) {
            }
            if (!zG12) {
            }
            LayoutParams layoutParams32 = (LayoutParams) textView.getLayoutParams();
            LayoutParams layoutParams42 = (LayoutParams) textView2.getLayoutParams();
            int i242 = measuredHeight;
            if (zG1) {
                i14 = this.f2623w & org.objectweb.asm.w.Y1;
                int i252 = iMax;
                if (i14 == 48) {
                }
                if (z11) {
                }
            } else {
                i14 = this.f2623w & org.objectweb.asm.w.Y1;
                int i2522 = iMax;
                if (i14 == 48) {
                }
                if (z11) {
                }
            }
        }
        b(this.D, 3);
        size = this.D.size();
        iL02 = iMax;
        while (i20 < size) {
        }
        b(this.D, 5);
        size2 = this.D.size();
        while (i21 < size2) {
        }
        b(this.D, 1);
        int iB02 = b0(this.D, iArr);
        i22 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (iB02 / 2);
        int i352 = iB02 + i22;
        if (i22 >= iL02) {
        }
        size3 = this.D.size();
        while (i15 < size3) {
        }
        this.D.clear();
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int measuredWidth;
        int iMax;
        int iCombineMeasuredStates;
        int measuredWidth2;
        int[] iArr;
        int iMax2;
        int iCombineMeasuredStates2;
        int measuredHeight;
        int[] iArr2 = this.F;
        boolean zB = k2.b(this);
        int i12 = !zB ? 1 : 0;
        if (g1(this.f2601d)) {
            o0(this.f2601d, i10, 0, i11, 0, this.f2612o);
            measuredWidth = this.f2601d.getMeasuredWidth() + G(this.f2601d);
            iMax = Math.max(0, this.f2601d.getMeasuredHeight() + a0(this.f2601d));
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.f2601d.getMeasuredState());
        } else {
            measuredWidth = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (g1(this.f2605h)) {
            o0(this.f2605h, i10, 0, i11, 0, this.f2612o);
            measuredWidth = this.f2605h.getMeasuredWidth() + G(this.f2605h);
            iMax = Math.max(iMax, this.f2605h.getMeasuredHeight() + a0(this.f2605h));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f2605h.getMeasuredState());
        }
        int iE = E();
        int iMax3 = Math.max(iE, measuredWidth);
        iArr2[zB ? 1 : 0] = Math.max(0, iE - measuredWidth);
        if (g1(this.f2598a)) {
            o0(this.f2598a, i10, iMax3, i11, 0, this.f2612o);
            measuredWidth2 = this.f2598a.getMeasuredWidth() + G(this.f2598a);
            iMax = Math.max(iMax, this.f2598a.getMeasuredHeight() + a0(this.f2598a));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f2598a.getMeasuredState());
        } else {
            measuredWidth2 = 0;
        }
        int iB = B();
        int iMax4 = iMax3 + Math.max(iB, measuredWidth2);
        iArr2[i12] = Math.max(0, iB - measuredWidth2);
        if (g1(this.f2606i)) {
            iArr = iArr2;
            iMax4 += n0(this.f2606i, i10, iMax4, i11, 0, iArr);
            iMax = Math.max(iMax, this.f2606i.getMeasuredHeight() + a0(this.f2606i));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f2606i.getMeasuredState());
        } else {
            iArr = iArr2;
        }
        if (g1(this.f2602e)) {
            iMax4 += n0(this.f2602e, i10, iMax4, i11, 0, iArr);
            iMax = Math.max(iMax, this.f2602e.getMeasuredHeight() + a0(this.f2602e));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f2602e.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (((LayoutParams) childAt.getLayoutParams()).f2634b == 0 && g1(childAt)) {
                iMax4 += n0(childAt, i10, iMax4, i11, 0, iArr);
                int iMax5 = Math.max(iMax, childAt.getMeasuredHeight() + a0(childAt));
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                iMax = iMax5;
            } else {
                iMax4 = iMax4;
            }
        }
        int i14 = iMax4;
        int i15 = this.f2618r + this.f2619s;
        int i16 = this.f2613p + this.f2617q;
        if (g1(this.f2599b)) {
            n0(this.f2599b, i10, i14 + i16, i11, i15, iArr);
            int measuredWidth3 = this.f2599b.getMeasuredWidth() + G(this.f2599b);
            int measuredHeight2 = this.f2599b.getMeasuredHeight() + a0(this.f2599b);
            iMax2 = measuredWidth3;
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f2599b.getMeasuredState());
            measuredHeight = measuredHeight2;
        } else {
            iMax2 = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            measuredHeight = 0;
        }
        if (g1(this.f2600c)) {
            iMax2 = Math.max(iMax2, n0(this.f2600c, i10, i14 + i16, i11, i15 + measuredHeight, iArr));
            measuredHeight += this.f2600c.getMeasuredHeight() + a0(this.f2600c);
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f2600c.getMeasuredState());
        }
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + i14 + iMax2, getSuggestedMinimumWidth()), i10, (-16777216) & iCombineMeasuredStates2), f1() ? 0 : View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + Math.max(iMax, measuredHeight), getSuggestedMinimumHeight()), i11, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.a());
        ActionMenuView actionMenuView = this.f2598a;
        androidx.appcompat.view.menu.h hVarU0 = actionMenuView != null ? actionMenuView.u0() : null;
        int i10 = savedState.f2635c;
        if (i10 != 0 && this.f2614p0 != null && hVarU0 != null && (menuItemFindItem = hVarU0.findItem(i10)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (savedState.f2636d) {
            q0();
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        i();
        this.f2620t.f(i10 == 1);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        androidx.appcompat.view.menu.k kVar;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        f fVar = this.f2614p0;
        if (fVar != null && (kVar = fVar.f2642b) != null) {
            savedState.f2635c = kVar.getItemId();
        }
        savedState.f2636d = j0();
        return savedState;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.B = false;
        }
        if (!this.B) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.B = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.B = false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams ? new LayoutParams((LayoutParams) layoutParams) : layoutParams instanceof ActionBar.LayoutParams ? new LayoutParams((ActionBar.LayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    void r0() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (((LayoutParams) childAt.getLayoutParams()).f2634b != 2 && childAt != this.f2598a) {
                removeViewAt(childCount);
                this.E.add(childAt);
            }
        }
    }

    @Override // androidx.core.view.n0
    @androidx.annotation.l0
    public void removeMenuProvider(@androidx.annotation.o0 androidx.core.view.t0 t0Var) {
        this.G.j(t0Var);
    }

    public void s0(boolean z10) {
        if (this.f2628y2 != z10) {
            this.f2628y2 = z10;
            i1();
        }
    }

    @androidx.annotation.q0
    public CharSequence t() {
        ImageButton imageButton = this.f2605h;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public void t0(@androidx.annotation.g1 int i10) {
        u0(i10 != 0 ? getContext().getText(i10) : null);
    }

    @androidx.annotation.q0
    public Drawable u() {
        ImageButton imageButton = this.f2605h;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public void u0(@androidx.annotation.q0 CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            h();
        }
        ImageButton imageButton = this.f2605h;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public int v() {
        l1 l1Var = this.f2620t;
        if (l1Var != null) {
            return l1Var.a();
        }
        return 0;
    }

    public void v0(@androidx.annotation.v int i10) {
        w0(e.a.b(getContext(), i10));
    }

    public int w() {
        int i10 = this.f2622v;
        return i10 != Integer.MIN_VALUE ? i10 : v();
    }

    public void w0(@androidx.annotation.q0 Drawable drawable) {
        if (drawable != null) {
            h();
            this.f2605h.setImageDrawable(drawable);
        } else {
            ImageButton imageButton = this.f2605h;
            if (imageButton != null) {
                imageButton.setImageDrawable(this.f2603f);
            }
        }
    }

    public int x() {
        l1 l1Var = this.f2620t;
        if (l1Var != null) {
            return l1Var.b();
        }
        return 0;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void x0(boolean z10) {
        this.f2616p2 = z10;
        requestLayout();
    }

    public int y() {
        l1 l1Var = this.f2620t;
        if (l1Var != null) {
            return l1Var.c();
        }
        return 0;
    }

    public void y0(int i10) {
        if (i10 < 0) {
            i10 = Integer.MIN_VALUE;
        }
        if (i10 != this.f2622v) {
            this.f2622v = i10;
            if (N() != null) {
                requestLayout();
            }
        }
    }

    public int z() {
        l1 l1Var = this.f2620t;
        if (l1Var != null) {
            return l1Var.d();
        }
        return 0;
    }

    public void z0(int i10) {
        if (i10 < 0) {
            i10 = Integer.MIN_VALUE;
        }
        if (i10 != this.f2621u) {
            this.f2621u = i10;
            if (N() != null) {
                requestLayout();
            }
        }
    }

    public static class LayoutParams extends ActionBar.LayoutParams {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final int f2631c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final int f2632d = 1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final int f2633e = 2;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f2634b;

        public LayoutParams(@androidx.annotation.o0 Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2634b = 0;
        }

        void a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }

        public LayoutParams(int i10, int i11) {
            super(i10, i11);
            this.f2634b = 0;
            this.f1542a = NavigationBarView.f79952q;
        }

        public LayoutParams(int i10, int i11, int i12) {
            super(i10, i11);
            this.f2634b = 0;
            this.f1542a = i12;
        }

        public LayoutParams(int i10) {
            this(-2, -1, i10);
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ActionBar.LayoutParams) layoutParams);
            this.f2634b = 0;
            this.f2634b = layoutParams.f2634b;
        }

        public LayoutParams(ActionBar.LayoutParams layoutParams) {
            super(layoutParams);
            this.f2634b = 0;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f2634b = 0;
            a(marginLayoutParams);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f2634b = 0;
        }
    }

    public Toolbar(@androidx.annotation.o0 Context context, @androidx.annotation.q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.b.U3);
    }

    @Override // androidx.core.view.n0
    @androidx.annotation.l0
    public void addMenuProvider(@androidx.annotation.o0 androidx.core.view.t0 t0Var, @androidx.annotation.o0 androidx.lifecycle.o0 o0Var) {
        this.G.d(t0Var, o0Var);
    }

    public Toolbar(@androidx.annotation.o0 Context context, @androidx.annotation.q0 AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f2623w = NavigationBarView.f79952q;
        this.D = new ArrayList<>();
        this.E = new ArrayList<>();
        this.F = new int[2];
        this.G = new androidx.core.view.q0(new Runnable() { // from class: androidx.appcompat.widget.y1
            @Override // java.lang.Runnable
            public final void run() {
                this.f3101a.invalidateMenu();
            }
        });
        this.H = new ArrayList<>();
        this.L = new a();
        this.f2630z2 = new b();
        w1 w1VarG = w1.G(getContext(), attributeSet, a.m.f96274t6, i10, 0);
        androidx.core.view.y1.G1(this, context, a.m.f96274t6, attributeSet, w1VarG.B(), i10, 0);
        this.f2609l = w1VarG.u(a.m.W6, 0);
        this.f2610m = w1VarG.u(a.m.N6, 0);
        this.f2623w = w1VarG.p(a.m.f96282u6, this.f2623w);
        this.f2611n = w1VarG.p(a.m.f96298w6, 48);
        int iF = w1VarG.f(a.m.Q6, 0);
        iF = w1VarG.C(a.m.V6) ? w1VarG.f(a.m.V6, iF) : iF;
        this.f2619s = iF;
        this.f2618r = iF;
        this.f2617q = iF;
        this.f2613p = iF;
        int iF2 = w1VarG.f(a.m.T6, -1);
        if (iF2 >= 0) {
            this.f2613p = iF2;
        }
        int iF3 = w1VarG.f(a.m.S6, -1);
        if (iF3 >= 0) {
            this.f2617q = iF3;
        }
        int iF4 = w1VarG.f(a.m.U6, -1);
        if (iF4 >= 0) {
            this.f2618r = iF4;
        }
        int iF5 = w1VarG.f(a.m.R6, -1);
        if (iF5 >= 0) {
            this.f2619s = iF5;
        }
        this.f2612o = w1VarG.g(a.m.H6, -1);
        int iF6 = w1VarG.f(a.m.D6, Integer.MIN_VALUE);
        int iF7 = w1VarG.f(a.m.f96322z6, Integer.MIN_VALUE);
        int iG = w1VarG.g(a.m.B6, 0);
        int iG2 = w1VarG.g(a.m.C6, 0);
        i();
        this.f2620t.e(iG, iG2);
        if (iF6 != Integer.MIN_VALUE || iF7 != Integer.MIN_VALUE) {
            this.f2620t.g(iF6, iF7);
        }
        this.f2621u = w1VarG.f(a.m.E6, Integer.MIN_VALUE);
        this.f2622v = w1VarG.f(a.m.A6, Integer.MIN_VALUE);
        this.f2603f = w1VarG.h(a.m.f96314y6);
        this.f2604g = w1VarG.x(a.m.f96306x6);
        CharSequence charSequenceX = w1VarG.x(a.m.P6);
        if (!TextUtils.isEmpty(charSequenceX)) {
            W0(charSequenceX);
        }
        CharSequence charSequenceX2 = w1VarG.x(a.m.M6);
        if (!TextUtils.isEmpty(charSequenceX2)) {
            R0(charSequenceX2);
        }
        this.f2607j = getContext();
        P0(w1VarG.u(a.m.L6, 0));
        Drawable drawableH = w1VarG.h(a.m.K6);
        if (drawableH != null) {
            L0(drawableH);
        }
        CharSequence charSequenceX3 = w1VarG.x(a.m.J6);
        if (!TextUtils.isEmpty(charSequenceX3)) {
            J0(charSequenceX3);
        }
        Drawable drawableH2 = w1VarG.h(a.m.F6);
        if (drawableH2 != null) {
            D0(drawableH2);
        }
        CharSequence charSequenceX4 = w1VarG.x(a.m.G6);
        if (!TextUtils.isEmpty(charSequenceX4)) {
            F0(charSequenceX4);
        }
        if (w1VarG.C(a.m.X6)) {
            e1(w1VarG.d(a.m.X6));
        }
        if (w1VarG.C(a.m.O6)) {
            U0(w1VarG.d(a.m.O6));
        }
        if (w1VarG.C(a.m.I6)) {
            f0(w1VarG.u(a.m.I6, 0));
        }
        w1VarG.I();
    }

    @Override // androidx.core.view.n0
    @SuppressLint({"LambdaLast"})
    @androidx.annotation.l0
    public void addMenuProvider(@androidx.annotation.o0 androidx.core.view.t0 t0Var, @androidx.annotation.o0 androidx.lifecycle.o0 o0Var, @androidx.annotation.o0 d0.b bVar) {
        this.G.e(t0Var, o0Var, bVar);
    }
}