package com.bumptech.glide.load.engine.cache;

import android.util.Log;
import com.bumptech.glide.disklrucache.a;
import com.bumptech.glide.load.engine.cache.a;
import java.io.File;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: DiskLruCacheWrapper.java */
/* JADX INFO: loaded from: classes3.dex */
public class e implements a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f75194f = "DiskLruCacheWrapper";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f75195g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f75196h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static e f75197i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f75199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f75200c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.bumptech.glide.disklrucache.a f75202e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f75201d = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f75198a = new m();

    @Deprecated
    protected e(File file, long j10) {
        this.f75199b = file;
        this.f75200c = j10;
    }

    public static a d(File file, long j10) {
        return new e(file, j10);
    }

    @Deprecated
    public static synchronized a e(File file, long j10) {
        try {
            if (f75197i == null) {
                f75197i = new e(file, j10);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f75197i;
    }

    private synchronized com.bumptech.glide.disklrucache.a f() throws IOException {
        try {
            if (this.f75202e == null) {
                this.f75202e = com.bumptech.glide.disklrucache.a.K(this.f75199b, 1, 1, this.f75200c);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f75202e;
    }

    private synchronized void g() {
        this.f75202e = null;
    }

    @Override // com.bumptech.glide.load.engine.cache.a
    public void a(com.bumptech.glide.load.f fVar, a.b bVar) {
        com.bumptech.glide.disklrucache.a aVarF;
        String strB = this.f75198a.b(fVar);
        this.f75201d.a(strB);
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Objects.toString(fVar);
            }
            try {
                aVarF = f();
            } catch (IOException unused) {
                Log.isLoggable("DiskLruCacheWrapper", 5);
            }
            if (aVarF.z(strB) != null) {
                return;
            }
            a.c cVarV = aVarF.v(strB);
            if (cVarV == null) {
                throw new IllegalStateException("Had two simultaneous puts for: ".concat(strB));
            }
            try {
                if (bVar.a(cVarV.f(0))) {
                    cVarV.e();
                }
                cVarV.b();
            } catch (Throwable th) {
                cVarV.b();
                throw th;
            }
        } finally {
            this.f75201d.b(strB);
        }
    }

    @Override // com.bumptech.glide.load.engine.cache.a
    public File b(com.bumptech.glide.load.f fVar) {
        String strB = this.f75198a.b(fVar);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Objects.toString(fVar);
        }
        try {
            a.e eVarZ = f().z(strB);
            if (eVarZ != null) {
                return eVarZ.b(0);
            }
            return null;
        } catch (IOException unused) {
            Log.isLoggable("DiskLruCacheWrapper", 5);
            return null;
        }
    }

    @Override // com.bumptech.glide.load.engine.cache.a
    public void c(com.bumptech.glide.load.f fVar) {
        try {
            f().R(this.f75198a.b(fVar));
        } catch (IOException unused) {
            Log.isLoggable("DiskLruCacheWrapper", 5);
        }
    }

    @Override // com.bumptech.glide.load.engine.cache.a
    public synchronized void clear() {
        try {
            try {
                f().t();
            } catch (IOException unused) {
                Log.isLoggable("DiskLruCacheWrapper", 5);
            }
        } finally {
            g();
        }
    }
}