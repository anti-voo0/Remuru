package androidx.compose.material;

import android.view.KeyEvent;
import androidx.compose.foundation.gestures.GestureCancellationException;
import androidx.compose.foundation.interaction.a;
import androidx.compose.foundation.interaction.l;
import androidx.compose.material.oj;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.e;
import androidx.compose.ui.g0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.node.g;
import androidx.constraintlayout.core.motion.utils.v;
import androidx.profileinstaller.n;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;

/* JADX INFO: compiled from: Slider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0081\u0001\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\t2\b\b\u0003\u0010\f\u001a\u00020\u000b2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001aq\u0010\u0019\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00072\u0018\u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00020\u00162\u0014\u0010\u0018\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r0\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0081\u0001\u0010\u001b\u001a\u00020\u00032\f\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\u00000\t2\u0018\u0010\u0004\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\t\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\t2\b\b\u0003\u0010\f\u001a\u00020\u000b2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r2\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001aM\u0010!\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00002\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00000\u001e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b!\u0010\"\u001am\u0010)\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u00002\u0006\u0010$\u001a\u00020\u00002\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00000\u001e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u00002\u0006\u0010%\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u0005H\u0003¢\u0006\u0004\b)\u0010*\u001aC\u0010/\u001a\u00020\u0003*\u00020+2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010-\u001a\u00020,2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010.\u001a\u00020,H\u0003¢\u0006\u0004\b/\u00100\u001aU\u00103\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u00002\u0006\u0010$\u001a\u00020\u00002\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00000\u001e2\u0006\u00101\u001a\u00020\u00002\u0006\u00102\u001a\u00020\u0000H\u0003¢\u0006\u0004\b3\u00104\u001a5\u00108\u001a\u00020\u00002\u0006\u00105\u001a\u00020\u00002\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00000\u001e2\u0006\u00106\u001a\u00020\u00002\u0006\u00107\u001a\u00020\u0000H\u0002¢\u0006\u0004\b8\u00109\u001a2\u0010A\u001a\u0010\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020\u0000\u0018\u00010?*\u00020:2\u0006\u0010<\u001a\u00020;2\u0006\u0010>\u001a\u00020=H\u0082@¢\u0006\u0004\bA\u0010B\u001a\u001d\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00000\u001e2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\bC\u0010D\u001a7\u0010J\u001a\u00020\u00002\u0006\u0010E\u001a\u00020\u00002\u0006\u0010F\u001a\u00020\u00002\u0006\u0010G\u001a\u00020\u00002\u0006\u0010H\u001a\u00020\u00002\u0006\u0010I\u001a\u00020\u0000H\u0002¢\u0006\u0004\bJ\u0010K\u001aC\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00000\t2\u0006\u0010E\u001a\u00020\u00002\u0006\u0010F\u001a\u00020\u00002\f\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00000\t2\u0006\u0010H\u001a\u00020\u00002\u0006\u0010I\u001a\u00020\u0000H\u0002¢\u0006\u0004\bM\u0010N\u001a'\u0010R\u001a\u00020\u00002\u0006\u0010O\u001a\u00020\u00002\u0006\u0010P\u001a\u00020\u00002\u0006\u0010Q\u001a\u00020\u0000H\u0002¢\u0006\u0004\bR\u0010S\u001aU\u0010L\u001a\u00020\u00032\u0012\u0010T\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u00022\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\t2\f\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00000\t2\f\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00000V2\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\bL\u0010X\u001ac\u0010Y\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00022\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\bY\u0010Z\u001aq\u0010`\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\\\u001a\u00020[2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u00107\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00072\f\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00000\u00162\u0018\u0010^\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00020\u00162\f\u0010_\u001a\b\u0012\u0004\u0012\u00020\u00000V2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b`\u0010a\u001a0\u0010d\u001a\u00020\u00032\u0006\u0010\\\u001a\u00020[2\u0006\u00105\u001a\u00020\u00002\u0006\u0010b\u001a\u00020\u00002\u0006\u0010c\u001a\u00020\u0000H\u0082@¢\u0006\u0004\bd\u0010e\u001a\u009f\u0001\u0010j\u001a\u00020\u0005*\u00020\u00052\u0006\u0010%\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u000f2\f\u0010f\u001a\b\u0012\u0004\u0012\u00020\u00000\u00162\f\u0010g\u001a\b\u0012\u0004\u0012\u00020\u00000\u00162\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u00107\u001a\u00020\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\t2\u0018\u0010^\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u00020\u00162\u001e\u0010i\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030h0\u0016H\u0002¢\u0006\u0004\bj\u0010k\"\u001a\u0010o\u001a\u00020,8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bO\u0010l\u001a\u0004\bm\u0010n\"\u0014\u0010p\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010l\"\u0014\u0010r\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010l\"\u0014\u0010t\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010l\"\u001a\u0010w\u001a\u00020,8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bu\u0010l\u001a\u0004\bv\u0010n\"\u0014\u0010y\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010l\"\u0014\u0010{\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010l\"\u0014\u0010~\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b|\u0010}\"\u001d\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020\u00000\u007f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001¨\u0006\u0083\u0001"}, d2 = {"", "value", "Lkotlin/Function1;", "", "onValueChange", "Landroidx/compose/ui/g0;", "modifier", "", "enabled", "Lkotlin/ranges/ClosedFloatingPointRange;", "valueRange", "", "steps", "Lkotlin/Function0;", "onValueChangeFinished", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "Landroidx/compose/material/oi;", "colors", "N", "(FLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLkotlin/ranges/ClosedFloatingPointRange;ILkotlin/jvm/functions/Function0;Landroidx/compose/foundation/interaction/j;Landroidx/compose/material/oi;Landroidx/compose/runtime/h0;II)V", "isRtl", "Landroidx/compose/runtime/d9;", "onValueChangeState", "onValueChangeFinishedState", "q0", "(Landroidx/compose/ui/g0;ZILkotlin/ranges/ClosedFloatingPointRange;FZLandroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;)Landroidx/compose/ui/g0;", "A", "(Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLkotlin/ranges/ClosedFloatingPointRange;ILkotlin/jvm/functions/Function0;Landroidx/compose/material/oi;Landroidx/compose/runtime/h0;II)V", "positionFraction", "", "tickFractions", "width", "U", "(ZFLjava/util/List;Landroidx/compose/material/oi;FLandroidx/compose/foundation/interaction/j;Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)V", "positionFractionStart", "positionFractionEnd", "startInteractionSource", "endInteractionSource", "startThumbSemantics", "endThumbSemantics", "J", "(ZFFLjava/util/List;Landroidx/compose/material/oi;FLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/g0;Landroidx/compose/ui/g0;Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/foundation/layout/h0;", "Landroidx/compose/ui/unit/i;", "offset", "thumbSize", "W", "(Landroidx/compose/foundation/layout/h0;Landroidx/compose/ui/g0;FLandroidx/compose/foundation/interaction/j;Landroidx/compose/material/oi;ZFLandroidx/compose/runtime/h0;I)V", "thumbPx", "trackStrokeWidth", "Y", "(Landroidx/compose/ui/g0;Landroidx/compose/material/oi;ZFFLjava/util/List;FFLandroidx/compose/runtime/h0;I)V", "current", "minPx", "maxPx", "x0", "(FLjava/util/List;FF)F", "Landroidx/compose/ui/input/pointer/c;", "Landroidx/compose/ui/input/pointer/e0;", "id", "Landroidx/compose/ui/input/pointer/t0;", "type", "Lkotlin/Pair;", "Landroidx/compose/ui/input/pointer/f0;", "i0", "(Landroidx/compose/ui/input/pointer/c;JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "y0", "(I)Ljava/util/List;", "a1", "b1", "x1", "a2", "b2", "o0", "(FFFFF)F", "x", "p0", "(FFLkotlin/ranges/ClosedFloatingPointRange;FF)Lkotlin/ranges/ClosedFloatingPointRange;", "a", "b", "pos", "k0", "(FFF)F", "scaleToOffset", "trackRange", "Landroidx/compose/runtime/e5;", "valueState", "(Lkotlin/jvm/functions/Function1;Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/ranges/ClosedFloatingPointRange;Landroidx/compose/runtime/e5;FLandroidx/compose/runtime/h0;I)V", "r0", "(Landroidx/compose/ui/g0;FZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/ranges/ClosedFloatingPointRange;I)Landroidx/compose/ui/g0;", "Landroidx/compose/foundation/gestures/x2;", "draggableState", "rawOffset", "gestureEndAction", "pressOffset", "v0", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/x2;Landroidx/compose/foundation/interaction/j;FZLandroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/e5;Z)Landroidx/compose/ui/g0;", "target", "velocity", "h0", "(Landroidx/compose/foundation/gestures/x2;FFFLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "rawOffsetStart", "rawOffsetEnd", "Lkotlin/Function2;", "onDrag", "n0", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;ZZFLkotlin/ranges/ClosedFloatingPointRange;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;)Landroidx/compose/ui/g0;", "F", "l0", "()F", "ThumbRadius", "ThumbRippleRadius", "c", "ThumbDefaultElevation", "d", "ThumbPressedElevation", "e", "m0", "TrackHeight", "f", "SliderHeight", "g", "SliderMinWidth", "h", "Landroidx/compose/ui/g0;", "DefaultSliderConstraints", "Landroidx/compose/animation/core/a4;", "i", "Landroidx/compose/animation/core/a4;", "SliderToTickAnimation", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSlider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Slider.kt\nandroidx/compose/material/SliderKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 11 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 12 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 13 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n+ 14 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 15 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 16 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 17 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 18 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 19 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 20 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 21 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 22 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 23 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,1288:1\n1047#2,6:1289\n1047#2,6:1296\n1047#2,6:1304\n1047#2,6:1310\n1047#2,6:1316\n1047#2,6:1408\n1047#2,6:1414\n1047#2,6:1461\n1047#2,6:1467\n1047#2,6:1478\n1047#2,6:1507\n1047#2,3:1523\n1050#2,3:1527\n1047#2,6:1530\n1047#2,6:1536\n1047#2,6:1542\n1047#2,6:1548\n1047#2,6:1554\n1047#2,6:1560\n1047#2,6:1568\n1047#2,6:1574\n1047#2,6:1580\n1047#2,6:1586\n1047#2,3:1599\n1050#2,3:1603\n1047#2,6:1606\n1047#2,6:1612\n1047#2,6:1618\n1047#2,6:1624\n1047#2,3:1705\n1050#2,3:1709\n1047#2,6:1712\n1#3:1295\n68#4:1302\n68#4:1322\n68#4:1361\n66#4:1362\n68#4:1405\n66#4:1406\n66#4:1407\n75#5:1303\n75#5:1360\n75#5:1404\n75#5:1514\n75#5:1515\n75#5:1566\n75#5:1567\n70#6:1323\n67#6,9:1324\n77#6:1366\n70#6:1367\n67#6,9:1368\n77#6:1423\n70#6:1424\n67#6,9:1425\n77#6:1477\n79#7,6:1333\n86#7,3:1348\n89#7,2:1357\n93#7:1365\n79#7,6:1377\n86#7,3:1392\n89#7,2:1401\n93#7:1422\n79#7,6:1434\n86#7,3:1449\n89#7,2:1458\n93#7:1476\n347#8,9:1339\n356#8:1359\n357#8,2:1363\n347#8,9:1383\n356#8:1403\n357#8,2:1420\n347#8,9:1440\n356#8:1460\n357#8,2:1474\n4206#9,6:1351\n4206#9,6:1395\n4206#9,6:1452\n113#10:1473\n113#10:1718\n113#10:1719\n113#10:1720\n113#10:1721\n113#10:1722\n113#10:1723\n113#10:1724\n503#11,13:1484\n150#11,3:1679\n34#11,4:1682\n39#11:1695\n153#11:1696\n65#12,10:1497\n110#13:1513\n615#14:1516\n612#14,6:1517\n615#14:1592\n612#14,6:1593\n615#14:1698\n612#14,6:1699\n613#15:1526\n613#15:1602\n613#15:1708\n69#16:1630\n69#16:1640\n65#16:1646\n69#16:1649\n65#16:1655\n69#16:1658\n65#16:1686\n69#16:1689\n70#17:1631\n53#17,3:1634\n60#17:1638\n70#17:1641\n53#17,3:1643\n60#17:1647\n70#17:1650\n53#17,3:1652\n60#17:1656\n70#17:1659\n53#17,3:1661\n60#17:1687\n70#17:1690\n53#17,3:1692\n22#18:1632\n22#18:1639\n22#18:1648\n22#18:1657\n22#18:1688\n30#19:1633\n30#19:1642\n30#19:1651\n30#19:1660\n30#19:1691\n57#20:1637\n1491#21:1664\n1516#21,3:1665\n1519#21,3:1675\n384#22,7:1668\n216#23:1678\n217#23:1697\n*S KotlinDebug\n*F\n+ 1 Slider.kt\nandroidx/compose/material/SliderKt\n*L\n167#1:1289,6\n171#1:1296,6\n406#1:1304,6\n407#1:1310,6\n411#1:1316,6\n754#1:1408,6\n766#1:1414,6\n790#1:1461,6\n791#1:1467,6\n839#1:1478,6\n929#1:1507,6\n212#1:1523,3\n212#1:1527,3\n213#1:1530,6\n214#1:1536,6\n217#1:1542,6\n226#1:1548,6\n229#1:1554,6\n260#1:1560,6\n435#1:1568,6\n436#1:1574,6\n439#1:1580,6\n446#1:1586,6\n453#1:1599,3\n453#1:1603,3\n455#1:1606,6\n481#1:1612,6\n526#1:1618,6\n535#1:1624,6\n1002#1:1705,3\n1002#1:1709,3\n1003#1:1712,6\n176#1:1302\n417#1:1322\n695#1:1361\n696#1:1362\n739#1:1405\n740#1:1406\n741#1:1407\n191#1:1303\n689#1:1360\n733#1:1404\n196#1:1514\n201#1:1515\n419#1:1566\n424#1:1567\n685#1:1323\n685#1:1324,9\n685#1:1366\n729#1:1367\n729#1:1368,9\n729#1:1423\n789#1:1424\n789#1:1425,9\n789#1:1477\n685#1:1333,6\n685#1:1348,3\n685#1:1357,2\n685#1:1365\n729#1:1377,6\n729#1:1392,3\n729#1:1401,2\n729#1:1422\n789#1:1434,6\n789#1:1449,3\n789#1:1458,2\n789#1:1476\n685#1:1339,9\n685#1:1359\n685#1:1363,2\n729#1:1383,9\n729#1:1403\n729#1:1420,2\n789#1:1440,9\n789#1:1460\n789#1:1474,2\n685#1:1351,6\n729#1:1395,6\n789#1:1452,6\n818#1:1473\n1249#1:1718\n1250#1:1719\n1251#1:1720\n1252#1:1721\n1255#1:1722\n1256#1:1723\n1257#1:1724\n888#1:1484,13\n870#1:1679,3\n870#1:1682,4\n870#1:1695\n870#1:1696\n919#1:1497,10\n1030#1:1513\n212#1:1516\n212#1:1517,6\n453#1:1592\n453#1:1593,6\n1002#1:1698\n1002#1:1699,6\n212#1:1526\n453#1:1602\n1002#1:1708\n841#1:1630\n842#1:1640\n853#1:1646\n853#1:1649\n856#1:1655\n856#1:1658\n870#1:1686\n870#1:1689\n841#1:1631\n841#1:1634,3\n842#1:1638\n842#1:1641\n842#1:1643,3\n853#1:1647\n853#1:1650\n853#1:1652,3\n856#1:1656\n856#1:1659\n856#1:1661,3\n870#1:1687\n870#1:1690\n870#1:1692,3\n841#1:1632\n842#1:1639\n853#1:1648\n856#1:1657\n870#1:1688\n841#1:1633\n842#1:1642\n853#1:1651\n856#1:1660\n870#1:1691\n842#1:1637\n867#1:1664\n867#1:1665,3\n867#1:1675,3\n867#1:1668,7\n868#1:1678\n868#1:1697\n*E\n"})
public final class oj {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f18441f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f18442g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.ui.g0 f18443h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f18436a = 10;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f18437b = 24;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f18438c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f18439d = 6;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f18440e = 4;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.animation.core.a4<Float> f18444i = new androidx.compose.animation.core.a4<>(100, 0, null, 6, null);

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final /* synthetic */ class a extends FunctionReferenceImpl implements Function1<Float, Float> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ClosedFloatingPointRange<Float> f18445a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Ref.FloatRef f18446b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Ref.FloatRef f18447c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(ClosedFloatingPointRange<Float> closedFloatingPointRange, Ref.FloatRef floatRef, Ref.FloatRef floatRef2) {
            super(1, Intrinsics.Kotlin.class, "scaleToOffset", "RangeSlider$lambda$4$scaleToOffset(Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$FloatRef;F)F", 0);
            this.f18445a = closedFloatingPointRange;
            this.f18446b = floatRef;
            this.f18447c = floatRef2;
        }

        public final Float i(float f10) {
            return Float.valueOf(oj.G(this.f18445a, this.f18446b, this.f18447c, f10));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Float invoke(Float f10) {
            return i(f10.floatValue());
        }
    }

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final /* synthetic */ class b extends FunctionReferenceImpl implements Function1<Float, Float> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ClosedFloatingPointRange<Float> f18448a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Ref.FloatRef f18449b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Ref.FloatRef f18450c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(ClosedFloatingPointRange<Float> closedFloatingPointRange, Ref.FloatRef floatRef, Ref.FloatRef floatRef2) {
            super(1, Intrinsics.Kotlin.class, "scaleToOffset", "RangeSlider$lambda$4$scaleToOffset(Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$FloatRef;F)F", 0);
            this.f18448a = closedFloatingPointRange;
            this.f18449b = floatRef;
            this.f18450c = floatRef2;
        }

        public final Float i(float f10) {
            return Float.valueOf(oj.G(this.f18448a, this.f18449b, this.f18450c, f10));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Float invoke(Float f10) {
            return i(f10.floatValue());
        }
    }

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.material.SliderKt$RangeSlider$2$gestureEndAction$1$1$1", f = "Slider.kt", i = {}, l = {465}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f18451a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f18452b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f18453c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f18454d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f18455e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.b5 f18456f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.b5 f18457g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.d9<Function1<ClosedFloatingPointRange<Float>, Unit>> f18458h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Ref.FloatRef f18459i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ Ref.FloatRef f18460j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ ClosedFloatingPointRange<Float> f18461k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(float f10, float f11, Function0<Unit> function0, boolean z10, androidx.compose.runtime.b5 b5Var, androidx.compose.runtime.b5 b5Var2, androidx.compose.runtime.d9<? extends Function1<? super ClosedFloatingPointRange<Float>, Unit>> d9Var, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, ClosedFloatingPointRange<Float> closedFloatingPointRange, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f18452b = f10;
            this.f18453c = f11;
            this.f18454d = function0;
            this.f18455e = z10;
            this.f18456f = b5Var;
            this.f18457g = b5Var2;
            this.f18458h = d9Var;
            this.f18459i = floatRef;
            this.f18460j = floatRef2;
            this.f18461k = closedFloatingPointRange;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit n(boolean z10, androidx.compose.runtime.b5 b5Var, androidx.compose.runtime.b5 b5Var2, androidx.compose.runtime.d9 d9Var, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, ClosedFloatingPointRange closedFloatingPointRange, androidx.compose.animation.core.c cVar) {
            (z10 ? b5Var : b5Var2).A(((Number) cVar.v()).floatValue());
            ((Function1) d9Var.getValue()).invoke(oj.H(floatRef, floatRef2, closedFloatingPointRange, RangesKt.e(b5Var.d(), b5Var2.d())));
            return Unit.f107790a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f18452b, this.f18453c, this.f18454d, this.f18455e, this.f18456f, this.f18457g, this.f18458h, this.f18459i, this.f18460j, this.f18461k, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f18451a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.animation.core.c cVarB = androidx.compose.animation.core.d.b(this.f18452b, 0.0f, 2, null);
                Float f10 = new Float(this.f18453c);
                androidx.compose.animation.core.a4 a4Var = oj.f18444i;
                Float f11 = new Float(0.0f);
                final boolean z10 = this.f18455e;
                final androidx.compose.runtime.b5 b5Var = this.f18456f;
                final androidx.compose.runtime.b5 b5Var2 = this.f18457g;
                final androidx.compose.runtime.d9<Function1<ClosedFloatingPointRange<Float>, Unit>> d9Var = this.f18458h;
                final Ref.FloatRef floatRef = this.f18459i;
                final Ref.FloatRef floatRef2 = this.f18460j;
                final ClosedFloatingPointRange<Float> closedFloatingPointRange = this.f18461k;
                Function1 function1 = new Function1() { // from class: androidx.compose.material.pj
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return oj.c.n(z10, b5Var, b5Var2, d9Var, floatRef, floatRef2, closedFloatingPointRange, (androidx.compose.animation.core.c) obj2);
                    }
                };
                this.f18451a = 1;
                if (cVarB.h(f10, a4Var, f11, function1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            Function0<Unit> function0 = this.f18454d;
            if (function0 != null) {
                function0.invoke();
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final /* synthetic */ class d extends FunctionReferenceImpl implements Function1<Float, Float> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ClosedFloatingPointRange<Float> f18462a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Ref.FloatRef f18463b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Ref.FloatRef f18464c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(ClosedFloatingPointRange<Float> closedFloatingPointRange, Ref.FloatRef floatRef, Ref.FloatRef floatRef2) {
            super(1, Intrinsics.Kotlin.class, "scaleToOffset", "Slider$lambda$3$scaleToOffset(Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$FloatRef;F)F", 0);
            this.f18462a = closedFloatingPointRange;
            this.f18463b = floatRef;
            this.f18464c = floatRef2;
        }

        public final Float i(float f10) {
            return Float.valueOf(oj.R(this.f18462a, this.f18463b, this.f18464c, f10));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Float invoke(Float f10) {
            return i(f10.floatValue());
        }
    }

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/r0;", "", "velocity", "", "<anonymous>", "(Lkotlinx/coroutines/r0;F)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.material.SliderKt$Slider$2$drag$1$1", f = "Slider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function3<kotlinx.coroutines.r0, Float, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f18465a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ float f18466b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.d9<Function1<Float, Unit>> f18467c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(androidx.compose.runtime.d9<? extends Function1<? super Float, Unit>> d9Var, Continuation<? super e> continuation) {
            super(3, continuation);
            this.f18467c = d9Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f18465a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            this.f18467c.getValue().invoke(new Float(this.f18466b));
            return Unit.f107790a;
        }

        public final Object j(kotlinx.coroutines.r0 r0Var, float f10, Continuation<? super Unit> continuation) {
            e eVar = new e(this.f18467c, continuation);
            eVar.f18466b = f10;
            return eVar.invokeSuspend(Unit.f107790a);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object r(kotlinx.coroutines.r0 r0Var, Float f10, Continuation<? super Unit> continuation) {
            return j(r0Var, f10.floatValue(), continuation);
        }
    }

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.material.SliderKt$Slider$2$gestureEndAction$1$1$1", f = "Slider.kt", i = {}, l = {234}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class f extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f18468a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ qi f18469b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f18470c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f18471d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ float f18472e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f18473f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(qi qiVar, float f10, float f11, float f12, Function0<Unit> function0, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f18469b = qiVar;
            this.f18470c = f10;
            this.f18471d = f11;
            this.f18472e = f12;
            this.f18473f = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f18469b, this.f18470c, this.f18471d, this.f18472e, this.f18473f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f18468a;
            if (i10 == 0) {
                ResultKt.n(obj);
                qi qiVar = this.f18469b;
                float f10 = this.f18470c;
                float f11 = this.f18471d;
                float f12 = this.f18472e;
                this.f18468a = 1;
                if (oj.h0(qiVar, f10, f11, f12, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            Function0<Unit> function0 = this.f18473f;
            if (function0 != null) {
                function0.invoke();
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((f) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.material.SliderKt$SliderThumb$1$1$1", f = "Slider.kt", i = {}, l = {792}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class g extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f18474a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f18475b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ SnapshotStateList<androidx.compose.foundation.interaction.g> f18476c;

        /* JADX INFO: compiled from: Slider.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ SnapshotStateList<androidx.compose.foundation.interaction.g> f18477a;

            a(SnapshotStateList<androidx.compose.foundation.interaction.g> snapshotStateList) {
                this.f18477a = snapshotStateList;
            }

            @Override // kotlinx.coroutines.flow.j
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(androidx.compose.foundation.interaction.g gVar, Continuation<? super Unit> continuation) {
                if (gVar instanceof l.b) {
                    this.f18477a.add(gVar);
                } else if (gVar instanceof l.c) {
                    this.f18477a.remove(((l.c) gVar).a());
                } else if (gVar instanceof l.a) {
                    this.f18477a.remove(((l.a) gVar).a());
                } else if (gVar instanceof a.b) {
                    this.f18477a.add(gVar);
                } else if (gVar instanceof a.c) {
                    this.f18477a.remove(((a.c) gVar).a());
                } else if (gVar instanceof a.C0069a) {
                    this.f18477a.remove(((a.C0069a) gVar).a());
                }
                return Unit.f107790a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(androidx.compose.foundation.interaction.j jVar, SnapshotStateList<androidx.compose.foundation.interaction.g> snapshotStateList, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f18475b = jVar;
            this.f18476c = snapshotStateList;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f18475b, this.f18476c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f18474a;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.flow.i iVarC = this.f18475b.c();
                a aVar = new a(this.f18476c);
                this.f18474a = 1;
                if (iVarC.collect(aVar, this) == coroutineSingletons) {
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

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/f2;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/f2;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.material.SliderKt$animateToTarget$2", f = "Slider.kt", i = {}, l = {1051}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class h extends SuspendLambda implements Function2<androidx.compose.foundation.gestures.f2, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f18478a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f18479b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f18480c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f18481d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ float f18482e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(float f10, float f11, float f12, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f18480c = f10;
            this.f18481d = f11;
            this.f18482e = f12;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit n(androidx.compose.foundation.gestures.f2 f2Var, Ref.FloatRef floatRef, androidx.compose.animation.core.c cVar) {
            f2Var.a(((Number) cVar.v()).floatValue() - floatRef.f108333a);
            floatRef.f108333a = ((Number) cVar.v()).floatValue();
            return Unit.f107790a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            h hVar = new h(this.f18480c, this.f18481d, this.f18482e, continuation);
            hVar.f18479b = obj;
            return hVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f18478a;
            if (i10 == 0) {
                ResultKt.n(obj);
                final androidx.compose.foundation.gestures.f2 f2Var = (androidx.compose.foundation.gestures.f2) this.f18479b;
                final Ref.FloatRef floatRef = new Ref.FloatRef();
                float f10 = this.f18480c;
                floatRef.f108333a = f10;
                androidx.compose.animation.core.c cVarB = androidx.compose.animation.core.d.b(f10, 0.0f, 2, null);
                Float f11 = new Float(this.f18481d);
                androidx.compose.animation.core.a4 a4Var = oj.f18444i;
                Float f12 = new Float(this.f18482e);
                Function1 function1 = new Function1() { // from class: androidx.compose.material.qj
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return oj.h.n(f2Var, floatRef, (androidx.compose.animation.core.c) obj2);
                    }
                };
                this.f18478a = 1;
                if (cVarB.h(f11, a4Var, f12, function1, this) == coroutineSingletons) {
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
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(androidx.compose.foundation.gestures.f2 f2Var, Continuation<? super Unit> continuation) {
            return ((h) create(f2Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material.SliderKt", f = "Slider.kt", i = {0}, l = {v.b.f39384k}, m = "awaitSlop-8vUncbI", n = {"initialDelta"}, s = {"L$0"}, v = 1)
    static final class i extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f18483a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f18484b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f18485c;

        i(Continuation<? super i> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f18484b = obj;
            this.f18485c |= Integer.MIN_VALUE;
            return oj.i0(null, 0L, 0, this);
        }
    }

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class j implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f18486a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f18487b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.d9<Float> f18488c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.d9<Float> f18489d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.d9<Function2<Boolean, Float, Unit>> f18490e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f18491f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ float f18492g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.d9<Function1<Boolean, Unit>> f18493h;

        /* JADX INFO: compiled from: Slider.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.material.SliderKt$rangeSliderPressDragModifier$1$1", f = "Slider.kt", i = {}, l = {1081}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f18494a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f18495b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.input.pointer.n0 f18496c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ boolean f18497d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ float f18498e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ eh f18499f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ androidx.compose.runtime.d9<Float> f18500g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ androidx.compose.runtime.d9<Function1<Boolean, Unit>> f18501h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ androidx.compose.runtime.d9<Float> f18502i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            final /* synthetic */ androidx.compose.runtime.d9<Function2<Boolean, Float, Unit>> f18503j;

            /* JADX INFO: renamed from: androidx.compose.material.oj$j$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Slider.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/c;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/c;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "androidx.compose.material.SliderKt$rangeSliderPressDragModifier$1$1$1", f = "Slider.kt", i = {0, 1, 1, 1, 1, 1, 2, 2}, l = {1082, 1093, 1115}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "event", "interaction", "posX", "draggingStart", "interaction", "draggingStart"}, s = {"L$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1"}, v = 1)
            @SourceDebugExtension({"SMAP\nSlider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Slider.kt\nandroidx/compose/material/SliderKt$rangeSliderPressDragModifier$1$1$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,1288:1\n65#2:1289\n65#2:1292\n65#2:1295\n60#3:1290\n60#3:1293\n60#3:1296\n22#4:1291\n22#4:1294\n22#4:1297\n*S KotlinDebug\n*F\n+ 1 Slider.kt\nandroidx/compose/material/SliderKt$rangeSliderPressDragModifier$1$1$1\n*L\n1084#1:1289\n1101#1:1292\n1116#1:1295\n1084#1:1290\n1101#1:1293\n1116#1:1296\n1084#1:1291\n1101#1:1294\n1116#1:1297\n*E\n"})
            static final class C0139a extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.c, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                Object f18504b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                Object f18505c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                Object f18506d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                Object f18507e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                int f18508f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                private /* synthetic */ Object f18509g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                final /* synthetic */ boolean f18510h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                final /* synthetic */ float f18511i;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                final /* synthetic */ eh f18512j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                final /* synthetic */ androidx.compose.runtime.d9<Float> f18513k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                final /* synthetic */ kotlinx.coroutines.r0 f18514l;

                /* JADX INFO: renamed from: m, reason: collision with root package name */
                final /* synthetic */ androidx.compose.runtime.d9<Function1<Boolean, Unit>> f18515m;

                /* JADX INFO: renamed from: n, reason: collision with root package name */
                final /* synthetic */ androidx.compose.runtime.d9<Float> f18516n;

                /* JADX INFO: renamed from: o, reason: collision with root package name */
                final /* synthetic */ androidx.compose.runtime.d9<Function2<Boolean, Float, Unit>> f18517o;

                /* JADX INFO: renamed from: androidx.compose.material.oj$j$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Slider.kt */
                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
                @DebugMetadata(c = "androidx.compose.material.SliderKt$rangeSliderPressDragModifier$1$1$1$2", f = "Slider.kt", i = {}, l = {1133}, m = "invokeSuspend", n = {}, s = {}, v = 1)
                static final class C0140a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    int f18518a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    final /* synthetic */ eh f18519b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    final /* synthetic */ Ref.BooleanRef f18520c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    final /* synthetic */ androidx.compose.foundation.interaction.a f18521d;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0140a(eh ehVar, Ref.BooleanRef booleanRef, androidx.compose.foundation.interaction.a aVar, Continuation<? super C0140a> continuation) {
                        super(2, continuation);
                        this.f18519b = ehVar;
                        this.f18520c = booleanRef;
                        this.f18521d = aVar;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C0140a(this.f18519b, this.f18520c, this.f18521d, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i10 = this.f18518a;
                        if (i10 == 0) {
                            ResultKt.n(obj);
                            androidx.compose.foundation.interaction.j jVarA = this.f18519b.a(this.f18520c.f108329a);
                            androidx.compose.foundation.interaction.a aVar = this.f18521d;
                            this.f18518a = 1;
                            if (jVarA.b(aVar, this) == coroutineSingletons) {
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
                        return ((C0140a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0139a(boolean z10, float f10, eh ehVar, androidx.compose.runtime.d9<Float> d9Var, kotlinx.coroutines.r0 r0Var, androidx.compose.runtime.d9<? extends Function1<? super Boolean, Unit>> d9Var2, androidx.compose.runtime.d9<Float> d9Var3, androidx.compose.runtime.d9<? extends Function2<? super Boolean, ? super Float, Unit>> d9Var4, Continuation<? super C0139a> continuation) {
                    super(2, continuation);
                    this.f18510h = z10;
                    this.f18511i = f10;
                    this.f18512j = ehVar;
                    this.f18513k = d9Var;
                    this.f18514l = r0Var;
                    this.f18515m = d9Var2;
                    this.f18516n = d9Var3;
                    this.f18517o = d9Var4;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit n(androidx.compose.runtime.d9 d9Var, Ref.BooleanRef booleanRef, boolean z10, androidx.compose.ui.input.pointer.f0 f0Var) {
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (androidx.compose.ui.input.pointer.t.k(f0Var) >> 32));
                    Function2 function2 = (Function2) d9Var.getValue();
                    Boolean boolValueOf = Boolean.valueOf(booleanRef.f108329a);
                    if (z10) {
                        fIntBitsToFloat = -fIntBitsToFloat;
                    }
                    function2.invoke(boolValueOf, Float.valueOf(fIntBitsToFloat));
                    return Unit.f107790a;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C0139a c0139a = new C0139a(this.f18510h, this.f18511i, this.f18512j, this.f18513k, this.f18514l, this.f18515m, this.f18516n, this.f18517o, continuation);
                    c0139a.f18509g = obj;
                    return c0139a;
                }

                /* JADX WARN: Code restructure failed: missing block: B:52:0x017b, code lost:
                
                    if (r1 != r6) goto L54;
                 */
                /* JADX WARN: Removed duplicated region for block: B:36:0x00e3  */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invokeSuspend(Object obj) {
                    androidx.compose.ui.input.pointer.c cVar;
                    Object objF;
                    Ref.FloatRef floatRef;
                    Object objI0;
                    androidx.compose.ui.input.pointer.c cVar2;
                    androidx.compose.ui.input.pointer.f0 f0Var;
                    a.b bVar;
                    final Ref.BooleanRef booleanRef;
                    Pair pair;
                    a.b bVar2;
                    Object objP0;
                    androidx.compose.foundation.interaction.a c0069a;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f18508f;
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        cVar = (androidx.compose.ui.input.pointer.c) this.f18509g;
                        this.f18509g = cVar;
                        this.f18508f = 1;
                        objF = androidx.compose.foundation.gestures.j5.f(cVar, false, null, this, 2, null);
                        if (objF != coroutineSingletons) {
                        }
                        return coroutineSingletons;
                    }
                    if (i10 == 1) {
                        cVar = (androidx.compose.ui.input.pointer.c) this.f18509g;
                        ResultKt.n(obj);
                        objF = obj;
                    } else {
                        if (i10 != 2) {
                            if (i10 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            booleanRef = (Ref.BooleanRef) this.f18504b;
                            bVar2 = (a.b) this.f18509g;
                            try {
                                ResultKt.n(obj);
                                bVar = bVar2;
                                objP0 = obj;
                                c0069a = ((Boolean) objP0).booleanValue() ? new a.c(bVar) : new a.C0069a(bVar);
                            } catch (CancellationException unused) {
                                c0069a = new a.C0069a(bVar2);
                            }
                            this.f18515m.getValue().invoke(Boolean.valueOf(booleanRef.f108329a));
                            kotlinx.coroutines.k.f(this.f18514l, null, null, new C0140a(this.f18512j, booleanRef, c0069a, null), 3, null);
                            return Unit.f107790a;
                        }
                        booleanRef = (Ref.BooleanRef) this.f18507e;
                        floatRef = (Ref.FloatRef) this.f18506d;
                        a.b bVar3 = (a.b) this.f18505c;
                        androidx.compose.ui.input.pointer.f0 f0Var2 = (androidx.compose.ui.input.pointer.f0) this.f18504b;
                        androidx.compose.ui.input.pointer.c cVar3 = (androidx.compose.ui.input.pointer.c) this.f18509g;
                        ResultKt.n(obj);
                        cVar2 = cVar3;
                        f0Var = f0Var2;
                        bVar = bVar3;
                        objI0 = obj;
                        pair = (Pair) objI0;
                        if (pair != null) {
                            androidx.compose.runtime.d9<Float> d9Var = this.f18516n;
                            androidx.compose.runtime.d9<Float> d9Var2 = this.f18513k;
                            boolean z10 = this.f18510h;
                            float fD = c8.d(cVar2.c(), f0Var.G());
                            if (Math.abs(d9Var.getValue().floatValue() - floatRef.f108333a) < fD && Math.abs(d9Var2.getValue().floatValue() - floatRef.f108333a) < fD) {
                                float fFloatValue = ((Number) pair.f()).floatValue();
                                booleanRef.f108329a = !z10 ? fFloatValue >= 0.0f : fFloatValue < 0.0f;
                                floatRef.f108333a = Float.intBitsToFloat((int) (androidx.compose.ui.input.pointer.t.k((androidx.compose.ui.input.pointer.f0) pair.e()) >> 32)) + floatRef.f108333a;
                            }
                        }
                        this.f18512j.b(booleanRef.f108329a, floatRef.f108333a, bVar, this.f18514l);
                        try {
                            long jU = f0Var.u();
                            final androidx.compose.runtime.d9<Function2<Boolean, Float, Unit>> d9Var3 = this.f18517o;
                            final boolean z11 = this.f18510h;
                            Function1 function1 = new Function1() { // from class: androidx.compose.material.rj
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return oj.j.a.C0139a.n(d9Var3, booleanRef, z11, (androidx.compose.ui.input.pointer.f0) obj2);
                                }
                            };
                            this.f18509g = bVar;
                            this.f18504b = booleanRef;
                            this.f18505c = null;
                            this.f18506d = null;
                            this.f18507e = null;
                            this.f18508f = 3;
                            objP0 = androidx.compose.foundation.gestures.x1.p0(cVar2, jU, function1, this);
                        } catch (CancellationException unused2) {
                            bVar2 = bVar;
                            c0069a = new a.C0069a(bVar2);
                        }
                    }
                    androidx.compose.ui.input.pointer.c cVar4 = cVar;
                    androidx.compose.ui.input.pointer.f0 f0Var3 = (androidx.compose.ui.input.pointer.f0) objF;
                    a.b bVar4 = new a.b();
                    floatRef = new Ref.FloatRef();
                    float fIntBitsToFloat = this.f18510h ? this.f18511i - Float.intBitsToFloat((int) (f0Var3.x() >> 32)) : Float.intBitsToFloat((int) (f0Var3.x() >> 32));
                    floatRef.f108333a = fIntBitsToFloat;
                    int iC = this.f18512j.c(fIntBitsToFloat);
                    Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                    booleanRef2.f108329a = iC == 0 ? this.f18513k.getValue().floatValue() > floatRef.f108333a : iC < 0;
                    long jU2 = f0Var3.u();
                    int iG = f0Var3.G();
                    this.f18509g = cVar4;
                    this.f18504b = f0Var3;
                    this.f18505c = bVar4;
                    this.f18506d = floatRef;
                    this.f18507e = booleanRef2;
                    this.f18508f = 2;
                    objI0 = oj.i0(cVar4, jU2, iG, this);
                    if (objI0 != coroutineSingletons) {
                        cVar2 = cVar4;
                        f0Var = f0Var3;
                        bVar = bVar4;
                        booleanRef = booleanRef2;
                        pair = (Pair) objI0;
                        if (pair != null) {
                        }
                        this.f18512j.b(booleanRef.f108329a, floatRef.f108333a, bVar, this.f18514l);
                        long jU3 = f0Var.u();
                        final androidx.compose.runtime.d9 d9Var32 = this.f18517o;
                        final boolean z112 = this.f18510h;
                        Function1 function12 = new Function1() { // from class: androidx.compose.material.rj
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return oj.j.a.C0139a.n(d9Var32, booleanRef, z112, (androidx.compose.ui.input.pointer.f0) obj2);
                            }
                        };
                        this.f18509g = bVar;
                        this.f18504b = booleanRef;
                        this.f18505c = null;
                        this.f18506d = null;
                        this.f18507e = null;
                        this.f18508f = 3;
                        objP0 = androidx.compose.foundation.gestures.x1.p0(cVar2, jU3, function12, this);
                    }
                    return coroutineSingletons;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
                public final Object invoke(androidx.compose.ui.input.pointer.c cVar, Continuation<? super Unit> continuation) {
                    return ((C0139a) create(cVar, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(androidx.compose.ui.input.pointer.n0 n0Var, boolean z10, float f10, eh ehVar, androidx.compose.runtime.d9<Float> d9Var, androidx.compose.runtime.d9<? extends Function1<? super Boolean, Unit>> d9Var2, androidx.compose.runtime.d9<Float> d9Var3, androidx.compose.runtime.d9<? extends Function2<? super Boolean, ? super Float, Unit>> d9Var4, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f18496c = n0Var;
                this.f18497d = z10;
                this.f18498e = f10;
                this.f18499f = ehVar;
                this.f18500g = d9Var;
                this.f18501h = d9Var2;
                this.f18502i = d9Var3;
                this.f18503j = d9Var4;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f18496c, this.f18497d, this.f18498e, this.f18499f, this.f18500g, this.f18501h, this.f18502i, this.f18503j, continuation);
                aVar.f18495b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f18494a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) this.f18495b;
                    androidx.compose.ui.input.pointer.n0 n0Var = this.f18496c;
                    C0139a c0139a = new C0139a(this.f18497d, this.f18498e, this.f18499f, this.f18500g, r0Var, this.f18501h, this.f18502i, this.f18503j, null);
                    this.f18494a = 1;
                    if (androidx.compose.foundation.gestures.z2.e(n0Var, c0139a, this) == coroutineSingletons) {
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
                return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        j(androidx.compose.foundation.interaction.j jVar, androidx.compose.foundation.interaction.j jVar2, androidx.compose.runtime.d9<Float> d9Var, androidx.compose.runtime.d9<Float> d9Var2, androidx.compose.runtime.d9<? extends Function2<? super Boolean, ? super Float, Unit>> d9Var3, boolean z10, float f10, androidx.compose.runtime.d9<? extends Function1<? super Boolean, Unit>> d9Var4) {
            this.f18486a = jVar;
            this.f18487b = jVar2;
            this.f18488c = d9Var;
            this.f18489d = d9Var2;
            this.f18490e = d9Var3;
            this.f18491f = z10;
            this.f18492g = f10;
            this.f18493h = d9Var4;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(androidx.compose.ui.input.pointer.n0 n0Var, Continuation<? super Unit> continuation) {
            androidx.compose.foundation.interaction.j jVar = this.f18486a;
            androidx.compose.foundation.interaction.j jVar2 = this.f18487b;
            androidx.compose.runtime.d9<Float> d9Var = this.f18488c;
            androidx.compose.runtime.d9<Float> d9Var2 = this.f18489d;
            androidx.compose.runtime.d9<Function2<Boolean, Float, Unit>> d9Var3 = this.f18490e;
            Object objG = kotlinx.coroutines.s0.g(new a(n0Var, this.f18491f, this.f18492g, new eh(jVar, jVar2, d9Var, d9Var2, d9Var3), d9Var, this.f18493h, d9Var2, d9Var3, null), continuation);
            return objG == CoroutineSingletons.COROUTINE_SUSPENDED ? objG : Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class k implements Function1<androidx.compose.ui.input.key.c, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f18522a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ClosedFloatingPointRange<Float> f18523b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f18524c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.d9<Function1<Float, Unit>> f18525d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ float f18526e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f18527f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.d9<Function0<Unit>> f18528g;

        /* JADX WARN: Multi-variable type inference failed */
        k(boolean z10, ClosedFloatingPointRange<Float> closedFloatingPointRange, int i10, androidx.compose.runtime.d9<? extends Function1<? super Float, Unit>> d9Var, float f10, boolean z11, androidx.compose.runtime.d9<? extends Function0<Unit>> d9Var2) {
            this.f18522a = z10;
            this.f18523b = closedFloatingPointRange;
            this.f18524c = i10;
            this.f18525d = d9Var;
            this.f18526e = f10;
            this.f18527f = z11;
            this.f18528g = d9Var2;
        }

        public final Boolean d(KeyEvent keyEvent) {
            if (!this.f18522a) {
                return Boolean.FALSE;
            }
            int iB = androidx.compose.ui.input.key.e.b(keyEvent);
            androidx.compose.ui.input.key.d.f33718b.getClass();
            boolean z10 = false;
            if (iB == androidx.compose.ui.input.key.d.f33721e) {
                float fAbs = Math.abs(this.f18523b.e().floatValue() - this.f18523b.B().floatValue());
                int i10 = this.f18524c;
                float f10 = fAbs / (i10 > 0 ? i10 + 1 : 100);
                long jA = androidx.compose.ui.input.key.j.a(keyEvent.getKeyCode());
                androidx.compose.ui.input.key.b.f33566b.getClass();
                if (androidx.compose.ui.input.key.b.P4(jA, androidx.compose.ui.input.key.b.f33674t)) {
                    this.f18525d.getValue().invoke(RangesKt.N(Float.valueOf(this.f18526e + f10), this.f18523b));
                } else if (androidx.compose.ui.input.key.b.P4(jA, androidx.compose.ui.input.key.b.f33680u)) {
                    this.f18525d.getValue().invoke(RangesKt.N(Float.valueOf(this.f18526e - f10), this.f18523b));
                } else {
                    if (androidx.compose.ui.input.key.b.P4(jA, androidx.compose.ui.input.key.b.f33692w)) {
                        this.f18525d.getValue().invoke(RangesKt.N(Float.valueOf(((this.f18527f ? -1 : 1) * f10) + this.f18526e), this.f18523b));
                    } else if (androidx.compose.ui.input.key.b.P4(jA, androidx.compose.ui.input.key.b.f33686v)) {
                        this.f18525d.getValue().invoke(RangesKt.N(Float.valueOf(this.f18526e - ((this.f18527f ? -1 : 1) * f10)), this.f18523b));
                    } else if (androidx.compose.ui.input.key.b.P4(jA, androidx.compose.ui.input.key.b.U0)) {
                        this.f18525d.getValue().invoke(this.f18523b.B());
                    } else if (androidx.compose.ui.input.key.b.P4(jA, androidx.compose.ui.input.key.b.V0)) {
                        this.f18525d.getValue().invoke(this.f18523b.e());
                    } else if (androidx.compose.ui.input.key.b.P4(jA, androidx.compose.ui.input.key.b.f33646o1)) {
                        this.f18525d.getValue().invoke(RangesKt.N(Float.valueOf(this.f18526e - (RangesKt.I(r1 / 10, 1, 10) * f10)), this.f18523b));
                    } else if (androidx.compose.ui.input.key.b.P4(jA, androidx.compose.ui.input.key.b.f33652p1)) {
                        this.f18525d.getValue().invoke(RangesKt.N(Float.valueOf((RangesKt.I(r1 / 10, 1, 10) * f10) + this.f18526e), this.f18523b));
                    }
                }
                z10 = true;
            } else if (iB == androidx.compose.ui.input.key.d.f33720d) {
                long jA2 = androidx.compose.ui.input.key.j.a(keyEvent.getKeyCode());
                androidx.compose.ui.input.key.b.f33566b.getClass();
                if (androidx.compose.ui.input.key.b.P4(jA2, androidx.compose.ui.input.key.b.f33674t) || androidx.compose.ui.input.key.b.P4(jA2, androidx.compose.ui.input.key.b.f33680u) || androidx.compose.ui.input.key.b.P4(jA2, androidx.compose.ui.input.key.b.f33692w) || androidx.compose.ui.input.key.b.P4(jA2, androidx.compose.ui.input.key.b.f33686v) || androidx.compose.ui.input.key.b.P4(jA2, androidx.compose.ui.input.key.b.U0) || androidx.compose.ui.input.key.b.P4(jA2, androidx.compose.ui.input.key.b.V0) || androidx.compose.ui.input.key.b.P4(jA2, androidx.compose.ui.input.key.b.f33646o1) || androidx.compose.ui.input.key.b.P4(jA2, androidx.compose.ui.input.key.b.f33652p1)) {
                    Function0<Unit> value = this.f18528g.getValue();
                    if (value != null) {
                        value.invoke();
                    }
                    z10 = true;
                }
            }
            return Boolean.valueOf(z10);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(androidx.compose.ui.input.key.c cVar) {
            return d(cVar.h());
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Slider.kt\nandroidx/compose/material/SliderKt\n*L\n1#1,110:1\n1031#2,10:111\n*E\n"})
    public static final class l extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.gestures.x2 f18529b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f18530c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f18531d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f18532e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.d9 f18533f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.d9 f18534g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.e5 f18535h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ boolean f18536i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(androidx.compose.foundation.gestures.x2 x2Var, androidx.compose.foundation.interaction.j jVar, float f10, boolean z10, androidx.compose.runtime.d9 d9Var, androidx.compose.runtime.d9 d9Var2, androidx.compose.runtime.e5 e5Var, boolean z11) {
            super(1);
            this.f18529b = x2Var;
            this.f18530c = jVar;
            this.f18531d = f10;
            this.f18532e = z10;
            this.f18533f = d9Var;
            this.f18534g = d9Var2;
            this.f18535h = e5Var;
            this.f18536i = z11;
        }

        public final void d(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("sliderTapModifier");
            n2Var.b().c("draggableState", this.f18529b);
            n2Var.b().c("interactionSource", this.f18530c);
            n2Var.b().c("maxPx", Float.valueOf(this.f18531d));
            androidx.compose.foundation.s1.a(this.f18532e, n2Var.b(), "isRtl", n2Var).c("rawOffset", this.f18533f);
            n2Var.b().c("gestureEndAction", this.f18534g);
            n2Var.b().c("pressOffset", this.f18535h);
            n2Var.b().c("enabled", Boolean.valueOf(this.f18536i));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class m implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f18537a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f18538b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.e5<Float> f18539c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.d9<Float> f18540d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.r0 f18541e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.gestures.x2 f18542f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.d9<Function1<Float, Unit>> f18543g;

        /* JADX INFO: compiled from: Slider.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/foundation/gestures/v3;", "Lo0/g;", "pos", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/v3;Lo0/g;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.material.SliderKt$sliderTapModifier$2$1$1$1", f = "Slider.kt", i = {}, l = {1009}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        @SourceDebugExtension({"SMAP\nSlider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Slider.kt\nandroidx/compose/material/SliderKt$sliderTapModifier$2$1$1$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,1288:1\n65#2:1289\n60#3:1290\n22#4:1291\n*S KotlinDebug\n*F\n+ 1 Slider.kt\nandroidx/compose/material/SliderKt$sliderTapModifier$2$1$1$1\n*L\n1006#1:1289\n1006#1:1290\n1006#1:1291\n*E\n"})
        static final class a extends SuspendLambda implements Function3<androidx.compose.foundation.gestures.v3, o0.g, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f18544a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f18545b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            /* synthetic */ long f18546c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ boolean f18547d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ float f18548e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ androidx.compose.runtime.e5<Float> f18549f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ androidx.compose.runtime.d9<Float> f18550g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(boolean z10, float f10, androidx.compose.runtime.e5<Float> e5Var, androidx.compose.runtime.d9<Float> d9Var, Continuation<? super a> continuation) {
                super(3, continuation);
                this.f18547d = z10;
                this.f18548e = f10;
                this.f18549f = e5Var;
                this.f18550g = d9Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f18544a;
                try {
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        androidx.compose.foundation.gestures.v3 v3Var = (androidx.compose.foundation.gestures.v3) this.f18545b;
                        long j10 = this.f18546c;
                        this.f18549f.setValue(new Float((this.f18547d ? this.f18548e - Float.intBitsToFloat((int) (j10 >> 32)) : Float.intBitsToFloat((int) (j10 >> 32))) - this.f18550g.getValue().floatValue()));
                        this.f18544a = 1;
                        if (v3Var.z9(this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.n(obj);
                    }
                } catch (GestureCancellationException unused) {
                    this.f18549f.setValue(new Float(0.0f));
                }
                return Unit.f107790a;
            }

            public final Object j(androidx.compose.foundation.gestures.v3 v3Var, long j10, Continuation<? super Unit> continuation) {
                a aVar = new a(this.f18547d, this.f18548e, this.f18549f, this.f18550g, continuation);
                aVar.f18545b = v3Var;
                aVar.f18546c = j10;
                return aVar.invokeSuspend(Unit.f107790a);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object r(androidx.compose.foundation.gestures.v3 v3Var, o0.g gVar, Continuation<? super Unit> continuation) {
                return j(v3Var, gVar.B(), continuation);
            }
        }

        /* JADX INFO: compiled from: Slider.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.material.SliderKt$sliderTapModifier$2$1$1$2$1", f = "Slider.kt", i = {}, l = {1016}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f18551a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.gestures.x2 f18552b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ androidx.compose.runtime.d9<Function1<Float, Unit>> f18553c;

            /* JADX INFO: compiled from: Slider.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/f2;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/f2;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "androidx.compose.material.SliderKt$sliderTapModifier$2$1$1$2$1$1", f = "Slider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class a extends SuspendLambda implements Function2<androidx.compose.foundation.gestures.f2, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f18554a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private /* synthetic */ Object f18555b;

                a(Continuation<? super a> continuation) {
                    super(2, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    a aVar = new a(2, continuation);
                    aVar.f18555b = obj;
                    return aVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (this.f18554a != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    ((androidx.compose.foundation.gestures.f2) this.f18555b).a(0.0f);
                    return Unit.f107790a;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object invoke(androidx.compose.foundation.gestures.f2 f2Var, Continuation<? super Unit> continuation) {
                    return ((a) create(f2Var, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            b(androidx.compose.foundation.gestures.x2 x2Var, androidx.compose.runtime.d9<? extends Function1<? super Float, Unit>> d9Var, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f18552b = x2Var;
                this.f18553c = d9Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f18552b, this.f18553c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f18551a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    androidx.compose.foundation.gestures.x2 x2Var = this.f18552b;
                    androidx.compose.foundation.z4 z4Var = androidx.compose.foundation.z4.UserInput;
                    a aVar = new a(2, null);
                    this.f18551a = 1;
                    if (x2Var.a(z4Var, aVar, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                }
                this.f18553c.getValue().invoke(new Float(0.0f));
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        m(boolean z10, float f10, androidx.compose.runtime.e5<Float> e5Var, androidx.compose.runtime.d9<Float> d9Var, kotlinx.coroutines.r0 r0Var, androidx.compose.foundation.gestures.x2 x2Var, androidx.compose.runtime.d9<? extends Function1<? super Float, Unit>> d9Var2) {
            this.f18537a = z10;
            this.f18538b = f10;
            this.f18539c = e5Var;
            this.f18540d = d9Var;
            this.f18541e = r0Var;
            this.f18542f = x2Var;
            this.f18543g = d9Var2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(kotlinx.coroutines.r0 r0Var, androidx.compose.foundation.gestures.x2 x2Var, androidx.compose.runtime.d9 d9Var, o0.g gVar) {
            kotlinx.coroutines.k.f(r0Var, null, null, new b(x2Var, d9Var, null), 3, null);
            return Unit.f107790a;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(androidx.compose.ui.input.pointer.n0 n0Var, Continuation<? super Unit> continuation) {
            a aVar = new a(this.f18537a, this.f18538b, this.f18539c, this.f18540d, null);
            final kotlinx.coroutines.r0 r0Var = this.f18541e;
            final androidx.compose.foundation.gestures.x2 x2Var = this.f18542f;
            final androidx.compose.runtime.d9<Function1<Float, Unit>> d9Var = this.f18543g;
            Object objO = androidx.compose.foundation.gestures.j5.o(n0Var, null, null, aVar, new Function1() { // from class: androidx.compose.material.sj
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return oj.m.b(r0Var, x2Var, d9Var, (o0.g) obj);
                }
            }, continuation, 3, null);
            return objO == CoroutineSingletons.COROUTINE_SUSPENDED ? objO : Unit.f107790a;
        }
    }

    static {
        float f10 = 48;
        f18441f = f10;
        float f11 = 144;
        f18442g = f11;
        f18443h = androidx.compose.foundation.layout.u9.k(androidx.compose.foundation.layout.u9.D(androidx.compose.ui.g0.O, f11, 0.0f, 2, null), 0.0f, f10, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:147:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f6  */
    @androidx.compose.runtime.internal.k0(endOffset = 23952, key = -1556183027, startOffset = 17610)
    @ga
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A(@qd.l final ClosedFloatingPointRange<Float> closedFloatingPointRange, @qd.l final Function1<? super ClosedFloatingPointRange<Float>, Unit> function1, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, @qd.m ClosedFloatingPointRange<Float> closedFloatingPointRange2, @androidx.annotation.g0(from = 0) int i10, @qd.m Function0<Unit> function0, @qd.m oi oiVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        ClosedFloatingPointRange<Float> closedFloatingPointRange3;
        int i13;
        androidx.compose.ui.g0 g0Var2;
        int i14;
        ClosedFloatingPointRange<Float> closedFloatingPointRange4;
        int i15;
        int i16;
        int i17;
        Function0<Unit> function02;
        oi oiVar2;
        androidx.compose.runtime.h0 h0Var2;
        final Function0<Unit> function03;
        final androidx.compose.ui.g0 g0Var3;
        final int i18;
        final boolean z11;
        final oi oiVar3;
        final ClosedFloatingPointRange<Float> closedFloatingPointRange5;
        androidx.compose.runtime.o7 o7VarC0;
        ClosedFloatingPointRange<Float> closedFloatingPointRangeE;
        androidx.compose.runtime.h0 h0Var3;
        boolean z12;
        int i19;
        final boolean z13;
        final Function0<Unit> function04;
        final oi oiVarA;
        final int i20;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1556183027);
        if ((i11 & 6) == 0) {
            closedFloatingPointRange3 = closedFloatingPointRange;
            i13 = (h0VarA0.M(closedFloatingPointRange3) ? 4 : 2) | i11;
        } else {
            closedFloatingPointRange3 = closedFloatingPointRange;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= h0VarA0.t0(function1) ? 32 : 16;
        }
        int i21 = i12 & 4;
        if (i21 != 0) {
            i13 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i14 = i12 & 8;
            if (i14 != 0) {
                if ((i11 & 3072) == 0) {
                    i13 |= h0VarA0.P(z10) ? 2048 : 1024;
                }
                if ((i11 & 24576) == 0) {
                    if ((i12 & 16) == 0) {
                        closedFloatingPointRange4 = closedFloatingPointRange2;
                        int i22 = h0VarA0.M(closedFloatingPointRange4) ? 16384 : 8192;
                        i13 |= i22;
                    } else {
                        closedFloatingPointRange4 = closedFloatingPointRange2;
                    }
                    i13 |= i22;
                } else {
                    closedFloatingPointRange4 = closedFloatingPointRange2;
                }
                i15 = i12 & 32;
                if (i15 != 0) {
                    i13 |= n.c.f61245m;
                    i16 = i10;
                } else {
                    i16 = i10;
                    if ((i11 & n.c.f61245m) == 0) {
                        i13 |= h0VarA0.T(i16) ? 131072 : 65536;
                    }
                }
                i17 = i12 & 64;
                if (i17 != 0) {
                    i13 |= 1572864;
                    function02 = function0;
                } else {
                    function02 = function0;
                    if ((i11 & 1572864) == 0) {
                        i13 |= h0VarA0.t0(function02) ? 1048576 : 524288;
                    }
                }
                if ((i11 & 12582912) == 0) {
                    if ((i12 & 128) == 0) {
                        oiVar2 = oiVar;
                        int i23 = h0VarA0.M(oiVar2) ? 8388608 : 4194304;
                        i13 |= i23;
                    } else {
                        oiVar2 = oiVar;
                    }
                    i13 |= i23;
                } else {
                    oiVar2 = oiVar;
                }
                if (h0VarA0.r((i13 & 4793491) != 4793490, i13 & 1)) {
                    h0VarA0.u0();
                    if ((i11 & 1) == 0 || h0VarA0.H()) {
                        if (i21 != 0) {
                            g0Var2 = androidx.compose.ui.g0.O;
                        }
                        boolean z14 = i14 != 0 ? true : z10;
                        if ((i12 & 16) != 0) {
                            closedFloatingPointRangeE = RangesKt.e(0.0f, 1.0f);
                            i13 &= -57345;
                        } else {
                            closedFloatingPointRangeE = closedFloatingPointRange4;
                        }
                        int i24 = i15 != 0 ? 0 : i16;
                        if (i17 != 0) {
                            function02 = null;
                        }
                        if ((i12 & 128) != 0) {
                            z12 = true;
                            h0Var3 = h0VarA0;
                            i13 &= -29360129;
                            z13 = z14;
                            function04 = function02;
                            oiVarA = pi.f18661a.a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, h0VarA0, 0, 6, 1023);
                            i20 = i24;
                            i19 = 131072;
                        } else {
                            h0Var3 = h0VarA0;
                            z12 = true;
                            i19 = 131072;
                            z13 = z14;
                            function04 = function02;
                            oiVarA = oiVar2;
                            i20 = i24;
                        }
                    } else {
                        h0VarA0.E();
                        if ((i12 & 16) != 0) {
                            i13 &= -57345;
                        }
                        if ((i12 & 128) != 0) {
                            i13 &= -29360129;
                        }
                        z13 = z10;
                        h0Var3 = h0VarA0;
                        oiVarA = oiVar2;
                        closedFloatingPointRangeE = closedFloatingPointRange4;
                        i20 = i16;
                        z12 = true;
                        i19 = 131072;
                        function04 = function02;
                    }
                    h0Var3.i0();
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.Q(-1556183027, i13, -1, "androidx.compose.material.RangeSlider (Slider.kt:404)");
                    }
                    Object objR0 = h0Var3.r0();
                    h0.a aVar = androidx.compose.runtime.h0.f30440a;
                    if (objR0 == aVar.a()) {
                        objR0 = androidx.compose.foundation.interaction.i.a();
                        h0Var3.h0(objR0);
                    }
                    final androidx.compose.foundation.interaction.j jVar = (androidx.compose.foundation.interaction.j) objR0;
                    Object objR02 = h0Var3.r0();
                    if (objR02 == aVar.a()) {
                        objR02 = androidx.compose.foundation.interaction.i.a();
                        h0Var3.h0(objR02);
                    }
                    final androidx.compose.foundation.interaction.j jVar2 = (androidx.compose.foundation.interaction.j) objR02;
                    if (i20 < 0) {
                        throw new IllegalArgumentException("steps should be >= 0");
                    }
                    final androidx.compose.runtime.d9 d9VarW = androidx.compose.runtime.t8.w(function1, h0Var3, (i13 >> 3) & 14);
                    boolean z15 = (458752 & i13) == i19 ? z12 : false;
                    Object objR03 = h0Var3.r0();
                    if (z15 || objR03 == aVar.a()) {
                        objR03 = y0(i20);
                        h0Var3.h0(objR03);
                    }
                    final List list = (List) objR03;
                    androidx.compose.ui.g0 g0VarH = ec.h(g0Var2);
                    float f10 = f18436a;
                    final ClosedFloatingPointRange<Float> closedFloatingPointRange6 = closedFloatingPointRange3;
                    androidx.compose.runtime.h0 h0Var4 = h0Var3;
                    final ClosedFloatingPointRange<Float> closedFloatingPointRange7 = closedFloatingPointRangeE;
                    androidx.compose.foundation.layout.m0.d(androidx.compose.foundation.layout.u9.s(g0VarH, 4 * f10, f10 * 2, 0.0f, 0.0f, 12, null), null, false, androidx.compose.runtime.internal.a0.e(652589923, z12, new Function3() { // from class: androidx.compose.material.gj
                        @Override // kotlin.jvm.functions.Function3
                        public final Object r(Object obj, Object obj2, Object obj3) {
                            return oj.B(closedFloatingPointRange7, closedFloatingPointRange6, list, function04, d9VarW, jVar, jVar2, z13, i20, oiVarA, (androidx.compose.foundation.layout.n0) obj, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
                        }
                    }, h0Var4, 54), h0Var4, 3072, 6);
                    h0Var2 = h0Var4;
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.P();
                    }
                    g0Var3 = g0Var2;
                    closedFloatingPointRange5 = closedFloatingPointRange7;
                    function03 = function04;
                    z11 = z13;
                    i18 = i20;
                    oiVar3 = oiVarA;
                } else {
                    h0Var2 = h0VarA0;
                    h0Var2.E();
                    function03 = function02;
                    g0Var3 = g0Var2;
                    i18 = i16;
                    z11 = z10;
                    oiVar3 = oiVar2;
                    closedFloatingPointRange5 = closedFloatingPointRange4;
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.hj
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return oj.I(closedFloatingPointRange, function1, g0Var3, z11, closedFloatingPointRange5, i18, function03, oiVar3, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i13 |= 3072;
            if ((i11 & 24576) == 0) {
            }
            i15 = i12 & 32;
            if (i15 != 0) {
            }
            i17 = i12 & 64;
            if (i17 != 0) {
            }
            if ((i11 & 12582912) == 0) {
            }
            if (h0VarA0.r((i13 & 4793491) != 4793490, i13 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i14 = i12 & 8;
        if (i14 != 0) {
        }
        if ((i11 & 24576) == 0) {
        }
        i15 = i12 & 32;
        if (i15 != 0) {
        }
        i17 = i12 & 64;
        if (i17 != 0) {
        }
        if ((i11 & 12582912) == 0) {
        }
        if (h0VarA0.r((i13 & 4793491) != 4793490, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    @androidx.compose.runtime.internal.k0(endOffset = 23950, key = 652589923, startOffset = 18596)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit B(ClosedFloatingPointRange closedFloatingPointRange, final ClosedFloatingPointRange closedFloatingPointRange2, final List list, final Function0 function0, final androidx.compose.runtime.d9 d9Var, androidx.compose.foundation.interaction.j jVar, androidx.compose.foundation.interaction.j jVar2, boolean z10, int i10, oi oiVar, androidx.compose.foundation.layout.n0 n0Var, androidx.compose.runtime.h0 h0Var, int i11) {
        androidx.compose.foundation.layout.n0 n0Var2;
        int i12;
        final Ref.FloatRef floatRef;
        Object obj;
        final Ref.FloatRef floatRef2;
        androidx.compose.runtime.b5 b5Var;
        final androidx.compose.runtime.d9 d9Var2;
        final ClosedFloatingPointRange closedFloatingPointRange3 = closedFloatingPointRange;
        if ((i11 & 6) == 0) {
            n0Var2 = n0Var;
            i12 = i11 | (h0Var.M(n0Var2) ? 4 : 2);
        } else {
            n0Var2 = n0Var;
            i12 = i11;
        }
        if (h0Var.r((i12 & 19) != 18, i12 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(652589923, i12, -1, "androidx.compose.material.RangeSlider.<anonymous> (Slider.kt:418)");
            }
            boolean z11 = h0Var.f0(androidx.compose.ui.platform.o1.u()) == androidx.compose.ui.unit.x.Rtl;
            float fP = androidx.compose.ui.unit.c.p(n0Var2.j());
            Ref.FloatRef floatRef3 = new Ref.FloatRef();
            Ref.FloatRef floatRef4 = new Ref.FloatRef();
            androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0Var.f0(androidx.compose.ui.platform.o1.m());
            float f10 = f18436a;
            floatRef3.f108333a = fP - eVar.va(f10);
            floatRef4.f108333a = eVar.va(f10);
            Object objR0 = h0Var.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar.a()) {
                objR0 = androidx.compose.runtime.a6.b(G(closedFloatingPointRange3, floatRef4, floatRef3, ((Number) closedFloatingPointRange2.B()).floatValue()));
                h0Var.h0(objR0);
            }
            final androidx.compose.runtime.b5 b5Var2 = (androidx.compose.runtime.b5) objR0;
            Object objR02 = h0Var.r0();
            if (objR02 == aVar.a()) {
                objR02 = androidx.compose.runtime.a6.b(G(closedFloatingPointRange3, floatRef4, floatRef3, ((Number) closedFloatingPointRange2.e()).floatValue()));
                h0Var.h0(objR02);
            }
            final androidx.compose.runtime.b5 b5Var3 = (androidx.compose.runtime.b5) objR02;
            boolean zM = h0Var.M(closedFloatingPointRange3) | h0Var.R(floatRef4.f108333a) | h0Var.R(floatRef3.f108333a);
            Object objR03 = h0Var.r0();
            if (zM || objR03 == aVar.a()) {
                objR03 = new a(closedFloatingPointRange3, floatRef4, floatRef3);
                h0Var.h0(objR03);
            }
            x((Function1) ((KFunction) objR03), closedFloatingPointRange3, RangesKt.e(floatRef4.f108333a, floatRef3.f108333a), b5Var2, ((Number) closedFloatingPointRange2.B()).floatValue(), h0Var, 3072);
            boolean zM2 = h0Var.M(closedFloatingPointRange3) | h0Var.R(floatRef4.f108333a) | h0Var.R(floatRef3.f108333a);
            Object objR04 = h0Var.r0();
            if (zM2 || objR04 == aVar.a()) {
                objR04 = new b(closedFloatingPointRange3, floatRef4, floatRef3);
                h0Var.h0(objR04);
            }
            x((Function1) ((KFunction) objR04), closedFloatingPointRange3, RangesKt.e(floatRef4.f108333a, floatRef3.f108333a), b5Var3, ((Number) closedFloatingPointRange2.e()).floatValue(), h0Var, 3072);
            boolean z12 = z11;
            Object objR05 = h0Var.r0();
            if (objR05 == aVar.a()) {
                objR05 = androidx.compose.runtime.y1.o(EmptyCoroutineContext.f108033a, h0Var);
                h0Var.h0(objR05);
            }
            final kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) objR05;
            boolean zT0 = h0Var.t0(list) | h0Var.R(floatRef4.f108333a) | h0Var.R(floatRef3.f108333a) | h0Var.M(function0) | h0Var.t0(r0Var) | h0Var.M(d9Var) | h0Var.M(closedFloatingPointRange3);
            Object objR06 = h0Var.r0();
            if (zT0 || objR06 == aVar.a()) {
                floatRef = floatRef3;
                floatRef2 = floatRef4;
                obj = new Function1() { // from class: androidx.compose.material.vi
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return oj.C(b5Var2, b5Var3, list, floatRef2, floatRef, function0, r0Var, d9Var, closedFloatingPointRange3, ((Boolean) obj2).booleanValue());
                    }
                };
                b5Var = b5Var2;
                closedFloatingPointRange3 = closedFloatingPointRange3;
                h0Var.h0(obj);
            } else {
                obj = objR06;
                floatRef = floatRef3;
                floatRef2 = floatRef4;
                b5Var = b5Var2;
            }
            androidx.compose.runtime.d9 d9VarW = androidx.compose.runtime.t8.w((Function1) obj, h0Var, 0);
            boolean zM3 = h0Var.M(closedFloatingPointRange3) | h0Var.R(floatRef2.f108333a) | h0Var.R(floatRef.f108333a) | h0Var.M(closedFloatingPointRange2) | h0Var.M(d9Var);
            Object objR07 = h0Var.r0();
            if (zM3 || objR07 == aVar.a()) {
                final ClosedFloatingPointRange closedFloatingPointRange4 = closedFloatingPointRange3;
                final androidx.compose.runtime.b5 b5Var4 = b5Var;
                Object obj2 = new Function2() { // from class: androidx.compose.material.wi
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        return oj.D(b5Var4, b5Var3, closedFloatingPointRange2, floatRef2, floatRef, d9Var, closedFloatingPointRange4, ((Boolean) obj3).booleanValue(), ((Float) obj4).floatValue());
                    }
                };
                b5Var = b5Var4;
                d9Var2 = d9Var;
                h0Var.h0(obj2);
                objR07 = obj2;
            } else {
                d9Var2 = d9Var;
            }
            androidx.compose.runtime.d9 d9VarW2 = androidx.compose.runtime.t8.w((Function2) objR07, h0Var, 0);
            g0.a aVar2 = androidx.compose.ui.g0.O;
            Ref.FloatRef floatRef5 = floatRef2;
            Ref.FloatRef floatRef6 = floatRef;
            androidx.compose.ui.g0 g0VarN0 = n0(aVar2, jVar, jVar2, b5Var, b5Var3, z10, z12, fP, closedFloatingPointRange, d9VarW, d9VarW2);
            final float fH = RangesKt.H(((Number) closedFloatingPointRange2.B()).floatValue(), ((Number) closedFloatingPointRange.B()).floatValue(), ((Number) closedFloatingPointRange2.e()).floatValue());
            final float fH2 = RangesKt.H(((Number) closedFloatingPointRange2.e()).floatValue(), ((Number) closedFloatingPointRange2.B()).floatValue(), ((Number) closedFloatingPointRange.e()).floatValue());
            float fK0 = k0(((Number) closedFloatingPointRange.B()).floatValue(), ((Number) closedFloatingPointRange.e()).floatValue(), fH);
            float fK02 = k0(((Number) closedFloatingPointRange.B()).floatValue(), ((Number) closedFloatingPointRange.e()).floatValue(), fH2);
            float f11 = i10;
            int iFloor = (int) Math.floor(f11 * fK02);
            int iFloor2 = (int) Math.floor((1.0f - fK0) * f11);
            boolean zM4 = h0Var.M(d9Var2) | h0Var.R(fH2);
            Object objR08 = h0Var.r0();
            if (zM4 || objR08 == aVar.a()) {
                objR08 = new Function1() { // from class: androidx.compose.material.xi
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return oj.E(d9Var2, fH2, ((Float) obj3).floatValue());
                    }
                };
                h0Var.h0(objR08);
            }
            androidx.compose.ui.g0 g0VarR0 = r0(aVar2, fH, z10, (Function1) objR08, function0, RangesKt.e(((Number) closedFloatingPointRange.B()).floatValue(), fH2), iFloor);
            boolean zM5 = h0Var.M(d9Var2) | h0Var.R(fH);
            Object objR09 = h0Var.r0();
            if (zM5 || objR09 == aVar.a()) {
                objR09 = new Function1() { // from class: androidx.compose.material.yi
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return oj.F(d9Var2, fH, ((Float) obj3).floatValue());
                    }
                };
                h0Var.h0(objR09);
            }
            J(z10, fK0, fK02, list, oiVar, floatRef6.f108333a - floatRef5.f108333a, jVar, jVar2, g0VarN0, g0VarR0, r0(aVar2, fH2, z10, (Function1) objR09, function0, RangesKt.e(fH, ((Number) closedFloatingPointRange.e()).floatValue()), iFloor2), h0Var, 14155776, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(androidx.compose.runtime.b5 b5Var, androidx.compose.runtime.b5 b5Var2, List list, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, Function0 function0, kotlinx.coroutines.r0 r0Var, androidx.compose.runtime.d9 d9Var, ClosedFloatingPointRange closedFloatingPointRange, boolean z10) {
        float fD = (z10 ? b5Var : b5Var2).d();
        float fX0 = x0(fD, list, floatRef.f108333a, floatRef2.f108333a);
        if (fD != fX0) {
            kotlinx.coroutines.k.f(r0Var, null, null, new c(fD, fX0, function0, z10, b5Var, b5Var2, d9Var, floatRef, floatRef2, closedFloatingPointRange, null), 3, null);
            return Unit.f107790a;
        }
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit D(androidx.compose.runtime.b5 b5Var, androidx.compose.runtime.b5 b5Var2, ClosedFloatingPointRange closedFloatingPointRange, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, androidx.compose.runtime.d9 d9Var, ClosedFloatingPointRange closedFloatingPointRange2, boolean z10, float f10) {
        ClosedFloatingPointRange closedFloatingPointRangeE;
        if (z10) {
            b5Var.A(b5Var.d() + f10);
            b5Var2.A(G(closedFloatingPointRange2, floatRef, floatRef2, ((Number) closedFloatingPointRange.e()).floatValue()));
            float fD = b5Var2.d();
            closedFloatingPointRangeE = RangesKt.e(RangesKt.H(b5Var.d(), floatRef.f108333a, fD), fD);
        } else {
            b5Var2.A(b5Var2.d() + f10);
            b5Var.A(G(closedFloatingPointRange2, floatRef, floatRef2, ((Number) closedFloatingPointRange.B()).floatValue()));
            float fD2 = b5Var.d();
            closedFloatingPointRangeE = RangesKt.e(fD2, RangesKt.H(b5Var2.d(), fD2, floatRef2.f108333a));
        }
        ((Function1) d9Var.getValue()).invoke(H(floatRef, floatRef2, closedFloatingPointRange2, closedFloatingPointRangeE));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(androidx.compose.runtime.d9 d9Var, float f10, float f11) {
        ((Function1) d9Var.getValue()).invoke(RangesKt.e(f11, f10));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(androidx.compose.runtime.d9 d9Var, float f10, float f11) {
        ((Function1) d9Var.getValue()).invoke(RangesKt.e(f10, f11));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float G(ClosedFloatingPointRange<Float> closedFloatingPointRange, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, float f10) {
        return o0(closedFloatingPointRange.B().floatValue(), closedFloatingPointRange.e().floatValue(), f10, floatRef.f108333a, floatRef2.f108333a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ClosedFloatingPointRange<Float> H(Ref.FloatRef floatRef, Ref.FloatRef floatRef2, ClosedFloatingPointRange<Float> closedFloatingPointRange, ClosedFloatingPointRange<Float> closedFloatingPointRange2) {
        return p0(floatRef.f108333a, floatRef2.f108333a, closedFloatingPointRange2, closedFloatingPointRange.B().floatValue(), closedFloatingPointRange.e().floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I(ClosedFloatingPointRange closedFloatingPointRange, Function1 function1, androidx.compose.ui.g0 g0Var, boolean z10, ClosedFloatingPointRange closedFloatingPointRange2, int i10, Function0 function0, oi oiVar, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        A(closedFloatingPointRange, function1, g0Var, z10, closedFloatingPointRange2, i10, function0, oiVar, h0Var, androidx.compose.runtime.n6.a(i11 | 1), i12);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 32576, key = -278895713, startOffset = 30517)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    private static final void J(final boolean z10, final float f10, final float f11, final List<Float> list, final oi oiVar, final float f12, final androidx.compose.foundation.interaction.j jVar, final androidx.compose.foundation.interaction.j jVar2, final androidx.compose.ui.g0 g0Var, final androidx.compose.ui.g0 g0Var2, androidx.compose.ui.g0 g0Var3, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        List<Float> list2;
        int i13;
        final androidx.compose.ui.g0 g0Var4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-278895713);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.P(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.R(f10) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i12 |= h0VarA0.R(f11) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            list2 = list;
            i12 |= h0VarA0.t0(list2) ? 2048 : 1024;
        } else {
            list2 = list;
        }
        if ((i10 & 24576) == 0) {
            i12 |= h0VarA0.M(oiVar) ? 16384 : 8192;
        }
        if ((i10 & n.c.f61245m) == 0) {
            i12 |= h0VarA0.R(f12) ? 131072 : 65536;
        }
        if ((i10 & 1572864) == 0) {
            i12 |= h0VarA0.M(jVar) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i12 |= h0VarA0.M(jVar2) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i12 |= h0VarA0.M(g0Var) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
        }
        if ((i10 & 805306368) == 0) {
            i12 |= h0VarA0.M(g0Var2) ? 536870912 : 268435456;
        }
        if ((i11 & 6) == 0) {
            i13 = i11 | (h0VarA0.M(g0Var3) ? 4 : 2);
        } else {
            i13 = i11;
        }
        if (h0VarA0.r(((i12 & 306783379) == 306783378 && (i13 & 3) == 2) ? false : true, i12 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-278895713, i12, i13, "androidx.compose.material.RangeSliderImpl (Slider.kt:724)");
            }
            xk.f19830b.getClass();
            final String strA = yk.a(xk.f19836h, h0VarA0, 6);
            final String strA2 = yk.a(xk.f19837i, h0VarA0, 6);
            androidx.compose.ui.g0 g0VarW3 = g0Var.w3(f18443h);
            e.a aVar = androidx.compose.ui.e.f31990a;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(aVar.C(), false);
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarW3);
            g.a aVar2 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
            if (h0VarA0.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0VarA0.A();
            if (h0VarA0.Y()) {
                h0VarA0.z0(function0B);
            } else {
                h0VarA0.v();
            }
            Function2 function2A = n.a(aVar2, h0VarA0, f1VarK, h0VarA0, z0VarU);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                o.a(iJ, h0VarA0, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar2.g());
            androidx.compose.foundation.layout.i0 i0Var = androidx.compose.foundation.layout.i0.f10045a;
            androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m());
            float fVa = eVar.va(f18440e);
            float f13 = f18436a;
            float fVa2 = eVar.va(f13);
            float fK4 = eVar.K4(f12);
            float f14 = f13 * 2;
            float f15 = fK4 * f10;
            float f16 = fK4 * f11;
            g0.a aVar3 = androidx.compose.ui.g0.O;
            androidx.compose.ui.g0 g0VarF = androidx.compose.foundation.layout.u9.f(i0Var.c(aVar3, aVar.o()), 0.0f, 1, null);
            int i14 = i12 >> 9;
            int i15 = i12 << 6;
            int i16 = i12;
            Y(g0VarF, oiVar, z10, f10, f11, list2, fVa2, fVa, h0VarA0, (i15 & 896) | (i14 & org.objectweb.asm.w.Y1) | (i15 & 7168) | (i15 & 57344) | (i15 & org.objectweb.asm.w.f117652d));
            h0VarA0 = h0VarA0;
            boolean zM = h0VarA0.M(strA);
            Object objR0 = h0VarA0.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function1() { // from class: androidx.compose.material.jj
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return oj.n(strA, (androidx.compose.ui.semantics.k0) obj);
                    }
                };
                h0VarA0.h0(objR0);
            }
            androidx.compose.ui.g0 g0VarW32 = androidx.compose.foundation.b3.b(androidx.compose.ui.semantics.y.e(aVar3, true, (Function1) objR0), true, jVar).w3(g0Var2);
            int i17 = i16 & 57344;
            int i18 = (i16 << 15) & org.objectweb.asm.w.f117652d;
            W(i0Var, g0VarW32, f15, jVar, oiVar, z10, f14, h0VarA0, (i14 & 7168) | 1572870 | i17 | i18);
            boolean zM2 = h0VarA0.M(strA2);
            Object objR02 = h0VarA0.r0();
            if (zM2 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                objR02 = new Function1() { // from class: androidx.compose.material.kj
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return oj.j(strA2, (androidx.compose.ui.semantics.k0) obj);
                    }
                };
                h0VarA0.h0(objR02);
            }
            g0Var4 = g0Var3;
            W(i0Var, androidx.compose.foundation.b3.b(androidx.compose.ui.semantics.y.e(aVar3, true, (Function1) objR02), true, jVar2).w3(g0Var4), f16, jVar2, oiVar, z10, f14, h0VarA0, ((i16 >> 12) & 7168) | 1572870 | i17 | i18);
            h0VarA0.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            g0Var4 = g0Var3;
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.lj
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return oj.M(z10, f10, f11, list, oiVar, f12, jVar, jVar2, g0Var, g0Var2, g0Var4, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final Unit K(String str, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.D1(k0Var, str);
        return Unit.f107790a;
    }

    private static final Unit L(String str, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.D1(k0Var, str);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit M(boolean z10, float f10, float f11, List list, oi oiVar, float f12, androidx.compose.foundation.interaction.j jVar, androidx.compose.foundation.interaction.j jVar2, androidx.compose.ui.g0 g0Var, androidx.compose.ui.g0 g0Var2, androidx.compose.ui.g0 g0Var3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        J(z10, f10, f11, list, oiVar, f12, jVar, jVar2, g0Var, g0Var2, g0Var3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11));
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:168:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0114  */
    @androidx.compose.runtime.internal.k0(endOffset = 12217, key = -1962335196, startOffset = 7497)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void N(final float f10, @qd.l final Function1<? super Float, Unit> function1, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, @qd.m ClosedFloatingPointRange<Float> closedFloatingPointRange, @androidx.annotation.g0(from = 0) int i10, @qd.m Function0<Unit> function0, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m oi oiVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        float f11;
        int i13;
        androidx.compose.ui.g0 g0Var2;
        int i14;
        boolean z11;
        ClosedFloatingPointRange<Float> closedFloatingPointRange2;
        int i15;
        int i16;
        int i17;
        Function0<Unit> function02;
        int i18;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.foundation.interaction.j jVar2;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z12;
        final Function0<Unit> function03;
        final int i19;
        final oi oiVar2;
        androidx.compose.runtime.o7 o7VarC0;
        ClosedFloatingPointRange<Float> closedFloatingPointRangeE;
        int i20;
        androidx.compose.runtime.h0 h0Var3;
        int i21;
        boolean z13;
        final oi oiVarA;
        boolean z14;
        androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1962335196);
        if ((i11 & 6) == 0) {
            f11 = f10;
            i13 = (h0VarA0.R(f11) ? 4 : 2) | i11;
        } else {
            f11 = f10;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= h0VarA0.t0(function1) ? 32 : 16;
        }
        int i22 = i12 & 4;
        if (i22 != 0) {
            i13 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i14 = i12 & 8;
            if (i14 == 0) {
                i13 |= 3072;
            } else {
                if ((i11 & 3072) == 0) {
                    z11 = z10;
                    i13 |= h0VarA0.P(z11) ? 2048 : 1024;
                }
                if ((i11 & 24576) == 0) {
                    if ((i12 & 16) == 0) {
                        closedFloatingPointRange2 = closedFloatingPointRange;
                        int i23 = h0VarA0.M(closedFloatingPointRange2) ? 16384 : 8192;
                        i13 |= i23;
                    } else {
                        closedFloatingPointRange2 = closedFloatingPointRange;
                    }
                    i13 |= i23;
                } else {
                    closedFloatingPointRange2 = closedFloatingPointRange;
                }
                i15 = i12 & 32;
                if (i15 == 0) {
                    if ((196608 & i11) == 0) {
                        i16 = i10;
                        i13 |= h0VarA0.T(i16) ? 131072 : 65536;
                    }
                    i17 = i12 & 64;
                    if (i17 == 0) {
                        i13 |= 1572864;
                        function02 = function0;
                    } else {
                        function02 = function0;
                        if ((i11 & 1572864) == 0) {
                            i13 |= h0VarA0.t0(function02) ? 1048576 : 524288;
                        }
                    }
                    i18 = i12 & 128;
                    if (i18 == 0) {
                        i13 |= 12582912;
                    } else if ((i11 & 12582912) == 0) {
                        i13 |= h0VarA0.M(jVar) ? 8388608 : 4194304;
                    }
                    if ((i11 & 100663296) == 0) {
                        i13 |= ((i12 & 256) == 0 && h0VarA0.M(oiVar)) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                    }
                    if (h0VarA0.r((i13 & 38347923) == 38347922, i13 & 1)) {
                        h0Var2 = h0VarA0;
                        h0Var2.E();
                        jVar2 = jVar;
                        g0Var3 = g0Var2;
                        z12 = z11;
                        function03 = function02;
                        i19 = i16;
                        oiVar2 = oiVar;
                    } else {
                        h0VarA0.u0();
                        if ((i11 & 1) == 0 || h0VarA0.H()) {
                            if (i22 != 0) {
                                g0Var2 = androidx.compose.ui.g0.O;
                            }
                            if (i14 != 0) {
                                z11 = true;
                            }
                            if ((i12 & 16) != 0) {
                                closedFloatingPointRangeE = RangesKt.e(0.0f, 1.0f);
                                i13 &= -57345;
                            } else {
                                closedFloatingPointRangeE = closedFloatingPointRange2;
                            }
                            i20 = i15 != 0 ? 0 : i16;
                            Function0<Unit> function04 = i17 != 0 ? null : function02;
                            jVar2 = i18 == 0 ? jVar : null;
                            if ((i12 & 256) != 0) {
                                z13 = true;
                                i21 = 131072;
                                h0Var3 = h0VarA0;
                                i13 &= -234881025;
                                z14 = z11;
                                oiVarA = pi.f18661a.a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, h0VarA0, 0, 6, 1023);
                                function02 = function04;
                                closedFloatingPointRange2 = closedFloatingPointRangeE;
                            } else {
                                h0Var3 = h0VarA0;
                                i21 = 131072;
                                z13 = true;
                                oiVarA = oiVar;
                                closedFloatingPointRange2 = closedFloatingPointRangeE;
                                z14 = z11;
                                function02 = function04;
                            }
                        } else {
                            h0VarA0.E();
                            if ((i12 & 16) != 0) {
                                i13 &= -57345;
                            }
                            if ((i12 & 256) != 0) {
                                i13 &= -234881025;
                            }
                            jVar2 = jVar;
                            oiVarA = oiVar;
                            h0Var3 = h0VarA0;
                            z14 = z11;
                            i20 = i16;
                            i21 = 131072;
                            z13 = true;
                        }
                        h0Var3.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(-1962335196, i13, -1, "androidx.compose.material.Slider (Slider.kt:164)");
                        }
                        if (jVar2 == null) {
                            h0Var3.N(-1127489737);
                            Object objR0 = h0Var3.r0();
                            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR0 = androidx.compose.foundation.interaction.i.a();
                                h0Var3.h0(objR0);
                            }
                            jVar3 = (androidx.compose.foundation.interaction.j) objR0;
                            h0Var3.J();
                        } else {
                            h0Var3.N(-313465952);
                            h0Var3.J();
                            jVar3 = jVar2;
                        }
                        if (i20 < 0) {
                            throw new IllegalArgumentException("steps should be >= 0");
                        }
                        final androidx.compose.runtime.d9 d9VarW = androidx.compose.runtime.t8.w(function1, h0Var3, (i13 >> 3) & 14);
                        androidx.compose.runtime.d9 d9VarW2 = androidx.compose.runtime.t8.w(function02, h0Var3, (i13 >> 18) & 14);
                        boolean z15 = (i13 & org.objectweb.asm.w.f117652d) == i21 ? z13 : false;
                        Object objR02 = h0Var3.r0();
                        if (z15 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                            objR02 = y0(i20);
                            h0Var3.h0(objR02);
                        }
                        final List list = (List) objR02;
                        androidx.compose.ui.g0 g0VarH = ec.h(g0Var2);
                        float f12 = f18436a * 2;
                        final Function0<Unit> function05 = function02;
                        final boolean z16 = z14;
                        androidx.compose.ui.g0 g0VarB = androidx.compose.foundation.b3.b(r0(androidx.compose.foundation.layout.u9.s(g0VarH, f12, f12, 0.0f, 0.0f, 12, null), f11, z16, function1, function05, closedFloatingPointRange2, i20), z16, jVar3);
                        int i24 = i20;
                        final ClosedFloatingPointRange<Float> closedFloatingPointRange3 = closedFloatingPointRange2;
                        i19 = i24;
                        final androidx.compose.foundation.interaction.j jVar4 = jVar3;
                        androidx.compose.runtime.h0 h0Var4 = h0Var3;
                        closedFloatingPointRange2 = closedFloatingPointRange3;
                        androidx.compose.foundation.layout.m0.d(q0(g0VarB, z16, i24, closedFloatingPointRange3, f10, h0Var3.f0(androidx.compose.ui.platform.o1.u()) == androidx.compose.ui.unit.x.Rtl, d9VarW, d9VarW2), null, false, androidx.compose.runtime.internal.a0.e(2085116814, true, new Function3() { // from class: androidx.compose.material.ri
                            @Override // kotlin.jvm.functions.Function3
                            public final Object r(Object obj, Object obj2, Object obj3) {
                                return oj.O(closedFloatingPointRange3, f10, list, function05, jVar4, z16, oiVarA, d9VarW, (androidx.compose.foundation.layout.n0) obj, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
                            }
                        }, h0Var4, 54), h0Var4, 3072, 6);
                        h0Var2 = h0Var4;
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        z12 = z16;
                        g0Var3 = g0Var2;
                        function03 = function05;
                        oiVar2 = oiVarA;
                    }
                    final ClosedFloatingPointRange<Float> closedFloatingPointRange4 = closedFloatingPointRange2;
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.cj
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return oj.T(f10, function1, g0Var3, z12, closedFloatingPointRange4, i19, function03, jVar2, oiVar2, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i13 |= n.c.f61245m;
                i16 = i10;
                i17 = i12 & 64;
                if (i17 == 0) {
                }
                i18 = i12 & 128;
                if (i18 == 0) {
                }
                if ((i11 & 100663296) == 0) {
                }
                if (h0VarA0.r((i13 & 38347923) == 38347922, i13 & 1)) {
                }
                final ClosedFloatingPointRange closedFloatingPointRange42 = closedFloatingPointRange2;
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            z11 = z10;
            if ((i11 & 24576) == 0) {
            }
            i15 = i12 & 32;
            if (i15 == 0) {
            }
            i16 = i10;
            i17 = i12 & 64;
            if (i17 == 0) {
            }
            i18 = i12 & 128;
            if (i18 == 0) {
            }
            if ((i11 & 100663296) == 0) {
            }
            if (h0VarA0.r((i13 & 38347923) == 38347922, i13 & 1)) {
            }
            final ClosedFloatingPointRange closedFloatingPointRange422 = closedFloatingPointRange2;
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i14 = i12 & 8;
        if (i14 == 0) {
        }
        z11 = z10;
        if ((i11 & 24576) == 0) {
        }
        i15 = i12 & 32;
        if (i15 == 0) {
        }
        i16 = i10;
        i17 = i12 & 64;
        if (i17 == 0) {
        }
        i18 = i12 & 128;
        if (i18 == 0) {
        }
        if ((i11 & 100663296) == 0) {
        }
        if (h0VarA0.r((i13 & 38347923) == 38347922, i13 & 1)) {
        }
        final ClosedFloatingPointRange closedFloatingPointRange4222 = closedFloatingPointRange2;
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    @androidx.compose.runtime.internal.k0(endOffset = 12215, key = 2085116814, startOffset = 9014)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit O(final ClosedFloatingPointRange closedFloatingPointRange, float f10, final List list, final Function0 function0, androidx.compose.foundation.interaction.j jVar, boolean z10, oi oiVar, final androidx.compose.runtime.d9 d9Var, androidx.compose.foundation.layout.n0 n0Var, androidx.compose.runtime.h0 h0Var, int i10) {
        androidx.compose.foundation.layout.n0 n0Var2;
        int i11;
        Ref.FloatRef floatRef;
        Ref.FloatRef floatRef2;
        Object obj;
        final Ref.FloatRef floatRef3;
        final Ref.FloatRef floatRef4;
        androidx.compose.runtime.h0 h0Var2;
        if ((i10 & 6) == 0) {
            n0Var2 = n0Var;
            i11 = i10 | (h0Var.M(n0Var2) ? 4 : 2);
        } else {
            n0Var2 = n0Var;
            i11 = i10;
        }
        if (h0Var.r((i11 & 19) != 18, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(2085116814, i11, -1, "androidx.compose.material.Slider.<anonymous> (Slider.kt:195)");
            }
            boolean z11 = h0Var.f0(androidx.compose.ui.platform.o1.u()) == androidx.compose.ui.unit.x.Rtl;
            float fP = androidx.compose.ui.unit.c.p(n0Var2.j());
            final Ref.FloatRef floatRef5 = new Ref.FloatRef();
            final Ref.FloatRef floatRef6 = new Ref.FloatRef();
            androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0Var.f0(androidx.compose.ui.platform.o1.m());
            float f11 = f18436a;
            floatRef5.f108333a = Math.max(fP - eVar.va(f11), 0.0f);
            floatRef6.f108333a = Math.min(eVar.va(f11), floatRef5.f108333a);
            Object objR0 = h0Var.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar.a()) {
                objR0 = androidx.compose.runtime.y1.o(EmptyCoroutineContext.f108033a, h0Var);
                h0Var.h0(objR0);
            }
            final kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) objR0;
            Object objR02 = h0Var.r0();
            if (objR02 == aVar.a()) {
                objR02 = androidx.compose.runtime.a6.b(R(closedFloatingPointRange, floatRef6, floatRef5, f10));
                h0Var.h0(objR02);
            }
            final androidx.compose.runtime.b5 b5Var = (androidx.compose.runtime.b5) objR02;
            Object objR03 = h0Var.r0();
            if (objR03 == aVar.a()) {
                objR03 = androidx.compose.runtime.a6.b(0.0f);
                h0Var.h0(objR03);
            }
            final androidx.compose.runtime.b5 b5Var2 = (androidx.compose.runtime.b5) objR03;
            boolean zR = h0Var.R(floatRef6.f108333a) | h0Var.R(floatRef5.f108333a) | h0Var.M(closedFloatingPointRange);
            Object objR04 = h0Var.r0();
            if (zR || objR04 == aVar.a()) {
                floatRef = floatRef6;
                floatRef2 = floatRef5;
                qi qiVar = new qi(new Function1() { // from class: androidx.compose.material.bj
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return oj.P(b5Var, b5Var2, floatRef6, floatRef5, d9Var, closedFloatingPointRange, ((Float) obj2).floatValue());
                    }
                });
                h0Var.h0(qiVar);
                objR04 = qiVar;
            } else {
                floatRef = floatRef6;
                floatRef2 = floatRef5;
            }
            final qi qiVar2 = (qi) objR04;
            boolean zM = h0Var.M(closedFloatingPointRange) | h0Var.R(floatRef.f108333a) | h0Var.R(floatRef2.f108333a);
            Object objR05 = h0Var.r0();
            if (zM || objR05 == aVar.a()) {
                objR05 = new d(closedFloatingPointRange, floatRef, floatRef2);
                h0Var.h0(objR05);
            }
            x((Function1) ((KFunction) objR05), closedFloatingPointRange, RangesKt.e(floatRef.f108333a, floatRef2.f108333a), b5Var, f10, h0Var, 3072);
            boolean zT0 = h0Var.t0(list) | h0Var.R(floatRef.f108333a) | h0Var.R(floatRef2.f108333a) | h0Var.t0(r0Var) | h0Var.t0(qiVar2) | h0Var.M(function0);
            Object objR06 = h0Var.r0();
            if (zT0 || objR06 == aVar.a()) {
                floatRef3 = floatRef2;
                floatRef4 = floatRef;
                h0Var2 = h0Var;
                obj = new Function1() { // from class: androidx.compose.material.dj
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return oj.Q(b5Var, list, floatRef4, floatRef3, r0Var, qiVar2, function0, ((Float) obj2).floatValue());
                    }
                };
                h0Var2.h0(obj);
            } else {
                h0Var2 = h0Var;
                obj = objR06;
                floatRef3 = floatRef2;
                floatRef4 = floatRef;
            }
            androidx.compose.runtime.d9 d9VarW = androidx.compose.runtime.t8.w((Function1) obj, h0Var2, 0);
            g0.a aVar2 = androidx.compose.ui.g0.O;
            androidx.compose.ui.g0 g0VarV0 = v0(aVar2, qiVar2, jVar, fP, z11, b5Var, d9VarW, b5Var2, z10);
            androidx.compose.foundation.gestures.u3 u3Var = androidx.compose.foundation.gestures.u3.Horizontal;
            boolean zH = qiVar2.h();
            boolean zM2 = h0Var.M(d9VarW);
            Object objR07 = h0Var.r0();
            if (zM2 || objR07 == aVar.a()) {
                objR07 = new e(d9VarW, null);
                h0Var.h0(objR07);
            }
            U(z10, k0(((Number) closedFloatingPointRange.B()).floatValue(), ((Number) closedFloatingPointRange.e()).floatValue(), RangesKt.H(f10, ((Number) closedFloatingPointRange.B()).floatValue(), ((Number) closedFloatingPointRange.e()).floatValue())), list, oiVar, floatRef3.f108333a - floatRef4.f108333a, jVar, g0VarV0.w3(androidx.compose.foundation.gestures.u2.g(aVar2, qiVar2, u3Var, z10, jVar, zH, null, (Function3) objR07, z11, 32, null)), h0Var, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit P(androidx.compose.runtime.b5 b5Var, androidx.compose.runtime.b5 b5Var2, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, androidx.compose.runtime.d9 d9Var, ClosedFloatingPointRange closedFloatingPointRange, float f10) {
        b5Var.A(b5Var2.d() + b5Var.d() + f10);
        b5Var2.A(0.0f);
        ((Function1) d9Var.getValue()).invoke(Float.valueOf(S(floatRef, floatRef2, closedFloatingPointRange, RangesKt.H(b5Var.d(), floatRef.f108333a, floatRef2.f108333a))));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Q(androidx.compose.runtime.b5 b5Var, List list, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, kotlinx.coroutines.r0 r0Var, qi qiVar, Function0 function0, float f10) {
        float fD = b5Var.d();
        float fX0 = x0(fD, list, floatRef.f108333a, floatRef2.f108333a);
        if (fD != fX0) {
            kotlinx.coroutines.k.f(r0Var, null, null, new f(qiVar, fD, fX0, f10, function0, null), 3, null);
        } else if (!qiVar.h() && function0 != null) {
            function0.invoke();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float R(ClosedFloatingPointRange<Float> closedFloatingPointRange, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, float f10) {
        return o0(closedFloatingPointRange.B().floatValue(), closedFloatingPointRange.e().floatValue(), f10, floatRef.f108333a, floatRef2.f108333a);
    }

    private static final float S(Ref.FloatRef floatRef, Ref.FloatRef floatRef2, ClosedFloatingPointRange<Float> closedFloatingPointRange, float f10) {
        return o0(floatRef.f108333a, floatRef2.f108333a, f10, closedFloatingPointRange.B().floatValue(), closedFloatingPointRange.e().floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T(float f10, Function1 function1, androidx.compose.ui.g0 g0Var, boolean z10, ClosedFloatingPointRange closedFloatingPointRange, int i10, Function0 function0, androidx.compose.foundation.interaction.j jVar, oi oiVar, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        N(f10, function1, g0Var, z10, closedFloatingPointRange, i10, function0, jVar, oiVar, h0Var, androidx.compose.runtime.n6.a(i11 | 1), i12);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 30495, key = 1679682785, startOffset = 29556)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    private static final void U(final boolean z10, final float f10, final List<Float> list, final oi oiVar, final float f11, final androidx.compose.foundation.interaction.j jVar, final androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        List<Float> list2;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1679682785);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.P(z10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.R(f10) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            list2 = list;
            i11 |= h0VarA0.t0(list2) ? 256 : 128;
        } else {
            list2 = list;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.M(oiVar) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= h0VarA0.R(f11) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= h0VarA0.M(jVar) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i11 |= h0VarA0.M(g0Var) ? 1048576 : 524288;
        }
        int i12 = i11;
        if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1679682785, i12, -1, "androidx.compose.material.SliderImpl (Slider.kt:683)");
            }
            androidx.compose.ui.g0 g0VarW3 = g0Var.w3(f18443h);
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarW3);
            g.a aVar = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar.b();
            if (h0VarA0.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0VarA0.A();
            if (h0VarA0.Y()) {
                h0VarA0.z0(function0B);
            } else {
                h0VarA0.v();
            }
            Function2 function2A = n.a(aVar, h0VarA0, f1VarK, h0VarA0, z0VarU);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                o.a(iJ, h0VarA0, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar.g());
            androidx.compose.foundation.layout.i0 i0Var = androidx.compose.foundation.layout.i0.f10045a;
            androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m());
            float fVa = eVar.va(f18440e);
            float f12 = f18436a;
            float fVa2 = eVar.va(f12);
            float f13 = f12 * 2;
            float fK4 = eVar.K4(f11) * f10;
            g0.a aVar2 = androidx.compose.ui.g0.O;
            int i13 = i12 >> 6;
            int i14 = i12 << 9;
            Y(androidx.compose.foundation.layout.u9.f(aVar2, 0.0f, 1, null), oiVar, z10, 0.0f, f10, list2, fVa2, fVa, h0VarA0, (i14 & org.objectweb.asm.w.f117652d) | (i13 & org.objectweb.asm.w.Y1) | 3078 | ((i12 << 6) & 896) | (i14 & 57344));
            W(i0Var, aVar2, fK4, jVar, oiVar, z10, f13, h0VarA0, (i13 & 7168) | 1572918 | ((i12 << 3) & 57344) | ((i12 << 15) & org.objectweb.asm.w.f117652d));
            h0VarA0.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.ej
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return oj.V(z10, f10, list, oiVar, f11, jVar, g0Var, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V(boolean z10, float f10, List list, oi oiVar, float f11, androidx.compose.foundation.interaction.j jVar, androidx.compose.ui.g0 g0Var, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        U(z10, f10, list, oiVar, f11, jVar, g0Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 34329, key = 428907178, startOffset = 32598)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    private static final void W(final androidx.compose.foundation.layout.h0 h0Var, final androidx.compose.ui.g0 g0Var, final float f10, final androidx.compose.foundation.interaction.j jVar, final oi oiVar, final boolean z10, final float f11, androidx.compose.runtime.h0 h0Var2, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var2.a0(428907178);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(h0Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.M(g0Var) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.R(f10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.M(jVar) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= h0VarA0.M(oiVar) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= h0VarA0.P(z10) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i11 |= h0VarA0.R(f11) ? 1048576 : 524288;
        }
        if (h0VarA0.r((599187 & i11) != 599186, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(428907178, i11, -1, "androidx.compose.material.SliderThumb (Slider.kt:787)");
            }
            androidx.compose.ui.g0 g0VarW = androidx.compose.foundation.layout.d8.w(androidx.compose.ui.g0.O, f10, 0.0f, 0.0f, 0.0f, 14, null);
            e.a aVar = androidx.compose.ui.e.f31990a;
            androidx.compose.ui.g0 g0VarC = h0Var.c(g0VarW, aVar.o());
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(aVar.C(), false);
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarC);
            g.a aVar2 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
            if (h0VarA0.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0VarA0.A();
            if (h0VarA0.Y()) {
                h0VarA0.z0(function0B);
            } else {
                h0VarA0.v();
            }
            Function2 function2A = n.a(aVar2, h0VarA0, f1VarK, h0VarA0, z0VarU);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                o.a(iJ, h0VarA0, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar2.g());
            Object objR0 = h0VarA0.r0();
            h0.a aVar3 = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar3.a()) {
                objR0 = new SnapshotStateList();
                h0VarA0.h0(objR0);
            }
            SnapshotStateList snapshotStateList = (SnapshotStateList) objR0;
            boolean z11 = (i11 & 7168) == 2048;
            Object objR02 = h0VarA0.r0();
            if (z11 || objR02 == aVar3.a()) {
                objR02 = new g(jVar, snapshotStateList, null);
                h0VarA0.h0(objR02);
            }
            int i12 = i11 >> 9;
            androidx.compose.runtime.y1.i(jVar, (Function2) objR02, h0VarA0, i12 & 14);
            float f12 = !snapshotStateList.isEmpty() ? f18439d : f18438c;
            androidx.compose.ui.g0 g0VarB = androidx.compose.foundation.q3.b(androidx.compose.foundation.a4.e(androidx.compose.foundation.layout.u9.y(g0Var, f11, f11), jVar, jh.h(false, f18437b, 0L, 4, null)), jVar, false, 2, null);
            if (!z10) {
                f12 = 0;
            }
            androidx.compose.foundation.layout.x9.a(androidx.compose.foundation.y.c(androidx.compose.ui.draw.f0.h(g0VarB, f12, androidx.compose.foundation.shape.o.k(), false, 0L, 0L, 24, null), ((androidx.compose.ui.graphics.h2) oiVar.c(z10, h0VarA0, ((i11 >> 15) & 14) | (i12 & org.objectweb.asm.w.Y1)).getValue()).M(), androidx.compose.foundation.shape.o.k()), h0VarA0, 0);
            h0VarA0.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.ij
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return oj.X(h0Var, g0Var, f10, jVar, oiVar, z10, f11, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit X(androidx.compose.foundation.layout.h0 h0Var, androidx.compose.ui.g0 g0Var, float f10, androidx.compose.foundation.interaction.j jVar, oi oiVar, boolean z10, float f11, int i10, androidx.compose.runtime.h0 h0Var2, int i11) {
        W(h0Var, g0Var, f10, jVar, oiVar, z10, f11, h0Var2, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 36349, key = 1833126050, startOffset = 34351)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    private static final void Y(final androidx.compose.ui.g0 g0Var, final oi oiVar, final boolean z10, final float f10, final float f11, final List<Float> list, final float f12, final float f13, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        float f14;
        float f15;
        int i12;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1833126050);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.M(oiVar) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.P(z10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.R(f10) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            f14 = f11;
            i11 |= h0VarA0.R(f14) ? 16384 : 8192;
        } else {
            f14 = f11;
        }
        if ((196608 & i10) == 0) {
            i11 |= h0VarA0.t0(list) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            f15 = f12;
            i11 |= h0VarA0.R(f15) ? 1048576 : 524288;
        } else {
            f15 = f12;
        }
        if ((12582912 & i10) == 0) {
            i11 |= h0VarA0.R(f13) ? 8388608 : 4194304;
        }
        if (h0VarA0.r((i11 & 4793491) != 4793490, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1833126050, i11, -1, "androidx.compose.material.Track (Slider.kt:833)");
            }
            int i13 = ((i11 >> 6) & 14) | 48 | ((i11 << 3) & 896);
            final androidx.compose.runtime.d9 d9VarA = oiVar.a(z10, false, h0VarA0, i13);
            final androidx.compose.runtime.d9 d9VarA2 = oiVar.a(z10, true, h0VarA0, i13);
            final androidx.compose.runtime.d9 d9VarB = oiVar.b(z10, false, h0VarA0, i13);
            final androidx.compose.runtime.d9 d9VarB2 = oiVar.b(z10, true, h0VarA0, i13);
            boolean zM = ((i11 & 3670016) == 1048576) | h0VarA0.M(d9VarA) | ((29360128 & i11) == 8388608) | ((57344 & i11) == 16384) | ((i11 & 7168) == 2048) | h0VarA0.M(d9VarA2) | h0VarA0.t0(list) | h0VarA0.M(d9VarB) | h0VarA0.M(d9VarB2);
            Object objR0 = h0VarA0.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                i12 = i11;
                final float f16 = f15;
                final float f17 = f14;
                Object obj = new Function1() { // from class: androidx.compose.material.mj
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return oj.Z(f16, d9VarA, f13, f17, f10, d9VarA2, list, d9VarB, d9VarB2, (androidx.compose.ui.graphics.drawscope.f) obj2);
                    }
                };
                h0VarA0.h0(obj);
                objR0 = obj;
            } else {
                i12 = i11;
            }
            androidx.compose.foundation.q1.e(g0Var, (Function1) objR0, h0VarA0, i12 & 14);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.nj
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return oj.a0(g0Var, oiVar, z10, f10, f11, list, f12, f13, i10, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Z(float f10, androidx.compose.runtime.d9 d9Var, float f11, float f12, float f13, androidx.compose.runtime.d9 d9Var2, List list, androidx.compose.runtime.d9 d9Var3, androidx.compose.runtime.d9 d9Var4, androidx.compose.ui.graphics.drawscope.f fVar) {
        boolean z10 = fVar.getLayoutDirection() == androidx.compose.ui.unit.x.Rtl;
        long j10 = 4294967295L;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.d0() & 4294967295L)))) & 4294967295L);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (fVar.e() >> 32)) - f10;
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.d0() & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32);
        long j11 = z10 ? jFloatToRawIntBits2 : jFloatToRawIntBits;
        long j12 = z10 ? jFloatToRawIntBits : jFloatToRawIntBits2;
        long jM = ((androidx.compose.ui.graphics.h2) d9Var.getValue()).M();
        androidx.compose.ui.graphics.n5.f32807b.getClass();
        androidx.compose.ui.graphics.drawscope.f.Y2(fVar, jM, j11, j12, f11, androidx.compose.ui.graphics.n5.f32809d, null, 0.0f, null, 0, g4.b.f96925h, null);
        long j13 = j12;
        int i10 = (int) (j11 >> 32);
        int i11 = (int) (j13 >> 32);
        androidx.compose.ui.graphics.drawscope.f.Y2(fVar, ((androidx.compose.ui.graphics.h2) d9Var2.getValue()).M(), (((long) Float.floatToRawIntBits(((Float.intBitsToFloat(i11) - Float.intBitsToFloat(i10)) * f13) + Float.intBitsToFloat(i10))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.d0() & 4294967295L)))) & 4294967295L), (((long) Float.floatToRawIntBits(((Float.intBitsToFloat(i11) - Float.intBitsToFloat(i10)) * f12) + Float.intBitsToFloat(i10))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.d0() & 4294967295L)))) & 4294967295L), f11, androidx.compose.ui.graphics.n5.f32809d, null, 0.0f, null, 0, g4.b.f96925h, null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            float fFloatValue = ((Number) obj).floatValue();
            Boolean boolValueOf = Boolean.valueOf(fFloatValue > f12 || fFloatValue < f13);
            Object arrayList = linkedHashMap.get(boolValueOf);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(boolValueOf, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            boolean zBooleanValue = ((Boolean) entry.getKey()).booleanValue();
            List list2 = (List) entry.getValue();
            ArrayList arrayList2 = new ArrayList(list2.size());
            int size = list2.size();
            int i12 = 0;
            while (i12 < size) {
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (o0.h.h(j11, j13, ((Number) list2.get(i12)).floatValue()) >> 32));
                long j14 = j10;
                arrayList2.add(o0.g.d((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.d0() & j14)))) & j14) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32)));
                i12++;
                j10 = j14;
            }
            long j15 = j10;
            androidx.compose.ui.graphics.s4.f32897b.getClass();
            int i13 = androidx.compose.ui.graphics.s4.f32898c;
            long jM2 = ((androidx.compose.ui.graphics.h2) (zBooleanValue ? d9Var3 : d9Var4).getValue()).M();
            androidx.compose.ui.graphics.n5.f32807b.getClass();
            androidx.compose.ui.graphics.drawscope.f.P4(fVar, arrayList2, i13, jM2, f11, androidx.compose.ui.graphics.n5.f32809d, null, 0.0f, null, 0, g4.b.f96925h, null);
            j10 = j15;
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit a0(androidx.compose.ui.g0 g0Var, oi oiVar, boolean z10, float f10, float f11, List list, float f12, float f13, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        Y(g0Var, oiVar, z10, f10, f11, list, f12, f13, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object h0(androidx.compose.foundation.gestures.x2 x2Var, float f10, float f11, float f12, Continuation<? super Unit> continuation) {
        Object objC = androidx.compose.foundation.gestures.x2.c(x2Var, null, new h(f10, f11, f12, null), continuation, 1, null);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object i0(androidx.compose.ui.input.pointer.c cVar, long j10, int i10, Continuation<? super Pair<androidx.compose.ui.input.pointer.f0, Float>> continuation) {
        i iVar;
        Ref.FloatRef floatRef;
        if (continuation instanceof i) {
            iVar = (i) continuation;
            int i11 = iVar.f18485c;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                iVar.f18485c = i11 - Integer.MIN_VALUE;
            } else {
                iVar = new i(continuation);
            }
        }
        i iVar2 = iVar;
        Object obj = iVar2.f18484b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = iVar2.f18485c;
        if (i12 == 0) {
            ResultKt.n(obj);
            final Ref.FloatRef floatRef2 = new Ref.FloatRef();
            Function2 function2 = new Function2() { // from class: androidx.compose.material.si
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return oj.j0(floatRef2, (androidx.compose.ui.input.pointer.f0) obj2, ((Float) obj3).floatValue());
                }
            };
            iVar2.f18483a = floatRef2;
            iVar2.f18485c = 1;
            Object objA = c8.a(cVar, j10, i10, function2, iVar2);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
            obj = objA;
            floatRef = floatRef2;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            floatRef = (Ref.FloatRef) iVar2.f18483a;
            ResultKt.n(obj);
        }
        androidx.compose.ui.input.pointer.f0 f0Var = (androidx.compose.ui.input.pointer.f0) obj;
        if (f0Var != null) {
            return new Pair(f0Var, new Float(floatRef.f108333a));
        }
        return null;
    }

    public static Unit j(String str, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.D1(k0Var, str);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j0(Ref.FloatRef floatRef, androidx.compose.ui.input.pointer.f0 f0Var, float f10) {
        f0Var.a();
        floatRef.f108333a = f10;
        return Unit.f107790a;
    }

    private static final float k0(float f10, float f11, float f12) {
        float f13 = f11 - f10;
        float f14 = f13 == 0.0f ? 0.0f : (f12 - f10) / f13;
        float f15 = f14 >= 0.0f ? f14 : 0.0f;
        if (f15 > 1.0f) {
            return 1.0f;
        }
        return f15;
    }

    public static final float l0() {
        return f18436a;
    }

    public static final float m0() {
        return f18440e;
    }

    public static Unit n(String str, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.D1(k0Var, str);
        return Unit.f107790a;
    }

    private static final androidx.compose.ui.g0 n0(androidx.compose.ui.g0 g0Var, androidx.compose.foundation.interaction.j jVar, androidx.compose.foundation.interaction.j jVar2, androidx.compose.runtime.d9<Float> d9Var, androidx.compose.runtime.d9<Float> d9Var2, boolean z10, boolean z11, float f10, ClosedFloatingPointRange<Float> closedFloatingPointRange, androidx.compose.runtime.d9<? extends Function1<? super Boolean, Unit>> d9Var3, androidx.compose.runtime.d9<? extends Function2<? super Boolean, ? super Float, Unit>> d9Var4) {
        return z10 ? androidx.compose.ui.input.pointer.a1.j(g0Var, new Object[]{jVar, jVar2, Float.valueOf(f10), Boolean.valueOf(z11), closedFloatingPointRange}, new j(jVar, jVar2, d9Var, d9Var2, d9Var4, z11, f10, d9Var3)) : g0Var;
    }

    private static final float o0(float f10, float f11, float f12, float f13, float f14) {
        return androidx.compose.ui.util.f.r(f13, f14, k0(f10, f11, f12));
    }

    private static final ClosedFloatingPointRange<Float> p0(float f10, float f11, ClosedFloatingPointRange<Float> closedFloatingPointRange, float f12, float f13) {
        return RangesKt.e(o0(f10, f11, closedFloatingPointRange.B().floatValue(), f12, f13), o0(f10, f11, closedFloatingPointRange.e().floatValue(), f12, f13));
    }

    private static final androidx.compose.ui.g0 q0(androidx.compose.ui.g0 g0Var, boolean z10, int i10, ClosedFloatingPointRange<Float> closedFloatingPointRange, float f10, boolean z11, androidx.compose.runtime.d9<? extends Function1<? super Float, Unit>> d9Var, androidx.compose.runtime.d9<? extends Function0<Unit>> d9Var2) {
        if (i10 >= 0) {
            return androidx.compose.ui.input.key.g.a(g0Var, new k(z10, closedFloatingPointRange, i10, d9Var, f10, z11, d9Var2));
        }
        throw new IllegalArgumentException("steps should be >= 0");
    }

    private static final androidx.compose.ui.g0 r0(androidx.compose.ui.g0 g0Var, float f10, final boolean z10, final Function1<? super Float, Unit> function1, final Function0<Unit> function0, final ClosedFloatingPointRange<Float> closedFloatingPointRange, final int i10) {
        final float fH = RangesKt.H(f10, closedFloatingPointRange.B().floatValue(), closedFloatingPointRange.e().floatValue());
        return androidx.compose.foundation.w5.d(androidx.compose.ui.semantics.y.f(g0Var, false, new Function1() { // from class: androidx.compose.material.fj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return oj.t0(z10, closedFloatingPointRange, i10, fH, function1, function0, (androidx.compose.ui.semantics.k0) obj);
            }
        }, 1, null), f10, closedFloatingPointRange, i10);
    }

    static /* synthetic */ androidx.compose.ui.g0 s0(androidx.compose.ui.g0 g0Var, float f10, boolean z10, Function1 function1, Function0 function0, ClosedFloatingPointRange closedFloatingPointRange, int i10, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            function0 = null;
        }
        Function0 function02 = function0;
        if ((i11 & 16) != 0) {
            closedFloatingPointRange = RangesKt.e(0.0f, 1.0f);
        }
        ClosedFloatingPointRange closedFloatingPointRange2 = closedFloatingPointRange;
        if ((i11 & 32) != 0) {
            i10 = 0;
        }
        return r0(g0Var, f10, z10, function1, function02, closedFloatingPointRange2, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t0(boolean z10, final ClosedFloatingPointRange closedFloatingPointRange, final int i10, final float f10, final Function1 function1, final Function0 function0, androidx.compose.ui.semantics.k0 k0Var) {
        if (!z10) {
            androidx.compose.ui.semantics.h0.n(k0Var);
        }
        androidx.compose.ui.semantics.h0.S1(k0Var, null, new Function1() { // from class: androidx.compose.material.zi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(oj.u0(closedFloatingPointRange, i10, f10, function1, function0, ((Float) obj).floatValue()));
            }
        }, 1, null);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean u0(ClosedFloatingPointRange closedFloatingPointRange, int i10, float f10, Function1 function1, Function0 function0, float f11) {
        int i11;
        float fH = RangesKt.H(f11, ((Number) closedFloatingPointRange.B()).floatValue(), ((Number) closedFloatingPointRange.e()).floatValue());
        if (i10 > 0 && (i11 = i10 + 1) >= 0) {
            float fAbs = fH;
            float f12 = fAbs;
            int i12 = 0;
            while (true) {
                float fR = androidx.compose.ui.util.f.r(((Number) closedFloatingPointRange.B()).floatValue(), ((Number) closedFloatingPointRange.e()).floatValue(), i12 / i11);
                float f13 = fR - fH;
                if (Math.abs(f13) <= fAbs) {
                    fAbs = Math.abs(f13);
                    f12 = fR;
                }
                if (i12 == i11) {
                    break;
                }
                i12++;
            }
            fH = f12;
        }
        if (fH == f10) {
            return false;
        }
        function1.invoke(Float.valueOf(fH));
        if (function0 != null) {
            function0.invoke();
        }
        return true;
    }

    private static final androidx.compose.ui.g0 v0(androidx.compose.ui.g0 g0Var, final androidx.compose.foundation.gestures.x2 x2Var, final androidx.compose.foundation.interaction.j jVar, final float f10, final boolean z10, final androidx.compose.runtime.d9<Float> d9Var, final androidx.compose.runtime.d9<? extends Function1<? super Float, Unit>> d9Var2, final androidx.compose.runtime.e5<Float> e5Var, final boolean z11) {
        return androidx.compose.ui.n.f(g0Var, androidx.compose.ui.platform.l2.e() ? new l(x2Var, jVar, f10, z10, d9Var, d9Var2, e5Var, z11) : androidx.compose.ui.platform.l2.b(), new Function3() { // from class: androidx.compose.material.aj
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return oj.w0(z11, x2Var, jVar, f10, z10, e5Var, d9Var, d9Var2, (androidx.compose.ui.g0) obj, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 42084, key = 1945228890, startOffset = 40875)
    @androidx.compose.runtime.q
    public static final androidx.compose.ui.g0 w0(boolean z10, androidx.compose.foundation.gestures.x2 x2Var, androidx.compose.foundation.interaction.j jVar, float f10, boolean z11, androidx.compose.runtime.e5 e5Var, androidx.compose.runtime.d9 d9Var, androidx.compose.runtime.d9 d9Var2, androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, int i10) {
        androidx.compose.ui.g0 g0VarJ;
        h0Var.N(1945228890);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1945228890, i10, -1, "androidx.compose.material.sliderTapModifier.<anonymous> (Slider.kt:1000)");
        }
        if (z10) {
            h0Var.N(-1679801122);
            Object objR0 = h0Var.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar.a()) {
                objR0 = androidx.compose.runtime.y1.o(EmptyCoroutineContext.f108033a, h0Var);
                h0Var.h0(objR0);
            }
            kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) objR0;
            Object[] objArr = {x2Var, jVar, Float.valueOf(f10), Boolean.valueOf(z11)};
            boolean zP = h0Var.P(z11) | h0Var.R(f10) | h0Var.M(e5Var) | h0Var.M(d9Var) | h0Var.t0(r0Var) | h0Var.t0(x2Var) | h0Var.M(d9Var2);
            Object objR02 = h0Var.r0();
            if (zP || objR02 == aVar.a()) {
                objR02 = new m(z11, f10, e5Var, d9Var, r0Var, x2Var, d9Var2);
                h0Var.h0(objR02);
            }
            g0VarJ = androidx.compose.ui.input.pointer.a1.j(g0Var, objArr, (PointerInputEventHandler) objR02);
            h0Var.J();
        } else {
            h0Var.N(-1678708124);
            h0Var.J();
            g0VarJ = g0Var;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return g0VarJ;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 38506, key = -743965752, startOffset = 37967)
    @androidx.compose.runtime.q
    private static final void x(final Function1<? super Float, Float> function1, final ClosedFloatingPointRange<Float> closedFloatingPointRange, final ClosedFloatingPointRange<Float> closedFloatingPointRange2, final androidx.compose.runtime.e5<Float> e5Var, final float f10, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        float f11;
        int i12;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-743965752);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(function1) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.M(closedFloatingPointRange) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.M(closedFloatingPointRange2) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.M(e5Var) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            f11 = f10;
            i11 |= h0VarA0.R(f11) ? 16384 : 8192;
        } else {
            f11 = f10;
        }
        if (h0VarA0.r((i11 & 9363) != 9362, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-743965752, i11, -1, "androidx.compose.material.CorrectValueSideEffect (Slider.kt:927)");
            }
            boolean z10 = ((i11 & org.objectweb.asm.w.Y1) == 32) | ((i11 & 14) == 4) | ((57344 & i11) == 16384) | ((i11 & 7168) == 2048) | ((i11 & 896) == 256);
            Object objR0 = h0VarA0.r0();
            if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                i12 = 0;
                final float f12 = f11;
                Function0 function0 = new Function0() { // from class: androidx.compose.material.ti
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return oj.y(closedFloatingPointRange, function1, f12, e5Var, closedFloatingPointRange2);
                    }
                };
                h0VarA0.h0(function0);
                objR0 = function0;
            } else {
                i12 = 0;
            }
            androidx.compose.runtime.y1.m((Function0) objR0, h0VarA0, i12);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.ui
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return oj.z(function1, closedFloatingPointRange, closedFloatingPointRange2, e5Var, f10, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final float x0(float f10, List<Float> list, float f11, float f12) {
        Float f13;
        if (list.isEmpty()) {
            f13 = null;
        } else {
            Float f14 = list.get(0);
            float fAbs = Math.abs(androidx.compose.ui.util.f.r(f11, f12, f14.floatValue()) - f10);
            int iL = CollectionsKt.L(list);
            int i10 = 1;
            if (1 <= iL) {
                while (true) {
                    Float f15 = list.get(i10);
                    float fAbs2 = Math.abs(androidx.compose.ui.util.f.r(f11, f12, f15.floatValue()) - f10);
                    if (Float.compare(fAbs, fAbs2) > 0) {
                        f14 = f15;
                        fAbs = fAbs2;
                    }
                    if (i10 == iL) {
                        break;
                    }
                    i10++;
                }
            }
            f13 = f14;
        }
        Float f16 = f13;
        return f16 != null ? androidx.compose.ui.util.f.r(f11, f12, f16.floatValue()) : f10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit y(ClosedFloatingPointRange closedFloatingPointRange, Function1 function1, float f10, androidx.compose.runtime.e5 e5Var, ClosedFloatingPointRange closedFloatingPointRange2) {
        float fFloatValue = (((Number) closedFloatingPointRange.e()).floatValue() - ((Number) closedFloatingPointRange.B()).floatValue()) / 1000;
        float fFloatValue2 = ((Number) function1.invoke(Float.valueOf(f10))).floatValue();
        if (Math.abs(fFloatValue2 - ((Number) e5Var.getValue()).floatValue()) > fFloatValue && closedFloatingPointRange2.b((Comparable) e5Var.getValue())) {
            e5Var.setValue(Float.valueOf(fFloatValue2));
        }
        return Unit.f107790a;
    }

    private static final List<Float> y0(int i10) {
        if (i10 == 0) {
            return EmptyList.f107855a;
        }
        int i11 = i10 + 2;
        ArrayList arrayList = new ArrayList(i11);
        for (int i12 = 0; i12 < i11; i12++) {
            arrayList.add(Float.valueOf(i12 / (i10 + 1)));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(Function1 function1, ClosedFloatingPointRange closedFloatingPointRange, ClosedFloatingPointRange closedFloatingPointRange2, androidx.compose.runtime.e5 e5Var, float f10, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        x(function1, closedFloatingPointRange, closedFloatingPointRange2, e5Var, f10, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }
}