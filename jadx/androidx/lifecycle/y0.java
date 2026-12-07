package androidx.lifecycle;

import android.annotation.SuppressLint;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CoroutineLiveData.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\r\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001e\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0096@¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00028\u0000H\u0097@¢\u0006\u0004\b\u0010\u0010\u0011R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001b\u001a\u0004\u0018\u00018\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u001a¨\u0006\u001c"}, d2 = {"Landroidx/lifecycle/y0;", "T", "Landroidx/lifecycle/x0;", "Landroidx/lifecycle/m;", "target", "Lkotlin/coroutines/CoroutineContext;", "context", "<init>", "(Landroidx/lifecycle/m;Lkotlin/coroutines/CoroutineContext;)V", "Landroidx/lifecycle/v0;", "source", "Lkotlinx/coroutines/m1;", "a", "(Landroidx/lifecycle/v0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/lifecycle/m;", "c", "()Landroidx/lifecycle/m;", "d", "(Landroidx/lifecycle/m;)V", "b", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "()Ljava/lang/Object;", "latestValue", "lifecycle-livedata_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class y0<T> implements x0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private m<T> f47029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final CoroutineContext f47030b;

    /* JADX INFO: compiled from: CoroutineLiveData.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.lifecycle.LiveDataScopeImpl$emit$2", f = "CoroutineLiveData.kt", i = {}, l = {org.objectweb.asm.w.K1}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f47031a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ y0<T> f47032b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ T f47033c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(y0<T> y0Var, T t10, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f47032b = y0Var;
            this.f47033c = t10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f47032b, this.f47033c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f47031a;
            if (i10 == 0) {
                ResultKt.n(obj);
                m<T> mVarC = this.f47032b.c();
                this.f47031a = 1;
                if (mVarC.w(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            this.f47032b.c().r(this.f47033c);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: CoroutineLiveData.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "Lkotlinx/coroutines/m1;", "<anonymous>", "(Lkotlinx/coroutines/r0;)Lkotlinx/coroutines/m1;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.lifecycle.LiveDataScopeImpl$emitSource$2", f = "CoroutineLiveData.kt", i = {}, l = {org.objectweb.asm.w.E1}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super kotlinx.coroutines.m1>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f47034a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ y0<T> f47035b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ v0<T> f47036c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(y0<T> y0Var, v0<T> v0Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f47035b = y0Var;
            this.f47036c = v0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f47035b, this.f47036c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f47034a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return obj;
            }
            ResultKt.n(obj);
            m<T> mVarC = this.f47035b.c();
            v0<T> v0Var = this.f47036c;
            this.f47034a = 1;
            Object objX = mVarC.x(v0Var, this);
            return objX == coroutineSingletons ? coroutineSingletons : objX;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super kotlinx.coroutines.m1> continuation) {
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public y0(@qd.l m<T> target, @qd.l CoroutineContext context) {
        Intrinsics.p(target, "target");
        Intrinsics.p(context, "context");
        this.f47029a = target;
        this.f47030b = context.P(kotlinx.coroutines.j1.e().U0());
    }

    @Override // androidx.lifecycle.x0
    @qd.m
    public Object a(@qd.l v0<T> v0Var, @qd.l Continuation<? super kotlinx.coroutines.m1> continuation) {
        return kotlinx.coroutines.i.h(this.f47030b, new b(this, v0Var, null), continuation);
    }

    @Override // androidx.lifecycle.x0
    @qd.m
    public T b() {
        return this.f47029a.f();
    }

    @qd.l
    public final m<T> c() {
        return this.f47029a;
    }

    public final void d(@qd.l m<T> mVar) {
        Intrinsics.p(mVar, "<set-?>");
        this.f47029a = mVar;
    }

    @Override // androidx.lifecycle.x0
    @qd.m
    @SuppressLint({"NullSafeMutableLiveData"})
    public Object emit(T t10, @qd.l Continuation<? super Unit> continuation) {
        Object objH = kotlinx.coroutines.i.h(this.f47030b, new a(this, t10, null), continuation);
        return objH == CoroutineSingletons.COROUTINE_SUSPENDED ? objH : Unit.f107790a;
    }
}