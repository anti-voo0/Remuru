package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.o0;

/* JADX INFO: compiled from: BitmapTransformation.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class h implements com.bumptech.glide.load.m<Bitmap> {
    protected abstract Bitmap transform(@o0 com.bumptech.glide.load.engine.bitmap_recycle.e eVar, @o0 Bitmap bitmap, int i10, int i11);

    @Override // com.bumptech.glide.load.m
    @o0
    public final com.bumptech.glide.load.engine.u<Bitmap> transform(@o0 Context context, @o0 com.bumptech.glide.load.engine.u<Bitmap> uVar, int i10, int i11) {
        if (!com.bumptech.glide.util.m.v(i10, i11)) {
            throw new IllegalArgumentException(androidx.compose.runtime.collection.e.a("Cannot apply transformation on width: ", i10, " or height: ", i11, " less than or equal to zero and not Target.SIZE_ORIGINAL"));
        }
        com.bumptech.glide.load.engine.bitmap_recycle.e eVarG = com.bumptech.glide.b.d(context).g();
        Bitmap bitmap = (Bitmap) uVar.get();
        if (i10 == Integer.MIN_VALUE) {
            i10 = bitmap.getWidth();
        }
        if (i11 == Integer.MIN_VALUE) {
            i11 = bitmap.getHeight();
        }
        Bitmap bitmapTransform = transform(eVarG, bitmap, i10, i11);
        return bitmap.equals(bitmapTransform) ? uVar : g.e(bitmapTransform, eVarG);
    }
}