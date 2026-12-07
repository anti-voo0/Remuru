package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.o0;
import java.security.MessageDigest;

/* JADX INFO: compiled from: DrawableTransformation.java */
/* JADX INFO: loaded from: classes3.dex */
public class r implements com.bumptech.glide.load.m<Drawable> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.bumptech.glide.load.m<Bitmap> f75757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f75758d;

    public r(com.bumptech.glide.load.m<Bitmap> mVar, boolean z10) {
        this.f75757c = mVar;
        this.f75758d = z10;
    }

    private com.bumptech.glide.load.engine.u<Drawable> b(Context context, com.bumptech.glide.load.engine.u<Bitmap> uVar) {
        return y.e(context.getResources(), uVar);
    }

    public com.bumptech.glide.load.m<BitmapDrawable> a() {
        return this;
    }

    @Override // com.bumptech.glide.load.f
    public boolean equals(Object obj) {
        if (obj instanceof r) {
            return this.f75757c.equals(((r) obj).f75757c);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.f
    public int hashCode() {
        return this.f75757c.hashCode();
    }

    @Override // com.bumptech.glide.load.m
    @o0
    public com.bumptech.glide.load.engine.u<Drawable> transform(@o0 Context context, @o0 com.bumptech.glide.load.engine.u<Drawable> uVar, int i10, int i11) {
        com.bumptech.glide.load.engine.bitmap_recycle.e eVarG = com.bumptech.glide.b.d(context).g();
        Drawable drawable = (Drawable) uVar.get();
        com.bumptech.glide.load.engine.u<Bitmap> uVarA = q.a(eVarG, drawable, i10, i11);
        if (uVarA != null) {
            com.bumptech.glide.load.engine.u<Bitmap> uVarTransform = this.f75757c.transform(context, uVarA, i10, i11);
            if (!uVarTransform.equals(uVarA)) {
                return b(context, uVarTransform);
            }
            uVarTransform.a();
            return uVar;
        }
        if (!this.f75758d) {
            return uVar;
        }
        throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
    }

    @Override // com.bumptech.glide.load.f
    public void updateDiskCacheKey(@o0 MessageDigest messageDigest) {
        this.f75757c.updateDiskCacheKey(messageDigest);
    }
}