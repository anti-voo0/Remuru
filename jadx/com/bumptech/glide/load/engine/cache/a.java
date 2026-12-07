package com.bumptech.glide.load.engine.cache;

import androidx.annotation.o0;
import androidx.annotation.q0;
import java.io.File;

/* JADX INFO: compiled from: DiskCache.java */
/* JADX INFO: loaded from: classes3.dex */
public interface a {

    /* JADX INFO: renamed from: com.bumptech.glide.load.engine.cache.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DiskCache.java */
    public interface InterfaceC0787a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final int f75181a = 262144000;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final String f75182b = "image_manager_disk_cache";

        @q0
        a build();
    }

    /* JADX INFO: compiled from: DiskCache.java */
    public interface b {
        boolean a(@o0 File file);
    }

    void a(com.bumptech.glide.load.f fVar, b bVar);

    @q0
    File b(com.bumptech.glide.load.f fVar);

    void c(com.bumptech.glide.load.f fVar);

    void clear();
}