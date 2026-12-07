package com.bumptech.glide.load.resource.gif;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.o0;
import com.bumptech.glide.load.engine.u;
import com.bumptech.glide.load.m;
import com.bumptech.glide.util.k;
import java.security.MessageDigest;

/* JADX INFO: compiled from: GifDrawableTransformation.java */
/* JADX INFO: loaded from: classes3.dex */
public class f implements m<c> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m<Bitmap> f75838c;

    public f(m<Bitmap> mVar) {
        k.e(mVar, "Argument must not be null");
        this.f75838c = mVar;
    }

    @Override // com.bumptech.glide.load.f
    public boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f75838c.equals(((f) obj).f75838c);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.f
    public int hashCode() {
        return this.f75838c.hashCode();
    }

    @Override // com.bumptech.glide.load.m
    @o0
    public u<c> transform(@o0 Context context, @o0 u<c> uVar, int i10, int i11) {
        c cVar = (c) uVar.get();
        com.bumptech.glide.load.resource.bitmap.g gVar = new com.bumptech.glide.load.resource.bitmap.g(cVar.h(), com.bumptech.glide.b.d(context).g());
        u uVarTransform = this.f75838c.transform(context, gVar, i10, i11);
        if (!gVar.equals(uVarTransform)) {
            gVar.a();
        }
        cVar.r(this.f75838c, (Bitmap) uVarTransform.get());
        return uVar;
    }

    @Override // com.bumptech.glide.load.f
    public void updateDiskCacheKey(@o0 MessageDigest messageDigest) {
        this.f75838c.updateDiskCacheKey(messageDigest);
    }
}