package org.jsoup.internal;

import java.util.Locale;
import org.jsoup.nodes.f;

/* JADX INFO: compiled from: Normalizer.java */
/* JADX INFO: loaded from: classes7.dex */
public final class g {
    public static String a(String str) {
        return str != null ? str.toLowerCase(Locale.ROOT) : "";
    }

    public static String b(String str) {
        return a(str).trim();
    }

    public static String c(String str, boolean z10) {
        return z10 ? a(str) : b(str);
    }

    public static String d(String str) {
        return org.jsoup.nodes.a.d(str, f.a.EnumC1285a.xml);
    }
}