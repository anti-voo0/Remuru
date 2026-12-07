package androidx.camera.core;

import androidx.annotation.c1;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CameraEffect.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class r {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f5478h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f5479i = 2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f5480j = 4;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final List<Integer> f5481k = Arrays.asList(1, 2, 3, 7);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public static final int f5482l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public static final int f5483m = 1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public static final int f5484n = 2;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public static final int f5485o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public static final int f5486p = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f5489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.o0
    private final Executor f5490d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.q0
    private final h3 f5491e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.q0
    private final b2 f5492f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.o0
    private final androidx.core.util.e<Throwable> f5493g;

    /* JADX INFO: compiled from: CameraEffect.java */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    /* JADX INFO: compiled from: CameraEffect.java */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    /* JADX INFO: compiled from: CameraEffect.java */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    /* JADX INFO: compiled from: CameraEffect.java */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface d {
    }

    protected r(int i10, @androidx.annotation.o0 Executor executor, @androidx.annotation.o0 b2 b2Var, @androidx.annotation.o0 androidx.core.util.e<Throwable> eVar) {
        androidx.core.util.t.b(i10 == 4, "Currently ImageProcessor can only target IMAGE_CAPTURE.");
        this.f5487a = i10;
        this.f5489c = 0;
        this.f5488b = 0;
        this.f5490d = executor;
        this.f5491e = null;
        this.f5492f = b2Var;
        this.f5493g = eVar;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public androidx.camera.core.processing.r0 a() {
        return new androidx.camera.core.processing.y0(this);
    }

    @androidx.annotation.o0
    public androidx.core.util.e<Throwable> b() {
        return this.f5493g;
    }

    @androidx.annotation.o0
    public Executor c() {
        return this.f5490d;
    }

    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public b2 d() {
        return this.f5492f;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public int e() {
        return this.f5488b;
    }

    @androidx.annotation.q0
    public h3 f() {
        return this.f5491e;
    }

    public int g() {
        return this.f5487a;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public int h() {
        return this.f5489c;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    protected r(int i10, int i11, @androidx.annotation.o0 Executor executor, @androidx.annotation.o0 h3 h3Var, @androidx.annotation.o0 androidx.core.util.e<Throwable> eVar) {
        this(i10, 0, i11, executor, h3Var, eVar);
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    protected r(int i10, int i11, int i12, @androidx.annotation.o0 Executor executor, @androidx.annotation.o0 h3 h3Var, @androidx.annotation.o0 androidx.core.util.e<Throwable> eVar) {
        androidx.camera.core.processing.z0.a(f5481k, i10);
        this.f5487a = i10;
        this.f5488b = i11;
        this.f5489c = i12;
        this.f5490d = executor;
        this.f5491e = h3Var;
        this.f5492f = null;
        this.f5493g = eVar;
    }

    protected r(int i10, @androidx.annotation.o0 Executor executor, @androidx.annotation.o0 h3 h3Var, @androidx.annotation.o0 androidx.core.util.e<Throwable> eVar) {
        this(i10, 0, 0, executor, h3Var, eVar);
    }
}