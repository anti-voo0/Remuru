package androidx.paging;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Pager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001BM\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00018\u0000\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0007\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n0\t¢\u0006\u0004\b\f\u0010\rB7\b\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00018\u0000\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n0\t¢\u0006\u0004\b\f\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0011J\r\u0010\u0013\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0011J\u0015\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00028\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u000f¢\u0006\u0004\b\u0017\u0010\u0011R&\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00188\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0019\u0012\u0004\b\u001a\u0010\u0011R)\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u001d0\u001c8\u0006¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b!\u0010\u0011\u001a\u0004\b\u001e\u0010 ¨\u0006#"}, d2 = {"Landroidx/paging/b3;", "", "Key", "Value", "Landroidx/paging/c3;", "config", "initialKey", "Landroidx/paging/h4;", "remoteMediator", "Lkotlin/Function0;", "Landroidx/paging/w3;", "pagingSourceFactory", "<init>", "(Landroidx/paging/c3;Ljava/lang/Object;Landroidx/paging/h4;Lkotlin/jvm/functions/Function0;)V", "(Landroidx/paging/c3;Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)V", "", "a", "()V", "e", "f", "item", "g", "(Ljava/lang/Object;)V", "h", "Landroidx/paging/c2;", "Landroidx/paging/c2;", "d", "pageFetcher", "Lkotlinx/coroutines/flow/i;", "Landroidx/paging/d3;", "b", "Lkotlinx/coroutines/flow/i;", "()Lkotlinx/coroutines/flow/i;", "c", "flow", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b3<Key, Value> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final c2<Key, Value> f59721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.flow.i<d3<Value>> f59722b;

    /* JADX INFO: compiled from: Pager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final /* synthetic */ class a extends FunctionReferenceImpl implements Function1<Continuation<? super w3<Key, Value>>, Object>, SuspendFunction {
        a(Object obj) {
            super(1, obj, f5.class, "create", "create(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super w3<Key, Value>> continuation) {
            return ((f5) this.receiver).e(continuation);
        }
    }

    /* JADX INFO: compiled from: Pager.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Key", "Value", "Landroidx/paging/w3;", "<anonymous>", "()Landroidx/paging/w3;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.paging.Pager$pageFetcher$2", f = "Pager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function1<Continuation<? super w3<Key, Value>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f59723a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function0<w3<Key, Value>> f59724b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(Function0<? extends w3<Key, Value>> function0, Continuation<? super b> continuation) {
            super(1, continuation);
            this.f59724b = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new b(this.f59724b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f59723a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            return this.f59724b.invoke();
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super w3<Key, Value>> continuation) {
            return ((b) create(continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public b3(@qd.l c3 config, @qd.l Function0<? extends w3<Key, Value>> pagingSourceFactory) {
        this(config, null, pagingSourceFactory, 2, null);
        Intrinsics.p(config, "config");
        Intrinsics.p(pagingSourceFactory, "pagingSourceFactory");
    }

    public static /* synthetic */ void c() {
    }

    private static /* synthetic */ void d() {
    }

    public final void a() {
        this.f59721a.l(r1.APPEND);
    }

    @qd.l
    public final kotlinx.coroutines.flow.i<d3<Value>> b() {
        return this.f59722b;
    }

    public final void e() {
        this.f59721a.l(r1.PREPEND);
    }

    public final void f() {
        this.f59721a.o();
    }

    public final void g(@qd.l Value item) {
        Intrinsics.p(item, "item");
        this.f59721a.m(item);
    }

    public final void h() {
        this.f59721a.p();
    }

    @k0
    public b3(@qd.l c3 config, @qd.m Key key, @qd.m h4<Key, Value> h4Var, @qd.l Function0<? extends w3<Key, Value>> pagingSourceFactory) {
        Intrinsics.p(config, "config");
        Intrinsics.p(pagingSourceFactory, "pagingSourceFactory");
        c2<Key, Value> c2Var = new c2<>(pagingSourceFactory instanceof f5 ? new a((f5) pagingSourceFactory) : new b(pagingSourceFactory, null), key, config, h4Var);
        this.f59721a = c2Var;
        this.f59722b = c2Var.i();
    }

    public /* synthetic */ b3(c3 c3Var, Object obj, h4 h4Var, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(c3Var, (i10 & 2) != 0 ? null : obj, h4Var, function0);
    }

    public /* synthetic */ b3(c3 c3Var, Object obj, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(c3Var, (i10 & 2) != 0 ? null : obj, function0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public b3(@qd.l c3 config, @qd.m Key key, @qd.l Function0<? extends w3<Key, Value>> pagingSourceFactory) {
        this(config, key, null, pagingSourceFactory);
        Intrinsics.p(config, "config");
        Intrinsics.p(pagingSourceFactory, "pagingSourceFactory");
    }
}