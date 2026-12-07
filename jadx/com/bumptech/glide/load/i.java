package com.bumptech.glide.load;

import androidx.annotation.o0;
import androidx.annotation.q0;
import java.security.MessageDigest;

/* JADX INFO: compiled from: Options.java */
/* JADX INFO: loaded from: classes3.dex */
public final class i implements f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.collection.a<h<?>, Object> f75498c = new com.bumptech.glide.util.b();

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> void d(@o0 h<T> hVar, @o0 Object obj, @o0 MessageDigest messageDigest) {
        hVar.h(obj, messageDigest);
    }

    @q0
    public <T> T a(@o0 h<T> hVar) {
        return this.f75498c.containsKey(hVar) ? (T) this.f75498c.get(hVar) : hVar.d();
    }

    public void b(@o0 i iVar) {
        this.f75498c.i(iVar.f75498c);
    }

    @o0
    public <T> i c(@o0 h<T> hVar, @o0 T t10) {
        this.f75498c.put(hVar, t10);
        return this;
    }

    @Override // com.bumptech.glide.load.f
    public boolean equals(Object obj) {
        if (obj instanceof i) {
            return this.f75498c.equals(((i) obj).f75498c);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.f
    public int hashCode() {
        return this.f75498c.hashCode();
    }

    public String toString() {
        return "Options{values=" + this.f75498c + '}';
    }

    @Override // com.bumptech.glide.load.f
    public void updateDiskCacheKey(@o0 MessageDigest messageDigest) {
        for (int i10 = 0; i10 < this.f75498c.size(); i10++) {
            ((h) this.f75498c.h(i10)).h(this.f75498c.l(i10), messageDigest);
        }
    }
}