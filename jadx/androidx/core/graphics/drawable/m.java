package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: WrappedDrawableState.java */
/* JADX INFO: loaded from: classes2.dex */
final class m extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f42972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Drawable.ConstantState f42973b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ColorStateList f42974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    PorterDuff.Mode f42975d;

    m(m mVar) {
        this.f42974c = null;
        this.f42975d = k.f42963g;
        if (mVar != null) {
            this.f42972a = mVar.f42972a;
            this.f42973b = mVar.f42973b;
            this.f42974c = mVar.f42974c;
            this.f42975d = mVar.f42975d;
        }
    }

    boolean a() {
        return this.f42973b != null;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        int i10 = this.f42972a;
        Drawable.ConstantState constantState = this.f42973b;
        return i10 | (constantState != null ? constantState.getChangingConfigurations() : 0);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        return new l(this, null);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources) {
        return new l(this, resources);
    }
}