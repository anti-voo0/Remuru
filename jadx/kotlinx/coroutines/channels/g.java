package kotlinx.coroutines.channels;

import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.JobCancellationException;
import kotlinx.coroutines.channels.m0;
import kotlinx.coroutines.m2;
import kotlinx.coroutines.s2;

/* JADX INFO: compiled from: Broadcast.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0012\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00028\u00000\u00042\b\u0012\u0004\u0012\u00028\u00000\u0005B%\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0096\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ5\u0010\u0016\u001a\u00020\u00032#\u0010\u0015\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00030\u0010H\u0096\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0011H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001c\u001a\u00020\u00032\u000e\u0010\u0014\u001a\n\u0018\u00010\u001aj\u0004\u0018\u0001`\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u0003H\u0014¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\tH\u0014¢\u0006\u0004\b$\u0010%J\u0019\u0010&\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b&\u0010\u0019R \u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001c\u0010'\u001a\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00000,8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u000b\u00100\u001a\u00020\t8\u0016X\u0097\u0005R\u001d\u00102\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000,018\u0016X\u0096\u0005¨\u00063"}, d2 = {"Lkotlinx/coroutines/channels/g;", "E", "Lkotlinx/coroutines/a;", "", "Lkotlinx/coroutines/channels/j0;", "Lkotlinx/coroutines/channels/d;", "Lkotlin/coroutines/CoroutineContext;", "parentContext", "_channel", "", "active", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/channels/d;Z)V", "Lkotlinx/coroutines/channels/l0;", "l", "()Lkotlinx/coroutines/channels/l0;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "cause", "handler", "m", "(Lkotlin/jvm/functions/Function1;)V", "i", "(Ljava/lang/Throwable;)Z", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "d", "(Ljava/util/concurrent/CancellationException;)V", "I0", "(Ljava/lang/Throwable;)V", "value", "g2", "(Lkotlin/Unit;)V", "handled", "c2", "(Ljava/lang/Throwable;Z)V", "i0", "Lkotlinx/coroutines/channels/d;", "f2", "()Lkotlinx/coroutines/channels/d;", "isActive", "()Z", "Lkotlinx/coroutines/channels/m0;", "c", "()Lkotlinx/coroutines/channels/m0;", "channel", "isClosedForSend", "Lkotlinx/coroutines/selects/i;", "onSend", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBroadcast.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Broadcast.kt\nkotlinx/coroutines/channels/BroadcastCoroutine\n+ 2 JobSupport.kt\nkotlinx/coroutines/JobSupport\n*L\n1#1,124:1\n732#2,3:125\n732#2,3:128\n*S KotlinDebug\n*F\n+ 1 Broadcast.kt\nkotlinx/coroutines/channels/BroadcastCoroutine\n*L\n73#1:125,3\n79#1:128,3\n*E\n"})
class g<E> extends kotlinx.coroutines.a<Unit> implements j0<E>, d<E> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final d<E> f109175d;

    public g(@qd.l CoroutineContext coroutineContext, @qd.l d<E> dVar, boolean z10) {
        super(coroutineContext, false, z10);
        this.f109175d = dVar;
        n1((m2) coroutineContext.e(m2.Z1));
    }

    @Override // kotlinx.coroutines.channels.m0
    public boolean I() {
        return this.f109175d.I();
    }

    @Override // kotlinx.coroutines.s2
    public void I0(@qd.l Throwable th) throws Throwable {
        CancellationException cancellationExceptionS1 = s2.S1(this, th, null, 1, null);
        this.f109175d.d(cancellationExceptionS1);
        H0(cancellationExceptionS1);
    }

    @Override // kotlinx.coroutines.channels.j0
    @qd.l
    public m0<E> c() {
        return this;
    }

    @Override // kotlinx.coroutines.a
    protected void c2(@qd.l Throwable th, boolean z10) {
        if (this.f109175d.i0(th) || z10) {
            return;
        }
        kotlinx.coroutines.o0.b(getContext(), th);
    }

    @Override // kotlinx.coroutines.s2, kotlinx.coroutines.m2, kotlinx.coroutines.channels.d
    public final void d(@qd.m CancellationException cancellationException) throws Throwable {
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(L0(), null, this);
        }
        I0(cancellationException);
    }

    @qd.l
    protected final d<E> f2() {
        return this.f109175d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.a
    /* JADX INFO: renamed from: g2, reason: merged with bridge method [inline-methods] */
    public void d2(@qd.l Unit unit) {
        m0.a.a(this.f109175d, null, 1, null);
    }

    @Override // kotlinx.coroutines.s2, kotlinx.coroutines.m2, kotlinx.coroutines.channels.d
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public final /* synthetic */ boolean i(Throwable th) throws Throwable {
        if (th == null) {
            th = new JobCancellationException(L0(), null, this);
        }
        I0(th);
        return true;
    }

    @Override // kotlinx.coroutines.channels.m0
    public boolean i0(@qd.m Throwable th) {
        boolean zI0 = this.f109175d.i0(th);
        start();
        return zI0;
    }

    @Override // kotlinx.coroutines.a, kotlinx.coroutines.s2, kotlinx.coroutines.m2
    public boolean isActive() {
        return super.isActive();
    }

    @Override // kotlinx.coroutines.channels.m0
    @qd.l
    public kotlinx.coroutines.selects.i<E, m0<E>> j() {
        return this.f109175d.j();
    }

    @qd.l
    public l0<E> l() {
        return this.f109175d.l();
    }

    @Override // kotlinx.coroutines.channels.m0
    public void m(@qd.l Function1<? super Throwable, Unit> function1) {
        this.f109175d.m(function1);
    }

    @Override // kotlinx.coroutines.channels.m0
    @qd.l
    public Object n(E e10) {
        return this.f109175d.n(e10);
    }

    @Override // kotlinx.coroutines.channels.m0
    @Deprecated(level = DeprecationLevel.ERROR, message = "Deprecated in the favour of 'trySend' method", replaceWith = @ReplaceWith(expression = "trySend(element).isSuccess", imports = {}))
    public boolean offer(E e10) {
        return this.f109175d.offer(e10);
    }

    @Override // kotlinx.coroutines.channels.m0
    @qd.m
    public Object r0(E e10, @qd.l Continuation<? super Unit> continuation) {
        return this.f109175d.r0(e10, continuation);
    }
}