package aa;

import androidx.compose.animation.v0;
import androidx.compose.foundation.h4;
import androidx.compose.foundation.text.modifiers.k0;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.graphics.colorspace.l0;
import androidx.media3.exoplayer.audio.t0;
import androidx.room.c1;
import androidx.room.m0;
import androidx.room.w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KidDrivingEventEntity.kt */
/* JADX INFO: loaded from: classes6.dex */
@w(indices = {@m0({"TripSessionId"}), @m0({"CapturedLocationId"})}, tableName = "DrivingEvent")
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0014J\u0010\u0010\u0018\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0016J\u0010\u0010\u0019\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0014J\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0014J\u0010\u0010 \u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\b \u0010!Jt\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u000fHÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b$\u0010\u0016J\u0010\u0010&\u001a\u00020%HÖ\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010)\u001a\u00020\u000f2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b)\u0010*R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010+\u001a\u0004\b,\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010-\u001a\u0004\b.\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010+\u001a\u0004\b/\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010-\u001a\u0004\b0\u0010\u0016R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0018\u00101\u001a\u0004\b2\u0010\u001aR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0019\u00103\u001a\u0004\b4\u0010\u001cR\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001b\u00103\u001a\u0004\b5\u0010\u001cR\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010+\u001a\u0004\b6\u0010\u0014R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010+\u001a\u0004\b7\u0010\u0014R\u001a\u0010\u0010\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u00108\u001a\u0004\b9\u0010!¨\u0006:"}, d2 = {"Laa/k;", "", "", "Id", "", "TripSessionId", "CapturedLocationId", "EventType", "", "SpeedMps", "", "Latitude", "Longitude", "LocationTimeMillis", "ReceivedAtMillis", "", "HasTransitSignal", "<init>", "(JLjava/lang/String;JLjava/lang/String;FDDJJZ)V", "a", "()J", "c", "()Ljava/lang/String;", "d", "e", "f", "()F", "g", "()D", "h", "i", "j", "b", "()Z", "k", "(JLjava/lang/String;JLjava/lang/String;FDDJJZ)Laa/k;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "J", "p", "Ljava/lang/String;", "v", "m", "n", "F", "u", "D", "q", "s", "r", "t", "Z", "o", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 1)
public final class k {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f191k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @c1(autoGenerate = true)
    private final long f192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final String f193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f194c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final String f195d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f196e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final double f197f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final double f198g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f199h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f200i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @androidx.room.j(defaultValue = "0")
    private final boolean f201j;

    public k(long j10, @qd.l String TripSessionId, long j11, @qd.l String EventType, float f10, double d10, double d11, long j12, long j13, boolean z10) {
        Intrinsics.p(TripSessionId, "TripSessionId");
        Intrinsics.p(EventType, "EventType");
        this.f192a = j10;
        this.f193b = TripSessionId;
        this.f194c = j11;
        this.f195d = EventType;
        this.f196e = f10;
        this.f197f = d10;
        this.f198g = d11;
        this.f199h = j12;
        this.f200i = j13;
        this.f201j = z10;
    }

    public static /* synthetic */ k l(k kVar, long j10, String str, long j11, String str2, float f10, double d10, double d11, long j12, long j13, boolean z10, int i10, Object obj) {
        long j14;
        long j15;
        long j16 = (i10 & 1) != 0 ? kVar.f192a : j10;
        String str3 = (i10 & 2) != 0 ? kVar.f193b : str;
        long j17 = (i10 & 4) != 0 ? kVar.f194c : j11;
        String str4 = (i10 & 8) != 0 ? kVar.f195d : str2;
        float f11 = (i10 & 16) != 0 ? kVar.f196e : f10;
        double d12 = (i10 & 32) != 0 ? kVar.f197f : d10;
        double d13 = (i10 & 64) != 0 ? kVar.f198g : d11;
        long j18 = (i10 & 128) != 0 ? kVar.f199h : j12;
        if ((i10 & 256) != 0) {
            j14 = j16;
            j15 = kVar.f200i;
        } else {
            j14 = j16;
            j15 = j13;
        }
        return kVar.k(j14, str3, j17, str4, f11, d12, d13, j18, j15, (i10 & 512) != 0 ? kVar.f201j : z10);
    }

