package com.qiniu.android.http.request.httpclient;

import com.qiniu.android.http.CancellationHandler;
import java.io.IOException;
import okhttp3.e0;
import okio.a1;
import okio.l;
import okio.m;
import okio.m0;
import okio.v0;
import okio.x;

/* JADX INFO: compiled from: CountingRequestBody.java */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends e0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f93930f = 2048;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e0 f93931b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.qiniu.android.http.c f93932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f93933d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final CancellationHandler f93934e;

    /* JADX INFO: compiled from: CountingRequestBody.java */
    protected final class a extends x {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f93935b;

        /* JADX INFO: renamed from: com.qiniu.android.http.request.httpclient.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CountingRequestBody.java */
        class RunnableC1014a implements Runnable {
            RunnableC1014a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.f93932c.a(a.this.f93935b, b.this.f93933d);
            }
        }

        public a(a1 a1Var) {
            super(a1Var);
            this.f93935b = 0;
        }

        @Override // okio.x, okio.a1
        public void m3(l lVar, long j10) throws IOException {
            if (b.this.f93934e == null && b.this.f93932c == null) {
                super.m3(lVar, j10);
                return;
            }
            if (b.this.f93934e != null && b.this.f93934e.isCancelled()) {
                throw new CancellationHandler.CancellationException();
            }
            super.m3(lVar, j10);
            this.f93935b = (int) (((long) this.f93935b) + j10);
            if (b.this.f93932c != null) {
                com.qiniu.android.utils.b.e(new RunnableC1014a());
            }
        }
    }

    public b(e0 e0Var, com.qiniu.android.http.c cVar, long j10, CancellationHandler cancellationHandler) {
        this.f93931b = e0Var;
        this.f93932c = cVar;
        this.f93933d = j10;
        this.f93934e = cancellationHandler;
    }

    @Override // okhttp3.e0
    public long a() throws IOException {
        return this.f93931b.a();
    }

    @Override // okhttp3.e0
    public okhttp3.x b() {
        return this.f93931b.b();
    }

    @Override // okhttp3.e0
    public void r(m mVar) throws IOException {
        m mVarD = m0.d(new a(mVar));
        this.f93931b.r(mVarD);
        ((v0) mVarD).flush();
    }
}