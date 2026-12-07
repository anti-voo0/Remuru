package net.time4j.calendar.bahai;

import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: BadiIntercalaryDays.java */
/* JADX INFO: loaded from: classes7.dex */
public enum d implements b {
    AYYAM_I_HA;

    public String a(Locale locale) {
        return net.time4j.format.b.d("bahai", locale).o().get("A");
    }

    public String b(Locale locale) {
        Map<String, String> mapO = net.time4j.format.b.d("bahai", locale).o();
        String str = mapO.get("a");
        return str == null ? mapO.get("A") : str;
    }
}