package t5;

import java.lang.ref.PhantomReference;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: Finalizer.java */
/* JADX INFO: loaded from: classes4.dex */
public class a implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @tb.a
    private static final Constructor<Thread> f118609f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @tb.a
    private static final Field f118610g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference<Class<?>> f118611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PhantomReference<Object> f118612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ReferenceQueue<Object> f118613c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f118608e = "com.google.common.base.FinalizableReference";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Logger f118607d = Logger.getLogger(a.class.getName());

    static {
        Constructor<Thread> constructorC = c();
        f118609f = constructorC;
        f118610g = constructorC == null ? e() : null;
    }

    private a(Class<?> finalizableReferenceClass, ReferenceQueue<Object> queue, PhantomReference<Object> frqReference) {
        this.f118613c = queue;
        this.f118611a = new WeakReference<>(finalizableReferenceClass);
        this.f118612b = frqReference;
    }

    private boolean a(Reference<?> firstReference) {
        Reference<? extends Object> referencePoll;
        Method methodD = d();
        if (methodD == null || !b(firstReference, methodD)) {
            return false;
        }
        do {
            referencePoll = this.f118613c.poll();
            if (referencePoll == null) {
                return true;
            }
        } while (b(referencePoll, methodD));
        return false;
    }

    private boolean b(Reference<?> reference, Method finalizeReferentMethod) {
        reference.clear();
        if (reference == this.f118612b) {
            return false;
        }
        try {
            finalizeReferentMethod.invoke(reference, null);
            return true;
        } catch (Throwable th) {
            f118607d.log(Level.SEVERE, "Error cleaning up after reference.", th);
            return true;
        }
    }

    @tb.a
    private static Constructor<Thread> c() {
        try {
            return Thread.class.getConstructor(ThreadGroup.class, Runnable.class, String.class, Long.TYPE, Boolean.TYPE);
        } catch (Throwable unused) {
            return null;
        }
    }

    @tb.a
    private Method d() {
        Class<?> cls = this.f118611a.get();
        if (cls == null) {
            return null;
        }
        try {
            return cls.getMethod("finalizeReferent", null);
        } catch (NoSuchMethodException e10) {
            throw new AssertionError(e10);
        }
    }

    @tb.a
    private static Field e() {
        try {
            Field declaredField = Thread.class.getDeclaredField("inheritableThreadLocals");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            f118607d.log(Level.INFO, "Couldn't access Thread.inheritableThreadLocals. Reference finalizer threads will inherit thread local values.");
            return null;
        }
    }

    public static void f(Class<?> finalizableReferenceClass, ReferenceQueue<Object> queue, PhantomReference<Object> frqReference) {
        Thread thread;
        if (!finalizableReferenceClass.getName().equals("com.google.common.base.p")) {
            throw new IllegalArgumentException("Expected com.google.common.base.FinalizableReference.");
        }
        a aVar = new a(finalizableReferenceClass, queue, frqReference);
        String name = a.class.getName();
        Constructor<Thread> constructor = f118609f;
        if (constructor != null) {
            try {
                thread = constructor.newInstance(null, aVar, name, 0L, Boolean.FALSE);
            } catch (Throwable th) {
                f118607d.log(Level.INFO, "Failed to create a thread without inherited thread-local values", th);
                thread = null;
            }
        } else {
            thread = null;
        }
        if (thread == null) {
            thread = new Thread(null, aVar, name);
        }
        thread.setDaemon(true);
        try {
            Field field = f118610g;
            if (field != null) {
                field.set(thread, null);
            }
        } catch (Throwable th2) {
            f118607d.log(Level.INFO, "Failed to clear thread local values inherited by reference finalizer thread.", th2);
        }
        thread.start();
    }

    @Override // java.lang.Runnable
    public void run() {
        while (a(this.f118613c.remove())) {
        }
    }
}