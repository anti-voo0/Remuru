package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SnapshotState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0011\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001,B\u001d\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0010\u001a\u0004\u0018\u00010\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001c\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\u0017H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR*\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00028\u00008V@VX\u0096\u000e¢\u0006\u0012\u0012\u0004\b$\u0010%\u001a\u0004\b!\u0010\u0016\"\u0004\b\"\u0010#R\u0017\u0010(\u001a\u00028\u00008G¢\u0006\f\u0012\u0004\b'\u0010%\u001a\u0004\b&\u0010\u0016R\u0014\u0010+\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006-"}, d2 = {"Landroidx/compose/runtime/q8;", "T", "Landroidx/compose/runtime/snapshots/d1;", "Landroidx/compose/runtime/snapshots/f0;", "value", "Landroidx/compose/runtime/r8;", "policy", "<init>", "(Ljava/lang/Object;Landroidx/compose/runtime/r8;)V", "Landroidx/compose/runtime/snapshots/e1;", "", "c", "(Landroidx/compose/runtime/snapshots/e1;)V", "previous", "current", "applied", "z", "(Landroidx/compose/runtime/snapshots/e1;Landroidx/compose/runtime/snapshots/e1;Landroidx/compose/runtime/snapshots/e1;)Landroidx/compose/runtime/snapshots/e1;", "", "toString", "()Ljava/lang/String;", "V", "()Ljava/lang/Object;", "Lkotlin/Function1;", "L", "()Lkotlin/jvm/functions/Function1;", "Landroidx/compose/runtime/r8;", "g", "()Landroidx/compose/runtime/r8;", "Landroidx/compose/runtime/q8$a;", "d", "Landroidx/compose/runtime/q8$a;", "next", "getValue", "setValue", "(Ljava/lang/Object;)V", "e0", "()V", "b0", "d0", "debuggerDisplayValue", "M", "()Landroidx/compose/runtime/snapshots/e1;", "firstStateRecord", "a", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 2)
@SourceDebugExtension({"SMAP\nSnapshotState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotState.kt\nandroidx/compose/runtime/SnapshotMutableStateImpl\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 3 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,342:1\n2529#2:343\n2442#2,2:344\n1941#2:346\n2444#2,4:348\n2529#2:354\n2529#2:355\n33#3:347\n1#4:352\n1#4:353\n*S KotlinDebug\n*F\n+ 1 SnapshotState.kt\nandroidx/compose/runtime/SnapshotMutableStateImpl\n*L\n144#1:343\n146#1:344,2\n146#1:346\n146#1:348,4\n189#1:354\n226#1:355\n146#1:347\n146#1:352\n*E\n"})
public class q8<T> extends androidx.compose.runtime.snapshots.d1 implements androidx.compose.runtime.snapshots.f0<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f31025e = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final r8<T> f31026c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private a<T> f31027d;

    /* JADX INFO: compiled from: SnapshotState.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\r\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002B\u001b\u0012\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004\u0012\u0006\u0010\u0006\u001a\u00028\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\u0000H\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\t\u001a\u00028\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Landroidx/compose/runtime/q8$a;", "T", "Landroidx/compose/runtime/snapshots/e1;", "", "Landroidx/compose/runtime/snapshots/SnapshotId;", "snapshotId", "myValue", "<init>", "(JLjava/lang/Object;)V", "value", "", "b", "(Landroidx/compose/runtime/snapshots/e1;)V", "k", "()Landroidx/compose/runtime/q8$a;", "l", "(J)Landroidx/compose/runtime/q8$a;", "d", "Ljava/lang/Object;", "m", "()Ljava/lang/Object;", "n", "(Ljava/lang/Object;)V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class a<T> extends androidx.compose.runtime.snapshots.e1 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private T f31028d;

        public a(long j10, T t10) {
            super(j10);
            this.f31028d = t10;
        }

        @Override // androidx.compose.runtime.snapshots.e1
        public void b(@qd.l androidx.compose.runtime.snapshots.e1 e1Var) {
            Intrinsics.n(e1Var, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord>");
            this.f31028d = ((a) e1Var).f31028d;
        }

        @Override // androidx.compose.runtime.snapshots.e1
        @qd.l
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public a<T> c() {
            return new a<>(androidx.compose.runtime.snapshots.a0.L().p(), this.f31028d);
        }

        @Override // androidx.compose.runtime.snapshots.e1
        @qd.l
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public a<T> f(long j10) {
            return new a<>(androidx.compose.runtime.snapshots.a0.L().p(), this.f31028d);
        }

        public final T m() {
            return this.f31028d;
        }

        public final void n(T t10) {
            this.f31028d = t10;
        }
    }

    public q8(T t10, @qd.l r8<T> r8Var) {
        this.f31026c = r8Var;
        androidx.compose.runtime.snapshots.m mVarL = androidx.compose.runtime.snapshots.a0.L();
        a<T> aVar = new a<>(mVarL.p(), t10);
        if (!(mVarL instanceof androidx.compose.runtime.snapshots.c)) {
            aVar.i(new a(1, t10));
        }
        this.f31027d = aVar;
    }

    public static Unit Z(q8 q8Var, Object obj) {
        q8Var.setValue(obj);
        return Unit.f107790a;
    }

    private static final Unit a0(q8 q8Var, Object obj) {
        q8Var.setValue(obj);
        return Unit.f107790a;
    }

    public static /* synthetic */ void d0() {
    }

    public static /* synthetic */ void e0() {
    }

    @Override // androidx.compose.runtime.e5
    @qd.l
    public Function1<T, Unit> L() {
        return new Function1() { // from class: androidx.compose.runtime.p8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                this.f31006a.setValue(obj);
                return Unit.f107790a;
            }
        };
    }

    @Override // androidx.compose.runtime.snapshots.c1
    @qd.l
    public androidx.compose.runtime.snapshots.e1 M() {
        return this.f31027d;
    }

    @Override // androidx.compose.runtime.e5
    public T V() {
        return getValue();
    }

    @JvmName(name = "getDebuggerDisplayValue")
    public final T b0() {
        return (T) ((a) androidx.compose.runtime.snapshots.a0.J(this.f31027d)).m();
    }

    @Override // androidx.compose.runtime.snapshots.c1
    public void c(@qd.l androidx.compose.runtime.snapshots.e1 e1Var) {
        Intrinsics.n(e1Var, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        this.f31027d = (a) e1Var;
    }

    @Override // androidx.compose.runtime.snapshots.f0
    @qd.l
    public r8<T> g() {
        return this.f31026c;
    }

    @Override // androidx.compose.runtime.e5, androidx.compose.runtime.d9
    public T getValue() {
        return (T) ((a) androidx.compose.runtime.snapshots.a0.i0(this.f31027d, this)).m();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.runtime.e5
    public void setValue(T t10) {
        androidx.compose.runtime.snapshots.m mVarL;
        a aVar = (a) androidx.compose.runtime.snapshots.a0.J(this.f31027d);
        if (g().b(aVar.m(), t10)) {
            return;
        }
        a<T> aVar2 = this.f31027d;
        synchronized (androidx.compose.runtime.snapshots.a0.O()) {
            androidx.compose.runtime.snapshots.m.f31262e.getClass();
            mVarL = androidx.compose.runtime.snapshots.a0.L();
            ((a) androidx.compose.runtime.snapshots.a0.d0(aVar2, this, mVarL, aVar)).n(t10);
            Unit unit = Unit.f107790a;
        }
        androidx.compose.runtime.snapshots.a0.a0(mVarL, this);
    }

    @qd.l
    public String toString() {
        return "MutableState(value=" + ((a) androidx.compose.runtime.snapshots.a0.J(this.f31027d)).m() + ")@" + hashCode();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.runtime.snapshots.c1
    @qd.m
    public androidx.compose.runtime.snapshots.e1 z(@qd.l androidx.compose.runtime.snapshots.e1 e1Var, @qd.l androidx.compose.runtime.snapshots.e1 e1Var2, @qd.l androidx.compose.runtime.snapshots.e1 e1Var3) {
        Intrinsics.n(e1Var, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        Intrinsics.n(e1Var2, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        Intrinsics.n(e1Var3, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        if (g().b(((a) e1Var2).m(), ((a) e1Var3).m())) {
            return e1Var2;
        }
        g().getClass();
        return null;
    }
}