package kotlinx.coroutines.channels;

import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.channels.m0;

/* JADX INFO: compiled from: BroadcastChannel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Deprecated(level = DeprecationLevel.ERROR, message = "ConflatedBroadcastChannel is deprecated in the favour of SharedFlow and is no longer supported")
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0017\b\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\t\b\u0016¢\u0006\u0004\b\u0005\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0004\b\u0005\u0010\tJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0096\u0001¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u000e\u0010\u000f\u001a\n\u0018\u00010\rj\u0004\u0018\u0001`\u000eH\u0096\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u000f\u001a\u0004\u0018\u00010\u0013H\u0097\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0017\u001a\u00020\u00142\b\u0010\u000f\u001a\u0004\u0018\u00010\u0013H\u0096\u0001¢\u0006\u0004\b\u0017\u0010\u0016J5\u0010\u001c\u001a\u00020\u00102#\u0010\u001b\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0013¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u0018H\u0096\u0001¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0011\u0010\b\u001a\u00028\u00008F¢\u0006\u0006\u001a\u0004\b\u001e\u0010 R\u0013\u0010\"\u001a\u0004\u0018\u00018\u00008F¢\u0006\u0006\u001a\u0004\b!\u0010 R\u000b\u0010#\u001a\u00020\u00148\u0016X\u0097\u0005R\u001d\u0010&\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000%0$8\u0016X\u0096\u0005¨\u0006'"}, d2 = {"Lkotlinx/coroutines/channels/c0;", "E", "Lkotlinx/coroutines/channels/d;", "Lkotlinx/coroutines/channels/e;", "broadcast", "<init>", "(Lkotlinx/coroutines/channels/e;)V", "()V", "value", "(Ljava/lang/Object;)V", "Lkotlinx/coroutines/channels/l0;", "l", "()Lkotlinx/coroutines/channels/l0;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "cause", "", "d", "(Ljava/util/concurrent/CancellationException;)V", "", "", "i", "(Ljava/lang/Throwable;)Z", "i0", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "handler", "m", "(Lkotlin/jvm/functions/Function1;)V", "a", "Lkotlinx/coroutines/channels/e;", "()Ljava/lang/Object;", "b", "valueOrNull", "isClosedForSend", "Lkotlinx/coroutines/selects/i;", "Lkotlinx/coroutines/channels/m0;", "onSend", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@b3
public final class c0<E> implements d<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final e<E> f109151a;

    private c0(e<E> eVar) {
        this.f109151a = eVar;
    }

    @Override // kotlinx.coroutines.channels.m0
    public boolean I() {
        return this.f109151a.I();
    }

    public final E a() {
        return this.f109151a.F2();
    }

    @qd.m
    public final E b() {
        return this.f109151a.H2();
    }

    @Override // kotlinx.coroutines.channels.d
    public void d(@qd.m CancellationException cancellationException) {
        this.f109151a.b0(cancellationException);
    }

    @Override // kotlinx.coroutines.channels.d
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility only")
    public boolean i(Throwable th) {
        return this.f109151a.b0(th);
    }

    @Override // kotlinx.coroutines.channels.m0
    public boolean i0(@qd.m Throwable th) {
        return this.f109151a.i0(th);
    }

    @Override // kotlinx.coroutines.channels.m0
    @qd.l
    public kotlinx.coroutines.selects.i<E, m0<E>> j() {
        return this.f109151a.j();
    }

    @Override // kotlinx.coroutines.channels.d
    @qd.l
    public l0<E> l() {
        return this.f109151a.l();
    }

    @Override // kotlinx.coroutines.channels.m0
    public void m(@qd.l Function1<? super Throwable, Unit> function1) {
        this.f109151a.m(function1);
    }

    @Override // kotlinx.coroutines.channels.m0
    @qd.l
    public Object n(E e10) {
        return this.f109151a.n(e10);
    }

    @Override // kotlinx.coroutines.channels.m0
    @Deprecated(level = DeprecationLevel.ERROR, message = "Deprecated in the favour of 'trySend' method", replaceWith = @ReplaceWith(expression = "trySend(element).isSuccess", imports = {}))
    public boolean offer(E e10) {
        e<E> eVar = this.f109151a;
        eVar.getClass();
        return m0.a.c(eVar, e10);
    }

    @Override // kotlinx.coroutines.channels.m0
    @qd.m
    public Object r0(E e10, @qd.l Continuation<? super Unit> continuation) {
        return this.f109151a.r0(e10, continuation);
    }

    public c0() {
        this(new e(-1));
    }

    public c0(E e10) {
        this();
        n(e10);
    }
}