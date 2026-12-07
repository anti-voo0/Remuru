package androidx.camera.core;

import androidx.annotation.c1;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: FocusMeteringAction.java */
/* JADX INFO: loaded from: classes.dex */
public final class x0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f5751e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f5752f = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f5753g = 4;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final int f5754h = 7;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final long f5755i = 5000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<n2> f5756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<n2> f5757b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<n2> f5758c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f5759d;

    /* JADX INFO: compiled from: FocusMeteringAction.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List<n2> f5760a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final List<n2> f5761b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final List<n2> f5762c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f5763d;

        public a(@androidx.annotation.o0 n2 n2Var) {
            this(n2Var, 7);
        }

        @androidx.annotation.o0
        public a a(@androidx.annotation.o0 n2 n2Var) {
            return b(n2Var, 7);
        }

        @androidx.annotation.o0
        public a b(@androidx.annotation.o0 n2 n2Var, int i10) {
            boolean z10 = false;
            androidx.core.util.t.b(n2Var != null, "Point cannot be null.");
            if (i10 >= 1 && i10 <= 7) {
                z10 = true;
            }
            androidx.core.util.t.b(z10, "Invalid metering mode " + i10);
            if ((i10 & 1) != 0) {
                this.f5760a.add(n2Var);
            }
            if ((i10 & 2) != 0) {
                this.f5761b.add(n2Var);
            }
            if ((i10 & 4) != 0) {
                this.f5762c.add(n2Var);
            }
            return this;
        }

        @androidx.annotation.o0
        public x0 c() {
            return new x0(this);
        }

        @androidx.annotation.o0
        public a d() {
            this.f5763d = 0L;
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY})
        @androidx.annotation.o0
        public a e(int i10) {
            if ((i10 & 1) != 0) {
                this.f5760a.clear();
            }
            if ((i10 & 2) != 0) {
                this.f5761b.clear();
            }
            if ((i10 & 4) != 0) {
                this.f5762c.clear();
            }
            return this;
        }

        @androidx.annotation.o0
        public a f(@androidx.annotation.g0(from = 1) long j10, @androidx.annotation.o0 TimeUnit timeUnit) {
            androidx.core.util.t.b(j10 >= 1, "autoCancelDuration must be at least 1");
            this.f5763d = timeUnit.toMillis(j10);
            return this;
        }

        public a(@androidx.annotation.o0 n2 n2Var, int i10) {
            this.f5760a = new ArrayList();
            this.f5761b = new ArrayList();
            this.f5762c = new ArrayList();
            this.f5763d = 5000L;
            b(n2Var, i10);
        }

        @androidx.annotation.c1({c1.a.LIBRARY})
        public a(@androidx.annotation.o0 x0 x0Var) {
            ArrayList arrayList = new ArrayList();
            this.f5760a = arrayList;
            ArrayList arrayList2 = new ArrayList();
            this.f5761b = arrayList2;
            ArrayList arrayList3 = new ArrayList();
            this.f5762c = arrayList3;
            this.f5763d = 5000L;
            arrayList.addAll(x0Var.c());
            arrayList2.addAll(x0Var.b());
            arrayList3.addAll(x0Var.d());
            this.f5763d = x0Var.a();
        }
    }

    /* JADX INFO: compiled from: FocusMeteringAction.java */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    x0(a aVar) {
        this.f5756a = Collections.unmodifiableList(aVar.f5760a);
        this.f5757b = Collections.unmodifiableList(aVar.f5761b);
        this.f5758c = Collections.unmodifiableList(aVar.f5762c);
        this.f5759d = aVar.f5763d;
    }

    public long a() {
        return this.f5759d;
    }

    @androidx.annotation.o0
    public List<n2> b() {
        return this.f5757b;
    }

    @androidx.annotation.o0
    public List<n2> c() {
        return this.f5756a;
    }

    @androidx.annotation.o0
    public List<n2> d() {
        return this.f5758c;
    }

    public boolean e() {
        return this.f5759d > 0;
    }
}