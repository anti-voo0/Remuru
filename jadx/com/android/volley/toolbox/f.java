package com.android.volley.toolbox;

import android.os.SystemClock;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.android.volley.AuthFailureError;
import com.android.volley.VolleyError;
import com.android.volley.b;
import com.android.volley.toolbox.c;
import com.android.volley.toolbox.v;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: BasicAsyncNetwork.java */
/* JADX INFO: loaded from: classes3.dex */
public class f extends com.android.volley.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.android.volley.toolbox.c f72651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final h f72652e;

    /* JADX INFO: compiled from: BasicAsyncNetwork.java */
    class a implements c.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.android.volley.n f72653a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f72654b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b.InterfaceC0722b f72655c;

        a(com.android.volley.n nVar, long j10, b.InterfaceC0722b interfaceC0722b) {
            this.f72653a = nVar;
            this.f72654b = j10;
            this.f72655c = interfaceC0722b;
        }

        @Override // com.android.volley.toolbox.c.b
        public void a(IOException iOException) {
            f.this.m(this.f72653a, this.f72655c, iOException, this.f72654b, null, null);
        }

        @Override // com.android.volley.toolbox.c.b
        public void b(AuthFailureError authFailureError) {
            this.f72655c.a(authFailureError);
        }

        @Override // com.android.volley.toolbox.c.b
        public void c(n nVar) {
            f.this.n(this.f72653a, this.f72654b, nVar, this.f72655c);
        }
    }

    /* JADX INFO: compiled from: BasicAsyncNetwork.java */
    public static class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int f72657c = 4096;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @o0
        private com.android.volley.toolbox.c f72658a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private h f72659b = null;

        public b(@o0 com.android.volley.toolbox.c cVar) {
            this.f72658a = cVar;
        }

        public f a() {
            if (this.f72659b == null) {
                this.f72659b = new h(4096);
            }
            return new f(this.f72658a, this.f72659b, null);
        }

        public b b(h hVar) {
            this.f72659b = hVar;
            return this;
        }
    }

    /* JADX INFO: compiled from: BasicAsyncNetwork.java */
    private class c<T> extends com.android.volley.p<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final com.android.volley.n<T> f72660b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final v.b f72661c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final b.InterfaceC0722b f72662d;

        c(com.android.volley.n<T> nVar, v.b bVar, b.InterfaceC0722b interfaceC0722b) {
            super(nVar);
            this.f72660b = nVar;
            this.f72661c = bVar;
            this.f72662d = interfaceC0722b;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                v.a(this.f72660b, this.f72661c);
                f.this.e(this.f72660b, this.f72662d);
            } catch (VolleyError e10) {
                this.f72662d.a(e10);
            }
        }
    }

    /* JADX INFO: compiled from: BasicAsyncNetwork.java */
    private class d<T> extends com.android.volley.p<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        InputStream f72664b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        n f72665c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        com.android.volley.n<T> f72666d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        b.InterfaceC0722b f72667e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f72668f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        List<com.android.volley.i> f72669g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f72670h;

        d(InputStream inputStream, n nVar, com.android.volley.n<T> nVar2, b.InterfaceC0722b interfaceC0722b, long j10, List<com.android.volley.i> list, int i10) {
            super(nVar2);
            this.f72664b = inputStream;
            this.f72665c = nVar;
            this.f72666d = nVar2;
            this.f72667e = interfaceC0722b;
            this.f72668f = j10;
            this.f72669g = list;
            this.f72670h = i10;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            try {
                f.this.o(this.f72668f, this.f72670h, this.f72665c, this.f72666d, this.f72667e, this.f72669g, v.c(this.f72664b, this.f72665c.c(), f.this.f72652e));
            } catch (IOException e10) {
                f.this.m(this.f72666d, this.f72667e, e10, this.f72668f, this.f72665c, null);
            }
        }
    }

    private f(com.android.volley.toolbox.c cVar, h hVar) {
        this.f72651d = cVar;
        this.f72652e = hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(com.android.volley.n<?> nVar, b.InterfaceC0722b interfaceC0722b, IOException iOException, long j10, @q0 n nVar2, @q0 byte[] bArr) {
        try {
            b().execute(new c(nVar, v.e(nVar, iOException, j10, nVar2, bArr), interfaceC0722b));
        } catch (VolleyError e10) {
            interfaceC0722b.a(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(com.android.volley.n<?> nVar, long j10, n nVar2, b.InterfaceC0722b interfaceC0722b) {
        int iE = nVar2.e();
        List<com.android.volley.i> listD = nVar2.d();
        if (iE == 304) {
            interfaceC0722b.b(v.b(nVar, SystemClock.elapsedRealtime() - j10, listD));
            return;
        }
        byte[] bArrB = nVar2.b();
        if (bArrB == null && nVar2.a() == null) {
            bArrB = new byte[0];
        }
        byte[] bArr = bArrB;
        if (bArr != null) {
            o(j10, iE, nVar2, nVar, interfaceC0722b, listD, bArr);
        } else {
            b().execute(new d(nVar2.a(), nVar2, nVar, interfaceC0722b, j10, listD, iE));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(long j10, int i10, n nVar, com.android.volley.n<?> nVar2, b.InterfaceC0722b interfaceC0722b, List<com.android.volley.i> list, byte[] bArr) {
        v.d(SystemClock.elapsedRealtime() - j10, nVar2, bArr, i10);
        if (i10 < 200 || i10 > 299) {
            m(nVar2, interfaceC0722b, new IOException(), j10, nVar, bArr);
        } else {
            interfaceC0722b.b(new com.android.volley.l(i10, bArr, false, SystemClock.elapsedRealtime() - j10, (List) list));
        }
    }

    @Override // com.android.volley.b
    public void e(com.android.volley.n<?> nVar, b.InterfaceC0722b interfaceC0722b) {
        if (b() == null) {
            throw new IllegalStateException("mBlockingExecuter must be set before making a request");
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f72651d.c(nVar, m.c(nVar.getCacheEntry()), new a(nVar, jElapsedRealtime, interfaceC0722b));
    }

    @Override // com.android.volley.b
    @c1({c1.a.LIBRARY_GROUP})
    public void f(ExecutorService executorService) {
        super.f(executorService);
        this.f72651d.f(executorService);
    }

    @Override // com.android.volley.b
    @c1({c1.a.LIBRARY_GROUP})
    public void g(ExecutorService executorService) {
        super.g(executorService);
        this.f72651d.g(executorService);
    }

    /* synthetic */ f(com.android.volley.toolbox.c cVar, h hVar, a aVar) {
        this(cVar, hVar);
    }
}