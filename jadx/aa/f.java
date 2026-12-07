package aa;

import androidx.compose.animation.core.r1;
import androidx.compose.foundation.text.modifiers.k0;
import androidx.compose.runtime.internal.y0;
import androidx.room.c1;
import androidx.room.w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KidBrowserHistoryEntity.kt */
/* JADX INFO: loaded from: classes6.dex */
@w(tableName = "BrowserHistory")
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001Bc\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0015J\u0010\u0010\u0018\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0015J\u0010\u0010\u0019\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0015J\u0010\u0010\u001c\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0015J\u0010\u0010\u001d\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0015J\u0010\u0010\u001e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0015J\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0013J~\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\"\u0010\u0015J\u0010\u0010#\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b#\u0010\u001aJ\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b&\u0010'R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010(\u001a\u0004\b)\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010*\u001a\u0004\b+\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010*\u001a\u0004\b,\u0010\u0015R\u001a\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010*\u001a\u0004\b-\u0010\u0015R\u001a\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010*\u001a\u0004\b.\u0010\u0015R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010/\u001a\u0004\b0\u0010\u001aR\u001a\u0010\u000b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010*\u001a\u0004\b1\u0010\u0015R\u001a\u0010\f\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010*\u001a\u0004\b2\u0010\u0015R\u001a\u0010\r\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010*\u001a\u0004\b3\u0010\u0015R\u001a\u0010\u000e\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010*\u001a\u0004\b4\u0010\u0015R\u001a\u0010\u000f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010(\u001a\u0004\b5\u0010\u0013¨\u00066"}, d2 = {"Laa/f;", "", "", "id", "", "url", "iconUrl", "domain", "title", "", "intercept", "category", "categoryIn", "cCategory", "cCategoryIn", "accessed", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "a", "()J", "d", "()Ljava/lang/String;", "e", "f", "g", "h", "()I", "i", "j", "k", "b", "c", "l", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)Laa/f;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "u", "Ljava/lang/String;", "x", "t", "s", "w", "I", "v", "q", "r", "o", "p", "n", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 1)
public final class f {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f152l = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @c1(autoGenerate = true)
    @androidx.room.j(name = "Id")
    private final long f153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    @androidx.room.j(name = "Url")
    private final String f154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    @androidx.room.j(name = "IconUrl")
    private final String f155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    @androidx.room.j(name = "Domain")
    private final String f156d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    @androidx.room.j(name = "Title")
    private final String f157e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.room.j(name = "Intercept")
    private final int f158f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    @androidx.room.j(name = "Category")
    private final String f159g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    @androidx.room.j(name = "CategoryIn")
    private final String f160h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    @androidx.room.j(name = "CCategory")
    private final String f161i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    @androidx.room.j(name = "CCategoryIn")
    private final String f162j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @androidx.room.j(name = "Accessed")
    private final long f163k;

    public f(long j10, @qd.l String url, @qd.l String iconUrl, @qd.l String domain, @qd.l String title, int i10, @qd.l String category, @qd.l String categoryIn, @qd.l String cCategory, @qd.l String cCategoryIn, long j11) {
        Intrinsics.p(url, "url");
        Intrinsics.p(iconUrl, "iconUrl");
        Intrinsics.p(domain, "domain");
        Intrinsics.p(title, "title");
        Intrinsics.p(category, "category");
        Intrinsics.p(categoryIn, "categoryIn");
        Intrinsics.p(cCategory, "cCategory");
        Intrinsics.p(cCategoryIn, "cCategoryIn");
        this.f153a = j10;
        this.f154b = url;
        this.f155c = iconUrl;
        this.f156d = domain;
        this.f157e = title;
        this.f158f = i10;
        this.f159g = category;
        this.f160h = categoryIn;
        this.f161i = cCategory;
        this.f162j = cCategoryIn;
        this.f163k = j11;
    }

    public final long a() {
        return this.f153a;
    }

    @qd.l
    public final String b() {
        return this.f162j;
    }

    public final long c() {
        return this.f163k;
    }

    @qd.l
    public final String d() {
        return this.f154b;
    }

