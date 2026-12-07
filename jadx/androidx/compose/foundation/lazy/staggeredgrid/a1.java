package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.collection.a2;
import androidx.collection.b2;
import androidx.compose.foundation.gestures.b5;
import androidx.compose.foundation.gestures.d4;
import androidx.compose.foundation.gestures.d5;
import androidx.compose.foundation.gestures.u3;
import androidx.compose.foundation.gestures.z3;
import androidx.compose.foundation.lazy.layout.h3;
import androidx.compose.foundation.lazy.layout.s1;
import androidx.compose.foundation.lazy.layout.t1;
import androidx.compose.foundation.lazy.layout.v1;
import androidx.compose.foundation.lazy.staggeredgrid.s0;
import androidx.compose.foundation.z4;
import androidx.compose.foundation.z5;
import androidx.compose.runtime.a9;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.snapshots.m;
import androidx.compose.runtime.t8;
import androidx.compose.runtime.y8;
import androidx.compose.ui.layout.a3;
import androidx.compose.ui.layout.b3;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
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
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: LazyStaggeredGridState.kt */
/* JADX INFO: loaded from: classes.dex */
@a9
@Metadata(d1 = {"\u0000\u008b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n*\u0001X\b\u0007\u0018\u0000 C2\u00020\u0001:\u0001FB#\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB\u001d\b\u0016\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u000f2\b\b\u0002\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\tH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020$H\u0000¢\u0006\u0004\b&\u0010'JA\u00100\u001a\u00020\u00162\u0006\u0010)\u001a\u00020(2'\u0010/\u001a#\b\u0001\u0012\u0004\u0012\u00020+\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160,\u0012\u0006\u0012\u0004\u0018\u00010-0*¢\u0006\u0002\b.H\u0096@¢\u0006\u0004\b0\u00101J\"\u00104\u001a\u00020\u00162\u0006\u00102\u001a\u00020\t2\b\b\u0002\u00103\u001a\u00020\tH\u0086@¢\u0006\u0004\b4\u00105J\"\u00106\u001a\u00020\u00162\u0006\u00102\u001a\u00020\t2\b\b\u0002\u00103\u001a\u00020\tH\u0086@¢\u0006\u0004\b6\u00105J!\u00107\u001a\u00020\u00162\b\b\u0001\u00102\u001a\u00020\t2\b\b\u0002\u00103\u001a\u00020\t¢\u0006\u0004\b7\u0010\fJ'\u00109\u001a\u00020\u00162\u0006\u00102\u001a\u00020\t2\u0006\u00103\u001a\u00020\t2\u0006\u00108\u001a\u00020$H\u0000¢\u0006\u0004\b9\u0010:J\u001f\u0010>\u001a\u00020\u00022\u0006\u0010<\u001a\u00020;2\u0006\u0010=\u001a\u00020\u0002H\u0000¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b@\u0010\u0012J)\u0010C\u001a\u00020\u00162\u0006\u0010A\u001a\u00020\u00142\u0006\u0010%\u001a\u00020$2\b\b\u0002\u0010B\u001a\u00020$H\u0000¢\u0006\u0004\bC\u0010DR$\u0010J\u001a\u00020$2\u0006\u0010E\u001a\u00020$8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR(\u0010N\u001a\u0004\u0018\u00010\u00142\b\u0010E\u001a\u0004\u0018\u00010\u00148\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b@\u0010K\u001a\u0004\bL\u0010MR\u001a\u0010S\u001a\u00020O8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b0\u0010P\u001a\u0004\bQ\u0010RR\u001a\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00140T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010[\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u001a\u0010a\u001a\u00020\\8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`R+\u0010f\u001a\u00020$2\u0006\u0010b\u001a\u00020$8V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bc\u0010V\u001a\u0004\bc\u0010I\"\u0004\bd\u0010eR+\u0010j\u001a\u00020$2\u0006\u0010b\u001a\u00020$8V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bg\u0010V\u001a\u0004\bh\u0010I\"\u0004\bi\u0010eR(\u0010o\u001a\u0004\u0018\u00010k2\b\u0010E\u001a\u0004\u0018\u00010k8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bl\u0010m\u001a\u0004\bG\u0010nR\u001a\u0010u\u001a\u00020p8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bq\u0010r\u001a\u0004\bs\u0010tR\u001a\u0010{\u001a\u00020v8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bw\u0010x\u001a\u0004\by\u0010zR\u001b\u0010\u0080\u0001\u001a\u00020|8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bh\u0010}\u001a\u0004\b~\u0010\u007fR&\u0010\u0084\u0001\u001a\u00020$8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b\u0081\u0001\u0010G\u001a\u0005\b\u0082\u0001\u0010I\"\u0005\b\u0083\u0001\u0010eR \u0010\u008a\u0001\u001a\u00030\u0085\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0017\u0010\u008d\u0001\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0018\u0010\u008f\u0001\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008e\u0001\u0010LR(\u0010\u0095\u0001\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0005\b\u0092\u0001\u0010\u000e\"\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0019\u0010\u0097\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0091\u0001R\u001f\u0010\u009c\u0001\u001a\n\u0012\u0005\u0012\u00030\u0099\u00010\u0098\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R \u0010¢\u0001\u001a\u00030\u009d\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u009e\u0001\u0010\u009f\u0001\u001a\u0006\b \u0001\u0010¡\u0001R \u0010¨\u0001\u001a\u00030£\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b¤\u0001\u0010¥\u0001\u001a\u0006\b¦\u0001\u0010§\u0001R'\u0010¯\u0001\u001a\n\u0012\u0005\u0012\u00030ª\u00010©\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b«\u0001\u0010¬\u0001\u001a\u0006\b\u00ad\u0001\u0010®\u0001R\u001f\u0010´\u0001\u001a\u00030°\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b±\u0001\u0010V\u001a\u0006\b²\u0001\u0010³\u0001R\u001e\u0010¶\u0001\u001a\u00030°\u00018\u0000X\u0080\u0004¢\u0006\u000e\n\u0004\b6\u0010V\u001a\u0006\bµ\u0001\u0010³\u0001R\u0018\u0010º\u0001\u001a\u00030·\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¸\u0001\u0010¹\u0001R\u0013\u0010»\u0001\u001a\u00020\t8F¢\u0006\u0007\u001a\u0005\b\u0091\u0001\u0010\u000eR\u0013\u0010½\u0001\u001a\u00020\t8F¢\u0006\u0007\u001a\u0005\b¼\u0001\u0010\u000eR\u0014\u0010À\u0001\u001a\u00020\u001d8F¢\u0006\b\u001a\u0006\b¾\u0001\u0010¿\u0001R\u0015\u0010Á\u0001\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bw\u0010IR\u0015\u0010Â\u0001\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bg\u0010IR\u001a\u0010Å\u0001\u001a\u0005\u0018\u00010Ã\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0086\u0001\u0010Ä\u0001R\u0015\u0010!\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bÆ\u0001\u0010\u000eR\u0015\u0010Ê\u0001\u001a\u00030Ç\u00018F¢\u0006\b\u001a\u0006\bÈ\u0001\u0010É\u0001R!\u0010Ð\u0001\u001a\u00030Ë\u00018@X\u0080\u0084\u0002¢\u0006\u0010\u001a\u0006\bÌ\u0001\u0010Í\u0001*\u0006\bÎ\u0001\u0010Ï\u0001R\u0015\u0010Ñ\u0001\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bF\u0010IR\u0017\u0010Ô\u0001\u001a\u00020\u000f8@X\u0080\u0004¢\u0006\b\u001a\u0006\bÒ\u0001\u0010Ó\u0001¨\u0006Õ\u0001"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/a1;", "Landroidx/compose/foundation/gestures/b5;", "", "initialFirstVisibleItems", "initialFirstVisibleOffsets", "Landroidx/compose/foundation/lazy/layout/h3;", "prefetchScheduler", "<init>", "([I[ILandroidx/compose/foundation/lazy/layout/h3;)V", "", "initialFirstVisibleItemIndex", "initialFirstVisibleItemOffset", "(II)V", "B", "()I", "", "distance", "f0", "(F)F", "delta", "Landroidx/compose/foundation/lazy/staggeredgrid/k0;", "info", "", "d0", "(FLandroidx/compose/foundation/lazy/staggeredgrid/k0;)V", "Landroidx/collection/s0;", "prefetchHandlesUsed", "D", "(Landroidx/collection/s0;)V", "Landroidx/compose/foundation/lazy/staggeredgrid/c0;", "C", "(Landroidx/compose/foundation/lazy/staggeredgrid/c0;)V", "itemIndex", "laneCount", "E", "(II)[I", "", "isLookingAhead", "i0", "(Z)F", "Landroidx/compose/foundation/z4;", "scrollPriority", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/d4;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "c", "(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "index", "scrollOffset", "j0", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "x", "g0", "forceRemeasure", "q0", "(IIZ)V", "Landroidx/compose/foundation/lazy/layout/t0;", "itemProvider", "firstItemIndex", "r0", "(Landroidx/compose/foundation/lazy/layout/t0;[I)[I", "b", "result", "visibleItemsStayedTheSame", "z", "(Landroidx/compose/foundation/lazy/staggeredgrid/k0;ZZ)V", "value", "a", "Z", "K", "()Z", "hasLookaheadOccurred", "Landroidx/compose/foundation/lazy/staggeredgrid/k0;", "F", "()Landroidx/compose/foundation/lazy/staggeredgrid/k0;", "approachLayoutInfo", "Landroidx/compose/foundation/lazy/staggeredgrid/q0;", "Landroidx/compose/foundation/lazy/staggeredgrid/q0;", "c0", "()Landroidx/compose/foundation/lazy/staggeredgrid/q0;", "scrollPosition", "Landroidx/compose/runtime/e5;", "d", "Landroidx/compose/runtime/e5;", "layoutInfoState", "androidx/compose/foundation/lazy/staggeredgrid/a1$b", "e", "Landroidx/compose/foundation/lazy/staggeredgrid/a1$b;", "_scrollIndicatorState", "Landroidx/compose/foundation/lazy/staggeredgrid/b0;", "f", "Landroidx/compose/foundation/lazy/staggeredgrid/b0;", "O", "()Landroidx/compose/foundation/lazy/staggeredgrid/b0;", "laneInfo", "<set-?>", "g", "n0", "(Z)V", "canScrollForward", "h", "l", "m0", "canScrollBackward", "Landroidx/compose/ui/layout/a3;", "i", "Landroidx/compose/ui/layout/a3;", "()Landroidx/compose/ui/layout/a3;", "remeasurement", "Landroidx/compose/ui/layout/b3;", "j", "Landroidx/compose/ui/layout/b3;", "a0", "()Landroidx/compose/ui/layout/b3;", "remeasurementModifier", "Landroidx/compose/foundation/lazy/layout/e;", "k", "Landroidx/compose/foundation/lazy/layout/e;", "G", "()Landroidx/compose/foundation/lazy/layout/e;", "awaitLayoutModifier", "Landroidx/compose/foundation/lazy/layout/u;", "Landroidx/compose/foundation/lazy/layout/u;", "H", "()Landroidx/compose/foundation/lazy/layout/u;", "beyondBoundsInfo", "m", "Y", "p0", "prefetchingEnabled", "Landroidx/compose/foundation/lazy/layout/t1;", "n", "Landroidx/compose/foundation/lazy/layout/t1;", "X", "()Landroidx/compose/foundation/lazy/layout/t1;", "prefetchState", "o", "Landroidx/compose/foundation/gestures/b5;", "scrollableState", "p", "scrollToBeConsumed", "q", "I", "Q", "o0", "(I)V", "measurePassCount", "r", "prefetchBaseIndex", "Landroidx/collection/a2;", "Landroidx/compose/foundation/lazy/layout/t1$b;", "s", "Landroidx/collection/a2;", "currentItemPrefetchHandles", "Landroidx/compose/foundation/interaction/j;", "t", "Landroidx/compose/foundation/interaction/j;", "S", "()Landroidx/compose/foundation/interaction/j;", "mutableInteractionSource", "Landroidx/compose/foundation/lazy/layout/s1;", "u", "Landroidx/compose/foundation/lazy/layout/s1;", "V", "()Landroidx/compose/foundation/lazy/layout/s1;", "pinnedItems", "Landroidx/compose/foundation/lazy/layout/k0;", "Landroidx/compose/foundation/lazy/staggeredgrid/n0;", "v", "Landroidx/compose/foundation/lazy/layout/k0;", "M", "()Landroidx/compose/foundation/lazy/layout/k0;", "itemAnimator", "Landroidx/compose/foundation/lazy/layout/a3;", "w", "W", "()Landroidx/compose/runtime/e5;", "placementScopeInvalidator", "R", "measurementScopeInvalidator", "Landroidx/compose/foundation/lazy/layout/v1;", "y", "Landroidx/compose/foundation/lazy/layout/v1;", "_lazyLayoutScrollDeltaBetweenPasses", "firstVisibleItemIndex", "J", "firstVisibleItemScrollOffset", "P", "()Landroidx/compose/foundation/lazy/staggeredgrid/c0;", "layoutInfo", "lastScrolledForward", "lastScrolledBackward", "Landroidx/compose/foundation/z5;", "()Landroidx/compose/foundation/z5;", "scrollIndicatorState", "N", "Landroidx/compose/foundation/interaction/h;", "L", "()Landroidx/compose/foundation/interaction/h;", "interactionSource", "Lkotlin/ranges/IntRange;", "T", "()Lkotlin/ranges/IntRange;", "getNearestRange$foundation$delegate", "(Landroidx/compose/foundation/lazy/staggeredgrid/a1;)Ljava/lang/Object;", "nearestRange", "isScrollInProgress", "b0", "()F", "scrollDeltaBetweenPasses", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyStaggeredGridState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridState.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 4 IntObjectMap.kt\nandroidx/collection/IntObjectMap\n+ 5 IntObjectMap.kt\nandroidx/collection/MutableIntObjectMap\n+ 6 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 7 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n*L\n1#1,687:1\n85#2:688\n117#2,2:689\n85#2:691\n117#2,2:692\n85#2:694\n51#3,4:695\n97#3,4:756\n425#4:699\n354#4,6:701\n364#4,3:708\n367#4,2:712\n370#4,6:718\n397#4,3:725\n354#4,6:728\n364#4,3:735\n367#4,9:739\n400#4:748\n747#5:700\n749#5,4:714\n753#5:724\n1399#6:707\n1270#6:711\n1399#6:734\n1270#6:738\n614#7,7:749\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridState.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState\n*L\n184#1:688\n184#1:689,2\n187#1:691\n187#1:692,2\n265#1:694\n299#1:695,4\n646#1:756,4\n517#1:699\n555#1:701,6\n555#1:708,3\n555#1:712,2\n555#1:718,6\n567#1:725,3\n567#1:728,6\n567#1:735,3\n567#1:739,9\n567#1:748\n555#1:700\n555#1:714,4\n555#1:724\n555#1:707\n555#1:711\n567#1:734\n567#1:738\n582#1:749,7\n*E\n"})
public final class a1 implements b5 {
    public static final int A = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f11858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private k0 f11859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final q0 f11860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final e5<k0> f11861d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final b f11862e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final b0 f11863f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final e5 f11864g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final e5 f11865h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private a3 f11866i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final b3 f11867j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.lazy.layout.e f11868k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.lazy.layout.u f11869l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f11870m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private final t1 f11871n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private final b5 f11872o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f11873p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f11874q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f11875r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private final a2<t1.b> f11876s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.interaction.j f11877t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private final s1 f11878u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.lazy.layout.k0<n0> f11879v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.l
    private final e5<Unit> f11880w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.l
    private final e5<Unit> f11881x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    private final v1 f11882y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.l
    public static final a f11857z = new a();

    @qd.l
    private static final androidx.compose.runtime.saveable.d0<a1, Object> B = androidx.compose.runtime.saveable.b.b(new x0(), new y0());

    /* JADX INFO: compiled from: LazyStaggeredGridState.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/a1$a;", "", "<init>", "()V", "Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/foundation/lazy/staggeredgrid/a1;", "Saver", "Landroidx/compose/runtime/saveable/d0;", "a", "()Landroidx/compose/runtime/saveable/d0;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final androidx.compose.runtime.saveable.d0<a1, Object> a() {
            return a1.B;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: LazyStaggeredGridState.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0004¨\u0006\n"}, d2 = {"androidx/compose/foundation/lazy/staggeredgrid/a1$b", "Landroidx/compose/foundation/z5;", "", "b", "()I", "scrollOffset", "d", "contentSize", "c", "viewportSize", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements z5 {
        b() {
        }

        @Override // androidx.compose.foundation.z5
        public int b() {
            return a1.this.B();
        }

        @Override // androidx.compose.foundation.z5
        public int c() {
            return m0.f(a1.this.P());
        }

        @Override // androidx.compose.foundation.z5
        public int d() {
            return m0.b(a1.this.P(), a1.this.N());
        }
    }

    /* JADX INFO: compiled from: LazyStaggeredGridState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/d4;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/d4;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$animateScrollToItem$2", f = "LazyStaggeredGridState.kt", i = {}, l = {396}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<d4, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11884a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f11885b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f11887d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f11888e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f11889f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ k0 f11890g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(int i10, int i11, int i12, k0 k0Var, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f11887d = i10;
            this.f11888e = i11;
            this.f11889f = i12;
            this.f11890g = k0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = a1.this.new c(this.f11887d, this.f11888e, this.f11889f, this.f11890g, continuation);
            cVar.f11885b = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f11884a;
            if (i10 == 0) {
                ResultKt.n(obj);
                s0.a aVar = new s0.a((d4) this.f11885b, a1.this);
                int i11 = this.f11887d;
                int i12 = this.f11888e;
                int i13 = this.f11889f;
                androidx.compose.ui.unit.e eVarO = this.f11890g.o();
                this.f11884a = 1;
                if (androidx.compose.foundation.lazy.layout.a2.c(aVar, i11, i12, i13, eVarO, this) == coroutineSingletons) {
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

    /* JADX INFO: compiled from: LazyStaggeredGridState.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"androidx/compose/foundation/lazy/staggeredgrid/a1$d", "Landroidx/compose/ui/layout/b3;", "Landroidx/compose/ui/layout/a3;", "remeasurement", "", "t8", "(Landroidx/compose/ui/layout/a3;)V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements b3 {
        d() {
        }

        @Override // androidx.compose.ui.layout.b3
        public void t8(a3 a3Var) {
            a1.this.f11866i = a3Var;
        }
    }

    /* JADX INFO: compiled from: LazyStaggeredGridState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$requestScrollToItem$1", f = "LazyStaggeredGridState.kt", i = {}, l = {420}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11892a;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a1.this.new e(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f11892a;
            if (i10 == 0) {
                ResultKt.n(obj);
                a1 a1Var = a1.this;
                this.f11892a = 1;
                if (z3.j(a1Var, null, this, 1, null) == coroutineSingletons) {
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
            return ((e) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: LazyStaggeredGridState.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState", f = "LazyStaggeredGridState.kt", i = {0, 0}, l = {282, 284}, m = "scroll", n = {"scrollPriority", "block"}, s = {"L$0", "L$1"}, v = 1)
    static final class f extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f11894a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f11895b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f11896c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f11898e;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f11896c = obj;
            this.f11898e |= Integer.MIN_VALUE;
            return a1.this.c(null, null, this);
        }
    }

    /* JADX INFO: compiled from: LazyStaggeredGridState.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final /* synthetic */ class g extends FunctionReferenceImpl implements Function2<Integer, Integer, int[]> {
        g(Object obj) {
            super(2, obj, a1.class, "fillNearestIndices", "fillNearestIndices(II)[I", 0);
        }

        public final int[] i(int i10, int i11) {
            return ((a1) this.receiver).E(i10, i11);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ int[] invoke(Integer num, Integer num2) {
            return i(num.intValue(), num2.intValue());
        }
    }

    /* JADX INFO: compiled from: LazyStaggeredGridState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/d4;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/d4;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$scrollToItem$2", f = "LazyStaggeredGridState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class h extends SuspendLambda implements Function2<d4, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11899a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f11901c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f11902d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(int i10, int i11, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f11901c = i10;
            this.f11902d = i11;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a1.this.new h(this.f11901c, this.f11902d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f11899a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            a1.this.q0(this.f11901c, this.f11902d, true);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(d4 d4Var, Continuation<? super Unit> continuation) {
            return ((h) create(d4Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public a1(@qd.l int[] iArr, @qd.l int[] iArr2, @qd.m h3 h3Var) {
        this.f11860c = new q0(iArr, iArr2, new g(this));
        this.f11861d = t8.k(m0.e(), t8.o());
        this.f11862e = new b();
        this.f11863f = new b0();
        Boolean bool = Boolean.FALSE;
        this.f11864g = y8.g(bool, null, 2, null);
        this.f11865h = y8.g(bool, null, 2, null);
        this.f11867j = new d();
        this.f11868k = new androidx.compose.foundation.lazy.layout.e();
        this.f11869l = new androidx.compose.foundation.lazy.layout.u();
        this.f11870m = true;
        this.f11871n = new t1(h3Var, null, 2, null);
        this.f11872o = d5.b(new Function1() { // from class: androidx.compose.foundation.lazy.staggeredgrid.z0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Float.valueOf(a1.q(this.f12185a, ((Float) obj).floatValue()));
            }
        });
        this.f11875r = -1;
        this.f11876s = androidx.collection.r0.j();
        this.f11877t = androidx.compose.foundation.interaction.i.a();
        this.f11878u = new s1();
        this.f11879v = new androidx.compose.foundation.lazy.layout.k0<>();
        this.f11880w = androidx.compose.foundation.lazy.layout.a3.d(null, 1, null);
        this.f11881x = androidx.compose.foundation.lazy.layout.a3.d(null, 1, null);
        this.f11882y = new v1();
    }

    public static /* synthetic */ void A(a1 a1Var, k0 k0Var, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        a1Var.z(k0Var, z10, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int B() {
        c0 c0VarP = P();
        if (c0VarP.d() == 0) {
            return 0;
        }
        return this.f11860c.f() + ((this.f11860c.c() * m0.g(c0VarP)) / N());
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void C(c0 c0Var) {
        List<p> listI = c0Var.i();
        if (this.f11875r == -1 || listI.isEmpty()) {
            return;
        }
        int index = ((p) CollectionsKt.G2(listI)).getIndex();
        int index2 = ((p) CollectionsKt.u3(listI)).getIndex();
        int i10 = this.f11875r;
        if (index > i10 || i10 > index2) {
            this.f11875r = -1;
            a2<t1.b> a2Var = this.f11876s;
            Object[] objArr = a2Var.f6157c;
            long[] jArr = a2Var.f6155a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i11 = 0;
                while (true) {
                    long j10 = jArr[i11];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i12 = 8 - ((~(i11 - length)) >>> 31);
                        for (int i13 = 0; i13 < i12; i13++) {
                            if ((255 & j10) < 128) {
                                ((t1.b) objArr[(i11 << 3) + i13]).cancel();
                            }
                            j10 >>= 8;
                        }
                        if (i12 != 8) {
                            break;
                        } else if (i11 == length) {
                            break;
                        } else {
                            i11++;
                        }
                    }
                }
            }
            this.f11876s.P();
        }
    }

    private final void D(androidx.collection.s0 s0Var) {
        a2<t1.b> a2Var = this.f11876s;
        long[] jArr = a2Var.f6155a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        int i13 = (i10 << 3) + i12;
                        int i14 = a2Var.f6156b[i13];
                        t1.b bVar = (t1.b) a2Var.f6157c[i13];
                        boolean zD = s0Var.d(i14);
                        if (!zD) {
                            bVar.cancel();
                        }
                        if (!zD) {
                            a2Var.h0(i13);
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int[] E(int i10, int i11) {
        int iMin;
        int[] iArr = new int[i11];
        if (this.f11861d.getValue().v().b(i10)) {
            ArraysKt.T1(iArr, i10, 0, 0, 6, null);
            return iArr;
        }
        this.f11863f.d(i10 + i11);
        int iH = this.f11863f.h(i10);
        if (iH == -2 || iH == -1) {
            iMin = 0;
        } else {
            if (iH < 0) {
                androidx.compose.foundation.internal.g.g("Expected positive lane number, got " + iH + " instead.");
            }
            iMin = Math.min(iH, i11);
        }
        int i12 = iMin;
        int i13 = i12 - 1;
        int iF = i10;
        while (true) {
            if (-1 >= i13) {
                break;
            }
            iF = this.f11863f.f(iF, i13);
            iArr[i13] = iF;
            if (iF == -1) {
                ArraysKt.T1(iArr, -1, 0, i13, 2, null);
                break;
            }
            i13--;
        }
        iArr[i12] = i10;
        while (true) {
            i12++;
            if (i12 >= i11) {
                return iArr;
            }
            i10 = this.f11863f.e(i10, i12);
            iArr[i12] = i10;
        }
    }

    private static Object U(a1 a1Var) {
        return a1Var.f11860c.e();
    }

    private final void d0(float f10, k0 k0Var) {
        int i10;
        if (!this.f11870m || k0Var.i().isEmpty()) {
            return;
        }
        boolean z10 = f10 < 0.0f;
        int index = z10 ? ((n0) CollectionsKt.u3(k0Var.i())).getIndex() : ((n0) CollectionsKt.G2(k0Var.i())).getIndex();
        if (index == this.f11875r) {
            return;
        }
        this.f11875r = index;
        b2 b2VarK = androidx.collection.t0.k();
        v0 v0VarU = k0Var.u();
        int length = v0VarU.b().length;
        int i11 = 0;
        while (i11 < length) {
            int iE = z10 ? this.f11863f.e(index, i11) : this.f11863f.f(index, i11);
            if (iE < 0 || iE >= k0Var.d() || b2VarK.d(iE)) {
                break;
            }
            b2VarK.U(iE);
            if (!this.f11876s.e(iE)) {
                boolean zB = k0Var.v().b(iE);
                int i12 = zB ? 0 : i11;
                int i13 = zB ? length : 1;
                if (i13 == 1) {
                    i10 = v0VarU.b()[i12];
                } else {
                    int i14 = v0VarU.a()[i12];
                    int i15 = (i12 + i13) - 1;
                    i10 = (v0VarU.a()[i15] + v0VarU.b()[i15]) - i14;
                }
                this.f11876s.j0(iE, t1.n(this.f11871n, iE, k0Var.a() == u3.Vertical ? androidx.compose.ui.unit.c.f37204b.e(i10) : androidx.compose.ui.unit.c.f37204b.d(i10), null, 4, null));
            }
            i11++;
            index = iE;
        }
        D(b2VarK);
    }

    static /* synthetic */ void e0(a1 a1Var, float f10, k0 k0Var, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            k0Var = a1Var.f11861d.getValue();
        }
        a1Var.d0(f10, k0Var);
    }

    private final float f0(float f10) {
        k0 k0Var;
        if ((f10 < 0.0f && !g()) || (f10 > 0.0f && !l())) {
            return 0.0f;
        }
        if (Math.abs(this.f11873p) > 0.5f) {
            androidx.compose.foundation.internal.g.i("entered drag with non-zero pending scroll");
        }
        float f11 = this.f11873p + f10;
        this.f11873p = f11;
        if (Math.abs(f11) > 0.5f) {
            float f12 = this.f11873p;
            int iL0 = MathKt.L0(f12);
            k0 k0VarJ = this.f11861d.getValue().j(iL0, !this.f11858a);
            if (k0VarJ != null && (k0Var = this.f11859b) != null) {
                k0 k0VarJ2 = k0Var.j(iL0, true);
                if (k0VarJ2 != null) {
                    this.f11859b = k0VarJ2;
                } else {
                    k0VarJ = null;
                }
            }
            if (k0VarJ != null) {
                z(k0VarJ, this.f11858a, true);
                androidx.compose.foundation.lazy.layout.a3.h(this.f11880w);
                d0(f12 - this.f11873p, k0VarJ);
            } else {
                a3 a3Var = this.f11866i;
                if (a3Var != null) {
                    a3Var.j();
                }
                e0(this, f12 - this.f11873p, null, 2, null);
            }
        }
        if (Math.abs(this.f11873p) <= 0.5f) {
            return f10;
        }
        float f13 = f10 - this.f11873p;
        this.f11873p = 0.0f;
        return f13;
    }

    public static /* synthetic */ void h0(a1 a1Var, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        a1Var.g0(i10, i11);
    }

    public static /* synthetic */ Object k0(a1 a1Var, int i10, int i11, Continuation continuation, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        return a1Var.j0(i10, i11, continuation);
    }

    private static final float l0(a1 a1Var, float f10) {
        return -a1Var.f0(-f10);
    }

    private void m0(boolean z10) {
        this.f11865h.setValue(Boolean.valueOf(z10));
    }

    private void n0(boolean z10) {
        this.f11864g.setValue(Boolean.valueOf(z10));
    }

    public static float q(a1 a1Var, float f10) {
        return -a1Var.f0(-f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List r(androidx.compose.runtime.saveable.h0 h0Var, a1 a1Var) {
        return CollectionsKt.Q(a1Var.f11860c.d(), a1Var.f11860c.g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a1 s(List list) {
        return new a1((int[]) list.get(0), (int[]) list.get(1), null);
    }

    public static /* synthetic */ Object y(a1 a1Var, int i10, int i11, Continuation continuation, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        return a1Var.x(i10, i11, continuation);
    }

    @qd.m
    public final k0 F() {
        return this.f11859b;
    }

    @qd.l
    public final androidx.compose.foundation.lazy.layout.e G() {
        return this.f11868k;
    }

    @qd.l
    public final androidx.compose.foundation.lazy.layout.u H() {
        return this.f11869l;
    }

    public final int I() {
        return this.f11860c.c();
    }

    public final int J() {
        return this.f11860c.f();
    }

    public final boolean K() {
        return this.f11858a;
    }

    @qd.l
    public final androidx.compose.foundation.interaction.h L() {
        return this.f11877t;
    }

    @qd.l
    public final androidx.compose.foundation.lazy.layout.k0<n0> M() {
        return this.f11879v;
    }

    public final int N() {
        return this.f11861d.getValue().u().b().length;
    }

    @qd.l
    public final b0 O() {
        return this.f11863f;
    }

    @qd.l
    public final c0 P() {
        return this.f11861d.getValue();
    }

    public final int Q() {
        return this.f11874q;
    }

    @qd.l
    public final e5<Unit> R() {
        return this.f11881x;
    }

    @qd.l
    public final androidx.compose.foundation.interaction.j S() {
        return this.f11877t;
    }

    @qd.l
    public final IntRange T() {
        return this.f11860c.e().getValue();
    }

    @qd.l
    public final s1 V() {
        return this.f11878u;
    }

    @qd.l
    public final e5<Unit> W() {
        return this.f11880w;
    }

    @qd.l
    public final t1 X() {
        return this.f11871n;
    }

    public final boolean Y() {
        return this.f11870m;
    }

    @qd.m
    public final a3 Z() {
        return this.f11866i;
    }

    @Override // androidx.compose.foundation.gestures.b5
    public boolean a() {
        return this.f11872o.a();
    }

    @qd.l
    public final b3 a0() {
        return this.f11867j;
    }

    @Override // androidx.compose.foundation.gestures.b5
    public float b(float f10) {
        return this.f11872o.b(f10);
    }

    public final float b0() {
        return this.f11882y.c();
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
        f fVar;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i10 = fVar.f11898e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f11898e = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(continuation);
            }
        }
        Object obj = fVar.f11896c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = fVar.f11898e;
        if (i11 == 0) {
            ResultKt.n(obj);
            if (this.f11861d.getValue() == m0.e()) {
                androidx.compose.foundation.lazy.layout.e eVar = this.f11868k;
                fVar.f11894a = z4Var;
                fVar.f11895b = function2;
                fVar.f11898e = 1;
                if (eVar.l(fVar) != coroutineSingletons) {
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
            function2 = (Function2) fVar.f11895b;
            z4Var = (z4) fVar.f11894a;
            ResultKt.n(obj);
        }
        b5 b5Var = this.f11872o;
        fVar.f11894a = null;
        fVar.f11895b = null;
        fVar.f11898e = 2;
    }

    @qd.l
    public final q0 c0() {
        return this.f11860c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.foundation.gestures.b5
    public boolean g() {
        return ((Boolean) this.f11864g.getValue()).booleanValue();
    }

    public final void g0(@androidx.annotation.g0(from = 0) int i10, int i11) {
        if (this.f11872o.a()) {
            kotlinx.coroutines.k.f(this.f11861d.getValue().n(), null, null, new e(null), 3, null);
        }
        q0(i10, i11, false);
    }

    @Override // androidx.compose.foundation.gestures.b5
    public boolean h() {
        return this.f11872o.h();
    }

    public final float i0(boolean z10) {
        return (z10 || !this.f11858a) ? this.f11873p : this.f11882y.c();
    }

    @qd.m
    public final Object j0(int i10, int i11, @qd.l Continuation<? super Unit> continuation) {
        Object objI = b5.i(this, null, new h(i10, i11, null), continuation, 1, null);
        return objI == CoroutineSingletons.COROUTINE_SUSPENDED ? objI : Unit.f107790a;
    }

    @Override // androidx.compose.foundation.gestures.b5
    public boolean k() {
        return this.f11872o.k();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.foundation.gestures.b5
    public boolean l() {
        return ((Boolean) this.f11865h.getValue()).booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.b5
    @qd.m
    public z5 n() {
        return this.f11862e;
    }

    public final void o0(int i10) {
        this.f11874q = i10;
    }

    public final void p0(boolean z10) {
        this.f11870m = z10;
    }

    public final void q0(int i10, int i11, boolean z10) {
        boolean z11 = (this.f11860c.c() == i10 && this.f11860c.f() == i11) ? false : true;
        if (z11) {
            this.f11879v.p();
        }
        k0 value = this.f11861d.getValue();
        p pVarC = m0.c(value, i10);
        if (pVarC == null || !z11) {
            this.f11860c.h(i10, i11);
        } else {
            int iC = ((int) (value.a() == u3.Vertical ? pVarC.c() & 4294967295L : pVarC.c() >> 32)) + i11;
            int length = value.q().length;
            int[] iArr = new int[length];
            for (int i12 = 0; i12 < length; i12++) {
                iArr[i12] = value.q()[i12] + iC;
            }
            this.f11860c.m(iArr);
        }
        if (!z10) {
            androidx.compose.foundation.lazy.layout.a3.h(this.f11881x);
            return;
        }
        a3 a3Var = this.f11866i;
        if (a3Var != null) {
            a3Var.j();
        }
    }

    @qd.l
    public final int[] r0(@qd.l androidx.compose.foundation.lazy.layout.t0 t0Var, @qd.l int[] iArr) {
        return this.f11860c.n(t0Var, iArr);
    }

    @qd.m
    public final Object x(int i10, int i11, @qd.l Continuation<? super Unit> continuation) {
        k0 value = this.f11861d.getValue();
        Object objI = b5.i(this, null, new c(i10, i11, value.u().b().length * 100, value, null), continuation, 1, null);
        return objI == CoroutineSingletons.COROUTINE_SUSPENDED ? objI : Unit.f107790a;
    }

    public final void z(@qd.l k0 k0Var, boolean z10, boolean z11) {
        if (z10 || !this.f11858a) {
            if (z10) {
                this.f11858a = true;
            }
            this.f11873p -= k0Var.m();
            this.f11861d.setValue(k0Var);
            if (z11) {
                this.f11860c.m(k0Var.q());
            } else {
                this.f11860c.l(k0Var);
                C(k0Var);
            }
            m0(k0Var.k());
            n0(k0Var.l());
            if (z10) {
                this.f11882y.g(k0Var.t(), k0Var.o(), k0Var.n());
            }
            this.f11874q++;
            return;
        }
        this.f11859b = k0Var;
        m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
        androidx.compose.runtime.snapshots.m mVarG = aVar.g();
        Function1<Object, Unit> function1L = mVarG != null ? mVarG.l() : null;
        androidx.compose.runtime.snapshots.m mVarM = aVar.m(mVarG);
        try {
            if (this.f11882y.d() && Arrays.equals(k0Var.p(), this.f11860c.d()) && Arrays.equals(k0Var.q(), this.f11860c.g())) {
                this.f11882y.f();
            }
            Unit unit = Unit.f107790a;
            aVar.z(mVarG, mVarM, function1L);
        } catch (Throwable th) {
            aVar.z(mVarG, mVarM, function1L);
            throw th;
        }
    }

    public /* synthetic */ a1(int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0 : i10, (i12 & 2) != 0 ? 0 : i11);
    }

    public a1(int i10, int i11) {
        this(new int[]{i10}, new int[]{i11}, null);
    }
}