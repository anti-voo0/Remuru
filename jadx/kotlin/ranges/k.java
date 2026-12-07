package kotlin.ranges;

import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.UnsignedKt;
import kotlin.internal.InlineOnly;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.random.URandomKt;
import kotlin.ranges.UIntProgression;
import kotlin.ranges.ULongProgression;
import qd.l;
import qd.m;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: _URanges.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0015\u0010\b\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u0015\u0010\n\u001a\u0004\u0018\u00010\u0005*\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\f\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\f\u0010\u0003\u001a\u0013\u0010\r\u001a\u00020\u0005*\u00020\u0004H\u0007¢\u0006\u0004\b\r\u0010\u0007\u001a\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u000e\u0010\t\u001a\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0005*\u00020\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\u000b\u001a\u0014\u0010\u0011\u001a\u00020\u0001*\u00020\u0010H\u0087\b¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0014\u0010\u0014\u001a\u00020\u0005*\u00020\u0013H\u0087\b¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001b\u0010\u0018\u001a\u00020\u0001*\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001b\u0010\u001a\u001a\u00020\u0005*\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0016\u0010\u001c\u001a\u0004\u0018\u00010\u0001*\u00020\u0010H\u0087\b¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u0005*\u00020\u0013H\u0087\b¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001d\u0010 \u001a\u0004\u0018\u00010\u0001*\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b \u0010!\u001a\u001d\u0010\"\u001a\u0004\u0018\u00010\u0005*\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\"\u0010#\u001a\u001e\u0010&\u001a\u00020%*\u00020\u00102\b\u0010$\u001a\u0004\u0018\u00010\u0001H\u0087\n¢\u0006\u0004\b&\u0010'\u001a\u001e\u0010(\u001a\u00020%*\u00020\u00132\b\u0010$\u001a\u0004\u0018\u00010\u0005H\u0087\n¢\u0006\u0004\b(\u0010)\u001a\u001c\u0010,\u001a\u00020%*\u00020\u00102\u0006\u0010+\u001a\u00020*H\u0087\u0002¢\u0006\u0004\b,\u0010-\u001a\u001c\u0010.\u001a\u00020%*\u00020\u00132\u0006\u0010+\u001a\u00020*H\u0087\u0002¢\u0006\u0004\b.\u0010/\u001a\u001c\u00100\u001a\u00020%*\u00020\u00132\u0006\u0010+\u001a\u00020\u0001H\u0087\u0002¢\u0006\u0004\b0\u00101\u001a\u001c\u00102\u001a\u00020%*\u00020\u00102\u0006\u0010+\u001a\u00020\u0005H\u0087\u0002¢\u0006\u0004\b2\u00103\u001a\u001c\u00105\u001a\u00020%*\u00020\u00102\u0006\u0010+\u001a\u000204H\u0087\u0002¢\u0006\u0004\b5\u00106\u001a\u001c\u00107\u001a\u00020%*\u00020\u00132\u0006\u0010+\u001a\u000204H\u0087\u0002¢\u0006\u0004\b7\u00108\u001a\u001c\u0010:\u001a\u00020\u0000*\u00020*2\u0006\u00109\u001a\u00020*H\u0087\u0004¢\u0006\u0004\b:\u0010;\u001a\u001c\u0010<\u001a\u00020\u0000*\u00020\u00012\u0006\u00109\u001a\u00020\u0001H\u0087\u0004¢\u0006\u0004\b<\u0010=\u001a\u001c\u0010>\u001a\u00020\u0004*\u00020\u00052\u0006\u00109\u001a\u00020\u0005H\u0087\u0004¢\u0006\u0004\b>\u0010?\u001a\u001c\u0010@\u001a\u00020\u0000*\u0002042\u0006\u00109\u001a\u000204H\u0087\u0004¢\u0006\u0004\b@\u0010A\u001a\u0013\u0010B\u001a\u00020\u0000*\u00020\u0000H\u0007¢\u0006\u0004\bB\u0010C\u001a\u0013\u0010D\u001a\u00020\u0004*\u00020\u0004H\u0007¢\u0006\u0004\bD\u0010E\u001a\u001c\u0010H\u001a\u00020\u0000*\u00020\u00002\u0006\u0010G\u001a\u00020FH\u0087\u0004¢\u0006\u0004\bH\u0010I\u001a\u001c\u0010K\u001a\u00020\u0004*\u00020\u00042\u0006\u0010G\u001a\u00020JH\u0087\u0004¢\u0006\u0004\bK\u0010L\u001a\u001c\u0010M\u001a\u00020\u0010*\u00020*2\u0006\u00109\u001a\u00020*H\u0087\u0004¢\u0006\u0004\bM\u0010N\u001a\u001c\u0010O\u001a\u00020\u0010*\u00020\u00012\u0006\u00109\u001a\u00020\u0001H\u0087\u0004¢\u0006\u0004\bO\u0010P\u001a\u001c\u0010Q\u001a\u00020\u0013*\u00020\u00052\u0006\u00109\u001a\u00020\u0005H\u0087\u0004¢\u0006\u0004\bQ\u0010R\u001a\u001c\u0010S\u001a\u00020\u0010*\u0002042\u0006\u00109\u001a\u000204H\u0087\u0004¢\u0006\u0004\bS\u0010T\u001a\u001b\u0010V\u001a\u00020\u0001*\u00020\u00012\u0006\u0010U\u001a\u00020\u0001H\u0007¢\u0006\u0004\bV\u0010W\u001a\u001b\u0010X\u001a\u00020\u0005*\u00020\u00052\u0006\u0010U\u001a\u00020\u0005H\u0007¢\u0006\u0004\bX\u0010Y\u001a\u001b\u0010Z\u001a\u00020**\u00020*2\u0006\u0010U\u001a\u00020*H\u0007¢\u0006\u0004\bZ\u0010[\u001a\u001b\u0010\\\u001a\u000204*\u0002042\u0006\u0010U\u001a\u000204H\u0007¢\u0006\u0004\b\\\u0010]\u001a\u001b\u0010_\u001a\u00020\u0001*\u00020\u00012\u0006\u0010^\u001a\u00020\u0001H\u0007¢\u0006\u0004\b_\u0010W\u001a\u001b\u0010`\u001a\u00020\u0005*\u00020\u00052\u0006\u0010^\u001a\u00020\u0005H\u0007¢\u0006\u0004\b`\u0010Y\u001a\u001b\u0010a\u001a\u00020**\u00020*2\u0006\u0010^\u001a\u00020*H\u0007¢\u0006\u0004\ba\u0010[\u001a\u001b\u0010b\u001a\u000204*\u0002042\u0006\u0010^\u001a\u000204H\u0007¢\u0006\u0004\bb\u0010]\u001a#\u0010c\u001a\u00020\u0001*\u00020\u00012\u0006\u0010U\u001a\u00020\u00012\u0006\u0010^\u001a\u00020\u0001H\u0007¢\u0006\u0004\bc\u0010d\u001a#\u0010e\u001a\u00020\u0005*\u00020\u00052\u0006\u0010U\u001a\u00020\u00052\u0006\u0010^\u001a\u00020\u0005H\u0007¢\u0006\u0004\be\u0010f\u001a#\u0010g\u001a\u00020**\u00020*2\u0006\u0010U\u001a\u00020*2\u0006\u0010^\u001a\u00020*H\u0007¢\u0006\u0004\bg\u0010h\u001a#\u0010i\u001a\u000204*\u0002042\u0006\u0010U\u001a\u0002042\u0006\u0010^\u001a\u000204H\u0007¢\u0006\u0004\bi\u0010j\u001a!\u0010m\u001a\u00020\u0001*\u00020\u00012\f\u0010l\u001a\b\u0012\u0004\u0012\u00020\u00010kH\u0007¢\u0006\u0004\bm\u0010n\u001a!\u0010o\u001a\u00020\u0005*\u00020\u00052\f\u0010l\u001a\b\u0012\u0004\u0012\u00020\u00050kH\u0007¢\u0006\u0004\bo\u0010p¨\u0006q"}, d2 = {"Lkotlin/ranges/UIntProgression;", "Lkotlin/UInt;", "A", "(Lkotlin/ranges/UIntProgression;)I", "Lkotlin/ranges/ULongProgression;", "Lkotlin/ULong;", "B", "(Lkotlin/ranges/ULongProgression;)J", "C", "(Lkotlin/ranges/UIntProgression;)Lkotlin/UInt;", "D", "(Lkotlin/ranges/ULongProgression;)Lkotlin/ULong;", "E", "F", "G", "H", "Lkotlin/ranges/UIntRange;", "I", "(Lkotlin/ranges/UIntRange;)I", "Lkotlin/ranges/ULongRange;", "K", "(Lkotlin/ranges/ULongRange;)J", "Lkotlin/random/Random;", "random", "J", "(Lkotlin/ranges/UIntRange;Lkotlin/random/Random;)I", "L", "(Lkotlin/ranges/ULongRange;Lkotlin/random/Random;)J", "M", "(Lkotlin/ranges/UIntRange;)Lkotlin/UInt;", "O", "(Lkotlin/ranges/ULongRange;)Lkotlin/ULong;", "N", "(Lkotlin/ranges/UIntRange;Lkotlin/random/Random;)Lkotlin/UInt;", "P", "(Lkotlin/ranges/ULongRange;Lkotlin/random/Random;)Lkotlin/ULong;", "element", "", "t", "(Lkotlin/ranges/UIntRange;Lkotlin/UInt;)Z", "p", "(Lkotlin/ranges/ULongRange;Lkotlin/ULong;)Z", "Lkotlin/UByte;", "value", "o", "(Lkotlin/ranges/UIntRange;B)Z", "r", "(Lkotlin/ranges/ULongRange;B)Z", "q", "(Lkotlin/ranges/ULongRange;I)Z", "u", "(Lkotlin/ranges/UIntRange;J)Z", "Lkotlin/UShort;", "s", "(Lkotlin/ranges/UIntRange;S)Z", "v", "(Lkotlin/ranges/ULongRange;S)Z", "to", "y", "(BB)Lkotlin/ranges/UIntProgression;", "x", "(II)Lkotlin/ranges/UIntProgression;", "z", "(JJ)Lkotlin/ranges/ULongProgression;", "w", "(SS)Lkotlin/ranges/UIntProgression;", "Q", "(Lkotlin/ranges/UIntProgression;)Lkotlin/ranges/UIntProgression;", "R", "(Lkotlin/ranges/ULongProgression;)Lkotlin/ranges/ULongProgression;", "", "step", "S", "(Lkotlin/ranges/UIntProgression;I)Lkotlin/ranges/UIntProgression;", "", "T", "(Lkotlin/ranges/ULongProgression;J)Lkotlin/ranges/ULongProgression;", "W", "(BB)Lkotlin/ranges/UIntRange;", "V", "(II)Lkotlin/ranges/UIntRange;", "X", "(JJ)Lkotlin/ranges/ULongRange;", "U", "(SS)Lkotlin/ranges/UIntRange;", "minimumValue", "b", "(II)I", "d", "(JJ)J", "c", "(BB)B", "a", "(SS)S", "maximumValue", "f", "h", "g", "e", "k", "(III)I", "m", "(JJJ)J", "l", "(BBB)B", "j", "(SSS)S", "Lkotlin/ranges/ClosedRange;", "range", "n", "(ILkotlin/ranges/ClosedRange;)I", "i", "(JLkotlin/ranges/ClosedRange;)J", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/ranges/URangesKt")
public class k {
    @SinceKotlin(version = "1.7")
    public static final int A(@l UIntProgression uIntProgression) {
        Intrinsics.p(uIntProgression, "<this>");
        if (!uIntProgression.isEmpty()) {
            return uIntProgression.j();
        }
        throw new NoSuchElementException("Progression " + uIntProgression + " is empty.");
    }

    @SinceKotlin(version = "1.7")
    public static final long B(@l ULongProgression uLongProgression) {
        Intrinsics.p(uLongProgression, "<this>");
        if (!uLongProgression.isEmpty()) {
            return uLongProgression.j();
        }
        throw new NoSuchElementException("Progression " + uLongProgression + " is empty.");
    }

    @m
    @SinceKotlin(version = "1.7")
    public static final UInt C(@l UIntProgression uIntProgression) {
        Intrinsics.p(uIntProgression, "<this>");
        if (uIntProgression.isEmpty()) {
            return null;
        }
        return UInt.b(uIntProgression.j());
    }

    @m
    @SinceKotlin(version = "1.7")
    public static final ULong D(@l ULongProgression uLongProgression) {
        Intrinsics.p(uLongProgression, "<this>");
        if (uLongProgression.isEmpty()) {
            return null;
        }
        return ULong.b(uLongProgression.j());
    }

    @SinceKotlin(version = "1.7")
    public static final int E(@l UIntProgression uIntProgression) {
        Intrinsics.p(uIntProgression, "<this>");
        if (!uIntProgression.isEmpty()) {
            return uIntProgression.l();
        }
        throw new NoSuchElementException("Progression " + uIntProgression + " is empty.");
    }

    @SinceKotlin(version = "1.7")
    public static final long F(@l ULongProgression uLongProgression) {
        Intrinsics.p(uLongProgression, "<this>");
        if (!uLongProgression.isEmpty()) {
            return uLongProgression.l();
        }
        throw new NoSuchElementException("Progression " + uLongProgression + " is empty.");
    }

    @m
    @SinceKotlin(version = "1.7")
    public static final UInt G(@l UIntProgression uIntProgression) {
        Intrinsics.p(uIntProgression, "<this>");
        if (uIntProgression.isEmpty()) {
            return null;
        }
        return UInt.b(uIntProgression.l());
    }

    @m
    @SinceKotlin(version = "1.7")
    public static final ULong H(@l ULongProgression uLongProgression) {
        Intrinsics.p(uLongProgression, "<this>");
        if (uLongProgression.isEmpty()) {
            return null;
        }
        return ULong.b(uLongProgression.l());
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final int I(UIntRange uIntRange) {
        Intrinsics.p(uIntRange, "<this>");
        return J(uIntRange, Random.f108403a);
    }

    @SinceKotlin(version = "1.5")
    public static final int J(@l UIntRange uIntRange, @l Random random) {
        Intrinsics.p(uIntRange, "<this>");
        Intrinsics.p(random, "random");
        try {
            return URandomKt.h(random, uIntRange);
        } catch (IllegalArgumentException e10) {
            throw new NoSuchElementException(e10.getMessage());
        }
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final long K(ULongRange uLongRange) {
        Intrinsics.p(uLongRange, "<this>");
        return L(uLongRange, Random.f108403a);
    }

    @SinceKotlin(version = "1.5")
    public static final long L(@l ULongRange uLongRange, @l Random random) {
        Intrinsics.p(uLongRange, "<this>");
        Intrinsics.p(random, "random");
        try {
            return URandomKt.l(random, uLongRange);
        } catch (IllegalArgumentException e10) {
            throw new NoSuchElementException(e10.getMessage());
        }
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final UInt M(UIntRange uIntRange) {
        Intrinsics.p(uIntRange, "<this>");
        return N(uIntRange, Random.f108403a);
    }

    @m
    @SinceKotlin(version = "1.5")
    public static final UInt N(@l UIntRange uIntRange, @l Random random) {
        Intrinsics.p(uIntRange, "<this>");
        Intrinsics.p(random, "random");
        if (uIntRange.isEmpty()) {
            return null;
        }
        return UInt.b(URandomKt.h(random, uIntRange));
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final ULong O(ULongRange uLongRange) {
        Intrinsics.p(uLongRange, "<this>");
        return P(uLongRange, Random.f108403a);
    }

    @m
    @SinceKotlin(version = "1.5")
    public static final ULong P(@l ULongRange uLongRange, @l Random random) {
        Intrinsics.p(uLongRange, "<this>");
        Intrinsics.p(random, "random");
        if (uLongRange.isEmpty()) {
            return null;
        }
        return ULong.b(URandomKt.l(random, uLongRange));
    }

    @SinceKotlin(version = "1.5")
    @l
    public static final UIntProgression Q(@l UIntProgression uIntProgression) {
        Intrinsics.p(uIntProgression, "<this>");
        return UIntProgression.f108452d.a(uIntProgression.l(), uIntProgression.j(), -uIntProgression.m());
    }

    @SinceKotlin(version = "1.5")
    @l
    public static final ULongProgression R(@l ULongProgression uLongProgression) {
        Intrinsics.p(uLongProgression, "<this>");
        return ULongProgression.f108458d.a(uLongProgression.l(), uLongProgression.j(), -uLongProgression.m());
    }

    @SinceKotlin(version = "1.5")
    @l
    public static final UIntProgression S(@l UIntProgression uIntProgression, int i10) {
        Intrinsics.p(uIntProgression, "<this>");
        g.a(i10 > 0, Integer.valueOf(i10));
        UIntProgression.Companion companion = UIntProgression.f108452d;
        int iJ = uIntProgression.j();
        int iL = uIntProgression.l();
        if (uIntProgression.m() <= 0) {
            i10 = -i10;
        }
        return companion.a(iJ, iL, i10);
    }

    @SinceKotlin(version = "1.5")
    @l
    public static final ULongProgression T(@l ULongProgression uLongProgression, long j10) {
        Intrinsics.p(uLongProgression, "<this>");
        g.a(j10 > 0, Long.valueOf(j10));
        ULongProgression.Companion companion = ULongProgression.f108458d;
        long j11 = uLongProgression.j();
        long jL = uLongProgression.l();
        if (uLongProgression.m() <= 0) {
            j10 = -j10;
        }
        return companion.a(j11, jL, j10);
    }

    @SinceKotlin(version = "1.5")
    @l
    public static final UIntRange U(short s10, short s11) {
        int i10 = s11 & UShort.f107783d;
        if (Intrinsics.t(i10, 0) <= 0) {
            UIntRange.f108456e.getClass();
            return UIntRange.f108457f;
        }
        int i11 = s10 & UShort.f107783d;
        UInt.h(i11);
        return new UIntRange(i11, i10 - 1, null);
    }

    @SinceKotlin(version = "1.5")
    @l
    public static UIntRange V(int i10, int i11) {
        if (Integer.compareUnsigned(i11, 0) <= 0) {
            UIntRange.f108456e.getClass();
            return UIntRange.f108457f;
        }
        int i12 = i11 - 1;
        UInt.h(i12);
        return new UIntRange(i10, i12, null);
    }

    @SinceKotlin(version = "1.5")
    @l
    public static final UIntRange W(byte b10, byte b11) {
        int i10 = b11 & 255;
        if (Intrinsics.t(i10, 0) <= 0) {
            UIntRange.f108456e.getClass();
            return UIntRange.f108457f;
        }
        int i11 = b10 & 255;
        UInt.h(i11);
        return new UIntRange(i11, i10 - 1, null);
    }

    @SinceKotlin(version = "1.5")
    @l
    public static ULongRange X(long j10, long j11) {
        if (Long.compareUnsigned(j11, 0L) <= 0) {
            ULongRange.f108462e.getClass();
            return ULongRange.f108463f;
        }
        long j12 = ((long) 1) & 4294967295L;
        ULong.h(j12);
        return new ULongRange(j10, j11 - j12, null);
    }

    @SinceKotlin(version = "1.5")
    public static final short a(short s10, short s11) {
        return Intrinsics.t(s10 & UShort.f107783d, 65535 & s11) < 0 ? s11 : s10;
    }

    @SinceKotlin(version = "1.5")
    public static final int b(int i10, int i11) {
        return Integer.compareUnsigned(i10, i11) < 0 ? i11 : i10;
    }

    @SinceKotlin(version = "1.5")
    public static final byte c(byte b10, byte b11) {
        return Intrinsics.t(b10 & 255, b11 & 255) < 0 ? b11 : b10;
    }

    @SinceKotlin(version = "1.5")
    public static final long d(long j10, long j11) {
        return Long.compareUnsigned(j10, j11) < 0 ? j11 : j10;
    }

    @SinceKotlin(version = "1.5")
    public static final short e(short s10, short s11) {
        return Intrinsics.t(s10 & UShort.f107783d, 65535 & s11) > 0 ? s11 : s10;
    }

    @SinceKotlin(version = "1.5")
    public static final int f(int i10, int i11) {
        return Integer.compareUnsigned(i10, i11) > 0 ? i11 : i10;
    }

    @SinceKotlin(version = "1.5")
    public static final byte g(byte b10, byte b11) {
        return Intrinsics.t(b10 & 255, b11 & 255) > 0 ? b11 : b10;
    }

    @SinceKotlin(version = "1.5")
    public static final long h(long j10, long j11) {
        return Long.compareUnsigned(j10, j11) > 0 ? j11 : j10;
    }

    @SinceKotlin(version = "1.5")
    public static final long i(long j10, @l ClosedRange<ULong> range) {
        Intrinsics.p(range, "range");
        if (range instanceof ClosedFloatingPointRange) {
            return ((ULong) h.N(ULong.b(j10), (ClosedFloatingPointRange) range)).j0();
        }
        if (!range.isEmpty()) {
            return Long.compareUnsigned(j10, ((ULong) range.B()).j0()) < 0 ? ((ULong) range.B()).j0() : Long.compareUnsigned(j10, ((ULong) range.e()).j0()) > 0 ? ((ULong) range.e()).j0() : j10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + org.apache.commons.io.j.f116242a);
    }

    @SinceKotlin(version = "1.5")
    public static final short j(short s10, short s11, short s12) {
        int i10 = s11 & UShort.f107783d;
        int i11 = s12 & UShort.f107783d;
        if (Intrinsics.t(i10, i11) <= 0) {
            int i12 = 65535 & s10;
            return Intrinsics.t(i12, i10) < 0 ? s11 : Intrinsics.t(i12, i11) > 0 ? s12 : s10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + ((Object) UShort.b0(s12)) + " is less than minimum " + ((Object) UShort.b0(s11)) + org.apache.commons.io.j.f116242a);
    }

    @SinceKotlin(version = "1.5")
    public static final int k(int i10, int i11, int i12) {
        if (Integer.compareUnsigned(i11, i12) <= 0) {
            return Integer.compareUnsigned(i10, i11) < 0 ? i11 : Integer.compareUnsigned(i10, i12) > 0 ? i12 : i10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + ((Object) UInt.d0(i12)) + " is less than minimum " + ((Object) UInt.d0(i11)) + org.apache.commons.io.j.f116242a);
    }

    @SinceKotlin(version = "1.5")
    public static final byte l(byte b10, byte b11, byte b12) {
        int i10 = b11 & 255;
        int i11 = b12 & 255;
        if (Intrinsics.t(i10, i11) <= 0) {
            int i12 = b10 & 255;
            return Intrinsics.t(i12, i10) < 0 ? b11 : Intrinsics.t(i12, i11) > 0 ? b12 : b10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + ((Object) UByte.b0(b12)) + " is less than minimum " + ((Object) UByte.b0(b11)) + org.apache.commons.io.j.f116242a);
    }

    @SinceKotlin(version = "1.5")
    public static final long m(long j10, long j11, long j12) {
        if (Long.compareUnsigned(j11, j12) <= 0) {
            return Long.compareUnsigned(j10, j11) < 0 ? j11 : Long.compareUnsigned(j10, j12) > 0 ? j12 : j10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + ((Object) ULong.d0(j12)) + " is less than minimum " + ((Object) UnsignedKt.t(j11, 10)) + org.apache.commons.io.j.f116242a);
    }

    @SinceKotlin(version = "1.5")
    public static final int n(int i10, @l ClosedRange<UInt> range) {
        Intrinsics.p(range, "range");
        if (range instanceof ClosedFloatingPointRange) {
            return ((UInt) h.N(UInt.b(i10), (ClosedFloatingPointRange) range)).j0();
        }
        if (!range.isEmpty()) {
            return Integer.compareUnsigned(i10, ((UInt) range.B()).j0()) < 0 ? ((UInt) range.B()).j0() : Integer.compareUnsigned(i10, ((UInt) range.e()).j0()) > 0 ? ((UInt) range.e()).j0() : i10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + org.apache.commons.io.j.f116242a);
    }

    @SinceKotlin(version = "1.5")
    public static final boolean o(@l UIntRange contains, byte b10) {
        Intrinsics.p(contains, "$this$contains");
        int i10 = b10 & 255;
        UInt.h(i10);
        return contains.o(i10);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final boolean p(ULongRange contains, ULong uLong) {
        Intrinsics.p(contains, "$this$contains");
        return uLong != null && contains.o(uLong.j0());
    }

    @SinceKotlin(version = "1.5")
    public static final boolean q(@l ULongRange contains, int i10) {
        Intrinsics.p(contains, "$this$contains");
        long j10 = ((long) i10) & 4294967295L;
        ULong.h(j10);
        return contains.o(j10);
    }

    @SinceKotlin(version = "1.5")
    public static final boolean r(@l ULongRange contains, byte b10) {
        Intrinsics.p(contains, "$this$contains");
        long j10 = ((long) b10) & 255;
        ULong.h(j10);
        return contains.o(j10);
    }

    @SinceKotlin(version = "1.5")
    public static final boolean s(@l UIntRange contains, short s10) {
        Intrinsics.p(contains, "$this$contains");
        int i10 = s10 & UShort.f107783d;
        UInt.h(i10);
        return contains.o(i10);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final boolean t(UIntRange contains, UInt uInt) {
        Intrinsics.p(contains, "$this$contains");
        return uInt != null && contains.o(uInt.j0());
    }

    @SinceKotlin(version = "1.5")
    public static final boolean u(@l UIntRange contains, long j10) {
        Intrinsics.p(contains, "$this$contains");
        long j11 = j10 >>> 32;
        ULong.h(j11);
        if (j11 != 0) {
            return false;
        }
        int i10 = (int) j10;
        UInt.h(i10);
        return contains.o(i10);
    }

    @SinceKotlin(version = "1.5")
    public static final boolean v(@l ULongRange contains, short s10) {
        Intrinsics.p(contains, "$this$contains");
        long j10 = ((long) s10) & okhttp3.internal.ws.g.f115525t;
        ULong.h(j10);
        return contains.o(j10);
    }

    @SinceKotlin(version = "1.5")
    @l
    public static final UIntProgression w(short s10, short s11) {
        UIntProgression.Companion companion = UIntProgression.f108452d;
        int i10 = s10 & UShort.f107783d;
        UInt.h(i10);
        return companion.a(i10, s11 & UShort.f107783d, -1);
    }

    @SinceKotlin(version = "1.5")
    @l
    public static final UIntProgression x(int i10, int i11) {
        return UIntProgression.f108452d.a(i10, i11, -1);
    }

    @SinceKotlin(version = "1.5")
    @l
    public static final UIntProgression y(byte b10, byte b11) {
        UIntProgression.Companion companion = UIntProgression.f108452d;
        int i10 = b10 & 255;
        UInt.h(i10);
        return companion.a(i10, b11 & 255, -1);
    }

    @SinceKotlin(version = "1.5")
    @l
    public static final ULongProgression z(long j10, long j11) {
        return ULongProgression.f108458d.a(j10, j11, -1L);
    }
}