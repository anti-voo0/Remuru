package androidx.compose.material3;

import androidx.compose.foundation.interaction.a;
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

/* JADX INFO: compiled from: Chip.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ%\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u0012\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001a\u001a\u0004\b\u001f\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b!\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001a\u001a\u0004\b#\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001a\u001a\u0004\b$\u0010\u001c¨\u0006'²\u0006\u0010\u0010&\u001a\u0004\u0018\u00010%8\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/material3/f5;", "", "Landroidx/compose/ui/unit/i;", "elevation", "pressedElevation", "focusedElevation", "hoveredElevation", "draggedElevation", "disabledElevation", "<init>", "(FFFFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "enabled", "Landroidx/compose/foundation/interaction/h;", "interactionSource", "Landroidx/compose/runtime/d9;", "c", "(ZLandroidx/compose/foundation/interaction/h;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "l", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "F", "h", "()F", "b", "k", "i", "d", "j", "e", "g", "f", "Landroidx/compose/foundation/interaction/g;", "lastInteraction", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Chip.kt\nandroidx/compose/material3/ChipElevation\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,2969:1\n1282#2,6:2970\n1282#2,6:2976\n1282#2,6:2982\n1282#2,6:2988\n1282#2,6:2994\n85#3:3000\n117#3,2:3001\n*S KotlinDebug\n*F\n+ 1 Chip.kt\nandroidx/compose/material3/ChipElevation\n*L\n2363#1:2970,6\n2364#1:2976,6\n2365#1:2982,6\n2417#1:2988,6\n2419#1:2994,6\n2364#1:3000\n2364#1:3001,2\n*E\n"})
public final class f5 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f21899g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f21900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f21901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f21902c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f21903d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f21904e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f21905f;

    /* JADX INFO: compiled from: Chip.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.ChipElevation$animateElevation$1$1", f = "Chip.kt", i = {}, l = {2366}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f21906a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.h f21907b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ SnapshotStateList<androidx.compose.foundation.interaction.g> f21908c;

        /* JADX INFO: renamed from: androidx.compose.material3.f5$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Chip.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class C0162a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ SnapshotStateList<androidx.compose.foundation.interaction.g> f21909a;

            C0162a(SnapshotStateList<androidx.compose.foundation.interaction.g> snapshotStateList) {
                this.f21909a = snapshotStateList;
            }

            @Override // kotlinx.coroutines.flow.j
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(androidx.compose.foundation.interaction.g gVar, Continuation<? super Unit> continuation) {
                if (gVar instanceof e.a) {
                    this.f21909a.add(gVar);
                } else if (gVar instanceof e.b) {
                    this.f21909a.remove(((e.b) gVar).a());
                } else if (gVar instanceof c.a) {
                    this.f21909a.add(gVar);
                } else if (gVar instanceof c.b) {
                    this.f21909a.remove(((c.b) gVar).a());
                } else if (gVar instanceof l.b) {
                    this.f21909a.add(gVar);
                } else if (gVar instanceof l.c) {
                    this.f21909a.remove(((l.c) gVar).a());
                } else if (gVar instanceof l.a) {
                    this.f21909a.remove(((l.a) gVar).a());
                } else if (gVar instanceof a.b) {
                    this.f21909a.add(gVar);
                } else if (gVar instanceof a.c) {
                    this.f21909a.remove(((a.c) gVar).a());
                } else if (gVar instanceof a.C0069a) {
                    this.f21909a.remove(((a.C0069a) gVar).a());
                }
                return Unit.f107790a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(androidx.compose.foundation.interaction.h hVar, SnapshotStateList<androidx.compose.foundation.interaction.g> snapshotStateList, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f21907b = hVar;
            this.f21908c = snapshotStateList;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f21907b, this.f21908c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f21906a;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.flow.i iVarC = this.f21907b.c();
                C0162a c0162a = new C0162a(this.f21908c);
                this.f21906a = 1;
                if (iVarC.collect(c0162a, this) == coroutineSingletons) {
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

    /* JADX INFO: compiled from: Chip.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.ChipElevation$animateElevation$2$1", f = "Chip.kt", i = {}, l = {2423, 2425}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f21910a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.c<androidx.compose.ui.unit.i, androidx.compose.animation.core.r> f21911b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f21912c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f21913d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.g f21914e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.e5<androidx.compose.foundation.interaction.g> f21915f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(androidx.compose.animation.core.c<androidx.compose.ui.unit.i, androidx.compose.animation.core.r> cVar, float f10, boolean z10, androidx.compose.foundation.interaction.g gVar, androidx.compose.runtime.e5<androidx.compose.foundation.interaction.g> e5Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f21911b = cVar;
            this.f21912c = f10;
            this.f21913d = z10;
            this.f21914e = gVar;
            this.f21915f = e5Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f21911b, this.f21912c, this.f21913d, this.f21914e, this.f21915f, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0042, code lost:
        
            if (r6.C(r1, r5) == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0059, code lost:
        
            if (androidx.compose.material3.internal.n2.d(r1, r3, r6, r4, r5) == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x005b, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f21910a;
            if (i10 == 0) {
                ResultKt.n(obj);
                if (!androidx.compose.ui.unit.i.l(((androidx.compose.ui.unit.i) this.f21911b.s()).u(), this.f21912c)) {
                    if (this.f21913d) {
                        androidx.compose.foundation.interaction.g value = this.f21915f.getValue();
                        androidx.compose.animation.core.c<androidx.compose.ui.unit.i, androidx.compose.animation.core.r> cVar = this.f21911b;
                        float f10 = this.f21912c;
                        androidx.compose.foundation.interaction.g gVar = this.f21914e;
                        this.f21910a = 2;
                    } else {
                        androidx.compose.animation.core.c<androidx.compose.ui.unit.i, androidx.compose.animation.core.r> cVar2 = this.f21911b;
                        androidx.compose.ui.unit.i iVarD = androidx.compose.ui.unit.i.d(this.f21912c);
                        this.f21910a = 1;
                    }
                }
                return Unit.f107790a;
            }
            if (i10 != 1 && i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            this.f21915f.setValue(this.f21914e);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public /* synthetic */ f5(float f10, float f11, float f12, float f13, float f14, float f15, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, f12, f13, f14, f15);
    }

    public static final androidx.compose.foundation.interaction.g a(androidx.compose.runtime.e5 e5Var) {
        return (androidx.compose.foundation.interaction.g) e5Var.getValue();
    }

    public static final void b(androidx.compose.runtime.e5 e5Var, androidx.compose.foundation.interaction.g gVar) {
        e5Var.setValue(gVar);
    }

    @androidx.compose.runtime.q
    private final androidx.compose.runtime.d9<androidx.compose.ui.unit.i> c(boolean z10, androidx.compose.foundation.interaction.h hVar, androidx.compose.runtime.h0 h0Var, int i10) {
        androidx.compose.animation.core.c cVar;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-2071499570, i10, -1, "androidx.compose.material3.ChipElevation.animateElevation (Chip.kt:2361)");
        }
        Object objR0 = h0Var.r0();
        h0.a aVar = androidx.compose.runtime.h0.f30440a;
        if (objR0 == aVar.a()) {
            objR0 = new SnapshotStateList();
            h0Var.h0(objR0);
        }
        SnapshotStateList snapshotStateList = (SnapshotStateList) objR0;
        Object objR02 = h0Var.r0();
        if (objR02 == aVar.a()) {
            objR02 = androidx.compose.runtime.y8.g(null, null, 2, null);
            h0Var.h0(objR02);
        }
        androidx.compose.runtime.e5 e5Var = (androidx.compose.runtime.e5) objR02;
        boolean z11 = true;
        boolean z12 = (((i10 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.M(hVar)) || (i10 & 48) == 32;
        Object objR03 = h0Var.r0();
        if (z12 || objR03 == aVar.a()) {
            objR03 = new a(hVar, snapshotStateList, null);
            h0Var.h0(objR03);
        }
        androidx.compose.runtime.y1.i(hVar, (Function2) objR03, h0Var, (i10 >> 3) & 14);
        androidx.compose.foundation.interaction.g gVar = (androidx.compose.foundation.interaction.g) CollectionsKt.A3(snapshotStateList);
        float f10 = !z10 ? this.f21905f : gVar instanceof l.b ? this.f21901b : gVar instanceof e.a ? this.f21903d : gVar instanceof c.a ? this.f21902c : gVar instanceof a.b ? this.f21904e : this.f21900a;
        Object objR04 = h0Var.r0();
        if (objR04 == aVar.a()) {
            Object cVar2 = new androidx.compose.animation.core.c(androidx.compose.ui.unit.i.d(f10), androidx.compose.animation.core.v4.L(androidx.compose.ui.unit.i.f37235b), null, null, 12, null);
            h0Var.h0(cVar2);
            objR04 = cVar2;
        }
        androidx.compose.animation.core.c cVar3 = (androidx.compose.animation.core.c) objR04;
        androidx.compose.ui.unit.i iVarD = androidx.compose.ui.unit.i.d(f10);
        boolean zT0 = h0Var.t0(cVar3) | h0Var.R(f10);
        if ((((i10 & 14) ^ 6) <= 4 || !h0Var.P(z10)) && (i10 & 6) != 4) {
            z11 = false;
        }
        boolean zT02 = zT0 | z11 | h0Var.t0(gVar);
        Object objR05 = h0Var.r0();
        if (zT02 || objR05 == aVar.a()) {
            cVar = cVar3;
            Object bVar = new b(cVar, f10, z10, gVar, e5Var, null);
            h0Var.h0(bVar);
            objR05 = bVar;
        } else {
            cVar = cVar3;
        }
        androidx.compose.runtime.y1.i(iVarD, (Function2) objR05, h0Var, 0);
        androidx.compose.runtime.d9<androidx.compose.ui.unit.i> d9VarJ = cVar.j();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9VarJ;
    }

    private static final androidx.compose.foundation.interaction.g d(androidx.compose.runtime.e5<androidx.compose.foundation.interaction.g> e5Var) {
        return e5Var.getValue();
    }

    private static final void e(androidx.compose.runtime.e5<androidx.compose.foundation.interaction.g> e5Var, androidx.compose.foundation.interaction.g gVar) {
        e5Var.setValue(gVar);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof f5)) {
            return false;
        }
        f5 f5Var = (f5) obj;
        return androidx.compose.ui.unit.i.l(this.f21900a, f5Var.f21900a) && androidx.compose.ui.unit.i.l(this.f21901b, f5Var.f21901b) && androidx.compose.ui.unit.i.l(this.f21902c, f5Var.f21902c) && androidx.compose.ui.unit.i.l(this.f21903d, f5Var.f21903d) && androidx.compose.ui.unit.i.l(this.f21905f, f5Var.f21905f);
    }

    public final float f() {
        return this.f21905f;
    }

    public final float g() {
        return this.f21904e;
    }

    public final float h() {
        return this.f21900a;
    }

    public int hashCode() {
        return Float.hashCode(this.f21905f) + androidx.compose.animation.v0.a(this.f21903d, androidx.compose.animation.v0.a(this.f21902c, androidx.compose.animation.v0.a(this.f21901b, Float.hashCode(this.f21900a) * 31, 31), 31), 31);
    }

    public final float i() {
        return this.f21902c;
    }

    public final float j() {
        return this.f21903d;
    }

    public final float k() {
        return this.f21901b;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final androidx.compose.runtime.d9<androidx.compose.ui.unit.i> l(boolean z10, @qd.l androidx.compose.foundation.interaction.h hVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1881877139, i10, -1, "androidx.compose.material3.ChipElevation.shadowElevation (Chip.kt:2353)");
        }
        androidx.compose.runtime.d9<androidx.compose.ui.unit.i> d9VarC = c(z10, hVar, h0Var, i10 & androidx.media3.exoplayer.analytics.b.f50371b0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9VarC;
    }

    private f5(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f21900a = f10;
        this.f21901b = f11;
        this.f21902c = f12;
        this.f21903d = f13;
        this.f21904e = f14;
        this.f21905f = f15;
    }
}