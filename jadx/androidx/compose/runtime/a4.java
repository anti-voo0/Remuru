package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: MonotonicFrameClock.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010J9\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00028\u00000\u0003H¦@¢\u0006\u0004\b\t\u0010\nR\u0018\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/a4;", "Lkotlin/coroutines/CoroutineContext$Element;", "R", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "frameTimeNanos", "onFrame", "z", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/coroutines/CoroutineContext$Key;", "getKey", "()Lkotlin/coroutines/CoroutineContext$Key;", "key", "K", "b", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface a4 extends CoroutineContext.Element {

    @qd.l
    public static final b K = b.f29556a;

    /* JADX INFO: compiled from: MonotonicFrameClock.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        public static <R> R a(@qd.l a4 a4Var, R r10, @qd.l Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
            return (R) CoroutineContext.Element.DefaultImpls.a(a4Var, r10, function2);
        }

        @qd.m
        public static <E extends CoroutineContext.Element> E b(@qd.l a4 a4Var, @qd.l CoroutineContext.Key<E> key) {
            return (E) CoroutineContext.Element.DefaultImpls.b(a4Var, key);
        }

        @qd.l
        @Deprecated
        public static CoroutineContext.Key<?> c(@qd.l a4 a4Var) {
            return a4.k0(a4Var);
        }

        @qd.l
        public static CoroutineContext d(@qd.l a4 a4Var, @qd.l CoroutineContext.Key<?> key) {
            return CoroutineContext.Element.DefaultImpls.c(a4Var, key);
        }

        @qd.l
        public static CoroutineContext e(@qd.l a4 a4Var, @qd.l CoroutineContext coroutineContext) {
            return CoroutineContext.Element.DefaultImpls.d(a4Var, coroutineContext);
        }
    }

    /* JADX INFO: compiled from: MonotonicFrameClock.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/runtime/a4$b;", "Lkotlin/coroutines/CoroutineContext$Key;", "Landroidx/compose/runtime/a4;", "<init>", "()V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements CoroutineContext.Key<a4> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ b f29556a = new b();

        private b() {
        }
    }

    static CoroutineContext.Key k0(a4 a4Var) {
        a4Var.getClass();
        return K;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    @qd.l
    default CoroutineContext.Key<?> getKey() {
        return K;
    }

    @qd.m
    <R> Object z(@qd.l Function1<? super Long, ? extends R> function1, @qd.l Continuation<? super R> continuation);
}