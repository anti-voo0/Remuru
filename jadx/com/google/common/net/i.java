package com.google.common.net;

import com.google.common.base.a0;
import com.google.common.base.b0;
import com.google.common.base.e0;
import com.google.common.base.j0;
import com.google.common.collect.a8;
import com.google.common.collect.j8;
import com.google.common.collect.l6;
import com.google.common.collect.m8;
import com.google.common.collect.mb;
import com.google.common.collect.s6;
import com.google.common.collect.y6;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MediaType.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.net.a
@y5.j
@com.google.common.annotations.b
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f84562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f84563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l6<String, String> f84564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @z5.b
    @tb.a
    private String f84565d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @z5.b
    private int f84566e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @z5.b
    @tb.a
    private e0<Charset> f84567f;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f84529p = "video";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f84532q = "font";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f84535r = "*";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f84502g = "charset";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f84517l = "application";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f84520m = "audio";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f84523n = "image";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f84526o = "text";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final l6<String, String> f84505h = l6.W("charset", com.google.common.base.c.g(StandardCharsets.UTF_8.name()));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final com.google.common.base.e f84508i = com.google.common.base.e.f().b(com.google.common.base.e.v().F()).b(com.google.common.base.e.s(StringUtil.SPACE)).b(com.google.common.base.e.d("()<>@,;:\\\"/[]?=").F());

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final com.google.common.base.e f84511j = com.google.common.base.e.f().b(com.google.common.base.e.d("\"\\\r").F());

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final com.google.common.base.e f84514k = com.google.common.base.e.d(" \t\r\n");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final Map<i, i> f84538s = new HashMap();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final i f84541t = j("*", "*");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final i f84544u = j("text", "*");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final i f84547v = j("image", "*");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final i f84550w = j("audio", "*");

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final i f84553x = j("video", "*");

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final i f84556y = j("application", "*");

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final i f84559z = j("font", "*");
    public static final i A = k("text", "cache-manifest");
    public static final i B = k("text", "css");
    public static final i C = k("text", "csv");
    public static final i D = k("text", "html");
    public static final i E = k("text", "calendar");
    public static final i F = k("text", "markdown");
    public static final i G = k("text", "plain");
    public static final i H = k("text", "javascript");
    public static final i I = k("text", "tab-separated-values");
    public static final i J = k("text", "vcard");
    public static final i K = k("text", "vnd.wap.wml");
    public static final i L = k("text", "xml");
    public static final i M = k("text", "vtt");
    public static final i N = j("image", "bmp");
    public static final i O = j("image", "x-canon-crw");
    public static final i P = j("image", "gif");
    public static final i Q = j("image", "vnd.microsoft.icon");
    public static final i R = j("image", "jpeg");
    public static final i S = j("image", "png");
    public static final i T = j("image", "vnd.adobe.photoshop");
    public static final i U = k("image", "svg+xml");
    public static final i V = j("image", "tiff");
    public static final i W = j("image", "webp");
    public static final i X = j("image", "heif");
    public static final i Y = j("image", "jp2");
    public static final i Z = j("audio", "mp4");

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final i f84490a0 = j("audio", "mpeg");

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final i f84492b0 = j("audio", "ogg");

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final i f84494c0 = j("audio", "webm");

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final i f84496d0 = j("audio", "l16");

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final i f84498e0 = j("audio", "l24");

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final i f84500f0 = j("audio", "basic");

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final i f84503g0 = j("audio", "aac");

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final i f84506h0 = j("audio", "vorbis");

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final i f84509i0 = j("audio", "x-ms-wma");

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final i f84512j0 = j("audio", "x-ms-wax");

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final i f84515k0 = j("audio", "vnd.rn-realaudio");

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final i f84518l0 = j("audio", "vnd.wave");

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final i f84521m0 = j("video", "mp4");

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final i f84524n0 = j("video", "mpeg");

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final i f84527o0 = j("video", "ogg");

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final i f84530p0 = j("video", "quicktime");

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final i f84533q0 = j("video", "webm");

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final i f84536r0 = j("video", "x-ms-wmv");

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final i f84539s0 = j("video", "x-flv");

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static final i f84542t0 = j("video", "3gpp");

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static final i f84545u0 = j("video", "3gpp2");

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static final i f84548v0 = k("application", "xml");

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static final i f84551w0 = k("application", "atom+xml");

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public static final i f84554x0 = j("application", "x-bzip2");

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public static final i f84557y0 = k("application", "dart");

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public static final i f84560z0 = j("application", "vnd.apple.pkpass");
    public static final i A0 = j("application", "vnd.ms-fontobject");
    public static final i B0 = j("application", "epub+zip");
    public static final i C0 = j("application", "x-www-form-urlencoded");
    public static final i D0 = j("application", "pkcs12");
    public static final i E0 = j("application", "binary");
    public static final i F0 = j("application", "geo+json");
    public static final i G0 = j("application", "x-gzip");
    public static final i H0 = j("application", "hal+json");
    public static final i I0 = k("application", "javascript");
    public static final i J0 = j("application", "jose");
    public static final i K0 = j("application", "jose+json");
    public static final i L0 = k("application", "json");
    public static final i M0 = j("application", "jwt");
    public static final i N0 = k("application", "manifest+json");
    public static final i O0 = j("application", "vnd.google-earth.kml+xml");
    public static final i P0 = j("application", "vnd.google-earth.kmz");
    public static final i Q0 = j("application", "mbox");
    public static final i R0 = j("application", "x-apple-aspen-config");
    public static final i S0 = j("application", "vnd.ms-excel");
    public static final i T0 = j("application", "vnd.ms-outlook");
    public static final i U0 = j("application", "vnd.ms-powerpoint");
    public static final i V0 = j("application", "msword");
    public static final i W0 = j("application", "dash+xml");
    public static final i X0 = j("application", "wasm");
    public static final i Y0 = j("application", "x-nacl");
    public static final i Z0 = j("application", "x-pnacl");

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public static final i f84491a1 = j("application", "octet-stream");

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public static final i f84493b1 = j("application", "ogg");

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public static final i f84495c1 = j("application", "vnd.openxmlformats-officedocument.wordprocessingml.document");

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public static final i f84497d1 = j("application", "vnd.openxmlformats-officedocument.presentationml.presentation");

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public static final i f84499e1 = j("application", "vnd.openxmlformats-officedocument.spreadsheetml.sheet");

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public static final i f84501f1 = j("application", "vnd.oasis.opendocument.graphics");

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public static final i f84504g1 = j("application", "vnd.oasis.opendocument.presentation");

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public static final i f84507h1 = j("application", "vnd.oasis.opendocument.spreadsheet");

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public static final i f84510i1 = j("application", "vnd.oasis.opendocument.text");

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    public static final i f84513j1 = k("application", "opensearchdescription+xml");

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public static final i f84516k1 = j("application", "pdf");

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public static final i f84519l1 = j("application", "postscript");

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    public static final i f84522m1 = j("application", "protobuf");

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    public static final i f84525n1 = k("application", "rdf+xml");

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    public static final i f84528o1 = k("application", "rtf");

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public static final i f84531p1 = j("application", "font-sfnt");

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    public static final i f84534q1 = j("application", "x-shockwave-flash");

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    public static final i f84537r1 = j("application", "vnd.sketchup.skp");

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    public static final i f84540s1 = k("application", "soap+xml");

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    public static final i f84543t1 = j("application", "x-tar");

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    public static final i f84546u1 = j("application", "font-woff");

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    public static final i f84549v1 = j("application", "font-woff2");

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    public static final i f84552w1 = k("application", "xhtml+xml");

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    public static final i f84555x1 = k("application", "xrd+xml");

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    public static final i f84558y1 = j("application", "zip");

    /* JADX INFO: renamed from: z1, reason: collision with root package name */
    public static final i f84561z1 = j("font", "collection");
    public static final i A1 = j("font", "otf");
    public static final i B1 = j("font", "sfnt");
    public static final i C1 = j("font", "ttf");
    public static final i D1 = j("font", "woff");
    public static final i E1 = j("font", "woff2");
    private static final a0.d F1 = a0.p("; ").u("=");

    /* JADX INFO: compiled from: MediaType.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f84568a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f84569b = 0;

        a(String input) {
            this.f84568a = input;
        }

        @y5.a
        char a(char c10) {
            j0.g0(e());
            j0.g0(f() == c10);
            this.f84569b++;
            return c10;
        }

        char b(com.google.common.base.e matcher) {
            j0.g0(e());
            char cF = f();
            j0.g0(matcher.B(cF));
            this.f84569b++;
            return cF;
        }

        String c(com.google.common.base.e matcher) {
            int i10 = this.f84569b;
            String strD = d(matcher);
            j0.g0(this.f84569b != i10);
            return strD;
        }

        @y5.a
        String d(com.google.common.base.e matcher) {
            j0.g0(e());
            int i10 = this.f84569b;
            this.f84569b = matcher.F().o(this.f84568a, i10);
            return e() ? this.f84568a.substring(i10, this.f84569b) : this.f84568a.substring(i10);
        }

        boolean e() {
            int i10 = this.f84569b;
            return i10 >= 0 && i10 < this.f84568a.length();
        }

        char f() {
            j0.g0(e());
            return this.f84568a.charAt(this.f84569b);
        }
    }

    private i(String type, String subtype, l6<String, String> parameters) {
        this.f84562a = type;
        this.f84563b = subtype;
        this.f84564c = parameters;
    }

    public static /* synthetic */ String a(String str) {
        return (!f84508i.C(str) || str.isEmpty()) ? p(str) : str;
    }

    private static i b(i mediaType) {
        f84538s.put(mediaType, mediaType);
        return mediaType;
    }

    private String d() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f84562a);
        sb2.append('/');
        sb2.append(this.f84563b);
        if (!this.f84564c.isEmpty()) {
            sb2.append("; ");
            F1.d(sb2, m8.G(this.f84564c, new g()).entries());
        }
        return sb2.toString();
    }

    private static void e(a tokenizer, char c10) {
        com.google.common.base.e eVar = f84514k;
        tokenizer.d(eVar);
        tokenizer.a(c10);
        tokenizer.d(eVar);
    }

    public static i f(String type, String subtype) {
        i iVarG = g(type, subtype, l6.V());
        iVarG.f84567f = e0.a();
        return iVarG;
    }

    private static i g(String type, String subtype, j8<String, String> parameters) {
        type.getClass();
        subtype.getClass();
        parameters.getClass();
        String strT = t(type);
        String strT2 = t(subtype);
        j0.e(!"*".equals(strT) || "*".equals(strT2), "A wildcard type cannot be used with a non-wildcard subtype");
        l6.a aVar = new l6.a();
        for (Map.Entry<String, String> entry : parameters.entries()) {
            String strT3 = t(entry.getKey());
            aVar.t(strT3, s(strT3, entry.getValue()));
        }
        i iVar = new i(strT, strT2, aVar.o());
        return (i) b0.a(f84538s.get(iVar), iVar);
    }

    static i h(String subtype) {
        return f("application", subtype);
    }

    static i i(String subtype) {
        return f("audio", subtype);
    }

    private static i j(String type, String subtype) {
        i iVar = new i(type, subtype, l6.V());
        f84538s.put(iVar, iVar);
        iVar.f84567f = e0.a();
        return iVar;
    }

    private static i k(String type, String subtype) {
        i iVar = new i(type, subtype, f84505h);
        f84538s.put(iVar, iVar);
        iVar.f84567f = e0.f(StandardCharsets.UTF_8);
        return iVar;
    }

    static i l(String subtype) {
        return f("font", subtype);
    }

    static i m(String subtype) {
        return f("image", subtype);
    }

    static i n(String subtype) {
        return f("text", subtype);
    }

    static i o(String subtype) {
        return f("video", subtype);
    }

    private static String p(String value) {
        StringBuilder sb2 = new StringBuilder(value.length() + 16);
        sb2.append('\"');
        for (int i10 = 0; i10 < value.length(); i10++) {
            char cCharAt = value.charAt(i10);
            if (cCharAt == '\r' || cCharAt == '\\' || cCharAt == '\"') {
                sb2.append(org.apache.commons.io.m.f116259c);
            }
            sb2.append(cCharAt);
        }
        sb2.append('\"');
        return sb2.toString();
    }

    private static String s(String attribute, String value) {
        value.getClass();
        j0.u(com.google.common.base.e.f().C(value), "parameter values must be ASCII: %s", value);
        return "charset".equals(attribute) ? com.google.common.base.c.g(value) : value;
    }

    private static String t(String token) {
        j0.d(f84508i.C(token));
        j0.d(!token.isEmpty());
        return com.google.common.base.c.g(token);
    }

    private Map<String, s6<String>> v() {
        return a8.D0(this.f84564c.e(), new h());
    }

    @y5.a
    public static i w(String input) {
        String strC;
        input.getClass();
        a aVar = new a(input);
        try {
            com.google.common.base.e eVar = f84508i;
            String strC2 = aVar.c(eVar);
            e(aVar, '/');
            String strC3 = aVar.c(eVar);
            l6.a aVar2 = new l6.a();
            while (aVar.e()) {
                e(aVar, ';');
                com.google.common.base.e eVar2 = f84508i;
                String strC4 = aVar.c(eVar2);
                e(aVar, org.objectweb.asm.signature.b.f117579d);
                if ('\"' == aVar.f()) {
                    aVar.a('\"');
                    StringBuilder sb2 = new StringBuilder();
                    while ('\"' != aVar.f()) {
                        if ('\\' == aVar.f()) {
                            aVar.a(org.apache.commons.io.m.f116259c);
                            sb2.append(aVar.b(com.google.common.base.e.f()));
                        } else {
                            sb2.append(aVar.c(f84511j));
                        }
                    }
                    strC = sb2.toString();
                    aVar.a('\"');
                } else {
                    strC = aVar.c(eVar2);
                }
                aVar2.t(strC4, strC);
            }
            return g(strC2, strC3, aVar2.o());
        } catch (IllegalStateException e10) {
            throw new IllegalArgumentException(android.support.v4.media.d.a("Could not parse '", input, "'"), e10);
        }
    }

    public i A(String attribute, String value) {
        return C(attribute, y6.M(value));
    }

    public i B(j8<String, String> parameters) {
        return g(this.f84562a, this.f84563b, parameters);
    }

    public i C(String attribute, Iterable<String> values) {
        attribute.getClass();
        values.getClass();
        String strT = t(attribute);
        l6.a aVar = new l6.a();
        mb<Map.Entry<String, String>> it = this.f84564c.entries().iterator();
        while (it.hasNext()) {
            Map.Entry<String, String> next = it.next();
            String key = next.getKey();
            if (!strT.equals(key)) {
                aVar.t(key, next.getValue());
            }
        }
        Iterator<String> it2 = values.iterator();
        while (it2.hasNext()) {
            aVar.t(strT, s(strT, it2.next()));
        }
        i iVar = new i(this.f84562a, this.f84563b, aVar.o());
        if (!strT.equals("charset")) {
            iVar.f84567f = this.f84567f;
        }
        return (i) b0.a(f84538s.get(iVar), iVar);
    }

    public i D() {
        return this.f84564c.isEmpty() ? this : f(this.f84562a, this.f84563b);
    }

    public e0<Charset> c() {
        e0<Charset> e0VarA = this.f84567f;
        if (e0VarA == null) {
            e0VarA = e0.a();
            mb<String> it = this.f84564c.v("charset").iterator();
            String str = null;
            while (it.hasNext()) {
                String next = it.next();
                if (str == null) {
                    e0VarA = e0.f(Charset.forName(next));
                    str = next;
                } else if (!str.equals(next)) {
                    throw new IllegalStateException(androidx.camera.core.impl.utils.m.a("Multiple charset values defined: ", str, ", ", next));
                }
            }
            this.f84567f = e0VarA;
        }
        return e0VarA;
    }

    public boolean equals(@tb.a Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (this.f84562a.equals(iVar.f84562a) && this.f84563b.equals(iVar.f84563b)) {
                if (((AbstractMap) v()).equals(iVar.v())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        int i10 = this.f84566e;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = Arrays.hashCode(new Object[]{this.f84562a, this.f84563b, v()});
        this.f84566e = iHashCode;
        return iHashCode;
    }

    public boolean q() {
        return "*".equals(this.f84562a) || "*".equals(this.f84563b);
    }

    public boolean r(i mediaTypeRange) {
        if (mediaTypeRange.f84562a.equals("*") || mediaTypeRange.f84562a.equals(this.f84562a)) {
            return (mediaTypeRange.f84563b.equals("*") || mediaTypeRange.f84563b.equals(this.f84563b)) && this.f84564c.entries().containsAll(mediaTypeRange.f84564c.entries());
        }
        return false;
    }

    public String toString() {
        String str = this.f84565d;
        if (str != null) {
            return str;
        }
        String strD = d();
        this.f84565d = strD;
        return strD;
    }

    public l6<String, String> u() {
        return this.f84564c;
    }

    public String x() {
        return this.f84563b;
    }

    public String y() {
        return this.f84562a;
    }

    public i z(Charset charset) {
        charset.getClass();
        i iVarA = A("charset", charset.name());
        iVarA.f84567f = e0.f(charset);
        return iVarA;
    }
}