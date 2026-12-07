package androidx.compose.runtime.snapshots;

import androidx.collection.s2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Snapshot.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0001\n\u0002\b\u0010\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0014H\u0010¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u001a\u001a\u00020\u00192\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ;\u0010\u001d\u001a\u00020\u00012\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00032\u0014\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0005H\u0010¢\u0006\u0004\b\u001f\u0010\u000eJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u0019H\u0010¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020!2\u0006\u0010 \u001a\u00020\u0019H\u0010¢\u0006\u0004\b$\u0010#R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010(R0\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00038\u0010@\u0010X\u0090\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R0\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00038\u0010@\u0010X\u0090\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010+\u001a\u0004\b0\u0010-\"\u0004\b1\u0010/R\u001a\u00106\u001a\u0002028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u00103\u001a\u0004\b4\u00105R\u0014\u00109\u001a\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b7\u00108R,\u0010?\u001a\u000602j\u0002`:2\n\u0010;\u001a\u000602j\u0002`:8V@PX\u0096\u000e¢\u0006\f\u001a\u0004\b<\u00105\"\u0004\b=\u0010>R$\u0010E\u001a\u00020@2\u0006\u0010;\u001a\u00020@8P@PX\u0090\u000e¢\u0006\f\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR4\u0010K\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010F2\u000e\u0010;\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010F8P@PX\u0090\u000e¢\u0006\f\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR$\u0010Q\u001a\u00020L2\u0006\u0010;\u001a\u00020L8P@PX\u0090\u000e¢\u0006\f\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\u0014\u0010S\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bR\u0010\u0010¨\u0006T"}, d2 = {"Landroidx/compose/runtime/snapshots/i1;", "Landroidx/compose/runtime/snapshots/e;", "parentSnapshot", "Lkotlin/Function1;", "", "", "specifiedReadObserver", "specifiedWriteObserver", "", "mergeParentObservers", "ownsParentSnapshot", "<init>", "(Landroidx/compose/runtime/snapshots/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZZ)V", "d", "()V", "s", "()Z", "Landroidx/compose/runtime/snapshots/n;", "P", "()Landroidx/compose/runtime/snapshots/n;", "Landroidx/compose/runtime/snapshots/c1;", "state", "y", "(Landroidx/compose/runtime/snapshots/c1;)V", "readObserver", "Landroidx/compose/runtime/snapshots/m;", "G", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/m;", "writeObserver", "g0", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/e;", "x", "snapshot", "", "m0", "(Landroidx/compose/runtime/snapshots/m;)Ljava/lang/Void;", "n0", "t", "Landroidx/compose/runtime/snapshots/e;", "u", "Z", "v", "w", "Lkotlin/jvm/functions/Function1;", "U", "()Lkotlin/jvm/functions/Function1;", "o0", "(Lkotlin/jvm/functions/Function1;)V", "r", "p0", "", "J", "l0", "()J", "threadId", "k0", "()Landroidx/compose/runtime/snapshots/e;", "currentSnapshot", "Landroidx/compose/runtime/snapshots/SnapshotId;", "value", "p", "E", "(J)V", "snapshotId", "Landroidx/compose/runtime/snapshots/u;", "i", "()Landroidx/compose/runtime/snapshots/u;", "D", "(Landroidx/compose/runtime/snapshots/u;)V", "invalid", "Landroidx/collection/s2;", "j", "()Landroidx/collection/s2;", "d0", "(Landroidx/collection/s2;)V", "modified", "", "q", "()I", "F", "(I)V", "writeCount", "n", "readOnly", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class i1 extends e {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f31232z = 8;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.m
    private final e f31233t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f31234u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final boolean f31235v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.m
    private Function1<Object, Unit> f31236w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.m
    private Function1<Object, Unit> f31237x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final long f31238y;

    /* JADX WARN: Illegal instructions before constructor call */
    public i1(@qd.m e eVar, @qd.m Function1<Object, Unit> function1, @qd.m Function1<Object, Unit> function12, boolean z10, boolean z11) {
        Function1 function1R;
        Function1 function1L;
        long jM = a0.m();
        u.f31321e.getClass();
        super(jM, u.f31323g, a0.S(function1, (eVar == null || (function1L = eVar.l()) == null) ? a0.k().l() : function1L, z10), a0.V(function12, (eVar == null || (function1R = eVar.r()) == null) ? a0.k().r() : function1R));
        this.f31233t = eVar;
        this.f31234u = z10;
        this.f31235v = z11;
        this.f31236w = super.l();
        this.f31237x = super.r();
        this.f31238y = androidx.compose.runtime.internal.c1.a();
    }

    private final e k0() {
        e eVar = this.f31233t;
        return eVar == null ? a0.k() : eVar;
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

    @Override // androidx.compose.runtime.snapshots.e, androidx.compose.runtime.snapshots.m
    public void F(int i10) {
        k0().F(i10);
    }

    @Override // androidx.compose.runtime.snapshots.e, androidx.compose.runtime.snapshots.m
    @qd.l
    public m G(@qd.m Function1<Object, Unit> function1) {
        Function1 function1T = a0.T(function1, this.f31236w, false, 4, null);
        return !this.f31234u ? a0.h(k0().G(null), function1T, true) : k0().G(function1T);
    }

    @Override // androidx.compose.runtime.snapshots.e
    @qd.l
    public n P() {
        return k0().P();
    }

    @Override // androidx.compose.runtime.snapshots.e
    @qd.m
    /* JADX INFO: renamed from: U */
    public Function1<Object, Unit> l() {
        return this.f31236w;
    }

    @Override // androidx.compose.runtime.snapshots.e, androidx.compose.runtime.snapshots.m
    public void d() {
        e eVar;
        C(true);
        if (!this.f31235v || (eVar = this.f31233t) == null) {
            return;
        }
        eVar.d();
    }

    @Override // androidx.compose.runtime.snapshots.e
    public void d0(@qd.m s2<c1> s2Var) {
        l0.b();
        throw null;
    }

    @Override // androidx.compose.runtime.snapshots.e
    @qd.l
    public e g0(@qd.m Function1<Object, Unit> function1, @qd.m Function1<Object, Unit> function12) {
        Function1 function1T = a0.T(function1, this.f31236w, false, 4, null);
        Function1 function1V = a0.V(function12, this.f31237x);
        return !this.f31234u ? new i1(k0().g0(null, function1V), function1T, function1V, false, true) : k0().g0(function1T, function1V);
    }

    @Override // androidx.compose.runtime.snapshots.m
    @qd.l
    public u i() {
        return k0().i();
    }

    @Override // androidx.compose.runtime.snapshots.e, androidx.compose.runtime.snapshots.m
    @qd.m
    public s2<c1> j() {
        return k0().j();
    }

    @Override // androidx.compose.runtime.snapshots.e, androidx.compose.runtime.snapshots.m
    public Function1 l() {
        return this.f31236w;
    }

    public final long l0() {
        return this.f31238y;
    }

    @qd.l
    public Void m0(@qd.l m mVar) {
        l0.b();
        throw null;
    }

    @Override // androidx.compose.runtime.snapshots.e, androidx.compose.runtime.snapshots.m
    public boolean n() {
        return k0().n();
    }

    @qd.l
    public Void n0(@qd.l m mVar) {
        l0.b();
        throw null;
    }

    public void o0(@qd.m Function1<Object, Unit> function1) {
        this.f31236w = function1;
    }

    @Override // androidx.compose.runtime.snapshots.m
    public long p() {
        return k0().p();
    }

    public void p0(@qd.m Function1<Object, Unit> function1) {
        this.f31237x = function1;
    }

    @Override // androidx.compose.runtime.snapshots.e, androidx.compose.runtime.snapshots.m
    public int q() {
        return k0().q();
    }

    @Override // androidx.compose.runtime.snapshots.e, androidx.compose.runtime.snapshots.m
    @qd.m
    public Function1<Object, Unit> r() {
        return this.f31237x;
    }

    @Override // androidx.compose.runtime.snapshots.e, androidx.compose.runtime.snapshots.m
    public boolean s() {
        return k0().s();
    }

    @Override // androidx.compose.runtime.snapshots.e, androidx.compose.runtime.snapshots.m
    public void v(m mVar) {
        l0.b();
        throw null;
    }

    @Override // androidx.compose.runtime.snapshots.e, androidx.compose.runtime.snapshots.m
    public void w(m mVar) {
        l0.b();
        throw null;
    }

    @Override // androidx.compose.runtime.snapshots.e, androidx.compose.runtime.snapshots.m
    public void x() {
        k0().x();
    }

    @Override // androidx.compose.runtime.snapshots.e, androidx.compose.runtime.snapshots.m
    public void y(@qd.l c1 c1Var) {
        k0().y(c1Var);
    }
}