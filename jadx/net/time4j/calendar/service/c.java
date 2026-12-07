package net.time4j.calendar.service;

import java.util.Locale;
import net.time4j.engine.z;

/* JADX INFO: compiled from: GenericDatePatterns.java */
/* JADX INFO: loaded from: classes7.dex */
public final class c {
    private c() {
    }

    public static String a(String str, z zVar, Locale locale) {
        net.time4j.format.e eVarB = net.time4j.format.e.b(zVar.a());
        if (str.equals("iso8601")) {
            return net.time4j.format.b.t(eVarB, locale);
        }
        String str2 = "F(" + Character.toLowerCase(eVarB.name().charAt(0)) + ')';
        net.time4j.i18n.e eVarJ = d.j(str, locale);
        if (!eVarJ.c(str2)) {
            eVarJ = d.j("generic", locale);
        }
        return eVarJ.g(str2);
    }
}