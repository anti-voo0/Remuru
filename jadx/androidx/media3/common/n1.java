package androidx.media3.common;

import com.google.common.collect.k6;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: PlayerTransferState.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f48450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f48451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f48452c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f48453d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f48454e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final k6<z0> f48455f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final l1 f48456g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final t4 f48457h;

    /* JADX INFO: compiled from: PlayerTransferState.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f48458a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f48459b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f48460c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f48461d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f48462e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private k6<z0> f48463f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private l1 f48464g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private t4 f48465h;

        public n1 i() {
            return new n1(this);
        }

        @y5.a
        public b j(int i10) {
            this.f48461d = i10;
            return this;
        }

        @y5.a
        public b k(long j10) {
            this.f48462e = j10;
            return this;
        }

        @y5.a
        public b l(List<z0> list) {
            this.f48463f = k6.z(list);
            return this;
        }

        @y5.a
        public b m(boolean z10) {
            this.f48458a = z10;
            return this;
        }

        @y5.a
        public b n(l1 l1Var) {
            Objects.requireNonNull(l1Var);
            this.f48464g = l1Var;
            return this;
        }

        @y5.a
        public b o(int i10) {
            this.f48459b = i10;
            return this;
        }

        @y5.a
        public b p(boolean z10) {
            this.f48460c = z10;
            return this;
        }

        @y5.a
        public b q(t4 t4Var) {
            Objects.requireNonNull(t4Var);
            this.f48465h = t4Var;
            return this;
        }

        public b() {
            this.f48458a = false;
            this.f48459b = 0;
            this.f48460c = false;
            this.f48461d = 0;
            this.f48462e = 0L;
            this.f48463f = k6.I();
            this.f48464g = l1.f48271d;
            this.f48465h = t4.J;
        }

        private b(n1 n1Var) {
            this.f48458a = n1Var.f48450a;
            this.f48459b = n1Var.f48451b;
            this.f48460c = n1Var.f48452c;
            this.f48461d = n1Var.f48453d;
            this.f48462e = n1Var.f48454e;
            this.f48463f = n1Var.f48455f;
            this.f48464g = n1Var.f48456g;
            this.f48465h = n1Var.f48457h;
        }
    }

    public static b j(m1 m1Var) {
        Objects.requireNonNull(m1Var);
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < m1Var.t1(); i10++) {
            arrayList.add(m1Var.s0(i10));
        }
        b bVar = new b();
        bVar.m(m1Var.p0());
        bVar.o(m1Var.getRepeatMode());
        bVar.p(m1Var.z2());
        bVar.j(m1Var.s2());
        bVar.k(m1Var.b1());
        bVar.l(arrayList);
        bVar.n(m1Var.d());
        bVar.q(m1Var.k0());
        return bVar;
    }

    public static n1 k(m1 m1Var) {
        return j(m1Var).i();
    }

    public boolean equals(@androidx.annotation.q0 Object obj) {
        if (obj != null && n1.class == obj.getClass()) {
            n1 n1Var = (n1) obj;
            if (this.f48450a == n1Var.f48450a && this.f48451b == n1Var.f48451b && this.f48452c == n1Var.f48452c && this.f48453d == n1Var.f48453d && this.f48454e == n1Var.f48454e && Objects.equals(this.f48455f, n1Var.f48455f) && Objects.equals(this.f48456g, n1Var.f48456g) && Objects.equals(this.f48457h, n1Var.f48457h)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f48450a), Integer.valueOf(this.f48451b), Boolean.valueOf(this.f48452c), Integer.valueOf(this.f48453d), Long.valueOf(this.f48454e), this.f48455f, this.f48456g, this.f48457h);
    }

    public b i() {
        return new b();
    }

    public int l() {
        return this.f48453d;
    }

    public long m() {
        return this.f48454e;
    }

    public k6<z0> n() {
        return this.f48455f;
    }

    public boolean o() {
        return this.f48450a;
    }

    public l1 p() {
        return this.f48456g;
    }

    public int q() {
        return this.f48451b;
    }

    public boolean r() {
        return this.f48452c;
    }

    public t4 s() {
        return this.f48457h;
    }

    public void t(m1 m1Var) {
        Objects.requireNonNull(m1Var);
        if (m1Var.X1().c(1)) {
            m1Var.z1(this.f48450a);
        }
        if (m1Var.X1().c(15)) {
            m1Var.setRepeatMode(this.f48451b);
        }
        if (m1Var.X1().c(14)) {
            m1Var.q0(this.f48452c);
        }
        if (m1Var.X1().c(31)) {
            m1Var.F0(this.f48455f, this.f48453d, this.f48454e);
        }
        if (m1Var.X1().c(13)) {
            m1Var.c(this.f48456g);
        }
        if (m1Var.X1().c(29)) {
            m1Var.O0(this.f48457h);
        }
    }

    private n1(b bVar) {
        this.f48450a = bVar.f48458a;
        this.f48451b = bVar.f48459b;
        this.f48452c = bVar.f48460c;
        this.f48453d = bVar.f48461d;
        this.f48454e = bVar.f48462e;
        this.f48455f = bVar.f48463f;
        this.f48456g = bVar.f48464g;
        this.f48457h = bVar.f48465h;
    }
}