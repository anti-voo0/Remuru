package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: SnapshotIntState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"androidx/compose/runtime/c8"}, d2 = {}, k = 4, mv = {2, 1, 0}, xi = 48)
public final class b8 {
    public static final int a(@qd.l b3 b3Var, @qd.m Object obj, @qd.l KProperty<?> kProperty) {
        return b3Var.h();
    }

    @androidx.compose.runtime.snapshots.v0
    @qd.l
    public static final c5 b(int i10) {
        return new ParcelableSnapshotMutableIntState(i10);
    }

    public static final void c(@qd.l c5 c5Var, @qd.m Object obj, @qd.l KProperty<?> kProperty, int i10) {
        c5Var.o(i10);
    }
}