package com.google.common.net;

/* JADX INFO: compiled from: UrlEscapers.java */
/* JADX INFO: loaded from: classes4.dex */
@a
@com.google.common.annotations.b
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String f84574a = "-_.*";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final String f84575b = "-._~!$'()*,;&=@:";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.common.escape.h f84576c = new k("-_.*", true);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.common.escape.h f84577d = new k("-._~!$'()*,;&=@:+", false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final com.google.common.escape.h f84578e = new k("-._~!$'()*,;&=@:+/?", false);

    private l() {
    }

    public static com.google.common.escape.h a() {
        return f84576c;
    }

    public static com.google.common.escape.h b() {
        return f84578e;
    }

    public static com.google.common.escape.h c() {
        return f84577d;
    }
}