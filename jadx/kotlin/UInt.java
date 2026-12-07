package kotlin;

import kotlin.internal.InlineOnly;
import kotlin.internal.IntrinsicConstEvaluation;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.UIntRange;
import kotlin.ranges.URangesKt;

/* JADX INFO: compiled from: UInt.kt */
/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin(version = "1.5")
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u0000 ]2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001^B\u0011\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\n¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\nH\u0087\n¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0000H\u0097\n¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u000fH\u0087\n¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\n¢\u0006\u0004\b\u0012\u0010\tJ\u0018\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\nH\u0087\n¢\u0006\u0004\b\u0013\u0010\fJ\u0018\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b\u0014\u0010\u000eJ\u0018\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u000fH\u0087\n¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\n¢\u0006\u0004\b\u0017\u0010\tJ\u0018\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\nH\u0087\n¢\u0006\u0004\b\u0018\u0010\fJ\u0018\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b\u0019\u0010\u000eJ\u0018\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u000fH\u0087\n¢\u0006\u0004\b\u001a\u0010\u0016J\u0018\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\n¢\u0006\u0004\b\u001b\u0010\tJ\u0018\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\nH\u0087\n¢\u0006\u0004\b\u001c\u0010\fJ\u0018\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b\u001d\u0010\u000eJ\u0018\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u000fH\u0087\n¢\u0006\u0004\b\u001e\u0010\u0016J\u0018\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\n¢\u0006\u0004\b\u001f\u0010\tJ\u0018\u0010 \u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\nH\u0087\n¢\u0006\u0004\b \u0010\fJ\u0018\u0010!\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b!\u0010\u000eJ\u0018\u0010\"\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u000fH\u0087\n¢\u0006\u0004\b\"\u0010\u0016J\u0018\u0010#\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\n¢\u0006\u0004\b#\u0010\tJ\u0018\u0010$\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\nH\u0087\n¢\u0006\u0004\b$\u0010\fJ\u0018\u0010%\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b%\u0010\u000eJ\u0018\u0010&\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u000fH\u0087\n¢\u0006\u0004\b&\u0010\u0016J\u0018\u0010'\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\b¢\u0006\u0004\b'\u0010\tJ\u0018\u0010(\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\nH\u0087\b¢\u0006\u0004\b(\u0010\fJ\u0018\u0010)\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\b)\u0010\u000eJ\u0018\u0010*\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u000fH\u0087\b¢\u0006\u0004\b*\u0010\u0016J\u0018\u0010+\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\b¢\u0006\u0004\b+\u0010,J\u0018\u0010-\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\nH\u0087\b¢\u0006\u0004\b-\u0010.J\u0018\u0010/\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\b/\u0010\u000eJ\u0018\u00100\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u000fH\u0087\b¢\u0006\u0004\b0\u0010\u0016J\u0010\u00101\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b1\u0010\u0005J\u0010\u00102\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b2\u0010\u0005J\u0018\u00104\u001a\u0002032\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b4\u00105J\u0018\u00106\u001a\u0002032\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b6\u00105J\u0018\u00108\u001a\u00020\u00002\u0006\u00107\u001a\u00020\u0002H\u0087\f¢\u0006\u0004\b8\u0010\u000eJ\u0018\u00109\u001a\u00020\u00002\u0006\u00107\u001a\u00020\u0002H\u0087\f¢\u0006\u0004\b9\u0010\u000eJ\u0018\u0010:\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\f¢\u0006\u0004\b:\u0010\u000eJ\u0018\u0010;\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\f¢\u0006\u0004\b;\u0010\u000eJ\u0018\u0010<\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\f¢\u0006\u0004\b<\u0010\u000eJ\u0010\u0010=\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\b=\u0010\u0005J\u0010\u0010?\u001a\u00020>H\u0087\b¢\u0006\u0004\b?\u0010@J\u0010\u0010B\u001a\u00020AH\u0087\b¢\u0006\u0004\bB\u0010CJ\u0010\u0010D\u001a\u00020\u0002H\u0087\b¢\u0006\u0004\bD\u0010\u0005J\u0010\u0010F\u001a\u00020EH\u0087\b¢\u0006\u0004\bF\u0010GJ\u0010\u0010H\u001a\u00020\u0006H\u0087\b¢\u0006\u0004\bH\u0010@J\u0010\u0010I\u001a\u00020\nH\u0087\b¢\u0006\u0004\bI\u0010CJ\u0010\u0010J\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\bJ\u0010\u0005J\u0010\u0010K\u001a\u00020\u000fH\u0087\b¢\u0006\u0004\bK\u0010GJ\u0010\u0010M\u001a\u00020LH\u0087\b¢\u0006\u0004\bM\u0010NJ\u0010\u0010P\u001a\u00020OH\u0087\b¢\u0006\u0004\bP\u0010QJ\u000f\u0010S\u001a\u00020RH\u0016¢\u0006\u0004\bS\u0010TJ\u0010\u0010U\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bU\u0010VJ\u001a\u0010Y\u001a\u00020X2\b\u0010\u0007\u001a\u0004\u0018\u00010WHÖ\u0003¢\u0006\u0004\bY\u0010ZR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0081\u0004¢\u0006\f\n\u0004\b:\u0010\u0014\u0012\u0004\b[\u0010\\\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006_"}, d2 = {"Lkotlin/UInt;", "", "", "data", "h", "(I)I", "Lkotlin/UByte;", "other", "c", "(IB)I", "Lkotlin/UShort;", "g", "(IS)I", "f", "(II)I", "Lkotlin/ULong;", "d", "(IJ)I", "G", "J", "I", "H", "(IJ)J", "x", "A", "z", "y", "S", "V", "U", "T", "j", "m", "l", "k", "M", "P", "O", "N", "p", "s", "r", "q", "B", "(IB)B", "E", "(IS)S", "D", "C", "v", "i", "Lkotlin/ranges/UIntRange;", "K", "(II)Lkotlin/ranges/UIntRange;", "L", "bitCount", "Q", "R", "a", "F", "k0", "w", "", "W", "(I)B", "", "c0", "(I)S", "Z", "", "b0", "(I)J", "f0", "i0", "g0", "h0", "", "Y", "(I)F", "", "X", "(I)D", "", "d0", "(I)Ljava/lang/String;", "hashCode", "()I", "", "", "equals", "(Ljava/lang/Object;)Z", "t", "()V", "b", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JvmInline
public final class UInt implements Comparable<UInt> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final Companion f107762b = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f107763c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f107764d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f107765e = 4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f107766f = 32;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f107767a;

    /* JADX INFO: compiled from: UInt.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0010\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0004\n\u0002\u0010\u0006R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lkotlin/UInt$Companion;", "", "<init>", "()V", "MIN_VALUE", "Lkotlin/UInt;", "I", "MAX_VALUE", "SIZE_BYTES", "", "SIZE_BITS", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @PublishedApi
    @IntrinsicConstEvaluation
    private /* synthetic */ UInt(int i10) {
        this.f107767a = i10;
    }

    @InlineOnly
    private static final int A(int i10, short s10) {
        return i10 - (s10 & UShort.f107783d);
    }

    @InlineOnly
    private static final byte B(int i10, byte b10) {
        byte bRemainderUnsigned = (byte) Integer.remainderUnsigned(i10, b10 & 255);
        UByte.h(bRemainderUnsigned);
        return bRemainderUnsigned;
    }

    @InlineOnly
    private static final long C(int i10, long j10) {
        long j11 = ((long) i10) & 4294967295L;
        ULong.h(j11);
        return Long.remainderUnsigned(j11, j10);
    }

    @InlineOnly
    private static final int D(int i10, int i11) {
        return Integer.remainderUnsigned(i10, i11);
    }

    @InlineOnly
    private static final short E(int i10, short s10) {
        short sRemainderUnsigned = (short) Integer.remainderUnsigned(i10, s10 & UShort.f107783d);
        UShort.h(sRemainderUnsigned);
        return sRemainderUnsigned;
    }

    @InlineOnly
    private static final int F(int i10, int i11) {
        return i10 | i11;
    }

    @InlineOnly
    private static final int G(int i10, byte b10) {
        return i10 + (b10 & 255);
    }

    @InlineOnly
    private static final long H(int i10, long j10) {
        long j11 = ((long) i10) & 4294967295L;
        ULong.h(j11);
        return j11 + j10;
    }

    @InlineOnly
    private static final int I(int i10, int i11) {
        return i10 + i11;
    }

    @InlineOnly
    private static final int J(int i10, short s10) {
        return i10 + (s10 & UShort.f107783d);
    }

    @InlineOnly
    private static final UIntRange K(int i10, int i11) {
        return new UIntRange(i10, i11, null);
    }

    @SinceKotlin(version = "1.9")
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    @InlineOnly
    private static final UIntRange L(int i10, int i11) {
        return URangesKt.V(i10, i11);
    }

    @InlineOnly
    private static final int M(int i10, byte b10) {
        return Integer.remainderUnsigned(i10, b10 & 255);
    }

    @InlineOnly
    private static final long N(int i10, long j10) {
        long j11 = ((long) i10) & 4294967295L;
        ULong.h(j11);
        return Long.remainderUnsigned(j11, j10);
    }

    @InlineOnly
    private static final int O(int i10, int i11) {
        return UnsignedKt.g(i10, i11);
    }

    @InlineOnly
    private static final int P(int i10, short s10) {
        return Integer.remainderUnsigned(i10, s10 & UShort.f107783d);
    }

    @InlineOnly
    private static final int Q(int i10, int i11) {
        return i10 << i11;
    }

    @InlineOnly
    private static final int R(int i10, int i11) {
        return i10 >>> i11;
    }

    @InlineOnly
    private static final int S(int i10, byte b10) {
        return i10 * (b10 & 255);
    }

    @InlineOnly
    private static final long T(int i10, long j10) {
        long j11 = ((long) i10) & 4294967295L;
        ULong.h(j11);
        return j11 * j10;
    }

    @InlineOnly
    private static final int U(int i10, int i11) {
        return i10 * i11;
    }

    @InlineOnly
    private static final int V(int i10, short s10) {
        return i10 * (s10 & UShort.f107783d);
    }

    @InlineOnly
    private static final byte W(int i10) {
        return (byte) i10;
    }

    @InlineOnly
    private static final double X(int i10) {
        return UnsignedKt.h(i10);
    }

    @InlineOnly
    private static final float Y(int i10) {
        return (float) UnsignedKt.h(i10);
    }

    @InlineOnly
    private static final int Z(int i10) {
        return i10;
    }

    @InlineOnly
    private static final int a(int i10, int i11) {
        return i10 & i11;
    }

    public static final /* synthetic */ UInt b(int i10) {
        return new UInt(i10);
    }

    @InlineOnly
    private static final long b0(int i10) {
        return ((long) i10) & 4294967295L;
    }

    @InlineOnly
    private static final int c(int i10, byte b10) {
        return Integer.compareUnsigned(i10, b10 & 255);
    }

    @InlineOnly
    private static final short c0(int i10) {
        return (short) i10;
    }

    @InlineOnly
    private static final int d(int i10, long j10) {
        long j11 = ((long) i10) & 4294967295L;
        ULong.h(j11);
        return Long.compareUnsigned(j11, j10);
    }

    @qd.l
    public static String d0(int i10) {
        return String.valueOf(((long) i10) & 4294967295L);
    }

    @InlineOnly
    private int e(int i10) {
        return UnsignedKt.e(this.f107767a, i10);
    }

    @InlineOnly
    private static int f(int i10, int i11) {
        return UnsignedKt.e(i10, i11);
    }

    @InlineOnly
    private static final byte f0(int i10) {
        byte b10 = (byte) i10;
        UByte.h(b10);
        return b10;
    }

    @InlineOnly
    private static final int g(int i10, short s10) {
        return Integer.compareUnsigned(i10, s10 & UShort.f107783d);
    }

    @InlineOnly
    private static final int g0(int i10) {
        return i10;
    }

    @PublishedApi
    @IntrinsicConstEvaluation
    public static int h(int i10) {
        return i10;
    }

    @InlineOnly
    private static final long h0(int i10) {
        long j10 = ((long) i10) & 4294967295L;
        ULong.h(j10);
        return j10;
    }

    @InlineOnly
    private static final int i(int i10) {
        return i10 - 1;
    }

    @InlineOnly
    private static final short i0(int i10) {
        short s10 = (short) i10;
        UShort.h(s10);
        return s10;
    }

    @InlineOnly
    private static final int j(int i10, byte b10) {
        return Integer.divideUnsigned(i10, b10 & 255);
    }

    @InlineOnly
    private static final long k(int i10, long j10) {
        long j11 = ((long) i10) & 4294967295L;
        ULong.h(j11);
        return Long.divideUnsigned(j11, j10);
    }

    @InlineOnly
    private static final int k0(int i10, int i11) {
        return i10 ^ i11;
    }

    @InlineOnly
    private static final int l(int i10, int i11) {
        return UnsignedKt.f(i10, i11);
    }

    @InlineOnly
    private static final int m(int i10, short s10) {
        return Integer.divideUnsigned(i10, s10 & UShort.f107783d);
    }

    public static boolean n(int i10, Object obj) {
        return (obj instanceof UInt) && i10 == ((UInt) obj).f107767a;
    }

    public static final boolean o(int i10, int i11) {
        return i10 == i11;
    }

    @InlineOnly
    private static final int p(int i10, byte b10) {
        return Integer.divideUnsigned(i10, b10 & 255);
    }

    @InlineOnly
    private static final long q(int i10, long j10) {
        long j11 = ((long) i10) & 4294967295L;
        ULong.h(j11);
        return Long.divideUnsigned(j11, j10);
    }

    @InlineOnly
    private static final int r(int i10, int i11) {
        return Integer.divideUnsigned(i10, i11);
    }

    @InlineOnly
    private static final int s(int i10, short s10) {
        return Integer.divideUnsigned(i10, s10 & UShort.f107783d);
    }

    @PublishedApi
    public static /* synthetic */ void t() {
    }

    public static int u(int i10) {
        return Integer.hashCode(i10);
    }

    @InlineOnly
    private static final int v(int i10) {
        return i10 + 1;
    }

    @InlineOnly
    private static final int w(int i10) {
        return ~i10;
    }

    @InlineOnly
    private static final int x(int i10, byte b10) {
        return i10 - (b10 & 255);
    }

    @InlineOnly
    private static final long y(int i10, long j10) {
        long j11 = ((long) i10) & 4294967295L;
        ULong.h(j11);
        return j11 - j10;
    }

    @InlineOnly
    private static final int z(int i10, int i11) {
        return i10 - i11;
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(UInt uInt) {
        return UnsignedKt.e(this.f107767a, uInt.f107767a);
    }

    public boolean equals(Object obj) {
        return n(this.f107767a, obj);
    }

    public int hashCode() {
        return Integer.hashCode(this.f107767a);
    }

    public final /* synthetic */ int j0() {
        return this.f107767a;
    }

    @qd.l
    public String toString() {
        return d0(this.f107767a);
    }
}