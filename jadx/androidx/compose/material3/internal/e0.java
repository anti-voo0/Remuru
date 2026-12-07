package androidx.compose.material3.internal;

import androidx.compose.material3.ax;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.y8;
import androidx.compose.ui.graphics.j5;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: AnimatedShape.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0003\u0010\u0004\u001a%\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/material3/internal/f0;", "state", "Landroidx/compose/ui/graphics/j5;", "c", "(Landroidx/compose/material3/internal/f0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;", "Landroidx/compose/foundation/shape/n;", "currentShape", "Landroidx/compose/animation/core/z0;", "", "animationSpec", "b", "(Landroidx/compose/foundation/shape/n;Landroidx/compose/animation/core/z0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnimatedShape.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedShape.kt\nandroidx/compose/material3/internal/AnimatedShapeKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,148:1\n75#2:149\n1282#3,6:150\n1282#3,6:156\n1282#3,6:162\n1282#3,6:168\n1282#3,6:174\n*S KotlinDebug\n*F\n+ 1 AnimatedShape.kt\nandroidx/compose/material3/internal/AnimatedShapeKt\n*L\n91#1:149\n94#1:150,6\n134#1:156,6\n136#1:162,6\n138#1:168,6\n139#1:174,6\n*E\n"})
public final class e0 {

    /* JADX INFO: compiled from: AnimatedShape.kt */
    @Metadata(d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rR7\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"androidx/compose/material3/internal/e0$a", "Landroidx/compose/material3/ax;", "", "offset", "()F", "Lo0/n;", "size", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/graphics/y3;", "a", "(JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;)Landroidx/compose/ui/graphics/y3;", "Lkotlin/ranges/ClosedFloatingPointRange;", "<set-?>", "b", "Landroidx/compose/runtime/e5;", "()Lkotlin/ranges/ClosedFloatingPointRange;", "c", "(Lkotlin/ranges/ClosedFloatingPointRange;)V", "clampedRange", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAnimatedShape.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedShape.kt\nandroidx/compose/material3/internal/AnimatedShapeKt$rememberAnimatedShape$1$1\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,148:1\n85#2:149\n117#2,2:150\n61#3:152\n70#4:153\n22#5:154\n*S KotlinDebug\n*F\n+ 1 AnimatedShape.kt\nandroidx/compose/material3/internal/AnimatedShapeKt$rememberAnimatedShape$1$1\n*L\n96#1:149\n96#1:150,2\n115#1:152\n115#1:153\n115#1:154\n*E\n"})
    public static final class a implements ax {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final e5 f23184b = y8.g(RangesKt.e(0.0f, 1.0f), null, 2, null);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ f0 f23185c;

        a(f0 f0Var) {
            this.f23185c = f0Var;
        }

        @Override // androidx.compose.ui.graphics.j5
        public androidx.compose.ui.graphics.y3 a(long j10, androidx.compose.ui.unit.x xVar, androidx.compose.ui.unit.e eVar) {
            this.f23185c.o(j10);
            c(RangesKt.e(0.0f, Float.intBitsToFloat((int) (4294967295L & j10)) / 2));
            return androidx.compose.foundation.shape.o.b(((Number) RangesKt.N(Float.valueOf(f0.s(this.f23185c, 0L, null, 3, null)), b())).floatValue(), ((Number) RangesKt.N(Float.valueOf(f0.q(this.f23185c, 0L, null, 3, null)), b())).floatValue(), ((Number) RangesKt.N(Float.valueOf(f0.g(this.f23185c, 0L, null, 3, null)), b())).floatValue(), ((Number) RangesKt.N(Float.valueOf(f0.i(this.f23185c, 0L, null, 3, null)), b())).floatValue()).a(j10, xVar, eVar);
        }

        public final ClosedFloatingPointRange<Float> b() {
            return (ClosedFloatingPointRange) this.f23184b.getValue();
        }

        public final void c(ClosedFloatingPointRange<Float> closedFloatingPointRange) {
            this.f23184b.setValue(closedFloatingPointRange);
        }

        @Override // androidx.compose.material3.ax
        public float offset() {
            float f10 = 2;
            return (((((Number) RangesKt.N(Float.valueOf(f0.s(this.f23185c, 0L, null, 3, null)), b())).floatValue() + ((Number) RangesKt.N(Float.valueOf(f0.i(this.f23185c, 0L, null, 3, null)), b())).floatValue()) / f10) - ((((Number) RangesKt.N(Float.valueOf(f0.q(this.f23185c, 0L, null, 3, null)), b())).floatValue() + ((Number) RangesKt.N(Float.valueOf(f0.g(this.f23185c, 0L, null, 3, null)), b())).floatValue()) / f10)) * 0.11f;
        }
    }

    /* JADX INFO: compiled from: AnimatedShape.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.internal.AnimatedShapeKt$rememberAnimatedShape$3$1", f = "AnimatedShape.kt", i = {0}, l = {140}, m = "invokeSuspend", n = {"$this$LaunchedEffect"}, s = {"L$0"})
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f23186a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f23187b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f23188c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.channels.p<androidx.compose.foundation.shape.n> f23189d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ f0 f23190e;

        /* JADX INFO: compiled from: AnimatedShape.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.internal.AnimatedShapeKt$rememberAnimatedShape$3$1$1", f = "AnimatedShape.kt", i = {}, l = {org.objectweb.asm.w.C2}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f23191a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ f0 f23192b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ androidx.compose.foundation.shape.n f23193c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(f0 f0Var, androidx.compose.foundation.shape.n nVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f23192b = f0Var;
                this.f23193c = nVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f23192b, this.f23193c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f23191a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    f0 f0Var = this.f23192b;
                    androidx.compose.foundation.shape.n nVar = this.f23193c;
                    this.f23191a = 1;
                    if (f0Var.e(nVar, this) == coroutineSingletons) {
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
                return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(kotlinx.coroutines.channels.p<androidx.compose.foundation.shape.n> pVar, f0 f0Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f23189d = pVar;
            this.f23190e = f0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f23189d, this.f23190e, continuation);
            bVar.f23188c = obj;
            return bVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0037 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0040  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0065  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0035 -> B:12:0x0038). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.channels.r<androidx.compose.foundation.shape.n> it;
            kotlinx.coroutines.r0 r0Var;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f23187b;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.r0 r0Var2 = (kotlinx.coroutines.r0) this.f23188c;
                it = this.f23189d.iterator();
                r0Var = r0Var2;
                this.f23188c = r0Var;
                this.f23186a = it;
                this.f23187b = 1;
                obj = it.c(this);
                if (obj == coroutineSingletons) {
                }
                if (((Boolean) obj).booleanValue()) {
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (kotlinx.coroutines.channels.r) this.f23186a;
                r0Var = (kotlinx.coroutines.r0) this.f23188c;
                ResultKt.n(obj);
                if (((Boolean) obj).booleanValue()) {
                    androidx.compose.foundation.shape.n next = it.next();
                    androidx.compose.foundation.shape.n nVar = (androidx.compose.foundation.shape.n) kotlinx.coroutines.channels.t.h(this.f23189d.B());
                    if (nVar != null) {
                        next = nVar;
                    }
                    kotlinx.coroutines.k.f(r0Var, null, null, new a(this.f23190e, next, null), 3, null);
                    this.f23188c = r0Var;
                    this.f23186a = it;
                    this.f23187b = 1;
                    obj = it.c(this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    if (((Boolean) obj).booleanValue()) {
                        return Unit.f107790a;
                    }
                }
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public static Unit a(kotlinx.coroutines.channels.p pVar, androidx.compose.foundation.shape.n nVar) {
        pVar.n(nVar);
        return Unit.f107790a;
    }

    @qd.l
    @androidx.compose.runtime.q
    public static final j5 b(@qd.l final androidx.compose.foundation.shape.n nVar, @qd.l androidx.compose.animation.core.z0<Float> z0Var, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-288714613, i10, -1, "androidx.compose.material3.internal.rememberAnimatedShape (AnimatedShape.kt:131)");
        }
        boolean zM = h0Var.M(z0Var);
        Object objR0 = h0Var.r0();
        if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new f0(nVar, z0Var);
            h0Var.h0(objR0);
        }
        f0 f0Var = (f0) objR0;
        Object objR02 = h0Var.r0();
        h0.a aVar = androidx.compose.runtime.h0.f30440a;
        if (objR02 == aVar.a()) {
            objR02 = kotlinx.coroutines.channels.s.d(-1, null, null, 6, null);
            h0Var.h0(objR02);
        }
        final kotlinx.coroutines.channels.p pVar = (kotlinx.coroutines.channels.p) objR02;
        boolean zT0 = ((((i10 & 14) ^ 6) > 4 && h0Var.M(nVar)) || (i10 & 6) == 4) | h0Var.t0(pVar);
        Object objR03 = h0Var.r0();
        if (zT0 || objR03 == aVar.a()) {
            objR03 = new Function0() { // from class: androidx.compose.material3.internal.d0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    pVar.n(nVar);
                    return Unit.f107790a;
                }
            };
            h0Var.h0(objR03);
        }
        androidx.compose.runtime.y1.m((Function0) objR03, h0Var, 0);
        boolean zT02 = h0Var.t0(pVar) | h0Var.M(f0Var);
        Object objR04 = h0Var.r0();
        if (zT02 || objR04 == aVar.a()) {
            objR04 = new b(pVar, f0Var, null);
            h0Var.h0(objR04);
        }
        androidx.compose.runtime.y1.h(f0Var, pVar, (Function2) objR04, h0Var, 0);
        j5 j5VarC = c(f0Var, h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j5VarC;
    }

    @androidx.compose.runtime.q
    private static final j5 c(f0 f0Var, androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1383367813, i10, -1, "androidx.compose.material3.internal.rememberAnimatedShape (AnimatedShape.kt:89)");
        }
        androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0Var.f0(androidx.compose.ui.platform.o1.m());
        f0Var.n(eVar);
        boolean zM = ((((i10 & 14) ^ 6) > 4 && h0Var.M(f0Var)) || (i10 & 6) == 4) | h0Var.M(eVar);
        Object objR0 = h0Var.r0();
        if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new a(f0Var);
            h0Var.h0(objR0);
        }
        a aVar = (a) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return aVar;
    }

    private static final Unit d(kotlinx.coroutines.channels.p pVar, androidx.compose.foundation.shape.n nVar) {
        pVar.n(nVar);
        return Unit.f107790a;
    }
}