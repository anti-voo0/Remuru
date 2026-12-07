package androidx.compose.material.ripple;

import androidx.compose.animation.f1;
import androidx.compose.foundation.interaction.a;
import androidx.compose.foundation.interaction.c;
import androidx.compose.foundation.interaction.e;
import androidx.compose.ui.graphics.g2;
import androidx.compose.ui.graphics.h2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.r0;

/* JADX INFO: compiled from: Ripple.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0015\u001a\u00020\r*\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0019R \u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001cR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010$\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Landroidx/compose/material/ripple/z;", "", "", "bounded", "Lkotlin/Function0;", "Landroidx/compose/material/ripple/l;", "rippleAlpha", "<init>", "(ZLkotlin/jvm/functions/Function0;)V", "Landroidx/compose/foundation/interaction/g;", "interaction", "Lkotlinx/coroutines/r0;", "scope", "", "c", "(Landroidx/compose/foundation/interaction/g;Lkotlinx/coroutines/r0;)V", "Landroidx/compose/ui/graphics/drawscope/f;", "", "radius", "Landroidx/compose/ui/graphics/h2;", "color", "b", "(Landroidx/compose/ui/graphics/drawscope/f;FJ)V", "a", "Z", "Lkotlin/jvm/functions/Function0;", "Landroidx/compose/animation/core/c;", "Landroidx/compose/animation/core/r;", "Landroidx/compose/animation/core/c;", "animatedAlpha", "", "d", "Ljava/util/List;", "interactions", "e", "Landroidx/compose/foundation/interaction/g;", "currentInteraction", "material-ripple"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRipple.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Ripple.kt\nandroidx/compose/material/ripple/StateLayer\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,530:1\n225#2,8:531\n272#2,14:539\n*S KotlinDebug\n*F\n+ 1 Ripple.kt\nandroidx/compose/material/ripple/StateLayer\n*L\n497#1:531,8\n497#1:539,14\n*E\n"})
final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f19193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function0<l> f19194b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> f19195c = androidx.compose.animation.core.d.b(0.0f, 0.0f, 2, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final List<androidx.compose.foundation.interaction.g> f19196d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private androidx.compose.foundation.interaction.g f19197e;

    /* JADX INFO: compiled from: Ripple.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.material.ripple.StateLayer$handleInteraction$1", f = "Ripple.kt", i = {}, l = {g4.b.f96925h}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f19198a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f19200c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.n<Float> f19201d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(float f10, androidx.compose.animation.core.n<Float> nVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f19200c = f10;
            this.f19201d = nVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return z.this.new a(this.f19200c, this.f19201d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f19198a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.animation.core.c cVar = z.this.f19195c;
                Float f10 = new Float(this.f19200c);
                androidx.compose.animation.core.n<Float> nVar = this.f19201d;
                this.f19198a = 1;
                if (androidx.compose.animation.core.c.i(cVar, f10, nVar, null, null, this, 12, null) == coroutineSingletons) {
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
        public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Ripple.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.material.ripple.StateLayer$handleInteraction$2", f = "Ripple.kt", i = {}, l = {484}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f19202a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.n<Float> f19204c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(androidx.compose.animation.core.n<Float> nVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f19204c = nVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return z.this.new b(this.f19204c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f19202a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.animation.core.c cVar = z.this.f19195c;
                Float f10 = new Float(0.0f);
                androidx.compose.animation.core.n<Float> nVar = this.f19204c;
                this.f19202a = 1;
                if (androidx.compose.animation.core.c.i(cVar, f10, nVar, null, null, this, 12, null) == coroutineSingletons) {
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
        public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public z(boolean z10, @qd.l Function0<l> function0) {
        this.f19193a = z10;
        this.f19194b = function0;
    }

    public final void b(@qd.l androidx.compose.ui.graphics.drawscope.f fVar, float f10, long j10) {
        long j11;
        float fFloatValue = ((Number) this.f19195c.v()).floatValue();
        if (fFloatValue > 0.0f) {
            long jW = h2.w(j10, fFloatValue, 0.0f, 0.0f, 0.0f, 14, null);
            if (!this.f19193a) {
                androidx.compose.ui.graphics.drawscope.f.X5(fVar, jW, f10, 0L, 0.0f, null, null, 0, org.objectweb.asm.w.f117690k2, null);
                return;
            }
            float fT = o0.n.t(fVar.e());
            float fM = o0.n.m(fVar.e());
            g2.f32486b.getClass();
            int i10 = g2.f32488d;
            androidx.compose.ui.graphics.drawscope.d dVarJ5 = fVar.j5();
            long jE = dVarJ5.e();
            dVarJ5.g().I();
            try {
                dVarJ5.j().b(0.0f, 0.0f, fT, fM, i10);
                j11 = jE;
            } catch (Throwable th) {
                th = th;
                j11 = jE;
            }
            try {
                androidx.compose.ui.graphics.drawscope.f.X5(fVar, jW, f10, 0L, 0.0f, null, null, 0, org.objectweb.asm.w.f117690k2, null);
                f1.a(dVarJ5, j11);
            } catch (Throwable th2) {
                th = th2;
                f1.a(dVarJ5, j11);
                throw th;
            }
        }
    }

    public final void c(@qd.l androidx.compose.foundation.interaction.g gVar, @qd.l r0 r0Var) {
        if (gVar instanceof e.a) {
            this.f19196d.add(gVar);
        } else if (gVar instanceof e.b) {
            this.f19196d.remove(((e.b) gVar).a());
        } else if (gVar instanceof c.a) {
            this.f19196d.add(gVar);
        } else if (gVar instanceof c.b) {
            this.f19196d.remove(((c.b) gVar).a());
        } else if (gVar instanceof a.b) {
            this.f19196d.add(gVar);
        } else if (gVar instanceof a.c) {
            this.f19196d.remove(((a.c) gVar).a());
        } else if (!(gVar instanceof a.C0069a)) {
            return;
        } else {
            this.f19196d.remove(((a.C0069a) gVar).a());
        }
        androidx.compose.foundation.interaction.g gVar2 = (androidx.compose.foundation.interaction.g) CollectionsKt.A3(this.f19196d);
        if (Intrinsics.g(this.f19197e, gVar2)) {
            return;
        }
        if (gVar2 != null) {
            l lVarInvoke = this.f19194b.invoke();
            kotlinx.coroutines.k.f(r0Var, null, null, new a(gVar2 instanceof e.a ? lVarInvoke.c() : gVar2 instanceof c.a ? lVarInvoke.b() : gVar2 instanceof a.b ? lVarInvoke.a() : 0.0f, t.d(gVar2), null), 3, null);
        } else {
            kotlinx.coroutines.k.f(r0Var, null, null, new b(t.e(this.f19197e), null), 3, null);
        }
        this.f19197e = gVar2;
    }
}