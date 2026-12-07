package com.loc;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.compose.material3.ob;
import com.amap.api.services.core.AMapException;
import com.loc.bp;
import com.loc.bu;
import com.loc.n;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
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
/* JADX INFO: loaded from: classes5.dex */
public final class bs {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static SoftReference<SSLContext> f91714k;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static SoftReference<bt> f91715t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f91716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SSLContext f91717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Proxy f91718c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f91722g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private bp.a f91723h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private d f91724i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f91726l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f91727m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f91728n;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile boolean f91719d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f91720e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f91721f = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f91725j = "";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f91729o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f91730p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f91731q = "";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f91732r = "";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f91733s = "";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private f f91734u = new f();

    /* JADX INFO: compiled from: HttpUrlUtil.java */
    public static class a implements Cloneable, Comparable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f91735a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f91736b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f91737c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f91738d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f91739e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f91740f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f91741g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f91742h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public long f91743i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public volatile AtomicInteger f91744j = new AtomicInteger(1);

        public a(c cVar) {
            this.f91736b = cVar.f91749c;
            this.f91737c = cVar.f91751e;
            this.f91739e = cVar.f91750d;
            this.f91740f = cVar.f91759m;
            this.f91741g = cVar.f91760n;
            this.f91742h = cVar.f91748b.a();
            this.f91738d = cVar.f91747a;
            this.f91743i = cVar.f91752f;
            if (this.f91740f == 10) {
                this.f91735a = 0;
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
            StringBuilder sb2;
            StringBuilder sb3;
            StringBuilder sb4;
            StringBuilder sb5;
            try {
                String str = this.f91740f + "#";
                if (TextUtils.isEmpty(this.f91739e)) {
                    sb2 = new StringBuilder();
                    sb2.append(str);
                    sb2.append("-#");
                } else {
                    sb2 = new StringBuilder();
                    sb2.append(str);
                    sb2.append(this.f91739e);
                    sb2.append("#");
                }
                String str2 = (sb2.toString() + this.f91742h + "#") + this.f91744j + "#";
                if (TextUtils.isEmpty(this.f91736b)) {
                    sb3 = new StringBuilder();
                    sb3.append(str2);
                    sb3.append("-#");
                } else {
                    sb3 = new StringBuilder();
                    sb3.append(str2);
                    sb3.append(this.f91736b);
                    sb3.append("#");
                }
                String string = sb3.toString();
                if (this.f91740f == 1) {
                    sb4 = new StringBuilder();
                    sb4.append(string);
                    sb4.append(this.f91738d);
                    sb4.append("#");
                } else {
                    sb4 = new StringBuilder();
                    sb4.append(string);
                    sb4.append("-#");
                }
                String string2 = sb4.toString();
                if (this.f91740f == 1) {
                    sb5 = new StringBuilder();
                    sb5.append(string2);
                    sb5.append(this.f91743i);
                    sb5.append("#");
                } else {
                    sb5 = new StringBuilder();
                    sb5.append(string2);
                    sb5.append("-#");
                }
                String strB = q.b(bl.a(((sb5.toString() + this.f91737c + "#") + this.f91741g).getBytes(), "YXBtX25ldHdvcmtf".getBytes()));
                bs.a();
                return strB;
            } catch (Exception unused) {
                return null;
            }
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            return this.f91735a - ((a) obj).f91735a;
        }
    }

    /* JADX INFO: compiled from: HttpUrlUtil.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public HttpURLConnection f91745a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f91746b = this.f91746b;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f91746b = this.f91746b;

        public b(HttpURLConnection httpURLConnection) {
            this.f91745a = httpURLConnection;
        }
    }

    /* JADX INFO: compiled from: HttpUrlUtil.java */
    public static class c implements Cloneable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f91747a = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public bu.b f91748b = bu.b.FIRST_NONDEGRADE;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f91749c = "";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f91750d = "";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f91751e = "";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f91752f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f91753g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public long f91754h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public long f91755i = 0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public long f91756j = 0;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public String f91757k = "-";

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public String f91758l = "-";

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f91759m = 0;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f91760n = 0;

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final c clone() {
            try {
                return (c) super.clone();
            } catch (CloneNotSupportedException unused) {
                return null;
            }
        }

