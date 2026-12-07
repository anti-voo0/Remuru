package kotlin.text;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.internal.InlineOnly;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: StringNumberConversionsJVM.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0010\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\f\n\u0002\b\r\u001a\u001c\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001c\u0010\u0007\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b\u0007\u0010\b\u001a\u001c\u0010\t\u001a\u00020\u0003*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b\t\u0010\n\u001a\u001c\u0010\f\u001a\u00020\u0003*\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b\f\u0010\r\u001a\u0016\u0010\u000f\u001a\u00020\u000e*\u0004\u0018\u00010\u0003H\u0087\b¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0014\u0010\u0011\u001a\u00020\u0000*\u00020\u0003H\u0087\b¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001c\u0010\u0013\u001a\u00020\u0000*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0014\u0010\u0015\u001a\u00020\u0006*\u00020\u0003H\u0087\b¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001c\u0010\u0017\u001a\u00020\u0006*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0014\u0010\u0019\u001a\u00020\u0001*\u00020\u0003H\u0087\b¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001c\u0010\u001b\u001a\u00020\u0001*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0014\u0010\u001d\u001a\u00020\u000b*\u00020\u0003H\u0087\b¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001c\u0010\u001f\u001a\u00020\u000b*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b\u001f\u0010 \u001a\u0014\u0010\"\u001a\u00020!*\u00020\u0003H\u0087\b¢\u0006\u0004\b\"\u0010#\u001a\u0014\u0010%\u001a\u00020$*\u00020\u0003H\u0087\b¢\u0006\u0004\b%\u0010&\u001a\u0015\u0010'\u001a\u0004\u0018\u00010!*\u00020\u0003H\u0007¢\u0006\u0004\b'\u0010(\u001a\u0015\u0010)\u001a\u0004\u0018\u00010$*\u00020\u0003H\u0007¢\u0006\u0004\b)\u0010*\u001a\u0014\u0010,\u001a\u00020+*\u00020\u0003H\u0087\b¢\u0006\u0004\b,\u0010-\u001a\u001c\u0010.\u001a\u00020+*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b.\u0010/\u001a\u0015\u00100\u001a\u0004\u0018\u00010+*\u00020\u0003H\u0007¢\u0006\u0004\b0\u0010-\u001a\u001d\u00101\u001a\u0004\u0018\u00010+*\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b1\u0010/\u001a\u0014\u00103\u001a\u000202*\u00020\u0003H\u0087\b¢\u0006\u0004\b3\u00104\u001a\u001c\u00107\u001a\u000202*\u00020\u00032\u0006\u00106\u001a\u000205H\u0087\b¢\u0006\u0004\b7\u00108\u001a\u0015\u00109\u001a\u0004\u0018\u000102*\u00020\u0003H\u0007¢\u0006\u0004\b9\u00104\u001a\u001d\u0010:\u001a\u0004\u0018\u000102*\u00020\u00032\u0006\u00106\u001a\u000205H\u0007¢\u0006\u0004\b:\u00108\u001a4\u0010?\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010;2\u0006\u0010<\u001a\u00020\u00032\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000=H\u0082\b¢\u0006\u0004\b?\u0010@\u001a\u0017\u0010B\u001a\u00020\u000e2\u0006\u0010A\u001a\u00020\u0003H\u0002¢\u0006\u0004\bB\u0010\u0010\u001a\"\u0010E\u001a\u0004\u0018\u00010\u00032\u0006\u0010C\u001a\u00020\u00012\u0006\u0010D\u001a\u00020\u0001H\u0083\b¢\u0006\u0004\bE\u0010\n\u001a\u0014\u0010G\u001a\u00020\u000e*\u00020FH\u0083\b¢\u0006\u0004\bG\u0010H\u001a\u0014\u0010I\u001a\u00020\u000e*\u00020FH\u0083\b¢\u0006\u0004\bI\u0010H\u001a\u0014\u0010J\u001a\u00020\u0001*\u00020FH\u0083\b¢\u0006\u0004\bJ\u0010K\u001a8\u0010M\u001a\u00020\u0001*\u00020\u00032\u0006\u0010C\u001a\u00020\u00012\u0006\u0010D\u001a\u00020\u00012\u0012\u0010L\u001a\u000e\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020\u000e0=H\u0083\b¢\u0006\u0004\bM\u0010N\u001a8\u0010O\u001a\u00020\u0001*\u00020\u00032\u0006\u0010C\u001a\u00020\u00012\u0006\u0010D\u001a\u00020\u00012\u0012\u0010L\u001a\u000e\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020\u000e0=H\u0083\b¢\u0006\u0004\bO\u0010N\u001a@\u0010Q\u001a\u00020\u0001*\u00020\u00032\u0006\u0010C\u001a\u00020\u00012\u0006\u0010D\u001a\u00020\u00012\u0006\u0010P\u001a\u00020\u000e2\u0012\u0010L\u001a\u000e\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020\u000e0=H\u0083\b¢\u0006\u0004\bQ\u0010R¨\u0006S"}, d2 = {"", "", "radix", "", "i1", "(BI)Ljava/lang/String;", "", "l1", "(SI)Ljava/lang/String;", "j1", "(II)Ljava/lang/String;", "", "k1", "(JI)Ljava/lang/String;", "", "V0", "(Ljava/lang/String;)Z", "W0", "(Ljava/lang/String;)B", "X0", "(Ljava/lang/String;I)B", "g1", "(Ljava/lang/String;)S", "h1", "(Ljava/lang/String;I)S", "c1", "(Ljava/lang/String;)I", "d1", "(Ljava/lang/String;I)I", "e1", "(Ljava/lang/String;)J", "f1", "(Ljava/lang/String;I)J", "", "a1", "(Ljava/lang/String;)F", "", "Y0", "(Ljava/lang/String;)D", "b1", "(Ljava/lang/String;)Ljava/lang/Float;", "Z0", "(Ljava/lang/String;)Ljava/lang/Double;", "Ljava/math/BigInteger;", "R0", "(Ljava/lang/String;)Ljava/math/BigInteger;", "S0", "(Ljava/lang/String;I)Ljava/math/BigInteger;", "T0", "U0", "Ljava/math/BigDecimal;", "N0", "(Ljava/lang/String;)Ljava/math/BigDecimal;", "Ljava/math/MathContext;", "mathContext", "O0", "(Ljava/lang/String;Ljava/math/MathContext;)Ljava/math/BigDecimal;", "P0", "Q0", "T", "str", "Lkotlin/Function1;", "parse", "M0", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "s", "L0", "start", "endInclusive", "I0", "", "J0", "(C)Z", "K0", "G0", "(C)I", "predicate", "F0", "(Ljava/lang/String;IILkotlin/jvm/functions/Function1;)I", "H0", "hexFormat", "E0", "(Ljava/lang/String;IIZLkotlin/jvm/functions/Function1;)I", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/text/StringsKt")
@SourceDebugExtension({"SMAP\nStringNumberConversionsJVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StringNumberConversionsJVM.kt\nkotlin/text/StringsKt__StringNumberConversionsJVMKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,512:1\n267#1,7:513\n267#1,7:520\n267#1,7:527\n267#1,7:534\n1#2:541\n*S KotlinDebug\n*F\n+ 1 StringNumberConversionsJVM.kt\nkotlin/text/StringsKt__StringNumberConversionsJVMKt\n*L\n166#1:513,7\n173#1:520,7\n253#1:527,7\n264#1:534,7\n*E\n"})
class q extends p {
    @InlineOnly
    private static final int E0(String str, int i10, int i11, boolean z10, Function1<? super Character, Boolean> function1) {
        boolean z11;
        int i12 = i10;
        while (i12 <= i11 && ((Boolean) function1.invoke(Character.valueOf(str.charAt(i12)))).booleanValue()) {
            i12++;
        }
        boolean z12 = i10 != i12;
        if (i12 > i11) {
            if (z10) {
                return -1;
            }
            return i12;
        }
        if (str.charAt(i12) == '.') {
            int i13 = i12 + 1;
            int i14 = i13;
            while (i14 <= i11 && ((Boolean) function1.invoke(Character.valueOf(str.charAt(i14)))).booleanValue()) {
                i14++;
            }
            z11 = i13 != i14;
            i12 = i14;
        } else {
            z11 = false;
        }
        if (z12 || z11) {
            return i12;
        }
        if (z10) {
            return -1;
        }
        String str2 = i11 == i12 + 2 ? "NaN" : i11 == i12 + 7 ? "Infinity" : null;
        if (str2 != null && StringsKt__StringsKt.F3(str, str2, i12, false) == i12) {
            return i11 + 1;
        }
        return -1;
    }

    @InlineOnly
    private static final int F0(String str, int i10, int i11, Function1<? super Character, Boolean> function1) {
        while (i10 <= i11 && ((Boolean) function1.invoke(Character.valueOf(str.charAt(i10)))).booleanValue()) {
            i10++;
        }
        return i10;
    }

    @InlineOnly
    private static final int G0(char c10) {
        return c10 | ' ';
    }

    @InlineOnly
    private static final int H0(String str, int i10, int i11, Function1<? super Character, Boolean> function1) {
        while (i11 > i10 && ((Boolean) function1.invoke(Character.valueOf(str.charAt(i11)))).booleanValue()) {
            i11--;
        }
        return i11;
    }

    @InlineOnly
    private static final String I0(int i10, int i11) {
        if (i11 == i10 + 2) {
            return "NaN";
        }
        if (i11 == i10 + 7) {
            return "Infinity";
        }
        return null;
    }

    @InlineOnly
    private static final boolean J0(char c10) {
        return ((c10 + 65488) & 65535) < 10;
    }

    @InlineOnly
    private static final boolean K0(char c10) {
        return (((c10 | ' ') + (-97)) & 65535) < 6;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final boolean L0(String str) {
        char c10;
        boolean z10;
        boolean z11;
        int i10;
        boolean z12;
        boolean z13;
        boolean z14 = true;
        int length = str.length() - 1;
        int i11 = 0;
        while (true) {
            c10 = ' ';
            if (i11 > length || str.charAt(i11) > ' ') {
                break;
            }
            i11++;
        }
        if (i11 > length) {
            return false;
        }
        while (length > i11 && str.charAt(length) <= ' ') {
            length--;
        }
        if (str.charAt(i11) == '+' || str.charAt(i11) == '-') {
            i11++;
        }
        if (i11 > length) {
            return false;
        }
        if (str.charAt(i11) != '0') {
            z10 = true;
            z11 = false;
        } else {
            int i12 = i11 + 1;
            if (i12 > length) {
                return true;
            }
            if ((str.charAt(i12) | ' ') == 120) {
                int i13 = i11 + 2;
                int i14 = i13;
                while (true) {
                    if (i14 > length) {
                        z10 = z14;
                        break;
                    }
                    z10 = z14;
                    if (((str.charAt(i14) - '0') & 65535) >= 10 && (((r15 | ' ') - 97) & 65535) >= 6) {
                        break;
                    }
                    i14++;
                    z14 = z10;
                }
                boolean z15 = i13 != i14 ? z10 : false;
                if (i14 <= length) {
                    if (str.charAt(i14) == '.') {
                        int i15 = i14 + 1;
                        int i16 = i15;
                        while (i16 <= length) {
                            char c11 = c10;
                            if (((str.charAt(i16) - '0') & 65535) >= 10 && (((r15 | ' ') - 97) & 65535) >= 6) {
                                break;
                            }
                            i16++;
                            c10 = c11;
                        }
                        z13 = i15 != i16 ? z10 : false;
                        i14 = i16;
                    } else {
                        z13 = false;
                    }
                    if (z15 || z13) {
                        i11 = i14;
                    }
                    if (i11 != -1 || i11 > length) {
                        return false;
                    }
                    z11 = z10;
                }
                i11 = -1;
                if (i11 != -1) {
                }
                return false;
            }
        }
        if (!z11) {
            int i17 = i11;
            while (i17 <= length && ((str.charAt(i17) - '0') & 65535) < 10) {
                i17++;
            }
            boolean z16 = i11 != i17 ? z10 : false;
            if (i17 > length) {
                i11 = i17;
            } else {
                if (str.charAt(i17) == '.') {
                    int i18 = i17 + 1;
                    i10 = i18;
                    while (i10 <= length && ((str.charAt(i10) - '0') & 65535) < 10) {
                        i10++;
                    }
                    if (i18 != i10) {
                        z12 = z10;
                    }
                    if (!z16 || z12) {
                        i11 = i10;
                    } else {
                        String str2 = length == i10 + 2 ? "NaN" : length == i10 + 7 ? "Infinity" : null;
                        i11 = (str2 != null && StringsKt__StringsKt.F3(str, str2, i10, false) == i10) ? length + 1 : -1;
                    }
                } else {
                    i10 = i17;
                }
                z12 = false;
                if (z16) {
                    i11 = i10;
                }
            }
            if (i11 == -1) {
                return false;
            }
            if (i11 > length) {
                return z10;
            }
        }
        int i19 = i11 + 1;
        int iCharAt = str.charAt(i11) | ' ';
        if (iCharAt != (z11 ? org.objectweb.asm.w.Y1 : 101)) {
            if (z11 || (!(iCharAt == 102 || iCharAt == 100) || i19 <= length)) {
                return false;
            }
            return z10;
        }
        if (i19 > length) {
            return false;
        }
        if ((str.charAt(i19) == '+' || str.charAt(i19) == '-') && (i19 = i11 + 2) > length) {
            return false;
        }
        while (i19 <= length && ((str.charAt(i19) - '0') & 65535) < 10) {
            i19++;
        }
        if (i19 > length) {
            return z10;
        }
        if (i19 != length) {
            return false;
        }
        int iCharAt2 = str.charAt(i19) | ' ';
        if (iCharAt2 == 102 || iCharAt2 == 100) {
            return z10;
        }
        return false;
    }

    private static final <T> T M0(String str, Function1<? super String, ? extends T> function1) {
        try {
            if (L0(str)) {
                return (T) function1.invoke(str);
            }
        } catch (NumberFormatException unused) {
        }
        return null;
    }

    @SinceKotlin(version = "1.2")
    @InlineOnly
    private static final BigDecimal N0(String str) {
        Intrinsics.p(str, "<this>");
        return new BigDecimal(str);
    }

    @SinceKotlin(version = "1.2")
    @InlineOnly
    private static final BigDecimal O0(String str, MathContext mathContext) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(mathContext, "mathContext");
        return new BigDecimal(str, mathContext);
    }

    @qd.m
    @SinceKotlin(version = "1.2")
    public static final BigDecimal P0(@qd.l String str) {
        Intrinsics.p(str, "<this>");
        try {
            if (L0(str)) {
                return new BigDecimal(str);
            }
        } catch (NumberFormatException unused) {
        }
        return null;
    }

    @qd.m
    @SinceKotlin(version = "1.2")
    public static final BigDecimal Q0(@qd.l String str, @qd.l MathContext mathContext) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(mathContext, "mathContext");
        try {
            if (L0(str)) {
                return new BigDecimal(str, mathContext);
            }
        } catch (NumberFormatException unused) {
        }
        return null;
    }

    @SinceKotlin(version = "1.2")
    @InlineOnly
    private static final BigInteger R0(String str) {
        Intrinsics.p(str, "<this>");
        return new BigInteger(str);
    }

    @SinceKotlin(version = "1.2")
    @InlineOnly
    private static final BigInteger S0(String str, int i10) {
        Intrinsics.p(str, "<this>");
        b.a(i10);
        return new BigInteger(str, i10);
    }

    @qd.m
    @SinceKotlin(version = "1.2")
    public static final BigInteger T0(@qd.l String str) {
        Intrinsics.p(str, "<this>");
        return U0(str, 10);
    }

    @qd.m
    @SinceKotlin(version = "1.2")
    public static final BigInteger U0(@qd.l String str, int i10) {
        Intrinsics.p(str, "<this>");
        b.a(i10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        if (length != 1) {
            for (int i11 = str.charAt(0) == '-' ? 1 : 0; i11 < length; i11++) {
                if (Character.digit((int) str.charAt(i11), i10) < 0) {
                    return null;
                }
            }
        } else if (Character.digit((int) str.charAt(0), i10) < 0) {
            return null;
        }
        b.a(i10);
        return new BigInteger(str, i10);
    }

    @SinceKotlin(version = "1.4")
    @InlineOnly
    private static final boolean V0(String str) {
        return Boolean.parseBoolean(str);
    }

    @InlineOnly
    private static final byte W0(String str) {
        Intrinsics.p(str, "<this>");
        return Byte.parseByte(str);
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final byte X0(String str, int i10) {
        Intrinsics.p(str, "<this>");
        b.a(i10);
        return Byte.parseByte(str, i10);
    }

    @InlineOnly
    private static final double Y0(String str) {
        Intrinsics.p(str, "<this>");
        return Double.parseDouble(str);
    }

    @qd.m
    @SinceKotlin(version = "1.1")
    public static Double Z0(@qd.l String str) {
        Intrinsics.p(str, "<this>");
        try {
            if (L0(str)) {
                return Double.valueOf(Double.parseDouble(str));
            }
        } catch (NumberFormatException unused) {
        }
        return null;
    }

    @InlineOnly
    private static final float a1(String str) {
        Intrinsics.p(str, "<this>");
        return Float.parseFloat(str);
    }

    @qd.m
    @SinceKotlin(version = "1.1")
    public static final Float b1(@qd.l String str) {
        Intrinsics.p(str, "<this>");
        try {
            if (L0(str)) {
                return Float.valueOf(Float.parseFloat(str));
            }
        } catch (NumberFormatException unused) {
        }
        return null;
    }

    @InlineOnly
    private static final int c1(String str) {
        Intrinsics.p(str, "<this>");
        return Integer.parseInt(str);
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final int d1(String str, int i10) {
        Intrinsics.p(str, "<this>");
        b.a(i10);
        return Integer.parseInt(str, i10);
    }

    @InlineOnly
    private static final long e1(String str) {
        Intrinsics.p(str, "<this>");
        return Long.parseLong(str);
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final long f1(String str, int i10) {
        Intrinsics.p(str, "<this>");
        b.a(i10);
        return Long.parseLong(str, i10);
    }

    @InlineOnly
    private static final short g1(String str) {
        Intrinsics.p(str, "<this>");
        return Short.parseShort(str);
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final short h1(String str, int i10) {
        Intrinsics.p(str, "<this>");
        b.a(i10);
        return Short.parseShort(str, i10);
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final String i1(byte b10, int i10) {
        b.a(i10);
        String string = Integer.toString(b10, i10);
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final String j1(int i10, int i11) {
        b.a(i11);
        String string = Integer.toString(i10, i11);
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final String k1(long j10, int i10) {
        b.a(i10);
        String string = Long.toString(j10, i10);
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final String l1(short s10, int i10) {
        b.a(i10);
        String string = Integer.toString(s10, i10);
        Intrinsics.o(string, "toString(...)");
        return string;
    }
}