package com.bumptech.glide.load.engine;

import androidx.annotation.o0;
import java.security.MessageDigest;

/* JADX INFO: compiled from: DataCacheKey.java */
/* JADX INFO: loaded from: classes3.dex */
final class d implements com.bumptech.glide.load.f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.bumptech.glide.load.f f75237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.bumptech.glide.load.f f75238d;

    d(com.bumptech.glide.load.f fVar, com.bumptech.glide.load.f fVar2) {
        this.f75237c = fVar;
        this.f75238d = fVar2;
    }

    com.bumptech.glide.load.f a() {
        return this.f75237c;
    }

    @Override // com.bumptech.glide.load.f
    public boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f75237c.equals(dVar.f75237c) && this.f75238d.equals(dVar.f75238d)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.load.f
    public int hashCode() {
        return this.f75238d.hashCode() + (this.f75237c.hashCode() * 31);
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.f75237c + ", signature=" + this.f75238d + '}';
    }

    @Override // com.bumptech.glide.load.f
    public void updateDiskCacheKey(@o0 MessageDigest messageDigest) {
        this.f75237c.updateDiskCacheKey(messageDigest);
        this.f75238d.updateDiskCacheKey(messageDigest);
    }
}