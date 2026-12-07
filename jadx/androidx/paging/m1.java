package androidx.paging;

import androidx.paging.d0;
import androidx.paging.r2;
import java.util.concurrent.Executor;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LivePagedListBuilder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001B%\b\u0017\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB%\b\u0017\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\b\u0010\fB+\b\u0017\u0012\u0018\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000e0\r\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\u0010B+\b\u0017\u0012\u0018\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000e0\r\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\b\u0010\u0011J!\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\b\u0010\u0016\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\"0!¢\u0006\u0004\b#\u0010$R(\u0010\u000f\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000e\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010%R\"\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\f\n\u0004\b(\u0010)\u0012\u0004\b(\u0010*R\u001c\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b+\u0010,\u0012\u0004\b+\u0010*R\u0018\u0010.\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010-R$\u0010\u001a\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b\u0014\u0010/\u0012\u0004\b&\u0010*R\u0016\u00102\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u00101¨\u00063"}, d2 = {"Landroidx/paging/m1;", "", "Key", "Value", "Landroidx/paging/d0$c;", "dataSourceFactory", "Landroidx/paging/r2$e;", "config", "<init>", "(Landroidx/paging/d0$c;Landroidx/paging/r2$e;)V", "", "pageSize", "(Landroidx/paging/d0$c;I)V", "Lkotlin/Function0;", "Landroidx/paging/w3;", "pagingSourceFactory", "(Lkotlin/jvm/functions/Function0;Landroidx/paging/r2$e;)V", "(Lkotlin/jvm/functions/Function0;I)V", "Lkotlinx/coroutines/r0;", "coroutineScope", "f", "(Lkotlinx/coroutines/r0;)Landroidx/paging/m1;", "key", "h", "(Ljava/lang/Object;)Landroidx/paging/m1;", "Landroidx/paging/r2$a;", "boundaryCallback", "e", "(Landroidx/paging/r2$a;)Landroidx/paging/m1;", "Ljava/util/concurrent/Executor;", "fetchExecutor", "g", "(Ljava/util/concurrent/Executor;)Landroidx/paging/m1;", "Landroidx/lifecycle/v0;", "Landroidx/paging/r2;", "a", "()Landroidx/lifecycle/v0;", "Lkotlin/jvm/functions/Function0;", "b", "Landroidx/paging/d0$c;", "c", "Landroidx/paging/r2$e;", "()V", "d", "Lkotlinx/coroutines/r0;", "Ljava/lang/Object;", "initialLoadKey", "Landroidx/paging/r2$a;", "Lkotlinx/coroutines/m0;", "Lkotlinx/coroutines/m0;", "fetchDispatcher", "paging-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated(message = "PagedList is deprecated and has been replaced by PagingData")
@SourceDebugExtension({"SMAP\nLivePagedListBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LivePagedListBuilder.kt\nandroidx/paging/LivePagedListBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,297:1\n1#2:298\n*E\n"})
public final class m1<Key, Value> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private final Function0<w3<Key, Value>> f60342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final d0.c<Key, Value> f60343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final r2.e f60344c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private kotlinx.coroutines.r0 f60345d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private Key f60346e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private r2.a<Value> f60347f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private kotlinx.coroutines.m0 f60348g;

    @Deprecated(message = "PagedList is deprecated and has been replaced by PagingData", replaceWith = @ReplaceWith(expression = "Pager(\n                PagingConfig(\n                    config.pageSize,\n                    config.prefetchDistance,\n                    config.enablePlaceholders,\n                    config.initialLoadSizeHint,\n                    config.maxSize\n                ),\n                initialLoadKey,\n                dataSourceFactory.asPagingSourceFactory(Dispatchers.IO)\n            ).liveData", imports = {"androidx.paging.Pager", "androidx.paging.PagingConfig", "androidx.paging.liveData", "kotlinx.coroutines.Dispatchers"}))
    public m1(@qd.l d0.c<Key, Value> dataSourceFactory, @qd.l r2.e config) {
        Intrinsics.p(dataSourceFactory, "dataSourceFactory");
        Intrinsics.p(config, "config");
        this.f60345d = kotlinx.coroutines.d2.f109322a;
        Executor executorG = androidx.arch.core.executor.c.g();
        Intrinsics.o(executorG, "getIOThreadExecutor(...)");
        this.f60348g = kotlinx.coroutines.z1.c(executorG);
        this.f60342a = null;
        this.f60343b = dataSourceFactory;
        this.f60344c = config;
    }

    private static /* synthetic */ void b() {
    }

    private static /* synthetic */ void c() {
    }

    private static /* synthetic */ void d() {
    }

    @qd.l
    public final androidx.lifecycle.v0<r2<Value>> a() {
        Function0<w3<Key, Value>> function0F = this.f60342a;
        if (function0F == null) {
            d0.c<Key, Value> cVar = this.f60343b;
            function0F = cVar != null ? cVar.f(this.f60348g) : null;
        }
        Function0<w3<Key, Value>> function0 = function0F;
        if (function0 == null) {
            throw new IllegalStateException("LivePagedList cannot be built without a PagingSourceFactory or DataSource.Factory");
        }
        kotlinx.coroutines.r0 r0Var = this.f60345d;
        Key key = this.f60346e;
        r2.e eVar = this.f60344c;
        r2.a<Value> aVar = this.f60347f;
        Executor executorI = androidx.arch.core.executor.c.i();
        Intrinsics.o(executorI, "getMainThreadExecutor(...)");
        return new l1(r0Var, key, eVar, aVar, function0, kotlinx.coroutines.z1.c(executorI), this.f60348g);
    }

    @qd.l
    public final m1<Key, Value> e(@qd.m r2.a<Value> aVar) {
        this.f60347f = aVar;
        return this;
    }

    @qd.l
    public final m1<Key, Value> f(@qd.l kotlinx.coroutines.r0 coroutineScope) {
        Intrinsics.p(coroutineScope, "coroutineScope");
        this.f60345d = coroutineScope;
        return this;
    }

    @qd.l
    public final m1<Key, Value> g(@qd.l Executor fetchExecutor) {
        Intrinsics.p(fetchExecutor, "fetchExecutor");
        this.f60348g = kotlinx.coroutines.z1.c(fetchExecutor);
        return this;
    }

    @qd.l
    public final m1<Key, Value> h(@qd.m Key key) {
        this.f60346e = key;
        return this;
    }

    @Deprecated(message = "PagedList is deprecated and has been replaced by PagingData", replaceWith = @ReplaceWith(expression = "Pager(\n                PagingConfig(pageSize),\n                initialLoadKey,\n                dataSourceFactory.asPagingSourceFactory(Dispatchers.IO)\n            ).liveData", imports = {"androidx.paging.Pager", "androidx.paging.PagingConfig", "androidx.paging.liveData", "kotlinx.coroutines.Dispatchers"}))
    public m1(@qd.l d0.c<Key, Value> dataSourceFactory, int i10) {
        Intrinsics.p(dataSourceFactory, "dataSourceFactory");
        r2.e.a aVar = new r2.e.a();
        aVar.e(i10);
        this(dataSourceFactory, aVar.a());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated(message = "PagedList is deprecated and has been replaced by PagingData", replaceWith = @ReplaceWith(expression = "Pager(\n                PagingConfig(\n                    config.pageSize,\n                    config.prefetchDistance,\n                    config.enablePlaceholders,\n                    config.initialLoadSizeHint,\n                    config.maxSize\n                ),\n                initialLoadKey,\n                this\n            ).liveData", imports = {"androidx.paging.Pager", "androidx.paging.PagingConfig", "androidx.paging.liveData"}))
    public m1(@qd.l Function0<? extends w3<Key, Value>> pagingSourceFactory, @qd.l r2.e config) {
        Intrinsics.p(pagingSourceFactory, "pagingSourceFactory");
        Intrinsics.p(config, "config");
        this.f60345d = kotlinx.coroutines.d2.f109322a;
        Executor executorG = androidx.arch.core.executor.c.g();
        Intrinsics.o(executorG, "getIOThreadExecutor(...)");
        this.f60348g = kotlinx.coroutines.z1.c(executorG);
        this.f60342a = pagingSourceFactory;
        this.f60343b = null;
        this.f60344c = config;
    }

    @Deprecated(message = "PagedList is deprecated and has been replaced by PagingData", replaceWith = @ReplaceWith(expression = "Pager(\n                PagingConfig(pageSize),\n                initialLoadKey,\n                this\n            ).liveData", imports = {"androidx.paging.Pager", "androidx.paging.PagingConfig", "androidx.paging.liveData"}))
    public m1(@qd.l Function0<? extends w3<Key, Value>> pagingSourceFactory, int i10) {
        Intrinsics.p(pagingSourceFactory, "pagingSourceFactory");
        r2.e.a aVar = new r2.e.a();
        aVar.e(i10);
        this(pagingSourceFactory, aVar.a());
    }
}