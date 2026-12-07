package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: CoroutineExceptionHandler.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u0000 \t2\u00020\u0001:\u0001\nJ\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lkotlinx/coroutines/n0;", "Lkotlin/coroutines/CoroutineContext$Element;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "L", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "Y1", "b", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface n0 extends CoroutineContext.Element {

    @qd.l
    public static final b Y1 = b.f110536a;

    /* JADX INFO: compiled from: CoroutineExceptionHandler.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        public static <R> R a(@qd.l n0 n0Var, R r10, @qd.l Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
            return (R) CoroutineContext.Element.DefaultImpls.a(n0Var, r10, function2);
        }

        @qd.m
        public static <E extends CoroutineContext.Element> E b(@qd.l n0 n0Var, @qd.l CoroutineContext.Key<E> key) {
            return (E) CoroutineContext.Element.DefaultImpls.b(n0Var, key);
        }

        @qd.l
        public static CoroutineContext c(@qd.l n0 n0Var, @qd.l CoroutineContext.Key<?> key) {
            return CoroutineContext.Element.DefaultImpls.c(n0Var, key);
        }

        @qd.l
        public static CoroutineContext d(@qd.l n0 n0Var, @qd.l CoroutineContext coroutineContext) {
            return CoroutineContext.Element.DefaultImpls.d(n0Var, coroutineContext);
        }
    }

    /* JADX INFO: compiled from: CoroutineExceptionHandler.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lkotlinx/coroutines/n0$b;", "Lkotlin/coroutines/CoroutineContext$Key;", "Lkotlinx/coroutines/n0;", "<init>", "()V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b implements CoroutineContext.Key<n0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ b f110536a = new b();

        private b() {
        }
    }

    void L(@qd.l CoroutineContext coroutineContext, @qd.l Throwable th);
}