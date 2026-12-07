package androidx.compose.material.ripple;

import androidx.compose.animation.v0;
import androidx.compose.foundation.interaction.l;
import androidx.compose.foundation.w3;
import androidx.compose.foundation.x3;
import androidx.compose.runtime.a9;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.t8;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.h2;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.r0;

/* JADX INFO: compiled from: Ripple.kt */
/* JADX INFO: loaded from: classes.dex */
@a9
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\b!\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJC\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0006H'¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001eR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001f¨\u0006 "}, d2 = {"Landroidx/compose/material/ripple/k;", "Landroidx/compose/foundation/w3;", "", "bounded", "Landroidx/compose/ui/unit/i;", "radius", "Landroidx/compose/runtime/d9;", "Landroidx/compose/ui/graphics/h2;", "color", "<init>", "(ZFLandroidx/compose/runtime/d9;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/foundation/interaction/h;", "interactionSource", "Landroidx/compose/foundation/x3;", "b", "(Landroidx/compose/foundation/interaction/h;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/x3;", "Landroidx/compose/material/ripple/l;", "rippleAlpha", "Landroidx/compose/material/ripple/s;", "c", "(Landroidx/compose/foundation/interaction/h;ZFLandroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/h0;I)Landroidx/compose/material/ripple/s;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Z", "F", "Landroidx/compose/runtime/d9;", "material-ripple"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated(message = "Replaced by the new RippleNode implementation")
@SourceDebugExtension({"SMAP\nRipple.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Ripple.kt\nandroidx/compose/material/ripple/Ripple\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,530:1\n75#2:531\n696#3:532\n1047#4,6:533\n*S KotlinDebug\n*F\n+ 1 Ripple.kt\nandroidx/compose/material/ripple/Ripple\n*L\n192#1:531\n195#1:532\n206#1:533,6\n*E\n"})
public abstract class k implements w3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f19114d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f19115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f19116b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final d9<h2> f19117c;

    /* JADX INFO: compiled from: Ripple.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.material.ripple.Ripple$rememberUpdatedInstance$1$1", f = "Ripple.kt", i = {}, l = {207}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f19118a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f19119b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.h f19120c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ s f19121d;

        /* JADX INFO: renamed from: androidx.compose.material.ripple.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Ripple.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class C0144a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ s f19122a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ r0 f19123b;

            C0144a(s sVar, r0 r0Var) {
                this.f19122a = sVar;
                this.f19123b = r0Var;
            }

            @Override // kotlinx.coroutines.flow.j
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(androidx.compose.foundation.interaction.g gVar, Continuation<? super Unit> continuation) {
                if (gVar instanceof l.b) {
                    this.f19122a.c((l.b) gVar, this.f19123b);
                } else if (gVar instanceof l.c) {
                    this.f19122a.e(((l.c) gVar).a());
                } else if (gVar instanceof l.a) {
                    this.f19122a.e(((l.a) gVar).a());
                } else {
                    this.f19122a.g(gVar, this.f19123b);
                }
                return Unit.f107790a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(androidx.compose.foundation.interaction.h hVar, s sVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f19120c = hVar;
            this.f19121d = sVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f19120c, this.f19121d, continuation);
            aVar.f19119b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f19118a;
            if (i10 == 0) {
                ResultKt.n(obj);
                r0 r0Var = (r0) this.f19119b;
                kotlinx.coroutines.flow.i iVarC = this.f19120c.c();
                C0144a c0144a = new C0144a(this.f19121d, r0Var);
                this.f19118a = 1;
                if (iVarC.collect(c0144a, this) == coroutineSingletons) {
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

    public /* synthetic */ k(boolean z10, float f10, d9 d9Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, f10, d9Var);
    }

    @Override // androidx.compose.foundation.w3
    @k0(endOffset = 10583, key = 988743187, startOffset = 9350)
    @qd.l
    @Deprecated(message = "Super method is deprecated")
    @androidx.compose.runtime.q
    public final x3 b(@qd.l androidx.compose.foundation.interaction.h hVar, @qd.m h0 h0Var, int i10) {
        long jA;
        h0Var.N(988743187);
        if (j0.G()) {
            j0.Q(988743187, i10, -1, "androidx.compose.material.ripple.Ripple.rememberUpdatedInstance (Ripple.kt:190)");
        }
        v vVar = (v) h0Var.f0(x.f());
        if (this.f19117c.getValue().M() != 16) {
            h0Var.N(762841340);
            h0Var.J();
            jA = this.f19117c.getValue().M();
        } else {
            h0Var.N(762899124);
            jA = vVar.a(h0Var, 0);
            h0Var.J();
        }
        d9<h2> d9VarW = t8.w(h2.n(jA), h0Var, 0);
        d9<l> d9VarW2 = t8.w(vVar.b(h0Var, 0), h0Var, 0);
        int i11 = i10 & 14;
        s sVarC = c(hVar, this.f19115a, this.f19116b, d9VarW, d9VarW2, h0Var, i11 | ((i10 << 12) & org.objectweb.asm.w.f117652d));
        boolean zT0 = h0Var.t0(sVarC) | (((i11 ^ 6) > 4 && h0Var.M(hVar)) || (i10 & 6) == 4);
        Object objR0 = h0Var.r0();
        if (zT0 || objR0 == h0.f30440a.a()) {
            objR0 = new a(hVar, sVarC, null);
            h0Var.h0(objR0);
        }
        y1.h(sVarC, hVar, (Function2) objR0, h0Var, (i10 << 3) & org.objectweb.asm.w.Y1);
        if (j0.G()) {
            j0.P();
        }
        h0Var.J();
        return sVarC;
    }

    @k0(endOffset = 10842, key = 1628711045, startOffset = 10614)
    @qd.l
    @androidx.compose.runtime.q
    public abstract s c(@qd.l androidx.compose.foundation.interaction.h hVar, boolean z10, float f10, @qd.l d9<h2> d9Var, @qd.l d9<l> d9Var2, @qd.m h0 h0Var, int i10);

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f19115a == kVar.f19115a && androidx.compose.ui.unit.i.l(this.f19116b, kVar.f19116b) && Intrinsics.g(this.f19117c, kVar.f19117c);
    }

    public int hashCode() {
        return this.f19117c.hashCode() + v0.a(this.f19116b, Boolean.hashCode(this.f19115a) * 31, 31);
    }

    private k(boolean z10, float f10, d9<h2> d9Var) {
        this.f19115a = z10;
        this.f19116b = f10;
        this.f19117c = d9Var;
    }
}