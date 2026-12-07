package kotlin.text;

import java.io.IOException;
import kotlin.Deprecated;
import kotlin.DeprecatedSinceKotlin;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.SinceKotlin;
import kotlin.internal.InlineOnly;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: StringBuilderJVM.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\f\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0019\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\u001a$\u0010\u0004\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0087\b¢\u0006\u0004\b\u0004\u0010\u0005\u001a$\u0010\u0007\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0003\u001a\u00020\u0006H\u0087\b¢\u0006\u0004\b\u0007\u0010\b\u001a,\u0010\u000b\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0087\b¢\u0006\u0004\b\u000b\u0010\f\u001a,\u0010\r\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0006H\u0087\b¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u000f\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u0001H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a(\u0010\u0013\u001a\u00020\u0012*\u00060\u0000j\u0002`\u00012\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0011H\u0087\n¢\u0006\u0004\b\u0013\u0010\u0014\u001a4\u0010\u0018\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0017H\u0087\b¢\u0006\u0004\b\u0018\u0010\u0019\u001a$\u0010\u001a\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\u0006\u0010\n\u001a\u00020\tH\u0087\b¢\u0006\u0004\b\u001a\u0010\u001b\u001a,\u0010\u001c\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\tH\u0087\b¢\u0006\u0004\b\u001c\u0010\u001d\u001a>\u0010!\u001a\u00020\u0012*\u00060\u0000j\u0002`\u00012\u0006\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010 \u001a\u00020\t2\b\b\u0002\u0010\u0015\u001a\u00020\t2\b\b\u0002\u0010\u0016\u001a\u00020\tH\u0087\b¢\u0006\u0004\b!\u0010\"\u001a4\u0010#\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0003\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\tH\u0087\b¢\u0006\u0004\b#\u0010$\u001a4\u0010&\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0003\u001a\u00020%2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\tH\u0087\b¢\u0006\u0004\b&\u0010'\u001a<\u0010(\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\tH\u0087\b¢\u0006\u0004\b(\u0010)\u001a<\u0010*\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020%2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\tH\u0087\b¢\u0006\u0004\b*\u0010+\u001a&\u0010-\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010,H\u0087\b¢\u0006\u0004\b-\u0010.\u001a,\u0010/\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\u000e\u0010\u0003\u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u0001H\u0087\b¢\u0006\u0004\b/\u00100\u001a$\u00101\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0003\u001a\u00020\tH\u0087\b¢\u0006\u0004\b1\u0010\u001b\u001a$\u00102\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0003\u001a\u00020\u0006H\u0087\b¢\u0006\u0004\b2\u0010\b\u001a$\u00103\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0087\b¢\u0006\u0004\b3\u0010\u0005\u001a$\u00105\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0003\u001a\u000204H\u0087\b¢\u0006\u0004\b5\u00106\u001a$\u00108\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0003\u001a\u000207H\u0087\b¢\u0006\u0004\b8\u00109\u001a$\u0010;\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0003\u001a\u00020:H\u0087\b¢\u0006\u0004\b;\u0010<\u001a\u001b\u0010?\u001a\u00060=j\u0002`>*\u00060=j\u0002`>H\u0007¢\u0006\u0004\b?\u0010@\u001a&\u0010A\u001a\u00060=j\u0002`>*\u00060=j\u0002`>2\b\u0010\u0003\u001a\u0004\u0018\u00010%H\u0087\b¢\u0006\u0004\bA\u0010B\u001a$\u0010C\u001a\u00060=j\u0002`>*\u00060=j\u0002`>2\u0006\u0010\u0003\u001a\u00020\u0011H\u0087\b¢\u0006\u0004\bC\u0010D\u001a\u001b\u0010E\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u0001H\u0007¢\u0006\u0004\bE\u0010\u0010\u001a&\u0010F\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010,H\u0087\b¢\u0006\u0004\bF\u0010.\u001a&\u0010G\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010%H\u0087\b¢\u0006\u0004\bG\u0010H\u001a&\u0010I\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0017H\u0087\b¢\u0006\u0004\bI\u0010J\u001a&\u0010L\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010KH\u0087\b¢\u0006\u0004\bL\u0010M\u001a,\u0010N\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\u000e\u0010\u0003\u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u0001H\u0087\b¢\u0006\u0004\bN\u00100\u001a$\u0010O\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0003\u001a\u00020\u001eH\u0087\b¢\u0006\u0004\bO\u0010P\u001a$\u0010Q\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0003\u001a\u00020\u0011H\u0087\b¢\u0006\u0004\bQ\u0010R\u001a$\u0010T\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0003\u001a\u00020SH\u0087\b¢\u0006\u0004\bT\u0010U\u001a$\u0010V\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0003\u001a\u00020\tH\u0087\b¢\u0006\u0004\bV\u0010\u001b\u001a$\u0010W\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0003\u001a\u00020\u0006H\u0087\b¢\u0006\u0004\bW\u0010\b\u001a$\u0010X\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0087\b¢\u0006\u0004\bX\u0010\u0005\u001a$\u0010Y\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0003\u001a\u000204H\u0087\b¢\u0006\u0004\bY\u00106\u001a$\u0010Z\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0003\u001a\u000207H\u0087\b¢\u0006\u0004\bZ\u00109\u001a$\u0010[\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0003\u001a\u00020:H\u0087\b¢\u0006\u0004\b[\u0010<¨\u0006\\"}, d2 = {"Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "", "value", "C", "(Ljava/lang/StringBuilder;B)Ljava/lang/StringBuilder;", "", "D", "(Ljava/lang/StringBuilder;S)Ljava/lang/StringBuilder;", "", "index", "j0", "(Ljava/lang/StringBuilder;IB)Ljava/lang/StringBuilder;", "k0", "(Ljava/lang/StringBuilder;IS)Ljava/lang/StringBuilder;", "g0", "(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder;", "", "", "n0", "(Ljava/lang/StringBuilder;IC)V", "startIndex", "endIndex", "", "o0", "(Ljava/lang/StringBuilder;IILjava/lang/String;)Ljava/lang/StringBuilder;", "h0", "(Ljava/lang/StringBuilder;I)Ljava/lang/StringBuilder;", "i0", "(Ljava/lang/StringBuilder;II)Ljava/lang/StringBuilder;", "", "destination", "destinationOffset", "p0", "(Ljava/lang/StringBuilder;[CIII)V", "N", "(Ljava/lang/StringBuilder;[CII)Ljava/lang/StringBuilder;", "", "M", "(Ljava/lang/StringBuilder;Ljava/lang/CharSequence;II)Ljava/lang/StringBuilder;", "m0", "(Ljava/lang/StringBuilder;I[CII)Ljava/lang/StringBuilder;", "l0", "(Ljava/lang/StringBuilder;ILjava/lang/CharSequence;II)Ljava/lang/StringBuilder;", "Ljava/lang/StringBuffer;", "J", "(Ljava/lang/StringBuilder;Ljava/lang/StringBuffer;)Ljava/lang/StringBuilder;", "K", "(Ljava/lang/StringBuilder;Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder;", "H", "L", "E", "", "I", "(Ljava/lang/StringBuilder;J)Ljava/lang/StringBuilder;", "", "G", "(Ljava/lang/StringBuilder;F)Ljava/lang/StringBuilder;", "", "F", "(Ljava/lang/StringBuilder;D)Ljava/lang/StringBuilder;", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "O", "(Ljava/lang/Appendable;)Ljava/lang/Appendable;", "Q", "(Ljava/lang/Appendable;Ljava/lang/CharSequence;)Ljava/lang/Appendable;", "P", "(Ljava/lang/Appendable;C)Ljava/lang/Appendable;", "R", "b0", "Y", "(Ljava/lang/StringBuilder;Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;", "a0", "(Ljava/lang/StringBuilder;Ljava/lang/String;)Ljava/lang/StringBuilder;", "", "Z", "(Ljava/lang/StringBuilder;Ljava/lang/Object;)Ljava/lang/StringBuilder;", "c0", "f0", "(Ljava/lang/StringBuilder;[C)Ljava/lang/StringBuilder;", "T", "(Ljava/lang/StringBuilder;C)Ljava/lang/StringBuilder;", "", "e0", "(Ljava/lang/StringBuilder;Z)Ljava/lang/StringBuilder;", "W", "d0", "S", "X", "V", "U", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/text/StringsKt")
@SourceDebugExtension({"SMAP\nStringBuilderJVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StringBuilderJVM.kt\nkotlin/text/StringsKt__StringBuilderJVMKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,417:1\n1#2:418\n*E\n"})
class o extends n {
    @SinceKotlin(version = "1.9")
    @InlineOnly
    private static final StringBuilder C(StringBuilder sb2, byte b10) {
        Intrinsics.p(sb2, "<this>");
        sb2.append((int) b10);
        return sb2;
    }

    @SinceKotlin(version = "1.9")
    @InlineOnly
    private static final StringBuilder D(StringBuilder sb2, short s10) {
        Intrinsics.p(sb2, "<this>");
        sb2.append((int) s10);
        return sb2;
    }

    @SinceKotlin(version = "1.4")
    @InlineOnly
    private static final StringBuilder E(StringBuilder sb2, byte b10) {
        Intrinsics.p(sb2, "<this>");
        sb2.append((int) b10);
        sb2.append('\n');
        return sb2;
    }

    @SinceKotlin(version = "1.4")
    @InlineOnly
    private static final StringBuilder F(StringBuilder sb2, double d10) {
        Intrinsics.p(sb2, "<this>");
        sb2.append(d10);
        sb2.append('\n');
        return sb2;
    }

    @SinceKotlin(version = "1.4")
    @InlineOnly
    private static final StringBuilder G(StringBuilder sb2, float f10) {
        Intrinsics.p(sb2, "<this>");
        sb2.append(f10);
        sb2.append('\n');
        return sb2;
    }

    @SinceKotlin(version = "1.4")
    @InlineOnly
    private static final StringBuilder H(StringBuilder sb2, int i10) {
        Intrinsics.p(sb2, "<this>");
        sb2.append(i10);
        sb2.append('\n');
        return sb2;
    }

    @SinceKotlin(version = "1.4")
    @InlineOnly
    private static final StringBuilder I(StringBuilder sb2, long j10) {
        Intrinsics.p(sb2, "<this>");
        sb2.append(j10);
        sb2.append('\n');
        return sb2;
    }

    @SinceKotlin(version = "1.4")
    @InlineOnly
    private static final StringBuilder J(StringBuilder sb2, StringBuffer stringBuffer) {
        Intrinsics.p(sb2, "<this>");
        sb2.append(stringBuffer);
        sb2.append('\n');
        return sb2;
    }

    @SinceKotlin(version = "1.4")
    @InlineOnly
    private static final StringBuilder K(StringBuilder sb2, StringBuilder sb3) {
        Intrinsics.p(sb2, "<this>");
        sb2.append((CharSequence) sb3);
        sb2.append('\n');
        return sb2;
    }

    @SinceKotlin(version = "1.4")
    @InlineOnly
    private static final StringBuilder L(StringBuilder sb2, short s10) {
        Intrinsics.p(sb2, "<this>");
        sb2.append((int) s10);
        sb2.append('\n');
        return sb2;
    }

    @SinceKotlin(version = "1.4")
    @InlineOnly
    private static final StringBuilder M(StringBuilder sb2, CharSequence value, int i10, int i11) {
        Intrinsics.p(sb2, "<this>");
        Intrinsics.p(value, "value");
        sb2.append(value, i10, i11);
        return sb2;
    }

    @SinceKotlin(version = "1.4")
    @InlineOnly
    private static final StringBuilder N(StringBuilder sb2, char[] value, int i10, int i11) {
        Intrinsics.p(sb2, "<this>");
        Intrinsics.p(value, "value");
        sb2.append(value, i10, i11 - i10);
        return sb2;
    }

    @Deprecated(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @ReplaceWith(expression = "appendLine()", imports = {}))
    @qd.l
    @DeprecatedSinceKotlin(errorSince = "2.1", warningSince = "1.4")
    public static final Appendable O(@qd.l Appendable appendable) throws IOException {
        Intrinsics.p(appendable, "<this>");
        Appendable appendableAppend = appendable.append(f0.f108827b);
        Intrinsics.o(appendableAppend, "append(...)");
        return appendableAppend;
    }

    @Deprecated(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @ReplaceWith(expression = "appendLine(value)", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "2.1", warningSince = "1.4")
    @InlineOnly
    private static final Appendable P(Appendable appendable, char c10) throws IOException {
        Intrinsics.p(appendable, "<this>");
        Appendable appendableAppend = appendable.append(c10);
        Intrinsics.o(appendableAppend, "append(...)");
        return O(appendableAppend);
    }

    @Deprecated(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @ReplaceWith(expression = "appendLine(value)", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "2.1", warningSince = "1.4")
    @InlineOnly
    private static final Appendable Q(Appendable appendable, CharSequence charSequence) throws IOException {
        Intrinsics.p(appendable, "<this>");
        Appendable appendableAppend = appendable.append(charSequence);
        Intrinsics.o(appendableAppend, "append(...)");
        return O(appendableAppend);
    }

    @Deprecated(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @ReplaceWith(expression = "appendLine()", imports = {}))
    @qd.l
    @DeprecatedSinceKotlin(errorSince = "2.1", warningSince = "1.4")
    public static final StringBuilder R(@qd.l StringBuilder sb2) {
        Intrinsics.p(sb2, "<this>");
        sb2.append(f0.f108827b);
        return sb2;
    }

    @Deprecated(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @ReplaceWith(expression = "appendLine(value)", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "2.1", warningSince = "1.4")
    @InlineOnly
    private static final StringBuilder S(StringBuilder sb2, byte b10) {
        Intrinsics.p(sb2, "<this>");
        sb2.append((int) b10);
        R(sb2);
        return sb2;
    }

    @Deprecated(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @ReplaceWith(expression = "appendLine(value)", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "2.1", warningSince = "1.4")
    @InlineOnly
    private static final StringBuilder T(StringBuilder sb2, char c10) {
        Intrinsics.p(sb2, "<this>");
        sb2.append(c10);
        R(sb2);
        return sb2;
    }

    @Deprecated(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @ReplaceWith(expression = "appendLine(value)", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "2.1", warningSince = "1.4")
    @InlineOnly
    private static final StringBuilder U(StringBuilder sb2, double d10) {
        Intrinsics.p(sb2, "<this>");
        sb2.append(d10);
        R(sb2);
        return sb2;
    }

    @Deprecated(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @ReplaceWith(expression = "appendLine(value)", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "2.1", warningSince = "1.4")
    @InlineOnly
    private static final StringBuilder V(StringBuilder sb2, float f10) {
        Intrinsics.p(sb2, "<this>");
        sb2.append(f10);
        R(sb2);
        return sb2;
    }

    @Deprecated(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @ReplaceWith(expression = "appendLine(value)", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "2.1", warningSince = "1.4")
    @InlineOnly
    private static final StringBuilder W(StringBuilder sb2, int i10) {
        Intrinsics.p(sb2, "<this>");
        sb2.append(i10);
        R(sb2);
        return sb2;
    }

    @Deprecated(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @ReplaceWith(expression = "appendLine(value)", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "2.1", warningSince = "1.4")
    @InlineOnly
    private static final StringBuilder X(StringBuilder sb2, long j10) {
        Intrinsics.p(sb2, "<this>");
        sb2.append(j10);
        R(sb2);
        return sb2;
    }

    @Deprecated(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @ReplaceWith(expression = "appendLine(value)", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "2.1", warningSince = "1.4")
    @InlineOnly
    private static final StringBuilder Y(StringBuilder sb2, CharSequence charSequence) {
        Intrinsics.p(sb2, "<this>");
        sb2.append(charSequence);
        R(sb2);
        return sb2;
    }

    @Deprecated(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @ReplaceWith(expression = "appendLine(value)", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "2.1", warningSince = "1.4")
    @InlineOnly
    private static final StringBuilder Z(StringBuilder sb2, Object obj) {
        Intrinsics.p(sb2, "<this>");
        sb2.append(obj);
        R(sb2);
        return sb2;
    }

    @Deprecated(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @ReplaceWith(expression = "appendLine(value)", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "2.1", warningSince = "1.4")
    @InlineOnly
    private static final StringBuilder a0(StringBuilder sb2, String str) {
        Intrinsics.p(sb2, "<this>");
        sb2.append(str);
        R(sb2);
        return sb2;
    }

    @Deprecated(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @ReplaceWith(expression = "appendLine(value)", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "2.1", warningSince = "1.4")
    @InlineOnly
    private static final StringBuilder b0(StringBuilder sb2, StringBuffer stringBuffer) {
        Intrinsics.p(sb2, "<this>");
        sb2.append(stringBuffer);
        R(sb2);
        return sb2;
    }

    @Deprecated(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @ReplaceWith(expression = "appendLine(value)", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "2.1", warningSince = "1.4")
    @InlineOnly
    private static final StringBuilder c0(StringBuilder sb2, StringBuilder sb3) {
        Intrinsics.p(sb2, "<this>");
        sb2.append((CharSequence) sb3);
        R(sb2);
        return sb2;
    }

    @Deprecated(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @ReplaceWith(expression = "appendLine(value)", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "2.1", warningSince = "1.4")
    @InlineOnly
    private static final StringBuilder d0(StringBuilder sb2, short s10) {
        Intrinsics.p(sb2, "<this>");
        sb2.append((int) s10);
        R(sb2);
        return sb2;
    }

    @Deprecated(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @ReplaceWith(expression = "appendLine(value)", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "2.1", warningSince = "1.4")
    @InlineOnly
    private static final StringBuilder e0(StringBuilder sb2, boolean z10) {
        Intrinsics.p(sb2, "<this>");
        sb2.append(z10);
        R(sb2);
        return sb2;
    }

    @Deprecated(message = "Use appendLine instead. Note that the new method always appends the line feed character '\\n' regardless of the system line separator.", replaceWith = @ReplaceWith(expression = "appendLine(value)", imports = {}))
    @DeprecatedSinceKotlin(errorSince = "2.1", warningSince = "1.4")
    @InlineOnly
    private static final StringBuilder f0(StringBuilder sb2, char[] value) {
        Intrinsics.p(sb2, "<this>");
        Intrinsics.p(value, "value");
        sb2.append(value);
        R(sb2);
        return sb2;
    }

    @SinceKotlin(version = "1.3")
    @qd.l
    public static final StringBuilder g0(@qd.l StringBuilder sb2) {
        Intrinsics.p(sb2, "<this>");
        sb2.setLength(0);
        return sb2;
    }

    @SinceKotlin(version = "1.4")
    @InlineOnly
    private static final StringBuilder h0(StringBuilder sb2, int i10) {
        Intrinsics.p(sb2, "<this>");
        StringBuilder sbDeleteCharAt = sb2.deleteCharAt(i10);
        Intrinsics.o(sbDeleteCharAt, "deleteCharAt(...)");
        return sbDeleteCharAt;
    }

    @SinceKotlin(version = "1.4")
    @InlineOnly
    private static final StringBuilder i0(StringBuilder sb2, int i10, int i11) {
        Intrinsics.p(sb2, "<this>");
        StringBuilder sbDelete = sb2.delete(i10, i11);
        Intrinsics.o(sbDelete, "delete(...)");
        return sbDelete;
    }

    @SinceKotlin(version = "1.9")
    @InlineOnly
    private static final StringBuilder j0(StringBuilder sb2, int i10, byte b10) {
        Intrinsics.p(sb2, "<this>");
        StringBuilder sbInsert = sb2.insert(i10, (int) b10);
        Intrinsics.o(sbInsert, "insert(...)");
        return sbInsert;
    }

    @SinceKotlin(version = "1.9")
    @InlineOnly
    private static final StringBuilder k0(StringBuilder sb2, int i10, short s10) {
        Intrinsics.p(sb2, "<this>");
        StringBuilder sbInsert = sb2.insert(i10, (int) s10);
        Intrinsics.o(sbInsert, "insert(...)");
        return sbInsert;
    }

    @SinceKotlin(version = "1.4")
    @InlineOnly
    private static final StringBuilder l0(StringBuilder sb2, int i10, CharSequence value, int i11, int i12) {
        Intrinsics.p(sb2, "<this>");
        Intrinsics.p(value, "value");
        StringBuilder sbInsert = sb2.insert(i10, value, i11, i12);
        Intrinsics.o(sbInsert, "insert(...)");
        return sbInsert;
    }

    @SinceKotlin(version = "1.4")
    @InlineOnly
    private static final StringBuilder m0(StringBuilder sb2, int i10, char[] value, int i11, int i12) {
        Intrinsics.p(sb2, "<this>");
        Intrinsics.p(value, "value");
        StringBuilder sbInsert = sb2.insert(i10, value, i11, i12 - i11);
        Intrinsics.o(sbInsert, "insert(...)");
        return sbInsert;
    }

    @InlineOnly
    private static final void n0(StringBuilder sb2, int i10, char c10) {
        Intrinsics.p(sb2, "<this>");
        sb2.setCharAt(i10, c10);
    }

    @SinceKotlin(version = "1.4")
    @InlineOnly
    private static final StringBuilder o0(StringBuilder sb2, int i10, int i11, String value) {
        Intrinsics.p(sb2, "<this>");
        Intrinsics.p(value, "value");
        StringBuilder sbReplace = sb2.replace(i10, i11, value);
        Intrinsics.o(sbReplace, "replace(...)");
        return sbReplace;
    }

    @SinceKotlin(version = "1.4")
    @InlineOnly
    private static final void p0(StringBuilder sb2, char[] destination, int i10, int i11, int i12) {
        Intrinsics.p(sb2, "<this>");
        Intrinsics.p(destination, "destination");
        sb2.getChars(i11, i12, destination, i10);
    }

    static /* synthetic */ void q0(StringBuilder sb2, char[] destination, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i10 = 0;
        }
        if ((i13 & 4) != 0) {
            i11 = 0;
        }
        if ((i13 & 8) != 0) {
            i12 = sb2.length();
        }
        Intrinsics.p(sb2, "<this>");
        Intrinsics.p(destination, "destination");
        sb2.getChars(i11, i12, destination, i10);
    }
}