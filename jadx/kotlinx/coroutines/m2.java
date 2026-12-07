package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.SubclassOptInRequired;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: Job.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bg\u0018\u0000 82\u00020\u0001:\u00019J\u0013\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H'¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\n2\u0010\b\u0002\u0010\t\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u0003H&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0017¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0010\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u000fH'¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H'¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\nH¦@¢\u0006\u0004\b\u0017\u0010\u0018J8\u0010\u001f\u001a\u00020\u001e2'\u0010\u001d\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0019j\u0002`\u001cH&¢\u0006\u0004\b\u001f\u0010 JL\u0010#\u001a\u00020\u001e2\b\b\u0002\u0010!\u001a\u00020\u00062\b\b\u0002\u0010\"\u001a\u00020\u00062'\u0010\u001d\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0019j\u0002`\u001cH'¢\u0006\u0004\b#\u0010$J\u0018\u0010&\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\u0000H\u0097\u0002¢\u0006\u0004\b&\u0010'R\u001c\u0010+\u001a\u0004\u0018\u00010\u00008&X§\u0004¢\u0006\f\u0012\u0004\b*\u0010\u000e\u001a\u0004\b(\u0010)R\u0014\u0010,\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b,\u0010\bR\u0014\u0010.\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b-\u0010\bR\u0014\u0010/\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b/\u0010\bR\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u0000008&X¦\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u0014\u00107\u001a\u0002048&X¦\u0004¢\u0006\u0006\u001a\u0004\b5\u00106¨\u0006:"}, d2 = {"Lkotlinx/coroutines/m2;", "Lkotlin/coroutines/CoroutineContext$Element;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "f0", "()Ljava/util/concurrent/CancellationException;", "", "start", "()Z", "cause", "", "d", "(Ljava/util/concurrent/CancellationException;)V", "cancel", "()V", "", "i", "(Ljava/lang/Throwable;)Z", "Lkotlinx/coroutines/w;", "child", "Lkotlinx/coroutines/u;", "W", "(Lkotlinx/coroutines/w;)Lkotlinx/coroutines/u;", "o0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "Lkotlinx/coroutines/CompletionHandler;", "handler", "Lkotlinx/coroutines/m1;", "A", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/m1;", "onCancelling", "invokeImmediately", "e0", "(ZZLkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/m1;", "other", "x", "(Lkotlinx/coroutines/m2;)Lkotlinx/coroutines/m2;", "getParent", "()Lkotlinx/coroutines/m2;", "getParent$annotations", "parent", "isActive", "o", "isCompleted", "isCancelled", "Lkotlin/sequences/Sequence;", "b0", "()Lkotlin/sequences/Sequence;", "children", "Lkotlinx/coroutines/selects/e;", "R", "()Lkotlinx/coroutines/selects/e;", "onJoin", "Z1", "b", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SubclassOptInRequired(markerClass = i2.class)
public interface m2 extends CoroutineContext.Element {

    @qd.l
    public static final b Z1 = b.f110535a;

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        public static /* synthetic */ void b(m2 m2Var, CancellationException cancellationException, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i10 & 1) != 0) {
                cancellationException = null;
            }
            m2Var.d(cancellationException);
        }

        public static /* synthetic */ boolean c(m2 m2Var, Throwable th, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i10 & 1) != 0) {
                th = null;
            }
            return m2Var.i(th);
        }

        public static <R> R d(@qd.l m2 m2Var, R r10, @qd.l Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
            return (R) CoroutineContext.Element.DefaultImpls.a(m2Var, r10, function2);
        }

        @qd.m
        public static <E extends CoroutineContext.Element> E e(@qd.l m2 m2Var, @qd.l CoroutineContext.Key<E> key) {
            return (E) CoroutineContext.Element.DefaultImpls.b(m2Var, key);
        }

        @a2
        public static /* synthetic */ void f() {
        }

        public static /* synthetic */ m1 g(m2 m2Var, boolean z10, boolean z11, Function1 function1, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invokeOnCompletion");
            }
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            if ((i10 & 2) != 0) {
                z11 = true;
            }
            return m2Var.e0(z10, z11, function1);
        }

        @qd.l
        public static CoroutineContext h(@qd.l m2 m2Var, @qd.l CoroutineContext.Key<?> key) {
            return CoroutineContext.Element.DefaultImpls.c(m2Var, key);
        }

        @qd.l
        public static CoroutineContext i(@qd.l m2 m2Var, @qd.l CoroutineContext coroutineContext) {
            return CoroutineContext.Element.DefaultImpls.d(m2Var, coroutineContext);
        }

        @Deprecated(level = DeprecationLevel.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
        @qd.l
        public static m2 j(@qd.l m2 m2Var, @qd.l m2 m2Var2) {
            return m2Var2;
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lkotlinx/coroutines/m2$b;", "Lkotlin/coroutines/CoroutineContext$Key;", "Lkotlinx/coroutines/m2;", "<init>", "()V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b implements CoroutineContext.Key<m2> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ b f110535a = new b();

        private b() {
        }
    }

    @qd.l
    m1 A(@qd.l Function1<? super Throwable, Unit> function1);

    @qd.l
    kotlinx.coroutines.selects.e R();

    @h2
    @qd.l
    u W(@qd.l w wVar);

    @qd.l
    Sequence<m2> b0();

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    /* synthetic */ void cancel();

    void d(@qd.m CancellationException cancellationException);

    @h2
    @qd.l
    m1 e0(boolean z10, boolean z11, @qd.l Function1<? super Throwable, Unit> function1);

    @h2
    @qd.l
    CancellationException f0();

    @qd.m
    m2 getParent();

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    /* synthetic */ boolean i(Throwable th);

    boolean isActive();

    boolean isCancelled();

    boolean o();

    @qd.m
    Object o0(@qd.l Continuation<? super Unit> continuation);

    boolean start();

    @Deprecated(level = DeprecationLevel.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
    @qd.l
    m2 x(@qd.l m2 m2Var);
}