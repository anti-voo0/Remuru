package com.nostra13.universalimageloader.core.imageaware;

import android.graphics.Bitmap;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.nostra13.universalimageloader.core.assist.h;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: ImageViewAware.java */
/* JADX INFO: loaded from: classes5.dex */
public class b extends d {
    public b(ImageView imageView) {
        super(imageView, true);
    }

    private static int h(Object obj, String str) {
        try {
            Field declaredField = ImageView.class.getDeclaredField(str);
            declaredField.setAccessible(true);
            int iIntValue = ((Integer) declaredField.get(obj)).intValue();
            if (iIntValue <= 0 || iIntValue >= Integer.MAX_VALUE) {
                return 0;
            }
            return iIntValue;
        } catch (Exception e10) {
            com.nostra13.universalimageloader.utils.d.d(e10);
            return 0;
        }
    }

    @Override // com.nostra13.universalimageloader.core.imageaware.d, com.nostra13.universalimageloader.core.imageaware.a
    public h a() {
        ImageView imageView = (ImageView) this.f93368a.get();
        return imageView != null ? h.a(imageView) : h.CROP;
    }

    @Override // com.nostra13.universalimageloader.core.imageaware.d
    protected void f(Bitmap bitmap, View view) {
        ((ImageView) view).setImageBitmap(bitmap);
    }

    @Override // com.nostra13.universalimageloader.core.imageaware.d
    protected void g(Drawable drawable, View view) {
        ((ImageView) view).setImageDrawable(drawable);
        if (drawable instanceof AnimationDrawable) {
            ((AnimationDrawable) drawable).start();
        }
    }

    @Override // com.nostra13.universalimageloader.core.imageaware.d, com.nostra13.universalimageloader.core.imageaware.a
    public int getHeight() {
        ImageView imageView;
        int height = super.getHeight();
        return (height > 0 || (imageView = (ImageView) this.f93368a.get()) == null) ? height : h(imageView, "mMaxHeight");
    }

    @Override // com.nostra13.universalimageloader.core.imageaware.d, com.nostra13.universalimageloader.core.imageaware.a
    public int getWidth() {
        ImageView imageView;
        int width = super.getWidth();
        return (width > 0 || (imageView = (ImageView) this.f93368a.get()) == null) ? width : h(imageView, "mMaxWidth");
    }

    @Override // com.nostra13.universalimageloader.core.imageaware.d, com.nostra13.universalimageloader.core.imageaware.a
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public ImageView c() {
        return (ImageView) super.c();
    }

    public b(ImageView imageView, boolean z10) {
        super(imageView, z10);
    }
}