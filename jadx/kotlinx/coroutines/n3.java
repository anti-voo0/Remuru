package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: ThreadContextElement.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0017\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00028\u0000H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lkotlinx/coroutines/n3;", "S", "Lkotlin/coroutines/CoroutineContext$Element;", "Lkotlin/coroutines/CoroutineContext;", "context", "E0", "(Lkotlin/coroutines/CoroutineContext;)Ljava/lang/Object;", "oldState", "", "D", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface n3<S> extends CoroutineContext.Element {

    /* JADX INFO: compiled from: ThreadContextElement.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        public static <S, R> R a(@qd.l n3<S> n3Var, R r10, @qd.l Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
            return (R) CoroutineContext.Element.DefaultImpls.a(n3Var, r10, function2);
        }

        @qd.m
        public static <S, E extends CoroutineContext.Element> E b(@qd.l n3<S> n3Var, @qd.l CoroutineContext.Key<E> key) {
            return (E) CoroutineContext.Element.DefaultImpls.b(n3Var, key);
        }

        @qd.l
        public static <S> CoroutineContext c(@qd.l n3<S> n3Var, @qd.l CoroutineContext.Key<?> key) {
            return CoroutineContext.Element.DefaultImpls.c(n3Var, key);
        }

        @qd.l
        public static <S> CoroutineContext d(@qd.l n3<S> n3Var, @qd.l CoroutineContext coroutineContext) {
            return CoroutineContext.Element.DefaultImpls.d(n3Var, coroutineContext);
        }
    }

    void D(@qd.l CoroutineContext coroutineContext, S s10);

    S E0(@qd.l CoroutineContext coroutineContext);
}