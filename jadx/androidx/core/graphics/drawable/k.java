package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import androidx.annotation.x0;

/* JADX INFO: compiled from: WrappedDrawableApi14.java */
/* JADX INFO: loaded from: classes2.dex */
class k extends Drawable implements Drawable.Callback, j, i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final PorterDuff.Mode f42963g = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f42964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PorterDuff.Mode f42965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f42966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    m f42967d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f42968e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Drawable f42969f;

    k(m mVar, Resources resources) {
        this.f42967d = mVar;
        e(resources);
    }

    private m d() {
        return new m(this.f42967d);
    }

    private void e(Resources resources) {
        Drawable.ConstantState constantState;
        m mVar = this.f42967d;
        if (mVar == null || (constantState = mVar.f42973b) == null) {
            return;
        }
        a(constantState.newDrawable(resources));
    }

    private boolean f(int[] iArr) {
        if (c()) {
            m mVar = this.f42967d;
            ColorStateList colorStateList = mVar.f42974c;
            PorterDuff.Mode mode = mVar.f42975d;
            if (colorStateList == null || mode == null) {
                this.f42966c = false;
                clearColorFilter();
                return false;
            }
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (!this.f42966c || colorForState != this.f42964a || mode != this.f42965b) {
                setColorFilter(colorForState, mode);
                this.f42964a = colorForState;
                this.f42965b = mode;
                this.f42966c = true;
                return true;
            }
        }
        return false;
    }

    @Override // androidx.core.graphics.drawable.j
    public final void a(Drawable drawable) {
        Drawable drawable2 = this.f42969f;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f42969f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            setVisible(drawable.isVisible(), true);
            setState(drawable.getState());
            setLevel(drawable.getLevel());
            setBounds(drawable.getBounds());
            m mVar = this.f42967d;
            if (mVar != null) {
                mVar.f42973b = drawable.getConstantState();
            }
        }
        invalidateSelf();
    }

    @Override // androidx.core.graphics.drawable.j
    public final Drawable b() {
        return this.f42969f;
    }

    protected boolean c() {
        return !(this instanceof l);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f42969f.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        int changingConfigurations = super.getChangingConfigurations();
        m mVar = this.f42967d;
        return changingConfigurations | (mVar != null ? mVar.getChangingConfigurations() : 0) | this.f42969f.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        m mVar = this.f42967d;
        if (mVar == null || !mVar.a()) {
            return null;
        }
        this.f42967d.f42972a = getChangingConfigurations();
        return this.f42967d;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        return this.f42969f.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f42969f.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f42969f.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    @x0(23)
    public int getLayoutDirection() {
        return this.f42969f.getLayoutDirection();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.f42969f.getMinimumHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.f42969f.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f42969f.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        return this.f42969f.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public int[] getState() {
        return this.f42969f.getState();
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        return this.f42969f.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return this.f42969f.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        m mVar;
        ColorStateList colorStateList = (!c() || (mVar = this.f42967d) == null) ? null : mVar.f42974c;
        return (colorStateList != null && colorStateList.isStateful()) || this.f42969f.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        this.f42969f.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f42968e && super.mutate() == this) {
            this.f42967d = d();
            Drawable drawable = this.f42969f;
            if (drawable != null) {
                drawable.mutate();
            }
            m mVar = this.f42967d;
            if (mVar != null) {
                Drawable drawable2 = this.f42969f;
                mVar.f42973b = drawable2 != null ? drawable2.getConstantState() : null;
            }
            this.f42968e = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f42969f;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    @x0(23)
    public boolean onLayoutDirectionChanged(int i10) {
        return this.f42969f.setLayoutDirection(i10);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i10) {
        return this.f42969f.setLevel(i10);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
        scheduleSelf(runnable, j10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f42969f.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z10) {
        this.f42969f.setAutoMirrored(z10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setChangingConfigurations(int i10) {
        this.f42969f.setChangingConfigurations(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f42969f.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z10) {
        this.f42969f.setDither(z10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z10) {
        this.f42969f.setFilterBitmap(z10);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(int[] iArr) {
        return f(iArr) || this.f42969f.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.i
    public void setTint(int i10) {
        setTintList(ColorStateList.valueOf(i10));
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.i
    public void setTintList(ColorStateList colorStateList) {
        this.f42967d.f42974c = colorStateList;
        f(getState());
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.i
    public void setTintMode(PorterDuff.Mode mode) {
        this.f42967d.f42975d = mode;
        f(getState());
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        return super.setVisible(z10, z11) || this.f42969f.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }

    k(Drawable drawable) {
        this.f42967d = d();
        a(drawable);
    }
}