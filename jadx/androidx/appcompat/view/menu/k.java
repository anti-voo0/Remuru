package androidx.appcompat.view.menu;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.appcompat.view.menu.p;
import androidx.core.view.b;
import d.a;

/* JADX INFO: compiled from: MenuItemImpl.java */
/* JADX INFO: loaded from: classes.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
public final class k implements m1.b {
    private static final String Q = "MenuItemImpl";
    private static final int R = 3;
    private static final int S = 1;
    private static final int T = 2;
    private static final int U = 4;
    private static final int V = 8;
    private static final int W = 16;
    private static final int X = 32;
    static final int Y = 0;
    private Runnable A;
    private MenuItem.OnMenuItemClickListener B;
    private CharSequence C;
    private CharSequence D;
    private int K;
    private View L;
    private androidx.core.view.b M;
    private MenuItem.OnActionExpandListener N;
    private ContextMenu.ContextMenuInfo P;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f2133l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f2134m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f2135n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f2136o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private CharSequence f2137p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private CharSequence f2138q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Intent f2139r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private char f2140s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private char f2142u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Drawable f2144w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    h f2146y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private t f2147z;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f2141t = 4096;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f2143v = 4096;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f2145x = 0;
    private ColorStateList E = null;
    private PorterDuff.Mode F = null;
    private boolean G = false;
    private boolean H = false;
    private boolean I = false;
    private int J = 16;
    private boolean O = false;

    /* JADX INFO: compiled from: MenuItemImpl.java */
    class a implements b.InterfaceC0368b {
        a() {
        }

        @Override // androidx.core.view.b.InterfaceC0368b
        public void onActionProviderVisibilityChanged(boolean z10) {
            k kVar = k.this;
            kVar.f2146y.N(kVar);
        }
    }

    k(h hVar, int i10, int i11, int i12, int i13, CharSequence charSequence, int i14) {
        this.f2146y = hVar;
        this.f2133l = i11;
        this.f2134m = i10;
        this.f2135n = i12;
        this.f2136o = i13;
        this.f2137p = charSequence;
        this.K = i14;
    }

    private static void f(StringBuilder sb2, int i10, int i11, String str) {
        if ((i10 & i11) == i11) {
            sb2.append(str);
        }
    }

    private Drawable g(Drawable drawable) {
        if (drawable != null && this.I && (this.G || this.H)) {
            drawable = drawable.mutate();
            if (this.G) {
                drawable.setTintList(this.E);
            }
            if (this.H) {
                drawable.setTintMode(this.F);
            }
            this.I = false;
        }
        return drawable;
    }

    public void A(t tVar) {
        this.f2147z = tVar;
        tVar.setHeaderTitle(this.f2137p);
    }

    boolean B(boolean z10) {
        int i10 = this.J;
        int i11 = (z10 ? 0 : 8) | (i10 & (-9));
        this.J = i11;
        return i10 != i11;
    }

    public boolean C() {
        return this.f2146y.D();
    }

    boolean D() {
        return this.f2146y.L() && j() != 0;
    }

    public boolean E() {
        return (this.K & 4) == 4;
    }

    @Override // m1.b
    public androidx.core.view.b a() {
        return this.M;
    }

    @Override // m1.b
    public boolean b() {
        return (this.K & 2) == 2;
    }

    @Override // m1.b
    @o0
    public m1.b c(androidx.core.view.b bVar) {
        androidx.core.view.b bVar2 = this.M;
        if (bVar2 != null) {
            bVar2.j();
        }
        this.L = null;
        this.M = bVar;
        this.f2146y.O(true);
        androidx.core.view.b bVar3 = this.M;
        if (bVar3 != null) {
            bVar3.l(new a());
        }
        return this;
    }

    @Override // m1.b, android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.K & 8) == 0) {
            return false;
        }
        if (this.L == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.N;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f2146y.g(this);
        }
        return false;
    }

    @Override // m1.b
    public boolean d() {
        return (b() || q()) ? false : true;
    }

    public void e() {
        this.f2146y.M(this);
    }

    @Override // m1.b, android.view.MenuItem
    public boolean expandActionView() {
        if (!m()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.N;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f2146y.n(this);
        }
        return false;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // m1.b, android.view.MenuItem
    public View getActionView() {
        View view = this.L;
        if (view != null) {
            return view;
        }
        androidx.core.view.b bVar = this.M;
        if (bVar == null) {
            return null;
        }
        View viewE = bVar.e(this);
        this.L = viewE;
        return viewE;
    }

    @Override // m1.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f2143v;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f2142u;
    }

    @Override // m1.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.C;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f2134m;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Drawable drawable = this.f2144w;
        if (drawable != null) {
            return g(drawable);
        }
        if (this.f2145x == 0) {
            return null;
        }
        Drawable drawableB = e.a.b(this.f2146y.x(), this.f2145x);
        this.f2145x = 0;
        this.f2144w = drawableB;
        return g(drawableB);
    }

    @Override // m1.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.E;
    }

    @Override // m1.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.F;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f2139r;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public int getItemId() {
        return this.f2133l;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.P;
    }

    @Override // m1.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f2141t;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f2140s;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f2135n;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.f2147z;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public CharSequence getTitle() {
        return this.f2137p;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f2138q;
        return charSequence != null ? charSequence : this.f2137p;
    }

    @Override // m1.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.D;
    }

    Runnable h() {
        return this.A;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f2147z != null;
    }

    public int i() {
        return this.f2136o;
    }

    @Override // m1.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.O;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.J & 1) == 1;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.J & 2) == 2;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.J & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        androidx.core.view.b bVar = this.M;
        return (bVar == null || !bVar.h()) ? (this.J & 8) == 0 : (this.J & 8) == 0 && this.M.c();
    }

    char j() {
        return this.f2146y.K() ? this.f2142u : this.f2140s;
    }

    String k() {
        char cJ = j();
        if (cJ == 0) {
            return "";
        }
        Resources resources = this.f2146y.x().getResources();
        StringBuilder sb2 = new StringBuilder();
        if (ViewConfiguration.get(this.f2146y.x()).hasPermanentMenuKey()) {
            sb2.append(resources.getString(a.k.f95912r));
        }
        int i10 = this.f2146y.K() ? this.f2143v : this.f2141t;
        f(sb2, i10, 65536, resources.getString(a.k.f95908n));
        f(sb2, i10, 4096, resources.getString(a.k.f95904j));
        f(sb2, i10, 2, resources.getString(a.k.f95903i));
        f(sb2, i10, 1, resources.getString(a.k.f95909o));
        f(sb2, i10, 4, resources.getString(a.k.f95911q));
        f(sb2, i10, 8, resources.getString(a.k.f95907m));
        if (cJ == '\b') {
            sb2.append(resources.getString(a.k.f95905k));
        } else if (cJ == '\n') {
            sb2.append(resources.getString(a.k.f95906l));
        } else if (cJ != ' ') {
            sb2.append(cJ);
        } else {
            sb2.append(resources.getString(a.k.f95910p));
        }
        return sb2.toString();
    }

    CharSequence l(p.a aVar) {
        return (aVar == null || !aVar.f()) ? this.f2137p : getTitleCondensed();
    }

    public boolean m() {
        androidx.core.view.b bVar;
        if ((this.K & 8) != 0) {
            if (this.L == null && (bVar = this.M) != null) {
                this.L = bVar.e(this);
            }
            if (this.L != null) {
                return true;
            }
        }
        return false;
    }

    public boolean n() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.B;
        if (onMenuItemClickListener == null || !onMenuItemClickListener.onMenuItemClick(this)) {
            h hVar = this.f2146y;
            if (!hVar.i(hVar, this)) {
                Runnable runnable = this.A;
                if (runnable != null) {
                    runnable.run();
                    return true;
                }
                if (this.f2139r != null) {
                    try {
                        this.f2146y.x().startActivity(this.f2139r);
                        return true;
                    } catch (ActivityNotFoundException unused) {
                    }
                }
                androidx.core.view.b bVar = this.M;
                if (bVar == null || !bVar.f()) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean o() {
        return (this.J & 32) == 32;
    }

    public boolean p() {
        return (this.J & 4) != 0;
    }

    public boolean q() {
        return (this.K & 1) == 1;
    }

    @o0
    public m1.b r(int i10) {
        Context contextX = this.f2146y.x();
        s(LayoutInflater.from(contextX).inflate(i10, (ViewGroup) new LinearLayout(contextX), false));
        return this;
    }

    @o0
    public m1.b s(View view) {
        int i10;
        this.L = view;
        this.M = null;
        if (view != null && view.getId() == -1 && (i10 = this.f2133l) > 0) {
            view.setId(i10);
        }
        this.f2146y.M(this);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // m1.b, android.view.MenuItem
    @o0
    public /* bridge */ /* synthetic */ MenuItem setActionView(int i10) {
        r(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10) {
        if (this.f2142u == c10) {
            return this;
        }
        this.f2142u = Character.toLowerCase(c10);
        this.f2146y.O(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z10) {
        int i10 = this.J;
        int i11 = (z10 ? 1 : 0) | (i10 & (-2));
        this.J = i11;
        if (i10 != i11) {
            this.f2146y.O(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z10) {
        if ((this.J & 4) != 0) {
            this.f2146y.b0(this);
            return this;
        }
        v(z10);
        return this;
    }

    @Override // m1.b, android.view.MenuItem
    @o0
    public /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        setContentDescription(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z10) {
        if (z10) {
            this.J |= 16;
        } else {
            this.J &= -17;
        }
        this.f2146y.O(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f2145x = 0;
        this.f2144w = drawable;
        this.I = true;
        this.f2146y.O(false);
        return this;
    }

    @Override // m1.b, android.view.MenuItem
    @o0
    public MenuItem setIconTintList(@q0 ColorStateList colorStateList) {
        this.E = colorStateList;
        this.G = true;
        this.I = true;
        this.f2146y.O(false);
        return this;
    }

    @Override // m1.b, android.view.MenuItem
    @o0
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.F = mode;
        this.H = true;
        this.I = true;
        this.f2146y.O(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f2139r = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c10) {
        if (this.f2140s == c10) {
            return this;
        }
        this.f2140s = c10;
        this.f2146y.O(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.N = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.B = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11) {
        this.f2140s = c10;
        this.f2142u = Character.toLowerCase(c11);
        this.f2146y.O(false);
        return this;
    }

    @Override // m1.b, android.view.MenuItem
    public void setShowAsAction(int i10) {
        int i11 = i10 & 3;
        if (i11 != 0 && i11 != 1 && i11 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.K = i10;
        this.f2146y.M(this);
    }

    @Override // m1.b, android.view.MenuItem
    @o0
    public MenuItem setShowAsActionFlags(int i10) {
        setShowAsAction(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f2137p = charSequence;
        this.f2146y.O(false);
        t tVar = this.f2147z;
        if (tVar != null) {
            tVar.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f2138q = charSequence;
        this.f2146y.O(false);
        return this;
    }

    @Override // m1.b, android.view.MenuItem
    @o0
    public /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence charSequence) {
        setTooltipText(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z10) {
        if (B(z10)) {
            this.f2146y.N(this);
        }
        return this;
    }

    public void t(boolean z10) {
        this.O = z10;
        this.f2146y.O(false);
    }

    public String toString() {
        CharSequence charSequence = this.f2137p;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public MenuItem u(Runnable runnable) {
        this.A = runnable;
        return this;
    }

    void v(boolean z10) {
        int i10 = this.J;
        int i11 = (z10 ? 2 : 0) | (i10 & (-3));
        this.J = i11;
        if (i10 != i11) {
            this.f2146y.O(false);
        }
    }

    public void w(boolean z10) {
        this.J = (z10 ? 4 : 0) | (this.J & (-5));
    }

    public void x(boolean z10) {
        if (z10) {
            this.J |= 32;
        } else {
            this.J &= -33;
        }
    }

    void y(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.P = contextMenuInfo;
    }

    @o0
    public m1.b z(int i10) {
        setShowAsAction(i10);
        return this;
    }

    @Override // m1.b, android.view.MenuItem
    @o0
    public /* bridge */ /* synthetic */ MenuItem setActionView(View view) {
        s(view);
        return this;
    }

    @Override // m1.b, android.view.MenuItem
    @o0
    public m1.b setContentDescription(CharSequence charSequence) {
        this.C = charSequence;
        this.f2146y.O(false);
        return this;
    }

    @Override // m1.b, android.view.MenuItem
    @o0
    public m1.b setTooltipText(CharSequence charSequence) {
        this.D = charSequence;
        this.f2146y.O(false);
        return this;
    }

    @Override // m1.b, android.view.MenuItem
    @o0
    public MenuItem setAlphabeticShortcut(char c10, int i10) {
        if (this.f2142u == c10 && this.f2143v == i10) {
            return this;
        }
        this.f2142u = Character.toLowerCase(c10);
        this.f2143v = KeyEvent.normalizeMetaState(i10);
        this.f2146y.O(false);
        return this;
    }

    @Override // m1.b, android.view.MenuItem
    @o0
    public MenuItem setNumericShortcut(char c10, int i10) {
        if (this.f2140s == c10 && this.f2141t == i10) {
            return this;
        }
        this.f2140s = c10;
        this.f2141t = KeyEvent.normalizeMetaState(i10);
        this.f2146y.O(false);
        return this;
    }

    @Override // m1.b, android.view.MenuItem
    @o0
    public MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.f2140s = c10;
        this.f2141t = KeyEvent.normalizeMetaState(i10);
        this.f2142u = Character.toLowerCase(c11);
        this.f2143v = KeyEvent.normalizeMetaState(i11);
        this.f2146y.O(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i10) {
        this.f2144w = null;
        this.f2145x = i10;
        this.I = true;
        this.f2146y.O(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i10) {
        setTitle(this.f2146y.x().getString(i10));
        return this;
    }
}