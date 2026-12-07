package androidx.media3.datasource;

import android.net.Uri;
import android.net.http.HttpEngine;
import android.net.http.HttpException;
import android.net.http.UrlRequest;
import android.net.http.UrlRequest$Callback;
import android.net.http.UrlRequest$StatusListener;
import android.net.http.UrlResponseInfo;
import android.text.TextUtils;
import androidx.media3.common.util.r1;
import androidx.media3.datasource.HttpDataSource;
import androidx.media3.datasource.v;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.CookieHandler;
import java.net.CookieManager;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
@androidx.annotation.y0(extension = 31, version = 7)
@androidx.media3.common.util.h1
public final class HttpEngineDataSource extends d implements HttpDataSource {

    @androidx.media3.common.util.h1
    public static final int C = 8000;

    @androidx.media3.common.util.h1
    public static final int D = 8000;
    private static final int E = 32768;
    private boolean A;
    private volatile long B;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HttpEngine f49808f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Executor f49809g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f49810h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f49811i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f49812j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f49813k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f49814l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @androidx.annotation.q0
    private final String f49815m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @androidx.annotation.q0
    private final HttpDataSource.c f49816n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final HttpDataSource.c f49817o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final androidx.media3.common.util.p f49818p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final androidx.media3.common.util.k f49819q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @androidx.annotation.q0
    private com.google.common.base.k0<String> f49820r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f49821s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f49822t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f49823u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @androidx.annotation.q0
    private v f49824v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @androidx.annotation.q0
    private c f49825w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @androidx.annotation.q0
    private ByteBuffer f49826x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @androidx.annotation.q0
    private UrlResponseInfo f49827y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @androidx.annotation.q0
    private IOException f49828z;

    public static final class a implements HttpDataSource.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HttpEngine f49830a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Executor f49831b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final HttpDataSource.c f49832c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @androidx.annotation.q0
        private com.google.common.base.k0<String> f49833d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @androidx.annotation.q0
        private m1 f49834e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @androidx.annotation.q0
        private String f49835f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f49836g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f49837h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f49838i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f49839j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f49840k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f49841l;

        public a(HttpEngine httpEngine, Executor executor) {
            httpEngine.getClass();
            this.f49830a = n0.a(httpEngine);
            this.f49831b = executor;
            this.f49832c = new HttpDataSource.c();
            this.f49836g = 3;
            this.f49837h = 8000;
            this.f49838i = 8000;
        }

