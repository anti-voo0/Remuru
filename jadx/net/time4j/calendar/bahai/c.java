package net.time4j.calendar.bahai;

import java.util.Locale;
import net.time4j.engine.j;
import net.time4j.format.u;
import net.time4j.format.x;

/* JADX INFO: compiled from: BadiEra.java */
/* JADX INFO: loaded from: classes7.dex */
public enum c implements j {
    BAHAI;

    /* JADX INFO: compiled from: BadiEra.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f113146a;

        static {
            int[] iArr = new int[x.values().length];
            f113146a = iArr;
            try {
                iArr[x.WIDE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f113146a[x.ABBREVIATED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f113146a[x.SHORT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f113146a[x.NARROW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static u a(Locale locale, x xVar) {
        String str;
        int i10 = a.f113146a[xVar.ordinal()];
        if (i10 == 1) {
            str = "w";
        } else if (i10 == 2 || i10 == 3) {
            str = "a";
        } else {
            if (i10 != 4) {
                throw new UnsupportedOperationException(xVar.name());
            }
            str = "n";
        }
        return net.time4j.format.b.d("bahai", locale).p("E", c.class, str);
    }

    public String b(Locale locale, x xVar) {
        return a(locale, xVar).g(this);
    }
}