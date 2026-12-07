package androidx.media3.exoplayer;

import com.google.common.collect.y6;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: ScrubbingModeParameters.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class n5 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final n5 f52381j = new b().i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y6<Integer> f52382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.x(from = 0.0d, to = 1.0d)
    public final Double f52383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.x(from = 0.0d, to = 1.0d)
    public final Double f52384c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f52385d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Deprecated
    public final boolean f52386e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f52387f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f52388g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f52389h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f52390i;

    /* JADX INFO: compiled from: ScrubbingModeParameters.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private y6<Integer> f52391a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.q0
        private Double f52392b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @androidx.annotation.q0
        private Double f52393c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f52394d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f52395e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f52396f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f52397g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f52398h;

        public n5 i() {
            return new n5(this);
        }

        @y5.a
        public b j(boolean z10) {
            this.f52396f = z10;
            return this;
        }

        @y5.a
        public b k(boolean z10) {
            this.f52395e = z10;
            return this;
        }

        @y5.a
        public b l(Set<Integer> set) {
            this.f52391a = y6.B(set);
            return this;
        }

        @y5.a
        public b m(@androidx.annotation.q0 @androidx.annotation.x(from = 0.0d, to = 1.0d) Double d10, @androidx.annotation.q0 @androidx.annotation.x(from = 0.0d, to = 1.0d) Double d11) {
            boolean z10 = false;
            com.google.common.base.j0.d((d10 == null) == (d11 == null));
            com.google.common.base.j0.d(d10 == null || (d10.doubleValue() >= 0.0d && d10.doubleValue() <= 1.0d));
            if (d11 == null || (d11.doubleValue() >= 0.0d && d11.doubleValue() <= 1.0d)) {
                z10 = true;
            }
            com.google.common.base.j0.d(z10);
            this.f52392b = d10;
            this.f52393c = d11;
            return this;
        }

        @Deprecated
        @y5.a
        public b n(boolean z10) {
            this.f52395e = !z10;
            return this;
        }

        @y5.a
        public b o(boolean z10) {
            this.f52397g = z10;
            return this;
        }

        @y5.a
        public b p(boolean z10) {
            this.f52394d = z10;
            return this;
        }

        @y5.a
        public b q(boolean z10) {
            this.f52398h = z10;
            return this;
        }

        public b() {
            this.f52391a = y6.O(1, 5);
            this.f52394d = true;
            this.f52395e = true;
            this.f52396f = true;
            this.f52397g = true;
            this.f52398h = true;
        }

        private b(n5 n5Var) {
            this.f52391a = n5Var.f52382a;
            this.f52392b = n5Var.f52383b;
            this.f52393c = n5Var.f52384c;
            this.f52394d = n5Var.f52385d;
            this.f52395e = n5Var.f52387f;
            this.f52396f = n5Var.f52390i;
            this.f52397g = n5Var.f52388g;
            this.f52398h = n5Var.f52389h;
        }
    }

    public b a() {
        return new b();
    }

    public boolean equals(@androidx.annotation.q0 Object obj) {
        if (!(obj instanceof n5)) {
            return false;
        }
        n5 n5Var = (n5) obj;
        return this.f52382a.equals(n5Var.f52382a) && this.f52387f == n5Var.f52387f && this.f52390i == n5Var.f52390i && Objects.equals(this.f52383b, n5Var.f52383b) && Objects.equals(this.f52384c, n5Var.f52384c) && this.f52385d == n5Var.f52385d && this.f52388g == n5Var.f52388g && this.f52389h == n5Var.f52389h;
    }

    public int hashCode() {
        return Objects.hash(this.f52382a, this.f52383b, this.f52384c, Boolean.valueOf(this.f52385d), Boolean.valueOf(this.f52387f), Boolean.valueOf(this.f52390i), Boolean.valueOf(this.f52388g), Boolean.valueOf(this.f52389h));
    }

    private n5(b bVar) {
        this.f52382a = bVar.f52391a;
        this.f52383b = bVar.f52392b;
        this.f52384c = bVar.f52393c;
        this.f52385d = bVar.f52394d;
        this.f52386e = !bVar.f52395e;
        this.f52387f = bVar.f52395e;
        this.f52390i = bVar.f52396f;
        this.f52388g = bVar.f52397g;
        this.f52389h = bVar.f52398h;
    }
}