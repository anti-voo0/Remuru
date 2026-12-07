package net.time4j.calendar;

import java.util.Locale;

/* JADX INFO: compiled from: MinguoEra.java */
/* JADX INFO: loaded from: classes7.dex */
public enum e0 implements net.time4j.engine.j {
    BEFORE_ROC,
    ROC;

    public String a(Locale locale) {
        return b(locale, net.time4j.format.x.WIDE);
    }

    public String b(Locale locale, net.time4j.format.x xVar) {
        return net.time4j.format.b.d("roc", locale).c(xVar).g(this);
    }
}