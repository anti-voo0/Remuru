package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Count.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a \u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086@¢\u0006\u0004\b\u0003\u0010\u0004\u001aD\u0010\n\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005H\u0086@¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"T", "Lkotlinx/coroutines/flow/i;", "", "a", "(Lkotlinx/coroutines/flow/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "predicate", "b", "(Lkotlinx/coroutines/flow/i;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 5, mv = {2, 0, 0}, xi = 48, xs = "kotlinx/coroutines/flow/FlowKt")
final /* synthetic */ class q {

    /* JADX INFO: compiled from: Count.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__CountKt", f = "Count.kt", i = {0}, l = {13}, m = "count", n = {"i"}, s = {"L$0"})
    static final class a<T> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f110087a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f110088b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f110089c;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f110088b = obj;
            this.f110089c |= Integer.MIN_VALUE;
            return q.a(null, this);
        }
    }

    /* JADX INFO: compiled from: Count.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b<T> implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Ref.IntRef f110090a;

        b(Ref.IntRef intRef) {
            this.f110090a = intRef;
        }

        @Override // kotlinx.coroutines.flow.j
        public final Object emit(T t10, Continuation<? super Unit> continuation) {
            this.f110090a.f108334a++;
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Count.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__CountKt", f = "Count.kt", i = {0}, l = {25}, m = "count", n = {"i"}, s = {"L$0"})
    static final class c<T> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f110091a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f110092b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f110093c;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f110092b = obj;
            this.f110093c |= Integer.MIN_VALUE;
            return q.b(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Count.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class d<T> implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<T, Continuation<? super Boolean>, Object> f110094a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Ref.IntRef f110095b;

        /* JADX INFO: compiled from: Count.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__CountKt$count$4", f = "Count.kt", i = {0}, l = {26}, m = "emit", n = {"this"}, s = {"L$0"})
        static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f110096a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f110097b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ d<T> f110098c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f110099d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(d<? super T> dVar, Continuation<? super a> continuation) {
                super(continuation);
                this.f110098c = dVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f110097b = obj;
                this.f110099d |= Integer.MIN_VALUE;
                return this.f110098c.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        d(Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2, Ref.IntRef intRef) {
            this.f110094a = function2;
            this.f110095b = intRef;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.j
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(T t10, Continuation<? super Unit> continuation) throws Throwable {
            a aVar;
            d<T> dVar;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i10 = aVar.f110099d;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f110099d = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, continuation);
                }
            }
            Object objInvoke = aVar.f110097b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = aVar.f110099d;
            if (i11 == 0) {
                ResultKt.n(objInvoke);
                Function2<T, Continuation<? super Boolean>, Object> function2 = this.f110094a;
                aVar.f110096a = this;
                aVar.f110099d = 1;
                objInvoke = function2.invoke(t10, aVar);
                if (objInvoke == coroutineSingletons) {
                    return coroutineSingletons;
                }
                dVar = this;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                dVar = (d) aVar.f110096a;
                ResultKt.n(objInvoke);
            }
            if (((Boolean) objInvoke).booleanValue()) {
                dVar.f110095b.f108334a++;
            }
            return Unit.f107790a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object a(@qd.l i<? extends T> iVar, @qd.l Continuation<? super Integer> continuation) throws Throwable {
        a aVar;
        Ref.IntRef intRef;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f110089c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f110089c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object obj = aVar.f110088b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f110089c;
        if (i11 == 0) {
            ResultKt.n(obj);
            Ref.IntRef intRef2 = new Ref.IntRef();
            j<? super Object> bVar = new b<>(intRef2);
            aVar.f110087a = intRef2;
            aVar.f110089c = 1;
            if (iVar.collect(bVar, aVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
            intRef = intRef2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            intRef = (Ref.IntRef) aVar.f110087a;
            ResultKt.n(obj);
        }
        return new Integer(intRef.f108334a);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object b(@qd.l i<? extends T> iVar, @qd.l Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2, @qd.l Continuation<? super Integer> continuation) throws Throwable {
        c cVar;
        Ref.IntRef intRef;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i10 = cVar.f110093c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f110093c = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        }
        Object obj = cVar.f110092b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = cVar.f110093c;
        if (i11 == 0) {
            ResultKt.n(obj);
            Ref.IntRef intRef2 = new Ref.IntRef();
            j<? super Object> dVar = new d<>(function2, intRef2);
            cVar.f110091a = intRef2;
            cVar.f110093c = 1;
            if (iVar.collect(dVar, cVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
            intRef = intRef2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            intRef = (Ref.IntRef) cVar.f110091a;
            ResultKt.n(obj);
        }
        return new Integer(intRef.f108334a);
    }
}