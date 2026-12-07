package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: SnapshotDoubleState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"androidx/compose/runtime/w7"}, d2 = {}, k = 4, mv = {2, 1, 0}, xi = 48)
public final class v7 {
    public static final double a(@qd.l u1 u1Var, @qd.m Object obj, @qd.l KProperty<?> kProperty) {
        return u1Var.q0();
    }

    @androidx.compose.runtime.snapshots.v0
    @qd.l
    public static final a5 b(double d10) {
        return new ParcelableSnapshotMutableDoubleState(d10);
    }

    public static final void c(@qd.l a5 a5Var, @qd.m Object obj, @qd.l KProperty<?> kProperty, double d10) {
        a5Var.J(d10);
    }
}