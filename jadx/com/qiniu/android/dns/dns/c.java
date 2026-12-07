package com.qiniu.android.dns.dns;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: DnsResolver.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class c implements com.qiniu.android.dns.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static ScheduledExecutorService f93586f = Executors.newSingleThreadScheduledExecutor();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static ExecutorService f93587g = Executors.newFixedThreadPool(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f93588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String[] f93589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ExecutorService f93590d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final int f93591e;

    /* JADX INFO: compiled from: DnsResolver.java */
    class a implements Callable<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f93592a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f93593b;

        a(d dVar, String str) {
            this.f93592a = dVar;
            this.f93593b = str;
        }

        @Override // java.util.concurrent.Callable
        public Object call() throws Exception {
            synchronized (this.f93592a) {
                this.f93592a.notify();
                this.f93592a.f93603b = new IOException("resolver timeout for server:" + c.this.f93589c + " host:" + this.f93593b);
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: DnsResolver.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1003c f93595a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f93596b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f93597c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f93598d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ d f93599e;

        b(C1003c c1003c, String str, String str2, int i10, d dVar) {
            this.f93595a = c1003c;
            this.f93596b = str;
            this.f93597c = str2;
            this.f93598d = i10;
            this.f93599e = dVar;
        }

        @Override // java.lang.Runnable
        public void run() throws IOException {
            IOException iOException;
            com.qiniu.android.dns.dns.d dVarD = null;
            try {
                iOException = null;
                dVarD = c.this.d(this.f93595a, this.f93596b, this.f93597c, this.f93598d);
            } catch (Exception e10) {
                e10.printStackTrace();
                iOException = new IOException(e10);
            }
            synchronized (this.f93599e) {
                try {
                    d dVar = this.f93599e;
                    int i10 = dVar.f93604c + 1;
                    dVar.f93604c = i10;
                    if (dVar.f93602a == null) {
                        dVar.f93602a = dVarD;
                    }
                    if (dVar.f93603b == null) {
                        dVar.f93603b = iOException;
                    }
                    if (i10 == c.this.f93589c.length || this.f93599e.f93602a != null) {
                        this.f93599e.notify();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.qiniu.android.dns.dns.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DnsResolver.java */
    static class C1003c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Queue<Runnable> f93601a = new ConcurrentLinkedQueue();

        C1003c() {
        }

        void a(Runnable runnable) {
            if (runnable != null) {
                this.f93601a.add(runnable);
            }
        }

        void b() {
            for (Runnable runnable : this.f93601a) {
                if (runnable != null) {
                    runnable.run();
                }
            }
        }
    }

    /* JADX INFO: compiled from: DnsResolver.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        com.qiniu.android.dns.dns.d f93602a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        IOException f93603b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f93604c = 0;

        d() {
        }
    }

    public c(String str) {
        this(str, 1, 10);
    }

    private com.qiniu.android.dns.dns.d c(String str) throws IOException {
        return e(str, this.f93588b);
    }

    private com.qiniu.android.dns.dns.d e(String str, int i10) throws IOException {
        String[] strArr = this.f93589c;
        if (strArr == null || strArr.length == 0) {
            throw new IOException("server can not empty");
        }
        if (str == null || str.length() == 0) {
            throw new IOException("host can not empty");
        }
        C1003c c1003c = new C1003c();
        String[] strArr2 = this.f93589c;
        if (strArr2.length == 1 || this.f93590d == null) {
            com.qiniu.android.dns.dns.d dVarD = null;
            for (String str2 : strArr2) {
                dVarD = d(c1003c, str2, str, i10);
                if (dVarD != null) {
                    return dVarD;
                }
            }
            return dVarD;
        }
        d dVar = new d();
        f93586f.schedule(new a(dVar, str), this.f93591e, TimeUnit.SECONDS);
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = this.f93589c;
        int length = strArr3.length;
        int i11 = 0;
        while (i11 < length) {
            String str3 = str;
            arrayList.add(this.f93590d.submit(new b(c1003c, strArr3[i11], str3, i10, dVar)));
            i11++;
            str = str3;
        }
        synchronized (dVar) {
            try {
                dVar.wait();
            } catch (InterruptedException e10) {
                e10.printStackTrace();
            }
        }
        c1003c.b();
        IOException iOException = dVar.f93603b;
        if (iOException == null || dVar.f93602a != null) {
            return dVar.f93602a;
        }
        throw iOException;
    }

    @Override // com.qiniu.android.dns.c
    public com.qiniu.android.dns.f[] a(com.qiniu.android.dns.b bVar, com.qiniu.android.dns.e eVar) throws IOException {
        com.qiniu.android.dns.dns.d dVarE = e(bVar.f93570a, this.f93588b);
        if (dVarE == null) {
            throw new IOException("response is null");
        }
        List<com.qiniu.android.dns.f> listG = dVarE.g();
        if (listG == null || listG.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (com.qiniu.android.dns.f fVar : listG) {
            if (fVar.a() || fVar.c() || fVar.b()) {
                arrayList.add(fVar);
            }
        }
        return (com.qiniu.android.dns.f[]) arrayList.toArray(new com.qiniu.android.dns.f[0]);
    }

    abstract com.qiniu.android.dns.dns.d d(C1003c c1003c, String str, String str2, int i10) throws IOException;

    public c(String str, int i10) {
        this(str, 1, i10);
    }

    public c(String str, int i10, int i11) {
        this(str == null ? null : new String[]{str}, i10, i11, null);
    }

    public c(String[] strArr, int i10, int i11) {
        this.f93588b = i10;
        this.f93591e = i11 <= 0 ? 10 : i11;
        this.f93589c = strArr;
        this.f93590d = null;
    }

    public c(String[] strArr, int i10, int i11, ExecutorService executorService) {
        if (strArr != null && strArr.length > 1 && executorService == null) {
            executorService = f93587g;
        }
        this.f93588b = i10;
        this.f93591e = i11 <= 0 ? 10 : i11;
        this.f93589c = strArr;
        this.f93590d = executorService;
    }
}