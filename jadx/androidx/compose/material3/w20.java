package androidx.compose.material3;

import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TabRow.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B9\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0016\u001a\u00020\u0015*\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R.\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R(\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R$\u00104\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u000201\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R$\u00106\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u000201\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00103R\u0018\u00109\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010;\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00108¨\u0006<"}, d2 = {"Landroidx/compose/material3/w20;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/g0;", "Landroidx/compose/runtime/d9;", "", "Landroidx/compose/material3/f30;", "tabPositionsState", "", "selectedTabIndex", "", "followContentSize", "Landroidx/compose/animation/core/z0;", "Landroidx/compose/ui/unit/i;", "animationSpec", "<init>", "(Landroidx/compose/runtime/d9;IZLandroidx/compose/animation/core/z0;)V", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "p", "Landroidx/compose/runtime/d9;", "lc", "()Landroidx/compose/runtime/d9;", "rc", "(Landroidx/compose/runtime/d9;)V", "q", "I", "kc", "()I", "qc", "(I)V", "r", "Z", "jc", "()Z", "pc", "(Z)V", "s", "Landroidx/compose/animation/core/z0;", "ic", "()Landroidx/compose/animation/core/z0;", "oc", "(Landroidx/compose/animation/core/z0;)V", "Landroidx/compose/animation/core/c;", "Landroidx/compose/animation/core/r;", "t", "Landroidx/compose/animation/core/c;", "offsetAnimatable", "u", "widthAnimatable", "v", "Landroidx/compose/ui/unit/i;", "initialOffset", "w", "initialWidth", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nTabRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabRow.kt\nandroidx/compose/material3/TabIndicatorOffsetNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,1427:1\n1#2:1428\n55#3:1429\n*S KotlinDebug\n*F\n+ 1 TabRow.kt\nandroidx/compose/material3/TabIndicatorOffsetNode\n*L\n741#1:1429\n*E\n"})
public final class w20 extends g0.d implements androidx.compose.ui.node.g0 {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f28340x = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private androidx.compose.runtime.d9<? extends List<f30>> f28341p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f28342q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f28343r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private androidx.compose.animation.core.z0<androidx.compose.ui.unit.i> f28344s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.m
    private androidx.compose.animation.core.c<androidx.compose.ui.unit.i, androidx.compose.animation.core.r> f28345t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.m
    private androidx.compose.animation.core.c<androidx.compose.ui.unit.i, androidx.compose.animation.core.r> f28346u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.unit.i f28347v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.unit.i f28348w;

