package com.nostra13.universalimageloader.cache.disc.impl;

import android.graphics.Bitmap;
import com.nostra13.universalimageloader.utils.c;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: BaseDiskCache.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a implements c8.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f93008g = 32768;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f93010i = 100;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final File f93013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final File f93014b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final d8.a f93015c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f93016d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected Bitmap.CompressFormat f93017e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected int f93018f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f93011j = " argument must be not null";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f93012k = ".tmp";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Bitmap.CompressFormat f93009h = Bitmap.CompressFormat.PNG;

    public a(File file) {
        this(file, null);
    }

    protected File a(String str) {
        File file;
        String strA = this.f93015c.a(str);
        File file2 = this.f93013a;
        if (!file2.exists() && !this.f93013a.mkdirs() && (file = this.f93014b) != null && (file.exists() || this.f93014b.mkdirs())) {
            file2 = this.f93014b;
        }
        return new File(file2, strA);
    }

    @Override // c8.a
    public File b() {
        return this.f93013a;
    }

    @Override // c8.a
    public boolean c(String str, Bitmap bitmap) throws IOException {
        File fileA = a(str);
        File file = new File(fileA.getAbsolutePath() + ".tmp");
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file), this.f93016d);
        try {
            boolean zCompress = bitmap.compress(this.f93017e, this.f93018f, bufferedOutputStream);
            com.nostra13.universalimageloader.utils.c.a(bufferedOutputStream);
            if (zCompress && !file.renameTo(fileA)) {
                zCompress = false;
            }
            if (!zCompress) {
                file.delete();
            }
            bitmap.recycle();
            return zCompress;
        } catch (Throwable th) {
            com.nostra13.universalimageloader.utils.c.a(bufferedOutputStream);
            file.delete();
            throw th;
        }
    }

    @Override // c8.a
    public void clear() {
        File[] fileArrListFiles = this.f93013a.listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                file.delete();
            }
        }
    }

    @Override // c8.a
    public void close() {
    }

    @Override // c8.a
    public boolean d(String str, InputStream inputStream, c.a aVar) throws Throwable {
        boolean zC;
        File fileA = a(str);
        File file = new File(fileA.getAbsolutePath() + ".tmp");
        try {
            try {
                zC = com.nostra13.universalimageloader.utils.c.c(inputStream, new BufferedOutputStream(new FileOutputStream(file), this.f93016d), aVar, this.f93016d);
                try {
                    boolean z10 = (!zC || file.renameTo(fileA)) ? zC : false;
                    if (!z10) {
                        file.delete();
                    }
                    return z10;
                } catch (Throwable th) {
                    th = th;
                    if (!((!zC || file.renameTo(fileA)) ? zC : false)) {
                        file.delete();
                    }
                    throw th;
                }
            } finally {
            }
        } catch (Throwable th2) {
            th = th2;
            zC = false;
        }
    }

    public void e(int i10) {
        this.f93016d = i10;
    }

    public void f(Bitmap.CompressFormat compressFormat) {
        this.f93017e = compressFormat;
    }

    public void g(int i10) {
        this.f93018f = i10;
    }

    @Override // c8.a
    public File get(String str) {
        return a(str);
    }

    @Override // c8.a
    public boolean remove(String str) {
        return a(str).delete();
    }

    public a(File file, File file2) {
        this(file, file2, new d8.b());
    }

    public a(File file, File file2, d8.a aVar) {
        this.f93016d = 32768;
        this.f93017e = f93009h;
        this.f93018f = 100;
        if (file == null) {
            throw new IllegalArgumentException("cacheDir argument must be not null");
        }
        if (aVar != null) {
            this.f93013a = file;
            this.f93014b = file2;
            this.f93015c = aVar;
            return;
        }
        throw new IllegalArgumentException("fileNameGenerator argument must be not null");
    }
}