package org.jsoup.helper;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import javax.net.ssl.HttpsURLConnection;
import org.jsoup.a;
import org.jsoup.helper.d;

/* JADX INFO: compiled from: UrlConnectionExecutor.java */
/* JADX INFO: loaded from: classes7.dex */
class j extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    HttpURLConnection f116803c;

    j(d.C1282d c1282d, d.e eVar) {
        super(c1282d, eVar);
    }

    private static HttpURLConnection d(d.C1282d c1282d) throws IOException {
        Proxy proxyN = c1282d.N();
        final HttpURLConnection httpURLConnection = (HttpURLConnection) (proxyN == null ? c1282d.w().openConnection() : c1282d.w().openConnection(proxyN));
        httpURLConnection.setRequestMethod(c1282d.method().name());
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setConnectTimeout(c1282d.I());
        httpURLConnection.setReadTimeout(c1282d.I() / 2);
        if (c1282d.M() != null && (httpURLConnection instanceof HttpsURLConnection)) {
            ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(c1282d.M());
        }
        e eVar = c1282d.f116774u;
        if (eVar != null) {
            a.f116719d.b(eVar, httpURLConnection);
        }
        if (c1282d.method().b()) {
            httpURLConnection.setDoOutput(true);
        }
        b.a(c1282d, new BiConsumer() { // from class: org.jsoup.helper.i
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                httpURLConnection.addRequestProperty((String) obj, (String) obj2);
            }
        });
        for (Map.Entry entry : c1282d.W().entrySet()) {
            Iterator it = ((List) entry.getValue()).iterator();
            while (it.hasNext()) {
                httpURLConnection.addRequestProperty((String) entry.getKey(), (String) it.next());
            }
        }
        return httpURLConnection;
    }

    private static LinkedHashMap<String, List<String>> e(HttpURLConnection httpURLConnection) {
        LinkedHashMap<String, List<String>> linkedHashMap = new LinkedHashMap<>();
        int i10 = 0;
        while (true) {
            String headerFieldKey = httpURLConnection.getHeaderFieldKey(i10);
            String headerField = httpURLConnection.getHeaderField(i10);
            if (headerFieldKey == null && headerField == null) {
                return linkedHashMap;
            }
            i10++;
            if (headerFieldKey != null && headerField != null) {
                linkedHashMap.computeIfAbsent(headerFieldKey, org.jsoup.internal.f.f()).add(headerField);
            }
        }
    }

    @Override // org.jsoup.helper.g
    d.e a() throws IOException {
        try {
            HttpURLConnection httpURLConnectionD = d(this.f116796a);
            this.f116803c = httpURLConnectionD;
            httpURLConnectionD.connect();
            if (this.f116803c.getDoOutput()) {
                try {
                    OutputStream outputStream = this.f116803c.getOutputStream();
                    try {
                        d.e.p0(this.f116796a, outputStream);
                        if (outputStream != null) {
                            outputStream.close();
                        }
                    } finally {
                    }
                } catch (IOException e10) {
                    this.f116803c.disconnect();
                    throw e10;
                }
            }
            d.e eVar = new d.e(this.f116796a);
            eVar.f116784j = this;
            eVar.f116752b = a.c.valueOf(this.f116803c.getRequestMethod());
            eVar.f116751a = this.f116803c.getURL();
            eVar.f116780f = this.f116803c.getResponseCode();
            eVar.f116781g = this.f116803c.getResponseMessage();
            eVar.f116786l = this.f116803c.getContentType();
            eVar.f116787m = this.f116803c.getContentLength();
            eVar.j0(e(this.f116803c), this.f116797b);
            return eVar;
        } catch (IOException e11) {
            c();
            throw e11;
        }
    }

    @Override // org.jsoup.helper.g
    InputStream b() throws IOException {
        HttpURLConnection httpURLConnection = this.f116803c;
        if (httpURLConnection != null) {
            return httpURLConnection.getErrorStream() != null ? this.f116803c.getErrorStream() : this.f116803c.getInputStream();
        }
        throw new IllegalStateException("Not yet executed");
    }

    @Override // org.jsoup.helper.g
    void c() {
        HttpURLConnection httpURLConnection = this.f116803c;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
            this.f116803c = null;
        }
    }
}