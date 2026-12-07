package androidx.work.impl;

import androidx.work.WorkerParameters;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkLauncher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\u0006J\u001f\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, d2 = {"Landroidx/work/impl/x0;", "", "Landroidx/work/impl/z;", "workSpecId", "", "b", "(Landroidx/work/impl/z;)V", "Landroidx/work/WorkerParameters$a;", "runtimeExtras", "c", "(Landroidx/work/impl/z;Landroidx/work/WorkerParameters$a;)V", "e", "", "reason", "d", "(Landroidx/work/impl/z;I)V", "a", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface x0 {
    default void a(@qd.l z workSpecId, int i10) {
        Intrinsics.p(workSpecId, "workSpecId");
        d(workSpecId, i10);
    }

    default void b(@qd.l z workSpecId) {
        Intrinsics.p(workSpecId, "workSpecId");
        c(workSpecId, null);
    }

    void c(@qd.l z zVar, @qd.m WorkerParameters.a aVar);

    void d(@qd.l z zVar, int i10);

    default void e(@qd.l z workSpecId) {
        Intrinsics.p(workSpecId, "workSpecId");
        d(workSpecId, androidx.work.z0.f65978p);
    }
}