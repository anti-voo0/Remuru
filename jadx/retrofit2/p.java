package retrofit2;

import android.os.Handler;
import android.os.Looper;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import retrofit2.c;
import retrofit2.f;

/* JADX INFO: compiled from: Platform.java */
/* JADX INFO: loaded from: classes8.dex */
class p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p f118419b = f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f118420a;

    /* JADX INFO: compiled from: Platform.java */
    static final class a extends p {

        /* JADX INFO: renamed from: retrofit2.p$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Platform.java */
        static class ExecutorC1311a implements Executor {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Handler f118421a = new Handler(Looper.getMainLooper());

            ExecutorC1311a() {
            }

            @Override // java.util.concurrent.Executor
            public void execute(Runnable runnable) {
                this.f118421a.post(runnable);
            }
        }

        a() {
            super(true);
        }

        @Override // retrofit2.p
        public Executor c() {
            return new ExecutorC1311a();
        }
    }

    p(boolean z10) {
        this.f118420a = z10;
    }

    private static p f() {
        try {
            Class.forName("android.os.Build");
            return new a(true);
        } catch (ClassNotFoundException unused) {
            return new p(true);
        }
    }

    static p g() {
        return f118419b;
    }

    List<? extends c.a> a(@tb.h Executor executor) {
        g gVar = new g(executor);
        return this.f118420a ? Arrays.asList(e.f118311a, gVar) : Collections.singletonList(gVar);
    }

    int b() {
        return this.f118420a ? 2 : 1;
    }

    @tb.h
    Executor c() {
        return null;
    }

    List<? extends f.a> d() {
        return this.f118420a ? Collections.singletonList(n.f118372a) : Collections.EMPTY_LIST;
    }

    int e() {
        return this.f118420a ? 1 : 0;
    }

    @tb.h
    Object h(Method method, Class<?> cls, Object obj, @tb.h Object... objArr) throws Throwable {
        Constructor declaredConstructor = MethodHandles.Lookup.class.getDeclaredConstructor(Class.class, Integer.TYPE);
        declaredConstructor.setAccessible(true);
        return ((MethodHandles.Lookup) declaredConstructor.newInstance(cls, -1)).unreflectSpecial(method, cls).bindTo(obj).invokeWithArguments(objArr);
    }

    boolean i(Method method) {
        return this.f118420a && method.isDefault();
    }
}