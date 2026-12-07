package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: SnapshotFloatState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a*\u0010\n\u001a\u00020\u0000*\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\bH\u0086\n¢\u0006\u0004\b\n\u0010\u000b\u001a2\u0010\r\u001a\u00020\f*\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\u0001\u001a\u00020\u0000H\u0086\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"", "value", "Landroidx/compose/runtime/b5;", "b", "(F)Landroidx/compose/runtime/b5;", "Landroidx/compose/runtime/d2;", "", "thisObj", "Lkotlin/reflect/KProperty;", "property", "a", "(Landroidx/compose/runtime/d2;Ljava/lang/Object;Lkotlin/reflect/KProperty;)F", "", "c", "(Landroidx/compose/runtime/b5;Ljava/lang/Object;Lkotlin/reflect/KProperty;F)V", "runtime"}, k = 5, mv = {2, 1, 0}, xi = 48, xs = "androidx/compose/runtime/PrimitiveSnapshotStateKt")
final /* synthetic */ class b6 {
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