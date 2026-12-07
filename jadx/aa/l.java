package aa;

import androidx.compose.animation.core.r1;
import androidx.compose.animation.y2;
import androidx.compose.foundation.h4;
import androidx.compose.foundation.text.modifiers.k0;
import androidx.compose.runtime.internal.y0;
import androidx.media3.exoplayer.audio.t0;
import androidx.paging.l2;
import androidx.room.c1;
import androidx.room.m0;
import androidx.room.w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KidImageDetectDataEntity.kt */
/* JADX INFO: loaded from: classes6.dex */
@w(indices = {@m0(unique = true, value = {"Uri"})}, tableName = "ImageDetectData")
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b8\b\u0087\b\u0018\u00002\u00020\u0001BÁ\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0011\u001a\u00020\t\u0012\b\b\u0002\u0010\u0012\u001a\u00020\t\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\t\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001dJ\u0010\u0010!\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b!\u0010\u001fJ\u0010\u0010\"\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\"\u0010\u001fJ\u0010\u0010#\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b%\u0010$J\u0010\u0010&\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b&\u0010\u001dJ\u0010\u0010'\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b'\u0010\u001dJ\u0010\u0010(\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b(\u0010\u001dJ\u0010\u0010)\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b)\u0010\u001fJ\u0010\u0010*\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b*\u0010\u001fJ\u0010\u0010+\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b+\u0010$J\u0010\u0010,\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b,\u0010$J\u0010\u0010-\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b-\u0010\u001dJ\u0010\u0010.\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b.\u0010\u001dJ\u0010\u0010/\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b/\u0010$J\u0010\u00100\u001a\u00020\u0016HÆ\u0003¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\u0018HÆ\u0003¢\u0006\u0004\b2\u00103JÎ\u0001\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\u0010\u001a\u00020\u00042\b\b\u0002\u0010\u0011\u001a\u00020\t2\b\b\u0002\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0013\u001a\u00020\u00022\b\b\u0002\u0010\u0014\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\t2\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u0018HÆ\u0001¢\u0006\u0004\b4\u00105J\u0010\u00106\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b6\u0010\u001fJ\u0010\u00107\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b7\u0010\u001dJ\u001a\u00109\u001a\u00020\u00162\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b9\u0010:R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010;\u001a\u0004\b<\u0010\u001dR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010=\u001a\u0004\b>\u0010\u001fR\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010;\u001a\u0004\b?\u0010\u001dR\u001a\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b*\u0010=\u001a\u0004\b@\u0010\u001fR\u001a\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010=\u001a\u0004\bA\u0010\u001fR\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b,\u0010B\u001a\u0004\bC\u0010$R\u001a\u0010\u000b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010B\u001a\u0004\bD\u0010$R\u001a\u0010\f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b.\u0010;\u001a\u0004\bE\u0010\u001dR\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b/\u0010;\u001a\u0004\bF\u0010\u001dR\u001a\u0010\u000e\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b0\u0010;\u001a\u0004\bG\u0010\u001dR\u001a\u0010\u000f\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b2\u0010=\u001a\u0004\bH\u0010\u001fR\u001a\u0010\u0010\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010=\u001a\u0004\bI\u0010\u001fR\u001a\u0010\u0011\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010B\u001a\u0004\bB\u0010$R\u001a\u0010\u0012\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010B\u001a\u0004\bJ\u0010$R\u001a\u0010\u0013\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010;\u001a\u0004\bK\u0010\u001dR\u001a\u0010\u0014\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010;\u001a\u0004\b;\u0010\u001dR\u001a\u0010\u0015\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010B\u001a\u0004\bL\u0010$R\u001a\u0010\u0017\u001a\u00020\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010M\u001a\u0004\bN\u00101R\u001a\u0010\u0019\u001a\u00020\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010H\u001a\u0004\bO\u00103¨\u0006P"}, d2 = {"Laa/l;", "", "", "id", "", "uri", "originalEtype", "originalEncryptKey", "originalDownloadUrl", "", "originalUrlExpireTime", "originalFileExpireTime", "originalWidth", "originalHeight", "thumbnailEtype", "thumbnailEncryptKey", "thumbnailDownloadUrl", "thumbnailUrlExpireTime", "thumbnailFileExpireTime", "thumbnailWidth", "thumbnailHeight", "triggerTime", "", "isUploadToCloud", "", "score", "<init>", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;JJIIILjava/lang/String;Ljava/lang/String;JJIIJZF)V", "a", "()I", "l", "()Ljava/lang/String;", "m", "n", "o", "p", "()J", "q", "r", "s", "b", "c", "d", "e", "f", "g", "h", "i", "j", "()Z", "k", "()F", "t", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;JJIIILjava/lang/String;Ljava/lang/String;JJIIJZF)Laa/l;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "I", "v", "Ljava/lang/String;", "M", "y", "x", "w", "J", "B", "z", "C", "A", "G", "F", "E", "H", "K", "L", "Z", "N", "D", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 1)
public final class l {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f202t = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @c1(autoGenerate = true)
    private final int f203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    @androidx.room.j(name = "Uri")
    private final String f204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.room.j(name = "OriginalEtype")
    private final int f205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    @androidx.room.j(name = "OriginalEncryptKey")
    private final String f206d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    @androidx.room.j(name = "OriginalDownloadUrl")
    private final String f207e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.room.j(name = "OriginalUrlExpireTime")
    private final long f208f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.room.j(name = "OriginalFileExpireTime")
    private final long f209g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.room.j(name = "OriginalWidth")
    private final int f210h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.room.j(name = "OriginalHeight")
    private final int f211i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @androidx.room.j(name = "ThumbnailEtype")
    private final int f212j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    @androidx.room.j(name = "ThumbnailEncryptKey")
    private final String f213k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    @androidx.room.j(name = "ThumbnailDownloadUrl")
    private final String f214l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @androidx.room.j(name = "ThumbnailUrlExpireTime")
    private final long f215m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @androidx.room.j(name = "ThumbnailFileExpireTime")
    private final long f216n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @androidx.room.j(name = "ThumbnailWidth")
    private final int f217o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @androidx.room.j(name = "ThumbnailHeight")
    private final int f218p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @androidx.room.j(name = "TriggerTime")
    private final long f219q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @androidx.room.j(name = "IsUploadToCloud")
    private final boolean f220r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @androidx.room.j(name = "Score")
    private final float f221s;

