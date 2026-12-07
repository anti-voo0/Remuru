package androidx.compose.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: SnapshotFloatState.kt */
/* JADX INFO: loaded from: classes2.dex */
@a9
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\n\bg\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002R$\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00038W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\f\u001a\u00020\u00038&@&X¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/b5;", "Landroidx/compose/runtime/d2;", "Landroidx/compose/runtime/e5;", "", "value", "getValue", "()Ljava/lang/Float;", "u", "(F)V", "d", "()F", "A", "floatValue", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface b5 extends d2, e5<Float> {

    /* JADX INFO: compiled from: SnapshotFloatState.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        @qd.l
        @androidx.compose.runtime.snapshots.a(preferredPropertyName = "floatValue")
        @Deprecated
        public static Float a(@qd.l b5 b5Var) {
            return Float.valueOf(b5.P(b5Var));
        }

        @androidx.compose.runtime.snapshots.a(preferredPropertyName = "floatValue")
        @Deprecated
        public static void b(@qd.l b5 b5Var, float f10) {
            b5Var.A(f10);
        }
    }

    static void K(b5 b5Var, float f10) {
        b5Var.A(f10);
    }

    static /* synthetic */ float P(b5 b5Var) {
        return super.getValue().floatValue();
    }

    void A(float f10);

    @Override // androidx.compose.runtime.d2
    float d();

    @Override // androidx.compose.runtime.e5
    /* bridge */ /* synthetic */ default void setValue(Float f10) {
        u(f10.floatValue());
    }

    @androidx.compose.runtime.snapshots.a(preferredPropertyName = "floatValue")
    default void u(float f10) {
        A(f10);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.runtime.d2, androidx.compose.runtime.d9
    @qd.l
    @androidx.compose.runtime.snapshots.a(preferredPropertyName = "floatValue")
    default Float getValue() {
        return Float.valueOf(d());
    }
}