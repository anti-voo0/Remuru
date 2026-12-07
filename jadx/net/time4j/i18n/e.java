package net.time4j.i18n;

import androidx.fragment.app.v0;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.MissingResourceException;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.apache.commons.io.j;

/* JADX INFO: compiled from: PropertyBundle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ConcurrentMap<b, a> f114017e = new ConcurrentHashMap(32);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ReferenceQueue<Object> f114018f = new ReferenceQueue<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f114019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, String> f114020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f114021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Locale f114022d;

    /* JADX INFO: compiled from: PropertyBundle.java */
    private static class a extends SoftReference<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private b f114023a;

        a(e eVar, b bVar) {
            super(eVar, e.f114018f);
            this.f114023a = bVar;
        }
    }

    /* JADX INFO: compiled from: PropertyBundle.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f114024a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Locale f114025b;

        b(String str, Locale locale) {
            this.f114024a = str;
            this.f114025b = locale;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f114024a.equals(bVar.f114024a) && this.f114025b.equals(bVar.f114025b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (this.f114024a.hashCode() << 3) ^ this.f114025b.hashCode();
        }

        public String toString() {
            return this.f114024a + "/" + this.f114025b;
        }
    }

    private e(g gVar, String str, Locale locale) throws IOException {
        int i10;
        this.f114019a = null;
        this.f114021c = str;
        this.f114022d = locale;
        HashMap map = new HashMap();
        while (true) {
            String strB = gVar.b();
            if (strB == null) {
                this.f114020b = Collections.unmodifiableMap(map);
                return;
            }
            String strTrim = strB.trim();
            if (!strTrim.isEmpty() && strTrim.charAt(0) != '#') {
                int length = strTrim.length();
                int i11 = 0;
                while (true) {
                    if (i11 < length) {
                        if (strTrim.charAt(i11) == '=' && (i10 = i11 + 1) < length) {
                            map.put(strTrim.substring(0, i11), strTrim.substring(i10));
                            break;
                        }
                        i11++;
                    } else {
                        break;
                    }
                }
            }
        }
    }

    public static void b() {
        while (f114018f.poll() != null) {
        }
        f114017e.clear();
    }

    public static List<Locale> d(Locale locale) {
        String strA = d.a(locale);
        String country = locale.getCountry();
        String variant = locale.getVariant();
        LinkedList linkedList = new LinkedList();
        if (!variant.isEmpty()) {
            linkedList.add(new Locale(strA, country, variant));
        }
        if (!country.isEmpty()) {
            linkedList.add(new Locale(strA, country, ""));
        }
        if (!strA.isEmpty()) {
            linkedList.add(new Locale(strA, "", ""));
            if (strA.equals("nn")) {
                linkedList.add(new Locale("nb", "", ""));
            }
        }
        linkedList.add(Locale.ROOT);
        return linkedList;
    }

    public static e i(String str, Locale locale) {
        e eVar;
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Base name must not be empty.");
        }
        if (locale == null) {
            throw new NullPointerException("Missing locale.");
        }
        b bVar = new b(str, locale);
        a aVar = f114017e.get(bVar);
        if (aVar != null && (eVar = aVar.get()) != null) {
            return eVar;
        }
        while (true) {
            Reference<? extends Object> referencePoll = f114018f.poll();
            if (referencePoll == null) {
                break;
            }
            f114017e.remove(((a) referencePoll).f114023a);
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Locale> it = d(locale).iterator();
        while (it.hasNext()) {
            try {
                e eVarJ = j(str, it.next());
                if (eVarJ != null) {
                    arrayList.add(eVarJ);
                }
            } catch (IOException e10) {
                throw new IllegalStateException(e10);
            }
        }
        if (arrayList.isEmpty()) {
            throw new MissingResourceException("Cannot find resource bundle for: " + k(str, locale), e.class.getName(), "");
        }
        for (int size = arrayList.size() - 1; size >= 1; size--) {
            int i10 = size - 1;
            arrayList.set(i10, ((e) arrayList.get(i10)).l((e) arrayList.get(size)));
        }
        e eVar2 = (e) arrayList.get(0);
        f114017e.putIfAbsent(bVar, new a(eVar2, bVar));
        return eVar2;
    }

    private static e j(String str, Locale locale) throws Throwable {
        int iIndexOf = str.indexOf(47);
        String strSubstring = str.substring(0, iIndexOf);
        String strK = k(str.substring(iIndexOf + 1), locale);
        InputStream inputStreamE = net.time4j.base.d.c().e(net.time4j.base.d.c().f(strSubstring, e.class, strK), true);
        g gVar = null;
        if (inputStreamE == null) {
            try {
                inputStreamE = net.time4j.base.d.c().d(e.class, strK, true);
            } catch (IOException unused) {
                return null;
            }
        }
        if (inputStreamE == null) {
            return null;
        }
        try {
            g gVar2 = new g(inputStreamE);
            try {
                e eVar = new e(gVar2, str, locale);
                gVar2.close();
                return eVar;
            } catch (Throwable th) {
                th = th;
                gVar = gVar2;
                if (gVar != null) {
                    gVar.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static String k(String str, Locale locale) {
        String strA = d.a(locale);
        String country = locale.getCountry();
        String variant = locale.getVariant();
        StringBuilder sb2 = new StringBuilder(str.length() + 20);
        sb2.append(str.replace(j.f116242a, '/'));
        if (!strA.isEmpty()) {
            sb2.append('_');
            sb2.append(strA);
            if (!variant.isEmpty()) {
                sb2.append('_');
                sb2.append(country);
                sb2.append('_');
                sb2.append(variant);
            } else if (!country.isEmpty()) {
                sb2.append('_');
                sb2.append(country);
            }
        }
        sb2.append(".properties");
        return sb2.toString();
    }

    private e l(e eVar) {
        return eVar == null ? this : new e(this, eVar);
    }

    public boolean c(String str) {
        if (str == null) {
            throw new NullPointerException("Missing resource key.");
        }
        e eVar = this;
        while (eVar.f114020b.get(str) == null) {
            eVar = eVar.f114019a;
            if (eVar == null) {
                return false;
            }
        }
        return true;
    }

    public Set<String> e() {
        return this.f114020b.keySet();
    }

    public Locale f() {
        return this.f114022d;
    }

    public String g(String str) {
        if (str == null) {
            throw new NullPointerException("Missing resource key.");
        }
        e eVar = this;
        do {
            String str2 = eVar.f114020b.get(str);
            if (str2 != null) {
                return str2;
            }
            eVar = eVar.f114019a;
        } while (eVar != null);
        throw new MissingResourceException(v0.a(new StringBuilder("Cannot find property resource for: "), k(this.f114021c, this.f114022d), "=>", str), e.class.getName(), str);
    }

    public Set<String> h() {
        HashSet hashSet = new HashSet(this.f114020b.keySet());
        e eVar = this;
        while (true) {
            eVar = eVar.f114019a;
            if (eVar == null) {
                return Collections.unmodifiableSet(hashSet);
            }
            hashSet.addAll(eVar.f114020b.keySet());
        }
    }

    private e(e eVar, e eVar2) {
        this.f114019a = eVar2;
        this.f114021c = eVar.f114021c;
        this.f114022d = eVar.f114022d;
        this.f114020b = eVar.f114020b;
    }
}