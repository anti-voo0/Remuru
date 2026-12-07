package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.transition.Transition;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.annotation.c1;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
public class MenuPopupWindow extends ListPopupWindow implements h1 {

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private static final String f2488x2 = "MenuPopupWindow";

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private static Method f2489y2;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    private h1 f2490w2;

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static class MenuDropDownListView extends u0 {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final int f2491p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final int f2492q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private h1 f2493r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private MenuItem f2494s;

        public MenuDropDownListView(Context context, boolean z10) {
            super(context, z10);
            if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
                this.f2491p = 21;
                this.f2492q = 22;
            } else {
                this.f2491p = 22;
                this.f2492q = 21;
            }
        }

        @Override // androidx.appcompat.widget.u0
        public /* bridge */ /* synthetic */ int d(int i10, boolean z10) {
            return super.d(i10, z10);
        }

        @Override // androidx.appcompat.widget.u0
        public /* bridge */ /* synthetic */ int e(int i10, int i11, int i12, int i13, int i14) {
            return super.e(i10, i11, i12, i13, i14);
        }

        @Override // androidx.appcompat.widget.u0
        public /* bridge */ /* synthetic */ boolean f(MotionEvent motionEvent, int i10) {
            return super.f(motionEvent, i10);
        }

        @Override // androidx.appcompat.widget.u0, android.view.ViewGroup, android.view.View
        public /* bridge */ /* synthetic */ boolean hasFocus() {
            return super.hasFocus();
        }

        @Override // androidx.appcompat.widget.u0, android.view.View
        public /* bridge */ /* synthetic */ boolean hasWindowFocus() {
            return super.hasWindowFocus();
        }

        @Override // androidx.appcompat.widget.u0, android.view.View
        public /* bridge */ /* synthetic */ boolean isFocused() {
            return super.isFocused();
        }

        @Override // androidx.appcompat.widget.u0, android.view.View
        public /* bridge */ /* synthetic */ boolean isInTouchMode() {
            return super.isInTouchMode();
        }

        @Override // androidx.appcompat.widget.u0, android.view.View
        public boolean onHoverEvent(MotionEvent motionEvent) {
            androidx.appcompat.view.menu.g gVar;
            int headersCount;
            int iPointToPosition;
            int i10;
            if (this.f2493r != null) {
                ListAdapter adapter = getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    gVar = (androidx.appcompat.view.menu.g) headerViewListAdapter.getWrappedAdapter();
                } else {
                    gVar = (androidx.appcompat.view.menu.g) adapter;
                    headersCount = 0;
                }
                androidx.appcompat.view.menu.k item = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i10 = iPointToPosition - headersCount) < 0 || i10 >= gVar.getCount()) ? null : gVar.getItem(i10);
                MenuItem menuItem = this.f2494s;
                if (menuItem != item) {
                    androidx.appcompat.view.menu.h hVarB = gVar.b();
                    if (menuItem != null) {
                        this.f2493r.j(hVarB, menuItem);
                    }
                    this.f2494s = item;
                    if (item != null) {
                        this.f2493r.d(hVarB, item);
                    }
                }
            }
            return super.onHoverEvent(motionEvent);
        }

        @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
        public boolean onKeyDown(int i10, KeyEvent keyEvent) {
            ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
            if (listMenuItemView != null && i10 == this.f2491p) {
                if (listMenuItemView.isEnabled() && listMenuItemView.r().hasSubMenu()) {
                    performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                }
                return true;
            }
            if (listMenuItemView == null || i10 != this.f2492q) {
                return super.onKeyDown(i10, keyEvent);
            }
            setSelection(-1);
            ListAdapter adapter = getAdapter();
            (adapter instanceof HeaderViewListAdapter ? (androidx.appcompat.view.menu.g) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (androidx.appcompat.view.menu.g) adapter).b().f(false);
            return true;
        }

        @Override // androidx.appcompat.widget.u0, android.widget.AbsListView, android.view.View
        public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
            return super.onTouchEvent(motionEvent);
        }

        public void q() {
            setSelection(-1);
        }

        public void r(h1 h1Var) {
            this.f2493r = h1Var;
        }

        @Override // androidx.appcompat.widget.u0, android.widget.AbsListView
        public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
            super.setSelector(drawable);
        }
    }

    @androidx.annotation.x0(23)
    static class a {
        private a() {
        }

        @androidx.annotation.u
        static void a(PopupWindow popupWindow, Transition transition) {
            popupWindow.setEnterTransition(transition);
        }

        @androidx.annotation.u
        static void b(PopupWindow popupWindow, Transition transition) {
            popupWindow.setExitTransition(transition);
        }
    }

    @androidx.annotation.x0(29)
    static class b {
        private b() {
        }

        @androidx.annotation.u
        static void a(PopupWindow popupWindow, boolean z10) {
            popupWindow.setTouchModal(z10);
        }
    }

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                f2489y2 = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
        }
    }

    public MenuPopupWindow(@androidx.annotation.o0 Context context, @androidx.annotation.q0 AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
    }

    @Override // androidx.appcompat.widget.h1
    public void d(@androidx.annotation.o0 androidx.appcompat.view.menu.h hVar, @androidx.annotation.o0 MenuItem menuItem) {
        h1 h1Var = this.f2490w2;
        if (h1Var != null) {
            h1Var.d(hVar, menuItem);
        }
    }

    @Override // androidx.appcompat.widget.h1
    public void j(@androidx.annotation.o0 androidx.appcompat.view.menu.h hVar, @androidx.annotation.o0 MenuItem menuItem) {
        h1 h1Var = this.f2490w2;
        if (h1Var != null) {
            h1Var.j(hVar, menuItem);
        }
    }

    public void p0(Object obj) {
        a.a(this.F, (Transition) obj);
    }

    public void q0(Object obj) {
        a.b(this.F, (Transition) obj);
    }

    public void r0(h1 h1Var) {
        this.f2490w2 = h1Var;
    }

    public void s0(boolean z10) {
        if (Build.VERSION.SDK_INT > 28) {
            b.a(this.F, z10);
            return;
        }
        Method method = f2489y2;
        if (method != null) {
            try {
                method.invoke(this.F, Boolean.valueOf(z10));
            } catch (Exception unused) {
            }
        }
    }

    @Override // androidx.appcompat.widget.ListPopupWindow
    @androidx.annotation.o0
    u0 u(Context context, boolean z10) {
        MenuDropDownListView menuDropDownListView = new MenuDropDownListView(context, z10);
        menuDropDownListView.r(this);
        return menuDropDownListView;
    }
}