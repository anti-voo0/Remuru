package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.a2;

/* JADX INFO: compiled from: Flow.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0086@¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\u000b\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H¦@¢\u0006\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"Lkotlinx/coroutines/flow/a;", "T", "Lkotlinx/coroutines/flow/i;", "Lkotlinx/coroutines/flow/c;", "<init>", "()V", "Lkotlinx/coroutines/flow/j;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@a2
public abstract class a<T> implements i<T>, c<T> {

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Flow.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.flow.AbstractFlow", f = "Flow.kt", i = {0}, l = {226}, m = "collect", n = {"safeCollector"}, s = {"L$0"})
    static final class C1164a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f109423a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f109424b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a<T> f109425c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f109426d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1164a(a<T> aVar, Continuation<? super C1164a> continuation) {
            super(continuation);
            this.f109425c = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f109424b = obj;
            this.f109426d |= Integer.MIN_VALUE;
            return this.f109425c.collect(null, this);
        }
    }

    @qd.m
    public abstract Object c(@qd.l j<? super T> jVar, @qd.l Continuation<? super Unit> continuation);

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.i
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object collect(@qd.l j<? super T> jVar, @qd.l Continuation<? super Unit> continuation) throws Throwable {
        C1164a c1164a;
        Throwable th;
        kotlinx.coroutines.flow.internal.u uVar;
        if (continuation instanceof C1164a) {
            c1164a = (C1164a) continuation;
            int i10 = c1164a.f109426d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1164a.f109426d = i10 - Integer.MIN_VALUE;
            } else {
                c1164a = new C1164a(this, continuation);
            }
        }
        Object obj = c1164a.f109424b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = c1164a.f109426d;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            uVar = (kotlinx.coroutines.flow.internal.u) c1164a.f109423a;
            try {
                ResultKt.n(obj);
                uVar.releaseIntercepted();
                return Unit.f107790a;
            } catch (Throwable th2) {
                th = th2;
                uVar.releaseIntercepted();
                throw th;
            }
        }
        ResultKt.n(obj);
        kotlinx.coroutines.flow.internal.u uVar2 = new kotlinx.coroutines.flow.internal.u(jVar, c1164a.getContext());
        try {
            c1164a.f109423a = uVar2;
            c1164a.f109426d = 1;
            if (c(uVar2, c1164a) == coroutineSingletons) {
                return coroutineSingletons;
            }
            uVar = uVar2;
            uVar.releaseIntercepted();
            return Unit.f107790a;
        } catch (Throwable th3) {
            th = th3;
            uVar = uVar2;
            uVar.releaseIntercepted();
            throw th;
        }
    }
}