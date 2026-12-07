package androidx.media3.exoplayer;

import java.util.Objects;

/* JADX INFO: compiled from: LoadingInfo.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class w3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f55035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f55036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f55037c;

    /* JADX INFO: compiled from: LoadingInfo.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f55038a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f55039b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f55040c;

        public w3 d() {
            return new w3(this);
        }

        @y5.a
        public b e(long j10) {
            com.google.common.base.j0.d(j10 >= 0 || j10 == -9223372036854775807L);
            this.f55040c = j10;
            return this;
        }

        @y5.a
        public b f(long j10) {
            this.f55038a = j10;
            return this;
        }

        @y5.a
        public b g(float f10) {
            com.google.common.base.j0.d(f10 > 0.0f || f10 == -3.4028235E38f);
            this.f55039b = f10;
            return this;
        }

        public b() {
            this.f55038a = -9223372036854775807L;
            this.f55039b = -3.4028235E38f;
            this.f55040c = -9223372036854775807L;
        }

        private b(w3 w3Var) {
            this.f55038a = w3Var.f55035a;
            this.f55039b = w3Var.f55036b;
            this.f55040c = w3Var.f55037c;
        }
    }

    public b a() {
        return new b();
    }

    public boolean b(long j10) {
        long j11 = this.f55037c;
        return (j11 == -9223372036854775807L || j10 == -9223372036854775807L || j11 < j10) ? false : true;
    }

    public boolean equals(@androidx.annotation.q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w3)) {
            return false;
        }
        w3 w3Var = (w3) obj;
        return this.f55035a == w3Var.f55035a && this.f55036b == w3Var.f55036b && this.f55037c == w3Var.f55037c;
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(this.f55035a), Float.valueOf(this.f55036b), Long.valueOf(this.f55037c));
    }

    private w3(b bVar) {
        this.f55035a = bVar.f55038a;
        this.f55036b = bVar.f55039b;
        this.f55037c = bVar.f55040c;
    }
}