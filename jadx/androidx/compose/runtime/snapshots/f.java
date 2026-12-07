package androidx.compose.runtime.snapshots;

import androidx.collection.s2;
import androidx.compose.runtime.snapshots.n;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Snapshot.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001BO\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007\u0012\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007\u0012\u0006\u0010\f\u001a\u00020\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\f\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Landroidx/compose/runtime/snapshots/f;", "Landroidx/compose/runtime/snapshots/e;", "", "Landroidx/compose/runtime/snapshots/SnapshotId;", "snapshotId", "Landroidx/compose/runtime/snapshots/u;", "invalid", "Lkotlin/Function1;", "", "", "readObserver", "writeObserver", "parent", "<init>", "(JLandroidx/compose/runtime/snapshots/u;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/snapshots/e;)V", "k0", "()V", "d", "Landroidx/compose/runtime/snapshots/n;", "P", "()Landroidx/compose/runtime/snapshots/n;", "t", "Landroidx/compose/runtime/snapshots/e;", "l0", "()Landroidx/compose/runtime/snapshots/e;", "", "u", "Z", "deactivated", "Landroidx/compose/runtime/snapshots/m;", "o", "()Landroidx/compose/runtime/snapshots/m;", "root", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/NestedMutableSnapshot\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 3 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 SnapshotId.jvmAndAndroid.kt\nandroidx/compose/runtime/snapshots/SnapshotId_jvmKt\n*L\n1#1,2541:1\n1941#2:2542\n33#3:2543\n1#4:2544\n32#5:2545\n*S KotlinDebug\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/NestedMutableSnapshot\n*L\n1637#1:2542\n1637#1:2543\n1655#1:2545\n*E\n"})
public final class f extends e {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f31203v = 8;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private final e f31204t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f31205u;

    public f(long j10, @qd.l u uVar, @qd.m Function1<Object, Unit> function1, @qd.m Function1<Object, Unit> function12, @qd.l e eVar) {
        super(j10, uVar, function1, function12);
        this.f31204t = eVar;
        eVar.v(this);
    }

    private final void k0() {
        if (this.f31205u) {
            return;
        }
        this.f31205u = true;
        this.f31204t.w(this);
    }

    @Override // androidx.compose.runtime.snapshots.e
    @qd.l
    public n P() throws Throwable {
        f fVar;
        if (this.f31204t.Q() || this.f31204t.f()) {
            return new n.a(this);
        }
        s2<c1> s2VarJ = j();
        long jP = p();
        Map<e1, ? extends e1> mapR = s2VarJ != null ? a0.r(this.f31204t.p(), this, this.f31204t.i()) : null;
        synchronized (a0.O()) {
            try {
                a0.C(this);
            } catch (Throwable th) {
                th = th;
            }
            try {
                if (s2VarJ == null || s2VarJ.f6035d == 0) {
                    fVar = this;
                    b();
                    Unit unit = Unit.f107790a;
                } else {
                    fVar = this;
                    n nVarV = fVar.V(this.f31204t.p(), s2VarJ, mapR, this.f31204t.i());
                    if (!Intrinsics.g(nVarV, n.b.f31273b)) {
                        return nVarV;
                    }
                    s2<c1> s2VarJ2 = fVar.f31204t.j();
                    if (s2VarJ2 != null) {
                        s2VarJ2.F(s2VarJ);
                    } else {
                        fVar.f31204t.d0(s2VarJ);
                        d0(null);
                    }
                }
                if (Intrinsics.u(fVar.f31204t.p(), jP) < 0) {
                    fVar.f31204t.O();
                }
                e eVar = fVar.f31204t;
                eVar.D(eVar.i().n(jP).m(S()));
                fVar.f31204t.W(jP);
                fVar.f31204t.Y(I());
                fVar.f31204t.X(S());
                fVar.f31204t.Z(T());
                Unit unit2 = Unit.f107790a;
                b0(true);
                k0();
                n0.e.f(this, s2VarJ);
                return n.b.f31273b;
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        }
    }

    @Override // androidx.compose.runtime.snapshots.e, androidx.compose.runtime.snapshots.m
    public void d() {
        if (f()) {
            return;
        }
        super.d();
        k0();
    }

    @qd.l
    public final e l0() {
        return this.f31204t;
    }

    @Override // androidx.compose.runtime.snapshots.e, androidx.compose.runtime.snapshots.m
    @qd.l
    public m o() {
        return this.f31204t.o();
    }
}