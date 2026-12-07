package androidx.collection;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.PublishedApi;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ScatterMap.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000l\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0001\n\u0002\b\t\u001a%\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a%\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001aQ\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012*\u0010\n\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\t0\b\"\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\t¢\u0006\u0004\b\u000b\u0010\f\u001a \u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0080\b¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001a\u0010\u0015\u001a\u00020\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0080\b¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0018\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000fH\u0080\b¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0018\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000fH\u0080\b¢\u0006\u0004\b\u001a\u0010\u0019\u001a\u0017\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u001b\u0010\u0019\u001a\u0017\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u001d\u0010\u0019\u001a\u0017\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u001e\u0010\u0019\u001a\u0017\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u001f\u0010\u0019\u001a \u0010#\u001a\u00020\"2\u0006\u0010 \u001a\u00020\r2\u0006\u0010!\u001a\u00020\u000fH\u0081\b¢\u0006\u0004\b#\u0010$\u001a0\u0010&\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\"H\u0080\b¢\u0006\u0004\b&\u0010'\u001a(\u0010(\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\r2\u0006\u0010!\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\"H\u0080\b¢\u0006\u0004\b(\u0010)\u001a \u0010,\u001a\u00020+2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010*\u001a\u00020\u000fH\u0080\b¢\u0006\u0004\b,\u0010-\u001a \u0010.\u001a\u00020+2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010*\u001a\u00020\u000fH\u0080\b¢\u0006\u0004\b.\u0010-\u001a \u0010/\u001a\u00020+2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010*\u001a\u00020\u000fH\u0080\b¢\u0006\u0004\b/\u0010-\u001a\u0018\u0010\u001c\u001a\u00020+2\u0006\u0010%\u001a\u00020\"H\u0081\b¢\u0006\u0004\b\u001c\u00100\u001a\u0018\u00102\u001a\u00020\u000f*\u00060\"j\u0002`1H\u0081\b¢\u0006\u0004\b2\u00103\u001a\u0018\u00105\u001a\u00020\u000f*\u00060\"j\u0002`4H\u0080\b¢\u0006\u0004\b5\u00103\u001a\u0018\u00106\u001a\u00020\"*\u00060\"j\u0002`4H\u0080\b¢\u0006\u0004\b6\u00107\u001a\u0018\u00108\u001a\u00020+*\u00060\"j\u0002`4H\u0080\b¢\u0006\u0004\b8\u00100\u001a$\u0010:\u001a\u00060\"j\u0002`92\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010!\u001a\u00020\u000fH\u0080\b¢\u0006\u0004\b:\u0010$\u001a$\u0010;\u001a\u00060\"j\u0002`4*\u00060\"j\u0002`92\u0006\u0010,\u001a\u00020\u000fH\u0081\b¢\u0006\u0004\b;\u0010<\u001a\u001c\u0010=\u001a\u00060\"j\u0002`4*\u00060\"j\u0002`9H\u0080\b¢\u0006\u0004\b=\u00107\u001a\u001c\u0010>\u001a\u00060\"j\u0002`4*\u00060\"j\u0002`9H\u0081\b¢\u0006\u0004\b>\u00107\"\u0014\u0010@\u001a\u00020\"8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0012\u0010?\"\u0014\u0010A\u001a\u00020\"8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0003\u0010?\"\u0014\u0010B\u001a\u00020\"8\u0000X\u0080T¢\u0006\u0006\n\u0004\b5\u0010?\"\u001a\u0010F\u001a\u00020\"8\u0000X\u0081T¢\u0006\f\n\u0004\bC\u0010?\u0012\u0004\bD\u0010E\"\u0014\u0010I\u001a\u00020\r8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\bG\u0010H\"\u0014\u0010K\u001a\u00020\u000f8\u0000X\u0080T¢\u0006\u0006\n\u0004\bD\u0010J\"\u0014\u0010L\u001a\u00020\u000f8\u0000X\u0080T¢\u0006\u0006\n\u0004\b:\u0010J\"\u0014\u0010M\u001a\u00020\u000f8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0018\u0010J\"\"\u0010P\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0004\u0012\u00020N0\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010O\"\u0014\u0010Q\u001a\u00020\u000f8\u0000X\u0080T¢\u0006\u0006\n\u0004\b8\u0010J\"\u001a\u0010R\u001a\u00020\"8\u0000X\u0081T¢\u0006\f\n\u0004\b\u0015\u0010?\u0012\u0004\bC\u0010E\"\u001a\u0010S\u001a\u00020\"8\u0000X\u0081T¢\u0006\f\n\u0004\b.\u0010?\u0012\u0004\bG\u0010E*\f\b\u0000\u0010T\"\u00020\"2\u00020\"*\f\b\u0000\u0010U\"\u00020\"2\u00020\"*\f\b\u0000\u0010V\"\u00020\"2\u00020\"¨\u0006W"}, d2 = {"K", "V", "Landroidx/collection/h3;", "b", "()Landroidx/collection/h3;", "Landroidx/collection/r2;", "u", "()Landroidx/collection/r2;", "", "Lkotlin/Pair;", "pairs", "v", "([Lkotlin/Pair;)Landroidx/collection/r2;", "", "metadata", "", "capacity", "", "a", "([JI)V", "", "k", "(Ljava/lang/Object;)I", "hash", "h", "(I)I", "i", "x", "n", "y", "p", "A", "data", "offset", "", "z", "([JI)J", "value", "B", "([JIIJ)V", "C", "([JIJ)V", "index", "", "m", "([JI)Z", "l", "o", "(J)Z", "Landroidx/collection/StaticBitmask;", "q", "(J)I", "Landroidx/collection/Bitmask;", "c", "w", "(J)J", "j", "Landroidx/collection/Group;", "g", "t", "(JI)J", "r", "s", "J", "AllEmpty", "Empty", "Deleted", "d", "f", "()V", "Sentinel", "e", "[J", "EmptyGroup", "I", "GroupWidth", "ClonedMetadataCount", "DefaultScatterCapacity", "", "Landroidx/collection/r2;", "EmptyScatterMap", "MurmurHashC1", "BitmaskLsb", "BitmaskMsb", "Bitmask", "Group", "StaticBitmask", "collection"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScatterMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1787:1\n1254#1,6:1789\n1220#1:1795\n1220#1:1796\n1220#1:1797\n1297#1:1798\n1#2:1788\n*S KotlinDebug\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1230#1:1789,6\n1262#1:1795\n1265#1:1796\n1268#1:1797\n1303#1:1798\n*E\n"})
public final class i3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f6012a = -9187201950435737472L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f6013b = 128;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f6014c = 254;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f6015d = 255;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f6017f = 8;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f6018g = 7;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f6019h = 6;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f6021j = -862048943;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final long f6022k = 72340172838076673L;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final long f6023l = -9187201950435737472L;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final long[] f6016e = {-9187201950435737345L, -1};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final r2 f6020i = new r2(0);

    public static final int A(int i10) {
        if (i10 == 7) {
            return 8;
        }
        return androidx.appcompat.widget.a.a(i10, 1, 7, i10);
    }

    public static final void B(@qd.l long[] data, int i10, int i11, long j10) {
        Intrinsics.p(data, "data");
        int i12 = i11 >> 3;
        int i13 = (i11 & 7) << 3;
        long j11 = (j10 << i13) | (data[i12] & (~(255 << i13)));
        data[i12] = j11;
        data[(((i11 - 7) & i10) + (i10 & 7)) >> 3] = j11;
    }

    public static final void C(@qd.l long[] data, int i10, long j10) {
        Intrinsics.p(data, "data");
        int i11 = i10 >> 3;
        int i12 = (i10 & 7) << 3;
        data[i11] = (j10 << i12) | (data[i11] & (~(255 << i12)));
    }

    public static final void a(@qd.l long[] metadata, int i10) {
        Intrinsics.p(metadata, "metadata");
        int i11 = (i10 + 7) >> 3;
        for (int i12 = 0; i12 < i11; i12++) {
            long j10 = metadata[i12] & (-9187201950435737472L);
            metadata[i12] = (-72340172838076674L) & ((~j10) + (j10 >>> 7));
        }
        int iNe = ArraysKt.Ne(metadata);
        int i13 = iNe - 1;
        metadata[i13] = (metadata[i13] & 72057594037927935L) | (-72057594037927936L);
        metadata[iNe] = metadata[0];
    }

    @qd.l
    public static final <K, V> h3<K, V> b() {
        r2 r2Var = f6020i;
        Intrinsics.n(r2Var, "null cannot be cast to non-null type androidx.collection.ScatterMap<K of androidx.collection.ScatterMapKt.emptyScatterMap, V of androidx.collection.ScatterMapKt.emptyScatterMap>");
        return r2Var;
    }

    public static final int c(long j10) {
        return Long.numberOfTrailingZeros(j10) >> 3;
    }

    @PublishedApi
    public static /* synthetic */ void d() {
    }

    @PublishedApi
    public static /* synthetic */ void e() {
    }

    @PublishedApi
    public static /* synthetic */ void f() {
    }

    public static final long g(@qd.l long[] metadata, int i10) {
        Intrinsics.p(metadata, "metadata");
        int i11 = i10 >> 3;
        int i12 = (i10 & 7) << 3;
        return (((-i12) >> 63) & (metadata[i11 + 1] << (64 - i12))) | (metadata[i11] >>> i12);
    }

    public static final int h(int i10) {
        return i10 >>> 7;
    }

    public static final int i(int i10) {
        return i10 & 127;
    }

    public static final boolean j(long j10) {
        return j10 != 0;
    }

    public static final int k(@qd.m Object obj) {
        int iHashCode = (obj != null ? obj.hashCode() : 0) * f6021j;
        return iHashCode ^ (iHashCode << 16);
    }

    public static final boolean l(@qd.l long[] metadata, int i10) {
        Intrinsics.p(metadata, "metadata");
        return ((metadata[i10 >> 3] >> ((i10 & 7) << 3)) & 255) == 254;
    }

    public static final boolean m(@qd.l long[] metadata, int i10) {
        Intrinsics.p(metadata, "metadata");
        return ((metadata[i10 >> 3] >> ((i10 & 7) << 3)) & 255) == 128;
    }

    @PublishedApi
    public static final boolean n(long j10) {
        return j10 < 128;
    }

    public static final boolean o(@qd.l long[] metadata, int i10) {
        Intrinsics.p(metadata, "metadata");
        return ((metadata[i10 >> 3] >> ((i10 & 7) << 3)) & 255) < 128;
    }

    public static final int p(int i10) {
        if (i10 == 7) {
            return 6;
        }
        return i10 - (i10 / 8);
    }

    @PublishedApi
    public static final int q(long j10) {
        return Long.numberOfTrailingZeros(j10) >> 3;
    }

    public static final long r(long j10) {
        return j10 & ((~j10) << 6) & (-9187201950435737472L);
    }

    @PublishedApi
    public static final long s(long j10) {
        return j10 & ((~j10) << 7) & (-9187201950435737472L);
    }

    @PublishedApi
    public static final long t(long j10, int i10) {
        long j11 = j10 ^ (((long) i10) * f6022k);
        return (~j11) & (j11 - f6022k) & (-9187201950435737472L);
    }

    @qd.l
    public static final <K, V> r2<K, V> u() {
        return new r2<>(0, 1, null);
    }

    @qd.l
    public static final <K, V> r2<K, V> v(@qd.l Pair<? extends K, ? extends V>... pairs) {
        Intrinsics.p(pairs, "pairs");
        r2<K, V> r2Var = new r2<>(pairs.length);
        r2Var.k0(pairs);
        return r2Var;
    }

    public static final long w(long j10) {
        return j10 & (j10 - 1);
    }

    public static final int x(int i10) {
        if (i10 == 0) {
            return 6;
        }
        return (i10 * 2) + 1;
    }

    public static final int y(int i10) {
        if (i10 > 0) {
            return (-1) >>> Integer.numberOfLeadingZeros(i10);
        }
        return 0;
    }

    @PublishedApi
    public static final long z(@qd.l long[] data, int i10) {
        Intrinsics.p(data, "data");
        return (data[i10 >> 3] >> ((i10 & 7) << 3)) & 255;
    }
}