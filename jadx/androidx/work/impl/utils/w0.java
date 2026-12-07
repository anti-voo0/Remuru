package androidx.work.impl.utils;

import androidx.annotation.c1;
import androidx.annotation.m1;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: WorkTimer.java */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP})
public class w0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f65842e = androidx.work.d0.i("WorkTimer");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final androidx.work.t0 f65843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Map<androidx.work.impl.model.p, b> f65844b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Map<androidx.work.impl.model.p, a> f65845c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Object f65846d = new Object();

    /* JADX INFO: compiled from: WorkTimer.java */
    @c1({c1.a.LIBRARY_GROUP})
    public interface a {
        void a(@androidx.annotation.o0 androidx.work.impl.model.p id2);
    }

    /* JADX INFO: compiled from: WorkTimer.java */
    @c1({c1.a.LIBRARY_GROUP})
    public static class b implements Runnable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final String f65847c = "WrkTimerRunnable";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final w0 f65848a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final androidx.work.impl.model.p f65849b;

        b(@androidx.annotation.o0 w0 workTimer, @androidx.annotation.o0 androidx.work.impl.model.p id2) {
            this.f65848a = workTimer;
            this.f65849b = id2;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f65848a.f65846d) {
                try {
                    if (this.f65848a.f65844b.remove(this.f65849b) != null) {
                        a aVarRemove = this.f65848a.f65845c.remove(this.f65849b);
                        if (aVarRemove != null) {
                            aVarRemove.a(this.f65849b);
                        }
                    } else {
                        androidx.work.d0 d0VarE = androidx.work.d0.e();
                        String.format("Timer with %s is already marked as complete.", this.f65849b);
                        d0VarE.getClass();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public w0(@androidx.annotation.o0 androidx.work.t0 scheduler) {
        this.f65843a = scheduler;
    }

    @androidx.annotation.o0
    @m1
    public Map<androidx.work.impl.model.p, a> a() {
        Map<androidx.work.impl.model.p, a> map;
        synchronized (this.f65846d) {
            map = this.f65845c;
        }
        return map;
    }

    @androidx.annotation.o0
    @m1
    public Map<androidx.work.impl.model.p, b> b() {
        Map<androidx.work.impl.model.p, b> map;
        synchronized (this.f65846d) {
            map = this.f65844b;
        }
        return map;
    }

    public void c(@androidx.annotation.o0 final androidx.work.impl.model.p id2, long processingTimeMillis, @androidx.annotation.o0 a listener) {
        synchronized (this.f65846d) {
            androidx.work.d0 d0VarE = androidx.work.d0.e();
            Objects.toString(id2);
            d0VarE.getClass();
            d(id2);
            b bVar = new b(this, id2);
            this.f65844b.put(id2, bVar);
            this.f65845c.put(id2, listener);
            this.f65843a.b(processingTimeMillis, bVar);
        }
    }

    public void d(@androidx.annotation.o0 final androidx.work.impl.model.p id2) {
        synchronized (this.f65846d) {
            try {
                if (this.f65844b.remove(id2) != null) {
                    androidx.work.d0 d0VarE = androidx.work.d0.e();
                    Objects.toString(id2);
                    d0VarE.getClass();
                    this.f65845c.remove(id2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}