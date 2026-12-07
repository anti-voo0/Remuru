package io.reactivex.internal.schedulers;

import io.reactivex.j0;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: ImmediateThinScheduler.java */
/* JADX INFO: loaded from: classes7.dex */
public final class e extends j0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j0 f103111c = new e();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final j0.c f103112d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final io.reactivex.disposables.c f103113e;

    /* JADX INFO: compiled from: ImmediateThinScheduler.java */
    static final class a extends j0.c {
        a() {
        }

        @Override // io.reactivex.j0.c
        @pb.f
        public io.reactivex.disposables.c b(@pb.f Runnable runnable) {
            runnable.run();
            return e.f103113e;
        }

        @Override // io.reactivex.j0.c
        @pb.f
        public io.reactivex.disposables.c c(@pb.f Runnable runnable, long j10, @pb.f TimeUnit timeUnit) {
            throw new UnsupportedOperationException("This scheduler doesn't support delayed execution");
        }

        @Override // io.reactivex.j0.c
        @pb.f
        public io.reactivex.disposables.c d(@pb.f Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
            throw new UnsupportedOperationException("This scheduler doesn't support periodic execution");
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return false;
        }
    }

    static {
        io.reactivex.disposables.c cVarF = io.reactivex.disposables.d.f(io.reactivex.internal.functions.a.f98614b);
        f103113e = cVarF;
        cVarF.dispose();
    }

    private e() {
    }

    @Override // io.reactivex.j0
    @pb.f
    public j0.c d() {
        return f103112d;
    }

    @Override // io.reactivex.j0
    @pb.f
    public io.reactivex.disposables.c f(@pb.f Runnable runnable) {
        runnable.run();
        return f103113e;
    }

    @Override // io.reactivex.j0
    @pb.f
    public io.reactivex.disposables.c g(@pb.f Runnable runnable, long j10, TimeUnit timeUnit) {
        throw new UnsupportedOperationException("This scheduler doesn't support delayed execution");
    }

    @Override // io.reactivex.j0
    @pb.f
    public io.reactivex.disposables.c h(@pb.f Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        throw new UnsupportedOperationException("This scheduler doesn't support periodic execution");
    }
}