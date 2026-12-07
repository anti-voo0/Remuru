package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.CheckBox;
import androidx.annotation.c1;
import d.a;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatCheckBox extends CheckBox implements androidx.core.widget.u, androidx.core.view.t1, v0, androidx.core.widget.v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f2332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f2333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h0 f2334c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private v f2335d;

    public AppCompatCheckBox(@androidx.annotation.o0 Context context) {
        this(context, null);
    }

    @androidx.annotation.o0
    private v q() {
        if (this.f2335d == null) {
            this.f2335d = new v(this);
        }
        return this.f2335d;
    }

    @Override // androidx.core.widget.u
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void a(@androidx.annotation.q0 PorterDuff.Mode mode) {
        r rVar = this.f2332a;
        if (rVar != null) {
            rVar.g(mode);
        }
    }

    @Override // androidx.core.widget.u
    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public PorterDuff.Mode b() {
        r rVar = this.f2332a;
        if (rVar != null) {
            return rVar.c();
        }
        return null;
    }

    @Override // androidx.appcompat.widget.v0
    public boolean c() {
        return q().b();
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        i iVar = this.f2333b;
        if (iVar != null) {
            iVar.b();
        }
        h0 h0Var = this.f2334c;
        if (h0Var != null) {
            h0Var.b();
        }
    }

    @Override // androidx.core.widget.u
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void e(@androidx.annotation.q0 ColorStateList colorStateList) {
        r rVar = this.f2332a;
        if (rVar != null) {
            rVar.f(colorStateList);
        }
    }

    @Override // androidx.core.widget.v
    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public PorterDuff.Mode g() {
        return this.f2334c.k();
    }

    @Override // androidx.core.widget.u
    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public ColorStateList h() {
        r rVar = this.f2332a;
        if (rVar != null) {
            return rVar.b();
        }
        return null;
    }

    @Override // androidx.core.widget.v
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void i(@androidx.annotation.q0 ColorStateList colorStateList) {
        this.f2334c.w(colorStateList);
        this.f2334c.b();
    }

    @Override // androidx.core.view.t1
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void j(@androidx.annotation.q0 PorterDuff.Mode mode) {
        i iVar = this.f2333b;
        if (iVar != null) {
            iVar.j(mode);
        }
    }

    @Override // androidx.core.widget.v
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void k(@androidx.annotation.q0 PorterDuff.Mode mode) {
        this.f2334c.x(mode);
        this.f2334c.b();
    }

    @Override // androidx.core.view.t1
    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public ColorStateList m() {
        i iVar = this.f2333b;
        if (iVar != null) {
            return iVar.c();
        }
        return null;
    }

    @Override // androidx.core.widget.v
    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public ColorStateList o() {
        return this.f2334c.j();
    }

    @Override // androidx.core.view.t1
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void p(@androidx.annotation.q0 ColorStateList colorStateList) {
        i iVar = this.f2333b;
        if (iVar != null) {
            iVar.i(colorStateList);
        }
    }

    @Override // androidx.appcompat.widget.v0
    public void s(boolean z10) {
        q().e(z10);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        q().d(z10);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(@androidx.annotation.q0 Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        i iVar = this.f2333b;
        if (iVar != null) {
            iVar.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(@androidx.annotation.v int i10) {
        super.setBackgroundResource(i10);
        i iVar = this.f2333b;
        if (iVar != null) {
            iVar.g(i10);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        r rVar = this.f2332a;
        if (rVar != null) {
            rVar.e();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(@androidx.annotation.q0 Drawable drawable, @androidx.annotation.q0 Drawable drawable2, @androidx.annotation.q0 Drawable drawable3, @androidx.annotation.q0 Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        h0 h0Var = this.f2334c;
        if (h0Var != null) {
            h0Var.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(@androidx.annotation.q0 Drawable drawable, @androidx.annotation.q0 Drawable drawable2, @androidx.annotation.q0 Drawable drawable3, @androidx.annotation.q0 Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        h0 h0Var = this.f2334c;
        if (h0Var != null) {
            h0Var.p();
        }
    }

    @Override // android.widget.TextView
    public void setFilters(@androidx.annotation.o0 InputFilter[] inputFilterArr) {
        super.setFilters(q().a(inputFilterArr));
    }

    @Override // androidx.core.view.t1
    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public PorterDuff.Mode t() {
        i iVar = this.f2333b;
        if (iVar != null) {
            return iVar.d();
        }
        return null;
    }

    public AppCompatCheckBox(@androidx.annotation.o0 Context context, @androidx.annotation.q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.b.f95624v0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatCheckBox(@androidx.annotation.o0 Context context, @androidx.annotation.q0 AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        t1.b(context);
        r1.a(this, getContext());
        r rVar = new r(this);
        this.f2332a = rVar;
        rVar.d(attributeSet, i10);
        i iVar = new i(this);
        this.f2333b = iVar;
        iVar.e(attributeSet, i10);
        h0 h0Var = new h0(this);
        this.f2334c = h0Var;
        h0Var.m(attributeSet, i10);
        q().c(attributeSet, i10);
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(@androidx.annotation.v int i10) {
        setButtonDrawable(e.a.b(getContext(), i10));
    }
}