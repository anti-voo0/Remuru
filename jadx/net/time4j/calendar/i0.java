package net.time4j.calendar;

import java.util.Locale;

/* JADX INFO: compiled from: PersianEra.java */
/* JADX INFO: loaded from: classes7.dex */
public enum i0 implements net.time4j.engine.j {
    ANNO_PERSICO;

    public String a(Locale locale) {
        return b(locale, net.time4j.format.x.WIDE);
    }

    public String b(Locale locale, net.time4j.format.x xVar) {
        return net.time4j.format.b.d("persian", locale).c(xVar).g(this);
    }
}