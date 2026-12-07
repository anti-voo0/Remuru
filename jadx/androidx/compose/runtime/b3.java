package androidx.compose.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: SnapshotIntState.kt */
/* JADX INFO: loaded from: classes2.dex */
@a9
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/b3;", "Landroidx/compose/runtime/d9;", "", "getValue", "()Ljava/lang/Integer;", "value", "h", "()I", "intValue", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface b3 extends d9<Integer> {

    /* JADX INFO: compiled from: SnapshotIntState.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        @qd.l
        @androidx.compose.runtime.snapshots.a(preferredPropertyName = "intValue")
        @Deprecated
        public static Integer a(@qd.l b3 b3Var) {
            return Integer.valueOf(b3.H(b3Var));
        }
    }

    static /* synthetic */ int H(b3 b3Var) {
        return super.getValue().intValue();
    }

    int h();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.runtime.d9
    @qd.l
    @androidx.compose.runtime.snapshots.a(preferredPropertyName = "intValue")
    default Integer getValue() {
        return Integer.valueOf(h());
    }
}