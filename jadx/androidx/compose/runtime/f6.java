package androidx.compose.runtime;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ProduceState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001e\u0010\r\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0096@¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00028\u0000H\u0096\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u001c\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\u0011H\u0096\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u001b\u001a\u00028\u00008\u0016@\u0016X\u0096\u000f¢\u0006\f\u001a\u0004\b\u0018\u0010\u0010\"\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Landroidx/compose/runtime/f6;", "T", "Landroidx/compose/runtime/e6;", "Landroidx/compose/runtime/e5;", "state", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "<init>", "(Landroidx/compose/runtime/e5;Lkotlin/coroutines/CoroutineContext;)V", "Lkotlin/Function0;", "", "onDispose", "", "p0", "(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "V", "()Ljava/lang/Object;", "Lkotlin/Function1;", "L", "()Lkotlin/jvm/functions/Function1;", "b", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "getValue", "setValue", "(Ljava/lang/Object;)V", "value", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nProduceState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProduceState.kt\nandroidx/compose/runtime/ProduceStateScopeImpl\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,207:1\n351#2,11:208\n*S KotlinDebug\n*F\n+ 1 ProduceState.kt\nandroidx/compose/runtime/ProduceStateScopeImpl\n*L\n49#1:208,11\n*E\n"})
final class f6<T> implements e6<T>, e5<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ e5<T> f30420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final CoroutineContext f30421b;

    /* JADX INFO: compiled from: ProduceState.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.runtime.ProduceStateScopeImpl", f = "ProduceState.kt", i = {0}, l = {208}, m = "awaitDispose", n = {"onDispose"}, s = {"L$0"}, v = 1)
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f30422a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f30423b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ f6<T> f30424c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f30425d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(f6<T> f6Var, Continuation<? super a> continuation) {
            super(continuation);
            this.f30424c = f6Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f30423b = obj;
            this.f30425d |= Integer.MIN_VALUE;
            return this.f30424c.p0(null, this);
        }
    }

    public f6(@qd.l e5<T> e5Var, @qd.l CoroutineContext coroutineContext) {
        this.f30420a = e5Var;
        this.f30421b = coroutineContext;
    }

    @Override // androidx.compose.runtime.e5
    @qd.l
    public Function1<T, Unit> L() {
        return this.f30420a.L();
    }

    @Override // androidx.compose.runtime.e5
    public T V() {
        return (T) this.f30420a.V();
    }

    @Override // kotlinx.coroutines.r0
    @qd.l
    public CoroutineContext getCoroutineContext() {
        return this.f30421b;
    }

    @Override // androidx.compose.runtime.e5, androidx.compose.runtime.d9
    public T getValue() {
        return (T) this.f30420a.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.compose.runtime.e6
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object p0(@qd.l Function0<Unit> function0, @qd.l Continuation<?> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f30425d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f30425d = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, continuation);
            }
        }
        Object obj = aVar.f30423b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f30425d;
        try {
            if (i11 == 0) {
                ResultKt.n(obj);
                aVar.f30422a = function0;
                aVar.f30425d = 1;
                kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(aVar), 1);
                pVar.j0();
                if (pVar.x() == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                function0 = (Function0) aVar.f30422a;
                ResultKt.n(obj);
            }
            throw new KotlinNothingValueException();
        } catch (Throwable th) {
            function0.invoke();
            throw th;
        }
    }

    @Override // androidx.compose.runtime.e5
    public void setValue(T t10) {
        this.f30420a.setValue(t10);
    }
}