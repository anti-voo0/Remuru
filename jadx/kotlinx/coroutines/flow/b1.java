package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Share.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002BD\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012-\u0010\t\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004¢\u0006\u0002\b\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR;\u0010\t\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004¢\u0006\u0002\b\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lkotlinx/coroutines/flow/b1;", "T", "Lkotlinx/coroutines/flow/j;", "collector", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "action", "<init>", "(Lkotlinx/coroutines/flow/j;Lkotlin/jvm/functions/Function2;)V", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/flow/j;", "b", "Lkotlin/jvm/functions/Function2;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nShare.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Share.kt\nkotlinx/coroutines/flow/SubscribedFlowCollector\n+ 2 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n*L\n1#1,425:1\n326#2:426\n*S KotlinDebug\n*F\n+ 1 Share.kt\nkotlinx/coroutines/flow/SubscribedFlowCollector\n*L\n416#1:426\n*E\n"})
public final class b1<T> implements j<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final j<T> f109446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function2<j<? super T>, Continuation<? super Unit>, Object> f109447b;

    /* JADX INFO: compiled from: Share.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.flow.SubscribedFlowCollector", f = "Share.kt", i = {0, 0}, l = {418, 422}, m = "onSubscription", n = {"this", "safeCollector"}, s = {"L$0", "L$1"})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f109448a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f109449b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f109450c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ b1<T> f109451d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f109452e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(b1<T> b1Var, Continuation<? super a> continuation) {
            super(continuation);
            this.f109451d = b1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f109450c = obj;
            this.f109452e |= Integer.MIN_VALUE;
            return this.f109451d.a(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b1(@qd.l j<? super T> jVar, @qd.l Function2<? super j<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        this.f109446a = jVar;
        this.f109447b = function2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0074, code lost:
    
        if (((kotlinx.coroutines.flow.b1) r7).a(r0) == r1) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [kotlinx.coroutines.flow.internal.u] */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean] */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(@qd.l Continuation<? super Unit> continuation) throws Throwable {
        a aVar;
        kotlinx.coroutines.flow.internal.u uVar;
        b1<T> b1Var;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f109452e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f109452e = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, continuation);
            }
        }
        Object obj = aVar.f109450c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        ?? r22 = aVar.f109452e;
        try {
            if (r22 == 0) {
                ResultKt.n(obj);
                uVar = new kotlinx.coroutines.flow.internal.u(this.f109446a, aVar.getContext());
                Function2<j<? super T>, Continuation<? super Unit>, Object> function2 = this.f109447b;
                aVar.f109448a = this;
                aVar.f109449b = uVar;
                aVar.f109452e = 1;
                if (function2.invoke(uVar, aVar) != coroutineSingletons) {
                    b1Var = this;
                }
                return coroutineSingletons;
            }
            if (r22 != 1) {
                if (r22 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return Unit.f107790a;
            }
            uVar = (kotlinx.coroutines.flow.internal.u) aVar.f109449b;
            b1Var = (b1) aVar.f109448a;
            ResultKt.n(obj);
            uVar.releaseIntercepted();
            j<T> jVar = b1Var.f109446a;
            r22 = jVar instanceof b1;
            if (r22 == 0) {
                return Unit.f107790a;
            }
            aVar.f109448a = null;
            aVar.f109449b = null;
            aVar.f109452e = 2;
        } catch (Throwable th) {
            r22.releaseIntercepted();
            throw th;
        }
    }

    @Override // kotlinx.coroutines.flow.j
    @qd.m
    public Object emit(T t10, @qd.l Continuation<? super Unit> continuation) {
        return this.f109446a.emit(t10, continuation);
    }
}