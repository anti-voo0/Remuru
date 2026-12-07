package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SnapshotFloatState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0011\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003:\u0001'B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\nH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR$\u0010\"\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00040#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006("}, d2 = {"Landroidx/compose/runtime/k8;", "Landroidx/compose/runtime/snapshots/d1;", "Landroidx/compose/runtime/b5;", "Landroidx/compose/runtime/snapshots/f0;", "", "value", "<init>", "(F)V", "a0", "()Ljava/lang/Float;", "Lkotlin/Function1;", "", "L", "()Lkotlin/jvm/functions/Function1;", "Landroidx/compose/runtime/snapshots/e1;", "c", "(Landroidx/compose/runtime/snapshots/e1;)V", "previous", "current", "applied", "z", "(Landroidx/compose/runtime/snapshots/e1;Landroidx/compose/runtime/snapshots/e1;Landroidx/compose/runtime/snapshots/e1;)Landroidx/compose/runtime/snapshots/e1;", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/runtime/k8$a;", "Landroidx/compose/runtime/k8$a;", "next", "M", "()Landroidx/compose/runtime/snapshots/e1;", "firstStateRecord", "d", "()F", "A", "floatValue", "Landroidx/compose/runtime/r8;", "g", "()Landroidx/compose/runtime/r8;", "policy", "a", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nSnapshotFloatState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotFloatState.kt\nandroidx/compose/runtime/SnapshotMutableFloatStateImpl\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 3 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,193:1\n2529#2:194\n2442#2,2:195\n1941#2:197\n2444#2,4:199\n2529#2:204\n33#3:198\n1#4:203\n*S KotlinDebug\n*F\n+ 1 SnapshotFloatState.kt\nandroidx/compose/runtime/SnapshotMutableFloatStateImpl\n*L\n145#1:194\n147#1:195,2\n147#1:197\n147#1:199,4\n179#1:204\n147#1:198\n147#1:203\n*E\n"})
public class k8 extends androidx.compose.runtime.snapshots.d1 implements b5, androidx.compose.runtime.snapshots.f0<Float> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f30834d = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private a f30835c;

    /* JADX INFO: compiled from: SnapshotFloatState.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000e\u001a\u00020\u00012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Landroidx/compose/runtime/k8$a;", "Landroidx/compose/runtime/snapshots/e1;", "", "Landroidx/compose/runtime/snapshots/SnapshotId;", "snapshotId", "", "value", "<init>", "(JF)V", "", "b", "(Landroidx/compose/runtime/snapshots/e1;)V", "c", "()Landroidx/compose/runtime/snapshots/e1;", "f", "(J)Landroidx/compose/runtime/snapshots/e1;", "d", "F", "k", "()F", "l", "(F)V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class a extends androidx.compose.runtime.snapshots.e1 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f30836d;

        public a(long j10, float f10) {
            super(j10);
            this.f30836d = f10;
        }

        @Override // androidx.compose.runtime.snapshots.e1
        public void b(@qd.l androidx.compose.runtime.snapshots.e1 e1Var) {
            Intrinsics.n(e1Var, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
            this.f30836d = ((a) e1Var).f30836d;
        }

        @Override // androidx.compose.runtime.snapshots.e1
        @qd.l
        public androidx.compose.runtime.snapshots.e1 c() {
            return f(androidx.compose.runtime.snapshots.a0.L().p());
        }

        @Override // androidx.compose.runtime.snapshots.e1
        @qd.l
        public androidx.compose.runtime.snapshots.e1 f(long j10) {
            return new a(j10, this.f30836d);
        }

        public final float k() {
            return this.f30836d;
        }

        public final void l(float f10) {
            this.f30836d = f10;
        }
    }

    public k8(float f10) {
        androidx.compose.runtime.snapshots.m mVarL = androidx.compose.runtime.snapshots.a0.L();
        a aVar = new a(mVarL.p(), f10);
        if (!(mVarL instanceof androidx.compose.runtime.snapshots.c)) {
            aVar.i(new a(1, f10));
        }
        this.f30835c = aVar;
    }

    public static Unit Z(k8 k8Var, float f10) {
        k8Var.A(f10);
        return Unit.f107790a;
    }

    private static final Unit b0(k8 k8Var, float f10) {
        k8Var.A(f10);
        return Unit.f107790a;
    }

    @Override // androidx.compose.runtime.b5
    public void A(float f10) {
        androidx.compose.runtime.snapshots.m mVarL;
        a aVar = (a) androidx.compose.runtime.snapshots.a0.J(this.f30835c);
        if (aVar.k() == f10) {
            return;
        }
        a aVar2 = this.f30835c;
        synchronized (androidx.compose.runtime.snapshots.a0.O()) {
            androidx.compose.runtime.snapshots.m.f31262e.getClass();
            mVarL = androidx.compose.runtime.snapshots.a0.L();
            ((a) androidx.compose.runtime.snapshots.a0.d0(aVar2, this, mVarL, aVar)).l(f10);
            Unit unit = Unit.f107790a;
        }
        androidx.compose.runtime.snapshots.a0.a0(mVarL, this);
    }

    @Override // androidx.compose.runtime.e5
    @qd.l
    public Function1<Float, Unit> L() {
        return new Function1() { // from class: androidx.compose.runtime.j8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                this.f30810a.A(((Float) obj).floatValue());
                return Unit.f107790a;
            }
        };
    }

    @Override // androidx.compose.runtime.snapshots.c1
    @qd.l
    public androidx.compose.runtime.snapshots.e1 M() {
        return this.f30835c;
    }

    @Override // androidx.compose.runtime.e5
    @qd.l
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public Float V() {
        return Float.valueOf(d());
    }

    @Override // androidx.compose.runtime.snapshots.c1
    public void c(@qd.l androidx.compose.runtime.snapshots.e1 e1Var) {
        Intrinsics.n(e1Var, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        this.f30835c = (a) e1Var;
    }

    @Override // androidx.compose.runtime.b5, androidx.compose.runtime.d2
    public float d() {
        return ((a) androidx.compose.runtime.snapshots.a0.i0(this.f30835c, this)).k();
    }

    @Override // androidx.compose.runtime.snapshots.f0
    @qd.l
    public r8<Float> g() {
        return x8.c();
    }

    @qd.l
    public String toString() {
        return "MutableFloatState(value=" + ((a) androidx.compose.runtime.snapshots.a0.J(this.f30835c)).k() + ")@" + hashCode();
    }

    @Override // androidx.compose.runtime.snapshots.c1
    @qd.m
    public androidx.compose.runtime.snapshots.e1 z(@qd.l androidx.compose.runtime.snapshots.e1 e1Var, @qd.l androidx.compose.runtime.snapshots.e1 e1Var2, @qd.l androidx.compose.runtime.snapshots.e1 e1Var3) {
        Intrinsics.n(e1Var2, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        Intrinsics.n(e1Var3, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        if (((a) e1Var2).k() == ((a) e1Var3).k()) {
            return e1Var2;
        }
        return null;
    }
}