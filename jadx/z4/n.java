package z4;

import com.annimon.stream.function.z0;
import java.util.Calendar;

/* JADX INFO: compiled from: EventDayUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class n {
    public static /* synthetic */ boolean a(Calendar calendar, com.applandeo.materialcalendarview.m mVar) {
        return mVar.a().equals(calendar) && mVar.c() != 0;
    }

    public static /* synthetic */ boolean b(Calendar calendar, com.applandeo.materialcalendarview.m mVar) {
        return mVar.a().equals(calendar) && mVar.c() != 0;
    }

    public static com.annimon.stream.j<com.applandeo.materialcalendarview.m> c(final Calendar calendar, f fVar) {
        return com.annimon.stream.p.K0(fVar.q()).x(new z0() { // from class: z4.m
            @Override // com.annimon.stream.function.z0
            public final boolean test(Object obj) {
                return n.b(calendar, (com.applandeo.materialcalendarview.m) obj);
            }
        }).C();
    }

    public static boolean d(final Calendar calendar, f fVar) {
        if (fVar.q() != null || fVar.r()) {
            return com.annimon.stream.p.K0(fVar.q()).b(new z0() { // from class: z4.l
                @Override // com.annimon.stream.function.z0
                public final boolean test(Object obj) {
                    return n.a(calendar, (com.applandeo.materialcalendarview.m) obj);
                }
            });
        }
        return false;
    }
}