package com.squareup.okhttp.internal.http;

import com.squareup.okhttp.a0;
import com.squareup.okhttp.r;
import com.squareup.okhttp.y;
import java.io.IOException;
import java.net.Proxy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: compiled from: OkHeaders.java */
/* JADX INFO: loaded from: classes7.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Comparator<String> f95123a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final String f95124b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f95125c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f95126d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f95127e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f95128f;

    /* JADX INFO: compiled from: OkHeaders.java */
    static class a implements Comparator<String> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(String str, String str2) {
            if (str == str2) {
                return 0;
            }
            if (str == null) {
                return -1;
            }
            if (str2 == null) {
                return 1;
            }
            return String.CASE_INSENSITIVE_ORDER.compare(str, str2);
        }
    }

    static {
        com.squareup.okhttp.internal.h.f().getClass();
        f95124b = "OkHttp";
        f95125c = "OkHttp-Sent-Millis";
        f95126d = "OkHttp-Received-Millis";
        f95127e = "OkHttp-Selected-Protocol";
        f95128f = "OkHttp-Response-Source";
    }

    private k() {
    }

    public static void a(y.b bVar, Map<String, List<String>> map) {
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            String key = entry.getKey();
            if ("Cookie".equalsIgnoreCase(key) || "Cookie2".equalsIgnoreCase(key)) {
                if (!entry.getValue().isEmpty()) {
                    bVar.f(key, b(entry.getValue()));
                }
            }
        }
    }

    private static String b(List<String> list) {
        if (list.size() == 1) {
            return list.get(0);
        }
        StringBuilder sb2 = new StringBuilder();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (i10 > 0) {
                sb2.append("; ");
            }
            sb2.append(list.get(i10));
        }
        return sb2.toString();
    }

    public static long c(r rVar) {
        return k(rVar.a("Content-Length"));
    }

    public static long d(y yVar) {
        return c(yVar.i());
    }

    public static long e(a0 a0Var) {
        return c(a0Var.s());
    }

    public static boolean f(r rVar) {
        return m(rVar).contains("*");
    }

    public static boolean g(a0 a0Var) {
        return f(a0Var.s());
    }

    static boolean h(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }

    public static List<com.squareup.okhttp.h> i(r rVar, String str) {
        ArrayList arrayList = new ArrayList();
        int i10 = rVar.i();
        for (int i11 = 0; i11 < i10; i11++) {
            if (str.equalsIgnoreCase(rVar.d(i11))) {
                String strK = rVar.k(i11);
                int i12 = 0;
                while (i12 < strK.length()) {
                    int iB = d.b(strK, i12, " ");
                    String strTrim = strK.substring(i12, iB).trim();
                    int iC = d.c(strK, iB);
                    if (!strK.regionMatches(true, iC, "realm=\"", 0, 7)) {
                        break;
                    }
                    int i13 = iC + 7;
                    int iB2 = d.b(strK, i13, "\"");
                    String strSubstring = strK.substring(i13, iB2);
                    int iC2 = d.c(strK, d.b(strK, iB2 + 1, ",") + 1);
                    arrayList.add(new com.squareup.okhttp.h(strTrim, strSubstring));
                    i12 = iC2;
                }
            }
        }
        return arrayList;
    }

    public static y j(com.squareup.okhttp.b bVar, a0 a0Var, Proxy proxy) throws IOException {
        return a0Var.o() == 407 ? bVar.a(proxy, a0Var) : bVar.b(proxy, a0Var);
    }

    private static long k(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static Map<String, List<String>> l(r rVar, String str) {
        TreeMap treeMap = new TreeMap(f95123a);
        int i10 = rVar.i();
        for (int i11 = 0; i11 < i10; i11++) {
            String strD = rVar.d(i11);
            String strK = rVar.k(i11);
            ArrayList arrayList = new ArrayList();
            List list = (List) treeMap.get(strD);
            if (list != null) {
                arrayList.addAll(list);
            }
            arrayList.add(strK);
            treeMap.put(strD, Collections.unmodifiableList(arrayList));
        }
        if (str != null) {
            treeMap.put(null, Collections.unmodifiableList(Collections.singletonList(str)));
        }
        return Collections.unmodifiableMap(treeMap);
    }

    public static Set<String> m(r rVar) {
        Set<String> treeSet = Collections.EMPTY_SET;
        int i10 = rVar.i();
        for (int i11 = 0; i11 < i10; i11++) {
            if ("Vary".equalsIgnoreCase(rVar.d(i11))) {
                String strK = rVar.k(i11);
                if (treeSet.isEmpty()) {
                    treeSet = new TreeSet<>((Comparator<? super String>) String.CASE_INSENSITIVE_ORDER);
                }
                for (String str : strK.split(",")) {
                    treeSet.add(str.trim());
                }
            }
        }
        return treeSet;
    }

    private static Set<String> n(a0 a0Var) {
        return m(a0Var.s());
    }

    public static r o(r rVar, r rVar2) {
        Set<String> setM = m(rVar2);
        if (setM.isEmpty()) {
            return new r.b().f();
        }
        r.b bVar = new r.b();
        int i10 = rVar.i();
        for (int i11 = 0; i11 < i10; i11++) {
            String strD = rVar.d(i11);
            if (setM.contains(strD)) {
                bVar.c(strD, rVar.k(i11));
            }
        }
        return bVar.f();
    }

    public static r p(a0 a0Var) {
        return o(a0Var.x().B().i(), a0Var.s());
    }

    public static boolean q(a0 a0Var, r rVar, y yVar) {
        for (String str : n(a0Var)) {
            if (!com.squareup.okhttp.internal.j.i(rVar.l(str), yVar.j(str))) {
                return false;
            }
        }
        return true;
    }
}