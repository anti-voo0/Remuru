package org.jsoup.helper;

import java.io.UnsupportedEncodingException;
import java.net.IDN;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import org.jsoup.a;
import org.jsoup.internal.w;

/* JADX INFO: compiled from: UrlBuilder.java */
/* JADX INFO: loaded from: classes7.dex */
final class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f116798c = "<>\"{}|\\^[]`";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final /* synthetic */ boolean f116799d = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    URL f116800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    StringBuilder f116801b;

    h(URL url) {
        this.f116800a = url;
        if (url.getQuery() != null) {
            StringBuilder sbE = w.e();
            sbE.append(this.f116800a.getQuery());
            this.f116801b = sbE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void b(String str, boolean z10, StringBuilder sb2) throws UnsupportedEncodingException {
        int i10 = 0;
        while (i10 < str.length()) {
            int iCodePointAt = str.codePointAt(i10);
            if (iCodePointAt == 32) {
                sb2.append(z10 ? '+' : "%20");
            } else if (iCodePointAt == 37) {
                if (i10 < str.length() - 2) {
                    int i11 = i10 + 1;
                    if (e(str.charAt(i11))) {
                        int i12 = i10 + 2;
                        if (e(str.charAt(i12))) {
                            sb2.append('%');
                            sb2.append(str.charAt(i11));
                            sb2.append(str.charAt(i12));
                            i10 = i12;
                        } else {
                            sb2.append("%25");
                        }
                    }
                }
            } else if (iCodePointAt > 127 || "<>\"{}|\\^[]`".indexOf(iCodePointAt) != -1) {
                sb2.append(URLEncoder.encode(new String(Character.toChars(iCodePointAt)), c.f116728b.name()));
                if (Character.charCount(iCodePointAt) == 2) {
                    i10++;
                }
            } else {
                sb2.append((char) iCodePointAt);
            }
            i10++;
        }
    }

    private static String d(String str) {
        try {
            return URLDecoder.decode(str, c.f116728b.name());
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException(e10);
        }
    }

    private static boolean e(char c10) {
        if (c10 >= '0' && c10 <= '9') {
            return true;
        }
        if (c10 < 'A' || c10 > 'F') {
            return c10 >= 'a' && c10 <= 'f';
        }
        return true;
    }

    void a(a.b bVar) throws UnsupportedEncodingException {
        StringBuilder sb2 = this.f116801b;
        if (sb2 == null) {
            this.f116801b = w.e();
        } else {
            sb2.append('&');
        }
        StringBuilder sb3 = this.f116801b;
        String strKey = bVar.key();
        Charset charset = c.f116728b;
        sb3.append(URLEncoder.encode(strKey, charset.name()));
        sb3.append(org.objectweb.asm.signature.b.f117579d);
        sb3.append(URLEncoder.encode(bVar.value(), charset.name()));
    }

    URL c() {
        try {
            URI uri = new URI(this.f116800a.getProtocol(), this.f116800a.getUserInfo(), IDN.toASCII(d(this.f116800a.getHost())), this.f116800a.getPort(), null, null, null);
            StringBuilder sbE = w.e();
            sbE.append(uri.toASCIIString());
            b(this.f116800a.getPath(), false, sbE);
            if (this.f116801b != null) {
                sbE.append('?');
                b(w.x(this.f116801b), true, sbE);
            }
            if (this.f116800a.getRef() != null) {
                sbE.append('#');
                b(this.f116800a.getRef(), false, sbE);
            }
            URL url = new URL(w.x(sbE));
            this.f116800a = url;
            return url;
        } catch (UnsupportedEncodingException | MalformedURLException | URISyntaxException unused) {
            return this.f116800a;
        }
    }
}