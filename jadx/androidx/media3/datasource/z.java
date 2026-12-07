package androidx.media3.datasource;

import android.net.TrafficStats;
import android.net.Uri;
import android.os.Build;
import androidx.camera.camera2.internal.q2;
import androidx.media3.common.util.r1;
import androidx.media3.datasource.HttpDataSource;
import com.google.common.collect.f5;
import com.google.common.collect.m6;
import com.google.common.collect.y9;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPInputStream;

/* JADX INFO: compiled from: DefaultHttpDataSource.java */
/* JADX INFO: loaded from: classes3.dex */
public class z extends d implements HttpDataSource {
    private static final int A = 308;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f50175v = 8000;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f50176w = 8000;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f50177x = "DefaultHttpDataSource";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f50178y = 20;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f50179z = 307;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f50180f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f50181g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f50182h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f50183i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @androidx.annotation.q0
    private final String f50184j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @androidx.annotation.q0
    private final HttpDataSource.c f50185k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final HttpDataSource.c f50186l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @androidx.annotation.q0
    private final com.google.common.base.k0<String> f50187m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f50188n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @androidx.annotation.q0
    private v f50189o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @androidx.annotation.q0
    private HttpURLConnection f50190p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @androidx.annotation.q0
    private InputStream f50191q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f50192r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f50193s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f50194t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f50195u;

    /* JADX INFO: compiled from: DefaultHttpDataSource.java */
    public static final class b implements HttpDataSource.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.q0
        private m1 f50197b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @androidx.annotation.q0
        private com.google.common.base.k0<String> f50198c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @androidx.annotation.q0
        private String f50199d;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f50202g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f50203h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f50204i;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HttpDataSource.c f50196a = new HttpDataSource.c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f50200e = 8000;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f50201f = 8000;

        @Override // androidx.media3.datasource.HttpDataSource.b
        @androidx.media3.common.util.h1
        @y5.a
        public HttpDataSource.b b(Map map) {
            this.f50196a.b(map);
            return this;
        }

