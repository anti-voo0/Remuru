package net.time4j.calendar.bahai;

import java.util.Locale;
import net.time4j.format.u;

/* JADX INFO: compiled from: BadiMonth.java */
/* JADX INFO: loaded from: classes7.dex */
public enum e implements b {
    BAHA,
    JALAL,
    JAMAL,
    AZAMAT,
    NUR,
    RAHMAT,
    KALIMAT,
    KAMAL,
    ASMA,
    IZZAT,
    MASHIYYAT,
    ILM,
    QUDRAT,
    QAWL,
    MASAIL,
    SHARAF,
    SULTAN,
    MULK,
    ALA;

    private static u a(Locale locale, f fVar) {
        return net.time4j.format.b.d("bahai", locale).p("M", e.class, fVar.a());
    }

    public static e e(int i10) {
        if (i10 < 1 || i10 > 19) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Out of range: ", i10));
        }
        return values()[i10 - 1];
    }

    public String b(Locale locale) {
        return a(locale, f.TRANSCRIPTION).g(this);
    }

    public String c(Locale locale) {
        return a(locale, f.MEANING).g(this);
    }

    public int d() {
        return ordinal() + 1;
    }
}