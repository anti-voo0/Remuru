package com.google.android.datatransport.cct;

import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.android.datatransport.runtime.i;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: CCTDestination.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final String f77227d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final String f77228e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f77229f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Set<com.google.android.datatransport.e> f77232i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f77233j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f77234k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final String f77235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    private final String f77236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String f77226c = "cct";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f77230g = "1$";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f77231h = "\\";

    static {
        String strA = e.a("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        f77227d = strA;
        String strA2 = e.a("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        f77228e = strA2;
        String strA3 = e.a("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        f77229f = strA3;
        f77232i = Collections.unmodifiableSet(new HashSet(Arrays.asList(com.google.android.datatransport.e.b("proto"), com.google.android.datatransport.e.b("json"))));
        f77233j = new a(strA, null);
        f77234k = new a(strA2, strA3);
    }

    public a(@o0 String str, @q0 String str2) {
        this.f77235a = str;
        this.f77236b = str2;
    }

    @o0
    static String c(@o0 byte[] bArr) {
        return new String(bArr, Charset.forName("UTF-8"));
    }

    @o0
    static byte[] d(@o0 String str) {
        return str.getBytes(Charset.forName("UTF-8"));
    }

    @o0
    public static a e(@o0 byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (!str.startsWith("1$")) {
            throw new IllegalArgumentException("Version marker missing from extras");
        }
        String[] strArrSplit = str.substring(2).split(Pattern.quote("\\"), 2);
        if (strArrSplit.length != 2) {
            throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
        }
        String str2 = strArrSplit[0];
        if (str2.isEmpty()) {
            throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
        }
        String str3 = strArrSplit[1];
        if (str3.isEmpty()) {
            str3 = null;
        }
        return new a(str2, str3);
    }

    @Override // com.google.android.datatransport.runtime.i
    public Set<com.google.android.datatransport.e> a() {
        return f77232i;
    }

    @q0
    public byte[] b() {
        String str = this.f77236b;
        if (str == null && this.f77235a == null) {
            return null;
        }
        String str2 = this.f77235a;
        if (str == null) {
            str = "";
        }
        return String.format("%s%s%s%s", "1$", str2, "\\", str).getBytes(Charset.forName("UTF-8"));
    }

    @q0
    public String f() {
        return this.f77236b;
    }

    @o0
    public String g() {
        return this.f77235a;
    }

    @Override // com.google.android.datatransport.runtime.h
    @q0
    public byte[] getExtras() {
        return b();
    }

    @Override // com.google.android.datatransport.runtime.h
    @o0
    public String getName() {
        return "cct";
    }
}