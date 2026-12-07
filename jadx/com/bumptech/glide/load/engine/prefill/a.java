package com.bumptech.glide.load.engine.prefill;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.m1;
import androidx.annotation.o0;
import com.bumptech.glide.load.engine.bitmap_recycle.e;
import com.bumptech.glide.load.engine.cache.j;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.resource.bitmap.g;
import com.bumptech.glide.util.m;
import java.security.MessageDigest;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: BitmapPreFillRunner.java */
/* JADX INFO: loaded from: classes3.dex */
final class a implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final long f75417k = 32;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final long f75418l = 40;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final int f75419m = 4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f75421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j f75422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f75423c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C0794a f75424d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set<d> f75425e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Handler f75426f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f75427g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f75428h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @m1
    static final String f75415i = "PreFillRunner";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final C0794a f75416j = new C0794a();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final long f75420n = TimeUnit.SECONDS.toMillis(1);

    /* JADX INFO: renamed from: com.bumptech.glide.load.engine.prefill.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BitmapPreFillRunner.java */
    @m1
    static class C0794a {
        C0794a() {
        }

        long a() {
            return SystemClock.currentThreadTimeMillis();
        }
    }

    /* JADX INFO: compiled from: BitmapPreFillRunner.java */
    private static final class b implements f {
        b() {
        }

        @Override // com.bumptech.glide.load.f
        public void updateDiskCacheKey(@o0 MessageDigest messageDigest) {
            throw new UnsupportedOperationException();
        }
    }

    public a(e eVar, j jVar, c cVar) {
        this(eVar, jVar, cVar, f75416j, new Handler(Looper.getMainLooper()));
    }

    private long c() {
        return this.f75422b.a() - this.f75422b.e();
    }

    private long d() {
        long j10 = this.f75427g;
        this.f75427g = Math.min(4 * j10, f75420n);
        return j10;
    }

    private boolean e(long j10) {
        return this.f75424d.a() - j10 >= f75417k;
    }

    @m1
    boolean a() {
        Bitmap bitmapCreateBitmap;
        long jA = this.f75424d.a();
        while (!this.f75423c.b() && !e(jA)) {
            d dVarC = this.f75423c.c();
            if (this.f75425e.contains(dVarC)) {
                bitmapCreateBitmap = Bitmap.createBitmap(dVarC.d(), dVarC.b(), dVarC.a());
            } else {
                this.f75425e.add(dVarC);
                bitmapCreateBitmap = this.f75421a.g(dVarC.d(), dVarC.b(), dVarC.a());
            }
            if (c() >= m.h(bitmapCreateBitmap)) {
                this.f75422b.f(new b(), g.e(bitmapCreateBitmap, this.f75421a));
            } else {
                this.f75421a.e(bitmapCreateBitmap);
            }
            if (Log.isLoggable("PreFillRunner", 3)) {
                dVarC.d();
                Objects.toString(dVarC.a());
            }
        }
        return (this.f75428h || this.f75423c.b()) ? false : true;
    }

    public void b() {
        this.f75428h = true;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (a()) {
            this.f75426f.postDelayed(this, d());
        }
    }

    @m1
    a(e eVar, j jVar, c cVar, C0794a c0794a, Handler handler) {
        this.f75425e = new HashSet();
        this.f75427g = f75418l;
        this.f75421a = eVar;
        this.f75422b = jVar;
        this.f75423c = cVar;
        this.f75424d = c0794a;
        this.f75426f = handler;
    }
}