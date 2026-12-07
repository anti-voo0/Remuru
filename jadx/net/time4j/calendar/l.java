package net.time4j.calendar;

import androidx.camera.camera2.internal.q2;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.io.StreamCorruptedException;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: EastAsianMonth.java */
/* JADX INFO: loaded from: classes7.dex */
public final class l implements Comparable<l>, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final net.time4j.engine.c<Character> f113331a = net.time4j.format.a.e("LEAP_MONTH_INDICATOR", Character.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final net.time4j.engine.c<Boolean> f113332b = net.time4j.format.a.e("LEAP_MONTH_IS_TRAILING", Boolean.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final l[] f113333c;
    private static final long serialVersionUID = 7544059597266533279L;
    private final int index;
    private final boolean leap;

    static {
        l[] lVarArr = new l[24];
        for (int i10 = 0; i10 < 12; i10++) {
            lVarArr[i10] = new l(i10, false);
            lVarArr[i10 + 12] = new l(i10, true);
        }
        f113333c = lVarArr;
    }

    private l(int i10, boolean z10) {
        this.index = i10;
        this.leap = z10;
    }

    public static l f(int i10) {
        if (i10 < 1 || i10 > 12) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Out of range: ", i10));
        }
        return f113333c[i10 - 1];
    }

    private Object readResolve() throws ObjectStreamException {
        try {
            return f113333c[this.index + (this.leap ? 12 : 0)];
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new StreamCorruptedException();
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(l lVar) {
        int i10 = this.index;
        int i11 = lVar.index;
        if (i10 < i11) {
            return -1;
        }
        if (i10 > i11) {
            return 1;
        }
        return this.leap ? !lVar.leap ? 1 : 0 : lVar.leap ? -1 : 0;
    }

    public String b(Locale locale, net.time4j.format.j jVar) {
        String strC = c(locale, jVar, net.time4j.format.a.f());
        String language = locale.getLanguage();
        return language.equals("zh") ? androidx.camera.core.k.a(strC, "月") : language.equals("ko") ? androidx.camera.core.k.a(strC, "월") : language.equals("ja") ? androidx.camera.core.k.a(strC, "月") : strC;
    }

    String c(Locale locale, net.time4j.format.j jVar, net.time4j.engine.d dVar) {
        StringBuilder sb2;
        Map<String, String> mapO = net.time4j.format.b.d("generic", locale).o();
        String strA = ec.b.a(jVar, ((Character) dVar.b(net.time4j.format.a.f113531m, Character.valueOf(jVar.j().charAt(0)))).charValue(), this.index + 1);
        if (!this.leap) {
            return strA;
        }
        boolean zBooleanValue = ((Boolean) dVar.b(f113332b, Boolean.valueOf("R".equals(mapO.get("leap-alignment"))))).booleanValue();
        char cCharValue = ((Character) dVar.b(f113331a, Character.valueOf(mapO.get("leap-indicator").charAt(0)))).charValue();
        if (zBooleanValue) {
            sb2 = new StringBuilder();
            sb2.append(strA);
            sb2.append(cCharValue);
        } else {
            sb2 = new StringBuilder();
            sb2.append(cCharValue);
            sb2.append(strA);
        }
        return sb2.toString();
    }

    public String d(Locale locale) {
        return net.time4j.format.b.d("japanese", locale).o().get("t" + (this.index + 1));
    }

    public boolean e() {
        return this.leap;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (this.index == lVar.index && this.leap == lVar.leap) {
                return true;
            }
        }
        return false;
    }

    public l g() {
        return f113333c[this.index + 12];
    }

    public int getNumber() {
        return this.index + 1;
    }

    public int hashCode() {
        return this.index + (this.leap ? 12 : 0);
    }

    public String toString() {
        String strValueOf = String.valueOf(this.index + 1);
        return this.leap ? q2.a("*", strValueOf) : strValueOf;
    }
}