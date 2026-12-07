package aa;

import androidx.compose.animation.v0;
import androidx.compose.animation.y2;
import androidx.compose.foundation.h4;
import androidx.compose.foundation.text.modifiers.k0;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.snapshots.p0;
import androidx.compose.ui.graphics.colorspace.l0;
import androidx.media3.exoplayer.audio.t0;
import androidx.room.c1;
import androidx.room.m0;
import androidx.room.w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KidCapturedLocationEntity.kt */
/* JADX INFO: loaded from: classes6.dex */
@w(indices = {@m0({"ReceivedAtMillis"}), @m0({"CaptureSource"}), @m0({"TripSessionId"})}, tableName = "CapturedLocation")
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b%\n\u0002\u0010\b\n\u0002\b\u001d\b\u0087\b\u0018\u00002\u00020\u0001B½\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\b\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0013¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\"\u0010!J\u0010\u0010#\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b#\u0010!J\u0010\u0010$\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b&\u0010%J\u0010\u0010'\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b'\u0010%J\u0010\u0010(\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b(\u0010%J\u0010\u0010)\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b)\u0010%J\u0010\u0010*\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b*\u0010%J\u0010\u0010+\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b+\u0010\u001fJ\u0010\u0010,\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b,\u0010%J\u0010\u0010-\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b-\u0010\u001fJ\u0010\u0010.\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b.\u0010\u001fJ\u0010\u0010/\u001a\u00020\u0013HÆ\u0003¢\u0006\u0004\b/\u00100J\u0010\u00101\u001a\u00020\u0015HÆ\u0003¢\u0006\u0004\b1\u00102J\u0012\u00103\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b3\u00100J\u0012\u00104\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b4\u00100J\u0010\u00105\u001a\u00020\u0015HÆ\u0003¢\u0006\u0004\b5\u00102J\u0010\u00106\u001a\u00020\u0013HÆ\u0003¢\u0006\u0004\b6\u00100J\u0010\u00107\u001a\u00020\u0013HÆ\u0003¢\u0006\u0004\b7\u00100Jæ\u0001\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u00022\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0019\u001a\u00020\u00152\b\b\u0002\u0010\u001a\u001a\u00020\u00132\b\b\u0002\u0010\u001b\u001a\u00020\u0013HÆ\u0001¢\u0006\u0004\b8\u00109J\u0010\u0010:\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b:\u00100J\u0010\u0010<\u001a\u00020;HÖ\u0001¢\u0006\u0004\b<\u0010=J\u001a\u0010?\u001a\u00020\u00152\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b?\u0010@R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010A\u001a\u0004\bB\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b*\u0010C\u001a\u0004\bD\u0010!R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b+\u0010C\u001a\u0004\bE\u0010!R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b,\u0010C\u001a\u0004\bF\u0010!R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b-\u0010G\u001a\u0004\bH\u0010%R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b.\u0010G\u001a\u0004\bI\u0010%R\u0017\u0010\u000b\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b/\u0010G\u001a\u0004\bJ\u0010%R\u0017\u0010\f\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b1\u0010G\u001a\u0004\bK\u0010%R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b3\u0010G\u001a\u0004\bL\u0010%R\u0017\u0010\u000e\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b4\u0010G\u001a\u0004\bM\u0010%R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b5\u0010A\u001a\u0004\bN\u0010\u001fR\u0017\u0010\u0010\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b \u0010G\u001a\u0004\bG\u0010%R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b6\u0010A\u001a\u0004\bO\u0010\u001fR\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b7\u0010A\u001a\u0004\bP\u0010\u001fR\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\"\u0010Q\u001a\u0004\bR\u00100R\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b#\u0010S\u001a\u0004\bT\u00102R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b$\u0010Q\u001a\u0004\bU\u00100R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b&\u0010Q\u001a\u0004\bV\u00100R\u001a\u0010\u0019\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010S\u001a\u0004\bA\u00102R\u001a\u0010\u001a\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010Q\u001a\u0004\bC\u00100R\u001a\u0010\u001b\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010Q\u001a\u0004\bW\u00100¨\u0006X"}, d2 = {"Laa/h;", "", "", "Id", "", "Latitude", "Longitude", "Altitude", "", "Speed", "Bearing", "Accuracy", "VerticalAccuracy", "BearingAccuracy", "SpeedAccuracy", "ElapsedRealtimeNanos", "ElapsedRealtimeUncertaintyNanos", "ReceivedAtMillis", "LocationTimeMillis", "", "CaptureSource", "", "IsFromMockProvider", "Extras", "TripSessionId", "IsPreTrip", "CoordType", "Address", "<init>", "(JDDDFFFFFFJFJJLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "a", "()J", "l", "()D", "o", "p", "q", "()F", "r", "s", "t", "u", "b", "c", "d", "e", "f", "g", "()Ljava/lang/String;", "h", "()Z", "i", "j", "k", "m", "n", "v", "(JDDDFFFFFFJFJJLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)Laa/h;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "J", "H", "D", "K", "M", "z", "F", "O", "A", "x", "R", "B", "P", "E", "N", "L", "Ljava/lang/String;", "C", "Z", "I", "G", "Q", "y", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 1)
public final class h {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f164v = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @c1(autoGenerate = true)
    private final long f165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f167c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final double f168d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f169e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f170f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f171g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f172h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f173i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float f174j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f175k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final float f176l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final long f177m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final long f178n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private final String f179o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f180p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.m
    private final String f181q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.m
    private final String f182r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @androidx.room.j(defaultValue = "0")
    private final boolean f183s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    @androidx.room.j(defaultValue = "COORD_TYPE_WGS84")
    private final String f184t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    @androidx.room.j(defaultValue = "")
    private final String f185u;

