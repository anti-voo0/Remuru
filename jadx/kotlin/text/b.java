package kotlin.text;

import androidx.camera.camera2.internal.o3;
import java.util.Locale;
import kotlin.Deprecated;
import kotlin.DeprecatedSinceKotlin;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.ReplaceWith;
import kotlin.SinceKotlin;
import kotlin.internal.InlineOnly;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: CharJVM.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0010\f\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0014\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0087\b¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0014\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u0087\b¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0014\u0010\u0005\u001a\u00020\u0001*\u00020\u0000H\u0087\b¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0014\u0010\u0006\u001a\u00020\u0001*\u00020\u0000H\u0087\b¢\u0006\u0004\b\u0006\u0010\u0003\u001a\u0014\u0010\u0007\u001a\u00020\u0001*\u00020\u0000H\u0087\b¢\u0006\u0004\b\u0007\u0010\u0003\u001a\u0014\u0010\b\u001a\u00020\u0001*\u00020\u0000H\u0087\b¢\u0006\u0004\b\b\u0010\u0003\u001a\u0014\u0010\t\u001a\u00020\u0001*\u00020\u0000H\u0087\b¢\u0006\u0004\b\t\u0010\u0003\u001a\u0014\u0010\n\u001a\u00020\u0001*\u00020\u0000H\u0087\b¢\u0006\u0004\b\n\u0010\u0003\u001a\u0011\u0010\u000b\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u000b\u0010\u0003\u001a\u0014\u0010\f\u001a\u00020\u0001*\u00020\u0000H\u0087\b¢\u0006\u0004\b\f\u0010\u0003\u001a\u0014\u0010\r\u001a\u00020\u0001*\u00020\u0000H\u0087\b¢\u0006\u0004\b\r\u0010\u0003\u001a\u0014\u0010\u000e\u001a\u00020\u0000*\u00020\u0000H\u0087\b¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0014\u0010\u0010\u001a\u00020\u0000*\u00020\u0000H\u0087\b¢\u0006\u0004\b\u0010\u0010\u000f\u001a\u0014\u0010\u0012\u001a\u00020\u0011*\u00020\u0000H\u0087\b¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001b\u0010\u0016\u001a\u00020\u0011*\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0014\u0010\u0018\u001a\u00020\u0000*\u00020\u0000H\u0087\b¢\u0006\u0004\b\u0018\u0010\u000f\u001a\u0014\u0010\u0019\u001a\u00020\u0000*\u00020\u0000H\u0087\b¢\u0006\u0004\b\u0019\u0010\u000f\u001a\u0014\u0010\u001a\u001a\u00020\u0011*\u00020\u0000H\u0087\b¢\u0006\u0004\b\u001a\u0010\u0013\u001a\u001b\u0010\u001b\u001a\u00020\u0011*\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u001b\u0010\u0017\u001a\u0014\u0010\u001c\u001a\u00020\u0001*\u00020\u0000H\u0087\b¢\u0006\u0004\b\u001c\u0010\u0003\u001a\u0014\u0010\u001d\u001a\u00020\u0000*\u00020\u0000H\u0087\b¢\u0006\u0004\b\u001d\u0010\u000f\u001a\u0014\u0010\u001e\u001a\u00020\u0000*\u00020\u0000H\u0087\b¢\u0006\u0004\b\u001e\u0010\u000f\u001a\u001b\u0010\u001f\u001a\u00020\u0011*\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u001f\u0010\u0017\u001a\u0014\u0010 \u001a\u00020\u0001*\u00020\u0000H\u0087\b¢\u0006\u0004\b \u0010\u0003\u001a\u0014\u0010!\u001a\u00020\u0001*\u00020\u0000H\u0087\b¢\u0006\u0004\b!\u0010\u0003\u001a\u001f\u0010%\u001a\u00020#2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010$\u001a\u00020#H\u0000¢\u0006\u0004\b%\u0010&\u001a\u0017\u0010'\u001a\u00020#2\u0006\u0010$\u001a\u00020#H\u0001¢\u0006\u0004\b'\u0010(\"\u0015\u0010,\u001a\u00020)*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b*\u0010+\"\u0015\u00100\u001a\u00020-*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b.\u0010/¨\u00061"}, d2 = {"", "", "e", "(C)Z", "l", "m", "f", "i", "h", "j", "k", "r", "q", "o", "z", "(C)C", "C", "", "A", "(C)Ljava/lang/String;", "Ljava/util/Locale;", "locale", "B", "(CLjava/util/Locale;)Ljava/lang/String;", "x", "u", "s", "t", "p", "y", "w", "v", "g", "n", "char", "", "radix", "b", "(CI)I", "a", "(I)I", "Lkotlin/text/CharCategory;", "c", "(C)Lkotlin/text/CharCategory;", "category", "Lkotlin/text/CharDirectionality;", "d", "(C)Lkotlin/text/CharDirectionality;", "directionality", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/text/CharsKt")
public class b {
    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final String A(char c10) {
        String strValueOf = String.valueOf(c10);
        Intrinsics.n(strValueOf, "null cannot be cast to non-null type java.lang.String");
        String upperCase = strValueOf.toUpperCase(Locale.ROOT);
        Intrinsics.o(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    @SinceKotlin(version = "1.5")
    @qd.l
    public static final String B(char c10, @qd.l Locale locale) {
        Intrinsics.p(locale, "locale");
        String strValueOf = String.valueOf(c10);
        Intrinsics.n(strValueOf, "null cannot be cast to non-null type java.lang.String");
        String upperCase = strValueOf.toUpperCase(locale);
        Intrinsics.o(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final char C(char c10) {
        return Character.toUpperCase(c10);
    }

    @PublishedApi
    public static int a(int i10) {
        if (2 <= i10 && i10 < 37) {
            return i10;
        }
        StringBuilder sbA = o3.a("radix ", i10, " was not in valid range ");
        sbA.append(new IntRange(2, 36, 1));
        throw new IllegalArgumentException(sbA.toString());
    }

    public static final int b(char c10, int i10) {
        return Character.digit((int) c10, i10);
    }

    @qd.l
    public static final CharCategory c(char c10) {
        return CharCategory.Companion.a(Character.getType(c10));
    }

    @qd.l
    public static final CharDirectionality d(char c10) {
        return CharDirectionality.Companion.b(Character.getDirectionality(c10));
    }

    @InlineOnly
    private static final boolean e(char c10) {
        return Character.isDefined(c10);
    }

    @InlineOnly
    private static final boolean f(char c10) {
        return Character.isDigit(c10);
    }

    @InlineOnly
    private static final boolean g(char c10) {
        return Character.isHighSurrogate(c10);
    }

    @InlineOnly
    private static final boolean h(char c10) {
        return Character.isISOControl(c10);
    }

    @InlineOnly
    private static final boolean i(char c10) {
        return Character.isIdentifierIgnorable(c10);
    }

    @InlineOnly
    private static final boolean j(char c10) {
        return Character.isJavaIdentifierPart(c10);
    }

    @InlineOnly
    private static final boolean k(char c10) {
        return Character.isJavaIdentifierStart(c10);
    }

    @InlineOnly
    private static final boolean l(char c10) {
        return Character.isLetter(c10);
    }

    @InlineOnly
    private static final boolean m(char c10) {
        return Character.isLetterOrDigit(c10);
    }

    @InlineOnly
    private static final boolean n(char c10) {
        return Character.isLowSurrogate(c10);
    }

    @InlineOnly
    private static final boolean o(char c10) {
        return Character.isLowerCase(c10);
    }

    @InlineOnly
    private static final boolean p(char c10) {
        return Character.isTitleCase(c10);
    }

    @InlineOnly
    private static final boolean q(char c10) {
        return Character.isUpperCase(c10);
    }

    public static boolean r(char c10) {
        return Character.isWhitespace(c10) || Character.isSpaceChar(c10);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final String s(char c10) {
        String strValueOf = String.valueOf(c10);
        Intrinsics.n(strValueOf, "null cannot be cast to non-null type java.lang.String");
        String lowerCase = strValueOf.toLowerCase(Locale.ROOT);
        Intrinsics.o(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    @SinceKotlin(version = "1.5")
    @qd.l
    public static String t(char c10, @qd.l Locale locale) {
        Intrinsics.p(locale, "locale");
        String strValueOf = String.valueOf(c10);
        Intrinsics.n(strValueOf, "null cannot be cast to non-null type java.lang.String");
        String lowerCase = strValueOf.toLowerCase(locale);
        Intrinsics.o(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final char u(char c10) {
        return Character.toLowerCase(c10);
    }

    @SinceKotlin(version = "1.5")
    @qd.l
    public static String v(char c10, @qd.l Locale locale) {
        Intrinsics.p(locale, "locale");
        String strB = B(c10, locale);
        if (strB.length() <= 1) {
            String strValueOf = String.valueOf(c10);
            Intrinsics.n(strValueOf, "null cannot be cast to non-null type java.lang.String");
            String upperCase = strValueOf.toUpperCase(Locale.ROOT);
            Intrinsics.o(upperCase, "toUpperCase(...)");
            if (strB.equals(upperCase)) {
                return String.valueOf(Character.toTitleCase(c10));
            }
        } else if (c10 != 329) {
            char cCharAt = strB.charAt(0);
            String strSubstring = strB.substring(1);
            Intrinsics.o(strSubstring, "substring(...)");
            String lowerCase = strSubstring.toLowerCase(Locale.ROOT);
            Intrinsics.o(lowerCase, "toLowerCase(...)");
            return cCharAt + lowerCase;
        }
        return strB;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final char w(char c10) {
        return Character.toTitleCase(c10);
    }

    @Deprecated(message = "Use lowercaseChar() instead.", replaceWith = @ReplaceWith(expression = "lowercaseChar()", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "2.1", warningSince = "1.5")
    @InlineOnly
    private static final char x(char c10) {
        return Character.toLowerCase(c10);
    }

    @Deprecated(message = "Use titlecaseChar() instead.", replaceWith = @ReplaceWith(expression = "titlecaseChar()", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "2.1", warningSince = "1.5")
    @InlineOnly
    private static final char y(char c10) {
        return Character.toTitleCase(c10);
    }

    @Deprecated(message = "Use uppercaseChar() instead.", replaceWith = @ReplaceWith(expression = "uppercaseChar()", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "2.1", warningSince = "1.5")
    @InlineOnly
    private static final char z(char c10) {
        return Character.toUpperCase(c10);
    }
}