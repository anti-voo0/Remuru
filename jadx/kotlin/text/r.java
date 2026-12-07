package kotlin.text;

import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: StringNumberConversions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0010\u000e\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\n\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0001\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001d\u0010\u0006\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0015\u0010\t\u001a\u0004\u0018\u00010\b*\u00020\u0000H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u001d\u0010\u000b\u001a\u0004\u0018\u00010\b*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u0015\u0010\r\u001a\u0004\u0018\u00010\u0004*\u00020\u0000H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u0004*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0011*\u00020\u0000H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001d\u0010\u0014\u001a\u0004\u0018\u00010\u0011*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"", "", "n1", "(Ljava/lang/String;)Ljava/lang/Byte;", "", "radix", "o1", "(Ljava/lang/String;I)Ljava/lang/Byte;", "", "t1", "(Ljava/lang/String;)Ljava/lang/Short;", "u1", "(Ljava/lang/String;I)Ljava/lang/Short;", "p1", "(Ljava/lang/String;)Ljava/lang/Integer;", "q1", "(Ljava/lang/String;I)Ljava/lang/Integer;", "", "r1", "(Ljava/lang/String;)Ljava/lang/Long;", "s1", "(Ljava/lang/String;I)Ljava/lang/Long;", "input", "", "m1", "(Ljava/lang/String;)Ljava/lang/Void;", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/text/StringsKt")
public class r extends q {
    @qd.l
    public static final Void m1(@qd.l String input) {
        Intrinsics.p(input, "input");
        throw new NumberFormatException(a0.c.a("Invalid number format: '", input, '\''));
    }

    @qd.m
    @SinceKotlin(version = "1.1")
    public static final Byte n1(@qd.l String str) {
        Intrinsics.p(str, "<this>");
        return o1(str, 10);
    }

    @qd.m
    @SinceKotlin(version = "1.1")
    public static final Byte o1(@qd.l String str, int i10) {
        int iIntValue;
        Intrinsics.p(str, "<this>");
        Integer numQ1 = q1(str, i10);
        if (numQ1 == null || (iIntValue = numQ1.intValue()) < -128 || iIntValue > 127) {
            return null;
        }
        return Byte.valueOf((byte) iIntValue);
    }

    @qd.m
    @SinceKotlin(version = "1.1")
    public static Integer p1(@qd.l String str) {
        Intrinsics.p(str, "<this>");
        return q1(str, 10);
    }

    @qd.m
    @SinceKotlin(version = "1.1")
    public static Integer q1(@qd.l String str, int i10) {
        boolean z10;
        int i11;
        int i12;
        Intrinsics.p(str, "<this>");
        b.a(i10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i13 = 0;
        char cCharAt = str.charAt(0);
        int iT = Intrinsics.t(cCharAt, 48);
        int i14 = androidx.media3.common.z.f49223f;
        if (iT < 0) {
            i11 = 1;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z10 = false;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                i14 = Integer.MIN_VALUE;
                z10 = true;
            }
        } else {
            z10 = false;
            i11 = 0;
        }
        int i15 = -59652323;
        while (i11 < length) {
            int iDigit = Character.digit((int) str.charAt(i11), i10);
            if (iDigit < 0) {
                return null;
            }
            if ((i13 < i15 && (i15 != -59652323 || i13 < (i15 = i14 / i10))) || (i12 = i13 * i10) < i14 + iDigit) {
                return null;
            }
            i13 = i12 - iDigit;
            i11++;
        }
        return z10 ? Integer.valueOf(i13) : Integer.valueOf(-i13);
    }

    @qd.m
    @SinceKotlin(version = "1.1")
    public static Long r1(@qd.l String str) {
        Intrinsics.p(str, "<this>");
        return s1(str, 10);
    }

    @qd.m
    @SinceKotlin(version = "1.1")
    public static final Long s1(@qd.l String str, int i10) {
        boolean z10;
        Intrinsics.p(str, "<this>");
        b.a(i10);
        int length = str.length();
        Long l10 = null;
        if (length == 0) {
            return null;
        }
        int i11 = 0;
        char cCharAt = str.charAt(0);
        int iT = Intrinsics.t(cCharAt, 48);
        long j10 = androidx.media3.common.z.f49203b;
        if (iT < 0) {
            z10 = true;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z10 = false;
                i11 = 1;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                j10 = Long.MIN_VALUE;
                i11 = 1;
            }
        } else {
            z10 = false;
        }
        long j11 = 0;
        long j12 = -256204778801521550L;
        while (i11 < length) {
            int iDigit = Character.digit((int) str.charAt(i11), i10);
            if (iDigit < 0) {
                return l10;
            }
            if (j11 < j12) {
                if (j12 != -256204778801521550L) {
                    return l10;
                }
                j12 = j10 / ((long) i10);
                if (j11 < j12) {
                    return l10;
                }
            }
            Long l11 = l10;
            int i12 = i11;
            long j13 = j11 * ((long) i10);
            long j14 = iDigit;
            if (j13 < j10 + j14) {
                return l11;
            }
            j11 = j13 - j14;
            i11 = i12 + 1;
            l10 = l11;
        }
        return z10 ? Long.valueOf(j11) : Long.valueOf(-j11);
    }

    @qd.m
    @SinceKotlin(version = "1.1")
    public static final Short t1(@qd.l String str) {
        Intrinsics.p(str, "<this>");
        return u1(str, 10);
    }

    @qd.m
    @SinceKotlin(version = "1.1")
    public static final Short u1(@qd.l String str, int i10) {
        int iIntValue;
        Intrinsics.p(str, "<this>");
        Integer numQ1 = q1(str, i10);
        if (numQ1 == null || (iIntValue = numQ1.intValue()) < -32768 || iIntValue > 32767) {
            return null;
        }
        return Short.valueOf((short) iIntValue);
    }
}