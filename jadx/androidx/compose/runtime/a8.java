package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SnapshotFlow.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b!\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0007\u001a\u00020\u0001H ¢\u0006\u0004\b\b\u0010\tJ)\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\n2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H ¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\r\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H ¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H ¢\u0006\u0004\b\u000f\u0010\u0003J1\u0010\u0013\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00102\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0015\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H ¢\u0006\u0004\b\u0015\u0010\u000eJ\u000f\u0010\u0016\u001a\u00020\u0005H ¢\u0006\u0004\b\u0016\u0010\u0003R\u001e\u0010\u001b\u001a\u00060\u0001j\u0002`\u00178\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\r\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Landroidx/compose/runtime/a8;", "", "<init>", "()V", "Lkotlinx/coroutines/channels/m0;", "", "channel", "obj", "h", "(Lkotlinx/coroutines/channels/m0;Ljava/lang/Object;)V", "Lkotlin/Function1;", "e", "(Lkotlinx/coroutines/channels/m0;)Lkotlin/jvm/functions/Function1;", "a", "(Lkotlinx/coroutines/channels/m0;)V", "b", "T", "Lkotlin/Function0;", "block", "g", "(Lkotlinx/coroutines/channels/m0;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "f", "c", "Landroidx/compose/runtime/platform/SynchronizedObject;", "Ljava/lang/Object;", "d", "()Ljava/lang/Object;", "lock", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSnapshotFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotFlow.kt\nandroidx/compose/runtime/SnapshotFlowManagerImpl\n+ 2 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 3 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot\n*L\n1#1,587:1\n26#2,4:588\n150#3,5:592\n*S KotlinDebug\n*F\n+ 1 SnapshotFlow.kt\nandroidx/compose/runtime/SnapshotFlowManagerImpl\n*L\n155#1:588,4\n195#1:592,5\n*E\n"})
public abstract class a8 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f29557b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Object f29558a = new Object();

    public abstract void a(@qd.l kotlinx.coroutines.channels.m0<? super Unit> m0Var);

    public abstract void b();

    public abstract void c();

    @qd.l
    protected final Object d() {
        return this.f29558a;
    }

    @qd.l
    public abstract Function1<Object, Unit> e(@qd.l kotlinx.coroutines.channels.m0<? super Unit> m0Var);

    public abstract void f(@qd.l kotlinx.coroutines.channels.m0<? super Unit> m0Var);

    public final <T> T g(@qd.l kotlinx.coroutines.channels.m0<? super Unit> m0Var, @qd.l Function0<? extends T> function0) {
        androidx.compose.runtime.snapshots.m mVarD = androidx.compose.runtime.snapshots.m.f31262e.D(e(m0Var));
        a(m0Var);
        try {
            androidx.compose.runtime.snapshots.m mVarU = mVarD.u();
            try {
                T tInvoke = function0.invoke();
                mVarD.d();
                b();
                return tInvoke;
            } finally {
                mVarD.B(mVarU);
            }
        } catch (Throwable th) {
            mVarD.d();
            throw th;
        }
    }

    public abstract void h(@qd.l kotlinx.coroutines.channels.m0<? super Unit> m0Var, @qd.l Object obj);
}