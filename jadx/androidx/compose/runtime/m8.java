package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SnapshotIntState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0011\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003:\u0001+B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\nH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001aR\u001a\u0010 \u001a\u00020\u00048GX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010#\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R$\u0010&\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b$\u0010\u001d\"\u0004\b%\u0010\u0007R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00040'8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006,"}, d2 = {"Landroidx/compose/runtime/m8;", "Landroidx/compose/runtime/snapshots/d1;", "Landroidx/compose/runtime/c5;", "Landroidx/compose/runtime/snapshots/f0;", "", "value", "<init>", "(I)V", "a0", "()Ljava/lang/Integer;", "Lkotlin/Function1;", "", "L", "()Lkotlin/jvm/functions/Function1;", "Landroidx/compose/runtime/snapshots/e1;", "c", "(Landroidx/compose/runtime/snapshots/e1;)V", "previous", "current", "applied", "z", "(Landroidx/compose/runtime/snapshots/e1;Landroidx/compose/runtime/snapshots/e1;Landroidx/compose/runtime/snapshots/e1;)Landroidx/compose/runtime/snapshots/e1;", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/runtime/m8$a;", "Landroidx/compose/runtime/m8$a;", "next", "d0", "()I", "e0", "()V", "debuggerDisplayValue", "M", "()Landroidx/compose/runtime/snapshots/e1;", "firstStateRecord", "h", "o", "intValue", "Landroidx/compose/runtime/r8;", "g", "()Landroidx/compose/runtime/r8;", "policy", "a", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nSnapshotIntState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotMutableIntStateImpl\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 3 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,199:1\n2529#2:200\n2442#2,2:201\n1941#2:203\n2444#2,4:205\n2529#2:210\n2529#2:211\n33#3:204\n1#4:209\n*S KotlinDebug\n*F\n+ 1 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotMutableIntStateImpl\n*L\n147#1:200\n149#1:201,2\n149#1:203\n149#1:205,4\n181#1:210\n185#1:211\n149#1:204\n149#1:209\n*E\n"})
public class m8 extends androidx.compose.runtime.snapshots.d1 implements c5, androidx.compose.runtime.snapshots.f0<Integer> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f30925d = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private a f30926c;

    /* JADX INFO: compiled from: SnapshotIntState.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000e\u001a\u00020\u00012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Landroidx/compose/runtime/m8$a;", "Landroidx/compose/runtime/snapshots/e1;", "", "Landroidx/compose/runtime/snapshots/SnapshotId;", "snapshotId", "", "value", "<init>", "(JI)V", "", "b", "(Landroidx/compose/runtime/snapshots/e1;)V", "c", "()Landroidx/compose/runtime/snapshots/e1;", "f", "(J)Landroidx/compose/runtime/snapshots/e1;", "d", "I", "k", "()I", "l", "(I)V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class a extends androidx.compose.runtime.snapshots.e1 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f30927d;

        public a(long j10, int i10) {
            super(j10);
            this.f30927d = i10;
        }

        @Override // androidx.compose.runtime.snapshots.e1
        public void b(@qd.l androidx.compose.runtime.snapshots.e1 e1Var) {
            Intrinsics.n(e1Var, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
            this.f30927d = ((a) e1Var).f30927d;
        }

        @Override // androidx.compose.runtime.snapshots.e1
        @qd.l
        public androidx.compose.runtime.snapshots.e1 c() {
            return f(androidx.compose.runtime.snapshots.a0.L().p());
        }

        @Override // androidx.compose.runtime.snapshots.e1
        @qd.l
        public androidx.compose.runtime.snapshots.e1 f(long j10) {
            return new a(j10, this.f30927d);
        }

        public final int k() {
            return this.f30927d;
        }

        public final void l(int i10) {
            this.f30927d = i10;
        }
    }

    public m8(int i10) {
        androidx.compose.runtime.snapshots.m mVarL = androidx.compose.runtime.snapshots.a0.L();
        a aVar = new a(mVarL.p(), i10);
        if (!(mVarL instanceof androidx.compose.runtime.snapshots.c)) {
            aVar.i(new a(1, i10));
        }
        this.f30926c = aVar;
    }

    public static Unit Z(m8 m8Var, int i10) {
        m8Var.o(i10);
        return Unit.f107790a;
    }

    private static final Unit b0(m8 m8Var, int i10) {
        m8Var.o(i10);
        return Unit.f107790a;
    }

    @c3
    public static /* synthetic */ void e0() {
    }

    @Override // androidx.compose.runtime.e5
    @qd.l
    public Function1<Integer, Unit> L() {
        return new Function1() { // from class: androidx.compose.runtime.l8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                this.f30855a.o(((Integer) obj).intValue());
                return Unit.f107790a;
            }
        };
    }

    @Override // androidx.compose.runtime.snapshots.c1
    @qd.l
    public androidx.compose.runtime.snapshots.e1 M() {
        return this.f30926c;
    }

    @Override // androidx.compose.runtime.e5
    @qd.l
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public Integer V() {
        return Integer.valueOf(h());
    }

    @Override // androidx.compose.runtime.snapshots.c1
    public void c(@qd.l androidx.compose.runtime.snapshots.e1 e1Var) {
        Intrinsics.n(e1Var, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        this.f30926c = (a) e1Var;
    }

    @JvmName(name = "getDebuggerDisplayValue")
    public final int d0() {
        return ((a) androidx.compose.runtime.snapshots.a0.J(this.f30926c)).k();
    }

    @Override // androidx.compose.runtime.snapshots.f0
    @qd.l
    public r8<Integer> g() {
        return x8.c();
    }

    @Override // androidx.compose.runtime.c5, androidx.compose.runtime.b3
    public int h() {
        return ((a) androidx.compose.runtime.snapshots.a0.i0(this.f30926c, this)).k();
    }

    @Override // androidx.compose.runtime.c5
    public void o(int i10) {
        androidx.compose.runtime.snapshots.m mVarL;
        a aVar = (a) androidx.compose.runtime.snapshots.a0.J(this.f30926c);
        if (aVar.k() != i10) {
            a aVar2 = this.f30926c;
            synchronized (androidx.compose.runtime.snapshots.a0.O()) {
                androidx.compose.runtime.snapshots.m.f31262e.getClass();
                mVarL = androidx.compose.runtime.snapshots.a0.L();
                ((a) androidx.compose.runtime.snapshots.a0.d0(aVar2, this, mVarL, aVar)).l(i10);
                Unit unit = Unit.f107790a;
            }
            androidx.compose.runtime.snapshots.a0.a0(mVarL, this);
        }
    }

    @qd.l
    public String toString() {
        return "MutableIntState(value=" + ((a) androidx.compose.runtime.snapshots.a0.J(this.f30926c)).k() + ")@" + hashCode();
    }

    @Override // androidx.compose.runtime.snapshots.c1
    @qd.m
    public androidx.compose.runtime.snapshots.e1 z(@qd.l androidx.compose.runtime.snapshots.e1 e1Var, @qd.l androidx.compose.runtime.snapshots.e1 e1Var2, @qd.l androidx.compose.runtime.snapshots.e1 e1Var3) {
        Intrinsics.n(e1Var2, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        Intrinsics.n(e1Var3, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        if (((a) e1Var2).k() == ((a) e1Var3).k()) {
            return e1Var2;
        }
        return null;
    }
}