package androidx.core.os;

import android.os.Build;
import android.os.LocaleList;
import androidx.annotation.e1;
import androidx.annotation.x0;
import java.util.Locale;

/* JADX INFO: compiled from: LocaleListCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public final class p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p f43254b = a(new Locale[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f43255a;

    /* JADX INFO: compiled from: LocaleListCompat.java */
    @x0(21)
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Locale[] f43256a = {new Locale("en", "XA"), new Locale("ar", "XB")};

        private a() {
        }

        static Locale a(String str) {
            return Locale.forLanguageTag(str);
        }

        private static boolean b(Locale locale) {
            for (Locale locale2 : f43256a) {
                if (locale2.equals(locale)) {
                    return true;
                }
            }
            return false;
        }

        static boolean c(Locale locale, Locale locale2) {
            if (locale.equals(locale2)) {
                return true;
            }
            if (!locale.getLanguage().equals(locale2.getLanguage()) || b(locale) || b(locale2)) {
                return false;
            }
            String strC = androidx.core.text.e.c(locale);
            if (!strC.isEmpty()) {
                return strC.equals(androidx.core.text.e.c(locale2));
            }
            String country = locale.getCountry();
            return country.isEmpty() || country.equals(locale2.getCountry());
        }
    }

    /* JADX INFO: compiled from: LocaleListCompat.java */
    @x0(24)
    static class b {
        private b() {
        }

        static LocaleList a(Locale... localeArr) {
            return new LocaleList(localeArr);
        }

        static LocaleList b() {
            return LocaleList.getAdjustedDefault();
        }

        static LocaleList c() {
            return LocaleList.getDefault();
        }
    }

    private p(r rVar) {
        this.f43255a = rVar;
    }

    public static p a(Locale... localeArr) {
        return o(new LocaleList(localeArr));
    }

    static Locale b(String str) {
        if (str.contains("-")) {
            String[] strArrSplit = str.split("-", -1);
            if (strArrSplit.length > 2) {
                return new Locale(strArrSplit[0], strArrSplit[1], strArrSplit[2]);
            }
            if (strArrSplit.length > 1) {
                return new Locale(strArrSplit[0], strArrSplit[1]);
            }
            if (strArrSplit.length == 1) {
                return new Locale(strArrSplit[0]);
            }
        } else {
            if (!str.contains("_")) {
                return new Locale(str);
            }
            String[] strArrSplit2 = str.split("_", -1);
            if (strArrSplit2.length > 2) {
                return new Locale(strArrSplit2[0], strArrSplit2[1], strArrSplit2[2]);
            }
            if (strArrSplit2.length > 1) {
                return new Locale(strArrSplit2[0], strArrSplit2[1]);
            }
            if (strArrSplit2.length == 1) {
                return new Locale(strArrSplit2[0]);
            }
        }
        throw new IllegalArgumentException(android.support.v4.media.d.a("Can not parse language tag: [", str, "]"));
    }

    public static p c(String str) {
        if (str == null || str.isEmpty()) {
            return f43254b;
        }
        String[] strArrSplit = str.split(",", -1);
        int length = strArrSplit.length;
        Locale[] localeArr = new Locale[length];
        for (int i10 = 0; i10 < length; i10++) {
            localeArr[i10] = a.a(strArrSplit[i10]);
        }
        return a(localeArr);
    }

    @e1(min = 1)
    public static p e() {
        return o(LocaleList.getAdjustedDefault());
    }

    @e1(min = 1)
    public static p f() {
        return o(LocaleList.getDefault());
    }

    public static p g() {
        return f43254b;
    }

    @x0(21)
    public static boolean k(Locale locale, Locale locale2) {
        return Build.VERSION.SDK_INT >= 33 ? LocaleList.matchesLanguageAndScript(locale, locale2) : a.c(locale, locale2);
    }

    @x0(24)
    public static p o(LocaleList localeList) {
        return new p(new s(localeList));
    }

    @x0(24)
    @Deprecated
    public static p p(Object obj) {
        return o((LocaleList) obj);
    }

    public Locale d(int i10) {
        return this.f43255a.get(i10);
    }

    public boolean equals(Object obj) {
        return (obj instanceof p) && this.f43255a.equals(((p) obj).f43255a);
    }

    public Locale h(String[] strArr) {
        return this.f43255a.b(strArr);
    }

    public int hashCode() {
        return this.f43255a.hashCode();
    }

    @androidx.annotation.g0(from = -1)
    public int i(Locale locale) {
        return this.f43255a.c(locale);
    }

    public boolean j() {
        return this.f43255a.isEmpty();
    }

    @androidx.annotation.g0(from = 0)
    public int l() {
        return this.f43255a.size();
    }

    public String m() {
        return this.f43255a.a();
    }

    public Object n() {
        return this.f43255a.e();
    }

    public String toString() {
        return this.f43255a.toString();
    }
}