    public h(long j10, double d10, double d11, double d12, float f10, float f11, float f12, float f13, float f14, float f15, long j11, float f16, long j12, long j13, @qd.l String CaptureSource, boolean z10, @qd.m String str, @qd.m String str2, boolean z11, @qd.l String CoordType, @qd.l String Address) {
        Intrinsics.p(CaptureSource, "CaptureSource");
        Intrinsics.p(CoordType, "CoordType");
        Intrinsics.p(Address, "Address");
        this.f165a = j10;
        this.f166b = d10;
        this.f167c = d11;
        this.f168d = d12;
        this.f169e = f10;
        this.f170f = f11;
        this.f171g = f12;
        this.f172h = f13;
        this.f173i = f14;
        this.f174j = f15;
        this.f175k = j11;
        this.f176l = f16;
        this.f177m = j12;
        this.f178n = j13;
        this.f179o = CaptureSource;
        this.f180p = z10;
        this.f181q = str;
        this.f182r = str2;
        this.f183s = z11;
        this.f184t = CoordType;
        this.f185u = Address;
    }

    public static /* synthetic */ h w(h hVar, long j10, double d10, double d11, double d12, float f10, float f11, float f12, float f13, float f14, float f15, long j11, float f16, long j12, long j13, String str, boolean z10, String str2, String str3, boolean z11, String str4, String str5, int i10, Object obj) {
        String str6;
        String str7;
        long j14 = (i10 & 1) != 0 ? hVar.f165a : j10;
        double d13 = (i10 & 2) != 0 ? hVar.f166b : d10;
        double d14 = (i10 & 4) != 0 ? hVar.f167c : d11;
        double d15 = (i10 & 8) != 0 ? hVar.f168d : d12;
        float f17 = (i10 & 16) != 0 ? hVar.f169e : f10;
        float f18 = (i10 & 32) != 0 ? hVar.f170f : f11;
        float f19 = (i10 & 64) != 0 ? hVar.f171g : f12;
        float f20 = (i10 & 128) != 0 ? hVar.f172h : f13;
        float f21 = (i10 & 256) != 0 ? hVar.f173i : f14;
        float f22 = (i10 & 512) != 0 ? hVar.f174j : f15;
        long j15 = j14;
        long j16 = (i10 & 1024) != 0 ? hVar.f175k : j11;
        float f23 = (i10 & 2048) != 0 ? hVar.f176l : f16;
        long j17 = (i10 & 4096) != 0 ? hVar.f177m : j12;
        long j18 = (i10 & 8192) != 0 ? hVar.f178n : j13;
        String str8 = (i10 & 16384) != 0 ? hVar.f179o : str;
        boolean z12 = (32768 & i10) != 0 ? hVar.f180p : z10;
        String str9 = (i10 & 65536) != 0 ? hVar.f181q : str2;
        String str10 = (i10 & 131072) != 0 ? hVar.f182r : str3;
        boolean z13 = (i10 & 262144) != 0 ? hVar.f183s : z11;
        String str11 = (i10 & 524288) != 0 ? hVar.f184t : str4;
        if ((i10 & 1048576) != 0) {
            str7 = str11;
            str6 = hVar.f185u;
        } else {
            str6 = str5;
            str7 = str11;
        }
        return hVar.v(j15, d13, d14, d15, f17, f18, f19, f20, f21, f22, j16, f23, j17, j18, str8, z12, str9, str10, z13, str7, str6);
    }

