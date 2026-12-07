package com.nostra13.universalimageloader.cache.memory;

import android.graphics.Bitmap;
import com.nostra13.universalimageloader.utils.d;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: LimitedMemoryCache.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f93088e = 16;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f93089f = 16777216;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f93090b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<Bitmap> f93092d = Collections.synchronizedList(new LinkedList());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicInteger f93091c = new AtomicInteger();

    public b(int i10) {
        this.f93090b = i10;
        if (i10 > 16777216) {
            d.i("You set too large memory cache size (more than %1$d Mb)", 16);
        }
    }

    @Override // com.nostra13.universalimageloader.cache.memory.a, com.nostra13.universalimageloader.cache.memory.c
    public boolean a(String str, Bitmap bitmap) {
        boolean z10;
        int iC = c(bitmap);
        int iD = d();
        int iAddAndGet = this.f93091c.get();
        if (iC < iD) {
            while (iAddAndGet + iC > iD) {
                Bitmap bitmapE = e();
                if (this.f93092d.remove(bitmapE)) {
                    iAddAndGet = this.f93091c.addAndGet(-c(bitmapE));
                }
            }
            this.f93092d.add(bitmap);
            this.f93091c.addAndGet(iC);
            z10 = true;
        } else {
            z10 = false;
        }
        super.a(str, bitmap);
        return z10;
    }

    protected abstract int c(Bitmap bitmap);

    @Override // com.nostra13.universalimageloader.cache.memory.a, com.nostra13.universalimageloader.cache.memory.c
    public void clear() {
        this.f93092d.clear();
        this.f93091c.set(0);
        super.clear();
    }

    protected int d() {
        return this.f93090b;
    }

    protected abstract Bitmap e();

    @Override // com.nostra13.universalimageloader.cache.memory.a, com.nostra13.universalimageloader.cache.memory.c
    public Bitmap remove(String str) {
        Bitmap bitmap = super.get(str);
        if (bitmap != null && this.f93092d.remove(bitmap)) {
            this.f93091c.addAndGet(-c(bitmap));
        }
        return super.remove(str);
    }
}