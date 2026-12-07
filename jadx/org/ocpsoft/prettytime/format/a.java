package org.ocpsoft.prettytime.format;

import android.support.v4.media.b;
import androidx.constraintlayout.core.dsl.p;
import java.util.regex.Pattern;
import org.ocpsoft.prettytime.Duration;
import org.ocpsoft.prettytime.TimeFormat;

/* JADX INFO: compiled from: SimpleTimeFormat.java */
/* JADX INFO: loaded from: classes7.dex */
public class a implements TimeFormat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f117814a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f117815b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f117816c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f117817d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f117818e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f117819f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f117820g = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f117821h = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f117822i = "";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f117823j = "";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f117824k = "";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f117825l = 50;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f117812p = "%u";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f117809m = "-";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f117810n = "%s";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f117811o = "%n";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Pattern f117813q = Pattern.compile("\\s{2,}");

    private String e(String str, String str2, long j10) {
        return i(j10).replace("%s", str).replace("%n", String.valueOf(j10)).replace("%u", str2);
    }

    private String f(Duration duration, boolean z10) {
        return e(l(duration), g(duration, z10), k(duration, z10));
    }

    private String j(Duration duration) {
        return (!duration.b() || this.f117817d == null || this.f117816c.length() <= 0) ? (!duration.e() || this.f117819f == null || this.f117818e.length() <= 0) ? this.f117815b : this.f117819f : this.f117817d;
    }

    private String l(Duration duration) {
        return duration.f() < 0 ? "-" : "";
    }

    private String m(Duration duration) {
        String str;
        String str2;
        return (!duration.b() || (str2 = this.f117816c) == null || str2.length() <= 0) ? (!duration.e() || (str = this.f117818e) == null || str.length() <= 0) ? this.f117814a : this.f117818e : this.f117816c;
    }

    @Override // org.ocpsoft.prettytime.TimeFormat
    public String a(Duration duration, String str) {
        StringBuilder sb2 = new StringBuilder();
        if (duration.e()) {
            p.a(sb2, this.f117823j, " ", str, " ");
            sb2.append(this.f117824k);
        } else {
            p.a(sb2, this.f117821h, " ", str, " ");
            sb2.append(this.f117822i);
        }
        return f117813q.matcher(sb2).replaceAll(" ").trim();
    }

    @Override // org.ocpsoft.prettytime.TimeFormat
    public String b(Duration duration) {
        return f(duration, true);
    }

    @Override // org.ocpsoft.prettytime.TimeFormat
    public String c(Duration duration, String str) {
        return a(duration, str);
    }

    @Override // org.ocpsoft.prettytime.TimeFormat
    public String d(Duration duration) {
        return f(duration, false);
    }

    protected String g(Duration duration, boolean z10) {
        return (Math.abs(k(duration, z10)) == 0 || Math.abs(k(duration, z10)) > 1) ? j(duration) : m(duration);
    }

    public String h() {
        return this.f117820g;
    }

    protected String i(long j10) {
        return this.f117820g;
    }

    protected long k(Duration duration, boolean z10) {
        return Math.abs(z10 ? duration.d(this.f117825l) : duration.f());
    }

    public a n(String str) {
        this.f117817d = str;
        return this;
    }

    public a o(String str) {
        this.f117821h = str.trim();
        return this;
    }

    public a p(String str) {
        this.f117816c = str;
        return this;
    }

    public a q(String str) {
        this.f117822i = str.trim();
        return this;
    }

    public a r(String str) {
        this.f117819f = str;
        return this;
    }

    public a s(String str) {
        this.f117823j = str.trim();
        return this;
    }

    public a t(String str) {
        this.f117818e = str;
        return this;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("SimpleTimeFormat [pattern=");
        sb2.append(this.f117820g);
        sb2.append(", futurePrefix=");
        sb2.append(this.f117821h);
        sb2.append(", futureSuffix=");
        sb2.append(this.f117822i);
        sb2.append(", pastPrefix=");
        sb2.append(this.f117823j);
        sb2.append(", pastSuffix=");
        sb2.append(this.f117824k);
        sb2.append(", roundingTolerance=");
        return b.a(sb2, this.f117825l, "]");
    }

    public a u(String str) {
        this.f117824k = str.trim();
        return this;
    }

    public a v(String str) {
        this.f117820g = str;
        return this;
    }

    public a w(String str) {
        this.f117815b = str;
        return this;
    }

    public a x(int i10) {
        this.f117825l = i10;
        return this;
    }

    public a y(String str) {
        this.f117814a = str;
        return this;
    }
}