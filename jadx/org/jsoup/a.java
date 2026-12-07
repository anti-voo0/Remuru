package org.jsoup;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.CookieStore;
import java.net.Proxy;
import java.net.URL;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import javax.net.ssl.SSLSocketFactory;
import org.jsoup.nodes.f;
import org.jsoup.parser.r;
import org.jsoup.parser.s;

/* JADX INFO: compiled from: Connection.java */
/* JADX INFO: loaded from: classes7.dex */
public interface a {

    /* JADX INFO: renamed from: org.jsoup.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Connection.java */
    public interface InterfaceC1280a<T extends InterfaceC1280a<T>> {
        String A(String str);

        List<String> C(String str);

        boolean L(String str, String str2);

        Map<String, String> P();

        boolean R(String str);

        boolean S(String str);

        T V(String str);

        Map<String, List<String>> W();

        T addHeader(String str, String str2);

        T d(String str, String str2);

        Map<String, String> headers();

        T i(URL url);

        c method();

        T p(String str);

        T q(String str, String str2);

        T r(c cVar);

        URL w();

        String x(String str);
    }

    /* JADX INFO: compiled from: Connection.java */
    public interface b {
        b a(String str);

        b b(String str);

        b c(InputStream inputStream);

        b contentType(String str);

        boolean d();

        String key();

        InputStream r0();

        String s();

        String value();
    }

    /* JADX INFO: compiled from: Connection.java */
    public enum c {
        GET(false),
        POST(true),
        PUT(true),
        DELETE(true),
        PATCH(true),
        HEAD(false),
        OPTIONS(false),
        TRACE(false);

        private final boolean hasBody;

        c(boolean z10) {
            this.hasBody = z10;
        }

        public final boolean b() {
            return this.hasBody;
        }
    }

    /* JADX INFO: compiled from: Connection.java */
    public interface d extends InterfaceC1280a<d> {
        default org.jsoup.helper.e D() {
            throw new UnsupportedOperationException();
        }

        String F();

        int G();

        boolean H();

        int I();

        String J();

        SSLSocketFactory M();

        Proxy N();

        d O(b bVar);

        boolean U();

        r a0();

        d b(boolean z10);

        d c(String str);

        d e(int i10);

        void f(SSLSocketFactory sSLSocketFactory);

        d g(Proxy proxy);

        d h(r rVar);

        default d j(InputStream inputStream) {
            throw new UnsupportedOperationException();
        }

        d k(int i10);

        d l(boolean z10);

        default d m(org.jsoup.helper.e eVar) {
            throw new UnsupportedOperationException();
        }

        d n(String str);

        Collection<b> o();

        d t(String str, int i10);

        d u(boolean z10);

        boolean y();
    }

    /* JADX INFO: compiled from: Connection.java */
    public interface e extends InterfaceC1280a<e> {
        e B(String str);

        int E();

        default e K() throws IOException {
            throw new UnsupportedOperationException();
        }

        default s Q() throws IOException {
            throw new UnsupportedOperationException();
        }

        String T();

        @Deprecated
        e X();

        String Y();

        byte[] Z();

        String a();

        f parse() throws IOException;

        String s();

        BufferedInputStream v();

        default String z() throws IOException {
            throw new UnsupportedOperationException();
        }
    }

    a A(String str);

    a B(Map<String, String> map);

    a C(String str, String str2, InputStream inputStream);

    a D(String... strArr);

    default a E(String str) {
        return ((org.jsoup.helper.d) I()).s(str);
    }

    e F() throws IOException;

    a G(Map<String, String> map);

    a H(Collection<b> collection);

    a I();

    f J() throws IOException;

    default a K(URL url) {
        return ((org.jsoup.helper.d) I()).i(url);
    }

    a L(String str);

    a M(d dVar);

    a N(e eVar);

    b O(String str);

    a a(Map<String, String> map);

    a b(boolean z10);

    a c(String str);

    a d(String str, String str2);

    a e(int i10);

    a f(SSLSocketFactory sSLSocketFactory);

    a g(Proxy proxy);

    f get() throws IOException;

    a h(r rVar);

    a i(URL url);

    default a j(InputStream inputStream) {
        throw new UnsupportedOperationException();
    }

    a k(int i10);

    a l(boolean z10);

    default a m(org.jsoup.helper.e eVar) {
        throw new UnsupportedOperationException();
    }

    a n(String str);

    a o(String str, String str2, InputStream inputStream, String str3);

    a p(String str, String str2);

    a q(String str, String str2);

    a r(c cVar);

    a s(String str);

    a t(String str, int i10);

    a u(boolean z10);

    e v();

    a w(CookieStore cookieStore);

    default a x(org.jsoup.c<e> cVar) {
        throw new UnsupportedOperationException();
    }

    CookieStore y();

    d z();
}