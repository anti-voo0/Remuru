package androidx.compose.foundation.lazy;

import androidx.compose.foundation.gestures.b5;
import androidx.compose.foundation.gestures.d4;
import androidx.compose.foundation.gestures.d5;
import androidx.compose.foundation.gestures.u3;
import androidx.compose.foundation.lazy.e1;
import androidx.compose.foundation.lazy.layout.a2;
import androidx.compose.foundation.lazy.layout.t1;
import androidx.compose.foundation.lazy.layout.z2;
import androidx.compose.foundation.lazy.o1;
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
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import org.apache.http.HttpStatus;

/* JADX INFO: compiled from: LazyListState.kt */
/* JADX INFO: loaded from: classes.dex */
@a9
@Metadata(d1 = {"\u0000þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0002\u0097\u0001\b\u0007\u0018\u0000 Ì\u00012\u00020\u0001:\u0001<B'\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB%\b\u0017\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\u000bB\u001d\b\u0016\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J$\u0010\u001c\u001a\u00020\u00132\b\b\u0001\u0010\u001a\u001a\u00020\u00022\b\b\u0002\u0010\u001b\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001e\u001a\u00020\u00132\b\b\u0001\u0010\u001a\u001a\u00020\u00022\b\b\u0002\u0010\u001b\u001a\u00020\u0002¢\u0006\u0004\b\u001e\u0010\fJ'\u0010!\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u001fH\u0000¢\u0006\u0004\b!\u0010\"JA\u0010+\u001a\u00020\u00132\u0006\u0010$\u001a\u00020#2'\u0010*\u001a#\b\u0001\u0012\u0004\u0012\u00020&\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130'\u0012\u0006\u0012\u0004\u0018\u00010(0%¢\u0006\u0002\b)H\u0096@¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020\u000fH\u0000¢\u0006\u0004\b0\u0010.J$\u00101\u001a\u00020\u00132\b\b\u0001\u0010\u001a\u001a\u00020\u00022\b\b\u0002\u0010\u001b\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b1\u0010\u001dJ)\u00105\u001a\u00020\u00132\u0006\u00102\u001a\u00020\u00162\u0006\u00103\u001a\u00020\u001f2\b\b\u0002\u00104\u001a\u00020\u001fH\u0000¢\u0006\u0004\b5\u00106J\u001f\u0010:\u001a\u00020\u00022\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u00020\u0002H\u0000¢\u0006\u0004\b:\u0010;R\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R$\u0010D\u001a\u00020\u001f2\u0006\u0010@\u001a\u00020\u001f8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b-\u0010A\u001a\u0004\bB\u0010CR(\u0010H\u001a\u0004\u0018\u00010\u00162\b\u0010@\u001a\u0004\u0018\u00010\u00168\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b+\u0010E\u001a\u0004\bF\u0010GR\u0016\u0010J\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010AR\u0014\u0010N\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u001a\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00160O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u001a\u0010X\u001a\u00020S8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR$\u0010]\u001a\u00020\u000f2\u0006\u0010@\u001a\u00020\u000f8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R\"\u0010b\u001a\u00020\u001f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b^\u0010A\u001a\u0004\b_\u0010C\"\u0004\b`\u0010aR\u0014\u0010e\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010dR$\u0010i\u001a\u00020\u00022\u0006\u0010@\u001a\u00020\u00028\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bf\u0010g\u001a\u0004\bh\u0010\u000eR\"\u0010m\u001a\u00020\u001f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bj\u0010A\u001a\u0004\bk\u0010C\"\u0004\bl\u0010aR(\u0010r\u001a\u0004\u0018\u00010n2\b\u0010@\u001a\u0004\u0018\u00010n8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bo\u0010p\u001a\u0004\bA\u0010qR\u001a\u0010x\u001a\u00020s8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bt\u0010u\u001a\u0004\bv\u0010wR\u001a\u0010}\u001a\u00020y8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bz\u0010{\u001a\u0004\bZ\u0010|R%\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020\u007f0~8\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R \u0010\u008a\u0001\u001a\u00030\u0085\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001R(\u0010\u0092\u0001\u001a\u00030\u008b\u00018\u0000X\u0080\u0004¢\u0006\u0018\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u0012\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001R\u0018\u0010\u0096\u0001\u001a\u00030\u0093\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R\u0018\u0010\u009a\u0001\u001a\u00030\u0097\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R \u0010 \u0001\u001a\u00030\u009b\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u009c\u0001\u0010\u009d\u0001\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001R\u001f\u0010¥\u0001\u001a\u00030¡\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b¢\u0001\u0010Q\u001a\u0006\b£\u0001\u0010¤\u0001R/\u0010©\u0001\u001a\u00020\u001f2\u0007\u0010¦\u0001\u001a\u00020\u001f8V@RX\u0096\u008e\u0002¢\u0006\u0014\n\u0005\b§\u0001\u0010Q\u001a\u0004\bT\u0010C\"\u0005\b¨\u0001\u0010aR/\u0010¬\u0001\u001a\u00020\u001f2\u0007\u0010¦\u0001\u001a\u00020\u001f8V@RX\u0096\u008e\u0002¢\u0006\u0014\n\u0005\bª\u0001\u0010Q\u001a\u0004\bj\u0010C\"\u0005\b«\u0001\u0010aR\u001f\u0010¯\u0001\u001a\u00030¡\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b\u00ad\u0001\u0010Q\u001a\u0006\b®\u0001\u0010¤\u0001R\u0017\u0010²\u0001\u001a\u00030°\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b1\u0010±\u0001R\u0011\u0010\u0003\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\bg\u0010\u000eR\u0012\u0010\u0004\u001a\u00020\u00028G¢\u0006\u0007\u001a\u0005\b³\u0001\u0010\u000eR\u0013\u0010\u0012\u001a\u00020\u00118G¢\u0006\b\u001a\u0006\b´\u0001\u0010µ\u0001R\u0015\u0010¹\u0001\u001a\u00030¶\u00018F¢\u0006\b\u001a\u0006\b·\u0001\u0010¸\u0001R\u0018\u0010½\u0001\u001a\u00030º\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b»\u0001\u0010¼\u0001R!\u0010Ã\u0001\u001a\u00030¾\u00018@X\u0080\u0084\u0002¢\u0006\u0010\u001a\u0006\b¿\u0001\u0010À\u0001*\u0006\bÁ\u0001\u0010Â\u0001R\u0015\u0010Ä\u0001\u001a\u00020\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u0010CR\u0015\u0010Å\u0001\u001a\u00020\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bf\u0010CR\u0015\u0010Æ\u0001\u001a\u00020\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bY\u0010CR\u0019\u0010É\u0001\u001a\u0005\u0018\u00010Ç\u00018VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bt\u0010È\u0001R\u0016\u0010Ë\u0001\u001a\u00020\u000f8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bÊ\u0001\u0010\\¨\u0006Í\u0001"}, d2 = {"Landroidx/compose/foundation/lazy/o1;", "Landroidx/compose/foundation/gestures/b5;", "", "firstVisibleItemIndex", "firstVisibleItemScrollOffset", "Landroidx/compose/foundation/lazy/w0;", "prefetchStrategy", "<init>", "(IILandroidx/compose/foundation/lazy/w0;)V", "Landroidx/compose/foundation/lazy/layout/b0;", "cacheWindow", "(Landroidx/compose/foundation/lazy/layout/b0;II)V", "(II)V", "D", "()I", "", "delta", "Landroidx/compose/foundation/lazy/i0;", "layoutInfo", "", "e0", "(FLandroidx/compose/foundation/lazy/i0;)V", "Landroidx/compose/foundation/lazy/p0;", "measureResult", "r0", "(Landroidx/compose/foundation/lazy/p0;)V", "index", "scrollOffset", "j0", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "h0", "", "forceRemeasure", "q0", "(IIZ)V", "Landroidx/compose/foundation/z4;", "scrollPriority", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/d4;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "c", "(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "(F)F", "distance", "f0", "z", "result", "isLookingAhead", "visibleItemsStayedTheSame", "B", "(Landroidx/compose/foundation/lazy/p0;ZZ)V", "Landroidx/compose/foundation/lazy/y;", "itemProvider", "firstItemIndex", "s0", "(Landroidx/compose/foundation/lazy/y;I)I", "a", "Landroidx/compose/foundation/lazy/w0;", "X", "()Landroidx/compose/foundation/lazy/w0;", "value", "Z", "K", "()Z", "hasLookaheadOccurred", "Landroidx/compose/foundation/lazy/p0;", "E", "()Landroidx/compose/foundation/lazy/p0;", "approachLayoutInfo", "d", "executeRequestsInHighPriorityMode", "Landroidx/compose/foundation/lazy/c1;", "e", "Landroidx/compose/foundation/lazy/c1;", "scrollPosition", "Landroidx/compose/runtime/e5;", "f", "Landroidx/compose/runtime/e5;", "layoutInfoState", "Landroidx/compose/foundation/interaction/j;", "g", "Landroidx/compose/foundation/interaction/j;", "M", "()Landroidx/compose/foundation/interaction/j;", "internalInteractionSource", "h", "F", "c0", "()F", "scrollToBeConsumed", "i", "d0", "p0", "(Z)V", "skipItemPlacementAnimation", "j", "Landroidx/compose/foundation/gestures/b5;", "scrollableState", "k", "I", "S", "numMeasurePasses", "l", "Y", "o0", "prefetchingEnabled", "Landroidx/compose/ui/layout/a3;", "m", "Landroidx/compose/ui/layout/a3;", "()Landroidx/compose/ui/layout/a3;", "remeasurement", "Landroidx/compose/ui/layout/b3;", "n", "Landroidx/compose/ui/layout/b3;", "a0", "()Landroidx/compose/ui/layout/b3;", "remeasurementModifier", "Landroidx/compose/foundation/lazy/layout/e;", "o", "Landroidx/compose/foundation/lazy/layout/e;", "()Landroidx/compose/foundation/lazy/layout/e;", "awaitLayoutModifier", "Landroidx/compose/foundation/lazy/layout/k0;", "Landroidx/compose/foundation/lazy/q0;", "p", "Landroidx/compose/foundation/lazy/layout/k0;", "N", "()Landroidx/compose/foundation/lazy/layout/k0;", "itemAnimator", "Landroidx/compose/foundation/lazy/layout/u;", "q", "Landroidx/compose/foundation/lazy/layout/u;", "G", "()Landroidx/compose/foundation/lazy/layout/u;", "beyondBoundsInfo", "Landroidx/compose/foundation/lazy/layout/t1;", "r", "Landroidx/compose/foundation/lazy/layout/t1;", "V", "()Landroidx/compose/foundation/lazy/layout/t1;", "W", "()V", "prefetchState", "Landroidx/compose/foundation/lazy/v0;", "s", "Landroidx/compose/foundation/lazy/v0;", "prefetchScope", "androidx/compose/foundation/lazy/o1$b", "t", "Landroidx/compose/foundation/lazy/o1$b;", "_scrollIndicatorState", "Landroidx/compose/foundation/lazy/layout/s1;", "u", "Landroidx/compose/foundation/lazy/layout/s1;", "T", "()Landroidx/compose/foundation/lazy/layout/s1;", "pinnedItems", "Landroidx/compose/foundation/lazy/layout/a3;", "v", "P", "()Landroidx/compose/runtime/e5;", "measurementScopeInvalidator", "<set-?>", "w", "n0", "canScrollForward", "x", "m0", "canScrollBackward", "y", "U", "placementScopeInvalidator", "Landroidx/compose/foundation/lazy/layout/v1;", "Landroidx/compose/foundation/lazy/layout/v1;", "_lazyLayoutScrollDeltaBetweenPasses", "J", "O", "()Landroidx/compose/foundation/lazy/i0;", "Landroidx/compose/foundation/interaction/h;", "L", "()Landroidx/compose/foundation/interaction/h;", "interactionSource", "Landroidx/compose/ui/unit/e;", "H", "()Landroidx/compose/ui/unit/e;", "density", "Lkotlin/ranges/IntRange;", "Q", "()Lkotlin/ranges/IntRange;", "getNearestRange$foundation$delegate", "(Landroidx/compose/foundation/lazy/o1;)Ljava/lang/Object;", "nearestRange", "isScrollInProgress", "lastScrolledForward", "lastScrolledBackward", "Landroidx/compose/foundation/z5;", "()Landroidx/compose/foundation/z5;", "scrollIndicatorState", "b0", "scrollDeltaBetweenPasses", "A", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyListState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListState.kt\nandroidx/compose/foundation/lazy/LazyListState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n*L\n1#1,749:1\n85#2:750\n85#2:751\n117#2,2:752\n85#2:754\n117#2,2:755\n51#3,4:757\n27#4:761\n1#5:762\n614#6,7:763\n614#6,7:770\n*S KotlinDebug\n*F\n+ 1 LazyListState.kt\nandroidx/compose/foundation/lazy/LazyListState\n*L\n380#1:750\n474#1:751\n474#1:752,2\n477#1:754\n477#1:755,2\n500#1:757,4\n511#1:761\n607#1:763,7\n322#1:770,7\n*E\n"})
public final class o1 implements b5 {
    public static final int B = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final w0 f11740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f11741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private p0 f11742c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f11743d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final c1 f11744e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final e5<p0> f11745f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.interaction.j f11746g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f11747h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f11748i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final b5 f11749j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f11750k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f11751l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.m
    private a3 f11752m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private final b3 f11753n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.lazy.layout.e f11754o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.lazy.layout.k0<q0> f11755p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.lazy.layout.u f11756q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.lazy.layout.t1 f11757r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private final v0 f11758s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private final b f11759t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.lazy.layout.s1 f11760u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private final e5<Unit> f11761v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.l
    private final e5 f11762w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.l
    private final e5 f11763x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    private final e5<Unit> f11764y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.lazy.layout.v1 f11765z;