    public final float A() {
        return this.f170f;
    }

    public final float B() {
        return this.f173i;
    }

    @qd.l
    public final String C() {
        return this.f179o;
    }

    @qd.l
    public final String D() {
        return this.f184t;
    }

    public final long E() {
        return this.f175k;
    }

    public final float F() {
        return this.f176l;
    }

    @qd.m
    public final String G() {
        return this.f181q;
    }

    public final long H() {
        return this.f165a;
    }

    public final boolean I() {
        return this.f180p;
    }

    public final boolean J() {
        return this.f183s;
    }

    public final double K() {
        return this.f166b;
    }

    public final long L() {
        return this.f178n;
    }

    public final double M() {
        return this.f167c;
    }

    public final long N() {
        return this.f177m;
    }

    public final float O() {
        return this.f169e;
    }

    public final float P() {
        return this.f174j;
    }

    @qd.m
    public final String Q() {
        return this.f182r;
    }

    public final float R() {
        return this.f172h;
    }

    public final long a() {
        return this.f165a;
    }

    public final float b() {
        return this.f174j;
    }

    public final long c() {
        return this.f175k;
    }

    public final float d() {
        return this.f176l;
    }

    public final long e() {
        return this.f177m;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f165a == hVar.f165a && Double.compare(this.f166b, hVar.f166b) == 0 && Double.compare(this.f167c, hVar.f167c) == 0 && Double.compare(this.f168d, hVar.f168d) == 0 && Float.compare(this.f169e, hVar.f169e) == 0 && Float.compare(this.f170f, hVar.f170f) == 0 && Float.compare(this.f171g, hVar.f171g) == 0 && Float.compare(this.f172h, hVar.f172h) == 0 && Float.compare(this.f173i, hVar.f173i) == 0 && Float.compare(this.f174j, hVar.f174j) == 0 && this.f175k == hVar.f175k && Float.compare(this.f176l, hVar.f176l) == 0 && this.f177m == hVar.f177m && this.f178n == hVar.f178n && Intrinsics.g(this.f179o, hVar.f179o) && this.f180p == hVar.f180p && Intrinsics.g(this.f181q, hVar.f181q) && Intrinsics.g(this.f182r, hVar.f182r) && this.f183s == hVar.f183s && Intrinsics.g(this.f184t, hVar.f184t) && Intrinsics.g(this.f185u, hVar.f185u);
    }

    public final long f() {
        return this.f178n;
    }

    @qd.l
    public final String g() {
        return this.f179o;
    }

    public final boolean h() {
        return this.f180p;
    }

