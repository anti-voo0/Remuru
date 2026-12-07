package androidx.work.impl.utils;

import androidx.work.impl.WorkDatabase;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IdGenerator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/work/impl/utils/p;", "", "Landroidx/work/impl/WorkDatabase;", "workDatabase", "<init>", "(Landroidx/work/impl/WorkDatabase;)V", "", "minInclusive", "maxInclusive", "e", "(II)I", "c", "()I", "a", "Landroidx/work/impl/WorkDatabase;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final WorkDatabase f65802a;

    public p(@qd.l WorkDatabase workDatabase) {
        Intrinsics.p(workDatabase, "workDatabase");
        this.f65802a = workDatabase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer d(p pVar) {
        return Integer.valueOf(q.d(pVar.f65802a, "next_alarm_manager_id"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer f(p pVar, int i10, int i11) {
        int iD = q.d(pVar.f65802a, "next_job_scheduler_id");
        if (i10 > iD || iD > i11) {
            q.e(pVar.f65802a, "next_job_scheduler_id", i10 + 1);
        } else {
            i10 = iD;
        }
        return Integer.valueOf(i10);
    }

    public final int c() {
        Object objH0 = this.f65802a.h0(new Callable() { // from class: androidx.work.impl.utils.n
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return p.d(this.f65794a);
            }
        });
        Intrinsics.o(objH0, "workDatabase.runInTransa…NAGER_ID_KEY) }\n        )");
        return ((Number) objH0).intValue();
    }

    public final int e(final int i10, final int i11) {
        Object objH0 = this.f65802a.h0(new Callable() { // from class: androidx.work.impl.utils.o
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return p.f(this.f65799a, i10, i11);
            }
        });
        Intrinsics.o(objH0, "workDatabase.runInTransa…d\n            }\n        )");
        return ((Number) objH0).intValue();
    }
}