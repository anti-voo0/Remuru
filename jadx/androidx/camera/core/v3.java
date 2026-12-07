package androidx.camera.core;

import android.util.Rational;
import androidx.annotation.c1;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: ViewPort.java */
/* JADX INFO: loaded from: classes.dex */
public final class v3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f5715e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f5716f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f5717g = 2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f5718h = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f5719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    private Rational f5720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f5722d;

    /* JADX INFO: compiled from: ViewPort.java */
    public static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final int f5723e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final int f5724f = 1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Rational f5726b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f5727c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f5725a = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f5728d = 0;

        public a(@androidx.annotation.o0 Rational rational, int i10) {
            this.f5726b = rational;
            this.f5727c = i10;
        }

        @androidx.annotation.o0
        public v3 a() {
            androidx.core.util.t.m(this.f5726b, "The crop aspect ratio must be set.");
            return new v3(this.f5725a, this.f5726b, this.f5727c, this.f5728d);
        }

        @androidx.annotation.o0
        public a b(int i10) {
            this.f5728d = i10;
            return this;
        }

        @androidx.annotation.o0
        public a c(int i10) {
            this.f5725a = i10;
            return this;
        }
    }

    /* JADX INFO: compiled from: ViewPort.java */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    /* JADX INFO: compiled from: ViewPort.java */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    v3(int i10, @androidx.annotation.o0 Rational rational, int i11, int i12) {
        this.f5719a = i10;
        this.f5720b = rational;
        this.f5721c = i11;
        this.f5722d = i12;
    }

    @androidx.annotation.o0
    public Rational a() {
        return this.f5720b;
    }

    public int b() {
        return this.f5722d;
    }

    public int c() {
        return this.f5721c;
    }

    public int d() {
        return this.f5719a;
    }
}