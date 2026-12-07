package aa;

import com.sand.airdroidkid.common.requests.base.EncryptImageInfo;
import com.sand.airdroidkids.requests.response.b;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: KidImageDetectDataEntity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"", "Laa/l;", "Lcom/sand/airdroidkids/requests/response/b$a;", "a", "(Ljava/util/List;)Ljava/util/List;", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nKidImageDetectDataEntity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KidImageDetectDataEntity.kt\ncom/sand/airdroidkid/database/room/entity/KidImageDetectDataEntityKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,66:1\n1563#2:67\n1634#2,3:68\n*S KotlinDebug\n*F\n+ 1 KidImageDetectDataEntity.kt\ncom/sand/airdroidkid/database/room/entity/KidImageDetectDataEntityKt\n*L\n41#1:67\n41#1:68,3\n*E\n"})
public final class m {
    @qd.l
    public static final List<b.a> a(@qd.l List<l> list) {
        Intrinsics.p(list, "<this>");
        List<l> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.d0(list2, 10));
        for (l lVar : list2) {
            arrayList.add(new b.a(lVar.D(), new b.b(new EncryptImageInfo(lVar.y(), lVar.x(), lVar.w(), lVar.B(), lVar.z(), lVar.C(), lVar.A()), new EncryptImageInfo(lVar.G(), lVar.F(), lVar.E(), lVar.J(), lVar.H(), lVar.K(), lVar.I())), lVar.L()));
        }
        return arrayList;
    }
}