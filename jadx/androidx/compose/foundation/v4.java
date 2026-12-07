package androidx.compose.foundation;

import androidx.compose.foundation.v4;
import androidx.compose.runtime.b8;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.t8;
import androidx.compose.runtime.y8;
import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlinx.coroutines.m2;
import org.apache.http.HttpStatus;

/* JADX INFO: compiled from: BasicMarquee.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B7\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0013J\u000f\u0010\u0017\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0013J=\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010$\u001a\u00020#*\u00020\u001e2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b$\u0010%J#\u0010)\u001a\u00020\u0005*\u00020&2\u0006\u0010 \u001a\u00020'2\u0006\u0010(\u001a\u00020\u0005H\u0016¢\u0006\u0004\b)\u0010*J#\u0010+\u001a\u00020\u0005*\u00020&2\u0006\u0010 \u001a\u00020'2\u0006\u0010(\u001a\u00020\u0005H\u0016¢\u0006\u0004\b+\u0010*J#\u0010-\u001a\u00020\u0005*\u00020&2\u0006\u0010 \u001a\u00020'2\u0006\u0010,\u001a\u00020\u0005H\u0016¢\u0006\u0004\b-\u0010*J#\u0010.\u001a\u00020\u0005*\u00020&2\u0006\u0010 \u001a\u00020'2\u0006\u0010,\u001a\u00020\u0005H\u0016¢\u0006\u0004\b.\u0010*J\u0013\u00100\u001a\u00020\u0011*\u00020/H\u0016¢\u0006\u0004\b0\u00101R\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u0010\t\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00103R\u0016\u0010\n\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00103R\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R+\u0010?\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u00058B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R+\u0010C\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u00058B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b@\u0010:\u001a\u0004\bA\u0010<\"\u0004\bB\u0010>R+\u0010K\u001a\u00020D2\u0006\u00108\u001a\u00020D8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u0018\u0010O\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010S\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR+\u0010\f\u001a\u00020\u000b2\u0006\u00108\u001a\u00020\u000b8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bT\u0010F\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR+\u0010\b\u001a\u00020\u00072\u0006\u00108\u001a\u00020\u00078F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bY\u0010F\u001a\u0004\bZ\u0010<\"\u0004\b[\u0010>R \u0010a\u001a\u000e\u0012\u0004\u0012\u00020]\u0012\u0004\u0012\u00020^0\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u001b\u0010e\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010<¨\u0006f"}, d2 = {"Landroidx/compose/foundation/v4;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/g0;", "Landroidx/compose/ui/node/t;", "Landroidx/compose/ui/focus/m;", "", "iterations", "Landroidx/compose/foundation/p4;", "animationMode", "delayMillis", "initialDelayMillis", "Landroidx/compose/foundation/y4;", "spacing", "Landroidx/compose/ui/unit/i;", "velocity", "<init>", "(IIIILandroidx/compose/foundation/y4;FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "Bc", "()V", "Cc", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Pb", "Qb", "Jc", "(IIIILandroidx/compose/foundation/y4;F)V", "Landroidx/compose/ui/focus/v0;", "focusState", "e0", "(Landroidx/compose/ui/focus/v0;)V", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "Landroidx/compose/ui/layout/b0;", "Landroidx/compose/ui/layout/a0;", "height", "Y", "(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I", "b0", "width", "q0", "j0", "Landroidx/compose/ui/graphics/drawscope/c;", "S", "(Landroidx/compose/ui/graphics/drawscope/c;)V", "p", "I", "q", "r", "s", "F", "<set-?>", "t", "Landroidx/compose/runtime/c5;", "wc", "()I", "Fc", "(I)V", "contentWidth", "u", "vc", "Ec", "containerWidth", "", "v", "Landroidx/compose/runtime/e5;", "xc", "()Z", "Gc", "(Z)V", "hasFocus", "Lkotlinx/coroutines/m2;", "w", "Lkotlinx/coroutines/m2;", "animationJob", "Landroidx/compose/ui/graphics/layer/c;", "x", "Landroidx/compose/ui/graphics/layer/c;", "marqueeLayer", "y", "yc", "()Landroidx/compose/foundation/y4;", "Hc", "(Landroidx/compose/foundation/y4;)V", "z", "uc", "Dc", "Landroidx/compose/animation/core/c;", "", "Landroidx/compose/animation/core/r;", "A", "Landroidx/compose/animation/core/c;", "offset", "B", "Landroidx/compose/runtime/d9;", "zc", "spacingPx", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBasicMarquee.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicMarquee.kt\nandroidx/compose/foundation/MarqueeModifierNode\n+ 2 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 9 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 10 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,546:1\n78#2:547\n111#2,2:548\n78#2:550\n111#2,2:551\n85#3:553\n117#3,2:554\n85#3:556\n117#3,2:557\n85#3:559\n117#3,2:560\n85#3:562\n118#4:563\n61#5:564\n61#5:574\n70#6:565\n80#6:568\n70#6:575\n23#7:566\n23#7:576\n30#8:567\n202#9,5:569\n207#9,3:577\n249#9,9:580\n119#9,4:589\n119#9,8:593\n119#9,8:601\n124#9,3:609\n259#9,4:612\n1#10:616\n*S KotlinDebug\n*F\n+ 1 BasicMarquee.kt\nandroidx/compose/foundation/MarqueeModifierNode\n*L\n210#1:547\n210#1:548,2\n211#1:550\n211#1:551,2\n212#1:553\n212#1:554,2\n215#1:556\n215#1:557,2\n216#1:559\n216#1:560,2\n224#1:562\n332#1:563\n349#1:564\n355#1:574\n349#1:565\n351#1:568\n355#1:575\n349#1:566\n355#1:576\n351#1:567\n355#1:569,5\n355#1:577,3\n355#1:580,9\n356#1:589,4\n369#1:593,8\n376#1:601,8\n356#1:609,3\n355#1:612,4\n*E\n"})
final class v4 extends g0.d implements androidx.compose.ui.node.g0, androidx.compose.ui.node.t, androidx.compose.ui.focus.m {

    @qd.l
    private final androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> A;

    @qd.l
    private final d9 B;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f16137p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f16138q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f16139r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f16140s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.c5 f16141t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.c5 f16142u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f16143v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.m
    private kotlinx.coroutines.m2 f16144w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.graphics.layer.c f16145x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f16146y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f16147z;

    /* JADX INFO: compiled from: BasicMarquee.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f16148a;

        static {
            int[] iArr = new int[androidx.compose.ui.unit.x.values().length];
            try {
                iArr[androidx.compose.ui.unit.x.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[androidx.compose.ui.unit.x.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f16148a = iArr;
        }
    }

    /* JADX INFO: compiled from: BasicMarquee.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.MarqueeModifierNode$restartAnimation$1", f = "BasicMarquee.kt", i = {}, l = {390, 391}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f16149a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.m2 f16150b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ v4 f16151c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(kotlinx.coroutines.m2 m2Var, v4 v4Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f16150b = m2Var;
            this.f16151c = v4Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f16150b, this.f16151c, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
        
            if (r5.Cc(r4) == r0) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f16149a;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.m2 m2Var = this.f16150b;
                if (m2Var != null) {
                    this.f16149a = 1;
                    if (m2Var.o0(this) != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    return Unit.f107790a;
                }
                ResultKt.n(obj);
            }
            v4 v4Var = this.f16151c;
            this.f16149a = 2;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: BasicMarquee.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.MarqueeModifierNode$runAnimation$2", f = "BasicMarquee.kt", i = {}, l = {HttpStatus.SC_REQUEST_TOO_LONG}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f16152a;

        /* JADX INFO: compiled from: BasicMarquee.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "contentWithSpacingWidth", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.foundation.MarqueeModifierNode$runAnimation$2$2", f = "BasicMarquee.kt", i = {0, 0}, l = {427, 429, 433, 433}, m = "invokeSuspend", n = {"contentWithSpacingWidth", "spec"}, s = {"L$0", "L$1"}, v = 1)
        static final class a extends SuspendLambda implements Function2<Float, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f16154a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f16155b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            /* synthetic */ Object f16156c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ v4 f16157d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(v4 v4Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f16157d = v4Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f16157d, continuation);
                aVar.f16156c = obj;
                return aVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:30:0x00bf, code lost:
            
                if (r0.C(r1, r20) != r8) goto L32;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) throws Throwable {
                Float f10;
                androidx.compose.animation.core.n nVar;
                Object objI;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f16155b;
                try {
                } catch (Throwable th) {
                    androidx.compose.animation.core.c cVar = this.f16157d.A;
                    Float f11 = new Float(0.0f);
                    this.f16156c = th;
                    this.f16154a = null;
                    this.f16155b = 4;
                    if (cVar.C(f11, this) != coroutineSingletons) {
                        throw th;
                    }
                }
                if (i10 == 0) {
                    ResultKt.n(obj);
                    f10 = (Float) this.f16156c;
                    if (f10 == null) {
                        return Unit.f107790a;
                    }
                    androidx.compose.animation.core.n nVarD = d0.d(this.f16157d.f16137p, f10.floatValue(), this.f16157d.f16139r, this.f16157d.f16138q, this.f16157d.f16140s, androidx.compose.ui.node.k.v(this.f16157d));
                    androidx.compose.animation.core.c cVar2 = this.f16157d.A;
                    Float f12 = new Float(0.0f);
                    this.f16156c = f10;
                    this.f16154a = nVarD;
                    this.f16155b = 1;
                    if (cVar2.C(f12, this) != coroutineSingletons) {
                        nVar = nVarD;
                    }
                    return coroutineSingletons;
                }
                if (i10 == 1) {
                    androidx.compose.animation.core.n nVar2 = (androidx.compose.animation.core.n) this.f16154a;
                    Float f13 = (Float) this.f16156c;
                    ResultKt.n(obj);
                    nVar = nVar2;
                    f10 = f13;
                } else {
                    if (i10 != 2) {
                        if (i10 == 3) {
                            ResultKt.n(obj);
                            return Unit.f107790a;
                        }
                        if (i10 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Throwable th2 = (Throwable) this.f16156c;
                        ResultKt.n(obj);
                        throw th2;
                    }
                    ResultKt.n(obj);
                    objI = obj;
                    androidx.compose.animation.core.c cVar3 = this.f16157d.A;
                    Float f14 = new Float(0.0f);
                    this.f16155b = 3;
                }
                androidx.compose.animation.core.c cVar4 = this.f16157d.A;
                this.f16156c = null;
                this.f16154a = null;
                this.f16155b = 2;
                objI = androidx.compose.animation.core.c.i(cVar4, f10, nVar, null, null, this, 12, null);
                if (objI != coroutineSingletons) {
                    androidx.compose.animation.core.c cVar32 = this.f16157d.A;
                    Float f142 = new Float(0.0f);
                    this.f16155b = 3;
                }
                return coroutineSingletons;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(Float f10, Continuation<? super Unit> continuation) {
                return ((a) create(f10, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Float n(v4 v4Var) {
            if (v4.kc(v4Var) <= v4.jc(v4Var)) {
                return null;
            }
            int iUc = v4Var.uc();
            p4.f12320b.getClass();
            if (iUc != p4.b() || v4Var.xc()) {
                return Float.valueOf(v4.kc(v4Var) + v4Var.zc());
            }
            return null;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return v4.this.new c(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f16152a;
            if (i10 == 0) {
                ResultKt.n(obj);
                final v4 v4Var = v4.this;
                kotlinx.coroutines.flow.i iVarZ = t8.z(new Function0() { // from class: androidx.compose.foundation.w4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return v4.c.n(v4Var);
                    }
                });
                a aVar = new a(v4.this, null);
                this.f16152a = 1;
                if (kotlinx.coroutines.flow.k.A(iVarZ, aVar, this) == coroutineSingletons) {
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
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public /* synthetic */ v4(int i10, int i11, int i12, int i13, y4 y4Var, float f10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, i12, i13, y4Var, f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Ac(androidx.compose.ui.layout.t2 t2Var, t2.a aVar) {
        t2.a.F0(aVar, t2Var, 0, 0, 0.0f, null, 12, null);
        return Unit.f107790a;
    }

    private final void Bc() {
        kotlinx.coroutines.m2 m2Var = this.f16144w;
        if (m2Var != null) {
            m2.a.b(m2Var, null, 1, null);
        }
        if (Lb()) {
            this.f16144w = kotlinx.coroutines.k.f(Bb(), null, null, new b(m2Var, this, null), 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object Cc(Continuation<? super Unit> continuation) {
        if (this.f16137p <= 0) {
            return Unit.f107790a;
        }
        Object objH = kotlinx.coroutines.i.h(x2.f16185a, new c(null), continuation);
        return objH == CoroutineSingletons.COROUTINE_SUSPENDED ? objH : Unit.f107790a;
    }

    private final void Ec(int i10) {
        this.f16142u.o(i10);
    }

    private final void Fc(int i10) {
        this.f16141t.o(i10);
    }

    private final void Gc(boolean z10) {
        this.f16143v.setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int Ic(y4 y4Var, v4 v4Var) {
        return y4Var.a(androidx.compose.ui.node.k.v(v4Var), v4Var.f16141t.h(), v4Var.f16142u.h());
    }

    public static Unit hc(androidx.compose.ui.graphics.drawscope.c cVar, androidx.compose.ui.graphics.drawscope.f fVar) {
        cVar.d6();
        return Unit.f107790a;
    }

    public static final int jc(v4 v4Var) {
        return v4Var.f16142u.h();
    }

    public static final int kc(v4 v4Var) {
        return v4Var.f16141t.h();
    }

    private static final Unit tc(androidx.compose.ui.graphics.drawscope.c cVar, androidx.compose.ui.graphics.drawscope.f fVar) {
        cVar.d6();
        return Unit.f107790a;
    }

    private final int vc() {
        return this.f16142u.h();
    }

    private final int wc() {
        return this.f16141t.h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean xc() {
        return ((Boolean) this.f16143v.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int zc() {
        return ((Number) this.B.getValue()).intValue();
    }

    public final void Dc(int i10) {
        this.f16147z.setValue(p4.c(i10));
    }

    public final void Hc(@qd.l y4 y4Var) {
        this.f16146y.setValue(y4Var);
    }

    public final void Jc(int i10, int i11, int i12, int i13, @qd.l y4 y4Var, float f10) {
        Hc(y4Var);
        Dc(i11);
        if (this.f16137p == i10 && this.f16138q == i12 && this.f16139r == i13 && androidx.compose.ui.unit.i.l(this.f16140s, f10)) {
            return;
        }
        this.f16137p = i10;
        this.f16138q = i12;
        this.f16139r = i13;
        this.f16140s = f10;
        Bc();
    }

    @Override // androidx.compose.ui.g0.d
    public void Pb() {
        androidx.compose.ui.graphics.layer.c cVar = this.f16145x;
        androidx.compose.ui.graphics.f3 f3VarQ0 = androidx.compose.ui.node.k.A(this).q0();
        if (cVar != null) {
            f3VarQ0.c(cVar);
        }
        this.f16145x = f3VarQ0.b();
        Bc();
    }

    @Override // androidx.compose.ui.g0.d
    public void Qb() {
        kotlinx.coroutines.m2 m2Var = this.f16144w;
        if (m2Var != null) {
            m2.a.b(m2Var, null, 1, null);
        }
        this.f16144w = null;
        androidx.compose.ui.graphics.layer.c cVar = this.f16145x;
        if (cVar != null) {
            androidx.compose.ui.node.k.A(this).q0().c(cVar);
            this.f16145x = null;
        }
    }

    @Override // androidx.compose.ui.node.t
    public void S(@qd.l final androidx.compose.ui.graphics.drawscope.c cVar) {
        float fH;
        float fFloatValue;
        int iH;
        if (androidx.compose.ui.unit.i.f(this.f16140s, 0) > 0) {
            int i10 = a.f16148a[cVar.getLayoutDirection().ordinal()];
            if (i10 == 1) {
                fH = ((Number) this.A.v()).floatValue();
            } else {
                if (i10 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                fFloatValue = (-((Number) this.A.v()).floatValue()) + (this.f16141t.h() * 2) + zc();
                iH = this.f16142u.h();
                fH = fFloatValue - iH;
            }
        } else {
            int i11 = a.f16148a[cVar.getLayoutDirection().ordinal()];
            if (i11 == 1) {
                fH = (-((Number) this.A.v()).floatValue()) + this.f16141t.h() + zc();
            } else {
                if (i11 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                fFloatValue = ((Number) this.A.v()).floatValue() + this.f16141t.h();
                iH = this.f16142u.h();
                fH = fFloatValue - iH;
            }
        }
        boolean z10 = fH < ((float) this.f16141t.h());
        boolean z11 = ((float) this.f16142u.h()) + fH > ((float) (this.f16141t.h() + zc()));
        float fH2 = this.f16141t.h() + zc();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (cVar.e() & 4294967295L));
        androidx.compose.ui.graphics.layer.c cVar2 = this.f16145x;
        if (cVar2 != null) {
            cVar.M4(cVar2, (((long) this.f16141t.h()) << 32) | (((long) MathKt.L0(fIntBitsToFloat)) & 4294967295L), new Function1() { // from class: androidx.compose.foundation.s4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    cVar.d6();
                    return Unit.f107790a;
                }
            });
        }
        float fH3 = this.f16142u.h();
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (cVar.e() & 4294967295L));
        androidx.compose.ui.graphics.g2.f32486b.getClass();
        int i12 = androidx.compose.ui.graphics.g2.f32488d;
        androidx.compose.ui.graphics.drawscope.d dVarJ5 = cVar.j5();
        long jE = dVarJ5.e();
        dVarJ5.g().I();
        try {
            dVarJ5.j().b(0.0f, 0.0f, fH3, fIntBitsToFloat2, i12);
            float f10 = -fH;
            cVar.j5().j().c(f10, 0.0f);
            try {
                androidx.compose.ui.graphics.layer.c cVar3 = this.f16145x;
                if (cVar3 != null) {
                    if (z10) {
                        androidx.compose.ui.graphics.layer.e.a(cVar, cVar3);
                    }
                    if (z11) {
                        cVar.j5().j().c(fH2, 0.0f);
                        try {
                            androidx.compose.ui.graphics.layer.e.a(cVar, cVar3);
                            cVar.j5().j().c(-fH2, -0.0f);
                        } finally {
                        }
                    }
                } else {
                    if (z10) {
                        cVar.d6();
                    }
                    if (z11) {
                        cVar.j5().j().c(fH2, 0.0f);
                        try {
                            cVar.d6();
                            cVar.j5().j().c(-fH2, -0.0f);
                        } finally {
                        }
                    }
                }
                cVar.j5().j().c(-f10, -0.0f);
                androidx.compose.animation.f1.a(dVarJ5, jE);
            } catch (Throwable th) {
                cVar.j5().j().c(-f10, -0.0f);
                throw th;
            }
        } catch (Throwable th2) {
            androidx.compose.animation.f1.a(dVarJ5, jE);
            throw th2;
        }
    }

    @Override // androidx.compose.ui.node.g0
    public int Y(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        return 0;
    }

    @Override // androidx.compose.ui.node.g0
    public int b0(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        return a0Var.Y0(i10);
    }

    @Override // androidx.compose.ui.focus.m
    public void e0(@qd.l androidx.compose.ui.focus.v0 v0Var) {
        Gc(v0Var.c());
    }

    @Override // androidx.compose.ui.node.g0
    @qd.l
    public androidx.compose.ui.layout.g1 i(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l androidx.compose.ui.layout.e1 e1Var, long j10) {
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(androidx.compose.ui.unit.c.d(j10, 0, Integer.MAX_VALUE, 0, 0, 13, null));
        Ec(androidx.compose.ui.unit.d.i(j10, t2VarZ0.w1()));
        Fc(t2VarZ0.w1());
        return androidx.compose.ui.layout.h1.h8(h1Var, this.f16142u.h(), t2VarZ0.t1(), null, new Function1() { // from class: androidx.compose.foundation.t4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return v4.Ac(t2VarZ0, (t2.a) obj);
            }
        }, 4, null);
    }

    @Override // androidx.compose.ui.node.g0
    public int j0(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        return a0Var.r0(Integer.MAX_VALUE);
    }

    @Override // androidx.compose.ui.node.g0
    public int q0(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        return a0Var.K0(Integer.MAX_VALUE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int uc() {
        return ((p4) this.f16147z.getValue()).i();
    }

    @qd.l
    public final y4 yc() {
        return (y4) this.f16146y.getValue();
    }

    private v4(int i10, int i11, int i12, int i13, final y4 y4Var, float f10) {
        this.f16137p = i10;
        this.f16138q = i12;
        this.f16139r = i13;
        this.f16140s = f10;
        this.f16141t = b8.b(0);
        this.f16142u = b8.b(0);
        this.f16143v = y8.g(Boolean.FALSE, null, 2, null);
        this.f16146y = y8.g(y4Var, null, 2, null);
        this.f16147z = y8.g(p4.c(i11), null, 2, null);
        this.A = androidx.compose.animation.core.d.b(0.0f, 0.0f, 2, null);
        this.B = t8.e(new Function0() { // from class: androidx.compose.foundation.u4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(v4.Ic(y4Var, this));
            }
        });
    }
}