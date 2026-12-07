package coil3.network.internal;

import coil3.network.c;
import coil3.network.o;
import coil3.network.q;
import coil3.request.p;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: utils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u000b\u0010\fJ2\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcoil3/network/internal/a;", "Lcoil3/network/c;", "<init>", "()V", "Lcoil3/network/q;", "cacheResponse", "Lcoil3/network/o;", "networkRequest", "Lcoil3/request/p;", "options", "Lcoil3/network/c$b;", "b", "(Lcoil3/network/q;Lcoil3/network/o;Lcoil3/request/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "networkResponse", "Lcoil3/network/c$c;", "a", "(Lcoil3/network/q;Lcoil3/network/o;Lcoil3/network/q;Lcoil3/request/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "coil-network-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a implements coil3.network.c {
    @Override // coil3.network.c
    @m
    public Object a(@m q qVar, @l o oVar, @l q qVar2, @l p pVar, @l Continuation<? super c.C0695c> continuation) {
        return (qVar2.d() != 304 || qVar == null) ? new c.C0695c(qVar2) : new c.C0695c(q.b(qVar2, 0, 0L, 0L, e.d(qVar.f(), qVar2.f()), null, null, 39, null));
    }

    @Override // coil3.network.c
    @m
    public Object b(@l q qVar, @l o oVar, @l p pVar, @l Continuation<? super c.b> continuation) {
        return new c.b(qVar);
    }
}