package org.jsoup.helper;

import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import org.jsoup.a;
import org.jsoup.helper.d;
import org.jsoup.internal.w;

/* JADX INFO: compiled from: CookieUtil.java */
/* JADX INFO: loaded from: classes7.dex */
class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f116724b = "; ";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f116725c = "Cookie";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f116726d = "Cookie2";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<String, List<String>> f116723a = Collections.unmodifiableMap(new HashMap());

    b() {
    }

    static void a(d.C1282d c1282d, BiConsumer<String, String> biConsumer) throws IOException {
        HashSet hashSet;
        HashSet hashSet2;
        LinkedHashSet<String> linkedHashSetD = d(c1282d);
        HashSet hashSet3 = null;
        for (Map.Entry<String, List<String>> entry : c1282d.k0().get(b(c1282d.f116751a), f116723a).entrySet()) {
            List<String> value = entry.getValue();
            if (value != null && value.size() != 0) {
                String key = entry.getKey();
                if ("Cookie".equals(key)) {
                    hashSet = hashSet3;
                    hashSet2 = linkedHashSetD;
                } else if ("Cookie2".equals(key)) {
                    hashSet2 = new HashSet();
                    hashSet = hashSet2;
                }
                hashSet2.addAll(value);
                hashSet3 = hashSet;
            }
        }
        if (linkedHashSetD.size() > 0) {
            biConsumer.accept("Cookie", w.q(linkedHashSetD, "; "));
        }
        if (hashSet3 == null || hashSet3.size() <= 0) {
            return;
        }
        biConsumer.accept("Cookie2", w.q(hashSet3, "; "));
    }

    static URI b(URL url) throws IOException {
        try {
            return url.toURI();
        } catch (URISyntaxException e10) {
            MalformedURLException malformedURLException = new MalformedURLException(e10.getMessage());
            malformedURLException.initCause(e10);
            throw malformedURLException;
        }
    }

    static void c(String str, d.e eVar) {
        if (str == null) {
            return;
        }
        org.jsoup.parser.l lVar = new org.jsoup.parser.l(str);
        String strTrim = lVar.N(org.objectweb.asm.signature.b.f117579d).trim();
        lVar.k();
        String strTrim2 = lVar.N(';').trim();
        if (!strTrim.isEmpty()) {
            eVar.d(strTrim, strTrim2);
        }
        lVar.close();
    }

    private static LinkedHashSet<String> d(a.d dVar) {
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>();
        for (Map.Entry entry : dVar.P().entrySet()) {
            linkedHashSet.add(((String) entry.getKey()) + "=" + ((String) entry.getValue()));
        }
        return linkedHashSet;
    }

    static void e(d.C1282d c1282d, d.e eVar, URL url, Map<String, List<String>> map) throws IOException {
        c1282d.k0().put(b(url), map);
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            String key = entry.getKey();
            List<String> value = entry.getValue();
            if (key.equalsIgnoreCase("Set-Cookie")) {
                Iterator<String> it = value.iterator();
                while (it.hasNext()) {
                    c(it.next(), eVar);
                }
            }
        }
    }
}