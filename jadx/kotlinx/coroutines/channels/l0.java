package kotlinx.coroutines.channels;

import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.internal.LowPriorityInOverloadResolution;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.channels.t;
import kotlinx.coroutines.e1;
import kotlinx.coroutines.internal.w0;

/* JADX INFO: compiled from: Channel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002J\u0010\u0010\u0003\u001a\u00028\u0000H¦@¢\u0006\u0004\b\u0003\u0010\u0004J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H¦@¢\u0006\u0004\b\u0006\u0010\u0004J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H&¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tH¦\u0002¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0010\u001a\u00020\u000f2\u0010\b\u0002\u0010\u000e\u001a\n\u0018\u00010\fj\u0004\u0018\u0001`\rH&¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0017¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0014H'¢\u0006\u0004\b\u0016\u0010\u0017J\u0011\u0010\u0018\u001a\u0004\u0018\u00018\u0000H\u0017¢\u0006\u0004\b\u0018\u0010\bJ\u0012\u0010\u0001\u001a\u0004\u0018\u00018\u0000H\u0097@¢\u0006\u0004\b\u0001\u0010\u0004R\u001a\u0010\u001c\u001a\u00020\u00158&X§\u0004¢\u0006\f\u0012\u0004\b\u001b\u0010\u0013\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001d\u001a\u00020\u00158&X§\u0004¢\u0006\f\u0012\u0004\b\u001e\u0010\u0013\u001a\u0004\b\u001d\u0010\u001aR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000\u001f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R \u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u001f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010!R\"\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u001f8VX\u0097\u0004¢\u0006\f\u0012\u0004\b&\u0010\u0013\u001a\u0004\b%\u0010!¨\u0006("}, d2 = {"Lkotlinx/coroutines/channels/l0;", "E", "", "X", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/channels/t;", "F", "B", "()Ljava/lang/Object;", "Lkotlinx/coroutines/channels/r;", "iterator", "()Lkotlinx/coroutines/channels/r;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "cause", "", "d", "(Ljava/util/concurrent/CancellationException;)V", "cancel", "()V", "", "", "i", "(Ljava/lang/Throwable;)Z", "poll", "J", "()Z", "isClosedForReceive$annotations", "isClosedForReceive", "isEmpty", "isEmpty$annotations", "Lkotlinx/coroutines/selects/g;", "U", "()Lkotlinx/coroutines/selects/g;", "onReceive", "q", "onReceiveCatching", "s", "getOnReceiveOrNull$annotations", "onReceiveOrNull", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface l0<E> {

    /* JADX INFO: compiled from: Channel.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: kotlinx.coroutines.channels.l0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Channel.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "kotlinx.coroutines.channels.ReceiveChannel$DefaultImpls", f = "Channel.kt", i = {}, l = {380}, m = "receiveOrNull", n = {}, s = {})
        static final class C1160a<E> extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            /* synthetic */ Object f109191a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f109192b;

            C1160a(Continuation<? super C1160a> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @qd.m
            public final Object invokeSuspend(@qd.l Object obj) {
                this.f109191a = obj;
                this.f109192b |= Integer.MIN_VALUE;
                return a.i(null, this);
            }
        }

        public static /* synthetic */ void b(l0 l0Var, CancellationException cancellationException, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i10 & 1) != 0) {
                cancellationException = null;
            }
            l0Var.d(cancellationException);
        }

        public static /* synthetic */ boolean c(l0 l0Var, Throwable th, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i10 & 1) != 0) {
                th = null;
            }
            return l0Var.i(th);
        }

        @qd.l
        public static <E> kotlinx.coroutines.selects.g<E> d(@qd.l l0<? extends E> l0Var) {
            Intrinsics.n(l0Var, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel<E of kotlinx.coroutines.channels.ReceiveChannel>");
            return ((n) l0Var).s();
        }

        @Deprecated(level = DeprecationLevel.ERROR, message = "Deprecated in favor of onReceiveCatching extension", replaceWith = @ReplaceWith(expression = "onReceiveCatching", imports = {}))
        public static /* synthetic */ void e() {
        }

        @e1
        public static /* synthetic */ void f() {
        }

        @a2
        public static /* synthetic */ void g() {
        }

        @Deprecated(level = DeprecationLevel.ERROR, message = "Deprecated in the favour of 'tryReceive'. Please note that the provided replacement does not rethrow channel's close cause as 'poll' did, for the precise replacement please refer to the 'poll' documentation", replaceWith = @ReplaceWith(expression = "tryReceive().getOrNull()", imports = {}))
        @qd.m
        public static <E> E h(@qd.l l0<? extends E> l0Var) throws Throwable {
            E e10 = (E) l0Var.B();
            if (!(e10 instanceof t.c)) {
                t.i(e10);
                return e10;
            }
            Throwable thF = t.f(e10);
            if (thF == null) {
                return null;
            }
            w0.o(thF);
            throw thF;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Deprecated(level = DeprecationLevel.ERROR, message = "Deprecated in favor of 'receiveCatching'. Please note that the provided replacement does not rethrow channel's close cause as 'receiveOrNull' did, for the detailed replacement please refer to the 'receiveOrNull' documentation", replaceWith = @ReplaceWith(expression = "receiveCatching().getOrNull()", imports = {}))
        @LowPriorityInOverloadResolution
        @qd.m
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static <E> Object i(@qd.l l0<? extends E> l0Var, @qd.l Continuation<? super E> continuation) throws Throwable {
            C1160a c1160a;
            Object objF;
            if (continuation instanceof C1160a) {
                c1160a = (C1160a) continuation;
                int i10 = c1160a.f109192b;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c1160a.f109192b = i10 - Integer.MIN_VALUE;
                } else {
                    c1160a = new C1160a(continuation);
                }
            }
            Object obj = c1160a.f109191a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = c1160a.f109192b;
            if (i11 == 0) {
                ResultKt.n(obj);
                c1160a.f109192b = 1;
                objF = l0Var.F(c1160a);
                if (objF == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                objF = ((t) obj).o();
            }
            return t.h(objF);
        }
    }

    @qd.l
    Object B();

    @Deprecated(level = DeprecationLevel.ERROR, message = "Deprecated in favor of 'receiveCatching'. Please note that the provided replacement does not rethrow channel's close cause as 'receiveOrNull' did, for the detailed replacement please refer to the 'receiveOrNull' documentation", replaceWith = @ReplaceWith(expression = "receiveCatching().getOrNull()", imports = {}))
    @LowPriorityInOverloadResolution
    @qd.m
    Object E(@qd.l Continuation<? super E> continuation);

    @qd.m
    Object F(@qd.l Continuation<? super t<? extends E>> continuation);

    boolean J();

    @qd.l
    kotlinx.coroutines.selects.g<E> U();

    @qd.m
    Object X(@qd.l Continuation<? super E> continuation);

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    /* synthetic */ void cancel();

    void d(@qd.m CancellationException cancellationException);

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    /* synthetic */ boolean i(Throwable th);

    boolean isEmpty();

    @qd.l
    r<E> iterator();

    @Deprecated(level = DeprecationLevel.ERROR, message = "Deprecated in the favour of 'tryReceive'. Please note that the provided replacement does not rethrow channel's close cause as 'poll' did, for the precise replacement please refer to the 'poll' documentation", replaceWith = @ReplaceWith(expression = "tryReceive().getOrNull()", imports = {}))
    @qd.m
    E poll();

    @qd.l
    kotlinx.coroutines.selects.g<t<E>> q();

    @qd.l
    kotlinx.coroutines.selects.g<E> s();
}