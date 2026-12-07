package kotlinx.coroutines.flow.internal;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.channels.m0;
import kotlinx.coroutines.h2;

/* JADX INFO: compiled from: SendingCollector.kt */
/* JADX INFO: loaded from: classes7.dex */
@h2
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lkotlinx/coroutines/flow/internal/y;", "T", "Lkotlinx/coroutines/flow/j;", "Lkotlinx/coroutines/channels/m0;", "channel", "<init>", "(Lkotlinx/coroutines/channels/m0;)V", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lkotlinx/coroutines/channels/m0;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class y<T> implements kotlinx.coroutines.flow.j<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final m0<T> f109965a;

    /* JADX WARN: Multi-variable type inference failed */
    public y(@qd.l m0<? super T> m0Var) {
        this.f109965a = m0Var;
    }

    @Override // kotlinx.coroutines.flow.j
    @qd.m
    public Object emit(T t10, @qd.l Continuation<? super Unit> continuation) {
        Object objR0 = this.f109965a.r0(t10, continuation);
        return objR0 == CoroutineSingletons.COROUTINE_SUSPENDED ? objR0 : Unit.f107790a;
    }
}