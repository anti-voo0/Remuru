package kotlin.text;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Comparator;
import java.util.SortedSet;
import java.util.TreeSet;
import kotlin.Deprecated;
import kotlin.DeprecatedSinceKotlin;
import kotlin.Metadata;
import kotlin.OverloadResolutionByLambdaReturnType;
import kotlin.ReplaceWith;
import kotlin.SinceKotlin;
import kotlin.internal.InlineOnly;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: _StringsJvm.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0010\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001c\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003*\u00020\u0000H\u0007¢\u0006\u0004\b\t\u0010\n\u001a=\u0010\u000f\u001a\u0004\u0018\u00010\u0003\"\u000e\b\u0000\u0010\f*\b\u0012\u0004\u0012\u00028\u00000\u000b*\u00020\u00002\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\rH\u0087\bø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a1\u0010\u0014\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u001a\u0010\u0013\u001a\u0016\u0012\u0006\b\u0000\u0012\u00020\u00030\u0011j\n\u0012\u0006\b\u0000\u0012\u00020\u0003`\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0003*\u00020\u0000H\u0007¢\u0006\u0004\b\u0016\u0010\n\u001a=\u0010\u0017\u001a\u0004\u0018\u00010\u0003\"\u000e\b\u0000\u0010\f*\b\u0012\u0004\u0012\u00028\u00000\u000b*\u00020\u00002\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\rH\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0010\u001a1\u0010\u0018\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u001a\u0010\u0013\u001a\u0016\u0012\u0006\b\u0000\u0012\u00020\u00030\u0011j\n\u0012\u0006\b\u0000\u0012\u00020\u0003`\u0012H\u0007¢\u0006\u0004\b\u0018\u0010\u0015\u001a+\u0010\u001a\u001a\u00020\u0019*\u00020\u00002\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00190\rH\u0087\bø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a+\u0010\u001d\u001a\u00020\u001c*\u00020\u00002\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001c0\rH\u0087\bø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001f"}, d2 = {"", "", "index", "", "t6", "(Ljava/lang/CharSequence;I)C", "Ljava/util/SortedSet;", "C6", "(Ljava/lang/CharSequence;)Ljava/util/SortedSet;", "u6", "(Ljava/lang/CharSequence;)Ljava/lang/Character;", "", "R", "Lkotlin/Function1;", "selector", "v6", "(Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/Character;", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "comparator", "w6", "(Ljava/lang/CharSequence;Ljava/util/Comparator;)Ljava/lang/Character;", "x6", "y6", "z6", "Ljava/math/BigDecimal;", "A6", "(Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/math/BigDecimal;", "Ljava/math/BigInteger;", "B6", "(Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/math/BigInteger;", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/text/StringsKt")
@SourceDebugExtension({"SMAP\n_StringsJvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _StringsJvm.kt\nkotlin/text/StringsKt___StringsJvmKt\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,108:1\n1260#2,14:109\n1584#2,14:123\n*S KotlinDebug\n*F\n+ 1 _StringsJvm.kt\nkotlin/text/StringsKt___StringsJvmKt\n*L\n45#1:109,14\n66#1:123,14\n*E\n"})
class z extends StringsKt__StringsKt {
    @SinceKotlin(version = "1.4")
    @InlineOnly
    @JvmName(name = "sumOfBigDecimal")
    @OverloadResolutionByLambdaReturnType
    private static final BigDecimal A6(CharSequence charSequence, Function1<? super Character, ? extends BigDecimal> selector) {
        Intrinsics.p(charSequence, "<this>");
        Intrinsics.p(selector, "selector");
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(0L);
        Intrinsics.o(bigDecimalValueOf, "valueOf(...)");
        for (int i10 = 0; i10 < charSequence.length(); i10++) {
            bigDecimalValueOf = bigDecimalValueOf.add((BigDecimal) y.a(charSequence, i10, selector));
            Intrinsics.o(bigDecimalValueOf, "add(...)");
        }
        return bigDecimalValueOf;
    }

    @SinceKotlin(version = "1.4")
    @InlineOnly
    @JvmName(name = "sumOfBigInteger")
    @OverloadResolutionByLambdaReturnType
    private static final BigInteger B6(CharSequence charSequence, Function1<? super Character, ? extends BigInteger> selector) {
        Intrinsics.p(charSequence, "<this>");
        Intrinsics.p(selector, "selector");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        Intrinsics.o(bigIntegerValueOf, "valueOf(...)");
        for (int i10 = 0; i10 < charSequence.length(); i10++) {
            bigIntegerValueOf = bigIntegerValueOf.add((BigInteger) y.a(charSequence, i10, selector));
            Intrinsics.o(bigIntegerValueOf, "add(...)");
        }
        return bigIntegerValueOf;
    }

    @qd.l
    public static final SortedSet<Character> C6(@qd.l CharSequence charSequence) {
        Intrinsics.p(charSequence, "<this>");
        TreeSet treeSet = new TreeSet();
        StringsKt___StringsKt.H9(charSequence, treeSet);
        return treeSet;
    }

    @InlineOnly
    private static final char t6(CharSequence charSequence, int i10) {
        Intrinsics.p(charSequence, "<this>");
        return charSequence.charAt(i10);
    }

    @Deprecated(message = "Use maxOrNull instead.", replaceWith = @ReplaceWith(expression = "this.maxOrNull()", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Character u6(CharSequence charSequence) {
        Intrinsics.p(charSequence, "<this>");
        return StringsKt___StringsKt.s8(charSequence);
    }

    @Deprecated(message = "Use maxByOrNull instead.", replaceWith = @ReplaceWith(expression = "this.maxByOrNull(selector)", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ <R extends Comparable<? super R>> Character v6(CharSequence charSequence, Function1<? super Character, ? extends R> function1) {
        if (x.a(charSequence, "<this>", function1, "selector") == 0) {
            return null;
        }
        char cCharAt = charSequence.charAt(0);
        int iA3 = StringsKt__StringsKt.A3(charSequence);
        if (iA3 == 0) {
            return Character.valueOf(cCharAt);
        }
        Comparable comparable = (Comparable) function1.invoke(Character.valueOf(cCharAt));
        int i10 = 1;
        if (1 <= iA3) {
            while (true) {
                char cCharAt2 = charSequence.charAt(i10);
                Comparable comparable2 = (Comparable) function1.invoke(Character.valueOf(cCharAt2));
                if (comparable.compareTo(comparable2) < 0) {
                    cCharAt = cCharAt2;
                    comparable = comparable2;
                }
                if (i10 == iA3) {
                    break;
                }
                i10++;
            }
        }
        return Character.valueOf(cCharAt);
    }

    @Deprecated(message = "Use maxWithOrNull instead.", replaceWith = @ReplaceWith(expression = "this.maxWithOrNull(comparator)", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Character w6(CharSequence charSequence, Comparator comparator) {
        Intrinsics.p(charSequence, "<this>");
        Intrinsics.p(comparator, "comparator");
        return StringsKt___StringsKt.u8(charSequence, comparator);
    }

    @Deprecated(message = "Use minOrNull instead.", replaceWith = @ReplaceWith(expression = "this.minOrNull()", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Character x6(CharSequence charSequence) {
        Intrinsics.p(charSequence, "<this>");
        return StringsKt___StringsKt.G8(charSequence);
    }

    @Deprecated(message = "Use minByOrNull instead.", replaceWith = @ReplaceWith(expression = "this.minByOrNull(selector)", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ <R extends Comparable<? super R>> Character y6(CharSequence charSequence, Function1<? super Character, ? extends R> function1) {
        if (x.a(charSequence, "<this>", function1, "selector") == 0) {
            return null;
        }
        char cCharAt = charSequence.charAt(0);
        int iA3 = StringsKt__StringsKt.A3(charSequence);
        if (iA3 == 0) {
            return Character.valueOf(cCharAt);
        }
        Comparable comparable = (Comparable) function1.invoke(Character.valueOf(cCharAt));
        int i10 = 1;
        if (1 <= iA3) {
            while (true) {
                char cCharAt2 = charSequence.charAt(i10);
                Comparable comparable2 = (Comparable) function1.invoke(Character.valueOf(cCharAt2));
                if (comparable.compareTo(comparable2) > 0) {
                    cCharAt = cCharAt2;
                    comparable = comparable2;
                }
                if (i10 == iA3) {
                    break;
                }
                i10++;
            }
        }
        return Character.valueOf(cCharAt);
    }

    @Deprecated(message = "Use minWithOrNull instead.", replaceWith = @ReplaceWith(expression = "this.minWithOrNull(comparator)", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Character z6(CharSequence charSequence, Comparator comparator) {
        Intrinsics.p(charSequence, "<this>");
        Intrinsics.p(comparator, "comparator");
        return StringsKt___StringsKt.I8(charSequence, comparator);
    }
}