package kotlinx.coroutines;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.SubclassOptInRequired;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Deferred.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002J\u0010\u0010\u0003\u001a\u00028\u0000H¦@¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00028\u0000H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0007H'¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lkotlinx/coroutines/z0;", "T", "Lkotlinx/coroutines/m2;", "f", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "r", "()Ljava/lang/Object;", "", "d0", "()Ljava/lang/Throwable;", "Lkotlinx/coroutines/selects/g;", "n0", "()Lkotlinx/coroutines/selects/g;", "onAwait", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SubclassOptInRequired(markerClass = i2.class)
public interface z0<T> extends m2 {

    /* JADX INFO: compiled from: Deferred.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        public static <T, R> R b(@qd.l z0<? extends T> z0Var, R r10, @qd.l Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
            return (R) CoroutineContext.Element.DefaultImpls.a(z0Var, r10, function2);
        }

        @qd.m
        public static <T, E extends CoroutineContext.Element> E c(@qd.l z0<? extends T> z0Var, @qd.l CoroutineContext.Key<E> key) {
            return (E) CoroutineContext.Element.DefaultImpls.b(z0Var, key);
        }

        @qd.l
        public static <T> CoroutineContext d(@qd.l z0<? extends T> z0Var, @qd.l CoroutineContext.Key<?> key) {
            return CoroutineContext.Element.DefaultImpls.c(z0Var, key);
        }

        @qd.l
        public static <T> CoroutineContext e(@qd.l z0<? extends T> z0Var, @qd.l CoroutineContext coroutineContext) {
            return CoroutineContext.Element.DefaultImpls.d(z0Var, coroutineContext);
        }

        @Deprecated(level = DeprecationLevel.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
        @qd.l
        public static <T> m2 f(@qd.l z0<? extends T> z0Var, @qd.l m2 m2Var) {
            return m2Var;
        }
    }

    @qd.m
    @a2
    Throwable d0();

    @qd.m
    Object f(@qd.l Continuation<? super T> continuation);

    @qd.l
    kotlinx.coroutines.selects.g<T> n0();

    @a2
    T r();
}