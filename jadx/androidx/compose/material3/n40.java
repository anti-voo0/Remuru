package androidx.compose.material3;

import androidx.compose.foundation.text.input.p;
import androidx.compose.material3.n40;
import androidx.compose.material3.v40;
import androidx.profileinstaller.n;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextFieldDefaults.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b'\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J¢\u0002\u0010$\u001a\u00020#2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2 \b\u0002\u0010\u0015\u001a\u001a\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0010¢\u0006\u0002\b\u0013¢\u0006\u0002\b\u00142\u0015\b\u0002\u0010\u0017\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0016¢\u0006\u0002\b\u00132\u0015\b\u0002\u0010\u0018\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0016¢\u0006\u0002\b\u00132\u0015\b\u0002\u0010\u0019\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0016¢\u0006\u0002\b\u00132\u0015\b\u0002\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0016¢\u0006\u0002\b\u00132\u0015\b\u0002\u0010\u001b\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0016¢\u0006\u0002\b\u00132\u0015\b\u0002\u0010\u001c\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0016¢\u0006\u0002\b\u00132\b\b\u0002\u0010\u001d\u001a\u00020\u00062\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010!\u001a\u00020 2\u0013\b\u0002\u0010\"\u001a\r\u0012\u0004\u0012\u00020\u00120\u0016¢\u0006\u0002\b\u0013H\u0007¢\u0006\u0004\b$\u0010%JY\u0010-\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010'\u001a\u00020&2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010)\u001a\u00020(2\b\b\u0002\u0010+\u001a\u00020*2\b\b\u0002\u0010,\u001a\u00020*H\u0007¢\u0006\u0004\b-\u0010.JU\u00100\u001a\u00020&*\u00020&2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010(2\b\b\u0002\u0010+\u001a\u00020*2\b\b\u0002\u0010,\u001a\u00020*¢\u0006\u0004\b0\u00101J¨\u0002\u00108\u001a\u00020\u00122\u0006\u00103\u001a\u0002022\u0011\u00104\u001a\r\u0012\u0004\u0012\u00020\u00120\u0016¢\u0006\u0002\b\u00132\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u00105\u001a\u00020\u00062\u0006\u00107\u001a\u0002062\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u001d\u001a\u00020\u00062\u0015\b\u0002\u0010\u0015\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0016¢\u0006\u0002\b\u00132\u0015\b\u0002\u0010\u0017\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0016¢\u0006\u0002\b\u00132\u0015\b\u0002\u0010\u0018\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0016¢\u0006\u0002\b\u00132\u0015\b\u0002\u0010\u0019\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0016¢\u0006\u0002\b\u00132\u0015\b\u0002\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0016¢\u0006\u0002\b\u00132\u0015\b\u0002\u0010\u001b\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0016¢\u0006\u0002\b\u00132\u0015\b\u0002\u0010\u001c\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0016¢\u0006\u0002\b\u00132\b\b\u0002\u0010)\u001a\u00020(2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010!\u001a\u00020 2\u0013\b\u0002\u0010\"\u001a\r\u0012\u0004\u0012\u00020\u00120\u0016¢\u0006\u0002\b\u0013H\u0007¢\u0006\u0004\b8\u00109J5\u0010>\u001a\u00020 2\b\b\u0002\u0010:\u001a\u00020*2\b\b\u0002\u0010;\u001a\u00020*2\b\b\u0002\u0010<\u001a\u00020*2\b\b\u0002\u0010=\u001a\u00020*¢\u0006\u0004\b>\u0010?J5\u0010@\u001a\u00020 2\b\b\u0002\u0010:\u001a\u00020*2\b\b\u0002\u0010<\u001a\u00020*2\b\b\u0002\u0010;\u001a\u00020*2\b\b\u0002\u0010=\u001a\u00020*¢\u0006\u0004\b@\u0010?J7\u0010A\u001a\u00020 2\b\b\u0002\u0010:\u001a\u00020*2\b\b\u0002\u0010<\u001a\u00020*2\b\b\u0002\u0010;\u001a\u00020*2\b\b\u0002\u0010=\u001a\u00020*H\u0000¢\u0006\u0004\bA\u0010?J\u000f\u0010B\u001a\u00020\u001eH\u0007¢\u0006\u0004\bB\u0010CJ¿\u0003\u0010q\u001a\u00020\u001e2\b\b\u0002\u0010E\u001a\u00020D2\b\b\u0002\u0010F\u001a\u00020D2\b\b\u0002\u0010G\u001a\u00020D2\b\b\u0002\u0010H\u001a\u00020D2\b\b\u0002\u0010I\u001a\u00020D2\b\b\u0002\u0010J\u001a\u00020D2\b\b\u0002\u0010K\u001a\u00020D2\b\b\u0002\u0010L\u001a\u00020D2\b\b\u0002\u0010M\u001a\u00020D2\b\b\u0002\u0010N\u001a\u00020D2\n\b\u0002\u0010P\u001a\u0004\u0018\u00010O2\b\b\u0002\u0010Q\u001a\u00020D2\b\b\u0002\u0010R\u001a\u00020D2\b\b\u0002\u0010S\u001a\u00020D2\b\b\u0002\u0010T\u001a\u00020D2\b\b\u0002\u0010U\u001a\u00020D2\b\b\u0002\u0010V\u001a\u00020D2\b\b\u0002\u0010W\u001a\u00020D2\b\b\u0002\u0010X\u001a\u00020D2\b\b\u0002\u0010Y\u001a\u00020D2\b\b\u0002\u0010Z\u001a\u00020D2\b\b\u0002\u0010[\u001a\u00020D2\b\b\u0002\u0010\\\u001a\u00020D2\b\b\u0002\u0010]\u001a\u00020D2\b\b\u0002\u0010^\u001a\u00020D2\b\b\u0002\u0010_\u001a\u00020D2\b\b\u0002\u0010`\u001a\u00020D2\b\b\u0002\u0010a\u001a\u00020D2\b\b\u0002\u0010b\u001a\u00020D2\b\b\u0002\u0010c\u001a\u00020D2\b\b\u0002\u0010d\u001a\u00020D2\b\b\u0002\u0010e\u001a\u00020D2\b\b\u0002\u0010f\u001a\u00020D2\b\b\u0002\u0010g\u001a\u00020D2\b\b\u0002\u0010h\u001a\u00020D2\b\b\u0002\u0010i\u001a\u00020D2\b\b\u0002\u0010j\u001a\u00020D2\b\b\u0002\u0010k\u001a\u00020D2\b\b\u0002\u0010l\u001a\u00020D2\b\b\u0002\u0010m\u001a\u00020D2\b\b\u0002\u0010n\u001a\u00020D2\b\b\u0002\u0010o\u001a\u00020D2\b\b\u0002\u0010p\u001a\u00020DH\u0007¢\u0006\u0004\bq\u0010rJ\u001b\u0010u\u001a\u00020\u001e*\u00020s2\u0006\u0010t\u001a\u00020OH\u0000¢\u0006\u0004\bu\u0010vJG\u0010w\u001a\u00020&*\u00020&2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010+\u001a\u00020*2\b\b\u0002\u0010,\u001a\u00020*H\u0007¢\u0006\u0004\bw\u0010xJ9\u0010y\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010)\u001a\u00020(H\u0007¢\u0006\u0004\by\u0010zJ7\u0010{\u001a\u00020 2\b\b\u0002\u0010:\u001a\u00020*2\b\b\u0002\u0010;\u001a\u00020*2\b\b\u0002\u0010<\u001a\u00020*2\b\b\u0002\u0010=\u001a\u00020*H\u0007¢\u0006\u0004\b{\u0010?J7\u0010|\u001a\u00020 2\b\b\u0002\u0010:\u001a\u00020*2\b\b\u0002\u0010<\u001a\u00020*2\b\b\u0002\u0010;\u001a\u00020*2\b\b\u0002\u0010=\u001a\u00020*H\u0007¢\u0006\u0004\b|\u0010?J7\u0010}\u001a\u00020 2\b\b\u0002\u0010:\u001a\u00020*2\b\b\u0002\u0010<\u001a\u00020*2\b\b\u0002\u0010;\u001a\u00020*2\b\b\u0002\u0010=\u001a\u00020*H\u0007¢\u0006\u0004\b}\u0010?R\u001a\u0010\u0082\u0001\u001a\u00020*8\u0006¢\u0006\u000e\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001b\u0010\u0085\u0001\u001a\u00020*8\u0006¢\u0006\u000f\n\u0005\b\u0083\u0001\u0010\u007f\u001a\u0006\b\u0084\u0001\u0010\u0081\u0001R\u001a\u0010\u0087\u0001\u001a\u00020*8\u0006¢\u0006\u000e\n\u0004\b-\u0010\u007f\u001a\u0006\b\u0086\u0001\u0010\u0081\u0001R\u001a\u0010\u0089\u0001\u001a\u00020*8\u0006¢\u0006\u000e\n\u0004\by\u0010\u007f\u001a\u0006\b\u0088\u0001\u0010\u0081\u0001R%\u0010\u008d\u0001\u001a\u00020*8\u0006X\u0087\u0004¢\u0006\u0016\n\u0005\b\u008a\u0001\u0010\u007f\u0012\u0005\b\u008c\u0001\u0010\u0003\u001a\u0006\b\u008b\u0001\u0010\u0081\u0001R%\u0010\u0091\u0001\u001a\u00020*8\u0006X\u0087\u0004¢\u0006\u0016\n\u0005\b\u008e\u0001\u0010\u007f\u0012\u0005\b\u0090\u0001\u0010\u0003\u001a\u0006\b\u008f\u0001\u0010\u0081\u0001R\u001e\u0010\u0095\u0001\u001a\u00020(8GX\u0087\u0004¢\u0006\u000f\u0012\u0005\b\u0094\u0001\u0010\u0003\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001R\u001e\u0010\u0098\u0001\u001a\u00020(8GX\u0087\u0004¢\u0006\u000f\u0012\u0005\b\u0097\u0001\u0010\u0003\u001a\u0006\b\u0096\u0001\u0010\u0093\u0001R\u0013\u0010)\u001a\u00020(8G¢\u0006\b\u001a\u0006\b\u0099\u0001\u0010\u0093\u0001¨\u0006\u009a\u0001"}, d2 = {"Landroidx/compose/material3/n40;", "", "<init>", "()V", "Landroidx/compose/foundation/text/input/q;", "state", "", "enabled", "Landroidx/compose/foundation/text/input/p;", "lineLimits", "Landroidx/compose/foundation/text/input/h;", "outputTransformation", "Landroidx/compose/foundation/interaction/h;", "interactionSource", "Landroidx/compose/material3/v40;", "labelPosition", "Lkotlin/Function1;", "Landroidx/compose/material3/w40;", "", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "label", "Lkotlin/Function0;", "placeholder", "leadingIcon", "trailingIcon", "prefix", "suffix", "supportingText", "isError", "Landroidx/compose/material3/j40;", "colors", "Landroidx/compose/foundation/layout/g8;", "contentPadding", "container", "Landroidx/compose/foundation/text/input/o;", "p", "(Landroidx/compose/foundation/text/input/q;ZLandroidx/compose/foundation/text/input/p;Landroidx/compose/foundation/text/input/h;Landroidx/compose/foundation/interaction/h;Landroidx/compose/material3/v40;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/j40;Landroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)Landroidx/compose/foundation/text/input/o;", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/graphics/j5;", "shape", "Landroidx/compose/ui/unit/i;", "focusedIndicatorLineThickness", "unfocusedIndicatorLineThickness", "d", "(ZZLandroidx/compose/foundation/interaction/h;Landroidx/compose/ui/g0;Landroidx/compose/material3/j40;Landroidx/compose/ui/graphics/j5;FFLandroidx/compose/runtime/h0;II)V", "textFieldShape", "E", "(Landroidx/compose/ui/g0;ZZLandroidx/compose/foundation/interaction/h;Landroidx/compose/material3/j40;Landroidx/compose/ui/graphics/j5;FF)Landroidx/compose/ui/g0;", "", "value", "innerTextField", "singleLine", "Landroidx/compose/ui/text/input/j1;", "visualTransformation", "h", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;ZZLandroidx/compose/ui/text/input/j1;Landroidx/compose/foundation/interaction/h;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/j40;Landroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V", "start", "end", "top", "bottom", "l", "(FFFF)Landroidx/compose/foundation/layout/g8;", "n", "K", "j", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/j40;", "Landroidx/compose/ui/graphics/h2;", "focusedTextColor", "unfocusedTextColor", "disabledTextColor", "errorTextColor", "focusedContainerColor", "unfocusedContainerColor", "disabledContainerColor", "errorContainerColor", "cursorColor", "errorCursorColor", "Landroidx/compose/foundation/text/selection/v5;", "selectionColors", "focusedIndicatorColor", "unfocusedIndicatorColor", "disabledIndicatorColor", "errorIndicatorColor", "focusedLeadingIconColor", "unfocusedLeadingIconColor", "disabledLeadingIconColor", "errorLeadingIconColor", "focusedTrailingIconColor", "unfocusedTrailingIconColor", "disabledTrailingIconColor", "errorTrailingIconColor", "focusedLabelColor", "unfocusedLabelColor", "disabledLabelColor", "errorLabelColor", "focusedPlaceholderColor", "unfocusedPlaceholderColor", "disabledPlaceholderColor", "errorPlaceholderColor", "focusedSupportingTextColor", "unfocusedSupportingTextColor", "disabledSupportingTextColor", "errorSupportingTextColor", "focusedPrefixColor", "unfocusedPrefixColor", "disabledPrefixColor", "errorPrefixColor", "focusedSuffixColor", "unfocusedSuffixColor", "disabledSuffixColor", "errorSuffixColor", "k", "(JJJJJJJJJJLandroidx/compose/foundation/text/selection/v5;JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJLandroidx/compose/runtime/h0;IIIIIII)Landroidx/compose/material3/j40;", "Landroidx/compose/material3/o6;", "localTextSelectionColors", "q", "(Landroidx/compose/material3/o6;Landroidx/compose/foundation/text/selection/v5;)Landroidx/compose/material3/j40;", "G", "(Landroidx/compose/ui/g0;ZZLandroidx/compose/foundation/interaction/h;Landroidx/compose/material3/j40;FF)Landroidx/compose/ui/g0;", "e", "(ZZLandroidx/compose/foundation/interaction/h;Landroidx/compose/material3/j40;Landroidx/compose/ui/graphics/j5;Landroidx/compose/runtime/h0;II)V", "M", "O", "I", "b", "F", "w", "()F", "MinHeight", "c", "x", "MinWidth", "D", "UnfocusedIndicatorThickness", "v", "FocusedIndicatorThickness", "f", "B", "C", "UnfocusedBorderThickness", "g", "t", "u", "FocusedBorderThickness", "y", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;", "z", "outlinedShape", "r", "s", "filledShape", "A", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldDefaults.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldDefaults.kt\nandroidx/compose/material3/TextFieldDefaults\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,2045:1\n1282#2,6:2046\n1#3:2052\n113#4:2053\n113#4:2056\n113#4:2057\n113#4:2058\n113#4:2059\n75#5:2054\n75#5:2055\n*S KotlinDebug\n*F\n+ 1 TextFieldDefaults.kt\nandroidx/compose/material3/TextFieldDefaults\n*L\n404#1:2046,6\n470#1:2053\n75#1:2056\n81#1:2057\n84#1:2058\n87#1:2059\n479#1:2054\n582#1:2055\n*E\n"})
public final class n40 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final n40 f25086a = new n40();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f25087b = 56;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f25088c = 280;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f25089d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f25090e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f25091f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f25092g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f25093h = 0;

    /* JADX INFO: compiled from: TextFieldDefaults.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f25094a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f25095b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.h f25096c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ j40 f25097d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.j5 f25098e;

        b(boolean z10, boolean z11, androidx.compose.foundation.interaction.h hVar, j40 j40Var, androidx.compose.ui.graphics.j5 j5Var) {
            this.f25094a = z10;
            this.f25095b = z11;
            this.f25096c = hVar;
            this.f25097d = j40Var;
            this.f25098e = j5Var;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(417908150, i10, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
            }
            n40 n40Var = n40.f25086a;
            n40Var.d(this.f25094a, this.f25095b, this.f25096c, androidx.compose.ui.g0.O, this.f25097d, this.f25098e, n40Var.v(), n40Var.D(), h0Var, 114822144, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: TextFieldDefaults.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function3<w40, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f25099a;

        /* JADX WARN: Multi-variable type inference failed */
        c(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f25099a = function2;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(w40 w40Var, androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 17) != 16, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1110058497, i10, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:415)");
            }
            if (androidx.compose.foundation.s0.a(0, this.f25099a, h0Var)) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(w40 w40Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(w40Var, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: TextFieldDefaults.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class d implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f25100a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f25101b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.h f25102c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ j40 f25103d;

        d(boolean z10, boolean z11, androidx.compose.foundation.interaction.h hVar, j40 j40Var) {
            this.f25100a = z10;
            this.f25101b = z11;
            this.f25102c = hVar;
            this.f25103d = j40Var;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(245572296, i10, -1, "androidx.compose.material3.TextFieldDefaults.decorator.<anonymous> (TextFieldDefaults.kt:168)");
            }
            n40 n40Var = n40.f25086a;
            n40Var.d(this.f25100a, this.f25101b, this.f25102c, null, this.f25103d, n40Var.A(h0Var, 6), n40Var.v(), n40Var.D(), h0Var, 114819072, 8);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: TextFieldDefaults.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00012\u0011\u0010\u0003\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "innerTextField", "<anonymous>", "(Lkotlin/jvm/functions/Function0;)V"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nTextFieldDefaults.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldDefaults.kt\nandroidx/compose/material3/TextFieldDefaults$decorator$2\n+ 2 TextFieldState.kt\nandroidx/compose/foundation/text/input/TextFieldState\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2045:1\n170#2,8:2046\n1#3:2054\n*S KotlinDebug\n*F\n+ 1 TextFieldDefaults.kt\nandroidx/compose/material3/TextFieldDefaults$decorator$2\n*L\n186#1:2046,8\n*E\n"})
    static final class e implements androidx.compose.foundation.text.input.o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.input.h f25104a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.input.q f25105b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.input.p f25106c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ v40 f25107d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function3<w40, androidx.compose.runtime.h0, Integer, Unit> f25108e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f25109f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f25110g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f25111h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f25112i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f25113j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f25114k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ boolean f25115l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ boolean f25116m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.h f25117n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.layout.g8 f25118o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ j40 f25119p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f25120q;

        /* JADX WARN: Multi-variable type inference failed */
        e(androidx.compose.foundation.text.input.h hVar, androidx.compose.foundation.text.input.q qVar, androidx.compose.foundation.text.input.p pVar, v40 v40Var, Function3<? super w40, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26, boolean z10, boolean z11, androidx.compose.foundation.interaction.h hVar2, androidx.compose.foundation.layout.g8 g8Var, j40 j40Var, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27) {
            this.f25104a = hVar;
            this.f25105b = qVar;
            this.f25106c = pVar;
            this.f25107d = v40Var;
            this.f25108e = function3;
            this.f25109f = function2;
            this.f25110g = function22;
            this.f25111h = function23;
            this.f25112i = function24;
            this.f25113j = function25;
            this.f25114k = function26;
            this.f25115l = z10;
            this.f25116m = z11;
            this.f25117n = hVar2;
            this.f25118o = g8Var;
            this.f25119p = j40Var;
            this.f25120q = function27;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(e eVar, Function2 function2, int i10, androidx.compose.runtime.h0 h0Var, int i11) throws Throwable {
            eVar.a(function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
            return Unit.f107790a;
        }

        @Override // androidx.compose.foundation.text.input.o
        @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
        @androidx.compose.runtime.q
        public final void a(final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, androidx.compose.runtime.h0 h0Var, final int i10) throws Throwable {
            int i11;
            androidx.compose.runtime.h0 h0Var2;
            CharSequence charSequenceE;
            androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-94654579);
            if ((i10 & 6) == 0) {
                i11 = (h0VarA0.t0(function2) ? 4 : 2) | i10;
            } else {
                i11 = i10;
            }
            if ((i10 & 48) == 0) {
                i11 |= h0VarA0.M(this) ? 32 : 16;
            }
            if (h0VarA0.r((i11 & 19) != 18, i11 & 1)) {
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-94654579, i11, -1, "androidx.compose.material3.TextFieldDefaults.decorator.<no name provided>.Decoration (TextFieldDefaults.kt:179)");
                }
                if (this.f25104a == null) {
                    charSequenceE = this.f25105b.q();
                } else {
                    androidx.compose.foundation.text.input.q qVar = this.f25105b;
                    androidx.compose.foundation.text.input.k kVarD = qVar.D();
                    try {
                        qVar.e(kVarD);
                        qVar.l();
                        this.f25104a.a(kVarD);
                        charSequenceE = kVarD.e();
                    } catch (Throwable th) {
                        qVar.l();
                        throw th;
                    }
                }
                h0Var2 = h0VarA0;
                androidx.compose.material3.internal.b4.l(androidx.compose.material3.internal.f4.Filled, charSequenceE, function2, this.f25107d, this.f25108e, this.f25109f, this.f25110g, this.f25111h, this.f25112i, this.f25113j, this.f25114k, Intrinsics.g(this.f25106c, p.c.f14630b), this.f25115l, this.f25116m, this.f25117n, this.f25118o, this.f25119p, this.f25120q, h0Var2, ((i11 << 6) & 896) | 6, 0);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            } else {
                h0Var2 = h0VarA0;
                h0Var2.E();
            }
            androidx.compose.runtime.o7 o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.o40
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return n40.e.c(this.f25529a, function2, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
    }

    /* JADX INFO: compiled from: TextFieldDefaults.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class f implements androidx.compose.ui.graphics.o2, FunctionAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ Function0 f25121a;

        f(Function0 function0) {
            this.f25121a = function0;
        }

        @Override // androidx.compose.ui.graphics.o2
        public final /* synthetic */ long a() {
            return ((androidx.compose.ui.graphics.h2) this.f25121a.invoke()).M();
        }

        public final boolean equals(@qd.m Object obj) {
            if ((obj instanceof androidx.compose.ui.graphics.o2) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.g(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @qd.l
        public final Function<?> getFunctionDelegate() {
            return this.f25121a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    static {
        float f10 = 1;
        f25089d = f10;
        float f11 = 2;
        f25090e = f11;
        f25091f = f10;
        f25092g = f11;
    }

    private n40() {
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Split into `TextFieldDefaults.UnfocusedIndicatorThickness` and `OutlinedTextFieldDefaults.UnfocusedBorderThickness`. Please update as appropriate.", replaceWith = @ReplaceWith(expression = "TextFieldDefaults.UnfocusedIndicatorThickness", imports = {}))
    public static /* synthetic */ void C() {
    }

    public static /* synthetic */ androidx.compose.ui.g0 F(n40 n40Var, androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, androidx.compose.foundation.interaction.h hVar, j40 j40Var, androidx.compose.ui.graphics.j5 j5Var, float f10, float f11, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            j40Var = null;
        }
        if ((i10 & 16) != 0) {
            j5Var = null;
        }
        if ((i10 & 32) != 0) {
            f10 = f25090e;
        }
        if ((i10 & 64) != 0) {
            f11 = f25089d;
        }
        return n40Var.E(g0Var, z10, z11, hVar, j40Var, j5Var, f10, f11);
    }

    public static /* synthetic */ androidx.compose.foundation.layout.g8 J(n40 n40Var, float f10, float f11, float f12, float f13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = androidx.compose.material3.internal.b4.M();
        }
        if ((i10 & 2) != 0) {
            f11 = androidx.compose.material3.internal.b4.M();
        }
        if ((i10 & 4) != 0) {
            f12 = androidx.compose.material3.internal.b4.M();
        }
        if ((i10 & 8) != 0) {
            f13 = androidx.compose.material3.internal.b4.M();
        }
        return n40Var.I(f10, f11, f12, f13);
    }

    public static androidx.compose.foundation.layout.g8 L(n40 n40Var, float f10, float f11, float f12, float f13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = androidx.compose.material3.internal.b4.M();
        }
        if ((i10 & 2) != 0) {
            f11 = androidx.compose.material3.internal.b4.L();
        }
        if ((i10 & 4) != 0) {
            f12 = androidx.compose.material3.internal.b4.M();
        }
        if ((i10 & 8) != 0) {
            f13 = 0;
        }
        n40Var.getClass();
        return androidx.compose.foundation.layout.d8.i(f10, f11, f12, f13);
    }

    public static androidx.compose.foundation.layout.g8 N(n40 n40Var, float f10, float f11, float f12, float f13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = androidx.compose.material3.internal.b4.M();
        }
        if ((i10 & 2) != 0) {
            f11 = androidx.compose.material3.internal.b4.M();
        }
        if ((i10 & 4) != 0) {
            f12 = u40.o();
        }
        if ((i10 & 8) != 0) {
            f13 = u40.o();
        }
        n40Var.getClass();
        return androidx.compose.foundation.layout.d8.i(f10, f12, f11, f13);
    }

    public static androidx.compose.foundation.layout.g8 P(n40 n40Var, float f10, float f11, float f12, float f13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = androidx.compose.material3.internal.b4.M();
        }
        if ((i10 & 2) != 0) {
            f11 = androidx.compose.material3.internal.b4.M();
        }
        if ((i10 & 4) != 0) {
            f12 = androidx.compose.material3.internal.b4.M();
        }
        if ((i10 & 8) != 0) {
            f13 = androidx.compose.material3.internal.b4.M();
        }
        n40Var.getClass();
        return androidx.compose.foundation.layout.d8.i(f10, f11, f12, f13);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(n40 n40Var, boolean z10, boolean z11, androidx.compose.foundation.interaction.h hVar, j40 j40Var, androidx.compose.ui.graphics.j5 j5Var, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        n40Var.e(z10, z11, hVar, j40Var, j5Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(n40 n40Var, boolean z10, boolean z11, androidx.compose.foundation.interaction.h hVar, androidx.compose.ui.g0 g0Var, j40 j40Var, androidx.compose.ui.graphics.j5 j5Var, float f10, float f11, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        n40Var.d(z10, z11, hVar, g0Var, j40Var, j5Var, f10, f11, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(n40 n40Var, String str, Function2 function2, boolean z10, boolean z11, androidx.compose.ui.text.input.j1 j1Var, androidx.compose.foundation.interaction.h hVar, boolean z12, Function2 function22, Function2 function23, Function2 function24, Function2 function25, Function2 function26, Function2 function27, Function2 function28, androidx.compose.ui.graphics.j5 j5Var, j40 j40Var, androidx.compose.foundation.layout.g8 g8Var, Function2 function29, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) throws Throwable {
        n40Var.h(str, function2, z10, z11, j1Var, hVar, z12, function22, function23, function24, function25, function26, function27, function28, j5Var, j40Var, g8Var, function29, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), i12);
        return Unit.f107790a;
    }

    public static androidx.compose.foundation.layout.g8 m(n40 n40Var, float f10, float f11, float f12, float f13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = androidx.compose.material3.internal.b4.M();
        }
        if ((i10 & 2) != 0) {
            f11 = androidx.compose.material3.internal.b4.M();
        }
        if ((i10 & 4) != 0) {
            f12 = u40.o();
        }
        if ((i10 & 8) != 0) {
            f13 = u40.o();
        }
        n40Var.getClass();
        return androidx.compose.foundation.layout.d8.i(f10, f12, f11, f13);
    }

    public static androidx.compose.foundation.layout.g8 o(n40 n40Var, float f10, float f11, float f12, float f13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = androidx.compose.material3.internal.b4.M();
        }
        if ((i10 & 2) != 0) {
            f11 = androidx.compose.material3.internal.b4.M();
        }
        if ((i10 & 4) != 0) {
            f12 = androidx.compose.material3.internal.b4.M();
        }
        if ((i10 & 8) != 0) {
            f13 = androidx.compose.material3.internal.b4.M();
        }
        n40Var.getClass();
        return androidx.compose.foundation.layout.d8.i(f10, f11, f12, f13);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Renamed to `TextFieldDefaults.shape`", replaceWith = @ReplaceWith(expression = "TextFieldDefaults.shape", imports = {}))
    public static /* synthetic */ void s() {
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Split into `TextFieldDefaults.FocusedIndicatorThickness` and `OutlinedTextFieldDefaults.FocusedBorderThickness`. Please update as appropriate.", replaceWith = @ReplaceWith(expression = "TextFieldDefaults.FocusedIndicatorThickness", imports = {}))
    public static /* synthetic */ void u() {
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Renamed to `OutlinedTextFieldDefaults.shape`", replaceWith = @ReplaceWith(expression = "OutlinedTextFieldDefaults.shape", imports = {"androidx.compose.material.OutlinedTextFieldDefaults"}))
    public static /* synthetic */ void z() {
    }

    @qd.l
    @androidx.compose.runtime.q
    @JvmName(name = "getShape")
    public final androidx.compose.ui.graphics.j5 A(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1941327459, i10, -1, "androidx.compose.material3.TextFieldDefaults.<get-shape> (TextFieldDefaults.kt:68)");
        }
        androidx.compose.ui.graphics.j5 j5VarI = dx.i(c0.v0.f68062a.e(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j5VarI;
    }

    public final float B() {
        return f25091f;
    }

    public final float D() {
        return f25089d;
    }

    @qd.l
    public final androidx.compose.ui.g0 E(@qd.l androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, @qd.l androidx.compose.foundation.interaction.h hVar, @qd.m j40 j40Var, @qd.m androidx.compose.ui.graphics.j5 j5Var, float f10, float f11) {
        return g0Var.w3(new pi(z10, z11, hVar, j40Var, j5Var, f10, f11, null));
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use overload with `textFieldShape`.")
    @af
    public final /* synthetic */ androidx.compose.ui.g0 G(androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, androidx.compose.foundation.interaction.h hVar, j40 j40Var, float f10, float f11) {
        return E(g0Var, z10, z11, hVar, j40Var, null, f10, f11);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Renamed to `OutlinedTextFieldDefaults.contentPadding`", replaceWith = @ReplaceWith(expression = "OutlinedTextFieldDefaults.contentPadding(\n        start = start,\n        top = top,\n        end = end,\n        bottom = bottom,\n    )", imports = {"androidx.compose.material.OutlinedTextFieldDefaults"}))
    @qd.l
    public final androidx.compose.foundation.layout.g8 I(float f10, float f11, float f12, float f13) {
        nq.f25238a.getClass();
        return androidx.compose.foundation.layout.d8.i(f10, f11, f12, f13);
    }

    @qd.l
    public final androidx.compose.foundation.layout.g8 K(float f10, float f11, float f12, float f13) {
        return androidx.compose.foundation.layout.d8.i(f10, f11, f12, f13);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Renamed to `TextFieldDefaults.contentPaddingWithLabel`", replaceWith = @ReplaceWith(expression = "TextFieldDefaults.contentPaddingWithLabel(\n        start = start,\n        top = top,\n        end = end,\n        bottom = bottom,\n    )", imports = {}))
    @qd.l
    public final androidx.compose.foundation.layout.g8 M(float f10, float f11, float f12, float f13) {
        return androidx.compose.foundation.layout.d8.i(f10, f12, f11, f13);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Renamed to `TextFieldDefaults.contentPaddingWithoutLabel`", replaceWith = @ReplaceWith(expression = "TextFieldDefaults.contentPaddingWithoutLabel(\n        start = start,\n        top = top,\n        end = end,\n        bottom = bottom,\n    )", imports = {}))
    @qd.l
    public final androidx.compose.foundation.layout.g8 O(float f10, float f11, float f12, float f13) {
        return androidx.compose.foundation.layout.d8.i(f10, f11, f12, f13);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00ed  */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(final boolean z10, final boolean z11, @qd.l final androidx.compose.foundation.interaction.h hVar, @qd.m androidx.compose.ui.g0 g0Var, @qd.m j40 j40Var, @qd.m androidx.compose.ui.graphics.j5 j5Var, float f10, float f11, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        androidx.compose.ui.graphics.j5 j5Var2;
        float f12;
        float f13;
        final j40 j40Var2;
        final androidx.compose.ui.g0 g0Var3;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.graphics.j5 j5Var3;
        final float f14;
        final float f15;
        androidx.compose.runtime.o7 o7VarC0;
        j40 j40VarJ;
        androidx.compose.ui.graphics.j5 j5VarA;
        float f16;
        j40 j40Var3;
        androidx.compose.ui.g0 g0Var4;
        float f17;
        int i13;
        float f18;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-818661242);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.P(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= h0VarA0.P(z11) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= androidx.media3.exoplayer.i5.R0;
        } else if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i12 |= h0VarA0.M(hVar) ? 256 : 128;
        }
        int i14 = i11 & 8;
        if (i14 == 0) {
            if ((i10 & 3072) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 2048 : 1024;
            }
            if ((i10 & 24576) == 0) {
                i12 |= ((i11 & 16) == 0 && h0VarA0.M(j40Var)) ? 16384 : 8192;
            }
            if ((196608 & i10) != 0) {
                if ((i11 & 32) == 0) {
                    j5Var2 = j5Var;
                    int i15 = h0VarA0.M(j5Var2) ? 131072 : 65536;
                    i12 |= i15;
                } else {
                    j5Var2 = j5Var;
                }
                i12 |= i15;
            } else {
                j5Var2 = j5Var;
            }
            if ((1572864 & i10) != 0) {
                if ((i11 & 64) == 0) {
                    f12 = f10;
                    int i16 = h0VarA0.R(f12) ? 1048576 : 524288;
                    i12 |= i16;
                } else {
                    f12 = f10;
                }
                i12 |= i16;
            } else {
                f12 = f10;
            }
            if ((12582912 & i10) != 0) {
                if ((i11 & 128) == 0) {
                    f13 = f11;
                    int i17 = h0VarA0.R(f13) ? 8388608 : 4194304;
                    i12 |= i17;
                } else {
                    f13 = f11;
                }
                i12 |= i17;
            } else {
                f13 = f11;
            }
            if ((i11 & 256) == 0) {
                i12 |= 100663296;
            } else if ((i10 & 100663296) == 0) {
                i12 |= h0VarA0.M(this) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
            }
            if (h0VarA0.r((38347923 & i12) == 38347922, i12 & 1)) {
                h0VarA0.E();
                j40Var2 = j40Var;
                g0Var3 = g0Var2;
                h0Var2 = h0VarA0;
                j5Var3 = j5Var2;
                f14 = f12;
                f15 = f13;
            } else {
                h0VarA0.u0();
                if ((i10 & 1) == 0 || h0VarA0.H()) {
                    if (i14 != 0) {
                        g0Var2 = androidx.compose.ui.g0.O;
                    }
                    if ((i11 & 16) != 0) {
                        j40VarJ = j(h0VarA0, (i12 >> 24) & 14);
                        i12 &= -57345;
                    } else {
                        j40VarJ = j40Var;
                    }
                    if ((i11 & 32) != 0) {
                        j5VarA = f25086a.A(h0VarA0, 6);
                        i12 &= -458753;
                    } else {
                        j5VarA = j5Var2;
                    }
                    if ((i11 & 64) != 0) {
                        f16 = f25090e;
                        i12 &= -3670017;
                    } else {
                        f16 = f12;
                    }
                    if ((i11 & 128) != 0) {
                        int i18 = i12 & (-29360129);
                        j40Var3 = j40VarJ;
                        g0Var4 = g0Var2;
                        f17 = f16;
                        i13 = i18;
                        f18 = f25089d;
                    } else {
                        int i19 = i12;
                        j40Var3 = j40VarJ;
                        g0Var4 = g0Var2;
                        f17 = f16;
                        i13 = i19;
                        f18 = f13;
                    }
                } else {
                    h0VarA0.E();
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                    }
                    if ((i11 & 32) != 0) {
                        i12 &= -458753;
                    }
                    if ((i11 & 64) != 0) {
                        i12 &= -3670017;
                    }
                    if ((i11 & 128) != 0) {
                        i12 &= -29360129;
                    }
                    g0Var4 = g0Var2;
                    j5VarA = j5Var2;
                    f17 = f12;
                    f18 = f13;
                    i13 = i12;
                    j40Var3 = j40Var;
                }
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-818661242, i13, -1, "androidx.compose.material3.TextFieldDefaults.Container (TextFieldDefaults.kt:241)");
                }
                androidx.compose.ui.g0 g0VarO = androidx.compose.material3.internal.b4.O(g0Var4, new f(new PropertyReference0Impl(androidx.compose.animation.i2.c(j40Var3.b(z10, z11, ((Boolean) androidx.compose.foundation.interaction.d.a(hVar, h0VarA0, (i13 >> 6) & 14).getValue()).booleanValue()), jm.b(c0.h1.FastEffects, h0VarA0, 6), null, null, h0VarA0, 0, 12)) { // from class: androidx.compose.material3.n40.a
                    @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
                    public Object get() {
                        return ((androidx.compose.runtime.d9) this.receiver).getValue();
                    }
                }), j5VarA);
                androidx.compose.ui.g0 g0Var5 = g0Var4;
                j40 j40Var4 = j40Var3;
                androidx.compose.ui.graphics.j5 j5Var4 = j5VarA;
                float f19 = f17;
                float f20 = f18;
                androidx.compose.foundation.layout.c0.b(E(g0VarO, z10, z11, hVar, j40Var4, j5Var4, f19, f20), h0VarA0, 0);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                h0Var2 = h0VarA0;
                f15 = f20;
                f14 = f19;
                j5Var3 = j5Var4;
                j40Var2 = j40Var4;
                g0Var3 = g0Var5;
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.m40
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return n40.g(this.f24857a, z10, z11, hVar, g0Var3, j40Var2, j5Var3, f14, f15, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i12 |= 3072;
        g0Var2 = g0Var;
        if ((i10 & 24576) == 0) {
        }
        if ((196608 & i10) != 0) {
        }
        if ((1572864 & i10) != 0) {
        }
        if ((12582912 & i10) != 0) {
        }
        if ((i11 & 256) == 0) {
        }
        if (h0VarA0.r((38347923 & i12) == 38347922, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0127  */
    @af
    @Deprecated(level = DeprecationLevel.WARNING, message = "Renamed to TextFieldDefaults.Container", replaceWith = @ReplaceWith(expression = "Container(\n    enabled = enabled,\n    isError = isError,\n    interactionSource = interactionSource,\n    colors = colors,\n    shape = shape,\n)", imports = {}))
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(final boolean z10, final boolean z11, @qd.l final androidx.compose.foundation.interaction.h hVar, @qd.l final j40 j40Var, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        boolean z12;
        int i12;
        boolean z13;
        androidx.compose.foundation.interaction.h hVar2;
        j40 j40Var2;
        androidx.compose.ui.graphics.j5 j5VarA;
        n40 n40Var;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.graphics.j5 j5Var2;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(918564008);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            z12 = z10;
        } else {
            z12 = z10;
            if ((i10 & 6) == 0) {
                i12 = (h0VarA0.P(z12) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
            z13 = z11;
        } else {
            z13 = z11;
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.P(z13) ? 32 : 16;
            }
        }
        if ((i11 & 4) != 0) {
            i12 |= androidx.media3.exoplayer.i5.R0;
            hVar2 = hVar;
        } else {
            hVar2 = hVar;
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                i12 |= h0VarA0.M(hVar2) ? 256 : 128;
            }
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
            j40Var2 = j40Var;
        } else {
            j40Var2 = j40Var;
            if ((i10 & 3072) == 0) {
                i12 |= h0VarA0.M(j40Var2) ? 2048 : 1024;
            }
        }
        if ((i10 & 24576) == 0) {
            if ((i11 & 16) == 0) {
                j5VarA = j5Var;
                int i13 = h0VarA0.M(j5VarA) ? 16384 : 8192;
                i12 |= i13;
            } else {
                j5VarA = j5Var;
            }
            i12 |= i13;
        } else {
            j5VarA = j5Var;
        }
        if ((i11 & 32) != 0) {
            i12 |= n.c.f61245m;
            n40Var = this;
        } else {
            n40Var = this;
            if ((i10 & n.c.f61245m) == 0) {
                i12 |= h0VarA0.M(n40Var) ? 131072 : 65536;
            }
        }
        if (h0VarA0.r((74899 & i12) != 74898, i12 & 1)) {
            h0VarA0.u0();
            if ((i10 & 1) == 0 || h0VarA0.H()) {
                if ((i11 & 16) != 0) {
                    j5VarA = f25086a.A(h0VarA0, 6);
                    i12 &= -57345;
                }
                androidx.compose.ui.graphics.j5 j5Var3 = j5VarA;
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(918564008, i12, -1, "androidx.compose.material3.TextFieldDefaults.ContainerBox (TextFieldDefaults.kt:761)");
                }
                int i14 = i12 << 3;
                h0Var2 = h0VarA0;
                n40Var.d(z12, z13, hVar2, androidx.compose.ui.g0.O, j40Var2, j5Var3, f25090e, f25089d, h0Var2, (i12 & 14) | 3072 | (i12 & org.objectweb.asm.w.Y1) | (i12 & 896) | (57344 & i14) | (i14 & org.objectweb.asm.w.f117652d) | ((i12 << 9) & 234881024), 0);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                j5Var2 = j5Var3;
            } else {
                h0VarA0.E();
                if ((i11 & 16) != 0) {
                    i12 &= -57345;
                }
                androidx.compose.ui.graphics.j5 j5Var32 = j5VarA;
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                }
                int i142 = i12 << 3;
                h0Var2 = h0VarA0;
                n40Var.d(z12, z13, hVar2, androidx.compose.ui.g0.O, j40Var2, j5Var32, f25090e, f25089d, h0Var2, (i12 & 14) | 3072 | (i12 & org.objectweb.asm.w.Y1) | (i12 & 896) | (57344 & i142) | (i142 & org.objectweb.asm.w.f117652d) | ((i12 << 9) & 234881024), 0);
                if (androidx.compose.runtime.j0.G()) {
                }
                j5Var2 = j5Var32;
            }
        } else {
            h0Var2 = h0VarA0;
            h0Var2.E();
            j5Var2 = j5VarA;
        }
        androidx.compose.runtime.o7 o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.l40
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return n40.f(this.f24504a, z10, z11, hVar, j40Var, j5Var2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x04d6  */
    /* JADX WARN: Removed duplicated region for block: B:297:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0120  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(@qd.l final String str, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, final boolean z10, final boolean z11, @qd.l final androidx.compose.ui.text.input.j1 j1Var, @qd.l final androidx.compose.foundation.interaction.h hVar, boolean z12, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m j40 j40Var, @qd.m androidx.compose.foundation.layout.g8 g8Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function29, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) throws Throwable {
        int i13;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function210;
        boolean z13;
        androidx.compose.foundation.interaction.h hVar2;
        int i14;
        boolean z14;
        int i15;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function211;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        androidx.compose.runtime.h0 h0Var2;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function212;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function213;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function214;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function215;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function216;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final j40 j40Var2;
        final androidx.compose.foundation.layout.g8 g8Var2;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function217;
        final boolean z15;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function218;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function219;
        androidx.compose.runtime.o7 o7VarC0;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function220;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function221;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function222;
        androidx.compose.ui.graphics.j5 j5VarA;
        j40 j40VarJ;
        androidx.compose.foundation.layout.g8 g8VarO;
        j40 j40Var3;
        androidx.compose.foundation.layout.g8 g8Var3;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2E;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function223;
        int i29;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function224;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function225;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function226;
        j40 j40Var4;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function227;
        boolean z16;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function228;
        int i30;
        androidx.compose.runtime.internal.g gVar;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1806980801);
        if ((i12 & 1) != 0) {
            i13 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i13 = (h0VarA0.M(str) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                function210 = function2;
                i13 |= h0VarA0.t0(function210) ? 32 : 16;
            }
            if ((i12 & 4) == 0) {
                i13 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    z13 = z10;
                    i13 |= h0VarA0.P(z13) ? 256 : 128;
                }
                if ((i12 & 8) != 0) {
                    i13 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        i13 |= h0VarA0.P(z11) ? 2048 : 1024;
                    }
                    int i31 = 8192;
                    if ((i12 & 16) == 0) {
                        i13 |= 24576;
                    } else if ((i10 & 24576) == 0) {
                        i13 |= h0VarA0.M(j1Var) ? 16384 : 8192;
                    }
                    if ((i12 & 32) == 0) {
                        i13 |= n.c.f61245m;
                    } else {
                        if ((i10 & n.c.f61245m) == 0) {
                            hVar2 = hVar;
                            i13 |= h0VarA0.M(hVar2) ? 131072 : 65536;
                        }
                        i14 = i12 & 64;
                        if (i14 != 0) {
                            i13 |= 1572864;
                            z14 = z12;
                        } else {
                            z14 = z12;
                            if ((i10 & 1572864) == 0) {
                                i13 |= h0VarA0.P(z14) ? 1048576 : 524288;
                            }
                        }
                        i15 = i12 & 128;
                        if (i15 != 0) {
                            i13 |= 12582912;
                            function211 = function22;
                        } else {
                            function211 = function22;
                            if ((i10 & 12582912) == 0) {
                                i13 |= h0VarA0.t0(function211) ? 8388608 : 4194304;
                            }
                        }
                        i16 = i12 & 256;
                        if (i16 != 0) {
                            i13 |= 100663296;
                        } else if ((i10 & 100663296) == 0) {
                            i13 |= h0VarA0.t0(function23) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        i17 = i12 & 512;
                        if (i17 != 0) {
                            i13 |= 805306368;
                        } else {
                            if ((i10 & 805306368) == 0) {
                                i18 = i17;
                                i13 |= h0VarA0.t0(function24) ? 536870912 : 268435456;
                            }
                            i19 = i12 & 1024;
                            if (i19 == 0) {
                                i21 = i11 | 6;
                                i20 = i19;
                            } else if ((i11 & 6) == 0) {
                                i20 = i19;
                                i21 = i11 | (h0VarA0.t0(function25) ? 4 : 2);
                            } else {
                                i20 = i19;
                                i21 = i11;
                            }
                            i22 = i12 & 2048;
                            if (i22 == 0) {
                                i21 |= 48;
                                i23 = i22;
                            } else if ((i11 & 48) == 0) {
                                i23 = i22;
                                i21 |= h0VarA0.t0(function26) ? 32 : 16;
                            } else {
                                i23 = i22;
                            }
                            int i32 = i21;
                            i24 = i12 & 4096;
                            if (i24 == 0) {
                                i25 = i32 | androidx.media3.exoplayer.i5.R0;
                            } else if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                                i25 = i32 | (h0VarA0.t0(function27) ? 256 : 128);
                            } else {
                                i25 = i32;
                            }
                            i26 = i12 & 8192;
                            if (i26 != 0) {
                                i27 = i25;
                                if ((i11 & 3072) == 0) {
                                    i27 |= h0VarA0.t0(function28) ? 2048 : 1024;
                                }
                                if ((i11 & 24576) == 0) {
                                    if ((i12 & 16384) == 0 && h0VarA0.M(j5Var)) {
                                        i31 = 16384;
                                    }
                                    i27 |= i31;
                                }
                                if ((i11 & n.c.f61245m) == 0) {
                                    i27 |= ((i12 & 32768) == 0 && h0VarA0.M(j40Var)) ? 131072 : 65536;
                                }
                                if ((i11 & 1572864) == 0) {
                                    i27 |= ((i12 & 65536) == 0 && h0VarA0.M(g8Var)) ? 1048576 : 524288;
                                }
                                i28 = i12 & 131072;
                                if (i28 != 0) {
                                    i27 |= 12582912;
                                } else if ((i11 & 12582912) == 0) {
                                    i27 |= h0VarA0.t0(function29) ? 8388608 : 4194304;
                                }
                                if ((i12 & 262144) != 0) {
                                    i27 |= 100663296;
                                } else if ((i11 & 100663296) == 0) {
                                    i27 |= h0VarA0.M(this) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                                }
                                if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i27 & 38347923) == 38347922) ? false : true, i13 & 1)) {
                                    h0VarA0.u0();
                                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                                        if (i14 != 0) {
                                            z14 = false;
                                        }
                                        if (i15 != 0) {
                                            function211 = null;
                                        }
                                        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function229 = i16 != 0 ? null : function23;
                                        function220 = i18 != 0 ? null : function24;
                                        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function230 = i20 != 0 ? null : function25;
                                        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function231 = i23 != 0 ? null : function26;
                                        function221 = i24 != 0 ? null : function27;
                                        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function232 = i26 != 0 ? null : function28;
                                        if ((i12 & 16384) != 0) {
                                            function222 = function229;
                                            j5VarA = f25086a.A(h0VarA0, 6);
                                            i27 &= -57345;
                                        } else {
                                            function222 = function229;
                                            j5VarA = j5Var;
                                        }
                                        if ((i12 & 32768) != 0) {
                                            j40VarJ = j(h0VarA0, (i27 >> 24) & 14);
                                            i27 &= -458753;
                                        } else {
                                            j40VarJ = j40Var;
                                        }
                                        if ((i12 & 65536) != 0) {
                                            g8VarO = function211 == null ? o(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null) : m(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                            i27 &= -3670017;
                                        } else {
                                            g8VarO = g8Var;
                                        }
                                        if (i28 != 0) {
                                            j40Var3 = j40VarJ;
                                            g8Var3 = g8VarO;
                                            function2E = androidx.compose.runtime.internal.a0.e(417908150, true, new b(z13, z14, hVar2, j40Var3, j5VarA), h0VarA0, 54);
                                        } else {
                                            j40Var3 = j40VarJ;
                                            g8Var3 = g8VarO;
                                            function2E = function29;
                                        }
                                        function223 = function211;
                                        i29 = i27;
                                        function224 = function230;
                                        function225 = function231;
                                        function226 = function222;
                                        j40Var4 = j40Var3;
                                        function227 = function232;
                                        z16 = z14;
                                    } else {
                                        h0VarA0.E();
                                        if ((i12 & 16384) != 0) {
                                            i27 &= -57345;
                                        }
                                        if ((i12 & 32768) != 0) {
                                            i27 &= -458753;
                                        }
                                        if ((i12 & 65536) != 0) {
                                            i27 &= -3670017;
                                        }
                                        function226 = function23;
                                        function220 = function24;
                                        function224 = function25;
                                        function225 = function26;
                                        function221 = function27;
                                        j5VarA = j5Var;
                                        j40Var4 = j40Var;
                                        g8Var3 = g8Var;
                                        function2E = function29;
                                        z16 = z14;
                                        function223 = function211;
                                        i29 = i27;
                                        function227 = function28;
                                    }
                                    h0VarA0.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(1806980801, i13, i29, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                                    }
                                    boolean z17 = ((i13 & 14) == 4) | ((57344 & i13) == 16384);
                                    Object objR0 = h0VarA0.r0();
                                    if (z17 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                        objR0 = j1Var.a(new androidx.compose.ui.text.f(str, null, 2, null));
                                        h0VarA0.h0(objR0);
                                    }
                                    String strM = ((androidx.compose.ui.text.input.h1) objR0).b().m();
                                    androidx.compose.material3.internal.f4 f4Var = androidx.compose.material3.internal.f4.Filled;
                                    v40.b bVar = new v40.b(false, null, null, 7, null);
                                    if (function223 == null) {
                                        h0VarA0.N(-1353131191);
                                        h0VarA0.J();
                                        function228 = function223;
                                        i30 = i29;
                                        gVar = null;
                                    } else {
                                        h0VarA0.N(-1353131190);
                                        function228 = function223;
                                        i30 = i29;
                                        androidx.compose.runtime.internal.g gVarE = androidx.compose.runtime.internal.a0.e(1110058497, true, new c(function223), h0VarA0, 54);
                                        h0VarA0.J();
                                        gVar = gVarE;
                                    }
                                    int i33 = i13 >> 9;
                                    int i34 = i30 << 21;
                                    int i35 = ((i13 << 3) & 896) | 6 | (458752 & i33) | (3670016 & i33) | (29360128 & i34) | (234881024 & i34) | (i34 & androidx.media3.common.z.J);
                                    int i36 = ((i30 >> 9) & 14) | ((i13 >> 6) & org.objectweb.asm.w.Y1) | (i13 & 896) | (i33 & 7168) | (57344 & (i13 >> 3)) | ((i30 >> 3) & org.objectweb.asm.w.f117652d) | ((i30 << 3) & 3670016) | (i30 & 29360128);
                                    androidx.compose.runtime.internal.g gVar2 = gVar;
                                    h0Var2 = h0VarA0;
                                    androidx.compose.material3.internal.b4.l(f4Var, strM, function210, bVar, gVar2, function226, function220, function224, function225, function221, function227, z11, z10, z16, hVar, g8Var3, j40Var4, function2E, h0Var2, i35, i36);
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    function218 = function228;
                                    function219 = function226;
                                    function212 = function220;
                                    function213 = function224;
                                    function214 = function225;
                                    function215 = function221;
                                    function216 = function227;
                                    z15 = z16;
                                    g8Var2 = g8Var3;
                                    j40Var2 = j40Var4;
                                    function217 = function2E;
                                    j5Var2 = j5VarA;
                                } else {
                                    h0Var2 = h0VarA0;
                                    h0Var2.E();
                                    function212 = function24;
                                    function213 = function25;
                                    function214 = function26;
                                    function215 = function27;
                                    function216 = function28;
                                    j5Var2 = j5Var;
                                    j40Var2 = j40Var;
                                    g8Var2 = g8Var;
                                    function217 = function29;
                                    z15 = z14;
                                    function218 = function211;
                                    function219 = function23;
                                }
                                o7VarC0 = h0Var2.c0();
                                if (o7VarC0 != null) {
                                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.k40
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return n40.i(this.f24201a, str, function2, z10, z11, j1Var, hVar, z15, function218, function219, function212, function213, function214, function215, function216, j5Var2, j40Var2, g8Var2, function217, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i27 = i25 | 3072;
                            if ((i11 & 24576) == 0) {
                            }
                            if ((i11 & n.c.f61245m) == 0) {
                            }
                            if ((i11 & 1572864) == 0) {
                            }
                            i28 = i12 & 131072;
                            if (i28 != 0) {
                            }
                            if ((i12 & 262144) != 0) {
                            }
                            if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i27 & 38347923) == 38347922) ? false : true, i13 & 1)) {
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 != null) {
                            }
                        }
                        i18 = i17;
                        i19 = i12 & 1024;
                        if (i19 == 0) {
                        }
                        i22 = i12 & 2048;
                        if (i22 == 0) {
                        }
                        int i322 = i21;
                        i24 = i12 & 4096;
                        if (i24 == 0) {
                        }
                        i26 = i12 & 8192;
                        if (i26 != 0) {
                        }
                        if ((i11 & 24576) == 0) {
                        }
                        if ((i11 & n.c.f61245m) == 0) {
                        }
                        if ((i11 & 1572864) == 0) {
                        }
                        i28 = i12 & 131072;
                        if (i28 != 0) {
                        }
                        if ((i12 & 262144) != 0) {
                        }
                        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i27 & 38347923) == 38347922) ? false : true, i13 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                        }
                    }
                    hVar2 = hVar;
                    i14 = i12 & 64;
                    if (i14 != 0) {
                    }
                    i15 = i12 & 128;
                    if (i15 != 0) {
                    }
                    i16 = i12 & 256;
                    if (i16 != 0) {
                    }
                    i17 = i12 & 512;
                    if (i17 != 0) {
                    }
                    i18 = i17;
                    i19 = i12 & 1024;
                    if (i19 == 0) {
                    }
                    i22 = i12 & 2048;
                    if (i22 == 0) {
                    }
                    int i3222 = i21;
                    i24 = i12 & 4096;
                    if (i24 == 0) {
                    }
                    i26 = i12 & 8192;
                    if (i26 != 0) {
                    }
                    if ((i11 & 24576) == 0) {
                    }
                    if ((i11 & n.c.f61245m) == 0) {
                    }
                    if ((i11 & 1572864) == 0) {
                    }
                    i28 = i12 & 131072;
                    if (i28 != 0) {
                    }
                    if ((i12 & 262144) != 0) {
                    }
                    if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i27 & 38347923) == 38347922) ? false : true, i13 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                int i312 = 8192;
                if ((i12 & 16) == 0) {
                }
                if ((i12 & 32) == 0) {
                }
                hVar2 = hVar;
                i14 = i12 & 64;
                if (i14 != 0) {
                }
                i15 = i12 & 128;
                if (i15 != 0) {
                }
                i16 = i12 & 256;
                if (i16 != 0) {
                }
                i17 = i12 & 512;
                if (i17 != 0) {
                }
                i18 = i17;
                i19 = i12 & 1024;
                if (i19 == 0) {
                }
                i22 = i12 & 2048;
                if (i22 == 0) {
                }
                int i32222 = i21;
                i24 = i12 & 4096;
                if (i24 == 0) {
                }
                i26 = i12 & 8192;
                if (i26 != 0) {
                }
                if ((i11 & 24576) == 0) {
                }
                if ((i11 & n.c.f61245m) == 0) {
                }
                if ((i11 & 1572864) == 0) {
                }
                i28 = i12 & 131072;
                if (i28 != 0) {
                }
                if ((i12 & 262144) != 0) {
                }
                if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i27 & 38347923) == 38347922) ? false : true, i13 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            z13 = z10;
            if ((i12 & 8) != 0) {
            }
            int i3122 = 8192;
            if ((i12 & 16) == 0) {
            }
            if ((i12 & 32) == 0) {
            }
            hVar2 = hVar;
            i14 = i12 & 64;
            if (i14 != 0) {
            }
            i15 = i12 & 128;
            if (i15 != 0) {
            }
            i16 = i12 & 256;
            if (i16 != 0) {
            }
            i17 = i12 & 512;
            if (i17 != 0) {
            }
            i18 = i17;
            i19 = i12 & 1024;
            if (i19 == 0) {
            }
            i22 = i12 & 2048;
            if (i22 == 0) {
            }
            int i322222 = i21;
            i24 = i12 & 4096;
            if (i24 == 0) {
            }
            i26 = i12 & 8192;
            if (i26 != 0) {
            }
            if ((i11 & 24576) == 0) {
            }
            if ((i11 & n.c.f61245m) == 0) {
            }
            if ((i11 & 1572864) == 0) {
            }
            i28 = i12 & 131072;
            if (i28 != 0) {
            }
            if ((i12 & 262144) != 0) {
            }
            if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i27 & 38347923) == 38347922) ? false : true, i13 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        function210 = function2;
        if ((i12 & 4) == 0) {
        }
        z13 = z10;
        if ((i12 & 8) != 0) {
        }
        int i31222 = 8192;
        if ((i12 & 16) == 0) {
        }
        if ((i12 & 32) == 0) {
        }
        hVar2 = hVar;
        i14 = i12 & 64;
        if (i14 != 0) {
        }
        i15 = i12 & 128;
        if (i15 != 0) {
        }
        i16 = i12 & 256;
        if (i16 != 0) {
        }
        i17 = i12 & 512;
        if (i17 != 0) {
        }
        i18 = i17;
        i19 = i12 & 1024;
        if (i19 == 0) {
        }
        i22 = i12 & 2048;
        if (i22 == 0) {
        }
        int i3222222 = i21;
        i24 = i12 & 4096;
        if (i24 == 0) {
        }
        i26 = i12 & 8192;
        if (i26 != 0) {
        }
        if ((i11 & 24576) == 0) {
        }
        if ((i11 & n.c.f61245m) == 0) {
        }
        if ((i11 & 1572864) == 0) {
        }
        i28 = i12 & 131072;
        if (i28 != 0) {
        }
        if ((i12 & 262144) != 0) {
        }
        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i27 & 38347923) == 38347922) ? false : true, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    @qd.l
    @androidx.compose.runtime.q
    public final j40 j(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(831731228, i10, -1, "androidx.compose.material3.TextFieldDefaults.colors (TextFieldDefaults.kt:478)");
        }
        j40 j40VarQ = q(qj.f26453a.a(h0Var, 6), (androidx.compose.foundation.text.selection.v5) h0Var.f0(androidx.compose.foundation.text.selection.x5.c()));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j40VarQ;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final j40 k(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, @qd.m androidx.compose.foundation.text.selection.v5 v5Var, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, long j46, long j47, long j48, long j49, long j50, long j51, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        long j52;
        long j53;
        long j54;
        long j55;
        long j56;
        long j57;
        long j58;
        long j59;
        long j60;
        long j61;
        long j62;
        long j63;
        long j64;
        long j65;
        long j66;
        long j67;
        long j68;
        long j69;
        long j70;
        long j71;
        long j72;
        long j73;
        long j74;
        long j75;
        long j76;
        long j77;
        long j78;
        long j79;
        long j80;
        long j81;
        long j82;
        long j83;
        long j84;
        long j85;
        long j86;
        long j87;
        long j88;
        long j89;
        long j90;
        long j91;
        long j92;
        long j93;
        long j94;
        androidx.compose.foundation.text.selection.v5 v5Var2;
        if ((i15 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j52 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j52 = j10;
        }
        if ((i15 & 2) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j53 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j53 = j11;
        }
        if ((i15 & 4) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j54 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j54 = j12;
        }
        if ((i15 & 8) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j55 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j55 = j13;
        }
        if ((i15 & 16) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j56 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j56 = j14;
        }
        if ((i15 & 32) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j57 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j57 = j15;
        }
        if ((i15 & 64) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j58 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j58 = j16;
        }
        long j95 = j52;
        if ((i15 & 128) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j59 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j59 = j17;
        }
        long j96 = j59;
        if ((i15 & 256) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j60 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j60 = j18;
        }
        long j97 = j60;
        if ((i15 & 512) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j61 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j61 = j19;
        }
        long j98 = j61;
        androidx.compose.foundation.text.selection.v5 v5Var3 = (i15 & 1024) != 0 ? null : v5Var;
        if ((i15 & 2048) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j62 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j62 = j20;
        }
        if ((i15 & 4096) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j63 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j63 = j21;
        }
        if ((i15 & 8192) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j64 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j64 = j22;
        }
        if ((i15 & 16384) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j65 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j65 = j23;
        }
        if ((32768 & i15) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j66 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j66 = j24;
        }
        if ((65536 & i15) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j67 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j67 = j25;
        }
        if ((131072 & i15) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j68 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j68 = j26;
        }
        if ((262144 & i15) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j69 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j69 = j27;
        }
        if ((524288 & i15) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j70 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j70 = j28;
        }
        if ((1048576 & i15) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j71 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j71 = j29;
        }
        if ((2097152 & i15) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j72 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j72 = j30;
        }
        if ((4194304 & i15) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j73 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j73 = j31;
        }
        if ((8388608 & i15) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j74 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j74 = j32;
        }
        if ((16777216 & i15) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j75 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j75 = j33;
        }
        if ((33554432 & i15) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j76 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j76 = j34;
        }
        if ((67108864 & i15) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j77 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j77 = j35;
        }
        if ((134217728 & i15) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j78 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j78 = j36;
        }
        if ((268435456 & i15) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j79 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j79 = j37;
        }
        if ((536870912 & i15) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j80 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j80 = j38;
        }
        if ((i15 & 1073741824) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j81 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j81 = j39;
        }
        if ((i16 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j82 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j82 = j40;
        }
        if ((i16 & 2) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j83 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j83 = j41;
        }
        if ((i16 & 4) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j84 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j84 = j42;
        }
        if ((i16 & 8) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j85 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j85 = j43;
        }
        if ((i16 & 16) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j86 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j86 = j44;
        }
        if ((i16 & 32) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j87 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j87 = j45;
        }
        if ((i16 & 64) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j88 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j88 = j46;
        }
        if ((i16 & 128) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j89 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j89 = j47;
        }
        if ((i16 & 256) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j90 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j90 = j48;
        }
        if ((i16 & 512) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j91 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j91 = j49;
        }
        if ((i16 & 1024) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j92 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j92 = j50;
        }
        if ((i16 & 2048) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j93 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j93 = j51;
        }
        if (androidx.compose.runtime.j0.G()) {
            j94 = j93;
            v5Var2 = v5Var3;
            androidx.compose.runtime.j0.Q(1513344955, i10, i11, "androidx.compose.material3.TextFieldDefaults.colors (TextFieldDefaults.kt:580)");
        } else {
            j94 = j93;
            v5Var2 = v5Var3;
        }
        j40 j40VarC = q(qj.f26453a.a(h0Var, 6), (androidx.compose.foundation.text.selection.v5) h0Var.f0(androidx.compose.foundation.text.selection.x5.c())).c(j95, j53, j54, j55, j56, j57, j58, j96, j97, j98, v5Var2, j62, j63, j64, j65, j66, j67, j68, j69, j70, j71, j72, j73, j74, j75, j76, j77, j78, j79, j80, j81, j82, j83, j84, j85, j86, j87, j88, j89, j90, j91, j92, j94);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j40VarC;
    }

    @qd.l
    public final androidx.compose.foundation.layout.g8 l(float f10, float f11, float f12, float f13) {
        return androidx.compose.foundation.layout.d8.i(f10, f12, f11, f13);
    }

    @qd.l
    public final androidx.compose.foundation.layout.g8 n(float f10, float f11, float f12, float f13) {
        return androidx.compose.foundation.layout.d8.i(f10, f11, f12, f13);
    }

    @androidx.compose.runtime.r(scheme = "[_[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]:[_]]")
    @qd.l
    @androidx.compose.runtime.q
    public final androidx.compose.foundation.text.input.o p(@qd.l androidx.compose.foundation.text.input.q qVar, boolean z10, @qd.l androidx.compose.foundation.text.input.p pVar, @qd.m androidx.compose.foundation.text.input.h hVar, @qd.l androidx.compose.foundation.interaction.h hVar2, @qd.m v40 v40Var, @qd.m Function3<? super w40, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26, boolean z11, @qd.m j40 j40Var, @qd.m androidx.compose.foundation.layout.g8 g8Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11, int i12) {
        n40 n40Var;
        j40 j40VarJ;
        androidx.compose.foundation.layout.g8 g8VarO;
        androidx.compose.foundation.interaction.h hVar3;
        boolean z12;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2E;
        v40 bVar = (i12 & 32) != 0 ? new v40.b(false, null, null, 7, null) : v40Var;
        Function3<? super w40, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32 = (i12 & 64) != 0 ? null : function3;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28 = (i12 & 128) != 0 ? null : function2;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function29 = (i12 & 256) != 0 ? null : function22;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function210 = (i12 & 512) != 0 ? null : function23;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function211 = (i12 & 1024) != 0 ? null : function24;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function212 = (i12 & 2048) != 0 ? null : function25;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function213 = (i12 & 4096) != 0 ? null : function26;
        boolean z13 = (i12 & 8192) != 0 ? false : z11;
        if ((i12 & 16384) != 0) {
            n40Var = this;
            j40VarJ = n40Var.j(h0Var, (i11 >> 21) & 14);
        } else {
            n40Var = this;
            j40VarJ = j40Var;
        }
        if ((32768 & i12) != 0) {
            g8VarO = (function32 == null || (bVar instanceof v40.a)) ? o(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null) : m(n40Var, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        } else {
            g8VarO = g8Var;
        }
        if ((i12 & 65536) != 0) {
            hVar3 = hVar2;
            z12 = z13;
            function2E = androidx.compose.runtime.internal.a0.e(245572296, true, new d(z10, z13, hVar3, j40VarJ), h0Var, 54);
        } else {
            hVar3 = hVar2;
            z12 = z13;
            function2E = function27;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(320881373, i10, i11, "androidx.compose.material3.TextFieldDefaults.decorator (TextFieldDefaults.kt:178)");
        }
        e eVar = new e(hVar, qVar, pVar, bVar, function32, function28, function29, function210, function211, function212, function213, z10, z12, hVar3, g8VarO, j40VarJ, function2E);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return eVar;
    }

    @qd.l
    public final j40 q(@qd.l o6 o6Var, @qd.l androidx.compose.foundation.text.selection.v5 v5Var) {
        j40 j40VarX = o6Var.X();
        if (j40VarX == null) {
            c0.v0 v0Var = c0.v0.f68062a;
            j40 j40Var = new j40(r6.o(o6Var, v0Var.P()), r6.o(o6Var, v0Var.b0()), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, v0Var.k()), v0Var.l(), 0.0f, 0.0f, 0.0f, 14, null), r6.o(o6Var, v0Var.I()), r6.o(o6Var, v0Var.d()), r6.o(o6Var, v0Var.d()), r6.o(o6Var, v0Var.d()), r6.o(o6Var, v0Var.d()), r6.o(o6Var, v0Var.c()), r6.o(o6Var, v0Var.w()), v5Var, r6.o(o6Var, v0Var.N()), r6.o(o6Var, v0Var.a()), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, v0Var.f()), v0Var.h(), 0.0f, 0.0f, 0.0f, 14, null), r6.o(o6Var, v0Var.u()), r6.o(o6Var, v0Var.R()), r6.o(o6Var, v0Var.i0()), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, v0Var.o()), v0Var.p(), 0.0f, 0.0f, 0.0f, 14, null), r6.o(o6Var, v0Var.K()), r6.o(o6Var, v0Var.T()), r6.o(o6Var, v0Var.m0()), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, v0Var.s()), v0Var.t(), 0.0f, 0.0f, 0.0f, 14, null), r6.o(o6Var, v0Var.M()), r6.o(o6Var, v0Var.Q()), r6.o(o6Var, v0Var.g0()), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, v0Var.m()), v0Var.n(), 0.0f, 0.0f, 0.0f, 14, null), r6.o(o6Var, v0Var.J()), r6.o(o6Var, v0Var.d0()), r6.o(o6Var, v0Var.d0()), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, v0Var.k()), v0Var.l(), 0.0f, 0.0f, 0.0f, 14, null), r6.o(o6Var, v0Var.d0()), r6.o(o6Var, v0Var.S()), r6.o(o6Var, v0Var.k0()), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, v0Var.q()), v0Var.r(), 0.0f, 0.0f, 0.0f, 14, null), r6.o(o6Var, v0Var.L()), r6.o(o6Var, v0Var.e0()), r6.o(o6Var, v0Var.e0()), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, v0Var.e0()), v0Var.l(), 0.0f, 0.0f, 0.0f, 14, null), r6.o(o6Var, v0Var.e0()), r6.o(o6Var, v0Var.f0()), r6.o(o6Var, v0Var.f0()), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, v0Var.f0()), v0Var.l(), 0.0f, 0.0f, 0.0f, 14, null), r6.o(o6Var, v0Var.f0()), null);
            o6Var.O1(j40Var);
            return j40Var;
        }
        if (Intrinsics.g(j40VarX.M(), v5Var)) {
            return j40VarX;
        }
        j40 j40VarD = j40.d(j40VarX, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, v5Var, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -1025, 2047, null);
        o6Var.O1(j40VarD);
        return j40VarD;
    }

    @qd.l
    @androidx.compose.runtime.q
    @JvmName(name = "getFilledShape")
    public final androidx.compose.ui.graphics.j5 r(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(611926497, i10, -1, "androidx.compose.material3.TextFieldDefaults.<get-filledShape> (TextFieldDefaults.kt:790)");
        }
        androidx.compose.ui.graphics.j5 j5VarA = A(h0Var, i10 & 14);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j5VarA;
    }

    public final float t() {
        return f25092g;
    }

    public final float v() {
        return f25090e;
    }

    public final float w() {
        return f25087b;
    }

    public final float x() {
        return f25088c;
    }

    @qd.l
    @androidx.compose.runtime.q
    @JvmName(name = "getOutlinedShape")
    public final androidx.compose.ui.graphics.j5 y(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-584749279, i10, -1, "androidx.compose.material3.TextFieldDefaults.<get-outlinedShape> (TextFieldDefaults.kt:782)");
        }
        androidx.compose.ui.graphics.j5 j5VarS = nq.f25238a.s(h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j5VarS;
    }
}