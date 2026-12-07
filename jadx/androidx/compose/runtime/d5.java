package androidx.compose.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: SnapshotLongState.kt */
/* JADX INFO: loaded from: classes2.dex */
@a9
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\n\bg\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002R$\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00038W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\f\u001a\u00020\u00038&@&X¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/d5;", "Landroidx/compose/runtime/z3;", "Landroidx/compose/runtime/e5;", "", "value", "getValue", "()Ljava/lang/Long;", "s", "(J)V", "j", "()J", "U", "longValue", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface d5 extends z3, e5<Long> {

    /* JADX INFO: compiled from: SnapshotLongState.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        @qd.l
        @androidx.compose.runtime.snapshots.a(preferredPropertyName = "longValue")
        @Deprecated
        public static Long a(@qd.l d5 d5Var) {
            return Long.valueOf(d5.q(d5Var));
        }

        @androidx.compose.runtime.snapshots.a(preferredPropertyName = "longValue")
        @Deprecated
        public static void b(@qd.l d5 d5Var, long j10) {
            d5Var.U(j10);
        }
    }

    static void O(d5 d5Var, long j10) {
        d5Var.U(j10);
    }

    static /* synthetic */ long q(d5 d5Var) {
        return super.getValue().longValue();
    }

    void U(long j10);

    @Override // androidx.compose.runtime.z3
    long j();

    @androidx.compose.runtime.snapshots.a(preferredPropertyName = "longValue")
    default void s(long j10) {
        U(j10);
    }

    @Override // androidx.compose.runtime.e5
    /* bridge */ /* synthetic */ default void setValue(Long l10) {
        s(l10.longValue());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.runtime.z3, androidx.compose.runtime.d9
    @qd.l
    @androidx.compose.runtime.snapshots.a(preferredPropertyName = "longValue")
    default Long getValue() {
        return Long.valueOf(j());
    }
}