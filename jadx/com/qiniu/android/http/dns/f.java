package com.qiniu.android.http.dns;

import com.qiniu.android.storage.t;
import com.qiniu.android.transaction.a;
import com.qiniu.android.utils.w;

/* JADX INFO: compiled from: DnsPrefetchTransaction.java */
/* JADX INFO: loaded from: classes5.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f93711a;

    /* JADX INFO: compiled from: DnsPrefetchTransaction.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g.o().B();
            g.o().u();
        }
    }

    /* JADX INFO: compiled from: DnsPrefetchTransaction.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.qiniu.android.storage.c f93712a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.qiniu.android.common.f f93713b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ t f93714c;

        b(com.qiniu.android.storage.c cVar, com.qiniu.android.common.f fVar, t tVar) {
            this.f93712a = cVar;
            this.f93713b = fVar;
            this.f93714c = tVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            g.o().c(this.f93712a, this.f93713b, this.f93714c);
        }
    }

    /* JADX INFO: compiled from: DnsPrefetchTransaction.java */
    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String[] f93715a;

        c(String[] strArr) {
            this.f93715a = strArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            g.o().a(this.f93715a);
        }
    }

    /* JADX INFO: compiled from: DnsPrefetchTransaction.java */
    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g.o().d();
        }
    }

    private f() {
    }

    @Deprecated
    public static synchronized boolean a(com.qiniu.android.common.f fVar, t tVar) {
        return b(null, fVar, tVar);
    }

    public static synchronized boolean b(com.qiniu.android.storage.c cVar, com.qiniu.android.common.f fVar, t tVar) {
        if (!g.o().s()) {
            return false;
        }
        if (tVar != null && !w.d(tVar.f94255a)) {
            com.qiniu.android.transaction.a aVarF = com.qiniu.android.transaction.a.f();
            if (aVarF.e(tVar.f94255a)) {
                return false;
            }
            aVarF.b(new a.b(tVar.f94255a, 0, new b(cVar, fVar, tVar)));
            return true;
        }
        return false;
    }

    public static synchronized boolean c(String[] strArr) {
        if (!g.o().s()) {
            return false;
        }
        if (strArr != null && strArr.length != 0) {
            com.qiniu.android.transaction.a.f().b(new a.b(null, 0, new c(strArr)));
            return true;
        }
        return false;
    }

    public static synchronized boolean d() {
        if (f93711a) {
            return false;
        }
        if (!g.o().s()) {
            return false;
        }
        f93711a = true;
        com.qiniu.android.transaction.a.f().b(new a.b("loadDns", 0, new a()));
        return true;
    }

    public static synchronized boolean e() {
        if (!g.o().s()) {
            return false;
        }
        com.qiniu.android.transaction.a aVarF = com.qiniu.android.transaction.a.f();
        if (aVarF.e("dnsCheckWhetherCachedValidTransaction")) {
            return false;
        }
        aVarF.b(new a.b("dnsCheckWhetherCachedValidTransaction", 10, 120, new d()));
        return true;
    }
}