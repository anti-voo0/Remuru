package androidx.compose.material;

import androidx.compose.material.em;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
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
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Swipeable.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.a9
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u0000 J*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001(BD\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012#\b\u0002\u0010\f\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0005H\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J&\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00052\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0018\u001a\u00020\u00102\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0016H\u0000¢\u0006\u0004\b\u0018\u0010\u0019J8\u0010\u001b\u001a\u00020\u00102\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u00162\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0016H\u0080@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00028\u0000H\u0087@¢\u0006\u0004\b\u001e\u0010\u001fJ(\u0010!\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00028\u00002\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0087@¢\u0006\u0004\b!\u0010\"J\u0018\u0010$\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b$\u0010\u0012J\u0015\u0010&\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0005¢\u0006\u0004\b&\u0010'R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R5\u0010\f\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R+\u00107\u001a\u00028\u00002\u0006\u00100\u001a\u00028\u00008F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R+\u0010=\u001a\u00020\u000b2\u0006\u00100\u001a\u00020\u000b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b8\u00102\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u0014\u0010A\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010C\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010@R\u0014\u0010E\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010@R\u001c\u0010H\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u00102RC\u0010M\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u00162\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u00168@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bI\u00102\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010\u0019R&\u0010Q\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u00160N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\"\u0010X\u001a\u00020\u00058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\"\u0010[\u001a\u00020\u00058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010S\u001a\u0004\bY\u0010U\"\u0004\bZ\u0010WRO\u0010`\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\\2\u0018\u00100\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\\8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b!\u00102\u001a\u0004\b]\u0010^\"\u0004\b\u0001\u0010_R+\u0010d\u001a\u00020\u00052\u0006\u00100\u001a\u00020\u00058@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\ba\u0010@\u001a\u0004\bb\u0010U\"\u0004\bc\u0010WR/\u0010k\u001a\u0004\u0018\u00010e2\b\u00100\u001a\u0004\u0018\u00010e8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bf\u00102\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\u001a\u0010p\u001a\u00020l8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010m\u001a\u0004\bn\u0010oR\u001a\u0010\u001d\u001a\u00028\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\bS\u0010r\u001a\u0004\bq\u00104R \u0010w\u001a\b\u0012\u0004\u0012\u00028\u00000s8FX\u0087\u0004¢\u0006\f\u0012\u0004\bv\u0010r\u001a\u0004\bt\u0010uR\u001a\u0010z\u001a\u00020\u00058FX\u0087\u0004¢\u0006\f\u0012\u0004\by\u0010r\u001a\u0004\bx\u0010UR\u0017\u0010~\u001a\b\u0012\u0004\u0012\u00020\u00050{8F¢\u0006\u0006\u001a\u0004\b|\u0010}R\u0018\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050{8F¢\u0006\u0006\u001a\u0004\b\u007f\u0010}¨\u0006\u0081\u0001"}, d2 = {"Landroidx/compose/material/em;", "T", "", "initialValue", "Landroidx/compose/animation/core/n;", "", "animationSpec", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "newValue", "", "confirmStateChange", "<init>", "(Ljava/lang/Object;Landroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function1;)V", "target", "", "V", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "spec", "l", "(FLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "newAnchors", "p", "(Ljava/util/Map;)V", "oldAnchors", "M", "(Ljava/util/Map;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "targetValue", "W", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "anim", "m", "(Ljava/lang/Object;Landroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "velocity", "L", "delta", "K", "(F)F", "a", "Landroidx/compose/animation/core/n;", "r", "()Landroidx/compose/animation/core/n;", "b", "Lkotlin/jvm/functions/Function1;", "s", "()Lkotlin/jvm/functions/Function1;", "<set-?>", "c", "Landroidx/compose/runtime/e5;", "t", "()Ljava/lang/Object;", "P", "(Ljava/lang/Object;)V", "currentValue", "d", "I", "()Z", "O", "(Z)V", "isAnimationRunning", "Landroidx/compose/runtime/b5;", "e", "Landroidx/compose/runtime/b5;", "offsetState", "f", "overflowState", "g", "absoluteOffset", "Landroidx/compose/runtime/e5;", "h", "animationTarget", "i", "q", "()Ljava/util/Map;", "N", "anchors", "Lkotlinx/coroutines/flow/i;", "j", "Lkotlinx/coroutines/flow/i;", "latestNonEmptyAnchorsFlow", "k", "F", "y", "()F", "R", "(F)V", "minBound", "x", "Q", "maxBound", "Lkotlin/Function2;", "G", "()Lkotlin/jvm/functions/Function2;", "(Lkotlin/jvm/functions/Function2;)V", "thresholds", "n", "H", "U", "velocityThreshold", "Landroidx/compose/material/fh;", "o", "D", "()Landroidx/compose/material/fh;", "S", "(Landroidx/compose/material/fh;)V", "resistance", "Landroidx/compose/foundation/gestures/x2;", "Landroidx/compose/foundation/gestures/x2;", "w", "()Landroidx/compose/foundation/gestures/x2;", "draggableState", "E", "()V", "Landroidx/compose/material/jl;", "B", "()Landroidx/compose/material/jl;", "C", "progress", "u", "v", "direction", "Landroidx/compose/runtime/d9;", "z", "()Landroidx/compose/runtime/d9;", "offset", "A", "overflow", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated(message = "Material's Swipeable has been replaced by Foundation's AnchoredDraggable APIs. Please see developer.android.com for an overview of the changes and a migration guide.")
@ga
@SourceDebugExtension({"SMAP\nSwipeable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Swipeable.kt\nandroidx/compose/material/SwipeableState\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 8 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n*L\n1#1,881:1\n17#2:882\n19#2:886\n46#3:883\n51#3:885\n105#4:884\n85#5:887\n117#5,2:888\n85#5:890\n117#5,2:891\n85#5:893\n117#5,2:894\n85#5:925\n117#5,2:926\n85#5:931\n117#5,2:932\n1#6:896\n2423#7,14:897\n2423#7,14:911\n80#8:928\n113#8,2:929\n*S KotlinDebug\n*F\n+ 1 Swipeable.kt\nandroidx/compose/material/SwipeableState\n*L\n131#1:882\n131#1:886\n131#1:883\n131#1:885\n131#1:884\n97#1:887\n97#1:888,2\n101#1:890\n101#1:891,2\n128#1:893\n128#1:894,2\n191#1:925\n191#1:926,2\n195#1:931\n195#1:932,2\n170#1:897,14\n176#1:911,14\n193#1:928\n193#1:929,2\n*E\n"})
public class em<T> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    public static final a f16914q = new a();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f16915r = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.animation.core.n<Float> f16916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function1<T, Boolean> f16917b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f16918c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f16919d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.b5 f16920e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.b5 f16921f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.b5 f16922g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5<Float> f16923h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f16924i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.flow.i<Map<Float, T>> f16925j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f16926k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f16927l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f16928m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.b5 f16929n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f16930o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.gestures.x2 f16931p;

    /* JADX INFO: compiled from: Swipeable.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JK\u0010\r\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\f\u0012\u0004\u0012\u00028\u00010\u000b\"\b\b\u0001\u0010\u0004*\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/compose/material/em$a;", "", "<init>", "()V", "T", "Landroidx/compose/animation/core/n;", "", "animationSpec", "Lkotlin/Function1;", "", "confirmStateChange", "Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/material/em;", "c", "(Landroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/saveable/d0;", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public static Object a(androidx.compose.runtime.saveable.h0 h0Var, em emVar) {
            return emVar.t();
        }

        public static em b(androidx.compose.animation.core.n nVar, Function1 function1, Object obj) {
            return new em(obj, nVar, function1);
        }

        private static final Object d(androidx.compose.runtime.saveable.h0 h0Var, em emVar) {
            return emVar.t();
        }

        private static final em e(androidx.compose.animation.core.n nVar, Function1 function1, Object obj) {
            return new em(obj, nVar, function1);
        }

        @qd.l
        public final <T> androidx.compose.runtime.saveable.d0<em<T>, T> c(@qd.l final androidx.compose.animation.core.n<Float> nVar, @qd.l final Function1<? super T, Boolean> function1) {
            return androidx.compose.runtime.saveable.g0.e(new cm(), new Function1() { // from class: androidx.compose.material.dm
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return new em(obj, nVar, function1);
                }
            });
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: Swipeable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/f2;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/f2;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.material.SwipeableState$animateInternalToOffset$2", f = "Swipeable.kt", i = {}, l = {217}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<androidx.compose.foundation.gestures.f2, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f16932a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f16933b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ em<T> f16934c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f16935d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.n<Float> f16936e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(em<T> emVar, float f10, androidx.compose.animation.core.n<Float> nVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f16934c = emVar;
            this.f16935d = f10;
            this.f16936e = nVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit n(androidx.compose.foundation.gestures.f2 f2Var, Ref.FloatRef floatRef, androidx.compose.animation.core.c cVar) {
            f2Var.a(((Number) cVar.v()).floatValue() - floatRef.f108333a);
            floatRef.f108333a = ((Number) cVar.v()).floatValue();
            return Unit.f107790a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f16934c, this.f16935d, this.f16936e, continuation);
            bVar.f16933b = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objI;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f16932a;
            try {
                if (i10 == 0) {
                    ResultKt.n(obj);
                    final androidx.compose.foundation.gestures.f2 f2Var = (androidx.compose.foundation.gestures.f2) this.f16933b;
                    final Ref.FloatRef floatRef = new Ref.FloatRef();
                    floatRef.f108333a = ((em) this.f16934c).f16922g.d();
                    ((em) this.f16934c).f16923h.setValue(new Float(this.f16935d));
                    this.f16934c.O(true);
                    androidx.compose.animation.core.c cVarB = androidx.compose.animation.core.d.b(floatRef.f108333a, 0.0f, 2, null);
                    Float f10 = new Float(this.f16935d);
                    androidx.compose.animation.core.n<Float> nVar = this.f16936e;
                    Function1 function1 = new Function1() { // from class: androidx.compose.material.fm
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return em.b.n(f2Var, floatRef, (androidx.compose.animation.core.c) obj2);
                        }
                    };
                    this.f16932a = 1;
                    objI = androidx.compose.animation.core.c.i(cVarB, f10, nVar, null, function1, this, 4, null);
                    if (objI == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    objI = obj;
                }
                ((em) this.f16934c).f16923h.setValue(null);
                this.f16934c.O(false);
                return Unit.f107790a;
            } catch (Throwable th) {
                ((em) this.f16934c).f16923h.setValue(null);
                this.f16934c.O(false);
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(androidx.compose.foundation.gestures.f2 f2Var, Continuation<? super Unit> continuation) {
            return ((b) create(f2Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Swipeable.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSwipeable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Swipeable.kt\nandroidx/compose/material/SwipeableState$animateTo$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,881:1\n1#2:882\n490#3,7:883\n*S KotlinDebug\n*F\n+ 1 Swipeable.kt\nandroidx/compose/material/SwipeableState$animateTo$2\n*L\n334#1:883,7\n*E\n"})
    static final class c<T> implements kotlinx.coroutines.flow.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ T f16937a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ em<T> f16938b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.n<Float> f16939c;

        /* JADX INFO: compiled from: Swipeable.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.material.SwipeableState$animateTo$2", f = "Swipeable.kt", i = {0}, l = {327}, m = "emit", n = {"anchors"}, s = {"L$0"}, v = 1)
        static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f16940a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f16941b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ c<T> f16942c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f16943d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(c<? super T> cVar, Continuation<? super a> continuation) {
                super(continuation);
                this.f16942c = cVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f16941b = obj;
                this.f16943d |= Integer.MIN_VALUE;
                return this.f16942c.emit(null, this);
            }
        }

        c(T t10, em<T> emVar, androidx.compose.animation.core.n<Float> nVar) {
            this.f16937a = t10;
            this.f16938b = emVar;
            this.f16939c = nVar;
        }

        /* JADX WARN: Finally extract failed */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.j
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(Map<Float, ? extends T> map, Continuation<? super Unit> continuation) {
            a aVar;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i10 = aVar.f16943d;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f16943d = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, continuation);
                }
            }
            Object obj = aVar.f16941b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = aVar.f16943d;
            try {
                if (i11 == 0) {
                    ResultKt.n(obj);
                    Float fL = xl.l(map, this.f16937a);
                    if (fL == null) {
                        throw new IllegalArgumentException("The target value must have an associated anchor.");
                    }
                    em<T> emVar = this.f16938b;
                    float fFloatValue = fL.floatValue();
                    androidx.compose.animation.core.n<Float> nVar = this.f16939c;
                    aVar.f16940a = map;
                    aVar.f16943d = 1;
                    if (emVar.l(fFloatValue, nVar, aVar) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    map = (Map) aVar.f16940a;
                    ResultKt.n(obj);
                }
                float fD = ((em) this.f16938b).f16922g.d();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<Float, ? extends T> entry : map.entrySet()) {
                    if (Math.abs(entry.getKey().floatValue() - fD) < 0.5f) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                Object objJ2 = CollectionsKt.J2(linkedHashMap.values());
                if (objJ2 == null) {
                    objJ2 = this.f16938b.t();
                }
                this.f16938b.P(objJ2);
                return Unit.f107790a;
            } catch (Throwable th) {
                float fD2 = ((em) this.f16938b).f16922g.d();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry<Float, ? extends T> entry2 : map.entrySet()) {
                    if (Math.abs(entry2.getKey().floatValue() - fD2) < 0.5f) {
                        linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                    }
                }
                Object objJ22 = CollectionsKt.J2(linkedHashMap2.values());
                if (objJ22 == null) {
                    objJ22 = this.f16938b.t();
                }
                this.f16938b.P(objJ22);
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: Swipeable.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class d<T> implements kotlinx.coroutines.flow.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ em<T> f16944a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f16945b;

        d(em<T> emVar, float f10) {
            this.f16944a = emVar;
            this.f16945b = f10;
        }

        @Override // kotlinx.coroutines.flow.j
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(Map<Float, ? extends T> map, Continuation<? super Unit> continuation) {
            Float fL = xl.l(map, this.f16944a.t());
            Intrinsics.m(fL);
            float fFloatValue = fL.floatValue();
            T t10 = map.get(new Float(xl.j(this.f16944a.z().getValue().floatValue(), fFloatValue, map.keySet(), this.f16944a.G(), this.f16945b, this.f16944a.H())));
            if (t10 != null && this.f16944a.s().invoke(t10).booleanValue()) {
                Object objN = em.n(this.f16944a, t10, null, continuation, 2, null);
                return objN == CoroutineSingletons.COROUTINE_SUSPENDED ? objN : Unit.f107790a;
            }
            em<T> emVar = this.f16944a;
            Object objL = emVar.l(fFloatValue, emVar.r(), continuation);
            return objL == CoroutineSingletons.COROUTINE_SUSPENDED ? objL : Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Swipeable.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material.SwipeableState", f = "Swipeable.kt", i = {1, 1, 2, 2}, l = {org.objectweb.asm.w.O2, org.objectweb.asm.w.f117706n3, org.objectweb.asm.w.f117721q3}, m = "processNewAnchors$material", n = {"newAnchors", "targetOffset", "newAnchors", "targetOffset"}, s = {"L$0", "F$0", "L$0", "F$0"}, v = 1)
    static final class e extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f16946a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f16947b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f16948c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ em<T> f16949d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f16950e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(em<T> emVar, Continuation<? super e> continuation) {
            super(continuation);
            this.f16949d = emVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f16948c = obj;
            this.f16950e |= Integer.MIN_VALUE;
            return this.f16949d.M(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Swipeable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/f2;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/f2;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.material.SwipeableState$snapInternalToOffset$2", f = "Swipeable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class f extends SuspendLambda implements Function2<androidx.compose.foundation.gestures.f2, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f16951a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f16952b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f16953c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ em<T> f16954d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(float f10, em<T> emVar, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f16953c = f10;
            this.f16954d = emVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f fVar = new f(this.f16953c, this.f16954d, continuation);
            fVar.f16952b = obj;
            return fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f16951a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            ((androidx.compose.foundation.gestures.f2) this.f16952b).a(this.f16953c - ((em) this.f16954d).f16922g.d());
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(androidx.compose.foundation.gestures.f2 f2Var, Continuation<? super Unit> continuation) {
            return ((f) create(f2Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Swipeable.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSwipeable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Swipeable.kt\nandroidx/compose/material/SwipeableState$snapTo$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,881:1\n1#2:882\n*E\n"})
    static final class g<T> implements kotlinx.coroutines.flow.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ T f16955a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ em<T> f16956b;

        /* JADX INFO: compiled from: Swipeable.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.material.SwipeableState$snapTo$2", f = "Swipeable.kt", i = {}, l = {310}, m = "emit", n = {}, s = {}, v = 1)
        static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            /* synthetic */ Object f16957a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ g<T> f16958b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f16959c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(g<? super T> gVar, Continuation<? super a> continuation) {
                super(continuation);
                this.f16958b = gVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f16957a = obj;
                this.f16959c |= Integer.MIN_VALUE;
                return this.f16958b.emit(null, this);
            }
        }

        g(T t10, em<T> emVar) {
            this.f16955a = t10;
            this.f16956b = emVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.j
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(Map<Float, ? extends T> map, Continuation<? super Unit> continuation) {
            a aVar;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i10 = aVar.f16959c;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f16959c = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, continuation);
                }
            }
            Object obj = aVar.f16957a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = aVar.f16959c;
            if (i11 == 0) {
                ResultKt.n(obj);
                Float fL = xl.l(map, this.f16955a);
                if (fL == null) {
                    throw new IllegalArgumentException("The target value must have an associated anchor.");
                }
                em<T> emVar = this.f16956b;
                float fFloatValue = fL.floatValue();
                aVar.f16959c = 1;
                if (emVar.V(fFloatValue, aVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            this.f16956b.P(this.f16955a);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b¸\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/i;", "Lkotlinx/coroutines/flow/j;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/e0$c", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class h implements kotlinx.coroutines.flow.i<Map<Float, ? extends T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.i f16960a;

        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Swipeable.kt\nandroidx/compose/material/SwipeableState\n*L\n1#1,49:1\n18#2:50\n19#2:52\n131#3:51\n*E\n"})
        public static final class a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.flow.j f16961a;

            /* JADX INFO: renamed from: androidx.compose.material.em$h$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "androidx.compose.material.SwipeableState$special$$inlined$filter$1$2", f = "Swipeable.kt", i = {}, l = {50}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0136a extends ContinuationImpl {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f16962a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f16963b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                Object f16964c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                Object f16965d;

                public C0136a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f16962a = obj;
                    this.f16963b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(kotlinx.coroutines.flow.j jVar) {
                this.f16961a = jVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(Object obj, Continuation continuation) {
                C0136a c0136a;
                if (continuation instanceof C0136a) {
                    c0136a = (C0136a) continuation;
                    int i10 = c0136a.f16963b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0136a.f16963b = i10 - Integer.MIN_VALUE;
                    } else {
                        c0136a = new C0136a(continuation);
                    }
                }
                Object obj2 = c0136a.f16962a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i11 = c0136a.f16963b;
                if (i11 == 0) {
                    ResultKt.n(obj2);
                    kotlinx.coroutines.flow.j jVar = this.f16961a;
                    if (!((Map) obj).isEmpty()) {
                        c0136a.f16963b = 1;
                        if (jVar.emit(obj, c0136a) == coroutineSingletons) {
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

        public h(kotlinx.coroutines.flow.i iVar) {
            this.f16960a = iVar;
        }

        @Override // kotlinx.coroutines.flow.i
        public Object collect(kotlinx.coroutines.flow.j jVar, Continuation continuation) {
            Object objCollect = this.f16960a.collect(new a(jVar), continuation);
            return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f107790a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public em(T t10, @qd.l androidx.compose.animation.core.n<Float> nVar, @qd.l Function1<? super T, Boolean> function1) {
        this.f16916a = nVar;
        this.f16917b = function1;
        this.f16918c = androidx.compose.runtime.y8.g(t10, null, 2, null);
        this.f16919d = androidx.compose.runtime.y8.g(Boolean.FALSE, null, 2, null);
        this.f16920e = androidx.compose.runtime.a6.b(0.0f);
        this.f16921f = androidx.compose.runtime.a6.b(0.0f);
        this.f16922g = androidx.compose.runtime.a6.b(0.0f);
        this.f16923h = androidx.compose.runtime.y8.g(null, null, 2, null);
        this.f16924i = androidx.compose.runtime.y8.g(MapsKt.z(), null, 2, null);
        this.f16925j = kotlinx.coroutines.flow.k.T1(new h(androidx.compose.runtime.t8.z(new Function0() { // from class: androidx.compose.material.zl
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f20107a.q();
            }
        })), 1);
        this.f16926k = Float.NEGATIVE_INFINITY;
        this.f16927l = Float.POSITIVE_INFINITY;
        this.f16928m = androidx.compose.runtime.y8.g(new am(), null, 2, null);
        this.f16929n = androidx.compose.runtime.a6.b(0.0f);
        this.f16930o = androidx.compose.runtime.y8.g(null, null, 2, null);
        this.f16931p = androidx.compose.foundation.gestures.u2.b(new Function1() { // from class: androidx.compose.material.bm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return em.o(this.f16409a, ((Float) obj).floatValue());
            }
        });
    }

    @ga
    public static /* synthetic */ void C() {
    }

    @ga
    public static /* synthetic */ void F() {
    }

    private static final Map J(em emVar) {
        return emVar.q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O(boolean z10) {
        this.f16919d.setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void P(T t10) {
        this.f16918c.setValue(t10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object V(float f10, Continuation<? super Unit> continuation) {
        Object objC = androidx.compose.foundation.gestures.x2.c(this.f16931p, null, new f(f10, this, null), continuation, 1, null);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : Unit.f107790a;
    }

    private static final float X(float f10, float f11) {
        return 0.0f;
    }

    public static Map a(em emVar) {
        return emVar.q();
    }

    public static /* synthetic */ float b(float f10, float f11) {
        return 0.0f;
    }

    public static /* synthetic */ boolean d(Object obj) {
        return true;
    }

    private static final boolean e(Object obj) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object l(float f10, androidx.compose.animation.core.n<Float> nVar, Continuation<? super Unit> continuation) {
        Object objC = androidx.compose.foundation.gestures.x2.c(this.f16931p, null, new b(this, f10, nVar, null), continuation, 1, null);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : Unit.f107790a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object n(em emVar, Object obj, androidx.compose.animation.core.n nVar, Continuation continuation, int i10, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animateTo");
        }
        if ((i10 & 2) != 0) {
            nVar = emVar.f16916a;
        }
        return emVar.m(obj, nVar, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(em emVar, float f10) {
        float fD = emVar.f16922g.d() + f10;
        float fH = RangesKt.H(fD, emVar.f16926k, emVar.f16927l);
        float f11 = fD - fH;
        fh fhVarD = emVar.D();
        emVar.f16920e.A(fH + (fhVarD != null ? fhVarD.a(f11) : 0.0f));
        emVar.f16921f.A(f11);
        emVar.f16922g.A(fD);
        return Unit.f107790a;
    }

    @ga
    public static /* synthetic */ void v() {
    }

    @qd.l
    public final androidx.compose.runtime.d9<Float> A() {
        return this.f16921f;
    }

    @qd.l
    public final jl<T> B() {
        Object value;
        Object objK;
        float fFloatValue;
        List listK = xl.k(this.f16920e.getValue().floatValue(), q().keySet());
        int size = listK.size();
        if (size == 0) {
            T value2 = this.f16918c.getValue();
            value = this.f16918c.getValue();
            objK = value2;
            fFloatValue = 1.0f;
        } else if (size != 1) {
            Pair pair = u() > 0.0f ? new Pair(listK.get(0), listK.get(1)) : new Pair(listK.get(1), listK.get(0));
            float fFloatValue2 = ((Number) pair.a()).floatValue();
            float fFloatValue3 = ((Number) pair.b()).floatValue();
            objK = MapsKt.K(q(), Float.valueOf(fFloatValue2));
            value = MapsKt.K(q(), Float.valueOf(fFloatValue3));
            fFloatValue = (this.f16920e.getValue().floatValue() - fFloatValue2) / (fFloatValue3 - fFloatValue2);
        } else {
            Object objK2 = MapsKt.K(q(), listK.get(0));
            value = MapsKt.K(q(), listK.get(0));
            fFloatValue = 1.0f;
            objK = objK2;
        }
        return new jl<>(objK, value, fFloatValue);
    }

    @qd.m
    public final fh D() {
        return (fh) this.f16930o.getValue();
    }

    public final T E() {
        float fJ;
        Float value = this.f16923h.getValue();
        if (value != null) {
            fJ = value.floatValue();
        } else {
            float fFloatValue = this.f16920e.getValue().floatValue();
            Float fL = xl.l(q(), this.f16918c.getValue());
            fJ = xl.j(fFloatValue, fL != null ? fL.floatValue() : this.f16920e.getValue().floatValue(), q().keySet(), G(), 0.0f, Float.POSITIVE_INFINITY);
        }
        T t10 = q().get(Float.valueOf(fJ));
        return t10 == null ? this.f16918c.getValue() : t10;
    }

    @qd.l
    public final Function2<Float, Float, Float> G() {
        return (Function2) this.f16928m.getValue();
    }

    public final float H() {
        return this.f16929n.d();
    }

    public final boolean I() {
        return ((Boolean) this.f16919d.getValue()).booleanValue();
    }

    public final float K(float f10) {
        float fH = RangesKt.H(this.f16922g.d() + f10, this.f16926k, this.f16927l) - this.f16922g.d();
        if (Math.abs(fH) > 0.0f) {
            this.f16931p.b(fH);
        }
        return fH;
    }

    @qd.m
    public final Object L(float f10, @qd.l Continuation<? super Unit> continuation) {
        Object objCollect = this.f16925j.collect(new d(this, f10), continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f107790a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0093, code lost:
    
        if (V(r10, r0) == r1) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01be, code lost:
    
        if (r12 == r1) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01fe, code lost:
    
        if (r12 != r1) goto L82;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r10v65, types: [float] */
    /* JADX WARN: Type inference failed for: r10v73 */
    /* JADX WARN: Type inference failed for: r10v74 */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object M(@qd.l Map<Float, ? extends T> map, @qd.l Map<Float, ? extends T> map2, @qd.l Continuation<? super Unit> continuation) {
        e eVar;
        Float f10;
        float f11;
        float fFloatValue;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i10 = eVar.f16950e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f16950e = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(this, continuation);
            }
        }
        Object obj = eVar.f16948c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = eVar.f16950e;
        try {
            try {
            } catch (CancellationException unused) {
                eVar.f16946a = map2;
                eVar.f16947b = map;
                eVar.f16950e = 3;
                Object objV = V(map, eVar);
                f11 = map;
            }
            if (i11 == 0) {
                ResultKt.n(obj);
                if (!map.isEmpty()) {
                    if (!Intrinsics.g(map2, map)) {
                        this.f16926k = Float.NEGATIVE_INFINITY;
                        this.f16927l = Float.POSITIVE_INFINITY;
                        Float value = this.f16923h.getValue();
                        Object next = null;
                        if (value != null) {
                            Float fL = xl.l(map2, map.get(value));
                            if (fL != null) {
                                fFloatValue = fL.floatValue();
                            } else {
                                Iterator<T> it = map2.keySet().iterator();
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (it.hasNext()) {
                                        float fAbs = Math.abs(((Number) next).floatValue() - value.floatValue());
                                        do {
                                            Object next2 = it.next();
                                            float fAbs2 = Math.abs(((Number) next2).floatValue() - value.floatValue());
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
                            Object value2 = map.get(this.f16920e.getValue());
                            if (Intrinsics.g(value2, this.f16918c.getValue())) {
                                value2 = this.f16918c.getValue();
                            }
                            Float fL2 = xl.l(map2, value2);
                            if (fL2 != null) {
                                fFloatValue = fL2.floatValue();
                            } else {
                                Iterator<T> it2 = map2.keySet().iterator();
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    if (it2.hasNext()) {
                                        float fAbs3 = Math.abs(((Number) next).floatValue() - this.f16920e.getValue().floatValue());
                                        do {
                                            Object next3 = it2.next();
                                            float fAbs4 = Math.abs(((Number) next3).floatValue() - this.f16920e.getValue().floatValue());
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
                        androidx.compose.animation.core.n<Float> nVar = this.f16916a;
                        eVar.f16946a = map2;
                        eVar.f16947b = fFloatValue;
                        eVar.f16950e = 2;
                        Object objL = l(fFloatValue, nVar, eVar);
                        map = fFloatValue;
                    }
                    return Unit.f107790a;
                }
                Float fO4 = CollectionsKt.o4(map2.keySet());
                Intrinsics.m(fO4);
                this.f16926k = fO4.floatValue();
                Float fW3 = CollectionsKt.W3(map2.keySet());
                Intrinsics.m(fW3);
                this.f16927l = fW3.floatValue();
                Float fL3 = xl.l(map2, this.f16918c.getValue());
                if (fL3 == null) {
                    throw new IllegalArgumentException("The initial value must have an associated anchor.");
                }
                float fFloatValue2 = fL3.floatValue();
                eVar.f16950e = 1;
                return coroutineSingletons;
            }
            if (i11 == 1) {
                ResultKt.n(obj);
                return Unit.f107790a;
            }
            if (i11 == 2) {
                boolean z10 = (Map<Float, ? extends T>) eVar.f16947b;
                map2 = (Map) eVar.f16946a;
                ResultKt.n(obj);
                map = z10;
                f10 = new Float((float) map);
            } else {
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                float f12 = eVar.f16947b;
                map2 = (Map) eVar.f16946a;
                ResultKt.n(obj);
                f11 = f12;
                f10 = new Float(f11);
            }
            P(MapsKt.K(map2, f10));
            Float fO42 = CollectionsKt.o4(map2.keySet());
            Intrinsics.m(fO42);
            this.f16926k = fO42.floatValue();
            Float fW32 = CollectionsKt.W3(map2.keySet());
            Intrinsics.m(fW32);
            this.f16927l = fW32.floatValue();
            return Unit.f107790a;
        } catch (Throwable th) {
            P(MapsKt.K(map2, new Float(map)));
            Float fO43 = CollectionsKt.o4(map2.keySet());
            Intrinsics.m(fO43);
            this.f16926k = fO43.floatValue();
            Float fW33 = CollectionsKt.W3(map2.keySet());
            Intrinsics.m(fW33);
            this.f16927l = fW33.floatValue();
            throw th;
        }
    }

    public final void N(@qd.l Map<Float, ? extends T> map) {
        this.f16924i.setValue(map);
    }

    public final void Q(float f10) {
        this.f16927l = f10;
    }

    public final void R(float f10) {
        this.f16926k = f10;
    }

    public final void S(@qd.m fh fhVar) {
        this.f16930o.setValue(fhVar);
    }

    public final void T(@qd.l Function2<? super Float, ? super Float, Float> function2) {
        this.f16928m.setValue(function2);
    }

    public final void U(float f10) {
        this.f16929n.A(f10);
    }

    @qd.m
    @ga
    public final Object W(T t10, @qd.l Continuation<? super Unit> continuation) {
        Object objCollect = this.f16925j.collect(new g(t10, this), continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f107790a;
    }

    @qd.m
    @ga
    public final Object m(T t10, @qd.l androidx.compose.animation.core.n<Float> nVar, @qd.l Continuation<? super Unit> continuation) {
        Object objCollect = this.f16925j.collect(new c(t10, this, nVar), continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f107790a;
    }

    public final void p(@qd.l Map<Float, ? extends T> map) {
        if (q().isEmpty()) {
            Float fL = xl.l(map, this.f16918c.getValue());
            if (fL == null) {
                throw new IllegalArgumentException("The initial value must have an associated anchor.");
            }
            this.f16920e.A(fL.floatValue());
            this.f16922g.A(fL.floatValue());
        }
    }

    @qd.l
    public final Map<Float, T> q() {
        return (Map) this.f16924i.getValue();
    }

    @qd.l
    public final androidx.compose.animation.core.n<Float> r() {
        return this.f16916a;
    }

    @qd.l
    public final Function1<T, Boolean> s() {
        return this.f16917b;
    }

    public final T t() {
        return this.f16918c.getValue();
    }

    public final float u() {
        Float fL = xl.l(q(), this.f16918c.getValue());
        if (fL == null) {
            return 0.0f;
        }
        return Math.signum(this.f16920e.getValue().floatValue() - fL.floatValue());
    }

    @qd.l
    public final androidx.compose.foundation.gestures.x2 w() {
        return this.f16931p;
    }

    public final float x() {
        return this.f16927l;
    }

    public final float y() {
        return this.f16926k;
    }

    @qd.l
    public final androidx.compose.runtime.d9<Float> z() {
        return this.f16920e;
    }

    public /* synthetic */ em(Object obj, androidx.compose.animation.core.n nVar, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, (i10 & 2) != 0 ? sl.f19339a.a() : nVar, (i10 & 4) != 0 ? new androidx.compose.foundation.gestures.p() : function1);
    }
}