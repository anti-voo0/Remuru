package androidx.compose.ui.spatial;

import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.internal.f0;

/* JADX INFO: compiled from: RectList.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\bM\u001a \u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0080\b¢\u0006\u0004\b\u0004\u0010\u0005\u001aH\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0080\b¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0018\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0080\b¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0018\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0080\b¢\u0006\u0004\b\u0013\u0010\u0012\u001a\u0018\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0080\b¢\u0006\u0004\b\u0014\u0010\u0012\u001a \u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0000H\u0080\b¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0018\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003H\u0080\b¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0018\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003H\u0080\b¢\u0006\u0004\b\u0019\u0010\u0018\u001a(\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0080\b¢\u0006\u0004\b\u001a\u0010\u001b\u001a \u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0000H\u0080\b¢\u0006\u0004\b\u001c\u0010\u0016\u001a\u0018\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0080\b¢\u0006\u0004\b\u001d\u0010\u0012\u001a\u0018\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0080\b¢\u0006\u0004\b\u001e\u0010\u0012\u001a\u0018\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0080\b¢\u0006\u0004\b\u001f\u0010\u0012\u001a\u0018\u0010 \u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0080\b¢\u0006\u0004\b \u0010\u0012\u001a\u0018\u0010!\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003H\u0080\b¢\u0006\u0004\b!\u0010\u0018\u001a(\u0010\"\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0080\b¢\u0006\u0004\b\"\u0010\u001b\u001a\u0018\u0010\u0001\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\u0003H\u0080\b¢\u0006\u0004\b\u0001\u0010\u0012\u001a\u0018\u0010\u0002\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\u0003H\u0080\b¢\u0006\u0004\b\u0002\u0010\u0012\u001a0\u0010(\u001a\u00020\t2\u0006\u0010$\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\u0003H\u0080\b¢\u0006\u0004\b(\u0010)\u001a\u0014\u0010*\u001a\u00020\u0003*\u00020\tH\u0080\b¢\u0006\u0004\b*\u0010+\u001aW\u00102\u001a\u00020\u00002\u0006\u0010,\u001a\u00020\u00002\u0006\u0010-\u001a\u00020\u00002\u0006\u0010.\u001a\u00020\u00002\u0006\u0010/\u001a\u00020\u00002\u0006\u00100\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u00101\u001a\u00020\u0000H\u0000¢\u0006\u0004\b2\u00103\u001a?\u00101\u001a\u00020\u00002\u0006\u00104\u001a\u00020\u00002\u0006\u00105\u001a\u00020\u00002\u0006\u00106\u001a\u00020\u00002\u0006\u00107\u001a\u00020\u00002\u0006\u00108\u001a\u00020\u00002\u0006\u00109\u001a\u00020\u0000H\u0000¢\u0006\u0004\b1\u0010:\"\u0014\u0010<\u001a\u00020\u00008\u0000X\u0080T¢\u0006\u0006\n\u0004\b2\u0010;\"\u0014\u0010=\u001a\u00020\u00008\u0000X\u0080T¢\u0006\u0006\n\u0004\b1\u0010;\"\u0014\u0010?\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b>\u0010;\"\u0014\u0010A\u001a\u00020\u00008\u0000X\u0080T¢\u0006\u0006\n\u0004\b@\u0010;\"\u0014\u0010C\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\bB\u0010;\"\u0014\u0010D\u001a\u00020\u00008\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001a\u0010;\"\u0014\u0010E\u001a\u00020\u00008\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0017\u0010;\"\u0014\u0010F\u001a\u00020\u00008\u0000X\u0080T¢\u0006\u0006\n\u0004\b\"\u0010;\"\u0014\u0010G\u001a\u00020\u00008\u0000X\u0080T¢\u0006\u0006\n\u0004\b!\u0010;\"\u0014\u0010H\u001a\u00020\u00008\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0019\u0010;\"\u0014\u0010I\u001a\u00020\u00008\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001c\u0010;\"\u0014\u0010J\u001a\u00020\u00008\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0015\u0010;\"\u001a\u0010M\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010K\u001a\u0004\b>\u0010L\"\u001a\u0010N\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0004\u0010K\u001a\u0004\b@\u0010L\"\u0014\u0010O\u001a\u00020\u00038\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010K\"\u0014\u0010P\u001a\u00020\u00038\u0002X\u0082T¢\u0006\u0006\n\u0004\b*\u0010K\"\u001a\u0010Q\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u0010K\u001a\u0004\bB\u0010L\"\u0014\u0010R\u001a\u00020\u00008\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001e\u0010;\"\u0014\u0010S\u001a\u00020\u00008\u0000X\u0080T¢\u0006\u0006\n\u0004\b \u0010;\"\u0014\u0010T\u001a\u00020\u00008\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0014\u0010;\"\u0014\u0010U\u001a\u00020\u00008\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0013\u0010;¨\u0006V"}, d2 = {"", "x", "y", "", "n", "(II)J", "itemId", "parentId", "lastChildOffset", "", "updated", "focusable", "gesturable", "hasCallbacks", "m", "(IIIZZZZ)J", "meta", "w", "(J)I", "u", "t", "l", "(JI)J", "g", "(J)J", "j", "f", "(JZZ)J", "k", "q", "r", "v", "s", "i", "h", "xy", "srcLT", "srcRB", "destLT", "destRB", "o", "(JJJJ)Z", "p", "(Z)J", "axis", "queryL", "queryT", "queryR", "queryB", "b", "a", "(IIIIIIIII)I", "distanceMin", "distanceMax", "queryCrossAxisMax", "queryCrossAxisMin", "crossAxisMax", "crossAxisMin", "(IIIIII)I", "I", "LongsPerItem", "InitialSize", "c", "Lower25Bits", "d", "Lower10Bits", "e", "MaxSupportedId", "MaxSupportedLastChildOffset", "BitOffsetForParentId", "BitOffsetForLastChildOffset", "BitOffsetForUpdated", "BitOffsetForFocusable", "BitOffsetForGesturable", "BitOffsetForHasCallbacks", "J", "()J", "EverythingButLastChildOffset", "EverythingButParentId", "PackedIntsLowestBit", "PackedIntsHighestBit", "TombStone", "AxisNorth", "AxisSouth", "AxisWest", "AxisEast", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRectList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RectList.kt\nandroidx/compose/ui/spatial/RectListKt\n+ 2 RectManager.kt\nandroidx/compose/ui/spatial/RectManagerKt\n*L\n1#1,1268:1\n1170#1:1269\n1170#1:1270\n1170#1:1271\n1170#1:1272\n1063#1:1277\n1170#1:1278\n1064#1:1279\n1170#1:1280\n1065#1:1281\n1170#1:1282\n1066#1:1283\n1170#1:1284\n1067#1,4:1285\n703#2:1273\n703#2:1274\n703#2:1275\n703#2:1276\n*S KotlinDebug\n*F\n+ 1 RectList.kt\nandroidx/compose/ui/spatial/RectListKt\n*L\n1063#1:1269\n1064#1:1270\n1065#1:1271\n1066#1:1272\n1044#1:1277\n1044#1:1278\n1044#1:1279\n1044#1:1280\n1044#1:1281\n1044#1:1282\n1044#1:1283\n1044#1:1284\n1044#1:1285,4\n1097#1:1273\n1098#1:1274\n1133#1:1275\n1134#1:1276\n*E\n"})
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f36076a = 3;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f36077b = 64;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f36078c = 33554431;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f36079d = 1023;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f36080e = 33554431;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f36081f = 1023;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f36082g = 25;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f36083h = 50;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f36084i = 60;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f36085j = 61;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f36086k = 62;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f36087l = 63;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final long f36088m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final long f36089n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final long f36090o = 4294967297L;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final long f36091p = -9223372034707292160L;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final long f36092q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f36093r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f36094s = 1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f36095t = 2;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f36096u = 3;

    static {
        long j10 = 1023;
        ULong.h(j10);
        f36088m = (j10 << 50) ^ (-1);
        f36089n = (-1) ^ (((long) 33554431) << 25);
        long j11 = 33554431;
        f36092q = j11 | (((long) Math.min(0, 1023)) << 50) | (j11 << 25);
    }

    public static final int a(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        if (i10 == 0) {
            return b(i12, i18, i13, i11, i17, i15);
        }
        if (i10 == 1) {
            return b(i16, i14, i13, i11, i17, i15);
        }
        if (i10 == 2) {
            return b(i11, i17, i14, i12, i18, i16);
        }
        if (i10 != 3) {
            return Integer.MAX_VALUE;
        }
        return b(i15, i13, i14, i12, i18, i16);
    }

    public static final int b(int i10, int i11, int i12, int i13, int i14, int i15) {
        int i16 = i10 - i11;
        return (((Math.max(i13, i15) + (i12 - i13)) - Math.min(i12, i14)) + 1) * (i16 + 1);
    }

    public static final long c() {
        return f36088m;
    }

    public static final long d() {
        return f36089n;
    }

    public static final long e() {
        return f36092q;
    }

    public static final long f(long j10, boolean z10, boolean z11) {
        return (j10 & (-6917529027641081857L)) | ((z10 ? 1L : 0L) * f0.f110427r) | ((z11 ? 1L : 0L) * 4611686018427387904L);
    }

    public static final long g(long j10) {
        return j10 | 1152921504606846976L;
    }

    public static final long h(long j10, boolean z10, boolean z11) {
        return (j10 & 8070450532247928831L) | ((z10 ? 1L : 0L) * 1152921504606846976L) | ((z11 ? 1L : 0L) * Long.MIN_VALUE);
    }

    public static final long i(long j10) {
        return j10 | (((j10 >> 63) & 1) << 60);
    }

    public static final long j(long j10) {
        return j10 & (-1152921504606846977L);
    }

    public static final long k(long j10, int i10) {
        return (j10 & f36088m) | (((long) Math.min(i10, 1023)) << 50);
    }

    public static final long l(long j10, int i10) {
        return (j10 & f36089n) | (((long) (i10 & 33554431)) << 25);
    }

    public static final long m(int i10, int i11, int i12, boolean z10, boolean z11, boolean z12, boolean z13) {
        return ((z12 ? 1L : 0L) << 62) | ((z13 ? 1L : 0L) << 63) | ((z11 ? 1L : 0L) << 61) | ((z10 ? 1L : 0L) << 60) | (((long) Math.min(i12, 1023)) << 50) | (((long) (i11 & 33554431)) << 25) | ((long) (i10 & 33554431));
    }

    public static final long n(int i10, int i11) {
        return (((long) i11) & 4294967295L) | (((long) i10) << 32);
    }

    public static final boolean o(long j10, long j11, long j12, long j13) {
        return ((((j13 - j10) - 4294967297L) | ((j11 - j12) - 4294967297L)) & (-9223372034707292160L)) == 0;
    }

    public static final long p(boolean z10) {
        return z10 ? 1L : 0L;
    }

    public static final int q(long j10) {
        return ((int) (j10 >> 61)) & 1;
    }

    public static final int r(long j10) {
        return ((int) (j10 >> 62)) & 1;
    }

    public static final int s(long j10) {
        return ((int) (j10 >> 63)) & 1;
    }

    public static final int t(long j10) {
        return ((int) (j10 >> 50)) & 1023;
    }

    public static final int u(long j10) {
        return ((int) (j10 >> 25)) & 33554431;
    }

    public static final int v(long j10) {
        return ((int) (j10 >> 60)) & 1;
    }

    public static final int w(long j10) {
        return ((int) j10) & 33554431;
    }

    public static final int x(long j10) {
        return (int) (j10 >> 32);
    }

    public static final int y(long j10) {
        return (int) j10;
    }
}