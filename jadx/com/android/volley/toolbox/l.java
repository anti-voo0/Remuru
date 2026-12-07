package com.android.volley.toolbox;

import com.android.volley.AuthFailureError;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.apache.http.HttpResponse;
import org.apache.http.NameValuePair;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpDelete;
import org.apache.http.client.methods.HttpEntityEnclosingRequestBase;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpHead;
import org.apache.http.client.methods.HttpOptions;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpPut;
import org.apache.http.client.methods.HttpTrace;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.entity.ByteArrayEntity;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpParams;

/* JADX INFO: compiled from: HttpClientStack.java */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class l implements o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f72702b = "Content-Type";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final HttpClient f72703a;

    /* JADX INFO: compiled from: HttpClientStack.java */
    public static final class a extends HttpEntityEnclosingRequestBase {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final String f72704a = "PATCH";

        public a() {
        }

        @Override // org.apache.http.client.methods.HttpRequestBase, org.apache.http.client.methods.HttpUriRequest
        public String getMethod() {
            return "PATCH";
        }

        public a(URI uri) {
            setURI(uri);
        }

        public a(String str) {
            setURI(URI.create(str));
        }
    }

    public l(HttpClient httpClient) {
        this.f72703a = httpClient;
    }

    static HttpUriRequest b(com.android.volley.n<?> nVar, Map<String, String> map) throws AuthFailureError {
        switch (nVar.getMethod()) {
            case -1:
                byte[] postBody = nVar.getPostBody();
                if (postBody == null) {
                    return new HttpGet(nVar.getUrl());
                }
                HttpPost httpPost = new HttpPost(nVar.getUrl());
                httpPost.addHeader("Content-Type", nVar.getPostBodyContentType());
                httpPost.setEntity(new ByteArrayEntity(postBody));
                return httpPost;
            case 0:
                return new HttpGet(nVar.getUrl());
            case 1:
                HttpPost httpPost2 = new HttpPost(nVar.getUrl());
                httpPost2.addHeader("Content-Type", nVar.getBodyContentType());
                e(httpPost2, nVar);
                return httpPost2;
            case 2:
                HttpPut httpPut = new HttpPut(nVar.getUrl());
                httpPut.addHeader("Content-Type", nVar.getBodyContentType());
                e(httpPut, nVar);
                return httpPut;
            case 3:
                return new HttpDelete(nVar.getUrl());
            case 4:
                return new HttpHead(nVar.getUrl());
            case 5:
                return new HttpOptions(nVar.getUrl());
            case 6:
                return new HttpTrace(nVar.getUrl());
            case 7:
                a aVar = new a(nVar.getUrl());
                aVar.addHeader("Content-Type", nVar.getBodyContentType());
                e(aVar, nVar);
                return aVar;
            default:
                throw new IllegalStateException("Unknown request method.");
        }
    }

    private static List<NameValuePair> c(Map<String, String> map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (String str : map.keySet()) {
            arrayList.add(new BasicNameValuePair(str, map.get(str)));
        }
        return arrayList;
    }

    private static void e(HttpEntityEnclosingRequestBase httpEntityEnclosingRequestBase, com.android.volley.n<?> nVar) throws AuthFailureError {
        byte[] body = nVar.getBody();
        if (body != null) {
            httpEntityEnclosingRequestBase.setEntity(new ByteArrayEntity(body));
        }
    }

    private static void f(HttpUriRequest httpUriRequest, Map<String, String> map) {
        for (String str : map.keySet()) {
            httpUriRequest.setHeader(str, map.get(str));
        }
    }

    @Override // com.android.volley.toolbox.o
    public HttpResponse a(com.android.volley.n<?> nVar, Map<String, String> map) throws IOException, AuthFailureError {
        HttpUriRequest httpUriRequestB = b(nVar, map);
        f(httpUriRequestB, map);
        f(httpUriRequestB, nVar.getHeaders());
        HttpParams params = httpUriRequestB.getParams();
        int timeoutMs = nVar.getTimeoutMs();
        HttpConnectionParams.setConnectionTimeout(params, 5000);
        HttpConnectionParams.setSoTimeout(params, timeoutMs);
        return this.f72703a.execute(httpUriRequestB);
    }

    protected void d(HttpUriRequest httpUriRequest) throws IOException {
    }
}