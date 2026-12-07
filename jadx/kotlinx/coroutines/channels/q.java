package kotlinx.coroutines.channels;

import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.internal.LowPriorityInOverloadResolution;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.JobCancellationException;
import kotlinx.coroutines.s2;

/* JADX INFO: compiled from: ChannelCoroutine.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00028\u00000\u0004B-\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0001¢\u0006\u0004\b\u000f\u0010\u0010J5\u0010\u0015\u001a\u00020\u00032#\u0010\u0014\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00030\u0011H\u0096\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017H\u0096\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0003H\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u001c\u0010\u0010J\u001d\u0010\u001f\u001a\u00020\u00032\u000e\u0010\u000e\u001a\n\u0018\u00010\u001dj\u0004\u0018\u0001`\u001e¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b!\u0010\"J\u0016\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000#H\u0096A¢\u0006\u0004\b$\u0010%J\u0016\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000#H\u0096\u0001¢\u0006\u0004\b&\u0010%R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001f\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048F¢\u0006\u0006\u001a\u0004\b*\u0010)R\u000b\u0010,\u001a\u00020\b8\u0016X\u0097\u0005R\u000b\u0010-\u001a\u00020\b8\u0016X\u0097\u0005R\u000b\u0010.\u001a\u00020\b8\u0016X\u0097\u0005R\u0011\u00100\u001a\b\u0012\u0004\u0012\u00028\u00000/8\u0016X\u0096\u0005R\u0017\u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000#0/8\u0016X\u0096\u0005R\u0013\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000/8\u0016X\u0097\u0005R\u001d\u00105\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u000004038\u0016X\u0096\u0005¨\u00066"}, d2 = {"Lkotlinx/coroutines/channels/q;", "E", "Lkotlinx/coroutines/a;", "", "Lkotlinx/coroutines/channels/p;", "Lkotlin/coroutines/CoroutineContext;", "parentContext", "_channel", "", "initParentJob", "active", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/channels/p;ZZ)V", "", "cause", "i0", "(Ljava/lang/Throwable;)Z", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "handler", "m", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlinx/coroutines/channels/r;", "iterator", "()Lkotlinx/coroutines/channels/r;", "cancel", "()V", "i", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "d", "(Ljava/util/concurrent/CancellationException;)V", "I0", "(Ljava/lang/Throwable;)V", "Lkotlinx/coroutines/channels/t;", "receiveCatching", "()Lkotlinx/coroutines/channels/t;", "tryReceive", "Lkotlinx/coroutines/channels/p;", "f2", "()Lkotlinx/coroutines/channels/p;", "c", "channel", "isClosedForReceive", "isClosedForSend", "isEmpty", "Lkotlinx/coroutines/selects/g;", "onReceive", "onReceiveCatching", "onReceiveOrNull", "Lkotlinx/coroutines/selects/i;", "Lkotlinx/coroutines/channels/m0;", "onSend", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChannelCoroutine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChannelCoroutine.kt\nkotlinx/coroutines/channels/ChannelCoroutine\n+ 2 JobSupport.kt\nkotlinx/coroutines/JobSupport\n*L\n1#1,39:1\n732#2,3:40\n732#2,3:43\n732#2,3:46\n*S KotlinDebug\n*F\n+ 1 ChannelCoroutine.kt\nkotlinx/coroutines/channels/ChannelCoroutine\n*L\n17#1:40,3\n23#1:43,3\n30#1:46,3\n*E\n"})
public class q<E> extends kotlinx.coroutines.a<Unit> implements p<E> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final p<E> f109290d;

    public q(@qd.l CoroutineContext coroutineContext, @qd.l p<E> pVar, boolean z10, boolean z11) {
        super(coroutineContext, z10, z11);
        this.f109290d = pVar;
    }

    @Override // kotlinx.coroutines.channels.l0
    @qd.l
    public Object B() {
        return this.f109290d.B();
    }

    @Override // kotlinx.coroutines.channels.l0
    @Deprecated(level = DeprecationLevel.ERROR, message = "Deprecated in favor of 'receiveCatching'. Please note that the provided replacement does not rethrow channel's close cause as 'receiveOrNull' did, for the detailed replacement please refer to the 'receiveOrNull' documentation", replaceWith = @ReplaceWith(expression = "receiveCatching().getOrNull()", imports = {}))
    @LowPriorityInOverloadResolution
    @qd.m
    public Object E(@qd.l Continuation<? super E> continuation) {
        return this.f109290d.E(continuation);
    }

    @Override // kotlinx.coroutines.channels.l0
    @qd.m
    public Object F(@qd.l Continuation<? super t<? extends E>> continuation) {
        Object objF = this.f109290d.F(continuation);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objF;
    }

    @Override // kotlinx.coroutines.channels.m0
    public boolean I() {
        return this.f109290d.I();
    }

    @Override // kotlinx.coroutines.s2
    public void I0(@qd.l Throwable th) throws Throwable {
        CancellationException cancellationExceptionS1 = s2.S1(this, th, null, 1, null);
        this.f109290d.d(cancellationExceptionS1);
        H0(cancellationExceptionS1);
    }

    @Override // kotlinx.coroutines.channels.l0
    public boolean J() {
        return this.f109290d.J();
    }

    @Override // kotlinx.coroutines.channels.l0
    @qd.l
    public kotlinx.coroutines.selects.g<E> U() {
        return this.f109290d.U();
    }

    @Override // kotlinx.coroutines.channels.l0
    @qd.m
    public Object X(@qd.l Continuation<? super E> continuation) {
        return this.f109290d.X(continuation);
    }

    @qd.l
    public final p<E> c() {
        return this;
    }

    @Override // kotlinx.coroutines.s2, kotlinx.coroutines.m2, kotlinx.coroutines.channels.l0
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public /* synthetic */ void cancel() throws Throwable {
        I0(new JobCancellationException(L0(), null, this));
    }

    @Override // kotlinx.coroutines.s2, kotlinx.coroutines.m2, kotlinx.coroutines.channels.d
    public final void d(@qd.m CancellationException cancellationException) throws Throwable {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(L0(), null, this);
        }
        I0(cancellationException);
    }

    @qd.l
    protected final p<E> f2() {
        return this.f109290d;
    }

    @Override // kotlinx.coroutines.s2, kotlinx.coroutines.m2, kotlinx.coroutines.channels.d
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public final /* synthetic */ boolean i(Throwable th) throws Throwable {
        I0(new JobCancellationException(L0(), null, this));
        return true;
    }

    public boolean i0(@qd.m Throwable th) {
        return this.f109290d.i0(th);
    }

    @Override // kotlinx.coroutines.channels.l0
    public boolean isEmpty() {
        return this.f109290d.isEmpty();
    }

    @Override // kotlinx.coroutines.channels.l0
    @qd.l
    public r<E> iterator() {
        return this.f109290d.iterator();
    }

    @qd.l
    public kotlinx.coroutines.selects.i<E, m0<E>> j() {
        return this.f109290d.j();
    }

    @Override // kotlinx.coroutines.channels.m0
    public void m(@qd.l Function1<? super Throwable, Unit> function1) {
        this.f109290d.m(function1);
    }

    @qd.l
    public Object n(E e10) {
        return this.f109290d.n(e10);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Deprecated in the favour of 'trySend' method", replaceWith = @ReplaceWith(expression = "trySend(element).isSuccess", imports = {}))
    public boolean offer(E e10) {
        return this.f109290d.offer(e10);
    }

    @Override // kotlinx.coroutines.channels.l0
    @Deprecated(level = DeprecationLevel.ERROR, message = "Deprecated in the favour of 'tryReceive'. Please note that the provided replacement does not rethrow channel's close cause as 'poll' did, for the precise replacement please refer to the 'poll' documentation", replaceWith = @ReplaceWith(expression = "tryReceive().getOrNull()", imports = {}))
    @qd.m
    public E poll() {
        return this.f109290d.poll();
    }

    @Override // kotlinx.coroutines.channels.l0
    @qd.l
    public kotlinx.coroutines.selects.g<t<E>> q() {
        return this.f109290d.q();
    }

    @qd.m
    public Object r0(E e10, @qd.l Continuation<? super Unit> continuation) {
        return this.f109290d.r0(e10, continuation);
    }

    @Override // kotlinx.coroutines.channels.l0
    @qd.l
    public kotlinx.coroutines.selects.g<E> s() {
        return this.f109290d.s();
    }
}