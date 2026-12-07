package com.google.android.datatransport.cct;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import androidx.annotation.m1;
import androidx.annotation.q0;
import androidx.camera.camera2.internal.q2;
import com.google.android.datatransport.cct.d;
import com.google.android.datatransport.cct.internal.a;
import com.google.android.datatransport.cct.internal.o;
import com.google.android.datatransport.cct.internal.p;
import com.google.android.datatransport.cct.internal.q;
import com.google.android.datatransport.cct.internal.r;
import com.google.android.datatransport.cct.internal.s;
import com.google.android.datatransport.cct.internal.t;
import com.google.android.datatransport.cct.internal.u;
import com.google.android.datatransport.cct.internal.v;
import com.google.android.datatransport.cct.internal.w;
import com.google.android.datatransport.cct.internal.x;
import com.google.android.datatransport.runtime.backends.g;
import com.google.android.datatransport.runtime.backends.h;
import com.google.android.datatransport.runtime.backends.n;
import com.google.android.datatransport.runtime.j;
import com.google.android.datatransport.runtime.k;
import com.google.firebase.encoders.EncodingException;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: compiled from: CctTransportBackend.java */
/* JADX INFO: loaded from: classes3.dex */
final class d implements n {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f77239i = 30000;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f77240j = 130000;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f77241k = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.encoders.a f77257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConnectivityManager f77258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f77259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final URL f77260d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.time.a f77261e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.time.a f77262f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f77263g;
    private static final String A = "fingerprint";
    private static final String B = "locale";
    private static final String C = "country";
    private static final String D = "mcc_mnc";
    private static final String E = "tz-offset";
    private static final String F = "application_build";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f77238h = "CctTransportBackend";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f77242l = "Accept-Encoding";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f77243m = "Content-Encoding";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f77244n = "gzip";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f77245o = "Content-Type";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final String f77246p = "X-Goog-Api-Key";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f77247q = "application/json";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @m1
    static final String f77248r = "net-type";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @m1
    static final String f77249s = "mobile-subtype";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f77250t = "sdk-version";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f77251u = "model";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f77252v = "hardware";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f77253w = "device";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f77254x = "product";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f77255y = "os-uild";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f77256z = "manufacturer";

    /* JADX INFO: compiled from: CctTransportBackend.java */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final URL f77264a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final com.google.android.datatransport.cct.internal.n f77265b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @q0
        final String f77266c;

        a(URL url, com.google.android.datatransport.cct.internal.n nVar, @q0 String str) {
            this.f77264a = url;
            this.f77265b = nVar;
            this.f77266c = str;
        }

