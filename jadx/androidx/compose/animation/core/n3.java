package androidx.compose.animation.core;

import androidx.annotation.c1;
import androidx.compose.animation.core.l2;
import androidx.compose.animation.core.n3;
import androidx.compose.runtime.a6;
import androidx.compose.runtime.a9;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.e8;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.q8;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.t8;
import androidx.compose.runtime.y8;
import java.util.List;
import kotlin.Metadata;
import kotlin.PublishedApi;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: Transition.kt */
/* JADX INFO: loaded from: classes.dex */
@a9
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010 \n\u0002\b\u0007\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0004OKGEB1\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0000\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB#\b\u0011\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\nB\u001b\b\u0010\u0012\u0006\u0010\u000b\u001a\u00028\u0000\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\fB#\b\u0011\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\r\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001bH\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0012H\u0000¢\u0006\u0004\b!\u0010\u0014J\u000f\u0010\"\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\"\u0010\u0014J'\u0010%\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010#\u001a\u00028\u00002\u0006\u0010$\u001a\u00020\u000fH\u0007¢\u0006\u0004\b%\u0010&J\u001b\u0010(\u001a\u00020\u001b2\n\u0010'\u001a\u0006\u0012\u0002\b\u00030\u0000H\u0000¢\u0006\u0004\b(\u0010)J\u001b\u0010*\u001a\u00020\u001b2\n\u0010'\u001a\u0006\u0012\u0002\b\u00030\u0000H\u0000¢\u0006\u0004\b*\u0010)J)\u0010-\u001a\u00020\u001b2\u0018\u0010,\u001a\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u00030+R\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0000¢\u0006\u0004\b-\u0010.J)\u0010/\u001a\u00020\u00122\u0018\u0010,\u001a\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u00030+R\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0000¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\u00122\u0006\u0010#\u001a\u00028\u0000H\u0000¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u00122\u0006\u0010#\u001a\u00028\u0000H\u0001¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020\u00122\u0006\u0010$\u001a\u00020\u000fH\u0000¢\u0006\u0004\b5\u0010 J\u0017\u00108\u001a\u00020\u00122\u0006\u00107\u001a\u000206H\u0000¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u00020\u00122\u0006\u0010:\u001a\u00020\u0016H\u0000¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u0012H\u0000¢\u0006\u0004\b=\u0010\u0014J\u000f\u0010>\u001a\u00020\u0012H\u0000¢\u0006\u0004\b>\u0010\u0014J\u000f\u0010?\u001a\u00020\u0006H\u0016¢\u0006\u0004\b?\u0010@J)\u0010C\u001a\u00020\u00122\u0018\u0010B\u001a\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u00030AR\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0000¢\u0006\u0004\bC\u0010DR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u001d\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00008\u0007¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010@R+\u0010#\u001a\u00028\u00002\u0006\u0010N\u001a\u00028\u00008F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u00102R7\u0010Z\u001a\b\u0012\u0004\u0012\u00028\u00000T2\f\u0010N\u001a\b\u0012\u0004\u0012\u00028\u00000T8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bU\u0010P\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR+\u0010^\u001a\u00020\u000f2\u0006\u0010N\u001a\u00020\u000f8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b-\u0010[\u001a\u0004\b\\\u0010\u0011\"\u0004\b]\u0010 R+\u0010a\u001a\u00020\u000f2\u0006\u0010N\u001a\u00020\u000f8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b(\u0010[\u001a\u0004\b_\u0010\u0011\"\u0004\b`\u0010 R+\u0010f\u001a\u00020\u001b2\u0006\u0010N\u001a\u00020\u001b8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b3\u0010P\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR,\u0010j\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u00030+R\b\u0012\u0004\u0012\u00028\u00000\u00000g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u001e\u0010l\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00000g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010iR+\u0010p\u001a\u00020\u001b2\u0006\u0010N\u001a\u00020\u001b8G@AX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bm\u0010P\u001a\u0004\bn\u0010c\"\u0004\bo\u0010eR\"\u0010s\u001a\u00020\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bq\u0010\"\u001a\u0004\br\u0010\u0011\"\u0004\b\u0001\u0010 R\u001b\u0010v\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010t\u001a\u0004\bu\u0010\u0011R\u001a\u0010y\u001a\u00020\u001b8FX\u0087\u0004¢\u0006\f\u0012\u0004\bx\u0010\u0014\u001a\u0004\bw\u0010cR\u0011\u0010{\u001a\u00028\u00008F¢\u0006\u0006\u001a\u0004\bz\u0010RR\u0011\u0010}\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b|\u0010cR%\u0010$\u001a\u00020\u000f2\u0006\u0010~\u001a\u00020\u000f8G@GX\u0086\u000e¢\u0006\r\u001a\u0004\b\u007f\u0010\u0011\"\u0005\b\u0080\u0001\u0010 R\u001f\u0010\u0084\u0001\u001a\r\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00000\u0081\u00018F¢\u0006\b\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R-\u0010\u0086\u0001\u001a\u001b\u0012\u0016\u0012\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u00030+R\b\u0012\u0004\u0012\u00028\u00000\u00000\u0081\u00018F¢\u0006\b\u001a\u0006\b\u0085\u0001\u0010\u0083\u0001¨\u0006\u0088\u0001²\u0006\r\u0010\u0087\u0001\u001a\u00020\u001b8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/animation/core/n3;", "S", "", "Landroidx/compose/animation/core/z3;", "transitionState", "parentTransition", "", "label", "<init>", "(Landroidx/compose/animation/core/z3;Landroidx/compose/animation/core/n3;Ljava/lang/String;)V", "(Landroidx/compose/animation/core/z3;Ljava/lang/String;)V", "initialState", "(Ljava/lang/Object;Ljava/lang/String;)V", "Landroidx/compose/animation/core/y1;", "(Landroidx/compose/animation/core/y1;Ljava/lang/String;)V", "", "m", "()J", "", "F", "()V", "frameTimeNanos", "", "durationScale", "H", "(JF)V", "scaledPlayTimeNanos", "", "scaleToEnd", "I", "(JZ)V", "K", "(J)V", "G", "J", "targetState", "playTimeNanos", "P", "(Ljava/lang/Object;Ljava/lang/Object;J)V", "transition", "g", "(Landroidx/compose/animation/core/n3;)Z", "N", "Landroidx/compose/animation/core/n3$d;", "animation", "f", "(Landroidx/compose/animation/core/n3$d;)Z", "M", "(Landroidx/compose/animation/core/n3$d;)V", "c0", "(Ljava/lang/Object;)V", "h", "(Ljava/lang/Object;Landroidx/compose/runtime/h0;I)V", "Q", "Landroidx/compose/animation/core/l2$b;", "animationState", "R", "(Landroidx/compose/animation/core/l2$b;)V", "fraction", "O", "(F)V", "n", "b0", "toString", "()Ljava/lang/String;", "Landroidx/compose/animation/core/n3$a;", "deferredAnimation", "L", "(Landroidx/compose/animation/core/n3$a;)V", "a", "Landroidx/compose/animation/core/z3;", "b", "Landroidx/compose/animation/core/n3;", "u", "()Landroidx/compose/animation/core/n3;", "c", "Ljava/lang/String;", "s", "<set-?>", "d", "Landroidx/compose/runtime/e5;", "y", "()Ljava/lang/Object;", "X", "Landroidx/compose/animation/core/n3$b;", "e", "w", "()Landroidx/compose/animation/core/n3$b;", "V", "(Landroidx/compose/animation/core/n3$b;)V", "segment", "Landroidx/compose/runtime/d5;", "C", "Z", "_playTimeNanos", "x", "W", "startTimeNanos", "B", "()Z", "Y", "(Z)V", "updateChildrenNeeded", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "i", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "_animations", "j", "_transitions", "k", "E", "U", "isSeeking", "l", "t", "lastSeekedTimeNanos", "Landroidx/compose/runtime/d9;", "z", "totalDurationNanos", "q", "r", "hasInitialValueAnimations", "p", "currentState", "D", "isRunning", "value", "v", "T", "", "A", "()Ljava/util/List;", "transitions", "o", "animations", "runFrameLoop", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/Transition\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 SnapshotLongState.kt\nandroidx/compose/runtime/SnapshotLongStateKt__SnapshotLongStateKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 7 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 9 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,2188:1\n85#2:2189\n117#2,2:2190\n85#2:2192\n117#2,2:2193\n85#2:2201\n117#2,2:2202\n85#2:2204\n117#2,2:2205\n85#2:2221\n85#2:2357\n79#3:2195\n112#3,2:2196\n79#3:2198\n112#3,2:2199\n103#4:2207\n35#4,5:2208\n104#4:2213\n103#4:2214\n35#4,5:2215\n104#4:2220\n35#4,5:2222\n35#4,5:2227\n35#4,5:2232\n35#4,5:2237\n35#4,5:2242\n35#4,5:2247\n35#4,5:2252\n35#4,5:2257\n35#4,5:2288\n35#4,5:2293\n35#4,5:2298\n35#4,5:2303\n35#4,5:2308\n35#4,5:2313\n35#4,5:2318\n35#4,5:2323\n35#4,5:2328\n35#4,5:2333\n270#4,2:2338\n35#4,5:2340\n272#4:2345\n35#4,5:2346\n1047#5,6:2262\n1047#5,3:2275\n1050#5,3:2279\n1047#5,6:2282\n615#6:2268\n612#6,6:2269\n613#7:2278\n1#8:2351\n68#9,5:2352\n*S KotlinDebug\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/Transition\n*L\n943#1:2189\n943#1:2190,2\n950#1:2192\n950#1:2193,2\n980#1:2201\n980#1:2202,2\n996#1:2204\n996#1:2205,2\n1023#1:2221\n1207#1:2357\n957#1:2195\n957#1:2196,2\n977#1:2198\n977#1:2199,2\n1012#1:2207\n1012#1:2208,5\n1012#1:2213\n1013#1:2214\n1013#1:2215,5\n1013#1:2220\n1027#1:2222,5\n1028#1:2227,5\n1061#1:2232,5\n1070#1:2237,5\n1108#1:2242,5\n1146#1:2247,5\n1159#1:2252,5\n1193#1:2257,5\n1250#1:2288,5\n1251#1:2293,5\n1266#1:2298,5\n1267#1:2303,5\n1275#1:2308,5\n1276#1:2313,5\n1281#1:2318,5\n1282#1:2323,5\n1292#1:2328,5\n1293#1:2333,5\n1297#1:2338,2\n1297#1:2340,5\n1297#1:2345\n1306#1:2346,5\n1207#1:2262,6\n1215#1:2275,3\n1215#1:2279,3\n1216#1:2282,6\n1215#1:2268\n1215#1:2269,6\n1215#1:2278\n1232#1:2352,5\n*E\n"})
public final class n3<S> {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f6831n = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final z3<S> f6832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final n3<?> f6833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final String f6834c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f6835d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f6836e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.d5 f6837f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.d5 f6838g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f6839h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final SnapshotStateList<n3<S>.d<?, ?>> f6840i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final SnapshotStateList<n3<?>> f6841j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f6842k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f6843l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final d9 f6844m;

