package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: SnapshotFloatState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"androidx/compose/runtime/b6"}, d2 = {}, k = 4, mv = {2, 1, 0}, xi = 48)
public final class a6 {
    public static final float a(@qd.l d2 d2Var, @qd.m Object obj, @qd.l KProperty<?> kProperty) {
        return d2Var.d();
    }

    @androidx.compose.runtime.snapshots.v0
    @qd.l
    public static final b5 b(float f10) {
        return new ParcelableSnapshotMutableFloatState(f10);
    }

    public static final void c(@qd.l b5 b5Var, @qd.m Object obj, @qd.l KProperty<?> kProperty, float f10) {
        b5Var.A(f10);
    }
}