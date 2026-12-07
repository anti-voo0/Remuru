package com.bumptech.glide.load.engine;

import androidx.annotation.o0;
import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: compiled from: EngineKey.java */
/* JADX INFO: loaded from: classes3.dex */
class n implements com.bumptech.glide.load.f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f75399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f75400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f75401e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Class<?> f75402f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Class<?> f75403g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.bumptech.glide.load.f f75404h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map<Class<?>, com.bumptech.glide.load.m<?>> f75405i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.bumptech.glide.load.i f75406j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f75407k;

    n(Object obj, com.bumptech.glide.load.f fVar, int i10, int i11, Map<Class<?>, com.bumptech.glide.load.m<?>> map, Class<?> cls, Class<?> cls2, com.bumptech.glide.load.i iVar) {
        com.bumptech.glide.util.k.e(obj, "Argument must not be null");
        this.f75399c = obj;
        com.bumptech.glide.util.k.e(fVar, "Signature must not be null");
        this.f75404h = fVar;
        this.f75400d = i10;
        this.f75401e = i11;
        com.bumptech.glide.util.k.e(map, "Argument must not be null");
        this.f75405i = map;
        com.bumptech.glide.util.k.e(cls, "Resource class must not be null");
        this.f75402f = cls;
        com.bumptech.glide.util.k.e(cls2, "Transcode class must not be null");
        this.f75403g = cls2;
        com.bumptech.glide.util.k.e(iVar, "Argument must not be null");
        this.f75406j = iVar;
    }

    @Override // com.bumptech.glide.load.f
    public boolean equals(Object obj) {
        if (obj instanceof n) {
            n nVar = (n) obj;
            if (this.f75399c.equals(nVar.f75399c) && this.f75404h.equals(nVar.f75404h) && this.f75401e == nVar.f75401e && this.f75400d == nVar.f75400d && this.f75405i.equals(nVar.f75405i) && this.f75402f.equals(nVar.f75402f) && this.f75403g.equals(nVar.f75403g) && this.f75406j.equals(nVar.f75406j)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.load.f
    public int hashCode() {
        if (this.f75407k == 0) {
            int iHashCode = this.f75399c.hashCode();
            this.f75407k = iHashCode;
            int iHashCode2 = ((((this.f75404h.hashCode() + (iHashCode * 31)) * 31) + this.f75400d) * 31) + this.f75401e;
            this.f75407k = iHashCode2;
            int iHashCode3 = this.f75405i.hashCode() + (iHashCode2 * 31);
            this.f75407k = iHashCode3;
            int iHashCode4 = this.f75402f.hashCode() + (iHashCode3 * 31);
            this.f75407k = iHashCode4;
            int iHashCode5 = this.f75403g.hashCode() + (iHashCode4 * 31);
            this.f75407k = iHashCode5;
            this.f75407k = this.f75406j.hashCode() + (iHashCode5 * 31);
        }
        return this.f75407k;
    }

    public String toString() {
        return "EngineKey{model=" + this.f75399c + ", width=" + this.f75400d + ", height=" + this.f75401e + ", resourceClass=" + this.f75402f + ", transcodeClass=" + this.f75403g + ", signature=" + this.f75404h + ", hashCode=" + this.f75407k + ", transformations=" + this.f75405i + ", options=" + this.f75406j + '}';
    }

    @Override // com.bumptech.glide.load.f
    public void updateDiskCacheKey(@o0 MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }
}