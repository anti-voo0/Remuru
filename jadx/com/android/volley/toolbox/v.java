package com.android.volley.toolbox;

import android.os.SystemClock;
import androidx.annotation.q0;
import com.android.volley.AuthFailureError;
import com.android.volley.ClientError;
import com.android.volley.NetworkError;
import com.android.volley.NoConnectionError;
import com.android.volley.ServerError;
import com.android.volley.TimeoutError;
import com.android.volley.VolleyError;
import com.android.volley.e;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.util.List;

/* JADX INFO: compiled from: NetworkUtility.java */
/* JADX INFO: loaded from: classes3.dex */
final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f72742a = 3000;

    /* JADX INFO: compiled from: NetworkUtility.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f72743a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final VolleyError f72744b;

        private b(String str, VolleyError volleyError) {
            this.f72743a = str;
            this.f72744b = volleyError;
        }
    }

    private v() {
    }

    static void a(com.android.volley.n<?> nVar, b bVar) throws VolleyError {
        com.android.volley.s retryPolicy = nVar.getRetryPolicy();
        int timeoutMs = nVar.getTimeoutMs();
        try {
            retryPolicy.b(bVar.f72744b);
            nVar.addMarker(String.format("%s-retry [timeout=%s]", bVar.f72743a, Integer.valueOf(timeoutMs)));
        } catch (VolleyError e10) {
            nVar.addMarker(String.format("%s-timeout-giveup [timeout=%s]", bVar.f72743a, Integer.valueOf(timeoutMs)));
            throw e10;
        }
    }

    static com.android.volley.l b(com.android.volley.n<?> nVar, long j10, List<com.android.volley.i> list) {
        e.a cacheEntry = nVar.getCacheEntry();
        if (cacheEntry == null) {
            return new com.android.volley.l(304, (byte[]) null, true, j10, (List) list);
        }
        return new com.android.volley.l(304, cacheEntry.f72536a, true, j10, (List) m.a(list, cacheEntry));
    }

    static byte[] c(InputStream inputStream, int i10, h hVar) throws Throwable {
        byte[] bArrA;
        y yVar = new y(hVar, i10);
        try {
            bArrA = hVar.a(1024);
            while (true) {
                try {
                    int i11 = inputStream.read(bArrA);
                    if (i11 == -1) {
                        break;
                    }
                    yVar.write(bArrA, 0, i11);
                } catch (Throwable th) {
                    th = th;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException unused) {
                            com.android.volley.t.f("Error occurred when closing InputStream", new Object[0]);
                        }
                    }
                    hVar.b(bArrA);
                    yVar.close();
                    throw th;
                }
            }
            byte[] byteArray = yVar.toByteArray();
            try {
                inputStream.close();
            } catch (IOException unused2) {
                com.android.volley.t.f("Error occurred when closing InputStream", new Object[0]);
            }
            hVar.b(bArrA);
            yVar.close();
            return byteArray;
        } catch (Throwable th2) {
            th = th2;
            bArrA = null;
        }
    }

    static void d(long j10, com.android.volley.n<?> nVar, byte[] bArr, int i10) {
        if (com.android.volley.t.f72611b || j10 > 3000) {
            com.android.volley.t.b("HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]", nVar, Long.valueOf(j10), bArr != null ? Integer.valueOf(bArr.length) : "null", Integer.valueOf(i10), Integer.valueOf(nVar.getRetryPolicy().a()));
        }
    }

    static b e(com.android.volley.n<?> nVar, IOException iOException, long j10, @q0 n nVar2, @q0 byte[] bArr) throws VolleyError {
        if (iOException instanceof SocketTimeoutException) {
            return new b("socket", new TimeoutError());
        }
        if (iOException instanceof MalformedURLException) {
            throw new RuntimeException("Bad URL " + nVar.getUrl(), iOException);
        }
        if (nVar2 == null) {
            if (!nVar.shouldRetryConnectionErrors()) {
                throw new NoConnectionError(iOException);
            }
            return new b("connection", new NoConnectionError());
        }
        int iE = nVar2.e();
        com.android.volley.t.c("Unexpected response code %d for %s", Integer.valueOf(iE), nVar.getUrl());
        if (bArr == null) {
            return new b("network", new NetworkError());
        }
        com.android.volley.l lVar = new com.android.volley.l(iE, bArr, false, SystemClock.elapsedRealtime() - j10, (List) nVar2.d());
        if (iE == 401 || iE == 403) {
            return new b("auth", new AuthFailureError(lVar));
        }
        if (iE >= 400 && iE <= 499) {
            throw new ClientError(lVar);
        }
        if (iE < 500 || iE > 599 || !nVar.shouldRetryServerErrors()) {
            throw new ServerError(lVar);
        }
        return new b("server", new ServerError(lVar));
    }
}