    public int hashCode() {
        int iA = y2.a(this.f180p, k0.a(this.f179o, h4.a(this.f178n, h4.a(this.f177m, v0.a(this.f176l, h4.a(this.f175k, v0.a(this.f174j, v0.a(this.f173i, v0.a(this.f172h, v0.a(this.f171g, v0.a(this.f170f, v0.a(this.f169e, l0.a(this.f168d, l0.a(this.f167c, l0.a(this.f166b, Long.hashCode(this.f165a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
        String str = this.f181q;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f182r;
        return this.f185u.hashCode() + k0.a(this.f184t, y2.a(this.f183s, (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31), 31);
    }

    @qd.m
    public final String i() {
        return this.f181q;
    }

    @qd.m
    public final String j() {
        return this.f182r;
    }

    public final boolean k() {
        return this.f183s;
    }

    public final double l() {
        return this.f166b;
    }

    @qd.l
    public final String m() {
        return this.f184t;
    }

    @qd.l
    public final String n() {
        return this.f185u;
    }

    public final double o() {
        return this.f167c;
    }

    public final double p() {
        return this.f168d;
    }

    public final float q() {
        return this.f169e;
    }

    public final float r() {
        return this.f170f;
    }

    public final float s() {
        return this.f171g;
    }

    public final float t() {
        return this.f172h;
    }

    @qd.l
    public String toString() {
        long j10 = this.f165a;
        double d10 = this.f166b;
        double d11 = this.f167c;
        double d12 = this.f168d;
        float f10 = this.f169e;
        float f11 = this.f170f;
        float f12 = this.f171g;
        float f13 = this.f172h;
        float f14 = this.f173i;
        float f15 = this.f174j;
        long j11 = this.f175k;
        float f16 = this.f176l;
        long j12 = this.f177m;
        long j13 = this.f178n;
        String str = this.f179o;
        boolean z10 = this.f180p;
        String str2 = this.f181q;
        String str3 = this.f182r;
        boolean z11 = this.f183s;
        String str4 = this.f184t;
        String str5 = this.f185u;
        StringBuilder sbA = p0.a("KidCapturedLocationEntity(Id=", j10, ", Latitude=");
        sbA.append(d10);
        sbA.append(", Longitude=");
        sbA.append(d11);
        sbA.append(", Altitude=");
        sbA.append(d12);
        sbA.append(", Speed=");
        sbA.append(f10);
        sbA.append(", Bearing=");
        sbA.append(f11);
        sbA.append(", Accuracy=");
        sbA.append(f12);
        sbA.append(", VerticalAccuracy=");
        sbA.append(f13);
        sbA.append(", BearingAccuracy=");
        sbA.append(f14);
        sbA.append(", SpeedAccuracy=");
        sbA.append(f15);
        sbA.append(", ElapsedRealtimeNanos=");
        sbA.append(j11);
        sbA.append(", ElapsedRealtimeUncertaintyNanos=");
        sbA.append(f16);
        t0.a(sbA, ", ReceivedAtMillis=", j12, ", LocationTimeMillis=");
        androidx.constraintlayout.core.parser.d.a(sbA, j13, ", CaptureSource=", str);
        sbA.append(", IsFromMockProvider=");
        sbA.append(z10);
        sbA.append(", Extras=");
        sbA.append(str2);
        sbA.append(", TripSessionId=");
        sbA.append(str3);
        sbA.append(", IsPreTrip=");
        sbA.append(z11);
        androidx.constraintlayout.core.dsl.p.a(sbA, ", CoordType=", str4, ", Address=", str5);
        sbA.append(")");
        return sbA.toString();
    }

    public final float u() {
        return this.f173i;
    }

    @qd.l
    public final h v(long j10, double d10, double d11, double d12, float f10, float f11, float f12, float f13, float f14, float f15, long j11, float f16, long j12, long j13, @qd.l String CaptureSource, boolean z10, @qd.m String str, @qd.m String str2, boolean z11, @qd.l String CoordType, @qd.l String Address) {
        Intrinsics.p(CaptureSource, "CaptureSource");
        Intrinsics.p(CoordType, "CoordType");
        Intrinsics.p(Address, "Address");
        return new h(j10, d10, d11, d12, f10, f11, f12, f13, f14, f15, j11, f16, j12, j13, CaptureSource, z10, str, str2, z11, CoordType, Address);
    }

    public final float x() {
        return this.f171g;
    }

    @qd.l
    public final String y() {
        return this.f185u;
    }

    public final double z() {
        return this.f168d;
    }

    public /* synthetic */ h(long j10, double d10, double d11, double d12, float f10, float f11, float f12, float f13, float f14, float f15, long j11, float f16, long j12, long j13, String str, boolean z10, String str2, String str3, boolean z11, String str4, String str5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0L : j10, d10, d11, d12, f10, f11, f12, f13, f14, f15, j11, f16, j12, j13, str, z10, str2, (i10 & 131072) != 0 ? null : str3, (i10 & 262144) != 0 ? false : z11, (i10 & 524288) != 0 ? "COORD_TYPE_WGS84" : str4, (i10 & 1048576) != 0 ? "" : str5);
    }
}