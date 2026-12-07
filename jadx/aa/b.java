package aa;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActivityContentDetectDbEntity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0000*\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Laa/a;", "Lcom/sand/airdroidkids/detect/model/f;", "b", "(Laa/a;)Lcom/sand/airdroidkids/detect/model/f;", "a", "(Lcom/sand/airdroidkids/detect/model/f;)Laa/a;", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class b {
    @qd.l
    public static final a a(@qd.l com.sand.airdroidkids.detect.model.f fVar) {
        Intrinsics.p(fVar, "<this>");
        return new a(0, fVar.m(), fVar.n(), fVar.j(), fVar.k(), fVar.o(), fVar.p(), 1, null);
    }

    @qd.l
    public static final com.sand.airdroidkids.detect.model.f b(@qd.l a aVar) {
        Intrinsics.p(aVar, "<this>");
        int iL = aVar.l();
        String strM = aVar.m();
        int iN = aVar.n();
        String strJ = aVar.j();
        String strK = aVar.k();
        String strO = aVar.o();
        return new com.sand.airdroidkids.detect.model.f(Integer.valueOf(iL), aVar.p(), strM, iN, strJ, strO, strK);
    }
}