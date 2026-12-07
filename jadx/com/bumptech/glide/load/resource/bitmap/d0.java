package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.o0;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: compiled from: RoundedCorners.java */
/* JADX INFO: loaded from: classes3.dex */
public final class d0 extends h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f75678d = "com.bumptech.glide.load.resource.bitmap.RoundedCorners";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final byte[] f75679e = "com.bumptech.glide.load.resource.bitmap.RoundedCorners".getBytes(com.bumptech.glide.load.f.f75491b);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f75680c;

    public d0(int i10) {
        com.bumptech.glide.util.k.a(i10 > 0, "roundingRadius must be greater than 0.");
        this.f75680c = i10;
    }

    @Override // com.bumptech.glide.load.f
    public boolean equals(Object obj) {
        return (obj instanceof d0) && this.f75680c == ((d0) obj).f75680c;
    }

    @Override // com.bumptech.glide.load.f
    public int hashCode() {
        return com.bumptech.glide.util.m.o(-569625254, com.bumptech.glide.util.m.n(this.f75680c));
    }

    @Override // com.bumptech.glide.load.resource.bitmap.h
    protected Bitmap transform(@o0 com.bumptech.glide.load.engine.bitmap_recycle.e eVar, @o0 Bitmap bitmap, int i10, int i11) {
        return f0.q(eVar, bitmap, this.f75680c);
    }

    @Override // com.bumptech.glide.load.f
    public void updateDiskCacheKey(@o0 MessageDigest messageDigest) {
        messageDigest.update(f75679e);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f75680c).array());
    }
}