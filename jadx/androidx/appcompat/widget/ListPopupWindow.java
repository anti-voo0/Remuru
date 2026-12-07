package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.annotation.c1;
import d.a;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class ListPopupWindow implements androidx.appcompat.view.menu.r {
    private static final String G = "ListPopupWindow";
    private static final boolean H = false;
    static final int I = 250;
    private static Method L = null;
    private static Method M = null;
    private static Method Q = null;
    public static final int Q1 = 1;
    public static final int X = 0;
    public static final int Y = 1;
    public static final int Z = -1;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final int f2451p0 = -2;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public static final int f2452p1 = 0;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    public static final int f2453p2 = 2;
    private Runnable A;
    final Handler B;
    private final Rect C;
    private Rect D;
    private boolean E;
    PopupWindow F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f2454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ListAdapter f2455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    u0 f2456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2457d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2458e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f2459f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f2460g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f2461h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f2462i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f2463j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f2464k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f2465l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f2466m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f2467n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f2468o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View f2469p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f2470q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private DataSetObserver f2471r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View f2472s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Drawable f2473t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private AdapterView.OnItemClickListener f2474u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private AdapterView.OnItemSelectedListener f2475v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final j f2476w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final i f2477x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final h f2478y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final f f2479z;

    class a extends x0 {
        a(View view) {
            super(view);
        }

        @Override // androidx.appcompat.widget.x0
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public ListPopupWindow b() {
            return ListPopupWindow.this;
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            View viewV = ListPopupWindow.this.v();
            if (viewV == null || viewV.getWindowToken() == null) {
                return;
            }
            ListPopupWindow.this.a();
        }
    }

    class c implements AdapterView.OnItemSelectedListener {
        c() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
            u0 u0Var;
            if (i10 == -1 || (u0Var = ListPopupWindow.this.f2456c) == null) {
                return;
            }
            u0Var.j(false);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    @androidx.annotation.x0(24)
    static class d {
        private d() {
        }

        @androidx.annotation.u
        static int a(PopupWindow popupWindow, View view, int i10, boolean z10) {
            return popupWindow.getMaxAvailableHeight(view, i10, z10);
        }
    }

    @androidx.annotation.x0(29)
    static class e {
        private e() {
        }

        @androidx.annotation.u
        static void a(PopupWindow popupWindow, Rect rect) {
            popupWindow.setEpicenterBounds(rect);
        }

        @androidx.annotation.u
        static void b(PopupWindow popupWindow, boolean z10) {
            popupWindow.setIsClippedToScreen(z10);
        }
    }

    private class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ListPopupWindow.this.s();
        }
    }

    private class g extends DataSetObserver {
        g() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (ListPopupWindow.this.c()) {
                ListPopupWindow.this.a();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            ListPopupWindow.this.dismiss();
        }
    }

    private class h implements AbsListView.OnScrollListener {
        h() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i10, int i11, int i12) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i10) {
            if (i10 != 1 || ListPopupWindow.this.K() || ListPopupWindow.this.F.getContentView() == null) {
                return;
            }
            ListPopupWindow listPopupWindow = ListPopupWindow.this;
            listPopupWindow.B.removeCallbacks(listPopupWindow.f2476w);
            ListPopupWindow.this.f2476w.run();
        }
    }

    private class i implements View.OnTouchListener {
        i() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x10 = (int) motionEvent.getX();
            int y10 = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = ListPopupWindow.this.F) != null && popupWindow.isShowing() && x10 >= 0 && x10 < ListPopupWindow.this.F.getWidth() && y10 >= 0 && y10 < ListPopupWindow.this.F.getHeight()) {
                ListPopupWindow listPopupWindow = ListPopupWindow.this;
                listPopupWindow.B.postDelayed(listPopupWindow.f2476w, 250L);
                return false;
            }
            if (action != 1) {
                return false;
            }
            ListPopupWindow listPopupWindow2 = ListPopupWindow.this;
            listPopupWindow2.B.removeCallbacks(listPopupWindow2.f2476w);
            return false;
        }
    }

    private class j implements Runnable {
        j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            u0 u0Var = ListPopupWindow.this.f2456c;
            if (u0Var == null || !u0Var.isAttachedToWindow() || ListPopupWindow.this.f2456c.getCount() <= ListPopupWindow.this.f2456c.getChildCount()) {
                return;
            }
            int childCount = ListPopupWindow.this.f2456c.getChildCount();
            ListPopupWindow listPopupWindow = ListPopupWindow.this;
            if (childCount <= listPopupWindow.f2468o) {
                listPopupWindow.F.setInputMethodMode(2);
                ListPopupWindow.this.a();
            }
        }
    }

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                L = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
            }
            try {
                Q = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
            }
        }
    }

    public ListPopupWindow(@androidx.annotation.o0 Context context) {
        this(context, null, a.b.Z1);
    }

    private int A(View view, int i10, boolean z10) {
        return d.a(this.F, view, i10, z10);
    }

    private static boolean I(int i10) {
        return i10 == 66 || i10 == 23;
    }

    private void R() {
        View view = this.f2469p;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f2469p);
            }
        }
    }

    private void i0(boolean z10) {
        if (Build.VERSION.SDK_INT > 28) {
            e.b(this.F, z10);
            return;
        }
        Method method = L;
        if (method != null) {
            try {
                method.invoke(this.F, Boolean.valueOf(z10));
            } catch (Exception unused) {
            }
        }
    }

    private int r() {
        int measuredHeight;
        int i10;
        int iMakeMeasureSpec;
        View view;
        int i11;
        if (this.f2456c == null) {
            Context context = this.f2454a;
            this.A = new b();
            u0 u0VarU = u(context, !this.E);
            this.f2456c = u0VarU;
            Drawable drawable = this.f2473t;
            if (drawable != null) {
                u0VarU.setSelector(drawable);
            }
            this.f2456c.setAdapter(this.f2455b);
            this.f2456c.setOnItemClickListener(this.f2474u);
            this.f2456c.setFocusable(true);
            this.f2456c.setFocusableInTouchMode(true);
            this.f2456c.setOnItemSelectedListener(new c());
            this.f2456c.setOnScrollListener(this.f2478y);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f2475v;
            if (onItemSelectedListener != null) {
                this.f2456c.setOnItemSelectedListener(onItemSelectedListener);
            }
            u0 u0Var = this.f2456c;
            View view2 = this.f2469p;
            if (view2 != null) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
                int i12 = this.f2470q;
                if (i12 == 0) {
                    linearLayout.addView(view2);
                    linearLayout.addView(u0Var, layoutParams);
                } else if (i12 == 1) {
                    linearLayout.addView(u0Var, layoutParams);
                    linearLayout.addView(view2);
                }
                int i13 = this.f2458e;
                if (i13 >= 0) {
                    i11 = Integer.MIN_VALUE;
                } else {
                    i13 = 0;
                    i11 = 0;
                }
                view2.measure(View.MeasureSpec.makeMeasureSpec(i13, i11), 0);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                measuredHeight = view2.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin;
                view = linearLayout;
            } else {
                measuredHeight = 0;
                view = u0Var;
            }
            this.F.setContentView(view);
        } else {
            View view3 = this.f2469p;
            if (view3 != null) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) view3.getLayoutParams();
                measuredHeight = view3.getMeasuredHeight() + layoutParams3.topMargin + layoutParams3.bottomMargin;
            } else {
                measuredHeight = 0;
            }
        }
        Drawable background = this.F.getBackground();
        if (background != null) {
            background.getPadding(this.C);
            Rect rect = this.C;
            int i14 = rect.top;
            i10 = rect.bottom + i14;
            if (!this.f2462i) {
                this.f2460g = -i14;
            }
        } else {
            this.C.setEmpty();
            i10 = 0;
        }
        int iA = d.a(this.F, v(), this.f2460g, this.F.getInputMethodMode() == 2);
        if (this.f2466m || this.f2457d == -1) {
            return iA + i10;
        }
        int i15 = this.f2458e;
        if (i15 == -2) {
            int i16 = this.f2454a.getResources().getDisplayMetrics().widthPixels;
            Rect rect2 = this.C;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16 - (rect2.left + rect2.right), Integer.MIN_VALUE);
        } else if (i15 != -1) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
        } else {
            int i17 = this.f2454a.getResources().getDisplayMetrics().widthPixels;
            Rect rect3 = this.C;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i17 - (rect3.left + rect3.right), 1073741824);
        }
        int iE = this.f2456c.e(iMakeMeasureSpec, 0, -1, iA - measuredHeight, -1);
        if (iE > 0) {
            measuredHeight += this.f2456c.getPaddingBottom() + this.f2456c.getPaddingTop() + i10;
        }
        return iE + measuredHeight;
    }

    public int B() {
        return this.f2470q;
    }

    @androidx.annotation.q0
    public Object C() {
        if (c()) {
            return this.f2456c.getSelectedItem();
        }
        return null;
    }

    public long D() {
        if (c()) {
            return this.f2456c.getSelectedItemId();
        }
        return Long.MIN_VALUE;
    }

    public int E() {
        if (c()) {
            return this.f2456c.getSelectedItemPosition();
        }
        return -1;
    }

    @androidx.annotation.q0
    public View F() {
        if (c()) {
            return this.f2456c.getSelectedView();
        }
        return null;
    }

    public int G() {
        return this.F.getSoftInputMode();
    }

    public int H() {
        return this.f2458e;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public boolean J() {
        return this.f2466m;
    }

    public boolean K() {
        return this.F.getInputMethodMode() == 2;
    }

    public boolean L() {
        return this.E;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00a2 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean M(int i10, @androidx.annotation.o0 KeyEvent keyEvent) {
        int iD;
        int count;
        if (c() && i10 != 62 && (this.f2456c.getSelectedItemPosition() >= 0 || !I(i10))) {
            int selectedItemPosition = this.f2456c.getSelectedItemPosition();
            boolean zIsAboveAnchor = this.F.isAboveAnchor();
            ListAdapter listAdapter = this.f2455b;
            if (listAdapter != null) {
                boolean zAreAllItemsEnabled = listAdapter.areAllItemsEnabled();
                iD = zAreAllItemsEnabled ? 0 : this.f2456c.d(0, true);
                count = zAreAllItemsEnabled ? listAdapter.getCount() - 1 : this.f2456c.d(listAdapter.getCount() - 1, false);
            } else {
                iD = Integer.MAX_VALUE;
                count = Integer.MIN_VALUE;
            }
            if ((!zIsAboveAnchor && i10 == 19 && selectedItemPosition <= iD) || (zIsAboveAnchor && i10 == 20 && selectedItemPosition >= count)) {
                s();
                this.F.setInputMethodMode(1);
                a();
                return true;
            }
            this.f2456c.j(false);
            if (this.f2456c.onKeyDown(i10, keyEvent)) {
                this.F.setInputMethodMode(2);
                this.f2456c.requestFocusFromTouch();
                a();
                if (i10 == 19 || i10 == 20 || i10 == 23 || i10 == 66) {
                    return true;
                }
            } else if (zIsAboveAnchor || i10 != 20 ? !zIsAboveAnchor || i10 != 19 || selectedItemPosition != iD : selectedItemPosition != count) {
            }
        }
        return false;
    }

    public boolean N(int i10, @androidx.annotation.o0 KeyEvent keyEvent) {
        if (i10 != 4 || !c()) {
            return false;
        }
        View view = this.f2472s;
        if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
            KeyEvent.DispatcherState keyDispatcherState = view.getKeyDispatcherState();
            if (keyDispatcherState != null) {
                keyDispatcherState.startTracking(keyEvent, this);
            }
            return true;
        }
        if (keyEvent.getAction() != 1) {
            return false;
        }
        KeyEvent.DispatcherState keyDispatcherState2 = view.getKeyDispatcherState();
        if (keyDispatcherState2 != null) {
            keyDispatcherState2.handleUpEvent(keyEvent);
        }
        if (!keyEvent.isTracking() || keyEvent.isCanceled()) {
            return false;
        }
        dismiss();
        return true;
    }

    public boolean O(int i10, @androidx.annotation.o0 KeyEvent keyEvent) {
        if (!c() || this.f2456c.getSelectedItemPosition() < 0) {
            return false;
        }
        boolean zOnKeyUp = this.f2456c.onKeyUp(i10, keyEvent);
        if (zOnKeyUp && I(i10)) {
            dismiss();
        }
        return zOnKeyUp;
    }

    public boolean P(int i10) {
        if (!c()) {
            return false;
        }
        if (this.f2474u == null) {
            return true;
        }
        u0 u0Var = this.f2456c;
        this.f2474u.onItemClick(u0Var, u0Var.getChildAt(i10 - u0Var.getFirstVisiblePosition()), i10, u0Var.getAdapter().getItemId(i10));
        return true;
    }

    public void Q() {
        this.B.post(this.A);
    }

    public void S(@androidx.annotation.q0 View view) {
        this.f2472s = view;
    }

    public void T(@androidx.annotation.h1 int i10) {
        this.F.setAnimationStyle(i10);
    }

    public void U(int i10) {
        Drawable background = this.F.getBackground();
        if (background == null) {
            n0(i10);
            return;
        }
        background.getPadding(this.C);
        Rect rect = this.C;
        this.f2458e = rect.left + rect.right + i10;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void V(boolean z10) {
        this.f2466m = z10;
    }

    public void W(int i10) {
        this.f2465l = i10;
    }

    public void X(@androidx.annotation.q0 Rect rect) {
        this.D = rect != null ? new Rect(rect) : null;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void Y(boolean z10) {
        this.f2467n = z10;
    }

    public void Z(int i10) {
        if (i10 < 0 && -2 != i10 && -1 != i10) {
            throw new IllegalArgumentException("Invalid height. Must be a positive value, MATCH_PARENT, or WRAP_CONTENT.");
        }
        this.f2457d = i10;
    }

    @Override // androidx.appcompat.view.menu.r
    public void a() {
        int iR = r();
        boolean zK = K();
        this.F.setWindowLayoutType(this.f2461h);
        if (this.F.isShowing()) {
            if (v().isAttachedToWindow()) {
                int width = this.f2458e;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = v().getWidth();
                }
                int i10 = this.f2457d;
                if (i10 == -1) {
                    if (!zK) {
                        iR = -1;
                    }
                    if (zK) {
                        this.F.setWidth(this.f2458e == -1 ? -1 : 0);
                        this.F.setHeight(0);
                    } else {
                        this.F.setWidth(this.f2458e == -1 ? -1 : 0);
                        this.F.setHeight(-1);
                    }
                } else if (i10 != -2) {
                    iR = i10;
                }
                this.F.setOutsideTouchable((this.f2467n || this.f2466m) ? false : true);
                this.F.update(v(), this.f2459f, this.f2460g, width < 0 ? -1 : width, iR < 0 ? -1 : iR);
                return;
            }
            return;
        }
        int width2 = this.f2458e;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = v().getWidth();
        }
        int i11 = this.f2457d;
        if (i11 == -1) {
            iR = -1;
        } else if (i11 != -2) {
            iR = i11;
        }
        this.F.setWidth(width2);
        this.F.setHeight(iR);
        i0(true);
        this.F.setOutsideTouchable((this.f2467n || this.f2466m) ? false : true);
        this.F.setTouchInterceptor(this.f2477x);
        if (this.f2464k) {
            this.F.setOverlapAnchor(this.f2463j);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = Q;
            if (method != null) {
                try {
                    method.invoke(this.F, this.D);
                } catch (Exception unused) {
                }
            }
        } else {
            e.a(this.F, this.D);
        }
        this.F.showAsDropDown(v(), this.f2459f, this.f2460g, this.f2465l);
        this.f2456c.setSelection(-1);
        if (!this.E || this.f2456c.isInTouchMode()) {
            s();
        }
        if (this.E) {
            return;
        }
        this.B.post(this.f2479z);
    }

    public void a0(int i10) {
        this.F.setInputMethodMode(i10);
    }

    public void b(@androidx.annotation.q0 Drawable drawable) {
        this.F.setBackgroundDrawable(drawable);
    }

    void b0(int i10) {
        this.f2468o = i10;
    }

    @Override // androidx.appcompat.view.menu.r
    public boolean c() {
        return this.F.isShowing();
    }

    public void c0(Drawable drawable) {
        this.f2473t = drawable;
    }

    public void d0(boolean z10) {
        this.E = z10;
        this.F.setFocusable(z10);
    }

    @Override // androidx.appcompat.view.menu.r
    public void dismiss() {
        this.F.dismiss();
        R();
        this.F.setContentView(null);
        this.f2456c = null;
        this.B.removeCallbacks(this.f2476w);
    }

    @androidx.annotation.q0
    public Drawable e() {
        return this.F.getBackground();
    }

    public void e0(@androidx.annotation.q0 PopupWindow.OnDismissListener onDismissListener) {
        this.F.setOnDismissListener(onDismissListener);
    }

    public void f(int i10) {
        this.f2460g = i10;
        this.f2462i = true;
    }

    public void f0(@androidx.annotation.q0 AdapterView.OnItemClickListener onItemClickListener) {
        this.f2474u = onItemClickListener;
    }

    public void g0(@androidx.annotation.q0 AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.f2475v = onItemSelectedListener;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void h0(boolean z10) {
        this.f2464k = true;
        this.f2463j = z10;
    }

    public int i() {
        if (this.f2462i) {
            return this.f2460g;
        }
        return 0;
    }

    public void j0(int i10) {
        this.f2470q = i10;
    }

    @Override // androidx.appcompat.view.menu.r
    @androidx.annotation.q0
    public ListView k() {
        return this.f2456c;
    }

    public void k0(@androidx.annotation.q0 View view) {
        boolean zC = c();
        if (zC) {
            R();
        }
        this.f2469p = view;
        if (zC) {
            a();
        }
    }

    public int l() {
        return this.f2459f;
    }

    public void l0(int i10) {
        u0 u0Var = this.f2456c;
        if (!c() || u0Var == null) {
            return;
        }
        u0Var.j(false);
        u0Var.setSelection(i10);
        if (u0Var.getChoiceMode() != 0) {
            u0Var.setItemChecked(i10, true);
        }
    }

    public void m(int i10) {
        this.f2459f = i10;
    }

    public void m0(int i10) {
        this.F.setSoftInputMode(i10);
    }

    public void n0(int i10) {
        this.f2458e = i10;
    }

    public void o0(int i10) {
        this.f2461h = i10;
    }

    public void q(@androidx.annotation.q0 ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.f2471r;
        if (dataSetObserver == null) {
            this.f2471r = new g();
        } else {
            ListAdapter listAdapter2 = this.f2455b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f2455b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f2471r);
        }
        u0 u0Var = this.f2456c;
        if (u0Var != null) {
            u0Var.setAdapter(this.f2455b);
        }
    }

    public void s() {
        u0 u0Var = this.f2456c;
        if (u0Var != null) {
            u0Var.j(true);
            u0Var.requestLayout();
        }
    }

    public View.OnTouchListener t(View view) {
        return new a(view);
    }

    @androidx.annotation.o0
    u0 u(Context context, boolean z10) {
        return new u0(context, z10);
    }

    @androidx.annotation.q0
    public View v() {
        return this.f2472s;
    }

    @androidx.annotation.h1
    public int w() {
        return this.F.getAnimationStyle();
    }

    @androidx.annotation.q0
    public Rect x() {
        if (this.D != null) {
            return new Rect(this.D);
        }
        return null;
    }

    public int y() {
        return this.f2457d;
    }

    public int z() {
        return this.F.getInputMethodMode();
    }

    public ListPopupWindow(@androidx.annotation.o0 Context context, @androidx.annotation.q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.b.Z1);
    }

    public ListPopupWindow(@androidx.annotation.o0 Context context, @androidx.annotation.q0 AttributeSet attributeSet, @androidx.annotation.f int i10) {
        this(context, attributeSet, i10, 0);
    }

    public ListPopupWindow(@androidx.annotation.o0 Context context, @androidx.annotation.q0 AttributeSet attributeSet, @androidx.annotation.f int i10, @androidx.annotation.h1 int i11) {
        this.f2457d = -2;
        this.f2458e = -2;
        this.f2461h = 1002;
        this.f2465l = 0;
        this.f2466m = false;
        this.f2467n = false;
        this.f2468o = Integer.MAX_VALUE;
        this.f2470q = 0;
        this.f2476w = new j();
        this.f2477x = new i();
        this.f2478y = new h();
        this.f2479z = new f();
        this.C = new Rect();
        this.f2454a = context;
        this.B = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.m.f96108a4, i10, i11);
        this.f2459f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(a.m.f96117b4, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(a.m.f96126c4, 0);
        this.f2460g = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f2462i = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        AppCompatPopupWindow appCompatPopupWindow = new AppCompatPopupWindow(context, attributeSet, i10, i11);
        this.F = appCompatPopupWindow;
        appCompatPopupWindow.setInputMethodMode(1);
    }
}