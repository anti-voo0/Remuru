package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextFieldDefaults.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b4\b\u0007\u0018\u00002\u00020\u0001Bß\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0002\u0012\u0006\u0010\u0016\u001a\u00020\u0002\u0012\u0006\u0010\u0017\u001a\u00020\u0002\u0012\u0006\u0010\u0018\u001a\u00020\u0002\u0012\u0006\u0010\u0019\u001a\u00020\u0002\u0012\u0006\u0010\u001a\u001a\u00020\u0002\u0012\u0006\u0010\u001b\u001a\u00020\u0002\u0012\u0006\u0010\u001c\u001a\u00020\u0002\u0012\u0006\u0010\u001d\u001a\u00020\u0002\u0012\u0006\u0010\u001e\u001a\u00020\u0002\u0012\u0006\u0010\u001f\u001a\u00020\u0002\u0012\u0006\u0010 \u001a\u00020\u0002\u0012\u0006\u0010!\u001a\u00020\u0002\u0012\u0006\u0010\"\u001a\u00020\u0002\u0012\u0006\u0010#\u001a\u00020\u0002\u0012\u0006\u0010$\u001a\u00020\u0002\u0012\u0006\u0010%\u001a\u00020\u0002\u0012\u0006\u0010&\u001a\u00020\u0002\u0012\u0006\u0010'\u001a\u00020\u0002\u0012\u0006\u0010(\u001a\u00020\u0002\u0012\u0006\u0010)\u001a\u00020\u0002\u0012\u0006\u0010*\u001a\u00020\u0002\u0012\u0006\u0010+\u001a\u00020\u0002\u0012\u0006\u0010,\u001a\u00020\u0002\u0012\u0006\u0010-\u001a\u00020\u0002\u0012\u0006\u0010.\u001a\u00020\u0002¢\u0006\u0004\b/\u00100J½\u0003\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u00022\b\b\u0002\u0010\u0013\u001a\u00020\u00022\b\b\u0002\u0010\u0014\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010\u0016\u001a\u00020\u00022\b\b\u0002\u0010\u0017\u001a\u00020\u00022\b\b\u0002\u0010\u0018\u001a\u00020\u00022\b\b\u0002\u0010\u0019\u001a\u00020\u00022\b\b\u0002\u0010\u001a\u001a\u00020\u00022\b\b\u0002\u0010\u001b\u001a\u00020\u00022\b\b\u0002\u0010\u001c\u001a\u00020\u00022\b\b\u0002\u0010\u001d\u001a\u00020\u00022\b\b\u0002\u0010\u001e\u001a\u00020\u00022\b\b\u0002\u0010\u001f\u001a\u00020\u00022\b\b\u0002\u0010 \u001a\u00020\u00022\b\b\u0002\u0010!\u001a\u00020\u00022\b\b\u0002\u0010\"\u001a\u00020\u00022\b\b\u0002\u0010#\u001a\u00020\u00022\b\b\u0002\u0010$\u001a\u00020\u00022\b\b\u0002\u0010%\u001a\u00020\u00022\b\b\u0002\u0010&\u001a\u00020\u00022\b\b\u0002\u0010'\u001a\u00020\u00022\b\b\u0002\u0010(\u001a\u00020\u00022\b\b\u0002\u0010)\u001a\u00020\u00022\b\b\u0002\u0010*\u001a\u00020\u00022\b\b\u0002\u0010+\u001a\u00020\u00022\b\b\u0002\u0010,\u001a\u00020\u00022\b\b\u0002\u0010-\u001a\u00020\u00022\b\b\u0002\u0010.\u001a\u00020\u0002¢\u0006\u0004\b1\u00102J#\u00105\u001a\u00020\r*\u0004\u0018\u00010\r2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\r03H\u0000¢\u0006\u0004\b5\u00106J'\u0010;\u001a\u00020\u00022\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u0002072\u0006\u0010:\u001a\u000207H\u0001¢\u0006\u0004\b;\u0010<J'\u0010=\u001a\u00020\u00022\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u0002072\u0006\u0010:\u001a\u000207H\u0001¢\u0006\u0004\b=\u0010<J'\u0010>\u001a\u00020\u00022\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u0002072\u0006\u0010:\u001a\u000207H\u0001¢\u0006\u0004\b>\u0010<J'\u0010?\u001a\u00020\u00022\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u0002072\u0006\u0010:\u001a\u000207H\u0001¢\u0006\u0004\b?\u0010<J'\u0010@\u001a\u00020\u00022\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u0002072\u0006\u0010:\u001a\u000207H\u0001¢\u0006\u0004\b@\u0010<J'\u0010A\u001a\u00020\u00022\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u0002072\u0006\u0010:\u001a\u000207H\u0001¢\u0006\u0004\bA\u0010<J'\u0010B\u001a\u00020\u00022\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u0002072\u0006\u0010:\u001a\u000207H\u0001¢\u0006\u0004\bB\u0010<J'\u0010C\u001a\u00020\u00022\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u0002072\u0006\u0010:\u001a\u000207H\u0001¢\u0006\u0004\bC\u0010<J'\u0010D\u001a\u00020\u00022\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u0002072\u0006\u0010:\u001a\u000207H\u0001¢\u0006\u0004\bD\u0010<J'\u0010E\u001a\u00020\u00022\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u0002072\u0006\u0010:\u001a\u000207H\u0001¢\u0006\u0004\bE\u0010<J\u0017\u0010F\u001a\u00020\u00022\u0006\u00109\u001a\u000207H\u0001¢\u0006\u0004\bF\u0010GJ\u001a\u0010I\u001a\u0002072\b\u0010H\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\bI\u0010JJ\u000f\u0010L\u001a\u00020KH\u0016¢\u0006\u0004\bL\u0010MR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b?\u0010O\u001a\u0004\bR\u0010QR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u0010O\u001a\u0004\bS\u0010QR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bT\u0010O\u001a\u0004\bU\u0010QR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bV\u0010O\u001a\u0004\bW\u0010QR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bF\u0010O\u001a\u0004\bX\u0010QR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bY\u0010O\u001a\u0004\bZ\u0010QR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bZ\u0010O\u001a\u0004\b[\u0010QR\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\\\u0010O\u001a\u0004\bY\u0010QR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b]\u0010O\u001a\u0004\b^\u0010QR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010bR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bc\u0010O\u001a\u0004\bd\u0010QR\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\be\u0010O\u001a\u0004\bf\u0010QR\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bg\u0010O\u001a\u0004\b\\\u0010QR\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bh\u0010O\u001a\u0004\bi\u0010QR\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bS\u0010O\u001a\u0004\bj\u0010QR\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bk\u0010O\u001a\u0004\bl\u0010QR\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b[\u0010O\u001a\u0004\b_\u0010QR\u0017\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b^\u0010O\u001a\u0004\bm\u0010QR\u0017\u0010\u0017\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bi\u0010O\u001a\u0004\bn\u0010QR\u0017\u0010\u0018\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bo\u0010O\u001a\u0004\bp\u0010QR\u0017\u0010\u0019\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bm\u0010O\u001a\u0004\bk\u0010QR\u0017\u0010\u001a\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bq\u0010O\u001a\u0004\br\u0010QR\u0017\u0010\u001b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bs\u0010O\u001a\u0004\bt\u0010QR\u0017\u0010\u001c\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bu\u0010O\u001a\u0004\bv\u0010QR\u0017\u0010\u001d\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bw\u0010O\u001a\u0004\b]\u0010QR\u0017\u0010\u001e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bU\u0010O\u001a\u0004\bo\u0010QR\u0017\u0010\u001f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\br\u0010O\u001a\u0004\bx\u0010QR\u0017\u0010 \u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bW\u0010O\u001a\u0004\by\u0010QR\u0017\u0010!\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bd\u0010O\u001a\u0004\bc\u0010QR\u0017\u0010\"\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bt\u0010O\u001a\u0004\bq\u0010QR\u0017\u0010#\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bj\u0010O\u001a\u0004\bO\u0010QR\u0017\u0010$\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bx\u0010O\u001a\u0004\bz\u0010QR\u0017\u0010%\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b{\u0010O\u001a\u0004\bh\u0010QR\u0017\u0010&\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b|\u0010O\u001a\u0004\bw\u0010QR\u0017\u0010'\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bO\u0010O\u001a\u0004\b{\u0010QR\u0017\u0010(\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bP\u0010O\u001a\u0004\b}\u0010QR\u0017\u0010)\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bn\u0010O\u001a\u0004\be\u0010QR\u0017\u0010*\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\ba\u0010O\u001a\u0004\bs\u0010QR\u0017\u0010+\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bX\u0010O\u001a\u0004\b|\u0010QR\u0017\u0010,\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bf\u0010O\u001a\u0004\b~\u0010QR\u0017\u0010-\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bv\u0010O\u001a\u0004\bg\u0010QR\u0017\u0010.\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bl\u0010O\u001a\u0004\bu\u0010Q¨\u0006\u007f"}, d2 = {"Landroidx/compose/material3/j40;", "", "Landroidx/compose/ui/graphics/h2;", "focusedTextColor", "unfocusedTextColor", "disabledTextColor", "errorTextColor", "focusedContainerColor", "unfocusedContainerColor", "disabledContainerColor", "errorContainerColor", "cursorColor", "errorCursorColor", "Landroidx/compose/foundation/text/selection/v5;", "textSelectionColors", "focusedIndicatorColor", "unfocusedIndicatorColor", "disabledIndicatorColor", "errorIndicatorColor", "focusedLeadingIconColor", "unfocusedLeadingIconColor", "disabledLeadingIconColor", "errorLeadingIconColor", "focusedTrailingIconColor", "unfocusedTrailingIconColor", "disabledTrailingIconColor", "errorTrailingIconColor", "focusedLabelColor", "unfocusedLabelColor", "disabledLabelColor", "errorLabelColor", "focusedPlaceholderColor", "unfocusedPlaceholderColor", "disabledPlaceholderColor", "errorPlaceholderColor", "focusedSupportingTextColor", "unfocusedSupportingTextColor", "disabledSupportingTextColor", "errorSupportingTextColor", "focusedPrefixColor", "unfocusedPrefixColor", "disabledPrefixColor", "errorPrefixColor", "focusedSuffixColor", "unfocusedSuffixColor", "disabledSuffixColor", "errorSuffixColor", "<init>", "(JJJJJJJJJJLandroidx/compose/foundation/text/selection/v5;JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "c", "(JJJJJJJJJJLandroidx/compose/foundation/text/selection/v5;JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJ)Landroidx/compose/material3/j40;", "Lkotlin/Function0;", "block", "e0", "(Landroidx/compose/foundation/text/selection/v5;Lkotlin/jvm/functions/Function0;)Landroidx/compose/foundation/text/selection/v5;", "", "enabled", "isError", "focused", "Z", "(ZZZ)J", "g0", "X", "b", "a0", "Y", "f0", "d0", "b0", "c0", "f", "(Z)J", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "J", "K", "()J", "V", "p", "d", "A", "e", "C", "N", "g", "h", "r", "i", "j", "s", "k", "Landroidx/compose/foundation/text/selection/v5;", "M", "()Landroidx/compose/foundation/text/selection/v5;", "l", "D", "m", "O", "n", "o", "t", "F", "q", "Q", "v", "L", "u", "W", "w", "B", "x", "E", "y", "P", "z", "G", "R", "U", "H", "I", "S", "T", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldDefaults.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldDefaults.kt\nandroidx/compose/material3/TextFieldColors\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,2045:1\n646#2:2046\n635#2:2047\n646#2:2048\n635#2:2049\n646#2:2050\n635#2:2051\n646#2:2052\n635#2:2053\n646#2:2054\n635#2:2055\n646#2:2056\n635#2:2057\n646#2:2058\n635#2:2059\n646#2:2060\n635#2:2061\n646#2:2062\n635#2:2063\n646#2:2064\n635#2:2065\n646#2:2066\n635#2:2067\n646#2:2068\n635#2:2069\n646#2:2070\n635#2:2071\n646#2:2072\n635#2:2073\n646#2:2074\n635#2:2075\n646#2:2076\n635#2:2077\n646#2:2078\n635#2:2079\n646#2:2080\n635#2:2081\n646#2:2082\n635#2:2083\n646#2:2084\n635#2:2085\n646#2:2086\n635#2:2087\n646#2:2088\n635#2:2089\n646#2:2090\n635#2:2091\n646#2:2092\n635#2:2093\n646#2:2094\n635#2:2095\n646#2:2096\n635#2:2097\n646#2:2098\n635#2:2099\n646#2:2100\n635#2:2101\n646#2:2102\n635#2:2103\n646#2:2104\n635#2:2105\n646#2:2106\n635#2:2107\n646#2:2108\n635#2:2109\n646#2:2110\n635#2:2111\n646#2:2112\n635#2:2113\n646#2:2114\n635#2:2115\n646#2:2116\n635#2:2117\n646#2:2118\n635#2:2119\n646#2:2120\n635#2:2121\n646#2:2122\n635#2:2123\n646#2:2124\n635#2:2125\n646#2:2126\n635#2:2127\n646#2:2128\n635#2:2129\n*S KotlinDebug\n*F\n+ 1 TextFieldDefaults.kt\nandroidx/compose/material3/TextFieldColors\n*L\n1645#1:2046\n1645#1:2047\n1646#1:2048\n1646#1:2049\n1647#1:2050\n1647#1:2051\n1648#1:2052\n1648#1:2053\n1649#1:2054\n1649#1:2055\n1650#1:2056\n1650#1:2057\n1651#1:2058\n1651#1:2059\n1652#1:2060\n1652#1:2061\n1653#1:2062\n1653#1:2063\n1654#1:2064\n1654#1:2065\n1656#1:2066\n1656#1:2067\n1657#1:2068\n1657#1:2069\n1658#1:2070\n1658#1:2071\n1659#1:2072\n1659#1:2073\n1660#1:2074\n1660#1:2075\n1661#1:2076\n1661#1:2077\n1662#1:2078\n1662#1:2079\n1663#1:2080\n1663#1:2081\n1664#1:2082\n1664#1:2083\n1665#1:2084\n1665#1:2085\n1666#1:2086\n1666#1:2087\n1667#1:2088\n1667#1:2089\n1668#1:2090\n1668#1:2091\n1669#1:2092\n1669#1:2093\n1670#1:2094\n1670#1:2095\n1671#1:2096\n1671#1:2097\n1672#1:2098\n1672#1:2099\n1673#1:2100\n1673#1:2101\n1674#1:2102\n1674#1:2103\n1675#1:2104\n1675#1:2105\n1676#1:2106\n1676#1:2107\n1677#1:2108\n1677#1:2109\n1678#1:2110\n1678#1:2111\n1679#1:2112\n1679#1:2113\n1680#1:2114\n1680#1:2115\n1681#1:2116\n1681#1:2117\n1682#1:2118\n1682#1:2119\n1683#1:2120\n1683#1:2121\n1684#1:2122\n1684#1:2123\n1685#1:2124\n1685#1:2125\n1686#1:2126\n1686#1:2127\n1687#1:2128\n1687#1:2129\n*E\n"})
public final class j40 {
    public static final int R = 0;
    private final long A;
    private final long B;
    private final long C;
    private final long D;
    private final long E;
    private final long F;
    private final long G;
    private final long H;
    private final long I;
    private final long J;
    private final long K;
    private final long L;
    private final long M;
    private final long N;
    private final long O;
    private final long P;
    private final long Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f23726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f23727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f23728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f23729d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f23730e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f23731f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f23732g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f23733h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f23734i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f23735j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.text.selection.v5 f23736k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f23737l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final long f23738m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final long f23739n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final long f23740o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final long f23741p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final long f23742q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final long f23743r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final long f23744s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final long f23745t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final long f23746u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final long f23747v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final long f23748w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final long f23749x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final long f23750y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final long f23751z;