    /* JADX INFO: compiled from: Transition.kt */
    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\u0004\u0018\u0000*\u0004\b\u0001\u0010\u0001*\b\b\u0002\u0010\u0003*\u00020\u00022\u00020\u0004:\u0001\u0015B%\b\u0000\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ[\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00010\u00142#\u0010\u000f\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r0\u000b¢\u0006\u0002\b\u000e2!\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00028\u00010\u000b¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u0018\u0010\u0019R#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R{\u0010(\u001a*\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0018\u00010!R\u0018\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0000R\b\u0012\u0004\u0012\u00028\u00000\"2.\u0010#\u001a*\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0018\u00010!R\u0018\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0000R\b\u0012\u0004\u0012\u00028\u00000\"8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010$\u001a\u0004\b\u001d\u0010%\"\u0004\b&\u0010'¨\u0006)"}, d2 = {"Landroidx/compose/animation/core/n3$a;", "T", "Landroidx/compose/animation/core/v;", "V", "", "Landroidx/compose/animation/core/b4;", "typeConverter", "", "label", "<init>", "(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/core/b4;Ljava/lang/String;)V", "Lkotlin/Function1;", "Landroidx/compose/animation/core/n3$b;", "Landroidx/compose/animation/core/z0;", "Lkotlin/ExtensionFunctionType;", "transitionSpec", "Lkotlin/ParameterName;", "name", "state", "targetValueByState", "Landroidx/compose/runtime/d9;", "a", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/d9;", "", "f", "()V", "Landroidx/compose/animation/core/b4;", "d", "()Landroidx/compose/animation/core/b4;", "b", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "Landroidx/compose/animation/core/n3$a$a;", "Landroidx/compose/animation/core/n3;", "<set-?>", "Landroidx/compose/runtime/e5;", "()Landroidx/compose/animation/core/n3$a$a;", "e", "(Landroidx/compose/animation/core/n3$a$a;)V", "data", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.annotation.c1({c1.a.LIBRARY})
    @SourceDebugExtension({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/Transition$DeferredAnimation\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,2188:1\n85#2:2189\n117#2,2:2190\n*S KotlinDebug\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/Transition$DeferredAnimation\n*L\n1646#1:2189\n1646#1:2190,2\n*E\n"})
    public final class a<T, V extends v> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final b4<T, V> f6845a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final String f6846b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private final androidx.compose.runtime.e5 f6847c = y8.g(null, null, 2, null);

        /* JADX INFO: renamed from: androidx.compose.animation.core.n3$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Transition.kt */
        @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0012\b\u0080\u0004\u0018\u0000*\u0004\b\u0003\u0010\u0001*\b\b\u0004\u0010\u0003*\u00020\u00022\b\u0012\u0004\u0012\u00028\u00030\u0004Bm\u0012\u001c\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u00040\u0005R\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012#\u0010\f\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00030\n0\b¢\u0006\u0002\b\u000b\u0012!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00028\u00030\b¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0015\u001a\u00020\u00142\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0004\b\u0015\u0010\u0016R-\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u00040\u0005R\b\u0012\u0004\u0012\u00028\u00000\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR?\u0010\f\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00030\n0\b¢\u0006\u0002\b\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R=\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00028\u00030\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001c\u001a\u0004\b!\u0010\u001e\"\u0004\b\"\u0010 R\u0014\u0010%\u001a\u00028\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006&"}, d2 = {"Landroidx/compose/animation/core/n3$a$a;", "T", "Landroidx/compose/animation/core/v;", "V", "Landroidx/compose/runtime/d9;", "Landroidx/compose/animation/core/n3$d;", "Landroidx/compose/animation/core/n3;", "animation", "Lkotlin/Function1;", "Landroidx/compose/animation/core/n3$b;", "Landroidx/compose/animation/core/z0;", "Lkotlin/ExtensionFunctionType;", "transitionSpec", "Lkotlin/ParameterName;", "name", "state", "targetValueByState", "<init>", "(Landroidx/compose/animation/core/n3$a;Landroidx/compose/animation/core/n3$d;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "segment", "", "X", "(Landroidx/compose/animation/core/n3$b;)V", "a", "Landroidx/compose/animation/core/n3$d;", "c", "()Landroidx/compose/animation/core/n3$d;", "b", "Lkotlin/jvm/functions/Function1;", "z", "()Lkotlin/jvm/functions/Function1;", "Q", "(Lkotlin/jvm/functions/Function1;)V", "w", "M", "getValue", "()Ljava/lang/Object;", "value", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public final class C0038a<T, V extends v> implements d9<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @qd.l
            private final n3<S>.d<T, V> f6849a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @qd.l
            private Function1<? super b<S>, ? extends z0<T>> f6850b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            @qd.l
            private Function1<? super S, ? extends T> f6851c;

            public C0038a(@qd.l n3<S>.d<T, V> dVar, @qd.l Function1<? super b<S>, ? extends z0<T>> function1, @qd.l Function1<? super S, ? extends T> function12) {
                this.f6849a = dVar;
                this.f6850b = function1;
                this.f6851c = function12;
            }

            public final void M(@qd.l Function1<? super S, ? extends T> function1) {
                this.f6851c = function1;
            }

            public final void Q(@qd.l Function1<? super b<S>, ? extends z0<T>> function1) {
                this.f6850b = function1;
            }

            public final void X(@qd.l b<S> bVar) {
                T tInvoke = this.f6851c.invoke(bVar.j());
                if (!n3.this.E()) {
                    this.f6849a.w0(tInvoke, this.f6850b.invoke(bVar));
                } else {
                    this.f6849a.u0(this.f6851c.invoke(bVar.l()), tInvoke, this.f6850b.invoke(bVar));
                }
            }

            @qd.l
            public final n3<S>.d<T, V> c() {
                return this.f6849a;
            }

            @Override // androidx.compose.runtime.d9
            public T getValue() {
                X(n3.this.w());
                return this.f6849a.getValue();
            }

            @qd.l
            public final Function1<S, T> w() {
                return this.f6851c;
            }

            @qd.l
            public final Function1<b<S>, z0<T>> z() {
                return this.f6850b;
            }
        }

        public a(@qd.l b4<T, V> b4Var, @qd.l String str) {
            this.f6845a = b4Var;
            this.f6846b = str;
        }

        @qd.l
        public final d9<T> a(@qd.l Function1<? super b<S>, ? extends z0<T>> function1, @qd.l Function1<? super S, ? extends T> function12) {
            n3<S>.C0038a<T, V>.a<T, V> c0038aB = b();
            if (c0038aB == null) {
                n3<S> n3Var = n3.this;
                c0038aB = new C0038a<>(n3Var.new d(function12.invoke(n3Var.p()), q.i(this.f6845a, function12.invoke(n3.this.p())), this.f6845a, this.f6846b), function1, function12);
                n3<S> n3Var2 = n3.this;
                e(c0038aB);
                n3Var2.f(c0038aB.c());
            }
            n3<S> n3Var3 = n3.this;
            c0038aB.M(function12);
            c0038aB.Q(function1);
            c0038aB.X(n3Var3.w());
            return c0038aB;
        }

        @qd.m
        public final n3<S>.C0038a<T, V>.a<T, V> b() {
            return (C0038a) this.f6847c.getValue();
        }

        @qd.l
        public final String c() {
            return this.f6846b;
        }

        @qd.l
        public final b4<T, V> d() {
            return this.f6845a;
        }

        public final void e(@qd.m n3<S>.C0038a<T, V>.a<T, V> c0038a) {
            this.f6847c.setValue(c0038a);
        }

        public final void f() {
            n3<S>.C0038a<T, V>.a<T, V> c0038aB = b();
            if (c0038aB != null) {
                n3<S> n3Var = n3.this;
                c0038aB.c().u0(c0038aB.w().invoke(n3Var.w().l()), c0038aB.w().invoke(n3Var.w().j()), c0038aB.z().invoke(n3Var.w()));
            }
        }
    }

    /* JADX INFO: compiled from: Transition.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\bf\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002J\u001c\u0010\u0005\u001a\u00020\u0004*\u00028\u00012\u0006\u0010\u0003\u001a\u00028\u0001H\u0096\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00028\u00018&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00028\u00018&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Landroidx/compose/animation/core/n3$b;", "S", "", "targetState", "", "f", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "l", "()Ljava/lang/Object;", "initialState", "j", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface b<S> {

        /* JADX INFO: compiled from: Transition.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a {
            @Deprecated
            public static <S> boolean a(@qd.l b<S> bVar, S s10, S s11) {
                return b.super.f(s10, s11);
            }
        }

        default boolean f(S s10, S s11) {
            return Intrinsics.g(s10, l()) && Intrinsics.g(s11, j());
        }

        S j();

        S l();
    }

    /* JADX INFO: compiled from: Transition.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00028\u0001\u0012\u0006\u0010\u0004\u001a\u00028\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0003\u001a\u00028\u00018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00028\u00018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012¨\u0006\u0015"}, d2 = {"Landroidx/compose/animation/core/n3$c;", "S", "Landroidx/compose/animation/core/n3$b;", "initialState", "targetState", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Ljava/lang/Object;", "l", "()Ljava/lang/Object;", "b", "j", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class c<S> implements b<S> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final S f6853a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final S f6854b;

        public c(S s10, S s11) {
            this.f6853a = s10;
            this.f6854b = s11;
        }

        public boolean equals(@qd.m Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.g(this.f6853a, bVar.l()) && Intrinsics.g(this.f6854b, bVar.j());
        }

        public int hashCode() {
            S s10 = this.f6853a;
            int iHashCode = (s10 != null ? s10.hashCode() : 0) * 31;
            S s11 = this.f6854b;
            return iHashCode + (s11 != null ? s11.hashCode() : 0);
        }

        @Override // androidx.compose.animation.core.n3.b
        public S j() {
            return this.f6854b;
        }

        @Override // androidx.compose.animation.core.n3.b
        public S l() {
            return this.f6853a;
        }
    }

    /* JADX INFO: compiled from: Transition.kt */
    @a9
    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b0\b\u0087\u0004\u0018\u0000*\u0004\b\u0001\u0010\u0001*\b\b\u0002\u0010\u0003*\u00020\u00022\b\u0012\u0004\u0012\u00028\u00010\u0004B5\b\u0000\u0012\u0006\u0010\u0005\u001a\u00028\u0001\u0012\u0006\u0010\u0006\u001a\u00028\u0002\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0005\u001a\u00028\u00012\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u001b\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020 H\u0000¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000fH\u0000¢\u0006\u0004\b$\u0010\u001aJ\u000f\u0010%\u001a\u00020\tH\u0016¢\u0006\u0004\b%\u0010&J%\u0010*\u001a\u00020\u000f2\u0006\u0010'\u001a\u00028\u00012\f\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00010(H\u0000¢\u0006\u0004\b*\u0010+J-\u0010,\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00028\u00012\u0006\u0010'\u001a\u00028\u00012\f\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00010(H\u0000¢\u0006\u0004\b,\u0010-R#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00078\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u0010&R+\u0010'\u001a\u00028\u00012\u0006\u00105\u001a\u00028\u00018B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b$\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00028\u00010;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R7\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00010(2\f\u00105\u001a\b\u0012\u0004\u0012\u00028\u00010(8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b?\u00106\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CRC\u0010J\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020D2\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020D8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bE\u00106\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR$\u0010P\u001a\u0004\u0018\u00010 8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010#R$\u0010S\u001a\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR+\u0010Y\u001a\u00020\r2\u0006\u00105\u001a\u00020\r8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bT\u00106\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR+\u0010_\u001a\u00020\u001c2\u0006\u00105\u001a\u00020\u001c8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010\u001fR\u0016\u0010a\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u00107R+\u0010e\u001a\u00028\u00012\u0006\u00105\u001a\u00028\u00018V@PX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bb\u00106\u001a\u0004\bc\u00108\"\u0004\bd\u0010:R\u0016\u0010h\u001a\u00028\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR+\u0010n\u001a\u00020\u00122\u0006\u00105\u001a\u00020\u00128@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010\u0018R\u0016\u0010p\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u00107R\u001a\u0010s\u001a\b\u0012\u0004\u0012\u00028\u00010(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010r¨\u0006t"}, d2 = {"Landroidx/compose/animation/core/n3$d;", "T", "Landroidx/compose/animation/core/v;", "V", "Landroidx/compose/runtime/d9;", "initialValue", "initialVelocityVector", "Landroidx/compose/animation/core/b4;", "typeConverter", "", "label", "<init>", "(Landroidx/compose/animation/core/n3;Ljava/lang/Object;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/b4;Ljava/lang/String;)V", "", "isInterrupted", "", "s0", "(Ljava/lang/Object;Z)V", "", "playTimeNanos", "scaleToEnd", "c0", "(JZ)V", "f0", "(J)V", "v0", "()V", "d0", "", "fraction", "e0", "(F)V", "Landroidx/compose/animation/core/l2$b;", "animationState", "k0", "(Landroidx/compose/animation/core/l2$b;)V", "c", "toString", "()Ljava/lang/String;", "targetValue", "Landroidx/compose/animation/core/z0;", "animationSpec", "w0", "(Ljava/lang/Object;Landroidx/compose/animation/core/z0;)V", "u0", "(Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/z0;)V", "a", "Landroidx/compose/animation/core/b4;", "a0", "()Landroidx/compose/animation/core/b4;", "b", "Ljava/lang/String;", "X", "<set-?>", "Landroidx/compose/runtime/e5;", "Z", "()Ljava/lang/Object;", "n0", "(Ljava/lang/Object;)V", "Landroidx/compose/animation/core/s2;", "d", "Landroidx/compose/animation/core/s2;", "defaultSpring", "e", "z", "()Landroidx/compose/animation/core/z0;", "h0", "(Landroidx/compose/animation/core/z0;)V", "Landroidx/compose/animation/core/i3;", "f", "w", "()Landroidx/compose/animation/core/i3;", "g0", "(Landroidx/compose/animation/core/i3;)V", "animation", "g", "Landroidx/compose/animation/core/l2$b;", "Q", "()Landroidx/compose/animation/core/l2$b;", "l0", "initialValueState", "h", "Landroidx/compose/animation/core/i3;", "initialValueAnimation", "i", "b0", "()Z", "j0", "(Z)V", "isFinished", "j", "Landroidx/compose/runtime/b5;", "Y", "()F", "m0", "resetSnapValue", "k", "useOnlyInitialValue", "l", "getValue", "o0", "value", "m", "Landroidx/compose/animation/core/v;", "velocityVector", "n", "Landroidx/compose/runtime/d5;", "M", "()J", "i0", "durationNanos", "o", "isSeeking", "p", "Landroidx/compose/animation/core/z0;", "interruptionSpec", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/Transition$TransitionAnimationState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 4 SnapshotLongState.kt\nandroidx/compose/runtime/SnapshotLongStateKt__SnapshotLongStateKt\n*L\n1#1,2188:1\n85#2:2189\n117#2,2:2190\n85#2:2192\n117#2,2:2193\n85#2:2195\n117#2,2:2196\n85#2:2198\n117#2,2:2199\n85#2:2204\n117#2,2:2205\n80#3:2201\n113#3,2:2202\n79#4:2207\n112#4,2:2208\n*S KotlinDebug\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/Transition$TransitionAnimationState\n*L\n1330#1:2189\n1330#1:2190,2\n1338#1:2192\n1338#1:2193,2\n1346#1:2195\n1346#1:2196,2\n1360#1:2198\n1360#1:2199,2\n1373#1:2204\n1373#1:2205,2\n1361#1:2201\n1361#1:2202,2\n1377#1:2207\n1377#1:2208,2\n*E\n"})
    public final class d<T, V extends v> implements d9<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final b4<T, V> f6855a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final String f6856b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private final androidx.compose.runtime.e5 f6857c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private final s2<T> f6858d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        private final androidx.compose.runtime.e5 f6859e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.l
        private final androidx.compose.runtime.e5 f6860f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.m
        private l2.b f6861g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @qd.m
        private i3<T, V> f6862h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @qd.l
        private final androidx.compose.runtime.e5 f6863i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @qd.l
        private final androidx.compose.runtime.b5 f6864j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f6865k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @qd.l
        private final androidx.compose.runtime.e5 f6866l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @qd.l
        private V f6867m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        @qd.l
        private final androidx.compose.runtime.d5 f6868n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f6869o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        @qd.l
        private final z0<T> f6870p;

        public d(T t10, @qd.l V v10, @qd.l b4<T, V> b4Var, @qd.l String str) {
            T tInvoke;
            this.f6855a = b4Var;
            this.f6856b = str;
            androidx.compose.runtime.e5 e5VarG = y8.g(t10, null, 2, null);
            this.f6857c = e5VarG;
            s2<T> s2VarR = o.r(0.0f, 0.0f, null, 7, null);
            this.f6858d = s2VarR;
            this.f6859e = y8.g(s2VarR, null, 2, null);
            this.f6860f = y8.g(new i3(z(), b4Var, t10, ((q8) e5VarG).getValue(), v10), null, 2, null);
            this.f6863i = y8.g(Boolean.TRUE, null, 2, null);
            this.f6864j = a6.b(-1.0f);
            this.f6866l = y8.g(t10, null, 2, null);
            this.f6867m = v10;
            this.f6868n = e8.b(w().e());
            Float f10 = l5.i().get(b4Var);
            if (f10 != null) {
                float fFloatValue = f10.floatValue();
                V vInvoke = b4Var.a().invoke(t10);
                int iB = vInvoke.b();
                for (int i10 = 0; i10 < iB; i10++) {
                    vInvoke.e(i10, fFloatValue);
                }
                tInvoke = this.f6855a.b().invoke(vInvoke);
            } else {
                tInvoke = null;
            }
            this.f6870p = o.r(0.0f, 0.0f, tInvoke, 3, null);
        }

        private final T Z() {
            return this.f6857c.getValue();
        }

        private final void g0(i3<T, V> i3Var) {
            this.f6860f.setValue(i3Var);
        }

        private final void h0(z0<T> z0Var) {
            this.f6859e.setValue(z0Var);
        }

        private final void n0(T t10) {
            this.f6857c.setValue(t10);
        }

        private final void s0(T t10, boolean z10) {
            i3<T, V> i3Var = this.f6862h;
            if (Intrinsics.g(i3Var != null ? i3Var.c() : null, this.f6857c.getValue())) {
                g0(new i3<>(this.f6870p, this.f6855a, t10, t10, this.f6867m.c()));
                this.f6865k = true;
                i0(w().e());
            } else {
                z0<T> z0VarZ = (!z10 || this.f6869o || (z() instanceof s2)) ? z() : this.f6870p;
                g0(new i3<>(n3.this.v() <= 0 ? z0VarZ : new t2(z0VarZ, n3.this.v()), this.f6855a, t10, this.f6857c.getValue(), this.f6867m));
                i0(w().e());
                this.f6865k = false;
                n3.this.F();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        static void t0(d dVar, Object obj, boolean z10, int i10, Object obj2) {
            if ((i10 & 1) != 0) {
                obj = dVar.f6866l.getValue();
            }
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            dVar.s0(obj, z10);
        }

        public final long M() {
            return this.f6868n.j();
        }

        @qd.m
        public final l2.b Q() {
            return this.f6861g;
        }

        @qd.l
        public final String X() {
            return this.f6856b;
        }

        public final float Y() {
            return this.f6864j.d();
        }

        @qd.l
        public final b4<T, V> a0() {
            return this.f6855a;
        }

        public final boolean b0() {
            return ((Boolean) this.f6863i.getValue()).booleanValue();
        }

        public final void c() {
            this.f6862h = null;
            this.f6861g = null;
            this.f6865k = false;
        }

        public final void c0(long j10, boolean z10) {
            if (z10) {
                j10 = w().e();
            }
            o0(w().g(j10));
            this.f6867m = (V) w().i(j10);
            if (w().d(j10)) {
                j0(true);
            }
        }

        public final void d0() {
            m0(-2.0f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void e0(float f10) {
            if (f10 != -4.0f && f10 != -5.0f) {
                m0(f10);
                return;
            }
            i3<T, V> i3Var = this.f6862h;
            if (i3Var != null) {
                w().n(i3Var.c());
                this.f6861g = null;
                this.f6862h = null;
            }
            Object objK = f10 == -4.0f ? w().k() : w().c();
            w().n(objK);
            w().o(objK);
            o0(objK);
            i0(w().e());
        }

        public final void f0(long j10) {
            if (this.f6864j.d() == -1.0f) {
                this.f6869o = true;
                if (Intrinsics.g(w().c(), w().k())) {
                    o0(w().c());
                } else {
                    o0(w().g(j10));
                    this.f6867m = (V) w().i(j10);
                }
            }
        }

        @Override // androidx.compose.runtime.d9
        public T getValue() {
            return this.f6866l.getValue();
        }

        public final void i0(long j10) {
            this.f6868n.U(j10);
        }

        public final void j0(boolean z10) {
            this.f6863i.setValue(Boolean.valueOf(z10));
        }

        public final void k0(@qd.l l2.b bVar) {
            if (!Intrinsics.g(w().c(), w().k())) {
                this.f6862h = w();
                this.f6861g = bVar;
            }
            g0(new i3<>(this.f6870p, this.f6855a, this.f6866l.getValue(), this.f6866l.getValue(), this.f6867m.c()));
            i0(w().e());
            this.f6865k = true;
        }

        public final void l0(@qd.m l2.b bVar) {
            this.f6861g = bVar;
        }

        public final void m0(float f10) {
            this.f6864j.A(f10);
        }

        public void o0(T t10) {
            this.f6866l.setValue(t10);
        }

        @qd.l
        public String toString() {
            return "current value: " + this.f6866l.getValue() + ", target: " + this.f6857c.getValue() + ", spec: " + z();
        }

        public final void u0(T t10, T t11, @qd.l z0<T> z0Var) {
            n0(t11);
            h0(z0Var);
            if (Intrinsics.g(w().k(), t10) && Intrinsics.g(w().c(), t11)) {
                return;
            }
            t0(this, t10, false, 2, null);
        }

        public final void v0() {
            i3<T, V> i3Var;
            l2.b bVar = this.f6861g;
            if (bVar == null || (i3Var = this.f6862h) == null) {
                return;
            }
            long jM0 = MathKt.M0(bVar.c() * ((double) bVar.g()));
            T tG = i3Var.g(jM0);
            if (this.f6865k) {
                w().o(tG);
            }
            w().n(tG);
            i0(w().e());
            if (this.f6864j.d() == -2.0f || this.f6865k) {
                o0(tG);
            } else {
                f0(n3.this.v());
            }
            if (jM0 < bVar.c()) {
                bVar.k(false);
            } else {
                this.f6861g = null;
                this.f6862h = null;
            }
        }

        @qd.l
        public final i3<T, V> w() {
            return (i3) this.f6860f.getValue();
        }

        public final void w0(T t10, @qd.l z0<T> z0Var) {
            if (this.f6865k) {
                i3<T, V> i3Var = this.f6862h;
                if (Intrinsics.g(t10, i3Var != null ? i3Var.c() : null)) {
                    return;
                }
            }
            if (Intrinsics.g(this.f6857c.getValue(), t10) && this.f6864j.d() == -1.0f) {
                return;
            }
            n0(t10);
            h0(z0Var);
            s0(this.f6864j.d() == -3.0f ? t10 : this.f6866l.getValue(), !b0());
            j0(this.f6864j.d() == -3.0f);
            if (this.f6864j.d() >= 0.0f) {
                o0(w().g((long) (this.f6864j.d() * w().e())));
            } else if (this.f6864j.d() == -3.0f) {
                o0(t10);
            }
            this.f6865k = false;
            m0(-1.0f);
        }

        @qd.l
        public final z0<T> z() {
            return (z0) this.f6859e.getValue();
        }
    }

    /* JADX INFO: compiled from: Transition.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.animation.core.Transition$animateTo$1$1$1", f = "Transition.kt", i = {0, 0}, l = {1222}, m = "invokeSuspend", n = {"$this$launch", "durationScale"}, s = {"L$0", "F$0"}, v = 1)
    static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f6872a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6873b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f6874c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ n3<S> f6875d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(n3<S> n3Var, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f6875d = n3Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit n(n3 n3Var, float f10, long j10) {
            if (!n3Var.E()) {
                n3Var.H(j10, f10);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.f6875d, continuation);
            eVar.f6874c = obj;
            return eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            final float fJ;
            kotlinx.coroutines.r0 r0Var;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f6873b;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.r0 r0Var2 = (kotlinx.coroutines.r0) this.f6874c;
                fJ = h3.J(r0Var2.getCoroutineContext());
                r0Var = r0Var2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fJ = this.f6872a;
                r0Var = (kotlinx.coroutines.r0) this.f6874c;
                ResultKt.n(obj);
            }
            while (kotlinx.coroutines.s0.k(r0Var)) {
                final n3<S> n3Var = this.f6875d;
                Function1 function1 = new Function1() { // from class: androidx.compose.animation.core.o3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return n3.e.n(n3Var, fJ, ((Long) obj2).longValue());
                    }
                };
                this.f6874c = r0Var;
                this.f6872a = fJ;
                this.f6873b = 1;
                if (androidx.compose.runtime.b4.a(getContext()).z(function1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((e) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 Transition.kt\nandroidx/compose/animation/core/Transition\n*L\n1#1,629:1\n1232#2:630\n*E\n"})
    public static final class f implements androidx.compose.runtime.r1 {
        @Override // androidx.compose.runtime.r1
        public void dispose() {
        }
    }

    public n3(@qd.l z3<S> z3Var, @qd.m n3<?> n3Var, @qd.m String str) {
        this.f6832a = z3Var;
        this.f6833b = n3Var;
        this.f6834c = str;
        this.f6835d = y8.g(z3Var.a(), null, 2, null);
        this.f6836e = y8.g(new c(z3Var.a(), z3Var.a()), null, 2, null);
        this.f6837f = e8.b(0L);
        this.f6838g = e8.b(Long.MIN_VALUE);
        Boolean bool = Boolean.FALSE;
        this.f6839h = y8.g(bool, null, 2, null);
        this.f6840i = new SnapshotStateList<>();
        this.f6841j = new SnapshotStateList<>();
        this.f6842k = y8.g(bool, null, 2, null);
        this.f6844m = t8.e(new Function0() { // from class: androidx.compose.animation.core.m3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Long.valueOf(n3.d(this.f6816a));
            }
        });
        z3Var.g(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean B() {
        return ((Boolean) this.f6839h.getValue()).booleanValue();
    }

    private final long C() {
        return this.f6837f.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F() {
        Y(true);
        if (E()) {
            SnapshotStateList<n3<S>.d<?, ?>> snapshotStateList = this.f6840i;
            int size = snapshotStateList.size();
            long jMax = 0;
            for (int i10 = 0; i10 < size; i10++) {
                n3<S>.d<?, ?> dVar = snapshotStateList.get(i10);
                jMax = Math.max(jMax, dVar.M());
                dVar.f0(this.f6843l);
            }
            Y(false);
        }
    }

    private final void V(b<S> bVar) {
        this.f6836e.setValue(bVar);
    }

    private final void Y(boolean z10) {
        this.f6839h.setValue(Boolean.valueOf(z10));
    }

    private final void Z(long j10) {
        this.f6837f.U(j10);
    }

    private static final long a0(n3 n3Var) {
        return n3Var.m();
    }

    public static long d(n3 n3Var) {
        return n3Var.m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(n3 n3Var) {
        return !Intrinsics.g(n3Var.f6835d.getValue(), n3Var.f6832a.a()) || n3Var.D() || n3Var.B();
    }

    private static final boolean j(d9<Boolean> d9Var) {
        return d9Var.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.runtime.r1 k(kotlinx.coroutines.r0 r0Var, n3 n3Var, androidx.compose.runtime.s1 s1Var) {
        kotlinx.coroutines.k.f(r0Var, null, kotlinx.coroutines.t0.UNDISPATCHED, new e(n3Var, null), 1, null);
        return new f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(n3 n3Var, Object obj, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        n3Var.h(obj, h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    private final long m() {
        SnapshotStateList<n3<S>.d<?, ?>> snapshotStateList = this.f6840i;
        int size = snapshotStateList.size();
        long jMax = 0;
        for (int i10 = 0; i10 < size; i10++) {
            jMax = Math.max(jMax, snapshotStateList.get(i10).M());
        }
        SnapshotStateList<n3<?>> snapshotStateList2 = this.f6841j;
        int size2 = snapshotStateList2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            jMax = Math.max(jMax, snapshotStateList2.get(i11).m());
        }
        return jMax;
    }

    @p1
    public static /* synthetic */ void r() {
    }

    @qd.l
    public final List<n3<?>> A() {
        return this.f6841j;
    }

    public final boolean D() {
        return this.f6838g.j() != Long.MIN_VALUE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @androidx.annotation.c1({c1.a.LIBRARY})
    public final boolean E() {
        return ((Boolean) this.f6842k.getValue()).booleanValue();
    }

    public final void G() {
        J();
        this.f6832a.h();
    }

    public final void H(long j10, float f10) {
        if (this.f6838g.j() == Long.MIN_VALUE) {
            K(j10);
        }
        long j11 = j10 - this.f6838g.j();
        if (f10 != 0.0f) {
            j11 = MathKt.M0(j11 / ((double) f10));
        }
        T(j11);
        I(j11, f10 == 0.0f);
    }

    public final void I(long j10, boolean z10) {
        boolean z11 = true;
        if (this.f6838g.j() == Long.MIN_VALUE) {
            K(j10);
        } else if (!this.f6832a.c()) {
            this.f6832a.e(true);
        }
        Y(false);
        SnapshotStateList<n3<S>.d<?, ?>> snapshotStateList = this.f6840i;
        int iM = snapshotStateList.m();
        for (int i10 = 0; i10 < iM; i10++) {
            n3<S>.d<?, ?> dVar = snapshotStateList.get(i10);
            if (!dVar.b0()) {
                dVar.c0(j10, z10);
            }
            if (!dVar.b0()) {
                z11 = false;
            }
        }
        SnapshotStateList<n3<?>> snapshotStateList2 = this.f6841j;
        int iM2 = snapshotStateList2.m();
        for (int i11 = 0; i11 < iM2; i11++) {
            n3<?> n3Var = snapshotStateList2.get(i11);
            if (!Intrinsics.g(n3Var.f6835d.getValue(), n3Var.f6832a.a())) {
                n3Var.I(j10, z10);
            }
            if (!Intrinsics.g(n3Var.f6835d.getValue(), n3Var.f6832a.a())) {
                z11 = false;
            }
        }
        if (z11) {
            J();
        }
    }

    public final void J() {
        W(Long.MIN_VALUE);
        z3<S> z3Var = this.f6832a;
        if (z3Var instanceof y1) {
            ((y1) z3Var).d(this.f6835d.getValue());
        }
        T(0L);
        this.f6832a.e(false);
        SnapshotStateList<n3<?>> snapshotStateList = this.f6841j;
        int iM = snapshotStateList.m();
        for (int i10 = 0; i10 < iM; i10++) {
            snapshotStateList.get(i10).J();
        }
    }

    public final void K(long j10) {
        W(j10);
        this.f6832a.e(true);
    }

    public final void L(@qd.l n3<S>.a<?, ?> aVar) {
        n3<S>.d<?, ?> dVarC;
        n3<S>.C0038a<?, ?>.a<?, V> c0038aB = aVar.b();
        if (c0038aB == 0 || (dVarC = c0038aB.c()) == null) {
            return;
        }
        M(dVarC);
    }

    public final void M(@qd.l n3<S>.d<?, ?> dVar) {
        this.f6840i.remove(dVar);
    }

    public final boolean N(@qd.l n3<?> n3Var) {
        return this.f6841j.remove(n3Var);
    }

    public final void O(float f10) {
        SnapshotStateList<n3<S>.d<?, ?>> snapshotStateList = this.f6840i;
        int size = snapshotStateList.size();
        for (int i10 = 0; i10 < size; i10++) {
            snapshotStateList.get(i10).e0(f10);
        }
        SnapshotStateList<n3<?>> snapshotStateList2 = this.f6841j;
        int size2 = snapshotStateList2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            snapshotStateList2.get(i11).O(f10);
        }
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    @JvmName(name = "seek")
    public final void P(S s10, S s11, long j10) {
        W(Long.MIN_VALUE);
        this.f6832a.e(false);
        if (!E() || !Intrinsics.g(this.f6832a.a(), s10) || !Intrinsics.g(this.f6835d.getValue(), s11)) {
            if (!Intrinsics.g(this.f6832a.a(), s10)) {
                z3<S> z3Var = this.f6832a;
                if (z3Var instanceof y1) {
                    ((y1) z3Var).d(s10);
                }
            }
            X(s11);
            U(true);
            V(new c(s10, s11));
        }
        SnapshotStateList<n3<?>> snapshotStateList = this.f6841j;
        int iM = snapshotStateList.m();
        for (int i10 = 0; i10 < iM; i10++) {
            n3<?> n3Var = snapshotStateList.get(i10);
            Intrinsics.n(n3Var, "null cannot be cast to non-null type androidx.compose.animation.core.Transition<kotlin.Any>");
            if (n3Var.E()) {
                n3Var.P(n3Var.f6832a.a(), n3Var.f6835d.getValue(), j10);
            }
        }
        SnapshotStateList<n3<S>.d<?, ?>> snapshotStateList2 = this.f6840i;
        int iM2 = snapshotStateList2.m();
        for (int i11 = 0; i11 < iM2; i11++) {
            snapshotStateList2.get(i11).f0(j10);
        }
        this.f6843l = j10;
    }

    public final void Q(long j10) {
        if (this.f6838g.j() == Long.MIN_VALUE) {
            W(j10);
        }
        T(j10);
        Y(false);
        SnapshotStateList<n3<S>.d<?, ?>> snapshotStateList = this.f6840i;
        int iM = snapshotStateList.m();
        for (int i10 = 0; i10 < iM; i10++) {
            snapshotStateList.get(i10).f0(j10);
        }
        SnapshotStateList<n3<?>> snapshotStateList2 = this.f6841j;
        int iM2 = snapshotStateList2.m();
        for (int i11 = 0; i11 < iM2; i11++) {
            n3<?> n3Var = snapshotStateList2.get(i11);
            if (!Intrinsics.g(n3Var.f6835d.getValue(), n3Var.f6832a.a())) {
                n3Var.Q(j10);
            }
        }
    }

    public final void R(@qd.l l2.b bVar) {
        SnapshotStateList<n3<S>.d<?, ?>> snapshotStateList = this.f6840i;
        int size = snapshotStateList.size();
        for (int i10 = 0; i10 < size; i10++) {
            snapshotStateList.get(i10).k0(bVar);
        }
        SnapshotStateList<n3<?>> snapshotStateList2 = this.f6841j;
        int size2 = snapshotStateList2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            snapshotStateList2.get(i11).R(bVar);
        }
    }

    public final void S(long j10) {
        this.f6843l = j10;
    }

    @androidx.annotation.c1({c1.a.LIBRARY})
    public final void T(long j10) {
        if (this.f6833b == null) {
            Z(j10);
        }
    }

    @androidx.annotation.c1({c1.a.LIBRARY})
    public final void U(boolean z10) {
        this.f6842k.setValue(Boolean.valueOf(z10));
    }

    public final void W(long j10) {
        this.f6838g.U(j10);
    }

    public final void X(S s10) {
        this.f6835d.setValue(s10);
    }

    public final void b0() {
        SnapshotStateList<n3<S>.d<?, ?>> snapshotStateList = this.f6840i;
        int size = snapshotStateList.size();
        for (int i10 = 0; i10 < size; i10++) {
            snapshotStateList.get(i10).v0();
        }
        SnapshotStateList<n3<?>> snapshotStateList2 = this.f6841j;
        int size2 = snapshotStateList2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            snapshotStateList2.get(i11).b0();
        }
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
    public final void c0(S s10) {
        if (Intrinsics.g(this.f6835d.getValue(), s10)) {
            return;
        }
        V(new c(this.f6835d.getValue(), s10));
        if (!Intrinsics.g(this.f6832a.a(), this.f6835d.getValue())) {
            this.f6832a.d(this.f6835d.getValue());
        }
        X(s10);
        if (!D()) {
            Y(true);
        }
        SnapshotStateList<n3<S>.d<?, ?>> snapshotStateList = this.f6840i;
        int iM = snapshotStateList.m();
        for (int i10 = 0; i10 < iM; i10++) {
            snapshotStateList.get(i10).d0();
        }
    }

    public final boolean f(@qd.l n3<S>.d<?, ?> dVar) {
        return this.f6840i.add(dVar);
    }

    public final boolean g(@qd.l n3<?> n3Var) {
        return this.f6841j.add(n3Var);
    }

    @androidx.compose.runtime.internal.k0(endOffset = 52396, key = -1493585151, startOffset = 50606)
    @androidx.compose.runtime.q
    public final void h(final S s10, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1493585151);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? h0VarA0.M(s10) : h0VarA0.t0(s10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.M(this) ? 32 : 16;
        }
        if (h0VarA0.r((i11 & 19) != 18, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1493585151, i11, -1, "androidx.compose.animation.core.Transition.animateTo (Transition.kt:1200)");
            }
            if (E()) {
                h0VarA0.N(467722849);
                h0VarA0.J();
            } else {
                h0VarA0.N(466062241);
                c0(s10);
                int i12 = i11 & org.objectweb.asm.w.Y1;
                boolean z10 = i12 == 32;
                Object objR0 = h0VarA0.r0();
                if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR0 = t8.e(new Function0() { // from class: androidx.compose.animation.core.j3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(n3.i(this.f6698a));
                        }
                    });
                    h0VarA0.h0(objR0);
                }
                if (j((d9) objR0)) {
                    h0VarA0.N(466470356);
                    Object objR02 = h0VarA0.r0();
                    h0.a aVar = androidx.compose.runtime.h0.f30440a;
                    if (objR02 == aVar.a()) {
                        objR02 = androidx.compose.runtime.y1.o(EmptyCoroutineContext.f108033a, h0VarA0);
                        h0VarA0.h0(objR02);
                    }
                    final kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) objR02;
                    boolean zT0 = h0VarA0.t0(r0Var) | (i12 == 32);
                    Object objR03 = h0VarA0.r0();
                    if (zT0 || objR03 == aVar.a()) {
                        objR03 = new Function1() { // from class: androidx.compose.animation.core.k3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return n3.k(r0Var, this, (androidx.compose.runtime.s1) obj);
                            }
                        };
                        h0VarA0.h0(objR03);
                    }
                    androidx.compose.runtime.y1.c(r0Var, this, (Function1) objR03, h0VarA0, i12);
                    h0VarA0.J();
                } else {
                    h0VarA0.N(467712929);
                    h0VarA0.J();
                }
                h0VarA0.J();
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.animation.core.l3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return n3.l(this.f6793a, s10, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void n() {
        SnapshotStateList<n3<S>.d<?, ?>> snapshotStateList = this.f6840i;
        int size = snapshotStateList.size();
        for (int i10 = 0; i10 < size; i10++) {
            snapshotStateList.get(i10).c();
        }
        SnapshotStateList<n3<?>> snapshotStateList2 = this.f6841j;
        int size2 = snapshotStateList2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            snapshotStateList2.get(i11).n();
        }
    }

    @qd.l
    public final List<n3<S>.d<?, ?>> o() {
        return this.f6840i;
    }

    public final S p() {
        return this.f6832a.a();
    }

    public final boolean q() {
        SnapshotStateList<n3<S>.d<?, ?>> snapshotStateList = this.f6840i;
        int size = snapshotStateList.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (snapshotStateList.get(i10).Q() != null) {
                return true;
            }
        }
        SnapshotStateList<n3<?>> snapshotStateList2 = this.f6841j;
        int size2 = snapshotStateList2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            if (snapshotStateList2.get(i11).q()) {
                return true;
            }
        }
        return false;
    }