        protected final String b() {
            String strA = !TextUtils.isEmpty(this.f91749c) ? android.support.v4.media.c.a(new StringBuilder(), this.f91749c, "#") : "-#";
            StringBuilder sbA = ob.a(!TextUtils.isEmpty(this.f91750d) ? android.support.v4.media.c.a(ob.a(strA), this.f91750d, "#") : androidx.camera.core.k.a(strA, "-#"));
            sbA.append(this.f91748b.a());
            sbA.append("#");
            StringBuilder sbA2 = ob.a(android.support.v4.media.session.b.a(ob.a(android.support.v4.media.session.b.a(ob.a(sbA.toString()), this.f91754h, "#")), this.f91756j, "#"));
            sbA2.append(this.f91752f);
            String strB = q.b(bl.a(sbA2.toString().getBytes(), "YXBtX25ldHdvcmtf".getBytes()));
            bs.a();
            return strB;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("RequestInfo{csid='");
            sb2.append(this.f91747a);
            sb2.append("', degradeType=");
            sb2.append(this.f91748b);
            sb2.append(", serverIp='");
            sb2.append(this.f91749c);
            sb2.append("', path='");
            sb2.append(this.f91750d);
            sb2.append("', hostname='");
            sb2.append(this.f91751e);
            sb2.append("', totalTime=");
            sb2.append(this.f91752f);
            sb2.append(", DNSTime=");
            sb2.append(this.f91753g);
            sb2.append(", connectionTime=");
            sb2.append(this.f91754h);
            sb2.append(", writeTime=");
            sb2.append(this.f91755i);
            sb2.append(", readTime=");
            sb2.append(this.f91756j);
            sb2.append(", serverTime='");
            sb2.append(this.f91757k);
            sb2.append("', datasize='");
            sb2.append(this.f91758l);
            sb2.append("', errorcode=");
            sb2.append(this.f91759m);
            sb2.append(", errorcodeSub=");
            return androidx.collection.j0.a(sb2, this.f91760n, '}');
        }
    }

    /* JADX INFO: compiled from: HttpUrlUtil.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Vector<e> f91761a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile e f91762b;

        private d() {
            this.f91761a = new Vector<>();
            this.f91762b = new e((byte) 0);
        }

        public final e a(String str) {
            if (TextUtils.isEmpty(str)) {
                return this.f91762b;
            }
            byte b10 = 0;
            for (int i10 = 0; i10 < this.f91761a.size(); i10++) {
                e eVar = this.f91761a.get(i10);
                if (eVar != null && eVar.a().equals(str)) {
                    return eVar;
                }
            }
            e eVar2 = new e(b10);
            eVar2.b(str);
            this.f91761a.add(eVar2);
            return eVar2;
        }

        /* synthetic */ d(byte b10) {
            this();
        }
    }

    /* JADX INFO: compiled from: HttpUrlUtil.java */
    private static class e implements HostnameVerifier {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f91763a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f91764b;

        private e() {
        }

        public final String a() {
            return this.f91764b;
        }

        public final void b(String str) {
            this.f91764b = str;
        }

        @Override // javax.net.ssl.HostnameVerifier
        public final boolean verify(String str, SSLSession sSLSession) {
            HostnameVerifier defaultHostnameVerifier = HttpsURLConnection.getDefaultHostnameVerifier();
            return !TextUtils.isEmpty(this.f91763a) ? this.f91763a.equals(str) : !TextUtils.isEmpty(this.f91764b) ? defaultHostnameVerifier.verify(this.f91764b, sSLSession) : defaultHostnameVerifier.verify(str, sSLSession);
        }

        /* synthetic */ e(byte b10) {
            this();
        }

        public final void a(String str) {
            String[] strArrSplit;
            if (TextUtils.isEmpty(this.f91763a) || !str.contains(":") || (strArrSplit = str.split(":")) == null || strArrSplit.length <= 0) {
                this.f91763a = str;
            } else {
                this.f91763a = strArrSplit[0];
            }
        }
    }

    /* JADX INFO: compiled from: HttpUrlUtil.java */
    class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f91765a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f91766b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        c f91767c = new c();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        a f91768d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        c f91769e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        String f91770f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        URL f91771g;

        f() {
        }

        public final void a() {
            this.f91767c.f91754h = SystemClock.elapsedRealtime() - this.f91766b;
        }

        public final void b() {
            this.f91767c.f91755i = SystemClock.elapsedRealtime() - this.f91766b;
        }

        public final void c() {
            this.f91767c.f91756j = SystemClock.elapsedRealtime() - this.f91766b;
        }

        public final void d() {
            c cVarClone = this.f91767c.clone();
            if (this.f91767c.f91752f > n.f92649e) {
                cVarClone.f91759m = 1;
            }
            n.a(cVarClone);
        }

        public final void a(int i10) {
            "----errorcode-----".concat(String.valueOf(i10));
            bs.a();
            try {
                this.f91767c.f91752f = SystemClock.elapsedRealtime() - this.f91765a;
                c cVar = this.f91767c;
                cVar.f91759m = i10;
                if (cVar.f91748b.e()) {
                    n.a(false, this.f91767c.f91751e);
                }
                boolean zB = bs.this.b(this.f91767c.f91751e);
                if (zB) {
                    if (bs.this.f91730p && !TextUtils.isEmpty(bs.this.f91728n) && this.f91767c.f91748b.b()) {
                        n.d();
                    }
                    if (this.f91767c.f91748b.c()) {
                        n.a(this.f91767c.f91748b.c(), this.f91767c.f91751e);
                    }
                    n.c(this.f91769e);
                    n.a(false, this.f91768d);
                    n.b(this.f91767c);
                }
                n.a(this.f91771g.toString(), this.f91767c.f91748b.c(), true, zB);
                this.f91767c.toString();
                bs.a();
            } catch (Throwable unused) {
            }
        }

        public final void b(int i10) {
            this.f91767c.f91760n = i10;
        }

        public final void a(long j10) {
            this.f91767c.f91758l = new DecimalFormat("0.00").format(j10 / 1024.0f);
        }

        public final void a(bu buVar, URL url) {
            this.f91771g = url;
            this.f91767c.f91750d = url.getPath();
            this.f91767c.f91751e = url.getHost();
            if (!TextUtils.isEmpty(bs.this.f91728n) && buVar.u().b()) {
                c cVar = this.f91767c;
                cVar.f91749c = cVar.f91751e.replace("[", "").replace("]", "");
                this.f91767c.f91751e = bs.this.f91728n;
            }
            if (buVar.u().b()) {
                buVar.a(this.f91767c.f91751e);
            }
            if (buVar.u().d()) {
                this.f91770f = buVar.x();
            }
        }

        public final void a(bv bvVar) {
            c cVarClone;
            try {
                this.f91767c.f91752f = SystemClock.elapsedRealtime() - this.f91765a;
                if (bvVar != null) {
                    bvVar.f91813f = this.f91767c.f91748b.c();
                }
                if (this.f91767c.f91748b.b()) {
                    c cVar = this.f91767c;
                    if (cVar.f91752f > 10000) {
                        n.a(false, cVar.f91751e);
                    }
                }
                if (this.f91767c.f91748b.d()) {
                    n.a(false, this.f91770f);
                }
                boolean zB = bs.this.b(this.f91767c.f91751e);
                if (zB) {
                    n.c(this.f91767c);
                    n.a(true, this.f91768d);
                    c cVar2 = this.f91767c;
                    if (cVar2.f91752f > n.f92649e && (cVarClone = cVar2.clone()) != null) {
                        cVarClone.f91759m = 1;
                        n.b(cVarClone);
                        cVarClone.toString();
                        bs.a();
                    }
                }
                n.a(this.f91771g.toString(), this.f91767c.f91748b.c(), false, zB);
                this.f91767c.toString();
                bs.a();
            } catch (Throwable unused) {
            }
        }
    }

    bs() {
        n.e();
        try {
            this.f91722g = UUID.randomUUID().toString().replaceAll("-", "").toLowerCase();
        } catch (Throwable th) {
            at.a(th, "ht", "ic");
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

    private bt b() {
        try {
            SoftReference<bt> softReference = f91715t;
            if (softReference == null || softReference.get() == null) {
                f91715t = new SoftReference<>(new bt(n.f92647c, this.f91717b));
            }
            bt btVar = f91714k != null ? f91715t.get() : null;
            return btVar == null ? new bt(n.f92647c, this.f91717b) : btVar;
        } catch (Throwable th) {
            aw.b(th, "ht", "gsf");
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01de A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0139 A[Catch: all -> 0x01a6, TryCatch #1 {all -> 0x01a6, blocks: (B:41:0x00c4, B:44:0x00dc, B:46:0x00df, B:48:0x00e3, B:50:0x00e9, B:54:0x00f2, B:57:0x00fe, B:59:0x0101, B:61:0x0107, B:71:0x0133, B:73:0x0139, B:75:0x0143, B:77:0x0154, B:79:0x017c, B:81:0x019d, B:82:0x01a0, B:62:0x011d, B:64:0x0121, B:66:0x0124, B:68:0x012a, B:69:0x012f), top: B:131:0x00c4 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x017c A[Catch: all -> 0x01a6, TryCatch #1 {all -> 0x01a6, blocks: (B:41:0x00c4, B:44:0x00dc, B:46:0x00df, B:48:0x00e3, B:50:0x00e9, B:54:0x00f2, B:57:0x00fe, B:59:0x0101, B:61:0x0107, B:71:0x0133, B:73:0x0139, B:75:0x0143, B:77:0x0154, B:79:0x017c, B:81:0x019d, B:82:0x01a0, B:62:0x011d, B:64:0x0121, B:66:0x0124, B:68:0x012a, B:69:0x012f), top: B:131:0x00c4 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private b c(bu buVar) throws l, IOException {
        String str;
        boolean z10;
        URL url;
        URLConnection uRLConnectionA;
        bt btVarB;
        SoftReference<SSLContext> softReference;
        HttpURLConnection httpURLConnection;
        String str2;
        InetAddress[] allByName;
        String hostAddress;
        f fVar = this.f91734u;
        bu.b bVarU = buVar.u();
        c cVar = fVar.f91767c;
        cVar.f91747a = bs.this.f91722g;
        cVar.f91748b = bVarU;
        fVar.f91765a = SystemClock.elapsedRealtime();
        Map<String, String> mapA = buVar.a();
        if (mapA == null) {
            mapA = new HashMap<>();
        }
        e eVarA = this.f91724i.a(this.f91728n);
        int i10 = bp.f91692a;
        String string = this.f91727m;
        Uri uri = Uri.parse(string);
        String host = uri.getHost();
        if (i10 == 1) {
            str = bp.f91693b;
        } else {
            if (i10 == 2) {
                HashMap<String, String> map = bp.f91694c;
                str = map != null ? map.get(host) : "";
                z10 = false;
                if (!TextUtils.isEmpty(str)) {
                    buVar.w();
                    string = uri.buildUpon().encodedAuthority(str).build().toString();
                    if (z10) {
                        mapA.put("targetHost", host);
                        this.f91733s = host;
                    }
                    if (z10 && this.f91716a) {
                        eVarA.a(str);
                    }
                }
                this.f91727m = string;
                url = new URL(this.f91727m);
                this.f91734u.a(buVar, url);
                if (c(url.getHost()) && buVar.h()) {
                    bu.b bVarU2 = buVar.u();
                    str2 = this.f91734u.f91767c.f91751e;
                    if (b(str2) && ((bVarU2.b() && n.f92651g) || (bVarU2.c() && n.h(str2)))) {
                        try {
                            this.f91734u.f91766b = SystemClock.elapsedRealtime();
                            allByName = InetAddress.getAllByName(this.f91734u.f91767c.f91751e);
                            if (allByName != null || allByName.length <= 0 || allByName[0] == null) {
                                hostAddress = "";
                            } else {
                                boolean z11 = n.a() && n.c();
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
                            f fVar2 = this.f91734u;
                            "---onDNSEnd---ip=".concat(String.valueOf(hostAddress));
                            fVar2.f91767c.f91749c = hostAddress.replace("[", "").replace("]", "");
                            fVar2.f91767c.f91753g = SystemClock.elapsedRealtime() - fVar2.f91766b;
                            if (!TextUtils.isEmpty(hostAddress)) {
                                Uri uri2 = Uri.parse(this.f91727m);
                                String host2 = uri2.getHost();
                                Uri uriBuild = uri2.buildUpon().encodedAuthority(hostAddress).build();
                                this.f91728n = host2;
                                mapA.put("host", host2);
                                if (this.f91716a) {
                                    eVarA.b(host2);
                                }
                                this.f91727m = uriBuild.toString();
                            }
                        } catch (Throwable unused) {
                        }
                    }
                }
                if (this.f91716a) {
                    this.f91727m = r.a(this.f91727m);
                }
                Objects.toString(buVar.u());
                URL url2 = new URL(this.f91727m);
                bp.a aVar = this.f91723h;
                uRLConnectionA = aVar == null ? aVar.a() : null;
                if (uRLConnectionA == null) {
                    Proxy proxy = this.f91718c;
                    uRLConnectionA = proxy != null ? url2.openConnection(proxy) : url2.openConnection();
                }
                if (this.f91716a) {
                    httpURLConnection = (HttpURLConnection) uRLConnectionA;
                } else {
                    try {
                        SoftReference<SSLContext> softReference2 = f91714k;
                        if (softReference2 == null || softReference2.get() == null) {
                            f91714k = new SoftReference<>(SSLContext.getInstance("TLS"));
                        }
                        softReference = f91714k;
                    } catch (Throwable unused2) {
                    }
                    SSLContext sSLContext = softReference != null ? softReference.get() : null;
                    if (sSLContext == null) {
                        try {
                            sSLContext = SSLContext.getInstance("TLS");
                        } catch (Throwable th) {
                            at.a(th, "ht", "ne");
                        }
                    }
                    sSLContext.init(null, null, null);
                    this.f91717b = sSLContext;
                    HttpsURLConnection httpsURLConnection = (HttpsURLConnection) uRLConnectionA;
                    if (!n.f.f92699a || (btVarB = b()) == null) {
                        httpsURLConnection.setSSLSocketFactory(this.f91717b.getSocketFactory());
                    } else {
                        httpsURLConnection.setSSLSocketFactory(btVarB);
                        btVarB.a();
                    }
                    httpsURLConnection.setHostnameVerifier(eVarA);
                    httpURLConnection = httpsURLConnection;
                }
                if (Build.VERSION.SDK != null) {
                    httpURLConnection.setRequestProperty("Connection", "close");
                }
                int iV = (int) (((long) buVar.v()) - (this.f91734u.f91767c.f91753g / 1000));
                a(mapA, httpURLConnection);
                httpURLConnection.setConnectTimeout(iV);
                httpURLConnection.setReadTimeout(iV);
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setDoInput(true);
                httpURLConnection.setDoOutput(true);
                return new b(httpURLConnection);
            }
            str = "";
        }
        z10 = true;
        if (!TextUtils.isEmpty(str)) {
        }
        this.f91727m = string;
        url = new URL(this.f91727m);
        this.f91734u.a(buVar, url);
        if (c(url.getHost())) {
            bu.b bVarU22 = buVar.u();
            str2 = this.f91734u.f91767c.f91751e;
            if (b(str2)) {
                this.f91734u.f91766b = SystemClock.elapsedRealtime();
                allByName = InetAddress.getAllByName(this.f91734u.f91767c.f91751e);
                if (allByName != null) {
                    hostAddress = "";
                    f fVar22 = this.f91734u;
                    "---onDNSEnd---ip=".concat(String.valueOf(hostAddress));
                    fVar22.f91767c.f91749c = hostAddress.replace("[", "").replace("]", "");
                    fVar22.f91767c.f91753g = SystemClock.elapsedRealtime() - fVar22.f91766b;
                    if (!TextUtils.isEmpty(hostAddress)) {
                    }
                }
            }
        }
        if (this.f91716a) {
        }
        Objects.toString(buVar.u());
        URL url22 = new URL(this.f91727m);
        bp.a aVar2 = this.f91723h;
        if (aVar2 == null) {
        }
        if (uRLConnectionA == null) {
        }
        if (this.f91716a) {
        }
        if (Build.VERSION.SDK != null) {
        }
        int iV2 = (int) (((long) buVar.v()) - (this.f91734u.f91767c.f91753g / 1000));
        a(mapA, httpURLConnection);
        httpURLConnection.setConnectTimeout(iV2);
        httpURLConnection.setReadTimeout(iV2);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setDoInput(true);
        httpURLConnection.setDoOutput(true);
        return new b(httpURLConnection);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0188 A[Catch: all -> 0x0031, IOException -> 0x0037, SocketTimeoutException -> 0x003d, ConnectTimeoutException -> 0x0043, TRY_ENTER, TryCatch #18 {SocketTimeoutException -> 0x003d, ConnectTimeoutException -> 0x0043, IOException -> 0x0037, all -> 0x0031, blocks: (B:3:0x0007, B:5:0x0019, B:7:0x0023, B:9:0x0029, B:18:0x0049, B:51:0x00bb, B:111:0x0188, B:112:0x01d4), top: B:156:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0225 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0207 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0211 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x021b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:181:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b6 A[PHI: r2
      0x00b6: PHI (r2v11 java.lang.String) = (r2v0 java.lang.String), (r2v19 java.lang.String), (r2v19 java.lang.String) binds: [B:4:0x0017, B:150:0x00b6, B:20:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00bb A[Catch: all -> 0x0031, IOException -> 0x0037, SocketTimeoutException -> 0x003d, ConnectTimeoutException -> 0x0043, TRY_ENTER, TRY_LEAVE, TryCatch #18 {SocketTimeoutException -> 0x003d, ConnectTimeoutException -> 0x0043, IOException -> 0x0037, all -> 0x0031, blocks: (B:3:0x0007, B:5:0x0019, B:7:0x0023, B:9:0x0029, B:18:0x0049, B:51:0x00bb, B:111:0x0188, B:112:0x01d4), top: B:156:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private bv a(b bVar) throws Throwable {
        InputStream inputStream;
        InputStream inputStream2;
        PushbackInputStream pushbackInputStream;
        InputStream inputStream3;
        boolean zA;
        InputStream inputStream4;
        InputStream inputStream5;
        char c10;
        String str = "";
        ByteArrayOutputStream byteArrayOutputStream = null;
        gZIPInputStream = null;
        gZIPInputStream = null;
        gZIPInputStream = null;
        InputStream gZIPInputStream = null;
        byteArrayOutputStream = null;
        byteArrayOutputStream = null;
        try {
            try {
                br.a();
                HttpURLConnection httpURLConnection = bVar.f91745a;
                Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                int responseCode = httpURLConnection.getResponseCode();
                if (headerFields == null) {
                    zA = false;
                    if (responseCode == 200) {
                        l lVar = new l("网络异常原因：" + httpURLConnection.getResponseMessage() + " 网络异常状态码：" + responseCode + "  " + str + " " + this.f91722g, str, this.f91722g);
                        lVar.a(httpURLConnection.getResponseMessage());
                        lVar.a(headerFields);
                        this.f91734u.b(responseCode);
                        this.f91734u.a(10);
                        lVar.h();
                        throw lVar;
                    }
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        this.f91734u.f91766b = SystemClock.elapsedRealtime();
                        inputStream2 = httpURLConnection.getInputStream();
                        try {
                            pushbackInputStream = new PushbackInputStream(inputStream2, 2);
                        } catch (SocketTimeoutException e10) {
                            e = e10;
                        } catch (ConnectTimeoutException e11) {
                            e = e11;
                        } catch (IOException e12) {
                            e = e12;
                            inputStream5 = null;
                            pushbackInputStream = null;
                        } catch (Throwable th) {
                            th = th;
                            inputStream4 = null;
                            pushbackInputStream = null;
                        }
                    } catch (SocketTimeoutException e13) {
                        e = e13;
                    } catch (ConnectTimeoutException e14) {
                        e = e14;
                    } catch (IOException e15) {
                        e = e15;
                        inputStream5 = null;
                        inputStream2 = null;
                        pushbackInputStream = null;
                    } catch (Throwable th2) {
                        th = th2;
                        inputStream4 = null;
                        inputStream2 = null;
                        pushbackInputStream = null;
                    }
                    try {
                        byte[] bArr = new byte[2];
                        pushbackInputStream.read(bArr);
                        pushbackInputStream.unread(bArr);
                        gZIPInputStream = (bArr[0] == 31 && bArr[1] == -117) ? new GZIPInputStream(pushbackInputStream) : pushbackInputStream;
                        byte[] bArr2 = new byte[1024];
                        while (true) {
                            int i10 = gZIPInputStream.read(bArr2);
                            if (i10 == -1) {
                                break;
                            }
                            byteArrayOutputStream2.write(bArr2, 0, i10);
                        }
                        this.f91734u.c();
                        aw.c();
                        bv bvVar = new bv();
                        bvVar.f91808a = byteArrayOutputStream2.toByteArray();
                        bvVar.f91809b = headerFields;
                        bvVar.f91810c = this.f91722g;
                        bvVar.f91811d = str;
                        bvVar.f91812e = zA;
                        br.a(httpURLConnection.getURL(), bvVar);
                        this.f91734u.a(bvVar.f91808a.length);
                        try {
                            byteArrayOutputStream2.close();
                        } catch (Throwable th3) {
                            at.a(th3, "ht", "par");
                        }
                        if (inputStream2 != null) {
                            try {
                                inputStream2.close();
                            } catch (Throwable th4) {
                                at.a(th4, "ht", "par");
                            }
                        }
                        try {
                            pushbackInputStream.close();
                        } catch (Throwable th5) {
                            at.a(th5, "ht", "par");
                        }
                        try {
                            gZIPInputStream.close();
                        } catch (Throwable th6) {
                            at.a(th6, "ht", "par");
                        }
                        return bvVar;
                    } catch (SocketTimeoutException e16) {
                        e = e16;
                        throw e;
                    } catch (ConnectTimeoutException e17) {
                        e = e17;
                        throw e;
                    } catch (IOException e18) {
                        e = e18;
                        inputStream5 = gZIPInputStream;
                        byteArrayOutputStream = byteArrayOutputStream2;
                        inputStream3 = inputStream5;
                        try {
                            if (!(e instanceof InterruptedIOException)) {
                                throw e;
                            }
                            l lVar2 = new l("IO 操作异常 - IOException", str, this.f91722g);
                            if (TextUtils.isEmpty(e.getMessage()) || !e.getMessage().equals("thread interrupted")) {
                                throw lVar2;
                            }
                            lVar2.j();
                            throw lVar2;
                        } catch (Throwable th7) {
                            th = th7;
                            inputStream = inputStream3;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        inputStream4 = gZIPInputStream;
                        byteArrayOutputStream = byteArrayOutputStream2;
                        inputStream = inputStream4;
                        if (byteArrayOutputStream != null) {
                        }
                        if (inputStream2 != null) {
                        }
                        if (pushbackInputStream != null) {
                        }
                        if (inputStream != 0) {
                        }
                    }
                } else {
                    List<String> list = headerFields.get("gsid");
                    if (list != null && list.size() > 0) {
                        str = list.get(0);
                    }
                    this.f91734u.f91767c.f91757k = b(headerFields);
                    try {
                        if (!TextUtils.isEmpty(this.f91725j)) {
                            if (!this.f91729o) {
                                zA = a(headerFields, true);
                                c10 = 2;
                            } else if (headerFields.containsKey("sc")) {
                                zA = a(headerFields, false);
                                c10 = 1;
                            } else {
                                n.e(this.f91725j);
                                zA = false;
                                c10 = 0;
                            }
                            try {
                                if (zA) {
                                    if (this.f91725j.equals("loc")) {
                                        String host = this.f91733s;
                                        if (TextUtils.isEmpty(host)) {
                                            host = httpURLConnection.getURL().getHost();
                                        }
                                        n.a(this.f91725j, c10 == 2, host, host, this.f91728n);
                                    } else {
                                        n.b(this.f91725j, c10 == 2);
                                    }
                                } else if (c10 == 1) {
                                    br.a(false, this.f91725j);
                                }
                            } catch (Throwable unused) {
                            }
                        }
                    } catch (Throwable unused2) {
                    }
                    if (responseCode == 200) {
                    }
                }
            } catch (Throwable th9) {
                th = th9;
                inputStream = "";
            }
        } catch (SocketTimeoutException e19) {
            throw e19;
        } catch (ConnectTimeoutException e20) {
            throw e20;
        } catch (IOException e21) {
            e = e21;
            inputStream3 = null;
            inputStream2 = null;
            pushbackInputStream = null;
        } catch (Throwable th10) {
            th = th10;
            inputStream = 0;
            inputStream2 = null;
            pushbackInputStream = null;
        }
        if (byteArrayOutputStream != null) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th11) {
                at.a(th11, "ht", "par");
            }
        }
        if (inputStream2 != null) {
            try {
                inputStream2.close();
            } catch (Throwable th12) {
                at.a(th12, "ht", "par");
            }
        }
        if (pushbackInputStream != null) {
            try {
                pushbackInputStream.close();
            } catch (Throwable th13) {
                at.a(th13, "ht", "par");
            }
        }
        if (inputStream != 0) {
            throw th;
        }
        try {
            inputStream.close();
            throw th;
        } catch (Throwable th14) {
            at.a(th14, "ht", "par");
            throw th;
        }
    }

    private static String b(Map<String, List<String>> map) {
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

    private static boolean c(String str) {
        return str.contains("rest") || str.contains("apilocate");
    }

    private void b(bu buVar) throws l {
        this.f91724i = new d((byte) 0);
        this.f91730p = buVar.y();
        this.f91718c = buVar.o();
        this.f91723h = buVar.t();
        this.f91726l = buVar.q();
        this.f91725j = buVar.z();
        this.f91716a = r.a().a(buVar.s());
        String strM = buVar.u().b() ? buVar.m() : buVar.l();
        this.f91727m = strM;
        String strA = a(strM);
        this.f91727m = strA;
        String strA2 = br.a(strA, this.f91725j);
        this.f91727m = strA2;
        "restrictionURLTest: ".concat(String.valueOf(strA2));
        if (bw.a().a(strA2)) {
            "restriction hit: ".concat(String.valueOf(strA2));
            throw new l("限制访问的接口");
        }
        this.f91728n = buVar.g();
        if ("loc".equals(this.f91725j)) {
            String strL = buVar.l();
            String strM2 = buVar.m();
            if (!TextUtils.isEmpty(strL)) {
                try {
                    this.f91732r = new URL(strL).getHost();
                } catch (Exception unused) {
                }
            }
            if (TextUtils.isEmpty(strM2)) {
                return;
            }
            try {
                this.f91731q = !TextUtils.isEmpty(this.f91728n) ? this.f91728n : new URL(strM2).getHost();
            } catch (Exception unused2) {
            }
        }
    }

    final bv a(bu buVar) throws l {
        DataOutputStream dataOutputStream;
        Throwable th;
        OutputStream outputStream;
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                b(buVar);
                bv bvVarB = br.b(this.f91727m, this.f91725j);
                if (bvVarB != null) {
                    this.f91734u.d();
                    return bvVarB;
                }
                b bVarC = c(buVar);
                HttpURLConnection httpURLConnection2 = bVarC.f91745a;
                try {
                    this.f91734u.f91766b = SystemClock.elapsedRealtime();
                    httpURLConnection2.connect();
                    this.f91734u.a();
                    byte[] bArrD = buVar.d();
                    if (bArrD == null || bArrD.length == 0) {
                        Map<String, String> mapE = buVar.e();
                        HashMap<String, String> map = bp.f91696e;
                        if (map != null) {
                            if (mapE != null) {
                                mapE.putAll(map);
                            } else {
                                mapE = map;
                            }
                        }
                        String strA = a(mapE);
                        if (!TextUtils.isEmpty(strA)) {
                            bArrD = y.a(strA);
                        }
                    }
                    if (bArrD != null && bArrD.length > 0) {
                        try {
                            this.f91734u.f91766b = SystemClock.elapsedRealtime();
                            outputStream = httpURLConnection2.getOutputStream();
                            try {
                                dataOutputStream = new DataOutputStream(outputStream);
                                try {
                                    dataOutputStream.write(bArrD);
                                    dataOutputStream.close();
                                    if (outputStream != null) {
                                        outputStream.close();
                                    }
                                    this.f91734u.b();
                                } catch (Throwable th2) {
                                    th = th2;
                                    if (dataOutputStream != null) {
                                        dataOutputStream.close();
                                    }
                                    if (outputStream != null) {
                                        outputStream.close();
                                    }
                                    this.f91734u.b();
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                dataOutputStream = null;
                                th = th3;
                            }
                        } catch (Throwable th4) {
                            dataOutputStream = null;
                            th = th4;
                            outputStream = null;
                        }
                    }
                    bv bvVarA = a(bVarC);
                    this.f91734u.a(bvVarA);
                    try {
                        httpURLConnection2.disconnect();
                    } catch (Throwable th5) {
                        at.a(th5, "ht", "mPt");
                    }
                    this.f91734u.d();
                    return bvVarA;
                } catch (l e10) {
                    e = e10;
                } catch (InterruptedIOException unused) {
                    this.f91734u.b(7101);
                    this.f91734u.a(7);
                    throw new l("未知的错误");
                } catch (ConnectException e11) {
                    e = e11;
                    e.printStackTrace();
                    this.f91734u.b(a(e));
                    this.f91734u.a(6);
                    throw new l("http连接失败 - ConnectionException");
                } catch (MalformedURLException e12) {
                    e = e12;
                    e.printStackTrace();
                    this.f91734u.a(8);
                    throw new l("url异常 - MalformedURLException");
                } catch (SocketException e13) {
                    e = e13;
                    e.printStackTrace();
                    this.f91734u.b(a(e));
                    this.f91734u.a(6);
                    throw new l("socket 连接异常 - SocketException");
                } catch (SocketTimeoutException e14) {
                    e = e14;
                    e.printStackTrace();
                    this.f91734u.b(a(e));
                    this.f91734u.a(2);
                    throw new l("socket 连接超时 - SocketTimeoutException");
                } catch (UnknownHostException e15) {
                    e = e15;
                    e.printStackTrace();
                    this.f91734u.a(5);
                    throw new l("未知主机 - UnKnowHostException");
                } catch (SSLException e16) {
                    e = e16;
                    e.printStackTrace();
                    this.f91734u.b(a(e));
                    this.f91734u.a(4);
                    throw new l("IO 操作异常 - IOException");
                } catch (ConnectTimeoutException e17) {
                    e = e17;
                    e.printStackTrace();
                    this.f91734u.b(a(e));
                    this.f91734u.a(2);
                    throw new l("IO 操作异常 - IOException");
                } catch (IOException e18) {
                    e = e18;
                    e.printStackTrace();
                    this.f91734u.a(7);
                    throw new l("IO 操作异常 - IOException");
                } catch (Throwable th6) {
                    th = th6;
                    at.a(th, "ht", "mPt");
                    this.f91734u.a(9);
                    throw new l("未知的错误");
                }
            } catch (Throwable th7) {
                if (0 != 0) {
                    try {
                        httpURLConnection.disconnect();
                    } catch (Throwable th8) {
                        at.a(th8, "ht", "mPt");
                    }
                }
                this.f91734u.d();
                throw th7;
            }
        } catch (l e19) {
            e = e19;
        } catch (InterruptedIOException unused2) {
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
        } catch (IOException e27) {
            e = e27;
        } catch (Throwable th9) {
            th = th9;
        }
        if (!e.i() && e.g() != 10) {
            this.f91734u.a(e.g());
        }
        at.a(e, "ht", "mPt");
        throw e;
    }

    private static String a(String str) {
        URL url;
        int i10;
        v4.b bVarB = v4.a.b();
        if (bVarB != null) {
            URL url2 = null;
            try {
                url = new URL(str);
            } catch (Exception e10) {
                e10.printStackTrace();
                url = null;
            }
            if (url != null) {
                String strA = bVarB.a(url.getHost(), url.getPath());
                if (!TextUtils.isEmpty(strA)) {
                    String[] strArrSplit = strA.split(":");
                    int port = 0;
                    if (strArrSplit.length == 2) {
                        try {
                            i10 = Integer.parseInt(strArrSplit[1]);
                        } catch (Exception e11) {
                            e11.printStackTrace();
                            i10 = 0;
                        }
                        port = i10;
                        strA = strArrSplit[0];
                    }
                    try {
                        String protocol = url.getProtocol();
                        if (port == 0) {
                            port = url.getPort();
                        }
                        url2 = new URL(protocol, strA, port, url.getFile().toString());
                    } catch (Exception e12) {
                        e12.printStackTrace();
                    }
                    if (url2 != null) {
                        return url2.toString();
                    }
                }
            }
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(String str) {
        if (this.f91726l) {
            return true;
        }
        return (!TextUtils.isEmpty(this.f91728n) && (this.f91728n.contains("rest") || this.f91728n.contains("apilocate"))) || c(str);
    }

    private static String a(String str, String str2) {
        String str3 = Build.MANUFACTURER;
        Context context = n.f92647c;
        return String.format("platform=Android&sdkversion=%s&product=%s&manufacture=%s&abitype=%s", str, str2, str3, context != null ? y.a(context) : "");
    }

    static String a(Map<String, String> map) {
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

    public static void a() {
    }

    private void a(Map<String, String> map, HttpURLConnection httpURLConnection) {
        c cVarG;
        if (map != null) {
            try {
                for (String str : map.keySet()) {
                    httpURLConnection.addRequestProperty(str, map.get(str));
                }
            } catch (Throwable th) {
                at.a(th, "ht", "adh");
                return;
            }
        }
        HashMap<String, String> map2 = bp.f91695d;
        if (map2 != null) {
            for (String str2 : map2.keySet()) {
                httpURLConnection.addRequestProperty(str2, bp.f91695d.get(str2));
            }
        }
        String strB = "";
        if (!this.f91727m.contains("/v3/iasdkauth") && !TextUtils.isEmpty(this.f91725j) && n.d(this.f91725j)) {
            this.f91729o = true;
            n.g gVarF = n.f(this.f91725j);
            httpURLConnection.addRequestProperty("lct", String.valueOf(gVarF.f92705a));
            httpURLConnection.addRequestProperty("lct-info", gVarF.f92706b);
            httpURLConnection.addRequestProperty("aks", n.c(n.a(this.f91725j)));
            httpURLConnection.addRequestProperty("lct-args", a(n.b(this.f91725j) != null ? n.b(this.f91725j).b() : "", this.f91725j));
        }
        httpURLConnection.addRequestProperty("csid", this.f91722g);
        if (b(this.f91734u.f91767c.f91751e)) {
            f fVar = this.f91734u;
            if (!TextUtils.isEmpty(fVar.f91767c.f91749c)) {
                strB = q.b(bl.a(fVar.f91767c.f91749c.getBytes(), "YXBtX25ldHdvcmtf".getBytes()));
                String str3 = fVar.f91767c.f91749c;
            }
            if (!TextUtils.isEmpty(strB)) {
                httpURLConnection.addRequestProperty("sip", strB);
            }
            if (n.f92654j && (cVarG = n.g()) != null) {
                httpURLConnection.addRequestProperty("nls", cVarG.b());
                this.f91734u.f91769e = cVarG;
            }
            a aVarF = n.f();
            if (aVarF != null) {
                httpURLConnection.addRequestProperty("nlf", aVarF.b());
                this.f91734u.f91768d = aVarF;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0038, code lost:
    
        if ("1".equals(r1[1]) != false) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean a(Map<String, List<String>> map, boolean z10) {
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
                    return n.a(this.f91725j, n.a(list));
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }
}