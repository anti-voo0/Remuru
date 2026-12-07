package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.q0;

/* JADX INFO: compiled from: ThumbnailImageViewTarget.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class q<T> extends j<T> {
    public q(ImageView imageView) {
        super(imageView);
    }

    protected abstract Drawable a(T t10);

    @Override // com.bumptech.glide.request.target.j
    protected void setResource(@q0 T t10) {
        ViewGroup.LayoutParams layoutParams = ((ImageView) this.view).getLayoutParams();
        Drawable drawableA = a(t10);
        if (layoutParams != null && layoutParams.width > 0 && layoutParams.height > 0) {
            drawableA = new i(drawableA, layoutParams.width, layoutParams.height);
        }
        ((ImageView) this.view).setImageDrawable(drawableA);
    }

    @Deprecated
    public q(ImageView imageView, boolean z10) {
        super(imageView, z10);
    }
}