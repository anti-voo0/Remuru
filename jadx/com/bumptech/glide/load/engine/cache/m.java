package com.bumptech.glide.load.engine.cache;

import androidx.annotation.o0;
import androidx.core.util.s;
import com.bumptech.glide.util.pool.a;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: compiled from: SafeKeyGenerator.java */
/* JADX INFO: loaded from: classes3.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.util.h<com.bumptech.glide.load.f, String> f75232a = new com.bumptech.glide.util.h<>(1000);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s.a<b> f75233b = com.bumptech.glide.util.pool.a.e(10, new a());

    /* JADX INFO: compiled from: SafeKeyGenerator.java */
    class a implements a.d<b> {
        a() {
        }

        @Override // com.bumptech.glide.util.pool.a.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b create() {
            try {
                return new b(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    /* JADX INFO: compiled from: SafeKeyGenerator.java */
    private static final class b implements a.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final MessageDigest f75235a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.bumptech.glide.util.pool.c f75236b = com.bumptech.glide.util.pool.c.a();

        b(MessageDigest messageDigest) {
            this.f75235a = messageDigest;
        }

        @Override // com.bumptech.glide.util.pool.a.f
        @o0
        public com.bumptech.glide.util.pool.c f() {
            return this.f75236b;
        }
    }

    private String a(com.bumptech.glide.load.f fVar) {
        Object objA = this.f75233b.a();
        com.bumptech.glide.util.k.e(objA, "Argument must not be null");
        b bVar = (b) objA;
        try {
            fVar.updateDiskCacheKey(bVar.f75235a);
            return com.bumptech.glide.util.m.w(bVar.f75235a.digest());
        } finally {
            this.f75233b.b(bVar);
        }
    }

    public String b(com.bumptech.glide.load.f fVar) {
        String strK;
        synchronized (this.f75232a) {
            strK = this.f75232a.k(fVar);
        }
        if (strK == null) {
            strK = a(fVar);
        }
        synchronized (this.f75232a) {
            this.f75232a.o(fVar, strK);
        }
        return strK;
    }
}