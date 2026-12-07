package androidx.compose.runtime.snapshots;

import androidx.collection.s2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Snapshot.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0001\n\u0002\b\u0011\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0010¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0015\u001a\u00020\u00012\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0005H\u0010¢\u0006\u0004\b\u0017\u0010\rJ\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0001H\u0010¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0001H\u0010¢\u0006\u0004\b\u001c\u0010\u001bR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010 R0\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00038\u0010@\u0010X\u0090\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R(\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00038\u0010X\u0090\u0004¢\u0006\f\n\u0004\b(\u0010#\u001a\u0004\b)\u0010%R\u001a\u00100\u001a\u00020+8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001a\u00104\u001a\u00020\u00018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b1\u0010\u001e\u001a\u0004\b2\u00103R\u0014\u00106\u001a\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b5\u00103R,\u0010<\u001a\u00060+j\u0002`72\n\u00108\u001a\u00060+j\u0002`78V@PX\u0096\u000e¢\u0006\f\u001a\u0004\b9\u0010/\"\u0004\b:\u0010;R$\u0010A\u001a\u00020=2\u0006\u00108\u001a\u00020=8P@PX\u0090\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010>\"\u0004\b?\u0010@R4\u0010F\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010B2\u000e\u00108\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010B8P@PX\u0090\u000e¢\u0006\f\u001a\u0004\b!\u0010C\"\u0004\bD\u0010ER\u0014\u0010G\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u0010\u000f¨\u0006H"}, d2 = {"Landroidx/compose/runtime/snapshots/j1;", "Landroidx/compose/runtime/snapshots/m;", "parentSnapshot", "Lkotlin/Function1;", "", "", "specifiedReadObserver", "", "mergeParentObservers", "ownsParentSnapshot", "<init>", "(Landroidx/compose/runtime/snapshots/m;Lkotlin/jvm/functions/Function1;ZZ)V", "d", "()V", "s", "()Z", "Landroidx/compose/runtime/snapshots/c1;", "state", "y", "(Landroidx/compose/runtime/snapshots/c1;)V", "readObserver", "G", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/m;", "x", "snapshot", "", "P", "(Landroidx/compose/runtime/snapshots/m;)Ljava/lang/Void;", "Q", "h", "Landroidx/compose/runtime/snapshots/m;", "i", "Z", "j", "k", "Lkotlin/jvm/functions/Function1;", "N", "()Lkotlin/jvm/functions/Function1;", "S", "(Lkotlin/jvm/functions/Function1;)V", "l", "r", "writeObserver", "", "m", "J", "O", "()J", "threadId", "n", "o", "()Landroidx/compose/runtime/snapshots/m;", "root", "M", "currentSnapshot", "Landroidx/compose/runtime/snapshots/SnapshotId;", "value", "p", "E", "(J)V", "snapshotId", "Landroidx/compose/runtime/snapshots/u;", "()Landroidx/compose/runtime/snapshots/u;", "D", "(Landroidx/compose/runtime/snapshots/u;)V", "invalid", "Landroidx/collection/s2;", "()Landroidx/collection/s2;", "R", "(Landroidx/collection/s2;)V", "modified", "readOnly", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class j1 extends m {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f31243o = 8;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private final m f31244h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f31245i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f31246j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.m
    private Function1<Object, Unit> f31247k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.m
    private final Function1<Object, Unit> f31248l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final long f31249m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private final m f31250n;

    /* JADX WARN: Illegal instructions before constructor call */
    public j1(@qd.m m mVar, @qd.m Function1<Object, Unit> function1, boolean z10, boolean z11) {
        Function1 function1L;
        long jM = a0.m();
        u.f31321e.getClass();
        super(jM, u.f31323g, (DefaultConstructorMarker) null);
        this.f31244h = mVar;
        this.f31245i = z10;
        this.f31246j = z11;
        this.f31247k = a0.S(function1, (mVar == null || (function1L = mVar.l()) == null) ? a0.k().l() : function1L, z10);
        this.f31249m = androidx.compose.runtime.internal.c1.a();
        this.f31250n = this;
    }

    private final m M() {
        m mVar = this.f31244h;
        return mVar == null ? a0.k() : mVar;
    }

    @Override // androidx.compose.runtime.snapshots.m
    public void D(@qd.l u uVar) {
        l0.b();
        throw null;
    }

    @Override // androidx.compose.runtime.snapshots.m
    public void E(long j10) {
        l0.b();
        throw null;
    }

    @Override // androidx.compose.runtime.snapshots.m
    @qd.l
    public m G(@qd.m Function1<Object, Unit> function1) {
        Function1<Object, Unit> function1T = a0.T(function1, this.f31247k, false, 4, null);
        return !this.f31245i ? a0.h(M().G(null), function1T, true) : M().G(function1T);
    }

    @qd.m
    public Function1<Object, Unit> N() {
        return this.f31247k;
    }

    public final long O() {
        return this.f31249m;
    }

    @qd.l
    public Void P(@qd.l m mVar) {
        l0.b();
        throw null;
    }

    @qd.l
    public Void Q(@qd.l m mVar) {
        l0.b();
        throw null;
    }

    public void R(@qd.m s2<c1> s2Var) {
        l0.b();
        throw null;
    }

    public void S(@qd.m Function1<Object, Unit> function1) {
        this.f31247k = function1;
    }

    @Override // androidx.compose.runtime.snapshots.m
    public void d() {
        m mVar;
        C(true);
        if (!this.f31246j || (mVar = this.f31244h) == null) {
            return;
        }
        mVar.d();
    }

    @Override // androidx.compose.runtime.snapshots.m
    @qd.l
    public u i() {
        return M().i();
    }

    @Override // androidx.compose.runtime.snapshots.m
    @qd.m
    public s2<c1> j() {
        return M().j();
    }

    @Override // androidx.compose.runtime.snapshots.m
    public Function1 l() {
        return this.f31247k;
    }

    @Override // androidx.compose.runtime.snapshots.m
    public boolean n() {
        return M().n();
    }

    @Override // androidx.compose.runtime.snapshots.m
    @qd.l
    public m o() {
        return this.f31250n;
    }

    @Override // androidx.compose.runtime.snapshots.m
    public long p() {
        return M().p();
    }

    @Override // androidx.compose.runtime.snapshots.m
    @qd.m
    public Function1<Object, Unit> r() {
        return this.f31248l;
    }

    @Override // androidx.compose.runtime.snapshots.m
    public boolean s() {
        return M().s();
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
        M().x();
    }

    @Override // androidx.compose.runtime.snapshots.m
    public void y(@qd.l c1 c1Var) {
        M().y(c1Var);
    }
}