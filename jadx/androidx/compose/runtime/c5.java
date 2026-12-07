package androidx.compose.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: SnapshotIntState.kt */
/* JADX INFO: loaded from: classes2.dex */
@a9
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\bg\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002R$\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00038W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\f\u001a\u00020\u00038&@&X¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/c5;", "Landroidx/compose/runtime/b3;", "Landroidx/compose/runtime/e5;", "", "value", "getValue", "()Ljava/lang/Integer;", "t", "(I)V", "h", "()I", "o", "intValue", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface c5 extends b3, e5<Integer> {

    /* JADX INFO: compiled from: SnapshotIntState.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        @qd.l
        @androidx.compose.runtime.snapshots.a(preferredPropertyName = "intValue")
        @Deprecated
        public static Integer a(@qd.l c5 c5Var) {
            return Integer.valueOf(c5.I(c5Var));
        }

        @androidx.compose.runtime.snapshots.a(preferredPropertyName = "intValue")
        @Deprecated
        public static void b(@qd.l c5 c5Var, int i10) {
            c5Var.o(i10);
        }
    }

    static void C(c5 c5Var, int i10) {
        c5Var.o(i10);
    }

    static /* synthetic */ int I(c5 c5Var) {
        return super.getValue().intValue();
    }

    @Override // androidx.compose.runtime.b3
    int h();

    void o(int i10);

    @Override // androidx.compose.runtime.e5
    /* bridge */ /* synthetic */ default void setValue(Integer num) {
        t(num.intValue());
    }

    @androidx.compose.runtime.snapshots.a(preferredPropertyName = "intValue")
    default void t(int i10) {
        o(i10);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.runtime.b3, androidx.compose.runtime.d9
    @qd.l
    @androidx.compose.runtime.snapshots.a(preferredPropertyName = "intValue")
    default Integer getValue() {
        return Integer.valueOf(h());
    }
}