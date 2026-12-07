package kotlin.text;

import java.util.Set;
import kotlin.Metadata;
import kotlin.internal.InlineOnly;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RegexExtensions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0004\u001a\u0014\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0087\b¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001c\u0010\u0006\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0087\b¢\u0006\u0004\b\u0006\u0010\u0007\u001a\"\u0010\n\u001a\u00020\u0001*\u00020\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\bH\u0087\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"", "Lkotlin/text/Regex;", "z", "(Ljava/lang/String;)Lkotlin/text/Regex;", "Lkotlin/text/RegexOption;", "option", "B", "(Ljava/lang/String;Lkotlin/text/RegexOption;)Lkotlin/text/Regex;", "", "options", "A", "(Ljava/lang/String;Ljava/util/Set;)Lkotlin/text/Regex;", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/text/StringsKt")
class n extends m {
    @InlineOnly
    private static final Regex A(String str, Set<? extends RegexOption> options) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(options, "options");
        return new Regex(str, options);
    }

    @InlineOnly
    private static final Regex B(String str, RegexOption option) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(option, "option");
        return new Regex(str, option);
    }

    @InlineOnly
    private static final Regex z(String str) {
        Intrinsics.p(str, "<this>");
        return new Regex(str);
    }
}