package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: SnapshotLongState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"androidx/compose/runtime/f8"}, d2 = {}, k = 4, mv = {2, 1, 0}, xi = 48)
public final class e8 {
    public static final long a(@qd.l z3 z3Var, @qd.m Object obj, @qd.l KProperty<?> kProperty) {
        return z3Var.j();
    }

    @androidx.compose.runtime.snapshots.v0
    @qd.l
    public static final d5 b(long j10) {
        return new ParcelableSnapshotMutableLongState(j10);
    }

    public static final void c(@qd.l d5 d5Var, @qd.m Object obj, @qd.l KProperty<?> kProperty, long j10) {
        d5Var.U(j10);
    }
}