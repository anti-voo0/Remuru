package com.google.firebase.crashlytics.internal.common;

import android.app.ApplicationExitInfo;
import android.content.Context;
import androidx.annotation.m1;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.crashlytics.internal.model.g0;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SessionReportingCoordinator.java */
/* JADX INFO: loaded from: classes5.dex */
public class v0 implements v {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f88619g = "crash";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f88620h = "error";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f88621i = 4;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f88622j = 8;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f88623k = 8192;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w f88624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.crashlytics.internal.persistence.e f88625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.firebase.crashlytics.internal.send.b f88626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.firebase.crashlytics.internal.metadata.e f88627d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.firebase.crashlytics.internal.metadata.n f88628e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final f0 f88629f;

    v0(w wVar, com.google.firebase.crashlytics.internal.persistence.e eVar, com.google.firebase.crashlytics.internal.send.b bVar, com.google.firebase.crashlytics.internal.metadata.e eVar2, com.google.firebase.crashlytics.internal.metadata.n nVar, f0 f0Var) {
        this.f88624a = wVar;
        this.f88625b = eVar;
        this.f88626c = bVar;
        this.f88627d = eVar2;
        this.f88628e = nVar;
        this.f88629f = f0Var;
    }

    private g0.f.d g(g0.f.d dVar) {
        return h(dVar, this.f88627d, this.f88628e);
    }

    private g0.f.d h(g0.f.d dVar, com.google.firebase.crashlytics.internal.metadata.e eVar, com.google.firebase.crashlytics.internal.metadata.n nVar) {
        g0.f.d.b bVarH = dVar.h();
        String strC = eVar.c();
        if (strC != null) {
            g0.f.d.AbstractC0954d.a aVarA = g0.f.d.AbstractC0954d.a();
            aVarA.b(strC);
            bVarH.d(aVarA.a());
        } else {
            com.google.firebase.crashlytics.internal.g.f().k("No log data to include with this event.");
        }
        List<g0.d> listR = r(nVar.f());
        List<g0.d> listR2 = r(nVar.g());
        if (!listR.isEmpty() || !listR2.isEmpty()) {
            g0.f.d.a.AbstractC0943a abstractC0943aI = dVar.b().i();
            abstractC0943aI.e(listR);
            abstractC0943aI.g(listR2);
            bVarH.b(abstractC0943aI.a());
        }
        return bVarH.a();
    }

    private g0.f.d i(g0.f.d dVar) {
        return j(h(dVar, this.f88627d, this.f88628e), this.f88628e);
    }

    private g0.f.d j(g0.f.d dVar, com.google.firebase.crashlytics.internal.metadata.n nVar) {
        List<g0.f.d.e> listH = nVar.h();
        if (listH.isEmpty()) {
            return dVar;
        }
        g0.f.d.b bVarH = dVar.h();
        g0.f.d.AbstractC0955f.a aVarA = g0.f.d.AbstractC0955f.a();
        aVarA.b(listH);
        bVarH.e(aVarA.a());
        return bVarH.a();
    }

    @androidx.annotation.x0(api = 30)
    private static g0.a k(ApplicationExitInfo applicationExitInfo) {
        String strL = null;
        try {
            InputStream inputStreamA = m0.a(applicationExitInfo);
            if (inputStreamA != null) {
                strL = l(inputStreamA);
            }
        } catch (IOException e10) {
            com.google.firebase.crashlytics.internal.g.f().m("Could not get input trace in application exit info: " + n0.a(applicationExitInfo) + " Error: " + e10);
        }
        g0.a.b bVarA = g0.a.a();
        bVarA.c(o0.a(applicationExitInfo));
        bVarA.e(p0.a(applicationExitInfo));
        bVarA.g(applicationExitInfo.getReason());
        bVarA.i(applicationExitInfo.getTimestamp());
        bVarA.d(q0.a(applicationExitInfo));
        bVarA.f(applicationExitInfo.getPss());
        bVarA.h(applicationExitInfo.getRss());
        bVarA.j(strL);
        return bVarA.a();
    }

