package kotlin;

import kotlin.internal.InlineOnly;
import kotlin.internal.IntrinsicConstEvaluation;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.UIntRange;
import kotlin.ranges.URangesKt;

/* JADX INFO: compiled from: UShort.kt */
/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin(version = "1.5")
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0005\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u0000 Z2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001[B\u0011\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\n¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0000H\u0097\n¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\rH\u0087\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0010H\u0087\n¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\n¢\u0006\u0004\b\u0013\u0010\nJ\u0018\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b\u0014\u0010\fJ\u0018\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\rH\u0087\n¢\u0006\u0004\b\u0015\u0010\u000fJ\u0018\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0010H\u0087\n¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\n¢\u0006\u0004\b\u0018\u0010\nJ\u0018\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b\u0019\u0010\fJ\u0018\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\rH\u0087\n¢\u0006\u0004\b\u001a\u0010\u000fJ\u0018\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0010H\u0087\n¢\u0006\u0004\b\u001b\u0010\u0017J\u0018\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\n¢\u0006\u0004\b\u001c\u0010\nJ\u0018\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b\u001d\u0010\fJ\u0018\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\rH\u0087\n¢\u0006\u0004\b\u001e\u0010\u000fJ\u0018\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0010H\u0087\n¢\u0006\u0004\b\u001f\u0010\u0017J\u0018\u0010 \u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\n¢\u0006\u0004\b \u0010\nJ\u0018\u0010!\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b!\u0010\fJ\u0018\u0010\"\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\rH\u0087\n¢\u0006\u0004\b\"\u0010\u000fJ\u0018\u0010#\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0010H\u0087\n¢\u0006\u0004\b#\u0010\u0017J\u0018\u0010$\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\n¢\u0006\u0004\b$\u0010\nJ\u0018\u0010%\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b%\u0010\fJ\u0018\u0010&\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\rH\u0087\n¢\u0006\u0004\b&\u0010\u000fJ\u0018\u0010'\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0010H\u0087\n¢\u0006\u0004\b'\u0010\u0017J\u0018\u0010(\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\b¢\u0006\u0004\b(\u0010\nJ\u0018\u0010)\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\b)\u0010\fJ\u0018\u0010*\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\rH\u0087\b¢\u0006\u0004\b*\u0010\u000fJ\u0018\u0010+\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0010H\u0087\b¢\u0006\u0004\b+\u0010\u0017J\u0018\u0010,\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\b¢\u0006\u0004\b,\u0010-J\u0018\u0010.\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\b.\u0010/J\u0018\u00100\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\rH\u0087\b¢\u0006\u0004\b0\u0010\u000fJ\u0018\u00101\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0010H\u0087\b¢\u0006\u0004\b1\u0010\u0017J\u0010\u00102\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b2\u0010\u0005J\u0010\u00103\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b3\u0010\u0005J\u0018\u00105\u001a\u0002042\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b5\u00106J\u0018\u00107\u001a\u0002042\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b7\u00106J\u0018\u00108\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\f¢\u0006\u0004\b8\u0010/J\u0018\u00109\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\f¢\u0006\u0004\b9\u0010/J\u0018\u0010:\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\f¢\u0006\u0004\b:\u0010/J\u0010\u0010;\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\b;\u0010\u0005J\u0010\u0010=\u001a\u00020<H\u0087\b¢\u0006\u0004\b=\u0010>J\u0010\u0010?\u001a\u00020\u0002H\u0087\b¢\u0006\u0004\b?\u0010\u0005J\u0010\u0010@\u001a\u00020\bH\u0087\b¢\u0006\u0004\b@\u0010AJ\u0010\u0010C\u001a\u00020BH\u0087\b¢\u0006\u0004\bC\u0010DJ\u0010\u0010E\u001a\u00020\u0006H\u0087\b¢\u0006\u0004\bE\u0010>J\u0010\u0010F\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\bF\u0010\u0005J\u0010\u0010G\u001a\u00020\rH\u0087\b¢\u0006\u0004\bG\u0010AJ\u0010\u0010H\u001a\u00020\u0010H\u0087\b¢\u0006\u0004\bH\u0010DJ\u0010\u0010J\u001a\u00020IH\u0087\b¢\u0006\u0004\bJ\u0010KJ\u0010\u0010M\u001a\u00020LH\u0087\b¢\u0006\u0004\bM\u0010NJ\u000f\u0010P\u001a\u00020OH\u0016¢\u0006\u0004\bP\u0010QJ\u0010\u0010R\u001a\u00020\bHÖ\u0001¢\u0006\u0004\bR\u0010SJ\u001a\u0010V\u001a\u00020U2\b\u0010\u0007\u001a\u0004\u0018\u00010THÖ\u0003¢\u0006\u0004\bV\u0010WR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0081\u0004¢\u0006\f\n\u0004\b8\u0010\u001e\u0012\u0004\bX\u0010Y\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\\"}, d2 = {"Lkotlin/UShort;", "", "", "data", "h", "(S)S", "Lkotlin/UByte;", "other", "", "c", "(SB)I", "g", "(SS)I", "Lkotlin/UInt;", "e", "(SI)I", "Lkotlin/ULong;", "d", "(SJ)I", "G", "J", "I", "H", "(SJ)J", "x", "A", "z", "y", "Q", "T", "S", "R", "j", "m", "l", "k", "M", "P", "O", "N", "p", "s", "r", "q", "B", "(SB)B", "E", "(SS)S", "D", "C", "v", "i", "Lkotlin/ranges/UIntRange;", "K", "(SS)Lkotlin/ranges/UIntRange;", "L", "a", "F", "i0", "w", "", "U", "(S)B", "Z", "X", "(S)I", "", "Y", "(S)J", "c0", "g0", "d0", "f0", "", "W", "(S)F", "", "V", "(S)D", "", "b0", "(S)Ljava/lang/String;", "hashCode", "()I", "", "", "equals", "(Ljava/lang/Object;)Z", "t", "()V", "b", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JvmInline
public final class UShort implements Comparable<UShort> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final Companion f107781b = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final short f107782c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final short f107783d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f107784e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f107785f = 16;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final short f107786a;

    /* JADX INFO: compiled from: UShort.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0010\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0004\n\u0002\u0010\u0006R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lkotlin/UShort$Companion;", "", "<init>", "()V", "MIN_VALUE", "Lkotlin/UShort;", "S", "MAX_VALUE", "SIZE_BYTES", "", "SIZE_BITS", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @PublishedApi
    @IntrinsicConstEvaluation
    private /* synthetic */ UShort(short s10) {
        this.f107786a = s10;
    }

    @InlineOnly
    private static final int A(short s10, short s11) {
        int i10 = s10 & f107783d;
        UInt.h(i10);
        return i10 - (s11 & f107783d);
    }

    @InlineOnly
    private static final byte B(short s10, byte b10) {
        int i10 = s10 & f107783d;
        UInt.h(i10);
        byte bRemainderUnsigned = (byte) Integer.remainderUnsigned(i10, b10 & 255);
        UByte.h(bRemainderUnsigned);
        return bRemainderUnsigned;
    }

    @InlineOnly
    private static final long C(short s10, long j10) {
        long j11 = ((long) s10) & okhttp3.internal.ws.g.f115525t;
        ULong.h(j11);
        return Long.remainderUnsigned(j11, j10);
    }

    @InlineOnly
    private static final int D(short s10, int i10) {
        int i11 = s10 & f107783d;
        UInt.h(i11);
        return Integer.remainderUnsigned(i11, i10);
    }

    @InlineOnly
    private static final short E(short s10, short s11) {
        int i10 = s10 & f107783d;
        UInt.h(i10);
        return (short) Integer.remainderUnsigned(i10, s11 & f107783d);
    }

    @InlineOnly
    private static final short F(short s10, short s11) {
        return (short) (s10 | s11);
    }

    @InlineOnly
    private static final int G(short s10, byte b10) {
        int i10 = s10 & f107783d;
        UInt.h(i10);
        return i10 + (b10 & 255);
    }

    @InlineOnly
    private static final long H(short s10, long j10) {
        long j11 = ((long) s10) & okhttp3.internal.ws.g.f115525t;
        ULong.h(j11);
        return j11 + j10;
    }

    @InlineOnly
    private static final int I(short s10, int i10) {
        int i11 = s10 & 65535;
        UInt.h(i11);
        return i11 + i10;
    }

    @InlineOnly
    private static final int J(short s10, short s11) {
        int i10 = s10 & f107783d;
        UInt.h(i10);
        return i10 + (s11 & f107783d);
    }

    @InlineOnly
    private static final UIntRange K(short s10, short s11) {
        int i10 = s10 & f107783d;
        UInt.h(i10);
        return new UIntRange(i10, s11 & f107783d, null);
    }

    @SinceKotlin(version = "1.9")
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    @InlineOnly
    private static final UIntRange L(short s10, short s11) {
        int i10 = s10 & f107783d;
        UInt.h(i10);
        return URangesKt.V(i10, s11 & f107783d);
    }

    @InlineOnly
    private static final int M(short s10, byte b10) {
        int i10 = s10 & f107783d;
        UInt.h(i10);
        return Integer.remainderUnsigned(i10, b10 & 255);
    }

    @InlineOnly
    private static final long N(short s10, long j10) {
        long j11 = ((long) s10) & okhttp3.internal.ws.g.f115525t;
        ULong.h(j11);
        return Long.remainderUnsigned(j11, j10);
    }

    @InlineOnly
    private static final int O(short s10, int i10) {
        int i11 = s10 & f107783d;
        UInt.h(i11);
        return Integer.remainderUnsigned(i11, i10);
    }

    @InlineOnly
    private static final int P(short s10, short s11) {
        int i10 = s10 & f107783d;
        UInt.h(i10);
        return Integer.remainderUnsigned(i10, s11 & f107783d);
    }

    @InlineOnly
    private static final int Q(short s10, byte b10) {
        int i10 = s10 & f107783d;
        UInt.h(i10);
        return i10 * (b10 & 255);
    }

    @InlineOnly
    private static final long R(short s10, long j10) {
        long j11 = ((long) s10) & okhttp3.internal.ws.g.f115525t;
        ULong.h(j11);
        return j11 * j10;
    }

    @InlineOnly
    private static final int S(short s10, int i10) {
        int i11 = s10 & 65535;
        UInt.h(i11);
        return i11 * i10;
    }

    @InlineOnly
    private static final int T(short s10, short s11) {
        int i10 = s10 & f107783d;
        UInt.h(i10);
        return i10 * (s11 & f107783d);
    }

    @InlineOnly
    private static final byte U(short s10) {
        return (byte) s10;
    }

    @InlineOnly
    private static final double V(short s10) {
        return UnsignedKt.h(s10 & f107783d);
    }

    @InlineOnly
    private static final float W(short s10) {
        return (float) UnsignedKt.h(s10 & f107783d);
    }

    @InlineOnly
    private static final int X(short s10) {
        return s10 & f107783d;
    }

    @InlineOnly
    private static final long Y(short s10) {
        return ((long) s10) & okhttp3.internal.ws.g.f115525t;
    }

    @InlineOnly
    private static final short Z(short s10) {
        return s10;
    }

    @InlineOnly
    private static final short a(short s10, short s11) {
        return (short) (s10 & s11);
    }

    public static final /* synthetic */ UShort b(short s10) {
        return new UShort(s10);
    }

    @qd.l
    public static String b0(short s10) {
        return String.valueOf(s10 & f107783d);
    }

    @InlineOnly
    private static final int c(short s10, byte b10) {
        return Intrinsics.t(s10 & f107783d, b10 & 255);
    }

    @InlineOnly
    private static final byte c0(short s10) {
        byte b10 = (byte) s10;
        UByte.h(b10);
        return b10;
    }

    @InlineOnly
    private static final int d(short s10, long j10) {
        long j11 = ((long) s10) & okhttp3.internal.ws.g.f115525t;
        ULong.h(j11);
        return Long.compareUnsigned(j11, j10);
    }

    @InlineOnly
    private static final int d0(short s10) {
        int i10 = s10 & f107783d;
        UInt.h(i10);
        return i10;
    }

    @InlineOnly
    private static final int e(short s10, int i10) {
        int i11 = s10 & f107783d;
        UInt.h(i11);
        return Integer.compareUnsigned(i11, i10);
    }

    @InlineOnly
    private int f(short s10) {
        return Intrinsics.t(this.f107786a & f107783d, s10 & f107783d);
    }

    @InlineOnly
    private static final long f0(short s10) {
        long j10 = ((long) s10) & okhttp3.internal.ws.g.f115525t;
        ULong.h(j10);
        return j10;
    }

    @InlineOnly
    private static int g(short s10, short s11) {
        return Intrinsics.t(s10 & f107783d, s11 & f107783d);
    }

    @InlineOnly
    private static final short g0(short s10) {
        return s10;
    }

    @PublishedApi
    @IntrinsicConstEvaluation
    public static short h(short s10) {
        return s10;
    }

    @InlineOnly
    private static final short i(short s10) {
        return (short) (s10 - 1);
    }

    @InlineOnly
    private static final short i0(short s10, short s11) {
        return (short) (s10 ^ s11);
    }

    @InlineOnly
    private static final int j(short s10, byte b10) {
        int i10 = s10 & f107783d;
        UInt.h(i10);
        return Integer.divideUnsigned(i10, b10 & 255);
    }

    @InlineOnly
    private static final long k(short s10, long j10) {
        long j11 = ((long) s10) & okhttp3.internal.ws.g.f115525t;
        ULong.h(j11);
        return Long.divideUnsigned(j11, j10);
    }

    @InlineOnly
    private static final int l(short s10, int i10) {
        int i11 = s10 & f107783d;
        UInt.h(i11);
        return Integer.divideUnsigned(i11, i10);
    }

    @InlineOnly
    private static final int m(short s10, short s11) {
        int i10 = s10 & f107783d;
        UInt.h(i10);
        return Integer.divideUnsigned(i10, s11 & f107783d);
    }

    public static boolean n(short s10, Object obj) {
        return (obj instanceof UShort) && s10 == ((UShort) obj).f107786a;
    }

    public static final boolean o(short s10, short s11) {
        return s10 == s11;
    }

    @InlineOnly
    private static final int p(short s10, byte b10) {
        int i10 = s10 & f107783d;
        UInt.h(i10);
        return Integer.divideUnsigned(i10, b10 & 255);
    }

    @InlineOnly
    private static final long q(short s10, long j10) {
        long j11 = ((long) s10) & okhttp3.internal.ws.g.f115525t;
        ULong.h(j11);
        return Long.divideUnsigned(j11, j10);
    }

    @InlineOnly
    private static final int r(short s10, int i10) {
        int i11 = s10 & f107783d;
        UInt.h(i11);
        return Integer.divideUnsigned(i11, i10);
    }

    @InlineOnly
    private static final int s(short s10, short s11) {
        int i10 = s10 & f107783d;
        UInt.h(i10);
        return Integer.divideUnsigned(i10, s11 & f107783d);
    }

    @PublishedApi
    public static /* synthetic */ void t() {
    }

    public static int u(short s10) {
        return Short.hashCode(s10);
    }

    @InlineOnly
    private static final short v(short s10) {
        return (short) (s10 + 1);
    }

    @InlineOnly
    private static final short w(short s10) {
        return (short) (~s10);
    }

    @InlineOnly
    private static final int x(short s10, byte b10) {
        int i10 = s10 & f107783d;
        UInt.h(i10);
        return i10 - (b10 & 255);
    }

    @InlineOnly
    private static final long y(short s10, long j10) {
        long j11 = ((long) s10) & okhttp3.internal.ws.g.f115525t;
        ULong.h(j11);
        return j11 - j10;
    }

    @InlineOnly
    private static final int z(short s10, int i10) {
        int i11 = s10 & 65535;
        UInt.h(i11);
        return i11 - i10;
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(UShort uShort) {
        return Intrinsics.t(this.f107786a & f107783d, uShort.f107786a & f107783d);
    }

    public boolean equals(Object obj) {
        return n(this.f107786a, obj);
    }

    public final /* synthetic */ short h0() {
        return this.f107786a;
    }

    public int hashCode() {
        return Short.hashCode(this.f107786a);
    }

    @qd.l
    public String toString() {
        return b0(this.f107786a);
    }
}