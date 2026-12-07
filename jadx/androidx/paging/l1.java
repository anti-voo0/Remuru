package androidx.paging;

import androidx.paging.o1;
import androidx.paging.r2;
import androidx.paging.w3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.m2;

/* JADX INFO: compiled from: LivePagedList.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00050\u0004B[\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00018\u0000\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000b\u0012\u0018\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000e0\r\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001c\u001a\u00020\u00172\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00010\u00052\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0017H\u0014¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010 R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001c\u0010\f\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R&\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010(R\u001c\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u00170\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010&R\u0014\u00106\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105¨\u00067"}, d2 = {"Landroidx/paging/l1;", "", "Key", "Value", "Landroidx/lifecycle/v0;", "Landroidx/paging/r2;", "Lkotlinx/coroutines/r0;", "coroutineScope", "initialKey", "Landroidx/paging/r2$e;", "config", "Landroidx/paging/r2$a;", "boundaryCallback", "Lkotlin/Function0;", "Landroidx/paging/w3;", "pagingSourceFactory", "Lkotlinx/coroutines/m0;", "notifyDispatcher", "fetchDispatcher", "<init>", "(Lkotlinx/coroutines/r0;Ljava/lang/Object;Landroidx/paging/r2$e;Landroidx/paging/r2$a;Lkotlin/jvm/functions/Function0;Lkotlinx/coroutines/m0;Lkotlinx/coroutines/m0;)V", "", "force", "", "G", "(Z)V", "previous", "next", "H", "(Landroidx/paging/r2;Landroidx/paging/r2;)V", "m", "()V", "Lkotlinx/coroutines/r0;", "n", "Landroidx/paging/r2$e;", "o", "Landroidx/paging/r2$a;", "p", "Lkotlin/jvm/functions/Function0;", "q", "Lkotlinx/coroutines/m0;", "r", "s", "Landroidx/paging/r2;", "currentData", "Lkotlinx/coroutines/m2;", "t", "Lkotlinx/coroutines/m2;", "currentJob", "u", "callback", "Ljava/lang/Runnable;", "v", "Ljava/lang/Runnable;", "refreshRetryCallback", "paging-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class l1<Key, Value> extends androidx.lifecycle.v0<r2<Value>> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.r0 f60303m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private final r2.e f60304n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.m
    private final r2.a<Value> f60305o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private final Function0<w3<Key, Value>> f60306p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.m0 f60307q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.m0 f60308r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private r2<Value> f60309s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.m
    private kotlinx.coroutines.m2 f60310t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private final Function0<Unit> f60311u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private final Runnable f60312v;

    /* JADX INFO: compiled from: LivePagedList.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.paging.LivePagedList$invalidate$1", f = "LivePagedList.kt", i = {0, 1, 1}, l = {org.objectweb.asm.w.f117759y1, org.objectweb.asm.w.D1}, m = "invokeSuspend", n = {"pagingSource", "pagingSource", "lastKey"}, s = {"L$0", "L$0", "L$1"}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f60313a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f60314b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f60315c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ l1<Key, Value> f60316d;

        /* JADX INFO: renamed from: androidx.paging.l1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LivePagedList.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.paging.LivePagedList$invalidate$1$1", f = "LivePagedList.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0514a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f60317a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ l1<Key, Value> f60318b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0514a(l1<Key, Value> l1Var, Continuation<? super C0514a> continuation) {
                super(2, continuation);
                this.f60318b = l1Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0514a(this.f60318b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.f60317a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                ((l1) this.f60318b).f60309s.y0(r1.REFRESH, o1.b.f60529b);
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((C0514a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(l1<Key, Value> l1Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f60316d = l1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f60316d, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x00ab  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x00c0  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            w3 w3Var;
            Object obj2;
            w3.b bVar;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f60315c;
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (i10 == 0) {
                ResultKt.n(obj);
                ((l1) this.f60316d).f60309s.X().l(((l1) this.f60316d).f60311u);
                w3 w3Var2 = (w3) ((l1) this.f60316d).f60306p.invoke();
                w3Var2.k(((l1) this.f60316d).f60311u);
                if (w3Var2 instanceof i1) {
                    ((i1) w3Var2).a(((l1) this.f60316d).f60304n.f60674a);
                }
                kotlinx.coroutines.m0 m0Var = ((l1) this.f60316d).f60307q;
                C0514a c0514a = new C0514a(this.f60316d, null);
                this.f60313a = w3Var2;
                this.f60315c = 1;
                if (kotlinx.coroutines.i.h(m0Var, c0514a, this) != coroutineSingletons) {
                    w3Var = w3Var2;
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj3 = this.f60314b;
                w3Var = (w3) this.f60313a;
                ResultKt.n(obj);
                obj2 = obj3;
                w3 w3Var3 = w3Var;
                bVar = (w3.b) obj;
                if (!(bVar instanceof w3.b.C0541b)) {
                    ((l1) this.f60316d).f60309s.y0(r1.REFRESH, new o1.c(false, defaultConstructorMarker));
                    w3Var3.h();
                } else if (bVar instanceof w3.b.a) {
                    ((l1) this.f60316d).f60309s.y0(r1.REFRESH, new o1.a(((w3.b.a) bVar).i()));
                } else {
                    if (!(bVar instanceof w3.b.c)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    r2 r2VarA = r2.f60650j.a(w3Var3, (w3.b.c) bVar, ((l1) this.f60316d).f60303m, ((l1) this.f60316d).f60307q, ((l1) this.f60316d).f60308r, ((l1) this.f60316d).f60305o, ((l1) this.f60316d).f60304n, obj2);
                    l1<Key, Value> l1Var = this.f60316d;
                    l1Var.H(((l1) l1Var).f60309s, r2VarA);
                    ((l1) this.f60316d).f60309s = r2VarA;
                    this.f60316d.o(r2VarA);
                }
                return Unit.f107790a;
            }
            w3Var = (w3) this.f60313a;
            ResultKt.n(obj);
            Object objS = ((l1) this.f60316d).f60309s.S();
            w3.a<Key> aVarC = z2.c(((l1) this.f60316d).f60304n, objS);
            this.f60313a = w3Var;
            this.f60314b = objS;
            this.f60315c = 2;
            Object objJ = w3Var.j(aVarC, this);
            if (objJ != coroutineSingletons) {
                obj2 = objS;
                obj = objJ;
                w3 w3Var32 = w3Var;
                bVar = (w3.b) obj;
                if (!(bVar instanceof w3.b.C0541b)) {
                }
                return Unit.f107790a;
            }
            return coroutineSingletons;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public l1(@qd.l kotlinx.coroutines.r0 coroutineScope, @qd.m Key key, @qd.l r2.e config, @qd.m r2.a<Value> aVar, @qd.l Function0<? extends w3<Key, Value>> pagingSourceFactory, @qd.l kotlinx.coroutines.m0 notifyDispatcher, @qd.l kotlinx.coroutines.m0 fetchDispatcher) {
        super(new v0(coroutineScope, notifyDispatcher, fetchDispatcher, config, key));
        Intrinsics.p(coroutineScope, "coroutineScope");
        Intrinsics.p(config, "config");
        Intrinsics.p(pagingSourceFactory, "pagingSourceFactory");
        Intrinsics.p(notifyDispatcher, "notifyDispatcher");
        Intrinsics.p(fetchDispatcher, "fetchDispatcher");
        this.f60303m = coroutineScope;
        this.f60304n = config;
        this.f60305o = aVar;
        this.f60306p = pagingSourceFactory;
        this.f60307q = notifyDispatcher;
        this.f60308r = fetchDispatcher;
        this.f60311u = new Function0() { // from class: androidx.paging.j1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return l1.F(this.f60212a);
            }
        };
        Runnable runnable = new Runnable() { // from class: androidx.paging.k1
            @Override // java.lang.Runnable
            public final void run() {
                l1.s(this.f60272a);
            }
        };
        this.f60312v = runnable;
        Object objF = f();
        Intrinsics.m(objF);
        r2<Value> r2Var = (r2) objF;
        this.f60309s = r2Var;
        r2Var.A0(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(l1 l1Var) {
        l1Var.G(true);
        return Unit.f107790a;
    }

    private final void G(boolean z10) {
        kotlinx.coroutines.m2 m2Var = this.f60310t;
        if (m2Var == null || z10) {
            if (m2Var != null) {
                m2.a.b(m2Var, null, 1, null);
            }
            this.f60310t = kotlinx.coroutines.k.f(this.f60303m, this.f60308r, null, new a(this, null), 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void H(r2<Value> r2Var, r2<Value> r2Var2) {
        r2Var.A0(null);
        r2Var2.A0(this.f60312v);
    }

    private static final void I(l1 l1Var) {
        l1Var.G(true);
    }

    public static void s(l1 l1Var) {
        l1Var.G(true);
    }

    @Override // androidx.lifecycle.v0
    protected void m() {
        G(false);
    }
}