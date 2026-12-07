package com.android.volley.toolbox;

import com.android.volley.AuthFailureError;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Map;
import org.apache.http.Header;
import org.apache.http.HttpResponse;
import org.apache.http.conn.ConnectTimeoutException;

/* JADX INFO: compiled from: AdaptedHttpStack.java */
/* JADX INFO: loaded from: classes3.dex */
class a extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o f72633a;

    a(o oVar) {
        this.f72633a = oVar;
    }

    @Override // com.android.volley.toolbox.e
    public n b(com.android.volley.n<?> nVar, Map<String, String> map) throws IOException, AuthFailureError {
        try {
            HttpResponse httpResponseA = this.f72633a.a(nVar, map);
            int statusCode = httpResponseA.getStatusLine().getStatusCode();
            Header[] allHeaders = httpResponseA.getAllHeaders();
            ArrayList arrayList = new ArrayList(allHeaders.length);
            for (Header header : allHeaders) {
                arrayList.add(new com.android.volley.i(header.getName(), header.getValue()));
            }
            if (httpResponseA.getEntity() == null) {
                return new n(statusCode, arrayList);
            }
            long contentLength = httpResponseA.getEntity().getContentLength();
            if (((int) contentLength) == contentLength) {
                return new n(statusCode, arrayList, (int) httpResponseA.getEntity().getContentLength(), httpResponseA.getEntity().getContent());
            }
            throw new IOException(androidx.camera.camera2.internal.u.a("Response too large: ", contentLength));
        } catch (ConnectTimeoutException e10) {
            throw new SocketTimeoutException(e10.getMessage());
        }
    }
}