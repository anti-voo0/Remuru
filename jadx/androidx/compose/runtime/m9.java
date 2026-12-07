package androidx.compose.runtime;

import kotlin.Metadata;

/* JADX INFO: compiled from: SnapshotStateExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Landroidx/compose/runtime/m9;", "Landroidx/compose/runtime/b3;", "Landroidx/compose/runtime/d9;", "", "baseState", "<init>", "(Landroidx/compose/runtime/d9;)V", "", "toString", "()Ljava/lang/String;", "a", "Landroidx/compose/runtime/d9;", "h", "()I", "intValue", "getValue", "()Ljava/lang/Integer;", "value", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class m9 implements b3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f30928b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final d9<Integer> f30929a;

    public m9(@qd.l d9<Integer> d9Var) {
        this.f30929a = d9Var;
    }

    @Override // androidx.compose.runtime.b3
    public int h() {
        return ((Number) this.f30929a.getValue()).intValue();
    }

    @qd.l
    public String toString() {
        return "UnboxedIntState(baseState=" + this.f30929a + ")@" + hashCode();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.runtime.b3, androidx.compose.runtime.d9
    @qd.l
    public Integer getValue() {
        return (Integer) this.f30929a.getValue();
    }
}