    public l(int i10, @qd.l String uri, int i11, @qd.l String originalEncryptKey, @qd.l String originalDownloadUrl, long j10, long j11, int i12, int i13, int i14, @qd.l String thumbnailEncryptKey, @qd.l String thumbnailDownloadUrl, long j12, long j13, int i15, int i16, long j14, boolean z10, float f10) {
        Intrinsics.p(uri, "uri");
        Intrinsics.p(originalEncryptKey, "originalEncryptKey");
        Intrinsics.p(originalDownloadUrl, "originalDownloadUrl");
        Intrinsics.p(thumbnailEncryptKey, "thumbnailEncryptKey");
        Intrinsics.p(thumbnailDownloadUrl, "thumbnailDownloadUrl");
        this.f203a = i10;
        this.f204b = uri;
        this.f205c = i11;
        this.f206d = originalEncryptKey;
        this.f207e = originalDownloadUrl;
        this.f208f = j10;
        this.f209g = j11;
        this.f210h = i12;
        this.f211i = i13;
        this.f212j = i14;
        this.f213k = thumbnailEncryptKey;
        this.f214l = thumbnailDownloadUrl;
        this.f215m = j12;
        this.f216n = j13;
        this.f217o = i15;
        this.f218p = i16;
        this.f219q = j14;
        this.f220r = z10;
        this.f221s = f10;
    }

