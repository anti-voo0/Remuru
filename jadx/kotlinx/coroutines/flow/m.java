package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: Channels.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a.\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006\u001a6\u0010\t\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\t\u0010\n\u001a#\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\f\u0010\r\u001a#\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u000e\u0010\r\u001a+\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"T", "Lkotlinx/coroutines/flow/j;", "Lkotlinx/coroutines/channels/l0;", "channel", "", "c", "(Lkotlinx/coroutines/flow/j;Lkotlinx/coroutines/channels/l0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "consume", "d", "(Lkotlinx/coroutines/flow/j;Lkotlinx/coroutines/channels/l0;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/flow/i;", "f", "(Lkotlinx/coroutines/channels/l0;)Lkotlinx/coroutines/flow/i;", "b", "Lkotlinx/coroutines/r0;", "scope", "e", "(Lkotlinx/coroutines/flow/i;Lkotlinx/coroutines/r0;)Lkotlinx/coroutines/channels/l0;", "kotlinx-coroutines-core"}, k = 5, mv = {2, 0, 0}, xi = 48, xs = "kotlinx/coroutines/flow/FlowKt")
final /* synthetic */ class m {

    /* JADX INFO: compiled from: Channels.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ChannelsKt", f = "Channels.kt", i = {0, 0, 0, 1, 1, 1}, l = {32, 33}, m = "emitAllImpl$FlowKt__ChannelsKt", n = {"$this$emitAllImpl", "channel", "consume", "$this$emitAllImpl", "channel", "consume"}, s = {"L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0"})
    static final class a<T> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f110043a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f110044b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f110045c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f110046d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f110047e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f110048f;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f110047e = obj;
            this.f110048f |= Integer.MIN_VALUE;
            return m.d(null, null, false, this);
        }
    }

    @qd.l
    public static final <T> i<T> b(@qd.l kotlinx.coroutines.channels.l0<? extends T> l0Var) {
        return new e(l0Var, true, null, 0, null, 28, null);
    }

    @qd.m
    public static final <T> Object c(@qd.l j<? super T> jVar, @qd.l kotlinx.coroutines.channels.l0<? extends T> l0Var, @qd.l Continuation<? super Unit> continuation) throws Throwable {
        Object objD = d(jVar, l0Var, true, continuation);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008f, code lost:
    
        if (r2.emit(r9, r0) == r1) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007d A[Catch: all -> 0x003a, TRY_LEAVE, TryCatch #0 {all -> 0x003a, blocks: (B:13:0x0034, B:24:0x0060, B:28:0x0075, B:30:0x007d, B:20:0x0052, B:23:0x005c), top: B:42:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x008f -> B:14:0x0037). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object d(j<? super T> jVar, kotlinx.coroutines.channels.l0<? extends T> l0Var, boolean z10, Continuation<? super Unit> continuation) throws Throwable {
        a aVar;
        kotlinx.coroutines.channels.r it;
        kotlinx.coroutines.channels.r rVar;
        j<? super T> jVar2;
        Object objC;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f110048f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f110048f = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object obj = aVar.f110047e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f110048f;
        try {
            if (i11 == 0) {
                ResultKt.n(obj);
                w.b(jVar);
                it = l0Var.iterator();
                aVar.f110043a = jVar;
                aVar.f110044b = l0Var;
                aVar.f110045c = it;
                aVar.f110046d = z10;
                aVar.f110048f = 1;
                objC = it.c(aVar);
                if (objC != coroutineSingletons) {
                }
            } else if (i11 == 1) {
                z10 = aVar.f110046d;
                rVar = (kotlinx.coroutines.channels.r) aVar.f110045c;
                l0Var = (kotlinx.coroutines.channels.l0) aVar.f110044b;
                jVar2 = (j) aVar.f110043a;
                ResultKt.n(obj);
                if (((Boolean) obj).booleanValue()) {
                }
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z10 = aVar.f110046d;
                rVar = (kotlinx.coroutines.channels.r) aVar.f110045c;
                l0Var = (kotlinx.coroutines.channels.l0) aVar.f110044b;
                jVar2 = (j) aVar.f110043a;
                ResultKt.n(obj);
                it = rVar;
                jVar = jVar2;
                aVar.f110043a = jVar;
                aVar.f110044b = l0Var;
                aVar.f110045c = it;
                aVar.f110046d = z10;
                aVar.f110048f = 1;
                objC = it.c(aVar);
                if (objC != coroutineSingletons) {
                    return coroutineSingletons;
                }
                jVar2 = jVar;
                rVar = it;
                obj = objC;
                if (((Boolean) obj).booleanValue()) {
                    if (z10) {
                        kotlinx.coroutines.channels.v.b(l0Var, null);
                    }
                    return Unit.f107790a;
                }
                Object next = rVar.next();
                aVar.f110043a = jVar2;
                aVar.f110044b = l0Var;
                aVar.f110045c = rVar;
                aVar.f110046d = z10;
                aVar.f110048f = 2;
            }
        } finally {
        }
    }

    @qd.l
    public static final <T> kotlinx.coroutines.channels.l0<T> e(@qd.l i<? extends T> iVar, @qd.l kotlinx.coroutines.r0 r0Var) {
        return kotlinx.coroutines.flow.internal.e.b(iVar).m(r0Var);
    }

    @qd.l
    public static final <T> i<T> f(@qd.l kotlinx.coroutines.channels.l0<? extends T> l0Var) {
        return new e(l0Var, false, null, 0, null, 28, null);
    }
}