package androidx.compose.material;

import androidx.compose.foundation.interaction.c;
import androidx.compose.foundation.interaction.e;
import androidx.compose.foundation.interaction.l;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Button.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.a9
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0017¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0011¨\u0006\u0016"}, d2 = {"Landroidx/compose/material/f7;", "Landroidx/compose/material/u4;", "Landroidx/compose/ui/unit/i;", "defaultElevation", "pressedElevation", "disabledElevation", "hoveredElevation", "focusedElevation", "<init>", "(FFFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "enabled", "Landroidx/compose/foundation/interaction/h;", "interactionSource", "Landroidx/compose/runtime/d9;", "a", "(ZLandroidx/compose/foundation/interaction/h;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "F", "b", "c", "d", "e", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Button.kt\nandroidx/compose/material/DefaultButtonElevation\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,613:1\n1047#2,6:614\n1047#2,6:620\n1047#2,6:626\n1047#2,6:632\n*S KotlinDebug\n*F\n+ 1 Button.kt\nandroidx/compose/material/DefaultButtonElevation\n*L\n502#1:614,6\n503#1:620,6\n545#1:626,6\n547#1:632,6\n*E\n"})
final class f7 implements u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f17061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f17062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f17063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f17064d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f17065e;

    /* JADX INFO: compiled from: Button.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.material.DefaultButtonElevation$elevation$1$1", f = "Button.kt", i = {}, l = {504}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f17066a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.h f17067b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ SnapshotStateList<androidx.compose.foundation.interaction.g> f17068c;

        /* JADX INFO: renamed from: androidx.compose.material.f7$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Button.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class C0137a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ SnapshotStateList<androidx.compose.foundation.interaction.g> f17069a;

            C0137a(SnapshotStateList<androidx.compose.foundation.interaction.g> snapshotStateList) {
                this.f17069a = snapshotStateList;
            }

            @Override // kotlinx.coroutines.flow.j
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(androidx.compose.foundation.interaction.g gVar, Continuation<? super Unit> continuation) {
                if (gVar instanceof e.a) {
                    this.f17069a.add(gVar);
                } else if (gVar instanceof e.b) {
                    this.f17069a.remove(((e.b) gVar).a());
                } else if (gVar instanceof c.a) {
                    this.f17069a.add(gVar);
                } else if (gVar instanceof c.b) {
                    this.f17069a.remove(((c.b) gVar).a());
                } else if (gVar instanceof l.b) {
                    this.f17069a.add(gVar);
                } else if (gVar instanceof l.c) {
                    this.f17069a.remove(((l.c) gVar).a());
                } else if (gVar instanceof l.a) {
                    this.f17069a.remove(((l.a) gVar).a());
                }
                return Unit.f107790a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(androidx.compose.foundation.interaction.h hVar, SnapshotStateList<androidx.compose.foundation.interaction.g> snapshotStateList, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f17067b = hVar;
            this.f17068c = snapshotStateList;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f17067b, this.f17068c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f17066a;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.flow.i iVarC = this.f17067b.c();
                C0137a c0137a = new C0137a(this.f17068c);
                this.f17066a = 1;
                if (iVarC.collect(c0137a, this) == coroutineSingletons) {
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

    /* JADX INFO: compiled from: Button.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.material.DefaultButtonElevation$elevation$2$1", f = "Button.kt", i = {}, l = {551, 560}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f17070a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.c<androidx.compose.ui.unit.i, androidx.compose.animation.core.r> f17071b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f17072c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f17073d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ f7 f17074e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.g f17075f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(androidx.compose.animation.core.c<androidx.compose.ui.unit.i, androidx.compose.animation.core.r> cVar, float f10, boolean z10, f7 f7Var, androidx.compose.foundation.interaction.g gVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f17071b = cVar;
            this.f17072c = f10;
            this.f17073d = z10;
            this.f17074e = f7Var;
            this.f17075f = gVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f17071b, this.f17072c, this.f17073d, this.f17074e, this.f17075f, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0043, code lost:
        
            if (r7.C(r1, r6) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x009e, code lost:
        
            if (androidx.compose.material.ba.d(r7, r1, r3, r4, r6) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x00a0, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f17070a;
            if (i10 == 0) {
                ResultKt.n(obj);
                if (!androidx.compose.ui.unit.i.l(((androidx.compose.ui.unit.i) this.f17071b.s()).u(), this.f17072c)) {
                    if (this.f17073d) {
                        float fU = ((androidx.compose.ui.unit.i) this.f17071b.s()).u();
                        androidx.compose.foundation.interaction.g aVar = null;
                        if (androidx.compose.ui.unit.i.l(fU, this.f17074e.f17062b)) {
                            o0.g.f114490b.getClass();
                            aVar = new l.b(o0.g.f114491c, null);
                        } else if (androidx.compose.ui.unit.i.l(fU, this.f17074e.f17064d)) {
                            aVar = new e.a();
                        } else if (androidx.compose.ui.unit.i.l(fU, this.f17074e.f17065e)) {
                            aVar = new c.a();
                        }
                        androidx.compose.animation.core.c<androidx.compose.ui.unit.i, androidx.compose.animation.core.r> cVar = this.f17071b;
                        float f10 = this.f17072c;
                        androidx.compose.foundation.interaction.g gVar = this.f17075f;
                        this.f17070a = 2;
                    } else {
                        androidx.compose.animation.core.c<androidx.compose.ui.unit.i, androidx.compose.animation.core.r> cVar2 = this.f17071b;
                        androidx.compose.ui.unit.i iVarD = androidx.compose.ui.unit.i.d(this.f17072c);
                        this.f17070a = 1;
                    }
                }
            } else {
                if (i10 != 1 && i10 != 2) {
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

    public /* synthetic */ f7(float f10, float f11, float f12, float f13, float f14, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, f12, f13, f14);
    }

    @Override // androidx.compose.material.u4
    @androidx.compose.runtime.internal.k0(endOffset = 23602, key = -1588756907, startOffset = 20838)
    @qd.l
    @androidx.compose.runtime.q
    public androidx.compose.runtime.d9<androidx.compose.ui.unit.i> a(boolean z10, @qd.l androidx.compose.foundation.interaction.h hVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        androidx.compose.animation.core.c cVar;
        h0Var.N(-1588756907);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1588756907, i10, -1, "androidx.compose.material.DefaultButtonElevation.elevation (Button.kt:500)");
        }
        Object objR0 = h0Var.r0();
        h0.a aVar = androidx.compose.runtime.h0.f30440a;
        if (objR0 == aVar.a()) {
            objR0 = new SnapshotStateList();
            h0Var.h0(objR0);
        }
        SnapshotStateList snapshotStateList = (SnapshotStateList) objR0;
        boolean z11 = true;
        boolean z12 = (((i10 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.M(hVar)) || (i10 & 48) == 32;
        Object objR02 = h0Var.r0();
        if (z12 || objR02 == aVar.a()) {
            objR02 = new a(hVar, snapshotStateList, null);
            h0Var.h0(objR02);
        }
        androidx.compose.runtime.y1.i(hVar, (Function2) objR02, h0Var, (i10 >> 3) & 14);
        androidx.compose.foundation.interaction.g gVar = (androidx.compose.foundation.interaction.g) CollectionsKt.A3(snapshotStateList);
        float f10 = !z10 ? this.f17063c : gVar instanceof l.b ? this.f17062b : gVar instanceof e.a ? this.f17064d : gVar instanceof c.a ? this.f17065e : this.f17061a;
        Object objR03 = h0Var.r0();
        if (objR03 == aVar.a()) {
            Object cVar2 = new androidx.compose.animation.core.c(androidx.compose.ui.unit.i.d(f10), androidx.compose.animation.core.v4.L(androidx.compose.ui.unit.i.f37235b), null, null, 12, null);
            h0Var.h0(cVar2);
            objR03 = cVar2;
        }
        androidx.compose.animation.core.c cVar3 = (androidx.compose.animation.core.c) objR03;
        androidx.compose.ui.unit.i iVarD = androidx.compose.ui.unit.i.d(f10);
        boolean zT0 = h0Var.t0(cVar3) | h0Var.R(f10) | ((((i10 & 14) ^ 6) > 4 && h0Var.P(z10)) || (i10 & 6) == 4);
        if ((((i10 & 896) ^ androidx.media3.exoplayer.i5.R0) <= 256 || !h0Var.M(this)) && (i10 & androidx.media3.exoplayer.i5.R0) != 256) {
            z11 = false;
        }
        boolean zT02 = zT0 | z11 | h0Var.t0(gVar);
        Object objR04 = h0Var.r0();
        if (zT02 || objR04 == aVar.a()) {
            cVar = cVar3;
            Object bVar = new b(cVar, f10, z10, this, gVar, null);
            h0Var.h0(bVar);
            objR04 = bVar;
        } else {
            cVar = cVar3;
        }
        androidx.compose.runtime.y1.i(iVarD, (Function2) objR04, h0Var, 0);
        androidx.compose.runtime.d9<androidx.compose.ui.unit.i> d9VarJ = cVar.j();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return d9VarJ;
    }

    private f7(float f10, float f11, float f12, float f13, float f14) {
        this.f17061a = f10;
        this.f17062b = f11;
        this.f17063c = f12;
        this.f17064d = f13;
        this.f17065e = f14;
    }
}