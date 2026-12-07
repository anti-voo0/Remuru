package com.qiniu.auth;

import com.qiniu.utils.QiniuException;
import java.io.IOException;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpRequestBase;
import org.apache.http.conn.ClientConnectionManager;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager;
import org.apache.http.params.HttpParams;

/* JADX INFO: compiled from: Client2.java */
/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected HttpClient f94449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HttpPost f94450b;

    public c(HttpClient httpClient) {
        this.f94449a = httpClient;
    }

    public static c c() {
        return new c(d());
    }

    public static HttpClient d() {
        DefaultHttpClient defaultHttpClient = new DefaultHttpClient();
        ClientConnectionManager connectionManager = defaultHttpClient.getConnectionManager();
        HttpParams params = defaultHttpClient.getParams();
        params.setParameter("http.protocol.handle-redirects", Boolean.FALSE);
        return new DefaultHttpClient(new ThreadSafeClientConnManager(params, connectionManager.getSchemeRegistry()), params);
    }

    public void a(String str, HttpEntity httpEntity, a aVar) {
        Header contentType = httpEntity.getContentType();
        String value = contentType == null ? "application/octet-stream" : contentType.getValue();
        HttpPost httpPost = new HttpPost(str);
        this.f94450b = httpPost;
        httpPost.setEntity(httpEntity);
        if (value != null) {
            this.f94450b.setHeader("Content-Type", value);
        }
        try {
            HttpResponse httpResponseE = e(this.f94450b);
            int statusCode = httpResponseE.getStatusLine().getStatusCode();
            if (statusCode == 200) {
                aVar.e(null);
                return;
            }
            if (statusCode == 204) {
                aVar.e(("{\"statusCode\":\"" + statusCode + "\"}").getBytes("utf-8"));
                return;
            }
            if (statusCode != 303) {
                aVar.b(new QiniuException(-1, "statusCode" + statusCode, "request failed"));
            } else {
                Header firstHeader = httpResponseE.getFirstHeader("Location");
                aVar.e(("{\"url\":\"" + (firstHeader == null ? "" : firstHeader.getValue()) + "\"}").getBytes("utf-8"));
            }
        } catch (IOException e10) {
            aVar.b(new QiniuException(-1, "ioexception", e10.getMessage()));
            e10.printStackTrace();
        }
    }

    public void b() {
        HttpPost httpPost = this.f94450b;
        if (httpPost != null) {
            httpPost.abort();
        }
        this.f94449a.getConnectionManager().closeExpiredConnections();
        this.f94449a.getConnectionManager().shutdown();
    }

    protected HttpResponse e(HttpRequestBase httpRequestBase) throws IOException {
        httpRequestBase.setHeader("User-Agent", j8.a.b());
        return this.f94449a.execute(httpRequestBase);
    }
}