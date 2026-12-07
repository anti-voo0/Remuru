package net.time4j.calendar;

import java.util.Locale;

/* JADX INFO: compiled from: IndianEra.java */
/* JADX INFO: loaded from: classes7.dex */
public enum a0 implements net.time4j.engine.j {
    SAKA;

    public String a(Locale locale) {
        return b(locale, net.time4j.format.x.WIDE);
    }

    public String b(Locale locale, net.time4j.format.x xVar) {
        return net.time4j.format.b.d("indian", locale).c(xVar).g(this);
    }
}