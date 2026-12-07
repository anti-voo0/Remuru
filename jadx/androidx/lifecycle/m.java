package androidx.lifecycle;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.m3;

/* JADX INFO: compiled from: CoroutineLiveData.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002BT\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u00127\u0010\u000e\u001a3\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0007j\b\u0012\u0004\u0012\u00028\u0000`\f¢\u0006\u0002\b\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001e\u0010\u0014\u001a\u00020\u00132\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0080@¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\nH\u0080@¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\nH\u0014¢\u0006\u0004\b\u001a\u0010\u0019R\u001e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001cR\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Landroidx/lifecycle/m;", "T", "Landroidx/lifecycle/z0;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "timeoutInMs", "Lkotlin/Function2;", "Landroidx/lifecycle/x0;", "Lkotlin/coroutines/Continuation;", "", "", "Landroidx/lifecycle/Block;", "Lkotlin/ExtensionFunctionType;", "block", "<init>", "(Lkotlin/coroutines/CoroutineContext;JLkotlin/jvm/functions/Function2;)V", "Landroidx/lifecycle/v0;", "source", "Lkotlinx/coroutines/m1;", "x", "(Landroidx/lifecycle/v0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "w", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "m", "()V", "n", "Landroidx/lifecycle/f;", "Landroidx/lifecycle/f;", "blockRunner", "Landroidx/lifecycle/t;", "o", "Landroidx/lifecycle/t;", "emittedSource", "lifecycle-livedata_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class m<T> extends z0<T> {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.m
    private f<T> f46864n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.m
    private t f46865o;

    /* JADX INFO: compiled from: CoroutineLiveData.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.lifecycle.CoroutineLiveData", f = "CoroutineLiveData.kt", i = {}, l = {226}, m = "clearSource$lifecycle_livedata_release", n = {}, s = {})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f46866a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m<T> f46867b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f46868c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(m<T> mVar, Continuation<? super a> continuation) {
            super(continuation);
            this.f46867b = mVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f46866a = obj;
            this.f46868c |= Integer.MIN_VALUE;
            return this.f46867b.w(this);
        }
    }

    /* JADX INFO: compiled from: CoroutineLiveData.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.lifecycle.CoroutineLiveData", f = "CoroutineLiveData.kt", i = {0}, l = {219, 220}, m = "emitSource$lifecycle_livedata_release", n = {"source"}, s = {"L$0"})
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f46869a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f46870b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ m<T> f46871c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f46872d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(m<T> mVar, Continuation<? super b> continuation) {
            super(continuation);
            this.f46871c = mVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f46870b = obj;
            this.f46872d |= Integer.MIN_VALUE;
            return this.f46871c.x(null, this);
        }
    }

    public /* synthetic */ m(CoroutineContext coroutineContext, long j10, Function2 function2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? EmptyCoroutineContext.f108033a : coroutineContext, (i10 & 2) != 0 ? 5000L : j10, function2);
    }

    public static Unit u(m mVar) {
        mVar.f46864n = null;
        return Unit.f107790a;
    }

    private static final Unit v(m mVar) {
        mVar.f46864n = null;
        return Unit.f107790a;
    }

    @Override // androidx.lifecycle.z0, androidx.lifecycle.v0
    protected void m() {
        super.m();
        f<T> fVar = this.f46864n;
        if (fVar != null) {
            fVar.h();
        }
    }

    @Override // androidx.lifecycle.z0, androidx.lifecycle.v0
    protected void n() {
        super.n();
        f<T> fVar = this.f46864n;
        if (fVar != null) {
            fVar.g();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object w(@qd.l Continuation<? super Unit> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f46868c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f46868c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, continuation);
            }
        }
        Object obj = aVar.f46866a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f46868c;
        if (i11 == 0) {
            ResultKt.n(obj);
            t tVar = this.f46865o;
            if (tVar != null) {
                aVar.f46868c = 1;
                if (tVar.c(aVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
        }
        this.f46865o = null;
        return Unit.f107790a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
    
        if (r7 == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object x(@qd.l v0<T> v0Var, @qd.l Continuation<? super kotlinx.coroutines.m1> continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f46872d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f46872d = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, continuation);
            }
        }
        Object objA = bVar.f46870b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar.f46872d;
        if (i11 == 0) {
            ResultKt.n(objA);
            bVar.f46869a = v0Var;
            bVar.f46872d = 1;
            if (w(bVar) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(objA);
            t tVar = (t) objA;
            this.f46865o = tVar;
            return tVar;
        }
        v0Var = (v0) bVar.f46869a;
        ResultKt.n(objA);
        bVar.f46869a = null;
        bVar.f46872d = 2;
        objA = o.a(this, v0Var, bVar);
    }

    public m(@qd.l CoroutineContext context, long j10, @qd.l Function2<? super x0<T>, ? super Continuation<? super Unit>, ? extends Object> block) {
        Intrinsics.p(context, "context");
        Intrinsics.p(block, "block");
        this.f46864n = new f<>(this, block, j10, kotlinx.coroutines.s0.a(kotlinx.coroutines.j1.e().U0().P(context).P(m3.a((kotlinx.coroutines.m2) context.e(kotlinx.coroutines.m2.Z1)))), new Function0() { // from class: androidx.lifecycle.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return m.u(this.f46861a);
            }
        });
    }
}