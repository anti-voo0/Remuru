package androidx.work.impl.utils;

import androidx.annotation.m1;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SerialExecutorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class l0 implements androidx.work.impl.utils.taskexecutor.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f65782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.b0("mLock")
    private Runnable f65783c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayDeque<a> f65781a = new ArrayDeque<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Object f65784d = new Object();

    /* JADX INFO: compiled from: SerialExecutorImpl.java */
    static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final l0 f65785a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Runnable f65786b;

        a(@androidx.annotation.o0 l0 serialExecutor, @androidx.annotation.o0 Runnable runnable) {
            this.f65785a = serialExecutor;
            this.f65786b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f65786b.run();
                synchronized (this.f65785a.f65784d) {
                    this.f65785a.b();
                }
            } catch (Throwable th) {
                synchronized (this.f65785a.f65784d) {
                    this.f65785a.b();
                    throw th;
                }
            }
        }
    }

    public l0(@androidx.annotation.o0 Executor executor) {
        this.f65782b = executor;
    }

    @Override // androidx.work.impl.utils.taskexecutor.a
    public boolean X1() {
        boolean z10;
        synchronized (this.f65784d) {
            z10 = !this.f65781a.isEmpty();
        }
        return z10;
    }

    @androidx.annotation.o0
    @m1
    public Executor a() {
        return this.f65782b;
    }

    @androidx.annotation.b0("mLock")
    void b() {
        a aVarPoll = this.f65781a.poll();
        this.f65783c = aVarPoll;
        if (aVarPoll != null) {
            this.f65782b.execute(aVarPoll);
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(@androidx.annotation.o0 Runnable command) {
        synchronized (this.f65784d) {
            try {
                this.f65781a.add(new a(this, command));
                if (this.f65783c == null) {
                    b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}