package androidx.work.impl.utils;

import android.text.TextUtils;
import androidx.annotation.c1;
import androidx.annotation.m1;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.x;
import androidx.work.z0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: EnqueueRunnable.java */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP})
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f65767a = androidx.work.d0.i("EnqueueRunnable");

    private h() {
    }

    @m1
    public static boolean a(@androidx.annotation.o0 androidx.work.impl.g0 workContinuation) {
        androidx.work.impl.c1 c1VarO = workContinuation.o();
        WorkDatabase workDatabaseU = c1VarO.U();
        workDatabaseU.j();
        try {
            i.a(workDatabaseU, c1VarO.o(), workContinuation);
            boolean zE = e(workContinuation);
            workDatabaseU.n0();
            return zE;
        } finally {
            workDatabaseU.t();
        }
    }

    public static void b(@androidx.annotation.o0 androidx.work.impl.g0 workContinuation) {
        if (workContinuation.p()) {
            throw new IllegalStateException("WorkContinuation has cycles (" + workContinuation + ")");
        }
        if (a(workContinuation)) {
            f(workContinuation);
        }
    }

    private static boolean c(@androidx.annotation.o0 androidx.work.impl.g0 workContinuation) {
        boolean zD = d(workContinuation.o(), workContinuation.n(), (String[]) ((HashSet) androidx.work.impl.g0.t(workContinuation)).toArray(new String[0]), workContinuation.l(), workContinuation.j());
        workContinuation.s();
        return zD;
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x0144  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean d(androidx.work.impl.c1 c1Var, @androidx.annotation.o0 List<? extends androidx.work.c1> list, String[] strArr, String str, androidx.work.o oVar) {
        boolean z10;
        boolean z11;
        boolean z12;
        WorkDatabase workDatabase;
        boolean z13;
        androidx.work.impl.model.b bVar;
        String[] strArr2 = strArr;
        long jCurrentTimeMillis = c1Var.o().a().currentTimeMillis();
        WorkDatabase workDatabaseU = c1Var.U();
        boolean z14 = strArr2 != null && strArr2.length > 0;
        if (z14) {
            z10 = false;
            z11 = false;
            z12 = true;
            for (String str2 : strArr2) {
                androidx.work.impl.model.x xVarG = workDatabaseU.y0().G(str2);
                if (xVarG == null) {
                    androidx.work.d0.e().getClass();
                    return false;
                }
                z0.c cVar = xVarG.f65618b;
                z12 &= cVar == z0.c.SUCCEEDED;
                if (cVar == z0.c.FAILED) {
                    z11 = true;
                } else if (cVar == z0.c.CANCELLED) {
                    z10 = true;
                }
            }
        } else {
            z10 = false;
            z11 = false;
            z12 = true;
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        if (zIsEmpty || z14) {
            workDatabase = workDatabaseU;
            z13 = false;
        } else {
            ArrayList arrayList = (ArrayList) workDatabaseU.y0().K(str);
            if (!arrayList.isEmpty()) {
                if (oVar == androidx.work.o.APPEND || oVar == androidx.work.o.APPEND_OR_REPLACE) {
                    androidx.work.impl.model.b bVarS0 = workDatabaseU.s0();
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj = arrayList.get(i10);
                        i10++;
                        WorkDatabase workDatabase2 = workDatabaseU;
                        x.b bVar2 = (x.b) obj;
                        if (bVarS0.e(bVar2.f65641a)) {
                            bVar = bVarS0;
                        } else {
                            z0.c cVar2 = bVar2.f65642b;
                            bVar = bVarS0;
                            boolean z15 = (cVar2 == z0.c.SUCCEEDED) & z12;
                            if (cVar2 == z0.c.FAILED) {
                                z11 = true;
                            } else if (cVar2 == z0.c.CANCELLED) {
                                z10 = true;
                            }
                            arrayList2.add(bVar2.f65641a);
                            z12 = z15;
                        }
                        bVarS0 = bVar;
                        workDatabaseU = workDatabase2;
                    }
                    workDatabase = workDatabaseU;
                    List list2 = arrayList2;
                    list2 = arrayList2;
                    if (oVar == androidx.work.o.APPEND_OR_REPLACE && (z10 || z11)) {
                        androidx.work.impl.model.y yVarY0 = workDatabase.y0();
                        ArrayList arrayList3 = (ArrayList) yVarY0.K(str);
                        int size2 = arrayList3.size();
                        int i11 = 0;
                        while (i11 < size2) {
                            Object obj2 = arrayList3.get(i11);
                            i11++;
                            yVarY0.b(((x.b) obj2).f65641a);
                        }
                        z10 = false;
                        z11 = false;
                        list2 = Collections.EMPTY_LIST;
                    }
                    strArr2 = (String[]) list2.toArray(strArr2);
                    z14 = strArr2.length > 0;
                } else {
                    if (oVar == androidx.work.o.KEEP) {
                        int size3 = arrayList.size();
                        int i12 = 0;
                        while (i12 < size3) {
                            Object obj3 = arrayList.get(i12);
                            i12++;
                            z0.c cVar3 = ((x.b) obj3).f65642b;
                            if (cVar3 == z0.c.ENQUEUED || cVar3 == z0.c.RUNNING) {
                                return false;
                            }
                        }
                    }
                    d.h(str, c1Var);
                    androidx.work.impl.model.y yVarY02 = workDatabaseU.y0();
                    int size4 = arrayList.size();
                    int i13 = 0;
                    while (i13 < size4) {
                        Object obj4 = arrayList.get(i13);
                        i13++;
                        yVarY02.b(((x.b) obj4).f65641a);
                    }
                    workDatabase = workDatabaseU;
                    z13 = true;
                }
            }
            z13 = false;
        }
        for (androidx.work.c1 c1Var2 : list) {
            androidx.work.impl.model.x xVarD = c1Var2.d();
            if (!z14 || z12) {
                xVarD.f65630n = jCurrentTimeMillis;
            } else if (z11) {
                xVarD.f65618b = z0.c.FAILED;
            } else if (z10) {
                xVarD.f65618b = z0.c.CANCELLED;
            } else {
                xVarD.f65618b = z0.c.BLOCKED;
            }
            if (xVarD.f65618b == z0.c.ENQUEUED) {
                z13 = true;
            }
            workDatabase.y0().f(i.e(c1Var.S(), xVarD));
            if (z14) {
                int length = strArr2.length;
                int i14 = 0;
                while (i14 < length) {
                    workDatabase.s0().a(new androidx.work.impl.model.a(c1Var2.b(), strArr2[i14]));
                    i14++;
                    strArr2 = strArr2;
                }
            }
            String[] strArr3 = strArr2;
            workDatabase.z0().c(c1Var2.b(), c1Var2.c());
            if (!zIsEmpty) {
                workDatabase.w0().a(new androidx.work.impl.model.q(str, c1Var2.b()));
            }
            strArr2 = strArr3;
        }
        return z13;
    }

    private static boolean e(@androidx.annotation.o0 androidx.work.impl.g0 workContinuation) {
        List<androidx.work.impl.g0> listM = workContinuation.m();
        boolean zE = false;
        if (listM != null) {
            for (androidx.work.impl.g0 g0Var : listM) {
                if (g0Var.r()) {
                    androidx.work.d0 d0VarE = androidx.work.d0.e();
                    TextUtils.join(", ", g0Var.k());
                    d0VarE.getClass();
                } else {
                    zE |= e(g0Var);
                }
            }
        }
        return c(workContinuation) | zE;
    }

    @m1
    public static void f(@androidx.annotation.o0 androidx.work.impl.g0 workContinuation) {
        androidx.work.impl.c1 c1VarO = workContinuation.o();
        androidx.work.impl.y.f(c1VarO.o(), c1VarO.U(), c1VarO.S());
    }
}