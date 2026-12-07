package androidx.startup;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Trace;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.startup.c;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: AppInitializer.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile a f63273e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    final Context f63277c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f63272d = "Startup";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f63274f = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    final Set<Class<? extends b<?>>> f63276b = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    final Map<Class<?>, Object> f63275a = new HashMap();

    a(@o0 Context context) {
        this.f63277c = context.getApplicationContext();
    }

    @o0
    private <T> T d(@o0 Class<? extends b<?>> cls, @o0 Set<Class<?>> set) {
        T t10;
        if (androidx.tracing.b.i()) {
            try {
                androidx.tracing.b.c(cls.getSimpleName());
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        if (set.contains(cls)) {
            throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
        }
        if (this.f63275a.containsKey(cls)) {
            t10 = (T) this.f63275a.get(cls);
        } else {
            set.add(cls);
            try {
                b<?> bVarNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
                List<Class<? extends b<?>>> listDependencies = bVarNewInstance.dependencies();
                if (!listDependencies.isEmpty()) {
                    for (Class<? extends b<?>> cls2 : listDependencies) {
                        if (!this.f63275a.containsKey(cls2)) {
                            d(cls2, set);
                        }
                    }
                }
                t10 = (T) bVarNewInstance.a(this.f63277c);
                set.remove(cls);
                this.f63275a.put(cls, t10);
            } catch (Throwable th2) {
                throw new StartupException(th2);
            }
        }
        Trace.endSection();
        return t10;
    }

    @o0
    public static a e(@o0 Context context) {
        if (f63273e == null) {
            synchronized (f63274f) {
                try {
                    if (f63273e == null) {
                        f63273e = new a(context);
                    }
                } finally {
                }
            }
        }
        return f63273e;
    }

    static void h(@o0 a aVar) {
        synchronized (f63274f) {
            f63273e = aVar;
        }
    }

    void a() {
        try {
            try {
                androidx.tracing.b.c("Startup");
                b(this.f63277c.getPackageManager().getProviderInfo(new ComponentName(this.f63277c.getPackageName(), InitializationProvider.class.getName()), 128).metaData);
            } catch (PackageManager.NameNotFoundException e10) {
                throw new StartupException(e10);
            }
        } finally {
            Trace.endSection();
        }
    }

    void b(@q0 Bundle bundle) {
        String string = this.f63277c.getString(c.a.f63278a);
        if (bundle != null) {
            try {
                HashSet hashSet = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (b.class.isAssignableFrom(cls)) {
                            this.f63276b.add((Class<? extends b<?>>) cls);
                        }
                    }
                }
                Iterator<Class<? extends b<?>>> it = this.f63276b.iterator();
                while (it.hasNext()) {
                    d(it.next(), hashSet);
                }
            } catch (ClassNotFoundException e10) {
                throw new StartupException(e10);
            }
        }
    }

    @o0
    <T> T c(@o0 Class<? extends b<?>> cls) {
        T t10;
        synchronized (f63274f) {
            try {
                t10 = (T) this.f63275a.get(cls);
                if (t10 == null) {
                    t10 = (T) d(cls, new HashSet());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return t10;
    }

    @o0
    public <T> T f(@o0 Class<? extends b<T>> cls) {
        return (T) c(cls);
    }

    public boolean g(@o0 Class<? extends b<?>> cls) {
        return this.f63276b.contains(cls);
    }
}