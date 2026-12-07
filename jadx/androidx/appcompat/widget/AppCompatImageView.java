package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.c1;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatImageView extends ImageView implements androidx.core.view.t1, androidx.core.widget.w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f2350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y f2351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f2352c;

    public AppCompatImageView(@androidx.annotation.o0 Context context) {
        this(context, null);
    }

    @Override // androidx.core.widget.w
    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public ColorStateList c() {
        y yVar = this.f2351b;
        if (yVar != null) {
            return yVar.d();
        }
        return null;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        i iVar = this.f2350a;
        if (iVar != null) {
            iVar.b();
        }
        y yVar = this.f2351b;
        if (yVar != null) {
            yVar.c();
        }
    }

    @Override // androidx.core.widget.w
    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public PorterDuff.Mode g() {
        y yVar = this.f2351b;
        if (yVar != null) {
            return yVar.e();
        }
        return null;
    }

    @Override // androidx.core.widget.w
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void h(@androidx.annotation.q0 ColorStateList colorStateList) {
        y yVar = this.f2351b;
        if (yVar != null) {
            yVar.k(colorStateList);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return this.f2351b.f() && super.hasOverlappingRendering();
    }

    @Override // androidx.core.view.t1
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void j(@androidx.annotation.q0 PorterDuff.Mode mode) {
        i iVar = this.f2350a;
        if (iVar != null) {
            iVar.j(mode);
        }
    }

    @Override // androidx.core.widget.w
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void k(@androidx.annotation.q0 PorterDuff.Mode mode) {
        y yVar = this.f2351b;
        if (yVar != null) {
            yVar.l(mode);
        }
    }

    @Override // androidx.core.view.t1
    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public ColorStateList m() {
        i iVar = this.f2350a;
        if (iVar != null) {
            return iVar.c();
        }
        return null;
    }

    @Override // androidx.core.view.t1
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void p(@androidx.annotation.q0 ColorStateList colorStateList) {
        i iVar = this.f2350a;
        if (iVar != null) {
            iVar.i(colorStateList);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(@androidx.annotation.q0 Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        i iVar = this.f2350a;
        if (iVar != null) {
            iVar.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(@androidx.annotation.v int i10) {
        super.setBackgroundResource(i10);
        i iVar = this.f2350a;
        if (iVar != null) {
            iVar.g(i10);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        y yVar = this.f2351b;
        if (yVar != null) {
            yVar.c();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(@androidx.annotation.q0 Drawable drawable) {
        y yVar = this.f2351b;
        if (yVar != null && drawable != null && !this.f2352c) {
            yVar.h(drawable);
        }
        super.setImageDrawable(drawable);
        y yVar2 = this.f2351b;
        if (yVar2 != null) {
            yVar2.c();
            if (this.f2352c) {
                return;
            }
            this.f2351b.b();
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i10) {
        super.setImageLevel(i10);
        this.f2352c = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(@androidx.annotation.v int i10) {
        y yVar = this.f2351b;
        if (yVar != null) {
            yVar.i(i10);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(@androidx.annotation.q0 Uri uri) {
        super.setImageURI(uri);
        y yVar = this.f2351b;
        if (yVar != null) {
            yVar.c();
        }
    }

    @Override // androidx.core.view.t1
    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public PorterDuff.Mode t() {
        i iVar = this.f2350a;
        if (iVar != null) {
            return iVar.d();
        }
        return null;
    }

    public AppCompatImageView(@androidx.annotation.o0 Context context, @androidx.annotation.q0 AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatImageView(@androidx.annotation.o0 Context context, @androidx.annotation.q0 AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        t1.b(context);
        this.f2352c = false;
        r1.a(this, getContext());
        i iVar = new i(this);
        this.f2350a = iVar;
        iVar.e(attributeSet, i10);
        y yVar = new y(this);
        this.f2351b = yVar;
        yVar.g(attributeSet, i10);
    }
}