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

/* JADX INFO: compiled from: Card.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B9\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ%\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0001¢\u0006\u0004\b\u0012\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001aR\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001a¨\u0006\u001e"}, d2 = {"Landroidx/compose/material3/g4;", "", "Landroidx/compose/ui/unit/i;", "defaultElevation", "pressedElevation", "focusedElevation", "hoveredElevation", "draggedElevation", "disabledElevation", "<init>", "(FFFFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "enabled", "Landroidx/compose/foundation/interaction/h;", "interactionSource", "Landroidx/compose/runtime/d9;", "e", "(ZLandroidx/compose/foundation/interaction/h;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "f", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "F", "b", "c", "d", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Card.kt\nandroidx/compose/material3/CardElevation\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,847:1\n1282#2,6:848\n1282#2,6:854\n1282#2,6:860\n1282#2,6:866\n1282#2,6:872\n*S KotlinDebug\n*F\n+ 1 Card.kt\nandroidx/compose/material3/CardElevation\n*L\n658#1:848,6\n668#1:854,6\n669#1:860,6\n721#1:866,6\n723#1:872,6\n*E\n"})
public final class g4 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f22111g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f22112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f22113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f22114c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f22115d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f22116e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f22117f;

    /* JADX INFO: compiled from: Card.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.CardElevation$animateElevation$1$1", f = "Card.kt", i = {}, l = {670}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f22118a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.h f22119b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ SnapshotStateList<androidx.compose.foundation.interaction.g> f22120c;

        /* JADX INFO: renamed from: androidx.compose.material3.g4$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Card.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class C0163a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ SnapshotStateList<androidx.compose.foundation.interaction.g> f22121a;

            C0163a(SnapshotStateList<androidx.compose.foundation.interaction.g> snapshotStateList) {
                this.f22121a = snapshotStateList;
            }

            @Override // kotlinx.coroutines.flow.j
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(androidx.compose.foundation.interaction.g gVar, Continuation<? super Unit> continuation) {
                if (gVar instanceof e.a) {
                    this.f22121a.add(gVar);
                } else if (gVar instanceof e.b) {
                    this.f22121a.remove(((e.b) gVar).a());
                } else if (gVar instanceof c.a) {
                    this.f22121a.add(gVar);
                } else if (gVar instanceof c.b) {
                    this.f22121a.remove(((c.b) gVar).a());
                } else if (gVar instanceof l.b) {
                    this.f22121a.add(gVar);
                } else if (gVar instanceof l.c) {
                    this.f22121a.remove(((l.c) gVar).a());
                } else if (gVar instanceof l.a) {
                    this.f22121a.remove(((l.a) gVar).a());
                } else if (gVar instanceof a.b) {
                    this.f22121a.add(gVar);
                } else if (gVar instanceof a.c) {
                    this.f22121a.remove(((a.c) gVar).a());
                } else if (gVar instanceof a.C0069a) {
                    this.f22121a.remove(((a.C0069a) gVar).a());
                }
                return Unit.f107790a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(androidx.compose.foundation.interaction.h hVar, SnapshotStateList<androidx.compose.foundation.interaction.g> snapshotStateList, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f22119b = hVar;
            this.f22120c = snapshotStateList;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f22119b, this.f22120c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f22118a;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.flow.i iVarC = this.f22119b.c();
                C0163a c0163a = new C0163a(this.f22120c);
                this.f22118a = 1;
                if (iVarC.collect(c0163a, this) == coroutineSingletons) {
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

    /* JADX INFO: compiled from: Card.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.CardElevation$animateElevation$2$1", f = "Card.kt", i = {}, l = {727, 737}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f22122a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.c<androidx.compose.ui.unit.i, androidx.compose.animation.core.r> f22123b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f22124c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f22125d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ g4 f22126e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.g f22127f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(androidx.compose.animation.core.c<androidx.compose.ui.unit.i, androidx.compose.animation.core.r> cVar, float f10, boolean z10, g4 g4Var, androidx.compose.foundation.interaction.g gVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f22123b = cVar;
            this.f22124c = f10;
            this.f22125d = z10;
            this.f22126e = g4Var;
            this.f22127f = gVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f22123b, this.f22124c, this.f22125d, this.f22126e, this.f22127f, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0043, code lost:
        
            if (r7.C(r1, r6) == r0) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x00b0, code lost:
        
            if (androidx.compose.material3.internal.n2.d(r7, r1, r3, r4, r6) == r0) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x00b2, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f22122a;
            if (i10 == 0) {
                ResultKt.n(obj);
                if (!androidx.compose.ui.unit.i.l(((androidx.compose.ui.unit.i) this.f22123b.s()).u(), this.f22124c)) {
                    if (this.f22125d) {
                        float fU = ((androidx.compose.ui.unit.i) this.f22123b.s()).u();
                        androidx.compose.foundation.interaction.g bVar = null;
                        if (androidx.compose.ui.unit.i.l(fU, this.f22126e.f22113b)) {
                            o0.g.f114490b.getClass();
                            bVar = new l.b(o0.g.f114491c, null);
                        } else if (androidx.compose.ui.unit.i.l(fU, this.f22126e.f22115d)) {
                            bVar = new e.a();
                        } else if (androidx.compose.ui.unit.i.l(fU, this.f22126e.f22114c)) {
                            bVar = new c.a();
                        } else if (androidx.compose.ui.unit.i.l(fU, this.f22126e.f22116e)) {
                            bVar = new a.b();
                        }
                        androidx.compose.animation.core.c<androidx.compose.ui.unit.i, androidx.compose.animation.core.r> cVar = this.f22123b;
                        float f10 = this.f22124c;
                        androidx.compose.foundation.interaction.g gVar = this.f22127f;
                        this.f22122a = 2;
                    } else {
                        androidx.compose.animation.core.c<androidx.compose.ui.unit.i, androidx.compose.animation.core.r> cVar2 = this.f22123b;
                        androidx.compose.ui.unit.i iVarD = androidx.compose.ui.unit.i.d(this.f22124c);
                        this.f22122a = 1;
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

    public /* synthetic */ g4(float f10, float f11, float f12, float f13, float f14, float f15, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, f12, f13, f14, f15);
    }

    @androidx.compose.runtime.q
    private final androidx.compose.runtime.d9<androidx.compose.ui.unit.i> e(boolean z10, androidx.compose.foundation.interaction.h hVar, androidx.compose.runtime.h0 h0Var, int i10) {
        androidx.compose.animation.core.c cVar;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1421890746, i10, -1, "androidx.compose.material3.CardElevation.animateElevation (Card.kt:666)");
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
        float f10 = !z10 ? this.f22117f : gVar instanceof l.b ? this.f22113b : gVar instanceof e.a ? this.f22115d : gVar instanceof c.a ? this.f22114c : gVar instanceof a.b ? this.f22116e : this.f22112a;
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
        return d9VarJ;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof g4)) {
            return false;
        }
        g4 g4Var = (g4) obj;
        return androidx.compose.ui.unit.i.l(this.f22112a, g4Var.f22112a) && androidx.compose.ui.unit.i.l(this.f22113b, g4Var.f22113b) && androidx.compose.ui.unit.i.l(this.f22114c, g4Var.f22114c) && androidx.compose.ui.unit.i.l(this.f22115d, g4Var.f22115d) && androidx.compose.ui.unit.i.l(this.f22117f, g4Var.f22117f);
    }

    @qd.l
    @androidx.compose.runtime.q
    public final androidx.compose.runtime.d9<androidx.compose.ui.unit.i> f(boolean z10, @qd.m androidx.compose.foundation.interaction.h hVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(-1763481333);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1763481333, i10, -1, "androidx.compose.material3.CardElevation.shadowElevation (Card.kt:655)");
        }
        if (hVar != null) {
            h0Var.N(167824247);
            h0Var.J();
            androidx.compose.runtime.d9<androidx.compose.ui.unit.i> d9VarE = e(z10, hVar, h0Var, i10 & androidx.media3.exoplayer.analytics.b.f50371b0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            return d9VarE;
        }
        h0Var.N(167751211);
        Object objR0 = h0Var.r0();
        if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = androidx.compose.runtime.y8.g(androidx.compose.ui.unit.i.d(this.f22112a), null, 2, null);
            h0Var.h0(objR0);
        }
        androidx.compose.runtime.e5 e5Var = (androidx.compose.runtime.e5) objR0;
        h0Var.J();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return e5Var;
    }

    public int hashCode() {
        return Float.hashCode(this.f22117f) + androidx.compose.animation.v0.a(this.f22115d, androidx.compose.animation.v0.a(this.f22114c, androidx.compose.animation.v0.a(this.f22113b, Float.hashCode(this.f22112a) * 31, 31), 31), 31);
    }

    private g4(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f22112a = f10;
        this.f22113b = f11;
        this.f22114c = f12;
        this.f22115d = f13;
        this.f22116e = f14;
        this.f22117f = f15;
    }
}