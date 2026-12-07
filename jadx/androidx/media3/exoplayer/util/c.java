package androidx.media3.exoplayer.util;

import androidx.media3.common.util.h1;
import androidx.media3.common.util.r;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ReleasableExecutor.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public interface c extends Executor {

    /* JADX INFO: compiled from: ReleasableExecutor.java */
    class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Executor f54463a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ r f54464b;

        a(Executor executor, r rVar) {
            this.f54463a = executor;
            this.f54464b = rVar;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f54463a.execute(runnable);
        }

        @Override // androidx.media3.exoplayer.util.c
        public void release() {
            this.f54464b.accept(this.f54463a);
        }
    }

    static <T extends Executor> c Q3(T t10, r<T> rVar) {
        return new a(t10, rVar);
    }

    void release();
}