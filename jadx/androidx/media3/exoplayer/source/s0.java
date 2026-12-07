package androidx.media3.exoplayer.source;

import android.os.Handler;
import androidx.media3.common.o4;
import androidx.media3.exoplayer.analytics.j4;
import androidx.media3.exoplayer.upstream.f;
import androidx.media3.extractor.text.q;
import java.io.IOException;

/* JADX INFO: compiled from: MediaSource.java */
/* JADX INFO: loaded from: classes3.dex */
public interface s0 {

    /* JADX INFO: compiled from: MediaSource.java */
    public interface a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @androidx.media3.common.util.h1
        public static final a f53721a = b1.f53009b;

        @androidx.media3.common.util.h1
        default a a(q.a aVar) {
            return this;
        }

        @androidx.media3.common.util.h1
        @androidx.media3.common.util.u
        @y5.a
        default a b(int i10) {
            return this;
        }

        @androidx.media3.common.util.h1
        @androidx.media3.common.util.u
        @Deprecated
        default a c(boolean z10) {
            return this;
        }

        @androidx.media3.common.util.h1
        a d(androidx.media3.exoplayer.drm.t tVar);

        @androidx.media3.common.util.h1
        int[] e();

        @androidx.media3.common.util.h1
        a f(androidx.media3.exoplayer.upstream.m mVar);

        @androidx.media3.common.util.h1
        default a g(f.c cVar) {
            return this;
        }

        @androidx.media3.common.util.h1
        s0 h(androidx.media3.common.z0 z0Var);

        @androidx.media3.common.util.h1
        @y5.a
        default a i(com.google.common.base.s0<androidx.media3.exoplayer.util.c> s0Var) {
            return this;
        }
    }

    /* JADX INFO: compiled from: MediaSource.java */
    @androidx.media3.common.util.h1
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f53722a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f53723b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f53724c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f53725d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f53726e;

        public b(Object obj) {
            this(obj, -1L);
        }

        public b a(Object obj) {
            return this.f53722a.equals(obj) ? this : new b(obj, this.f53723b, this.f53724c, this.f53725d, this.f53726e);
        }

        public b b(long j10) {
            return this.f53725d == j10 ? this : new b(this.f53722a, this.f53723b, this.f53724c, j10, this.f53726e);
        }

        public boolean c() {
            return this.f53723b != -1;
        }

        public boolean equals(@androidx.annotation.q0 Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f53722a.equals(bVar.f53722a) && this.f53723b == bVar.f53723b && this.f53724c == bVar.f53724c && this.f53725d == bVar.f53725d && this.f53726e == bVar.f53726e;
        }

        public int hashCode() {
            return ((((((((this.f53722a.hashCode() + 527) * 31) + this.f53723b) * 31) + this.f53724c) * 31) + ((int) this.f53725d)) * 31) + this.f53726e;
        }

        public b(Object obj, long j10) {
            this(obj, -1, -1, j10, -1);
        }

        public b(Object obj, long j10, int i10) {
            this(obj, -1, -1, j10, i10);
        }

        public b(Object obj, int i10, int i11, long j10) {
            this(obj, i10, i11, j10, -1);
        }

        private b(Object obj, int i10, int i11, long j10, int i12) {
            this.f53722a = obj;
            this.f53723b = i10;
            this.f53724c = i11;
            this.f53725d = j10;
            this.f53726e = i12;
        }
    }

    /* JADX INFO: compiled from: MediaSource.java */
    @androidx.media3.common.util.h1
    public interface c {
        void G(s0 s0Var, o4 o4Var);
    }

    @androidx.media3.common.util.h1
    r0 D(b bVar, androidx.media3.exoplayer.upstream.b bVar2, long j10);

    @androidx.media3.common.util.h1
    void F(androidx.media3.exoplayer.drm.q qVar);

    @androidx.media3.common.util.h1
    void I(c cVar, @androidx.annotation.q0 androidx.media3.datasource.m1 m1Var, j4 j4Var);

    @androidx.media3.common.util.h1
    void L(c cVar);

    @androidx.media3.common.util.h1
    default void M(androidx.media3.common.z0 z0Var) {
    }

    @androidx.media3.common.util.h1
    void P(c cVar);

    @androidx.media3.common.util.h1
    default boolean Q() {
        return !(this instanceof j);
    }

    @androidx.media3.common.util.h1
    default boolean R(androidx.media3.common.z0 z0Var) {
        return this instanceof l;
    }

    @androidx.media3.common.util.h1
    void a(Handler handler, a1 a1Var);

    @androidx.media3.common.util.h1
    androidx.media3.common.z0 b();

    @androidx.media3.common.util.h1
    void e(Handler handler, androidx.media3.exoplayer.drm.q qVar);

    @androidx.media3.common.util.h1
    void r(r0 r0Var);

    @androidx.media3.common.util.h1
    void s(c cVar);

    @androidx.media3.common.util.h1
    void v() throws IOException;

    @androidx.annotation.q0
    @androidx.media3.common.util.h1
    default o4 x() {
        return null;
    }

    @androidx.media3.common.util.h1
    void z(a1 a1Var);
}