    @qd.l
    public static final a A = new a();

    @qd.l
    private static final androidx.compose.runtime.saveable.d0<o1, ?> C = androidx.compose.runtime.saveable.b.b(new g1(), new h1());

    /* JADX INFO: compiled from: LazyListState.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\f\u0012\u0004\u0012\u00020\u0007\u0012\u0002\b\u00030\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\b\u0010\tJ!\u0010\f\u001a\f\u0012\u0004\u0012\u00020\u0007\u0012\u0002\b\u00030\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\f\u0010\rR!\u0010\u000e\u001a\f\u0012\u0004\u0012\u00020\u0007\u0012\u0002\b\u00030\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/compose/foundation/lazy/o1$a;", "", "<init>", "()V", "Landroidx/compose/foundation/lazy/w0;", "prefetchStrategy", "Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/foundation/lazy/o1;", "f", "(Landroidx/compose/foundation/lazy/w0;)Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/foundation/lazy/layout/b0;", "cacheWindow", "g", "(Landroidx/compose/foundation/lazy/layout/b0;)Landroidx/compose/runtime/saveable/d0;", "Saver", "Landroidx/compose/runtime/saveable/d0;", "e", "()Landroidx/compose/runtime/saveable/d0;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List h(androidx.compose.runtime.saveable.h0 h0Var, o1 o1Var) {
            return CollectionsKt.Q(Integer.valueOf(o1Var.I()), Integer.valueOf(o1Var.J()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final o1 i(w0 w0Var, List list) {
            return new o1(((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue(), w0Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List j(androidx.compose.runtime.saveable.h0 h0Var, o1 o1Var) {
            return CollectionsKt.Q(Integer.valueOf(o1Var.I()), Integer.valueOf(o1Var.J()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final o1 k(androidx.compose.foundation.lazy.layout.b0 b0Var, List list) {
            return new o1(b0Var, ((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue());
        }

        @qd.l
        public final androidx.compose.runtime.saveable.d0<o1, ?> e() {
            return o1.C;
        }

        @qd.l
        public final androidx.compose.runtime.saveable.d0<o1, ?> f(@qd.l final w0 w0Var) {
            return androidx.compose.runtime.saveable.b.b(new k1(), new Function1() { // from class: androidx.compose.foundation.lazy.l1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return o1.a.i(w0Var, (List) obj);
                }
            });
        }

        @qd.l
        public final androidx.compose.runtime.saveable.d0<o1, ?> g(@qd.l final androidx.compose.foundation.lazy.layout.b0 b0Var) {
            return androidx.compose.runtime.saveable.b.b(new m1(), new Function1() { // from class: androidx.compose.foundation.lazy.n1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return o1.a.k(b0Var, (List) obj);
                }
            });
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: LazyListState.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0004¨\u0006\n"}, d2 = {"androidx/compose/foundation/lazy/o1$b", "Landroidx/compose/foundation/z5;", "", "b", "()I", "scrollOffset", "d", "contentSize", "c", "viewportSize", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements z5 {
        b() {
        }

        @Override // androidx.compose.foundation.z5
        public int b() {
            return o1.this.D();
        }

        @Override // androidx.compose.foundation.z5
        public int c() {
            return j0.b(o1.this.O());
        }

        @Override // androidx.compose.foundation.z5
        public int d() {
            return j0.a(o1.this.O());
        }
    }

    /* JADX INFO: compiled from: LazyListState.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.lazy.LazyListState", f = "LazyListState.kt", i = {}, l = {585}, m = "animateScrollToItem", n = {}, s = {}, v = 1)
    static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f11767a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f11769c;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f11767a = obj;
            this.f11769c |= Integer.MIN_VALUE;
            return o1.this.z(0, 0, this);
        }
    }

    /* JADX INFO: compiled from: LazyListState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/d4;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/d4;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.lazy.LazyListState$animateScrollToItem$2", f = "LazyListState.kt", i = {}, l = {587}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<d4, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11770a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f11771b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f11773d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f11774e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(int i10, int i11, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f11773d = i10;
            this.f11774e = i11;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = o1.this.new d(this.f11773d, this.f11774e, continuation);
            dVar.f11771b = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f11770a;
            if (i10 == 0) {
                ResultKt.n(obj);
                d4 d4Var = (d4) this.f11771b;
                o1 o1Var = o1.this;
                e1.a aVar = new e1.a(d4Var, o1Var);
                int i11 = this.f11773d;
                int i12 = this.f11774e;
                androidx.compose.ui.unit.e eVarH = o1Var.H();
                this.f11770a = 1;
                if (a2.c(aVar, i11, i12, 100, eVarH, this) == coroutineSingletons) {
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
            return ((d) create(d4Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: LazyListState.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J2\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0019\u0010\b\u001a\u0015\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004¢\u0006\u0002\b\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"androidx/compose/foundation/lazy/o1$e", "Landroidx/compose/foundation/lazy/v0;", "", "index", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/t0;", "", "Lkotlin/ExtensionFunctionType;", "onPrefetchFinished", "Landroidx/compose/foundation/lazy/layout/t1$b;", "a", "(ILkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/lazy/layout/t1$b;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyListState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListState.kt\nandroidx/compose/foundation/lazy/LazyListState$prefetchScope$1\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,749:1\n614#2,7:750\n59#3:757\n54#3:759\n90#4:758\n85#4:760\n*S KotlinDebug\n*F\n+ 1 LazyListState.kt\nandroidx/compose/foundation/lazy/LazyListState$prefetchScope$1\n*L\n335#1:750,7\n346#1:757\n348#1:759\n346#1:758\n348#1:760\n*E\n"})
    public static final class e implements v0 {
        e() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(Function1 function1, int i10, p0 p0Var, t1.c cVar) {
            if (function1 != null) {
                int iA = cVar.a();
                int iB = 0;
                for (int i11 = 0; i11 < iA; i11++) {
                    iB += (int) (p0Var.a() == u3.Vertical ? cVar.b(i11) & 4294967295L : cVar.b(i11) >> 32);
                }
                function1.invoke(new u0(i10, iB));
            }
            return Unit.f107790a;
        }

        @Override // androidx.compose.foundation.lazy.v0
        public t1.b a(final int i10, final Function1<? super t0, Unit> function1) {
            m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
            o1 o1Var = o1.this;
            androidx.compose.runtime.snapshots.m mVarG = aVar.g();
            Function1<Object, Unit> function1L = mVarG != null ? mVarG.l() : null;
            androidx.compose.runtime.snapshots.m mVarM = aVar.m(mVarG);
            try {
                final p0 p0Var = (p0) o1Var.f11745f.getValue();
                aVar.z(mVarG, mVarM, function1L);
                return o1.this.V().o(i10, p0Var.t(), o1.this.f11743d, new Function1() { // from class: androidx.compose.foundation.lazy.p1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return o1.e.d(function1, i10, p0Var, (t1.c) obj);
                    }
                });
            } catch (Throwable th) {
                aVar.z(mVarG, mVarM, function1L);
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: LazyListState.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"androidx/compose/foundation/lazy/o1$f", "Landroidx/compose/ui/layout/b3;", "Landroidx/compose/ui/layout/a3;", "remeasurement", "", "t8", "(Landroidx/compose/ui/layout/a3;)V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class f implements b3 {
        f() {
        }

        @Override // androidx.compose.ui.layout.b3
        public void t8(a3 a3Var) {
            o1.this.f11752m = a3Var;
        }
    }

    /* JADX INFO: compiled from: LazyListState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.lazy.LazyListState$requestScrollToItem$1", f = "LazyListState.kt", i = {}, l = {HttpStatus.SC_UNSUPPORTED_MEDIA_TYPE}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class g extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11777a;

        /* JADX INFO: compiled from: LazyListState.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/d4;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/d4;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.lazy.LazyListState$requestScrollToItem$1$1", f = "LazyListState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<d4, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f11779a;

            a(Continuation<? super a> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.f11779a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(d4 d4Var, Continuation<? super Unit> continuation) {
                return ((a) create(d4Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return o1.this.new g(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f11777a;
            if (i10 == 0) {
                ResultKt.n(obj);
                o1 o1Var = o1.this;
                a aVar = new a(2, null);
                this.f11777a = 1;
                if (b5.i(o1Var, null, aVar, this, 1, null) == coroutineSingletons) {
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

    /* JADX INFO: compiled from: LazyListState.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.lazy.LazyListState", f = "LazyListState.kt", i = {0, 0}, l = {464, 466}, m = "scroll", n = {"scrollPriority", "block"}, s = {"L$0", "L$1"}, v = 1)
    static final class h extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f11780a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f11781b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f11782c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f11784e;

        h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f11782c = obj;
            this.f11784e |= Integer.MIN_VALUE;
            return o1.this.c(null, null, this);
        }
    }

    /* JADX INFO: compiled from: LazyListState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/d4;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/d4;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.lazy.LazyListState$scrollToItem$2", f = "LazyListState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class i extends SuspendLambda implements Function2<d4, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11785a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f11787c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f11788d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(int i10, int i11, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f11787c = i10;
            this.f11788d = i11;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return o1.this.new i(this.f11787c, this.f11788d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f11785a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            o1.this.q0(this.f11787c, this.f11788d, true);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(d4 d4Var, Continuation<? super Unit> continuation) {
            return ((i) create(d4Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    @w2
    public o1() {
        this(0, 0, (w0) null, 7, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ Object A(o1 o1Var, int i10, int i11, Continuation continuation, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        return o1Var.z(i10, i11, continuation);
    }

    public static /* synthetic */ void C(o1 o1Var, p0 p0Var, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        o1Var.B(p0Var, z10, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int D() {
        return this.f11744e.c() + (this.f11744e.a() * j0.c(O()));
    }

    private static Object R(o1 o1Var) {
        return o1Var.f11744e.b();
    }

    public static /* synthetic */ void W() {
    }

    private final void e0(float f10, i0 i0Var) {
        if (this.f11751l) {
            this.f11740a.e(this.f11758s, f10, i0Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g0(o1 o1Var, int i10, z2 z2Var) {
        w0 w0Var = o1Var.f11740a;
        m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
        androidx.compose.runtime.snapshots.m mVarG = aVar.g();
        aVar.z(mVarG, aVar.m(mVarG), mVarG != null ? mVarG.l() : null);
        w0Var.a(z2Var, i10);
        return Unit.f107790a;
    }

    public static /* synthetic */ void i0(o1 o1Var, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        o1Var.h0(i10, i11);
    }

    public static /* synthetic */ Object k0(o1 o1Var, int i10, int i11, Continuation continuation, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        return o1Var.j0(i10, i11, continuation);
    }

    private static final float l0(o1 o1Var, float f10) {
        return -o1Var.f0(-f10);
    }

    private void m0(boolean z10) {
        this.f11763x.setValue(Boolean.valueOf(z10));
    }

    private void n0(boolean z10) {
        this.f11762w.setValue(Boolean.valueOf(z10));
    }

    public static float q(o1 o1Var, float f10) {
        return -o1Var.f0(-f10);
    }

    private final void r0(p0 p0Var) {
        q0 q0Var = (q0) CollectionsKt.L2(p0Var.i());
        q0 q0Var2 = (q0) CollectionsKt.A3(p0Var.i());
        androidx.compose.ui.util.b.b("firstVisibleItem:index", q0Var != null ? q0Var.getIndex() : -1L);
        androidx.compose.ui.util.b.b("lastVisibleItem:index", q0Var2 != null ? q0Var2.getIndex() : -1L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List s(androidx.compose.runtime.saveable.h0 h0Var, o1 o1Var) {
        return CollectionsKt.Q(Integer.valueOf(o1Var.f11744e.a()), Integer.valueOf(o1Var.f11744e.c()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o1 t(List list) {
        return new o1(((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue());
    }

    public final void B(@qd.l p0 p0Var, boolean z10, boolean z11) {
        q0 q0VarA;
        this.f11757r.q(p0Var.i().size());
        if (z10 || !this.f11741b) {
            if (z10) {
                this.f11741b = true;
            }
            m0(p0Var.r());
            n0(p0Var.s());
            this.f11747h -= p0Var.u();
            this.f11745f.setValue(p0Var);
            if (z11) {
                this.f11744e.i(p0Var.B());
            } else {
                r0(p0Var);
                this.f11744e.h(p0Var);
                if (this.f11751l) {
                    this.f11740a.g(this.f11758s, p0Var);
                }
            }
            if (z10) {
                this.f11765z.g(p0Var.D(), p0Var.z(), p0Var.v());
            }
            this.f11750k++;
            return;
        }
        this.f11742c = p0Var;
        m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
        androidx.compose.runtime.snapshots.m mVarG = aVar.g();
        Function1<Object, Unit> function1L = mVarG != null ? mVarG.l() : null;
        androidx.compose.runtime.snapshots.m mVarM = aVar.m(mVarG);
        try {
            if (this.f11765z.d() && (q0VarA = p0Var.A()) != null && q0VarA.getIndex() == this.f11744e.a() && p0Var.B() == this.f11744e.c()) {
                this.f11765z.f();
            }
            Unit unit = Unit.f107790a;
            aVar.z(mVarG, mVarM, function1L);
        } catch (Throwable th) {
            aVar.z(mVarG, mVarM, function1L);
            throw th;
        }
    }

    @qd.m
    public final p0 E() {
        return this.f11742c;
    }

    @qd.l
    public final androidx.compose.foundation.lazy.layout.e F() {
        return this.f11754o;
    }

    @qd.l
    public final androidx.compose.foundation.lazy.layout.u G() {
        return this.f11756q;
    }

    @qd.l
    public final androidx.compose.ui.unit.e H() {
        return this.f11745f.getValue().z();
    }

    @d0.b
    public final int I() {
        return this.f11744e.a();
    }

    @d0.b
    public final int J() {
        return this.f11744e.c();
    }

    public final boolean K() {
        return this.f11741b;
    }

    @qd.l
    public final androidx.compose.foundation.interaction.h L() {
        return this.f11746g;
    }

    @qd.l
    public final androidx.compose.foundation.interaction.j M() {
        return this.f11746g;
    }

    @qd.l
    public final androidx.compose.foundation.lazy.layout.k0<q0> N() {
        return this.f11755p;
    }

    @d0.b
    @qd.l
    public final i0 O() {
        return this.f11745f.getValue();
    }

    @qd.l
    public final e5<Unit> P() {
        return this.f11761v;
    }

    @qd.l
    public final IntRange Q() {
        return this.f11744e.b().getValue();
    }

    public final int S() {
        return this.f11750k;
    }

    @qd.l
    public final androidx.compose.foundation.lazy.layout.s1 T() {
        return this.f11760u;
    }

    @qd.l
    public final e5<Unit> U() {
        return this.f11764y;
    }

    @qd.l
    public final androidx.compose.foundation.lazy.layout.t1 V() {
        return this.f11757r;
    }

    @qd.l
    public final w0 X() {
        return this.f11740a;
    }

    public final boolean Y() {
        return this.f11751l;
    }

    @qd.m
    public final a3 Z() {
        return this.f11752m;
    }

    @Override // androidx.compose.foundation.gestures.b5
    public boolean a() {
        return this.f11749j.a();
    }

    @qd.l
    public final b3 a0() {
        return this.f11753n;
    }

    @Override // androidx.compose.foundation.gestures.b5
    public float b(float f10) {
        return this.f11749j.b(f10);
    }

    public final float b0() {
        return this.f11765z.c();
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
        h hVar;
        if (continuation instanceof h) {
            hVar = (h) continuation;
            int i10 = hVar.f11784e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hVar.f11784e = i10 - Integer.MIN_VALUE;
            } else {
                hVar = new h(continuation);
            }
        }
        Object obj = hVar.f11782c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = hVar.f11784e;
        if (i11 == 0) {
            ResultKt.n(obj);
            if (this.f11745f.getValue() == t1.f12187a) {
                androidx.compose.foundation.lazy.layout.e eVar = this.f11754o;
                hVar.f11780a = z4Var;
                hVar.f11781b = function2;
                hVar.f11784e = 1;
                if (eVar.l(hVar) != coroutineSingletons) {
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
            function2 = (Function2) hVar.f11781b;
            z4Var = (z4) hVar.f11780a;
            ResultKt.n(obj);
        }
        b5 b5Var = this.f11749j;
        hVar.f11780a = null;
        hVar.f11781b = null;
        hVar.f11784e = 2;
    }

    public final float c0() {
        return this.f11747h;
    }

    public final boolean d0() {
        return this.f11748i;
    }

    public final float f0(float f10) {
        p0 p0Var;
        if ((f10 < 0.0f && !g()) || (f10 > 0.0f && !l())) {
            return 0.0f;
        }
        if (Math.abs(this.f11747h) > 0.5f) {
            androidx.compose.foundation.internal.g.i("entered drag with non-zero pending scroll");
        }
        this.f11743d = true;
        float f11 = this.f11747h + f10;
        this.f11747h = f11;
        if (Math.abs(f11) > 0.5f) {
            float f12 = this.f11747h;
            int iRound = Math.round(f12);
            p0 p0VarQ = this.f11745f.getValue().q(iRound, !this.f11741b);
            if (p0VarQ != null && (p0Var = this.f11742c) != null) {
                p0 p0VarQ2 = p0Var.q(iRound, true);
                if (p0VarQ2 != null) {
                    this.f11742c = p0VarQ2;
                } else {
                    p0VarQ = null;
                }
            }
            if (p0VarQ != null) {
                B(p0VarQ, this.f11741b, true);
                androidx.compose.foundation.lazy.layout.a3.h(this.f11764y);
                e0(f12 - this.f11747h, p0VarQ);
            } else {
                a3 a3Var = this.f11752m;
                if (a3Var != null) {
                    a3Var.j();
                }
                e0(f12 - this.f11747h, O());
            }
        }
        if (Math.abs(this.f11747h) <= 0.5f) {
            return f10;
        }
        float f13 = f10 - this.f11747h;
        this.f11747h = 0.0f;
        return f13;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.foundation.gestures.b5
    public boolean g() {
        return ((Boolean) this.f11762w.getValue()).booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.b5
    public boolean h() {
        return this.f11749j.h();
    }

    public final void h0(@androidx.annotation.g0(from = 0) int i10, int i11) {
        if (this.f11749j.a()) {
            kotlinx.coroutines.k.f(this.f11745f.getValue().v(), null, null, new g(null), 3, null);
        }
        q0(i10, i11, false);
    }

    @qd.m
    public final Object j0(@androidx.annotation.g0(from = 0) int i10, int i11, @qd.l Continuation<? super Unit> continuation) {
        Object objI = b5.i(this, null, new i(i10, i11, null), continuation, 1, null);
        return objI == CoroutineSingletons.COROUTINE_SUSPENDED ? objI : Unit.f107790a;
    }

    @Override // androidx.compose.foundation.gestures.b5
    public boolean k() {
        return this.f11749j.k();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.foundation.gestures.b5
    public boolean l() {
        return ((Boolean) this.f11763x.getValue()).booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.b5
    @qd.m
    public z5 n() {
        return this.f11759t;
    }

    public final void o0(boolean z10) {
        this.f11751l = z10;
    }

    public final void p0(boolean z10) {
        this.f11748i = z10;
    }

    public final void q0(int i10, int i11, boolean z10) {
        if (this.f11744e.a() != i10 || this.f11744e.c() != i11) {
            this.f11755p.p();
            Object obj = this.f11740a;
            androidx.compose.foundation.lazy.layout.i iVar = obj instanceof androidx.compose.foundation.lazy.layout.i ? (androidx.compose.foundation.lazy.layout.i) obj : null;
            if (iVar != null) {
                iVar.E();
            }
        }
        this.f11744e.d(i10, i11);
        if (!z10) {
            androidx.compose.foundation.lazy.layout.a3.h(this.f11761v);
            return;
        }
        a3 a3Var = this.f11752m;
        if (a3Var != null) {
            a3Var.j();
        }
    }

    public final int s0(@qd.l y yVar, int i10) {
        return this.f11744e.j(yVar, i10);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object z(@androidx.annotation.g0(from = 0) int i10, int i11, @qd.l Continuation<? super Unit> continuation) throws Throwable {
        c cVar;
        o1 o1Var;
        Throwable th;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i12 = cVar.f11769c;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                cVar.f11769c = i12 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        }
        c cVar2 = cVar;
        Object obj = cVar2.f11767a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i13 = cVar2.f11769c;
        if (i13 != 0) {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                ResultKt.n(obj);
                o1Var = this;
                o1Var.f11748i = false;
                return Unit.f107790a;
            } catch (Throwable th2) {
                th = th2;
                o1Var = this;
                o1Var.f11748i = false;
                throw th;
            }
        }
        ResultKt.n(obj);
        try {
            this.f11748i = true;
            d dVar = new d(i10, i11, null);
            cVar2.f11769c = 1;
            o1Var = this;
            try {
                if (b5.i(o1Var, null, dVar, cVar2, 1, null) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                o1Var.f11748i = false;
                return Unit.f107790a;
            } catch (Throwable th3) {
                th = th3;
                th = th;
                o1Var.f11748i = false;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            o1Var = this;
        }
    }

    @w2
    public o1(final int i10, int i11, @qd.l w0 w0Var) {
        this.f11740a = w0Var;
        this.f11744e = new c1(i10, i11);
        this.f11745f = t8.k(t1.f12187a, t8.o());
        this.f11746g = androidx.compose.foundation.interaction.i.a();
        this.f11749j = d5.b(new Function1() { // from class: androidx.compose.foundation.lazy.i1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Float.valueOf(o1.q(this.f11294a, ((Float) obj).floatValue()));
            }
        });
        this.f11751l = true;
        this.f11753n = new f();
        this.f11754o = new androidx.compose.foundation.lazy.layout.e();
        this.f11755p = new androidx.compose.foundation.lazy.layout.k0<>();
        this.f11756q = new androidx.compose.foundation.lazy.layout.u();
        w0Var.getClass();
        this.f11757r = new androidx.compose.foundation.lazy.layout.t1(null, new Function1() { // from class: androidx.compose.foundation.lazy.j1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return o1.g0(this.f11298a, i10, (z2) obj);
            }
        });
        this.f11758s = new e();
        this.f11759t = new b();
        this.f11760u = new androidx.compose.foundation.lazy.layout.s1();
        this.f11761v = androidx.compose.foundation.lazy.layout.a3.d(null, 1, null);
        Boolean bool = Boolean.FALSE;
        this.f11762w = y8.g(bool, null, 2, null);
        this.f11763x = y8.g(bool, null, 2, null);
        this.f11764y = androidx.compose.foundation.lazy.layout.a3.d(null, 1, null);
        this.f11765z = new androidx.compose.foundation.lazy.layout.v1();
    }

    public /* synthetic */ o1(int i10, int i11, w0 w0Var, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0 : i10, (i12 & 2) != 0 ? 0 : i11, (i12 & 4) != 0 ? x0.b(0, 1, null) : w0Var);
    }

    public /* synthetic */ o1(androidx.compose.foundation.lazy.layout.b0 b0Var, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(b0Var, (i12 & 2) != 0 ? 0 : i10, (i12 & 4) != 0 ? 0 : i11);
    }

    @w2
    public o1(@qd.l androidx.compose.foundation.lazy.layout.b0 b0Var, int i10, int i11) {
        this(i10, i11, new q(b0Var));
    }

    public /* synthetic */ o1(int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0 : i10, (i12 & 2) != 0 ? 0 : i11);
    }

    public o1(int i10, int i11) {
        this(i10, i11, x0.b(0, 1, null));
    }
}