package net.time4j.sql;

import androidx.compose.material3.internal.j1;
import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;
import net.time4j.d0;
import net.time4j.engine.ChronoException;
import net.time4j.engine.b0;
import net.time4j.j;
import net.time4j.l0;
import net.time4j.m0;
import net.time4j.n0;
import net.time4j.scale.f;
import net.time4j.tz.l;
import net.time4j.x0;

/* JADX INFO: compiled from: JDBCAdapter.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class a<S, T> extends x0<S, T> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final boolean f114280g = Boolean.getBoolean("net.time4j.sql.utc.conversion");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final l0 f114281h = l0.C1(0, b0.UNIX);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a<Date, l0> f114282i = new b();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a<Time, m0> f114283j = new d();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a<Timestamp, n0> f114284k = new e();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a<Timestamp, d0> f114285l = new c();

    /* JADX INFO: compiled from: JDBCAdapter.java */
    private static class b extends a<Date, l0> {
        private b() {
        }

        @Override // net.time4j.engine.y
        public Class<Date> a() {
            return Date.class;
        }

        @Override // net.time4j.x0, net.time4j.engine.y
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Date c(l0 l0Var) {
            int iL = l0Var.l();
            if (iL < 1900 || iL > 9999) {
                throw new ChronoException("SQL-Date is only defined in year range of 1900-9999.");
            }
            long jI = net.time4j.base.c.i(((Long) l0Var.v(b0.UNIX)).longValue(), j1.f23309b);
            if (!a.f114280g) {
                jI -= (long) (l.e0().H(l0Var, m0.f1(0)).m() * 1000);
            }
            return new Date(jI);
        }

        @Override // net.time4j.x0, net.time4j.engine.y
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public l0 b(Date date) {
            long time = date.getTime();
            if (!a.f114280g) {
                time += (long) (l.e0().I(d0.b1(net.time4j.base.c.b(time, 1000), f.POSIX)).m() * 1000);
            }
            return (l0) l0.Y0().y().f(net.time4j.base.c.b(time, 86400000) - 730);
        }

        b(C1245a c1245a) {
        }
    }

    /* JADX INFO: compiled from: JDBCAdapter.java */
    private static class c extends a<Timestamp, d0> {
        private c() {
        }

        @Override // net.time4j.engine.y
        public Class<Timestamp> a() {
            return Timestamp.class;
        }

        @Override // net.time4j.x0, net.time4j.engine.y
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Timestamp c(d0 d0Var) {
            Timestamp timestamp = new Timestamp(net.time4j.base.c.i(d0Var.j(), 1000L));
            timestamp.setNanos(d0Var.a());
            return timestamp;
        }

        @Override // net.time4j.x0, net.time4j.engine.y
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public d0 b(Timestamp timestamp) {
            try {
                return d0.a1(net.time4j.base.c.b(timestamp.getTime(), 1000), timestamp.getNanos(), f.POSIX);
            } catch (IllegalArgumentException e10) {
                throw new ChronoException(e10.getMessage(), (Throwable) e10);
            }
        }

        c(C1245a c1245a) {
        }
    }

    /* JADX INFO: compiled from: JDBCAdapter.java */
    private static class d extends a<Time, m0> {
        private d() {
        }

        @Override // net.time4j.engine.y
        public Class<Time> a() {
            return Time.class;
        }

        @Override // net.time4j.x0, net.time4j.engine.y
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Time c(m0 m0Var) {
            long jS = m0Var.s(m0.G);
            if (!a.f114280g) {
                jS -= (long) (l.e0().H(a.f114281h, m0Var).m() * 1000);
            }
            return new Time(jS);
        }

        @Override // net.time4j.x0, net.time4j.engine.y
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public m0 b(Time time) {
            long time2 = time.getTime();
            if (!a.f114280g) {
                time2 += (long) (l.e0().I(d0.b1(net.time4j.base.c.b(time2, 1000), f.POSIX)).m() * 1000);
            }
            return (m0) m0.d1().H(m0.G, net.time4j.base.c.d(time2, 86400000));
        }

        d(C1245a c1245a) {
        }
    }

    /* JADX INFO: compiled from: JDBCAdapter.java */
    private static class e extends a<Timestamp, n0> {
        private e() {
        }

        @Override // net.time4j.engine.y
        public Class<Timestamp> a() {
            return Timestamp.class;
        }

        @Override // net.time4j.x0, net.time4j.engine.y
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Timestamp c(n0 n0Var) {
            long jI = net.time4j.base.c.i(((Long) n0Var.i0().v(b0.UNIX)).longValue(), j1.f23309b);
            long jS = n0Var.s(m0.G);
            if (!a.f114280g) {
                jS -= (long) (l.e0().H(n0Var, n0Var).m() * 1000);
            }
            Timestamp timestamp = new Timestamp(net.time4j.base.c.f(jI, jS));
            timestamp.setNanos(n0Var.s(m0.F));
            return timestamp;
        }

        @Override // net.time4j.x0, net.time4j.engine.y
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public n0 b(Timestamp timestamp) {
            long time = timestamp.getTime();
            if (!a.f114280g) {
                time += (long) (l.e0().I(d0.b1(net.time4j.base.c.b(time, 1000), f.POSIX)).m() * 1000);
            }
            return (n0) n0.E0(l0.C1(net.time4j.base.c.b(time, 86400000), b0.UNIX), (m0) m0.f1(0).S(net.time4j.base.c.d(time, 86400000), j.MILLIS)).H(m0.F, timestamp.getNanos());
        }

        e(C1245a c1245a) {
        }
    }

    private a() {
    }

    a(C1245a c1245a) {
    }
}