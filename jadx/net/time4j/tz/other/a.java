package net.time4j.tz.other;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Collections;
import java.util.Locale;
import java.util.Set;
import net.time4j.tz.d;
import net.time4j.tz.k;
import net.time4j.tz.l;
import net.time4j.tz.spi.c;

/* JADX INFO: compiled from: WindowsZone.java */
/* JADX INFO: loaded from: classes7.dex */
public final class a implements Comparable<a>, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Locale f114389a = new Locale("", "001");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c f114390b = new c();
    private static final long serialVersionUID = -6071278077083785308L;
    private final String name;

    private a(String str) {
        this.name = str;
    }

    private static void a(String str) {
        if (str.isEmpty() || !c.f114411c.keySet().contains(str)) {
            throw new IllegalArgumentException("Unknown windows zone: ".concat(str));
        }
    }

    public static Set<String> c() {
        return c.f114411c.keySet();
    }

    static String d() {
        return c.f114412d;
    }

    public static a e(String str) {
        a(str);
        return new a(str);
    }

    public static void f() {
        l.f0(f114390b);
    }

    public static String i(String str, Locale locale) {
        String strB = l.X(str).b();
        c cVar = f114390b;
        d dVar = d.LONG_STANDARD_TIME;
        String strG = cVar.g(strB, dVar, locale);
        return strG.isEmpty() ? cVar.g(strB, dVar, f114389a) : strG;
    }

    public static String j(k kVar, Locale locale) {
        return i(kVar.b(), locale);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        a(this.name);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(a aVar) {
        return this.name.compareTo(aVar.name);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            return this.name.equals(((a) obj).name);
        }
        return false;
    }

    public Set<k> g(Locale locale) {
        Set<k> set = c.f114411c.get(this.name).get(locale.getCountry());
        return set == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(set);
    }

    public k h(Locale locale) {
        Set<k> setG = g(locale);
        if (setG.size() != 1) {
            String country = locale.getCountry();
            if (!country.isEmpty() && !country.equals("001")) {
                setG = c.f114411c.get(this.name).get("001");
            }
        }
        if (setG.isEmpty()) {
            return null;
        }
        return setG.iterator().next();
    }

    public int hashCode() {
        return this.name.hashCode();
    }

    public String toString() {
        return this.name;
    }
}