    public /* synthetic */ j40(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, androidx.compose.foundation.text.selection.v5 v5Var, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, long j46, long j47, long j48, long j49, long j50, long j51, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, v5Var, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, j30, j31, j32, j33, j34, j35, j36, j37, j38, j39, j40, j41, j42, j43, j44, j45, j46, j47, j48, j49, j50, j51);
    }

    public static androidx.compose.foundation.text.selection.v5 a(j40 j40Var) {
        return j40Var.f23736k;
    }

    public static /* synthetic */ j40 d(j40 j40Var, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, androidx.compose.foundation.text.selection.v5 v5Var, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, long j46, long j47, long j48, long j49, long j50, long j51, int i10, int i11, Object obj) {
        long j52;
        long j53;
        long j54 = (i10 & 1) != 0 ? j40Var.f23726a : j10;
        long j55 = (i10 & 2) != 0 ? j40Var.f23727b : j11;
        long j56 = (i10 & 4) != 0 ? j40Var.f23728c : j12;
        long j57 = (i10 & 8) != 0 ? j40Var.f23729d : j13;
        long j58 = (i10 & 16) != 0 ? j40Var.f23730e : j14;
        long j59 = (i10 & 32) != 0 ? j40Var.f23731f : j15;
        if ((i10 & 64) != 0) {
            j52 = j54;
            j53 = j40Var.f23732g;
        } else {
            j52 = j54;
            j53 = j16;
        }
        return j40Var.c(j52, j55, j56, j57, j58, j59, j53, (i10 & 128) != 0 ? j40Var.f23733h : j17, (i10 & 256) != 0 ? j40Var.f23734i : j18, (i10 & 512) != 0 ? j40Var.f23735j : j19, (i10 & 1024) != 0 ? j40Var.f23736k : v5Var, (i10 & 2048) != 0 ? j40Var.f23737l : j20, (i10 & 4096) != 0 ? j40Var.f23738m : j21, (i10 & 8192) != 0 ? j40Var.f23739n : j22, (i10 & 16384) != 0 ? j40Var.f23740o : j23, (i10 & 32768) != 0 ? j40Var.f23741p : j24, (i10 & 65536) != 0 ? j40Var.f23742q : j25, (i10 & 131072) != 0 ? j40Var.f23743r : j26, (i10 & 262144) != 0 ? j40Var.f23744s : j27, (i10 & 524288) != 0 ? j40Var.f23745t : j28, (i10 & 1048576) != 0 ? j40Var.f23746u : j29, (i10 & 2097152) != 0 ? j40Var.f23747v : j30, (i10 & 4194304) != 0 ? j40Var.f23748w : j31, (i10 & 8388608) != 0 ? j40Var.f23749x : j32, (i10 & 16777216) != 0 ? j40Var.f23750y : j33, (i10 & androidx.compose.runtime.composer.linkbuffer.f.f30044c) != 0 ? j40Var.f23751z : j34, (i10 & 67108864) != 0 ? j40Var.A : j35, (i10 & 134217728) != 0 ? j40Var.B : j36, (i10 & 268435456) != 0 ? j40Var.C : j37, (i10 & 536870912) != 0 ? j40Var.D : j38, (i10 & 1073741824) != 0 ? j40Var.E : j39, (i10 & Integer.MIN_VALUE) != 0 ? j40Var.F : j40, (i11 & 1) != 0 ? j40Var.G : j41, (i11 & 2) != 0 ? j40Var.H : j42, (i11 & 4) != 0 ? j40Var.I : j43, (i11 & 8) != 0 ? j40Var.J : j44, (i11 & 16) != 0 ? j40Var.K : j45, (i11 & 32) != 0 ? j40Var.L : j46, (i11 & 64) != 0 ? j40Var.M : j47, (i11 & 128) != 0 ? j40Var.N : j48, (i11 & 256) != 0 ? j40Var.O : j49, (i11 & 512) != 0 ? j40Var.P : j50, (i11 & 1024) != 0 ? j40Var.Q : j51);
    }

    private static final androidx.compose.foundation.text.selection.v5 e(j40 j40Var) {
        return j40Var.f23736k;
    }

    public final long A() {
        return this.f23729d;
    }

    public final long B() {
        return this.f23748w;
    }

    public final long C() {
        return this.f23730e;
    }

    public final long D() {
        return this.f23737l;
    }

    public final long E() {
        return this.f23749x;
    }

    public final long F() {
        return this.f23741p;
    }

    public final long G() {
        return this.B;
    }

    public final long H() {
        return this.J;
    }

    public final long I() {
        return this.N;
    }

    public final long J() {
        return this.F;
    }

    public final long K() {
        return this.f23726a;
    }

    public final long L() {
        return this.f23745t;
    }

    @qd.l
    public final androidx.compose.foundation.text.selection.v5 M() {
        return this.f23736k;
    }

    public final long N() {
        return this.f23731f;
    }

    public final long O() {
        return this.f23738m;
    }

    public final long P() {
        return this.f23750y;
    }

    public final long Q() {
        return this.f23742q;
    }

    public final long R() {
        return this.C;
    }

    public final long S() {
        return this.K;
    }

    public final long T() {
        return this.O;
    }

    public final long U() {
        return this.G;
    }

    public final long V() {
        return this.f23727b;
    }

    public final long W() {
        return this.f23746u;
    }

    @androidx.compose.runtime.a9
    public final long X(boolean z10, boolean z11, boolean z12) {
        return !z10 ? this.f23739n : z11 ? this.f23740o : z12 ? this.f23737l : this.f23738m;
    }

    @androidx.compose.runtime.a9
    public final long Y(boolean z10, boolean z11, boolean z12) {
        return !z10 ? this.f23751z : z11 ? this.A : z12 ? this.f23749x : this.f23750y;
    }

    @androidx.compose.runtime.a9
    public final long Z(boolean z10, boolean z11, boolean z12) {
        return !z10 ? this.f23743r : z11 ? this.f23744s : z12 ? this.f23741p : this.f23742q;
    }

    @androidx.compose.runtime.a9
    public final long a0(boolean z10, boolean z11, boolean z12) {
        return !z10 ? this.D : z11 ? this.E : z12 ? this.B : this.C;
    }

    @androidx.compose.runtime.a9
    public final long b(boolean z10, boolean z11, boolean z12) {
        return !z10 ? this.f23732g : z11 ? this.f23733h : z12 ? this.f23730e : this.f23731f;
    }

    @androidx.compose.runtime.a9
    public final long b0(boolean z10, boolean z11, boolean z12) {
        return !z10 ? this.L : z11 ? this.M : z12 ? this.J : this.K;
    }

    @qd.l
    public final j40 c(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, @qd.m androidx.compose.foundation.text.selection.v5 v5Var, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, long j46, long j47, long j48, long j49, long j50, long j51) {
        return new j40(j10 != 16 ? j10 : this.f23726a, j11 != 16 ? j11 : this.f23727b, j12 != 16 ? j12 : this.f23728c, j13 != 16 ? j13 : this.f23729d, j14 != 16 ? j14 : this.f23730e, j15 != 16 ? j15 : this.f23731f, j16 != 16 ? j16 : this.f23732g, j17 != 16 ? j17 : this.f23733h, j18 != 16 ? j18 : this.f23734i, j19 != 16 ? j19 : this.f23735j, e0(v5Var, new Function0() { // from class: androidx.compose.material3.i40
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return j40.a(this.f22780a);
            }
        }), j20 != 16 ? j20 : this.f23737l, j21 != 16 ? j21 : this.f23738m, j22 != 16 ? j22 : this.f23739n, j23 != 16 ? j23 : this.f23740o, j24 != 16 ? j24 : this.f23741p, j25 != 16 ? j25 : this.f23742q, j26 != 16 ? j26 : this.f23743r, j27 != 16 ? j27 : this.f23744s, j28 != 16 ? j28 : this.f23745t, j29 != 16 ? j29 : this.f23746u, j30 != 16 ? j30 : this.f23747v, j31 != 16 ? j31 : this.f23748w, j32 != 16 ? j32 : this.f23749x, j33 != 16 ? j33 : this.f23750y, j34 != 16 ? j34 : this.f23751z, j35 != 16 ? j35 : this.A, j36 != 16 ? j36 : this.B, j37 != 16 ? j37 : this.C, j38 != 16 ? j38 : this.D, j39 != 16 ? j39 : this.E, j40 != 16 ? j40 : this.F, j41 != 16 ? j41 : this.G, j42 != 16 ? j42 : this.H, j43 != 16 ? j43 : this.I, j44 != 16 ? j44 : this.J, j45 != 16 ? j45 : this.K, j46 != 16 ? j46 : this.L, j47 != 16 ? j47 : this.M, j48 != 16 ? j48 : this.N, j49 != 16 ? j49 : this.O, j50 != 16 ? j50 : this.P, j51 != 16 ? j51 : this.Q);
    }

    @androidx.compose.runtime.a9
    public final long c0(boolean z10, boolean z11, boolean z12) {
        return !z10 ? this.P : z11 ? this.Q : z12 ? this.N : this.O;
    }

    @androidx.compose.runtime.a9
    public final long d0(boolean z10, boolean z11, boolean z12) {
        return !z10 ? this.H : z11 ? this.I : z12 ? this.F : this.G;
    }

    @qd.l
    public final androidx.compose.foundation.text.selection.v5 e0(@qd.m androidx.compose.foundation.text.selection.v5 v5Var, @qd.l Function0<androidx.compose.foundation.text.selection.v5> function0) {
        return v5Var == null ? function0.invoke() : v5Var;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof j40)) {
            return false;
        }
        j40 j40Var = (j40) obj;
        return androidx.compose.ui.graphics.h2.y(this.f23726a, j40Var.f23726a) && ULong.o(this.f23727b, j40Var.f23727b) && ULong.o(this.f23728c, j40Var.f23728c) && ULong.o(this.f23729d, j40Var.f23729d) && ULong.o(this.f23730e, j40Var.f23730e) && ULong.o(this.f23731f, j40Var.f23731f) && ULong.o(this.f23732g, j40Var.f23732g) && ULong.o(this.f23733h, j40Var.f23733h) && ULong.o(this.f23734i, j40Var.f23734i) && ULong.o(this.f23735j, j40Var.f23735j) && Intrinsics.g(this.f23736k, j40Var.f23736k) && ULong.o(this.f23737l, j40Var.f23737l) && ULong.o(this.f23738m, j40Var.f23738m) && ULong.o(this.f23739n, j40Var.f23739n) && ULong.o(this.f23740o, j40Var.f23740o) && ULong.o(this.f23741p, j40Var.f23741p) && ULong.o(this.f23742q, j40Var.f23742q) && ULong.o(this.f23743r, j40Var.f23743r) && ULong.o(this.f23744s, j40Var.f23744s) && ULong.o(this.f23745t, j40Var.f23745t) && ULong.o(this.f23746u, j40Var.f23746u) && ULong.o(this.f23747v, j40Var.f23747v) && ULong.o(this.f23748w, j40Var.f23748w) && ULong.o(this.f23749x, j40Var.f23749x) && ULong.o(this.f23750y, j40Var.f23750y) && ULong.o(this.f23751z, j40Var.f23751z) && ULong.o(this.A, j40Var.A) && ULong.o(this.B, j40Var.B) && ULong.o(this.C, j40Var.C) && ULong.o(this.D, j40Var.D) && ULong.o(this.E, j40Var.E) && ULong.o(this.F, j40Var.F) && ULong.o(this.G, j40Var.G) && ULong.o(this.H, j40Var.H) && ULong.o(this.I, j40Var.I) && ULong.o(this.J, j40Var.J) && ULong.o(this.K, j40Var.K) && ULong.o(this.L, j40Var.L) && ULong.o(this.M, j40Var.M) && ULong.o(this.N, j40Var.N) && ULong.o(this.O, j40Var.O) && ULong.o(this.P, j40Var.P) && ULong.o(this.Q, j40Var.Q);
    }

    @androidx.compose.runtime.a9
    public final long f(boolean z10) {
        return z10 ? this.f23735j : this.f23734i;
    }

    @androidx.compose.runtime.a9
    public final long f0(boolean z10, boolean z11, boolean z12) {
        return !z10 ? this.f23728c : z11 ? this.f23729d : z12 ? this.f23726a : this.f23727b;
    }

    public final long g() {
        return this.f23734i;
    }

    @androidx.compose.runtime.a9
    public final long g0(boolean z10, boolean z11, boolean z12) {
        return !z10 ? this.f23747v : z11 ? this.f23748w : z12 ? this.f23745t : this.f23746u;
    }

    public final long h() {
        return this.f23732g;
    }

    public int hashCode() {
        return ULong.u(this.Q) + androidx.compose.animation.d1.a(this.P, androidx.compose.animation.d1.a(this.O, androidx.compose.animation.d1.a(this.N, androidx.compose.animation.d1.a(this.M, androidx.compose.animation.d1.a(this.L, androidx.compose.animation.d1.a(this.K, androidx.compose.animation.d1.a(this.J, androidx.compose.animation.d1.a(this.I, androidx.compose.animation.d1.a(this.H, androidx.compose.animation.d1.a(this.G, androidx.compose.animation.d1.a(this.F, androidx.compose.animation.d1.a(this.E, androidx.compose.animation.d1.a(this.D, androidx.compose.animation.d1.a(this.C, androidx.compose.animation.d1.a(this.B, androidx.compose.animation.d1.a(this.A, (ULong.u(this.f23751z) + androidx.compose.animation.d1.a(this.f23750y, androidx.compose.animation.d1.a(this.f23749x, androidx.compose.animation.d1.a(this.f23748w, androidx.compose.animation.d1.a(this.f23747v, androidx.compose.animation.d1.a(this.f23746u, androidx.compose.animation.d1.a(this.f23745t, androidx.compose.animation.d1.a(this.f23744s, androidx.compose.animation.d1.a(this.f23743r, androidx.compose.animation.d1.a(this.f23742q, androidx.compose.animation.d1.a(this.f23741p, androidx.compose.animation.d1.a(this.f23740o, androidx.compose.animation.d1.a(this.f23739n, androidx.compose.animation.d1.a(this.f23738m, androidx.compose.animation.d1.a(this.f23737l, (this.f23736k.hashCode() + androidx.compose.animation.d1.a(this.f23735j, androidx.compose.animation.d1.a(this.f23734i, androidx.compose.animation.d1.a(this.f23733h, androidx.compose.animation.d1.a(this.f23732g, androidx.compose.animation.d1.a(this.f23731f, androidx.compose.animation.d1.a(this.f23730e, androidx.compose.animation.d1.a(this.f23729d, androidx.compose.animation.d1.a(this.f23728c, androidx.compose.animation.d1.a(this.f23727b, androidx.compose.ui.graphics.h2.K(this.f23726a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31)) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31)) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final long i() {
        return this.f23739n;
    }

    public final long j() {
        return this.f23751z;
    }

    public final long k() {
        return this.f23743r;
    }

    public final long l() {
        return this.D;
    }

    public final long m() {
        return this.L;
    }

    public final long n() {
        return this.P;
    }

    public final long o() {
        return this.H;
    }

    public final long p() {
        return this.f23728c;
    }

    public final long q() {
        return this.f23747v;
    }

    public final long r() {
        return this.f23733h;
    }

    public final long s() {
        return this.f23735j;
    }

    public final long t() {
        return this.f23740o;
    }

    public final long u() {
        return this.A;
    }

    public final long v() {
        return this.f23744s;
    }

    public final long w() {
        return this.E;
    }

    public final long x() {
        return this.M;
    }

    public final long y() {
        return this.Q;
    }

    public final long z() {
        return this.I;
    }

    private j40(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, androidx.compose.foundation.text.selection.v5 v5Var, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, long j46, long j47, long j48, long j49, long j50, long j51) {
        this.f23726a = j10;
        this.f23727b = j11;
        this.f23728c = j12;
        this.f23729d = j13;
        this.f23730e = j14;
        this.f23731f = j15;
        this.f23732g = j16;
        this.f23733h = j17;
        this.f23734i = j18;
        this.f23735j = j19;
        this.f23736k = v5Var;
        this.f23737l = j20;
        this.f23738m = j21;
        this.f23739n = j22;
        this.f23740o = j23;
        this.f23741p = j24;
        this.f23742q = j25;
        this.f23743r = j26;
        this.f23744s = j27;
        this.f23745t = j28;
        this.f23746u = j29;
        this.f23747v = j30;
        this.f23748w = j31;
        this.f23749x = j32;
        this.f23750y = j33;
        this.f23751z = j34;
        this.A = j35;
        this.B = j36;
        this.C = j37;
        this.D = j38;
        this.E = j39;
        this.F = j40;
        this.G = j41;
        this.H = j42;
        this.I = j43;
        this.J = j44;
        this.K = j45;
        this.L = j46;
        this.M = j47;
        this.N = j48;
        this.O = j49;
        this.P = j50;
        this.Q = j51;
    }
}