package kotlin;

import kotlin.internal.InlineOnly;
import kotlin.internal.IntrinsicConstEvaluation;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.UIntRange;
import kotlin.ranges.URangesKt;

/* JADX INFO: compiled from: UByte.kt */
/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin(version = "1.5")
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u0005\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u0000 Z2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001[B\u0011\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0000H\u0097\n¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\nH\u0087\n¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\rH\u0087\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0010H\u0087\n¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b\u0013\u0010\tJ\u0018\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\nH\u0087\n¢\u0006\u0004\b\u0014\u0010\fJ\u0018\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\rH\u0087\n¢\u0006\u0004\b\u0015\u0010\u000fJ\u0018\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u0010H\u0087\n¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b\u0018\u0010\tJ\u0018\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\nH\u0087\n¢\u0006\u0004\b\u0019\u0010\fJ\u0018\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\rH\u0087\n¢\u0006\u0004\b\u001a\u0010\u000fJ\u0018\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u0010H\u0087\n¢\u0006\u0004\b\u001b\u0010\u0017J\u0018\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b\u001c\u0010\tJ\u0018\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\nH\u0087\n¢\u0006\u0004\b\u001d\u0010\fJ\u0018\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\rH\u0087\n¢\u0006\u0004\b\u001e\u0010\u000fJ\u0018\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u0010H\u0087\n¢\u0006\u0004\b\u001f\u0010\u0017J\u0018\u0010 \u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b \u0010\tJ\u0018\u0010!\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\nH\u0087\n¢\u0006\u0004\b!\u0010\fJ\u0018\u0010\"\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\rH\u0087\n¢\u0006\u0004\b\"\u0010\u000fJ\u0018\u0010#\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u0010H\u0087\n¢\u0006\u0004\b#\u0010\u0017J\u0018\u0010$\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b$\u0010\tJ\u0018\u0010%\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\nH\u0087\n¢\u0006\u0004\b%\u0010\fJ\u0018\u0010&\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\rH\u0087\n¢\u0006\u0004\b&\u0010\u000fJ\u0018\u0010'\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u0010H\u0087\n¢\u0006\u0004\b'\u0010\u0017J\u0018\u0010(\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\b(\u0010\tJ\u0018\u0010)\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\nH\u0087\b¢\u0006\u0004\b)\u0010\fJ\u0018\u0010*\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\rH\u0087\b¢\u0006\u0004\b*\u0010\u000fJ\u0018\u0010+\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u0010H\u0087\b¢\u0006\u0004\b+\u0010\u0017J\u0018\u0010,\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\b,\u0010-J\u0018\u0010.\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\nH\u0087\b¢\u0006\u0004\b.\u0010/J\u0018\u00100\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\rH\u0087\b¢\u0006\u0004\b0\u0010\u000fJ\u0018\u00101\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u0010H\u0087\b¢\u0006\u0004\b1\u0010\u0017J\u0010\u00102\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b2\u0010\u0005J\u0010\u00103\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b3\u0010\u0005J\u0018\u00105\u001a\u0002042\u0006\u0010\u0006\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b5\u00106J\u0018\u00107\u001a\u0002042\u0006\u0010\u0006\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b7\u00106J\u0018\u00108\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0087\f¢\u0006\u0004\b8\u0010-J\u0018\u00109\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0087\f¢\u0006\u0004\b9\u0010-J\u0018\u0010:\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0087\f¢\u0006\u0004\b:\u0010-J\u0010\u0010;\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\b;\u0010\u0005J\u0010\u0010<\u001a\u00020\u0002H\u0087\b¢\u0006\u0004\b<\u0010\u0005J\u0010\u0010>\u001a\u00020=H\u0087\b¢\u0006\u0004\b>\u0010?J\u0010\u0010@\u001a\u00020\u0007H\u0087\b¢\u0006\u0004\b@\u0010AJ\u0010\u0010C\u001a\u00020BH\u0087\b¢\u0006\u0004\bC\u0010DJ\u0010\u0010E\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\bE\u0010\u0005J\u0010\u0010F\u001a\u00020\nH\u0087\b¢\u0006\u0004\bF\u0010?J\u0010\u0010G\u001a\u00020\rH\u0087\b¢\u0006\u0004\bG\u0010AJ\u0010\u0010H\u001a\u00020\u0010H\u0087\b¢\u0006\u0004\bH\u0010DJ\u0010\u0010J\u001a\u00020IH\u0087\b¢\u0006\u0004\bJ\u0010KJ\u0010\u0010M\u001a\u00020LH\u0087\b¢\u0006\u0004\bM\u0010NJ\u000f\u0010P\u001a\u00020OH\u0016¢\u0006\u0004\bP\u0010QJ\u0010\u0010R\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\bR\u0010SJ\u001a\u0010V\u001a\u00020U2\b\u0010\u0006\u001a\u0004\u0018\u00010THÖ\u0003¢\u0006\u0004\bV\u0010WR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0081\u0004¢\u0006\f\n\u0004\b8\u0010,\u0012\u0004\bX\u0010Y\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\\"}, d2 = {"Lkotlin/UByte;", "", "", "data", "h", "(B)B", "other", "", "d", "(BB)I", "Lkotlin/UShort;", "g", "(BS)I", "Lkotlin/UInt;", "f", "(BI)I", "Lkotlin/ULong;", "e", "(BJ)I", "G", "J", "I", "H", "(BJ)J", "x", "A", "z", "y", "Q", "T", "S", "R", "j", "m", "l", "k", "M", "P", "O", "N", "p", "s", "r", "q", "B", "(BB)B", "E", "(BS)S", "D", "C", "v", "i", "Lkotlin/ranges/UIntRange;", "K", "(BB)Lkotlin/ranges/UIntRange;", "L", "a", "F", "i0", "w", "U", "", "Z", "(B)S", "X", "(B)I", "", "Y", "(B)J", "c0", "g0", "d0", "f0", "", "W", "(B)F", "", "V", "(B)D", "", "b0", "(B)Ljava/lang/String;", "hashCode", "()I", "", "", "equals", "(Ljava/lang/Object;)Z", "t", "()V", "b", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JvmInline
public final class UByte implements Comparable<UByte> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final Companion f107753b = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte f107754c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte f107755d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f107756e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f107757f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte f107758a;

    /* JADX INFO: compiled from: UByte.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0010\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0004\n\u0002\u0010\u0006R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lkotlin/UByte$Companion;", "", "<init>", "()V", "MIN_VALUE", "Lkotlin/UByte;", "B", "MAX_VALUE", "SIZE_BYTES", "", "SIZE_BITS", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @PublishedApi
    @IntrinsicConstEvaluation
    private /* synthetic */ UByte(byte b10) {
        this.f107758a = b10;
    }

    @InlineOnly
    private static final int A(byte b10, short s10) {
        int i10 = b10 & 255;
        UInt.h(i10);
        return i10 - (s10 & UShort.f107783d);
    }

    @InlineOnly
    private static final byte B(byte b10, byte b11) {
        int i10 = b10 & 255;
        UInt.h(i10);
        return (byte) Integer.remainderUnsigned(i10, b11 & 255);
    }

    @InlineOnly
    private static final long C(byte b10, long j10) {
        long j11 = ((long) b10) & 255;
        ULong.h(j11);
        return Long.remainderUnsigned(j11, j10);
    }

    @InlineOnly
    private static final int D(byte b10, int i10) {
        int i11 = b10 & 255;
        UInt.h(i11);
        return Integer.remainderUnsigned(i11, i10);
    }

    @InlineOnly
    private static final short E(byte b10, short s10) {
        int i10 = b10 & 255;
        UInt.h(i10);
        short sRemainderUnsigned = (short) Integer.remainderUnsigned(i10, s10 & UShort.f107783d);
        UShort.h(sRemainderUnsigned);
        return sRemainderUnsigned;
    }

    @InlineOnly
    private static final byte F(byte b10, byte b11) {
        return (byte) (b10 | b11);
    }

    @InlineOnly
    private static final int G(byte b10, byte b11) {
        int i10 = b10 & 255;
        UInt.h(i10);
        return i10 + (b11 & 255);
    }

    @InlineOnly
    private static final long H(byte b10, long j10) {
        long j11 = ((long) b10) & 255;
        ULong.h(j11);
        return j11 + j10;
    }

    @InlineOnly
    private static final int I(byte b10, int i10) {
        int i11 = b10 & 255;
        UInt.h(i11);
        return i11 + i10;
    }

    @InlineOnly
    private static final int J(byte b10, short s10) {
        int i10 = b10 & 255;
        UInt.h(i10);
        return i10 + (s10 & UShort.f107783d);
    }

    @InlineOnly
    private static final UIntRange K(byte b10, byte b11) {
        int i10 = b10 & 255;
        UInt.h(i10);
        return new UIntRange(i10, b11 & 255, null);
    }

    @SinceKotlin(version = "1.9")
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    @InlineOnly
    private static final UIntRange L(byte b10, byte b11) {
        int i10 = b10 & 255;
        UInt.h(i10);
        return URangesKt.V(i10, b11 & 255);
    }

    @InlineOnly
    private static final int M(byte b10, byte b11) {
        int i10 = b10 & 255;
        UInt.h(i10);
        return Integer.remainderUnsigned(i10, b11 & 255);
    }

    @InlineOnly
    private static final long N(byte b10, long j10) {
        long j11 = ((long) b10) & 255;
        ULong.h(j11);
        return Long.remainderUnsigned(j11, j10);
    }

    @InlineOnly
    private static final int O(byte b10, int i10) {
        int i11 = b10 & 255;
        UInt.h(i11);
        return Integer.remainderUnsigned(i11, i10);
    }

    @InlineOnly
    private static final int P(byte b10, short s10) {
        int i10 = b10 & 255;
        UInt.h(i10);
        return Integer.remainderUnsigned(i10, s10 & UShort.f107783d);
    }

    @InlineOnly
    private static final int Q(byte b10, byte b11) {
        int i10 = b10 & 255;
        UInt.h(i10);
        return i10 * (b11 & 255);
    }

    @InlineOnly
    private static final long R(byte b10, long j10) {
        long j11 = ((long) b10) & 255;
        ULong.h(j11);
        return j11 * j10;
    }

    @InlineOnly
    private static final int S(byte b10, int i10) {
        int i11 = b10 & 255;
        UInt.h(i11);
        return i11 * i10;
    }

    @InlineOnly
    private static final int T(byte b10, short s10) {
        int i10 = b10 & 255;
        UInt.h(i10);
        return i10 * (s10 & UShort.f107783d);
    }

    @InlineOnly
    private static final byte U(byte b10) {
        return b10;
    }

    @InlineOnly
    private static final double V(byte b10) {
        return UnsignedKt.h(b10 & 255);
    }

    @InlineOnly
    private static final float W(byte b10) {
        return (float) UnsignedKt.h(b10 & 255);
    }

    @InlineOnly
    private static final int X(byte b10) {
        return b10 & 255;
    }

    @InlineOnly
    private static final long Y(byte b10) {
        return ((long) b10) & 255;
    }

    @InlineOnly
    private static final short Z(byte b10) {
        return (short) (b10 & 255);
    }

    @InlineOnly
    private static final byte a(byte b10, byte b11) {
        return (byte) (b10 & b11);
    }

    public static final /* synthetic */ UByte b(byte b10) {
        return new UByte(b10);
    }

    @qd.l
    public static String b0(byte b10) {
        return String.valueOf(b10 & 255);
    }

    @InlineOnly
    private int c(byte b10) {
        return Intrinsics.t(this.f107758a & 255, b10 & 255);
    }

    @InlineOnly
    private static final byte c0(byte b10) {
        return b10;
    }

    @InlineOnly
    private static int d(byte b10, byte b11) {
        return Intrinsics.t(b10 & 255, b11 & 255);
    }

    @InlineOnly
    private static final int d0(byte b10) {
        int i10 = b10 & 255;
        UInt.h(i10);
        return i10;
    }

    @InlineOnly
    private static final int e(byte b10, long j10) {
        long j11 = ((long) b10) & 255;
        ULong.h(j11);
        return Long.compareUnsigned(j11, j10);
    }

    @InlineOnly
    private static final int f(byte b10, int i10) {
        int i11 = b10 & 255;
        UInt.h(i11);
        return Integer.compareUnsigned(i11, i10);
    }

    @InlineOnly
    private static final long f0(byte b10) {
        long j10 = ((long) b10) & 255;
        ULong.h(j10);
        return j10;
    }

    @InlineOnly
    private static final int g(byte b10, short s10) {
        return Intrinsics.t(b10 & 255, s10 & UShort.f107783d);
    }

    @InlineOnly
    private static final short g0(byte b10) {
        short s10 = (short) (b10 & 255);
        UShort.h(s10);
        return s10;
    }

    @PublishedApi
    @IntrinsicConstEvaluation
    public static byte h(byte b10) {
        return b10;
    }

    @InlineOnly
    private static final byte i(byte b10) {
        return (byte) (b10 - 1);
    }

    @InlineOnly
    private static final byte i0(byte b10, byte b11) {
        return (byte) (b10 ^ b11);
    }

    @InlineOnly
    private static final int j(byte b10, byte b11) {
        int i10 = b10 & 255;
        UInt.h(i10);
        return Integer.divideUnsigned(i10, b11 & 255);
    }

    @InlineOnly
    private static final long k(byte b10, long j10) {
        long j11 = ((long) b10) & 255;
        ULong.h(j11);
        return Long.divideUnsigned(j11, j10);
    }

    @InlineOnly
    private static final int l(byte b10, int i10) {
        int i11 = b10 & 255;
        UInt.h(i11);
        return Integer.divideUnsigned(i11, i10);
    }

    @InlineOnly
    private static final int m(byte b10, short s10) {
        int i10 = b10 & 255;
        UInt.h(i10);
        return Integer.divideUnsigned(i10, s10 & UShort.f107783d);
    }

    public static boolean n(byte b10, Object obj) {
        return (obj instanceof UByte) && b10 == ((UByte) obj).f107758a;
    }

    public static final boolean o(byte b10, byte b11) {
        return b10 == b11;
    }

    @InlineOnly
    private static final int p(byte b10, byte b11) {
        int i10 = b10 & 255;
        UInt.h(i10);
        return Integer.divideUnsigned(i10, b11 & 255);
    }

    @InlineOnly
    private static final long q(byte b10, long j10) {
        long j11 = ((long) b10) & 255;
        ULong.h(j11);
        return Long.divideUnsigned(j11, j10);
    }

    @InlineOnly
    private static final int r(byte b10, int i10) {
        int i11 = b10 & 255;
        UInt.h(i11);
        return Integer.divideUnsigned(i11, i10);
    }

    @InlineOnly
    private static final int s(byte b10, short s10) {
        int i10 = b10 & 255;
        UInt.h(i10);
        return Integer.divideUnsigned(i10, s10 & UShort.f107783d);
    }

    @PublishedApi
    public static /* synthetic */ void t() {
    }

    public static int u(byte b10) {
        return Byte.hashCode(b10);
    }

    @InlineOnly
    private static final byte v(byte b10) {
        return (byte) (b10 + 1);
    }

    @InlineOnly
    private static final byte w(byte b10) {
        return (byte) (~b10);
    }

    @InlineOnly
    private static final int x(byte b10, byte b11) {
        int i10 = b10 & 255;
        UInt.h(i10);
        return i10 - (b11 & 255);
    }

    @InlineOnly
    private static final long y(byte b10, long j10) {
        long j11 = ((long) b10) & 255;
        ULong.h(j11);
        return j11 - j10;
    }

    @InlineOnly
    private static final int z(byte b10, int i10) {
        int i11 = b10 & 255;
        UInt.h(i11);
        return i11 - i10;
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(UByte uByte) {
        return Intrinsics.t(this.f107758a & 255, uByte.f107758a & 255);
    }

    public boolean equals(Object obj) {
        return n(this.f107758a, obj);
    }

    public final /* synthetic */ byte h0() {
        return this.f107758a;
    }

    public int hashCode() {
        return Byte.hashCode(this.f107758a);
    }

    @qd.l
    public String toString() {
        return b0(this.f107758a);
    }
}