    @qd.l
    public final String e() {
        return this.f155c;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f153a == fVar.f153a && Intrinsics.g(this.f154b, fVar.f154b) && Intrinsics.g(this.f155c, fVar.f155c) && Intrinsics.g(this.f156d, fVar.f156d) && Intrinsics.g(this.f157e, fVar.f157e) && this.f158f == fVar.f158f && Intrinsics.g(this.f159g, fVar.f159g) && Intrinsics.g(this.f160h, fVar.f160h) && Intrinsics.g(this.f161i, fVar.f161i) && Intrinsics.g(this.f162j, fVar.f162j) && this.f163k == fVar.f163k;
    }

    @qd.l
    public final String f() {
        return this.f156d;
    }

    @qd.l
    public final String g() {
        return this.f157e;
    }

    public final int h() {
        return this.f158f;
    }

    public int hashCode() {
        return Long.hashCode(this.f163k) + k0.a(this.f162j, k0.a(this.f161i, k0.a(this.f160h, k0.a(this.f159g, r1.a(this.f158f, k0.a(this.f157e, k0.a(this.f156d, k0.a(this.f155c, k0.a(this.f154b, Long.hashCode(this.f153a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    @qd.l
    public final String i() {
        return this.f159g;
    }

    @qd.l
    public final String j() {
        return this.f160h;
    }

    @qd.l
    public final String k() {
        return this.f161i;
    }

    @qd.l
    public final f l(long j10, @qd.l String url, @qd.l String iconUrl, @qd.l String domain, @qd.l String title, int i10, @qd.l String category, @qd.l String categoryIn, @qd.l String cCategory, @qd.l String cCategoryIn, long j11) {
        Intrinsics.p(url, "url");
        Intrinsics.p(iconUrl, "iconUrl");
        Intrinsics.p(domain, "domain");
        Intrinsics.p(title, "title");
        Intrinsics.p(category, "category");
        Intrinsics.p(categoryIn, "categoryIn");
        Intrinsics.p(cCategory, "cCategory");
        Intrinsics.p(cCategoryIn, "cCategoryIn");
        return new f(j10, url, iconUrl, domain, title, i10, category, categoryIn, cCategory, cCategoryIn, j11);
    }

    public final long n() {
        return this.f163k;
    }

    @qd.l
    public final String o() {
        return this.f161i;
    }

    @qd.l
    public final String p() {
        return this.f162j;
    }

    @qd.l
    public final String q() {
        return this.f159g;
    }

    @qd.l
    public final String r() {
        return this.f160h;
    }

    @qd.l
    public final String s() {
        return this.f156d;
    }

    @qd.l
    public final String t() {
        return this.f155c;
    }

    @qd.l
    public String toString() {
        long j10 = this.f153a;
        String str = this.f154b;
        String str2 = this.f155c;
        String str3 = this.f156d;
        String str4 = this.f157e;
        int i10 = this.f158f;
        String str5 = this.f159g;
        String str6 = this.f160h;
        String str7 = this.f161i;
        String str8 = this.f162j;
        long j11 = this.f163k;
        StringBuilder sb2 = new StringBuilder("KidBrowserHistoryEntity(id=");
        sb2.append(j10);
        sb2.append(", url=");
        sb2.append(str);
        androidx.constraintlayout.core.dsl.p.a(sb2, ", iconUrl=", str2, ", domain=", str3);
        sb2.append(", title=");
        sb2.append(str4);
        sb2.append(", intercept=");
        sb2.append(i10);
        androidx.constraintlayout.core.dsl.p.a(sb2, ", category=", str5, ", categoryIn=", str6);
        androidx.constraintlayout.core.dsl.p.a(sb2, ", cCategory=", str7, ", cCategoryIn=", str8);
        return androidx.exifinterface.media.a.a(sb2, ", accessed=", j11, ")");
    }

    public final long u() {
        return this.f153a;
    }

    public final int v() {
        return this.f158f;
    }

    @qd.l
    public final String w() {
        return this.f157e;
    }

    @qd.l
    public final String x() {
        return this.f154b;
    }

    public /* synthetic */ f(long j10, String str, String str2, String str3, String str4, int i10, String str5, String str6, String str7, String str8, long j11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0L : j10, str, (i11 & 4) != 0 ? "" : str2, str3, str4, i10, str5, str6, str7, str8, j11);
    }
}