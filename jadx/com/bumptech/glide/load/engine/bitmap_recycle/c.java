package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import androidx.annotation.m1;
import androidx.camera.camera2.internal.i1;

/* JADX INFO: compiled from: AttributeStrategy.java */
/* JADX INFO: loaded from: classes3.dex */
class c implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f75112a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h<a, Bitmap> f75113b = new h<>();

    /* JADX INFO: compiled from: AttributeStrategy.java */
    @m1
    static class a implements m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f75114a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f75115b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f75116c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Bitmap.Config f75117d;

        public a(b bVar) {
            this.f75114a = bVar;
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.m
        public void a() {
            this.f75114a.c(this);
        }

        public void b(int i10, int i11, Bitmap.Config config) {
            this.f75115b = i10;
            this.f75116c = i11;
            this.f75117d = config;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.f75115b == aVar.f75115b && this.f75116c == aVar.f75116c && this.f75117d == aVar.f75117d) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i10 = ((this.f75115b * 31) + this.f75116c) * 31;
            Bitmap.Config config = this.f75117d;
            return i10 + (config != null ? config.hashCode() : 0);
        }

        public String toString() {
            return c.d(this.f75115b, this.f75116c, this.f75117d);
        }
    }

    /* JADX INFO: compiled from: AttributeStrategy.java */
    @m1
    static class b extends d<a> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.bumptech.glide.load.engine.bitmap_recycle.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public a a() {
            return new a(this);
        }

        a e(int i10, int i11, Bitmap.Config config) {
            a aVarB = b();
            aVarB.b(i10, i11, config);
            return aVarB;
        }
    }

    c() {
    }

    static String d(int i10, int i11, Bitmap.Config config) {
        StringBuilder sbA = i1.a("[", i10, "x", i11, "], ");
        sbA.append(config);
        return sbA.toString();
    }

    private static String g(Bitmap bitmap) {
        return d(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.l
    public String a(int i10, int i11, Bitmap.Config config) {
        return d(i10, i11, config);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.l
    public int b(Bitmap bitmap) {
        return com.bumptech.glide.util.m.h(bitmap);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.l
    public String c(Bitmap bitmap) {
        return g(bitmap);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.l
    public void e(Bitmap bitmap) {
        this.f75113b.d(this.f75112a.e(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig()), bitmap);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.l
    public Bitmap f(int i10, int i11, Bitmap.Config config) {
        return this.f75113b.a(this.f75112a.e(i10, i11, config));
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.l
    public Bitmap removeLast() {
        return this.f75113b.f();
    }

    public String toString() {
        return "AttributeStrategy:\n  " + this.f75113b;
    }
}