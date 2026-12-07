package com.google.zxing.client.result;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: URIResultParser.java */
/* JADX INFO: loaded from: classes5.dex */
public final class d0 extends u {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f90516g = Pattern.compile("[-._~:/?#\\[\\]@!$&'()*+,;=%A-Za-z0-9]+");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Pattern f90517h = Pattern.compile(":/*([^/@]+)@[^/]+");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Pattern f90518i = Pattern.compile("[a-zA-Z][a-zA-Z0-9+-.]+:");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Pattern f90519j = Pattern.compile("([a-zA-Z0-9\\-]+\\.){1,6}[a-zA-Z]{2,}(:\\d{1,5})?(/|\\?|$)");

    static boolean q(String str) {
        if (str.contains(" ")) {
            return false;
        }
        Matcher matcher = f90518i.matcher(str);
        if (matcher.find() && matcher.start() == 0) {
            return true;
        }
        Matcher matcher2 = f90519j.matcher(str);
        return matcher2.find() && matcher2.start() == 0;
    }

    static boolean r(String str) {
        return !f90516g.matcher(str).matches() || f90517h.matcher(str).find();
    }

    @Override // com.google.zxing.client.result.u
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public c0 k(com.google.zxing.n nVar) {
        String strC = u.c(nVar);
        if (strC.startsWith("URL:") || strC.startsWith("URI:")) {
            return new c0(strC.substring(4).trim(), null);
        }
        String strTrim = strC.trim();
        if (!q(strTrim) || r(strTrim)) {
            return null;
        }
        return new c0(strTrim, null);
    }
}