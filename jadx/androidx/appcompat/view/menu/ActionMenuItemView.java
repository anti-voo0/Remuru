package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import androidx.annotation.c1;
import androidx.appcompat.view.menu.h;
import androidx.appcompat.view.menu.p;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.e2;
import androidx.appcompat.widget.x0;
import d.a;

/* JADX INFO: loaded from: classes.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
public class ActionMenuItemView extends AppCompatTextView implements p.a, View.OnClickListener, ActionMenuView.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f1996s = "ActionMenuItemView";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f1997t = 32;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    k f1998h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CharSequence f1999i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Drawable f2000j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    h.b f2001k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private x0 f2002l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    b f2003m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f2004n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f2005o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f2006p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f2007q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f2008r;

    private class a extends x0 {
        public a() {
            super(ActionMenuItemView.this);
        }

        @Override // androidx.appcompat.widget.x0
        public r b() {
            b bVar = ActionMenuItemView.this.f2003m;
            if (bVar != null) {
                return bVar.a();
            }
            return null;
        }

        @Override // androidx.appcompat.widget.x0
        protected boolean c() {
            r rVarB;
            ActionMenuItemView actionMenuItemView = ActionMenuItemView.this;
            h.b bVar = actionMenuItemView.f2001k;
            return bVar != null && bVar.i(actionMenuItemView.f1998h) && (rVarB = b()) != null && rVarB.c();
        }
    }

    public static abstract class b {
        public abstract r a();
    }

    public ActionMenuItemView(Context context) {
        this(context, null);
    }

    private boolean T() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i10 = configuration.screenWidthDp;
        int i11 = configuration.screenHeightDp;
        if (i10 < 480) {
            return (i10 >= 640 && i11 >= 480) || configuration.orientation == 2;
        }
        return true;
    }

    private void U() {
        boolean z10 = true;
        boolean z11 = !TextUtils.isEmpty(this.f1999i);
        if (this.f2000j != null && (!this.f1998h.E() || (!this.f2004n && !this.f2005o))) {
            z10 = false;
        }
        boolean z12 = z11 & z10;
        setText(z12 ? this.f1999i : null);
        CharSequence contentDescription = this.f1998h.getContentDescription();
        if (TextUtils.isEmpty(contentDescription)) {
            setContentDescription(z12 ? null : this.f1998h.getTitle());
        } else {
            setContentDescription(contentDescription);
        }
        CharSequence tooltipText = this.f1998h.getTooltipText();
        if (TextUtils.isEmpty(tooltipText)) {
            e2.a(this, z12 ? null : this.f1998h.getTitle());
        } else {
            e2.a(this, tooltipText);
        }
    }

    public boolean P() {
        return !TextUtils.isEmpty(getText());
    }

    public void Q(boolean z10) {
        if (this.f2005o != z10) {
            this.f2005o = z10;
            k kVar = this.f1998h;
            if (kVar != null) {
                kVar.e();
            }
        }
    }

    public void R(h.b bVar) {
        this.f2001k = bVar;
    }

    public void S(b bVar) {
        this.f2003m = bVar;
    }

    @Override // androidx.appcompat.widget.ActionMenuView.a
    public boolean d() {
        return P();
    }

    @Override // androidx.appcompat.widget.ActionMenuView.a
    public boolean e() {
        return P() && this.f1998h.getIcon() == null;
    }

    @Override // androidx.appcompat.view.menu.p.a
    public boolean f() {
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // androidx.appcompat.view.menu.p.a
    public void l(boolean z10, char c10) {
    }

    @Override // androidx.appcompat.view.menu.p.a
    public void n(k kVar, int i10) {
        this.f1998h = kVar;
        setIcon(kVar.getIcon());
        setTitle(kVar.l(this));
        setId(kVar.getItemId());
        setVisibility(kVar.isVisible() ? 0 : 8);
        setEnabled(kVar.isEnabled());
        if (kVar.hasSubMenu() && this.f2002l == null) {
            this.f2002l = new a();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        h.b bVar = this.f2001k;
        if (bVar != null) {
            bVar.i(this.f1998h);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f2004n = T();
        U();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    protected void onMeasure(int i10, int i11) {
        int i12;
        boolean zP = P();
        if (zP && (i12 = this.f2007q) >= 0) {
            super.setPadding(i12, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int measuredWidth = getMeasuredWidth();
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, this.f2006p) : this.f2006p;
        if (mode != 1073741824 && this.f2006p > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), i11);
        }
        if (zP || this.f2000j == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.f2000j.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        x0 x0Var;
        if (this.f1998h.hasSubMenu() && (x0Var = this.f2002l) != null && x0Var.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.view.menu.p.a
    public k r() {
        return this.f1998h;
    }

    @Override // androidx.appcompat.view.menu.p.a
    public void setCheckable(boolean z10) {
    }

    @Override // androidx.appcompat.view.menu.p.a
    public void setChecked(boolean z10) {
    }

    @Override // androidx.appcompat.view.menu.p.a
    public void setIcon(Drawable drawable) {
        this.f2000j = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i10 = this.f2008r;
            if (intrinsicWidth > i10) {
                intrinsicHeight = (int) (intrinsicHeight * (i10 / intrinsicWidth));
                intrinsicWidth = i10;
            }
            if (intrinsicHeight > i10) {
                intrinsicWidth = (int) (intrinsicWidth * (i10 / intrinsicHeight));
            } else {
                i10 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i10);
        }
        setCompoundDrawables(drawable, null, null, null);
        U();
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i10, int i11, int i12, int i13) {
        this.f2007q = i10;
        super.setPadding(i10, i11, i12, i13);
    }

    @Override // androidx.appcompat.view.menu.p.a
    public void setTitle(CharSequence charSequence) {
        this.f1999i = charSequence;
        U();
    }

    @Override // androidx.appcompat.view.menu.p.a
    public boolean u() {
        return true;
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Resources resources = context.getResources();
        this.f2004n = T();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.m.G, i10, 0);
        this.f2006p = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.m.H, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f2008r = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f2007q = -1;
        setSaveEnabled(false);
    }
}