package com.bumptech.glide.util.pool;

import androidx.annotation.o0;

/* JADX INFO: compiled from: StateVerifier.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f76161a = false;

    /* JADX INFO: compiled from: StateVerifier.java */
    private static class b extends c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile RuntimeException f76162b;

        b() {
        }

        @Override // com.bumptech.glide.util.pool.c
        void b(boolean z10) {
            if (z10) {
                this.f76162b = new RuntimeException("Released");
            } else {
                this.f76162b = null;
            }
        }

        @Override // com.bumptech.glide.util.pool.c
        public void c() {
            if (this.f76162b != null) {
                throw new IllegalStateException("Already released", this.f76162b);
            }
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.util.pool.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: StateVerifier.java */
    private static class C0805c extends c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile boolean f76163b;

        C0805c() {
        }

        @Override // com.bumptech.glide.util.pool.c
        public void b(boolean z10) {
            this.f76163b = z10;
        }

        @Override // com.bumptech.glide.util.pool.c
        public void c() {
            if (this.f76163b) {
                throw new IllegalStateException("Already released");
            }
        }
    }

    private c() {
    }

    @o0
    public static c a() {
        return new C0805c();
    }

    abstract void b(boolean z10);

    public abstract void c();

    c(a aVar) {
    }
}