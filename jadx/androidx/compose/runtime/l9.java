package androidx.compose.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: SnapshotStateExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Landroidx/compose/runtime/l9;", "Landroidx/compose/runtime/d2;", "Landroidx/compose/runtime/d9;", "", "baseState", "<init>", "(Landroidx/compose/runtime/d9;)V", "", "toString", "()Ljava/lang/String;", "a", "Landroidx/compose/runtime/d9;", "d", "()F", "floatValue", "getValue", "()Ljava/lang/Float;", "value", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class l9 implements d2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f30856b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final d9<Float> f30857a;

    public l9(@qd.l d9<Float> d9Var) {
        this.f30857a = d9Var;
    }

    @Override // androidx.compose.runtime.d2
    public float d() {
        return ((Number) this.f30857a.getValue()).floatValue();
    }

    @qd.l
    public String toString() {
        return "UnboxedFloatState(baseState=" + this.f30857a + ")@" + hashCode();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.runtime.d2, androidx.compose.runtime.d9
    @qd.l
    public Float getValue() {
        return (Float) this.f30857a.getValue();
    }
}