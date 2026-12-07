package androidx.compose.animation.core;

import androidx.compose.runtime.a6;
import androidx.compose.runtime.y8;
import androidx.constraintlayout.core.motion.utils.v;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.sync.a;

/* JADX INFO: compiled from: Transition.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 r*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0002,0B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\f\u0010\nJ\u001f\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u0013\u0010\nJ\u0010\u0010\u0014\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u0014\u0010\nJ\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\bJ\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\bJ\u0018\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00028\u0000H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J$\u0010\u001c\u001a\u00020\u00062\b\b\u0001\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u0017\u001a\u00028\u0000H\u0086@¢\u0006\u0004\b\u001c\u0010\u001dJ,\u0010 \u001a\u00020\u00062\b\b\u0002\u0010\u0017\u001a\u00028\u00002\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001eH\u0086@¢\u0006\u0004\b \u0010!J\u001d\u0010$\u001a\u00020\u00062\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\"H\u0010¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0006H\u0010¢\u0006\u0004\b&\u0010\bJ\u000f\u0010'\u001a\u00020\u0006H\u0000¢\u0006\u0004\b'\u0010\bJ\u000f\u0010(\u001a\u00020\u0006H\u0000¢\u0006\u0004\b(\u0010\bR+\u0010\u0017\u001a\u00028\u00002\u0006\u0010)\u001a\u00028\u00008V@PX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010\u0005R+\u00101\u001a\u00028\u00002\u0006\u0010)\u001a\u00028\u00008V@PX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b/\u0010+\u001a\u0004\b0\u0010-\"\u0004\b/\u0010\u0005R\"\u00106\u001a\u00028\u00008\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u0010-\"\u0004\b5\u0010\u0005R\u001e\u0010#\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u00107R\"\u0010=\u001a\u00020\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b$\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00060>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010?R.\u0010I\u001a\u0004\u0018\u00010A2\b\u0010B\u001a\u0004\u0018\u00010A8\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR+\u0010\u001b\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u001a8G@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR*\u0010V\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010P8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\b8\u0010S\"\u0004\bT\u0010UR\u001a\u0010\\\u001a\u00020W8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[R\u0014\u0010`\u001a\u00020]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0016\u0010b\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u00108R\u001a\u0010f\u001a\b\u0012\u0004\u0012\u00020\r0c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0018\u0010i\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR \u0010m\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00060j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u0016\u0010o\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010\u000bR \u0010q\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00060j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010l¨\u0006s"}, d2 = {"Landroidx/compose/animation/core/l2;", "S", "Landroidx/compose/animation/core/z3;", "initialState", "<init>", "(Ljava/lang/Object;)V", "", "G", "()V", "T", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "F", "B", "Landroidx/compose/animation/core/l2$b;", "animation", "", "deltaPlayTimeNanos", "R", "(Landroidx/compose/animation/core/l2$b;J)V", "e0", "d0", "O", "W", "targetState", "c0", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "fraction", "U", "(FLjava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/animation/core/z0;", "animationSpec", "D", "(Ljava/lang/Object;Landroidx/compose/animation/core/z0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/animation/core/n3;", "transition", "g", "(Landroidx/compose/animation/core/n3;)V", "h", "P", "Q", "<set-?>", "c", "Landroidx/compose/runtime/e5;", "b", "()Ljava/lang/Object;", "f", "d", "a", "currentState", "e", "Ljava/lang/Object;", "I", "X", "composedTargetState", "Landroidx/compose/animation/core/n3;", "J", "N", "()J", "b0", "(J)V", "totalDurationNanos", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function0;", "recalculateTotalDurationNanos", "Landroidx/compose/runtime/snapshots/q0;", "value", "i", "Landroidx/compose/runtime/snapshots/q0;", "M", "()Landroidx/compose/runtime/snapshots/q0;", "a0", "(Landroidx/compose/runtime/snapshots/q0;)V", "snapshotStateObserver", "j", "Landroidx/compose/runtime/b5;", "L", "()F", "Z", "(F)V", "Lkotlinx/coroutines/n;", "k", "Lkotlinx/coroutines/n;", "()Lkotlinx/coroutines/n;", "Y", "(Lkotlinx/coroutines/n;)V", "compositionContinuation", "Lkotlinx/coroutines/sync/a;", "l", "Lkotlinx/coroutines/sync/a;", "K", "()Lkotlinx/coroutines/sync/a;", "compositionContinuationMutex", "Landroidx/compose/animation/core/b2;", "m", "Landroidx/compose/animation/core/b2;", "mutatorMutex", "n", "lastFrameTimeNanos", "Landroidx/collection/n2;", "o", "Landroidx/collection/n2;", "initialValueAnimations", "p", "Landroidx/compose/animation/core/l2$b;", "currentAnimation", "Lkotlin/Function1;", "q", "Lkotlin/jvm/functions/Function1;", "firstFrameLambda", "r", "durationScale", "s", "animateOneFrameLambda", "t", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/SeekableTransitionState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 4 VectorConverters.kt\nandroidx/compose/animation/core/VectorConvertersKt\n+ 5 Preconditions.kt\nandroidx/compose/animation/core/PreconditionsKt\n+ 6 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 7 ObjectList.kt\nandroidx/collection/MutableObjectList\n+ 8 ObjectList.kt\nandroidx/collection/ObjectList\n*L\n1#1,2188:1\n85#2:2189\n117#2,2:2190\n85#2:2192\n117#2,2:2193\n80#3:2195\n113#3,2:2196\n71#4:2198\n34#5,4:2199\n53#5,4:2227\n351#6,11:2203\n351#6,11:2214\n919#7,2:2225\n943#7,4:2237\n947#7,8:2242\n287#8,6:2231\n84#8:2241\n*S KotlinDebug\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/SeekableTransitionState\n*L\n215#1:2189\n215#1:2190,2\n218#1:2192\n218#1:2193,2\n258#1:2195\n258#1:2196,2\n421#1:2198\n490#1:2199,4\n687#1:2227,4\n531#1:2203,11\n552#1:2214,11\n581#1:2225,2\n315#1:2237,4\n315#1:2242,8\n308#1:2231,6\n315#1:2241\n*E\n"})
public final class l2<S> extends z3<S> {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f6722u = 8;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f6725c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f6726d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private S f6727e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private n3<S> f6728f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f6729g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final Function0<Unit> f6730h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private androidx.compose.runtime.snapshots.q0 f6731i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.b5 f6732j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.m
    private kotlinx.coroutines.n<? super S> f6733k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.sync.a f6734l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final b2 f6735m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f6736n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private final androidx.collection.n2<b> f6737o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.m
    private b f6738p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private final Function1<Long, Unit> f6739q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f6740r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private final Function1<Long, Unit> f6741s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private static final a f6721t = new a();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private static final r f6723v = new r(0.0f);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.l
    private static final r f6724w = new r(1.0f);

    /* JADX INFO: compiled from: Transition.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Landroidx/compose/animation/core/l2$a;", "", "<init>", "()V", "Landroidx/compose/animation/core/r;", "ZeroVelocity", "Landroidx/compose/animation/core/r;", "b", "()Landroidx/compose/animation/core/r;", "Target1", "a", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class a {
        private a() {
        }

        @qd.l
        public final r a() {
            return l2.f6724w;
        }

        @qd.l
        public final r b() {
            return l2.f6723v;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: Transition.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0014\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\u000e\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR*\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\b\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u001e\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010,\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u0010.\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010'\u001a\u0004\b \u0010)\"\u0004\b-\u0010+R\"\u00100\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\t\u001a\u0004\b\u0018\u0010\u000b\"\u0004\b/\u0010\rR\"\u00102\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\t\u001a\u0004\b\u0011\u0010\u000b\"\u0004\b1\u0010\r¨\u00063"}, d2 = {"Landroidx/compose/animation/core/l2$b;", "", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "a", "J", "e", "()J", "n", "(J)V", "progressNanos", "Landroidx/compose/animation/core/w4;", "Landroidx/compose/animation/core/r;", "b", "Landroidx/compose/animation/core/w4;", "()Landroidx/compose/animation/core/w4;", "i", "(Landroidx/compose/animation/core/w4;)V", "animationSpec", "", "c", "Z", "h", "()Z", "k", "(Z)V", "isComplete", "", "d", "F", "g", "()F", "p", "(F)V", "value", "Landroidx/compose/animation/core/r;", "f", "()Landroidx/compose/animation/core/r;", "o", "(Landroidx/compose/animation/core/r;)V", "start", "m", "initialVelocity", "l", "durationNanos", "j", "animationSpecDuration", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 0)
    public static final class b {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final int f6742i = 8;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f6743a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.m
        private w4<r> f6744b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f6745c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f6746d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        private r f6747e = new r(0.0f);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.m
        private r f6748f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f6749g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f6750h;

        @qd.m
        public final w4<r> a() {
            return this.f6744b;
        }

        public final long b() {
            return this.f6750h;
        }

        public final long c() {
            return this.f6749g;
        }

        @qd.m
        public final r d() {
            return this.f6748f;
        }

        public final long e() {
            return this.f6743a;
        }

        @qd.l
        public final r f() {
            return this.f6747e;
        }

        public final float g() {
            return this.f6746d;
        }

        public final boolean h() {
            return this.f6745c;
        }

        public final void i(@qd.m w4<r> w4Var) {
            this.f6744b = w4Var;
        }

        public final void j(long j10) {
            this.f6750h = j10;
        }

        public final void k(boolean z10) {
            this.f6745c = z10;
        }

        public final void l(long j10) {
            this.f6749g = j10;
        }

        public final void m(@qd.m r rVar) {
            this.f6748f = rVar;
        }

        public final void n(long j10) {
            this.f6743a = j10;
        }

        public final void o(@qd.l r rVar) {
            this.f6747e = rVar;
        }

        public final void p(float f10) {
            this.f6746d = f10;
        }

        @qd.l
        public String toString() {
            return "progress nanos: " + this.f6743a + ", animationSpec: " + this.f6744b + ", isComplete: " + this.f6745c + ", value: " + this.f6746d + ", start: " + this.f6747e + ", initialVelocity: " + this.f6748f + ", durationNanos: " + this.f6749g + ", animationSpecDuration: " + this.f6750h;
        }
    }

    /* JADX INFO: compiled from: Transition.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.animation.core.SeekableTransitionState$animateTo$2", f = "Transition.kt", i = {}, l = {v.e.f39444w}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f6751a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n3<S> f6752b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l2<S> f6753c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ S f6754d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z0<Float> f6755e;

        /* JADX INFO: compiled from: Transition.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.animation.core.SeekableTransitionState$animateTo$2$1", f = "Transition.kt", i = {0}, l = {2194, 620, 622, 676, 678}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"}, v = 1)
        @SourceDebugExtension({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/SeekableTransitionState$animateTo$2$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,2188:1\n116#2,11:2189\n*S KotlinDebug\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/SeekableTransitionState$animateTo$2$1\n*L\n618#1:2189,11\n*E\n"})
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f6756a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f6757b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f6758c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ l2<S> f6759d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ S f6760e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ n3<S> f6761f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ z0<Float> f6762g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(l2<S> l2Var, S s10, n3<S> n3Var, z0<Float> z0Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f6759d = l2Var;
                this.f6760e = s10;
                this.f6761f = n3Var;
                this.f6762g = z0Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f6759d, this.f6760e, this.f6761f, this.f6762g, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:74:0x01f5, code lost:
            
                if (r2.d0(r18) != r0) goto L76;
             */
            /* JADX WARN: Removed duplicated region for block: B:32:0x00b9  */
            /* JADX WARN: Removed duplicated region for block: B:34:0x00c7  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                kotlinx.coroutines.sync.a aVar;
                l2<S> l2Var;
                l2<S> l2Var2;
                r rVar;
                long jM0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f6758c;
                try {
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        S sB = this.f6759d.b();
                        if (!Intrinsics.g(this.f6760e, sB)) {
                            this.f6759d.O();
                            this.f6759d.Z(0.0f);
                            this.f6761f.c0(this.f6760e);
                            this.f6761f.T(0L);
                            this.f6759d.d(sB);
                            this.f6759d.f(this.f6760e);
                        }
                        kotlinx.coroutines.sync.a aVarK = this.f6759d.K();
                        l2<S> l2Var3 = this.f6759d;
                        this.f6756a = aVarK;
                        this.f6757b = l2Var3;
                        this.f6758c = 1;
                        if (aVarK.h(null, this) != coroutineSingletons) {
                            aVar = aVarK;
                            l2Var = l2Var3;
                        }
                        return coroutineSingletons;
                    }
                    if (i10 == 1) {
                        l2Var = (l2) this.f6757b;
                        aVar = (kotlinx.coroutines.sync.a) this.f6756a;
                        ResultKt.n(obj);
                    } else {
                        if (i10 == 2) {
                            ResultKt.n(obj);
                            l2Var2 = this.f6759d;
                            this.f6758c = 3;
                            if (l2Var2.e0(this) != coroutineSingletons) {
                                if (!Intrinsics.g(this.f6759d.a(), this.f6760e)) {
                                }
                                return Unit.f107790a;
                            }
                            return coroutineSingletons;
                        }
                        if (i10 == 3) {
                            ResultKt.n(obj);
                            if (!Intrinsics.g(this.f6759d.a(), this.f6760e)) {
                                if (this.f6759d.L() < 1.0f) {
                                    b bVar = ((l2) this.f6759d).f6738p;
                                    z0<Float> z0Var = this.f6762g;
                                    w4<r> w4VarA = z0Var != null ? z0Var.a((b4<Float, V>) v4.P(FloatCompanionObject.f108300a)) : null;
                                    if (bVar == null || !Intrinsics.g(w4VarA, bVar.a())) {
                                        w4<r> w4VarA2 = bVar != null ? bVar.a() : null;
                                        if (w4VarA2 != null) {
                                            long jE = bVar.e();
                                            r rVarF = bVar.f();
                                            l2.f6721t.getClass();
                                            r rVar2 = l2.f6724w;
                                            r rVarD = bVar.d();
                                            if (rVarD == null) {
                                                l2.f6721t.getClass();
                                                rVarD = l2.f6723v;
                                            }
                                            rVar = (r) w4VarA2.g(jE, rVarF, rVar2, rVarD);
                                        } else if (bVar == null || bVar.e() == 0) {
                                            l2.f6721t.getClass();
                                            rVar = l2.f6723v;
                                        } else {
                                            long jC = bVar.c();
                                            if (jC == Long.MIN_VALUE) {
                                                jC = this.f6759d.N();
                                            }
                                            float f10 = jC / 1.0E9f;
                                            if (f10 <= 0.0f) {
                                                l2.f6721t.getClass();
                                                rVar = l2.f6723v;
                                            } else {
                                                rVar = new r(1.0f / f10);
                                            }
                                        }
                                        if (bVar == null) {
                                            bVar = new b();
                                        }
                                        bVar.i(w4VarA);
                                        bVar.k(false);
                                        bVar.p(this.f6759d.L());
                                        bVar.f().e(0, this.f6759d.L());
                                        bVar.l(this.f6759d.N());
                                        bVar.n(0L);
                                        bVar.m(rVar);
                                        if (w4VarA != null) {
                                            r rVarF2 = bVar.f();
                                            l2.f6721t.getClass();
                                            jM0 = w4VarA.c(rVarF2, l2.f6724w, rVar);
                                        } else {
                                            jM0 = MathKt.M0((1.0d - ((double) this.f6759d.L())) * this.f6759d.N());
                                        }
                                        bVar.j(jM0);
                                        ((l2) this.f6759d).f6738p = bVar;
                                    }
                                }
                                l2<S> l2Var4 = this.f6759d;
                                this.f6756a = null;
                                this.f6757b = null;
                                this.f6758c = 4;
                                if (l2Var4.T(this) != coroutineSingletons) {
                                    this.f6759d.d(this.f6760e);
                                    l2<S> l2Var5 = this.f6759d;
                                    this.f6758c = 5;
                                }
                                return coroutineSingletons;
                            }
                            return Unit.f107790a;
                        }
                        if (i10 != 4) {
                            if (i10 != 5) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.n(obj);
                            this.f6759d.Z(0.0f);
                            return Unit.f107790a;
                        }
                        ResultKt.n(obj);
                        this.f6759d.d(this.f6760e);
                        l2<S> l2Var52 = this.f6759d;
                        this.f6758c = 5;
                    }
                    S sI = l2Var.I();
                    aVar.i(null);
                    if (!Intrinsics.g(this.f6760e, sI)) {
                        l2<S> l2Var6 = this.f6759d;
                        this.f6756a = null;
                        this.f6757b = null;
                        this.f6758c = 2;
                        if (l2Var6.F(this) != coroutineSingletons) {
                            l2Var2 = this.f6759d;
                            this.f6758c = 3;
                            if (l2Var2.e0(this) != coroutineSingletons) {
                            }
                        }
                    }
                    return coroutineSingletons;
                } catch (Throwable th) {
                    aVar.i(null);
                    throw th;
                }
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(n3<S> n3Var, l2<S> l2Var, S s10, z0<Float> z0Var, Continuation<? super c> continuation) {
            super(1, continuation);
            this.f6752b = n3Var;
            this.f6753c = l2Var;
            this.f6754d = s10;
            this.f6755e = z0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new c(this.f6752b, this.f6753c, this.f6754d, this.f6755e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f6751a;
            if (i10 == 0) {
                ResultKt.n(obj);
                a aVar = new a(this.f6753c, this.f6754d, this.f6752b, this.f6755e, null);
                this.f6751a = 1;
                if (kotlinx.coroutines.s0.g(aVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            this.f6752b.J();
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((c) create(continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Transition.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.animation.core.SeekableTransitionState", f = "Transition.kt", i = {}, l = {361, 364}, m = "runAnimations", n = {}, s = {}, v = 1)
    static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f6763a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l2<S> f6764b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f6765c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(l2<S> l2Var, Continuation<? super d> continuation) {
            super(continuation);
            this.f6764b = l2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f6763a = obj;
            this.f6765c |= Integer.MIN_VALUE;
            return this.f6764b.T(this);
        }
    }

    /* JADX INFO: compiled from: Transition.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.animation.core.SeekableTransitionState$seekTo$3", f = "Transition.kt", i = {}, l = {496}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f6766a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ S f6767b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ S f6768c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ l2<S> f6769d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ n3<S> f6770e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ float f6771f;

        /* JADX INFO: compiled from: Transition.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.animation.core.SeekableTransitionState$seekTo$3$1", f = "Transition.kt", i = {}, l = {518}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f6772a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f6773b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ S f6774c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ S f6775d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ l2<S> f6776e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ n3<S> f6777f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ float f6778g;

            /* JADX INFO: renamed from: androidx.compose.animation.core.l2$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Transition.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "androidx.compose.animation.core.SeekableTransitionState$seekTo$3$1$1", f = "Transition.kt", i = {}, l = {514}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C0037a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f6779a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ l2<S> f6780b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0037a(l2<S> l2Var, Continuation<? super C0037a> continuation) {
                    super(2, continuation);
                    this.f6780b = l2Var;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0037a(this.f6780b, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f6779a;
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        l2<S> l2Var = this.f6780b;
                        this.f6779a = 1;
                        if (l2Var.T(this) == coroutineSingletons) {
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
                    return ((C0037a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(S s10, S s11, l2<S> l2Var, n3<S> n3Var, float f10, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f6774c = s10;
                this.f6775d = s11;
                this.f6776e = l2Var;
                this.f6777f = n3Var;
                this.f6778g = f10;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f6774c, this.f6775d, this.f6776e, this.f6777f, this.f6778g, continuation);
                aVar.f6773b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f6772a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) this.f6773b;
                    if (Intrinsics.g(this.f6774c, this.f6775d)) {
                        ((l2) this.f6776e).f6738p = null;
                        if (Intrinsics.g(this.f6776e.a(), this.f6774c)) {
                            return Unit.f107790a;
                        }
                    } else {
                        this.f6776e.O();
                    }
                    if (!Intrinsics.g(this.f6774c, this.f6775d)) {
                        this.f6777f.c0(this.f6774c);
                        this.f6777f.T(0L);
                        this.f6776e.f(this.f6774c);
                        this.f6777f.O(this.f6778g);
                    }
                    this.f6776e.Z(this.f6778g);
                    if (((l2) this.f6776e).f6737o.I()) {
                        kotlinx.coroutines.k.f(r0Var, null, null, new C0037a(this.f6776e, null), 3, null);
                    } else {
                        ((l2) this.f6776e).f6736n = Long.MIN_VALUE;
                    }
                    l2<S> l2Var = this.f6776e;
                    this.f6772a = 1;
                    if (l2Var.e0(this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                }
                this.f6776e.W();
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(S s10, S s11, l2<S> l2Var, n3<S> n3Var, float f10, Continuation<? super e> continuation) {
            super(1, continuation);
            this.f6767b = s10;
            this.f6768c = s11;
            this.f6769d = l2Var;
            this.f6770e = n3Var;
            this.f6771f = f10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new e(this.f6767b, this.f6768c, this.f6769d, this.f6770e, this.f6771f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f6766a;
            if (i10 == 0) {
                ResultKt.n(obj);
                a aVar = new a(this.f6767b, this.f6768c, this.f6769d, this.f6770e, this.f6771f, null);
                this.f6766a = 1;
                if (kotlinx.coroutines.s0.g(aVar, this) == coroutineSingletons) {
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
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((e) create(continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Transition.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.animation.core.SeekableTransitionState$snapTo$2", f = "Transition.kt", i = {}, l = {465}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class f extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f6781a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l2<S> f6782b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ S f6783c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ n3<S> f6784d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(l2<S> l2Var, S s10, n3<S> n3Var, Continuation<? super f> continuation) {
            super(1, continuation);
            this.f6782b = l2Var;
            this.f6783c = s10;
            this.f6784d = n3Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new f(this.f6782b, this.f6783c, this.f6784d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f6781a;
            if (i10 == 0) {
                ResultKt.n(obj);
                this.f6782b.G();
                ((l2) this.f6782b).f6736n = Long.MIN_VALUE;
                this.f6782b.Z(0.0f);
                S s10 = this.f6783c;
                float f10 = Intrinsics.g(s10, this.f6782b.a()) ? -4.0f : Intrinsics.g(s10, this.f6782b.b()) ? -5.0f : -3.0f;
                this.f6784d.c0(this.f6783c);
                this.f6784d.T(0L);
                this.f6782b.f(this.f6783c);
                this.f6782b.Z(0.0f);
                this.f6782b.d(this.f6783c);
                this.f6784d.O(f10);
                if (f10 == -3.0f) {
                    l2<S> l2Var = this.f6782b;
                    this.f6781a = 1;
                    if (l2Var.e0(this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            this.f6784d.J();
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((f) create(continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Transition.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.animation.core.SeekableTransitionState", f = "Transition.kt", i = {0, 1}, l = {551, 2189}, m = "waitForComposition", n = {"expectedState", "expectedState"}, s = {"L$0", "L$0"}, v = 1)
    static final class g extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f6785a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f6786b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l2<S> f6787c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f6788d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(l2<S> l2Var, Continuation<? super g> continuation) {
            super(continuation);
            this.f6787c = l2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f6786b = obj;
            this.f6788d |= Integer.MIN_VALUE;
            return this.f6787c.d0(this);
        }
    }

    /* JADX INFO: compiled from: Transition.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.animation.core.SeekableTransitionState", f = "Transition.kt", i = {0, 1}, l = {527, 2189}, m = "waitForCompositionAfterTargetStateChange", n = {"expectedState", "expectedState"}, s = {"L$0", "L$0"}, v = 1)
    static final class h extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f6789a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f6790b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l2<S> f6791c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f6792d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(l2<S> l2Var, Continuation<? super h> continuation) {
            super(continuation);
            this.f6791c = l2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f6790b = obj;
            this.f6792d |= Integer.MIN_VALUE;
            return this.f6791c.e0(this);
        }
    }

    public l2(S s10) {
        super(null);
        this.f6725c = y8.g(s10, null, 2, null);
        this.f6726d = y8.g(s10, null, 2, null);
        this.f6727e = s10;
        this.f6730h = new Function0() { // from class: androidx.compose.animation.core.i2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return l2.S(this.f6650a);
            }
        };
        this.f6732j = a6.b(0.0f);
        this.f6734l = kotlinx.coroutines.sync.g.b(false, 1, null);
        this.f6735m = new b2();
        this.f6736n = Long.MIN_VALUE;
        this.f6737o = new androidx.collection.n2<>(0, 1, null);
        this.f6739q = new Function1() { // from class: androidx.compose.animation.core.j2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return l2.k(this.f6697a, ((Long) obj).longValue());
            }
        };
        this.f6741s = new Function1() { // from class: androidx.compose.animation.core.k2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return l2.C(this.f6709a, ((Long) obj).longValue());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object B(Continuation<? super Unit> continuation) {
        float fJ = h3.J(continuation.getContext());
        if (fJ <= 0.0f) {
            G();
            return Unit.f107790a;
        }
        this.f6740r = fJ;
        Object objZ = androidx.compose.runtime.b4.a(continuation.getContext()).z(this.f6741s, continuation);
        return objZ == CoroutineSingletons.COROUTINE_SUSPENDED ? objZ : Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(l2 l2Var, long j10) {
        long j11 = j10 - l2Var.f6736n;
        l2Var.f6736n = j10;
        long jM0 = MathKt.M0(j11 / ((double) l2Var.f6740r));
        if (l2Var.f6737o.I()) {
            androidx.collection.n2<b> n2Var = l2Var.f6737o;
            Object[] objArr = n2Var.f6297a;
            int i10 = n2Var.f6298b;
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                b bVar = (b) objArr[i12];
                l2Var.R(bVar, jM0);
                bVar.k(true);
            }
            n3<S> n3Var = l2Var.f6728f;
            if (n3Var != null) {
                n3Var.b0();
            }
            androidx.collection.n2<b> n2Var2 = l2Var.f6737o;
            int i13 = n2Var2.f6298b;
            Object[] objArr2 = n2Var2.f6297a;
            IntRange intRangeW1 = RangesKt.W1(0, i13);
            int iJ = intRangeW1.j();
            int iL = intRangeW1.l();
            if (iJ <= iL) {
                while (true) {
                    objArr2[iJ - i11] = objArr2[iJ];
                    if (((b) objArr2[iJ]).h()) {
                        i11++;
                    }
                    if (iJ == iL) {
                        break;
                    }
                    iJ++;
                }
            }
            ArraysKt.M1(objArr2, null, i13 - i11, i13);
            n2Var2.f6298b -= i11;
        }
        b bVar2 = l2Var.f6738p;
        if (bVar2 != null) {
            bVar2.l(l2Var.f6729g);
            l2Var.R(bVar2, jM0);
            l2Var.Z(bVar2.g());
            if (bVar2.g() == 1.0f) {
                l2Var.f6738p = null;
            }
            l2Var.W();
        }
        return Unit.f107790a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object E(l2 l2Var, Object obj, z0 z0Var, Continuation continuation, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            obj = l2Var.f6725c.getValue();
        }
        if ((i10 & 2) != 0) {
            z0Var = null;
        }
        return l2Var.D(obj, z0Var, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object F(Continuation<? super Unit> continuation) {
        if (this.f6736n == Long.MIN_VALUE) {
            Object objF = androidx.compose.runtime.b4.f(this.f6739q, continuation);
            return objF == CoroutineSingletons.COROUTINE_SUSPENDED ? objF : Unit.f107790a;
        }
        Object objB = B(continuation);
        return objB == CoroutineSingletons.COROUTINE_SUSPENDED ? objB : Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G() {
        n3<S> n3Var = this.f6728f;
        if (n3Var != null) {
            n3Var.n();
        }
        this.f6737o.l0();
        if (this.f6738p != null) {
            this.f6738p = null;
            Z(1.0f);
            W();
        }
    }

    private static final Unit H(l2 l2Var, long j10) {
        l2Var.f6736n = j10;
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O() {
        n3<S> n3Var = this.f6728f;
        if (n3Var == null) {
            return;
        }
        b bVar = this.f6738p;
        if (bVar == null) {
            if (this.f6729g <= 0 || this.f6732j.d() == 1.0f || Intrinsics.g(this.f6726d.getValue(), this.f6725c.getValue())) {
                bVar = null;
            } else {
                bVar = new b();
                bVar.p(this.f6732j.d());
                long j10 = this.f6729g;
                bVar.l(j10);
                bVar.j(MathKt.M0((1.0d - ((double) this.f6732j.d())) * j10));
                bVar.f().e(0, this.f6732j.d());
            }
        }
        if (bVar != null) {
            bVar.l(this.f6729g);
            this.f6737o.a0(bVar);
            n3Var.R(bVar);
        }
        this.f6738p = null;
    }

    private final void R(b bVar, long j10) {
        long jE = bVar.e() + j10;
        bVar.n(jE);
        long jB = bVar.b();
        if (jE >= jB) {
            bVar.p(1.0f);
            return;
        }
        w4<r> w4VarA = bVar.a();
        if (w4VarA == null) {
            float f10 = jE / jB;
            bVar.p((f10 * 1.0f) + ((1 - f10) * bVar.f().a(0)));
            return;
        }
        r rVarF = bVar.f();
        r rVar = f6724w;
        r rVarD = bVar.d();
        if (rVarD == null) {
            rVarD = f6723v;
        }
        bVar.p(RangesKt.H(((r) w4VarA.i(jE, rVarF, rVar, rVarD)).a(0), 0.0f, 1.0f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit S(l2 l2Var) {
        n3<S> n3Var = l2Var.f6728f;
        l2Var.f6729g = n3Var != null ? n3Var.z() : 0L;
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object T(Continuation<? super Unit> continuation) {
        d dVar;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i10 = dVar.f6765c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f6765c = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(this, continuation);
            }
        }
        Object obj = dVar.f6763a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = dVar.f6765c;
        if (i11 == 0) {
            ResultKt.n(obj);
            if (this.f6737o.H() && this.f6738p == null) {
                return Unit.f107790a;
            }
            if (h3.J(dVar.getContext()) == 0.0f) {
                G();
                this.f6736n = Long.MIN_VALUE;
                return Unit.f107790a;
            }
            if (this.f6736n == Long.MIN_VALUE) {
                Function1<Long, Unit> function1 = this.f6739q;
                dVar.f6765c = 1;
                if (androidx.compose.runtime.b4.a(dVar.getContext()).z(function1, dVar) != coroutineSingletons) {
                }
            }
            return coroutineSingletons;
        }
        if (i11 != 1 && i11 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.n(obj);
        do {
            if (!this.f6737o.I() && this.f6738p == null) {
                this.f6736n = Long.MIN_VALUE;
                return Unit.f107790a;
            }
            dVar.f6765c = 2;
        } while (B(dVar) != coroutineSingletons);
        return coroutineSingletons;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object V(l2 l2Var, float f10, Object obj, Continuation continuation, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            obj = l2Var.f6725c.getValue();
        }
        return l2Var.U(f10, obj, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void W() {
        n3<S> n3Var = this.f6728f;
        if (n3Var == null) {
            return;
        }
        n3Var.Q(MathKt.M0(((double) this.f6732j.d()) * n3Var.z()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Z(float f10) {
        this.f6732j.A(f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d0(Continuation<? super Unit> continuation) {
        g gVar;
        Object value;
        Object obj;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i10 = gVar.f6788d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f6788d = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(this, continuation);
            }
        }
        Object obj2 = gVar.f6786b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = gVar.f6788d;
        if (i11 == 0) {
            ResultKt.n(obj2);
            value = this.f6725c.getValue();
            kotlinx.coroutines.sync.a aVar = this.f6734l;
            gVar.f6785a = value;
            gVar.f6788d = 1;
            if (a.C1204a.b(aVar, null, gVar, 1, null) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = gVar.f6785a;
            ResultKt.n(obj2);
            if (!Intrinsics.g(obj2, obj)) {
                return Unit.f107790a;
            }
            this.f6736n = Long.MIN_VALUE;
            throw new CancellationException("targetState while waiting for composition");
        }
        Object obj3 = gVar.f6785a;
        ResultKt.n(obj2);
        value = obj3;
        gVar.f6785a = value;
        gVar.f6788d = 2;
        kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(gVar), 1);
        pVar.j0();
        this.f6733k = pVar;
        a.C1204a.d(this.f6734l, null, 1, null);
        Object objX = pVar.x();
        if (objX != coroutineSingletons) {
            obj = value;
            obj2 = objX;
            if (!Intrinsics.g(obj2, obj)) {
            }
        }
        return coroutineSingletons;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e0(Continuation<? super Unit> continuation) {
        h hVar;
        Object value;
        Object obj;
        if (continuation instanceof h) {
            hVar = (h) continuation;
            int i10 = hVar.f6792d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hVar.f6792d = i10 - Integer.MIN_VALUE;
            } else {
                hVar = new h(this, continuation);
            }
        }
        Object obj2 = hVar.f6790b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = hVar.f6792d;
        if (i11 == 0) {
            ResultKt.n(obj2);
            value = this.f6725c.getValue();
            kotlinx.coroutines.sync.a aVar = this.f6734l;
            hVar.f6789a = value;
            hVar.f6792d = 1;
            if (a.C1204a.b(aVar, null, hVar, 1, null) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = hVar.f6789a;
            ResultKt.n(obj2);
            if (!Intrinsics.g(obj2, obj)) {
                this.f6736n = Long.MIN_VALUE;
                throw new CancellationException("snapTo() was canceled because state was changed to " + obj2 + " instead of " + obj);
            }
            return Unit.f107790a;
        }
        Object obj3 = hVar.f6789a;
        ResultKt.n(obj2);
        value = obj3;
        if (Intrinsics.g(value, this.f6727e)) {
            a.C1204a.d(this.f6734l, null, 1, null);
            return Unit.f107790a;
        }
        hVar.f6789a = value;
        hVar.f6792d = 2;
        kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(hVar), 1);
        pVar.j0();
        this.f6733k = pVar;
        a.C1204a.d(this.f6734l, null, 1, null);
        Object objX = pVar.x();
        if (objX != coroutineSingletons) {
            obj = value;
            obj2 = objX;
            if (!Intrinsics.g(obj2, obj)) {
            }
            return Unit.f107790a;
        }
        return coroutineSingletons;
    }

    public static Unit k(l2 l2Var, long j10) {
        l2Var.f6736n = j10;
        return Unit.f107790a;
    }

    @qd.m
    public final Object D(S s10, @qd.m z0<Float> z0Var, @qd.l Continuation<? super Unit> continuation) {
        n3<S> n3Var = this.f6728f;
        if (n3Var == null) {
            return Unit.f107790a;
        }
        Object objE = b2.e(this.f6735m, null, new c(n3Var, this, s10, z0Var, null), continuation, 1, null);
        return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Unit.f107790a;
    }

    public final S I() {
        return this.f6727e;
    }

    @qd.m
    public final kotlinx.coroutines.n<S> J() {
        return this.f6733k;
    }

    @qd.l
    public final kotlinx.coroutines.sync.a K() {
        return this.f6734l;
    }

    @androidx.annotation.x(from = 0.0d, to = 1.0d)
    public final float L() {
        return this.f6732j.d();
    }

    @qd.m
    public final androidx.compose.runtime.snapshots.q0 M() {
        return this.f6731i;
    }

    public final long N() {
        return this.f6729g;
    }

    public final void P() {
        androidx.compose.runtime.snapshots.q0 q0Var = this.f6731i;
        if (q0Var != null) {
            q0Var.m(this, y3.f7027b, this.f6730h);
        }
    }

    public final void Q() {
        long j10 = this.f6729g;
        P();
        long j11 = this.f6729g;
        if (j10 != j11) {
            b bVar = this.f6738p;
            if (bVar == null) {
                if (j11 != 0) {
                    W();
                    return;
                }
                return;
            }
            long jE = bVar.e();
            long j12 = this.f6729g;
            if (jE > j12) {
                G();
                return;
            }
            bVar.l(j12);
            if (bVar.a() == null) {
                bVar.j(MathKt.M0((1.0d - ((double) bVar.f().a(0))) * this.f6729g));
            }
        }
    }

    @qd.m
    public final Object U(@androidx.annotation.x(from = 0.0d, to = 1.0d) float f10, S s10, @qd.l Continuation<? super Unit> continuation) {
        if (0.0f > f10 || f10 > 1.0f) {
            d2.d("Expecting fraction between 0 and 1. Got " + f10);
        }
        n3<S> n3Var = this.f6728f;
        if (n3Var == null) {
            return Unit.f107790a;
        }
        Object objE = b2.e(this.f6735m, null, new e(s10, this.f6725c.getValue(), this, n3Var, f10, null), continuation, 1, null);
        return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Unit.f107790a;
    }

    public final void X(S s10) {
        this.f6727e = s10;
    }

    public final void Y(@qd.m kotlinx.coroutines.n<? super S> nVar) {
        this.f6733k = nVar;
    }

    @Override // androidx.compose.animation.core.z3
    public S a() {
        return (S) this.f6726d.getValue();
    }

    public final void a0(@qd.m androidx.compose.runtime.snapshots.q0 q0Var) {
        if (Intrinsics.g(this.f6731i, q0Var)) {
            return;
        }
        androidx.compose.runtime.snapshots.q0 q0Var2 = this.f6731i;
        if (q0Var2 != null) {
            q0Var2.g(this);
        }
        androidx.compose.runtime.snapshots.q0 q0Var3 = this.f6731i;
        if (q0Var3 != null) {
            q0Var3.u();
        }
        this.f6731i = q0Var;
        if (q0Var != null) {
            q0Var.t();
        }
        P();
    }

    @Override // androidx.compose.animation.core.z3
    public S b() {
        return (S) this.f6725c.getValue();
    }

    public final void b0(long j10) {
        this.f6729g = j10;
    }

    @qd.m
    public final Object c0(S s10, @qd.l Continuation<? super Unit> continuation) {
        n3<S> n3Var = this.f6728f;
        if (n3Var == null) {
            return Unit.f107790a;
        }
        if (Intrinsics.g(this.f6726d.getValue(), s10) && Intrinsics.g(this.f6725c.getValue(), s10)) {
            return Unit.f107790a;
        }
        Object objE = b2.e(this.f6735m, null, new f(this, s10, n3Var, null), continuation, 1, null);
        return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Unit.f107790a;
    }

    @Override // androidx.compose.animation.core.z3
    public void d(S s10) {
        this.f6726d.setValue(s10);
    }

    @Override // androidx.compose.animation.core.z3
    public void f(S s10) {
        this.f6725c.setValue(s10);
    }

    @Override // androidx.compose.animation.core.z3
    public void g(@qd.l n3<S> n3Var) {
        n3<S> n3Var2 = this.f6728f;
        if (!(n3Var2 == null || Intrinsics.g(n3Var, n3Var2))) {
            d2.e("An instance of SeekableTransitionState has been used in different Transitions. Previous instance: " + this.f6728f + ", new instance: " + n3Var);
        }
        this.f6728f = n3Var;
    }

    @Override // androidx.compose.animation.core.z3
    public void h() {
        this.f6728f = null;
        androidx.compose.runtime.snapshots.q0 q0Var = this.f6731i;
        if (q0Var != null) {
            q0Var.g(this);
        }
    }
}