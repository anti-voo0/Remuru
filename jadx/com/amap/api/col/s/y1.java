package com.amap.api.col.s;

import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.amap.api.col.s.b2;
import com.amap.api.col.s.l0;
import com.amap.api.col.s.q0;
import com.amap.api.col.s.v1;
import com.amap.api.services.core.AMapException;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.PushbackInputStream;
import java.lang.ref.SoftReference;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.net.UnknownHostException;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLKeyException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLProtocolException;
import javax.net.ssl.SSLSession;
import org.apache.http.conn.ConnectTimeoutException;

/* JADX INFO: compiled from: HttpUrlUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public final class y1 {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static SoftReference<SSLContext> f71567t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static SoftReference<z1> f71568u;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f71569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SSLContext f71570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Proxy f71571c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f71575g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private v1.a f71576h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private d f71577i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f71579k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f71580l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f71581m;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile boolean f71572d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f71573e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f71574f = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f71578j = "";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f71582n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f71583o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f71584p = "";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f71585q = "";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f71586r = "";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private f f71587s = new f();

    /* JADX INFO: compiled from: HttpUrlUtil.java */
    public static class a implements Cloneable, Comparable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f71588a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f71589b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f71590c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f71591d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f71592e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f71593f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f71594g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f71595h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public long f71596i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public volatile AtomicInteger f71597j = new AtomicInteger(1);

        public a(c cVar) {
            this.f71589b = cVar.f71602c;
            this.f71590c = cVar.f71604e;
            this.f71592e = cVar.f71603d;
            this.f71593f = cVar.f71612m;
            this.f71594g = cVar.f71613n;
            this.f71595h = cVar.f71601b.a();
            this.f71591d = cVar.f71600a;
            this.f71596i = cVar.f71605f;
            if (this.f71593f == 10) {
                this.f71588a = 0;
            }
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final a clone() {
            try {
                return (a) super.clone();
            } catch (CloneNotSupportedException unused) {
                return null;
            }
        }

        public final String b() {
            String str;
            String str2;
            String str3;
            String str4;
            try {
                String str5 = this.f71593f + "#";
                if (TextUtils.isEmpty(this.f71592e)) {
                    str = str5 + "-#";
                } else {
                    str = str5 + this.f71592e + "#";
                }
                String str6 = (str + this.f71595h + "#") + this.f71597j + "#";
                if (TextUtils.isEmpty(this.f71589b)) {
                    str2 = str6 + "-#";
                } else {
                    str2 = str6 + this.f71589b + "#";
                }
                if (this.f71593f == 1) {
                    str3 = str2 + this.f71591d + "#";
                } else {
                    str3 = str2 + "-#";
                }
                if (this.f71593f == 1) {
                    str4 = str3 + this.f71596i + "#";
                } else {
                    str4 = str3 + "-#";
                }
                return p0.f(l1.a(((str4 + this.f71590c + "#") + this.f71594g).getBytes(), "YXBtX25ldHdvcmtf".getBytes()));
            } catch (Exception unused) {
                return null;
            }
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            return this.f71588a - ((a) obj).f71588a;
        }
    }

    /* JADX INFO: compiled from: HttpUrlUtil.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public HttpURLConnection f71598a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f71599b = this.f71599b;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f71599b = this.f71599b;

        public b(HttpURLConnection httpURLConnection) {
            this.f71598a = httpURLConnection;
        }
    }

    /* JADX INFO: compiled from: HttpUrlUtil.java */
    public static class c implements Cloneable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f71600a = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public b2.b f71601b = b2.b.FIRST_NONDEGRADE;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f71602c = "";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f71603d = "";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f71604e = "";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f71605f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f71606g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public long f71607h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public long f71608i = 0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public long f71609j = 0;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public String f71610k = "-";

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public String f71611l = "-";

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f71612m = 0;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f71613n = 0;

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final c clone() {
            try {
                return (c) super.clone();
            } catch (CloneNotSupportedException unused) {
                return null;
            }
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("RequestInfo{csid='");
            sb2.append(this.f71600a);
            sb2.append("', degradeType=");
            sb2.append(this.f71601b);
            sb2.append(", serverIp='");
            sb2.append(this.f71602c);
            sb2.append("', path='");
            sb2.append(this.f71603d);
            sb2.append("', hostname='");
            sb2.append(this.f71604e);
            sb2.append("', totalTime=");
            sb2.append(this.f71605f);
            sb2.append(", DNSTime=");
            sb2.append(this.f71606g);
            sb2.append(", connectionTime=");
            sb2.append(this.f71607h);
            sb2.append(", writeTime=");
            sb2.append(this.f71608i);
            sb2.append(", readTime=");
            sb2.append(this.f71609j);
            sb2.append(", serverTime='");
            sb2.append(this.f71610k);
            sb2.append("', datasize='");
            sb2.append(this.f71611l);
            sb2.append("', errorcode=");
            sb2.append(this.f71612m);
            sb2.append(", errorcodeSub=");
            return androidx.collection.j0.a(sb2, this.f71613n, '}');
        }
    }

    /* JADX INFO: compiled from: HttpUrlUtil.java */
    private static class e implements HostnameVerifier {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f71616a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f71617b;

        private e() {
        }

        public final String a() {
            return this.f71617b;
        }

        public final void b(String str) {
            this.f71616a = str;
        }

        public final void c(String str) {
            this.f71617b = str;
        }

        @Override // javax.net.ssl.HostnameVerifier
        public final boolean verify(String str, SSLSession sSLSession) {
            HostnameVerifier defaultHostnameVerifier = HttpsURLConnection.getDefaultHostnameVerifier();
            return !TextUtils.isEmpty(this.f71616a) ? this.f71616a.equals(str) : !TextUtils.isEmpty(this.f71617b) ? defaultHostnameVerifier.verify(this.f71617b, sSLSession) : defaultHostnameVerifier.verify(str, sSLSession);
        }

        /* synthetic */ e(byte b10) {
            this();
        }
    }

    /* JADX INFO: compiled from: HttpUrlUtil.java */
    class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f71618a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f71619b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        c f71620c = new c();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        a f71621d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        c f71622e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        String f71623f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        URL f71624g;

        f() {
        }

        public final void a() {
            this.f71620c.f71607h = SystemClock.elapsedRealtime() - this.f71619b;
        }

        public final void b(int i10) {
            "----errorcode-----".concat(String.valueOf(i10));
            try {
                this.f71620c.f71605f = SystemClock.elapsedRealtime() - this.f71618a;
                c cVar = this.f71620c;
                cVar.f71612m = i10;
                if (cVar.f71601b.e()) {
                    l0.o(false, this.f71620c.f71604e);
                }
                boolean zJ = y1.this.j(this.f71620c.f71604e);
                if (zJ) {
                    if (y1.this.f71583o && !TextUtils.isEmpty(y1.this.f71581m) && this.f71620c.f71601b.b()) {
                        l0.D();
                    }
                    if (this.f71620c.f71601b.c()) {
                        l0.o(this.f71620c.f71601b.c(), this.f71620c.f71604e);
                    }
                    l0.F(this.f71622e);
                    l0.n(false, this.f71621d);
                    l0.x(this.f71620c);
                }
                l0.m(this.f71624g.toString(), this.f71620c.f71601b.c(), true, zJ);
                this.f71620c.toString();
            } catch (Throwable unused) {
            }
        }

        public final void c(b2 b2Var, URL url) {
            this.f71624g = url;
            this.f71620c.f71603d = url.getPath();
            this.f71620c.f71604e = url.getHost();
            if (!TextUtils.isEmpty(y1.this.f71581m) && b2Var.y().b()) {
                c cVar = this.f71620c;
                cVar.f71602c = cVar.f71604e.replace("[", "").replace("]", "");
                this.f71620c.f71604e = y1.this.f71581m;
            }
            if (b2Var.y().b()) {
                b2Var.m(this.f71620c.f71604e);
            }
            if (b2Var.y().d()) {
                this.f71623f = b2Var.B();
            }
        }

        public final void d(c2 c2Var) {
            c cVarClone;
            try {
                this.f71620c.f71605f = SystemClock.elapsedRealtime() - this.f71618a;
                if (c2Var != null) {
                    c2Var.f70966f = this.f71620c.f71601b.c();
                }
                if (this.f71620c.f71601b.b()) {
                    c cVar = this.f71620c;
                    if (cVar.f71605f > 10000) {
                        l0.o(false, cVar.f71604e);
                    }
                }
                if (this.f71620c.f71601b.d()) {
                    l0.o(false, this.f71623f);
                }
                boolean zJ = y1.this.j(this.f71620c.f71604e);
                if (zJ) {
                    l0.F(this.f71620c);
                    l0.n(true, this.f71621d);
                    c cVar2 = this.f71620c;
                    if (cVar2.f71605f > l0.f71222r && (cVarClone = cVar2.clone()) != null) {
                        cVarClone.f71612m = 1;
                        l0.x(cVarClone);
                        cVarClone.toString();
                    }
                }
                l0.m(this.f71624g.toString(), this.f71620c.f71601b.c(), false, zJ);
                this.f71620c.toString();
            } catch (Throwable unused) {
            }
        }

        public final void e() {
            c cVarClone = this.f71620c.clone();
            if (this.f71620c.f71605f > l0.f71222r) {
                cVarClone.f71612m = 1;
            }
            l0.j(cVarClone);
        }

        public final void f(int i10) {
            this.f71620c.f71613n = i10;
        }
    }

    y1() {
        l0.G();
        try {
            this.f71575g = UUID.randomUUID().toString().replaceAll("-", "").toLowerCase();
        } catch (Throwable th) {
            f1.e(th, "ht", "ic");
        }
    }

    private static int a(Exception exc) {
        if (exc instanceof SSLHandshakeException) {
            return 4101;
        }
        if (exc instanceof SSLKeyException) {
            return 4102;
        }
        if (exc instanceof SSLProtocolException) {
            return 4103;
        }
        if (exc instanceof SSLPeerUnverifiedException) {
            return 4104;
        }
        if (exc instanceof ConnectException) {
            return 6101;
        }
        if (exc instanceof SocketException) {
            return 6102;
        }
        return exc instanceof ConnectTimeoutException ? AMapException.B3 : exc instanceof SocketTimeoutException ? 2102 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0122 A[Catch: all -> 0x018f, TryCatch #2 {all -> 0x018f, blocks: (B:29:0x00ad, B:32:0x00c5, B:34:0x00c8, B:36:0x00cc, B:38:0x00d2, B:42:0x00db, B:45:0x00e7, B:47:0x00ea, B:49:0x00f0, B:59:0x011c, B:61:0x0122, B:63:0x012c, B:65:0x013d, B:67:0x0165, B:69:0x0186, B:70:0x0189, B:50:0x0106, B:52:0x010a, B:54:0x010d, B:56:0x0113, B:57:0x0118), top: B:126:0x00ad }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private b b(b2 b2Var, boolean z10) throws bh, IOException {
        z1 z1VarL;
        SoftReference<SSLContext> softReference;
        HttpURLConnection httpURLConnection;
        String hostAddress;
        f fVar = this.f71587s;
        b2.b bVarY = b2Var.y();
        c cVar = fVar.f71620c;
        cVar.f71600a = y1.this.f71575g;
        cVar.f71601b = bVarY;
        fVar.f71618a = SystemClock.elapsedRealtime();
        Map<String, String> mapO = b2Var.o();
        if (mapO == null) {
            mapO = new HashMap<>();
        }
        e eVarA = this.f71577i.a(this.f71581m);
        int i10 = v1.f71498a;
        String string = this.f71580l;
        String str = i10 != 1 ? "" : v1.f71499b;
        if (!TextUtils.isEmpty(str)) {
            b2Var.A();
            Uri uri = Uri.parse(string);
            String host = uri.getHost();
            string = uri.buildUpon().encodedAuthority(str).build().toString();
            mapO.put("targetHost", host);
            this.f71586r = host;
            if (this.f71569a) {
                eVarA.b(str);
            }
        }
        this.f71580l = string;
        URL url = new URL(this.f71580l);
        this.f71587s.c(b2Var, url);
        if (p(url.getHost()) && b2Var.j()) {
            b2.b bVarY2 = b2Var.y();
            String str2 = this.f71587s.f71620c.f71604e;
            if (j(str2) && ((bVarY2.b() && l0.f71224t) || (bVarY2.c() && l0.K(str2)))) {
                try {
                    this.f71587s.f71619b = SystemClock.elapsedRealtime();
                    InetAddress[] allByName = InetAddress.getAllByName(this.f71587s.f71620c.f71604e);
                    if (allByName == null || allByName.length <= 0 || allByName[0] == null) {
                        hostAddress = "";
                    } else {
                        boolean z11 = l0.p() && l0.B();
                        "---canUseIpv6---".concat(String.valueOf(z11));
                        if (z11) {
                            for (int i11 = 0; i11 < allByName.length; i11++) {
                                if (allByName[i11] instanceof Inet6Address) {
                                    hostAddress = "[" + allByName[i11].getHostAddress() + "]";
                                    break;
                                }
                            }
                            hostAddress = "";
                            if (TextUtils.isEmpty(hostAddress)) {
                                InetAddress inetAddress = allByName[0];
                                hostAddress = inetAddress.getHostAddress();
                                if (inetAddress instanceof Inet6Address) {
                                    hostAddress = "[" + hostAddress + "]";
                                }
                            }
                        } else {
                            for (InetAddress inetAddress2 : allByName) {
                                if (inetAddress2 instanceof Inet4Address) {
                                    hostAddress = inetAddress2.getHostAddress();
                                    break;
                                }
                            }
                            hostAddress = "";
                            if (TextUtils.isEmpty(hostAddress)) {
                            }
                        }
                    }
                    f fVar2 = this.f71587s;
                    "---onDNSEnd---ip=".concat(String.valueOf(hostAddress));
                    fVar2.f71620c.f71602c = hostAddress.replace("[", "").replace("]", "");
                    fVar2.f71620c.f71606g = SystemClock.elapsedRealtime() - fVar2.f71619b;
                    if (!TextUtils.isEmpty(hostAddress)) {
                        Uri uri2 = Uri.parse(this.f71580l);
                        String host2 = uri2.getHost();
                        Uri uriBuild = uri2.buildUpon().encodedAuthority(hostAddress).build();
                        this.f71581m = host2;
                        mapO.put("host", host2);
                        if (this.f71569a) {
                            eVarA.c(host2);
                        }
                        this.f71580l = uriBuild.toString();
                    }
                } catch (Throwable unused) {
                }
            }
        }
        if (this.f71569a) {
            this.f71580l = q0.b(this.f71580l);
        }
        Objects.toString(b2Var.y());
        URL url2 = new URL(this.f71580l);
        v1.a aVar = this.f71576h;
        URLConnection uRLConnectionA = aVar != null ? aVar.a() : null;
        if (uRLConnectionA == null) {
            Proxy proxy = this.f71571c;
            uRLConnectionA = proxy != null ? url2.openConnection(proxy) : url2.openConnection();
        }
        if (this.f71569a) {
            try {
                SoftReference<SSLContext> softReference2 = f71567t;
                if (softReference2 == null || softReference2.get() == null) {
                    f71567t = new SoftReference<>(SSLContext.getInstance("TLS"));
                }
                softReference = f71567t;
            } catch (Throwable unused2) {
            }
            SSLContext sSLContext = softReference != null ? softReference.get() : null;
            if (sSLContext == null) {
                try {
                    sSLContext = SSLContext.getInstance("TLS");
                } catch (Throwable th) {
                    f1.e(th, "ht", "ne");
                }
            }
            sSLContext.init(null, null, null);
            this.f71570b = sSLContext;
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) uRLConnectionA;
            if (!l0.g.f71259a || (z1VarL = l()) == null) {
                httpsURLConnection.setSSLSocketFactory(this.f71570b.getSocketFactory());
            } else {
                httpsURLConnection.setSSLSocketFactory(z1VarL);
                z1VarL.b();
            }
            httpsURLConnection.setHostnameVerifier(eVarA);
            httpURLConnection = httpsURLConnection;
        } else {
            httpURLConnection = (HttpURLConnection) uRLConnectionA;
        }
        if (Build.VERSION.SDK != null) {
            httpURLConnection.setRequestProperty("Connection", "close");
        }
        int iZ = (int) (((long) b2Var.z()) - (this.f71587s.f71620c.f71606g / 1000));
        h(mapO, httpURLConnection);
        httpURLConnection.setConnectTimeout(iZ);
        httpURLConnection.setReadTimeout(iZ);
        if (z10) {
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setDoOutput(true);
        } else {
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.setDoInput(true);
        }
        return new b(httpURLConnection);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01e0 A[Catch: all -> 0x0035, IOException -> 0x003c, SocketTimeoutException -> 0x0042, ConnectTimeoutException -> 0x0048, TRY_ENTER, TryCatch #22 {SocketTimeoutException -> 0x0042, ConnectTimeoutException -> 0x0048, IOException -> 0x003c, all -> 0x0035, blocks: (B:3:0x0009, B:5:0x001d, B:7:0x0027, B:9:0x002d, B:18:0x004e, B:51:0x00c0, B:134:0x01e0, B:135:0x022b), top: B:193:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0230 A[Catch: all -> 0x0253, TryCatch #29 {all -> 0x0253, blocks: (B:136:0x022c, B:138:0x0230, B:140:0x0243, B:142:0x024f, B:145:0x0256, B:146:0x0257), top: B:192:0x022c }] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0257 A[Catch: all -> 0x0253, TRY_LEAVE, TryCatch #29 {all -> 0x0253, blocks: (B:136:0x022c, B:138:0x0230, B:140:0x0243, B:142:0x024f, B:145:0x0256, B:146:0x0257), top: B:192:0x022c }] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x025f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0269 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0273 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x027d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:210:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00bb A[PHI: r4
      0x00bb: PHI (r4v10 java.lang.String) = (r4v0 java.lang.String), (r4v25 java.lang.String), (r4v25 java.lang.String) binds: [B:4:0x001b, B:173:0x00bb, B:20:0x005e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c0 A[Catch: all -> 0x0035, IOException -> 0x003c, SocketTimeoutException -> 0x0042, ConnectTimeoutException -> 0x0048, TRY_ENTER, TRY_LEAVE, TryCatch #22 {SocketTimeoutException -> 0x0042, ConnectTimeoutException -> 0x0048, IOException -> 0x003c, all -> 0x0035, blocks: (B:3:0x0009, B:5:0x001d, B:7:0x0027, B:9:0x002d, B:18:0x004e, B:51:0x00c0, B:134:0x01e0, B:135:0x022b), top: B:193:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0106  */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.io.InputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private c2 c(b bVar) throws Throwable {
        Throwable th;
        ?? r62;
        InputStream inputStream;
        PushbackInputStream pushbackInputStream;
        Object obj;
        boolean zK;
        ByteArrayOutputStream byteArrayOutputStream;
        InputStream inputStream2;
        InputStream inputStream3;
        byte[] bArr;
        f fVar;
        char c10;
        String str = "";
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        gZIPInputStream = null;
        gZIPInputStream = null;
        gZIPInputStream = null;
        gZIPInputStream = null;
        gZIPInputStream = null;
        gZIPInputStream = null;
        gZIPInputStream = null;
        InputStream gZIPInputStream = null;
        byteArrayOutputStream2 = null;
        byteArrayOutputStream2 = null;
        try {
            try {
                x1.b();
                HttpURLConnection httpURLConnection = bVar.f71598a;
                Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                int responseCode = httpURLConnection.getResponseCode();
                if (headerFields == null) {
                    zK = false;
                    if (responseCode == 200) {
                        bh bhVar = new bh("网络异常原因：" + httpURLConnection.getResponseMessage() + " 网络异常状态码：" + responseCode + "  " + str + " " + this.f71575g, str, this.f71575g);
                        bhVar.b(httpURLConnection.getResponseMessage());
                        bhVar.c(headerFields);
                        f fVar2 = this.f71587s;
                        fVar2.f71620c.f71613n = responseCode;
                        fVar2.b(10);
                        bhVar.j();
                        throw bhVar;
                    }
                    ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                    try {
                        this.f71587s.f71619b = SystemClock.elapsedRealtime();
                        inputStream = httpURLConnection.getInputStream();
                        try {
                            pushbackInputStream = new PushbackInputStream(inputStream, 2);
                            try {
                                bArr = new byte[2];
                                pushbackInputStream.read(bArr);
                                pushbackInputStream.unread(bArr);
                            } catch (SocketTimeoutException e10) {
                                e = e10;
                                byteArrayOutputStream = byteArrayOutputStream3;
                            } catch (ConnectTimeoutException e11) {
                                e = e11;
                                byteArrayOutputStream = byteArrayOutputStream3;
                            } catch (IOException e12) {
                                e = e12;
                                byteArrayOutputStream = byteArrayOutputStream3;
                            } catch (Throwable th2) {
                                th = th2;
                                byteArrayOutputStream = byteArrayOutputStream3;
                            }
                        } catch (SocketTimeoutException e13) {
                            e = e13;
                            byteArrayOutputStream = byteArrayOutputStream3;
                        } catch (ConnectTimeoutException e14) {
                            e = e14;
                            byteArrayOutputStream = byteArrayOutputStream3;
                        } catch (IOException e15) {
                            e = e15;
                            byteArrayOutputStream = byteArrayOutputStream3;
                            inputStream3 = null;
                            pushbackInputStream = null;
                        } catch (Throwable th3) {
                            byteArrayOutputStream = byteArrayOutputStream3;
                            th = th3;
                            inputStream2 = null;
                            pushbackInputStream = null;
                        }
                    } catch (SocketTimeoutException e16) {
                        e = e16;
                        byteArrayOutputStream = byteArrayOutputStream3;
                    } catch (ConnectTimeoutException e17) {
                        e = e17;
                        byteArrayOutputStream = byteArrayOutputStream3;
                    } catch (IOException e18) {
                        e = e18;
                        byteArrayOutputStream = byteArrayOutputStream3;
                        inputStream3 = null;
                        inputStream = null;
                        pushbackInputStream = null;
                    } catch (Throwable th4) {
                        byteArrayOutputStream = byteArrayOutputStream3;
                        th = th4;
                        inputStream2 = null;
                        inputStream = null;
                        pushbackInputStream = null;
                    }
                    if (bArr[0] == 31) {
                        try {
                            gZIPInputStream = bArr[1] == -117 ? new GZIPInputStream(pushbackInputStream) : pushbackInputStream;
                            byte[] bArr2 = new byte[1024];
                            while (true) {
                                int i10 = gZIPInputStream.read(bArr2);
                                if (i10 == -1) {
                                    break;
                                }
                                byteArrayOutputStream3.write(bArr2, 0, i10);
                                throw e;
                            }
                            fVar = this.f71587s;
                            byteArrayOutputStream = byteArrayOutputStream3;
                        } catch (SocketTimeoutException e19) {
                            throw e19;
                        } catch (ConnectTimeoutException e20) {
                            throw e20;
                        } catch (IOException e21) {
                            e = e21;
                            obj = gZIPInputStream;
                            byteArrayOutputStream2 = byteArrayOutputStream3;
                            try {
                                if (e instanceof InterruptedIOException) {
                                    throw e;
                                }
                                bh bhVar2 = new bh("IO 操作异常 - IOException", str, this.f71575g);
                                if (TextUtils.isEmpty(e.getMessage()) || !e.getMessage().equals("thread interrupted")) {
                                    throw bhVar2;
                                }
                                bhVar2.l();
                                throw bhVar2;
                            } catch (Throwable th5) {
                                th = th5;
                                th = th;
                                r62 = obj;
                                if (byteArrayOutputStream2 != null) {
                                }
                                if (inputStream != null) {
                                }
                                if (pushbackInputStream != null) {
                                }
                                if (r62 != 0) {
                                }
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            r62 = gZIPInputStream;
                            byteArrayOutputStream2 = byteArrayOutputStream3;
                        }
                        try {
                            fVar.f71620c.f71609j = SystemClock.elapsedRealtime() - fVar.f71619b;
                            i1.k();
                            c2 c2Var = new c2();
                            c2Var.f70961a = byteArrayOutputStream.toByteArray();
                            c2Var.f70962b = headerFields;
                            c2Var.f70963c = this.f71575g;
                            c2Var.f70964d = str;
                            c2Var.f70965e = zK;
                            x1.i(httpURLConnection.getURL(), c2Var);
                            f fVar3 = this.f71587s;
                            long length = c2Var.f70961a.length;
                            fVar3.f71620c.f71611l = new DecimalFormat("0.00").format(length / 1024.0f);
                            try {
                                byteArrayOutputStream.close();
                            } catch (Throwable th7) {
                                f1.e(th7, "ht", "par");
                            }
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (Throwable th8) {
                                    f1.e(th8, "ht", "par");
                                }
                            }
                            try {
                                pushbackInputStream.close();
                            } catch (Throwable th9) {
                                f1.e(th9, "ht", "par");
                            }
                            try {
                                gZIPInputStream.close();
                            } catch (Throwable th10) {
                                f1.e(th10, "ht", "par");
                            }
                            return c2Var;
                        } catch (SocketTimeoutException e22) {
                            e = e22;
                        } catch (ConnectTimeoutException e23) {
                            e = e23;
                            throw e;
                        } catch (IOException e24) {
                            e = e24;
                            inputStream3 = gZIPInputStream;
                            byteArrayOutputStream2 = byteArrayOutputStream;
                            obj = inputStream3;
                            if (e instanceof InterruptedIOException) {
                            }
                        } catch (Throwable th11) {
                            th = th11;
                            th = th;
                            inputStream2 = gZIPInputStream;
                            byteArrayOutputStream2 = byteArrayOutputStream;
                            r62 = inputStream2;
                            if (byteArrayOutputStream2 != null) {
                            }
                            if (inputStream != null) {
                            }
                            if (pushbackInputStream != null) {
                            }
                            if (r62 != 0) {
                            }
                        }
                    }
                } else {
                    List<String> list = headerFields.get("gsid");
                    if (list != null && list.size() > 0) {
                        str = list.get(0);
                    }
                    this.f71587s.f71620c.f71610k = n(headerFields);
                    try {
                        if (!TextUtils.isEmpty(this.f71578j)) {
                            if (!this.f71582n) {
                                zK = k(headerFields, true);
                                c10 = 2;
                            } else if (headerFields.containsKey("sc")) {
                                zK = k(headerFields, false);
                                c10 = 1;
                            } else {
                                l0.y(this.f71578j);
                                zK = false;
                                c10 = 0;
                            }
                            try {
                                if (zK) {
                                    if (this.f71578j.equals("loc")) {
                                        String host = this.f71586r;
                                        if (TextUtils.isEmpty(host)) {
                                            host = httpURLConnection.getURL().getHost();
                                        }
                                        l0.l(this.f71578j, c10 == 2, host, host, this.f71581m);
                                    } else {
                                        l0.A(this.f71578j, c10 == 2);
                                    }
                                } else if (c10 == 1) {
                                    x1.j(false, this.f71578j);
                                }
                            } catch (Throwable unused) {
                            }
                        }
                    } catch (Throwable unused2) {
                    }
                    if (responseCode == 200) {
                    }
                }
            } catch (Throwable th12) {
                th = th12;
                obj = "";
                th = th;
                r62 = obj;
                if (byteArrayOutputStream2 != null) {
                }
                if (inputStream != null) {
                }
                if (pushbackInputStream != null) {
                }
                if (r62 != 0) {
                }
            }
        } catch (SocketTimeoutException e25) {
            throw e25;
        } catch (ConnectTimeoutException e26) {
            throw e26;
        } catch (IOException e27) {
            e = e27;
            obj = null;
            inputStream = null;
            pushbackInputStream = null;
        } catch (Throwable th13) {
            th = th13;
            r62 = 0;
            inputStream = null;
            pushbackInputStream = null;
        }
        if (byteArrayOutputStream2 != null) {
            try {
                byteArrayOutputStream2.close();
            } catch (Throwable th14) {
                f1.e(th14, "ht", "par");
            }
        }
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (Throwable th15) {
                f1.e(th15, "ht", "par");
            }
        }
        if (pushbackInputStream != null) {
            try {
                pushbackInputStream.close();
            } catch (Throwable th16) {
                f1.e(th16, "ht", "par");
            }
        }
        if (r62 != 0) {
            throw th;
        }
        try {
            r62.close();
            throw th;
        } catch (Throwable th17) {
            f1.e(th17, "ht", "par");
            throw th;
        }
    }

    static String f(Map<String, String> map) {
        if (map == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (value == null) {
                value = "";
            }
            if (sb2.length() > 0) {
                sb2.append("&");
            }
            sb2.append(URLEncoder.encode(key));
            sb2.append("=");
            sb2.append(URLEncoder.encode(value));
        }
        return sb2.toString();
    }

    public static void g() {
    }

    private void h(Map<String, String> map, HttpURLConnection httpURLConnection) {
        String str;
        c cVarL;
        if (map != null) {
            try {
                for (String str2 : map.keySet()) {
                    httpURLConnection.addRequestProperty(str2, map.get(str2));
                }
            } catch (Throwable th) {
                f1.e(th, "ht", "adh");
                return;
            }
        }
        if (!this.f71580l.contains("/v3/iasdkauth") && !TextUtils.isEmpty(this.f71578j) && l0.q(this.f71578j)) {
            this.f71582n = true;
            httpURLConnection.addRequestProperty("lct", String.valueOf(l0.C(this.f71578j)));
        }
        httpURLConnection.addRequestProperty("csid", this.f71575g);
        if (j(this.f71587s.f71620c.f71604e)) {
            f fVar = this.f71587s;
            if (TextUtils.isEmpty(fVar.f71620c.f71602c)) {
                str = "";
            } else {
                String strF = p0.f(l1.a(fVar.f71620c.f71602c.getBytes(), "YXBtX25ldHdvcmtf".getBytes()));
                String str3 = fVar.f71620c.f71602c;
                str = strF;
            }
            if (!TextUtils.isEmpty(str)) {
                httpURLConnection.addRequestProperty("sip", str);
            }
            if (l0.f71229y && (cVarL = l0.L()) != null) {
                String str4 = TextUtils.isEmpty(cVarL.f71602c) ? "-#" : cVarL.f71602c + "#";
                httpURLConnection.addRequestProperty("nls", p0.f(l1.a((((((TextUtils.isEmpty(cVarL.f71603d) ? str4 + "-#" : str4 + cVarL.f71603d + "#") + cVarL.f71601b.a() + "#") + cVarL.f71607h + "#") + cVarL.f71609j + "#") + cVarL.f71605f).getBytes(), "YXBtX25ldHdvcmtf".getBytes())));
                this.f71587s.f71622e = cVarL;
            }
            a aVarJ = l0.J();
            if (aVarJ != null) {
                httpURLConnection.addRequestProperty("nlf", aVarJ.b());
                this.f71587s.f71621d = aVarJ;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean j(String str) {
        if (this.f71579k) {
            return true;
        }
        return (!TextUtils.isEmpty(this.f71581m) && (this.f71581m.contains("rest") || this.f71581m.contains("apilocate"))) || p(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0038, code lost:
    
        if ("1".equals(r1[1]) != false) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean k(Map<String, List<String>> map, boolean z10) {
        List<String> list;
        try {
            List<String> list2 = map.get("sc");
            if (list2 != null && list2.size() > 0) {
                String str = list2.get(0);
                if (!TextUtils.isEmpty(str)) {
                    if (str.contains("#")) {
                        String[] strArrSplit = str.split("#");
                        if (strArrSplit.length > 1) {
                        }
                    }
                    if (!z10) {
                        return true;
                    }
                    if (!map.containsKey("lct") || (list = map.get("lct")) == null || list.size() <= 0) {
                        return false;
                    }
                    String str2 = list.get(0);
                    if (TextUtils.isEmpty(str2)) {
                        return false;
                    }
                    return l0.r(this.f71578j, Long.valueOf(str2).longValue());
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    private z1 l() {
        try {
            SoftReference<z1> softReference = f71568u;
            if (softReference == null || softReference.get() == null) {
                f71568u = new SoftReference<>(new z1(l0.f71211g, this.f71570b));
            }
            z1 z1Var = f71567t != null ? f71568u.get() : null;
            return z1Var == null ? new z1(l0.f71211g, this.f71570b) : z1Var;
        } catch (Throwable th) {
            i1.o(th, "ht", "gsf");
            return null;
        }
    }

    private static String n(Map<String, List<String>> map) {
        try {
            List<String> list = map.get("sc");
            if (list == null || list.size() <= 0) {
                return "";
            }
            String str = list.get(0);
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            if (!str.contains("#")) {
                return str;
            }
            String[] strArrSplit = str.split("#");
            return strArrSplit.length > 1 ? strArrSplit[0] : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    private static boolean p(String str) {
        return str.contains("rest") || str.contains("apilocate");
    }

    private void q(b2 b2Var) throws bh {
        this.f71577i = new d((byte) 0);
        this.f71583o = b2Var.C();
        this.f71571c = b2Var.f70918c;
        this.f71576h = b2Var.f70919d;
        this.f71579k = b2Var.v();
        this.f71578j = b2Var.D();
        this.f71569a = q0.a.f71389a.h(b2Var.x());
        String strT = b2Var.y().b() ? b2Var.t() : b2Var.s();
        this.f71580l = strT;
        this.f71580l = x1.a(strT, this.f71578j);
        this.f71581m = b2Var.r();
        if ("loc".equals(this.f71578j)) {
            String strS = b2Var.s();
            String strT2 = b2Var.t();
            if (!TextUtils.isEmpty(strS)) {
                try {
                    this.f71585q = new URL(strS).getHost();
                } catch (Exception unused) {
                }
            }
            if (TextUtils.isEmpty(strT2)) {
                return;
            }
            try {
                if (TextUtils.isEmpty(this.f71581m)) {
                    this.f71584p = new URL(strT2).getHost();
                } else {
                    this.f71584p = this.f71581m;
                }
            } catch (Exception unused2) {
            }
        }
    }

    final c2 d(b2 b2Var) throws bh {
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            q(b2Var);
                                            String string = this.f71580l;
                                            Map<String, String> mapN = b2Var.n();
                                            if (!TextUtils.isEmpty(string)) {
                                                String strF = f(mapN);
                                                StringBuffer stringBuffer = new StringBuffer();
                                                stringBuffer.append(string);
                                                if (strF != null) {
                                                    stringBuffer.append("?");
                                                    stringBuffer.append(strF);
                                                }
                                                string = stringBuffer.toString();
                                            }
                                            this.f71580l = string;
                                            c2 c2VarO = x1.o(string, this.f71578j);
                                            if (c2VarO != null) {
                                                this.f71587s.e();
                                                return c2VarO;
                                            }
                                            b bVarB = b(b2Var, false);
                                            httpURLConnection = bVarB.f71598a;
                                            this.f71587s.f71619b = SystemClock.elapsedRealtime();
                                            httpURLConnection.connect();
                                            this.f71587s.a();
                                            c2 c2VarC = c(bVarB);
                                            this.f71587s.d(c2VarC);
                                            try {
                                                httpURLConnection.disconnect();
                                            } catch (Throwable th) {
                                                f1.e(th, "ht", "mgr");
                                            }
                                            this.f71587s.e();
                                            return c2VarC;
                                        } catch (InterruptedIOException unused) {
                                            f fVar = this.f71587s;
                                            fVar.f71620c.f71613n = 7101;
                                            fVar.b(7);
                                            throw new bh("未知的错误");
                                        }
                                    } catch (ConnectException e10) {
                                        this.f71587s.f71620c.f71613n = a(e10);
                                        this.f71587s.b(6);
                                        throw new bh("http连接失败 - ConnectionException");
                                    }
                                } catch (bh e11) {
                                    if (!e11.k() && e11.i() != 10) {
                                        this.f71587s.b(e11.h());
                                    }
                                    throw e11;
                                }
                            } catch (ConnectTimeoutException e12) {
                                e12.printStackTrace();
                                this.f71587s.f71620c.f71613n = a(e12);
                                this.f71587s.b(2);
                                throw new bh("IO 操作异常 - IOException");
                            }
                        } catch (SocketTimeoutException e13) {
                            this.f71587s.f71620c.f71613n = a(e13);
                            this.f71587s.b(2);
                            throw new bh("socket 连接超时 - SocketTimeoutException");
                        }
                    } catch (MalformedURLException unused2) {
                        this.f71587s.b(8);
                        throw new bh("url异常 - MalformedURLException");
                    } catch (IOException unused3) {
                        this.f71587s.b(7);
                        throw new bh("IO 操作异常 - IOException");
                    }
                } catch (SSLException e14) {
                    e14.printStackTrace();
                    this.f71587s.f71620c.f71613n = a(e14);
                    this.f71587s.b(4);
                    throw new bh("IO 操作异常 - IOException");
                } catch (Throwable th2) {
                    th2.printStackTrace();
                    this.f71587s.b(9);
                    throw new bh("未知的错误");
                }
            } catch (SocketException e15) {
                this.f71587s.f71620c.f71613n = a(e15);
                this.f71587s.b(6);
                throw new bh("socket 连接异常 - SocketException");
            } catch (UnknownHostException unused4) {
                this.f71587s.b(9);
                throw new bh("未知主机 - UnKnowHostException");
            }
        } catch (Throwable th3) {
            if (httpURLConnection != null) {
                try {
                    httpURLConnection.disconnect();
                } catch (Throwable th4) {
                    f1.e(th4, "ht", "mgr");
                }
            }
            this.f71587s.e();
            throw th3;
        }
    }

    final c2 m(b2 b2Var) throws bh {
        HttpURLConnection httpURLConnection = null;
        DataOutputStream dataOutputStream = null;
        try {
            try {
                q(b2Var);
                c2 c2VarO = x1.o(this.f71580l, this.f71578j);
                if (c2VarO != null) {
                    this.f71587s.e();
                    return c2VarO;
                }
                b bVarB = b(b2Var, true);
                HttpURLConnection httpURLConnection2 = bVarB.f71598a;
                try {
                    this.f71587s.f71619b = SystemClock.elapsedRealtime();
                    httpURLConnection2.connect();
                    this.f71587s.a();
                    byte[] bArrP = b2Var.p();
                    if (bArrP == null || bArrP.length == 0) {
                        String strF = f(b2Var.n());
                        if (!TextUtils.isEmpty(strF)) {
                            bArrP = u0.p(strF);
                        }
                    }
                    if (bArrP != null && bArrP.length > 0) {
                        try {
                            this.f71587s.f71619b = SystemClock.elapsedRealtime();
                            DataOutputStream dataOutputStream2 = new DataOutputStream(httpURLConnection2.getOutputStream());
                            try {
                                dataOutputStream2.write(bArrP);
                                dataOutputStream2.close();
                                f fVar = this.f71587s;
                                fVar.f71620c.f71608i = SystemClock.elapsedRealtime() - fVar.f71619b;
                            } catch (Throwable th) {
                                th = th;
                                dataOutputStream = dataOutputStream2;
                                if (dataOutputStream != null) {
                                    dataOutputStream.close();
                                }
                                f fVar2 = this.f71587s;
                                fVar2.f71620c.f71608i = SystemClock.elapsedRealtime() - fVar2.f71619b;
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                    c2 c2VarC = c(bVarB);
                    this.f71587s.d(c2VarC);
                    try {
                        httpURLConnection2.disconnect();
                    } catch (Throwable th3) {
                        f1.e(th3, "ht", "mPt");
                    }
                    this.f71587s.e();
                    return c2VarC;
                } catch (bh e10) {
                    e = e10;
                } catch (SocketTimeoutException e11) {
                    e = e11;
                    e.printStackTrace();
                    this.f71587s.f71620c.f71613n = a(e);
                    this.f71587s.b(2);
                    throw new bh("socket 连接超时 - SocketTimeoutException");
                } catch (InterruptedIOException unused) {
                    f fVar3 = this.f71587s;
                    fVar3.f71620c.f71613n = 7101;
                    fVar3.b(7);
                    throw new bh("未知的错误");
                } catch (ConnectException e12) {
                    e = e12;
                    e.printStackTrace();
                    this.f71587s.f71620c.f71613n = a(e);
                    this.f71587s.b(6);
                    throw new bh("http连接失败 - ConnectionException");
                } catch (MalformedURLException e13) {
                    e = e13;
                    e.printStackTrace();
                    this.f71587s.b(8);
                    throw new bh("url异常 - MalformedURLException");
                } catch (SocketException e14) {
                    e = e14;
                    e.printStackTrace();
                    this.f71587s.f71620c.f71613n = a(e);
                    this.f71587s.b(6);
                    throw new bh("socket 连接异常 - SocketException");
                } catch (UnknownHostException e15) {
                    e = e15;
                    e.printStackTrace();
                    this.f71587s.b(5);
                    throw new bh("未知主机 - UnKnowHostException");
                } catch (SSLException e16) {
                    e = e16;
                    e.printStackTrace();
                    this.f71587s.f71620c.f71613n = a(e);
                    this.f71587s.b(4);
                    throw new bh("IO 操作异常 - IOException");
                } catch (ConnectTimeoutException e17) {
                    e = e17;
                    e.printStackTrace();
                    this.f71587s.f71620c.f71613n = a(e);
                    this.f71587s.b(2);
                    throw new bh("IO 操作异常 - IOException");
                } catch (IOException e18) {
                    e = e18;
                    e.printStackTrace();
                    this.f71587s.b(7);
                    throw new bh("IO 操作异常 - IOException");
                } catch (Throwable th4) {
                    th = th4;
                    f1.e(th, "ht", "mPt");
                    this.f71587s.b(9);
                    throw new bh("未知的错误");
                }
            } catch (Throwable th5) {
                if (0 != 0) {
                    try {
                        httpURLConnection.disconnect();
                    } catch (Throwable th6) {
                        f1.e(th6, "ht", "mPt");
                    }
                }
                this.f71587s.e();
                throw th5;
            }
        } catch (bh e19) {
            e = e19;
        } catch (ConnectException e20) {
            e = e20;
        } catch (MalformedURLException e21) {
            e = e21;
        } catch (SocketException e22) {
            e = e22;
        } catch (SocketTimeoutException e23) {
            e = e23;
        } catch (UnknownHostException e24) {
            e = e24;
        } catch (SSLException e25) {
            e = e25;
        } catch (ConnectTimeoutException e26) {
            e = e26;
        } catch (InterruptedIOException unused2) {
        } catch (IOException e27) {
            e = e27;
        } catch (Throwable th7) {
            th = th7;
        }
        if (!e.k() && e.i() != 10) {
            this.f71587s.b(e.i());
        }
        f1.e(e, "ht", "mPt");
        throw e;
    }

    /* JADX INFO: compiled from: HttpUrlUtil.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Vector<e> f71614a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile e f71615b;

        private d() {
            this.f71614a = new Vector<>();
            this.f71615b = new e((byte) 0);
        }

        public final e a(String str) {
            if (TextUtils.isEmpty(str)) {
                return this.f71615b;
            }
            byte b10 = 0;
            for (int i10 = 0; i10 < this.f71614a.size(); i10++) {
                e eVar = this.f71614a.get(i10);
                if (eVar != null && eVar.a().equals(str)) {
                    return eVar;
                }
            }
            e eVar2 = new e(b10);
            eVar2.c(str);
            this.f71614a.add(eVar2);
            return eVar2;
        }

        /* synthetic */ d(byte b10) {
            this();
        }
    }
}