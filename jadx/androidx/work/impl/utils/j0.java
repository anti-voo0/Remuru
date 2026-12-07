package androidx.work.impl.utils;

import androidx.work.impl.WorkDatabase;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: PruneWorkRunnable.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/work/impl/WorkDatabase;", "Landroidx/work/c;", "configuration", "Landroidx/work/impl/utils/taskexecutor/b;", "executor", "Landroidx/work/j0;", "a", "(Landroidx/work/impl/WorkDatabase;Landroidx/work/c;Landroidx/work/impl/utils/taskexecutor/b;)Landroidx/work/j0;", "work-runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class j0 {

    /* JADX INFO: compiled from: PruneWorkRunnable.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {1, 8, 0})
    static final class a extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ WorkDatabase f65780b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(WorkDatabase workDatabase) {
            super(0);
            this.f65780b = workDatabase;
        }

        public final void d() {
            this.f65780b.y0().d();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    @qd.l
    public static final androidx.work.j0 a(@qd.l WorkDatabase workDatabase, @qd.l androidx.work.c configuration, @qd.l androidx.work.impl.utils.taskexecutor.b executor) {
        Intrinsics.p(workDatabase, "<this>");
        Intrinsics.p(configuration, "configuration");
        Intrinsics.p(executor, "executor");
        androidx.work.w0 w0VarN = configuration.n();
        androidx.work.impl.utils.taskexecutor.a aVarD = executor.d();
        Intrinsics.o(aVarD, "executor.serialTaskExecutor");
        return androidx.work.n0.e(w0VarN, "PruneWork", aVarD, new a(workDatabase));
    }
}