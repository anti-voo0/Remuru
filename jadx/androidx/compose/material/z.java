package androidx.compose.material;

import androidx.compose.material.z;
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
@androidx.compose.runtime.a9
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b-\b\u0001\u0018\u0000 w*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u00019Bs\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\n\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\f\u0012#\b\u0002\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\u0004\b\u0011\u0010\u0012B\u0083\u0001\b\u0017\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013\u0012!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\n\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\f\u0012#\b\u0002\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\u0004\b\u0011\u0010\u0015J'\u0010\u0019\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00028\u00002\u0006\u0010\u0018\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u0005¢\u0006\u0004\b \u0010!J%\u0010%\u001a\u00020$2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000\u00132\b\b\u0002\u0010#\u001a\u00028\u0000¢\u0006\u0004\b%\u0010&J\u0018\u0010'\u001a\u00020$2\u0006\u0010\u0018\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b'\u0010(J^\u00100\u001a\u00020$2\b\b\u0002\u0010*\u001a\u00020)2B\u0010/\u001a>\b\u0001\u0012\u0004\u0012\u00020,\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u0013¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0-\u0012\u0006\u0012\u0004\u0018\u00010\u00020+¢\u0006\u0002\b.H\u0086@¢\u0006\u0004\b0\u00101J{\u00103\u001a\u00020$2\u0006\u0010\u001d\u001a\u00028\u00002\b\b\u0002\u0010*\u001a\u00020)2W\u0010/\u001aS\b\u0001\u0012\u0004\u0012\u00020,\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u0013¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u001d\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0-\u0012\u0006\u0012\u0004\u0018\u00010\u000202¢\u0006\u0002\b.H\u0086@¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u00020\u00052\u0006\u00105\u001a\u00020\u0005H\u0000¢\u0006\u0004\b6\u00107J\u0015\u00108\u001a\u00020\u00052\u0006\u00105\u001a\u00020\u0005¢\u0006\u0004\b8\u00107R5\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\f8\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR5\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\bE\u0010:\u001a\u0004\bF\u0010<R\u0014\u0010J\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u001a\u0010P\u001a\u00020K8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR+\u0010\u0017\u001a\u00028\u00002\u0006\u0010Q\u001a\u00028\u00008F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\u001b\u0010\u001d\u001a\u00028\u00008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010UR\u001b\u0010]\u001a\u00028\u00008@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b[\u0010Y\u001a\u0004\b\\\u0010UR+\u0010\u0016\u001a\u00020\u00052\u0006\u0010Q\u001a\u00020\u00058F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010!\"\u0004\ba\u0010bR\u001b\u0010e\u001a\u00020\u00058GX\u0086\u0084\u0002¢\u0006\f\n\u0004\bc\u0010Y\u001a\u0004\bd\u0010!R+\u0010i\u001a\u00020\u00052\u0006\u0010Q\u001a\u00020\u00058F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bf\u0010_\u001a\u0004\bg\u0010!\"\u0004\bh\u0010bR/\u0010l\u001a\u0004\u0018\u00018\u00002\b\u0010Q\u001a\u0004\u0018\u00018\u00008B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b0\u0010S\u001a\u0004\bj\u0010U\"\u0004\bk\u0010WR7\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00132\f\u0010Q\u001a\b\u0012\u0004\u0012\u00028\u00000\u00138F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b3\u0010S\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR\u0014\u0010s\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010rR\u0011\u0010v\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\bt\u0010u¨\u0006x"}, d2 = {"Landroidx/compose/material/z;", "T", "", "initialValue", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "totalDistance", "positionalThreshold", "Lkotlin/Function0;", "velocityThreshold", "Landroidx/compose/animation/core/n;", "animationSpec", "newValue", "", "confirmValueChange", "<init>", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/material/d8;", "anchors", "(Ljava/lang/Object;Landroidx/compose/material/d8;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function1;)V", "offset", "currentValue", "velocity", "r", "(FLjava/lang/Object;F)Ljava/lang/Object;", "s", "(FLjava/lang/Object;)Ljava/lang/Object;", "targetValue", "S", "(Ljava/lang/Object;)Z", "K", "()F", "newAnchors", "newTarget", "", "U", "(Landroidx/compose/material/d8;Ljava/lang/Object;)V", "Q", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/z4;", "dragPriority", "Lkotlin/Function3;", "Landroidx/compose/material/p;", "Lkotlin/coroutines/Continuation;", "Lkotlin/ExtensionFunctionType;", "block", "m", "(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function4;", "n", "(Ljava/lang/Object;Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delta", "I", "(F)F", "t", "a", "Lkotlin/jvm/functions/Function1;", "D", "()Lkotlin/jvm/functions/Function1;", "b", "Lkotlin/jvm/functions/Function0;", "G", "()Lkotlin/jvm/functions/Function0;", "c", "Landroidx/compose/animation/core/n;", "v", "()Landroidx/compose/animation/core/n;", "d", "x", "Landroidx/compose/material/fc;", "e", "Landroidx/compose/material/fc;", "dragMutex", "Landroidx/compose/foundation/gestures/x2;", "f", "Landroidx/compose/foundation/gestures/x2;", "A", "()Landroidx/compose/foundation/gestures/x2;", "draggableState", "<set-?>", "g", "Landroidx/compose/runtime/e5;", "y", "()Ljava/lang/Object;", "M", "(Ljava/lang/Object;)V", "h", "Landroidx/compose/runtime/d9;", "F", "i", "w", "closestValue", "j", "Landroidx/compose/runtime/b5;", "C", "P", "(F)V", "k", "E", "progress", "l", "B", "O", "lastVelocity", "z", "N", "dragTarget", "u", "()Landroidx/compose/material/d8;", "L", "(Landroidx/compose/material/d8;)V", "o", "Landroidx/compose/material/p;", "anchoredDragScope", "H", "()Z", "isAnimationRunning", "p", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@ga
@SourceDebugExtension({"SMAP\nAnchoredDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/material/AnchoredDraggableState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n*L\n1#1,875:1\n85#2:876\n117#2,2:877\n85#2:879\n85#2:880\n85#2:884\n85#2:888\n117#2,2:889\n85#2:891\n117#2,2:892\n80#3:881\n113#3,2:882\n80#3:885\n113#3,2:886\n*S KotlinDebug\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/material/AnchoredDraggableState\n*L\n293#1:876\n293#1:877,2\n301#1:879\n316#1:880\n361#1:884\n380#1:888\n380#1:889,2\n382#1:891\n382#1:892,2\n334#1:881\n334#1:882,2\n377#1:885\n377#1:886,2\n*E\n"})
public final class z<T> {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    public static final a f20000p = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f20001q = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Function1<Float, Float> f20002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function0<Float> f20003b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.animation.core.n<Float> f20004c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Function1<T, Boolean> f20005d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final fc f20006e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.gestures.x2 f20007f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f20008g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.d9 f20009h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.d9 f20010i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.b5 f20011j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.d9 f20012k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.b5 f20013l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f20014m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f20015n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private final p f20016o;

    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J~\u0010\u0013\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0012\u0012\u0004\u0012\u00028\u00010\u0011\"\b\b\u0001\u0010\u0004*\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\t0\b2!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00060\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u000fH\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/compose/material/z$a;", "", "<init>", "()V", "T", "Landroidx/compose/animation/core/n;", "", "animationSpec", "Lkotlin/Function1;", "", "confirmValueChange", "Lkotlin/ParameterName;", "name", "distance", "positionalThreshold", "Lkotlin/Function0;", "velocityThreshold", "Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/material/z;", "c", "(Landroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/saveable/d0;", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public static Object a(androidx.compose.runtime.saveable.h0 h0Var, z zVar) {
            return zVar.y();
        }

