package com.google.firebase.crashlytics;

import android.content.Context;
import android.content.pm.PackageManager;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.crashlytics.internal.common.a0;
import com.google.firebase.crashlytics.internal.common.c0;
import com.google.firebase.crashlytics.internal.common.f0;
import com.google.firebase.crashlytics.internal.common.o;
import com.google.firebase.crashlytics.internal.common.t;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: FirebaseCrashlytics.java */
/* JADX INFO: loaded from: classes5.dex */
public class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final String f88393b = "clx";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String f88394c = "crash";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f88395d = 500;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @m1
    final t f88396a;

    /* JADX INFO: compiled from: FirebaseCrashlytics.java */
    class a implements Continuation<Void, Object> {
        a() {
        }

        @Override // com.google.android.gms.tasks.Continuation
        public Object then(@o0 Task<Void> task) throws Exception {
            if (task.isSuccessful()) {
                return null;
            }
            com.google.firebase.crashlytics.internal.g.f().e("Error fetching settings.", task.getException());
            return null;
        }
    }

    /* JADX INFO: compiled from: FirebaseCrashlytics.java */
    class b implements Callable<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f88397a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t f88398b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.google.firebase.crashlytics.internal.settings.f f88399c;

        b(boolean z10, t tVar, com.google.firebase.crashlytics.internal.settings.f fVar) {
            this.f88397a = z10;
            this.f88398b = tVar;
            this.f88399c = fVar;
        }

        public Void a() throws Exception {
            if (!this.f88397a) {
                return null;
            }
            this.f88398b.j(this.f88399c);
            return null;
        }

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Void call() throws Exception {
            a();
            return null;
        }
    }

    private i(@o0 t tVar) {
        this.f88396a = tVar;
    }

    @o0
    public static i d() {
        i iVar = (i) com.google.firebase.g.p().l(i.class);
        if (iVar != null) {
            return iVar;
        }
        throw new NullPointerException("FirebaseCrashlytics component is not present.");
    }

    @q0
    static i e(@o0 com.google.firebase.g gVar, @o0 com.google.firebase.installations.k kVar, @o0 r6.a<com.google.firebase.crashlytics.internal.a> aVar, @o0 r6.a<com.google.firebase.analytics.connector.a> aVar2, @o0 r6.a<b7.a> aVar3) {
        Context contextN = gVar.n();
        String packageName = contextN.getPackageName();
        com.google.firebase.crashlytics.internal.g.f().g("Initializing Firebase Crashlytics 19.0.3 for " + packageName);
        com.google.firebase.crashlytics.internal.persistence.g gVar2 = new com.google.firebase.crashlytics.internal.persistence.g(contextN);
        a0 a0Var = new a0(gVar);
        f0 f0Var = new f0(contextN, packageName, kVar, a0Var);
        com.google.firebase.crashlytics.internal.d dVar = new com.google.firebase.crashlytics.internal.d(aVar);
        d dVar2 = new d(aVar2);
        ExecutorService executorServiceC = c0.c("Crashlytics Exception Handler");
        o oVar = new o(a0Var, gVar2);
        com.google.firebase.sessions.api.a.e(oVar);
        t tVar = new t(gVar, f0Var, dVar, a0Var, new com.google.firebase.crashlytics.a(dVar2), new com.google.firebase.crashlytics.b(dVar2), gVar2, executorServiceC, oVar, new com.google.firebase.crashlytics.internal.l(aVar3));
        String strJ = gVar.s().j();
        String strN = com.google.firebase.crashlytics.internal.common.k.n(contextN);
        List<com.google.firebase.crashlytics.internal.common.g> listJ = com.google.firebase.crashlytics.internal.common.k.j(contextN);
        com.google.firebase.crashlytics.internal.g.f().b("Mapping file ID is: " + strN);
        ArrayList arrayList = (ArrayList) listJ;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            com.google.firebase.crashlytics.internal.common.g gVar3 = (com.google.firebase.crashlytics.internal.common.g) obj;
            com.google.firebase.crashlytics.internal.g.f().b(String.format("Build id for %s on %s: %s", gVar3.c(), gVar3.a(), gVar3.b()));
        }
        try {
            com.google.firebase.crashlytics.internal.common.b bVarA = com.google.firebase.crashlytics.internal.common.b.a(contextN, f0Var, strJ, strN, listJ, new com.google.firebase.crashlytics.internal.f(contextN));
            com.google.firebase.crashlytics.internal.g.f().k("Installer package name is: " + bVarA.f88431d);
            ExecutorService executorServiceC2 = c0.c("com.google.firebase.crashlytics.startup");
            com.google.firebase.crashlytics.internal.settings.f fVarL = com.google.firebase.crashlytics.internal.settings.f.l(contextN, strJ, f0Var, new g6.b(), bVarA.f88433f, bVarA.f88434g, gVar2, a0Var);
            fVarL.p(executorServiceC2).continueWith(executorServiceC2, new a());
            Tasks.call(executorServiceC2, new b(tVar.t(bVarA, fVarL), tVar, fVarL));
            return new i(tVar);
        } catch (PackageManager.NameNotFoundException e10) {
            com.google.firebase.crashlytics.internal.g.f().e("Error retrieving app package info.", e10);
            return null;
        }
    }

    @o0
    public Task<Boolean> a() {
        return this.f88396a.e();
    }

    public void b() {
        this.f88396a.f();
    }

    public boolean c() {
        return this.f88396a.g();
    }

    public void f(@o0 String str) {
        this.f88396a.o(str);
    }

    public void g(@o0 Throwable th) {
        if (th == null) {
            com.google.firebase.crashlytics.internal.g.f().m("A null value was passed to recordException. Ignoring.");
        } else {
            this.f88396a.p(th);
        }
    }

    public void h() {
        this.f88396a.u();
    }

    public void i(@q0 Boolean bool) {
        this.f88396a.v(bool);
    }

    public void j(boolean z10) {
        this.f88396a.v(Boolean.valueOf(z10));
    }

    public void k(@o0 String str, double d10) {
        this.f88396a.w(str, Double.toString(d10));
    }

    public void l(@o0 String str, float f10) {
        this.f88396a.w(str, Float.toString(f10));
    }

    public void m(@o0 String str, int i10) {
        this.f88396a.w(str, Integer.toString(i10));
    }

    public void n(@o0 String str, long j10) {
        this.f88396a.w(str, Long.toString(j10));
    }

    public void o(@o0 String str, @o0 String str2) {
        this.f88396a.w(str, str2);
    }

    public void p(@o0 String str, boolean z10) {
        this.f88396a.w(str, Boolean.toString(z10));
    }

    public void q(@o0 h hVar) {
        this.f88396a.x(hVar.f88391a);
    }

    public void r(@o0 String str) {
        this.f88396a.z(str);
    }
}