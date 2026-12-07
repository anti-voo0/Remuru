package androidx.compose.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: SnapshotLongState.kt */
/* JADX INFO: loaded from: classes2.dex */
@a9
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0007\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/z3;", "Landroidx/compose/runtime/d9;", "", "getValue", "()Ljava/lang/Long;", "value", "j", "()J", "longValue", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface z3 extends d9<Long> {

    /* JADX INFO: compiled from: SnapshotLongState.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        @qd.l
        @androidx.compose.runtime.snapshots.a(preferredPropertyName = "longValue")
        @Deprecated
        public static Long a(@qd.l z3 z3Var) {
            return Long.valueOf(z3.D(z3Var));
        }
    }

    static /* synthetic */ long D(z3 z3Var) {
        return super.getValue().longValue();
    }

    long j();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.runtime.d9
    @qd.l
    @androidx.compose.runtime.snapshots.a(preferredPropertyName = "longValue")
    default Long getValue() {
        return Long.valueOf(j());
    }
}