    public static /* synthetic */ l u(l lVar, int i10, String str, int i11, String str2, String str3, long j10, long j11, int i12, int i13, int i14, String str4, String str5, long j12, long j13, int i15, int i16, long j14, boolean z10, float f10, int i17, Object obj) {
        int i18 = (i17 & 1) != 0 ? lVar.f203a : i10;
        String str6 = (i17 & 2) != 0 ? lVar.f204b : str;
        return lVar.t(i18, str6, (i17 & 4) != 0 ? lVar.f205c : i11, (i17 & 8) != 0 ? lVar.f206d : str2, (i17 & 16) != 0 ? lVar.f207e : str3, (i17 & 32) != 0 ? lVar.f208f : j10, (i17 & 64) != 0 ? lVar.f209g : j11, (i17 & 128) != 0 ? lVar.f210h : i12, (i17 & 256) != 0 ? lVar.f211i : i13, (i17 & 512) != 0 ? lVar.f212j : i14, (i17 & 1024) != 0 ? lVar.f213k : str4, (i17 & 2048) != 0 ? lVar.f214l : str5, (i17 & 4096) != 0 ? lVar.f215m : j12, (i17 & 8192) != 0 ? lVar.f216n : j13, (i17 & 16384) != 0 ? lVar.f217o : i15, (32768 & i17) != 0 ? lVar.f218p : i16, (i17 & 65536) != 0 ? lVar.f219q : j14, (i17 & 131072) != 0 ? lVar.f220r : z10, (i17 & 262144) != 0 ? lVar.f221s : f10);
    }

    public final int A() {
        return this.f211i;
    }

    public final long B() {
        return this.f208f;
    }

    public final int C() {
        return this.f210h;
    }

    public final float D() {
        return this.f221s;
    }

    @qd.l
    public final String E() {
        return this.f214l;
    }

    @qd.l
    public final String F() {
        return this.f213k;
    }

    public final int G() {
        return this.f212j;
    }

    public final long H() {
        return this.f216n;
    }

    public final int I() {
        return this.f218p;
    }

    public final long J() {
        return this.f215m;
    }

    public final int K() {
        return this.f217o;
    }

    public final long L() {
        return this.f219q;
    }

    @qd.l
    public final String M() {
        return this.f204b;
    }

    public final boolean N() {
        return this.f220r;
    }

    public final int a() {
        return this.f203a;
    }

    public final int b() {
        return this.f212j;
    }

    @qd.l
    public final String c() {
        return this.f213k;
    }

    @qd.l
    public final String d() {
        return this.f214l;
    }

    public final long e() {
        return this.f215m;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f203a == lVar.f203a && Intrinsics.g(this.f204b, lVar.f204b) && this.f205c == lVar.f205c && Intrinsics.g(this.f206d, lVar.f206d) && Intrinsics.g(this.f207e, lVar.f207e) && this.f208f == lVar.f208f && this.f209g == lVar.f209g && this.f210h == lVar.f210h && this.f211i == lVar.f211i && this.f212j == lVar.f212j && Intrinsics.g(this.f213k, lVar.f213k) && Intrinsics.g(this.f214l, lVar.f214l) && this.f215m == lVar.f215m && this.f216n == lVar.f216n && this.f217o == lVar.f217o && this.f218p == lVar.f218p && this.f219q == lVar.f219q && this.f220r == lVar.f220r && Float.compare(this.f221s, lVar.f221s) == 0;
    }

    public final long f() {
        return this.f216n;
    }

    public final int g() {
        return this.f217o;
    }

    public final int h() {
        return this.f218p;
    }

