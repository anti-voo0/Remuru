package androidx.work.impl.utils.taskexecutor;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.work.impl.utils.l0;
import java.util.concurrent.Executor;
import kotlinx.coroutines.m0;
import kotlinx.coroutines.z1;

/* JADX INFO: compiled from: WorkManagerTaskExecutor.java */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP})
public class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l0 f65831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m0 f65832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Handler f65833c = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Executor f65834d = new a();

    /* JADX INFO: compiled from: WorkManagerTaskExecutor.java */
    class a implements Executor {
        a() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(@o0 Runnable command) {
            c.this.f65833c.post(command);
        }
    }

    public c(@o0 Executor backgroundExecutor) {
        l0 l0Var = new l0(backgroundExecutor);
        this.f65831a = l0Var;
        this.f65832b = z1.c(l0Var);
    }

    @Override // androidx.work.impl.utils.taskexecutor.b
    @o0
    public m0 a() {
        return this.f65832b;
    }

    @Override // androidx.work.impl.utils.taskexecutor.b
    @o0
    public Executor c() {
        return this.f65834d;
    }

    @Override // androidx.work.impl.utils.taskexecutor.b
    @o0
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public l0 d() {
        return this.f65831a;
    }
}