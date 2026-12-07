package kotlin.collections.unsigned;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Comparator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecatedSinceKotlin;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.OverloadResolutionByLambdaReturnType;
import kotlin.ReplaceWith;
import kotlin.SinceKotlin;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.UnsignedKt;
import kotlin.collections.AbstractList;
import kotlin.collections.ArraysKt;
import kotlin.internal.InlineOnly;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: _UArraysJvm.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u001b\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u001c\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001c\u0010\b\u001a\u00020\u0007*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b\b\u0010\t\u001a\u001c\u0010\f\u001a\u00020\u000b*\u00020\n2\u0006\u0010\u0002\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b\f\u0010\r\u001a\u001c\u0010\u0010\u001a\u00020\u000f*\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u0001H\u0087\b¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0019\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0012*\u00020\u0000H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0019\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0012*\u00020\u0006H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0019\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0012*\u00020\nH\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0019\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0012*\u00020\u000eH\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a/\u0010\u001e\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u00012\b\b\u0002\u0010\u001d\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a/\u0010 \u001a\u00020\u0001*\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00072\b\b\u0002\u0010\u001c\u001a\u00020\u00012\b\b\u0002\u0010\u001d\u001a\u00020\u0001H\u0007¢\u0006\u0004\b \u0010!\u001a/\u0010\"\u001a\u00020\u0001*\u00020\n2\u0006\u0010\u001b\u001a\u00020\u000b2\b\b\u0002\u0010\u001c\u001a\u00020\u00012\b\b\u0002\u0010\u001d\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\"\u0010#\u001a/\u0010$\u001a\u00020\u0001*\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u000f2\b\b\u0002\u0010\u001c\u001a\u00020\u00012\b\b\u0002\u0010\u001d\u001a\u00020\u0001H\u0007¢\u0006\u0004\b$\u0010%\u001a\u0015\u0010&\u001a\u0004\u0018\u00010\u0003*\u00020\u0000H\u0007¢\u0006\u0004\b&\u0010'\u001a\u0015\u0010(\u001a\u0004\u0018\u00010\u0007*\u00020\u0006H\u0007¢\u0006\u0004\b(\u0010)\u001a\u0015\u0010*\u001a\u0004\u0018\u00010\u000b*\u00020\nH\u0007¢\u0006\u0004\b*\u0010+\u001a\u0015\u0010,\u001a\u0004\u0018\u00010\u000f*\u00020\u000eH\u0007¢\u0006\u0004\b,\u0010-\u001a=\u00102\u001a\u0004\u0018\u00010\u0003\"\u000e\b\u0000\u0010/*\b\u0012\u0004\u0012\u00028\u00000.*\u00020\u00002\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u000000H\u0087\bø\u0001\u0000¢\u0006\u0004\b2\u00103\u001a=\u00104\u001a\u0004\u0018\u00010\u0007\"\u000e\b\u0000\u0010/*\b\u0012\u0004\u0012\u00028\u00000.*\u00020\u00062\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u000000H\u0087\bø\u0001\u0000¢\u0006\u0004\b4\u00105\u001a=\u00106\u001a\u0004\u0018\u00010\u000b\"\u000e\b\u0000\u0010/*\b\u0012\u0004\u0012\u00028\u00000.*\u00020\n2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00028\u000000H\u0087\bø\u0001\u0000¢\u0006\u0004\b6\u00107\u001a=\u00108\u001a\u0004\u0018\u00010\u000f\"\u000e\b\u0000\u0010/*\b\u0012\u0004\u0012\u00028\u00000.*\u00020\u000e2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00028\u000000H\u0087\bø\u0001\u0000¢\u0006\u0004\b8\u00109\u001a1\u0010=\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u001a\u0010<\u001a\u0016\u0012\u0006\b\u0000\u0012\u00020\u00030:j\n\u0012\u0006\b\u0000\u0012\u00020\u0003`;H\u0007¢\u0006\u0004\b=\u0010>\u001a1\u0010?\u001a\u0004\u0018\u00010\u0007*\u00020\u00062\u001a\u0010<\u001a\u0016\u0012\u0006\b\u0000\u0012\u00020\u00070:j\n\u0012\u0006\b\u0000\u0012\u00020\u0007`;H\u0007¢\u0006\u0004\b?\u0010@\u001a1\u0010A\u001a\u0004\u0018\u00010\u000b*\u00020\n2\u001a\u0010<\u001a\u0016\u0012\u0006\b\u0000\u0012\u00020\u000b0:j\n\u0012\u0006\b\u0000\u0012\u00020\u000b`;H\u0007¢\u0006\u0004\bA\u0010B\u001a1\u0010C\u001a\u0004\u0018\u00010\u000f*\u00020\u000e2\u001a\u0010<\u001a\u0016\u0012\u0006\b\u0000\u0012\u00020\u000f0:j\n\u0012\u0006\b\u0000\u0012\u00020\u000f`;H\u0007¢\u0006\u0004\bC\u0010D\u001a\u0015\u0010E\u001a\u0004\u0018\u00010\u0003*\u00020\u0000H\u0007¢\u0006\u0004\bE\u0010'\u001a\u0015\u0010F\u001a\u0004\u0018\u00010\u0007*\u00020\u0006H\u0007¢\u0006\u0004\bF\u0010)\u001a\u0015\u0010G\u001a\u0004\u0018\u00010\u000b*\u00020\nH\u0007¢\u0006\u0004\bG\u0010+\u001a\u0015\u0010H\u001a\u0004\u0018\u00010\u000f*\u00020\u000eH\u0007¢\u0006\u0004\bH\u0010-\u001a=\u0010I\u001a\u0004\u0018\u00010\u0003\"\u000e\b\u0000\u0010/*\b\u0012\u0004\u0012\u00028\u00000.*\u00020\u00002\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u000000H\u0087\bø\u0001\u0000¢\u0006\u0004\bI\u00103\u001a=\u0010J\u001a\u0004\u0018\u00010\u0007\"\u000e\b\u0000\u0010/*\b\u0012\u0004\u0012\u00028\u00000.*\u00020\u00062\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u000000H\u0087\bø\u0001\u0000¢\u0006\u0004\bJ\u00105\u001a=\u0010K\u001a\u0004\u0018\u00010\u000b\"\u000e\b\u0000\u0010/*\b\u0012\u0004\u0012\u00028\u00000.*\u00020\n2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00028\u000000H\u0087\bø\u0001\u0000¢\u0006\u0004\bK\u00107\u001a=\u0010L\u001a\u0004\u0018\u00010\u000f\"\u000e\b\u0000\u0010/*\b\u0012\u0004\u0012\u00028\u00000.*\u00020\u000e2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00028\u000000H\u0087\bø\u0001\u0000¢\u0006\u0004\bL\u00109\u001a1\u0010M\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u001a\u0010<\u001a\u0016\u0012\u0006\b\u0000\u0012\u00020\u00030:j\n\u0012\u0006\b\u0000\u0012\u00020\u0003`;H\u0007¢\u0006\u0004\bM\u0010>\u001a1\u0010N\u001a\u0004\u0018\u00010\u0007*\u00020\u00062\u001a\u0010<\u001a\u0016\u0012\u0006\b\u0000\u0012\u00020\u00070:j\n\u0012\u0006\b\u0000\u0012\u00020\u0007`;H\u0007¢\u0006\u0004\bN\u0010@\u001a1\u0010O\u001a\u0004\u0018\u00010\u000b*\u00020\n2\u001a\u0010<\u001a\u0016\u0012\u0006\b\u0000\u0012\u00020\u000b0:j\n\u0012\u0006\b\u0000\u0012\u00020\u000b`;H\u0007¢\u0006\u0004\bO\u0010B\u001a1\u0010P\u001a\u0004\u0018\u00010\u000f*\u00020\u000e2\u001a\u0010<\u001a\u0016\u0012\u0006\b\u0000\u0012\u00020\u000f0:j\n\u0012\u0006\b\u0000\u0012\u00020\u000f`;H\u0007¢\u0006\u0004\bP\u0010D\u001a+\u0010R\u001a\u00020Q*\u00020\u00002\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020Q00H\u0087\bø\u0001\u0000¢\u0006\u0004\bR\u0010S\u001a+\u0010T\u001a\u00020Q*\u00020\u00062\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020Q00H\u0087\bø\u0001\u0000¢\u0006\u0004\bT\u0010U\u001a+\u0010V\u001a\u00020Q*\u00020\n2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020Q00H\u0087\bø\u0001\u0000¢\u0006\u0004\bV\u0010W\u001a+\u0010/\u001a\u00020Q*\u00020\u000e2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020Q00H\u0087\bø\u0001\u0000¢\u0006\u0004\b/\u0010X\u001a+\u0010Z\u001a\u00020Y*\u00020\u00002\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020Y00H\u0087\bø\u0001\u0000¢\u0006\u0004\bZ\u0010[\u001a+\u0010\\\u001a\u00020Y*\u00020\u00062\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020Y00H\u0087\bø\u0001\u0000¢\u0006\u0004\b\\\u0010]\u001a+\u0010^\u001a\u00020Y*\u00020\n2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020Y00H\u0087\bø\u0001\u0000¢\u0006\u0004\b^\u0010_\u001a+\u0010`\u001a\u00020Y*\u00020\u000e2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020Y00H\u0087\bø\u0001\u0000¢\u0006\u0004\b`\u0010a\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006b"}, d2 = {"Lkotlin/UIntArray;", "", "index", "Lkotlin/UInt;", "o", "([II)I", "Lkotlin/ULongArray;", "Lkotlin/ULong;", "p", "([JI)J", "Lkotlin/UByteArray;", "Lkotlin/UByte;", "m", "([BI)B", "Lkotlin/UShortArray;", "Lkotlin/UShort;", "n", "([SI)S", "", "a", "([I)Ljava/util/List;", "c", "([J)Ljava/util/List;", "b", "([B)Ljava/util/List;", "d", "([S)Ljava/util/List;", "element", "fromIndex", "toIndex", "e", "([IIII)I", "i", "([JJII)I", "k", "([BBII)I", "g", "([SSII)I", "q", "([I)Lkotlin/UInt;", "s", "([J)Lkotlin/ULong;", "r", "([B)Lkotlin/UByte;", "t", "([S)Lkotlin/UShort;", "", "R", "Lkotlin/Function1;", "selector", "w", "([ILkotlin/jvm/functions/Function1;)Lkotlin/UInt;", "v", "([JLkotlin/jvm/functions/Function1;)Lkotlin/ULong;", "u", "([BLkotlin/jvm/functions/Function1;)Lkotlin/UByte;", "x", "([SLkotlin/jvm/functions/Function1;)Lkotlin/UShort;", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "comparator", "z", "([ILjava/util/Comparator;)Lkotlin/UInt;", "B", "([JLjava/util/Comparator;)Lkotlin/ULong;", "y", "([BLjava/util/Comparator;)Lkotlin/UByte;", "A", "([SLjava/util/Comparator;)Lkotlin/UShort;", "C", "E", "D", "F", "I", "H", "G", "J", "L", "N", "K", "M", "Ljava/math/BigDecimal;", "P", "([ILkotlin/jvm/functions/Function1;)Ljava/math/BigDecimal;", "Q", "([JLkotlin/jvm/functions/Function1;)Ljava/math/BigDecimal;", "O", "([BLkotlin/jvm/functions/Function1;)Ljava/math/BigDecimal;", "([SLkotlin/jvm/functions/Function1;)Ljava/math/BigDecimal;", "Ljava/math/BigInteger;", "T", "([ILkotlin/jvm/functions/Function1;)Ljava/math/BigInteger;", "U", "([JLkotlin/jvm/functions/Function1;)Ljava/math/BigInteger;", "S", "([BLkotlin/jvm/functions/Function1;)Ljava/math/BigInteger;", "V", "([SLkotlin/jvm/functions/Function1;)Ljava/math/BigInteger;", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/collections/unsigned/UArraysKt")
class UArraysKt___UArraysJvmKt {
    @SinceKotlin(version = "1.3")
    @ExperimentalUnsignedTypes
    @Deprecated(message = "Use maxWithOrNull instead.", replaceWith = @ReplaceWith(expression = "this.maxWithOrNull(comparator)", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ UShort A(short[] sArr, Comparator comparator) {
        Intrinsics.p(sArr, "$v$c$kotlin-UShortArray$-$this$maxWith$0");
        Intrinsics.p(comparator, "comparator");
        return i.I6(sArr, comparator);
    }

    @SinceKotlin(version = "1.3")
    @ExperimentalUnsignedTypes
    @Deprecated(message = "Use maxWithOrNull instead.", replaceWith = @ReplaceWith(expression = "this.maxWithOrNull(comparator)", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ ULong B(long[] jArr, Comparator comparator) {
        Intrinsics.p(jArr, "$v$c$kotlin-ULongArray$-$this$maxWith$0");
        Intrinsics.p(comparator, "comparator");
        return i.J6(jArr, comparator);
    }

    @SinceKotlin(version = "1.3")
    @ExperimentalUnsignedTypes
    @Deprecated(message = "Use minOrNull instead.", replaceWith = @ReplaceWith(expression = "this.minOrNull()", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ UInt C(int[] iArr) {
        Intrinsics.p(iArr, "$v$c$kotlin-UIntArray$-$this$min$0");
        return i.C7(iArr);
    }

    @SinceKotlin(version = "1.3")
    @ExperimentalUnsignedTypes
    @Deprecated(message = "Use minOrNull instead.", replaceWith = @ReplaceWith(expression = "this.minOrNull()", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ UByte D(byte[] bArr) {
        Intrinsics.p(bArr, "$v$c$kotlin-UByteArray$-$this$min$0");
        return i.D7(bArr);
    }

    @SinceKotlin(version = "1.3")
    @ExperimentalUnsignedTypes
    @Deprecated(message = "Use minOrNull instead.", replaceWith = @ReplaceWith(expression = "this.minOrNull()", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ ULong E(long[] jArr) {
        Intrinsics.p(jArr, "$v$c$kotlin-ULongArray$-$this$min$0");
        return i.E7(jArr);
    }

    @SinceKotlin(version = "1.3")
    @ExperimentalUnsignedTypes
    @Deprecated(message = "Use minOrNull instead.", replaceWith = @ReplaceWith(expression = "this.minOrNull()", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ UShort F(short[] sArr) {
        Intrinsics.p(sArr, "$v$c$kotlin-UShortArray$-$this$min$0");
        return i.F7(sArr);
    }

    @SinceKotlin(version = "1.3")
    @ExperimentalUnsignedTypes
    @InlineOnly
    @Deprecated(message = "Use minByOrNull instead.", replaceWith = @ReplaceWith(expression = "this.minByOrNull(selector)", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    private static final <R extends Comparable<? super R>> UByte G(byte[] bArr, Function1<? super UByte, ? extends R> selector) {
        Intrinsics.p(bArr, "$v$c$kotlin-UByteArray$-$this$minBy$0");
        Intrinsics.p(selector, "selector");
        if (bArr.length == 0) {
            return null;
        }
        byte b10 = bArr[0];
        UByte.h(b10);
        int iIe = ArraysKt.Ie(bArr);
        if (iIe == 0) {
            return UByte.b(b10);
        }
        R rInvoke = selector.invoke(UByte.b(b10));
        int i10 = 1;
        if (1 <= iIe) {
            while (true) {
                byte b11 = bArr[i10];
                Comparable comparable = (Comparable) c.a(b11, b11, selector);
                if (rInvoke.compareTo(comparable) > 0) {
                    b10 = b11;
                    rInvoke = comparable;
                }
                if (i10 == iIe) {
                    break;
                }
                i10++;
            }
        }
        return UByte.b(b10);
    }

    @SinceKotlin(version = "1.3")
    @ExperimentalUnsignedTypes
    @InlineOnly
    @Deprecated(message = "Use minByOrNull instead.", replaceWith = @ReplaceWith(expression = "this.minByOrNull(selector)", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    private static final <R extends Comparable<? super R>> ULong H(long[] jArr, Function1<? super ULong, ? extends R> selector) {
        Intrinsics.p(jArr, "$v$c$kotlin-ULongArray$-$this$minBy$0");
        Intrinsics.p(selector, "selector");
        if (jArr.length == 0) {
            return null;
        }
        long j10 = jArr[0];
        ULong.h(j10);
        int iNe = ArraysKt.Ne(jArr);
        if (iNe == 0) {
            return ULong.b(j10);
        }
        R rInvoke = selector.invoke(ULong.b(j10));
        int i10 = 1;
        if (1 <= iNe) {
            while (true) {
                long j11 = jArr[i10];
                Comparable comparable = (Comparable) b.a(j11, j11, selector);
                if (rInvoke.compareTo(comparable) > 0) {
                    j10 = j11;
                    rInvoke = comparable;
                }
                if (i10 == iNe) {
                    break;
                }
                i10++;
            }
        }
        return ULong.b(j10);
    }

    @SinceKotlin(version = "1.3")
    @ExperimentalUnsignedTypes
    @InlineOnly
    @Deprecated(message = "Use minByOrNull instead.", replaceWith = @ReplaceWith(expression = "this.minByOrNull(selector)", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    private static final <R extends Comparable<? super R>> UInt I(int[] iArr, Function1<? super UInt, ? extends R> selector) {
        Intrinsics.p(iArr, "$v$c$kotlin-UIntArray$-$this$minBy$0");
        Intrinsics.p(selector, "selector");
        if (iArr.length == 0) {
            return null;
        }
        int i10 = iArr[0];
        UInt.h(i10);
        int iMe = ArraysKt.Me(iArr);
        if (iMe == 0) {
            return UInt.b(i10);
        }
        R rInvoke = selector.invoke(UInt.b(i10));
        int i11 = 1;
        if (1 <= iMe) {
            while (true) {
                int i12 = iArr[i11];
                Comparable comparable = (Comparable) d.a(i12, i12, selector);
                if (rInvoke.compareTo(comparable) > 0) {
                    i10 = i12;
                    rInvoke = comparable;
                }
                if (i11 == iMe) {
                    break;
                }
                i11++;
            }
        }
        return UInt.b(i10);
    }

    @SinceKotlin(version = "1.3")
    @ExperimentalUnsignedTypes
    @InlineOnly
    @Deprecated(message = "Use minByOrNull instead.", replaceWith = @ReplaceWith(expression = "this.minByOrNull(selector)", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    private static final <R extends Comparable<? super R>> UShort J(short[] sArr, Function1<? super UShort, ? extends R> selector) {
        Intrinsics.p(sArr, "$v$c$kotlin-UShortArray$-$this$minBy$0");
        Intrinsics.p(selector, "selector");
        if (sArr.length == 0) {
            return null;
        }
        short s10 = sArr[0];
        UShort.h(s10);
        int iPe = ArraysKt.Pe(sArr);
        if (iPe == 0) {
            return UShort.b(s10);
        }
        R rInvoke = selector.invoke(UShort.b(s10));
        int i10 = 1;
        if (1 <= iPe) {
            while (true) {
                short s11 = sArr[i10];
                Comparable comparable = (Comparable) a.a(s11, s11, selector);
                if (rInvoke.compareTo(comparable) > 0) {
                    s10 = s11;
                    rInvoke = comparable;
                }
                if (i10 == iPe) {
                    break;
                }
                i10++;
            }
        }
        return UShort.b(s10);
    }

    @SinceKotlin(version = "1.3")
    @ExperimentalUnsignedTypes
    @Deprecated(message = "Use minWithOrNull instead.", replaceWith = @ReplaceWith(expression = "this.minWithOrNull(comparator)", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ UByte K(byte[] bArr, Comparator comparator) {
        Intrinsics.p(bArr, "$v$c$kotlin-UByteArray$-$this$minWith$0");
        Intrinsics.p(comparator, "comparator");
        return i.K7(bArr, comparator);
    }

    @SinceKotlin(version = "1.3")
    @ExperimentalUnsignedTypes
    @Deprecated(message = "Use minWithOrNull instead.", replaceWith = @ReplaceWith(expression = "this.minWithOrNull(comparator)", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ UInt L(int[] iArr, Comparator comparator) {
        Intrinsics.p(iArr, "$v$c$kotlin-UIntArray$-$this$minWith$0");
        Intrinsics.p(comparator, "comparator");
        return i.L7(iArr, comparator);
    }

    @SinceKotlin(version = "1.3")
    @ExperimentalUnsignedTypes
    @Deprecated(message = "Use minWithOrNull instead.", replaceWith = @ReplaceWith(expression = "this.minWithOrNull(comparator)", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ UShort M(short[] sArr, Comparator comparator) {
        Intrinsics.p(sArr, "$v$c$kotlin-UShortArray$-$this$minWith$0");
        Intrinsics.p(comparator, "comparator");
        return i.M7(sArr, comparator);
    }

    @SinceKotlin(version = "1.3")
    @ExperimentalUnsignedTypes
    @Deprecated(message = "Use minWithOrNull instead.", replaceWith = @ReplaceWith(expression = "this.minWithOrNull(comparator)", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ ULong N(long[] jArr, Comparator comparator) {
        Intrinsics.p(jArr, "$v$c$kotlin-ULongArray$-$this$minWith$0");
        Intrinsics.p(comparator, "comparator");
        return i.N7(jArr, comparator);
    }

    @SinceKotlin(version = "1.4")
    @ExperimentalUnsignedTypes
    @InlineOnly
    @JvmName(name = "sumOfBigDecimal")
    @OverloadResolutionByLambdaReturnType
    private static final BigDecimal O(byte[] bArr, Function1<? super UByte, ? extends BigDecimal> selector) {
        Intrinsics.p(bArr, "$v$c$kotlin-UByteArray$-$this$sumOf$0");
        Intrinsics.p(selector, "selector");
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(0L);
        Intrinsics.o(bigDecimalValueOf, "valueOf(...)");
        for (byte b10 : bArr) {
            bigDecimalValueOf = bigDecimalValueOf.add((BigDecimal) c.a(b10, b10, selector));
            Intrinsics.o(bigDecimalValueOf, "add(...)");
        }
        return bigDecimalValueOf;
    }

    @SinceKotlin(version = "1.4")
    @ExperimentalUnsignedTypes
    @InlineOnly
    @JvmName(name = "sumOfBigDecimal")
    @OverloadResolutionByLambdaReturnType
    private static final BigDecimal P(int[] iArr, Function1<? super UInt, ? extends BigDecimal> selector) {
        Intrinsics.p(iArr, "$v$c$kotlin-UIntArray$-$this$sumOf$0");
        Intrinsics.p(selector, "selector");
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(0L);
        Intrinsics.o(bigDecimalValueOf, "valueOf(...)");
        for (int i10 : iArr) {
            bigDecimalValueOf = bigDecimalValueOf.add((BigDecimal) d.a(i10, i10, selector));
            Intrinsics.o(bigDecimalValueOf, "add(...)");
        }
        return bigDecimalValueOf;
    }

    @SinceKotlin(version = "1.4")
    @ExperimentalUnsignedTypes
    @InlineOnly
    @JvmName(name = "sumOfBigDecimal")
    @OverloadResolutionByLambdaReturnType
    private static final BigDecimal Q(long[] jArr, Function1<? super ULong, ? extends BigDecimal> selector) {
        Intrinsics.p(jArr, "$v$c$kotlin-ULongArray$-$this$sumOf$0");
        Intrinsics.p(selector, "selector");
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(0L);
        Intrinsics.o(bigDecimalValueOf, "valueOf(...)");
        for (long j10 : jArr) {
            bigDecimalValueOf = bigDecimalValueOf.add((BigDecimal) b.a(j10, j10, selector));
            Intrinsics.o(bigDecimalValueOf, "add(...)");
        }
        return bigDecimalValueOf;
    }

    @SinceKotlin(version = "1.4")
    @ExperimentalUnsignedTypes
    @InlineOnly
    @JvmName(name = "sumOfBigDecimal")
    @OverloadResolutionByLambdaReturnType
    private static final BigDecimal R(short[] sArr, Function1<? super UShort, ? extends BigDecimal> selector) {
        Intrinsics.p(sArr, "$v$c$kotlin-UShortArray$-$this$sumOf$0");
        Intrinsics.p(selector, "selector");
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(0L);
        Intrinsics.o(bigDecimalValueOf, "valueOf(...)");
        for (short s10 : sArr) {
            bigDecimalValueOf = bigDecimalValueOf.add((BigDecimal) a.a(s10, s10, selector));
            Intrinsics.o(bigDecimalValueOf, "add(...)");
        }
        return bigDecimalValueOf;
    }

    @SinceKotlin(version = "1.4")
    @ExperimentalUnsignedTypes
    @InlineOnly
    @JvmName(name = "sumOfBigInteger")
    @OverloadResolutionByLambdaReturnType
    private static final BigInteger S(byte[] bArr, Function1<? super UByte, ? extends BigInteger> selector) {
        Intrinsics.p(bArr, "$v$c$kotlin-UByteArray$-$this$sumOf$0");
        Intrinsics.p(selector, "selector");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        Intrinsics.o(bigIntegerValueOf, "valueOf(...)");
        for (byte b10 : bArr) {
            bigIntegerValueOf = bigIntegerValueOf.add((BigInteger) c.a(b10, b10, selector));
            Intrinsics.o(bigIntegerValueOf, "add(...)");
        }
        return bigIntegerValueOf;
    }

    @SinceKotlin(version = "1.4")
    @ExperimentalUnsignedTypes
    @InlineOnly
    @JvmName(name = "sumOfBigInteger")
    @OverloadResolutionByLambdaReturnType
    private static final BigInteger T(int[] iArr, Function1<? super UInt, ? extends BigInteger> selector) {
        Intrinsics.p(iArr, "$v$c$kotlin-UIntArray$-$this$sumOf$0");
        Intrinsics.p(selector, "selector");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        Intrinsics.o(bigIntegerValueOf, "valueOf(...)");
        for (int i10 : iArr) {
            bigIntegerValueOf = bigIntegerValueOf.add((BigInteger) d.a(i10, i10, selector));
            Intrinsics.o(bigIntegerValueOf, "add(...)");
        }
        return bigIntegerValueOf;
    }

    @SinceKotlin(version = "1.4")
    @ExperimentalUnsignedTypes
    @InlineOnly
    @JvmName(name = "sumOfBigInteger")
    @OverloadResolutionByLambdaReturnType
    private static final BigInteger U(long[] jArr, Function1<? super ULong, ? extends BigInteger> selector) {
        Intrinsics.p(jArr, "$v$c$kotlin-ULongArray$-$this$sumOf$0");
        Intrinsics.p(selector, "selector");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        Intrinsics.o(bigIntegerValueOf, "valueOf(...)");
        for (long j10 : jArr) {
            bigIntegerValueOf = bigIntegerValueOf.add((BigInteger) b.a(j10, j10, selector));
            Intrinsics.o(bigIntegerValueOf, "add(...)");
        }
        return bigIntegerValueOf;
    }

    @SinceKotlin(version = "1.4")
    @ExperimentalUnsignedTypes
    @InlineOnly
    @JvmName(name = "sumOfBigInteger")
    @OverloadResolutionByLambdaReturnType
    private static final BigInteger V(short[] sArr, Function1<? super UShort, ? extends BigInteger> selector) {
        Intrinsics.p(sArr, "$v$c$kotlin-UShortArray$-$this$sumOf$0");
        Intrinsics.p(selector, "selector");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        Intrinsics.o(bigIntegerValueOf, "valueOf(...)");
        for (short s10 : sArr) {
            bigIntegerValueOf = bigIntegerValueOf.add((BigInteger) a.a(s10, s10, selector));
            Intrinsics.o(bigIntegerValueOf, "add(...)");
        }
        return bigIntegerValueOf;
    }

    @SinceKotlin(version = "1.3")
    @l
    @ExperimentalUnsignedTypes
    public static final List<UInt> a(@l int[] iArr) {
        Intrinsics.p(iArr, "$v$c$kotlin-UIntArray$-$this$asList$0");
        return new UArraysKt___UArraysJvmKt$asList$1(iArr);
    }

    @SinceKotlin(version = "1.3")
    @l
    @ExperimentalUnsignedTypes
    public static final List<UByte> b(@l byte[] bArr) {
        Intrinsics.p(bArr, "$v$c$kotlin-UByteArray$-$this$asList$0");
        return new UArraysKt___UArraysJvmKt$asList$3(bArr);
    }

    @SinceKotlin(version = "1.3")
    @l
    @ExperimentalUnsignedTypes
    public static final List<ULong> c(@l long[] jArr) {
        Intrinsics.p(jArr, "$v$c$kotlin-ULongArray$-$this$asList$0");
        return new UArraysKt___UArraysJvmKt$asList$2(jArr);
    }

    @SinceKotlin(version = "1.3")
    @l
    @ExperimentalUnsignedTypes
    public static final List<UShort> d(@l short[] sArr) {
        Intrinsics.p(sArr, "$v$c$kotlin-UShortArray$-$this$asList$0");
        return new UArraysKt___UArraysJvmKt$asList$4(sArr);
    }

    @SinceKotlin(version = "1.3")
    @ExperimentalUnsignedTypes
    public static final int e(@l int[] iArr, int i10, int i11, int i12) {
        Intrinsics.p(iArr, "$v$c$kotlin-UIntArray$-$this$binarySearch$0");
        AbstractList.f107797a.d(i11, i12, iArr.length);
        int i13 = i12 - 1;
        while (i11 <= i13) {
            int i14 = (i11 + i13) >>> 1;
            int iE = UnsignedKt.e(iArr[i14], i10);
            if (iE < 0) {
                i11 = i14 + 1;
            } else {
                if (iE <= 0) {
                    return i14;
                }
                i13 = i14 - 1;
            }
        }
        return -(i11 + 1);
    }

    public static int f(int[] iArr, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = iArr.length;
        }
        return e(iArr, i10, i11, i12);
    }

    @SinceKotlin(version = "1.3")
    @ExperimentalUnsignedTypes
    public static final int g(@l short[] sArr, short s10, int i10, int i11) {
        Intrinsics.p(sArr, "$v$c$kotlin-UShortArray$-$this$binarySearch$0");
        AbstractList.f107797a.d(i10, i11, sArr.length);
        int i12 = s10 & 65535;
        int i13 = i11 - 1;
        while (i10 <= i13) {
            int i14 = (i10 + i13) >>> 1;
            int iE = UnsignedKt.e(sArr[i14], i12);
            if (iE < 0) {
                i10 = i14 + 1;
            } else {
                if (iE <= 0) {
                    return i14;
                }
                i13 = i14 - 1;
            }
        }
        return -(i10 + 1);
    }

    public static int h(short[] sArr, short s10, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = sArr.length;
        }
        return g(sArr, s10, i10, i11);
    }

    @SinceKotlin(version = "1.3")
    @ExperimentalUnsignedTypes
    public static final int i(@l long[] jArr, long j10, int i10, int i11) {
        Intrinsics.p(jArr, "$v$c$kotlin-ULongArray$-$this$binarySearch$0");
        AbstractList.f107797a.d(i10, i11, jArr.length);
        int i12 = i11 - 1;
        while (i10 <= i12) {
            int i13 = (i10 + i12) >>> 1;
            int iN = UnsignedKt.n(jArr[i13], j10);
            if (iN < 0) {
                i10 = i13 + 1;
            } else {
                if (iN <= 0) {
                    return i13;
                }
                i12 = i13 - 1;
            }
        }
        return -(i10 + 1);
    }

    public static int j(long[] jArr, long j10, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = jArr.length;
        }
        return i(jArr, j10, i10, i11);
    }

    @SinceKotlin(version = "1.3")
    @ExperimentalUnsignedTypes
    public static final int k(@l byte[] bArr, byte b10, int i10, int i11) {
        Intrinsics.p(bArr, "$v$c$kotlin-UByteArray$-$this$binarySearch$0");
        AbstractList.f107797a.d(i10, i11, bArr.length);
        int i12 = b10 & 255;
        int i13 = i11 - 1;
        while (i10 <= i13) {
            int i14 = (i10 + i13) >>> 1;
            int iE = UnsignedKt.e(bArr[i14], i12);
            if (iE < 0) {
                i10 = i14 + 1;
            } else {
                if (iE <= 0) {
                    return i14;
                }
                i13 = i14 - 1;
            }
        }
        return -(i10 + 1);
    }

    public static int l(byte[] bArr, byte b10, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = bArr.length;
        }
        return k(bArr, b10, i10, i11);
    }

    @SinceKotlin(version = "1.3")
    @ExperimentalUnsignedTypes
    @InlineOnly
    private static final byte m(byte[] bArr, int i10) {
        Intrinsics.p(bArr, "$v$c$kotlin-UByteArray$-$this$elementAt$0");
        byte b10 = bArr[i10];
        UByte.h(b10);
        return b10;
    }

    @SinceKotlin(version = "1.3")
    @ExperimentalUnsignedTypes
    @InlineOnly
    private static final short n(short[] sArr, int i10) {
        Intrinsics.p(sArr, "$v$c$kotlin-UShortArray$-$this$elementAt$0");
        short s10 = sArr[i10];
        UShort.h(s10);
        return s10;
    }

    @SinceKotlin(version = "1.3")
    @ExperimentalUnsignedTypes
    @InlineOnly
    private static final int o(int[] iArr, int i10) {
        Intrinsics.p(iArr, "$v$c$kotlin-UIntArray$-$this$elementAt$0");
        int i11 = iArr[i10];
        UInt.h(i11);
        return i11;
    }

    @SinceKotlin(version = "1.3")
    @ExperimentalUnsignedTypes
    @InlineOnly
    private static final long p(long[] jArr, int i10) {
        Intrinsics.p(jArr, "$v$c$kotlin-ULongArray$-$this$elementAt$0");
        long j10 = jArr[i10];
        ULong.h(j10);
        return j10;
    }

    @SinceKotlin(version = "1.3")
    @ExperimentalUnsignedTypes
    @Deprecated(message = "Use maxOrNull instead.", replaceWith = @ReplaceWith(expression = "this.maxOrNull()", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ UInt q(int[] iArr) {
        Intrinsics.p(iArr, "$v$c$kotlin-UIntArray$-$this$max$0");
        return i.y6(iArr);
    }

    @SinceKotlin(version = "1.3")
    @ExperimentalUnsignedTypes
    @Deprecated(message = "Use maxOrNull instead.", replaceWith = @ReplaceWith(expression = "this.maxOrNull()", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ UByte r(byte[] bArr) {
        Intrinsics.p(bArr, "$v$c$kotlin-UByteArray$-$this$max$0");
        return i.z6(bArr);
    }

    @SinceKotlin(version = "1.3")
    @ExperimentalUnsignedTypes
    @Deprecated(message = "Use maxOrNull instead.", replaceWith = @ReplaceWith(expression = "this.maxOrNull()", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ ULong s(long[] jArr) {
        Intrinsics.p(jArr, "$v$c$kotlin-ULongArray$-$this$max$0");
        return i.A6(jArr);
    }

    @SinceKotlin(version = "1.3")
    @ExperimentalUnsignedTypes
    @Deprecated(message = "Use maxOrNull instead.", replaceWith = @ReplaceWith(expression = "this.maxOrNull()", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ UShort t(short[] sArr) {
        Intrinsics.p(sArr, "$v$c$kotlin-UShortArray$-$this$max$0");
        return i.B6(sArr);
    }

    @SinceKotlin(version = "1.3")
    @ExperimentalUnsignedTypes
    @InlineOnly
    @Deprecated(message = "Use maxByOrNull instead.", replaceWith = @ReplaceWith(expression = "this.maxByOrNull(selector)", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    private static final <R extends Comparable<? super R>> UByte u(byte[] bArr, Function1<? super UByte, ? extends R> selector) {
        Intrinsics.p(bArr, "$v$c$kotlin-UByteArray$-$this$maxBy$0");
        Intrinsics.p(selector, "selector");
        if (bArr.length == 0) {
            return null;
        }
        byte b10 = bArr[0];
        UByte.h(b10);
        int iIe = ArraysKt.Ie(bArr);
        if (iIe == 0) {
            return UByte.b(b10);
        }
        R rInvoke = selector.invoke(UByte.b(b10));
        int i10 = 1;
        if (1 <= iIe) {
            while (true) {
                byte b11 = bArr[i10];
                Comparable comparable = (Comparable) c.a(b11, b11, selector);
                if (rInvoke.compareTo(comparable) < 0) {
                    b10 = b11;
                    rInvoke = comparable;
                }
                if (i10 == iIe) {
                    break;
                }
                i10++;
            }
        }
        return UByte.b(b10);
    }

    @SinceKotlin(version = "1.3")
    @ExperimentalUnsignedTypes
    @InlineOnly
    @Deprecated(message = "Use maxByOrNull instead.", replaceWith = @ReplaceWith(expression = "this.maxByOrNull(selector)", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    private static final <R extends Comparable<? super R>> ULong v(long[] jArr, Function1<? super ULong, ? extends R> selector) {
        Intrinsics.p(jArr, "$v$c$kotlin-ULongArray$-$this$maxBy$0");
        Intrinsics.p(selector, "selector");
        if (jArr.length == 0) {
            return null;
        }
        long j10 = jArr[0];
        ULong.h(j10);
        int iNe = ArraysKt.Ne(jArr);
        if (iNe == 0) {
            return ULong.b(j10);
        }
        R rInvoke = selector.invoke(ULong.b(j10));
        int i10 = 1;
        if (1 <= iNe) {
            while (true) {
                long j11 = jArr[i10];
                Comparable comparable = (Comparable) b.a(j11, j11, selector);
                if (rInvoke.compareTo(comparable) < 0) {
                    j10 = j11;
                    rInvoke = comparable;
                }
                if (i10 == iNe) {
                    break;
                }
                i10++;
            }
        }
        return ULong.b(j10);
    }

    @SinceKotlin(version = "1.3")
    @ExperimentalUnsignedTypes
    @InlineOnly
    @Deprecated(message = "Use maxByOrNull instead.", replaceWith = @ReplaceWith(expression = "this.maxByOrNull(selector)", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    private static final <R extends Comparable<? super R>> UInt w(int[] iArr, Function1<? super UInt, ? extends R> selector) {
        Intrinsics.p(iArr, "$v$c$kotlin-UIntArray$-$this$maxBy$0");
        Intrinsics.p(selector, "selector");
        if (iArr.length == 0) {
            return null;
        }
        int i10 = iArr[0];
        UInt.h(i10);
        int iMe = ArraysKt.Me(iArr);
        if (iMe == 0) {
            return UInt.b(i10);
        }
        R rInvoke = selector.invoke(UInt.b(i10));
        int i11 = 1;
        if (1 <= iMe) {
            while (true) {
                int i12 = iArr[i11];
                Comparable comparable = (Comparable) d.a(i12, i12, selector);
                if (rInvoke.compareTo(comparable) < 0) {
                    i10 = i12;
                    rInvoke = comparable;
                }
                if (i11 == iMe) {
                    break;
                }
                i11++;
            }
        }
        return UInt.b(i10);
    }

    @SinceKotlin(version = "1.3")
    @ExperimentalUnsignedTypes
    @InlineOnly
    @Deprecated(message = "Use maxByOrNull instead.", replaceWith = @ReplaceWith(expression = "this.maxByOrNull(selector)", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    private static final <R extends Comparable<? super R>> UShort x(short[] sArr, Function1<? super UShort, ? extends R> selector) {
        Intrinsics.p(sArr, "$v$c$kotlin-UShortArray$-$this$maxBy$0");
        Intrinsics.p(selector, "selector");
        if (sArr.length == 0) {
            return null;
        }
        short s10 = sArr[0];
        UShort.h(s10);
        int iPe = ArraysKt.Pe(sArr);
        if (iPe == 0) {
            return UShort.b(s10);
        }
        R rInvoke = selector.invoke(UShort.b(s10));
        int i10 = 1;
        if (1 <= iPe) {
            while (true) {
                short s11 = sArr[i10];
                Comparable comparable = (Comparable) a.a(s11, s11, selector);
                if (rInvoke.compareTo(comparable) < 0) {
                    s10 = s11;
                    rInvoke = comparable;
                }
                if (i10 == iPe) {
                    break;
                }
                i10++;
            }
        }
        return UShort.b(s10);
    }

    @SinceKotlin(version = "1.3")
    @ExperimentalUnsignedTypes
    @Deprecated(message = "Use maxWithOrNull instead.", replaceWith = @ReplaceWith(expression = "this.maxWithOrNull(comparator)", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ UByte y(byte[] bArr, Comparator comparator) {
        Intrinsics.p(bArr, "$v$c$kotlin-UByteArray$-$this$maxWith$0");
        Intrinsics.p(comparator, "comparator");
        return i.G6(bArr, comparator);
    }

    @SinceKotlin(version = "1.3")
    @ExperimentalUnsignedTypes
    @Deprecated(message = "Use maxWithOrNull instead.", replaceWith = @ReplaceWith(expression = "this.maxWithOrNull(comparator)", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ UInt z(int[] iArr, Comparator comparator) {
        Intrinsics.p(iArr, "$v$c$kotlin-UIntArray$-$this$maxWith$0");
        Intrinsics.p(comparator, "comparator");
        return i.H6(iArr, comparator);
    }
}