package androidx.camera.core.resolutionselector;

import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: ResolutionSelector.java */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f5539e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f5540f = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final androidx.camera.core.resolutionselector.a f5541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    private final d f5542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    private final androidx.camera.core.resolutionselector.b f5543c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f5544d;

    /* JADX INFO: compiled from: ResolutionSelector.java */
    @c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    c(@o0 androidx.camera.core.resolutionselector.a aVar, @q0 d dVar, @q0 androidx.camera.core.resolutionselector.b bVar, int i10) {
        this.f5541a = aVar;
        this.f5542b = dVar;
        this.f5543c = bVar;
        this.f5544d = i10;
    }

    public int a() {
        return this.f5544d;
    }

    @o0
    public androidx.camera.core.resolutionselector.a b() {
        return this.f5541a;
    }

    @q0
    public androidx.camera.core.resolutionselector.b c() {
        return this.f5543c;
    }

    @q0
    public d d() {
        return this.f5542b;
    }

    /* JADX INFO: compiled from: ResolutionSelector.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @q0
        private androidx.camera.core.resolutionselector.a f5545a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @q0
        private d f5546b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @q0
        private androidx.camera.core.resolutionselector.b f5547c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f5548d;

        public b() {
            this.f5545a = androidx.camera.core.resolutionselector.a.f5535e;
            this.f5546b = null;
            this.f5547c = null;
            this.f5548d = 0;
        }

        @c1({c1.a.LIBRARY_GROUP})
        @o0
        public static b b(@o0 c cVar) {
            return new b(cVar);
        }

        @o0
        public c a() {
            return new c(this.f5545a, this.f5546b, this.f5547c, this.f5548d);
        }

        @o0
        public b c(int i10) {
            this.f5548d = i10;
            return this;
        }

        @o0
        public b d(@o0 androidx.camera.core.resolutionselector.a aVar) {
            this.f5545a = aVar;
            return this;
        }

        @o0
        public b e(@o0 androidx.camera.core.resolutionselector.b bVar) {
            this.f5547c = bVar;
            return this;
        }

        @o0
        public b f(@o0 d dVar) {
            this.f5546b = dVar;
            return this;
        }

        private b(@o0 c cVar) {
            this.f5545a = androidx.camera.core.resolutionselector.a.f5535e;
            this.f5546b = null;
            this.f5547c = null;
            this.f5548d = 0;
            this.f5545a = cVar.b();
            this.f5546b = cVar.d();
            this.f5547c = cVar.c();
            this.f5548d = cVar.a();
        }
    }
}