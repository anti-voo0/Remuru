package androidx.paging;

import androidx.paging.b2;
import androidx.paging.d;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.w;

/* JADX INFO: compiled from: CachedPagingData.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001b¨\u0006\u001d"}, d2 = {"Landroidx/paging/u1;", "", "T", "Lkotlinx/coroutines/r0;", "scope", "Landroidx/paging/d3;", "parent", "Landroidx/paging/d;", "tracker", "<init>", "(Lkotlinx/coroutines/r0;Landroidx/paging/d3;Landroidx/paging/d;)V", "b", "()Landroidx/paging/d3;", "", "d", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lkotlinx/coroutines/r0;", "f", "()Lkotlinx/coroutines/r0;", "Landroidx/paging/d3;", "e", "c", "Landroidx/paging/d;", "g", "()Landroidx/paging/d;", "Landroidx/paging/n;", "Landroidx/paging/n;", "accumulated", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class u1<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.r0 f60770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final d3<T> f60771b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final d f60772c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final n<T> f60773d;

    /* JADX INFO: compiled from: CachedPagingData.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "T", "Lkotlinx/coroutines/flow/j;", "Landroidx/paging/b2;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/j;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.paging.MulticastedPagingData$asPagingData$1", f = "CachedPagingData.kt", i = {}, l = {53}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.flow.j<? super b2<T>>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60774a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ u1<T> f60775b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(u1<T> u1Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f60775b = u1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f60775b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f60774a;
            if (i10 == 0) {
                ResultKt.n(obj);
                d dVarG = this.f60775b.g();
                if (dVarG != null) {
                    d.a aVar = d.a.PAGE_EVENT_FLOW;
                    this.f60774a = 1;
                    if (dVarG.c(aVar, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.flow.j<? super b2<T>> jVar, Continuation<? super Unit> continuation) {
            return ((a) create(jVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: CachedPagingData.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"", "T", "Lkotlinx/coroutines/flow/j;", "Landroidx/paging/b2;", "", "it", "", "<anonymous>", "(Lkotlinx/coroutines/flow/j;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.paging.MulticastedPagingData$asPagingData$2", f = "CachedPagingData.kt", i = {}, l = {54}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function3<kotlinx.coroutines.flow.j<? super b2<T>>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60776a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ u1<T> f60777b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(u1<T> u1Var, Continuation<? super b> continuation) {
            super(3, continuation);
            this.f60777b = u1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f60776a;
            if (i10 == 0) {
                ResultKt.n(obj);
                d dVarG = this.f60777b.g();
                if (dVarG != null) {
                    d.a aVar = d.a.PAGE_EVENT_FLOW;
                    this.f60776a = 1;
                    if (dVarG.a(aVar, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function3
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object r(kotlinx.coroutines.flow.j<? super b2<T>> jVar, Throwable th, Continuation<? super Unit> continuation) {
            return new b(this.f60777b, continuation).invokeSuspend(Unit.f107790a);
        }
    }

    public u1(@qd.l kotlinx.coroutines.r0 scope, @qd.l d3<T> parent, @qd.m d dVar) {
        Intrinsics.p(scope, "scope");
        Intrinsics.p(parent, "parent");
        this.f60770a = scope;
        this.f60771b = parent;
        this.f60772c = dVar;
        n<T> nVar = new n<>(parent.n(), scope);
        if (dVar != null) {
            dVar.b(nVar);
        }
        this.f60773d = nVar;
    }

    public static b2.b a(u1 u1Var) {
        return u1Var.f60773d.g();
    }

    private static final b2.b c(u1 u1Var) {
        return u1Var.f60773d.g();
    }

    @qd.l
    public final d3<T> b() {
        return new d3<>(new w.b(new w.e(new a(this, null), this.f60773d.h()), new b(this, null)), this.f60771b.p(), this.f60771b.o(), new Function0() { // from class: androidx.paging.t1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return u1.a(this.f60759a);
            }
        });
    }

    @qd.m
    public final Object d(@qd.l Continuation<? super Unit> continuation) {
        this.f60773d.f();
        return Unit.f107790a;
    }

    @qd.l
    public final d3<T> e() {
        return this.f60771b;
    }

    @qd.l
    public final kotlinx.coroutines.r0 f() {
        return this.f60770a;
    }

    @qd.m
    public final d g() {
        return this.f60772c;
    }

    public /* synthetic */ u1(kotlinx.coroutines.r0 r0Var, d3 d3Var, d dVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(r0Var, d3Var, (i10 & 4) != 0 ? null : dVar);
    }
}