package aa;

import com.sand.airdroidkids.requests.response.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: KidBrowserHistoryEntity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"", "Laa/f;", "Lcom/sand/airdroidkids/requests/response/l$b;", "a", "(Ljava/util/List;)Ljava/util/List;", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nKidBrowserHistoryEntity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KidBrowserHistoryEntity.kt\ncom/sand/airdroidkid/database/room/entity/KidBrowserHistoryEntityKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,55:1\n1563#2:56\n1634#2,3:57\n*S KotlinDebug\n*F\n+ 1 KidBrowserHistoryEntity.kt\ncom/sand/airdroidkid/database/room/entity/KidBrowserHistoryEntityKt\n*L\n41#1:56\n41#1:57,3\n*E\n"})
public final class g {
    @qd.l
    public static final List<l.b> a(@qd.l List<f> list) {
        Intrinsics.p(list, "<this>");
        List<f> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.d0(list2, 10));
        for (f fVar : list2) {
            arrayList.add(new l.b(fVar.x(), fVar.t(), fVar.s(), fVar.w(), fVar.v(), fVar.q(), fVar.r(), fVar.o(), fVar.p(), fVar.n()));
        }
        return arrayList;
    }
}