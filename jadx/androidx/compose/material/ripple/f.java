package androidx.compose.material.ripple;

import androidx.compose.foundation.interaction.l;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.f7;
import androidx.compose.runtime.snapshots.k0;
import androidx.compose.ui.graphics.h2;
import java.util.Iterator;
import java.util.Map;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.r0;

/* JADX INFO: compiled from: CommonRipple.kt */
/* JADX INFO: loaded from: classes.dex */
@Deprecated(message = "Replaced by the new RippleNode implementation")
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0010\u001a\u00020\u000f*\u00020\u000e2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0013\u001a\u00020\u000f*\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u000f\u0010 \u001a\u00020\u000fH\u0016¢\u0006\u0004\b \u0010\u001eR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010#R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010%R \u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020(0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010-\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010#¨\u0006."}, d2 = {"Landroidx/compose/material/ripple/f;", "Landroidx/compose/material/ripple/s;", "Landroidx/compose/runtime/f7;", "", "bounded", "Landroidx/compose/ui/unit/i;", "radius", "Landroidx/compose/runtime/d9;", "Landroidx/compose/ui/graphics/h2;", "color", "Landroidx/compose/material/ripple/l;", "rippleAlpha", "<init>", "(ZFLandroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/graphics/drawscope/f;", "", "i", "(Landroidx/compose/ui/graphics/drawscope/f;J)V", "Landroidx/compose/ui/graphics/drawscope/c;", "a", "(Landroidx/compose/ui/graphics/drawscope/c;)V", "Landroidx/compose/foundation/interaction/l$b;", "interaction", "Lkotlinx/coroutines/r0;", "scope", "c", "(Landroidx/compose/foundation/interaction/l$b;Lkotlinx/coroutines/r0;)V", "e", "(Landroidx/compose/foundation/interaction/l$b;)V", "j", "()V", "w", "q", "d", "Z", "F", "f", "Landroidx/compose/runtime/d9;", "g", "Landroidx/compose/runtime/snapshots/k0;", "Landroidx/compose/material/ripple/m;", "h", "Landroidx/compose/runtime/snapshots/k0;", "ripples", "", "targetRadius", "material-ripple"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCommonRipple.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonRipple.kt\nandroidx/compose/material/ripple/CommonRippleIndicationInstance\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,173:1\n132#2:174\n216#3,2:175\n216#3,2:177\n*S KotlinDebug\n*F\n+ 1 CommonRipple.kt\nandroidx/compose/material/ripple/CommonRippleIndicationInstance\n*L\n121#1:174\n134#1:175,2\n153#1:177,2\n*E\n"})
final class f extends s implements f7 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f19098d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f19099e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final d9<h2> f19100f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final d9<l> f19101g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final k0<l.b, m> f19102h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f19103i;

    /* JADX INFO: compiled from: CommonRipple.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.material.ripple.CommonRippleIndicationInstance$addRipple$2", f = "CommonRipple.kt", i = {}, l = {org.objectweb.asm.w.B2}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f19104a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m f19105b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ f f19106c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ l.b f19107d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(m mVar, f fVar, l.b bVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f19105b = mVar;
            this.f19106c = fVar;
            this.f19107d = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f19105b, this.f19106c, this.f19107d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f19104a;
            try {
                if (i10 == 0) {
                    ResultKt.n(obj);
                    m mVar = this.f19105b;
                    this.f19104a = 1;
                    if (mVar.f(this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                }
                this.f19106c.f19102h.remove(this.f19107d);
                return Unit.f107790a;
            } catch (Throwable th) {
                this.f19106c.f19102h.remove(this.f19107d);
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public /* synthetic */ f(boolean z10, float f10, d9 d9Var, d9 d9Var2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, f10, d9Var, d9Var2);
    }

    private final void i(androidx.compose.ui.graphics.drawscope.f fVar, long j10) {
        long j11;
        Iterator<Map.Entry<l.b, m>> it = this.f19102h.entrySet().iterator();
        while (it.hasNext()) {
            m value = it.next().getValue();
            float fD = this.f19101g.getValue().d();
            if (fD == 0.0f) {
                j11 = j10;
            } else {
                j11 = j10;
                value.g(fVar, h2.w(j11, fD, 0.0f, 0.0f, 0.0f, 14, null));
            }
            j10 = j11;
        }
    }

    @Override // androidx.compose.foundation.x3
    public void a(@qd.l androidx.compose.ui.graphics.drawscope.c cVar) {
        this.f19103i = Float.isNaN(this.f19099e) ? n.a(cVar, this.f19098d, cVar.e()) : cVar.va(this.f19099e);
        long jM = this.f19100f.getValue().M();
        cVar.d6();
        d(cVar, this.f19099e, jM);
        i(cVar, jM);
    }

    @Override // androidx.compose.material.ripple.s
    public void c(@qd.l l.b bVar, @qd.l r0 r0Var) {
        Iterator<Map.Entry<l.b, m>> it = this.f19102h.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().j();
        }
        m mVar = new m(this.f19098d ? o0.g.d(bVar.a()) : null, this.f19103i, this.f19098d, null);
        this.f19102h.put(bVar, mVar);
        kotlinx.coroutines.k.f(r0Var, null, null, new a(mVar, this, bVar, null), 3, null);
    }

    @Override // androidx.compose.material.ripple.s
    public void e(@qd.l l.b bVar) {
        m mVar = this.f19102h.get(bVar);
        if (mVar != null) {
            mVar.j();
        }
    }

    @Override // androidx.compose.runtime.f7
    public void j() {
    }

    @Override // androidx.compose.runtime.f7
    public void q() {
        this.f19102h.clear();
    }

    @Override // androidx.compose.runtime.f7
    public void w() {
        this.f19102h.clear();
    }

    private f(boolean z10, float f10, d9<h2> d9Var, d9<l> d9Var2) {
        super(z10, d9Var2);
        this.f19098d = z10;
        this.f19099e = f10;
        this.f19100f = d9Var;
        this.f19101g = d9Var2;
        this.f19102h = new k0<>();
        this.f19103i = Float.NaN;
    }
}