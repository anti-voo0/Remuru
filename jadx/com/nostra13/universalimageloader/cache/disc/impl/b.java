package com.nostra13.universalimageloader.cache.disc.impl;

import android.graphics.Bitmap;
import com.nostra13.universalimageloader.utils.c;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: LimitedAgeDiskCache.java */
/* JADX INFO: loaded from: classes5.dex */
public class b extends a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f93019l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Map<File, Long> f93020m;

    public b(File file, File file2, d8.a aVar, long j10) {
        super(file, file2, aVar);
        this.f93020m = Collections.synchronizedMap(new HashMap());
        this.f93019l = j10 * 1000;
    }

    private void h(String str) {
        File fileA = a(str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        fileA.setLastModified(jCurrentTimeMillis);
        this.f93020m.put(fileA, Long.valueOf(jCurrentTimeMillis));
    }

    @Override // com.nostra13.universalimageloader.cache.disc.impl.a, c8.a
    public boolean c(String str, Bitmap bitmap) throws IOException {
        boolean zC = super.c(str, bitmap);
        h(str);
        return zC;
    }

    @Override // com.nostra13.universalimageloader.cache.disc.impl.a, c8.a
    public void clear() {
        super.clear();
        this.f93020m.clear();
    }

    @Override // com.nostra13.universalimageloader.cache.disc.impl.a, c8.a
    public boolean d(String str, InputStream inputStream, c.a aVar) throws Throwable {
        boolean zD = super.d(str, inputStream, aVar);
        h(str);
        return zD;
    }

    @Override // com.nostra13.universalimageloader.cache.disc.impl.a, c8.a
    public File get(String str) {
        boolean z10;
        File fileA = a(str);
        if (fileA.exists()) {
            Long lValueOf = this.f93020m.get(fileA);
            if (lValueOf == null) {
                lValueOf = Long.valueOf(fileA.lastModified());
                z10 = false;
            } else {
                z10 = true;
            }
            if (System.currentTimeMillis() - lValueOf.longValue() > this.f93019l) {
                fileA.delete();
                this.f93020m.remove(fileA);
                return fileA;
            }
            if (!z10) {
                this.f93020m.put(fileA, lValueOf);
            }
        }
        return fileA;
    }

    @Override // com.nostra13.universalimageloader.cache.disc.impl.a, c8.a
    public boolean remove(String str) {
        this.f93020m.remove(a(str));
        return super.remove(str);
    }

    public b(File file, long j10) {
        this(file, null, new d8.b(), j10);
    }

    public b(File file, File file2, long j10) {
        this(file, file2, new d8.b(), j10);
    }
}