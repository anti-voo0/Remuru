package net.time4j.calendar.frenchrev;

import androidx.appcompat.view.g;
import java.util.Locale;
import java.util.Map;
import net.time4j.format.m;
import net.time4j.format.x;

/* JADX INFO: compiled from: DayOfDecade.java */
/* JADX INFO: loaded from: classes7.dex */
public enum a {
    PRIMIDI,
    DUODI,
    TRIDI,
    QUARTIDI,
    QUINTIDI,
    SEXTIDI,
    SEPTIDI,
    OCTIDI,
    NONIDI,
    DECADI;

    public static a d(int i10) {
        if (i10 < 1 || i10 > 10) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Out of range: ", i10));
        }
        return values()[i10 - 1];
    }

    public String a(Locale locale) {
        return b(locale, x.WIDE, m.FORMAT);
    }

    public String b(Locale locale, x xVar, m mVar) {
        net.time4j.format.b bVarD = net.time4j.format.b.d("frenchrev", locale);
        String str = xVar == x.NARROW ? "N" : mVar == m.FORMAT ? "w" : "W";
        Map<String, String> mapO = bVarD.o();
        StringBuilder sbA = g.a("D(", str, ")_");
        sbA.append(c());
        return mapO.get(sbA.toString());
    }

    public int c() {
        return ordinal() + 1;
    }
}