        @Override // androidx.media3.datasource.HttpDataSource.b
        @androidx.media3.common.util.h1
        @y5.a
        public HttpDataSource.b b(Map map) {
            this.f49832c.b(map);
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public a c(int i10) {
            this.f49837h = i10;
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public a d(@androidx.annotation.q0 com.google.common.base.k0<String> k0Var) {
            this.f49833d = k0Var;
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public final a e(Map<String, String> map) {
            this.f49832c.b(map);
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public a f(boolean z10) {
            this.f49840k = z10;
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public a g(boolean z10) {
            this.f49841l = z10;
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public a h(int i10) {
            this.f49838i = i10;
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public a i(int i10) {
            this.f49836g = i10;
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public a j(boolean z10) {
            this.f49839j = z10;
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public a k(@androidx.annotation.q0 m1 m1Var) {
            this.f49834e = m1Var;
            return this;
        }

        @y5.a
        public a l(@androidx.annotation.q0 String str) {
            this.f49835f = str;
            return this;
        }

        @Override // androidx.media3.datasource.HttpDataSource.b, androidx.media3.datasource.o.a
        @androidx.media3.common.util.h1
        public HttpDataSource a() {
            HttpEngineDataSource httpEngineDataSource = new HttpEngineDataSource(this.f49830a, this.f49831b, this.f49836g, this.f49837h, this.f49838i, this.f49839j, this.f49840k, this.f49835f, this.f49832c, this.f49833d, this.f49841l);
            m1 m1Var = this.f49834e;
            if (m1Var != null) {
                httpEngineDataSource.k(m1Var);
            }
            return httpEngineDataSource;
        }
    }

    final class b implements UrlRequest$Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private volatile boolean f49842a = false;

        b() {
        }

        public void a() {
            this.f49842a = true;
        }

        public synchronized void onCanceled(UrlRequest urlRequest, @androidx.annotation.q0 UrlResponseInfo urlResponseInfo) {
        }

        public synchronized void onFailed(UrlRequest urlRequest, @androidx.annotation.q0 UrlResponseInfo urlResponseInfo, HttpException httpException) {
            try {
                if (this.f49842a) {
                    return;
                }
                if (t0.a(httpException) && u0.a(httpException).getErrorCode() == 1) {
                    HttpEngineDataSource.this.f49828z = new UnknownHostException();
                } else {
                    HttpEngineDataSource.this.f49828z = httpException;
                }
                HttpEngineDataSource.this.f49818p.g();
            } catch (Throwable th) {
                throw th;
            }
        }

        public synchronized void onReadCompleted(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, ByteBuffer byteBuffer) {
            if (this.f49842a) {
                return;
            }
            HttpEngineDataSource.this.f49818p.g();
        }

        public synchronized void onRedirectReceived(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, String str) {
            v vVarI;
            if (this.f49842a) {
                return;
            }
            v vVar = HttpEngineDataSource.this.f49824v;
            vVar.getClass();
            int httpStatusCode = urlResponseInfo.getHttpStatusCode();
            if (vVar.f50131c == 2 && (httpStatusCode == 307 || httpStatusCode == 308)) {
                HttpEngineDataSource.this.f49828z = new HttpDataSource.InvalidResponseCodeException(httpStatusCode, urlResponseInfo.getHttpStatusText(), null, urlResponseInfo.getHeaders().getAsMap(), vVar, r1.f48988f);
                HttpEngineDataSource.this.f49818p.g();
                return;
            }
            if (HttpEngineDataSource.this.f49813k) {
                HttpEngineDataSource.this.V();
            }
            CookieHandler cookieManager = CookieHandler.getDefault();
            if (cookieManager == null && HttpEngineDataSource.this.f49814l) {
                cookieManager = new CookieManager();
            }
            String url = urlResponseInfo.getUrl();
            Map asMap = urlResponseInfo.getHeaders().getAsMap();
            c1.e(url, asMap, cookieManager);
            String strC = c1.c(url, asMap, cookieManager);
            boolean z10 = HttpEngineDataSource.this.f49821s && vVar.f50131c == 2 && httpStatusCode == 302;
            if (!z10 && (!HttpEngineDataSource.this.f49814l || TextUtils.isEmpty(strC))) {
                urlRequest.followRedirect();
                return;
            }
            urlRequest.cancel();
            if (z10 || vVar.f50131c != 2) {
                vVarI = vVar.i(Uri.parse(str));
            } else {
                v.b bVarA = vVar.a();
                bVarA.k(str);
                bVarA.e(1);
                bVarA.d(null);
                vVarI = bVarA.a();
            }
            if (!TextUtils.isEmpty(strC)) {
                HashMap map = new HashMap();
                map.putAll(vVar.f50133e);
                map.put("Cookie", strC);
                v.b bVarA2 = vVarI.a();
                bVarA2.f(map);
                vVarI = bVarA2.a();
            }
            try {
                c cVarM = HttpEngineDataSource.this.M(vVarI);
                if (HttpEngineDataSource.this.f49825w != null) {
                    HttpEngineDataSource.this.f49825w.a();
                }
                HttpEngineDataSource.this.f49825w = cVarM;
                HttpEngineDataSource.this.f49825w.e();
            } catch (IOException e10) {
                HttpEngineDataSource.this.f49828z = e10;
            }
        }

        public synchronized void onResponseStarted(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) {
            if (this.f49842a) {
                return;
            }
            c1.e(urlResponseInfo.getUrl(), urlResponseInfo.getHeaders().getAsMap(), CookieHandler.getDefault());
            HttpEngineDataSource.this.f49827y = urlResponseInfo;
            HttpEngineDataSource.this.f49818p.g();
        }

        public synchronized void onSucceeded(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) {
            if (this.f49842a) {
                return;
            }
            HttpEngineDataSource.this.A = true;
            HttpEngineDataSource.this.f49818p.g();
        }
    }

    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final UrlRequest f49844a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b f49845b;

        class a implements UrlRequest$StatusListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int[] f49846a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ androidx.media3.common.util.p f49847b;

            a(int[] iArr, androidx.media3.common.util.p pVar) {
                this.f49846a = iArr;
                this.f49847b = pVar;
            }

            public void onStatus(int i10) {
                this.f49846a[0] = i10;
                this.f49847b.g();
            }
        }

        c(UrlRequest urlRequest, b bVar) {
            this.f49844a = urlRequest;
            this.f49845b = bVar;
        }

        public void a() {
            this.f49845b.a();
            this.f49844a.cancel();
        }

        public int b() throws InterruptedException {
            androidx.media3.common.util.p pVar = new androidx.media3.common.util.p();
            int[] iArr = new int[1];
            this.f49844a.getStatus(new a(iArr, pVar));
            pVar.a();
            return iArr[0];
        }

        public b c() {
            return this.f49845b;
        }

        public void d(ByteBuffer byteBuffer) {
            this.f49844a.read(byteBuffer);
        }

        public void e() {
            this.f49844a.start();
        }
    }

    @androidx.media3.common.util.h1
    HttpEngineDataSource(HttpEngine httpEngine, Executor executor, int i10, int i11, int i12, boolean z10, boolean z11, @androidx.annotation.q0 String str, @androidx.annotation.q0 HttpDataSource.c cVar, @androidx.annotation.q0 com.google.common.base.k0<String> k0Var, boolean z12) {
        super(true);
        httpEngine.getClass();
        this.f49808f = n0.a(httpEngine);
        executor.getClass();
        this.f49809g = executor;
        this.f49810h = i10;
        this.f49811i = i11;
        this.f49812j = i12;
        this.f49813k = z10;
        this.f49814l = z11;
        this.f49815m = str;
        this.f49816n = cVar;
        this.f49820r = k0Var;
        this.f49821s = z12;
        this.f49819q = androidx.media3.common.util.k.f48919a;
        this.f49817o = new HttpDataSource.c();
        this.f49818p = new androidx.media3.common.util.p();
    }

    private boolean K() throws InterruptedException {
        long jElapsedRealtime = this.f49819q.elapsedRealtime();
        boolean zB = false;
        while (!zB && jElapsedRealtime < this.B) {
            zB = this.f49818p.b((this.B - jElapsedRealtime) + 5);
            jElapsedRealtime = this.f49819q.elapsedRealtime();
        }
        return zB;
    }

    private UrlRequest.Builder L(v vVar, UrlRequest$Callback urlRequest$Callback) throws IOException {
        UrlRequest.Builder directExecutorAllowed = this.f49808f.newUrlRequestBuilder(vVar.f50129a.toString(), this.f49809g, urlRequest$Callback).setPriority(this.f49810h).setDirectExecutorAllowed(true);
        HashMap map = new HashMap();
        HttpDataSource.c cVar = this.f49816n;
        if (cVar != null) {
            map.putAll(cVar.c());
        }
        map.putAll(this.f49817o.c());
        map.putAll(vVar.f50133e);
        for (Map.Entry entry : map.entrySet()) {
            directExecutorAllowed.addHeader((String) entry.getKey(), (String) entry.getValue());
        }
        if (vVar.f50132d != null && !map.containsKey("Content-Type")) {
            throw new OpenException("HTTP request with non-empty body must set Content-Type", vVar, 1004, 0);
        }
        String strA = c1.a(vVar.f50135g, vVar.f50136h);
        if (strA != null) {
            directExecutorAllowed.addHeader("Range", strA);
        }
        String str = this.f49815m;
        if (str != null) {
            directExecutorAllowed.addHeader("User-Agent", str);
        }
        directExecutorAllowed.setHttpMethod(v.c(vVar.f50131c));
        if (vVar.f50132d != null) {
            directExecutorAllowed.setUploadDataProvider(new l(vVar.f50132d), this.f49809g);
        }
        return directExecutorAllowed;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public c M(v vVar) throws IOException {
        b bVar = new b();
        return new c(L(vVar, bVar).build(), bVar);
    }

    private static int N(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        int iMin = Math.min(byteBuffer.remaining(), byteBuffer2.remaining());
        int iLimit = byteBuffer.limit();
        byteBuffer.limit(byteBuffer.position() + iMin);
        byteBuffer2.put(byteBuffer);
        byteBuffer.limit(iLimit);
        return iMin;
    }

    @androidx.annotation.q0
    private static String P(Map<String, List<String>> map, String str) {
        List<String> list = map.get(str);
        if (list == null || list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    private ByteBuffer Q() {
        if (this.f49826x == null) {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(32768);
            this.f49826x = byteBufferAllocateDirect;
            byteBufferAllocateDirect.limit(0);
        }
        return this.f49826x;
    }

    private static boolean R(UrlResponseInfo urlResponseInfo) {
        Iterator it = urlResponseInfo.getHeaders().getAsList().iterator();
        while (it.hasNext()) {
            if (((String) ((Map.Entry) it.next()).getKey()).equalsIgnoreCase("Content-Encoding")) {
                return !((String) r0.getValue()).equalsIgnoreCase("identity");
            }
        }
        return false;
    }

    private void T(ByteBuffer byteBuffer, v vVar) throws HttpDataSource.HttpDataSourceException {
        c cVar = this.f49825w;
        r1.o(cVar);
        cVar.d(byteBuffer);
        try {
            if (!this.f49818p.b(this.f49812j)) {
                throw new SocketTimeoutException();
            }
        } catch (InterruptedException unused) {
            if (byteBuffer == this.f49826x) {
                this.f49826x = null;
            }
            Thread.currentThread().interrupt();
            this.f49828z = new InterruptedIOException();
        } catch (SocketTimeoutException e10) {
            if (byteBuffer == this.f49826x) {
                this.f49826x = null;
            }
            this.f49828z = new HttpDataSource.HttpDataSourceException(e10, vVar, 2002, 2);
        }
        IOException iOException = this.f49828z;
        if (iOException != null) {
            if (!(iOException instanceof HttpDataSource.HttpDataSourceException)) {
                throw HttpDataSource.HttpDataSourceException.c(iOException, vVar, 2);
            }
            throw ((HttpDataSource.HttpDataSourceException) iOException);
        }
    }

    private byte[] U() throws IOException {
        byte[] bArrCopyOf = r1.f48988f;
        ByteBuffer byteBufferQ = Q();
        while (!this.A) {
            this.f49818p.e();
            byteBufferQ.clear();
            T(byteBufferQ, this.f49824v);
            byteBufferQ.flip();
            if (byteBufferQ.remaining() > 0) {
                int length = bArrCopyOf.length;
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, byteBufferQ.remaining() + bArrCopyOf.length);
                byteBufferQ.get(bArrCopyOf, length, byteBufferQ.remaining());
            }
        }
        return bArrCopyOf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V() {
        this.B = this.f49819q.elapsedRealtime() + ((long) this.f49811i);
    }

    private void W(long j10, v vVar) throws HttpDataSource.HttpDataSourceException {
        if (j10 == 0) {
            return;
        }
        ByteBuffer byteBufferQ = Q();
        while (j10 > 0) {
            try {
                this.f49818p.e();
                byteBufferQ.clear();
                T(byteBufferQ, vVar);
                if (Thread.currentThread().isInterrupted()) {
                    throw new InterruptedIOException();
                }
                if (this.A) {
                    throw new OpenException(vVar, 2008, 14);
                }
                byteBufferQ.flip();
                com.google.common.base.j0.g0(byteBufferQ.hasRemaining());
                int iMin = (int) Math.min(byteBufferQ.remaining(), j10);
                byteBufferQ.position(byteBufferQ.position() + iMin);
                j10 -= (long) iMin;
            } catch (IOException e10) {
                if (e10 instanceof HttpDataSource.HttpDataSourceException) {
                    throw ((HttpDataSource.HttpDataSourceException) e10);
                }
                throw new OpenException(e10, vVar, e10 instanceof SocketTimeoutException ? 2002 : 2001, 14);
            }
        }
    }

    @androidx.annotation.q0
    @androidx.media3.common.util.h1
    @androidx.annotation.m1
    b O() {
        c cVar = this.f49825w;
        if (cVar == null) {
            return null;
        }
        return cVar.c();
    }

    @androidx.media3.common.util.h1
    public int S(ByteBuffer byteBuffer) throws HttpDataSource.HttpDataSourceException {
        int iN;
        com.google.common.base.j0.g0(this.f49822t);
        if (!byteBuffer.isDirect()) {
            throw new IllegalArgumentException("Passed buffer is not a direct ByteBuffer");
        }
        if (!byteBuffer.hasRemaining()) {
            return 0;
        }
        if (this.f49823u == 0) {
            return -1;
        }
        int iRemaining = byteBuffer.remaining();
        ByteBuffer byteBuffer2 = this.f49826x;
        if (byteBuffer2 != null && (iN = N(byteBuffer2, byteBuffer)) != 0) {
            long j10 = this.f49823u;
            if (j10 != -1) {
                this.f49823u = j10 - ((long) iN);
            }
            u(iN);
            return iN;
        }
        this.f49818p.e();
        v vVar = this.f49824v;
        r1.o(vVar);
        T(byteBuffer, vVar);
        if (this.A) {
            this.f49823u = 0L;
            return -1;
        }
        com.google.common.base.j0.g0(iRemaining > byteBuffer.remaining());
        int iRemaining2 = iRemaining - byteBuffer.remaining();
        long j11 = this.f49823u;
        if (j11 != -1) {
            this.f49823u = j11 - ((long) iRemaining2);
        }
        u(iRemaining2);
        return iRemaining2;
    }

    @Override // androidx.media3.datasource.o
    @androidx.media3.common.util.h1
    public long a(v vVar) throws HttpDataSource.HttpDataSourceException {
        byte[] bArrU;
        String strP;
        vVar.getClass();
        com.google.common.base.j0.g0(!this.f49822t);
        this.f49818p.e();
        V();
        this.f49824v = vVar;
        try {
            c cVarM = M(vVar);
            this.f49825w = cVarM;
            cVarM.e();
            w(vVar);
            try {
                boolean zK = K();
                IOException iOException = this.f49828z;
                if (iOException != null) {
                    String message = iOException.getMessage();
                    if (message == null || !com.google.common.base.c.g(message).contains("err_cleartext_not_permitted")) {
                        throw new OpenException(iOException, vVar, 2001, cVarM.b());
                    }
                    throw new HttpDataSource.CleartextNotPermittedException(iOException, vVar);
                }
                if (!zK) {
                    throw new OpenException(new SocketTimeoutException(), vVar, 2002, cVarM.b());
                }
                UrlResponseInfo urlResponseInfo = this.f49827y;
                urlResponseInfo.getClass();
                UrlResponseInfo urlResponseInfoA = i0.a(urlResponseInfo);
                int httpStatusCode = urlResponseInfoA.getHttpStatusCode();
                Map asMap = urlResponseInfoA.getHeaders().getAsMap();
                long j10 = 0;
                if (httpStatusCode < 200 || httpStatusCode > 299) {
                    if (httpStatusCode == 416) {
                        if (vVar.f50135g == c1.d(P(asMap, "Content-Range"))) {
                            this.f49822t = true;
                            x(vVar);
                            long j11 = vVar.f50136h;
                            if (j11 != -1) {
                                return j11;
                            }
                            return 0L;
                        }
                    }
                    try {
                        bArrU = U();
                    } catch (IOException unused) {
                        bArrU = r1.f48988f;
                    }
                    throw new HttpDataSource.InvalidResponseCodeException(httpStatusCode, urlResponseInfoA.getHttpStatusText(), httpStatusCode == 416 ? new DataSourceException(2008) : null, asMap, vVar, bArrU);
                }
                com.google.common.base.k0<String> k0Var = this.f49820r;
                if (k0Var != null && (strP = P(asMap, "Content-Type")) != null && !k0Var.apply(strP)) {
                    throw new HttpDataSource.InvalidContentTypeException(strP, vVar);
                }
                if (httpStatusCode == 200) {
                    long j12 = vVar.f50135g;
                    if (j12 != 0) {
                        j10 = j12;
                    }
                }
                if (R(urlResponseInfoA)) {
                    this.f49823u = vVar.f50136h;
                } else {
                    long j13 = vVar.f50136h;
                    if (j13 != -1) {
                        this.f49823u = j13;
                    } else {
                        long jB = c1.b(P(asMap, "Content-Length"), P(asMap, "Content-Range"));
                        this.f49823u = jB != -1 ? jB - j10 : -1L;
                    }
                }
                this.f49822t = true;
                x(vVar);
                W(j10, vVar);
                return this.f49823u;
            } catch (InterruptedException unused2) {
                Thread.currentThread().interrupt();
                throw new OpenException(new InterruptedIOException(), vVar, 1004, -1);
            }
        } catch (IOException e10) {
            if (e10 instanceof HttpDataSource.HttpDataSourceException) {
                throw ((HttpDataSource.HttpDataSourceException) e10);
            }
            throw new OpenException(e10, vVar, 2000, 0);
        }
    }

    @Override // androidx.media3.datasource.o
    @androidx.media3.common.util.h1
    public Map<String, List<String>> b() {
        UrlResponseInfo urlResponseInfo = this.f49827y;
        return urlResponseInfo == null ? Collections.EMPTY_MAP : urlResponseInfo.getHeaders().getAsMap();
    }

    @Override // androidx.media3.datasource.o
    @androidx.media3.common.util.h1
    public synchronized void close() {
        try {
            c cVar = this.f49825w;
            if (cVar != null) {
                cVar.a();
                this.f49825w = null;
            }
            ByteBuffer byteBuffer = this.f49826x;
            if (byteBuffer != null) {
                byteBuffer.limit(0);
            }
            this.f49824v = null;
            this.f49827y = null;
            this.f49828z = null;
            this.A = false;
            if (this.f49822t) {
                this.f49822t = false;
                v();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // androidx.media3.datasource.HttpDataSource
    @androidx.media3.common.util.h1
    public int f() {
        UrlResponseInfo urlResponseInfo = this.f49827y;
        if (urlResponseInfo == null || urlResponseInfo.getHttpStatusCode() <= 0) {
            return -1;
        }
        return this.f49827y.getHttpStatusCode();
    }

    @Override // androidx.media3.datasource.o
    @androidx.annotation.q0
    @androidx.media3.common.util.h1
    public Uri getUri() {
        UrlResponseInfo urlResponseInfo = this.f49827y;
        if (urlResponseInfo != null) {
            return Uri.parse(urlResponseInfo.getUrl());
        }
        v vVar = this.f49824v;
        if (vVar != null) {
            return vVar.f50129a;
        }
        return null;
    }

    @Override // androidx.media3.datasource.HttpDataSource
    @androidx.media3.common.util.h1
    public void i() {
        this.f49817o.a();
    }

    @Override // androidx.media3.datasource.HttpDataSource
    @androidx.media3.common.util.h1
    public void l(String str, String str2) {
        this.f49817o.e(str, str2);
    }

    @Override // androidx.media3.common.b0
    @androidx.media3.common.util.h1
    public int read(byte[] bArr, int i10, int i11) throws HttpDataSource.HttpDataSourceException {
        com.google.common.base.j0.g0(this.f49822t);
        if (i11 == 0) {
            return 0;
        }
        if (this.f49823u == 0) {
            return -1;
        }
        ByteBuffer byteBufferQ = Q();
        if (!byteBufferQ.hasRemaining()) {
            this.f49818p.e();
            byteBufferQ.clear();
            v vVar = this.f49824v;
            r1.o(vVar);
            T(byteBufferQ, vVar);
            if (this.A) {
                this.f49823u = 0L;
                return -1;
            }
            byteBufferQ.flip();
            com.google.common.base.j0.g0(byteBufferQ.hasRemaining());
        }
        long j10 = this.f49823u;
        if (j10 == -1) {
            j10 = Long.MAX_VALUE;
        }
        int iU = (int) com.google.common.primitives.n.u(j10, byteBufferQ.remaining(), i11);
        byteBufferQ.get(bArr, i10, iU);
        long j11 = this.f49823u;
        if (j11 != -1) {
            this.f49823u = j11 - ((long) iU);
        }
        u(iU);
        return iU;
    }

    @Override // androidx.media3.datasource.HttpDataSource
    @androidx.media3.common.util.h1
    public void t(String str) {
        this.f49817o.d(str);
    }

    @androidx.media3.common.util.h1
    public static final class OpenException extends HttpDataSource.HttpDataSourceException {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f49829h;

        public OpenException(IOException iOException, v vVar, int i10, int i11) {
            super(iOException, vVar, i10, 1);
            this.f49829h = i11;
        }

        public OpenException(String str, v vVar, int i10, int i11) {
            super(str, vVar, i10, 1);
            this.f49829h = i11;
        }

        public OpenException(v vVar, int i10, int i11) {
            super(vVar, i10, 1);
            this.f49829h = i11;
        }
    }
}