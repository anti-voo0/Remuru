package net.time4j.calendar.frenchrev;

import java.util.Locale;
import net.time4j.format.m;

/* JADX INFO: compiled from: Sansculottides.java */
/* JADX INFO: loaded from: classes7.dex */
public enum f {
    COMPLEMENTARY_DAY_1,
    COMPLEMENTARY_DAY_2,
    COMPLEMENTARY_DAY_3,
    COMPLEMENTARY_DAY_4,
    COMPLEMENTARY_DAY_5,
    LEAP_DAY;

    public static f c(int i10) {
        if (i10 < 1 || i10 > 6) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Out of range: ", i10));
        }
        return values()[i10 - 1];
    }

    public String a(Locale locale, m mVar) {
        net.time4j.format.b bVarD = net.time4j.format.b.d("frenchrev", locale);
        StringBuilder sb2 = new StringBuilder("S(");
        m mVar2 = m.STANDALONE;
        sb2.append(mVar == mVar2 ? "W" : "w");
        sb2.append(")_");
        sb2.append(b());
        String str = bVarD.o().get(sb2.toString());
        if (str != null || mVar != mVar2) {
            return str;
        }
        return bVarD.o().get("S(w)_" + b());
    }

    public int b() {
        return ordinal() + 1;
    }
}