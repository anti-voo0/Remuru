package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.k;
import androidx.compose.runtime.t8;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AnchoredDraggable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\u001ac\u0010\u000f\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010\u001ao\u0010\u0012\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a[\u0010\u0014\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0014\u0010\u0015\u001ag\u0010\u0016\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001aX\u0010!\u001a\u00020\u001f\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u001826\u0010 \u001a2\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u001f0\u0019H\u0086\b¢\u0006\u0004\b!\u0010\"\u001a<\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018\"\b\b\u0000\u0010\u0000*\u00020#2\u001d\u0010'\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000%\u0012\u0004\u0012\u00020\u001f0$¢\u0006\u0002\b&¢\u0006\u0004\b(\u0010)\u001a\u0095\u0001\u00105\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010*\u001a\u00028\u00002!\u0010,\u001a\u001d\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(+\u0012\u0004\u0012\u00020\u001d0$2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u001d0-2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u001d0/2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u001d012#\b\u0002\u00104\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(3\u0012\u0004\u0012\u00020\u00040$H\u0007¢\u0006\u0004\b5\u00106\u001a£\u0001\u00108\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010*\u001a\u00028\u00002\f\u00107\u001a\b\u0012\u0004\u0012\u00028\u00000\u00182!\u0010,\u001a\u001d\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(+\u0012\u0004\u0012\u00020\u001d0$2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u001d0-2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u001d0/2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u001d012#\b\u0002\u00104\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(3\u0012\u0004\u0012\u00020\u00040$H\u0007¢\u0006\u0004\b8\u00109\u001a(\u0010;\u001a\u00020\u001f\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010:\u001a\u00028\u0000H\u0086@¢\u0006\u0004\b;\u0010<\u001aT\u0010A\u001a\u00020\u001f\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010=\u001a\u00020\u001d2\u0006\u0010?\u001a\u00020>2\f\u00107\u001a\b\u0012\u0004\u0012\u00028\u00000\u00182\u0006\u0010@\u001a\u00028\u00002\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u001d0/H\u0082@¢\u0006\u0004\bA\u0010B\u001a8\u0010D\u001a\u00020\u001f\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010:\u001a\u00028\u00002\u000e\b\u0002\u0010C\u001a\b\u0012\u0004\u0012\u00020\u001d0/H\u0086@¢\u0006\u0004\bD\u0010E\u001aP\u0010F\u001a\u00020\u001d\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010:\u001a\u00028\u00002\u0006\u0010=\u001a\u00020\u001d2\u000e\b\u0002\u00100\u001a\b\u0012\u0004\u0012\u00020\u001d0/2\u000e\b\u0002\u00102\u001a\b\u0012\u0004\u0012\u00020\u001d01H\u0086@¢\u0006\u0004\bF\u0010G\u001a`\u0010I\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00182\u0006\u0010H\u001a\u00020\u001d2\u0006\u0010=\u001a\u00020\u001d2!\u0010,\u001a\u001d\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(+\u0012\u0004\u0012\u00020\u001d0$2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u001d0-H\u0002¢\u0006\u0004\bI\u0010J\u001a\u001b\u0010L\u001a\u00020\u001d*\u00020\u001d2\u0006\u0010K\u001a\u00020\u001dH\u0002¢\u0006\u0004\bL\u0010M\u001aH\u0010\u0000\u001a\u00020\u001f\"\u0004\b\u0000\u0010D2\f\u0010N\u001a\b\u0012\u0004\u0012\u00028\u00000-2\"\u0010 \u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0O\u0012\u0006\u0012\u0004\u0018\u00010#0\u0019H\u0082@¢\u0006\u0004\b\u0000\u0010P\u001a\u001b\u0010R\u001a\b\u0012\u0004\u0012\u00028\u00000Q\"\u0004\b\u0000\u0010\u0000H\u0002¢\u0006\u0004\bR\u0010S\u001a\\\u0010W\u001a\u00020V\"\u0004\b\u0000\u0010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010U\u001a\u00020T2!\u0010,\u001a\u001d\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(+\u0012\u0004\u0012\u00020\u001d0$2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u001d0/H\u0000¢\u0006\u0004\bW\u0010X\u001aT\u0010Z\u001a\u00020Y\"\u0004\b\u0000\u0010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022!\u0010,\u001a\u001d\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(+\u0012\u0004\u0012\u00020\u001d0$2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u001d0-H\u0002¢\u0006\u0004\bZ\u0010[\u001a\u001e\u0010^\u001a\u00020\u001f2\f\u0010]\u001a\b\u0012\u0004\u0012\u00020\\0-H\u0082\b¢\u0006\u0004\b^\u0010_\" \u0010c\u001a\u000e\u0012\u0004\u0012\u00020`\u0012\u0004\u0012\u00020\u00040$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010b\" \u0010f\u001a\u000e\u0012\u0004\u0012\u00020d\u0012\u0004\u0012\u00020\u001d0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010b\"\u001a\u0010k\u001a\u00020g8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bh\u0010W\u001a\u0004\bi\u0010j\"\u0014\u0010n\u001a\u00020\\8\u0002X\u0082T¢\u0006\u0006\n\u0004\bl\u0010m\"\u0014\u0010p\u001a\u00020\\8\u0002X\u0082T¢\u0006\u0006\n\u0004\bo\u0010m\"\u0014\u0010r\u001a\u00020\\8\u0002X\u0082T¢\u0006\u0006\n\u0004\bq\u0010m\"\u0014\u0010t\u001a\u00020\\8\u0002X\u0082T¢\u0006\u0006\n\u0004\bs\u0010m\"\u001a\u0010v\u001a\b\u0012\u0004\u0012\u00020\u001d018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010u\"\u0014\u0010x\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b8\u0010w¨\u0006y"}, d2 = {"T", "Landroidx/compose/ui/g0;", "Landroidx/compose/foundation/gestures/y;", "state", "", "reverseDirection", "Landroidx/compose/foundation/gestures/u3;", "orientation", "enabled", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "Landroidx/compose/foundation/f5;", "overscrollEffect", "Landroidx/compose/foundation/gestures/y2;", "flingBehavior", "z", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/y;ZLandroidx/compose/foundation/gestures/u3;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/f5;Landroidx/compose/foundation/gestures/y2;)Landroidx/compose/ui/g0;", "startDragImmediately", "A", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/y;ZLandroidx/compose/foundation/gestures/u3;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/f5;ZLandroidx/compose/foundation/gestures/y2;)Landroidx/compose/ui/g0;", "x", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/y;Landroidx/compose/foundation/gestures/u3;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/f5;Landroidx/compose/foundation/gestures/y2;)Landroidx/compose/ui/g0;", "y", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/y;Landroidx/compose/foundation/gestures/u3;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/f5;ZLandroidx/compose/foundation/gestures/y2;)Landroidx/compose/ui/g0;", "Landroidx/compose/foundation/gestures/p2;", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "key", "", "position", "", "block", "R", "(Landroidx/compose/foundation/gestures/p2;Lkotlin/jvm/functions/Function2;)V", "", "Lkotlin/Function1;", "Landroidx/compose/foundation/gestures/q2;", "Lkotlin/ExtensionFunctionType;", "builder", "o", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/gestures/p2;", "initialValue", "totalDistance", "positionalThreshold", "Lkotlin/Function0;", "velocityThreshold", "Landroidx/compose/animation/core/n;", "snapAnimationSpec", "Landroidx/compose/animation/core/g0;", "decayAnimationSpec", "newValue", "confirmValueChange", "j", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/gestures/y;", "anchors", "i", "(Ljava/lang/Object;Landroidx/compose/foundation/gestures/p2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/gestures/y;", "targetValue", "U", "(Landroidx/compose/foundation/gestures/y;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "velocity", "Landroidx/compose/foundation/gestures/a;", "anchoredDragScope", "latestTarget", "H", "(Landroidx/compose/foundation/gestures/y;FLandroidx/compose/foundation/gestures/a;Landroidx/compose/foundation/gestures/p2;Ljava/lang/Object;Landroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "animationSpec", "I", "(Landroidx/compose/foundation/gestures/y;Ljava/lang/Object;Landroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "L", "(Landroidx/compose/foundation/gestures/y;Ljava/lang/Object;FLandroidx/compose/animation/core/n;Landroidx/compose/animation/core/g0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "currentOffset", "O", "(Landroidx/compose/foundation/gestures/p2;FFLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "target", "N", "(FF)F", "inputs", "Lkotlin/coroutines/Continuation;", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/gestures/s0;", "Q", "()Landroidx/compose/foundation/gestures/s0;", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/foundation/gestures/l5;", "F", "(Landroidx/compose/foundation/gestures/y;Landroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/n;)Landroidx/compose/foundation/gestures/l5;", "Landroidx/compose/foundation/gestures/snapping/n;", "h", "(Landroidx/compose/foundation/gestures/y;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Landroidx/compose/foundation/gestures/snapping/n;", "", "generateMsg", "P", "(Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/input/pointer/t0;", "a", "Lkotlin/jvm/functions/Function1;", "AlwaysDrag", "", "b", "GetOrNan", "Landroidx/compose/ui/unit/i;", "c", "S", "()F", "AnchoredDraggableMinFlingVelocity", "d", "Ljava/lang/String;", "ConfigurationMovedToModifier", "e", "SettleWithVelocityDeprecated", "f", "StartDragImmediatelyDeprecated", "g", "ConfirmValueChangeDeprecated", "Landroidx/compose/animation/core/g0;", "NoOpDecayAnimationSpec", "Z", "DEBUG", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnchoredDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1819:1\n1815#1,4:1821\n1#2:1820\n118#3:1825\n118#3:1826\n*S KotlinDebug\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableKt\n*L\n1347#1:1821,4\n1757#1:1825\n1714#1:1826\n*E\n"})
public final class k {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final boolean f8759i = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final String f8754d = "This constructor of AnchoredDraggableState has been deprecated. Please pass thresholds and animation specs to AnchoredDraggableDefaults.flingBehavior(..) instead, which can be passed to Modifier.anchoredDraggable.";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final String f8755e = "settle does not accept a velocity anymore. Please use FlingBehavior#performFling instead. See AnchoredDraggableSample.kt for example usages.";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final String f8756f = "startDragImmediately has been removed without replacement. Modifier.anchoredDraggable sets startDragImmediately to true by default when animations are running.";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final String f8757g = "confirmValueChange is deprecated without replacement. Rather than relying on a callback to veto state changes, the anchor set should not include disallowed anchors. See androidx.compose.foundation.samples.AnchoredDraggableDynamicAnchorsSample for an example of using dynamic anchors over confirmValueChange.";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final Function1<androidx.compose.ui.input.pointer.t0, Boolean> f8751a = new androidx.compose.foundation.gestures.h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final Function1<Integer, Float> f8752b = new i();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f8753c = 125;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.animation.core.g0<Float> f8758h = androidx.compose.animation.core.i0.e(new b());

    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"androidx/compose/foundation/gestures/k$a", "Landroidx/compose/foundation/gestures/snapping/n;", "", "velocity", "decayOffset", "b", "(FF)F", "a", "(F)F", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements androidx.compose.foundation.gestures.snapping.n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ y<T> f8760a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<Float, Float> f8761b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function0<Float> f8762c;

        /* JADX WARN: Multi-variable type inference failed */
        a(y<T> yVar, Function1<? super Float, Float> function1, Function0<Float> function0) {
            this.f8760a = yVar;
            this.f8761b = function1;
            this.f8762c = function0;
        }

        @Override // androidx.compose.foundation.gestures.snapping.n
        public float a(float f10) {
            float fP = this.f8760a.P();
            Object objO = k.O(this.f8760a.t(), fP, f10, this.f8761b, this.f8762c);
            if (!((Boolean) this.f8760a.u().invoke(objO)).booleanValue()) {
                objO = this.f8760a.E();
            }
            return this.f8760a.t().c(objO) - fP;
        }

        @Override // androidx.compose.foundation.gestures.snapping.n
        public float b(float f10, float f11) {
            return 0.0f;
        }
    }

    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000e*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\bJ\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0011\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0012"}, d2 = {"androidx/compose/foundation/gestures/k$b", "Landroidx/compose/animation/core/b1;", "", "playTimeNanos", "", "initialValue", "initialVelocity", "e", "(JFF)F", "c", "(FF)J", "b", "d", "(FF)F", "a", "F", "()F", "absVelocityThreshold", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements androidx.compose.animation.core.b1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f8763a;

        b() {
        }

        @Override // androidx.compose.animation.core.b1
        public float a() {
            return this.f8763a;
        }

        @Override // androidx.compose.animation.core.b1
        public float b(long j10, float f10, float f11) {
            return 0.0f;
        }

        @Override // androidx.compose.animation.core.b1
        public long c(float f10, float f11) {
            return 0L;
        }

        @Override // androidx.compose.animation.core.b1
        public float d(float f10, float f11) {
            return 0.0f;
        }

        @Override // androidx.compose.animation.core.b1
        public float e(long j10, float f10, float f11) {
            return 0.0f;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00028\u0000H\n"}, d2 = {"T", "Landroidx/compose/foundation/gestures/a;", "Landroidx/compose/foundation/gestures/p2;", "anchors", "latestTarget", "", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$animateTo$4", f = "AnchoredDraggable.kt", i = {}, l = {1378}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c<T> extends SuspendLambda implements Function4<androidx.compose.foundation.gestures.a, p2<T>, T, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8764a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f8765b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f8766c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f8767d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ y<T> f8768e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.n<Float> f8769f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(y<T> yVar, androidx.compose.animation.core.n<Float> nVar, Continuation<? super c> continuation) {
            super(4, continuation);
            this.f8768e = yVar;
            this.f8769f = nVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8764a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.foundation.gestures.a aVar = (androidx.compose.foundation.gestures.a) this.f8765b;
                p2 p2Var = (p2) this.f8766c;
                Object obj2 = this.f8767d;
                y<T> yVar = this.f8768e;
                float fZ = yVar.z();
                androidx.compose.animation.core.n<Float> nVar = this.f8769f;
                this.f8765b = null;
                this.f8766c = null;
                this.f8764a = 1;
                if (k.H(yVar, fZ, aVar, p2Var, obj2, nVar, this) == coroutineSingletons) {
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

        @Override // kotlin.jvm.functions.Function4
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object H(androidx.compose.foundation.gestures.a aVar, p2<T> p2Var, T t10, Continuation<? super Unit> continuation) {
            c cVar = new c(this.f8768e, this.f8769f, continuation);
            cVar.f8765b = aVar;
            cVar.f8766c = p2Var;
            cVar.f8767d = t10;
            return cVar.invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt", f = "AnchoredDraggable.kt", i = {0, 0}, l = {1414}, m = "animateToWithDecay", n = {"remainingVelocity", "velocity"}, s = {"L$0", "F$0"}, v = 1)
    static final class d<T> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f8770a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f8771b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f8772c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f8773d;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f8772c = obj;
            this.f8773d |= Integer.MIN_VALUE;
            return k.L(null, null, 0.0f, null, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00028\u0000H\n"}, d2 = {"T", "Landroidx/compose/foundation/gestures/a;", "Landroidx/compose/foundation/gestures/p2;", "anchors", "latestTarget", "", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$animateToWithDecay$2", f = "AnchoredDraggable.kt", i = {}, l = {1425, 1443, 1467}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nAnchoredDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableKt$animateToWithDecay$2\n+ 2 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableKt\n*L\n1#1,1819:1\n1815#2,4:1820\n1815#2,4:1824\n*S KotlinDebug\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableKt$animateToWithDecay$2\n*L\n1430#1:1820,4\n1442#1:1824,4\n*E\n"})
    static final class e<T> extends SuspendLambda implements Function4<androidx.compose.foundation.gestures.a, p2<T>, T, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8774a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f8775b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f8776c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f8777d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ y<T> f8778e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ float f8779f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.n<Float> f8780g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Ref.FloatRef f8781h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.g0<Float> f8782i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(y<T> yVar, float f10, androidx.compose.animation.core.n<Float> nVar, Ref.FloatRef floatRef, androidx.compose.animation.core.g0<Float> g0Var, Continuation<? super e> continuation) {
            super(4, continuation);
            this.f8778e = yVar;
            this.f8779f = f10;
            this.f8780g = nVar;
            this.f8781h = floatRef;
            this.f8782i = g0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit n(float f10, Ref.FloatRef floatRef, androidx.compose.foundation.gestures.a aVar, Ref.FloatRef floatRef2, androidx.compose.animation.core.m mVar) {
            if ((((Number) mVar.g()).floatValue() >= f10 || floatRef.f108333a <= f10) && (((Number) mVar.g()).floatValue() <= f10 || floatRef.f108333a >= f10)) {
                aVar.a(((Number) mVar.g()).floatValue(), ((Number) mVar.h()).floatValue());
                floatRef2.f108333a = ((Number) mVar.h()).floatValue();
                floatRef.f108333a = ((Number) mVar.g()).floatValue();
            } else {
                float fN = k.N(((Number) mVar.g()).floatValue(), f10);
                aVar.a(fN, ((Number) mVar.h()).floatValue());
                floatRef2.f108333a = Float.isNaN(((Number) mVar.h()).floatValue()) ? 0.0f : ((Number) mVar.h()).floatValue();
                floatRef.f108333a = fN;
                mVar.a();
            }
            return Unit.f107790a;
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x00bb, code lost:
        
            if (androidx.compose.animation.core.h3.z(r1, r1, false, r3, r24, 2, null) != r7) goto L46;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00d3, code lost:
        
            if (androidx.compose.foundation.gestures.k.H(r0, r16, r2, r4, r5, r5, r24) != r7) goto L41;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x00eb, code lost:
        
            if (androidx.compose.foundation.gestures.k.H(r0, r12, r0, r4, r5, r5, r24) == r7) goto L44;
         */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            float f10;
            androidx.compose.foundation.gestures.a aVar;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8774a;
            if (i10 == 0) {
                ResultKt.n(obj);
                final androidx.compose.foundation.gestures.a aVar2 = (androidx.compose.foundation.gestures.a) this.f8775b;
                p2 p2Var = (p2) this.f8776c;
                Object obj2 = this.f8777d;
                final float fC = p2Var.c(obj2);
                if (!Float.isNaN(fC)) {
                    final Ref.FloatRef floatRef = new Ref.FloatRef();
                    float fA = Float.isNaN(this.f8778e.A()) ? 0.0f : this.f8778e.A();
                    floatRef.f108333a = fA;
                    if (fA != fC) {
                        float f11 = this.f8779f;
                        if ((fC - fA) * f11 < 0.0f || f11 == 0.0f) {
                            y<T> yVar = this.f8778e;
                            androidx.compose.animation.core.n<Float> nVar = this.f8780g;
                            this.f8775b = null;
                            this.f8776c = null;
                            this.f8774a = 1;
                        } else {
                            float fA2 = androidx.compose.animation.core.i0.a(this.f8782i, fA, f11);
                            float f12 = this.f8779f;
                            if (f12 > 0.0f) {
                                if (fA2 < fC) {
                                    aVar = aVar2;
                                    f10 = f12;
                                    y<T> yVar2 = this.f8778e;
                                    androidx.compose.animation.core.n<Float> nVar2 = this.f8780g;
                                    this.f8775b = null;
                                    this.f8776c = null;
                                    this.f8774a = 3;
                                }
                                androidx.compose.animation.core.p pVarC = androidx.compose.animation.core.q.c(floatRef.f108333a, f12, 0L, 0L, false, 28, null);
                                androidx.compose.animation.core.g0<Float> g0Var = this.f8782i;
                                final Ref.FloatRef floatRef2 = this.f8781h;
                                Function1 function1 = new Function1() { // from class: androidx.compose.foundation.gestures.l
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj3) {
                                        return k.e.n(fC, floatRef, aVar2, floatRef2, (androidx.compose.animation.core.m) obj3);
                                    }
                                };
                                this.f8775b = null;
                                this.f8776c = null;
                                this.f8774a = 2;
                            } else {
                                if (fA2 > fC) {
                                    f10 = f12;
                                    aVar = aVar2;
                                    y<T> yVar22 = this.f8778e;
                                    androidx.compose.animation.core.n<Float> nVar22 = this.f8780g;
                                    this.f8775b = null;
                                    this.f8776c = null;
                                    this.f8774a = 3;
                                }
                                androidx.compose.animation.core.p pVarC2 = androidx.compose.animation.core.q.c(floatRef.f108333a, f12, 0L, 0L, false, 28, null);
                                androidx.compose.animation.core.g0<Float> g0Var2 = this.f8782i;
                                final Ref.FloatRef floatRef22 = this.f8781h;
                                Function1 function12 = new Function1() { // from class: androidx.compose.foundation.gestures.l
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj3) {
                                        return k.e.n(fC, floatRef, aVar2, floatRef22, (androidx.compose.animation.core.m) obj3);
                                    }
                                };
                                this.f8775b = null;
                                this.f8776c = null;
                                this.f8774a = 2;
                            }
                        }
                        return coroutineSingletons;
                    }
                }
            } else if (i10 == 1) {
                ResultKt.n(obj);
                this.f8781h.f108333a = 0.0f;
            } else if (i10 == 2) {
                ResultKt.n(obj);
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                this.f8781h.f108333a = 0.0f;
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function4
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object H(androidx.compose.foundation.gestures.a aVar, p2<T> p2Var, T t10, Continuation<? super Unit> continuation) {
            e eVar = new e(this.f8778e, this.f8779f, this.f8780g, this.f8781h, this.f8782i, continuation);
            eVar.f8775b = aVar;
            eVar.f8776c = p2Var;
            eVar.f8777d = t10;
            return eVar.invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt", f = "AnchoredDraggable.kt", i = {}, l = {1578}, m = "restartable", n = {}, s = {}, v = 1)
    static final class f<I> extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f8783a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f8784b;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f8783a = obj;
            this.f8784b |= Integer.MIN_VALUE;
            return k.T(null, null, this);
        }
    }

    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$2", f = "AnchoredDraggable.kt", i = {}, l = {1580}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class g extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8785a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f8786b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function0<I> f8787c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<I, Continuation<? super Unit>, Object> f8788d;

        /* JADX INFO: compiled from: AnchoredDraggable.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Ref.ObjectRef<kotlinx.coroutines.m2> f8789a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.r0 f8790b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function2<I, Continuation<? super Unit>, Object> f8791c;

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.k$g$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AnchoredDraggable.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$2$1$2", f = "AnchoredDraggable.kt", i = {}, l = {1587}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C0062a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f8792a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ Function2<I, Continuation<? super Unit>, Object> f8793b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ I f8794c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ kotlinx.coroutines.r0 f8795d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0062a(Function2<? super I, ? super Continuation<? super Unit>, ? extends Object> function2, I i10, kotlinx.coroutines.r0 r0Var, Continuation<? super C0062a> continuation) {
                    super(2, continuation);
                    this.f8793b = function2;
                    this.f8794c = i10;
                    this.f8795d = r0Var;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0062a(this.f8793b, this.f8794c, this.f8795d, continuation);
                }

                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f8792a;
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        Function2<I, Continuation<? super Unit>, Object> function2 = this.f8793b;
                        I i11 = this.f8794c;
                        this.f8792a = 1;
                        if (function2.invoke(i11, this) == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.n(obj);
                    }
                    kotlinx.coroutines.s0.d(this.f8795d, new AnchoredDragFinishedSignal());
                    return Unit.f107790a;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                    return ((C0062a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX INFO: compiled from: AnchoredDraggable.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$restartable$2$1", f = "AnchoredDraggable.kt", i = {0}, l = {1583}, m = "emit", n = {"latestInputs"}, s = {"L$0"}, v = 1)
            static final class b extends ContinuationImpl {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                Object f8796a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                Object f8797b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                /* synthetic */ Object f8798c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ a<T> f8799d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                int f8800e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                b(a<? super T> aVar, Continuation<? super b> continuation) {
                    super(continuation);
                    this.f8799d = aVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f8798c = obj;
                    this.f8800e |= Integer.MIN_VALUE;
                    return this.f8799d.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            a(Ref.ObjectRef<kotlinx.coroutines.m2> objectRef, kotlinx.coroutines.r0 r0Var, Function2<? super I, ? super Continuation<? super Unit>, ? extends Object> function2) {
                this.f8789a = objectRef;
                this.f8790b = r0Var;
                this.f8791c = function2;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(I i10, Continuation<? super Unit> continuation) {
                b bVar;
                Object obj;
                if (continuation instanceof b) {
                    bVar = (b) continuation;
                    int i11 = bVar.f8800e;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        bVar.f8800e = i11 - Integer.MIN_VALUE;
                    } else {
                        bVar = new b(this, continuation);
                    }
                }
                Object obj2 = bVar.f8798c;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i12 = bVar.f8800e;
                if (i12 == 0) {
                    ResultKt.n(obj2);
                    kotlinx.coroutines.m2 m2Var = this.f8789a.f108336a;
                    obj = i10;
                    if (m2Var != null) {
                        m2Var.d(new AnchoredDragFinishedSignal());
                        bVar.f8796a = i10;
                        bVar.f8797b = m2Var;
                        bVar.f8800e = 1;
                        obj = i10;
                        if (m2Var.o0(bVar) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Object obj3 = bVar.f8796a;
                    ResultKt.n(obj2);
                    obj = obj3;
                }
                Ref.ObjectRef<kotlinx.coroutines.m2> objectRef = this.f8789a;
                kotlinx.coroutines.r0 r0Var = this.f8790b;
                objectRef.f108336a = (T) kotlinx.coroutines.k.f(r0Var, null, kotlinx.coroutines.t0.UNDISPATCHED, new C0062a(this.f8791c, obj, r0Var, null), 1, null);
                return Unit.f107790a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        g(Function0<? extends I> function0, Function2<? super I, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f8787c = function0;
            this.f8788d = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            g gVar = new g(this.f8787c, this.f8788d, continuation);
            gVar.f8786b = obj;
            return gVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8785a;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) this.f8786b;
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                kotlinx.coroutines.flow.i iVarZ = t8.z(this.f8787c);
                a aVar = new a(objectRef, r0Var, this.f8788d);
                this.f8785a = 1;
                if (((kotlinx.coroutines.flow.a) iVarZ).collect(aVar, this) == coroutineSingletons) {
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

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00028\u0000H\n"}, d2 = {"T", "Landroidx/compose/foundation/gestures/a;", "Landroidx/compose/foundation/gestures/p2;", "anchors", "latestTarget", "", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableKt$snapTo$2", f = "AnchoredDraggable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class h<T> extends SuspendLambda implements Function4<androidx.compose.foundation.gestures.a, p2<T>, T, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8801a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f8802b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f8803c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f8804d;

        h(Continuation<? super h> continuation) {
            super(4, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f8801a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            androidx.compose.foundation.gestures.a aVar = (androidx.compose.foundation.gestures.a) this.f8802b;
            float fC = ((p2) this.f8803c).c(this.f8804d);
            if (!Float.isNaN(fC)) {
                androidx.compose.foundation.gestures.a.b(aVar, fC, 0.0f, 2, null);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function4
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object H(androidx.compose.foundation.gestures.a aVar, p2<T> p2Var, T t10, Continuation<? super Unit> continuation) {
            h hVar = new h(4, continuation);
            hVar.f8802b = aVar;
            hVar.f8803c = p2Var;
            hVar.f8804d = t10;
            return hVar.invokeSuspend(Unit.f107790a);
        }
    }

    @Deprecated(message = "startDragImmediately has been removed without replacement. Modifier.anchoredDraggable sets startDragImmediately to true by default when animations are running.")
    @qd.l
    public static final <T> androidx.compose.ui.g0 A(@qd.l androidx.compose.ui.g0 g0Var, @qd.l y<T> yVar, boolean z10, @qd.l u3 u3Var, boolean z11, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.foundation.f5 f5Var, boolean z12, @qd.m y2 y2Var) {
        return g0Var.w3(new androidx.compose.foundation.gestures.d(yVar, u3Var, z11, Boolean.valueOf(z10), jVar, Boolean.valueOf(z12), f5Var, y2Var));
    }

    public static /* synthetic */ androidx.compose.ui.g0 B(androidx.compose.ui.g0 g0Var, y yVar, u3 u3Var, boolean z10, androidx.compose.foundation.interaction.j jVar, androidx.compose.foundation.f5 f5Var, y2 y2Var, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        return x(g0Var, yVar, u3Var, z10, (i10 & 8) != 0 ? null : jVar, (i10 & 16) != 0 ? null : f5Var, (i10 & 32) != 0 ? null : y2Var);
    }

    public static /* synthetic */ androidx.compose.ui.g0 C(androidx.compose.ui.g0 g0Var, y yVar, u3 u3Var, boolean z10, androidx.compose.foundation.interaction.j jVar, androidx.compose.foundation.f5 f5Var, boolean z11, y2 y2Var, int i10, Object obj) {
        y2 y2Var2;
        androidx.compose.ui.g0 g0Var2;
        y yVar2;
        u3 u3Var2;
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        boolean z12 = z10;
        androidx.compose.foundation.interaction.j jVar2 = (i10 & 8) != 0 ? null : jVar;
        androidx.compose.foundation.f5 f5Var2 = (i10 & 16) != 0 ? null : f5Var;
        if ((i10 & 32) != 0) {
            z11 = yVar.L();
        }
        boolean z13 = z11;
        if ((i10 & 64) != 0) {
            y2Var2 = null;
            yVar2 = yVar;
            u3Var2 = u3Var;
            g0Var2 = g0Var;
        } else {
            y2Var2 = y2Var;
            g0Var2 = g0Var;
            yVar2 = yVar;
            u3Var2 = u3Var;
        }
        return y(g0Var2, yVar2, u3Var2, z12, jVar2, f5Var2, z13, y2Var2);
    }

    public static /* synthetic */ androidx.compose.ui.g0 D(androidx.compose.ui.g0 g0Var, y yVar, boolean z10, u3 u3Var, boolean z11, androidx.compose.foundation.interaction.j jVar, androidx.compose.foundation.f5 f5Var, y2 y2Var, int i10, Object obj) {
        y2 y2Var2;
        androidx.compose.ui.g0 g0Var2;
        y yVar2;
        boolean z12;
        u3 u3Var2;
        if ((i10 & 8) != 0) {
            z11 = true;
        }
        boolean z13 = z11;
        androidx.compose.foundation.interaction.j jVar2 = (i10 & 16) != 0 ? null : jVar;
        androidx.compose.foundation.f5 f5Var2 = (i10 & 32) != 0 ? null : f5Var;
        if ((i10 & 64) != 0) {
            y2Var2 = null;
            yVar2 = yVar;
            z12 = z10;
            u3Var2 = u3Var;
            g0Var2 = g0Var;
        } else {
            y2Var2 = y2Var;
            g0Var2 = g0Var;
            yVar2 = yVar;
            z12 = z10;
            u3Var2 = u3Var;
        }
        return z(g0Var2, yVar2, z12, u3Var2, z13, jVar2, f5Var2, y2Var2);
    }

    public static /* synthetic */ androidx.compose.ui.g0 E(androidx.compose.ui.g0 g0Var, y yVar, boolean z10, u3 u3Var, boolean z11, androidx.compose.foundation.interaction.j jVar, androidx.compose.foundation.f5 f5Var, boolean z12, y2 y2Var, int i10, Object obj) {
        y2 y2Var2;
        androidx.compose.ui.g0 g0Var2;
        y yVar2;
        boolean z13;
        u3 u3Var2;
        if ((i10 & 8) != 0) {
            z11 = true;
        }
        boolean z14 = z11;
        androidx.compose.foundation.interaction.j jVar2 = (i10 & 16) != 0 ? null : jVar;
        androidx.compose.foundation.f5 f5Var2 = (i10 & 32) != 0 ? null : f5Var;
        boolean zL = (i10 & 64) != 0 ? yVar.L() : z12;
        if ((i10 & 128) != 0) {
            y2Var2 = null;
            g0Var2 = g0Var;
            z13 = z10;
            u3Var2 = u3Var;
            yVar2 = yVar;
        } else {
            y2Var2 = y2Var;
            g0Var2 = g0Var;
            yVar2 = yVar;
            z13 = z10;
            u3Var2 = u3Var;
        }
        return A(g0Var2, yVar2, z13, u3Var2, z14, jVar2, f5Var2, zL, y2Var2);
    }

    @qd.l
    public static final <T> l5 F(@qd.l y<T> yVar, @qd.l final androidx.compose.ui.unit.e eVar, @qd.l Function1<? super Float, Float> function1, @qd.l androidx.compose.animation.core.n<Float> nVar) {
        return androidx.compose.foundation.gestures.snapping.m.t(new a(yVar, function1, new Function0() { // from class: androidx.compose.foundation.gestures.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(k.G(eVar));
            }
        }), f8758h, nVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float G(androidx.compose.ui.unit.e eVar) {
        return eVar.va(125);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> Object H(y<T> yVar, float f10, final androidx.compose.foundation.gestures.a aVar, p2<T> p2Var, T t10, androidx.compose.animation.core.n<Float> nVar, Continuation<? super Unit> continuation) {
        Object objL;
        float fC = p2Var.c(t10);
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        floatRef.f108333a = Float.isNaN(yVar.A()) ? 0.0f : yVar.A();
        if (!Float.isNaN(fC)) {
            float f11 = floatRef.f108333a;
            if (f11 != fC && (objL = androidx.compose.animation.core.h3.l(f11, fC, f10, nVar, new Function2() { // from class: androidx.compose.foundation.gestures.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return k.K(aVar, floatRef, ((Float) obj).floatValue(), ((Float) obj2).floatValue());
                }
            }, continuation)) == CoroutineSingletons.COROUTINE_SUSPENDED) {
                return objL;
            }
        }
        return Unit.f107790a;
    }

    @qd.m
    public static final <T> Object I(@qd.l y<T> yVar, T t10, @qd.l androidx.compose.animation.core.n<Float> nVar, @qd.l Continuation<? super Unit> continuation) {
        Object objO = y.o(yVar, t10, null, new c(yVar, nVar, null), continuation, 2, null);
        return objO == CoroutineSingletons.COROUTINE_SUSPENDED ? objO : Unit.f107790a;
    }

    public static /* synthetic */ Object J(y yVar, Object obj, androidx.compose.animation.core.n nVar, Continuation continuation, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            nVar = yVar.I() ? yVar.F() : androidx.compose.foundation.gestures.c.f8354a.f();
        }
        return I(yVar, obj, nVar, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit K(androidx.compose.foundation.gestures.a aVar, Ref.FloatRef floatRef, float f10, float f11) {
        aVar.a(f10, f11);
        floatRef.f108333a = f10;
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object L(@qd.l y<T> yVar, T t10, float f10, @qd.l androidx.compose.animation.core.n<Float> nVar, @qd.l androidx.compose.animation.core.g0<Float> g0Var, @qd.l Continuation<? super Float> continuation) {
        d dVar;
        float f11;
        Ref.FloatRef floatRef;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i10 = dVar.f8773d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f8773d = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        }
        d dVar2 = dVar;
        Object obj = dVar2.f8772c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = dVar2.f8773d;
        if (i11 == 0) {
            ResultKt.n(obj);
            Ref.FloatRef floatRef2 = new Ref.FloatRef();
            floatRef2.f108333a = f10;
            e eVar = new e(yVar, f10, nVar, floatRef2, g0Var, null);
            dVar2.f8771b = floatRef2;
            dVar2.f8770a = f10;
            dVar2.f8773d = 1;
            if (y.o(yVar, t10, null, eVar, dVar2, 2, null) == coroutineSingletons) {
                return coroutineSingletons;
            }
            f11 = f10;
            floatRef = floatRef2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f11 = dVar2.f8770a;
            floatRef = (Ref.FloatRef) dVar2.f8771b;
            ResultKt.n(obj);
        }
        return new Float(f11 - floatRef.f108333a);
    }

    public static /* synthetic */ Object M(y yVar, Object obj, float f10, androidx.compose.animation.core.n nVar, androidx.compose.animation.core.g0 g0Var, Continuation continuation, int i10, Object obj2) {
        if ((i10 & 4) != 0) {
            nVar = yVar.I() ? yVar.F() : androidx.compose.foundation.gestures.c.f8354a.f();
        }
        androidx.compose.animation.core.n nVar2 = nVar;
        if ((i10 & 8) != 0) {
            g0Var = yVar.I() ? yVar.w() : androidx.compose.foundation.gestures.c.f8354a.d();
        }
        return L(yVar, obj, f10, nVar2, g0Var, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float N(float f10, float f11) {
        if (f11 == 0.0f) {
            return 0.0f;
        }
        return (f11 <= 0.0f ? f10 >= f11 : f10 <= f11) ? f10 : f11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008b A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> T O(p2<T> p2Var, float f10, float f11, Function1<? super Float, Float> function1, Function0<Float> function0) {
        if (Float.isNaN(f10)) {
            throw new IllegalArgumentException("The offset provided to computeTarget must not be NaN.");
        }
        boolean z10 = Math.abs(f11) > 0.0f;
        boolean z11 = z10 && f11 > 0.0f;
        if (!z10) {
            T tB = p2Var.b(f10);
            Intrinsics.m(tB);
            return tB;
        }
        if (Math.abs(f11) >= Math.abs(function0.invoke().floatValue())) {
            T tA = p2Var.a(f10, z11);
            Intrinsics.m(tA);
            return tA;
        }
        T tA2 = p2Var.a(f10, false);
        Intrinsics.m(tA2);
        float fC = p2Var.c(tA2);
        T tA3 = p2Var.a(f10, true);
        Intrinsics.m(tA3);
        float fC2 = p2Var.c(tA3);
        float fAbs = Math.abs(function1.invoke(Float.valueOf(Math.abs(fC - fC2))).floatValue());
        if (!z11) {
            fC = fC2;
        }
        boolean z12 = Math.abs(fC - f10) >= fAbs;
        if (z12) {
            return z11 ? tA3 : tA2;
        }
        if (z12) {
            throw new NoWhenBranchMatchedException();
        }
        if (z11) {
        }
    }

    private static final void P(Function0<String> function0) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> s0<T> Q() {
        return new s0<>(EmptyList.f107855a, new float[0]);
    }

    public static final <T> void R(@qd.l p2<T> p2Var, @qd.l Function2<? super T, ? super Float, Unit> function2) {
        int iM = p2Var.m();
        for (int i10 = 0; i10 < iM; i10++) {
            T tE = p2Var.e(i10);
            if (tE == null) {
                throw new IllegalArgumentException(androidx.camera.camera2.internal.y4.a("There was no key at index ", i10, ". Please report a bug.").toString());
            }
            function2.invoke(tE, Float.valueOf(p2Var.g(i10)));
        }
    }

    public static final float S() {
        return f8753c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <I> Object T(Function0<? extends I> function0, Function2<? super I, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        f fVar;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i10 = fVar.f8784b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f8784b = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(continuation);
            }
        }
        Object obj = fVar.f8783a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = fVar.f8784b;
        try {
            if (i11 == 0) {
                ResultKt.n(obj);
                g gVar = new g(function0, function2, null);
                fVar.f8784b = 1;
                if (kotlinx.coroutines.s0.g(gVar, fVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
        } catch (AnchoredDragFinishedSignal unused) {
        }
        return Unit.f107790a;
    }

    @qd.m
    public static final <T> Object U(@qd.l y<T> yVar, T t10, @qd.l Continuation<? super Unit> continuation) {
        Object objO = y.o(yVar, t10, null, new h(4, null), continuation, 2, null);
        return objO == CoroutineSingletons.COROUTINE_SUSPENDED ? objO : Unit.f107790a;
    }

    public static /* synthetic */ float a(int i10) {
        return Float.NaN;
    }

    public static /* synthetic */ boolean b(androidx.compose.ui.input.pointer.t0 t0Var) {
        return true;
    }

    public static /* synthetic */ boolean c(Object obj) {
        return true;
    }

    public static /* synthetic */ boolean e(Object obj) {
        return true;
    }

    private static final boolean g(androidx.compose.ui.input.pointer.t0 t0Var) {
        return true;
    }

    private static final <T> androidx.compose.foundation.gestures.snapping.n h(y<T> yVar, Function1<? super Float, Float> function1, Function0<Float> function0) {
        return new a(yVar, function1, function0);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "This constructor of AnchoredDraggableState has been deprecated. Please pass thresholds and animation specs to AnchoredDraggableDefaults.flingBehavior(..) instead, which can be passed to Modifier.anchoredDraggable.")
    @qd.l
    public static final <T> y<T> i(T t10, @qd.l p2<T> p2Var, @qd.l Function1<? super Float, Float> function1, @qd.l Function0<Float> function0, @qd.l androidx.compose.animation.core.n<Float> nVar, @qd.l androidx.compose.animation.core.g0<Float> g0Var, @qd.l Function1<? super T, Boolean> function12) {
        y<T> yVar = new y<>(t10, p2Var, function12);
        yVar.f9412b = function1;
        yVar.f9413c = function0;
        yVar.f9414d = nVar;
        yVar.f9415e = g0Var;
        return yVar;
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "This constructor of AnchoredDraggableState has been deprecated. Please pass thresholds and animation specs to AnchoredDraggableDefaults.flingBehavior(..) instead, which can be passed to Modifier.anchoredDraggable.")
    @qd.l
    public static final <T> y<T> j(T t10, @qd.l Function1<? super Float, Float> function1, @qd.l Function0<Float> function0, @qd.l androidx.compose.animation.core.n<Float> nVar, @qd.l androidx.compose.animation.core.g0<Float> g0Var, @qd.l Function1<? super T, Boolean> function12) {
        y<T> yVar = new y<>(t10, function12);
        yVar.f9412b = function1;
        yVar.f9413c = function0;
        yVar.f9414d = nVar;
        yVar.f9415e = g0Var;
        return yVar;
    }

    public static /* synthetic */ y k(Object obj, p2 p2Var, Function1 function1, Function0 function0, androidx.compose.animation.core.n nVar, androidx.compose.animation.core.g0 g0Var, Function1 function12, int i10, Object obj2) {
        if ((i10 & 64) != 0) {
            function12 = new androidx.compose.foundation.gestures.e();
        }
        return i(obj, p2Var, function1, function0, nVar, g0Var, function12);
    }

    public static /* synthetic */ y l(Object obj, Function1 function1, Function0 function0, androidx.compose.animation.core.n nVar, androidx.compose.animation.core.g0 g0Var, Function1 function12, int i10, Object obj2) {
        if ((i10 & 32) != 0) {
            function12 = new androidx.compose.foundation.gestures.g();
        }
        return j(obj, function1, function0, nVar, g0Var, function12);
    }

    private static final boolean m(Object obj) {
        return true;
    }

    private static final boolean n(Object obj) {
        return true;
    }

    @qd.l
    public static final <T> p2<T> o(@qd.l Function1<? super q2<T>, Unit> function1) {
        q2 q2Var = new q2();
        function1.invoke(q2Var);
        return new s0(q2Var.b(), q2Var.c());
    }

    private static final float p(int i10) {
        return Float.NaN;
    }

    @qd.l
    public static final <T> androidx.compose.ui.g0 x(@qd.l androidx.compose.ui.g0 g0Var, @qd.l y<T> yVar, @qd.l u3 u3Var, boolean z10, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.foundation.f5 f5Var, @qd.m y2 y2Var) {
        return g0Var.w3(new androidx.compose.foundation.gestures.d(yVar, u3Var, z10, null, jVar, null, f5Var, y2Var, 32, null));
    }

    @Deprecated(message = "startDragImmediately has been removed without replacement. Modifier.anchoredDraggable sets startDragImmediately to true by default when animations are running.")
    @qd.l
    public static final <T> androidx.compose.ui.g0 y(@qd.l androidx.compose.ui.g0 g0Var, @qd.l y<T> yVar, @qd.l u3 u3Var, boolean z10, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.foundation.f5 f5Var, boolean z11, @qd.m y2 y2Var) {
        return g0Var.w3(new androidx.compose.foundation.gestures.d(yVar, u3Var, z10, null, jVar, Boolean.valueOf(z11), f5Var, y2Var));
    }

    @qd.l
    public static final <T> androidx.compose.ui.g0 z(@qd.l androidx.compose.ui.g0 g0Var, @qd.l y<T> yVar, boolean z10, @qd.l u3 u3Var, boolean z11, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.foundation.f5 f5Var, @qd.m y2 y2Var) {
        return g0Var.w3(new androidx.compose.foundation.gestures.d(yVar, u3Var, z11, Boolean.valueOf(z10), jVar, null, f5Var, y2Var, 32, null));
    }
}