package androidx.camera.core;

import androidx.annotation.c1;

/* JADX INFO: compiled from: LayoutSettings.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
public class i2 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final i2 f4235f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f4236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f4237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f4238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f4239d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f4240e;

    /* JADX INFO: compiled from: LayoutSettings.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private float f4241a = 1.0f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f4242b = 0.0f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f4243c = 0.0f;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f4244d = 0.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f4245e = 0.0f;

        @androidx.annotation.o0
        public i2 a() {
            return new i2(this.f4241a, this.f4242b, this.f4243c, this.f4244d, this.f4245e);
        }

        @androidx.annotation.o0
        public b b(@androidx.annotation.x(from = 0.0d, to = 1.0d) float f10) {
            this.f4241a = f10;
            return this;
        }

        @androidx.annotation.o0
        public b c(@androidx.annotation.x(from = -1.0d, to = 1.0d) float f10) {
            this.f4245e = f10;
            return this;
        }

        @androidx.annotation.o0
        public b d(@androidx.annotation.x(from = -1.0d, to = 1.0d) float f10) {
            this.f4242b = f10;
            return this;
        }

        @androidx.annotation.o0
        public b e(@androidx.annotation.x(from = -1.0d, to = 1.0d) float f10) {
            this.f4243c = f10;
            return this;
        }

        @androidx.annotation.o0
        public b f(@androidx.annotation.x(from = -1.0d, to = 1.0d) float f10) {
            this.f4244d = f10;
            return this;
        }
    }

    static {
        b bVar = new b();
        bVar.b(1.0f);
        bVar.d(0.0f);
        bVar.e(0.0f);
        bVar.f(1.0f);
        bVar.c(1.0f);
        f4235f = bVar.a();
    }

    public float a() {
        return this.f4236a;
    }

    public float b() {
        return this.f4240e;
    }

    public float c() {
        return this.f4237b;
    }

    public float d() {
        return this.f4238c;
    }

    public float e() {
        return this.f4239d;
    }

    private i2(float f10, float f11, float f12, float f13, float f14) {
        this.f4236a = f10;
        this.f4237b = f11;
        this.f4238c = f12;
        this.f4239d = f13;
        this.f4240e = f14;
    }
}