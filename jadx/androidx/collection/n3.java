package androidx.collection;

import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SieveCache.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b1\u001a0\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0080\b¢\u0006\u0004\b\u0007\u0010\b\u001a0\u0010\n\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\tH\u0080\b¢\u0006\u0004\b\n\u0010\u000b\u001a\u0018\u0010\f\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0002H\u0080\b¢\u0006\u0004\b\f\u0010\r\u001a \u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0080\b¢\u0006\u0004\b\u000e\u0010\u000f\u001a \u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0002H\u0080\b¢\u0006\u0004\b\u0010\u0010\u000f\u001a\u0018\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0080\b¢\u0006\u0004\b\u0011\u0010\u0012\u001a \u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0002H\u0080\b¢\u0006\u0004\b\u0015\u0010\u0016\u001a \u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0002H\u0080\b¢\u0006\u0004\b\u0017\u0010\u000f\u001a \u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0002H\u0080\b¢\u0006\u0004\b\u0018\u0010\u000f\u001a\u0018\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0080\b¢\u0006\u0004\b\u0019\u0010\u0012\"\u0014\u0010\u001b\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u001a\"\u001a\u0010\u001f\u001a\u00020\u00028\u0000X\u0081T¢\u0006\f\n\u0004\b\u0018\u0010\u001c\u0012\u0004\b\u001d\u0010\u001e\"\u001a\u0010!\u001a\u00020\u00008\u0000X\u0081T¢\u0006\f\n\u0004\b\f\u0010\u001a\u0012\u0004\b \u0010\u001e\"\u0014\u0010\"\u001a\u00020\u00008\u0000X\u0080T¢\u0006\u0006\n\u0004\b\n\u0010\u001a\"\u0014\u0010#\u001a\u00020\u00008\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0007\u0010\u001a\"\u0014\u0010$\u001a\u00020\u00008\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0015\u0010\u001a\"\u0014\u0010%\u001a\u00020\u00008\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0017\u0010\u001a\"\u0014\u0010&\u001a\u00020\u00008\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a\"\u0014\u0010(\u001a\u00020\u00008\u0000X\u0080T¢\u0006\u0006\n\u0004\b'\u0010\u001a\"\u001a\u0010,\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+\"\u0014\u0010.\u001a\u00020\u00028\u0000X\u0080T¢\u0006\u0006\n\u0004\b-\u0010\u001c\"\u0014\u00100\u001a\u00020\u00008\u0000X\u0080T¢\u0006\u0006\n\u0004\b/\u0010\u001a\"\u001f\u00105\u001a\u00020\u0002*\u00020\u00008À\u0002X\u0081\u0004¢\u0006\f\u0012\u0004\b3\u00104\u001a\u0004\b1\u00102\"\u001f\u00106\u001a\u00020\u0002*\u00020\u00008À\u0002X\u0081\u0004¢\u0006\f\u0012\u0004\b/\u00104\u001a\u0004\b-\u00102\"\u0019\u00108\u001a\u00020\u0002*\u00020\u00008À\u0002X\u0080\u0004¢\u0006\u0006\u001a\u0004\b7\u00102\"\u0019\u0010\u0013\u001a\u00020\u0002*\u00020\u00008À\u0002X\u0080\u0004¢\u0006\u0006\u001a\u0004\b9\u00102\"\u0019\u0010\u0014\u001a\u00020\u0002*\u00020\u00008À\u0002X\u0080\u0004¢\u0006\u0006\u001a\u0004\b'\u00102¨\u0006:"}, d2 = {"", "node", "", "previous", "next", "", "mapping", "e", "(JII[J)J", "", "d", "(JII[I)J", "c", "(I)J", "t", "(JI)J", "s", "a", "(J)J", "src", "dst", "f", "(II)J", "g", "b", "h", "J", "MaxSize", "I", "m", "()V", "NodeInvalidLink", "n", "NodeLinkMask", "NodeLinksMask", "NodeVisitedBit", "NodeMetaMask", "NodeMetaAndNextMask", "NodeMetaAndPreviousMask", "i", "EmptyNode", "j", "[J", "()[J", "EmptyNodes", "k", "InvalidMappingLink", "l", "InvalidMapping", "o", "(J)I", "p", "(J)V", "previousNode", "nextNode", "r", "visited", "q", "collection"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSieveCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SieveCache.kt\nandroidx/collection/SieveCacheKt\n*L\n1#1,1148:1\n1147#1:1149\n1147#1:1150\n*S KotlinDebug\n*F\n+ 1 SieveCache.kt\nandroidx/collection/SieveCacheKt\n*L\n1097#1:1149\n1099#1:1150\n*E\n"})
public final class n3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f6101a = 2147483646;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f6102b = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f6103c = 2147483647L;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f6104d = 4611686018427387903L;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f6105e = 4611686018427387904L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f6106f = -4611686018427387904L;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final long f6107g = -4611686016279904257L;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final long f6108h = -2147483648L;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long f6109i = 4611686018427387903L;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private static final long[] f6110j = new long[0];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f6111k = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final long f6112l = 9223372034707292159L;

    public static final long a(long j10) {
        return j10 & 4611686018427387903L;
    }

    public static final long b(long j10, int i10) {
        return (j10 & (-4294967296L)) | ((long) i10);
    }

    public static final long c(int i10) {
        return (((long) i10) & f6103c) | 4611686016279904256L;
    }

    public static final long d(long j10, int i10, int i11, @qd.l int[] mapping) {
        Intrinsics.p(mapping, "mapping");
        return (((j10 & f6106f) | ((long) (i10 == Integer.MAX_VALUE ? Integer.MAX_VALUE : mapping[i10]))) << 31) | ((long) (i11 != Integer.MAX_VALUE ? mapping[i11] : Integer.MAX_VALUE));
    }

    public static final long e(long j10, int i10, int i11, @qd.l long[] mapping) {
        Intrinsics.p(mapping, "mapping");
        return (((j10 & f6106f) | ((long) (i10 == Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) (mapping[i10] & 4294967295L)))) << 31) | ((long) (i11 != Integer.MAX_VALUE ? (int) (mapping[i11] & 4294967295L) : Integer.MAX_VALUE));
    }

    public static final long f(int i10, int i11) {
        return ((long) i11) | (((long) i10) << 32);
    }

    public static final long g(long j10, int i10) {
        return (j10 & 4294967295L) | (((long) i10) << 32);
    }

    public static final long h(long j10) {
        return (j10 & 4294967295L) | (-4294967296L);
    }

    public static final int i(long j10) {
        return (int) (j10 & 4294967295L);
    }

    @qd.l
    public static final long[] j() {
        return f6110j;
    }

    public static final int k(long j10) {
        return (int) (j10 & f6103c);
    }

    @PublishedApi
    public static /* synthetic */ void l(long j10) {
    }

    @PublishedApi
    public static /* synthetic */ void m() {
    }

    @PublishedApi
    public static /* synthetic */ void n() {
    }

    public static final int o(long j10) {
        return (int) ((j10 >> 31) & f6103c);
    }

    @PublishedApi
    public static /* synthetic */ void p(long j10) {
    }

    public static final int q(long j10) {
        return (int) ((j10 >> 32) & 4294967295L);
    }

    public static final int r(long j10) {
        return (int) ((j10 >> 62) & 1);
    }

    public static final long s(long j10, int i10) {
        return (j10 & f6108h) | (((long) i10) & f6103c);
    }

    public static final long t(long j10, int i10) {
        return (j10 & f6107g) | ((((long) i10) & f6103c) << 31);
    }
}