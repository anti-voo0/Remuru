package androidx.paging.compose;

import androidx.compose.runtime.e5;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.t8;
import androidx.paging.c1;
import androidx.paging.d3;
import androidx.paging.m3;
import androidx.paging.o3;
import androidx.paging.t;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.flow.k;
import kotlinx.coroutines.flow.m0;
import org.objectweb.asm.w;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: LazyPagingItems.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000E\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t*\u0001\u001b\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u001d\b\u0000\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u0004\u0018\u00018\u00002\u0006\u0010\f\u001a\u00020\u000bH\u0086\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u0004\u0018\u00018\u00002\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u000eJ\r\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\nJ\r\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\nJ\u0010\u0010\u0012\u001a\u00020\bH\u0080@¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\bH\u0080@¢\u0006\u0004\b\u0014\u0010\u0013R \u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR7\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0012\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R+\u0010,\u001a\u00020'2\u0006\u0010 \u001a\u00020'8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010!\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0011\u0010/\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00060"}, d2 = {"Landroidx/paging/compose/d;", "", "T", "Lkotlinx/coroutines/flow/i;", "Landroidx/paging/d3;", "flow", "<init>", "(Lkotlinx/coroutines/flow/i;)V", "", "o", "()V", "", "index", "f", "(I)Ljava/lang/Object;", "j", "l", "k", "d", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "a", "Lkotlinx/coroutines/flow/i;", "Lkotlin/coroutines/CoroutineContext;", "b", "Lkotlin/coroutines/CoroutineContext;", "mainDispatcher", "androidx/paging/compose/d$c", "c", "Landroidx/paging/compose/d$c;", "pagingDataPresenter", "Landroidx/paging/c1;", "<set-?>", "Landroidx/compose/runtime/e5;", "h", "()Landroidx/paging/c1;", "m", "(Landroidx/paging/c1;)V", "itemSnapshotList", "Landroidx/paging/t;", "i", "()Landroidx/paging/t;", "n", "(Landroidx/paging/t;)V", "loadState", "g", "()I", "itemCount", "paging-compose"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nLazyPagingItems.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyPagingItems.kt\nandroidx/paging/compose/LazyPagingItems\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,211:1\n85#2:212\n117#2,2:213\n85#2:215\n117#2,2:216\n*S KotlinDebug\n*F\n+ 1 LazyPagingItems.kt\nandroidx/paging/compose/LazyPagingItems\n*L\n84#1:212\n84#1:213,2\n153#1:215\n153#1:216,2\n*E\n"})
public final class d<T> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f59841f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final kotlinx.coroutines.flow.i<d3<T>> f59842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final CoroutineContext f59843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final c f59844c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final e5 f59845d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private final e5 f59846e;

    /* JADX INFO: compiled from: LazyPagingItems.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a<T> implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d<T> f59847a;

        a(d<T> dVar) {
            this.f59847a = dVar;
        }

        @Override // kotlinx.coroutines.flow.j
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(t tVar, Continuation<? super Unit> continuation) {
            this.f59847a.n(tVar);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: LazyPagingItems.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "T", "Landroidx/paging/d3;", "it", "", "<anonymous>", "(Landroidx/paging/d3;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.paging.compose.LazyPagingItems$collectPagingData$2", f = "LazyPagingItems.kt", i = {}, l = {w.f117656d3}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<d3<T>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f59848a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f59849b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ d<T> f59850c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(d<T> dVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f59850c = dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f59850c, continuation);
            bVar.f59849b = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f59848a;
            if (i10 == 0) {
                ResultKt.n(obj);
                d3<T> d3Var = (d3) this.f59849b;
                c cVar = ((d) this.f59850c).f59844c;
                this.f59848a = 1;
                if (cVar.p(d3Var, this) == coroutineSingletons) {
                    return coroutineSingletons;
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
        public final Object invoke(d3<T> d3Var, Continuation<? super Unit> continuation) {
            return ((b) create(d3Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: LazyPagingItems.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"androidx/paging/compose/d$c", "Landroidx/paging/o3;", "Landroidx/paging/m3;", "event", "", "w", "(Landroidx/paging/m3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "paging-compose"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends o3<T> {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ d<T> f59851m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(d<T> dVar, CoroutineContext coroutineContext, d3<T> d3Var) {
            super(coroutineContext, d3Var);
            this.f59851m = dVar;
        }

        @Override // androidx.paging.o3
        public Object w(m3<T> m3Var, Continuation<? super Unit> continuation) {
            this.f59851m.o();
            return Unit.f107790a;
        }
    }

    public d(@l kotlinx.coroutines.flow.i<d3<T>> iVar) {
        this.f59842a = iVar;
        CoroutineContext coroutineContextA = i.a();
        this.f59843b = coroutineContextA;
        c cVar = new c(this, coroutineContextA, iVar instanceof m0 ? (d3) CollectionsKt.L2(((m0) iVar).a()) : null);
        this.f59844c = cVar;
        this.f59845d = t8.l(cVar.C(), null, 2, null);
        t value = cVar.r().getValue();
        this.f59846e = t8.l(value == null ? new t(e.f59853b.k(), e.f59853b.j(), e.f59853b.i(), e.f59853b, null, 16, null) : value, null, 2, null);
    }

    private final void m(c1<T> c1Var) {
        this.f59845d.setValue(c1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n(t tVar) {
        this.f59846e.setValue(tVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o() {
        m(this.f59844c.C());
    }

    @m
    public final Object d(@l Continuation<? super Unit> continuation) {
        Object objCollect = new e0.g(this.f59844c.r()).collect(new a(this), continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f107790a;
    }

    @m
    public final Object e(@l Continuation<? super Unit> continuation) {
        Object objA = k.A(this.f59842a, new b(this, null), continuation);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : Unit.f107790a;
    }

    @m
    public final T f(int i10) {
        this.f59844c.q(i10);
        return (T) h().get(i10);
    }

    public final int g() {
        return h().c();
    }

    @l
    public final c1<T> h() {
        return (c1) this.f59845d.getValue();
    }

    @l
    public final t i() {
        return (t) this.f59846e.getValue();
    }

    @m
    public final T j(int i10) {
        return (T) h().get(i10);
    }

    public final void k() {
        this.f59844c.x();
    }

    public final void l() {
        this.f59844c.A();
    }
}