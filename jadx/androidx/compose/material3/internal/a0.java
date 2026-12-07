package androidx.compose.material3.internal;

import androidx.compose.foundation.z4;
import androidx.compose.material3.internal.a0;
import androidx.compose.runtime.a6;
import androidx.compose.runtime.a9;
import androidx.compose.runtime.b5;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.t8;
import androidx.compose.runtime.y8;
import kotlin.Metadata;
import kotlin.Pair;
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
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b-\b\u0001\u0018\u0000 u*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u00019By\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\n\u0012\u0012\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\f0\n\u0012#\b\u0002\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\u0004\b\u0011\u0010\u0012B\u0089\u0001\b\u0016\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013\u0012!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\n\u0012\u0012\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\f0\n\u0012#\b\u0002\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\u0004\b\u0011\u0010\u0015J'\u0010\u0019\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00028\u00002\u0006\u0010\u0018\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u0005¢\u0006\u0004\b \u0010!J%\u0010%\u001a\u00020$2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000\u00132\b\b\u0002\u0010#\u001a\u00028\u0000¢\u0006\u0004\b%\u0010&J\u0018\u0010'\u001a\u00020$2\u0006\u0010\u0018\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b'\u0010(J^\u00100\u001a\u00020$2\b\b\u0002\u0010*\u001a\u00020)2B\u0010/\u001a>\b\u0001\u0012\u0004\u0012\u00020,\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u0013¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0-\u0012\u0006\u0012\u0004\u0018\u00010\u00020+¢\u0006\u0002\b.H\u0086@¢\u0006\u0004\b0\u00101J{\u00103\u001a\u00020$2\u0006\u0010\u001d\u001a\u00028\u00002\b\b\u0002\u0010*\u001a\u00020)2W\u0010/\u001aS\b\u0001\u0012\u0004\u0012\u00020,\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u0013¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u001d\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0-\u0012\u0006\u0012\u0004\u0018\u00010\u000202¢\u0006\u0002\b.H\u0086@¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u00020\u00052\u0006\u00105\u001a\u00020\u0005H\u0000¢\u0006\u0004\b6\u00107J\u0015\u00108\u001a\u00020\u00052\u0006\u00105\u001a\u00020\u0005¢\u0006\u0004\b8\u00107R5\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R#\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\f0\n8\u0006¢\u0006\f\n\u0004\bA\u0010>\u001a\u0004\bB\u0010@R5\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\bC\u0010:\u001a\u0004\bD\u0010<R\u0014\u0010H\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u001a\u0010N\u001a\u00020I8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR+\u0010\u0017\u001a\u00028\u00002\u0006\u0010O\u001a\u00028\u00008F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\u001b\u0010\u001d\u001a\u00028\u00008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010SR\u001b\u0010[\u001a\u00028\u00008@X\u0080\u0084\u0002¢\u0006\f\n\u0004\bY\u0010W\u001a\u0004\bZ\u0010SR+\u0010\u0016\u001a\u00020\u00052\u0006\u0010O\u001a\u00020\u00058F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010!\"\u0004\b_\u0010`R\u001b\u0010c\u001a\u00020\u00058GX\u0086\u0084\u0002¢\u0006\f\n\u0004\ba\u0010W\u001a\u0004\bb\u0010!R+\u0010g\u001a\u00020\u00052\u0006\u0010O\u001a\u00020\u00058F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bd\u0010]\u001a\u0004\be\u0010!\"\u0004\bf\u0010`R/\u0010j\u001a\u0004\u0018\u00018\u00002\b\u0010O\u001a\u0004\u0018\u00018\u00008B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b0\u0010Q\u001a\u0004\bh\u0010S\"\u0004\bi\u0010UR7\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00132\f\u0010O\u001a\b\u0012\u0004\u0012\u00028\u00000\u00138F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b3\u0010Q\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\u0014\u0010q\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010pR\u0011\u0010t\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\br\u0010s¨\u0006v"}, d2 = {"Landroidx/compose/material3/internal/a0;", "T", "", "initialValue", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "totalDistance", "positionalThreshold", "Lkotlin/Function0;", "velocityThreshold", "Landroidx/compose/animation/core/n;", "animationSpec", "newValue", "", "confirmValueChange", "<init>", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/material3/internal/z1;", "anchors", "(Ljava/lang/Object;Landroidx/compose/material3/internal/z1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "offset", "currentValue", "velocity", "r", "(FLjava/lang/Object;F)Ljava/lang/Object;", "s", "(FLjava/lang/Object;)Ljava/lang/Object;", "targetValue", "S", "(Ljava/lang/Object;)Z", "K", "()F", "newAnchors", "newTarget", "", "U", "(Landroidx/compose/material3/internal/z1;Ljava/lang/Object;)V", "Q", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/z4;", "dragPriority", "Lkotlin/Function3;", "Landroidx/compose/material3/internal/q;", "Lkotlin/coroutines/Continuation;", "Lkotlin/ExtensionFunctionType;", "block", "m", "(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function4;", "n", "(Ljava/lang/Object;Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delta", "I", "(F)F", "t", "a", "Lkotlin/jvm/functions/Function1;", "D", "()Lkotlin/jvm/functions/Function1;", "b", "Lkotlin/jvm/functions/Function0;", "G", "()Lkotlin/jvm/functions/Function0;", "c", "v", "d", "x", "Landroidx/compose/material3/internal/s2;", "e", "Landroidx/compose/material3/internal/s2;", "dragMutex", "Landroidx/compose/foundation/gestures/x2;", "f", "Landroidx/compose/foundation/gestures/x2;", "A", "()Landroidx/compose/foundation/gestures/x2;", "draggableState", "<set-?>", "g", "Landroidx/compose/runtime/e5;", "y", "()Ljava/lang/Object;", "M", "(Ljava/lang/Object;)V", "h", "Landroidx/compose/runtime/d9;", "F", "i", "w", "closestValue", "j", "Landroidx/compose/runtime/b5;", "C", "P", "(F)V", "k", "E", "progress", "l", "B", "O", "lastVelocity", "z", "N", "dragTarget", "u", "()Landroidx/compose/material3/internal/z1;", "L", "(Landroidx/compose/material3/internal/z1;)V", "o", "Landroidx/compose/material3/internal/q;", "anchoredDragScope", "H", "()Z", "isAnimationRunning", "p", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnchoredDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/material3/internal/AnchoredDraggableState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n*L\n1#1,868:1\n85#2:869\n117#2,2:870\n85#2:872\n85#2:873\n85#2:877\n85#2:881\n117#2,2:882\n85#2:884\n117#2,2:885\n81#3:874\n114#3,2:875\n81#3:878\n114#3,2:879\n*S KotlinDebug\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/material3/internal/AnchoredDraggableState\n*L\n287#1:869\n287#1:870,2\n295#1:872\n310#1:873\n355#1:877\n374#1:881\n374#1:882,2\n376#1:884\n376#1:885,2\n328#1:874\n328#1:875,2\n371#1:878\n371#1:879,2\n*E\n"})
public final class a0<T> {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    public static final a f22981p = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f22982q = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Function1<Float, Float> f22983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function0<Float> f22984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Function0<androidx.compose.animation.core.n<Float>> f22985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Function1<T, Boolean> f22986d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final s2 f22987e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.gestures.x2 f22988f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final e5 f22989g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final d9 f22990h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final d9 f22991i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final b5 f22992j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final d9 f22993k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final b5 f22994l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final e5 f22995m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private final e5 f22996n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private final q f22997o;

    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0082\u0001\u0010\u0013\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0012\u0012\u0004\u0012\u00028\u00010\u0011\"\b\b\u0001\u0010\u0004*\u00020\u00012\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\n0\t2!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00070\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/compose/material3/internal/a0$a;", "", "<init>", "()V", "T", "Lkotlin/Function0;", "Landroidx/compose/animation/core/n;", "", "animationSpec", "Lkotlin/Function1;", "", "confirmValueChange", "Lkotlin/ParameterName;", "name", "distance", "positionalThreshold", "velocityThreshold", "Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/material3/internal/a0;", "c", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/saveable/d0;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public static Object a(androidx.compose.runtime.saveable.h0 h0Var, a0 a0Var) {
            return a0Var.y();
        }

