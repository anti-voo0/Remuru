package androidx.compose.material3;

import androidx.compose.material3.s00;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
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
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Slider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0014\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 R2\u00020\u0001:\u0001\u001fB=\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\u0014JA\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00172'\u0010\u001e\u001a#\b\u0001\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u0019¢\u0006\u0002\b\u001dH\u0096@¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\"\u0010#J\u001f\u0010&\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u0004H\u0000¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\u00072\u0006\u0010)\u001a\u00020(H\u0000¢\u0006\u0004\b*\u0010+R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010,\u001a\u0004\b-\u0010.R*\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R+\u0010>\u001a\u00020\u00022\u0006\u00108\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010#R0\u0010F\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0007\u0018\u00010?8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\"\u0010N\u001a\u00020G8G@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u001a\u0010T\u001a\u00020O8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR+\u0010Y\u001a\u00020\u00042\u0006\u00108\u001a\u00020\u00048B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010U\u001a\u0004\bV\u0010.\"\u0004\bW\u0010XR+\u0010]\u001a\u00020\u00042\u0006\u00108\u001a\u00020\u00048B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bZ\u0010U\u001a\u0004\b[\u0010.\"\u0004\b\\\u0010XR\"\u0010a\u001a\u00020G8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b^\u0010I\u001a\u0004\b_\u0010K\"\u0004\b`\u0010MR+\u0010e\u001a\u00020\u00042\u0006\u00108\u001a\u00020\u00048@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bb\u0010U\u001a\u0004\bc\u0010.\"\u0004\bd\u0010XR+\u0010h\u001a\u00020\u00042\u0006\u00108\u001a\u00020\u00048@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bB\u0010U\u001a\u0004\bf\u0010.\"\u0004\bg\u0010XR\"\u0010n\u001a\u00020i8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b0\u0010j\u001a\u0004\bk\u0010l\"\u0004\b,\u0010mR\"\u0010q\u001a\u00020G8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bk\u0010I\u001a\u0004\bo\u0010K\"\u0004\bp\u0010MR+\u0010v\u001a\u00020G2\u0006\u00108\u001a\u00020G8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\br\u0010s\u001a\u0004\bt\u0010K\"\u0004\bu\u0010MR \u0010x\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\bw\u0010/\u001a\u0004\bb\u00101R+\u0010z\u001a\u00020\u00022\u0006\u00108\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bo\u0010:\u001a\u0004\bw\u0010<\"\u0004\by\u0010#R+\u0010|\u001a\u00020\u00022\u0006\u00108\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b-\u0010:\u001a\u0004\br\u0010<\"\u0004\b{\u0010#R\u0014\u0010~\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010}R\u0016\u0010\u0081\u0001\u001a\u00020\u007f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bc\u0010\u0080\u0001R&\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00028F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0082\u0001\u0010<\"\u0005\b\u0083\u0001\u0010#R\u0012\u0010\u0084\u0001\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b^\u0010<¨\u0006\u0085\u0001"}, d2 = {"Landroidx/compose/material3/s00;", "Landroidx/compose/foundation/gestures/x2;", "", "value", "", "steps", "Lkotlin/Function0;", "", "onValueChangeFinished", "Lkotlin/ranges/ClosedFloatingPointRange;", "valueRange", "<init>", "(FILkotlin/jvm/functions/Function0;Lkotlin/ranges/ClosedFloatingPointRange;)V", "newVal", "h", "(F)F", "minPx", "maxPx", "offset", "E", "(FFF)F", "userValue", "D", "Landroidx/compose/foundation/z4;", "dragPriority", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/f2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "a", "(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delta", "b", "(F)V", "newTotalWidth", "newTotalHeight", "V", "(II)V", "Lo0/g;", "pos", "C", "(J)V", "I", "r", "()I", "Lkotlin/jvm/functions/Function0;", "m", "()Lkotlin/jvm/functions/Function0;", "H", "(Lkotlin/jvm/functions/Function0;)V", "c", "Lkotlin/ranges/ClosedFloatingPointRange;", "y", "()Lkotlin/ranges/ClosedFloatingPointRange;", "<set-?>", "d", "Landroidx/compose/runtime/b5;", "z", "()F", "T", "valueState", "Lkotlin/Function1;", "e", "Lkotlin/jvm/functions/Function1;", "l", "()Lkotlin/jvm/functions/Function1;", "G", "(Lkotlin/jvm/functions/Function1;)V", "onValueChange", "", "f", "Z", "U", "()Z", "N", "(Z)V", "shouldAutoSnap", "", "g", "[F", "u", "()[F", "tickFractions", "Landroidx/compose/runtime/c5;", "w", "R", "(I)V", "totalWidth", "i", "v", "Q", "totalHeight", "j", "B", "M", "isRtl", "k", "t", "P", "thumbWidth", "s", "O", "thumbHeight", "Landroidx/compose/foundation/gestures/u3;", "Landroidx/compose/foundation/gestures/u3;", "n", "()Landroidx/compose/foundation/gestures/u3;", "(Landroidx/compose/foundation/gestures/u3;)V", "orientation", "q", "L", "reverseVerticalDirection", "o", "Landroidx/compose/runtime/e5;", "A", "F", "isDragging", "p", "gestureEndAction", "K", "rawOffset", "J", "pressOffset", "Landroidx/compose/foundation/gestures/f2;", "dragScope", "Landroidx/compose/foundation/a5;", "Landroidx/compose/foundation/a5;", "scrollMutex", "x", "S", "coercedValueAsFraction", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@af
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSlider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Slider.kt\nandroidx/compose/material3/SliderState\n+ 2 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 8 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,3223:1\n81#2:3224\n114#2,2:3225\n81#2:3249\n114#2,2:3250\n81#2:3252\n114#2,2:3253\n1#3:3227\n78#4:3228\n111#4,2:3229\n78#4:3231\n111#4,2:3232\n78#4:3234\n111#4,2:3235\n78#4:3237\n111#4,2:3238\n85#5:3240\n117#5,2:3241\n69#6:3243\n65#6:3246\n70#7:3244\n60#7:3247\n22#8:3245\n22#8:3248\n*S KotlinDebug\n*F\n+ 1 Slider.kt\nandroidx/compose/material3/SliderState\n*L\n2737#1:3224\n2737#1:3225,2\n2842#1:3249\n2842#1:3250,2\n2843#1:3252\n2843#1:3253,2\n2800#1:3228\n2800#1:3229,2\n2801#1:3231\n2801#1:3232,2\n2803#1:3234\n2803#1:3235,2\n2804#1:3237\n2804#1:3238,2\n2817#1:3240\n2817#1:3241,2\n2835#1:3243\n2837#1:3246\n2835#1:3244\n2837#1:3247\n2835#1:3245\n2837#1:3248\n*E\n"})
public final class s00 implements androidx.compose.foundation.gestures.x2 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    public static final a f26917u = new a();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f26918v = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f26919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private Function0<Unit> f26920b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final ClosedFloatingPointRange<Float> f26921c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.b5 f26922d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private Function1<? super Float, Unit> f26923e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f26924f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final float[] f26925g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.c5 f26926h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.c5 f26927i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f26928j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.c5 f26929k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.c5 f26930l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private androidx.compose.foundation.gestures.u3 f26931m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f26932n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f26933o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private final Function0<Unit> f26934p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.b5 f26935q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.b5 f26936r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.gestures.f2 f26937s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.a5 f26938t;

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\f\u001a\f\u0012\u0004\u0012\u00020\u000b\u0012\u0002\b\u00030\n2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/compose/material3/s00$a;", "", "<init>", "()V", "Lkotlin/Function0;", "", "onValueChangeFinished", "Lkotlin/ranges/ClosedFloatingPointRange;", "", "valueRange", "Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/material3/s00;", "c", "(Lkotlin/jvm/functions/Function0;Lkotlin/ranges/ClosedFloatingPointRange;)Landroidx/compose/runtime/saveable/d0;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List d(androidx.compose.runtime.saveable.h0 h0Var, s00 s00Var) {
            return CollectionsKt.Q(Float.valueOf(s00Var.x()), Integer.valueOf(s00Var.r()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final s00 e(Function0 function0, ClosedFloatingPointRange closedFloatingPointRange, List list) {
            Object obj = list.get(0);
            Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.Float");
            float fFloatValue = ((Float) obj).floatValue();
            Object obj2 = list.get(1);
            Intrinsics.n(obj2, "null cannot be cast to non-null type kotlin.Int");
            return new s00(fFloatValue, ((Integer) obj2).intValue(), function0, closedFloatingPointRange);
        }

        @qd.l
        public final androidx.compose.runtime.saveable.d0<s00, ?> c(@qd.m final Function0<Unit> function0, @qd.l final ClosedFloatingPointRange<Float> closedFloatingPointRange) {
            return androidx.compose.runtime.saveable.b.b(new q00(), new Function1() { // from class: androidx.compose.material3.r00
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return s00.a.e(function0, closedFloatingPointRange, (List) obj);
                }
            });
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.SliderState$drag$2", f = "Slider.kt", i = {}, l = {2766}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f26939a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.z4 f26941c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.foundation.gestures.f2, Continuation<? super Unit>, Object> f26942d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(androidx.compose.foundation.z4 z4Var, Function2<? super androidx.compose.foundation.gestures.f2, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f26941c = z4Var;
            this.f26942d = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return s00.this.new b(this.f26941c, this.f26942d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f26939a;
            if (i10 == 0) {
                ResultKt.n(obj);
                s00.this.F(true);
                androidx.compose.foundation.a5 a5Var = s00.this.f26938t;
                androidx.compose.foundation.gestures.f2 f2Var = s00.this.f26937s;
                androidx.compose.foundation.z4 z4Var = this.f26941c;
                Function2<androidx.compose.foundation.gestures.f2, Continuation<? super Unit>, Object> function2 = this.f26942d;
                this.f26939a = 1;
                if (a5Var.f(f2Var, z4Var, function2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            s00.this.F(false);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"androidx/compose/material3/s00$c", "Landroidx/compose/foundation/gestures/f2;", "", "pixels", "", "a", "(F)V", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c implements androidx.compose.foundation.gestures.f2 {
        c() {
        }

        @Override // androidx.compose.foundation.gestures.f2
        public void a(float f10) {
            s00.this.b(f10);
        }
    }

    public s00() {
        this(0.0f, 0, null, null, 15, null);
    }

    private final float D(float f10, float f11, float f12) {
        return i00.e0(this.f26921c.B().floatValue(), this.f26921c.e().floatValue(), f12, f10, f11);
    }

    private final float E(float f10, float f11, float f12) {
        return i00.e0(f10, f11, f12, this.f26921c.B().floatValue(), this.f26921c.e().floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F(boolean z10) {
        this.f26933o.setValue(Boolean.valueOf(z10));
    }

    private final void J(float f10) {
        this.f26936r.A(f10);
    }

    private final void K(float f10) {
        this.f26935q.A(f10);
    }

    private final void Q(int i10) {
        this.f26927i.o(i10);
    }

    private final void R(int i10) {
        this.f26926h.o(i10);
    }

    private final void T(float f10) {
        this.f26922d.A(f10);
    }

    private final float h(float f10) {
        return i00.g0(RangesKt.H(f10, this.f26921c.B().floatValue(), this.f26921c.e().floatValue()), this.f26925g, this.f26921c.B().floatValue(), this.f26921c.e().floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(s00 s00Var) {
        Function0<Unit> function0;
        if (!s00Var.A() && (function0 = s00Var.f26920b) != null) {
            function0.invoke();
        }
        return Unit.f107790a;
    }

    private final float o() {
        return this.f26936r.d();
    }

    private final float p() {
        return this.f26935q.d();
    }

    private final int v() {
        return this.f26927i.h();
    }

    private final int w() {
        return this.f26926h.h();
    }

    private final float z() {
        return this.f26922d.d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean A() {
        return ((Boolean) this.f26933o.getValue()).booleanValue();
    }

    public final boolean B() {
        return this.f26928j;
    }

    public final void C(long j10) {
        float fIntBitsToFloat;
        float fH;
        float fIntBitsToFloat2;
        if (this.f26931m == androidx.compose.foundation.gestures.u3.Vertical) {
            if (this.f26932n) {
                fH = this.f26927i.h();
                fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
                fIntBitsToFloat = fH - fIntBitsToFloat2;
            } else {
                fIntBitsToFloat = Float.intBitsToFloat((int) (j10 & 4294967295L));
            }
        } else if (this.f26928j) {
            fH = this.f26926h.h();
            fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 >> 32));
            fIntBitsToFloat = fH - fIntBitsToFloat2;
        } else {
            fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        }
        J(fIntBitsToFloat - this.f26935q.d());
    }

    public final void G(@qd.m Function1<? super Float, Unit> function1) {
        this.f26923e = function1;
    }

    public final void H(@qd.m Function0<Unit> function0) {
        this.f26920b = function0;
    }

    public final void I(@qd.l androidx.compose.foundation.gestures.u3 u3Var) {
        this.f26931m = u3Var;
    }

    public final void L(boolean z10) {
        this.f26932n = z10;
    }

    public final void M(boolean z10) {
        this.f26928j = z10;
    }

    public final void N(boolean z10) {
        this.f26924f = z10;
    }

    public final void O(int i10) {
        this.f26930l.o(i10);
    }

    public final void P(int i10) {
        this.f26929k.o(i10);
    }

    public final void S(float f10) {
        if (this.f26924f) {
            f10 = h(f10);
        }
        T(f10);
    }

    @JvmName(name = "shouldAutoSnap")
    public final boolean U() {
        return this.f26924f;
    }

    public final void V(int i10, int i11) {
        R(i10);
        Q(i11);
    }

    @Override // androidx.compose.foundation.gestures.x2
    @qd.m
    public Object a(@qd.l androidx.compose.foundation.z4 z4Var, @qd.l Function2<? super androidx.compose.foundation.gestures.f2, ? super Continuation<? super Unit>, ? extends Object> function2, @qd.l Continuation<? super Unit> continuation) {
        Object objG = kotlinx.coroutines.s0.g(new b(z4Var, function2, null), continuation);
        return objG == CoroutineSingletons.COROUTINE_SUSPENDED ? objG : Unit.f107790a;
    }

    @Override // androidx.compose.foundation.gestures.x2
    public void b(float f10) {
        float fMax;
        float fMin;
        if (this.f26931m == androidx.compose.foundation.gestures.u3.Vertical) {
            fMax = Math.max(this.f26927i.h() - (this.f26930l.h() / 2.0f), 0.0f);
            fMin = Math.min(this.f26930l.h() / 2.0f, fMax);
        } else {
            fMax = Math.max(this.f26926h.h() - (this.f26929k.h() / 2.0f), 0.0f);
            fMin = Math.min(this.f26929k.h() / 2.0f, fMax);
        }
        K(this.f26936r.d() + this.f26935q.d() + f10);
        J(0.0f);
        float fE = E(fMin, fMax, i00.g0(this.f26935q.d(), this.f26925g, fMin, fMax));
        if (fE == this.f26922d.d()) {
            return;
        }
        Function1<? super Float, Unit> function1 = this.f26923e;
        if (function1 == null) {
            S(fE);
        } else if (function1 != null) {
            function1.invoke(Float.valueOf(fE));
        }
    }

    public final float j() {
        return i00.Z(this.f26921c.B().floatValue(), this.f26921c.e().floatValue(), RangesKt.H(this.f26922d.d(), this.f26921c.B().floatValue(), this.f26921c.e().floatValue()));
    }

    @qd.l
    public final Function0<Unit> k() {
        return this.f26934p;
    }

    @qd.m
    public final Function1<Float, Unit> l() {
        return this.f26923e;
    }

    @qd.m
    public final Function0<Unit> m() {
        return this.f26920b;
    }

    @qd.l
    public final androidx.compose.foundation.gestures.u3 n() {
        return this.f26931m;
    }

    public final boolean q() {
        return this.f26932n;
    }

    public final int r() {
        return this.f26919a;
    }

    public final int s() {
        return this.f26930l.h();
    }

    public final int t() {
        return this.f26929k.h();
    }

    @qd.l
    public final float[] u() {
        return this.f26925g;
    }

    public final float x() {
        return this.f26922d.d();
    }

    @qd.l
    public final ClosedFloatingPointRange<Float> y() {
        return this.f26921c;
    }

    public s00(float f10, @androidx.annotation.g0(from = 0) int i10, @qd.m Function0<Unit> function0, @qd.l ClosedFloatingPointRange<Float> closedFloatingPointRange) {
        this.f26919a = i10;
        this.f26920b = function0;
        this.f26921c = closedFloatingPointRange;
        this.f26922d = androidx.compose.runtime.a6.b(f10);
        this.f26924f = true;
        this.f26925g = i00.h0(i10);
        this.f26926h = androidx.compose.runtime.b8.b(0);
        this.f26927i = androidx.compose.runtime.b8.b(0);
        this.f26929k = androidx.compose.runtime.b8.b(0);
        this.f26930l = androidx.compose.runtime.b8.b(0);
        this.f26931m = androidx.compose.foundation.gestures.u3.Horizontal;
        this.f26933o = androidx.compose.runtime.y8.g(Boolean.FALSE, null, 2, null);
        this.f26934p = new Function0() { // from class: androidx.compose.material3.p00
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return s00.i(this.f25752a);
            }
        };
        this.f26935q = androidx.compose.runtime.a6.b(D(0.0f, 0.0f, f10));
        this.f26936r = androidx.compose.runtime.a6.b(0.0f);
        this.f26937s = new c();
        this.f26938t = new androidx.compose.foundation.a5();
    }

    public /* synthetic */ s00(float f10, int i10, Function0 function0, ClosedFloatingPointRange closedFloatingPointRange, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0.0f : f10, (i11 & 2) != 0 ? 0 : i10, (i11 & 4) != 0 ? null : function0, (i11 & 8) != 0 ? RangesKt.e(0.0f, 1.0f) : closedFloatingPointRange);
    }
}