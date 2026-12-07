package com.google.firebase.messaging;

import android.text.TextUtils;
import com.google.android.gms.common.internal.Objects;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: TopicOperation.java */
/* JADX INFO: loaded from: classes5.dex */
final class g1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.m1
    static final String f89873d = "!";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f89874e = "/topics/";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f89875f = "[a-zA-Z0-9-_.~%]{1,900}";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f89876g = Pattern.compile("[a-zA-Z0-9-_.~%]{1,900}");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f89877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f89878b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f89879c;

    private g1(String str, String str2) {
        this.f89877a = d(str2, str);
        this.f89878b = str;
        this.f89879c = androidx.camera.core.impl.utils.i.a(str, "!", str2);
    }

    @androidx.annotation.q0
    static g1 a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split("!", -1);
        if (strArrSplit.length != 2) {
            return null;
        }
        return new g1(strArrSplit[0], strArrSplit[1]);
    }

    @androidx.annotation.o0
    private static String d(String str, String str2) {
        if (str != null && str.startsWith("/topics/")) {
            String.format("Format /topics/topic-name is deprecated. Only 'topic-name' should be used in %s.", str2);
            str = str.substring(8);
        }
        if (str == null || !f89876g.matcher(str).matches()) {
            throw new IllegalArgumentException(String.format("Invalid topic name: %s does not match the allowed format %s.", str, "[a-zA-Z0-9-_.~%]{1,900}"));
        }
        return str;
    }

    public static g1 f(@androidx.annotation.o0 String str) {
        return new g1("S", str);
    }

    public static g1 g(@androidx.annotation.o0 String str) {
        return new g1("U", str);
    }

    public String b() {
        return this.f89878b;
    }

    public String c() {
        return this.f89877a;
    }

    public String e() {
        return this.f89879c;
    }

    public boolean equals(@androidx.annotation.q0 Object obj) {
        if (!(obj instanceof g1)) {
            return false;
        }
        g1 g1Var = (g1) obj;
        return this.f89877a.equals(g1Var.f89877a) && this.f89878b.equals(g1Var.f89878b);
    }

    public int hashCode() {
        return Objects.hashCode(this.f89878b, this.f89877a);
    }
}