package com.google.common.util.concurrent;

import com.google.common.util.concurrent.j2;
import com.google.common.util.concurrent.w1;
import com.google.common.util.concurrent.z1;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: AbstractService.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.annotations.d
@o0
public abstract class q implements j2 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final w1.a<j2.a> f85066h = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final w1.a<j2.a> f85067i = new b();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final w1.a<j2.a> f85068j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final w1.a<j2.a> f85069k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final w1.a<j2.a> f85070l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final w1.a<j2.a> f85071m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final w1.a<j2.a> f85072n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final w1.a<j2.a> f85073o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z1 f85074a = new z1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final z1.a f85075b = new h();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final z1.a f85076c = new i();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final z1.a f85077d = new g();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final z1.a f85078e = new j();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final w1<j2.a> f85079f = new w1<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile k f85080g = new k(j2.b.NEW);

    /* JADX INFO: compiled from: AbstractService.java */
    class a implements w1.a<j2.a> {
        a() {
        }

        @Override // com.google.common.util.concurrent.w1.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(j2.a listener) {
            listener.c();
        }

        public String toString() {
            return "starting()";
        }
    }

    /* JADX INFO: compiled from: AbstractService.java */
    class b implements w1.a<j2.a> {
        b() {
        }

        @Override // com.google.common.util.concurrent.w1.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(j2.a listener) {
            listener.b();
        }

        public String toString() {
            return "running()";
        }
    }

    /* JADX INFO: compiled from: AbstractService.java */
    class c implements w1.a<j2.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ j2.b f85081a;

        c(final j2.b val$from) {
            this.f85081a = val$from;
        }

        @Override // com.google.common.util.concurrent.w1.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(j2.a listener) {
            listener.e(this.f85081a);
        }

        public String toString() {
            return "terminated({from = " + this.f85081a + "})";
        }
    }

    /* JADX INFO: compiled from: AbstractService.java */
    class d implements w1.a<j2.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ j2.b f85082a;

        d(final j2.b val$from) {
            this.f85082a = val$from;
        }

        @Override // com.google.common.util.concurrent.w1.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(j2.a listener) {
            listener.d(this.f85082a);
        }

        public String toString() {
            return "stopping({from = " + this.f85082a + "})";
        }
    }

    /* JADX INFO: compiled from: AbstractService.java */
    class e implements w1.a<j2.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ j2.b f85083a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Throwable f85084b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ q f85085c;

        e(final q this$0, final j2.b val$from, final Throwable val$cause) {
            this.f85083a = val$from;
            this.f85084b = val$cause;
            this.f85085c = this$0;
        }

        @Override // com.google.common.util.concurrent.w1.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(j2.a listener) {
            listener.a(this.f85083a, this.f85084b);
        }

        public String toString() {
            return "failed({from = " + this.f85083a + ", cause = " + this.f85084b + "})";
        }
    }

    /* JADX INFO: compiled from: AbstractService.java */
    static /* synthetic */ class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f85086a;

        static {
            int[] iArr = new int[j2.b.values().length];
            f85086a = iArr;
            try {
                iArr[j2.b.NEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f85086a[j2.b.STARTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f85086a[j2.b.RUNNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f85086a[j2.b.STOPPING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f85086a[j2.b.TERMINATED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f85086a[j2.b.FAILED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: compiled from: AbstractService.java */
    private final class g extends z1.a {
        g() {
            super(q.this.f85074a);
        }

        @Override // com.google.common.util.concurrent.z1.a
        public boolean a() {
            return q.this.state().compareTo(j2.b.RUNNING) >= 0;
        }
    }

    /* JADX INFO: compiled from: AbstractService.java */
    private final class h extends z1.a {
        h() {
            super(q.this.f85074a);
        }

        @Override // com.google.common.util.concurrent.z1.a
        public boolean a() {
            return q.this.state() == j2.b.NEW;
        }
    }

    /* JADX INFO: compiled from: AbstractService.java */
    private final class i extends z1.a {
        i() {
            super(q.this.f85074a);
        }

        @Override // com.google.common.util.concurrent.z1.a
        public boolean a() {
            return q.this.state().compareTo(j2.b.RUNNING) <= 0;
        }
    }

    /* JADX INFO: compiled from: AbstractService.java */
    private final class j extends z1.a {
        j() {
            super(q.this.f85074a);
        }

        @Override // com.google.common.util.concurrent.z1.a
        public boolean a() {
            return q.this.state().compareTo(j2.b.TERMINATED) >= 0;
        }
    }

    /* JADX INFO: compiled from: AbstractService.java */
    private static final class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final j2.b f85091a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f85092b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @tb.a
        final Throwable f85093c;

        k(j2.b internalState) {
            this(internalState, false, null);
        }

        j2.b a() {
            return (this.f85092b && this.f85091a == j2.b.STARTING) ? j2.b.STOPPING : this.f85091a;
        }

        Throwable b() {
            j2.b bVar = this.f85091a;
            com.google.common.base.j0.x0(bVar == j2.b.FAILED, "failureCause() is only valid if the service has failed, service is %s", bVar);
            Throwable th = this.f85093c;
            Objects.requireNonNull(th);
            return th;
        }

        k(j2.b internalState, boolean shutdownWhenStartupFinishes, @tb.a Throwable failure) {
            com.google.common.base.j0.u(!shutdownWhenStartupFinishes || internalState == j2.b.STARTING, "shutdownWhenStartupFinishes can only be set if state is STARTING. Got %s instead.", internalState);
            com.google.common.base.j0.y((failure != null) == (internalState == j2.b.FAILED), "A failure cause should be set if and only if the state is failed.  Got %s and %s instead.", internalState, failure);
            this.f85091a = internalState;
            this.f85092b = shutdownWhenStartupFinishes;
            this.f85093c = failure;
        }
    }

    static {
        j2.b bVar = j2.b.STARTING;
        f85068j = new d(bVar);
        j2.b bVar2 = j2.b.RUNNING;
        f85069k = new d(bVar2);
        f85070l = new c(j2.b.NEW);
        f85071m = new c(bVar);
        f85072n = new c(bVar2);
        f85073o = new c(j2.b.STOPPING);
    }

    protected q() {
    }

    @z5.a("monitor")
    private void j(j2.b expected) {
        j2.b bVarA = this.f85080g.a();
        if (bVarA != expected) {
            if (bVarA == j2.b.FAILED) {
                throw new IllegalStateException("Expected the service " + this + " to be " + expected + ", but the service has FAILED", this.f85080g.b());
            }
            throw new IllegalStateException("Expected the service " + this + " to be " + expected + ", but was " + bVarA);
        }
    }

    private void k() {
        if (this.f85074a.B()) {
            return;
        }
        this.f85079f.c();
    }

    private void o(final j2.b from, final Throwable cause) {
        this.f85079f.d(new e(this, from, cause));
    }

    private void p() {
        this.f85079f.d(f85067i);
    }

    private void q() {
        this.f85079f.d(f85066h);
    }

    private void r(final j2.b from) {
        if (from == j2.b.STARTING) {
            this.f85079f.d(f85068j);
        } else {
            if (from != j2.b.RUNNING) {
                throw new AssertionError();
            }
            this.f85079f.d(f85069k);
        }
    }

    private void s(final j2.b from) {
        switch (f.f85086a[from.ordinal()]) {
            case 1:
                this.f85079f.d(f85070l);
                return;
            case 2:
                this.f85079f.d(f85071m);
                return;
            case 3:
                this.f85079f.d(f85072n);
                return;
            case 4:
                this.f85079f.d(f85073o);
                return;
            case 5:
            case 6:
                throw new AssertionError();
            default:
                return;
        }
    }

    private static w1.a<j2.a> w(final j2.b from) {
        return new d(from);
    }

    private static w1.a<j2.a> x(final j2.b from) {
        return new c(from);
    }

    @Override // com.google.common.util.concurrent.j2
    public final void a(j2.a listener, Executor executor) {
        this.f85079f.b(listener, executor);
    }

    @Override // com.google.common.util.concurrent.j2
    public final void b(long timeout, TimeUnit unit) throws TimeoutException {
        if (this.f85074a.r(this.f85077d, timeout, unit)) {
            try {
                j(j2.b.RUNNING);
            } finally {
                this.f85074a.D();
            }
        } else {
            throw new TimeoutException("Timed out waiting for " + this + " to reach the RUNNING state.");
        }
    }

    @Override // com.google.common.util.concurrent.j2
    public final void c(long timeout, TimeUnit unit) throws TimeoutException {
        if (this.f85074a.r(this.f85078e, timeout, unit)) {
            try {
                j(j2.b.TERMINATED);
            } finally {
                this.f85074a.D();
            }
        } else {
            throw new TimeoutException("Timed out waiting for " + this + " to reach a terminal state. Current state: " + this.f85080g.a());
        }
    }

    @Override // com.google.common.util.concurrent.j2
    public final void d() {
        this.f85074a.q(this.f85077d);
        try {
            j(j2.b.RUNNING);
        } finally {
            this.f85074a.D();
        }
    }

    @Override // com.google.common.util.concurrent.j2
    public final Throwable e() {
        return this.f85080g.b();
    }

    @Override // com.google.common.util.concurrent.j2
    public final void f() {
        this.f85074a.q(this.f85078e);
        try {
            j(j2.b.TERMINATED);
        } finally {
            this.f85074a.D();
        }
    }

    @Override // com.google.common.util.concurrent.j2
    @y5.a
    public final j2 g() {
        if (!this.f85074a.i(this.f85075b)) {
            throw new IllegalStateException("Service " + this + " has already been started");
        }
        try {
            this.f85080g = new k(j2.b.STARTING);
            q();
            m();
            return this;
        } catch (Throwable th) {
            try {
                f2.b(th);
                t(th);
                return this;
            } finally {
                this.f85074a.D();
                k();
            }
        }
    }

    @Override // com.google.common.util.concurrent.j2
    @y5.a
    public final j2 h() {
        if (this.f85074a.i(this.f85076c)) {
            try {
                j2.b bVarA = this.f85080g.a();
                switch (f.f85086a[bVarA.ordinal()]) {
                    case 1:
                        this.f85080g = new k(j2.b.TERMINATED);
                        s(j2.b.NEW);
                        break;
                    case 2:
                        j2.b bVar = j2.b.STARTING;
                        this.f85080g = new k(bVar, true, null);
                        r(bVar);
                        break;
                    case 3:
                        this.f85080g = new k(j2.b.STOPPING);
                        r(j2.b.RUNNING);
                        n();
                        break;
                    case 4:
                    case 5:
                    case 6:
                        throw new AssertionError("isStoppable is incorrectly implemented, saw: " + bVarA);
                }
                return this;
            } catch (Throwable th) {
                try {
                    f2.b(th);
                    t(th);
                } finally {
                    this.f85074a.D();
                    k();
                }
            }
        }
        return this;
    }

    @Override // com.google.common.util.concurrent.j2
    public final boolean isRunning() {
        return this.f85080g.a() == j2.b.RUNNING;
    }

    @y5.g
    protected void l() {
    }

    @y5.g
    protected abstract void m();

    @y5.g
    protected abstract void n();

    @Override // com.google.common.util.concurrent.j2
    public final j2.b state() {
        return this.f85080g.a();
    }

    protected final void t(Throwable cause) {
        cause.getClass();
        this.f85074a.g();
        try {
            j2.b bVarA = this.f85080g.a();
            int i10 = f.f85086a[bVarA.ordinal()];
            if (i10 != 1) {
                if (i10 == 2 || i10 == 3 || i10 == 4) {
                    this.f85080g = new k(j2.b.FAILED, false, cause);
                    o(bVarA, cause);
                } else if (i10 != 5) {
                }
                return;
            }
            throw new IllegalStateException("Failed while in state:" + bVarA, cause);
        } finally {
            this.f85074a.D();
            k();
        }
    }

    public String toString() {
        return getClass().getSimpleName() + " [" + this.f85080g.a() + "]";
    }

    protected final void u() {
        this.f85074a.g();
        try {
            if (this.f85080g.f85091a != j2.b.STARTING) {
                IllegalStateException illegalStateException = new IllegalStateException("Cannot notifyStarted() when the service is " + this.f85080g.f85091a);
                t(illegalStateException);
                throw illegalStateException;
            }
            if (this.f85080g.f85092b) {
                this.f85080g = new k(j2.b.STOPPING);
                n();
            } else {
                this.f85080g = new k(j2.b.RUNNING);
                p();
            }
            this.f85074a.D();
            k();
        } catch (Throwable th) {
            this.f85074a.D();
            k();
            throw th;
        }
    }

    protected final void v() {
        this.f85074a.g();
        try {
            j2.b bVarA = this.f85080g.a();
            switch (f.f85086a[bVarA.ordinal()]) {
                case 1:
                case 5:
                case 6:
                    throw new IllegalStateException("Cannot notifyStopped() when the service is " + bVarA);
                case 2:
                case 3:
                case 4:
                    this.f85080g = new k(j2.b.TERMINATED);
                    s(bVarA);
                    break;
            }
        } finally {
            this.f85074a.D();
            k();
        }
    }
}