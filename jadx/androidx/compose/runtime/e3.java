package androidx.compose.runtime;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Composer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b!\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H ¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H ¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H ¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\t\u001a\u00020\bH ¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H ¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0004H ¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0004H ¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u000eH ¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H ¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H ¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001c\u001a\u00020\u00042\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u001aH ¢\u0006\u0004\b\u001c\u0010\u001dJ@\u0010%\u001a\u00020\u00042\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00110\u001e2\u0011\u0010\"\u001a\r\u0012\u0004\u0012\u00020\u00040\u001a¢\u0006\u0002\b!2\b\u0010$\u001a\u0004\u0018\u00010#H ¢\u0006\u0004\b%\u0010&J-\u0010'\u001a\u00020\b2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00110\u001e2\b\u0010$\u001a\u0004\u0018\u00010#H ¢\u0006\u0004\b'\u0010(J!\u0010+\u001a\u00020\b2\u0006\u0010)\u001a\u00020\u001f2\b\u0010*\u001a\u0004\u0018\u00010\u0011H ¢\u0006\u0004\b+\u0010,J#\u0010-\u001a\u00020\u00042\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00110\u001eH ¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u000eH!¢\u0006\u0004\b/\u0010\u0010R\u0014\u00101\u001a\u00020\b8 X \u0004¢\u0006\u0006\u001a\u0004\b0\u0010\nR\u0014\u00103\u001a\u00020\b8 X \u0004¢\u0006\u0006\u001a\u0004\b2\u0010\nR\u0014\u00105\u001a\u00020\b8 X \u0004¢\u0006\u0006\u001a\u0004\b4\u0010\nR\u0016\u00108\u001a\u0004\u0018\u00010\u001f8 X \u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u0016\u0010<\u001a\u0004\u0018\u0001098 X \u0004¢\u0006\u0006\u001a\u0004\b:\u0010;R\u0016\u0010@\u001a\u0004\u0018\u00010=8 X \u0004¢\u0006\u0006\u001a\u0004\b>\u0010?R\u0014\u0010B\u001a\u00020\b8 X \u0004¢\u0006\u0006\u001a\u0004\bA\u0010\n¨\u0006C"}, d2 = {"Landroidx/compose/runtime/e3;", "Landroidx/compose/runtime/h0;", "<init>", "()V", "", "S0", "e", "a", "", "f", "()Z", "d", "c", "V0", "", "R0", "()I", "", "value", "Landroidx/compose/runtime/tooling/a;", "Q0", "(Ljava/lang/Object;)Landroidx/compose/runtime/tooling/a;", "", "Landroidx/compose/runtime/tooling/d;", "N0", "()Ljava/util/List;", "Lkotlin/Function0;", "block", "O0", "(Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/runtime/collection/i;", "Landroidx/compose/runtime/m6;", "invalidationsRequested", "Landroidx/compose/runtime/q;", "content", "Landroidx/compose/runtime/p7;", "shouldPause", "b", "(Landroidx/collection/r2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/p7;)V", "P0", "(Landroidx/collection/r2;Landroidx/compose/runtime/p7;)Z", "scope", "instance", "T0", "(Landroidx/compose/runtime/m6;Ljava/lang/Object;)Z", "U0", "(Landroidx/collection/r2;)V", "M0", "g", "areChildrenComposing", "L0", "isComposing", "J0", "hasPendingChanges", "h", "()Landroidx/compose/runtime/m6;", "currentRecomposeScope", "Landroidx/compose/runtime/tooling/n;", "I0", "()Landroidx/compose/runtime/tooling/n;", "errorContext", "Landroidx/compose/runtime/o;", "H0", "()Landroidx/compose/runtime/o;", "deferredChanges", "K0", "sourceMarkersEnabled", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public abstract class e3 implements h0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f30246b = 0;

    @qd.m
    public abstract o H0();

    @qd.m
    public abstract androidx.compose.runtime.tooling.n I0();

    public abstract boolean J0();

    public abstract boolean K0();

    public abstract boolean L0();

    @qd.p
    public abstract int M0();

    @qd.l
    public abstract List<androidx.compose.runtime.tooling.d> N0();

    public abstract void O0(@qd.l Function0<Unit> function0);

    public abstract boolean P0(@qd.l androidx.collection.r2<Object, Object> r2Var, @qd.m p7 p7Var);

    @qd.l
    public abstract androidx.compose.runtime.tooling.a Q0(@qd.m Object obj);

    public abstract int R0();

    public abstract void S0();

    public abstract boolean T0(@qd.l m6 m6Var, @qd.m Object obj);

    public abstract void U0(@qd.l androidx.collection.r2<Object, Object> r2Var);

    public abstract void V0();

    public abstract void a();

    public abstract void b(@qd.l androidx.collection.r2<Object, Object> r2Var, @qd.l Function2<? super h0, ? super Integer, Unit> function2, @qd.m p7 p7Var);

    public abstract void c();

    public abstract void d();

    public abstract void e();

    public abstract boolean f();

    public abstract boolean g();

    @qd.m
    public abstract m6 h();
}