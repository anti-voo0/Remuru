package org.jsoup.parser;

/* JADX INFO: compiled from: ParseSettings.java */
/* JADX INFO: loaded from: classes7.dex */
public class q {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final q f117132c = new q(false, false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final q f117133d = new q(true, true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f117134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f117135b;

    public q(boolean z10, boolean z11) {
        this.f117134a = z10;
        this.f117135b = z11;
    }

    static String a(String str) {
        return org.jsoup.internal.g.b(str);
    }

    public String b(String str) {
        String strTrim = str.trim();
        return !this.f117135b ? org.jsoup.internal.g.a(strTrim) : strTrim;
    }

    org.jsoup.nodes.b c(org.jsoup.nodes.b bVar) {
        if (bVar != null && !this.f117135b) {
            bVar.a0();
        }
        return bVar;
    }

    public String d(String str) {
        String strTrim = str.trim();
        return !this.f117134a ? org.jsoup.internal.g.a(strTrim) : strTrim;
    }

    public boolean e() {
        return this.f117135b;
    }

    public boolean f() {
        return this.f117134a;
    }

    q(q qVar) {
        this(qVar.f117134a, qVar.f117135b);
    }
}