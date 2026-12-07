package net.time4j.calendar;

import java.util.Locale;

/* JADX INFO: compiled from: Evangelist.java */
/* JADX INFO: loaded from: classes7.dex */
public enum r {
    MATTHEW,
    MARK,
    LUKE,
    JOHN;

    public String a(Locale locale) {
        return net.time4j.format.b.d("generic", locale).p("EV", r.class, new String[0]).g(this);
    }
}