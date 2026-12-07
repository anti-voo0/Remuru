package androidx.compose.animation;

import androidx.compose.animation.b2;
import androidx.compose.animation.core.n3;
import androidx.compose.animation.core.v4;
import androidx.compose.animation.core.y3;
import androidx.compose.runtime.a9;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.y8;
import androidx.compose.ui.g0;
import androidx.compose.ui.graphics.d4;
import androidx.compose.ui.graphics.j5;
import androidx.compose.ui.graphics.z3;
import androidx.compose.ui.layout.t2;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: SharedTransitionScope.kt */
/* JADX INFO: loaded from: classes.dex */
@a9
@Metadata(d1 = {"\u0000ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0097\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJw\u0010\u001f\u001a\u00020\r\"\u0004\b\u0000\u0010\f*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00102\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 JO\u0010&\u001a\u00020%2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0013H\u0003¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020!2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+J!\u0010.\u001a\u00020\r*\u00020\r2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00130,H\u0016¢\u0006\u0004\b.\u0010/J)\u00101\u001a\u00020\r*\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001b2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00130,H\u0016¢\u0006\u0004\b1\u00102JK\u00105\u001a\u00020\r*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u00104\u001a\u0002032\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b5\u00106Jc\u0010=\u001a\u00020\r*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u00104\u001a\u0002032\u0006\u00108\u001a\u0002072\u0006\u0010:\u001a\u0002092\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010<\u001a\u00020;2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b=\u0010>JK\u0010?\u001a\u00020\r*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b?\u0010@JU\u0010A\u001a\u00020\r*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u00132\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001dH\u0000¢\u0006\u0004\bA\u0010@J\u0017\u0010D\u001a\u00020\u001d2\u0006\u0010C\u001a\u00020BH\u0016¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\bH\u0000¢\u0006\u0004\bF\u0010\nJ\u0017\u0010I\u001a\u00020\b2\u0006\u0010H\u001a\u00020GH\u0000¢\u0006\u0004\bI\u0010JJ\u0017\u0010L\u001a\u00020\b2\u0006\u0010K\u001a\u00020%H\u0000¢\u0006\u0004\bL\u0010MJ\u0017\u0010N\u001a\u00020\b2\u0006\u0010K\u001a\u00020%H\u0000¢\u0006\u0004\bN\u0010MJ\u0017\u0010Q\u001a\u00020\b2\u0006\u0010P\u001a\u00020OH\u0000¢\u0006\u0004\bQ\u0010RJ\u0017\u0010S\u001a\u00020\b2\u0006\u0010P\u001a\u00020OH\u0000¢\u0006\u0004\bS\u0010RJ\u0014\u0010U\u001a\u00020T*\u00020TH\u0096\u0001¢\u0006\u0004\bU\u0010VJ,\u0010[\u001a\u00020X*\u00020T2\u0006\u0010W\u001a\u00020T2\u0006\u0010Y\u001a\u00020X2\u0006\u0010Z\u001a\u00020\u0013H\u0096\u0001¢\u0006\u0004\b[\u0010\\R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`R*\u0010g\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR+\u0010n\u001a\u00020\u00132\u0006\u0010h\u001a\u00020\u00138V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\t\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR$\u0010u\u001a\u0004\u0018\u00010o8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR0\u0010y\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010,8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bI\u0010b\u0012\u0004\bx\u0010\n\u001a\u0004\bv\u0010d\"\u0004\bw\u0010fR \u0010{\u001a\b\u0012\u0004\u0012\u00020\b0,8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b_\u0010b\u001a\u0004\bz\u0010dR)\u0010\u0080\u0001\u001a\u0004\u0018\u00010T2\b\u0010|\u001a\u0004\u0018\u00010T8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bc\u0010}\u001a\u0004\b~\u0010\u007fR\u001a\u0010\u0082\u0001\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010}R\u001d\u0010\u0085\u0001\u001a\t\u0012\u0004\u0012\u00020O0\u0083\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bq\u0010\u0084\u0001R$\u0010\u0089\u0001\u001a\u000f\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020!0\u0086\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001f\u0010\u008d\u0001\u001a\t\u0012\u0004\u0012\u00020!0\u008a\u00018Â\u0002X\u0082\u0004¢\u0006\b\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001R(\u0010\u0091\u0001\u001a\u00020T2\u0006\u0010|\u001a\u00020T8@@@X\u0080\u000e¢\u0006\u000f\u001a\u0005\b\u008e\u0001\u0010\u007f\"\u0006\b\u008f\u0001\u0010\u0090\u0001R(\u0010\u0093\u0001\u001a\u00020T2\u0006\u0010|\u001a\u00020T8@@@X\u0080\u000e¢\u0006\u000f\u001a\u0005\b\u0087\u0001\u0010\u007f\"\u0006\b\u0092\u0001\u0010\u0090\u0001R\u001b\u0010\u0096\u0001\u001a\u00020T*\u00030\u0094\u00018\u0016X\u0096\u0005¢\u0006\u0007\u001a\u0005\b\f\u0010\u0095\u0001¨\u0006\u0098\u0001"}, d2 = {"Landroidx/compose/animation/c2;", "Landroidx/compose/animation/b2;", "Landroidx/compose/ui/layout/b1;", "lookaheadScope", "Lkotlinx/coroutines/r0;", "coroutineScope", "<init>", "(Landroidx/compose/ui/layout/b1;Lkotlinx/coroutines/r0;)V", "", "d", "()V", "e", "T", "Landroidx/compose/ui/g0;", "Landroidx/compose/animation/b2$e;", "sharedContentState", "Landroidx/compose/animation/core/n3;", "parentTransition", "Lkotlin/Function1;", "", "visible", "Landroidx/compose/animation/y;", "boundsTransform", "Landroidx/compose/animation/b2$b;", "placeholderSize", "renderOnlyWhenVisible", "renderInOverlayDuringTransition", "", "zIndexInOverlay", "Landroidx/compose/animation/b2$a;", "clipInOverlayDuringTransition", "F", "(Landroidx/compose/ui/g0;Landroidx/compose/animation/b2$e;Landroidx/compose/animation/core/n3;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/y;Landroidx/compose/animation/b2$b;ZZFLandroidx/compose/animation/b2$a;)Landroidx/compose/ui/g0;", "Landroidx/compose/animation/w1;", "sharedElement", "Landroidx/compose/animation/t;", "boundsAnimation", "Landroidx/compose/animation/x1;", "x", "(Landroidx/compose/animation/w1;Landroidx/compose/animation/t;Landroidx/compose/animation/b2$b;ZLandroidx/compose/animation/b2$e;Landroidx/compose/animation/b2$a;FZLandroidx/compose/runtime/h0;I)Landroidx/compose/animation/x1;", "", "key", "K", "(Ljava/lang/Object;)Landroidx/compose/animation/w1;", "Lkotlin/Function0;", "enabled", "z", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;", "renderInOverlay", "e0", "(Landroidx/compose/ui/g0;FLkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;", "Landroidx/compose/animation/q;", "animatedVisibilityScope", "b0", "(Landroidx/compose/ui/g0;Landroidx/compose/animation/b2$e;Landroidx/compose/animation/q;Landroidx/compose/animation/y;Landroidx/compose/animation/b2$b;ZFLandroidx/compose/animation/b2$a;)Landroidx/compose/ui/g0;", "Landroidx/compose/animation/n0;", "enter", "Landroidx/compose/animation/p0;", "exit", "Landroidx/compose/animation/b2$c;", "resizeMode", "l0", "(Landroidx/compose/ui/g0;Landroidx/compose/animation/b2$e;Landroidx/compose/animation/q;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Landroidx/compose/animation/y;Landroidx/compose/animation/b2$c;Landroidx/compose/animation/b2$b;ZFLandroidx/compose/animation/b2$a;)Landroidx/compose/ui/g0;", "P", "(Landroidx/compose/ui/g0;Landroidx/compose/animation/b2$e;ZLandroidx/compose/animation/y;Landroidx/compose/animation/b2$b;ZFLandroidx/compose/animation/b2$a;)Landroidx/compose/ui/g0;", "I", "Landroidx/compose/ui/graphics/j5;", "clipShape", "q0", "(Landroidx/compose/ui/graphics/j5;)Landroidx/compose/animation/b2$a;", "N", "Landroidx/compose/ui/graphics/drawscope/c;", "scope", "f", "(Landroidx/compose/ui/graphics/drawscope/c;)V", "sharedElementState", "t", "(Landroidx/compose/animation/x1;)V", "s", "Landroidx/compose/animation/a1;", "renderer", "u", "(Landroidx/compose/animation/a1;)V", "v", "Landroidx/compose/ui/layout/j0;", "O", "(Landroidx/compose/ui/layout/j0;)Landroidx/compose/ui/layout/j0;", "sourceCoordinates", "Lo0/g;", "relativeToSource", "includeMotionFrameOfReference", "Z", "(Landroidx/compose/ui/layout/j0;Landroidx/compose/ui/layout/j0;JZ)J", "b", "Lkotlinx/coroutines/r0;", "g", "()Lkotlinx/coroutines/r0;", "c", "Lkotlin/jvm/functions/Function0;", "h", "()Lkotlin/jvm/functions/Function0;", "y", "(Lkotlin/jvm/functions/Function0;)V", "invalidateOverlay", "<set-?>", "Landroidx/compose/runtime/e5;", "o", "()Z", "E", "(Z)V", "isTransitionActive", "Landroidx/compose/animation/g1;", "Landroidx/compose/animation/g1;", "j", "()Landroidx/compose/animation/g1;", "A", "(Landroidx/compose/animation/g1;)V", "lookaheadAnimationVisualDebugHelper", "q", "D", "r", "testBlockToRun", "m", "observeAnimatingBlock", "value", "Landroidx/compose/ui/layout/j0;", "l", "()Landroidx/compose/ui/layout/j0;", "nullableRoot", "i", "_nullableLookaheadRoot", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "renderers", "Landroidx/compose/runtime/snapshots/k0;", "k", "Landroidx/compose/runtime/snapshots/k0;", "sharedElements", "", "p", "()Ljava/util/Collection;", "sharedElementsIterator", "n", "C", "(Landroidx/compose/ui/layout/j0;)V", "root", "B", "lookaheadRoot", "Landroidx/compose/ui/layout/t2$a;", "(Landroidx/compose/ui/layout/t2$a;)Landroidx/compose/ui/layout/j0;", "lookaheadScopeCoordinates", "a", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSharedTransitionScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScopeImpl\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 7 SharedTransitionStateMachine.kt\nandroidx/compose/animation/SharedTransitionStateMachineKt\n*L\n1#1,1622:1\n1443#1:1626\n85#2:1623\n117#2,2:1624\n1869#3,2:1627\n1869#3,2:1629\n1011#3,2:1638\n360#3,7:1649\n1047#4,6:1631\n1#5:1637\n35#6,5:1640\n33#7,4:1645\n*S KotlinDebug\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScopeImpl\n*L\n1231#1:1626\n1021#1:1623\n1021#1:1624,2\n1233#1:1627,2\n1246#1:1629,2\n1451#1:1638,2\n1489#1:1649,7\n1369#1:1631,6\n1457#1:1640,5\n1461#1:1645,4\n*E\n"})
public final class c2 implements b2, androidx.compose.ui.layout.b1 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f6353l = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ androidx.compose.ui.layout.b1 f6354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.r0 f6355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private Function0<Unit> f6356c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private g1 f6358e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private Function0<Unit> f6359f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.layout.j0 f6361h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.layout.j0 f6362i;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final e5 f6357d = y8.g(Boolean.FALSE, null, 2, null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final Function0<Unit> f6360g = new c();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final SnapshotStateList<a1> f6363j = new SnapshotStateList<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.snapshots.k0<Object, w1> f6364k = new androidx.compose.runtime.snapshots.k0<>();

    /* JADX INFO: compiled from: SharedTransitionScope.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014¨\u0006\u0016"}, d2 = {"Landroidx/compose/animation/c2$a;", "Landroidx/compose/animation/b2$a;", "Landroidx/compose/ui/graphics/j5;", "clipShape", "<init>", "(Landroidx/compose/ui/graphics/j5;)V", "Landroidx/compose/animation/b2$e;", "sharedContentState", "Lo0/j;", "bounds", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/graphics/d4;", "a", "(Landroidx/compose/animation/b2$e;Lo0/j;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;)Landroidx/compose/ui/graphics/d4;", "Landroidx/compose/ui/graphics/j5;", "b", "()Landroidx/compose/ui/graphics/j5;", "Landroidx/compose/ui/graphics/d4;", "path", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class a implements b2.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final j5 f6365a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final d4 f6366b = androidx.compose.ui.graphics.c1.a();

        public a(@qd.l j5 j5Var) {
            this.f6365a = j5Var;
        }

        @Override // androidx.compose.animation.b2.a
        @qd.l
        public d4 a(@qd.l b2.e eVar, @qd.l o0.j jVar, @qd.l androidx.compose.ui.unit.x xVar, @qd.l androidx.compose.ui.unit.e eVar2) {
            this.f6366b.reset();
            z3.a(this.f6366b, this.f6365a.a(jVar.z(), xVar, eVar2));
            this.f6366b.m(jVar.E());
            return this.f6366b;
        }

        @qd.l
        public final j5 b() {
            return this.f6365a;
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScopeImpl\n*L\n1#1,102:1\n1452#2,3:103\n*E\n"})
    public static final class b<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            a1 a1Var = (a1) t10;
            a1 a1Var2 = (a1) t11;
            return ComparisonsKt.l(Float.valueOf((a1Var.getZIndex() == 0.0f && (a1Var instanceof x1) && ((x1) a1Var).a() == null) ? -1.0f : a1Var.getZIndex()), Float.valueOf((a1Var2.getZIndex() == 0.0f && (a1Var2 instanceof x1) && ((x1) a1Var2).a() == null) ? -1.0f : a1Var2.getZIndex()));
        }
    }

    /* JADX INFO: compiled from: SharedTransitionScope.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nSharedTransitionScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScopeImpl$observeAnimatingBlock$1\n+ 2 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScopeImpl\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1622:1\n1443#2:1623\n1761#3,3:1624\n*S KotlinDebug\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScopeImpl$observeAnimatingBlock$1\n*L\n1226#1:1623\n1226#1:1624,3\n*E\n"})
    static final class c extends Lambda implements Function0<Unit> {
        c() {
            super(0);
        }

        public final void d() {
            Collection collectionValues = c2.this.f6364k.u().values();
            if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
                return;
            }
            Iterator it = collectionValues.iterator();
            while (it.hasNext() && !((w1) it.next()).q()) {
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: SharedTransitionScope.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.animation.SharedTransitionScopeImpl$onEntryRemoved$2$1", f = "SharedTransitionScope.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nSharedTransitionScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScopeImpl$onEntryRemoved$2$1\n+ 2 SharedTransitionStateMachine.kt\nandroidx/compose/animation/SharedTransitionStateMachineKt\n*L\n1#1,1622:1\n33#2,4:1623\n*S KotlinDebug\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScopeImpl$onEntryRemoved$2$1\n*L\n1472#1:1623,4\n*E\n"})
    static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f6368a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ w1 f6369b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ x1 f6370c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(w1 w1Var, x1 x1Var, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f6369b = w1Var;
            this.f6370c = x1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f6369b, this.f6370c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f6368a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            if (this.f6369b.e().isEmpty()) {
                this.f6369b.l().f6364k.remove(this.f6369b.i());
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((d) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: SharedTransitionScope.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/animation/i0;", "it", "", "d", "(Landroidx/compose/animation/i0;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class e extends Lambda implements Function1<i0, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final e f6371b = new e(1);

        e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(i0 i0Var) {
            return Boolean.valueOf(i0Var == i0.Visible);
        }
    }

    /* JADX INFO: compiled from: SharedTransitionScope.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/g0;", "d", "(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nSharedTransitionScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScopeImpl$sharedBounds$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1622:1\n1047#2,6:1623\n1047#2,6:1629\n*S KotlinDebug\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScopeImpl$sharedBounds$2\n*L\n1097#1:1623,6\n1102#1:1629,6\n*E\n"})
    static final class f extends Lambda implements Function3<androidx.compose.ui.g0, androidx.compose.runtime.h0, Integer, androidx.compose.ui.g0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ q f6372b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ n0 f6373c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ p0 f6374d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ b2.e f6375e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ b2.c f6376f;

        /* JADX INFO: compiled from: SharedTransitionScope.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
        static final class a extends Lambda implements Function0<Boolean> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ b2.e f6377b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(b2.e eVar) {
                super(0);
                this.f6377b = eVar;
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() {
                return Boolean.valueOf(this.f6377b.i());
            }
        }

        /* JADX INFO: compiled from: SharedTransitionScope.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
        static final class b extends Lambda implements Function0<Boolean> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ b2.e f6378b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(b2.e eVar) {
                super(0);
                this.f6378b = eVar;
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() {
                return Boolean.valueOf(this.f6378b.i());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(q qVar, n0 n0Var, p0 p0Var, b2.e eVar, b2.c cVar) {
            super(3);
            this.f6372b = qVar;
            this.f6373c = n0Var;
            this.f6374d = p0Var;
            this.f6375e = eVar;
            this.f6376f = cVar;
        }

        @androidx.compose.runtime.internal.k0(endOffset = 61504, key = -233734437, startOffset = 59944)
        @androidx.compose.runtime.q
        public final androidx.compose.ui.g0 d(androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, int i10) {
            androidx.compose.ui.g0 g0VarB;
            h0Var.N(-233734437);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-233734437, i10, -1, "androidx.compose.animation.SharedTransitionScopeImpl.sharedBounds.<anonymous> (SharedTransitionScope.kt:1087)");
            }
            n3<i0> n3VarB = this.f6372b.b();
            n0 n0Var = this.f6373c;
            p0 p0Var = this.f6374d;
            boolean zT0 = h0Var.t0(this.f6375e);
            b2.e eVar = this.f6375e;
            Object objR0 = h0Var.r0();
            if (zT0 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new a(eVar);
                h0Var.h0(objR0);
            }
            androidx.compose.ui.g0 g0VarH = l0.h(n3VarB, n0Var, p0Var, false, (Function0) objR0, "enter/exit for " + this.f6375e.d(), h0Var, 0, 4);
            if (this.f6376f instanceof q1) {
                h0Var.N(-1039792755);
                g0.a aVar = androidx.compose.ui.g0.O;
                q1 q1Var = (q1) this.f6376f;
                boolean zT02 = h0Var.t0(this.f6375e);
                b2.e eVar2 = this.f6375e;
                Object objR02 = h0Var.r0();
                if (zT02 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR02 = new b(eVar2);
                    h0Var.h0(objR02);
                }
                g0VarB = p2.b(aVar, q1Var, (Function0) objR02);
                h0Var.J();
            } else {
                h0Var.N(-1039175545);
                h0Var.J();
                g0VarB = androidx.compose.ui.g0.O;
            }
            androidx.compose.ui.g0 g0VarW3 = g0VarH.w3(g0VarB);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            return g0VarW3;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ androidx.compose.ui.g0 r(androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            return d(g0Var, h0Var, num.intValue());
        }
    }

    /* JADX INFO: compiled from: SharedTransitionScope.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/g0;", "d", "(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nSharedTransitionScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScopeImpl$sharedBoundsImpl$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 SharedTransitionStateMachine.kt\nandroidx/compose/animation/SharedTransitionStateMachineKt\n*L\n1#1,1622:1\n1047#2,6:1623\n1047#2,6:1631\n1047#2,6:1640\n1047#2,6:1647\n1788#3,2:1629\n1790#3,3:1637\n1#4:1646\n33#5,4:1653\n*S KotlinDebug\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScopeImpl$sharedBoundsImpl$1\n*L\n1288#1:1623,6\n1293#1:1631,6\n1300#1:1640,6\n1325#1:1647,6\n1293#1:1629,2\n1293#1:1637,3\n1336#1:1653,4\n*E\n"})
    static final class g extends Lambda implements Function3<androidx.compose.ui.g0, androidx.compose.runtime.h0, Integer, androidx.compose.ui.g0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b2.e f6379b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ n3<T> f6380c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function1<T, Boolean> f6381d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ c2 f6382e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ b2.b f6383f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ boolean f6384g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ b2.a f6385h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ float f6386i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ boolean f6387j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ y f6388k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        g(b2.e eVar, n3<T> n3Var, Function1<? super T, Boolean> function1, c2 c2Var, b2.b bVar, boolean z10, b2.a aVar, float f10, boolean z11, y yVar) {
            super(3);
            this.f6379b = eVar;
            this.f6380c = n3Var;
            this.f6381d = function1;
            this.f6382e = c2Var;
            this.f6383f = bVar;
            this.f6384g = z10;
            this.f6385h = aVar;
            this.f6386i = f10;
            this.f6387j = z11;
            this.f6388k = yVar;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @androidx.compose.runtime.internal.k0(endOffset = 74661, key = -1539505585, startOffset = 70606)
        @androidx.compose.runtime.q
        public final androidx.compose.ui.g0 d(androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, int i10) {
            n3 n3VarD;
            androidx.compose.runtime.h0 h0Var2 = h0Var;
            h0Var2.N(-1539505585);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1539505585, i10, -1, "androidx.compose.animation.SharedTransitionScopeImpl.sharedBoundsImpl.<anonymous> (SharedTransitionScope.kt:1284)");
            }
            Object objD = this.f6379b.d();
            h0Var2.v0(-1996110647, objD);
            c2 c2Var = this.f6382e;
            Object objR0 = h0Var2.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar.a()) {
                objR0 = c2Var.K(objD);
                h0Var2.h0(objR0);
            }
            w1 w1Var = (w1) objR0;
            h0Var2.v0(-1996106866, this.f6380c);
            boolean z10 = false;
            if (this.f6380c != 0) {
                h0Var2.N(-1749734647);
                n3<T> n3Var = this.f6380c;
                String string = objD.toString();
                Function1<T, Boolean> function1 = this.f6381d;
                boolean zM = h0Var2.M(n3Var);
                Object objR02 = h0Var2.r0();
                if (zM || objR02 == aVar.a()) {
                    objR02 = n3Var.p();
                    h0Var2.h0(objR02);
                }
                if (n3Var.E()) {
                    objR02 = n3Var.p();
                }
                h0Var2.N(1498260051);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(1498260051, 0, -1, "androidx.compose.animation.SharedTransitionScopeImpl.sharedBoundsImpl.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SharedTransitionScope.kt:1293)");
                }
                Boolean boolInvoke = function1.invoke((T) objR02);
                boolInvoke.getClass();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                h0Var2.J();
                Object objY = n3Var.y();
                h0Var2.N(1498260051);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(1498260051, 0, -1, "androidx.compose.animation.SharedTransitionScopeImpl.sharedBoundsImpl.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SharedTransitionScope.kt:1293)");
                }
                Boolean boolInvoke2 = function1.invoke((T) objY);
                boolInvoke2.getClass();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                h0Var2.J();
                n3VarD = y3.x(n3Var, boolInvoke, boolInvoke2, string, h0Var2, 0);
                h0Var2 = h0Var2;
                h0Var2.J();
            } else {
                h0Var2.N(-1749482679);
                Function1<T, Boolean> function12 = this.f6381d;
                Intrinsics.n(function12, "null cannot be cast to non-null type kotlin.Function1<kotlin.Unit, kotlin.Boolean>");
                TypeIntrinsics.q(function12, 1);
                Boolean boolInvoke3 = function12.invoke((T) Unit.f107790a);
                boolean zBooleanValue = boolInvoke3.booleanValue();
                Object objR03 = h0Var2.r0();
                if (objR03 == aVar.a()) {
                    if (w1Var.g().isEmpty()) {
                        z10 = zBooleanValue;
                    } else if (!zBooleanValue) {
                        z10 = true;
                    }
                    objR03 = new androidx.compose.animation.core.y1(Boolean.valueOf(z10));
                    h0Var2.h0(objR03);
                }
                androidx.compose.animation.core.y1 y1Var = (androidx.compose.animation.core.y1) objR03;
                y1Var.f(boolInvoke3);
                n3VarD = y3.D(y1Var, null, h0Var2, androidx.compose.animation.core.y1.f7022e, 2);
                h0Var2.J();
            }
            h0Var2.v0(-1996043323, Boolean.valueOf(this.f6382e.o()));
            n3<Boolean>.a<o0.j, androidx.compose.animation.core.u> aVarZ = y3.z(n3VarD, v4.S(o0.j.f114495e), null, h0Var2, 0, 2);
            h0Var2.E0();
            boolean zM2 = h0Var2.M(n3VarD);
            c2 c2Var2 = this.f6382e;
            y yVar = this.f6388k;
            Object objR04 = h0Var2.r0();
            if (zM2 || objR04 == aVar.a()) {
                t tVar = new t(c2Var2, n3VarD, aVarZ, yVar, w1Var.j());
                h0Var2.h0(tVar);
                objR04 = tVar;
            }
            t tVar2 = (t) objR04;
            tVar2.q(aVarZ, this.f6388k);
            h0Var2.E0();
            x1 x1VarX = this.f6382e.x(w1Var, tVar2, this.f6383f, this.f6384g, this.f6379b, this.f6385h, this.f6386i, this.f6387j, h0Var, 0);
            h0Var.E0();
            androidx.compose.ui.g0 g0VarW3 = g0Var.w3(new u1(x1VarX));
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            return g0VarW3;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ androidx.compose.ui.g0 r(androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            return d(g0Var, h0Var, num.intValue());
        }
    }

    /* JADX INFO: compiled from: SharedTransitionScope.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "d", "(Lkotlin/Unit;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class h extends Lambda implements Function1<Unit, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f6389b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(boolean z10) {
            super(1);
            this.f6389b = z10;
        }

        public final Boolean d(Unit unit) {
            return Boolean.valueOf(this.f6389b);
        }

        @Override // kotlin.jvm.functions.Function1
        public Boolean invoke(Unit unit) {
            return Boolean.valueOf(this.f6389b);
        }
    }

    /* JADX INFO: compiled from: SharedTransitionScope.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/animation/i0;", "it", "", "d", "(Landroidx/compose/animation/i0;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class i extends Lambda implements Function1<i0, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final i f6390b = new i(1);

        i() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(i0 i0Var) {
            return Boolean.valueOf(i0Var == i0.Visible);
        }
    }

    /* JADX INFO: compiled from: SharedTransitionScope.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "d", "(Lkotlin/Unit;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class j extends Lambda implements Function1<Unit, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f6391b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(boolean z10) {
            super(1);
            this.f6391b = z10;
        }

        public final Boolean d(Unit unit) {
            return Boolean.valueOf(this.f6391b);
        }

        @Override // kotlin.jvm.functions.Function1
        public Boolean invoke(Unit unit) {
            return Boolean.valueOf(this.f6391b);
        }
    }

    public c2(@qd.l androidx.compose.ui.layout.b1 b1Var, @qd.l kotlinx.coroutines.r0 r0Var) {
        this.f6354a = b1Var;
        this.f6355b = r0Var;
    }

    private void E(boolean z10) {
        this.f6357d.setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> androidx.compose.ui.g0 F(androidx.compose.ui.g0 g0Var, b2.e eVar, n3<T> n3Var, Function1<? super T, Boolean> function1, y yVar, b2.b bVar, boolean z10, boolean z11, float f10, b2.a aVar) {
        return androidx.compose.ui.n.k(g0Var, null, new g(eVar, n3Var, function1, this, bVar, z10, aVar, f10, z11, yVar), 1, null);
    }

    public static /* synthetic */ androidx.compose.ui.g0 J(c2 c2Var, androidx.compose.ui.g0 g0Var, b2.e eVar, boolean z10, y yVar, b2.b bVar, boolean z11, float f10, b2.a aVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            yVar = a2.f6305a.c();
        }
        y yVar2 = yVar;
        if ((i10 & 8) != 0) {
            bVar = b2.b.f6322a.b();
        }
        return c2Var.I(g0Var, eVar, z10, yVar2, bVar, (i10 & 16) != 0 ? true : z11, (i10 & 32) != 0 ? 0.0f : f10, (i10 & 64) != 0 ? d2.f7073b : aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final w1 K(Object obj) {
        w1 w1Var = this.f6364k.get(obj);
        if (w1Var != null) {
            return w1Var;
        }
        w1 w1Var2 = new w1(obj, this);
        this.f6364k.put(obj, w1Var2);
        return w1Var2;
    }

    private final void d() {
    }

    private final void e() {
    }

    private final Collection<w1> p() {
        return this.f6364k.u().values();
    }

    @androidx.annotation.m1
    public static /* synthetic */ void r() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 76221, key = 864401334, startOffset = 74691)
    @androidx.compose.runtime.q
    public final x1 x(w1 w1Var, t tVar, b2.b bVar, boolean z10, b2.e eVar, b2.a aVar, float f10, boolean z11, androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(864401334, i10, -1, "androidx.compose.animation.SharedTransitionScopeImpl.rememberSharedElementState (SharedTransitionScope.kt:1368)");
        }
        Object objR0 = h0Var.r0();
        if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new x1(w1Var, tVar, bVar, z10, aVar, z11, eVar, f10);
            h0Var.h0(objR0);
        }
        x1 x1Var = (x1) objR0;
        eVar.l(x1Var);
        x1Var.G(w1Var);
        x1Var.F(z10);
        x1Var.x(tVar);
        x1Var.D(bVar);
        x1Var.B(aVar);
        x1Var.I(f10);
        x1Var.E(z11);
        x1Var.H(eVar);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return x1Var;
    }

    public final void A(@qd.m g1 g1Var) {
        this.f6358e = g1Var;
    }

    public final void B(@qd.l androidx.compose.ui.layout.j0 j0Var) {
        this.f6362i = j0Var;
    }

    public final void C(@qd.l androidx.compose.ui.layout.j0 j0Var) {
        this.f6361h = j0Var;
    }

    public final void D(@qd.m Function0<Unit> function0) {
        this.f6359f = function0;
    }

    @qd.l
    public final androidx.compose.ui.g0 I(@qd.l androidx.compose.ui.g0 g0Var, @qd.l b2.e eVar, boolean z10, @qd.l y yVar, @qd.l b2.b bVar, boolean z11, float f10, @qd.l b2.a aVar) {
        return F(g0Var, eVar, null, new h(z10), yVar, bVar, false, z11, f10, aVar);
    }

    public final void N() {
        Collection<w1> collectionValues = this.f6364k.u().values();
        boolean z10 = false;
        for (w1 w1Var : collectionValues) {
            z10 = z10 || (w1Var.h() && w1Var.q());
            w1Var.y();
        }
        if (z10 != o()) {
            E(z10);
            if (z10) {
                return;
            }
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                ((w1) it.next()).s();
            }
        }
    }

    @Override // androidx.compose.ui.layout.b1
    @qd.l
    public androidx.compose.ui.layout.j0 O(@qd.l androidx.compose.ui.layout.j0 j0Var) {
        return this.f6354a.O(j0Var);
    }

    @Override // androidx.compose.animation.b2
    @qd.l
    public androidx.compose.ui.g0 P(@qd.l androidx.compose.ui.g0 g0Var, @qd.l b2.e eVar, boolean z10, @qd.l y yVar, @qd.l b2.b bVar, boolean z11, float f10, @qd.l b2.a aVar) {
        return F(g0Var, eVar, null, new j(z10), yVar, bVar, true, z11, f10, aVar);
    }

    @Override // androidx.compose.ui.layout.b1
    @qd.l
    public androidx.compose.ui.layout.j0 T(@qd.l t2.a aVar) {
        return this.f6354a.T(aVar);
    }

    @Override // androidx.compose.ui.layout.b1
    public long Z(@qd.l androidx.compose.ui.layout.j0 j0Var, @qd.l androidx.compose.ui.layout.j0 j0Var2, long j10, boolean z10) {
        return this.f6354a.Z(j0Var, j0Var2, j10, z10);
    }

    @Override // androidx.compose.animation.b2
    @qd.l
    public androidx.compose.ui.g0 b0(@qd.l androidx.compose.ui.g0 g0Var, @qd.l b2.e eVar, @qd.l q qVar, @qd.l y yVar, @qd.l b2.b bVar, boolean z10, float f10, @qd.l b2.a aVar) {
        return F(g0Var, eVar, qVar.b(), i.f6390b, yVar, bVar, true, z10, f10, aVar);
    }

    @Override // androidx.compose.animation.b2
    @qd.l
    public androidx.compose.ui.g0 e0(@qd.l androidx.compose.ui.g0 g0Var, float f10, @qd.l Function0<Boolean> function0) {
        return g0Var.w3(new o1(this, function0, f10));
    }

    public final void f(@qd.l androidx.compose.ui.graphics.drawscope.c cVar) {
        SnapshotStateList<a1> snapshotStateList = this.f6363j;
        if (snapshotStateList.size() > 1) {
            CollectionsKt.r0(snapshotStateList, new b());
        }
        SnapshotStateList<a1> snapshotStateList2 = this.f6363j;
        int size = snapshotStateList2.size();
        for (int i10 = 0; i10 < size; i10++) {
            snapshotStateList2.get(i10).b(cVar);
        }
    }

    @qd.l
    public final kotlinx.coroutines.r0 g() {
        return this.f6355b;
    }

    @qd.m
    public final Function0<Unit> h() {
        return this.f6356c;
    }

    @qd.m
    public final g1 j() {
        return this.f6358e;
    }

    @qd.l
    public final androidx.compose.ui.layout.j0 k() {
        androidx.compose.ui.layout.j0 j0Var = this.f6362i;
        if (j0Var != null) {
            return j0Var;
        }
        throw new IllegalArgumentException("Error: Uninitialized LayoutCoordinates. Please make sure when using the SharedTransitionScope composable function, the modifier passed to the child content is being used, or use SharedTransitionLayout instead.");
    }

    @qd.m
    public final androidx.compose.ui.layout.j0 l() {
        return this.f6361h;
    }

    @Override // androidx.compose.animation.b2
    @qd.l
    public androidx.compose.ui.g0 l0(@qd.l androidx.compose.ui.g0 g0Var, @qd.l b2.e eVar, @qd.l q qVar, @qd.l n0 n0Var, @qd.l p0 p0Var, @qd.l y yVar, @qd.l b2.c cVar, @qd.l b2.b bVar, boolean z10, float f10, @qd.l b2.a aVar) {
        return androidx.compose.ui.n.k(F(g0Var, eVar, qVar.b(), e.f6371b, yVar, bVar, false, z10, f10, aVar), null, new f(qVar, n0Var, p0Var, eVar, cVar), 1, null);
    }

    @qd.l
    public final Function0<Unit> m() {
        return this.f6360g;
    }

    @qd.l
    public final androidx.compose.ui.layout.j0 n() {
        androidx.compose.ui.layout.j0 j0Var = this.f6361h;
        if (j0Var != null) {
            return j0Var;
        }
        throw new IllegalArgumentException("Error: Uninitialized LayoutCoordinates. Please make sure when using the SharedTransitionScope composable function, the modifier passed to the child content is being used, or use SharedTransitionLayout instead.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.animation.b2
    public boolean o() {
        return ((Boolean) this.f6357d.getValue()).booleanValue();
    }

    @qd.m
    public final Function0<Unit> q() {
        return this.f6359f;
    }

    @Override // androidx.compose.animation.b2
    @qd.l
    public b2.a q0(@qd.l j5 j5Var) {
        return new a(j5Var);
    }

    public final void s(@qd.l x1 x1Var) {
        x1Var.m().d(x1Var);
        N();
        Iterator<a1> it = this.f6363j.iterator();
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            }
            a1 next = it.next();
            x1 x1Var2 = next instanceof x1 ? (x1) next : null;
            if (Intrinsics.g(x1Var2 != null ? x1Var2.m() : null, x1Var.m())) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 == this.f6363j.m() - 1 || i10 == -1) {
            this.f6363j.add(x1Var);
        } else {
            this.f6363j.add(i10 + 1, x1Var);
        }
    }

    public final void t(@qd.l x1 x1Var) {
        w1 w1VarM = x1Var.m();
        w1VarM.t(x1Var);
        N();
        this.f6363j.remove(x1Var);
        if (w1VarM.e().isEmpty()) {
            kotlinx.coroutines.k.f(w1VarM.l().f6355b, null, null, new d(w1VarM, x1Var, null), 3, null);
        }
    }

    public final void u(@qd.l a1 a1Var) {
        this.f6363j.add(a1Var);
    }

    public final void v(@qd.l a1 a1Var) {
        this.f6363j.remove(a1Var);
    }

    public final void y(@qd.m Function0<Unit> function0) {
        this.f6356c = function0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.animation.b2
    @qd.l
    public androidx.compose.ui.g0 z(@qd.l androidx.compose.ui.g0 g0Var, @qd.l Function0<Boolean> function0) {
        return g0Var.w3(new n2(null, function0, 1, 0 == true ? 1 : 0));
    }
}