package kotlin.time;

import androidx.camera.camera2.internal.i1;
import androidx.camera.camera2.internal.o3;
import androidx.camera.camera2.internal.y4;
import androidx.compose.foundation.layout.bc;
import java.io.IOException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.internal.InlineOnly;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.InstantParseResult;
import org.apache.commons.io.j;
import qd.l;

/* JADX INFO: compiled from: Instant.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b!\n\u0002\u0010\u0015\n\u0002\b\f\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\b\u0010\t\u001a.\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0082\b¢\u0006\u0004\b\u0010\u0010\u0011\u001a.\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0082\b¢\u0006\u0004\b\u0012\u0010\u0011\u001a\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001b\u0010\u0019\u001a\u00020\u0013*\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001b\u0010\u001c\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\"\u0014\u0010\u001f\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u001e\"\u0014\u0010 \u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u001e\"\u0014\u0010\"\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\u001e\"\u0014\u0010$\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010\u001e\"\u0014\u0010'\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010&\"\u0014\u0010)\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010&\"\u0014\u0010+\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b*\u0010&\"\u0014\u0010-\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b,\u0010&\"\u0014\u0010/\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b.\u0010&\"\u0014\u00100\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010&\"\u0014\u00102\u001a\u00020\u00138\u0000X\u0080T¢\u0006\u0006\n\u0004\b1\u0010&\"\u0014\u00104\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b3\u0010&\"\u0014\u00106\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b5\u0010&\"\u0014\u0010:\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109\"\u0014\u0010<\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00109\"\u0014\u0010=\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u00109\"\u0014\u0010>\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u00109\"\u001f\u0010A\u001a\u00020\u0015*\u00020\u00058Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b;\u0010@\u001a\u0004\b8\u0010?\"\u001f\u0010B\u001a\u00020\u0015*\u00020\u00058Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b5\u0010@\u001a\u0004\b3\u0010?¨\u0006C"}, d2 = {"", "isoString", "Lkotlin/time/InstantParseResult;", "r", "(Ljava/lang/CharSequence;)Lkotlin/time/InstantParseResult;", "Lkotlin/time/Instant;", "instant", "", "j", "(Lkotlin/time/Instant;)Ljava/lang/String;", "", "a", "b", "Lkotlin/Function0;", "", "action", "B", "(JJLkotlin/jvm/functions/Function0;)J", "C", "", "year", "", "p", "(I)Z", "isLeapYear", "q", "(IZ)I", "maxLength", "D", "(Ljava/lang/CharSequence;I)Ljava/lang/String;", "J", "DISTANT_PAST_SECONDS", "DISTANT_FUTURE_SECONDS", "c", "MIN_SECOND", "d", "MAX_SECOND", "e", "I", "DAYS_PER_CYCLE", "f", "DAYS_0000_TO_1970", "g", "SECONDS_PER_HOUR", "h", "SECONDS_PER_MINUTE", "i", "HOURS_PER_DAY", "SECONDS_PER_DAY", "k", "NANOS_PER_SECOND", "l", "NANOS_PER_MILLI", "m", "MILLIS_PER_SECOND", "", "n", "[I", "POWERS_OF_TEN", "o", "asciiDigitPositionsInIsoStringAfterYear", "colonsInIsoOffsetString", "asciiDigitsInIsoOffsetString", "(Lkotlin/time/Instant;)Z", "(Lkotlin/time/Instant;)V", "isDistantPast", "isDistantFuture", "kotlin-stdlib"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInstant.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Instant.kt\nkotlin/time/InstantKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Instant.kt\nkotlin/time/UnboundLocalDateTime\n*L\n1#1,864:1\n1#2:865\n479#3,28:866\n*S KotlinDebug\n*F\n+ 1 Instant.kt\nkotlin/time/InstantKt\n*L\n689#1:866,28\n*E\n"})
public final class InstantKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f108872a = -3217862419201L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f108873b = 3093527980800L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f108874c = -31557014167219200L;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f108875d = 31556889864403199L;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f108876e = 146097;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f108877f = 719528;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f108878g = 3600;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f108879h = 60;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f108880i = 24;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f108881j = 86400;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f108882k = 1000000000;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f108883l = 1000000;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f108884m = 1000;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @l
    private static final int[] f108885n = {1, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, 1000000000};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @l
    private static final int[] f108886o = {1, 2, 4, 5, 7, 8, 10, 11, 13, 14};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @l
    private static final int[] f108887p = {3, 6};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @l
    private static final int[] f108888q = {1, 2, 4, 5, 7, 8};

    private static final int A(CharSequence charSequence, int i10) {
        return (charSequence.charAt(i10 + 1) - '0') + ((charSequence.charAt(i10) - '0') * 10);
    }

    private static final long B(long j10, long j11, Function0 function0) {
        long j12 = j10 + j11;
        if ((j10 ^ j12) >= 0 || (j10 ^ j11) < 0) {
            return j12;
        }
        function0.invoke();
        throw new KotlinNothingValueException();
    }

    private static final long C(long j10, long j11, Function0 function0) {
        if (j11 == 1) {
            return j10;
        }
        if (j10 == 1) {
            return j11;
        }
        if (j10 == 0 || j11 == 0) {
            return 0L;
        }
        long j12 = j10 * j11;
        if (j12 / j11 == j10 && ((j10 != Long.MIN_VALUE || j11 != -1) && (j11 != Long.MIN_VALUE || j10 != -1))) {
            return j12;
        }
        function0.invoke();
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String D(CharSequence charSequence, int i10) {
        if (charSequence.length() <= i10) {
            return charSequence.toString();
        }
        return charSequence.subSequence(0, i10).toString() + "...";
    }

    /* JADX INFO: Access modifiers changed from: private */
    @ExperimentalTime
    public static final String j(Instant instant) throws IOException {
        int[] iArr;
        StringBuilder sb2 = new StringBuilder();
        UnboundLocalDateTime unboundLocalDateTimeA = UnboundLocalDateTime.f108906h.a(instant);
        int iG = unboundLocalDateTimeA.g();
        int i10 = 0;
        if (Math.abs(iG) < 1000) {
            StringBuilder sb3 = new StringBuilder();
            if (iG >= 0) {
                sb3.append(iG + 10000);
                Intrinsics.o(sb3.deleteCharAt(0), "deleteCharAt(...)");
            } else {
                sb3.append(iG - 10000);
                Intrinsics.o(sb3.deleteCharAt(1), "deleteCharAt(...)");
            }
            sb2.append((CharSequence) sb3);
        } else {
            if (iG >= 10000) {
                sb2.append('+');
            }
            sb2.append(iG);
        }
        sb2.append(org.objectweb.asm.signature.b.f117578c);
        k(sb2, sb2, unboundLocalDateTimeA.d());
        sb2.append(org.objectweb.asm.signature.b.f117578c);
        k(sb2, sb2, unboundLocalDateTimeA.a());
        sb2.append('T');
        k(sb2, sb2, unboundLocalDateTimeA.b());
        sb2.append(':');
        k(sb2, sb2, unboundLocalDateTimeA.c());
        sb2.append(':');
        k(sb2, sb2, unboundLocalDateTimeA.f());
        if (unboundLocalDateTimeA.e() != 0) {
            sb2.append(j.f116242a);
            while (true) {
                int iE = unboundLocalDateTimeA.e();
                iArr = f108885n;
                int i11 = i10 + 1;
                if (iE % iArr[i11] != 0) {
                    break;
                }
                i10 = i11;
            }
            int i12 = i10 - (i10 % 3);
            String strValueOf = String.valueOf((unboundLocalDateTimeA.e() / iArr[i12]) + iArr[9 - i12]);
            Intrinsics.n(strValueOf, "null cannot be cast to non-null type java.lang.String");
            String strSubstring = strValueOf.substring(1);
            Intrinsics.o(strSubstring, "substring(...)");
            sb2.append(strSubstring);
        }
        sb2.append('Z');
        return sb2.toString();
    }

    private static final void k(Appendable appendable, StringBuilder sb2, int i10) throws IOException {
        if (i10 < 10) {
            appendable.append('0');
        }
        sb2.append(i10);
    }

    private static final boolean l(Instant instant) {
        Intrinsics.p(instant, "<this>");
        return instant.compareTo(Instant.f108866c.e()) >= 0;
    }

    @SinceKotlin(version = "2.1")
    @InlineOnly
    @ExperimentalTime
    public static /* synthetic */ void m(Instant instant) {
    }

    private static final boolean n(Instant instant) {
        Intrinsics.p(instant, "<this>");
        return instant.compareTo(Instant.f108866c.f()) <= 0;
    }

    @SinceKotlin(version = "2.1")
    @InlineOnly
    @ExperimentalTime
    public static /* synthetic */ void o(Instant instant) {
    }

    public static final boolean p(int i10) {
        if ((i10 & 3) == 0) {
            return i10 % 100 != 0 || i10 % 400 == 0;
        }
        return false;
    }

    private static final int q(int i10, boolean z10) {
        return i10 != 2 ? (i10 == 4 || i10 == 6 || i10 == 9 || i10 == 11) ? 30 : 31 : z10 ? 29 : 28;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @ExperimentalTime
    public static final InstantParseResult r(CharSequence charSequence) {
        int i10;
        int i11;
        int i12;
        int iA;
        char cCharAt;
        char cCharAt2;
        if (charSequence.length() == 0) {
            return new InstantParseResult.Failure("An empty string is not a valid Instant", charSequence);
        }
        char cCharAt3 = charSequence.charAt(0);
        if (cCharAt3 == '+' || cCharAt3 == '-') {
            i10 = 1;
        } else {
            i10 = 0;
            cCharAt3 = ' ';
        }
        int iCharAt = 0;
        int i13 = i10;
        while (i13 < charSequence.length() && '0' <= (cCharAt2 = charSequence.charAt(i13)) && cCharAt2 < ':') {
            iCharAt = (iCharAt * 10) + (charSequence.charAt(i13) - '0');
            i13++;
        }
        int i14 = i13 - i10;
        if (i14 > 10) {
            return z(charSequence, y4.a("Expected at most 10 digits for the year number, got ", i14, " digits"));
        }
        if (i14 == 10 && Intrinsics.t(charSequence.charAt(i10), 50) >= 0) {
            return z(charSequence, y4.a("Expected at most 9 digits for the year number or year 1000000000, got ", i14, " digits"));
        }
        if (i14 < 4) {
            return z(charSequence, y4.a("The year number must be padded to 4 digits, got ", i14, " digits"));
        }
        if (cCharAt3 == '+' && i14 == 4) {
            return z(charSequence, "The '+' sign at the start is only valid for year numbers longer than 4 digits");
        }
        if (cCharAt3 == ' ' && i14 != 4) {
            return z(charSequence, "A '+' or '-' sign is required for year numbers longer than 4 digits");
        }
        if (cCharAt3 == '-') {
            iCharAt = -iCharAt;
        }
        int i15 = iCharAt;
        int i16 = i13 + 16;
        if (charSequence.length() < i16) {
            return z(charSequence, "The input string is too short");
        }
        InstantParseResult.Failure failureS = s(charSequence, "'-'", i13, new d());
        if (failureS != null) {
            return failureS;
        }
        InstantParseResult.Failure failureS2 = s(charSequence, "'-'", i13 + 3, new e());
        if (failureS2 != null) {
            return failureS2;
        }
        InstantParseResult.Failure failureS3 = s(charSequence, "'T' or 't'", i13 + 6, new f());
        if (failureS3 != null) {
            return failureS3;
        }
        InstantParseResult.Failure failureS4 = s(charSequence, "':'", i13 + 9, new g());
        if (failureS4 != null) {
            return failureS4;
        }
        InstantParseResult.Failure failureS5 = s(charSequence, "':'", i13 + 12, new h());
        if (failureS5 != null) {
            return failureS5;
        }
        for (int i17 : f108886o) {
            InstantParseResult.Failure failureS6 = s(charSequence, "an ASCII digit", i17 + i13, new i());
            if (failureS6 != null) {
                return failureS6;
            }
        }
        int iA2 = A(charSequence, i13 + 1);
        int iA3 = A(charSequence, i13 + 4);
        int iA4 = A(charSequence, i13 + 7);
        int iA5 = A(charSequence, i13 + 10);
        int iA6 = A(charSequence, i13 + 13);
        int i18 = i13 + 15;
        if (charSequence.charAt(i18) == '.') {
            i18 = i16;
            int iCharAt2 = 0;
            while (i18 < charSequence.length() && '0' <= (cCharAt = charSequence.charAt(i18)) && cCharAt < ':') {
                iCharAt2 = (iCharAt2 * 10) + (charSequence.charAt(i18) - '0');
                i18++;
            }
            int i19 = i18 - i16;
            if (1 > i19 || i19 >= 10) {
                return z(charSequence, y4.a("1..9 digits are supported for the fraction of the second, got ", i19, " digits"));
            }
            i11 = iCharAt2 * f108885n[9 - i19];
        } else {
            i11 = 0;
        }
        if (i18 >= charSequence.length()) {
            return z(charSequence, "The UTC offset at the end of the string is missing");
        }
        char cCharAt4 = charSequence.charAt(i18);
        if (cCharAt4 == '+' || cCharAt4 == '-') {
            int length = charSequence.length() - i18;
            if (length > 9) {
                return z(charSequence, android.support.v4.media.c.a(new StringBuilder("The UTC offset string \""), D(charSequence.subSequence(i18, charSequence.length()).toString(), 16), "\" is too long"));
            }
            if (length % 3 != 0) {
                return z(charSequence, "Invalid UTC offset string \"" + charSequence.subSequence(i18, charSequence.length()).toString() + '\"');
            }
            for (int i20 : f108887p) {
                int i21 = i18 + i20;
                if (i21 >= charSequence.length()) {
                    break;
                }
                if (charSequence.charAt(i21) != ':') {
                    StringBuilder sbA = o3.a("Expected ':' at index ", i21, ", got '");
                    sbA.append(charSequence.charAt(i21));
                    sbA.append('\'');
                    return z(charSequence, sbA.toString());
                }
            }
            int[] iArr = f108888q;
            int length2 = iArr.length;
            int i22 = 0;
            while (i22 < length2) {
                int i23 = iArr[i22] + i18;
                if (i23 >= charSequence.length()) {
                    break;
                }
                char cCharAt5 = charSequence.charAt(i23);
                int[] iArr2 = iArr;
                if ('0' > cCharAt5 || cCharAt5 >= ':') {
                    StringBuilder sbA2 = o3.a("Expected an ASCII digit at index ", i23, ", got '");
                    sbA2.append(charSequence.charAt(i23));
                    sbA2.append('\'');
                    return z(charSequence, sbA2.toString());
                }
                i22++;
                iArr = iArr2;
            }
            int iA7 = A(charSequence, i18 + 1);
            i12 = 3;
            int iA8 = length > 3 ? A(charSequence, i18 + 4) : 0;
            int iA9 = length > 6 ? A(charSequence, i18 + 7) : 0;
            if (iA8 > 59) {
                return z(charSequence, android.support.v4.media.a.a("Expected offset-minute-of-hour in 0..59, got ", iA8));
            }
            if (iA9 > 59) {
                return z(charSequence, android.support.v4.media.a.a("Expected offset-second-of-minute in 0..59, got ", iA9));
            }
            if (iA7 > 17 && (iA7 != 18 || iA8 != 0 || iA9 != 0)) {
                return z(charSequence, "Expected an offset in -18:00..+18:00, got " + charSequence.subSequence(i18, charSequence.length()).toString());
            }
            iA = (cCharAt4 == '-' ? -1 : 1) * androidx.compose.runtime.composer.gapbuffer.b.a(iA8, 60, iA7 * f108878g, iA9);
        } else {
            if (cCharAt4 != 'Z' && cCharAt4 != 'z') {
                return z(charSequence, "Expected the UTC offset at position " + i18 + ", got '" + cCharAt4 + '\'');
            }
            int i24 = i18 + 1;
            if (charSequence.length() != i24) {
                return z(charSequence, android.support.v4.media.a.a("Extra text after the instant at position ", i24));
            }
            iA = 0;
            i12 = 3;
        }
        if (1 > iA2 || iA2 >= 13) {
            return z(charSequence, android.support.v4.media.a.a("Expected a month number in 1..12, got ", iA2));
        }
        if (1 > iA3 || iA3 > q(iA2, p(i15))) {
            StringBuilder sbA3 = i1.a("Expected a valid day-of-month for month ", iA2, " of year ", i15, ", got ");
            sbA3.append(iA3);
            return z(charSequence, sbA3.toString());
        }
        if (iA4 > 23) {
            return z(charSequence, android.support.v4.media.a.a("Expected hour in 0..23, got ", iA4));
        }
        if (iA5 > 59) {
            return z(charSequence, android.support.v4.media.a.a("Expected minute-of-hour in 0..59, got ", iA5));
        }
        if (iA6 > 59) {
            return z(charSequence, android.support.v4.media.a.a("Expected second-of-minute in 0..59, got ", iA6));
        }
        UnboundLocalDateTime unboundLocalDateTime = new UnboundLocalDateTime(i15, iA2, iA3, iA4, iA5, iA6, i11);
        long jG = unboundLocalDateTime.g();
        long j10 = ((long) 365) * jG;
        long jD = (jG >= 0 ? ((jG + ((long) 399)) / ((long) 400)) + (((((long) i12) + jG) / ((long) 4)) - ((((long) 99) + jG) / ((long) 100))) + j10 : j10 - ((jG / ((long) (-400))) + ((jG / ((long) (-4))) - (jG / ((long) (-100)))))) + ((long) (((unboundLocalDateTime.d() * 367) - 362) / 12)) + ((long) (unboundLocalDateTime.a() - 1));
        if (unboundLocalDateTime.d() > 2) {
            jD = !p(unboundLocalDateTime.g()) ? jD - 2 : (-1) + jD;
        }
        return new InstantParseResult.Success((((jD - ((long) f108877f)) * ((long) f108881j)) + ((long) (((unboundLocalDateTime.c() * 60) + (unboundLocalDateTime.b() * f108878g)) + unboundLocalDateTime.f()))) - ((long) iA), unboundLocalDateTime.e());
    }

    private static final InstantParseResult.Failure s(CharSequence charSequence, String str, int i10, Function1<? super Character, Boolean> function1) {
        char cCharAt = charSequence.charAt(i10);
        if (((Boolean) function1.invoke(Character.valueOf(cCharAt))).booleanValue()) {
            return null;
        }
        return z(charSequence, "Expected " + str + ", but got '" + cCharAt + "' at position " + i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean t(char c10) {
        return c10 == '-';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean u(char c10) {
        return '0' <= c10 && c10 < ':';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean v(char c10) {
        return c10 == '-';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean w(char c10) {
        return c10 == 'T' || c10 == 't';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean x(char c10) {
        return c10 == ':';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean y(char c10) {
        return c10 == ':';
    }

    private static final InstantParseResult.Failure z(CharSequence charSequence, String str) {
        return new InstantParseResult.Failure(bc.a(androidx.camera.core.processing.util.e.a(str, " when parsing an Instant from \""), D(charSequence, 64), '\"'), charSequence);
    }
}