        @Override // androidx.media3.datasource.HttpDataSource.b, androidx.media3.datasource.o.a
        @androidx.media3.common.util.h1
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public z a() {
            z zVar = new z(this.f50199d, this.f50200e, this.f50201f, this.f50202g, this.f50203h, this.f50196a, this.f50198c, this.f50204i);
            m1 m1Var = this.f50197b;
            if (m1Var != null) {
                zVar.k(m1Var);
            }
            return zVar;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public b d(boolean z10) {
            this.f50202g = z10;
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public b e(int i10) {
            this.f50200e = i10;
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public b f(@androidx.annotation.q0 com.google.common.base.k0<String> k0Var) {
            this.f50198c = k0Var;
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public b g(boolean z10) {
            this.f50203h = z10;
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public b h(Map<String, String> map) {
            this.f50196a.b(map);
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public b i(boolean z10) {
            this.f50204i = z10;
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public b j(int i10) {
            this.f50201f = i10;
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public b k(@androidx.annotation.q0 m1 m1Var) {
            this.f50197b = m1Var;
            return this;
        }

        @y5.a
        public b l(@androidx.annotation.q0 String str) {
            this.f50199d = str;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DefaultHttpDataSource.java */
    static class c extends f5<String, List<String>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<String, List<String>> f50205a;

        public c(Map<String, List<String>> map) {
            this.f50205a = map;
        }

        public static /* synthetic */ boolean Z4(Map.Entry entry) {
            return entry.getKey() != null;
        }

        public static /* synthetic */ boolean a5(String str) {
            return str != null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.f5, com.google.common.collect.l5
        public Map<String, List<String>> P4() {
            return this.f50205a;
        }

        @Override // com.google.common.collect.f5, java.util.Map
        public boolean containsKey(@androidx.annotation.q0 Object obj) {
            return obj != null && super.containsKey(obj);
        }

        @Override // com.google.common.collect.f5, java.util.Map
        public boolean containsValue(@androidx.annotation.q0 Object obj) {
            return super.S4(obj);
        }

        @Override // com.google.common.collect.f5, java.util.Map
        public Set<Map.Entry<String, List<String>>> entrySet() {
            return y9.i(super.entrySet(), new a0());
        }

        @Override // com.google.common.collect.f5, java.util.Map
        public boolean equals(@androidx.annotation.q0 Object obj) {
            return obj != null && super.T4(obj);
        }

        @Override // com.google.common.collect.f5, java.util.Map
        public int hashCode() {
            return super.U4();
        }

        @Override // com.google.common.collect.f5, java.util.Map
        public boolean isEmpty() {
            return super.isEmpty() || (super.size() == 1 && super.containsKey(null));
        }

        @Override // com.google.common.collect.f5, java.util.Map
        public Set<String> keySet() {
            return y9.i(super.keySet(), new b0());
        }

        @Override // com.google.common.collect.f5, java.util.Map
        public int size() {
            return super.size() - (super.containsKey(null) ? 1 : 0);
        }

        @Override // com.google.common.collect.f5, java.util.Map
        @androidx.annotation.q0
        public List<String> get(@androidx.annotation.q0 Object obj) {
            if (obj == null) {
                return null;
            }
            return (List) super.get(obj);
        }
    }

    private URL A(URL url, @androidx.annotation.q0 String str, v vVar) throws HttpDataSource.HttpDataSourceException {
        if (str == null) {
            throw new HttpDataSource.HttpDataSourceException("Null location redirect", vVar, 2001, 1);
        }
        try {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!"https".equals(protocol) && !"http".equals(protocol)) {
                throw new HttpDataSource.HttpDataSourceException(q2.a("Unsupported protocol redirect: ", protocol), vVar, 2001, 1);
            }
            if (this.f50180f || protocol.equals(url.getProtocol())) {
                return url2;
            }
            if (this.f50181g) {
                try {
                    return new URL(url2.toString().replaceFirst(protocol, url.getProtocol()));
                } catch (MalformedURLException e10) {
                    throw new HttpDataSource.HttpDataSourceException(e10, vVar, 2001, 1);
                }
            }
            throw new HttpDataSource.HttpDataSourceException("Disallowed cross-protocol redirect (" + url.getProtocol() + " to " + protocol + ")", vVar, 2001, 1);
        } catch (MalformedURLException e11) {
            throw new HttpDataSource.HttpDataSourceException(e11, vVar, 2001, 1);
        }
    }

    private static boolean B(HttpURLConnection httpURLConnection) {
        return "gzip".equalsIgnoreCase(httpURLConnection.getHeaderField("Content-Encoding"));
    }

    private HttpURLConnection C(v vVar) throws IOException {
        HttpURLConnection httpURLConnectionD;
        URL url = new URL(vVar.f50129a.toString());
        int i10 = vVar.f50131c;
        byte[] bArr = vVar.f50132d;
        long j10 = vVar.f50135g;
        long j11 = vVar.f50136h;
        int i11 = 1;
        boolean zD = vVar.d(1);
        if (!this.f50180f && !this.f50181g && !this.f50188n) {
            return D(url, i10, bArr, j10, j11, zD, true, vVar.f50133e);
        }
        int i12 = 0;
        while (true) {
            int i13 = i12 + 1;
            if (i12 > 20) {
                throw new HttpDataSource.HttpDataSourceException(new NoRouteToHostException(android.support.v4.media.a.a("Too many redirects: ", i13)), vVar, 2001, 1);
            }
            httpURLConnectionD = D(url, i10, bArr, j10, j11, zD, false, vVar.f50133e);
            int responseCode = httpURLConnectionD.getResponseCode();
            String headerField = httpURLConnectionD.getHeaderField("Location");
            if ((i10 == i11 || i10 == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                httpURLConnectionD.disconnect();
                url = A(url, headerField, vVar);
            } else {
                if (i10 != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    break;
                }
                httpURLConnectionD.disconnect();
                if (!this.f50188n || responseCode != 302) {
                    bArr = null;
                    i10 = 1;
                }
                url = A(url, headerField, vVar);
            }
            i12 = i13;
            i11 = 1;
        }
        return httpURLConnectionD;
    }

    private HttpURLConnection D(URL url, int i10, @androidx.annotation.q0 byte[] bArr, long j10, long j11, boolean z10, boolean z11, Map<String, String> map) throws IOException {
        HttpURLConnection httpURLConnectionE = E(url);
        httpURLConnectionE.setConnectTimeout(this.f50182h);
        httpURLConnectionE.setReadTimeout(this.f50183i);
        HashMap map2 = new HashMap();
        HttpDataSource.c cVar = this.f50185k;
        if (cVar != null) {
            map2.putAll(cVar.c());
        }
        map2.putAll(this.f50186l.c());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnectionE.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        String strA = c1.a(j10, j11);
        if (strA != null) {
            httpURLConnectionE.setRequestProperty("Range", strA);
        }
        String str = this.f50184j;
        if (str != null) {
            httpURLConnectionE.setRequestProperty("User-Agent", str);
        }
        httpURLConnectionE.setRequestProperty("Accept-Encoding", z10 ? "gzip" : "identity");
        httpURLConnectionE.setInstanceFollowRedirects(z11);
        httpURLConnectionE.setDoOutput(bArr != null);
        httpURLConnectionE.setRequestMethod(v.c(i10));
        if (bArr == null) {
            httpURLConnectionE.connect();
            return httpURLConnectionE;
        }
        httpURLConnectionE.setFixedLengthStreamingMode(bArr.length);
        httpURLConnectionE.connect();
        OutputStream outputStream = httpURLConnectionE.getOutputStream();
        outputStream.write(bArr);
        outputStream.close();
        return httpURLConnectionE;
    }

    private int F(byte[] bArr, int i10, int i11) throws IOException {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f50194t;
        if (j10 != -1) {
            long j11 = j10 - this.f50195u;
            if (j11 == 0) {
                return -1;
            }
            i11 = (int) Math.min(i11, j11);
        }
        InputStream inputStream = this.f50191q;
        r1.o(inputStream);
        int i12 = inputStream.read(bArr, i10, i11);
        if (i12 == -1) {
            return -1;
        }
        this.f50195u += (long) i12;
        u(i12);
        return i12;
    }

    private void G(long j10, v vVar) throws IOException {
        if (j10 == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j10 > 0) {
            int iMin = (int) Math.min(j10, 4096);
            InputStream inputStream = this.f50191q;
            r1.o(inputStream);
            int i10 = inputStream.read(bArr, 0, iMin);
            if (Thread.currentThread().isInterrupted()) {
                throw new HttpDataSource.HttpDataSourceException(new InterruptedIOException(), vVar, 2000, 1);
            }
            if (i10 == -1) {
                throw new HttpDataSource.HttpDataSourceException(vVar, 2008, 1);
            }
            j10 -= (long) i10;
            u(i10);
        }
    }

    private void y() {
        HttpURLConnection httpURLConnection = this.f50190p;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e10) {
                androidx.media3.common.util.c0.e("DefaultHttpDataSource", "Unexpected error while disconnecting", e10);
            }
        }
    }

    private static long z() {
        Thread threadCurrentThread = Thread.currentThread();
        return Build.VERSION.SDK_INT < 36 ? threadCurrentThread.getId() : threadCurrentThread.threadId();
    }

    @androidx.annotation.m1
    HttpURLConnection E(URL url) throws IOException {
        return (HttpURLConnection) url.openConnection();
    }

    @Override // androidx.media3.datasource.o
    @androidx.media3.common.util.h1
    public long a(v vVar) throws HttpDataSource.HttpDataSourceException {
        byte[] bArrU;
        this.f50189o = vVar;
        long j10 = 0;
        this.f50195u = 0L;
        this.f50194t = 0L;
        w(vVar);
        try {
            TrafficStats.setThreadStatsTag((int) z());
            HttpURLConnection httpURLConnectionC = C(vVar);
            this.f50190p = httpURLConnectionC;
            this.f50193s = httpURLConnectionC.getResponseCode();
            String responseMessage = httpURLConnectionC.getResponseMessage();
            int i10 = this.f50193s;
            if (i10 < 200 || i10 > 299) {
                Map<String, List<String>> headerFields = httpURLConnectionC.getHeaderFields();
                if (this.f50193s == 416) {
                    if (vVar.f50135g == c1.d(httpURLConnectionC.getHeaderField("Content-Range"))) {
                        this.f50192r = true;
                        x(vVar);
                        long j11 = vVar.f50136h;
                        if (j11 != -1) {
                            return j11;
                        }
                        return 0L;
                    }
                }
                InputStream errorStream = httpURLConnectionC.getErrorStream();
                try {
                    bArrU = errorStream != null ? com.google.common.io.h.u(errorStream) : r1.f48988f;
                } catch (IOException unused) {
                    bArrU = r1.f48988f;
                }
                byte[] bArr = bArrU;
                y();
                throw new HttpDataSource.InvalidResponseCodeException(this.f50193s, responseMessage, this.f50193s == 416 ? new DataSourceException(2008) : null, headerFields, vVar, bArr);
            }
            String contentType = httpURLConnectionC.getContentType();
            com.google.common.base.k0<String> k0Var = this.f50187m;
            if (k0Var != null && !k0Var.apply(contentType)) {
                y();
                throw new HttpDataSource.InvalidContentTypeException(contentType, vVar);
            }
            if (this.f50193s == 200) {
                long j12 = vVar.f50135g;
                if (j12 != 0) {
                    j10 = j12;
                }
            }
            boolean zB = B(httpURLConnectionC);
            if (zB) {
                this.f50194t = vVar.f50136h;
            } else {
                long j13 = vVar.f50136h;
                if (j13 != -1) {
                    this.f50194t = j13;
                } else {
                    long jB = c1.b(httpURLConnectionC.getHeaderField("Content-Length"), httpURLConnectionC.getHeaderField("Content-Range"));
                    this.f50194t = jB != -1 ? jB - j10 : -1L;
                }
            }
            try {
                this.f50191q = httpURLConnectionC.getInputStream();
                if (zB) {
                    this.f50191q = new GZIPInputStream(this.f50191q);
                }
                this.f50192r = true;
                x(vVar);
                try {
                    G(j10, vVar);
                    return this.f50194t;
                } catch (IOException e10) {
                    y();
                    if (e10 instanceof HttpDataSource.HttpDataSourceException) {
                        throw ((HttpDataSource.HttpDataSourceException) e10);
                    }
                    throw new HttpDataSource.HttpDataSourceException(e10, vVar, 2000, 1);
                }
            } catch (IOException e11) {
                y();
                throw new HttpDataSource.HttpDataSourceException(e11, vVar, 2000, 1);
            }
        } catch (IOException e12) {
            y();
            throw HttpDataSource.HttpDataSourceException.c(e12, vVar, 1);
        }
    }

    @Override // androidx.media3.datasource.o
    @androidx.media3.common.util.h1
    public Map<String, List<String>> b() {
        HttpURLConnection httpURLConnection = this.f50190p;
        return httpURLConnection == null ? m6.r() : new c(httpURLConnection.getHeaderFields());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.media3.datasource.o
    @androidx.media3.common.util.h1
    public void close() throws HttpDataSource.HttpDataSourceException {
        try {
            InputStream inputStream = this.f50191q;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e10) {
                    v vVar = this.f50189o;
                    r1.o(vVar);
                    throw new HttpDataSource.HttpDataSourceException(e10, vVar, 2000, 3);
                }
            }
        } finally {
            this.f50191q = null;
            y();
            if (this.f50192r) {
                this.f50192r = false;
                v();
            }
            this.f50190p = null;
            this.f50189o = null;
            TrafficStats.clearThreadStatsTag();
        }
    }

    @Override // androidx.media3.datasource.HttpDataSource
    @androidx.media3.common.util.h1
    public int f() {
        int i10;
        if (this.f50190p == null || (i10 = this.f50193s) <= 0) {
            return -1;
        }
        return i10;
    }

    @Override // androidx.media3.datasource.o
    @androidx.annotation.q0
    @androidx.media3.common.util.h1
    public Uri getUri() {
        HttpURLConnection httpURLConnection = this.f50190p;
        if (httpURLConnection != null) {
            return Uri.parse(httpURLConnection.getURL().toString());
        }
        v vVar = this.f50189o;
        if (vVar != null) {
            return vVar.f50129a;
        }
        return null;
    }

    @Override // androidx.media3.datasource.HttpDataSource
    @androidx.media3.common.util.h1
    public void i() {
        this.f50186l.a();
    }

    @Override // androidx.media3.datasource.HttpDataSource
    @androidx.media3.common.util.h1
    public void l(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f50186l.e(str, str2);
    }

    @Override // androidx.media3.common.b0
    @androidx.media3.common.util.h1
    public int read(byte[] bArr, int i10, int i11) throws HttpDataSource.HttpDataSourceException {
        try {
            return F(bArr, i10, i11);
        } catch (IOException e10) {
            v vVar = this.f50189o;
            r1.o(vVar);
            throw HttpDataSource.HttpDataSourceException.c(e10, vVar, 2);
        }
    }

    @Override // androidx.media3.datasource.HttpDataSource
    @androidx.media3.common.util.h1
    public void t(String str) {
        str.getClass();
        this.f50186l.d(str);
    }

    private z(@androidx.annotation.q0 String str, int i10, int i11, boolean z10, boolean z11, @androidx.annotation.q0 HttpDataSource.c cVar, @androidx.annotation.q0 com.google.common.base.k0<String> k0Var, boolean z12) {
        super(true);
        this.f50184j = str;
        this.f50182h = i10;
        this.f50183i = i11;
        this.f50180f = z10;
        this.f50181g = z11;
        if (z10 && z11) {
            throw new IllegalArgumentException("crossProtocolRedirectsForceOriginal should not be set if allowCrossProtocolRedirects is true");
        }
        this.f50185k = cVar;
        this.f50187m = k0Var;
        this.f50186l = new HttpDataSource.c();
        this.f50188n = z12;
    }
}