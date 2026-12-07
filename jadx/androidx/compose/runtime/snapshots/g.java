package androidx.compose.runtime.snapshots;

import androidx.collection.s2;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Snapshot.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B9\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0001¢\u0006\u0004\b\f\u0010\rJ%\u0010\u000e\u001a\u00020\u00002\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0010¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0011J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0010¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u0001H\u0010¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u0001H\u0010¢\u0006\u0004\b\u001e\u0010\u001dR(\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00078\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u000b\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010\u0014R\u0014\u0010*\u001a\u00020\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010&R\u001c\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010+8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-R\"\u00100\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00078PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b/\u0010\"¨\u00061"}, d2 = {"Landroidx/compose/runtime/snapshots/g;", "Landroidx/compose/runtime/snapshots/m;", "", "Landroidx/compose/runtime/snapshots/SnapshotId;", "snapshotId", "Landroidx/compose/runtime/snapshots/u;", "invalid", "Lkotlin/Function1;", "", "", "readObserver", "parent", "<init>", "(JLandroidx/compose/runtime/snapshots/u;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/snapshots/m;)V", "R", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/g;", "x", "()V", "", "s", "()Z", "d", "Landroidx/compose/runtime/snapshots/c1;", "state", "", "Q", "(Landroidx/compose/runtime/snapshots/c1;)Ljava/lang/Void;", "snapshot", "P", "(Landroidx/compose/runtime/snapshots/m;)Ljava/lang/Void;", "O", "h", "Lkotlin/jvm/functions/Function1;", "N", "()Lkotlin/jvm/functions/Function1;", "i", "Landroidx/compose/runtime/snapshots/m;", "M", "()Landroidx/compose/runtime/snapshots/m;", "n", "readOnly", "o", "root", "Landroidx/collection/s2;", "j", "()Landroidx/collection/s2;", "modified", "r", "writeObserver", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/NestedReadonlySnapshot\n+ 2 SnapshotObserver.kt\nandroidx/compose/runtime/snapshots/tooling/SnapshotObserverKt\n*L\n1#1,2541:1\n166#2,14:2542\n*S KotlinDebug\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/NestedReadonlySnapshot\n*L\n1481#1:2542,14\n*E\n"})
public final class g extends m {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f31212j = 8;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private final Function1<Object, Unit> f31213h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final m f31214i;

    public g(long j10, @qd.l u uVar, @qd.m Function1<Object, Unit> function1, @qd.l m mVar) {
        super(j10, uVar, (DefaultConstructorMarker) null);
        this.f31213h = function1;
        this.f31214i = mVar;
        mVar.v(this);
    }

    @qd.l
    public final m M() {
        return this.f31214i;
    }

    @qd.m
    public Function1<Object, Unit> N() {
        return this.f31213h;
    }

    @qd.l
    public Void O(@qd.l m mVar) {
        l0.b();
        throw null;
    }

    @qd.l
    public Void P(@qd.l m mVar) {
        l0.b();
        throw null;
    }

    @qd.l
    public Void Q(@qd.l c1 c1Var) {
        a0.v();
        throw null;
    }

    @Override // androidx.compose.runtime.snapshots.m
    @qd.l
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public g G(@qd.m Function1<Object, Unit> function1) {
        Map<n0.b, n0.a> mapF;
        androidx.compose.runtime.external.kotlinx.collections.immutable.g gVar = n0.e.f112294a;
        if (gVar != null) {
            Pair<n0.a, Map<n0.b, n0.a>> pairI = n0.e.i(gVar, this, true, function1, null);
            Function1<Object, Unit> function1A = pairI.e().a();
            mapF = pairI.f();
            function1 = function1A;
        } else {
            mapF = null;
        }
        g gVar2 = new g(p(), i(), a0.T(function1, this.f31213h, false, 4, null), this.f31214i);
        if (gVar != null) {
            n0.e.e(gVar, this, gVar2, mapF);
        }
        return gVar2;
    }

    @Override // androidx.compose.runtime.snapshots.m
    public void d() {
        if (f()) {
            return;
        }
        if (p() != this.f31214i.p()) {
            b();
        }
        this.f31214i.w(this);
        super.d();
        n0.e.g(this);
    }

    @Override // androidx.compose.runtime.snapshots.m
    @qd.m
    public s2<c1> j() {
        return null;
    }

    @Override // androidx.compose.runtime.snapshots.m
    public Function1 l() {
        return this.f31213h;
    }

    @Override // androidx.compose.runtime.snapshots.m
    public boolean n() {
        return true;
    }

    @Override // androidx.compose.runtime.snapshots.m
    @qd.l
    public m o() {
        return this.f31214i.o();
    }

    @Override // androidx.compose.runtime.snapshots.m
    @qd.m
    public Function1<Object, Unit> r() {
        return null;
    }

    @Override // androidx.compose.runtime.snapshots.m
    public boolean s() {
        return false;
    }

    @Override // androidx.compose.runtime.snapshots.m
    public void v(m mVar) {
        l0.b();
        throw null;
    }

    @Override // androidx.compose.runtime.snapshots.m
    public void w(m mVar) {
        l0.b();
        throw null;
    }

    @Override // androidx.compose.runtime.snapshots.m
    public void x() {
    }

    @Override // androidx.compose.runtime.snapshots.m
    public void y(c1 c1Var) {
        a0.v();
        throw null;
    }
}