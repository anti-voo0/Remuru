package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: NonCancellable.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0097@¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\r\u001a\u00060\u000bj\u0002`\fH\u0017¢\u0006\u0004\b\r\u0010\u000eJ8\u0010\u0017\u001a\u00020\u00162'\u0010\u0015\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\b0\u000fj\u0002`\u0014H\u0017¢\u0006\u0004\b\u0017\u0010\u0018JH\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052'\u0010\u0015\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\b0\u000fj\u0002`\u0014H\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\b2\u000e\u0010\u0013\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\fH\u0017¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0010H\u0017¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0017¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(R\u0014\u0010+\u001a\u00020&8\u0002X\u0082T¢\u0006\u0006\n\u0004\b)\u0010*R\u001c\u0010/\u001a\u0004\u0018\u00010\u00028VX\u0097\u0004¢\u0006\f\u0012\u0004\b.\u0010\u0004\u001a\u0004\b,\u0010-R\u001a\u00100\u001a\u00020\u00058VX\u0097\u0004¢\u0006\f\u0012\u0004\b1\u0010\u0004\u001a\u0004\b0\u0010\u0007R\u001a\u00104\u001a\u00020\u00058VX\u0097\u0004¢\u0006\f\u0012\u0004\b3\u0010\u0004\u001a\u0004\b2\u0010\u0007R\u001a\u00105\u001a\u00020\u00058VX\u0097\u0004¢\u0006\f\u0012\u0004\b6\u0010\u0004\u001a\u0004\b5\u0010\u0007R\u001a\u0010;\u001a\u0002078VX\u0097\u0004¢\u0006\f\u0012\u0004\b:\u0010\u0004\u001a\u0004\b8\u00109R \u0010@\u001a\b\u0012\u0004\u0012\u00020\u00020<8VX\u0097\u0004¢\u0006\f\u0012\u0004\b?\u0010\u0004\u001a\u0004\b=\u0010>¨\u0006A"}, d2 = {"Lkotlinx/coroutines/y2;", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/m2;", "<init>", "()V", "", "start", "()Z", "", "o0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "f0", "()Ljava/util/concurrent/CancellationException;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "cause", "Lkotlinx/coroutines/CompletionHandler;", "handler", "Lkotlinx/coroutines/m1;", "A", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/m1;", "onCancelling", "invokeImmediately", "e0", "(ZZLkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/m1;", "d", "(Ljava/util/concurrent/CancellationException;)V", "i", "(Ljava/lang/Throwable;)Z", "Lkotlinx/coroutines/w;", "child", "Lkotlinx/coroutines/u;", "W", "(Lkotlinx/coroutines/w;)Lkotlinx/coroutines/u;", "", "toString", "()Ljava/lang/String;", "c", "Ljava/lang/String;", "message", "getParent", "()Lkotlinx/coroutines/m2;", "H0", "parent", "isActive", "K0", "o", "N0", "isCompleted", "isCancelled", "M0", "Lkotlinx/coroutines/selects/e;", "R", "()Lkotlinx/coroutines/selects/e;", "w0", "onJoin", "Lkotlin/sequences/Sequence;", "b0", "()Lkotlin/sequences/Sequence;", "q0", "children", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class y2 extends AbstractCoroutineContextElement implements m2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final String f110856c = "NonCancellable can be used only as an argument for 'withContext', direct usages of its API are prohibited";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final y2 f110855b = new y2();

    private y2() {
        super(m2.Z1);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "NonCancellable can be used only as an argument for 'withContext', direct usages of its API are prohibited")
    public static /* synthetic */ void H0() {
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "NonCancellable can be used only as an argument for 'withContext', direct usages of its API are prohibited")
    public static /* synthetic */ void K0() {
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "NonCancellable can be used only as an argument for 'withContext', direct usages of its API are prohibited")
    public static /* synthetic */ void M0() {
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "NonCancellable can be used only as an argument for 'withContext', direct usages of its API are prohibited")
    public static /* synthetic */ void N0() {
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "NonCancellable can be used only as an argument for 'withContext', direct usages of its API are prohibited")
    public static /* synthetic */ void q0() {
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "NonCancellable can be used only as an argument for 'withContext', direct usages of its API are prohibited")
    public static /* synthetic */ void w0() {
    }

    @Override // kotlinx.coroutines.m2
    @Deprecated(level = DeprecationLevel.WARNING, message = "NonCancellable can be used only as an argument for 'withContext', direct usages of its API are prohibited")
    @qd.l
    public m1 A(@qd.l Function1<? super Throwable, Unit> function1) {
        return z2.f110858a;
    }

    @Override // kotlinx.coroutines.m2
    @qd.l
    public kotlinx.coroutines.selects.e R() {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // kotlinx.coroutines.m2
    @Deprecated(level = DeprecationLevel.WARNING, message = "NonCancellable can be used only as an argument for 'withContext', direct usages of its API are prohibited")
    @qd.l
    public u W(@qd.l w wVar) {
        return z2.f110858a;
    }

    @Override // kotlinx.coroutines.m2
    @qd.l
    public Sequence<m2> b0() {
        return SequencesKt.l();
    }

    @Override // kotlinx.coroutines.m2, kotlinx.coroutines.channels.l0
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public /* synthetic */ void cancel() {
    }

    @Override // kotlinx.coroutines.m2, kotlinx.coroutines.channels.d
    @Deprecated(level = DeprecationLevel.WARNING, message = "NonCancellable can be used only as an argument for 'withContext', direct usages of its API are prohibited")
    public void d(@qd.m CancellationException cancellationException) {
    }

    @Override // kotlinx.coroutines.m2
    @Deprecated(level = DeprecationLevel.WARNING, message = "NonCancellable can be used only as an argument for 'withContext', direct usages of its API are prohibited")
    @qd.l
    public m1 e0(boolean z10, boolean z11, @qd.l Function1<? super Throwable, Unit> function1) {
        return z2.f110858a;
    }

    @Override // kotlinx.coroutines.m2
    @Deprecated(level = DeprecationLevel.WARNING, message = "NonCancellable can be used only as an argument for 'withContext', direct usages of its API are prohibited")
    @qd.l
    public CancellationException f0() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // kotlinx.coroutines.m2
    @qd.m
    public m2 getParent() {
        return null;
    }

    @Override // kotlinx.coroutines.m2, kotlinx.coroutines.channels.d
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public /* synthetic */ boolean i(Throwable th) {
        return false;
    }

    @Override // kotlinx.coroutines.m2
    public boolean isActive() {
        return true;
    }

    @Override // kotlinx.coroutines.m2
    public boolean isCancelled() {
        return false;
    }

    @Override // kotlinx.coroutines.m2
    public boolean o() {
        return false;
    }

    @Override // kotlinx.coroutines.m2
    @Deprecated(level = DeprecationLevel.WARNING, message = "NonCancellable can be used only as an argument for 'withContext', direct usages of its API are prohibited")
    @qd.m
    public Object o0(@qd.l Continuation<? super Unit> continuation) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // kotlinx.coroutines.m2
    @Deprecated(level = DeprecationLevel.WARNING, message = "NonCancellable can be used only as an argument for 'withContext', direct usages of its API are prohibited")
    public boolean start() {
        return false;
    }

    @qd.l
    public String toString() {
        return "NonCancellable";
    }

    @Override // kotlinx.coroutines.m2
    @Deprecated(level = DeprecationLevel.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
    @qd.l
    public m2 x(@qd.l m2 m2Var) {
        return m2Var;
    }
}