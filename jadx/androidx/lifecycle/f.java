package androidx.lifecycle;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.m2;

/* JADX INFO: compiled from: CoroutineLiveData.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002Bl\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u00127\u0010\u000b\u001a3\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0005j\b\u0012\u0004\u0012\u00028\u0000`\t¢\u0006\u0002\b\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0016\u0010\u0015R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018RE\u0010\u000b\u001a3\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0005j\b\u0012\u0004\u0012\u00028\u0000`\t¢\u0006\u0002\b\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010%\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010#¨\u0006&"}, d2 = {"Landroidx/lifecycle/f;", "T", "", "Landroidx/lifecycle/m;", "liveData", "Lkotlin/Function2;", "Landroidx/lifecycle/x0;", "Lkotlin/coroutines/Continuation;", "", "Landroidx/lifecycle/Block;", "Lkotlin/ExtensionFunctionType;", "block", "", "timeoutInMs", "Lkotlinx/coroutines/r0;", "scope", "Lkotlin/Function0;", "onDone", "<init>", "(Landroidx/lifecycle/m;Lkotlin/jvm/functions/Function2;JLkotlinx/coroutines/r0;Lkotlin/jvm/functions/Function0;)V", "h", "()V", "g", "a", "Landroidx/lifecycle/m;", "b", "Lkotlin/jvm/functions/Function2;", "c", "J", "d", "Lkotlinx/coroutines/r0;", "e", "Lkotlin/jvm/functions/Function0;", "Lkotlinx/coroutines/m2;", "f", "Lkotlinx/coroutines/m2;", "runningJob", "cancellationJob", "lifecycle-livedata_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class f<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final m<T> f46734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function2<x0<T>, Continuation<? super Unit>, Object> f46735b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f46736c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.r0 f46737d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final Function0<Unit> f46738e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private kotlinx.coroutines.m2 f46739f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private kotlinx.coroutines.m2 f46740g;

    /* JADX INFO: compiled from: CoroutineLiveData.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.lifecycle.BlockRunner$cancel$1", f = "CoroutineLiveData.kt", i = {}, l = {org.objectweb.asm.w.f117711o3}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f46741a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f<T> f46742b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(f<T> fVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f46742b = fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f46742b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f46741a;
            if (i10 == 0) {
                ResultKt.n(obj);
                long j10 = ((f) this.f46742b).f46736c;
                this.f46741a = 1;
                if (kotlinx.coroutines.c1.b(j10, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            if (!((f) this.f46742b).f46734a.h()) {
                kotlinx.coroutines.m2 m2Var = ((f) this.f46742b).f46739f;
                if (m2Var != null) {
                    m2.a.b(m2Var, null, 1, null);
                }
                ((f) this.f46742b).f46739f = null;
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: CoroutineLiveData.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.lifecycle.BlockRunner$maybeRun$1", f = "CoroutineLiveData.kt", i = {}, l = {168}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f46743a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f46744b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ f<T> f46745c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(f<T> fVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f46745c = fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f46745c, continuation);
            bVar.f46744b = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f46743a;
            if (i10 == 0) {
                ResultKt.n(obj);
                y0 y0Var = new y0(((f) this.f46745c).f46734a, ((kotlinx.coroutines.r0) this.f46744b).getCoroutineContext());
                Function2 function2 = ((f) this.f46745c).f46735b;
                this.f46743a = 1;
                if (function2.invoke(y0Var, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            ((f) this.f46745c).f46738e.invoke();
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public f(@qd.l m<T> liveData, @qd.l Function2<? super x0<T>, ? super Continuation<? super Unit>, ? extends Object> block, long j10, @qd.l kotlinx.coroutines.r0 scope, @qd.l Function0<Unit> onDone) {
        Intrinsics.p(liveData, "liveData");
        Intrinsics.p(block, "block");
        Intrinsics.p(scope, "scope");
        Intrinsics.p(onDone, "onDone");
        this.f46734a = liveData;
        this.f46735b = block;
        this.f46736c = j10;
        this.f46737d = scope;
        this.f46738e = onDone;
    }

    @androidx.annotation.l0
    public final void g() {
        if (this.f46740g != null) {
            throw new IllegalStateException("Cancel call cannot happen without a maybeRun");
        }
        this.f46740g = kotlinx.coroutines.k.f(this.f46737d, kotlinx.coroutines.j1.e().U0(), null, new a(this, null), 2, null);
    }

    @androidx.annotation.l0
    public final void h() {
        kotlinx.coroutines.m2 m2Var = this.f46740g;
        if (m2Var != null) {
            m2.a.b(m2Var, null, 1, null);
        }
        this.f46740g = null;
        if (this.f46739f != null) {
            return;
        }
        this.f46739f = kotlinx.coroutines.k.f(this.f46737d, null, null, new b(this, null), 3, null);
    }
}