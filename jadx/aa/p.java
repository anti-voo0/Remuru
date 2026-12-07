package aa;

import com.sand.airdroidkids.requests.response.KidUploadSnapshotHttpData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SnapshotDataEntity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laa/o;", "Lcom/sand/airdroidkids/requests/response/KidUploadSnapshotHttpData$SnapshotData;", "a", "(Laa/o;)Lcom/sand/airdroidkids/requests/response/KidUploadSnapshotHttpData$SnapshotData;", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class p {
    @qd.l
    public static final KidUploadSnapshotHttpData.SnapshotData a(@qd.l o oVar) {
        Intrinsics.p(oVar, "<this>");
        return new KidUploadSnapshotHttpData.SnapshotData(Integer.valueOf(oVar.o()), Integer.valueOf(oVar.q()), oVar.k(), Integer.valueOf(oVar.p()), oVar.l(), oVar.n(), (KidUploadSnapshotHttpData.SnapshotImage) null, Long.valueOf(oVar.r()), 64, (DefaultConstructorMarker) null);
    }
}