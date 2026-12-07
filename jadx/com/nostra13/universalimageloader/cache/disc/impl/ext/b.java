package com.nostra13.universalimageloader.cache.disc.impl.ext;

import android.graphics.Bitmap;
import com.nostra13.universalimageloader.cache.disc.impl.ext.a;
import com.nostra13.universalimageloader.utils.c;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: LruDiskCache.java */
/* JADX INFO: loaded from: classes5.dex */
public class b implements c8.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f93066g = 32768;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f93068i = 100;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected a f93071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private File f93072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final d8.a f93073c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f93074d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected Bitmap.CompressFormat f93075e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected int f93076f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f93069j = " argument must be not null";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f93070k = " argument must be positive number";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Bitmap.CompressFormat f93067h = Bitmap.CompressFormat.PNG;

    public b(File file, d8.a aVar, long j10) throws IOException {
        this(file, null, aVar, j10, 0);
    }

    private String a(String str) {
        return this.f93073c.a(str);
    }

    private void e(File file, File file2, long j10, int i10) throws IOException {
        b bVar;
        try {
            this.f93071a = a.N(file, 1, 1, j10, i10);
        } catch (IOException e10) {
            com.nostra13.universalimageloader.utils.d.d(e10);
            if (file2 != null) {
                bVar = this;
                bVar.e(file2, null, j10, i10);
            } else {
                bVar = this;
            }
            if (bVar.f93071a == null) {
                throw e10;
            }
        }
    }

    @Override // c8.a
    public File b() {
        return this.f93071a.C();
    }

    @Override // c8.a
    public boolean c(String str, Bitmap bitmap) throws IOException {
        a.c cVarX = this.f93071a.x(this.f93073c.a(str));
        if (cVarX == null) {
            return false;
        }
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(cVarX.i(0), this.f93074d);
        try {
            boolean zCompress = bitmap.compress(this.f93075e, this.f93076f, bufferedOutputStream);
            if (zCompress) {
                cVarX.f();
                return zCompress;
            }
            cVarX.a();
            return zCompress;
        } finally {
            com.nostra13.universalimageloader.utils.c.a(bufferedOutputStream);
        }
    }

    @Override // c8.a
    public void clear() {
        try {
            this.f93071a.u();
        } catch (IOException e10) {
            com.nostra13.universalimageloader.utils.d.d(e10);
        }
        try {
            e(this.f93071a.C(), this.f93072b, this.f93071a.H(), this.f93071a.D());
        } catch (IOException e11) {
            com.nostra13.universalimageloader.utils.d.d(e11);
        }
    }

    @Override // c8.a
    public void close() {
        try {
            this.f93071a.close();
        } catch (IOException e10) {
            com.nostra13.universalimageloader.utils.d.d(e10);
        }
        this.f93071a = null;
    }

    @Override // c8.a
    public boolean d(String str, InputStream inputStream, c.a aVar) throws IOException {
        a.c cVarX = this.f93071a.x(this.f93073c.a(str));
        if (cVarX == null) {
            return false;
        }
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(cVarX.i(0), this.f93074d);
        try {
            boolean zC = com.nostra13.universalimageloader.utils.c.c(inputStream, bufferedOutputStream, aVar, this.f93074d);
            com.nostra13.universalimageloader.utils.c.a(bufferedOutputStream);
            if (zC) {
                cVarX.f();
                return zC;
            }
            cVarX.a();
            return zC;
        } catch (Throwable th) {
            com.nostra13.universalimageloader.utils.c.a(bufferedOutputStream);
            cVarX.a();
            throw th;
        }
    }

    public void f(int i10) {
        this.f93074d = i10;
    }

    public void g(Bitmap.CompressFormat compressFormat) {
        this.f93075e = compressFormat;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0030  */
    /* JADX WARN: Type inference failed for: r5v3 */
    @Override // c8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public File get(String str) throws Throwable {
        a.e eVarA;
        File fileB = null;
        try {
        } catch (Throwable th) {
            th = th;
        }
        try {
            try {
                try {
                    eVarA = this.f93071a.A(this.f93073c.a(str));
                    if (eVarA != null) {
                        try {
                            fileB = eVarA.b(0);
                        } catch (IOException e10) {
                            e = e10;
                            com.nostra13.universalimageloader.utils.d.d(e);
                            if (eVarA != null) {
                            }
                            return null;
                        }
                    }
                    if (eVarA != null) {
                        eVarA.close();
                    }
                    return fileB;
                } catch (IOException e11) {
                    e = e11;
                    eVarA = null;
                    com.nostra13.universalimageloader.utils.d.d(e);
                    if (eVarA != null) {
                        eVarA.close();
                    }
                    return null;
                }
            } catch (IOException e12) {
                e = e12;
            }
        } catch (Throwable th2) {
            th = th2;
            str = 0;
            if (str != 0) {
                str.close();
            }
            throw th;
        }
    }

    public void h(int i10) {
        this.f93076f = i10;
    }

    @Override // c8.a
    public boolean remove(String str) {
        try {
            return this.f93071a.V(this.f93073c.a(str));
        } catch (IOException e10) {
            com.nostra13.universalimageloader.utils.d.d(e10);
            return false;
        }
    }

    public b(File file, File file2, d8.a aVar, long j10, int i10) throws IOException {
        this.f93074d = 32768;
        this.f93075e = f93067h;
        this.f93076f = 100;
        if (file == null) {
            throw new IllegalArgumentException("cacheDir argument must be not null");
        }
        if (j10 < 0) {
            throw new IllegalArgumentException("cacheMaxSize argument must be positive number");
        }
        if (i10 < 0) {
            throw new IllegalArgumentException("cacheMaxFileCount argument must be positive number");
        }
        if (aVar == null) {
            throw new IllegalArgumentException("fileNameGenerator argument must be not null");
        }
        long j11 = j10 == 0 ? Long.MAX_VALUE : j10;
        i10 = i10 == 0 ? Integer.MAX_VALUE : i10;
        this.f93072b = file2;
        this.f93073c = aVar;
        e(file, file2, j11, i10);
    }
}