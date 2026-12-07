package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.o0;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: compiled from: GranularRoundedCorners.java */
/* JADX INFO: loaded from: classes3.dex */
public final class u extends h {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f75761g = "com.bumptech.glide.load.resource.bitmap.GranularRoundedCorners";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final byte[] f75762h = "com.bumptech.glide.load.resource.bitmap.GranularRoundedCorners".getBytes(com.bumptech.glide.load.f.f75491b);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f75763c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f75764d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f75765e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f75766f;

    public u(float f10, float f11, float f12, float f13) {
        this.f75763c = f10;
        this.f75764d = f11;
        this.f75765e = f12;
        this.f75766f = f13;
    }

    @Override // com.bumptech.glide.load.f
    public boolean equals(Object obj) {
        if (obj instanceof u) {
            u uVar = (u) obj;
            if (this.f75763c == uVar.f75763c && this.f75764d == uVar.f75764d && this.f75765e == uVar.f75765e && this.f75766f == uVar.f75766f) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.load.f
    public int hashCode() {
        return com.bumptech.glide.util.m.m(this.f75766f, com.bumptech.glide.util.m.m(this.f75765e, com.bumptech.glide.util.m.m(this.f75764d, com.bumptech.glide.util.m.o(-2013597734, com.bumptech.glide.util.m.l(this.f75763c)))));
    }

    @Override // com.bumptech.glide.load.resource.bitmap.h
    protected Bitmap transform(@o0 com.bumptech.glide.load.engine.bitmap_recycle.e eVar, @o0 Bitmap bitmap, int i10, int i11) {
        return f0.p(eVar, bitmap, this.f75763c, this.f75764d, this.f75765e, this.f75766f);
    }

    @Override // com.bumptech.glide.load.f
    public void updateDiskCacheKey(@o0 MessageDigest messageDigest) {
        messageDigest.update(f75762h);
        messageDigest.update(ByteBuffer.allocate(16).putFloat(this.f75763c).putFloat(this.f75764d).putFloat(this.f75765e).putFloat(this.f75766f).array());
    }
}