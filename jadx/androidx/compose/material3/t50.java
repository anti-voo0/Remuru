package androidx.compose.material3;

import androidx.compose.foundation.interaction.l;
import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Switch.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B%\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0015\u001a\u00020\u0014*\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u000eR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R(\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0016\u0010+\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010\u001fR$\u00100\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020-\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R$\u00102\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020-\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010/R\u0016\u00105\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00107\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00104R\u0014\u00109\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u0010!¨\u0006:"}, d2 = {"Landroidx/compose/material3/t50;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/g0;", "Landroidx/compose/foundation/interaction/h;", "interactionSource", "", "checked", "Landroidx/compose/animation/core/z0;", "", "animationSpec", "<init>", "(Landroidx/compose/foundation/interaction/h;ZLandroidx/compose/animation/core/z0;)V", "", "Pb", "()V", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "sc", "p", "Landroidx/compose/foundation/interaction/h;", "nc", "()Landroidx/compose/foundation/interaction/h;", "rc", "(Landroidx/compose/foundation/interaction/h;)V", "q", "Z", "mc", "()Z", "qc", "(Z)V", "r", "Landroidx/compose/animation/core/z0;", "lc", "()Landroidx/compose/animation/core/z0;", "pc", "(Landroidx/compose/animation/core/z0;)V", "s", "isPressed", "Landroidx/compose/animation/core/c;", "Landroidx/compose/animation/core/r;", "t", "Landroidx/compose/animation/core/c;", "offsetAnim", "u", "sizeAnim", "v", "F", "initialOffset", "w", "initialSize", "Ib", "shouldAutoInvalidate", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSwitch.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Switch.kt\nandroidx/compose/material3/ThumbNode\n+ 2 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,631:1\n52#2,7:632\n52#2:639\n*S KotlinDebug\n*F\n+ 1 Switch.kt\nandroidx/compose/material3/ThumbNode\n*L\n258#1:632,7\n260#1:639\n*E\n"})
final class t50 extends g0.d implements androidx.compose.ui.node.g0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private androidx.compose.foundation.interaction.h f27441p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f27442q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private androidx.compose.animation.core.z0<Float> f27443r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f27444s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.m
    private androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> f27445t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.m
    private androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> f27446u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f27447v = Float.NaN;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f27448w = Float.NaN;

    /* JADX INFO: compiled from: Switch.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.ThumbNode$measure$1", f = "Switch.kt", i = {}, l = {272}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f27449a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f27451c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(float f10, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f27451c = f10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return t50.this.new a(this.f27451c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f27449a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.animation.core.c cVar = t50.this.f27446u;
                if (cVar != null) {
                    Float f10 = new Float(this.f27451c);
                    androidx.compose.animation.core.z0<Float> z0VarLc = t50.this.f27444s ? s20.f26949f : t50.this.lc();
                    this.f27449a = 1;
                    obj = androidx.compose.animation.core.c.i(cVar, f10, z0VarLc, null, null, this, 12, null);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                return Unit.f107790a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Switch.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.ThumbNode$measure$2", f = "Switch.kt", i = {}, l = {278}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f27452a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f27454c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(float f10, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f27454c = f10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return t50.this.new b(this.f27454c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f27452a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.animation.core.c cVar = t50.this.f27445t;
                if (cVar != null) {
                    Float f10 = new Float(this.f27454c);
                    androidx.compose.animation.core.z0<Float> z0VarLc = t50.this.f27444s ? s20.f26949f : t50.this.lc();
                    this.f27452a = 1;
                    obj = androidx.compose.animation.core.c.i(cVar, f10, z0VarLc, null, null, this, 12, null);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                return Unit.f107790a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Switch.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.ThumbNode$onAttach$1", f = "Switch.kt", i = {}, l = {227}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f27455a;

        /* JADX INFO: compiled from: Switch.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Ref.IntRef f27457a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ t50 f27458b;

            a(Ref.IntRef intRef, t50 t50Var) {
                this.f27457a = intRef;
                this.f27458b = t50Var;
            }

            @Override // kotlinx.coroutines.flow.j
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(androidx.compose.foundation.interaction.g gVar, Continuation<? super Unit> continuation) {
                if (gVar instanceof l.b) {
                    this.f27457a.f108334a++;
                } else if (gVar instanceof l.c) {
                    Ref.IntRef intRef = this.f27457a;
                    intRef.f108334a--;
                } else if (gVar instanceof l.a) {
                    Ref.IntRef intRef2 = this.f27457a;
                    intRef2.f108334a--;
                }
                boolean z10 = this.f27457a.f108334a > 0;
                if (this.f27458b.f27444s != z10) {
                    this.f27458b.f27444s = z10;
                    androidx.compose.ui.node.j0.b(this.f27458b);
                }
                return Unit.f107790a;
            }
        }

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return t50.this.new c(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f27455a;
            if (i10 == 0) {
                ResultKt.n(obj);
                Ref.IntRef intRef = new Ref.IntRef();
                kotlinx.coroutines.flow.i iVarC = t50.this.nc().c();
                a aVar = new a(intRef, t50.this);
                this.f27455a = 1;
                if (iVarC.collect(aVar, this) == coroutineSingletons) {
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
            return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public t50(@qd.l androidx.compose.foundation.interaction.h hVar, boolean z10, @qd.l androidx.compose.animation.core.z0<Float> z0Var) {
        this.f27441p = hVar;
        this.f27442q = z10;
        this.f27443r = z0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit oc(androidx.compose.ui.layout.t2 t2Var, t50 t50Var, float f10, t2.a aVar) {
        androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar = t50Var.f27445t;
        t2.a.e0(aVar, t2Var, cVar != null ? (int) ((Number) cVar.v()).floatValue() : (int) f10, 0, 0.0f, 4, null);
        return Unit.f107790a;
    }

    @Override // androidx.compose.ui.g0.d
    public boolean Ib() {
        return false;
    }

    @Override // androidx.compose.ui.g0.d
    public void Pb() {
        kotlinx.coroutines.k.f(Bb(), null, null, new c(null), 3, null);
    }

    @Override // androidx.compose.ui.node.g0
    @qd.l
    public androidx.compose.ui.layout.g1 i(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l androidx.compose.ui.layout.e1 e1Var, long j10) {
        float fVa = h1Var.va(this.f27444s ? c0.y2.f68405a.r() : ((e1Var.r0(androidx.compose.ui.unit.c.p(j10)) != 0 && e1Var.Y0(androidx.compose.ui.unit.c.o(j10)) != 0) || this.f27442q) ? s20.k() : s20.l());
        androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar = this.f27446u;
        int iFloatValue = (int) (cVar != null ? ((Number) cVar.v()).floatValue() : fVa);
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(androidx.compose.ui.unit.c.f37204b.c(iFloatValue, iFloatValue));
        final float fVa2 = h1Var.va((s20.f26947d - h1Var.K4(fVa)) / 2.0f);
        float fVa3 = h1Var.va((s20.f26946c - s20.k()) - s20.f26948e);
        boolean z10 = this.f27444s;
        if (z10 && this.f27442q) {
            fVa2 = fVa3 - h1Var.va(c0.y2.f68405a.K());
        } else if (z10 && !this.f27442q) {
            fVa2 = h1Var.va(c0.y2.f68405a.K());
        } else if (this.f27442q) {
            fVa2 = fVa3;
        }
        androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar2 = this.f27446u;
        if (!Intrinsics.e(cVar2 != null ? (Float) cVar2.s() : null, fVa)) {
            kotlinx.coroutines.k.f(Bb(), null, null, new a(fVa, null), 3, null);
        }
        androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar3 = this.f27445t;
        if (!Intrinsics.e(cVar3 != null ? (Float) cVar3.s() : null, fVa2)) {
            kotlinx.coroutines.k.f(Bb(), null, null, new b(fVa2, null), 3, null);
        }
        if (Float.isNaN(this.f27448w) && Float.isNaN(this.f27447v)) {
            this.f27448w = fVa;
            this.f27447v = fVa2;
        }
        return androidx.compose.ui.layout.h1.h8(h1Var, iFloatValue, iFloatValue, null, new Function1() { // from class: androidx.compose.material3.s50
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return t50.oc(t2VarZ0, this, fVa2, (t2.a) obj);
            }
        }, 4, null);
    }

    @qd.l
    public final androidx.compose.animation.core.z0<Float> lc() {
        return this.f27443r;
    }

    public final boolean mc() {
        return this.f27442q;
    }

    @qd.l
    public final androidx.compose.foundation.interaction.h nc() {
        return this.f27441p;
    }

    public final void pc(@qd.l androidx.compose.animation.core.z0<Float> z0Var) {
        this.f27443r = z0Var;
    }

    public final void qc(boolean z10) {
        this.f27442q = z10;
    }

    public final void rc(@qd.l androidx.compose.foundation.interaction.h hVar) {
        this.f27441p = hVar;
    }

    public final void sc() {
        if (this.f27446u == null && !Float.isNaN(this.f27448w)) {
            this.f27446u = androidx.compose.animation.core.d.b(this.f27448w, 0.0f, 2, null);
        }
        if (this.f27445t != null || Float.isNaN(this.f27447v)) {
            return;
        }
        this.f27445t = androidx.compose.animation.core.d.b(this.f27447v, 0.0f, 2, null);
    }
}