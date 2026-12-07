package androidx.compose.material3;

import androidx.compose.foundation.interaction.c;
import androidx.compose.foundation.interaction.e;
import androidx.compose.foundation.interaction.l;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.google.crypto.tink.shaded.protobuf.d0;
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
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B1\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0003¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u0011\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0019¨\u0006\u001c"}, d2 = {"Landroidx/compose/material3/u3;", "", "Landroidx/compose/ui/unit/i;", "defaultElevation", "pressedElevation", "focusedElevation", "hoveredElevation", "disabledElevation", "<init>", "(FFFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "enabled", "Landroidx/compose/foundation/interaction/h;", "interactionSource", "Landroidx/compose/runtime/d9;", "d", "(ZLandroidx/compose/foundation/interaction/h;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "e", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "F", "b", "c", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Button.kt\nandroidx/compose/material3/ButtonElevation\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1117:1\n1282#2,6:1118\n1282#2,6:1124\n1282#2,6:1130\n1282#2,6:1136\n*S KotlinDebug\n*F\n+ 1 Button.kt\nandroidx/compose/material3/ButtonElevation\n*L\n949#1:1118,6\n950#1:1124,6\n992#1:1130,6\n994#1:1136,6\n*E\n"})
public final class u3 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f27687f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f27688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f27689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f27690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f27691d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f27692e;

    /* JADX INFO: compiled from: Button.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.ButtonElevation$animateElevation$1$1", f = "Button.kt", i = {}, l = {951}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f27693a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.h f27694b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ SnapshotStateList<androidx.compose.foundation.interaction.g> f27695c;

        /* JADX INFO: renamed from: androidx.compose.material3.u3$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Button.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class C0201a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ SnapshotStateList<androidx.compose.foundation.interaction.g> f27696a;

            C0201a(SnapshotStateList<androidx.compose.foundation.interaction.g> snapshotStateList) {
                this.f27696a = snapshotStateList;
            }

            @Override // kotlinx.coroutines.flow.j
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(androidx.compose.foundation.interaction.g gVar, Continuation<? super Unit> continuation) {
                if (gVar instanceof e.a) {
                    this.f27696a.add(gVar);
                } else if (gVar instanceof e.b) {
                    this.f27696a.remove(((e.b) gVar).a());
                } else if (gVar instanceof c.a) {
                    this.f27696a.add(gVar);
                } else if (gVar instanceof c.b) {
                    this.f27696a.remove(((c.b) gVar).a());
                } else if (gVar instanceof l.b) {
                    this.f27696a.add(gVar);
                } else if (gVar instanceof l.c) {
                    this.f27696a.remove(((l.c) gVar).a());
                } else if (gVar instanceof l.a) {
                    this.f27696a.remove(((l.a) gVar).a());
                }
                return Unit.f107790a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(androidx.compose.foundation.interaction.h hVar, SnapshotStateList<androidx.compose.foundation.interaction.g> snapshotStateList, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f27694b = hVar;
            this.f27695c = snapshotStateList;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f27694b, this.f27695c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f27693a;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.flow.i iVarC = this.f27694b.c();
                C0201a c0201a = new C0201a(this.f27695c);
                this.f27693a = 1;
                if (iVarC.collect(c0201a, this) == coroutineSingletons) {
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
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.ButtonElevation$animateElevation$2$1", f = "Button.kt", i = {}, l = {d0.d.EDITION_PROTO2_VALUE, 1007}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f27697a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.c<androidx.compose.ui.unit.i, androidx.compose.animation.core.r> f27698b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f27699c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f27700d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ u3 f27701e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.g f27702f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(androidx.compose.animation.core.c<androidx.compose.ui.unit.i, androidx.compose.animation.core.r> cVar, float f10, boolean z10, u3 u3Var, androidx.compose.foundation.interaction.g gVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f27698b = cVar;
            this.f27699c = f10;
            this.f27700d = z10;
            this.f27701e = u3Var;
            this.f27702f = gVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f27698b, this.f27699c, this.f27700d, this.f27701e, this.f27702f, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0043, code lost:
        
            if (r7.C(r1, r6) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x009e, code lost:
        
            if (androidx.compose.material3.internal.n2.d(r7, r1, r3, r4, r6) == r0) goto L28;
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
            int i10 = this.f27697a;
            if (i10 == 0) {
                ResultKt.n(obj);
                if (!androidx.compose.ui.unit.i.l(((androidx.compose.ui.unit.i) this.f27698b.s()).u(), this.f27699c)) {
                    if (this.f27700d) {
                        float fU = ((androidx.compose.ui.unit.i) this.f27698b.s()).u();
                        androidx.compose.foundation.interaction.g aVar = null;
                        if (androidx.compose.ui.unit.i.l(fU, this.f27701e.f27689b)) {
                            o0.g.f114490b.getClass();
                            aVar = new l.b(o0.g.f114491c, null);
                        } else if (androidx.compose.ui.unit.i.l(fU, this.f27701e.f27691d)) {
                            aVar = new e.a();
                        } else if (androidx.compose.ui.unit.i.l(fU, this.f27701e.f27690c)) {
                            aVar = new c.a();
                        }
                        androidx.compose.animation.core.c<androidx.compose.ui.unit.i, androidx.compose.animation.core.r> cVar = this.f27698b;
                        float f10 = this.f27699c;
                        androidx.compose.foundation.interaction.g gVar = this.f27702f;
                        this.f27697a = 2;
                    } else {
                        androidx.compose.animation.core.c<androidx.compose.ui.unit.i, androidx.compose.animation.core.r> cVar2 = this.f27698b;
                        androidx.compose.ui.unit.i iVarD = androidx.compose.ui.unit.i.d(this.f27699c);
                        this.f27697a = 1;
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

    public /* synthetic */ u3(float f10, float f11, float f12, float f13, float f14, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, f12, f13, f14);
    }

    @androidx.compose.runtime.q
    private final androidx.compose.runtime.d9<androidx.compose.ui.unit.i> d(boolean z10, androidx.compose.foundation.interaction.h hVar, androidx.compose.runtime.h0 h0Var, int i10) {
        androidx.compose.animation.core.c cVar;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1312510462, i10, -1, "androidx.compose.material3.ButtonElevation.animateElevation (Button.kt:947)");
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
        float f10 = !z10 ? this.f27692e : gVar instanceof l.b ? this.f27689b : gVar instanceof e.a ? this.f27691d : gVar instanceof c.a ? this.f27690c : this.f27688a;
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

    @qd.l
    @androidx.compose.runtime.q
    public final androidx.compose.runtime.d9<androidx.compose.ui.unit.i> e(boolean z10, @qd.l androidx.compose.foundation.interaction.h hVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-2045116089, i10, -1, "androidx.compose.material3.ButtonElevation.shadowElevation (Button.kt:939)");
        }
        androidx.compose.runtime.d9<androidx.compose.ui.unit.i> d9VarD = d(z10, hVar, h0Var, i10 & androidx.media3.exoplayer.analytics.b.f50371b0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9VarD;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof u3)) {
            return false;
        }
        u3 u3Var = (u3) obj;
        return androidx.compose.ui.unit.i.l(this.f27688a, u3Var.f27688a) && androidx.compose.ui.unit.i.l(this.f27689b, u3Var.f27689b) && androidx.compose.ui.unit.i.l(this.f27690c, u3Var.f27690c) && androidx.compose.ui.unit.i.l(this.f27691d, u3Var.f27691d) && androidx.compose.ui.unit.i.l(this.f27692e, u3Var.f27692e);
    }

    public int hashCode() {
        return Float.hashCode(this.f27692e) + androidx.compose.animation.v0.a(this.f27691d, androidx.compose.animation.v0.a(this.f27690c, androidx.compose.animation.v0.a(this.f27689b, Float.hashCode(this.f27688a) * 31, 31), 31), 31);
    }

    private u3(float f10, float f11, float f12, float f13, float f14) {
        this.f27688a = f10;
        this.f27689b = f11;
        this.f27690c = f12;
        this.f27691d = f13;
        this.f27692e = f14;
    }
}