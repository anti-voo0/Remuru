package net.time4j.tz.spi;

import com.amap.api.col.s.b0;
import com.sand.airdroidkids.ProtectedSandApp;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.text.DateFormatSymbols;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import net.time4j.i18n.e;
import net.time4j.tz.s;

/* JADX INFO: compiled from: ZoneNameProviderSPI.java */
/* JADX INFO: loaded from: classes7.dex */
public class d implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ConcurrentMap<Locale, Map<String, Map<net.time4j.tz.d, String>>> f114414a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set<String> f114415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<String, Set<String>> f114416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map<String, String> f114417d;

    static {
        HashSet hashSet = new HashSet();
        hashSet.add("Z");
        hashSet.add("GMT");
        hashSet.add("GMT0");
        hashSet.add("Greenwich");
        hashSet.add("UCT");
        hashSet.add("UTC");
        hashSet.add("UTC0");
        hashSet.add("Universal");
        hashSet.add("Zulu");
        f114415b = Collections.unmodifiableSet(hashSet);
        HashMap map = new HashMap();
        f(map, "data/zone1970.tab");
        f114416c = Collections.unmodifiableMap(map);
        HashMap mapA = b0.a("CL", "America/Santiago", "CN", "Asia/Shanghai");
        mapA.put("DE", "Europe/Berlin");
        mapA.put("EC", "America/Guayaquil");
        mapA.put("ES", "Europe/Madrid");
        mapA.put("MH", "Pacific/Majuro");
        mapA.put("MY", "Asia/Kuala_Lumpur");
        mapA.put("NZ", "Pacific/Auckland");
        mapA.put("PT", "Europe/Lisbon");
        mapA.put("UA", "Europe/Kiev");
        mapA.put("UZ", "Asia/Tashkent");
        f114417d = Collections.unmodifiableMap(mapA);
    }

    private static void a(Map<String, String> map, String str, String str2) {
        map.put(str, str2);
    }

    private static void d(Map<String, Set<String>> map, String str, String str2) {
        Set<String> linkedHashSet = map.get(str);
        if (linkedHashSet == null) {
            linkedHashSet = new LinkedHashSet<>();
            map.put(str, linkedHashSet);
        }
        linkedHashSet.add(str2);
    }

    private static e e(Locale locale) {
        return e.i("olson/zones/tzname", locale);
    }

    static void f(Map<String, Set<String>> map, String str) {
        InputStream inputStreamE = net.time4j.base.d.c().e(net.time4j.base.d.c().f("olson", d.class, str), true);
        if (inputStreamE == null) {
            inputStreamE = ProtectedSandApp.a(d.class.getClassLoader(), str);
        }
        try {
            if (inputStreamE == null) {
                System.err.println("Warning: File \"" + str + "\" not found.");
                return;
            }
            try {
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamE, "UTF-8"));
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            try {
                                inputStreamE.close();
                                return;
                            } catch (IOException e10) {
                                e10.printStackTrace(System.err);
                                return;
                            }
                        }
                        if (!line.startsWith("#") && !line.isEmpty()) {
                            String[] strArrSplit = line.split("\t");
                            if (strArrSplit.length >= 3) {
                                for (String str2 : strArrSplit[0].split(",")) {
                                    d(map, str2, strArrSplit[2]);
                                }
                            }
                        }
                    }
                } catch (IOException e11) {
                    throw new IllegalStateException(e11);
                }
            } catch (UnsupportedEncodingException e12) {
                throw new AssertionError(e12);
            }
        } catch (Throwable th) {
            try {
                inputStreamE.close();
            } catch (IOException e13) {
                e13.printStackTrace(System.err);
            }
            throw th;
        }
    }

    @Override // net.time4j.tz.s
    public Set<String> b(Locale locale, boolean z10) {
        String country = locale.getCountry();
        if (z10) {
            if (country.equals("US")) {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                linkedHashSet.add("America/New_York");
                linkedHashSet.add("America/Chicago");
                linkedHashSet.add("America/Denver");
                linkedHashSet.add("America/Los_Angeles");
                linkedHashSet.add("America/Anchorage");
                linkedHashSet.add("Pacific/Honolulu");
                return Collections.unmodifiableSet(linkedHashSet);
            }
            String str = f114417d.get(country);
            if (str != null) {
                return Collections.singleton(str);
            }
        }
        Set<String> set = f114416c.get(country);
        return set == null ? Collections.EMPTY_SET : set;
    }

    @Override // net.time4j.tz.s
    public String c(boolean z10, Locale locale) {
        return e.i("olson/zones/tzname", locale).g(z10 ? "utc-literal" : "offset-pattern");
    }

    @Override // net.time4j.tz.s
    public String g(String str, net.time4j.tz.d dVar, Locale locale) {
        if (f114415b.contains(str)) {
            return "";
        }
        Map<String, Map<net.time4j.tz.d, String>> mapPutIfAbsent = f114414a.get(locale);
        if (mapPutIfAbsent == null) {
            String[][] zoneStrings = DateFormatSymbols.getInstance(locale).getZoneStrings();
            HashMap map = new HashMap();
            for (String[] strArr : zoneStrings) {
                EnumMap enumMap = new EnumMap(net.time4j.tz.d.class);
                enumMap.put(net.time4j.tz.d.LONG_STANDARD_TIME, strArr[1]);
                enumMap.put(net.time4j.tz.d.SHORT_STANDARD_TIME, strArr[2]);
                enumMap.put(net.time4j.tz.d.LONG_DAYLIGHT_TIME, strArr[3]);
                enumMap.put(net.time4j.tz.d.SHORT_DAYLIGHT_TIME, strArr[4]);
                map.put(strArr[0], enumMap);
            }
            mapPutIfAbsent = f114414a.putIfAbsent(locale, map);
            if (mapPutIfAbsent == null) {
                mapPutIfAbsent = map;
            }
        }
        Map<net.time4j.tz.d, String> map2 = mapPutIfAbsent.get(str);
        return map2 != null ? map2.get(dVar) : "";
    }
}