package kotlin.time;

import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.internal.InlineOnly;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import org.apache.commons.io.j;
import qd.l;

/* JADX INFO: compiled from: Duration.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\b\u001f\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\n\u001a\u00020\u0003*\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u001c\u0010\r\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\f\u001a\u00020\u0003H\u0087\n¢\u0006\u0004\b\r\u0010\u000e\u001a\u001c\u0010\u000f\u001a\u00020\u0003*\u00020\t2\u0006\u0010\f\u001a\u00020\u0003H\u0087\n¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001f\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a0\u0010\u001d\u001a\u00020\u0011*\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00002\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00130\u001aH\u0082\b¢\u0006\u0004\b\u001d\u0010\u001e\u001a0\u0010\u001f\u001a\u00020\u0000*\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00002\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00130\u001aH\u0082\b¢\u0006\u0004\b\u001f\u0010 \u001a\u0017\u0010\"\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010#\u001a\u0017\u0010%\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010#\u001a\u0017\u0010'\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u0006H\u0002¢\u0006\u0004\b'\u0010#\u001a\u0017\u0010)\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010#\u001a\u001f\u0010,\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u0000H\u0002¢\u0006\u0004\b,\u0010-\u001a\u0017\u0010.\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u0006H\u0002¢\u0006\u0004\b.\u0010#\u001a\u0017\u0010/\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u0006H\u0002¢\u0006\u0004\b/\u0010#\"\u0014\u00102\u001a\u00020\u00008\u0000X\u0080T¢\u0006\u0006\n\u0004\b0\u00101\"\u0014\u00105\u001a\u00020\u00068\u0000X\u0080T¢\u0006\u0006\n\u0004\b3\u00104\"\u0014\u00107\u001a\u00020\u00068\u0000X\u0080T¢\u0006\u0006\n\u0004\b6\u00104\"\u0014\u00109\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b8\u00104¨\u0006:"}, d2 = {"", "Lkotlin/time/DurationUnit;", "unit", "Lkotlin/time/Duration;", "w", "(ILkotlin/time/DurationUnit;)J", "", "x", "(JLkotlin/time/DurationUnit;)J", "", "v", "(DLkotlin/time/DurationUnit;)J", "duration", "u", "(IJ)J", "t", "(DJ)J", "", "value", "", "strictIso", "p", "(Ljava/lang/String;Z)J", "q", "(Ljava/lang/String;)J", "startIndex", "Lkotlin/Function1;", "", "predicate", "s", "(Ljava/lang/String;ILkotlin/jvm/functions/Function1;)Ljava/lang/String;", "r", "(Ljava/lang/String;ILkotlin/jvm/functions/Function1;)I", "nanos", "o", "(J)J", "millis", "n", "normalNanos", "l", "normalMillis", "j", "normalValue", "unitDiscriminator", "i", "(JI)J", "m", "k", "a", "I", "NANOS_IN_MILLIS", "b", "J", "MAX_NANOS", "c", "MAX_MILLIS", "d", "MAX_NANOS_IN_MILLIS", "kotlin-stdlib"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDuration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Duration.kt\nkotlin/time/DurationKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1062:1\n1015#1,6:1064\n1018#1,3:1070\n1015#1,6:1073\n1015#1,6:1079\n1018#1,3:1085\n1#2:1063\n*S KotlinDebug\n*F\n+ 1 Duration.kt\nkotlin/time/DurationKt\n*L\n930#1:1064,6\n964#1:1070,3\n967#1:1073,6\n970#1:1079,6\n1015#1:1085,3\n*E\n"})
public final class DurationKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f108860a = 1000000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f108861b = 4611686018426999999L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f108862c = 4611686018427387903L;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f108863d = 4611686018426L;

    public static final long f(long j10) {
        return j10 * ((long) 1000000);
    }

    public static final long g(long j10) {
        return j10 / ((long) 1000000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long i(long j10, int i10) {
        long j11 = (j10 << 1) + ((long) i10);
        Duration.i(j11);
        return j11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long j(long j10) {
        long j11 = (j10 << 1) + 1;
        Duration.i(j11);
        return j11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long k(long j10) {
        return (-4611686018426L > j10 || j10 >= 4611686018427L) ? j(RangesKt.K(j10, -4611686018427387903L, 4611686018427387903L)) : l(j10 * ((long) 1000000));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long l(long j10) {
        long j11 = j10 << 1;
        Duration.i(j11);
        return j11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long m(long j10) {
        return (-4611686018426999999L > j10 || j10 >= 4611686018427000000L) ? j(j10 / ((long) 1000000)) : l(j10);
    }

    private static final long n(long j10) {
        return j10 * ((long) 1000000);
    }

    private static final long o(long j10) {
        return j10 / ((long) 1000000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long p(String str, boolean z10) {
        boolean z11;
        char cCharAt;
        char cCharAt2;
        char cCharAt3;
        int length = str.length();
        if (length == 0) {
            throw new IllegalArgumentException("The string is empty");
        }
        Duration.Companion companion = Duration.f108853b;
        companion.getClass();
        long jP = Duration.f108854c;
        char cCharAt4 = str.charAt(0);
        int i10 = (cCharAt4 == '+' || cCharAt4 == '-') ? 1 : 0;
        boolean z12 = i10 > 0;
        boolean z13 = z12 && StringsKt.A5(str, org.objectweb.asm.signature.b.f117578c, false, 2, null);
        if (length <= i10) {
            throw new IllegalArgumentException("No components");
        }
        char c10 = ':';
        char c11 = '0';
        if (str.charAt(i10) == 'P') {
            int i11 = i10 + 1;
            if (i11 == length) {
                throw new IllegalArgumentException();
            }
            DurationUnit durationUnit = null;
            boolean z14 = false;
            while (i11 < length) {
                if (str.charAt(i11) != 'T') {
                    int i12 = i11;
                    while (i12 < str.length() && ((c11 <= (cCharAt3 = str.charAt(i12)) && cCharAt3 < c10) || StringsKt.m3("+-.", cCharAt3, false, 2, null))) {
                        i12++;
                        c11 = '0';
                        c10 = ':';
                    }
                    String strSubstring = str.substring(i11, i12);
                    Intrinsics.o(strSubstring, "substring(...)");
                    if (strSubstring.length() == 0) {
                        throw new IllegalArgumentException();
                    }
                    int length2 = strSubstring.length() + i11;
                    if (length2 < 0 || length2 >= str.length()) {
                        throw new IllegalArgumentException("Missing unit for value ".concat(strSubstring));
                    }
                    char cCharAt5 = str.charAt(length2);
                    int i13 = length2 + 1;
                    DurationUnit durationUnitF = DurationUnitKt__DurationUnitKt.f(cCharAt5, z14);
                    if (durationUnit != null && durationUnit.compareTo(durationUnitF) <= 0) {
                        throw new IllegalArgumentException("Unexpected order of duration components");
                    }
                    int iI3 = StringsKt.I3(strSubstring, j.f116242a, 0, false, 6, null);
                    if (durationUnitF != DurationUnit.SECONDS || iI3 <= 0) {
                        jP = Duration.P(jP, x(q(strSubstring), durationUnitF));
                    } else {
                        String strSubstring2 = strSubstring.substring(0, iI3);
                        Intrinsics.o(strSubstring2, "substring(...)");
                        long jP2 = Duration.P(jP, x(q(strSubstring2), durationUnitF));
                        String strSubstring3 = strSubstring.substring(iI3);
                        Intrinsics.o(strSubstring3, "substring(...)");
                        jP = Duration.P(jP2, v(Double.parseDouble(strSubstring3), durationUnitF));
                    }
                    durationUnit = durationUnitF;
                    i11 = i13;
                    c11 = '0';
                    c10 = ':';
                } else {
                    if (z14 || (i11 = i11 + 1) == length) {
                        throw new IllegalArgumentException();
                    }
                    z14 = true;
                }
            }
        } else {
            if (z10) {
                throw new IllegalArgumentException();
            }
            char c12 = '0';
            if (StringsKt.s2(str, i10, "Infinity", 0, Math.max(length - i10, 8), true)) {
                companion.getClass();
                jP = Duration.f108855d;
            } else {
                boolean z15 = !z12;
                if (z12 && str.charAt(i10) == '(' && StringsKt.W7(str) == ')') {
                    i10++;
                    length--;
                    if (i10 == length) {
                        throw new IllegalArgumentException("No components");
                    }
                    z11 = true;
                } else {
                    z11 = z15;
                }
                boolean z16 = false;
                DurationUnit durationUnit2 = null;
                while (i10 < length) {
                    if (z16 && z11) {
                        while (i10 < str.length() && str.charAt(i10) == ' ') {
                            i10++;
                        }
                    }
                    int i14 = i10;
                    while (i14 < str.length() && ((c12 <= (cCharAt2 = str.charAt(i14)) && cCharAt2 < ':') || cCharAt2 == '.')) {
                        i14++;
                    }
                    String strSubstring4 = str.substring(i10, i14);
                    Intrinsics.o(strSubstring4, "substring(...)");
                    if (strSubstring4.length() == 0) {
                        throw new IllegalArgumentException();
                    }
                    int length3 = strSubstring4.length() + i10;
                    int i15 = length3;
                    while (i15 < str.length() && 'a' <= (cCharAt = str.charAt(i15)) && cCharAt < '{') {
                        i15++;
                    }
                    String strSubstring5 = str.substring(length3, i15);
                    Intrinsics.o(strSubstring5, "substring(...)");
                    int length4 = length3 + strSubstring5.length();
                    DurationUnit durationUnitG = DurationUnitKt__DurationUnitKt.g(strSubstring5);
                    if (durationUnit2 != null && durationUnit2.compareTo(durationUnitG) <= 0) {
                        throw new IllegalArgumentException("Unexpected order of duration components");
                    }
                    int iI32 = StringsKt.I3(strSubstring4, j.f116242a, 0, false, 6, null);
                    if (iI32 > 0) {
                        String strSubstring6 = strSubstring4.substring(0, iI32);
                        Intrinsics.o(strSubstring6, "substring(...)");
                        long jP3 = Duration.P(jP, x(Long.parseLong(strSubstring6), durationUnitG));
                        String strSubstring7 = strSubstring4.substring(iI32);
                        Intrinsics.o(strSubstring7, "substring(...)");
                        jP = Duration.P(jP3, v(Double.parseDouble(strSubstring7), durationUnitG));
                        if (length4 < length) {
                            throw new IllegalArgumentException("Fractional component must be last");
                        }
                    } else {
                        jP = Duration.P(jP, x(Long.parseLong(strSubstring4), durationUnitG));
                    }
                    durationUnit2 = durationUnitG;
                    i10 = length4;
                    z16 = true;
                    c12 = '0';
                }
            }
        }
        return z13 ? Duration.g0(jP) : jP;
    }

    private static final long q(String str) {
        char cCharAt;
        int length = str.length();
        int i10 = (length <= 0 || !StringsKt.m3("+-", str.charAt(0), false, 2, null)) ? 0 : 1;
        if (length - i10 > 16) {
            int i11 = i10;
            while (true) {
                if (i10 < length) {
                    char cCharAt2 = str.charAt(i10);
                    if (cCharAt2 == '0') {
                        if (i11 == i10) {
                            i11++;
                        }
                    } else if ('1' > cCharAt2 || cCharAt2 >= ':') {
                        break;
                    }
                    i10++;
                } else if (length - i11 > 16) {
                    return str.charAt(0) == '-' ? Long.MIN_VALUE : Long.MAX_VALUE;
                }
            }
        }
        return (!StringsKt.J2(str, "+", false, 2, null) || length <= 1 || '0' > (cCharAt = str.charAt(1)) || cCharAt >= ':') ? Long.parseLong(str) : Long.parseLong(StringsKt.d7(str, 1));
    }

    private static final int r(String str, int i10, Function1<? super Character, Boolean> function1) {
        while (i10 < str.length() && function1.invoke(Character.valueOf(str.charAt(i10))).booleanValue()) {
            i10++;
        }
        return i10;
    }

    private static final String s(String str, int i10, Function1<? super Character, Boolean> function1) {
        int i11 = i10;
        while (i11 < str.length() && function1.invoke(Character.valueOf(str.charAt(i11))).booleanValue()) {
            i11++;
        }
        String strSubstring = str.substring(i10, i11);
        Intrinsics.o(strSubstring, "substring(...)");
        return strSubstring;
    }

    @SinceKotlin(version = "1.6")
    @InlineOnly
    private static final long t(double d10, long j10) {
        return Duration.Q(j10, d10);
    }

    @SinceKotlin(version = "1.6")
    @InlineOnly
    private static final long u(int i10, long j10) {
        return Duration.R(j10, i10);
    }

    @SinceKotlin(version = "1.6")
    public static final long v(double d10, @l DurationUnit unit) {
        Intrinsics.p(unit, "unit");
        double dA = DurationUnitKt__DurationUnitJvmKt.a(d10, unit, DurationUnit.NANOSECONDS);
        if (Double.isNaN(dA)) {
            throw new IllegalArgumentException("Duration value cannot be NaN.");
        }
        long jM0 = MathKt.M0(dA);
        return (-4611686018426999999L > jM0 || jM0 >= 4611686018427000000L) ? k(MathKt.M0(DurationUnitKt__DurationUnitJvmKt.a(d10, unit, DurationUnit.MILLISECONDS))) : l(jM0);
    }

    @SinceKotlin(version = "1.6")
    public static final long w(int i10, @l DurationUnit unit) {
        Intrinsics.p(unit, "unit");
        return unit.compareTo(DurationUnit.SECONDS) <= 0 ? l(DurationUnitKt__DurationUnitJvmKt.c(i10, unit, DurationUnit.NANOSECONDS)) : x(i10, unit);
    }

    @SinceKotlin(version = "1.6")
    public static final long x(long j10, @l DurationUnit unit) {
        Intrinsics.p(unit, "unit");
        DurationUnit durationUnit = DurationUnit.NANOSECONDS;
        long jC = DurationUnitKt__DurationUnitJvmKt.c(f108861b, durationUnit, unit);
        return ((-jC) > j10 || j10 > jC) ? j(RangesKt.K(DurationUnitKt__DurationUnitJvmKt.b(j10, unit, DurationUnit.MILLISECONDS), -4611686018427387903L, 4611686018427387903L)) : l(DurationUnitKt__DurationUnitJvmKt.c(j10, unit, durationUnit));
    }
}