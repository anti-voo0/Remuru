package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;

/* JADX INFO: compiled from: ActionMenuItem.java */
/* JADX INFO: loaded from: classes.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
public class a implements m1.b {
    private static final int F = 1;
    private static final int G = 2;
    private static final int H = 4;
    private static final int I = 8;
    private static final int J = 16;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f2031l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f2032m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f2033n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CharSequence f2034o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private CharSequence f2035p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Intent f2036q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private char f2037r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private char f2039t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Drawable f2041v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Context f2042w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private MenuItem.OnMenuItemClickListener f2043x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private CharSequence f2044y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private CharSequence f2045z;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f2038s = 4096;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f2040u = 4096;
    private ColorStateList A = null;
    private PorterDuff.Mode B = null;
    private boolean C = false;
    private boolean D = false;
    private int E = 16;

    public a(Context context, int i10, int i11, int i12, int i13, CharSequence charSequence) {
        this.f2042w = context;
        this.f2031l = i11;
        this.f2032m = i10;
        this.f2033n = i13;
        this.f2034o = charSequence;
    }

    private void e() {
        Drawable drawable = this.f2041v;
        if (drawable != null) {
            if (this.C || this.D) {
                this.f2041v = drawable;
                Drawable drawableMutate = drawable.mutate();
                this.f2041v = drawableMutate;
                if (this.C) {
                    drawableMutate.setTintList(this.A);
                }
                if (this.D) {
                    this.f2041v.setTintMode(this.B);
                }
            }
        }
    }

    @Override // m1.b
    public androidx.core.view.b a() {
        return null;
    }

    @Override // m1.b
    public boolean b() {
        return true;
    }

    @Override // m1.b
    @o0
    public m1.b c(androidx.core.view.b bVar) {
        throw new UnsupportedOperationException();
    }

    @Override // m1.b, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // m1.b
    public boolean d() {
        return false;
    }

    @Override // m1.b, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    public boolean f() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f2043x;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        Intent intent = this.f2036q;
        if (intent == null) {
            return false;
        }
        this.f2042w.startActivity(intent);
        return true;
    }

    @o0
    public m1.b g(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // m1.b, android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // m1.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f2040u;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f2039t;
    }

    @Override // m1.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f2044y;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f2032m;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f2041v;
    }

    @Override // m1.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.A;
    }

    @Override // m1.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.B;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f2036q;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f2031l;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // m1.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f2038s;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f2037r;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f2033n;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f2034o;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f2035p;
        return charSequence != null ? charSequence : this.f2034o;
    }

    @Override // m1.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f2045z;
    }

    @o0
    public m1.b h(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    public a i(boolean z10) {
        this.E = (z10 ? 4 : 0) | (this.E & (-5));
        return this;
    }

    @Override // m1.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.E & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.E & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.E & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.E & 8) == 0;
    }

    @Override // m1.b, android.view.MenuItem
    @o0
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public m1.b setShowAsActionFlags(int i10) {
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // m1.b, android.view.MenuItem
    @o0
    public /* bridge */ /* synthetic */ MenuItem setActionView(int i10) {
        g(i10);
        throw null;
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10) {
        this.f2039t = Character.toLowerCase(c10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z10) {
        this.E = (z10 ? 1 : 0) | (this.E & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z10) {
        this.E = (z10 ? 2 : 0) | (this.E & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z10) {
        this.E = (z10 ? 16 : 0) | (this.E & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f2041v = drawable;
        e();
        return this;
    }

    @Override // m1.b, android.view.MenuItem
    @o0
    public MenuItem setIconTintList(@q0 ColorStateList colorStateList) {
        this.A = colorStateList;
        this.C = true;
        e();
        return this;
    }

    @Override // m1.b, android.view.MenuItem
    @o0
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.B = mode;
        this.D = true;
        e();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f2036q = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c10) {
        this.f2037r = c10;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f2043x = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11) {
        this.f2037r = c10;
        this.f2039t = Character.toLowerCase(c11);
        return this;
    }

    @Override // m1.b, android.view.MenuItem
    public void setShowAsAction(int i10) {
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f2034o = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f2035p = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z10) {
        this.E = (this.E & 8) | (z10 ? 0 : 8);
        return this;
    }

    @Override // m1.b, android.view.MenuItem
    @o0
    public /* bridge */ /* synthetic */ MenuItem setActionView(View view) {
        h(view);
        throw null;
    }

    @Override // m1.b, android.view.MenuItem
    @o0
    public MenuItem setAlphabeticShortcut(char c10, int i10) {
        this.f2039t = Character.toLowerCase(c10);
        this.f2040u = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // m1.b, android.view.MenuItem
    @o0
    public m1.b setContentDescription(CharSequence charSequence) {
        this.f2044y = charSequence;
        return this;
    }

    @Override // m1.b, android.view.MenuItem
    @o0
    public MenuItem setNumericShortcut(char c10, int i10) {
        this.f2037r = c10;
        this.f2038s = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i10) {
        this.f2034o = this.f2042w.getResources().getString(i10);
        return this;
    }

    @Override // m1.b, android.view.MenuItem
    @o0
    public m1.b setTooltipText(CharSequence charSequence) {
        this.f2045z = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i10) {
        this.f2041v = androidx.core.content.e.getDrawable(this.f2042w, i10);
        e();
        return this;
    }

    @Override // m1.b, android.view.MenuItem
    @o0
    public MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.f2037r = c10;
        this.f2038s = KeyEvent.normalizeMetaState(i10);
        this.f2039t = Character.toLowerCase(c11);
        this.f2040u = KeyEvent.normalizeMetaState(i11);
        return this;
    }
}