package androidx.paging;

import androidx.paging.d0;
import androidx.paging.r2;
import java.util.concurrent.Executor;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LivePagedList.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001ao\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\f0\u000b\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00018\u00002\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001ao\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\f0\u000b\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u0006\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00018\u00002\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u007f\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\f0\u000b\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00140\u00132\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00018\u00002\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00072\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u007f\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\f0\u000b\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00140\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00018\u00002\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00072\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"", "Key", "Value", "Landroidx/paging/d0$c;", "Landroidx/paging/r2$e;", "config", "initialLoadKey", "Landroidx/paging/r2$a;", "boundaryCallback", "Ljava/util/concurrent/Executor;", "fetchExecutor", "Landroidx/lifecycle/v0;", "Landroidx/paging/r2;", "b", "(Landroidx/paging/d0$c;Landroidx/paging/r2$e;Ljava/lang/Object;Landroidx/paging/r2$a;Ljava/util/concurrent/Executor;)Landroidx/lifecycle/v0;", "", "pageSize", "a", "(Landroidx/paging/d0$c;ILjava/lang/Object;Landroidx/paging/r2$a;Ljava/util/concurrent/Executor;)Landroidx/lifecycle/v0;", "Lkotlin/Function0;", "Landroidx/paging/w3;", "Lkotlinx/coroutines/r0;", "coroutineScope", "Lkotlinx/coroutines/m0;", "fetchDispatcher", "d", "(Lkotlin/jvm/functions/Function0;Landroidx/paging/r2$e;Ljava/lang/Object;Landroidx/paging/r2$a;Lkotlinx/coroutines/r0;Lkotlinx/coroutines/m0;)Landroidx/lifecycle/v0;", "c", "(Lkotlin/jvm/functions/Function0;ILjava/lang/Object;Landroidx/paging/r2$a;Lkotlinx/coroutines/r0;Lkotlinx/coroutines/m0;)Landroidx/lifecycle/v0;", "paging-runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class n1 {
    @Deprecated(message = "PagedList is deprecated and has been replaced by PagingData", replaceWith = @ReplaceWith(expression = "Pager(\n            PagingConfig(pageSize),\n            initialLoadKey,\n            this.asPagingSourceFactory(fetchExecutor.asCoroutineDispatcher())\n        ).liveData", imports = {"androidx.paging.Pager", "androidx.paging.PagingConfig", "androidx.paging.liveData", "kotlinx.coroutines.asCoroutineDispatcher"}))
    @qd.l
    public static final <Key, Value> androidx.lifecycle.v0<r2<Value>> a(@qd.l d0.c<Key, Value> cVar, int i10, @qd.m Key key, @qd.m r2.a<Value> aVar, @qd.l Executor fetchExecutor) {
        Intrinsics.p(cVar, "<this>");
        Intrinsics.p(fetchExecutor, "fetchExecutor");
        m1 m1Var = new m1(cVar, y2.b(i10, 0, false, 0, 0, 30, null));
        m1Var.h(key);
        m1Var.e(aVar);
        m1Var.g(fetchExecutor);
        return m1Var.a();
    }

    @Deprecated(message = "PagedList is deprecated and has been replaced by PagingData", replaceWith = @ReplaceWith(expression = "Pager(\n            PagingConfig(\n                config.pageSize,\n                config.prefetchDistance,\n                config.enablePlaceholders,\n                config.initialLoadSizeHint,\n                config.maxSize\n            ),\n            initialLoadKey,\n            this.asPagingSourceFactory(fetchExecutor.asCoroutineDispatcher())\n        ).liveData", imports = {"androidx.paging.Pager", "androidx.paging.PagingConfig", "androidx.paging.liveData", "kotlinx.coroutines.asCoroutineDispatcher"}))
    @qd.l
    public static final <Key, Value> androidx.lifecycle.v0<r2<Value>> b(@qd.l d0.c<Key, Value> cVar, @qd.l r2.e config, @qd.m Key key, @qd.m r2.a<Value> aVar, @qd.l Executor fetchExecutor) {
        Intrinsics.p(cVar, "<this>");
        Intrinsics.p(config, "config");
        Intrinsics.p(fetchExecutor, "fetchExecutor");
        m1 m1Var = new m1(cVar, config);
        m1Var.h(key);
        m1Var.e(aVar);
        m1Var.g(fetchExecutor);
        return m1Var.a();
    }

    @Deprecated(message = "PagedList is deprecated and has been replaced by PagingData", replaceWith = @ReplaceWith(expression = "Pager(\n            PagingConfig(pageSize),\n            initialLoadKey,\n            this\n        ).liveData", imports = {"androidx.paging.Pager", "androidx.paging.PagingConfig", "androidx.paging.liveData"}))
    @qd.l
    public static final <Key, Value> androidx.lifecycle.v0<r2<Value>> c(@qd.l Function0<? extends w3<Key, Value>> function0, int i10, @qd.m Key key, @qd.m r2.a<Value> aVar, @qd.l kotlinx.coroutines.r0 coroutineScope, @qd.l kotlinx.coroutines.m0 fetchDispatcher) {
        Intrinsics.p(function0, "<this>");
        Intrinsics.p(coroutineScope, "coroutineScope");
        Intrinsics.p(fetchDispatcher, "fetchDispatcher");
        r2.e.a aVar2 = new r2.e.a();
        aVar2.e(i10);
        r2.e eVarA = aVar2.a();
        Executor executorI = androidx.arch.core.executor.c.i();
        Intrinsics.o(executorI, "getMainThreadExecutor(...)");
        return new l1(coroutineScope, key, eVarA, aVar, function0, kotlinx.coroutines.z1.c(executorI), fetchDispatcher);
    }

    @Deprecated(message = "PagedList is deprecated and has been replaced by PagingData", replaceWith = @ReplaceWith(expression = "Pager(\n            PagingConfig(\n                config.pageSize,\n                config.prefetchDistance,\n                config.enablePlaceholders,\n                config.initialLoadSizeHint,\n                config.maxSize\n            ),\n            initialLoadKey,\n            this\n        ).liveData", imports = {"androidx.paging.Pager", "androidx.paging.PagingConfig", "androidx.paging.liveData"}))
    @qd.l
    public static final <Key, Value> androidx.lifecycle.v0<r2<Value>> d(@qd.l Function0<? extends w3<Key, Value>> function0, @qd.l r2.e config, @qd.m Key key, @qd.m r2.a<Value> aVar, @qd.l kotlinx.coroutines.r0 coroutineScope, @qd.l kotlinx.coroutines.m0 fetchDispatcher) {
        Intrinsics.p(function0, "<this>");
        Intrinsics.p(config, "config");
        Intrinsics.p(coroutineScope, "coroutineScope");
        Intrinsics.p(fetchDispatcher, "fetchDispatcher");
        Executor executorI = androidx.arch.core.executor.c.i();
        Intrinsics.o(executorI, "getMainThreadExecutor(...)");
        return new l1(coroutineScope, key, config, aVar, function0, kotlinx.coroutines.z1.c(executorI), fetchDispatcher);
    }

    public static /* synthetic */ androidx.lifecycle.v0 e(d0.c cVar, int i10, Object obj, r2.a aVar, Executor executor, int i11, Object obj2) {
        if ((i11 & 2) != 0) {
            obj = null;
        }
        if ((i11 & 4) != 0) {
            aVar = null;
        }
        if ((i11 & 8) != 0) {
            executor = androidx.arch.core.executor.c.g();
            Intrinsics.o(executor, "getIOThreadExecutor(...)");
        }
        return a(cVar, i10, obj, aVar, executor);
    }

    public static /* synthetic */ androidx.lifecycle.v0 f(d0.c cVar, r2.e eVar, Object obj, r2.a aVar, Executor executor, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            obj = null;
        }
        if ((i10 & 4) != 0) {
            aVar = null;
        }
        if ((i10 & 8) != 0) {
            executor = androidx.arch.core.executor.c.g();
            Intrinsics.o(executor, "getIOThreadExecutor(...)");
        }
        return b(cVar, eVar, obj, aVar, executor);
    }

    public static /* synthetic */ androidx.lifecycle.v0 g(Function0 function0, int i10, Object obj, r2.a aVar, kotlinx.coroutines.r0 r0Var, kotlinx.coroutines.m0 m0Var, int i11, Object obj2) {
        if ((i11 & 2) != 0) {
            obj = null;
        }
        if ((i11 & 4) != 0) {
            aVar = null;
        }
        if ((i11 & 8) != 0) {
            r0Var = kotlinx.coroutines.d2.f109322a;
        }
        if ((i11 & 16) != 0) {
            Executor executorG = androidx.arch.core.executor.c.g();
            Intrinsics.o(executorG, "getIOThreadExecutor(...)");
            m0Var = kotlinx.coroutines.z1.c(executorG);
        }
        return c(function0, i10, obj, aVar, r0Var, m0Var);
    }

    public static /* synthetic */ androidx.lifecycle.v0 h(Function0 function0, r2.e eVar, Object obj, r2.a aVar, kotlinx.coroutines.r0 r0Var, kotlinx.coroutines.m0 m0Var, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            obj = null;
        }
        if ((i10 & 4) != 0) {
            aVar = null;
        }
        if ((i10 & 8) != 0) {
            r0Var = kotlinx.coroutines.d2.f109322a;
        }
        if ((i10 & 16) != 0) {
            Executor executorG = androidx.arch.core.executor.c.g();
            Intrinsics.o(executorG, "getIOThreadExecutor(...)");
            m0Var = kotlinx.coroutines.z1.c(executorG);
        }
        return d(function0, eVar, obj, aVar, r0Var, m0Var);
    }
}