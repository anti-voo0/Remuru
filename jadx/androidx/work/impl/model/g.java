package androidx.work.impl.model;

import androidx.lifecycle.v0;
import androidx.room.h1;
import androidx.work.impl.model.x;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: RawWorkInfoDao.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\b2\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\t\u0010\nJ#\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\f\u0010\rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Landroidx/work/impl/model/g;", "", "Lv3/g;", "query", "", "Landroidx/work/impl/model/x$c;", "c", "(Lv3/g;)Ljava/util/List;", "Landroidx/lifecycle/v0;", "b", "(Lv3/g;)Landroidx/lifecycle/v0;", "Lkotlinx/coroutines/flow/i;", "a", "(Lv3/g;)Lkotlinx/coroutines/flow/i;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.room.n
public interface g {
    @h1(observedEntities = {x.class})
    @qd.l
    kotlinx.coroutines.flow.i<List<x.c>> a(@qd.l v3.g gVar);

    @h1(observedEntities = {x.class})
    @qd.l
    v0<List<x.c>> b(@qd.l v3.g gVar);

    @h1(observedEntities = {x.class})
    @qd.l
    List<x.c> c(@qd.l v3.g gVar);
}