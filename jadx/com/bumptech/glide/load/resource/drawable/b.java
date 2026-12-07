package com.bumptech.glide.load.resource.drawable;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.o0;
import com.bumptech.glide.load.engine.q;
import com.bumptech.glide.load.engine.u;
import com.bumptech.glide.util.k;

/* JADX INFO: compiled from: DrawableResource.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b<T extends Drawable> implements u<T>, q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final T f75800a;

    public b(T t10) {
        k.e(t10, "Argument must not be null");
        this.f75800a = t10;
    }

    public void b() {
        T t10 = this.f75800a;
        if (t10 instanceof BitmapDrawable) {
            ((BitmapDrawable) t10).getBitmap().prepareToDraw();
        } else if (t10 instanceof com.bumptech.glide.load.resource.gif.c) {
            ((com.bumptech.glide.load.resource.gif.c) t10).h().prepareToDraw();
        }
    }

    @Override // com.bumptech.glide.load.engine.u
    @o0
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final T get() {
        Drawable.ConstantState constantState = this.f75800a.getConstantState();
        return constantState == null ? this.f75800a : (T) constantState.newDrawable();
    }
}