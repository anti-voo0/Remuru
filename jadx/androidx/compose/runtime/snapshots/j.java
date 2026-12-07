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
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B3\b\u0000\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0010\u001a\u00020\u00012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\tH\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0001H\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0001H\u0010¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u0019H\u0010¢\u0006\u0004\b\u001b\u0010\u001cR(\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00078\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u000fR\u0014\u0010)\u001a\u00020\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\"\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00078PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b*\u0010 R4\u00102\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010,2\u000e\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010,8P@PX\u0090\u000e¢\u0006\f\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u00063"}, d2 = {"Landroidx/compose/runtime/snapshots/j;", "Landroidx/compose/runtime/snapshots/m;", "", "Landroidx/compose/runtime/snapshots/SnapshotId;", "snapshotId", "Landroidx/compose/runtime/snapshots/u;", "invalid", "Lkotlin/Function1;", "", "", "readObserver", "<init>", "(JLandroidx/compose/runtime/snapshots/u;Lkotlin/jvm/functions/Function1;)V", "", "s", "()Z", "G", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/m;", "x", "()V", "d", "snapshot", "v", "(Landroidx/compose/runtime/snapshots/m;)V", "w", "Landroidx/compose/runtime/snapshots/c1;", "state", "y", "(Landroidx/compose/runtime/snapshots/c1;)V", "h", "Lkotlin/jvm/functions/Function1;", "M", "()Lkotlin/jvm/functions/Function1;", "", "i", "I", "snapshots", "n", "readOnly", "o", "()Landroidx/compose/runtime/snapshots/m;", "root", "r", "writeObserver", "Landroidx/collection/s2;", "value", "j", "()Landroidx/collection/s2;", "N", "(Landroidx/collection/s2;)V", "modified", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/ReadonlySnapshot\n+ 2 SnapshotObserver.kt\nandroidx/compose/runtime/snapshots/tooling/SnapshotObserverKt\n*L\n1#1,2541:1\n166#2,14:2542\n*S KotlinDebug\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/ReadonlySnapshot\n*L\n1420#1:2542,14\n*E\n"})
public final class j extends m {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f31239j = 8;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private final Function1<Object, Unit> f31240h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f31241i;

    public j(long j10, @qd.l u uVar, @qd.m Function1<Object, Unit> function1) {
        super(j10, uVar, (DefaultConstructorMarker) null);
        this.f31240h = function1;
        this.f31241i = 1;
    }

    @Override // androidx.compose.runtime.snapshots.m
    @qd.l
    public m G(@qd.m Function1<Object, Unit> function1) {
        Map<n0.b, n0.a> mapF;
        a0.C(this);
        androidx.compose.runtime.external.kotlinx.collections.immutable.g gVar = n0.e.f112294a;
        if (gVar != null) {
            Pair<n0.a, Map<n0.b, n0.a>> pairI = n0.e.i(gVar, this, true, function1, null);
            Function1<Object, Unit> function1A = pairI.e().a();
            mapF = pairI.f();
            function1 = function1A;
        } else {
            mapF = null;
        }
        g gVar2 = new g(p(), i(), a0.T(function1, this.f31240h, false, 4, null), this);
        if (gVar != null) {
            n0.e.e(gVar, this, gVar2, mapF);
        }
        return gVar2;
    }

    @qd.m
    public Function1<Object, Unit> M() {
        return this.f31240h;
    }

    public void N(@qd.m s2<c1> s2Var) {
        l0.b();
        throw null;
    }

    @Override // androidx.compose.runtime.snapshots.m
    public void d() {
        if (f()) {
            return;
        }
        w(this);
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
        return this.f31240h;
    }

    @Override // androidx.compose.runtime.snapshots.m
    public boolean n() {
        return true;
    }

    @Override // androidx.compose.runtime.snapshots.m
    @qd.l
    public m o() {
        return this;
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
    public void v(@qd.l m mVar) {
        this.f31241i++;
    }

    @Override // androidx.compose.runtime.snapshots.m
    public void w(@qd.l m mVar) {
        int i10 = this.f31241i - 1;
        this.f31241i = i10;
        if (i10 == 0) {
            b();
        }
    }

    @Override // androidx.compose.runtime.snapshots.m
    public void x() {
    }

    @Override // androidx.compose.runtime.snapshots.m
    public void y(@qd.l c1 c1Var) {
        a0.v();
        throw null;
    }
}