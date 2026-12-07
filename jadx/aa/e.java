package aa;

import com.sand.airdroidkids.viewmodel.h;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KidAskUseAppWithPinCodeAlertDbEntity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0000*\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Laa/d;", "Lcom/sand/airdroidkids/viewmodel/h$a$b;", "b", "(Laa/d;)Lcom/sand/airdroidkids/viewmodel/h$a$b;", "a", "(Lcom/sand/airdroidkids/viewmodel/h$a$b;)Laa/d;", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class e {
    @qd.l
    public static final d a(@qd.l h.a.b bVar) {
        Intrinsics.p(bVar, "<this>");
        h.c.a aVarI = bVar.i();
        h.c.a aVar = aVarI instanceof h.c.a ? aVarI : null;
        if (aVar != null) {
            return new d(0, aVar.d(), bVar.h(), bVar.j(), 1, null);
        }
        throw new IllegalArgumentException("Only app targets can be stored as app PIN alerts");
    }

    @qd.l
    public static final h.a.b b(@qd.l d dVar) {
        Intrinsics.p(dVar, "<this>");
        return new h.a.b("", dVar.j(), dVar.g(), new h.c.a(dVar.i()));
    }
}