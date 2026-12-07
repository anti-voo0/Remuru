package androidx.work.impl.model;

import androidx.work.z0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.m0;

/* JADX INFO: compiled from: RawWorkInfoDao.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001a-\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/work/impl/model/g;", "Lkotlinx/coroutines/m0;", "dispatcher", "Lv3/g;", "query", "Lkotlinx/coroutines/flow/i;", "", "Landroidx/work/z0;", "a", "(Landroidx/work/impl/model/g;Lkotlinx/coroutines/m0;Lv3/g;)Lkotlinx/coroutines/flow/i;", "work-runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class h {
    @qd.l
    public static final kotlinx.coroutines.flow.i<List<z0>> a(@qd.l g gVar, @qd.l m0 dispatcher, @qd.l v3.g query) {
        Intrinsics.p(gVar, "<this>");
        Intrinsics.p(dispatcher, "dispatcher");
        Intrinsics.p(query, "query");
        return z.a(gVar.a(query), dispatcher);
    }
}