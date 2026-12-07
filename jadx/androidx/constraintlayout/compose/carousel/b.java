package androidx.constraintlayout.compose.carousel;

import androidx.compose.animation.core.n;
import androidx.compose.animation.core.r;
import androidx.compose.foundation.gestures.f2;
import androidx.compose.foundation.gestures.u2;
import androidx.compose.foundation.gestures.x2;
import androidx.compose.runtime.a6;
import androidx.compose.runtime.a9;
import androidx.compose.runtime.b5;
import androidx.compose.runtime.d2;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.saveable.d0;
import androidx.compose.runtime.saveable.g0;
import androidx.compose.runtime.saveable.h0;
import androidx.compose.runtime.t8;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.objectweb.asm.w;
import qd.m;

/* JADX INFO: compiled from: CarouselSwipeable.kt */
/* JADX INFO: loaded from: classes2.dex */
@a9
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0011\u0018\u0000 x*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001,BD\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012#\b\u0002\u0010\f\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0005H\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J&\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00052\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0018\u001a\u00020\u00102\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0016H\u0000¢\u0006\u0004\b\u0018\u0010\u0019J8\u0010\u001b\u001a\u00020\u00102\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u00162\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0016H\u0080@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00028\u0000H\u0086@¢\u0006\u0004\b\u001e\u0010\u001fJ(\u0010!\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00028\u00002\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0086@¢\u0006\u0004\b!\u0010\"J\u0018\u0010$\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b$\u0010\u0012J\u0015\u0010&\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0005¢\u0006\u0004\b&\u0010'R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R5\u0010\f\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R+\u00107\u001a\u00028\u00002\u0006\u00100\u001a\u00028\u00008F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R+\u0010=\u001a\u00020\u000b2\u0006\u00100\u001a\u00020\u000b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b8\u00102\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u0014\u0010A\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010C\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010@R\u0014\u0010E\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010@R\u001c\u0010H\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u00102RC\u0010L\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u00162\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u00168@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u00102\u001a\u0004\bI\u0010J\"\u0004\bK\u0010\u0019R&\u0010O\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u00160M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010NR\"\u0010U\u001a\u00020\u00058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bP\u0010K\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\"\u0010X\u001a\u00020\u00058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010K\u001a\u0004\bV\u0010R\"\u0004\bW\u0010TRO\u0010^\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050Y2\u0018\u00100\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050Y8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bI\u00102\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R+\u0010a\u001a\u00020\u00052\u0006\u00100\u001a\u00020\u00058@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b*\u0010@\u001a\u0004\b_\u0010R\"\u0004\b`\u0010TR/\u0010g\u001a\u0004\u0018\u00010b2\b\u00100\u001a\u0004\u0018\u00010b8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b.\u00102\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\u001a\u0010l\u001a\u00020h8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b3\u0010i\u001a\u0004\bj\u0010kR\u0011\u0010p\u001a\u00020m8F¢\u0006\u0006\u001a\u0004\bn\u0010oR\u0011\u0010r\u001a\u00020m8F¢\u0006\u0006\u001a\u0004\bq\u0010oR\u0011\u0010\u001d\u001a\u00028\u00008F¢\u0006\u0006\u001a\u0004\bs\u00104R\u0017\u0010w\u001a\b\u0012\u0004\u0012\u00028\u00000t8F¢\u0006\u0006\u001a\u0004\bu\u0010vR\u0011\u0010y\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bx\u0010R¨\u0006z"}, d2 = {"Landroidx/constraintlayout/compose/carousel/b;", "T", "", "initialValue", "Landroidx/compose/animation/core/n;", "", "animationSpec", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "newValue", "", "confirmStateChange", "<init>", "(Ljava/lang/Object;Landroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function1;)V", "target", "", "N", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "spec", "i", "(FLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "newAnchors", "l", "(Ljava/util/Map;)V", "oldAnchors", "E", "(Ljava/util/Map;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "targetValue", "O", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "anim", "j", "(Ljava/lang/Object;Landroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "velocity", "D", "delta", "C", "(F)F", "a", "Landroidx/compose/animation/core/n;", "n", "()Landroidx/compose/animation/core/n;", "b", "Lkotlin/jvm/functions/Function1;", "o", "()Lkotlin/jvm/functions/Function1;", "<set-?>", "c", "Landroidx/compose/runtime/e5;", "p", "()Ljava/lang/Object;", "H", "(Ljava/lang/Object;)V", "currentValue", "d", "B", "()Z", "G", "(Z)V", "isAnimationRunning", "Landroidx/compose/runtime/b5;", "e", "Landroidx/compose/runtime/b5;", "offsetState", "f", "overflowState", "g", "absoluteOffset", "Landroidx/compose/runtime/e5;", "h", "animationTarget", "m", "()Ljava/util/Map;", "F", "anchors", "Lkotlinx/coroutines/flow/i;", "Lkotlinx/coroutines/flow/i;", "latestNonEmptyAnchorsFlow", "k", "t", "()F", "J", "(F)V", "minBound", "s", "I", "maxBound", "Lkotlin/Function2;", "z", "()Lkotlin/jvm/functions/Function2;", "L", "(Lkotlin/jvm/functions/Function2;)V", "thresholds", "A", "M", "velocityThreshold", "Landroidx/constraintlayout/compose/carousel/e;", "x", "()Landroidx/constraintlayout/compose/carousel/e;", "K", "(Landroidx/constraintlayout/compose/carousel/e;)V", "resistance", "Landroidx/compose/foundation/gestures/x2;", "Landroidx/compose/foundation/gestures/x2;", "r", "()Landroidx/compose/foundation/gestures/x2;", "draggableState", "Landroidx/compose/runtime/d2;", "u", "()Landroidx/compose/runtime/d2;", "offset", "v", "overflow", "y", "Landroidx/constraintlayout/compose/carousel/f;", "w", "()Landroidx/constraintlayout/compose/carousel/f;", "progress", "q", "direction", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCarouselSwipeable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CarouselSwipeable.kt\nandroidx/constraintlayout/compose/carousel/CarouselSwipeableState\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 8 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n*L\n1#1,850:1\n21#2:851\n23#2:855\n50#3:852\n55#3:854\n107#4:853\n81#5:856\n107#5,2:857\n81#5:859\n107#5,2:860\n81#5:862\n107#5,2:863\n81#5:894\n107#5,2:895\n81#5:900\n107#5,2:901\n1#6:865\n2333#7,14:866\n2333#7,14:880\n79#8:897\n112#8,2:898\n*S KotlinDebug\n*F\n+ 1 CarouselSwipeable.kt\nandroidx/constraintlayout/compose/carousel/CarouselSwipeableState\n*L\n123#1:851\n123#1:855\n123#1:852\n123#1:854\n123#1:853\n89#1:856\n89#1:857,2\n93#1:859\n93#1:860,2\n120#1:862\n120#1:863,2\n183#1:894\n183#1:895,2\n187#1:900\n187#1:901,2\n162#1:866,14\n168#1:880,14\n185#1:897\n185#1:898,2\n*E\n"})
public class b<T> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    public static final C0303b f37731q = new C0303b();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f37732r = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final n<Float> f37733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function1<T, Boolean> f37734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final e5 f37735c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final e5 f37736d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final b5 f37737e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final b5 f37738f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final b5 f37739g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final e5<Float> f37740h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final e5 f37741i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.flow.i<Map<Float, T>> f37742j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f37743k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f37744l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final e5 f37745m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private final b5 f37746n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private final e5 f37747o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private final x2 f37748p;

    /* JADX INFO: compiled from: CarouselSwipeable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "it", "", "d", "(Ljava/lang/Object;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0})
    static final class a extends Lambda implements Function1<T, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f37749b = new a(1);

        a() {
            super(1);
        }

        public final Boolean d(T t10) {
            return Boolean.TRUE;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(Object obj) {
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.compose.carousel.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CarouselSwipeable.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JK\u0010\r\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\f\u0012\u0004\u0012\u00028\u00010\u000b\"\b\b\u0001\u0010\u0004*\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/constraintlayout/compose/carousel/b$b;", "", "<init>", "()V", "T", "Landroidx/compose/animation/core/n;", "", "animationSpec", "Lkotlin/Function1;", "", "confirmStateChange", "Landroidx/compose/runtime/saveable/d0;", "Landroidx/constraintlayout/compose/carousel/b;", "a", "(Landroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/saveable/d0;", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class C0303b {

        /* JADX INFO: renamed from: androidx.constraintlayout.compose.carousel.b$b$a */
        /* JADX INFO: compiled from: CarouselSwipeable.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00018\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u0004\b\u0001\u0010\u0001*\u00020\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "T", "Landroidx/compose/runtime/saveable/h0;", "Landroidx/constraintlayout/compose/carousel/b;", "it", "d", "(Landroidx/compose/runtime/saveable/h0;Landroidx/constraintlayout/compose/carousel/b;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
        static final class a extends Lambda implements Function2<h0, b<T>, T> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final a f37750b = new a(2);

            a() {
                super(2);
            }

            public final T d(h0 h0Var, b<T> bVar) {
                return bVar.p();
            }

            @Override // kotlin.jvm.functions.Function2
            public Object invoke(h0 h0Var, Object obj) {
                return ((b) obj).p();
            }
        }

        /* JADX INFO: renamed from: androidx.constraintlayout.compose.carousel.b$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CarouselSwipeable.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "T", "it", "Landroidx/constraintlayout/compose/carousel/b;", "d", "(Ljava/lang/Object;)Landroidx/constraintlayout/compose/carousel/b;"}, k = 3, mv = {1, 8, 0})
        static final class C0304b extends Lambda implements Function1<T, b<T>> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ n<Float> f37751b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function1<T, Boolean> f37752c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0304b(n<Float> nVar, Function1<? super T, Boolean> function1) {
                super(1);
                this.f37751b = nVar;
                this.f37752c = function1;
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public final b<T> invoke(T t10) {
                return new b<>(t10, this.f37751b, this.f37752c);
            }
        }

        private C0303b() {
        }

        @qd.l
        public final <T> d0<b<T>, T> a(@qd.l n<Float> nVar, @qd.l Function1<? super T, Boolean> function1) {
            return g0.e(a.f37750b, new C0304b(nVar, function1));
        }

        public C0303b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: CarouselSwipeable.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Landroidx/compose/foundation/gestures/f2;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/f2;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.constraintlayout.compose.carousel.CarouselSwipeableState$animateInternalToOffset$2", f = "CarouselSwipeable.kt", i = {}, l = {209}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<f2, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f37753a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f37754b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b<T> f37755c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f37756d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ n<Float> f37757e;

        /* JADX INFO: compiled from: CarouselSwipeable.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Landroidx/compose/animation/core/c;", "", "Landroidx/compose/animation/core/r;", "", "d", "(Landroidx/compose/animation/core/c;)V"}, k = 3, mv = {1, 8, 0})
        static final class a extends Lambda implements Function1<androidx.compose.animation.core.c<Float, r>, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ f2 f37758b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Ref.FloatRef f37759c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(f2 f2Var, Ref.FloatRef floatRef) {
                super(1);
                this.f37758b = f2Var;
                this.f37759c = floatRef;
            }

            public final void d(androidx.compose.animation.core.c<Float, r> cVar) {
                this.f37758b.a(((Number) cVar.v()).floatValue() - this.f37759c.f108333a);
                this.f37759c.f108333a = ((Number) cVar.v()).floatValue();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.core.c<Float, r> cVar) {
                d(cVar);
                return Unit.f107790a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(b<T> bVar, float f10, n<Float> nVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f37755c = bVar;
            this.f37756d = f10;
            this.f37757e = nVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f37755c, this.f37756d, this.f37757e, continuation);
            cVar.f37754b = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f37753a;
            try {
                if (i10 == 0) {
                    ResultKt.n(obj);
                    f2 f2Var = (f2) this.f37754b;
                    Ref.FloatRef floatRef = new Ref.FloatRef();
                    floatRef.f108333a = ((b) this.f37755c).f37739g.d();
                    ((b) this.f37755c).f37740h.setValue(new Float(this.f37756d));
                    this.f37755c.G(true);
                    androidx.compose.animation.core.c cVarB = androidx.compose.animation.core.d.b(floatRef.f108333a, 0.0f, 2, null);
                    Float f10 = new Float(this.f37756d);
                    n<Float> nVar = this.f37757e;
                    a aVar = new a(f2Var, floatRef);
                    this.f37753a = 1;
                    if (androidx.compose.animation.core.c.i(cVarB, f10, nVar, null, aVar, this, 4, null) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                }
                ((b) this.f37755c).f37740h.setValue(null);
                this.f37755c.G(false);
                return Unit.f107790a;
            } catch (Throwable th) {
                ((b) this.f37755c).f37740h.setValue(null);
                this.f37755c.G(false);
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(f2 f2Var, Continuation<? super Unit> continuation) {
            return ((c) create(f2Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: CarouselSwipeable.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "", "", "anchors", "", "a", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nCarouselSwipeable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CarouselSwipeable.kt\nandroidx/constraintlayout/compose/carousel/CarouselSwipeableState$animateTo$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,850:1\n1#2:851\n467#3,7:852\n*S KotlinDebug\n*F\n+ 1 CarouselSwipeable.kt\nandroidx/constraintlayout/compose/carousel/CarouselSwipeableState$animateTo$2\n*L\n322#1:852,7\n*E\n"})
    static final class d<T> implements kotlinx.coroutines.flow.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ T f37760a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b<T> f37761b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ n<Float> f37762c;

        /* JADX INFO: compiled from: CarouselSwipeable.kt */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        @DebugMetadata(c = "androidx.constraintlayout.compose.carousel.CarouselSwipeableState$animateTo$2", f = "CarouselSwipeable.kt", i = {0, 0}, l = {315}, m = "emit", n = {"this", "anchors"}, s = {"L$0", "L$1"})
        static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f37763a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f37764b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            /* synthetic */ Object f37765c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ d<T> f37766d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            int f37767e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(d<? super T> dVar, Continuation<? super a> continuation) {
                super(continuation);
                this.f37766d = dVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f37765c = obj;
                this.f37767e |= Integer.MIN_VALUE;
                return this.f37766d.emit(null, this);
            }
        }

        d(T t10, b<T> bVar, n<Float> nVar) {
            this.f37760a = t10;
            this.f37761b = bVar;
            this.f37762c = nVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x007a  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x00ab  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x00e1  */
        /* JADX WARN: Removed duplicated region for block: B:48:0x0112  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.j
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(Map<Float, ? extends T> map, Continuation<? super Unit> continuation) throws Throwable {
            a aVar;
            d<T> dVar;
            Object objJ2;
            Object objJ22;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i10 = aVar.f37767e;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f37767e = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, continuation);
                }
            }
            Object obj = aVar.f37765c;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = aVar.f37767e;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                map = (Map) aVar.f37764b;
                dVar = (d) aVar.f37763a;
                try {
                    ResultKt.n(obj);
                    float fD = ((b) dVar.f37761b).f37739g.d();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<Float, ? extends T> entry : map.entrySet()) {
                        if (Math.abs(entry.getKey().floatValue() - fD) < 0.5f) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    objJ22 = CollectionsKt.J2(linkedHashMap.values());
                    if (objJ22 == null) {
                        objJ22 = dVar.f37761b.p();
                    }
                    dVar.f37761b.H(objJ22);
                    return Unit.f107790a;
                } catch (Throwable th) {
                    th = th;
                    float fD2 = ((b) dVar.f37761b).f37739g.d();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    for (Map.Entry<Float, ? extends T> entry2 : map.entrySet()) {
                        if (Math.abs(entry2.getKey().floatValue() - fD2) < 0.5f) {
                            linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                        }
                    }
                    objJ2 = CollectionsKt.J2(linkedHashMap2.values());
                    if (objJ2 == null) {
                        objJ2 = dVar.f37761b.p();
                    }
                    dVar.f37761b.H(objJ2);
                    throw th;
                }
            }
            ResultKt.n(obj);
            try {
                Float fH = androidx.constraintlayout.compose.carousel.a.h(map, this.f37760a);
                if (fH == null) {
                    throw new IllegalArgumentException("The target value must have an associated anchor.");
                }
                b<T> bVar = this.f37761b;
                float fFloatValue = fH.floatValue();
                n<Float> nVar = this.f37762c;
                aVar.f37763a = this;
                aVar.f37764b = map;
                aVar.f37767e = 1;
                if (bVar.i(fFloatValue, nVar, aVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                dVar = this;
                float fD3 = ((b) dVar.f37761b).f37739g.d();
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                while (r7.hasNext()) {
                }
                objJ22 = CollectionsKt.J2(linkedHashMap3.values());
                if (objJ22 == null) {
                }
                dVar.f37761b.H(objJ22);
                return Unit.f107790a;
            } catch (Throwable th2) {
                th = th2;
                dVar = this;
                float fD22 = ((b) dVar.f37761b).f37739g.d();
                LinkedHashMap linkedHashMap22 = new LinkedHashMap();
                while (r7.hasNext()) {
                }
                objJ2 = CollectionsKt.J2(linkedHashMap22.values());
                if (objJ2 == null) {
                }
                dVar.f37761b.H(objJ2);
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: CarouselSwipeable.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "", "it", "", "d", "(F)V"}, k = 3, mv = {1, 8, 0})
    static final class e extends Lambda implements Function1<Float, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b<T> f37768b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(b<T> bVar) {
            super(1);
            this.f37768b = bVar;
        }

        public final void d(float f10) {
            float fD = ((b) this.f37768b).f37739g.d() + f10;
            float fH = RangesKt.H(fD, this.f37768b.t(), this.f37768b.s());
            float f11 = fD - fH;
            androidx.constraintlayout.compose.carousel.e eVarX = this.f37768b.x();
            ((b) this.f37768b).f37737e.A(fH + (eVarX != null ? eVarX.a(f11) : 0.0f));
            ((b) this.f37768b).f37738f.A(f11);
            ((b) this.f37768b).f37739g.A(fD);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Float f10) {
            d(f10.floatValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: CarouselSwipeable.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "", "", "d", "()Ljava/util/Map;"}, k = 3, mv = {1, 8, 0})
    static final class f extends Lambda implements Function0<Map<Float, ? extends T>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b<T> f37769b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(b<T> bVar) {
            super(0);
            this.f37769b = bVar;
        }

        public final Map<Float, T> d() {
            return this.f37769b.m();
        }

        @Override // kotlin.jvm.functions.Function0
        public Object invoke() {
            return this.f37769b.m();
        }
    }

    /* JADX INFO: compiled from: CarouselSwipeable.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "", "", "anchors", "", "a", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
    static final class g<T> implements kotlinx.coroutines.flow.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b<T> f37770a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f37771b;

        g(b<T> bVar, float f10) {
            this.f37770a = bVar;
            this.f37771b = f10;
        }

        @Override // kotlinx.coroutines.flow.j
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(Map<Float, ? extends T> map, Continuation<? super Unit> continuation) {
            Float fH = androidx.constraintlayout.compose.carousel.a.h(map, this.f37770a.p());
            Intrinsics.m(fH);
            float fFloatValue = fH.floatValue();
            T t10 = map.get(new Float(androidx.constraintlayout.compose.carousel.a.f(this.f37770a.u().d(), fFloatValue, map.keySet(), this.f37770a.z(), this.f37771b, this.f37770a.A())));
            if (t10 != null && this.f37770a.o().invoke(t10).booleanValue()) {
                Object objK = b.k(this.f37770a, t10, null, continuation, 2, null);
                return objK == CoroutineSingletons.COROUTINE_SUSPENDED ? objK : Unit.f107790a;
            }
            b<T> bVar = this.f37770a;
            Object objI = bVar.i(fFloatValue, bVar.n(), continuation);
            return objI == CoroutineSingletons.COROUTINE_SUSPENDED ? objI : Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: CarouselSwipeable.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.constraintlayout.compose.carousel.CarouselSwipeableState", f = "CarouselSwipeable.kt", i = {1, 1, 1, 2, 2, 2}, l = {w.G2, w.f117666f3, w.f117681i3}, m = "processNewAnchors$constraintlayout_compose_release", n = {"this", "newAnchors", "targetOffset", "this", "newAnchors", "targetOffset"}, s = {"L$0", "L$1", "F$0", "L$0", "L$1", "F$0"})
    static final class h extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f37772a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f37773b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f37774c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f37775d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ b<T> f37776e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f37777f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(b<T> bVar, Continuation<? super h> continuation) {
            super(continuation);
            this.f37776e = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f37775d = obj;
            this.f37777f |= Integer.MIN_VALUE;
            return this.f37776e.E(null, null, this);
        }
    }

    /* JADX INFO: compiled from: CarouselSwipeable.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Landroidx/compose/foundation/gestures/f2;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/f2;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.constraintlayout.compose.carousel.CarouselSwipeableState$snapInternalToOffset$2", f = "CarouselSwipeable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class i extends SuspendLambda implements Function2<f2, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f37778a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f37779b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f37780c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ b<T> f37781d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(float f10, b<T> bVar, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f37780c = f10;
            this.f37781d = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            i iVar = new i(this.f37780c, this.f37781d, continuation);
            iVar.f37779b = obj;
            return iVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f37778a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            ((f2) this.f37779b).a(this.f37780c - ((b) this.f37781d).f37739g.d());
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(f2 f2Var, Continuation<? super Unit> continuation) {
            return ((i) create(f2Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: CarouselSwipeable.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "", "", "anchors", "", "a", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nCarouselSwipeable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CarouselSwipeable.kt\nandroidx/constraintlayout/compose/carousel/CarouselSwipeableState$snapTo$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,850:1\n1#2:851\n*E\n"})
    static final class j<T> implements kotlinx.coroutines.flow.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ T f37782a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b<T> f37783b;

        /* JADX INFO: compiled from: CarouselSwipeable.kt */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        @DebugMetadata(c = "androidx.constraintlayout.compose.carousel.CarouselSwipeableState$snapTo$2", f = "CarouselSwipeable.kt", i = {0}, l = {299}, m = "emit", n = {"this"}, s = {"L$0"})
        static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f37784a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f37785b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ j<T> f37786c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f37787d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(j<? super T> jVar, Continuation<? super a> continuation) {
                super(continuation);
                this.f37786c = jVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f37785b = obj;
                this.f37787d |= Integer.MIN_VALUE;
                return this.f37786c.emit(null, this);
            }
        }

        j(T t10, b<T> bVar) {
            this.f37782a = t10;
            this.f37783b = bVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.j
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(Map<Float, ? extends T> map, Continuation<? super Unit> continuation) {
            a aVar;
            j<T> jVar;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i10 = aVar.f37787d;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f37787d = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, continuation);
                }
            }
            Object obj = aVar.f37785b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = aVar.f37787d;
            if (i11 == 0) {
                ResultKt.n(obj);
                Float fH = androidx.constraintlayout.compose.carousel.a.h(map, this.f37782a);
                if (fH == null) {
                    throw new IllegalArgumentException("The target value must have an associated anchor.");
                }
                b<T> bVar = this.f37783b;
                float fFloatValue = fH.floatValue();
                aVar.f37784a = this;
                aVar.f37787d = 1;
                if (bVar.N(fFloatValue, aVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                jVar = this;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jVar = (j) aVar.f37784a;
                ResultKt.n(obj);
            }
            jVar.f37783b.H(jVar.f37782a);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b¸\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/i;", "Lkotlinx/coroutines/flow/j;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/e0$c", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,113:1\n51#2,5:114\n*E\n"})
    public static final class k implements kotlinx.coroutines.flow.i<Map<Float, ? extends T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.i f37788a;

        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0007\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"T", "R", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/e0$c$b", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 CarouselSwipeable.kt\nandroidx/constraintlayout/compose/carousel/CarouselSwipeableState\n*L\n1#1,222:1\n22#2:223\n23#2:225\n123#3:224\n*E\n"})
        public static final class a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.flow.j f37789a;

            /* JADX INFO: renamed from: androidx.constraintlayout.compose.carousel.b$k$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
            @DebugMetadata(c = "androidx.constraintlayout.compose.carousel.CarouselSwipeableState$special$$inlined$filter$1$2", f = "CarouselSwipeable.kt", i = {}, l = {223}, m = "emit", n = {}, s = {})
            public static final class C0305a extends ContinuationImpl {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f37790a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f37791b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                Object f37792c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                Object f37793d;

                public C0305a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @m
                public final Object invokeSuspend(@qd.l Object obj) {
                    this.f37790a = obj;
                    this.f37791b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(kotlinx.coroutines.flow.j jVar) {
                this.f37789a = jVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.j
            @m
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(Object obj, @qd.l Continuation continuation) {
                C0305a c0305a;
                if (continuation instanceof C0305a) {
                    c0305a = (C0305a) continuation;
                    int i10 = c0305a.f37791b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0305a.f37791b = i10 - Integer.MIN_VALUE;
                    } else {
                        c0305a = new C0305a(continuation);
                    }
                }
                Object obj2 = c0305a.f37790a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i11 = c0305a.f37791b;
                if (i11 == 0) {
                    ResultKt.n(obj2);
                    kotlinx.coroutines.flow.j jVar = this.f37789a;
                    if (!((Map) obj).isEmpty()) {
                        c0305a.f37791b = 1;
                        if (jVar.emit(obj, c0305a) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj2);
                }
                return Unit.f107790a;
            }
        }

        public k(kotlinx.coroutines.flow.i iVar) {
            this.f37788a = iVar;
        }

        @Override // kotlinx.coroutines.flow.i
        @m
        public Object collect(@qd.l kotlinx.coroutines.flow.j jVar, @qd.l Continuation continuation) {
            Object objCollect = this.f37788a.collect(new a(jVar), continuation);
            return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: CarouselSwipeable.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "", "<anonymous parameter 0>", "<anonymous parameter 1>", "d", "(FF)Ljava/lang/Float;"}, k = 3, mv = {1, 8, 0})
    static final class l extends Lambda implements Function2<Float, Float, Float> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final l f37795b = new l(2);

        l() {
            super(2);
        }

        public final Float d(float f10, float f11) {
            return Float.valueOf(0.0f);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Float invoke(Float f10, Float f11) {
            f10.floatValue();
            f11.floatValue();
            return Float.valueOf(0.0f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(T t10, @qd.l n<Float> nVar, @qd.l Function1<? super T, Boolean> function1) {
        this.f37733a = nVar;
        this.f37734b = function1;
        this.f37735c = t8.l(t10, null, 2, null);
        this.f37736d = t8.l(Boolean.FALSE, null, 2, null);
        this.f37737e = a6.b(0.0f);
        this.f37738f = a6.b(0.0f);
        this.f37739g = a6.b(0.0f);
        this.f37740h = t8.l(null, null, 2, null);
        this.f37741i = t8.l(MapsKt.z(), null, 2, null);
        this.f37742j = kotlinx.coroutines.flow.k.T1(new k(t8.z(new f(this))), 1);
        this.f37743k = Float.NEGATIVE_INFINITY;
        this.f37744l = Float.POSITIVE_INFINITY;
        this.f37745m = t8.l(l.f37795b, null, 2, null);
        this.f37746n = a6.b(0.0f);
        this.f37747o = t8.l(null, null, 2, null);
        this.f37748p = u2.b(new e(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G(boolean z10) {
        this.f37736d.setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void H(T t10) {
        this.f37735c.setValue(t10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object N(float f10, Continuation<? super Unit> continuation) {
        Object objC = x2.c(this.f37748p, null, new i(f10, this, null), continuation, 1, null);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object i(float f10, n<Float> nVar, Continuation<? super Unit> continuation) {
        Object objC = x2.c(this.f37748p, null, new c(this, f10, nVar, null), continuation, 1, null);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : Unit.f107790a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object k(b bVar, Object obj, n nVar, Continuation continuation, int i10, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animateTo");
        }
        if ((i10 & 2) != 0) {
            nVar = bVar.f37733a;
        }
        return bVar.j(obj, nVar, continuation);
    }

    public final float A() {
        return this.f37746n.d();
    }

    public final boolean B() {
        return ((Boolean) this.f37736d.getValue()).booleanValue();
    }

    public final float C(float f10) {
        float fH = RangesKt.H(this.f37739g.d() + f10, this.f37743k, this.f37744l) - this.f37739g.d();
        if (Math.abs(fH) > 0.0f) {
            this.f37748p.b(fH);
        }
        return fH;
    }

    @m
    public final Object D(float f10, @qd.l Continuation<? super Unit> continuation) {
        Object objCollect = this.f37742j.collect(new g(this, f10), continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f107790a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x009f, code lost:
    
        if (N(r10, r0) == r1) goto L86;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0210  */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [androidx.constraintlayout.compose.carousel.b] */
    /* JADX WARN: Type inference failed for: r0v7, types: [androidx.constraintlayout.compose.carousel.b] */
    /* JADX WARN: Type inference failed for: r0v9, types: [androidx.constraintlayout.compose.carousel.b] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17, types: [androidx.constraintlayout.compose.carousel.b, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v18, types: [androidx.constraintlayout.compose.carousel.b] */
    /* JADX WARN: Type inference failed for: r2v20, types: [androidx.constraintlayout.compose.carousel.b] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [androidx.constraintlayout.compose.carousel.b, androidx.constraintlayout.compose.carousel.b<T>, java.lang.Object] */
    @m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object E(@qd.l Map<Float, ? extends T> map, @qd.l Map<Float, ? extends T> map2, @qd.l Continuation<? super Unit> continuation) throws Throwable {
        h hVar;
        float fFloatValue;
        ?? r02;
        ?? r22;
        ?? r23;
        ?? r03;
        if (continuation instanceof h) {
            hVar = (h) continuation;
            int i10 = hVar.f37777f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hVar.f37777f = i10 - Integer.MIN_VALUE;
            } else {
                hVar = new h(this, continuation);
            }
        }
        Object obj = hVar.f37775d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = hVar.f37777f;
        if (i11 == 0) {
            ResultKt.n(obj);
            if (map.isEmpty()) {
                Float fO4 = CollectionsKt.o4(map2.keySet());
                Intrinsics.m(fO4);
                this.f37743k = fO4.floatValue();
                Float fW3 = CollectionsKt.W3(map2.keySet());
                Intrinsics.m(fW3);
                this.f37744l = fW3.floatValue();
                Float fH = androidx.constraintlayout.compose.carousel.a.h(map2, this.f37735c.getValue());
                if (fH == null) {
                    throw new IllegalArgumentException("The initial value must have an associated anchor.");
                }
                float fFloatValue2 = fH.floatValue();
                hVar.f37777f = 1;
            } else if (!Intrinsics.g(map2, map)) {
                this.f37743k = Float.NEGATIVE_INFINITY;
                this.f37744l = Float.POSITIVE_INFINITY;
                Float f10 = (Float) this.f37740h.getValue();
                Object next = null;
                if (f10 != null) {
                    Float fH2 = androidx.constraintlayout.compose.carousel.a.h(map2, map.get(f10));
                    if (fH2 != null) {
                        fFloatValue = fH2.floatValue();
                    } else {
                        Iterator<T> it = map2.keySet().iterator();
                        if (it.hasNext()) {
                            next = it.next();
                            if (it.hasNext()) {
                                float fAbs = Math.abs(((Number) next).floatValue() - f10.floatValue());
                                do {
                                    Object next2 = it.next();
                                    float fAbs2 = Math.abs(((Number) next2).floatValue() - f10.floatValue());
                                    if (Float.compare(fAbs, fAbs2) > 0) {
                                        next = next2;
                                        fAbs = fAbs2;
                                    }
                                } while (it.hasNext());
                            }
                        }
                        Intrinsics.m(next);
                        fFloatValue = ((Number) next).floatValue();
                    }
                } else {
                    Object value = map.get(new Float(this.f37737e.d()));
                    if (Intrinsics.g(value, this.f37735c.getValue())) {
                        value = this.f37735c.getValue();
                    }
                    Float fH3 = androidx.constraintlayout.compose.carousel.a.h(map2, value);
                    if (fH3 != null) {
                        fFloatValue = fH3.floatValue();
                    } else {
                        Iterator<T> it2 = map2.keySet().iterator();
                        if (it2.hasNext()) {
                            next = it2.next();
                            if (it2.hasNext()) {
                                float fAbs3 = Math.abs(((Number) next).floatValue() - this.f37737e.d());
                                do {
                                    Object next3 = it2.next();
                                    float fAbs4 = Math.abs(((Number) next3).floatValue() - this.f37737e.d());
                                    if (Float.compare(fAbs3, fAbs4) > 0) {
                                        next = next3;
                                        fAbs3 = fAbs4;
                                    }
                                } while (it2.hasNext());
                            }
                        }
                        Intrinsics.m(next);
                        fFloatValue = ((Number) next).floatValue();
                    }
                }
                try {
                    n<Float> nVar = this.f37733a;
                    hVar.f37772a = this;
                    hVar.f37773b = map2;
                    hVar.f37774c = fFloatValue;
                    hVar.f37777f = 2;
                    if (i(fFloatValue, nVar, hVar) != coroutineSingletons) {
                        r23 = this;
                        r23.H(MapsKt.K(map2, new Float(fFloatValue)));
                        Float fO42 = CollectionsKt.o4(map2.keySet());
                        Intrinsics.m(fO42);
                        r23.f37743k = fO42.floatValue();
                        Float fW32 = CollectionsKt.W3(map2.keySet());
                        Intrinsics.m(fW32);
                        r23.f37744l = fW32.floatValue();
                    }
                } catch (CancellationException unused) {
                    r22 = this;
                    hVar.f37772a = r22;
                    hVar.f37773b = map2;
                    hVar.f37774c = fFloatValue;
                    hVar.f37777f = 3;
                    if (r22.N(fFloatValue, hVar) != coroutineSingletons) {
                    }
                } catch (Throwable th) {
                    th = th;
                    r02 = this;
                    r02.H(MapsKt.K(map2, new Float(fFloatValue)));
                    Float fO43 = CollectionsKt.o4(map2.keySet());
                    Intrinsics.m(fO43);
                    r02.f37743k = fO43.floatValue();
                    Float fW33 = CollectionsKt.W3(map2.keySet());
                    Intrinsics.m(fW33);
                    r02.f37744l = fW33.floatValue();
                    throw th;
                }
            }
            return coroutineSingletons;
        }
        if (i11 == 1) {
            ResultKt.n(obj);
            return Unit.f107790a;
        }
        if (i11 == 2) {
            fFloatValue = hVar.f37774c;
            map2 = (Map) hVar.f37773b;
            r22 = (b) hVar.f37772a;
            try {
                try {
                    ResultKt.n(obj);
                    r23 = r22;
                    r23.H(MapsKt.K(map2, new Float(fFloatValue)));
                    Float fO422 = CollectionsKt.o4(map2.keySet());
                    Intrinsics.m(fO422);
                    r23.f37743k = fO422.floatValue();
                    Float fW322 = CollectionsKt.W3(map2.keySet());
                    Intrinsics.m(fW322);
                    r23.f37744l = fW322.floatValue();
                } catch (CancellationException unused2) {
                    hVar.f37772a = r22;
                    hVar.f37773b = map2;
                    hVar.f37774c = fFloatValue;
                    hVar.f37777f = 3;
                    if (r22.N(fFloatValue, hVar) != coroutineSingletons) {
                        r03 = r22;
                        r03.H(MapsKt.K(map2, new Float(fFloatValue)));
                        Float fO44 = CollectionsKt.o4(map2.keySet());
                        Intrinsics.m(fO44);
                        r03.f37743k = fO44.floatValue();
                        Float fW34 = CollectionsKt.W3(map2.keySet());
                        Intrinsics.m(fW34);
                        r03.f37744l = fW34.floatValue();
                        return Unit.f107790a;
                    }
                    return coroutineSingletons;
                }
            } catch (Throwable th2) {
                th = th2;
                r02 = r22;
                r02.H(MapsKt.K(map2, new Float(fFloatValue)));
                Float fO432 = CollectionsKt.o4(map2.keySet());
                Intrinsics.m(fO432);
                r02.f37743k = fO432.floatValue();
                Float fW332 = CollectionsKt.W3(map2.keySet());
                Intrinsics.m(fW332);
                r02.f37744l = fW332.floatValue();
                throw th;
            }
        } else {
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fFloatValue = hVar.f37774c;
            map2 = (Map) hVar.f37773b;
            r02 = (b) hVar.f37772a;
            try {
                ResultKt.n(obj);
                r03 = r02;
                r03.H(MapsKt.K(map2, new Float(fFloatValue)));
                Float fO442 = CollectionsKt.o4(map2.keySet());
                Intrinsics.m(fO442);
                r03.f37743k = fO442.floatValue();
                Float fW342 = CollectionsKt.W3(map2.keySet());
                Intrinsics.m(fW342);
                r03.f37744l = fW342.floatValue();
            } catch (Throwable th3) {
                th = th3;
                r02.H(MapsKt.K(map2, new Float(fFloatValue)));
                Float fO4322 = CollectionsKt.o4(map2.keySet());
                Intrinsics.m(fO4322);
                r02.f37743k = fO4322.floatValue();
                Float fW3322 = CollectionsKt.W3(map2.keySet());
                Intrinsics.m(fW3322);
                r02.f37744l = fW3322.floatValue();
                throw th;
            }
        }
        return Unit.f107790a;
    }

    public final void F(@qd.l Map<Float, ? extends T> map) {
        this.f37741i.setValue(map);
    }

    public final void I(float f10) {
        this.f37744l = f10;
    }

    public final void J(float f10) {
        this.f37743k = f10;
    }

    public final void K(@m androidx.constraintlayout.compose.carousel.e eVar) {
        this.f37747o.setValue(eVar);
    }

    public final void L(@qd.l Function2<? super Float, ? super Float, Float> function2) {
        this.f37745m.setValue(function2);
    }

    public final void M(float f10) {
        this.f37746n.A(f10);
    }

    @m
    public final Object O(T t10, @qd.l Continuation<? super Unit> continuation) {
        Object objCollect = this.f37742j.collect(new j(t10, this), continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f107790a;
    }

    @m
    public final Object j(T t10, @qd.l n<Float> nVar, @qd.l Continuation<? super Unit> continuation) {
        Object objCollect = this.f37742j.collect(new d(t10, this, nVar), continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f107790a;
    }

    public final void l(@qd.l Map<Float, ? extends T> map) {
        if (m().isEmpty()) {
            Float fH = androidx.constraintlayout.compose.carousel.a.h(map, this.f37735c.getValue());
            if (fH == null) {
                throw new IllegalArgumentException("The initial value must have an associated anchor.");
            }
            this.f37737e.A(fH.floatValue());
            this.f37739g.A(fH.floatValue());
        }
    }

    @qd.l
    public final Map<Float, T> m() {
        return (Map) this.f37741i.getValue();
    }

    @qd.l
    public final n<Float> n() {
        return this.f37733a;
    }

    @qd.l
    public final Function1<T, Boolean> o() {
        return this.f37734b;
    }

    public final T p() {
        return (T) this.f37735c.getValue();
    }

    public final float q() {
        Float fH = androidx.constraintlayout.compose.carousel.a.h(m(), this.f37735c.getValue());
        if (fH == null) {
            return 0.0f;
        }
        return Math.signum(this.f37737e.d() - fH.floatValue());
    }

    @qd.l
    public final x2 r() {
        return this.f37748p;
    }

    public final float s() {
        return this.f37744l;
    }

    public final float t() {
        return this.f37743k;
    }

    @qd.l
    public final d2 u() {
        return this.f37737e;
    }

    @qd.l
    public final d2 v() {
        return this.f37738f;
    }

    @qd.l
    public final androidx.constraintlayout.compose.carousel.f<T> w() {
        Object value;
        Object objK;
        float fD;
        List listG = androidx.constraintlayout.compose.carousel.a.g(this.f37737e.d(), m().keySet());
        int size = listG.size();
        if (size == 0) {
            Object value2 = this.f37735c.getValue();
            value = this.f37735c.getValue();
            objK = value2;
            fD = 1.0f;
        } else if (size != 1) {
            Pair pair = q() > 0.0f ? new Pair(listG.get(0), listG.get(1)) : new Pair(listG.get(1), listG.get(0));
            float fFloatValue = ((Number) pair.a()).floatValue();
            float fFloatValue2 = ((Number) pair.b()).floatValue();
            objK = MapsKt.K(m(), Float.valueOf(fFloatValue));
            value = MapsKt.K(m(), Float.valueOf(fFloatValue2));
            fD = (this.f37737e.d() - fFloatValue) / (fFloatValue2 - fFloatValue);
        } else {
            Object objK2 = MapsKt.K(m(), listG.get(0));
            value = MapsKt.K(m(), listG.get(0));
            fD = 1.0f;
            objK = objK2;
        }
        return new androidx.constraintlayout.compose.carousel.f<>(objK, value, fD);
    }

    @m
    public final androidx.constraintlayout.compose.carousel.e x() {
        return (androidx.constraintlayout.compose.carousel.e) this.f37747o.getValue();
    }

    public final T y() {
        float f10;
        Float f11 = (Float) this.f37740h.getValue();
        if (f11 != null) {
            f10 = f11.floatValue();
        } else {
            float fD = this.f37737e.d();
            Float fH = androidx.constraintlayout.compose.carousel.a.h(m(), this.f37735c.getValue());
            f10 = androidx.constraintlayout.compose.carousel.a.f(fD, fH != null ? fH.floatValue() : this.f37737e.d(), m().keySet(), z(), 0.0f, Float.POSITIVE_INFINITY);
        }
        T t10 = m().get(Float.valueOf(f10));
        return t10 == null ? (T) this.f37735c.getValue() : t10;
    }

    @qd.l
    public final Function2<Float, Float, Float> z() {
        return (Function2) this.f37745m.getValue();
    }

    public /* synthetic */ b(Object obj, n nVar, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, (i10 & 2) != 0 ? androidx.constraintlayout.compose.carousel.g.f37808a.a() : nVar, (i10 & 4) != 0 ? a.f37749b : function1);
    }
}