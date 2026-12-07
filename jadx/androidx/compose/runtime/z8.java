package androidx.compose.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: SnapshotState.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a1\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"T", "value", "Landroidx/compose/runtime/r8;", "policy", "Landroidx/compose/runtime/snapshots/f0;", "a", "(Ljava/lang/Object;Landroidx/compose/runtime/r8;)Landroidx/compose/runtime/snapshots/f0;", "runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class z8 {
    @qd.l
    public static final <T> androidx.compose.runtime.snapshots.f0<T> a(T t10, @qd.l r8<T> r8Var) {
        return new ParcelableSnapshotMutableState(t10, r8Var);
    }
}