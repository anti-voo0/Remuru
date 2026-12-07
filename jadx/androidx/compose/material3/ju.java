package androidx.compose.material3;

import android.view.KeyEvent;
import androidx.compose.foundation.layout.cc;
import androidx.compose.foundation.text.input.p;
import androidx.compose.material3.nv;
import androidx.compose.material3.qs;
import androidx.compose.runtime.h0;
import androidx.compose.ui.node.g;
import androidx.profileinstaller.n;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.e0;

/* JADX INFO: compiled from: SearchBar.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J]\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\n2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\f2\b\b\u0002\u0010\u000e\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00122\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0018\u0010\u0019Jõ\u0001\u00102\u001a\u00020\u00152\b\b\u0002\u0010\u001a\u001a\u00020\u00122\b\b\u0002\u0010\u001b\u001a\u00020\u00122\b\b\u0002\u0010\u001c\u001a\u00020\u00122\b\b\u0002\u0010\u001d\u001a\u00020\u00122\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010 \u001a\u00020\u00122\b\b\u0002\u0010!\u001a\u00020\u00122\b\b\u0002\u0010\"\u001a\u00020\u00122\b\b\u0002\u0010#\u001a\u00020\u00122\b\b\u0002\u0010$\u001a\u00020\u00122\b\b\u0002\u0010%\u001a\u00020\u00122\b\b\u0002\u0010&\u001a\u00020\u00122\b\b\u0002\u0010'\u001a\u00020\u00122\b\b\u0002\u0010(\u001a\u00020\u00122\b\b\u0002\u0010)\u001a\u00020\u00122\b\b\u0002\u0010*\u001a\u00020\u00122\b\b\u0002\u0010+\u001a\u00020\u00122\b\b\u0002\u0010,\u001a\u00020\u00122\b\b\u0002\u0010-\u001a\u00020\u00122\b\b\u0002\u0010.\u001a\u00020\u00122\b\b\u0002\u0010/\u001a\u00020\u00122\b\b\u0002\u00100\u001a\u00020\u00122\b\b\u0002\u00101\u001a\u00020\u0012H\u0007¢\u0006\u0004\b2\u00103J\u0090\u0002\u0010S\u001a\u00020:2\u0006\u00105\u001a\u0002042\u0006\u00107\u001a\u0002062\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020:082\b\b\u0002\u0010=\u001a\u00020<2\b\b\u0002\u0010>\u001a\u00020\b2\b\b\u0002\u0010?\u001a\u00020\b2\b\b\u0002\u0010A\u001a\u00020@2\u0015\b\u0002\u0010C\u001a\u000f\u0012\u0004\u0012\u00020:\u0018\u00010\u0007¢\u0006\u0002\bB2\u0015\b\u0002\u0010D\u001a\u000f\u0012\u0004\u0012\u00020:\u0018\u00010\u0007¢\u0006\u0002\bB2\u0015\b\u0002\u0010E\u001a\u000f\u0012\u0004\u0012\u00020:\u0018\u00010\u0007¢\u0006\u0002\bB2\u0015\b\u0002\u0010F\u001a\u000f\u0012\u0004\u0012\u00020:\u0018\u00010\u0007¢\u0006\u0002\bB2\u0015\b\u0002\u0010G\u001a\u000f\u0012\u0004\u0012\u00020:\u0018\u00010\u0007¢\u0006\u0002\bB2\n\b\u0002\u0010I\u001a\u0004\u0018\u00010H2\n\b\u0002\u0010K\u001a\u0004\u0018\u00010J2\b\b\u0002\u0010M\u001a\u00020L2\b\b\u0002\u0010O\u001a\u00020N2\b\b\u0002\u0010P\u001a\u00020\u00152\n\b\u0002\u0010R\u001a\u0004\u0018\u00010QH\u0007¢\u0006\u0004\bS\u0010TJ¤\u0002\u0010X\u001a\u00020:2\u0006\u0010U\u001a\u0002042\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020:082\u0006\u0010V\u001a\u00020\b2\u0012\u0010W\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020:082\b\b\u0002\u0010=\u001a\u00020<2\b\b\u0002\u0010>\u001a\u00020\b2\b\b\u0002\u0010?\u001a\u00020\b2\b\b\u0002\u0010A\u001a\u00020@2\u0015\b\u0002\u0010C\u001a\u000f\u0012\u0004\u0012\u00020:\u0018\u00010\u0007¢\u0006\u0002\bB2\u0015\b\u0002\u0010D\u001a\u000f\u0012\u0004\u0012\u00020:\u0018\u00010\u0007¢\u0006\u0002\bB2\u0015\b\u0002\u0010E\u001a\u000f\u0012\u0004\u0012\u00020:\u0018\u00010\u0007¢\u0006\u0002\bB2\u0015\b\u0002\u0010F\u001a\u000f\u0012\u0004\u0012\u00020:\u0018\u00010\u0007¢\u0006\u0002\bB2\u0015\b\u0002\u0010G\u001a\u000f\u0012\u0004\u0012\u00020:\u0018\u00010\u0007¢\u0006\u0002\bB2\n\b\u0002\u0010I\u001a\u0004\u0018\u00010H2\n\b\u0002\u0010K\u001a\u0004\u0018\u00010J2\b\b\u0002\u0010M\u001a\u00020L2\b\b\u0002\u0010O\u001a\u00020N2\b\b\u0002\u0010P\u001a\u00020\u00152\n\b\u0002\u0010R\u001a\u0004\u0018\u00010QH\u0007¢\u0006\u0004\bX\u0010YJÊ\u0001\u0010\\\u001a\u00020:2\u0006\u0010Z\u001a\u0002092\u0012\u0010[\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020:082\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020:082\u0006\u0010V\u001a\u00020\b2\u0012\u0010W\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020:082\b\b\u0002\u0010=\u001a\u00020<2\b\b\u0002\u0010>\u001a\u00020\b2\u0015\b\u0002\u0010C\u001a\u000f\u0012\u0004\u0012\u00020:\u0018\u00010\u0007¢\u0006\u0002\bB2\u0015\b\u0002\u0010D\u001a\u000f\u0012\u0004\u0012\u00020:\u0018\u00010\u0007¢\u0006\u0002\bB2\u0015\b\u0002\u0010E\u001a\u000f\u0012\u0004\u0012\u00020:\u0018\u00010\u0007¢\u0006\u0002\bB2\b\b\u0002\u0010P\u001a\u00020\u00152\n\b\u0002\u0010R\u001a\u0004\u0018\u00010QH\u0007¢\u0006\u0004\b\\\u0010]J#\u0010^\u001a\u00020\u00172\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u0012H\u0007¢\u0006\u0004\b^\u0010_J\u009b\u0001\u0010`\u001a\u00020\u00152\b\b\u0002\u0010\u001a\u001a\u00020\u00122\b\b\u0002\u0010\u001b\u001a\u00020\u00122\b\b\u0002\u0010\u001c\u001a\u00020\u00122\b\b\u0002\u0010\u001d\u001a\u00020\u00122\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010 \u001a\u00020\u00122\b\b\u0002\u0010!\u001a\u00020\u00122\b\b\u0002\u0010\"\u001a\u00020\u00122\b\b\u0002\u0010#\u001a\u00020\u00122\b\b\u0002\u0010$\u001a\u00020\u00122\b\b\u0002\u0010%\u001a\u00020\u00122\b\b\u0002\u0010&\u001a\u00020\u00122\b\b\u0002\u0010'\u001a\u00020\u00122\b\b\u0002\u0010(\u001a\u00020\u0012H\u0007¢\u0006\u0004\b`\u0010aJ\u0087\u0001\u0010d\u001a\u00020\u00152\b\b\u0002\u0010b\u001a\u00020\u00122\b\b\u0002\u0010\u001c\u001a\u00020\u00122\b\b\u0002\u0010\u001d\u001a\u00020\u00122\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010 \u001a\u00020\u00122\b\b\u0002\u0010!\u001a\u00020\u00122\b\b\u0002\u0010\"\u001a\u00020\u00122\b\b\u0002\u0010#\u001a\u00020\u00122\b\b\u0002\u0010$\u001a\u00020\u00122\b\b\u0002\u0010%\u001a\u00020\u00122\b\b\u0002\u0010c\u001a\u00020\u00122\b\b\u0002\u0010(\u001a\u00020\u0012H\u0007¢\u0006\u0004\bd\u0010eR\u0017\u0010k\u001a\u00020f8\u0006¢\u0006\f\n\u0004\bg\u0010h\u001a\u0004\bi\u0010jR\u0017\u0010n\u001a\u00020f8\u0006¢\u0006\f\n\u0004\bl\u0010h\u001a\u0004\bm\u0010jR \u0010r\u001a\u00020f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bo\u0010h\u0012\u0004\bq\u0010\u0003\u001a\u0004\bp\u0010jR\u0017\u0010u\u001a\u00020f8\u0006¢\u0006\f\n\u0004\bs\u0010h\u001a\u0004\bt\u0010jR\u0011\u0010x\u001a\u00020N8G¢\u0006\u0006\u001a\u0004\bv\u0010wR\u0011\u0010z\u001a\u00020N8G¢\u0006\u0006\u001a\u0004\by\u0010wR\u0011\u0010|\u001a\u00020N8G¢\u0006\u0006\u001a\u0004\b{\u0010wR\u0012\u0010\u0080\u0001\u001a\u00020}8G¢\u0006\u0006\u001a\u0004\b~\u0010\u007fR\u0013\u0010\u0082\u0001\u001a\u00020}8G¢\u0006\u0007\u001a\u0005\b\u0081\u0001\u0010\u007f¨\u0006\u0084\u0001²\u0006\r\u0010\u0083\u0001\u001a\u00020\b8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/material3/ju;", "", "<init>", "()V", "", "initialOffset", "initialOffsetLimit", "Lkotlin/Function0;", "", "canScroll", "Landroidx/compose/animation/core/n;", "snapAnimationSpec", "Landroidx/compose/animation/core/g0;", "flingAnimationSpec", "reverseLayout", "Landroidx/compose/material3/tv;", "J", "(FFLkotlin/jvm/functions/Function0;Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/g0;ZLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/tv;", "Landroidx/compose/ui/graphics/h2;", "containerColor", "dividerColor", "Landroidx/compose/material3/j40;", "inputFieldColors", "Landroidx/compose/material3/tt;", "H", "(JJLandroidx/compose/material3/j40;Landroidx/compose/runtime/h0;II)Landroidx/compose/material3/tt;", "focusedTextColor", "unfocusedTextColor", "disabledTextColor", "cursorColor", "Landroidx/compose/foundation/text/selection/v5;", "selectionColors", "focusedLeadingIconColor", "unfocusedLeadingIconColor", "disabledLeadingIconColor", "focusedTrailingIconColor", "unfocusedTrailingIconColor", "disabledTrailingIconColor", "focusedPlaceholderColor", "unfocusedPlaceholderColor", "disabledPlaceholderColor", "focusedPrefixColor", "unfocusedPrefixColor", "disabledPrefixColor", "focusedSuffixColor", "unfocusedSuffixColor", "disabledSuffixColor", "focusedContainerColor", "unfocusedContainerColor", "disabledContainerColor", "Y", "(JJJJLandroidx/compose/foundation/text/selection/v5;JJJJJJJJJJJJJJJJJJLandroidx/compose/runtime/h0;IIII)Landroidx/compose/material3/j40;", "Landroidx/compose/foundation/text/input/q;", "textFieldState", "Landroidx/compose/material3/xv;", "searchBarState", "Lkotlin/Function1;", "", "", "onSearch", "Landroidx/compose/ui/g0;", "modifier", "enabled", "readOnly", "Landroidx/compose/ui/text/v4;", "textStyle", "Landroidx/compose/runtime/q;", "placeholder", "leadingIcon", "trailingIcon", "prefix", "suffix", "Landroidx/compose/foundation/text/input/c;", "inputTransformation", "Landroidx/compose/foundation/text/input/h;", "outputTransformation", "Landroidx/compose/foundation/m6;", "scrollState", "Landroidx/compose/ui/graphics/j5;", "shape", "colors", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "p", "(Landroidx/compose/foundation/text/input/q;Landroidx/compose/material3/xv;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/text/input/c;Landroidx/compose/foundation/text/input/h;Landroidx/compose/foundation/m6;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/j40;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;III)V", "state", "expanded", "onExpandedChange", "q", "(Landroidx/compose/foundation/text/input/q;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZZLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/text/input/c;Landroidx/compose/foundation/text/input/h;Landroidx/compose/foundation/m6;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/j40;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;III)V", "query", "onQueryChange", "r", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/j40;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;III)V", "I", "(JJLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/tt;", "X", "(JJJJLandroidx/compose/foundation/text/selection/v5;JJJJJJJJJLandroidx/compose/runtime/h0;III)Landroidx/compose/material3/j40;", "textColor", "placeholderColor", "W", "(JJJLandroidx/compose/foundation/text/selection/v5;JJJJJJJJLandroidx/compose/runtime/h0;III)Landroidx/compose/material3/j40;", "Landroidx/compose/ui/unit/i;", "b", "F", "U", "()F", "TonalElevation", "c", "T", "ShadowElevation", "d", "N", "O", "Elevation", "e", "R", "InputFieldHeight", "S", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;", "inputFieldShape", "P", "fullScreenShape", "M", "dockedShape", "Landroidx/compose/foundation/layout/qa;", "V", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;", "windowInsets", "Q", "fullScreenWindowInsets", "focused", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@af
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nSearchBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarDefaults\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 5 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 6 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 7 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,2758:1\n1282#2,6:2759\n1282#2,6:2765\n1282#2,6:2773\n1282#2,3:2792\n1285#2,3:2796\n1282#2,6:2799\n1282#2,6:2805\n1282#2,6:2811\n1282#2,6:2817\n1282#2,6:2823\n1282#2,6:2829\n1282#2,6:2835\n1282#2,6:2842\n1282#2,6:2848\n1282#2,6:2859\n1282#2,6:2865\n1282#2,6:2871\n1282#2,6:2877\n1282#2,6:2883\n1282#2,6:2889\n1282#2,6:2901\n1282#2,6:2907\n1282#2,6:2914\n1282#2,6:2920\n75#3:2771\n75#3:2772\n75#3:2779\n75#3:2780\n75#3:2841\n75#3:2854\n75#3:2895\n75#3:2898\n75#3:2913\n75#3:2926\n75#3:2927\n81#4:2781\n84#4:2782\n81#4:2855\n84#4:2856\n81#4:2896\n84#4:2897\n646#5:2783\n635#5:2784\n646#5:2857\n635#5:2858\n646#5:2899\n635#5:2900\n607#6:2785\n604#6,6:2786\n605#7:2795\n85#8:2928\n*S KotlinDebug\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarDefaults\n*L\n1089#1:2759,6\n1106#1:2765,6\n1313#1:2773,6\n1337#1:2792,3\n1337#1:2796,3\n1343#1:2799,6\n1361#1:2805,6\n1366#1:2811,6\n1378#1:2817,6\n1422#1:2823,6\n1429#1:2829,6\n1447#1:2835,6\n1523#1:2842,6\n1526#1:2848,6\n1548#1:2859,6\n1549#1:2865,6\n1561#1:2871,6\n1603#1:2877,6\n1658#1:2883,6\n1661#1:2889,6\n1683#1:2901,6\n1684#1:2907,6\n1695#1:2914,6\n1738#1:2920,6\n1186#1:2771\n1299#1:2772\n1325#1:2779\n1326#1:2780\n1509#1:2841\n1527#1:2854\n1662#1:2895\n1668#1:2898\n1692#1:2913\n1775#1:2926\n1836#1:2927\n1328#1:2781\n1329#1:2782\n1529#1:2855\n1530#1:2856\n1664#1:2896\n1665#1:2897\n1332#1:2783\n1332#1:2784\n1533#1:2857\n1533#1:2858\n1668#1:2899\n1668#1:2900\n1337#1:2785\n1337#1:2786,6\n1337#1:2795\n1324#1:2928\n*E\n"})
public final class ju {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final ju f23917a = new ju();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f23918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f23919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f23920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f23921e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f23922f = 0;

    /* JADX INFO: compiled from: SearchBar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function1<androidx.compose.ui.input.key.c, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f23923a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ xv f23924b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.r0 f23925c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.focus.s f23926d;

        /* JADX INFO: renamed from: androidx.compose.material3.ju$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SearchBar.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.SearchBarDefaults$InputField$1$1$1", f = "SearchBar.kt", i = {}, l = {1346}, m = "invokeSuspend", n = {}, s = {})
        static final class C0183a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f23927a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ xv f23928b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0183a(xv xvVar, Continuation<? super C0183a> continuation) {
                super(2, continuation);
                this.f23928b = xvVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0183a(this.f23928b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f23927a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    xv xvVar = this.f23928b;
                    this.f23927a = 1;
                    if (xvVar.c(this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                }
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((C0183a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        a(boolean z10, xv xvVar, kotlinx.coroutines.r0 r0Var, androidx.compose.ui.focus.s sVar) {
            this.f23923a = z10;
            this.f23924b = xvVar;
            this.f23925c = r0Var;
            this.f23926d = sVar;
        }

        public final Boolean d(KeyEvent keyEvent) {
            if (!this.f23923a && !nv.W0(this.f23924b)) {
                long jA = androidx.compose.ui.input.key.e.a(keyEvent);
                androidx.compose.ui.input.key.b.f33566b.getClass();
                if (androidx.compose.ui.input.key.b.P4(jA, androidx.compose.ui.input.key.b.f33680u)) {
                    kotlinx.coroutines.k.f(this.f23925c, null, null, new C0183a(this.f23924b, null), 3, null);
                    return Boolean.TRUE;
                }
            }
            if (nv.W0(this.f23924b)) {
                long jA2 = androidx.compose.ui.input.key.e.a(keyEvent);
                androidx.compose.ui.input.key.b.f33566b.getClass();
                if (androidx.compose.ui.input.key.b.P4(jA2, androidx.compose.ui.input.key.b.f33680u)) {
                    androidx.compose.ui.focus.s sVar = this.f23926d;
                    androidx.compose.ui.focus.h.f32076b.getClass();
                    sVar.c(androidx.compose.ui.focus.h.f32082h);
                    return Boolean.TRUE;
                }
            }
            return Boolean.FALSE;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(androidx.compose.ui.input.key.c cVar) {
            return d(cVar.h());
        }
    }

    /* JADX INFO: compiled from: SearchBar.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.SearchBarDefaults$InputField$10$1", f = "SearchBar.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f23929a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f23930b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.focus.s f23931c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(boolean z10, androidx.compose.ui.focus.s sVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f23930b = z10;
            this.f23931c = sVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f23930b, this.f23931c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f23929a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            if (this.f23930b) {
                androidx.compose.ui.focus.s.a(this.f23931c, false, 1, null);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: SearchBar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSearchBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarDefaults$InputField$15$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,2758:1\n70#2:2759\n67#2,9:2760\n77#2:2799\n79#3,6:2769\n86#3,3:2784\n89#3,2:2793\n93#3:2798\n347#4,9:2775\n356#4,3:2795\n4206#5,6:2787\n*S KotlinDebug\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarDefaults$InputField$15$1\n*L\n1576#1:2759\n1576#1:2760,9\n1576#1:2799\n1576#1:2769,6\n1576#1:2784,3\n1576#1:2793,2\n1576#1:2798\n1576#1:2775,9\n1576#1:2795,3\n1576#1:2787,6\n*E\n"})
    static final class c implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f23932a;

        /* JADX WARN: Multi-variable type inference failed */
        c(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f23932a = function2;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(314348414, i10, -1, "androidx.compose.material3.SearchBarDefaults.InputField.<anonymous>.<anonymous> (SearchBar.kt:1575)");
            }
            androidx.compose.ui.g0 g0VarM = androidx.compose.foundation.layout.q7.m(androidx.compose.ui.g0.O, nv.f25301l, 0.0f, 2, null);
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f23932a;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarM);
            g.a aVar = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar.b();
            if (h0Var.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B);
            } else {
                h0Var.v();
            }
            Function2 function2A = androidx.compose.material.n.a(aVar, h0Var, f1VarK, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            if (androidx.compose.material.sb.a(function2, h0Var, androidx.compose.material.j.a(aVar, h0Var, g0VarN, 0))) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: SearchBar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSearchBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarDefaults$InputField$16$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,2758:1\n55#2:2759\n70#3:2760\n67#3,9:2761\n77#3:2800\n79#4,6:2770\n86#4,3:2785\n89#4,2:2794\n93#4:2799\n347#5,9:2776\n356#5,3:2796\n4206#6,6:2788\n*S KotlinDebug\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarDefaults$InputField$16$1\n*L\n1580#1:2759\n1580#1:2760\n1580#1:2761,9\n1580#1:2800\n1580#1:2770,6\n1580#1:2785,3\n1580#1:2794,2\n1580#1:2799\n1580#1:2776,9\n1580#1:2796,3\n1580#1:2788,6\n*E\n"})
    static final class d implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f23933a;

        /* JADX WARN: Multi-variable type inference failed */
        d(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f23933a = function2;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(581893311, i10, -1, "androidx.compose.material3.SearchBarDefaults.InputField.<anonymous>.<anonymous> (SearchBar.kt:1579)");
            }
            androidx.compose.ui.g0 g0VarM = androidx.compose.foundation.layout.q7.m(androidx.compose.ui.g0.O, -nv.f25301l, 0.0f, 2, null);
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f23933a;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarM);
            g.a aVar = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar.b();
            if (h0Var.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B);
            } else {
                h0Var.v();
            }
            Function2 function2A = androidx.compose.material.n.a(aVar, h0Var, f1VarK, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            if (androidx.compose.material.sb.a(function2, h0Var, androidx.compose.material.j.a(aVar, h0Var, g0VarN, 0))) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: SearchBar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class e implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ j40 f23934a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f23935b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f23936c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.j5 f23937d;

        e(j40 j40Var, boolean z10, boolean z11, androidx.compose.ui.graphics.j5 j5Var) {
            this.f23934a = j40Var;
            this.f23935b = z10;
            this.f23936c = z11;
            this.f23937d = j5Var;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1551441816, i10, -1, "androidx.compose.material3.SearchBarDefaults.InputField.<anonymous> (SearchBar.kt:1586)");
            }
            androidx.compose.foundation.layout.c0.b(androidx.compose.material3.internal.b4.O(androidx.compose.ui.g0.O, new nv.s(new PropertyReference0Impl(androidx.compose.animation.i2.c(this.f23934a.b(this.f23935b, false, this.f23936c), jm.b(c0.h1.FastEffects, h0Var, 6), null, null, h0Var, 0, 12)) { // from class: androidx.compose.material3.ju.e.a
                @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((androidx.compose.runtime.d9) this.receiver).getValue();
                }
            }), this.f23937d), h0Var, 0);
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

    /* JADX INFO: compiled from: SearchBar.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.SearchBarDefaults$InputField$18$1", f = "SearchBar.kt", i = {}, l = {1607}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f23938a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f23939b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.focus.s f23940c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(boolean z10, androidx.compose.ui.focus.s sVar, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f23939b = z10;
            this.f23940c = sVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f23939b, this.f23940c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f23938a;
            if (i10 == 0) {
                ResultKt.n(obj);
                if (this.f23939b) {
                    this.f23938a = 1;
                    if (kotlinx.coroutines.c1.b(100L, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                return Unit.f107790a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            androidx.compose.ui.focus.s.a(this.f23940c, false, 1, null);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((f) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: SearchBar.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.SearchBarDefaults$InputField$2$1$1", f = "SearchBar.kt", i = {}, l = {1363}, m = "invokeSuspend", n = {}, s = {})
    static final class g extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f23941a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ xv f23942b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(xv xvVar, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f23942b = xvVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f23942b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f23941a;
            if (i10 == 0) {
                ResultKt.n(obj);
                xv xvVar = this.f23942b;
                this.f23941a = 1;
                if (xvVar.c(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((g) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: SearchBar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class h implements Function3<Function2<? super androidx.compose.runtime.h0, ? super Integer, ? extends Unit>, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f23943a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f23944b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f23945c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f23946d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f23947e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f23948f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ j40 f23949g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean f23950h;

        /* JADX INFO: compiled from: SearchBar.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nSearchBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarDefaults$InputField$23$1$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,2758:1\n70#2:2759\n67#2,9:2760\n77#2:2799\n79#3,6:2769\n86#3,3:2784\n89#3,2:2793\n93#3:2798\n347#4,9:2775\n356#4,3:2795\n4206#5,6:2787\n*S KotlinDebug\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarDefaults$InputField$23$1$1\n*L\n1709#1:2759\n1709#1:2760,9\n1709#1:2799\n1709#1:2769,6\n1709#1:2784,3\n1709#1:2793,2\n1709#1:2798\n1709#1:2775,9\n1709#1:2795,3\n1709#1:2787,6\n*E\n"})
        static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f23951a;

            /* JADX WARN: Multi-variable type inference failed */
            a(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
                this.f23951a = function2;
            }

            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
                if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(1718822048, i10, -1, "androidx.compose.material3.SearchBarDefaults.InputField.<anonymous>.<anonymous>.<anonymous> (SearchBar.kt:1708)");
                }
                androidx.compose.ui.g0 g0VarM = androidx.compose.foundation.layout.q7.m(androidx.compose.ui.g0.O, nv.f25301l, 0.0f, 2, null);
                Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f23951a;
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
                int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
                androidx.compose.runtime.z0 z0VarU = h0Var.u();
                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarM);
                g.a aVar = androidx.compose.ui.node.g.S;
                Function0<androidx.compose.ui.node.g> function0B = aVar.b();
                if (h0Var.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0Var.A();
                if (h0Var.Y()) {
                    h0Var.z0(function0B);
                } else {
                    h0Var.v();
                }
                Function2 function2A = androidx.compose.material.n.a(aVar, h0Var, f1VarK, h0Var, z0VarU);
                if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                    androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
                }
                if (androidx.compose.material.sb.a(function2, h0Var, androidx.compose.material.j.a(aVar, h0Var, g0VarN, 0))) {
                    androidx.compose.runtime.j0.P();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
                d(h0Var, num.intValue());
                return Unit.f107790a;
            }
        }

        /* JADX INFO: compiled from: SearchBar.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nSearchBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarDefaults$InputField$23$2$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,2758:1\n55#2:2759\n70#3:2760\n67#3,9:2761\n77#3:2800\n79#4,6:2770\n86#4,3:2785\n89#4,2:2794\n93#4:2799\n347#5,9:2776\n356#5,3:2796\n4206#6,6:2788\n*S KotlinDebug\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarDefaults$InputField$23$2$1\n*L\n1713#1:2759\n1713#1:2760\n1713#1:2761,9\n1713#1:2800\n1713#1:2770,6\n1713#1:2785,3\n1713#1:2794,2\n1713#1:2799\n1713#1:2776,9\n1713#1:2796,3\n1713#1:2788,6\n*E\n"})
        static final class b implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f23952a;

            /* JADX WARN: Multi-variable type inference failed */
            b(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
                this.f23952a = function2;
            }

            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
                if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-305306680, i10, -1, "androidx.compose.material3.SearchBarDefaults.InputField.<anonymous>.<anonymous>.<anonymous> (SearchBar.kt:1712)");
                }
                androidx.compose.ui.g0 g0VarM = androidx.compose.foundation.layout.q7.m(androidx.compose.ui.g0.O, -nv.f25301l, 0.0f, 2, null);
                Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f23952a;
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
                int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
                androidx.compose.runtime.z0 z0VarU = h0Var.u();
                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarM);
                g.a aVar = androidx.compose.ui.node.g.S;
                Function0<androidx.compose.ui.node.g> function0B = aVar.b();
                if (h0Var.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0Var.A();
                if (h0Var.Y()) {
                    h0Var.z0(function0B);
                } else {
                    h0Var.v();
                }
                Function2 function2A = androidx.compose.material.n.a(aVar, h0Var, f1VarK, h0Var, z0VarU);
                if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                    androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
                }
                if (androidx.compose.material.sb.a(function2, h0Var, androidx.compose.material.j.a(aVar, h0Var, g0VarN, 0))) {
                    androidx.compose.runtime.j0.P();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
                d(h0Var, num.intValue());
                return Unit.f107790a;
            }
        }

        /* JADX INFO: compiled from: SearchBar.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class c implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ j40 f23953a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ boolean f23954b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ boolean f23955c;

            c(j40 j40Var, boolean z10, boolean z11) {
                this.f23953a = j40Var;
                this.f23954b = z10;
                this.f23955c = z11;
            }

            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
                if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-1197464330, i10, -1, "androidx.compose.material3.SearchBarDefaults.InputField.<anonymous>.<anonymous> (SearchBar.kt:1718)");
                }
                androidx.compose.foundation.layout.c0.b(androidx.compose.material3.internal.b4.O(androidx.compose.ui.g0.O, new nv.s(new PropertyReference0Impl(androidx.compose.animation.i2.c(this.f23953a.b(this.f23954b, false, this.f23955c), jm.b(c0.h1.FastEffects, h0Var, 6), null, null, h0Var, 0, 12)) { // from class: androidx.compose.material3.ju.h.c.a
                    @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
                    public Object get() {
                        return ((androidx.compose.runtime.d9) this.receiver).getValue();
                    }
                }), ju.f23917a.S(h0Var, 6)), h0Var, 0);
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

        /* JADX WARN: Multi-variable type inference failed */
        h(String str, boolean z10, androidx.compose.foundation.interaction.j jVar, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, j40 j40Var, boolean z11) {
            this.f23943a = str;
            this.f23944b = z10;
            this.f23945c = jVar;
            this.f23946d = function2;
            this.f23947e = function22;
            this.f23948f = function23;
            this.f23949g = j40Var;
            this.f23950h = z11;
        }

        @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
        @androidx.compose.runtime.q
        public final void d(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, androidx.compose.runtime.h0 h0Var, int i10) throws Throwable {
            int i11;
            androidx.compose.runtime.internal.g gVar;
            if ((i10 & 6) == 0) {
                i11 = i10 | (h0Var.t0(function2) ? 4 : 2);
            } else {
                i11 = i10;
            }
            if (!h0Var.r((i11 & 19) != 18, i11 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-813926844, i11, -1, "androidx.compose.material3.SearchBarDefaults.InputField.<anonymous> (SearchBar.kt:1698)");
            }
            n40 n40Var = n40.f25086a;
            int i12 = i11;
            String str = this.f23943a;
            boolean z10 = this.f23944b;
            androidx.compose.ui.text.input.j1 j1VarC = androidx.compose.ui.text.input.j1.f36709a.c();
            androidx.compose.foundation.interaction.j jVar = this.f23945c;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function22 = this.f23946d;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function23 = this.f23947e;
            androidx.compose.runtime.internal.g gVarE = null;
            if (function23 == null) {
                h0Var.N(1691265870);
                h0Var.J();
                gVar = null;
            } else {
                h0Var.N(1691265871);
                androidx.compose.runtime.internal.g gVarE2 = androidx.compose.runtime.internal.a0.e(1718822048, true, new a(function23), h0Var, 54);
                h0Var.J();
                gVar = gVarE2;
            }
            Function2<androidx.compose.runtime.h0, Integer, Unit> function24 = this.f23948f;
            if (function24 == null) {
                h0Var.N(1691490155);
            } else {
                h0Var.N(1691490156);
                gVarE = androidx.compose.runtime.internal.a0.e(-305306680, true, new b(function24), h0Var, 54);
            }
            h0Var.J();
            n40Var.h(str, function2, z10, true, j1VarC, jVar, false, null, function22, gVar, gVarE, null, null, null, ju.f23917a.S(h0Var, 6), this.f23949g, n40.o(n40Var, 0.0f, 0.0f, 0.0f, 0.0f, 15, null), androidx.compose.runtime.internal.a0.e(-1197464330, true, new c(this.f23949g, this.f23944b, this.f23950h), h0Var, 54), h0Var, ((i12 << 3) & org.objectweb.asm.w.Y1) | 27648, 113246208, 14528);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(Function2<? super androidx.compose.runtime.h0, ? super Integer, ? extends Unit> function2, androidx.compose.runtime.h0 h0Var, Integer num) throws Throwable {
            d(function2, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: SearchBar.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.SearchBarDefaults$InputField$24$1", f = "SearchBar.kt", i = {}, l = {1742}, m = "invokeSuspend", n = {}, s = {})
    static final class i extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f23956a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f23957b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.focus.s f23958c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(boolean z10, androidx.compose.ui.focus.s sVar, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f23957b = z10;
            this.f23958c = sVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(this.f23957b, this.f23958c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f23956a;
            if (i10 == 0) {
                ResultKt.n(obj);
                if (this.f23957b) {
                    this.f23956a = 1;
                    if (kotlinx.coroutines.c1.b(100L, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                return Unit.f107790a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            androidx.compose.ui.focus.s.a(this.f23958c, false, 1, null);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((i) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: SearchBar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSearchBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarDefaults$InputField$5$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,2758:1\n70#2:2759\n67#2,9:2760\n77#2:2799\n79#3,6:2769\n86#3,3:2784\n89#3,2:2793\n93#3:2798\n347#4,9:2775\n356#4,3:2795\n4206#5,6:2787\n*S KotlinDebug\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarDefaults$InputField$5$1\n*L\n1393#1:2759\n1393#1:2760,9\n1393#1:2799\n1393#1:2769,6\n1393#1:2784,3\n1393#1:2793,2\n1393#1:2798\n1393#1:2775,9\n1393#1:2795,3\n1393#1:2787,6\n*E\n"})
    static final class j implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f23959a;

        /* JADX WARN: Multi-variable type inference failed */
        j(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f23959a = function2;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(759038428, i10, -1, "androidx.compose.material3.SearchBarDefaults.InputField.<anonymous>.<anonymous> (SearchBar.kt:1392)");
            }
            androidx.compose.ui.g0 g0VarM = androidx.compose.foundation.layout.q7.m(androidx.compose.ui.g0.O, nv.f25301l, 0.0f, 2, null);
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f23959a;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarM);
            g.a aVar = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar.b();
            if (h0Var.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B);
            } else {
                h0Var.v();
            }
            Function2 function2A = androidx.compose.material.n.a(aVar, h0Var, f1VarK, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            if (androidx.compose.material.sb.a(function2, h0Var, androidx.compose.material.j.a(aVar, h0Var, g0VarN, 0))) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: SearchBar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSearchBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarDefaults$InputField$6$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,2758:1\n55#2:2759\n70#3:2760\n67#3,9:2761\n77#3:2800\n79#4,6:2770\n86#4,3:2785\n89#4,2:2794\n93#4:2799\n347#5,9:2776\n356#5,3:2796\n4206#6,6:2788\n*S KotlinDebug\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarDefaults$InputField$6$1\n*L\n1397#1:2759\n1397#1:2760\n1397#1:2761,9\n1397#1:2800\n1397#1:2770,6\n1397#1:2785,3\n1397#1:2794,2\n1397#1:2799\n1397#1:2776,9\n1397#1:2796,3\n1397#1:2788,6\n*E\n"})
    static final class k implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f23960a;

        /* JADX WARN: Multi-variable type inference failed */
        k(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f23960a = function2;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(55642171, i10, -1, "androidx.compose.material3.SearchBarDefaults.InputField.<anonymous>.<anonymous> (SearchBar.kt:1396)");
            }
            androidx.compose.ui.g0 g0VarM = androidx.compose.foundation.layout.q7.m(androidx.compose.ui.g0.O, -nv.f25301l, 0.0f, 2, null);
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f23960a;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarM);
            g.a aVar = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar.b();
            if (h0Var.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B);
            } else {
                h0Var.v();
            }
            Function2 function2A = androidx.compose.material.n.a(aVar, h0Var, f1VarK, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            if (androidx.compose.material.sb.a(function2, h0Var, androidx.compose.material.j.a(aVar, h0Var, g0VarN, 0))) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: SearchBar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class l implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ j40 f23961a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f23962b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.j5 f23963c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.d9<Boolean> f23964d;

        l(j40 j40Var, boolean z10, androidx.compose.ui.graphics.j5 j5Var, androidx.compose.runtime.d9<Boolean> d9Var) {
            this.f23961a = j40Var;
            this.f23962b = z10;
            this.f23963c = j5Var;
            this.f23964d = d9Var;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1500441906, i10, -1, "androidx.compose.material3.SearchBarDefaults.InputField.<anonymous> (SearchBar.kt:1403)");
            }
            androidx.compose.foundation.layout.c0.b(androidx.compose.material3.internal.b4.O(androidx.compose.ui.g0.O, new nv.s(new PropertyReference0Impl(androidx.compose.animation.i2.c(this.f23961a.b(this.f23962b, false, ju.E(this.f23964d)), jm.b(c0.h1.FastEffects, h0Var, 6), null, null, h0Var, 0, 12)) { // from class: androidx.compose.material3.ju.l.a
                @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((androidx.compose.runtime.d9) this.receiver).getValue();
                }
            }), this.f23963c), h0Var, 0);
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

    /* JADX INFO: compiled from: SearchBar.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.SearchBarDefaults$InputField$8$1$1", f = "SearchBar.kt", i = {}, l = {1424}, m = "invokeSuspend", n = {}, s = {})
    static final class m extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f23965a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ xv f23966b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(xv xvVar, Continuation<? super m> continuation) {
            super(2, continuation);
            this.f23966b = xvVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new m(this.f23966b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f23965a;
            if (i10 == 0) {
                ResultKt.n(obj);
                xv xvVar = this.f23966b;
                this.f23965a = 1;
                if (xvVar.c(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((m) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: SearchBar.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.SearchBarDefaults$InputField$9$1", f = "SearchBar.kt", i = {}, l = {1442}, m = "invokeSuspend", n = {}, s = {})
    static final class n extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f23967a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ xv f23968b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.input.q f23969c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.r0 f23970d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.d9<Boolean> f23971e;

        /* JADX INFO: compiled from: SearchBar.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.material3.SearchBarDefaults$InputField$9$1$2", f = "SearchBar.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<CharSequence, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f23972a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f23973b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Ref.IntRef f23974c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ xv f23975d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.r0 f23976e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ androidx.compose.runtime.d9<Boolean> f23977f;

            /* JADX INFO: renamed from: androidx.compose.material3.ju$n$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: SearchBar.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.material3.SearchBarDefaults$InputField$9$1$2$1", f = "SearchBar.kt", i = {}, l = {1438}, m = "invokeSuspend", n = {}, s = {})
            static final class C0184a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f23978a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ xv f23979b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0184a(xv xvVar, Continuation<? super C0184a> continuation) {
                    super(2, continuation);
                    this.f23979b = xvVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0184a(this.f23979b, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f23978a;
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        xv xvVar = this.f23979b;
                        this.f23978a = 1;
                        if (xvVar.c(this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.n(obj);
                    }
                    return Unit.f107790a;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                    return ((C0184a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Ref.IntRef intRef, xv xvVar, kotlinx.coroutines.r0 r0Var, androidx.compose.runtime.d9<Boolean> d9Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f23974c = intRef;
                this.f23975d = xvVar;
                this.f23976e = r0Var;
                this.f23977f = d9Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f23974c, this.f23975d, this.f23976e, this.f23977f, continuation);
                aVar.f23973b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.f23972a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                int length = ((CharSequence) this.f23973b).length();
                if (length > this.f23974c.f108334a && ju.E(this.f23977f) && !nv.W0(this.f23975d)) {
                    kotlinx.coroutines.k.f(this.f23976e, null, null, new C0184a(this.f23975d, null), 3, null);
                }
                this.f23974c.f108334a = length;
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(CharSequence charSequence, Continuation<? super Unit> continuation) {
                return ((a) create(charSequence, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: SearchBar.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class b<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final b<T> f23980a = new b<>();

            b() {
            }

            public final Object a(CharSequence charSequence, Continuation<? super Unit> continuation) {
                return Unit.f107790a;
            }

            @Override // kotlinx.coroutines.flow.j
            public Object emit(Object obj, Continuation continuation) {
                return Unit.f107790a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(xv xvVar, androidx.compose.foundation.text.input.q qVar, kotlinx.coroutines.r0 r0Var, androidx.compose.runtime.d9<Boolean> d9Var, Continuation<? super n> continuation) {
            super(2, continuation);
            this.f23968b = xvVar;
            this.f23969c = qVar;
            this.f23970d = r0Var;
            this.f23971e = d9Var;
        }

        public static CharSequence j(androidx.compose.foundation.text.input.q qVar) {
            return qVar.q();
        }

        private static final CharSequence n(androidx.compose.foundation.text.input.q qVar) {
            return qVar.q();
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new n(this.f23968b, this.f23969c, this.f23970d, this.f23971e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f23967a;
            if (i10 == 0) {
                ResultKt.n(obj);
                if (!nv.W0(this.f23968b)) {
                    Ref.IntRef intRef = new Ref.IntRef();
                    intRef.f108334a = this.f23969c.q().length();
                    final androidx.compose.foundation.text.input.q qVar = this.f23969c;
                    e0.j jVar = new e0.j(androidx.compose.runtime.t8.z(new Function0() { // from class: androidx.compose.material3.ku
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return qVar.q();
                        }
                    }), new a(intRef, this.f23968b, this.f23970d, this.f23971e, null));
                    kotlinx.coroutines.flow.j jVar2 = b.f23980a;
                    this.f23967a = 1;
                    if (jVar.collect(jVar2, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((n) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    static {
        c0.e0 e0Var = c0.e0.f67017a;
        float fA = e0Var.a();
        f23918b = fA;
        f23919c = e0Var.a();
        f23920d = fA;
        f23921e = c0.g2.f67149a.e();
    }

    private ju() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(Function1 function1, androidx.compose.ui.focus.v0 v0Var) {
        if (v0Var.a()) {
            function1.invoke(Boolean.TRUE);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(String str, boolean z10, String str2, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.D1(k0Var, str);
        if (z10) {
            androidx.compose.ui.semantics.h0.b2(k0Var, str2);
        }
        return Unit.f107790a;
    }

    private static final Unit C(Function1 function1, String str, androidx.compose.foundation.text.j5 j5Var) {
        function1.invoke(str);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(ju juVar, String str, Function1 function1, Function1 function12, boolean z10, Function1 function13, androidx.compose.ui.g0 g0Var, boolean z11, Function2 function2, Function2 function22, Function2 function23, j40 j40Var, androidx.compose.foundation.interaction.j jVar, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        juVar.r(str, function1, function12, z10, function13, g0Var, z11, function2, function22, function23, j40Var, jVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), i12);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean E(androidx.compose.runtime.d9<Boolean> d9Var) {
        return d9Var.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(boolean z10, kotlinx.coroutines.r0 r0Var, xv xvVar, androidx.compose.ui.focus.v0 v0Var) {
        if (v0Var.a() && z10) {
            kotlinx.coroutines.k.f(r0Var, null, null, new g(xvVar, null), 3, null);
        }
        return Unit.f107790a;
    }

    private static final boolean K() {
        return true;
    }

    private static final ue L(float f10, float f11, Function0 function0, boolean z10, androidx.compose.animation.core.n nVar, androidx.compose.animation.core.g0 g0Var) {
        return new ue(f10, f11, function0, z10, nVar, g0Var);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Renamed to TonalElevation. Not to be confused with ShadowElevation.", replaceWith = @ReplaceWith(expression = "TonalElevation", imports = {}))
    public static /* synthetic */ void O() {
    }

    public static Unit d(Function1 function1, String str, androidx.compose.foundation.text.j5 j5Var) {
        function1.invoke(str);
        return Unit.f107790a;
    }

    public static /* synthetic */ boolean i() {
        return true;
    }

    public static ue k(float f10, float f11, Function0 function0, boolean z10, androidx.compose.animation.core.n nVar, androidx.compose.animation.core.g0 g0Var) {
        return new ue(f10, f11, function0, z10, nVar, g0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(String str, xv xvVar, String str2, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.D1(k0Var, str);
        if (nv.W0(xvVar)) {
            androidx.compose.ui.semantics.h0.b2(k0Var, str2);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(Function1 function1, androidx.compose.foundation.text.input.q qVar, Function0 function0) {
        function1.invoke(qVar.q().toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(xv xvVar, kotlinx.coroutines.r0 r0Var) {
        if (!nv.W0(xvVar)) {
            kotlinx.coroutines.k.f(r0Var, null, null, new m(xvVar, null), 3, null);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(ju juVar, androidx.compose.foundation.text.input.q qVar, xv xvVar, Function1 function1, androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, androidx.compose.ui.text.v4 v4Var, Function2 function2, Function2 function22, Function2 function23, Function2 function24, Function2 function25, androidx.compose.foundation.text.input.c cVar, androidx.compose.foundation.text.input.h hVar, androidx.compose.foundation.m6 m6Var, androidx.compose.ui.graphics.j5 j5Var, j40 j40Var, androidx.compose.foundation.interaction.j jVar, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        juVar.p(qVar, xvVar, function1, g0Var, z10, z11, v4Var, function2, function22, function23, function24, function25, cVar, hVar, m6Var, j5Var, j40Var, jVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), i12);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(Function1 function1, androidx.compose.ui.focus.v0 v0Var) {
        if (v0Var.a()) {
            function1.invoke(Boolean.TRUE);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(String str, boolean z10, String str2, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.D1(k0Var, str);
        if (z10) {
            androidx.compose.ui.semantics.h0.b2(k0Var, str2);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(Function1 function1, androidx.compose.foundation.text.input.q qVar, Function0 function0) {
        function1.invoke(qVar.q().toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(ju juVar, androidx.compose.foundation.text.input.q qVar, Function1 function1, boolean z10, Function1 function12, androidx.compose.ui.g0 g0Var, boolean z11, boolean z12, androidx.compose.ui.text.v4 v4Var, Function2 function2, Function2 function22, Function2 function23, Function2 function24, Function2 function25, androidx.compose.foundation.text.input.c cVar, androidx.compose.foundation.text.input.h hVar, androidx.compose.foundation.m6 m6Var, androidx.compose.ui.graphics.j5 j5Var, j40 j40Var, androidx.compose.foundation.interaction.j jVar, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        juVar.q(qVar, function1, z10, function12, g0Var, z11, z12, v4Var, function2, function22, function23, function24, function25, cVar, hVar, m6Var, j5Var, j40Var, jVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), i12);
        return Unit.f107790a;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final tt H(long j10, long j11, @qd.m j40 j40Var, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        int i12;
        j40 j40VarY;
        long jR = (i11 & 1) != 0 ? r6.r(c0.g2.f67149a.c(), h0Var, 6) : j10;
        long jR2 = (i11 & 2) != 0 ? r6.r(c0.h2.f67209a.c(), h0Var, 6) : j11;
        if ((i11 & 4) != 0) {
            i12 = i10;
            j40VarY = Y(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, jR, jR, jR, h0Var, 0, 0, (i10 & 14) | ((i10 << 3) & org.objectweb.asm.w.Y1) | ((i10 << 6) & 896) | (i10 & 7168), 1048575);
        } else {
            i12 = i10;
            j40VarY = j40Var;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(701925149, i12, -1, "androidx.compose.material3.SearchBarDefaults.colors (SearchBar.kt:1137)");
        }
        tt ttVar = new tt(jR, jR2, j40VarY, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return ttVar;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    @androidx.compose.runtime.q
    public final /* synthetic */ tt I(long j10, long j11, androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        long jR = (i11 & 1) != 0 ? r6.r(c0.g2.f67149a.c(), h0Var, 6) : j10;
        long jR2 = (i11 & 2) != 0 ? r6.r(c0.h2.f67209a.c(), h0Var, 6) : j11;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(891254734, i10, -1, "androidx.compose.material3.SearchBarDefaults.colors (SearchBar.kt:1753)");
        }
        int i12 = i10 << 3;
        long j12 = jR;
        long j13 = jR2;
        tt ttVar = new tt(j12, j13, Y(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, jR, jR, jR, h0Var, 0, 0, ((i10 << 6) & 896) | (i10 & 14) | (i12 & org.objectweb.asm.w.Y1) | (i12 & 7168), 1048575), null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return ttVar;
    }

    @qd.l
    @androidx.compose.runtime.q
    @af
    public final tv J(float f10, float f11, @qd.m Function0<Boolean> function0, @qd.m androidx.compose.animation.core.n<Float> nVar, @qd.m androidx.compose.animation.core.g0<Float> g0Var, boolean z10, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        final Function0<Boolean> function02;
        final float f12 = (i11 & 1) != 0 ? 0.0f : f10;
        final float f13 = (i11 & 2) != 0 ? -3.4028235E38f : f11;
        if ((i11 & 4) != 0) {
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new yt();
                h0Var.h0(objR0);
            }
            function02 = (Function0) objR0;
        } else {
            function02 = function0;
        }
        final androidx.compose.animation.core.n<Float> nVarB = (i11 & 8) != 0 ? jm.b(c0.h1.DefaultEffects, h0Var, 6) : nVar;
        final androidx.compose.animation.core.g0<Float> g0VarB = (i11 & 16) != 0 ? androidx.compose.animation.v2.b(h0Var, 0) : g0Var;
        final boolean z11 = (i11 & 32) != 0 ? false : z10;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1222500790, i10, -1, "androidx.compose.material3.SearchBarDefaults.enterAlwaysSearchBarScrollBehavior (SearchBar.kt:1094)");
        }
        Object[] objArr = {nVarB, g0VarB, function02, Boolean.valueOf(z11)};
        androidx.compose.runtime.saveable.d0<ue, ?> d0VarC = ue.f27920h.c(function02, nVarB, g0VarB);
        boolean z12 = true;
        boolean z13 = ((((i10 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.R(f13)) || (i10 & 48) == 32) | (((6 ^ (i10 & 14)) > 4 && h0Var.R(f12)) || (i10 & 6) == 4) | ((((i10 & 896) ^ androidx.media3.exoplayer.i5.R0) > 256 && h0Var.M(function02)) || (i10 & androidx.media3.exoplayer.i5.R0) == 256);
        if ((((458752 & i10) ^ n.c.f61245m) <= 131072 || !h0Var.P(z11)) && (i10 & n.c.f61245m) != 131072) {
            z12 = false;
        }
        boolean zT0 = z13 | z12 | h0Var.t0(nVarB) | h0Var.t0(g0VarB);
        Object objR02 = h0Var.r0();
        if (zT0 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
            Function0 function03 = new Function0() { // from class: androidx.compose.material3.zt
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ju.k(f12, f13, function02, z11, nVarB, g0VarB);
                }
            };
            h0Var.h0(function03);
            objR02 = function03;
        }
        ue ueVar = (ue) androidx.compose.runtime.saveable.j.l(objArr, d0VarC, (Function0) objR02, h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return ueVar;
    }

    @qd.l
    @androidx.compose.runtime.q
    @JvmName(name = "getDockedShape")
    public final androidx.compose.ui.graphics.j5 M(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1447354121, i10, -1, "androidx.compose.material3.SearchBarDefaults.<get-dockedShape> (SearchBar.kt:1047)");
        }
        androidx.compose.ui.graphics.j5 j5VarI = dx.i(c0.h2.f67209a.d(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j5VarI;
    }

    public final float N() {
        return f23920d;
    }

    @qd.l
    @androidx.compose.runtime.q
    @JvmName(name = "getFullScreenShape")
    public final androidx.compose.ui.graphics.j5 P(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-2009956471, i10, -1, "androidx.compose.material3.SearchBarDefaults.<get-fullScreenShape> (SearchBar.kt:1043)");
        }
        androidx.compose.ui.graphics.j5 j5VarI = dx.i(c0.h2.f67209a.f(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j5VarI;
    }

    @qd.l
    @androidx.compose.runtime.q
    @JvmName(name = "getFullScreenWindowInsets")
    public final androidx.compose.foundation.layout.qa Q(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1745169224, i10, -1, "androidx.compose.material3.SearchBarDefaults.<get-fullScreenWindowInsets> (SearchBar.kt:1059)");
        }
        androidx.compose.foundation.layout.qa qaVarA = androidx.compose.foundation.layout.jc.A(androidx.compose.foundation.layout.qa.f10358a, h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return qaVarA;
    }

    public final float R() {
        return f23921e;
    }

    @qd.l
    @androidx.compose.runtime.q
    @JvmName(name = "getInputFieldShape")
    public final androidx.compose.ui.graphics.j5 S(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1770571533, i10, -1, "androidx.compose.material3.SearchBarDefaults.<get-inputFieldShape> (SearchBar.kt:1039)");
        }
        androidx.compose.ui.graphics.j5 j5VarI = dx.i(c0.g2.f67149a.f(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j5VarI;
    }

    public final float T() {
        return f23919c;
    }

    public final float U() {
        return f23918b;
    }

    @qd.l
    @androidx.compose.runtime.q
    @JvmName(name = "getWindowInsets")
    public final androidx.compose.foundation.layout.qa V(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1795925906, i10, -1, "androidx.compose.material3.SearchBarDefaults.<get-windowInsets> (SearchBar.kt:1053)");
        }
        androidx.compose.foundation.layout.qa qaVarA = androidx.compose.material3.internal.o3.a(androidx.compose.foundation.layout.qa.f10358a, h0Var, 6);
        cc.a aVar = androidx.compose.foundation.layout.cc.f9823b;
        aVar.getClass();
        int iG = androidx.compose.foundation.layout.cc.g();
        aVar.getClass();
        androidx.compose.foundation.layout.qa qaVarK = androidx.compose.foundation.layout.ya.k(qaVarA, androidx.compose.foundation.layout.cc.k() | iG);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return qaVarK;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    @androidx.compose.runtime.q
    public final /* synthetic */ j40 W(long j10, long j11, long j12, androidx.compose.foundation.text.selection.v5 v5Var, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, androidx.compose.runtime.h0 h0Var, int i10, int i11, int i12) {
        long jW;
        androidx.compose.foundation.text.selection.v5 v5Var2;
        long jW2;
        long jW3;
        long jW4;
        long jR = (i12 & 1) != 0 ? r6.r(c0.g2.f67149a.i(), h0Var, 6) : j10;
        if ((i12 & 2) != 0) {
            c0.v0 v0Var = c0.v0.f68062a;
            jW = androidx.compose.ui.graphics.h2.w(r6.r(v0Var.k(), h0Var, 6), v0Var.l(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW = j11;
        }
        long jR2 = (i12 & 4) != 0 ? r6.r(c0.v0.f68062a.c(), h0Var, 6) : j12;
        androidx.compose.foundation.text.selection.v5 v5Var3 = (i12 & 8) != 0 ? (androidx.compose.foundation.text.selection.v5) h0Var.f0(androidx.compose.foundation.text.selection.x5.c()) : v5Var;
        long jR3 = (i12 & 16) != 0 ? r6.r(c0.g2.f67149a.k(), h0Var, 6) : j13;
        long jR4 = (i12 & 32) != 0 ? r6.r(c0.g2.f67149a.k(), h0Var, 6) : j14;
        if ((i12 & 64) != 0) {
            c0.v0 v0Var2 = c0.v0.f68062a;
            v5Var2 = v5Var3;
            jW2 = androidx.compose.ui.graphics.h2.w(r6.r(v0Var2.o(), h0Var, 6), v0Var2.p(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            v5Var2 = v5Var3;
            jW2 = j15;
        }
        long jR5 = (i12 & 128) != 0 ? r6.r(c0.g2.f67149a.o(), h0Var, 6) : j16;
        long jR6 = (i12 & 256) != 0 ? r6.r(c0.g2.f67149a.o(), h0Var, 6) : j17;
        if ((i12 & 512) != 0) {
            c0.v0 v0Var3 = c0.v0.f68062a;
            jW3 = androidx.compose.ui.graphics.h2.w(r6.r(v0Var3.s(), h0Var, 6), v0Var3.t(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW3 = j18;
        }
        long jR7 = (i12 & 1024) != 0 ? r6.r(c0.g2.f67149a.m(), h0Var, 6) : j19;
        if ((i12 & 2048) != 0) {
            c0.v0 v0Var4 = c0.v0.f68062a;
            jW4 = androidx.compose.ui.graphics.h2.w(r6.r(v0Var4.k(), h0Var, 6), v0Var4.l(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW4 = j20;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1842555178, i10, i11, "androidx.compose.material3.SearchBarDefaults.inputFieldColors (SearchBar.kt:1854)");
        }
        int i13 = i10 << 3;
        int i14 = i11 << 3;
        int i15 = i11 << 6;
        long j21 = jR;
        long j22 = jR7;
        androidx.compose.foundation.text.selection.v5 v5Var4 = v5Var2;
        j40 j40VarY = Y(j21, jR, jW, jR2, v5Var4, jR3, jR4, jW2, jR5, jR6, jW3, j22, j22, jW4, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, h0Var, (i10 & 14) | (i13 & org.objectweb.asm.w.Y1) | (i13 & 896) | (i13 & 7168) | (57344 & i13) | (458752 & i13) | (3670016 & i13) | (29360128 & i13) | (234881024 & i13) | (i13 & androidx.media3.common.z.J), ((i10 >> 27) & 14) | (i14 & org.objectweb.asm.w.Y1) | (i15 & 896) | (i15 & 7168), i14 & 7168, 8372224);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j40VarY;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    @androidx.compose.runtime.q
    public final /* synthetic */ j40 X(long j10, long j11, long j12, long j13, androidx.compose.foundation.text.selection.v5 v5Var, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, androidx.compose.runtime.h0 h0Var, int i10, int i11, int i12) {
        long jW;
        androidx.compose.foundation.text.selection.v5 v5Var2;
        long jR;
        long jW2;
        long jW3;
        long jW4;
        long j23;
        long jR2 = (i12 & 1) != 0 ? r6.r(c0.g2.f67149a.i(), h0Var, 6) : j10;
        long jR3 = (i12 & 2) != 0 ? r6.r(c0.g2.f67149a.i(), h0Var, 6) : j11;
        if ((i12 & 4) != 0) {
            c0.v0 v0Var = c0.v0.f68062a;
            jW = androidx.compose.ui.graphics.h2.w(r6.r(v0Var.k(), h0Var, 6), v0Var.l(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW = j12;
        }
        long jR4 = (i12 & 8) != 0 ? r6.r(c0.v0.f68062a.c(), h0Var, 6) : j13;
        androidx.compose.foundation.text.selection.v5 v5Var3 = (i12 & 16) != 0 ? (androidx.compose.foundation.text.selection.v5) h0Var.f0(androidx.compose.foundation.text.selection.x5.c()) : v5Var;
        long jR5 = (i12 & 32) != 0 ? r6.r(c0.g2.f67149a.k(), h0Var, 6) : j14;
        if ((i12 & 64) != 0) {
            v5Var2 = v5Var3;
            jR = r6.r(c0.g2.f67149a.k(), h0Var, 6);
        } else {
            v5Var2 = v5Var3;
            jR = j15;
        }
        if ((i12 & 128) != 0) {
            c0.v0 v0Var2 = c0.v0.f68062a;
            jW2 = androidx.compose.ui.graphics.h2.w(r6.r(v0Var2.o(), h0Var, 6), v0Var2.p(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW2 = j16;
        }
        long jR6 = (i12 & 256) != 0 ? r6.r(c0.g2.f67149a.o(), h0Var, 6) : j17;
        long jR7 = (i12 & 512) != 0 ? r6.r(c0.g2.f67149a.o(), h0Var, 6) : j18;
        if ((i12 & 1024) != 0) {
            c0.v0 v0Var3 = c0.v0.f68062a;
            jW3 = androidx.compose.ui.graphics.h2.w(r6.r(v0Var3.s(), h0Var, 6), v0Var3.t(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW3 = j19;
        }
        long jR8 = (i12 & 2048) != 0 ? r6.r(c0.g2.f67149a.m(), h0Var, 6) : j20;
        long jR9 = (i12 & 4096) != 0 ? r6.r(c0.g2.f67149a.m(), h0Var, 6) : j21;
        if ((i12 & 8192) != 0) {
            c0.v0 v0Var4 = c0.v0.f68062a;
            jW4 = androidx.compose.ui.graphics.h2.w(r6.r(v0Var4.k(), h0Var, 6), v0Var4.l(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW4 = j22;
        }
        if (androidx.compose.runtime.j0.G()) {
            j23 = jW4;
            androidx.compose.runtime.j0.Q(-2048506052, i10, i11, "androidx.compose.material3.SearchBarDefaults.inputFieldColors (SearchBar.kt:1794)");
        } else {
            j23 = jW4;
        }
        c0.v0 v0Var5 = c0.v0.f68062a;
        long jR10 = r6.r(v0Var5.e0(), h0Var, 6);
        long jR11 = r6.r(v0Var5.e0(), h0Var, 6);
        long jW5 = androidx.compose.ui.graphics.h2.w(r6.r(v0Var5.e0(), h0Var, 6), v0Var5.l(), 0.0f, 0.0f, 0.0f, 14, null);
        long jR12 = r6.r(v0Var5.f0(), h0Var, 6);
        long jR13 = r6.r(v0Var5.f0(), h0Var, 6);
        long jW6 = androidx.compose.ui.graphics.h2.w(r6.r(v0Var5.f0(), h0Var, 6), v0Var5.l(), 0.0f, 0.0f, 0.0f, 14, null);
        c0.g2 g2Var = c0.g2.f67149a;
        long j24 = jR2;
        long j25 = jR3;
        long j26 = jR4;
        long j27 = jR5;
        long j28 = jR;
        long j29 = jW2;
        long j30 = jR6;
        long j31 = jR7;
        long j32 = jW3;
        j40 j40VarY = Y(j24, j25, jW, j26, v5Var2, j27, j28, j29, j30, j31, j32, jR8, jR9, j23, jR10, jR11, jW5, jR12, jR13, jW6, r6.r(g2Var.c(), h0Var, 6), r6.r(g2Var.c(), h0Var, 6), r6.r(g2Var.c(), h0Var, 6), h0Var, i10 & 2147483646, i11 & 8190, (i11 >> 3) & 7168, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j40VarY;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final j40 Y(long j10, long j11, long j12, long j13, @qd.m androidx.compose.foundation.text.selection.v5 v5Var, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11, int i12, int i13) {
        long jW;
        long jW2;
        long jW3;
        long jW4;
        long jW5;
        long jW6;
        long jR = (i13 & 1) != 0 ? r6.r(c0.g2.f67149a.i(), h0Var, 6) : j10;
        long jR2 = (i13 & 2) != 0 ? r6.r(c0.g2.f67149a.i(), h0Var, 6) : j11;
        if ((i13 & 4) != 0) {
            c0.v0 v0Var = c0.v0.f68062a;
            jW = androidx.compose.ui.graphics.h2.w(r6.r(v0Var.k(), h0Var, 6), v0Var.l(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW = j12;
        }
        long jR3 = (i13 & 8) != 0 ? r6.r(c0.v0.f68062a.c(), h0Var, 6) : j13;
        androidx.compose.foundation.text.selection.v5 v5Var2 = (i13 & 16) != 0 ? (androidx.compose.foundation.text.selection.v5) h0Var.f0(androidx.compose.foundation.text.selection.x5.c()) : v5Var;
        long jR4 = (i13 & 32) != 0 ? r6.r(c0.g2.f67149a.k(), h0Var, 6) : j14;
        long jR5 = (i13 & 64) != 0 ? r6.r(c0.g2.f67149a.k(), h0Var, 6) : j15;
        if ((i13 & 128) != 0) {
            c0.v0 v0Var2 = c0.v0.f68062a;
            jW2 = androidx.compose.ui.graphics.h2.w(r6.r(v0Var2.o(), h0Var, 6), v0Var2.p(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW2 = j16;
        }
        long jR6 = (i13 & 256) != 0 ? r6.r(c0.g2.f67149a.o(), h0Var, 6) : j17;
        long jR7 = (i13 & 512) != 0 ? r6.r(c0.g2.f67149a.o(), h0Var, 6) : j18;
        if ((i13 & 1024) != 0) {
            c0.v0 v0Var3 = c0.v0.f68062a;
            jW3 = androidx.compose.ui.graphics.h2.w(r6.r(v0Var3.s(), h0Var, 6), v0Var3.t(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW3 = j19;
        }
        long jR8 = (i13 & 2048) != 0 ? r6.r(c0.g2.f67149a.m(), h0Var, 6) : j20;
        long jR9 = (i13 & 4096) != 0 ? r6.r(c0.g2.f67149a.m(), h0Var, 6) : j21;
        if ((i13 & 8192) != 0) {
            c0.v0 v0Var4 = c0.v0.f68062a;
            jW4 = androidx.compose.ui.graphics.h2.w(r6.r(v0Var4.k(), h0Var, 6), v0Var4.l(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW4 = j22;
        }
        long jR10 = (i13 & 16384) != 0 ? r6.r(c0.v0.f68062a.e0(), h0Var, 6) : j23;
        long jR11 = (32768 & i13) != 0 ? r6.r(c0.v0.f68062a.e0(), h0Var, 6) : j24;
        if ((65536 & i13) != 0) {
            c0.v0 v0Var5 = c0.v0.f68062a;
            jW5 = androidx.compose.ui.graphics.h2.w(r6.r(v0Var5.e0(), h0Var, 6), v0Var5.l(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW5 = j25;
        }
        long jR12 = (131072 & i13) != 0 ? r6.r(c0.v0.f68062a.f0(), h0Var, 6) : j26;
        long jR13 = (262144 & i13) != 0 ? r6.r(c0.v0.f68062a.f0(), h0Var, 6) : j27;
        if ((524288 & i13) != 0) {
            c0.v0 v0Var6 = c0.v0.f68062a;
            jW6 = androidx.compose.ui.graphics.h2.w(r6.r(v0Var6.f0(), h0Var, 6), v0Var6.l(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW6 = j28;
        }
        long jR14 = (1048576 & i13) != 0 ? r6.r(c0.g2.f67149a.c(), h0Var, 6) : j29;
        long jR15 = (2097152 & i13) != 0 ? r6.r(c0.g2.f67149a.c(), h0Var, 6) : j30;
        long jR16 = (i13 & 4194304) != 0 ? r6.r(c0.g2.f67149a.c(), h0Var, 6) : j31;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-2000124979, i10, i11, "androidx.compose.material3.SearchBarDefaults.inputFieldColors (SearchBar.kt:1220)");
        }
        int i14 = i12 << 12;
        int i15 = i11 << 3;
        int i16 = i11 << 18;
        int i17 = i11 >> 24;
        long j32 = jR2;
        j40 j40VarK = n40.f25086a.k(jR, j32, jW, 0L, jR14, jR15, jR16, 0L, jR3, 0L, v5Var2, 0L, 0L, 0L, 0L, jR4, jR5, jW2, 0L, jR6, jR7, jW3, 0L, 0L, 0L, 0L, 0L, jR8, jR9, jW4, 0L, 0L, 0L, 0L, 0L, jR10, jR11, jW5, 0L, jR12, jR13, jW6, 0L, h0Var, (i10 & androidx.media3.exoplayer.analytics.b.f50371b0) | (i14 & 57344) | (i14 & org.objectweb.asm.w.f117652d) | (i14 & 3670016) | ((i10 << 15) & 234881024), ((i10 >> 12) & 14) | (i10 & org.objectweb.asm.w.f117652d) | (i10 & 3670016) | (i10 & 29360128) | ((i10 << 3) & androidx.media3.common.z.J), ((i10 >> 27) & 14) | (i15 & org.objectweb.asm.w.Y1) | (i16 & 29360128) | (i16 & 234881024) | (i16 & androidx.media3.common.z.J), (33488896 & i15) | ((i11 << 6) & androidx.media3.common.z.J), (i17 & 14) | 3072 | (i17 & org.objectweb.asm.w.Y1), 1204058760, 2191);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j40VarK;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x058f  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0591  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x059c  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x05a5  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x05bd  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x05c0  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x05d0  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x05d6  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x062d  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x062f  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0637  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x063a  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0652  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x066a  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0675  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x068d  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x069a  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x07a5  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x07aa  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x07c1  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x07d3  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x07d9  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x07dd  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x07e0  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0801  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x083d  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x085d  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x0871  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x0891  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x08b8  */
    /* JADX WARN: Removed duplicated region for block: B:402:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0123  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    @af
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p(@qd.l final androidx.compose.foundation.text.input.q qVar, @qd.l xv xvVar, @qd.l final Function1<? super String, Unit> function1, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, @qd.m androidx.compose.ui.text.v4 v4Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25, @qd.m androidx.compose.foundation.text.input.c cVar, @qd.m androidx.compose.foundation.text.input.h hVar, @qd.m androidx.compose.foundation.m6 m6Var, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m j40 j40Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        int i13;
        int i14;
        boolean z12;
        int i15;
        boolean z13;
        androidx.compose.ui.text.v4 v4Var2;
        int i16;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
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
        int i29;
        xv xvVar2;
        final androidx.compose.ui.g0 g0Var2;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28;
        final androidx.compose.foundation.text.input.c cVar2;
        final androidx.compose.foundation.m6 m6Var2;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final j40 j40Var2;
        final androidx.compose.foundation.interaction.j jVar2;
        final boolean z14;
        final boolean z15;
        final androidx.compose.ui.text.v4 v4Var3;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function29;
        androidx.compose.runtime.h0 h0Var2;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function210;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function211;
        final androidx.compose.foundation.text.input.h hVar2;
        androidx.compose.runtime.o7 o7VarC0;
        boolean z16;
        androidx.compose.ui.text.v4 v4Var4;
        androidx.compose.foundation.text.input.c cVar3;
        androidx.compose.foundation.text.input.h hVar3;
        boolean z17;
        androidx.compose.foundation.m6 m6VarF;
        androidx.compose.ui.graphics.j5 j5Var3;
        int i30;
        j40 j40VarY;
        int i31;
        androidx.compose.foundation.interaction.j jVar3;
        j40 j40Var3;
        int i32;
        androidx.compose.ui.g0 g0Var3;
        boolean z18;
        androidx.compose.ui.text.v4 v4Var5;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function212;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function213;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function214;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function215;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function216;
        androidx.compose.ui.graphics.j5 j5Var4;
        androidx.compose.foundation.interaction.j jVar4;
        int i33;
        long jF0;
        boolean z19;
        final xv xvVar3;
        boolean zP;
        androidx.compose.ui.focus.s sVar;
        boolean zM;
        Object objR0;
        androidx.compose.foundation.text.m5 m5Var;
        boolean z20;
        Object objR02;
        androidx.compose.foundation.text.m5 m5Var2;
        androidx.compose.runtime.internal.g gVarE;
        androidx.compose.runtime.internal.g gVar;
        androidx.compose.runtime.internal.g gVarE2;
        androidx.compose.runtime.h0 h0Var3;
        androidx.compose.ui.focus.s sVar2;
        boolean zT0;
        Object objR03;
        final xv xvVar4;
        boolean zM2;
        Object objR04;
        androidx.compose.foundation.text.input.q qVar2;
        androidx.compose.runtime.d9 d9Var;
        boolean z21;
        boolean zP2;
        Object objR05;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(759286022);
        if ((i12 & 1) != 0) {
            i13 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i13 = (h0VarA0.M(qVar) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
        } else if ((i10 & 48) == 0) {
            i13 |= h0VarA0.M(xvVar) ? 32 : 16;
        }
        if ((i12 & 4) != 0) {
            i13 |= androidx.media3.exoplayer.i5.R0;
        } else if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i13 |= h0VarA0.t0(function1) ? 256 : 128;
        }
        int i34 = i12 & 8;
        if (i34 != 0) {
            i13 |= 3072;
        } else {
            if ((i10 & 3072) == 0) {
                i13 |= h0VarA0.M(g0Var) ? 2048 : 1024;
            }
            i14 = i12 & 16;
            int i35 = 8192;
            if (i14 == 0) {
                i13 |= 24576;
            } else {
                if ((i10 & 24576) == 0) {
                    z12 = z10;
                    i13 |= h0VarA0.P(z12) ? 16384 : 8192;
                }
                i15 = i12 & 32;
                if (i15 != 0) {
                    i13 |= n.c.f61245m;
                    z13 = z11;
                } else {
                    z13 = z11;
                    if ((i10 & n.c.f61245m) == 0) {
                        i13 |= h0VarA0.P(z13) ? 131072 : 65536;
                    }
                }
                if ((i10 & 1572864) == 0) {
                    v4Var2 = v4Var;
                    i13 |= ((i12 & 64) == 0 && h0VarA0.M(v4Var2)) ? 1048576 : 524288;
                } else {
                    v4Var2 = v4Var;
                }
                i16 = i12 & 128;
                if (i16 != 0) {
                    i13 |= 12582912;
                    function26 = function2;
                } else {
                    function26 = function2;
                    if ((i10 & 12582912) == 0) {
                        i13 |= h0VarA0.t0(function26) ? 8388608 : 4194304;
                    }
                }
                i17 = i12 & 256;
                if (i17 != 0) {
                    i13 |= 100663296;
                } else if ((i10 & 100663296) == 0) {
                    i13 |= h0VarA0.t0(function22) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                }
                i18 = i12 & 512;
                if (i18 != 0) {
                    i13 |= 805306368;
                } else {
                    if ((i10 & 805306368) == 0) {
                        i19 = i18;
                        i13 |= h0VarA0.t0(function23) ? 536870912 : 268435456;
                    }
                    i20 = i12 & 1024;
                    if (i20 == 0) {
                        i22 = i11 | 6;
                        i21 = i20;
                    } else if ((i11 & 6) == 0) {
                        i21 = i20;
                        i22 = i11 | (h0VarA0.t0(function24) ? 4 : 2);
                    } else {
                        i21 = i20;
                        i22 = i11;
                    }
                    i23 = i12 & 2048;
                    if (i23 == 0) {
                        i22 |= 48;
                        i24 = i23;
                    } else if ((i11 & 48) == 0) {
                        i24 = i23;
                        i22 |= h0VarA0.t0(function25) ? 32 : 16;
                    } else {
                        i24 = i23;
                    }
                    int i36 = i22;
                    i25 = i12 & 4096;
                    if (i25 == 0) {
                        i26 = i36 | androidx.media3.exoplayer.i5.R0;
                    } else {
                        int i37 = i36;
                        if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                            i37 |= h0VarA0.M(cVar) ? 256 : 128;
                        }
                        i26 = i37;
                    }
                    i27 = i12 & 8192;
                    if (i27 != 0) {
                        i28 = i26;
                        if ((i11 & 3072) == 0) {
                            i28 |= h0VarA0.M(hVar) ? 2048 : 1024;
                        }
                        if ((i11 & 24576) == 0) {
                            if ((i12 & 16384) == 0 && h0VarA0.M(m6Var)) {
                                i35 = 16384;
                            }
                            i28 |= i35;
                        }
                        if ((i11 & n.c.f61245m) == 0) {
                            i28 |= ((i12 & 32768) == 0 && h0VarA0.M(j5Var)) ? 131072 : 65536;
                        }
                        if ((i11 & 1572864) == 0) {
                            i28 |= ((i12 & 65536) == 0 && h0VarA0.M(j40Var)) ? 1048576 : 524288;
                        }
                        i29 = i12 & 131072;
                        if (i29 != 0) {
                            i28 |= 12582912;
                        } else if ((i11 & 12582912) == 0) {
                            i28 |= h0VarA0.M(jVar) ? 8388608 : 4194304;
                        }
                        if ((i12 & 262144) != 0) {
                            i28 |= 100663296;
                        } else if ((i11 & 100663296) == 0) {
                            i28 |= h0VarA0.M(this) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i28 & 38347923) == 38347922) ? false : true, i13 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                androidx.compose.ui.g0 g0Var4 = i34 != 0 ? androidx.compose.ui.g0.O : g0Var;
                                boolean z22 = i14 != 0 ? true : z12;
                                z16 = i15 != 0 ? false : z13;
                                if ((i12 & 64) != 0) {
                                    i13 &= -3670017;
                                    v4Var4 = (androidx.compose.ui.text.v4) h0VarA0.f0(q50.I());
                                } else {
                                    v4Var4 = v4Var2;
                                }
                                int i38 = i13;
                                Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function217 = i16 != 0 ? null : function26;
                                Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function218 = i17 != 0 ? null : function22;
                                Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function219 = i19 != 0 ? null : function23;
                                Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function220 = i21 != 0 ? null : function24;
                                Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function221 = i24 != 0 ? null : function25;
                                cVar3 = i25 != 0 ? null : cVar;
                                hVar3 = i27 != 0 ? null : hVar;
                                if ((i12 & 16384) != 0) {
                                    z17 = true;
                                    i28 &= -57345;
                                    m6VarF = androidx.compose.foundation.b6.f(0, h0VarA0, 0, 1);
                                } else {
                                    z17 = true;
                                    m6VarF = m6Var;
                                }
                                if ((i12 & 32768) != 0) {
                                    androidx.compose.ui.graphics.j5 j5VarS = S(h0VarA0, (i28 >> 24) & 14);
                                    i28 &= -458753;
                                    j5Var3 = j5VarS;
                                } else {
                                    j5Var3 = j5Var;
                                }
                                int i39 = i28;
                                if ((i12 & 65536) != 0) {
                                    i30 = 759286022;
                                    j40VarY = Y(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, h0VarA0, 0, 0, (i39 >> 15) & 7168, androidx.compose.runtime.composer.linkbuffer.g.f30058e);
                                    h0VarA0 = h0VarA0;
                                    i31 = i39 & (-3670017);
                                } else {
                                    i30 = 759286022;
                                    j40VarY = j40Var;
                                    i31 = i39;
                                }
                                if (i29 != 0) {
                                    j40Var3 = j40VarY;
                                    i32 = i31;
                                    g0Var3 = g0Var4;
                                    z18 = z22;
                                    v4Var5 = v4Var4;
                                    i13 = i38;
                                    function212 = function217;
                                    function213 = function218;
                                    function214 = function219;
                                    function215 = function220;
                                    function216 = function221;
                                    j5Var4 = j5Var3;
                                    jVar3 = null;
                                } else {
                                    jVar3 = jVar;
                                    j40Var3 = j40VarY;
                                    i32 = i31;
                                    g0Var3 = g0Var4;
                                    z18 = z22;
                                    v4Var5 = v4Var4;
                                    i13 = i38;
                                    function212 = function217;
                                    function213 = function218;
                                    function214 = function219;
                                    function215 = function220;
                                    function216 = function221;
                                    j5Var4 = j5Var3;
                                }
                            } else {
                                h0VarA0.E();
                                if ((i12 & 64) != 0) {
                                    i13 &= -3670017;
                                }
                                if ((i12 & 16384) != 0) {
                                    i28 &= -57345;
                                }
                                if ((i12 & 32768) != 0) {
                                    i28 &= -458753;
                                }
                                if ((i12 & 65536) != 0) {
                                    i28 &= -3670017;
                                }
                                g0Var3 = g0Var;
                                function213 = function22;
                                function214 = function23;
                                function215 = function24;
                                cVar3 = cVar;
                                hVar3 = hVar;
                                m6VarF = m6Var;
                                j5Var4 = j5Var;
                                jVar3 = jVar;
                                z18 = z12;
                                z16 = z13;
                                v4Var5 = v4Var2;
                                function212 = function26;
                                i32 = i28;
                                i30 = 759286022;
                                function216 = function25;
                                j40Var3 = j40Var;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(i30, i13, i32, "androidx.compose.material3.SearchBarDefaults.InputField (SearchBar.kt:1310)");
                            }
                            if (jVar3 == null) {
                                h0VarA0.N(-1701839691);
                                Object objR06 = h0VarA0.r0();
                                if (objR06 == androidx.compose.runtime.h0.f30440a.a()) {
                                    objR06 = androidx.compose.foundation.interaction.i.a();
                                    h0VarA0.h0(objR06);
                                }
                                jVar4 = (androidx.compose.foundation.interaction.j) objR06;
                                h0VarA0.J();
                            } else {
                                h0VarA0.N(-470540702);
                                h0VarA0.J();
                                jVar4 = jVar3;
                            }
                            androidx.compose.runtime.d9 d9VarA = androidx.compose.foundation.interaction.d.a(jVar4, h0VarA0, 0);
                            androidx.compose.ui.focus.s sVar3 = (androidx.compose.ui.focus.s) h0VarA0.f0(androidx.compose.ui.platform.o1.n());
                            androidx.compose.foundation.interaction.j jVar5 = jVar4;
                            int iB = ((r0.c) h0VarA0.f0(androidx.compose.ui.platform.o1.t())).b();
                            r0.a.f118246b.getClass();
                            Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function222 = function212;
                            final boolean z23 = iB == r0.a.f118247c;
                            Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function223 = function215;
                            final String strB = androidx.compose.material3.internal.m3.b(qs.b.Q, h0VarA0, 0);
                            Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function224 = function216;
                            final String strB2 = androidx.compose.material3.internal.m3.b(qs.b.T, h0VarA0, 0);
                            long jT = v4Var5.t();
                            if (jT != 16) {
                                jF0 = jT;
                                i33 = i32;
                            } else {
                                i33 = i32;
                                jF0 = j40Var3.f0(z18, false, E(d9VarA));
                            }
                            androidx.compose.ui.text.v4 v4VarE0 = v4Var5.e0(new androidx.compose.ui.text.v4(jF0, 0L, (androidx.compose.ui.text.font.v0) null, (androidx.compose.ui.text.font.q0) null, (androidx.compose.ui.text.font.r0) null, (androidx.compose.ui.text.font.y) null, (String) null, 0L, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, 0L, (androidx.compose.ui.text.style.n) null, (androidx.compose.ui.graphics.h5) null, (androidx.compose.ui.graphics.drawscope.i) null, 0, 0, 0L, (androidx.compose.ui.text.style.w) null, (androidx.compose.ui.text.b1) null, (androidx.compose.ui.text.style.j) null, 0, 0, (androidx.compose.ui.text.style.y) null, 16777214, (DefaultConstructorMarker) null));
                            Object objR07 = h0VarA0.r0();
                            h0.a aVar = androidx.compose.runtime.h0.f30440a;
                            if (objR07 == aVar.a()) {
                                objR07 = androidx.compose.runtime.y1.o(EmptyCoroutineContext.f108033a, h0VarA0);
                                h0VarA0.h0(objR07);
                            }
                            final kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) objR07;
                            boolean zP3 = h0VarA0.P(z23);
                            androidx.compose.ui.text.v4 v4Var6 = v4Var5;
                            int i40 = i13 & org.objectweb.asm.w.Y1;
                            boolean zT02 = zP3 | (i40 == 32) | h0VarA0.t0(r0Var) | h0VarA0.t0(sVar3);
                            Object objR08 = h0VarA0.r0();
                            if (zT02) {
                                z19 = z18;
                            } else {
                                z19 = z18;
                                if (objR08 != aVar.a()) {
                                    xvVar3 = xvVar;
                                }
                                androidx.compose.ui.g0 g0VarA = androidx.compose.foundation.layout.u9.A(androidx.compose.ui.input.key.g.b(g0Var3, (Function1) objR08), nv.U0(), f23921e, nv.f25299j, 0.0f, 8, null);
                                androidx.compose.ui.g0 g0Var5 = g0Var3;
                                zP = h0VarA0.P(z23) | h0VarA0.t0(r0Var) | (i40 != 32);
                                Object objR09 = h0VarA0.r0();
                                if (zP) {
                                    sVar = sVar3;
                                    if (objR09 == aVar.a()) {
                                    }
                                    androidx.compose.ui.g0 g0VarA2 = androidx.compose.ui.focus.f.a(g0VarA, (Function1) objR09);
                                    zM = h0VarA0.M(strB) | (i40 == 32) | h0VarA0.M(strB2);
                                    objR0 = h0VarA0.r0();
                                    if (zM || objR0 == aVar.a()) {
                                        objR0 = new Function1() { // from class: androidx.compose.material3.iu
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return ju.s(strB, xvVar3, strB2, (androidx.compose.ui.semantics.k0) obj);
                                            }
                                        };
                                        h0VarA0.h0(objR0);
                                    }
                                    androidx.compose.ui.g0 g0VarF = androidx.compose.ui.semantics.y.f(g0VarA2, false, (Function1) objR0, 1, null);
                                    p.c cVar4 = p.c.f14630b;
                                    boolean z24 = z23;
                                    androidx.compose.ui.graphics.l5 l5Var = new androidx.compose.ui.graphics.l5(j40Var3.f(false), null);
                                    androidx.compose.ui.text.input.t.f36758b.getClass();
                                    m5Var = new androidx.compose.foundation.text.m5(0, (Boolean) null, 0, androidx.compose.ui.text.input.t.f36763g, (androidx.compose.ui.text.input.p0) null, (Boolean) null, (a1.e) null, org.objectweb.asm.w.f117665f2, (DefaultConstructorMarker) null);
                                    int i41 = i13 & 14;
                                    int i42 = i13;
                                    z20 = ((i13 & 896) != 256) | (i41 != 4);
                                    objR02 = h0VarA0.r0();
                                    if (!z20 || objR02 == aVar.a()) {
                                        m5Var2 = m5Var;
                                        objR02 = new androidx.compose.foundation.text.input.f() { // from class: androidx.compose.material3.vt
                                            @Override // androidx.compose.foundation.text.input.f
                                            public final void a(Function0 function0) {
                                                ju.t(function1, qVar, function0);
                                            }
                                        };
                                        h0VarA0.h0(objR02);
                                    } else {
                                        m5Var2 = m5Var;
                                    }
                                    androidx.compose.foundation.text.input.f fVar = (androidx.compose.foundation.text.input.f) objR02;
                                    n40 n40Var = n40.f25086a;
                                    if (function213 != null) {
                                        h0VarA0.N(-1698078028);
                                        h0VarA0.J();
                                        gVarE = null;
                                    } else {
                                        h0VarA0.N(-1698078027);
                                        gVarE = androidx.compose.runtime.internal.a0.e(759038428, true, new j(function213), h0VarA0, 54);
                                        h0VarA0.J();
                                    }
                                    if (function214 != null) {
                                        h0VarA0.N(-1697869615);
                                        h0VarA0.J();
                                        gVar = gVarE;
                                        gVarE2 = null;
                                    } else {
                                        h0VarA0.N(-1697869614);
                                        gVar = gVarE;
                                        gVarE2 = androidx.compose.runtime.internal.a0.e(55642171, true, new k(function214), h0VarA0, 54);
                                        h0VarA0.J();
                                    }
                                    boolean z25 = z19;
                                    j40 j40Var4 = j40Var3;
                                    int i43 = i33;
                                    h0Var3 = h0VarA0;
                                    sVar2 = sVar;
                                    Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function225 = function213;
                                    Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function226 = function214;
                                    androidx.compose.ui.graphics.j5 j5Var5 = j5Var4;
                                    androidx.compose.foundation.text.input.h hVar4 = hVar3;
                                    int i44 = i42 >> 6;
                                    boolean z26 = z16;
                                    androidx.compose.foundation.text.input.c cVar5 = cVar3;
                                    androidx.compose.foundation.m6 m6Var3 = m6VarF;
                                    androidx.compose.foundation.text.b1.C(qVar, g0VarF, z25, z26, cVar5, v4VarE0, m5Var2, fVar, cVar4, null, jVar5, l5Var, hVar4, n40Var.p(qVar, z25, cVar4, hVar4, jVar5, null, null, function222, gVar, gVarE2, function223, function224, null, false, j40Var4, n40.o(n40Var, 0.0f, 0.0f, 0.0f, 0.0f, 15, null), androidx.compose.runtime.internal.a0.e(1500441906, true, new l(j40Var3, z25, j5Var4, d9VarA), h0VarA0, 54), h0Var3, i41 | androidx.media3.exoplayer.i5.R0 | ((i42 >> 9) & org.objectweb.asm.w.Y1) | (i43 & 7168) | (i42 & 29360128), (i43 & 14) | 14155776 | (i43 & org.objectweb.asm.w.Y1) | ((i43 >> 6) & 57344), 12384), m6Var3, h0Var3, 102236160 | i41 | (i44 & 896) | (i44 & 7168) | ((i43 << 6) & 57344), ((i43 >> 3) & 896) | (i43 & 57344), 512);
                                    zT0 = (i40 != 32) | h0Var3.t0(r0Var);
                                    objR03 = h0Var3.r0();
                                    if (!zT0 || objR03 == aVar.a()) {
                                        xvVar4 = xvVar;
                                        objR03 = new Function0() { // from class: androidx.compose.material3.wt
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return ju.u(xvVar4, r0Var);
                                            }
                                        };
                                        h0Var3.h0(objR03);
                                    } else {
                                        xvVar4 = xvVar;
                                    }
                                    nv.C(jVar5, (Function0) objR03, h0Var3, 0);
                                    zM2 = (i40 != 32) | (i41 != 4) | h0Var3.M(d9VarA) | h0Var3.t0(r0Var);
                                    objR04 = h0Var3.r0();
                                    if (!zM2 || objR04 == aVar.a()) {
                                        xv xvVar5 = xvVar4;
                                        objR04 = new n(xvVar5, qVar, r0Var, d9VarA, null);
                                        xvVar2 = xvVar5;
                                        qVar2 = qVar;
                                        d9Var = d9VarA;
                                        h0Var3.h0(objR04);
                                    } else {
                                        qVar2 = qVar;
                                        xvVar2 = xvVar4;
                                        d9Var = d9VarA;
                                    }
                                    androidx.compose.runtime.y1.h(xvVar2, qVar2, (Function2) objR04, h0Var3, ((i42 >> 3) & 14) | ((i42 << 3) & org.objectweb.asm.w.Y1));
                                    z21 = nv.W0(xvVar2) && E(d9Var) && z24;
                                    Boolean boolValueOf = Boolean.valueOf(nv.W0(xvVar2));
                                    zP2 = h0Var3.P(z21) | h0Var3.t0(sVar2);
                                    objR05 = h0Var3.r0();
                                    if (!zP2 || objR05 == aVar.a()) {
                                        objR05 = new b(z21, sVar2, null);
                                        h0Var3.h0(objR05);
                                    }
                                    androidx.compose.runtime.y1.i(boolValueOf, (Function2) objR05, h0Var3, 0);
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    z15 = z26;
                                    z14 = z25;
                                    m6Var2 = m6Var3;
                                    h0Var2 = h0Var3;
                                    j40Var2 = j40Var4;
                                    jVar2 = jVar3;
                                    v4Var3 = v4Var6;
                                    function29 = function222;
                                    function210 = function225;
                                    function27 = function226;
                                    function28 = function223;
                                    function211 = function224;
                                    j5Var2 = j5Var5;
                                    cVar2 = cVar5;
                                    hVar2 = hVar4;
                                    g0Var2 = g0Var5;
                                } else {
                                    sVar = sVar3;
                                }
                                objR09 = new Function1() { // from class: androidx.compose.material3.hu
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return ju.F(z23, r0Var, xvVar3, (androidx.compose.ui.focus.v0) obj);
                                    }
                                };
                                h0VarA0.h0(objR09);
                                androidx.compose.ui.g0 g0VarA22 = androidx.compose.ui.focus.f.a(g0VarA, (Function1) objR09);
                                zM = h0VarA0.M(strB) | (i40 == 32) | h0VarA0.M(strB2);
                                objR0 = h0VarA0.r0();
                                if (zM) {
                                    objR0 = new Function1() { // from class: androidx.compose.material3.iu
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return ju.s(strB, xvVar3, strB2, (androidx.compose.ui.semantics.k0) obj);
                                        }
                                    };
                                    h0VarA0.h0(objR0);
                                    androidx.compose.ui.g0 g0VarF2 = androidx.compose.ui.semantics.y.f(g0VarA22, false, (Function1) objR0, 1, null);
                                    p.c cVar42 = p.c.f14630b;
                                    boolean z242 = z23;
                                    androidx.compose.ui.graphics.l5 l5Var2 = new androidx.compose.ui.graphics.l5(j40Var3.f(false), null);
                                    androidx.compose.ui.text.input.t.f36758b.getClass();
                                    m5Var = new androidx.compose.foundation.text.m5(0, (Boolean) null, 0, androidx.compose.ui.text.input.t.f36763g, (androidx.compose.ui.text.input.p0) null, (Boolean) null, (a1.e) null, org.objectweb.asm.w.f117665f2, (DefaultConstructorMarker) null);
                                    int i412 = i13 & 14;
                                    int i422 = i13;
                                    z20 = ((i13 & 896) != 256) | (i412 != 4);
                                    objR02 = h0VarA0.r0();
                                    if (z20) {
                                        m5Var2 = m5Var;
                                        objR02 = new androidx.compose.foundation.text.input.f() { // from class: androidx.compose.material3.vt
                                            @Override // androidx.compose.foundation.text.input.f
                                            public final void a(Function0 function0) {
                                                ju.t(function1, qVar, function0);
                                            }
                                        };
                                        h0VarA0.h0(objR02);
                                        androidx.compose.foundation.text.input.f fVar2 = (androidx.compose.foundation.text.input.f) objR02;
                                        n40 n40Var2 = n40.f25086a;
                                        if (function213 != null) {
                                        }
                                        if (function214 != null) {
                                        }
                                        boolean z252 = z19;
                                        j40 j40Var42 = j40Var3;
                                        int i432 = i33;
                                        h0Var3 = h0VarA0;
                                        sVar2 = sVar;
                                        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2252 = function213;
                                        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2262 = function214;
                                        androidx.compose.ui.graphics.j5 j5Var52 = j5Var4;
                                        androidx.compose.foundation.text.input.h hVar42 = hVar3;
                                        int i442 = i422 >> 6;
                                        boolean z262 = z16;
                                        androidx.compose.foundation.text.input.c cVar52 = cVar3;
                                        androidx.compose.foundation.m6 m6Var32 = m6VarF;
                                        androidx.compose.foundation.text.b1.C(qVar, g0VarF2, z252, z262, cVar52, v4VarE0, m5Var2, fVar2, cVar42, null, jVar5, l5Var2, hVar42, n40Var2.p(qVar, z252, cVar42, hVar42, jVar5, null, null, function222, gVar, gVarE2, function223, function224, null, false, j40Var42, n40.o(n40Var2, 0.0f, 0.0f, 0.0f, 0.0f, 15, null), androidx.compose.runtime.internal.a0.e(1500441906, true, new l(j40Var3, z252, j5Var4, d9VarA), h0VarA0, 54), h0Var3, i412 | androidx.media3.exoplayer.i5.R0 | ((i422 >> 9) & org.objectweb.asm.w.Y1) | (i432 & 7168) | (i422 & 29360128), (i432 & 14) | 14155776 | (i432 & org.objectweb.asm.w.Y1) | ((i432 >> 6) & 57344), 12384), m6Var32, h0Var3, 102236160 | i412 | (i442 & 896) | (i442 & 7168) | ((i432 << 6) & 57344), ((i432 >> 3) & 896) | (i432 & 57344), 512);
                                        zT0 = (i40 != 32) | h0Var3.t0(r0Var);
                                        objR03 = h0Var3.r0();
                                        if (zT0) {
                                            xvVar4 = xvVar;
                                            objR03 = new Function0() { // from class: androidx.compose.material3.wt
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    return ju.u(xvVar4, r0Var);
                                                }
                                            };
                                            h0Var3.h0(objR03);
                                            nv.C(jVar5, (Function0) objR03, h0Var3, 0);
                                            zM2 = (i40 != 32) | (i412 != 4) | h0Var3.M(d9VarA) | h0Var3.t0(r0Var);
                                            objR04 = h0Var3.r0();
                                            if (zM2) {
                                                xv xvVar52 = xvVar4;
                                                objR04 = new n(xvVar52, qVar, r0Var, d9VarA, null);
                                                xvVar2 = xvVar52;
                                                qVar2 = qVar;
                                                d9Var = d9VarA;
                                                h0Var3.h0(objR04);
                                                androidx.compose.runtime.y1.h(xvVar2, qVar2, (Function2) objR04, h0Var3, ((i422 >> 3) & 14) | ((i422 << 3) & org.objectweb.asm.w.Y1));
                                                if (nv.W0(xvVar2)) {
                                                    Boolean boolValueOf2 = Boolean.valueOf(nv.W0(xvVar2));
                                                    zP2 = h0Var3.P(z21) | h0Var3.t0(sVar2);
                                                    objR05 = h0Var3.r0();
                                                    if (!zP2) {
                                                        objR05 = new b(z21, sVar2, null);
                                                        h0Var3.h0(objR05);
                                                        androidx.compose.runtime.y1.i(boolValueOf2, (Function2) objR05, h0Var3, 0);
                                                        if (androidx.compose.runtime.j0.G()) {
                                                        }
                                                        z15 = z262;
                                                        z14 = z252;
                                                        m6Var2 = m6Var32;
                                                        h0Var2 = h0Var3;
                                                        j40Var2 = j40Var42;
                                                        jVar2 = jVar3;
                                                        v4Var3 = v4Var6;
                                                        function29 = function222;
                                                        function210 = function2252;
                                                        function27 = function2262;
                                                        function28 = function223;
                                                        function211 = function224;
                                                        j5Var2 = j5Var52;
                                                        cVar2 = cVar52;
                                                        hVar2 = hVar42;
                                                        g0Var2 = g0Var5;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            xvVar3 = xvVar;
                            objR08 = new a(z23, xvVar3, r0Var, sVar3);
                            h0VarA0.h0(objR08);
                            androidx.compose.ui.g0 g0VarA3 = androidx.compose.foundation.layout.u9.A(androidx.compose.ui.input.key.g.b(g0Var3, (Function1) objR08), nv.U0(), f23921e, nv.f25299j, 0.0f, 8, null);
                            androidx.compose.ui.g0 g0Var52 = g0Var3;
                            zP = h0VarA0.P(z23) | h0VarA0.t0(r0Var) | (i40 != 32);
                            Object objR092 = h0VarA0.r0();
                            if (zP) {
                            }
                            objR092 = new Function1() { // from class: androidx.compose.material3.hu
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ju.F(z23, r0Var, xvVar3, (androidx.compose.ui.focus.v0) obj);
                                }
                            };
                            h0VarA0.h0(objR092);
                            androidx.compose.ui.g0 g0VarA222 = androidx.compose.ui.focus.f.a(g0VarA3, (Function1) objR092);
                            zM = h0VarA0.M(strB) | (i40 == 32) | h0VarA0.M(strB2);
                            objR0 = h0VarA0.r0();
                            if (zM) {
                            }
                        } else {
                            xvVar2 = xvVar;
                            h0VarA0.E();
                            g0Var2 = g0Var;
                            function27 = function23;
                            function28 = function24;
                            cVar2 = cVar;
                            m6Var2 = m6Var;
                            j5Var2 = j5Var;
                            j40Var2 = j40Var;
                            jVar2 = jVar;
                            z14 = z12;
                            z15 = z13;
                            v4Var3 = v4Var2;
                            function29 = function26;
                            h0Var2 = h0VarA0;
                            function210 = function22;
                            function211 = function25;
                            hVar2 = hVar;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            final xv xvVar6 = xvVar2;
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.xt
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return ju.v(this.f28955a, qVar, xvVar6, function1, g0Var2, z14, z15, v4Var3, function29, function210, function27, function28, function211, cVar2, hVar2, m6Var2, j5Var2, j40Var2, jVar2, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i28 = i26 | 3072;
                    if ((i11 & 24576) == 0) {
                    }
                    if ((i11 & n.c.f61245m) == 0) {
                    }
                    if ((i11 & 1572864) == 0) {
                    }
                    i29 = i12 & 131072;
                    if (i29 != 0) {
                    }
                    if ((i12 & 262144) != 0) {
                    }
                    if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i28 & 38347923) == 38347922) ? false : true, i13 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                i19 = i18;
                i20 = i12 & 1024;
                if (i20 == 0) {
                }
                i23 = i12 & 2048;
                if (i23 == 0) {
                }
                int i362 = i22;
                i25 = i12 & 4096;
                if (i25 == 0) {
                }
                i27 = i12 & 8192;
                if (i27 != 0) {
                }
                if ((i11 & 24576) == 0) {
                }
                if ((i11 & n.c.f61245m) == 0) {
                }
                if ((i11 & 1572864) == 0) {
                }
                i29 = i12 & 131072;
                if (i29 != 0) {
                }
                if ((i12 & 262144) != 0) {
                }
                if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i28 & 38347923) == 38347922) ? false : true, i13 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            z12 = z10;
            i15 = i12 & 32;
            if (i15 != 0) {
            }
            if ((i10 & 1572864) == 0) {
            }
            i16 = i12 & 128;
            if (i16 != 0) {
            }
            i17 = i12 & 256;
            if (i17 != 0) {
            }
            i18 = i12 & 512;
            if (i18 != 0) {
            }
            i19 = i18;
            i20 = i12 & 1024;
            if (i20 == 0) {
            }
            i23 = i12 & 2048;
            if (i23 == 0) {
            }
            int i3622 = i22;
            i25 = i12 & 4096;
            if (i25 == 0) {
            }
            i27 = i12 & 8192;
            if (i27 != 0) {
            }
            if ((i11 & 24576) == 0) {
            }
            if ((i11 & n.c.f61245m) == 0) {
            }
            if ((i11 & 1572864) == 0) {
            }
            i29 = i12 & 131072;
            if (i29 != 0) {
            }
            if ((i12 & 262144) != 0) {
            }
            if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i28 & 38347923) == 38347922) ? false : true, i13 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        i14 = i12 & 16;
        int i352 = 8192;
        if (i14 == 0) {
        }
        z12 = z10;
        i15 = i12 & 32;
        if (i15 != 0) {
        }
        if ((i10 & 1572864) == 0) {
        }
        i16 = i12 & 128;
        if (i16 != 0) {
        }
        i17 = i12 & 256;
        if (i17 != 0) {
        }
        i18 = i12 & 512;
        if (i18 != 0) {
        }
        i19 = i18;
        i20 = i12 & 1024;
        if (i20 == 0) {
        }
        i23 = i12 & 2048;
        if (i23 == 0) {
        }
        int i36222 = i22;
        i25 = i12 & 4096;
        if (i25 == 0) {
        }
        i27 = i12 & 8192;
        if (i27 != 0) {
        }
        if ((i11 & 24576) == 0) {
        }
        if ((i11 & n.c.f61245m) == 0) {
        }
        if ((i11 & 1572864) == 0) {
        }
        i29 = i12 & 131072;
        if (i29 != 0) {
        }
        if ((i12 & 262144) != 0) {
        }
        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i28 & 38347923) == 38347922) ? false : true, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x077b  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x07a0  */
    /* JADX WARN: Removed duplicated region for block: B:367:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0124  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    @af
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q(@qd.l final androidx.compose.foundation.text.input.q qVar, @qd.l final Function1<? super String, Unit> function1, final boolean z10, @qd.l final Function1<? super Boolean, Unit> function12, @qd.m androidx.compose.ui.g0 g0Var, boolean z11, boolean z12, @qd.m androidx.compose.ui.text.v4 v4Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25, @qd.m androidx.compose.foundation.text.input.c cVar, @qd.m androidx.compose.foundation.text.input.h hVar, @qd.m androidx.compose.foundation.m6 m6Var, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m j40 j40Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        int i13;
        int i14;
        boolean z13;
        int i15;
        boolean z14;
        androidx.compose.ui.text.v4 v4Var2;
        int i16;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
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
        int i29;
        int i30;
        final androidx.compose.ui.g0 g0Var2;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28;
        final androidx.compose.foundation.text.input.h hVar2;
        final androidx.compose.foundation.m6 m6Var2;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final j40 j40Var2;
        final androidx.compose.foundation.interaction.j jVar2;
        final boolean z15;
        final boolean z16;
        final androidx.compose.ui.text.v4 v4Var3;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function29;
        androidx.compose.runtime.h0 h0Var2;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function210;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function211;
        final androidx.compose.foundation.text.input.c cVar2;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var3;
        boolean z17;
        androidx.compose.ui.text.v4 v4Var4;
        androidx.compose.foundation.text.input.c cVar3;
        boolean z18;
        androidx.compose.foundation.m6 m6VarF;
        androidx.compose.ui.graphics.j5 j5Var3;
        int i31;
        j40 j40VarY;
        int i32;
        androidx.compose.foundation.interaction.j jVar3;
        j40 j40Var3;
        int i33;
        boolean z19;
        androidx.compose.ui.text.v4 v4Var5;
        int i34;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function212;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function213;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function214;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function215;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function216;
        androidx.compose.foundation.text.input.h hVar3;
        androidx.compose.ui.graphics.j5 j5Var4;
        androidx.compose.foundation.interaction.j jVar4;
        final androidx.compose.foundation.text.input.q qVar2;
        p.c cVar4;
        androidx.compose.ui.graphics.l5 l5Var;
        androidx.compose.runtime.internal.g gVarE;
        androidx.compose.runtime.internal.g gVar;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1994562483);
        if ((i12 & 1) != 0) {
            i13 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i13 = (h0VarA0.M(qVar) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
        } else if ((i10 & 48) == 0) {
            i13 |= h0VarA0.t0(function1) ? 32 : 16;
        }
        if ((i12 & 4) != 0) {
            i13 |= androidx.media3.exoplayer.i5.R0;
        } else if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i13 |= h0VarA0.P(z10) ? 256 : 128;
        }
        if ((i12 & 8) != 0) {
            i13 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i13 |= h0VarA0.t0(function12) ? 2048 : 1024;
        }
        int i35 = i12 & 16;
        if (i35 != 0) {
            i13 |= 24576;
        } else {
            if ((i10 & 24576) == 0) {
                i13 |= h0VarA0.M(g0Var) ? 16384 : 8192;
            }
            i14 = i12 & 32;
            if (i14 == 0) {
                i13 |= n.c.f61245m;
                z13 = z11;
            } else {
                z13 = z11;
                if ((i10 & n.c.f61245m) == 0) {
                    i13 |= h0VarA0.P(z13) ? 131072 : 65536;
                }
            }
            i15 = i12 & 64;
            if (i15 == 0) {
                i13 |= 1572864;
                z14 = z12;
            } else {
                z14 = z12;
                if ((i10 & 1572864) == 0) {
                    i13 |= h0VarA0.P(z14) ? 1048576 : 524288;
                }
            }
            if ((i10 & 12582912) != 0) {
                if ((i12 & 128) == 0) {
                    v4Var2 = v4Var;
                    int i36 = h0VarA0.M(v4Var2) ? 8388608 : 4194304;
                    i13 |= i36;
                } else {
                    v4Var2 = v4Var;
                }
                i13 |= i36;
            } else {
                v4Var2 = v4Var;
            }
            i16 = i12 & 256;
            if (i16 == 0) {
                i13 |= 100663296;
                function26 = function2;
            } else {
                function26 = function2;
                if ((i10 & 100663296) == 0) {
                    i13 |= h0VarA0.t0(function26) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                }
            }
            i17 = i12 & 512;
            if (i17 == 0) {
                i13 |= 805306368;
            } else {
                if ((i10 & 805306368) == 0) {
                    i18 = i17;
                    i13 |= h0VarA0.t0(function22) ? 536870912 : 268435456;
                }
                i19 = i12 & 1024;
                if (i19 != 0) {
                    i21 = i11 | 6;
                    i20 = i19;
                } else if ((i11 & 6) == 0) {
                    i20 = i19;
                    i21 = i11 | (h0VarA0.t0(function23) ? 4 : 2);
                } else {
                    i20 = i19;
                    i21 = i11;
                }
                i22 = i12 & 2048;
                if (i22 != 0) {
                    i21 |= 48;
                    i23 = i22;
                } else if ((i11 & 48) == 0) {
                    i23 = i22;
                    i21 |= h0VarA0.t0(function24) ? 32 : 16;
                } else {
                    i23 = i22;
                }
                int i37 = i21;
                i24 = i12 & 4096;
                if (i24 != 0) {
                    i25 = i37 | androidx.media3.exoplayer.i5.R0;
                } else if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                    i25 = i37 | (h0VarA0.t0(function25) ? 256 : 128);
                } else {
                    i25 = i37;
                }
                i26 = i12 & 8192;
                if (i26 != 0) {
                    i27 = i25 | 3072;
                } else {
                    int i38 = i25;
                    if ((i11 & 3072) == 0) {
                        i27 = i38 | (h0VarA0.M(cVar) ? 2048 : 1024);
                    } else {
                        i27 = i38;
                    }
                }
                i28 = i12 & 16384;
                if (i28 == 0) {
                    i29 = i27;
                    if ((i11 & 24576) == 0) {
                        i29 |= h0VarA0.M(hVar) ? 16384 : 8192;
                    }
                    if ((i11 & n.c.f61245m) == 0) {
                        i29 |= ((i12 & 32768) == 0 && h0VarA0.M(m6Var)) ? 131072 : 65536;
                    }
                    if ((i11 & 1572864) == 0) {
                        i29 |= ((i12 & 65536) == 0 && h0VarA0.M(j5Var)) ? 1048576 : 524288;
                    }
                    if ((i11 & 12582912) == 0) {
                        i29 |= ((i12 & 131072) == 0 && h0VarA0.M(j40Var)) ? 8388608 : 4194304;
                    }
                    i30 = i12 & 262144;
                    if (i30 == 0) {
                        i29 |= 100663296;
                    } else if ((i11 & 100663296) == 0) {
                        i29 |= h0VarA0.M(jVar) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                    }
                    if ((i12 & 524288) == 0) {
                        i29 |= 805306368;
                    } else if ((i11 & 805306368) == 0) {
                        i29 |= h0VarA0.M(this) ? 536870912 : 268435456;
                    }
                    if (h0VarA0.r((i13 & 306783379) == 306783378 || (i29 & 306783379) != 306783378, i13 & 1)) {
                        h0VarA0.E();
                        g0Var2 = g0Var;
                        function27 = function23;
                        function28 = function24;
                        hVar2 = hVar;
                        m6Var2 = m6Var;
                        j5Var2 = j5Var;
                        j40Var2 = j40Var;
                        jVar2 = jVar;
                        z15 = z13;
                        z16 = z14;
                        v4Var3 = v4Var2;
                        function29 = function26;
                        h0Var2 = h0VarA0;
                        function210 = function22;
                        function211 = function25;
                        cVar2 = cVar;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            g0Var3 = i35 != 0 ? androidx.compose.ui.g0.O : g0Var;
                            boolean z20 = i14 != 0 ? true : z13;
                            z17 = i15 != 0 ? false : z14;
                            if ((i12 & 128) != 0) {
                                i13 &= -29360129;
                                v4Var4 = (androidx.compose.ui.text.v4) h0VarA0.f0(q50.I());
                            } else {
                                v4Var4 = v4Var2;
                            }
                            int i39 = i13;
                            Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function217 = i16 != 0 ? null : function26;
                            Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function218 = i18 != 0 ? null : function22;
                            Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function219 = i20 != 0 ? null : function23;
                            Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function220 = i23 != 0 ? null : function24;
                            Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function221 = i24 != 0 ? null : function25;
                            cVar3 = i26 != 0 ? null : cVar;
                            androidx.compose.foundation.text.input.h hVar4 = i28 != 0 ? null : hVar;
                            if ((i12 & 32768) != 0) {
                                z18 = true;
                                i29 &= -458753;
                                m6VarF = androidx.compose.foundation.b6.f(0, h0VarA0, 0, 1);
                            } else {
                                z18 = true;
                                m6VarF = m6Var;
                            }
                            if ((i12 & 65536) != 0) {
                                androidx.compose.ui.graphics.j5 j5VarS = S(h0VarA0, (i29 >> 27) & 14);
                                i29 &= -3670017;
                                j5Var3 = j5VarS;
                            } else {
                                j5Var3 = j5Var;
                            }
                            int i40 = i29;
                            if ((i12 & 131072) != 0) {
                                i31 = 1994562483;
                                j40VarY = Y(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, h0VarA0, 0, 0, (i40 >> 18) & 7168, androidx.compose.runtime.composer.linkbuffer.g.f30058e);
                                h0VarA0 = h0VarA0;
                                i32 = i40 & (-29360129);
                            } else {
                                i31 = 1994562483;
                                j40VarY = j40Var;
                                i32 = i40;
                            }
                            if (i30 != 0) {
                                j40Var3 = j40VarY;
                                i33 = i32;
                                z19 = z20;
                                v4Var5 = v4Var4;
                                i34 = i39;
                                function212 = function217;
                                function213 = function218;
                                function214 = function219;
                                function215 = function220;
                                function216 = function221;
                                hVar3 = hVar4;
                                j5Var4 = j5Var3;
                                jVar3 = null;
                            } else {
                                jVar3 = jVar;
                                j40Var3 = j40VarY;
                                i33 = i32;
                                z19 = z20;
                                v4Var5 = v4Var4;
                                i34 = i39;
                                function212 = function217;
                                function213 = function218;
                                function214 = function219;
                                function215 = function220;
                                function216 = function221;
                                hVar3 = hVar4;
                                j5Var4 = j5Var3;
                            }
                        } else {
                            h0VarA0.E();
                            if ((i12 & 128) != 0) {
                                i13 &= -29360129;
                            }
                            if ((i12 & 32768) != 0) {
                                i29 &= -458753;
                            }
                            if ((i12 & 65536) != 0) {
                                i29 &= -3670017;
                            }
                            if ((i12 & 131072) != 0) {
                                i29 &= -29360129;
                            }
                            g0Var3 = g0Var;
                            function213 = function22;
                            function214 = function23;
                            function215 = function24;
                            function216 = function25;
                            cVar3 = cVar;
                            hVar3 = hVar;
                            m6VarF = m6Var;
                            j5Var4 = j5Var;
                            j40Var3 = j40Var;
                            jVar3 = jVar;
                            z19 = z13;
                            i34 = i13;
                            z17 = z14;
                            v4Var5 = v4Var2;
                            function212 = function26;
                            i33 = i29;
                            i31 = 1994562483;
                        }
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(i31, i34, i33, "androidx.compose.material3.SearchBarDefaults.InputField (SearchBar.kt:1520)");
                        }
                        if (jVar3 == null) {
                            h0VarA0.N(-860559352);
                            Object objR0 = h0VarA0.r0();
                            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR0 = androidx.compose.foundation.interaction.i.a();
                                h0VarA0.h0(objR0);
                            }
                            jVar4 = (androidx.compose.foundation.interaction.j) objR0;
                            h0VarA0.J();
                        } else {
                            h0VarA0.N(1219165359);
                            h0VarA0.J();
                            jVar4 = jVar3;
                        }
                        boolean zBooleanValue = ((Boolean) androidx.compose.foundation.interaction.d.a(jVar4, h0VarA0, 0).getValue()).booleanValue();
                        Object objR02 = h0VarA0.r0();
                        h0.a aVar = androidx.compose.runtime.h0.f30440a;
                        androidx.compose.foundation.interaction.j jVar5 = jVar4;
                        if (objR02 == aVar.a()) {
                            objR02 = new androidx.compose.ui.focus.k0();
                            h0VarA0.h0(objR02);
                        }
                        androidx.compose.ui.focus.k0 k0Var = (androidx.compose.ui.focus.k0) objR02;
                        androidx.compose.ui.focus.s sVar = (androidx.compose.ui.focus.s) h0VarA0.f0(androidx.compose.ui.platform.o1.n());
                        androidx.compose.foundation.text.input.h hVar5 = hVar3;
                        final String strB = androidx.compose.material3.internal.m3.b(qs.b.Q, h0VarA0, 0);
                        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function222 = function212;
                        final String strB2 = androidx.compose.material3.internal.m3.b(qs.b.T, h0VarA0, 0);
                        long jT = v4Var5.t();
                        if (jT == 16) {
                            jT = j40Var3.f0(z19, false, zBooleanValue);
                        }
                        androidx.compose.ui.text.v4 v4VarE0 = v4Var5.e0(new androidx.compose.ui.text.v4(jT, 0L, (androidx.compose.ui.text.font.v0) null, (androidx.compose.ui.text.font.q0) null, (androidx.compose.ui.text.font.r0) null, (androidx.compose.ui.text.font.y) null, (String) null, 0L, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, 0L, (androidx.compose.ui.text.style.n) null, (androidx.compose.ui.graphics.h5) null, (androidx.compose.ui.graphics.drawscope.i) null, 0, 0, 0L, (androidx.compose.ui.text.style.w) null, (androidx.compose.ui.text.b1) null, (androidx.compose.ui.text.style.j) null, 0, 0, (androidx.compose.ui.text.style.y) null, 16777214, (DefaultConstructorMarker) null));
                        androidx.compose.ui.g0 g0VarA = androidx.compose.ui.focus.o0.a(androidx.compose.foundation.layout.u9.A(g0Var3, nv.U0(), f23921e, nv.f25299j, 0.0f, 8, null), k0Var);
                        androidx.compose.ui.text.v4 v4Var6 = v4Var5;
                        boolean z21 = (i34 & 7168) == 2048;
                        Object objR03 = h0VarA0.r0();
                        if (z21 || objR03 == aVar.a()) {
                            objR03 = new Function1() { // from class: androidx.compose.material3.du
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ju.w(function12, (androidx.compose.ui.focus.v0) obj);
                                }
                            };
                            h0VarA0.h0(objR03);
                        }
                        androidx.compose.ui.g0 g0VarA2 = androidx.compose.ui.focus.f.a(g0VarA, (Function1) objR03);
                        int i41 = i34;
                        boolean zM = ((i34 & 896) == 256) | h0VarA0.M(strB) | h0VarA0.M(strB2);
                        Object objR04 = h0VarA0.r0();
                        if (zM || objR04 == aVar.a()) {
                            objR04 = new Function1() { // from class: androidx.compose.material3.eu
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ju.x(strB, z10, strB2, (androidx.compose.ui.semantics.k0) obj);
                                }
                            };
                            h0VarA0.h0(objR04);
                        }
                        androidx.compose.ui.g0 g0VarF = androidx.compose.ui.semantics.y.f(g0VarA2, false, (Function1) objR04, 1, null);
                        p.c cVar5 = p.c.f14630b;
                        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function223 = function215;
                        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function224 = function216;
                        androidx.compose.ui.graphics.l5 l5Var2 = new androidx.compose.ui.graphics.l5(j40Var3.f(false), null);
                        androidx.compose.ui.text.input.t.f36758b.getClass();
                        androidx.compose.foundation.text.m5 m5Var = new androidx.compose.foundation.text.m5(0, (Boolean) null, 0, androidx.compose.ui.text.input.t.f36763g, (androidx.compose.ui.text.input.p0) null, (Boolean) null, (a1.e) null, org.objectweb.asm.w.f117665f2, (DefaultConstructorMarker) null);
                        int i42 = i41 & 14;
                        boolean z22 = ((i41 & org.objectweb.asm.w.Y1) == 32) | (i42 == 4);
                        Object objR05 = h0VarA0.r0();
                        if (z22 || objR05 == aVar.a()) {
                            qVar2 = qVar;
                            cVar4 = cVar5;
                            objR05 = new androidx.compose.foundation.text.input.f() { // from class: androidx.compose.material3.fu
                                @Override // androidx.compose.foundation.text.input.f
                                public final void a(Function0 function0) {
                                    ju.y(function1, qVar2, function0);
                                }
                            };
                            h0VarA0.h0(objR05);
                        } else {
                            qVar2 = qVar;
                            cVar4 = cVar5;
                        }
                        androidx.compose.foundation.text.input.f fVar = (androidx.compose.foundation.text.input.f) objR05;
                        n40 n40Var = n40.f25086a;
                        if (function213 == null) {
                            h0VarA0.N(-858226169);
                            h0VarA0.J();
                            l5Var = l5Var2;
                            gVarE = null;
                        } else {
                            h0VarA0.N(-858226168);
                            l5Var = l5Var2;
                            gVarE = androidx.compose.runtime.internal.a0.e(314348414, true, new c(function213), h0VarA0, 54);
                            h0VarA0.J();
                        }
                        if (function214 == null) {
                            h0VarA0.N(-858017756);
                            h0VarA0.J();
                            gVar = null;
                        } else {
                            h0VarA0.N(-858017755);
                            androidx.compose.runtime.internal.g gVarE2 = androidx.compose.runtime.internal.a0.e(581893311, true, new d(function214), h0VarA0, 54);
                            h0VarA0.J();
                            gVar = gVarE2;
                        }
                        j40 j40Var4 = j40Var3;
                        int i43 = i33 >> 3;
                        androidx.compose.runtime.h0 h0Var3 = h0VarA0;
                        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function225 = function213;
                        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function226 = function214;
                        androidx.compose.ui.graphics.j5 j5Var5 = j5Var4;
                        p.c cVar6 = cVar4;
                        boolean z23 = z19;
                        int i44 = i33;
                        androidx.compose.foundation.text.input.o oVarP = n40Var.p(qVar2, z23, cVar6, hVar5, jVar5, null, null, function222, gVarE, gVar, function223, function224, null, false, j40Var4, n40.o(n40Var, 0.0f, 0.0f, 0.0f, 0.0f, 15, null), androidx.compose.runtime.internal.a0.e(-1551441816, true, new e(j40Var3, z19, zBooleanValue, j5Var4), h0VarA0, 54), h0Var3, i42 | androidx.media3.exoplayer.i5.R0 | ((i41 >> 12) & org.objectweb.asm.w.Y1) | (i43 & 7168) | ((i41 >> 3) & 29360128), (i43 & 14) | 14155776 | (i43 & org.objectweb.asm.w.Y1) | ((i33 >> 9) & 57344), 12384);
                        j40Var2 = j40Var4;
                        int i45 = i41 >> 9;
                        boolean z24 = z17;
                        androidx.compose.foundation.text.input.c cVar7 = cVar3;
                        androidx.compose.foundation.m6 m6Var3 = m6VarF;
                        androidx.compose.foundation.text.b1.C(qVar, g0VarF, z23, z24, cVar7, v4VarE0, m5Var, fVar, cVar6, null, jVar5, l5Var, hVar5, oVarP, m6Var3, h0Var3, i42 | 102236160 | (i45 & 896) | (i45 & 7168) | ((i44 << 3) & 57344), ((i44 >> 6) & 896) | (i43 & 57344), 512);
                        boolean z25 = !z10 && zBooleanValue;
                        Boolean boolValueOf = Boolean.valueOf(z10);
                        boolean zP = h0Var3.P(z25) | h0Var3.t0(sVar);
                        Object objR06 = h0Var3.r0();
                        if (zP || objR06 == aVar.a()) {
                            objR06 = new f(z25, sVar, null);
                            h0Var3.h0(objR06);
                        }
                        androidx.compose.runtime.y1.i(boolValueOf, (Function2) objR06, h0Var3, (i41 >> 6) & 14);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        z15 = z23;
                        z16 = z24;
                        hVar2 = hVar5;
                        m6Var2 = m6Var3;
                        h0Var2 = h0Var3;
                        jVar2 = jVar3;
                        g0Var2 = g0Var3;
                        v4Var3 = v4Var6;
                        function29 = function222;
                        function210 = function225;
                        function27 = function226;
                        function28 = function223;
                        function211 = function224;
                        j5Var2 = j5Var5;
                        cVar2 = cVar7;
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.gu
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ju.z(this.f22316a, qVar, function1, z10, function12, g0Var2, z15, z16, v4Var3, function29, function210, function27, function28, function211, cVar2, hVar2, m6Var2, j5Var2, j40Var2, jVar2, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i29 = i27 | 24576;
                if ((i11 & n.c.f61245m) == 0) {
                }
                if ((i11 & 1572864) == 0) {
                }
                if ((i11 & 12582912) == 0) {
                }
                i30 = i12 & 262144;
                if (i30 == 0) {
                }
                if ((i12 & 524288) == 0) {
                }
                if (h0VarA0.r((i13 & 306783379) == 306783378 || (i29 & 306783379) != 306783378, i13 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            i18 = i17;
            i19 = i12 & 1024;
            if (i19 != 0) {
            }
            i22 = i12 & 2048;
            if (i22 != 0) {
            }
            int i372 = i21;
            i24 = i12 & 4096;
            if (i24 != 0) {
            }
            i26 = i12 & 8192;
            if (i26 != 0) {
            }
            i28 = i12 & 16384;
            if (i28 == 0) {
            }
            if ((i11 & n.c.f61245m) == 0) {
            }
            if ((i11 & 1572864) == 0) {
            }
            if ((i11 & 12582912) == 0) {
            }
            i30 = i12 & 262144;
            if (i30 == 0) {
            }
            if ((i12 & 524288) == 0) {
            }
            if (h0VarA0.r((i13 & 306783379) == 306783378 || (i29 & 306783379) != 306783378, i13 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        i14 = i12 & 32;
        if (i14 == 0) {
        }
        i15 = i12 & 64;
        if (i15 == 0) {
        }
        if ((i10 & 12582912) != 0) {
        }
        i16 = i12 & 256;
        if (i16 == 0) {
        }
        i17 = i12 & 512;
        if (i17 == 0) {
        }
        i18 = i17;
        i19 = i12 & 1024;
        if (i19 != 0) {
        }
        i22 = i12 & 2048;
        if (i22 != 0) {
        }
        int i3722 = i21;
        i24 = i12 & 4096;
        if (i24 != 0) {
        }
        i26 = i12 & 8192;
        if (i26 != 0) {
        }
        i28 = i12 & 16384;
        if (i28 == 0) {
        }
        if ((i11 & n.c.f61245m) == 0) {
        }
        if ((i11 & 1572864) == 0) {
        }
        if ((i11 & 12582912) == 0) {
        }
        i30 = i12 & 262144;
        if (i30 == 0) {
        }
        if ((i12 & 524288) == 0) {
        }
        if (h0VarA0.r((i13 & 306783379) == 306783378 || (i29 & 306783379) != 306783378, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x04c1  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:245:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0119  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    @af
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(@qd.l final String str, @qd.l final Function1<? super String, Unit> function1, @qd.l final Function1<? super String, Unit> function12, final boolean z10, @qd.l final Function1<? super Boolean, Unit> function13, @qd.m androidx.compose.ui.g0 g0Var, boolean z11, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m j40 j40Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        int i13;
        int i14;
        androidx.compose.ui.g0 g0Var2;
        int i15;
        int i16;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        androidx.compose.runtime.h0 h0Var2;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
        final j40 j40Var2;
        final androidx.compose.foundation.interaction.j jVar2;
        final androidx.compose.ui.g0 g0Var3;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27;
        final boolean z12;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.runtime.h0 h0Var3;
        j40 j40VarY;
        j40 j40Var3;
        boolean z13;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28;
        androidx.compose.foundation.interaction.j jVar3;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function29;
        androidx.compose.foundation.interaction.j jVar4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(748018311);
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
                i13 |= h0VarA0.t0(function1) ? 32 : 16;
            }
            if ((i12 & 4) == 0) {
                i13 |= androidx.media3.exoplayer.i5.R0;
            } else if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                i13 |= h0VarA0.t0(function12) ? 256 : 128;
            }
            if ((i12 & 8) == 0) {
                i13 |= 3072;
            } else if ((i10 & 3072) == 0) {
                i13 |= h0VarA0.P(z10) ? 2048 : 1024;
            }
            if ((i12 & 16) == 0) {
                i13 |= 24576;
            } else if ((i10 & 24576) == 0) {
                i13 |= h0VarA0.t0(function13) ? 16384 : 8192;
            }
            i14 = i12 & 32;
            if (i14 == 0) {
                i13 |= n.c.f61245m;
                g0Var2 = g0Var;
            } else {
                g0Var2 = g0Var;
                if ((i10 & n.c.f61245m) == 0) {
                    i13 |= h0VarA0.M(g0Var2) ? 131072 : 65536;
                }
            }
            i15 = i12 & 64;
            if (i15 == 0) {
                i13 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                i13 |= h0VarA0.P(z11) ? 1048576 : 524288;
            }
            i16 = i12 & 128;
            if (i16 == 0) {
                i13 |= 12582912;
                function24 = function2;
            } else {
                function24 = function2;
                if ((i10 & 12582912) == 0) {
                    i13 |= h0VarA0.t0(function24) ? 8388608 : 4194304;
                }
            }
            i17 = i12 & 256;
            if (i17 == 0) {
                i13 |= 100663296;
            } else {
                if ((i10 & 100663296) == 0) {
                    i18 = i17;
                    i13 |= h0VarA0.t0(function22) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                }
                i19 = i12 & 512;
                if (i19 != 0) {
                    i13 |= 805306368;
                } else {
                    if ((i10 & 805306368) == 0) {
                        i20 = i19;
                        i13 |= h0VarA0.t0(function23) ? 536870912 : 268435456;
                    }
                    if ((i11 & 6) != 0) {
                        i21 = i11 | (((i12 & 1024) == 0 && h0VarA0.M(j40Var)) ? 4 : 2);
                    } else {
                        i21 = i11;
                    }
                    i22 = i12 & 2048;
                    if (i22 == 0) {
                        i21 |= 48;
                        i23 = i22;
                    } else {
                        i23 = i22;
                        if ((i11 & 48) == 0) {
                            i21 |= h0VarA0.M(jVar) ? 32 : 16;
                        }
                    }
                    i24 = i21;
                    if ((i12 & 4096) != 0) {
                        if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                            i24 |= h0VarA0.M(this) ? 256 : 128;
                        }
                        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i24 & org.objectweb.asm.w.H2) == 146) ? false : true, i13 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                g0Var4 = i14 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                boolean z14 = i15 != 0 ? true : z11;
                                if (i16 != 0) {
                                    function24 = null;
                                }
                                Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function210 = i18 != 0 ? null : function22;
                                Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function211 = i20 != 0 ? null : function23;
                                if ((i12 & 1024) != 0) {
                                    j40VarY = Y(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, h0VarA0, 0, 0, (i24 << 3) & 7168, androidx.compose.runtime.composer.linkbuffer.g.f30058e);
                                    h0Var3 = h0VarA0;
                                    i24 &= -15;
                                } else {
                                    h0Var3 = h0VarA0;
                                    j40VarY = j40Var;
                                }
                                Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function212 = function210;
                                j40Var3 = j40VarY;
                                z13 = z14;
                                function28 = function212;
                                if (i23 != 0) {
                                    function29 = function211;
                                    jVar3 = null;
                                } else {
                                    jVar3 = jVar;
                                    function29 = function211;
                                }
                            } else {
                                h0VarA0.E();
                                if ((i12 & 1024) != 0) {
                                    i24 &= -15;
                                }
                                function29 = function23;
                                j40Var3 = j40Var;
                                jVar3 = jVar;
                                h0Var3 = h0VarA0;
                                g0Var4 = g0Var2;
                                z13 = z11;
                                function28 = function22;
                            }
                            h0Var3.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(748018311, i13, i24, "androidx.compose.material3.SearchBarDefaults.InputField (SearchBar.kt:1655)");
                            }
                            if (jVar3 == null) {
                                h0Var3.N(1923851092);
                                Object objR0 = h0Var3.r0();
                                if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                    objR0 = androidx.compose.foundation.interaction.i.a();
                                    h0Var3.h0(objR0);
                                }
                                h0Var3.J();
                                jVar4 = (androidx.compose.foundation.interaction.j) objR0;
                            } else {
                                h0Var3.N(1586079715);
                                h0Var3.J();
                                jVar4 = jVar3;
                            }
                            boolean zBooleanValue = ((Boolean) androidx.compose.foundation.interaction.d.a(jVar4, h0Var3, 0).getValue()).booleanValue();
                            Object objR02 = h0Var3.r0();
                            h0.a aVar = androidx.compose.runtime.h0.f30440a;
                            androidx.compose.ui.g0 g0Var5 = g0Var4;
                            if (objR02 == aVar.a()) {
                                objR02 = new androidx.compose.ui.focus.k0();
                                h0Var3.h0(objR02);
                            }
                            androidx.compose.ui.focus.k0 k0Var = (androidx.compose.ui.focus.k0) objR02;
                            androidx.compose.ui.focus.s sVar = (androidx.compose.ui.focus.s) h0Var3.f0(androidx.compose.ui.platform.o1.n());
                            Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function213 = function28;
                            final String strB = androidx.compose.material3.internal.m3.b(qs.b.Q, h0Var3, 0);
                            Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function214 = function29;
                            final String strB2 = androidx.compose.material3.internal.m3.b(qs.b.T, h0Var3, 0);
                            long jT = ((androidx.compose.ui.text.v4) h0Var3.f0(q50.I())).t();
                            if (jT == 16) {
                                jT = j40Var3.f0(z13, false, zBooleanValue);
                            }
                            long j10 = jT;
                            androidx.compose.ui.g0 g0VarA = androidx.compose.ui.focus.o0.a(androidx.compose.foundation.layout.u9.A(g0Var5, nv.U0(), f23921e, nv.f25299j, 0.0f, 8, null), k0Var);
                            boolean z15 = (57344 & i13) == 16384;
                            Object objR03 = h0Var3.r0();
                            if (z15 || objR03 == aVar.a()) {
                                objR03 = new Function1() { // from class: androidx.compose.material3.ut
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return ju.A(function13, (androidx.compose.ui.focus.v0) obj);
                                    }
                                };
                                h0Var3.h0(objR03);
                            }
                            androidx.compose.ui.g0 g0VarA2 = androidx.compose.ui.focus.f.a(g0VarA, (Function1) objR03);
                            boolean z16 = z13;
                            boolean zM = ((i13 & 7168) == 2048) | h0Var3.M(strB) | h0Var3.M(strB2);
                            Object objR04 = h0Var3.r0();
                            if (zM || objR04 == aVar.a()) {
                                objR04 = new Function1() { // from class: androidx.compose.material3.au
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return ju.B(strB, z10, strB2, (androidx.compose.ui.semantics.k0) obj);
                                    }
                                };
                                h0Var3.h0(objR04);
                            }
                            androidx.compose.ui.g0 g0VarF = androidx.compose.ui.semantics.y.f(g0VarA2, false, (Function1) objR04, 1, null);
                            androidx.compose.ui.text.v4 v4VarE0 = ((androidx.compose.ui.text.v4) h0Var3.f0(q50.I())).e0(new androidx.compose.ui.text.v4(j10, 0L, (androidx.compose.ui.text.font.v0) null, (androidx.compose.ui.text.font.q0) null, (androidx.compose.ui.text.font.r0) null, (androidx.compose.ui.text.font.y) null, (String) null, 0L, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, 0L, (androidx.compose.ui.text.style.n) null, (androidx.compose.ui.graphics.h5) null, (androidx.compose.ui.graphics.drawscope.i) null, 0, 0, 0L, (androidx.compose.ui.text.style.w) null, (androidx.compose.ui.text.b1) null, (androidx.compose.ui.text.style.j) null, 0, 0, (androidx.compose.ui.text.style.y) null, 16777214, (DefaultConstructorMarker) null));
                            androidx.compose.ui.graphics.l5 l5Var = new androidx.compose.ui.graphics.l5(j40Var3.f(false), null);
                            androidx.compose.ui.text.input.t.f36758b.getClass();
                            androidx.compose.foundation.text.m5 m5Var = new androidx.compose.foundation.text.m5(0, (Boolean) null, 0, androidx.compose.ui.text.input.t.f36763g, (androidx.compose.ui.text.input.p0) null, (Boolean) null, (a1.e) null, org.objectweb.asm.w.f117665f2, (DefaultConstructorMarker) null);
                            int i25 = i13 & 14;
                            boolean z17 = ((i13 & 896) == 256) | (i25 == 4);
                            Object objR05 = h0Var3.r0();
                            if (z17 || objR05 == aVar.a()) {
                                objR05 = new Function1() { // from class: androidx.compose.material3.bu
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return ju.d(function12, str, (androidx.compose.foundation.text.j5) obj);
                                    }
                                };
                                h0Var3.h0(objR05);
                            }
                            androidx.compose.foundation.text.k5 k5Var = new androidx.compose.foundation.text.k5(null, null, null, null, (Function1) objR05, null, 47, null);
                            androidx.compose.foundation.interaction.j jVar5 = jVar4;
                            int i26 = i13;
                            Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function215 = function24;
                            h hVar = new h(str, z16, jVar5, function215, function213, function214, j40Var3, zBooleanValue);
                            j40 j40Var4 = j40Var3;
                            int i27 = i26 >> 9;
                            androidx.compose.runtime.h0 h0Var4 = h0Var3;
                            androidx.compose.foundation.text.b1.G(str, function1, g0VarF, z16, false, v4VarE0, m5Var, k5Var, true, 0, 0, null, null, jVar5, l5Var, androidx.compose.runtime.internal.a0.e(-813926844, true, hVar, h0Var3, 54), h0Var4, i25 | 102236160 | (i26 & org.objectweb.asm.w.Y1) | (i27 & 7168), n.c.f61245m, 7696);
                            h0Var2 = h0Var4;
                            boolean z18 = !z10 && zBooleanValue;
                            Boolean boolValueOf = Boolean.valueOf(z10);
                            boolean zP = h0Var2.P(z18) | h0Var2.t0(sVar);
                            Object objR06 = h0Var2.r0();
                            if (zP || objR06 == aVar.a()) {
                                objR06 = new i(z18, sVar, null);
                                h0Var2.h0(objR06);
                            }
                            androidx.compose.runtime.y1.i(boolValueOf, (Function2) objR06, h0Var2, i27 & 14);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            z12 = z16;
                            jVar2 = jVar3;
                            g0Var3 = g0Var5;
                            j40Var2 = j40Var4;
                            function27 = function215;
                            function25 = function213;
                            function26 = function214;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            function25 = function22;
                            function26 = function23;
                            j40Var2 = j40Var;
                            jVar2 = jVar;
                            g0Var3 = g0Var2;
                            function27 = function24;
                            z12 = z11;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.cu
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return ju.D(this.f21229a, str, function1, function12, z10, function13, g0Var3, z12, function27, function25, function26, j40Var2, jVar2, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i24 |= androidx.media3.exoplayer.i5.R0;
                    if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i24 & org.objectweb.asm.w.H2) == 146) ? false : true, i13 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                i20 = i19;
                if ((i11 & 6) != 0) {
                }
                i22 = i12 & 2048;
                if (i22 == 0) {
                }
                i24 = i21;
                if ((i12 & 4096) != 0) {
                }
                if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i24 & org.objectweb.asm.w.H2) == 146) ? false : true, i13 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            i18 = i17;
            i19 = i12 & 512;
            if (i19 != 0) {
            }
            i20 = i19;
            if ((i11 & 6) != 0) {
            }
            i22 = i12 & 2048;
            if (i22 == 0) {
            }
            i24 = i21;
            if ((i12 & 4096) != 0) {
            }
            if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i24 & org.objectweb.asm.w.H2) == 146) ? false : true, i13 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        if ((i12 & 4) == 0) {
        }
        if ((i12 & 8) == 0) {
        }
        if ((i12 & 16) == 0) {
        }
        i14 = i12 & 32;
        if (i14 == 0) {
        }
        i15 = i12 & 64;
        if (i15 == 0) {
        }
        i16 = i12 & 128;
        if (i16 == 0) {
        }
        i17 = i12 & 256;
        if (i17 == 0) {
        }
        i18 = i17;
        i19 = i12 & 512;
        if (i19 != 0) {
        }
        i20 = i19;
        if ((i11 & 6) != 0) {
        }
        i22 = i12 & 2048;
        if (i22 == 0) {
        }
        i24 = i21;
        if ((i12 & 4096) != 0) {
        }
        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i24 & org.objectweb.asm.w.H2) == 146) ? false : true, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }
}