package kotlin.text;

import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.UnsignedKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UStrings.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b#\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\n\u001a\u00020\u0003*\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u001b\u0010\r\u001a\u00020\u0003*\u00020\f2\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u0013\u0010\u000f\u001a\u00020\u0000*\u00020\u0003H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001b\u0010\u0011\u001a\u00020\u0000*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0013\u0010\u0013\u001a\u00020\u0006*\u00020\u0003H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001b\u0010\u0015\u001a\u00020\u0006*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0013\u0010\u0017\u001a\u00020\t*\u00020\u0003H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001b\u0010\u0019\u001a\u00020\t*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0013\u0010\u001b\u001a\u00020\f*\u00020\u0003H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001b\u0010\u001d\u001a\u00020\f*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0015\u0010\u001f\u001a\u0004\u0018\u00010\u0000*\u00020\u0003H\u0007¢\u0006\u0004\b\u001f\u0010 \u001a\u001d\u0010!\u001a\u0004\u0018\u00010\u0000*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b!\u0010\"\u001a\u0015\u0010#\u001a\u0004\u0018\u00010\u0006*\u00020\u0003H\u0007¢\u0006\u0004\b#\u0010$\u001a\u001d\u0010%\u001a\u0004\u0018\u00010\u0006*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b%\u0010&\u001a\u0015\u0010'\u001a\u0004\u0018\u00010\t*\u00020\u0003H\u0007¢\u0006\u0004\b'\u0010(\u001a\u001d\u0010)\u001a\u0004\u0018\u00010\t*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b)\u0010*\u001a\u0015\u0010+\u001a\u0004\u0018\u00010\f*\u00020\u0003H\u0007¢\u0006\u0004\b+\u0010,\u001a\u001d\u0010-\u001a\u0004\u0018\u00010\f*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lkotlin/UByte;", "", "radix", "", "b", "(BI)Ljava/lang/String;", "Lkotlin/UShort;", "d", "(SI)Ljava/lang/String;", "Lkotlin/UInt;", "c", "(II)Ljava/lang/String;", "Lkotlin/ULong;", "a", "(JI)Ljava/lang/String;", "e", "(Ljava/lang/String;)B", "f", "(Ljava/lang/String;I)B", "q", "(Ljava/lang/String;)S", "r", "(Ljava/lang/String;I)S", "i", "(Ljava/lang/String;)I", "j", "(Ljava/lang/String;I)I", "m", "(Ljava/lang/String;)J", "n", "(Ljava/lang/String;I)J", "g", "(Ljava/lang/String;)Lkotlin/UByte;", "h", "(Ljava/lang/String;I)Lkotlin/UByte;", "s", "(Ljava/lang/String;)Lkotlin/UShort;", "t", "(Ljava/lang/String;I)Lkotlin/UShort;", "k", "(Ljava/lang/String;)Lkotlin/UInt;", "l", "(Ljava/lang/String;I)Lkotlin/UInt;", "o", "(Ljava/lang/String;)Lkotlin/ULong;", "p", "(Ljava/lang/String;I)Lkotlin/ULong;", "kotlin-stdlib"}, k = 2, mv = {2, 2, 0}, xi = 48)
@JvmName(name = "UStringsKt")
public final class UStringsKt {
    @SinceKotlin(version = "1.5")
    @qd.l
    public static final String a(long j10, int i10) {
        b.a(i10);
        return UnsignedKt.t(j10, i10);
    }

