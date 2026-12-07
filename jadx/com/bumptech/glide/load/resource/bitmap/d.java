package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.o0;
import java.security.MessageDigest;

/* JADX INFO: compiled from: BitmapDrawableTransformation.java */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class d implements com.bumptech.glide.load.m<BitmapDrawable> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.bumptech.glide.load.m<Drawable> f75677c;

    public d(com.bumptech.glide.load.m<Bitmap> mVar) {
        this.f75677c = new r(mVar, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static com.bumptech.glide.load.engine.u<BitmapDrawable> a(com.bumptech.glide.load.engine.u<Drawable> uVar) {
        if (uVar.get() instanceof BitmapDrawable) {
            return uVar;
        }
        throw new IllegalArgumentException("Wrapped transformation unexpectedly returned a non BitmapDrawable resource: " + uVar.get());
    }

    private static com.bumptech.glide.load.engine.u<Drawable> b(com.bumptech.glide.load.engine.u<BitmapDrawable> uVar) {
        return uVar;
    }

    @Override // com.bumptech.glide.load.f
    public boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.f75677c.equals(((d) obj).f75677c);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.f
    public int hashCode() {
        return this.f75677c.hashCode();
    }

    @Override // com.bumptech.glide.load.m
    @o0
    public com.bumptech.glide.load.engine.u<BitmapDrawable> transform(@o0 Context context, @o0 com.bumptech.glide.load.engine.u<BitmapDrawable> uVar, int i10, int i11) {
        com.bumptech.glide.load.engine.u<BitmapDrawable> uVarTransform = this.f75677c.transform(context, uVar, i10, i11);
        a(uVarTransform);
        return uVarTransform;
    }

    @Override // com.bumptech.glide.load.f
    public void updateDiskCacheKey(@o0 MessageDigest messageDigest) {
        this.f75677c.updateDiskCacheKey(messageDigest);
    }
}