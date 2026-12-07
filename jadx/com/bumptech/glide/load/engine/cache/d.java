package com.bumptech.glide.load.engine.cache;

import com.bumptech.glide.load.engine.cache.a;
import java.io.File;

/* JADX INFO: compiled from: DiskLruCacheFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class d implements a.InterfaceC0787a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f75189c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f75190d;

    /* JADX INFO: compiled from: DiskLruCacheFactory.java */
    class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f75191a;

        a(String str) {
            this.f75191a = str;
        }

        @Override // com.bumptech.glide.load.engine.cache.d.c
        public File a() {
            return new File(this.f75191a);
        }
    }

    /* JADX INFO: compiled from: DiskLruCacheFactory.java */
    class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f75192a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f75193b;

        b(String str, String str2) {
            this.f75192a = str;
            this.f75193b = str2;
        }

        @Override // com.bumptech.glide.load.engine.cache.d.c
        public File a() {
            return new File(this.f75192a, this.f75193b);
        }
    }

    /* JADX INFO: compiled from: DiskLruCacheFactory.java */
    public interface c {
        File a();
    }

    public d(String str, long j10) {
        this(new a(str), j10);
    }

    @Override // com.bumptech.glide.load.engine.cache.a.InterfaceC0787a
    public com.bumptech.glide.load.engine.cache.a build() {
        File fileA = this.f75190d.a();
        if (fileA == null) {
            return null;
        }
        if (fileA.mkdirs() || (fileA.exists() && fileA.isDirectory())) {
            return new e(fileA, this.f75189c);
        }
        return null;
    }

    public d(String str, String str2, long j10) {
        this(new b(str, str2), j10);
    }

    public d(c cVar, long j10) {
        this.f75189c = j10;
        this.f75190d = cVar;
    }
}