package com.androidquery.callback;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.util.Xml;
import android.view.View;
import androidx.camera.core.impl.utils.i;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpHost;
import org.apache.http.HttpResponse;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpDelete;
import org.apache.http.client.methods.HttpEntityEnclosingRequestBase;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpPut;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.conn.HttpHostConnectException;
import org.apache.http.conn.params.ConnManagerParams;
import org.apache.http.conn.params.ConnPerRouteBean;
import org.apache.http.conn.scheme.PlainSocketFactory;
import org.apache.http.conn.scheme.Scheme;
import org.apache.http.conn.scheme.SchemeRegistry;
import org.apache.http.conn.scheme.SocketFactory;
import org.apache.http.conn.ssl.SSLSocketFactory;
import org.apache.http.impl.client.BasicCookieStore;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.params.BasicHttpParams;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpParams;
import org.apache.http.protocol.BasicHttpContext;
import org.apache.http.protocol.HttpContext;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: AbstractAjaxCallback.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a<T, K> implements Runnable {
    private static int H = 30000;
    private static String I = null;
    private static int L = 4;
    private static boolean M = true;
    private static boolean Q = true;
    private static f X;
    private static ExecutorService Z;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static SocketFactory f72771p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private static DefaultHttpClient f72772p1;
    private HttpHost C;
    private boolean D;
    private boolean E;
    private boolean F;
    private boolean G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Class<T> f72776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Reference<Object> f72777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f72778c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f72779d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private WeakReference<Object> f72780e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f72781f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f72782g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Map<String, Object> f72783h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Map<String, String> f72784i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Map<String, String> f72785j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private f f72786k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected T f72787l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private File f72789n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private File f72790o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private com.androidquery.auth.a f72791p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected c f72792q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected boolean f72793r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected boolean f72794s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f72795t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f72797v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private WeakReference<Activity> f72799x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private HttpUriRequest f72801z;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private static final String f72773p2 = "\r\n";

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private static final String f72775x2 = "*****";

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    private static final String f72774w2 = "--";
    private static final Class<?>[] Y = {String.class, Object.class, c.class};
    private static int Q1 = 200;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f72788m = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f72796u = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private String f72798w = "UTF-8";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f72800y = 4;
    private boolean A = true;
    private int B = 0;

    /* JADX INFO: renamed from: com.androidquery.callback.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractAjaxCallback.java */
    class RunnableC0730a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f72802a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f72803b;

        RunnableC0730a(Object obj, boolean z10) {
            this.f72802a = obj;
            this.f72803b = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.androidquery.util.c.R(this.f72802a, a.this.f72781f, this.f72803b);
        }
    }

    private static Map<String, Object> A(Uri uri) {
        HashMap map = new HashMap();
        for (String str : uri.getQuery().split("&")) {
            String[] strArrSplit = str.split("=");
            if (strArrSplit.length >= 2) {
                map.put(strArrSplit[0], strArrSplit[1]);
            } else if (strArrSplit.length == 1) {
                map.put(strArrSplit[0], "");
            }
        }
        return map;
    }

    private static String B(Uri uri) {
        String str = uri.getScheme() + "://" + uri.getAuthority() + uri.getPath();
        String fragment = uri.getFragment();
        return fragment != null ? i.a(str, "#", fragment) : str;
    }

    private String C0(String str) {
        int iIndexOf;
        if (str == null || (iIndexOf = str.indexOf("charset")) == -1) {
            return null;
        }
        int iIndexOf2 = str.indexOf(";", iIndexOf);
        if (iIndexOf2 == -1) {
            iIndexOf2 = str.length();
        }
        return str.substring(iIndexOf + 7, iIndexOf2).replaceAll("[^\\w-]", "");
    }

    private static String D0(String str) {
        return str.replaceAll(" ", "%20").replaceAll("\\|", "%7C");
    }

    private void F() {
        if (this.f72787l == null || !this.f72793r) {
            return;
        }
        byte[] bArrN = this.f72792q.n();
        if (bArrN != null) {
            try {
                if (this.f72792q.z() == 1) {
                    File fileL = L();
                    if (!this.f72792q.u()) {
                        G(this.f72781f, this.f72787l, fileL, bArrN);
                    } else if (fileL.exists()) {
                        fileL.delete();
                    }
                }
            } catch (Exception e10) {
                com.androidquery.util.a.k(e10);
            }
        }
        this.f72792q.f(null);
    }

    private void I() {
        File fileC = c(this.f72789n, M());
        if (fileC != null) {
            this.f72792q.I(3);
            T tE = E(this.f72781f, fileC, this.f72792q);
            this.f72787l = tE;
            if (tE != null) {
                this.f72792q.J(new Date(fileC.lastModified())).g();
            }
        }
    }

    public static int J() {
        ExecutorService executorService = Z;
        if (executorService instanceof ThreadPoolExecutor) {
            return ((ThreadPoolExecutor) executorService).getActiveCount();
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private K L0() {
        return this;
    }

    private String M() {
        com.androidquery.auth.a aVar = this.f72791p;
        return aVar != null ? aVar.h(this.f72781f) : this.f72781f;
    }

    public static void M0(String str) {
        I = str;
    }

    public static void N0(boolean z10) {
        M = z10;
    }

    public static void O0(int i10) {
        int iMax = Math.max(1, Math.min(25, i10));
        L = iMax;
        Z = null;
        com.androidquery.util.a.j("setting network limit", Integer.valueOf(iMax));
    }

    private String P(String str) {
        Matcher matcher = Pattern.compile("<meta [^>]*http-equiv[^>]*\"Content-Type\"[^>]*>", 2).matcher(str);
        if (matcher.find()) {
            return C0(matcher.group());
        }
        return null;
    }

    public static void P0(boolean z10) {
        Q = z10;
        f72772p1 = null;
    }

    private static DefaultHttpClient Q() {
        if (f72772p1 == null || !Q) {
            com.androidquery.util.a.i("creating http client");
            BasicHttpParams basicHttpParams = new BasicHttpParams();
            HttpConnectionParams.setConnectionTimeout(basicHttpParams, H);
            HttpConnectionParams.setSoTimeout(basicHttpParams, H);
            ConnManagerParams.setMaxConnectionsPerRoute(basicHttpParams, new ConnPerRouteBean(25));
            HttpConnectionParams.setSocketBufferSize(basicHttpParams, 8192);
            SchemeRegistry schemeRegistry = new SchemeRegistry();
            schemeRegistry.register(new Scheme("http", PlainSocketFactory.getSocketFactory(), 80));
            SocketFactory socketFactory = f72771p0;
            if (socketFactory == null) {
                socketFactory = SSLSocketFactory.getSocketFactory();
            }
            schemeRegistry.register(new Scheme("https", socketFactory, 443));
            f72772p1 = new DefaultHttpClient(new ThreadSafeClientConnManager(basicHttpParams, schemeRegistry), basicHttpParams);
        }
        return f72772p1;
    }

    public static void Q0(SocketFactory socketFactory) {
        f72771p0 = socketFactory;
        f72772p1 = null;
    }

    public static void R0(int i10) {
        H = i10;
    }

    private String S(HttpEntity httpEntity) {
        Header contentEncoding;
        if (httpEntity == null || (contentEncoding = httpEntity.getContentEncoding()) == null) {
            return null;
        }
        return contentEncoding.getValue();
    }

    public static void T0(f fVar) {
        X = fVar;
    }

    protected static int U() {
        return Q1;
    }

    private String W(String str) {
        String str2 = this.f72782g;
        if (str2 != null) {
            str = str2;
        }
        com.androidquery.auth.a aVar = this.f72791p;
        return aVar != null ? aVar.i(str) : str;
    }

    private File X() {
        File fileR;
        if (o0()) {
            fileR = this.f72790o;
            if (fileR == null) {
                if (this.f72793r) {
                    fileR = L();
                } else {
                    File fileA = com.androidquery.util.a.A();
                    if (fileA == null) {
                        fileA = this.f72789n;
                    }
                    fileR = com.androidquery.util.a.r(fileA, this.f72781f);
                }
            }
        } else {
            fileR = null;
        }
        if (fileR == null || fileR.exists()) {
            return fileR;
        }
        try {
            fileR.getParentFile().mkdirs();
            fileR.createNewFile();
            return fileR;
        } catch (Exception e10) {
            com.androidquery.util.a.R(e10);
            return null;
        }
    }

    private byte[] Y0(String str, InputStream inputStream) throws IOException {
        if ("gzip".equalsIgnoreCase(str)) {
            inputStream = new GZIPInputStream(inputStream);
        }
        return com.androidquery.util.a.c0(inputStream);
    }

    private void d() {
        String str = this.f72781f;
        if (str != null && this.f72794s) {
            s0(str, this.f72787l);
        }
        l();
        o();
    }

    private void e1() {
        if (this.E) {
            synchronized (this) {
                try {
                    notifyAll();
                } catch (Exception unused) {
                }
            }
        }
    }

    private void f0(String str, Map<String, String> map, c cVar) throws Throwable {
        com.androidquery.util.a.j("get", str);
        String strD0 = D0(str);
        g0(new HttpDelete(strD0), strD0, map, cVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.io.Closeable] */
    private void g0(HttpUriRequest httpUriRequest, String str, Map<String, String> map, c cVar) throws Throwable {
        HttpResponse httpResponseW;
        InputStream content;
        String str2;
        String str3;
        File fileX;
        OutputStream bufferedOutputStream;
        byte[] byteArray;
        String str4 = I;
        if (str4 != null) {
            httpUriRequest.addHeader("User-Agent", str4);
        }
        if (map != null) {
            for (String str5 : map.keySet()) {
                httpUriRequest.addHeader(str5, map.get(str5));
            }
        }
        ?? r42 = "gzip";
        if (M && (map == null || !map.containsKey("Accept-Encoding"))) {
            httpUriRequest.addHeader("Accept-Encoding", "gzip");
        }
        String strP0 = p0();
        if (strP0 != null) {
            httpUriRequest.addHeader("Cookie", strP0);
        }
        com.androidquery.auth.a aVar = this.f72791p;
        if (aVar != null) {
            aVar.b(this, httpUriRequest);
        }
        DefaultHttpClient defaultHttpClientQ = Q();
        HttpParams params = httpUriRequest.getParams();
        HttpHost httpHost = this.C;
        if (httpHost != null) {
            params.setParameter("http.route.default-proxy", httpHost);
        }
        int i10 = this.f72796u;
        if (i10 > 0) {
            params.setParameter("http.connection.timeout", Integer.valueOf(i10));
            params.setParameter("http.socket.timeout", Integer.valueOf(this.f72796u));
        }
        BasicHttpContext basicHttpContext = new BasicHttpContext();
        basicHttpContext.setAttribute("http.cookie-store", new BasicCookieStore());
        this.f72801z = httpUriRequest;
        if (this.G) {
            throw new IOException("Aborted");
        }
        ?? r82 = 0;
        inputStream = null;
        InputStream inputStream = null;
        byte[] bArr = null;
        try {
            httpResponseW = w(httpUriRequest, defaultHttpClientQ, basicHttpContext);
        } catch (HttpHostConnectException e10) {
            if (this.C == null) {
                throw e10;
            }
            com.androidquery.util.a.i("proxy failed, retrying without proxy");
            params.setParameter("http.route.default-proxy", null);
            httpResponseW = w(httpUriRequest, defaultHttpClientQ, basicHttpContext);
        }
        HttpResponse httpResponse = httpResponseW;
        int statusCode = httpResponse.getStatusLine().getStatusCode();
        String reasonPhrase = httpResponse.getStatusLine().getReasonPhrase();
        HttpEntity entity = httpResponse.getEntity();
        if (statusCode < 200 || statusCode >= 300) {
            try {
                if (entity != null) {
                    try {
                        content = entity.getContent();
                        try {
                            str2 = new String(Y0(S(entity), content), "UTF-8");
                        } catch (Exception e11) {
                            e = e11;
                            str2 = null;
                        }
                        try {
                            com.androidquery.util.a.j("error", str2);
                            r42 = content;
                        } catch (Exception e12) {
                            e = e12;
                            com.androidquery.util.a.k(e);
                            r42 = content;
                        }
                    } catch (Exception e13) {
                        e = e13;
                        content = null;
                        str2 = null;
                    } catch (Throwable th) {
                        th = th;
                        com.androidquery.util.a.f(r82);
                        throw th;
                    }
                } else {
                    r42 = 0;
                    str2 = null;
                }
                com.androidquery.util.a.f(r42);
                str3 = str;
                fileX = null;
            } catch (Throwable th2) {
                th = th2;
                r82 = r42;
            }
        } else {
            String str6 = ((HttpHost) basicHttpContext.getAttribute("http.target_host")).toURI() + ((HttpUriRequest) basicHttpContext.getAttribute("http.request")).getURI();
            int iMax = Math.max(32, Math.min(65536, (int) entity.getContentLength()));
            try {
                fileX = X();
                if (fileX == null) {
                    bufferedOutputStream = new com.androidquery.util.e(iMax);
                } else {
                    fileX.createNewFile();
                    bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(fileX));
                }
                try {
                    InputStream content2 = entity.getContent();
                    try {
                        if ("gzip".equalsIgnoreCase(S(entity))) {
                            content2 = new GZIPInputStream(content2);
                        }
                        q(content2, bufferedOutputStream, (int) entity.getContentLength());
                        bufferedOutputStream.flush();
                        if (fileX == null) {
                            byteArray = ((com.androidquery.util.e) bufferedOutputStream).toByteArray();
                        } else if (!fileX.exists() || fileX.length() == 0) {
                            byteArray = null;
                            fileX = null;
                        } else {
                            byteArray = null;
                        }
                        com.androidquery.util.a.f(content2);
                        com.androidquery.util.a.f(bufferedOutputStream);
                        bArr = byteArray;
                        str3 = str6;
                        str2 = null;
                    } catch (Throwable th3) {
                        th = th3;
                        inputStream = content2;
                        com.androidquery.util.a.f(inputStream);
                        com.androidquery.util.a.f(bufferedOutputStream);
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                bufferedOutputStream = null;
            }
        }
        com.androidquery.util.a.j("response", Integer.valueOf(statusCode));
        if (bArr != null) {
            com.androidquery.util.a.j(Integer.valueOf(bArr.length), str);
        }
        cVar.d(statusCode).D(reasonPhrase).h(str2).F(str3).J(new Date()).f(bArr).j(fileX).a(defaultHttpClientQ).e(basicHttpContext).B(httpResponse.getAllHeaders());
    }

    private void g1(Context context) {
        T tR0 = r0(this.f72781f);
        if (tR0 == null) {
            this.f72789n = com.androidquery.util.a.q(context, this.f72788m);
            x(this);
        } else {
            this.f72787l = tR0;
            this.f72792q.I(4).g();
            l();
        }
    }

    private void h0(String str, HttpEntityEnclosingRequestBase httpEntityEnclosingRequestBase, Map<String, String> map, Map<String, Object> map2, c cVar) throws Throwable {
        HttpEntity urlEncodedFormEntity;
        httpEntityEnclosingRequestBase.getParams().setBooleanParameter("http.protocol.expect-continue", false);
        Object obj = map2.get("%entity");
        if (obj instanceof HttpEntity) {
            urlEncodedFormEntity = (HttpEntity) obj;
        } else {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, Object> entry : map2.entrySet()) {
                Object value = entry.getValue();
                if (value != null) {
                    arrayList.add(new BasicNameValuePair(entry.getKey(), value.toString()));
                }
            }
            urlEncodedFormEntity = new UrlEncodedFormEntity(arrayList, "UTF-8");
        }
        if (map != null && !map.containsKey("Content-Type")) {
            map.put("Content-Type", "application/x-www-form-urlencoded;charset=UTF-8");
        }
        httpEntityEnclosingRequestBase.setEntity(urlEncodedFormEntity);
        g0(httpEntityEnclosingRequestBase, str, map, cVar);
    }

    private static void h1(DataOutputStream dataOutputStream, String str, String str2, InputStream inputStream) throws IOException {
        dataOutputStream.writeBytes("--*****\r\n");
        dataOutputStream.writeBytes("Content-Disposition: form-data; name=\"" + str + "\"; filename=\"" + str2 + "\"\r\n");
        dataOutputStream.writeBytes("Content-Type: application/octet-stream");
        dataOutputStream.writeBytes("\r\n");
        dataOutputStream.writeBytes("Content-Transfer-Encoding: binary");
        dataOutputStream.writeBytes("\r\n");
        dataOutputStream.writeBytes("\r\n");
        com.androidquery.util.a.g(inputStream, dataOutputStream);
        dataOutputStream.writeBytes("\r\n");
    }

    private void i() throws Throwable {
        if (!this.f72795t && this.f72793r) {
            I();
        }
        if (this.f72787l == null) {
            this.f72787l = null;
        }
        if (this.f72787l == null) {
            z0();
        }
    }

    private void i0(String str, Map<String, String> map, c cVar) throws Throwable {
        com.androidquery.util.a.j("get", str);
        String strD0 = D0(str);
        g0(new HttpGet(strD0), strD0, map, cVar);
    }

    private static void i1(DataOutputStream dataOutputStream, String str, String str2) throws IOException {
        dataOutputStream.writeBytes("--*****\r\n");
        dataOutputStream.writeBytes("Content-Disposition: form-data; name=\"" + str + "\"");
        dataOutputStream.writeBytes("\r\n");
        dataOutputStream.writeBytes("\r\n");
        dataOutputStream.write(str2.getBytes("UTF-8"));
        dataOutputStream.writeBytes("\r\n");
    }

    private void j0(String str, Map<String, String> map, Map<String, Object> map2, c cVar) throws IOException {
        String str2;
        byte[] bArrY0;
        com.androidquery.util.a.j("multipart", str);
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setConnectTimeout(H * 4);
        httpURLConnection.setDoInput(true);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("Connection", "Keep-Alive");
        httpURLConnection.setRequestProperty("Content-Type", "multipart/form-data;charset=utf-8;boundary=*****");
        if (map != null) {
            for (String str3 : map.keySet()) {
                httpURLConnection.setRequestProperty(str3, map.get(str3));
            }
        }
        String strP0 = p0();
        if (strP0 != null) {
            httpURLConnection.setRequestProperty("Cookie", strP0);
        }
        DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
        for (Map.Entry<String, Object> entry : map2.entrySet()) {
            j1(dataOutputStream, entry.getKey(), entry.getValue());
        }
        dataOutputStream.writeBytes("--*****--\r\n");
        dataOutputStream.flush();
        dataOutputStream.close();
        httpURLConnection.connect();
        int responseCode = httpURLConnection.getResponseCode();
        String responseMessage = httpURLConnection.getResponseMessage();
        String contentEncoding = httpURLConnection.getContentEncoding();
        if (responseCode < 200 || responseCode >= 300) {
            str2 = new String(Y0(contentEncoding, httpURLConnection.getErrorStream()), "UTF-8");
            com.androidquery.util.a.j("error", str2);
            bArrY0 = null;
        } else {
            bArrY0 = Y0(contentEncoding, httpURLConnection.getInputStream());
            str2 = null;
        }
        com.androidquery.util.a.j("response", Integer.valueOf(responseCode));
        if (bArrY0 != null) {
            com.androidquery.util.a.j(Integer.valueOf(bArrY0.length), str);
        }
        cVar.d(responseCode).D(responseMessage).F(str).J(new Date()).f(bArrY0).h(str2).a(null);
    }

    private static void j1(DataOutputStream dataOutputStream, String str, Object obj) throws IOException {
        if (obj == null) {
            return;
        }
        if (obj instanceof File) {
            File file = (File) obj;
            h1(dataOutputStream, str, file.getName(), new FileInputStream(file));
        } else if (obj instanceof byte[]) {
            h1(dataOutputStream, str, str, new ByteArrayInputStream((byte[]) obj));
        } else if (obj instanceof InputStream) {
            h1(dataOutputStream, str, str, (InputStream) obj);
        } else {
            i1(dataOutputStream, str, obj.toString());
        }
    }

    private void k0(String str, Map<String, String> map, Map<String, Object> map2, c cVar) throws Throwable {
        com.androidquery.util.a.j("post", str);
        h0(str, new HttpPost(str), map, map2, cVar);
    }

    private void l0(String str, Map<String, String> map, Map<String, Object> map2, c cVar) throws Throwable {
        com.androidquery.util.a.j("put", str);
        h0(str, new HttpPut(str), map, map2, cVar);
    }

    private boolean m0() {
        WeakReference<Activity> weakReference = this.f72799x;
        if (weakReference == null) {
            return true;
        }
        Activity activity = weakReference.get();
        return (activity == null || activity.isFinishing()) ? false : true;
    }

    public static void n() {
        ExecutorService executorService = Z;
        if (executorService != null) {
            executorService.shutdownNow();
            Z = null;
        }
        d.v1();
    }

    private static boolean n0(Map<String, Object> map) {
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            Object value = entry.getValue();
            com.androidquery.util.a.j(entry.getKey(), value);
            if ((value instanceof File) || (value instanceof byte[]) || (value instanceof InputStream)) {
                return true;
            }
        }
        return false;
    }

    private void o() {
        this.f72777b = null;
        this.f72778c = null;
        this.f72780e = null;
        this.f72801z = null;
        this.f72786k = null;
        this.f72791p = null;
        this.f72799x = null;
    }

    private String p0() {
        Map<String, String> map = this.f72785j;
        if (map == null || map.size() == 0) {
            return null;
        }
        Iterator<String> it = this.f72785j.keySet().iterator();
        StringBuilder sb2 = new StringBuilder();
        while (it.hasNext()) {
            String next = it.next();
            String str = this.f72785j.get(next);
            sb2.append(next);
            sb2.append("=");
            sb2.append(str);
            if (it.hasNext()) {
                sb2.append("; ");
            }
        }
        return sb2.toString();
    }

    private void q(InputStream inputStream, OutputStream outputStream, int i10) throws IOException {
        WeakReference<Object> weakReference = this.f72780e;
        Object obj = weakReference != null ? weakReference.get() : null;
        com.androidquery.util.a.h(inputStream, outputStream, i10, obj != null ? new com.androidquery.util.f(obj) : null);
    }

    private String r(byte[] bArr, String str, c cVar) {
        String str2 = null;
        try {
        } catch (Exception e10) {
            e = e10;
        }
        if (!"utf-8".equalsIgnoreCase(str)) {
            return new String(bArr, str);
        }
        String strC0 = C0(cVar.s("Content-Type"));
        com.androidquery.util.a.j("parsing header", strC0);
        if (strC0 != null) {
            return new String(bArr, strC0);
        }
        String str3 = new String(bArr, "utf-8");
        try {
            String strP = P(str3);
            com.androidquery.util.a.j("parsing needed", strP);
            if (strP == null || "utf-8".equalsIgnoreCase(strP)) {
                return str3;
            }
            com.androidquery.util.a.j("correction needed", strP);
            String str4 = new String(bArr, strP);
            try {
                cVar.f(str4.getBytes("utf-8"));
                return str4;
            } catch (Exception e11) {
                e = e11;
                str2 = str4;
            }
        } catch (Exception e12) {
            e = e12;
            str2 = str3;
        }
        com.androidquery.util.a.R(e);
        return str2;
    }

    private void t() {
        this.f72787l = null;
    }

    private HttpResponse w(HttpUriRequest httpUriRequest, DefaultHttpClient defaultHttpClient, HttpContext httpContext) throws IOException {
        if (!httpUriRequest.getURI().getAuthority().contains("_")) {
            return defaultHttpClient.execute(httpUriRequest, httpContext);
        }
        URL url = httpUriRequest.getURI().toURL();
        return defaultHttpClient.execute(url.getPort() == -1 ? new HttpHost(url.getHost(), 80, url.getProtocol()) : new HttpHost(url.getHost(), url.getPort(), url.getProtocol()), httpUriRequest, httpContext);
    }

    private void w0() throws Throwable {
        String str = this.f72781f;
        Map<String, Object> map = this.f72783h;
        if (map == null && str.length() > 2000) {
            Uri uri = Uri.parse(str);
            String strB = B(uri);
            map = A(uri);
            str = strB;
        }
        String strW = W(str);
        int i10 = this.f72800y;
        if (2 == i10) {
            f0(strW, this.f72784i, this.f72792q);
            return;
        }
        if (3 == i10) {
            l0(strW, this.f72784i, map, this.f72792q);
            return;
        }
        if (1 == i10 && map == null) {
            map = new HashMap<>();
        }
        if (map == null) {
            i0(strW, this.f72784i, this.f72792q);
        } else if (n0(map)) {
            j0(strW, this.f72784i, map, this.f72792q);
        } else {
            k0(strW, this.f72784i, map, this.f72792q);
        }
    }

    public static void x(Runnable runnable) {
        if (Z == null) {
            Z = Executors.newFixedThreadPool(L);
        }
        Z.execute(runnable);
    }

    private void x0(int i10) throws Throwable {
        if (i10 <= 1) {
            w0();
            return;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            try {
                w0();
                return;
            } catch (IOException e10) {
                if (i11 == i10 - 1) {
                    throw e10;
                }
            }
        }
    }

    private void z0() throws Throwable {
        byte[] bArrN;
        if (this.f72781f == null) {
            this.f72792q.d(c.f72810x).g();
            return;
        }
        try {
            x0(this.B + 1);
            com.androidquery.auth.a aVar = this.f72791p;
            if (aVar != null && aVar.f(this, this.f72792q) && !this.F) {
                com.androidquery.util.a.j("reauth needed", this.f72792q.v());
                this.F = true;
                if (!this.f72791p.j(this)) {
                    this.f72792q.E(true);
                    return;
                }
                w0();
            }
            bArrN = this.f72792q.n();
        } catch (Exception e10) {
            com.androidquery.util.a.k(e10);
            this.f72792q.d(c.f72810x).D("network error");
            bArrN = null;
        }
        try {
            this.f72787l = Z0(this.f72781f, bArrN, this.f72792q);
        } catch (Exception e11) {
            com.androidquery.util.a.k(e11);
        }
        if (this.f72787l == null && bArrN != null) {
            this.f72792q.d(-103).D("transform error");
        }
        Q1 = this.f72792q.l();
        this.f72792q.g();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public K A0(String str, Object obj) {
        if (this.f72783h == null) {
            this.f72783h = new HashMap();
        }
        this.f72783h.put(str, obj);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public K B0(Map<String, ?> map) {
        this.f72783h = map;
        return this;
    }

    public void C(int i10, String str) {
        c cVar = this.f72792q;
        if (cVar != null) {
            cVar.d(i10).D(str);
            l();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public K D(boolean z10) {
        this.f72793r = z10;
        return this;
    }

    protected T E(String str, File file, c cVar) {
        byte[] bArrC0;
        try {
            if (o0()) {
                cVar.j(file);
                bArrC0 = null;
            } else {
                bArrC0 = com.androidquery.util.a.c0(new FileInputStream(file));
            }
            return Z0(str, bArrC0, cVar);
        } catch (Exception e10) {
            com.androidquery.util.a.k(e10);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public K E0(int i10) {
        this.f72788m = i10;
        return this;
    }

    public K F0(Dialog dialog) {
        return H0(dialog);
    }

    protected void G(String str, T t10, File file, byte[] bArr) {
        if (file == null || bArr == null) {
            return;
        }
        com.androidquery.util.a.Y(file, bArr, 0L);
    }

    public K G0(View view) {
        return H0(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public K H0(Object obj) {
        if (obj != null) {
            this.f72780e = new WeakReference<>(obj);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public K I0(String str, int i10) {
        this.C = new HttpHost(str, i10);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public K J0(boolean z10) {
        this.f72795t = z10;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public K K0(int i10) {
        this.B = i10;
        return this;
    }

    protected File L() {
        return com.androidquery.util.a.r(this.f72789n, M());
    }

    public String O() {
        return this.f72779d;
    }

    public String R() {
        return this.f72798w;
    }

    public Object T() {
        Object obj = this.f72778c;
        if (obj != null) {
            return obj;
        }
        Reference<Object> reference = this.f72777b;
        if (reference == null) {
            return null;
        }
        return reference.get();
    }

    protected void U0(boolean z10) {
        WeakReference<Object> weakReference = this.f72780e;
        Object obj = weakReference == null ? null : weakReference.get();
        if (obj != null) {
            if (com.androidquery.util.a.F()) {
                com.androidquery.util.c.R(obj, this.f72781f, z10);
            } else {
                com.androidquery.util.a.L(new RunnableC0730a(obj, z10));
            }
        }
    }

    protected void V0(String str, T t10, c cVar) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public K W0(File file) {
        this.f72790o = file;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public K X0(int i10) {
        this.f72796u = i10;
        return this;
    }

    public T Y() {
        return this.f72787l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.io.File] */
    /* JADX WARN: Type inference failed for: r9v12, types: [T, java.io.Closeable, java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r9v13, types: [T, org.xmlpull.v1.XmlPullParser] */
    protected T Z0(String str, byte[] bArr, c cVar) {
        Exception exc;
        String str2;
        if (this.f72776a != null) {
            ?? r02 = (T) cVar.r();
            if (bArr != 0) {
                if (this.f72776a.equals(Bitmap.class)) {
                    return (T) BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
                }
                if (this.f72776a.equals(JSONObject.class)) {
                    try {
                        str2 = new String(bArr, this.f72798w);
                    } catch (Exception e10) {
                        exc = e10;
                        str2 = null;
                    }
                    try {
                        return (T) ((JSONObject) new JSONTokener(str2).nextValue());
                    } catch (Exception e11) {
                        exc = e11;
                        com.androidquery.util.a.k(exc);
                        com.androidquery.util.a.i(str2);
                        return null;
                    }
                }
                if (this.f72776a.equals(JSONArray.class)) {
                    try {
                        return (T) ((JSONArray) new JSONTokener(new String(bArr, this.f72798w)).nextValue());
                    } catch (Exception e12) {
                        com.androidquery.util.a.k(e12);
                    }
                } else if (this.f72776a.equals(String.class)) {
                    if (cVar.z() == 1) {
                        com.androidquery.util.a.i("network");
                        return (T) r(bArr, this.f72798w, cVar);
                    }
                    com.androidquery.util.a.i("file");
                    try {
                        return (T) new String(bArr, this.f72798w);
                    } catch (Exception e13) {
                        com.androidquery.util.a.k(e13);
                    }
                } else {
                    if (this.f72776a.equals(byte[].class)) {
                        return bArr;
                    }
                    f fVar = this.f72786k;
                    if (fVar != null) {
                        return (T) fVar.a(str, this.f72776a, this.f72798w, bArr, cVar);
                    }
                    f fVar2 = X;
                    if (fVar2 != null) {
                        return (T) fVar2.a(str, this.f72776a, this.f72798w, bArr, cVar);
                    }
                }
            } else if (r02 != 0) {
                if (this.f72776a.equals(File.class)) {
                    return r02;
                }
                if (this.f72776a.equals(com.androidquery.util.i.class)) {
                    try {
                        FileInputStream fileInputStream = new FileInputStream((File) r02);
                        T t10 = (T) new com.androidquery.util.i(fileInputStream);
                        cVar.c(fileInputStream);
                        return t10;
                    } catch (Exception e14) {
                        com.androidquery.util.a.R(e14);
                        return null;
                    }
                }
                if (this.f72776a.equals(XmlPullParser.class)) {
                    ?? r92 = (T) Xml.newPullParser();
                    try {
                        FileInputStream fileInputStream2 = new FileInputStream((File) r02);
                        r92.setInput(fileInputStream2, this.f72798w);
                        cVar.c(fileInputStream2);
                        return r92;
                    } catch (Exception e15) {
                        com.androidquery.util.a.R(e15);
                        return null;
                    }
                }
                if (this.f72776a.equals(InputStream.class)) {
                    try {
                        ?? r93 = (T) new FileInputStream((File) r02);
                        cVar.c(r93);
                        return r93;
                    } catch (Exception e16) {
                        com.androidquery.util.a.R(e16);
                    }
                }
            }
        }
        return null;
    }

    public void a() {
        this.G = true;
        HttpUriRequest httpUriRequest = this.f72801z;
        if (httpUriRequest == null || httpUriRequest.isAborted()) {
            return;
        }
        this.f72801z.abort();
    }

    public c a0() {
        return this.f72792q;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public K a1(f fVar) {
        this.f72786k = fVar;
        return this;
    }

    public Class<T> b0() {
        return this.f72776a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public K b1(Class<T> cls) {
        this.f72776a = cls;
        return this;
    }

    protected File c(File file, String str) {
        if (this.f72797v < 0) {
            return null;
        }
        File fileU = com.androidquery.util.a.u(file, str);
        if (fileU == null || this.f72797v == 0 || System.currentTimeMillis() - fileU.lastModified() <= this.f72797v) {
            return fileU;
        }
        return null;
    }

    public String c0() {
        return this.f72781f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public K c1(boolean z10) {
        this.A = z10;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public K d0(Object obj, String str) {
        this.f72778c = obj;
        this.f72779d = str;
        this.f72777b = null;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public K d1(String str) {
        this.f72781f = str;
        return this;
    }

    public void e(Activity activity) {
        if (activity.isFinishing()) {
            com.androidquery.util.a.e0("Warning", "Possible memory leak. Calling ajax with a terminated activity.");
        }
        if (this.f72776a == null) {
            com.androidquery.util.a.e0("Warning", "type() is not called with response type.");
        } else {
            this.f72799x = new WeakReference<>(activity);
            f(activity);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public K e0(String str, String str2) {
        if (this.f72784i == null) {
            this.f72784i = new HashMap();
        }
        this.f72784i.put(str, str2);
        return this;
    }

    public void f(Context context) {
        c cVar = this.f72792q;
        if (cVar == null) {
            c cVar2 = new c();
            this.f72792q = cVar2;
            cVar2.F(this.f72781f);
            cVar2.G(this.f72795t);
        } else if (cVar.o()) {
            this.f72792q.H();
            this.f72787l = null;
        }
        U0(true);
        com.androidquery.auth.a aVar = this.f72791p;
        if (aVar == null || aVar.e()) {
            g1(context);
        } else {
            com.androidquery.util.a.j("auth needed", this.f72781f);
            this.f72791p.d(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public K f1(Object obj, String str) {
        this.f72777b = new WeakReference(obj);
        this.f72779d = str;
        this.f72778c = null;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public K g(Activity activity, String str, String str2) {
        if (str.startsWith("g.")) {
            this.f72791p = new com.androidquery.auth.b(activity, str, str2);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public K h(com.androidquery.auth.a aVar) {
        this.f72791p = aVar;
        return this;
    }

    public void j() {
        if (com.androidquery.util.a.F()) {
            throw new IllegalStateException("Cannot block UI thread.");
        }
        if (this.D) {
            return;
        }
        try {
            synchronized (this) {
                this.E = true;
                wait(H + 5000);
            }
        } catch (Exception unused) {
        }
    }

    protected boolean k(Context context) {
        return this.f72793r && com.androidquery.util.a.u(com.androidquery.util.a.q(context, this.f72788m), this.f72781f) != null;
    }

    void l() {
        U0(false);
        this.D = true;
        if (!m0()) {
            V0(this.f72781f, this.f72787l, this.f72792q);
        } else if (this.f72779d != null) {
            com.androidquery.util.a.B(T(), this.f72779d, true, true, new Class[]{String.class, this.f72776a, c.class}, Y, this.f72781f, this.f72787l, this.f72792q);
        } else {
            try {
                m(this.f72781f, this.f72787l, this.f72792q);
            } catch (Exception e10) {
                com.androidquery.util.a.R(e10);
            }
        }
        F();
        if (!this.E) {
            this.f72792q.b();
        }
        e1();
        com.androidquery.util.a.l();
    }

    public void m(String str, T t10, c cVar) {
    }

    protected boolean o0() {
        return File.class.equals(this.f72776a) || XmlPullParser.class.equals(this.f72776a) || InputStream.class.equals(this.f72776a) || com.androidquery.util.i.class.equals(this.f72776a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public K p(String str, String str2) {
        if (this.f72785j == null) {
            this.f72785j = new HashMap();
        }
        this.f72785j.put(str, str2);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public K q0(boolean z10) {
        this.f72794s = z10;
        return this;
    }

    protected T r0(String str) {
        return null;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f72792q.o()) {
            d();
            return;
        }
        try {
            i();
        } catch (Throwable th) {
            com.androidquery.util.a.k(th);
            this.f72792q.d(c.f72810x).g();
        }
        if (this.f72792q.w()) {
            return;
        }
        if (this.A) {
            com.androidquery.util.a.L(this);
        } else {
            d();
        }
    }

    protected T s(String str) {
        return null;
    }

    protected void s0(String str, T t10) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public K u(String str) {
        this.f72798w = str;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public K u0(int i10) {
        this.f72800y = i10;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public K y0(String str) {
        this.f72782g = str;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public K z(long j10) {
        this.f72797v = j10;
        return this;
    }
}