package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: SnapshotDoubleState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a*\u0010\n\u001a\u00020\u0000*\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\bH\u0086\n¢\u0006\u0004\b\n\u0010\u000b\u001a2\u0010\r\u001a\u00020\f*\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\u0001\u001a\u00020\u0000H\u0086\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"", "value", "Landroidx/compose/runtime/a5;", "b", "(D)Landroidx/compose/runtime/a5;", "Landroidx/compose/runtime/u1;", "", "thisObj", "Lkotlin/reflect/KProperty;", "property", "a", "(Landroidx/compose/runtime/u1;Ljava/lang/Object;Lkotlin/reflect/KProperty;)D", "", "c", "(Landroidx/compose/runtime/a5;Ljava/lang/Object;Lkotlin/reflect/KProperty;D)V", "runtime"}, k = 5, mv = {2, 1, 0}, xi = 48, xs = "androidx/compose/runtime/SnapshotDoubleStateKt")
final /* synthetic */ class w7 {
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