    public int hashCode() {
        return Float.hashCode(this.f221s) + y2.a(this.f220r, h4.a(this.f219q, r1.a(this.f218p, r1.a(this.f217o, h4.a(this.f216n, h4.a(this.f215m, k0.a(this.f214l, k0.a(this.f213k, r1.a(this.f212j, r1.a(this.f211i, r1.a(this.f210h, h4.a(this.f209g, h4.a(this.f208f, k0.a(this.f207e, k0.a(this.f206d, r1.a(this.f205c, k0.a(this.f204b, Integer.hashCode(this.f203a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final long i() {
        return this.f219q;
    }

    public final boolean j() {
        return this.f220r;
    }

    public final float k() {
        return this.f221s;
    }

    @qd.l
    public final String l() {
        return this.f204b;
    }

    public final int m() {
        return this.f205c;
    }

    @qd.l
    public final String n() {
        return this.f206d;
    }

    @qd.l
    public final String o() {
        return this.f207e;
    }

    public final long p() {
        return this.f208f;
    }

    public final long q() {
        return this.f209g;
    }

    public final int r() {
        return this.f210h;
    }

    public final int s() {
        return this.f211i;
    }

    @qd.l
    public final l t(int i10, @qd.l String uri, int i11, @qd.l String originalEncryptKey, @qd.l String originalDownloadUrl, long j10, long j11, int i12, int i13, int i14, @qd.l String thumbnailEncryptKey, @qd.l String thumbnailDownloadUrl, long j12, long j13, int i15, int i16, long j14, boolean z10, float f10) {
        Intrinsics.p(uri, "uri");
        Intrinsics.p(originalEncryptKey, "originalEncryptKey");
        Intrinsics.p(originalDownloadUrl, "originalDownloadUrl");
        Intrinsics.p(thumbnailEncryptKey, "thumbnailEncryptKey");
        Intrinsics.p(thumbnailDownloadUrl, "thumbnailDownloadUrl");
        return new l(i10, uri, i11, originalEncryptKey, originalDownloadUrl, j10, j11, i12, i13, i14, thumbnailEncryptKey, thumbnailDownloadUrl, j12, j13, i15, i16, j14, z10, f10);
    }

    @qd.l
    public String toString() {
        int i10 = this.f203a;
        String str = this.f204b;
        int i11 = this.f205c;
        String str2 = this.f206d;
        String str3 = this.f207e;
        long j10 = this.f208f;
        long j11 = this.f209g;
        int i12 = this.f210h;
        int i13 = this.f211i;
        int i14 = this.f212j;
        String str4 = this.f213k;
        String str5 = this.f214l;
        long j12 = this.f215m;
        long j13 = this.f216n;
        int i15 = this.f217o;
        int i16 = this.f218p;
        long j14 = this.f219q;
        boolean z10 = this.f220r;
        float f10 = this.f221s;
        StringBuilder sbA = androidx.work.impl.background.systemjob.d.a("KidImageDetectDataEntity(id=", i10, ", uri=", str, ", originalEtype=");
        l2.a(sbA, i11, ", originalEncryptKey=", str2, ", originalDownloadUrl=");
        sbA.append(str3);
        sbA.append(", originalUrlExpireTime=");
        sbA.append(j10);
        t0.a(sbA, ", originalFileExpireTime=", j11, ", originalWidth=");
        androidx.compose.ui.spatial.d.a(sbA, i12, ", originalHeight=", i13, ", thumbnailEtype=");
        l2.a(sbA, i14, ", thumbnailEncryptKey=", str4, ", thumbnailDownloadUrl=");
        sbA.append(str5);
        sbA.append(", thumbnailUrlExpireTime=");
        sbA.append(j12);
        t0.a(sbA, ", thumbnailFileExpireTime=", j13, ", thumbnailWidth=");
        androidx.compose.ui.spatial.d.a(sbA, i15, ", thumbnailHeight=", i16, ", triggerTime=");
        sbA.append(j14);
        sbA.append(", isUploadToCloud=");
        sbA.append(z10);
        sbA.append(", score=");
        sbA.append(f10);
        sbA.append(")");
        return sbA.toString();
    }

    public final int v() {
        return this.f203a;
    }

    @qd.l
    public final String w() {
        return this.f207e;
    }

    @qd.l
    public final String x() {
        return this.f206d;
    }

    public final int y() {
        return this.f205c;
    }

    public final long z() {
        return this.f209g;
    }

    public /* synthetic */ l(int i10, String str, int i11, String str2, String str3, long j10, long j11, int i12, int i13, int i14, String str4, String str5, long j12, long j13, int i15, int i16, long j14, boolean z10, float f10, int i17, DefaultConstructorMarker defaultConstructorMarker) {
        this((i17 & 1) != 0 ? 0 : i10, str, (i17 & 4) != 0 ? 0 : i11, (i17 & 8) != 0 ? "" : str2, (i17 & 16) != 0 ? "" : str3, (i17 & 32) != 0 ? 0L : j10, (i17 & 64) != 0 ? 0L : j11, (i17 & 128) != 0 ? 0 : i12, (i17 & 256) != 0 ? 0 : i13, (i17 & 512) != 0 ? 0 : i14, (i17 & 1024) != 0 ? "" : str4, (i17 & 2048) != 0 ? "" : str5, (i17 & 4096) != 0 ? 0L : j12, (i17 & 8192) != 0 ? 0L : j13, (i17 & 16384) != 0 ? 0 : i15, (32768 & i17) != 0 ? 0 : i16, j14, (131072 & i17) != 0 ? false : z10, (i17 & 262144) != 0 ? 0.0f : f10);
    }
}