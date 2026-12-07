package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.y;
import androidx.compose.runtime.a9;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.t8;
import androidx.compose.runtime.y8;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: AnchoredDraggable.kt */
/* JADX INFO: loaded from: classes.dex */
@a9
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\b\u000b*\u0002\u0088\u0001\b\u0007\u0018\u0000 \u0013*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001<B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005B\u001f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\u0004\u0010\bB4\b\u0017\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\t¢\u0006\u0004\b\u0004\u0010\u000fBD\b\u0017\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012#\b\u0002\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\t¢\u0006\u0004\b\u0004\u0010\u0010J\u0017\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00028\u00002\u0006\u0010\u001c\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010\"\u001a\u00020!2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\b\b\u0002\u0010 \u001a\u00028\u0000¢\u0006\u0004\b\"\u0010#J\u001e\u0010&\u001a\u00020!2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00110$H\u0086@¢\u0006\u0004\b&\u0010'J\u0018\u0010)\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u0011H\u0087@¢\u0006\u0004\b)\u0010*J^\u00102\u001a\u00020!2\b\b\u0002\u0010,\u001a\u00020+2B\u00101\u001a>\b\u0001\u0012\u0004\u0012\u00020.\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0/\u0012\u0006\u0012\u0004\u0018\u00010\u00020-¢\u0006\u0002\b0H\u0086@¢\u0006\u0004\b2\u00103J{\u00106\u001a\u00020!2\u0006\u0010\u0016\u001a\u00028\u00002\b\b\u0002\u0010,\u001a\u00020+2W\u00101\u001aS\b\u0001\u0012\u0004\u0012\u00020.\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(5\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0/\u0012\u0006\u0012\u0004\u0018\u00010\u000204¢\u0006\u0002\b0H\u0086@¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\u00112\u0006\u00108\u001a\u00020\u0011H\u0000¢\u0006\u0004\b9\u0010:J\u0015\u0010;\u001a\u00020\u00112\u0006\u00108\u001a\u00020\u0011¢\u0006\u0004\b;\u0010:R=\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR=\u0010F\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(B\u0012\u0004\u0012\u00020\u00110\t8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\bC\u0010=\u001a\u0004\bD\u0010?\"\u0004\bE\u0010AR(\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00110G8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR<\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00110$2\f\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00110$8\u0006@@X\u0087.¢\u0006\u0018\n\u0004\bP\u0010Q\u0012\u0004\bV\u0010W\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR<\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00110Y2\f\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00110Y8\u0006@@X\u0087.¢\u0006\u0018\n\u0004\bZ\u0010[\u0012\u0004\b_\u0010W\u001a\u0004\b\\\u0010]\"\u0004\b\u0001\u0010^R\u0014\u0010d\u001a\u00020a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR+\u0010k\u001a\u00028\u00002\u0006\u0010e\u001a\u00028\u00008F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010\u0005R+\u0010o\u001a\u00028\u00002\u0006\u0010e\u001a\u00028\u00008F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bl\u0010g\u001a\u0004\bm\u0010i\"\u0004\bn\u0010\u0005R\u001b\u0010\u0016\u001a\u00028\u00008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bp\u0010q\u001a\u0004\br\u0010iR+\u0010x\u001a\u00020\u00112\u0006\u0010e\u001a\u00020\u00118G@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bs\u0010t\u001a\u0004\bu\u0010\u001a\"\u0004\bv\u0010wR!\u0010|\u001a\u00020\u00118GX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\by\u0010q\u0012\u0004\b{\u0010W\u001a\u0004\bz\u0010\u001aR+\u0010\u007f\u001a\u00020\u00112\u0006\u0010e\u001a\u00020\u00118F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b2\u0010t\u001a\u0004\b}\u0010\u001a\"\u0004\b~\u0010wR2\u0010\u0082\u0001\u001a\u0004\u0018\u00018\u00002\b\u0010e\u001a\u0004\u0018\u00018\u00008B@BX\u0082\u008e\u0002¢\u0006\u0014\n\u0004\b6\u0010g\u001a\u0005\b\u0080\u0001\u0010i\"\u0005\b\u0081\u0001\u0010\u0005R<\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\f\u0010e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068F@BX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\b\u0083\u0001\u0010g\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\"\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0018\u0010\u008b\u0001\u001a\u00030\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001e\u0010\u008f\u0001\u001a\u00020\r8@X\u0080\u0004¢\u0006\u000f\u0012\u0005\b\u008e\u0001\u0010W\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R\u0014\u0010\u0091\u0001\u001a\u00020\r8F¢\u0006\b\u001a\u0006\b\u0090\u0001\u0010\u008d\u0001¨\u0006\u0092\u0001"}, d2 = {"Landroidx/compose/foundation/gestures/y;", "T", "", "initialValue", "<init>", "(Ljava/lang/Object;)V", "Landroidx/compose/foundation/gestures/p2;", "anchors", "(Ljava/lang/Object;Landroidx/compose/foundation/gestures/p2;)V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "newValue", "", "confirmValueChange", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "(Ljava/lang/Object;Landroidx/compose/foundation/gestures/p2;Lkotlin/jvm/functions/Function1;)V", "", "currentOffset", "p", "(F)Ljava/lang/Object;", "q", "targetValue", "e0", "(Ljava/lang/Object;)Z", "P", "()F", "from", "to", "N", "(Ljava/lang/Object;Ljava/lang/Object;)F", "newAnchors", "newTarget", "", "f0", "(Landroidx/compose/foundation/gestures/p2;Ljava/lang/Object;)V", "Landroidx/compose/animation/core/n;", "animationSpec", "c0", "(Landroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "velocity", "b0", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/z4;", "dragPriority", "Lkotlin/Function3;", "Landroidx/compose/foundation/gestures/a;", "Lkotlin/coroutines/Continuation;", "Lkotlin/ExtensionFunctionType;", "block", "l", "(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function4;", "anchor", "m", "(Ljava/lang/Object;Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delta", "M", "(F)F", "s", "a", "Lkotlin/jvm/functions/Function1;", "u", "()Lkotlin/jvm/functions/Function1;", "R", "(Lkotlin/jvm/functions/Function1;)V", "totalDistance", "b", "B", "X", "positionalThreshold", "Lkotlin/Function0;", "c", "Lkotlin/jvm/functions/Function0;", "K", "()Lkotlin/jvm/functions/Function0;", "a0", "(Lkotlin/jvm/functions/Function0;)V", "velocityThreshold", "value", "d", "Landroidx/compose/animation/core/n;", "F", "()Landroidx/compose/animation/core/n;", "Z", "(Landroidx/compose/animation/core/n;)V", "G", "()V", "snapAnimationSpec", "Landroidx/compose/animation/core/g0;", "e", "Landroidx/compose/animation/core/g0;", "w", "()Landroidx/compose/animation/core/g0;", "(Landroidx/compose/animation/core/g0;)V", "x", "decayAnimationSpec", "Landroidx/compose/foundation/a5;", "f", "Landroidx/compose/foundation/a5;", "dragMutex", "<set-?>", "g", "Landroidx/compose/runtime/e5;", "v", "()Ljava/lang/Object;", "S", "currentValue", "h", "E", "Y", "settledValue", "i", "Landroidx/compose/runtime/d9;", "H", "j", "Landroidx/compose/runtime/b5;", "A", "W", "(F)V", "offset", "k", "C", "D", "progress", "z", "V", "lastVelocity", "y", "U", "dragTarget", "n", "t", "()Landroidx/compose/foundation/gestures/p2;", "Q", "(Landroidx/compose/foundation/gestures/p2;)V", "androidx/compose/foundation/gestures/y$e", "o", "Landroidx/compose/foundation/gestures/y$e;", "anchoredDragScope", "I", "()Z", "J", "usePreModifierChangeBehavior", "L", "isAnimationRunning", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnchoredDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 5 MutatorMutex.kt\nandroidx/compose/foundation/MutatorMutex\n*L\n1#1,1819:1\n85#2:1820\n117#2,2:1821\n85#2:1823\n117#2,2:1824\n85#2:1826\n85#2:1834\n85#2:1838\n117#2,2:1839\n85#2:1841\n117#2,2:1842\n80#3:1827\n113#3,2:1828\n80#3:1835\n113#3,2:1836\n51#4,4:1830\n97#4,4:1844\n188#5,9:1848\n*S KotlinDebug\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableState\n*L\n855#1:1820\n855#1:1821,2\n864#1:1823\n864#1:1824,2\n871#1:1826\n974#1:1834\n993#1:1838\n993#1:1839,2\n995#1:1841\n995#1:1842,2\n916#1:1827\n916#1:1828,2\n990#1:1835\n990#1:1836,2\n927#1:1830,4\n1063#1:1844,4\n1260#1:1848,9\n*E\n"})
public final class y<T> {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    public static final a f9409p = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f9410q = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private Function1<? super T, Boolean> f9411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Function1<? super Float, Float> f9412b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Function0<Float> f9413c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.compose.animation.core.n<Float> f9414d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.compose.animation.core.g0<Float> f9415e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.a5 f9416f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f9417g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f9418h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final d9 f9419i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.b5 f9420j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final d9 f9421k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.b5 f9422l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f9423m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f9424n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private final e f9425o;

    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u0004\u0012\u00028\u00010\u0005\"\b\b\u0001\u0010\u0004*\u00020\u0001¢\u0006\u0004\b\u0007\u0010\bJA\u0010\f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u0004\u0012\u00028\u00010\u0005\"\b\b\u0001\u0010\u0004*\u00020\u00012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\f\u0010\rJ\u008e\u0001\u0010\u0019\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u0004\u0012\u00028\u00010\u0005\"\b\b\u0001\u0010\u0004*\u00020\u00012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u000f0\t2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00172\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Landroidx/compose/foundation/gestures/y$a;", "", "<init>", "()V", "T", "Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/foundation/gestures/y;", "i", "()Landroidx/compose/runtime/saveable/d0;", "Lkotlin/Function1;", "", "confirmValueChange", "k", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/animation/core/n;", "", "snapAnimationSpec", "Landroidx/compose/animation/core/g0;", "decayAnimationSpec", "Lkotlin/ParameterName;", "name", "distance", "positionalThreshold", "Lkotlin/Function0;", "velocityThreshold", "j", "(Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/saveable/d0;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public static Object a(androidx.compose.runtime.saveable.h0 h0Var, y yVar) {
            return yVar.v();
        }

        public static Object b(androidx.compose.runtime.saveable.h0 h0Var, y yVar) {
            return yVar.v();
        }

        public static y c(Object obj) {
            return new y(obj);
        }

        public static Object d(androidx.compose.runtime.saveable.h0 h0Var, y yVar) {
            return yVar.v();
        }

        public static /* synthetic */ boolean e(Object obj) {
            return true;
        }

        public static /* synthetic */ boolean f(Object obj) {
            return true;
        }

        public static y g(Function1 function1, Object obj) {
            return new y(obj, (Function1<? super Object, Boolean>) function1);
        }

        public static y h(Function1 function1, Function0 function0, androidx.compose.animation.core.n nVar, androidx.compose.animation.core.g0 g0Var, Function1 function12, Object obj) {
            return k.j(obj, function1, function0, nVar, g0Var, function12);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ androidx.compose.runtime.saveable.d0 l(a aVar, androidx.compose.animation.core.n nVar, androidx.compose.animation.core.g0 g0Var, Function1 function1, Function0 function0, Function1 function12, int i10, Object obj) {
            if ((i10 & 16) != 0) {
                function12 = new p();
            }
            return aVar.j(nVar, g0Var, function1, function0, function12);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ androidx.compose.runtime.saveable.d0 m(a aVar, Function1 function1, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                function1 = new p();
            }
            return aVar.k(function1);
        }

        private static final Object n(androidx.compose.runtime.saveable.h0 h0Var, y yVar) {
            return yVar.v();
        }

        private static final y o(Object obj) {
            return new y(obj);
        }

        private static final boolean p(Object obj) {
            return true;
        }

        private static final Object q(androidx.compose.runtime.saveable.h0 h0Var, y yVar) {
            return yVar.v();
        }

        private static final y r(Function1 function1, Object obj) {
            return new y(obj, (Function1<? super Object, Boolean>) function1);
        }

        private static final boolean s(Object obj) {
            return true;
        }

        private static final Object t(androidx.compose.runtime.saveable.h0 h0Var, y yVar) {
            return yVar.v();
        }

        private static final y u(Function1 function1, Function0 function0, androidx.compose.animation.core.n nVar, androidx.compose.animation.core.g0 g0Var, Function1 function12, Object obj) {
            return k.j(obj, function1, function0, nVar, g0Var, function12);
        }

        @qd.l
        public final <T> androidx.compose.runtime.saveable.d0<y<T>, T> i() {
            return androidx.compose.runtime.saveable.g0.e(new w(), new x());
        }

        @Deprecated(level = DeprecationLevel.WARNING, message = "This constructor of AnchoredDraggableState has been deprecated. Please pass thresholds and animation specs to AnchoredDraggableDefaults.flingBehavior(..) instead, which can be passed to Modifier.anchoredDraggable.")
        @qd.l
        public final <T> androidx.compose.runtime.saveable.d0<y<T>, T> j(@qd.l final androidx.compose.animation.core.n<Float> nVar, @qd.l final androidx.compose.animation.core.g0<Float> g0Var, @qd.l final Function1<? super Float, Float> function1, @qd.l final Function0<Float> function0, @qd.l final Function1<? super T, Boolean> function12) {
            return androidx.compose.runtime.saveable.g0.e(new s(), new Function1() { // from class: androidx.compose.foundation.gestures.t
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return k.j(obj, function1, function0, nVar, g0Var, function12);
                }
            });
        }

        @Deprecated(level = DeprecationLevel.WARNING, message = "confirmValueChange is deprecated without replacement. Rather than relying on a callback to veto state changes, the anchor set should not include disallowed anchors. See androidx.compose.foundation.samples.AnchoredDraggableDynamicAnchorsSample for an example of using dynamic anchors over confirmValueChange.")
        @qd.l
        public final <T> androidx.compose.runtime.saveable.d0<y<T>, T> k(@qd.l final Function1<? super T, Boolean> function1) {
            return androidx.compose.runtime.saveable.g0.e(new u(), new Function1() { // from class: androidx.compose.foundation.gestures.v
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return new y(obj, (Function1<? super Object, Boolean>) function1);
                }
            });
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$2", f = "AnchoredDraggable.kt", i = {}, l = {1159}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f9426a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ y<T> f9427b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function3<androidx.compose.foundation.gestures.a, p2<T>, Continuation<? super Unit>, Object> f9428c;

        /* JADX INFO: compiled from: AnchoredDraggable.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Landroidx/compose/foundation/gestures/p2;", "latestAnchors", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/p2;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$2$2", f = "AnchoredDraggable.kt", i = {}, l = {1160}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<p2<T>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f9429a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f9430b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function3<androidx.compose.foundation.gestures.a, p2<T>, Continuation<? super Unit>, Object> f9431c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ y<T> f9432d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(Function3<? super androidx.compose.foundation.gestures.a, ? super p2<T>, ? super Continuation<? super Unit>, ? extends Object> function3, y<T> yVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f9431c = function3;
                this.f9432d = yVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f9431c, this.f9432d, continuation);
                aVar.f9430b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f9429a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    p2<T> p2Var = (p2) this.f9430b;
                    Function3<androidx.compose.foundation.gestures.a, p2<T>, Continuation<? super Unit>, Object> function3 = this.f9431c;
                    e eVar = ((y) this.f9432d).f9425o;
                    this.f9429a = 1;
                    if (function3.r(eVar, p2Var, this) == coroutineSingletons) {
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
            public final Object invoke(p2<T> p2Var, Continuation<? super Unit> continuation) {
                return ((a) create(p2Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(y<T> yVar, Function3<? super androidx.compose.foundation.gestures.a, ? super p2<T>, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super b> continuation) {
            super(1, continuation);
            this.f9427b = yVar;
            this.f9428c = function3;
        }

        public static p2 j(y yVar) {
            return yVar.t();
        }

        private static final p2 n(y yVar) {
            return yVar.t();
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new b(this.f9427b, this.f9428c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f9426a;
            if (i10 == 0) {
                ResultKt.n(obj);
                final y<T> yVar = this.f9427b;
                Function0 function0 = new Function0() { // from class: androidx.compose.foundation.gestures.z
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return yVar.t();
                    }
                };
                a aVar = new a(this.f9428c, yVar, null);
                this.f9426a = 1;
                if (k.T(function0, aVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            T tB = this.f9427b.t().b(this.f9427b.A());
            if (tB != null) {
                if (Math.abs(this.f9427b.A() - this.f9427b.t().c(tB)) < 0.5f && this.f9427b.u().invoke(tB).booleanValue()) {
                    this.f9427b.Y(tB);
                    this.f9427b.S(tB);
                }
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((b) create(continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableState", f = "AnchoredDraggable.kt", i = {}, l = {1204}, m = "anchoredDrag", n = {}, s = {}, v = 1)
    static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f9433a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ y<T> f9434b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f9435c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(y<T> yVar, Continuation<? super c> continuation) {
            super(continuation);
            this.f9434b = yVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f9433a = obj;
            this.f9435c |= Integer.MIN_VALUE;
            return this.f9434b.m(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$4", f = "AnchoredDraggable.kt", i = {}, l = {1206}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f9436a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ y<T> f9437b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ T f9438c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function4<androidx.compose.foundation.gestures.a, p2<T>, T, Continuation<? super Unit>, Object> f9439d;

        /* JADX INFO: compiled from: AnchoredDraggable.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u0018\u0010\u0003\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lkotlin/Pair;", "Landroidx/compose/foundation/gestures/p2;", "<destruct>", "", "<anonymous>", "(Lkotlin/Pair;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$4$2", f = "AnchoredDraggable.kt", i = {}, l = {1208}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<Pair<? extends p2<T>, ? extends T>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f9440a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f9441b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function4<androidx.compose.foundation.gestures.a, p2<T>, T, Continuation<? super Unit>, Object> f9442c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ y<T> f9443d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(Function4<? super androidx.compose.foundation.gestures.a, ? super p2<T>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function4, y<T> yVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f9442c = function4;
                this.f9443d = yVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f9442c, this.f9443d, continuation);
                aVar.f9441b = obj;
                return aVar;
            }

            /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to androidx.compose.foundation.gestures.y$d$a for r5v1 'this'  java.lang.Object
                	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
                	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
                	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
                	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
                	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
                */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                /*
                    r5 = this;
                    kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                    int r1 = r5.f9440a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    kotlin.ResultKt.n(r6)
                    goto L37
                Ld:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r0)
                    throw r6
                L15:
                    kotlin.ResultKt.n(r6)
                    java.lang.Object r6 = r5.f9441b
                    kotlin.Pair r6 = (kotlin.Pair) r6
                    java.lang.Object r1 = r6.a()
                    androidx.compose.foundation.gestures.p2 r1 = (androidx.compose.foundation.gestures.p2) r1
                    java.lang.Object r6 = r6.b()
                    kotlin.jvm.functions.Function4<androidx.compose.foundation.gestures.a, androidx.compose.foundation.gestures.p2<T>, T, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r3 = r5.f9442c
                    androidx.compose.foundation.gestures.y<T> r4 = r5.f9443d
                    androidx.compose.foundation.gestures.y$e r4 = androidx.compose.foundation.gestures.y.f(r4)
                    r5.f9440a = r2
                    java.lang.Object r6 = r3.H(r4, r1, r6, r5)
                    if (r6 != r0) goto L37
                    return r0
                L37:
                    kotlin.Unit r6 = kotlin.Unit.f107790a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.y.d.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(Pair<? extends p2<T>, ? extends T> pair, Continuation<? super Unit> continuation) {
                return ((a) create(pair, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(y<T> yVar, T t10, Function4<? super androidx.compose.foundation.gestures.a, ? super p2<T>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function4, Continuation<? super d> continuation) {
            super(1, continuation);
            this.f9437b = yVar;
            this.f9438c = t10;
            this.f9439d = function4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Pair n(y yVar) {
            return new Pair(yVar.t(), yVar.H());
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new d(this.f9437b, this.f9438c, this.f9439d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f9436a;
            if (i10 == 0) {
                ResultKt.n(obj);
                this.f9437b.U(this.f9438c);
                final y<T> yVar = this.f9437b;
                Function0 function0 = new Function0() { // from class: androidx.compose.foundation.gestures.a0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return y.d.n(yVar);
                    }
                };
                a aVar = new a(this.f9439d, yVar, null);
                this.f9436a = 1;
                if (k.T(function0, aVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            if (this.f9437b.u().invoke(this.f9438c).booleanValue()) {
                ((y) this.f9437b).f9425o.a(this.f9437b.t().c(this.f9438c), this.f9437b.z());
                this.f9437b.Y(this.f9438c);
                this.f9437b.S(this.f9438c);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((d) create(continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0015*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\f\u0010\u000bR$\u0010\u0012\u001a\u0004\u0018\u00018\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0016\u001a\u0004\u0018\u00018\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\"\u0010\u001c\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"androidx/compose/foundation/gestures/y$e", "Landroidx/compose/foundation/gestures/a;", "", "newOffset", "lastKnownVelocity", "", "a", "(FF)V", "", "isMovingForward", "j", "(Z)V", "i", "Ljava/lang/Object;", "d", "()Ljava/lang/Object;", "g", "(Ljava/lang/Object;)V", "leftBound", "b", "e", "h", "rightBound", "c", "F", "()F", "f", "(F)V", "distance", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e implements androidx.compose.foundation.gestures.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private T f9444a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private T f9445b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f9446c = Float.NaN;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ y<T> f9447d;

        e(y<T> yVar) {
            this.f9447d = yVar;
        }

        @Override // androidx.compose.foundation.gestures.a
        public void a(float f10, float f11) {
            float fA = this.f9447d.A();
            this.f9447d.W(f10);
            this.f9447d.V(f11);
            if (Float.isNaN(fA)) {
                return;
            }
            j(f10 >= fA);
        }

        public final float c() {
            return this.f9446c;
        }

        public final T d() {
            return this.f9444a;
        }

        public final T e() {
            return this.f9445b;
        }

        public final void f(float f10) {
            this.f9446c = f10;
        }

        public final void g(T t10) {
            this.f9444a = t10;
        }

        public final void h(T t10) {
            this.f9445b = t10;
        }

        public final void i(boolean z10) {
            if (this.f9447d.A() == this.f9447d.t().c(this.f9447d.v())) {
                T tA = this.f9447d.t().a(this.f9447d.A() + (z10 ? 1.0f : -1.0f), z10);
                if (tA == null) {
                    tA = this.f9447d.v();
                }
                if (z10) {
                    this.f9444a = this.f9447d.v();
                    this.f9445b = tA;
                } else {
                    this.f9444a = tA;
                    this.f9445b = this.f9447d.v();
                }
            } else {
                T tA2 = this.f9447d.t().a(this.f9447d.A(), false);
                if (tA2 == null) {
                    tA2 = this.f9447d.v();
                }
                T tA3 = this.f9447d.t().a(this.f9447d.A(), true);
                if (tA3 == null) {
                    tA3 = this.f9447d.v();
                }
                this.f9444a = tA2;
                this.f9445b = tA3;
            }
            p2<T> p2VarT = this.f9447d.t();
            T t10 = this.f9444a;
            Intrinsics.m(t10);
            float fC = p2VarT.c(t10);
            p2<T> p2VarT2 = this.f9447d.t();
            T t11 = this.f9445b;
            Intrinsics.m(t11);
            this.f9446c = Math.abs(fC - p2VarT2.c(t11));
        }

        public final void j(boolean z10) {
            i(z10);
            if (Math.abs(this.f9447d.A() - this.f9447d.t().c(this.f9447d.v())) >= this.f9446c / 2.0f) {
                T tV = z10 ? this.f9445b : this.f9444a;
                if (tV == null) {
                    tV = this.f9447d.v();
                }
                if (((Boolean) this.f9447d.u().invoke(tV)).booleanValue()) {
                    this.f9447d.S(tV);
                }
            }
        }
    }

    public y(T t10) {
        this.f9411a = new p();
        this.f9416f = new androidx.compose.foundation.a5();
        this.f9417g = y8.g(t10, null, 2, null);
        this.f9418h = y8.g(t10, null, 2, null);
        this.f9419i = t8.e(new Function0() { // from class: androidx.compose.foundation.gestures.q
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return y.d0(this.f8975a);
            }
        });
        this.f9420j = androidx.compose.runtime.a6.b(Float.NaN);
        this.f9421k = t8.d(t8.A(), new Function0() { // from class: androidx.compose.foundation.gestures.r
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(y.O(this.f9007a));
            }
        });
        this.f9422l = androidx.compose.runtime.a6.b(0.0f);
        this.f9423m = y8.g(null, null, 2, null);
        this.f9424n = y8.g(k.Q(), null, 2, null);
        this.f9425o = new e(this);
    }

    @Deprecated(message = "Use the progress function to query the progress between two specified anchors.", replaceWith = @ReplaceWith(expression = "progress(state.settledValue, state.targetValue)", imports = {}))
    public static /* synthetic */ void D() {
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "This constructor of AnchoredDraggableState has been deprecated. Please pass thresholds and animation specs to AnchoredDraggableDefaults.flingBehavior(..) instead, which can be passed to Modifier.anchoredDraggable.")
    public static /* synthetic */ void G() {
    }

    public static /* synthetic */ void J() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final float O(y yVar) {
        float fC = yVar.t().c(yVar.f9418h.getValue());
        float fC2 = yVar.t().c(yVar.f9419i.getValue()) - fC;
        float fAbs = Math.abs(fC2);
        if (Float.isNaN(fAbs) || fAbs <= 1.0E-6f) {
            return 1.0f;
        }
        float fP = (yVar.P() - fC) / fC2;
        if (fP < 1.0E-6f) {
            return 0.0f;
        }
        if (fP > 0.999999f) {
            return 1.0f;
        }
        return fP;
    }

    private final void Q(p2<T> p2Var) {
        this.f9424n.setValue(p2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void S(T t10) {
        this.f9417g.setValue(t10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void U(T t10) {
        this.f9423m.setValue(t10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void V(float f10) {
        this.f9422l.A(f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void W(float f10) {
        this.f9420j.A(f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Y(T t10) {
        this.f9418h.setValue(t10);
    }

    public static /* synthetic */ boolean b(Object obj) {
        return true;
    }

    public static /* synthetic */ boolean c(Object obj) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object d0(y yVar) {
        T value = yVar.f9423m.getValue();
        return value == null ? yVar.p(yVar.f9420j.d()) : value;
    }

    private static final boolean e(Object obj) {
        return true;
    }

    private final boolean e0(T t10) {
        androidx.compose.foundation.a5 a5Var = this.f9416f;
        boolean zH = a5Var.h();
        if (!zH) {
            return zH;
        }
        try {
            e eVar = this.f9425o;
            float fC = t().c(t10);
            if (!Float.isNaN(fC)) {
                androidx.compose.foundation.gestures.a.b(eVar, fC, 0.0f, 2, null);
                U(null);
            }
            S(t10);
            Y(t10);
            a5Var.k();
            return zH;
        } catch (Throwable th) {
            a5Var.k();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void g0(y yVar, p2 p2Var, Object obj, int i10, Object obj2) {
        if ((i10 & 2) != 0 && (Float.isNaN(yVar.f9420j.d()) || (obj = p2Var.b(yVar.f9420j.d())) == null)) {
            obj = yVar.f9419i.getValue();
        }
        yVar.f0(p2Var, obj);
    }

    public static /* synthetic */ Object n(y yVar, androidx.compose.foundation.z4 z4Var, Function3 function3, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z4Var = androidx.compose.foundation.z4.Default;
        }
        return yVar.l(z4Var, function3, continuation);
    }

    public static /* synthetic */ Object o(y yVar, Object obj, androidx.compose.foundation.z4 z4Var, Function4 function4, Continuation continuation, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            z4Var = androidx.compose.foundation.z4.Default;
        }
        return yVar.m(obj, z4Var, function4, continuation);
    }

    private final T p(float f10) {
        if (androidx.compose.foundation.k2.f9697i) {
            return q(f10);
        }
        if (Float.isNaN(f10)) {
            return this.f9417g.getValue();
        }
        T tB = t().b(f10);
        return tB == null ? this.f9417g.getValue() : tB;
    }

    private final T q(float f10) {
        if (Float.isNaN(f10)) {
            return this.f9417g.getValue();
        }
        float fC = t().c(this.f9417g.getValue());
        if (Float.isNaN(fC) || f10 == fC) {
            return this.f9417g.getValue();
        }
        T tB = t().b(f10);
        return tB == null ? this.f9417g.getValue() : tB;
    }

    private static final boolean r(Object obj) {
        return true;
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "This constructor of AnchoredDraggableState has been deprecated. Please pass thresholds and animation specs to AnchoredDraggableDefaults.flingBehavior(..) instead, which can be passed to Modifier.anchoredDraggable.")
    public static /* synthetic */ void x() {
    }

    private final T y() {
        return this.f9423m.getValue();
    }

    @d0.b
    public final float A() {
        return this.f9420j.d();
    }

    @qd.l
    public final Function1<Float, Float> B() {
        Function1 function1 = this.f9412b;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.S("positionalThreshold");
        throw null;
    }

    @androidx.annotation.x(from = 0.0d, to = 1.0d)
    @d0.b
    public final float C() {
        return ((Number) this.f9421k.getValue()).floatValue();
    }

    public final T E() {
        return this.f9418h.getValue();
    }

    @qd.l
    public final androidx.compose.animation.core.n<Float> F() {
        androidx.compose.animation.core.n<Float> nVar = this.f9414d;
        if (nVar != null) {
            return nVar;
        }
        Intrinsics.S("snapAnimationSpec");
        throw null;
    }

    public final T H() {
        return (T) this.f9419i.getValue();
    }

    public final boolean I() {
        return (this.f9412b == null || this.f9413c == null || this.f9414d == null || this.f9415e == null) ? false : true;
    }

    @qd.l
    public final Function0<Float> K() {
        Function0<Float> function0 = this.f9413c;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.S("velocityThreshold");
        throw null;
    }

    public final boolean L() {
        return this.f9423m.getValue() != null;
    }

    public final float M(float f10) {
        return RangesKt.H((Float.isNaN(this.f9420j.d()) ? 0.0f : this.f9420j.d()) + f10, t().h(), t().f());
    }

    @androidx.annotation.x(from = 0.0d, to = 1.0d)
    @d0.b
    public final float N(T t10, T t11) {
        float fC = t().c(t10);
        float fC2 = t().c(t11);
        float fH = (RangesKt.H(this.f9420j.d(), Math.min(fC, fC2), Math.max(fC, fC2)) - fC) / (fC2 - fC);
        if (Float.isNaN(fH)) {
            return 1.0f;
        }
        if (fH < 1.0E-6f) {
            return 0.0f;
        }
        if (fH > 0.999999f) {
            return 1.0f;
        }
        return Math.abs(fH);
    }

    @d0.b
    public final float P() {
        if (Float.isNaN(this.f9420j.d())) {
            androidx.compose.foundation.internal.g.i("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
        }
        return this.f9420j.d();
    }

    public final void R(@qd.l Function1<? super T, Boolean> function1) {
        this.f9411a = function1;
    }

    public final void T(@qd.l androidx.compose.animation.core.g0<Float> g0Var) {
        this.f9415e = g0Var;
    }

    public final void X(@qd.l Function1<? super Float, Float> function1) {
        this.f9412b = function1;
    }

    public final void Z(@qd.l androidx.compose.animation.core.n<Float> nVar) {
        this.f9414d = nVar;
    }

    public final void a0(@qd.l Function0<Float> function0) {
        this.f9413c = function0;
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "settle does not accept a velocity anymore. Please use FlingBehavior#performFling instead. See AnchoredDraggableSample.kt for example usages.")
    @qd.m
    public final Object b0(float f10, @qd.l Continuation<? super Float> continuation) {
        if (!I()) {
            androidx.compose.foundation.internal.g.g("AnchoredDraggableState was configured through a constructor without providing positional and velocity threshold. This overload of settle has been deprecated. Please refer to AnchoredDraggableState#settle(animationSpec) for more information.");
        }
        T value = this.f9417g.getValue();
        Object objO = k.O(t(), P(), f10, B(), K());
        return this.f9411a.invoke(objO).booleanValue() ? k.M(this, objO, f10, null, null, continuation, 12, null) : k.M(this, value, f10, null, null, continuation, 12, null);
    }

    @qd.m
    public final Object c0(@qd.l androidx.compose.animation.core.n<Float> nVar, @qd.l Continuation<? super Unit> continuation) {
        T value = this.f9417g.getValue();
        T tB = t().b(P());
        if (tB == null || !this.f9411a.invoke(tB).booleanValue()) {
            Object objI = k.I(this, value, nVar, continuation);
            return objI == CoroutineSingletons.COROUTINE_SUSPENDED ? objI : Unit.f107790a;
        }
        Object objI2 = k.I(this, tB, nVar, continuation);
        return objI2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objI2 : Unit.f107790a;
    }

    public final void f0(@qd.l p2<T> p2Var, T t10) {
        if (Intrinsics.g(t(), p2Var)) {
            return;
        }
        Q(p2Var);
        if (e0(t10)) {
            return;
        }
        U(t10);
    }

    @qd.m
    public final Object l(@qd.l androidx.compose.foundation.z4 z4Var, @qd.l Function3<? super androidx.compose.foundation.gestures.a, ? super p2<T>, ? super Continuation<? super Unit>, ? extends Object> function3, @qd.l Continuation<? super Unit> continuation) {
        Object objD = this.f9416f.d(z4Var, new b(this, function3, null), continuation);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(T t10, @qd.l androidx.compose.foundation.z4 z4Var, @qd.l Function4<? super androidx.compose.foundation.gestures.a, ? super p2<T>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function4, @qd.l Continuation<? super Unit> continuation) {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i10 = cVar.f9435c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f9435c = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(this, continuation);
            }
        }
        Object obj = cVar.f9433a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = cVar.f9435c;
        try {
            if (i11 == 0) {
                ResultKt.n(obj);
                if (!t().d(t10)) {
                    if (this.f9411a.invoke(t10).booleanValue()) {
                        Y(t10);
                        S(t10);
                    }
                    return Unit.f107790a;
                }
                androidx.compose.foundation.a5 a5Var = this.f9416f;
                d dVar = new d(this, t10, function4, null);
                cVar.f9435c = 1;
                if (a5Var.d(z4Var, dVar, cVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        } finally {
            U(null);
        }
    }

    public final float s(float f10) {
        float fM = M(f10);
        float fP = fM - P();
        androidx.compose.foundation.gestures.a.b(this.f9425o, fM, 0.0f, 2, null);
        return fP;
    }

    @qd.l
    public final p2<T> t() {
        return (p2) this.f9424n.getValue();
    }

    @qd.l
    public final Function1<T, Boolean> u() {
        return this.f9411a;
    }

    public final T v() {
        return this.f9417g.getValue();
    }

    @qd.l
    public final androidx.compose.animation.core.g0<Float> w() {
        androidx.compose.animation.core.g0<Float> g0Var = this.f9415e;
        if (g0Var != null) {
            return g0Var;
        }
        Intrinsics.S("decayAnimationSpec");
        throw null;
    }

    public final float z() {
        return this.f9422l.d();
    }

    public y(T t10, @qd.l p2<T> p2Var) {
        this(t10);
        Q(p2Var);
        e0(t10);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "confirmValueChange is deprecated without replacement. Rather than relying on a callback to veto state changes, the anchor set should not include disallowed anchors. See androidx.compose.foundation.samples.AnchoredDraggableDynamicAnchorsSample for an example of using dynamic anchors over confirmValueChange.")
    public y(T t10, @qd.l Function1<? super T, Boolean> function1) {
        this(t10);
        this.f9411a = function1;
    }

    public /* synthetic */ y(Object obj, p2 p2Var, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, p2Var, (i10 & 4) != 0 ? new p() : function1);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "confirmValueChange is deprecated without replacement. Rather than relying on a callback to veto state changes, the anchor set should not include disallowed anchors. See androidx.compose.foundation.samples.AnchoredDraggableDynamicAnchorsSample for an example of using dynamic anchors over confirmValueChange.")
    public y(T t10, @qd.l p2<T> p2Var, @qd.l Function1<? super T, Boolean> function1) {
        this(t10, function1);
        Q(p2Var);
        e0(t10);
    }
}