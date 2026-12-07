package okhttp3.internal.http2;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.o;
import qd.m;

/* JADX INFO: compiled from: Header.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\bB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0018R\u0014\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0019¨\u0006\u001c"}, d2 = {"Lokhttp3/internal/http2/b;", "", "Lokio/o;", "name", "value", "<init>", "(Lokio/o;Lokio/o;)V", "", "(Ljava/lang/String;Ljava/lang/String;)V", "(Lokio/o;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "a", "()Lokio/o;", "b", "c", "(Lokio/o;Lokio/o;)Lokhttp3/internal/http2/b;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lokio/o;", "I", "hpackSize", "d", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final o f115144e;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final o f115150k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final o f115151l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final o f115152m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final o f115153n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final o f115154o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    @JvmField
    public final o f115155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    @JvmField
    public final o f115156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @JvmField
    public final int f115157c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    public static final String f115145f = ":status";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    public static final String f115146g = ":method";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    public static final String f115147h = ":path";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    public static final String f115148i = ":scheme";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    public static final String f115149j = ":authority";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    public static final a f115143d = new a();

    /* JADX INFO: compiled from: Header.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\nR\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0006R\u0014\u0010\u0010\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\nR\u0014\u0010\u0011\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0006R\u0014\u0010\u0012\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\n¨\u0006\u0013"}, d2 = {"Lokhttp3/internal/http2/b$a;", "", "<init>", "()V", "Lokio/o;", "PSEUDO_PREFIX", "Lokio/o;", "RESPONSE_STATUS", "", "RESPONSE_STATUS_UTF8", "Ljava/lang/String;", "TARGET_AUTHORITY", "TARGET_AUTHORITY_UTF8", "TARGET_METHOD", "TARGET_METHOD_UTF8", "TARGET_PATH", "TARGET_PATH_UTF8", "TARGET_SCHEME", "TARGET_SCHEME_UTF8", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        o.a aVar = o.f115904d;
        f115144e = aVar.l(":");
        f115150k = aVar.l(":status");
        f115151l = aVar.l(":method");
        f115152m = aVar.l(":path");
        f115153n = aVar.l(":scheme");
        f115154o = aVar.l(":authority");
    }

    public b(@qd.l o name, @qd.l o value) {
        Intrinsics.p(name, "name");
        Intrinsics.p(value, "value");
        this.f115155a = name;
        this.f115156b = value;
        this.f115157c = value.s() + name.s() + 32;
    }

    public static /* synthetic */ b d(b bVar, o oVar, o oVar2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            oVar = bVar.f115155a;
        }
        if ((i10 & 2) != 0) {
            oVar2 = bVar.f115156b;
        }
        return bVar.c(oVar, oVar2);
    }

    @qd.l
    public final o a() {
        return this.f115155a;
    }

    @qd.l
    public final o b() {
        return this.f115156b;
    }

    @qd.l
    public final b c(@qd.l o name, @qd.l o value) {
        Intrinsics.p(name, "name");
        Intrinsics.p(value, "value");
        return new b(name, value);
    }

    public boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.g(this.f115155a, bVar.f115155a) && Intrinsics.g(this.f115156b, bVar.f115156b);
    }

    public int hashCode() {
        return this.f115156b.hashCode() + (this.f115155a.hashCode() * 31);
    }

    @qd.l
    public String toString() {
        return this.f115155a.s0() + ": " + this.f115156b.s0();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b(@qd.l String name, @qd.l String value) {
        Intrinsics.p(name, "name");
        Intrinsics.p(value, "value");
        o.a aVar = o.f115904d;
        this(aVar.l(name), aVar.l(value));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(@qd.l o name, @qd.l String value) {
        this(name, o.f115904d.l(value));
        Intrinsics.p(name, "name");
        Intrinsics.p(value, "value");
    }
}