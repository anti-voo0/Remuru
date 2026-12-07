package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SnapshotFlow.kt */
/* JADX INFO: loaded from: classes2.dex */
@a2
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\n\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\f\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0000¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u0003R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010¨\u0006\u0012"}, d2 = {"Landroidx/compose/runtime/z7;", "", "<init>", "()V", "T", "Lkotlinx/coroutines/channels/m0;", "", "channel", "Lkotlin/Function0;", "block", "c", "(Lkotlinx/coroutines/channels/m0;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "b", "(Lkotlinx/coroutines/channels/m0;)V", "a", "Landroidx/compose/runtime/a8;", "Landroidx/compose/runtime/a8;", "managerImpl", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSnapshotFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotFlow.kt\nandroidx/compose/runtime/SnapshotFlowManager\n+ 2 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n*L\n1#1,587:1\n49#2,4:588\n49#2,4:592\n*S KotlinDebug\n*F\n+ 1 SnapshotFlow.kt\nandroidx/compose/runtime/SnapshotFlowManager\n*L\n103#1:588,4\n140#1:592,4\n*E\n"})
public final class z7 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f31656b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private a8 f31657a = new s7();

    public final void a() {
        a8 a8Var = this.f31657a;
        if (!(a8Var != null)) {
            z5.e("Called dispose on a manager that has been disposed of");
        }
        a8Var.c();
        this.f31657a = null;
    }

    public final void b(@qd.l kotlinx.coroutines.channels.m0<? super Unit> m0Var) {
        a8 a8Var = this.f31657a;
        if (a8Var != null) {
            a8Var.f(m0Var);
        }
    }

    public final <T> T c(@qd.l kotlinx.coroutines.channels.m0<? super Unit> m0Var, @qd.l Function0<? extends T> function0) {
        s7 s7Var;
        kotlinx.coroutines.channels.m0 m0VarL;
        if (!(this.f31657a != null)) {
            z5.e("Called runAndWatch on a manager that has been disposed of");
        }
        a8 a8Var = this.f31657a;
        if ((a8Var instanceof s7) && (m0VarL = (s7Var = (s7) a8Var).l()) != null && !m0VarL.equals(m0Var)) {
            this.f31657a = s7Var.m();
        }
        a8 a8Var2 = this.f31657a;
        Intrinsics.m(a8Var2);
        return (T) a8Var2.g(m0Var, function0);
    }
}