package net.time4j.tz;

import android.util.TimeUtils;
import androidx.datastore.preferences.protobuf.m2;
import java.io.IOException;
import java.io.Serializable;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: Timezone.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class l implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final o f114306d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final o f114307e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final boolean f114308f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final boolean f114309g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile e f114310h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile l f114311i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile boolean f114312j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static int f114313k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Map<String, k> f114317o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Map<String, k> f114318p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final r f114319q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final r f114320r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final ConcurrentMap<String, c> f114321s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final ReferenceQueue<l> f114322t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final LinkedList<l> f114323u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final ConcurrentMap<String, r> f114324v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final s f114325w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final l f114326x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final /* synthetic */ boolean f114327y = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f114314l = "java.util.TimeZone";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f114315m = "TZDB";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f114316n = "DEFAULT";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f114303a = System.getProperty("line.separator");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f114304b = System.getProperty("net.time4j.tz.repository.version");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Comparator<k> f114305c = new a();

    /* JADX INFO: compiled from: Timezone.java */
    static class a implements Comparator<k> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(k kVar, k kVar2) {
            return kVar.b().compareTo(kVar2.b());
        }
    }

    /* JADX INFO: compiled from: Timezone.java */
    public static class b {
        private b() {
        }

        public static void a() {
            synchronized (l.class) {
                do {
                } while (l.f114322t.poll() != null);
                l.f114323u.clear();
            }
            e unused = l.f114310h = new e();
            l.f114321s.clear();
            if (l.f114309g) {
                l unused2 = l.f114311i = l.C();
            }
        }

        public static void b(boolean z10) {
            boolean unused = l.f114312j = z10;
            if (z10) {
                return;
            }
            l.f114321s.clear();
        }

        public static void c(int i10) {
            if (i10 < 0) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Negative timezone cache size: ", i10));
            }
            while (true) {
                c cVar = (c) l.f114322t.poll();
                if (cVar == null) {
                    break;
                } else {
                    l.f114321s.remove(cVar.f114328a);
                }
            }
            synchronized (l.class) {
                try {
                    int unused = l.f114313k = i10 + 1;
                    int size = l.f114323u.size() - i10;
                    for (int i11 = 0; i11 < size; i11++) {
                        l.f114323u.removeLast();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: compiled from: Timezone.java */
    private static class c extends SoftReference<l> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f114328a;

        c(l lVar, ReferenceQueue<l> referenceQueue) {
            super(lVar, referenceQueue);
            this.f114328a = lVar.G().b();
        }
    }

    /* JADX INFO: compiled from: Timezone.java */
    private static class d implements r, s {
        private d() {
        }

        @Override // net.time4j.tz.r
        public s a() {
            return this;
        }

        @Override // net.time4j.tz.s
        public Set<String> b(Locale locale, boolean z10) {
            return Collections.EMPTY_SET;
        }

        @Override // net.time4j.tz.s
        public String c(boolean z10, Locale locale) {
            return z10 ? "GMT" : "GMT±hh:mm";
        }

        @Override // net.time4j.tz.r
        public String d() {
            return "";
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
            if (locale == null) {
                throw new NullPointerException("Missing locale.");
            }
            if (str.isEmpty()) {
                return "";
            }
            TimeZone timeZoneI0 = h.i0(str);
            return timeZoneI0.getID().equals(str) ? timeZoneI0.getDisplayName(dVar.b(), !dVar.a() ? 1 : 0, locale) : "";
        }

        @Override // net.time4j.tz.r
        public String getName() {
            return "java.util.TimeZone";
        }

        @Override // net.time4j.tz.r
        public String getVersion() {
            return TimeUtils.getTimeZoneDatabaseVersion();
        }

        @Override // net.time4j.tz.r
        public Set<String> h() {
            HashSet hashSet = new HashSet();
            hashSet.addAll(Arrays.asList(TimeZone.getAvailableIDs()));
            return hashSet;
        }

        @Override // net.time4j.tz.r
        public m load(String str) {
            return null;
        }

        d(a aVar) {
        }
    }

    /* JADX INFO: compiled from: Timezone.java */
    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<k> f114329a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<k> f114330b;

        e() {
            ArrayList arrayList = new ArrayList(1024);
            ArrayList arrayList2 = new ArrayList(1024);
            arrayList.add(p.f114398k);
            Iterator it = l.f114324v.entrySet().iterator();
            while (it.hasNext()) {
                r rVar = (r) ((Map.Entry) it.next()).getValue();
                if (rVar != l.f114319q || l.f114320r == l.f114319q) {
                    Iterator<String> it2 = rVar.h().iterator();
                    while (it2.hasNext()) {
                        k kVarG0 = l.g0(it2.next());
                        if (!arrayList.contains(kVarG0)) {
                            arrayList.add(kVarG0);
                        }
                    }
                    arrayList2.addAll(arrayList);
                    Iterator<String> it3 = rVar.f().keySet().iterator();
                    while (it3.hasNext()) {
                        k kVarG02 = l.g0(it3.next());
                        if (!arrayList2.contains(kVarG02)) {
                            arrayList2.add(kVarG02);
                        }
                    }
                }
            }
            Collections.sort(arrayList, l.f114305c);
            Collections.sort(arrayList2, l.f114305c);
            this.f114329a = Collections.unmodifiableList(arrayList);
            this.f114330b = Collections.unmodifiableList(arrayList2);
        }
    }

    static {
        List<Class<? extends k>> listW;
        net.time4j.tz.b bVar = net.time4j.tz.b.PUSH_FORWARD;
        g gVar = g.LATER_OFFSET;
        bVar.getClass();
        f114306d = n.e(bVar, gVar);
        net.time4j.tz.b bVar2 = net.time4j.tz.b.ABORT;
        bVar2.getClass();
        f114307e = n.e(bVar2, gVar);
        boolean zEqualsIgnoreCase = "Dalvik".equalsIgnoreCase(System.getProperty("java.vm.name"));
        f114308f = zEqualsIgnoreCase;
        f114309g = zEqualsIgnoreCase || Boolean.getBoolean("net.time4j.allow.system.tz.override");
        l lVarI0 = null;
        f114310h = null;
        f114311i = null;
        f114312j = true;
        f114313k = 11;
        f114321s = new ConcurrentHashMap();
        f114324v = new ConcurrentHashMap();
        f114322t = new ReferenceQueue<>();
        f114323u = new LinkedList<>();
        try {
            listW = W(l.class.getClassLoader(), "AFRICA", "AMERICA", "AMERICA$ARGENTINA", "AMERICA$INDIANA", "AMERICA$KENTUCKY", "AMERICA$NORTH_DAKOTA", "ANTARCTICA", "ASIA", "ATLANTIC", "AUSTRALIA", "EUROPE", "INDIAN", "PACIFIC");
        } catch (ClassNotFoundException unused) {
            listW = Collections.EMPTY_LIST;
        }
        HashMap map = new HashMap();
        p pVar = p.f114398k;
        map.put("Z", pVar);
        map.put("UT", pVar);
        map.put("UTC", pVar);
        map.put("GMT", pVar);
        map.put("UTC0", pVar);
        map.put("GMT0", pVar);
        Iterator<Class<? extends k>> it = listW.iterator();
        while (it.hasNext()) {
            for (k kVar : (k[]) it.next().getEnumConstants()) {
                map.put(kVar.b(), kVar);
            }
        }
        f114317o = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        y(map2);
        f114318p = Collections.unmodifiableMap(map2);
        r rVarX = null;
        for (r rVar : net.time4j.base.d.c().g(r.class)) {
            String name = rVar.getName();
            if (name.equals("TZDB")) {
                rVarX = x(rVar, rVarX);
            } else if (!name.isEmpty() && !name.equals("DEFAULT")) {
                f114324v.put(name, rVar);
            }
        }
        sVar = null;
        for (s sVar : net.time4j.base.d.c().g(s.class)) {
        }
        d dVar = new d();
        f114319q = dVar;
        if (sVar == null) {
            sVar = dVar;
        }
        f114325w = sVar;
        ConcurrentMap<String, r> concurrentMap = f114324v;
        concurrentMap.put("java.util.TimeZone", dVar);
        if (rVarX == null) {
            f114320r = dVar;
        } else {
            concurrentMap.put("TZDB", rVarX);
            f114320r = rVarX;
        }
        try {
            String property = System.getProperty("user.timezone");
            if ("Z".equals(property) || "UTC".equals(property)) {
                p pVar2 = p.f114398k;
                pVar2.getClass();
                lVarI0 = j.i0(pVar2);
            } else if (property != null) {
                lVarI0 = P(g0(property), property, false);
            }
        } catch (SecurityException unused2) {
        }
        if (lVarI0 == null) {
            f114326x = C();
        } else {
            f114326x = lVarI0;
        }
        if (f114309g) {
            f114311i = f114326x;
        }
        f114310h = new e();
    }

    l() {
    }

    public static List<k> A(String str) {
        if (str.equals("INCLUDE_ALIAS")) {
            return f114310h.f114330b;
        }
        r rVarK = K(str);
        if (rVarK == null) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = rVarK.h().iterator();
        while (it.hasNext()) {
            arrayList.add(g0(it.next()));
        }
        Collections.sort(arrayList, f114305c);
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static l C() {
        String id2 = TimeZone.getDefault().getID();
        l lVarP = P(null, id2, false);
        return lVarP == null ? new h(new net.time4j.tz.e(id2)) : lVarP;
    }

    public static String E(k kVar, net.time4j.tz.d dVar, Locale locale) {
        String strSubstring;
        String strB = kVar.b();
        int iIndexOf = strB.indexOf(126);
        r rVar = f114320r;
        if (iIndexOf >= 0) {
            String strSubstring2 = strB.substring(0, iIndexOf);
            if (strSubstring2.equals("DEFAULT") || (rVar = f114324v.get(strSubstring2)) != null) {
                strSubstring = strB.substring(iIndexOf + 1);
            }
            return strB;
        }
        strSubstring = strB;
        s sVarA = rVar.a();
        if (sVarA == null) {
            sVarA = f114325w;
        }
        String strG = sVarA.g(strSubstring, dVar, locale);
        if (strG.isEmpty()) {
            s sVar = f114325w;
            if (sVarA != sVar) {
                strG = sVar.g(strSubstring, dVar, locale);
            }
            if (strG.isEmpty()) {
                return strB;
            }
        }
        return strG;
    }

    public static Set<k> J(Locale locale, boolean z10, String str) {
        r rVarK = K(str);
        if (rVarK == null) {
            return Collections.EMPTY_SET;
        }
        s sVarA = rVarK.a();
        if (sVarA == null) {
            sVarA = f114325w;
        }
        HashSet hashSet = new HashSet();
        Iterator<String> it = sVarA.b(locale, z10).iterator();
        while (it.hasNext()) {
            hashSet.add(g0(it.next()));
        }
        return Collections.unmodifiableSet(hashSet);
    }

    private static r K(String str) {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Missing zone model provider.");
        }
        return str.equals("DEFAULT") ? f114320r : f114324v.get(str);
    }

    public static String L() {
        StringBuilder sb2 = new StringBuilder(128);
        m2.a(l.class, sb2, ":[default-provider=");
        sb2.append(f114320r.getName());
        sb2.append(", registered={");
        Iterator<String> it = f114324v.keySet().iterator();
        while (it.hasNext()) {
            r rVar = f114324v.get(it.next());
            if (rVar != null) {
                sb2.append("(name=");
                sb2.append(rVar.getName());
                String strE = rVar.e();
                if (!strE.isEmpty()) {
                    sb2.append(",location=");
                    sb2.append(strE);
                }
                String version = rVar.getVersion();
                if (!version.isEmpty()) {
                    sb2.append(",version=");
                    sb2.append(version);
                }
                sb2.append(')');
            }
        }
        sb2.append("}]");
        return sb2.toString();
    }

    public static Set<String> M() {
        return Collections.unmodifiableSet(f114324v.keySet());
    }

    private static l P(k kVar, String str, boolean z10) {
        l lVarS;
        String strSubstring;
        ConcurrentMap<String, c> concurrentMap = f114321s;
        c cVar = concurrentMap.get(str);
        if (cVar != null) {
            lVarS = cVar.get();
            if (lVarS == null) {
                concurrentMap.remove(cVar.f114328a);
            }
        } else {
            lVarS = null;
        }
        if (lVarS != null) {
            return lVarS;
        }
        String strSubstring2 = "";
        int length = str.length();
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                strSubstring = str;
                break;
            }
            if (str.charAt(i10) == '~') {
                strSubstring2 = str.substring(0, i10);
                strSubstring = str.substring(i10 + 1);
                break;
            }
            i10++;
        }
        if (strSubstring.isEmpty()) {
            if (z10) {
                throw new IllegalArgumentException("Timezone key is empty.");
            }
            return null;
        }
        r rVar = f114320r;
        boolean z11 = strSubstring2.isEmpty() || strSubstring2.equals("DEFAULT");
        if (!z11 && (rVar = f114324v.get(strSubstring2)) == null) {
            if (z10) {
                throw new IllegalArgumentException((strSubstring2.equals("TZDB") ? "TZDB provider not available: " : "Timezone model provider not registered: ").concat(str));
            }
            return null;
        }
        if (kVar == null) {
            if (z11) {
                kVar = g0(strSubstring);
                if (kVar instanceof p) {
                    return j.i0((p) kVar);
                }
            } else {
                kVar = new net.time4j.tz.e(str);
            }
        }
        if (rVar == f114319q) {
            h hVar = new h(kVar, strSubstring);
            if (!hVar.k0() || strSubstring.equals("GMT") || strSubstring.startsWith("UT") || strSubstring.equals("Z")) {
                lVarS = hVar;
            }
        } else {
            m mVarLoad = rVar.load(strSubstring);
            lVarS = mVarLoad == null ? S(rVar, kVar, strSubstring) : new net.time4j.tz.c(kVar, mVarLoad);
        }
        if (lVarS == null) {
            if (!z10) {
                return null;
            }
            if (TimeZone.getDefault().getID().equals(str)) {
                return new h(new net.time4j.tz.e(str));
            }
            throw new IllegalArgumentException("Unknown timezone: ".concat(str));
        }
        if (f114312j) {
            c cVarPutIfAbsent = f114321s.putIfAbsent(str, new c(lVarS, f114322t));
            if (cVarPutIfAbsent == null) {
                synchronized (l.class) {
                    try {
                        f114323u.addFirst(lVarS);
                        while (true) {
                            LinkedList<l> linkedList = f114323u;
                            if (linkedList.size() >= f114313k) {
                                linkedList.removeLast();
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return lVarS;
            }
            l lVar = cVarPutIfAbsent.get();
            if (lVar != null) {
                return lVar;
            }
        }
        return lVarS;
    }

    private static l Q(k kVar, boolean z10) {
        if (!(kVar instanceof p)) {
            return P(kVar, kVar.b(), z10);
        }
        p pVar = (p) kVar;
        pVar.getClass();
        return j.i0(pVar);
    }

    public static String R(String str) {
        r rVarK = K(str);
        return rVarK == null ? "" : rVarK.getVersion();
    }

    private static l S(r rVar, k kVar, String str) {
        Map<String, String> mapF = rVar.f();
        String str2 = str;
        m mVarLoad = null;
        while (mVarLoad == null) {
            str2 = mapF.get(str2);
            if (str2 == null) {
                break;
            }
            mVarLoad = rVar.load(str2);
        }
        if (mVarLoad != null) {
            return new net.time4j.tz.c(kVar, mVarLoad);
        }
        String strD = rVar.d();
        if (strD.isEmpty()) {
            return null;
        }
        if (strD.equals(rVar.getName())) {
            throw new IllegalArgumentException("Circular zone model provider fallback: ".concat(rVar.getName()));
        }
        return new net.time4j.tz.a(kVar, P(null, androidx.camera.core.impl.utils.i.a(strD, "~", str), true));
    }

    private static List<Class<? extends k>> W(ClassLoader classLoader, String... strArr) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            Class<?> cls = Class.forName("net.time4j.tz.olson." + str, true, classLoader);
            if (k.class.isAssignableFrom(cls)) {
                arrayList.add(cls);
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static k X(String str) {
        String strSubstring;
        String strSubstring2;
        int length = str.length();
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                strSubstring = "";
                strSubstring2 = str;
                break;
            }
            if (str.charAt(i10) == '~') {
                strSubstring = str.substring(0, i10);
                strSubstring2 = str.substring(i10 + 1);
                break;
            }
            i10++;
        }
        if (strSubstring2.isEmpty()) {
            throw new IllegalArgumentException("Empty zone identifier: ".concat(str));
        }
        r rVar = f114320r;
        if (!strSubstring.isEmpty() && !strSubstring.equals("DEFAULT") && !strSubstring.equals("WINDOWS") && !strSubstring.equals("MILITARY") && (rVar = f114324v.get(strSubstring)) == null) {
            throw new IllegalArgumentException((strSubstring.equals("TZDB") ? "TZDB provider not available: " : "Timezone model provider not registered: ").concat(str));
        }
        Map<String, String> mapF = rVar.f();
        while (true) {
            String str2 = mapF.get(strSubstring2);
            if (str2 == null) {
                break;
            }
            strSubstring2 = str2;
        }
        Map<String, k> map = f114318p;
        return map.containsKey(strSubstring2) ? map.get(strSubstring2) : g0(strSubstring2);
    }

    public static k Y(k kVar) {
        return X(kVar.b());
    }

    public static l Z(String str) {
        return P(null, str, true);
    }

    public static l a0(String str, k kVar) {
        l lVarP = P(null, str, false);
        if (lVarP != null) {
            return lVarP;
        }
        l lVarQ = Q(kVar, false);
        return lVarQ == null ? e0() : lVarQ;
    }

    public static l b0(String str, m mVar) {
        return new net.time4j.tz.c(g0(str), mVar);
    }

    public static l c0(k kVar) {
        return Q(kVar, true);
    }

    public static l d0() {
        return new h();
    }

    public static l e0() {
        return (!f114309g || f114311i == null) ? f114326x : f114311i;
    }

    public static boolean f0(r rVar) {
        String name = rVar.getName();
        if (name.isEmpty()) {
            throw new IllegalArgumentException("Missing name of zone model provider.");
        }
        if (name.equals("TZDB")) {
            throw new IllegalArgumentException("TZDB provider cannot be registered after startup.");
        }
        if (name.equals("java.util.TimeZone")) {
            throw new IllegalArgumentException("Platform provider cannot be replaced.");
        }
        if (name.equals("DEFAULT")) {
            throw new IllegalArgumentException("Default zone model provider cannot be overridden.");
        }
        boolean z10 = f114324v.putIfAbsent(name, rVar) == null;
        if (z10) {
            f114310h = new e();
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static k g0(String str) {
        k kVar = f114317o.get(str);
        if (kVar != null) {
            return kVar;
        }
        if (str.startsWith("GMT")) {
            str = "UTC" + str.substring(3);
        }
        p pVarW = p.w(str, false);
        return pVarW == null ? new net.time4j.tz.e(str) : pVarW;
    }

    private static r x(r rVar, r rVar2) {
        String version = rVar.getVersion();
        if (!version.isEmpty()) {
            String str = f114304b;
            if (version.equals(str) || (str == null && (rVar2 == null || version.compareTo(rVar2.getVersion()) > 0 || (version.compareTo(rVar2.getVersion()) == 0 && !rVar.e().contains("{java.home}"))))) {
                return rVar;
            }
        }
        return rVar2;
    }

    private static void y(Map<String, k> map) {
        p pVar = p.f114398k;
        map.put("Etc/GMT", pVar);
        map.put("Etc/Greenwich", pVar);
        map.put("Etc/Universal", pVar);
        map.put("Etc/Zulu", pVar);
        map.put("Etc/GMT+0", pVar);
        map.put("Etc/GMT-0", pVar);
        map.put("Etc/GMT0", pVar);
        map.put("Etc/UTC", pVar);
        map.put("Etc/UCT", pVar);
        map.put("Etc/GMT-14", p.t(50400, 0));
        map.put("Etc/GMT-13", p.t(46800, 0));
        map.put("Etc/GMT-12", p.t(43200, 0));
        map.put("Etc/GMT-11", p.t(39600, 0));
        map.put("Etc/GMT-10", p.t(36000, 0));
        map.put("Etc/GMT-9", p.t(32400, 0));
        map.put("Etc/GMT-8", p.t(28800, 0));
        map.put("Etc/GMT-7", p.t(25200, 0));
        map.put("Etc/GMT-6", p.t(21600, 0));
        map.put("Etc/GMT-5", p.t(18000, 0));
        map.put("Etc/GMT-4", p.t(14400, 0));
        map.put("Etc/GMT-3", p.t(10800, 0));
        map.put("Etc/GMT-2", p.t(7200, 0));
        map.put("Etc/GMT-1", p.t(3600, 0));
        map.put("Etc/GMT+1", p.t(-3600, 0));
        map.put("Etc/GMT+2", p.t(-7200, 0));
        map.put("Etc/GMT+3", p.t(-10800, 0));
        map.put("Etc/GMT+4", p.t(-14400, 0));
        map.put("Etc/GMT+5", p.t(-18000, 0));
        map.put("Etc/GMT+6", p.t(-21600, 0));
        map.put("Etc/GMT+7", p.t(-25200, 0));
        map.put("Etc/GMT+8", p.t(-28800, 0));
        map.put("Etc/GMT+9", p.t(-32400, 0));
        map.put("Etc/GMT+10", p.t(-36000, 0));
        map.put("Etc/GMT+11", p.t(-39600, 0));
        map.put("Etc/GMT+12", p.t(-43200, 0));
    }

    public static List<k> z() {
        return f114310h.f114329a;
    }

    public abstract p B(net.time4j.base.f fVar);

    public String D(net.time4j.tz.d dVar, Locale locale) {
        return E(G(), dVar, locale);
    }

    public abstract m F();

    public abstract k G();

    public abstract p H(net.time4j.base.a aVar, net.time4j.base.g gVar);

    public abstract p I(net.time4j.base.f fVar);

    public abstract p N(net.time4j.base.f fVar);

    public abstract o O();

    public abstract boolean T(net.time4j.base.f fVar);

    public abstract boolean U();

    public abstract boolean V(net.time4j.base.a aVar, net.time4j.base.g gVar);

    public void d(Appendable appendable) throws IOException {
        StringBuilder sbA = androidx.fragment.app.a.a(4096, "Start Of Dump =>");
        String str = f114303a;
        androidx.constraintlayout.core.dsl.p.a(sbA, str, "*** Timezone-ID:", str, ">>> ");
        sbA.append(G().b());
        sbA.append(str);
        if (U()) {
            sbA.append("*** Fixed offset:");
            sbA.append(str);
            sbA.append(">>> ");
            sbA.append(F().g());
            sbA.append(str);
        } else {
            sbA.append("*** Strategy:");
            sbA.append(str);
            sbA.append(">>> ");
            sbA.append(O());
            sbA.append(str);
            m mVarF = F();
            sbA.append("*** History:");
            sbA.append(str);
            if (mVarF == null) {
                sbA.append(">>> Not public!");
                sbA.append(str);
            } else {
                mVarF.d(sbA);
            }
        }
        sbA.append("<= End Of Dump");
        sbA.append(str);
        appendable.append(sbA.toString());
    }

    public abstract l h0(o oVar);
}