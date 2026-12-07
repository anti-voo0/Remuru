package androidx.paging;

import androidx.paging.o1;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.e0;
import androidx.recyclerview.widget.k;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PagingDataAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\b\u0012\u0004\u0012\u00028\u00010\u0005B+\b\u0007\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fB!\b\u0017\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\r¢\u0006\u0004\b\u000b\u0010\u000eB+\b\u0017\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\r\u0012\b\b\u0002\u0010\n\u001a\u00020\r¢\u0006\u0004\b\u000b\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u001e\u0010 \u001a\u00020\u00122\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001eH\u0086@¢\u0006\u0004\b \u0010!J#\u0010$\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\"2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001e¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u0012¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0012¢\u0006\u0004\b(\u0010'J\u001b\u0010)\u001a\u0004\u0018\u00018\u00002\b\b\u0001\u0010\u0016\u001a\u00020\u0015H\u0005¢\u0006\u0004\b)\u0010*J\u001b\u0010,\u001a\u0004\u0018\u00018\u00002\b\b\u0001\u0010+\u001a\u00020\u0015H\u0007¢\u0006\u0004\b,\u0010*J\u0013\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000-¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0015H\u0016¢\u0006\u0004\b0\u00101J!\u00105\u001a\u00020\u00122\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u001202¢\u0006\u0004\b5\u00106J!\u00107\u001a\u00020\u00122\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u001202¢\u0006\u0004\b7\u00106J\u001b\u00109\u001a\u00020\u00122\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u001208¢\u0006\u0004\b9\u0010:J\u001b\u0010;\u001a\u00020\u00122\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u001208¢\u0006\u0004\b;\u0010:J\u0019\u0010?\u001a\u00020>2\n\u0010=\u001a\u0006\u0012\u0002\b\u00030<¢\u0006\u0004\b?\u0010@J\u0019\u0010B\u001a\u00020>2\n\u0010A\u001a\u0006\u0012\u0002\b\u00030<¢\u0006\u0004\bB\u0010@J%\u0010C\u001a\u00020>2\n\u0010=\u001a\u0006\u0012\u0002\b\u00030<2\n\u0010A\u001a\u0006\u0012\u0002\b\u00030<¢\u0006\u0004\bC\u0010DR\u0016\u0010G\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00028\u00000H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u001d\u0010Q\u001a\b\u0012\u0004\u0012\u0002030L8\u0006¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR\u001d\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00120L8\u0006¢\u0006\f\n\u0004\bR\u0010N\u001a\u0004\bS\u0010P¨\u0006U"}, d2 = {"Landroidx/paging/l3;", "", "T", "Landroidx/recyclerview/widget/RecyclerView$e0;", "VH", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/k$f;", "diffCallback", "Lkotlin/coroutines/CoroutineContext;", "mainDispatcher", "workerDispatcher", "<init>", "(Landroidx/recyclerview/widget/k$f;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;)V", "Lkotlinx/coroutines/m0;", "(Landroidx/recyclerview/widget/k$f;Lkotlinx/coroutines/m0;)V", "(Landroidx/recyclerview/widget/k$f;Lkotlinx/coroutines/m0;Lkotlinx/coroutines/m0;)V", "Landroidx/recyclerview/widget/RecyclerView$h$a;", "strategy", "", "setStateRestorationPolicy", "(Landroidx/recyclerview/widget/RecyclerView$h$a;)V", "", "position", "", "getItemId", "(I)J", "", "hasStableIds", "setHasStableIds", "(Z)V", "Landroidx/paging/d3;", "pagingData", "p", "(Landroidx/paging/d3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/lifecycle/d0;", "lifecycle", "q", "(Landroidx/lifecycle/d0;Landroidx/paging/d3;)V", "n", "()V", "k", "getItem", "(I)Ljava/lang/Object;", "index", "j", "Landroidx/paging/c1;", "o", "()Landroidx/paging/c1;", "getItemCount", "()I", "Lkotlin/Function1;", "Landroidx/paging/t;", "listener", "f", "(Lkotlin/jvm/functions/Function1;)V", "l", "Lkotlin/Function0;", "g", "(Lkotlin/jvm/functions/Function0;)V", "m", "Landroidx/paging/p1;", "header", "Landroidx/recyclerview/widget/h;", "t", "(Landroidx/paging/p1;)Landroidx/recyclerview/widget/h;", "footer", "r", "v", "(Landroidx/paging/p1;Landroidx/paging/p1;)Landroidx/recyclerview/widget/h;", "a", "Z", "userSetRestorationPolicy", "Landroidx/paging/k;", "b", "Landroidx/paging/k;", "differ", "Lkotlinx/coroutines/flow/i;", "c", "Lkotlinx/coroutines/flow/i;", "h", "()Lkotlinx/coroutines/flow/i;", "loadStateFlow", "d", "i", "onPagesUpdatedFlow", "paging-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class l3<T, VH extends RecyclerView.e0> extends RecyclerView.h<VH> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f60319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final k<T> f60320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.flow.i<t> f60321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.flow.i<Unit> f60322d;

    /* JADX INFO: compiled from: PagingDataAdapter.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"androidx/paging/l3$a", "Landroidx/recyclerview/widget/RecyclerView$j;", "", "positionStart", "itemCount", "", "d", "(II)V", "paging-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends RecyclerView.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l3<T, VH> f60323a;

        a(l3<T, VH> l3Var) {
            this.f60323a = l3Var;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void d(int i10, int i11) {
            l3.d(this.f60323a);
            this.f60323a.unregisterAdapterDataObserver(this);
        }
    }

    /* JADX INFO: compiled from: PagingDataAdapter.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u0018\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\n\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"androidx/paging/l3$b", "Lkotlin/Function1;", "Landroidx/paging/t;", "", "loadStates", "d", "(Landroidx/paging/t;)V", "", "a", "Z", "ignoreNextEvent", "paging-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements Function1<t, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f60324a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l3<T, VH> f60325b;

        b(l3<T, VH> l3Var) {
            this.f60325b = l3Var;
        }

        public void d(t loadStates) {
            Intrinsics.p(loadStates, "loadStates");
            if (this.f60324a) {
                this.f60324a = false;
            } else if (loadStates.f().k() instanceof o1.c) {
                l3.d(this.f60325b);
                this.f60325b.l(this);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(t tVar) {
            d(tVar);
            return Unit.f107790a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public l3(@qd.l k.f<T> diffCallback) {
        this(diffCallback, (CoroutineContext) null, (CoroutineContext) null, 6, (DefaultConstructorMarker) null);
        Intrinsics.p(diffCallback, "diffCallback");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T, VH extends RecyclerView.e0> void d(l3<T, VH> l3Var) {
        if (l3Var.getStateRestorationPolicy() != RecyclerView.h.a.PREVENT || ((l3) l3Var).f60319a) {
            return;
        }
        l3Var.setStateRestorationPolicy(RecyclerView.h.a.ALLOW);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(p1 p1Var, t loadStates) {
        Intrinsics.p(loadStates, "loadStates");
        p1Var.f(loadStates.b());
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(p1 p1Var, t loadStates) {
        Intrinsics.p(loadStates, "loadStates");
        p1Var.f(loadStates.d());
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(p1 p1Var, p1 p1Var2, t loadStates) {
        Intrinsics.p(loadStates, "loadStates");
        p1Var.f(loadStates.d());
        p1Var2.f(loadStates.b());
        return Unit.f107790a;
    }

    public final void f(@qd.l Function1<? super t, Unit> listener) {
        Intrinsics.p(listener, "listener");
        this.f60320b.l(listener);
    }

    public final void g(@qd.l Function0<Unit> listener) {
        Intrinsics.p(listener, "listener");
        this.f60320b.n(listener);
    }

    @qd.m
    @androidx.annotation.l0
    protected final T getItem(@androidx.annotation.g0(from = 0) int i10) {
        return (T) this.f60320b.q(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int getItemCount() {
        return this.f60320b.r();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final long getItemId(int i10) {
        return super.getItemId(i10);
    }

    @qd.l
    public final kotlinx.coroutines.flow.i<t> h() {
        return this.f60321c;
    }

    @qd.l
    public final kotlinx.coroutines.flow.i<Unit> i() {
        return this.f60322d;
    }

    @qd.m
    @androidx.annotation.l0
    public final T j(@androidx.annotation.g0(from = 0) int i10) {
        return (T) this.f60320b.x(i10);
    }

    public final void k() {
        this.f60320b.y();
    }

    public final void l(@qd.l Function1<? super t, Unit> listener) {
        Intrinsics.p(listener, "listener");
        this.f60320b.z(listener);
    }

    public final void m(@qd.l Function0<Unit> listener) {
        Intrinsics.p(listener, "listener");
        this.f60320b.A(listener);
    }

    public final void n() {
        this.f60320b.B();
    }

    @qd.l
    public final c1<T> o() {
        return this.f60320b.C();
    }

    @qd.m
    public final Object p(@qd.l d3<T> d3Var, @qd.l Continuation<? super Unit> continuation) {
        Object objD = this.f60320b.D(d3Var, continuation);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f107790a;
    }

    public final void q(@qd.l androidx.lifecycle.d0 lifecycle, @qd.l d3<T> pagingData) {
        Intrinsics.p(lifecycle, "lifecycle");
        Intrinsics.p(pagingData, "pagingData");
        this.f60320b.E(lifecycle, pagingData);
    }

    @qd.l
    public final androidx.recyclerview.widget.h r(@qd.l final p1<?> footer) {
        Intrinsics.p(footer, "footer");
        f(new Function1() { // from class: androidx.paging.i3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return l3.s(footer, (t) obj);
            }
        });
        return new androidx.recyclerview.widget.h((RecyclerView.h<? extends RecyclerView.e0>[]) new RecyclerView.h[]{this, footer});
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final void setHasStableIds(boolean z10) {
        throw new UnsupportedOperationException("Stable ids are unsupported on PagingDataAdapter.");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public void setStateRestorationPolicy(@qd.l RecyclerView.h.a strategy) {
        Intrinsics.p(strategy, "strategy");
        this.f60319a = true;
        super.setStateRestorationPolicy(strategy);
    }

    @qd.l
    public final androidx.recyclerview.widget.h t(@qd.l final p1<?> header) {
        Intrinsics.p(header, "header");
        f(new Function1() { // from class: androidx.paging.k3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return l3.u(header, (t) obj);
            }
        });
        return new androidx.recyclerview.widget.h((RecyclerView.h<? extends RecyclerView.e0>[]) new RecyclerView.h[]{header, this});
    }

    @qd.l
    public final androidx.recyclerview.widget.h v(@qd.l final p1<?> header, @qd.l final p1<?> footer) {
        Intrinsics.p(header, "header");
        Intrinsics.p(footer, "footer");
        f(new Function1() { // from class: androidx.paging.j3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return l3.w(header, footer, (t) obj);
            }
        });
        return new androidx.recyclerview.widget.h((RecyclerView.h<? extends RecyclerView.e0>[]) new RecyclerView.h[]{header, this, footer});
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public l3(@qd.l k.f<T> diffCallback, @qd.l CoroutineContext mainDispatcher) {
        this(diffCallback, mainDispatcher, (CoroutineContext) null, 4, (DefaultConstructorMarker) null);
        Intrinsics.p(diffCallback, "diffCallback");
        Intrinsics.p(mainDispatcher, "mainDispatcher");
    }

    @JvmOverloads
    public l3(@qd.l k.f<T> diffCallback, @qd.l CoroutineContext mainDispatcher, @qd.l CoroutineContext workerDispatcher) {
        Intrinsics.p(diffCallback, "diffCallback");
        Intrinsics.p(mainDispatcher, "mainDispatcher");
        Intrinsics.p(workerDispatcher, "workerDispatcher");
        k<T> kVar = new k<>(diffCallback, new androidx.recyclerview.widget.b(this), mainDispatcher, workerDispatcher);
        this.f60320b = kVar;
        super.setStateRestorationPolicy(RecyclerView.h.a.PREVENT);
        registerAdapterDataObserver(new a(this));
        f(new b(this));
        this.f60321c = kVar.s();
        this.f60322d = kVar.u();
    }

    public /* synthetic */ l3(k.f fVar, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar, (i10 & 2) != 0 ? kotlinx.coroutines.j1.e() : coroutineContext, (i10 & 4) != 0 ? kotlinx.coroutines.j1.a() : coroutineContext2);
    }

    public /* synthetic */ l3(k.f fVar, kotlinx.coroutines.m0 m0Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar, (i10 & 2) != 0 ? kotlinx.coroutines.j1.e() : m0Var);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Superseded by constructors which accept CoroutineContext")
    public /* synthetic */ l3(k.f diffCallback, kotlinx.coroutines.m0 mainDispatcher) {
        this(diffCallback, (CoroutineContext) mainDispatcher, (CoroutineContext) kotlinx.coroutines.j1.a());
        Intrinsics.p(diffCallback, "diffCallback");
        Intrinsics.p(mainDispatcher, "mainDispatcher");
    }

    public /* synthetic */ l3(k.f fVar, kotlinx.coroutines.m0 m0Var, kotlinx.coroutines.m0 m0Var2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar, (i10 & 2) != 0 ? kotlinx.coroutines.j1.e() : m0Var, (i10 & 4) != 0 ? kotlinx.coroutines.j1.a() : m0Var2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Superseded by constructors which accept CoroutineContext")
    public /* synthetic */ l3(k.f diffCallback, kotlinx.coroutines.m0 mainDispatcher, kotlinx.coroutines.m0 workerDispatcher) {
        this(diffCallback, (CoroutineContext) mainDispatcher, (CoroutineContext) workerDispatcher);
        Intrinsics.p(diffCallback, "diffCallback");
        Intrinsics.p(mainDispatcher, "mainDispatcher");
        Intrinsics.p(workerDispatcher, "workerDispatcher");
    }
}