package androidx.arch.core.executor;

import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ArchTaskExecutor.java */
/* JADX INFO: loaded from: classes.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
public class c extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile c f3108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    private static final Executor f3109d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @o0
    private static final Executor f3110e = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private e f3111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    private final e f3112b;

    private c() {
        d dVar = new d();
        this.f3112b = dVar;
        this.f3111a = dVar;
    }

    @o0
    public static Executor g() {
        return f3110e;
    }

    @o0
    public static c h() {
        if (f3108c != null) {
            return f3108c;
        }
        synchronized (c.class) {
            try {
                if (f3108c == null) {
                    f3108c = new c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f3108c;
    }

    @o0
    public static Executor i() {
        return f3109d;
    }

    @Override // androidx.arch.core.executor.e
    public void a(@o0 Runnable runnable) {
        this.f3111a.a(runnable);
    }

    @Override // androidx.arch.core.executor.e
    public boolean c() {
        return this.f3111a.c();
    }

    @Override // androidx.arch.core.executor.e
    public void d(@o0 Runnable runnable) {
        this.f3111a.d(runnable);
    }

    public void j(@q0 e eVar) {
        if (eVar == null) {
            eVar = this.f3112b;
        }
        this.f3111a = eVar;
    }
}