    @m1
    @androidx.annotation.x0(api = 19)
    public static String l(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int i10 = inputStream.read(bArr);
            if (i10 == -1) {
                return byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
            }
            byteArrayOutputStream.write(bArr, 0, i10);
        }
    }

    public static v0 m(Context context, f0 f0Var, com.google.firebase.crashlytics.internal.persistence.g gVar, b bVar, com.google.firebase.crashlytics.internal.metadata.e eVar, com.google.firebase.crashlytics.internal.metadata.n nVar, h6.d dVar, com.google.firebase.crashlytics.internal.settings.j jVar, k0 k0Var, o oVar) {
        return new v0(new w(context, f0Var, bVar, dVar, jVar), new com.google.firebase.crashlytics.internal.persistence.e(gVar, jVar, oVar), com.google.firebase.crashlytics.internal.send.b.b(context, jVar, k0Var), eVar, nVar, f0Var);
    }

    private x n(x xVar) {
        if (xVar.b().h() != null && xVar.b().g() != null) {
            return xVar;
        }
        e0 e0VarD = this.f88629f.d(true);
        return new c(xVar.b().u(e0VarD.f()).t(e0VarD.e()), xVar.d(), xVar.c());
    }

    @androidx.annotation.q0
    @androidx.annotation.x0(api = 30)
    private ApplicationExitInfo q(String str, List<ApplicationExitInfo> list) {
        long jQ = this.f88625b.q(str);
        Iterator<ApplicationExitInfo> it = list.iterator();
        while (it.hasNext()) {
            ApplicationExitInfo applicationExitInfoA = androidx.work.impl.utils.k.a(it.next());
            if (applicationExitInfoA.getTimestamp() < jQ) {
                return null;
            }
            if (applicationExitInfoA.getReason() == 6) {
                return applicationExitInfoA;
            }
        }
        return null;
    }

    @androidx.annotation.o0
    private static List<g0.d> r(@androidx.annotation.o0 Map<String, String> map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            g0.d.a aVarA = g0.d.a();
            aVarA.b(entry.getKey());
            aVarA.c(entry.getValue());
            arrayList.add(aVarA.a());
        }
        Collections.sort(arrayList, new t0());
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean u(@androidx.annotation.o0 Task<x> task) {
        if (!task.isSuccessful()) {
            com.google.firebase.crashlytics.internal.g.f().n("Crashlytics report could not be enqueued to DataTransport", task.getException());
            return false;
        }
        x result = task.getResult();
        com.google.firebase.crashlytics.internal.g.f().b("Crashlytics report successfully enqueued to DataTransport: " + result.d());
        File fileC = result.c();
        if (fileC.delete()) {
            com.google.firebase.crashlytics.internal.g.f().b("Deleted report file: " + fileC.getPath());
            return true;
        }
        com.google.firebase.crashlytics.internal.g.f().m("Crashlytics could not delete report file: " + fileC.getPath());
        return true;
    }

    private void v(@androidx.annotation.o0 Throwable th, @androidx.annotation.o0 Thread thread, @androidx.annotation.o0 String str, @androidx.annotation.o0 String str2, long j10, boolean z10) {
        this.f88625b.x(i(this.f88624a.d(th, thread, str2, j10, 4, 8, z10)), str, str2.equals("crash"));
    }

    public Task<Void> A(@androidx.annotation.o0 Executor executor) {
        return B(executor, null);
    }

    public Task<Void> B(@androidx.annotation.o0 Executor executor, @androidx.annotation.q0 String str) {
        List<x> listU = this.f88625b.u();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) listU;
        int size = arrayList2.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList2.get(i10);
            i10++;
            x xVar = (x) obj;
            if (str == null || str.equals(xVar.d())) {
                arrayList.add(this.f88626c.c(n(xVar), str != null).continueWith(executor, new Continuation() { // from class: com.google.firebase.crashlytics.internal.common.u0
                    @Override // com.google.android.gms.tasks.Continuation
                    public final Object then(Task task) {
                        return Boolean.valueOf(this.f88618a.u(task));
                    }
                }));
            }
        }
        return Tasks.whenAll(arrayList);
    }

    @Override // com.google.firebase.crashlytics.internal.common.v
    public void a(@androidx.annotation.o0 String str, long j10) {
        this.f88625b.y(this.f88624a.e(str, j10));
    }

    @Override // com.google.firebase.crashlytics.internal.common.v
    public void b(String str, String str2) {
        this.f88628e.m(str, str2);
    }

    @Override // com.google.firebase.crashlytics.internal.common.v
    public void c(long j10, String str) {
        this.f88627d.g(j10, str);
    }

    @Override // com.google.firebase.crashlytics.internal.common.v
    public void d(String str) {
        this.f88628e.q(str);
    }

    public void o(@androidx.annotation.o0 String str, @androidx.annotation.o0 List<i0> list, g0.a aVar) {
        com.google.firebase.crashlytics.internal.g.f().b("SessionReportingCoordinator#finalizeSessionWithNativeEvent");
        ArrayList arrayList = new ArrayList();
        Iterator<i0> it = list.iterator();
        while (it.hasNext()) {
            g0.e.b bVarB = it.next().b();
            if (bVarB != null) {
                arrayList.add(bVarB);
            }
        }
        com.google.firebase.crashlytics.internal.persistence.e eVar = this.f88625b;
        g0.e.a aVarA = g0.e.a();
        aVarA.b(Collections.unmodifiableList(arrayList));
        eVar.l(str, aVarA.a(), aVar);
    }

    public void p(long j10, @androidx.annotation.q0 String str) {
        this.f88625b.k(str, j10);
    }

    public boolean s() {
        return this.f88625b.r();
    }

    public SortedSet<String> t() {
        return this.f88625b.p();
    }

    public void w(@androidx.annotation.o0 Throwable th, @androidx.annotation.o0 Thread thread, @androidx.annotation.o0 String str, long j10) {
        com.google.firebase.crashlytics.internal.g.f().k("Persisting fatal event for session " + str);
        v(th, thread, str, "crash", j10, true);
    }

    public void x(@androidx.annotation.o0 Throwable th, @androidx.annotation.o0 Thread thread, @androidx.annotation.o0 String str, long j10) {
        com.google.firebase.crashlytics.internal.g.f().k("Persisting non-fatal event for session " + str);
        v(th, thread, str, "error", j10, false);
    }

    @androidx.annotation.x0(api = 30)
    public void y(String str, List<ApplicationExitInfo> list, com.google.firebase.crashlytics.internal.metadata.e eVar, com.google.firebase.crashlytics.internal.metadata.n nVar) {
        ApplicationExitInfo applicationExitInfoQ = q(str, list);
        if (applicationExitInfoQ == null) {
            com.google.firebase.crashlytics.internal.g.f().k("No relevant ApplicationExitInfo occurred during session: " + str);
            return;
        }
        g0.f.d dVarC = this.f88624a.c(k(applicationExitInfoQ));
        com.google.firebase.crashlytics.internal.g.f().b("Persisting anr for session " + str);
        this.f88625b.x(j(h(dVarC, eVar, nVar), nVar), str, true);
    }

    public void z() {
        this.f88625b.i();
    }
}