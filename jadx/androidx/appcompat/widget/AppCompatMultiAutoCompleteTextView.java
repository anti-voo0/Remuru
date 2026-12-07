package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.MultiAutoCompleteTextView;
import androidx.annotation.c1;
import d.a;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatMultiAutoCompleteTextView extends MultiAutoCompleteTextView implements androidx.core.view.t1, v0, androidx.core.widget.v {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f2353d = {R.attr.popupBackground};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f2354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h0 f2355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    private final u f2356c;

    public AppCompatMultiAutoCompleteTextView(@androidx.annotation.o0 Context context) {
        this(context, null);
    }

    void a(u uVar) {
        KeyListener keyListener = getKeyListener();
        if (uVar.b(keyListener)) {
            boolean zIsFocusable = super.isFocusable();
            boolean zIsClickable = super.isClickable();
            boolean zIsLongClickable = super.isLongClickable();
            int inputType = super.getInputType();
            KeyListener keyListenerA = uVar.a(keyListener);
            if (keyListenerA == keyListener) {
                return;
            }
            super.setKeyListener(keyListenerA);
            super.setRawInputType(inputType);
            super.setFocusable(zIsFocusable);
            super.setClickable(zIsClickable);
            super.setLongClickable(zIsLongClickable);
        }
    }

    @Override // androidx.appcompat.widget.v0
    public boolean c() {
        return this.f2356c.c();
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        i iVar = this.f2354a;
        if (iVar != null) {
            iVar.b();
        }
        h0 h0Var = this.f2355b;
        if (h0Var != null) {
            h0Var.b();
        }
    }

    @Override // androidx.core.widget.v
    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public PorterDuff.Mode g() {
        return this.f2355b.k();
    }

    @Override // androidx.core.widget.v
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void i(@androidx.annotation.q0 ColorStateList colorStateList) {
        this.f2355b.w(colorStateList);
        this.f2355b.b();
    }

    @Override // androidx.core.view.t1
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void j(@androidx.annotation.q0 PorterDuff.Mode mode) {
        i iVar = this.f2354a;
        if (iVar != null) {
            iVar.j(mode);
        }
    }

    @Override // androidx.core.widget.v
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void k(@androidx.annotation.q0 PorterDuff.Mode mode) {
        this.f2355b.x(mode);
        this.f2355b.b();
    }

    @Override // androidx.core.view.t1
    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public ColorStateList m() {
        i iVar = this.f2354a;
        if (iVar != null) {
            return iVar.c();
        }
        return null;
    }

    @Override // androidx.core.widget.v
    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public ColorStateList o() {
        return this.f2355b.j();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        w.a(inputConnectionOnCreateInputConnection, editorInfo, this);
        return this.f2356c.e(inputConnectionOnCreateInputConnection, editorInfo);
    }

    @Override // androidx.core.view.t1
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void p(@androidx.annotation.q0 ColorStateList colorStateList) {
        i iVar = this.f2354a;
        if (iVar != null) {
            iVar.i(colorStateList);
        }
    }

    @Override // androidx.appcompat.widget.v0
    public void s(boolean z10) {
        this.f2356c.f(z10);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(@androidx.annotation.q0 Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        i iVar = this.f2354a;
        if (iVar != null) {
            iVar.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(@androidx.annotation.v int i10) {
        super.setBackgroundResource(i10);
        i iVar = this.f2354a;
        if (iVar != null) {
            iVar.g(i10);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(@androidx.annotation.q0 Drawable drawable, @androidx.annotation.q0 Drawable drawable2, @androidx.annotation.q0 Drawable drawable3, @androidx.annotation.q0 Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        h0 h0Var = this.f2355b;
        if (h0Var != null) {
            h0Var.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(@androidx.annotation.q0 Drawable drawable, @androidx.annotation.q0 Drawable drawable2, @androidx.annotation.q0 Drawable drawable3, @androidx.annotation.q0 Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        h0 h0Var = this.f2355b;
        if (h0Var != null) {
            h0Var.p();
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(@androidx.annotation.v int i10) {
        setDropDownBackgroundDrawable(e.a.b(getContext(), i10));
    }

    @Override // android.widget.TextView
    public void setKeyListener(@androidx.annotation.q0 KeyListener keyListener) {
        super.setKeyListener(this.f2356c.a(keyListener));
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        h0 h0Var = this.f2355b;
        if (h0Var != null) {
            h0Var.q(context, i10);
        }
    }

    @Override // androidx.core.view.t1
    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public PorterDuff.Mode t() {
        i iVar = this.f2354a;
        if (iVar != null) {
            return iVar.d();
        }
        return null;
    }

    public AppCompatMultiAutoCompleteTextView(@androidx.annotation.o0 Context context, @androidx.annotation.q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.b.S);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatMultiAutoCompleteTextView(@androidx.annotation.o0 Context context, @androidx.annotation.q0 AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        t1.b(context);
        r1.a(this, getContext());
        w1 w1VarG = w1.G(getContext(), attributeSet, f2353d, i10, 0);
        if (w1VarG.C(0)) {
            setDropDownBackgroundDrawable(w1VarG.h(0));
        }
        w1VarG.I();
        i iVar = new i(this);
        this.f2354a = iVar;
        iVar.e(attributeSet, i10);
        h0 h0Var = new h0(this);
        this.f2355b = h0Var;
        h0Var.m(attributeSet, i10);
        h0Var.b();
        u uVar = new u(this);
        this.f2356c = uVar;
        uVar.d(attributeSet, i10);
        a(uVar);
    }
}