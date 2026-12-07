package kotlinx.coroutines.channels;

import kotlin.BuilderInference;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.d2;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.s0;
import kotlinx.coroutines.s2;
import kotlinx.coroutines.t0;

/* JADX INFO: compiled from: Broadcast.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000V\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a9\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u009d\u0001\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u0004\b\u0000\u0010\u0000*\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042-\b\u0002\u0010\u0013\u001a'\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\fj\u0004\u0018\u0001`\u00122/\b\u0001\u0010\u0019\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0014¢\u0006\u0002\b\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"E", "Lkotlinx/coroutines/channels/l0;", "", "capacity", "Lkotlinx/coroutines/t0;", "start", "Lkotlinx/coroutines/channels/d;", "c", "(Lkotlinx/coroutines/channels/l0;ILkotlinx/coroutines/t0;)Lkotlinx/coroutines/channels/d;", "Lkotlinx/coroutines/r0;", "Lkotlin/coroutines/CoroutineContext;", "context", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "cause", "", "Lkotlinx/coroutines/CompletionHandler;", "onCompletion", "Lkotlin/Function2;", "Lkotlinx/coroutines/channels/j0;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "b", "(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;ILkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/channels/d;", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBroadcast.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Broadcast.kt\nkotlinx/coroutines/channels/BroadcastKt\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,124:1\n46#2,4:125\n*S KotlinDebug\n*F\n+ 1 Broadcast.kt\nkotlinx/coroutines/channels/BroadcastKt\n*L\n21#1:125,4\n*E\n"})
public final class i {

    /* JADX INFO: compiled from: CoroutineExceptionHandler.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/o0$a", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/n0;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "L", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 Broadcast.kt\nkotlinx/coroutines/channels/BroadcastKt\n*L\n1#1,48:1\n21#2:49\n*E\n"})
    public static final class a extends AbstractCoroutineContextElement implements kotlinx.coroutines.n0 {
        public a(n0.b bVar) {
            super(bVar);
        }

        @Override // kotlinx.coroutines.n0
        public void L(CoroutineContext coroutineContext, Throwable th) {
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    /* JADX INFO: compiled from: Broadcast.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"E", "Lkotlinx/coroutines/channels/j0;", "", "<anonymous>", "(Lkotlinx/coroutines/channels/j0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "kotlinx.coroutines.channels.BroadcastKt$broadcast$2", f = "Broadcast.kt", i = {0, 1}, l = {26, 27}, m = "invokeSuspend", n = {"$this$broadcast", "$this$broadcast"}, s = {"L$0", "L$0"})
    static final class b<E> extends SuspendLambda implements Function2<j0<? super E>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f109182a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f109183b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f109184c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ l0<E> f109185d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(l0<? extends E> l0Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f109185d = l0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f109185d, continuation);
            bVar.f109184c = obj;
            return bVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0060, code lost:
        
            if (r4.r0(r7, r6) == r0) goto L20;
         */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0047  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0052  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0063  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0060 -> B:7:0x0017). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            j0 j0Var;
            r<E> it;
            j0 j0Var2;
            Object objC;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f109183b;
            if (i10 == 0) {
                ResultKt.n(obj);
                j0Var = (j0) this.f109184c;
                it = this.f109185d.iterator();
                this.f109184c = j0Var;
                this.f109182a = it;
                this.f109183b = 1;
                objC = it.c(this);
                if (objC != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (r) this.f109182a;
                j0Var2 = (j0) this.f109184c;
                ResultKt.n(obj);
                j0Var = j0Var2;
                this.f109184c = j0Var;
                this.f109182a = it;
                this.f109183b = 1;
                objC = it.c(this);
                if (objC != coroutineSingletons) {
                    j0Var2 = j0Var;
                    obj = objC;
                    if (((Boolean) obj).booleanValue()) {
                        return Unit.f107790a;
                    }
                    E next = it.next();
                    this.f109184c = j0Var2;
                    this.f109182a = it;
                    this.f109183b = 2;
                }
                return coroutineSingletons;
            }
            it = (r) this.f109182a;
            j0Var2 = (j0) this.f109184c;
            ResultKt.n(obj);
            if (((Boolean) obj).booleanValue()) {
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(j0<? super E> j0Var, Continuation<? super Unit> continuation) {
            return ((b) create(j0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public static Unit a(l0 l0Var, Throwable th) {
        x.a(l0Var, th);
        return Unit.f107790a;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "BroadcastChannel is deprecated in the favour of SharedFlow and is no longer supported")
    @qd.l
    @b3
    public static final <E> d<E> b(@qd.l r0 r0Var, @qd.l CoroutineContext coroutineContext, int i10, @qd.l t0 t0Var, @qd.m Function1<? super Throwable, Unit> function1, @qd.l @BuilderInference Function2<? super j0<? super E>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        CoroutineContext coroutineContextK = kotlinx.coroutines.k0.k(r0Var, coroutineContext);
        d dVarA = f.a(i10);
        g f0Var = t0Var.d() ? new f0(coroutineContextK, dVarA, function2) : new g(coroutineContextK, dVarA, true);
        if (function1 != null) {
            ((s2) f0Var).A(function1);
        }
        t0Var.c(function2, f0Var, (Continuation) f0Var);
        return (d<E>) f0Var;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "BroadcastChannel is deprecated in the favour of SharedFlow and is no longer supported")
    @qd.l
    @b3
    public static final <E> d<E> c(@qd.l final l0<? extends E> l0Var, int i10, @qd.l t0 t0Var) {
        return d(s0.m(s0.m(d2.f109322a, j1.g()), new a((CoroutineContext.Key) kotlinx.coroutines.n0.Y1)), null, i10, t0Var, new Function1() { // from class: kotlinx.coroutines.channels.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                x.a(l0Var, (Throwable) obj);
                return Unit.f107790a;
            }
        }, new b(l0Var, null), 1, null);
    }

    public static /* synthetic */ d d(r0 r0Var, CoroutineContext coroutineContext, int i10, t0 t0Var, Function1 function1, Function2 function2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.f108033a;
        }
        if ((i11 & 2) != 0) {
            i10 = 1;
        }
        if ((i11 & 4) != 0) {
            t0Var = t0.LAZY;
        }
        if ((i11 & 8) != 0) {
            function1 = null;
        }
        t0 t0Var2 = t0Var;
        return b(r0Var, coroutineContext, i10, t0Var2, function1, function2);
    }

    public static /* synthetic */ d e(l0 l0Var, int i10, t0 t0Var, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 1;
        }
        if ((i11 & 2) != 0) {
            t0Var = t0.LAZY;
        }
        return c(l0Var, i10, t0Var);
    }

    private static final Unit f(l0 l0Var, Throwable th) {
        x.a(l0Var, th);
        return Unit.f107790a;
    }
}