package androidx.paging;

import androidx.annotation.c1;
import androidx.paging.r2;
import androidx.paging.w3;
import java.util.concurrent.Executor;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PagedList.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001as\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\r\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00018\u0000H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a-\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00018\u0000H\u0007¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"", "Key", "Value", "Landroidx/paging/d0;", "dataSource", "Landroidx/paging/r2$e;", "config", "Ljava/util/concurrent/Executor;", "notifyExecutor", "fetchExecutor", "Landroidx/paging/r2$a;", "boundaryCallback", "initialKey", "Landroidx/paging/r2;", "a", "(Landroidx/paging/d0;Landroidx/paging/r2$e;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;Landroidx/paging/r2$a;Ljava/lang/Object;)Landroidx/paging/r2;", "key", "Landroidx/paging/w3$a;", "c", "(Landroidx/paging/r2$e;Ljava/lang/Object;)Landroidx/paging/w3$a;", "paging-common"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class z2 {
    @Deprecated(message = "DataSource is deprecated and has been replaced by PagingSource")
    public static final /* synthetic */ r2 a(d0 dataSource, r2.e config, Executor notifyExecutor, Executor fetchExecutor, r2.a aVar, Object obj) {
        Intrinsics.p(dataSource, "dataSource");
        Intrinsics.p(config, "config");
        Intrinsics.p(notifyExecutor, "notifyExecutor");
        Intrinsics.p(fetchExecutor, "fetchExecutor");
        r2.b bVar = new r2.b(dataSource, config);
        bVar.i(notifyExecutor);
        bVar.f(fetchExecutor);
        bVar.c(aVar);
        bVar.g(obj);
        return bVar.a();
    }

    public static /* synthetic */ r2 b(d0 d0Var, r2.e eVar, Executor executor, Executor executor2, r2.a aVar, Object obj, int i10, Object obj2) {
        if ((i10 & 16) != 0) {
            aVar = null;
        }
        if ((i10 & 32) != 0) {
            obj = null;
        }
        return a(d0Var, eVar, executor, executor2, aVar, obj);
    }

    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public static final <Key> w3.a<Key> c(@qd.l r2.e eVar, @qd.m Key key) {
        Intrinsics.p(eVar, "<this>");
        return new w3.a.d(key, eVar.f60677d, eVar.f60676c);
    }
}