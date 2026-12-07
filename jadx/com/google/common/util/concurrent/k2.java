package com.google.common.util.concurrent;

import com.google.common.base.b0;
import com.google.common.collect.a8;
import com.google.common.collect.g6;
import com.google.common.collect.k6;
import com.google.common.collect.k8;
import com.google.common.collect.m6;
import com.google.common.collect.m8;
import com.google.common.collect.mb;
import com.google.common.collect.p8;
import com.google.common.collect.q6;
import com.google.common.collect.w7;
import com.google.common.collect.x9;
import com.google.common.collect.y6;
import com.google.common.collect.z6;
import com.google.common.collect.z8;
import com.google.common.util.concurrent.j2;
import com.google.common.util.concurrent.w1;
import com.google.common.util.concurrent.z1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.logging.Level;

/* JADX INFO: compiled from: ServiceManager.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.annotations.d
@o0
public final class k2 implements l2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final s1 f84973c = new s1(k2.class);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final w1.a<e> f84974d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final w1.a<e> f84975e = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f84976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k6<j2> f84977b;

    /* JADX INFO: compiled from: ServiceManager.java */
    class a implements w1.a<e> {
        a() {
        }

        @Override // com.google.common.util.concurrent.w1.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(e listener) {
            listener.getClass();
        }

        public String toString() {
            return "healthy()";
        }
    }

    /* JADX INFO: compiled from: ServiceManager.java */
    class b implements w1.a<e> {
        b() {
        }

        @Override // com.google.common.util.concurrent.w1.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(e listener) {
            listener.getClass();
        }

        public String toString() {
            return "stopped()";
        }
    }

    /* JADX INFO: compiled from: ServiceManager.java */
    private static final class c extends Throwable {
        private c() {
        }

        c(a aVar) {
        }
    }

    /* JADX INFO: compiled from: ServiceManager.java */
    private static final class d extends Throwable {
        d(j2 service) {
            super(service.toString(), service.e(), false, false);
        }
    }

    /* JADX INFO: compiled from: ServiceManager.java */
    public static abstract class e {
        public void a(j2 service) {
        }

        public void b() {
        }

        public void c() {
        }
    }

    /* JADX INFO: compiled from: ServiceManager.java */
    private static final class f extends q {
        private f() {
        }

        @Override // com.google.common.util.concurrent.q
        protected void m() {
            u();
        }

        @Override // com.google.common.util.concurrent.q
        protected void n() {
            v();
        }

        /* synthetic */ f(a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: ServiceManager.java */
    private static final class g extends j2.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final j2 f84978a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final WeakReference<h> f84979b;

        g(j2 service, WeakReference<h> state) {
            this.f84978a = service;
            this.f84979b = state;
        }

        @Override // com.google.common.util.concurrent.j2.a
        public void a(j2.b from, Throwable failure) {
            h hVar = this.f84979b.get();
            if (hVar != null) {
                if ((!(this.f84978a instanceof f)) & (from != j2.b.STARTING)) {
                    k2.f84973c.a().log(Level.SEVERE, "Service " + this.f84978a + " has failed in the " + from + " state.", failure);
                }
                hVar.n(this.f84978a, from, j2.b.FAILED);
            }
        }

        @Override // com.google.common.util.concurrent.j2.a
        public void b() {
            h hVar = this.f84979b.get();
            if (hVar != null) {
                hVar.n(this.f84978a, j2.b.STARTING, j2.b.RUNNING);
            }
        }

        @Override // com.google.common.util.concurrent.j2.a
        public void c() {
            h hVar = this.f84979b.get();
            if (hVar != null) {
                hVar.n(this.f84978a, j2.b.NEW, j2.b.STARTING);
                if (this.f84978a instanceof f) {
                    return;
                }
                k2.f84973c.a().log(Level.FINE, "Starting {0}.", this.f84978a);
            }
        }

        @Override // com.google.common.util.concurrent.j2.a
        public void d(j2.b from) {
            h hVar = this.f84979b.get();
            if (hVar != null) {
                hVar.n(this.f84978a, from, j2.b.STOPPING);
            }
        }

        @Override // com.google.common.util.concurrent.j2.a
        public void e(j2.b from) {
            h hVar = this.f84979b.get();
            if (hVar != null) {
                if (!(this.f84978a instanceof f)) {
                    k2.f84973c.a().log(Level.FINE, "Service {0} has terminated. Previous state was: {1}", new Object[]{this.f84978a, from});
                }
                hVar.n(this.f84978a, from, j2.b.TERMINATED);
            }
        }
    }

    /* JADX INFO: compiled from: ServiceManager.java */
    private static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final z1 f84980a = new z1();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @z5.a("monitor")
        final x9<j2.b, j2> f84981b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @z5.a("monitor")
        final p8<j2.b> f84982c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @z5.a("monitor")
        final IdentityHashMap<j2, com.google.common.base.q0> f84983d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @z5.a("monitor")
        boolean f84984e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @z5.a("monitor")
        boolean f84985f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final int f84986g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final z1.a f84987h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final z1.a f84988i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final w1<e> f84989j;

        /* JADX INFO: compiled from: ServiceManager.java */
        class a implements com.google.common.base.t<Map.Entry<j2, Long>, Long> {
            a() {
            }

            @Override // com.google.common.base.t
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Long apply(Map.Entry<j2, Long> input) {
                return input.getValue();
            }
        }

        /* JADX INFO: compiled from: ServiceManager.java */
        class b implements w1.a<e> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ j2 f84991a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ h f84992b;

            b(final h this$0, final j2 val$service) {
                this.f84991a = val$service;
                this.f84992b = this$0;
            }

            @Override // com.google.common.util.concurrent.w1.a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void a(e listener) {
                listener.getClass();
            }

            public String toString() {
                return "failed({service=" + this.f84991a + "})";
            }
        }

        /* JADX INFO: compiled from: ServiceManager.java */
        final class c extends z1.a {
            c() {
                super(h.this.f84980a);
            }

            @Override // com.google.common.util.concurrent.z1.a
            @z5.a("ServiceManagerState.this.monitor")
            public boolean a() {
                int iO4 = h.this.f84982c.o4(j2.b.RUNNING);
                h hVar = h.this;
                return iO4 == hVar.f84986g || hVar.f84982c.contains(j2.b.STOPPING) || h.this.f84982c.contains(j2.b.TERMINATED) || h.this.f84982c.contains(j2.b.FAILED);
            }
        }

        /* JADX INFO: compiled from: ServiceManager.java */
        final class d extends z1.a {
            d() {
                super(h.this.f84980a);
            }

            @Override // com.google.common.util.concurrent.z1.a
            @z5.a("ServiceManagerState.this.monitor")
            public boolean a() {
                return h.this.f84982c.o4(j2.b.FAILED) + h.this.f84982c.o4(j2.b.TERMINATED) == h.this.f84986g;
            }
        }

        h(g6<j2> services) {
            x9<j2.b, j2> x9VarA = k8.c(j2.b.class).h(2).a();
            this.f84981b = x9VarA;
            this.f84982c = x9VarA.z();
            this.f84983d = new IdentityHashMap<>();
            this.f84987h = new c();
            this.f84988i = new d();
            this.f84989j = new w1<>();
            this.f84986g = services.size();
            x9VarA.G3(j2.b.NEW, services);
        }

        void a(e listener, Executor executor) {
            this.f84989j.b(listener, executor);
        }

        void b() {
            this.f84980a.q(this.f84987h);
            try {
                f();
            } finally {
                this.f84980a.D();
            }
        }

        void c(long timeout, TimeUnit unit) throws TimeoutException {
            this.f84980a.g();
            try {
                if (this.f84980a.N(this.f84987h, timeout, unit)) {
                    f();
                } else {
                    throw new TimeoutException("Timeout waiting for the services to become healthy. The following services have not started: " + m8.n(this.f84981b, com.google.common.base.l0.n(y6.O(j2.b.NEW, j2.b.STARTING))));
                }
            } finally {
                this.f84980a.D();
            }
        }

        void d() {
            this.f84980a.q(this.f84988i);
            this.f84980a.D();
        }

        void e(long timeout, TimeUnit unit) throws TimeoutException {
            this.f84980a.g();
            try {
                if (this.f84980a.N(this.f84988i, timeout, unit)) {
                    return;
                }
                throw new TimeoutException("Timeout waiting for the services to stop. The following services have not stopped: " + m8.n(this.f84981b, com.google.common.base.l0.q(com.google.common.base.l0.n(EnumSet.of(j2.b.TERMINATED, j2.b.FAILED)))));
            } finally {
                this.f84980a.D();
            }
        }

        @z5.a("monitor")
        void f() {
            p8<j2.b> p8Var = this.f84982c;
            j2.b bVar = j2.b.RUNNING;
            if (p8Var.o4(bVar) != this.f84986g) {
                IllegalStateException illegalStateException = new IllegalStateException("Expected to be healthy after starting. The following services are not running: " + m8.n(this.f84981b, com.google.common.base.l0.q(com.google.common.base.l0.m(bVar))));
                Iterator it = this.f84981b.v((Object) j2.b.FAILED).iterator();
                while (it.hasNext()) {
                    illegalStateException.addSuppressed(new d((j2) it.next()));
                }
                throw illegalStateException;
            }
        }

        void g() {
            com.google.common.base.j0.h0(!this.f84980a.B(), "It is incorrect to execute listeners with the monitor held.");
            this.f84989j.c();
        }

        void h(final j2 service) {
            this.f84989j.d(new b(this, service));
        }

        void i() {
            this.f84989j.d(k2.f84974d);
        }

        void j() {
            this.f84989j.d(k2.f84975e);
        }

        void k() {
            this.f84980a.g();
            try {
                if (!this.f84985f) {
                    this.f84984e = true;
                    return;
                }
                ArrayList arrayList = new ArrayList();
                mb it = l().values().iterator();
                while (it.hasNext()) {
                    j2 j2Var = (j2) it.next();
                    if (j2Var.state() != j2.b.NEW) {
                        arrayList.add(j2Var);
                    }
                }
                throw new IllegalArgumentException("Services started transitioning asynchronously before the ServiceManager was constructed: " + arrayList);
            } finally {
                this.f84980a.D();
            }
        }

        z6<j2.b, j2> l() {
            z6.a aVar = new z6.a();
            this.f84980a.g();
            try {
                for (Map.Entry entry : this.f84981b.entries()) {
                    if (!(entry.getValue() instanceof f)) {
                        aVar.u(entry);
                    }
                }
                this.f84980a.D();
                return aVar.a();
            } catch (Throwable th) {
                this.f84980a.D();
                throw th;
            }
        }

        m6<j2, Long> m() {
            this.f84980a.g();
            try {
                ArrayList arrayListU = w7.u(this.f84983d.size());
                for (Map.Entry<j2, com.google.common.base.q0> entry : this.f84983d.entrySet()) {
                    j2 key = entry.getKey();
                    com.google.common.base.q0 value = entry.getValue();
                    if (!value.i() && !(key instanceof f)) {
                        arrayListU.add(a8.O(key, Long.valueOf(value.g(TimeUnit.MILLISECONDS))));
                    }
                }
                this.f84980a.D();
                Collections.sort(arrayListU, z8.c0().k0(new a()));
                return m6.g(arrayListU);
            } catch (Throwable th) {
                this.f84980a.D();
                throw th;
            }
        }

        void n(final j2 service, j2.b from, j2.b to) {
            service.getClass();
            com.google.common.base.j0.d(from != to);
            this.f84980a.g();
            try {
                this.f84985f = true;
                if (this.f84984e) {
                    com.google.common.base.j0.B0(this.f84981b.remove(from, service), "Service %s not at the expected location in the state map %s", service, from);
                    com.google.common.base.j0.B0(this.f84981b.put(to, service), "Service %s in the state map unexpectedly at %s", service, to);
                    com.google.common.base.q0 q0VarC = this.f84983d.get(service);
                    if (q0VarC == null) {
                        q0VarC = com.google.common.base.q0.c();
                        this.f84983d.put(service, q0VarC);
                    }
                    j2.b bVar = j2.b.RUNNING;
                    if (to.compareTo(bVar) >= 0 && q0VarC.i()) {
                        q0VarC.l();
                        if (!(service instanceof f)) {
                            k2.f84973c.a().log(Level.FINE, "Started {0} in {1}.", new Object[]{service, q0VarC});
                        }
                    }
                    j2.b bVar2 = j2.b.FAILED;
                    if (to == bVar2) {
                        h(service);
                    }
                    if (this.f84982c.o4(bVar) == this.f84986g) {
                        i();
                    } else if (this.f84982c.o4(j2.b.TERMINATED) + this.f84982c.o4(bVar2) == this.f84986g) {
                        j();
                    }
                }
                this.f84980a.D();
                g();
            } catch (Throwable th) {
                this.f84980a.D();
                g();
                throw th;
            }
        }

        void o(j2 service) {
            this.f84980a.g();
            try {
                if (this.f84983d.get(service) == null) {
                    this.f84983d.put(service, com.google.common.base.q0.c());
                }
            } finally {
                this.f84980a.D();
            }
        }
    }

    public k2(Iterable<? extends j2> services) {
        k6<j2> k6VarX = k6.x(services);
        if (k6VarX.isEmpty()) {
            f84973c.a().log(Level.WARNING, "ServiceManager configured with no services.  Is your application configured properly?", (Throwable) new c());
            k6VarX = k6.J(new f(null));
        }
        h hVar = new h(k6VarX);
        this.f84976a = hVar;
        this.f84977b = k6VarX;
        WeakReference weakReference = new WeakReference(hVar);
        mb it = k6VarX.iterator();
        while (it.hasNext()) {
            j2 j2Var = (j2) it.next();
            j2Var.a(new g(j2Var, weakReference), m0.INSTANCE);
            com.google.common.base.j0.u(j2Var.state() == j2.b.NEW, "Can only manage NEW services, %s", j2Var);
        }
        this.f84976a.k();
    }

    @Override // com.google.common.util.concurrent.l2
    public q6 a() {
        return this.f84976a.l();
    }

    public void e(e listener, Executor executor) {
        this.f84976a.a(listener, executor);
    }

    public void f() {
        this.f84976a.b();
    }

    public void g(long timeout, TimeUnit unit) throws TimeoutException {
        this.f84976a.c(timeout, unit);
    }

    public void h() {
        this.f84976a.d();
    }

    public void i(long timeout, TimeUnit unit) throws TimeoutException {
        this.f84976a.e(timeout, unit);
    }

    public boolean j() {
        mb it = this.f84977b.iterator();
        while (it.hasNext()) {
            if (!((j2) it.next()).isRunning()) {
                return false;
            }
        }
        return true;
    }

    public z6<j2.b, j2> k() {
        return this.f84976a.l();
    }

    @y5.a
    public k2 l() {
        mb it = this.f84977b.iterator();
        while (it.hasNext()) {
            com.google.common.base.j0.x0(((j2) it.next()).state() == j2.b.NEW, "Not all services are NEW, cannot start %s", this);
        }
        mb it2 = this.f84977b.iterator();
        while (it2.hasNext()) {
            j2 j2Var = (j2) it2.next();
            try {
                this.f84976a.o(j2Var);
                j2Var.g();
            } catch (IllegalStateException e10) {
                f84973c.a().log(Level.WARNING, "Unable to start Service " + j2Var, (Throwable) e10);
            }
        }
        return this;
    }

    public m6<j2, Long> m() {
        return this.f84976a.m();
    }

    @y5.a
    public k2 n() {
        mb it = this.f84977b.iterator();
        while (it.hasNext()) {
            ((j2) it.next()).h();
        }
        return this;
    }

    public String toString() {
        b0.b bVarB = com.google.common.base.b0.b(k2.class);
        bVarB.f("services", com.google.common.collect.b3.d(this.f84977b, com.google.common.base.l0.q(com.google.common.base.l0.o(f.class))));
        return bVarB.toString();
    }
}