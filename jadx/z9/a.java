package z9;

import androidx.compose.runtime.internal.y0;
import com.sand.airdroidkid.database.KidContentDetectAlertDao;
import com.sand.airdroidkid.database.daoInterface.c;
import com.sand.airdroidkid.database.p;
import com.sand.airdroidkids.detect.model.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;

/* JADX INFO: compiled from: ContentDetectAlertGreenDao.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0016\u001a\u00020\u00152\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0012j\b\u0012\u0004\u0012\u00020\u0007`\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001b\u001a\u00020\u00152\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0012j\b\u0012\u0004\u0012\u00020\u0007`\u0013H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010$¨\u0006%"}, d2 = {"Lz9/a;", "Lcom/sand/airdroidkid/database/daoInterface/c;", "Lcom/sand/airdroidkid/database/KidContentDetectAlertDao;", "kidContentDetectAlertDao", "<init>", "(Lcom/sand/airdroidkid/database/KidContentDetectAlertDao;)V", "", "Lcom/sand/airdroidkids/detect/model/d;", "list", "Lcom/sand/airdroidkid/database/p;", "h", "(Ljava/util/List;)Ljava/util/List;", "contentAlertData", "g", "(Lcom/sand/airdroidkids/detect/model/d;)Lcom/sand/airdroidkid/database/p;", "dbAlertData", "f", "(Lcom/sand/airdroidkid/database/p;)Lcom/sand/airdroidkids/detect/model/d;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "alertList", "", "c", "(Ljava/util/ArrayList;)V", "alert", "e", "(Lcom/sand/airdroidkids/detect/model/d;)V", "a", "(Ljava/util/List;)V", "b", "()Ljava/util/ArrayList;", "", "m", "()I", "d", "()V", "Lcom/sand/airdroidkid/database/KidContentDetectAlertDao;", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nContentDetectAlertGreenDao.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContentDetectAlertGreenDao.kt\ncom/sand/airdroidkid/database/greenDao/ContentDetectAlertGreenDao\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,94:1\n1869#2,2:95\n1869#2,2:97\n1869#2,2:99\n*S KotlinDebug\n*F\n+ 1 ContentDetectAlertGreenDao.kt\ncom/sand/airdroidkid/database/greenDao/ContentDetectAlertGreenDao\n*L\n23#1:95,2\n39#1:97,2\n57#1:99,2\n*E\n"})
public final class a implements c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f119928b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final KidContentDetectAlertDao f119929a;

    @wb.a
    public a(@l KidContentDetectAlertDao kidContentDetectAlertDao) {
        Intrinsics.p(kidContentDetectAlertDao, "kidContentDetectAlertDao");
        this.f119929a = kidContentDetectAlertDao;
    }

    private final d f(p pVar) {
        Long lC = pVar.c();
        Intrinsics.o(lC, "getAlertTime(...)");
        long jLongValue = lC.longValue();
        String strF = pVar.f();
        Intrinsics.o(strF, "getPackageId(...)");
        String strB = pVar.b();
        Intrinsics.o(strB, "getAlertSource(...)");
        String strA = pVar.a();
        Intrinsics.o(strA, "getAlertContent(...)");
        Integer numL = pVar.l();
        Intrinsics.o(numL, "getSuspiciousTypeId(...)");
        int iIntValue = numL.intValue();
        String strK = pVar.k();
        String strH = pVar.h();
        Intrinsics.o(strH, "getSuspiciousCategory(...)");
        return new d(jLongValue, strF, strB, strA, iIntValue, strK, strH, (String) null, pVar.j(), pVar.i(), pVar.g(), pVar.d(), 128, (DefaultConstructorMarker) null);
    }

    private final p g(d dVar) {
        p pVar = new p();
        pVar.o(Long.valueOf(dVar.q()));
        pVar.r(dVar.v());
        pVar.n(dVar.p());
        pVar.m(dVar.o());
        pVar.x(Integer.valueOf(dVar.y()));
        pVar.w(dVar.x());
        pVar.t(dVar.r());
        pVar.v(dVar.w());
        pVar.u(dVar.t());
        pVar.s(dVar.u());
        pVar.p(dVar.s());
        return pVar;
    }

    private final List<p> h(List<d> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(g((d) it.next()));
        }
        return arrayList;
    }

    public void a(@l List<d> alertList) {
        Object next;
        Intrinsics.p(alertList, "alertList");
        ArrayList arrayList = new ArrayList();
        List<p> list = this.f119929a.queryBuilder().list();
        Intrinsics.o(list, "list(...)");
        for (p pVar : list) {
            Iterator<T> it = alertList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                d dVar = (d) next;
                long jQ = dVar.q();
                Long lC = pVar.c();
                if (lC != null && jQ == lC.longValue() && Intrinsics.g(dVar.x(), pVar.k())) {
                    break;
                }
            }
            if (((d) next) != null) {
                arrayList.add(pVar);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.f119929a.deleteInTx(arrayList);
    }

    @l
    public ArrayList<d> b() {
        ArrayList<d> arrayList = new ArrayList<>();
        List<p> list = this.f119929a.queryBuilder().list();
        Intrinsics.o(list, "list(...)");
        for (p pVar : list) {
            Intrinsics.m(pVar);
            arrayList.add(f(pVar));
        }
        return arrayList;
    }

    public void c(@l ArrayList<d> alertList) {
        Intrinsics.p(alertList, "alertList");
        this.f119929a.insertInTx(h(alertList));
    }

    public void d() {
        this.f119929a.deleteAll();
    }

    public void e(@l d alert) {
        Intrinsics.p(alert, "alert");
        this.f119929a.insertInTx(g(alert));
    }

    public int m() {
        return (int) this.f119929a.count();
    }
}