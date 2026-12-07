package androidx.compose.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: SnapshotDoubleState.kt */
/* JADX INFO: loaded from: classes2.dex */
@a9
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\n\bg\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002R$\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00038W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\f\u001a\u00020\u00038&@&X¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/a5;", "Landroidx/compose/runtime/u1;", "Landroidx/compose/runtime/e5;", "", "value", "getValue", "()Ljava/lang/Double;", "v", "(D)V", "q0", "()D", "J", "doubleValue", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface a5 extends u1, e5<Double> {

    /* JADX INFO: compiled from: SnapshotDoubleState.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        @qd.l
        @androidx.compose.runtime.snapshots.a(preferredPropertyName = "doubleValue")
        @Deprecated
        public static Double a(@qd.l a5 a5Var) {
            return Double.valueOf(a5.B(a5Var));
        }

        @androidx.compose.runtime.snapshots.a(preferredPropertyName = "doubleValue")
        @Deprecated
        public static void b(@qd.l a5 a5Var, double d10) {
            a5Var.J(d10);
        }
    }

    static /* synthetic */ double B(a5 a5Var) {
        return super.getValue().doubleValue();
    }

    static void m(a5 a5Var, double d10) {
        a5Var.J(d10);
    }

    void J(double d10);

    @Override // androidx.compose.runtime.u1
    double q0();

    @Override // androidx.compose.runtime.e5
    /* bridge */ /* synthetic */ default void setValue(Double d10) {
        v(d10.doubleValue());
    }

    @androidx.compose.runtime.snapshots.a(preferredPropertyName = "doubleValue")
    default void v(double d10) {
        J(d10);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.runtime.u1, androidx.compose.runtime.d9
    @qd.l
    @androidx.compose.runtime.snapshots.a(preferredPropertyName = "doubleValue")
    default Double getValue() {
        return Double.valueOf(q0());
    }
}