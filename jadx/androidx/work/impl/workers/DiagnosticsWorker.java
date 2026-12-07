package androidx.work.impl.workers;

import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.c0;
import androidx.work.d0;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.c1;
import androidx.work.impl.model.f0;
import androidx.work.impl.model.m;
import androidx.work.impl.model.r;
import androidx.work.impl.model.x;
import androidx.work.impl.model.y;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: DiagnosticsWorker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/work/impl/workers/DiagnosticsWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "parameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/c0$a;", "w", "()Landroidx/work/c0$a;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DiagnosticsWorker extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticsWorker(@l Context context, @l WorkerParameters parameters) {
        super(context, parameters);
        Intrinsics.p(context, "context");
        Intrinsics.p(parameters, "parameters");
    }

    @Override // androidx.work.Worker
    @l
    public c0.a w() {
        c1 c1VarO = c1.O(b());
        Intrinsics.o(c1VarO, "getInstance(applicationContext)");
        WorkDatabase workDatabaseU = c1VarO.U();
        Intrinsics.o(workDatabaseU, "workManager.workDatabase");
        y yVarY0 = workDatabaseU.y0();
        r rVarW0 = workDatabaseU.w0();
        f0 f0VarZ0 = workDatabaseU.z0();
        m mVarV0 = workDatabaseU.v0();
        List<x> listD = yVarY0.D(c1VarO.o().a().currentTimeMillis() - TimeUnit.DAYS.toMillis(1L));
        List<x> listO = yVarY0.O();
        List<x> listO2 = yVarY0.o(200);
        if (!listD.isEmpty()) {
            d0 d0VarE = d0.e();
            String unused = b.f65900a;
            d0VarE.getClass();
            d0 d0VarE2 = d0.e();
            String unused2 = b.f65900a;
            b.d(rVarW0, f0VarZ0, mVarV0, listD);
            d0VarE2.getClass();
        }
        if (!listO.isEmpty()) {
            d0 d0VarE3 = d0.e();
            String unused3 = b.f65900a;
            d0VarE3.getClass();
            d0 d0VarE4 = d0.e();
            String unused4 = b.f65900a;
            b.d(rVarW0, f0VarZ0, mVarV0, listO);
            d0VarE4.getClass();
        }
        if (!listO2.isEmpty()) {
            d0 d0VarE5 = d0.e();
            String unused5 = b.f65900a;
            d0VarE5.getClass();
            d0 d0VarE6 = d0.e();
            String unused6 = b.f65900a;
            b.d(rVarW0, f0VarZ0, mVarV0, listO2);
            d0VarE6.getClass();
        }
        return new c0.a.c();
    }
}