package com.bumptech.glide.load.engine.cache;

import android.content.Context;
import com.bumptech.glide.load.engine.cache.d;
import java.io.File;

/* JADX INFO: compiled from: ExternalCacheDiskCacheFactory.java */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class f extends d {

    /* JADX INFO: compiled from: ExternalCacheDiskCacheFactory.java */
    class a implements d.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f75203a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f75204b;

        a(Context context, String str) {
            this.f75203a = context;
            this.f75204b = str;
        }

        @Override // com.bumptech.glide.load.engine.cache.d.c
        public File a() {
            File externalCacheDir = this.f75203a.getExternalCacheDir();
            if (externalCacheDir == null) {
                return null;
            }
            return this.f75204b != null ? new File(externalCacheDir, this.f75204b) : externalCacheDir;
        }
    }

    public f(Context context) {
        this(context, "image_manager_disk_cache", 262144000);
    }

    public f(Context context, int i10) {
        this(context, "image_manager_disk_cache", i10);
    }

    public f(Context context, String str, int i10) {
        super(new a(context, str), i10);
    }
}