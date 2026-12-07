package androidx.work.impl;

import androidx.work.WorkerParameters;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkLauncher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Landroidx/work/impl/z0;", "Landroidx/work/impl/x0;", "Landroidx/work/impl/t;", "processor", "Landroidx/work/impl/utils/taskexecutor/b;", "workTaskExecutor", "<init>", "(Landroidx/work/impl/t;Landroidx/work/impl/utils/taskexecutor/b;)V", "Landroidx/work/impl/z;", "workSpecId", "Landroidx/work/WorkerParameters$a;", "runtimeExtras", "", "c", "(Landroidx/work/impl/z;Landroidx/work/WorkerParameters$a;)V", "", "reason", "d", "(Landroidx/work/impl/z;I)V", "a", "Landroidx/work/impl/t;", "g", "()Landroidx/work/impl/t;", "b", "Landroidx/work/impl/utils/taskexecutor/b;", "h", "()Landroidx/work/impl/utils/taskexecutor/b;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class z0 implements x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final t f65911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.work.impl.utils.taskexecutor.b f65912b;

    public z0(@qd.l t processor, @qd.l androidx.work.impl.utils.taskexecutor.b workTaskExecutor) {
        Intrinsics.p(processor, "processor");
        Intrinsics.p(workTaskExecutor, "workTaskExecutor");
        this.f65911a = processor;
        this.f65912b = workTaskExecutor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(z0 z0Var, z zVar, WorkerParameters.a aVar) throws Throwable {
        z0Var.f65911a.q(zVar, aVar);
    }

    @Override // androidx.work.impl.x0
    public void c(@qd.l final z workSpecId, @qd.m final WorkerParameters.a aVar) {
        Intrinsics.p(workSpecId, "workSpecId");
        this.f65912b.b(new Runnable() { // from class: androidx.work.impl.y0
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                z0.i(this.f65907a, workSpecId, aVar);
            }
        });
    }

    @Override // androidx.work.impl.x0
    public void d(@qd.l z workSpecId, int i10) {
        Intrinsics.p(workSpecId, "workSpecId");
        this.f65912b.b(new androidx.work.impl.utils.n0(this.f65911a, workSpecId, false, i10));
    }

    @qd.l
    public final t g() {
        return this.f65911a;
    }

    @qd.l
    public final androidx.work.impl.utils.taskexecutor.b h() {
        return this.f65912b;
    }
}