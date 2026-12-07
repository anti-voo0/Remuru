package com.squareup.okhttp.internal.http;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.WeakReference;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import okio.a1;

/* JADX INFO: compiled from: StreamAllocation.java */
/* JADX INFO: loaded from: classes7.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.squareup.okhttp.a f95149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.squareup.okhttp.k f95150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private o f95151c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.squareup.okhttp.internal.io.b f95152d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f95153e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f95154f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private j f95155g;

    public q(com.squareup.okhttp.k kVar, com.squareup.okhttp.a aVar) {
        this.f95150b = kVar;
        this.f95149a = aVar;
    }

    private void e(IOException iOException) {
        synchronized (this.f95150b) {
            try {
                if (this.f95151c != null) {
                    com.squareup.okhttp.internal.io.b bVar = this.f95152d;
                    if (bVar.f95164g == 0) {
                        this.f95151c.a(bVar.b(), iOException);
                    } else {
                        this.f95151c = null;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        d();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void f(boolean z10, boolean z11, boolean z12) {
        com.squareup.okhttp.internal.io.b bVar;
        synchronized (this.f95150b) {
            bVar = null;
            if (z12) {
                try {
                    this.f95155g = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z11) {
                this.f95153e = true;
            }
            com.squareup.okhttp.internal.io.b bVar2 = this.f95152d;
            if (bVar2 != null) {
                if (z10) {
                    bVar2.f95168k = true;
                }
                if (this.f95155g == null && (this.f95153e || bVar2.f95168k)) {
                    p(bVar2);
                    com.squareup.okhttp.internal.io.b bVar3 = this.f95152d;
                    if (bVar3.f95164g > 0) {
                        this.f95151c = null;
                    }
                    if (bVar3.f95167j.isEmpty()) {
                        this.f95152d.f95169l = System.nanoTime();
                        com.squareup.okhttp.internal.io.b bVar4 = com.squareup.okhttp.internal.d.f94785b.f(this.f95150b, this.f95152d) ? this.f95152d : null;
                        this.f95152d = null;
                        bVar = bVar4;
                    }
                }
            }
        }
        if (bVar != null) {
            com.squareup.okhttp.internal.j.e(bVar.f95160c);
        }
    }

    private com.squareup.okhttp.internal.io.b g(int i10, int i11, int i12, boolean z10) throws RouteException, IOException {
        synchronized (this.f95150b) {
            try {
                if (this.f95153e) {
                    throw new IllegalStateException("released");
                }
                if (this.f95155g != null) {
                    throw new IllegalStateException("stream != null");
                }
                if (this.f95154f) {
                    throw new IOException("Canceled");
                }
                com.squareup.okhttp.internal.io.b bVar = this.f95152d;
                if (bVar != null && !bVar.f95168k) {
                    return bVar;
                }
                com.squareup.okhttp.internal.io.b bVarG = com.squareup.okhttp.internal.d.f94785b.g(this.f95150b, this.f95149a, this);
                if (bVarG != null) {
                    this.f95152d = bVarG;
                    return bVarG;
                }
                if (this.f95151c == null) {
                    this.f95151c = new o(this.f95149a, q());
                }
                com.squareup.okhttp.internal.io.b bVar2 = new com.squareup.okhttp.internal.io.b(this.f95151c.g());
                a(bVar2);
                synchronized (this.f95150b) {
                    com.squareup.okhttp.internal.d.f94785b.k(this.f95150b, bVar2);
                    this.f95152d = bVar2;
                    if (this.f95154f) {
                        throw new IOException("Canceled");
                    }
                }
                bVar2.f(i10, i11, i12, this.f95149a.c(), z10);
                q().a(bVar2.b());
                return bVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private com.squareup.okhttp.internal.io.b h(int i10, int i11, int i12, boolean z10, boolean z11) throws RouteException, IOException {
        while (true) {
            com.squareup.okhttp.internal.io.b bVarG = g(i10, i11, i12, z10);
            synchronized (this.f95150b) {
                try {
                    if (bVarG.f95164g == 0) {
                        return bVarG;
                    }
                    if (bVarG.l(z11)) {
                        return bVarG;
                    }
                    d();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private boolean i(RouteException routeException) {
        IOException iOExceptionC = routeException.c();
        if (iOExceptionC instanceof ProtocolException) {
            return false;
        }
        return iOExceptionC instanceof InterruptedIOException ? iOExceptionC instanceof SocketTimeoutException : (((iOExceptionC instanceof SSLHandshakeException) && (iOExceptionC.getCause() instanceof CertificateException)) || (iOExceptionC instanceof SSLPeerUnverifiedException)) ? false : true;
    }

    private boolean j(IOException iOException) {
        return ((iOException instanceof ProtocolException) || (iOException instanceof InterruptedIOException)) ? false : true;
    }

    private void p(com.squareup.okhttp.internal.io.b bVar) {
        int size = bVar.f95167j.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (bVar.f95167j.get(i10).get() == this) {
                bVar.f95167j.remove(i10);
                return;
            }
        }
        throw new IllegalStateException();
    }

    private com.squareup.okhttp.internal.i q() {
        return com.squareup.okhttp.internal.d.f94785b.l(this.f95150b);
    }

    public void a(com.squareup.okhttp.internal.io.b bVar) {
        bVar.f95167j.add(new WeakReference(this));
    }

    public void b() {
        j jVar;
        com.squareup.okhttp.internal.io.b bVar;
        synchronized (this.f95150b) {
            this.f95154f = true;
            jVar = this.f95155g;
            bVar = this.f95152d;
        }
        if (jVar != null) {
            jVar.cancel();
        } else if (bVar != null) {
            bVar.e();
        }
    }

    public synchronized com.squareup.okhttp.internal.io.b c() {
        return this.f95152d;
    }

    public void d() {
        f(true, false, true);
    }

    public j k(int i10, int i11, int i12, boolean z10, boolean z11) throws RouteException, IOException {
        j eVar;
        try {
            com.squareup.okhttp.internal.io.b bVarH = h(i10, i11, i12, z10, z11);
            try {
                if (bVarH.f95163f != null) {
                    eVar = new f(this, bVarH.f95163f);
                } else {
                    bVarH.f95160c.setSoTimeout(i11);
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    bVarH.f95165h.I().k(i11, timeUnit);
                    bVarH.f95166i.I().k(i12, timeUnit);
                    eVar = new e(this, bVarH.f95165h, bVarH.f95166i);
                }
                synchronized (this.f95150b) {
                    bVarH.f95164g++;
                    this.f95155g = eVar;
                }
                return eVar;
            } catch (IOException e10) {
                e = e10;
                throw new RouteException(e);
            }
        } catch (IOException e11) {
            e = e11;
        }
    }

    public void l() {
        f(true, false, false);
    }

    public boolean m(RouteException routeException) {
        if (this.f95152d != null) {
            e(routeException.c());
        }
        o oVar = this.f95151c;
        return (oVar == null || oVar.c()) && i(routeException);
    }

    public boolean n(IOException iOException, a1 a1Var) {
        com.squareup.okhttp.internal.io.b bVar = this.f95152d;
        if (bVar != null) {
            int i10 = bVar.f95164g;
            e(iOException);
            if (i10 == 1) {
                return false;
            }
        }
        boolean z10 = a1Var == null || (a1Var instanceof n);
        o oVar = this.f95151c;
        return (oVar == null || oVar.c()) && j(iOException) && z10;
    }

    public void o() {
        f(false, true, false);
    }

    public j r() {
        j jVar;
        synchronized (this.f95150b) {
            jVar = this.f95155g;
        }
        return jVar;
    }

    public void s(j jVar) {
        synchronized (this.f95150b) {
            if (jVar != null) {
                if (jVar == this.f95155g) {
                }
            }
            throw new IllegalStateException("expected " + this.f95155g + " but was " + jVar);
        }
        f(false, false, true);
    }

    public String toString() {
        return this.f95149a.toString();
    }
}