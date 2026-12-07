package com.bumptech.glide.request.transition;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: DrawableCrossFadeFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class c implements g<Drawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f76088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f76089b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d f76090c;

    /* JADX INFO: compiled from: DrawableCrossFadeFactory.java */
    public static class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int f76091c = 300;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f76092a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f76093b;

        public a() {
            this(300);
        }

        public c a() {
            return new c(this.f76092a, this.f76093b);
        }

        public a b(boolean z10) {
            this.f76093b = z10;
            return this;
        }

        public a(int i10) {
            this.f76092a = i10;
        }
    }

    protected c(int i10, boolean z10) {
        this.f76088a = i10;
        this.f76089b = z10;
    }

    private f<Drawable> b() {
        if (this.f76090c == null) {
            this.f76090c = new d(this.f76088a, this.f76089b);
        }
        return this.f76090c;
    }

    @Override // com.bumptech.glide.request.transition.g
    public f<Drawable> a(com.bumptech.glide.load.a aVar, boolean z10) {
        return aVar == com.bumptech.glide.load.a.MEMORY_CACHE ? e.f76096a : b();
    }
}