    @SinceKotlin(version = "1.5")
    @qd.l
    public static final String b(byte b10, int i10) {
        b.a(i10);
        String string = Integer.toString(b10 & 255, i10);
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    @SinceKotlin(version = "1.5")
    @qd.l
    public static final String c(int i10, int i11) {
        b.a(i11);
        return UnsignedKt.t(((long) i10) & 4294967295L, i11);
    }

    @SinceKotlin(version = "1.5")
    @qd.l
    public static final String d(short s10, int i10) {
        b.a(i10);
        String string = Integer.toString(s10 & 65535, i10);
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    @SinceKotlin(version = "1.5")
    public static final byte e(@qd.l String str) {
        Intrinsics.p(str, "<this>");
        UByte uByteG = g(str);
        if (uByteG != null) {
            return uByteG.h0();
        }
        r.m1(str);
        throw null;
    }

    @SinceKotlin(version = "1.5")
    public static final byte f(@qd.l String str, int i10) {
        Intrinsics.p(str, "<this>");
        UByte uByteH = h(str, i10);
        if (uByteH != null) {
            return uByteH.h0();
        }
        r.m1(str);
        throw null;
    }

    @qd.m
    @SinceKotlin(version = "1.5")
    public static final UByte g(@qd.l String str) {
        Intrinsics.p(str, "<this>");
        return h(str, 10);
    }

    @qd.m
    @SinceKotlin(version = "1.5")
    public static final UByte h(@qd.l String str, int i10) {
        Intrinsics.p(str, "<this>");
        UInt uIntL = l(str, i10);
        if (uIntL == null) {
            return null;
        }
        int iJ0 = uIntL.j0();
        if (Integer.compareUnsigned(iJ0, 255) > 0) {
            return null;
        }
        byte b10 = (byte) iJ0;
        UByte.h(b10);
        return UByte.b(b10);
    }

    @SinceKotlin(version = "1.5")
    public static final int i(@qd.l String str) {
        Intrinsics.p(str, "<this>");
        UInt uIntK = k(str);
        if (uIntK != null) {
            return uIntK.j0();
        }
        r.m1(str);
        throw null;
    }

    @SinceKotlin(version = "1.5")
    public static final int j(@qd.l String str, int i10) {
        Intrinsics.p(str, "<this>");
        UInt uIntL = l(str, i10);
        if (uIntL != null) {
            return uIntL.j0();
        }
        r.m1(str);
        throw null;
    }

    @qd.m
    @SinceKotlin(version = "1.5")
    public static final UInt k(@qd.l String str) {
        Intrinsics.p(str, "<this>");
        return l(str, 10);
    }

    @qd.m
    @SinceKotlin(version = "1.5")
    public static final UInt l(@qd.l String str, int i10) {
        int i11;
        Intrinsics.p(str, "<this>");
        b.a(i10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i12 = 0;
        char cCharAt = str.charAt(0);
        if (Intrinsics.t(cCharAt, 48) < 0) {
            i11 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        } else {
            i11 = 0;
        }
        UInt.h(i10);
        int iDivideUnsigned = 119304647;
        while (i11 < length) {
            int iDigit = Character.digit((int) str.charAt(i11), i10);
            if (iDigit < 0) {
                return null;
            }
            if (Integer.compareUnsigned(i12, iDivideUnsigned) > 0) {
                if (iDivideUnsigned == 119304647) {
                    iDivideUnsigned = Integer.divideUnsigned(-1, i10);
                    if (Integer.compareUnsigned(i12, iDivideUnsigned) > 0) {
                    }
                }
                return null;
            }
            int i13 = i12 * i10;
            int i14 = iDigit + i13;
            if (Integer.compareUnsigned(i14, i13) < 0) {
                return null;
            }
            i11++;
            i12 = i14;
        }
        return UInt.b(i12);
    }

    @SinceKotlin(version = "1.5")
    public static final long m(@qd.l String str) {
        Intrinsics.p(str, "<this>");
        ULong uLongO = o(str);
        if (uLongO != null) {
            return uLongO.j0();
        }
        r.m1(str);
        throw null;
    }

    @SinceKotlin(version = "1.5")
    public static final long n(@qd.l String str, int i10) {
        Intrinsics.p(str, "<this>");
        ULong uLongP = p(str, i10);
        if (uLongP != null) {
            return uLongP.j0();
        }
        r.m1(str);
        throw null;
    }

    @qd.m
    @SinceKotlin(version = "1.5")
    public static final ULong o(@qd.l String str) {
        Intrinsics.p(str, "<this>");
        return p(str, 10);
    }

    @qd.m
    @SinceKotlin(version = "1.5")
    public static final ULong p(@qd.l String str, int i10) {
        Intrinsics.p(str, "<this>");
        b.a(i10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i11 = 0;
        char cCharAt = str.charAt(0);
        if (Intrinsics.t(cCharAt, 48) < 0) {
            i11 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        }
        long j10 = i10;
        ULong.h(j10);
        long j11 = 0;
        long jDivideUnsigned = 512409557603043100L;
        while (i11 < length) {
            int iDigit = Character.digit((int) str.charAt(i11), i10);
            if (iDigit < 0) {
                return null;
            }
            if (Long.compareUnsigned(j11, jDivideUnsigned) > 0) {
                if (jDivideUnsigned == 512409557603043100L) {
                    jDivideUnsigned = Long.divideUnsigned(-1L, j10);
                    if (Long.compareUnsigned(j11, jDivideUnsigned) > 0) {
                    }
                }
                return null;
            }
            long j12 = j11 * j10;
            UInt.h(iDigit);
            long j13 = (((long) iDigit) & 4294967295L) + j12;
            if (Long.compareUnsigned(j13, j12) < 0) {
                return null;
            }
            i11++;
            j11 = j13;
        }
        return ULong.b(j11);
    }

    @SinceKotlin(version = "1.5")
    public static final short q(@qd.l String str) {
        Intrinsics.p(str, "<this>");
        UShort uShortS = s(str);
        if (uShortS != null) {
            return uShortS.h0();
        }
        r.m1(str);
        throw null;
    }

    @SinceKotlin(version = "1.5")
    public static final short r(@qd.l String str, int i10) {
        Intrinsics.p(str, "<this>");
        UShort uShortT = t(str, i10);
        if (uShortT != null) {
            return uShortT.h0();
        }
        r.m1(str);
        throw null;
    }

    @qd.m
    @SinceKotlin(version = "1.5")
    public static final UShort s(@qd.l String str) {
        Intrinsics.p(str, "<this>");
        return t(str, 10);
    }

    @qd.m
    @SinceKotlin(version = "1.5")
    public static final UShort t(@qd.l String str, int i10) {
        Intrinsics.p(str, "<this>");
        UInt uIntL = l(str, i10);
        if (uIntL == null) {
            return null;
        }
        int iJ0 = uIntL.j0();
        if (Integer.compareUnsigned(iJ0, 65535) > 0) {
            return null;
        }
        short s10 = (short) iJ0;
        UShort.h(s10);
        return UShort.b(s10);
    }
}