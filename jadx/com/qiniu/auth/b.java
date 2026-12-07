package com.qiniu.auth;

import android.os.AsyncTask;
import com.qiniu.utils.QiniuException;
import java.io.IOException;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpRequestBase;
import org.apache.http.conn.ClientConnectionManager;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager;
import org.apache.http.params.HttpParams;
import org.apache.http.util.EntityUtils;

/* JADX INFO: compiled from: Client.java */
/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected HttpClient f94444a;

    /* JADX INFO: compiled from: Client.java */
    public class a extends AsyncTask<Object, Object, Object> implements com.qiniu.utils.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        HttpRequestBase f94445a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        com.qiniu.auth.a f94446b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f94447c;

        public a() {
        }

        public void a(QiniuException qiniuException) {
            publishProgress(qiniuException);
            cancel(true);
        }

        public void b(HttpRequestBase httpRequestBase, com.qiniu.auth.a aVar) {
            this.f94445a = httpRequestBase;
            this.f94446b = aVar;
        }

        public void c(long j10, long j11) {
            publishProgress(Long.valueOf(j10), Long.valueOf(j11));
        }

        @Override // android.os.AsyncTask
        protected Object doInBackground(Object... objArr) {
            try {
                HttpResponse httpResponseJ = b.this.j(this.f94445a);
                int statusCode = httpResponseJ.getStatusLine().getStatusCode();
                String reasonPhrase = httpResponseJ.getStatusLine().getReasonPhrase();
                Header firstHeader = httpResponseJ.getFirstHeader("X-Log");
                String value = "";
                String value2 = firstHeader == null ? "" : firstHeader.getValue();
                Header firstHeader2 = httpResponseJ.getFirstHeader("X-Reqid");
                String value3 = firstHeader2 == null ? "" : firstHeader2.getValue();
                if (statusCode == 401) {
                    return new QiniuException(401, value3, reasonPhrase);
                }
                byte[] byteArray = EntityUtils.toByteArray(httpResponseJ.getEntity());
                if (statusCode / 100 == 2) {
                    return null;
                }
                if (statusCode != 303) {
                    return byteArray.length > 0 ? new QiniuException(statusCode, value3, new String(byteArray)) : value2.length() > 0 ? new QiniuException(statusCode, value3, value2) : new QiniuException(statusCode, value3, reasonPhrase);
                }
                Header firstHeader3 = httpResponseJ.getFirstHeader("Location");
                if (firstHeader3 != null) {
                    value = firstHeader3.getValue();
                }
                return ("{\"url\":\"" + value + "\"}").getBytes("utf-8");
            } catch (IOException e10) {
                e10.printStackTrace();
                return new QiniuException(-2, "net IOException", e10);
            }
        }

        @Override // android.os.AsyncTask
        protected void onPostExecute(Object obj) {
            if (this.f94447c) {
                return;
            }
            if (obj instanceof QiniuException) {
                this.f94446b.b((QiniuException) obj);
            } else {
                this.f94446b.e((byte[]) obj);
            }
        }

        @Override // android.os.AsyncTask
        protected void onProgressUpdate(Object... objArr) {
            if (this.f94447c) {
                return;
            }
            if (objArr.length == 1) {
                Object obj = objArr[0];
                if (obj instanceof QiniuException) {
                    this.f94446b.b((QiniuException) obj);
                    this.f94447c = true;
                    return;
                }
            }
            this.f94446b.a(((Long) objArr[0]).longValue(), ((Long) objArr[1]).longValue());
        }
    }

    public b(HttpClient httpClient) {
        this.f94444a = httpClient;
    }

    public static b d() {
        return new b(h());
    }

    public static a g(String str, com.qiniu.auth.a aVar) {
        b bVarD = d();
        return bVarD.f(bVarD.new a(), str, aVar);
    }

    public static HttpClient h() {
        DefaultHttpClient defaultHttpClient = new DefaultHttpClient();
        ClientConnectionManager connectionManager = defaultHttpClient.getConnectionManager();
        HttpParams params = defaultHttpClient.getParams();
        params.setParameter("http.protocol.handle-redirects", Boolean.FALSE);
        return new DefaultHttpClient(new ThreadSafeClientConnManager(params, connectionManager.getSchemeRegistry()), params);
    }

    public a a(a aVar, String str, String str2, HttpEntity httpEntity, com.qiniu.auth.a aVar2) {
        HttpPost httpPost = new HttpPost(str);
        httpPost.setEntity(httpEntity);
        if (str2 != null) {
            httpPost.setHeader("Content-Type", str2);
        }
        return e(aVar, httpPost, aVar2);
    }

    public a b(a aVar, String str, HttpEntity httpEntity, com.qiniu.auth.a aVar2) {
        Header contentType = httpEntity.getContentType();
        return a(aVar, str, contentType == null ? "application/octet-stream" : contentType.getValue(), httpEntity, aVar2);
    }

    public void c() {
        this.f94444a.getConnectionManager().closeExpiredConnections();
        this.f94444a.getConnectionManager().shutdown();
    }

    protected a e(a aVar, HttpRequestBase httpRequestBase, com.qiniu.auth.a aVar2) {
        aVar.b(httpRequestBase, aVar2);
        aVar.execute(new Object[0]);
        return aVar;
    }

    public a f(a aVar, String str, com.qiniu.auth.a aVar2) {
        return e(aVar, new HttpGet(str), aVar2);
    }

    public a i() {
        return new a();
    }

    protected HttpResponse j(HttpRequestBase httpRequestBase) throws IOException {
        httpRequestBase.setHeader("User-Agent", j8.a.b());
        return this.f94444a.execute(httpRequestBase);
    }
}