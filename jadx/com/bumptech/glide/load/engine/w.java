package com.bumptech.glide.load.engine;

import androidx.annotation.o0;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: compiled from: ResourceCacheKey.java */
/* JADX INFO: loaded from: classes3.dex */
final class w implements com.bumptech.glide.load.f {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final com.bumptech.glide.util.h<Class<?>, byte[]> f75468k = new com.bumptech.glide.util.h<>(50);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.bitmap_recycle.b f75469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.bumptech.glide.load.f f75470d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.bumptech.glide.load.f f75471e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f75472f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f75473g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Class<?> f75474h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.bumptech.glide.load.i f75475i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.bumptech.glide.load.m<?> f75476j;

    w(com.bumptech.glide.load.engine.bitmap_recycle.b bVar, com.bumptech.glide.load.f fVar, com.bumptech.glide.load.f fVar2, int i10, int i11, com.bumptech.glide.load.m<?> mVar, Class<?> cls, com.bumptech.glide.load.i iVar) {
        this.f75469c = bVar;
        this.f75470d = fVar;
        this.f75471e = fVar2;
        this.f75472f = i10;
        this.f75473g = i11;
        this.f75476j = mVar;
        this.f75474h = cls;
        this.f75475i = iVar;
    }

    private byte[] a() {
        com.bumptech.glide.util.h<Class<?>, byte[]> hVar = f75468k;
        byte[] bArrK = hVar.k(this.f75474h);
        if (bArrK != null) {
            return bArrK;
        }
        byte[] bytes = this.f75474h.getName().getBytes(com.bumptech.glide.load.f.f75491b);
        hVar.o(this.f75474h, bytes);
        return bytes;
    }

    @Override // com.bumptech.glide.load.f
    public boolean equals(Object obj) {
        if (obj instanceof w) {
            w wVar = (w) obj;
            if (this.f75473g == wVar.f75473g && this.f75472f == wVar.f75472f && com.bumptech.glide.util.m.d(this.f75476j, wVar.f75476j) && this.f75474h.equals(wVar.f75474h) && this.f75470d.equals(wVar.f75470d) && this.f75471e.equals(wVar.f75471e) && this.f75475i.equals(wVar.f75475i)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.load.f
    public int hashCode() {
        int iHashCode = ((((this.f75471e.hashCode() + (this.f75470d.hashCode() * 31)) * 31) + this.f75472f) * 31) + this.f75473g;
        com.bumptech.glide.load.m<?> mVar = this.f75476j;
        if (mVar != null) {
            iHashCode = (iHashCode * 31) + mVar.hashCode();
        }
        return this.f75475i.hashCode() + ((this.f75474h.hashCode() + (iHashCode * 31)) * 31);
    }

    public String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f75470d + ", signature=" + this.f75471e + ", width=" + this.f75472f + ", height=" + this.f75473g + ", decodedResourceClass=" + this.f75474h + ", transformation='" + this.f75476j + "', options=" + this.f75475i + '}';
    }

    @Override // com.bumptech.glide.load.f
    public void updateDiskCacheKey(@o0 MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.f75469c.e(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.f75472f).putInt(this.f75473g).array();
        this.f75471e.updateDiskCacheKey(messageDigest);
        this.f75470d.updateDiskCacheKey(messageDigest);
        messageDigest.update(bArr);
        com.bumptech.glide.load.m<?> mVar = this.f75476j;
        if (mVar != null) {
            mVar.updateDiskCacheKey(messageDigest);
        }
        this.f75475i.updateDiskCacheKey(messageDigest);
        messageDigest.update(a());
        this.f75469c.put(bArr);
    }
}