        public static z b(Function1 function1, Function0 function0, androidx.compose.animation.core.n nVar, Function1 function12, Object obj) {
            return new z(obj, function1, function0, nVar, function12);
        }

        private static final Object d(androidx.compose.runtime.saveable.h0 h0Var, z zVar) {
            return zVar.y();
        }

        private static final z e(Function1 function1, Function0 function0, androidx.compose.animation.core.n nVar, Function1 function12, Object obj) {
            return new z(obj, function1, function0, nVar, function12);
        }

        @ga
        @qd.l
        public final <T> androidx.compose.runtime.saveable.d0<z<T>, T> c(@qd.l final androidx.compose.animation.core.n<Float> nVar, @qd.l final Function1<? super T, Boolean> function1, @qd.l final Function1<? super Float, Float> function12, @qd.l final Function0<Float> function0) {
            return androidx.compose.runtime.saveable.g0.e(new x(), new Function1() { // from class: androidx.compose.material.y
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return new z(obj, function12, function0, nVar, function1);
                }
            });
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material.AnchoredDraggableState", f = "AnchoredDraggable.kt", i = {}, l = {523}, m = "anchoredDrag", n = {}, s = {}, v = 1)
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f20017a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z<T> f20018b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f20019c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(z<T> zVar, Continuation<? super b> continuation) {
            super(continuation);
            this.f20018b = zVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f20017a = obj;
            this.f20019c |= Integer.MIN_VALUE;
            return this.f20018b.m(null, null, this);
        }
    }

    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material.AnchoredDraggableState$anchoredDrag$2", f = "AnchoredDraggable.kt", i = {}, l = {524}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f20020a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z<T> f20021b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function3<p, d8<T>, Continuation<? super Unit>, Object> f20022c;

        /* JADX INFO: compiled from: AnchoredDraggable.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Landroidx/compose/material/d8;", "latestAnchors", "", "<anonymous>", "(Landroidx/compose/material/d8;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.material.AnchoredDraggableState$anchoredDrag$2$2", f = "AnchoredDraggable.kt", i = {}, l = {525}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<d8<T>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f20023a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f20024b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function3<p, d8<T>, Continuation<? super Unit>, Object> f20025c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ z<T> f20026d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(Function3<? super p, ? super d8<T>, ? super Continuation<? super Unit>, ? extends Object> function3, z<T> zVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f20025c = function3;
                this.f20026d = zVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f20025c, this.f20026d, continuation);
                aVar.f20024b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f20023a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    d8<T> d8Var = (d8) this.f20024b;
                    Function3<p, d8<T>, Continuation<? super Unit>, Object> function3 = this.f20025c;
                    p pVar = ((z) this.f20026d).f20016o;
                    this.f20023a = 1;
                    if (function3.r(pVar, d8Var, this) == coroutineSingletons) {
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
            public final Object invoke(d8<T> d8Var, Continuation<? super Unit> continuation) {
                return ((a) create(d8Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(z<T> zVar, Function3<? super p, ? super d8<T>, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super c> continuation) {
            super(1, continuation);
            this.f20021b = zVar;
            this.f20022c = function3;
        }

        public static d8 j(z zVar) {
            return zVar.u();
        }

        private static final d8 n(z zVar) {
            return zVar.u();
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new c(this.f20021b, this.f20022c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f20020a;
            if (i10 == 0) {
                ResultKt.n(obj);
                final z<T> zVar = this.f20021b;
                Function0 function0 = new Function0() { // from class: androidx.compose.material.a0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return zVar.u();
                    }
                };
                a aVar = new a(this.f20022c, zVar, null);
                this.f20020a = 1;
                if (r.j(function0, aVar, this) == coroutineSingletons) {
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
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material.AnchoredDraggableState", f = "AnchoredDraggable.kt", i = {}, l = {570}, m = "anchoredDrag", n = {}, s = {}, v = 1)
    static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f20027a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z<T> f20028b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f20029c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(z<T> zVar, Continuation<? super d> continuation) {
            super(continuation);
            this.f20028b = zVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f20027a = obj;
            this.f20029c |= Integer.MIN_VALUE;
            return this.f20028b.n(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material.AnchoredDraggableState$anchoredDrag$4", f = "AnchoredDraggable.kt", i = {}, l = {572}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f20030a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z<T> f20031b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ T f20032c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function4<p, d8<T>, T, Continuation<? super Unit>, Object> f20033d;

        /* JADX INFO: compiled from: AnchoredDraggable.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u0018\u0010\u0003\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lkotlin/Pair;", "Landroidx/compose/material/d8;", "<destruct>", "", "<anonymous>", "(Lkotlin/Pair;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.material.AnchoredDraggableState$anchoredDrag$4$2", f = "AnchoredDraggable.kt", i = {}, l = {574}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<Pair<? extends d8<T>, ? extends T>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f20034a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f20035b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function4<p, d8<T>, T, Continuation<? super Unit>, Object> f20036c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ z<T> f20037d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(Function4<? super p, ? super d8<T>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function4, z<T> zVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f20036c = function4;
                this.f20037d = zVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f20036c, this.f20037d, continuation);
                aVar.f20035b = obj;
                return aVar;
            }

            /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to androidx.compose.material.z$e$a for r5v1 'this'  java.lang.Object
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
                    int r1 = r5.f20034a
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
                    java.lang.Object r6 = r5.f20035b
                    kotlin.Pair r6 = (kotlin.Pair) r6
                    java.lang.Object r1 = r6.a()
                    androidx.compose.material.d8 r1 = (androidx.compose.material.d8) r1
                    java.lang.Object r6 = r6.b()
                    kotlin.jvm.functions.Function4<androidx.compose.material.p, androidx.compose.material.d8<T>, T, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r3 = r5.f20036c
                    androidx.compose.material.z<T> r4 = r5.f20037d
                    androidx.compose.material.p r4 = androidx.compose.material.z.i(r4)
                    r5.f20034a = r2
                    java.lang.Object r6 = r3.H(r4, r1, r6, r5)
                    if (r6 != r0) goto L37
                    return r0
                L37:
                    kotlin.Unit r6 = kotlin.Unit.f107790a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.z.e.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(Pair<? extends d8<T>, ? extends T> pair, Continuation<? super Unit> continuation) {
                return ((a) create(pair, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(z<T> zVar, T t10, Function4<? super p, ? super d8<T>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function4, Continuation<? super e> continuation) {
            super(1, continuation);
            this.f20031b = zVar;
            this.f20032c = t10;
            this.f20033d = function4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Pair n(z zVar) {
            return new Pair(zVar.u(), zVar.F());
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new e(this.f20031b, this.f20032c, this.f20033d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f20030a;
            if (i10 == 0) {
                ResultKt.n(obj);
                this.f20031b.N(this.f20032c);
                final z<T> zVar = this.f20031b;
                Function0 function0 = new Function0() { // from class: androidx.compose.material.b0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return z.e.n(zVar);
                    }
                };
                a aVar = new a(this.f20033d, zVar, null);
                this.f20030a = 1;
                if (r.j(function0, aVar, this) == coroutineSingletons) {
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
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"androidx/compose/material/z$f", "Landroidx/compose/material/p;", "", "newOffset", "lastKnownVelocity", "", "a", "(FF)V", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class f implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z<T> f20038a;

        f(z<T> zVar) {
            this.f20038a = zVar;
        }

        @Override // androidx.compose.material.p
        public void a(float f10, float f11) {
            this.f20038a.P(f10);
            this.f20038a.O(f11);
        }
    }

    /* JADX INFO: compiled from: AnchoredDraggable.kt */
    @Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\b\u0004*\u0002\u0000\u0011\b\n\u0018\u00002\u00020\u0001JA\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022'\u0010\n\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0004¢\u0006\u0002\b\tH\u0096@¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012¨\u0006\u0014"}, d2 = {"androidx/compose/material/z$g", "Landroidx/compose/foundation/gestures/x2;", "Landroidx/compose/foundation/z4;", "dragPriority", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/f2;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "a", "(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "delta", "b", "(F)V", "androidx/compose/material/z$g$b", "Landroidx/compose/material/z$g$b;", "dragScope", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class g implements androidx.compose.foundation.gestures.x2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f20039a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z<T> f20040b;

        /* JADX INFO: compiled from: AnchoredDraggable.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Landroidx/compose/material/p;", "Landroidx/compose/material/d8;", "it", "", "<anonymous>", "(Landroidx/compose/material/p;Landroidx/compose/material/d8;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.material.AnchoredDraggableState$draggableState$1$drag$2", f = "AnchoredDraggable.kt", i = {}, l = {283}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        @SourceDebugExtension({"SMAP\nAnchoredDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/material/AnchoredDraggableState$draggableState$1$drag$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,875:1\n1#2:876\n*E\n"})
        static final class a extends SuspendLambda implements Function3<p, d8<T>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f20041a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.foundation.gestures.f2, Continuation<? super Unit>, Object> f20043c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(Function2<? super androidx.compose.foundation.gestures.f2, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super a> continuation) {
                super(3, continuation);
                this.f20043c = function2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f20041a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    b bVar = g.this.f20039a;
                    Function2<androidx.compose.foundation.gestures.f2, Continuation<? super Unit>, Object> function2 = this.f20043c;
                    this.f20041a = 1;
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
            public final Object r(p pVar, d8<T> d8Var, Continuation<? super Unit> continuation) {
                return g.this.new a(this.f20043c, continuation).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: AnchoredDraggable.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"androidx/compose/material/z$g$b", "Landroidx/compose/foundation/gestures/f2;", "", "pixels", "", "a", "(F)V", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nAnchoredDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/material/AnchoredDraggableState$draggableState$1$dragScope$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,875:1\n1#2:876\n*E\n"})
        public static final class b implements androidx.compose.foundation.gestures.f2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ z<T> f20044a;

            b(z<T> zVar) {
                this.f20044a = zVar;
            }

            @Override // androidx.compose.foundation.gestures.f2
            public void a(float f10) {
                p.b(((z) this.f20044a).f20016o, this.f20044a.I(f10), 0.0f, 2, null);
            }
        }

        g(z<T> zVar) {
            this.f20040b = zVar;
            this.f20039a = new b(zVar);
        }

        @Override // androidx.compose.foundation.gestures.x2
        public Object a(androidx.compose.foundation.z4 z4Var, Function2<? super androidx.compose.foundation.gestures.f2, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
            Object objM = this.f20040b.m(z4Var, new a(function2, null), continuation);
            return objM == CoroutineSingletons.COROUTINE_SUSPENDED ? objM : Unit.f107790a;
        }

        @Override // androidx.compose.foundation.gestures.x2
        public void b(float f10) {
            this.f20040b.t(f10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public z(T t10, @qd.l Function1<? super Float, Float> function1, @qd.l Function0<Float> function0, @qd.l androidx.compose.animation.core.n<Float> nVar, @qd.l Function1<? super T, Boolean> function12) {
        this.f20002a = function1;
        this.f20003b = function0;
        this.f20004c = nVar;
        this.f20005d = function12;
        this.f20006e = new fc();
        this.f20007f = new g(this);
        this.f20008g = androidx.compose.runtime.y8.g(t10, null, 2, null);
        this.f20009h = androidx.compose.runtime.t8.e(new Function0() { // from class: androidx.compose.material.t
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return z.R(this.f19351a);
            }
        });
        this.f20010i = androidx.compose.runtime.t8.e(new Function0() { // from class: androidx.compose.material.u
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return z.q(this.f19436a);
            }
        });
        this.f20011j = androidx.compose.runtime.a6.b(Float.NaN);
        this.f20012k = androidx.compose.runtime.t8.d(androidx.compose.runtime.t8.A(), new Function0() { // from class: androidx.compose.material.v
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(z.J(this.f19566a));
            }
        });
        this.f20013l = androidx.compose.runtime.a6.b(0.0f);
        this.f20014m = androidx.compose.runtime.y8.g(null, null, 2, null);
        this.f20015n = androidx.compose.runtime.y8.g(r.i(), null, 2, null);
        this.f20016o = new f(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final float J(z zVar) {
        float fC = zVar.u().c(zVar.f20008g.getValue());
        float fC2 = zVar.u().c(zVar.f20010i.getValue()) - fC;
        float fAbs = Math.abs(fC2);
        if (Float.isNaN(fAbs) || fAbs <= 1.0E-6f) {
            return 1.0f;
        }
        float fK = (zVar.K() - fC) / fC2;
        if (fK < 1.0E-6f) {
            return 0.0f;
        }
        if (fK > 0.999999f) {
            return 1.0f;
        }
        return fK;
    }

    private final void L(d8<T> d8Var) {
        this.f20015n.setValue(d8Var);
    }

    private final void M(T t10) {
        this.f20008g.setValue(t10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void N(T t10) {
        this.f20014m.setValue(t10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O(float f10) {
        this.f20013l.A(f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void P(float f10) {
        this.f20011j.A(f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object R(z zVar) {
        T value = zVar.f20014m.getValue();
        if (value != null) {
            return value;
        }
        float fD = zVar.f20011j.d();
        return !Float.isNaN(fD) ? zVar.r(fD, zVar.f20008g.getValue(), 0.0f) : zVar.f20008g.getValue();
    }

    private final boolean S(final T t10) {
        return this.f20006e.h(new Function0() { // from class: androidx.compose.material.w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return z.T(this.f19657a, t10);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit T(z zVar, Object obj) {
        p pVar = zVar.f20016o;
        float fC = zVar.u().c(obj);
        if (!Float.isNaN(fC)) {
            p.b(pVar, fC, 0.0f, 2, null);
            zVar.N(null);
        }
        zVar.M(obj);
        return Unit.f107790a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void V(z zVar, d8 d8Var, Object obj, int i10, Object obj2) {
        if ((i10 & 2) != 0 && (Float.isNaN(zVar.f20011j.d()) || (obj = d8Var.b(zVar.f20011j.d())) == null)) {
            obj = zVar.f20009h.getValue();
        }
        zVar.U(d8Var, obj);
    }

    public static /* synthetic */ boolean b(Object obj) {
        return true;
    }

    public static /* synthetic */ boolean c(Object obj) {
        return true;
    }

    private static final boolean g(Object obj) {
        return true;
    }

    private static final boolean h(Object obj) {
        return true;
    }

    public static /* synthetic */ Object o(z zVar, androidx.compose.foundation.z4 z4Var, Function3 function3, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z4Var = androidx.compose.foundation.z4.Default;
        }
        return zVar.m(z4Var, function3, continuation);
    }

    public static /* synthetic */ Object p(z zVar, Object obj, androidx.compose.foundation.z4 z4Var, Function4 function4, Continuation continuation, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            z4Var = androidx.compose.foundation.z4.Default;
        }
        return zVar.n(obj, z4Var, function4, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object q(z zVar) {
        T value = zVar.f20014m.getValue();
        if (value != null) {
            return value;
        }
        float fD = zVar.f20011j.d();
        return !Float.isNaN(fD) ? zVar.s(fD, zVar.f20008g.getValue()) : zVar.f20008g.getValue();
    }

    private final T r(float f10, T t10, float f11) {
        d8<T> d8VarU = u();
        float fC = d8VarU.c(t10);
        float fFloatValue = this.f20003b.invoke().floatValue();
        if (fC != f10 && !Float.isNaN(fC)) {
            if (fC < f10) {
                if (f11 >= fFloatValue) {
                    T tA = d8VarU.a(f10, true);
                    Intrinsics.m(tA);
                    return tA;
                }
                T tA2 = d8VarU.a(f10, true);
                Intrinsics.m(tA2);
                if (f10 >= Math.abs(Math.abs(this.f20002a.invoke(Float.valueOf(Math.abs(d8VarU.c(tA2) - fC))).floatValue()) + fC)) {
                    return tA2;
                }
            } else {
                if (f11 <= (-fFloatValue)) {
                    T tA3 = d8VarU.a(f10, false);
                    Intrinsics.m(tA3);
                    return tA3;
                }
                T tA4 = d8VarU.a(f10, false);
                Intrinsics.m(tA4);
                float fAbs = Math.abs(fC - Math.abs(this.f20002a.invoke(Float.valueOf(Math.abs(fC - d8VarU.c(tA4)))).floatValue()));
                if (f10 >= 0.0f ? f10 <= fAbs : Math.abs(f10) >= fAbs) {
                    return tA4;
                }
            }
        }
        return t10;
    }

    private final T s(float f10, T t10) {
        d8<T> d8VarU = u();
        float fC = d8VarU.c(t10);
        if (fC != f10 && !Float.isNaN(fC)) {
            if (fC < f10) {
                T tA = d8VarU.a(f10, true);
                if (tA != null) {
                    return tA;
                }
            } else {
                T tA2 = d8VarU.a(f10, false);
                if (tA2 != null) {
                    return tA2;
                }
            }
        }
        return t10;
    }

    private final T z() {
        return this.f20014m.getValue();
    }

    @qd.l
    public final androidx.compose.foundation.gestures.x2 A() {
        return this.f20007f;
    }

    public final float B() {
        return this.f20013l.d();
    }

    public final float C() {
        return this.f20011j.d();
    }

    @qd.l
    public final Function1<Float, Float> D() {
        return this.f20002a;
    }

    @androidx.annotation.x(from = 0.0d, to = 1.0d)
    public final float E() {
        return ((Number) this.f20012k.getValue()).floatValue();
    }

    public final T F() {
        return (T) this.f20009h.getValue();
    }

    @qd.l
    public final Function0<Float> G() {
        return this.f20003b;
    }

    public final boolean H() {
        return this.f20014m.getValue() != null;
    }

    public final float I(float f10) {
        return RangesKt.H((Float.isNaN(this.f20011j.d()) ? 0.0f : this.f20011j.d()) + f10, u().e(), u().f());
    }

    public final float K() {
        if (Float.isNaN(this.f20011j.d())) {
            throw new IllegalStateException("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
        }
        return this.f20011j.d();
    }

    @qd.m
    public final Object Q(float f10, @qd.l Continuation<? super Unit> continuation) {
        T value = this.f20008g.getValue();
        T tR = r(K(), value, f10);
        if (this.f20005d.invoke(tR).booleanValue()) {
            Object objF = r.f(this, tR, f10, continuation);
            return objF == CoroutineSingletons.COROUTINE_SUSPENDED ? objF : Unit.f107790a;
        }
        Object objF2 = r.f(this, value, f10, continuation);
        return objF2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objF2 : Unit.f107790a;
    }

    public final void U(@qd.l d8<T> d8Var, T t10) {
        if (Intrinsics.g(u(), d8Var)) {
            return;
        }
        L(d8Var);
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
    public final Object m(@qd.l androidx.compose.foundation.z4 z4Var, @qd.l Function3<? super p, ? super d8<T>, ? super Continuation<? super Unit>, ? extends Object> function3, @qd.l Continuation<? super Unit> continuation) {
        b bVar;
        T tB;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f20019c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f20019c = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, continuation);
            }
        }
        Object obj = bVar.f20017a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar.f20019c;
        try {
            if (i11 == 0) {
                ResultKt.n(obj);
                fc fcVar = this.f20006e;
                c cVar = new c(this, function3, null);
                bVar.f20019c = 1;
                if (fcVar.d(z4Var, cVar, bVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            if (tB != null && Math.abs(this.f20011j.d() - u().c(tB)) <= 0.5f && this.f20005d.invoke(tB).booleanValue()) {
                M(tB);
            }
            return Unit.f107790a;
        } finally {
            tB = u().b(this.f20011j.d());
            if (tB != null && Math.abs(this.f20011j.d() - u().c(tB)) <= 0.5f && this.f20005d.invoke(tB).booleanValue()) {
                M(tB);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(T t10, @qd.l androidx.compose.foundation.z4 z4Var, @qd.l Function4<? super p, ? super d8<T>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function4, @qd.l Continuation<? super Unit> continuation) {
        d dVar;
        T tB;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i10 = dVar.f20029c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f20029c = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(this, continuation);
            }
        }
        Object obj = dVar.f20027a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = dVar.f20029c;
        try {
            if (i11 == 0) {
                ResultKt.n(obj);
                if (!u().d(t10)) {
                    M(t10);
                    return Unit.f107790a;
                }
                fc fcVar = this.f20006e;
                e eVar = new e(this, t10, function4, null);
                dVar.f20029c = 1;
                if (fcVar.d(z4Var, eVar, dVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            if (tB != null && Math.abs(this.f20011j.d() - u().c(tB)) <= 0.5f && this.f20005d.invoke(tB).booleanValue()) {
                M(tB);
            }
            return Unit.f107790a;
        } finally {
            N(null);
            tB = u().b(this.f20011j.d());
            if (tB != null && Math.abs(this.f20011j.d() - u().c(tB)) <= 0.5f && this.f20005d.invoke(tB).booleanValue()) {
                M(tB);
            }
        }
    }

    public final float t(float f10) {
        float fI = I(f10);
        float fD = Float.isNaN(this.f20011j.d()) ? 0.0f : this.f20011j.d();
        P(fI);
        return fI - fD;
    }

    @qd.l
    public final d8<T> u() {
        return (d8) this.f20015n.getValue();
    }

    @qd.l
    public final androidx.compose.animation.core.n<Float> v() {
        return this.f20004c;
    }

    public final T w() {
        return (T) this.f20010i.getValue();
    }

    @qd.l
    public final Function1<T, Boolean> x() {
        return this.f20005d;
    }

    public final T y() {
        return this.f20008g.getValue();
    }

    public /* synthetic */ z(Object obj, Function1 function1, Function0 function0, androidx.compose.animation.core.n nVar, Function1 function12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, function1, function0, nVar, (i10 & 16) != 0 ? new androidx.compose.foundation.gestures.p() : function12);
    }

    public /* synthetic */ z(Object obj, d8 d8Var, Function1 function1, Function0 function0, androidx.compose.animation.core.n nVar, Function1 function12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, d8Var, function1, function0, nVar, (i10 & 32) != 0 ? new androidx.compose.foundation.gestures.p() : function12);
    }

    @ga
    public z(T t10, @qd.l d8<T> d8Var, @qd.l Function1<? super Float, Float> function1, @qd.l Function0<Float> function0, @qd.l androidx.compose.animation.core.n<Float> nVar, @qd.l Function1<? super T, Boolean> function12) {
        this(t10, function1, function0, nVar, function12);
        L(d8Var);
        S(t10);
    }
}