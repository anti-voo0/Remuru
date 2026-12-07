package com.bumptech.glide.load.engine.bitmap_recycle;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.o0;
import androidx.annotation.q0;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: LruBitmapPool.java */
/* JADX INFO: loaded from: classes3.dex */
public class k implements e {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f75140k = "LruBitmapPool";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Bitmap.Config f75141l = Bitmap.Config.ARGB_8888;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f75142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<Bitmap.Config> f75143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f75144c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f75145d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f75146e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f75147f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f75148g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f75149h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f75150i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f75151j;

    /* JADX INFO: compiled from: LruBitmapPool.java */
    private interface a {
        void a(Bitmap bitmap);

        void b(Bitmap bitmap);
    }

    /* JADX INFO: compiled from: LruBitmapPool.java */
    private static final class b implements a {
        b() {
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.k.a
        public void a(Bitmap bitmap) {
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.k.a
        public void b(Bitmap bitmap) {
        }
    }

    /* JADX INFO: compiled from: LruBitmapPool.java */
    private static class c implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set<Bitmap> f75152a = Collections.synchronizedSet(new HashSet());

        private c() {
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.k.a
        public void a(Bitmap bitmap) {
            if (!this.f75152a.contains(bitmap)) {
                this.f75152a.add(bitmap);
                return;
            }
            throw new IllegalStateException("Can't add already added bitmap: " + bitmap + " [" + bitmap.getWidth() + "x" + bitmap.getHeight() + "]");
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.k.a
        public void b(Bitmap bitmap) {
            if (!this.f75152a.contains(bitmap)) {
                throw new IllegalStateException("Cannot remove bitmap not in tracker");
            }
            this.f75152a.remove(bitmap);
        }
    }

    k(long j10, l lVar, Set<Bitmap.Config> set) {
        this.f75144c = j10;
        this.f75146e = j10;
        this.f75142a = lVar;
        this.f75143b = set;
        this.f75145d = new b();
    }

    @TargetApi(26)
    private static void h(Bitmap.Config config) {
        if (config != Bitmap.Config.HARDWARE) {
            return;
        }
        throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
    }

    @o0
    private static Bitmap i(int i10, int i11, @q0 Bitmap.Config config) {
        if (config == null) {
            config = f75141l;
        }
        return Bitmap.createBitmap(i10, i11, config);
    }

    private void j() {
        if (Log.isLoggable("LruBitmapPool", 2)) {
            k();
        }
    }

    private void k() {
        Objects.toString(this.f75142a);
    }

    private void l() {
        v(this.f75146e);
    }

    @TargetApi(26)
    private static Set<Bitmap.Config> o() {
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        hashSet.add(null);
        hashSet.remove(Bitmap.Config.HARDWARE);
        return Collections.unmodifiableSet(hashSet);
    }

    private static l p() {
        return new o();
    }

    @q0
    private synchronized Bitmap q(int i10, int i11, @q0 Bitmap.Config config) {
        Bitmap bitmapF;
        try {
            h(config);
            bitmapF = this.f75142a.f(i10, i11, config != null ? config : f75141l);
            if (bitmapF == null) {
                if (Log.isLoggable("LruBitmapPool", 3)) {
                    this.f75142a.a(i10, i11, config);
                }
                this.f75149h++;
            } else {
                this.f75148g++;
                this.f75147f -= (long) this.f75142a.b(bitmapF);
                this.f75145d.b(bitmapF);
                bitmapF.setHasAlpha(true);
                bitmapF.setPremultiplied(true);
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                this.f75142a.a(i10, i11, config);
            }
            j();
        } catch (Throwable th) {
            throw th;
        }
        return bitmapF;
    }

    @TargetApi(19)
    private static void s(Bitmap bitmap) {
        bitmap.setPremultiplied(true);
    }

    private static void u(Bitmap bitmap) {
        bitmap.setHasAlpha(true);
        bitmap.setPremultiplied(true);
    }

    private synchronized void v(long j10) {
        while (this.f75147f > j10) {
            try {
                Bitmap bitmapRemoveLast = this.f75142a.removeLast();
                if (bitmapRemoveLast == null) {
                    if (Log.isLoggable("LruBitmapPool", 5)) {
                        k();
                    }
                    this.f75147f = 0L;
                    return;
                } else {
                    this.f75145d.b(bitmapRemoveLast);
                    this.f75147f -= (long) this.f75142a.b(bitmapRemoveLast);
                    this.f75151j++;
                    if (Log.isLoggable("LruBitmapPool", 3)) {
                        this.f75142a.c(bitmapRemoveLast);
                    }
                    j();
                    bitmapRemoveLast.recycle();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.e
    public long a() {
        return this.f75146e;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.e
    @SuppressLint({"InlinedApi"})
    public void b(int i10) {
        Log.isLoggable("LruBitmapPool", 3);
        if (i10 >= 40 || i10 >= 20) {
            c();
        } else if (i10 >= 20 || i10 == 15) {
            v(a() / 2);
        }
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.e
    public void c() {
        Log.isLoggable("LruBitmapPool", 3);
        v(0L);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.e
    public synchronized void d(float f10) {
        this.f75146e = Math.round(this.f75144c * f10);
        l();
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.e
    public synchronized void e(Bitmap bitmap) {
        try {
            if (bitmap == null) {
                throw new NullPointerException("Bitmap must not be null");
            }
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
            if (bitmap.isMutable() && this.f75142a.b(bitmap) <= this.f75146e && this.f75143b.contains(bitmap.getConfig())) {
                int iB = this.f75142a.b(bitmap);
                this.f75142a.e(bitmap);
                this.f75145d.a(bitmap);
                this.f75150i++;
                this.f75147f += (long) iB;
                if (Log.isLoggable("LruBitmapPool", 2)) {
                    this.f75142a.c(bitmap);
                }
                j();
                l();
                return;
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                this.f75142a.c(bitmap);
                bitmap.isMutable();
                this.f75143b.contains(bitmap.getConfig());
            }
            bitmap.recycle();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.e
    @o0
    public Bitmap f(int i10, int i11, Bitmap.Config config) {
        Bitmap bitmapQ = q(i10, i11, config);
        if (bitmapQ == null) {
            return i(i10, i11, config);
        }
        bitmapQ.eraseColor(0);
        return bitmapQ;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.e
    @o0
    public Bitmap g(int i10, int i11, Bitmap.Config config) {
        Bitmap bitmapQ = q(i10, i11, config);
        return bitmapQ == null ? i(i10, i11, config) : bitmapQ;
    }

    public long m() {
        return this.f75151j;
    }

    public long n() {
        return this.f75147f;
    }

    public long r() {
        return this.f75148g;
    }

    public long t() {
        return this.f75149h;
    }

    public k(long j10) {
        this(j10, new o(), o());
    }

    public k(long j10, Set<Bitmap.Config> set) {
        this(j10, new o(), set);
    }
}