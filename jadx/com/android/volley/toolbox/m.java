package com.android.volley.toolbox;

import androidx.annotation.c1;
import androidx.annotation.q0;
import com.android.volley.e;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: compiled from: HttpHeaderParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @c1({c1.a.LIBRARY_GROUP})
    public static final String f72705a = "Content-Type";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f72706b = "ISO-8859-1";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f72707c = "EEE, dd MMM yyyy HH:mm:ss zzz";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f72708d = "EEE, dd MMM yyyy HH:mm:ss 'GMT'";

    static List<com.android.volley.i> a(List<com.android.volley.i> list, e.a aVar) {
        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        if (!list.isEmpty()) {
            Iterator<com.android.volley.i> it = list.iterator();
            while (it.hasNext()) {
                treeSet.add(it.next().a());
            }
        }
        ArrayList arrayList = new ArrayList(list);
        List list2 = aVar.f72543h;
        if (list2 != null) {
            if (!list2.isEmpty()) {
                for (com.android.volley.i iVar : aVar.f72543h) {
                    if (!treeSet.contains(iVar.a())) {
                        arrayList.add(iVar);
                    }
                }
            }
        } else if (!aVar.f72542g.isEmpty()) {
            for (Map.Entry entry : aVar.f72542g.entrySet()) {
                if (!treeSet.contains(entry.getKey())) {
                    arrayList.add(new com.android.volley.i((String) entry.getKey(), (String) entry.getValue()));
                }
            }
        }
        return arrayList;
    }

    static String b(long j10) {
        return d("EEE, dd MMM yyyy HH:mm:ss 'GMT'").format(new Date(j10));
    }

    static Map<String, String> c(e.a aVar) {
        if (aVar == null) {
            return Collections.EMPTY_MAP;
        }
        HashMap map = new HashMap();
        String str = aVar.f72537b;
        if (str != null) {
            map.put("If-None-Match", str);
        }
        long j10 = aVar.f72539d;
        if (j10 > 0) {
            map.put("If-Modified-Since", b(j10));
        }
        return map;
    }

    private static SimpleDateFormat d(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        return simpleDateFormat;
    }

    @q0
    public static e.a e(com.android.volley.l lVar) {
        long j10;
        boolean z10;
        long j11;
        long j12;
        long j13;
        long j14;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Map map = lVar.f72575c;
        if (map == null) {
            return null;
        }
        String str = (String) map.get("Date");
        long jH = str != null ? h(str) : 0L;
        String str2 = (String) map.get("Cache-Control");
        int i10 = 0;
        if (str2 != null) {
            String[] strArrSplit = str2.split(",", 0);
            z10 = false;
            j11 = 0;
            j12 = 0;
            while (i10 < strArrSplit.length) {
                String strTrim = strArrSplit[i10].trim();
                if (strTrim.equals("no-cache") || strTrim.equals("no-store")) {
                    return null;
                }
                if (strTrim.startsWith("max-age=")) {
                    try {
                        j11 = Long.parseLong(strTrim.substring(8));
                    } catch (Exception unused) {
                    }
                } else if (strTrim.startsWith("stale-while-revalidate=")) {
                    j12 = Long.parseLong(strTrim.substring(23));
                } else if (strTrim.equals("must-revalidate") || strTrim.equals("proxy-revalidate")) {
                    z10 = true;
                }
                i10++;
            }
            j10 = 0;
            i10 = 1;
        } else {
            j10 = 0;
            z10 = false;
            j11 = 0;
            j12 = 0;
        }
        String str3 = (String) map.get("Expires");
        long jH2 = str3 != null ? h(str3) : j10;
        String str4 = (String) map.get("Last-Modified");
        long jH3 = str4 != null ? h(str4) : j10;
        String str5 = (String) map.get("ETag");
        if (i10 != 0) {
            long j15 = (j11 * 1000) + jCurrentTimeMillis;
            j14 = z10 ? j15 : (j12 * 1000) + j15;
            j13 = j15;
        } else {
            j13 = (jH <= j10 || jH2 < jH) ? j10 : (jH2 - jH) + jCurrentTimeMillis;
            j14 = j13;
        }
        e.a aVar = new e.a();
        aVar.f72536a = lVar.f72574b;
        aVar.f72537b = str5;
        aVar.f72541f = j13;
        aVar.f72540e = j14;
        aVar.f72538c = jH;
        aVar.f72539d = jH3;
        aVar.f72542g = map;
        aVar.f72543h = lVar.f72576d;
        return aVar;
    }

    public static String f(@q0 Map<String, String> map) {
        return g(map, "ISO-8859-1");
    }

    public static String g(@q0 Map<String, String> map, String str) {
        String str2;
        if (map != null && (str2 = map.get("Content-Type")) != null) {
            String[] strArrSplit = str2.split(";", 0);
            for (int i10 = 1; i10 < strArrSplit.length; i10++) {
                String[] strArrSplit2 = strArrSplit[i10].trim().split("=", 0);
                if (strArrSplit2.length == 2 && strArrSplit2[0].equals("charset")) {
                    return strArrSplit2[1];
                }
            }
        }
        return str;
    }

    public static long h(String str) {
        try {
            return d("EEE, dd MMM yyyy HH:mm:ss zzz").parse(str).getTime();
        } catch (ParseException e10) {
            if ("0".equals(str) || "-1".equals(str)) {
                com.android.volley.t.f("Unable to parse dateStr: %s, falling back to 0", str);
                return 0L;
            }
            com.android.volley.t.d(e10, "Unable to parse dateStr: %s, falling back to 0", str);
            return 0L;
        }
    }

    static List<com.android.volley.i> i(Map<String, String> map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            arrayList.add(new com.android.volley.i(entry.getKey(), entry.getValue()));
        }
        return arrayList;
    }

    static Map<String, String> j(List<com.android.volley.i> list) {
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        for (com.android.volley.i iVar : list) {
            treeMap.put(iVar.a(), iVar.b());
        }
        return treeMap;
    }
}