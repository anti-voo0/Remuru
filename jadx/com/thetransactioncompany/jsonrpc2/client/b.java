package com.thetransactioncompany.jsonrpc2.client;

import com.thetransactioncompany.jsonrpc2.JSONRPC2ParseException;
import com.thetransactioncompany.jsonrpc2.f;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.net.CookieManager;
import java.net.CookiePolicy;
import java.net.HttpCookie;
import java.net.HttpURLConnection;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.Collections;
import java.util.List;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: JSONRPC2Session.java */
/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final SSLSocketFactory f95387f = c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private URL f95388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f95389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.thetransactioncompany.jsonrpc2.client.a f95390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private e f95391d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CookieManager f95392e;

    /* JADX INFO: compiled from: JSONRPC2Session.java */
    class a implements X509TrustManager {
        a() {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }
    }

    public b(URL url) {
        if (!url.getProtocol().equalsIgnoreCase("http") && !url.getProtocol().equalsIgnoreCase("https")) {
            throw new IllegalArgumentException("The URL protocol must be HTTP or HTTPS");
        }
        this.f95388a = url;
        this.f95389b = new c();
        this.f95390c = null;
    }

    private void a(URLConnection uRLConnection) {
        uRLConnection.setRequestProperty("Accept-Charset", "UTF-8");
        if (this.f95389b.j() != null) {
            uRLConnection.setRequestProperty("Content-Type", this.f95389b.j());
        }
        if (this.f95389b.g() != null) {
            uRLConnection.setRequestProperty("Origin", this.f95389b.g());
        }
        if (this.f95389b.d()) {
            uRLConnection.setRequestProperty("Accept-Encoding", "gzip, deflate");
        }
        if (this.f95389b.b()) {
            StringBuilder sb2 = new StringBuilder();
            for (HttpCookie httpCookie : f()) {
                if (sb2.length() > 0) {
                    sb2.append("; ");
                }
                sb2.append(httpCookie.toString());
            }
            uRLConnection.setRequestProperty("Cookie", sb2.toString());
        }
    }

    private static void b(URLConnection uRLConnection) {
        if (uRLConnection == null) {
            return;
        }
        try {
            if (uRLConnection.getInputStream() != null) {
                uRLConnection.getInputStream().close();
            }
        } catch (Exception unused) {
        }
        try {
            if (uRLConnection.getOutputStream() != null) {
                uRLConnection.getOutputStream().close();
            }
        } catch (Exception unused2) {
        }
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnection;
            if (httpURLConnection.getErrorStream() != null) {
                httpURLConnection.getErrorStream().close();
            }
        } catch (Exception unused3) {
        }
    }

    public static SSLSocketFactory c() {
        TrustManager[] trustManagerArr = {new a()};
        try {
            SSLContext sSLContext = SSLContext.getInstance("SSL");
            sSLContext.init(null, trustManagerArr, new SecureRandom());
            return sSLContext.getSocketFactory();
        } catch (Exception unused) {
            return null;
        }
    }

    private URLConnection d() throws JSONRPC2SessionException {
        try {
            URLConnection uRLConnectionOpenConnection = this.f95389b.h() != null ? this.f95388a.openConnection(this.f95389b.h()) : this.f95388a.openConnection();
            uRLConnectionOpenConnection.setConnectTimeout(this.f95389b.f());
            uRLConnectionOpenConnection.setReadTimeout(this.f95389b.i());
            a(uRLConnectionOpenConnection);
            uRLConnectionOpenConnection.setDoOutput(true);
            if ((uRLConnectionOpenConnection instanceof HttpsURLConnection) && this.f95389b.y()) {
                SSLSocketFactory sSLSocketFactory = f95387f;
                if (sSLSocketFactory == null) {
                    b(uRLConnectionOpenConnection);
                    throw new JSONRPC2SessionException("Couldn't obtain trust-all SSL socket factory");
                }
                ((HttpsURLConnection) uRLConnectionOpenConnection).setSSLSocketFactory(sSLSocketFactory);
            }
            com.thetransactioncompany.jsonrpc2.client.a aVar = this.f95390c;
            if (aVar != null) {
                aVar.a((HttpURLConnection) uRLConnectionOpenConnection);
            }
            return uRLConnectionOpenConnection;
        } catch (IOException e10) {
            throw new JSONRPC2SessionException("Network exception: " + e10.getMessage(), 1, e10);
        }
    }

    private static void j(URLConnection uRLConnection, String str) throws JSONRPC2SessionException {
        try {
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(uRLConnection.getOutputStream(), "UTF-8");
            outputStreamWriter.write(str);
            outputStreamWriter.flush();
            outputStreamWriter.close();
        } catch (IOException e10) {
            throw new JSONRPC2SessionException("Network exception: " + e10.getMessage(), 1, e10);
        }
    }

    private d k(URLConnection uRLConnection) throws JSONRPC2SessionException {
        try {
            d dVarI = d.i((HttpURLConnection) uRLConnection);
            e eVar = this.f95391d;
            if (eVar != null) {
                eVar.a(dVarI);
            }
            if (!this.f95389b.b()) {
                return dVarI;
            }
            if (this.f95392e == null) {
                this.f95392e = new CookieManager(null, CookiePolicy.ACCEPT_ALL);
            }
            try {
                this.f95392e.put(uRLConnection.getURL().toURI(), dVarI.f());
                return dVarI;
            } catch (IOException e10) {
                throw new JSONRPC2SessionException("I/O exception: " + e10.getMessage(), 1, e10);
            } catch (URISyntaxException e11) {
                throw new JSONRPC2SessionException("Network exception: " + e11.getMessage(), 1, e11);
            }
        } catch (IOException e12) {
            throw new JSONRPC2SessionException("Network exception: " + e12.getMessage(), 1, e12);
        }
    }

    public com.thetransactioncompany.jsonrpc2.client.a e() {
        return this.f95390c;
    }

    public List<HttpCookie> f() {
        CookieManager cookieManager = this.f95392e;
        return cookieManager == null ? Collections.EMPTY_LIST : cookieManager.getCookieStore().getCookies();
    }

    public c g() {
        return this.f95389b;
    }

    public e h() {
        return this.f95391d;
    }

    public URL i() {
        return this.f95388a;
    }

    public f l(com.thetransactioncompany.jsonrpc2.e eVar) throws JSONRPC2SessionException {
        URLConnection uRLConnectionD = d();
        try {
            j(uRLConnectionD, eVar.toString());
            d dVarK = k(uRLConnectionD);
            b(uRLConnectionD);
            String strD = dVarK.d();
            if (!this.f95389b.m(strD)) {
                throw new JSONRPC2SessionException(strD == null ? "Missing Content-Type header in the HTTP response" : android.support.v4.media.d.a("Unexpected \"", strD, "\" content type of the HTTP response"), 2);
            }
            try {
                f fVarT = f.t(dVarK.a(), this.f95389b.q(), this.f95389b.l(), this.f95389b.o());
                Object objM = eVar.m();
                Object objN = fVarT.n();
                if ((objM != null && objN != null && objM.toString().equals(objN.toString())) || ((objM == null && objN == null) || (!fVarT.p() && (fVarT.m().b() == -32700 || fVarT.m().b() == -32600 || fVarT.m().b() == -32603)))) {
                    return fVarT;
                }
                throw new JSONRPC2SessionException("Invalid JSON-RPC 2.0 response: ID mismatch: Returned " + objN + ", expected " + objM, 3);
            } catch (JSONRPC2ParseException e10) {
                throw new JSONRPC2SessionException("Invalid JSON-RPC 2.0 response", 3, e10);
            }
        } catch (Throwable th) {
            b(uRLConnectionD);
            throw th;
        }
    }

    public void m(com.thetransactioncompany.jsonrpc2.b bVar) throws JSONRPC2SessionException {
        URLConnection uRLConnectionD = d();
        try {
            j(uRLConnectionD, bVar.toString());
        } finally {
            b(uRLConnectionD);
        }
    }

    public void n(com.thetransactioncompany.jsonrpc2.client.a aVar) {
        this.f95390c = aVar;
    }

    public void o(c cVar) {
        if (cVar == null) {
            throw new IllegalArgumentException("The client session options must not be null");
        }
        this.f95389b = cVar;
    }

    public void p(e eVar) {
        this.f95391d = eVar;
    }

    public void q(URL url) {
        if (url == null) {
            throw new IllegalArgumentException("The server URL must not be null");
        }
        this.f95388a = url;
    }
}