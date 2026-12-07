package com.loc;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: URIRestrictManager.java */
/* JADX INFO: loaded from: classes5.dex */
public class bw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ boolean f91814a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static bw f91815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, Map<String, List<String>>> f91816c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<String, List<String>> f91817d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<String> f91818e = new ArrayList();

    /* JADX INFO: compiled from: URIRestrictManager.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f91819a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f91820b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f91821c;

        public a(String str, String str2) {
            this.f91819a = null;
            this.f91820b = str;
            this.f91821c = str2;
        }

        public a(URL url) {
            this.f91819a = url.getProtocol();
            this.f91820b = url.getHost();
            this.f91821c = url.getPath();
        }
    }

    private static a a(a aVar) {
        if (aVar == null) {
            return null;
        }
        String str = aVar.f91821c;
        if (str != null && str.length() != 0) {
            while (true) {
                String str2 = aVar.f91821c;
                if (str2.charAt(str2.length() - 1) != '/') {
                    break;
                }
                aVar.f91821c = androidx.core.content.g.a(aVar.f91821c, 1, 0);
            }
            while (aVar.f91821c.charAt(0) == '/') {
                aVar.f91821c = aVar.f91821c.substring(1);
            }
        }
        return aVar;
    }

    private static a b(String str) {
        try {
            return new a(new URL(str));
        } catch (MalformedURLException unused) {
            String str2 = null;
            if (str.contains("://")) {
                return null;
            }
            while (str.startsWith("/")) {
                str = str.substring(1);
            }
            String[] strArrSplit = str.split("/");
            int i10 = 0;
            if (strArrSplit[0].contains(".")) {
                str2 = strArrSplit[0];
                i10 = 1;
            }
            StringBuilder sb2 = new StringBuilder();
            while (i10 < strArrSplit.length) {
                if (sb2.length() > 0) {
                    sb2.append("/");
                }
                sb2.append(strArrSplit[i10]);
                i10++;
            }
            if (sb2.length() > 0 && sb2.charAt(sb2.length() - 1) == '/') {
                sb2.deleteCharAt(sb2.length() - 1);
            }
            return new a(str2, sb2.toString());
        }
    }

    private synchronized boolean b(a aVar) {
        if (aVar != null) {
            try {
                if (aVar.f91821c.length() != 0) {
                    Map<String, List<String>> map = this.f91817d;
                    String str = aVar.f91819a;
                    if (str != null && this.f91816c.containsKey(str)) {
                        map = this.f91816c.get(aVar.f91819a);
                    }
                    List<String> list = this.f91818e;
                    boolean z10 = f91814a;
                    if (!z10 && map == null) {
                        throw new AssertionError();
                    }
                    String str2 = aVar.f91820b;
                    if (str2 != null && map.containsKey(str2)) {
                        list = map.get(aVar.f91820b);
                    }
                    if (!z10 && list == null) {
                        throw new AssertionError();
                    }
                    Iterator<String> it = list.iterator();
                    while (it.hasNext()) {
                        if (a(it.next(), aVar.f91821c)) {
                            return true;
                        }
                    }
                    return false;
                }
            } finally {
            }
        }
        return false;
    }

    public static synchronized bw a() {
        try {
            if (f91815b == null) {
                f91815b = new bw();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f91815b;
    }

    public final boolean a(String str) {
        a aVarA;
        if (str == null || str.length() == 0 || (aVarA = a(b(str))) == null) {
            return false;
        }
        return b(aVarA);
    }

    private static boolean a(String str, String str2) {
        String[] strArrSplit = str.split("/");
        String[] strArrSplit2 = str2.split("/");
        if (strArrSplit2.length < strArrSplit.length) {
            return false;
        }
        for (int i10 = 0; i10 < strArrSplit.length; i10++) {
            if (!strArrSplit[i10].equals("*") && !strArrSplit[i10].equals(strArrSplit2[i10])) {
                return false;
            }
        }
        return true;
    }
}