        public static a0 b(Function1 function1, Function0 function0, Function0 function02, Function1 function12, Object obj) {
            return new a0(obj, function1, function0, function02, function12);
        }

        private static final Object d(androidx.compose.runtime.saveable.h0 h0Var, a0 a0Var) {
            return a0Var.y();
        }

        private static final a0 e(Function1 function1, Function0 function0, Function0 function02, Function1 function12, Object obj) {
            return new a0(obj, function1, function0, function02, function12);
        }

        @qd.l
        public final <T> androidx.compose.runtime.saveable.d0<a0<T>, T> c(@qd.l final Function0<? extends androidx.compose.animation.core.n<Float>> function0, @qd.l final Function1<? super T, Boolean> function1, @qd.l final Function1<? super Float, Float> function12, @qd.l final Function0<Float> function02) {
            return androidx.compose.runtime.saveable.g0.e(new y(), new Function1() { // from class: androidx.compose.material3.internal.z
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return new a0(obj, function12, function02, function0, function1);
                }
            });
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material3.internal.AnchoredDraggableState", f = "AnchoredDraggable.kt", i = {}, l = {517}, m = "anchoredDrag", n = {}, s = {})
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f22998a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a0<T> f22999b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f23000c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(a0<T> a0Var, Continuation<? super b> continuation) {
            super(continuation);
            this.f22999b = a0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f22998a = obj;
            this.f23000c |= Integer.MIN_VALUE;
            return this.f22999b.m(null, null, this);
        }
    }

    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$2", f = "AnchoredDraggable.kt", i = {}, l = {518}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f23001a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a0<T> f23002b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function3<q, z1<T>, Continuation<? super Unit>, Object> f23003c;

        /* JADX INFO: compiled from: AnchoredDraggable.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Landroidx/compose/material3/internal/z1;", "latestAnchors", "", "<anonymous>", "(Landroidx/compose/material3/internal/z1;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$2$2", f = "AnchoredDraggable.kt", i = {}, l = {519}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<z1<T>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f23004a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f23005b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function3<q, z1<T>, Continuation<? super Unit>, Object> f23006c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ a0<T> f23007d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(Function3<? super q, ? super z1<T>, ? super Continuation<? super Unit>, ? extends Object> function3, a0<T> a0Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f23006c = function3;
                this.f23007d = a0Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f23006c, this.f23007d, continuation);
                aVar.f23005b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f23004a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    z1<T> z1Var = (z1) this.f23005b;
                    Function3<q, z1<T>, Continuation<? super Unit>, Object> function3 = this.f23006c;
                    q qVar = ((a0) this.f23007d).f22997o;
                    this.f23004a = 1;
                    if (function3.r(qVar, z1Var, this) == coroutineSingletons) {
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
            public final Object invoke(z1<T> z1Var, Continuation<? super Unit> continuation) {
                return ((a) create(z1Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(a0<T> a0Var, Function3<? super q, ? super z1<T>, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super c> continuation) {
            super(1, continuation);
            this.f23002b = a0Var;
            this.f23003c = function3;
        }

        public static z1 j(a0 a0Var) {
            return a0Var.u();
        }

        private static final z1 n(a0 a0Var) {
            return a0Var.u();
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new c(this.f23002b, this.f23003c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f23001a;
            if (i10 == 0) {
                ResultKt.n(obj);
                final a0<T> a0Var = this.f23002b;
                Function0 function0 = new Function0() { // from class: androidx.compose.material3.internal.b0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return a0Var.u();
                    }
                };
                a aVar = new a(this.f23003c, a0Var, null);
                this.f23001a = 1;
                if (s.j(function0, aVar, this) == coroutineSingletons) {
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

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((c) create(continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material3.internal.AnchoredDraggableState", f = "AnchoredDraggable.kt", i = {}, l = {564}, m = "anchoredDrag", n = {}, s = {})
    static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f23008a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a0<T> f23009b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f23010c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(a0<T> a0Var, Continuation<? super d> continuation) {
            super(continuation);
            this.f23009b = a0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f23008a = obj;
            this.f23010c |= Integer.MIN_VALUE;
            return this.f23009b.n(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$4", f = "AnchoredDraggable.kt", i = {}, l = {566}, m = "invokeSuspend", n = {}, s = {})
    static final class e extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f23011a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a0<T> f23012b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ T f23013c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function4<q, z1<T>, T, Continuation<? super Unit>, Object> f23014d;

        /* JADX INFO: compiled from: AnchoredDraggable.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u0018\u0010\u0003\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lkotlin/Pair;", "Landroidx/compose/material3/internal/z1;", "<destruct>", "", "<anonymous>", "(Lkotlin/Pair;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.internal.AnchoredDraggableState$anchoredDrag$4$2", f = "AnchoredDraggable.kt", i = {}, l = {568}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<Pair<? extends z1<T>, ? extends T>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f23015a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f23016b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function4<q, z1<T>, T, Continuation<? super Unit>, Object> f23017c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ a0<T> f23018d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(Function4<? super q, ? super z1<T>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function4, a0<T> a0Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f23017c = function4;
                this.f23018d = a0Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f23017c, this.f23018d, continuation);
                aVar.f23016b = obj;
                return aVar;
            }

            /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to androidx.compose.material3.internal.a0$e$a for r5v1 'this'  java.lang.Object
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
                    int r1 = r5.f23015a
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
                    java.lang.Object r6 = r5.f23016b
                    kotlin.Pair r6 = (kotlin.Pair) r6
                    java.lang.Object r1 = r6.a()
                    androidx.compose.material3.internal.z1 r1 = (androidx.compose.material3.internal.z1) r1
                    java.lang.Object r6 = r6.b()
                    kotlin.jvm.functions.Function4<androidx.compose.material3.internal.q, androidx.compose.material3.internal.z1<T>, T, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r3 = r5.f23017c
                    androidx.compose.material3.internal.a0<T> r4 = r5.f23018d
                    androidx.compose.material3.internal.q r4 = androidx.compose.material3.internal.a0.i(r4)
                    r5.f23015a = r2
                    java.lang.Object r6 = r3.H(r4, r1, r6, r5)
                    if (r6 != r0) goto L37
                    return r0
                L37:
                    kotlin.Unit r6 = kotlin.Unit.f107790a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.internal.a0.e.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(Pair<? extends z1<T>, ? extends T> pair, Continuation<? super Unit> continuation) {
                return ((a) create(pair, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(a0<T> a0Var, T t10, Function4<? super q, ? super z1<T>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function4, Continuation<? super e> continuation) {
            super(1, continuation);
            this.f23012b = a0Var;
            this.f23013c = t10;
            this.f23014d = function4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Pair n(a0 a0Var) {
            return new Pair(a0Var.u(), a0Var.F());
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new e(this.f23012b, this.f23013c, this.f23014d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f23011a;
            if (i10 == 0) {
                ResultKt.n(obj);
                this.f23012b.N(this.f23013c);
                final a0<T> a0Var = this.f23012b;
                Function0 function0 = new Function0() { // from class: androidx.compose.material3.internal.c0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return a0.e.n(a0Var);
                    }
                };
                a aVar = new a(this.f23014d, a0Var, null);
                this.f23011a = 1;
                if (s.j(function0, aVar, this) == coroutineSingletons) {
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

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((e) create(continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"androidx/compose/material3/internal/a0$f", "Landroidx/compose/material3/internal/q;", "", "newOffset", "lastKnownVelocity", "", "a", "(FF)V", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class f implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a0<T> f23019a;

        f(a0<T> a0Var) {
            this.f23019a = a0Var;
        }

        @Override // androidx.compose.material3.internal.q
        public void a(float f10, float f11) {
            this.f23019a.P(f10);
            this.f23019a.O(f11);
        }
    }

    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\b\u0004*\u0002\u0000\u0011\b\n\u0018\u00002\u00020\u0001JA\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022'\u0010\n\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0004¢\u0006\u0002\b\tH\u0096@¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012¨\u0006\u0014"}, d2 = {"androidx/compose/material3/internal/a0$g", "Landroidx/compose/foundation/gestures/x2;", "Landroidx/compose/foundation/z4;", "dragPriority", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/f2;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "a", "(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "delta", "b", "(F)V", "androidx/compose/material3/internal/a0$g$b", "Landroidx/compose/material3/internal/a0$g$b;", "dragScope", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class g implements androidx.compose.foundation.gestures.x2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f23020a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a0<T> f23021b;

        /* JADX INFO: compiled from: AnchoredDraggable.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Landroidx/compose/material3/internal/q;", "Landroidx/compose/material3/internal/z1;", "it", "", "<anonymous>", "(Landroidx/compose/material3/internal/q;Landroidx/compose/material3/internal/z1;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.internal.AnchoredDraggableState$draggableState$1$drag$2", f = "AnchoredDraggable.kt", i = {}, l = {277}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nAnchoredDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/material3/internal/AnchoredDraggableState$draggableState$1$drag$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,868:1\n1#2:869\n*E\n"})
        static final class a extends SuspendLambda implements Function3<q, z1<T>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f23022a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.foundation.gestures.f2, Continuation<? super Unit>, Object> f23024c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(Function2<? super androidx.compose.foundation.gestures.f2, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super a> continuation) {
                super(3, continuation);
                this.f23024c = function2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f23022a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    b bVar = g.this.f23020a;
                    Function2<androidx.compose.foundation.gestures.f2, Continuation<? super Unit>, Object> function2 = this.f23024c;
                    this.f23022a = 1;
                    if (function2.invoke(bVar, this) == coroutineSingletons) {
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

            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object r(q qVar, z1<T> z1Var, Continuation<? super Unit> continuation) {
                return g.this.new a(this.f23024c, continuation).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: AnchoredDraggable.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"androidx/compose/material3/internal/a0$g$b", "Landroidx/compose/foundation/gestures/f2;", "", "pixels", "", "a", "(F)V", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nAnchoredDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/material3/internal/AnchoredDraggableState$draggableState$1$dragScope$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,868:1\n1#2:869\n*E\n"})
        public static final class b implements androidx.compose.foundation.gestures.f2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ a0<T> f23025a;

            b(a0<T> a0Var) {
                this.f23025a = a0Var;
            }

            @Override // androidx.compose.foundation.gestures.f2
            public void a(float f10) {
                q.b(((a0) this.f23025a).f22997o, this.f23025a.I(f10), 0.0f, 2, null);
            }
        }

        g(a0<T> a0Var) {
            this.f23021b = a0Var;
            this.f23020a = new b(a0Var);
        }

        @Override // androidx.compose.foundation.gestures.x2
        public Object a(z4 z4Var, Function2<? super androidx.compose.foundation.gestures.f2, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
            Object objM = this.f23021b.m(z4Var, new a(function2, null), continuation);
            return objM == CoroutineSingletons.COROUTINE_SUSPENDED ? objM : Unit.f107790a;
        }

        @Override // androidx.compose.foundation.gestures.x2
        public void b(float f10) {
            this.f23021b.t(f10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a0(T t10, @qd.l Function1<? super Float, Float> function1, @qd.l Function0<Float> function0, @qd.l Function0<? extends androidx.compose.animation.core.n<Float>> function02, @qd.l Function1<? super T, Boolean> function12) {
        this.f22983a = function1;
        this.f22984b = function0;
        this.f22985c = function02;
        this.f22986d = function12;
        this.f22987e = new s2();
        this.f22988f = new g(this);
        this.f22989g = y8.g(t10, null, 2, null);
        this.f22990h = t8.e(new Function0() { // from class: androidx.compose.material3.internal.u
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return a0.R(this.f23498a);
            }
        });
        this.f22991i = t8.e(new Function0() { // from class: androidx.compose.material3.internal.v
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return a0.q(this.f23508a);
            }
        });
        this.f22992j = a6.b(Float.NaN);
        this.f22993k = t8.d(t8.A(), new Function0() { // from class: androidx.compose.material3.internal.w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(a0.J(this.f23544a));
            }
        });
        this.f22994l = a6.b(0.0f);
        this.f22995m = y8.g(null, null, 2, null);
        this.f22996n = y8.g(s.i(), null, 2, null);
        this.f22997o = new f(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final float J(a0 a0Var) {
        float fC = a0Var.u().c(a0Var.f22989g.getValue());
        float fC2 = a0Var.u().c(a0Var.f22991i.getValue()) - fC;
        float fAbs = Math.abs(fC2);
        if (Float.isNaN(fAbs) || fAbs <= 1.0E-6f) {
            return 1.0f;
        }
        float fK = (a0Var.K() - fC) / fC2;
        if (fK < 1.0E-6f) {
            return 0.0f;
        }
        if (fK > 0.999999f) {
            return 1.0f;
        }
        return fK;
    }

    private final void L(z1<T> z1Var) {
        this.f22996n.setValue(z1Var);
    }

    private final void M(T t10) {
        this.f22989g.setValue(t10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void N(T t10) {
        this.f22995m.setValue(t10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O(float f10) {
        this.f22994l.A(f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void P(float f10) {
        this.f22992j.A(f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object R(a0 a0Var) {
        T value = a0Var.f22995m.getValue();
        if (value != null) {
            return value;
        }
        float fD = a0Var.f22992j.d();
        return !Float.isNaN(fD) ? a0Var.r(fD, a0Var.f22989g.getValue(), 0.0f) : a0Var.f22989g.getValue();
    }

    private final boolean S(final T t10) {
        return this.f22987e.h(new Function0() { // from class: androidx.compose.material3.internal.x
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return a0.T(this.f23550a, t10);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit T(a0 a0Var, Object obj) {
        q qVar = a0Var.f22997o;
        float fC = a0Var.u().c(obj);
        if (!Float.isNaN(fC)) {
            q.b(qVar, fC, 0.0f, 2, null);
            a0Var.N(null);
        }
        a0Var.M(obj);
        return Unit.f107790a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void V(a0 a0Var, z1 z1Var, Object obj, int i10, Object obj2) {
        if ((i10 & 2) != 0 && (Float.isNaN(a0Var.f22992j.d()) || (obj = z1Var.b(a0Var.f22992j.d())) == null)) {
            obj = a0Var.f22990h.getValue();
        }
        a0Var.U(z1Var, obj);
    }

    public static /* synthetic */ boolean b(Object obj) {
        return true;
    }

    public static /* synthetic */ boolean d(Object obj) {
        return true;
    }

    private static final boolean g(Object obj) {
        return true;
    }

    private static final boolean h(Object obj) {
        return true;
    }

    public static /* synthetic */ Object o(a0 a0Var, z4 z4Var, Function3 function3, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z4Var = z4.Default;
        }
        return a0Var.m(z4Var, function3, continuation);
    }

    public static /* synthetic */ Object p(a0 a0Var, Object obj, z4 z4Var, Function4 function4, Continuation continuation, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            z4Var = z4.Default;
        }
        return a0Var.n(obj, z4Var, function4, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object q(a0 a0Var) {
        T value = a0Var.f22995m.getValue();
        if (value != null) {
            return value;
        }
        float fD = a0Var.f22992j.d();
        return !Float.isNaN(fD) ? a0Var.s(fD, a0Var.f22989g.getValue()) : a0Var.f22989g.getValue();
    }

    private final T r(float f10, T t10, float f11) {
        z1<T> z1VarU = u();
        float fC = z1VarU.c(t10);
        float fFloatValue = this.f22984b.invoke().floatValue();
        if (fC != f10 && !Float.isNaN(fC)) {
            if (fC < f10) {
                if (f11 >= fFloatValue) {
                    T tA = z1VarU.a(f10, true);
                    Intrinsics.m(tA);
                    return tA;
                }
                T tA2 = z1VarU.a(f10, true);
                Intrinsics.m(tA2);
                if (f10 >= Math.abs(Math.abs(this.f22983a.invoke(Float.valueOf(Math.abs(z1VarU.c(tA2) - fC))).floatValue()) + fC)) {
                    return tA2;
                }
            } else {
                if (f11 <= (-fFloatValue)) {
                    T tA3 = z1VarU.a(f10, false);
                    Intrinsics.m(tA3);
                    return tA3;
                }
                T tA4 = z1VarU.a(f10, false);
                Intrinsics.m(tA4);
                float fAbs = Math.abs(fC - Math.abs(this.f22983a.invoke(Float.valueOf(Math.abs(fC - z1VarU.c(tA4)))).floatValue()));
                if (f10 >= 0.0f ? f10 <= fAbs : Math.abs(f10) >= fAbs) {
                    return tA4;
                }
            }
        }
        return t10;
    }

    private final T s(float f10, T t10) {
        z1<T> z1VarU = u();
        float fC = z1VarU.c(t10);
        if (fC != f10 && !Float.isNaN(fC)) {
            if (fC < f10) {
                T tA = z1VarU.a(f10, true);
                if (tA != null) {
                    return tA;
                }
            } else {
                T tA2 = z1VarU.a(f10, false);
                if (tA2 != null) {
                    return tA2;
                }
            }
        }
        return t10;
    }

    private final T z() {
        return this.f22995m.getValue();
    }

    @qd.l
    public final androidx.compose.foundation.gestures.x2 A() {
        return this.f22988f;
    }

    public final float B() {
        return this.f22994l.d();
    }

    public final float C() {
        return this.f22992j.d();
    }

    @qd.l
    public final Function1<Float, Float> D() {
        return this.f22983a;
    }

    @androidx.annotation.x(from = 0.0d, to = 1.0d)
    public final float E() {
        return ((Number) this.f22993k.getValue()).floatValue();
    }

    public final T F() {
        return (T) this.f22990h.getValue();
    }

    @qd.l
    public final Function0<Float> G() {
        return this.f22984b;
    }

    public final boolean H() {
        return this.f22995m.getValue() != null;
    }

    public final float I(float f10) {
        return RangesKt.H((Float.isNaN(this.f22992j.d()) ? 0.0f : this.f22992j.d()) + f10, u().e(), u().f());
    }

    public final float K() {
        if (Float.isNaN(this.f22992j.d())) {
            throw new IllegalStateException("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
        }
        return this.f22992j.d();
    }

    @qd.m
    public final Object Q(float f10, @qd.l Continuation<? super Unit> continuation) {
        T value = this.f22989g.getValue();
        T tR = r(K(), value, f10);
        if (this.f22986d.invoke(tR).booleanValue()) {
            Object objF = s.f(this, tR, f10, continuation);
            return objF == CoroutineSingletons.COROUTINE_SUSPENDED ? objF : Unit.f107790a;
        }
        Object objF2 = s.f(this, value, f10, continuation);
        return objF2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objF2 : Unit.f107790a;
    }

    public final void U(@qd.l z1<T> z1Var, T t10) {
        if (Intrinsics.g(u(), z1Var)) {
            return;
        }
        L(z1Var);
        if (S(t10)) {
            return;
        }
        N(t10);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(@qd.l z4 z4Var, @qd.l Function3<? super q, ? super z1<T>, ? super Continuation<? super Unit>, ? extends Object> function3, @qd.l Continuation<? super Unit> continuation) {
        b bVar;
        T tB;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f23000c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f23000c = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, continuation);
            }
        }
        Object obj = bVar.f22998a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar.f23000c;
        try {
            if (i11 == 0) {
                ResultKt.n(obj);
                s2 s2Var = this.f22987e;
                c cVar = new c(this, function3, null);
                bVar.f23000c = 1;
                if (s2Var.d(z4Var, cVar, bVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            if (tB != null && Math.abs(this.f22992j.d() - u().c(tB)) <= 0.5f && this.f22986d.invoke(tB).booleanValue()) {
                M(tB);
            }
            return Unit.f107790a;
        } finally {
            tB = u().b(this.f22992j.d());
            if (tB != null && Math.abs(this.f22992j.d() - u().c(tB)) <= 0.5f && this.f22986d.invoke(tB).booleanValue()) {
                M(tB);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(T t10, @qd.l z4 z4Var, @qd.l Function4<? super q, ? super z1<T>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function4, @qd.l Continuation<? super Unit> continuation) {
        d dVar;
        T tB;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i10 = dVar.f23010c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f23010c = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(this, continuation);
            }
        }
        Object obj = dVar.f23008a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = dVar.f23010c;
        try {
            if (i11 == 0) {
                ResultKt.n(obj);
                if (!u().d(t10)) {
                    M(t10);
                    return Unit.f107790a;
                }
                s2 s2Var = this.f22987e;
                e eVar = new e(this, t10, function4, null);
                dVar.f23010c = 1;
                if (s2Var.d(z4Var, eVar, dVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            if (tB != null && Math.abs(this.f22992j.d() - u().c(tB)) <= 0.5f && this.f22986d.invoke(tB).booleanValue()) {
                M(tB);
            }
            return Unit.f107790a;
        } finally {
            N(null);
            tB = u().b(this.f22992j.d());
            if (tB != null && Math.abs(this.f22992j.d() - u().c(tB)) <= 0.5f && this.f22986d.invoke(tB).booleanValue()) {
                M(tB);
            }
        }
    }

    public final float t(float f10) {
        float fI = I(f10);
        float fD = Float.isNaN(this.f22992j.d()) ? 0.0f : this.f22992j.d();
        P(fI);
        return fI - fD;
    }

    @qd.l
    public final z1<T> u() {
        return (z1) this.f22996n.getValue();
    }

    @qd.l
    public final Function0<androidx.compose.animation.core.n<Float>> v() {
        return this.f22985c;
    }

    public final T w() {
        return (T) this.f22991i.getValue();
    }

    @qd.l
    public final Function1<T, Boolean> x() {
        return this.f22986d;
    }

    public final T y() {
        return this.f22989g.getValue();
    }

    public /* synthetic */ a0(Object obj, Function1 function1, Function0 function0, Function0 function02, Function1 function12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, function1, function0, function02, (i10 & 16) != 0 ? new androidx.compose.foundation.gestures.p() : function12);
    }

    public /* synthetic */ a0(Object obj, z1 z1Var, Function1 function1, Function0 function0, Function0 function02, Function1 function12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, z1Var, function1, function0, function02, (i10 & 32) != 0 ? new androidx.compose.foundation.gestures.p() : function12);
    }

    public a0(T t10, @qd.l z1<T> z1Var, @qd.l Function1<? super Float, Float> function1, @qd.l Function0<Float> function0, @qd.l Function0<? extends androidx.compose.animation.core.n<Float>> function02, @qd.l Function1<? super T, Boolean> function12) {
        this(t10, function1, function0, function02, function12);
        L(z1Var);
        S(t10);
    }
}