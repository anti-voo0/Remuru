package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.gestures.b5;
import androidx.compose.foundation.gestures.d4;
import androidx.compose.foundation.gestures.d5;
import androidx.compose.foundation.gestures.u3;
import androidx.compose.foundation.gestures.z3;
import androidx.compose.foundation.lazy.grid.k1;
import androidx.compose.foundation.lazy.grid.y1;
import androidx.compose.foundation.lazy.layout.t1;
import androidx.compose.foundation.lazy.layout.z2;
import androidx.compose.foundation.w2;
import androidx.compose.foundation.z4;
import androidx.compose.foundation.z5;
import androidx.compose.runtime.a9;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.snapshots.m;
import androidx.compose.runtime.t8;
import androidx.compose.runtime.y8;
import androidx.compose.ui.layout.a3;
import androidx.compose.ui.layout.b3;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: LazyGridState.kt */
/* JADX INFO: loaded from: classes.dex */
@a9
@Metadata(d1 = {"\u0000þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0002\u0090\u0001\b\u0007\u0018\u0000 Ê\u00012\u00020\u0001:\u00019B'\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB%\b\u0017\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\u000bB\u001d\b\u0016\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J$\u0010\u0018\u001a\u00020\u00132\b\b\u0001\u0010\u0016\u001a\u00020\u00022\b\b\u0002\u0010\u0017\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001a\u001a\u00020\u00132\b\b\u0001\u0010\u0016\u001a\u00020\u00022\b\b\u0002\u0010\u0017\u001a\u00020\u0002¢\u0006\u0004\b\u001a\u0010\fJ'\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001bH\u0000¢\u0006\u0004\b\u001d\u0010\u001eJA\u0010'\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u001f2'\u0010&\u001a#\b\u0001\u0012\u0004\u0012\u00020\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130#\u0012\u0006\u0012\u0004\u0018\u00010$0!¢\u0006\u0002\b%H\u0096@¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020\u000fH\u0000¢\u0006\u0004\b,\u0010*J$\u0010-\u001a\u00020\u00132\b\b\u0001\u0010\u0016\u001a\u00020\u00022\b\b\u0002\u0010\u0017\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b-\u0010\u0019J)\u00102\u001a\u00020\u00132\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020\u001b2\b\b\u0002\u00101\u001a\u00020\u001bH\u0000¢\u0006\u0004\b2\u00103J\u001f\u00107\u001a\u00020\u00022\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u00020\u0002H\u0000¢\u0006\u0004\b7\u00108R\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R$\u0010@\u001a\u00020\u001b2\u0006\u0010=\u001a\u00020\u001b8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b)\u0010;\u001a\u0004\b>\u0010?R(\u0010D\u001a\u0004\u0018\u00010.2\b\u0010=\u001a\u0004\u0018\u00010.8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b'\u0010A\u001a\u0004\bB\u0010CR\u0016\u0010F\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010;R\u0014\u0010J\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020.0K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u001a\u0010T\u001a\u00020O8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR$\u0010X\u001a\u00020\u000f2\u0006\u0010=\u001a\u00020\u000f8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bU\u0010B\u001a\u0004\bV\u0010WR\u0014\u0010[\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR$\u0010_\u001a\u00020\u00022\u0006\u0010=\u001a\u00020\u00028\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010\u000eR\"\u0010d\u001a\u00020\u001b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b`\u0010;\u001a\u0004\ba\u0010?\"\u0004\bb\u0010cR(\u0010j\u001a\u0004\u0018\u00010e2\b\u0010=\u001a\u0004\u0018\u00010e8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bf\u0010g\u001a\u0004\bh\u0010iR\u001a\u0010p\u001a\u00020k8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bl\u0010m\u001a\u0004\bn\u0010oR\u001a\u0010v\u001a\u00020q8\u0000X\u0080\u0004¢\u0006\f\n\u0004\br\u0010s\u001a\u0004\bt\u0010uR \u0010}\u001a\b\u0012\u0004\u0012\u00020x0w8\u0000X\u0080\u0004¢\u0006\f\n\u0004\by\u0010z\u001a\u0004\b{\u0010|R\u001e\u0010\u0083\u0001\u001a\u00020~8\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R(\u0010\u008b\u0001\u001a\u00030\u0084\u00018\u0000X\u0080\u0004¢\u0006\u0018\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u0012\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0018\u0010\u008f\u0001\u001a\u00030\u008c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0018\u0010\u0093\u0001\u001a\u00030\u0090\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R \u0010\u0099\u0001\u001a\u00030\u0094\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0095\u0001\u0010\u0096\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001R\u001f\u0010\u009e\u0001\u001a\u00030\u009a\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b\u009b\u0001\u0010M\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001R\u001f\u0010¡\u0001\u001a\u00030\u009a\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b\u009f\u0001\u0010M\u001a\u0006\b \u0001\u0010\u009d\u0001R/\u0010¥\u0001\u001a\u00020\u001b2\u0007\u0010¢\u0001\u001a\u00020\u001b8V@RX\u0096\u008e\u0002¢\u0006\u0014\n\u0005\b£\u0001\u0010M\u001a\u0004\bP\u0010?\"\u0005\b¤\u0001\u0010cR/\u0010¨\u0001\u001a\u00020\u001b2\u0007\u0010¢\u0001\u001a\u00020\u001b8V@RX\u0096\u008e\u0002¢\u0006\u0014\n\u0005\b¦\u0001\u0010M\u001a\u0004\bf\u0010?\"\u0005\b§\u0001\u0010cR\u0018\u0010¬\u0001\u001a\u00030©\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001R\u0016\u0010®\u0001\u001a\u00020\u00028BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u00ad\u0001\u0010\u000eR\u0012\u0010\u0003\u001a\u00020\u00028G¢\u0006\u0007\u001a\u0005\b¯\u0001\u0010\u000eR\u0012\u0010\u0004\u001a\u00020\u00028G¢\u0006\u0007\u001a\u0005\b°\u0001\u0010\u000eR\u0013\u0010\u0012\u001a\u00020\u00118G¢\u0006\b\u001a\u0006\b±\u0001\u0010²\u0001R\u0015\u0010¶\u0001\u001a\u00030³\u00018F¢\u0006\b\u001a\u0006\b´\u0001\u0010µ\u0001R\u0016\u0010¸\u0001\u001a\u00020\u00028@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b·\u0001\u0010\u000eR\u0017\u0010»\u0001\u001a\u00030¹\u00018@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b]\u0010º\u0001R!\u0010Á\u0001\u001a\u00030¼\u00018@X\u0080\u0084\u0002¢\u0006\u0010\u001a\u0006\b½\u0001\u0010¾\u0001*\u0006\b¿\u0001\u0010À\u0001R\u0015\u0010Â\u0001\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u0010?R\u0015\u0010Ã\u0001\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b`\u0010?R\u0015\u0010Ä\u0001\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bU\u0010?R\u0019\u0010Ç\u0001\u001a\u0005\u0018\u00010Å\u00018VX\u0096\u0004¢\u0006\u0007\u001a\u0005\br\u0010Æ\u0001R\u0016\u0010É\u0001\u001a\u00020\u000f8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bÈ\u0001\u0010W¨\u0006Ë\u0001"}, d2 = {"Landroidx/compose/foundation/lazy/grid/y1;", "Landroidx/compose/foundation/gestures/b5;", "", "firstVisibleItemIndex", "firstVisibleItemScrollOffset", "Landroidx/compose/foundation/lazy/grid/e1;", "prefetchStrategy", "<init>", "(IILandroidx/compose/foundation/lazy/grid/e1;)V", "Landroidx/compose/foundation/lazy/layout/b0;", "cacheWindow", "(Landroidx/compose/foundation/lazy/layout/b0;II)V", "(II)V", "E", "()I", "", "delta", "Landroidx/compose/foundation/lazy/grid/o0;", "layoutInfo", "", "g0", "(FLandroidx/compose/foundation/lazy/grid/o0;)V", "index", "scrollOffset", "l0", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j0", "", "forceRemeasure", "r0", "(IIZ)V", "Landroidx/compose/foundation/z4;", "scrollPriority", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/d4;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "c", "(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "(F)F", "distance", "h0", "A", "Landroidx/compose/foundation/lazy/grid/v0;", "result", "isLookingAhead", "visibleItemsStayedTheSame", "C", "(Landroidx/compose/foundation/lazy/grid/v0;ZZ)V", "Landroidx/compose/foundation/lazy/grid/z;", "itemProvider", "firstItemIndex", "s0", "(Landroidx/compose/foundation/lazy/grid/z;I)I", "a", "Landroidx/compose/foundation/lazy/grid/e1;", "Z", "()Landroidx/compose/foundation/lazy/grid/e1;", "value", "L", "()Z", "hasLookaheadOccurred", "Landroidx/compose/foundation/lazy/grid/v0;", "F", "()Landroidx/compose/foundation/lazy/grid/v0;", "approachLayoutInfo", "d", "executeRequestsInHighPriorityMode", "Landroidx/compose/foundation/lazy/grid/i1;", "e", "Landroidx/compose/foundation/lazy/grid/i1;", "scrollPosition", "Landroidx/compose/runtime/e5;", "f", "Landroidx/compose/runtime/e5;", "layoutInfoState", "Landroidx/compose/foundation/interaction/j;", "g", "Landroidx/compose/foundation/interaction/j;", "N", "()Landroidx/compose/foundation/interaction/j;", "internalInteractionSource", "h", "e0", "()F", "scrollToBeConsumed", "i", "Landroidx/compose/foundation/gestures/b5;", "scrollableState", "j", "I", "T", "numMeasurePasses", "k", "a0", "q0", "(Z)V", "prefetchingEnabled", "Landroidx/compose/ui/layout/a3;", "l", "Landroidx/compose/ui/layout/a3;", "b0", "()Landroidx/compose/ui/layout/a3;", "remeasurement", "Landroidx/compose/ui/layout/b3;", "m", "Landroidx/compose/ui/layout/b3;", "c0", "()Landroidx/compose/ui/layout/b3;", "remeasurementModifier", "Landroidx/compose/foundation/lazy/layout/e;", "n", "Landroidx/compose/foundation/lazy/layout/e;", "G", "()Landroidx/compose/foundation/lazy/layout/e;", "awaitLayoutModifier", "Landroidx/compose/foundation/lazy/layout/k0;", "Landroidx/compose/foundation/lazy/grid/w0;", "o", "Landroidx/compose/foundation/lazy/layout/k0;", "O", "()Landroidx/compose/foundation/lazy/layout/k0;", "itemAnimator", "Landroidx/compose/foundation/lazy/layout/u;", "p", "Landroidx/compose/foundation/lazy/layout/u;", "H", "()Landroidx/compose/foundation/lazy/layout/u;", "beyondBoundsInfo", "Landroidx/compose/foundation/lazy/layout/t1;", "q", "Landroidx/compose/foundation/lazy/layout/t1;", "X", "()Landroidx/compose/foundation/lazy/layout/t1;", "Y", "()V", "prefetchState", "Landroidx/compose/foundation/lazy/grid/d1;", "r", "Landroidx/compose/foundation/lazy/grid/d1;", "prefetchScope", "androidx/compose/foundation/lazy/grid/y1$b", "s", "Landroidx/compose/foundation/lazy/grid/y1$b;", "_scrollIndicatorState", "Landroidx/compose/foundation/lazy/layout/s1;", "t", "Landroidx/compose/foundation/lazy/layout/s1;", "V", "()Landroidx/compose/foundation/lazy/layout/s1;", "pinnedItems", "Landroidx/compose/foundation/lazy/layout/a3;", "u", "W", "()Landroidx/compose/runtime/e5;", "placementScopeInvalidator", "v", "Q", "measurementScopeInvalidator", "<set-?>", "w", "p0", "canScrollForward", "x", "o0", "canScrollBackward", "Landroidx/compose/foundation/lazy/layout/v1;", "y", "Landroidx/compose/foundation/lazy/layout/v1;", "_lazyLayoutScrollDeltaBetweenPasses", "U", "numOfItemsToTeleport", "J", "K", "P", "()Landroidx/compose/foundation/lazy/grid/o0;", "Landroidx/compose/foundation/interaction/h;", "M", "()Landroidx/compose/foundation/interaction/h;", "interactionSource", "f0", "slotsPerLine", "Landroidx/compose/ui/unit/e;", "()Landroidx/compose/ui/unit/e;", "density", "Lkotlin/ranges/IntRange;", "R", "()Lkotlin/ranges/IntRange;", "getNearestRange$foundation$delegate", "(Landroidx/compose/foundation/lazy/grid/y1;)Ljava/lang/Object;", "nearestRange", "isScrollInProgress", "lastScrolledForward", "lastScrolledBackward", "Landroidx/compose/foundation/z5;", "()Landroidx/compose/foundation/z5;", "scrollIndicatorState", "d0", "scrollDeltaBetweenPasses", "z", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyGridState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridState.kt\nandroidx/compose/foundation/lazy/grid/LazyGridState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n*L\n1#1,772:1\n85#2:773\n85#2:774\n117#2,2:775\n85#2:777\n117#2,2:778\n51#3,4:780\n1#4:784\n614#5,7:785\n614#5,7:792\n*S KotlinDebug\n*F\n+ 1 LazyGridState.kt\nandroidx/compose/foundation/lazy/grid/LazyGridState\n*L\n415#1:773\n506#1:774\n506#1:775,2\n509#1:777\n509#1:778,2\n530#1:780,4\n632#1:785,7\n319#1:792,7\n*E\n"})
public final class y1 implements b5 {
    public static final int A = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final e1 f11181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f11182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private v0 f11183c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f11184d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final i1 f11185e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final e5<v0> f11186f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.interaction.j f11187g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f11188h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final b5 f11189i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f11190j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f11191k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.m
    private a3 f11192l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final b3 f11193m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.lazy.layout.e f11194n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.lazy.layout.k0<w0> f11195o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.lazy.layout.u f11196p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.lazy.layout.t1 f11197q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private final d1 f11198r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private final b f11199s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.lazy.layout.s1 f11200t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private final e5<Unit> f11201u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private final e5<Unit> f11202v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.l
    private final e5 f11203w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.l
    private final e5 f11204x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.lazy.layout.v1 f11205y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.l
    public static final a f11180z = new a();

    @qd.l
    private static final androidx.compose.runtime.saveable.d0<y1, ?> B = androidx.compose.runtime.saveable.b.b(new s1(), new t1());

    /* JADX INFO: compiled from: LazyGridState.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\f\u0012\u0004\u0012\u00020\u0007\u0012\u0002\b\u00030\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\b\u0010\tJ!\u0010\f\u001a\f\u0012\u0004\u0012\u00020\u0007\u0012\u0002\b\u00030\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\f\u0010\rR!\u0010\u000e\u001a\f\u0012\u0004\u0012\u00020\u0007\u0012\u0002\b\u00030\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/compose/foundation/lazy/grid/y1$a;", "", "<init>", "()V", "Landroidx/compose/foundation/lazy/grid/e1;", "prefetchStrategy", "Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/foundation/lazy/grid/y1;", "f", "(Landroidx/compose/foundation/lazy/grid/e1;)Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/foundation/lazy/layout/b0;", "cacheWindow", "g", "(Landroidx/compose/foundation/lazy/layout/b0;)Landroidx/compose/runtime/saveable/d0;", "Saver", "Landroidx/compose/runtime/saveable/d0;", "e", "()Landroidx/compose/runtime/saveable/d0;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List h(androidx.compose.runtime.saveable.h0 h0Var, y1 y1Var) {
            return CollectionsKt.Q(Integer.valueOf(y1Var.J()), Integer.valueOf(y1Var.K()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final y1 i(e1 e1Var, List list) {
            return new y1(((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue(), e1Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List j(androidx.compose.runtime.saveable.h0 h0Var, y1 y1Var) {
            return CollectionsKt.Q(Integer.valueOf(y1Var.J()), Integer.valueOf(y1Var.K()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final y1 k(androidx.compose.foundation.lazy.layout.b0 b0Var, List list) {
            return new y1(b0Var, ((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue());
        }

        @qd.l
        public final androidx.compose.runtime.saveable.d0<y1, ?> e() {
            return y1.B;
        }

        @qd.l
        @w2
        public final androidx.compose.runtime.saveable.d0<y1, ?> f(@qd.l final e1 e1Var) {
            return androidx.compose.runtime.saveable.b.b(new w1(), new Function1() { // from class: androidx.compose.foundation.lazy.grid.x1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return y1.a.i(e1Var, (List) obj);
                }
            });
        }

        @qd.l
        @w2
        public final androidx.compose.runtime.saveable.d0<y1, ?> g(@qd.l final androidx.compose.foundation.lazy.layout.b0 b0Var) {
            return androidx.compose.runtime.saveable.b.b(new u1(), new Function1() { // from class: androidx.compose.foundation.lazy.grid.v1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return y1.a.k(b0Var, (List) obj);
                }
            });
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: LazyGridState.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0004¨\u0006\n"}, d2 = {"androidx/compose/foundation/lazy/grid/y1$b", "Landroidx/compose/foundation/z5;", "", "b", "()I", "scrollOffset", "d", "contentSize", "c", "viewportSize", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements z5 {
        b() {
        }

        @Override // androidx.compose.foundation.z5
        public int b() {
            return y1.this.E();
        }

        @Override // androidx.compose.foundation.z5
        public int c() {
            return p0.c(y1.this.P());
        }

        @Override // androidx.compose.foundation.z5
        public int d() {
            return p0.a(y1.this.P());
        }
    }

    /* JADX INFO: compiled from: LazyGridState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/d4;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/d4;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.lazy.grid.LazyGridState$animateScrollToItem$2", f = "LazyGridState.kt", i = {}, l = {615}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<d4, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11207a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f11208b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f11210d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f11211e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(int i10, int i11, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f11210d = i10;
            this.f11211e = i11;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = y1.this.new c(this.f11210d, this.f11211e, continuation);
            cVar.f11208b = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f11207a;
            if (i10 == 0) {
                ResultKt.n(obj);
                d4 d4Var = (d4) this.f11208b;
                y1 y1Var = y1.this;
                k1.a aVar = new k1.a(d4Var, y1Var);
                int i11 = this.f11210d;
                int i12 = this.f11211e;
                int iU = y1Var.U();
                androidx.compose.ui.unit.e eVarI = y1.this.I();
                this.f11207a = 1;
                if (androidx.compose.foundation.lazy.layout.a2.c(aVar, i11, i12, iU, eVarI, this) == coroutineSingletons) {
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
        public final Object invoke(d4 d4Var, Continuation<? super Unit> continuation) {
            return ((c) create(d4Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: LazyGridState.kt */
    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J8\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0019\u0010\f\u001a\u0015\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b¢\u0006\u0002\b\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"androidx/compose/foundation/lazy/grid/y1$d", "Landroidx/compose/foundation/lazy/grid/d1;", "", "lineIndex", "", "Landroidx/compose/foundation/lazy/layout/t1$b;", "b", "(I)Ljava/util/List;", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/grid/b1;", "", "Lkotlin/ExtensionFunctionType;", "onPrefetchFinished", "a", "(ILkotlin/jvm/functions/Function1;)Ljava/util/List;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyGridState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridState.kt\nandroidx/compose/foundation/lazy/grid/LazyGridState$prefetchScope$1\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,772:1\n614#2,5:773\n620#2:783\n35#3,5:778\n59#4:784\n54#4:786\n90#5:785\n85#5:787\n*S KotlinDebug\n*F\n+ 1 LazyGridState.kt\nandroidx/compose/foundation/lazy/grid/LazyGridState$prefetchScope$1\n*L\n343#1:773,5\n343#1:783\n354#1:778,5\n365#1:784\n367#1:786\n365#1:785\n367#1:787\n*E\n"})
    public static final class d implements d1 {
        d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(List list, Ref.IntRef intRef, List list2, Function1 function1, int i10, v0 v0Var, t1.c cVar) {
            int iA = cVar.a();
            int iB = 0;
            for (int i11 = 0; i11 < iA; i11++) {
                iB += (int) (v0Var.a() == u3.Vertical ? cVar.b(i11) & 4294967295L : cVar.b(i11) >> 32);
            }
            if (list != null) {
                list.add(Integer.valueOf(iB));
            }
            if (intRef.f108334a != list2.size()) {
                intRef.f108334a++;
            } else if (function1 != null && list != null) {
                function1.invoke(new c1(i10, list));
            }
            return Unit.f107790a;
        }

        @Override // androidx.compose.foundation.lazy.grid.d1
        public List<t1.b> a(final int i10, final Function1<? super b1, Unit> function1) {
            ArrayList arrayList = new ArrayList();
            final ArrayList arrayList2 = function1 == null ? null : new ArrayList();
            m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
            y1 y1Var = y1.this;
            androidx.compose.runtime.snapshots.m mVarG = aVar.g();
            Function1<Object, Unit> function1L = mVarG != null ? mVarG.l() : null;
            androidx.compose.runtime.snapshots.m mVarM = aVar.m(mVarG);
            try {
                final v0 v0VarF = y1Var.L() ? y1Var.F() : (v0) y1Var.f11186f.getValue();
                if (v0VarF != null) {
                    final Ref.IntRef intRef = new Ref.IntRef();
                    intRef.f108334a = 1;
                    final List<Pair<Integer, androidx.compose.ui.unit.c>> listInvoke = v0VarF.u().invoke(Integer.valueOf(i10));
                    int size = listInvoke.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        Pair<Integer, androidx.compose.ui.unit.c> pair = listInvoke.get(i11);
                        arrayList.add(y1Var.X().o(pair.e().intValue(), pair.f().x(), y1Var.f11184d, new Function1() { // from class: androidx.compose.foundation.lazy.grid.z1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return y1.d.d(arrayList2, intRef, listInvoke, function1, i10, v0VarF, (t1.c) obj);
                            }
                        }));
                    }
                    Unit unit = Unit.f107790a;
                }
                aVar.z(mVarG, mVarM, function1L);
                return arrayList;
            } catch (Throwable th) {
                aVar.z(mVarG, mVarM, function1L);
                throw th;
            }
        }

        @Override // androidx.compose.foundation.lazy.grid.d1
        public List<t1.b> b(int i10) {
            return a(i10, null);
        }
    }

    /* JADX INFO: compiled from: LazyGridState.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"androidx/compose/foundation/lazy/grid/y1$e", "Landroidx/compose/ui/layout/b3;", "Landroidx/compose/ui/layout/a3;", "remeasurement", "", "t8", "(Landroidx/compose/ui/layout/a3;)V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e implements b3 {
        e() {
        }

        @Override // androidx.compose.ui.layout.b3
        public void t8(a3 a3Var) {
            y1.this.f11192l = a3Var;
        }
    }

    /* JADX INFO: compiled from: LazyGridState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.lazy.grid.LazyGridState$requestScrollToItem$1", f = "LazyGridState.kt", i = {}, l = {452}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class f extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11214a;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return y1.this.new f(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f11214a;
            if (i10 == 0) {
                ResultKt.n(obj);
                y1 y1Var = y1.this;
                this.f11214a = 1;
                if (z3.j(y1Var, null, this, 1, null) == coroutineSingletons) {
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
            return ((f) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: LazyGridState.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.lazy.grid.LazyGridState", f = "LazyGridState.kt", i = {0, 0}, l = {496, 498}, m = "scroll", n = {"scrollPriority", "block"}, s = {"L$0", "L$1"}, v = 1)
    static final class g extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f11216a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f11217b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f11218c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f11220e;

        g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f11218c = obj;
            this.f11220e |= Integer.MIN_VALUE;
            return y1.this.c(null, null, this);
        }
    }

    /* JADX INFO: compiled from: LazyGridState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/d4;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/d4;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.lazy.grid.LazyGridState$scrollToItem$2", f = "LazyGridState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class h extends SuspendLambda implements Function2<d4, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11221a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f11223c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f11224d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(int i10, int i11, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f11223c = i10;
            this.f11224d = i11;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return y1.this.new h(this.f11223c, this.f11224d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f11221a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            y1.this.r0(this.f11223c, this.f11224d, true);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(d4 d4Var, Continuation<? super Unit> continuation) {
            return ((h) create(d4Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    @w2
    public y1() {
        this(0, 0, (e1) null, 7, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ Object B(y1 y1Var, int i10, int i11, Continuation continuation, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        return y1Var.A(i10, i11, continuation);
    }

    public static /* synthetic */ void D(y1 y1Var, v0 v0Var, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        y1Var.C(v0Var, z10, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int E() {
        o0 o0VarP = P();
        return this.f11185e.c() + (p0.b(o0VarP) * p0.d(o0VarP));
    }

    private static Object S(y1 y1Var) {
        return y1Var.f11185e.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int U() {
        return f0() * 100;
    }

    public static /* synthetic */ void Y() {
    }

    private final void g0(float f10, o0 o0Var) {
        if (this.f11191k) {
            this.f11181a.d(this.f11198r, f10, o0Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i0(y1 y1Var, int i10, z2 z2Var) {
        e1 e1Var = y1Var.f11181a;
        m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
        androidx.compose.runtime.snapshots.m mVarG = aVar.g();
        aVar.z(mVarG, aVar.m(mVarG), mVarG != null ? mVarG.l() : null);
        e1Var.a(z2Var, i10);
        return Unit.f107790a;
    }

    public static /* synthetic */ void k0(y1 y1Var, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        y1Var.j0(i10, i11);
    }

    public static /* synthetic */ Object m0(y1 y1Var, int i10, int i11, Continuation continuation, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        return y1Var.l0(i10, i11, continuation);
    }

    private static final float n0(y1 y1Var, float f10) {
        return -y1Var.h0(-f10);
    }

    private void o0(boolean z10) {
        this.f11204x.setValue(Boolean.valueOf(z10));
    }

    private void p0(boolean z10) {
        this.f11203w.setValue(Boolean.valueOf(z10));
    }

    public static float q(y1 y1Var, float f10) {
        return -y1Var.h0(-f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List s(androidx.compose.runtime.saveable.h0 h0Var, y1 y1Var) {
        return CollectionsKt.Q(Integer.valueOf(y1Var.f11185e.a()), Integer.valueOf(y1Var.f11185e.c()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y1 t(List list) {
        return new y1(((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue());
    }

    @qd.m
    public final Object A(@androidx.annotation.g0(from = 0) int i10, int i11, @qd.l Continuation<? super Unit> continuation) {
        Object objI = b5.i(this, null, new c(i10, i11, null), continuation, 1, null);
        return objI == CoroutineSingletons.COROUTINE_SUSPENDED ? objI : Unit.f107790a;
    }

    public final void C(@qd.l v0 v0Var, boolean z10, boolean z11) {
        z0 z0VarR;
        w0[] w0VarArrB;
        w0 w0Var;
        this.f11197q.q(v0Var.i().size());
        if (z10 || !this.f11182b) {
            if (z10) {
                this.f11182b = true;
            }
            this.f11188h -= v0Var.o();
            this.f11186f.setValue(v0Var);
            o0(v0Var.m());
            p0(v0Var.n());
            if (z11) {
                this.f11185e.i(v0Var.s());
            } else {
                this.f11185e.h(v0Var);
                if (this.f11191k) {
                    this.f11181a.f(this.f11198r, v0Var);
                }
            }
            if (z10) {
                this.f11205y.g(v0Var.z(), v0Var.q(), v0Var.p());
            }
            this.f11190j++;
            return;
        }
        this.f11183c = v0Var;
        m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
        androidx.compose.runtime.snapshots.m mVarG = aVar.g();
        Function1<Object, Unit> function1L = mVarG != null ? mVarG.l() : null;
        androidx.compose.runtime.snapshots.m mVarM = aVar.m(mVarG);
        try {
            if (this.f11205y.d() && v0Var.s() == this.f11185e.c() && (z0VarR = v0Var.r()) != null && (w0VarArrB = z0VarR.b()) != null && (w0Var = (w0) ArraysKt.Fc(w0VarArrB)) != null && w0Var.getIndex() == this.f11185e.a()) {
                this.f11205y.f();
            }
            Unit unit = Unit.f107790a;
            aVar.z(mVarG, mVarM, function1L);
        } catch (Throwable th) {
            aVar.z(mVarG, mVarM, function1L);
            throw th;
        }
    }

    @qd.m
    public final v0 F() {
        return this.f11183c;
    }

    @qd.l
    public final androidx.compose.foundation.lazy.layout.e G() {
        return this.f11194n;
    }

    @qd.l
    public final androidx.compose.foundation.lazy.layout.u H() {
        return this.f11196p;
    }

    @qd.l
    public final androidx.compose.ui.unit.e I() {
        return this.f11186f.getValue().q();
    }

    @d0.b
    public final int J() {
        return this.f11185e.a();
    }

    @d0.b
    public final int K() {
        return this.f11185e.c();
    }

    public final boolean L() {
        return this.f11182b;
    }

    @qd.l
    public final androidx.compose.foundation.interaction.h M() {
        return this.f11187g;
    }

    @qd.l
    public final androidx.compose.foundation.interaction.j N() {
        return this.f11187g;
    }

    @qd.l
    public final androidx.compose.foundation.lazy.layout.k0<w0> O() {
        return this.f11195o;
    }

    @d0.b
    @qd.l
    public final o0 P() {
        return this.f11186f.getValue();
    }

    @qd.l
    public final e5<Unit> Q() {
        return this.f11202v;
    }

    @qd.l
    public final IntRange R() {
        return this.f11185e.b().getValue();
    }

    public final int T() {
        return this.f11190j;
    }

    @qd.l
    public final androidx.compose.foundation.lazy.layout.s1 V() {
        return this.f11200t;
    }

    @qd.l
    public final e5<Unit> W() {
        return this.f11201u;
    }

    @qd.l
    public final androidx.compose.foundation.lazy.layout.t1 X() {
        return this.f11197q;
    }

    @qd.l
    public final e1 Z() {
        return this.f11181a;
    }

    @Override // androidx.compose.foundation.gestures.b5
    public boolean a() {
        return this.f11189i.a();
    }

    public final boolean a0() {
        return this.f11191k;
    }

    @Override // androidx.compose.foundation.gestures.b5
    public float b(float f10) {
        return this.f11189i.b(f10);
    }

    @qd.m
    public final a3 b0() {
        return this.f11192l;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x006a, code lost:
    
        if (r8.c(r6, r7, r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.compose.foundation.gestures.b5
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object c(@qd.l z4 z4Var, @qd.l Function2<? super d4, ? super Continuation<? super Unit>, ? extends Object> function2, @qd.l Continuation<? super Unit> continuation) {
        g gVar;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i10 = gVar.f11220e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f11220e = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(continuation);
            }
        }
        Object obj = gVar.f11218c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = gVar.f11220e;
        if (i11 == 0) {
            ResultKt.n(obj);
            if (this.f11186f.getValue() == f2.f10915a) {
                androidx.compose.foundation.lazy.layout.e eVar = this.f11194n;
                gVar.f11216a = z4Var;
                gVar.f11217b = function2;
                gVar.f11220e = 1;
                if (eVar.l(gVar) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return Unit.f107790a;
            }
            function2 = (Function2) gVar.f11217b;
            z4Var = (z4) gVar.f11216a;
            ResultKt.n(obj);
        }
        b5 b5Var = this.f11189i;
        gVar.f11216a = null;
        gVar.f11217b = null;
        gVar.f11220e = 2;
    }

    @qd.l
    public final b3 c0() {
        return this.f11193m;
    }

    public final float d0() {
        return this.f11205y.c();
    }

    public final float e0() {
        return this.f11188h;
    }

    public final int f0() {
        return this.f11186f.getValue().A();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.foundation.gestures.b5
    public boolean g() {
        return ((Boolean) this.f11203w.getValue()).booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.b5
    public boolean h() {
        return this.f11189i.h();
    }

    public final float h0(float f10) {
        v0 v0Var;
        if ((f10 < 0.0f && !g()) || (f10 > 0.0f && !l())) {
            return 0.0f;
        }
        if (Math.abs(this.f11188h) > 0.5f) {
            androidx.compose.foundation.internal.g.i("entered drag with non-zero pending scroll");
        }
        float f11 = this.f11188h + f10;
        this.f11188h = f11;
        if (Math.abs(f11) > 0.5f) {
            float f12 = this.f11188h;
            int iL0 = MathKt.L0(f12);
            v0 v0VarL = this.f11186f.getValue().l(iL0, !this.f11182b);
            if (v0VarL != null && (v0Var = this.f11183c) != null) {
                v0 v0VarL2 = v0Var.l(iL0, true);
                if (v0VarL2 != null) {
                    this.f11183c = v0VarL2;
                } else {
                    v0VarL = null;
                }
            }
            if (v0VarL != null) {
                C(v0VarL, this.f11182b, true);
                androidx.compose.foundation.lazy.layout.a3.h(this.f11201u);
                g0(f12 - this.f11188h, v0VarL);
            } else {
                a3 a3Var = this.f11192l;
                if (a3Var != null) {
                    a3Var.j();
                }
                g0(f12 - this.f11188h, P());
            }
        }
        if (Math.abs(this.f11188h) <= 0.5f) {
            return f10;
        }
        float f13 = f10 - this.f11188h;
        this.f11188h = 0.0f;
        return f13;
    }

    public final void j0(@androidx.annotation.g0(from = 0) int i10, int i11) {
        if (this.f11189i.a()) {
            kotlinx.coroutines.k.f(this.f11186f.getValue().p(), null, null, new f(null), 3, null);
        }
        r0(i10, i11, false);
    }

    @Override // androidx.compose.foundation.gestures.b5
    public boolean k() {
        return this.f11189i.k();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.foundation.gestures.b5
    public boolean l() {
        return ((Boolean) this.f11204x.getValue()).booleanValue();
    }

    @qd.m
    public final Object l0(@androidx.annotation.g0(from = 0) int i10, int i11, @qd.l Continuation<? super Unit> continuation) {
        Object objI = b5.i(this, null, new h(i10, i11, null), continuation, 1, null);
        return objI == CoroutineSingletons.COROUTINE_SUSPENDED ? objI : Unit.f107790a;
    }

    @Override // androidx.compose.foundation.gestures.b5
    @qd.m
    public z5 n() {
        return this.f11199s;
    }

    public final void q0(boolean z10) {
        this.f11191k = z10;
    }

    public final void r0(int i10, int i11, boolean z10) {
        if (this.f11185e.a() != i10 || this.f11185e.c() != i11) {
            this.f11195o.p();
            Object obj = this.f11181a;
            androidx.compose.foundation.lazy.layout.i iVar = obj instanceof androidx.compose.foundation.lazy.layout.i ? (androidx.compose.foundation.lazy.layout.i) obj : null;
            if (iVar != null) {
                iVar.E();
            }
        }
        this.f11185e.d(i10, i11);
        if (!z10) {
            androidx.compose.foundation.lazy.layout.a3.h(this.f11202v);
            return;
        }
        a3 a3Var = this.f11192l;
        if (a3Var != null) {
            a3Var.j();
        }
    }

    public final int s0(@qd.l z zVar, int i10) {
        return this.f11185e.j(zVar, i10);
    }

    @w2
    public y1(final int i10, int i11, @qd.l e1 e1Var) {
        this.f11181a = e1Var;
        this.f11185e = new i1(i10, i11);
        this.f11186f = t8.k(f2.f10915a, t8.o());
        this.f11187g = androidx.compose.foundation.interaction.i.a();
        this.f11189i = d5.b(new Function1() { // from class: androidx.compose.foundation.lazy.grid.q1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Float.valueOf(y1.q(this.f11103a, ((Float) obj).floatValue()));
            }
        });
        this.f11191k = true;
        this.f11193m = new e();
        this.f11194n = new androidx.compose.foundation.lazy.layout.e();
        this.f11195o = new androidx.compose.foundation.lazy.layout.k0<>();
        this.f11196p = new androidx.compose.foundation.lazy.layout.u();
        e1Var.getClass();
        this.f11197q = new androidx.compose.foundation.lazy.layout.t1(null, new Function1() { // from class: androidx.compose.foundation.lazy.grid.r1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return y1.i0(this.f11104a, i10, (z2) obj);
            }
        });
        this.f11198r = new d();
        this.f11199s = new b();
        this.f11200t = new androidx.compose.foundation.lazy.layout.s1();
        this.f11201u = androidx.compose.foundation.lazy.layout.a3.d(null, 1, null);
        this.f11202v = androidx.compose.foundation.lazy.layout.a3.d(null, 1, null);
        Boolean bool = Boolean.FALSE;
        this.f11203w = y8.g(bool, null, 2, null);
        this.f11204x = y8.g(bool, null, 2, null);
        this.f11205y = new androidx.compose.foundation.lazy.layout.v1();
    }

    public /* synthetic */ y1(int i10, int i11, e1 e1Var, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0 : i10, (i12 & 2) != 0 ? 0 : i11, (i12 & 4) != 0 ? f1.b(0, 1, null) : e1Var);
    }

    public /* synthetic */ y1(androidx.compose.foundation.lazy.layout.b0 b0Var, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(b0Var, (i12 & 2) != 0 ? 0 : i10, (i12 & 4) != 0 ? 0 : i11);
    }

    @w2
    public y1(@qd.l androidx.compose.foundation.lazy.layout.b0 b0Var, int i10, int i11) {
        this(i10, i11, new androidx.compose.foundation.lazy.grid.g(b0Var));
    }

    public /* synthetic */ y1(int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0 : i10, (i12 & 2) != 0 ? 0 : i11);
    }

    public y1(int i10, int i11) {
        this(i10, i11, f1.b(0, 1, null));
    }
}