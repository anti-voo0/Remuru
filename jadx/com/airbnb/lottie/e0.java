package com.airbnb.lottie;

import java.io.File;

/* JADX INFO: compiled from: LottieConfig.java */
/* JADX INFO: loaded from: classes3.dex */
public class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.q0
    final com.airbnb.lottie.network.f f70243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.q0
    final com.airbnb.lottie.network.e f70244b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f70245c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f70246d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f70247e;

    /* JADX INFO: compiled from: LottieConfig.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @androidx.annotation.q0
        private com.airbnb.lottie.network.f f70248a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.q0
        private com.airbnb.lottie.network.e f70249b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f70250c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f70251d = true;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f70252e = true;

        /* JADX INFO: compiled from: LottieConfig.java */
        class a implements com.airbnb.lottie.network.e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ File f70253a;

            a(File file) {
                this.f70253a = file;
            }

            @Override // com.airbnb.lottie.network.e
            @androidx.annotation.o0
            public File a() {
                if (this.f70253a.isDirectory()) {
                    return this.f70253a;
                }
                throw new IllegalArgumentException("cache file must be a directory");
            }
        }

        /* JADX INFO: renamed from: com.airbnb.lottie.e0$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LottieConfig.java */
        class C0711b implements com.airbnb.lottie.network.e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ com.airbnb.lottie.network.e f70255a;

            C0711b(com.airbnb.lottie.network.e eVar) {
                this.f70255a = eVar;
            }

            @Override // com.airbnb.lottie.network.e
            @androidx.annotation.o0
            public File a() {
                File fileA = this.f70255a.a();
                if (fileA.isDirectory()) {
                    return fileA;
                }
                throw new IllegalArgumentException("cache file must be a directory");
            }
        }

        @androidx.annotation.o0
        public e0 a() {
            return new e0(this.f70248a, this.f70249b, this.f70250c, this.f70251d, this.f70252e);
        }

        @androidx.annotation.o0
        public b b(boolean z10) {
            this.f70252e = z10;
            return this;
        }

        @androidx.annotation.o0
        public b c(boolean z10) {
            this.f70251d = z10;
            return this;
        }

        @androidx.annotation.o0
        public b d(boolean z10) {
            this.f70250c = z10;
            return this;
        }

        @androidx.annotation.o0
        public b e(@androidx.annotation.o0 File file) {
            if (this.f70249b != null) {
                throw new IllegalStateException("There is already a cache provider!");
            }
            this.f70249b = new a(file);
            return this;
        }

        @androidx.annotation.o0
        public b f(@androidx.annotation.o0 com.airbnb.lottie.network.e eVar) {
            if (this.f70249b != null) {
                throw new IllegalStateException("There is already a cache provider!");
            }
            this.f70249b = new C0711b(eVar);
            return this;
        }

        @androidx.annotation.o0
        public b g(@androidx.annotation.o0 com.airbnb.lottie.network.f fVar) {
            this.f70248a = fVar;
            return this;
        }
    }

    private e0(@androidx.annotation.q0 com.airbnb.lottie.network.f fVar, @androidx.annotation.q0 com.airbnb.lottie.network.e eVar, boolean z10, boolean z11, boolean z12) {
        this.f70243a = fVar;
        this.f70244b = eVar;
        this.f70245c = z10;
        this.f70246d = z11;
        this.f70247e = z12;
    }
}