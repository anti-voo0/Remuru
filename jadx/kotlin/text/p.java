package kotlin.text;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.ReplaceWith;
import kotlin.SinceKotlin;
import kotlin.Unit;
import kotlin.internal.InlineOnly;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StringBuilder.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0010\u0019\n\u0002\b\u0007\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a&\u0010\u0004\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0087\b¢\u0006\u0004\b\u0004\u0010\u0005\u001a=\u0010\u000b\u001a\u00020\n2\u001b\u0010\t\u001a\u0017\u0012\b\u0012\u00060\u0000j\u0002`\u0001\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b\u000b\u0010\f\u001aE\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u001b\u0010\t\u001a\u0017\u0012\b\u0012\u00060\u0000j\u0002`\u0001\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a1\u0010\u0013\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\u0016\u0010\u0012\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\n0\u0011\"\u0004\u0018\u00010\n¢\u0006\u0004\b\u0013\u0010\u0014\u001a1\u0010\u0015\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\u0016\u0010\u0012\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00020\u0011\"\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a4\u0010\u001b\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\rH\u0087\b¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001c\u0010\u001d\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u0001H\u0087\b¢\u0006\u0004\b\u001d\u0010\u001e\u001a&\u0010 \u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\b\u0010\u0012\u001a\u0004\u0018\u00010\u001fH\u0087\b¢\u0006\u0004\b \u0010!\u001a&\u0010\"\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\b\u0010\u0012\u001a\u0004\u0018\u00010\nH\u0087\b¢\u0006\u0004\b\"\u0010#\u001a&\u0010$\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002H\u0087\b¢\u0006\u0004\b$\u0010\u0005\u001a$\u0010%\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0012\u001a\u00020\u0017H\u0087\b¢\u0006\u0004\b%\u0010&\u001a$\u0010(\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0012\u001a\u00020'H\u0087\b¢\u0006\u0004\b(\u0010)\u001a$\u0010+\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0012\u001a\u00020*H\u0087\b¢\u0006\u0004\b+\u0010,\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006-"}, d2 = {"Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "", "obj", "r0", "(Ljava/lang/StringBuilder;Ljava/lang/Object;)Ljava/lang/StringBuilder;", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "builderAction", "", "D0", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "", "capacity", "C0", "(ILkotlin/jvm/functions/Function1;)Ljava/lang/String;", "", "value", "u0", "(Ljava/lang/StringBuilder;[Ljava/lang/String;)Ljava/lang/StringBuilder;", "t0", "(Ljava/lang/StringBuilder;[Ljava/lang/Object;)Ljava/lang/StringBuilder;", "", "str", "offset", "len", "s0", "(Ljava/lang/StringBuilder;[CII)Ljava/lang/StringBuilder;", "v0", "(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder;", "", "x0", "(Ljava/lang/StringBuilder;Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;", "z0", "(Ljava/lang/StringBuilder;Ljava/lang/String;)Ljava/lang/StringBuilder;", "y0", "B0", "(Ljava/lang/StringBuilder;[C)Ljava/lang/StringBuilder;", "", "w0", "(Ljava/lang/StringBuilder;C)Ljava/lang/StringBuilder;", "", "A0", "(Ljava/lang/StringBuilder;Z)Ljava/lang/StringBuilder;", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/text/StringsKt")
class p extends o {
    @SinceKotlin(version = "1.4")
    @InlineOnly
    private static final StringBuilder A0(StringBuilder sb2, boolean z10) {
        Intrinsics.p(sb2, "<this>");
        sb2.append(z10);
        sb2.append('\n');
        return sb2;
    }

    @SinceKotlin(version = "1.4")
    @InlineOnly
    private static final StringBuilder B0(StringBuilder sb2, char[] value) {
        Intrinsics.p(sb2, "<this>");
        Intrinsics.p(value, "value");
        sb2.append(value);
        sb2.append('\n');
        return sb2;
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final String C0(int i10, Function1<? super StringBuilder, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        StringBuilder sb2 = new StringBuilder(i10);
        builderAction.invoke(sb2);
        return sb2.toString();
    }

    @InlineOnly
    private static final String D0(Function1<? super StringBuilder, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        StringBuilder sb2 = new StringBuilder();
        builderAction.invoke(sb2);
        return sb2.toString();
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Use append(value: Any?) instead", replaceWith = @ReplaceWith(expression = "append(value = obj)", imports = {}))
    @InlineOnly
    private static final StringBuilder r0(StringBuilder sb2, Object obj) {
        Intrinsics.p(sb2, "<this>");
        sb2.append(obj);
        return sb2;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Use appendRange instead.", replaceWith = @ReplaceWith(expression = "this.appendRange(str, offset, offset + len)", imports = {}))
    @InlineOnly
    private static final StringBuilder s0(StringBuilder sb2, char[] str, int i10, int i11) {
        Intrinsics.p(sb2, "<this>");
        Intrinsics.p(str, "str");
        throw new NotImplementedError(null, 1, null);
    }

    @qd.l
    public static final StringBuilder t0(@qd.l StringBuilder sb2, @qd.l Object... value) {
        Intrinsics.p(sb2, "<this>");
        Intrinsics.p(value, "value");
        for (Object obj : value) {
            sb2.append(obj);
        }
        return sb2;
    }

    @qd.l
    public static final StringBuilder u0(@qd.l StringBuilder sb2, @qd.l String... value) {
        Intrinsics.p(sb2, "<this>");
        Intrinsics.p(value, "value");
        for (String str : value) {
            sb2.append(str);
        }
        return sb2;
    }

    @SinceKotlin(version = "1.4")
    @InlineOnly
    private static final StringBuilder v0(StringBuilder sb2) {
        Intrinsics.p(sb2, "<this>");
        sb2.append('\n');
        return sb2;
    }

    @SinceKotlin(version = "1.4")
    @InlineOnly
    private static final StringBuilder w0(StringBuilder sb2, char c10) {
        Intrinsics.p(sb2, "<this>");
        sb2.append(c10);
        sb2.append('\n');
        return sb2;
    }

    @SinceKotlin(version = "1.4")
    @InlineOnly
    private static final StringBuilder x0(StringBuilder sb2, CharSequence charSequence) {
        Intrinsics.p(sb2, "<this>");
        sb2.append(charSequence);
        sb2.append('\n');
        return sb2;
    }

    @SinceKotlin(version = "1.4")
    @InlineOnly
    private static final StringBuilder y0(StringBuilder sb2, Object obj) {
        Intrinsics.p(sb2, "<this>");
        sb2.append(obj);
        sb2.append('\n');
        return sb2;
    }

    @SinceKotlin(version = "1.4")
    @InlineOnly
    private static final StringBuilder z0(StringBuilder sb2, String str) {
        Intrinsics.p(sb2, "<this>");
        sb2.append(str);
        sb2.append('\n');
        return sb2;
    }
}