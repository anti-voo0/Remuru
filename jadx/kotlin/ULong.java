package kotlin;

import kotlin.internal.InlineOnly;
import kotlin.internal.IntrinsicConstEvaluation;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.ULongRange;
import kotlin.ranges.URangesKt;

/* JADX INFO: compiled from: ULong.kt */
/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin(version = "1.5")
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u0000 `2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001aB\u0011\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\n¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0087\n¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000eH\u0087\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0000H\u0097\n¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\n¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u000bH\u0087\n¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u000eH\u0087\n¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\n¢\u0006\u0004\b\u001b\u0010\u0014J\u0018\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u000bH\u0087\n¢\u0006\u0004\b\u001c\u0010\u0016J\u0018\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u000eH\u0087\n¢\u0006\u0004\b\u001d\u0010\u0018J\u0018\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b\u001e\u0010\u001aJ\u0018\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\n¢\u0006\u0004\b\u001f\u0010\u0014J\u0018\u0010 \u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u000bH\u0087\n¢\u0006\u0004\b \u0010\u0016J\u0018\u0010!\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u000eH\u0087\n¢\u0006\u0004\b!\u0010\u0018J\u0018\u0010\"\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b\"\u0010\u001aJ\u0018\u0010#\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\n¢\u0006\u0004\b#\u0010\u0014J\u0018\u0010$\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u000bH\u0087\n¢\u0006\u0004\b$\u0010\u0016J\u0018\u0010%\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u000eH\u0087\n¢\u0006\u0004\b%\u0010\u0018J\u0018\u0010&\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b&\u0010\u001aJ\u0018\u0010'\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\n¢\u0006\u0004\b'\u0010\u0014J\u0018\u0010(\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u000bH\u0087\n¢\u0006\u0004\b(\u0010\u0016J\u0018\u0010)\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u000eH\u0087\n¢\u0006\u0004\b)\u0010\u0018J\u0018\u0010*\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b*\u0010\u001aJ\u0018\u0010+\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\b¢\u0006\u0004\b+\u0010\u0014J\u0018\u0010,\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u000bH\u0087\b¢\u0006\u0004\b,\u0010\u0016J\u0018\u0010-\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u000eH\u0087\b¢\u0006\u0004\b-\u0010\u0018J\u0018\u0010.\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\b.\u0010\u001aJ\u0018\u0010/\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0087\b¢\u0006\u0004\b/\u00100J\u0018\u00101\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0087\b¢\u0006\u0004\b1\u00102J\u0018\u00103\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u000eH\u0087\b¢\u0006\u0004\b3\u0010\u0010J\u0018\u00104\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\b4\u0010\u001aJ\u0010\u00105\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b5\u0010\u0005J\u0010\u00106\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b6\u0010\u0005J\u0018\u00108\u001a\u0002072\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b8\u00109J\u0018\u0010:\u001a\u0002072\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b:\u00109J\u0018\u0010<\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\bH\u0087\f¢\u0006\u0004\b<\u0010\u0018J\u0018\u0010=\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\bH\u0087\f¢\u0006\u0004\b=\u0010\u0018J\u0018\u0010>\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\f¢\u0006\u0004\b>\u0010\u001aJ\u0018\u0010?\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\f¢\u0006\u0004\b?\u0010\u001aJ\u0018\u0010@\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0087\f¢\u0006\u0004\b@\u0010\u001aJ\u0010\u0010A\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\bA\u0010\u0005J\u0010\u0010C\u001a\u00020BH\u0087\b¢\u0006\u0004\bC\u0010DJ\u0010\u0010F\u001a\u00020EH\u0087\b¢\u0006\u0004\bF\u0010GJ\u0010\u0010H\u001a\u00020\bH\u0087\b¢\u0006\u0004\bH\u0010IJ\u0010\u0010J\u001a\u00020\u0002H\u0087\b¢\u0006\u0004\bJ\u0010\u0005J\u0010\u0010K\u001a\u00020\u0006H\u0087\b¢\u0006\u0004\bK\u0010DJ\u0010\u0010L\u001a\u00020\u000bH\u0087\b¢\u0006\u0004\bL\u0010GJ\u0010\u0010M\u001a\u00020\u000eH\u0087\b¢\u0006\u0004\bM\u0010IJ\u0010\u0010N\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\bN\u0010\u0005J\u0010\u0010P\u001a\u00020OH\u0087\b¢\u0006\u0004\bP\u0010QJ\u0010\u0010S\u001a\u00020RH\u0087\b¢\u0006\u0004\bS\u0010TJ\u000f\u0010V\u001a\u00020UH\u0016¢\u0006\u0004\bV\u0010WJ\u0010\u0010X\u001a\u00020\bHÖ\u0001¢\u0006\u0004\bX\u0010YJ\u001a\u0010\\\u001a\u00020[2\b\u0010\u0007\u001a\u0004\u0018\u00010ZHÖ\u0003¢\u0006\u0004\b\\\u0010]R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0081\u0004¢\u0006\f\n\u0004\b>\u0010\u0015\u0012\u0004\b^\u0010_\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006b"}, d2 = {"Lkotlin/ULong;", "", "", "data", "h", "(J)J", "Lkotlin/UByte;", "other", "", "c", "(JB)I", "Lkotlin/UShort;", "g", "(JS)I", "Lkotlin/UInt;", "f", "(JI)I", "e", "(JJ)I", "G", "(JB)J", "J", "(JS)J", "I", "(JI)J", "H", "(JJ)J", "x", "A", "z", "y", "S", "V", "U", "T", "j", "m", "l", "k", "M", "P", "O", "N", "p", "s", "r", "q", "B", "(JB)B", "E", "(JS)S", "D", "C", "v", "i", "Lkotlin/ranges/ULongRange;", "K", "(JJ)Lkotlin/ranges/ULongRange;", "L", "bitCount", "Q", "R", "a", "F", "k0", "w", "", "W", "(J)B", "", "c0", "(J)S", "Z", "(J)I", "b0", "f0", "i0", "g0", "h0", "", "Y", "(J)F", "", "X", "(J)D", "", "d0", "(J)Ljava/lang/String;", "hashCode", "()I", "", "", "equals", "(Ljava/lang/Object;)Z", "t", "()V", "b", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JvmInline
public final class ULong implements Comparable<ULong> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final Companion f107771b = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f107772c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f107773d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f107774e = 8;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f107775f = 64;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f107776a;

    /* JADX INFO: compiled from: ULong.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0010\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0004\n\u0002\u0010\u0006R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lkotlin/ULong$Companion;", "", "<init>", "()V", "MIN_VALUE", "Lkotlin/ULong;", "J", "MAX_VALUE", "SIZE_BYTES", "", "SIZE_BITS", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @PublishedApi
    @IntrinsicConstEvaluation
    private /* synthetic */ ULong(long j10) {
        this.f107776a = j10;
    }

    @InlineOnly
    private static final long A(long j10, short s10) {
        return j10 - (((long) s10) & okhttp3.internal.ws.g.f115525t);
    }

    @InlineOnly
    private static final byte B(long j10, byte b10) {
        byte bRemainderUnsigned = (byte) Long.remainderUnsigned(j10, ((long) b10) & 255);
        UByte.h(bRemainderUnsigned);
        return bRemainderUnsigned;
    }

    @InlineOnly
    private static final long C(long j10, long j11) {
        return Long.remainderUnsigned(j10, j11);
    }

    @InlineOnly
    private static final int D(long j10, int i10) {
        int iRemainderUnsigned = (int) Long.remainderUnsigned(j10, ((long) i10) & 4294967295L);
        UInt.h(iRemainderUnsigned);
        return iRemainderUnsigned;
    }

    @InlineOnly
    private static final short E(long j10, short s10) {
        short sRemainderUnsigned = (short) Long.remainderUnsigned(j10, ((long) s10) & okhttp3.internal.ws.g.f115525t);
        UShort.h(sRemainderUnsigned);
        return sRemainderUnsigned;
    }

    @InlineOnly
    private static final long F(long j10, long j11) {
        return j10 | j11;
    }

    @InlineOnly
    private static final long G(long j10, byte b10) {
        return j10 + (((long) b10) & 255);
    }

    @InlineOnly
    private static final long H(long j10, long j11) {
        return j10 + j11;
    }

    @InlineOnly
    private static final long I(long j10, int i10) {
        return j10 + (((long) i10) & 4294967295L);
    }

    @InlineOnly
    private static final long J(long j10, short s10) {
        return j10 + (((long) s10) & okhttp3.internal.ws.g.f115525t);
    }

    @InlineOnly
    private static final ULongRange K(long j10, long j11) {
        return new ULongRange(j10, j11, null);
    }

    @SinceKotlin(version = "1.9")
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    @InlineOnly
    private static final ULongRange L(long j10, long j11) {
        return URangesKt.X(j10, j11);
    }

    @InlineOnly
    private static final long M(long j10, byte b10) {
        return Long.remainderUnsigned(j10, ((long) b10) & 255);
    }

    @InlineOnly
    private static final long N(long j10, long j11) {
        return UnsignedKt.p(j10, j11);
    }

    @InlineOnly
    private static final long O(long j10, int i10) {
        return Long.remainderUnsigned(j10, ((long) i10) & 4294967295L);
    }

    @InlineOnly
    private static final long P(long j10, short s10) {
        return Long.remainderUnsigned(j10, ((long) s10) & okhttp3.internal.ws.g.f115525t);
    }

    @InlineOnly
    private static final long Q(long j10, int i10) {
        return j10 << i10;
    }

    @InlineOnly
    private static final long R(long j10, int i10) {
        return j10 >>> i10;
    }

    @InlineOnly
    private static final long S(long j10, byte b10) {
        return j10 * (((long) b10) & 255);
    }

    @InlineOnly
    private static final long T(long j10, long j11) {
        return j10 * j11;
    }

    @InlineOnly
    private static final long U(long j10, int i10) {
        return j10 * (((long) i10) & 4294967295L);
    }

    @InlineOnly
    private static final long V(long j10, short s10) {
        return j10 * (((long) s10) & okhttp3.internal.ws.g.f115525t);
    }

    @InlineOnly
    private static final byte W(long j10) {
        return (byte) j10;
    }

    @InlineOnly
    private static final double X(long j10) {
        return UnsignedKt.q(j10);
    }

    @InlineOnly
    private static final float Y(long j10) {
        return (float) UnsignedKt.q(j10);
    }

    @InlineOnly
    private static final int Z(long j10) {
        return (int) j10;
    }

    @InlineOnly
    private static final long a(long j10, long j11) {
        return j10 & j11;
    }

    public static final /* synthetic */ ULong b(long j10) {
        return new ULong(j10);
    }

    @InlineOnly
    private static final long b0(long j10) {
        return j10;
    }

    @InlineOnly
    private static final int c(long j10, byte b10) {
        return Long.compareUnsigned(j10, ((long) b10) & 255);
    }

    @InlineOnly
    private static final short c0(long j10) {
        return (short) j10;
    }

    @InlineOnly
    private int d(long j10) {
        return UnsignedKt.n(this.f107776a, j10);
    }

    @qd.l
    public static String d0(long j10) {
        return UnsignedKt.t(j10, 10);
    }

    @InlineOnly
    private static int e(long j10, long j11) {
        return UnsignedKt.n(j10, j11);
    }

    @InlineOnly
    private static final int f(long j10, int i10) {
        return Long.compareUnsigned(j10, ((long) i10) & 4294967295L);
    }

    @InlineOnly
    private static final byte f0(long j10) {
        byte b10 = (byte) j10;
        UByte.h(b10);
        return b10;
    }

    @InlineOnly
    private static final int g(long j10, short s10) {
        return Long.compareUnsigned(j10, ((long) s10) & okhttp3.internal.ws.g.f115525t);
    }

    @InlineOnly
    private static final int g0(long j10) {
        int i10 = (int) j10;
        UInt.h(i10);
        return i10;
    }

    @PublishedApi
    @IntrinsicConstEvaluation
    public static long h(long j10) {
        return j10;
    }

    @InlineOnly
    private static final long h0(long j10) {
        return j10;
    }

    @InlineOnly
    private static final long i(long j10) {
        return j10 - 1;
    }

    @InlineOnly
    private static final short i0(long j10) {
        short s10 = (short) j10;
        UShort.h(s10);
        return s10;
    }

    @InlineOnly
    private static final long j(long j10, byte b10) {
        return Long.divideUnsigned(j10, ((long) b10) & 255);
    }

    @InlineOnly
    private static final long k(long j10, long j11) {
        return UnsignedKt.o(j10, j11);
    }

    @InlineOnly
    private static final long k0(long j10, long j11) {
        return j10 ^ j11;
    }

    @InlineOnly
    private static final long l(long j10, int i10) {
        return Long.divideUnsigned(j10, ((long) i10) & 4294967295L);
    }

    @InlineOnly
    private static final long m(long j10, short s10) {
        return Long.divideUnsigned(j10, ((long) s10) & okhttp3.internal.ws.g.f115525t);
    }

    public static boolean n(long j10, Object obj) {
        return (obj instanceof ULong) && j10 == ((ULong) obj).f107776a;
    }

    public static final boolean o(long j10, long j11) {
        return j10 == j11;
    }

    @InlineOnly
    private static final long p(long j10, byte b10) {
        return Long.divideUnsigned(j10, ((long) b10) & 255);
    }

    @InlineOnly
    private static final long q(long j10, long j11) {
        return Long.divideUnsigned(j10, j11);
    }

    @InlineOnly
    private static final long r(long j10, int i10) {
        return Long.divideUnsigned(j10, ((long) i10) & 4294967295L);
    }

    @InlineOnly
    private static final long s(long j10, short s10) {
        return Long.divideUnsigned(j10, ((long) s10) & okhttp3.internal.ws.g.f115525t);
    }

    @PublishedApi
    public static /* synthetic */ void t() {
    }

    public static int u(long j10) {
        return Long.hashCode(j10);
    }

    @InlineOnly
    private static final long v(long j10) {
        return j10 + 1;
    }

    @InlineOnly
    private static final long w(long j10) {
        return ~j10;
    }

    @InlineOnly
    private static final long x(long j10, byte b10) {
        return j10 - (((long) b10) & 255);
    }

    @InlineOnly
    private static final long y(long j10, long j11) {
        return j10 - j11;
    }

    @InlineOnly
    private static final long z(long j10, int i10) {
        return j10 - (((long) i10) & 4294967295L);
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(ULong uLong) {
        return UnsignedKt.n(this.f107776a, uLong.f107776a);
    }

    public boolean equals(Object obj) {
        return n(this.f107776a, obj);
    }

    public int hashCode() {
        return Long.hashCode(this.f107776a);
    }

    public final /* synthetic */ long j0() {
        return this.f107776a;
    }

    @qd.l
    public String toString() {
        return UnsignedKt.t(this.f107776a, 10);
    }
}