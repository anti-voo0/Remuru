package coil3.memory;

import coil3.request.p;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MemoryCacheService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a+\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcoil3/request/f;", "request", "Lcoil3/request/p;", "options", "", "", "a", "(Lcoil3/request/f;Lcoil3/request/p;)Ljava/util/Map;", "coil-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMemoryCacheService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MemoryCacheService.kt\ncoil3/memory/MemoryCacheServiceKt\n+ 2 collections.kt\ncoil3/util/CollectionsKt\n*L\n1#1,25:1\n50#2,4:26\n*S KotlinDebug\n*F\n+ 1 MemoryCacheService.kt\ncoil3/memory/MemoryCacheServiceKt\n*L\n17#1:26,4\n*E\n"})
public final class g {
    @qd.l
    public static final Map<String, String> a(@qd.l coil3.request.f fVar, @qd.l p pVar) {
        Map<String, String> mapT = fVar.t();
        if (!coil3.request.k.S(fVar).isEmpty()) {
            mapT = MapsKt.J0(mapT);
            List<q4.c> listS = coil3.request.k.S(fVar);
            int size = listS.size();
            for (int i10 = 0; i10 < size; i10++) {
                mapT.put(android.support.v4.media.a.a("coil#transformation_", i10), listS.get(i10).a());
            }
            mapT.put("coil#transformation_size", pVar.l().toString());
        }
        return mapT;
    }
}