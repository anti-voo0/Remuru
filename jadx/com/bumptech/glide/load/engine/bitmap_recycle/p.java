package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import androidx.annotation.m1;
import androidx.annotation.q0;
import androidx.annotation.x0;
import androidx.camera.camera2.internal.y4;
import java.util.NavigableMap;

/* JADX INFO: compiled from: SizeStrategy.java */
/* JADX INFO: loaded from: classes3.dex */
@x0(19)
final class p implements l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f75166d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f75167a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h<a, Bitmap> f75168b = new h<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final NavigableMap<Integer, Integer> f75169c = new n();

    /* JADX INFO: compiled from: SizeStrategy.java */
    @m1
    static final class a implements m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f75170a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f75171b;

        a(b bVar) {
            this.f75170a = bVar;
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.m
        public void a() {
            this.f75170a.c(this);
        }

        public void b(int i10) {
            this.f75171b = i10;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && this.f75171b == ((a) obj).f75171b;
        }

        public int hashCode() {
            return this.f75171b;
        }

        public String toString() {
            return p.g(this.f75171b);
        }
    }

    /* JADX INFO: compiled from: SizeStrategy.java */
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

        public a e(int i10) {
            a aVar = (a) super.b();
            aVar.f75171b = i10;
            return aVar;
        }
    }

    p() {
    }

    private void d(Integer num) {
        Integer num2 = this.f75169c.get(num);
        if (num2.intValue() == 1) {
            this.f75169c.remove(num);
        } else {
            this.f75169c.put(num, Integer.valueOf(num2.intValue() - 1));
        }
    }

    static String g(int i10) {
        return y4.a("[", i10, "]");
    }

    private static String h(Bitmap bitmap) {
        return g(com.bumptech.glide.util.m.h(bitmap));
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.l
    public String a(int i10, int i11, Bitmap.Config config) {
        return g(com.bumptech.glide.util.m.g(i10, i11, config));
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.l
    public int b(Bitmap bitmap) {
        return com.bumptech.glide.util.m.h(bitmap);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.l
    public String c(Bitmap bitmap) {
        return h(bitmap);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.l
    public void e(Bitmap bitmap) {
        a aVarE = this.f75167a.e(com.bumptech.glide.util.m.h(bitmap));
        this.f75168b.d(aVarE, bitmap);
        Integer num = this.f75169c.get(Integer.valueOf(aVarE.f75171b));
        this.f75169c.put(Integer.valueOf(aVarE.f75171b), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.l
    @q0
    public Bitmap f(int i10, int i11, Bitmap.Config config) {
        int iG = com.bumptech.glide.util.m.g(i10, i11, config);
        a aVarE = this.f75167a.e(iG);
        Integer numCeilingKey = this.f75169c.ceilingKey(Integer.valueOf(iG));
        if (numCeilingKey != null && numCeilingKey.intValue() != iG && numCeilingKey.intValue() <= iG * 8) {
            this.f75167a.c(aVarE);
            aVarE = this.f75167a.e(numCeilingKey.intValue());
        }
        Bitmap bitmap = (Bitmap) this.f75168b.a(aVarE);
        if (bitmap != null) {
            bitmap.reconfigure(i10, i11, config);
            d(numCeilingKey);
        }
        return bitmap;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.l
    @q0
    public Bitmap removeLast() {
        Bitmap bitmap = (Bitmap) this.f75168b.f();
        if (bitmap != null) {
            d(Integer.valueOf(com.bumptech.glide.util.m.h(bitmap)));
        }
        return bitmap;
    }

    public String toString() {
        return "SizeStrategy:\n  " + this.f75168b + "\n  SortedSizes" + this.f75169c;
    }
}