    @qd.m
    public final String s() {
        return this.f6834c;
    }

    public final long t() {
        return this.f6843l;
    }

    @qd.l
    public String toString() {
        SnapshotStateList<n3<S>.d<?, ?>> snapshotStateList = this.f6840i;
        int size = snapshotStateList.size();
        String str = "Transition animation values: ";
        for (int i10 = 0; i10 < size; i10++) {
            str = str + snapshotStateList.get(i10) + ", ";
        }
        return str;
    }

    @qd.m
    @androidx.annotation.c1({c1.a.LIBRARY})
    public final n3<?> u() {
        return this.f6833b;
    }

    @androidx.annotation.c1({c1.a.LIBRARY})
    public final long v() {
        n3<?> n3Var = this.f6833b;
        return n3Var != null ? n3Var.v() : this.f6837f.j();
    }

    @qd.l
    public final b<S> w() {
        return (b) this.f6836e.getValue();
    }

    public final long x() {
        return this.f6838g.j();
    }

    public final S y() {
        return (S) this.f6835d.getValue();
    }

    public final long z() {
        return ((Number) this.f6844m.getValue()).longValue();
    }

    public /* synthetic */ n3(z3 z3Var, n3 n3Var, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z3Var, n3Var, (i10 & 4) != 0 ? null : str);
    }

    @PublishedApi
    public n3(@qd.l z3<S> z3Var, @qd.m String str) {
        this(z3Var, null, str);
    }

    public n3(z3 z3Var, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z3Var, null, (i10 & 2) != 0 ? null : str);
    }

    public n3(S s10, @qd.m String str) {
        this(new y1(s10), null, str);
    }

    public /* synthetic */ n3(y1 y1Var, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(y1Var, (i10 & 2) != 0 ? null : str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @PublishedApi
    public n3(@qd.l y1<S> y1Var, @qd.m String str) {
        this(y1Var, null, str);
        Intrinsics.n(y1Var, "null cannot be cast to non-null type androidx.compose.animation.core.TransitionState<S of androidx.compose.animation.core.Transition>");
    }
}