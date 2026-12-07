package androidx.work.impl;

import android.content.Context;
import androidx.annotation.c1;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Schedulers.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
public class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f65905a = "androidx.work.impl.background.gcm.GcmScheduler";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f65906b = androidx.work.d0.i("Schedulers");

    private y() {
    }

    public static /* synthetic */ void b(List list, androidx.work.impl.model.p pVar, androidx.work.c cVar, WorkDatabase workDatabase) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((v) it.next()).b(pVar.f());
        }
        f(cVar, workDatabase, list);
    }

    @androidx.annotation.o0
    static v c(@androidx.annotation.o0 Context context, @androidx.annotation.o0 WorkDatabase workDatabase, androidx.work.c configuration) {
        androidx.work.impl.background.systemjob.l lVar = new androidx.work.impl.background.systemjob.l(context, workDatabase, configuration);
        androidx.work.impl.utils.f0.e(context, SystemJobService.class, true);
        androidx.work.d0.e().getClass();
        return lVar;
    }

    private static void d(androidx.work.impl.model.y dao, androidx.work.b clock, List<androidx.work.impl.model.x> workSpecs) {
        if (workSpecs.size() > 0) {
            long jCurrentTimeMillis = clock.currentTimeMillis();
            Iterator<androidx.work.impl.model.x> it = workSpecs.iterator();
            while (it.hasNext()) {
                dao.J(it.next().f65617a, jCurrentTimeMillis);
            }
        }
    }

    public static void e(@androidx.annotation.o0 final List<v> schedulers, @androidx.annotation.o0 t processor, @androidx.annotation.o0 final Executor executor, @androidx.annotation.o0 final WorkDatabase workDatabase, @androidx.annotation.o0 final androidx.work.c configuration) {
        processor.e(new f() { // from class: androidx.work.impl.w
            @Override // androidx.work.impl.f
            public final void d(androidx.work.impl.model.p pVar, boolean z10) {
                executor.execute(new Runnable() { // from class: androidx.work.impl.x
                    @Override // java.lang.Runnable
                    public final void run() {
                        y.b(list, pVar, cVar, workDatabase);
                    }
                });
            }
        });
    }

    public static void f(@androidx.annotation.o0 androidx.work.c configuration, @androidx.annotation.o0 WorkDatabase workDatabase, @androidx.annotation.q0 List<v> schedulers) {
        if (schedulers == null || schedulers.size() == 0) {
            return;
        }
        androidx.work.impl.model.y yVarY0 = workDatabase.y0();
        workDatabase.j();
        try {
            List<androidx.work.impl.model.x> listW = yVarY0.w();
            d(yVarY0, configuration.a(), listW);
            List<androidx.work.impl.model.x> listM = yVarY0.M(configuration.h());
            d(yVarY0, configuration.a(), listM);
            ArrayList arrayList = (ArrayList) listM;
            arrayList.addAll(listW);
            List<androidx.work.impl.model.x> listO = yVarY0.o(200);
            workDatabase.n0();
            workDatabase.t();
            if (arrayList.size() > 0) {
                androidx.work.impl.model.x[] xVarArr = (androidx.work.impl.model.x[]) arrayList.toArray(new androidx.work.impl.model.x[arrayList.size()]);
                for (v vVar : schedulers) {
                    if (vVar.a()) {
                        vVar.c(xVarArr);
                    }
                }
            }
            ArrayList arrayList2 = (ArrayList) listO;
            if (arrayList2.size() > 0) {
                androidx.work.impl.model.x[] xVarArr2 = (androidx.work.impl.model.x[]) arrayList2.toArray(new androidx.work.impl.model.x[arrayList2.size()]);
                for (v vVar2 : schedulers) {
                    if (!vVar2.a()) {
                        vVar2.c(xVarArr2);
                    }
                }
            }
        } catch (Throwable th) {
            workDatabase.t();
            throw th;
        }
    }

    @androidx.annotation.q0
    private static v g(@androidx.annotation.o0 Context context, androidx.work.b clock) {
        try {
            v vVar = (v) Class.forName("androidx.work.impl.background.gcm.GcmScheduler").getConstructor(Context.class, androidx.work.b.class).newInstance(context, clock);
            androidx.work.d0.e().getClass();
            return vVar;
        } catch (Throwable unused) {
            androidx.work.d0.e().getClass();
            return null;
        }
    }
}