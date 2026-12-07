package org.jsoup.helper;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.UncheckedIOException;
import java.net.CookieManager;
import java.net.CookieStore;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.IllegalCharsetNameException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import javax.net.ssl.SSLSocketFactory;
import org.jsoup.HttpStatusException;
import org.jsoup.UnsupportedMimeTypeException;
import org.jsoup.a;
import org.jsoup.helper.c;
import org.jsoup.internal.w;
import org.jsoup.parser.r;
import org.jsoup.parser.s;

/* JADX INFO: compiled from: HttpConnection.java */
/* JADX INFO: loaded from: classes7.dex */
public class d implements org.jsoup.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f116743k = 307;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private C1282d f116746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a.e f116747b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Object f116748c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    org.jsoup.helper.e f116749d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f116737e = "Content-Encoding";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f116738f = "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/137.0.0.0 Safari/537.36";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f116739g = "User-Agent";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f116740h = "Content-Type";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f116741i = "multipart/form-data";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f116742j = "application/x-www-form-urlencoded";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final String f116744l = "application/octet-stream";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Charset f116745m = Charset.forName("ISO-8859-1");

    /* JADX INFO: compiled from: HttpConnection.java */
    public static class c implements a.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f116755a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f116756b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private InputStream f116757c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f116758d;

        private c(String str, String str2) {
            k.p(str, "key");
            k.s(str2, "value");
            this.f116755a = str;
            this.f116756b = str2;
        }

        public static c e(String str, String str2) {
            return new c(str, str2);
        }

        public static c f(String str, String str2, InputStream inputStream) {
            c cVar = new c(str, str2);
            cVar.c(inputStream);
            return cVar;
        }

        @Override // org.jsoup.a.b
        public a.b contentType(String str) {
            k.n(str);
            this.f116758d = str;
            return this;
        }

        @Override // org.jsoup.a.b
        public boolean d() {
            return this.f116757c != null;
        }

        @Override // org.jsoup.a.b
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public c c(InputStream inputStream) {
            k.s(this.f116756b, "inputStream");
            this.f116757c = inputStream;
            return this;
        }

        @Override // org.jsoup.a.b
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public c b(String str) {
            k.p(str, "key");
            this.f116755a = str;
            return this;
        }

        @Override // org.jsoup.a.b
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public c a(String str) {
            k.s(str, "value");
            this.f116756b = str;
            return this;
        }

        @Override // org.jsoup.a.b
        public String key() {
            return this.f116755a;
        }

        @Override // org.jsoup.a.b
        public InputStream r0() {
            return this.f116757c;
        }

        @Override // org.jsoup.a.b
        public String s() {
            return this.f116758d;
        }

        public String toString() {
            return this.f116755a + "=" + this.f116756b;
        }

        @Override // org.jsoup.a.b
        public String value() {
            return this.f116756b;
        }
    }

    public static org.jsoup.a R(String str) {
        d dVar = new d();
        dVar.s(str);
        return dVar;
    }

    public static org.jsoup.a S(URL url) {
        d dVar = new d();
        dVar.i(url);
        return dVar;
    }

    static String T(String str) {
        return str.replace("\"", "%22");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean U(a.d dVar) {
        Iterator<a.b> it = dVar.o().iterator();
        while (it.hasNext()) {
            if (it.next().d()) {
                return true;
            }
        }
        return false;
    }

    @Override // org.jsoup.a
    public org.jsoup.a A(String str) {
        k.s(str, "referrer");
        this.f116746a.q("Referer", str);
        return this;
    }

    @Override // org.jsoup.a
    public org.jsoup.a B(Map<String, String> map) {
        k.s(map, "cookies");
        for (Map.Entry<String, String> entry : map.entrySet()) {
            this.f116746a.d(entry.getKey(), entry.getValue());
        }
        return this;
    }

    @Override // org.jsoup.a
    public org.jsoup.a C(String str, String str2, InputStream inputStream) {
        this.f116746a.O(c.f(str, str2, inputStream));
        return this;
    }

    @Override // org.jsoup.a
    public org.jsoup.a D(String... strArr) {
        k.s(strArr, "keyvals");
        k.k(strArr.length % 2 == 0, "Must supply an even number of key value pairs");
        for (int i10 = 0; i10 < strArr.length; i10 += 2) {
            String str = strArr[i10];
            String str2 = strArr[i10 + 1];
            k.o(str, "Data key must not be empty");
            k.r(str2, "Data value must not be null");
            this.f116746a.O(c.e(str, str2));
        }
        return this;
    }

    @Override // org.jsoup.a
    public a.e F() throws IOException {
        e eVarE0 = e.e0(this.f116746a);
        this.f116747b = eVarE0;
        return eVarE0;
    }

    @Override // org.jsoup.a
    public org.jsoup.a G(Map<String, String> map) {
        k.s(map, "data");
        for (Map.Entry<String, String> entry : map.entrySet()) {
            this.f116746a.O(c.e(entry.getKey(), entry.getValue()));
        }
        return this;
    }

    @Override // org.jsoup.a
    public org.jsoup.a H(Collection<a.b> collection) {
        k.s(collection, "data");
        Iterator<a.b> it = collection.iterator();
        while (it.hasNext()) {
            this.f116746a.O(it.next());
        }
        return this;
    }

    @Override // org.jsoup.a
    public org.jsoup.a I() {
        return new d(this.f116746a);
    }

    @Override // org.jsoup.a
    public org.jsoup.nodes.f J() throws IOException {
        this.f116746a.r(a.c.POST);
        F();
        k.q(this.f116747b);
        return this.f116747b.parse();
    }

    @Override // org.jsoup.a
    public org.jsoup.a L(String str) {
        k.s(str, "userAgent");
        this.f116746a.q("User-Agent", str);
        return this;
    }

    @Override // org.jsoup.a
    public org.jsoup.a M(a.d dVar) {
        this.f116746a = (C1282d) dVar;
        return this;
    }

    @Override // org.jsoup.a
    public org.jsoup.a N(a.e eVar) {
        this.f116747b = eVar;
        return this;
    }

    @Override // org.jsoup.a
    public a.b O(String str) {
        k.p(str, "key");
        for (a.b bVar : z().o()) {
            if (bVar.key().equals(str)) {
                return bVar;
            }
        }
        return null;
    }

    @Override // org.jsoup.a
    public org.jsoup.a a(Map<String, String> map) {
        k.s(map, "headers");
        for (Map.Entry<String, String> entry : map.entrySet()) {
            this.f116746a.q(entry.getKey(), entry.getValue());
        }
        return this;
    }

    @Override // org.jsoup.a
    public org.jsoup.a b(boolean z10) {
        this.f116746a.b(z10);
        return this;
    }

    @Override // org.jsoup.a
    public org.jsoup.a c(String str) {
        this.f116746a.c(str);
        return this;
    }

    @Override // org.jsoup.a
    public org.jsoup.a d(String str, String str2) {
        this.f116746a.d(str, str2);
        return this;
    }

    @Override // org.jsoup.a
    public org.jsoup.a e(int i10) {
        this.f116746a.e(i10);
        return this;
    }

    @Override // org.jsoup.a
    public org.jsoup.a f(SSLSocketFactory sSLSocketFactory) {
        this.f116746a.f(sSLSocketFactory);
        return this;
    }

    @Override // org.jsoup.a
    public org.jsoup.a g(Proxy proxy) {
        this.f116746a.g(proxy);
        return this;
    }

    @Override // org.jsoup.a
    public org.jsoup.nodes.f get() throws IOException {
        this.f116746a.r(a.c.GET);
        F();
        k.q(this.f116747b);
        return this.f116747b.parse();
    }

    @Override // org.jsoup.a
    public org.jsoup.a h(r rVar) {
        this.f116746a.h(rVar);
        return this;
    }

    @Override // org.jsoup.a
    public org.jsoup.a i(URL url) {
        this.f116746a.i(url);
        return this;
    }

    @Override // org.jsoup.a
    public org.jsoup.a j(InputStream inputStream) {
        this.f116746a.j(inputStream);
        return this;
    }

    @Override // org.jsoup.a
    public org.jsoup.a k(int i10) {
        this.f116746a.k(i10);
        return this;
    }

    @Override // org.jsoup.a
    public org.jsoup.a l(boolean z10) {
        this.f116746a.l(z10);
        return this;
    }

    @Override // org.jsoup.a
    public org.jsoup.a m(org.jsoup.helper.e eVar) {
        this.f116746a.m(eVar);
        return this;
    }

    @Override // org.jsoup.a
    public org.jsoup.a n(String str) {
        this.f116746a.n(str);
        return this;
    }

    @Override // org.jsoup.a
    public org.jsoup.a o(String str, String str2, InputStream inputStream, String str3) {
        C1282d c1282d = this.f116746a;
        c cVarF = c.f(str, str2, inputStream);
        cVarF.contentType(str3);
        c1282d.O(cVarF);
        return this;
    }

    @Override // org.jsoup.a
    public org.jsoup.a p(String str, String str2) {
        this.f116746a.O(c.e(str, str2));
        return this;
    }

    @Override // org.jsoup.a
    public org.jsoup.a q(String str, String str2) {
        this.f116746a.q(str, str2);
        return this;
    }

    @Override // org.jsoup.a
    public org.jsoup.a r(a.c cVar) {
        this.f116746a.r(cVar);
        return this;
    }

    @Override // org.jsoup.a
    public org.jsoup.a s(String str) {
        k.p(str, "url");
        try {
            this.f116746a.i(new URL(str));
            return this;
        } catch (MalformedURLException e10) {
            throw new IllegalArgumentException(String.format("The supplied URL, '%s', is malformed. Make sure it is an absolute URL, and starts with 'http://' or 'https://'. See https://jsoup.org/cookbook/extracting-data/working-with-urls", str), e10);
        }
    }

    @Override // org.jsoup.a
    public org.jsoup.a t(String str, int i10) {
        this.f116746a.t(str, i10);
        return this;
    }

    @Override // org.jsoup.a
    public org.jsoup.a u(boolean z10) {
        this.f116746a.u(z10);
        return this;
    }

    @Override // org.jsoup.a
    public a.e v() {
        a.e eVar = this.f116747b;
        if (eVar != null) {
            return eVar;
        }
        throw new IllegalArgumentException("You must execute the request before getting a response.");
    }

    @Override // org.jsoup.a
    public org.jsoup.a w(CookieStore cookieStore) {
        this.f116746a.f116773t = new CookieManager(cookieStore, null);
        return this;
    }

    @Override // org.jsoup.a
    public org.jsoup.a x(org.jsoup.c<a.e> cVar) {
        this.f116746a.f116775v = cVar;
        return this;
    }

    @Override // org.jsoup.a
    public CookieStore y() {
        return this.f116746a.f116773t.getCookieStore();
    }

    @Override // org.jsoup.a
    public a.d z() {
        return this.f116746a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: HttpConnection.java */
    static abstract class b<T extends a.InterfaceC1280a<T>> implements a.InterfaceC1280a<T> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final URL f116750e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        URL f116751a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        a.c f116752b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Map<String, List<String>> f116753c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Map<String, String> f116754d;

        static {
            try {
                f116750e = new URL("http://undefined/");
            } catch (MalformedURLException e10) {
                throw new IllegalStateException(e10);
            }
        }

        private List<String> b0(String str) {
            k.q(str);
            for (Map.Entry<String, List<String>> entry : this.f116753c.entrySet()) {
                if (str.equalsIgnoreCase(entry.getKey())) {
                    return entry.getValue();
                }
            }
            return Collections.EMPTY_LIST;
        }

        private Map.Entry<String, List<String>> c0(String str) {
            String strA = org.jsoup.internal.g.a(str);
            for (Map.Entry<String, List<String>> entry : this.f116753c.entrySet()) {
                if (org.jsoup.internal.g.a(entry.getKey()).equals(strA)) {
                    return entry;
                }
            }
            return null;
        }

        @Override // org.jsoup.a.InterfaceC1280a
        public String A(String str) {
            k.s(str, "name");
            List<String> listB0 = b0(str);
            if (listB0.isEmpty()) {
                return null;
            }
            return w.q(listB0, ", ");
        }

        @Override // org.jsoup.a.InterfaceC1280a
        public List<String> C(String str) {
            k.p(str, "name");
            return b0(str);
        }

        @Override // org.jsoup.a.InterfaceC1280a
        public boolean L(String str, String str2) {
            k.n(str);
            k.n(str2);
            Iterator<String> it = C(str).iterator();
            while (it.hasNext()) {
                if (str2.equalsIgnoreCase(it.next())) {
                    return true;
                }
            }
            return false;
        }

        @Override // org.jsoup.a.InterfaceC1280a
        public Map<String, String> P() {
            return this.f116754d;
        }

        @Override // org.jsoup.a.InterfaceC1280a
        public boolean R(String str) {
            k.p(str, "name");
            return this.f116754d.containsKey(str);
        }

        @Override // org.jsoup.a.InterfaceC1280a
        public boolean S(String str) {
            k.p(str, "name");
            return !b0(str).isEmpty();
        }

        @Override // org.jsoup.a.InterfaceC1280a
        public T V(String str) {
            k.p(str, "name");
            this.f116754d.remove(str);
            return this;
        }

        @Override // org.jsoup.a.InterfaceC1280a
        public Map<String, List<String>> W() {
            return this.f116753c;
        }

        @Override // org.jsoup.a.InterfaceC1280a
        public T addHeader(String str, String str2) {
            k.p(str, "name");
            if (str2 == null) {
                str2 = "";
            }
            List<String> listC = C(str);
            if (listC.isEmpty()) {
                listC = new ArrayList<>();
                this.f116753c.put(str, listC);
            }
            listC.add(str2);
            return this;
        }

        @Override // org.jsoup.a.InterfaceC1280a
        public T d(String str, String str2) {
            k.p(str, "name");
            k.s(str2, "value");
            this.f116754d.put(str, str2);
            return this;
        }

        @Override // org.jsoup.a.InterfaceC1280a
        public Map<String, String> headers() {
            LinkedHashMap linkedHashMap = new LinkedHashMap(this.f116753c.size());
            for (Map.Entry<String, List<String>> entry : this.f116753c.entrySet()) {
                String key = entry.getKey();
                List<String> value = entry.getValue();
                if (!value.isEmpty()) {
                    linkedHashMap.put(key, value.get(0));
                }
            }
            return linkedHashMap;
        }

        @Override // org.jsoup.a.InterfaceC1280a
        public T i(URL url) {
            k.s(url, "url");
            this.f116751a = new h(url).c();
            return this;
        }

        @Override // org.jsoup.a.InterfaceC1280a
        public a.c method() {
            return this.f116752b;
        }

        @Override // org.jsoup.a.InterfaceC1280a
        public T p(String str) {
            k.p(str, "name");
            Map.Entry<String, List<String>> entryC0 = c0(str);
            if (entryC0 != null) {
                this.f116753c.remove(entryC0.getKey());
            }
            return this;
        }

        @Override // org.jsoup.a.InterfaceC1280a
        public T q(String str, String str2) {
            k.p(str, "name");
            p(str);
            addHeader(str, str2);
            return this;
        }

        @Override // org.jsoup.a.InterfaceC1280a
        public T r(a.c cVar) {
            k.s(cVar, "method");
            this.f116752b = cVar;
            return this;
        }

        @Override // org.jsoup.a.InterfaceC1280a
        public URL w() {
            URL url = this.f116751a;
            if (url != f116750e) {
                return url;
            }
            throw new IllegalArgumentException("URL not set. Make sure to call #url(...) before executing the request.");
        }

        @Override // org.jsoup.a.InterfaceC1280a
        public String x(String str) {
            k.p(str, "name");
            return this.f116754d.get(str);
        }

        private b() {
            this.f116751a = f116750e;
            this.f116752b = a.c.GET;
            this.f116753c = new LinkedHashMap();
            this.f116754d = new LinkedHashMap();
        }

        private b(b<T> bVar) {
            this.f116751a = f116750e;
            this.f116752b = a.c.GET;
            this.f116751a = bVar.f116751a;
            this.f116752b = bVar.f116752b;
            this.f116753c = new LinkedHashMap();
            for (Map.Entry<String, List<String>> entry : bVar.f116753c.entrySet()) {
                this.f116753c.put(entry.getKey(), new ArrayList(entry.getValue()));
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            this.f116754d = linkedHashMap;
            linkedHashMap.putAll(bVar.f116754d);
        }
    }

    public d() {
        C1282d c1282d = new C1282d();
        this.f116746a = c1282d;
        c1282d.f116759f = this;
    }

    d(C1282d c1282d) {
        this.f116746a = new C1282d(c1282d);
    }

    private d(C1282d c1282d, e eVar) {
        this.f116746a = c1282d;
        this.f116747b = eVar;
    }

    /* JADX INFO: compiled from: HttpConnection.java */
    public static class e extends b<a.e> implements a.e {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static final int f116777r = 20;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final String f116778s = "Location";

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static final Pattern f116779t = Pattern.compile("(\\w+)/\\w*\\+?xml.*");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f116780f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        String f116781g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private ByteBuffer f116782h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private org.jsoup.internal.a f116783i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        g f116784j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private String f116785k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        String f116786l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f116787m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f116788n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f116789o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f116790p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final C1282d f116791q;

        e() {
            super();
            this.f116788n = false;
            this.f116789o = false;
            this.f116790p = 0;
            this.f116780f = 400;
            this.f116781g = "Request not made";
            this.f116791q = new C1282d();
            this.f116786l = null;
        }

        static e e0(C1282d c1282d) throws IOException {
            return f0(c1282d, null);
        }

        /* JADX WARN: Removed duplicated region for block: B:81:0x019e A[Catch: all -> 0x00ac, IOException -> 0x00af, TryCatch #1 {IOException -> 0x00af, blocks: (B:24:0x0085, B:26:0x008b, B:28:0x0091, B:30:0x0097, B:35:0x00b3, B:37:0x00c2, B:39:0x00cb, B:40:0x00cf, B:45:0x00ef, B:51:0x00ff, B:53:0x0103, B:55:0x0109, B:57:0x0111, B:60:0x011e, B:61:0x012d, B:63:0x0130, B:65:0x013c, B:67:0x0142, B:68:0x0149, B:70:0x0155, B:72:0x015d, B:74:0x0169, B:79:0x0183, B:81:0x019e, B:76:0x0170, B:78:0x0178, B:82:0x01aa, B:49:0x00f9, B:88:0x01c3, B:89:0x01d4), top: B:100:0x0085 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        static e f0(C1282d c1282d, e eVar) throws IOException {
            e eVarA;
            InputStream inflaterInputStream;
            k.k(c1282d.f116776w.tryLock(), "Multiple threads were detected trying to execute the same request concurrently. Make sure to use Connection#newRequest() and do not share an executing request between threads.");
            URL urlW = c1282d.w();
            k.r(urlW, "URL must be specified to connect");
            String protocol = urlW.getProtocol();
            if (!protocol.equals("http") && !protocol.equals("https")) {
                throw new MalformedURLException("Only http & https protocols supported");
            }
            boolean zB = c1282d.method().b();
            boolean z10 = c1282d.f116765l != null;
            if (!zB) {
                k.i(z10, "Cannot set a request body for HTTP method " + c1282d.method());
            }
            if (!c1282d.o().isEmpty() && (!zB || z10)) {
                n0(c1282d);
            } else if (zB) {
                o0(c1282d);
            }
            long jNanoTime = System.nanoTime();
            g gVarA = f.a(c1282d, eVar);
            e eVar2 = null;
            try {
                try {
                    eVarA = gVarA.a();
                } catch (IOException e10) {
                    e = e10;
                }
                try {
                    if (super.S("Location") && c1282d.y()) {
                        if (eVarA.f116780f != 307) {
                            c1282d.r(a.c.GET);
                            c1282d.o().clear();
                            c1282d.c(null);
                            c1282d.p("Content-Type");
                        }
                        String strA = super.A("Location");
                        k.q(strA);
                        if (strA.startsWith("http:/") && strA.charAt(6) != '/') {
                            strA = strA.substring(6);
                        }
                        c1282d.i(w.A(c1282d.w(), strA));
                        e eVarF0 = f0(c1282d, eVarA);
                        c1282d.f116776w.unlock();
                        if (c1282d.f116774u != null) {
                            org.jsoup.helper.a.f116719d.remove();
                        }
                        return eVarF0;
                    }
                    int i10 = eVarA.f116780f;
                    if ((i10 < 200 || i10 >= 400) && !c1282d.H()) {
                        throw new HttpStatusException("HTTP error fetching URL", eVarA.f116780f, c1282d.w().toString());
                    }
                    String str = eVarA.f116786l;
                    if (str != null && !c1282d.U() && !str.startsWith("text/") && !f116779t.matcher(str).matches()) {
                        throw new UnsupportedMimeTypeException("Unhandled content type. Must be text/*, */xml, or */*+xml", str, c1282d.w().toString());
                    }
                    if (str != null && f116779t.matcher(str).matches() && !c1282d.f116770q) {
                        c1282d.h(r.y());
                    }
                    eVarA.f116785k = org.jsoup.helper.c.e(eVarA.f116786l);
                    if (eVarA.f116787m == 0 || c1282d.method() == a.c.HEAD) {
                        eVarA.f116782h = ByteBuffer.allocate(0);
                    } else {
                        InputStream inputStreamB = gVarA.b();
                        if (super.L("Content-Encoding", "gzip")) {
                            inflaterInputStream = new GZIPInputStream(inputStreamB);
                        } else {
                            if (super.L("Content-Encoding", "deflate")) {
                                inflaterInputStream = new InflaterInputStream(inputStreamB, new Inflater(true));
                            }
                            eVarA.f116783i = org.jsoup.internal.a.p(inputStreamB, 8192, c1282d.G()).k(jNanoTime, c1282d.I());
                            if (c1282d.f116775v != null) {
                                eVarA.f116783i.h(eVarA.f116787m, c1282d.f116775v, eVarA);
                            }
                        }
                        inputStreamB = inflaterInputStream;
                        eVarA.f116783i = org.jsoup.internal.a.p(inputStreamB, 8192, c1282d.G()).k(jNanoTime, c1282d.I());
                        if (c1282d.f116775v != null) {
                        }
                    }
                    c1282d.f116776w.unlock();
                    if (c1282d.f116774u != null) {
                        org.jsoup.helper.a.f116719d.remove();
                    }
                    eVarA.f116788n = true;
                    return eVarA;
                } catch (IOException e11) {
                    e = e11;
                    eVar2 = eVarA;
                    if (eVar2 != null) {
                        eVar2.m0();
                    }
                    throw e;
                }
            } catch (Throwable th) {
                c1282d.f116776w.unlock();
                if (c1282d.f116774u != null) {
                    org.jsoup.helper.a.f116719d.remove();
                }
                throw th;
            }
        }

        static String g0(String str) {
            if (str == null || !StandardCharsets.ISO_8859_1.newEncoder().canEncode(str)) {
                return str;
            }
            byte[] bytes = str.getBytes(d.f116745m);
            return h0(bytes) ? new String(bytes, org.jsoup.helper.c.f116728b) : str;
        }

        private static boolean h0(byte[] bArr) {
            int i10;
            int i11 = (bArr.length >= 3 && (bArr[0] & 255) == 239 && (bArr[1] & 255) == 187 && (bArr[2] & 255) == 191) ? 3 : 0;
            int length = bArr.length;
            boolean z10 = false;
            while (i11 < length) {
                byte b10 = bArr[i11];
                if ((b10 & 128) != 0) {
                    if ((b10 & 224) == 192) {
                        i10 = i11 + 1;
                    } else if ((b10 & 240) == 224) {
                        i10 = i11 + 2;
                    } else {
                        if ((b10 & 248) != 240) {
                            return false;
                        }
                        i10 = i11 + 3;
                    }
                    if (i10 >= bArr.length) {
                        return false;
                    }
                    while (i11 < i10) {
                        i11++;
                        if ((bArr[i11] & 192) != 128) {
                            return false;
                        }
                    }
                    z10 = true;
                }
                i11++;
            }
            return z10;
        }

        private org.jsoup.internal.a i0() {
            k.k(this.f116788n, "Request must be executed (with .execute(), .get(), or .post() before parsing response");
            org.jsoup.internal.a aVarO = this.f116783i;
            if (this.f116782h != null) {
                aVarO = org.jsoup.internal.a.o(new ByteArrayInputStream(this.f116782h.array(), 0, this.f116782h.limit()), 0);
                this.f116789o = false;
            }
            k.i(this.f116789o, "Input stream already read and parsed, cannot re-read.");
            k.q(aVarO);
            this.f116789o = true;
            return aVarO;
        }

        private void l0() {
            try {
                K();
            } catch (IOException e10) {
                throw new UncheckedIOException(e10);
            }
        }

        private void m0() {
            org.jsoup.internal.a aVar = this.f116783i;
            if (aVar != null) {
                try {
                    aVar.close();
                } catch (IOException unused) {
                } catch (Throwable th) {
                    this.f116783i = null;
                    throw th;
                }
                this.f116783i = null;
            }
            g gVar = this.f116784j;
            if (gVar != null) {
                gVar.c();
            }
        }

        private static void n0(a.d dVar) throws IOException {
            h hVar = new h(dVar.w());
            for (a.b bVar : dVar.o()) {
                k.i(bVar.d(), "InputStream data not supported in URL query string.");
                hVar.a(bVar);
            }
            dVar.i(hVar.c());
            dVar.o().clear();
        }

        private static void o0(C1282d c1282d) {
            String strL;
            String strA = c1282d.A("Content-Type");
            if (strA != null) {
                if (!strA.contains("multipart/form-data") || strA.contains("boundary")) {
                    strL = null;
                } else {
                    strL = org.jsoup.helper.c.l();
                    c1282d.q("Content-Type", "multipart/form-data; boundary=" + strL);
                }
            } else if (d.U(c1282d)) {
                strL = org.jsoup.helper.c.l();
                c1282d.q("Content-Type", "multipart/form-data; boundary=" + strL);
            } else {
                c1282d.q("Content-Type", "application/x-www-form-urlencoded; charset=" + c1282d.J());
                strL = null;
            }
            c1282d.f116766m = strL;
        }

        static void p0(C1282d c1282d, OutputStream outputStream) throws IOException {
            Collection<a.b> collectionO = c1282d.o();
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, c1282d.J()));
            String str = c1282d.f116766m;
            if (str != null) {
                for (a.b bVar : collectionO) {
                    bufferedWriter.write("--");
                    bufferedWriter.write(str);
                    bufferedWriter.write("\r\n");
                    bufferedWriter.write("Content-Disposition: form-data; name=\"");
                    bufferedWriter.write(d.T(bVar.key()));
                    bufferedWriter.write("\"");
                    InputStream inputStreamR0 = bVar.r0();
                    if (inputStreamR0 != null) {
                        bufferedWriter.write("; filename=\"");
                        bufferedWriter.write(d.T(bVar.value()));
                        bufferedWriter.write("\"\r\nContent-Type: ");
                        String strS = bVar.s();
                        if (strS == null) {
                            strS = "application/octet-stream";
                        }
                        bufferedWriter.write(strS);
                        bufferedWriter.write("\r\n\r\n");
                        bufferedWriter.flush();
                        org.jsoup.helper.c.a(inputStreamR0, outputStream);
                        outputStream.flush();
                    } else {
                        bufferedWriter.write("\r\n\r\n");
                        bufferedWriter.write(bVar.value());
                    }
                    bufferedWriter.write("\r\n");
                }
                bufferedWriter.write("--");
                bufferedWriter.write(str);
                bufferedWriter.write("--");
            } else if (c1282d.f116765l == null) {
                boolean z10 = true;
                for (a.b bVar2 : collectionO) {
                    if (z10) {
                        z10 = false;
                    } else {
                        bufferedWriter.append('&');
                    }
                    bufferedWriter.write(URLEncoder.encode(bVar2.key(), c1282d.J()));
                    bufferedWriter.write(61);
                    bufferedWriter.write(URLEncoder.encode(bVar2.value(), c1282d.J()));
                }
            } else if (c1282d.f116765l instanceof String) {
                bufferedWriter.write((String) c1282d.f116765l);
            } else {
                if (!(c1282d.f116765l instanceof InputStream)) {
                    throw new IllegalStateException();
                }
                org.jsoup.helper.c.a((InputStream) c1282d.f116765l, outputStream);
                outputStream.flush();
            }
            bufferedWriter.close();
        }

        @Override // org.jsoup.helper.d.b, org.jsoup.a.InterfaceC1280a
        public /* bridge */ /* synthetic */ String A(String str) {
            return super.A(str);
        }

        @Override // org.jsoup.helper.d.b, org.jsoup.a.InterfaceC1280a
        public /* bridge */ /* synthetic */ List C(String str) {
            return super.C(str);
        }

        @Override // org.jsoup.a.e
        public int E() {
            return this.f116780f;
        }

        @Override // org.jsoup.a.e
        public a.e K() throws IOException {
            k.k(this.f116788n, "Request must be executed (with .execute(), .get(), or .post() before getting response body");
            if (this.f116783i == null || this.f116782h != null) {
                return this;
            }
            k.i(this.f116789o, "Request has already been read (with .parse())");
            try {
                this.f116782h = org.jsoup.helper.c.p(this.f116783i, this.f116791q.G());
                return this;
            } finally {
                this.f116789o = true;
                m0();
            }
        }

        @Override // org.jsoup.helper.d.b, org.jsoup.a.InterfaceC1280a
        public /* bridge */ /* synthetic */ boolean L(String str, String str2) {
            return super.L(str, str2);
        }

        @Override // org.jsoup.helper.d.b, org.jsoup.a.InterfaceC1280a
        public Map P() {
            return this.f116754d;
        }

        @Override // org.jsoup.a.e
        public s Q() throws IOException {
            org.jsoup.internal.a aVarI0 = i0();
            String externalForm = this.f116751a.toExternalForm();
            c.a aVarB = org.jsoup.helper.c.b(aVarI0, this.f116785k, externalForm, this.f116791q.a0());
            s sVar = new s(this.f116791q.a0());
            sVar.i(new BufferedReader(new InputStreamReader(aVarI0, aVarB.f116734a)), externalForm);
            sVar.f().s4(new d(this.f116791q, this));
            this.f116785k = aVarB.f116734a.name();
            return sVar;
        }

        @Override // org.jsoup.helper.d.b, org.jsoup.a.InterfaceC1280a
        public /* bridge */ /* synthetic */ boolean R(String str) {
            return super.R(str);
        }

        @Override // org.jsoup.helper.d.b, org.jsoup.a.InterfaceC1280a
        public /* bridge */ /* synthetic */ boolean S(String str) {
            return super.S(str);
        }

        @Override // org.jsoup.a.e
        public String T() {
            return this.f116785k;
        }

        @Override // org.jsoup.helper.d.b, org.jsoup.a.InterfaceC1280a
        public /* bridge */ /* synthetic */ a.InterfaceC1280a V(String str) {
            super.V(str);
            return this;
        }

        @Override // org.jsoup.helper.d.b, org.jsoup.a.InterfaceC1280a
        public Map W() {
            return this.f116753c;
        }

        @Override // org.jsoup.a.e
        public a.e X() {
            l0();
            return this;
        }

        @Override // org.jsoup.a.e
        public String Y() {
            return this.f116781g;
        }

        @Override // org.jsoup.a.e
        public byte[] Z() {
            l0();
            k.q(this.f116782h);
            k.j(this.f116782h.hasArray());
            byte[] bArrArray = this.f116782h.array();
            int iArrayOffset = this.f116782h.arrayOffset();
            int iLimit = this.f116782h.limit();
            if (iArrayOffset == 0 && iLimit == bArrArray.length) {
                return bArrArray;
            }
            byte[] bArr = new byte[iLimit];
            System.arraycopy(bArrArray, iArrayOffset, bArr, 0, iLimit);
            return bArr;
        }

        @Override // org.jsoup.a.e
        public String a() {
            l0();
            k.q(this.f116782h);
            String str = this.f116785k;
            String string = (str == null ? org.jsoup.helper.c.f116728b : Charset.forName(str)).decode(this.f116782h).toString();
            this.f116782h.rewind();
            return string;
        }

        @Override // org.jsoup.helper.d.b, org.jsoup.a.InterfaceC1280a
        public /* bridge */ /* synthetic */ a.InterfaceC1280a addHeader(String str, String str2) {
            super.addHeader(str, str2);
            return this;
        }

        @Override // org.jsoup.helper.d.b, org.jsoup.a.InterfaceC1280a
        public /* bridge */ /* synthetic */ a.InterfaceC1280a d(String str, String str2) {
            super.d(str, str2);
            return this;
        }

        @Override // org.jsoup.a.e
        /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
        public e B(String str) {
            this.f116785k = str;
            return this;
        }

        @Override // org.jsoup.helper.d.b, org.jsoup.a.InterfaceC1280a
        public /* bridge */ /* synthetic */ Map headers() {
            return super.headers();
        }

        @Override // org.jsoup.helper.d.b, org.jsoup.a.InterfaceC1280a
        public /* bridge */ /* synthetic */ a.InterfaceC1280a i(URL url) {
            super.i(url);
            return this;
        }

        void j0(Map<String, List<String>> map, e eVar) throws IOException {
            k0(map);
            org.jsoup.helper.b.e(this.f116791q, this, this.f116751a, map);
            if (eVar != null) {
                for (Map.Entry entry : eVar.P().entrySet()) {
                    if (!R((String) entry.getKey())) {
                        d((String) entry.getKey(), (String) entry.getValue());
                    }
                }
                eVar.m0();
                int i10 = eVar.f116790p + 1;
                this.f116790p = i10;
                if (i10 >= 20) {
                    throw new IOException(String.format("Too many redirects occurred trying to load URL %s", eVar.w()));
                }
            }
        }

        void k0(Map<String, List<String>> map) {
            for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key != null) {
                    Iterator<String> it = entry.getValue().iterator();
                    while (it.hasNext()) {
                        addHeader(key, g0(it.next()));
                    }
                }
            }
        }

        @Override // org.jsoup.helper.d.b, org.jsoup.a.InterfaceC1280a
        public a.c method() {
            return this.f116752b;
        }

        @Override // org.jsoup.helper.d.b, org.jsoup.a.InterfaceC1280a
        public /* bridge */ /* synthetic */ a.InterfaceC1280a p(String str) {
            super.p(str);
            return this;
        }

        @Override // org.jsoup.a.e
        public org.jsoup.nodes.f parse() throws IOException {
            org.jsoup.nodes.f fVarO = org.jsoup.helper.c.o(i0(), this.f116785k, this.f116751a.toExternalForm(), this.f116791q.a0());
            fVarO.s4(new d(this.f116791q, this));
            this.f116785k = fVarO.E4().a().name();
            m0();
            return fVarO;
        }

        @Override // org.jsoup.helper.d.b, org.jsoup.a.InterfaceC1280a
        public /* bridge */ /* synthetic */ a.InterfaceC1280a q(String str, String str2) {
            super.q(str, str2);
            return this;
        }

        @Override // org.jsoup.helper.d.b, org.jsoup.a.InterfaceC1280a
        public /* bridge */ /* synthetic */ a.InterfaceC1280a r(a.c cVar) {
            super.r(cVar);
            return this;
        }

        @Override // org.jsoup.a.e
        public String s() {
            return this.f116786l;
        }

        @Override // org.jsoup.a.e
        public BufferedInputStream v() {
            k.k(this.f116788n, "Request must be executed (with .execute(), .get(), or .post() before getting response body");
            if (this.f116782h != null) {
                return new BufferedInputStream(new ByteArrayInputStream(this.f116782h.array(), 0, this.f116782h.limit()), 8192);
            }
            k.i(this.f116789o, "Request has already been read");
            k.q(this.f116783i);
            this.f116789o = true;
            return this.f116783i.e();
        }

        @Override // org.jsoup.helper.d.b, org.jsoup.a.InterfaceC1280a
        public /* bridge */ /* synthetic */ URL w() {
            return super.w();
        }

        @Override // org.jsoup.helper.d.b, org.jsoup.a.InterfaceC1280a
        public /* bridge */ /* synthetic */ String x(String str) {
            return super.x(str);
        }

        @Override // org.jsoup.a.e
        public String z() throws IOException {
            K();
            return a();
        }

        e(C1282d c1282d) {
            super();
            this.f116788n = false;
            this.f116789o = false;
            this.f116790p = 0;
            this.f116791q = c1282d;
        }
    }

    /* JADX INFO: renamed from: org.jsoup.helper.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HttpConnection.java */
    public static class C1282d extends b<a.d> implements a.d {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        d f116759f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Proxy f116760g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f116761h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f116762i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f116763j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final Collection<a.b> f116764k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private Object f116765l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        String f116766m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f116767n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f116768o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private r f116769p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private boolean f116770q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private String f116771r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private SSLSocketFactory f116772s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private CookieManager f116773t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        org.jsoup.helper.e f116774u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private org.jsoup.c<a.e> f116775v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final ReentrantLock f116776w;

        static {
            System.setProperty("sun.net.http.allowRestrictedHeaders", "true");
        }

        C1282d() {
            super();
            this.f116765l = null;
            this.f116767n = false;
            this.f116768o = false;
            this.f116770q = false;
            this.f116771r = org.jsoup.helper.c.f116729c;
            this.f116776w = new ReentrantLock();
            this.f116761h = 30000;
            this.f116762i = 2097152;
            this.f116763j = true;
            this.f116764k = new ArrayList();
            this.f116752b = a.c.GET;
            addHeader("Accept-Encoding", "gzip");
            addHeader("User-Agent", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/137.0.0.0 Safari/537.36");
            this.f116769p = r.e();
            this.f116773t = new CookieManager();
        }

        @Override // org.jsoup.helper.d.b, org.jsoup.a.InterfaceC1280a
        public /* bridge */ /* synthetic */ String A(String str) {
            return super.A(str);
        }

        @Override // org.jsoup.helper.d.b, org.jsoup.a.InterfaceC1280a
        public /* bridge */ /* synthetic */ List C(String str) {
            return super.C(str);
        }

        @Override // org.jsoup.a.d
        public org.jsoup.helper.e D() {
            return this.f116774u;
        }

        @Override // org.jsoup.a.d
        public String F() {
            Object obj = this.f116765l;
            if (obj instanceof String) {
                return (String) obj;
            }
            return null;
        }

        @Override // org.jsoup.a.d
        public int G() {
            return this.f116762i;
        }

        @Override // org.jsoup.a.d
        public boolean H() {
            return this.f116767n;
        }

        @Override // org.jsoup.a.d
        public int I() {
            return this.f116761h;
        }

        @Override // org.jsoup.a.d
        public String J() {
            return this.f116771r;
        }

        @Override // org.jsoup.helper.d.b, org.jsoup.a.InterfaceC1280a
        public /* bridge */ /* synthetic */ boolean L(String str, String str2) {
            return super.L(str, str2);
        }

        @Override // org.jsoup.a.d
        public SSLSocketFactory M() {
            return this.f116772s;
        }

        @Override // org.jsoup.a.d
        public Proxy N() {
            return this.f116760g;
        }

        @Override // org.jsoup.helper.d.b, org.jsoup.a.InterfaceC1280a
        public Map P() {
            return this.f116754d;
        }

        @Override // org.jsoup.helper.d.b, org.jsoup.a.InterfaceC1280a
        public /* bridge */ /* synthetic */ boolean R(String str) {
            return super.R(str);
        }

        @Override // org.jsoup.helper.d.b, org.jsoup.a.InterfaceC1280a
        public /* bridge */ /* synthetic */ boolean S(String str) {
            return super.S(str);
        }

        @Override // org.jsoup.a.d
        public boolean U() {
            return this.f116768o;
        }

        @Override // org.jsoup.helper.d.b, org.jsoup.a.InterfaceC1280a
        public /* bridge */ /* synthetic */ a.InterfaceC1280a V(String str) {
            super.V(str);
            return this;
        }

        @Override // org.jsoup.helper.d.b, org.jsoup.a.InterfaceC1280a
        public Map W() {
            return this.f116753c;
        }

        @Override // org.jsoup.a.d
        public r a0() {
            return this.f116769p;
        }

        @Override // org.jsoup.helper.d.b, org.jsoup.a.InterfaceC1280a
        public /* bridge */ /* synthetic */ a.InterfaceC1280a addHeader(String str, String str2) {
            super.addHeader(str, str2);
            return this;
        }

        @Override // org.jsoup.a.d
        public a.d b(boolean z10) {
            this.f116763j = z10;
            return this;
        }

        @Override // org.jsoup.a.d
        public a.d c(String str) {
            this.f116765l = str;
            return this;
        }

        @Override // org.jsoup.helper.d.b, org.jsoup.a.InterfaceC1280a
        public /* bridge */ /* synthetic */ a.InterfaceC1280a d(String str, String str2) {
            super.d(str, str2);
            return this;
        }

        @Override // org.jsoup.a.d
        public void f(SSLSocketFactory sSLSocketFactory) {
            this.f116772s = sSLSocketFactory;
        }

        @Override // org.jsoup.helper.d.b, org.jsoup.a.InterfaceC1280a
        public /* bridge */ /* synthetic */ Map headers() {
            return super.headers();
        }

        @Override // org.jsoup.helper.d.b, org.jsoup.a.InterfaceC1280a
        public /* bridge */ /* synthetic */ a.InterfaceC1280a i(URL url) {
            super.i(url);
            return this;
        }

        @Override // org.jsoup.a.d
        public a.d j(InputStream inputStream) {
            this.f116765l = inputStream;
            return this;
        }

        @Override // org.jsoup.a.d
        public a.d k(int i10) {
            k.k(i10 >= 0, "maxSize must be 0 (unlimited) or larger");
            this.f116762i = i10;
            return this;
        }

        CookieManager k0() {
            return this.f116773t;
        }

        @Override // org.jsoup.a.d
        public a.d l(boolean z10) {
            this.f116767n = z10;
            return this;
        }

        @Override // org.jsoup.a.d
        /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
        public C1282d O(a.b bVar) {
            k.s(bVar, "keyval");
            this.f116764k.add(bVar);
            return this;
        }

        @Override // org.jsoup.a.d
        public a.d m(org.jsoup.helper.e eVar) {
            this.f116774u = eVar;
            return this;
        }

        @Override // org.jsoup.a.d
        /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
        public C1282d h(r rVar) {
            this.f116769p = rVar;
            this.f116770q = true;
            return this;
        }

        @Override // org.jsoup.helper.d.b, org.jsoup.a.InterfaceC1280a
        public a.c method() {
            return this.f116752b;
        }

        @Override // org.jsoup.a.d
        public a.d n(String str) {
            k.s(str, "charset");
            if (!Charset.isSupported(str)) {
                throw new IllegalCharsetNameException(str);
            }
            this.f116771r = str;
            return this;
        }

        @Override // org.jsoup.a.d
        /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
        public C1282d t(String str, int i10) {
            this.f116760g = new Proxy(Proxy.Type.HTTP, InetSocketAddress.createUnresolved(str, i10));
            return this;
        }

        @Override // org.jsoup.a.d
        public Collection<a.b> o() {
            return this.f116764k;
        }

        @Override // org.jsoup.a.d
        /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
        public C1282d g(Proxy proxy) {
            this.f116760g = proxy;
            return this;
        }

        @Override // org.jsoup.helper.d.b, org.jsoup.a.InterfaceC1280a
        public /* bridge */ /* synthetic */ a.InterfaceC1280a p(String str) {
            super.p(str);
            return this;
        }

        @Override // org.jsoup.a.d
        /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
        public C1282d e(int i10) {
            k.k(i10 >= 0, "Timeout milliseconds must be 0 (infinite) or greater");
            this.f116761h = i10;
            return this;
        }

        @Override // org.jsoup.helper.d.b, org.jsoup.a.InterfaceC1280a
        public /* bridge */ /* synthetic */ a.InterfaceC1280a q(String str, String str2) {
            super.q(str, str2);
            return this;
        }

        @Override // org.jsoup.helper.d.b, org.jsoup.a.InterfaceC1280a
        public /* bridge */ /* synthetic */ a.InterfaceC1280a r(a.c cVar) {
            super.r(cVar);
            return this;
        }

        @Override // org.jsoup.a.d
        public a.d u(boolean z10) {
            this.f116768o = z10;
            return this;
        }

        @Override // org.jsoup.helper.d.b, org.jsoup.a.InterfaceC1280a
        public /* bridge */ /* synthetic */ URL w() {
            return super.w();
        }

        @Override // org.jsoup.helper.d.b, org.jsoup.a.InterfaceC1280a
        public /* bridge */ /* synthetic */ String x(String str) {
            return super.x(str);
        }

        @Override // org.jsoup.a.d
        public boolean y() {
            return this.f116763j;
        }

        C1282d(C1282d c1282d) {
            super(c1282d);
            this.f116765l = null;
            this.f116767n = false;
            this.f116768o = false;
            this.f116770q = false;
            this.f116771r = org.jsoup.helper.c.f116729c;
            this.f116776w = new ReentrantLock();
            this.f116759f = c1282d.f116759f;
            this.f116760g = c1282d.f116760g;
            this.f116771r = c1282d.f116771r;
            this.f116761h = c1282d.f116761h;
            this.f116762i = c1282d.f116762i;
            this.f116763j = c1282d.f116763j;
            this.f116764k = new ArrayList();
            this.f116767n = c1282d.f116767n;
            this.f116768o = c1282d.f116768o;
            this.f116769p = c1282d.f116769p.h();
            this.f116770q = c1282d.f116770q;
            this.f116772s = c1282d.f116772s;
            this.f116773t = c1282d.f116773t;
            this.f116774u = c1282d.f116774u;
            this.f116775v = c1282d.f116775v;
        }
    }
}