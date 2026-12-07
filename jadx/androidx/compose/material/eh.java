package androidx.compose.material;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Slider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u001e\u0010\f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\t0\u0005¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b \u0010\u001fR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010!\u001a\u0004\b\"\u0010#R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b$\u0010#R/\u0010\f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\t0\u00058\u0006¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b%\u0010#¨\u0006&"}, d2 = {"Landroidx/compose/material/eh;", "", "Landroidx/compose/foundation/interaction/j;", "startInteractionSource", "endInteractionSource", "Landroidx/compose/runtime/d9;", "", "rawOffsetStart", "rawOffsetEnd", "Lkotlin/Function2;", "", "", "onDrag", "<init>", "(Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;)V", "draggingStart", "a", "(Z)Landroidx/compose/foundation/interaction/j;", "eventX", "", "c", "(F)I", "posX", "Landroidx/compose/foundation/interaction/g;", "interaction", "Lkotlinx/coroutines/r0;", "scope", "b", "(ZFLandroidx/compose/foundation/interaction/g;Lkotlinx/coroutines/r0;)V", "Landroidx/compose/foundation/interaction/j;", "h", "()Landroidx/compose/foundation/interaction/j;", "d", "Landroidx/compose/runtime/d9;", "g", "()Landroidx/compose/runtime/d9;", "f", "e", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class eh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.interaction.j f16881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.interaction.j f16882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.d9<Float> f16883c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.d9<Float> f16884d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.d9<Function2<Boolean, Float, Unit>> f16885e;

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.material.RangeSliderLogic$captureThumb$1", f = "Slider.kt", i = {}, l = {net.minidev.json.parser.a.f112408v}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f16886a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f16888c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.g f16889d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(boolean z10, androidx.compose.foundation.interaction.g gVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f16888c = z10;
            this.f16889d = gVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return eh.this.new a(this.f16888c, this.f16889d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f16886a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.foundation.interaction.j jVarA = eh.this.a(this.f16888c);
                androidx.compose.foundation.interaction.g gVar = this.f16889d;
                this.f16886a = 1;
                if (jVarA.b(gVar, this) == coroutineSingletons) {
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

    /* JADX WARN: Multi-variable type inference failed */
    public eh(@qd.l androidx.compose.foundation.interaction.j jVar, @qd.l androidx.compose.foundation.interaction.j jVar2, @qd.l androidx.compose.runtime.d9<Float> d9Var, @qd.l androidx.compose.runtime.d9<Float> d9Var2, @qd.l androidx.compose.runtime.d9<? extends Function2<? super Boolean, ? super Float, Unit>> d9Var3) {
        this.f16881a = jVar;
        this.f16882b = jVar2;
        this.f16883c = d9Var;
        this.f16884d = d9Var2;
        this.f16885e = d9Var3;
    }

    @qd.l
    public final androidx.compose.foundation.interaction.j a(boolean z10) {
        return z10 ? this.f16881a : this.f16882b;
    }

    public final void b(boolean z10, float f10, @qd.l androidx.compose.foundation.interaction.g gVar, @qd.l kotlinx.coroutines.r0 r0Var) {
        this.f16885e.getValue().invoke(Boolean.valueOf(z10), Float.valueOf(f10 - (z10 ? this.f16883c : this.f16884d).getValue().floatValue()));
        kotlinx.coroutines.k.f(r0Var, null, null, new a(z10, gVar, null), 3, null);
    }

    public final int c(float f10) {
        return Float.compare(Math.abs(this.f16883c.getValue().floatValue() - f10), Math.abs(this.f16884d.getValue().floatValue() - f10));
    }

    @qd.l
    public final androidx.compose.foundation.interaction.j d() {
        return this.f16882b;
    }

    @qd.l
    public final androidx.compose.runtime.d9<Function2<Boolean, Float, Unit>> e() {
        return this.f16885e;
    }

    @qd.l
    public final androidx.compose.runtime.d9<Float> f() {
        return this.f16884d;
    }

    @qd.l
    public final androidx.compose.runtime.d9<Float> g() {
        return this.f16883c;
    }

    @qd.l
    public final androidx.compose.foundation.interaction.j h() {
        return this.f16881a;
    }
}