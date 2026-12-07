package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.o0;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: compiled from: Rotate.java */
/* JADX INFO: loaded from: classes3.dex */
public class c0 extends h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f75674d = "com.bumptech.glide.load.resource.bitmap.Rotate";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final byte[] f75675e = "com.bumptech.glide.load.resource.bitmap.Rotate".getBytes(com.bumptech.glide.load.f.f75491b);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f75676c;

    public c0(int i10) {
        this.f75676c = i10;
    }

    @Override // com.bumptech.glide.load.f
    public boolean equals(Object obj) {
        return (obj instanceof c0) && this.f75676c == ((c0) obj).f75676c;
    }

    @Override // com.bumptech.glide.load.f
    public int hashCode() {
        return com.bumptech.glide.util.m.o(-950519196, com.bumptech.glide.util.m.n(this.f75676c));
    }

    @Override // com.bumptech.glide.load.resource.bitmap.h
    protected Bitmap transform(@o0 com.bumptech.glide.load.engine.bitmap_recycle.e eVar, @o0 Bitmap bitmap, int i10, int i11) {
        return f0.n(bitmap, this.f75676c);
    }

    @Override // com.bumptech.glide.load.f
    public void updateDiskCacheKey(@o0 MessageDigest messageDigest) {
        messageDigest.update(f75675e);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f75676c).array());
    }
}