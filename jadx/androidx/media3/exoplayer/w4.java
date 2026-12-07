package androidx.media3.exoplayer;

import android.content.Context;
import androidx.media3.exoplayer.a5;
import androidx.media3.exoplayer.source.s0;

/* JADX INFO: compiled from: MetadataRetriever.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
@Deprecated
public final class w4 implements AutoCloseable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f55041b = 5;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a5 f55042a;

    /* JADX INFO: compiled from: MetadataRetriever.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @androidx.annotation.q0
        private final Context f55043a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final androidx.media3.common.z0 f55044b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @androidx.annotation.q0
        private s0.a f55045c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private androidx.media3.common.util.k f55046d;

        public b(@androidx.annotation.q0 Context context, androidx.media3.common.z0 z0Var) {
            this.f55043a = context != null ? context.getApplicationContext() : null;
            z0Var.getClass();
            this.f55044b = z0Var;
            this.f55046d = androidx.media3.common.util.k.f48919a;
        }

        public w4 a() {
            if (this.f55045c == null) {
                com.google.common.base.j0.h0(this.f55043a != null, "Context must be provided if MediaSource.Factory is not set.");
                androidx.media3.extractor.n nVar = new androidx.media3.extractor.n();
                nVar.x(260);
                this.f55045c = new androidx.media3.exoplayer.source.o(this.f55043a, nVar);
            }
            androidx.media3.common.z0 z0Var = this.f55044b;
            s0.a aVar = this.f55045c;
            aVar.getClass();
            return new w4(new a5(z0Var, aVar, this.f55046d));
        }

        @y5.a
        public b b(androidx.media3.common.util.k kVar) {
            kVar.getClass();
            this.f55046d = kVar;
            return this;
        }

        @y5.a
        public b c(s0.a aVar) {
            aVar.getClass();
            this.f55045c = aVar;
            return this;
        }
    }

    @Deprecated
    public static com.google.common.util.concurrent.t1<androidx.media3.exoplayer.source.f2> b(Context context, androidx.media3.common.z0 z0Var) {
        return c(context, z0Var, androidx.media3.common.util.k.f48919a);
    }

    @androidx.annotation.m1
    static com.google.common.util.concurrent.t1<androidx.media3.exoplayer.source.f2> c(Context context, androidx.media3.common.z0 z0Var, androidx.media3.common.util.k kVar) {
        b bVar = new b(context, z0Var);
        bVar.b(kVar);
        w4 w4VarA = bVar.a();
        try {
            com.google.common.util.concurrent.t1<androidx.media3.exoplayer.source.f2> t1VarF = w4VarA.f55042a.f();
            w4VarA.close();
            return t1VarF;
        } catch (Throwable th) {
            try {
                w4VarA.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Deprecated
    public static com.google.common.util.concurrent.t1<androidx.media3.exoplayer.source.f2> d(s0.a aVar, androidx.media3.common.z0 z0Var) {
        return e(aVar, z0Var, androidx.media3.common.util.k.f48919a);
    }

    private static com.google.common.util.concurrent.t1<androidx.media3.exoplayer.source.f2> e(s0.a aVar, androidx.media3.common.z0 z0Var, androidx.media3.common.util.k kVar) {
        b bVar = new b(null, z0Var);
        bVar.c(aVar);
        bVar.b(kVar);
        w4 w4VarA = bVar.a();
        try {
            com.google.common.util.concurrent.t1<androidx.media3.exoplayer.source.f2> t1VarF = w4VarA.f55042a.f();
            w4VarA.close();
            return t1VarF;
        } catch (Throwable th) {
            try {
                w4VarA.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static void h(int i10) {
        com.google.common.base.j0.d(i10 >= 1);
        a5.f.f50353d.set(i10);
    }

    public com.google.common.util.concurrent.t1<Long> a() {
        return this.f55042a.d();
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        this.f55042a.close();
    }

    public com.google.common.util.concurrent.t1<androidx.media3.common.o4> f() {
        return this.f55042a.e();
    }

    public com.google.common.util.concurrent.t1<androidx.media3.exoplayer.source.f2> g() {
        return this.f55042a.f();
    }

    private w4(a5 a5Var) {
        this.f55042a = a5Var;
    }
}