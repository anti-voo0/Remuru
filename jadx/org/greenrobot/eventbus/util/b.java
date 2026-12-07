package org.greenrobot.eventbus.util;

import java.lang.reflect.Constructor;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.logging.Level;

/* JADX INFO: compiled from: AsyncExecutor.java */
/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f116520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Constructor<?> f116521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final org.greenrobot.eventbus.c f116522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f116523d;

    /* JADX INFO: renamed from: org.greenrobot.eventbus.util.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AsyncExecutor.java */
    public static class C1276b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Executor f116524a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Class<?> f116525b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private org.greenrobot.eventbus.c f116526c;

        private C1276b() {
        }

        public b a() {
            return b(null);
        }

        public b b(Object obj) {
            if (this.f116526c == null) {
                this.f116526c = org.greenrobot.eventbus.c.f();
            }
            if (this.f116524a == null) {
                this.f116524a = Executors.newCachedThreadPool();
            }
            if (this.f116525b == null) {
                this.f116525b = e.class;
            }
            return new b(this.f116524a, this.f116526c, this.f116525b, obj);
        }

        public C1276b c(org.greenrobot.eventbus.c cVar) {
            this.f116526c = cVar;
            return this;
        }

        public C1276b d(Class<?> cls) {
            this.f116525b = cls;
            return this;
        }

        public C1276b e(Executor executor) {
            this.f116524a = executor;
            return this;
        }

        C1276b(a aVar) {
        }
    }

    /* JADX INFO: compiled from: AsyncExecutor.java */
    public interface c {
        void run() throws Exception;
    }

    public static /* synthetic */ void a(b bVar, c cVar) {
        bVar.getClass();
        try {
            cVar.run();
        } catch (Exception e10) {
            try {
                Object objNewInstance = bVar.f116521b.newInstance(e10);
                if (objNewInstance instanceof d) {
                    ((d) objNewInstance).a(bVar.f116523d);
                }
                bVar.f116522c.q(objNewInstance);
            } catch (Exception e11) {
                bVar.f116522c.h().b(Level.SEVERE, "Original exception:", e10);
                throw new RuntimeException("Could not create failure event", e11);
            }
        }
    }

    public static C1276b b() {
        return new C1276b();
    }

    public static b c() {
        return new C1276b().b(null);
    }

    public void d(final c cVar) {
        this.f116520a.execute(new Runnable() { // from class: org.greenrobot.eventbus.util.a
            @Override // java.lang.Runnable
            public final void run() {
                b.a(this.f116518a, cVar);
            }
        });
    }

    private b(Executor executor, org.greenrobot.eventbus.c cVar, Class<?> cls, Object obj) {
        this.f116520a = executor;
        this.f116522c = cVar;
        this.f116523d = obj;
        try {
            this.f116521b = cls.getConstructor(Throwable.class);
        } catch (NoSuchMethodException e10) {
            throw new RuntimeException("Failure event class must have a constructor with one parameter of type Throwable", e10);
        }
    }
}