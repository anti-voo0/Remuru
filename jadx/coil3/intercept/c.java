package coil3.intercept;

import coil3.request.f;
import coil3.size.i;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: Interceptor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001:\u0001\u0005J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcoil3/intercept/c;", "", "Lcoil3/intercept/c$a;", "chain", "Lcoil3/request/l;", "a", "(Lcoil3/intercept/c$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface c {

    /* JADX INFO: compiled from: Interceptor.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nH¦@¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, d2 = {"Lcoil3/intercept/c$a;", "", "Lcoil3/request/f;", "request", "c", "(Lcoil3/request/f;)Lcoil3/intercept/c$a;", "Lcoil3/size/i;", "size", "b", "(Lcoil3/size/i;)Lcoil3/intercept/c$a;", "Lcoil3/request/l;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRequest", "()Lcoil3/request/f;", "m", "()Lcoil3/size/i;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface a {
        @m
        Object a(@l Continuation<? super coil3.request.l> continuation);

        @l
        a b(@l i iVar);

        @l
        a c(@l f fVar);

        @l
        f getRequest();

        @l
        i m();
    }

    @m
    Object a(@l a aVar, @l Continuation<? super coil3.request.l> continuation);
}