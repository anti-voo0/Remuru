package androidx.compose.foundation.interaction;

import androidx.compose.runtime.a9;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.h0;
import kotlinx.coroutines.flow.o0;

/* JADX INFO: compiled from: InteractionSource.kt */
/* JADX INFO: loaded from: classes.dex */
@a9
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Landroidx/compose/foundation/interaction/k;", "Landroidx/compose/foundation/interaction/j;", "<init>", "()V", "Landroidx/compose/foundation/interaction/g;", "interaction", "", "b", "(Landroidx/compose/foundation/interaction/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "a", "(Landroidx/compose/foundation/interaction/g;)Z", "Lkotlinx/coroutines/flow/h0;", "Lkotlinx/coroutines/flow/h0;", "d", "()Lkotlinx/coroutines/flow/h0;", "interactions", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class k implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final h0<g> f9610a = o0.b(0, 16, kotlinx.coroutines.channels.j.DROP_OLDEST, 1, null);

    @Override // androidx.compose.foundation.interaction.j
    public boolean a(@qd.l g gVar) {
        return this.f9610a.e(gVar);
    }

    @Override // androidx.compose.foundation.interaction.j
    @qd.m
    public Object b(@qd.l g gVar, @qd.l Continuation<? super Unit> continuation) {
        Object objEmit = this.f9610a.emit(gVar, continuation);
        return objEmit == CoroutineSingletons.COROUTINE_SUSPENDED ? objEmit : Unit.f107790a;
    }

    @Override // androidx.compose.foundation.interaction.h
    public kotlinx.coroutines.flow.i c() {
        return this.f9610a;
    }

    @qd.l
    public h0<g> d() {
        return this.f9610a;
    }
}