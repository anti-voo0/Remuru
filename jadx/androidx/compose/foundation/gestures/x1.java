package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.x1;
import androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException;
import com.amap.api.services.core.AMapException;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DragGestureDetector.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\u001aV\u0010\f\u001a\u0004\u0018\u00010\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u000126\u0010\u000b\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0003H\u0086@¢\u0006\u0004\b\f\u0010\r\u001a0\u0010\u0011\u001a\u00020\u0010*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u000eH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0082\u0001\u0010\u001b\u001a\u00020\n*\u00020\u00152\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n0\u000e2\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u00172\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u001726\u0010\u000f\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\n0\u0003H\u0086@¢\u0006\u0004\b\u001b\u0010\u001c\u001aê\u0001\u0010$\u001a\u00020\n*\u00020\u00152\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2M\b\u0002\u0010\u0016\u001aG\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b( \u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(!\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\"\u0012\u0004\u0012\u00020\n0\u001f2#\b\u0002\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\n0\u000e2\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u00172\u000e\b\u0002\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00100\u001726\u0010\u000f\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\n0\u0003H\u0086@¢\u0006\u0004\b$\u0010%\u001a\u0090\u0001\u0010'\u001a\u00020\n*\u00020\u00002\u0006\u0010&\u001a\u00020\u00042\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00100\u00172\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u001e\u0010\u0016\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n0\u001f2\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n0\u00032\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u00172\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u000eH\u0080@¢\u0006\u0004\b'\u0010(\u001a\u0082\u0001\u0010)\u001a\u00020\n*\u00020\u00152\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n0\u000e2\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u00172\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u001726\u0010\u000f\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\n0\u0003H\u0086@¢\u0006\u0004\b)\u0010\u001c\u001aV\u0010+\u001a\u0004\u0018\u00010\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u000126\u0010\u000b\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110*¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0003H\u0086@¢\u0006\u0004\b+\u0010\r\u001a^\u0010/\u001a\u0004\u0018\u00010\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010-\u001a\u00020,26\u0010.\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110*¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0003H\u0086@¢\u0006\u0004\b/\u00100\u001a0\u00101\u001a\u00020\u0010*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u000eH\u0086@¢\u0006\u0004\b1\u0010\u0012\u001a\u001e\u00102\u001a\u0004\u0018\u00010\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086@¢\u0006\u0004\b2\u0010\u0014\u001a\u0082\u0001\u00104\u001a\u00020\n*\u00020\u00152\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n0\u000e2\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u00172\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u001726\u00103\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110*¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\n0\u0003H\u0086@¢\u0006\u0004\b4\u0010\u001c\u001aV\u00105\u001a\u0004\u0018\u00010\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u000126\u0010\u000b\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110*¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0003H\u0086@¢\u0006\u0004\b5\u0010\r\u001a^\u00106\u001a\u0004\u0018\u00010\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010-\u001a\u00020,26\u0010.\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110*¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0003H\u0086@¢\u0006\u0004\b6\u00100\u001a0\u00107\u001a\u00020\u0010*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u000eH\u0086@¢\u0006\u0004\b7\u0010\u0012\u001a\u001e\u00108\u001a\u0004\u0018\u00010\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086@¢\u0006\u0004\b8\u0010\u0014\u001a\u0082\u0001\u0010:\u001a\u00020\n*\u00020\u00152\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n0\u000e2\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u00172\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u001726\u00109\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110*¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\n0\u0003H\u0086@¢\u0006\u0004\b:\u0010\u001c\u001aP\u0010=\u001a\u0004\u0018\u00010\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u000e2\b\u0010;\u001a\u0004\u0018\u00010\u001d2\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100\u000eH\u0080H¢\u0006\u0004\b=\u0010>\u001a2\u0010@\u001a\u0004\u0018\u00010\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100\u000eH\u0082H¢\u0006\u0004\b@\u0010\u0012\u001aT\u0010B\u001a\u0004\u0018\u00010\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010-\u001a\u00020,2\b\u0010;\u001a\u0004\u0018\u00010\u001d2\b\b\u0002\u0010A\u001a\u00020\b2\u0018\u0010.\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n0\u0003H\u0080H¢\u0006\u0004\bB\u0010C\u001a&\u0010F\u001a\u00020\u0010*\u00020\u00002\u0006\u0010A\u001a\u00020\u00042\b\b\u0002\u0010E\u001a\u00020DH\u0080@¢\u0006\u0004\bF\u0010G\u001a\u001e\u0010H\u001a\u0004\u0018\u00010\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086@¢\u0006\u0004\bH\u0010\u0014\u001a\u001b\u0010J\u001a\u00020\u0010*\u00020I2\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\bJ\u0010K\u001a\u001b\u0010M\u001a\u00020**\u00020L2\u0006\u0010-\u001a\u00020,H\u0000¢\u0006\u0004\bM\u0010N\"\u0014\u0010Q\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010\f\"\u0014\u0010S\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010\f\"\u0014\u0010U\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010\f\"\u0014\u0010X\u001a\u00020V8\u0002X\u0082T¢\u0006\u0006\n\u0004\bW\u0010+¨\u0006Y"}, d2 = {"Landroidx/compose/ui/input/pointer/c;", "Landroidx/compose/ui/input/pointer/e0;", "pointerId", "Lkotlin/Function2;", "Landroidx/compose/ui/input/pointer/f0;", "Lkotlin/ParameterName;", "name", "change", "Lo0/g;", "overSlop", "", "onTouchSlopReached", "F", "(Landroidx/compose/ui/input/pointer/c;JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function1;", "onDrag", "", "o0", "(Landroidx/compose/ui/input/pointer/c;JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "w", "(Landroidx/compose/ui/input/pointer/c;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/input/pointer/n0;", "onDragStart", "Lkotlin/Function0;", "onDragEnd", "onDragCancel", "dragAmount", "K", "(Landroidx/compose/ui/input/pointer/n0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/gestures/u3;", "orientationLock", "Lkotlin/Function3;", "down", "slopTriggerChange", "overSlopOffset", "shouldAwaitTouchSlop", "J", "(Landroidx/compose/ui/input/pointer/n0;Landroidx/compose/foundation/gestures/u3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "initialDown", "s0", "(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/f0;Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/gestures/u3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "X", "", "I", "Landroidx/compose/ui/input/pointer/t0;", "pointerType", "onPointerSlopReached", "H", "(Landroidx/compose/ui/input/pointer/c;JILkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "t0", "G", "onVerticalDrag", "h0", "A", "z", "p0", "y", "onHorizontalDrag", "c0", "orientation", "motionConsumed", "m0", "(Landroidx/compose/ui/input/pointer/c;JLkotlin/jvm/functions/Function1;Landroidx/compose/foundation/gestures/u3;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hasDragged", "x", "initialPositionChange", "C", "(Landroidx/compose/ui/input/pointer/c;JILandroidx/compose/foundation/gestures/u3;JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/input/pointer/u;", "pass", "u", "(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/f0;Landroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "B", "Landroidx/compose/ui/input/pointer/s;", "q0", "(Landroidx/compose/ui/input/pointer/s;J)Z", "Landroidx/compose/ui/platform/l5;", "r0", "(Landroidx/compose/ui/platform/l5;I)F", "Landroidx/compose/ui/unit/i;", "a", "mouseSlop", "b", "defaultTouchSlop", "c", "mouseToTouchSlopRatio", "", "d", "GestureAngleThreshold", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDragGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/DragGestureDetectorKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,1156:1\n853#1,17:1157\n870#1,4:1181\n874#1,13:1191\n887#1,11:1205\n812#1,4:1216\n816#1,2:1227\n818#1,8:1235\n853#1,17:1243\n870#1,4:1267\n874#1,13:1277\n887#1,11:1291\n860#1,10:1330\n870#1,4:1347\n874#1,13:1358\n887#1,11:1372\n768#1,7:1383\n812#1,4:1390\n816#1,2:1401\n818#1,7:1409\n775#1,6:1416\n781#1:1425\n776#1,8:1428\n825#1:1436\n784#1:1437\n773#1:1438\n786#1,10:1439\n853#1,17:1449\n870#1,4:1473\n874#1,13:1483\n887#1:1497\n888#1,10:1501\n853#1,17:1511\n870#1,4:1535\n874#1,13:1545\n887#1:1559\n888#1,10:1563\n768#1,7:1573\n812#1,4:1580\n816#1,2:1591\n818#1,7:1599\n775#1,6:1606\n781#1:1615\n776#1,8:1618\n825#1:1626\n784#1:1627\n773#1:1628\n786#1,10:1629\n812#1,4:1639\n816#1,2:1650\n818#1,7:1658\n825#1:1668\n853#1,17:1669\n870#1,4:1693\n874#1,13:1703\n887#1:1717\n888#1,10:1721\n853#1,17:1731\n870#1,4:1755\n874#1,13:1765\n887#1:1779\n888#1,10:1783\n768#1,7:1793\n812#1,4:1800\n816#1,2:1811\n818#1,7:1819\n775#1,6:1826\n781#1:1835\n776#1,8:1838\n825#1:1846\n784#1:1847\n773#1:1848\n786#1,10:1849\n812#1,4:1859\n816#1,2:1870\n818#1,7:1878\n825#1:1888\n812#1,4:1889\n816#1,2:1900\n818#1,7:1908\n825#1:1921\n812#1,4:1922\n816#1,2:1933\n818#1,7:1941\n825#1:1954\n118#2:1174\n35#2,5:1175\n119#2:1180\n35#2,5:1185\n119#2:1190\n118#2:1220\n35#2,5:1221\n119#2:1226\n35#2,5:1229\n119#2:1234\n118#2:1260\n35#2,5:1261\n119#2:1266\n35#2,5:1271\n119#2:1276\n103#2:1302\n35#2,5:1303\n104#2:1308\n103#2:1309\n35#2,5:1310\n104#2:1315\n103#2:1316\n35#2,5:1317\n104#2:1322\n103#2:1323\n35#2,5:1324\n104#2:1329\n118#2:1340\n35#2,5:1341\n119#2:1346\n118#2:1351\n35#2,5:1352\n119#2:1357\n118#2:1394\n35#2,5:1395\n119#2:1400\n35#2,5:1403\n119#2:1408\n118#2:1466\n35#2,5:1467\n119#2:1472\n35#2,5:1477\n119#2:1482\n118#2:1528\n35#2,5:1529\n119#2:1534\n35#2,5:1539\n119#2:1544\n118#2:1584\n35#2,5:1585\n119#2:1590\n35#2,5:1593\n119#2:1598\n118#2:1643\n35#2,5:1644\n119#2:1649\n35#2,5:1652\n119#2:1657\n118#2:1686\n35#2,5:1687\n119#2:1692\n35#2,5:1697\n119#2:1702\n118#2:1748\n35#2,5:1749\n119#2:1754\n35#2,5:1759\n119#2:1764\n118#2:1804\n35#2,5:1805\n119#2:1810\n35#2,5:1813\n119#2:1818\n118#2:1863\n35#2,5:1864\n119#2:1869\n35#2,5:1872\n119#2:1877\n118#2:1893\n35#2,5:1894\n119#2:1899\n35#2,5:1902\n119#2:1907\n118#2:1926\n35#2,5:1927\n119#2:1932\n35#2,5:1935\n119#2:1940\n118#2:1955\n35#2,5:1956\n119#2:1961\n118#2:1962\n35#2,5:1963\n119#2:1968\n118#2:1969\n35#2,5:1970\n119#2:1975\n118#2:1976\n35#2,5:1977\n119#2:1982\n118#2:1984\n35#2,5:1985\n119#2:1990\n118#2:1991\n35#2,5:1992\n119#2:1997\n118#2:1998\n35#2,5:1999\n119#2:2004\n118#2:2005\n35#2,5:2006\n119#2:2011\n118#2:2012\n35#2,5:2013\n119#2:2018\n118#2:2019\n35#2,5:2020\n119#2:2025\n103#2:2027\n35#2,5:2028\n104#2:2033\n118#2:2034\n35#2,5:2035\n119#2:2040\n118#2:2041\n35#2,5:2042\n119#2:2047\n273#3:1204\n273#3:1290\n273#3:1371\n273#3:1496\n273#3:1558\n273#3:1716\n273#3:1778\n273#3:1983\n273#3:2026\n69#4:1422\n65#4:1426\n69#4:1498\n69#4:1560\n69#4:1612\n65#4:1616\n69#4:1665\n65#4:1718\n65#4:1780\n69#4:1832\n65#4:1836\n65#4:1885\n69#4:1915\n65#4:1918\n69#4:1948\n65#4:1951\n70#5:1423\n60#5:1427\n70#5:1499\n70#5:1561\n70#5:1613\n60#5:1617\n70#5:1666\n60#5:1719\n60#5:1781\n70#5:1833\n60#5:1837\n60#5:1886\n70#5:1916\n60#5:1919\n70#5:1949\n60#5:1952\n23#6:1424\n23#6:1500\n23#6:1562\n23#6:1614\n23#6:1667\n23#6:1720\n23#6:1782\n23#6:1834\n23#6:1887\n23#6:1917\n23#6:1920\n23#6:1950\n23#6:1953\n123#7:2048\n118#7:2049\n63#8:2050\n*S KotlinDebug\n*F\n+ 1 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/DragGestureDetectorKt\n*L\n82#1:1157,17\n82#1:1181,4\n82#1:1191,13\n82#1:1205,11\n145#1:1216,4\n145#1:1227,2\n145#1:1235,8\n290#1:1243,17\n290#1:1267,4\n290#1:1277,13\n290#1:1291,11\n318#1:1330,10\n318#1:1347,4\n318#1:1358,13\n318#1:1372,11\n335#1:1383,7\n335#1:1390,4\n335#1:1401,2\n335#1:1409,7\n335#1:1416,6\n335#1:1425\n335#1:1428,8\n335#1:1436\n335#1:1437\n335#1:1438\n335#1:1439,10\n436#1:1449,17\n436#1:1473,4\n436#1:1483,13\n436#1:1497\n436#1:1501,10\n466#1:1511,17\n466#1:1535,4\n466#1:1545,13\n466#1:1559\n466#1:1563,10\n493#1:1573,7\n493#1:1580,4\n493#1:1591,2\n493#1:1599,7\n493#1:1606,6\n493#1:1615\n493#1:1618,8\n493#1:1626\n493#1:1627\n493#1:1628\n493#1:1629,10\n522#1:1639,4\n522#1:1650,2\n522#1:1658,7\n522#1:1668\n608#1:1669,17\n608#1:1693,4\n608#1:1703,13\n608#1:1717\n608#1:1721,10\n638#1:1731,17\n638#1:1755,4\n638#1:1765,13\n638#1:1779\n638#1:1783,10\n662#1:1793,7\n662#1:1800,4\n662#1:1811,2\n662#1:1819,7\n662#1:1826,6\n662#1:1835\n662#1:1838,8\n662#1:1846\n662#1:1847\n662#1:1848\n662#1:1849,10\n691#1:1859,4\n691#1:1870,2\n691#1:1878,7\n691#1:1888\n774#1:1889,4\n774#1:1900,2\n774#1:1908,7\n774#1:1921\n774#1:1922,4\n774#1:1933,2\n774#1:1941,7\n774#1:1954\n82#1:1174\n82#1:1175,5\n82#1:1180\n82#1:1185,5\n82#1:1190\n145#1:1220\n145#1:1221,5\n145#1:1226\n145#1:1229,5\n145#1:1234\n290#1:1260\n290#1:1261,5\n290#1:1266\n290#1:1271,5\n290#1:1276\n302#1:1302\n302#1:1303,5\n302#1:1308\n308#1:1309\n308#1:1310,5\n308#1:1315\n308#1:1316\n308#1:1317,5\n308#1:1322\n311#1:1323\n311#1:1324,5\n311#1:1329\n318#1:1340\n318#1:1341,5\n318#1:1346\n318#1:1351\n318#1:1352,5\n318#1:1357\n335#1:1394\n335#1:1395,5\n335#1:1400\n335#1:1403,5\n335#1:1408\n436#1:1466\n436#1:1467,5\n436#1:1472\n436#1:1477,5\n436#1:1482\n466#1:1528\n466#1:1529,5\n466#1:1534\n466#1:1539,5\n466#1:1544\n493#1:1584\n493#1:1585,5\n493#1:1590\n493#1:1593,5\n493#1:1598\n522#1:1643\n522#1:1644,5\n522#1:1649\n522#1:1652,5\n522#1:1657\n608#1:1686\n608#1:1687,5\n608#1:1692\n608#1:1697,5\n608#1:1702\n638#1:1748\n638#1:1749,5\n638#1:1754\n638#1:1759,5\n638#1:1764\n662#1:1804\n662#1:1805,5\n662#1:1810\n662#1:1813,5\n662#1:1818\n691#1:1863\n691#1:1864,5\n691#1:1869\n691#1:1872,5\n691#1:1877\n774#1:1893\n774#1:1894,5\n774#1:1899\n774#1:1902,5\n774#1:1907\n774#1:1926\n774#1:1927,5\n774#1:1932\n774#1:1935,5\n774#1:1940\n815#1:1955\n815#1:1956,5\n815#1:1961\n817#1:1962\n817#1:1963,5\n817#1:1968\n869#1:1969\n869#1:1970,5\n869#1:1975\n873#1:1976\n873#1:1977,5\n873#1:1982\n869#1:1984\n869#1:1985,5\n869#1:1990\n873#1:1991\n873#1:1992,5\n873#1:1997\n869#1:1998\n869#1:1999,5\n869#1:2004\n873#1:2005\n873#1:2006,5\n873#1:2011\n922#1:2012\n922#1:2013,5\n922#1:2018\n924#1:2019\n924#1:2020,5\n924#1:2025\n941#1:2027\n941#1:2028,5\n941#1:2033\n1068#1:2034\n1068#1:2035,5\n1068#1:2040\n1133#1:2041\n1133#1:2042,5\n1133#1:2047\n82#1:1204\n290#1:1290\n318#1:1371\n436#1:1496\n466#1:1558\n608#1:1716\n638#1:1778\n886#1:1983\n937#1:2026\n335#1:1422\n335#1:1426\n439#1:1498\n469#1:1560\n493#1:1612\n493#1:1616\n522#1:1665\n611#1:1718\n641#1:1780\n662#1:1832\n662#1:1836\n691#1:1885\n780#1:1915\n781#1:1918\n780#1:1948\n781#1:1951\n335#1:1423\n335#1:1427\n439#1:1499\n469#1:1561\n493#1:1613\n493#1:1617\n522#1:1666\n611#1:1719\n641#1:1781\n662#1:1833\n662#1:1837\n691#1:1886\n780#1:1916\n781#1:1919\n780#1:1949\n781#1:1952\n335#1:1424\n439#1:1500\n469#1:1562\n493#1:1614\n522#1:1667\n611#1:1720\n641#1:1782\n662#1:1834\n691#1:1887\n780#1:1917\n781#1:1920\n780#1:1950\n781#1:1953\n1139#1:2048\n1140#1:2049\n1141#1:2050\n*E\n"})
public final class x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f9254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f9255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f9256c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f9257d = 30;

    /* JADX INFO: compiled from: DragGestureDetector.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", f = "DragGestureDetector.kt", i = {0, 0, 0, 0, 0, 0}, l = {921}, m = "awaitAllPointersUpWithSlopDetection", n = {"$this$awaitAllPointersUpWithSlopDetection", "pass", "pointer", "touchSlopDetector", "pointerSlopReached", "touchSlop"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "F$0"}, v = 1)
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f9258a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f9259b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f9260c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f9261d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f9262e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float f9263f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        /* synthetic */ Object f9264g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f9265h;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f9264g = obj;
            this.f9265h |= Integer.MIN_VALUE;
            return x1.u(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: DragGestureDetector.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", f = "DragGestureDetector.kt", i = {0, 0}, l = {1159}, m = "awaitDragOrCancellation-rnUCldI", n = {"$this$awaitDragOrUp_u2djO51t88$iv", "pointer$iv"}, s = {"L$0", "L$1"}, v = 1)
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f9266a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f9267b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f9268c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f9269d;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f9268c = obj;
            this.f9269d |= Integer.MIN_VALUE;
            return x1.w(null, 0L, this);
        }
    }

    /* JADX INFO: compiled from: DragGestureDetector.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", f = "DragGestureDetector.kt", i = {0, 0}, l = {1159}, m = "awaitHorizontalDragOrCancellation-rnUCldI", n = {"$this$awaitDragOrUp_u2djO51t88$iv", "pointer$iv"}, s = {"L$0", "L$1"}, v = 1)
    static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f9270a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f9271b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f9272c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f9273d;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f9272c = obj;
            this.f9273d |= Integer.MIN_VALUE;
            return x1.y(null, 0L, this);
        }
    }

    /* JADX INFO: compiled from: DragGestureDetector.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", f = "DragGestureDetector.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {1172, 1216}, m = "awaitHorizontalPointerSlopOrCancellation-gDDlDlE", n = {"onPointerSlopReached", "$this$awaitPointerSlopOrCancellation_u2d6ksA65w_u24default$iv", "pointer$iv", "touchSlopDetector$iv", "touchSlop$iv", "onPointerSlopReached", "$this$awaitPointerSlopOrCancellation_u2d6ksA65w_u24default$iv", "pointer$iv", "touchSlopDetector$iv", "dragEvent$iv", "touchSlop$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "F$0", "L$0", "L$1", "L$2", "L$3", "L$4", "F$0"}, v = 1)
    static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f9274a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f9275b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f9276c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f9277d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f9278e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float f9279f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        /* synthetic */ Object f9280g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f9281h;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f9280g = obj;
            this.f9281h |= Integer.MIN_VALUE;
            return x1.z(null, 0L, 0, null, this);
        }
    }

    /* JADX INFO: compiled from: DragGestureDetector.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", f = "DragGestureDetector.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {1172, 1216}, m = "awaitHorizontalTouchSlopOrCancellation-jO51t88", n = {"onTouchSlopReached", "$this$awaitPointerSlopOrCancellation_u2d6ksA65w_u24default$iv", "pointer$iv", "touchSlopDetector$iv", "touchSlop$iv", "onTouchSlopReached", "$this$awaitPointerSlopOrCancellation_u2d6ksA65w_u24default$iv", "pointer$iv", "touchSlopDetector$iv", "dragEvent$iv", "touchSlop$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "F$0", "L$0", "L$1", "L$2", "L$3", "L$4", "F$0"}, v = 1)
    static final class e extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f9282a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f9283b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f9284c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f9285d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f9286e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float f9287f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        /* synthetic */ Object f9288g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f9289h;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f9288g = obj;
            this.f9289h |= Integer.MIN_VALUE;
            return x1.A(null, 0L, null, this);
        }
    }

    /* JADX INFO: compiled from: DragGestureDetector.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", f = "DragGestureDetector.kt", i = {0, 0, 0}, l = {1076}, m = "awaitLongPressOrCancellation-rnUCldI", n = {"initialDown", "longPress", "deepPress"}, s = {"L$0", "L$1", "L$2"}, v = 1)
    static final class f extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f9290a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f9291b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f9292c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f9293d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f9294e;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f9293d = obj;
            this.f9294e |= Integer.MIN_VALUE;
            return x1.B(null, 0L, this);
        }
    }

    /* JADX INFO: compiled from: DragGestureDetector.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/c;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/c;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitLongPressOrCancellation$2", f = "DragGestureDetector.kt", i = {0, 0, 1, 1, 1}, l = {1079, AMapException.f71863a3}, m = "invokeSuspend", n = {"$this$withTimeout", "finished", "$this$withTimeout", "event", "finished"}, s = {"L$0", "I$0", "L$0", "L$1", "I$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nDragGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/DragGestureDetectorKt$awaitLongPressOrCancellation$2\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,1156:1\n88#2:1157\n35#2,5:1158\n89#2:1163\n103#2:1164\n35#2,5:1165\n104#2:1170\n103#2:1171\n35#2,5:1172\n104#2:1177\n118#2:1178\n35#2,5:1179\n119#2:1184\n118#2:1185\n35#2,5:1186\n119#2:1191\n*S KotlinDebug\n*F\n+ 1 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/DragGestureDetectorKt$awaitLongPressOrCancellation$2\n*L\n1080#1:1157\n1080#1:1158,5\n1080#1:1163\n1086#1:1164\n1086#1:1165,5\n1086#1:1170\n1102#1:1171\n1102#1:1172,5\n1102#1:1177\n1106#1:1178\n1106#1:1179,5\n1106#1:1184\n1116#1:1185\n1116#1:1186,5\n1116#1:1191\n*E\n"})
    static final class g extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.c, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f9295b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f9296c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f9297d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private /* synthetic */ Object f9298e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Ref.BooleanRef f9299f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<androidx.compose.ui.input.pointer.f0> f9300g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<androidx.compose.ui.input.pointer.f0> f9301h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(Ref.BooleanRef booleanRef, Ref.ObjectRef<androidx.compose.ui.input.pointer.f0> objectRef, Ref.ObjectRef<androidx.compose.ui.input.pointer.f0> objectRef2, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f9299f = booleanRef;
            this.f9300g = objectRef;
            this.f9301h = objectRef2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            g gVar = new g(this.f9299f, this.f9300g, this.f9301h, continuation);
            gVar.f9298e = obj;
            return gVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x00a2, code lost:
        
            r17 = r7;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x00a4, code lost:
        
            r2 = r3 ? 1 : 0;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0061  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00ae  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00c6  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x00d9  */
        /* JADX WARN: Removed duplicated region for block: B:48:0x00fa  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x012b  */
        /* JADX WARN: Removed duplicated region for block: B:68:0x0166  */
        /* JADX WARN: Removed duplicated region for block: B:70:0x00ea A[EDGE_INSN: B:70:0x00ea->B:46:0x00ea BREAK  A[LOOP:0: B:41:0x00d7->B:45:0x00e7], SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:74:0x0071 A[SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r10v13, types: [T, androidx.compose.ui.input.pointer.f0] */
        /* JADX WARN: Type inference failed for: r12v5 */
        /* JADX WARN: Type inference failed for: r12v7, types: [java.lang.Object] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00c6 -> B:40:0x00c9). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            androidx.compose.ui.input.pointer.c cVar;
            int i10;
            Object objW8;
            androidx.compose.ui.input.pointer.s sVar;
            int size;
            int i11;
            int size2;
            int i12;
            androidx.compose.ui.input.pointer.c cVar2;
            Object objW82;
            T t10;
            androidx.compose.ui.input.pointer.f0 f0Var;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i13 = this.f9297d;
            boolean z10 = true;
            z10 = true;
            z10 = true;
            androidx.compose.ui.input.pointer.f0 f0Var2 = null;
            int i14 = 2;
            if (i13 == 0) {
                ResultKt.n(obj);
                cVar = (androidx.compose.ui.input.pointer.c) this.f9298e;
                i10 = 0;
                if (i10 != 0) {
                }
            } else {
                if (i13 == 1) {
                    i10 = this.f9296c;
                    cVar = (androidx.compose.ui.input.pointer.c) this.f9298e;
                    ResultKt.n(obj);
                    objW8 = obj;
                    sVar = (androidx.compose.ui.input.pointer.s) objW8;
                    List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
                    size = listE.size();
                    i11 = 0;
                    while (true) {
                        if (i11 >= size) {
                        }
                        i11++;
                    }
                    List<androidx.compose.ui.input.pointer.f0> listE2 = sVar.e();
                    size2 = listE2.size();
                    i12 = 0;
                    while (i12 < size2) {
                    }
                    cVar2 = cVar;
                    if (sVar.f() == i14) {
                    }
                    androidx.compose.ui.input.pointer.u uVar = androidx.compose.ui.input.pointer.u.Final;
                    androidx.compose.ui.input.pointer.c cVar3 = cVar2;
                    this.f9298e = cVar3;
                    this.f9295b = sVar;
                    this.f9296c = i10;
                    this.f9297d = i14;
                    objW82 = cVar3.W8(uVar, this);
                    if (objW82 != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
                if (i13 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i10 = this.f9296c;
                androidx.compose.ui.input.pointer.s sVar2 = (androidx.compose.ui.input.pointer.s) this.f9295b;
                androidx.compose.ui.input.pointer.c cVar4 = (androidx.compose.ui.input.pointer.c) this.f9298e;
                ResultKt.n(obj);
                objW82 = obj;
                List<androidx.compose.ui.input.pointer.f0> listE3 = ((androidx.compose.ui.input.pointer.s) objW82).e();
                int size3 = listE3.size();
                int i15 = 0;
                while (true) {
                    if (i15 >= size3) {
                        break;
                    }
                    if (listE3.get(i15).J()) {
                        i10 = z10 ? 1 : 0;
                        break;
                    }
                    i15++;
                }
                if (!x1.q0(sVar2, this.f9300g.f108336a.u())) {
                    List<androidx.compose.ui.input.pointer.f0> listE4 = sVar2.e();
                    int size4 = listE4.size();
                    int i16 = 0;
                    while (true) {
                        if (i16 >= size4) {
                            f0Var = f0Var2;
                            break;
                        }
                        f0Var = listE4.get(i16);
                        if (f0Var.z()) {
                            break;
                        }
                        i16++;
                    }
                    androidx.compose.ui.input.pointer.f0 f0Var3 = f0Var;
                    if (f0Var3 == 0) {
                        i10 = z10 ? 1 : 0;
                        cVar = cVar4;
                        if (i10 != 0) {
                            return Unit.f107790a;
                        }
                        androidx.compose.ui.input.pointer.u uVar2 = androidx.compose.ui.input.pointer.u.Main;
                        this.f9298e = cVar;
                        this.f9295b = f0Var2;
                        this.f9296c = i10;
                        this.f9297d = z10 ? 1 : 0;
                        objW8 = cVar.W8(uVar2, this);
                        if (objW8 != coroutineSingletons) {
                            sVar = (androidx.compose.ui.input.pointer.s) objW8;
                            List<androidx.compose.ui.input.pointer.f0> listE5 = sVar.e();
                            size = listE5.size();
                            i11 = 0;
                            while (true) {
                                if (i11 >= size) {
                                    i10 = z10 ? 1 : 0;
                                    break;
                                }
                                if (!androidx.compose.ui.input.pointer.t.e(listE5.get(i11))) {
                                    break;
                                }
                                i11++;
                            }
                            List<androidx.compose.ui.input.pointer.f0> listE22 = sVar.e();
                            size2 = listE22.size();
                            i12 = 0;
                            while (i12 < size2) {
                                androidx.compose.ui.input.pointer.f0 f0Var4 = listE22.get(i12);
                                if (f0Var4.J()) {
                                    break;
                                }
                                cVar2 = cVar;
                                if (androidx.compose.ui.input.pointer.t.j(f0Var4, cVar.b(), cVar2.n0())) {
                                    break;
                                }
                                i12++;
                                cVar = cVar2;
                            }
                            cVar2 = cVar;
                            if (sVar.f() == i14) {
                                this.f9299f.f108329a = z10;
                                i10 = z10 ? 1 : 0;
                            }
                            androidx.compose.ui.input.pointer.u uVar3 = androidx.compose.ui.input.pointer.u.Final;
                            androidx.compose.ui.input.pointer.c cVar32 = cVar2;
                            this.f9298e = cVar32;
                            this.f9295b = sVar;
                            this.f9296c = i10;
                            this.f9297d = i14;
                            objW82 = cVar32.W8(uVar3, this);
                            if (objW82 != coroutineSingletons) {
                                cVar4 = cVar32;
                                sVar2 = sVar;
                                List<androidx.compose.ui.input.pointer.f0> listE32 = ((androidx.compose.ui.input.pointer.s) objW82).e();
                                int size32 = listE32.size();
                                int i152 = 0;
                                while (true) {
                                    if (i152 >= size32) {
                                    }
                                    i152++;
                                }
                                if (!x1.q0(sVar2, this.f9300g.f108336a.u())) {
                                    Ref.ObjectRef<androidx.compose.ui.input.pointer.f0> objectRef = this.f9301h;
                                    List<androidx.compose.ui.input.pointer.f0> listE6 = sVar2.e();
                                    Ref.ObjectRef<androidx.compose.ui.input.pointer.f0> objectRef2 = this.f9300g;
                                    int size5 = listE6.size();
                                    int i17 = 0;
                                    while (true) {
                                        if (i17 >= size5) {
                                            t10 = 0;
                                            break;
                                        }
                                        t10 = listE6.get(i17);
                                        if (androidx.compose.ui.input.pointer.e0.d(((androidx.compose.ui.input.pointer.f0) t10).u(), objectRef2.f108336a.u())) {
                                            break;
                                        }
                                        i17++;
                                    }
                                    objectRef.f108336a = t10;
                                }
                            }
                        }
                        return coroutineSingletons;
                    }
                    this.f9300g.f108336a = f0Var3;
                    this.f9301h.f108336a = f0Var3;
                }
                cVar = cVar4;
                z10 = true;
                f0Var2 = null;
                i14 = 2;
                if (i10 != 0) {
                }
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(androidx.compose.ui.input.pointer.c cVar, Continuation<? super Unit> continuation) {
            return ((g) create(cVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: DragGestureDetector.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", f = "DragGestureDetector.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {868, 895}, m = "awaitPointerSlopOrCancellation-6ksA65w", n = {"$this$awaitPointerSlopOrCancellation_u2d6ksA65w", "onPointerSlopReached", "pointer", "touchSlopDetector", "touchSlop", "$this$awaitPointerSlopOrCancellation_u2d6ksA65w", "onPointerSlopReached", "pointer", "touchSlopDetector", "dragEvent", "touchSlop"}, s = {"L$0", "L$1", "L$2", "L$3", "F$0", "L$0", "L$1", "L$2", "L$3", "L$4", "F$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nDragGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/DragGestureDetectorKt$awaitPointerSlopOrCancellation$1\n*L\n1#1,1156:1\n*E\n"})
    static final class h extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f9302a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f9303b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f9304c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f9305d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f9306e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float f9307f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        /* synthetic */ Object f9308g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f9309h;

        h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f9308g = obj;
            this.f9309h |= Integer.MIN_VALUE;
            return x1.C(null, 0L, 0, null, 0L, null, this);
        }
    }

    /* JADX INFO: compiled from: DragGestureDetector.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", f = "DragGestureDetector.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {1172, 1213}, m = "awaitTouchSlopOrCancellation-jO51t88", n = {"onTouchSlopReached", "$this$awaitPointerSlopOrCancellation_u2d6ksA65w_u24default$iv", "pointer$iv", "touchSlopDetector$iv", "touchSlop$iv", "onTouchSlopReached", "$this$awaitPointerSlopOrCancellation_u2d6ksA65w_u24default$iv", "pointer$iv", "touchSlopDetector$iv", "dragEvent$iv", "touchSlop$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "F$0", "L$0", "L$1", "L$2", "L$3", "L$4", "F$0"}, v = 1)
    static final class i extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f9310a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f9311b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f9312c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f9313d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f9314e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float f9315f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        /* synthetic */ Object f9316g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f9317h;

        i(Continuation<? super i> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f9316g = obj;
            this.f9317h |= Integer.MIN_VALUE;
            return x1.F(null, 0L, null, this);
        }
    }

    /* JADX INFO: compiled from: DragGestureDetector.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", f = "DragGestureDetector.kt", i = {0, 0}, l = {1159}, m = "awaitVerticalDragOrCancellation-rnUCldI", n = {"$this$awaitDragOrUp_u2djO51t88$iv", "pointer$iv"}, s = {"L$0", "L$1"}, v = 1)
    static final class j extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f9318a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f9319b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f9320c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f9321d;

        j(Continuation<? super j> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f9320c = obj;
            this.f9321d |= Integer.MIN_VALUE;
            return x1.G(null, 0L, this);
        }
    }

    /* JADX INFO: compiled from: DragGestureDetector.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", f = "DragGestureDetector.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {1172, 1216}, m = "awaitVerticalPointerSlopOrCancellation-gDDlDlE", n = {"onPointerSlopReached", "$this$awaitPointerSlopOrCancellation_u2d6ksA65w_u24default$iv", "pointer$iv", "touchSlopDetector$iv", "touchSlop$iv", "onPointerSlopReached", "$this$awaitPointerSlopOrCancellation_u2d6ksA65w_u24default$iv", "pointer$iv", "touchSlopDetector$iv", "dragEvent$iv", "touchSlop$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "F$0", "L$0", "L$1", "L$2", "L$3", "L$4", "F$0"}, v = 1)
    static final class k extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f9322a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f9323b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f9324c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f9325d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f9326e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float f9327f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        /* synthetic */ Object f9328g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f9329h;

        k(Continuation<? super k> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f9328g = obj;
            this.f9329h |= Integer.MIN_VALUE;
            return x1.H(null, 0L, 0, null, this);
        }
    }

    /* JADX INFO: compiled from: DragGestureDetector.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", f = "DragGestureDetector.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {1172, 1216}, m = "awaitVerticalTouchSlopOrCancellation-jO51t88", n = {"onTouchSlopReached", "$this$awaitPointerSlopOrCancellation_u2d6ksA65w_u24default$iv", "pointer$iv", "touchSlopDetector$iv", "touchSlop$iv", "onTouchSlopReached", "$this$awaitPointerSlopOrCancellation_u2d6ksA65w_u24default$iv", "pointer$iv", "touchSlopDetector$iv", "dragEvent$iv", "touchSlop$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "F$0", "L$0", "L$1", "L$2", "L$3", "L$4", "F$0"}, v = 1)
    static final class l extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f9330a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f9331b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f9332c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f9333d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f9334e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float f9335f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        /* synthetic */ Object f9336g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f9337h;

        l(Continuation<? super l> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f9336g = obj;
            this.f9337h |= Integer.MIN_VALUE;
            return x1.I(null, 0L, null, this);
        }
    }

    /* JADX INFO: compiled from: DragGestureDetector.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/c;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/c;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$13", f = "DragGestureDetector.kt", i = {0}, l = {248, 249}, m = "invokeSuspend", n = {"$this$awaitEachGesture"}, s = {"L$0"}, v = 1)
    static final class m extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.c, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f9338b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f9339c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function0<Boolean> f9340d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ u3 f9341e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function3<androidx.compose.ui.input.pointer.f0, androidx.compose.ui.input.pointer.f0, o0.g, Unit> f9342f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.ui.input.pointer.f0, o0.g, Unit> f9343g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f9344h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Function1<androidx.compose.ui.input.pointer.f0, Unit> f9345i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        m(Function0<Boolean> function0, u3 u3Var, Function3<? super androidx.compose.ui.input.pointer.f0, ? super androidx.compose.ui.input.pointer.f0, ? super o0.g, Unit> function3, Function2<? super androidx.compose.ui.input.pointer.f0, ? super o0.g, Unit> function2, Function0<Unit> function02, Function1<? super androidx.compose.ui.input.pointer.f0, Unit> function1, Continuation<? super m> continuation) {
            super(2, continuation);
            this.f9340d = function0;
            this.f9341e = u3Var;
            this.f9342f = function3;
            this.f9343g = function2;
            this.f9344h = function02;
            this.f9345i = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            m mVar = new m(this.f9340d, this.f9341e, this.f9342f, this.f9343g, this.f9344h, this.f9345i, continuation);
            mVar.f9339c = obj;
            return mVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0050, code lost:
        
            if (androidx.compose.foundation.gestures.x1.s0(r3, (androidx.compose.ui.input.pointer.f0) r13, r5, r6, r7, r8, r9, r10, r12) == r0) goto L16;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            androidx.compose.ui.input.pointer.c cVar;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f9338b;
            if (i10 == 0) {
                ResultKt.n(obj);
                cVar = (androidx.compose.ui.input.pointer.c) this.f9339c;
                androidx.compose.ui.input.pointer.u uVar = androidx.compose.ui.input.pointer.u.Initial;
                this.f9339c = cVar;
                this.f9338b = 1;
                obj = j5.d(cVar, false, uVar, this);
                if (obj != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return Unit.f107790a;
            }
            cVar = (androidx.compose.ui.input.pointer.c) this.f9339c;
            ResultKt.n(obj);
            androidx.compose.ui.input.pointer.c cVar2 = cVar;
            Function0<Boolean> function0 = this.f9340d;
            u3 u3Var = this.f9341e;
            Function3<androidx.compose.ui.input.pointer.f0, androidx.compose.ui.input.pointer.f0, o0.g, Unit> function3 = this.f9342f;
            Function2<androidx.compose.ui.input.pointer.f0, o0.g, Unit> function2 = this.f9343g;
            Function0<Unit> function02 = this.f9344h;
            Function1<androidx.compose.ui.input.pointer.f0, Unit> function1 = this.f9345i;
            this.f9339c = null;
            this.f9338b = 2;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(androidx.compose.ui.input.pointer.c cVar, Continuation<? super Unit> continuation) {
            return ((m) create(cVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: DragGestureDetector.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/c;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/c;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGesturesAfterLongPress$5", f = "DragGestureDetector.kt", i = {0, 1, 2}, l = {androidx.media3.exoplayer.i5.R0, 385, 390}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "$this$awaitEachGesture"}, s = {"L$0", "L$0", "L$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nDragGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGesturesAfterLongPress$5\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,1156:1\n35#2,5:1157\n*S KotlinDebug\n*F\n+ 1 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGesturesAfterLongPress$5\n*L\n396#1:1157,5\n*E\n"})
    static final class n extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.c, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f9346b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f9347c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function1<o0.g, Unit> f9348d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f9349e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f9350f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.ui.input.pointer.f0, o0.g, Unit> f9351g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        n(Function1<? super o0.g, Unit> function1, Function0<Unit> function0, Function0<Unit> function02, Function2<? super androidx.compose.ui.input.pointer.f0, ? super o0.g, Unit> function2, Continuation<? super n> continuation) {
            super(2, continuation);
            this.f9348d = function1;
            this.f9349e = function0;
            this.f9350f = function02;
            this.f9351g = function2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit n(Function2 function2, androidx.compose.ui.input.pointer.f0 f0Var) {
            function2.invoke(f0Var, o0.g.d(androidx.compose.ui.input.pointer.t.k(f0Var)));
            f0Var.a();
            return Unit.f107790a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            n nVar = new n(this.f9348d, this.f9349e, this.f9350f, this.f9351g, continuation);
            nVar.f9347c = obj;
            return nVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x0061  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0062 A[Catch: CancellationException -> 0x00b4, PHI: r1 r8 r12
          0x0062: PHI (r1v8 androidx.compose.ui.input.pointer.c) = (r1v4 androidx.compose.ui.input.pointer.c), (r1v9 androidx.compose.ui.input.pointer.c) binds: [B:16:0x002d, B:28:0x005f] A[DONT_GENERATE, DONT_INLINE]
          0x0062: PHI (r8v6 androidx.compose.foundation.gestures.x1$n) = (r8v2 androidx.compose.foundation.gestures.x1$n), (r8v7 androidx.compose.foundation.gestures.x1$n) binds: [B:16:0x002d, B:28:0x005f] A[DONT_GENERATE, DONT_INLINE]
          0x0062: PHI (r12v12 java.lang.Object) = (r12v0 java.lang.Object), (r12v18 java.lang.Object) binds: [B:16:0x002d, B:28:0x005f] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {CancellationException -> 0x00b4, blocks: (B:36:0x008a, B:38:0x0092, B:40:0x00a4, B:42:0x00b0, B:45:0x00b7, B:46:0x00ba, B:47:0x00c0, B:30:0x0062, B:32:0x0066, B:27:0x0051, B:23:0x0049), top: B:57:0x0049 }] */
        /* JADX WARN: Removed duplicated region for block: B:32:0x0066 A[Catch: CancellationException -> 0x00b4, TryCatch #2 {CancellationException -> 0x00b4, blocks: (B:36:0x008a, B:38:0x0092, B:40:0x00a4, B:42:0x00b0, B:45:0x00b7, B:46:0x00ba, B:47:0x00c0, B:30:0x0062, B:32:0x0066, B:27:0x0051, B:23:0x0049), top: B:57:0x0049 }] */
        /* JADX WARN: Removed duplicated region for block: B:38:0x0092 A[Catch: CancellationException -> 0x00b4, TryCatch #2 {CancellationException -> 0x00b4, blocks: (B:36:0x008a, B:38:0x0092, B:40:0x00a4, B:42:0x00b0, B:45:0x00b7, B:46:0x00ba, B:47:0x00c0, B:30:0x0062, B:32:0x0066, B:27:0x0051, B:23:0x0049), top: B:57:0x0049 }] */
        /* JADX WARN: Removed duplicated region for block: B:47:0x00c0 A[Catch: CancellationException -> 0x00b4, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x00b4, blocks: (B:36:0x008a, B:38:0x0092, B:40:0x00a4, B:42:0x00b0, B:45:0x00b7, B:46:0x00ba, B:47:0x00c0, B:30:0x0062, B:32:0x0066, B:27:0x0051, B:23:0x0049), top: B:57:0x0049 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            CancellationException cancellationException;
            n nVar;
            androidx.compose.ui.input.pointer.c cVar;
            androidx.compose.ui.input.pointer.c cVar2;
            androidx.compose.ui.input.pointer.f0 f0Var;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f9346b;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.ui.input.pointer.c cVar3 = (androidx.compose.ui.input.pointer.c) this.f9347c;
                try {
                    this.f9347c = cVar3;
                    this.f9346b = 1;
                    nVar = this;
                } catch (CancellationException e10) {
                    e = e10;
                    nVar = this;
                }
                try {
                    obj = j5.f(cVar3, false, null, nVar, 2, null);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    cVar = cVar3;
                    long jU = ((androidx.compose.ui.input.pointer.f0) obj).u();
                    nVar.f9347c = cVar;
                    nVar.f9346b = 2;
                    obj = x1.B(cVar, jU, this);
                    if (obj == coroutineSingletons) {
                    }
                    return coroutineSingletons;
                } catch (CancellationException e11) {
                    e = e11;
                    cancellationException = e;
                    nVar.f9350f.invoke();
                    throw cancellationException;
                }
            }
            try {
                if (i10 == 1) {
                    cVar = (androidx.compose.ui.input.pointer.c) this.f9347c;
                    ResultKt.n(obj);
                    nVar = this;
                    long jU2 = ((androidx.compose.ui.input.pointer.f0) obj).u();
                    nVar.f9347c = cVar;
                    nVar.f9346b = 2;
                    obj = x1.B(cVar, jU2, this);
                    if (obj == coroutineSingletons) {
                        f0Var = (androidx.compose.ui.input.pointer.f0) obj;
                        if (f0Var != null) {
                        }
                    }
                    return coroutineSingletons;
                }
                if (i10 == 2) {
                    cVar = (androidx.compose.ui.input.pointer.c) this.f9347c;
                    ResultKt.n(obj);
                    nVar = this;
                    f0Var = (androidx.compose.ui.input.pointer.f0) obj;
                    if (f0Var != null) {
                        nVar.f9348d.invoke(o0.g.d(f0Var.x()));
                        long jU3 = f0Var.u();
                        final Function2<androidx.compose.ui.input.pointer.f0, o0.g, Unit> function2 = nVar.f9351g;
                        Function1 function1 = new Function1() { // from class: androidx.compose.foundation.gestures.y1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return x1.n.n(function2, (androidx.compose.ui.input.pointer.f0) obj2);
                            }
                        };
                        nVar.f9347c = cVar;
                        nVar.f9346b = 3;
                        obj = x1.o0(cVar, jU3, function1, this);
                        if (obj != coroutineSingletons) {
                            cVar2 = cVar;
                            if (((Boolean) obj).booleanValue()) {
                            }
                        }
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    cVar2 = (androidx.compose.ui.input.pointer.c) this.f9347c;
                    ResultKt.n(obj);
                    nVar = this;
                    if (((Boolean) obj).booleanValue()) {
                        nVar.f9350f.invoke();
                    } else {
                        List<androidx.compose.ui.input.pointer.f0> listE = cVar2.Z8().e();
                        int size = listE.size();
                        for (int i11 = 0; i11 < size; i11++) {
                            androidx.compose.ui.input.pointer.f0 f0Var2 = listE.get(i11);
                            if (androidx.compose.ui.input.pointer.t.d(f0Var2)) {
                                f0Var2.a();
                            }
                        }
                        nVar.f9349e.invoke();
                    }
                }
            } catch (CancellationException e12) {
                cancellationException = e12;
                nVar = this;
                nVar.f9350f.invoke();
                throw cancellationException;
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(androidx.compose.ui.input.pointer.c cVar, Continuation<? super Unit> continuation) {
            return ((n) create(cVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: DragGestureDetector.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/c;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/c;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$detectHorizontalDragGestures$5", f = "DragGestureDetector.kt", i = {0, 1, 1}, l = {727, 730, 738}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "overSlop"}, s = {"L$0", "L$0", "L$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nDragGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/DragGestureDetectorKt$detectHorizontalDragGestures$5\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,1156:1\n65#2:1157\n60#3:1158\n23#4:1159\n*S KotlinDebug\n*F\n+ 1 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/DragGestureDetectorKt$detectHorizontalDragGestures$5\n*L\n739#1:1157\n739#1:1158\n739#1:1159\n*E\n"})
    static final class o extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.c, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f9352b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f9353c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private /* synthetic */ Object f9354d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function1<o0.g, Unit> f9355e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.ui.input.pointer.f0, Float, Unit> f9356f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f9357g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f9358h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        o(Function1<? super o0.g, Unit> function1, Function2<? super androidx.compose.ui.input.pointer.f0, ? super Float, Unit> function2, Function0<Unit> function0, Function0<Unit> function02, Continuation<? super o> continuation) {
            super(2, continuation);
            this.f9355e = function1;
            this.f9356f = function2;
            this.f9357g = function0;
            this.f9358h = function02;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit q(Ref.FloatRef floatRef, androidx.compose.ui.input.pointer.f0 f0Var, float f10) {
            f0Var.a();
            floatRef.f108333a = f10;
            return Unit.f107790a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit z(Function2 function2, androidx.compose.ui.input.pointer.f0 f0Var) {
            function2.invoke(f0Var, Float.valueOf(Float.intBitsToFloat((int) (androidx.compose.ui.input.pointer.t.k(f0Var) >> 32))));
            f0Var.a();
            return Unit.f107790a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            o oVar = new o(this.f9355e, this.f9356f, this.f9357g, this.f9358h, continuation);
            oVar.f9354d = obj;
            return oVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x00a4, code lost:
        
            if (r13 == r0) goto L24;
         */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0075  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            o oVar;
            androidx.compose.ui.input.pointer.c cVar;
            final Ref.FloatRef floatRef;
            o oVar2;
            androidx.compose.ui.input.pointer.c cVar2;
            androidx.compose.ui.input.pointer.f0 f0Var;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f9353c;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.ui.input.pointer.c cVar3 = (androidx.compose.ui.input.pointer.c) this.f9354d;
                this.f9354d = cVar3;
                this.f9353c = 1;
                oVar = this;
                obj = j5.f(cVar3, false, null, oVar, 2, null);
                if (obj != coroutineSingletons) {
                    cVar = cVar3;
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    oVar2 = this;
                    if (((Boolean) obj).booleanValue()) {
                        oVar2.f9357g.invoke();
                    } else {
                        oVar2.f9358h.invoke();
                    }
                    return Unit.f107790a;
                }
                floatRef = (Ref.FloatRef) this.f9352b;
                cVar2 = (androidx.compose.ui.input.pointer.c) this.f9354d;
                ResultKt.n(obj);
                oVar2 = this;
                f0Var = (androidx.compose.ui.input.pointer.f0) obj;
                if (f0Var != null) {
                    oVar2.f9355e.invoke(o0.g.d(f0Var.x()));
                    oVar2.f9356f.invoke(f0Var, new Float(floatRef.f108333a));
                    long jU = f0Var.u();
                    final Function2<androidx.compose.ui.input.pointer.f0, Float, Unit> function2 = oVar2.f9356f;
                    Function1 function1 = new Function1() { // from class: androidx.compose.foundation.gestures.a2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return x1.o.z(function2, (androidx.compose.ui.input.pointer.f0) obj2);
                        }
                    };
                    oVar2.f9354d = null;
                    oVar2.f9352b = null;
                    oVar2.f9353c = 3;
                    obj = x1.p0(cVar2, jU, function1, this);
                }
                return Unit.f107790a;
            }
            androidx.compose.ui.input.pointer.c cVar4 = (androidx.compose.ui.input.pointer.c) this.f9354d;
            ResultKt.n(obj);
            oVar = this;
            cVar = cVar4;
            androidx.compose.ui.input.pointer.f0 f0Var2 = (androidx.compose.ui.input.pointer.f0) obj;
            floatRef = new Ref.FloatRef();
            o oVar3 = oVar;
            long jU2 = f0Var2.u();
            int iG = f0Var2.G();
            Function2 function22 = new Function2() { // from class: androidx.compose.foundation.gestures.z1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return x1.o.q(floatRef, (androidx.compose.ui.input.pointer.f0) obj2, ((Float) obj3).floatValue());
                }
            };
            oVar3.f9354d = cVar;
            oVar3.f9352b = floatRef;
            oVar3.f9353c = 2;
            obj = x1.z(cVar, jU2, iG, function22, oVar3);
            oVar2 = oVar3;
            if (obj != coroutineSingletons) {
                cVar2 = cVar;
                f0Var = (androidx.compose.ui.input.pointer.f0) obj;
                if (f0Var != null) {
                }
                return Unit.f107790a;
            }
            return coroutineSingletons;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public final Object invoke(androidx.compose.ui.input.pointer.c cVar, Continuation<? super Unit> continuation) {
            return ((o) create(cVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: DragGestureDetector.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/c;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/c;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$detectVerticalDragGestures$5", f = "DragGestureDetector.kt", i = {0, 1, 1}, l = {558, 561, 569}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "overSlop"}, s = {"L$0", "L$0", "L$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nDragGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/DragGestureDetectorKt$detectVerticalDragGestures$5\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,1156:1\n69#2:1157\n70#3:1158\n23#4:1159\n*S KotlinDebug\n*F\n+ 1 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/DragGestureDetectorKt$detectVerticalDragGestures$5\n*L\n570#1:1157\n570#1:1158\n570#1:1159\n*E\n"})
    static final class p extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.c, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f9359b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f9360c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private /* synthetic */ Object f9361d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function1<o0.g, Unit> f9362e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.ui.input.pointer.f0, Float, Unit> f9363f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f9364g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f9365h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        p(Function1<? super o0.g, Unit> function1, Function2<? super androidx.compose.ui.input.pointer.f0, ? super Float, Unit> function2, Function0<Unit> function0, Function0<Unit> function02, Continuation<? super p> continuation) {
            super(2, continuation);
            this.f9362e = function1;
            this.f9363f = function2;
            this.f9364g = function0;
            this.f9365h = function02;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit q(Ref.FloatRef floatRef, androidx.compose.ui.input.pointer.f0 f0Var, float f10) {
            f0Var.a();
            floatRef.f108333a = f10;
            return Unit.f107790a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit z(Function2 function2, androidx.compose.ui.input.pointer.f0 f0Var) {
            function2.invoke(f0Var, Float.valueOf(Float.intBitsToFloat((int) (androidx.compose.ui.input.pointer.t.k(f0Var) & 4294967295L))));
            f0Var.a();
            return Unit.f107790a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            p pVar = new p(this.f9362e, this.f9363f, this.f9364g, this.f9365h, continuation);
            pVar.f9361d = obj;
            return pVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x00a4, code lost:
        
            if (r13 == r0) goto L24;
         */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0075  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            p pVar;
            androidx.compose.ui.input.pointer.c cVar;
            final Ref.FloatRef floatRef;
            p pVar2;
            androidx.compose.ui.input.pointer.c cVar2;
            androidx.compose.ui.input.pointer.f0 f0Var;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f9360c;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.ui.input.pointer.c cVar3 = (androidx.compose.ui.input.pointer.c) this.f9361d;
                this.f9361d = cVar3;
                this.f9360c = 1;
                pVar = this;
                obj = j5.f(cVar3, false, null, pVar, 2, null);
                if (obj != coroutineSingletons) {
                    cVar = cVar3;
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    pVar2 = this;
                    if (((Boolean) obj).booleanValue()) {
                        pVar2.f9364g.invoke();
                    } else {
                        pVar2.f9365h.invoke();
                    }
                    return Unit.f107790a;
                }
                floatRef = (Ref.FloatRef) this.f9359b;
                cVar2 = (androidx.compose.ui.input.pointer.c) this.f9361d;
                ResultKt.n(obj);
                pVar2 = this;
                f0Var = (androidx.compose.ui.input.pointer.f0) obj;
                if (f0Var != null) {
                    pVar2.f9362e.invoke(o0.g.d(f0Var.x()));
                    pVar2.f9363f.invoke(f0Var, new Float(floatRef.f108333a));
                    long jU = f0Var.u();
                    final Function2<androidx.compose.ui.input.pointer.f0, Float, Unit> function2 = pVar2.f9363f;
                    Function1 function1 = new Function1() { // from class: androidx.compose.foundation.gestures.c2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return x1.p.z(function2, (androidx.compose.ui.input.pointer.f0) obj2);
                        }
                    };
                    pVar2.f9361d = null;
                    pVar2.f9359b = null;
                    pVar2.f9360c = 3;
                    obj = x1.t0(cVar2, jU, function1, this);
                }
                return Unit.f107790a;
            }
            androidx.compose.ui.input.pointer.c cVar4 = (androidx.compose.ui.input.pointer.c) this.f9361d;
            ResultKt.n(obj);
            pVar = this;
            cVar = cVar4;
            androidx.compose.ui.input.pointer.f0 f0Var2 = (androidx.compose.ui.input.pointer.f0) obj;
            floatRef = new Ref.FloatRef();
            p pVar3 = pVar;
            long jU2 = f0Var2.u();
            int iG = f0Var2.G();
            Function2 function22 = new Function2() { // from class: androidx.compose.foundation.gestures.b2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return x1.p.q(floatRef, (androidx.compose.ui.input.pointer.f0) obj2, ((Float) obj3).floatValue());
                }
            };
            pVar3.f9361d = cVar;
            pVar3.f9359b = floatRef;
            pVar3.f9360c = 2;
            obj = x1.H(cVar, jU2, iG, function22, pVar3);
            pVar2 = pVar3;
            if (obj != coroutineSingletons) {
                cVar2 = cVar;
                f0Var = (androidx.compose.ui.input.pointer.f0) obj;
                if (f0Var != null) {
                }
                return Unit.f107790a;
            }
            return coroutineSingletons;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public final Object invoke(androidx.compose.ui.input.pointer.c cVar, Continuation<? super Unit> continuation) {
            return ((p) create(cVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: DragGestureDetector.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", f = "DragGestureDetector.kt", i = {0, 0}, l = {org.objectweb.asm.w.Y1}, m = "drag-jO51t88", n = {"$this$drag_u2djO51t88", "onDrag"}, s = {"L$0", "L$1"}, v = 1)
    static final class q extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f9366a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f9367b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f9368c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f9369d;

        q(Continuation<? super q> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f9368c = obj;
            this.f9369d |= Integer.MIN_VALUE;
            return x1.o0(null, 0L, null, this);
        }
    }

    /* JADX INFO: compiled from: DragGestureDetector.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", f = "DragGestureDetector.kt", i = {0, 0, 0, 0, 0, 0}, l = {1159}, m = "drag-VnAYq1g", n = {"$this$drag_u2dVnAYq1g", "onDrag", "orientation", "motionConsumed", "$this$awaitDragOrUp_u2djO51t88$iv", "pointer$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5"}, v = 1)
    @SourceDebugExtension({"SMAP\nDragGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/DragGestureDetectorKt$drag$2\n*L\n1#1,1156:1\n*E\n"})
    static final class r extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f9370a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f9371b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f9372c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f9373d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f9374e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f9375f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        /* synthetic */ Object f9376g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f9377h;

        r(Continuation<? super r> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f9376g = obj;
            this.f9377h |= Integer.MIN_VALUE;
            return x1.m0(null, 0L, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: DragGestureDetector.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", f = "DragGestureDetector.kt", i = {0, 0, 0, 0, 0}, l = {1166}, m = "horizontalDrag-jO51t88", n = {"onDrag", "$this$drag_u2dVnAYq1g$iv", "orientation$iv", "$this$awaitDragOrUp_u2djO51t88$iv$iv", "pointer$iv$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"}, v = 1)
    static final class s extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f9378a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f9379b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f9380c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f9381d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f9382e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        /* synthetic */ Object f9383f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f9384g;

        s(Continuation<? super s> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f9383f = obj;
            this.f9384g |= Integer.MIN_VALUE;
            return x1.p0(null, 0L, null, this);
        }
    }

    /* JADX INFO: compiled from: DragGestureDetector.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", f = "DragGestureDetector.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6}, l = {284, 1172, 1213, 307, 1252, 1294, 1306}, m = "processDragGesture", n = {"$this$processDragGesture", "initialDown", "orientationLock", "onDragStart", "onDrag", "onDragCancel", "onDragEnd", "awaitTouchSlop", "$this$processDragGesture", "orientationLock", "onDragStart", "onDrag", "onDragCancel", "onDragEnd", "down", "overSlop", "$this$awaitPointerSlopOrCancellation_u2d6ksA65w_u24default$iv", "pointer$iv", "touchSlopDetector$iv", "touchSlop$iv", "$this$processDragGesture", "orientationLock", "onDragStart", "onDrag", "onDragCancel", "onDragEnd", "down", "overSlop", "$this$awaitPointerSlopOrCancellation_u2d6ksA65w_u24default$iv", "pointer$iv", "touchSlopDetector$iv", "dragEvent$iv", "touchSlop$iv", "$this$processDragGesture", "orientationLock", "onDragStart", "onDrag", "onDragCancel", "onDragEnd", "down", "drag", "overSlop", "$this$processDragGesture", "orientationLock", "onDragStart", "onDrag", "onDragCancel", "onDragEnd", "down", "overSlop", "$this$awaitPointerSlopOrCancellation_u2d6ksA65w$iv", "pointer$iv", "touchSlopDetector$iv", "touchSlop$iv", "$this$processDragGesture", "orientationLock", "onDragStart", "onDrag", "onDragCancel", "onDragEnd", "down", "overSlop", "$this$awaitPointerSlopOrCancellation_u2d6ksA65w$iv", "pointer$iv", "touchSlopDetector$iv", "dragEvent$iv", "touchSlop$iv", "onDrag", "onDragCancel", "onDragEnd", "$this$drag_u2dVnAYq1g$iv", "$this$awaitDragOrUp_u2djO51t88$iv$iv", "pointer$iv$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "F$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "F$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "F$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "F$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"}, v = 1)
    static final class t extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f9385a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f9386b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f9387c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f9388d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f9389e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f9390f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f9391g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Object f9392h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Object f9393i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f9394j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f9395k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Object f9396l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f9397m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        float f9398n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        /* synthetic */ Object f9399o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f9400p;

        t(Continuation<? super t> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f9399o = obj;
            this.f9400p |= Integer.MIN_VALUE;
            return x1.s0(null, null, null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: DragGestureDetector.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", f = "DragGestureDetector.kt", i = {0, 0, 0, 0, 0}, l = {1166}, m = "verticalDrag-jO51t88", n = {"onDrag", "$this$drag_u2dVnAYq1g$iv", "orientation$iv", "$this$awaitDragOrUp_u2djO51t88$iv$iv", "pointer$iv$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"}, v = 1)
    static final class u extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f9401a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f9402b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f9403c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f9404d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f9405e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        /* synthetic */ Object f9406f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f9407g;

        u(Continuation<? super u> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f9406f = obj;
            this.f9407g |= Integer.MIN_VALUE;
            return x1.t0(null, 0L, null, this);
        }
    }

    static {
        float f10 = (float) 0.125d;
        f9254a = f10;
        float f11 = 18;
        f9255b = f11;
        f9256c = f10 / f11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x0194 -> B:61:0x0199). Please report as a decompilation issue!!! */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A(@qd.l androidx.compose.ui.input.pointer.c cVar, long j10, @qd.l Function2<? super androidx.compose.ui.input.pointer.f0, ? super Float, Unit> function2, @qd.l Continuation<? super androidx.compose.ui.input.pointer.f0> continuation) {
        e eVar;
        float fR0;
        Ref.LongRef longRef;
        Function2<? super androidx.compose.ui.input.pointer.f0, ? super Float, Unit> function22;
        e eVar2;
        o5 o5Var;
        androidx.compose.ui.input.pointer.c cVar2;
        float f10;
        o5 o5Var2;
        int size;
        int i10;
        androidx.compose.ui.input.pointer.f0 f0Var;
        androidx.compose.ui.input.pointer.f0 f0Var2;
        androidx.compose.ui.input.pointer.f0 f0Var3;
        int i11;
        Object objX1;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i12 = eVar.f9289h;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                eVar.f9289h = i12 - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        }
        Object obj = eVar.f9288g;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i13 = eVar.f9289h;
        int i14 = 1;
        androidx.compose.ui.input.pointer.u uVar = null;
        Object[] objArr = 0;
        if (i13 == 0) {
            ResultKt.n(obj);
            androidx.compose.ui.input.pointer.t0.f33964b.getClass();
            int i15 = androidx.compose.ui.input.pointer.t0.f33966d;
            u3 u3Var = u3.Horizontal;
            o0.g.f114490b.getClass();
            long j11 = o0.g.f114491c;
            if (q0(cVar.Z8(), j10)) {
                return null;
            }
            fR0 = r0(cVar.c(), i15);
            longRef = new Ref.LongRef();
            longRef.f108335a = j10;
            o5 o5Var3 = new o5(u3Var, j11, objArr == true ? 1 : 0);
            function22 = function2;
            eVar2 = eVar;
            o5Var = o5Var3;
            cVar2 = cVar;
            eVar2.f9282a = function22;
            eVar2.f9283b = cVar2;
            eVar2.f9284c = longRef;
            eVar2.f9285d = o5Var;
            eVar2.f9286e = uVar;
            eVar2.f9287f = fR0;
            eVar2.f9289h = i14;
            objX1 = androidx.compose.ui.input.pointer.c.x1(cVar2, uVar, eVar2, i14, uVar);
            if (objX1 != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i13 == 1) {
            float f11 = eVar.f9287f;
            o5 o5Var4 = (o5) eVar.f9285d;
            Ref.LongRef longRef2 = (Ref.LongRef) eVar.f9284c;
            androidx.compose.ui.input.pointer.c cVar3 = (androidx.compose.ui.input.pointer.c) eVar.f9283b;
            Function2<? super androidx.compose.ui.input.pointer.f0, ? super Float, Unit> function23 = (Function2) eVar.f9282a;
            ResultKt.n(obj);
            f10 = f11;
            o5Var2 = o5Var4;
            longRef = longRef2;
            cVar2 = cVar3;
            function22 = function23;
            eVar2 = eVar;
            androidx.compose.ui.input.pointer.s sVar = (androidx.compose.ui.input.pointer.s) obj;
            List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
            size = listE.size();
            int i16 = 0;
            i10 = 0;
            while (true) {
                if (i10 < size) {
                }
                i10++;
                size = i11;
            }
            f0Var2 = f0Var;
            if (f0Var2 != null) {
                if (androidx.compose.ui.input.pointer.t.e(f0Var2)) {
                }
                eVar2.f9282a = function22;
                eVar2.f9283b = cVar2;
                eVar2.f9284c = longRef;
                eVar2.f9285d = o5Var;
                eVar2.f9286e = uVar;
                eVar2.f9287f = fR0;
                eVar2.f9289h = i14;
                objX1 = androidx.compose.ui.input.pointer.c.x1(cVar2, uVar, eVar2, i14, uVar);
                if (objX1 != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            return null;
        }
        if (i13 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        float f12 = eVar.f9287f;
        androidx.compose.ui.input.pointer.f0 f0Var4 = (androidx.compose.ui.input.pointer.f0) eVar.f9286e;
        o5 o5Var5 = (o5) eVar.f9285d;
        Ref.LongRef longRef3 = (Ref.LongRef) eVar.f9284c;
        androidx.compose.ui.input.pointer.c cVar4 = (androidx.compose.ui.input.pointer.c) eVar.f9283b;
        Function2<? super androidx.compose.ui.input.pointer.f0, ? super Float, Unit> function24 = (Function2) eVar.f9282a;
        ResultKt.n(obj);
        eVar2 = eVar;
        o5Var = o5Var5;
        fR0 = f12;
        cVar2 = cVar4;
        if (!f0Var4.J()) {
            function22 = function24;
            uVar = null;
            longRef = longRef3;
            eVar2.f9282a = function22;
            eVar2.f9283b = cVar2;
            eVar2.f9284c = longRef;
            eVar2.f9285d = o5Var;
            eVar2.f9286e = uVar;
            eVar2.f9287f = fR0;
            eVar2.f9289h = i14;
            objX1 = androidx.compose.ui.input.pointer.c.x1(cVar2, uVar, eVar2, i14, uVar);
            if (objX1 != coroutineSingletons) {
                f10 = fR0;
                o5Var2 = o5Var;
                obj = objX1;
                androidx.compose.ui.input.pointer.s sVar2 = (androidx.compose.ui.input.pointer.s) obj;
                List<androidx.compose.ui.input.pointer.f0> listE2 = sVar2.e();
                size = listE2.size();
                int i162 = 0;
                i10 = 0;
                while (true) {
                    if (i10 < size) {
                        f0Var = null;
                        break;
                    }
                    f0Var = listE2.get(i10);
                    i11 = size;
                    if (androidx.compose.ui.input.pointer.e0.d(f0Var.u(), longRef.f108335a)) {
                        break;
                    }
                    i10++;
                    size = i11;
                }
                f0Var2 = f0Var;
                if (f0Var2 != null && !f0Var2.J()) {
                    if (androidx.compose.ui.input.pointer.t.e(f0Var2)) {
                        long jE = o5.e(o5Var2, androidx.compose.ui.input.pointer.t.m(f0Var2), f10, false, 4, null);
                        if ((9223372034707292159L & jE) != o0.d.f114479d) {
                            function22.invoke(f0Var2, new Float(Float.intBitsToFloat((int) (jE >> 32))));
                            if (f0Var2.J()) {
                                return f0Var2;
                            }
                            i14 = 1;
                            o5.i(o5Var2, 0L, 1, null);
                            o5Var = o5Var2;
                            fR0 = f10;
                            uVar = null;
                        } else {
                            i14 = 1;
                            androidx.compose.ui.input.pointer.u uVar2 = androidx.compose.ui.input.pointer.u.Final;
                            eVar2.f9282a = function22;
                            eVar2.f9283b = cVar2;
                            eVar2.f9284c = longRef;
                            eVar2.f9285d = o5Var2;
                            eVar2.f9286e = f0Var2;
                            eVar2.f9287f = f10;
                            eVar2.f9289h = 2;
                            if (cVar2.W8(uVar2, eVar2) != coroutineSingletons) {
                                longRef3 = longRef;
                                fR0 = f10;
                                function24 = function22;
                                f0Var4 = f0Var2;
                                o5Var = o5Var2;
                                if (!f0Var4.J()) {
                                }
                            }
                        }
                    } else {
                        List<androidx.compose.ui.input.pointer.f0> listE3 = sVar2.e();
                        int size2 = listE3.size();
                        while (true) {
                            if (i162 >= size2) {
                                f0Var3 = null;
                                break;
                            }
                            f0Var3 = listE3.get(i162);
                            if (f0Var3.z()) {
                                break;
                            }
                            i162++;
                        }
                        androidx.compose.ui.input.pointer.f0 f0Var5 = f0Var3;
                        if (f0Var5 != null) {
                            longRef.f108335a = f0Var5.u();
                            i14 = 1;
                            o5Var = o5Var2;
                            fR0 = f10;
                            uVar = null;
                        }
                    }
                    eVar2.f9282a = function22;
                    eVar2.f9283b = cVar2;
                    eVar2.f9284c = longRef;
                    eVar2.f9285d = o5Var;
                    eVar2.f9286e = uVar;
                    eVar2.f9287f = fR0;
                    eVar2.f9289h = i14;
                    objX1 = androidx.compose.ui.input.pointer.c.x1(cVar2, uVar, eVar2, i14, uVar);
                    if (objX1 != coroutineSingletons) {
                    }
                }
            }
            return coroutineSingletons;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r10v3, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r11v3, types: [T, androidx.compose.ui.input.pointer.f0, java.lang.Object] */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object B(@qd.l androidx.compose.ui.input.pointer.c cVar, long j10, @qd.l Continuation<? super androidx.compose.ui.input.pointer.f0> continuation) {
        f fVar;
        androidx.compose.ui.input.pointer.f0 f0Var;
        Ref.BooleanRef booleanRef;
        Object obj;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i10 = fVar.f9294e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f9294e = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(continuation);
            }
        }
        Object obj2 = fVar.f9293d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = fVar.f9294e;
        try {
            if (i11 == 0) {
                ResultKt.n(obj2);
                if (q0(cVar.Z8(), j10)) {
                    return null;
                }
                List<androidx.compose.ui.input.pointer.f0> listE = cVar.Z8().e();
                int size = listE.size();
                int i12 = 0;
                while (true) {
                    if (i12 >= size) {
                        f0Var = null;
                        break;
                    }
                    f0Var = listE.get(i12);
                    if (androidx.compose.ui.input.pointer.e0.d(f0Var.u(), j10)) {
                        break;
                    }
                    i12++;
                }
                androidx.compose.ui.input.pointer.f0 f0Var2 = f0Var;
                if (f0Var2 == 0) {
                    return null;
                }
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                objectRef2.f108336a = f0Var2;
                long j11 = cVar.c().j();
                Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                g gVar = new g(booleanRef2, objectRef2, objectRef, null);
                fVar.f9290a = f0Var2;
                fVar.f9291b = objectRef;
                fVar.f9292c = booleanRef2;
                fVar.f9294e = 1;
                if (cVar.G2(j11, gVar, fVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                booleanRef = booleanRef2;
                j10 = objectRef;
                obj = f0Var2;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                booleanRef = (Ref.BooleanRef) fVar.f9292c;
                Ref.ObjectRef objectRef3 = (Ref.ObjectRef) fVar.f9291b;
                androidx.compose.ui.input.pointer.f0 f0Var3 = (androidx.compose.ui.input.pointer.f0) fVar.f9290a;
                ResultKt.n(obj2);
                j10 = objectRef3;
                obj = f0Var3;
            }
            if (!booleanRef.f108329a) {
                return null;
            }
            androidx.compose.ui.input.pointer.f0 f0Var4 = (androidx.compose.ui.input.pointer.f0) j10.f108336a;
            return f0Var4 == null ? obj : f0Var4;
        } catch (PointerEventTimeoutCancellationException unused) {
            androidx.compose.ui.input.pointer.f0 f0Var5 = (androidx.compose.ui.input.pointer.f0) j10.f108336a;
            return f0Var5 == null ? obj : f0Var5;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x0195 -> B:62:0x0199). Please report as a decompilation issue!!! */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object C(@qd.l androidx.compose.ui.input.pointer.c cVar, long j10, int i10, @qd.m u3 u3Var, long j11, @qd.l Function2<? super androidx.compose.ui.input.pointer.f0, ? super o0.g, Unit> function2, @qd.l Continuation<? super androidx.compose.ui.input.pointer.f0> continuation) {
        h hVar;
        float fR0;
        Function2<? super androidx.compose.ui.input.pointer.f0, ? super o0.g, Unit> function22;
        Ref.LongRef longRef;
        h hVar2;
        o5 o5Var;
        androidx.compose.ui.input.pointer.c cVar2;
        Ref.LongRef longRef2;
        androidx.compose.ui.input.pointer.c cVar3;
        Function2<? super androidx.compose.ui.input.pointer.f0, ? super o0.g, Unit> function23;
        o5 o5Var2;
        float f10;
        int size;
        int i11;
        androidx.compose.ui.input.pointer.f0 f0Var;
        androidx.compose.ui.input.pointer.f0 f0Var2;
        androidx.compose.ui.input.pointer.f0 f0Var3;
        int i12;
        Object objX1;
        if (continuation instanceof h) {
            hVar = (h) continuation;
            int i13 = hVar.f9309h;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                hVar.f9309h = i13 - Integer.MIN_VALUE;
            } else {
                hVar = new h(continuation);
            }
        }
        Object obj = hVar.f9308g;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i14 = hVar.f9309h;
        int i15 = 1;
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (i14 == 0) {
            ResultKt.n(obj);
            if (!q0(cVar.Z8(), j10)) {
                fR0 = r0(cVar.c(), i10);
                Ref.LongRef longRef3 = new Ref.LongRef();
                longRef3.f108335a = j10;
                function22 = function2;
                longRef = longRef3;
                hVar2 = hVar;
                o5Var = new o5(u3Var, j11, defaultConstructorMarker);
                cVar2 = cVar;
                hVar2.f9302a = cVar2;
                hVar2.f9303b = function22;
                hVar2.f9304c = longRef;
                hVar2.f9305d = o5Var;
                hVar2.f9306e = null;
                hVar2.f9307f = fR0;
                hVar2.f9309h = i15;
                objX1 = androidx.compose.ui.input.pointer.c.x1(cVar2, null, hVar2, i15, null);
                if (objX1 != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            return null;
        }
        if (i14 == 1) {
            f10 = hVar.f9307f;
            o5Var2 = (o5) hVar.f9305d;
            Ref.LongRef longRef4 = (Ref.LongRef) hVar.f9304c;
            function23 = (Function2) hVar.f9303b;
            cVar3 = (androidx.compose.ui.input.pointer.c) hVar.f9302a;
            ResultKt.n(obj);
            longRef2 = longRef4;
            hVar2 = hVar;
            Ref.LongRef longRef5 = longRef2;
            androidx.compose.ui.input.pointer.s sVar = (androidx.compose.ui.input.pointer.s) obj;
            List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
            size = listE.size();
            i11 = 0;
            while (true) {
                if (i11 < size) {
                }
                i11 = i12 + 1;
            }
            f0Var2 = f0Var;
            if (f0Var2 != null) {
                if (androidx.compose.ui.input.pointer.t.e(f0Var2)) {
                }
                hVar2.f9302a = cVar2;
                hVar2.f9303b = function22;
                hVar2.f9304c = longRef;
                hVar2.f9305d = o5Var;
                hVar2.f9306e = null;
                hVar2.f9307f = fR0;
                hVar2.f9309h = i15;
                objX1 = androidx.compose.ui.input.pointer.c.x1(cVar2, null, hVar2, i15, null);
                if (objX1 != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            return null;
        }
        if (i14 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        float f11 = hVar.f9307f;
        androidx.compose.ui.input.pointer.f0 f0Var4 = (androidx.compose.ui.input.pointer.f0) hVar.f9306e;
        o5 o5Var3 = (o5) hVar.f9305d;
        Ref.LongRef longRef6 = (Ref.LongRef) hVar.f9304c;
        Function2<? super androidx.compose.ui.input.pointer.f0, ? super o0.g, Unit> function24 = (Function2) hVar.f9303b;
        androidx.compose.ui.input.pointer.c cVar4 = (androidx.compose.ui.input.pointer.c) hVar.f9302a;
        ResultKt.n(obj);
        hVar2 = hVar;
        o5Var = o5Var3;
        fR0 = f11;
        cVar2 = cVar4;
        int i16 = 1;
        f0Var2 = f0Var4;
        char c10 = 2;
        Ref.LongRef longRef7 = longRef6;
        function23 = function24;
        if (!f0Var2.J()) {
            function22 = function23;
            longRef = longRef7;
            i15 = i16;
            hVar2.f9302a = cVar2;
            hVar2.f9303b = function22;
            hVar2.f9304c = longRef;
            hVar2.f9305d = o5Var;
            hVar2.f9306e = null;
            hVar2.f9307f = fR0;
            hVar2.f9309h = i15;
            objX1 = androidx.compose.ui.input.pointer.c.x1(cVar2, null, hVar2, i15, null);
            if (objX1 != coroutineSingletons) {
                cVar3 = cVar2;
                f10 = fR0;
                obj = objX1;
                longRef2 = longRef;
                function23 = function22;
                o5Var2 = o5Var;
                Ref.LongRef longRef52 = longRef2;
                androidx.compose.ui.input.pointer.s sVar2 = (androidx.compose.ui.input.pointer.s) obj;
                List<androidx.compose.ui.input.pointer.f0> listE2 = sVar2.e();
                size = listE2.size();
                i11 = 0;
                while (true) {
                    if (i11 < size) {
                        f0Var = null;
                        break;
                    }
                    f0Var = listE2.get(i11);
                    i12 = i11;
                    if (androidx.compose.ui.input.pointer.e0.d(f0Var.u(), longRef52.f108335a)) {
                        break;
                    }
                    i11 = i12 + 1;
                }
                f0Var2 = f0Var;
                if (f0Var2 != null && !f0Var2.J()) {
                    if (androidx.compose.ui.input.pointer.t.e(f0Var2)) {
                        float f12 = f10;
                        o5 o5Var4 = o5Var2;
                        long jE = o5.e(o5Var4, androidx.compose.ui.input.pointer.t.m(f0Var2), f12, false, 4, null);
                        fR0 = f12;
                        if ((9223372034707292159L & jE) != o0.d.f114479d) {
                            function23.invoke(f0Var2, o0.g.d(jE));
                            if (f0Var2.J()) {
                                return f0Var2;
                            }
                            o5.i(o5Var4, 0L, 1, null);
                            function22 = function23;
                            cVar2 = cVar3;
                            i15 = 1;
                            longRef = longRef52;
                            o5Var = o5Var4;
                        } else {
                            i16 = 1;
                            androidx.compose.ui.input.pointer.u uVar = androidx.compose.ui.input.pointer.u.Final;
                            hVar2.f9302a = cVar3;
                            hVar2.f9303b = function23;
                            hVar2.f9304c = longRef52;
                            hVar2.f9305d = o5Var4;
                            hVar2.f9306e = f0Var2;
                            hVar2.f9307f = fR0;
                            c10 = 2;
                            hVar2.f9309h = 2;
                            if (cVar3.W8(uVar, hVar2) != coroutineSingletons) {
                                longRef7 = longRef52;
                                o5Var = o5Var4;
                                cVar2 = cVar3;
                                if (!f0Var2.J()) {
                                }
                            }
                        }
                    } else {
                        List<androidx.compose.ui.input.pointer.f0> listE3 = sVar2.e();
                        int size2 = listE3.size();
                        int i17 = 0;
                        while (true) {
                            if (i17 >= size2) {
                                f0Var3 = null;
                                break;
                            }
                            f0Var3 = listE3.get(i17);
                            if (f0Var3.z()) {
                                break;
                            }
                            i17++;
                        }
                        androidx.compose.ui.input.pointer.f0 f0Var5 = f0Var3;
                        if (f0Var5 != null) {
                            longRef52.f108335a = f0Var5.u();
                            fR0 = f10;
                            o5 o5Var5 = o5Var2;
                            function22 = function23;
                            cVar2 = cVar3;
                            i15 = 1;
                            longRef = longRef52;
                            o5Var = o5Var5;
                        }
                    }
                    hVar2.f9302a = cVar2;
                    hVar2.f9303b = function22;
                    hVar2.f9304c = longRef;
                    hVar2.f9305d = o5Var;
                    hVar2.f9306e = null;
                    hVar2.f9307f = fR0;
                    hVar2.f9309h = i15;
                    objX1 = androidx.compose.ui.input.pointer.c.x1(cVar2, null, hVar2, i15, null);
                    if (objX1 != coroutineSingletons) {
                    }
                }
            }
            return coroutineSingletons;
        }
        return null;
    }

    private static final Object D(androidx.compose.ui.input.pointer.c cVar, long j10, int i10, u3 u3Var, long j11, Function2<? super androidx.compose.ui.input.pointer.f0, ? super o0.g, Unit> function2, Continuation<? super androidx.compose.ui.input.pointer.f0> continuation) {
        androidx.compose.ui.input.pointer.f0 f0Var;
        androidx.compose.ui.input.pointer.f0 f0Var2;
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (!q0(cVar.Z8(), j10)) {
            float fR0 = r0(cVar.c(), i10);
            Ref.LongRef longRef = new Ref.LongRef();
            longRef.f108335a = j10;
            o5 o5Var = new o5(u3Var, j11, defaultConstructorMarker);
            while (true) {
                androidx.compose.ui.input.pointer.s sVar = (androidx.compose.ui.input.pointer.s) androidx.compose.ui.input.pointer.c.x1(cVar, null, continuation, 1, null);
                List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
                int size = listE.size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size) {
                        f0Var = null;
                        break;
                    }
                    f0Var = listE.get(i11);
                    int i12 = i11;
                    if (androidx.compose.ui.input.pointer.e0.d(f0Var.u(), longRef.f108335a)) {
                        break;
                    }
                    i11 = i12 + 1;
                }
                androidx.compose.ui.input.pointer.f0 f0Var3 = f0Var;
                if (f0Var3 == null || f0Var3.J()) {
                    break;
                }
                if (androidx.compose.ui.input.pointer.t.e(f0Var3)) {
                    List<androidx.compose.ui.input.pointer.f0> listE2 = sVar.e();
                    int size2 = listE2.size();
                    int i13 = 0;
                    while (true) {
                        if (i13 >= size2) {
                            f0Var2 = null;
                            break;
                        }
                        f0Var2 = listE2.get(i13);
                        if (f0Var2.z()) {
                            break;
                        }
                        i13++;
                    }
                    androidx.compose.ui.input.pointer.f0 f0Var4 = f0Var2;
                    if (f0Var4 == null) {
                        break;
                    }
                    longRef.f108335a = f0Var4.u();
                } else {
                    long jE = o5.e(o5Var, androidx.compose.ui.input.pointer.t.m(f0Var3), fR0, false, 4, null);
                    if ((9223372034707292159L & jE) != o0.d.f114479d) {
                        function2.invoke(f0Var3, o0.g.d(jE));
                        if (f0Var3.J()) {
                            return f0Var3;
                        }
                        o5.i(o5Var, 0L, 1, null);
                    } else {
                        cVar.W8(androidx.compose.ui.input.pointer.u.Final, continuation);
                        if (f0Var3.J()) {
                            break;
                        }
                    }
                }
            }
        }
        return null;
    }

    public static Object E(androidx.compose.ui.input.pointer.c cVar, long j10, int i10, u3 u3Var, long j11, Function2 function2, Continuation continuation, int i11, Object obj) {
        long j12;
        androidx.compose.ui.input.pointer.f0 f0Var;
        androidx.compose.ui.input.pointer.f0 f0Var2;
        if ((i11 & 8) != 0) {
            o0.g.f114490b.getClass();
            j12 = o0.g.f114491c;
        } else {
            j12 = j11;
        }
        long jU = j10;
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (!q0(cVar.Z8(), jU)) {
            float fR0 = r0(cVar.c(), i10);
            o5 o5Var = new o5(u3Var, j12, defaultConstructorMarker);
            while (true) {
                androidx.compose.ui.input.pointer.s sVar = (androidx.compose.ui.input.pointer.s) androidx.compose.ui.input.pointer.c.x1(cVar, null, continuation, 1, null);
                List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
                int size = listE.size();
                int i12 = 0;
                int i13 = 0;
                while (true) {
                    if (i13 >= size) {
                        f0Var = null;
                        break;
                    }
                    f0Var = listE.get(i13);
                    if (androidx.compose.ui.input.pointer.e0.d(f0Var.u(), jU)) {
                        break;
                    }
                    i13++;
                }
                androidx.compose.ui.input.pointer.f0 f0Var3 = f0Var;
                if (f0Var3 == null || f0Var3.J()) {
                    break;
                }
                if (androidx.compose.ui.input.pointer.t.e(f0Var3)) {
                    List<androidx.compose.ui.input.pointer.f0> listE2 = sVar.e();
                    int size2 = listE2.size();
                    while (true) {
                        if (i12 >= size2) {
                            f0Var2 = null;
                            break;
                        }
                        f0Var2 = listE2.get(i12);
                        if (f0Var2.z()) {
                            break;
                        }
                        i12++;
                    }
                    androidx.compose.ui.input.pointer.f0 f0Var4 = f0Var2;
                    if (f0Var4 == null) {
                        break;
                    }
                    jU = f0Var4.u();
                } else {
                    long jE = o5.e(o5Var, androidx.compose.ui.input.pointer.t.m(f0Var3), fR0, false, 4, null);
                    if ((9223372034707292159L & jE) != o0.d.f114479d) {
                        function2.invoke(f0Var3, o0.g.d(jE));
                        if (f0Var3.J()) {
                            return f0Var3;
                        }
                        o5.i(o5Var, 0L, 1, null);
                    } else {
                        cVar.W8(androidx.compose.ui.input.pointer.u.Final, continuation);
                        if (f0Var3.J()) {
                            break;
                        }
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x0181 -> B:61:0x0186). Please report as a decompilation issue!!! */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object F(@qd.l androidx.compose.ui.input.pointer.c cVar, long j10, @qd.l Function2<? super androidx.compose.ui.input.pointer.f0, ? super o0.g, Unit> function2, @qd.l Continuation<? super androidx.compose.ui.input.pointer.f0> continuation) {
        i iVar;
        float fR0;
        Function2<? super androidx.compose.ui.input.pointer.f0, ? super o0.g, Unit> function22;
        Ref.LongRef longRef;
        i iVar2;
        o5 o5Var;
        androidx.compose.ui.input.pointer.c cVar2;
        float f10;
        o5 o5Var2;
        int size;
        int i10;
        androidx.compose.ui.input.pointer.f0 f0Var;
        androidx.compose.ui.input.pointer.f0 f0Var2;
        androidx.compose.ui.input.pointer.f0 f0Var3;
        int i11;
        Object objX1;
        if (continuation instanceof i) {
            iVar = (i) continuation;
            int i12 = iVar.f9317h;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                iVar.f9317h = i12 - Integer.MIN_VALUE;
            } else {
                iVar = new i(continuation);
            }
        }
        Object obj = iVar.f9316g;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i13 = iVar.f9317h;
        int i14 = 1;
        u3 u3Var = null;
        Object[] objArr = 0;
        if (i13 == 0) {
            ResultKt.n(obj);
            androidx.compose.ui.input.pointer.t0.f33964b.getClass();
            int i15 = androidx.compose.ui.input.pointer.t0.f33966d;
            o0.g.f114490b.getClass();
            long j11 = o0.g.f114491c;
            if (!q0(cVar.Z8(), j10)) {
                fR0 = r0(cVar.c(), i15);
                Ref.LongRef longRef2 = new Ref.LongRef();
                longRef2.f108335a = j10;
                o5 o5Var3 = new o5(u3Var, j11, objArr == true ? 1 : 0);
                function22 = function2;
                longRef = longRef2;
                iVar2 = iVar;
                o5Var = o5Var3;
                cVar2 = cVar;
                iVar2.f9310a = function22;
                iVar2.f9311b = cVar2;
                iVar2.f9312c = longRef;
                iVar2.f9313d = o5Var;
                iVar2.f9314e = null;
                iVar2.f9315f = fR0;
                iVar2.f9317h = i14;
                objX1 = androidx.compose.ui.input.pointer.c.x1(cVar2, null, iVar2, i14, null);
                if (objX1 != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            return null;
        }
        if (i13 == 1) {
            float f11 = iVar.f9315f;
            o5 o5Var4 = (o5) iVar.f9313d;
            Ref.LongRef longRef3 = (Ref.LongRef) iVar.f9312c;
            androidx.compose.ui.input.pointer.c cVar3 = (androidx.compose.ui.input.pointer.c) iVar.f9311b;
            Function2<? super androidx.compose.ui.input.pointer.f0, ? super o0.g, Unit> function23 = (Function2) iVar.f9310a;
            ResultKt.n(obj);
            f10 = f11;
            o5Var2 = o5Var4;
            cVar2 = cVar3;
            function22 = function23;
            longRef = longRef3;
            iVar2 = iVar;
            androidx.compose.ui.input.pointer.s sVar = (androidx.compose.ui.input.pointer.s) obj;
            List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
            size = listE.size();
            i10 = 0;
            while (true) {
                if (i10 < size) {
                }
                i10 = i11 + 1;
            }
            f0Var2 = f0Var;
            if (f0Var2 != null) {
                if (androidx.compose.ui.input.pointer.t.e(f0Var2)) {
                }
                iVar2.f9310a = function22;
                iVar2.f9311b = cVar2;
                iVar2.f9312c = longRef;
                iVar2.f9313d = o5Var;
                iVar2.f9314e = null;
                iVar2.f9315f = fR0;
                iVar2.f9317h = i14;
                objX1 = androidx.compose.ui.input.pointer.c.x1(cVar2, null, iVar2, i14, null);
                if (objX1 != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            return null;
        }
        if (i13 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        float f12 = iVar.f9315f;
        androidx.compose.ui.input.pointer.f0 f0Var4 = (androidx.compose.ui.input.pointer.f0) iVar.f9314e;
        o5 o5Var5 = (o5) iVar.f9313d;
        longRef = (Ref.LongRef) iVar.f9312c;
        androidx.compose.ui.input.pointer.c cVar4 = (androidx.compose.ui.input.pointer.c) iVar.f9311b;
        Function2<? super androidx.compose.ui.input.pointer.f0, ? super o0.g, Unit> function24 = (Function2) iVar.f9310a;
        ResultKt.n(obj);
        iVar2 = iVar;
        o5Var = o5Var5;
        fR0 = f12;
        cVar2 = cVar4;
        if (!f0Var4.J()) {
            function22 = function24;
            iVar2.f9310a = function22;
            iVar2.f9311b = cVar2;
            iVar2.f9312c = longRef;
            iVar2.f9313d = o5Var;
            iVar2.f9314e = null;
            iVar2.f9315f = fR0;
            iVar2.f9317h = i14;
            objX1 = androidx.compose.ui.input.pointer.c.x1(cVar2, null, iVar2, i14, null);
            if (objX1 != coroutineSingletons) {
                f10 = fR0;
                o5Var2 = o5Var;
                obj = objX1;
                androidx.compose.ui.input.pointer.s sVar2 = (androidx.compose.ui.input.pointer.s) obj;
                List<androidx.compose.ui.input.pointer.f0> listE2 = sVar2.e();
                size = listE2.size();
                i10 = 0;
                while (true) {
                    if (i10 < size) {
                        f0Var = null;
                        break;
                    }
                    f0Var = listE2.get(i10);
                    i11 = i10;
                    if (androidx.compose.ui.input.pointer.e0.d(f0Var.u(), longRef.f108335a)) {
                        break;
                    }
                    i10 = i11 + 1;
                }
                f0Var2 = f0Var;
                if (f0Var2 != null && !f0Var2.J()) {
                    if (androidx.compose.ui.input.pointer.t.e(f0Var2)) {
                        long jE = o5.e(o5Var2, androidx.compose.ui.input.pointer.t.m(f0Var2), f10, false, 4, null);
                        if ((9223372034707292159L & jE) != o0.d.f114479d) {
                            function22.invoke(f0Var2, o0.g.d(jE));
                            if (f0Var2.J()) {
                                return f0Var2;
                            }
                            i14 = 1;
                            o5.i(o5Var2, 0L, 1, null);
                            o5Var = o5Var2;
                            fR0 = f10;
                        } else {
                            i14 = 1;
                            androidx.compose.ui.input.pointer.u uVar = androidx.compose.ui.input.pointer.u.Final;
                            iVar2.f9310a = function22;
                            iVar2.f9311b = cVar2;
                            iVar2.f9312c = longRef;
                            iVar2.f9313d = o5Var2;
                            iVar2.f9314e = f0Var2;
                            iVar2.f9315f = f10;
                            iVar2.f9317h = 2;
                            if (cVar2.W8(uVar, iVar2) != coroutineSingletons) {
                                o5 o5Var6 = o5Var2;
                                function24 = function22;
                                f0Var4 = f0Var2;
                                o5Var = o5Var6;
                                fR0 = f10;
                                if (!f0Var4.J()) {
                                }
                            }
                        }
                    } else {
                        List<androidx.compose.ui.input.pointer.f0> listE3 = sVar2.e();
                        int size2 = listE3.size();
                        int i16 = 0;
                        while (true) {
                            if (i16 >= size2) {
                                f0Var3 = null;
                                break;
                            }
                            f0Var3 = listE3.get(i16);
                            if (f0Var3.z()) {
                                break;
                            }
                            i16++;
                        }
                        androidx.compose.ui.input.pointer.f0 f0Var5 = f0Var3;
                        if (f0Var5 != null) {
                            longRef.f108335a = f0Var5.u();
                            i14 = 1;
                            o5Var = o5Var2;
                            fR0 = f10;
                        }
                    }
                    iVar2.f9310a = function22;
                    iVar2.f9311b = cVar2;
                    iVar2.f9312c = longRef;
                    iVar2.f9313d = o5Var;
                    iVar2.f9314e = null;
                    iVar2.f9315f = fR0;
                    iVar2.f9317h = i14;
                    objX1 = androidx.compose.ui.input.pointer.c.x1(cVar2, null, iVar2, i14, null);
                    if (objX1 != coroutineSingletons) {
                    }
                }
            }
            return coroutineSingletons;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00df, code lost:
    
        if ((java.lang.Float.intBitsToFloat((int) (androidx.compose.ui.input.pointer.t.m(r11) & 4294967295L)) == 0.0f ? 1 : 0) == 0) goto L49;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0064 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0092 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0065 -> B:22:0x006a). Please report as a decompilation issue!!! */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object G(@qd.l androidx.compose.ui.input.pointer.c cVar, long j10, @qd.l Continuation<? super androidx.compose.ui.input.pointer.f0> continuation) {
        j jVar;
        Ref.LongRef longRef;
        androidx.compose.ui.input.pointer.c cVar2;
        Object objX1;
        androidx.compose.ui.input.pointer.f0 f0Var;
        androidx.compose.ui.input.pointer.f0 f0Var2;
        if (continuation instanceof j) {
            jVar = (j) continuation;
            int i10 = jVar.f9321d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jVar.f9321d = i10 - Integer.MIN_VALUE;
            } else {
                jVar = new j(continuation);
            }
        }
        Object obj = jVar.f9320c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = jVar.f9321d;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ref.LongRef longRef2 = (Ref.LongRef) jVar.f9319b;
            androidx.compose.ui.input.pointer.c cVar3 = (androidx.compose.ui.input.pointer.c) jVar.f9318a;
            ResultKt.n(obj);
            Ref.LongRef longRef3 = longRef2;
            cVar2 = cVar3;
            androidx.compose.ui.input.pointer.s sVar = (androidx.compose.ui.input.pointer.s) obj;
            List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
            int size = listE.size();
            int i12 = 0;
            while (true) {
                if (i12 < size) {
                    f0Var = null;
                    break;
                }
                f0Var = listE.get(i12);
                if (androidx.compose.ui.input.pointer.e0.d(f0Var.u(), longRef3.f108335a)) {
                    break;
                }
                i12++;
            }
            androidx.compose.ui.input.pointer.f0 f0Var3 = f0Var;
            if (f0Var3 == null) {
                if (androidx.compose.ui.input.pointer.t.e(f0Var3)) {
                    List<androidx.compose.ui.input.pointer.f0> listE2 = sVar.e();
                    int size2 = listE2.size();
                    while (true) {
                        if (i >= size2) {
                            f0Var2 = null;
                            break;
                        }
                        f0Var2 = listE2.get(i);
                        if (f0Var2.z()) {
                            break;
                        }
                        i++;
                    }
                    androidx.compose.ui.input.pointer.f0 f0Var4 = f0Var2;
                    if (f0Var4 != null) {
                        longRef3.f108335a = f0Var4.u();
                        longRef = longRef3;
                    }
                }
                jVar.f9318a = cVar2;
                jVar.f9319b = longRef;
                jVar.f9321d = 1;
                objX1 = androidx.compose.ui.input.pointer.c.x1(cVar2, null, jVar, 1, null);
                if (objX1 != coroutineSingletons) {
                    return coroutineSingletons;
                }
                Ref.LongRef longRef4 = longRef;
                obj = objX1;
                longRef3 = longRef4;
                androidx.compose.ui.input.pointer.s sVar2 = (androidx.compose.ui.input.pointer.s) obj;
                List<androidx.compose.ui.input.pointer.f0> listE3 = sVar2.e();
                int size3 = listE3.size();
                int i122 = 0;
                while (true) {
                    if (i122 < size3) {
                    }
                    i122++;
                }
                androidx.compose.ui.input.pointer.f0 f0Var32 = f0Var;
                if (f0Var32 == null) {
                    f0Var32 = null;
                }
            }
            if (f0Var32 == null || f0Var32.J()) {
                return null;
            }
            return f0Var32;
        }
        ResultKt.n(obj);
        if (q0(cVar.Z8(), j10)) {
            return null;
        }
        longRef = new Ref.LongRef();
        longRef.f108335a = j10;
        cVar2 = cVar;
        jVar.f9318a = cVar2;
        jVar.f9319b = longRef;
        jVar.f9321d = 1;
        objX1 = androidx.compose.ui.input.pointer.c.x1(cVar2, null, jVar, 1, null);
        if (objX1 != coroutineSingletons) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ed A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x018e -> B:61:0x0192). Please report as a decompilation issue!!! */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object H(@qd.l androidx.compose.ui.input.pointer.c cVar, long j10, int i10, @qd.l Function2<? super androidx.compose.ui.input.pointer.f0, ? super Float, Unit> function2, @qd.l Continuation<? super androidx.compose.ui.input.pointer.f0> continuation) {
        k kVar;
        float fR0;
        Ref.LongRef longRef;
        Function2<? super androidx.compose.ui.input.pointer.f0, ? super Float, Unit> function22;
        o5 o5Var;
        androidx.compose.ui.input.pointer.c cVar2;
        float f10;
        o5 o5Var2;
        int size;
        int i11;
        androidx.compose.ui.input.pointer.f0 f0Var;
        androidx.compose.ui.input.pointer.f0 f0Var2;
        androidx.compose.ui.input.pointer.f0 f0Var3;
        int i12;
        Object objX1;
        if (continuation instanceof k) {
            kVar = (k) continuation;
            int i13 = kVar.f9329h;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                kVar.f9329h = i13 - Integer.MIN_VALUE;
            } else {
                kVar = new k(continuation);
            }
        }
        Object obj = kVar.f9328g;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i14 = kVar.f9329h;
        int i15 = 1;
        androidx.compose.ui.input.pointer.u uVar = null;
        Object[] objArr = 0;
        if (i14 == 0) {
            ResultKt.n(obj);
            u3 u3Var = u3.Vertical;
            o0.g.f114490b.getClass();
            long j11 = o0.g.f114491c;
            if (q0(cVar.Z8(), j10)) {
                return null;
            }
            fR0 = r0(cVar.c(), i10);
            longRef = new Ref.LongRef();
            longRef.f108335a = j10;
            function22 = function2;
            o5Var = new o5(u3Var, j11, objArr == true ? 1 : 0);
            cVar2 = cVar;
            kVar.f9322a = function22;
            kVar.f9323b = cVar2;
            kVar.f9324c = longRef;
            kVar.f9325d = o5Var;
            kVar.f9326e = uVar;
            kVar.f9327f = fR0;
            kVar.f9329h = i15;
            objX1 = androidx.compose.ui.input.pointer.c.x1(cVar2, uVar, kVar, i15, uVar);
            if (objX1 != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i14 == 1) {
            float f11 = kVar.f9327f;
            o5 o5Var3 = (o5) kVar.f9325d;
            Ref.LongRef longRef2 = (Ref.LongRef) kVar.f9324c;
            androidx.compose.ui.input.pointer.c cVar3 = (androidx.compose.ui.input.pointer.c) kVar.f9323b;
            Function2<? super androidx.compose.ui.input.pointer.f0, ? super Float, Unit> function23 = (Function2) kVar.f9322a;
            ResultKt.n(obj);
            f10 = f11;
            o5Var2 = o5Var3;
            longRef = longRef2;
            cVar2 = cVar3;
            function22 = function23;
            androidx.compose.ui.input.pointer.s sVar = (androidx.compose.ui.input.pointer.s) obj;
            List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
            size = listE.size();
            int i16 = 0;
            i11 = 0;
            while (true) {
                if (i11 < size) {
                }
                i11++;
                size = i12;
            }
            f0Var2 = f0Var;
            if (f0Var2 != null) {
                if (androidx.compose.ui.input.pointer.t.e(f0Var2)) {
                }
                kVar.f9322a = function22;
                kVar.f9323b = cVar2;
                kVar.f9324c = longRef;
                kVar.f9325d = o5Var;
                kVar.f9326e = uVar;
                kVar.f9327f = fR0;
                kVar.f9329h = i15;
                objX1 = androidx.compose.ui.input.pointer.c.x1(cVar2, uVar, kVar, i15, uVar);
                if (objX1 != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            return null;
        }
        if (i14 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        float f12 = kVar.f9327f;
        androidx.compose.ui.input.pointer.f0 f0Var4 = (androidx.compose.ui.input.pointer.f0) kVar.f9326e;
        o5 o5Var4 = (o5) kVar.f9325d;
        Ref.LongRef longRef3 = (Ref.LongRef) kVar.f9324c;
        androidx.compose.ui.input.pointer.c cVar4 = (androidx.compose.ui.input.pointer.c) kVar.f9323b;
        Function2<? super androidx.compose.ui.input.pointer.f0, ? super Float, Unit> function24 = (Function2) kVar.f9322a;
        ResultKt.n(obj);
        o5Var2 = o5Var4;
        int i17 = 1;
        fR0 = f12;
        cVar2 = cVar4;
        if (!f0Var4.J()) {
            i15 = i17;
            function22 = function24;
            o5Var = o5Var2;
            uVar = null;
            longRef = longRef3;
            kVar.f9322a = function22;
            kVar.f9323b = cVar2;
            kVar.f9324c = longRef;
            kVar.f9325d = o5Var;
            kVar.f9326e = uVar;
            kVar.f9327f = fR0;
            kVar.f9329h = i15;
            objX1 = androidx.compose.ui.input.pointer.c.x1(cVar2, uVar, kVar, i15, uVar);
            if (objX1 != coroutineSingletons) {
                o5Var2 = o5Var;
                f10 = fR0;
                obj = objX1;
                androidx.compose.ui.input.pointer.s sVar2 = (androidx.compose.ui.input.pointer.s) obj;
                List<androidx.compose.ui.input.pointer.f0> listE2 = sVar2.e();
                size = listE2.size();
                int i162 = 0;
                i11 = 0;
                while (true) {
                    if (i11 < size) {
                        f0Var = null;
                        break;
                    }
                    f0Var = listE2.get(i11);
                    i12 = size;
                    if (androidx.compose.ui.input.pointer.e0.d(f0Var.u(), longRef.f108335a)) {
                        break;
                    }
                    i11++;
                    size = i12;
                }
                f0Var2 = f0Var;
                if (f0Var2 != null && !f0Var2.J()) {
                    if (androidx.compose.ui.input.pointer.t.e(f0Var2)) {
                        long jE = o5.e(o5Var2, androidx.compose.ui.input.pointer.t.m(f0Var2), f10, false, 4, null);
                        if ((9223372034707292159L & jE) != o0.d.f114479d) {
                            function22.invoke(f0Var2, new Float(Float.intBitsToFloat((int) (jE & 4294967295L))));
                            if (f0Var2.J()) {
                                return f0Var2;
                            }
                            o5.i(o5Var2, 0L, 1, null);
                            i15 = 1;
                            o5Var = o5Var2;
                            fR0 = f10;
                            uVar = null;
                        } else {
                            i17 = 1;
                            androidx.compose.ui.input.pointer.u uVar2 = androidx.compose.ui.input.pointer.u.Final;
                            kVar.f9322a = function22;
                            kVar.f9323b = cVar2;
                            kVar.f9324c = longRef;
                            kVar.f9325d = o5Var2;
                            kVar.f9326e = f0Var2;
                            kVar.f9327f = f10;
                            kVar.f9329h = 2;
                            if (cVar2.W8(uVar2, kVar) != coroutineSingletons) {
                                longRef3 = longRef;
                                function24 = function22;
                                f0Var4 = f0Var2;
                                fR0 = f10;
                                if (!f0Var4.J()) {
                                }
                            }
                        }
                    } else {
                        List<androidx.compose.ui.input.pointer.f0> listE3 = sVar2.e();
                        int size2 = listE3.size();
                        while (true) {
                            if (i162 >= size2) {
                                f0Var3 = null;
                                break;
                            }
                            f0Var3 = listE3.get(i162);
                            if (f0Var3.z()) {
                                break;
                            }
                            i162++;
                        }
                        androidx.compose.ui.input.pointer.f0 f0Var5 = f0Var3;
                        if (f0Var5 != null) {
                            longRef.f108335a = f0Var5.u();
                            i15 = 1;
                            o5Var = o5Var2;
                            fR0 = f10;
                            uVar = null;
                        }
                    }
                    kVar.f9322a = function22;
                    kVar.f9323b = cVar2;
                    kVar.f9324c = longRef;
                    kVar.f9325d = o5Var;
                    kVar.f9326e = uVar;
                    kVar.f9327f = fR0;
                    kVar.f9329h = i15;
                    objX1 = androidx.compose.ui.input.pointer.c.x1(cVar2, uVar, kVar, i15, uVar);
                    if (objX1 != coroutineSingletons) {
                    }
                }
            }
            return coroutineSingletons;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x0197 -> B:61:0x019c). Please report as a decompilation issue!!! */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object I(@qd.l androidx.compose.ui.input.pointer.c cVar, long j10, @qd.l Function2<? super androidx.compose.ui.input.pointer.f0, ? super Float, Unit> function2, @qd.l Continuation<? super androidx.compose.ui.input.pointer.f0> continuation) {
        l lVar;
        float fR0;
        Ref.LongRef longRef;
        Function2<? super androidx.compose.ui.input.pointer.f0, ? super Float, Unit> function22;
        l lVar2;
        o5 o5Var;
        androidx.compose.ui.input.pointer.c cVar2;
        float f10;
        o5 o5Var2;
        int size;
        int i10;
        androidx.compose.ui.input.pointer.f0 f0Var;
        androidx.compose.ui.input.pointer.f0 f0Var2;
        androidx.compose.ui.input.pointer.f0 f0Var3;
        int i11;
        Object objX1;
        if (continuation instanceof l) {
            lVar = (l) continuation;
            int i12 = lVar.f9337h;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                lVar.f9337h = i12 - Integer.MIN_VALUE;
            } else {
                lVar = new l(continuation);
            }
        }
        Object obj = lVar.f9336g;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i13 = lVar.f9337h;
        int i14 = 1;
        androidx.compose.ui.input.pointer.u uVar = null;
        Object[] objArr = 0;
        if (i13 == 0) {
            ResultKt.n(obj);
            androidx.compose.ui.input.pointer.t0.f33964b.getClass();
            int i15 = androidx.compose.ui.input.pointer.t0.f33966d;
            u3 u3Var = u3.Vertical;
            o0.g.f114490b.getClass();
            long j11 = o0.g.f114491c;
            if (q0(cVar.Z8(), j10)) {
                return null;
            }
            fR0 = r0(cVar.c(), i15);
            longRef = new Ref.LongRef();
            longRef.f108335a = j10;
            o5 o5Var3 = new o5(u3Var, j11, objArr == true ? 1 : 0);
            function22 = function2;
            lVar2 = lVar;
            o5Var = o5Var3;
            cVar2 = cVar;
            lVar2.f9330a = function22;
            lVar2.f9331b = cVar2;
            lVar2.f9332c = longRef;
            lVar2.f9333d = o5Var;
            lVar2.f9334e = uVar;
            lVar2.f9335f = fR0;
            lVar2.f9337h = i14;
            objX1 = androidx.compose.ui.input.pointer.c.x1(cVar2, uVar, lVar2, i14, uVar);
            if (objX1 != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i13 == 1) {
            float f11 = lVar.f9335f;
            o5 o5Var4 = (o5) lVar.f9333d;
            Ref.LongRef longRef2 = (Ref.LongRef) lVar.f9332c;
            androidx.compose.ui.input.pointer.c cVar3 = (androidx.compose.ui.input.pointer.c) lVar.f9331b;
            Function2<? super androidx.compose.ui.input.pointer.f0, ? super Float, Unit> function23 = (Function2) lVar.f9330a;
            ResultKt.n(obj);
            f10 = f11;
            o5Var2 = o5Var4;
            longRef = longRef2;
            cVar2 = cVar3;
            function22 = function23;
            lVar2 = lVar;
            androidx.compose.ui.input.pointer.s sVar = (androidx.compose.ui.input.pointer.s) obj;
            List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
            size = listE.size();
            int i16 = 0;
            i10 = 0;
            while (true) {
                if (i10 < size) {
                }
                i10++;
                size = i11;
            }
            f0Var2 = f0Var;
            if (f0Var2 != null) {
                if (androidx.compose.ui.input.pointer.t.e(f0Var2)) {
                }
                lVar2.f9330a = function22;
                lVar2.f9331b = cVar2;
                lVar2.f9332c = longRef;
                lVar2.f9333d = o5Var;
                lVar2.f9334e = uVar;
                lVar2.f9335f = fR0;
                lVar2.f9337h = i14;
                objX1 = androidx.compose.ui.input.pointer.c.x1(cVar2, uVar, lVar2, i14, uVar);
                if (objX1 != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            return null;
        }
        if (i13 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        float f12 = lVar.f9335f;
        androidx.compose.ui.input.pointer.f0 f0Var4 = (androidx.compose.ui.input.pointer.f0) lVar.f9334e;
        o5 o5Var5 = (o5) lVar.f9333d;
        Ref.LongRef longRef3 = (Ref.LongRef) lVar.f9332c;
        androidx.compose.ui.input.pointer.c cVar4 = (androidx.compose.ui.input.pointer.c) lVar.f9331b;
        Function2<? super androidx.compose.ui.input.pointer.f0, ? super Float, Unit> function24 = (Function2) lVar.f9330a;
        ResultKt.n(obj);
        lVar2 = lVar;
        o5Var = o5Var5;
        fR0 = f12;
        cVar2 = cVar4;
        if (!f0Var4.J()) {
            function22 = function24;
            uVar = null;
            longRef = longRef3;
            lVar2.f9330a = function22;
            lVar2.f9331b = cVar2;
            lVar2.f9332c = longRef;
            lVar2.f9333d = o5Var;
            lVar2.f9334e = uVar;
            lVar2.f9335f = fR0;
            lVar2.f9337h = i14;
            objX1 = androidx.compose.ui.input.pointer.c.x1(cVar2, uVar, lVar2, i14, uVar);
            if (objX1 != coroutineSingletons) {
                f10 = fR0;
                o5Var2 = o5Var;
                obj = objX1;
                androidx.compose.ui.input.pointer.s sVar2 = (androidx.compose.ui.input.pointer.s) obj;
                List<androidx.compose.ui.input.pointer.f0> listE2 = sVar2.e();
                size = listE2.size();
                int i162 = 0;
                i10 = 0;
                while (true) {
                    if (i10 < size) {
                        f0Var = null;
                        break;
                    }
                    f0Var = listE2.get(i10);
                    i11 = size;
                    if (androidx.compose.ui.input.pointer.e0.d(f0Var.u(), longRef.f108335a)) {
                        break;
                    }
                    i10++;
                    size = i11;
                }
                f0Var2 = f0Var;
                if (f0Var2 != null && !f0Var2.J()) {
                    if (androidx.compose.ui.input.pointer.t.e(f0Var2)) {
                        long jE = o5.e(o5Var2, androidx.compose.ui.input.pointer.t.m(f0Var2), f10, false, 4, null);
                        if ((9223372034707292159L & jE) != o0.d.f114479d) {
                            function22.invoke(f0Var2, new Float(Float.intBitsToFloat((int) (jE & 4294967295L))));
                            if (f0Var2.J()) {
                                return f0Var2;
                            }
                            i14 = 1;
                            o5.i(o5Var2, 0L, 1, null);
                            o5Var = o5Var2;
                            fR0 = f10;
                            uVar = null;
                        } else {
                            i14 = 1;
                            androidx.compose.ui.input.pointer.u uVar2 = androidx.compose.ui.input.pointer.u.Final;
                            lVar2.f9330a = function22;
                            lVar2.f9331b = cVar2;
                            lVar2.f9332c = longRef;
                            lVar2.f9333d = o5Var2;
                            lVar2.f9334e = f0Var2;
                            lVar2.f9335f = f10;
                            lVar2.f9337h = 2;
                            if (cVar2.W8(uVar2, lVar2) != coroutineSingletons) {
                                longRef3 = longRef;
                                fR0 = f10;
                                function24 = function22;
                                f0Var4 = f0Var2;
                                o5Var = o5Var2;
                                if (!f0Var4.J()) {
                                }
                            }
                        }
                    } else {
                        List<androidx.compose.ui.input.pointer.f0> listE3 = sVar2.e();
                        int size2 = listE3.size();
                        while (true) {
                            if (i162 >= size2) {
                                f0Var3 = null;
                                break;
                            }
                            f0Var3 = listE3.get(i162);
                            if (f0Var3.z()) {
                                break;
                            }
                            i162++;
                        }
                        androidx.compose.ui.input.pointer.f0 f0Var5 = f0Var3;
                        if (f0Var5 != null) {
                            longRef.f108335a = f0Var5.u();
                            i14 = 1;
                            o5Var = o5Var2;
                            fR0 = f10;
                            uVar = null;
                        }
                    }
                    lVar2.f9330a = function22;
                    lVar2.f9331b = cVar2;
                    lVar2.f9332c = longRef;
                    lVar2.f9333d = o5Var;
                    lVar2.f9334e = uVar;
                    lVar2.f9335f = fR0;
                    lVar2.f9337h = i14;
                    objX1 = androidx.compose.ui.input.pointer.c.x1(cVar2, uVar, lVar2, i14, uVar);
                    if (objX1 != coroutineSingletons) {
                    }
                }
            }
            return coroutineSingletons;
        }
        return null;
    }

    @qd.m
    public static final Object J(@qd.l androidx.compose.ui.input.pointer.n0 n0Var, @qd.m u3 u3Var, @qd.l Function3<? super androidx.compose.ui.input.pointer.f0, ? super androidx.compose.ui.input.pointer.f0, ? super o0.g, Unit> function3, @qd.l Function1<? super androidx.compose.ui.input.pointer.f0, Unit> function1, @qd.l Function0<Unit> function0, @qd.l Function0<Boolean> function02, @qd.l Function2<? super androidx.compose.ui.input.pointer.f0, ? super o0.g, Unit> function2, @qd.l Continuation<? super Unit> continuation) {
        Object objE = z2.e(n0Var, new m(function02, u3Var, function3, function2, function0, function1, null), continuation);
        return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Unit.f107790a;
    }

    @qd.m
    public static final Object K(@qd.l androidx.compose.ui.input.pointer.n0 n0Var, @qd.l final Function1<? super o0.g, Unit> function1, @qd.l final Function0<Unit> function0, @qd.l Function0<Unit> function02, @qd.l Function2<? super androidx.compose.ui.input.pointer.f0, ? super o0.g, Unit> function2, @qd.l Continuation<? super Unit> continuation) {
        Object objJ = J(n0Var, null, new Function3() { // from class: androidx.compose.foundation.gestures.q1
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return x1.Q(function1, (androidx.compose.ui.input.pointer.f0) obj, (androidx.compose.ui.input.pointer.f0) obj2, (o0.g) obj3);
            }
        }, new Function1() { // from class: androidx.compose.foundation.gestures.r1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return x1.i(function0, (androidx.compose.ui.input.pointer.f0) obj);
            }
        }, function02, new s1(), function2, continuation);
        return objJ == CoroutineSingletons.COROUTINE_SUSPENDED ? objJ : Unit.f107790a;
    }

    public static /* synthetic */ Object L(androidx.compose.ui.input.pointer.n0 n0Var, u3 u3Var, Function3 function3, Function1 function1, Function0 function0, Function0 function02, Function2 function2, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            function3 = new t1();
        }
        Function3 function32 = function3;
        if ((i10 & 4) != 0) {
            function1 = new u1();
        }
        Function1 function12 = function1;
        if ((i10 & 8) != 0) {
            function0 = new v1();
        }
        Function0 function03 = function0;
        if ((i10 & 16) != 0) {
            function02 = new w1();
        }
        return J(n0Var, u3Var, function32, function12, function03, function02, function2, continuation);
    }

    public static /* synthetic */ Object M(androidx.compose.ui.input.pointer.n0 n0Var, Function1 function1, Function0 function0, Function0 function02, Function2 function2, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function1 = new i1();
        }
        if ((i10 & 2) != 0) {
            function0 = new j1();
        }
        if ((i10 & 4) != 0) {
            function02 = new k1();
        }
        Function0 function03 = function02;
        return K(n0Var, function1, function0, function03, function2, continuation);
    }

    private static final Unit N(o0.g gVar) {
        return Unit.f107790a;
    }

    private static final Unit O() {
        return Unit.f107790a;
    }

    private static final Unit P() {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Q(Function1 function1, androidx.compose.ui.input.pointer.f0 f0Var, androidx.compose.ui.input.pointer.f0 f0Var2, o0.g gVar) {
        function1.invoke(o0.g.d(f0Var2.x()));
        return Unit.f107790a;
    }

    private static final Unit R(Function0 function0, androidx.compose.ui.input.pointer.f0 f0Var) {
        function0.invoke();
        return Unit.f107790a;
    }

    private static final boolean S() {
        return true;
    }

    private static final Unit T(androidx.compose.ui.input.pointer.f0 f0Var, androidx.compose.ui.input.pointer.f0 f0Var2, o0.g gVar) {
        return Unit.f107790a;
    }

    private static final Unit U(androidx.compose.ui.input.pointer.f0 f0Var) {
        return Unit.f107790a;
    }

    private static final Unit V() {
        return Unit.f107790a;
    }

    private static final boolean W() {
        return true;
    }

    @qd.m
    public static final Object X(@qd.l androidx.compose.ui.input.pointer.n0 n0Var, @qd.l Function1<? super o0.g, Unit> function1, @qd.l Function0<Unit> function0, @qd.l Function0<Unit> function02, @qd.l Function2<? super androidx.compose.ui.input.pointer.f0, ? super o0.g, Unit> function2, @qd.l Continuation<? super Unit> continuation) {
        Object objE = z2.e(n0Var, new n(function1, function0, function02, function2, null), continuation);
        return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Unit.f107790a;
    }

    public static /* synthetic */ Object Y(androidx.compose.ui.input.pointer.n0 n0Var, Function1 function1, Function0 function0, Function0 function02, Function2 function2, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function1 = new f1();
        }
        if ((i10 & 2) != 0) {
            function0 = new g1();
        }
        if ((i10 & 4) != 0) {
            function02 = new h1();
        }
        Function0 function03 = function02;
        return X(n0Var, function1, function0, function03, function2, continuation);
    }

    private static final Unit Z(o0.g gVar) {
        return Unit.f107790a;
    }

    public static /* synthetic */ boolean a() {
        return true;
    }

    private static final Unit a0() {
        return Unit.f107790a;
    }

    public static Unit b() {
        return Unit.f107790a;
    }

    private static final Unit b0() {
        return Unit.f107790a;
    }

    public static Unit c() {
        return Unit.f107790a;
    }

    @qd.m
    public static final Object c0(@qd.l androidx.compose.ui.input.pointer.n0 n0Var, @qd.l Function1<? super o0.g, Unit> function1, @qd.l Function0<Unit> function0, @qd.l Function0<Unit> function02, @qd.l Function2<? super androidx.compose.ui.input.pointer.f0, ? super Float, Unit> function2, @qd.l Continuation<? super Unit> continuation) {
        Object objE = z2.e(n0Var, new o(function1, function2, function0, function02, null), continuation);
        return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Unit.f107790a;
    }

    public static Unit d() {
        return Unit.f107790a;
    }

    public static /* synthetic */ Object d0(androidx.compose.ui.input.pointer.n0 n0Var, Function1 function1, Function0 function0, Function0 function02, Function2 function2, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function1 = new e1();
        }
        if ((i10 & 2) != 0) {
            function0 = new o1();
        }
        if ((i10 & 4) != 0) {
            function02 = new p1();
        }
        Function0 function03 = function02;
        return c0(n0Var, function1, function0, function03, function2, continuation);
    }

    public static /* synthetic */ boolean e() {
        return true;
    }

    private static final Unit e0(o0.g gVar) {
        return Unit.f107790a;
    }

    public static Unit f() {
        return Unit.f107790a;
    }

    private static final Unit f0() {
        return Unit.f107790a;
    }

    public static Unit g(o0.g gVar) {
        return Unit.f107790a;
    }

    private static final Unit g0() {
        return Unit.f107790a;
    }

    public static Unit h() {
        return Unit.f107790a;
    }

    @qd.m
    public static final Object h0(@qd.l androidx.compose.ui.input.pointer.n0 n0Var, @qd.l Function1<? super o0.g, Unit> function1, @qd.l Function0<Unit> function0, @qd.l Function0<Unit> function02, @qd.l Function2<? super androidx.compose.ui.input.pointer.f0, ? super Float, Unit> function2, @qd.l Continuation<? super Unit> continuation) {
        Object objE = z2.e(n0Var, new p(function1, function2, function0, function02, null), continuation);
        return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Unit.f107790a;
    }

    public static Unit i(Function0 function0, androidx.compose.ui.input.pointer.f0 f0Var) {
        function0.invoke();
        return Unit.f107790a;
    }

    public static /* synthetic */ Object i0(androidx.compose.ui.input.pointer.n0 n0Var, Function1 function1, Function0 function0, Function0 function02, Function2 function2, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function1 = new l1();
        }
        if ((i10 & 2) != 0) {
            function0 = new m1();
        }
        if ((i10 & 4) != 0) {
            function02 = new n1();
        }
        Function0 function03 = function02;
        return h0(n0Var, function1, function0, function03, function2, continuation);
    }

    public static Unit j(o0.g gVar) {
        return Unit.f107790a;
    }

    private static final Unit j0(o0.g gVar) {
        return Unit.f107790a;
    }

    public static Unit k() {
        return Unit.f107790a;
    }

    private static final Unit k0() {
        return Unit.f107790a;
    }

    public static Unit l() {
        return Unit.f107790a;
    }

    private static final Unit l0() {
        return Unit.f107790a;
    }

    public static Unit m(androidx.compose.ui.input.pointer.f0 f0Var) {
        return Unit.f107790a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x0129, code lost:
    
        if (((r3 != null ? r3 == androidx.compose.foundation.gestures.u3.Vertical ? java.lang.Float.intBitsToFloat((int) (r4 & 4294967295L)) : java.lang.Float.intBitsToFloat((int) (r4 >> 32)) : o0.g.m(r4)) == 0.0f) == false) goto L58;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:35:0x00d1, B:46:0x00fe], limit reached: 69 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x008b -> B:23:0x0091). Please report as a decompilation issue!!! */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m0(@qd.l androidx.compose.ui.input.pointer.c cVar, long j10, @qd.l Function1<? super androidx.compose.ui.input.pointer.f0, Unit> function1, @qd.m u3 u3Var, @qd.l Function1<? super androidx.compose.ui.input.pointer.f0, Boolean> function12, @qd.l Continuation<? super androidx.compose.ui.input.pointer.f0> continuation) {
        r rVar;
        long jU;
        androidx.compose.ui.input.pointer.c cVar2;
        u3 u3Var2;
        Function1<? super androidx.compose.ui.input.pointer.f0, Boolean> function13;
        r rVar2;
        Function1<? super androidx.compose.ui.input.pointer.f0, Unit> function14;
        Ref.LongRef longRef;
        androidx.compose.ui.input.pointer.c cVar3;
        Object objX1;
        androidx.compose.ui.input.pointer.u uVar;
        Object obj;
        Object obj2;
        int i10;
        if (continuation instanceof r) {
            rVar = (r) continuation;
            int i11 = rVar.f9377h;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                rVar.f9377h = i11 - Integer.MIN_VALUE;
            } else {
                rVar = new r(continuation);
            }
        }
        Object obj3 = rVar.f9376g;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = rVar.f9377h;
        int i13 = 1;
        androidx.compose.ui.input.pointer.u uVar2 = null;
        if (i12 == 0) {
            ResultKt.n(obj3);
            jU = j10;
            if (q0(cVar.Z8(), jU)) {
                return null;
            }
            cVar2 = cVar;
            u3Var2 = u3Var;
            function13 = function12;
            rVar2 = rVar;
            function14 = function1;
            longRef = new Ref.LongRef();
            longRef.f108335a = jU;
            cVar3 = cVar2;
            rVar2.f9370a = cVar2;
            rVar2.f9371b = function14;
            rVar2.f9372c = u3Var2;
            rVar2.f9373d = function13;
            rVar2.f9374e = cVar3;
            rVar2.f9375f = longRef;
            rVar2.f9377h = i13;
            objX1 = androidx.compose.ui.input.pointer.c.x1(cVar3, uVar2, rVar2, i13, uVar2);
            if (objX1 == coroutineSingletons) {
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ref.LongRef longRef2 = (Ref.LongRef) rVar.f9375f;
            cVar3 = (androidx.compose.ui.input.pointer.c) rVar.f9374e;
            Function1<? super androidx.compose.ui.input.pointer.f0, Boolean> function15 = (Function1) rVar.f9373d;
            u3 u3Var3 = (u3) rVar.f9372c;
            Function1<? super androidx.compose.ui.input.pointer.f0, Unit> function16 = (Function1) rVar.f9371b;
            androidx.compose.ui.input.pointer.c cVar4 = (androidx.compose.ui.input.pointer.c) rVar.f9370a;
            ResultKt.n(obj3);
            rVar2 = rVar;
            function14 = function16;
            Ref.LongRef longRef3 = longRef2;
            u3Var2 = u3Var3;
            function13 = function15;
            androidx.compose.ui.input.pointer.s sVar = (androidx.compose.ui.input.pointer.s) obj3;
            List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
            int size = listE.size();
            int i14 = 0;
            while (true) {
                if (i14 < size) {
                    uVar = uVar2;
                    obj = uVar;
                    break;
                }
                obj = listE.get(i14);
                uVar = uVar2;
                i10 = i14;
                if (androidx.compose.ui.input.pointer.e0.d(((androidx.compose.ui.input.pointer.f0) obj).u(), longRef3.f108335a)) {
                    break;
                }
                i14 = i10 + 1;
                uVar2 = uVar;
            }
            androidx.compose.ui.input.pointer.f0 f0Var = (androidx.compose.ui.input.pointer.f0) obj;
            if (f0Var == 0) {
                if (androidx.compose.ui.input.pointer.t.e(f0Var)) {
                    List<androidx.compose.ui.input.pointer.f0> listE2 = sVar.e();
                    int size2 = listE2.size();
                    int i15 = 0;
                    while (true) {
                        if (i15 >= size2) {
                            obj2 = uVar;
                            break;
                        }
                        obj2 = listE2.get(i15);
                        if (((androidx.compose.ui.input.pointer.f0) obj2).z()) {
                            break;
                        }
                        i15++;
                    }
                    androidx.compose.ui.input.pointer.f0 f0Var2 = (androidx.compose.ui.input.pointer.f0) obj2;
                    if (f0Var2 != null) {
                        longRef3.f108335a = f0Var2.u();
                        cVar2 = cVar4;
                        uVar2 = uVar;
                        i13 = 1;
                        longRef = longRef3;
                        rVar2.f9370a = cVar2;
                        rVar2.f9371b = function14;
                        rVar2.f9372c = u3Var2;
                        rVar2.f9373d = function13;
                        rVar2.f9374e = cVar3;
                        rVar2.f9375f = longRef;
                        rVar2.f9377h = i13;
                        objX1 = androidx.compose.ui.input.pointer.c.x1(cVar3, uVar2, rVar2, i13, uVar2);
                        if (objX1 == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        Ref.LongRef longRef4 = longRef;
                        cVar4 = cVar2;
                        obj3 = objX1;
                        longRef3 = longRef4;
                        androidx.compose.ui.input.pointer.s sVar2 = (androidx.compose.ui.input.pointer.s) obj3;
                        List<androidx.compose.ui.input.pointer.f0> listE3 = sVar2.e();
                        int size3 = listE3.size();
                        int i142 = 0;
                        while (true) {
                            if (i142 < size3) {
                            }
                            i142 = i10 + 1;
                            uVar2 = uVar;
                        }
                        androidx.compose.ui.input.pointer.f0 f0Var3 = (androidx.compose.ui.input.pointer.f0) obj;
                        if (f0Var3 == 0) {
                            f0Var3 = uVar;
                        }
                    }
                } else {
                    long jM = androidx.compose.ui.input.pointer.t.m(f0Var3);
                }
            }
            if (f0Var3 == 0 || function13.invoke(f0Var3).booleanValue()) {
                return uVar;
            }
            if (androidx.compose.ui.input.pointer.t.e(f0Var3)) {
                return f0Var3;
            }
            function14.invoke(f0Var3);
            jU = f0Var3.u();
            cVar2 = cVar4;
            uVar2 = uVar;
            i13 = 1;
            longRef = new Ref.LongRef();
            longRef.f108335a = jU;
            cVar3 = cVar2;
            rVar2.f9370a = cVar2;
            rVar2.f9371b = function14;
            rVar2.f9372c = u3Var2;
            rVar2.f9373d = function13;
            rVar2.f9374e = cVar3;
            rVar2.f9375f = longRef;
            rVar2.f9377h = i13;
            objX1 = androidx.compose.ui.input.pointer.c.x1(cVar3, uVar2, rVar2, i13, uVar2);
            if (objX1 == coroutineSingletons) {
            }
        }
    }

    public static Unit n() {
        return Unit.f107790a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final Object n0(androidx.compose.ui.input.pointer.c cVar, long j10, Function1<? super androidx.compose.ui.input.pointer.f0, Unit> function1, u3 u3Var, Function1<? super androidx.compose.ui.input.pointer.f0, Boolean> function12, Continuation<? super androidx.compose.ui.input.pointer.f0> continuation) {
        androidx.compose.ui.input.pointer.f0 f0Var;
        androidx.compose.ui.input.pointer.f0 f0Var2;
        androidx.compose.ui.input.pointer.f0 f0Var3;
        long jU = j10;
        if (q0(cVar.Z8(), jU)) {
            return null;
        }
        while (true) {
            Ref.LongRef longRef = new Ref.LongRef();
            longRef.f108335a = jU;
            while (true) {
                androidx.compose.ui.input.pointer.s sVar = (androidx.compose.ui.input.pointer.s) androidx.compose.ui.input.pointer.c.x1(cVar, null, continuation, 1, null);
                List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
                int size = listE.size();
                int i10 = 0;
                while (true) {
                    if (i10 >= size) {
                        f0Var = null;
                        break;
                    }
                    f0Var = listE.get(i10);
                    if (Boolean.valueOf(androidx.compose.ui.input.pointer.e0.d(f0Var.u(), longRef.f108335a)).booleanValue()) {
                        break;
                    }
                    i10++;
                }
                f0Var2 = f0Var;
                if (f0Var2 == null) {
                    f0Var2 = null;
                    break;
                }
                if (androidx.compose.ui.input.pointer.t.e(f0Var2)) {
                    List<androidx.compose.ui.input.pointer.f0> listE2 = sVar.e();
                    int size2 = listE2.size();
                    while (true) {
                        if (i >= size2) {
                            f0Var3 = null;
                            break;
                        }
                        f0Var3 = listE2.get(i);
                        if (Boolean.valueOf(f0Var3.z()).booleanValue()) {
                            break;
                        }
                        i++;
                    }
                    androidx.compose.ui.input.pointer.f0 f0Var4 = f0Var3;
                    if (f0Var4 == null) {
                        break;
                    }
                    longRef.f108335a = f0Var4.u();
                } else {
                    long jM = androidx.compose.ui.input.pointer.t.m(f0Var2);
                    if (Boolean.valueOf(1 ^ ((u3Var == null ? o0.g.m(jM) : u3Var == u3.Vertical ? Float.intBitsToFloat((int) (jM & 4294967295L)) : Float.intBitsToFloat((int) (jM >> 32))) == 0.0f ? 1 : 0)).booleanValue()) {
                        break;
                    }
                }
            }
            if (f0Var2 == null || function12.invoke(f0Var2).booleanValue()) {
                return null;
            }
            if (androidx.compose.ui.input.pointer.t.e(f0Var2)) {
                return f0Var2;
            }
            function1.invoke(f0Var2);
            jU = f0Var2.u();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0048 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0046 -> B:18:0x0049). Please report as a decompilation issue!!! */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object o0(@qd.l androidx.compose.ui.input.pointer.c cVar, long j10, @qd.l Function1<? super androidx.compose.ui.input.pointer.f0, Unit> function1, @qd.l Continuation<? super Boolean> continuation) {
        q qVar;
        androidx.compose.ui.input.pointer.f0 f0Var;
        if (continuation instanceof q) {
            qVar = (q) continuation;
            int i10 = qVar.f9369d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                qVar.f9369d = i10 - Integer.MIN_VALUE;
            } else {
                qVar = new q(continuation);
            }
        }
        Object objW = qVar.f9368c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = qVar.f9369d;
        if (i11 == 0) {
            ResultKt.n(objW);
            qVar.f9366a = cVar;
            qVar.f9367b = function1;
            qVar.f9369d = 1;
            objW = w(cVar, j10, qVar);
            if (objW == coroutineSingletons) {
            }
            f0Var = (androidx.compose.ui.input.pointer.f0) objW;
            if (f0Var == null) {
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Function1<? super androidx.compose.ui.input.pointer.f0, Unit> function12 = (Function1) qVar.f9367b;
            androidx.compose.ui.input.pointer.c cVar2 = (androidx.compose.ui.input.pointer.c) qVar.f9366a;
            ResultKt.n(objW);
            function1 = function12;
            cVar = cVar2;
            f0Var = (androidx.compose.ui.input.pointer.f0) objW;
            if (f0Var == null) {
                if (androidx.compose.ui.input.pointer.t.e(f0Var)) {
                    return Boolean.TRUE;
                }
                function1.invoke(f0Var);
                j10 = f0Var.u();
                qVar.f9366a = cVar;
                qVar.f9367b = function1;
                qVar.f9369d = 1;
                objW = w(cVar, j10, qVar);
                if (objW == coroutineSingletons) {
                    return coroutineSingletons;
                }
                f0Var = (androidx.compose.ui.input.pointer.f0) objW;
                if (f0Var == null) {
                    return Boolean.FALSE;
                }
            }
        }
    }

    public static Unit p(androidx.compose.ui.input.pointer.f0 f0Var, androidx.compose.ui.input.pointer.f0 f0Var2, o0.g gVar) {
        return Unit.f107790a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x0116, code lost:
    
        if ((r0 == 0.0f) == false) goto L59;
     */
    /* JADX WARN: Path cross not found for [B:35:0x00c3, B:46:0x00ef], limit reached: 73 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0080 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00b4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0081 -> B:23:0x0087). Please report as a decompilation issue!!! */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object p0(@qd.l androidx.compose.ui.input.pointer.c cVar, long j10, @qd.l Function1<? super androidx.compose.ui.input.pointer.f0, Unit> function1, @qd.l Continuation<? super Boolean> continuation) {
        s sVar;
        long jU;
        u3 u3Var;
        s sVar2;
        androidx.compose.ui.input.pointer.c cVar2;
        Function1<? super androidx.compose.ui.input.pointer.f0, Unit> function12;
        u3 u3Var2;
        androidx.compose.ui.input.pointer.c cVar3;
        Ref.LongRef longRef;
        Object objX1;
        androidx.compose.ui.input.pointer.c cVar4;
        androidx.compose.ui.input.pointer.f0 f0Var;
        float fIntBitsToFloat;
        androidx.compose.ui.input.pointer.f0 f0Var2;
        if (continuation instanceof s) {
            sVar = (s) continuation;
            int i10 = sVar.f9384g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                sVar.f9384g = i10 - Integer.MIN_VALUE;
            } else {
                sVar = new s(continuation);
            }
        }
        Object obj = sVar.f9383f;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = sVar.f9384g;
        int i12 = 1;
        androidx.compose.ui.input.pointer.f0 f0Var3 = null;
        androidx.compose.ui.input.pointer.u uVar = null;
        if (i11 == 0) {
            ResultKt.n(obj);
            u3 u3Var3 = u3.Horizontal;
            jU = j10;
            if (!q0(cVar.Z8(), jU)) {
                u3Var = u3Var3;
                sVar2 = sVar;
                cVar2 = cVar;
                function12 = function1;
                Ref.LongRef longRef2 = new Ref.LongRef();
                longRef2.f108335a = jU;
                cVar3 = cVar2;
                u3Var2 = u3Var;
                longRef = longRef2;
                sVar2.f9378a = function12;
                sVar2.f9379b = cVar2;
                sVar2.f9380c = u3Var2;
                sVar2.f9381d = cVar3;
                sVar2.f9382e = longRef;
                sVar2.f9384g = i12;
                objX1 = androidx.compose.ui.input.pointer.c.x1(cVar3, uVar, sVar2, i12, uVar);
                if (objX1 == coroutineSingletons) {
                }
            }
            return Boolean.valueOf(f0Var3 == null);
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        longRef = (Ref.LongRef) sVar.f9382e;
        cVar3 = (androidx.compose.ui.input.pointer.c) sVar.f9381d;
        u3Var2 = (u3) sVar.f9380c;
        androidx.compose.ui.input.pointer.c cVar5 = (androidx.compose.ui.input.pointer.c) sVar.f9379b;
        Function1<? super androidx.compose.ui.input.pointer.f0, Unit> function13 = (Function1) sVar.f9378a;
        ResultKt.n(obj);
        s sVar3 = sVar;
        function12 = function13;
        androidx.compose.ui.input.pointer.s sVar4 = (androidx.compose.ui.input.pointer.s) obj;
        List<androidx.compose.ui.input.pointer.f0> listE = sVar4.e();
        int size = listE.size();
        int i13 = 0;
        while (true) {
            if (i13 < size) {
                cVar4 = cVar3;
                f0Var = null;
                break;
            }
            f0Var = listE.get(i13);
            cVar4 = cVar3;
            if (androidx.compose.ui.input.pointer.e0.d(f0Var.u(), longRef.f108335a)) {
                break;
            }
            i13++;
            cVar3 = cVar4;
        }
        androidx.compose.ui.input.pointer.f0 f0Var4 = f0Var;
        if (f0Var4 == null) {
            if (androidx.compose.ui.input.pointer.t.e(f0Var4)) {
                List<androidx.compose.ui.input.pointer.f0> listE2 = sVar4.e();
                int size2 = listE2.size();
                int i14 = 0;
                while (true) {
                    if (i14 >= size2) {
                        f0Var2 = null;
                        break;
                    }
                    f0Var2 = listE2.get(i14);
                    if (f0Var2.z()) {
                        break;
                    }
                    i14++;
                }
                androidx.compose.ui.input.pointer.f0 f0Var5 = f0Var2;
                if (f0Var5 != null) {
                    longRef.f108335a = f0Var5.u();
                    cVar3 = cVar4;
                    cVar2 = cVar5;
                    sVar2 = sVar3;
                    i12 = 1;
                    uVar = null;
                    sVar2.f9378a = function12;
                    sVar2.f9379b = cVar2;
                    sVar2.f9380c = u3Var2;
                    sVar2.f9381d = cVar3;
                    sVar2.f9382e = longRef;
                    sVar2.f9384g = i12;
                    objX1 = androidx.compose.ui.input.pointer.c.x1(cVar3, uVar, sVar2, i12, uVar);
                    if (objX1 == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    s sVar5 = sVar2;
                    cVar5 = cVar2;
                    obj = objX1;
                    sVar3 = sVar5;
                    androidx.compose.ui.input.pointer.s sVar42 = (androidx.compose.ui.input.pointer.s) obj;
                    List<androidx.compose.ui.input.pointer.f0> listE3 = sVar42.e();
                    int size3 = listE3.size();
                    int i132 = 0;
                    while (true) {
                        if (i132 < size3) {
                        }
                        i132++;
                        cVar3 = cVar4;
                    }
                    androidx.compose.ui.input.pointer.f0 f0Var42 = f0Var;
                    if (f0Var42 == null) {
                        f0Var42 = null;
                    }
                }
            } else {
                long jM = androidx.compose.ui.input.pointer.t.m(f0Var42);
                if (u3Var2 != null) {
                    fIntBitsToFloat = Float.intBitsToFloat((int) (u3Var2 == u3.Vertical ? jM & 4294967295L : jM >> 32));
                } else {
                    fIntBitsToFloat = o0.g.m(jM);
                }
            }
        }
        if (f0Var42 == null || f0Var42.J()) {
            f0Var3 = null;
        } else if (androidx.compose.ui.input.pointer.t.e(f0Var42)) {
            f0Var3 = f0Var42;
        } else {
            function12.invoke(f0Var42);
            u3Var = u3Var2;
            jU = f0Var42.u();
            cVar2 = cVar5;
            sVar2 = sVar3;
            i12 = 1;
            uVar = null;
            Ref.LongRef longRef22 = new Ref.LongRef();
            longRef22.f108335a = jU;
            cVar3 = cVar2;
            u3Var2 = u3Var;
            longRef = longRef22;
            sVar2.f9378a = function12;
            sVar2.f9379b = cVar2;
            sVar2.f9380c = u3Var2;
            sVar2.f9381d = cVar3;
            sVar2.f9382e = longRef;
            sVar2.f9384g = i12;
            objX1 = androidx.compose.ui.input.pointer.c.x1(cVar3, uVar, sVar2, i12, uVar);
            if (objX1 == coroutineSingletons) {
            }
        }
        return Boolean.valueOf(f0Var3 == null);
    }

    public static Unit q(o0.g gVar) {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean q0(androidx.compose.ui.input.pointer.s sVar, long j10) {
        androidx.compose.ui.input.pointer.f0 f0Var;
        List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
        int size = listE.size();
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                f0Var = null;
                break;
            }
            f0Var = listE.get(i10);
            if (androidx.compose.ui.input.pointer.e0.d(f0Var.u(), j10)) {
                break;
            }
            i10++;
        }
        androidx.compose.ui.input.pointer.f0 f0Var2 = f0Var;
        if (f0Var2 != null && f0Var2.z()) {
            z10 = true;
        }
        return true ^ z10;
    }

    public static Unit r(o0.g gVar) {
        return Unit.f107790a;
    }

    public static final float r0(@qd.l androidx.compose.ui.platform.l5 l5Var, int i10) {
        androidx.compose.ui.input.pointer.t0.f33964b.getClass();
        return i10 == androidx.compose.ui.input.pointer.t0.f33967e ? l5Var.g() * f9256c : l5Var.g();
    }

    public static Unit s() {
        return Unit.f107790a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:169:0x065a, code lost:
    
        if (q0(r10.Z8(), r2) != false) goto L170;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x0704, code lost:
    
        if (o0.g.m(androidx.compose.ui.input.pointer.t.m(r3)) == 0.0f) goto L200;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0238, code lost:
    
        if (r2 == false) goto L85;
     */
    /* JADX WARN: Path cross not found for [B:130:0x0538, B:132:0x0546], limit reached: 227 */
    /* JADX WARN: Path cross not found for [B:135:0x054d, B:130:0x0538], limit reached: 227 */
    /* JADX WARN: Path cross not found for [B:198:0x06f9, B:187:0x06cd], limit reached: 227 */
    /* JADX WARN: Removed duplicated region for block: B:107:0x045f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x04ea  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0504  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0553  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0583  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x060f  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x061b  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x063c  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x06a0  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x06c5  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x06c7  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x071d  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0721  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0725  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0729  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x06be A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0451 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:230:0x052c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:234:0x02e4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:238:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:240:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:243:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0424  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:101:0x0448 -> B:91:0x03ee). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:115:0x049f -> B:162:0x0618). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:158:0x0601 -> B:159:0x0609). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:165:0x0627 -> B:85:0x03c5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:173:0x068d -> B:175:0x0690). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0257 -> B:78:0x03aa). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x02ed -> B:47:0x02f1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x035a -> B:78:0x03aa). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x039f -> B:75:0x03a1). Please report as a decompilation issue!!! */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object s0(@qd.l androidx.compose.ui.input.pointer.c cVar, @qd.l androidx.compose.ui.input.pointer.f0 f0Var, @qd.l Function0<Boolean> function0, @qd.m u3 u3Var, @qd.l Function3<? super androidx.compose.ui.input.pointer.f0, ? super androidx.compose.ui.input.pointer.f0, ? super o0.g, Unit> function3, @qd.l Function2<? super androidx.compose.ui.input.pointer.f0, ? super o0.g, Unit> function2, @qd.l Function0<Unit> function02, @qd.l Function1<? super androidx.compose.ui.input.pointer.f0, Unit> function1, @qd.l Continuation<? super Unit> continuation) {
        t tVar;
        long j10;
        long j11;
        androidx.compose.ui.input.pointer.f0 f0Var2;
        u3 u3Var2;
        Function2<? super androidx.compose.ui.input.pointer.f0, ? super o0.g, Unit> function22;
        Function0<Unit> function03;
        Function1<? super androidx.compose.ui.input.pointer.f0, Unit> function12;
        boolean z10;
        Function3<? super androidx.compose.ui.input.pointer.f0, ? super androidx.compose.ui.input.pointer.f0, ? super o0.g, Unit> function32;
        androidx.compose.ui.input.pointer.c cVar2;
        androidx.compose.ui.input.pointer.f0 f0Var3;
        Ref.LongRef longRef;
        float fR0;
        Ref.LongRef longRef2;
        Function3<? super androidx.compose.ui.input.pointer.f0, ? super androidx.compose.ui.input.pointer.f0, ? super o0.g, Unit> function33;
        Ref.LongRef longRef3;
        androidx.compose.ui.input.pointer.c cVar3;
        Function1<? super androidx.compose.ui.input.pointer.f0, Unit> function13;
        Function0<Unit> function04;
        CoroutineSingletons coroutineSingletons;
        o5 o5Var;
        androidx.compose.ui.input.pointer.f0 f0Var4;
        androidx.compose.ui.input.pointer.f0 f0Var5;
        o5 o5Var2;
        Ref.LongRef longRef4;
        androidx.compose.ui.input.pointer.f0 f0Var6;
        int i10;
        int i11;
        Ref.LongRef longRef5;
        androidx.compose.ui.input.pointer.f0 f0Var7;
        androidx.compose.ui.input.pointer.f0 f0Var8;
        Function1<? super androidx.compose.ui.input.pointer.f0, Unit> function14;
        Function0<Unit> function05;
        Function2<? super androidx.compose.ui.input.pointer.f0, ? super o0.g, Unit> function23;
        Function3<? super androidx.compose.ui.input.pointer.f0, ? super androidx.compose.ui.input.pointer.f0, ? super o0.g, Unit> function34;
        u3 u3Var3;
        androidx.compose.ui.input.pointer.c cVar4;
        float f10;
        Ref.LongRef longRef6;
        Function0<Unit> function06;
        u3 u3Var4;
        o5 o5Var3;
        Ref.LongRef longRef7;
        androidx.compose.ui.input.pointer.c cVar5;
        List<androidx.compose.ui.input.pointer.f0> listE;
        int size;
        int i12;
        CoroutineSingletons coroutineSingletons2;
        o5 o5Var4;
        androidx.compose.ui.input.pointer.f0 f0Var9;
        androidx.compose.ui.input.pointer.f0 f0Var10;
        o5 o5Var5;
        CoroutineSingletons coroutineSingletons3;
        androidx.compose.ui.input.pointer.f0 f0Var11;
        float fR02;
        androidx.compose.ui.input.pointer.c cVar6;
        androidx.compose.ui.input.pointer.f0 f0Var12;
        androidx.compose.ui.input.pointer.f0 f0Var13;
        List<androidx.compose.ui.input.pointer.f0> list;
        int i13;
        int size2;
        int i14;
        int size3;
        int i15;
        long jX;
        long jU;
        androidx.compose.ui.input.pointer.c cVar7;
        androidx.compose.ui.input.pointer.f0 f0Var14;
        androidx.compose.ui.input.pointer.f0 f0Var15;
        if (continuation instanceof t) {
            tVar = (t) continuation;
            int i16 = tVar.f9400p;
            if ((i16 & Integer.MIN_VALUE) != 0) {
                tVar.f9400p = i16 - Integer.MIN_VALUE;
            } else {
                tVar = new t(continuation);
            }
        }
        t tVar2 = tVar;
        Object objX1 = tVar2.f9399o;
        CoroutineSingletons coroutineSingletons4 = CoroutineSingletons.COROUTINE_SUSPENDED;
        switch (tVar2.f9400p) {
            case 0:
                j10 = o0.d.f114479d;
                j11 = 9223372034707292159L;
                ResultKt.n(objX1);
                boolean zBooleanValue = function0.invoke().booleanValue();
                if (!zBooleanValue) {
                    f0Var.a();
                }
                tVar2.f9385a = cVar;
                f0Var2 = f0Var;
                tVar2.f9386b = f0Var2;
                u3Var2 = u3Var;
                tVar2.f9387c = u3Var2;
                tVar2.f9388d = function3;
                function22 = function2;
                tVar2.f9389e = function22;
                function03 = function02;
                tVar2.f9390f = function03;
                function12 = function1;
                tVar2.f9391g = function12;
                tVar2.f9397m = zBooleanValue;
                tVar2.f9400p = 1;
                Object objF = j5.f(cVar, false, null, tVar2, 2, null);
                if (objF == coroutineSingletons4) {
                    return coroutineSingletons4;
                }
                z10 = zBooleanValue;
                objX1 = objF;
                function32 = function3;
                cVar2 = cVar;
                f0Var3 = (androidx.compose.ui.input.pointer.f0) objX1;
                longRef = new Ref.LongRef();
                o0.g.f114490b.getClass();
                longRef.f108335a = o0.g.f114491c;
                break;
                break;
            case 1:
                j10 = o0.d.f114479d;
                j11 = 9223372034707292159L;
                z10 = tVar2.f9397m;
                Function1<? super androidx.compose.ui.input.pointer.f0, Unit> function15 = (Function1) tVar2.f9391g;
                Function0<Unit> function07 = (Function0) tVar2.f9390f;
                Function2<? super androidx.compose.ui.input.pointer.f0, ? super o0.g, Unit> function24 = (Function2) tVar2.f9389e;
                function32 = (Function3) tVar2.f9388d;
                u3 u3Var5 = (u3) tVar2.f9387c;
                androidx.compose.ui.input.pointer.f0 f0Var16 = (androidx.compose.ui.input.pointer.f0) tVar2.f9386b;
                cVar2 = (androidx.compose.ui.input.pointer.c) tVar2.f9385a;
                ResultKt.n(objX1);
                u3Var2 = u3Var5;
                f0Var2 = f0Var16;
                function12 = function15;
                function03 = function07;
                function22 = function24;
                f0Var3 = (androidx.compose.ui.input.pointer.f0) objX1;
                longRef = new Ref.LongRef();
                o0.g.f114490b.getClass();
                longRef.f108335a = o0.g.f114491c;
                break;
            case 2:
                j10 = o0.d.f114479d;
                j11 = 9223372034707292159L;
                fR0 = tVar2.f9398n;
                o5 o5Var6 = (o5) tVar2.f9395k;
                Ref.LongRef longRef8 = (Ref.LongRef) tVar2.f9394j;
                androidx.compose.ui.input.pointer.c cVar8 = (androidx.compose.ui.input.pointer.c) tVar2.f9393i;
                longRef2 = (Ref.LongRef) tVar2.f9392h;
                androidx.compose.ui.input.pointer.f0 f0Var17 = (androidx.compose.ui.input.pointer.f0) tVar2.f9391g;
                Function1<? super androidx.compose.ui.input.pointer.f0, Unit> function16 = (Function1) tVar2.f9390f;
                Function0<Unit> function08 = (Function0) tVar2.f9389e;
                function22 = (Function2) tVar2.f9388d;
                function33 = (Function3) tVar2.f9387c;
                u3 u3Var6 = (u3) tVar2.f9386b;
                androidx.compose.ui.input.pointer.c cVar9 = (androidx.compose.ui.input.pointer.c) tVar2.f9385a;
                ResultKt.n(objX1);
                longRef3 = longRef8;
                cVar3 = cVar9;
                function13 = function16;
                u3Var2 = u3Var6;
                function04 = function08;
                cVar2 = cVar8;
                androidx.compose.ui.input.pointer.s sVar = (androidx.compose.ui.input.pointer.s) objX1;
                List<androidx.compose.ui.input.pointer.f0> listE2 = sVar.e();
                int size4 = listE2.size();
                float f11 = fR0;
                int i17 = 0;
                while (true) {
                    if (i17 >= size4) {
                        androidx.compose.ui.input.pointer.f0 f0Var18 = listE2.get(i17);
                        i10 = i17;
                        o5Var = o5Var6;
                        i11 = size4;
                        coroutineSingletons = coroutineSingletons4;
                        if (androidx.compose.ui.input.pointer.e0.d(f0Var18.u(), longRef3.f108335a)) {
                            f0Var4 = f0Var18;
                        } else {
                            i17 = i10 + 1;
                            o5Var6 = o5Var;
                            size4 = i11;
                            coroutineSingletons4 = coroutineSingletons;
                        }
                    } else {
                        coroutineSingletons = coroutineSingletons4;
                        o5Var = o5Var6;
                        f0Var4 = null;
                    }
                }
                f0Var5 = f0Var4;
                if (f0Var5 != null && !f0Var5.J()) {
                    if (androidx.compose.ui.input.pointer.t.e(f0Var5)) {
                        o5 o5Var7 = o5Var;
                        long jE = o5.e(o5Var7, androidx.compose.ui.input.pointer.t.m(f0Var5), f11, false, 4, null);
                        fR0 = f11;
                        if ((jE & j11) != j10) {
                            f0Var5.a();
                            longRef2.f108335a = jE;
                            if (f0Var5.J()) {
                                cVar2 = cVar3;
                                f0Var3 = f0Var17;
                                coroutineSingletons4 = coroutineSingletons;
                                if (f0Var5 != null || f0Var5.J()) {
                                    f0Var2 = f0Var5;
                                    longRef = longRef2;
                                    function32 = function33;
                                    function03 = function04;
                                    function12 = function13;
                                    if (f0Var2 == null) {
                                        List<androidx.compose.ui.input.pointer.f0> listE3 = cVar2.Z8().e();
                                        int size5 = listE3.size();
                                        for (int i18 = 0; i18 < size5; i18++) {
                                            if (listE3.get(i18).z()) {
                                                f0Var8 = f0Var3;
                                                longRef5 = longRef;
                                                f0Var7 = f0Var2;
                                                function23 = function22;
                                                function14 = function12;
                                                cVar4 = cVar2;
                                                u3Var3 = u3Var2;
                                                function34 = function32;
                                                function05 = function03;
                                                androidx.compose.ui.input.pointer.u uVar = androidx.compose.ui.input.pointer.u.Final;
                                                tVar2.f9385a = cVar4;
                                                tVar2.f9386b = u3Var3;
                                                tVar2.f9387c = function34;
                                                tVar2.f9388d = function23;
                                                tVar2.f9389e = function05;
                                                tVar2.f9390f = function14;
                                                tVar2.f9391g = f0Var8;
                                                tVar2.f9392h = f0Var7;
                                                tVar2.f9393i = longRef5;
                                                tVar2.f9394j = null;
                                                tVar2.f9395k = null;
                                                tVar2.f9396l = null;
                                                tVar2.f9400p = 4;
                                                objX1 = cVar4.W8(uVar, tVar2);
                                                if (objX1 == coroutineSingletons4) {
                                                    return coroutineSingletons4;
                                                }
                                                androidx.compose.ui.input.pointer.s sVar2 = (androidx.compose.ui.input.pointer.s) objX1;
                                                List<androidx.compose.ui.input.pointer.f0> listE4 = sVar2.e();
                                                size2 = listE4.size();
                                                i14 = 0;
                                                while (true) {
                                                    if (i14 < size2) {
                                                        if (listE4.get(i14).J()) {
                                                            List<androidx.compose.ui.input.pointer.f0> listE5 = sVar2.e();
                                                            int size6 = listE5.size();
                                                            for (int i19 = 0; i19 < size6; i19++) {
                                                                if (!listE5.get(i19).z()) {
                                                                }
                                                            }
                                                        } else {
                                                            i14++;
                                                        }
                                                    }
                                                }
                                                List<androidx.compose.ui.input.pointer.f0> listE6 = sVar2.e();
                                                size3 = listE6.size();
                                                for (i15 = 0; i15 < size3; i15++) {
                                                    if (listE6.get(i15).z()) {
                                                        androidx.compose.ui.input.pointer.f0 f0Var19 = (androidx.compose.ui.input.pointer.f0) CollectionsKt.L2(sVar2.e());
                                                        if (f0Var19 != null) {
                                                            jX = f0Var19.x();
                                                        } else {
                                                            o0.g.f114490b.getClass();
                                                            jX = o0.g.f114491c;
                                                        }
                                                        long jV = o0.g.v(jX, f0Var8.x());
                                                        long jU2 = f0Var8.u();
                                                        int iG = f0Var8.G();
                                                        if (q0(cVar4.Z8(), jU2)) {
                                                            coroutineSingletons3 = coroutineSingletons4;
                                                            longRef = longRef5;
                                                            f0Var3 = f0Var8;
                                                            function12 = function14;
                                                            function03 = function05;
                                                            function32 = function34;
                                                            u3Var2 = u3Var3;
                                                            cVar2 = cVar4;
                                                            function22 = function23;
                                                            f0Var2 = null;
                                                            coroutineSingletons4 = coroutineSingletons3;
                                                            if (f0Var2 == null) {
                                                            }
                                                        } else {
                                                            fR02 = r0(cVar4.c(), iG);
                                                            longRef7 = new Ref.LongRef();
                                                            longRef7.f108335a = jU2;
                                                            o5Var3 = new o5(u3Var3, jV, null);
                                                            cVar5 = cVar4;
                                                            tVar2.f9385a = cVar5;
                                                            tVar2.f9386b = u3Var3;
                                                            tVar2.f9387c = function34;
                                                            tVar2.f9388d = function23;
                                                            tVar2.f9389e = function05;
                                                            tVar2.f9390f = function14;
                                                            tVar2.f9391g = f0Var8;
                                                            tVar2.f9392h = longRef5;
                                                            tVar2.f9393i = cVar4;
                                                            tVar2.f9394j = longRef7;
                                                            tVar2.f9395k = o5Var3;
                                                            tVar2.f9396l = null;
                                                            tVar2.f9398n = fR02;
                                                            tVar2.f9400p = 5;
                                                            float f12 = fR02;
                                                            objX1 = androidx.compose.ui.input.pointer.c.x1(cVar4, null, tVar2, 1, null);
                                                            if (objX1 == coroutineSingletons4) {
                                                                return coroutineSingletons4;
                                                            }
                                                            u3Var4 = u3Var3;
                                                            function06 = function05;
                                                            longRef6 = longRef5;
                                                            f10 = f12;
                                                            androidx.compose.ui.input.pointer.s sVar3 = (androidx.compose.ui.input.pointer.s) objX1;
                                                            listE = sVar3.e();
                                                            size = listE.size();
                                                            float f13 = f10;
                                                            i12 = 0;
                                                            while (true) {
                                                                if (i12 >= size) {
                                                                    f0Var9 = listE.get(i12);
                                                                    o5Var4 = o5Var3;
                                                                    list = listE;
                                                                    i13 = size;
                                                                    coroutineSingletons2 = coroutineSingletons4;
                                                                    if (!androidx.compose.ui.input.pointer.e0.d(f0Var9.u(), longRef7.f108335a)) {
                                                                        i12++;
                                                                        o5Var3 = o5Var4;
                                                                        listE = list;
                                                                        size = i13;
                                                                        coroutineSingletons4 = coroutineSingletons2;
                                                                    }
                                                                } else {
                                                                    coroutineSingletons2 = coroutineSingletons4;
                                                                    o5Var4 = o5Var3;
                                                                    f0Var9 = null;
                                                                }
                                                            }
                                                            f0Var10 = f0Var9;
                                                            if (f0Var10 != null && !f0Var10.J()) {
                                                                if (androidx.compose.ui.input.pointer.t.e(f0Var10)) {
                                                                    o5 o5Var8 = o5Var4;
                                                                    o5Var5 = o5Var8;
                                                                    if ((o5.e(o5Var8, androidx.compose.ui.input.pointer.t.m(f0Var10), f13, false, 4, null) & j11) != j10) {
                                                                        f0Var10.a();
                                                                        longRef6.f108335a = androidx.compose.ui.input.pointer.t.k(f0Var10);
                                                                        if (f0Var10.J()) {
                                                                            androidx.compose.ui.input.pointer.c cVar10 = cVar5;
                                                                            function03 = function06;
                                                                            cVar2 = cVar10;
                                                                            longRef = longRef6;
                                                                            function22 = function23;
                                                                            function32 = function34;
                                                                            u3Var2 = u3Var4;
                                                                            coroutineSingletons3 = coroutineSingletons2;
                                                                            f0Var2 = f0Var10;
                                                                            f0Var3 = f0Var8;
                                                                            function12 = function14;
                                                                            coroutineSingletons4 = coroutineSingletons3;
                                                                            if (f0Var2 == null) {
                                                                            }
                                                                        } else {
                                                                            o5.i(o5Var5, 0L, 1, null);
                                                                            fR02 = f13;
                                                                            longRef5 = longRef6;
                                                                            function05 = function06;
                                                                            u3Var3 = u3Var4;
                                                                            o5Var3 = o5Var5;
                                                                            coroutineSingletons4 = coroutineSingletons2;
                                                                        }
                                                                    } else {
                                                                        androidx.compose.ui.input.pointer.u uVar2 = androidx.compose.ui.input.pointer.u.Final;
                                                                        tVar2.f9385a = cVar5;
                                                                        tVar2.f9386b = u3Var4;
                                                                        tVar2.f9387c = function34;
                                                                        tVar2.f9388d = function23;
                                                                        tVar2.f9389e = function06;
                                                                        tVar2.f9390f = function14;
                                                                        tVar2.f9391g = f0Var8;
                                                                        tVar2.f9392h = longRef6;
                                                                        tVar2.f9393i = cVar4;
                                                                        tVar2.f9394j = longRef7;
                                                                        tVar2.f9395k = o5Var5;
                                                                        tVar2.f9396l = f0Var10;
                                                                        tVar2.f9398n = f13;
                                                                        tVar2.f9400p = 6;
                                                                        Object objW8 = cVar4.W8(uVar2, tVar2);
                                                                        coroutineSingletons3 = coroutineSingletons2;
                                                                        if (objW8 == coroutineSingletons3) {
                                                                            return coroutineSingletons3;
                                                                        }
                                                                        androidx.compose.ui.input.pointer.f0 f0Var20 = f0Var8;
                                                                        f0Var11 = f0Var10;
                                                                        fR02 = f13;
                                                                        cVar6 = cVar5;
                                                                        f0Var12 = f0Var20;
                                                                        longRef5 = longRef6;
                                                                        function05 = function06;
                                                                        u3Var3 = u3Var4;
                                                                        if (f0Var11.J()) {
                                                                            f0Var8 = f0Var12;
                                                                            cVar5 = cVar6;
                                                                            coroutineSingletons4 = coroutineSingletons3;
                                                                            o5Var3 = o5Var5;
                                                                        } else {
                                                                            longRef = longRef5;
                                                                            function12 = function14;
                                                                            function22 = function23;
                                                                            f0Var3 = f0Var12;
                                                                            f0Var2 = null;
                                                                            function03 = function05;
                                                                            function32 = function34;
                                                                            u3Var2 = u3Var3;
                                                                            cVar2 = cVar6;
                                                                            coroutineSingletons4 = coroutineSingletons3;
                                                                            if (f0Var2 == null) {
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    List<androidx.compose.ui.input.pointer.f0> listE7 = sVar3.e();
                                                                    int size7 = listE7.size();
                                                                    int i20 = 0;
                                                                    while (true) {
                                                                        if (i20 < size7) {
                                                                            f0Var13 = listE7.get(i20);
                                                                            if (!f0Var13.z()) {
                                                                                i20++;
                                                                            }
                                                                        } else {
                                                                            f0Var13 = null;
                                                                        }
                                                                    }
                                                                    androidx.compose.ui.input.pointer.f0 f0Var21 = f0Var13;
                                                                    if (f0Var21 != null) {
                                                                        longRef7.f108335a = f0Var21.u();
                                                                        fR02 = f13;
                                                                        longRef5 = longRef6;
                                                                        function05 = function06;
                                                                        u3Var3 = u3Var4;
                                                                        o5Var3 = o5Var4;
                                                                        coroutineSingletons4 = coroutineSingletons2;
                                                                    }
                                                                }
                                                                tVar2.f9385a = cVar5;
                                                                tVar2.f9386b = u3Var3;
                                                                tVar2.f9387c = function34;
                                                                tVar2.f9388d = function23;
                                                                tVar2.f9389e = function05;
                                                                tVar2.f9390f = function14;
                                                                tVar2.f9391g = f0Var8;
                                                                tVar2.f9392h = longRef5;
                                                                tVar2.f9393i = cVar4;
                                                                tVar2.f9394j = longRef7;
                                                                tVar2.f9395k = o5Var3;
                                                                tVar2.f9396l = null;
                                                                tVar2.f9398n = fR02;
                                                                tVar2.f9400p = 5;
                                                                float f122 = fR02;
                                                                objX1 = androidx.compose.ui.input.pointer.c.x1(cVar4, null, tVar2, 1, null);
                                                                if (objX1 == coroutineSingletons4) {
                                                                }
                                                            }
                                                            androidx.compose.ui.input.pointer.c cVar11 = cVar5;
                                                            function03 = function06;
                                                            cVar2 = cVar11;
                                                            f0Var3 = f0Var8;
                                                            longRef = longRef6;
                                                            function22 = function23;
                                                            function32 = function34;
                                                            u3Var2 = u3Var4;
                                                            coroutineSingletons3 = coroutineSingletons2;
                                                            f0Var2 = null;
                                                            function12 = function14;
                                                            coroutineSingletons4 = coroutineSingletons3;
                                                            if (f0Var2 == null) {
                                                            }
                                                        }
                                                    }
                                                }
                                                f0Var3 = f0Var8;
                                                function12 = function14;
                                                function03 = function05;
                                                function32 = function34;
                                                u3Var2 = u3Var3;
                                                cVar2 = cVar4;
                                                function22 = function23;
                                                f0Var2 = f0Var7;
                                                longRef = longRef5;
                                                if (f0Var2 == null) {
                                                }
                                            }
                                        }
                                    }
                                    if (f0Var2 != null) {
                                        function32.r(f0Var3, f0Var2, o0.g.d(longRef.f108335a));
                                        function22.invoke(f0Var2, o0.g.d(longRef.f108335a));
                                        jU = f0Var2.u();
                                        break;
                                    }
                                    return Unit.f107790a;
                                }
                                longRef = longRef2;
                                function32 = function33;
                                function03 = function04;
                                function12 = function13;
                                long jU3 = f0Var3.u();
                                int iG2 = f0Var3.G();
                                o0.g.f114490b.getClass();
                                Ref.LongRef longRef9 = longRef;
                                long j12 = o0.g.f114491c;
                                if (q0(cVar2.Z8(), jU3)) {
                                    function13 = function12;
                                    f0Var5 = null;
                                    function04 = function03;
                                    function33 = function32;
                                    longRef2 = longRef9;
                                    if (f0Var5 != null) {
                                    }
                                    f0Var2 = f0Var5;
                                    longRef = longRef2;
                                    function32 = function33;
                                    function03 = function04;
                                    function12 = function13;
                                    if (f0Var2 == null) {
                                    }
                                    if (f0Var2 != null) {
                                    }
                                    return Unit.f107790a;
                                }
                                fR0 = r0(cVar2.c(), iG2);
                                longRef3 = new Ref.LongRef();
                                longRef3.f108335a = jU3;
                                o5Var2 = new o5(u3Var2, j12, null);
                                longRef4 = longRef9;
                                cVar3 = cVar2;
                            } else {
                                o5.i(o5Var7, 0L, 1, null);
                                fR0 = fR0;
                                longRef4 = longRef2;
                                f0Var3 = f0Var17;
                                function32 = function33;
                                function03 = function04;
                                function12 = function13;
                                o5Var2 = o5Var7;
                                coroutineSingletons4 = coroutineSingletons;
                            }
                        } else {
                            androidx.compose.ui.input.pointer.u uVar3 = androidx.compose.ui.input.pointer.u.Final;
                            tVar2.f9385a = cVar3;
                            tVar2.f9386b = u3Var2;
                            tVar2.f9387c = function33;
                            tVar2.f9388d = function22;
                            tVar2.f9389e = function04;
                            tVar2.f9390f = function13;
                            tVar2.f9391g = f0Var17;
                            tVar2.f9392h = longRef2;
                            tVar2.f9393i = cVar2;
                            tVar2.f9394j = longRef3;
                            tVar2.f9395k = o5Var7;
                            tVar2.f9396l = f0Var5;
                            tVar2.f9398n = fR0;
                            tVar2.f9400p = 3;
                            coroutineSingletons4 = coroutineSingletons;
                            if (cVar2.W8(uVar3, tVar2) == coroutineSingletons4) {
                                return coroutineSingletons4;
                            }
                            f0Var3 = f0Var17;
                            o5Var2 = o5Var7;
                            if (!f0Var5.J()) {
                                cVar2 = cVar3;
                                f0Var5 = null;
                                if (f0Var5 != null) {
                                }
                                f0Var2 = f0Var5;
                                longRef = longRef2;
                                function32 = function33;
                                function03 = function04;
                                function12 = function13;
                                if (f0Var2 == null) {
                                }
                                if (f0Var2 != null) {
                                }
                                return Unit.f107790a;
                            }
                            longRef4 = longRef2;
                            function32 = function33;
                            function03 = function04;
                            function12 = function13;
                        }
                    } else {
                        List<androidx.compose.ui.input.pointer.f0> listE8 = sVar.e();
                        int size8 = listE8.size();
                        int i21 = 0;
                        while (true) {
                            if (i21 < size8) {
                                f0Var6 = listE8.get(i21);
                                if (!f0Var6.z()) {
                                    i21++;
                                }
                            } else {
                                f0Var6 = null;
                            }
                        }
                        androidx.compose.ui.input.pointer.f0 f0Var22 = f0Var6;
                        if (f0Var22 != null) {
                            longRef3.f108335a = f0Var22.u();
                            fR0 = f11;
                            longRef4 = longRef2;
                            f0Var3 = f0Var17;
                            function32 = function33;
                            function03 = function04;
                            function12 = function13;
                            o5Var2 = o5Var;
                            coroutineSingletons4 = coroutineSingletons;
                        }
                    }
                    tVar2.f9385a = cVar3;
                    tVar2.f9386b = u3Var2;
                    tVar2.f9387c = function32;
                    tVar2.f9388d = function22;
                    tVar2.f9389e = function03;
                    tVar2.f9390f = function12;
                    tVar2.f9391g = f0Var3;
                    tVar2.f9392h = longRef4;
                    tVar2.f9393i = cVar2;
                    tVar2.f9394j = longRef3;
                    tVar2.f9395k = o5Var2;
                    tVar2.f9396l = null;
                    tVar2.f9398n = fR0;
                    tVar2.f9400p = 2;
                    androidx.compose.ui.input.pointer.f0 f0Var23 = f0Var3;
                    objX1 = androidx.compose.ui.input.pointer.c.x1(cVar2, null, tVar2, 1, null);
                    if (objX1 != coroutineSingletons4) {
                        return coroutineSingletons4;
                    }
                    function13 = function12;
                    function04 = function03;
                    function33 = function32;
                    longRef2 = longRef4;
                    o5Var6 = o5Var2;
                    f0Var17 = f0Var23;
                    androidx.compose.ui.input.pointer.s sVar4 = (androidx.compose.ui.input.pointer.s) objX1;
                    List<androidx.compose.ui.input.pointer.f0> listE22 = sVar4.e();
                    int size42 = listE22.size();
                    float f112 = fR0;
                    int i172 = 0;
                    while (true) {
                        if (i172 >= size42) {
                        }
                        i172 = i10 + 1;
                        o5Var6 = o5Var;
                        size42 = i11;
                        coroutineSingletons4 = coroutineSingletons;
                    }
                    f0Var5 = f0Var4;
                    if (f0Var5 != null) {
                        if (androidx.compose.ui.input.pointer.t.e(f0Var5)) {
                        }
                        tVar2.f9385a = cVar3;
                        tVar2.f9386b = u3Var2;
                        tVar2.f9387c = function32;
                        tVar2.f9388d = function22;
                        tVar2.f9389e = function03;
                        tVar2.f9390f = function12;
                        tVar2.f9391g = f0Var3;
                        tVar2.f9392h = longRef4;
                        tVar2.f9393i = cVar2;
                        tVar2.f9394j = longRef3;
                        tVar2.f9395k = o5Var2;
                        tVar2.f9396l = null;
                        tVar2.f9398n = fR0;
                        tVar2.f9400p = 2;
                        androidx.compose.ui.input.pointer.f0 f0Var232 = f0Var3;
                        objX1 = androidx.compose.ui.input.pointer.c.x1(cVar2, null, tVar2, 1, null);
                        if (objX1 != coroutineSingletons4) {
                        }
                    }
                }
                cVar2 = cVar3;
                f0Var3 = f0Var17;
                coroutineSingletons4 = coroutineSingletons;
                f0Var5 = null;
                if (f0Var5 != null) {
                }
                f0Var2 = f0Var5;
                longRef = longRef2;
                function32 = function33;
                function03 = function04;
                function12 = function13;
                if (f0Var2 == null) {
                }
                if (f0Var2 != null) {
                }
                return Unit.f107790a;
            case 3:
                j10 = o0.d.f114479d;
                j11 = 9223372034707292159L;
                fR0 = tVar2.f9398n;
                f0Var5 = (androidx.compose.ui.input.pointer.f0) tVar2.f9396l;
                o5 o5Var9 = (o5) tVar2.f9395k;
                longRef3 = (Ref.LongRef) tVar2.f9394j;
                androidx.compose.ui.input.pointer.c cVar12 = (androidx.compose.ui.input.pointer.c) tVar2.f9393i;
                Ref.LongRef longRef10 = (Ref.LongRef) tVar2.f9392h;
                androidx.compose.ui.input.pointer.f0 f0Var24 = (androidx.compose.ui.input.pointer.f0) tVar2.f9391g;
                Function1<? super androidx.compose.ui.input.pointer.f0, Unit> function17 = (Function1) tVar2.f9390f;
                Function0<Unit> function09 = (Function0) tVar2.f9389e;
                Function2<? super androidx.compose.ui.input.pointer.f0, ? super o0.g, Unit> function25 = (Function2) tVar2.f9388d;
                Function3<? super androidx.compose.ui.input.pointer.f0, ? super androidx.compose.ui.input.pointer.f0, ? super o0.g, Unit> function35 = (Function3) tVar2.f9387c;
                u3 u3Var7 = (u3) tVar2.f9386b;
                androidx.compose.ui.input.pointer.c cVar13 = (androidx.compose.ui.input.pointer.c) tVar2.f9385a;
                ResultKt.n(objX1);
                function04 = function09;
                function22 = function25;
                function33 = function35;
                f0Var3 = f0Var24;
                u3Var2 = u3Var7;
                function13 = function17;
                cVar2 = cVar12;
                longRef2 = longRef10;
                o5Var2 = o5Var9;
                cVar3 = cVar13;
                if (!f0Var5.J()) {
                }
                break;
            case 4:
                j10 = o0.d.f114479d;
                j11 = 9223372034707292159L;
                longRef5 = (Ref.LongRef) tVar2.f9393i;
                f0Var7 = (androidx.compose.ui.input.pointer.f0) tVar2.f9392h;
                f0Var8 = (androidx.compose.ui.input.pointer.f0) tVar2.f9391g;
                function14 = (Function1) tVar2.f9390f;
                function05 = (Function0) tVar2.f9389e;
                function23 = (Function2) tVar2.f9388d;
                function34 = (Function3) tVar2.f9387c;
                u3Var3 = (u3) tVar2.f9386b;
                cVar4 = (androidx.compose.ui.input.pointer.c) tVar2.f9385a;
                ResultKt.n(objX1);
                androidx.compose.ui.input.pointer.s sVar22 = (androidx.compose.ui.input.pointer.s) objX1;
                List<androidx.compose.ui.input.pointer.f0> listE42 = sVar22.e();
                size2 = listE42.size();
                i14 = 0;
                while (true) {
                    if (i14 < size2) {
                    }
                    i14++;
                }
                List<androidx.compose.ui.input.pointer.f0> listE62 = sVar22.e();
                size3 = listE62.size();
                while (i15 < size3) {
                }
                f0Var3 = f0Var8;
                function12 = function14;
                function03 = function05;
                function32 = function34;
                u3Var2 = u3Var3;
                cVar2 = cVar4;
                function22 = function23;
                f0Var2 = f0Var7;
                longRef = longRef5;
                if (f0Var2 == null) {
                }
                if (f0Var2 != null) {
                }
                return Unit.f107790a;
            case 5:
                j10 = o0.d.f114479d;
                j11 = 9223372034707292159L;
                f10 = tVar2.f9398n;
                o5 o5Var10 = (o5) tVar2.f9395k;
                Ref.LongRef longRef11 = (Ref.LongRef) tVar2.f9394j;
                androidx.compose.ui.input.pointer.c cVar14 = (androidx.compose.ui.input.pointer.c) tVar2.f9393i;
                longRef6 = (Ref.LongRef) tVar2.f9392h;
                androidx.compose.ui.input.pointer.f0 f0Var25 = (androidx.compose.ui.input.pointer.f0) tVar2.f9391g;
                Function1<? super androidx.compose.ui.input.pointer.f0, Unit> function18 = (Function1) tVar2.f9390f;
                function06 = (Function0) tVar2.f9389e;
                Function2<? super androidx.compose.ui.input.pointer.f0, ? super o0.g, Unit> function26 = (Function2) tVar2.f9388d;
                Function3<? super androidx.compose.ui.input.pointer.f0, ? super androidx.compose.ui.input.pointer.f0, ? super o0.g, Unit> function36 = (Function3) tVar2.f9387c;
                u3Var4 = (u3) tVar2.f9386b;
                androidx.compose.ui.input.pointer.c cVar15 = (androidx.compose.ui.input.pointer.c) tVar2.f9385a;
                ResultKt.n(objX1);
                o5Var3 = o5Var10;
                longRef7 = longRef11;
                f0Var8 = f0Var25;
                function23 = function26;
                cVar4 = cVar14;
                function14 = function18;
                function34 = function36;
                cVar5 = cVar15;
                androidx.compose.ui.input.pointer.s sVar32 = (androidx.compose.ui.input.pointer.s) objX1;
                listE = sVar32.e();
                size = listE.size();
                float f132 = f10;
                i12 = 0;
                while (true) {
                    if (i12 >= size) {
                    }
                    i12++;
                    o5Var3 = o5Var4;
                    listE = list;
                    size = i13;
                    coroutineSingletons4 = coroutineSingletons2;
                }
                f0Var10 = f0Var9;
                if (f0Var10 != null) {
                    if (androidx.compose.ui.input.pointer.t.e(f0Var10)) {
                    }
                    tVar2.f9385a = cVar5;
                    tVar2.f9386b = u3Var3;
                    tVar2.f9387c = function34;
                    tVar2.f9388d = function23;
                    tVar2.f9389e = function05;
                    tVar2.f9390f = function14;
                    tVar2.f9391g = f0Var8;
                    tVar2.f9392h = longRef5;
                    tVar2.f9393i = cVar4;
                    tVar2.f9394j = longRef7;
                    tVar2.f9395k = o5Var3;
                    tVar2.f9396l = null;
                    tVar2.f9398n = fR02;
                    tVar2.f9400p = 5;
                    float f1222 = fR02;
                    objX1 = androidx.compose.ui.input.pointer.c.x1(cVar4, null, tVar2, 1, null);
                    if (objX1 == coroutineSingletons4) {
                    }
                }
                androidx.compose.ui.input.pointer.c cVar112 = cVar5;
                function03 = function06;
                cVar2 = cVar112;
                f0Var3 = f0Var8;
                longRef = longRef6;
                function22 = function23;
                function32 = function34;
                u3Var2 = u3Var4;
                coroutineSingletons3 = coroutineSingletons2;
                f0Var2 = null;
                function12 = function14;
                coroutineSingletons4 = coroutineSingletons3;
                if (f0Var2 == null) {
                }
                if (f0Var2 != null) {
                }
                return Unit.f107790a;
            case 6:
                float f14 = tVar2.f9398n;
                f0Var11 = (androidx.compose.ui.input.pointer.f0) tVar2.f9396l;
                o5 o5Var11 = (o5) tVar2.f9395k;
                Ref.LongRef longRef12 = (Ref.LongRef) tVar2.f9394j;
                androidx.compose.ui.input.pointer.c cVar16 = (androidx.compose.ui.input.pointer.c) tVar2.f9393i;
                j10 = o0.d.f114479d;
                Ref.LongRef longRef13 = (Ref.LongRef) tVar2.f9392h;
                f0Var12 = (androidx.compose.ui.input.pointer.f0) tVar2.f9391g;
                j11 = 9223372034707292159L;
                Function1<? super androidx.compose.ui.input.pointer.f0, Unit> function19 = (Function1) tVar2.f9390f;
                Function0<Unit> function010 = (Function0) tVar2.f9389e;
                Function2<? super androidx.compose.ui.input.pointer.f0, ? super o0.g, Unit> function27 = (Function2) tVar2.f9388d;
                function34 = (Function3) tVar2.f9387c;
                u3Var3 = (u3) tVar2.f9386b;
                androidx.compose.ui.input.pointer.c cVar17 = (androidx.compose.ui.input.pointer.c) tVar2.f9385a;
                ResultKt.n(objX1);
                fR02 = f14;
                longRef5 = longRef13;
                cVar4 = cVar16;
                longRef7 = longRef12;
                function05 = function010;
                coroutineSingletons3 = coroutineSingletons4;
                cVar6 = cVar17;
                function23 = function27;
                o5Var5 = o5Var11;
                function14 = function19;
                if (f0Var11.J()) {
                }
                break;
            case 7:
                Ref.LongRef longRef14 = (Ref.LongRef) tVar2.f9390f;
                androidx.compose.ui.input.pointer.c cVar18 = (androidx.compose.ui.input.pointer.c) tVar2.f9389e;
                androidx.compose.ui.input.pointer.c cVar19 = (androidx.compose.ui.input.pointer.c) tVar2.f9388d;
                Function1<? super androidx.compose.ui.input.pointer.f0, Unit> function110 = (Function1) tVar2.f9387c;
                Function0<Unit> function011 = (Function0) tVar2.f9386b;
                Function2<? super androidx.compose.ui.input.pointer.f0, ? super o0.g, Unit> function28 = (Function2) tVar2.f9385a;
                ResultKt.n(objX1);
                androidx.compose.ui.input.pointer.s sVar5 = (androidx.compose.ui.input.pointer.s) objX1;
                List<androidx.compose.ui.input.pointer.f0> listE9 = sVar5.e();
                int size9 = listE9.size();
                int i22 = 0;
                while (true) {
                    if (i22 < size9) {
                        androidx.compose.ui.input.pointer.f0 f0Var26 = listE9.get(i22);
                        cVar7 = cVar18;
                        if (androidx.compose.ui.input.pointer.e0.d(f0Var26.u(), longRef14.f108335a)) {
                            f0Var14 = f0Var26;
                        } else {
                            i22++;
                            cVar18 = cVar7;
                        }
                    } else {
                        cVar7 = cVar18;
                        f0Var14 = null;
                    }
                }
                androidx.compose.ui.input.pointer.f0 f0Var27 = f0Var14;
                if (f0Var27 == null) {
                    if (!androidx.compose.ui.input.pointer.t.e(f0Var27)) {
                        break;
                    } else {
                        List<androidx.compose.ui.input.pointer.f0> listE10 = sVar5.e();
                        int size10 = listE10.size();
                        int i23 = 0;
                        while (true) {
                            if (i23 < size10) {
                                f0Var15 = listE10.get(i23);
                                if (!f0Var15.z()) {
                                    i23++;
                                }
                            } else {
                                f0Var15 = null;
                            }
                        }
                        androidx.compose.ui.input.pointer.f0 f0Var28 = f0Var15;
                        if (f0Var28 != null) {
                            longRef14.f108335a = f0Var28.u();
                            cVar18 = cVar7;
                            tVar2.f9385a = function28;
                            tVar2.f9386b = function011;
                            tVar2.f9387c = function110;
                            tVar2.f9388d = cVar19;
                            tVar2.f9389e = cVar18;
                            tVar2.f9390f = longRef14;
                            tVar2.f9391g = null;
                            tVar2.f9392h = null;
                            tVar2.f9393i = null;
                            tVar2.f9394j = null;
                            tVar2.f9395k = null;
                            tVar2.f9396l = null;
                            tVar2.f9400p = 7;
                            objX1 = androidx.compose.ui.input.pointer.c.x1(cVar18, null, tVar2, 1, null);
                            if (objX1 == coroutineSingletons4) {
                                return coroutineSingletons4;
                            }
                            androidx.compose.ui.input.pointer.s sVar52 = (androidx.compose.ui.input.pointer.s) objX1;
                            List<androidx.compose.ui.input.pointer.f0> listE92 = sVar52.e();
                            int size92 = listE92.size();
                            int i222 = 0;
                            while (true) {
                                if (i222 < size92) {
                                }
                                i222++;
                                cVar18 = cVar7;
                            }
                            androidx.compose.ui.input.pointer.f0 f0Var272 = f0Var14;
                            if (f0Var272 == null) {
                                f0Var272 = null;
                            }
                        }
                    }
                }
                if (f0Var272 == null || f0Var272.J()) {
                    function12 = function110;
                    function03 = function011;
                    f0Var272 = null;
                    if (f0Var272 == null) {
                    }
                    return Unit.f107790a;
                }
                if (!androidx.compose.ui.input.pointer.t.e(f0Var272)) {
                    function12 = function110;
                    function03 = function011;
                    if (f0Var272 == null) {
                        function03.invoke();
                    } else {
                        function12.invoke(f0Var272);
                    }
                    return Unit.f107790a;
                }
                function28.invoke(f0Var272, o0.g.d(androidx.compose.ui.input.pointer.t.k(f0Var272)));
                f0Var272.a();
                jU = f0Var272.u();
                function12 = function110;
                function03 = function011;
                function22 = function28;
                cVar2 = cVar19;
                Ref.LongRef longRef15 = new Ref.LongRef();
                longRef15.f108335a = jU;
                longRef14 = longRef15;
                cVar18 = cVar2;
                cVar19 = cVar18;
                function28 = function22;
                function011 = function03;
                function110 = function12;
                tVar2.f9385a = function28;
                tVar2.f9386b = function011;
                tVar2.f9387c = function110;
                tVar2.f9388d = cVar19;
                tVar2.f9389e = cVar18;
                tVar2.f9390f = longRef14;
                tVar2.f9391g = null;
                tVar2.f9392h = null;
                tVar2.f9393i = null;
                tVar2.f9394j = null;
                tVar2.f9395k = null;
                tVar2.f9396l = null;
                tVar2.f9400p = 7;
                objX1 = androidx.compose.ui.input.pointer.c.x1(cVar18, null, tVar2, 1, null);
                if (objX1 == coroutineSingletons4) {
                }
                androidx.compose.ui.input.pointer.s sVar522 = (androidx.compose.ui.input.pointer.s) objX1;
                List<androidx.compose.ui.input.pointer.f0> listE922 = sVar522.e();
                int size922 = listE922.size();
                int i2222 = 0;
                while (true) {
                    if (i2222 < size922) {
                    }
                    i2222++;
                    cVar18 = cVar7;
                }
                androidx.compose.ui.input.pointer.f0 f0Var2722 = f0Var14;
                if (f0Var2722 == null) {
                }
                if (f0Var2722 == null) {
                    if (!androidx.compose.ui.input.pointer.t.e(f0Var2722)) {
                    }
                }
                function12 = function110;
                function03 = function011;
                f0Var2722 = null;
                if (f0Var2722 == null) {
                }
                return Unit.f107790a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x0116, code lost:
    
        if ((r0 == 0.0f) == false) goto L59;
     */
    /* JADX WARN: Path cross not found for [B:35:0x00c3, B:46:0x00ef], limit reached: 73 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0080 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00b4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0081 -> B:23:0x0087). Please report as a decompilation issue!!! */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object t0(@qd.l androidx.compose.ui.input.pointer.c cVar, long j10, @qd.l Function1<? super androidx.compose.ui.input.pointer.f0, Unit> function1, @qd.l Continuation<? super Boolean> continuation) {
        u uVar;
        long jU;
        u3 u3Var;
        u uVar2;
        androidx.compose.ui.input.pointer.c cVar2;
        Function1<? super androidx.compose.ui.input.pointer.f0, Unit> function12;
        u3 u3Var2;
        androidx.compose.ui.input.pointer.c cVar3;
        Ref.LongRef longRef;
        Object objX1;
        androidx.compose.ui.input.pointer.c cVar4;
        androidx.compose.ui.input.pointer.f0 f0Var;
        float fIntBitsToFloat;
        androidx.compose.ui.input.pointer.f0 f0Var2;
        if (continuation instanceof u) {
            uVar = (u) continuation;
            int i10 = uVar.f9407g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                uVar.f9407g = i10 - Integer.MIN_VALUE;
            } else {
                uVar = new u(continuation);
            }
        }
        Object obj = uVar.f9406f;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = uVar.f9407g;
        int i12 = 1;
        androidx.compose.ui.input.pointer.f0 f0Var3 = null;
        androidx.compose.ui.input.pointer.u uVar3 = null;
        if (i11 == 0) {
            ResultKt.n(obj);
            u3 u3Var3 = u3.Vertical;
            jU = j10;
            if (!q0(cVar.Z8(), jU)) {
                u3Var = u3Var3;
                uVar2 = uVar;
                cVar2 = cVar;
                function12 = function1;
                Ref.LongRef longRef2 = new Ref.LongRef();
                longRef2.f108335a = jU;
                cVar3 = cVar2;
                u3Var2 = u3Var;
                longRef = longRef2;
                uVar2.f9401a = function12;
                uVar2.f9402b = cVar2;
                uVar2.f9403c = u3Var2;
                uVar2.f9404d = cVar3;
                uVar2.f9405e = longRef;
                uVar2.f9407g = i12;
                objX1 = androidx.compose.ui.input.pointer.c.x1(cVar3, uVar3, uVar2, i12, uVar3);
                if (objX1 == coroutineSingletons) {
                }
            }
            return Boolean.valueOf(f0Var3 == null);
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        longRef = (Ref.LongRef) uVar.f9405e;
        cVar3 = (androidx.compose.ui.input.pointer.c) uVar.f9404d;
        u3Var2 = (u3) uVar.f9403c;
        androidx.compose.ui.input.pointer.c cVar5 = (androidx.compose.ui.input.pointer.c) uVar.f9402b;
        Function1<? super androidx.compose.ui.input.pointer.f0, Unit> function13 = (Function1) uVar.f9401a;
        ResultKt.n(obj);
        u uVar4 = uVar;
        function12 = function13;
        androidx.compose.ui.input.pointer.s sVar = (androidx.compose.ui.input.pointer.s) obj;
        List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
        int size = listE.size();
        int i13 = 0;
        while (true) {
            if (i13 < size) {
                cVar4 = cVar3;
                f0Var = null;
                break;
            }
            f0Var = listE.get(i13);
            cVar4 = cVar3;
            if (androidx.compose.ui.input.pointer.e0.d(f0Var.u(), longRef.f108335a)) {
                break;
            }
            i13++;
            cVar3 = cVar4;
        }
        androidx.compose.ui.input.pointer.f0 f0Var4 = f0Var;
        if (f0Var4 == null) {
            if (androidx.compose.ui.input.pointer.t.e(f0Var4)) {
                List<androidx.compose.ui.input.pointer.f0> listE2 = sVar.e();
                int size2 = listE2.size();
                int i14 = 0;
                while (true) {
                    if (i14 >= size2) {
                        f0Var2 = null;
                        break;
                    }
                    f0Var2 = listE2.get(i14);
                    if (f0Var2.z()) {
                        break;
                    }
                    i14++;
                }
                androidx.compose.ui.input.pointer.f0 f0Var5 = f0Var2;
                if (f0Var5 != null) {
                    longRef.f108335a = f0Var5.u();
                    cVar3 = cVar4;
                    cVar2 = cVar5;
                    uVar2 = uVar4;
                    i12 = 1;
                    uVar3 = null;
                    uVar2.f9401a = function12;
                    uVar2.f9402b = cVar2;
                    uVar2.f9403c = u3Var2;
                    uVar2.f9404d = cVar3;
                    uVar2.f9405e = longRef;
                    uVar2.f9407g = i12;
                    objX1 = androidx.compose.ui.input.pointer.c.x1(cVar3, uVar3, uVar2, i12, uVar3);
                    if (objX1 == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    u uVar5 = uVar2;
                    cVar5 = cVar2;
                    obj = objX1;
                    uVar4 = uVar5;
                    androidx.compose.ui.input.pointer.s sVar2 = (androidx.compose.ui.input.pointer.s) obj;
                    List<androidx.compose.ui.input.pointer.f0> listE3 = sVar2.e();
                    int size3 = listE3.size();
                    int i132 = 0;
                    while (true) {
                        if (i132 < size3) {
                        }
                        i132++;
                        cVar3 = cVar4;
                    }
                    androidx.compose.ui.input.pointer.f0 f0Var42 = f0Var;
                    if (f0Var42 == null) {
                        f0Var42 = null;
                    }
                }
            } else {
                long jM = androidx.compose.ui.input.pointer.t.m(f0Var42);
                if (u3Var2 != null) {
                    fIntBitsToFloat = Float.intBitsToFloat((int) (u3Var2 == u3.Vertical ? jM & 4294967295L : jM >> 32));
                } else {
                    fIntBitsToFloat = o0.g.m(jM);
                }
            }
        }
        if (f0Var42 == null || f0Var42.J()) {
            f0Var3 = null;
        } else if (androidx.compose.ui.input.pointer.t.e(f0Var42)) {
            f0Var3 = f0Var42;
        } else {
            function12.invoke(f0Var42);
            u3Var = u3Var2;
            jU = f0Var42.u();
            cVar2 = cVar5;
            uVar2 = uVar4;
            i12 = 1;
            uVar3 = null;
            Ref.LongRef longRef22 = new Ref.LongRef();
            longRef22.f108335a = jU;
            cVar3 = cVar2;
            u3Var2 = u3Var;
            longRef = longRef22;
            uVar2.f9401a = function12;
            uVar2.f9402b = cVar2;
            uVar2.f9403c = u3Var2;
            uVar2.f9404d = cVar3;
            uVar2.f9405e = longRef;
            uVar2.f9407g = i12;
            objX1 = androidx.compose.ui.input.pointer.c.x1(cVar3, uVar3, uVar2, i12, uVar3);
            if (objX1 == coroutineSingletons) {
            }
        }
        return Boolean.valueOf(f0Var3 == null);
    }

    /* JADX WARN: Path cross not found for [B:32:0x00cf, B:34:0x00d5], limit reached: 70 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0094 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0118 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0095 -> B:23:0x009b). Please report as a decompilation issue!!! */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object u(@qd.l androidx.compose.ui.input.pointer.c cVar, @qd.l androidx.compose.ui.input.pointer.f0 f0Var, @qd.l androidx.compose.ui.input.pointer.u uVar, @qd.l Continuation<? super Boolean> continuation) {
        a aVar;
        Ref.LongRef longRef;
        o5 o5Var;
        int i10;
        androidx.compose.ui.input.pointer.c cVar2;
        float f10;
        a aVar2;
        androidx.compose.ui.input.pointer.u uVar2;
        Object objW8;
        float f11;
        androidx.compose.ui.input.pointer.f0 f0Var2;
        float f12;
        int size;
        int i11;
        androidx.compose.ui.input.pointer.f0 f0Var3;
        androidx.compose.ui.input.pointer.f0 f0Var4;
        int size2;
        int i12;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i13 = aVar.f9265h;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                aVar.f9265h = i13 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object obj = aVar.f9264g;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i14 = aVar.f9265h;
        int i15 = 1;
        if (i14 != 0) {
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            float f13 = aVar.f9263f;
            int i16 = aVar.f9262e;
            o5 o5Var2 = (o5) aVar.f9261d;
            Ref.LongRef longRef2 = (Ref.LongRef) aVar.f9260c;
            androidx.compose.ui.input.pointer.u uVar3 = (androidx.compose.ui.input.pointer.u) aVar.f9259b;
            androidx.compose.ui.input.pointer.c cVar3 = (androidx.compose.ui.input.pointer.c) aVar.f9258a;
            ResultKt.n(obj);
            float f14 = f13;
            o5 o5Var3 = o5Var2;
            aVar2 = aVar;
            uVar2 = uVar3;
            longRef = longRef2;
            androidx.compose.ui.input.pointer.s sVar = (androidx.compose.ui.input.pointer.s) obj;
            List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
            int size3 = listE.size();
            int i17 = 0;
            while (true) {
                if (i17 < size3) {
                    f11 = f14;
                    f0Var2 = null;
                    break;
                }
                f0Var2 = listE.get(i17);
                f11 = f14;
                if (androidx.compose.ui.input.pointer.e0.d(f0Var2.u(), longRef.f108335a)) {
                    break;
                }
                i17++;
                f14 = f11;
            }
            androidx.compose.ui.input.pointer.f0 f0Var5 = f0Var2;
            if (f0Var5 == null && !androidx.compose.ui.input.pointer.t.e(f0Var5)) {
                f12 = f11;
                if ((o5.e(o5Var3, androidx.compose.ui.input.pointer.t.m(f0Var5), f12, false, 4, null) & 9223372034707292159L) != o0.d.f114479d) {
                    i10 = 1;
                }
                List<androidx.compose.ui.input.pointer.f0> listE2 = sVar.e();
                size2 = listE2.size();
                for (i12 = 0; i12 < size2; i12++) {
                    if (listE2.get(i12).z()) {
                        cVar2 = cVar3;
                        o5Var = o5Var3;
                        f10 = f12;
                        i15 = 1;
                        aVar2.f9258a = cVar2;
                        aVar2.f9259b = uVar2;
                        aVar2.f9260c = longRef;
                        aVar2.f9261d = o5Var;
                        aVar2.f9262e = i10;
                        aVar2.f9263f = f10;
                        aVar2.f9265h = i15;
                        objW8 = cVar2.W8(uVar2, aVar2);
                        if (objW8 != coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        cVar3 = cVar2;
                        obj = objW8;
                        f14 = f10;
                        i16 = i10;
                        o5Var3 = o5Var;
                        androidx.compose.ui.input.pointer.s sVar2 = (androidx.compose.ui.input.pointer.s) obj;
                        List<androidx.compose.ui.input.pointer.f0> listE3 = sVar2.e();
                        int size32 = listE3.size();
                        int i172 = 0;
                        while (true) {
                            if (i172 < size32) {
                            }
                            i172++;
                            f14 = f11;
                        }
                        androidx.compose.ui.input.pointer.f0 f0Var52 = f0Var2;
                        if (f0Var52 == null) {
                        }
                        f12 = f11;
                        List<androidx.compose.ui.input.pointer.f0> listE4 = sVar2.e();
                        size = listE4.size();
                        i11 = 0;
                        while (true) {
                            if (i11 < size) {
                            }
                            i11++;
                        }
                        f0Var4 = f0Var3;
                        if (f0Var4 != null) {
                        }
                    }
                }
                return Boolean.valueOf(i10 == 0);
            }
            f12 = f11;
            List<androidx.compose.ui.input.pointer.f0> listE42 = sVar2.e();
            size = listE42.size();
            i11 = 0;
            while (true) {
                if (i11 < size) {
                    f0Var3 = null;
                    break;
                }
                androidx.compose.ui.input.pointer.f0 f0Var6 = listE42.get(i11);
                if (f0Var6.z()) {
                    f0Var3 = f0Var6;
                    break;
                }
                i11++;
            }
            f0Var4 = f0Var3;
            if (f0Var4 != null) {
                return Boolean.valueOf(i16 != 0);
            }
            longRef.f108335a = f0Var4.u();
            i10 = i16;
            List<androidx.compose.ui.input.pointer.f0> listE22 = sVar2.e();
            size2 = listE22.size();
            while (i12 < size2) {
            }
            return Boolean.valueOf(i10 == 0);
        }
        ResultKt.n(obj);
        if (z2.a(cVar)) {
            return Boolean.FALSE;
        }
        Ref.LongRef longRef3 = new Ref.LongRef();
        longRef3.f108335a = f0Var.u();
        float fR0 = r0(cVar.c(), f0Var.G());
        longRef = longRef3;
        o5Var = new o5(null, 0L, 3, null);
        i10 = 0;
        cVar2 = cVar;
        f10 = fR0;
        aVar2 = aVar;
        uVar2 = uVar;
        aVar2.f9258a = cVar2;
        aVar2.f9259b = uVar2;
        aVar2.f9260c = longRef;
        aVar2.f9261d = o5Var;
        aVar2.f9262e = i10;
        aVar2.f9263f = f10;
        aVar2.f9265h = i15;
        objW8 = cVar2.W8(uVar2, aVar2);
        if (objW8 != coroutineSingletons) {
        }
    }

    public static /* synthetic */ Object v(androidx.compose.ui.input.pointer.c cVar, androidx.compose.ui.input.pointer.f0 f0Var, androidx.compose.ui.input.pointer.u uVar, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            uVar = androidx.compose.ui.input.pointer.u.Main;
        }
        return u(cVar, f0Var, uVar, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ce, code lost:
    
        if (androidx.compose.ui.input.pointer.t.q(r11) != false) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0064 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0092 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0065 -> B:22:0x006a). Please report as a decompilation issue!!! */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object w(@qd.l androidx.compose.ui.input.pointer.c cVar, long j10, @qd.l Continuation<? super androidx.compose.ui.input.pointer.f0> continuation) {
        b bVar;
        Ref.LongRef longRef;
        androidx.compose.ui.input.pointer.c cVar2;
        Object objX1;
        androidx.compose.ui.input.pointer.f0 f0Var;
        androidx.compose.ui.input.pointer.f0 f0Var2;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f9269d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f9269d = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        }
        Object obj = bVar.f9268c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar.f9269d;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ref.LongRef longRef2 = (Ref.LongRef) bVar.f9267b;
            androidx.compose.ui.input.pointer.c cVar3 = (androidx.compose.ui.input.pointer.c) bVar.f9266a;
            ResultKt.n(obj);
            Ref.LongRef longRef3 = longRef2;
            cVar2 = cVar3;
            androidx.compose.ui.input.pointer.s sVar = (androidx.compose.ui.input.pointer.s) obj;
            List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
            int size = listE.size();
            int i12 = 0;
            int i13 = 0;
            while (true) {
                if (i13 < size) {
                    f0Var = null;
                    break;
                }
                f0Var = listE.get(i13);
                if (androidx.compose.ui.input.pointer.e0.d(f0Var.u(), longRef3.f108335a)) {
                    break;
                }
                i13++;
            }
            androidx.compose.ui.input.pointer.f0 f0Var3 = f0Var;
            if (f0Var3 == null) {
                if (androidx.compose.ui.input.pointer.t.e(f0Var3)) {
                    List<androidx.compose.ui.input.pointer.f0> listE2 = sVar.e();
                    int size2 = listE2.size();
                    while (true) {
                        if (i12 >= size2) {
                            f0Var2 = null;
                            break;
                        }
                        f0Var2 = listE2.get(i12);
                        if (f0Var2.z()) {
                            break;
                        }
                        i12++;
                    }
                    androidx.compose.ui.input.pointer.f0 f0Var4 = f0Var2;
                    if (f0Var4 != null) {
                        longRef3.f108335a = f0Var4.u();
                        longRef = longRef3;
                    }
                }
                bVar.f9266a = cVar2;
                bVar.f9267b = longRef;
                bVar.f9269d = 1;
                objX1 = androidx.compose.ui.input.pointer.c.x1(cVar2, null, bVar, 1, null);
                if (objX1 != coroutineSingletons) {
                    return coroutineSingletons;
                }
                Ref.LongRef longRef4 = longRef;
                obj = objX1;
                longRef3 = longRef4;
                androidx.compose.ui.input.pointer.s sVar2 = (androidx.compose.ui.input.pointer.s) obj;
                List<androidx.compose.ui.input.pointer.f0> listE3 = sVar2.e();
                int size3 = listE3.size();
                int i122 = 0;
                int i132 = 0;
                while (true) {
                    if (i132 < size3) {
                    }
                    i132++;
                }
                androidx.compose.ui.input.pointer.f0 f0Var32 = f0Var;
                if (f0Var32 == null) {
                    f0Var32 = null;
                }
            }
            if (f0Var32 == null || f0Var32.J()) {
                return null;
            }
            return f0Var32;
        }
        ResultKt.n(obj);
        if (q0(cVar.Z8(), j10)) {
            return null;
        }
        longRef = new Ref.LongRef();
        longRef.f108335a = j10;
        cVar2 = cVar;
        bVar.f9266a = cVar2;
        bVar.f9267b = longRef;
        bVar.f9269d = 1;
        objX1 = androidx.compose.ui.input.pointer.c.x1(cVar2, null, bVar, 1, null);
        if (objX1 != coroutineSingletons) {
        }
    }

    private static final Object x(androidx.compose.ui.input.pointer.c cVar, long j10, Function1<? super androidx.compose.ui.input.pointer.f0, Boolean> function1, Continuation<? super androidx.compose.ui.input.pointer.f0> continuation) {
        androidx.compose.ui.input.pointer.f0 f0Var;
        androidx.compose.ui.input.pointer.f0 f0Var2;
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.f108335a = j10;
        while (true) {
            androidx.compose.ui.input.pointer.f0 f0Var3 = null;
            androidx.compose.ui.input.pointer.s sVar = (androidx.compose.ui.input.pointer.s) androidx.compose.ui.input.pointer.c.x1(cVar, null, continuation, 1, null);
            List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
            int size = listE.size();
            int i10 = 0;
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    f0Var = null;
                    break;
                }
                f0Var = listE.get(i11);
                if (Boolean.valueOf(androidx.compose.ui.input.pointer.e0.d(f0Var.u(), longRef.f108335a)).booleanValue()) {
                    break;
                }
                i11++;
            }
            f0Var2 = f0Var;
            if (f0Var2 == null) {
                return null;
            }
            if (androidx.compose.ui.input.pointer.t.e(f0Var2)) {
                List<androidx.compose.ui.input.pointer.f0> listE2 = sVar.e();
                int size2 = listE2.size();
                while (true) {
                    if (i10 >= size2) {
                        break;
                    }
                    androidx.compose.ui.input.pointer.f0 f0Var4 = listE2.get(i10);
                    if (Boolean.valueOf(f0Var4.z()).booleanValue()) {
                        f0Var3 = f0Var4;
                        break;
                    }
                    i10++;
                }
                androidx.compose.ui.input.pointer.f0 f0Var5 = f0Var3;
                if (f0Var5 == null) {
                    break;
                }
                longRef.f108335a = f0Var5.u();
            } else if (function1.invoke(f0Var2).booleanValue()) {
                break;
            }
        }
        return f0Var2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00dc, code lost:
    
        if ((java.lang.Float.intBitsToFloat((int) (androidx.compose.ui.input.pointer.t.m(r11) >> 32)) == 0.0f ? 1 : 0) == 0) goto L49;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0064 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0092 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0065 -> B:22:0x006a). Please report as a decompilation issue!!! */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object y(@qd.l androidx.compose.ui.input.pointer.c cVar, long j10, @qd.l Continuation<? super androidx.compose.ui.input.pointer.f0> continuation) {
        c cVar2;
        Ref.LongRef longRef;
        androidx.compose.ui.input.pointer.c cVar3;
        Object objX1;
        androidx.compose.ui.input.pointer.f0 f0Var;
        androidx.compose.ui.input.pointer.f0 f0Var2;
        if (continuation instanceof c) {
            cVar2 = (c) continuation;
            int i10 = cVar2.f9273d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar2.f9273d = i10 - Integer.MIN_VALUE;
            } else {
                cVar2 = new c(continuation);
            }
        }
        Object obj = cVar2.f9272c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = cVar2.f9273d;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ref.LongRef longRef2 = (Ref.LongRef) cVar2.f9271b;
            androidx.compose.ui.input.pointer.c cVar4 = (androidx.compose.ui.input.pointer.c) cVar2.f9270a;
            ResultKt.n(obj);
            Ref.LongRef longRef3 = longRef2;
            cVar3 = cVar4;
            androidx.compose.ui.input.pointer.s sVar = (androidx.compose.ui.input.pointer.s) obj;
            List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
            int size = listE.size();
            int i12 = 0;
            while (true) {
                if (i12 < size) {
                    f0Var = null;
                    break;
                }
                f0Var = listE.get(i12);
                if (androidx.compose.ui.input.pointer.e0.d(f0Var.u(), longRef3.f108335a)) {
                    break;
                }
                i12++;
            }
            androidx.compose.ui.input.pointer.f0 f0Var3 = f0Var;
            if (f0Var3 == null) {
                if (androidx.compose.ui.input.pointer.t.e(f0Var3)) {
                    List<androidx.compose.ui.input.pointer.f0> listE2 = sVar.e();
                    int size2 = listE2.size();
                    while (true) {
                        if (i >= size2) {
                            f0Var2 = null;
                            break;
                        }
                        f0Var2 = listE2.get(i);
                        if (f0Var2.z()) {
                            break;
                        }
                        i++;
                    }
                    androidx.compose.ui.input.pointer.f0 f0Var4 = f0Var2;
                    if (f0Var4 != null) {
                        longRef3.f108335a = f0Var4.u();
                        longRef = longRef3;
                    }
                }
                cVar2.f9270a = cVar3;
                cVar2.f9271b = longRef;
                cVar2.f9273d = 1;
                objX1 = androidx.compose.ui.input.pointer.c.x1(cVar3, null, cVar2, 1, null);
                if (objX1 != coroutineSingletons) {
                    return coroutineSingletons;
                }
                Ref.LongRef longRef4 = longRef;
                obj = objX1;
                longRef3 = longRef4;
                androidx.compose.ui.input.pointer.s sVar2 = (androidx.compose.ui.input.pointer.s) obj;
                List<androidx.compose.ui.input.pointer.f0> listE3 = sVar2.e();
                int size3 = listE3.size();
                int i122 = 0;
                while (true) {
                    if (i122 < size3) {
                    }
                    i122++;
                }
                androidx.compose.ui.input.pointer.f0 f0Var32 = f0Var;
                if (f0Var32 == null) {
                    f0Var32 = null;
                }
            }
            if (f0Var32 == null || f0Var32.J()) {
                return null;
            }
            return f0Var32;
        }
        ResultKt.n(obj);
        if (q0(cVar.Z8(), j10)) {
            return null;
        }
        longRef = new Ref.LongRef();
        longRef.f108335a = j10;
        cVar3 = cVar;
        cVar2.f9270a = cVar3;
        cVar2.f9271b = longRef;
        cVar2.f9273d = 1;
        objX1 = androidx.compose.ui.input.pointer.c.x1(cVar3, null, cVar2, 1, null);
        if (objX1 != coroutineSingletons) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ed A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x018b -> B:61:0x018f). Please report as a decompilation issue!!! */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object z(@qd.l androidx.compose.ui.input.pointer.c cVar, long j10, int i10, @qd.l Function2<? super androidx.compose.ui.input.pointer.f0, ? super Float, Unit> function2, @qd.l Continuation<? super androidx.compose.ui.input.pointer.f0> continuation) {
        d dVar;
        float fR0;
        Ref.LongRef longRef;
        Function2<? super androidx.compose.ui.input.pointer.f0, ? super Float, Unit> function22;
        o5 o5Var;
        androidx.compose.ui.input.pointer.c cVar2;
        float f10;
        o5 o5Var2;
        int size;
        int i11;
        androidx.compose.ui.input.pointer.f0 f0Var;
        androidx.compose.ui.input.pointer.f0 f0Var2;
        androidx.compose.ui.input.pointer.f0 f0Var3;
        int i12;
        Object objX1;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i13 = dVar.f9281h;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                dVar.f9281h = i13 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        }
        Object obj = dVar.f9280g;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i14 = dVar.f9281h;
        int i15 = 1;
        androidx.compose.ui.input.pointer.u uVar = null;
        Object[] objArr = 0;
        if (i14 == 0) {
            ResultKt.n(obj);
            u3 u3Var = u3.Horizontal;
            o0.g.f114490b.getClass();
            long j11 = o0.g.f114491c;
            if (q0(cVar.Z8(), j10)) {
                return null;
            }
            fR0 = r0(cVar.c(), i10);
            longRef = new Ref.LongRef();
            longRef.f108335a = j10;
            function22 = function2;
            o5Var = new o5(u3Var, j11, objArr == true ? 1 : 0);
            cVar2 = cVar;
            dVar.f9274a = function22;
            dVar.f9275b = cVar2;
            dVar.f9276c = longRef;
            dVar.f9277d = o5Var;
            dVar.f9278e = uVar;
            dVar.f9279f = fR0;
            dVar.f9281h = i15;
            objX1 = androidx.compose.ui.input.pointer.c.x1(cVar2, uVar, dVar, i15, uVar);
            if (objX1 != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i14 == 1) {
            float f11 = dVar.f9279f;
            o5 o5Var3 = (o5) dVar.f9277d;
            Ref.LongRef longRef2 = (Ref.LongRef) dVar.f9276c;
            androidx.compose.ui.input.pointer.c cVar3 = (androidx.compose.ui.input.pointer.c) dVar.f9275b;
            Function2<? super androidx.compose.ui.input.pointer.f0, ? super Float, Unit> function23 = (Function2) dVar.f9274a;
            ResultKt.n(obj);
            f10 = f11;
            o5Var2 = o5Var3;
            longRef = longRef2;
            cVar2 = cVar3;
            function22 = function23;
            androidx.compose.ui.input.pointer.s sVar = (androidx.compose.ui.input.pointer.s) obj;
            List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
            size = listE.size();
            int i16 = 0;
            i11 = 0;
            while (true) {
                if (i11 < size) {
                }
                i11++;
                size = i12;
            }
            f0Var2 = f0Var;
            if (f0Var2 != null) {
                if (androidx.compose.ui.input.pointer.t.e(f0Var2)) {
                }
                dVar.f9274a = function22;
                dVar.f9275b = cVar2;
                dVar.f9276c = longRef;
                dVar.f9277d = o5Var;
                dVar.f9278e = uVar;
                dVar.f9279f = fR0;
                dVar.f9281h = i15;
                objX1 = androidx.compose.ui.input.pointer.c.x1(cVar2, uVar, dVar, i15, uVar);
                if (objX1 != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            return null;
        }
        if (i14 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        float f12 = dVar.f9279f;
        androidx.compose.ui.input.pointer.f0 f0Var4 = (androidx.compose.ui.input.pointer.f0) dVar.f9278e;
        o5 o5Var4 = (o5) dVar.f9277d;
        Ref.LongRef longRef3 = (Ref.LongRef) dVar.f9276c;
        androidx.compose.ui.input.pointer.c cVar4 = (androidx.compose.ui.input.pointer.c) dVar.f9275b;
        Function2<? super androidx.compose.ui.input.pointer.f0, ? super Float, Unit> function24 = (Function2) dVar.f9274a;
        ResultKt.n(obj);
        o5Var2 = o5Var4;
        int i17 = 1;
        fR0 = f12;
        cVar2 = cVar4;
        if (!f0Var4.J()) {
            i15 = i17;
            function22 = function24;
            o5Var = o5Var2;
            uVar = null;
            longRef = longRef3;
            dVar.f9274a = function22;
            dVar.f9275b = cVar2;
            dVar.f9276c = longRef;
            dVar.f9277d = o5Var;
            dVar.f9278e = uVar;
            dVar.f9279f = fR0;
            dVar.f9281h = i15;
            objX1 = androidx.compose.ui.input.pointer.c.x1(cVar2, uVar, dVar, i15, uVar);
            if (objX1 != coroutineSingletons) {
                o5Var2 = o5Var;
                f10 = fR0;
                obj = objX1;
                androidx.compose.ui.input.pointer.s sVar2 = (androidx.compose.ui.input.pointer.s) obj;
                List<androidx.compose.ui.input.pointer.f0> listE2 = sVar2.e();
                size = listE2.size();
                int i162 = 0;
                i11 = 0;
                while (true) {
                    if (i11 < size) {
                        f0Var = null;
                        break;
                    }
                    f0Var = listE2.get(i11);
                    i12 = size;
                    if (androidx.compose.ui.input.pointer.e0.d(f0Var.u(), longRef.f108335a)) {
                        break;
                    }
                    i11++;
                    size = i12;
                }
                f0Var2 = f0Var;
                if (f0Var2 != null && !f0Var2.J()) {
                    if (androidx.compose.ui.input.pointer.t.e(f0Var2)) {
                        long jE = o5.e(o5Var2, androidx.compose.ui.input.pointer.t.m(f0Var2), f10, false, 4, null);
                        if ((9223372034707292159L & jE) != o0.d.f114479d) {
                            function22.invoke(f0Var2, new Float(Float.intBitsToFloat((int) (jE >> 32))));
                            if (f0Var2.J()) {
                                return f0Var2;
                            }
                            o5.i(o5Var2, 0L, 1, null);
                            i15 = 1;
                            o5Var = o5Var2;
                            fR0 = f10;
                            uVar = null;
                        } else {
                            i17 = 1;
                            androidx.compose.ui.input.pointer.u uVar2 = androidx.compose.ui.input.pointer.u.Final;
                            dVar.f9274a = function22;
                            dVar.f9275b = cVar2;
                            dVar.f9276c = longRef;
                            dVar.f9277d = o5Var2;
                            dVar.f9278e = f0Var2;
                            dVar.f9279f = f10;
                            dVar.f9281h = 2;
                            if (cVar2.W8(uVar2, dVar) != coroutineSingletons) {
                                longRef3 = longRef;
                                function24 = function22;
                                f0Var4 = f0Var2;
                                fR0 = f10;
                                if (!f0Var4.J()) {
                                }
                            }
                        }
                    } else {
                        List<androidx.compose.ui.input.pointer.f0> listE3 = sVar2.e();
                        int size2 = listE3.size();
                        while (true) {
                            if (i162 >= size2) {
                                f0Var3 = null;
                                break;
                            }
                            f0Var3 = listE3.get(i162);
                            if (f0Var3.z()) {
                                break;
                            }
                            i162++;
                        }
                        androidx.compose.ui.input.pointer.f0 f0Var5 = f0Var3;
                        if (f0Var5 != null) {
                            longRef.f108335a = f0Var5.u();
                            i15 = 1;
                            o5Var = o5Var2;
                            fR0 = f10;
                            uVar = null;
                        }
                    }
                    dVar.f9274a = function22;
                    dVar.f9275b = cVar2;
                    dVar.f9276c = longRef;
                    dVar.f9277d = o5Var;
                    dVar.f9278e = uVar;
                    dVar.f9279f = fR0;
                    dVar.f9281h = i15;
                    objX1 = androidx.compose.ui.input.pointer.c.x1(cVar2, uVar, dVar, i15, uVar);
                    if (objX1 != coroutineSingletons) {
                    }
                }
            }
            return coroutineSingletons;
        }
        return null;
    }
}