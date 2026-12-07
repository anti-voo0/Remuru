package aa;

import androidx.compose.animation.core.r1;
import androidx.compose.foundation.text.modifiers.k0;
import androidx.compose.runtime.internal.y0;
import androidx.paging.l2;
import androidx.room.c1;
import androidx.room.w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActivityContentDetectDbEntity.kt */
/* JADX INFO: loaded from: classes6.dex */
@w(tableName = "ActivityContentDetect")
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0011J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0011J\u0010\u0010\u0016\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\\\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0011J\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u000fJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010 \u001a\u0004\b!\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\"\u001a\u0004\b#\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010 \u001a\u0004\b$\u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\"\u001a\u0004\b%\u0010\u0011R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\"\u001a\u0004\b&\u0010\u0011R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\"\u001a\u0004\b'\u0010\u0011R\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010(\u001a\u0004\b)\u0010\u0017¨\u0006*"}, d2 = {"Laa/a;", "", "", "id", "", "packageId", "type", "authorName", "content", "videoTitle", "", "viewTime", "<init>", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "a", "()I", "b", "()Ljava/lang/String;", "c", "d", "e", "f", "g", "()J", "h", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)Laa/a;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "l", "Ljava/lang/String;", "m", "n", "j", "k", "o", "J", "p", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 1)
public final class a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f139h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @c1(autoGenerate = true)
    private final int f140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    @androidx.room.j(name = "PackageId")
    private final String f141b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.room.j(name = "Type")
    private final int f142c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    @androidx.room.j(name = "AuthorName")
    private final String f143d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    @androidx.room.j(name = "Content")
    private final String f144e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    @androidx.room.j(name = "VideoTitle")
    private final String f145f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.room.j(name = "ViewTime")
    private final long f146g;

    public a(int i10, @qd.l String packageId, int i11, @qd.m String str, @qd.m String str2, @qd.m String str3, long j10) {
        Intrinsics.p(packageId, "packageId");
        this.f140a = i10;
        this.f141b = packageId;
        this.f142c = i11;
        this.f143d = str;
        this.f144e = str2;
        this.f145f = str3;
        this.f146g = j10;
    }

    public static /* synthetic */ a i(a aVar, int i10, String str, int i11, String str2, String str3, String str4, long j10, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = aVar.f140a;
        }
        if ((i12 & 2) != 0) {
            str = aVar.f141b;
        }
        if ((i12 & 4) != 0) {
            i11 = aVar.f142c;
        }
        if ((i12 & 8) != 0) {
            str2 = aVar.f143d;
        }
        if ((i12 & 16) != 0) {
            str3 = aVar.f144e;
        }
        if ((i12 & 32) != 0) {
            str4 = aVar.f145f;
        }
        if ((i12 & 64) != 0) {
            j10 = aVar.f146g;
        }
        long j11 = j10;
        String str5 = str3;
        String str6 = str4;
        return aVar.h(i10, str, i11, str2, str5, str6, j11);
    }

    public final int a() {
        return this.f140a;
    }

    @qd.l
    public final String b() {
        return this.f141b;
    }

    public final int c() {
        return this.f142c;
    }

    @qd.m
    public final String d() {
        return this.f143d;
    }

    @qd.m
    public final String e() {
        return this.f144e;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f140a == aVar.f140a && Intrinsics.g(this.f141b, aVar.f141b) && this.f142c == aVar.f142c && Intrinsics.g(this.f143d, aVar.f143d) && Intrinsics.g(this.f144e, aVar.f144e) && Intrinsics.g(this.f145f, aVar.f145f) && this.f146g == aVar.f146g;
    }

    @qd.m
    public final String f() {
        return this.f145f;
    }

    public final long g() {
        return this.f146g;
    }

    @qd.l
    public final a h(int i10, @qd.l String packageId, int i11, @qd.m String str, @qd.m String str2, @qd.m String str3, long j10) {
        Intrinsics.p(packageId, "packageId");
        return new a(i10, packageId, i11, str, str2, str3, j10);
    }

    public int hashCode() {
        int iA = r1.a(this.f142c, k0.a(this.f141b, Integer.hashCode(this.f140a) * 31, 31), 31);
        String str = this.f143d;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f144e;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f145f;
        return Long.hashCode(this.f146g) + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    @qd.m
    public final String j() {
        return this.f143d;
    }

    @qd.m
    public final String k() {
        return this.f144e;
    }

    public final int l() {
        return this.f140a;
    }

    @qd.l
    public final String m() {
        return this.f141b;
    }

    public final int n() {
        return this.f142c;
    }

    @qd.m
    public final String o() {
        return this.f145f;
    }

    public final long p() {
        return this.f146g;
    }

    @qd.l
    public String toString() {
        int i10 = this.f140a;
        String str = this.f141b;
        int i11 = this.f142c;
        String str2 = this.f143d;
        String str3 = this.f144e;
        String str4 = this.f145f;
        long j10 = this.f146g;
        StringBuilder sbA = androidx.work.impl.background.systemjob.d.a("ActivityContentDetectDbEntity(id=", i10, ", packageId=", str, ", type=");
        l2.a(sbA, i11, ", authorName=", str2, ", content=");
        androidx.constraintlayout.core.dsl.p.a(sbA, str3, ", videoTitle=", str4, ", viewTime=");
        return android.support.v4.media.session.b.a(sbA, j10, ")");
    }

    public /* synthetic */ a(int i10, String str, int i11, String str2, String str3, String str4, long j10, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0 : i10, str, i11, str2, str3, str4, j10);
    }
}