    /* JADX INFO: compiled from: TabRow.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.TabIndicatorOffsetNode$measure$2", f = "TabRow.kt", i = {}, l = {715}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f28349a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.c<androidx.compose.ui.unit.i, androidx.compose.animation.core.r> f28350b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f28351c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ w20 f28352d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(androidx.compose.animation.core.c<androidx.compose.ui.unit.i, androidx.compose.animation.core.r> cVar, float f10, w20 w20Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f28350b = cVar;
            this.f28351c = f10;
            this.f28352d = w20Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f28350b, this.f28351c, this.f28352d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f28349a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.animation.core.c<androidx.compose.ui.unit.i, androidx.compose.animation.core.r> cVar = this.f28350b;
                androidx.compose.ui.unit.i iVarD = androidx.compose.ui.unit.i.d(this.f28351c);
                androidx.compose.animation.core.z0<androidx.compose.ui.unit.i> z0VarIc = this.f28352d.ic();
                this.f28349a = 1;
                if (androidx.compose.animation.core.c.i(cVar, iVarD, z0VarIc, null, null, this, 12, null) == coroutineSingletons) {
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

    /* JADX INFO: compiled from: TabRow.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.TabIndicatorOffsetNode$measure$3", f = "TabRow.kt", i = {}, l = {731}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f28353a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.c<androidx.compose.ui.unit.i, androidx.compose.animation.core.r> f28354b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f28355c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ w20 f28356d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(androidx.compose.animation.core.c<androidx.compose.ui.unit.i, androidx.compose.animation.core.r> cVar, float f10, w20 w20Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f28354b = cVar;
            this.f28355c = f10;
            this.f28356d = w20Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f28354b, this.f28355c, this.f28356d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f28353a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.animation.core.c<androidx.compose.ui.unit.i, androidx.compose.animation.core.r> cVar = this.f28354b;
                androidx.compose.ui.unit.i iVarD = androidx.compose.ui.unit.i.d(this.f28355c);
                androidx.compose.animation.core.z0<androidx.compose.ui.unit.i> z0VarIc = this.f28356d.ic();
                this.f28353a = 1;
                if (androidx.compose.animation.core.c.i(cVar, iVarD, z0VarIc, null, null, this, 12, null) == coroutineSingletons) {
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
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public w20(@qd.l androidx.compose.runtime.d9<? extends List<f30>> d9Var, int i10, boolean z10, @qd.l androidx.compose.animation.core.z0<androidx.compose.ui.unit.i> z0Var) {
        this.f28341p = d9Var;
        this.f28342q = i10;
        this.f28343r = z10;
        this.f28344s = z0Var;
    }

    public static Unit gc(t2.a aVar) {
        return Unit.f107790a;
    }

    private static final Unit mc(t2.a aVar) {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit nc(androidx.compose.ui.layout.t2 t2Var, androidx.compose.ui.layout.h1 h1Var, float f10, t2.a aVar) {
        t2.a.P(aVar, t2Var, h1Var.f8(f10), 0, 0.0f, 4, null);
        return Unit.f107790a;
    }

    @Override // androidx.compose.ui.node.g0
    @qd.l
    public androidx.compose.ui.layout.g1 i(@qd.l final androidx.compose.ui.layout.h1 h1Var, @qd.l androidx.compose.ui.layout.e1 e1Var, long j10) {
        if (this.f28341p.getValue().isEmpty()) {
            return androidx.compose.ui.layout.h1.h8(h1Var, 0, 0, null, new u20(), 4, null);
        }
        float fA = this.f28343r ? this.f28341p.getValue().get(this.f28342q).a() : this.f28341p.getValue().get(this.f28342q).d();
        androidx.compose.ui.unit.i iVar = this.f28348w;
        if (iVar != null) {
            androidx.compose.animation.core.c<androidx.compose.ui.unit.i, androidx.compose.animation.core.r> cVar = this.f28346u;
            if (cVar == null) {
                cVar = new androidx.compose.animation.core.c<>(iVar, androidx.compose.animation.core.v4.L(androidx.compose.ui.unit.i.f37235b), null, null, 12, null);
                this.f28346u = cVar;
            }
            if (!androidx.compose.ui.unit.i.l(fA, ((androidx.compose.ui.unit.i) cVar.s()).u())) {
                kotlinx.coroutines.k.f(Bb(), null, null, new a(cVar, fA, this, null), 3, null);
            }
        } else {
            this.f28348w = androidx.compose.ui.unit.i.d(fA);
        }
        final float fB = this.f28341p.getValue().get(this.f28342q).b();
        androidx.compose.ui.unit.i iVar2 = this.f28347v;
        if (iVar2 != null) {
            androidx.compose.animation.core.c<androidx.compose.ui.unit.i, androidx.compose.animation.core.r> cVar2 = this.f28345t;
            if (cVar2 == null) {
                androidx.compose.animation.core.c<androidx.compose.ui.unit.i, androidx.compose.animation.core.r> cVar3 = new androidx.compose.animation.core.c<>(iVar2, androidx.compose.animation.core.v4.L(androidx.compose.ui.unit.i.f37235b), null, null, 12, null);
                this.f28345t = cVar3;
                cVar2 = cVar3;
            }
            if (!androidx.compose.ui.unit.i.l(fB, ((androidx.compose.ui.unit.i) cVar2.s()).u())) {
                kotlinx.coroutines.k.f(Bb(), null, null, new b(cVar2, fB, this, null), 3, null);
            }
        } else {
            this.f28347v = androidx.compose.ui.unit.i.d(fB);
        }
        if (h1Var.getLayoutDirection() == androidx.compose.ui.unit.x.Ltr) {
            androidx.compose.animation.core.c<androidx.compose.ui.unit.i, androidx.compose.animation.core.r> cVar4 = this.f28345t;
            if (cVar4 != null) {
                fB = ((androidx.compose.ui.unit.i) cVar4.v()).u();
            }
        } else {
            androidx.compose.animation.core.c<androidx.compose.ui.unit.i, androidx.compose.animation.core.r> cVar5 = this.f28345t;
            if (cVar5 != null) {
                fB = ((androidx.compose.ui.unit.i) cVar5.v()).u();
            }
            fB = -fB;
        }
        androidx.compose.animation.core.c<androidx.compose.ui.unit.i, androidx.compose.animation.core.r> cVar6 = this.f28346u;
        if (cVar6 != null) {
            fA = ((androidx.compose.ui.unit.i) cVar6.v()).u();
        }
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(androidx.compose.ui.unit.c.d(j10, h1Var.f8(fA), h1Var.f8(fA), 0, 0, 12, null));
        return androidx.compose.ui.layout.h1.h8(h1Var, t2VarZ0.w1(), t2VarZ0.t1(), null, new Function1() { // from class: androidx.compose.material3.v20
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return w20.nc(t2VarZ0, h1Var, fB, (t2.a) obj);
            }
        }, 4, null);
    }

    @qd.l
    public final androidx.compose.animation.core.z0<androidx.compose.ui.unit.i> ic() {
        return this.f28344s;
    }

    public final boolean jc() {
        return this.f28343r;
    }

    public final int kc() {
        return this.f28342q;
    }

    @qd.l
    public final androidx.compose.runtime.d9<List<f30>> lc() {
        return this.f28341p;
    }

    public final void oc(@qd.l androidx.compose.animation.core.z0<androidx.compose.ui.unit.i> z0Var) {
        this.f28344s = z0Var;
    }

    public final void pc(boolean z10) {
        this.f28343r = z10;
    }

    public final void qc(int i10) {
        this.f28342q = i10;
    }

    public final void rc(@qd.l androidx.compose.runtime.d9<? extends List<f30>> d9Var) {
        this.f28341p = d9Var;
    }
}