package com.android.volley.toolbox;

import androidx.annotation.m1;
import androidx.camera.camera2.internal.q2;
import com.android.volley.AuthFailureError;
import java.io.DataOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: HurlStack.java */
/* JADX INFO: loaded from: classes3.dex */
public class p extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f72714c = 100;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f72715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SSLSocketFactory f72716b;

    /* JADX INFO: compiled from: HurlStack.java */
    static class a extends FilterInputStream implements AutoCloseable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HttpURLConnection f72717a;

        a(HttpURLConnection httpURLConnection) {
            super(p.k(httpURLConnection));
            this.f72717a = httpURLConnection;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            super.close();
            this.f72717a.disconnect();
        }
    }

    /* JADX INFO: compiled from: HurlStack.java */
    public interface b extends c0 {
    }

    public p() {
        this(null, null);
    }

    private void d(HttpURLConnection httpURLConnection, com.android.volley.n<?> nVar, byte[] bArr) throws IOException {
        httpURLConnection.setDoOutput(true);
        if (!httpURLConnection.getRequestProperties().containsKey("Content-Type")) {
            httpURLConnection.setRequestProperty("Content-Type", nVar.getBodyContentType());
        }
        DataOutputStream dataOutputStream = new DataOutputStream(i(nVar, httpURLConnection, bArr.length));
        dataOutputStream.write(bArr);
        dataOutputStream.close();
    }

    private void e(HttpURLConnection httpURLConnection, com.android.volley.n<?> nVar) throws IOException, AuthFailureError {
        byte[] body = nVar.getBody();
        if (body != null) {
            d(httpURLConnection, nVar, body);
        }
    }

    @m1
    static List<com.android.volley.i> f(Map<String, List<String>> map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            if (entry.getKey() != null) {
                Iterator<String> it = entry.getValue().iterator();
                while (it.hasNext()) {
                    arrayList.add(new com.android.volley.i(entry.getKey(), it.next()));
                }
            }
        }
        return arrayList;
    }

    private static boolean j(int i10, int i11) {
        if (i10 != 4) {
            return ((100 <= i11 && i11 < 200) || i11 == 204 || i11 == 304) ? false : true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static InputStream k(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getInputStream();
        } catch (IOException unused) {
            return httpURLConnection.getErrorStream();
        }
    }

    private HttpURLConnection l(URL url, com.android.volley.n<?> nVar) throws IOException {
        SSLSocketFactory sSLSocketFactory;
        HttpURLConnection httpURLConnectionG = g(url);
        int timeoutMs = nVar.getTimeoutMs();
        httpURLConnectionG.setConnectTimeout(timeoutMs);
        httpURLConnectionG.setReadTimeout(timeoutMs);
        httpURLConnectionG.setUseCaches(false);
        httpURLConnectionG.setDoInput(true);
        if ("https".equals(url.getProtocol()) && (sSLSocketFactory = this.f72716b) != null) {
            ((HttpsURLConnection) httpURLConnectionG).setSSLSocketFactory(sSLSocketFactory);
        }
        return httpURLConnectionG;
    }

    @Override // com.android.volley.toolbox.e
    public n b(com.android.volley.n<?> nVar, Map<String, String> map) throws IOException, AuthFailureError {
        String url = nVar.getUrl();
        HashMap map2 = new HashMap();
        map2.putAll(map);
        map2.putAll(nVar.getHeaders());
        b bVar = this.f72715a;
        if (bVar != null) {
            String strA = bVar.a(url);
            if (strA == null) {
                throw new IOException(q2.a("URL blocked by rewriter: ", url));
            }
            url = strA;
        }
        HttpURLConnection httpURLConnectionL = l(new URL(url), nVar);
        try {
            for (String str : map2.keySet()) {
                httpURLConnectionL.setRequestProperty(str, (String) map2.get(str));
            }
            m(httpURLConnectionL, nVar);
            int responseCode = httpURLConnectionL.getResponseCode();
            if (responseCode == -1) {
                throw new IOException("Could not retrieve response code from HttpUrlConnection.");
            }
            if (j(nVar.getMethod(), responseCode)) {
                return new n(responseCode, f(httpURLConnectionL.getHeaderFields()), httpURLConnectionL.getContentLength(), h(nVar, httpURLConnectionL));
            }
            n nVar2 = new n(responseCode, f(httpURLConnectionL.getHeaderFields()));
            httpURLConnectionL.disconnect();
            return nVar2;
        } catch (Throwable th) {
            if (0 == 0) {
                httpURLConnectionL.disconnect();
            }
            throw th;
        }
    }

    protected HttpURLConnection g(URL url) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setInstanceFollowRedirects(HttpURLConnection.getFollowRedirects());
        return httpURLConnection;
    }

    protected InputStream h(com.android.volley.n<?> nVar, HttpURLConnection httpURLConnection) {
        return new a(httpURLConnection);
    }

    protected OutputStream i(com.android.volley.n<?> nVar, HttpURLConnection httpURLConnection, int i10) throws IOException {
        return httpURLConnection.getOutputStream();
    }

    void m(HttpURLConnection httpURLConnection, com.android.volley.n<?> nVar) throws IOException, AuthFailureError {
        switch (nVar.getMethod()) {
            case -1:
                byte[] postBody = nVar.getPostBody();
                if (postBody != null) {
                    httpURLConnection.setRequestMethod("POST");
                    d(httpURLConnection, nVar, postBody);
                    return;
                }
                return;
            case 0:
                httpURLConnection.setRequestMethod("GET");
                return;
            case 1:
                httpURLConnection.setRequestMethod("POST");
                byte[] body = nVar.getBody();
                if (body != null) {
                    d(httpURLConnection, nVar, body);
                    return;
                }
                return;
            case 2:
                httpURLConnection.setRequestMethod("PUT");
                byte[] body2 = nVar.getBody();
                if (body2 != null) {
                    d(httpURLConnection, nVar, body2);
                    return;
                }
                return;
            case 3:
                httpURLConnection.setRequestMethod("DELETE");
                return;
            case 4:
                httpURLConnection.setRequestMethod("HEAD");
                return;
            case 5:
                httpURLConnection.setRequestMethod("OPTIONS");
                return;
            case 6:
                httpURLConnection.setRequestMethod("TRACE");
                return;
            case 7:
                httpURLConnection.setRequestMethod("PATCH");
                byte[] body3 = nVar.getBody();
                if (body3 != null) {
                    d(httpURLConnection, nVar, body3);
                    return;
                }
                return;
            default:
                throw new IllegalStateException("Unknown method type.");
        }
    }

    public p(b bVar) {
        this(bVar, null);
    }

    public p(b bVar, SSLSocketFactory sSLSocketFactory) {
        this.f72715a = bVar;
        this.f72716b = sSLSocketFactory;
    }
}