    public final long a() {
        return this.f192a;
    }

    public final boolean b() {
        return this.f201j;
    }

    @qd.l
    public final String c() {
        return this.f193b;
    }

    public final long d() {
        return this.f194c;
    }

    @qd.l
    public final String e() {
        return this.f195d;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f192a == kVar.f192a && Intrinsics.g(this.f193b, kVar.f193b) && this.f194c == kVar.f194c && Intrinsics.g(this.f195d, kVar.f195d) && Float.compare(this.f196e, kVar.f196e) == 0 && Double.compare(this.f197f, kVar.f197f) == 0 && Double.compare(this.f198g, kVar.f198g) == 0 && this.f199h == kVar.f199h && this.f200i == kVar.f200i && this.f201j == kVar.f201j;
    }

    public final float f() {
        return this.f196e;
    }

    public final double g() {
        return this.f197f;
    }

    public final double h() {
        return this.f198g;
    }

    public int hashCode() {
        return Boolean.hashCode(this.f201j) + h4.a(this.f200i, h4.a(this.f199h, l0.a(this.f198g, l0.a(this.f197f, v0.a(this.f196e, k0.a(this.f195d, h4.a(this.f194c, k0.a(this.f193b, Long.hashCode(this.f192a) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final long i() {
        return this.f199h;
    }

    public final long j() {
        return this.f200i;
    }

    @qd.l
    public final k k(long j10, @qd.l String TripSessionId, long j11, @qd.l String EventType, float f10, double d10, double d11, long j12, long j13, boolean z10) {
        Intrinsics.p(TripSessionId, "TripSessionId");
        Intrinsics.p(EventType, "EventType");
        return new k(j10, TripSessionId, j11, EventType, f10, d10, d11, j12, j13, z10);
    }

    public final long m() {
        return this.f194c;
    }

    @qd.l
    public final String n() {
        return this.f195d;
    }

    public final boolean o() {
        return this.f201j;
    }

    public final long p() {
        return this.f192a;
    }

    public final double q() {
        return this.f197f;
    }

    public final long r() {
        return this.f199h;
    }

    public final double s() {
        return this.f198g;
    }

    public final long t() {
        return this.f200i;
    }

    @qd.l
    public String toString() {
        long j10 = this.f192a;
        String str = this.f193b;
        long j11 = this.f194c;
        String str2 = this.f195d;
        float f10 = this.f196e;
        double d10 = this.f197f;
        double d11 = this.f198g;
        long j12 = this.f199h;
        long j13 = this.f200i;
        boolean z10 = this.f201j;
        StringBuilder sb2 = new StringBuilder("KidDrivingEventEntity(Id=");
        sb2.append(j10);
        sb2.append(", TripSessionId=");
        sb2.append(str);
        t0.a(sb2, ", CapturedLocationId=", j11, ", EventType=");
        sb2.append(str2);
        sb2.append(", SpeedMps=");
        sb2.append(f10);
        sb2.append(", Latitude=");
        sb2.append(d10);
        sb2.append(", Longitude=");
        sb2.append(d11);
        sb2.append(", LocationTimeMillis=");
        sb2.append(j12);
        t0.a(sb2, ", ReceivedAtMillis=", j13, ", HasTransitSignal=");
        return androidx.appcompat.app.h.a(sb2, z10, ")");
    }

    public final float u() {
        return this.f196e;
    }

    @qd.l
    public final String v() {
        return this.f193b;
    }

    public /* synthetic */ k(long j10, String str, long j11, String str2, float f10, double d10, double d11, long j12, long j13, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0L : j10, str, j11, str2, f10, d10, d11, j12, j13, (i10 & 512) != 0 ? false : z10);
    }
}