package androidx.compose.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: SnapshotStateExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0000H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\u000b\u001a\u00020\n*\b\u0012\u0004\u0012\u00020\t0\u0000H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u0019\u0010\u000f\u001a\u00020\u000e*\b\u0012\u0004\u0012\u00020\r0\u0000H\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/compose/runtime/d9;", "", "Landroidx/compose/runtime/b3;", "c", "(Landroidx/compose/runtime/d9;)Landroidx/compose/runtime/b3;", "", "Landroidx/compose/runtime/z3;", "d", "(Landroidx/compose/runtime/d9;)Landroidx/compose/runtime/z3;", "", "Landroidx/compose/runtime/d2;", "b", "(Landroidx/compose/runtime/d9;)Landroidx/compose/runtime/d2;", "", "Landroidx/compose/runtime/u1;", "a", "(Landroidx/compose/runtime/d9;)Landroidx/compose/runtime/u1;", "runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class s8 {
    @a9
    @qd.l
    public static final u1 a(@qd.l d9<Double> d9Var) {
        return d9Var instanceof u1 ? (u1) d9Var : new k9(d9Var);
    }

    @a9
    @qd.l
    public static final d2 b(@qd.l d9<Float> d9Var) {
        return d9Var instanceof d2 ? (d2) d9Var : new l9(d9Var);
    }

    @a9
    @qd.l
    public static final b3 c(@qd.l d9<Integer> d9Var) {
        return d9Var instanceof b3 ? (b3) d9Var : new m9(d9Var);
    }

    @a9
    @qd.l
    public static final z3 d(@qd.l d9<Long> d9Var) {
        return d9Var instanceof z3 ? (z3) d9Var : new n9(d9Var);
    }
}