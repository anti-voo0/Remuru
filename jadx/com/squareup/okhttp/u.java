package com.squareup.okhttp;

import java.nio.charset.Charset;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: MediaType.java */
/* JADX INFO: loaded from: classes7.dex */
public final class u {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f95251e = "([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f95252f = "\"([^\"]*)\"";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f95253g = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Pattern f95254h = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f95255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f95256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f95257c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f95258d;

    private u(String str, String str2, String str3, String str4) {
        this.f95255a = str;
        this.f95256b = str2;
        this.f95257c = str3;
        this.f95258d = str4;
    }

    public static u c(String str) {
        Matcher matcher = f95253g.matcher(str);
        if (!matcher.lookingAt()) {
            return null;
        }
        String strGroup = matcher.group(1);
        Locale locale = Locale.US;
        String lowerCase = strGroup.toLowerCase(locale);
        String lowerCase2 = matcher.group(2).toLowerCase(locale);
        Matcher matcher2 = f95254h.matcher(str);
        String str2 = null;
        for (int iEnd = matcher.end(); iEnd < str.length(); iEnd = matcher2.end()) {
            matcher2.region(iEnd, str.length());
            if (!matcher2.lookingAt()) {
                return null;
            }
            String strGroup2 = matcher2.group(1);
            if (strGroup2 != null && strGroup2.equalsIgnoreCase("charset")) {
                String strGroup3 = matcher2.group(2) != null ? matcher2.group(2) : matcher2.group(3);
                if (str2 != null && !strGroup3.equalsIgnoreCase(str2)) {
                    throw new IllegalArgumentException("Multiple different charsets: ".concat(str));
                }
                str2 = strGroup3;
            }
        }
        return new u(str, lowerCase, lowerCase2, str2);
    }

    public Charset a() {
        String str = this.f95258d;
        if (str != null) {
            return Charset.forName(str);
        }
        return null;
    }

    public Charset b(Charset charset) {
        String str = this.f95258d;
        return str != null ? Charset.forName(str) : charset;
    }

    public String d() {
        return this.f95257c;
    }

    public String e() {
        return this.f95256b;
    }

    public boolean equals(Object obj) {
        return (obj instanceof u) && ((u) obj).f95255a.equals(this.f95255a);
    }

    public int hashCode() {
        return this.f95255a.hashCode();
    }

    public String toString() {
        return this.f95255a;
    }
}