        a a(URL url) {
            return new a(url, this.f77265b, this.f77266c);
        }
    }

    /* JADX INFO: compiled from: CctTransportBackend.java */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f77267a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @q0
        final URL f77268b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final long f77269c;

        b(int i10, @q0 URL url, long j10) {
            this.f77267a = i10;
            this.f77268b = url;
            this.f77269c = j10;
        }
    }

    d(Context context, com.google.android.datatransport.runtime.time.a aVar, com.google.android.datatransport.runtime.time.a aVar2, int i10) {
        this.f77257a = com.google.android.datatransport.cct.internal.n.b();
        this.f77259c = context;
        this.f77258b = (ConnectivityManager) context.getSystemService("connectivity");
        this.f77260d = n(com.google.android.datatransport.cct.a.f77227d);
        this.f77261e = aVar2;
        this.f77262f = aVar;
        this.f77263g = i10;
    }

    public static /* synthetic */ a d(a aVar, b bVar) {
        URL url = bVar.f77268b;
        if (url == null) {
            return null;
        }
        g5.a.c("CctTransportBackend", "Following redirect to: %s", url);
        return aVar.a(bVar.f77268b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public b e(a aVar) throws IOException {
        g5.a.h("CctTransportBackend", "Making request to: %s", aVar.f77264a);
        HttpURLConnection httpURLConnection = (HttpURLConnection) aVar.f77264a.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(this.f77263g);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", String.format("datatransport/%s android/", "3.3.0"));
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = aVar.f77266c;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    this.f77257a.b(aVar.f77265b, new BufferedWriter(new OutputStreamWriter(gZIPOutputStream)));
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    g5.a.h("CctTransportBackend", "Status Code: %d", Integer.valueOf(responseCode));
                    g5.a.c("CctTransportBackend", "Content-Type: %s", httpURLConnection.getHeaderField("Content-Type"));
                    g5.a.c("CctTransportBackend", "Content-Encoding: %s", httpURLConnection.getHeaderField("Content-Encoding"));
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new b(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                    }
                    if (responseCode != 200) {
                        return new b(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream inputStreamM = m(inputStream, httpURLConnection.getHeaderField("Content-Encoding"));
                        try {
                            b bVar = new b(responseCode, null, v.b(new BufferedReader(new InputStreamReader(inputStreamM))).c());
                            if (inputStreamM != null) {
                                inputStreamM.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return bVar;
                        } finally {
                        }
                    } catch (Throwable th) {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } finally {
                }
            } catch (Throwable th3) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                }
                throw th3;
            }
        } catch (EncodingException e10) {
            e = e10;
            g5.a.f("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new b(400, null, 0L);
        } catch (ConnectException e11) {
            e = e11;
            g5.a.f("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new b(500, null, 0L);
        } catch (UnknownHostException e12) {
            e = e12;
            g5.a.f("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new b(500, null, 0L);
        } catch (IOException e13) {
            e = e13;
            g5.a.f("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new b(400, null, 0L);
        }
    }

    private static String f(Context context) {
        String simOperator = k(context).getSimOperator();
        return simOperator != null ? simOperator : "";
    }

    private static int g(NetworkInfo networkInfo) {
        if (networkInfo == null) {
            return w.b.UNKNOWN_MOBILE_SUBTYPE.b();
        }
        int subtype = networkInfo.getSubtype();
        if (subtype == -1) {
            return w.b.COMBINED.b();
        }
        if (w.b.a(subtype) != null) {
            return subtype;
        }
        return 0;
    }

    private static int h(NetworkInfo networkInfo) {
        return networkInfo == null ? w.c.NONE.b() : networkInfo.getType();
    }

    private static int i(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e10) {
            g5.a.f("CctTransportBackend", "Unable to find version code for package", e10);
            return -1;
        }
    }

    private com.google.android.datatransport.cct.internal.n j(g gVar) {
        t.a aVarL;
        HashMap map = new HashMap();
        for (k kVar : gVar.c()) {
            String strP = kVar.p();
            if (map.containsKey(strP)) {
                ((List) map.get(strP)).add(kVar);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(kVar);
                map.put(strP, arrayList);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            k kVar2 = (k) ((List) entry.getValue()).get(0);
            u.a aVarA = u.a();
            aVarA.f(x.DEFAULT);
            aVarA.g(this.f77262f.a());
            aVarA.h(this.f77261e.a());
            o.a aVarA2 = o.a();
            aVarA2.c(o.b.ANDROID_FIREBASE);
            a.AbstractC0812a abstractC0812aA = com.google.android.datatransport.cct.internal.a.a();
            abstractC0812aA.m(Integer.valueOf(kVar2.i("sdk-version")));
            abstractC0812aA.j(kVar2.b("model"));
            abstractC0812aA.f(kVar2.b("hardware"));
            abstractC0812aA.d(kVar2.b("device"));
            abstractC0812aA.l(kVar2.b("product"));
            abstractC0812aA.k(kVar2.b("os-uild"));
            abstractC0812aA.h(kVar2.b("manufacturer"));
            abstractC0812aA.e(kVar2.b("fingerprint"));
            abstractC0812aA.c(kVar2.b("country"));
            abstractC0812aA.g(kVar2.b("locale"));
            abstractC0812aA.i(kVar2.b("mcc_mnc"));
            abstractC0812aA.b(kVar2.b("application_build"));
            aVarA2.b(abstractC0812aA.a());
            aVarA.b(aVarA2.a());
            try {
                aVarA.i(Integer.parseInt((String) entry.getKey()));
            } catch (NumberFormatException unused) {
                aVarA.j((String) entry.getKey());
            }
            ArrayList arrayList3 = new ArrayList();
            for (k kVar3 : (List) entry.getValue()) {
                j jVarE = kVar3.e();
                com.google.android.datatransport.e eVarB = jVarE.b();
                if (eVarB.equals(com.google.android.datatransport.e.b("proto"))) {
                    aVarL = t.l(jVarE.a());
                } else if (eVarB.equals(com.google.android.datatransport.e.b("json"))) {
                    aVarL = t.k(new String(jVarE.a(), Charset.forName("UTF-8")));
                } else {
                    g5.a.i("CctTransportBackend", "Received event of unsupported encoding %s. Skipping...", eVarB);
                }
                aVarL.d(kVar3.f());
                aVarL.e(kVar3.q());
                aVarL.j(kVar3.j("tz-offset"));
                w.a aVarA3 = w.a();
                aVarA3.c(w.c.a(kVar3.i("net-type")));
                aVarA3.b(w.b.a(kVar3.i("mobile-subtype")));
                aVarL.g(aVarA3.a());
                if (kVar3.d() != null) {
                    aVarL.c(kVar3.d());
                }
                if (kVar3.n() != null) {
                    p.a aVarA4 = p.a();
                    s.a aVarA5 = s.a();
                    r.a aVarA6 = r.a();
                    aVarA6.b(kVar3.n());
                    aVarA5.b(aVarA6.a());
                    aVarA4.b(aVarA5.a());
                    aVarA4.c(p.b.EVENT_OVERRIDE);
                    aVarL.b(aVarA4.a());
                }
                if (kVar3.g() != null || kVar3.h() != null) {
                    q.a aVarA7 = q.a();
                    if (kVar3.g() != null) {
                        aVarA7.b(kVar3.g());
                    }
                    if (kVar3.h() != null) {
                        aVarA7.c(kVar3.h());
                    }
                    aVarL.f(aVarA7.a());
                }
                arrayList3.add(aVarL.a());
            }
            aVarA.c(arrayList3);
            arrayList2.add(aVarA.a());
        }
        return com.google.android.datatransport.cct.internal.n.a(arrayList2);
    }

    private static TelephonyManager k(Context context) {
        return (TelephonyManager) context.getSystemService("phone");
    }

    @m1
    static long l() {
        Calendar.getInstance();
        return TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000;
    }

    private static InputStream m(InputStream inputStream, String str) throws IOException {
        return "gzip".equals(str) ? new GZIPInputStream(inputStream) : inputStream;
    }

    private static URL n(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e10) {
            throw new IllegalArgumentException(q2.a("Invalid url: ", str), e10);
        }
    }

    @Override // com.google.android.datatransport.runtime.backends.n
    public k a(k kVar) {
        NetworkInfo activeNetworkInfo = this.f77258b.getActiveNetworkInfo();
        k.a aVarR = kVar.r();
        aVarR.a("sdk-version", Build.VERSION.SDK_INT);
        aVarR.c("model", Build.MODEL);
        aVarR.c("hardware", Build.HARDWARE);
        aVarR.c("device", Build.DEVICE);
        aVarR.c("product", Build.PRODUCT);
        aVarR.c("os-uild", Build.ID);
        aVarR.c("manufacturer", Build.MANUFACTURER);
        aVarR.c("fingerprint", Build.FINGERPRINT);
        aVarR.b("tz-offset", l());
        aVarR.a("net-type", h(activeNetworkInfo));
        aVarR.a("mobile-subtype", g(activeNetworkInfo));
        aVarR.c("country", Locale.getDefault().getCountry());
        aVarR.c("locale", Locale.getDefault().getLanguage());
        aVarR.c("mcc_mnc", f(this.f77259c));
        aVarR.c("application_build", Integer.toString(i(this.f77259c)));
        return aVarR.d();
    }

    @Override // com.google.android.datatransport.runtime.backends.n
    public h b(g gVar) {
        com.google.android.datatransport.cct.internal.n nVarJ = j(gVar);
        URL urlN = this.f77260d;
        if (gVar.d() != null) {
            try {
                com.google.android.datatransport.cct.a aVarE = com.google.android.datatransport.cct.a.e(gVar.d());
                strF = aVarE.f() != null ? aVarE.f() : null;
                if (aVarE.g() != null) {
                    urlN = n(aVarE.g());
                }
            } catch (IllegalArgumentException unused) {
                return h.a();
            }
        }
        try {
            b bVar = (b) h5.b.a(5, new a(urlN, nVarJ, strF), new h5.a() { // from class: com.google.android.datatransport.cct.b
                @Override // h5.a
                public final Object apply(Object obj) {
                    return this.f77237a.e((d.a) obj);
                }
            }, new c());
            int i10 = bVar.f77267a;
            if (i10 == 200) {
                return h.e(bVar.f77269c);
            }
            if (i10 < 500 && i10 != 404) {
                return i10 == 400 ? h.d() : h.a();
            }
            return h.f();
        } catch (IOException e10) {
            g5.a.f("CctTransportBackend", "Could not make request to the backend", e10);
            return h.f();
        }
    }

    d(Context context, com.google.android.datatransport.runtime.time.a aVar, com.google.android.datatransport.runtime.time.a aVar2) {
        this(context, aVar, aVar2, f77240j);
    }
}