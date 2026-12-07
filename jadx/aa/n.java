package aa;

import androidx.compose.foundation.text.modifiers.k0;
import androidx.compose.runtime.internal.y0;
import androidx.room.c1;
import androidx.room.w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KidOpenLimitedAppFeatureAlertEntity.kt */
/* JADX INFO: loaded from: classes6.dex */
@w(tableName = "OpenLimitedAppFeatureAlert")
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJB\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001e\u001a\u0004\b \u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001e\u001a\u0004\b!\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001c\u001a\u0004\b\"\u0010\f¨\u0006#"}, d2 = {"Laa/n;", "", "", "id", "", "appName", "featureName", "item", "alertTimeSeconds", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "a", "()J", "b", "()Ljava/lang/String;", "c", "d", "e", "f", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)Laa/n;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "k", "Ljava/lang/String;", "i", "j", "l", "h", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 1)
public final class n {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f222f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @c1(autoGenerate = true)
    private final long f223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final String f224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final String f225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final String f226d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f227e;

    public n(long j10, @qd.l String appName, @qd.l String featureName, @qd.l String item, long j11) {
        Intrinsics.p(appName, "appName");
        Intrinsics.p(featureName, "featureName");
        Intrinsics.p(item, "item");
        this.f223a = j10;
        this.f224b = appName;
        this.f225c = featureName;
        this.f226d = item;
        this.f227e = j11;
    }

    public static /* synthetic */ n g(n nVar, long j10, String str, String str2, String str3, long j11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = nVar.f223a;
        }
        long j12 = j10;
        if ((i10 & 2) != 0) {
            str = nVar.f224b;
        }
        String str4 = str;
        if ((i10 & 4) != 0) {
            str2 = nVar.f225c;
        }
        String str5 = str2;
        if ((i10 & 8) != 0) {
            str3 = nVar.f226d;
        }
        String str6 = str3;
        if ((i10 & 16) != 0) {
            j11 = nVar.f227e;
        }
        return nVar.f(j12, str4, str5, str6, j11);
    }

    public final long a() {
        return this.f223a;
    }

    @qd.l
    public final String b() {
        return this.f224b;
    }

    @qd.l
    public final String c() {
        return this.f225c;
    }

    @qd.l
    public final String d() {
        return this.f226d;
    }

    public final long e() {
        return this.f227e;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f223a == nVar.f223a && Intrinsics.g(this.f224b, nVar.f224b) && Intrinsics.g(this.f225c, nVar.f225c) && Intrinsics.g(this.f226d, nVar.f226d) && this.f227e == nVar.f227e;
    }

    @qd.l
    public final n f(long j10, @qd.l String appName, @qd.l String featureName, @qd.l String item, long j11) {
        Intrinsics.p(appName, "appName");
        Intrinsics.p(featureName, "featureName");
        Intrinsics.p(item, "item");
        return new n(j10, appName, featureName, item, j11);
    }

    public final long h() {
        return this.f227e;
    }

    public int hashCode() {
        return Long.hashCode(this.f227e) + k0.a(this.f226d, k0.a(this.f225c, k0.a(this.f224b, Long.hashCode(this.f223a) * 31, 31), 31), 31);
    }

    @qd.l
    public final String i() {
        return this.f224b;
    }

    @qd.l
    public final String j() {
        return this.f225c;
    }

    public final long k() {
        return this.f223a;
    }

    @qd.l
    public final String l() {
        return this.f226d;
    }

    @qd.l
    public String toString() {
        long j10 = this.f223a;
        String str = this.f224b;
        String str2 = this.f225c;
        String str3 = this.f226d;
        long j11 = this.f227e;
        StringBuilder sb2 = new StringBuilder("KidOpenLimitedAppFeatureAlertEntity(id=");
        sb2.append(j10);
        sb2.append(", appName=");
        sb2.append(str);
        androidx.constraintlayout.core.dsl.p.a(sb2, ", featureName=", str2, ", item=", str3);
        return androidx.exifinterface.media.a.a(sb2, ", alertTimeSeconds=", j11, ")");
    }

    public /* synthetic */ n(long j10, String str, String str2, String str3, long j11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0L : j10, str, str2, str3, j11);
    }
}