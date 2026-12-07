package androidx.compose.runtime.snapshots;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SnapshotStateList.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u000b\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B#\b\u0000\u0012\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0010\u001a\u00020\u00022\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u001f\u001a\u00020\u00188\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\"\u001a\u00020\u00188\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u001a\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001e¨\u0006#"}, d2 = {"Landroidx/compose/runtime/snapshots/x0;", "T", "Landroidx/compose/runtime/snapshots/e1;", "", "Landroidx/compose/runtime/snapshots/SnapshotId;", "snapshotId", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;", "list", "<init>", "(JLandroidx/compose/runtime/external/kotlinx/collections/immutable/g;)V", "value", "", "b", "(Landroidx/compose/runtime/snapshots/e1;)V", "c", "()Landroidx/compose/runtime/snapshots/e1;", "f", "(J)Landroidx/compose/runtime/snapshots/e1;", "d", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;", "k", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;", "n", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/g;)V", "", "e", "I", "l", "()I", "o", "(I)V", "modification", "m", "p", "structuralChange", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSnapshotStateList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotStateList.kt\nandroidx/compose/runtime/snapshots/StateListStateRecord\n+ 2 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n*L\n1#1,511:1\n33#2:512\n*S KotlinDebug\n*F\n+ 1 SnapshotStateList.kt\nandroidx/compose/runtime/snapshots/StateListStateRecord\n*L\n244#1:512\n*E\n"})
public final class x0<T> extends e1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f31346g = 8;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private androidx.compose.runtime.external.kotlinx.collections.immutable.g<? extends T> f31347d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f31348e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f31349f;

    public x0(long j10, @qd.l androidx.compose.runtime.external.kotlinx.collections.immutable.g<? extends T> gVar) {
        super(j10);
        this.f31347d = gVar;
    }

    @Override // androidx.compose.runtime.snapshots.e1
    public void b(@qd.l e1 e1Var) {
        synchronized (j0.f31242a) {
            Intrinsics.n(e1Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.StateListStateRecord>");
            this.f31347d = ((x0) e1Var).f31347d;
            this.f31348e = ((x0) e1Var).f31348e;
            this.f31349f = ((x0) e1Var).f31349f;
            Unit unit = Unit.f107790a;
        }
    }

    @Override // androidx.compose.runtime.snapshots.e1
    @qd.l
    public e1 c() {
        return f(a0.L().p());
    }

    @Override // androidx.compose.runtime.snapshots.e1
    @qd.l
    public e1 f(long j10) {
        return new x0(j10, this.f31347d);
    }

    @qd.l
    public final androidx.compose.runtime.external.kotlinx.collections.immutable.g<T> k() {
        return this.f31347d;
    }

    public final int l() {
        return this.f31348e;
    }

    public final int m() {
        return this.f31349f;
    }

    public final void n(@qd.l androidx.compose.runtime.external.kotlinx.collections.immutable.g<? extends T> gVar) {
        this.f31347d = gVar;
    }

    public final void o(int i10) {
        this.f31348e = i10;
    }

    public final void p(int i10) {
        this.f31349f = i10;
    }
}