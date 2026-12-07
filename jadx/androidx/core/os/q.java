package androidx.core.os;

import androidx.annotation.m1;
import androidx.annotation.x0;
import androidx.camera.camera2.internal.y4;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: LocaleListCompatWrapper.java */
/* JADX INFO: loaded from: classes2.dex */
final class q implements r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Locale[] f43258c = new Locale[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Locale f43259d = new Locale("en", "XA");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Locale f43260e = new Locale("ar", "XB");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Locale f43261f = p.b("en-Latn");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Locale[] f43262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f43263b;

    /* JADX INFO: compiled from: LocaleListCompatWrapper.java */
    @x0(21)
    static class a {
        private a() {
        }

        static String a(Locale locale) {
            return locale.getScript();
        }
    }

    q(Locale... localeArr) {
        if (localeArr.length == 0) {
            this.f43262a = f43258c;
            this.f43263b = "";
            return;
        }
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < localeArr.length; i10++) {
            Locale locale = localeArr[i10];
            if (locale == null) {
                throw new NullPointerException(y4.a("list[", i10, "] is null"));
            }
            if (!hashSet.contains(locale)) {
                Locale locale2 = (Locale) locale.clone();
                arrayList.add(locale2);
                k(sb2, locale2);
                if (i10 < localeArr.length - 1) {
                    sb2.append(StringUtil.COMMA);
                }
                hashSet.add(locale2);
            }
        }
        this.f43262a = (Locale[]) arrayList.toArray(new Locale[0]);
        this.f43263b = sb2.toString();
    }

    private Locale d(Collection<String> collection, boolean z10) {
        int iF = f(collection, z10);
        if (iF == -1) {
            return null;
        }
        return this.f43262a[iF];
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int f(Collection<String> collection, boolean z10) {
        int iG;
        Locale[] localeArr = this.f43262a;
        if (localeArr.length == 1) {
            return 0;
        }
        if (localeArr.length == 0) {
            return -1;
        }
        if (z10) {
            iG = g(f43261f);
            if (iG == 0) {
                return 0;
            }
            if (iG >= Integer.MAX_VALUE) {
            }
        } else {
            iG = Integer.MAX_VALUE;
        }
        Iterator<String> it = collection.iterator();
        while (it.hasNext()) {
            int iG2 = g(p.b(it.next()));
            if (iG2 == 0) {
                return 0;
            }
            if (iG2 < iG) {
                iG = iG2;
            }
        }
        if (iG == Integer.MAX_VALUE) {
            return 0;
        }
        return iG;
    }

    private int g(Locale locale) {
        int i10 = 0;
        while (true) {
            Locale[] localeArr = this.f43262a;
            if (i10 >= localeArr.length) {
                return Integer.MAX_VALUE;
            }
            if (j(locale, localeArr[i10]) > 0) {
                return i10;
            }
            i10++;
        }
    }

    private static String h(Locale locale) {
        String script = locale.getScript();
        return !script.isEmpty() ? script : "";
    }

    private static boolean i(Locale locale) {
        return f43259d.equals(locale) || f43260e.equals(locale);
    }

    @androidx.annotation.g0(from = 0, to = 1)
    private static int j(Locale locale, Locale locale2) {
        if (locale.equals(locale2)) {
            return 1;
        }
        if (!locale.getLanguage().equals(locale2.getLanguage()) || i(locale) || i(locale2)) {
            return 0;
        }
        String strH = h(locale);
        if (!strH.isEmpty()) {
            return strH.equals(h(locale2)) ? 1 : 0;
        }
        String country = locale.getCountry();
        return (country.isEmpty() || country.equals(locale2.getCountry())) ? 1 : 0;
    }

    @m1
    static void k(StringBuilder sb2, Locale locale) {
        sb2.append(locale.getLanguage());
        String country = locale.getCountry();
        if (country == null || country.isEmpty()) {
            return;
        }
        sb2.append(org.objectweb.asm.signature.b.f117578c);
        sb2.append(locale.getCountry());
    }

    @Override // androidx.core.os.r
    public String a() {
        return this.f43263b;
    }

    @Override // androidx.core.os.r
    public Locale b(String[] strArr) {
        return d(Arrays.asList(strArr), false);
    }

    @Override // androidx.core.os.r
    public int c(Locale locale) {
        int i10 = 0;
        while (true) {
            Locale[] localeArr = this.f43262a;
            if (i10 >= localeArr.length) {
                return -1;
            }
            if (localeArr[i10].equals(locale)) {
                return i10;
            }
            i10++;
        }
    }

    @Override // androidx.core.os.r
    public Object e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        Locale[] localeArr = ((q) obj).f43262a;
        if (this.f43262a.length != localeArr.length) {
            return false;
        }
        int i10 = 0;
        while (true) {
            Locale[] localeArr2 = this.f43262a;
            if (i10 >= localeArr2.length) {
                return true;
            }
            if (!localeArr2[i10].equals(localeArr[i10])) {
                return false;
            }
            i10++;
        }
    }

    @Override // androidx.core.os.r
    public Locale get(int i10) {
        if (i10 < 0) {
            return null;
        }
        Locale[] localeArr = this.f43262a;
        if (i10 < localeArr.length) {
            return localeArr[i10];
        }
        return null;
    }

    public int hashCode() {
        int iHashCode = 1;
        for (Locale locale : this.f43262a) {
            iHashCode = (iHashCode * 31) + locale.hashCode();
        }
        return iHashCode;
    }

    @Override // androidx.core.os.r
    public boolean isEmpty() {
        return this.f43262a.length == 0;
    }

    @Override // androidx.core.os.r
    public int size() {
        return this.f43262a.length;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("[");
        int i10 = 0;
        while (true) {
            Locale[] localeArr = this.f43262a;
            if (i10 >= localeArr.length) {
                sb2.append("]");
                return sb2.toString();
            }
            sb2.append(localeArr[i10]);
            if (i10 < this.f43262a.length - 1) {
                sb2.append(StringUtil.COMMA);
            }
            i10++;
        }
    }
}