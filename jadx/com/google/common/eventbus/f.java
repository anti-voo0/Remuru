package com.google.common.eventbus;

import com.google.common.base.b0;
import com.google.common.util.concurrent.a2;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: EventBus.java */
/* JADX INFO: loaded from: classes4.dex */
@e
public class f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Logger f83785f = Logger.getLogger(f.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f83786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f83787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l f83788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final m f83789d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f83790e;

    /* JADX INFO: compiled from: EventBus.java */
    static final class a implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final a f83791a = new a();

        a() {
        }

        private static Logger b(k context) {
            return Logger.getLogger(f.class.getName() + "." + context.b().c());
        }

        private static String c(k context) {
            Method methodD = context.d();
            return "Exception thrown by subscriber method " + methodD.getName() + '(' + methodD.getParameterTypes()[0].getName() + ") on subscriber " + context.c() + " when dispatching event: " + context.a();
        }

        @Override // com.google.common.eventbus.l
        public void a(Throwable exception, k context) {
            Logger loggerB = b(context);
            Level level = Level.SEVERE;
            if (loggerB.isLoggable(level)) {
                loggerB.log(level, c(context), exception);
            }
        }
    }

    public f() {
        this("default");
    }

    final Executor a() {
        return this.f83787b;
    }

    void b(Throwable e10, k context) {
        e10.getClass();
        context.getClass();
        try {
            this.f83788c.a(e10, context);
        } catch (Throwable th) {
            f83785f.log(Level.SEVERE, String.format(Locale.ROOT, "Exception %s thrown while handling exception: %s", th, e10), th);
        }
    }

    public final String c() {
        return this.f83786a;
    }

    public void d(Object event) {
        Iterator<j> itF = this.f83789d.f(event);
        if (itF.hasNext()) {
            this.f83790e.a(event, itF);
        } else {
            if (event instanceof c) {
                return;
            }
            d(new c(this, event));
        }
    }

    public void e(Object object) {
        this.f83789d.h(object);
    }

    public void f(Object object) {
        this.f83789d.i(object);
    }

    public String toString() {
        b0.b bVarC = b0.c(this);
        bVarC.s(this.f83786a);
        return bVarC.toString();
    }

    public f(String identifier) {
        this(identifier, a2.c(), d.d(), a.f83791a);
    }

    public f(l exceptionHandler) {
        this("default", a2.c(), d.d(), exceptionHandler);
    }

    f(String identifier, Executor executor, d dispatcher, l exceptionHandler) {
        this.f83789d = new m(this);
        identifier.getClass();
        this.f83786a = identifier;
        executor.getClass();
        this.f83787b = executor;
        dispatcher.getClass();
        this.f83790e = dispatcher;
        exceptionHandler.getClass();
        this.f83788c = exceptionHandler;
    }
}