package kotlinx.coroutines.flow;

import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import org.apache.http.HttpStatus;

/* JADX INFO: compiled from: Share.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0001\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002BD\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012-\u0010\n\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0004¢\u0006\u0002\b\t¢\u0006\u0004\b\u000b\u0010\fJ\u001e\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R;\u0010\n\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0004¢\u0006\u0002\b\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00158\u0016X\u0096\u0005¨\u0006\u0017"}, d2 = {"Lkotlinx/coroutines/flow/c1;", "T", "Lkotlinx/coroutines/flow/m0;", "sharedFlow", "Lkotlin/Function2;", "Lkotlinx/coroutines/flow/j;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "action", "<init>", "(Lkotlinx/coroutines/flow/m0;Lkotlin/jvm/functions/Function2;)V", "collector", "", "collect", "(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lkotlinx/coroutines/flow/m0;", "b", "Lkotlin/jvm/functions/Function2;", "", "replayCache", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class c1<T> implements m0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final m0<T> f109521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function2<j<? super T>, Continuation<? super Unit>, Object> f109522b;

    /* JADX INFO: compiled from: Share.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.flow.SubscribedSharedFlow", f = "Share.kt", i = {}, l = {HttpStatus.SC_REQUEST_TIMEOUT}, m = "collect", n = {}, s = {})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f109523a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c1<T> f109524b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f109525c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(c1<T> c1Var, Continuation<? super a> continuation) {
            super(continuation);
            this.f109524b = c1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f109523a = obj;
            this.f109525c |= Integer.MIN_VALUE;
            return this.f109524b.collect(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c1(@qd.l m0<? extends T> m0Var, @qd.l Function2<? super j<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        this.f109521a = m0Var;
        this.f109522b = function2;
    }

    @Override // kotlinx.coroutines.flow.m0
    @qd.l
    public List<T> a() {
        return this.f109521a.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.m0, kotlinx.coroutines.flow.i
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(@qd.l j<? super T> jVar, @qd.l Continuation<?> continuation) throws Throwable {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f109525c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f109525c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, continuation);
            }
        }
        Object obj = aVar.f109523a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f109525c;
        if (i11 == 0) {
            ResultKt.n(obj);
            m0<T> m0Var = this.f109521a;
            b1 b1Var = new b1(jVar, this.f109522b);
            aVar.f109525c = 1;
            if (m0Var.collect(b1Var, aVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
        }
        throw new KotlinNothingValueException();
    }
}