package net.time4j.calendar;

import java.util.Locale;

/* JADX INFO: compiled from: HijriEra.java */
/* JADX INFO: loaded from: classes7.dex */
public enum y implements net.time4j.engine.j {
    ANNO_HEGIRAE;

    public String a(Locale locale) {
        return b(locale, net.time4j.format.x.WIDE);
    }

    public String b(Locale locale, net.time4j.format.x xVar) {
        return net.time4j.format.b.d("islamic", locale).c(xVar).g(this);
    }
}