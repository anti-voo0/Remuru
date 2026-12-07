package com.google.common.base;

import java.io.Closeable;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.ref.PhantomReference;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.reflect.Method;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: FinalizableReferenceQueue.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.annotations.d
@k
public class q implements Closeable, AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ReferenceQueue<Object> f81978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final PhantomReference<Object> f81979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f81980c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f81976e = "com.google.common.base.internal.Finalizer";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Logger f81975d = Logger.getLogger(q.class.getName());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Method f81977f = c(d(new d(), new a(), new b()));

    /* JADX INFO: compiled from: FinalizableReferenceQueue.java */
    static class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final String f81981a = "Could not load Finalizer in its own class loader. Loading Finalizer in the current class loader instead. As a result, you will not be able to garbage collect this class loader. To support reclaiming this class loader, either resolve the underlying issue, or move Guava to your system class path.";

        a() {
        }

        @Override // com.google.common.base.q.c
        @tb.a
        public Class<?> a() {
            try {
                return c(b()).loadClass("com.google.common.base.internal.Finalizer");
            } catch (Exception e10) {
                q.f81975d.log(Level.WARNING, "Could not load Finalizer in its own class loader. Loading Finalizer in the current class loader instead. As a result, you will not be able to garbage collect this class loader. To support reclaiming this class loader, either resolve the underlying issue, or move Guava to your system class path.", (Throwable) e10);
                return null;
            }
        }

        URL b() throws IOException {
            String str = "com.google.common.base.internal.Finalizer".replace(org.apache.commons.io.j.f116242a, '/') + ".class";
            URL resource = getClass().getClassLoader().getResource(str);
            if (resource == null) {
                throw new FileNotFoundException(str);
            }
            String string = resource.toString();
            if (string.endsWith(str)) {
                return new URL(resource, string.substring(0, string.length() - str.length()));
            }
            throw new IOException("Unsupported path style: ".concat(string));
        }

        URLClassLoader c(URL base) {
            return new URLClassLoader(new URL[]{base}, null);
        }
    }

    /* JADX INFO: compiled from: FinalizableReferenceQueue.java */
    static class b implements c {
        b() {
        }

        @Override // com.google.common.base.q.c
        public Class<?> a() {
            try {
                return Class.forName("t5.a");
            } catch (ClassNotFoundException e10) {
                throw new AssertionError(e10);
            }
        }
    }

    /* JADX INFO: compiled from: FinalizableReferenceQueue.java */
    interface c {
        @tb.a
        Class<?> a();
    }

    /* JADX INFO: compiled from: FinalizableReferenceQueue.java */
    static class d implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @com.google.common.annotations.e
        static boolean f81982a;

        d() {
        }

        @Override // com.google.common.base.q.c
        @tb.a
        public Class<?> a() {
            if (f81982a) {
                return null;
            }
            try {
                ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
                if (systemClassLoader != null) {
                    try {
                        return systemClassLoader.loadClass("com.google.common.base.internal.Finalizer");
                    } catch (ClassNotFoundException unused) {
                    }
                }
                return null;
            } catch (SecurityException unused2) {
                q.f81975d.info("Not allowed to access system class loader.");
                return null;
            }
        }
    }

    public q() {
        boolean z10;
        ReferenceQueue<Object> referenceQueue = new ReferenceQueue<>();
        this.f81978a = referenceQueue;
        PhantomReference<Object> phantomReference = new PhantomReference<>(this, referenceQueue);
        this.f81979b = phantomReference;
        try {
            f81977f.invoke(null, p.class, referenceQueue, phantomReference);
            z10 = true;
        } catch (IllegalAccessException e10) {
            throw new AssertionError(e10);
        } catch (Throwable th) {
            f81975d.log(Level.INFO, "Failed to start reference finalizer thread. Reference cleanup will only occur when new references are created.", th);
            z10 = false;
        }
        this.f81980c = z10;
    }

    static Method c(Class<?> finalizer) {
        try {
            return finalizer.getMethod("startFinalizer", Class.class, ReferenceQueue.class, PhantomReference.class);
        } catch (NoSuchMethodException e10) {
            throw new AssertionError(e10);
        }
    }

    private static Class<?> d(c... loaders) {
        for (c cVar : loaders) {
            Class<?> clsA = cVar.a();
            if (clsA != null) {
                return clsA;
            }
        }
        throw new AssertionError();
    }

    /* JADX WARN: Multi-variable type inference failed */
    void b() {
        if (this.f81980c) {
            return;
        }
        while (true) {
            Reference<? extends Object> referencePoll = this.f81978a.poll();
            if (referencePoll == 0) {
                return;
            }
            referencePoll.clear();
            try {
                ((p) referencePoll).a();
            } catch (Throwable th) {
                f81975d.log(Level.SEVERE, "Error cleaning up after reference.", th);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f81979b.enqueue();
        b();
    }
}