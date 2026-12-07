package com.bumptech.glide.load.engine.cache;

import android.content.Context;
import androidx.annotation.q0;
import com.bumptech.glide.load.engine.cache.d;
import java.io.File;

/* JADX INFO: compiled from: ExternalPreferredCacheDiskCacheFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public final class g extends d {

    /* JADX INFO: compiled from: ExternalPreferredCacheDiskCacheFactory.java */
    class a implements d.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f75205a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f75206b;

        a(Context context, String str) {
            this.f75205a = context;
            this.f75206b = str;
        }

        @q0
        private File b() {
            File cacheDir = this.f75205a.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            return this.f75206b != null ? new File(cacheDir, this.f75206b) : cacheDir;
        }

        @Override // com.bumptech.glide.load.engine.cache.d.c
        public File a() {
            File externalCacheDir;
            File fileB = b();
            return ((fileB == null || !fileB.exists()) && (externalCacheDir = this.f75205a.getExternalCacheDir()) != null && externalCacheDir.canWrite()) ? this.f75206b != null ? new File(externalCacheDir, this.f75206b) : externalCacheDir : fileB;
        }
    }

    public g(Context context) {
        this(context, "image_manager_disk_cache", 262144000L);
    }

    public g(Context context, long j10) {
        this(context, "image_manager_disk_cache", j10);
    }

    public g(Context context, String str, long j10) {
        super(new a(context, str), j10);
    }
}