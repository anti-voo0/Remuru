package net.time4j.tz.spi;

import com.sand.airdroidkids.ProtectedSandApp;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import net.time4j.tz.k;
import net.time4j.tz.l;
import net.time4j.tz.m;
import net.time4j.tz.r;
import net.time4j.tz.s;

/* JADX INFO: compiled from: WinZoneProviderSPI.java */
/* JADX INFO: loaded from: classes7.dex */
public class c implements r, s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<String, Map<String, String>> f114409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<String, Set<String>> f114410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Map<String, Map<String, Set<k>>> f114411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f114412d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f114413e = "VERSION";

    static {
        Map<String, Map<String, String>> mapN = n();
        HashMap map = (HashMap) mapN;
        f114412d = (String) ((Map) map.get("VERSION")).keySet().iterator().next();
        map.remove("VERSION");
        f114409a = Collections.unmodifiableMap(mapN);
        f114410b = p();
        f114411c = o();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> T i(Object obj) {
        return obj;
    }

    private static Set<Map.Entry<String, String>> j() {
        return m("001").entrySet();
    }

    private static Set<String> k(String str) {
        Set<String> set = f114410b.get(str);
        return set == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(set);
    }

    private static Set<String> l(String str, boolean z10) {
        return z10 ? k(str) : m(str).keySet();
    }

    private static Map<String, String> m(String str) {
        Map<String, String> map = f114409a.get(str);
        return map == null ? Collections.EMPTY_MAP : Collections.unmodifiableMap(map);
    }

    private static Map<String, Map<String, String>> n() throws Throwable {
        ObjectInputStream objectInputStream;
        ObjectInputStream objectInputStream2 = null;
        try {
            try {
                InputStream inputStreamE = net.time4j.base.d.c().e(net.time4j.base.d.c().f("olson", c.class, "data/winzone.ser"), true);
                if (inputStreamE == null) {
                    inputStreamE = ProtectedSandApp.a(c.class.getClassLoader(), "data/winzone.ser");
                }
                objectInputStream = new ObjectInputStream(inputStreamE);
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException e10) {
            e = e10;
        } catch (ClassNotFoundException e11) {
            e = e11;
        }
        try {
            String utf = objectInputStream.readUTF();
            HashMap map = new HashMap((Map) objectInputStream.readObject());
            map.put("VERSION", Collections.singletonMap(utf, utf));
            try {
                objectInputStream.close();
            } catch (IOException unused) {
            }
            return map;
        } catch (IOException e12) {
            e = e12;
            throw new IllegalStateException(e);
        } catch (ClassNotFoundException e13) {
            e = e13;
            throw new IllegalStateException(e);
        } catch (Throwable th2) {
            objectInputStream2 = objectInputStream;
            th = th2;
            if (objectInputStream2 != null) {
                try {
                    objectInputStream2.close();
                } catch (IOException unused2) {
                }
            }
            throw th;
        }
    }

    private static Map<String, Map<String, Set<k>>> o() {
        HashMap map = new HashMap();
        for (String str : f114409a.keySet()) {
            for (Map.Entry<String, String> entry : f114409a.get(str).entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                Map map2 = (Map) map.get(value);
                if (map2 == null) {
                    map2 = new HashMap();
                    map.put(value, map2);
                }
                Set hashSet = (Set) map2.get(str);
                if (hashSet == null) {
                    hashSet = new HashSet();
                    map2.put(str, hashSet);
                }
                hashSet.add(new b(key));
            }
        }
        return Collections.unmodifiableMap(map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.HashSet] */
    private static Map<String, Set<String>> p() {
        HashMap map = new HashMap();
        for (String str : f114409a.keySet()) {
            Map<String, String> mapM = m(str);
            ?? KeySet = mapM.keySet();
            if (KeySet.size() >= 2) {
                KeySet = new HashSet();
                for (String str2 : new HashSet(mapM.values())) {
                    for (Map.Entry<String, String> entry : j()) {
                        if (entry.getValue().equals(str2)) {
                            KeySet.add(entry.getKey());
                        }
                    }
                }
            }
            map.put(str, KeySet);
        }
        return Collections.unmodifiableMap(map);
    }

    @Override // net.time4j.tz.r
    public s a() {
        return this;
    }

    @Override // net.time4j.tz.s
    public Set<String> b(Locale locale, boolean z10) {
        return l(locale.getCountry(), z10);
    }

    @Override // net.time4j.tz.s
    public String c(boolean z10, Locale locale) {
        return z10 ? "GMT" : "GMT±hh:mm";
    }

    @Override // net.time4j.tz.r
    public String d() {
        return "DEFAULT";
    }

    @Override // net.time4j.tz.r
    public String e() {
        return "";
    }

    @Override // net.time4j.tz.r
    public Map<String, String> f() {
        return Collections.EMPTY_MAP;
    }

    @Override // net.time4j.tz.s
    public String g(String str, net.time4j.tz.d dVar, Locale locale) {
        String str2;
        return (str.isEmpty() || (str2 = m(locale.getCountry()).get("WINDOWS~".concat(str))) == null) ? "" : str2;
    }

    @Override // net.time4j.tz.r
    public String getName() {
        return "WINDOWS";
    }

    @Override // net.time4j.tz.r
    public String getVersion() {
        return "";
    }

    @Override // net.time4j.tz.r
    public Set<String> h() {
        HashSet hashSet = new HashSet();
        Iterator it = l.A("DEFAULT").iterator();
        while (it.hasNext()) {
            hashSet.add("WINDOWS~" + ((k) it.next()).b());
        }
        return Collections.unmodifiableSet(hashSet);
    }

    @Override // net.time4j.tz.r
    public m load(String str) {
        return null;
    }
}