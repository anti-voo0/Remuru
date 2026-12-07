package androidx.paging;

import androidx.annotation.c1;
import androidx.paging.a3;
import androidx.paging.g1;
import androidx.paging.o1;
import androidx.paging.r2;
import androidx.paging.w3;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContiguousPagedList.jvmAndAndroid.kt */
/* JADX INFO: loaded from: classes3.dex */
@androidx.annotation.c1({c1.a.LIBRARY})
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b,\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0017\u0018\u0000 s*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u00042\u00020\u00052\b\u0012\u0004\u0012\u00028\u00010\u0006:\u0001tBi\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0012\u0012\b\u0010\u0014\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00010\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010$\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\u001eH\u0002¢\u0006\u0004\b$\u0010%J)\u0010&\u001a\u00020\u001e2\u0006\u0010\u0018\u001a\u00020\u00172\u0010\u0010\u001a\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00010\u0012H\u0016¢\u0006\u0004\b&\u0010'J\u001f\u0010*\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J'\u0010/\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020\u001e2\u0006\u0010-\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020\u001eH\u0001¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u001bH\u0016¢\u0006\u0004\b1\u00102J)\u00105\u001a\u00020\u001b2\u0018\u00104\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u001b03H\u0016¢\u0006\u0004\b5\u00106J\u001f\u00109\u001a\u00020\u001b2\u0006\u00107\u001a\u00020\u00172\u0006\u00108\u001a\u00020(H\u0016¢\u0006\u0004\b9\u0010+J\u0017\u0010<\u001a\u00020\u001b2\u0006\u0010;\u001a\u00020:H\u0017¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u001bH\u0016¢\u0006\u0004\b>\u00102J\u0017\u0010@\u001a\u00020\u001b2\u0006\u0010?\u001a\u00020:H\u0017¢\u0006\u0004\b@\u0010=J'\u0010D\u001a\u00020\u001b2\u0006\u0010A\u001a\u00020:2\u0006\u0010B\u001a\u00020:2\u0006\u0010C\u001a\u00020:H\u0017¢\u0006\u0004\bD\u0010EJ'\u0010G\u001a\u00020\u001b2\u0006\u0010F\u001a\u00020:2\u0006\u0010B\u001a\u00020:2\u0006\u0010C\u001a\u00020:H\u0017¢\u0006\u0004\bG\u0010EJ\u001f\u0010I\u001a\u00020\u001b2\u0006\u0010H\u001a\u00020:2\u0006\u0010?\u001a\u00020:H\u0016¢\u0006\u0004\bI\u0010JJ\u001f\u0010K\u001a\u00020\u001b2\u0006\u0010H\u001a\u00020:2\u0006\u0010?\u001a\u00020:H\u0016¢\u0006\u0004\bK\u0010JR#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00078\u0006¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\"\u0010\u000f\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bG\u0010P\u001a\u0004\bQ\u0010RR\u0016\u0010\u0014\u001a\u0004\u0018\u00018\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010W\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010Y\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010VR\u0016\u0010\\\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010^\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010[R\u0016\u0010`\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010VR\u0016\u0010b\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010VR\u0016\u0010d\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010[R\u0014\u0010f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010[R&\u0010k\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010g8\u0002X\u0082\u0004¢\u0006\f\n\u0004\bh\u0010i\u0012\u0004\bj\u00102R\u001c\u0010o\u001a\u0004\u0018\u00018\u00008VX\u0096\u0004¢\u0006\f\u0012\u0004\bn\u00102\u001a\u0004\bl\u0010mR\u0014\u0010r\u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bp\u0010q¨\u0006u"}, d2 = {"Landroidx/paging/x;", "", "K", "V", "Landroidx/paging/r2;", "Landroidx/paging/a3$a;", "Landroidx/paging/g1$b;", "Landroidx/paging/w3;", "pagingSource", "Lkotlinx/coroutines/r0;", "coroutineScope", "Lkotlinx/coroutines/m0;", "notifyDispatcher", "backgroundDispatcher", "Landroidx/paging/r2$a;", "boundaryCallback", "Landroidx/paging/r2$e;", "config", "Landroidx/paging/w3$b$c;", "initialPage", "initialLastKey", "<init>", "(Landroidx/paging/w3;Lkotlinx/coroutines/r0;Lkotlinx/coroutines/m0;Lkotlinx/coroutines/m0;Landroidx/paging/r2$a;Landroidx/paging/r2$e;Landroidx/paging/w3$b$c;Ljava/lang/Object;)V", "Landroidx/paging/r1;", "type", "", "page", "", "L0", "(Landroidx/paging/r1;Ljava/util/List;)V", "", "post", "M0", "(Z)V", "begin", "end", "H0", "(ZZ)V", "c", "(Landroidx/paging/r1;Landroidx/paging/w3$b$c;)Z", "Landroidx/paging/o1;", "state", "f", "(Landroidx/paging/r1;Landroidx/paging/o1;)V", "deferEmpty", "deferBegin", "deferEnd", "G0", "(ZZZ)V", "x0", "()V", "Lkotlin/Function2;", "callback", "G", "(Lkotlin/jvm/functions/Function2;)V", "loadType", "loadState", "y0", "", "index", "n0", "(I)V", "F", "count", "e", "leadingNulls", "changed", "added", "b", "(III)V", "endPosition", "l", "startOfDrops", "j", "(II)V", "i", "k", "Landroidx/paging/w3;", "X", "()Landroidx/paging/w3;", "Landroidx/paging/r2$a;", "I0", "()Landroidx/paging/r2$a;", "m", "Ljava/lang/Object;", "n", "I", "prependItemsRequested", "o", "appendItemsRequested", "p", "Z", "boundaryCallbackBeginDeferred", "q", "boundaryCallbackEndDeferred", "r", "lowestIndexAccessed", "s", "highestIndexAccessed", "t", "replacePagesWithNulls", "u", "shouldTrim", "Landroidx/paging/g1;", "v", "Landroidx/paging/g1;", "K0", "pager", "S", "()Ljava/lang/Object;", "J0", "lastKey", "i0", "()Z", "isDetached", "w", "a", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class x<K, V> extends r2<V> implements a3.a, g1.b<V> {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.l
    public static final a f60820w = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final w3<K, V> f60821k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.m
    private final r2.a<V> f60822l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.m
    private final K f60823m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f60824n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f60825o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f60826p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f60827q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f60828r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f60829s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f60830t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f60831u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private final g1<K, V> f60832v;

    /* JADX INFO: compiled from: ContiguousPagedList.jvmAndAndroid.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Landroidx/paging/x$a;", "", "<init>", "()V", "", "prefetchDistance", "index", "leadingNulls", "b", "(III)I", "itemsBeforeTrailingNulls", "a", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public final int a(int i10, int i11, int i12) {
            return ((i11 + i10) + 1) - i12;
        }

        public final int b(int i10, int i11, int i12) {
            return i10 - (i11 - i12);
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: ContiguousPagedList.jvmAndAndroid.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.paging.ContiguousPagedList$deferBoundaryCallbacks$1", f = "ContiguousPagedList.jvmAndAndroid.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60833a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f60834b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ x<K, V> f60835c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f60836d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f60837e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(boolean z10, x<K, V> xVar, boolean z11, boolean z12, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f60834b = z10;
            this.f60835c = xVar;
            this.f60836d = z11;
            this.f60837e = z12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f60834b, this.f60835c, this.f60836d, this.f60837e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f60833a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            if (this.f60834b) {
                this.f60835c.I0().getClass();
            }
            if (this.f60836d) {
                ((x) this.f60835c).f60826p = true;
            }
            if (this.f60837e) {
                ((x) this.f60835c).f60827q = true;
            }
            this.f60835c.M0(false);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: ContiguousPagedList.jvmAndAndroid.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.paging.ContiguousPagedList$tryDispatchBoundaryCallbacks$1", f = "ContiguousPagedList.jvmAndAndroid.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60838a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ x<K, V> f60839b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f60840c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f60841d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(x<K, V> xVar, boolean z10, boolean z11, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f60839b = xVar;
            this.f60840c = z10;
            this.f60841d = z11;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f60839b, this.f60840c, this.f60841d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f60838a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            this.f60839b.H0(this.f60840c, this.f60841d);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(@qd.l w3<K, V> pagingSource, @qd.l kotlinx.coroutines.r0 coroutineScope, @qd.l kotlinx.coroutines.m0 notifyDispatcher, @qd.l kotlinx.coroutines.m0 backgroundDispatcher, @qd.m r2.a<V> aVar, @qd.l r2.e config, @qd.l w3.b.c<K, V> initialPage, @qd.m K k10) {
        super(pagingSource, coroutineScope, notifyDispatcher, new a3(), config);
        Intrinsics.p(pagingSource, "pagingSource");
        Intrinsics.p(coroutineScope, "coroutineScope");
        Intrinsics.p(notifyDispatcher, "notifyDispatcher");
        Intrinsics.p(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.p(config, "config");
        Intrinsics.p(initialPage, "initialPage");
        this.f60821k = pagingSource;
        this.f60822l = aVar;
        this.f60823m = k10;
        this.f60828r = Integer.MAX_VALUE;
        this.f60829s = Integer.MIN_VALUE;
        this.f60831u = config.f60678e != Integer.MAX_VALUE;
        a3<V> a3VarH0 = h0();
        Intrinsics.n(a3VarH0, "null cannot be cast to non-null type androidx.paging.LegacyPageFetcher.KeyProvider<K of androidx.paging.ContiguousPagedList>");
        this.f60832v = new g1<>(coroutineScope, config, pagingSource, notifyDispatcher, backgroundDispatcher, this, a3VarH0);
        if (config.f60676c) {
            h0().x(initialPage.s() != Integer.MIN_VALUE ? initialPage.s() : 0, initialPage, initialPage.q() != Integer.MIN_VALUE ? initialPage.q() : 0, 0, this, (initialPage.s() == Integer.MIN_VALUE || initialPage.q() == Integer.MIN_VALUE) ? false : true);
        } else {
            h0().x(0, initialPage, 0, initialPage.s() != Integer.MIN_VALUE ? initialPage.s() : 0, this, false);
        }
        L0(r1.REFRESH, initialPage.o());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void H0(boolean z10, boolean z11) {
        if (z10) {
            r2.a<V> aVar = this.f60822l;
            Intrinsics.m(aVar);
            aVar.b((V) h0().n());
        }
        if (z11) {
            r2.a<V> aVar2 = this.f60822l;
            Intrinsics.m(aVar2);
            aVar2.a((V) h0().q());
        }
    }

    public static /* synthetic */ void J0() {
    }

    private static /* synthetic */ void K0() {
    }

    private final void L0(r1 r1Var, List<? extends V> list) {
        if (this.f60822l != null) {
            boolean z10 = false;
            boolean z11 = h0().m() == 0;
            boolean z12 = !z11 && r1Var == r1.PREPEND && list.isEmpty();
            if (!z11 && r1Var == r1.APPEND && list.isEmpty()) {
                z10 = true;
            }
            G0(z11, z12, z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void M0(boolean z10) {
        boolean z11 = this.f60826p && this.f60828r <= J().f60675b;
        boolean z12 = this.f60827q && this.f60829s >= (f0() - 1) - J().f60675b;
        if (z11 || z12) {
            if (z11) {
                this.f60826p = false;
            }
            if (z12) {
                this.f60827q = false;
            }
            if (z10) {
                kotlinx.coroutines.k.f(M(), U(), null, new c(this, z11, z12, null), 2, null);
            } else {
                H0(z11, z12);
            }
        }
    }

    @Override // androidx.paging.r2
    public void F() {
        this.f60832v.e();
    }

    @Override // androidx.paging.r2
    public void G(@qd.l Function2<? super r1, ? super o1, Unit> callback) {
        Intrinsics.p(callback, "callback");
        this.f60832v.g().a(callback);
    }

    @androidx.annotation.d
    public final void G0(boolean z10, boolean z11, boolean z12) {
        if (this.f60822l == null) {
            throw new IllegalStateException("Can't defer BoundaryCallback, no instance");
        }
        if (this.f60828r == Integer.MAX_VALUE) {
            this.f60828r = h0().m();
        }
        if (this.f60829s == Integer.MIN_VALUE) {
            this.f60829s = 0;
        }
        if (z10 || z11 || z12) {
            kotlinx.coroutines.k.f(M(), U(), null, new b(z10, this, z11, z12, null), 2, null);
        }
    }

    @qd.m
    public final r2.a<V> I0() {
        return this.f60822l;
    }

    @Override // androidx.paging.r2
    @qd.m
    public K S() {
        K kG;
        y3<K, V> y3VarW = h0().w(J());
        return (y3VarW == null || (kG = this.f60821k.g(y3VarW)) == null) ? this.f60823m : kG;
    }

    @Override // androidx.paging.r2
    @qd.l
    public final w3<K, V> X() {
        return this.f60821k;
    }

    @Override // androidx.paging.a3.a
    @androidx.annotation.l0
    public void b(int i10, int i11, int i12) {
        o0(i10, i11);
        p0(0, i12);
        this.f60828r += i12;
        this.f60829s += i12;
    }

    @Override // androidx.paging.g1.b
    public boolean c(@qd.l r1 type, @qd.l w3.b.c<?, V> page) {
        Intrinsics.p(type, "type");
        Intrinsics.p(page, "page");
        List<? extends V> listO = page.o();
        boolean z10 = true;
        boolean z11 = l0() > h0().s();
        boolean z12 = this.f60831u && h0().Q(J().f60678e, e0(), listO.size());
        r1 r1Var = r1.APPEND;
        if (type == r1Var) {
            if (!z12 || z11) {
                h0().j(page, this);
                int size = this.f60825o - listO.size();
                this.f60825o = size;
                if (size <= 0 || listO.isEmpty()) {
                }
            } else {
                this.f60825o = 0;
            }
            z10 = false;
        } else {
            if (type != r1.PREPEND) {
                throw new IllegalArgumentException("unexpected result type " + type);
            }
            if (z12 && z11) {
                this.f60824n = 0;
            } else {
                h0().I(page, this);
                int size2 = this.f60824n - listO.size();
                this.f60824n = size2;
                if (size2 <= 0 || listO.isEmpty()) {
                }
            }
            z10 = false;
        }
        if (this.f60831u) {
            if (z11) {
                if (!(this.f60832v.g().d() instanceof o1.b) && h0().X(this.f60830t, J().f60678e, e0(), this)) {
                    r2.f fVarG = this.f60832v.g();
                    r1 r1Var2 = r1.PREPEND;
                    o1.c.f60530b.getClass();
                    fVarG.i(r1Var2, o1.c.c());
                }
            } else if (!(this.f60832v.g().b() instanceof o1.b) && h0().U(this.f60830t, J().f60678e, e0(), this)) {
                r2.f fVarG2 = this.f60832v.g();
                o1.c.f60530b.getClass();
                fVarG2.i(r1Var, o1.c.c());
            }
        }
        L0(type, listO);
        return z10;
    }

    @Override // androidx.paging.a3.a
    @androidx.annotation.l0
    public void e(int i10) {
        p0(0, i10);
        this.f60830t = h0().c() > 0 || h0().e() > 0;
    }

    @Override // androidx.paging.g1.b
    public void f(@qd.l r1 type, @qd.l o1 state) {
        Intrinsics.p(type, "type");
        Intrinsics.p(state, "state");
        I(type, state);
    }

    @Override // androidx.paging.a3.a
    public void i(int i10, int i11) {
        o0(i10, i11);
    }

    @Override // androidx.paging.r2
    public boolean i0() {
        return this.f60832v.k();
    }

    @Override // androidx.paging.a3.a
    public void j(int i10, int i11) {
        q0(i10, i11);
    }

    @Override // androidx.paging.a3.a
    @androidx.annotation.l0
    public void l(int i10, int i11, int i12) {
        o0(i10, i11);
        p0(i10 + i11, i12);
    }

    @Override // androidx.paging.r2
    @androidx.annotation.l0
    public void n0(int i10) {
        a aVar = f60820w;
        int i11 = J().f60675b;
        int iC = h0().c();
        aVar.getClass();
        int i12 = i11 - (i10 - iC);
        int iA = aVar.a(J().f60675b, i10, h0().b() + h0().c());
        int iMax = Math.max(i12, this.f60824n);
        this.f60824n = iMax;
        if (iMax > 0) {
            this.f60832v.u();
        }
        int iMax2 = Math.max(iA, this.f60825o);
        this.f60825o = iMax2;
        if (iMax2 > 0) {
            this.f60832v.t();
        }
        this.f60828r = Math.min(this.f60828r, i10);
        this.f60829s = Math.max(this.f60829s, i10);
        M0(true);
    }

    @Override // androidx.paging.r2
    public void x0() {
        Runnable runnableC0;
        this.f60832v.o();
        if (!(this.f60832v.g().c() instanceof o1.a) || (runnableC0 = c0()) == null) {
            return;
        }
        runnableC0.run();
    }

    @Override // androidx.paging.r2
    public void y0(@qd.l r1 loadType, @qd.l o1 loadState) {
        Intrinsics.p(loadType, "loadType");
        Intrinsics.p(loadState, "loadState");
        this.f60832v.g().i(loadType, loadState);
    }
}