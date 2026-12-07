package androidx.work;

import android.content.Context;
import androidx.annotation.n1;
import androidx.work.c0;
import com.google.common.util.concurrent.t1;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Worker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH'¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u000b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/work/Worker;", "Landroidx/work/c0;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/c0$a;", "w", "()Landroidx/work/c0$a;", "Lcom/google/common/util/concurrent/t1;", "u", "()Lcom/google/common/util/concurrent/t1;", "Landroidx/work/q;", "d", "x", "()Landroidx/work/q;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class Worker extends c0 {

    /* JADX INFO: compiled from: Worker.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/work/q;", "d", "()Landroidx/work/q;"}, k = 3, mv = {1, 8, 0})
    static final class a extends Lambda implements Function0<q> {
        a() {
            super(0);
        }

        public final q d() {
            Worker.this.x();
            throw null;
        }

        @Override // kotlin.jvm.functions.Function0
        public q invoke() {
            Worker.this.x();
            throw null;
        }
    }

    /* JADX INFO: compiled from: Worker.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/work/c0$a;", "d", "()Landroidx/work/c0$a;"}, k = 3, mv = {1, 8, 0})
    static final class b extends Lambda implements Function0<c0.a> {
        b() {
            super(0);
        }

        public final c0.a d() {
            return Worker.this.w();
        }

        @Override // kotlin.jvm.functions.Function0
        public c0.a invoke() {
            return Worker.this.w();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Worker(@qd.l Context context, @qd.l WorkerParameters workerParams) {
        super(context, workerParams);
        Intrinsics.p(context, "context");
        Intrinsics.p(workerParams, "workerParams");
    }

    @Override // androidx.work.c0
    @qd.l
    public t1<q> d() {
        Executor backgroundExecutor = c();
        Intrinsics.o(backgroundExecutor, "backgroundExecutor");
        return j1.e(backgroundExecutor, new a());
    }

    @Override // androidx.work.c0
    @qd.l
    public final t1<c0.a> u() {
        Executor backgroundExecutor = c();
        Intrinsics.o(backgroundExecutor, "backgroundExecutor");
        return j1.e(backgroundExecutor, new b());
    }

    @n1
    @qd.l
    public abstract c0.a w();

    @n1
    @qd.l
    public q x() {
        throw new IllegalStateException("Expedited WorkRequests require a Worker to provide an implementation for `getForegroundInfo()`");
    }
}